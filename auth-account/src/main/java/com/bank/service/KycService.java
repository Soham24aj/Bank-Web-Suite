//package com.bank.service;
//
//import java.io.File;
//import java.io.IOException;
//import java.time.Instant;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.bank.entity.KycApplication;
//import com.bank.entity.User;
//import com.bank.repository.KycRepository;
//import com.bank.repository.UserRepository;
//
//@Service
//public class KycService {
//
//    @Autowired
//    private KycRepository repo;
//
//    @Autowired
//    private UserRepository userRepo;
//
//    @Value("${bank.files.base}")
//    private String baseDir;
//
//    public long submit(
//            KycApplication.IdType idType,
//            String idNumber,
//            MultipartFile photo,
//            MultipartFile signature,
//            MultipartFile idDoc
//    ) throws IOException {
//
//        String email = SecurityContextHolder.getContext()
//                .getAuthentication().getName();
//
//        User user = userRepo.findByEmail(email)
//                .orElseThrow();
//
//        // ✅ WINDOWS-SAFE PATH
//        File userDir = new File(baseDir + File.separator + "kyc" + File.separator + user.getId());
//        if (!userDir.exists()) {
//            userDir.mkdirs();
//        }
//
//        File photoFile = new File(userDir, "photo.jpg");
//        File signFile  = new File(userDir, "signature.jpg");
//        File docFile   = new File(userDir, "id_" + idDoc.getOriginalFilename());
//
//        photo.transferTo(photoFile);
//        signature.transferTo(signFile);
//        idDoc.transferTo(docFile);
//
//        KycApplication kyc = new KycApplication();
//        kyc.setUser(user);
//        kyc.setIdType(idType);
//        kyc.setIdNumber(idNumber);
//        kyc.setPhotoPath(photoFile.getAbsolutePath());
//        kyc.setSignaturePath(signFile.getAbsolutePath());
//        kyc.setIdDocPath(docFile.getAbsolutePath());
//        kyc.setStatus(KycApplication.Status.SUBMITTED);
//        kyc.setSubmittedAt(Instant.now());
//
//        repo.save(kyc);
//        return kyc.getId();
//    }
//}


package com.bank.service;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.bank.entity.KycApplication;
import com.bank.entity.KycApplication.Status;
import com.bank.entity.User;
import com.bank.repository.KycRepository;
import com.bank.repository.UserRepository;

@Service
@Transactional
public class KycService {

    @Autowired
    private KycRepository repo;

    @Autowired
    private UserRepository userRepo;

    @Value("${bank.files.base}")
    private String baseDir;

    /**
     * USER submits KYC
     * Aadhaar     -> OTP_PENDING
     * PAN/Passport-> SUBMITTED
     */
    public KycApplication submit(
            KycApplication.IdType idType,
            String idNumber,
            MultipartFile photo,
            MultipartFile signature,
            MultipartFile idDoc
    ) throws IOException {

        // 🔐 get authenticated user
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Authenticated user not found"));

        // 📁 create user directory
        File userDir = new File(
                baseDir + File.separator + "kyc" + File.separator + user.getId()
        );
        if (!userDir.exists() && !userDir.mkdirs()) {
            throw new IOException("Failed to create KYC directory");
        }

        // 📄 store files
        File photoFile = new File(userDir, "photo.jpg");
        File signFile  = new File(userDir, "signature.jpg");
        File docFile   = new File(userDir, "id_" + idDoc.getOriginalFilename());

        photo.transferTo(photoFile);
        signature.transferTo(signFile);
        idDoc.transferTo(docFile);

        // 🧾 create KYC entity
        KycApplication kyc = new KycApplication();
        kyc.setUser(user);
        kyc.setIdType(idType);
        kyc.setIdNumber(idNumber);
        kyc.setPhotoPath(photoFile.getAbsolutePath());
        kyc.setSignaturePath(signFile.getAbsolutePath());
        kyc.setIdDocPath(docFile.getAbsolutePath());
        kyc.setSubmittedAt(Instant.now());

        // 🔑 status decision
        if (idType == KycApplication.IdType.AADHAAR) {
            kyc.setStatus(Status.OTP_PENDING);
            kyc.setOtpVerified(false);
        } else {
            kyc.setStatus(Status.SUBMITTED);
            kyc.setOtpVerified(null);
        }

        return repo.save(kyc);
    }

    /**
     * CALLED AFTER OTP SUCCESS
     */
    public void markOtpVerified(Long kycId) {

        KycApplication kyc = repo.findById(kycId)
                .orElseThrow(() ->
                        new RuntimeException("KYC not found for id " + kycId));

        kyc.setOtpVerified(true);
        kyc.setOtpVerifiedAt(LocalDateTime.now());
        kyc.setStatus(Status.OTP_VERIFIED);

        repo.save(kyc);
    }
}


const Location = () => {
  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-4">Our Location</h1>

          <p className="fs-6 lh-lg text-muted mb-4">
            Visit our branch at the location below. Our team will be happy to
            assist you with banking services and support.
          </p>

          {/* Google Map */}
          <div className="ratio ratio-16x9 mb-4">
            <iframe
              src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d242118.17006146273!2d73.69815290323776!3d18.52454503887362!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x3bc2bf2e67461101%3A0x828d43bf9d9ee343!2sPune%2C%20Maharashtra!5e0!3m2!1sen!2sin!4v1769734555435!5m2!1sen!2sin"
              allowfullscreen=""
              loading="lazy"
              referrerpolicy="no-referrer-when-downgrade"
            ></iframe>
          </div>

          {/* Address Section */}
          <h2 className="fs-5 fw-semibold">Branch Address</h2>
          <p className="fs-6 lh-lg text-muted mb-0">
            Bank Management System Branch
            <br />
            Pune, Maharashtra
            <br />
            India
          </p>
        </div>
      </div>
    </div>
  );
};

export default Location;

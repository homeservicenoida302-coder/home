// Noida Home Services — Vanilla JavaScript Interactions & Form Validation
document.addEventListener("DOMContentLoaded", () => {
  const navToggle = document.getElementById("navToggle");
  const primaryNav = document.getElementById("primaryNav");
  const navLinks = document.querySelectorAll(".primary-nav a");
  const filterButtons = document.querySelectorAll(".filter-btn");
  const serviceCards = document.querySelectorAll(".service-card");
  const bookServiceButtons = document.querySelectorAll(".book-service-btn");

  const bookingForm = document.getElementById("bookingForm");
  const confirmationBox = document.getElementById("confirmationBox");
  const confirmationSummary = document.getElementById("confirmationSummary");
  const whatsappConfirmLink = document.getElementById("whatsappConfirmLink");
  const newBookingBtn = document.getElementById("newBookingBtn");

  const nameInput = document.getElementById("customerName");
  const phoneInput = document.getElementById("customerPhone");
  const serviceSelect = document.getElementById("serviceSelect");
  const timeSelect = document.getElementById("preferredTime");
  const addressInput = document.getElementById("addressArea");

  const nameError = document.getElementById("nameError");
  const phoneError = document.getElementById("phoneError");
  const serviceError = document.getElementById("serviceError");
  const timeError = document.getElementById("timeError");
  const addressError = document.getElementById("addressError");
  const currentYearEl = document.getElementById("currentYear");

  // Resilient fallback for all images so broken image icons never appear
  const inlineFallbackSvg =
    "data:image/svg+xml;charset=UTF-8," +
    encodeURIComponent(
      `<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 640 400" width="640" height="400">` +
        `<rect width="640" height="400" fill="#eaf2ff"/>` +
        `<rect x="255" y="115" width="130" height="130" rx="24" fill="#0b4f9f"/>` +
        `<path d="M280 180 L320 144 L360 180 V222 H280 Z" fill="none" stroke="#facc15" stroke-width="8" stroke-linejoin="round"/>` +
        `<text x="320" y="310" text-anchor="middle" font-family="Arial,sans-serif" font-size="22" font-weight="700" fill="#073670">Noida Home Services</text>` +
      `</svg>`
    );

  document.querySelectorAll("img").forEach((img) => {
    const applyFallback = () => {
      const stage = img.dataset.fallbackStage || "0";
      if (stage === "0") {
        img.dataset.fallbackStage = "1";
        img.src = "./public/assets/fallback-service.svg";
      } else if (stage === "1") {
        img.dataset.fallbackStage = "2";
        img.src = inlineFallbackSvg;
      }
    };
    img.addEventListener("error", applyFallback);
    if (img.complete && img.naturalWidth === 0) {
      applyFallback();
    }
  });

  if (currentYearEl) {
    currentYearEl.textContent = String(new Date().getFullYear());
  }

  // Mobile navigation toggle
  if (navToggle && primaryNav) {
    navToggle.addEventListener("click", () => {
      const isOpen = primaryNav.classList.toggle("open");
      navToggle.setAttribute("aria-expanded", String(isOpen));
    });

    navLinks.forEach((link) => {
      link.addEventListener("click", () => {
        primaryNav.classList.remove("open");
        navToggle.setAttribute("aria-expanded", "false");
      });
    });
  }

  // Category filter buttons
  filterButtons.forEach((btn) => {
    btn.addEventListener("click", () => {
      const selected = btn.dataset.filter || "all";
      filterButtons.forEach((item) => item.classList.remove("active"));
      btn.classList.add("active");

      serviceCards.forEach((card) => {
        const category = card.dataset.category;
        const visible = selected === "all" || category === selected;
        card.classList.toggle("is-hidden", !visible);
      });
    });
  });

  // Pre-fill service dropdown from service card CTA
  bookServiceButtons.forEach((btn) => {
    btn.addEventListener("click", () => {
      const serviceName = btn.dataset.service || "";
      if (serviceSelect && serviceName) {
        serviceSelect.value = serviceName;
        serviceError.textContent = "";
      }
      if (confirmationBox && !confirmationBox.hidden) {
        confirmationBox.hidden = true;
        bookingForm.hidden = false;
      }
      document.getElementById("book-now")?.scrollIntoView({ behavior: "smooth" });
      nameInput?.focus({ preventScroll: true });
    });
  });

  // Restrict phone input to digits
  if (phoneInput) {
    phoneInput.addEventListener("input", () => {
      phoneInput.value = phoneInput.value.replace(/\D/g, "").slice(0, 10);
      phoneError.textContent = "";
    });
  }

  function clearErrors() {
    nameError.textContent = "";
    phoneError.textContent = "";
    serviceError.textContent = "";
    timeError.textContent = "";
    addressError.textContent = "";
  }

  // Booking form validation and confirmation
  if (bookingForm) {
    bookingForm.addEventListener("submit", (event) => {
      event.preventDefault();
      clearErrors();

      const nameVal = nameInput.value.trim();
      const phoneVal = phoneInput.value.trim();
      const serviceVal = serviceSelect.value.trim();
      const timeVal = timeSelect.value.trim();
      const addressVal = addressInput.value.trim();

      let isValid = true;

      if (nameVal.length < 2) {
        nameError.textContent = "Please enter your full name.";
        isValid = false;
      }

      if (!/^[6-9]\d{9}$/.test(phoneVal)) {
        phoneError.textContent = "Enter a valid 10-digit Indian mobile number.";
        isValid = false;
      }

      if (!serviceVal) {
        serviceError.textContent = "Please select a home service.";
        isValid = false;
      }

      if (!timeVal) {
        timeError.textContent = "Please choose a preferred time slot.";
        isValid = false;
      }

      if (addressVal.length < 6) {
        addressError.textContent = "Please enter your Noida sector and address.";
        isValid = false;
      }

      if (!isValid) {
        return;
      }

      const bookingRef = `NHS-${Math.floor(1000 + Math.random() * 9000)}`;
      confirmationSummary.textContent =
        `Thank you, ${nameVal}! Your request (${bookingRef}) for ${serviceVal} ` +
        `at "${addressVal}" (${timeVal}) has been noted. Our team will reach out on ${phoneVal}.`;

      const waMessage = [
        `Hello Noida Home Services,`,
        `Booking Ref: ${bookingRef}`,
        `Name: ${nameVal}`,
        `Phone: ${phoneVal}`,
        `Service: ${serviceVal}`,
        `Preferred Time: ${timeVal}`,
        `Address: ${addressVal}`,
      ].join("\n");

      whatsappConfirmLink.href =
        `https://wa.me/919569841887?text=${encodeURIComponent(waMessage)}`;

      bookingForm.hidden = true;
      confirmationBox.hidden = false;
    });
  }

  if (newBookingBtn) {
    newBookingBtn.addEventListener("click", () => {
      bookingForm.reset();
      clearErrors();
      confirmationBox.hidden = true;
      bookingForm.hidden = false;
    });
  }
});

(function () {
  const D = window.STUDIO_DATA;
  const state = {
    tab: "cv",
    cvSub: "about",
    serviceCat: "DESIGNS",
    albumGroup: "BRANDING",
    priceCat: "ALL_DESIGNS",
    quoteIds: new Set(),
    clientName: "",
    clientPhone: "",
    orderServices: new Set(["لوجو + براندينج"]),
    orderBrief: "",
  };

  const mainEl = document.getElementById("mainContent");
  const quoteBar = document.getElementById("quoteFloatBar");
  const modalRoot = document.getElementById("modalRoot");

  function openWhatsApp(message) {
    const url = "https://wa.me/" + D.whatsappDigits + "?text=" + encodeURIComponent(message);
    window.open(url, "_blank", "noopener");
  }

  function buildFormMessage({ serviceType, itemsText, clientName, clientPhone, brief }) {
    const lines = [
      "السلام عليكم أستاذة يسرى،",
      "نوع الخدمة: " + serviceType,
    ];
    if (itemsText) lines.push(itemsText);
    if (clientName && clientName.trim()) lines.push("الاسم / اسم المشروع: " + clientName.trim());
    if (clientPhone && clientPhone.trim()) lines.push("رقم تواصل العميل: " + clientPhone.trim());
    if (brief && brief.trim()) lines.push("تفاصيل المشروع: " + brief.trim());
    lines.push("— تم الإرسال عبر الموقع الرسمي");
    return lines.join("\n");
  }

  function formatTotal(pkgs) {
    const fixed = pkgs.map((p) => p.num).filter((n) => typeof n === "number");
    if (!fixed.length) return "";
    const sum = fixed.reduce((a, b) => a + b, 0).toLocaleString("en-US");
    const hasVar = pkgs.some((p) => typeof p.num !== "number");
    return hasVar ? sum + " جنيه مصري (+ خدمات متغيرة)" : sum + " جنيه مصري";
  }

  function esc(str) {
    return String(str)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;");
  }

  function setTab(tab) {
    state.tab = tab;
    document.querySelectorAll("[data-nav]").forEach((btn) => {
      btn.classList.toggle("active", btn.getAttribute("data-nav") === tab);
    });
    window.scrollTo({ top: 0, behavior: "smooth" });
    render();
  }

  function renderToolCard(t) {
    return `
      <div class="tool-card">
        <div style="display:flex;align-items:center;gap:10px;">
          <div class="num-badge" style="width:40px;height:40px;font-family:'Plus Jakarta Sans',sans-serif;">${esc(t.code)}</div>
          <div>
            <div style="font-family:'Plus Jakarta Sans',sans-serif;font-weight:700;color:#fff;font-size:0.9rem;">${esc(t.name)}</div>
            <div style="font-size:0.78rem;color:var(--cyan);">${esc(t.sub)}</div>
          </div>
        </div>
        <div class="tool-bar"></div>
      </div>`;
  }

  function renderCv() {
    const tabs = [
      { id: "about", label: "نبذة عني" },
      { id: "tools", label: "البرامج والمهارات" },
      { id: "webai", label: "الويب والذكاء" },
      { id: "terms", label: "أساسيات العمل" },
    ];
    let body = "";
    if (state.cvSub === "about") {
      body = `
        <div class="card hero-card">
          <div class="hero-top">
            <div class="logo-ring large"><img src="assets/yousra_logo_emblem.png" alt="${esc(D.brandTitle)}" /></div>
            <div style="flex:1;min-width:0;">
              <h2 class="hero-name">${esc(D.fullName)}</h2>
              <p class="hero-role-ar">${esc(D.roleAr)}</p>
              <div class="hero-role-en">${esc(D.roleEn)}</div>
              <span class="pill-badge">${esc(D.experienceEn)} • ${esc(D.experienceSpan)}</span>
            </div>
          </div>
          <div class="btn-row">
            <button class="btn btn-wa btn-grow" data-wa-general="لوجو + براندينج">اطلب عبر واتساب</button>
            <a class="btn btn-outline btn-grow" href="${esc(D.socialHubUrl)}" target="_blank" rel="noopener">حساباتنا الرسمية ↗</a>
          </div>
        </div>
        <div class="card">
          <h3 class="section-heading">نبذة عني</h3>
          <p class="section-sub" style="color:var(--gold);">${esc(D.brandTitle)} • خبرة تمتد منذ عام 2009 حتى الآن</p>
          <div style="display:flex;flex-direction:column;gap:8px;margin-bottom:12px;">
            ${D.aboutBullets.map((b, i) => `
              <div class="inner-box"><div class="bullet-row"><span class="num-badge">${i + 1}</span><span>${esc(b)}</span></div></div>
            `).join("")}
          </div>
          <button class="btn btn-gold" style="width:100%;" data-goto="pricing">تصفح قائمة الأسعار والباقات</button>
        </div>
        <div class="card">
          <h3 class="section-heading">روابط السوشيال ميديا</h3>
          <p class="section-sub" style="color:var(--gold);">${esc(D.socialHandle)}</p>
          <div class="wrap-chips" style="margin-bottom:12px;">
            ${D.socialChannels.map((c) => `
              <a class="chip" href="${esc(c.url)}" target="_blank" rel="noopener" style="font-family:'Plus Jakarta Sans',sans-serif;">
                ${esc(c.name)} <span style="color:var(--gold);">↗</span>
              </a>
            `).join("")}
          </div>
          <a class="btn btn-outline" style="width:100%;" href="${esc(D.socialHubUrl)}" target="_blank" rel="noopener">فتح كل روابط السوشيال ميديا ↗</a>
        </div>`;
    } else if (state.cvSub === "tools") {
      body = `
        <div class="card">
          <h3 class="section-heading">البرامج</h3>
          <p class="section-sub" style="color:var(--gold);">${esc(D.experienceSpan)}</p>
          <div class="tools-grid">${D.softwareTools.map(renderToolCard).join("")}</div>
        </div>
        <div class="card">
          <h3 class="section-heading">المهارات</h3>
          <p class="section-sub" style="color:var(--gold);">${esc(D.experienceSpan)}</p>
          <div class="tools-grid">
            ${D.skills.map((s) => `<div class="tool-card"><div style="font-weight:700;color:#fff;font-size:0.86rem;">${esc(s)}</div><div class="tool-bar"></div></div>`).join("")}
          </div>
        </div>`;
    } else if (state.cvSub === "webai") {
      body = `
        <div class="card">
          <h3 class="section-heading">تصميم المواقع الإلكترونية</h3>
          <p class="section-sub" style="color:var(--gold);">${esc(D.experienceSpan)}</p>
          <div class="tools-grid">${D.webTools.map(renderToolCard).join("")}</div>
        </div>
        <div class="card">
          <h3 class="section-heading">الذكاء الاصطناعي</h3>
          <p class="section-sub" style="color:var(--gold);">${esc(D.experienceSpan)}</p>
          <div class="tools-grid">${D.aiTools.map(renderToolCard).join("")}</div>
        </div>`;
    } else {
      body = `
        <div class="card">
          <h3 class="section-heading">أساسيات العمل</h3>
          <p class="section-sub" style="color:var(--gold);">الالتزامات والمواعيد المعتمدة لتنفيذ كافة الخدمات</p>
          <div style="display:flex;flex-direction:column;gap:8px;margin-bottom:14px;">
            ${D.workTerms.map((t, i) => `
              <div class="inner-box"><div class="bullet-row"><span class="num-badge">${i + 1}</span><span>${esc(t)}</span></div></div>
            `).join("")}
          </div>
          <div class="btn-row">
            <button class="btn btn-outline btn-grow" data-goto="order">بريف التصميم</button>
            <button class="btn btn-wa btn-grow" data-wa-general="لوجو + براندينج">حجز عبر واتساب</button>
          </div>
        </div>`;
    }

    return `
      <div class="chips-row">
        ${tabs.map((t) => `<button class="chip ${state.cvSub === t.id ? "active" : ""}" data-cv-sub="${t.id}">${t.label}</button>`).join("")}
      </div>
      ${body}`;
  }

  function renderServices() {
    const items = D.services.filter((s) => s.cat === state.serviceCat);
    return `
      <div>
        <h2 class="section-heading">الخدمات والتخصصات</h2>
        <p class="section-sub">تخصصاتنا الإبداعية والتقنية منظمة ومكتوبة بوضوح</p>
        <div class="chips-row">
          ${D.serviceCategories.map((c) => `
            <button class="chip ${state.serviceCat === c.id ? "active" : ""}" data-srv-cat="${c.id}">${c.label}</button>
          `).join("")}
        </div>
      </div>
      ${items.map((s) => `
        <div class="card">
          <div style="margin-bottom:8px;">
            <span class="pill-badge gold">${esc(D.serviceCategories.find((c) => c.id === s.cat).label)}</span>
            <h3 style="margin:6px 0 4px;font-size:1.05rem;color:#fff;">${esc(s.title)}</h3>
            <p style="margin:0;font-size:0.84rem;color:var(--cyan);">${esc(s.subtitle)}</p>
          </div>
          <div class="inner-box" style="margin-bottom:12px;">
            ${s.highlights.map((h) => `<div class="bullet-row"><span class="check-dot">✓</span><span>${esc(h)}</span></div>`).join("")}
          </div>
          <div class="btn-row">
            <button class="btn btn-outline btn-grow" data-view-prices="${s.priceCat}">عرض الباقات والأسعار</button>
            <button class="btn btn-wa btn-grow" data-wa-service="${esc(s.title)}">اطلب الخدمة عبر واتساب</button>
          </div>
        </div>
      `).join("")}`;
  }

  function renderAlbums() {
    const items = D.workAlbums.filter((a) => a.group === state.albumGroup);
    return `
      <div>
        <h2 class="section-heading">ألبومات الأعمال</h2>
        <p class="section-sub">تصفح ألبومات أعمالي المصورة أو اضغط على أي ألبوم للتكبير وطلب عمل مماثل</p>
        <div class="chips-row">
          ${D.albumGroups.map((g) => `
            <button class="chip ${state.albumGroup === g.id ? "active" : ""}" data-alb-grp="${g.id}">${g.label}</button>
          `).join("")}
        </div>
      </div>
      ${items.map((a) => `
        <div class="card">
          <div class="album-img-wrap" data-lightbox="${a.id}" style="margin-bottom:12px;">
            <img src="${esc(a.img)}" alt="${esc(a.title)}" loading="lazy" />
            <div class="album-overlays">
              <span class="pill-badge gold">${esc(a.badge)}</span>
              <span class="pill-badge">تكبير الألبوم 🔍</span>
            </div>
          </div>
          <div style="display:flex;justify-content:space-between;align-items:flex-start;gap:10px;margin-bottom:10px;">
            <div>
              <h3 style="margin:0 0 3px;font-size:1.05rem;color:#fff;">${esc(a.title)}</h3>
              <p style="margin:0;font-size:0.83rem;color:var(--cyan);">${esc(a.desc)}</p>
            </div>
            <a class="pill-badge gold" href="${esc(D.behanceUrl)}" target="_blank" rel="noopener" style="font-family:'Plus Jakarta Sans',sans-serif;">Behance ↗</a>
          </div>
          <div class="inner-box" style="margin-bottom:12px;">
            ${a.highlights.map((h) => `<div class="bullet-row"><span class="check-dot">✓</span><span>${esc(h)}</span></div>`).join("")}
          </div>
          <div class="btn-row">
            <button class="btn btn-outline btn-grow" data-lightbox="${a.id}">عرض الألبوم 🔍</button>
            <button class="btn btn-wa btn-grow" data-wa-general="${esc(a.service)}">اطلب عمل مماثل</button>
          </div>
        </div>
      `).join("")}
      <div class="card">
        <h3 class="section-heading" style="font-size:1.05rem;">✨ للمزيد من أعمال التصميم المختلفة</h3>
        <p class="section-sub" style="color:var(--gold);">اضغط على أي تخصص لفتحه على Behance أو طلب عمل مماثل</p>
        <div class="wrap-chips">
          ${D.extraSpecialties.map((sp) => `
            <button class="chip" style="font-size:0.75rem;padding:6px 11px;" data-specialty="${esc(sp)}">${esc(sp)} <span style="color:var(--gold);">↗</span></button>
          `).join("")}
        </div>
      </div>
      <div class="card">
        <h3 class="section-heading" style="font-size:1rem;margin-bottom:10px;">تصفح المزيد من الألبومات على منصاتنا الرسمية</h3>
        <div class="chips-row" style="margin-bottom:10px;">
          ${D.socialChannels.map((c) => `
            <a class="chip" href="${esc(c.url)}" target="_blank" rel="noopener" style="font-family:'Plus Jakarta Sans',sans-serif;">${esc(c.name)} <span style="color:var(--gold);">↗</span></a>
          `).join("")}
        </div>
        <a class="btn btn-outline" style="width:100%;" href="${esc(D.socialHubUrl)}" target="_blank" rel="noopener">فتح كل روابط السوشيال ميديا ↗</a>
      </div>`;
  }

  function renderPricing() {
    const cat = D.priceCategories.find((c) => c.id === state.priceCat);
    const pkgs = D.pricePackages.filter((p) => p.cat === state.priceCat);
    return `
      <div>
        <h2 class="section-heading">قائمة الأسعار والباقات</h2>
        <p class="section-sub">اختر القسم المطلوب للاطلاع على الباقات والأسعار بالجنيه المصري</p>
        <div class="chips-row">
          ${D.priceCategories.map((c) => `
            <button class="chip ${state.priceCat === c.id ? "active" : ""}" data-prc-cat="${c.id}">${c.label}</button>
          `).join("")}
        </div>
      </div>
      <div class="card" style="border-color:var(--gold);padding:12px 14px;">
        <div style="display:flex;justify-content:space-between;align-items:center;gap:10px;">
          <div>
            <div style="font-weight:800;color:var(--gold);font-size:0.95rem;">${esc(cat.label)}</div>
            <div style="font-size:0.82rem;color:#fff;">${esc(cat.note)}</div>
          </div>
          <span class="pill-badge">${pkgs.length} باقة</span>
        </div>
      </div>
      ${pkgs.map((p) => {
        const added = state.quoteIds.has(p.id);
        return `
          <div class="card ${p.popular ? "popular" : ""}">
            <div class="price-header" style="margin-bottom:10px;">
              <div>
                ${p.popular ? `<span class="pill-badge gold" style="margin-bottom:6px;">★ الأكثر طلباً</span>` : ""}
                <h3 style="margin:2px 0 3px;font-size:1rem;color:#fff;">${esc(p.title)}</h3>
                <div style="font-size:0.78rem;color:var(--cyan);">${esc(p.note)}</div>
              </div>
              <span class="price-tag">${esc(p.price)}</span>
            </div>
            <div class="inner-box" style="margin-bottom:12px;">
              ${p.items.map((it) => `<div class="bullet-row"><span class="check-dot">✓</span><span>${esc(it)}</span></div>`).join("")}
            </div>
            <div class="btn-row">
              <button class="btn btn-outline" data-toggle-quote="${p.id}">${added ? "✓ تمت الإضافة" : "+ أضف للطلب"}</button>
              <button class="btn btn-wa btn-grow" data-wa-pkg="${p.id}">اطلب الآن عبر واتساب</button>
            </div>
          </div>`;
      }).join("")}
      ${state.priceCat === "WEB_CREATION" ? `
        <div class="card" style="border-color:var(--gold);">
          <div style="font-weight:800;color:var(--gold);margin-bottom:8px;">ملحوظات أخرى (باقات إنشاء المواقع):</div>
          ${D.websiteNotes.map((n) => `<div style="font-size:0.82rem;color:#fff;margin-bottom:4px;">• ${esc(n)}</div>`).join("")}
        </div>` : ""}`;
  }

  function renderOrder() {
    const svcType = Array.from(state.orderServices).join(" + ") || "طلب تصميم عام";
    const preview = buildFormMessage({
      serviceType: svcType,
      clientName: state.clientName,
      clientPhone: state.clientPhone,
      brief: state.orderBrief,
    });
    return `
      <div>
        <h2 class="section-heading">طلب خدمة تصميم</h2>
        <p class="section-sub">أدخل بياناتك ونوع الخدمة لإرسال الطلب مباشرة عبر واتساب</p>
      </div>
      <div class="card" style="border-color:var(--gold);">
        <div style="font-weight:800;color:var(--gold);margin-bottom:4px;">ملخص أساسيات العمل:</div>
        <div style="font-size:0.82rem;color:#fff;">• الدفع مقدم • الحجز مقدماً • أقصى عدد للتعديلات 3 مرات<br>• مواعيد العمل من 10 صباحاً لـ 5 مساءً (الجمعة والسبت إجازة)</div>
      </div>
      <div class="card" style="display:flex;flex-direction:column;gap:12px;">
        <div>
          <label class="field-label"><span class="num-badge">1</span> الاسم أو اسم المشروع</label>
          <input class="input-field" id="ordName" value="${esc(state.clientName)}" placeholder="اكتب اسمك أو اسم البراند" />
        </div>
        <div>
          <label class="field-label"><span class="num-badge">2</span> رقم تواصل العميل (اختياري)</label>
          <input class="input-field" id="ordPhone" type="tel" value="${esc(state.clientPhone)}" placeholder="رقم الواتساب أو الهاتف للتواصل معك" />
        </div>
        <div>
          <div class="field-label"><span class="num-badge">3</span> نوع الخدمة المطلوبة</div>
          <div class="wrap-chips">
            ${D.quickServices.map((s) => `
              <button class="chip ${state.orderServices.has(s) ? "active" : ""}" data-ord-svc="${esc(s)}">${esc(s)}</button>
            `).join("")}
          </div>
        </div>
        <div>
          <label class="field-label"><span class="num-badge">4</span> تفاصيل المشروع / البريف</label>
          <textarea class="input-field" id="ordBrief" rows="3" placeholder="اكتب تفاصيل الطلب، الألوان، المقاسات أو أي ملاحظات…">${esc(state.orderBrief)}</textarea>
        </div>
      </div>
      <div class="card">
        <div style="font-size:0.82rem;font-weight:800;color:var(--gold);margin-bottom:6px;">معاينة رسالة الطلب التي ستصل إلى واتساب:</div>
        <pre id="ordPreview" style="margin:0;white-space:pre-wrap;font-family:inherit;font-size:0.84rem;color:#fff;">${esc(preview)}</pre>
      </div>
      <button class="btn btn-wa" id="ordSubmitBtn" style="width:100%;min-height:50px;font-size:0.95rem;">إرسال الطلب عبر واتساب</button>`;
  }

  function renderQuoteBar() {
    const selected = D.pricePackages.filter((p) => state.quoteIds.has(p.id));
    if (!selected.length) {
      quoteBar.style.display = "none";
      return;
    }
    const total = formatTotal(selected);
    quoteBar.style.display = "flex";
    quoteBar.innerHTML = `
      <div style="min-width:0;">
        <div style="font-weight:800;color:#fff;font-size:0.88rem;">${selected.length} خدمات مختارة</div>
        <div style="font-weight:700;color:var(--gold);font-size:0.78rem;">${total ? "الإجمالي: " + esc(total) : "تحديد السعر عبر واتساب"}</div>
      </div>
      <div style="display:flex;gap:6px;align-items:center;">
        <button class="btn" id="clearQuoteBtn" style="background:none;color:#fff;">إلغاء</button>
        <button class="btn btn-wa" id="sendQuoteBtn">إرسال واتساب</button>
      </div>`;
    document.getElementById("clearQuoteBtn").onclick = () => {
      state.quoteIds.clear();
      render();
    };
    document.getElementById("sendQuoteBtn").onclick = () => {
      openOrderModal({
        title: "طلب باقة خدمات مجمعة (" + selected.length + ")",
        serviceType: selected.map((p) => D.priceCategories.find((c) => c.id === p.cat).label).join(" • "),
        itemsText: selected.map((p) => "- " + p.title + " (" + p.price + ")").join("\n") + (total ? "\nالإجمالي التقديري: " + total : ""),
      });
    };
  }

  function openOrderModal({ title, serviceType, itemsText }) {
    let selectedService = serviceType;
    const isGeneral = !itemsText && D.quickServices.includes(serviceType);
    const updateModalPreview = () => {
      const n = document.getElementById("mName").value;
      const p = document.getElementById("mPhone").value;
      const b = document.getElementById("mBrief").value;
      document.getElementById("mPrev").textContent = buildFormMessage({
        serviceType: selectedService,
        itemsText,
        clientName: n,
        clientPhone: p,
        brief: b,
      });
    };
    modalRoot.innerHTML = `
      <div class="modal-backdrop" id="mBackdrop">
        <div class="modal-card">
          <div style="display:flex;justify-content:space-between;align-items:center;">
            <h3 style="margin:0;font-size:1.1rem;color:#fff;">${esc(title)}</h3>
            <button class="btn" id="mClose" style="background:none;color:var(--cyan);font-size:1.2rem;">✕</button>
          </div>
          <div><span class="pill-badge gold">نوع الخدمة: ${esc(selectedService)}</span></div>
          ${isGeneral ? `
            <div class="wrap-chips" id="mChips">
              ${D.quickServices.map((s) => `<button class="chip ${s === selectedService ? "active" : ""}" data-m-svc="${esc(s)}">${esc(s)}</button>`).join("")}
            </div>` : ""}
          <input class="input-field" id="mName" value="${esc(state.clientName)}" placeholder="الاسم أو اسم البراند" />
          <input class="input-field" id="mPhone" type="tel" value="${esc(state.clientPhone)}" placeholder="رقم تواصل العميل (اختياري)" />
          <textarea class="input-field" id="mBrief" rows="3" placeholder="تفاصيل المشروع / البريف…"></textarea>
          <div class="inner-box">
            <div style="font-size:0.78rem;font-weight:800;color:var(--gold);">معاينة رسالة الطلب:</div>
            <pre id="mPrev" style="margin:0;white-space:pre-wrap;font-family:inherit;font-size:0.82rem;color:#fff;"></pre>
          </div>
          <button class="btn btn-wa" id="mSend" style="width:100%;min-height:48px;">إرسال الطلب عبر واتساب</button>
        </div>
      </div>`;
    updateModalPreview();
    document.getElementById("mBackdrop").onclick = (e) => {
      if (e.target.id === "mBackdrop") modalRoot.innerHTML = "";
    };
    document.getElementById("mClose").onclick = () => (modalRoot.innerHTML = "");
    ["mName", "mPhone", "mBrief"].forEach((id) => {
      document.getElementById(id).oninput = updateModalPreview;
    });
    modalRoot.querySelectorAll("[data-m-svc]").forEach((btn) => {
      btn.onclick = () => {
        selectedService = btn.getAttribute("data-m-svc");
        modalRoot.querySelectorAll("[data-m-svc]").forEach((b) => b.classList.toggle("active", b === btn));
        modalRoot.querySelector(".pill-badge.gold").textContent = "نوع الخدمة: " + selectedService;
        updateModalPreview();
      };
    });
    document.getElementById("mSend").onclick = () => {
      state.clientName = document.getElementById("mName").value;
      state.clientPhone = document.getElementById("mPhone").value;
      const msg = buildFormMessage({
        serviceType: selectedService,
        itemsText,
        clientName: state.clientName,
        clientPhone: state.clientPhone,
        brief: document.getElementById("mBrief").value,
      });
      modalRoot.innerHTML = "";
      openWhatsApp(msg);
    };
  }

  function openSpecialtyDialog(name) {
    modalRoot.innerHTML = `
      <div class="modal-backdrop" id="sBackdrop">
        <div class="modal-card" style="max-width:420px;">
          <h3 style="margin:0;font-size:1.1rem;color:#fff;">${esc(name)}</h3>
          <p style="margin:0;font-size:0.85rem;color:var(--cyan);">يمكنك مشاهدة نماذج «${esc(name)}» في مجلدات Behance الرسمية أو طلب تصميم مماثل مباشرة عبر واتساب.</p>
          <div class="btn-row">
            <a class="btn btn-gold btn-grow" href="${esc(D.behanceUrl)}" target="_blank" rel="noopener">فتح على Behance ↗</a>
            <button class="btn btn-wa btn-grow" id="spOrderBtn">اطلب واتساب</button>
          </div>
          <button class="btn" id="spCloseBtn" style="background:none;color:#fff;">إغلاق</button>
        </div>
      </div>`;
    document.getElementById("sBackdrop").onclick = (e) => {
      if (e.target.id === "sBackdrop") modalRoot.innerHTML = "";
    };
    document.getElementById("spCloseBtn").onclick = () => (modalRoot.innerHTML = "");
    document.getElementById("spOrderBtn").onclick = () => {
      modalRoot.innerHTML = "";
      openOrderModal({ title: "طلب خدمة: " + name, serviceType: name });
    };
  }

  function openLightbox(albumId) {
    let idx = Math.max(0, D.workAlbums.findIndex((a) => a.id === albumId));
    let zoomed = false;
    const draw = () => {
      const a = D.workAlbums[idx];
      modalRoot.innerHTML = `
        <div class="modal-backdrop" style="padding:10px;">
          <div class="lightbox-card">
            <div style="display:flex;align-items:center;justify-content:space-between;padding:10px 14px;background:var(--bg-purple);gap:10px;">
              <button class="btn" id="lbClose" style="background:none;color:var(--cyan);font-size:1.2rem;">✕</button>
              <div style="flex:1;min-width:0;">
                <div style="font-weight:800;color:#fff;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;">${esc(a.title)}</div>
                <div style="font-size:0.75rem;color:var(--gold);">ألبوم ${idx + 1} من ${D.workAlbums.length} • اضغط على الصورة للتكبير</div>
              </div>
              <button class="btn btn-gold" id="lbZoom">${zoomed ? "تصغير" : "تكبير 🔍"}</button>
            </div>
            <div class="lightbox-img-stage">
              <img id="lbImg" class="${zoomed ? "zoomed" : ""}" src="${esc(a.img)}" alt="${esc(a.title)}" />
            </div>
            <div style="display:flex;align-items:center;gap:8px;padding:10px 14px;background:var(--bg-purple);">
              <button class="btn btn-outline" id="lbPrev" ${idx === 0 ? "disabled style='opacity:0.4'" : ""}>السابق</button>
              <button class="btn btn-outline" id="lbNext" ${idx === D.workAlbums.length - 1 ? "disabled style='opacity:0.4'" : ""}>التالي</button>
              <a class="btn btn-gold" href="${esc(D.behanceUrl)}" target="_blank" rel="noopener">Behance ↗</a>
              <button class="btn btn-wa btn-grow" id="lbOrder">اطلب عمل مماثل</button>
            </div>
          </div>
        </div>`;
      document.getElementById("lbClose").onclick = () => (modalRoot.innerHTML = "");
      document.getElementById("lbZoom").onclick = () => { zoomed = !zoomed; draw(); };
      document.getElementById("lbImg").onclick = () => { zoomed = !zoomed; draw(); };
      document.getElementById("lbPrev").onclick = () => { if (idx > 0) { idx--; zoomed = false; draw(); } };
      document.getElementById("lbNext").onclick = () => { if (idx < D.workAlbums.length - 1) { idx++; zoomed = false; draw(); } };
      document.getElementById("lbOrder").onclick = () => {
        modalRoot.innerHTML = "";
        openOrderModal({ title: "طلب عمل مماثل: " + a.title, serviceType: a.service });
      };
    };
    draw();
  }

  function bindDynamicEvents() {
    mainEl.querySelectorAll("[data-cv-sub]").forEach((b) => (b.onclick = () => { state.cvSub = b.getAttribute("data-cv-sub"); render(); }));
    mainEl.querySelectorAll("[data-srv-cat]").forEach((b) => (b.onclick = () => { state.serviceCat = b.getAttribute("data-srv-cat"); render(); }));
    mainEl.querySelectorAll("[data-alb-grp]").forEach((b) => (b.onclick = () => { state.albumGroup = b.getAttribute("data-alb-grp"); render(); }));
    mainEl.querySelectorAll("[data-prc-cat]").forEach((b) => (b.onclick = () => { state.priceCat = b.getAttribute("data-prc-cat"); render(); }));
    mainEl.querySelectorAll("[data-goto]").forEach((b) => (b.onclick = () => setTab(b.getAttribute("data-goto"))));
    mainEl.querySelectorAll("[data-view-prices]").forEach((b) => (b.onclick = () => { state.priceCat = b.getAttribute("data-view-prices"); setTab("pricing"); }));
    mainEl.querySelectorAll("[data-wa-general]").forEach((b) => (b.onclick = () => openOrderModal({ title: "نموذج طلب خدمة عبر واتساب", serviceType: b.getAttribute("data-wa-general") })));
    mainEl.querySelectorAll("[data-wa-service]").forEach((b) => (b.onclick = () => openOrderModal({ title: b.getAttribute("data-wa-service"), serviceType: b.getAttribute("data-wa-service") })));
    mainEl.querySelectorAll("[data-lightbox]").forEach((b) => (b.onclick = () => openLightbox(b.getAttribute("data-lightbox"))));
    mainEl.querySelectorAll("[data-specialty]").forEach((b) => (b.onclick = () => openSpecialtyDialog(b.getAttribute("data-specialty"))));
    mainEl.querySelectorAll("[data-toggle-quote]").forEach((b) => (b.onclick = () => {
      const id = b.getAttribute("data-toggle-quote");
      state.quoteIds.has(id) ? state.quoteIds.delete(id) : state.quoteIds.add(id);
      render();
    }));
    mainEl.querySelectorAll("[data-wa-pkg]").forEach((b) => (b.onclick = () => {
      const pkg = D.pricePackages.find((p) => p.id === b.getAttribute("data-wa-pkg"));
      openOrderModal({ title: pkg.title, serviceType: D.priceCategories.find((c) => c.id === pkg.cat).label, itemsText: "الباقة المطلوبة: " + pkg.title + "\nالسعر: " + pkg.price });
    }));

    if (state.tab === "order") {
      const syncPreview = () => {
        state.clientName = document.getElementById("ordName").value;
        state.clientPhone = document.getElementById("ordPhone").value;
        state.orderBrief = document.getElementById("ordBrief").value;
        document.getElementById("ordPreview").textContent = buildFormMessage({
          serviceType: Array.from(state.orderServices).join(" + ") || "طلب تصميم عام",
          clientName: state.clientName,
          clientPhone: state.clientPhone,
          brief: state.orderBrief,
        });
      };
      ["ordName", "ordPhone", "ordBrief"].forEach((id) => {
        document.getElementById(id).oninput = syncPreview;
      });
      mainEl.querySelectorAll("[data-ord-svc]").forEach((b) => (b.onclick = () => {
        const s = b.getAttribute("data-ord-svc");
        if (state.orderServices.has(s) && state.orderServices.size > 1) state.orderServices.delete(s);
        else state.orderServices.add(s);
        render();
      }));
      document.getElementById("ordSubmitBtn").onclick = () => {
        syncPreview();
        openWhatsApp(document.getElementById("ordPreview").textContent);
      };
    }
  }

  function render() {
    if (state.tab === "cv") mainEl.innerHTML = renderCv();
    else if (state.tab === "services") mainEl.innerHTML = renderServices();
    else if (state.tab === "albums") mainEl.innerHTML = renderAlbums();
    else if (state.tab === "pricing") mainEl.innerHTML = renderPricing();
    else mainEl.innerHTML = renderOrder();
    renderQuoteBar();
    bindDynamicEvents();
  }

  document.querySelectorAll("[data-nav]").forEach((btn) => {
    btn.onclick = () => setTab(btn.getAttribute("data-nav"));
  });
  document.getElementById("topWaBtn").onclick = () => {
    openOrderModal({ title: "نموذج طلب خدمة عبر واتساب", serviceType: D.quickServices[0] });
  };

  render();
})();

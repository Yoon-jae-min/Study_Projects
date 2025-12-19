// Theme toggle with localStorage persistence
(function () {
  const root = document.documentElement;
  const btn = document.getElementById('themeToggle');

  const saved = localStorage.getItem('theme');
  if (saved === 'light') {
    root.classList.add('light');
    if (btn) btn.textContent = '🌙';
  }

  function setTheme(light) {
    root.classList.toggle('light', light);
    localStorage.setItem('theme', light ? 'light' : 'dark');
    if (btn) btn.textContent = light ? '🌙' : '☀️';
  }

  if (btn) {
    btn.addEventListener('click', () => {
      const isLight = root.classList.toggle('light');
      localStorage.setItem('theme', isLight ? 'light' : 'dark');
      btn.textContent = isLight ? '🌙' : '☀️';
    });
  }
})();

// Mobile nav toggle
(function(){
  const toggle = document.querySelector('.nav-toggle');
  const menu = document.getElementById('nav-menu');
  if (!toggle || !menu) return;
  toggle.addEventListener('click', () => {
    const open = menu.classList.toggle('open');
    toggle.setAttribute('aria-expanded', String(open));
  });
  menu.querySelectorAll('a').forEach(a => a.addEventListener('click', () => menu.classList.remove('open')));
})();

// Smooth scroll (native CSS behavior with scroll-behavior; keep JS fallback for older)
(function(){
  document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
      const id = this.getAttribute('href');
      if (!id || id === '#') return;
      const target = document.querySelector(id);
      if (!target) return;
      e.preventDefault();
      target.scrollIntoView({ behavior: 'smooth', block: 'start' });
      history.pushState(null, '', id);
    });
  });
})();

// Reveal on scroll using IntersectionObserver
(function(){
  const reveals = document.querySelectorAll('.reveal');
  if (!('IntersectionObserver' in window)) {
    reveals.forEach(el => el.classList.add('visible'));
    return;
  }
  const io = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
      if (entry.isIntersecting) {
        entry.target.classList.add('visible');
        io.unobserve(entry.target);
      }
    });
  }, { threshold: 0.12 });
  reveals.forEach(el => io.observe(el));
})();

// Active section highlighting in sidebar nav
(function(){
  const sections = Array.from(document.querySelectorAll('main .section'));
  const links = Array.from(document.querySelectorAll('.side-nav a'));
  if (sections.length === 0 || links.length === 0) return;

  const map = new Map(
    links.map(link => [link.getAttribute('href'), link])
  );

  const observer = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
      const id = '#' + entry.target.id;
      const link = map.get(id);
      if (!link) return;
      if (entry.isIntersecting) {
        links.forEach(a => a.classList.remove('active'));
        link.classList.add('active');
      }
    });
  }, { rootMargin: '-40% 0px -55% 0px', threshold: 0.01 });

  sections.forEach(sec => observer.observe(sec));
})();



import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const raw = localStorage.getItem('taskflow.auth');
  if (!raw) return next(req);
  try {
    const token = JSON.parse(raw).token;
    return next(req.clone({ setHeaders: { Authorization: `Bearer ${token}` } }));
  } catch { return next(req); }
};

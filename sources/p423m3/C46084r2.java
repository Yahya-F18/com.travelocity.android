package p423m3;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import okio.Segment;

/* compiled from: WindowInsetsControllerCompat.java */
/* renamed from: m3.r2 */
/* loaded from: classes.dex */
public final class C46084r2 {

    /* renamed from: a */
    public final e f185080a;

    /* compiled from: WindowInsetsControllerCompat.java */
    /* renamed from: m3.r2$a */
    public static class a extends e {

        /* renamed from: a */
        @NonNull
        public final Window f185081a;

        /* renamed from: b */
        @NonNull
        public final C46078q0 f185082b;

        public a(@NonNull Window window, @NonNull C46078q0 c46078q0) {
            this.f185081a = window;
            this.f185082b = c46078q0;
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: a */
        public void mo145427a(int i14) {
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if ((i14 & i15) != 0) {
                    m145429g(i15);
                }
            }
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: f */
        public void mo145428f(int i14) {
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if ((i14 & i15) != 0) {
                    m145432j(i15);
                }
            }
        }

        /* renamed from: g */
        public final void m145429g(int i14) {
            if (i14 == 1) {
                m145430h(4);
            } else if (i14 == 2) {
                m145430h(2);
            } else {
                if (i14 != 8) {
                    return;
                }
                this.f185082b.m145373a();
            }
        }

        /* renamed from: h */
        public void m145430h(int i14) {
            View decorView = this.f185081a.getDecorView();
            decorView.setSystemUiVisibility(i14 | decorView.getSystemUiVisibility());
        }

        /* renamed from: i */
        public void m145431i(int i14) {
            this.f185081a.addFlags(i14);
        }

        /* renamed from: j */
        public final void m145432j(int i14) {
            if (i14 == 1) {
                m145433k(4);
                m145434l(1024);
            } else if (i14 == 2) {
                m145433k(2);
            } else {
                if (i14 != 8) {
                    return;
                }
                this.f185082b.m145374b();
            }
        }

        /* renamed from: k */
        public void m145433k(int i14) {
            View decorView = this.f185081a.getDecorView();
            decorView.setSystemUiVisibility((~i14) & decorView.getSystemUiVisibility());
        }

        /* renamed from: l */
        public void m145434l(int i14) {
            this.f185081a.clearFlags(i14);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* renamed from: m3.r2$b */
    public static class b extends a {
        public b(@NonNull Window window, @NonNull C46078q0 c46078q0) {
            super(window, c46078q0);
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: c */
        public boolean mo145435c() {
            return (this.f185081a.getDecorView().getSystemUiVisibility() & Segment.SIZE) != 0;
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: e */
        public void mo145436e(boolean z14) {
            if (!z14) {
                m145433k(Segment.SIZE);
                return;
            }
            m145434l(67108864);
            m145431i(Integer.MIN_VALUE);
            m145430h(Segment.SIZE);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* renamed from: m3.r2$c */
    public static class c extends b {
        public c(@NonNull Window window, @NonNull C46078q0 c46078q0) {
            super(window, c46078q0);
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: b */
        public boolean mo145437b() {
            return (this.f185081a.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: d */
        public void mo145438d(boolean z14) {
            if (!z14) {
                m145433k(16);
                return;
            }
            m145434l(134217728);
            m145431i(Integer.MIN_VALUE);
            m145430h(16);
        }
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* renamed from: m3.r2$e */
    public static class e {
        /* renamed from: a */
        public void mo145427a(int i14) {
            throw null;
        }

        /* renamed from: b */
        public boolean mo145437b() {
            throw null;
        }

        /* renamed from: c */
        public boolean mo145435c() {
            throw null;
        }

        /* renamed from: d */
        public void mo145438d(boolean z14) {
            throw null;
        }

        /* renamed from: e */
        public void mo145436e(boolean z14) {
            throw null;
        }

        /* renamed from: f */
        public void mo145428f(int i14) {
            throw null;
        }
    }

    @Deprecated
    public C46084r2(@NonNull WindowInsetsController windowInsetsController) {
        this.f185080a = new d(windowInsetsController, this, new C46078q0(windowInsetsController));
    }

    @NonNull
    @Deprecated
    /* renamed from: g */
    public static C46084r2 m145420g(@NonNull WindowInsetsController windowInsetsController) {
        return new C46084r2(windowInsetsController);
    }

    /* renamed from: a */
    public void m145421a(int i14) {
        this.f185080a.mo145427a(i14);
    }

    /* renamed from: b */
    public boolean m145422b() {
        return this.f185080a.mo145437b();
    }

    /* renamed from: c */
    public boolean m145423c() {
        return this.f185080a.mo145435c();
    }

    /* renamed from: d */
    public void m145424d(boolean z14) {
        this.f185080a.mo145438d(z14);
    }

    /* renamed from: e */
    public void m145425e(boolean z14) {
        this.f185080a.mo145436e(z14);
    }

    /* renamed from: f */
    public void m145426f(int i14) {
        this.f185080a.mo145428f(i14);
    }

    /* compiled from: WindowInsetsControllerCompat.java */
    /* renamed from: m3.r2$d */
    public static class d extends e {

        /* renamed from: a */
        public final C46084r2 f185083a;

        /* renamed from: b */
        public final WindowInsetsController f185084b;

        /* renamed from: c */
        public final C46078q0 f185085c;

        /* renamed from: d */
        public final C1739a1<Object, WindowInsetsController.OnControllableInsetsChangedListener> f185086d;

        /* renamed from: e */
        public Window f185087e;

        public d(@NonNull Window window, @NonNull C46084r2 c46084r2, @NonNull C46078q0 c46078q0) {
            this(window.getInsetsController(), c46084r2, c46078q0);
            this.f185087e = window;
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: a */
        public void mo145427a(int i14) {
            if ((i14 & 8) != 0) {
                this.f185085c.m145373a();
            }
            this.f185084b.hide(i14 & (-9));
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: b */
        public boolean mo145437b() {
            this.f185084b.setSystemBarsAppearance(0, 0);
            return (this.f185084b.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: c */
        public boolean mo145435c() {
            this.f185084b.setSystemBarsAppearance(0, 0);
            return (this.f185084b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: d */
        public void mo145438d(boolean z14) {
            if (z14) {
                if (this.f185087e != null) {
                    m145439g(16);
                }
                this.f185084b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f185087e != null) {
                    m145440h(16);
                }
                this.f185084b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: e */
        public void mo145436e(boolean z14) {
            if (z14) {
                if (this.f185087e != null) {
                    m145439g(Segment.SIZE);
                }
                this.f185084b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f185087e != null) {
                    m145440h(Segment.SIZE);
                }
                this.f185084b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // p423m3.C46084r2.e
        /* renamed from: f */
        public void mo145428f(int i14) {
            if ((i14 & 8) != 0) {
                this.f185085c.m145374b();
            }
            this.f185084b.show(i14 & (-9));
        }

        /* renamed from: g */
        public void m145439g(int i14) {
            View decorView = this.f185087e.getDecorView();
            decorView.setSystemUiVisibility(i14 | decorView.getSystemUiVisibility());
        }

        /* renamed from: h */
        public void m145440h(int i14) {
            View decorView = this.f185087e.getDecorView();
            decorView.setSystemUiVisibility((~i14) & decorView.getSystemUiVisibility());
        }

        public d(@NonNull WindowInsetsController windowInsetsController, @NonNull C46084r2 c46084r2, @NonNull C46078q0 c46078q0) {
            this.f185086d = new C1739a1<>();
            this.f185084b = windowInsetsController;
            this.f185083a = c46084r2;
            this.f185085c = c46078q0;
        }
    }

    public C46084r2(@NonNull Window window, @NonNull View view) {
        C46078q0 c46078q0 = new C46078q0(view);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f185080a = new d(window, this, c46078q0);
        } else {
            this.f185080a = new c(window, c46078q0);
        }
    }
}

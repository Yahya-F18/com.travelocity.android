package androidx.recyclerview.widget;

import android.view.View;

/* compiled from: ViewBoundsCheck.java */
/* renamed from: androidx.recyclerview.widget.w */
/* loaded from: classes12.dex */
public class C4717w {

    /* renamed from: a */
    public final b f26034a;

    /* renamed from: b */
    public a f26035b = new a();

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: androidx.recyclerview.widget.w$a */
    public static class a {

        /* renamed from: a */
        public int f26036a = 0;

        /* renamed from: b */
        public int f26037b;

        /* renamed from: c */
        public int f26038c;

        /* renamed from: d */
        public int f26039d;

        /* renamed from: e */
        public int f26040e;

        /* renamed from: a */
        public void m22614a(int i14) {
            this.f26036a = i14 | this.f26036a;
        }

        /* renamed from: b */
        public boolean m22615b() {
            int i14 = this.f26036a;
            if ((i14 & 7) != 0 && (i14 & m22616c(this.f26039d, this.f26037b)) == 0) {
                return false;
            }
            int i15 = this.f26036a;
            if ((i15 & 112) != 0 && (i15 & (m22616c(this.f26039d, this.f26038c) << 4)) == 0) {
                return false;
            }
            int i16 = this.f26036a;
            if ((i16 & 1792) != 0 && (i16 & (m22616c(this.f26040e, this.f26037b) << 8)) == 0) {
                return false;
            }
            int i17 = this.f26036a;
            return (i17 & 28672) == 0 || ((m22616c(this.f26040e, this.f26038c) << 12) & i17) != 0;
        }

        /* renamed from: c */
        public int m22616c(int i14, int i15) {
            if (i14 > i15) {
                return 1;
            }
            return i14 == i15 ? 2 : 4;
        }

        /* renamed from: d */
        public void m22617d() {
            this.f26036a = 0;
        }

        /* renamed from: e */
        public void m22618e(int i14, int i15, int i16, int i17) {
            this.f26037b = i14;
            this.f26038c = i15;
            this.f26039d = i16;
            this.f26040e = i17;
        }
    }

    /* compiled from: ViewBoundsCheck.java */
    /* renamed from: androidx.recyclerview.widget.w$b */
    public interface b {
        /* renamed from: a */
        View mo22255a(int i14);

        /* renamed from: b */
        int mo22256b();

        /* renamed from: c */
        int mo22257c();

        /* renamed from: d */
        int mo22258d(View view);

        /* renamed from: e */
        int mo22259e(View view);
    }

    public C4717w(b bVar) {
        this.f26034a = bVar;
    }

    /* renamed from: a */
    public View m22612a(int i14, int i15, int i16, int i17) {
        int iMo22256b = this.f26034a.mo22256b();
        int iMo22257c = this.f26034a.mo22257c();
        int i18 = i15 > i14 ? 1 : -1;
        View view = null;
        while (i14 != i15) {
            View viewMo22255a = this.f26034a.mo22255a(i14);
            this.f26035b.m22618e(iMo22256b, iMo22257c, this.f26034a.mo22258d(viewMo22255a), this.f26034a.mo22259e(viewMo22255a));
            if (i16 != 0) {
                this.f26035b.m22617d();
                this.f26035b.m22614a(i16);
                if (this.f26035b.m22615b()) {
                    return viewMo22255a;
                }
            }
            if (i17 != 0) {
                this.f26035b.m22617d();
                this.f26035b.m22614a(i17);
                if (this.f26035b.m22615b()) {
                    view = viewMo22255a;
                }
            }
            i14 += i18;
        }
        return view;
    }

    /* renamed from: b */
    public boolean m22613b(View view, int i14) {
        this.f26035b.m22618e(this.f26034a.mo22256b(), this.f26034a.mo22257c(), this.f26034a.mo22258d(view), this.f26034a.mo22259e(view));
        if (i14 == 0) {
            return false;
        }
        this.f26035b.m22617d();
        this.f26035b.m22614a(i14);
        return this.f26035b.m22615b();
    }
}

package p200e5;

import android.view.View;

/* compiled from: AdOverlayInfo.java */
/* renamed from: e5.a */
/* loaded from: classes.dex */
public final class C23995a {

    /* renamed from: a */
    public final View f84248a;

    /* renamed from: b */
    public final int f84249b;

    /* renamed from: c */
    public final String f84250c;

    /* compiled from: AdOverlayInfo.java */
    /* renamed from: e5.a$a */
    public static final class a {

        /* renamed from: a */
        public final View f84251a;

        /* renamed from: b */
        public final int f84252b;

        /* renamed from: c */
        public String f84253c;

        public a(View view, int i14) {
            this.f84251a = view;
            this.f84252b = i14;
        }

        /* renamed from: a */
        public C23995a m70494a() {
            return new C23995a(this.f84251a, this.f84252b, this.f84253c);
        }

        /* renamed from: b */
        public a m70495b(String str) {
            this.f84253c = str;
            return this;
        }
    }

    @Deprecated
    public C23995a(View view, int i14, String str) {
        this.f84248a = view;
        this.f84249b = i14;
        this.f84250c = str;
    }
}

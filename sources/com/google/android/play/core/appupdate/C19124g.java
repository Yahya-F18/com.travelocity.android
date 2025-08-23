package com.google.android.play.core.appupdate;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.g */
/* loaded from: classes10.dex */
public final class C19124g {

    /* renamed from: a */
    public C19159m f63244a;

    public /* synthetic */ C19124g(C19123f c19123f) {
    }

    /* renamed from: a */
    public final InterfaceC19122e m52135a() {
        C19159m c19159m = this.f63244a;
        if (c19159m != null) {
            return new C19119b0(c19159m, null);
        }
        throw new IllegalStateException(String.valueOf(C19159m.class.getCanonicalName()).concat(" must be set"));
    }

    /* renamed from: b */
    public final C19124g m52136b(C19159m c19159m) {
        this.f63244a = c19159m;
        return this;
    }
}

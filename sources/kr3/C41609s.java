package kr3;

import lr3.InterfaceC45132b;

/* compiled from: FeaturesImpl.java */
/* renamed from: kr3.s */
/* loaded from: classes11.dex */
public final class C41609s implements InterfaceC45132b {

    /* renamed from: b */
    public static InterfaceC45132b f165415b;

    /* renamed from: a */
    public boolean f165416a = true;

    /* renamed from: c */
    public static InterfaceC45132b m131176c() {
        if (f165415b == null) {
            f165415b = new C41609s();
        }
        return f165415b;
    }

    @Override // lr3.InterfaceC45132b
    /* renamed from: a */
    public boolean mo131177a() {
        return this.f165416a;
    }

    @Override // lr3.InterfaceC45132b
    /* renamed from: b */
    public void mo131178b(boolean z14) {
        this.f165416a = z14;
    }
}

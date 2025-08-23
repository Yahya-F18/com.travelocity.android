package p769y9;

import java.util.Collections;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* renamed from: y9.q */
/* loaded from: classes12.dex */
public class C85109q<K, A> extends AbstractC85093a<K, A> {

    /* renamed from: i */
    public final A f350385i;

    public C85109q(C36310c<A> c36310c) {
        this(c36310c, null);
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: c */
    public float mo267547c() {
        return 1.0f;
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: h */
    public A mo267552h() {
        C36310c<A> c36310c = this.f350327e;
        A a14 = this.f350385i;
        return c36310c.m108602b(0.0f, 0.0f, a14, a14, m267550f(), m267550f(), m267550f());
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: i */
    public A mo267553i(C36308a<K> c36308a, float f14) {
        return mo267552h();
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: k */
    public void mo267555k() {
        if (this.f350327e != null) {
            super.mo267555k();
        }
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: m */
    public void mo267557m(float f14) {
        this.f350326d = f14;
    }

    public C85109q(C36310c<A> c36310c, A a14) {
        super(Collections.EMPTY_LIST);
        m267558n(c36310c);
        this.f350385i = a14;
    }
}

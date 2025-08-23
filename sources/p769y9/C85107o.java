package p769y9;

import ba.C6259b;
import java.util.List;
import p341ja.C36308a;
import p341ja.C36309b;
import p341ja.C36310c;

/* compiled from: TextKeyframeAnimation.java */
/* renamed from: y9.o */
/* loaded from: classes12.dex */
public class C85107o extends AbstractC85099g<C6259b> {

    /* compiled from: TextKeyframeAnimation.java */
    /* renamed from: y9.o$a */
    public class a extends C36310c<C6259b> {

        /* renamed from: d */
        public final /* synthetic */ C36309b f350367d;

        /* renamed from: e */
        public final /* synthetic */ C36310c f350368e;

        /* renamed from: f */
        public final /* synthetic */ C6259b f350369f;

        public a(C36309b c36309b, C36310c c36310c, C6259b c6259b) {
            this.f350367d = c36309b;
            this.f350368e = c36310c;
            this.f350369f = c6259b;
        }

        @Override // p341ja.C36310c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C6259b mo108601a(C36309b<C6259b> c36309b) {
            this.f350367d.m108600h(c36309b.m108598f(), c36309b.m108593a(), c36309b.m108599g().f32534a, c36309b.m108594b().f32534a, c36309b.m108596d(), c36309b.m108595c(), c36309b.m108597e());
            String str = (String) this.f350368e.mo108601a(this.f350367d);
            C6259b c6259bM108594b = c36309b.m108595c() == 1.0f ? c36309b.m108594b() : c36309b.m108599g();
            this.f350369f.m27515a(str, c6259bM108594b.f32535b, c6259bM108594b.f32536c, c6259bM108594b.f32537d, c6259bM108594b.f32538e, c6259bM108594b.f32539f, c6259bM108594b.f32540g, c6259bM108594b.f32541h, c6259bM108594b.f32542i, c6259bM108594b.f32543j, c6259bM108594b.f32544k, c6259bM108594b.f32545l, c6259bM108594b.f32546m);
            return this.f350369f;
        }
    }

    public C85107o(List<C36308a<C6259b>> list) {
        super(list);
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C6259b mo267553i(C36308a<C6259b> c36308a, float f14) {
        C6259b c6259b;
        C36310c<A> c36310c = this.f350327e;
        if (c36310c == 0) {
            return (f14 != 1.0f || (c6259b = c36308a.f139357c) == null) ? c36308a.f139356b : c6259b;
        }
        float f15 = c36308a.f139361g;
        Float f16 = c36308a.f139362h;
        float fFloatValue = f16 == null ? Float.MAX_VALUE : f16.floatValue();
        C6259b c6259b2 = c36308a.f139356b;
        C6259b c6259b3 = c6259b2;
        C6259b c6259b4 = c36308a.f139357c;
        return (C6259b) c36310c.m108602b(f15, fFloatValue, c6259b3, c6259b4 == null ? c6259b2 : c6259b4, f14, m267548d(), m267550f());
    }

    /* renamed from: q */
    public void m267598q(C36310c<String> c36310c) {
        super.m267558n(new a(new C36309b(), c36310c, new C6259b()));
    }
}

package p769y9;

import android.graphics.Color;
import android.graphics.Paint;
import ga.C29177j;
import p205ea.AbstractC24350b;
import p341ja.C36309b;
import p341ja.C36310c;
import p769y9.AbstractC85093a;

/* compiled from: DropShadowKeyframeAnimation.java */
/* renamed from: y9.c */
/* loaded from: classes12.dex */
public class C85095c implements AbstractC85093a.b {

    /* renamed from: a */
    public final AbstractC85093a.b f350337a;

    /* renamed from: b */
    public final AbstractC85093a<Integer, Integer> f350338b;

    /* renamed from: c */
    public final AbstractC85093a<Float, Float> f350339c;

    /* renamed from: d */
    public final AbstractC85093a<Float, Float> f350340d;

    /* renamed from: e */
    public final AbstractC85093a<Float, Float> f350341e;

    /* renamed from: f */
    public final AbstractC85093a<Float, Float> f350342f;

    /* renamed from: g */
    public boolean f350343g = true;

    /* compiled from: DropShadowKeyframeAnimation.java */
    /* renamed from: y9.c$a */
    public class a extends C36310c<Float> {

        /* renamed from: d */
        public final /* synthetic */ C36310c f350344d;

        public a(C36310c c36310c) {
            this.f350344d = c36310c;
        }

        @Override // p341ja.C36310c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo108601a(C36309b<Float> c36309b) {
            Float f14 = (Float) this.f350344d.mo108601a(c36309b);
            if (f14 == null) {
                return null;
            }
            return Float.valueOf(f14.floatValue() * 2.55f);
        }
    }

    public C85095c(AbstractC85093a.b bVar, AbstractC24350b abstractC24350b, C29177j c29177j) {
        this.f350337a = bVar;
        AbstractC85093a<Integer, Integer> abstractC85093aMo32148i = c29177j.m86852a().mo32148i();
        this.f350338b = abstractC85093aMo32148i;
        abstractC85093aMo32148i.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        AbstractC85093a<Float, Float> abstractC85093aMo32148i2 = c29177j.m86855d().mo32148i();
        this.f350339c = abstractC85093aMo32148i2;
        abstractC85093aMo32148i2.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        AbstractC85093a<Float, Float> abstractC85093aMo32148i3 = c29177j.m86853b().mo32148i();
        this.f350340d = abstractC85093aMo32148i3;
        abstractC85093aMo32148i3.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
        AbstractC85093a<Float, Float> abstractC85093aMo32148i4 = c29177j.m86854c().mo32148i();
        this.f350341e = abstractC85093aMo32148i4;
        abstractC85093aMo32148i4.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i4);
        AbstractC85093a<Float, Float> abstractC85093aMo32148i5 = c29177j.m86856e().mo32148i();
        this.f350342f = abstractC85093aMo32148i5;
        abstractC85093aMo32148i5.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i5);
    }

    /* renamed from: a */
    public void m267568a(Paint paint) {
        if (this.f350343g) {
            this.f350343g = false;
            double dFloatValue = this.f350340d.mo267552h().floatValue() * 0.017453292519943295d;
            float fFloatValue = this.f350341e.mo267552h().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f350338b.mo267552h().intValue();
            paint.setShadowLayer(this.f350342f.mo267552h().floatValue(), fSin, fCos, Color.argb(Math.round(this.f350339c.mo267552h().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* renamed from: b */
    public void m267569b(C36310c<Integer> c36310c) {
        this.f350338b.m267558n(c36310c);
    }

    /* renamed from: c */
    public void m267570c(C36310c<Float> c36310c) {
        this.f350340d.m267558n(c36310c);
    }

    /* renamed from: d */
    public void m267571d(C36310c<Float> c36310c) {
        this.f350341e.m267558n(c36310c);
    }

    /* renamed from: e */
    public void m267572e(C36310c<Float> c36310c) {
        if (c36310c == null) {
            this.f350339c.m267558n(null);
        } else {
            this.f350339c.m267558n(new a(c36310c));
        }
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f350343g = true;
        this.f350337a.mo71954f();
    }

    /* renamed from: g */
    public void m267573g(C36310c<Float> c36310c) {
        this.f350342f.m267558n(c36310c);
    }
}

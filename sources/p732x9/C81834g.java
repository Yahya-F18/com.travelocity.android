package p732x9;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import ba.C6262e;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.List;
import p174da.C21403o;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p341ja.C36310c;
import p697w9.C79009a;
import p769y9.AbstractC85093a;
import p769y9.C85094b;
import p769y9.C85095c;
import p769y9.C85109q;

/* compiled from: FillContent.java */
/* renamed from: x9.g */
/* loaded from: classes12.dex */
public class C81834g implements InterfaceC81832e, AbstractC85093a.b, InterfaceC81838k {

    /* renamed from: a */
    public final Path f338446a;

    /* renamed from: b */
    public final Paint f338447b;

    /* renamed from: c */
    public final AbstractC24350b f338448c;

    /* renamed from: d */
    public final String f338449d;

    /* renamed from: e */
    public final boolean f338450e;

    /* renamed from: f */
    public final List<InterfaceC81840m> f338451f;

    /* renamed from: g */
    public final AbstractC85093a<Integer, Integer> f338452g;

    /* renamed from: h */
    public final AbstractC85093a<Integer, Integer> f338453h;

    /* renamed from: i */
    public AbstractC85093a<ColorFilter, ColorFilter> f338454i;

    /* renamed from: j */
    public final LottieDrawable f338455j;

    /* renamed from: k */
    public AbstractC85093a<Float, Float> f338456k;

    /* renamed from: l */
    public float f338457l;

    /* renamed from: m */
    public C85095c f338458m;

    public C81834g(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21403o c21403o) {
        Path path = new Path();
        this.f338446a = path;
        this.f338447b = new C79009a(1);
        this.f338451f = new ArrayList();
        this.f338448c = abstractC24350b;
        this.f338449d = c21403o.m62852d();
        this.f338450e = c21403o.m62854f();
        this.f338455j = lottieDrawable;
        if (abstractC24350b.mo71985v() != null) {
            AbstractC85093a<Float, Float> abstractC85093aMo32148i = abstractC24350b.mo71985v().m62775a().mo32148i();
            this.f338456k = abstractC85093aMo32148i;
            abstractC85093aMo32148i.m267545a(this);
            abstractC24350b.m71973i(this.f338456k);
        }
        if (abstractC24350b.mo71987x() != null) {
            this.f338458m = new C85095c(this, abstractC24350b, abstractC24350b.mo71987x());
        }
        if (c21403o.m62850b() == null || c21403o.m62853e() == null) {
            this.f338452g = null;
            this.f338453h = null;
            return;
        }
        path.setFillType(c21403o.m62851c());
        AbstractC85093a<Integer, Integer> abstractC85093aMo32148i2 = c21403o.m62850b().mo32148i();
        this.f338452g = abstractC85093aMo32148i2;
        abstractC85093aMo32148i2.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        AbstractC85093a<Integer, Integer> abstractC85093aMo32148i3 = c21403o.m62853e().mo32148i();
        this.f338453h = abstractC85093aMo32148i3;
        abstractC85093aMo32148i3.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        C85095c c85095c;
        C85095c c85095c2;
        C85095c c85095c3;
        C85095c c85095c4;
        C85095c c85095c5;
        if (t14 == InterfaceC8626k0.f43677a) {
            this.f338452g.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43680d) {
            this.f338453h.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43672K) {
            AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338454i;
            if (abstractC85093a != null) {
                this.f338448c.m71962F(abstractC85093a);
            }
            if (c36310c == null) {
                this.f338454i = null;
                return;
            }
            C85109q c85109q = new C85109q(c36310c);
            this.f338454i = c85109q;
            c85109q.m267545a(this);
            this.f338448c.m71973i(this.f338454i);
            return;
        }
        if (t14 == InterfaceC8626k0.f43686j) {
            AbstractC85093a<Float, Float> abstractC85093a2 = this.f338456k;
            if (abstractC85093a2 != null) {
                abstractC85093a2.m267558n(c36310c);
                return;
            }
            C85109q c85109q2 = new C85109q(c36310c);
            this.f338456k = c85109q2;
            c85109q2.m267545a(this);
            this.f338448c.m71973i(this.f338456k);
            return;
        }
        if (t14 == InterfaceC8626k0.f43681e && (c85095c5 = this.f338458m) != null) {
            c85095c5.m267569b(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43668G && (c85095c4 = this.f338458m) != null) {
            c85095c4.m267572e(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43669H && (c85095c3 = this.f338458m) != null) {
            c85095c3.m267570c(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43670I && (c85095c2 = this.f338458m) != null) {
            c85095c2.m267571d(c36310c);
        } else {
            if (t14 != InterfaceC8626k0.f43671J || (c85095c = this.f338458m) == null) {
                return;
            }
            c85095c.m267573g(c36310c);
        }
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        this.f338446a.reset();
        for (int i14 = 0; i14 < this.f338451f.size(); i14++) {
            this.f338446a.addPath(this.f338451f.get(i14).getPath(), matrix);
        }
        this.f338446a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        if (this.f338450e) {
            return;
        }
        C8608c.m34835a("FillContent#draw");
        this.f338447b.setColor((C33943g.m100995c((int) ((((i14 / 255.0f) * this.f338453h.mo267552h().intValue()) / 100.0f) * 255.0f), 0, SuggestionResultType.REGION) << 24) | (((C85094b) this.f338452g).m267565p() & 16777215));
        AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338454i;
        if (abstractC85093a != null) {
            this.f338447b.setColorFilter(abstractC85093a.mo267552h());
        }
        AbstractC85093a<Float, Float> abstractC85093a2 = this.f338456k;
        if (abstractC85093a2 != null) {
            float fFloatValue = abstractC85093a2.mo267552h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f338447b.setMaskFilter(null);
            } else if (fFloatValue != this.f338457l) {
                this.f338447b.setMaskFilter(this.f338448c.m71986w(fFloatValue));
            }
            this.f338457l = fFloatValue;
        }
        C85095c c85095c = this.f338458m;
        if (c85095c != null) {
            c85095c.m267568a(this.f338447b);
        }
        this.f338446a.reset();
        for (int i15 = 0; i15 < this.f338451f.size(); i15++) {
            this.f338446a.addPath(this.f338451f.get(i15).getPath(), matrix);
        }
        canvas.drawPath(this.f338446a, this.f338447b);
        C8608c.m34836b("FillContent#draw");
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f338455j.invalidateSelf();
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        for (int i14 = 0; i14 < list2.size(); i14++) {
            InterfaceC81830c interfaceC81830c = list2.get(i14);
            if (interfaceC81830c instanceof InterfaceC81840m) {
                this.f338451f.add((InterfaceC81840m) interfaceC81830c);
            }
        }
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338449d;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
    }
}

package p732x9;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import ba.C6262e;
import ca.C7781b;
import ca.C7783d;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.List;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p315ia.C33944h;
import p341ja.C36310c;
import p697w9.C79009a;
import p769y9.AbstractC85093a;
import p769y9.C85095c;
import p769y9.C85096d;
import p769y9.C85098f;
import p769y9.C85109q;

/* compiled from: BaseStrokeContent.java */
/* renamed from: x9.a */
/* loaded from: classes12.dex */
public abstract class AbstractC81828a implements AbstractC85093a.b, InterfaceC81838k, InterfaceC81832e {

    /* renamed from: e */
    public final LottieDrawable f338411e;

    /* renamed from: f */
    public final AbstractC24350b f338412f;

    /* renamed from: h */
    public final float[] f338414h;

    /* renamed from: i */
    public final Paint f338415i;

    /* renamed from: j */
    public final AbstractC85093a<?, Float> f338416j;

    /* renamed from: k */
    public final AbstractC85093a<?, Integer> f338417k;

    /* renamed from: l */
    public final List<AbstractC85093a<?, Float>> f338418l;

    /* renamed from: m */
    public final AbstractC85093a<?, Float> f338419m;

    /* renamed from: n */
    public AbstractC85093a<ColorFilter, ColorFilter> f338420n;

    /* renamed from: o */
    public AbstractC85093a<Float, Float> f338421o;

    /* renamed from: p */
    public float f338422p;

    /* renamed from: q */
    public C85095c f338423q;

    /* renamed from: a */
    public final PathMeasure f338407a = new PathMeasure();

    /* renamed from: b */
    public final Path f338408b = new Path();

    /* renamed from: c */
    public final Path f338409c = new Path();

    /* renamed from: d */
    public final RectF f338410d = new RectF();

    /* renamed from: g */
    public final List<b> f338413g = new ArrayList();

    /* compiled from: BaseStrokeContent.java */
    /* renamed from: x9.a$b */
    public static final class b {

        /* renamed from: a */
        public final List<InterfaceC81840m> f338424a;

        /* renamed from: b */
        public final C81848u f338425b;

        public b(C81848u c81848u) {
            this.f338424a = new ArrayList();
            this.f338425b = c81848u;
        }
    }

    public AbstractC81828a(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, Paint.Cap cap, Paint.Join join, float f14, C7783d c7783d, C7781b c7781b, List<C7781b> list, C7781b c7781b2) {
        C79009a c79009a = new C79009a(1);
        this.f338415i = c79009a;
        this.f338422p = 0.0f;
        this.f338411e = lottieDrawable;
        this.f338412f = abstractC24350b;
        c79009a.setStyle(Paint.Style.STROKE);
        c79009a.setStrokeCap(cap);
        c79009a.setStrokeJoin(join);
        c79009a.setStrokeMiter(f14);
        this.f338417k = c7783d.mo32148i();
        this.f338416j = c7781b.mo32148i();
        if (c7781b2 == null) {
            this.f338419m = null;
        } else {
            this.f338419m = c7781b2.mo32148i();
        }
        this.f338418l = new ArrayList(list.size());
        this.f338414h = new float[list.size()];
        for (int i14 = 0; i14 < list.size(); i14++) {
            this.f338418l.add(list.get(i14).mo32148i());
        }
        abstractC24350b.m71973i(this.f338417k);
        abstractC24350b.m71973i(this.f338416j);
        for (int i15 = 0; i15 < this.f338418l.size(); i15++) {
            abstractC24350b.m71973i(this.f338418l.get(i15));
        }
        AbstractC85093a<?, Float> abstractC85093a = this.f338419m;
        if (abstractC85093a != null) {
            abstractC24350b.m71973i(abstractC85093a);
        }
        this.f338417k.m267545a(this);
        this.f338416j.m267545a(this);
        for (int i16 = 0; i16 < list.size(); i16++) {
            this.f338418l.get(i16).m267545a(this);
        }
        AbstractC85093a<?, Float> abstractC85093a2 = this.f338419m;
        if (abstractC85093a2 != null) {
            abstractC85093a2.m267545a(this);
        }
        if (abstractC24350b.mo71985v() != null) {
            AbstractC85093a<Float, Float> abstractC85093aMo32148i = abstractC24350b.mo71985v().m62775a().mo32148i();
            this.f338421o = abstractC85093aMo32148i;
            abstractC85093aMo32148i.m267545a(this);
            abstractC24350b.m71973i(this.f338421o);
        }
        if (abstractC24350b.mo71987x() != null) {
            this.f338423q = new C85095c(this, abstractC24350b, abstractC24350b.mo71987x());
        }
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        C85095c c85095c;
        C85095c c85095c2;
        C85095c c85095c3;
        C85095c c85095c4;
        C85095c c85095c5;
        if (t14 == InterfaceC8626k0.f43680d) {
            this.f338417k.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43695s) {
            this.f338416j.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43672K) {
            AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338420n;
            if (abstractC85093a != null) {
                this.f338412f.m71962F(abstractC85093a);
            }
            if (c36310c == null) {
                this.f338420n = null;
                return;
            }
            C85109q c85109q = new C85109q(c36310c);
            this.f338420n = c85109q;
            c85109q.m267545a(this);
            this.f338412f.m71973i(this.f338420n);
            return;
        }
        if (t14 == InterfaceC8626k0.f43686j) {
            AbstractC85093a<Float, Float> abstractC85093a2 = this.f338421o;
            if (abstractC85093a2 != null) {
                abstractC85093a2.m267558n(c36310c);
                return;
            }
            C85109q c85109q2 = new C85109q(c36310c);
            this.f338421o = c85109q2;
            c85109q2.m267545a(this);
            this.f338412f.m71973i(this.f338421o);
            return;
        }
        if (t14 == InterfaceC8626k0.f43681e && (c85095c5 = this.f338423q) != null) {
            c85095c5.m267569b(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43668G && (c85095c4 = this.f338423q) != null) {
            c85095c4.m267572e(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43669H && (c85095c3 = this.f338423q) != null) {
            c85095c3.m267570c(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43670I && (c85095c2 = this.f338423q) != null) {
            c85095c2.m267571d(c36310c);
        } else {
            if (t14 != InterfaceC8626k0.f43671J || (c85095c = this.f338423q) == null) {
                return;
            }
            c85095c.m267573g(c36310c);
        }
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        C8608c.m34835a("StrokeContent#getBounds");
        this.f338408b.reset();
        for (int i14 = 0; i14 < this.f338413g.size(); i14++) {
            b bVar = this.f338413g.get(i14);
            for (int i15 = 0; i15 < bVar.f338424a.size(); i15++) {
                this.f338408b.addPath(((InterfaceC81840m) bVar.f338424a.get(i15)).getPath(), matrix);
            }
        }
        this.f338408b.computeBounds(this.f338410d, false);
        float fM267575p = ((C85096d) this.f338416j).m267575p();
        RectF rectF2 = this.f338410d;
        float f14 = fM267575p / 2.0f;
        rectF2.set(rectF2.left - f14, rectF2.top - f14, rectF2.right + f14, rectF2.bottom + f14);
        rectF.set(this.f338410d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C8608c.m34836b("StrokeContent#getBounds");
    }

    /* renamed from: d */
    public final void m259210d(Matrix matrix) {
        C8608c.m34835a("StrokeContent#applyDashPattern");
        if (this.f338418l.isEmpty()) {
            C8608c.m34836b("StrokeContent#applyDashPattern");
            return;
        }
        float fM101010g = C33944h.m101010g(matrix);
        for (int i14 = 0; i14 < this.f338418l.size(); i14++) {
            this.f338414h[i14] = this.f338418l.get(i14).mo267552h().floatValue();
            if (i14 % 2 == 0) {
                float[] fArr = this.f338414h;
                if (fArr[i14] < 1.0f) {
                    fArr[i14] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f338414h;
                if (fArr2[i14] < 0.1f) {
                    fArr2[i14] = 0.1f;
                }
            }
            float[] fArr3 = this.f338414h;
            fArr3[i14] = fArr3[i14] * fM101010g;
        }
        AbstractC85093a<?, Float> abstractC85093a = this.f338419m;
        this.f338415i.setPathEffect(new DashPathEffect(this.f338414h, abstractC85093a == null ? 0.0f : fM101010g * abstractC85093a.mo267552h().floatValue()));
        C8608c.m34836b("StrokeContent#applyDashPattern");
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        C8608c.m34835a("StrokeContent#draw");
        if (C33944h.m101011h(matrix)) {
            C8608c.m34836b("StrokeContent#draw");
            return;
        }
        this.f338415i.setAlpha(C33943g.m100995c((int) ((((i14 / 255.0f) * ((C85098f) this.f338417k).m267579p()) / 100.0f) * 255.0f), 0, SuggestionResultType.REGION));
        this.f338415i.setStrokeWidth(((C85096d) this.f338416j).m267575p() * C33944h.m101010g(matrix));
        if (this.f338415i.getStrokeWidth() <= 0.0f) {
            C8608c.m34836b("StrokeContent#draw");
            return;
        }
        m259210d(matrix);
        AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338420n;
        if (abstractC85093a != null) {
            this.f338415i.setColorFilter(abstractC85093a.mo267552h());
        }
        AbstractC85093a<Float, Float> abstractC85093a2 = this.f338421o;
        if (abstractC85093a2 != null) {
            float fFloatValue = abstractC85093a2.mo267552h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f338415i.setMaskFilter(null);
            } else if (fFloatValue != this.f338422p) {
                this.f338415i.setMaskFilter(this.f338412f.m71986w(fFloatValue));
            }
            this.f338422p = fFloatValue;
        }
        C85095c c85095c = this.f338423q;
        if (c85095c != null) {
            c85095c.m267568a(this.f338415i);
        }
        for (int i15 = 0; i15 < this.f338413g.size(); i15++) {
            b bVar = this.f338413g.get(i15);
            if (bVar.f338425b != null) {
                m259211i(canvas, bVar, matrix);
            } else {
                C8608c.m34835a("StrokeContent#buildPath");
                this.f338408b.reset();
                for (int size = bVar.f338424a.size() - 1; size >= 0; size--) {
                    this.f338408b.addPath(((InterfaceC81840m) bVar.f338424a.get(size)).getPath(), matrix);
                }
                C8608c.m34836b("StrokeContent#buildPath");
                C8608c.m34835a("StrokeContent#drawPath");
                canvas.drawPath(this.f338408b, this.f338415i);
                C8608c.m34836b("StrokeContent#drawPath");
            }
        }
        C8608c.m34836b("StrokeContent#draw");
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f338411e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo71972g(java.util.List<p732x9.InterfaceC81830c> r8, java.util.List<p732x9.InterfaceC81830c> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            x9.c r3 = (p732x9.InterfaceC81830c) r3
            boolean r4 = r3 instanceof p732x9.C81848u
            if (r4 == 0) goto L1f
            x9.u r3 = (p732x9.C81848u) r3
            da.s$a r4 = r3.m259248j()
            da.s$a r5 = p174da.C21407s.a.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.m259244a(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            x9.c r3 = (p732x9.InterfaceC81830c) r3
            boolean r4 = r3 instanceof p732x9.C81848u
            if (r4 == 0) goto L55
            r4 = r3
            x9.u r4 = (p732x9.C81848u) r4
            da.s$a r5 = r4.m259248j()
            da.s$a r6 = p174da.C21407s.a.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<x9.a$b> r3 = r7.f338413g
            r3.add(r0)
        L4c:
            x9.a$b r0 = new x9.a$b
            r0.<init>(r4)
            r4.m259244a(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof p732x9.InterfaceC81840m
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            x9.a$b r0 = new x9.a$b
            r0.<init>(r2)
        L60:
            java.util.List r4 = p732x9.AbstractC81828a.b.m259212a(r0)
            x9.m r3 = (p732x9.InterfaceC81840m) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<x9.a$b> r7 = r7.f338413g
            r7.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p732x9.AbstractC81828a.mo71972g(java.util.List, java.util.List):void");
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m259211i(android.graphics.Canvas r17, p732x9.AbstractC81828a.b r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p732x9.AbstractC81828a.m259211i(android.graphics.Canvas, x9.a$b, android.graphics.Matrix):void");
    }
}

package p732x9;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.collection.C1789y;
import ba.C6262e;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.List;
import p174da.C21392d;
import p174da.C21393e;
import p174da.EnumC21395g;
import p205ea.AbstractC24350b;
import p315ia.C33943g;
import p341ja.C36310c;
import p697w9.C79009a;
import p769y9.AbstractC85093a;
import p769y9.C85095c;
import p769y9.C85109q;

/* compiled from: GradientFillContent.java */
/* renamed from: x9.h */
/* loaded from: classes12.dex */
public class C81835h implements InterfaceC81832e, AbstractC85093a.b, InterfaceC81838k {

    /* renamed from: a */
    @NonNull
    public final String f338459a;

    /* renamed from: b */
    public final boolean f338460b;

    /* renamed from: c */
    public final AbstractC24350b f338461c;

    /* renamed from: d */
    public final C1789y<LinearGradient> f338462d = new C1789y<>();

    /* renamed from: e */
    public final C1789y<RadialGradient> f338463e = new C1789y<>();

    /* renamed from: f */
    public final Path f338464f;

    /* renamed from: g */
    public final Paint f338465g;

    /* renamed from: h */
    public final RectF f338466h;

    /* renamed from: i */
    public final List<InterfaceC81840m> f338467i;

    /* renamed from: j */
    public final EnumC21395g f338468j;

    /* renamed from: k */
    public final AbstractC85093a<C21392d, C21392d> f338469k;

    /* renamed from: l */
    public final AbstractC85093a<Integer, Integer> f338470l;

    /* renamed from: m */
    public final AbstractC85093a<PointF, PointF> f338471m;

    /* renamed from: n */
    public final AbstractC85093a<PointF, PointF> f338472n;

    /* renamed from: o */
    public AbstractC85093a<ColorFilter, ColorFilter> f338473o;

    /* renamed from: p */
    public C85109q f338474p;

    /* renamed from: q */
    public final LottieDrawable f338475q;

    /* renamed from: r */
    public final int f338476r;

    /* renamed from: s */
    public AbstractC85093a<Float, Float> f338477s;

    /* renamed from: t */
    public float f338478t;

    /* renamed from: u */
    public C85095c f338479u;

    public C81835h(LottieDrawable lottieDrawable, C8619h c8619h, AbstractC24350b abstractC24350b, C21393e c21393e) {
        Path path = new Path();
        this.f338464f = path;
        this.f338465g = new C79009a(1);
        this.f338466h = new RectF();
        this.f338467i = new ArrayList();
        this.f338478t = 0.0f;
        this.f338461c = abstractC24350b;
        this.f338459a = c21393e.m62791f();
        this.f338460b = c21393e.m62794i();
        this.f338475q = lottieDrawable;
        this.f338468j = c21393e.m62790e();
        path.setFillType(c21393e.m62788c());
        this.f338476r = (int) (c8619h.m34850d() / 32.0f);
        AbstractC85093a<C21392d, C21392d> abstractC85093aMo32148i = c21393e.m62789d().mo32148i();
        this.f338469k = abstractC85093aMo32148i;
        abstractC85093aMo32148i.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        AbstractC85093a<Integer, Integer> abstractC85093aMo32148i2 = c21393e.m62792g().mo32148i();
        this.f338470l = abstractC85093aMo32148i2;
        abstractC85093aMo32148i2.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i3 = c21393e.m62793h().mo32148i();
        this.f338471m = abstractC85093aMo32148i3;
        abstractC85093aMo32148i3.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i4 = c21393e.m62787b().mo32148i();
        this.f338472n = abstractC85093aMo32148i4;
        abstractC85093aMo32148i4.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i4);
        if (abstractC24350b.mo71985v() != null) {
            AbstractC85093a<Float, Float> abstractC85093aMo32148i5 = abstractC24350b.mo71985v().m62775a().mo32148i();
            this.f338477s = abstractC85093aMo32148i5;
            abstractC85093aMo32148i5.m267545a(this);
            abstractC24350b.m71973i(this.f338477s);
        }
        if (abstractC24350b.mo71987x() != null) {
            this.f338479u = new C85095c(this, abstractC24350b, abstractC24350b.mo71987x());
        }
    }

    /* renamed from: d */
    private int[] m259223d(int[] iArr) {
        C85109q c85109q = this.f338474p;
        if (c85109q != null) {
            Integer[] numArr = (Integer[]) c85109q.mo267552h();
            int i14 = 0;
            if (iArr.length == numArr.length) {
                while (i14 < iArr.length) {
                    iArr[i14] = numArr[i14].intValue();
                    i14++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i14 < numArr.length) {
                    iArr[i14] = numArr[i14].intValue();
                    i14++;
                }
            }
        }
        return iArr;
    }

    /* renamed from: i */
    private int m259224i() {
        int iRound = Math.round(this.f338471m.m267550f() * this.f338476r);
        int iRound2 = Math.round(this.f338472n.m267550f() * this.f338476r);
        int iRound3 = Math.round(this.f338469k.m267550f() * this.f338476r);
        int i14 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i14 = i14 * 31 * iRound2;
        }
        return iRound3 != 0 ? i14 * 31 * iRound3 : i14;
    }

    /* renamed from: j */
    private LinearGradient m259225j() {
        long jM259224i = m259224i();
        LinearGradient linearGradientM6284e = this.f338462d.m6284e(jM259224i);
        if (linearGradientM6284e != null) {
            return linearGradientM6284e;
        }
        PointF pointFMo267552h = this.f338471m.mo267552h();
        PointF pointFMo267552h2 = this.f338472n.mo267552h();
        C21392d c21392dMo267552h = this.f338469k.mo267552h();
        LinearGradient linearGradient = new LinearGradient(pointFMo267552h.x, pointFMo267552h.y, pointFMo267552h2.x, pointFMo267552h2.y, m259223d(c21392dMo267552h.m62783c()), c21392dMo267552h.m62784d(), Shader.TileMode.CLAMP);
        this.f338462d.m6288i(jM259224i, linearGradient);
        return linearGradient;
    }

    /* renamed from: k */
    private RadialGradient m259226k() {
        long jM259224i = m259224i();
        RadialGradient radialGradientM6284e = this.f338463e.m6284e(jM259224i);
        if (radialGradientM6284e != null) {
            return radialGradientM6284e;
        }
        PointF pointFMo267552h = this.f338471m.mo267552h();
        PointF pointFMo267552h2 = this.f338472n.mo267552h();
        C21392d c21392dMo267552h = this.f338469k.mo267552h();
        int[] iArrM259223d = m259223d(c21392dMo267552h.m62783c());
        float[] fArrM62784d = c21392dMo267552h.m62784d();
        float f14 = pointFMo267552h.x;
        float f15 = pointFMo267552h.y;
        float fHypot = (float) Math.hypot(pointFMo267552h2.x - f14, pointFMo267552h2.y - f15);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f14, f15, fHypot, iArrM259223d, fArrM62784d, Shader.TileMode.CLAMP);
        this.f338463e.m6288i(jM259224i, radialGradient);
        return radialGradient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        C85095c c85095c;
        C85095c c85095c2;
        C85095c c85095c3;
        C85095c c85095c4;
        C85095c c85095c5;
        if (t14 == InterfaceC8626k0.f43680d) {
            this.f338470l.m267558n(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43672K) {
            AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338473o;
            if (abstractC85093a != null) {
                this.f338461c.m71962F(abstractC85093a);
            }
            if (c36310c == null) {
                this.f338473o = null;
                return;
            }
            C85109q c85109q = new C85109q(c36310c);
            this.f338473o = c85109q;
            c85109q.m267545a(this);
            this.f338461c.m71973i(this.f338473o);
            return;
        }
        if (t14 == InterfaceC8626k0.f43673L) {
            C85109q c85109q2 = this.f338474p;
            if (c85109q2 != null) {
                this.f338461c.m71962F(c85109q2);
            }
            if (c36310c == null) {
                this.f338474p = null;
                return;
            }
            this.f338462d.m6281a();
            this.f338463e.m6281a();
            C85109q c85109q3 = new C85109q(c36310c);
            this.f338474p = c85109q3;
            c85109q3.m267545a(this);
            this.f338461c.m71973i(this.f338474p);
            return;
        }
        if (t14 == InterfaceC8626k0.f43686j) {
            AbstractC85093a<Float, Float> abstractC85093a2 = this.f338477s;
            if (abstractC85093a2 != null) {
                abstractC85093a2.m267558n(c36310c);
                return;
            }
            C85109q c85109q4 = new C85109q(c36310c);
            this.f338477s = c85109q4;
            c85109q4.m267545a(this);
            this.f338461c.m71973i(this.f338477s);
            return;
        }
        if (t14 == InterfaceC8626k0.f43681e && (c85095c5 = this.f338479u) != null) {
            c85095c5.m267569b(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43668G && (c85095c4 = this.f338479u) != null) {
            c85095c4.m267572e(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43669H && (c85095c3 = this.f338479u) != null) {
            c85095c3.m267570c(c36310c);
            return;
        }
        if (t14 == InterfaceC8626k0.f43670I && (c85095c2 = this.f338479u) != null) {
            c85095c2.m267571d(c36310c);
        } else {
            if (t14 != InterfaceC8626k0.f43671J || (c85095c = this.f338479u) == null) {
                return;
            }
            c85095c.m267573g(c36310c);
        }
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        this.f338464f.reset();
        for (int i14 = 0; i14 < this.f338467i.size(); i14++) {
            this.f338464f.addPath(this.f338467i.get(i14).getPath(), matrix);
        }
        this.f338464f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        if (this.f338460b) {
            return;
        }
        C8608c.m34835a("GradientFillContent#draw");
        this.f338464f.reset();
        for (int i15 = 0; i15 < this.f338467i.size(); i15++) {
            this.f338464f.addPath(this.f338467i.get(i15).getPath(), matrix);
        }
        this.f338464f.computeBounds(this.f338466h, false);
        Shader shaderM259225j = this.f338468j == EnumC21395g.LINEAR ? m259225j() : m259226k();
        shaderM259225j.setLocalMatrix(matrix);
        this.f338465g.setShader(shaderM259225j);
        AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f338473o;
        if (abstractC85093a != null) {
            this.f338465g.setColorFilter(abstractC85093a.mo267552h());
        }
        AbstractC85093a<Float, Float> abstractC85093a2 = this.f338477s;
        if (abstractC85093a2 != null) {
            float fFloatValue = abstractC85093a2.mo267552h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f338465g.setMaskFilter(null);
            } else if (fFloatValue != this.f338478t) {
                this.f338465g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f338478t = fFloatValue;
        }
        C85095c c85095c = this.f338479u;
        if (c85095c != null) {
            c85095c.m267568a(this.f338465g);
        }
        this.f338465g.setAlpha(C33943g.m100995c((int) ((((i14 / 255.0f) * this.f338470l.mo267552h().intValue()) / 100.0f) * 255.0f), 0, SuggestionResultType.REGION));
        canvas.drawPath(this.f338464f, this.f338465g);
        C8608c.m34836b("GradientFillContent#draw");
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        this.f338475q.invalidateSelf();
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
        for (int i14 = 0; i14 < list2.size(); i14++) {
            InterfaceC81830c interfaceC81830c = list2.get(i14);
            if (interfaceC81830c instanceof InterfaceC81840m) {
                this.f338467i.add((InterfaceC81840m) interfaceC81830c);
            }
        }
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338459a;
    }

    @Override // ba.InterfaceC6263f
    /* renamed from: h */
    public void mo27535h(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        C33943g.m101003k(c6262e, i14, list, c6262e2, this);
    }
}

package p732x9;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.C1789y;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import p174da.C21392d;
import p174da.C21394f;
import p174da.EnumC21395g;
import p205ea.AbstractC24350b;
import p341ja.C36310c;
import p769y9.AbstractC85093a;
import p769y9.C85109q;

/* compiled from: GradientStrokeContent.java */
/* renamed from: x9.i */
/* loaded from: classes12.dex */
public class C81836i extends AbstractC81828a {

    /* renamed from: A */
    public final AbstractC85093a<PointF, PointF> f338480A;

    /* renamed from: B */
    public C85109q f338481B;

    /* renamed from: r */
    public final String f338482r;

    /* renamed from: s */
    public final boolean f338483s;

    /* renamed from: t */
    public final C1789y<LinearGradient> f338484t;

    /* renamed from: u */
    public final C1789y<RadialGradient> f338485u;

    /* renamed from: v */
    public final RectF f338486v;

    /* renamed from: w */
    public final EnumC21395g f338487w;

    /* renamed from: x */
    public final int f338488x;

    /* renamed from: y */
    public final AbstractC85093a<C21392d, C21392d> f338489y;

    /* renamed from: z */
    public final AbstractC85093a<PointF, PointF> f338490z;

    public C81836i(LottieDrawable lottieDrawable, AbstractC24350b abstractC24350b, C21394f c21394f) {
        super(lottieDrawable, abstractC24350b, c21394f.m62795b().m62872b(), c21394f.m62800g().m62874b(), c21394f.m62802i(), c21394f.m62804k(), c21394f.m62806m(), c21394f.m62801h(), c21394f.m62796c());
        this.f338484t = new C1789y<>();
        this.f338485u = new C1789y<>();
        this.f338486v = new RectF();
        this.f338482r = c21394f.m62803j();
        this.f338487w = c21394f.m62799f();
        this.f338483s = c21394f.m62807n();
        this.f338488x = (int) (lottieDrawable.m34769G().m34850d() / 32.0f);
        AbstractC85093a<C21392d, C21392d> abstractC85093aMo32148i = c21394f.m62798e().mo32148i();
        this.f338489y = abstractC85093aMo32148i;
        abstractC85093aMo32148i.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i2 = c21394f.m62805l().mo32148i();
        this.f338490z = abstractC85093aMo32148i2;
        abstractC85093aMo32148i2.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        AbstractC85093a<PointF, PointF> abstractC85093aMo32148i3 = c21394f.m62797d().mo32148i();
        this.f338480A = abstractC85093aMo32148i3;
        abstractC85093aMo32148i3.m267545a(this);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p732x9.AbstractC81828a, ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        super.mo27534a(t14, c36310c);
        if (t14 == InterfaceC8626k0.f43673L) {
            C85109q c85109q = this.f338481B;
            if (c85109q != null) {
                this.f338412f.m71962F(c85109q);
            }
            if (c36310c == null) {
                this.f338481B = null;
                return;
            }
            C85109q c85109q2 = new C85109q(c36310c);
            this.f338481B = c85109q2;
            c85109q2.m267545a(this);
            this.f338412f.m71973i(this.f338481B);
        }
    }

    @Override // p732x9.AbstractC81828a, p732x9.InterfaceC81832e
    /* renamed from: e */
    public void mo71971e(Canvas canvas, Matrix matrix, int i14) {
        if (this.f338483s) {
            return;
        }
        mo71970c(this.f338486v, matrix, false);
        Shader shaderM259229l = this.f338487w == EnumC21395g.LINEAR ? m259229l() : m259230m();
        shaderM259229l.setLocalMatrix(matrix);
        this.f338415i.setShader(shaderM259229l);
        super.mo71971e(canvas, matrix, i14);
    }

    @Override // p732x9.InterfaceC81830c
    public String getName() {
        return this.f338482r;
    }

    /* renamed from: j */
    public final int[] m259227j(int[] iArr) {
        C85109q c85109q = this.f338481B;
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

    /* renamed from: k */
    public final int m259228k() {
        int iRound = Math.round(this.f338490z.m267550f() * this.f338488x);
        int iRound2 = Math.round(this.f338480A.m267550f() * this.f338488x);
        int iRound3 = Math.round(this.f338489y.m267550f() * this.f338488x);
        int i14 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i14 = i14 * 31 * iRound2;
        }
        return iRound3 != 0 ? i14 * 31 * iRound3 : i14;
    }

    /* renamed from: l */
    public final LinearGradient m259229l() {
        long jM259228k = m259228k();
        LinearGradient linearGradientM6284e = this.f338484t.m6284e(jM259228k);
        if (linearGradientM6284e != null) {
            return linearGradientM6284e;
        }
        PointF pointFMo267552h = this.f338490z.mo267552h();
        PointF pointFMo267552h2 = this.f338480A.mo267552h();
        C21392d c21392dMo267552h = this.f338489y.mo267552h();
        LinearGradient linearGradient = new LinearGradient(pointFMo267552h.x, pointFMo267552h.y, pointFMo267552h2.x, pointFMo267552h2.y, m259227j(c21392dMo267552h.m62783c()), c21392dMo267552h.m62784d(), Shader.TileMode.CLAMP);
        this.f338484t.m6288i(jM259228k, linearGradient);
        return linearGradient;
    }

    /* renamed from: m */
    public final RadialGradient m259230m() {
        long jM259228k = m259228k();
        RadialGradient radialGradientM6284e = this.f338485u.m6284e(jM259228k);
        if (radialGradientM6284e != null) {
            return radialGradientM6284e;
        }
        PointF pointFMo267552h = this.f338490z.mo267552h();
        PointF pointFMo267552h2 = this.f338480A.mo267552h();
        C21392d c21392dMo267552h = this.f338489y.mo267552h();
        int[] iArrM259227j = m259227j(c21392dMo267552h.m62783c());
        float[] fArrM62784d = c21392dMo267552h.m62784d();
        RadialGradient radialGradient = new RadialGradient(pointFMo267552h.x, pointFMo267552h.y, (float) Math.hypot(pointFMo267552h2.x - r7, pointFMo267552h2.y - r8), iArrM259227j, fArrM62784d, Shader.TileMode.CLAMP);
        this.f338485u.m6288i(jM259228k, radialGradient);
        return radialGradient;
    }
}

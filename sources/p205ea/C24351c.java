package p205ea;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.C1789y;
import ba.C6262e;
import ca.C7781b;
import com.airbnb.lottie.C8608c;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p205ea.C24353e;
import p315ia.C33944h;
import p341ja.C36310c;
import p769y9.AbstractC85093a;
import p769y9.C85109q;

/* compiled from: CompositionLayer.java */
/* renamed from: ea.c */
/* loaded from: classes12.dex */
public class C24351c extends AbstractC24350b {

    /* renamed from: D */
    public AbstractC85093a<Float, Float> f86545D;

    /* renamed from: E */
    public final List<AbstractC24350b> f86546E;

    /* renamed from: F */
    public final RectF f86547F;

    /* renamed from: G */
    public final RectF f86548G;

    /* renamed from: H */
    public final Paint f86549H;

    /* renamed from: I */
    public boolean f86550I;

    /* compiled from: CompositionLayer.java */
    /* renamed from: ea.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86551a;

        static {
            int[] iArr = new int[C24353e.b.values().length];
            f86551a = iArr;
            try {
                iArr[C24353e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86551a[C24353e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C24351c(LottieDrawable lottieDrawable, C24353e c24353e, List<C24353e> list, C8619h c8619h) {
        int i14;
        AbstractC24350b abstractC24350b;
        super(lottieDrawable, c24353e);
        this.f86546E = new ArrayList();
        this.f86547F = new RectF();
        this.f86548G = new RectF();
        this.f86549H = new Paint();
        this.f86550I = true;
        C7781b c7781bM72012u = c24353e.m72012u();
        if (c7781bM72012u != null) {
            AbstractC85093a<Float, Float> abstractC85093aMo32148i = c7781bM72012u.mo32148i();
            this.f86545D = abstractC85093aMo32148i;
            m71973i(abstractC85093aMo32148i);
            this.f86545D.m267545a(this);
        } else {
            this.f86545D = null;
        }
        C1789y c1789y = new C1789y(c8619h.m34857k().size());
        int size = list.size() - 1;
        AbstractC24350b abstractC24350b2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C24353e c24353e2 = list.get(size);
            AbstractC24350b abstractC24350bM71956u = AbstractC24350b.m71956u(this, c24353e2, lottieDrawable, c8619h);
            if (abstractC24350bM71956u != null) {
                c1789y.m6288i(abstractC24350bM71956u.m71988y().m71995d(), abstractC24350bM71956u);
                if (abstractC24350b2 != null) {
                    abstractC24350b2.m71964H(abstractC24350bM71956u);
                    abstractC24350b2 = null;
                } else {
                    this.f86546E.add(0, abstractC24350bM71956u);
                    int i15 = a.f86551a[c24353e2.m71999h().ordinal()];
                    if (i15 == 1 || i15 == 2) {
                        abstractC24350b2 = abstractC24350bM71956u;
                    }
                }
            }
            size--;
        }
        for (i14 = 0; i14 < c1789y.m6291l(); i14++) {
            AbstractC24350b abstractC24350b3 = (AbstractC24350b) c1789y.m6284e(c1789y.m6287h(i14));
            if (abstractC24350b3 != null && (abstractC24350b = (AbstractC24350b) c1789y.m6284e(abstractC24350b3.m71988y().m72001j())) != null) {
                abstractC24350b3.m71966J(abstractC24350b);
            }
        }
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: G */
    public void mo71963G(C6262e c6262e, int i14, List<C6262e> list, C6262e c6262e2) {
        for (int i15 = 0; i15 < this.f86546E.size(); i15++) {
            this.f86546E.get(i15).mo27535h(c6262e, i14, list, c6262e2);
        }
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: I */
    public void mo71965I(boolean z14) {
        super.mo71965I(z14);
        Iterator<AbstractC24350b> it = this.f86546E.iterator();
        while (it.hasNext()) {
            it.next().mo71965I(z14);
        }
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: K */
    public void mo71967K(float f14) {
        super.mo71967K(f14);
        if (this.f86545D != null) {
            f14 = ((this.f86545D.mo267552h().floatValue() * this.f86533q.m71993b().m34855i()) - this.f86533q.m71993b().m34862p()) / (this.f86532p.m34769G().m34851e() + 0.01f);
        }
        if (this.f86545D == null) {
            f14 -= this.f86533q.m72009r();
        }
        if (this.f86533q.m72013v() != 0.0f && !"__container".equals(this.f86533q.m72000i())) {
            f14 /= this.f86533q.m72013v();
        }
        for (int size = this.f86546E.size() - 1; size >= 0; size--) {
            this.f86546E.get(size).mo71967K(f14);
        }
    }

    /* renamed from: N */
    public void m71990N(boolean z14) {
        this.f86550I = z14;
    }

    @Override // p205ea.AbstractC24350b, ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        super.mo27534a(t14, c36310c);
        if (t14 == InterfaceC8626k0.f43666E) {
            if (c36310c == null) {
                AbstractC85093a<Float, Float> abstractC85093a = this.f86545D;
                if (abstractC85093a != null) {
                    abstractC85093a.m267558n(null);
                    return;
                }
                return;
            }
            C85109q c85109q = new C85109q(c36310c);
            this.f86545D = c85109q;
            c85109q.m267545a(this);
            m71973i(this.f86545D);
        }
    }

    @Override // p205ea.AbstractC24350b, p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        super.mo71970c(rectF, matrix, z14);
        for (int size = this.f86546E.size() - 1; size >= 0; size--) {
            this.f86547F.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f86546E.get(size).mo71970c(this.f86547F, this.f86531o, true);
            rectF.union(this.f86547F);
        }
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: t */
    public void mo71984t(Canvas canvas, Matrix matrix, int i14) {
        C8608c.m34835a("CompositionLayer#draw");
        this.f86548G.set(0.0f, 0.0f, this.f86533q.m72003l(), this.f86533q.m72002k());
        matrix.mapRect(this.f86548G);
        boolean z14 = this.f86532p.m34797b0() && this.f86546E.size() > 1 && i14 != 255;
        if (z14) {
            this.f86549H.setAlpha(i14);
            C33944h.m101016m(canvas, this.f86548G, this.f86549H);
        } else {
            canvas.save();
        }
        if (z14) {
            i14 = 255;
        }
        for (int size = this.f86546E.size() - 1; size >= 0; size--) {
            if (((this.f86550I || !"__container".equals(this.f86533q.m72000i())) && !this.f86548G.isEmpty()) ? canvas.clipRect(this.f86548G) : true) {
                this.f86546E.get(size).mo71971e(canvas, matrix, i14);
            }
        }
        canvas.restore();
        C8608c.m34836b("CompositionLayer#draw");
    }
}

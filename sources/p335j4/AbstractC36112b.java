package p335j4;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import p335j4.AbstractC36112b;
import p335j4.C36111a;
import p423m3.C46023c1;

/* compiled from: DynamicAnimation.java */
/* renamed from: j4.b */
/* loaded from: classes.dex */
public abstract class AbstractC36112b<T extends AbstractC36112b<T>> implements C36111a.b {

    /* renamed from: m */
    public static final r f138540m = new f("translationX");

    /* renamed from: n */
    public static final r f138541n = new g("translationY");

    /* renamed from: o */
    public static final r f138542o = new h("translationZ");

    /* renamed from: p */
    public static final r f138543p = new i("scaleX");

    /* renamed from: q */
    public static final r f138544q = new j("scaleY");

    /* renamed from: r */
    public static final r f138545r = new k("rotation");

    /* renamed from: s */
    public static final r f138546s = new l("rotationX");

    /* renamed from: t */
    public static final r f138547t = new m("rotationY");

    /* renamed from: u */
    public static final r f138548u = new n("x");

    /* renamed from: v */
    public static final r f138549v = new a("y");

    /* renamed from: w */
    public static final r f138550w = new b("z");

    /* renamed from: x */
    public static final r f138551x = new c("alpha");

    /* renamed from: y */
    public static final r f138552y = new d("scrollX");

    /* renamed from: z */
    public static final r f138553z = new e("scrollY");

    /* renamed from: d */
    public final Object f138557d;

    /* renamed from: e */
    public final AbstractC36113c f138558e;

    /* renamed from: j */
    public float f138563j;

    /* renamed from: a */
    public float f138554a = 0.0f;

    /* renamed from: b */
    public float f138555b = Float.MAX_VALUE;

    /* renamed from: c */
    public boolean f138556c = false;

    /* renamed from: f */
    public boolean f138559f = false;

    /* renamed from: g */
    public float f138560g = Float.MAX_VALUE;

    /* renamed from: h */
    public float f138561h = -Float.MAX_VALUE;

    /* renamed from: i */
    public long f138562i = 0;

    /* renamed from: k */
    public final ArrayList<p> f138564k = new ArrayList<>();

    /* renamed from: l */
    public final ArrayList<q> f138565l = new ArrayList<>();

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$a */
    public static class a extends r {
        public a(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getY();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setY(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$b */
    public static class b extends r {
        public b(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return C46023c1.m144977L(view);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            C46023c1.m144976K0(view, f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$c */
    public static class c extends r {
        public c(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getAlpha();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setAlpha(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$d */
    public static class d extends r {
        public d(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getScrollX();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setScrollX((int) f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$e */
    public static class e extends r {
        public e(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getScrollY();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setScrollY((int) f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$f */
    public static class f extends r {
        public f(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getTranslationX();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setTranslationX(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$g */
    public static class g extends r {
        public g(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getTranslationY();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setTranslationY(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$h */
    public static class h extends r {
        public h(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return C46023c1.m144971I(view);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            C46023c1.m144972I0(view, f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$i */
    public static class i extends r {
        public i(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getScaleX();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setScaleX(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$j */
    public static class j extends r {
        public j(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getScaleY();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setScaleY(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$k */
    public static class k extends r {
        public k(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getRotation();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setRotation(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$l */
    public static class l extends r {
        public l(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getRotationX();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setRotationX(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$m */
    public static class m extends r {
        public m(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getRotationY();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setRotationY(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$n */
    public static class n extends r {
        public n(String str) {
            super(str, null);
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo51198a(View view) {
            return view.getX();
        }

        @Override // p335j4.AbstractC36113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo51199b(View view, float f14) {
            view.setX(f14);
        }
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$o */
    public static class o {

        /* renamed from: a */
        public float f138566a;

        /* renamed from: b */
        public float f138567b;
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$p */
    public interface p {
        /* renamed from: a */
        void m108130a(AbstractC36112b abstractC36112b, boolean z14, float f14, float f15);
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$q */
    public interface q {
        /* renamed from: a */
        void m108131a(AbstractC36112b abstractC36112b, float f14, float f15);
    }

    /* compiled from: DynamicAnimation.java */
    /* renamed from: j4.b$r */
    public static abstract class r extends AbstractC36113c<View> {
        public /* synthetic */ r(String str, f fVar) {
            this(str);
        }

        public r(String str) {
            super(str);
        }
    }

    public <K> AbstractC36112b(K k14, AbstractC36113c<K> abstractC36113c) {
        this.f138557d = k14;
        this.f138558e = abstractC36113c;
        if (abstractC36113c == f138545r || abstractC36113c == f138546s || abstractC36113c == f138547t) {
            this.f138563j = 0.1f;
            return;
        }
        if (abstractC36113c == f138551x) {
            this.f138563j = 0.00390625f;
        } else if (abstractC36113c == f138543p || abstractC36113c == f138544q) {
            this.f138563j = 0.00390625f;
        } else {
            this.f138563j = 1.0f;
        }
    }

    /* renamed from: f */
    public static <T> void m108092f(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // p335j4.C36111a.b
    /* renamed from: a */
    public boolean mo108090a(long j14) {
        long j15 = this.f138562i;
        if (j15 == 0) {
            this.f138562i = j14;
            m108097g(this.f138555b);
            return false;
        }
        this.f138562i = j14;
        boolean zMo108101k = mo108101k(j14 - j15);
        float fMin = Math.min(this.f138555b, this.f138560g);
        this.f138555b = fMin;
        float fMax = Math.max(fMin, this.f138561h);
        this.f138555b = fMax;
        m108097g(fMax);
        if (zMo108101k) {
            m108093b(false);
        }
        return zMo108101k;
    }

    /* renamed from: b */
    public final void m108093b(boolean z14) {
        this.f138559f = false;
        C36111a.m108082d().m108088g(this);
        this.f138562i = 0L;
        this.f138556c = false;
        for (int i14 = 0; i14 < this.f138564k.size(); i14++) {
            if (this.f138564k.get(i14) != null) {
                this.f138564k.get(i14).m108130a(this, z14, this.f138555b, this.f138554a);
            }
        }
        m108092f(this.f138564k);
    }

    /* renamed from: c */
    public final float m108094c() {
        return this.f138558e.mo51198a(this.f138557d);
    }

    /* renamed from: d */
    public float m108095d() {
        return this.f138563j * 0.75f;
    }

    /* renamed from: e */
    public boolean m108096e() {
        return this.f138559f;
    }

    /* renamed from: g */
    public void m108097g(float f14) {
        this.f138558e.mo51199b(this.f138557d, f14);
        for (int i14 = 0; i14 < this.f138565l.size(); i14++) {
            if (this.f138565l.get(i14) != null) {
                this.f138565l.get(i14).m108131a(this, this.f138555b, this.f138554a);
            }
        }
        m108092f(this.f138565l);
    }

    /* renamed from: h */
    public T m108098h(float f14) {
        this.f138555b = f14;
        this.f138556c = true;
        return this;
    }

    /* renamed from: i */
    public void mo108099i() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f138559f) {
            return;
        }
        m108100j();
    }

    /* renamed from: j */
    public final void m108100j() {
        if (this.f138559f) {
            return;
        }
        this.f138559f = true;
        if (!this.f138556c) {
            this.f138555b = m108094c();
        }
        float f14 = this.f138555b;
        if (f14 > this.f138560g || f14 < this.f138561h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C36111a.m108082d().m108083a(this, 0L);
    }

    /* renamed from: k */
    public abstract boolean mo108101k(long j14);
}

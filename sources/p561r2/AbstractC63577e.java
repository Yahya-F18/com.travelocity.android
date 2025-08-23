package p561r2;

import com.expedia.p125lx.common.MapConstants;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: KeyCycleOscillator.java */
/* renamed from: r2.e */
/* loaded from: classes.dex */
public abstract class AbstractC63577e {

    /* renamed from: a */
    public AbstractC63574b f253634a;

    /* renamed from: b */
    public b f253635b;

    /* renamed from: c */
    public String f253636c;

    /* renamed from: d */
    public int f253637d = 0;

    /* renamed from: e */
    public String f253638e = null;

    /* renamed from: f */
    public int f253639f = 0;

    /* renamed from: g */
    public ArrayList<c> f253640g = new ArrayList<>();

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: r2.e$a */
    public class a implements Comparator<c> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f253658a, cVar2.f253658a);
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: r2.e$b */
    public static class b {

        /* renamed from: a */
        public final int f253642a;

        /* renamed from: b */
        public C63580h f253643b;

        /* renamed from: c */
        public final int f253644c;

        /* renamed from: d */
        public final int f253645d;

        /* renamed from: e */
        public final int f253646e;

        /* renamed from: f */
        public float[] f253647f;

        /* renamed from: g */
        public double[] f253648g;

        /* renamed from: h */
        public float[] f253649h;

        /* renamed from: i */
        public float[] f253650i;

        /* renamed from: j */
        public float[] f253651j;

        /* renamed from: k */
        public float[] f253652k;

        /* renamed from: l */
        public int f253653l;

        /* renamed from: m */
        public AbstractC63574b f253654m;

        /* renamed from: n */
        public double[] f253655n;

        /* renamed from: o */
        public double[] f253656o;

        /* renamed from: p */
        public float f253657p;

        public b(int i14, String str, int i15, int i16) {
            C63580h c63580h = new C63580h();
            this.f253643b = c63580h;
            this.f253644c = 0;
            this.f253645d = 1;
            this.f253646e = 2;
            this.f253653l = i14;
            this.f253642a = i15;
            c63580h.m197995e(i14, str);
            this.f253647f = new float[i16];
            this.f253648g = new double[i16];
            this.f253649h = new float[i16];
            this.f253650i = new float[i16];
            this.f253651j = new float[i16];
            this.f253652k = new float[i16];
        }

        /* renamed from: a */
        public double m197982a(float f14) {
            AbstractC63574b abstractC63574b = this.f253654m;
            if (abstractC63574b != null) {
                abstractC63574b.mo197950d(f14, this.f253655n);
            } else {
                double[] dArr = this.f253655n;
                dArr[0] = this.f253650i[0];
                dArr[1] = this.f253651j[0];
                dArr[2] = this.f253647f[0];
            }
            double[] dArr2 = this.f253655n;
            return dArr2[0] + (this.f253643b.m197993c(f14, dArr2[1]) * this.f253655n[2]);
        }

        /* renamed from: b */
        public void m197983b(int i14, int i15, float f14, float f15, float f16, float f17) {
            this.f253648g[i14] = i15 / 100.0d;
            this.f253649h[i14] = f14;
            this.f253650i[i14] = f15;
            this.f253651j[i14] = f16;
            this.f253647f[i14] = f17;
        }

        /* renamed from: c */
        public void m197984c(float f14) {
            this.f253657p = f14;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f253648g.length, 3);
            float[] fArr = this.f253647f;
            this.f253655n = new double[fArr.length + 2];
            this.f253656o = new double[fArr.length + 2];
            if (this.f253648g[0] > MapConstants.DEFAULT_COORDINATE) {
                this.f253643b.m197991a(MapConstants.DEFAULT_COORDINATE, this.f253649h[0]);
            }
            double[] dArr2 = this.f253648g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f253643b.m197991a(1.0d, this.f253649h[length]);
            }
            for (int i14 = 0; i14 < dArr.length; i14++) {
                double[] dArr3 = dArr[i14];
                dArr3[0] = this.f253650i[i14];
                dArr3[1] = this.f253651j[i14];
                dArr3[2] = this.f253647f[i14];
                this.f253643b.m197991a(this.f253648g[i14], this.f253649h[i14]);
            }
            this.f253643b.m197994d();
            double[] dArr4 = this.f253648g;
            if (dArr4.length > 1) {
                this.f253654m = AbstractC63574b.m197965a(0, dArr4, dArr);
            } else {
                this.f253654m = null;
            }
        }
    }

    /* compiled from: KeyCycleOscillator.java */
    /* renamed from: r2.e$c */
    public static class c {

        /* renamed from: a */
        public int f253658a;

        /* renamed from: b */
        public float f253659b;

        /* renamed from: c */
        public float f253660c;

        /* renamed from: d */
        public float f253661d;

        /* renamed from: e */
        public float f253662e;

        public c(int i14, float f14, float f15, float f16, float f17) {
            this.f253658a = i14;
            this.f253659b = f17;
            this.f253660c = f15;
            this.f253661d = f14;
            this.f253662e = f16;
        }
    }

    /* renamed from: a */
    public float m197974a(float f14) {
        return (float) this.f253635b.m197982a(f14);
    }

    /* renamed from: c */
    public void m197976c(int i14, int i15, String str, int i16, float f14, float f15, float f16, float f17) {
        this.f253640g.add(new c(i14, f14, f15, f16, f17));
        if (i16 != -1) {
            this.f253639f = i16;
        }
        this.f253637d = i15;
        this.f253638e = str;
    }

    /* renamed from: d */
    public void m197977d(int i14, int i15, String str, int i16, float f14, float f15, float f16, float f17, Object obj) {
        this.f253640g.add(new c(i14, f14, f15, f16, f17));
        if (i16 != -1) {
            this.f253639f = i16;
        }
        this.f253637d = i15;
        mo197975b(obj);
        this.f253638e = str;
    }

    /* renamed from: e */
    public void m197978e(String str) {
        this.f253636c = str;
    }

    /* renamed from: f */
    public void m197979f(float f14) {
        int size = this.f253640g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f253640g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f253635b = new b(this.f253637d, this.f253638e, this.f253639f, size);
        Iterator<c> it = this.f253640g.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            c next = it.next();
            float f15 = next.f253661d;
            dArr[i14] = f15 * 0.01d;
            double[] dArr3 = dArr2[i14];
            float f16 = next.f253659b;
            dArr3[0] = f16;
            float f17 = next.f253660c;
            dArr3[1] = f17;
            float f18 = next.f253662e;
            dArr3[2] = f18;
            this.f253635b.m197983b(i14, next.f253658a, f15, f17, f18, f16);
            i14++;
        }
        this.f253635b.m197984c(f14);
        this.f253634a = AbstractC63574b.m197965a(0, dArr, dArr2);
    }

    /* renamed from: g */
    public boolean m197980g() {
        return this.f253639f == 1;
    }

    public String toString() {
        String str = this.f253636c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<c> it = this.f253640g.iterator();
        while (it.hasNext()) {
            str = str + "[" + it.next().f253658a + " , " + decimalFormat.format(r2.f253659b) + "] ";
        }
        return str;
    }

    /* renamed from: b */
    public void mo197975b(Object obj) {
    }
}

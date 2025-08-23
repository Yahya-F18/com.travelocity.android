package p442n7;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import p052c3.C7441b;
import p442n7.C53794b;

/* compiled from: ColorCutQuantizer.java */
/* renamed from: n7.a */
/* loaded from: classes12.dex */
public final class C53793a {

    /* renamed from: g */
    public static final Comparator<b> f215592g = new a();

    /* renamed from: a */
    public final int[] f215593a;

    /* renamed from: b */
    public final int[] f215594b;

    /* renamed from: c */
    public final List<C53794b.d> f215595c;

    /* renamed from: e */
    public final C53794b.c[] f215597e;

    /* renamed from: f */
    public final float[] f215598f = new float[3];

    /* renamed from: d */
    public final TimingLogger f215596d = null;

    /* compiled from: ColorCutQuantizer.java */
    /* renamed from: n7.a$a */
    public static class a implements Comparator<b> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar2.m168610g() - bVar.m168610g();
        }
    }

    /* compiled from: ColorCutQuantizer.java */
    /* renamed from: n7.a$b */
    public class b {

        /* renamed from: a */
        public int f215599a;

        /* renamed from: b */
        public int f215600b;

        /* renamed from: c */
        public int f215601c;

        /* renamed from: d */
        public int f215602d;

        /* renamed from: e */
        public int f215603e;

        /* renamed from: f */
        public int f215604f;

        /* renamed from: g */
        public int f215605g;

        /* renamed from: h */
        public int f215606h;

        /* renamed from: i */
        public int f215607i;

        public b(int i14, int i15) {
            this.f215599a = i14;
            this.f215600b = i15;
            m168606c();
        }

        /* renamed from: a */
        public final boolean m168604a() {
            return m168608e() > 1;
        }

        /* renamed from: b */
        public final int m168605b() {
            int iM168609f = m168609f();
            C53793a c53793a = C53793a.this;
            int[] iArr = c53793a.f215593a;
            int[] iArr2 = c53793a.f215594b;
            C53793a.m168590e(iArr, iM168609f, this.f215599a, this.f215600b);
            Arrays.sort(iArr, this.f215599a, this.f215600b + 1);
            C53793a.m168590e(iArr, iM168609f, this.f215599a, this.f215600b);
            int i14 = this.f215601c / 2;
            int i15 = this.f215599a;
            int i16 = 0;
            while (true) {
                int i17 = this.f215600b;
                if (i15 > i17) {
                    return this.f215599a;
                }
                i16 += iArr2[iArr[i15]];
                if (i16 >= i14) {
                    return Math.min(i17 - 1, i15);
                }
                i15++;
            }
        }

        /* renamed from: c */
        public final void m168606c() {
            C53793a c53793a = C53793a.this;
            int[] iArr = c53793a.f215593a;
            int[] iArr2 = c53793a.f215594b;
            int i14 = Integer.MAX_VALUE;
            int i15 = Integer.MIN_VALUE;
            int i16 = Integer.MIN_VALUE;
            int i17 = Integer.MIN_VALUE;
            int i18 = 0;
            int i19 = Integer.MAX_VALUE;
            int i24 = Integer.MAX_VALUE;
            for (int i25 = this.f215599a; i25 <= this.f215600b; i25++) {
                int i26 = iArr[i25];
                i18 += iArr2[i26];
                int iM168595k = C53793a.m168595k(i26);
                int iM168594j = C53793a.m168594j(i26);
                int iM168593i = C53793a.m168593i(i26);
                if (iM168595k > i15) {
                    i15 = iM168595k;
                }
                if (iM168595k < i14) {
                    i14 = iM168595k;
                }
                if (iM168594j > i16) {
                    i16 = iM168594j;
                }
                if (iM168594j < i19) {
                    i19 = iM168594j;
                }
                if (iM168593i > i17) {
                    i17 = iM168593i;
                }
                if (iM168593i < i24) {
                    i24 = iM168593i;
                }
            }
            this.f215602d = i14;
            this.f215603e = i15;
            this.f215604f = i19;
            this.f215605g = i16;
            this.f215606h = i24;
            this.f215607i = i17;
            this.f215601c = i18;
        }

        /* renamed from: d */
        public final C53794b.d m168607d() {
            C53793a c53793a = C53793a.this;
            int[] iArr = c53793a.f215593a;
            int[] iArr2 = c53793a.f215594b;
            int iM168595k = 0;
            int i14 = 0;
            int iM168594j = 0;
            int iM168593i = 0;
            for (int i15 = this.f215599a; i15 <= this.f215600b; i15++) {
                int i16 = iArr[i15];
                int i17 = iArr2[i16];
                i14 += i17;
                iM168595k += C53793a.m168595k(i16) * i17;
                iM168594j += C53793a.m168594j(i16) * i17;
                iM168593i += i17 * C53793a.m168593i(i16);
            }
            float f14 = i14;
            return new C53794b.d(C53793a.m168589b(Math.round(iM168595k / f14), Math.round(iM168594j / f14), Math.round(iM168593i / f14)), i14);
        }

        /* renamed from: e */
        public final int m168608e() {
            return (this.f215600b + 1) - this.f215599a;
        }

        /* renamed from: f */
        public final int m168609f() {
            int i14 = this.f215603e - this.f215602d;
            int i15 = this.f215605g - this.f215604f;
            int i16 = this.f215607i - this.f215606h;
            if (i14 < i15 || i14 < i16) {
                return (i15 < i14 || i15 < i16) ? -1 : -2;
            }
            return -3;
        }

        /* renamed from: g */
        public final int m168610g() {
            return ((this.f215603e - this.f215602d) + 1) * ((this.f215605g - this.f215604f) + 1) * ((this.f215607i - this.f215606h) + 1);
        }

        /* renamed from: h */
        public final b m168611h() {
            if (!m168604a()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iM168605b = m168605b();
            b bVar = C53793a.this.new b(iM168605b + 1, this.f215600b);
            this.f215600b = iM168605b;
            m168606c();
            return bVar;
        }
    }

    public C53793a(int[] iArr, int i14, C53794b.c[] cVarArr) {
        this.f215597e = cVarArr;
        int[] iArr2 = new int[32768];
        this.f215594b = iArr2;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int iM168592g = m168592g(iArr[i15]);
            iArr[i15] = iM168592g;
            iArr2[iM168592g] = iArr2[iM168592g] + 1;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < 32768; i17++) {
            if (iArr2[i17] > 0 && m168599l(i17)) {
                iArr2[i17] = 0;
            }
            if (iArr2[i17] > 0) {
                i16++;
            }
        }
        int[] iArr3 = new int[i16];
        this.f215593a = iArr3;
        int i18 = 0;
        for (int i19 = 0; i19 < 32768; i19++) {
            if (iArr2[i19] > 0) {
                iArr3[i18] = i19;
                i18++;
            }
        }
        if (i16 > i14) {
            this.f215595c = m168598h(i14);
            return;
        }
        this.f215595c = new ArrayList();
        for (int i24 = 0; i24 < i16; i24++) {
            int i25 = iArr3[i24];
            this.f215595c.add(new C53794b.d(m168588a(i25), iArr2[i25]));
        }
    }

    /* renamed from: a */
    public static int m168588a(int i14) {
        return m168589b(m168595k(i14), m168594j(i14), m168593i(i14));
    }

    /* renamed from: b */
    public static int m168589b(int i14, int i15, int i16) {
        return Color.rgb(m168591f(i14, 5, 8), m168591f(i15, 5, 8), m168591f(i16, 5, 8));
    }

    /* renamed from: e */
    public static void m168590e(int[] iArr, int i14, int i15, int i16) {
        if (i14 == -2) {
            while (i15 <= i16) {
                int i17 = iArr[i15];
                iArr[i15] = m168593i(i17) | (m168594j(i17) << 10) | (m168595k(i17) << 5);
                i15++;
            }
            return;
        }
        if (i14 != -1) {
            return;
        }
        while (i15 <= i16) {
            int i18 = iArr[i15];
            iArr[i15] = m168595k(i18) | (m168593i(i18) << 10) | (m168594j(i18) << 5);
            i15++;
        }
    }

    /* renamed from: f */
    public static int m168591f(int i14, int i15, int i16) {
        return (i16 > i15 ? i14 << (i16 - i15) : i14 >> (i15 - i16)) & ((1 << i16) - 1);
    }

    /* renamed from: g */
    public static int m168592g(int i14) {
        return m168591f(Color.blue(i14), 8, 5) | (m168591f(Color.red(i14), 8, 5) << 10) | (m168591f(Color.green(i14), 8, 5) << 5);
    }

    /* renamed from: i */
    public static int m168593i(int i14) {
        return i14 & 31;
    }

    /* renamed from: j */
    public static int m168594j(int i14) {
        return (i14 >> 5) & 31;
    }

    /* renamed from: k */
    public static int m168595k(int i14) {
        return (i14 >> 10) & 31;
    }

    /* renamed from: c */
    public final List<C53794b.d> m168596c(Collection<b> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<b> it = collection.iterator();
        while (it.hasNext()) {
            C53794b.d dVarM168607d = it.next().m168607d();
            if (!m168601n(dVarM168607d)) {
                arrayList.add(dVarM168607d);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public List<C53794b.d> m168597d() {
        return this.f215595c;
    }

    /* renamed from: h */
    public final List<C53794b.d> m168598h(int i14) {
        PriorityQueue<b> priorityQueue = new PriorityQueue<>(i14, f215592g);
        priorityQueue.offer(new b(0, this.f215593a.length - 1));
        m168602o(priorityQueue, i14);
        return m168596c(priorityQueue);
    }

    /* renamed from: l */
    public final boolean m168599l(int i14) {
        int iM168588a = m168588a(i14);
        C7441b.m31271i(iM168588a, this.f215598f);
        return m168600m(iM168588a, this.f215598f);
    }

    /* renamed from: m */
    public final boolean m168600m(int i14, float[] fArr) {
        C53794b.c[] cVarArr = this.f215597e;
        if (cVarArr != null && cVarArr.length > 0) {
            int length = cVarArr.length;
            for (int i15 = 0; i15 < length; i15++) {
                if (!this.f215597e[i15].mo168623a(i14, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    public final boolean m168601n(C53794b.d dVar) {
        return m168600m(dVar.m168634e(), dVar.m168632c());
    }

    /* renamed from: o */
    public final void m168602o(PriorityQueue<b> priorityQueue, int i14) {
        b bVarPoll;
        while (priorityQueue.size() < i14 && (bVarPoll = priorityQueue.poll()) != null && bVarPoll.m168604a()) {
            priorityQueue.offer(bVarPoll.m168611h());
            priorityQueue.offer(bVarPoll);
        }
    }
}

package p502p2;

import java.util.Arrays;
import java.util.HashSet;

/* compiled from: SolverVariable.java */
/* renamed from: p2.i */
/* loaded from: classes.dex */
public class C59332i implements Comparable<C59332i> {

    /* renamed from: u */
    public static int f235774u = 1;

    /* renamed from: d */
    public boolean f235775d;

    /* renamed from: e */
    public String f235776e;

    /* renamed from: i */
    public float f235780i;

    /* renamed from: m */
    public a f235784m;

    /* renamed from: f */
    public int f235777f = -1;

    /* renamed from: g */
    public int f235778g = -1;

    /* renamed from: h */
    public int f235779h = 0;

    /* renamed from: j */
    public boolean f235781j = false;

    /* renamed from: k */
    public float[] f235782k = new float[9];

    /* renamed from: l */
    public float[] f235783l = new float[9];

    /* renamed from: n */
    public C59325b[] f235785n = new C59325b[16];

    /* renamed from: o */
    public int f235786o = 0;

    /* renamed from: p */
    public int f235787p = 0;

    /* renamed from: q */
    public boolean f235788q = false;

    /* renamed from: r */
    public int f235789r = -1;

    /* renamed from: s */
    public float f235790s = 0.0f;

    /* renamed from: t */
    public HashSet<C59325b> f235791t = null;

    /* compiled from: SolverVariable.java */
    /* renamed from: p2.i$a */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C59332i(a aVar, String str) {
        this.f235784m = aVar;
    }

    /* renamed from: i */
    public static void m185641i() {
        f235774u++;
    }

    /* renamed from: a */
    public final void m185642a(C59325b c59325b) {
        int i14 = 0;
        while (true) {
            int i15 = this.f235786o;
            if (i14 >= i15) {
                C59325b[] c59325bArr = this.f235785n;
                if (i15 >= c59325bArr.length) {
                    this.f235785n = (C59325b[]) Arrays.copyOf(c59325bArr, c59325bArr.length * 2);
                }
                C59325b[] c59325bArr2 = this.f235785n;
                int i16 = this.f235786o;
                c59325bArr2[i16] = c59325b;
                this.f235786o = i16 + 1;
                return;
            }
            if (this.f235785n[i14] == c59325b) {
                return;
            } else {
                i14++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C59332i c59332i) {
        return this.f235777f - c59332i.f235777f;
    }

    /* renamed from: k */
    public final void m185644k(C59325b c59325b) {
        int i14 = this.f235786o;
        int i15 = 0;
        while (i15 < i14) {
            if (this.f235785n[i15] == c59325b) {
                while (i15 < i14 - 1) {
                    C59325b[] c59325bArr = this.f235785n;
                    int i16 = i15 + 1;
                    c59325bArr[i15] = c59325bArr[i16];
                    i15 = i16;
                }
                this.f235786o--;
                return;
            }
            i15++;
        }
    }

    /* renamed from: l */
    public void m185645l() {
        this.f235776e = null;
        this.f235784m = a.UNKNOWN;
        this.f235779h = 0;
        this.f235777f = -1;
        this.f235778g = -1;
        this.f235780i = 0.0f;
        this.f235781j = false;
        this.f235788q = false;
        this.f235789r = -1;
        this.f235790s = 0.0f;
        int i14 = this.f235786o;
        for (int i15 = 0; i15 < i14; i15++) {
            this.f235785n[i15] = null;
        }
        this.f235786o = 0;
        this.f235787p = 0;
        this.f235775d = false;
        Arrays.fill(this.f235783l, 0.0f);
    }

    /* renamed from: m */
    public void m185646m(C59327d c59327d, float f14) {
        this.f235780i = f14;
        this.f235781j = true;
        this.f235788q = false;
        this.f235789r = -1;
        this.f235790s = 0.0f;
        int i14 = this.f235786o;
        this.f235778g = -1;
        for (int i15 = 0; i15 < i14; i15++) {
            this.f235785n[i15].m185568A(c59327d, this, false);
        }
        this.f235786o = 0;
    }

    /* renamed from: p */
    public void m185647p(a aVar, String str) {
        this.f235784m = aVar;
    }

    /* renamed from: q */
    public final void m185648q(C59327d c59327d, C59325b c59325b) {
        int i14 = this.f235786o;
        for (int i15 = 0; i15 < i14; i15++) {
            this.f235785n[i15].mo185569B(c59327d, c59325b, false);
        }
        this.f235786o = 0;
    }

    public String toString() {
        if (this.f235776e != null) {
            return "" + this.f235776e;
        }
        return "" + this.f235777f;
    }
}

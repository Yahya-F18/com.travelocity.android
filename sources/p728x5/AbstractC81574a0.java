package p728x5;

import android.util.Pair;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.C4374k2;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.util.Arrays;
import p200e5.AbstractC23998b0;
import p200e5.C24000c0;
import p632u5.C74788i0;

/* compiled from: MappingTrackSelector.java */
/* renamed from: x5.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC81574a0 extends AbstractC81580d0 {

    /* renamed from: c */
    public a f337198c;

    /* compiled from: MappingTrackSelector.java */
    /* renamed from: x5.a0$a */
    public static final class a {

        /* renamed from: a */
        public final int f337199a;

        /* renamed from: b */
        public final String[] f337200b;

        /* renamed from: c */
        public final int[] f337201c;

        /* renamed from: d */
        public final C74788i0[] f337202d;

        /* renamed from: e */
        public final int[] f337203e;

        /* renamed from: f */
        public final int[][][] f337204f;

        /* renamed from: g */
        public final C74788i0 f337205g;

        public a(String[] strArr, int[] iArr, C74788i0[] c74788i0Arr, int[] iArr2, int[][][] iArr3, C74788i0 c74788i0) {
            this.f337200b = strArr;
            this.f337201c = iArr;
            this.f337202d = c74788i0Arr;
            this.f337204f = iArr3;
            this.f337203e = iArr2;
            this.f337205g = c74788i0;
            this.f337199a = iArr.length;
        }

        /* renamed from: a */
        public int m258298a(int i14, int i15, boolean z14) {
            int i16 = this.f337202d[i14].m235076b(i15).f84345a;
            int[] iArr = new int[i16];
            int i17 = 0;
            for (int i18 = 0; i18 < i16; i18++) {
                int iM258304g = m258304g(i14, i15, i18);
                if (iM258304g == 4 || (z14 && iM258304g == 3)) {
                    iArr[i17] = i18;
                    i17++;
                }
            }
            return m258299b(i14, i15, Arrays.copyOf(iArr, i17));
        }

        /* renamed from: b */
        public int m258299b(int i14, int i15, int[] iArr) {
            int i16 = 0;
            int iMin = 16;
            String str = null;
            boolean z14 = false;
            int i17 = 0;
            while (i16 < iArr.length) {
                String str2 = this.f337202d[i14].m235076b(i15).m70547a(iArr[i16]).f22776l;
                int i18 = i17 + 1;
                if (i17 == 0) {
                    str = str2;
                } else {
                    z14 |= !C4197k0.m19242c(str, str2);
                }
                iMin = Math.min(iMin, InterfaceC4370j2.m20569l(this.f337204f[i14][i15][i16]));
                i16++;
                i17 = i18;
            }
            return z14 ? Math.min(iMin, this.f337203e[i14]) : iMin;
        }

        /* renamed from: c */
        public int m258300c(int i14, int i15, int i16) {
            return this.f337204f[i14][i15][i16];
        }

        /* renamed from: d */
        public int m258301d() {
            return this.f337199a;
        }

        /* renamed from: e */
        public int m258302e(int i14) {
            return this.f337201c[i14];
        }

        /* renamed from: f */
        public C74788i0 m258303f(int i14) {
            return this.f337202d[i14];
        }

        /* renamed from: g */
        public int m258304g(int i14, int i15, int i16) {
            return InterfaceC4370j2.m20573y(m258300c(i14, i15, i16));
        }

        /* renamed from: h */
        public C74788i0 m258305h() {
            return this.f337205g;
        }
    }

    /* renamed from: n */
    public static int m258292n(InterfaceC4370j2[] interfaceC4370j2Arr, C24000c0 c24000c0, int[] iArr, boolean z14) throws ExoPlaybackException {
        int length = interfaceC4370j2Arr.length;
        int i14 = 0;
        boolean z15 = true;
        for (int i15 = 0; i15 < interfaceC4370j2Arr.length; i15++) {
            InterfaceC4370j2 interfaceC4370j2 = interfaceC4370j2Arr[i15];
            int iMax = 0;
            for (int i16 = 0; i16 < c24000c0.f84345a; i16++) {
                iMax = Math.max(iMax, InterfaceC4370j2.m20573y(interfaceC4370j2.mo785a(c24000c0.m70547a(i16))));
            }
            boolean z16 = iArr[i15] == 0;
            if (iMax > i14 || (iMax == i14 && z14 && !z15 && z16)) {
                length = i15;
                z15 = z16;
                i14 = iMax;
            }
        }
        return length;
    }

    /* renamed from: o */
    public static int[] m258293o(InterfaceC4370j2 interfaceC4370j2, C24000c0 c24000c0) throws ExoPlaybackException {
        int[] iArr = new int[c24000c0.f84345a];
        for (int i14 = 0; i14 < c24000c0.f84345a; i14++) {
            iArr[i14] = interfaceC4370j2.mo785a(c24000c0.m70547a(i14));
        }
        return iArr;
    }

    /* renamed from: p */
    public static int[] m258294p(InterfaceC4370j2[] interfaceC4370j2Arr) throws ExoPlaybackException {
        int length = interfaceC4370j2Arr.length;
        int[] iArr = new int[length];
        for (int i14 = 0; i14 < length; i14++) {
            iArr[i14] = interfaceC4370j2Arr[i14].mo19948N();
        }
        return iArr;
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: i */
    public final void mo258295i(Object obj) {
        this.f337198c = (a) obj;
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: k */
    public final C81582e0 mo258296k(InterfaceC4370j2[] interfaceC4370j2Arr, C74788i0 c74788i0, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b0) throws ExoPlaybackException {
        int[] iArr = new int[interfaceC4370j2Arr.length + 1];
        int length = interfaceC4370j2Arr.length + 1;
        C24000c0[][] c24000c0Arr = new C24000c0[length][];
        int[][][] iArr2 = new int[interfaceC4370j2Arr.length + 1][][];
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = c74788i0.f302374a;
            c24000c0Arr[i14] = new C24000c0[i15];
            iArr2[i14] = new int[i15][];
        }
        int[] iArrM258294p = m258294p(interfaceC4370j2Arr);
        for (int i16 = 0; i16 < c74788i0.f302374a; i16++) {
            C24000c0 c24000c0M235076b = c74788i0.m235076b(i16);
            int iM258292n = m258292n(interfaceC4370j2Arr, c24000c0M235076b, iArr, c24000c0M235076b.f84347c == 5);
            int[] iArrM258293o = iM258292n == interfaceC4370j2Arr.length ? new int[c24000c0M235076b.f84345a] : m258293o(interfaceC4370j2Arr[iM258292n], c24000c0M235076b);
            int i17 = iArr[iM258292n];
            c24000c0Arr[iM258292n][i17] = c24000c0M235076b;
            iArr2[iM258292n][i17] = iArrM258293o;
            iArr[iM258292n] = i17 + 1;
        }
        C74788i0[] c74788i0Arr = new C74788i0[interfaceC4370j2Arr.length];
        String[] strArr = new String[interfaceC4370j2Arr.length];
        int[] iArr3 = new int[interfaceC4370j2Arr.length];
        for (int i18 = 0; i18 < interfaceC4370j2Arr.length; i18++) {
            int i19 = iArr[i18];
            c74788i0Arr[i18] = new C74788i0((C24000c0[]) C4197k0.m19229W0(c24000c0Arr[i18], i19));
            iArr2[i18] = (int[][]) C4197k0.m19229W0(iArr2[i18], i19);
            strArr[i18] = interfaceC4370j2Arr[i18].getName();
            iArr3[i18] = interfaceC4370j2Arr[i18].mo19964i();
        }
        a aVar = new a(strArr, iArr3, c74788i0Arr, iArrM258294p, iArr2, new C74788i0((C24000c0[]) C4197k0.m19229W0(c24000c0Arr[interfaceC4370j2Arr.length], iArr[interfaceC4370j2Arr.length])));
        Pair<C4374k2[], InterfaceC81602y[]> pairMo258297q = mo258297q(aVar, iArr2, iArrM258294p, bVar, abstractC23998b0);
        return new C81582e0((C4374k2[]) pairMo258297q.first, (InterfaceC81602y[]) pairMo258297q.second, C81578c0.m258309b(aVar, (InterfaceC81576b0[]) pairMo258297q.second), aVar);
    }

    /* renamed from: q */
    public abstract Pair<C4374k2[], InterfaceC81602y[]> mo258297q(a aVar, int[][][] iArr, int[] iArr2, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b0) throws ExoPlaybackException;
}

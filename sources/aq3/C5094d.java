package aq3;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import okhttp3.internal.p482ws.WebSocketProtocol;

/* compiled from: HighLevelEncoder.java */
/* renamed from: aq3.d */
/* loaded from: classes11.dex */
public final class C5094d {

    /* renamed from: b */
    public static final String[] f27634b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: c */
    public static final int[][] f27635c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* renamed from: d */
    public static final int[][] f27636d;

    /* renamed from: e */
    public static final int[][] f27637e;

    /* renamed from: a */
    public final byte[] f27638a;

    /* compiled from: HighLevelEncoder.java */
    /* renamed from: aq3.d$a */
    public class a implements Comparator<C5096f> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C5096f c5096f, C5096f c5096f2) {
            return c5096f.m24071d() - c5096f2.m24071d();
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f27636d = iArr;
        iArr[0][32] = 1;
        for (int i14 = 65; i14 <= 90; i14++) {
            f27636d[0][i14] = i14 - 63;
        }
        f27636d[1][32] = 1;
        for (int i15 = 97; i15 <= 122; i15++) {
            f27636d[1][i15] = i15 - 95;
        }
        f27636d[2][32] = 1;
        for (int i16 = 48; i16 <= 57; i16++) {
            f27636d[2][i16] = i16 - 46;
        }
        int[] iArr2 = f27636d[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, WebSocketProtocol.PAYLOAD_SHORT, 127};
        for (int i17 = 0; i17 < 28; i17++) {
            f27636d[3][iArr3[i17]] = i17;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION};
        for (int i18 = 0; i18 < 31; i18++) {
            int i19 = iArr4[i18];
            if (i19 > 0) {
                f27636d[4][i19] = i18;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f27637e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f27637e;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public C5094d(byte[] bArr) {
        this.f27638a = bArr;
    }

    /* renamed from: b */
    public static Collection<C5096f> m24061b(Iterable<C5096f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (C5096f c5096f : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.add(c5096f);
                    break;
                }
                C5096f c5096f2 = (C5096f) it.next();
                if (c5096f2.m24073f(c5096f)) {
                    break;
                }
                if (c5096f.m24073f(c5096f2)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    /* renamed from: d */
    public static void m24062d(C5096f c5096f, int i14, int i15, Collection<C5096f> collection) {
        C5096f c5096fM24069b = c5096f.m24069b(i14);
        collection.add(c5096fM24069b.m24074g(4, i15));
        if (c5096f.m24072e() != 4) {
            collection.add(c5096fM24069b.m24075h(4, i15));
        }
        if (i15 == 3 || i15 == 4) {
            collection.add(c5096fM24069b.m24074g(2, 16 - i15).m24074g(2, 1));
        }
        if (c5096f.m24070c() > 0) {
            collection.add(c5096f.m24068a(i14).m24068a(i14 + 1));
        }
    }

    /* renamed from: f */
    public static Collection<C5096f> m24063f(Iterable<C5096f> iterable, int i14, int i15) {
        LinkedList linkedList = new LinkedList();
        Iterator<C5096f> it = iterable.iterator();
        while (it.hasNext()) {
            m24062d(it.next(), i14, i15, linkedList);
        }
        return m24061b(linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bq3.C6899a m24064a() {
        /*
            r8 = this;
            aq3.f r0 = aq3.C5096f.f27642e
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r1
        L8:
            byte[] r3 = r8.f27638a
            int r4 = r3.length
            if (r2 >= r4) goto L4c
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L15
            r5 = r3[r4]
            goto L16
        L15:
            r5 = r1
        L16:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L38
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L34
            r6 = 46
            if (r3 == r6) goto L30
            r6 = 58
            if (r3 == r6) goto L2c
        L2a:
            r3 = r1
            goto L3d
        L2c:
            if (r5 != r7) goto L2a
            r3 = 5
            goto L3d
        L30:
            if (r5 != r7) goto L2a
            r3 = 3
            goto L3d
        L34:
            if (r5 != r7) goto L2a
            r3 = 4
            goto L3d
        L38:
            r3 = 10
            if (r5 != r3) goto L2a
            r3 = 2
        L3d:
            if (r3 <= 0) goto L45
            java.util.Collection r0 = m24063f(r0, r2, r3)
            r2 = r4
            goto L49
        L45:
            java.util.Collection r0 = r8.m24066e(r0, r2)
        L49:
            int r2 = r2 + 1
            goto L8
        L4c:
            aq3.d$a r1 = new aq3.d$a
            r1.<init>()
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            aq3.f r0 = (aq3.C5096f) r0
            byte[] r8 = r8.f27638a
            bq3.a r8 = r0.m24076i(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: aq3.C5094d.m24064a():bq3.a");
    }

    /* renamed from: c */
    public final void m24065c(C5096f c5096f, int i14, Collection<C5096f> collection) {
        char c14 = (char) (this.f27638a[i14] & 255);
        boolean z14 = f27636d[c5096f.m24072e()][c14] > 0;
        C5096f c5096fM24069b = null;
        for (int i15 = 0; i15 <= 4; i15++) {
            int i16 = f27636d[i15][c14];
            if (i16 > 0) {
                if (c5096fM24069b == null) {
                    c5096fM24069b = c5096f.m24069b(i14);
                }
                if (!z14 || i15 == c5096f.m24072e() || i15 == 2) {
                    collection.add(c5096fM24069b.m24074g(i15, i16));
                }
                if (!z14 && f27637e[c5096f.m24072e()][i15] >= 0) {
                    collection.add(c5096fM24069b.m24075h(i15, i16));
                }
            }
        }
        if (c5096f.m24070c() > 0 || f27636d[c5096f.m24072e()][c14] == 0) {
            collection.add(c5096f.m24068a(i14));
        }
    }

    /* renamed from: e */
    public final Collection<C5096f> m24066e(Iterable<C5096f> iterable, int i14) {
        LinkedList linkedList = new LinkedList();
        Iterator<C5096f> it = iterable.iterator();
        while (it.hasNext()) {
            m24065c(it.next(), i14, linkedList);
        }
        return m24061b(linkedList);
    }
}

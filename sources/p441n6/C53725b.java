package p441n6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.BinaryFrame;
import androidx.media3.extractor.metadata.id3.ChapterFrame;
import androidx.media3.extractor.metadata.id3.ChapterTocFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.GeobFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.metadata.id3.UrlLinkFrame;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import mm3.C52594c;
import mm3.C52597e;
import nm3.AbstractC55507l0;
import p200e5.C24025v;
import p337j6.AbstractC36164c;
import p337j6.C36163b;

/* compiled from: Id3Decoder.java */
/* renamed from: n6.b */
/* loaded from: classes12.dex */
public final class C53725b extends AbstractC36164c {

    /* renamed from: b */
    public static final a f215199b = new a() { // from class: n6.a
        @Override // p441n6.C53725b.a
        /* renamed from: a */
        public final boolean mo168382a(int i14, int i15, int i16, int i17, int i18) {
            return C53725b.m168385c(i14, i15, i16, i17, i18);
        }
    };

    /* renamed from: a */
    public final a f215200a;

    /* compiled from: Id3Decoder.java */
    /* renamed from: n6.b$a */
    public interface a {
        /* renamed from: a */
        boolean mo168382a(int i14, int i15, int i16, int i17, int i18);
    }

    /* compiled from: Id3Decoder.java */
    /* renamed from: n6.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f215201a;

        /* renamed from: b */
        public final boolean f215202b;

        /* renamed from: c */
        public final int f215203c;

        public b(int i14, boolean z14, int i15) {
            this.f215201a = i14;
            this.f215202b = z14;
            this.f215203c = i15;
        }
    }

    public C53725b() {
        this(null);
    }

    /* renamed from: A */
    public static int m168383A(C4212y c4212y, int i14) {
        byte[] bArrM19408e = c4212y.m19408e();
        int iM19409f = c4212y.m19409f();
        int i15 = iM19409f;
        while (true) {
            int i16 = i15 + 1;
            if (i16 >= iM19409f + i14) {
                return i14;
            }
            if ((bArrM19408e[i15] & 255) == 255 && bArrM19408e[i16] == 0) {
                System.arraycopy(bArrM19408e, i15 + 2, bArrM19408e, i16, (i14 - (i15 - iM19409f)) - 2);
                i14--;
            }
            i15 = i16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m168384B(androidx.media3.common.util.C4212y r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.m19409f()
        L8:
            int r3 = r1.m19404a()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r1.m19420q()     // Catch: java.lang.Throwable -> L22
            long r8 = r1.m19390J()     // Catch: java.lang.Throwable -> L22
            int r10 = r1.m19394N()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r1.m19391K()     // Catch: java.lang.Throwable -> L22
            int r8 = r1.m19391K()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.m19401U(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.m19401U(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7e
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L7c
            goto L8e
        L7c:
            r4 = r6
            goto L8e
        L7e:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L86
            r3 = r4
            goto L87
        L86:
            r3 = r6
        L87:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L7c
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.m19401U(r2)
            return r6
        L9b:
            int r3 = r1.m19404a()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.m19401U(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.m19402V(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.m19401U(r2)
            return r4
        Lb2:
            r1.m19401U(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p441n6.C53725b.m168384B(androidx.media3.common.util.y, int, int, boolean):boolean");
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m168385c(int i14, int i15, int i16, int i17, int i18) {
        return false;
    }

    /* renamed from: d */
    public static byte[] m168386d(byte[] bArr, int i14, int i15) {
        return i15 <= i14 ? C4197k0.f23025f : Arrays.copyOfRange(bArr, i14, i15);
    }

    /* renamed from: f */
    public static ApicFrame m168387f(C4212y c4212y, int i14, int i15) {
        int iM168407z;
        String str;
        int iM19388H = c4212y.m19388H();
        Charset charsetM168404w = m168404w(iM19388H);
        int i16 = i14 - 1;
        byte[] bArr = new byte[i16];
        c4212y.m19415l(bArr, 0, i16);
        if (i15 == 2) {
            str = "image/" + C52594c.m165221e(new String(bArr, 0, 3, C52597e.f210589b));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iM168407z = 2;
        } else {
            iM168407z = m168407z(bArr, 0);
            String strM165221e = C52594c.m165221e(new String(bArr, 0, iM168407z, C52597e.f210589b));
            if (strM165221e.indexOf(47) == -1) {
                str = "image/" + strM165221e;
            } else {
                str = strM165221e;
            }
        }
        int i17 = bArr[iM168407z + 1] & 255;
        int i18 = iM168407z + 2;
        int iM168406y = m168406y(bArr, i18, iM19388H);
        return new ApicFrame(str, new String(bArr, i18, iM168406y - i18, charsetM168404w), i17, m168386d(bArr, iM168406y + m168403v(iM19388H), i16));
    }

    /* renamed from: g */
    public static BinaryFrame m168388g(C4212y c4212y, int i14, String str) {
        byte[] bArr = new byte[i14];
        c4212y.m19415l(bArr, 0, i14);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: h */
    public static ChapterFrame m168389h(C4212y c4212y, int i14, int i15, boolean z14, int i16, a aVar) throws Throwable {
        int iM19409f = c4212y.m19409f();
        int iM168407z = m168407z(c4212y.m19408e(), iM19409f);
        String str = new String(c4212y.m19408e(), iM19409f, iM168407z - iM19409f, C52597e.f210589b);
        c4212y.m19401U(iM168407z + 1);
        int iM19420q = c4212y.m19420q();
        int iM19420q2 = c4212y.m19420q();
        long jM19390J = c4212y.m19390J();
        if (jM19390J == 4294967295L) {
            jM19390J = -1;
        }
        long jM19390J2 = c4212y.m19390J();
        long j14 = jM19390J2 == 4294967295L ? -1L : jM19390J2;
        ArrayList arrayList = new ArrayList();
        int i17 = iM19409f + i14;
        while (c4212y.m19409f() < i17) {
            Id3Frame id3FrameM168392k = m168392k(i15, c4212y, z14, i16, aVar);
            if (id3FrameM168392k != null) {
                arrayList.add(id3FrameM168392k);
            }
        }
        return new ChapterFrame(str, iM19420q, iM19420q2, jM19390J, j14, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: i */
    public static ChapterTocFrame m168390i(C4212y c4212y, int i14, int i15, boolean z14, int i16, a aVar) throws Throwable {
        int iM19409f = c4212y.m19409f();
        int iM168407z = m168407z(c4212y.m19408e(), iM19409f);
        String str = new String(c4212y.m19408e(), iM19409f, iM168407z - iM19409f, C52597e.f210589b);
        c4212y.m19401U(iM168407z + 1);
        int iM19388H = c4212y.m19388H();
        boolean z15 = (iM19388H & 2) != 0;
        boolean z16 = (iM19388H & 1) != 0;
        int iM19388H2 = c4212y.m19388H();
        String[] strArr = new String[iM19388H2];
        for (int i17 = 0; i17 < iM19388H2; i17++) {
            int iM19409f2 = c4212y.m19409f();
            int iM168407z2 = m168407z(c4212y.m19408e(), iM19409f2);
            strArr[i17] = new String(c4212y.m19408e(), iM19409f2, iM168407z2 - iM19409f2, C52597e.f210589b);
            c4212y.m19401U(iM168407z2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i18 = iM19409f + i14;
        while (c4212y.m19409f() < i18) {
            Id3Frame id3FrameM168392k = m168392k(i15, c4212y, z14, i16, aVar);
            if (id3FrameM168392k != null) {
                arrayList.add(id3FrameM168392k);
            }
        }
        return new ChapterTocFrame(str, z15, z16, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: j */
    public static CommentFrame m168391j(C4212y c4212y, int i14) {
        if (i14 < 4) {
            return null;
        }
        int iM19388H = c4212y.m19388H();
        Charset charsetM168404w = m168404w(iM19388H);
        byte[] bArr = new byte[3];
        c4212y.m19415l(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i15 = i14 - 4;
        byte[] bArr2 = new byte[i15];
        c4212y.m19415l(bArr2, 0, i15);
        int iM168406y = m168406y(bArr2, 0, iM19388H);
        String str2 = new String(bArr2, 0, iM168406y, charsetM168404w);
        int iM168403v = iM168406y + m168403v(iM19388H);
        return new CommentFrame(str, str2, m168397p(bArr2, iM168403v, m168406y(bArr2, iM168403v, iM19388H), charsetM168404w));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0237  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.media3.extractor.metadata.id3.Id3Frame] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [androidx.media3.common.util.y] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.extractor.metadata.id3.Id3Frame m168392k(int r19, androidx.media3.common.util.C4212y r20, boolean r21, int r22, p441n6.C53725b.a r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p441n6.C53725b.m168392k(int, androidx.media3.common.util.y, boolean, int, n6.b$a):androidx.media3.extractor.metadata.id3.Id3Frame");
    }

    /* renamed from: l */
    public static GeobFrame m168393l(C4212y c4212y, int i14) {
        int iM19388H = c4212y.m19388H();
        Charset charsetM168404w = m168404w(iM19388H);
        int i15 = i14 - 1;
        byte[] bArr = new byte[i15];
        c4212y.m19415l(bArr, 0, i15);
        int iM168407z = m168407z(bArr, 0);
        String strM70767s = C24025v.m70767s(new String(bArr, 0, iM168407z, C52597e.f210589b));
        int i16 = iM168407z + 1;
        int iM168406y = m168406y(bArr, i16, iM19388H);
        String strM168397p = m168397p(bArr, i16, iM168406y, charsetM168404w);
        int iM168403v = iM168406y + m168403v(iM19388H);
        int iM168406y2 = m168406y(bArr, iM168403v, iM19388H);
        return new GeobFrame(strM70767s, strM168397p, m168397p(bArr, iM168403v, iM168406y2, charsetM168404w), m168386d(bArr, iM168406y2 + m168403v(iM19388H), i15));
    }

    /* renamed from: m */
    public static b m168394m(C4212y c4212y) {
        if (c4212y.m19404a() < 10) {
            C4203p.m19342h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM19391K = c4212y.m19391K();
        if (iM19391K != 4801587) {
            C4203p.m19342h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM19391K)));
            return null;
        }
        int iM19388H = c4212y.m19388H();
        c4212y.m19402V(1);
        int iM19388H2 = c4212y.m19388H();
        int iM19387G = c4212y.m19387G();
        if (iM19388H == 2) {
            if ((iM19388H2 & 64) != 0) {
                C4203p.m19342h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM19388H == 3) {
            if ((iM19388H2 & 64) != 0) {
                int iM19420q = c4212y.m19420q();
                c4212y.m19402V(iM19420q);
                iM19387G -= iM19420q + 4;
            }
        } else {
            if (iM19388H != 4) {
                C4203p.m19342h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM19388H);
                return null;
            }
            if ((iM19388H2 & 64) != 0) {
                int iM19387G2 = c4212y.m19387G();
                c4212y.m19402V(iM19387G2 - 4);
                iM19387G -= iM19387G2;
            }
            if ((iM19388H2 & 16) != 0) {
                iM19387G -= 10;
            }
        }
        return new b(iM19388H, iM19388H < 4 && (iM19388H2 & 128) != 0, iM19387G);
    }

    /* renamed from: n */
    public static MlltFrame m168395n(C4212y c4212y, int i14) {
        int iM19394N = c4212y.m19394N();
        int iM19391K = c4212y.m19391K();
        int iM19391K2 = c4212y.m19391K();
        int iM19388H = c4212y.m19388H();
        int iM19388H2 = c4212y.m19388H();
        C4211x c4211x = new C4211x();
        c4211x.m19374m(c4212y);
        int i15 = ((i14 - 10) * 8) / (iM19388H + iM19388H2);
        int[] iArr = new int[i15];
        int[] iArr2 = new int[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            int iM19369h = c4211x.m19369h(iM19388H);
            int iM19369h2 = c4211x.m19369h(iM19388H2);
            iArr[i16] = iM19369h;
            iArr2[i16] = iM19369h2;
        }
        return new MlltFrame(iM19394N, iM19391K, iM19391K2, iArr, iArr2);
    }

    /* renamed from: o */
    public static PrivFrame m168396o(C4212y c4212y, int i14) {
        byte[] bArr = new byte[i14];
        c4212y.m19415l(bArr, 0, i14);
        int iM168407z = m168407z(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iM168407z, C52597e.f210589b), m168386d(bArr, iM168407z + 1, i14));
    }

    /* renamed from: p */
    public static String m168397p(byte[] bArr, int i14, int i15, Charset charset) {
        return (i15 <= i14 || i15 > bArr.length) ? "" : new String(bArr, i14, i15 - i14, charset);
    }

    /* renamed from: q */
    public static TextInformationFrame m168398q(C4212y c4212y, int i14, String str) {
        if (i14 < 1) {
            return null;
        }
        int iM19388H = c4212y.m19388H();
        int i15 = i14 - 1;
        byte[] bArr = new byte[i15];
        c4212y.m19415l(bArr, 0, i15);
        return new TextInformationFrame(str, null, m168399r(bArr, iM19388H, 0));
    }

    /* renamed from: r */
    public static AbstractC55507l0<String> m168399r(byte[] bArr, int i14, int i15) {
        if (i15 >= bArr.length) {
            return AbstractC55507l0.m172889B("");
        }
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        int iM168406y = m168406y(bArr, i15, i14);
        while (i15 < iM168406y) {
            aVarM172898s.mo172869a(new String(bArr, i15, iM168406y - i15, m168404w(i14)));
            i15 = m168403v(i14) + iM168406y;
            iM168406y = m168406y(bArr, i15, i14);
        }
        AbstractC55507l0<String> abstractC55507l0M172910k = aVarM172898s.m172910k();
        return abstractC55507l0M172910k.isEmpty() ? AbstractC55507l0.m172889B("") : abstractC55507l0M172910k;
    }

    /* renamed from: s */
    public static TextInformationFrame m168400s(C4212y c4212y, int i14) {
        if (i14 < 1) {
            return null;
        }
        int iM19388H = c4212y.m19388H();
        int i15 = i14 - 1;
        byte[] bArr = new byte[i15];
        c4212y.m19415l(bArr, 0, i15);
        int iM168406y = m168406y(bArr, 0, iM19388H);
        return new TextInformationFrame("TXXX", new String(bArr, 0, iM168406y, m168404w(iM19388H)), m168399r(bArr, iM19388H, iM168406y + m168403v(iM19388H)));
    }

    /* renamed from: t */
    public static UrlLinkFrame m168401t(C4212y c4212y, int i14, String str) {
        byte[] bArr = new byte[i14];
        c4212y.m19415l(bArr, 0, i14);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m168407z(bArr, 0), C52597e.f210589b));
    }

    /* renamed from: u */
    public static UrlLinkFrame m168402u(C4212y c4212y, int i14) {
        if (i14 < 1) {
            return null;
        }
        int iM19388H = c4212y.m19388H();
        int i15 = i14 - 1;
        byte[] bArr = new byte[i15];
        c4212y.m19415l(bArr, 0, i15);
        int iM168406y = m168406y(bArr, 0, iM19388H);
        String str = new String(bArr, 0, iM168406y, m168404w(iM19388H));
        int iM168403v = iM168406y + m168403v(iM19388H);
        return new UrlLinkFrame("WXXX", str, m168397p(bArr, iM168403v, m168407z(bArr, iM168403v), C52597e.f210589b));
    }

    /* renamed from: v */
    public static int m168403v(int i14) {
        return (i14 == 0 || i14 == 3) ? 1 : 2;
    }

    /* renamed from: w */
    public static Charset m168404w(int i14) {
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? C52597e.f210589b : C52597e.f210590c : C52597e.f210591d : C52597e.f210593f;
    }

    /* renamed from: x */
    public static String m168405x(int i14, int i15, int i16, int i17, int i18) {
        return i14 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    /* renamed from: y */
    public static int m168406y(byte[] bArr, int i14, int i15) {
        int iM168407z = m168407z(bArr, i14);
        if (i15 == 0 || i15 == 3) {
            return iM168407z;
        }
        while (iM168407z < bArr.length - 1) {
            if ((iM168407z - i14) % 2 == 0 && bArr[iM168407z + 1] == 0) {
                return iM168407z;
            }
            iM168407z = m168407z(bArr, iM168407z + 1);
        }
        return bArr.length;
    }

    /* renamed from: z */
    public static int m168407z(byte[] bArr, int i14) {
        while (i14 < bArr.length) {
            if (bArr[i14] == 0) {
                return i14;
            }
            i14++;
        }
        return bArr.length;
    }

    @Override // p337j6.AbstractC36164c
    /* renamed from: b */
    public Metadata mo108225b(C36163b c36163b, ByteBuffer byteBuffer) {
        return m168408e(byteBuffer.array(), byteBuffer.limit());
    }

    /* renamed from: e */
    public Metadata m168408e(byte[] bArr, int i14) throws Throwable {
        ArrayList arrayList = new ArrayList();
        C4212y c4212y = new C4212y(bArr, i14);
        b bVarM168394m = m168394m(c4212y);
        if (bVarM168394m == null) {
            return null;
        }
        int iM19409f = c4212y.m19409f();
        int i15 = bVarM168394m.f215201a == 2 ? 6 : 10;
        int iM168383A = bVarM168394m.f215203c;
        if (bVarM168394m.f215202b) {
            iM168383A = m168383A(c4212y, bVarM168394m.f215203c);
        }
        c4212y.m19400T(iM19409f + iM168383A);
        boolean z14 = false;
        if (!m168384B(c4212y, bVarM168394m.f215201a, i15, false)) {
            if (bVarM168394m.f215201a != 4 || !m168384B(c4212y, 4, i15, true)) {
                C4203p.m19342h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM168394m.f215201a);
                return null;
            }
            z14 = true;
        }
        while (c4212y.m19404a() >= i15) {
            Id3Frame id3FrameM168392k = m168392k(bVarM168394m.f215201a, c4212y, z14, i15, this.f215200a);
            if (id3FrameM168392k != null) {
                arrayList.add(id3FrameM168392k);
            }
        }
        return new Metadata(arrayList);
    }

    public C53725b(a aVar) {
        this.f215200a = aVar;
    }
}

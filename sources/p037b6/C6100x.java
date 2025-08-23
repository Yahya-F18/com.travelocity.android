package p037b6;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import nm3.AbstractC55507l0;
import p037b6.C6102z;
import p441n6.C53725b;

/* compiled from: FlacMetadataReader.java */
/* renamed from: b6.x */
/* loaded from: classes12.dex */
public final class C6100x {

    /* compiled from: FlacMetadataReader.java */
    /* renamed from: b6.x$a */
    public static final class a {

        /* renamed from: a */
        public C6102z f31914a;

        public a(C6102z c6102z) {
            this.f31914a = c6102z;
        }
    }

    /* renamed from: a */
    public static boolean m27069a(InterfaceC6093r interfaceC6093r) throws IOException {
        C4212y c4212y = new C4212y(4);
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 4);
        return c4212y.m19390J() == 1716281667;
    }

    /* renamed from: b */
    public static int m27070b(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26885j();
        C4212y c4212y = new C4212y(2);
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 2);
        int iM19394N = c4212y.m19394N();
        if ((iM19394N >> 2) == 16382) {
            interfaceC6093r.mo26885j();
            return iM19394N;
        }
        interfaceC6093r.mo26885j();
        throw ParserException.m18851a("First frame does not start with sync code.", null);
    }

    /* renamed from: c */
    public static Metadata m27071c(InterfaceC6093r interfaceC6093r, boolean z14) throws Throwable {
        Metadata metadataM26954a = new C6068e0().m26954a(interfaceC6093r, z14 ? null : C53725b.f215199b);
        if (metadataM26954a == null || metadataM26954a.m18845e() == 0) {
            return null;
        }
        return metadataM26954a;
    }

    /* renamed from: d */
    public static Metadata m27072d(InterfaceC6093r interfaceC6093r, boolean z14) throws Throwable {
        interfaceC6093r.mo26885j();
        long jMo26886k = interfaceC6093r.mo26886k();
        Metadata metadataM27071c = m27071c(interfaceC6093r, z14);
        interfaceC6093r.mo26888m((int) (interfaceC6093r.mo26886k() - jMo26886k));
        return metadataM27071c;
    }

    /* renamed from: e */
    public static boolean m27073e(InterfaceC6093r interfaceC6093r, a aVar) throws IOException {
        interfaceC6093r.mo26885j();
        C4211x c4211x = new C4211x(new byte[4]);
        interfaceC6093r.mo26883h(c4211x.f23068a, 0, 4);
        boolean zM19368g = c4211x.m19368g();
        int iM19369h = c4211x.m19369h(7);
        int iM19369h2 = c4211x.m19369h(24) + 4;
        if (iM19369h == 0) {
            aVar.f31914a = m27076h(interfaceC6093r);
            return zM19368g;
        }
        C6102z c6102z = aVar.f31914a;
        if (c6102z == null) {
            throw new IllegalArgumentException();
        }
        if (iM19369h == 3) {
            aVar.f31914a = c6102z.m27083b(m27075g(interfaceC6093r, iM19369h2));
            return zM19368g;
        }
        if (iM19369h == 4) {
            aVar.f31914a = c6102z.m27084c(m27078j(interfaceC6093r, iM19369h2));
            return zM19368g;
        }
        if (iM19369h != 6) {
            interfaceC6093r.mo26888m(iM19369h2);
            return zM19368g;
        }
        C4212y c4212y = new C4212y(iM19369h2);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, iM19369h2);
        c4212y.m19402V(4);
        aVar.f31914a = c6102z.m27082a(AbstractC55507l0.m172889B(PictureFrame.m21597a(c4212y)));
        return zM19368g;
    }

    /* renamed from: f */
    public static C6102z.a m27074f(C4212y c4212y) {
        c4212y.m19402V(1);
        int iM19391K = c4212y.m19391K();
        long jM19409f = c4212y.m19409f() + iM19391K;
        int i14 = iM19391K / 18;
        long[] jArrCopyOf = new long[i14];
        long[] jArrCopyOf2 = new long[i14];
        int i15 = 0;
        while (true) {
            if (i15 >= i14) {
                break;
            }
            long jM19381A = c4212y.m19381A();
            if (jM19381A == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
                break;
            }
            jArrCopyOf[i15] = jM19381A;
            jArrCopyOf2[i15] = c4212y.m19381A();
            c4212y.m19402V(2);
            i15++;
        }
        c4212y.m19402V((int) (jM19409f - c4212y.m19409f()));
        return new C6102z.a(jArrCopyOf, jArrCopyOf2);
    }

    /* renamed from: g */
    public static C6102z.a m27075g(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        C4212y c4212y = new C4212y(i14);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, i14);
        return m27074f(c4212y);
    }

    /* renamed from: h */
    public static C6102z m27076h(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArr = new byte[38];
        interfaceC6093r.readFully(bArr, 0, 38);
        return new C6102z(bArr, 4);
    }

    /* renamed from: i */
    public static void m27077i(InterfaceC6093r interfaceC6093r) throws IOException {
        C4212y c4212y = new C4212y(4);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, 4);
        if (c4212y.m19390J() != 1716281667) {
            throw ParserException.m18851a("Failed to read FLAC stream marker.", null);
        }
    }

    /* renamed from: j */
    public static List<String> m27078j(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        C4212y c4212y = new C4212y(i14);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, i14);
        c4212y.m19402V(4);
        return Arrays.asList(C6092q0.m27047k(c4212y, false, false).f31895b);
    }
}

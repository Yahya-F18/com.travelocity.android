package p232f7;

import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.InterfaceC6093r;

/* compiled from: WavHeaderReader.java */
/* renamed from: f7.d */
/* loaded from: classes12.dex */
public final class C26479d {

    /* compiled from: WavHeaderReader.java */
    /* renamed from: f7.d$a */
    public static final class a {

        /* renamed from: a */
        public final int f96640a;

        /* renamed from: b */
        public final long f96641b;

        public a(int i14, long j14) {
            this.f96640a = i14;
            this.f96641b = j14;
        }

        /* renamed from: a */
        public static a m78719a(InterfaceC6093r interfaceC6093r, C4212y c4212y) throws IOException {
            interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 8);
            c4212y.m19401U(0);
            return new a(c4212y.m19420q(), c4212y.m19427x());
        }
    }

    /* renamed from: a */
    public static boolean m78714a(InterfaceC6093r interfaceC6093r) throws IOException {
        C4212y c4212y = new C4212y(8);
        int i14 = a.m78719a(interfaceC6093r, c4212y).f96640a;
        if (i14 != 1380533830 && i14 != 1380333108) {
            return false;
        }
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 4);
        c4212y.m19401U(0);
        int iM19420q = c4212y.m19420q();
        if (iM19420q == 1463899717) {
            return true;
        }
        C4203p.m19337c("WavHeaderReader", "Unsupported form type: " + iM19420q);
        return false;
    }

    /* renamed from: b */
    public static C26478c m78715b(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArr;
        C4212y c4212y = new C4212y(16);
        a aVarM78717d = m78717d(1718449184, interfaceC6093r, c4212y);
        C4176a.m19076g(aVarM78717d.f96641b >= 16);
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 16);
        c4212y.m19401U(0);
        int iM19429z = c4212y.m19429z();
        int iM19429z2 = c4212y.m19429z();
        int iM19428y = c4212y.m19428y();
        int iM19428y2 = c4212y.m19428y();
        int iM19429z3 = c4212y.m19429z();
        int iM19429z4 = c4212y.m19429z();
        int i14 = ((int) aVarM78717d.f96641b) - 16;
        if (i14 > 0) {
            bArr = new byte[i14];
            interfaceC6093r.mo26883h(bArr, 0, i14);
        } else {
            bArr = C4197k0.f23025f;
        }
        byte[] bArr2 = bArr;
        interfaceC6093r.mo26888m((int) (interfaceC6093r.mo26886k() - interfaceC6093r.getPosition()));
        return new C26478c(iM19429z, iM19429z2, iM19428y, iM19428y2, iM19429z3, iM19429z4, bArr2);
    }

    /* renamed from: c */
    public static long m78716c(InterfaceC6093r interfaceC6093r) throws IOException {
        C4212y c4212y = new C4212y(8);
        a aVarM78719a = a.m78719a(interfaceC6093r, c4212y);
        if (aVarM78719a.f96640a != 1685272116) {
            interfaceC6093r.mo26885j();
            return -1L;
        }
        interfaceC6093r.mo26887l(8);
        c4212y.m19401U(0);
        interfaceC6093r.mo26883h(c4212y.m19408e(), 0, 8);
        long jM19425v = c4212y.m19425v();
        interfaceC6093r.mo26888m(((int) aVarM78719a.f96641b) + 8);
        return jM19425v;
    }

    /* renamed from: d */
    public static a m78717d(int i14, InterfaceC6093r interfaceC6093r, C4212y c4212y) throws IOException {
        a aVarM78719a = a.m78719a(interfaceC6093r, c4212y);
        while (aVarM78719a.f96640a != i14) {
            C4203p.m19342h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarM78719a.f96640a);
            long j14 = aVarM78719a.f96641b + 8;
            if (j14 > 2147483647L) {
                throw ParserException.m18854d("Chunk is too large (~2GB+) to skip; id: " + aVarM78719a.f96640a);
            }
            interfaceC6093r.mo26888m((int) j14);
            aVarM78719a = a.m78719a(interfaceC6093r, c4212y);
        }
        return aVarM78719a;
    }

    /* renamed from: e */
    public static Pair<Long, Long> m78718e(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26885j();
        a aVarM78717d = m78717d(1684108385, interfaceC6093r, new C4212y(8));
        interfaceC6093r.mo26888m(8);
        return Pair.create(Long.valueOf(interfaceC6093r.getPosition()), Long.valueOf(aVarM78717d.f96641b));
    }
}

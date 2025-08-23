package p529q6;

import androidx.media3.common.util.C4212y;
import java.io.IOException;
import okhttp3.internal.p482ws.RealWebSocket;
import p037b6.InterfaceC6093r;

/* compiled from: Sniffer.java */
/* renamed from: q6.f */
/* loaded from: classes12.dex */
public final class C62007f {

    /* renamed from: a */
    public final C4212y f246567a = new C4212y(8);

    /* renamed from: b */
    public int f246568b;

    /* renamed from: a */
    public final long m193371a(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14 = 0;
        interfaceC6093r.mo26883h(this.f246567a.m19408e(), 0, 1);
        int i15 = this.f246567a.m19408e()[0] & 255;
        if (i15 == 0) {
            return Long.MIN_VALUE;
        }
        int i16 = 128;
        int i17 = 0;
        while ((i15 & i16) == 0) {
            i16 >>= 1;
            i17++;
        }
        int i18 = i15 & (~i16);
        interfaceC6093r.mo26883h(this.f246567a.m19408e(), 1, i17);
        while (i14 < i17) {
            i14++;
            i18 = (this.f246567a.m19408e()[i14] & 255) + (i18 << 8);
        }
        this.f246568b += i17 + 1;
        return i18;
    }

    /* renamed from: b */
    public boolean m193372b(InterfaceC6093r interfaceC6093r) throws IOException {
        long length = interfaceC6093r.getLength();
        long j14 = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (length != -1 && length <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j14 = length;
        }
        int i14 = (int) j14;
        interfaceC6093r.mo26883h(this.f246567a.m19408e(), 0, 4);
        long jM19390J = this.f246567a.m19390J();
        this.f246568b = 4;
        while (jM19390J != 440786851) {
            int i15 = this.f246568b + 1;
            this.f246568b = i15;
            if (i15 == i14) {
                return false;
            }
            interfaceC6093r.mo26883h(this.f246567a.m19408e(), 0, 1);
            jM19390J = ((jM19390J << 8) & (-256)) | (this.f246567a.m19408e()[0] & 255);
        }
        long jM193371a = m193371a(interfaceC6093r);
        long j15 = this.f246568b;
        if (jM193371a != Long.MIN_VALUE && (length == -1 || j15 + jM193371a < length)) {
            while (true) {
                int i16 = this.f246568b;
                long j16 = j15 + jM193371a;
                if (i16 < j16) {
                    if (m193371a(interfaceC6093r) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jM193371a2 = m193371a(interfaceC6093r);
                    if (jM193371a2 < 0 || jM193371a2 > 2147483647L) {
                        break;
                    }
                    if (jM193371a2 != 0) {
                        int i17 = (int) jM193371a2;
                        interfaceC6093r.mo26887l(i17);
                        this.f246568b += i17;
                    }
                } else if (i16 == j16) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}

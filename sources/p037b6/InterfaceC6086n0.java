package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import java.util.Arrays;
import p200e5.InterfaceC24014k;

/* compiled from: TrackOutput.java */
/* renamed from: b6.n0 */
/* loaded from: classes12.dex */
public interface InterfaceC6086n0 {

    /* compiled from: TrackOutput.java */
    /* renamed from: b6.n0$a */
    public static final class a {

        /* renamed from: a */
        public final int f31878a;

        /* renamed from: b */
        public final byte[] f31879b;

        /* renamed from: c */
        public final int f31880c;

        /* renamed from: d */
        public final int f31881d;

        public a(int i14, byte[] bArr, int i15, int i16) {
            this.f31878a = i14;
            this.f31879b = bArr;
            this.f31880c = i15;
            this.f31881d = i16;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f31878a == aVar.f31878a && this.f31880c == aVar.f31880c && this.f31881d == aVar.f31881d && Arrays.equals(this.f31879b, aVar.f31879b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f31878a * 31) + Arrays.hashCode(this.f31879b)) * 31) + this.f31880c) * 31) + this.f31881d;
        }
    }

    /* renamed from: a */
    void mo21324a(C4212y c4212y, int i14, int i15);

    /* renamed from: b */
    default void m27025b(C4212y c4212y, int i14) {
        mo21324a(c4212y, i14, 0);
    }

    /* renamed from: c */
    int mo21327c(InterfaceC24014k interfaceC24014k, int i14, boolean z14, int i15) throws IOException;

    /* renamed from: d */
    default int m27026d(InterfaceC24014k interfaceC24014k, int i14, boolean z14) throws IOException {
        return mo21327c(interfaceC24014k, i14, z14, 0);
    }

    /* renamed from: e */
    void mo21329e(long j14, int i14, int i15, int i16, a aVar);

    /* renamed from: f */
    void mo21330f(C4165a c4165a);
}

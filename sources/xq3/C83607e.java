package xq3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import vq3.InterfaceC78252b;

/* compiled from: SntpClient.java */
/* renamed from: xq3.e */
/* loaded from: classes11.dex */
public class C83607e {

    /* renamed from: a */
    public final InterfaceC78252b f344734a;

    /* renamed from: b */
    public final InterfaceC83605c f344735b;

    /* renamed from: c */
    public final InterfaceC83603a f344736c;

    /* compiled from: SntpClient.java */
    /* renamed from: xq3.e$a */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    /* compiled from: SntpClient.java */
    /* renamed from: xq3.e$b */
    public static final class b {

        /* renamed from: a */
        public final long f344737a;

        /* renamed from: b */
        public final long f344738b;

        /* renamed from: c */
        public final long f344739c;

        /* renamed from: d */
        public final InterfaceC78252b f344740d;

        public b(long j14, long j15, long j16, InterfaceC78252b interfaceC78252b) {
            this.f344737a = j14;
            this.f344738b = j15;
            this.f344739c = j16;
            this.f344740d = interfaceC78252b;
        }

        /* renamed from: a */
        public long m263536a() {
            return this.f344737a + this.f344739c + m263540e();
        }

        /* renamed from: b */
        public long m263537b() {
            return this.f344737a;
        }

        /* renamed from: c */
        public long m263538c() {
            return this.f344738b;
        }

        /* renamed from: d */
        public long m263539d() {
            return this.f344739c;
        }

        /* renamed from: e */
        public long m263540e() {
            return this.f344740d.mo245803d() - this.f344738b;
        }

        /* renamed from: f */
        public boolean m263541f() {
            return Math.abs((this.f344737a - this.f344738b) - (this.f344740d.mo245802c() - this.f344740d.mo245803d())) < 1000;
        }
    }

    public C83607e(InterfaceC78252b interfaceC78252b, InterfaceC83605c interfaceC83605c, InterfaceC83603a interfaceC83603a) {
        this.f344734a = interfaceC78252b;
        this.f344735b = interfaceC83605c;
        this.f344736c = interfaceC83603a;
    }

    /* renamed from: a */
    public static void m263531a(byte b14, byte b15, int i14, long j14) throws a {
        if (b14 == 3) {
            throw new a("unsynchronized server");
        }
        if (b15 != 4 && b15 != 5) {
            throw new a("untrusted mode: " + ((int) b15));
        }
        if (i14 != 0 && i14 <= 15) {
            if (j14 == 0) {
                throw new a("zero transmitTime");
            }
        } else {
            throw new a("untrusted stratum: " + i14);
        }
    }

    /* renamed from: b */
    public static long m263532b(byte[] bArr, int i14) {
        int i15 = bArr[i14];
        int i16 = bArr[i14 + 1];
        int i17 = bArr[i14 + 2];
        int i18 = bArr[i14 + 3];
        if ((i15 & 128) == 128) {
            i15 = (i15 & 127) + 128;
        }
        if ((i16 & 128) == 128) {
            i16 = (i16 & 127) + 128;
        }
        if ((i17 & 128) == 128) {
            i17 = (i17 & 127) + 128;
        }
        if ((i18 & 128) == 128) {
            i18 = (i18 & 127) + 128;
        }
        return (i15 << 24) + (i16 << 16) + (i17 << 8) + i18;
    }

    /* renamed from: c */
    public static long m263533c(byte[] bArr, int i14) {
        return ((m263532b(bArr, i14) - 2208988800L) * 1000) + ((m263532b(bArr, i14 + 4) * 1000) / 4294967296L);
    }

    /* renamed from: e */
    public static void m263534e(byte[] bArr, int i14, long j14) {
        long j15 = j14 / 1000;
        long j16 = j14 - (j15 * 1000);
        bArr[i14] = (byte) (r2 >> 24);
        bArr[i14 + 1] = (byte) (r2 >> 16);
        bArr[i14 + 2] = (byte) (r2 >> 8);
        bArr[i14 + 3] = (byte) (j15 + 2208988800L);
        long j17 = (j16 * 4294967296L) / 1000;
        bArr[i14 + 4] = (byte) (j17 >> 24);
        bArr[i14 + 5] = (byte) (j17 >> 16);
        bArr[i14 + 6] = (byte) (j17 >> 8);
        bArr[i14 + 7] = (byte) (Math.random() * 255.0d);
    }

    /* renamed from: d */
    public b m263535d(String str, Long l14) throws Throwable {
        byte[] bArrCopyOf;
        long jMo245803d;
        long j14;
        byte b14;
        byte b15;
        int i14;
        long jM263533c;
        long jM263533c2;
        DatagramSocket datagramSocketMo263528a = null;
        try {
            InetAddress inetAddressResolve = this.f344735b.resolve(str);
            datagramSocketMo263528a = this.f344736c.mo263528a();
            try {
                datagramSocketMo263528a.setSoTimeout(l14.intValue());
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacketMo263530c = this.f344736c.mo263530c(bArr, inetAddressResolve, 123);
                bArr[0] = 27;
                long jMo245802c = this.f344734a.mo245802c();
                long jMo245803d2 = this.f344734a.mo245803d();
                m263534e(bArr, 40, jMo245802c);
                datagramSocketMo263528a.send(datagramPacketMo263530c);
                bArrCopyOf = Arrays.copyOf(bArr, 48);
                datagramSocketMo263528a.receive(this.f344736c.mo263529b(bArrCopyOf));
                jMo245803d = this.f344734a.mo245803d();
                j14 = jMo245802c + (jMo245803d - jMo245803d2);
                byte b16 = bArrCopyOf[0];
                b14 = (byte) ((b16 >> 6) & 3);
                b15 = (byte) (b16 & 7);
                i14 = bArrCopyOf[1] & 255;
                jM263533c = m263533c(bArrCopyOf, 24);
                jM263533c2 = m263533c(bArrCopyOf, 32);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        try {
            long jM263533c3 = m263533c(bArrCopyOf, 40);
            m263531a(b14, b15, i14, jM263533c3);
            b bVar = new b(j14, jMo245803d, ((jM263533c2 - jM263533c) + (jM263533c3 - j14)) / 2, this.f344734a);
            datagramSocketMo263528a.close();
            return bVar;
        } catch (Throwable th6) {
            th = th6;
            datagramSocketMo263528a = datagramSocketMo263528a;
            if (datagramSocketMo263528a != null) {
                datagramSocketMo263528a.close();
            }
            throw th;
        }
    }
}

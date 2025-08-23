package yw3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import xw3.AbstractC84306a;

/* compiled from: NTPUDPClient.java */
/* renamed from: yw3.a */
/* loaded from: classes11.dex */
public final class C86322a extends AbstractC84306a {

    /* renamed from: g */
    public int f356230g = 3;

    /* renamed from: e */
    public C86325d m270921e(InetAddress inetAddress) throws IOException {
        return m270922f(inetAddress, 123);
    }

    /* renamed from: f */
    public C86325d m270922f(InetAddress inetAddress, int i14) throws IOException {
        if (!m265298b()) {
            m265299c();
        }
        C86323b c86323b = new C86323b();
        c86323b.mo270926b(3);
        c86323b.mo270929e(this.f356230g);
        DatagramPacket datagramPacketMo270927c = c86323b.mo270927c();
        datagramPacketMo270927c.setAddress(inetAddress);
        datagramPacketMo270927c.setPort(i14);
        C86323b c86323b2 = new C86323b();
        DatagramPacket datagramPacketMo270927c2 = c86323b2.mo270927c();
        c86323b.mo270931g(C86326e.m270952i());
        this.f347387c.send(datagramPacketMo270927c);
        this.f347387c.receive(datagramPacketMo270927c2);
        return new C86325d(c86323b2, System.currentTimeMillis(), false);
    }
}

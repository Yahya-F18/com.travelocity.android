package xw3;

import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.Charset;

/* compiled from: DatagramSocketClient.java */
/* renamed from: xw3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC84306a {

    /* renamed from: f */
    public static final InterfaceC84307b f347384f = new C84308c();

    /* renamed from: a */
    public Charset f347385a = Charset.defaultCharset();

    /* renamed from: c */
    public DatagramSocket f347387c = null;

    /* renamed from: b */
    public int f347386b = 0;

    /* renamed from: d */
    public boolean f347388d = false;

    /* renamed from: e */
    public InterfaceC84307b f347389e = f347384f;

    /* renamed from: a */
    public void m265297a() {
        DatagramSocket datagramSocket = this.f347387c;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
        this.f347387c = null;
        this.f347388d = false;
    }

    /* renamed from: b */
    public boolean m265298b() {
        return this.f347388d;
    }

    /* renamed from: c */
    public void m265299c() throws SocketException {
        DatagramSocket datagramSocketMo265301a = this.f347389e.mo265301a();
        this.f347387c = datagramSocketMo265301a;
        datagramSocketMo265301a.setSoTimeout(this.f347386b);
        this.f347388d = true;
    }

    /* renamed from: d */
    public void m265300d(int i14) {
        this.f347386b = i14;
    }
}

package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p336j5.AbstractC36132a;
import p336j5.C36137f;

/* loaded from: classes.dex */
public final class UdpDataSource extends AbstractC36132a {

    /* renamed from: e */
    public final int f23118e;

    /* renamed from: f */
    public final byte[] f23119f;

    /* renamed from: g */
    public final DatagramPacket f23120g;

    /* renamed from: h */
    public Uri f23121h;

    /* renamed from: i */
    public DatagramSocket f23122i;

    /* renamed from: j */
    public MulticastSocket f23123j;

    /* renamed from: k */
    public InetAddress f23124k;

    /* renamed from: l */
    public boolean f23125l;

    /* renamed from: m */
    public int f23126m;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th4, int i14) {
            super(th4, i14);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        Uri uri = c36137f.f138663a;
        this.f23121h = uri;
        String str = (String) C4176a.m19074e(uri.getHost());
        int port = this.f23121h.getPort();
        m108180q(c36137f);
        try {
            this.f23124k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f23124k, port);
            if (this.f23124k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f23123j = multicastSocket;
                multicastSocket.joinGroup(this.f23124k);
                this.f23122i = this.f23123j;
            } else {
                this.f23122i = new DatagramSocket(inetSocketAddress);
            }
            this.f23122i.setSoTimeout(this.f23118e);
            this.f23125l = true;
            m108181r(c36137f);
            return -1L;
        } catch (IOException e14) {
            throw new UdpDataSourceException(e14, 2001);
        } catch (SecurityException e15) {
            throw new UdpDataSourceException(e15, 2006);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        this.f23121h = null;
        MulticastSocket multicastSocket = this.f23123j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) C4176a.m19074e(this.f23124k));
            } catch (IOException unused) {
            }
            this.f23123j = null;
        }
        DatagramSocket datagramSocket = this.f23122i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f23122i = null;
        }
        this.f23124k = null;
        this.f23126m = 0;
        if (this.f23125l) {
            this.f23125l = false;
            m108179p();
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f23121h;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (i15 == 0) {
            return 0;
        }
        if (this.f23126m == 0) {
            try {
                ((DatagramSocket) C4176a.m19074e(this.f23122i)).receive(this.f23120g);
                int length = this.f23120g.getLength();
                this.f23126m = length;
                m108178o(length);
            } catch (SocketTimeoutException e14) {
                throw new UdpDataSourceException(e14, 2002);
            } catch (IOException e15) {
                throw new UdpDataSourceException(e15, 2001);
            }
        }
        int length2 = this.f23120g.getLength();
        int i16 = this.f23126m;
        int iMin = Math.min(i16, i15);
        System.arraycopy(this.f23119f, length2 - i16, bArr, i14, iMin);
        this.f23126m -= iMin;
        return iMin;
    }

    public UdpDataSource(int i14) {
        this(i14, SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG);
    }

    public UdpDataSource(int i14, int i15) {
        super(true);
        this.f23118e = i15;
        byte[] bArr = new byte[i14];
        this.f23119f = bArr;
        this.f23120g = new DatagramPacket(bArr, 0, i14);
    }
}

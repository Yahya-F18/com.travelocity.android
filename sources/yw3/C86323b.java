package yw3;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.net.DatagramPacket;
import java.util.Arrays;
import org.msgpack.core.MessagePack;

/* compiled from: NtpV3Impl.java */
/* renamed from: yw3.b */
/* loaded from: classes11.dex */
public class C86323b implements InterfaceC86324c {

    /* renamed from: a */
    public final byte[] f356231a = new byte[48];

    /* renamed from: b */
    public volatile DatagramPacket f356232b;

    /* renamed from: y */
    public static final int m270923y(byte b14) {
        return b14 & 255;
    }

    /* renamed from: z */
    public static final long m270924z(byte b14) {
        return b14 & 255;
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: a */
    public C86326e mo270925a() {
        return m270943s(24);
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: b */
    public void mo270926b(int i14) {
        byte[] bArr = this.f356231a;
        bArr[0] = (byte) ((i14 & 7) | (bArr[0] & 248));
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: c */
    public synchronized DatagramPacket mo270927c() {
        try {
            if (this.f356232b == null) {
                byte[] bArr = this.f356231a;
                this.f356232b = new DatagramPacket(bArr, bArr.length);
                this.f356232b.setPort(123);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.f356232b;
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: d */
    public C86326e mo270928d() {
        return m270943s(32);
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: e */
    public void mo270929e(int i14) {
        byte[] bArr = this.f356231a;
        bArr[0] = (byte) (((i14 & 7) << 3) | (bArr[0] & MessagePack.Code.EXT8));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f356231a, ((C86323b) obj).f356231a);
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: f */
    public C86326e mo270930f() {
        return m270943s(40);
    }

    @Override // yw3.InterfaceC86324c
    /* renamed from: g */
    public void mo270931g(C86326e c86326e) {
        m270948x(40, c86326e);
    }

    /* renamed from: h */
    public final int m270932h(int i14) {
        return m270923y(this.f356231a[i14 + 3]) | (m270923y(this.f356231a[i14]) << 24) | (m270923y(this.f356231a[i14 + 1]) << 16) | (m270923y(this.f356231a[i14 + 2]) << 8);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f356231a);
    }

    /* renamed from: i */
    public final long m270933i(int i14) {
        return m270924z(this.f356231a[i14 + 7]) | (m270924z(this.f356231a[i14]) << 56) | (m270924z(this.f356231a[i14 + 1]) << 48) | (m270924z(this.f356231a[i14 + 2]) << 40) | (m270924z(this.f356231a[i14 + 3]) << 32) | (m270924z(this.f356231a[i14 + 4]) << 24) | (m270924z(this.f356231a[i14 + 5]) << 16) | (m270924z(this.f356231a[i14 + 6]) << 8);
    }

    /* renamed from: j */
    public int m270934j() {
        return m270923y(this.f356231a[0]) & 7;
    }

    /* renamed from: k */
    public int m270935k() {
        return this.f356231a[2];
    }

    /* renamed from: l */
    public int m270936l() {
        return this.f356231a[3];
    }

    /* renamed from: m */
    public int m270937m() {
        return m270932h(12);
    }

    /* renamed from: n */
    public String m270938n() {
        int iM270944t = m270944t();
        int iM270942r = m270942r();
        if (iM270944t == 3 || iM270944t == 4) {
            if (iM270942r == 0 || iM270942r == 1) {
                return m270947w();
            }
            if (iM270944t == 4) {
                return m270945u();
            }
        }
        return iM270942r >= 2 ? m270946v() : m270945u();
    }

    /* renamed from: o */
    public int m270939o() {
        return m270932h(4);
    }

    /* renamed from: p */
    public int m270940p() {
        return m270932h(8);
    }

    /* renamed from: q */
    public double m270941q() {
        return m270940p() / 65.536d;
    }

    /* renamed from: r */
    public int m270942r() {
        return m270923y(this.f356231a[1]);
    }

    /* renamed from: s */
    public final C86326e m270943s(int i14) {
        return new C86326e(m270933i(i14));
    }

    /* renamed from: t */
    public int m270944t() {
        return (m270923y(this.f356231a[0]) >> 3) & 7;
    }

    public String toString() {
        return "[version:" + m270944t() + ", mode:" + m270934j() + ", poll:" + m270935k() + ", precision:" + m270936l() + ", delay:" + m270939o() + ", dispersion(ms):" + m270941q() + ", id:" + m270938n() + ", xmitTime:" + mo270930f().m270961s() + " ]";
    }

    /* renamed from: u */
    public final String m270945u() {
        return Integer.toHexString(m270937m());
    }

    /* renamed from: v */
    public final String m270946v() {
        return m270923y(this.f356231a[12]) + TypeaheadConstants.DOT_VALUE + m270923y(this.f356231a[13]) + TypeaheadConstants.DOT_VALUE + m270923y(this.f356231a[14]) + TypeaheadConstants.DOT_VALUE + m270923y(this.f356231a[15]);
    }

    /* renamed from: w */
    public final String m270947w() {
        char c14;
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 <= 3 && (c14 = (char) this.f356231a[i14 + 12]) != 0; i14++) {
            sb4.append(c14);
        }
        return sb4.toString();
    }

    /* renamed from: x */
    public final void m270948x(int i14, C86326e c86326e) {
        long jM270960r = c86326e == null ? 0L : c86326e.m270960r();
        for (int i15 = 7; i15 >= 0; i15--) {
            this.f356231a[i14 + i15] = (byte) (255 & jM270960r);
            jM270960r >>>= 8;
        }
    }
}

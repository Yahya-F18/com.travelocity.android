package p597s6;

import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.nio.ByteBuffer;
import java.util.UUID;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: PsshAtomUtil.java */
/* renamed from: s6.l */
/* loaded from: classes12.dex */
public final class C67942l {

    /* compiled from: PsshAtomUtil.java */
    /* renamed from: s6.l$a */
    public static final class a {

        /* renamed from: a */
        public final UUID f271692a;

        /* renamed from: b */
        public final int f271693b;

        /* renamed from: c */
        public final byte[] f271694c;

        /* renamed from: d */
        public final UUID[] f271695d;

        public a(UUID uuid, int i14, byte[] bArr, UUID[] uuidArr) {
            this.f271692a = uuid;
            this.f271693b = i14;
            this.f271694c = bArr;
            this.f271695d = uuidArr;
        }
    }

    /* renamed from: a */
    public static byte[] m213344a(UUID uuid, byte[] bArr) {
        return m213345b(uuid, null, bArr);
    }

    /* renamed from: b */
    public static byte[] m213345b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* renamed from: c */
    public static boolean m213346c(byte[] bArr) {
        return m213347d(bArr) != null;
    }

    /* renamed from: d */
    public static a m213347d(byte[] bArr) {
        UUID[] uuidArr;
        C4212y c4212y = new C4212y(bArr);
        if (c4212y.m19410g() < 32) {
            return null;
        }
        c4212y.m19401U(0);
        int iM19404a = c4212y.m19404a();
        int iM19420q = c4212y.m19420q();
        if (iM19420q != iM19404a) {
            C4203p.m19342h("PsshAtomUtil", "Advertised atom size (" + iM19420q + ") does not match buffer size: " + iM19404a);
            return null;
        }
        int iM19420q2 = c4212y.m19420q();
        if (iM19420q2 != 1886614376) {
            C4203p.m19342h("PsshAtomUtil", "Atom type is not pssh: " + iM19420q2);
            return null;
        }
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        if (iM213210c > 1) {
            C4203p.m19342h("PsshAtomUtil", "Unsupported pssh version: " + iM213210c);
            return null;
        }
        UUID uuid = new UUID(c4212y.m19381A(), c4212y.m19381A());
        if (iM213210c == 1) {
            int iM19392L = c4212y.m19392L();
            uuidArr = new UUID[iM19392L];
            for (int i14 = 0; i14 < iM19392L; i14++) {
                uuidArr[i14] = new UUID(c4212y.m19381A(), c4212y.m19381A());
            }
        } else {
            uuidArr = null;
        }
        int iM19392L2 = c4212y.m19392L();
        int iM19404a2 = c4212y.m19404a();
        if (iM19392L2 == iM19404a2) {
            byte[] bArr2 = new byte[iM19392L2];
            c4212y.m19415l(bArr2, 0, iM19392L2);
            return new a(uuid, iM213210c, bArr2, uuidArr);
        }
        C4203p.m19342h("PsshAtomUtil", "Atom data size (" + iM19392L2 + ") does not match the bytes left: " + iM19404a2);
        return null;
    }

    /* renamed from: e */
    public static byte[] m213348e(byte[] bArr, UUID uuid) {
        a aVarM213347d = m213347d(bArr);
        if (aVarM213347d == null) {
            return null;
        }
        if (uuid.equals(aVarM213347d.f271692a)) {
            return aVarM213347d.f271694c;
        }
        C4203p.m19342h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarM213347d.f271692a + TypeaheadConstants.DOT_VALUE);
        return null;
    }

    /* renamed from: f */
    public static UUID m213349f(byte[] bArr) {
        a aVarM213347d = m213347d(bArr);
        if (aVarM213347d == null) {
            return null;
        }
        return aVarM213347d.f271692a;
    }

    /* renamed from: g */
    public static int m213350g(byte[] bArr) {
        a aVarM213347d = m213347d(bArr);
        if (aVarM213347d == null) {
            return -1;
        }
        return aVarM213347d.f271693b;
    }
}

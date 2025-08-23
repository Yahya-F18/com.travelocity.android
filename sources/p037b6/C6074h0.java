package p037b6;

import com.expedia.bookings.utils.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;

/* compiled from: OpusUtil.java */
/* renamed from: b6.h0 */
/* loaded from: classes12.dex */
public class C6074h0 {
    /* renamed from: a */
    public static List<byte[]> m26976a(byte[] bArr) {
        long jM26986k = m26986k(m26981f(bArr));
        long jM26986k2 = m26986k(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m26977b(jM26986k));
        arrayList.add(m26977b(jM26986k2));
        return arrayList;
    }

    /* renamed from: b */
    public static byte[] m26977b(long j14) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j14).array();
    }

    /* renamed from: c */
    public static int m26978c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* renamed from: d */
    public static long m26979d(byte b14, byte b15) {
        int i14;
        int i15 = b14 & 255;
        int i16 = b14 & 3;
        if (i16 != 0) {
            i14 = 2;
            if (i16 != 1 && i16 != 2) {
                i14 = b15 & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i14 = 1;
        }
        int i17 = i15 >> 3;
        return i14 * (i17 >= 16 ? 2500 << r6 : i17 >= 12 ? Constants.LX_LAST_PAGE_INDEX << (i17 & 1) : (i17 & 3) == 3 ? 60000 : Constants.LX_LAST_PAGE_INDEX << r6);
    }

    /* renamed from: e */
    public static long m26980e(byte[] bArr) {
        return m26979d(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    /* renamed from: f */
    public static int m26981f(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* renamed from: g */
    public static boolean m26982g(long j14, long j15) {
        return j14 - j15 <= m26986k(3840L) / 1000;
    }

    /* renamed from: h */
    public static int m26983h(ByteBuffer byteBuffer) {
        int iM26984i = m26984i(byteBuffer);
        int i14 = byteBuffer.get(iM26984i + 26) + 27 + iM26984i;
        return (int) ((m26979d(byteBuffer.get(i14), byteBuffer.limit() - i14 > 1 ? byteBuffer.get(i14 + 1) : (byte) 0) * 48000) / 1000000);
    }

    /* renamed from: i */
    public static int m26984i(ByteBuffer byteBuffer) {
        if ((byteBuffer.get(5) & 2) == 0) {
            return 0;
        }
        byte b14 = byteBuffer.get(26);
        int i14 = 28;
        int i15 = 28;
        for (int i16 = 0; i16 < b14; i16++) {
            i15 += byteBuffer.get(i16 + 27);
        }
        byte b15 = byteBuffer.get(i15 + 26);
        for (int i17 = 0; i17 < b15; i17++) {
            i14 += byteBuffer.get(i15 + 27 + i17);
        }
        return i15 + i14;
    }

    /* renamed from: j */
    public static int m26985j(ByteBuffer byteBuffer) {
        return (int) ((m26979d(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    /* renamed from: k */
    public static long m26986k(long j14) {
        return (j14 * 1000000000) / 48000;
    }
}

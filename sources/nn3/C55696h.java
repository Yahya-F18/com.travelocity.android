package nn3;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: CLSUUID.java */
/* renamed from: nn3.h */
/* loaded from: classes10.dex */
public class C55696h {

    /* renamed from: b */
    public static final String f220764b = C55698i.m173757z(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* renamed from: c */
    public static final AtomicLong f220765c = new AtomicLong(0);

    /* renamed from: a */
    public final String f220766a;

    public C55696h() {
        byte[] bArr = new byte[10];
        m173725f(bArr);
        m173724e(bArr);
        m173723d(bArr);
        String strM173751t = C55698i.m173751t(bArr);
        Locale locale = Locale.US;
        this.f220766a = String.format(locale, "%s%s%s%s", strM173751t.substring(0, 12), strM173751t.substring(12, 16), strM173751t.subSequence(16, 20), f220764b.substring(0, 12)).toUpperCase(locale);
    }

    /* renamed from: a */
    public static byte[] m173720a(long j14) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j14);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* renamed from: b */
    public static byte[] m173721b(long j14) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j14);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* renamed from: c */
    public String m173722c() {
        return this.f220766a;
    }

    /* renamed from: d */
    public final void m173723d(byte[] bArr) {
        byte[] bArrM173721b = m173721b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrM173721b[0];
        bArr[9] = bArrM173721b[1];
    }

    /* renamed from: e */
    public final void m173724e(byte[] bArr) {
        byte[] bArrM173721b = m173721b(f220765c.incrementAndGet());
        bArr[6] = bArrM173721b[0];
        bArr[7] = bArrM173721b[1];
    }

    /* renamed from: f */
    public final void m173725f(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrM173720a = m173720a(time / 1000);
        bArr[0] = bArrM173720a[0];
        bArr[1] = bArrM173720a[1];
        bArr[2] = bArrM173720a[2];
        bArr[3] = bArrM173720a[3];
        byte[] bArrM173721b = m173721b(time % 1000);
        bArr[4] = bArrM173721b[0];
        bArr[5] = bArrM173721b[1];
    }

    public String toString() {
        return this.f220766a;
    }
}

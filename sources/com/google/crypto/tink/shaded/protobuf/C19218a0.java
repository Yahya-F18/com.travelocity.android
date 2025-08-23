package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Internal.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.a0 */
/* loaded from: classes10.dex */
public final class C19218a0 {

    /* renamed from: a */
    public static final Charset f63435a = Charset.forName("UTF-8");

    /* renamed from: b */
    public static final Charset f63436b = Charset.forName("ISO-8859-1");

    /* renamed from: c */
    public static final byte[] f63437c;

    /* renamed from: d */
    public static final ByteBuffer f63438d;

    /* renamed from: e */
    public static final AbstractC19244j f63439e;

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$a */
    public interface a extends i<Boolean> {
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$b */
    public interface b extends i<Double> {
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$c */
    public interface c {
        int getNumber();
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$d */
    public interface d<T extends c> {
        T findValueByNumber(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$e */
    public interface e {
        boolean isInRange(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$f */
    public interface f extends i<Float> {
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$g */
    public interface g extends i<Integer> {
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$h */
    public interface h extends i<Long> {
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$i */
    public interface i<E> extends List<E>, RandomAccess {
        /* renamed from: a */
        i<E> mo52422a(int i14);

        /* renamed from: f */
        void mo52423f();

        /* renamed from: g */
        boolean mo52424g();
    }

    static {
        byte[] bArr = new byte[0];
        f63437c = bArr;
        f63438d = ByteBuffer.wrap(bArr);
        f63439e = AbstractC19244j.m52742f(bArr);
    }

    /* renamed from: a */
    public static <T> T m52412a(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: b */
    public static <T> T m52413b(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: c */
    public static int m52414c(boolean z14) {
        return z14 ? 1231 : 1237;
    }

    /* renamed from: d */
    public static int m52415d(byte[] bArr) {
        return m52416e(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m52416e(byte[] bArr, int i14, int i15) {
        int iM52420i = m52420i(i15, bArr, i14, i15);
        if (iM52420i == 0) {
            return 1;
        }
        return iM52420i;
    }

    /* renamed from: f */
    public static int m52417f(long j14) {
        return (int) (j14 ^ (j14 >>> 32));
    }

    /* renamed from: g */
    public static boolean m52418g(byte[] bArr) {
        return C19267q1.m53029m(bArr);
    }

    /* renamed from: h */
    public static Object m52419h(Object obj, Object obj2) {
        return ((InterfaceC19266q0) obj).toBuilder().mo52409N0((InterfaceC19266q0) obj2).buildPartial();
    }

    /* renamed from: i */
    public static int m52420i(int i14, byte[] bArr, int i15, int i16) {
        for (int i17 = i15; i17 < i15 + i16; i17++) {
            i14 = (i14 * 31) + bArr[i17];
        }
        return i14;
    }

    /* renamed from: j */
    public static String m52421j(byte[] bArr) {
        return new String(bArr, f63435a);
    }
}

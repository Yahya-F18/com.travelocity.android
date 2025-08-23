package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Internal.java */
/* renamed from: com.google.protobuf.z */
/* loaded from: classes11.dex */
public final class C19531z {

    /* renamed from: a */
    public static final Charset f64753a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f64754b = Charset.forName("UTF-8");

    /* renamed from: c */
    public static final Charset f64755c = Charset.forName("ISO-8859-1");

    /* renamed from: d */
    public static final byte[] f64756d;

    /* renamed from: e */
    public static final ByteBuffer f64757e;

    /* renamed from: f */
    public static final AbstractC19482i f64758f;

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$a */
    public interface a extends i<Boolean> {
        @Override // 
        /* renamed from: a */
        i<Boolean> mo54234a(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$b */
    public interface b extends i<Double> {
        @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
        /* renamed from: a */
        i<Double> mo54234a(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$c */
    public interface c {
        int getNumber();
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$d */
    public interface d<T extends c> {
        T findValueByNumber(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$e */
    public interface e {
        boolean isInRange(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$f */
    public interface f extends i<Float> {
        @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
        /* renamed from: a */
        i<Float> mo54234a(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$g */
    public interface g extends i<Integer> {
        /* renamed from: C0 */
        void mo55051C0(int i14);

        /* renamed from: O */
        int mo55052O(int i14, int i15);

        @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
        /* renamed from: a */
        i<Integer> mo54234a(int i14);

        int getInt(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$h */
    public interface h extends i<Long> {
        @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
        /* renamed from: a */
        i<Long> mo54234a(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: com.google.protobuf.z$i */
    public interface i<E> extends List<E>, RandomAccess {
        /* renamed from: a */
        i<E> mo54234a(int i14);

        /* renamed from: f */
        void mo54175f();

        /* renamed from: g */
        boolean mo54176g();
    }

    static {
        byte[] bArr = new byte[0];
        f64756d = bArr;
        f64757e = ByteBuffer.wrap(bArr);
        f64758f = AbstractC19482i.m54352l(bArr);
    }

    /* renamed from: a */
    public static <T> T m55059a(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: b */
    public static <T> T m55060b(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: c */
    public static int m55061c(boolean z14) {
        return z14 ? 1231 : 1237;
    }

    /* renamed from: d */
    public static int m55062d(byte[] bArr) {
        return m55063e(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m55063e(byte[] bArr, int i14, int i15) {
        int iM55067i = m55067i(i15, bArr, i14, i15);
        if (iM55067i == 0) {
            return 1;
        }
        return iM55067i;
    }

    /* renamed from: f */
    public static int m55064f(long j14) {
        return (int) (j14 ^ (j14 >>> 32));
    }

    /* renamed from: g */
    public static boolean m55065g(byte[] bArr) {
        return C19520u1.m54904s(bArr);
    }

    /* renamed from: h */
    public static Object m55066h(Object obj, Object obj2) {
        return ((InterfaceC19513s0) obj).toBuilder().mergeFrom((InterfaceC19513s0) obj2).buildPartial();
    }

    /* renamed from: i */
    public static int m55067i(int i14, byte[] bArr, int i15, int i16) {
        for (int i17 = i15; i17 < i15 + i16; i17++) {
            i14 = (i14 * 31) + bArr[i17];
        }
        return i14;
    }

    /* renamed from: j */
    public static String m55068j(byte[] bArr) {
        return new String(bArr, f64754b);
    }
}

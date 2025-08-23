package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: Internal.java */
/* renamed from: androidx.datastore.preferences.protobuf.z */
/* loaded from: classes.dex */
public final class C3933z {

    /* renamed from: a */
    public static final Charset f21827a = Charset.forName("UTF-8");

    /* renamed from: b */
    public static final Charset f21828b = Charset.forName("ISO-8859-1");

    /* renamed from: c */
    public static final byte[] f21829c;

    /* renamed from: d */
    public static final ByteBuffer f21830d;

    /* renamed from: e */
    public static final AbstractC3889i f21831e;

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$a */
    public interface a extends i<Boolean> {
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$b */
    public interface b extends i<Double> {
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$c */
    public interface c {
        int getNumber();
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$d */
    public interface d<T extends c> {
        T findValueByNumber(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$e */
    public interface e {
        boolean isInRange(int i14);
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$f */
    public interface f extends i<Float> {
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$g */
    public interface g extends i<Integer> {
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$h */
    public interface h extends i<Long> {
    }

    /* compiled from: Internal.java */
    /* renamed from: androidx.datastore.preferences.protobuf.z$i */
    public interface i<E> extends List<E>, RandomAccess {
        /* renamed from: a */
        i<E> mo17098a(int i14);

        /* renamed from: f */
        void mo17101f();

        /* renamed from: g */
        boolean mo17102g();
    }

    static {
        byte[] bArr = new byte[0];
        f21829c = bArr;
        f21830d = ByteBuffer.wrap(bArr);
        f21831e = AbstractC3889i.m17361h(bArr);
    }

    /* renamed from: a */
    public static <T> T m17877a(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: b */
    public static <T> T m17878b(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: c */
    public static int m17879c(boolean z14) {
        return z14 ? 1231 : 1237;
    }

    /* renamed from: d */
    public static int m17880d(byte[] bArr) {
        return m17881e(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m17881e(byte[] bArr, int i14, int i15) {
        int iM17885i = m17885i(i15, bArr, i14, i15);
        if (iM17885i == 0) {
            return 1;
        }
        return iM17885i;
    }

    /* renamed from: f */
    public static int m17882f(long j14) {
        return (int) (j14 ^ (j14 >>> 32));
    }

    /* renamed from: g */
    public static boolean m17883g(byte[] bArr) {
        return C3912p1.m17674m(bArr);
    }

    /* renamed from: h */
    public static Object m17884h(Object obj, Object obj2) {
        return ((InterfaceC3911p0) obj).toBuilder().mo17077b((InterfaceC3911p0) obj2).buildPartial();
    }

    /* renamed from: i */
    public static int m17885i(int i14, byte[] bArr, int i15, int i16) {
        for (int i17 = i15; i17 < i15 + i16; i17++) {
            i14 = (i14 * 31) + bArr[i17];
        }
        return i14;
    }

    /* renamed from: j */
    public static String m17886j(byte[] bArr) {
        return new String(bArr, f21827a);
    }
}

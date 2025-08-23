package kotlin.reflect.jvm.internal.impl.protobuf;

import ev3.C25781a;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public class Internal {

    /* renamed from: a */
    public static final byte[] f163041a;

    /* renamed from: b */
    public static final ByteBuffer f163042b;

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends EnumLite> {
        T findValueByNumber(int i14);
    }

    static {
        byte[] bArr = new byte[0];
        f163041a = bArr;
        f163042b = ByteBuffer.wrap(bArr);
    }

    /* renamed from: a */
    public static boolean m128169a(byte[] bArr) {
        return C25781a.m76549e(bArr);
    }

    /* renamed from: b */
    public static String m128170b(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e14) {
            throw new RuntimeException("UTF-8 not supported?", e14);
        }
    }
}

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class BitEncoding {

    /* renamed from: a */
    public static final boolean f162816a;

    static {
        String property;
        try {
            property = System.getProperty("kotlin.jvm.serialization.use8to7");
        } catch (SecurityException unused) {
            property = null;
        }
        f162816a = InterfaceC20301b.a.f69438p.equals(property);
    }

    private BitEncoding() {
    }

    /* renamed from: a */
    public static /* synthetic */ void m127798a(int i14) {
        String str = (i14 == 1 || i14 == 3 || i14 == 6 || i14 == 8 || i14 == 10 || i14 == 12 || i14 == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 1 || i14 == 3 || i14 == 6 || i14 == 8 || i14 == 10 || i14 == 12 || i14 == 14) ? 2 : 3];
        if (i14 == 1 || i14 == 3 || i14 == 6 || i14 == 8 || i14 == 10 || i14 == 12 || i14 == 14) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[0] = "data";
        }
        if (i14 == 1) {
            objArr[1] = "encodeBytes";
        } else if (i14 == 3) {
            objArr[1] = "encode8to7";
        } else if (i14 == 6) {
            objArr[1] = "splitBytesToStringArray";
        } else if (i14 == 8) {
            objArr[1] = "decodeBytes";
        } else if (i14 == 10) {
            objArr[1] = "dropMarker";
        } else if (i14 == 12) {
            objArr[1] = "combineStringArrayIntoBytes";
        } else if (i14 != 14) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        } else {
            objArr[1] = "decode7to8";
        }
        switch (i14) {
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
                break;
            case 2:
                objArr[2] = "encode8to7";
                break;
            case 4:
                objArr[2] = "addModuloByte";
                break;
            case 5:
                objArr[2] = "splitBytesToStringArray";
                break;
            case 7:
                objArr[2] = "decodeBytes";
                break;
            case 9:
                objArr[2] = "dropMarker";
                break;
            case 11:
                objArr[2] = "combineStringArrayIntoBytes";
                break;
            case 13:
                objArr[2] = "decode7to8";
                break;
            default:
                objArr[2] = "encodeBytes";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 1 && i14 != 3 && i14 != 6 && i14 != 8 && i14 != 10 && i14 != 12 && i14 != 14) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* renamed from: b */
    public static void m127799b(@NotNull byte[] bArr, int i14) {
        if (bArr == null) {
            m127798a(4);
        }
        int length = bArr.length;
        for (int i15 = 0; i15 < length; i15++) {
            bArr[i15] = (byte) ((bArr[i15] + i14) & 127);
        }
    }

    @NotNull
    /* renamed from: c */
    public static byte[] m127800c(@NotNull String[] strArr) {
        if (strArr == null) {
            m127798a(11);
        }
        int length = 0;
        for (String str : strArr) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i14 = 0;
        for (String str2 : strArr) {
            int length2 = str2.length();
            int i15 = 0;
            while (i15 < length2) {
                bArr[i14] = (byte) str2.charAt(i15);
                i15++;
                i14++;
            }
        }
        return bArr;
    }

    @NotNull
    /* renamed from: d */
    public static byte[] m127801d(@NotNull byte[] bArr) {
        if (bArr == null) {
            m127798a(13);
        }
        int length = (bArr.length * 7) / 8;
        byte[] bArr2 = new byte[length];
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i14 + 1;
            int i18 = i15 + 1;
            bArr2[i16] = (byte) (((bArr[i14] & 255) >>> i15) + ((bArr[i17] & ((1 << i18) - 1)) << (7 - i15)));
            if (i15 == 6) {
                i14 += 2;
                i15 = 0;
            } else {
                i14 = i17;
                i15 = i18;
            }
        }
        return bArr2;
    }

    @NotNull
    /* renamed from: e */
    public static byte[] m127802e(@NotNull String[] strArr) {
        if (strArr == null) {
            m127798a(7);
        }
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char cCharAt = strArr[0].charAt(0);
            if (cCharAt == 0) {
                byte[] bArrM127836a = UtfEncodingKt.m127836a(m127803f(strArr));
                if (bArrM127836a == null) {
                    m127798a(8);
                }
                return bArrM127836a;
            }
            if (cCharAt == 65535) {
                strArr = m127803f(strArr);
            }
        }
        byte[] bArrM127800c = m127800c(strArr);
        m127799b(bArrM127800c, 127);
        return m127801d(bArrM127800c);
    }

    @NotNull
    /* renamed from: f */
    public static String[] m127803f(@NotNull String[] strArr) {
        if (strArr == null) {
            m127798a(9);
        }
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[0] = strArr2[0].substring(1);
        return strArr2;
    }
}

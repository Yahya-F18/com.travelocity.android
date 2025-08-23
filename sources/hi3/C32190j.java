package hi3;

import android.text.TextUtils;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhi3/j;", "", "<init>", "()V", "Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/io/File;", "file", "", "", "Lhi3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/File;)Ljava/util/Map;", "texts", "", "maxLen", "", "d", "(Ljava/lang/String;I)[I", "str", "b", "(Ljava/lang/String;)Ljava/lang/String;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: hi3.j */
/* loaded from: classes7.dex */
public final class C32190j {

    /* renamed from: a */
    @NotNull
    public static final C32190j f121022a = new C32190j();

    @JvmStatic
    /* renamed from: a */
    public static final File m95321a() {
        if (C72602a.m228783d(C32190j.class)) {
            return null;
        }
        try {
            File file = new File(C18749v.m49442l().getFilesDir(), "facebook_ml/");
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    return null;
                }
            }
            return file;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C32190j.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final Map<String, C32181a> m95322c(@NotNull File file) {
        Map<String, C32181a> map;
        Map<String, C32181a> map2 = null;
        if (C72602a.m228783d(C32190j.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(file, "file");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int iAvailable = fileInputStream.available();
                DataInputStream dataInputStream = new DataInputStream(fileInputStream);
                byte[] bArr = new byte[iAvailable];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                if (iAvailable < 4) {
                    return null;
                }
                int i14 = 0;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i15 = byteBufferWrap.getInt();
                int i16 = i15 + 4;
                if (iAvailable < i16) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(new String(bArr, 4, i15, Charsets.UTF_8));
                JSONArray jSONArrayNames = jSONObject.names();
                int length = jSONArrayNames.length();
                String[] strArr = new String[length];
                int i17 = length - 1;
                if (i17 >= 0) {
                    int i18 = 0;
                    while (true) {
                        int i19 = i18 + 1;
                        strArr[i18] = jSONArrayNames.getString(i18);
                        if (i19 > i17) {
                            break;
                        }
                        i18 = i19;
                    }
                }
                ArraysKt___ArraysJvmKt.m123142F(strArr);
                HashMap map3 = new HashMap();
                int i24 = 0;
                while (i24 < length) {
                    String str = strArr[i24];
                    i24++;
                    if (str != null) {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        int length2 = jSONArray.length();
                        int[] iArr = new int[length2];
                        int i25 = length2 - 1;
                        int i26 = 1;
                        map = map2;
                        if (i25 >= 0) {
                            int i27 = i14;
                            while (true) {
                                int i28 = i27 + 1;
                                try {
                                    int i29 = jSONArray.getInt(i27);
                                    iArr[i27] = i29;
                                    i26 *= i29;
                                    if (i28 > i25) {
                                        break;
                                    }
                                    i27 = i28;
                                } catch (Exception unused) {
                                    return map;
                                } catch (Throwable th4) {
                                    th = th4;
                                    C72602a.m228781b(th, C32190j.class);
                                    return map;
                                }
                            }
                        }
                        int i34 = i26 * 4;
                        int i35 = i16 + i34;
                        if (i35 > iAvailable) {
                            return map;
                        }
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i16, i34);
                        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                        C32181a c32181a = new C32181a(iArr);
                        byteBufferWrap2.asFloatBuffer().get(c32181a.getData(), 0, i26);
                        map3.put(str, c32181a);
                        i16 = i35;
                        i14 = 0;
                        map2 = map;
                    }
                }
                return map3;
            } catch (Exception unused2) {
                return map2;
            }
        } catch (Throwable th5) {
            th = th5;
            map = map2;
        }
    }

    @NotNull
    /* renamed from: b */
    public final String m95323b(@NotNull String str) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(str, "str");
            int length = str.length() - 1;
            int i14 = 0;
            boolean z14 = false;
            while (i14 <= length) {
                boolean z15 = Intrinsics.m123814i(str.charAt(!z14 ? i14 : length), 32) <= 0;
                if (z14) {
                    if (!z15) {
                        break;
                    }
                    length--;
                } else if (z15) {
                    i14++;
                } else {
                    z14 = true;
                }
            }
            Object[] array = new Regex("\\s+").m130255j(str.subSequence(i14, length + 1).toString(), 0).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String strJoin = TextUtils.join(" ", (String[]) array);
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(\" \", strArray)");
            return strJoin;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    @NotNull
    /* renamed from: d */
    public final int[] m95324d(@NotNull String texts, int maxLen) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            int[] iArr = new int[maxLen];
            String strM95323b = m95323b(texts);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
            if (strM95323b == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = strM95323b.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            if (maxLen > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    if (i14 < bytes.length) {
                        iArr[i14] = bytes[i14] & 255;
                    } else {
                        iArr[i14] = 0;
                    }
                    if (i15 >= maxLen) {
                        break;
                    }
                    i14 = i15;
                }
            }
            return iArr;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }
}

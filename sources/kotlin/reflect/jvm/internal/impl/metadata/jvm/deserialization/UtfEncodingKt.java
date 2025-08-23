package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: utfEncoding.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UtfEncodingKt {
    @NotNull
    /* renamed from: a */
    public static final byte[] m127836a(@NotNull String[] strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        int length = 0;
        for (String str : strings) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i14 = 0;
        for (String str2 : strings) {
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
}

package qg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ByteArrayExt.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([B)Ljava/lang/String;", "dd-sdk-android-internal_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: qg0.a */
/* loaded from: classes17.dex */
public final class C62320a {
    @NotNull
    /* renamed from: a */
    public static final String m194183a(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        StringBuilder sb4 = new StringBuilder(bArr.length * 2);
        for (byte b14 : bArr) {
            sb4.append("0123456789abcdef".charAt((b14 & 255) >>> 4));
            sb4.append("0123456789abcdef".charAt(b14 & 15));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }
}

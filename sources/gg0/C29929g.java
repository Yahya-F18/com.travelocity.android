package gg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NumberExt.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "", "b", "(I)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[B", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Ljava/lang/String;", "Ljava/math/BigInteger;", "d", "(Ljava/math/BigInteger;)Ljava/lang/String;", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gg0.g */
/* loaded from: classes17.dex */
public final class C29929g {
    @NotNull
    /* renamed from: a */
    public static final byte[] m89299a(int i14) {
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(i14).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "allocate(Int.SIZE_BYTES).putInt(this).array()");
        return bArrArray;
    }

    @NotNull
    /* renamed from: b */
    public static final String m89300b(int i14) {
        String string = Integer.toString(i14, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: c */
    public static final String m89301c(long j14) {
        String string = Long.toString(j14, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: d */
    public static final String m89302d(@NotNull BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "<this>");
        return m89301c(bigInteger.longValue());
    }
}

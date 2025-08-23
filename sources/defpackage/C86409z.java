package defpackage;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: HashingUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001f\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "b", "(Ljava/lang/String;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "input", "Lo;", "encryption", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lo;)Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z */
/* loaded from: classes19.dex */
public final class C86409z {
    /* renamed from: a */
    public static final String m271145a(String str, EnumC56439o enumC56439o) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(enumC56439o.getAlgorithm());
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String str2 = "";
        for (byte b14 : bArrDigest) {
            String str3 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b14)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            str2 = str2 + str3;
        }
        return str2;
    }

    @NotNull
    /* renamed from: b */
    public static final String m271146b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m271145a(str, EnumC56439o.f223671f);
    }

    @NotNull
    /* renamed from: c */
    public static final String m271147c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m271145a(str, EnumC56439o.f223670e);
    }
}

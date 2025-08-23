package com.expedia.packages.udp.priceSummary;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68177b;

/* compiled from: PricePresentationFragmentExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"", "Lsb3/b;", "toEGDSCardBackground", "(Ljava/lang/String;)Lsb3/b;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PricePresentationFragmentExtensionsKt {
    public static final EnumC68177b toEGDSCardBackground(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -1247255838:
                if (upperCase.equals("PLACEHOLDER_DARK")) {
                    return EnumC68177b.f272716h;
                }
                return null;
            case -937230358:
                if (upperCase.equals("GLOBAL_LOYALTY_MIDDLE")) {
                    return EnumC68177b.f272719k;
                }
                return null;
            case -67567662:
                if (upperCase.equals("GLOBAL_LOYALTY_STANDARD")) {
                    return EnumC68177b.f272717i;
                }
                return null;
            case -2609398:
                if (upperCase.equals("PLACEHOLDER_LIGHT")) {
                    return EnumC68177b.f272715g;
                }
                return null;
            case 199499007:
                if (upperCase.equals("GLOBAL_LOYALTY_LOW")) {
                    return EnumC68177b.f272718j;
                }
                return null;
            case 403216866:
                if (upperCase.equals("PRIMARY")) {
                    return EnumC68177b.f272713e;
                }
                return null;
            case 1553524838:
                if (upperCase.equals("GLOBAL_LOYALTY_EXTRA_HIGH")) {
                    return EnumC68177b.f272721m;
                }
                return null;
            case 1889376567:
                if (upperCase.equals("GLOBAL_LOYALTY_HIGH")) {
                    return EnumC68177b.f272720l;
                }
                return null;
            case 1968996692:
                if (upperCase.equals("SECONDARY")) {
                    return EnumC68177b.f272714f;
                }
                return null;
            case 2105384084:
                if (upperCase.equals("HIGHLIGHT")) {
                    return EnumC68177b.f272722n;
                }
                return null;
            default:
                return null;
        }
    }
}

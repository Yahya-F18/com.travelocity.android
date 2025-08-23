package com.expedia.bookings.extensions;

import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MatcherExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m122960d2 = {"firstIfFound", "", "Ljava/util/regex/Matcher;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MatcherExtensionsKt {
    public static final String firstIfFound(@NotNull Matcher matcher) {
        Intrinsics.checkNotNullParameter(matcher, "<this>");
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}

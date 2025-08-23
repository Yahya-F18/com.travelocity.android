package com.expedia.bookings.androidcommon.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringsUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\b¢\u0006\u0002\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/util/StringsUtil;", "", "<init>", "()V", "notNullOrBlank", "", "input", "", "", "([Ljava/lang/CharSequence;)Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StringsUtil {
    public static final int $stable = 0;

    @NotNull
    public static final StringsUtil INSTANCE = new StringsUtil();

    private StringsUtil() {
    }

    public final boolean notNullOrBlank(@NotNull CharSequence... input) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean z14 = false;
        for (CharSequence charSequence : input) {
            if (charSequence == null || StringsKt.m130339n0(charSequence)) {
                z14 = true;
                break;
            }
        }
        return !z14;
    }
}

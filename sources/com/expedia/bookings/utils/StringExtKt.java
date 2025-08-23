package com.expedia.bookings.utils;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: StringExt.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001\u001a\u0016\u0010\u0002\u001a\u00020\u0003*\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, m122960d2 = {"nullIfBlank", "", "isUUID", "", "shouldLogWarningIfInvalid", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StringExtKt {
    public static final boolean isUUID(String str, boolean z14) {
        if (str != null) {
            try {
                if (!StringsKt.m130339n0(str)) {
                    if (Intrinsics.m123810e(UUID.fromString(str).toString(), str)) {
                        return true;
                    }
                }
            } catch (IllegalArgumentException unused) {
                if (z14) {
                    System.err.println("[UUID] Invalid UUID string: " + str);
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean isUUID$default(String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return isUUID(str, z14);
    }

    public static final String nullIfBlank(String str) {
        if (str == null || StringsKt.m130339n0(str)) {
            return null;
        }
        return str;
    }
}

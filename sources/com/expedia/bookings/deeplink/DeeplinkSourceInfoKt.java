package com.expedia.bookings.deeplink;

import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkSourceInfo.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m122960d2 = {"DEEPLINK_SOURCE_INFO", "", "toDeeplinkSourceInfo", "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeeplinkSourceInfoKt {

    @NotNull
    public static final String DEEPLINK_SOURCE_INFO = "deeplinkSourceInfo";

    public static final DeeplinkSourceInfo toDeeplinkSourceInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return (DeeplinkSourceInfo) new C19427e().m53906l(str, DeeplinkSourceInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }
}

package com.expedia.utils;

import com.expedia.bookings.deeplink.DeepLinkFailureEvent;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemLoggerUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"EVENT_DATA_LOB", "", "EVENT_DATA_DEEPLINK_URL", "EVENT_DATA_ERROR_MESSAGE", "logDeepLinkFailure", "", "systemLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "lob", "url", GrowthMobileProviderImpl.MESSAGE, "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SystemLoggerUtilsKt {

    @NotNull
    public static final String EVENT_DATA_DEEPLINK_URL = "deeplinkUrl";

    @NotNull
    public static final String EVENT_DATA_ERROR_MESSAGE = "errorMessage";

    @NotNull
    public static final String EVENT_DATA_LOB = "lob";

    public static final void logDeepLinkFailure(@NotNull SystemEventLogger systemLogger, @NotNull String lob, @NotNull String url, String str) {
        Intrinsics.checkNotNullParameter(systemLogger, "systemLogger");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(url, "url");
        Map mapM123595o = C41077t.m123595o(TuplesKt.m122991a("lob", lob), TuplesKt.m122991a("deeplinkUrl", url));
        if (str != null) {
            mapM123595o.put("errorMessage", str);
        }
        SystemEventLogger.DefaultImpls.log$default(systemLogger, new DeepLinkFailureEvent(), mapM123595o, null, 4, null);
    }

    public static /* synthetic */ void logDeepLinkFailure$default(SystemEventLogger systemEventLogger, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        logDeepLinkFailure(systemEventLogger, str, str2, str3);
    }
}

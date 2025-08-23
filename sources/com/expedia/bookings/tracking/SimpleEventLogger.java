package com.expedia.bookings.tracking;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleEventLogger.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u001c\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/tracking/SimpleEventLogger;", "", "logAppOpen", "", "logCGPNotificationTap", "marketingLink", "", com.expedia.communications.Constants.INBOX_MARKETING_CODE_DETAIL, "logAppImpression", "queryParams", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SimpleEventLogger {
    void logAppImpression(@NotNull Map<String, String> queryParams);

    void logAppOpen();

    void logCGPNotificationTap(@NotNull String marketingLink, String marketingCodeDetail);
}

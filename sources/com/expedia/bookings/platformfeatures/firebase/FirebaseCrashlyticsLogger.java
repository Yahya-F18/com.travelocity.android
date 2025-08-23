package com.expedia.bookings.platformfeatures.firebase;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirebaseCrashlyticsLogger.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "", "logMessage", "", GrowthMobileProviderImpl.MESSAGE, "", "logException", "exception", "", "setCustomKey", Element.JSON_PROPERTY_KEY, "value", "", "", "setUserId", "userId", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FirebaseCrashlyticsLogger {
    void logException(@NotNull Throwable exception);

    void logMessage(@NotNull String message);

    void setCustomKey(@NotNull String key, int value);

    void setCustomKey(@NotNull String key, @NotNull String value);

    void setCustomKey(@NotNull String key, boolean value);

    void setUserId(@NotNull String userId);
}

package com.expedia.bookings.creditcard.utils.logger;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKCCSessionTokenLogger.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/utils/logger/OKCCEventLogger;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logDigitalWalletError", "", GrowthMobileProviderImpl.MESSAGE, "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface OKCCEventLogger extends SystemEventLogger {
    void logDigitalWalletError(@NotNull String message, Exception e14);
}

package com.expedia.bookings.creditcard.p073di;

import com.expedia.bookings.creditcard.utils.logger.OKCCEventLogger;
import com.expedia.bookings.creditcard.utils.logger.OKCCSystemEventLogger;
import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import com.expedia.creditcard.analytics.CreditCardClickstreamTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/di/CreditCardViewModelModule;", "", "bindsClickstreamTracking", "Lcom/expedia/creditcard/analytics/CreditCardAnalyticsTracking;", "tracking", "Lcom/expedia/creditcard/analytics/CreditCardClickstreamTracking;", "bindsOKCCSystemEventLogger", "Lcom/expedia/bookings/creditcard/utils/logger/OKCCEventLogger;", "sessionTokenLogger", "Lcom/expedia/bookings/creditcard/utils/logger/OKCCSystemEventLogger;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CreditCardViewModelModule {
    @NotNull
    CreditCardAnalyticsTracking bindsClickstreamTracking(@NotNull CreditCardClickstreamTracking tracking);

    @NotNull
    OKCCEventLogger bindsOKCCSystemEventLogger(@NotNull OKCCSystemEventLogger sessionTokenLogger);
}

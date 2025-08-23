package com.expedia.bookings.storefront.categoricalrecommendations;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoricalRecommendationsAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsAnalyticsActionHandler;", "", "Ln02/a;", "event", "", CarConstants.KEY_PAGE_IDENTIFIER, "", "trackCarouselInteraction", "(Ln02/a;Ljava/lang/String;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CategoricalRecommendationsAnalyticsActionHandler {
    void trackCarouselInteraction(@NotNull InterfaceC53526a event, @NotNull String pageIdentifier);
}

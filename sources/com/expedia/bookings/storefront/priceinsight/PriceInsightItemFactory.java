package com.expedia.bookings.storefront.priceinsight;

import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J9\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/priceinsight/PriceInsightItemFactory;", "", "priceInsightItem", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "data", "priceInsightLivePrices", "", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "isFnFVersion", "", "shouldAddBottomPadding", "(Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PriceInsightItemFactory {
    PriceInsightItem priceInsightItem(@NotNull PriceInsightItem data, @NotNull List<PriceInsightLivePriceItem> priceInsightLivePrices, Boolean isFnFVersion, Boolean shouldAddBottomPadding);
}

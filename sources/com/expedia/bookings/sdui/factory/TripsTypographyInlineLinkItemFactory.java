package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.sdui.TripsTypographyInlineTextItem;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyInlineLinkItemFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;", "", "", "Lcom/expedia/bookings/sdui/TripsTypographyInlineTextItem;", "textItems", "Lb53/a;", "style", "", "listPosition", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "Lj23/d$n1;", "create", "(Ljava/util/List;Lb53/a;Ljava/lang/Integer;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lj23/d$n1;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsTypographyInlineLinkItemFactory {

    /* compiled from: TripsTypographyInlineLinkItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC36062d.TypographyInlineLink create$default(TripsTypographyInlineLinkItemFactory tripsTypographyInlineLinkItemFactory, List list, EnumC6044a enumC6044a, Integer num, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i14 & 4) != 0) {
                num = null;
            }
            if ((i14 & 8) != 0) {
                sDUIImpressionAnalytics = null;
            }
            return tripsTypographyInlineLinkItemFactory.create(list, enumC6044a, num, sDUIImpressionAnalytics);
        }
    }

    @NotNull
    AbstractC36062d.TypographyInlineLink create(@NotNull List<TripsTypographyInlineTextItem> textItems, @NotNull EnumC6044a style, Integer listPosition, SDUIImpressionAnalytics impressionAnalytics);
}

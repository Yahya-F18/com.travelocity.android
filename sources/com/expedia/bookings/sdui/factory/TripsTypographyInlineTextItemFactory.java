package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewContentItem;
import com.expedia.bookings.sdui.TripsTypographyInlineTextItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyInlineTextItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;", "", "create", "Lcom/expedia/bookings/sdui/TripsTypographyInlineTextItem;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsTypographyInlineTextItemFactory {
    @NotNull
    TripsTypographyInlineTextItem create(@NotNull SDUITripsEmbeddedContentItem item);

    @NotNull
    TripsTypographyInlineTextItem create(@NotNull SDUITripsViewContentItem item);
}

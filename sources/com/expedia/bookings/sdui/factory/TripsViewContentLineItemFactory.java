package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewContentLineItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import j23.AbstractC36062d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewContentLineItemFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewContentLineItemFactory;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;", "lineItem", "Lb53/a;", "style", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;Lb53/a;ILcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lj23/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewContentLineItemFactory {
    @NotNull
    AbstractC36062d<?> create(@NotNull SDUITripsViewContentLineItem lineItem, @NotNull EnumC6044a style, int index, SDUIImpressionAnalytics impressionAnalytics);
}

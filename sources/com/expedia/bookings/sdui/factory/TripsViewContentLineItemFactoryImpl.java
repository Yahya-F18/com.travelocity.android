package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewContentItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewContentLineItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewContentLineItemFactory.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewContentLineItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsViewContentLineItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;", "typographyInlineLinkFactory", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;", "typographyInlineTextItemFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;", "lineItem", "Lb53/a;", "style", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;Lb53/a;ILcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lj23/d;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsViewContentLineItemFactoryImpl implements TripsViewContentLineItemFactory {
    public static final int $stable = 0;

    @NotNull
    private final TripsTypographyInlineLinkItemFactory typographyInlineLinkFactory;

    @NotNull
    private final TripsTypographyInlineTextItemFactory typographyInlineTextItemFactory;

    public TripsViewContentLineItemFactoryImpl(@NotNull TripsTypographyInlineLinkItemFactory typographyInlineLinkFactory, @NotNull TripsTypographyInlineTextItemFactory typographyInlineTextItemFactory) {
        Intrinsics.checkNotNullParameter(typographyInlineLinkFactory, "typographyInlineLinkFactory");
        Intrinsics.checkNotNullParameter(typographyInlineTextItemFactory, "typographyInlineTextItemFactory");
        this.typographyInlineLinkFactory = typographyInlineLinkFactory;
        this.typographyInlineTextItemFactory = typographyInlineTextItemFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsViewContentLineItemFactory
    @NotNull
    public AbstractC36062d<?> create(@NotNull SDUITripsViewContentLineItem lineItem, @NotNull EnumC6044a style, int index, SDUIImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(lineItem, "lineItem");
        Intrinsics.checkNotNullParameter(style, "style");
        TripsTypographyInlineLinkItemFactory tripsTypographyInlineLinkItemFactory = this.typographyInlineLinkFactory;
        List<SDUITripsViewContentItem> items = lineItem.getItems();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(this.typographyInlineTextItemFactory.create((SDUITripsViewContentItem) it.next()));
        }
        return tripsTypographyInlineLinkItemFactory.create(arrayList, style, Integer.valueOf(index + 1), impressionAnalytics);
    }
}

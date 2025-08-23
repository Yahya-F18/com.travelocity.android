package com.expedia.bookings.data.pricepresentation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PricePresentationLineItem;

/* compiled from: PricePresentationLineItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemFactory;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntryFactory;", "lineItemEntryFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntryFactory;)V", "Lrx/td;", "lineItem", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "create", "(Lrx/td;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntryFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PricePresentationLineItemFactoryImpl implements PricePresentationLineItemFactory {

    @NotNull
    private final PricePresentationLineItemEntryFactory lineItemEntryFactory;

    public PricePresentationLineItemFactoryImpl(@NotNull PricePresentationLineItemEntryFactory lineItemEntryFactory) {
        Intrinsics.checkNotNullParameter(lineItemEntryFactory, "lineItemEntryFactory");
        this.lineItemEntryFactory = lineItemEntryFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PricePresentationLineItemFactory
    @NotNull
    public PricePresentationLineItem create(@NotNull p587rx.PricePresentationLineItem lineItem) {
        p587rx.PricePresentationLineItemEntry pricePresentationLineItemEntry;
        Intrinsics.checkNotNullParameter(lineItem, "lineItem");
        PricePresentationLineItemEntry pricePresentationLineItemEntryCreate = this.lineItemEntryFactory.create(lineItem.getName().getPricePresentationLineItemEntry());
        PricePresentationLineItem.EnrichedValue enrichedValue = lineItem.getEnrichedValue();
        return new PricePresentationLineItem(pricePresentationLineItemEntryCreate, (enrichedValue == null || (pricePresentationLineItemEntry = enrichedValue.getPricePresentationLineItemEntry()) == null) ? null : this.lineItemEntryFactory.create(pricePresentationLineItemEntry));
    }
}

package com.expedia.bookings.data.pricepresentation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePricePresentationLineItem;
import p587rx.PackagePricePresentationLineItemEntry;

/* compiled from: PackagePricePresentationLineItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemEntryFactory;", "lineItemEntryFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemEntryFactory;)V", "Lrx/p9;", "lineItem", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "create", "(Lrx/p9;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemEntryFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationLineItemFactoryImpl implements PackagePricePresentationLineItemFactory {

    @NotNull
    private final PackagePricePresentationLineItemEntryFactory lineItemEntryFactory;

    public PackagePricePresentationLineItemFactoryImpl(@NotNull PackagePricePresentationLineItemEntryFactory lineItemEntryFactory) {
        Intrinsics.checkNotNullParameter(lineItemEntryFactory, "lineItemEntryFactory");
        this.lineItemEntryFactory = lineItemEntryFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationLineItemFactory
    @NotNull
    public PricePresentationLineItem create(@NotNull PackagePricePresentationLineItem lineItem) {
        PackagePricePresentationLineItemEntry packagePricePresentationLineItemEntry;
        Intrinsics.checkNotNullParameter(lineItem, "lineItem");
        PricePresentationLineItemEntry pricePresentationLineItemEntryCreate = this.lineItemEntryFactory.create(lineItem.getName().getPackagePricePresentationLineItemEntry());
        PackagePricePresentationLineItem.EnrichedValue enrichedValue = lineItem.getEnrichedValue();
        return new PricePresentationLineItem(pricePresentationLineItemEntryCreate, (enrichedValue == null || (packagePricePresentationLineItemEntry = enrichedValue.getPackagePricePresentationLineItemEntry()) == null) ? null : this.lineItemEntryFactory.create(packagePricePresentationLineItemEntry));
    }
}

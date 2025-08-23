package com.expedia.bookings.data.pricepresentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.APIIcon;
import p587rx.PackagePriceLineText;
import p587rx.PackagePricePresentationLineItemEntry;
import p587rx.PriceLineBadge;

/* compiled from: PackagePricePresentationLineItemEntryFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemEntryFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemEntryFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;", "priceLineTextFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;)V", "Lrx/q9;", "entry", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "create", "(Lrx/q9;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationLineItemEntryFactoryImpl implements PackagePricePresentationLineItemEntryFactory {

    @NotNull
    private final PackagePriceLineTextFactory priceLineTextFactory;

    public PackagePricePresentationLineItemEntryFactoryImpl(@NotNull PackagePriceLineTextFactory priceLineTextFactory) {
        Intrinsics.checkNotNullParameter(priceLineTextFactory, "priceLineTextFactory");
        this.priceLineTextFactory = priceLineTextFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationLineItemEntryFactory
    @NotNull
    public PricePresentationLineItemEntry create(@NotNull PackagePricePresentationLineItemEntry entry) {
        PriceLineBadge.Badge badge;
        PriceLineBadge.Badge badge2;
        PriceLineBadge.Graphic graphic;
        APIIcon aPIIcon;
        PriceLineBadge.Badge badge3;
        PriceLineBadge.Badge badge4;
        Intrinsics.checkNotNullParameter(entry, "entry");
        PackagePriceLineText packagePriceLineText = entry.getPrimaryMessage().getPackagePricePresentationLineItemMessage().getPackagePriceLineText();
        PriceLineText priceLineTextCreate = packagePriceLineText != null ? this.priceLineTextFactory.create(packagePriceLineText) : null;
        p587rx.PriceLineBadge priceLineBadge = entry.getPrimaryMessage().getPackagePricePresentationLineItemMessage().getPriceLineBadge();
        String text = (priceLineBadge == null || (badge4 = priceLineBadge.getBadge()) == null) ? null : badge4.getText();
        p587rx.PriceLineBadge priceLineBadge2 = entry.getPrimaryMessage().getPackagePricePresentationLineItemMessage().getPriceLineBadge();
        String accessibility = (priceLineBadge2 == null || (badge3 = priceLineBadge2.getBadge()) == null) ? null : badge3.getAccessibility();
        p587rx.PriceLineBadge priceLineBadge3 = entry.getPrimaryMessage().getPackagePricePresentationLineItemMessage().getPriceLineBadge();
        String id4 = (priceLineBadge3 == null || (badge2 = priceLineBadge3.getBadge()) == null || (graphic = badge2.getGraphic()) == null || (aPIIcon = graphic.getAPIIcon()) == null) ? null : aPIIcon.getId();
        p587rx.PriceLineBadge priceLineBadge4 = entry.getPrimaryMessage().getPackagePricePresentationLineItemMessage().getPriceLineBadge();
        PrimaryMessage primaryMessage = new PrimaryMessage(priceLineTextCreate, new PriceLineBadge(text, accessibility, id4, (priceLineBadge4 == null || (badge = priceLineBadge4.getBadge()) == null) ? null : badge.getTheme()));
        List<PackagePricePresentationLineItemEntry.SecondaryMessage> listM208788b = entry.m208788b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM208788b.iterator();
        while (it.hasNext()) {
            PackagePriceLineText packagePriceLineText2 = ((PackagePricePresentationLineItemEntry.SecondaryMessage) it.next()).getPackagePricePresentationLineItemMessage().getPackagePriceLineText();
            PriceLineText priceLineTextCreate2 = packagePriceLineText2 != null ? this.priceLineTextFactory.create(packagePriceLineText2) : null;
            if (priceLineTextCreate2 != null) {
                arrayList.add(priceLineTextCreate2);
            }
        }
        return new PricePresentationLineItemEntry(primaryMessage, arrayList);
    }
}

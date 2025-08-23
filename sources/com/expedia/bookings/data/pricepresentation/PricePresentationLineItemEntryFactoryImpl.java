package com.expedia.bookings.data.pricepresentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.APIIcon;
import p587rx.PriceLineBadge;
import p587rx.PricePresentationLineItemEntry;

/* compiled from: PricePresentationLineItemEntryFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntryFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntryFactory;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;", "priceLineTextFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;)V", "Lrx/ud;", "entry", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "create", "(Lrx/ud;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PricePresentationLineItemEntryFactoryImpl implements PricePresentationLineItemEntryFactory {

    @NotNull
    private final PriceLineTextFactory priceLineTextFactory;

    public PricePresentationLineItemEntryFactoryImpl(@NotNull PriceLineTextFactory priceLineTextFactory) {
        Intrinsics.checkNotNullParameter(priceLineTextFactory, "priceLineTextFactory");
        this.priceLineTextFactory = priceLineTextFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PricePresentationLineItemEntryFactory
    @NotNull
    public PricePresentationLineItemEntry create(@NotNull p587rx.PricePresentationLineItemEntry entry) {
        PriceLineBadge.Badge badge;
        PriceLineBadge.Graphic graphic;
        APIIcon aPIIcon;
        PriceLineBadge.Badge badge2;
        PriceLineBadge.Badge badge3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        p587rx.PriceLineText priceLineText = entry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineText();
        PriceLineText priceLineTextCreate = priceLineText != null ? this.priceLineTextFactory.create(priceLineText) : null;
        p587rx.PriceLineBadge priceLineBadge = entry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineBadge();
        String text = (priceLineBadge == null || (badge3 = priceLineBadge.getBadge()) == null) ? null : badge3.getText();
        p587rx.PriceLineBadge priceLineBadge2 = entry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineBadge();
        String accessibility = (priceLineBadge2 == null || (badge2 = priceLineBadge2.getBadge()) == null) ? null : badge2.getAccessibility();
        p587rx.PriceLineBadge priceLineBadge3 = entry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineBadge();
        PrimaryMessage primaryMessage = new PrimaryMessage(priceLineTextCreate, new PriceLineBadge(text, accessibility, (priceLineBadge3 == null || (badge = priceLineBadge3.getBadge()) == null || (graphic = badge.getGraphic()) == null || (aPIIcon = graphic.getAPIIcon()) == null) ? null : aPIIcon.getId(), (String) null, 8, (DefaultConstructorMarker) null));
        List<PricePresentationLineItemEntry.SecondaryMessage> listM209069b = entry.m209069b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM209069b.iterator();
        while (it.hasNext()) {
            p587rx.PriceLineText priceLineText2 = ((PricePresentationLineItemEntry.SecondaryMessage) it.next()).getPricePresentationLineItemMessage().getPriceLineText();
            PriceLineText priceLineTextCreate2 = priceLineText2 != null ? this.priceLineTextFactory.create(priceLineText2) : null;
            if (priceLineTextCreate2 != null) {
                arrayList.add(priceLineTextCreate2);
            }
        }
        return new PricePresentationLineItemEntry(primaryMessage, arrayList);
    }
}

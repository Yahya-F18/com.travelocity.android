package com.expedia.bookings.data.pricepresentation;

import ge.EgdsStandardMessagingCard;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePricePresentation;

/* compiled from: PackagePricePresentationFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;", "", "Lrx/g9;", "pricePresentation", "Lge/b8;", "reassuranceCard", "Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "create", "(Lrx/g9;Lge/b8;)Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PackagePricePresentationFactory {
    @NotNull
    PricePresentation create(@NotNull PackagePricePresentation pricePresentation, EgdsStandardMessagingCard reassuranceCard);
}

package com.expedia.bookings.data.pricepresentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PricePresentation;

/* compiled from: PricePresentationFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFactory;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSectionFactory;", "sectionFactory", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooterFactory;", "footerFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationSectionFactory;Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooterFactory;)V", "Lrx/sc;", "pricePresentation", "Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "create", "(Lrx/sc;)Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSectionFactory;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooterFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PricePresentationFactoryImpl implements PricePresentationFactory {

    @NotNull
    private final PricePresentationFooterFactory footerFactory;

    @NotNull
    private final PricePresentationSectionFactory sectionFactory;

    public PricePresentationFactoryImpl(@NotNull PricePresentationSectionFactory sectionFactory, @NotNull PricePresentationFooterFactory footerFactory) {
        Intrinsics.checkNotNullParameter(sectionFactory, "sectionFactory");
        Intrinsics.checkNotNullParameter(footerFactory, "footerFactory");
        this.sectionFactory = sectionFactory;
        this.footerFactory = footerFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PricePresentationFactory
    @NotNull
    public PricePresentation create(@NotNull p587rx.PricePresentation pricePresentation) {
        p587rx.PricePresentationFooter pricePresentationFooter;
        Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
        String primary = pricePresentation.getHeader().getPrimary();
        List<PricePresentation.Section> listM208973c = pricePresentation.m208973c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208973c, 10));
        Iterator<T> it = listM208973c.iterator();
        while (it.hasNext()) {
            arrayList.add(this.sectionFactory.create(((PricePresentation.Section) it.next()).getPricePresentationSection()));
        }
        PricePresentation.Footer footer = pricePresentation.getFooter();
        return new PricePresentation(primary, arrayList, (footer == null || (pricePresentationFooter = footer.getPricePresentationFooter()) == null) ? null : this.footerFactory.create(pricePresentationFooter), (PricePresentationReassuranceCard) null, 8, (DefaultConstructorMarker) null);
    }
}

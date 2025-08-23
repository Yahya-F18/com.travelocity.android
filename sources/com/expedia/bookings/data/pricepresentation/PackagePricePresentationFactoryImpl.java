package com.expedia.bookings.data.pricepresentation;

import ge.EgdsStandardMessagingCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePricePresentation;
import p587rx.PackagePricePresentationFooter;

/* compiled from: PackagePricePresentationFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSectionFactory;", "sectionFactory", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFooterFactory;", "footerFactory", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationReassuranceCardFactory;", "reassuranceCardFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSectionFactory;Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFooterFactory;Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationReassuranceCardFactory;)V", "Lrx/g9;", "pricePresentation", "Lge/b8;", "reassuranceCard", "Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "create", "(Lrx/g9;Lge/b8;)Lcom/expedia/bookings/data/pricepresentation/PricePresentation;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSectionFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFooterFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationReassuranceCardFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationFactoryImpl implements PackagePricePresentationFactory {

    @NotNull
    private final PackagePricePresentationFooterFactory footerFactory;

    @NotNull
    private final PackagePricePresentationReassuranceCardFactory reassuranceCardFactory;

    @NotNull
    private final PackagePricePresentationSectionFactory sectionFactory;

    public PackagePricePresentationFactoryImpl(@NotNull PackagePricePresentationSectionFactory sectionFactory, @NotNull PackagePricePresentationFooterFactory footerFactory, @NotNull PackagePricePresentationReassuranceCardFactory reassuranceCardFactory) {
        Intrinsics.checkNotNullParameter(sectionFactory, "sectionFactory");
        Intrinsics.checkNotNullParameter(footerFactory, "footerFactory");
        Intrinsics.checkNotNullParameter(reassuranceCardFactory, "reassuranceCardFactory");
        this.sectionFactory = sectionFactory;
        this.footerFactory = footerFactory;
        this.reassuranceCardFactory = reassuranceCardFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationFactory
    @NotNull
    public PricePresentation create(@NotNull PackagePricePresentation pricePresentation, EgdsStandardMessagingCard reassuranceCard) {
        PackagePricePresentationFooter packagePricePresentationFooter;
        Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
        String primary = pricePresentation.getHeader().getPrimary();
        List<PackagePricePresentation.Section> listM208273c = pricePresentation.m208273c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208273c, 10));
        Iterator<T> it = listM208273c.iterator();
        while (it.hasNext()) {
            arrayList.add(this.sectionFactory.create(((PackagePricePresentation.Section) it.next()).getPackagePricePresentationSection()));
        }
        PackagePricePresentation.Footer footer = pricePresentation.getFooter();
        return new PricePresentation(primary, arrayList, (footer == null || (packagePricePresentationFooter = footer.getPackagePricePresentationFooter()) == null) ? null : this.footerFactory.create(packagePricePresentationFooter), reassuranceCard != null ? this.reassuranceCardFactory.create(reassuranceCard) : null);
    }
}

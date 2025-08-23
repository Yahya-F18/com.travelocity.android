package com.expedia.bookings.data.pricepresentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePricePresentationLineItem;
import p587rx.PackagePricePresentationSubSection;

/* compiled from: PackagePricePresentationSubSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSubSectionFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSubSectionFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;", "lineItemFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;)V", "Lrx/da;", "subSection", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection;", "create", "(Lrx/da;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationSubSection;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationSubSectionFactoryImpl implements PackagePricePresentationSubSectionFactory {

    @NotNull
    private final PackagePricePresentationLineItemFactory lineItemFactory;

    public PackagePricePresentationSubSectionFactoryImpl(@NotNull PackagePricePresentationLineItemFactory lineItemFactory) {
        Intrinsics.checkNotNullParameter(lineItemFactory, "lineItemFactory");
        this.lineItemFactory = lineItemFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationSubSectionFactory
    @NotNull
    public PricePresentationSubSection create(@NotNull PackagePricePresentationSubSection subSection) {
        PackagePricePresentationLineItem packagePricePresentationLineItem;
        Intrinsics.checkNotNullParameter(subSection, "subSection");
        PackagePricePresentationSubSection.Header header = subSection.getHeader();
        PricePresentationLineItem pricePresentationLineItemCreate = (header == null || (packagePricePresentationLineItem = header.getPackagePricePresentationLineItem()) == null) ? null : this.lineItemFactory.create(packagePricePresentationLineItem);
        List<PackagePricePresentationSubSection.Item> listM208094b = subSection.m208094b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208094b, 10));
        Iterator<T> it = listM208094b.iterator();
        while (it.hasNext()) {
            arrayList.add(this.lineItemFactory.create(((PackagePricePresentationSubSection.Item) it.next()).getPackagePricePresentationLineItem()));
        }
        return new PricePresentationSubSection(pricePresentationLineItemCreate, arrayList);
    }
}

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
import p587rx.PackagePricePresentationSection;

/* compiled from: PackagePricePresentationSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSectionFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSectionFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;", "lineItemFactory", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSubSectionFactory;", "subSectionFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSubSectionFactory;)V", "Lrx/z9;", "section", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;", "create", "(Lrx/z9;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationLineItemFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationSubSectionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationSectionFactoryImpl implements PackagePricePresentationSectionFactory {

    @NotNull
    private final PackagePricePresentationLineItemFactory lineItemFactory;

    @NotNull
    private final PackagePricePresentationSubSectionFactory subSectionFactory;

    public PackagePricePresentationSectionFactoryImpl(@NotNull PackagePricePresentationLineItemFactory lineItemFactory, @NotNull PackagePricePresentationSubSectionFactory subSectionFactory) {
        Intrinsics.checkNotNullParameter(lineItemFactory, "lineItemFactory");
        Intrinsics.checkNotNullParameter(subSectionFactory, "subSectionFactory");
        this.lineItemFactory = lineItemFactory;
        this.subSectionFactory = subSectionFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationSectionFactory
    @NotNull
    public PricePresentationSection create(@NotNull PackagePricePresentationSection section) {
        PackagePricePresentationLineItem packagePricePresentationLineItem;
        Intrinsics.checkNotNullParameter(section, "section");
        PackagePricePresentationSection.Header header = section.getHeader();
        PricePresentationLineItem pricePresentationLineItemCreate = (header == null || (packagePricePresentationLineItem = header.getPackagePricePresentationLineItem()) == null) ? null : this.lineItemFactory.create(packagePricePresentationLineItem);
        List<PackagePricePresentationSection.SubSection> listM209324b = section.m209324b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM209324b, 10));
        Iterator<T> it = listM209324b.iterator();
        while (it.hasNext()) {
            arrayList.add(this.subSectionFactory.create(((PackagePricePresentationSection.SubSection) it.next()).getPackagePricePresentationSubSection()));
        }
        return new PricePresentationSection(pricePresentationLineItemCreate, arrayList);
    }
}

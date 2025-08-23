package com.expedia.bookings.data.pricepresentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePriceLineText;
import p587rx.PackagePricePresentationFooter;

/* compiled from: PackagePricePresentationFooterFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFooterFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationFooterFactory;", "Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;", "priceLineTextFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;)V", "Lrx/h9;", "footer", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "create", "(Lrx/h9;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationFooterFactoryImpl implements PackagePricePresentationFooterFactory {

    @NotNull
    private final PackagePriceLineTextFactory priceLineTextFactory;

    public PackagePricePresentationFooterFactoryImpl(@NotNull PackagePriceLineTextFactory priceLineTextFactory) {
        Intrinsics.checkNotNullParameter(priceLineTextFactory, "priceLineTextFactory");
        this.priceLineTextFactory = priceLineTextFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationFooterFactory
    @NotNull
    public PricePresentationFooter create(@NotNull PackagePricePresentationFooter footer) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        String header = footer.getHeader();
        List<PackagePricePresentationFooter.Message> listM208337b = footer.m208337b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM208337b.iterator();
        while (it.hasNext()) {
            PackagePriceLineText packagePriceLineText = ((PackagePricePresentationFooter.Message) it.next()).getPackagePricePresentationLineItemMessage().getPackagePriceLineText();
            PriceLineText priceLineTextCreate = packagePriceLineText != null ? this.priceLineTextFactory.create(packagePriceLineText) : null;
            if (priceLineTextCreate != null) {
                arrayList.add(priceLineTextCreate);
            }
        }
        return new PricePresentationFooter(header, arrayList);
    }
}

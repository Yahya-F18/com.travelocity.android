package com.expedia.bookings.data.pricepresentation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.PricePresentationFooter;

/* compiled from: PricePresentationFooterFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooterFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooterFactory;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;", "priceLineTextFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;)V", "Lrx/ld;", "footer", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "create", "(Lrx/ld;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationFooter;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PricePresentationFooterFactoryImpl implements PricePresentationFooterFactory {

    @NotNull
    private final PriceLineTextFactory priceLineTextFactory;

    public PricePresentationFooterFactoryImpl(@NotNull PriceLineTextFactory priceLineTextFactory) {
        Intrinsics.checkNotNullParameter(priceLineTextFactory, "priceLineTextFactory");
        this.priceLineTextFactory = priceLineTextFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PricePresentationFooterFactory
    @NotNull
    public PricePresentationFooter create(@NotNull p587rx.PricePresentationFooter footer) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        String header = footer.getHeader();
        List<PricePresentationFooter.Message> listM208546b = footer.m208546b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM208546b.iterator();
        while (it.hasNext()) {
            p587rx.PriceLineText priceLineText = ((PricePresentationFooter.Message) it.next()).getPricePresentationLineItemMessage().getPriceLineText();
            PriceLineText priceLineTextCreate = priceLineText != null ? this.priceLineTextFactory.create(priceLineText) : null;
            if (priceLineTextCreate != null) {
                arrayList.add(priceLineTextCreate);
            }
        }
        return new PricePresentationFooter(header, arrayList);
    }
}

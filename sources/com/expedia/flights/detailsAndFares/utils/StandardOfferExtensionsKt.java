package com.expedia.flights.detailsAndFares.utils;

import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsStandardOffer;
import p714wr.SubText;

/* compiled from: StandardOfferExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Lwr/cf$f0;", "Lwr/fb;", "toDiscountPriceSection", "(Ljava/util/List;)Ljava/util/List;", "subtext", "priceInformationToDiscount", "(Lwr/cf$f0;)Lwr/fb;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StandardOfferExtensionsKt {
    private static final SubText priceInformationToDiscount(FlightsStandardOffer.SubText subText) {
        return new SubText(subText.get__typename(), subText.getFlightsEgdsStylizedText(), new EgdsTextWrapper("", null, null, null, null, null, null, null, null, null));
    }

    @NotNull
    public static final List<SubText> toDiscountPriceSection(@NotNull List<FlightsStandardOffer.SubText> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<FlightsStandardOffer.SubText> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(priceInformationToDiscount((FlightsStandardOffer.SubText) it.next()));
        }
        return arrayList;
    }
}

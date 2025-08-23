package com.expedia.hotels.searchresults.tracking;

import java.util.Iterator;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qd2.GalleryData;

/* compiled from: AnalyticsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lqd2/a;", "Lke/m4$a;", "allHotelProductsInteractionAnalytics", "(Lqd2/a;)Lke/m4$a;", "searchMetaGlobalInteractionAnalytics", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class AnalyticsExtensionsKt {
    public static final UisPrimeClientSideAnalytics.UisPrimeMessage allHotelProductsInteractionAnalytics(@NotNull GalleryData galleryData) {
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        Intrinsics.checkNotNullParameter(galleryData, "<this>");
        UisPrimeClientSideAnalytics intersectionAnalytics = galleryData.getIntersectionAnalytics();
        Object obj = null;
        if (intersectionAnalytics == null || (listM120756c = intersectionAnalytics.m120756c()) == null) {
            return null;
        }
        Iterator<T> it = listM120756c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(UISPrimeMessageSchemaName.ALL_HOTEL_PRODUCTS.getValue(), ((UisPrimeClientSideAnalytics.UisPrimeMessage) next).getSchemaName())) {
                obj = next;
                break;
            }
        }
        return (UisPrimeClientSideAnalytics.UisPrimeMessage) obj;
    }

    public static final UisPrimeClientSideAnalytics.UisPrimeMessage searchMetaGlobalInteractionAnalytics(@NotNull GalleryData galleryData) {
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        Intrinsics.checkNotNullParameter(galleryData, "<this>");
        UisPrimeClientSideAnalytics intersectionAnalytics = galleryData.getIntersectionAnalytics();
        Object obj = null;
        if (intersectionAnalytics == null || (listM120756c = intersectionAnalytics.m120756c()) == null) {
            return null;
        }
        Iterator<T> it = listM120756c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(UISPrimeMessageSchemaName.SEARCH_META_GLOBAL.getValue(), ((UisPrimeClientSideAnalytics.UisPrimeMessage) next).getSchemaName())) {
                obj = next;
                break;
            }
        }
        return (UisPrimeClientSideAnalytics.UisPrimeMessage) obj;
    }
}

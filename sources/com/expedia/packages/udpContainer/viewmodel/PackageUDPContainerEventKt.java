package com.expedia.packages.udpContainer.viewmodel;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.GTCarouselInput;
import com.expedia.packages.utils.PackageSearchParamsUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageUDPContainerEvent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"getGTData", "Lcom/expedia/packages/udp/data/GTCarouselInput;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "udpCachedGTOfferToken", "", "", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageUDPContainerEventKt {
    @NotNull
    public static final GTCarouselInput getGTData(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull CalendarRules calendarRules, @NotNull PackageSearchParams packageSearchParams, @NotNull List<String> udpCachedGTOfferToken) {
        PropertyNaturalKey propertyNaturalKey;
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "<this>");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        Intrinsics.checkNotNullParameter(udpCachedGTOfferToken, "udpCachedGTOfferToken");
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
        return new GTCarouselInput(PackageSearchParamsUtilsKt.toGTProductShoppingCriteriaInput(packageSearchParams, calendarRules, null, (propertyPrimers == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey.getPropertyId(), udpCachedGTOfferToken));
    }
}

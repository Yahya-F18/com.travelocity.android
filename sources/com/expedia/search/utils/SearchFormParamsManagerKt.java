package com.expedia.search.utils;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.extensions.HotelSearchParamsGraphQLExtensionsKt;
import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormParamsManager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lmd0/w23;", "toPropertyCriteriaInput", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lmd0/w23;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lmd0/ty2;", "toProductShoppingCriteriaInput", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lmd0/ty2;", "", "SEARCH_FORM_PARAMS_DELAY", "J", "search_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormParamsManagerKt {
    private static final long SEARCH_FORM_PARAMS_DELAY = 1000;

    @NotNull
    public static final ProductShoppingCriteriaInput toProductShoppingCriteriaInput(PackageSearchParams packageSearchParams) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(companion.m146519c(packageSearchParams != null ? PackagesSearchUtilsKt.toPrimaryCarCriteriaInput(packageSearchParams) : null), null, companion.m146519c(packageSearchParams != null ? PackagesSearchUtilsKt.toPrimaryFlightCriteriaInput(packageSearchParams) : null), null, companion.m146519c(packageSearchParams != null ? PackagesSearchUtilsKt.toPrimaryPropertyCriteriaInput(packageSearchParams) : null), 10, null), AbstractC46506w0.a.f186573b);
    }

    public static final PropertySearchCriteriaInput toPropertyCriteriaInput(HotelSearchParams hotelSearchParams) {
        AbstractC46506w0 criteria$default;
        if (hotelSearchParams == null || (criteria$default = HotelSearchParamsGraphQLExtensionsKt.toCriteria$default(hotelSearchParams, null, true, 1, null)) == null) {
            return null;
        }
        return (PropertySearchCriteriaInput) criteria$default.m146515a();
    }
}

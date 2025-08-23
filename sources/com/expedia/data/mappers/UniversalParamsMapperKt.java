package com.expedia.data.mappers;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.data.SelectedValue;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalFilterParamsKt;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.mappers.productsearch.LodgingSearchParamsTransformerKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalParamsMapper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/data/UniversalSearchParams;", "searchParams", "Lcom/expedia/data/UniversalFilterParams;", "filterParams", "Lma/w0;", "Lmd0/w23;", "getPropertySearchCriteriaInput", "(Lcom/expedia/data/UniversalSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lma/w0;", "Lcom/expedia/data/lodging/LodgingSearchParams;", "getPropertySearchCriteriaInputNotOptional", "(Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lmd0/w23;", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "searchId", "privacyTrackingState", "", "Lcom/expedia/data/SelectedValue;", "generateAdditionalSelections", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;", "getShopWithPointsSelectedValue", "(Z)Lcom/expedia/data/SelectedValue;", "getSearchIdSelectedValue", "(Ljava/lang/String;)Lcom/expedia/data/SelectedValue;", "getPrivacyTrackingStateSelectedValue", "getPetAllowedSelectedValue", "()Ljava/util/List;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalParamsMapperKt {
    @NotNull
    public static final List<SelectedValue> generateAdditionalSelections(boolean z14, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getShopWithPointsSelectedValue(z14));
        if (str != null) {
            arrayList.add(getSearchIdSelectedValue(str));
        }
        if (str2 != null) {
            arrayList.add(getPrivacyTrackingStateSelectedValue(str2));
        }
        return arrayList;
    }

    @NotNull
    public static final List<SelectedValue> getPetAllowedSelectedValue() {
        return C41063f.m123530q(new SelectedValue("house_rules_group", "pets_allowed"), new SelectedValue(Constants.HOTEL_FILTER_AMENITIES_KEY, "PETS"));
    }

    private static final SelectedValue getPrivacyTrackingStateSelectedValue(String str) {
        return new SelectedValue("privacyTrackingState", str);
    }

    @NotNull
    public static final AbstractC46506w0<PropertySearchCriteriaInput> getPropertySearchCriteriaInput(@NotNull UniversalSearchParams searchParams, @NotNull UniversalFilterParams filterParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        return searchParams instanceof LodgingSearchParams ? AbstractC46506w0.INSTANCE.m146519c(getPropertySearchCriteriaInputNotOptional((LodgingSearchParams) searchParams, filterParams)) : AbstractC46506w0.INSTANCE.m146517a();
    }

    @NotNull
    public static final PropertySearchCriteriaInput getPropertySearchCriteriaInputNotOptional(@NotNull LodgingSearchParams searchParams, @NotNull UniversalFilterParams filterParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        return new PropertySearchCriteriaInput(LodgingSearchParamsTransformerKt.toPrimaryPropertyCriteriaInput(searchParams), AbstractC46506w0.INSTANCE.m146519c(UniversalFilterParamsKt.toShoppingSearchCriteriaInput$default(filterParams, null, generateAdditionalSelections(searchParams.getShopWithPoints(), searchParams.getSearchId(), searchParams.getPrivacyTrackingState()), 1, null)));
    }

    private static final SelectedValue getSearchIdSelectedValue(String str) {
        return new SelectedValue("searchId", str);
    }

    private static final SelectedValue getShopWithPointsSelectedValue(boolean z14) {
        return new SelectedValue("useRewards", z14 ? Constants.SHOP_WITH_POINTS : Constants.SHOP_WITHOUT_POINTS);
    }
}

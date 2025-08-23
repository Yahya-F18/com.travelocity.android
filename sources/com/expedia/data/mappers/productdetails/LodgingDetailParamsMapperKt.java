package com.expedia.data.mappers.productdetails;

import com.expedia.data.UniversalFilterParams;
import com.expedia.data.lodging.LodgingDetailParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.mappers.UniversalParamsMapperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import md0.TravelSearchCriteriaInput;
import md0.ox2;
import md0.xh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingDetailParamsMapper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingDetailParams;", "Lcom/expedia/data/lodging/LodgingSearchParams;", "searchParams", "Lcom/expedia/data/UniversalFilterParams;", "filterParams", "Lmd0/jx2;", "toProductIdentifierInput", "(Lcom/expedia/data/lodging/LodgingDetailParams;Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lmd0/jx2;", "Lmd0/mo3;", "toTravelSearchCriteriaInput", "(Lcom/expedia/data/lodging/LodgingDetailParams;Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lmd0/mo3;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingDetailParamsMapperKt {
    @NotNull
    public static final ProductIdentifierInput toProductIdentifierInput(@NotNull LodgingDetailParams lodgingDetailParams, @NotNull LodgingSearchParams searchParams, @NotNull UniversalFilterParams filterParams) {
        Intrinsics.checkNotNullParameter(lodgingDetailParams, "<this>");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        String id4 = lodgingDetailParams.getId();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ProductIdentifierInput(id4, companion.m146518b(ox2.f197338m), null, null, companion.m146519c(toTravelSearchCriteriaInput(lodgingDetailParams, searchParams, filterParams)), xh1.INSTANCE.m162308a(lodgingDetailParams.getIdType()), 12, null);
    }

    public static /* synthetic */ ProductIdentifierInput toProductIdentifierInput$default(LodgingDetailParams lodgingDetailParams, LodgingSearchParams lodgingSearchParams, UniversalFilterParams universalFilterParams, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            universalFilterParams = new UniversalFilterParams(null, null, null, null, 15, null);
        }
        return toProductIdentifierInput(lodgingDetailParams, lodgingSearchParams, universalFilterParams);
    }

    @NotNull
    public static final TravelSearchCriteriaInput toTravelSearchCriteriaInput(@NotNull LodgingDetailParams lodgingDetailParams, @NotNull LodgingSearchParams searchParams, @NotNull UniversalFilterParams filterParams) {
        Intrinsics.checkNotNullParameter(lodgingDetailParams, "<this>");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        return new TravelSearchCriteriaInput(null, null, null, UniversalParamsMapperKt.getPropertySearchCriteriaInput(searchParams, filterParams), 7, null);
    }

    public static /* synthetic */ TravelSearchCriteriaInput toTravelSearchCriteriaInput$default(LodgingDetailParams lodgingDetailParams, LodgingSearchParams lodgingSearchParams, UniversalFilterParams universalFilterParams, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            universalFilterParams = new UniversalFilterParams(null, null, null, null, 15, null);
        }
        return toTravelSearchCriteriaInput(lodgingDetailParams, lodgingSearchParams, universalFilterParams);
    }
}

package com.expedia.productsearchresults.data;

import com.expedia.bookings.utils.Constants;
import com.expedia.data.CountValue;
import com.expedia.data.UniversalFilterParamsKt;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.data.mappers.UniversalParamsMapperKt;
import com.expedia.data.mappers.productsearch.CarSearchParamsMapperKt;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertyShopOptionsInput;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import td2.LodgingPropertiesInputState;
import vz2.AbstractC78634e;

/* compiled from: UniversalPropertiesInputState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\u00020\u0007*\u00020\n2\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/data/UniversalSearchParams;", "searchParams", "", "Lcom/expedia/data/CountValue;", "paginationParams", "Lvz2/e;", "batching", "Ltd2/b;", "getLodgingPropertiesInputState", "(Lcom/expedia/data/UniversalSearchParams;Ljava/util/List;Lvz2/e;)Ltd2/b;", "Lcom/expedia/data/lodging/LodgingSearchParams;", "toLodgingPropertiesInputState", "(Lcom/expedia/data/lodging/LodgingSearchParams;Ljava/util/List;Lvz2/e;)Ltd2/b;", "Lmd0/fm2;", "toPaginationInput", "(Ljava/util/List;)Lmd0/fm2;", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class UniversalPropertiesInputStateKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final LodgingPropertiesInputState getLodgingPropertiesInputState(@NotNull UniversalSearchParams searchParams, List<CountValue> list, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(batching, "batching");
        if (searchParams instanceof LodgingSearchParams) {
            return toLodgingPropertiesInputState((LodgingSearchParams) searchParams, list, batching);
        }
        if (!(searchParams instanceof CarUniversalSearchParams)) {
            return new LodgingPropertiesInputState(null, null, null, null, null, null, null, 127, null);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        CarUniversalSearchParams carUniversalSearchParams = (CarUniversalSearchParams) searchParams;
        return new LodgingPropertiesInputState(null, null, new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(companion.m146519c(CarSearchParamsMapperKt.toPrimaryCarCriteriaInput(carUniversalSearchParams)), null, null, null, null, 30, null), companion.m146519c(UniversalFilterParamsKt.toShoppingSearchCriteriaInput$default(CarSearchParamsMapperKt.getAdditionalCarFilterParams(carUniversalSearchParams), list, null, 2, null))), new PropertyShopOptionsInput(null, null, companion.m146519c(carUniversalSearchParams.getShopWithPoints() ? lr2.f195198h : lr2.f195197g), null, 11, null), null, 0 == true ? 1 : 0, batching, 51, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LodgingPropertiesInputState getLodgingPropertiesInputState$default(UniversalSearchParams universalSearchParams, List list, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        if ((i14 & 4) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        return getLodgingPropertiesInputState(universalSearchParams, list, abstractC78634e);
    }

    private static final LodgingPropertiesInputState toLodgingPropertiesInputState(LodgingSearchParams lodgingSearchParams, List<CountValue> list, AbstractC78634e abstractC78634e) {
        return new LodgingPropertiesInputState(UniversalParamsMapperKt.getPropertySearchCriteriaInputNotOptional(lodgingSearchParams, lodgingSearchParams.getFilterParams()), null, null, new PropertyShopOptionsInput(null, null, AbstractC46506w0.INSTANCE.m146519c(lodgingSearchParams.getShopWithPoints() ? lr2.f195198h : lr2.f195197g), null, 11, null), null, list != null ? toPaginationInput(list) : null, abstractC78634e);
    }

    public static /* synthetic */ LodgingPropertiesInputState toLodgingPropertiesInputState$default(LodgingSearchParams lodgingSearchParams, List list, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = null;
        }
        if ((i14 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        return toLodgingPropertiesInputState(lodgingSearchParams, list, abstractC78634e);
    }

    private static final PaginationInput toPaginationInput(List<CountValue> list) {
        CountValue countValuePrevious;
        CountValue countValuePrevious2;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ListIterator<CountValue> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                countValuePrevious = null;
                break;
            }
            countValuePrevious = listIterator.previous();
            if (Intrinsics.m123810e(countValuePrevious.getId(), Constants.HOTEL_RESULTS_SIZE_PARAM)) {
                break;
            }
        }
        CountValue countValue = countValuePrevious;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(countValue != null ? Integer.valueOf(countValue.getValue()) : null);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        ListIterator<CountValue> listIterator2 = list.listIterator(list.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                countValuePrevious2 = null;
                break;
            }
            countValuePrevious2 = listIterator2.previous();
            if (Intrinsics.m123810e(countValuePrevious2.getId(), Constants.HOTEL_RESULTS_STARTING_INDEX_PARAM)) {
                break;
            }
        }
        CountValue countValue2 = countValuePrevious2;
        return new PaginationInput(abstractC46506w0M146519c, companion2.m146519c(countValue2 != null ? Integer.valueOf(countValue2.getValue()) : null));
    }
}

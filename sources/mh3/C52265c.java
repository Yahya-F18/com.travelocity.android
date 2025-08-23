package mh3;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSearchFormParser.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "CARS_DEEPLINK", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mh3.c */
/* loaded from: classes7.dex */
public final class C52265c {

    /* renamed from: a */
    @NotNull
    public static final List<String> f209233a = C41063f.m123530q(CarSearchUrlQueryParams.CAR_SEARCH_PATH, CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "car-hire", "car-rental", CarConstants.CARS_PDP_URL_PATH);

    @NotNull
    /* renamed from: a */
    public static final List<String> m164377a() {
        return f209233a;
    }
}

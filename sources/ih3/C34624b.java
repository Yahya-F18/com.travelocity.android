package ih3;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hh3.C32108a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lih3/b;", "", "Lih3/a;", "<init>", "()V", "Lokhttp3/HttpUrl;", "deeplink", "b", "(Lokhttp3/HttpUrl;)Lih3/a;", "param", "", "hostUrl", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lih3/a;Ljava/lang/String;)Lokhttp3/HttpUrl;", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih3.b */
/* loaded from: classes6.dex */
public final class C34624b {
    /* renamed from: a */
    public HttpUrl m103204a(CarsDeepLinkParam param, @NotNull String hostUrl) {
        Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
        if (param == null) {
            return null;
        }
        HttpUrl.Builder builderAddPathSegments = new HttpUrl.Builder().scheme(CarSearchUrlQueryParams.SCHEME_HTTPS).host(hostUrl).addPathSegments(C34625c.f131720a.m103206a());
        C32108a.m95067a(builderAddPathSegments, "locn", param.getPickUpLocation());
        C32108a.m95067a(builderAddPathSegments, "dpln", param.getPickUpRegionId());
        C32108a.m95067a(builderAddPathSegments, CarSearchUrlQueryParams.PARAM_PICK_UP_LATITUDE, param.getPickUpLatitude());
        C32108a.m95067a(builderAddPathSegments, CarSearchUrlQueryParams.PARAM_PICK_UP_LONGITUDE, param.getPickUpLongitude());
        C32108a.m95067a(builderAddPathSegments, "loc2", param.getDropOffLocation());
        C32108a.m95067a(builderAddPathSegments, "drid1", param.getDropOffRegionId());
        C32108a.m95067a(builderAddPathSegments, CarSearchUrlQueryParams.PARAM_DROP_OFF_LATITUDE, param.getDropOffLatitude());
        C32108a.m95067a(builderAddPathSegments, CarSearchUrlQueryParams.PARAM_DROP_OFF_LONGITUDE, param.getDropOffLongitude());
        C32108a.m95067a(builderAddPathSegments, "date1", param.getPickUpDatePrimary());
        C32108a.m95067a(builderAddPathSegments, "date2", param.getDropOffDatePrimary());
        C32108a.m95067a(builderAddPathSegments, CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, param.getPickUpDateSecondary());
        C32108a.m95067a(builderAddPathSegments, CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, param.getDropOffDateSecondary());
        C32108a.m95067a(builderAddPathSegments, "time1", param.getPickUpTime());
        C32108a.m95067a(builderAddPathSegments, "time2", param.getDropOffTime());
        C32108a.m95067a(builderAddPathSegments, "age", param.getDriverAge());
        return builderAddPathSegments.build();
    }

    /* renamed from: b */
    public CarsDeepLinkParam m103205b(@NotNull HttpUrl deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (deeplink.querySize() == 0) {
            return null;
        }
        return new CarsDeepLinkParam(deeplink.queryParameter("locn"), deeplink.queryParameter("dpln"), deeplink.queryParameter(CarSearchUrlQueryParams.PARAM_PICK_UP_LATITUDE), deeplink.queryParameter(CarSearchUrlQueryParams.PARAM_PICK_UP_LONGITUDE), deeplink.queryParameter("loc2"), deeplink.queryParameter("drid1"), deeplink.queryParameter(CarSearchUrlQueryParams.PARAM_DROP_OFF_LATITUDE), deeplink.queryParameter(CarSearchUrlQueryParams.PARAM_DROP_OFF_LONGITUDE), deeplink.queryParameter("date1"), deeplink.queryParameter("date2"), deeplink.queryParameter(CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2), deeplink.queryParameter(CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2), deeplink.queryParameter("time1"), deeplink.queryParameter("time2"), deeplink.queryParameter("age"));
    }
}

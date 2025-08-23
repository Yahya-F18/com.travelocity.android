package com.expedia.cars.data.details;

import android.net.Uri;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41404j;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailQuery.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"getDataFromUrl", "Lcom/expedia/cars/data/details/DetailQuery;", "", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DetailQueryKt {
    @NotNull
    public static final DetailQuery getDataFromUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("piid");
        String queryParameter2 = uri.getQueryParameter("totalPriceShown");
        Float fM130397n = queryParameter2 != null ? C41404j.m130397n(queryParameter2) : null;
        String queryParameter3 = uri.getQueryParameter("dailyPriceShown");
        Float fValueOf = queryParameter3 != null ? Float.valueOf(Float.parseFloat(queryParameter3)) : null;
        String queryParameter4 = uri.getQueryParameter("referenceTotalShown");
        Float fValueOf2 = queryParameter4 != null ? Float.valueOf(Float.parseFloat(queryParameter4)) : null;
        String queryParameter5 = uri.getQueryParameter("searchKey");
        String queryParameter6 = uri.getQueryParameter("avgCatPR");
        return new DetailQuery(queryParameter, uri.getQueryParameter("offerQualifiers"), fM130397n, fValueOf, fValueOf2, queryParameter5, queryParameter6 != null ? Float.valueOf(Float.parseFloat(queryParameter6)) : null, uri.getQueryParameter("selSpEq"), uri.getQueryParameter("date1"), uri.getQueryParameter("date2"), uri.getQueryParameter("dpln"), uri.getQueryParameter("drid1"), uri.getQueryParameter("locn"), uri.getQueryParameter("loc2"), uri.getQueryParameter("time1"), uri.getQueryParameter("time2"), uri.getQueryParameter("pwaDialog"), uri.getQueryParameter("searchUrl"), uri.getBooleanQueryParameter("needAncillaryBundles", false), uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_PICK_UP_LATITUDE), uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_PICK_UP_LONGITUDE), uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_DROP_OFF_LATITUDE), uri.getQueryParameter(CarSearchUrlQueryParams.PARAM_DROP_OFF_LONGITUDE), uri.getBooleanQueryParameter("isOffAirport", false));
    }
}

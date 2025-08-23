package com.expedia.bookings.utils.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.C3733c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.search.params.FlightSearchParams;
import com.expedia.flights.search.params.FlightTripInfoData;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.legacy.utils.FlightsDataUtil;
import com.expedia.shopping.flights.activity.FlightActivity;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightNavUtils.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J4\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJl\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "Lcom/expedia/bookings/utils/navigation/NavUtils;", "tnlTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "goToFlights", "", "context", "Landroid/content/Context;", "animOptions", "Landroid/os/Bundle;", "tripId", "", "tripsInfoData", "Lcom/expedia/flights/search/params/FlightTripInfoData;", "expediaFlags", "", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/flights/search/params/FlightSearchParams;", "searchMetaParams", "Lcom/expedia/flights/search/params/FlightsMetaParams;", FlightsConstants.SHOW_CLOSE_BUTTON, "", FlightsConstants.SKIP_SEARCHFORM_BACK, "metaParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "flightSearchParams", "rateDetailsMetaParams", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightNavUtils extends NavUtils {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    public FlightNavUtils(@NotNull TnLEvaluator tnlTestEvaluator) {
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        this.tnlTestEvaluator = tnlTestEvaluator;
    }

    public static /* synthetic */ void goToFlights$default(FlightNavUtils flightNavUtils, Context context, FlightSearchParams flightSearchParams, FlightsMetaParams flightsMetaParams, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        if ((i14 & 16) != 0) {
            z15 = false;
        }
        flightNavUtils.goToFlights(context, flightSearchParams, flightsMetaParams, z14, z15);
    }

    public final void goToFlights(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        goToFlights(context, (Bundle) null);
    }

    public static /* synthetic */ void goToFlights$default(FlightNavUtils flightNavUtils, Context context, Bundle bundle, int i14, FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams flightsRateDetailsMetaParams, FlightsMetaParams flightsMetaParams, String str, boolean z14, boolean z15, FlightTripInfoData flightTripInfoData, int i15, Object obj) {
        if ((i15 & 64) != 0) {
            str = null;
        }
        if ((i15 & 128) != 0) {
            z14 = false;
        }
        if ((i15 & 256) != 0) {
            z15 = false;
        }
        if ((i15 & 512) != 0) {
            flightTripInfoData = null;
        }
        flightNavUtils.goToFlights(context, bundle, i14, flightSearchParams, flightsRateDetailsMetaParams, flightsMetaParams, str, z14, z15, flightTripInfoData);
    }

    public final void goToFlights(@NotNull Context context, Bundle animOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        goToFlights$default(this, context, animOptions, 0, null, null, null, null, false, false, null, 960, null);
    }

    public final void goToFlights(@NotNull Context context, @NotNull String tripId, @NotNull FlightTripInfoData tripsInfoData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripsInfoData, "tripsInfoData");
        goToFlights$default(this, context, null, 0, null, null, null, tripId, false, false, tripsInfoData, 384, null);
    }

    public final void goToFlights(@NotNull Context context, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        goToFlights$default(this, context, animOptions, expediaFlags, null, null, null, null, false, false, null, 960, null);
    }

    public final void goToFlights(@NotNull Context context, @NotNull FlightSearchParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        goToFlights$default(this, context, null, 0, params, null, null, null, false, false, null, 960, null);
    }

    public final void goToFlights(@NotNull Context context, @NotNull FlightSearchParams params, FlightsMetaParams searchMetaParams, boolean showCloseButton, boolean skipSearchFormBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        goToFlights$default(this, context, showCloseButton ? C3733c.m16230a(context, C10001R.anim.slide_up_partially, C10001R.anim.slide_down_partially).mo16232c() : null, 0, params, null, searchMetaParams, null, showCloseButton, skipSearchFormBack, null, 576, null);
    }

    public final void goToFlights(@NotNull Context context, @NotNull FlightSearchParams params, @NotNull FlightsRateDetailsMetaParams metaParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        goToFlights$default(this, context, null, 0, params, metaParams, null, null, false, false, null, 960, null);
    }

    private final void goToFlights(Context context, Bundle animOptions, int expediaFlags, FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams rateDetailsMetaParams, FlightsMetaParams searchMetaParams, String tripId, boolean showCloseButton, boolean skipSearchFormBack, FlightTripInfoData tripsInfoData) {
        IPointOfSale pointOfSale = PointOfSale.getPointOfSale(context);
        LineOfBusiness lineOfBusiness = LineOfBusiness.FLIGHTS;
        if (!pointOfSale.supports(lineOfBusiness)) {
            NavUtils.goToLaunchScreen(context, false, lineOfBusiness);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) FlightActivity.class);
        C19427e c19427eGenerateGson = FlightsDataUtil.INSTANCE.generateGson();
        if (flightSearchParams != null) {
            intent.putExtra(Codes.SEARCH_PARAMS, c19427eGenerateGson.m53917x(flightSearchParams));
        }
        if (rateDetailsMetaParams != null) {
            intent.putExtra(Codes.RATE_DETAIL_META_PARAMS, c19427eGenerateGson.m53917x(rateDetailsMetaParams));
        }
        if (searchMetaParams != null) {
            intent.putExtra(Codes.SEARCH_META_PARAMS, c19427eGenerateGson.m53917x(searchMetaParams));
        }
        if (tripId != null) {
            intent.putExtra("TRIP_ID", tripId);
            intent.putExtra(Codes.FLIGHTS_TRIP_INFO_INPUT, c19427eGenerateGson.m53917x(tripsInfoData));
        }
        intent.putExtra(FlightsConstants.IS_ST_CHANGE_SEARCH_CLICK, false);
        intent.putExtra(FlightsConstants.SHOW_CLOSE_BUTTON, showCloseButton);
        intent.putExtra(FlightsConstants.SKIP_SEARCHFORM_BACK, skipSearchFormBack);
        BaseNavUtils.startActivity(context, intent, animOptions);
    }
}

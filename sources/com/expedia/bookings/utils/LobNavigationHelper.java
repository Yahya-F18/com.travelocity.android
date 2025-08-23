package com.expedia.bookings.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.navigation.CruiseLauncher;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.util.AnimUtils;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.data.LobInfo;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.utils.navigation.CarNavUtils;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.bookings.utils.navigation.SDUISearchFormRouter;
import com.expedia.p125lx.common.LXNavigator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: LobNavigationHelper.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0016J0\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0002J$\u0010\"\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020$H\u0016J$\u0010%\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020$H\u0016J&\u0010&\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J.\u0010(\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020$H\u0016J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/utils/LobNavigationHelper;", "", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "hotelLauncher", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "cruiseLauncher", "Lcom/expedia/bookings/androidcommon/navigation/CruiseLauncher;", "sduiSearchFormRouter", "Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouter;", "lxNavigator", "Lcom/expedia/lx/common/LXNavigator;", "flightNavUtils", "Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "carNavUtils", "Lcom/expedia/bookings/utils/navigation/CarNavUtils;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/androidcommon/navigation/CruiseLauncher;Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouter;Lcom/expedia/lx/common/LXNavigator;Lcom/expedia/bookings/utils/navigation/FlightNavUtils;Lcom/expedia/bookings/utils/navigation/CarNavUtils;)V", "goToLineOfBusiness", "", "lobInfo", "Lcom/expedia/bookings/data/LobInfo;", "clickedView", "Landroid/view/View;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "context", "Landroid/content/Context;", "animOptions", "Landroid/os/Bundle;", "url", "", "goToHotels", "finishCallingActivity", "", "goToFlights", "goToCars", "goToActivities", "goToPackages", "data", "showFlightNotSupportedDialog", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class LobNavigationHelper {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final CarNavUtils carNavUtils;

    @NotNull
    private final CruiseLauncher cruiseLauncher;

    @NotNull
    private final FlightNavUtils flightNavUtils;

    @NotNull
    private final HotelLauncher hotelLauncher;

    @NotNull
    private final LXNavigator lxNavigator;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final SDUISearchFormRouter sduiSearchFormRouter;

    /* compiled from: LobNavigationHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.FLIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LineOfBusiness.f48938LX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LineOfBusiness.PACKAGES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LineOfBusiness.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LobNavigationHelper(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull HotelLauncher hotelLauncher, @NotNull BrandNameSource brandNameSource, @NotNull CruiseLauncher cruiseLauncher, @NotNull SDUISearchFormRouter sduiSearchFormRouter, @NotNull LXNavigator lxNavigator, @NotNull FlightNavUtils flightNavUtils, @NotNull CarNavUtils carNavUtils) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(hotelLauncher, "hotelLauncher");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(cruiseLauncher, "cruiseLauncher");
        Intrinsics.checkNotNullParameter(sduiSearchFormRouter, "sduiSearchFormRouter");
        Intrinsics.checkNotNullParameter(lxNavigator, "lxNavigator");
        Intrinsics.checkNotNullParameter(flightNavUtils, "flightNavUtils");
        Intrinsics.checkNotNullParameter(carNavUtils, "carNavUtils");
        this.pointOfSaleSource = pointOfSaleSource;
        this.hotelLauncher = hotelLauncher;
        this.brandNameSource = brandNameSource;
        this.cruiseLauncher = cruiseLauncher;
        this.sduiSearchFormRouter = sduiSearchFormRouter;
        this.lxNavigator = lxNavigator;
        this.flightNavUtils = flightNavUtils;
        this.carNavUtils = carNavUtils;
    }

    public static /* synthetic */ void goToCars$default(LobNavigationHelper lobNavigationHelper, Context context, boolean z14, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToCars");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        lobNavigationHelper.goToCars(context, z14, str);
    }

    public static /* synthetic */ void goToFlights$default(LobNavigationHelper lobNavigationHelper, Context context, Bundle bundle, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToFlights");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        lobNavigationHelper.goToFlights(context, bundle, z14);
    }

    private final void goToHotels(LineOfBusiness lob, Context context, Bundle animOptions, String url) {
        if (url != null) {
            this.hotelLauncher.openWebView(context, url, this.brandNameSource.getBrandName());
        } else {
            this.sduiSearchFormRouter.goToSDUISearchForm(context, lob, animOptions);
        }
    }

    public static /* synthetic */ void goToHotels$default(LobNavigationHelper lobNavigationHelper, LineOfBusiness lineOfBusiness, Context context, Bundle bundle, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToHotels");
        }
        if ((i14 & 4) != 0) {
            bundle = null;
        }
        if ((i14 & 8) != 0) {
            str = null;
        }
        lobNavigationHelper.goToHotels(lineOfBusiness, context, bundle, str);
    }

    public static /* synthetic */ void goToLineOfBusiness$default(LobNavigationHelper lobNavigationHelper, LineOfBusiness lineOfBusiness, Context context, Bundle bundle, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToLineOfBusiness");
        }
        if ((i14 & 4) != 0) {
            bundle = null;
        }
        if ((i14 & 8) != 0) {
            str = null;
        }
        lobNavigationHelper.goToLineOfBusiness(lineOfBusiness, context, bundle, str);
    }

    public static /* synthetic */ void goToPackages$default(LobNavigationHelper lobNavigationHelper, Context context, Bundle bundle, Bundle bundle2, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToPackages");
        }
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        lobNavigationHelper.goToPackages(context, bundle, bundle2, z14);
    }

    public void goToActivities(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LXNavigator.DefaultImpls.goToActivities$default(this.lxNavigator, context, null, false, false, 0, 24, null);
    }

    public void goToCars(@NotNull Context context, boolean finishCallingActivity, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (finishCallingActivity) {
            this.carNavUtils.goToCars(context, 16, url, false);
        } else {
            this.carNavUtils.goToCars(context, 0, url, false);
        }
    }

    public void goToFlights(@NotNull Context context, Bundle animOptions, boolean finishCallingActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (finishCallingActivity) {
            this.flightNavUtils.goToFlights(context, animOptions, 16);
        } else {
            this.flightNavUtils.goToFlights(context, animOptions);
        }
    }

    public void goToLineOfBusiness(@NotNull LobInfo lobInfo, @NotNull View clickedView) {
        Intrinsics.checkNotNullParameter(lobInfo, "lobInfo");
        Intrinsics.checkNotNullParameter(clickedView, "clickedView");
        Context context = clickedView.getContext();
        Bundle bundleCreateActivityScaleBundle = AnimUtils.createActivityScaleBundle(clickedView);
        LineOfBusiness lineOfBusiness = lobInfo.getLineOfBusiness();
        Intrinsics.m123812g(context);
        goToLineOfBusiness$default(this, lineOfBusiness, context, bundleCreateActivityScaleBundle, null, 8, null);
    }

    public void goToPackages(@NotNull Context context, Bundle data, Bundle animOptions, boolean finishCallingActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (finishCallingActivity) {
            PackageNavUtils.INSTANCE.goToPackages(context, data, animOptions, 16);
        } else {
            PackageNavUtils.goToPackages$default(PackageNavUtils.INSTANCE, context, data, animOptions, 0, 8, null);
        }
    }

    public void showFlightNotSupportedDialog(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Button button = new AlertDialog.Builder(context).setMessage(context.getResources().getString(C9869R.string.invalid_flights_pos)).setPositiveButton(context.getString(C10001R.string.button_text_ok), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.utils.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).show().getButton(-1);
        if (button != null) {
            button.setTextColor(C0149a.getColor(context, C9869R.color.launch_alert_dialog_button_color));
        }
    }

    public static /* synthetic */ void goToHotels$default(LobNavigationHelper lobNavigationHelper, Context context, Bundle bundle, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToHotels");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        lobNavigationHelper.goToHotels(context, bundle, z14);
    }

    public void goToLineOfBusiness(@NotNull LineOfBusiness lob, @NotNull Context context, Bundle animOptions, String url) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[lob.ordinal()]) {
            case 1:
                goToHotels(lob, context, animOptions, url);
                return;
            case 2:
                if (this.pointOfSaleSource.getPointOfSale().supports(LineOfBusiness.FLIGHTS)) {
                    goToFlights$default(this, context, null, false, 4, null);
                    return;
                } else {
                    showFlightNotSupportedDialog(context);
                    return;
                }
            case 3:
                goToActivities(context);
                return;
            case 4:
                goToCars$default(this, context, false, url, 2, null);
                return;
            case 5:
                goToPackages$default(this, context, null, null, false, 8, null);
                return;
            case 6:
                this.cruiseLauncher.openCruiseInWebView(context, animOptions, url);
                return;
            default:
                throw new IllegalArgumentException("LOB " + lob + " not allowed");
        }
    }

    public void goToHotels(@NotNull Context context, Bundle animOptions, boolean finishCallingActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.hotelLauncher.goToHotels(context, animOptions, finishCallingActivity ? 16 : 0, false);
    }
}

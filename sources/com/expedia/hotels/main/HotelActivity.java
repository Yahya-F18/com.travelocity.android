package com.expedia.hotels.main;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.view.View;
import androidx.view.AbstractC1524s;
import androidx.view.C4151y;
import androidx.view.InterfaceC4106k0;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.checkout.WebCheckoutView;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.snackbar.SnackbarShower;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.trips.TripPlanningFeatureHandler;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelTrackingInfo;
import com.expedia.bookings.data.hotels.ReservationDates;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.DeeplinkSourceInfo;
import com.expedia.bookings.deeplink.DeeplinkSourceInfoKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.dagger.HotelViewInjector;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.deeplink.HotelLandingPage;
import com.expedia.hotels.infosite.HotelDetailPresenter;
import com.expedia.hotels.searchresults.HotelPresenter;
import com.expedia.hotels.searchresults.HotelResultsPresenter;
import com.expedia.hotels.utils.HotelsV2DataUtil;
import com.expedia.search.utils.SearchFormHelper;
import com.google.android.material.snackbar.Snackbar;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import ke.Image;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import nk0.C55360g;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;

/* compiled from: HotelActivity.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ#\u0010\u0017\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\bH\u0014¢\u0006\u0004\b-\u0010\u000bJ/\u00104\u001a\u00020\u00062\u0006\u0010/\u001a\u00020&2\u000e\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u0013002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J)\u00108\u001a\u00020\u00062\u0006\u0010/\u001a\u00020&2\u0006\u00106\u001a\u00020&2\b\u00107\u001a\u0004\u0018\u00010\u001dH\u0015¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=R*\u0010@\u001a\u00020>2\u0006\u0010?\u001a\u00020>8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010G\u001a\u00020F2\u0006\u0010?\u001a\u00020F8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010N\u001a\u00020M2\u0006\u0010?\u001a\u00020M8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010U\u001a\u00020T2\u0006\u0010?\u001a\u00020T8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010\\\u001a\u00020[2\u0006\u0010?\u001a\u00020[8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR*\u0010c\u001a\u00020b2\u0006\u0010?\u001a\u00020b8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010j\u001a\u00020i2\u0006\u0010?\u001a\u00020i8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR*\u0010q\u001a\u00020p2\u0006\u0010?\u001a\u00020p8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR*\u0010x\u001a\u00020w2\u0006\u0010?\u001a\u00020w8\u0006@GX\u0086.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010~\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\b~\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010\u001aR(\u0010\u0087\u0001\u001a\u00030\u0081\u00018FX\u0087\u0084\u0002¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u0012\u0005\b\u0086\u0001\u0010\u0005\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u007fR\u0019\u0010\u0089\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008c\u0001"}, m122960d2 = {"Lcom/expedia/hotels/main/HotelActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Landroid/content/ComponentCallbacks2;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarShower;", "<init>", "()V", "", "setupOnBackPressedDispatcher", "Landroid/os/Bundle;", "savedInstanceState", "restoreHotelState", "(Landroid/os/Bundle;)V", "outBundle", "saveHotelState", "restoreHotelSearchState", "restoreHotelDetailsState", "bundle", "saveHotelDetailsState", "saveHotelSearchState", "", "url", "", "navigateToBack", "handleCKODeeplink", "(Ljava/lang/String;Z)V", "isOnHotelDetailPresenter", "()Z", "onCreate", "setupActivityFinishCallback", "Landroid/content/Intent;", CancelUrlParams.intent, "handleDeepLink$hotels_release", "(Landroid/content/Intent;)V", "handleDeepLink", "onPause", "onNewIntent", "onDestroy", "onLowMemory", "", BranchConstants.BRANCH_EVENT_LEVEL, "onTrimMemory", "(I)V", "outState", "Landroid/os/PersistableBundle;", "outPersistentState", "onSaveInstanceState", "(Landroid/os/Bundle;Landroid/os/PersistableBundle;)V", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "snackbar", "showSnackbar", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;)V", "Lcom/expedia/hotels/main/HotelActivityViewModel;", "value", "viewModel", "Lcom/expedia/hotels/main/HotelActivityViewModel;", "getViewModel", "()Lcom/expedia/hotels/main/HotelActivityViewModel;", "setViewModel", "(Lcom/expedia/hotels/main/HotelActivityViewModel;)V", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "hotelViewInjector", "Lcom/expedia/hotels/dagger/HotelViewInjector;", "getHotelViewInjector", "()Lcom/expedia/hotels/dagger/HotelViewInjector;", "setHotelViewInjector", "(Lcom/expedia/hotels/dagger/HotelViewInjector;)V", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "setTripsNavUtils", "(Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "snackbarProvider", "Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "getSnackbarProvider", "()Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;", "setSnackbarProvider", "(Lcom/expedia/bookings/androidcommon/utils/SnackbarProvider;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandler;", "tripPlanningDrawerHandler", "Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandler;", "getTripPlanningDrawerHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandler;", "setTripPlanningDrawerHandler", "(Lcom/expedia/bookings/androidcommon/trips/TripPlanningFeatureHandler;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnlEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lnk0/g;", "prefetchCheckoutTemplateUseCase", "Lnk0/g;", "getPrefetchCheckoutTemplateUseCase", "()Lnk0/g;", "setPrefetchCheckoutTemplateUseCase", "(Lnk0/g;)V", "infositeDeeplinkDontBackToSearch", "Z", "getInfositeDeeplinkDontBackToSearch", "Lcom/expedia/hotels/searchresults/HotelPresenter;", "hotelPresenter$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getHotelPresenter", "()Lcom/expedia/hotels/searchresults/HotelPresenter;", "getHotelPresenter$annotations", "hotelPresenter", "keepHotelModuleOnDestroy", "hotelSearchParamsJSON", "Ljava/lang/String;", "Screen", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelActivity extends AbstractAppCompatActivity implements ComponentCallbacks2, SnackbarShower {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelActivity.class, "hotelPresenter", "getHotelPresenter()Lcom/expedia/hotels/searchresults/HotelPresenter;", 0))};
    public static final int $stable = 8;
    public ABTestEvaluator abTestEvaluator;

    /* renamed from: hotelPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelPresenter = KotterKnifeKt.bindView(this, C15181R.id.hotel_presenter);

    @NotNull
    private String hotelSearchParamsJSON = "";
    public HotelViewInjector hotelViewInjector;
    private boolean infositeDeeplinkDontBackToSearch;
    private boolean keepHotelModuleOnDestroy;
    public C55360g prefetchCheckoutTemplateUseCase;
    public SearchFormHelper searchFormHelper;
    public SnackbarProvider snackbarProvider;
    public TnLEvaluator tnlEvaluator;
    public TripPlanningFeatureHandler tripPlanningDrawerHandler;
    public TripsNavUtils tripsNavUtils;
    public HotelActivityViewModel viewModel;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: HotelActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/main/HotelActivity$Screen;", "", "<init>", "(Ljava/lang/String;I)V", "SEARCH", "DETAILS", "RESULTS", "CKO", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Screen {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Screen[] $VALUES;
        public static final Screen SEARCH = new Screen("SEARCH", 0);
        public static final Screen DETAILS = new Screen("DETAILS", 1);
        public static final Screen RESULTS = new Screen("RESULTS", 2);
        public static final Screen CKO = new Screen("CKO", 3);

        private static final /* synthetic */ Screen[] $values() {
            return new Screen[]{SEARCH, DETAILS, RESULTS, CKO};
        }

        static {
            Screen[] screenArr$values = $values();
            $VALUES = screenArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(screenArr$values);
        }

        private Screen(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Screen> getEntries() {
            return $ENTRIES;
        }

        public static Screen valueOf(String str) {
            return (Screen) Enum.valueOf(Screen.class, str);
        }

        public static Screen[] values() {
            return (Screen[]) $VALUES.clone();
        }
    }

    private final void handleCKODeeplink(String url, boolean navigateToBack) {
        getHotelPresenter().handleCKODeepLink(url, navigateToBack);
    }

    public static /* synthetic */ void handleCKODeeplink$default(HotelActivity hotelActivity, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        hotelActivity.handleCKODeeplink(str, z14);
    }

    private final boolean isOnHotelDetailPresenter() {
        return Intrinsics.m123810e(getHotelPresenter().getCurrentState(), HotelDetailPresenter.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C46032e2 onCreate$lambda$0(View view, C46032e2 windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), windowInsets.m145178f(C46032e2.l.m145237d()).f38455d);
        return C46032e2.f184976b;
    }

    private final void restoreHotelDetailsState(Bundle savedInstanceState) {
        Bundle bundle = savedInstanceState.getBundle(Constants.HOTEL_DETAILS);
        if (bundle != null) {
            ArrayList<ImageParcelable> parcelableArrayList = bundle.getParcelableArrayList(Constants.HOTEL_IMAGE_LIST);
            Hotel hotel = new Hotel();
            hotel.setHotelId(bundle.getString("hotelId", ""));
            hotel.setNeighborhoodName(bundle.getString(Constants.NEIGHBORHOOD_NAME));
            hotel.setLocalizedName(bundle.getString(Constants.LOCALIZED_NAME, ""));
            Serializable serializable = bundle.getSerializable(Constants.RESERVATION_DATES);
            hotel.setReservationDates(serializable instanceof ReservationDates ? (ReservationDates) serializable : null);
            Serializable serializable2 = bundle.getSerializable(Constants.TRACKING_INFO);
            hotel.setTrackingInfo(serializable2 instanceof HotelTrackingInfo ? (HotelTrackingInfo) serializable2 : null);
            hotel.setHotelImageList(ImageParcelable.INSTANCE.mapFromListImageParcelable(parcelableArrayList));
            getHotelPresenter().showDetails(hotel);
        }
    }

    private final void restoreHotelSearchState(Bundle savedInstanceState) {
        String string;
        HotelSearchParams hotelV2SearchParamsFromJSON;
        Bundle bundle = savedInstanceState.getBundle(Constants.HOTEL_PARAMETERS);
        if (bundle == null || (string = bundle.getString(Constants.HOTEL_PARAMETERS_CONTENT)) == null || (hotelV2SearchParamsFromJSON = HotelsV2DataUtil.INSTANCE.getHotelV2SearchParamsFromJSON(string)) == null) {
            return;
        }
        HotelPresenter.handleGenericSearch$default(getHotelPresenter(), hotelV2SearchParamsFromJSON, 0, null, 6, null);
    }

    private final void restoreHotelState(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            restoreHotelSearchState(savedInstanceState);
            restoreHotelDetailsState(savedInstanceState);
        }
    }

    private final void saveHotelDetailsState(Bundle bundle) {
        Hotel currentSelectedHotel;
        if (!isOnHotelDetailPresenter() || (currentSelectedHotel = getHotelPresenter().getCurrentSelectedHotel()) == null) {
            return;
        }
        Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a("hotelId", currentSelectedHotel.getHotelId()), TuplesKt.m122991a(Constants.NEIGHBORHOOD_NAME, currentSelectedHotel.getNeighborhoodName()), TuplesKt.m122991a(Constants.LOCALIZED_NAME, currentSelectedHotel.getLocalizedName()));
        ReservationDates reservationDates = currentSelectedHotel.getReservationDates();
        if (reservationDates != null) {
            bundleM99648b.putSerializable(Constants.RESERVATION_DATES, reservationDates);
        }
        HotelTrackingInfo trackingInfo = currentSelectedHotel.getTrackingInfo();
        if (trackingInfo != null) {
            bundleM99648b.putSerializable(Constants.TRACKING_INFO, trackingInfo);
        }
        List<Image> hotelImageList = currentSelectedHotel.getHotelImageList();
        if (hotelImageList != null) {
            bundleM99648b.putParcelableArrayList(Constants.HOTEL_IMAGE_LIST, new ArrayList<>(ImageParcelable.INSTANCE.mapFromListImage(hotelImageList)));
        }
        bundle.putBundle(Constants.HOTEL_DETAILS, bundleM99648b);
    }

    private final void saveHotelSearchState(Bundle bundle) {
        HotelSearchParams hotelSearchParams = getHotelPresenter().getHotelSearchParams();
        if (hotelSearchParams != null) {
            bundle.putBundle(Constants.HOTEL_PARAMETERS, C33545c.m99648b(TuplesKt.m122991a(Constants.HOTEL_PARAMETERS_CONTENT, HotelsV2DataUtil.INSTANCE.searchParamsToJson(hotelSearchParams))));
        }
    }

    private final void saveHotelState(Bundle outBundle) {
        saveHotelDetailsState(outBundle);
        saveHotelSearchState(outBundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupActivityFinishCallback$lambda$13(HotelActivity hotelActivity) {
        hotelActivity.finish();
        return Unit.f159932a;
    }

    private final void setupOnBackPressedDispatcher() {
        getOnBackPressedDispatcher().m4805i(this, new AbstractC1524s() { // from class: com.expedia.hotels.main.HotelActivity.setupOnBackPressedDispatcher.1
            {
                super(true);
            }

            @Override // androidx.view.AbstractC1524s
            public void handleOnBackPressed() {
                if (HotelActivity.this.getHotelPresenter().isMapVisible() && Intrinsics.m123810e(HotelActivity.this.getHotelPresenter().getCurrentState(), HotelResultsPresenter.class.getName())) {
                    HotelActivity.this.getHotelPresenter().switchViews(false);
                    return;
                }
                if (!Intrinsics.m123810e(HotelActivity.this.getHotelPresenter().getCurrentState(), HotelDetailPresenter.class.getName()) && !Intrinsics.m123810e(HotelActivity.this.getHotelPresenter().getCurrentState(), WebCheckoutView.class.getName())) {
                    HotelActivity.this.finish();
                } else {
                    if (HotelActivity.this.getHotelPresenter().back()) {
                        return;
                    }
                    HotelActivity.this.finish();
                }
            }
        });
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        if (aBTestEvaluator != null) {
            return aBTestEvaluator;
        }
        Intrinsics.m123828w("abTestEvaluator");
        return null;
    }

    @NotNull
    public final HotelPresenter getHotelPresenter() {
        return (HotelPresenter) this.hotelPresenter.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final HotelViewInjector getHotelViewInjector() {
        HotelViewInjector hotelViewInjector = this.hotelViewInjector;
        if (hotelViewInjector != null) {
            return hotelViewInjector;
        }
        Intrinsics.m123828w("hotelViewInjector");
        return null;
    }

    public final boolean getInfositeDeeplinkDontBackToSearch() {
        return this.infositeDeeplinkDontBackToSearch;
    }

    @NotNull
    public final C55360g getPrefetchCheckoutTemplateUseCase() {
        C55360g c55360g = this.prefetchCheckoutTemplateUseCase;
        if (c55360g != null) {
            return c55360g;
        }
        Intrinsics.m123828w("prefetchCheckoutTemplateUseCase");
        return null;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final SnackbarProvider getSnackbarProvider() {
        SnackbarProvider snackbarProvider = this.snackbarProvider;
        if (snackbarProvider != null) {
            return snackbarProvider;
        }
        Intrinsics.m123828w("snackbarProvider");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnlEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnlEvaluator");
        return null;
    }

    @NotNull
    public final TripPlanningFeatureHandler getTripPlanningDrawerHandler() {
        TripPlanningFeatureHandler tripPlanningFeatureHandler = this.tripPlanningDrawerHandler;
        if (tripPlanningFeatureHandler != null) {
            return tripPlanningFeatureHandler;
        }
        Intrinsics.m123828w("tripPlanningDrawerHandler");
        return null;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        TripsNavUtils tripsNavUtils = this.tripsNavUtils;
        if (tripsNavUtils != null) {
            return tripsNavUtils;
        }
        Intrinsics.m123828w("tripsNavUtils");
        return null;
    }

    @NotNull
    public final HotelActivityViewModel getViewModel() {
        HotelActivityViewModel hotelActivityViewModel = this.viewModel;
        if (hotelActivityViewModel != null) {
            return hotelActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    public final void handleDeepLink$hotels_release(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.infositeDeeplinkDontBackToSearch = intent.getBooleanExtra(Codes.INFOSITE_DEEPLINK_DONT_BACK_TO_SEARCH, false);
        this.keepHotelModuleOnDestroy = intent.getBooleanExtra(Codes.KEEP_HOTEL_MODULE_ON_DESTROY, false);
        String stringExtra = intent.getStringExtra(HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS);
        Intrinsics.m123812g(stringExtra);
        this.hotelSearchParamsJSON = stringExtra;
        HotelSearchParams hotelV2SearchParamsFromJSON = HotelsV2DataUtil.INSTANCE.getHotelV2SearchParamsFromJSON(stringExtra);
        boolean booleanExtra = intent.getBooleanExtra(Codes.OPEN_SEARCH_FORM_WIZARD, false);
        String stringExtra2 = intent.getStringExtra(HotelExtras.LANDING_PAGE);
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(getTnlEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
        if (getViewModel().getUserStateManager().isUserAuthenticated() && zIsVariant$default && hotelV2SearchParamsFromJSON != null) {
            hotelV2SearchParamsFromJSON.setShopWithPoints(!TnLEvaluator.DefaultImpls.isVariantOne$default(getTnlEvaluator(), TnLMVTValue.ONE_KEY_LOYALTY_LODGING_DEFAULT_TOGGLE_OFF, false, 2, null));
        }
        if (hotelV2SearchParamsFromJSON != null) {
            hotelV2SearchParamsFromJSON.setShowCloseIconOnToolbar(intent.getBooleanExtra(Constants.SHOW_CLOSE_BUTTON, false));
        }
        getHotelPresenter().setOpenedFromDeeplink(intent.getBooleanExtra(Codes.FROM_DEEPLINK, false));
        getHotelPresenter().setDeeplinkSourceInfo(intent.hasExtra(DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO) ? (DeeplinkSourceInfo) intent.getSerializableExtra(DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO) : null);
        getHotelPresenter().handleDeepLink(hotelV2SearchParamsFromJSON, HotelLandingPage.INSTANCE.fromId(stringExtra2), booleanExtra);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 110) {
            if (requestCode != 200) {
                return;
            }
            getHotelPresenter().handleBackFromPDPContainer(data);
        } else {
            SnackbarViewModel snackbarViewModelMakeSaveTripSnackBar = getHotelPresenter().makeSaveTripSnackBar();
            if (snackbarViewModelMakeSaveTripSnackBar != null) {
                showSnackbar(snackbarViewModelMakeSaveTripSnackBar);
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onCreate(savedInstanceState);
        setContentView(C15181R.layout.activity_hotel);
        C10637Ui.showTransparentStatusBar(this);
        getHotelPresenter().setUp(getHotelViewInjector());
        C46023c1.m144960C0(getHotelPresenter(), new InterfaceC46050j0() { // from class: com.expedia.hotels.main.b
            @Override // p423m3.InterfaceC46050j0
            public final C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
                return HotelActivity.onCreate$lambda$0(view, c46032e2);
            }
        });
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA, LodgingNavigateToCheckoutData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA);
            if (!(parcelableExtra instanceof LodgingNavigateToCheckoutData)) {
                parcelableExtra = null;
            }
            parcelable = (LodgingNavigateToCheckoutData) parcelableExtra;
        }
        if (!getIntent().hasExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA)) {
            parcelable = null;
        }
        LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData = (LodgingNavigateToCheckoutData) parcelable;
        if (getIntent().hasExtra(Codes.TAG_EXTERNAL_SEARCH_PARAMS)) {
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            handleDeepLink$hotels_release(intent2);
        } else if (getIntent().getBooleanExtra(Codes.SHOW_SEARCH_FORM, false)) {
            getHotelPresenter().setDefaultTransition(Screen.SEARCH);
        } else if (getIntent().getBooleanExtra(Constants.ARG_GROUND_TRANSFER, false)) {
            HotelSearchParams groundTransferParameters = getViewModel().getGroundTransferParameters(getIntent().getStringExtra(Constants.ARG_URL));
            getHotelPresenter().setDefaultTransition(Screen.RESULTS);
            getHotelPresenter().handleGenericSearch(groundTransferParameters, 0, LineOfBusiness.GROUND_TRANSFER);
        } else {
            String stringExtra = getIntent().getStringExtra(Codes.CHECKOUT_DEEPLINK);
            if (stringExtra != null && stringExtra.length() != 0) {
                handleCKODeeplink(getIntent().getStringExtra(Codes.CHECKOUT_DEEPLINK), true);
            } else if (lodgingNavigateToCheckoutData != null) {
                HotelPresenter.handleCheckoutContainerData$default(getHotelPresenter(), lodgingNavigateToCheckoutData, false, 2, null);
            } else {
                getHotelPresenter().setDefaultTransition(Screen.SEARCH);
            }
        }
        setupActivityFinishCallback();
        getViewModel().getNavigateToTrips().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.hotels.main.HotelActivity$onCreate$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.getTripsNavUtils().launchTripsInModalScreen(this.this$0, (TripsAction) contentIfNotHandled);
                }
            }
        });
        restoreHotelState(savedInstanceState);
        setupOnBackPressedDispatcher();
        getPrefetchCheckoutTemplateUseCase().m172446a(C4151y.m18797a(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        getHotelPresenter().onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA, LodgingNavigateToCheckoutData.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA);
            if (!(parcelableExtra instanceof LodgingNavigateToCheckoutData)) {
                parcelableExtra = null;
            }
            parcelable = (LodgingNavigateToCheckoutData) parcelableExtra;
        }
        if (!intent.hasExtra(Codes.NAVIGATE_TO_CHECKOUT_DATA)) {
            parcelable = null;
        }
        LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData = (LodgingNavigateToCheckoutData) parcelable;
        if (lodgingNavigateToCheckoutData != null) {
            HotelPresenter.handleCheckoutContainerData$default(getHotelPresenter(), lodgingNavigateToCheckoutData, false, 2, null);
            return;
        }
        if (intent.hasExtra(Codes.TAG_EXTERNAL_SEARCH_PARAMS)) {
            handleDeepLink$hotels_release(intent);
            return;
        }
        String stringExtra = intent.getStringExtra(Codes.CHECKOUT_DEEPLINK);
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        handleCKODeeplink$default(this, intent.getStringExtra(Codes.CHECKOUT_DEEPLINK), false, 2, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            return;
        }
        C10637Ui.hideKeyboard(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (ArraysKt___ArraysKt.m123221O(permissions, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return;
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        handleDeepLink$hotels_release(intent);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState, @NotNull PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        outState.putBundle(Constants.HOTELS_MAP_STATE, new Bundle());
        saveHotelState(outState);
        super.onSaveInstanceState(outState, outPersistentState);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        if (level == 5 || level == 10 || level == 15) {
            PicassoHelper.clearCache();
        }
    }

    public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
        Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
        this.abTestEvaluator = aBTestEvaluator;
    }

    public final void setHotelViewInjector(@NotNull HotelViewInjector hotelViewInjector) {
        Intrinsics.checkNotNullParameter(hotelViewInjector, "<set-?>");
        this.hotelViewInjector = hotelViewInjector;
    }

    public final void setPrefetchCheckoutTemplateUseCase(@NotNull C55360g c55360g) {
        Intrinsics.checkNotNullParameter(c55360g, "<set-?>");
        this.prefetchCheckoutTemplateUseCase = c55360g;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSnackbarProvider(@NotNull SnackbarProvider snackbarProvider) {
        Intrinsics.checkNotNullParameter(snackbarProvider, "<set-?>");
        this.snackbarProvider = snackbarProvider;
    }

    public final void setTnlEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnlEvaluator = tnLEvaluator;
    }

    public final void setTripPlanningDrawerHandler(@NotNull TripPlanningFeatureHandler tripPlanningFeatureHandler) {
        Intrinsics.checkNotNullParameter(tripPlanningFeatureHandler, "<set-?>");
        this.tripPlanningDrawerHandler = tripPlanningFeatureHandler;
    }

    public final void setTripsNavUtils(@NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(tripsNavUtils, "<set-?>");
        this.tripsNavUtils = tripsNavUtils;
    }

    public final void setViewModel(@NotNull HotelActivityViewModel hotelActivityViewModel) {
        Intrinsics.checkNotNullParameter(hotelActivityViewModel, "<set-?>");
        this.viewModel = hotelActivityViewModel;
    }

    public final void setupActivityFinishCallback() {
        getViewModel().addFinishHotelActivityCallback(new Function0() { // from class: com.expedia.hotels.main.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelActivity.setupActivityFinishCallback$lambda$13(this.f52703d);
            }
        });
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarShower
    public void showSnackbar(@NotNull SnackbarViewModel snackbar) {
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        SnackbarProvider snackbarProvider = getSnackbarProvider();
        View viewFindViewById = findViewById(C15181R.id.hotel_presenter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Snackbar snackbarMake = snackbarProvider.make(viewFindViewById, snackbar);
        if (snackbarMake != null) {
            snackbarMake.mo51544a0();
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        saveHotelState(outState);
        super.onSaveInstanceState(outState);
    }

    public static /* synthetic */ void getHotelPresenter$annotations() {
    }
}

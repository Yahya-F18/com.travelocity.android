package com.expedia.cars.shared;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4135s0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.cars.data.CarParamData;
import com.expedia.cars.data.CarParamDataKt;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.ReviewsSummary;
import com.expedia.cars.data.search.SalesUnlocked;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.detail.CarDetailScreenKt;
import com.expedia.cars.detail.CarDetailViewModelImpl;
import com.expedia.cars.dropoff.DropOffSelectionScreenKt;
import com.expedia.cars.map.NavigateToMaps;
import com.expedia.cars.map.SingleTonMapView;
import com.expedia.cars.navigation.Screen;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.recommendation.CustomerRecommendationScreenKt;
import com.expedia.cars.search.CarSearchResultsViewModelImpl;
import com.expedia.cars.search.SearchResultsScreenKt;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.cars.search.suggestion.CarsSuggestionAdapter;
import com.expedia.cars.search.suggestion.SuggestionScreenKt;
import com.expedia.cars.shared.CarResultsActivity;
import com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel;
import com.expedia.cars.sortAndFilter.SortAndFilterScreenKt;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.telemetry.CarsTelemetryLoggerKt;
import com.expedia.cars.utils.GsonExtensionsKt;
import com.expedia.cars.utils.LocalDateSerializer;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.StringExtensionsKt;
import com.expedia.cars.utils.UriSerializer;
import com.expedia.cars.utils.UserInactivityTracker;
import com.expedia.cars.webView.NativeCarsWebRouter;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import du3.C23268a;
import java.lang.reflect.Type;
import kotlin.AbstractC33731g0;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C90423g0;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p163d.C21020d;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p595s4.C67895a;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import tl.CarAnalytics;
import tl.CarOfferCard;
import tp3.C73923a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: CarResultsActivity.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\f\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0004*\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0004*\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0013\u0010\u0018\u001a\u00020\u0004*\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010\u0003R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010A\u001a\b\u0012\u0004\u0012\u00020@088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010;\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010a\u001a\b\u0012\u0004\u0012\u00020`088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010;\u001a\u0004\bb\u0010=\"\u0004\bc\u0010?R\"\u0010\t\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\t\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010rR\u0017\u0010u\u001a\u00020t8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0017\u0010z\u001a\u00020y8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R3\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001²\u0006\u000e\u0010\u0087\u0001\u001a\u00030\u0086\u00018\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/cars/shared/CarResultsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "observeUserInactivity", "setUpNavigation", "Li7/y;", "Li7/p;", "navController", "Lcom/expedia/cars/data/CarSearchParamsData;", Navigation.CAR_SEARCH_PARAMS, "addSRP", "(Li7/y;Li7/p;Lcom/expedia/cars/data/CarSearchParamsData;)V", "addSortAndFilter", "(Li7/y;Li7/p;)V", "addLocationSuggestions", "openDetails", "addCustomerRecommendation", "(Li7/y;)V", "Li7/b0;", "addDropOffSelection", "(Li7/y;Li7/b0;)V", "addPriceDetails", "addMapDetails", "resetHandler", "", "getMinimumZoomLevel", "()F", "Ltl/j;", "analytics", "sendAnalytics", "(Ltl/j;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onUserInteraction", "onDestroy", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/cars/utils/UserInactivityTracker;", "userInactivityTracker", "Lcom/expedia/cars/utils/UserInactivityTracker;", "getUserInactivityTracker", "()Lcom/expedia/cars/utils/UserInactivityTracker;", "setUserInactivityTracker", "(Lcom/expedia/cars/utils/UserInactivityTracker;)V", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSale", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "setPointOfSale", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lmr3/a;", "Lcom/expedia/cars/search/suggestion/CarSuggestionAdapterViewModel;", "carSuggestionAdapterViewModel", "Lmr3/a;", "getCarSuggestionAdapterViewModel", "()Lmr3/a;", "setCarSuggestionAdapterViewModel", "(Lmr3/a;)V", "Lcom/expedia/cars/webView/NativeCarsWebRouter;", "webViewRouter", "getWebViewRouter", "setWebViewRouter", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "navEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getNavEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "setNavEventProducer", "(Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)V", "Lcom/expedia/cars/data/search/SalesUnlocked;", "salesUnlocked", "Lcom/expedia/cars/data/search/SalesUnlocked;", "getSalesUnlocked", "()Lcom/expedia/cars/data/search/SalesUnlocked;", "setSalesUnlocked", "(Lcom/expedia/cars/data/search/SalesUnlocked;)V", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "carsLogger", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "getCarsLogger", "()Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "setCarsLogger", "(Lcom/expedia/cars/telemetry/CarsTelemetryLogger;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/cars/map/NavigateToMaps;", "mapRouter", "getMapRouter", "setMapRouter", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "Lcom/expedia/cars/shared/CarResultsActivityViewModel;", "carResultsActivityViewModel$delegate", "Lkotlin/Lazy;", "getCarResultsActivityViewModel", "()Lcom/expedia/cars/shared/CarResultsActivityViewModel;", "carResultsActivityViewModel", "Lcom/expedia/cars/detail/CarDetailViewModelImpl;", "viewModel$delegate", "getViewModel", "()Lcom/expedia/cars/detail/CarDetailViewModelImpl;", "viewModel", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Runnable;", "getRunnable", "()Ljava/lang/Runnable;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "Lkotlin/Function1;", "sendAnalyticsAction", "Lkotlin/jvm/functions/Function1;", "getSendAnalyticsAction", "()Lkotlin/jvm/functions/Function1;", "setSendAnalyticsAction", "(Lkotlin/jvm/functions/Function1;)V", "Companion", "Lcom/expedia/cars/search/suggestion/CarsSuggestionAdapter;", "suggestionAdapter", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarResultsActivity extends Hilt_CarResultsActivity {

    @NotNull
    public static final String CAR_DETAILS_CLOSE_BUTTON = "carDetailsCloseButton";

    @NotNull
    public static final String CAR_SEARCH_PAGE_URL = "carSearchPageUrl";

    @NotNull
    public static final String CAR_SERP_CLOSE_BUTTON = "carSerpCloseButton";

    /* renamed from: carResultsActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carResultsActivityViewModel;
    public InterfaceC53109a<CarSuggestionAdapterViewModel> carSuggestionAdapterViewModel;
    public CarsTelemetryLogger carsLogger;
    public InterfaceC53109a<NavigateToMaps> mapRouter;
    public C33721b0 navController;
    public TripsNavigationEventProducer navEventProducer;
    public PointOfSaleSource pointOfSale;
    public SalesUnlocked salesUnlocked;
    public TnLEvaluator tnLEvaluator;
    public UserInactivityTracker userInactivityTracker;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public InterfaceC53109a<NativeCarsWebRouter> webViewRouter;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    @NotNull
    private final Runnable runnable = new Runnable() { // from class: com.expedia.cars.shared.i
        @Override // java.lang.Runnable
        public final void run() {
            CarResultsActivity.runnable$lambda$0(this.f51380d);
        }
    };

    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());

    @NotNull
    private Function1<? super CarAnalytics, Unit> sendAnalyticsAction = new Function1() { // from class: com.expedia.cars.shared.j
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CarResultsActivity.sendAnalyticsAction$lambda$13(this.f51382d, (CarAnalytics) obj);
        }
    };

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/shared/CarResultsActivity$Companion;", "", "<init>", "()V", "CAR_SEARCH_PAGE_URL", "", "CAR_SERP_CLOSE_BUTTON", "CAR_DETAILS_CLOSE_BUTTON", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) CarResultsActivity.class);
            if (url != null) {
                intent.putExtra("carSearchPageUrl", url);
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$addCustomerRecommendation$2 */
    public static final class C140252 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        public C140252() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CarResultsActivity carResultsActivity, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            carResultsActivity.getWebViewRouter().get().navigateToWebView(carResultsActivity, url);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(CarResultsActivity carResultsActivity) {
            carResultsActivity.getOnBackPressedDispatcher().m4808l();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            ReviewsSummary reviewsSummary;
            String string;
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(2009180514, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addCustomerRecommendation.<anonymous> (CarResultsActivity.kt:402)");
            }
            Bundle arguments = it.getArguments();
            if (arguments == null || (string = arguments.getString(Navigation.NAV_CUSTOMER_RECOMMENDATION)) == null) {
                reviewsSummary = null;
            } else {
                C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                C19427e c19427eM53935c = c19428fM53937e.m53935c();
                Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                reviewsSummary = (ReviewsSummary) c19427eM53935c.m53907m(string, new C73923a<ReviewsSummary>() { // from class: com.expedia.cars.shared.CarResultsActivity$addCustomerRecommendation$2$invoke$$inlined$toDataClass$1
                }.getType());
            }
            ReviewsSummary reviewsSummary2 = reviewsSummary;
            if (reviewsSummary2 != null) {
                interfaceC3048a.mo12271u(2047914005);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(CarResultsActivity.this);
                final CarResultsActivity carResultsActivity = CarResultsActivity.this;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.shared.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarResultsActivity.C140252.invoke$lambda$1$lambda$0(carResultsActivity, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(2047918474);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(CarResultsActivity.this);
                final CarResultsActivity carResultsActivity2 = CarResultsActivity.this;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.cars.shared.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CarResultsActivity.C140252.invoke$lambda$3$lambda$2(carResultsActivity2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                CustomerRecommendationScreenKt.CustomerRecommendationScreen(reviewsSummary2, null, function1, (Function0) objMo12199O2, interfaceC3048a, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$addDropOffSelection$3 */
    public static final class C140263 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33721b0 $navController;

        public C140263(C33721b0 c33721b0) {
            this.$navController = c33721b0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(C33721b0 c33721b0, String screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            c33721b0.m100279a0(screen, new Function1() { // from class: com.expedia.cars.shared.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarResultsActivity.C140263.invoke$lambda$3$lambda$2$lambda$1((C33727e0) obj);
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(C33727e0 navigate) {
            Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
            navigate.m100085d(Screen.SRP.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.cars.shared.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarResultsActivity.C140263.invoke$lambda$3$lambda$2$lambda$1$lambda$0((C33743m0) obj);
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(C33743m0 popUpTo) {
            Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
            popUpTo.m100208c(false);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(CarResultsActivity carResultsActivity) {
            carResultsActivity.getOnBackPressedDispatcher().m4808l();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(CarResultsActivity carResultsActivity, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            carResultsActivity.getWebViewRouter().get().navigateToWebView(carResultsActivity, url);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            CarOfferCard.InfositeURL fVar;
            String string;
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-697031168, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addDropOffSelection.<anonymous> (CarResultsActivity.kt:431)");
            }
            Bundle arguments = it.getArguments();
            if (arguments == null || (string = arguments.getString("context")) == null) {
                fVar = null;
            } else {
                C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                C19427e c19427eM53935c = c19428fM53937e.m53935c();
                Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                fVar = (CarOfferCard.InfositeURL) c19427eM53935c.m53907m(string, new C73923a<CarOfferCard.InfositeURL>() { // from class: com.expedia.cars.shared.CarResultsActivity$addDropOffSelection$3$invoke$$inlined$toDataClass$1
                }.getType());
            }
            CarOfferCard.InfositeURL fVar2 = fVar;
            float minimumZoomLevel = CarResultsActivity.this.getMinimumZoomLevel();
            interfaceC3048a.mo12271u(1112241256);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController);
            final C33721b0 c33721b0 = this.$navController;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.shared.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140263.invoke$lambda$3$lambda$2(c33721b0, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1112248091);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final CarResultsActivity carResultsActivity = CarResultsActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.cars.shared.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarResultsActivity.C140263.invoke$lambda$5$lambda$4(carResultsActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1112250434);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final CarResultsActivity carResultsActivity2 = CarResultsActivity.this;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.cars.shared.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140263.invoke$lambda$7$lambda$6(carResultsActivity2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            DropOffSelectionScreenKt.CarDropOffSelectionScreen(fVar2, null, minimumZoomLevel, function1, function0, (Function1) objMo12199O3, interfaceC3048a, CarOfferCard.InfositeURL.f294371c, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$addLocationSuggestions$2 */
    public static final class C140272 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33747p $navController;

        public C140272(C33747p c33747p) {
            this.$navController = c33747p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CarsSuggestionAdapter invoke$lambda$4$lambda$3(CarSuggestionAdapterViewModel carSuggestionAdapterViewModel) {
            Intrinsics.m123812g(carSuggestionAdapterViewModel);
            return new CarsSuggestionAdapter(carSuggestionAdapterViewModel);
        }

        private static final CarsSuggestionAdapter invoke$lambda$5(Lazy<CarsSuggestionAdapter> lazy) {
            return lazy.getValue();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1250289634, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addLocationSuggestions.<anonymous> (CarResultsActivity.kt:301)");
            }
            Bundle arguments = it.getArguments();
            final boolean z14 = arguments != null ? arguments.getBoolean(Navigation.NAV_IS_DEST_KEY) : false;
            final CarSuggestionAdapterViewModel carSuggestionAdapterViewModel = CarResultsActivity.this.getCarSuggestionAdapterViewModel().get();
            carSuggestionAdapterViewModel.setDest(z14);
            CarResultsActivity.this.compositeDisposable.m264282e();
            C78332b<SearchSuggestion> suggestionSelectedSubject = carSuggestionAdapterViewModel.getSuggestionSelectedSubject();
            interfaceC3048a.mo12271u(336446440);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final C33747p c33747p = this.$navController;
            final CarResultsActivity carResultsActivity = CarResultsActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InterfaceC88517g() { // from class: com.expedia.cars.shared.CarResultsActivity$addLocationSuggestions$2$1$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(SearchSuggestion searchSuggestion) {
                        C4135s0 c4135s0M100218i;
                        C33744n c33744nM100262I = c33747p.m100262I();
                        if (c33744nM100262I != null && (c4135s0M100218i = c33744nM100262I.m100218i()) != null) {
                            boolean z15 = z14;
                            c4135s0M100218i.m18777l("location", GsonExtensionsKt.toJsonString(searchSuggestion.getSuggestionV4()));
                            c4135s0M100218i.m18777l(Navigation.NAV_IS_DEST_KEY, Boolean.valueOf(z15));
                        }
                        c33747p.m100283f0();
                        C10637Ui.hideKeyboard(carResultsActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            InterfaceC83962c interfaceC83962cSubscribe = suggestionSelectedSubject.subscribe((InterfaceC88517g<? super SearchSuggestion>) objMo12199O);
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, CarResultsActivity.this.compositeDisposable);
            C78332b<RecentSearchInfo> recentSearchInfo = carSuggestionAdapterViewModel.getRecentSearchInfo();
            interfaceC3048a.mo12271u(336461376);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final C33747p c33747p2 = this.$navController;
            final CarResultsActivity carResultsActivity2 = CarResultsActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new InterfaceC88517g() { // from class: com.expedia.cars.shared.CarResultsActivity$addLocationSuggestions$2$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(RecentSearchInfo recentSearchInfo2) {
                        C4135s0 c4135s0M100218i;
                        C33744n c33744nM100262I = c33747p2.m100262I();
                        if (c33744nM100262I != null && (c4135s0M100218i = c33744nM100262I.m100218i()) != null) {
                            boolean z15 = z14;
                            c4135s0M100218i.m18777l(Navigation.NAV_RECENT_SEARCH_KEY, GsonExtensionsKt.toJsonString(recentSearchInfo2));
                            c4135s0M100218i.m18777l(Navigation.NAV_IS_DEST_KEY, Boolean.valueOf(z15));
                        }
                        c33747p2.m100283f0();
                        C10637Ui.hideKeyboard(carResultsActivity2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            InterfaceC83962c interfaceC83962cSubscribe2 = recentSearchInfo.subscribe((InterfaceC88517g<? super RecentSearchInfo>) objMo12199O2);
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, CarResultsActivity.this.compositeDisposable);
            interfaceC3048a.mo12271u(336475013);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(carSuggestionAdapterViewModel);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.cars.shared.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarResultsActivity.C140272.invoke$lambda$4$lambda$3(carSuggestionAdapterViewModel);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Lazy lazyM122956b = LazyKt__LazyJVMKt.m122956b((Function0) objMo12199O3);
            interfaceC3048a.mo12271u(336479978);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(carSuggestionAdapterViewModel);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new CarResultsActivity$addLocationSuggestions$2$3$1(carSuggestionAdapterViewModel, null);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(carSuggestionAdapterViewModel, (Function2) objMo12199O4, interfaceC3048a, 0);
            SuggestionScreenKt.SuggestionsScreen(invoke$lambda$5(lazyM122956b), !z14, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$addSRP$3 */
    public static final class C140303 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33747p $navController;

        public C140303(C33747p c33747p) {
            this.$navController = c33747p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, CarResultsActivity carResultsActivity, boolean z14) {
            carSearchResultsViewModelImpl.getCalendarViewModel(z14).getNewCalendar().show(carResultsActivity.getSupportFragmentManager(), Constants.TAG_CALENDAR_DIALOG);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(CarResultsActivity carResultsActivity, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            carResultsActivity.getWebViewRouter().get().navigateToWebView(carResultsActivity, url);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, C33747p c33747p, CarResultsActivity carResultsActivity) {
            if (carSearchResultsViewModelImpl.getCurrentScreen().getValue() == ViewType.MAP) {
                carSearchResultsViewModelImpl.updateViewStateToSrp();
            } else if (!c33747p.m100283f0()) {
                carResultsActivity.getOnBackPressedDispatcher().m4808l();
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(C33747p c33747p, String screen) {
            Intrinsics.checkNotNullParameter(screen, "screen");
            c33747p.m100279a0(screen, new Function1() { // from class: com.expedia.cars.shared.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarResultsActivity.C140303.invoke$lambda$7$lambda$6$lambda$5((C33727e0) obj);
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(C33727e0 navigate) {
            Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
            navigate.m100089i(true);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, C33747p c33747p, CarResultsActivity carResultsActivity) {
            if (carSearchResultsViewModelImpl.getCurrentScreen().getValue() == ViewType.MAP) {
                carSearchResultsViewModelImpl.updateViewStateToSrp();
            } else if (!c33747p.m100283f0()) {
                carResultsActivity.getOnBackPressedDispatcher().m4808l();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl;
            C4135s0 c4135s0M100218i;
            SuggestionV4 suggestionV4;
            String str;
            String str2;
            Type type;
            Type type2;
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1237614005, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addSRP.<anonymous> (CarResultsActivity.kt:212)");
            }
            interfaceC3048a.mo12197N(1890788296);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
            interfaceC3048a.mo12197N(1729797275);
            AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(CarSearchResultsViewModelImpl.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl2 = (CarSearchResultsViewModelImpl) abstractC4086d1M258241d;
            AbstractC4088e0<Event<TripsAction>> navigateToTrips = CarResultsActivity.this.getNavEventProducer().getNavigateToTrips();
            FragmentActivity parentActivity = ContextExtensionsKt.getParentActivity(CarResultsActivity.this);
            final CarResultsActivity carResultsActivity = CarResultsActivity.this;
            navigateToTrips.m18669j(parentActivity, new InterfaceC4106k0() { // from class: com.expedia.cars.shared.CarResultsActivity$addSRP$3$invoke$$inlined$observeEvent$1
                @Override // androidx.view.InterfaceC4106k0
                public final void onChanged(Event<? extends T> event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    T contentIfNotHandled = event.getContentIfNotHandled();
                    if (contentIfNotHandled != null) {
                        carSearchResultsViewModelImpl2.getTripsNavUtils().launchTripsInModalScreen(ContextExtensionsKt.getParentActivity(carResultsActivity), (TripsAction) contentIfNotHandled);
                    }
                }
            });
            C33744n c33744nM100249A = this.$navController.m100249A();
            if (c33744nM100249A == null || (c4135s0M100218i = c33744nM100249A.m100218i()) == null) {
                carSearchResultsViewModelImpl = carSearchResultsViewModelImpl2;
            } else {
                String str3 = (String) c4135s0M100218i.m18773g("location");
                Boolean bool = (Boolean) c4135s0M100218i.m18773g(Navigation.NAV_IS_DEST_KEY);
                RecentSearchInfo recentSearchInfo = null;
                if (str3 != null) {
                    C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                    Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                    C19427e c19427eM53935c = c19428fM53937e.m53935c();
                    Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                    suggestionV4 = (SuggestionV4) c19427eM53935c.m53907m(str3, new C73923a<SuggestionV4>() { // from class: com.expedia.cars.shared.CarResultsActivity$addSRP$3$invoke$lambda$2$$inlined$toDataClass$1
                    }.getType());
                } else {
                    suggestionV4 = null;
                }
                if (suggestionV4 != null) {
                    String str4 = suggestionV4.gaiaId;
                    String str5 = suggestionV4.regionNames.fullName;
                    SuggestionV4.LatLng latLng = suggestionV4.coordinates;
                    carSearchResultsViewModelImpl = carSearchResultsViewModelImpl2;
                    str = "create(...)";
                    SuggestionV4 suggestionV42 = suggestionV4;
                    str2 = "registerTypeAdapter(...)";
                    type2 = LocalDate.class;
                    type = Uri.class;
                    CarSearchResultsViewModelImpl.updateLocation$default(carSearchResultsViewModelImpl, suggestionV42, bool, str5, str4, latLng, false, 32, null);
                    c4135s0M100218i.m18775i("location");
                } else {
                    carSearchResultsViewModelImpl = carSearchResultsViewModelImpl2;
                    str = "create(...)";
                    str2 = "registerTypeAdapter(...)";
                    type = Uri.class;
                    type2 = LocalDate.class;
                }
                String str6 = (String) c4135s0M100218i.m18773g(Navigation.NAV_RECENT_SEARCH_KEY);
                if (str6 != null) {
                    C19428f c19428fM53937e2 = new C19428f().m53937e(type2, new LocalDateSerializer()).m53937e(type, new UriSerializer());
                    Intrinsics.checkNotNullExpressionValue(c19428fM53937e2, str2);
                    C19427e c19427eM53935c2 = c19428fM53937e2.m53935c();
                    Intrinsics.checkNotNullExpressionValue(c19427eM53935c2, str);
                    recentSearchInfo = (RecentSearchInfo) c19427eM53935c2.m53907m(str6, new C73923a<RecentSearchInfo>() { // from class: com.expedia.cars.shared.CarResultsActivity$addSRP$3$invoke$lambda$2$$inlined$toDataClass$2
                    }.getType());
                }
                carSearchResultsViewModelImpl.updateLocationFromRecentSearch(recentSearchInfo);
            }
            interfaceC3048a.mo12271u(1631629578);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(carSearchResultsViewModelImpl) | interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final C33747p c33747p = this.$navController;
            final CarResultsActivity carResultsActivity2 = CarResultsActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.shared.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarResultsActivity.C140303.invoke$lambda$4$lambda$3(carSearchResultsViewModelImpl, c33747p, carResultsActivity2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12271u(1631640729);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$navController);
            final C33747p c33747p2 = this.$navController;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.shared.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140303.invoke$lambda$7$lambda$6(c33747p2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1631648478);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(carSearchResultsViewModelImpl) | interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final C33747p c33747p3 = this.$navController;
            final CarResultsActivity carResultsActivity3 = CarResultsActivity.this;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.cars.shared.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarResultsActivity.C140303.invoke$lambda$9$lambda$8(carSearchResultsViewModelImpl, c33747p3, carResultsActivity3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1631658447);
            boolean zMo12203Q4 = interfaceC3048a.mo12203Q(carSearchResultsViewModelImpl) | interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final CarResultsActivity carResultsActivity4 = CarResultsActivity.this;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.cars.shared.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140303.invoke$lambda$11$lambda$10(carSearchResultsViewModelImpl, carResultsActivity4, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Function1 function12 = (Function1) objMo12199O4;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1631665533);
            boolean zMo12203Q5 = interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final CarResultsActivity carResultsActivity5 = CarResultsActivity.this;
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.cars.shared.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140303.invoke$lambda$13$lambda$12(carResultsActivity5, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            SearchResultsScreenKt.SearchScreen(null, carSearchResultsViewModelImpl, function1, function0, function12, (Function1) objMo12199O5, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$addSortAndFilter$2 */
    public static final class C140312 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C33747p $navController;
        final /* synthetic */ CarResultsActivity this$0;

        public C140312(C33747p c33747p, CarResultsActivity carResultsActivity) {
            this.$navController = c33747p;
            this.this$0 = carResultsActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(C33747p c33747p, CarResultsActivity carResultsActivity) {
            if (!c33747p.m100283f0()) {
                carResultsActivity.getOnBackPressedDispatcher().m4808l();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-950603957, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addSortAndFilter.<anonymous> (CarResultsActivity.kt:278)");
            }
            Bundle arguments = it.getArguments();
            boolean z14 = arguments != null ? arguments.getBoolean(Navigation.NAV_FROM_MAP_SCREEN, false) : false;
            interfaceC3048a.mo12197N(1890788296);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
            interfaceC3048a.mo12197N(1729797275);
            AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(CarsSortAndFilterSharedUIViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel = (CarsSortAndFilterSharedUIViewModel) abstractC4086d1M258241d;
            interfaceC3048a.mo12271u(-1029833643);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12203Q(this.this$0);
            final C33747p c33747p = this.$navController;
            final CarResultsActivity carResultsActivity = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.shared.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarResultsActivity.C140312.invoke$lambda$1$lambda$0(c33747p, carResultsActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            SortAndFilterScreenKt.SortAndFilterScreen(z14, carsSortAndFilterSharedUIViewModel, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.shared.CarResultsActivity$observeUserInactivity$1", m123675f = "CarResultsActivity.kt", m123676l = {158}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$observeUserInactivity$1 */
    public static final class C140321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C140321(Continuation<? super C140321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarResultsActivity.this.new C140321(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> userInactivityFlow = CarResultsActivity.this.getUserInactivityTracker().getUserInactivityFlow();
                final CarResultsActivity carResultsActivity = CarResultsActivity.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.shared.CarResultsActivity.observeUserInactivity.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        C33747p.m100242j0(carResultsActivity.getNavController(), Screen.SRP.INSTANCE.getRoute(), false, false, 4, null);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (userInactivityFlow.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C140321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.shared.CarResultsActivity$setUpNavigation$1 */
    public static final class C140341 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarParamData $params;
        final /* synthetic */ String $url;

        public C140341(String str, CarParamData carParamData) {
            this.$url = str;
            this.$params = carParamData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77036u.m241678a(semantics, true);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(String str, CarParamData carParamData, CarResultsActivity carResultsActivity, C33756y NavHost) {
            Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
            if (!StringExtensionsKt.isDetailUrl(str) && carParamData.getCarSearchParamsData() != null) {
                carResultsActivity.addSRP(NavHost, carResultsActivity.getNavController(), carParamData.getCarSearchParamsData());
            }
            carResultsActivity.addSortAndFilter(NavHost, carResultsActivity.getNavController());
            carResultsActivity.addLocationSuggestions(NavHost, carResultsActivity.getNavController());
            carResultsActivity.addDropOffSelection(NavHost, carResultsActivity.getNavController());
            carResultsActivity.openDetails(NavHost, carResultsActivity.getNavController());
            carResultsActivity.addCustomerRecommendation(NavHost);
            carResultsActivity.addPriceDetails(NavHost);
            carResultsActivity.addMapDetails(NavHost);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1254433576, i14, -1, "com.expedia.cars.shared.CarResultsActivity.setUpNavigation.<anonymous> (CarResultsActivity.kt:171)");
            }
            CarResultsActivity.this.setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0));
            C33721b0 navController = CarResultsActivity.this.getNavController();
            String route = (StringExtensionsKt.isDetailUrl(this.$url) ? Screen.CarDetail.INSTANCE : Screen.SRP.INSTANCE).getRoute();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-926712749);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.shared.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140341.invoke$lambda$1$lambda$0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7569d = C2043r1.m7569d(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null);
            interfaceC3048a.mo12271u(-926709537);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$url) | interfaceC3048a.mo12203Q(this.$params) | interfaceC3048a.mo12203Q(CarResultsActivity.this);
            final String str = this.$url;
            final CarParamData carParamData = this.$params;
            final CarResultsActivity carResultsActivity = CarResultsActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.shared.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarResultsActivity.C140341.invoke$lambda$4$lambda$3(str, carParamData, carResultsActivity, (C33756y) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C36209k.m108300b(navController, route, modifierM7569d, null, (Function1) objMo12199O2, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public CarResultsActivity() {
        final Function0 function0 = null;
        this.carResultsActivityViewModel = new C4092f1(Reflection.m123839c(CarResultsActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.cars.shared.CarResultsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.cars.shared.CarResultsActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.cars.shared.CarResultsActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        this.viewModel = new C4092f1(Reflection.m123839c(CarDetailViewModelImpl.class), new Function0<C4098h1>() { // from class: com.expedia.cars.shared.CarResultsActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.cars.shared.CarResultsActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.cars.shared.CarResultsActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addCustomerRecommendation(C33756y c33756y) {
        C36207i.m108290b(c33756y, Screen.CustomerRecommendation.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(Navigation.NAV_CUSTOMER_RECOMMENDATION, new Function1() { // from class: com.expedia.cars.shared.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addCustomerRecommendation$lambda$7((C33742m) obj);
            }
        })), null, C76975c.m241306c(2009180514, true, new C140252()), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addCustomerRecommendation$lambda$7(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addDropOffSelection(C33756y c33756y, C33721b0 c33721b0) {
        C36207i.m108290b(c33756y, Screen.DropOffSelection.INSTANCE.getRoute(), C41063f.m123530q(C33730g.m100094a("context", new Function1() { // from class: com.expedia.cars.shared.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addDropOffSelection$lambda$8((C33742m) obj);
            }
        }), C33730g.m100094a(Navigation.NAV_PRIMARY_PARAMS, new Function1() { // from class: com.expedia.cars.shared.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addDropOffSelection$lambda$9((C33742m) obj);
            }
        })), null, C76975c.m241306c(-697031168, true, new C140263(c33721b0)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addDropOffSelection$lambda$8(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addDropOffSelection$lambda$9(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addLocationSuggestions(C33756y c33756y, C33747p c33747p) {
        C36207i.m108290b(c33756y, Screen.Suggestions.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(Navigation.NAV_IS_DEST_KEY, new Function1() { // from class: com.expedia.cars.shared.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addLocationSuggestions$lambda$4((C33742m) obj);
            }
        })), null, C76975c.m241306c(1250289634, true, new C140272(c33747p)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addLocationSuggestions$lambda$4(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127389k);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addMapDetails(C33756y c33756y) {
        C36207i.m108290b(c33756y, Screen.CarMapsOnPdp.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a("data", new Function1() { // from class: com.expedia.cars.shared.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addMapDetails$lambda$11((C33742m) obj);
            }
        })), null, C76975c.m241306c(437112881, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.shared.CarResultsActivity.addMapDetails.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                CarDetailsMap carDetailsMap;
                String string;
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(437112881, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addMapDetails.<anonymous> (CarResultsActivity.kt:481)");
                }
                Bundle arguments = it.getArguments();
                if (arguments == null || (string = arguments.getString("data")) == null) {
                    carDetailsMap = null;
                } else {
                    C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                    Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                    C19427e c19427eM53935c = c19428fM53937e.m53935c();
                    Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                    carDetailsMap = (CarDetailsMap) c19427eM53935c.m53907m(string, new C73923a<CarDetailsMap>() { // from class: com.expedia.cars.shared.CarResultsActivity$addMapDetails$2$invoke$$inlined$toDataClass$1
                    }.getType());
                }
                if (carDetailsMap != null) {
                    CarResultsActivity carResultsActivity = CarResultsActivity.this;
                    C53482q.m167585a(CarsTelemetryLoggerKt.getLocalCarsLogger().m167645d(carResultsActivity.getCarsLogger()), C76975c.m241308e(1959889544, true, new CarResultsActivity$addMapDetails$2$1$1(carDetailsMap, carResultsActivity), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addMapDetails$lambda$11(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPriceDetails(C33756y c33756y) {
        C36207i.m108290b(c33756y, Screen.PriceDetails.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a("data", new Function1() { // from class: com.expedia.cars.shared.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addPriceDetails$lambda$10((C33742m) obj);
            }
        })), null, C76975c.m241306c(-1000066460, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.shared.CarResultsActivity.addPriceDetails.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                CarDetails carDetails;
                String string;
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1000066460, i14, -1, "com.expedia.cars.shared.CarResultsActivity.addPriceDetails.<anonymous> (CarResultsActivity.kt:457)");
                }
                Bundle arguments = it.getArguments();
                if (arguments == null || (string = arguments.getString("data")) == null) {
                    carDetails = null;
                } else {
                    C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                    Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                    C19427e c19427eM53935c = c19428fM53937e.m53935c();
                    Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                    carDetails = (CarDetails) c19427eM53935c.m53907m(string, new C73923a<CarDetails>() { // from class: com.expedia.cars.shared.CarResultsActivity$addPriceDetails$2$invoke$$inlined$toDataClass$1
                    }.getType());
                }
                if (carDetails != null) {
                    CarResultsActivity carResultsActivity = CarResultsActivity.this;
                    C53482q.m167585a(CarsTelemetryLoggerKt.getLocalCarsLogger().m167645d(carResultsActivity.getCarsLogger()), C76975c.m241308e(-2056949435, true, new CarResultsActivity$addPriceDetails$2$1$1(carDetails, carResultsActivity), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addPriceDetails$lambda$10(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSRP(C33756y c33756y, C33747p c33747p, final CarSearchParamsData carSearchParamsData) {
        C36207i.m108290b(c33756y, Screen.SRP.INSTANCE.getRoute(), C41063f.m123530q(C33730g.m100094a(Navigation.CAR_SEARCH_PARAMS, new Function1() { // from class: com.expedia.cars.shared.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addSRP$lambda$1(carSearchParamsData, (C33742m) obj);
            }
        }), C33730g.m100094a(CAR_SERP_CLOSE_BUTTON, new Function1() { // from class: com.expedia.cars.shared.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addSRP$lambda$2(this.f51375d, (C33742m) obj);
            }
        })), null, C76975c.m241306c(-1237614005, true, new C140303(c33747p)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSRP$lambda$1(CarSearchParamsData carSearchParamsData, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(new AbstractC33731g0.o(CarSearchParamsData.class));
        navArgument.m100203b(carSearchParamsData);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSRP$lambda$2(CarResultsActivity carResultsActivity, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127389k);
        navArgument.m100203b(Boolean.valueOf(carResultsActivity.getIntent().getBooleanExtra(CAR_SERP_CLOSE_BUTTON, false)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSortAndFilter(C33756y c33756y, C33747p c33747p) {
        C36207i.m108290b(c33756y, Screen.SortAndFilter.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(Navigation.NAV_FROM_MAP_SCREEN, new Function1() { // from class: com.expedia.cars.shared.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.addSortAndFilter$lambda$3((C33742m) obj);
            }
        })), null, C76975c.m241306c(-950603957, true, new C140312(c33747p, this)), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSortAndFilter$lambda$3(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127389k);
        return Unit.f159932a;
    }

    private final CarResultsActivityViewModel getCarResultsActivityViewModel() {
        return (CarResultsActivityViewModel) this.carResultsActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"VisibleForTests"})
    public final float getMinimumZoomLevel() {
        return getCarResultsActivityViewModel().getMinimumZoomLevel();
    }

    private final CarDetailViewModelImpl getViewModel() {
        return (CarDetailViewModelImpl) this.viewModel.getValue();
    }

    private final void observeUserInactivity() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C140321(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openDetails(C33756y c33756y, final C33747p c33747p) {
        C36207i.m108290b(c33756y, Screen.CarDetail.INSTANCE.getRoute(), C41063f.m123530q(C33730g.m100094a("context", new Function1() { // from class: com.expedia.cars.shared.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.openDetails$lambda$5(this.f51385d, (C33742m) obj);
            }
        }), C33730g.m100094a(CAR_DETAILS_CLOSE_BUTTON, new Function1() { // from class: com.expedia.cars.shared.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarResultsActivity.openDetails$lambda$6(this.f51389d, (C33742m) obj);
            }
        })), null, C76975c.m241306c(651586557, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.shared.CarResultsActivity.openDetails.3

            /* compiled from: CarResultsActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.cars.shared.CarResultsActivity$openDetails$3$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ C33747p $navController;
                final /* synthetic */ CarResultsActivity this$0;

                public AnonymousClass1(C33747p c33747p, CarResultsActivity carResultsActivity) {
                    this.$navController = c33747p;
                    this.this$0 = carResultsActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(C33747p c33747p, String screen) {
                    Intrinsics.checkNotNullParameter(screen, "screen");
                    C33747p.m100233b0(c33747p, screen, null, null, 6, null);
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(CarResultsActivity carResultsActivity) {
                    carResultsActivity.getOnBackPressedDispatcher().m4808l();
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4(CarResultsActivity carResultsActivity, C33747p c33747p, String url, boolean z14, boolean z15) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    carResultsActivity.getWebViewRouter().get().navigateToWebView(carResultsActivity, url);
                    if (z14) {
                        C33747p.m100242j0(c33747p, Screen.SRP.INSTANCE.getRoute(), false, false, 4, null);
                    }
                    if (z15 && TnLEvaluator.DefaultImpls.isVariant$default(carResultsActivity.getTnLEvaluator(), TnLMVTValue.NATIVE_CARS_EXPERIENCE_CONTAINER, false, 2, null)) {
                        carResultsActivity.getOnBackPressedDispatcher().m4808l();
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(665243837, i14, -1, "com.expedia.cars.shared.CarResultsActivity.openDetails.<anonymous>.<anonymous> (CarResultsActivity.kt:375)");
                    }
                    interfaceC3048a.mo12271u(1670247762);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController);
                    final C33747p c33747p = this.$navController;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.cars.shared.h0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CarResultsActivity.C140333.AnonymousClass1.invoke$lambda$1$lambda$0(c33747p, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1670251749);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                    final CarResultsActivity carResultsActivity = this.this$0;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: com.expedia.cars.shared.i0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CarResultsActivity.C140333.AnonymousClass1.invoke$lambda$3$lambda$2(carResultsActivity);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    Function0 function0 = (Function0) objMo12199O2;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1670254632);
                    boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$navController);
                    final CarResultsActivity carResultsActivity2 = this.this$0;
                    final C33747p c33747p2 = this.$navController;
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function3() { // from class: com.expedia.cars.shared.j0
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CarResultsActivity.C140333.AnonymousClass1.invoke$lambda$5$lambda$4(carResultsActivity2, c33747p2, (String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    CarDetailScreenKt.CarDetailScreen(null, function1, function0, (Function3) objMo12199O3, interfaceC3048a, 0, 1);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(651586557, i14, -1, "com.expedia.cars.shared.CarResultsActivity.openDetails.<anonymous> (CarResultsActivity.kt:372)");
                }
                C53482q.m167585a(CarsTelemetryLoggerKt.getLocalCarsLogger().m167645d(CarResultsActivity.this.getCarsLogger()), C76975c.m241308e(665243837, true, new AnonymousClass1(c33747p, CarResultsActivity.this), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openDetails$lambda$5(CarResultsActivity carResultsActivity, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        String stringExtra = carResultsActivity.getIntent().getStringExtra("carSearchPageUrl");
        if (stringExtra == null) {
            stringExtra = "";
        }
        navArgument.m100203b(stringExtra);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openDetails$lambda$6(CarResultsActivity carResultsActivity, C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127389k);
        navArgument.m100203b(Boolean.valueOf(carResultsActivity.getIntent().getBooleanExtra(CAR_DETAILS_CLOSE_BUTTON, false)));
        return Unit.f159932a;
    }

    private final void resetHandler() {
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, CarResultsActivityKt.INACTIVITY_TIME_MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runnable$lambda$0(CarResultsActivity carResultsActivity) {
        carResultsActivity.getSalesUnlocked().setSalesUnlocked(false);
        carResultsActivity.getUserInactivityTracker().updateInactivity(C4151y.m18797a(carResultsActivity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAnalytics(CarAnalytics analytics) {
        if (analytics != null) {
            this.sendAnalyticsAction.invoke(analytics);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendAnalyticsAction$lambda$13(CarResultsActivity carResultsActivity, CarAnalytics it) {
        Intrinsics.checkNotNullParameter(it, "it");
        carResultsActivity.getViewModel().getAction().invoke(new CarDetailEvents.SendAnalytics(it));
        return Unit.f159932a;
    }

    private final void setUpNavigation() {
        String stringExtra = getIntent().getStringExtra("carSearchPageUrl");
        CarParamData carParamsFromUrl = stringExtra != null ? CarParamDataKt.getCarParamsFromUrl(stringExtra, getPointOfSale().getPointOfSale()) : null;
        if (carParamsFromUrl == null) {
            finish();
        } else {
            AppThemeKt.setAppContent$default(this, null, C76975c.m241306c(1254433576, true, new C140341(stringExtra, carParamsFromUrl)), 1, null);
        }
    }

    @NotNull
    public final InterfaceC53109a<CarSuggestionAdapterViewModel> getCarSuggestionAdapterViewModel() {
        InterfaceC53109a<CarSuggestionAdapterViewModel> interfaceC53109a = this.carSuggestionAdapterViewModel;
        if (interfaceC53109a != null) {
            return interfaceC53109a;
        }
        Intrinsics.m123828w("carSuggestionAdapterViewModel");
        return null;
    }

    @NotNull
    public final CarsTelemetryLogger getCarsLogger() {
        CarsTelemetryLogger carsTelemetryLogger = this.carsLogger;
        if (carsTelemetryLogger != null) {
            return carsTelemetryLogger;
        }
        Intrinsics.m123828w("carsLogger");
        return null;
    }

    @NotNull
    public final Handler getHandler() {
        return this.handler;
    }

    @NotNull
    public final InterfaceC53109a<NavigateToMaps> getMapRouter() {
        InterfaceC53109a<NavigateToMaps> interfaceC53109a = this.mapRouter;
        if (interfaceC53109a != null) {
            return interfaceC53109a;
        }
        Intrinsics.m123828w("mapRouter");
        return null;
    }

    @NotNull
    public final C33721b0 getNavController() {
        C33721b0 c33721b0 = this.navController;
        if (c33721b0 != null) {
            return c33721b0;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final TripsNavigationEventProducer getNavEventProducer() {
        TripsNavigationEventProducer tripsNavigationEventProducer = this.navEventProducer;
        if (tripsNavigationEventProducer != null) {
            return tripsNavigationEventProducer;
        }
        Intrinsics.m123828w("navEventProducer");
        return null;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSale() {
        PointOfSaleSource pointOfSaleSource = this.pointOfSale;
        if (pointOfSaleSource != null) {
            return pointOfSaleSource;
        }
        Intrinsics.m123828w("pointOfSale");
        return null;
    }

    @NotNull
    public final Runnable getRunnable() {
        return this.runnable;
    }

    @NotNull
    public final SalesUnlocked getSalesUnlocked() {
        SalesUnlocked salesUnlocked = this.salesUnlocked;
        if (salesUnlocked != null) {
            return salesUnlocked;
        }
        Intrinsics.m123828w("salesUnlocked");
        return null;
    }

    @NotNull
    public final Function1<CarAnalytics, Unit> getSendAnalyticsAction() {
        return this.sendAnalyticsAction;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @NotNull
    public final UserInactivityTracker getUserInactivityTracker() {
        UserInactivityTracker userInactivityTracker = this.userInactivityTracker;
        if (userInactivityTracker != null) {
            return userInactivityTracker;
        }
        Intrinsics.m123828w("userInactivityTracker");
        return null;
    }

    @NotNull
    public final InterfaceC53109a<NativeCarsWebRouter> getWebViewRouter() {
        InterfaceC53109a<NativeCarsWebRouter> interfaceC53109a = this.webViewRouter;
        if (interfaceC53109a != null) {
            return interfaceC53109a;
        }
        Intrinsics.m123828w("webViewRouter");
        return null;
    }

    @Override // com.expedia.cars.shared.Hilt_CarResultsActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getCarResultsActivityViewModel();
        setUpNavigation();
        observeUserInactivity();
    }

    @Override // com.expedia.cars.shared.Hilt_CarResultsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacks(this.runnable);
        SingleTonMapView.INSTANCE.clearMemory();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        resetHandler();
    }

    public final void setCarSuggestionAdapterViewModel(@NotNull InterfaceC53109a<CarSuggestionAdapterViewModel> interfaceC53109a) {
        Intrinsics.checkNotNullParameter(interfaceC53109a, "<set-?>");
        this.carSuggestionAdapterViewModel = interfaceC53109a;
    }

    public final void setCarsLogger(@NotNull CarsTelemetryLogger carsTelemetryLogger) {
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "<set-?>");
        this.carsLogger = carsTelemetryLogger;
    }

    public final void setMapRouter(@NotNull InterfaceC53109a<NavigateToMaps> interfaceC53109a) {
        Intrinsics.checkNotNullParameter(interfaceC53109a, "<set-?>");
        this.mapRouter = interfaceC53109a;
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    public final void setNavEventProducer(@NotNull TripsNavigationEventProducer tripsNavigationEventProducer) {
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "<set-?>");
        this.navEventProducer = tripsNavigationEventProducer;
    }

    public final void setPointOfSale(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "<set-?>");
        this.pointOfSale = pointOfSaleSource;
    }

    public final void setSalesUnlocked(@NotNull SalesUnlocked salesUnlocked) {
        Intrinsics.checkNotNullParameter(salesUnlocked, "<set-?>");
        this.salesUnlocked = salesUnlocked;
    }

    public final void setSendAnalyticsAction(@NotNull Function1<? super CarAnalytics, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.sendAnalyticsAction = function1;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final void setUserInactivityTracker(@NotNull UserInactivityTracker userInactivityTracker) {
        Intrinsics.checkNotNullParameter(userInactivityTracker, "<set-?>");
        this.userInactivityTracker = userInactivityTracker;
    }

    public final void setWebViewRouter(@NotNull InterfaceC53109a<NativeCarsWebRouter> interfaceC53109a) {
        Intrinsics.checkNotNullParameter(interfaceC53109a, "<set-?>");
        this.webViewRouter = interfaceC53109a;
    }
}

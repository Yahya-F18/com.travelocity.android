package com.expedia.bookings.packages.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.deeplink.DeeplinkRenderStrategy;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.deeplink.PackageSearchProduct;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.packages.dependency.PackagesNavigationProvider;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.C14424R;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProvider;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.legacy.utils.PackagesDataUtil;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.packages.shared.PackageMultiItemSessionInitializer;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.util.Optional;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.google.gson.JsonSyntaxException;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import kotlin.C33720b;
import kotlin.C33747p;
import kotlin.C33755x;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.Deprecated;
import kotlin.Function0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tp3.C73923a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: PackageActivityV2.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u0000 r2\u00020\u00012\u00020\u0002:\u0001rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J'\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u001eH\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-H\u0014¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b1\u00102J\u0019\u00108\u001a\u0002052\b\u00104\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b6\u00107J\u000f\u0010:\u001a\u00020\u0005H\u0001¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010;\u001a\u00020\u0005H\u0017¢\u0006\u0004\b;\u0010\u0004J\u000f\u0010<\u001a\u00020\u0005H\u0014¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0005H\u0014¢\u0006\u0004\b@\u0010\u0004R.\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001e0A8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bH\u0010\u0004\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010_R\u0018\u0010f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010_R+\u0010j\u001a\u00020\u001e2\u0006\u0010g\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010 \"\u0004\bk\u0010lR\u001a\u0010n\u001a\u00020m8AX\u0080\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q¨\u0006u²\u0006\f\u0010t\u001a\u00020s8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/packages/activity/PackageActivityV2;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProvider;", "<init>", "()V", "", "initializeNavigation", "Li7/p;", "navController", "Li7/x;", "navGraph", "Landroid/view/View;", "navHostView", "setupFlightsNavigationWithSessionData", "(Li7/p;Li7/x;Landroid/view/View;)V", "setupImmediateNavigation", "", "packageSearchParamsJson", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "parsePackageDeepLink", "(Ljava/lang/String;)Lcom/expedia/bookings/deeplink/PackageDeepLink;", "handleSessionIDResponseSubject", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "sessionData", "processSessionData", "(Lcom/expedia/bookings/data/packages/MultiItemSessionData;)V", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "sessionInfo", "navigateBasedOnPackageType", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "", "onBackPressedForLastFragmentInStack", "()Z", "view", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "applyFadeAnimation", "(Landroid/view/View;J)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isVisible", "CenteredLoader", "(ZLandroidx/compose/runtime/a;I)V", "Landroid/content/Intent;", CancelUrlParams.intent, "onNewIntent", "(Landroid/content/Intent;)V", "setupNavigationController$project_travelocityRelease", "(Li7/p;)V", "setupNavigationController", "deeplinkRenderStrategy", "", "determineStartDestination$project_travelocityRelease", "(Ljava/lang/String;)I", "determineStartDestination", "handleDeeplinkPackageSearchParams$project_travelocityRelease", "handleDeeplinkPackageSearchParams", "onBackPressed", "onPause", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "onDestroy", "Lvt3/b;", "floatingLoader", "Lvt3/b;", "getFloatingLoader", "()Lvt3/b;", "setFloatingLoader", "(Lvt3/b;)V", "getFloatingLoader$annotations", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "getPkgSharedViewModel", "()Lcom/expedia/packages/shared/PackagesSharedViewModel;", "setPkgSharedViewModel", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packageNavSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getPackageNavSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "setPackageNavSource", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "selectedHotelId", "Ljava/lang/String;", "Lcom/expedia/bookings/deeplink/PackageSearchProduct;", "packageSearchProduct", "Lcom/expedia/bookings/deeplink/PackageSearchProduct;", FlightsConstants.LEG_NUMBER, "I", UrlParamsAndKeys.jcidParam, "priceToken", "<set-?>", "isLoaderVisible$delegate", "Ln0/i1;", "isLoaderVisible", "setLoaderVisible", "(Z)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable$project_travelocityRelease", "()Lxs3/b;", "Companion", "", "alpha", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackageActivityV2 extends AbstractAppCompatActivity implements FlightsNavigationSourceProvider {

    @NotNull
    public static final String EXTRA_DEEPLINK_RENDER_STRATEGY = "EXTRA_DEEPLINK_RENDER_STRATEGY";
    private static final long FADE_ANIMATION_DURATION = 200;
    public C78332b<Boolean> floatingLoader;
    private String journeysContinuationId;
    private int legNumber;
    public PackagesNavigationSource packageNavSource;
    private PackageSearchProduct packageSearchProduct;
    public PackagesSharedViewModel pkgSharedViewModel;
    private String priceToken;
    private String selectedHotelId;
    public FlightViewModelFactory viewModelFactory;
    public static final int $stable = 8;

    /* renamed from: isLoaderVisible$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 isLoaderVisible = C53513x2.m167685f(Boolean.TRUE, null, 2, null);

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* JADX INFO: Access modifiers changed from: private */
    public static final float CenteredLoader$lambda$0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CenteredLoader$lambda$1(PackageActivityV2 packageActivityV2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packageActivityV2.CenteredLoader(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void applyFadeAnimation(View view, long duration) {
        view.setAlpha(0.0f);
        view.animate().alpha(1.0f).setDuration(duration).start();
    }

    public static /* synthetic */ void applyFadeAnimation$default(PackageActivityV2 packageActivityV2, View view, long j14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            j14 = 200;
        }
        packageActivityV2.applyFadeAnimation(view, j14);
    }

    private final void handleSessionIDResponseSubject() {
        InterfaceC83962c interfaceC83962cSubscribe = getPkgSharedViewModel().getMultiItemSessionInitializer().getSessionIdResponseSubject().distinctUntilChanged().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.handleSessionIDResponseSubject.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(MultiItemSessionData multiItemSessionData) {
                return (multiItemSessionData == null || multiItemSessionData.isDefault()) ? false : true;
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.handleSessionIDResponseSubject.2
            @Override // zs3.InterfaceC88517g
            public final void accept(MultiItemSessionData multiItemSessionData) {
                PackageActivityV2 packageActivityV2 = PackageActivityV2.this;
                Intrinsics.m123812g(multiItemSessionData);
                packageActivityV2.processSessionData(multiItemSessionData);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void initializeNavigation() throws JsonSyntaxException {
        C33747p c33747pM100019a = C33720b.m100019a(this, C9869R.id.pkg_nav_host_fragment);
        FlightsNavigationSource navigationSource = getNavigationSource();
        Intrinsics.m123813h(navigationSource, "null cannot be cast to non-null type com.expedia.packages.shared.PackagesNavigationSource");
        setPackageNavSource((PackagesNavigationSource) navigationSource);
        if (getPkgSharedViewModel().isPackagesFlightDetailsLinkTnlEnabled()) {
            new C4095g1(this, getViewModelFactory()).m18687a(FlightDetailSideSheetViewModel.class);
        }
        setupNavigationController$project_travelocityRelease(c33747pM100019a);
        handleDeeplinkPackageSearchParams$project_travelocityRelease();
        handleSessionIDResponseSubject();
    }

    private final void navigateBasedOnPackageType(MultiItemSessionInfo sessionInfo) {
        String packageType = sessionInfo.getPackageType();
        if (PackageSearchParams.INSTANCE.getHotelResultsPackageTypes().contains(packageType)) {
            if (this.packageSearchProduct == PackageSearchProduct.AIR || this.journeysContinuationId != null) {
                getPackageNavSource().searchAndNavigateToFlightResults(sessionInfo.getSessionId(), this.legNumber, this.journeysContinuationId, this.priceToken);
            } else {
                getPackageNavSource().searchAndNavigateToHotelResults(this.selectedHotelId);
                this.selectedHotelId = null;
            }
        } else if (Intrinsics.m123810e(packageType, WebViewConstants.FLIGHT_CAR) || Intrinsics.m123810e(packageType, PackageSearchParams.PackageType.FLIGHT_CAR.getPackageIdentifier())) {
            getPackageNavSource().searchAndNavigateToFlightResults(sessionInfo.getSessionId(), this.legNumber, this.journeysContinuationId, this.priceToken);
        }
        this.packageSearchProduct = null;
        this.journeysContinuationId = null;
        this.priceToken = null;
        this.legNumber = 0;
    }

    private final boolean onBackPressedForLastFragmentInStack() {
        InterfaceC4149x interfaceC4149x = getSupportFragmentManager().m18090D0().get(0).getChildFragmentManager().m18090D0().get(0);
        FragmentBackPress fragmentBackPress = interfaceC4149x instanceof FragmentBackPress ? (FragmentBackPress) interfaceC4149x : null;
        return fragmentBackPress != null && fragmentBackPress.onBackPressed();
    }

    private final PackageDeepLink parsePackageDeepLink(String packageSearchParamsJson) throws JsonSyntaxException {
        Object objM53907m = PackagesDataUtil.INSTANCE.generateGsonForDeepLink().m53907m(packageSearchParamsJson, new C73923a<PackageDeepLink>() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2$parsePackageDeepLink$deepLinkType$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objM53907m, "fromJson(...)");
        return (PackageDeepLink) objM53907m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processSessionData(MultiItemSessionData sessionData) {
        MultiItemSessionInfo sessionInfo = sessionData.getSessionInfo();
        if (sessionInfo != null && !sessionData.getSkipRouting()) {
            navigateBasedOnPackageType(sessionInfo);
        }
        if (sessionData.getErrorData() != null) {
            getPackageNavSource().navigateToErrorScreenFromDeeplink();
        }
    }

    private final void setupFlightsNavigationWithSessionData(final C33747p navController, final C33755x navGraph, final View navHostView) {
        InterfaceC83962c interfaceC83962cSubscribe = getPkgSharedViewModel().getInitiateSessionResultSubscription().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.setupFlightsNavigationWithSessionData.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Optional<MultiItemSessionData> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getValue() == null) {
                    return false;
                }
                MultiItemSessionData value = it.getValue();
                Intrinsics.m123812g(value);
                return !value.isDefault();
            }
        }).take(1L).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.setupFlightsNavigationWithSessionData.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<MultiItemSessionData> sessionData) {
                Intrinsics.checkNotNullParameter(sessionData, "sessionData");
                Bundle bundle = new Bundle();
                Bundle extras = PackageActivityV2.this.getIntent().getExtras();
                if (extras != null) {
                    bundle.putAll(extras);
                }
                PackageActivityV2.this.setLoaderVisible(false);
                PackageActivityV2.applyFadeAnimation$default(PackageActivityV2.this, navHostView, 0L, 2, null);
                navController.m100307x0(navGraph, bundle);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void setupImmediateNavigation(C33747p navController, C33755x navGraph, View navHostView) {
        setLoaderVisible(false);
        applyFadeAnimation$default(this, navHostView, 0L, 2, null);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        navController.m100307x0(navGraph, extras);
    }

    public final void CenteredLoader(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1516131702);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1516131702, i15, -1, "com.expedia.bookings.packages.activity.PackageActivityV2.CenteredLoader (PackageActivityV2.kt:95)");
            }
            final InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(z14 ? 1.0f : 0.0f, null, 0.0f, null, null, interfaceC3048aMo12172C, 0, 30);
            Function0.m31514c(C76975c.m241308e(-18213407, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.CenteredLoader.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    EGDSColorTheme c21572cM63419a;
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-18213407, i16, -1, "com.expedia.bookings.packages.activity.PackageActivityV2.CenteredLoader.<anonymous> (PackageActivityV2.kt:99)");
                    }
                    if (C2654u.m10476a(interfaceC3048a2, 0)) {
                        interfaceC3048a2.mo12271u(-1939209793);
                        c21572cM63419a = C21571b.m63344a(interfaceC3048a2, 0);
                    } else {
                        interfaceC3048a2.mo12271u(-1939209056);
                        c21572cM63419a = C21584o.m63419a(interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    EGDSColorTheme c21572c = c21572cM63419a;
                    final boolean z15 = z14;
                    final InterfaceC53426d3<Float> interfaceC53426d3 = interfaceC53426d3M240890d;
                    C24469a.m72288b(c21572c, null, false, C76975c.m241308e(564885640, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.CenteredLoader.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(564885640, i17, -1, "com.expedia.bookings.packages.activity.PackageActivityV2.CenteredLoader.<anonymous>.<anonymous> (PackageActivityV2.kt:102)");
                            }
                            C18422e0.m45865a(null, null, z15 || PackageActivityV2.CenteredLoader$lambda$0(interfaceC53426d3) > 0.0f, null, interfaceC3048a3, 0, 11);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.packages.activity.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageActivityV2.CenteredLoader$lambda$1(this.f48933d, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final int determineStartDestination$project_travelocityRelease(String deeplinkRenderStrategy) {
        String stringExtra;
        if (!Intrinsics.m123810e(deeplinkRenderStrategy, DeeplinkRenderStrategy.SKIP_SEARCH.getValue())) {
            return C9869R.id.packagesSearchFragment;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS)) == null) {
            return C9869R.id.packagesSearchFragment;
        }
        String packageType = parsePackageDeepLink(stringExtra).getPackageType();
        if (!Intrinsics.m123810e(packageType, WebViewConstants.FLIGHT_CAR) && !Intrinsics.m123810e(packageType, PackageSearchParams.PackageType.FLIGHT_CAR.getPackageIdentifier())) {
            return PackageSearchParams.INSTANCE.getHotelResultsPackageTypes().contains(packageType) ? C9869R.id.packageHotelResultsFragment : C9869R.id.packagesSearchFragment;
        }
        getIntent().putExtra(FlightsConstants.LEG_NUMBER, 0);
        return C14424R.id.flights_module_navigation;
    }

    @NotNull
    /* renamed from: getCompositeDisposable$project_travelocityRelease, reason: from getter */
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<Boolean> getFloatingLoader() {
        C78332b<Boolean> c78332b = this.floatingLoader;
        if (c78332b != null) {
            return c78332b;
        }
        Intrinsics.m123828w("floatingLoader");
        return null;
    }

    @NotNull
    public final PackagesNavigationSource getPackageNavSource() {
        PackagesNavigationSource packagesNavigationSource = this.packageNavSource;
        if (packagesNavigationSource != null) {
            return packagesNavigationSource;
        }
        Intrinsics.m123828w("packageNavSource");
        return null;
    }

    @NotNull
    public final PackagesSharedViewModel getPkgSharedViewModel() {
        PackagesSharedViewModel packagesSharedViewModel = this.pkgSharedViewModel;
        if (packagesSharedViewModel != null) {
            return packagesSharedViewModel;
        }
        Intrinsics.m123828w("pkgSharedViewModel");
        return null;
    }

    @NotNull
    public final FlightViewModelFactory getViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.viewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    public final void handleDeeplinkPackageSearchParams$project_travelocityRelease() throws JsonSyntaxException {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS)) == null) {
            return;
        }
        PackageDeepLink packageDeepLink = parsePackageDeepLink(stringExtra);
        PackageSearchParams packageSearch = PackagesSearchParamsHistoryUtil.INSTANCE.toPackageSearch(packageDeepLink);
        if (packageDeepLink.getMultiItemPriceToken() != null && packageDeepLink.getJourneysContinuationId() == null) {
            getPackageNavSource().navigateFromPackageSearchToPackageDetails(packageSearch, packageDeepLink);
            return;
        }
        if (getPkgSharedViewModel().isPackagesNativeDeepLinkEnabled()) {
            this.priceToken = packageDeepLink.getMultiItemPriceToken();
            this.legNumber = packageDeepLink.getLegNumber();
            this.journeysContinuationId = packageDeepLink.getJourneysContinuationId();
            this.packageSearchProduct = packageDeepLink.getSearchProduct();
        }
        this.selectedHotelId = packageDeepLink.getHotelId();
        PackageMultiItemSessionInitializer.initiateSearchSession$default(getPkgSharedViewModel().getMultiItemSessionInitializer(), packageSearch, false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isLoaderVisible() {
        return ((Boolean) this.isLoaderVisible.getValue()).booleanValue();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onBackPressed() {
        if (onBackPressedForLastFragmentInStack()) {
            super.onBackPressed();
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws JsonSyntaxException {
        super.onCreate(null);
        setContentView(C9869R.layout.package_new_activity);
        if (!getPkgSharedViewModel().isSharedUIUdpEnabled()) {
            C10637Ui.showTransparentStatusBar(this);
        }
        ((ComposeView) findViewById(C9869R.id.loader_compose_view)).setContent(C76975c.m241306c(330383110, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.packages.activity.PackageActivityV2.onCreate.1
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
                    C3049b.m12472S(330383110, i14, -1, "com.expedia.bookings.packages.activity.PackageActivityV2.onCreate.<anonymous> (PackageActivityV2.kt:88)");
                }
                PackageActivityV2 packageActivityV2 = PackageActivityV2.this;
                packageActivityV2.CenteredLoader(packageActivityV2.isLoaderVisible(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        initializeNavigation();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.compositeDisposable.dispose();
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        setIntent(intent);
        super.onNewIntent(intent);
        handleDeeplinkPackageSearchParams$project_travelocityRelease();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            return;
        }
        C10637Ui.hideKeyboard(this);
    }

    public final void setFloatingLoader(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.floatingLoader = c78332b;
    }

    public final void setLoaderVisible(boolean z14) {
        this.isLoaderVisible.setValue(Boolean.valueOf(z14));
    }

    public final void setPackageNavSource(@NotNull PackagesNavigationSource packagesNavigationSource) {
        Intrinsics.checkNotNullParameter(packagesNavigationSource, "<set-?>");
        this.packageNavSource = packagesNavigationSource;
    }

    public final void setPkgSharedViewModel(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "<set-?>");
        this.pkgSharedViewModel = packagesSharedViewModel;
    }

    public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.viewModelFactory = flightViewModelFactory;
    }

    public final void setupNavigationController$project_travelocityRelease(@NotNull C33747p navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        String stringExtra = getIntent().getStringExtra(EXTRA_DEEPLINK_RENDER_STRATEGY);
        C33755x c33755xM100046b = navController.m100260G().m100046b(C9869R.navigation.package_navigation_controller);
        View viewFindViewById = findViewById(C9869R.id.pkg_nav_host_fragment);
        int iDetermineStartDestination$project_travelocityRelease = determineStartDestination$project_travelocityRelease(stringExtra);
        c33755xM100046b.m100418V(iDetermineStartDestination$project_travelocityRelease);
        if (iDetermineStartDestination$project_travelocityRelease == C14424R.id.flights_module_navigation) {
            Intrinsics.m123812g(viewFindViewById);
            setupFlightsNavigationWithSessionData(navController, c33755xM100046b, viewFindViewById);
        } else {
            Intrinsics.m123812g(viewFindViewById);
            setupImmediateNavigation(navController, c33755xM100046b, viewFindViewById);
        }
    }

    @Override // com.expedia.bookings.androidcommon.navigation.NavigationSourceProvider
    @NotNull
    public FlightsNavigationSource getNavigationSource() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new PackagesNavigationProvider(applicationContext, C33720b.m100019a(this, C9869R.id.pkg_nav_host_fragment), getPkgSharedViewModel(), getFloatingLoader());
    }

    public static /* synthetic */ void getFloatingLoader$annotations() {
    }
}

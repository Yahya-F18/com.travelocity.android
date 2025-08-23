package com.expedia.packages.hotels.results;

import androidx.view.C4089e1;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSelectedData;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import gc2.ProductActionParamFragment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ShoppingSearchCriteriaInput;
import md0.rd2;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import zs3.InterfaceC88517g;

/* compiled from: PackagesHotelResultsFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002BQ\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012$\b\u0001\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010*\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0014H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b.\u0010!J\u0011\u0010/\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0014H\u0014¢\u0006\u0004\b1\u0010-J\u000f\u00102\u001a\u00020(H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00104R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00105R0\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00106R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u00109R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u0017\u0010<\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R,\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001f0A0@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00170@8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020H0@8\u0006¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010ER\u001d\u0010N\u001a\u0004\u0018\u00010\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u00100¨\u0006O"}, m122960d2 = {"Lcom/expedia/packages/hotels/results/PackagesHotelResultsFragmentViewModelImpl;", "Lcom/expedia/packages/common/BaseViewModel;", "Lcom/expedia/packages/hotels/results/PackagesHotelResultsFragmentViewModel;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", "extensionsData", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packagesNavSource", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packagesErrorDetails", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Ljava/util/Map;Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/packages/statemanagers/PackagesErrorDetails;)V", "extension", "", "setPackagesErrorScreenExtensions", "(Ljava/util/Map;)V", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "sessionInfo", "onSessionSuccess", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "error", "showErrorScreen", "(Lcom/expedia/bookings/data/packages/PackagesErrorData;)V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "provideHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lmd0/ge3;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "updateFilterCriteria", "(Lmd0/ge3;)V", "Lgc2/f;", "data", "", "isInBoundFlight", "defaultChangeFlightAction", "(Lgc2/f;Z)V", "passAndUpdateHotelSessionInfo", "()V", "getHotelSearchParams", "getMultiItemSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "onCleared", "shouldShowPackagesNewLoading", "()Z", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Ljava/util/Map;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getPackagesNavSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/a;", "Lkotlin/Pair;", "resultsReceived", "Lvt3/a;", "getResultsReceived", "()Lvt3/a;", "sessionInfoSubject", "getSessionInfoSubject", "Lcom/expedia/bookings/data/hotels/HotelSelectedData;", "hotelSelectedSubject", "getHotelSelectedSubject", "cachedPackageSession$delegate", "Lkotlin/Lazy;", "getCachedPackageSession", "cachedPackageSession", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public class PackagesHotelResultsFragmentViewModelImpl extends BaseViewModel implements PackagesHotelResultsFragmentViewModel {
    public static final int $stable = 8;

    /* renamed from: cachedPackageSession$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedPackageSession;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final Map<Component, Map<String, Object>> extensionsData;

    @NotNull
    private final C78331a<HotelSelectedData> hotelSelectedSubject;

    @NotNull
    private final PackagesErrorDetails packagesErrorDetails;

    @NotNull
    private final PackagesNavigationSource packagesNavSource;

    @NotNull
    private final PackagesSharedViewModel pkgSharedViewModel;

    @NotNull
    private final C78331a<Pair<MultiItemSessionInfo, HotelSearchParams>> resultsReceived;

    @NotNull
    private final C78331a<MultiItemSessionInfo> sessionInfoSubject;

    public PackagesHotelResultsFragmentViewModelImpl(@NotNull PackagesSharedViewModel pkgSharedViewModel, @NotNull CalendarRules calendarRules, @NotNull Map<Component, Map<String, Object>> extensionsData, @NotNull PackagesNavigationSource packagesNavSource, @NotNull PackagesErrorDetails packagesErrorDetails) {
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(extensionsData, "extensionsData");
        Intrinsics.checkNotNullParameter(packagesNavSource, "packagesNavSource");
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "packagesErrorDetails");
        this.pkgSharedViewModel = pkgSharedViewModel;
        this.calendarRules = calendarRules;
        this.extensionsData = extensionsData;
        this.packagesNavSource = packagesNavSource;
        this.packagesErrorDetails = packagesErrorDetails;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78331a<Pair<MultiItemSessionInfo, HotelSearchParams>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.resultsReceived = c78331aM246046c;
        C78331a<MultiItemSessionInfo> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.sessionInfoSubject = c78331aM246046c2;
        C78331a<HotelSelectedData> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.hotelSelectedSubject = c78331aM246046c3;
        this.cachedPackageSession = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.packages.hotels.results.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesHotelResultsFragmentViewModelImpl.cachedPackageSession_delegate$lambda$0(this.f53493d);
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = pkgSharedViewModel.getMultiItemSessionInitializer().getSessionIdResponseSubject().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(MultiItemSessionData multiItemSessionData) {
                if (multiItemSessionData.getErrorData() != null) {
                    PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl = PackagesHotelResultsFragmentViewModelImpl.this;
                    PackagesErrorData errorData = multiItemSessionData.getErrorData();
                    Intrinsics.m123813h(errorData, "null cannot be cast to non-null type com.expedia.bookings.data.packages.PackagesErrorData");
                    packagesHotelResultsFragmentViewModelImpl.setPackagesErrorScreenExtensions(errorData.getExtensions());
                    PackagesHotelResultsFragmentViewModelImpl.this.showErrorScreen(multiItemSessionData.getErrorData());
                    return;
                }
                if (multiItemSessionData.isDefault()) {
                    return;
                }
                MultiItemSessionInfo sessionInfo = multiItemSessionData.getSessionInfo();
                String sessionId = sessionInfo != null ? sessionInfo.getSessionId() : null;
                if (sessionId == null || sessionId.length() == 0) {
                    PackagesHotelResultsFragmentViewModelImpl.this.setPackagesErrorScreenExtensions(C41077t.m123590j());
                    PackagesHotelResultsFragmentViewModelImpl.this.showErrorScreen(multiItemSessionData.getErrorData());
                } else {
                    MultiItemSessionInfo sessionInfo2 = multiItemSessionData.getSessionInfo();
                    if (sessionInfo2 != null) {
                        PackagesHotelResultsFragmentViewModelImpl.this.onSessionSuccess(sessionInfo2);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78331aM246046c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(MultiItemSessionInfo multiItemSessionInfo) {
                PackagesSharedViewModel packagesSharedViewModel = PackagesHotelResultsFragmentViewModelImpl.this.pkgSharedViewModel;
                Intrinsics.m123812g(multiItemSessionInfo);
                packagesSharedViewModel.setSession(multiItemSessionInfo, PkgScreen.HSR, true);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe3 = c78331aM246046c3.subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModelImpl.3
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelSelectedData hotelSelectedData) {
                MultiItemSessionInfo cachedPackageSession;
                if (PackagesHotelResultsFragmentViewModelImpl.this.pkgSharedViewModel.isPackageUDPBackButtonEnabled() && (cachedPackageSession = PackagesHotelResultsFragmentViewModelImpl.this.getCachedPackageSession()) != null) {
                    PackagesHotelResultsFragmentViewModelImpl.this.pkgSharedViewModel.setSession(cachedPackageSession, PkgScreen.HSR, true);
                }
                PackagesHotelResultsFragmentViewModelImpl.this.getPackagesNavSource().navigateToHotelDetails(hotelSelectedData.getHotelId(), hotelSelectedData.getHotelName(), hotelSelectedData.getFeeType(), hotelSelectedData.getTrackingInfo(), hotelSelectedData.getSearchOfferData());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiItemSessionInfo cachedPackageSession_delegate$lambda$0(PackagesHotelResultsFragmentViewModelImpl packagesHotelResultsFragmentViewModelImpl) {
        return packagesHotelResultsFragmentViewModelImpl.sessionInfoSubject.m246049e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MultiItemSessionInfo getCachedPackageSession() {
        return (MultiItemSessionInfo) this.cachedPackageSession.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSessionSuccess(MultiItemSessionInfo sessionInfo) {
        this.sessionInfoSubject.onNext(sessionInfo);
        getResultsReceived().onNext(new Pair<>(sessionInfo, provideHotelSearchParams()));
        this.pkgSharedViewModel.getSearchHandler().getSearchSuccessful().onNext(Boolean.TRUE);
    }

    private final HotelSearchParams provideHotelSearchParams() {
        return this.pkgSharedViewModel.getPackageSearchParams().convertToHotelSearchParams(this.calendarRules.getMaxDuration(), this.calendarRules.getMaxRangeFromToday());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPackagesErrorScreenExtensions(Map<String, ? extends Object> extension) {
        this.extensionsData.put(Component.PackagesErrorScreen.INSTANCE, extension);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorScreen(PackagesErrorData error) {
        PackagesErrorDetails.DefaultImpls.setErrorData$default(this.packagesErrorDetails, PkgScreen.HSR, null, null, error, 6, null);
        this.packagesNavSource.navigateFromHotelResultsToErrorScreen();
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    public void defaultChangeFlightAction(@NotNull ProductActionParamFragment data, boolean isInBoundFlight) {
        String priceToken;
        String action;
        rd2 rd2VarM156730a;
        Intrinsics.checkNotNullParameter(data, "data");
        String misId = data.getMisId();
        if (misId == null || (priceToken = data.getPriceToken()) == null || (action = data.getAction()) == null || (rd2VarM156730a = rd2.INSTANCE.m156730a(action)) == null) {
            return;
        }
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16536x83aaa7c9(null, this, data, misId, priceToken, rd2VarM156730a, this, isInBoundFlight, priceToken), 3, null));
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    @NotNull
    public HotelSearchParams getHotelSearchParams() {
        return provideHotelSearchParams();
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    @NotNull
    public final C78331a<HotelSelectedData> getHotelSelectedSubject() {
        return this.hotelSelectedSubject;
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    public MultiItemSessionInfo getMultiItemSessionInfo() {
        return this.pkgSharedViewModel.getSession(PkgScreen.HSR);
    }

    @NotNull
    public final PackagesNavigationSource getPackagesNavSource() {
        return this.packagesNavSource;
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    @NotNull
    public C78331a<Pair<MultiItemSessionInfo, HotelSearchParams>> getResultsReceived() {
        return this.resultsReceived;
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    @NotNull
    public final C78331a<MultiItemSessionInfo> getSessionInfoSubject() {
        return this.sessionInfoSubject;
    }

    @Override // com.expedia.packages.common.BaseViewModel, androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    public void passAndUpdateHotelSessionInfo() {
        if (this.pkgSharedViewModel.getChangeHotelSessionInfo() != null) {
            MultiItemSessionInfo changeHotelSessionInfo = this.pkgSharedViewModel.getChangeHotelSessionInfo();
            Intrinsics.m123813h(changeHotelSessionInfo, "null cannot be cast to non-null type com.expedia.bookings.data.packages.MultiItemSessionInfo");
            onSessionSuccess(changeHotelSessionInfo);
            this.pkgSharedViewModel.setChangeHotelSessionInfo(null);
        }
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    public boolean shouldShowPackagesNewLoading() {
        return this.pkgSharedViewModel.getPackageLoadingScreenTracker().hasNotSeen(PkgLoadingScreen.HSR);
    }

    @Override // com.expedia.packages.hotels.results.PackagesHotelResultsFragmentViewModel
    public void updateFilterCriteria(ShoppingSearchCriteriaInput packageSearchParams) {
        this.pkgSharedViewModel.getPackageSearchParams().setFilterCriteria(packageSearchParams);
    }
}

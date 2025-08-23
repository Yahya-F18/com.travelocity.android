package com.expedia.packages.network.initiate;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.utils.PackageSearchParamsUtilsKt;
import eg.MultiItemShoppingMutation;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p755xw.MishopUIEmptyStateError;
import p813zj.ShoppingContext;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: PackagesSessionInitiateRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0013J#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0&8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*¨\u0006-"}, m122960d2 = {"Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepositoryImpl;", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateRepository;", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;", "networkDataSource", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionsService", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "psrTelemetryLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lws3/q;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "initiateSessionNetworkDataSource", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)Lws3/q;", "", "", Navigation.NAV_IS_DEST_KEY, "packageIdentifier", "", "generateSuggestionServiceCall", "(Ljava/lang/String;ZLjava/lang/String;)V", "initiateSession", "Lws3/x;", "", "Lcom/expedia/bookings/data/SuggestionV4;", "generateSuggestionServiceCallback", "(Z)Lws3/x;", "Lcom/expedia/packages/network/initiate/PackagesSessionInitiateNetworkDataSource;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lvt3/b;", "destinationSuggestionObservable", "Lvt3/b;", "getDestinationSuggestionObservable", "()Lvt3/b;", "originSuggestionObservable", "getOriginSuggestionObservable", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSessionInitiateRepositoryImpl implements PackagesSessionInitiateRepository {
    public static final int $stable = 8;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final C78332b<SuggestionV4> destinationSuggestionObservable;

    @NotNull
    private final PackagesSessionInitiateNetworkDataSource networkDataSource;

    @NotNull
    private final C78332b<SuggestionV4> originSuggestionObservable;

    @NotNull
    private final PSRTelemetryLogger psrTelemetryLogger;

    @NotNull
    private final ISuggestionV4Services suggestionsService;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PackagesSessionInitiateRepositoryImpl(@NotNull PackagesSessionInitiateNetworkDataSource networkDataSource, @NotNull CalendarRules calendarRules, @NotNull ISuggestionV4Services suggestionsService, @NotNull PSRTelemetryLogger psrTelemetryLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(suggestionsService, "suggestionsService");
        Intrinsics.checkNotNullParameter(psrTelemetryLogger, "psrTelemetryLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.networkDataSource = networkDataSource;
        this.calendarRules = calendarRules;
        this.suggestionsService = suggestionsService;
        this.psrTelemetryLogger = psrTelemetryLogger;
        this.tnLEvaluator = tnLEvaluator;
        C78332b<SuggestionV4> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.destinationSuggestionObservable = c78332bM246056c;
        C78332b<SuggestionV4> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.originSuggestionObservable = c78332bM246056c2;
    }

    private final void generateSuggestionServiceCall(String packageSearchParams, boolean isDest, String packageIdentifier) {
        this.suggestionsService.suggestPackagesV4(packageSearchParams, isDest, generateSuggestionServiceCallback(isDest), packageIdentifier);
    }

    public static /* synthetic */ void generateSuggestionServiceCall$default(PackagesSessionInitiateRepositoryImpl packagesSessionInitiateRepositoryImpl, String str, boolean z14, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = "FH";
        }
        packagesSessionInitiateRepositoryImpl.generateSuggestionServiceCall(str, z14, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC80849q<MultiItemSessionData> initiateSessionNetworkDataSource(final PackageSearchParams packageSearchParams) {
        AbstractC80849q map = this.networkDataSource.initiateSession(PackageSearchParamsUtilsKt.multiItemSearchContextInput(packageSearchParams, this.calendarRules, this.psrTelemetryLogger, this.tnLEvaluator)).map(new InterfaceC88525o() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.initiateSessionNetworkDataSource.1
            @Override // zs3.InterfaceC88525o
            public final MultiItemSessionData apply(EGResult<? extends Pair<MultiItemShoppingMutation.Data, ? extends Map<String, ? extends Object>>> it) {
                String id4;
                MultiItemShoppingMutation.Action aVarM73292a;
                MultiItemShoppingMutation.ShoppingContext iVarM73283a;
                ShoppingContext shoppingContextM73295a;
                ShoppingContext.MultiItem multiItem;
                String rawValue;
                MultiItemShoppingMutation.Action aVarM73292a2;
                MultiItemShoppingMutation.ShoppingContext iVarM73283a2;
                ShoppingContext shoppingContextM73295a2;
                ShoppingContext.MultiItem multiItem2;
                ak2 packageType;
                MishopUIEmptyStateError mishopUIEmptyStateErrorM73285a;
                MultiItemShoppingMutation.Data dVarM122970e;
                MultiItemShoppingMutation.MultiItemShopping fVarM73287a;
                MultiItemShoppingMutation.Initiate eVarM73291a;
                MultiItemShoppingMutation.Data dVarM122970e2;
                MultiItemShoppingMutation.MultiItemShopping fVarM73287a2;
                MultiItemShoppingMutation.Initiate eVarM73291a2;
                Intrinsics.checkNotNullParameter(it, "it");
                Pair<MultiItemShoppingMutation.Data, ? extends Map<String, ? extends Object>> data = it.getData();
                PackagesErrorData packageErrorData = null;
                MultiItemShoppingMutation.OnMultiItemSearchContextErrorResponse hVarM73289b = (data == null || (dVarM122970e2 = data.m122970e()) == null || (fVarM73287a2 = dVarM122970e2.getMultiItemShopping()) == null || (eVarM73291a2 = fVarM73287a2.getInitiate()) == null) ? null : eVarM73291a2.getOnMultiItemSearchContextErrorResponse();
                Pair<MultiItemShoppingMutation.Data, ? extends Map<String, ? extends Object>> data2 = it.getData();
                MultiItemShoppingMutation.OnMultiItemSearchContextCreatedResponse gVarM73288a = (data2 == null || (dVarM122970e = data2.m122970e()) == null || (fVarM73287a = dVarM122970e.getMultiItemShopping()) == null || (eVarM73291a = fVarM73287a.getInitiate()) == null) ? null : eVarM73291a.getOnMultiItemSearchContextCreatedResponse();
                String misID = packageSearchParams.getMisID();
                if (misID == null || misID.length() == 0) {
                    id4 = (gVarM73288a == null || (aVarM73292a = gVarM73288a.getAction()) == null || (iVarM73283a = aVarM73292a.getShoppingContext()) == null || (shoppingContextM73295a = iVarM73283a.getShoppingContext()) == null || (multiItem = shoppingContextM73295a.getMultiItem()) == null) ? null : multiItem.getId();
                    if (id4 == null) {
                        id4 = "";
                    }
                } else {
                    id4 = packageSearchParams.getMisID();
                }
                if (hVarM73289b != null) {
                    MultiItemShoppingMutation.Content cVarM73293a = hVarM73289b.getContent();
                    if (cVarM73293a != null && (mishopUIEmptyStateErrorM73285a = cVarM73293a.getMishopUIEmptyStateError()) != null) {
                        PackagesGraphQLExtensions packagesGraphQLExtensions = PackagesGraphQLExtensions.INSTANCE;
                        Pair<MultiItemShoppingMutation.Data, ? extends Map<String, ? extends Object>> data3 = it.getData();
                        Intrinsics.m123813h(data3, "null cannot be cast to non-null type kotlin.Pair<com.bex.graphqlmodels.legacy.spinner.packages.MultiItemShoppingMutation.Data?, kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
                        packageErrorData = packagesGraphQLExtensions.toPackageErrorData(mishopUIEmptyStateErrorM73285a, data3.m122971f(), "");
                    }
                    return new MultiItemSessionData(null, null, packageErrorData, null, false, null, null, Constants.SWIPE_MIN_DISTANCE, null);
                }
                if (id4 == null) {
                    id4 = "";
                }
                if (gVarM73288a == null || (aVarM73292a2 = gVarM73288a.getAction()) == null || (iVarM73283a2 = aVarM73292a2.getShoppingContext()) == null || (shoppingContextM73295a2 = iVarM73283a2.getShoppingContext()) == null || (multiItem2 = shoppingContextM73295a2.getMultiItem()) == null || (packageType = multiItem2.getPackageType()) == null || (rawValue = packageType.getRawValue()) == null) {
                    rawValue = "FLIGHT_HOTEL";
                }
                return new MultiItemSessionData(new MultiItemSessionInfo(id4, rawValue), null, null, null, false, null, null, Constants.SWIPE_MIN_DISTANCE, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @NotNull
    public final InterfaceC80856x<List<SuggestionV4>> generateSuggestionServiceCallback(final boolean isDest) {
        return new AbstractC35179c<List<? extends SuggestionV4>>() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.generateSuggestionServiceCallback.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(List<? extends SuggestionV4> essSuggestions) {
                Intrinsics.checkNotNullParameter(essSuggestions, "essSuggestions");
                if (!isDest && !essSuggestions.isEmpty()) {
                    this.getOriginSuggestionObservable().onNext(CollectionsKt.m123361v0(essSuggestions));
                } else {
                    if (essSuggestions.isEmpty()) {
                        return;
                    }
                    this.getDestinationSuggestionObservable().onNext(CollectionsKt.m123361v0(essSuggestions));
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    @NotNull
    public final C78332b<SuggestionV4> getDestinationSuggestionObservable() {
        return this.destinationSuggestionObservable;
    }

    @NotNull
    public final C78332b<SuggestionV4> getOriginSuggestionObservable() {
        return this.originSuggestionObservable;
    }

    @Override // com.expedia.packages.network.initiate.PackagesSessionInitiateRepository
    @NotNull
    public AbstractC80849q<MultiItemSessionData> initiateSession(@NotNull final PackageSearchParams packageSearchParams) {
        SuggestionV4.RegionNames regionNames;
        String str;
        SuggestionV4.RegionNames regionNames2;
        String str2;
        Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
        if (!packageSearchParams.getIsFromDeepLink()) {
            return initiateSessionNetworkDataSource(packageSearchParams);
        }
        SuggestionV4 origin = packageSearchParams.getOrigin();
        if (origin != null && (regionNames2 = origin.regionNames) != null && (str2 = regionNames2.displayName) != null) {
            generateSuggestionServiceCall(str2, false, packageSearchParams.getPackageType().getPackageIdentifier());
        }
        SuggestionV4 destination = packageSearchParams.getDestination();
        if (destination != null && (regionNames = destination.regionNames) != null && (str = regionNames.displayName) != null) {
            generateSuggestionServiceCall(str, true, packageSearchParams.getPackageType().getPackageIdentifier());
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        AbstractC80849q<MultiItemSessionData> abstractC80849qFlatMap = AbstractC80849q.combineLatest(this.originSuggestionObservable.doOnNext(new InterfaceC88517g() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.initiateSession.3
            @Override // zs3.InterfaceC88517g
            public final void accept(SuggestionV4 suggestionV4) {
                atomicBoolean.set(true);
            }
        }), this.destinationSuggestionObservable.doOnNext(new InterfaceC88517g() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.initiateSession.4
            @Override // zs3.InterfaceC88517g
            public final void accept(SuggestionV4 suggestionV4) {
                atomicBoolean2.set(true);
            }
        }), new InterfaceC88513c() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.initiateSession.5
            @Override // zs3.InterfaceC88513c
            public final PackageSearchParams apply(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42) {
                return PackagesSearchParamsHistoryUtil.INSTANCE.loadAirportParams(suggestionV4, suggestionV42, packageSearchParams);
            }
        }).filter(new InterfaceC88527q() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.initiateSession.6
            @Override // zs3.InterfaceC88527q
            public final boolean test(PackageSearchParams it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return atomicBoolean.get() && atomicBoolean2.get();
            }
        }).take(1L).flatMap(new InterfaceC88525o() { // from class: com.expedia.packages.network.initiate.PackagesSessionInitiateRepositoryImpl.initiateSession.7
            @Override // zs3.InterfaceC88525o
            public final InterfaceC80854v<? extends MultiItemSessionData> apply(PackageSearchParams it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return PackagesSessionInitiateRepositoryImpl.this.initiateSessionNetworkDataSource(packageSearchParams);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFlatMap, "flatMap(...)");
        return abstractC80849qFlatMap;
    }
}

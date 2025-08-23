package com.expedia.bookings.launch;

import android.location.Location;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.data.UISPrimePageDataProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.LoyaltyMembershipTierUtilsKt;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.TripFolderStateHelper;
import com.expedia.bookings.launch.displaylogic.HomeScreenTrackNameProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.Traveler;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LaunchTracking.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u001e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00100R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/launch/LaunchTrackingImpl;", "Lcom/expedia/bookings/launch/LaunchTracking;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "folderProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaidProvider", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "carnivalTracking", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/launch/LaunchScreenTracking;", "launchScreenTracking", "Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;", "launchUISPrimePageDataProvider", "Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;", "pageEventProvider", "Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;", "trackNameProvider", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelper;", "tripFolderStateHelper", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lxv3/o0;Lcom/expedia/bookings/launch/LaunchScreenTracking;Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelper;)V", "", "isLocationEnabled", "Landroid/location/Location;", "lastLocation", "", "trackLaunch", "(ZLandroid/location/Location;)V", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolders", "hasSearchedTrips", "couponCardDisplayed", "trackPageLoad", "(Ljava/util/List;ZZ)V", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "Lxv3/o0;", "Lcom/expedia/bookings/launch/LaunchScreenTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;", "Lcom/expedia/bookings/launch/LaunchTrackingPageEventProvider;", "Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchTrackingImpl implements LaunchTracking {
    public static final int $stable = 8;

    @NotNull
    private final CarnivalTracking carnivalTracking;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final FolderProvider folderProvider;

    @NotNull
    private final LaunchScreenTracking launchScreenTracking;

    @NotNull
    private final UISPrimePageDataProvider launchUISPrimePageDataProvider;

    @NotNull
    private final LaunchTrackingPageEventProvider pageEventProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final InterfaceC84103o0 scope;

    @NotNull
    private final HomeScreenTrackNameProvider trackNameProvider;

    @NotNull
    private final TripFolderStateHelper tripFolderStateHelper;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: LaunchTracking.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.LaunchTrackingImpl$trackLaunch$1", m123675f = "LaunchTracking.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.LaunchTrackingImpl$trackLaunch$1 */
    public static final class C116101 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isLocationEnabled;
        final /* synthetic */ Location $lastLocation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C116101(boolean z14, Location location, Continuation<? super C116101> continuation) {
            super(2, continuation);
            this.$isLocationEnabled = z14;
            this.$lastLocation = location;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LaunchTrackingImpl.this.new C116101(this.$isLocationEnabled, this.$lastLocation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Traveler primaryTraveler;
            Traveler primaryTraveler2;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<TripFolder> tripFolders = LaunchTrackingImpl.this.folderProvider.getTripFolders();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = tripFolders.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, ((TripFolder) it.next()).getLobs());
            }
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((TripFolderLOB) it4.next()).toString());
            }
            Set setV1 = CollectionsKt.m123362v1(arrayList2);
            CarnivalTracking carnivalTracking = LaunchTrackingImpl.this.carnivalTracking;
            boolean z14 = this.$isLocationEnabled;
            boolean zIsUserAuthenticated = LaunchTrackingImpl.this.userStateManager.isUserAuthenticated();
            IUser user = LaunchTrackingImpl.this.userStateManager.getUserSource().getUser();
            Long tuid = (user == null || (primaryTraveler2 = user.getPrimaryTraveler()) == null) ? null : primaryTraveler2.getTuid();
            IUser user2 = LaunchTrackingImpl.this.userStateManager.getUserSource().getUser();
            String email = (user2 == null || (primaryTraveler = user2.getPrimaryTraveler()) == null) ? null : primaryTraveler.getEmail();
            Set set = setV1;
            String apiValue = LoyaltyMembershipTierUtilsKt.toApiValue(LaunchTrackingImpl.this.userStateManager.getCurrentUserLoyaltyTier());
            Location location = this.$lastLocation;
            Double dM123670b = location != null ? Boxing.m123670b(location.getLatitude()) : null;
            Location location2 = this.$lastLocation;
            Double dM123670b2 = location2 != null ? Boxing.m123670b(location2.getLongitude()) : null;
            String url = LaunchTrackingImpl.this.pointOfSaleSource.getPointOfSale().getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            carnivalTracking.trackLaunch(z14, zIsUserAuthenticated, tuid, email, set, apiValue, dM123670b, dM123670b2, url, LaunchTrackingImpl.this.duaidProvider.getDuaid());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C116101) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LaunchTrackingImpl(@NotNull IUserStateManager userStateManager, @NotNull FolderProvider folderProvider, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull CarnivalTracking carnivalTracking, @NotNull InterfaceC84103o0 scope, @NotNull LaunchScreenTracking launchScreenTracking, @NotNull UISPrimePageDataProvider launchUISPrimePageDataProvider, @NotNull LaunchTrackingPageEventProvider pageEventProvider, @NotNull HomeScreenTrackNameProvider trackNameProvider, @NotNull TripFolderStateHelper tripFolderStateHelper) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(folderProvider, "folderProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(launchScreenTracking, "launchScreenTracking");
        Intrinsics.checkNotNullParameter(launchUISPrimePageDataProvider, "launchUISPrimePageDataProvider");
        Intrinsics.checkNotNullParameter(pageEventProvider, "pageEventProvider");
        Intrinsics.checkNotNullParameter(trackNameProvider, "trackNameProvider");
        Intrinsics.checkNotNullParameter(tripFolderStateHelper, "tripFolderStateHelper");
        this.userStateManager = userStateManager;
        this.folderProvider = folderProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.duaidProvider = duaidProvider;
        this.carnivalTracking = carnivalTracking;
        this.scope = scope;
        this.launchScreenTracking = launchScreenTracking;
        this.launchUISPrimePageDataProvider = launchUISPrimePageDataProvider;
        this.pageEventProvider = pageEventProvider;
        this.trackNameProvider = trackNameProvider;
        this.tripFolderStateHelper = tripFolderStateHelper;
    }

    @Override // com.expedia.bookings.launch.LaunchTracking
    public void trackLaunch(boolean isLocationEnabled, Location lastLocation) {
        C84086k.m264625d(this.scope, null, null, new C116101(isLocationEnabled, lastLocation, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.LaunchTracking
    public void trackPageLoad(@NotNull List<TripFolder> tripFolders, boolean hasSearchedTrips, boolean couponCardDisplayed) {
        Intrinsics.checkNotNullParameter(tripFolders, "tripFolders");
        this.launchScreenTracking.trackPageLoadLaunchScreen(this.pageEventProvider.getLaunchTrackingEvents(tripFolders, hasSearchedTrips, couponCardDisplayed), this.launchUISPrimePageDataProvider.getPageData());
        this.launchUISPrimePageDataProvider.resetTraceId();
        OmnitureTracking.trackLaunchScreenState(this.trackNameProvider.getTrackName(true, this.userStateManager.isUserAuthenticated(), hasSearchedTrips, this.tripFolderStateHelper.getTripState(tripFolders)));
    }
}

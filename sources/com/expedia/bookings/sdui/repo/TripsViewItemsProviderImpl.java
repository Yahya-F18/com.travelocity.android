package com.expedia.bookings.sdui.repo;

import androidx.view.AbstractC4088e0;
import androidx.view.C4093g;
import androidx.view.C4117m;
import androidx.view.InterfaceC4091f0;
import aw3.C5608k;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.navigation.SearchedTrip;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIInlineNotification;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewHeader;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.SearchedTripKt;
import com.expedia.bookings.sdui.TripsViewItems;
import com.expedia.bookings.sdui.factory.TripPlanningEGCItemFactory;
import com.expedia.bookings.sdui.factory.TripsRafBannerDelegate;
import com.expedia.bookings.sdui.factory.TripsTopNavFactory;
import com.expedia.bookings.sdui.factory.TripsViewItemsFactory;
import com.expedia.bookings.services.SDUIInlineNotificationRepo;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewItemsProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00120\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJi\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010 \u001a\u0004\u0018\u00010\u00132\b\u0010\"\u001a\u0004\u0018\u00010!2\u0010\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00122\b\u0010%\u001a\u0004\u0018\u00010\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00120-2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/sdui/repo/TripsViewItemsProviderImpl;", "Lcom/expedia/bookings/sdui/repo/TripsViewItemsProvider;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewProvider;", "sduiTripsViewProvider", "Lcom/expedia/bookings/sdui/factory/TripsViewItemsFactory;", "tripViewItemsFactory", "Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;", "inlineNotificationRepo", "Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;", "tripPlanningEGCItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "topNavFactory", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;", "tripsRafBannerDelegate", "<init>", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewProvider;Lcom/expedia/bookings/sdui/factory/TripsViewItemsFactory;Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "tripsViewResult", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "Law3/i;", "Lcom/expedia/bookings/sdui/TripsViewItems;", "concatCustomerNotificationAndCustomerNotificationBanner", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "customerNotificationBanner", "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "getCustomerRafItem", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripsView", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "customerNotificationResult", "referFriendItem", "", "Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "searchedTrips", "", "isTripsListingPage", "egResult", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/platformfeatures/result/EGResult;Lcom/expedia/bookings/utils/raf/ReferFriendItem;Ljava/util/List;Z)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Landroidx/lifecycle/e0;", "loadTripsViewItems", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewProvider;", "Lcom/expedia/bookings/sdui/factory/TripsViewItemsFactory;", "Lcom/expedia/bookings/services/SDUIInlineNotificationRepo;", "Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsViewItemsProviderImpl implements TripsViewItemsProvider {
    public static final int $stable = 8;

    @NotNull
    private final SDUIInlineNotificationRepo inlineNotificationRepo;

    @NotNull
    private final SDUITripsViewProvider sduiTripsViewProvider;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripsTopNavFactory topNavFactory;

    @NotNull
    private final TripPlanningEGCItemFactory tripPlanningEGCItemFactory;

    @NotNull
    private final TripsViewItemsFactory tripViewItemsFactory;

    @NotNull
    private final TripsRafBannerDelegate tripsRafBannerDelegate;

    /* compiled from: TripsViewItemsProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl", m123675f = "TripsViewItemsProvider.kt", m123676l = {85}, m123677m = "concatCustomerNotificationAndCustomerNotificationBanner")
    /* renamed from: com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl$concatCustomerNotificationAndCustomerNotificationBanner$1 */
    public static final class C124161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C124161(Continuation<? super C124161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsViewItemsProviderImpl.this.concatCustomerNotificationAndCustomerNotificationBanner(null, null, this);
        }
    }

    /* compiled from: TripsViewItemsProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/lifecycle/f0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/sdui/TripsViewItems;", "", "<anonymous>", "(Landroidx/lifecycle/f0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl$loadTripsViewItems$1", m123675f = "TripsViewItemsProvider.kt", m123676l = {67}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl$loadTripsViewItems$1 */
    public static final class C124171 extends SuspendLambda implements Function2<InterfaceC4091f0<EGResult<? extends TripsViewItems>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripsViewArgs $args;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C124171(TripsViewArgs tripsViewArgs, Continuation<? super C124171> continuation) {
            super(2, continuation);
            this.$args = tripsViewArgs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C124171 c124171 = TripsViewItemsProviderImpl.this.new C124171(this.$args, continuation);
            c124171.L$0 = obj;
            return c124171;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC4091f0<EGResult<TripsViewItems>> interfaceC4091f0, Continuation<? super Unit> continuation) {
            return ((C124171) create(interfaceC4091f0, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4091f0 interfaceC4091f0 = (InterfaceC4091f0) this.L$0;
                String strFetch = TripsViewItemsProviderImpl.this.stringSource.fetch(C9867R.string.planning_header_your_recent_searches);
                TripPlanningEGCItemFactory tripPlanningEGCItemFactory = TripsViewItemsProviderImpl.this.tripPlanningEGCItemFactory;
                List<SearchedTrip> searchedTrips = ((TripsViewArgs.Potential) this.$args).getSearchedTrips();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(searchedTrips, 10));
                Iterator<T> it = searchedTrips.iterator();
                while (it.hasNext()) {
                    arrayList.add(SearchedTripKt.toSearchedTrip((SearchedTrip) it.next()));
                }
                EGResult.Success success = new EGResult.Success(new TripsViewItems(TripsViewItemsProviderImpl.this.topNavFactory.create(new SDUITripsViewHeader(strFetch, null, null, null), new DrawableResource.ResIdHolder(C18515R.drawable.icon__arrow_back, null, false, 6, null)), tripPlanningEGCItemFactory.create(arrayList, true), null, null, null, null, null, null, 128, null));
                this.label = 1;
                if (interfaceC4091f0.emit(success, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC4091f0<EGResult<? extends TripsViewItems>> interfaceC4091f0, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC4091f0<EGResult<TripsViewItems>>) interfaceC4091f0, continuation);
        }
    }

    public TripsViewItemsProviderImpl(@NotNull SDUITripsViewProvider sduiTripsViewProvider, @NotNull TripsViewItemsFactory tripViewItemsFactory, @NotNull SDUIInlineNotificationRepo inlineNotificationRepo, @NotNull TripPlanningEGCItemFactory tripPlanningEGCItemFactory, @NotNull TripsTopNavFactory topNavFactory, @NotNull StringSource stringSource, @NotNull TripsRafBannerDelegate tripsRafBannerDelegate) {
        Intrinsics.checkNotNullParameter(sduiTripsViewProvider, "sduiTripsViewProvider");
        Intrinsics.checkNotNullParameter(tripViewItemsFactory, "tripViewItemsFactory");
        Intrinsics.checkNotNullParameter(inlineNotificationRepo, "inlineNotificationRepo");
        Intrinsics.checkNotNullParameter(tripPlanningEGCItemFactory, "tripPlanningEGCItemFactory");
        Intrinsics.checkNotNullParameter(topNavFactory, "topNavFactory");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripsRafBannerDelegate, "tripsRafBannerDelegate");
        this.sduiTripsViewProvider = sduiTripsViewProvider;
        this.tripViewItemsFactory = tripViewItemsFactory;
        this.inlineNotificationRepo = inlineNotificationRepo;
        this.tripPlanningEGCItemFactory = tripPlanningEGCItemFactory;
        this.topNavFactory = topNavFactory;
        this.stringSource = stringSource;
        this.tripsRafBannerDelegate = tripsRafBannerDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object concatCustomerNotificationAndCustomerNotificationBanner(com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.data.sdui.trips.SDUITripsView> r20, com.expedia.bookings.androidcommon.navigation.TripsViewArgs r21, kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.sdui.TripsViewItems>>> r22) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl.concatCustomerNotificationAndCustomerNotificationBanner(com.expedia.bookings.platformfeatures.result.EGResult, com.expedia.bookings.androidcommon.navigation.TripsViewArgs, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<TripsViewItems> egResult(EGResult<SDUITripsView> tripsViewResult, SDUITripsView tripsView, DrawableResource.ResIdHolder icon, EGResult<SDUIInlineNotification> customerNotificationResult, ReferFriendItem referFriendItem, List<SearchedTrip> searchedTrips, boolean isTripsListingPage) {
        TripsViewItemsFactory tripsViewItemsFactory = this.tripViewItemsFactory;
        SDUIInlineNotification data = customerNotificationResult != null ? customerNotificationResult.getData() : null;
        List<SearchedTrip> list = searchedTrips;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SearchedTripKt.toSearchedTrip((SearchedTrip) it.next()));
        }
        return tripsViewResult.transferData(tripsViewItemsFactory.create(tripsView, icon, data, referFriendItem, arrayList, isTripsListingPage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCustomerRafItem(SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, Continuation<? super ReferFriendItem> continuation) {
        if (sDUIInlineNotificationQueryParams == null) {
            return null;
        }
        return this.tripsRafBannerDelegate.getReferFriendItem(sDUIInlineNotificationQueryParams, continuation);
    }

    @Override // com.expedia.bookings.sdui.repo.TripsViewItemsProvider
    @NotNull
    public AbstractC4088e0<EGResult<TripsViewItems>> loadTripsViewItems(@NotNull TripsViewArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return args instanceof TripsViewArgs.Potential ? C4093g.m18685b(null, 0L, new C124171(args, null), 3, null) : C4117m.m18719c(C5608k.m25697k0(this.sduiTripsViewProvider.tripsView(args), new C12415x41716205(null, this, args)), null, 0L, 3, null);
    }
}

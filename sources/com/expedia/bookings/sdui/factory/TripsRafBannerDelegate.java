package com.expedia.bookings.sdui.factory;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.sdui.EGClickListener;
import com.expedia.bookings.sdui.TripsSlimCardViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import com.expedia.cars.utils.Navigation;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsRafBannerDelegate.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;", "", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "referFriendHelper", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "tracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/utils/raf/ReferFriendHelper;Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/sdui/EGClickListener;", "getEGClickListener", "()Lcom/expedia/bookings/sdui/EGClickListener;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getSduiAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "getReferFriendItem", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "referFriendItem", "Lj23/d;", "getRAFItem", "(Lcom/expedia/bookings/utils/raf/ReferFriendItem;)Lj23/d;", "Lcom/expedia/bookings/sdui/TripsSlimCardViewModel;", "getVmSlimCard", "(Lcom/expedia/bookings/utils/raf/ReferFriendItem;)Lcom/expedia/bookings/sdui/TripsSlimCardViewModel;", "", "trackRAFModuleLoadTripList", "()V", "trackRAFModuleViewTripList", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/androidcommon/tracking/ReferAFriendTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "", "shouldShowRafBannerInTripList", "Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsRafBannerDelegate {
    public static final int $stable = 8;

    @NotNull
    private final ReferFriendHelper referFriendHelper;
    private final boolean shouldShowRafBannerInTripList;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final ReferAFriendTracking tracking;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    /* compiled from: TripsRafBannerDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.factory.TripsRafBannerDelegate", m123675f = "TripsRafBannerDelegate.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "getReferFriendItem")
    /* renamed from: com.expedia.bookings.sdui.factory.TripsRafBannerDelegate$getReferFriendItem$1 */
    public static final class C123001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C123001(Continuation<? super C123001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsRafBannerDelegate.this.getReferFriendItem(null, this);
        }
    }

    public TripsRafBannerDelegate(@NotNull ReferFriendHelper referFriendHelper, @NotNull TripsActionHandler tripsActionHandler, @NotNull ReferAFriendTracking tracking, @NotNull StringSource stringSource, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(referFriendHelper, "referFriendHelper");
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.referFriendHelper = referFriendHelper;
        this.tripsActionHandler = tripsActionHandler;
        this.tracking = tracking;
        this.stringSource = stringSource;
        this.shouldShowRafBannerInTripList = tnLEvaluator.isVariant(TnLMVTValue.RAF_TRIPS_LIST, true);
    }

    private final EGClickListener getEGClickListener() {
        return new EGClickListener.ActionHandler(TripsAction.RafBannerAction.INSTANCE, getSduiAnalytics(), Boolean.FALSE, this.tripsActionHandler);
    }

    private final SDUIAnalytics getSduiAnalytics() {
        return new SDUIAnalytics(Constants.PAGE_NAME_TRIP_LIST_TRACKING, Constants.RFRR_ID_RAF_BANNER_VIEWED_TRIP_LIST, SDUIEventType.IMPRESSION, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final AbstractC36062d<?> getRAFItem(@NotNull ReferFriendItem referFriendItem) {
        Intrinsics.checkNotNullParameter(referFriendItem, "referFriendItem");
        TripsSlimCardViewModel vmSlimCard = getVmSlimCard(referFriendItem);
        trackRAFModuleViewTripList();
        return new AbstractC36062d.SlimCard(vmSlimCard);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getReferFriendItem(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.utils.raf.ReferFriendItem> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.sdui.factory.TripsRafBannerDelegate.C123001
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.sdui.factory.TripsRafBannerDelegate$getReferFriendItem$1 r0 = (com.expedia.bookings.sdui.factory.TripsRafBannerDelegate.C123001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.factory.TripsRafBannerDelegate$getReferFriendItem$1 r0 = new com.expedia.bookings.sdui.factory.TripsRafBannerDelegate$getReferFriendItem$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.sdui.factory.TripsRafBannerDelegate r4 = (com.expedia.bookings.sdui.factory.TripsRafBannerDelegate) r4
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.utils.raf.ReferFriendHelper r6 = r4.referFriendHelper
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.fetchReferralFriendDataWithParams(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            com.expedia.bookings.utils.raf.ReferFriendItem r6 = (com.expedia.bookings.utils.raf.ReferFriendItem) r6
            boolean r5 = r4.shouldShowRafBannerInTripList
            r0 = 0
            if (r5 == 0) goto L61
            if (r6 == 0) goto L53
            java.lang.String r5 = r6.getTitle()
            goto L54
        L53:
            r5 = r0
        L54:
            if (r5 == 0) goto L61
            boolean r5 = kotlin.text.StringsKt.m130339n0(r5)
            if (r5 == 0) goto L5d
            goto L61
        L5d:
            r4.trackRAFModuleLoadTripList()
            return r6
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.factory.TripsRafBannerDelegate.getReferFriendItem(com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final TripsSlimCardViewModel getVmSlimCard(@NotNull ReferFriendItem referFriendItem) {
        String str;
        Intrinsics.checkNotNullParameter(referFriendItem, "referFriendItem");
        String strFetch = this.stringSource.fetch(C10001R.string.accessibility_cont_desc_role_button);
        String title = referFriendItem.getTitle();
        if (title == null || StringsKt.m130339n0(title)) {
            String body = referFriendItem.getBody();
            if (body == null) {
                body = "";
            }
            str = body + " " + strFetch;
        } else {
            String title2 = referFriendItem.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String body2 = referFriendItem.getBody();
            if (body2 == null) {
                body2 = "";
            }
            str = title2 + ", " + body2 + " " + strFetch;
        }
        String str2 = str;
        String title3 = referFriendItem.getTitle();
        if (title3 == null) {
            title3 = "";
        }
        String body3 = referFriendItem.getBody();
        return new TripsSlimCardViewModel(title3, body3 != null ? body3 : "", null, null, new DrawableResource.ResIdHolder(C10001R.drawable.ic_referral_card_icon, str2, false, 4, null), null, str2, true, null, getEGClickListener(), 256, null);
    }

    public final void trackRAFModuleLoadTripList() {
        this.tracking.onRafBannerLoadedTripList();
    }

    public final void trackRAFModuleViewTripList() {
        this.tracking.onViewRafBannerTripList();
    }
}

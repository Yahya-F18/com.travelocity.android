package com.expedia.bookings.sdui;

import android.content.Context;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.destination.navigation.ScreenKt;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p33.InterfaceC59461i;
import uz2.AbstractC76863d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TripsWishListContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\"\u0010#\u001a\u00020\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u001aR\"\u0010(\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010\u001aR.\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsWishListContainerViewModel;", "Lp33/i;", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "router", "Law3/s0;", "Luz2/d;", "Ldn/v4;", "wishlistData", "", "tag", "Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "displaySnackbarMessage", "<init>", "(Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;Law3/s0;Ljava/lang/Object;Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;)V", "", "onDestroy", "()V", "Landroid/content/Context;", "context", "", "deepLink", "onActionItem", "(Landroid/content/Context;Ljava/lang/String;)V", "onRefresh", "toastMessage", "createToast", "(Ljava/lang/String;)V", "getDestinationData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "Law3/s0;", "Ljava/lang/Object;", "getTag", "()Ljava/lang/Object;", "Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Ljava/lang/String;", "getPlaceId", "()Ljava/lang/String;", "setPlaceId", "oldPlaceId", "getOldPlaceId", "setOldPlaceId", "Ln0/i1;", "wishlistDataFlow", "Ln0/i1;", "getWishlistDataFlow", "()Ln0/i1;", "setWishlistDataFlow", "(Ln0/i1;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsWishListContainerViewModel implements InterfaceC59461i {
    public static final int $stable = 8;

    @NotNull
    private final SharedWishListSnackbarEmiter displaySnackbarMessage;

    @NotNull
    private String oldPlaceId;

    @NotNull
    private String placeId;

    @NotNull
    private final WishlistRouter router;
    private final Object tag;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> wishlistData;

    @NotNull
    private InterfaceC53449i1<AbstractC76863d<DestinationWishListResponse>> wishlistDataFlow;

    /* compiled from: TripsWishListContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.TripsWishListContainerViewModel$createToast$1", m123675f = "TripsWishListContainerViewModel.kt", m123676l = {40}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.TripsWishListContainerViewModel$createToast$1 */
    public static final class C121981 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $toastMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C121981(String str, Continuation<? super C121981> continuation) {
            super(2, continuation);
            this.$toastMessage = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsWishListContainerViewModel.this.new C121981(this.$toastMessage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SharedWishListSnackbarEmiter sharedWishListSnackbarEmiter = TripsWishListContainerViewModel.this.displaySnackbarMessage;
                String str = this.$toastMessage;
                this.label = 1;
                if (sharedWishListSnackbarEmiter.updateData(str, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            TripsWishListContainerViewModel tripsWishListContainerViewModel = TripsWishListContainerViewModel.this;
            tripsWishListContainerViewModel.setOldPlaceId(tripsWishListContainerViewModel.getPlaceId());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121981) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsWishListContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.TripsWishListContainerViewModel", m123675f = "TripsWishListContainerViewModel.kt", m123676l = {50}, m123677m = "getDestinationData")
    /* renamed from: com.expedia.bookings.sdui.TripsWishListContainerViewModel$getDestinationData$1 */
    public static final class C121991 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C121991(Continuation<? super C121991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsWishListContainerViewModel.this.getDestinationData(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsWishListContainerViewModel(@NotNull WishlistRouter router, @NotNull InterfaceC5625s0<? extends AbstractC76863d<DestinationWishListResponse>> wishlistData, Object obj, @NotNull SharedWishListSnackbarEmiter displaySnackbarMessage) {
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(wishlistData, "wishlistData");
        Intrinsics.checkNotNullParameter(displaySnackbarMessage, "displaySnackbarMessage");
        this.router = router;
        this.wishlistData = wishlistData;
        this.tag = obj;
        this.displaySnackbarMessage = displaySnackbarMessage;
        this.placeId = "";
        this.oldPlaceId = "";
        this.wishlistDataFlow = C53513x2.m167685f(new AbstractC76863d.Loading(null, null, 2, null), null, 2, null);
    }

    @Override // p33.InterfaceC59461i
    public void createToast(@NotNull String toastMessage) {
        Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        if (Intrinsics.m123810e(getPlaceId(), this.oldPlaceId)) {
            return;
        }
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C121981(toastMessage, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p33.InterfaceC59461i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getDestinationData(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.bookings.sdui.TripsWishListContainerViewModel.C121991
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.bookings.sdui.TripsWishListContainerViewModel$getDestinationData$1 r0 = (com.expedia.bookings.sdui.TripsWishListContainerViewModel.C121991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.TripsWishListContainerViewModel$getDestinationData$1 r0 = new com.expedia.bookings.sdui.TripsWishListContainerViewModel$getDestinationData$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r5)
            goto L44
        L31:
            kotlin.ResultKt.m122984b(r5)
            aw3.s0<uz2.d<dn.v4>> r5 = r4.wishlistData
            com.expedia.bookings.sdui.TripsWishListContainerViewModel$getDestinationData$2 r2 = new com.expedia.bookings.sdui.TripsWishListContainerViewModel$getDestinationData$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r4 = r5.collect(r2, r0)
            if (r4 != r1) goto L44
            return r1
        L44:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.TripsWishListContainerViewModel.getDestinationData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final String getOldPlaceId() {
        return this.oldPlaceId;
    }

    @NotNull
    public String getPlaceId() {
        return this.placeId;
    }

    @Override // kotlin.InterfaceC7551p
    public Object getTag() {
        return this.tag;
    }

    @Override // p33.InterfaceC59461i
    @NotNull
    public InterfaceC53449i1<AbstractC76863d<DestinationWishListResponse>> getWishlistDataFlow() {
        return this.wishlistDataFlow;
    }

    @Override // p33.InterfaceC59461i
    public void onActionItem(@NotNull Context context, @NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.router.launchDestinationPage(context, deepLink);
    }

    @Override // p33.InterfaceC59461i
    public void onDestroy() {
        this.router.onDestroy();
    }

    @Override // p33.InterfaceC59461i
    public void onRefresh() {
        this.router.onRefresh();
    }

    public final void setOldPlaceId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oldPlaceId = str;
    }

    @Override // p33.InterfaceC59461i
    public void setPlaceId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.placeId = str;
    }

    public void setWishlistDataFlow(@NotNull InterfaceC53449i1<AbstractC76863d<DestinationWishListResponse>> interfaceC53449i1) {
        Intrinsics.checkNotNullParameter(interfaceC53449i1, "<set-?>");
        this.wishlistDataFlow = interfaceC53449i1;
    }
}

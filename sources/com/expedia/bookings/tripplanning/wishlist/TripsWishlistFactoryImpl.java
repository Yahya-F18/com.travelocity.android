package com.expedia.bookings.tripplanning.wishlist;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.SharedWishListSnackbarEmiter;
import com.expedia.bookings.sdui.TripsWishListContainerViewModel;
import com.expedia.bookings.sdui.factory.TripsWishlistFactory;
import com.expedia.bookings.sdui.wishlist.WishlistRouter;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import du3.C23268a;
import j23.AbstractC36062d;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l45;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84107p0;

/* compiled from: TripsWishlistFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B<\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R'\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00100\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/wishlist/TripsWishlistFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsWishlistFactory;", "Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;", "router", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lmd0/l45;", "Ldn/v4;", "Lkotlin/jvm/JvmSuppressWildcards;", "wishlistEntryPointRepo", "Lxv3/k0;", "ioDispatcher", "Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "displaySnackbarMessage", "<init>", "(Lcom/expedia/bookings/sdui/wishlist/WishlistRouter;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lxv3/k0;Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;)V", "Law3/s0;", "Luz2/d;", "getWishlistData", "()Law3/s0;", "Lj23/d$j1;", "create", "()Lj23/d$j1;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lxv3/k0;", "Lcom/expedia/bookings/sdui/SharedWishListSnackbarEmiter;", "wishlistDataFlow$delegate", "Lkotlin/Lazy;", "getWishlistDataFlow", "wishlistDataFlow", "Lcom/expedia/bookings/sdui/TripsWishListContainerViewModel;", "viewModel", "Lcom/expedia/bookings/sdui/TripsWishListContainerViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripsWishlistFactoryImpl implements TripsWishlistFactory {
    public static final int $stable = 8;

    @NotNull
    private final SharedWishListSnackbarEmiter displaySnackbarMessage;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final TripsWishListContainerViewModel viewModel;

    /* renamed from: wishlistDataFlow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy wishlistDataFlow;

    @NotNull
    private final RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo;

    public TripsWishlistFactoryImpl(@NotNull WishlistRouter router, @NotNull RefreshableEGResultRepo<l45, DestinationWishListResponse> wishlistEntryPointRepo, @NotNull AbstractC84087k0 ioDispatcher, @NotNull SharedWishListSnackbarEmiter displaySnackbarMessage) {
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(wishlistEntryPointRepo, "wishlistEntryPointRepo");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(displaySnackbarMessage, "displaySnackbarMessage");
        this.wishlistEntryPointRepo = wishlistEntryPointRepo;
        this.ioDispatcher = ioDispatcher;
        this.displaySnackbarMessage = displaySnackbarMessage;
        this.wishlistDataFlow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.tripplanning.wishlist.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49425d.getWishlistData();
            }
        });
        this.viewModel = new TripsWishListContainerViewModel(router, getWishlistDataFlow(), null, displaySnackbarMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> getWishlistData() {
        final InterfaceC5604i<EGResult<DestinationWishListResponse>> interfaceC5604iLoad = this.wishlistEntryPointRepo.load(l45.f194821i);
        return C5608k.m25683d0(new InterfaceC5604i<AbstractC76863d<? extends DestinationWishListResponse>>() { // from class: com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1$2 */
            public static final class C127912<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1$2", m123675f = "TripsWishlistFactoryImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C127912.this.emit(null, this);
                    }
                }

                public C127912(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1.C127912.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1$2$1 r0 = (com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1.C127912.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1$2$1 r0 = new com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L80
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r12 = r12.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r13 = (com.expedia.bookings.platformfeatures.result.EGResult) r13
                        boolean r14 = r13 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                        if (r14 == 0) goto L52
                        uz2.d$a r4 = new uz2.d$a
                        com.expedia.bookings.platformfeatures.result.EGResult$Error r13 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r13
                        java.lang.Throwable r6 = r13.getThrowable()
                        java.util.Map r9 = kotlin.collections.C41077t.m123590j()
                        r10 = 12
                        r11 = 0
                        r5 = 0
                        r7 = 0
                        r8 = 0
                        r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                        goto L77
                    L52:
                        boolean r14 = r13 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                        if (r14 == 0) goto L5e
                        uz2.d$b r4 = new uz2.d$b
                        r13 = 2
                        r14 = 0
                        r4.<init>(r14, r14, r13, r14)
                        goto L77
                    L5e:
                        boolean r14 = r13 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                        if (r14 == 0) goto L83
                        uz2.d$c r4 = new uz2.d$c
                        com.expedia.bookings.platformfeatures.result.EGResult$Success r13 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r13
                        java.lang.Object r5 = r13.getData()
                        java.util.Map r9 = kotlin.collections.C41077t.m123590j()
                        r10 = 14
                        r11 = 0
                        r6 = 0
                        r7 = 0
                        r8 = 0
                        r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                    L77:
                        r0.label = r3
                        java.lang.Object r12 = r12.emit(r4, r0)
                        if (r12 != r1) goto L80
                        return r1
                    L80:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    L83:
                        kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
                        r12.<init>()
                        throw r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.tripplanning.wishlist.TripsWishlistFactoryImpl$getWishlistData$$inlined$map$1.C127912.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends DestinationWishListResponse>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C127912(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    private final InterfaceC5625s0<AbstractC76863d<DestinationWishListResponse>> getWishlistDataFlow() {
        return (InterfaceC5625s0) this.wishlistDataFlow.getValue();
    }

    @Override // com.expedia.bookings.sdui.factory.TripsWishlistFactory
    @NotNull
    public AbstractC36062d.TripsWishList create() {
        return new AbstractC36062d.TripsWishList(this.viewModel);
    }
}

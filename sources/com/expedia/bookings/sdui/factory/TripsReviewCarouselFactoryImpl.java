package com.expedia.bookings.sdui.factory;

import android.content.Context;
import android.view.View;
import au3.C5427b;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.trips.SDUITripsReviewCarousel;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.TripReviewCarouselViewModel;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.bookings.sdui.triplist.TripsActionHandlerKt;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.services.reviewcollection.TripReviewCollectionParams;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.ReviewCollectionTracking;
import com.expedia.cars.utils.Navigation;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import j23.AbstractC36062d;
import kotlin.C33745n0;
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
import kotlin.text.StringsKt;
import md0.d63;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import vx3.C78546a;
import xv3.AbstractC84087k0;
import xv3.C84107p0;

/* compiled from: TripsReviewCarouselFactory.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BL\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R%\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010.R'\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0017R\u0014\u00103\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsReviewCarouselFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsReviewCarouselFactory;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", "Ld00/e$h;", "Lkotlin/jvm/JvmSuppressWildcards;", "tripsReviewCollectionRepo", "Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "reviewCollectionTracking", "Lxv3/k0;", "ioDispatcher", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/tracking/ReviewCollectionTracking;Lxv3/k0;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Law3/s0;", "Luz2/d;", "Ld00/e$f;", "getReviewCarouselData", "()Law3/s0;", "", "shouldShowCarousel", "()Z", "Landroid/content/Context;", "context", "", "url", "Landroid/view/View;", "view", "", "openUrl", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsReviewCarousel;", "carousel", "Lj23/d$g1;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsReviewCarousel;)Lj23/d$g1;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "Lxv3/k0;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "reviewCarouselDataFlow$delegate", "Lkotlin/Lazy;", "getReviewCarouselDataFlow", "reviewCarouselDataFlow", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsReviewCarouselFactoryImpl implements TripsReviewCarouselFactory {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC84087k0 ioDispatcher;

    @NotNull
    private final TripReviewCollectionParams params;

    /* renamed from: reviewCarouselDataFlow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewCarouselDataFlow;

    @NotNull
    private final ReviewCollectionTracking reviewCollectionTracking;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    @NotNull
    private final RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> tripsReviewCollectionRepo;

    @NotNull
    private final UserState userStateManager;

    public TripsReviewCarouselFactoryImpl(@NotNull TripsActionHandler tripsActionHandler, @NotNull RefreshableEGResultRepo<TripReviewCollectionParams, TripsReviewCollectionQuery.TripsReviewCollection> tripsReviewCollectionRepo, @NotNull ReviewCollectionTracking reviewCollectionTracking, @NotNull AbstractC84087k0 ioDispatcher, @NotNull TnLEvaluator tnLEvaluator, @NotNull UserState userStateManager) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsReviewCollectionRepo, "tripsReviewCollectionRepo");
        Intrinsics.checkNotNullParameter(reviewCollectionTracking, "reviewCollectionTracking");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.tripsActionHandler = tripsActionHandler;
        this.tripsReviewCollectionRepo = tripsReviewCollectionRepo;
        this.reviewCollectionTracking = reviewCollectionTracking;
        this.ioDispatcher = ioDispatcher;
        this.tnLEvaluator = tnLEvaluator;
        this.userStateManager = userStateManager;
        this.reviewCarouselDataFlow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.factory.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49036d.getReviewCarouselData();
            }
        });
        this.params = new TripReviewCollectionParams(true, false, d63.f189661g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC5625s0<AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> getReviewCarouselData() {
        String tuidString = this.userStateManager.getTuidString();
        final Long lQ = tuidString != null ? StringsKt.m130275q(tuidString) : null;
        final InterfaceC5604i<EGResult<TripsReviewCollectionQuery.TripsReviewCollection>> interfaceC5604iLoad = this.tripsReviewCollectionRepo.load(this.params);
        return C5608k.m25683d0(new InterfaceC5604i<AbstractC76863d<? extends TripsReviewCollectionQuery.ReviewsCarousel>>() { // from class: com.expedia.bookings.sdui.factory.TripsReviewCarouselFactoryImpl$getReviewCarouselData$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.factory.TripsReviewCarouselFactoryImpl$getReviewCarouselData$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ Long $userTuid$inlined;
                final /* synthetic */ TripsReviewCarouselFactoryImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.factory.TripsReviewCarouselFactoryImpl$getReviewCarouselData$$inlined$map$1$2", m123675f = "TripsReviewCarouselFactory.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.factory.TripsReviewCarouselFactoryImpl$getReviewCarouselData$$inlined$map$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j, TripsReviewCarouselFactoryImpl tripsReviewCarouselFactoryImpl, Long l14) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = tripsReviewCarouselFactoryImpl;
                    this.$userTuid$inlined = l14;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        Method dump skipped, instructions count: 236
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.factory.C12301x91bd1b58.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends TripsReviewCollectionQuery.ReviewsCarousel>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new AnonymousClass2(interfaceC5606j, this, lQ), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    private final InterfaceC5625s0<AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> getReviewCarouselDataFlow() {
        return (InterfaceC5625s0) this.reviewCarouselDataFlow.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowCarousel() {
        return !EvaluationDataExtensionsKt.isControl(this.tnLEvaluator.getEvaluationData(TnLMVTValue.TRIPS_REVIEW_CAROUSEL, true));
    }

    @Override // com.expedia.bookings.sdui.factory.TripsReviewCarouselFactory
    @NotNull
    public AbstractC36062d.TripsReviewCarousel create(@NotNull SDUITripsReviewCarousel carousel) {
        Intrinsics.checkNotNullParameter(carousel, "carousel");
        AbstractC36062d.TripsReviewCarousel tripsReviewCarousel = new AbstractC36062d.TripsReviewCarousel(new TripReviewCarouselViewModel(getReviewCarouselDataFlow(), new TripsReviewCarouselFactoryImpl$create$1$item$1(this)));
        this.tripsReviewCollectionRepo.refresh(this.params, false);
        return tripsReviewCarousel;
    }

    public final void openUrl(@NotNull Context context, @NotNull String url, @NotNull View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            this.tripsActionHandler.navigate(new TripsAction.UILink(new SDUIUri.Http(url, ""), false), C33745n0.m100229a(view), context);
        } catch (IllegalStateException e14) {
            C78546a.INSTANCE.m246645k(TripsActionHandlerKt.TRIPS_ACTION_HANDLER_LOGGER).mo246638c(C5427b.m25158c(e14), new Object[0]);
        }
    }
}

package com.expedia.bookings.androidcommon.reviews;

import androidx.compose.material.C2844z0;
import androidx.compose.material.EnumC2708a1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapper;
import com.expedia.bookings.data.ReviewSheetViewedWhen;
import com.google.gson.C19427e;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import f00.ReviewCollectionCard;
import f00.ReviewCollectionSheet;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import tp3.C73923a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ReviewSheetController.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetControllerImpl;", "Lcom/expedia/bookings/androidcommon/reviews/ReviewSheetController;", "Law3/i;", "Ld00/e$h;", "upstream", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;", "ioUtils", "<init>", "(Law3/i;Lxv3/o0;Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;)V", "", "Lcom/expedia/bookings/data/ReviewSheetViewedWhen;", "views", "", "writeRecentReviewSheetViews", "(Ljava/util/List;)V", "readRecentReviewSheetViews", "()Ljava/util/List;", "Landroidx/compose/material/a1;", "drawerValue", "", "onDrawerStateChange", "(Landroidx/compose/material/a1;)Z", "observeDrawerState", "()V", "closeSheet", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/utils/IoUtilsWrapper;", "Landroidx/compose/material/z0;", "drawerState", "Landroidx/compose/material/z0;", "getDrawerState", "()Landroidx/compose/material/z0;", "Law3/e0;", "recentReviewSheetViewsStateFlow", "Law3/e0;", "Law3/s0;", "reviewSheetFlow", "Law3/s0;", "getReviewSheetFlow", "()Law3/s0;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ReviewSheetControllerImpl implements ReviewSheetController {

    @NotNull
    public static final String viewedBookingsFileName = "recent_trips_review_sheet_views.dat";

    @NotNull
    private final C2844z0 drawerState;

    @NotNull
    private final IoUtilsWrapper ioUtils;

    @NotNull
    private final InterfaceC5597e0<List<ReviewSheetViewedWhen>> recentReviewSheetViewsStateFlow;

    @NotNull
    private final InterfaceC5625s0<TripsReviewCollectionQuery.TripsReviewCollection> reviewSheetFlow;

    @NotNull
    private final InterfaceC84103o0 scope;
    public static final int $stable = 8;

    /* compiled from: ReviewSheetController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$1", m123675f = "ReviewSheetController.kt", m123676l = {82}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$1 */
    public static final class C104741 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ReviewSheetController.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "", "Lcom/expedia/bookings/data/ReviewSheetViewedWhen;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$1$1", m123675f = "ReviewSheetController.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends ReviewSheetViewedWhen>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ReviewSheetControllerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ReviewSheetControllerImpl reviewSheetControllerImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = reviewSheetControllerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends ReviewSheetViewedWhen> list, Continuation<? super Unit> continuation) {
                return invoke2((List<ReviewSheetViewedWhen>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.this$0.writeRecentReviewSheetViews((List) this.L$0);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<ReviewSheetViewedWhen> list, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C104741(Continuation<? super C104741> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewSheetControllerImpl.this.new C104741(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25710w = C5608k.m25710w(ReviewSheetControllerImpl.this.recentReviewSheetViewsStateFlow, 1);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ReviewSheetControllerImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25710w, anonymousClass1, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C104741) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewSheetController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$closeSheet$1", m123675f = "ReviewSheetController.kt", m123676l = {117}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$closeSheet$1 */
    public static final class C104751 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C104751(Continuation<? super C104751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewSheetControllerImpl.this.new C104751(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2844z0 drawerState = ReviewSheetControllerImpl.this.getDrawerState();
                this.label = 1;
                if (drawerState.m11371b(this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C104751) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewSheetController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$observeDrawerState$1", m123675f = "ReviewSheetController.kt", m123676l = {92}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$observeDrawerState$1 */
    public static final class C104761 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C104761(Continuation<? super C104761> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EnumC2708a1 invokeSuspend$lambda$0(ReviewSheetControllerImpl reviewSheetControllerImpl) {
            return reviewSheetControllerImpl.getDrawerState().m11373d();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReviewSheetControllerImpl.this.new C104761(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final ReviewSheetControllerImpl reviewSheetControllerImpl = ReviewSheetControllerImpl.this;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: com.expedia.bookings.androidcommon.reviews.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReviewSheetControllerImpl.C104761.invokeSuspend$lambda$0(reviewSheetControllerImpl);
                    }
                }));
                final ReviewSheetControllerImpl reviewSheetControllerImpl2 = ReviewSheetControllerImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl.observeDrawerState.1.2
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EnumC2708a1) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EnumC2708a1 enumC2708a1, Continuation<? super Unit> continuation) {
                        EnumC2708a1 enumC2708a12 = EnumC2708a1.Closed;
                        if (enumC2708a1 == enumC2708a12) {
                            reviewSheetControllerImpl2.onDrawerStateChange(enumC2708a12);
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C104761) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ReviewSheetControllerImpl(@NotNull InterfaceC5604i<TripsReviewCollectionQuery.TripsReviewCollection> upstream, @NotNull InterfaceC84103o0 scope, @NotNull IoUtilsWrapper ioUtils) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(ioUtils, "ioUtils");
        this.scope = scope;
        this.ioUtils = ioUtils;
        this.drawerState = new C2844z0(EnumC2708a1.Open, new ReviewSheetControllerImpl$drawerState$1(this));
        InterfaceC5597e0<List<ReviewSheetViewedWhen>> interfaceC5597e0M25784a = C5629u0.m25784a(readRecentReviewSheetViews());
        this.recentReviewSheetViewsStateFlow = interfaceC5597e0M25784a;
        this.reviewSheetFlow = C5608k.m25683d0(C5608k.m25702o(upstream, interfaceC5597e0M25784a, new ReviewSheetControllerImpl$reviewSheetFlow$1(this, null)), scope, InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
        observeDrawerState();
        C84086k.m264625d(scope, null, null, new C104741(null), 3, null);
    }

    private final List<ReviewSheetViewedWhen> readRecentReviewSheetViews() {
        try {
            List<ReviewSheetViewedWhen> list = (List) new C19427e().m53907m(this.ioUtils.readStringFromFile(viewedBookingsFileName), new C73923a<List<? extends ReviewSheetViewedWhen>>() { // from class: com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$readRecentReviewSheetViews$type$1
            }.getType());
            return list == null ? C41063f.m123527n() : list;
        } catch (Throwable unused) {
            return C41063f.m123527n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeRecentReviewSheetViews(List<ReviewSheetViewedWhen> views) {
        IoUtilsWrapper ioUtilsWrapper = this.ioUtils;
        String strM53917x = new C19427e().m53917x(views);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        ioUtilsWrapper.writeStringToFile(viewedBookingsFileName, strM53917x);
    }

    @Override // com.expedia.bookings.androidcommon.reviews.ReviewSheetController
    public void closeSheet() {
        C84086k.m264625d(this.scope, null, null, new C104751(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.reviews.ReviewSheetController
    @NotNull
    public C2844z0 getDrawerState() {
        return this.drawerState;
    }

    @Override // com.expedia.bookings.androidcommon.reviews.ReviewSheetController
    public void observeDrawerState() {
        C84086k.m264625d(this.scope, null, null, new C104761(null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.reviews.ReviewSheetController
    public boolean onDrawerStateChange(@NotNull EnumC2708a1 drawerValue) {
        TripsReviewCollectionQuery.ReviewsSheet reviewsSheet;
        ReviewCollectionSheet reviewCollectionSheet;
        ReviewCollectionSheet.Card card;
        ReviewCollectionCard reviewCollectionCard;
        Intrinsics.checkNotNullParameter(drawerValue, "drawerValue");
        if (drawerValue == EnumC2708a1.Closed) {
            TripsReviewCollectionQuery.TripsReviewCollection value = getReviewSheetFlow().getValue();
            String orderNumber = (value == null || (reviewsSheet = value.getReviewsSheet()) == null || (reviewCollectionSheet = reviewsSheet.getReviewCollectionSheet()) == null || (card = reviewCollectionSheet.getCard()) == null || (reviewCollectionCard = card.getReviewCollectionCard()) == null) ? null : reviewCollectionCard.getOrderNumber();
            if (orderNumber != null && orderNumber.length() != 0) {
                DateTime dateTimeNow = DateTime.now();
                InterfaceC5597e0<List<ReviewSheetViewedWhen>> interfaceC5597e0 = this.recentReviewSheetViewsStateFlow;
                List<ReviewSheetViewedWhen> value2 = interfaceC5597e0.getValue();
                com.expedia.bookings.data.DateTime dateTimeFromJodaDateTime = com.expedia.bookings.data.DateTime.fromJodaDateTime(dateTimeNow);
                Intrinsics.checkNotNullExpressionValue(dateTimeFromJodaDateTime, "fromJodaDateTime(...)");
                List listW0 = CollectionsKt.m123320W0(value2, new ReviewSheetViewedWhen(orderNumber, dateTimeFromJodaDateTime));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listW0) {
                    if (com.expedia.bookings.data.DateTime.toJodaDateTime(((ReviewSheetViewedWhen) obj).getDateTime()).isAfter(dateTimeNow.minusMonths(1))) {
                        arrayList.add(obj);
                    }
                }
                interfaceC5597e0.setValue(arrayList);
            }
        }
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.reviews.ReviewSheetController
    @NotNull
    public InterfaceC5625s0<TripsReviewCollectionQuery.TripsReviewCollection> getReviewSheetFlow() {
        return this.reviewSheetFlow;
    }
}

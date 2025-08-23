package dj2;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import az.ReviewUpvoteMutation;
import az.ReviewsSummaryQuery;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import p408lh.PropertyLodgingCardQuery;
import p556qy.ReviewsListQuery;
import rz2.C66892f0;
import sy.ReviewItem;
import sy.ReviewsList;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyReviewViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00108\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R2\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u001409j\b\u0012\u0004\u0012\u00020\u0014`:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR#\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0V0F8\u0006¢\u0006\f\n\u0004\bX\u0010H\u001a\u0004\bY\u0010J¨\u0006["}, m122960d2 = {"Ldj2/t;", "Landroidx/lifecycle/d1;", "La03/n;", "Lqy/u$b;", "reviewListViewModel", "Llh/c$b;", "propertyListViewModel", "Laz/e$b;", "reviewListSummeryViewModel", "<init>", "(La03/n;La03/n;La03/n;)V", "Lma/y0;", "reviewQuery", "propertyQuery", "reviewSummeryQuery", "", "maxReviews", "", "u3", "(Lma/y0;Lma/y0;Lma/y0;I)V", "", "upVoteItem", "Laz/d;", "reviewUpvoteMutation", "La03/j;", "sharedUIMutationViewModel", "q3", "(Ljava/lang/String;Laz/d;La03/j;)V", "", "Lsy/lw$a;", "reviewList", "C3", "(Ljava/util/List;)V", "targetId", "B3", "(Ljava/lang/String;)V", "D3", "Lsy/jv;", "reviewItem", "A3", "(Lsy/jv;)Lsy/jv;", "d", "La03/n;", "x3", "()La03/n;", "e", "v3", PhoneLaunchActivity.TAG, "w3", "Lxv3/b2;", "g", "Lxv3/b2;", "reviewJob", "h", "propertyJob", "i", "reviewSummeryJob", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "j", "Ljava/util/HashSet;", "y3", "()Ljava/util/HashSet;", "setUpVoteReviewIdSet", "(Ljava/util/HashSet;)V", "upVoteReviewIdSet", "Law3/e0;", "k", "Law3/e0;", "_currentReviewItem", "Law3/s0;", "l", "Law3/s0;", "t3", "()Law3/s0;", "currentReviewItem", "", "m", "Z", "z3", "()Z", "setSafeToDoUpVoteThisReview", "(Z)V", "isSafeToDoUpVoteThisReview", "n", "I", "Luz2/d;", "Ldj2/r;", "o", "getState", "state", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj2.t */
/* loaded from: classes2.dex */
public final class C22192t extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<ReviewsListQuery.Data> reviewListViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<PropertyLodgingCardQuery.Data> propertyListViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<ReviewsSummaryQuery.Data> reviewListSummeryViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84046b2 reviewJob;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC84046b2 propertyJob;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC84046b2 reviewSummeryJob;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public HashSet<String> upVoteReviewIdSet;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<ReviewsList.Review>> _currentReviewItem;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<ReviewsList.Review>> currentReviewItem;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isSafeToDoUpVoteThisReview;

    /* renamed from: n, reason: from kotlin metadata */
    public int maxReviews;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<PropertyReviewData>> state;

    /* compiled from: PropertyReviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyReviewViewModel$getData$1", m123675f = "PropertyReviewViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76699d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<ReviewsListQuery.Data> f76701f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC46510y0<ReviewsListQuery.Data> interfaceC46510y0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f76701f = interfaceC46510y0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22192t.this.new a(this.f76701f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76699d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(C22192t.this.m65024x3(), this.f76701f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyReviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyReviewViewModel$getData$2", m123675f = "PropertyReviewViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76702d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<PropertyLodgingCardQuery.Data> f76704f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC46510y0<PropertyLodgingCardQuery.Data> interfaceC46510y0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f76704f = interfaceC46510y0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22192t.this.new b(this.f76704f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76702d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(C22192t.this.m65022v3(), this.f76704f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyReviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyReviewViewModel$getData$3", m123675f = "PropertyReviewViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.t$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f76705d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<ReviewsSummaryQuery.Data> f76707f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC46510y0<ReviewsSummaryQuery.Data> interfaceC46510y0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f76707f = interfaceC46510y0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22192t.this.new c(this.f76707f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76705d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(C22192t.this.m65023w3(), this.f76707f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyReviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"Luz2/d;", "Lqy/u$b;", "reviewListState", "Llh/c$b;", "propertyListState", "Laz/e$b;", "reviewListSummeryState", "Ldj2/r;", "<anonymous>", "(Luz2/d;Luz2/d;Luz2/d;)Luz2/d;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.oneGraphExperience.locationScout.PropertyReviewViewModel$state$1", m123675f = "PropertyReviewViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dj2.t$d */
    public static final class d extends SuspendLambda implements Function4<AbstractC76863d<? extends ReviewsListQuery.Data>, AbstractC76863d<? extends PropertyLodgingCardQuery.Data>, AbstractC76863d<? extends ReviewsSummaryQuery.Data>, Continuation<? super AbstractC76863d<? extends PropertyReviewData>>, Object> {

        /* renamed from: d */
        public int f76708d;

        /* renamed from: e */
        public /* synthetic */ Object f76709e;

        /* renamed from: f */
        public /* synthetic */ Object f76710f;

        /* renamed from: g */
        public /* synthetic */ Object f76711g;

        public d(Continuation<? super d> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f76708d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f76709e;
            AbstractC76863d abstractC76863d2 = (AbstractC76863d) this.f76710f;
            AbstractC76863d abstractC76863d3 = (AbstractC76863d) this.f76711g;
            if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    return new AbstractC76863d.Error(null, new Exception(), null, null, 12, null);
                }
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    return new AbstractC76863d.Loading(null, null, 2, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
            ReviewsList reviewsList = ((ReviewsListQuery.Data) success.mo240752a()).getPropertyInfo().getReviewInfo().getReviewsList();
            C22192t c22192t = C22192t.this;
            c22192t.m65017C3(CollectionsKt.m123336i1(reviewsList.m220798b(), C41123b.m123974l(c22192t.maxReviews, reviewsList.m220798b().size())));
            ReviewsListQuery.PropertyInfo propertyInfo = ((ReviewsListQuery.Data) success.mo240752a()).getPropertyInfo();
            ReviewsSummaryQuery.Data data = (ReviewsSummaryQuery.Data) abstractC76863d3.mo240752a();
            List<ReviewsSummaryQuery.PropertyReviewSummary> listM26043a = data != null ? data.m26043a() : null;
            PropertyLodgingCardQuery.Data data2 = (PropertyLodgingCardQuery.Data) abstractC76863d2.mo240752a();
            return new AbstractC76863d.Success(new PropertyReviewData(propertyInfo, listM26043a, data2 != null ? data2.getPropertySearch() : null), false, null, null, 14, null);
        }

        @Override // kotlin.jvm.functions.Function4
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC76863d<ReviewsListQuery.Data> abstractC76863d, AbstractC76863d<PropertyLodgingCardQuery.Data> abstractC76863d2, AbstractC76863d<ReviewsSummaryQuery.Data> abstractC76863d3, Continuation<? super AbstractC76863d<PropertyReviewData>> continuation) {
            d dVar = C22192t.this.new d(continuation);
            dVar.f76709e = abstractC76863d;
            dVar.f76710f = abstractC76863d2;
            dVar.f76711g = abstractC76863d3;
            return dVar.invokeSuspend(Unit.f159932a);
        }
    }

    public C22192t(@NotNull InterfaceC0087n<ReviewsListQuery.Data> reviewListViewModel, @NotNull InterfaceC0087n<PropertyLodgingCardQuery.Data> propertyListViewModel, @NotNull InterfaceC0087n<ReviewsSummaryQuery.Data> reviewListSummeryViewModel) {
        Intrinsics.checkNotNullParameter(reviewListViewModel, "reviewListViewModel");
        Intrinsics.checkNotNullParameter(propertyListViewModel, "propertyListViewModel");
        Intrinsics.checkNotNullParameter(reviewListSummeryViewModel, "reviewListSummeryViewModel");
        this.reviewListViewModel = reviewListViewModel;
        this.propertyListViewModel = propertyListViewModel;
        this.reviewListSummeryViewModel = reviewListSummeryViewModel;
        this.upVoteReviewIdSet = new HashSet<>();
        InterfaceC5597e0<List<ReviewsList.Review>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._currentReviewItem = interfaceC5597e0M25784a;
        this.currentReviewItem = interfaceC5597e0M25784a;
        this.isSafeToDoUpVoteThisReview = true;
        this.maxReviews = 10;
        this.state = C5608k.m25683d0(C5608k.m25701n(reviewListViewModel.getState(), propertyListViewModel.getState(), reviewListSummeryViewModel.getState(), new d(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 1000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: r3 */
    public static /* synthetic */ void m65013r3(C22192t c22192t, String str, ReviewUpvoteMutation reviewUpvoteMutation, C0083j c0083j, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            c0083j = C66892f0.m209686k();
        }
        c22192t.m65019q3(str, reviewUpvoteMutation, c0083j);
    }

    /* renamed from: s3 */
    public static final Unit m65014s3(C22192t c22192t, String str, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c22192t.m65018D3(str);
        } else if (it instanceof AbstractC76863d.Error) {
            c22192t.isSafeToDoUpVoteThisReview = true;
        } else if (!(it instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public final ReviewItem m65015A3(ReviewItem reviewItem) {
        ArrayList arrayList;
        String primaryDisplayString;
        Integer intOrNull;
        List<ReviewItem.ReviewInteractionSection> listM220471n = reviewItem.m220471n();
        if (listM220471n != null) {
            List<ReviewItem.ReviewInteractionSection> list = listM220471n;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ReviewItem.ReviewInteractionSection reviewInteractionSectionM220517b : list) {
                if (reviewInteractionSectionM220517b.getIcon() != null && reviewInteractionSectionM220517b.getPrimaryDisplayString() != null) {
                    String primaryDisplayString2 = reviewInteractionSectionM220517b.getPrimaryDisplayString();
                    if (primaryDisplayString2 == null || (intOrNull = StringsKt.toIntOrNull(primaryDisplayString2)) == null || (primaryDisplayString = Integer.valueOf(intOrNull.intValue() + 1).toString()) == null) {
                        primaryDisplayString = reviewInteractionSectionM220517b.getPrimaryDisplayString();
                    }
                    reviewInteractionSectionM220517b = ReviewItem.ReviewInteractionSection.m220517b(reviewInteractionSectionM220517b, primaryDisplayString, null, null, null, null, 30, null);
                }
                arrayList.add(reviewInteractionSectionM220517b);
            }
        } else {
            arrayList = null;
        }
        return ReviewItem.m220458b(reviewItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayList, null, null, null, null, 507903, null);
    }

    /* renamed from: B3 */
    public final void m65016B3(@NotNull String targetId) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        List<ReviewsList.Review> value = this._currentReviewItem.getValue();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(value, 10));
        for (ReviewsList.Review reviewM220801b : value) {
            if (Intrinsics.m123810e(reviewM220801b.getReviewItem().getId(), targetId)) {
                reviewM220801b = ReviewsList.Review.m220801b(reviewM220801b, null, m65015A3(reviewM220801b.getReviewItem()), 1, null);
            }
            arrayList.add(reviewM220801b);
        }
        this._currentReviewItem.setValue(arrayList);
        this.isSafeToDoUpVoteThisReview = true;
    }

    /* renamed from: C3 */
    public final void m65017C3(@NotNull List<ReviewsList.Review> reviewList) {
        Intrinsics.checkNotNullParameter(reviewList, "reviewList");
        InterfaceC5597e0<List<ReviewsList.Review>> interfaceC5597e0 = this._currentReviewItem;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), reviewList)) {
        }
    }

    /* renamed from: D3 */
    public final void m65018D3(String upVoteItem) {
        this.upVoteReviewIdSet.add(upVoteItem);
        m65016B3(upVoteItem);
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<PropertyReviewData>> getState() {
        return this.state;
    }

    /* renamed from: q3 */
    public final void m65019q3(@NotNull final String upVoteItem, @NotNull ReviewUpvoteMutation reviewUpvoteMutation, @NotNull C0083j sharedUIMutationViewModel) {
        Intrinsics.checkNotNullParameter(upVoteItem, "upVoteItem");
        Intrinsics.checkNotNullParameter(reviewUpvoteMutation, "reviewUpvoteMutation");
        Intrinsics.checkNotNullParameter(sharedUIMutationViewModel, "sharedUIMutationViewModel");
        this.isSafeToDoUpVoteThisReview = false;
        C0083j.m233s3(sharedUIMutationViewModel, reviewUpvoteMutation, null, new Function1() { // from class: dj2.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22192t.m65014s3(this.f76681d, upVoteItem, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<List<ReviewsList.Review>> m65020t3() {
        return this.currentReviewItem;
    }

    /* renamed from: u3 */
    public final void m65021u3(@NotNull InterfaceC46510y0<ReviewsListQuery.Data> reviewQuery, @NotNull InterfaceC46510y0<PropertyLodgingCardQuery.Data> propertyQuery, @NotNull InterfaceC46510y0<ReviewsSummaryQuery.Data> reviewSummeryQuery, int maxReviews) {
        Intrinsics.checkNotNullParameter(reviewQuery, "reviewQuery");
        Intrinsics.checkNotNullParameter(propertyQuery, "propertyQuery");
        Intrinsics.checkNotNullParameter(reviewSummeryQuery, "reviewSummeryQuery");
        this.maxReviews = maxReviews;
        InterfaceC84046b2 interfaceC84046b2 = this.reviewJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b22 = this.propertyJob;
        if (interfaceC84046b22 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        }
        InterfaceC84046b2 interfaceC84046b23 = this.reviewSummeryJob;
        if (interfaceC84046b23 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b23, null, 1, null);
        }
        this.reviewJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(reviewQuery, null), 3, null);
        this.propertyJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(propertyQuery, null), 3, null);
        this.reviewSummeryJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(reviewSummeryQuery, null), 3, null);
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC0087n<PropertyLodgingCardQuery.Data> m65022v3() {
        return this.propertyListViewModel;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC0087n<ReviewsSummaryQuery.Data> m65023w3() {
        return this.reviewListSummeryViewModel;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC0087n<ReviewsListQuery.Data> m65024x3() {
        return this.reviewListViewModel;
    }

    @NotNull
    /* renamed from: y3 */
    public final HashSet<String> m65025y3() {
        return this.upVoteReviewIdSet;
    }

    /* renamed from: z3, reason: from getter */
    public final boolean getIsSafeToDoUpVoteThisReview() {
        return this.isSafeToDoUpVoteThisReview;
    }
}

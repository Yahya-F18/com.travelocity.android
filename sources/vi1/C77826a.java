package vi1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.PaginationInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;
import ri1.C65478d;
import ri1.LXReviewsHeaderData;
import ri1.ReviewItem;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LXReviewsViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R*\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u001aR\"\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?0>0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010\u001aR%\u0010G\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?0>0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0H8F¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, m122960d2 = {"Lvi1/a;", "Landroidx/lifecycle/d1;", "Lri1/d;", "lxReviewsUseCase", "<init>", "(Lri1/d;)V", "", "activityID", "Lmd0/u40;", "contextInput", "Lmd0/jc3;", "shoppingPath", "", "z3", "(Ljava/lang/String;Lmd0/u40;Lmd0/jc3;)V", "v3", "()V", "w3", "Lmd0/u4;", "updatedSelection", "D3", "(Lmd0/u4;)V", "d", "Lri1/d;", "Law3/e0;", "e", "Law3/e0;", "x3", "()Law3/e0;", "setSelection", "(Law3/e0;)V", "selection", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "r3", "()Ljava/lang/String;", "A3", "(Ljava/lang/String;)V", "Lmd0/fm2;", "g", "Lmd0/fm2;", "u3", "()Lmd0/fm2;", "setPagination", "(Lmd0/fm2;)V", "pagination", "h", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "B3", "(Lmd0/u40;)V", "i", "Lmd0/jc3;", "y3", "()Lmd0/jc3;", "C3", "(Lmd0/jc3;)V", "Ll7/l0;", "Lri1/e;", "j", "_lxReviewsListState", "Luz2/d;", "Lri1/a;", "k", "_lxReviewsSummary", "Law3/s0;", "l", "Law3/s0;", "t3", "()Law3/s0;", "lxReviewsSummary", "Law3/i;", "s3", "()Law3/i;", "lxReviewsListState", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vi1.a */
/* loaded from: classes18.dex */
public final class C77826a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C65478d lxReviewsUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<ActivitySelectedValueInput> selection;

    /* renamed from: f, reason: from kotlin metadata */
    public String activityID;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public PaginationInput pagination;

    /* renamed from: h, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: i, reason: from kotlin metadata */
    public jc3 shoppingPath;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<C43175l0<ReviewItem>> _lxReviewsListState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXReviewsHeaderData>> _lxReviewsSummary;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<LXReviewsHeaderData>> lxReviewsSummary;

    /* compiled from: LXReviewsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.viewmodel.LXReviewsViewModel$getReviewList$1", m123675f = "LXReviewsViewModel.kt", m123676l = {56, GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: vi1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318832d;

        /* compiled from: LXReviewsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vi1.a$a$a, reason: collision with other inner class name */
        public static final class C90251a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C77826a f318834d;

            public C90251a(C77826a c77826a) {
                this.f318834d = c77826a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C43175l0<ReviewItem> c43175l0, Continuation<? super Unit> continuation) {
                this.f318834d._lxReviewsListState.setValue(c43175l0);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C77826a.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
        
            if (((aw3.InterfaceC5604i) r12).collect(r11, r10) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f318832d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L78
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                r10 = r11
                goto L66
            L1f:
                kotlin.ResultKt.m122984b(r12)
                vi1.a r12 = vi1.C77826a.this
                ri1.d r4 = vi1.C77826a.m244706o3(r12)
                vi1.a r12 = vi1.C77826a.this
                md0.u40 r5 = r12.getContextInput()
                vi1.a r12 = vi1.C77826a.this
                java.lang.String r6 = r12.m244713r3()
                vi1.a r12 = vi1.C77826a.this
                md0.fm2 r7 = r12.getPagination()
                vi1.a r12 = vi1.C77826a.this
                aw3.e0 r12 = r12.m244719x3()
                java.lang.Object r12 = r12.getValue()
                md0.u4 r12 = (md0.ActivitySelectedValueInput) r12
                if (r12 == 0) goto L51
                java.util.List r12 = kotlin.collections.C41062e.m123518e(r12)
                if (r12 != 0) goto L4f
                goto L51
            L4f:
                r8 = r12
                goto L56
            L51:
                java.util.List r12 = kotlin.collections.C41063f.m123527n()
                goto L4f
            L56:
                vi1.a r12 = vi1.C77826a.this
                md0.jc3 r9 = r12.m244720y3()
                r11.f318832d = r3
                r10 = r11
                java.lang.Object r12 = r4.m204813b(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L66
                goto L77
            L66:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                vi1.a$a$a r11 = new vi1.a$a$a
                vi1.a r1 = vi1.C77826a.this
                r11.<init>(r1)
                r10.f318832d = r2
                java.lang.Object r11 = r12.collect(r11, r10)
                if (r11 != r0) goto L78
            L77:
                return r0
            L78:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: vi1.C77826a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXReviewsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.viewmodel.LXReviewsViewModel$getReviewSummary$1", m123675f = "LXReviewsViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 75}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: vi1.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318835d;

        /* compiled from: LXReviewsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vi1.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C77826a f318837d;

            public a(C77826a c77826a) {
                this.f318837d = c77826a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXReviewsHeaderData> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f318837d._lxReviewsSummary.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C77826a.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
        
            if (((aw3.InterfaceC5604i) r11).collect(r10, r9) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f318835d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r11)
                goto L72
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.m122984b(r11)
                r9 = r10
                goto L60
            L1f:
                kotlin.ResultKt.m122984b(r11)
                vi1.a r11 = vi1.C77826a.this
                ri1.d r4 = vi1.C77826a.m244706o3(r11)
                vi1.a r11 = vi1.C77826a.this
                md0.u40 r5 = r11.getContextInput()
                vi1.a r11 = vi1.C77826a.this
                java.lang.String r6 = r11.m244713r3()
                vi1.a r11 = vi1.C77826a.this
                aw3.e0 r11 = r11.m244719x3()
                java.lang.Object r11 = r11.getValue()
                md0.u4 r11 = (md0.ActivitySelectedValueInput) r11
                if (r11 == 0) goto L4b
                java.util.List r11 = kotlin.collections.C41062e.m123518e(r11)
                if (r11 != 0) goto L49
                goto L4b
            L49:
                r7 = r11
                goto L50
            L4b:
                java.util.List r11 = kotlin.collections.C41063f.m123527n()
                goto L49
            L50:
                vi1.a r11 = vi1.C77826a.this
                md0.jc3 r8 = r11.m244720y3()
                r10.f318835d = r3
                r9 = r10
                java.lang.Object r11 = r4.m204812a(r5, r6, r7, r8, r9)
                if (r11 != r0) goto L60
                goto L71
            L60:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                vi1.a$b$a r10 = new vi1.a$b$a
                vi1.a r1 = vi1.C77826a.this
                r10.<init>(r1)
                r9.f318835d = r2
                java.lang.Object r10 = r11.collect(r10, r9)
                if (r10 != r0) goto L72
            L71:
                return r0
            L72:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: vi1.C77826a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXReviewsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.viewmodel.LXReviewsViewModel$updateSelection$1", m123675f = "LXReviewsViewModel.kt", m123676l = {88, 94}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: vi1.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318838d;

        /* renamed from: f */
        public final /* synthetic */ ActivitySelectedValueInput f318840f;

        /* compiled from: LXReviewsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vi1.a$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C77826a f318841d;

            public a(C77826a c77826a) {
                this.f318841d = c77826a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C43175l0<ReviewItem> c43175l0, Continuation<? super Unit> continuation) {
                this.f318841d._lxReviewsListState.setValue(c43175l0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivitySelectedValueInput activitySelectedValueInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f318840f = activitySelectedValueInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C77826a.this.new c(this.f318840f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            if (((aw3.InterfaceC5604i) r12).collect(r11, r10) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f318838d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r12)
                goto L9c
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1b:
                kotlin.ResultKt.m122984b(r12)
                r10 = r11
                goto L8a
            L20:
                kotlin.ResultKt.m122984b(r12)
                vi1.a r12 = vi1.C77826a.this
                aw3.e0 r12 = r12.m244719x3()
                md0.u4 r1 = r11.f318840f
                r12.setValue(r1)
                vi1.a r12 = vi1.C77826a.this
                ri1.d r12 = vi1.C77826a.m244706o3(r12)
                r12.m204814c()
                vi1.a r12 = vi1.C77826a.this
                aw3.e0 r12 = vi1.C77826a.m244707p3(r12)
                l7.l0$d r1 = p401l7.C43175l0.INSTANCE
                l7.l0 r1 = r1.m136251a()
                r12.setValue(r1)
                vi1.a r12 = vi1.C77826a.this
                ri1.d r4 = vi1.C77826a.m244706o3(r12)
                vi1.a r12 = vi1.C77826a.this
                md0.u40 r5 = r12.getContextInput()
                vi1.a r12 = vi1.C77826a.this
                java.lang.String r6 = r12.m244713r3()
                vi1.a r12 = vi1.C77826a.this
                md0.fm2 r7 = r12.getPagination()
                vi1.a r12 = vi1.C77826a.this
                aw3.e0 r12 = r12.m244719x3()
                java.lang.Object r12 = r12.getValue()
                md0.u4 r12 = (md0.ActivitySelectedValueInput) r12
                if (r12 == 0) goto L75
                java.util.List r12 = kotlin.collections.C41062e.m123518e(r12)
                if (r12 != 0) goto L73
                goto L75
            L73:
                r8 = r12
                goto L7a
            L75:
                java.util.List r12 = kotlin.collections.C41063f.m123527n()
                goto L73
            L7a:
                vi1.a r12 = vi1.C77826a.this
                md0.jc3 r9 = r12.m244720y3()
                r11.f318838d = r3
                r10 = r11
                java.lang.Object r12 = r4.m204813b(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L8a
                goto L9b
            L8a:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                vi1.a$c$a r11 = new vi1.a$c$a
                vi1.a r1 = vi1.C77826a.this
                r11.<init>(r1)
                r10.f318838d = r2
                java.lang.Object r11 = r12.collect(r11, r10)
                if (r11 != r0) goto L9c
            L9b:
                return r0
            L9c:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: vi1.C77826a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C77826a(@NotNull C65478d lxReviewsUseCase) {
        Intrinsics.checkNotNullParameter(lxReviewsUseCase, "lxReviewsUseCase");
        this.lxReviewsUseCase = lxReviewsUseCase;
        this.selection = C5629u0.m25784a(null);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.pagination = new PaginationInput(companion.m146519c(10), companion.m146519c(0));
        this._lxReviewsListState = C5629u0.m25784a(C43175l0.INSTANCE.m136251a());
        InterfaceC5597e0<AbstractC76863d<LXReviewsHeaderData>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._lxReviewsSummary = interfaceC5597e0M25784a;
        this.lxReviewsSummary = interfaceC5597e0M25784a;
    }

    /* renamed from: A3 */
    public final void m244709A3(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.activityID = str;
    }

    /* renamed from: B3 */
    public final void m244710B3(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "<set-?>");
        this.contextInput = contextInput;
    }

    /* renamed from: C3 */
    public final void m244711C3(@NotNull jc3 jc3Var) {
        Intrinsics.checkNotNullParameter(jc3Var, "<set-?>");
        this.shoppingPath = jc3Var;
    }

    /* renamed from: D3 */
    public final void m244712D3(@NotNull ActivitySelectedValueInput updatedSelection) {
        Intrinsics.checkNotNullParameter(updatedSelection, "updatedSelection");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(updatedSelection, null), 3, null);
    }

    @NotNull
    public final ContextInput getContextInput() {
        ContextInput contextInput = this.contextInput;
        if (contextInput != null) {
            return contextInput;
        }
        Intrinsics.m123828w("contextInput");
        return null;
    }

    @NotNull
    /* renamed from: r3 */
    public final String m244713r3() {
        String str = this.activityID;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("activityID");
        return null;
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5604i<C43175l0<ReviewItem>> m244714s3() {
        return this._lxReviewsListState;
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC76863d<LXReviewsHeaderData>> m244715t3() {
        return this.lxReviewsSummary;
    }

    @NotNull
    /* renamed from: u3, reason: from getter */
    public final PaginationInput getPagination() {
        return this.pagination;
    }

    /* renamed from: v3 */
    public final void m244717v3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: w3 */
    public final void m244718w3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5597e0<ActivitySelectedValueInput> m244719x3() {
        return this.selection;
    }

    @NotNull
    /* renamed from: y3 */
    public final jc3 m244720y3() {
        jc3 jc3Var = this.shoppingPath;
        if (jc3Var != null) {
            return jc3Var;
        }
        Intrinsics.m123828w("shoppingPath");
        return null;
    }

    /* renamed from: z3 */
    public final void m244721z3(@NotNull String activityID, @NotNull ContextInput contextInput, @NotNull jc3 shoppingPath) {
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        m244709A3(activityID);
        m244710B3(contextInput);
        m244711C3(shoppingPath);
        this.selection.setValue(null);
    }
}

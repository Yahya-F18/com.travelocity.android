package bm1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingReviewQuery;
import re.BookingServicingReviewContent;
import re.BookingServicingToolbarFragment;
import uz2.AbstractC76863d;
import xl1.C83214c;
import zl1.AbstractC87981a;

/* compiled from: BookingServicingReviewVm.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lbm1/a;", "Landroidx/lifecycle/d1;", "Lxl1/c;", "getBookingServicingReviewUseCase", "<init>", "(Lxl1/c;)V", "Lre/lb;", "bookingServicingReviewContent", "Lre/pe;", "toolbar", "Lzl1/a;", "handleSuccessContent", "(Lre/lb;Lre/pe;)Lzl1/a;", "Lmd0/u40;", "context", "Lmd0/nt;", "strategy", "Lmd0/xs;", "reviewInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "makeQuery", "(Lmd0/u40;Lmd0/nt;Lmd0/xs;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxl1/c;", "Law3/e0;", "Luz2/d;", "Lcj/r$c;", "getBookingServicingReviewState", "Law3/e0;", "Law3/s0;", "_uiState", "Law3/s0;", "uiState", "getUiState", "()Law3/s0;", "", "canRetryQuery", "Z", "getCanRetryQuery", "()Z", "setCanRetryQuery", "(Z)V", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bm1.a */
/* loaded from: classes18.dex */
public class C6736a extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5625s0<AbstractC87981a> _uiState;
    private boolean canRetryQuery;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<BookingServicingReviewQuery.Data>> getBookingServicingReviewState;

    @NotNull
    private final C83214c getBookingServicingReviewUseCase;

    @NotNull
    private final InterfaceC5625s0<AbstractC87981a> uiState;

    /* compiled from: BookingServicingReviewVm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.review.presentation.vm.BookingServicingReviewVm", m123675f = "BookingServicingReviewVm.kt", m123676l = {59, Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "makeQuery")
    /* renamed from: bm1.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f35263d;

        /* renamed from: e */
        public /* synthetic */ Object f35264e;

        /* renamed from: g */
        public int f35266g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35264e = obj;
            this.f35266g |= Integer.MIN_VALUE;
            return C6736a.this.makeQuery(null, null, null, null, null, this);
        }
    }

    /* compiled from: BookingServicingReviewVm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bm1.a$b */
    public static final class b<T> implements InterfaceC5606j {
        public b() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<BookingServicingReviewQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = C6736a.this.getBookingServicingReviewState.emit(abstractC76863d, continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bm1.a$c */
    public static final class c implements InterfaceC5604i<AbstractC87981a> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f35268d;

        /* renamed from: e */
        public final /* synthetic */ C6736a f35269e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: bm1.a$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f35270d;

            /* renamed from: e */
            public final /* synthetic */ C6736a f35271e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.review.presentation.vm.BookingServicingReviewVm$special$$inlined$map$1$2", m123675f = "BookingServicingReviewVm.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: bm1.a$c$a$a, reason: collision with other inner class name */
            public static final class C89328a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f35272d;

                /* renamed from: e */
                public int f35273e;

                public C89328a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f35272d = obj;
                    this.f35273e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C6736a c6736a) {
                this.f35270d = interfaceC5606j;
                this.f35271e = c6736a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof bm1.C6736a.c.a.C89328a
                    if (r0 == 0) goto L13
                    r0 = r6
                    bm1.a$c$a$a r0 = (bm1.C6736a.c.a.C89328a) r0
                    int r1 = r0.f35273e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f35273e = r1
                    goto L18
                L13:
                    bm1.a$c$a$a r0 = new bm1.a$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f35272d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f35273e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L8b
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f35270d
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    boolean r2 = r5 instanceof uz2.AbstractC76863d.Loading
                    if (r2 == 0) goto L3f
                    zl1.a$b r4 = zl1.AbstractC87981a.b.f364112a
                    goto L82
                L3f:
                    boolean r2 = r5 instanceof uz2.AbstractC76863d.Success
                    if (r2 == 0) goto L7c
                    bm1.a r4 = r4.f35271e
                    uz2.d$c r5 = (uz2.AbstractC76863d.Success) r5
                    java.lang.Object r2 = r5.mo240752a()
                    cj.r$c r2 = (p061cj.BookingServicingReviewQuery.Data) r2
                    cj.r$a r2 = r2.getBookingServicingReview()
                    re.nb r2 = bm1.C6737b.m29130a(r2)
                    re.nb$a r2 = r2.getContent()
                    re.lb r2 = r2.getBookingServicingReviewContent()
                    java.lang.Object r5 = r5.mo240752a()
                    cj.r$c r5 = (p061cj.BookingServicingReviewQuery.Data) r5
                    cj.r$a r5 = r5.getBookingServicingReview()
                    re.nb r5 = bm1.C6737b.m29130a(r5)
                    re.nb$b r5 = r5.getToolbar()
                    if (r5 == 0) goto L76
                    re.pe r5 = r5.getBookingServicingToolbarFragment()
                    goto L77
                L76:
                    r5 = 0
                L77:
                    zl1.a r4 = bm1.C6736a.access$handleSuccessContent(r4, r2, r5)
                    goto L82
                L7c:
                    boolean r4 = r5 instanceof uz2.AbstractC76863d.Error
                    if (r4 == 0) goto L8e
                    zl1.a$a r4 = zl1.AbstractC87981a.a.f364111a
                L82:
                    r0.f35273e = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L8b
                    return r1
                L8b:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                L8e:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: bm1.C6736a.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(InterfaceC5604i interfaceC5604i, C6736a c6736a) {
            this.f35268d = interfaceC5604i;
            this.f35269e = c6736a;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC87981a> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f35268d.collect(new a(interfaceC5606j, this.f35269e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C6736a(@NotNull C83214c getBookingServicingReviewUseCase) {
        Intrinsics.checkNotNullParameter(getBookingServicingReviewUseCase, "getBookingServicingReviewUseCase");
        this.getBookingServicingReviewUseCase = getBookingServicingReviewUseCase;
        InterfaceC5597e0<AbstractC76863d<BookingServicingReviewQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this.getBookingServicingReviewState = interfaceC5597e0M25784a;
        InterfaceC5625s0<AbstractC87981a> interfaceC5625s0M25683d0 = C5608k.m25683d0(new c(interfaceC5597e0M25784a, this), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), AbstractC87981a.b.f364112a);
        this._uiState = interfaceC5625s0M25683d0;
        this.uiState = interfaceC5625s0M25683d0;
        this.canRetryQuery = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC87981a handleSuccessContent(BookingServicingReviewContent bookingServicingReviewContent, BookingServicingToolbarFragment toolbar) {
        return bookingServicingReviewContent.getBookingServicingReviewSuccess() != null ? new AbstractC87981a.Success(bookingServicingReviewContent.getBookingServicingReviewSuccess(), toolbar) : bookingServicingReviewContent.getBookingServicingErrorFragment() != null ? new AbstractC87981a.ServicingError(bookingServicingReviewContent.getBookingServicingErrorFragment(), toolbar) : AbstractC87981a.a.f364111a;
    }

    public final boolean getCanRetryQuery() {
        return this.canRetryQuery;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC87981a> getUiState() {
        return this.uiState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (((aw3.InterfaceC5604i) r11).collect(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object makeQuery(@org.jetbrains.annotations.NotNull md0.ContextInput r6, @org.jetbrains.annotations.NotNull md0.BookingServicingStrategyInput r7, @org.jetbrains.annotations.NotNull md0.BookingServicingReviewInput r8, @org.jetbrains.annotations.NotNull wz2.EnumC81214a r9, @org.jetbrains.annotations.NotNull uz2.EnumC76865f r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r5 = this;
            boolean r0 = r11 instanceof bm1.C6736a.a
            if (r0 == 0) goto L13
            r0 = r11
            bm1.a$a r0 = (bm1.C6736a.a) r0
            int r1 = r0.f35266g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35266g = r1
            goto L18
        L13:
            bm1.a$a r0 = new bm1.a$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f35264e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f35266g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r11)
            goto L64
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f35263d
            bm1.a r5 = (bm1.C6736a) r5
            kotlin.ResultKt.m122984b(r11)
            goto L51
        L3c:
            kotlin.ResultKt.m122984b(r11)
            xl1.c r11 = r5.getBookingServicingReviewUseCase
            xl1.a r2 = new xl1.a
            r2.<init>(r6, r7, r8)
            r0.f35263d = r5
            r0.f35266g = r4
            java.lang.Object r11 = r11.m262552a(r2, r9, r10, r0)
            if (r11 != r1) goto L51
            goto L63
        L51:
            aw3.i r11 = (aw3.InterfaceC5604i) r11
            bm1.a$b r6 = new bm1.a$b
            r6.<init>()
            r5 = 0
            r0.f35263d = r5
            r0.f35266g = r3
            java.lang.Object r5 = r11.collect(r6, r0)
            if (r5 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: bm1.C6736a.makeQuery(md0.u40, md0.nt, md0.xs, wz2.a, uz2.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setCanRetryQuery(boolean z14) {
        this.canRetryQuery = z14;
    }
}

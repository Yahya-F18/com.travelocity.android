package wl1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingReviewQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import uz2.InterfaceC76873n;
import wz2.EnumC81214a;
import xl1.BookingServicingReviewQueryInputs;
import xl1.InterfaceC83213b;

/* compiled from: BookingServicingReviewRepoImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lwl1/a;", "Lxl1/b;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lxl1/a;", "queryInputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "Luz2/d;", "Lcj/r$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxl1/a;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wl1.a */
/* loaded from: classes18.dex */
public final class C80026a implements InterfaceC83213b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* compiled from: BookingServicingReviewRepoImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lcj/r$c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.review.data.BookingServicingReviewRepoImpl$getData$2", m123675f = "BookingServicingReviewRepoImpl.kt", m123676l = {ConnectionResult.API_DISABLED, 29, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: wl1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends BookingServicingReviewQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330221d;

        /* renamed from: e */
        public /* synthetic */ Object f330222e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingReviewQueryInputs f330223f;

        /* renamed from: g */
        public final /* synthetic */ C80026a f330224g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f330225h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76865f f330226i;

        /* compiled from: BookingServicingReviewRepoImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wl1.a$a$a, reason: collision with other inner class name */
        public static final class C90291a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<BookingServicingReviewQuery.Data>> f330227d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90291a(InterfaceC5606j<? super AbstractC76863d<BookingServicingReviewQuery.Data>> interfaceC5606j) {
                this.f330227d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<BookingServicingReviewQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f330227d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingReviewQueryInputs bookingServicingReviewQueryInputs, C80026a c80026a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f330223f = bookingServicingReviewQueryInputs;
            this.f330224g = c80026a;
            this.f330225h = enumC81214a;
            this.f330226i = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f330223f, this.f330224g, this.f330225h, this.f330226i, continuation);
            aVar.f330222e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<BookingServicingReviewQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
        
            if (r0.collect(r1, r14) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r14.f330221d
                r11 = 3
                r1 = 1
                r2 = 2
                r12 = 0
                if (r0 == 0) goto L32
                if (r0 == r1) goto L29
                if (r0 == r2) goto L1f
                if (r0 != r11) goto L17
                kotlin.ResultKt.m122984b(r15)
                goto L92
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                java.lang.Object r0 = r14.f330222e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r15)
                r13 = r0
                r0 = r15
                goto L7c
            L29:
                java.lang.Object r0 = r14.f330222e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r15)
            L30:
                r13 = r0
                goto L49
            L32:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r0 = r14.f330222e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r3 = new uz2.d$b
                r3.<init>(r12, r12, r2, r12)
                r14.f330222e = r0
                r14.f330221d = r1
                java.lang.Object r1 = r0.emit(r3, r14)
                if (r1 != r10) goto L30
                goto L91
            L49:
                cj.r r1 = new cj.r
                xl1.a r0 = r14.f330223f
                md0.u40 r0 = r0.getContext()
                xl1.a r3 = r14.f330223f
                md0.nt r3 = r3.getStrategy()
                xl1.a r4 = r14.f330223f
                md0.xs r4 = r4.getReviewInput()
                r1.<init>(r0, r3, r4)
                wl1.a r0 = r14.f330224g
                uz2.n r0 = wl1.C80026a.m252401b(r0)
                wz2.a r3 = r14.f330225h
                uz2.f r4 = r14.f330226i
                r14.f330222e = r13
                r14.f330221d = r2
                r2 = 0
                r5 = 0
                r6 = 0
                r8 = 50
                r9 = 0
                r7 = r14
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L7c
                goto L91
            L7c:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                aw3.i r0 = aw3.C5608k.m25686f(r0)
                wl1.a$a$a r1 = new wl1.a$a$a
                r1.<init>(r13)
                r14.f330222e = r12
                r14.f330221d = r11
                java.lang.Object r0 = r0.collect(r1, r14)
                if (r0 != r10) goto L92
            L91:
                return r10
            L92:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: wl1.C80026a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends BookingServicingReviewQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<BookingServicingReviewQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    public C80026a(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    @Override // xl1.InterfaceC83213b
    /* renamed from: a */
    public Object mo252402a(@NotNull BookingServicingReviewQueryInputs bookingServicingReviewQueryInputs, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<BookingServicingReviewQuery.Data>>> continuation) {
        return C5608k.m25659J(new a(bookingServicingReviewQueryInputs, this, enumC81214a, enumC76865f, null));
    }
}

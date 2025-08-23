package fm1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import gm1.BookingServicingFlightSortAndFilterInputs;
import gm1.InterfaceC30345b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p061cj.AndroidBookingServicingFlightsSortAndFilterQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import uz2.InterfaceC76873n;
import wz2.EnumC81214a;

/* compiled from: BookingServicingFlightSortAndFilterRepoImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lfm1/a;", "Lgm1/b;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lgm1/a;", "inputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "Luz2/d;", "Lcj/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgm1/a;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fm1.a */
/* loaded from: classes18.dex */
public final class C27547a implements InterfaceC30345b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* compiled from: BookingServicingFlightSortAndFilterRepoImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lcj/a$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.sortAndFilter.flight.data.BookingServicingFlightSortAndFilterRepoImpl$getData$2", m123675f = "BookingServicingFlightSortAndFilterRepoImpl.kt", m123676l = {ConnectionResult.API_DISABLED, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    /* renamed from: fm1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends AndroidBookingServicingFlightsSortAndFilterQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f101370d;

        /* renamed from: e */
        public /* synthetic */ Object f101371e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingFlightSortAndFilterInputs f101372f;

        /* renamed from: g */
        public final /* synthetic */ C27547a f101373g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f101374h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76865f f101375i;

        /* compiled from: BookingServicingFlightSortAndFilterRepoImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fm1.a$a$a, reason: collision with other inner class name */
        public static final class C89698a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> f101376d;

            /* JADX WARN: Multi-variable type inference failed */
            public C89698a(InterfaceC5606j<? super AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> interfaceC5606j) {
                this.f101376d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f101376d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingFlightSortAndFilterInputs bookingServicingFlightSortAndFilterInputs, C27547a c27547a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f101372f = bookingServicingFlightSortAndFilterInputs;
            this.f101373g = c27547a;
            this.f101374h = enumC81214a;
            this.f101375i = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f101372f, this.f101373g, this.f101374h, this.f101375i, continuation);
            aVar.f101371e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00c6, code lost:
        
            if (r0.collect(r1, r22) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                r22 = this;
                r7 = r22
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r7.f101370d
                r11 = 3
                r1 = 1
                r2 = 2
                r12 = 0
                if (r0 == 0) goto L36
                if (r0 == r1) goto L2d
                if (r0 == r2) goto L21
                if (r0 != r11) goto L19
                kotlin.ResultKt.m122984b(r23)
                goto Lc9
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                java.lang.Object r0 = r7.f101371e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r23)
                r13 = r0
                r0 = r23
                goto Lb3
            L2d:
                java.lang.Object r0 = r7.f101371e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r23)
            L34:
                r13 = r0
                goto L4e
            L36:
                kotlin.ResultKt.m122984b(r23)
                java.lang.Object r0 = r7.f101371e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r3 = new uz2.d$b
                r3.<init>(r12, r12, r2, r12)
                r7.f101371e = r0
                r7.f101370d = r1
                java.lang.Object r1 = r0.emit(r3, r7)
                if (r1 != r10) goto L34
                goto Lc8
            L4e:
                cj.a r14 = new cj.a
                gm1.a r0 = r7.f101372f
                md0.u40 r15 = r0.getContext()
                gm1.a r0 = r7.f101372f
                java.util.List r16 = r0.m90669d()
                ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
                gm1.a r1 = r7.f101372f
                md0.db3 r1 = r1.getShoppingContext()
                ma.w0 r17 = r0.m146519c(r1)
                gm1.a r1 = r7.f101372f
                md0.ge3 r1 = r1.getShoppingSearchCriteria()
                ma.w0 r18 = r0.m146519c(r1)
                gm1.a r1 = r7.f101372f
                boolean r1 = r1.getIncludeSortAndFilterSignals()
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                ma.w0 r19 = r0.m146519c(r1)
                gm1.a r1 = r7.f101372f
                md0.o91 r1 = r1.getFlightsSearchContext()
                ma.w0 r20 = r0.m146519c(r1)
                gm1.a r1 = r7.f101372f
                java.util.List r1 = r1.m90672g()
                ma.w0 r21 = r0.m146519c(r1)
                r14.<init>(r15, r16, r17, r18, r19, r20, r21)
                fm1.a r0 = r7.f101373g
                uz2.n r0 = fm1.C27547a.m81885b(r0)
                wz2.a r3 = r7.f101374h
                uz2.f r4 = r7.f101375i
                r7.f101371e = r13
                r7.f101370d = r2
                r2 = 0
                r5 = 0
                r6 = 0
                r8 = 50
                r9 = 0
                r1 = r14
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto Lb3
                goto Lc8
            Lb3:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                aw3.i r0 = aw3.C5608k.m25686f(r0)
                fm1.a$a$a r1 = new fm1.a$a$a
                r1.<init>(r13)
                r7.f101371e = r12
                r7.f101370d = r11
                java.lang.Object r0 = r0.collect(r1, r7)
                if (r0 != r10) goto Lc9
            Lc8:
                return r10
            Lc9:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: fm1.C27547a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AndroidBookingServicingFlightsSortAndFilterQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    public C27547a(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    @Override // gm1.InterfaceC30345b
    /* renamed from: a */
    public Object mo81886a(@NotNull BookingServicingFlightSortAndFilterInputs bookingServicingFlightSortAndFilterInputs, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<AndroidBookingServicingFlightsSortAndFilterQuery.Data>>> continuation) {
        return C5608k.m25659J(new a(bookingServicingFlightSortAndFilterInputs, this, enumC81214a, enumC76865f, null));
    }
}

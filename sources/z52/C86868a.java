package z52;

import a62.InterfaceC0299d;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import h62.FlightListingsLoadedInputs;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadedQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import uz2.InterfaceC76873n;
import wz2.EnumC81214a;

/* compiled from: FlightListingsLoadedRepoImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lz52/a;", "La62/d;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lh62/b;", "inputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "Luz2/d;", "Lrr/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh62/b;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z52.a */
/* loaded from: classes19.dex */
public final class C86868a implements InterfaceC0299d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* compiled from: FlightListingsLoadedRepoImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lrr/a$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.data.repo.FlightListingsLoadedRepoImpl$getData$2", m123675f = "FlightListingsLoadedRepoImpl.kt", m123676l = {40, RequestError.NO_DEV_KEY, PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: z52.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends FlightListingsLoadedQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f358627d;

        /* renamed from: e */
        public int f358628e;

        /* renamed from: f */
        public /* synthetic */ Object f358629f;

        /* renamed from: g */
        public final /* synthetic */ FlightListingsLoadedInputs f358630g;

        /* renamed from: h */
        public final /* synthetic */ C86868a f358631h;

        /* renamed from: i */
        public final /* synthetic */ EnumC81214a f358632i;

        /* renamed from: j */
        public final /* synthetic */ EnumC76865f f358633j;

        /* compiled from: FlightListingsLoadedRepoImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z52.a$a$a, reason: collision with other inner class name */
        public static final class C90356a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<FlightListingsLoadedQuery.Data>> f358634d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90356a(InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadedQuery.Data>> interfaceC5606j) {
                this.f358634d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightListingsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f358634d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightListingsLoadedInputs flightListingsLoadedInputs, C86868a c86868a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f358630g = flightListingsLoadedInputs;
            this.f358631h = c86868a;
            this.f358632i = enumC81214a;
            this.f358633j = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f358630g, this.f358631h, this.f358632i, this.f358633j, continuation);
            aVar.f358629f = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadedQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0117, code lost:
        
            if (r0.collect(r1, r26) != r10) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instructions count: 285
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: z52.C86868a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends FlightListingsLoadedQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadedQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: FlightListingsLoadedRepoImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lrr/a$b;", "", "e", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.data.repo.FlightListingsLoadedRepoImpl$getData$3", m123675f = "FlightListingsLoadedRepoImpl.kt", m123676l = {49}, m123677m = "invokeSuspend")
    /* renamed from: z52.a$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends FlightListingsLoadedQuery.Data>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358635d;

        /* renamed from: e */
        public /* synthetic */ Object f358636e;

        /* renamed from: f */
        public /* synthetic */ Object f358637f;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadedQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            b bVar = new b(continuation);
            bVar.f358636e = interfaceC5606j;
            bVar.f358637f = th4;
            return bVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f358635d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f358636e;
                AbstractC76863d.Error error = new AbstractC76863d.Error(null, (Throwable) this.f358637f, null, null, 12, null);
                this.f358636e = null;
                this.f358635d = 1;
                if (interfaceC5606j.emit(error, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends FlightListingsLoadedQuery.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadedQuery.Data>>) interfaceC5606j, th4, continuation);
        }
    }

    public C86868a(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    @Override // a62.InterfaceC0299d
    /* renamed from: a */
    public Object mo855a(@NotNull FlightListingsLoadedInputs flightListingsLoadedInputs, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<FlightListingsLoadedQuery.Data>>> continuation) {
        return C5608k.m25688g(C5608k.m25659J(new a(flightListingsLoadedInputs, this, enumC81214a, enumC76865f, null)), new b(null));
    }
}

package w32;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import g42.FlightsInfoSiteAncillaryInput;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AncillaryJourneySelectionsInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.TravellerAncillarySelectionInput;
import md0.i91;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import x32.C81543a;
import x32.C81545c;
import y32.BagsMutationTravelerData;
import y32.InterfaceC84761b;

/* compiled from: BagsDetailsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lw32/j;", "Ly32/b;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "", "journeyContinuationId", FlightsConstants.UPSELL_OFFER_TOKEN, "Law3/i;", "Luz2/d;", "Lw32/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly32/c;", "mutationData", "Lw32/e;", "b", "(Ly32/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg42/b;", "i", "(Ljava/lang/String;Ljava/lang/String;)Lg42/b;", "input", "Lw32/d;", "j", "(Ly32/c;)Lw32/d;", "Luz2/n;", "Ltz2/g;", "Lx32/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "l", "()Lx32/c;", "responseMapper", "Lx32/a;", "d", "k", "()Lx32/a;", "mutationResponseMapper", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w32.j */
/* loaded from: classes19.dex */
public final class C78818j implements InterfaceC84761b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy responseMapper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy mutationResponseMapper;

    /* compiled from: BagsDetailsRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lw32/a;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.data.BagsDetailsRepositoryImpl$invoke$2", m123675f = "BagsDetailsRepositoryImpl.kt", m123676l = {46, 51}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w32.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78809a>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323423d;

        /* renamed from: e */
        public /* synthetic */ Object f323424e;

        /* renamed from: g */
        public final /* synthetic */ FlightsInfoSiteAncillaryInput f323426g;

        /* compiled from: BagsDetailsRepositoryImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lw32/a;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.data.BagsDetailsRepositoryImpl$invoke$2$2", m123675f = "BagsDetailsRepositoryImpl.kt", m123676l = {50}, m123677m = "invokeSuspend")
        /* renamed from: w32.j$a$a, reason: collision with other inner class name */
        public static final class C90273a extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78809a>>, Throwable, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f323427d;

            /* renamed from: e */
            public /* synthetic */ Object f323428e;

            /* renamed from: f */
            public /* synthetic */ Object f323429f;

            public C90273a(Continuation<? super C90273a> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78809a>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                C90273a c90273a = new C90273a(continuation);
                c90273a.f323428e = interfaceC5606j;
                c90273a.f323429f = th4;
                return c90273a.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f323427d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f323428e;
                    AbstractC76863d.Error error = new AbstractC76863d.Error(null, (Throwable) this.f323429f, null, null, 12, null);
                    this.f323428e = null;
                    this.f323427d = 1;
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
        }

        /* compiled from: BagsDetailsRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w32.j$a$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<? extends AbstractC78809a>> f323430d;

            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78809a>> interfaceC5606j) {
                this.f323430d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC78809a> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f323430d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w32.j$a$c */
        public static final class c implements InterfaceC5604i<AbstractC76863d<? extends AbstractC78809a>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f323431d;

            /* renamed from: e */
            public final /* synthetic */ C78818j f323432e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: w32.j$a$c$a, reason: collision with other inner class name */
            public static final class C90274a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f323433d;

                /* renamed from: e */
                public final /* synthetic */ C78818j f323434e;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.data.BagsDetailsRepositoryImpl$invoke$2$invokeSuspend$$inlined$map$1$2", m123675f = "BagsDetailsRepositoryImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: w32.j$a$c$a$a, reason: collision with other inner class name */
                public static final class C90275a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f323435d;

                    /* renamed from: e */
                    public int f323436e;

                    public C90275a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f323435d = obj;
                        this.f323436e |= Integer.MIN_VALUE;
                        return C90274a.this.emit(null, this);
                    }
                }

                public C90274a(InterfaceC5606j interfaceC5606j, C78818j c78818j) {
                    this.f323433d = interfaceC5606j;
                    this.f323434e = c78818j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof w32.C78818j.a.c.C90274a.C90275a
                        if (r0 == 0) goto L13
                        r0 = r6
                        w32.j$a$c$a$a r0 = (w32.C78818j.a.c.C90274a.C90275a) r0
                        int r1 = r0.f323436e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f323436e = r1
                        goto L18
                    L13:
                        w32.j$a$c$a$a r0 = new w32.j$a$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f323435d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f323436e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.f323433d
                        uz2.d r5 = (uz2.AbstractC76863d) r5
                        w32.j r4 = r4.f323434e
                        x32.c r4 = w32.C78818j.m247508g(r4)
                        uz2.d r4 = r4.m258221c(r5)
                        r0.f323436e = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: w32.C78818j.a.c.C90274a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i, C78818j c78818j) {
                this.f323431d = interfaceC5604i;
                this.f323432e = c78818j;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78809a>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f323431d.collect(new C90274a(interfaceC5606j, this.f323432e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f323426g = flightsInfoSiteAncillaryInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C78818j.this.new a(this.f323426g, continuation);
            aVar.f323424e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78809a>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x008a, code lost:
        
            if (r9.collect(r4, r8) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f323423d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r9)
                goto L8d
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1b:
                java.lang.Object r1 = r8.f323424e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L66
            L23:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f323424e
                r1 = r9
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kp.a r9 = new kp.a
                w32.j r4 = w32.C78818j.this
                tz2.g r4 = w32.C78818j.m247506e(r4)
                md0.u40 r4 = r4.contextInput()
                g42.b r5 = r8.f323426g
                md0.b01 r5 = r5.getAncillaryCriteria()
                g42.b r6 = r8.f323426g
                ma.w0 r6 = r6.m86004e()
                g42.b r7 = r8.f323426g
                ma.w0 r7 = r7.m86003d()
                r9.<init>(r4, r5, r6, r7)
                w32.j r4 = w32.C78818j.this
                uz2.n r4 = w32.C78818j.m247509h(r4)
                uz2.j$a r5 = new uz2.j$a
                r5.<init>()
                uz2.j r5 = r5.m240781c()
                r8.f323424e = r1
                r8.f323423d = r3
                java.lang.Object r9 = r4.mo240795a(r9, r5, r8)
                if (r9 != r0) goto L66
                goto L8c
            L66:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                w32.j r3 = w32.C78818j.this
                w32.j$a$c r4 = new w32.j$a$c
                r4.<init>(r9, r3)
                w32.j$a$a r9 = new w32.j$a$a
                r3 = 0
                r9.<init>(r3)
                aw3.i r9 = aw3.C5608k.m25688g(r4, r9)
                aw3.i r9 = aw3.C5608k.m25686f(r9)
                w32.j$a$b r4 = new w32.j$a$b
                r4.<init>(r1)
                r8.f323424e = r3
                r8.f323423d = r2
                java.lang.Object r8 = r9.collect(r4, r8)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: w32.C78818j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: BagsDetailsRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lw32/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.data.BagsDetailsRepositoryImpl$invokeMutation$2", m123675f = "BagsDetailsRepositoryImpl.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, 73}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: w32.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78813e>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323438d;

        /* renamed from: e */
        public /* synthetic */ Object f323439e;

        /* renamed from: g */
        public final /* synthetic */ BagDetailsUpdateInput f323441g;

        /* compiled from: BagsDetailsRepositoryImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lw32/e;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.data.BagsDetailsRepositoryImpl$invokeMutation$2$2", m123675f = "BagsDetailsRepositoryImpl.kt", m123676l = {72}, m123677m = "invokeSuspend")
        /* renamed from: w32.j$b$a */
        public static final class a extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78813e>>, Throwable, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f323442d;

            /* renamed from: e */
            public /* synthetic */ Object f323443e;

            /* renamed from: f */
            public /* synthetic */ Object f323444f;

            public a(Continuation<? super a> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78813e>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                a aVar = new a(continuation);
                aVar.f323443e = interfaceC5606j;
                aVar.f323444f = th4;
                return aVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f323442d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f323443e;
                    AbstractC76863d.Error error = new AbstractC76863d.Error(null, (Throwable) this.f323444f, null, null, 12, null);
                    this.f323443e = null;
                    this.f323442d = 1;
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
        }

        /* compiled from: BagsDetailsRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w32.j$b$b, reason: collision with other inner class name */
        public static final class C90276b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<? extends AbstractC78813e>> f323445d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90276b(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78813e>> interfaceC5606j) {
                this.f323445d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC78813e> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f323445d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w32.j$b$c */
        public static final class c implements InterfaceC5604i<AbstractC76863d<? extends AbstractC78813e>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f323446d;

            /* renamed from: e */
            public final /* synthetic */ C78818j f323447e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: w32.j$b$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f323448d;

                /* renamed from: e */
                public final /* synthetic */ C78818j f323449e;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.bags.data.BagsDetailsRepositoryImpl$invokeMutation$2$invokeSuspend$$inlined$map$1$2", m123675f = "BagsDetailsRepositoryImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: w32.j$b$c$a$a, reason: collision with other inner class name */
                public static final class C90277a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f323450d;

                    /* renamed from: e */
                    public int f323451e;

                    public C90277a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f323450d = obj;
                        this.f323451e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j, C78818j c78818j) {
                    this.f323448d = interfaceC5606j;
                    this.f323449e = c78818j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof w32.C78818j.b.c.a.C90277a
                        if (r0 == 0) goto L13
                        r0 = r6
                        w32.j$b$c$a$a r0 = (w32.C78818j.b.c.a.C90277a) r0
                        int r1 = r0.f323451e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f323451e = r1
                        goto L18
                    L13:
                        w32.j$b$c$a$a r0 = new w32.j$b$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f323450d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f323451e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4b
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.f323448d
                        uz2.d r5 = (uz2.AbstractC76863d) r5
                        w32.j r4 = r4.f323449e
                        x32.a r4 = w32.C78818j.m247507f(r4)
                        uz2.d r4 = r4.m258218c(r5)
                        r0.f323451e = r3
                        java.lang.Object r4 = r6.emit(r4, r0)
                        if (r4 != r1) goto L4b
                        return r1
                    L4b:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: w32.C78818j.b.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i, C78818j c78818j) {
                this.f323446d = interfaceC5604i;
                this.f323447e = c78818j;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78813e>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f323446d.collect(new a(interfaceC5606j, this.f323447e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BagDetailsUpdateInput bagDetailsUpdateInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f323441g = bagDetailsUpdateInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C78818j.this.new b(this.f323441g, continuation);
            bVar.f323439e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AbstractC78813e>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x008a, code lost:
        
            if (r10.collect(r3, r7) == r0) goto L15;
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
                int r1 = r10.f323438d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r11)
                goto L8d
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1b:
                java.lang.Object r1 = r10.f323439e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r11)
                r7 = r10
                goto L66
            L24:
                kotlin.ResultKt.m122984b(r11)
                java.lang.Object r11 = r10.f323439e
                r1 = r11
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                w32.j r11 = w32.C78818j.this
                uz2.n r4 = w32.C78818j.m247509h(r11)
                cr.c r5 = new cr.c
                w32.j r11 = w32.C78818j.this
                tz2.g r11 = w32.C78818j.m247506e(r11)
                md0.u40 r11 = r11.contextInput()
                w32.d r6 = r10.f323441g
                md0.u21 r6 = r6.getDetailAncillaryUpdateCriteriaInput()
                w32.d r7 = r10.f323441g
                ma.w0 r7 = r7.m247484b()
                ma.w0$b r8 = ma.AbstractC46506w0.INSTANCE
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                ma.w0$c r8 = r8.m146518b(r9)
                r5.<init>(r11, r6, r7, r8)
                r10.f323439e = r1
                r10.f323438d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = uz2.InterfaceC76873n.a.m240801c(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L66
                goto L8c
            L66:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                w32.j r10 = w32.C78818j.this
                w32.j$b$c r3 = new w32.j$b$c
                r3.<init>(r11, r10)
                w32.j$b$a r10 = new w32.j$b$a
                r11 = 0
                r10.<init>(r11)
                aw3.i r10 = aw3.C5608k.m25688g(r3, r10)
                aw3.i r10 = aw3.C5608k.m25686f(r10)
                w32.j$b$b r3 = new w32.j$b$b
                r3.<init>(r1)
                r7.f323439e = r11
                r7.f323438d = r2
                java.lang.Object r10 = r10.collect(r3, r7)
                if (r10 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: w32.C78818j.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C78818j(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.responseMapper = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: w32.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78818j.m247511n();
            }
        });
        this.mutationResponseMapper = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: w32.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78818j.m247510m();
            }
        });
    }

    /* renamed from: m */
    public static final C81543a m247510m() {
        return new C81543a();
    }

    /* renamed from: n */
    public static final C81545c m247511n() {
        return new C81545c();
    }

    @Override // y32.InterfaceC84761b
    /* renamed from: a */
    public Object mo247512a(@NotNull String str, String str2, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC78809a>>> continuation) {
        return C5608k.m25659J(new a(m247514i(str, str2), null));
    }

    @Override // y32.InterfaceC84761b
    /* renamed from: b */
    public Object mo247513b(@NotNull BagsMutationTravelerData bagsMutationTravelerData, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends AbstractC78813e>>> continuation) {
        return C5608k.m25659J(new b(m247515j(bagsMutationTravelerData), null));
    }

    /* renamed from: i */
    public final FlightsInfoSiteAncillaryInput m247514i(String journeyContinuationId, String upsellOfferToken) {
        p01 p01Var = p01.f197415h;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightsInfoSiteAncillaryInput(new FlightsAncillaryCriteriaInput(null, null, null, null, p01Var, null, null, journeyContinuationId, companion.m146519c(upsellOfferToken), OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null), null, companion.m146518b(i91.f192828g), 2, null);
    }

    /* renamed from: j */
    public final BagDetailsUpdateInput m247515j(BagsMutationTravelerData input) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        HashMap<Integer, List<TravellerAncillarySelectionInput>> mapM266787c = input.m266787c();
        ArrayList arrayList = new ArrayList(mapM266787c.size());
        for (Map.Entry<Integer, List<TravellerAncillarySelectionInput>> entry : mapM266787c.entrySet()) {
            arrayList.add(new AncillaryJourneySelectionsInput(entry.getKey().intValue(), null, entry.getValue(), 2, null));
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        String journeyContinuationId = input.getJourneyContinuationId();
        return new BagDetailsUpdateInput(new FlightsDetailAncillaryUpdateCriteriaInput(C41063f.m123527n(), abstractC46506w0M146519c, null, AbstractC46506w0.INSTANCE.m146518b(p01.f197415h), null, null, journeyContinuationId, input.getSelectedOfferToken(), 52, null), null, 2, null);
    }

    /* renamed from: k */
    public final C81543a m247516k() {
        return (C81543a) this.mutationResponseMapper.getValue();
    }

    /* renamed from: l */
    public final C81545c m247517l() {
        return (C81545c) this.responseMapper.getValue();
    }
}

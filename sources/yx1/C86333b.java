package yx1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import by1.DealsTrackingToggleActionInput;
import by1.DealsTrackingToggleData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ey1.InterfaceC26106b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import v30.CreateDealsTrackingMutation;
import v30.DealsTrackingInsightsQuery;
import v30.DisableDealsTrackingMutation;
import v30.UpdateDealsTrackingMutation;
import xv3.C84060e1;

/* compiled from: DealsToggleRepository.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J%\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J%\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, m122960d2 = {"Lyx1/b;", "Lyx1/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "Ley1/b;", "Lv30/b$b;", "Lby1/c;", "toggleQueryMapper", "Lv30/a$c;", "createResponseMapper", "Lv30/d$b;", "updateResponseMapper", "Lv30/c$b;", "disableResponseMapper", "<init>", "(Luz2/n;Ltz2/g;Ley1/b;Ley1/b;Ley1/b;Ley1/b;)V", "Lby1/a;", "input", "Law3/i;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lby1/a;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", "Luz2/n;", "Ltz2/g;", "Ley1/b;", "e", PhoneLaunchActivity.TAG, "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yx1.b */
/* loaded from: classes18.dex */
public final class C86333b implements InterfaceC86332a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26106b<DealsTrackingInsightsQuery.Data, DealsTrackingToggleData> toggleQueryMapper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26106b<CreateDealsTrackingMutation.Data, DealsTrackingToggleData> createResponseMapper;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26106b<UpdateDealsTrackingMutation.Data, DealsTrackingToggleData> updateResponseMapper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26106b<DisableDealsTrackingMutation.Data, DealsTrackingToggleData> disableResponseMapper;

    /* compiled from: DealsToggleRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lby1/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.data.DealsToggleRepositoryImpl$createSubscription$1", m123675f = "DealsToggleRepository.kt", m123676l = {91, 92, 108}, m123677m = "invokeSuspend")
    /* renamed from: yx1.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f356281d;

        /* renamed from: e */
        public /* synthetic */ Object f356282e;

        /* renamed from: g */
        public final /* synthetic */ DealsTrackingToggleActionInput f356284g;

        /* compiled from: DealsToggleRepository.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yx1.b$a$a, reason: collision with other inner class name */
        public static final class C90348a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<DealsTrackingToggleData>> f356285d;

            /* renamed from: e */
            public final /* synthetic */ C86333b f356286e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90348a(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, C86333b c86333b) {
                this.f356285d = interfaceC5606j;
                this.f356286e = c86333b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CreateDealsTrackingMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f356285d.emit(this.f356286e.createResponseMapper.mo77404b(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DealsTrackingToggleActionInput dealsTrackingToggleActionInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f356284g = dealsTrackingToggleActionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C86333b.this.new a(this.f356284g, continuation);
            aVar.f356282e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00af, code lost:
        
            if (r14.collect(r15, r9) != r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f356281d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L31
                if (r1 == r3) goto L29
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r15)
                goto Lb2
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1f:
                java.lang.Object r1 = r14.f356282e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                r9 = r14
                goto L9a
            L29:
                java.lang.Object r1 = r14.f356282e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                goto L49
            L31:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r15 = r14.f356282e
                aw3.j r15 = (aw3.InterfaceC5606j) r15
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r14.f356282e = r15
                r14.f356281d = r3
                java.lang.Object r1 = r15.emit(r1, r14)
                if (r1 != r0) goto L48
                goto Lb1
            L48:
                r1 = r15
            L49:
                yx1.b r15 = yx1.C86333b.this
                uz2.n r6 = yx1.C86333b.m270977h(r15)
                v30.a r7 = new v30.a
                yx1.b r15 = yx1.C86333b.this
                tz2.g r15 = yx1.C86333b.m270974e(r15)
                md0.u40 r15 = r15.contextInput()
                md0.pd0 r3 = new md0.pd0
                md0.bw2 r8 = new md0.bw2
                ma.w0$b r9 = ma.AbstractC46506w0.INSTANCE
                by1.a r10 = r14.f356284g
                ma.w0 r10 = r10.m30482d()
                by1.a r11 = r14.f356284g
                ma.w0 r11 = r11.m30481c()
                by1.a r12 = r14.f356284g
                java.util.List r12 = r12.m30485g()
                md0.gw2 r13 = new md0.gw2
                r13.<init>(r11, r10, r12)
                ma.w0$c r9 = r9.m146518b(r13)
                r8.<init>(r9)
                by1.a r9 = r14.f356284g
                ma.w0 r9 = r9.m30483e()
                r3.<init>(r8, r9)
                r7.<init>(r15, r3)
                r14.f356282e = r1
                r14.f356281d = r4
                r8 = 0
                r10 = 2
                r11 = 0
                r9 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240801c(r6, r7, r8, r9, r10, r11)
                if (r15 != r0) goto L9a
                goto Lb1
            L9a:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                aw3.i r14 = aw3.C5608k.m25686f(r15)
                yx1.b$a$a r15 = new yx1.b$a$a
                yx1.b r3 = yx1.C86333b.this
                r15.<init>(r1, r3)
                r9.f356282e = r5
                r9.f356281d = r2
                java.lang.Object r14 = r14.collect(r15, r9)
                if (r14 != r0) goto Lb2
            Lb1:
                return r0
            Lb2:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: yx1.C86333b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: DealsToggleRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lby1/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.data.DealsToggleRepositoryImpl$disableSubscription$1", m123675f = "DealsToggleRepository.kt", m123676l = {156, 157, 164}, m123677m = "invokeSuspend")
    /* renamed from: yx1.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f356287d;

        /* renamed from: e */
        public /* synthetic */ Object f356288e;

        /* renamed from: g */
        public final /* synthetic */ DealsTrackingToggleActionInput f356290g;

        /* compiled from: DealsToggleRepository.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yx1.b$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<DealsTrackingToggleData>> f356291d;

            /* renamed from: e */
            public final /* synthetic */ C86333b f356292e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, C86333b c86333b) {
                this.f356291d = interfaceC5606j;
                this.f356292e = c86333b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<DisableDealsTrackingMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f356291d.emit(this.f356292e.disableResponseMapper.mo77404b(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DealsTrackingToggleActionInput dealsTrackingToggleActionInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f356290g = dealsTrackingToggleActionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C86333b.this.new b(this.f356290g, continuation);
            bVar.f356288e = obj;
            return bVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
        
            if (r12.collect(r13, r9) != r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f356287d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r3) goto L28
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r13)
                goto L99
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1f:
                java.lang.Object r1 = r12.f356288e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r13)
                r9 = r12
                goto L81
            L28:
                java.lang.Object r1 = r12.f356288e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r13)
                goto L48
            L30:
                kotlin.ResultKt.m122984b(r13)
                java.lang.Object r13 = r12.f356288e
                aw3.j r13 = (aw3.InterfaceC5606j) r13
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r12.f356288e = r13
                r12.f356287d = r3
                java.lang.Object r1 = r13.emit(r1, r12)
                if (r1 != r0) goto L47
                goto L98
            L47:
                r1 = r13
            L48:
                yx1.b r13 = yx1.C86333b.this
                uz2.n r6 = yx1.C86333b.m270977h(r13)
                v30.c r7 = new v30.c
                yx1.b r13 = yx1.C86333b.this
                tz2.g r13 = yx1.C86333b.m270974e(r13)
                md0.u40 r13 = r13.contextInput()
                md0.fh0 r3 = new md0.fh0
                by1.a r8 = r12.f356290g
                ma.w0 r8 = r8.m30484f()
                java.lang.Object r8 = r8.m146515a()
                java.lang.String r8 = (java.lang.String) r8
                if (r8 != 0) goto L6c
                java.lang.String r8 = ""
            L6c:
                r3.<init>(r8)
                r7.<init>(r13, r3)
                r12.f356288e = r1
                r12.f356287d = r4
                r8 = 0
                r10 = 2
                r11 = 0
                r9 = r12
                java.lang.Object r13 = uz2.InterfaceC76873n.a.m240801c(r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L81
                goto L98
            L81:
                aw3.i r13 = (aw3.InterfaceC5604i) r13
                aw3.i r12 = aw3.C5608k.m25686f(r13)
                yx1.b$b$a r13 = new yx1.b$b$a
                yx1.b r3 = yx1.C86333b.this
                r13.<init>(r1, r3)
                r9.f356288e = r5
                r9.f356287d = r2
                java.lang.Object r12 = r12.collect(r13, r9)
                if (r12 != r0) goto L99
            L98:
                return r0
            L99:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: yx1.C86333b.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: DealsToggleRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lby1/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.data.DealsToggleRepositoryImpl$fetchToggle$1", m123675f = "DealsToggleRepository.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, 78}, m123677m = "invokeSuspend")
    /* renamed from: yx1.b$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f356293d;

        /* renamed from: e */
        public /* synthetic */ Object f356294e;

        /* renamed from: g */
        public final /* synthetic */ DealsTrackingToggleActionInput f356296g;

        /* compiled from: DealsToggleRepository.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yx1.b$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<DealsTrackingToggleData>> f356297d;

            /* renamed from: e */
            public final /* synthetic */ C86333b f356298e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, C86333b c86333b) {
                this.f356297d = interfaceC5606j;
                this.f356298e = c86333b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<DealsTrackingInsightsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f356297d.emit(this.f356298e.toggleQueryMapper.mo77404b(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DealsTrackingToggleActionInput dealsTrackingToggleActionInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f356296g = dealsTrackingToggleActionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C86333b.this.new c(this.f356296g, continuation);
            cVar.f356294e = obj;
            return cVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b7, code lost:
        
            if (r0.collect(r1, r16) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                r16 = this;
                r7 = r16
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r7.f356293d
                r11 = 3
                r1 = 1
                r2 = 2
                r12 = 0
                if (r0 == 0) goto L36
                if (r0 == r1) goto L2d
                if (r0 == r2) goto L21
                if (r0 != r11) goto L19
                kotlin.ResultKt.m122984b(r17)
                goto Lba
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                java.lang.Object r0 = r7.f356294e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r17)
                r13 = r0
                r0 = r17
                goto La2
            L2d:
                java.lang.Object r0 = r7.f356294e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r17)
            L34:
                r13 = r0
                goto L4d
            L36:
                kotlin.ResultKt.m122984b(r17)
                java.lang.Object r0 = r7.f356294e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r3 = new uz2.d$b
                r3.<init>(r12, r12, r2, r12)
                r7.f356294e = r0
                r7.f356293d = r1
                java.lang.Object r1 = r0.emit(r3, r7)
                if (r1 != r10) goto L34
                goto Lb9
            L4d:
                yx1.b r0 = yx1.C86333b.this
                uz2.n r0 = yx1.C86333b.m270977h(r0)
                v30.b r1 = new v30.b
                yx1.b r3 = yx1.C86333b.this
                tz2.g r3 = yx1.C86333b.m270974e(r3)
                md0.u40 r3 = r3.contextInput()
                md0.pd0 r4 = new md0.pd0
                md0.bw2 r5 = new md0.bw2
                ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
                by1.a r8 = r7.f356296g
                ma.w0 r8 = r8.m30482d()
                by1.a r9 = r7.f356296g
                ma.w0 r9 = r9.m30481c()
                by1.a r14 = r7.f356296g
                java.util.List r14 = r14.m30485g()
                md0.gw2 r15 = new md0.gw2
                r15.<init>(r9, r8, r14)
                ma.w0$c r6 = r6.m146518b(r15)
                r5.<init>(r6)
                by1.a r6 = r7.f356296g
                ma.w0 r6 = r6.m30483e()
                r4.<init>(r5, r6)
                r1.<init>(r3, r4)
                r7.f356294e = r13
                r7.f356293d = r2
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r8 = 62
                r9 = 0
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto La2
                goto Lb9
            La2:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                aw3.i r0 = aw3.C5608k.m25686f(r0)
                yx1.b$c$a r1 = new yx1.b$c$a
                yx1.b r2 = yx1.C86333b.this
                r1.<init>(r13, r2)
                r7.f356294e = r12
                r7.f356293d = r11
                java.lang.Object r0 = r0.collect(r1, r7)
                if (r0 != r10) goto Lba
            Lb9:
                return r10
            Lba:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: yx1.C86333b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: DealsToggleRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lby1/c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.trackingToggle.data.DealsToggleRepositoryImpl$updateSubscription$1", m123675f = "DealsToggleRepository.kt", m123676l = {121, 122, 143}, m123677m = "invokeSuspend")
    /* renamed from: yx1.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f356299d;

        /* renamed from: e */
        public /* synthetic */ Object f356300e;

        /* renamed from: g */
        public final /* synthetic */ DealsTrackingToggleActionInput f356302g;

        /* compiled from: DealsToggleRepository.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yx1.b$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<DealsTrackingToggleData>> f356303d;

            /* renamed from: e */
            public final /* synthetic */ C86333b f356304e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, C86333b c86333b) {
                this.f356303d = interfaceC5606j;
                this.f356304e = c86333b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<UpdateDealsTrackingMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f356303d.emit(this.f356304e.updateResponseMapper.mo77404b(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(DealsTrackingToggleActionInput dealsTrackingToggleActionInput, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f356302g = dealsTrackingToggleActionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C86333b.this.new d(this.f356302g, continuation);
            dVar.f356300e = obj;
            return dVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00ca, code lost:
        
            if (r14.collect(r15, r9) != r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f356299d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L31
                if (r1 == r3) goto L29
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r15)
                goto Lcd
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1f:
                java.lang.Object r1 = r14.f356300e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                r9 = r14
                goto Lb5
            L29:
                java.lang.Object r1 = r14.f356300e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                goto L4a
            L31:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r15 = r14.f356300e
                aw3.j r15 = (aw3.InterfaceC5606j) r15
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r14.f356300e = r15
                r14.f356299d = r3
                java.lang.Object r1 = r15.emit(r1, r14)
                if (r1 != r0) goto L49
                goto Lcc
            L49:
                r1 = r15
            L4a:
                yx1.b r15 = yx1.C86333b.this
                uz2.n r6 = yx1.C86333b.m270977h(r15)
                yx1.b r15 = yx1.C86333b.this
                tz2.g r15 = yx1.C86333b.m270974e(r15)
                md0.u40 r15 = r15.contextInput()
                md0.yy4 r3 = new md0.yy4
                by1.a r7 = r14.f356302g
                ma.w0 r7 = r7.m30484f()
                java.lang.Object r7 = r7.m146515a()
                java.lang.String r7 = (java.lang.String) r7
                if (r7 != 0) goto L6c
                java.lang.String r7 = ""
            L6c:
                r3.<init>(r7)
                ma.w0$b r7 = ma.AbstractC46506w0.INSTANCE
                md0.pd0 r8 = new md0.pd0
                md0.bw2 r9 = new md0.bw2
                by1.a r10 = r14.f356302g
                ma.w0 r10 = r10.m30482d()
                by1.a r11 = r14.f356302g
                ma.w0 r11 = r11.m30481c()
                by1.a r12 = r14.f356302g
                java.util.List r12 = r12.m30485g()
                md0.gw2 r13 = new md0.gw2
                r13.<init>(r11, r10, r12)
                ma.w0$c r10 = r7.m146518b(r13)
                r9.<init>(r10)
                by1.a r10 = r14.f356302g
                ma.w0 r10 = r10.m30483e()
                r8.<init>(r9, r10)
                ma.w0$c r7 = r7.m146518b(r8)
                r8 = r7
                v30.d r7 = new v30.d
                r7.<init>(r3, r15, r8)
                r14.f356300e = r1
                r14.f356299d = r4
                r8 = 0
                r10 = 2
                r11 = 0
                r9 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240801c(r6, r7, r8, r9, r10, r11)
                if (r15 != r0) goto Lb5
                goto Lcc
            Lb5:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                aw3.i r14 = aw3.C5608k.m25686f(r15)
                yx1.b$d$a r15 = new yx1.b$d$a
                yx1.b r3 = yx1.C86333b.this
                r15.<init>(r1, r3)
                r9.f356300e = r5
                r9.f356299d = r2
                java.lang.Object r14 = r14.collect(r15, r9)
                if (r14 != r0) goto Lcd
            Lcc:
                return r0
            Lcd:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: yx1.C86333b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends DealsTrackingToggleData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<DealsTrackingToggleData>>) interfaceC5606j, continuation);
        }
    }

    public C86333b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider, @NotNull InterfaceC26106b<DealsTrackingInsightsQuery.Data, DealsTrackingToggleData> toggleQueryMapper, @NotNull InterfaceC26106b<CreateDealsTrackingMutation.Data, DealsTrackingToggleData> createResponseMapper, @NotNull InterfaceC26106b<UpdateDealsTrackingMutation.Data, DealsTrackingToggleData> updateResponseMapper, @NotNull InterfaceC26106b<DisableDealsTrackingMutation.Data, DealsTrackingToggleData> disableResponseMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(toggleQueryMapper, "toggleQueryMapper");
        Intrinsics.checkNotNullParameter(createResponseMapper, "createResponseMapper");
        Intrinsics.checkNotNullParameter(updateResponseMapper, "updateResponseMapper");
        Intrinsics.checkNotNullParameter(disableResponseMapper, "disableResponseMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.toggleQueryMapper = toggleQueryMapper;
        this.createResponseMapper = createResponseMapper;
        this.updateResponseMapper = updateResponseMapper;
        this.disableResponseMapper = disableResponseMapper;
    }

    @Override // yx1.InterfaceC86332a
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<AbstractC76863d<DealsTrackingToggleData>> mo270970a(@NotNull DealsTrackingToggleActionInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C5608k.m25663N(C5608k.m25659J(new a(input, null)), C84060e1.m264496c());
    }

    @Override // yx1.InterfaceC86332a
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<AbstractC76863d<DealsTrackingToggleData>> mo270971b(@NotNull DealsTrackingToggleActionInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C5608k.m25663N(C5608k.m25659J(new d(input, null)), C84060e1.m264496c());
    }

    @Override // yx1.InterfaceC86332a
    @NotNull
    /* renamed from: c */
    public InterfaceC5604i<AbstractC76863d<DealsTrackingToggleData>> mo270972c(@NotNull DealsTrackingToggleActionInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C5608k.m25663N(C5608k.m25659J(new c(input, null)), C84060e1.m264496c());
    }

    @Override // yx1.InterfaceC86332a
    @NotNull
    /* renamed from: d */
    public InterfaceC5604i<AbstractC76863d<DealsTrackingToggleData>> mo270973d(@NotNull DealsTrackingToggleActionInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C5608k.m25663N(C5608k.m25659J(new b(input, null)), C84060e1.m264496c());
    }
}

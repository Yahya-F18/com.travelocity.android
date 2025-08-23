package go1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import ho1.C32543a;
import io1.InterfaceC35186a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.SelectPaymentMethodRequestInput;
import md0.UpdatePaymentMethodMutationRequestInput;
import ni.SelectPaymentMethodMutation;
import ni.UpdatePaymentMethodMutation;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.AbstractC84087k0;

/* compiled from: PaymentRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r0\f2\u0006\u0010\u000b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lgo1/b;", "Lio1/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "Lxv3/k0;", "dispatcher", "<init>", "(Luz2/n;Ltz2/g;Lxv3/k0;)V", "Lmd0/i93;", "input", "Law3/i;", "Luz2/d;", "Lni/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/i93;)Law3/i;", "Lmd0/cz4;", "Lni/d$b;", "b", "(Lmd0/cz4;)Law3/i;", "Luz2/n;", "Ltz2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/k0;", "Lho1/a;", "d", "Lkotlin/Lazy;", "h", "()Lho1/a;", "responseMapper", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go1.b */
/* loaded from: classes18.dex */
public final class C30501b implements InterfaceC35186a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy responseMapper;

    /* compiled from: PaymentRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lni/d$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.data.PaymentRepositoryImpl$submitPaymentForm$1", m123675f = "PaymentRepositoryImpl.kt", m123676l = {51, 52, 59}, m123677m = "invokeSuspend")
    /* renamed from: go1.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends UpdatePaymentMethodMutation.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f113949d;

        /* renamed from: e */
        public /* synthetic */ Object f113950e;

        /* renamed from: g */
        public final /* synthetic */ UpdatePaymentMethodMutationRequestInput f113952g;

        /* compiled from: PaymentRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: go1.b$a$a, reason: collision with other inner class name */
        public static final class C89729a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<UpdatePaymentMethodMutation.Data>> f113953d;

            /* JADX WARN: Multi-variable type inference failed */
            public C89729a(InterfaceC5606j<? super AbstractC76863d<UpdatePaymentMethodMutation.Data>> interfaceC5606j) {
                this.f113953d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<UpdatePaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f113953d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(UpdatePaymentMethodMutationRequestInput updatePaymentMethodMutationRequestInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f113952g = updatePaymentMethodMutationRequestInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C30501b.this.new a(this.f113952g, continuation);
            aVar.f113950e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<UpdatePaymentMethodMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
        
            if (r9.collect(r3, r8) != r0) goto L22;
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
                int r1 = r8.f113949d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r9)
                goto L8d
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1f:
                java.lang.Object r1 = r8.f113950e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L6d
            L27:
                java.lang.Object r1 = r8.f113950e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L47
            L2f:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f113950e
                aw3.j r9 = (aw3.InterfaceC5606j) r9
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r8.f113950e = r9
                r8.f113949d = r3
                java.lang.Object r1 = r9.emit(r1, r8)
                if (r1 != r0) goto L46
                goto L8c
            L46:
                r1 = r9
            L47:
                go1.b r9 = go1.C30501b.this
                uz2.n r9 = go1.C30501b.m91012g(r9)
                go1.b r3 = go1.C30501b.this
                tz2.g r3 = go1.C30501b.m91009d(r3)
                md0.u40 r3 = r3.contextInput()
                ni.d r6 = new ni.d
                md0.cz4 r7 = r8.f113952g
                r6.<init>(r7, r3)
                java.util.List r3 = kotlin.collections.C41063f.m123527n()
                r8.f113950e = r1
                r8.f113949d = r4
                java.lang.Object r9 = r9.mo240797c(r6, r3, r5, r8)
                if (r9 != r0) goto L6d
                goto L8c
            L6d:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                go1.b r3 = go1.C30501b.this
                xv3.k0 r3 = go1.C30501b.m91010e(r3)
                aw3.i r9 = aw3.C5608k.m25663N(r9, r3)
                aw3.i r9 = aw3.C5608k.m25686f(r9)
                go1.b$a$a r3 = new go1.b$a$a
                r3.<init>(r1)
                r8.f113950e = r5
                r8.f113949d = r2
                java.lang.Object r8 = r9.collect(r3, r8)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: go1.C30501b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends UpdatePaymentMethodMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<UpdatePaymentMethodMutation.Data>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: PaymentRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lni/c$e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.data.PaymentRepositoryImpl$updateFOP$1", m123675f = "PaymentRepositoryImpl.kt", m123676l = {36, PinConfig.BITMAP_LENGTH_DP, 44}, m123677m = "invokeSuspend")
    /* renamed from: go1.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends SelectPaymentMethodMutation.SelectPaymentMethod>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f113954d;

        /* renamed from: e */
        public /* synthetic */ Object f113955e;

        /* renamed from: g */
        public final /* synthetic */ SelectPaymentMethodRequestInput f113957g;

        /* compiled from: PaymentRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: go1.b$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>> f113958d;

            /* renamed from: e */
            public final /* synthetic */ C30501b f113959e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>> interfaceC5606j, C30501b c30501b) {
                this.f113958d = interfaceC5606j;
                this.f113959e = c30501b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<SelectPaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f113958d.emit(this.f113959e.m91016h().m96377c(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SelectPaymentMethodRequestInput selectPaymentMethodRequestInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f113957g = selectPaymentMethodRequestInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C30501b.this.new b(this.f113957g, continuation);
            bVar.f113955e = obj;
            return bVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0092, code lost:
        
            if (r9.collect(r3, r8) != r0) goto L22;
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
                int r1 = r8.f113954d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r9)
                goto L95
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1f:
                java.lang.Object r1 = r8.f113955e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L73
            L27:
                java.lang.Object r1 = r8.f113955e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L47
            L2f:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f113955e
                aw3.j r9 = (aw3.InterfaceC5606j) r9
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r8.f113955e = r9
                r8.f113954d = r3
                java.lang.Object r1 = r9.emit(r1, r8)
                if (r1 != r0) goto L46
                goto L94
            L46:
                r1 = r9
            L47:
                go1.b r9 = go1.C30501b.this
                uz2.n r9 = go1.C30501b.m91012g(r9)
                ni.c r3 = new ni.c
                ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
                go1.b r7 = go1.C30501b.this
                tz2.g r7 = go1.C30501b.m91009d(r7)
                md0.u40 r7 = r7.contextInput()
                ma.w0$c r6 = r6.m146518b(r7)
                md0.i93 r7 = r8.f113957g
                r3.<init>(r6, r7)
                java.util.List r6 = kotlin.collections.C41063f.m123527n()
                r8.f113955e = r1
                r8.f113954d = r4
                java.lang.Object r9 = r9.mo240797c(r3, r6, r5, r8)
                if (r9 != r0) goto L73
                goto L94
            L73:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                go1.b r3 = go1.C30501b.this
                xv3.k0 r3 = go1.C30501b.m91010e(r3)
                aw3.i r9 = aw3.C5608k.m25663N(r9, r3)
                aw3.i r9 = aw3.C5608k.m25686f(r9)
                go1.b$b$a r3 = new go1.b$b$a
                go1.b r4 = go1.C30501b.this
                r3.<init>(r1, r4)
                r8.f113955e = r5
                r8.f113954d = r2
                java.lang.Object r8 = r9.collect(r3, r8)
                if (r8 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: go1.C30501b.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends SelectPaymentMethodMutation.SelectPaymentMethod>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>>) interfaceC5606j, continuation);
        }
    }

    public C30501b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.dispatcher = dispatcher;
        this.responseMapper = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: go1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30501b.m91013i();
            }
        });
    }

    /* renamed from: i */
    public static final C32543a m91013i() {
        return new C32543a();
    }

    @Override // io1.InterfaceC35186a
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>> mo91014a(@NotNull SelectPaymentMethodRequestInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C5608k.m25659J(new b(input, null));
    }

    @Override // io1.InterfaceC35186a
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<AbstractC76863d<UpdatePaymentMethodMutation.Data>> mo91015b(@NotNull UpdatePaymentMethodMutationRequestInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return C5608k.m25659J(new a(input, null));
    }

    /* renamed from: h */
    public final C32543a m91016h() {
        return (C32543a) this.responseMapper.getValue();
    }
}

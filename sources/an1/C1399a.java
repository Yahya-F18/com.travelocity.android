package an1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bn1.InterfaceC6751a;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ApplyPaymentMethodRequestInput;
import md0.RemovePaymentMethodRequestInput;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import ve.ApplyPaymentMethodMutation;
import ve.RemovePaymentMethodMutation;
import xv3.AbstractC84087k0;

/* compiled from: GiftCardModuleRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r0\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lan1/a;", "Lbn1/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "Lxv3/k0;", "dispatcher", "<init>", "(Luz2/n;Ltz2/g;Lxv3/k0;)V", "Lmd0/yl;", "applyPaymentMethodRequestInput", "Law3/i;", "Luz2/d;", "Lve/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/yl;)Law3/i;", "Lmd0/d53;", "removePaymentMethodRequestInput", "Lve/c$c;", "b", "(Lmd0/d53;)Law3/i;", "Luz2/n;", "Ltz2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/k0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: an1.a */
/* loaded from: classes18.dex */
public final class C1399a implements InterfaceC6751a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* compiled from: GiftCardModuleRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lve/a$d;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.data.GiftCardModuleRepositoryImpl$applyGiftCard$1", m123675f = "GiftCardModuleRepositoryImpl.kt", m123676l = {32, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, 40}, m123677m = "invokeSuspend")
    /* renamed from: an1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends ApplyPaymentMethodMutation.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6975d;

        /* renamed from: e */
        public /* synthetic */ Object f6976e;

        /* renamed from: g */
        public final /* synthetic */ ApplyPaymentMethodRequestInput f6978g;

        /* compiled from: GiftCardModuleRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: an1.a$a$a, reason: collision with other inner class name */
        public static final class C89058a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<ApplyPaymentMethodMutation.Data>> f6979d;

            /* JADX WARN: Multi-variable type inference failed */
            public C89058a(InterfaceC5606j<? super AbstractC76863d<ApplyPaymentMethodMutation.Data>> interfaceC5606j) {
                this.f6979d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ApplyPaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f6979d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ApplyPaymentMethodRequestInput applyPaymentMethodRequestInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6978g = applyPaymentMethodRequestInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C1399a.this.new a(this.f6978g, continuation);
            aVar.f6976e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<ApplyPaymentMethodMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0090, code lost:
        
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
                int r1 = r8.f6975d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r9)
                goto L93
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1f:
                java.lang.Object r1 = r8.f6976e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L73
            L27:
                java.lang.Object r1 = r8.f6976e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L47
            L2f:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f6976e
                aw3.j r9 = (aw3.InterfaceC5606j) r9
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r8.f6976e = r9
                r8.f6975d = r3
                java.lang.Object r1 = r9.emit(r1, r8)
                if (r1 != r0) goto L46
                goto L92
            L46:
                r1 = r9
            L47:
                an1.a r9 = an1.C1399a.this
                uz2.n r9 = an1.C1399a.m4439e(r9)
                ve.a r3 = new ve.a
                ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
                an1.a r7 = an1.C1399a.this
                tz2.g r7 = an1.C1399a.m4437c(r7)
                md0.u40 r7 = r7.contextInput()
                ma.w0$c r6 = r6.m146518b(r7)
                md0.yl r7 = r8.f6978g
                r3.<init>(r6, r7)
                java.util.List r6 = kotlin.collections.C41063f.m123527n()
                r8.f6976e = r1
                r8.f6975d = r4
                java.lang.Object r9 = r9.mo240797c(r3, r6, r5, r8)
                if (r9 != r0) goto L73
                goto L92
            L73:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                an1.a r3 = an1.C1399a.this
                xv3.k0 r3 = an1.C1399a.m4438d(r3)
                aw3.i r9 = aw3.C5608k.m25663N(r9, r3)
                aw3.i r9 = aw3.C5608k.m25686f(r9)
                an1.a$a$a r3 = new an1.a$a$a
                r3.<init>(r1)
                r8.f6976e = r5
                r8.f6975d = r2
                java.lang.Object r8 = r9.collect(r3, r8)
                if (r8 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: an1.C1399a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends ApplyPaymentMethodMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<ApplyPaymentMethodMutation.Data>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: GiftCardModuleRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lve/c$c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.data.GiftCardModuleRepositoryImpl$removeGiftCard$1", m123675f = "GiftCardModuleRepositoryImpl.kt", m123676l = {49, 50, 57}, m123677m = "invokeSuspend")
    /* renamed from: an1.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends RemovePaymentMethodMutation.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6980d;

        /* renamed from: e */
        public /* synthetic */ Object f6981e;

        /* renamed from: g */
        public final /* synthetic */ RemovePaymentMethodRequestInput f6983g;

        /* compiled from: GiftCardModuleRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: an1.a$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<RemovePaymentMethodMutation.Data>> f6984d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<RemovePaymentMethodMutation.Data>> interfaceC5606j) {
                this.f6984d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<RemovePaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f6984d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(RemovePaymentMethodRequestInput removePaymentMethodRequestInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6983g = removePaymentMethodRequestInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C1399a.this.new b(this.f6983g, continuation);
            bVar.f6981e = obj;
            return bVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<RemovePaymentMethodMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0090, code lost:
        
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
                int r1 = r8.f6980d
                r2 = 3
                r3 = 1
                r4 = 2
                r5 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L27
                if (r1 == r4) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r9)
                goto L93
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1f:
                java.lang.Object r1 = r8.f6981e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L73
            L27:
                java.lang.Object r1 = r8.f6981e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)
                goto L47
            L2f:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f6981e
                aw3.j r9 = (aw3.InterfaceC5606j) r9
                uz2.d$b r1 = new uz2.d$b
                r1.<init>(r5, r5, r4, r5)
                r8.f6981e = r9
                r8.f6980d = r3
                java.lang.Object r1 = r9.emit(r1, r8)
                if (r1 != r0) goto L46
                goto L92
            L46:
                r1 = r9
            L47:
                an1.a r9 = an1.C1399a.this
                uz2.n r9 = an1.C1399a.m4439e(r9)
                ve.c r3 = new ve.c
                ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
                an1.a r7 = an1.C1399a.this
                tz2.g r7 = an1.C1399a.m4437c(r7)
                md0.u40 r7 = r7.contextInput()
                ma.w0$c r6 = r6.m146518b(r7)
                md0.d53 r7 = r8.f6983g
                r3.<init>(r6, r7)
                java.util.List r6 = kotlin.collections.C41063f.m123527n()
                r8.f6981e = r1
                r8.f6980d = r4
                java.lang.Object r9 = r9.mo240797c(r3, r6, r5, r8)
                if (r9 != r0) goto L73
                goto L92
            L73:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                an1.a r3 = an1.C1399a.this
                xv3.k0 r3 = an1.C1399a.m4438d(r3)
                aw3.i r9 = aw3.C5608k.m25663N(r9, r3)
                aw3.i r9 = aw3.C5608k.m25686f(r9)
                an1.a$b$a r3 = new an1.a$b$a
                r3.<init>(r1)
                r8.f6981e = r5
                r8.f6980d = r2
                java.lang.Object r8 = r9.collect(r3, r8)
                if (r8 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: an1.C1399a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends RemovePaymentMethodMutation.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<RemovePaymentMethodMutation.Data>>) interfaceC5606j, continuation);
        }
    }

    public C1399a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.dispatcher = dispatcher;
    }

    @Override // bn1.InterfaceC6751a
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<AbstractC76863d<ApplyPaymentMethodMutation.Data>> mo4440a(@NotNull ApplyPaymentMethodRequestInput applyPaymentMethodRequestInput) {
        Intrinsics.checkNotNullParameter(applyPaymentMethodRequestInput, "applyPaymentMethodRequestInput");
        return C5608k.m25659J(new a(applyPaymentMethodRequestInput, null));
    }

    @Override // bn1.InterfaceC6751a
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<AbstractC76863d<RemovePaymentMethodMutation.Data>> mo4441b(@NotNull RemovePaymentMethodRequestInput removePaymentMethodRequestInput) {
        Intrinsics.checkNotNullParameter(removePaymentMethodRequestInput, "removePaymentMethodRequestInput");
        return C5608k.m25659J(new b(removePaymentMethodRequestInput, null));
    }
}

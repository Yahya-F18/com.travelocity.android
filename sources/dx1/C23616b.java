package dx1;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import ax1.DealsHeaderData;
import ax1.DealsTrackingToggleContainerData;
import ax1.InterfaceC5666o;
import by1.EnumC7207d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cy1.C20966n;
import du3.C23268a;
import dx1.AbstractC23619c0;
import dx1.C23651z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import md0.xc0;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealDestinationUiModel.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\f2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010.\u001a\b\u0012\u0004\u0012\u00020'0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b(\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Ldx1/b;", "Ldx1/b0;", "Ldx1/z$a;", "resultUiModelFactory", "Lcy1/n$a;", "toggleUiModelFactory", "Lxv3/o0;", "coroutineScope", "<init>", "(Ldx1/z$a;Lcy1/n$a;Lxv3/o0;)V", "Lyw1/d;", "resultInput", "", "l", "(Lyw1/d;)V", "Lma/w0;", "Lmd0/ge3;", "filterCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;)V", "d", "()V", "", "Lby1/d;", "autoOperations", "o", "(Ljava/util/List;)V", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldx1/a0;", "dealListingResult", "Lax1/o;", "m", "(Ldx1/a0;)Ljava/util/List;", "b", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Law3/e0;", "Ldx1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Law3/e0;", "_uiState", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "uiState", "Ldx1/z;", "e", "Ldx1/z;", "resultUiModel", "Lcy1/n;", PhoneLaunchActivity.TAG, "Lcy1/n;", "toggleUiModel", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dx1.b */
/* loaded from: classes18.dex */
public final class C23616b extends AbstractC23617b0 {

    /* renamed from: g */
    public static final int f82656g = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC23619c0> _uiState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC23619c0> uiState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C23651z resultUiModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C20966n toggleUiModel;

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$1", m123675f = "DealDestinationUiModel.kt", m123676l = {40}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82662d;

        /* compiled from: DealDestinationUiModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dx1.b$a$a, reason: collision with other inner class name */
        public static final class C89641a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C23616b f82664d;

            public C89641a(C23616b c23616b) {
                this.f82664d = c23616b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(xc0 xc0Var, Continuation<? super Unit> continuation) {
                this.f82664d.resultUiModel.m69562o(xc0Var);
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: dx1.b$a$b */
        public static final class b implements InterfaceC5604i<xc0> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f82665d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: dx1.b$a$b$a, reason: collision with other inner class name */
            public static final class C89642a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f82666d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$1$invokeSuspend$$inlined$mapNotNull$1$2", m123675f = "DealDestinationUiModel.kt", m123676l = {52}, m123677m = "emit")
                /* renamed from: dx1.b$a$b$a$a, reason: collision with other inner class name */
                public static final class C89643a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f82667d;

                    /* renamed from: e */
                    public int f82668e;

                    public C89643a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f82667d = obj;
                        this.f82668e |= Integer.MIN_VALUE;
                        return C89642a.this.emit(null, this);
                    }
                }

                public C89642a(InterfaceC5606j interfaceC5606j) {
                    this.f82666d = interfaceC5606j;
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
                        boolean r0 = r6 instanceof dx1.C23616b.a.b.C89642a.C89643a
                        if (r0 == 0) goto L13
                        r0 = r6
                        dx1.b$a$b$a$a r0 = (dx1.C23616b.a.b.C89642a.C89643a) r0
                        int r1 = r0.f82668e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f82668e = r1
                        goto L18
                    L13:
                        dx1.b$a$b$a$a r0 = new dx1.b$a$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f82667d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f82668e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f82666d
                        cy1.q r5 = (cy1.NotifyToggleOperation) r5
                        md0.xc0 r5 = r5.getDealErrorStateType()
                        if (r5 == 0) goto L47
                        r0.f82668e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: dx1.C23616b.a.b.C89642a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(InterfaceC5604i interfaceC5604i) {
                this.f82665d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super xc0> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f82665d.collect(new C89642a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23616b.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f82662d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                b bVar = new b(C23616b.this.toggleUiModel.m61409o());
                C89641a c89641a = new C89641a(C23616b.this);
                this.f82662d = 1;
                if (bVar.collect(c89641a, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ldx1/b$b;", "", "Lxv3/o0;", "coroutineScope", "Ldx1/b;", "create", "(Lxv3/o0;)Ldx1/b;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.b$b */
    public interface b {
        @NotNull
        C23616b create(@NotNull InterfaceC84103o0 coroutineScope);
    }

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$fetchAllDeals$1", m123675f = "DealDestinationUiModel.kt", m123676l = {52, 53}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.b$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82670d;

        /* renamed from: e */
        public /* synthetic */ Object f82671e;

        /* renamed from: g */
        public final /* synthetic */ DealDiscoveryResultInput f82673g;

        /* compiled from: DealDestinationUiModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$fetchAllDeals$1$2", m123675f = "DealDestinationUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dx1.b$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f82674d;

            /* renamed from: e */
            public final /* synthetic */ C23616b f82675e;

            /* renamed from: f */
            public final /* synthetic */ DealDiscoveryResultInput f82676f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C23616b c23616b, DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f82675e = c23616b;
                this.f82676f = dealDiscoveryResultInput;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f82675e, this.f82676f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f82674d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f82675e.toggleUiModel.m61406l(this.f82676f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: DealDestinationUiModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$fetchAllDeals$1$fetchDealsJob$1", m123675f = "DealDestinationUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dx1.b$c$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f82677d;

            /* renamed from: e */
            public final /* synthetic */ C23616b f82678e;

            /* renamed from: f */
            public final /* synthetic */ DealDiscoveryResultInput f82679f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C23616b c23616b, DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f82678e = c23616b;
                this.f82679f = dealDiscoveryResultInput;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f82678e, this.f82679f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f82677d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f82678e.resultUiModel.m69557j(this.f82679f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f82673g = dealDiscoveryResultInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C23616b.this.new c(this.f82673g, continuation);
            cVar.f82671e = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
        
            if (r12.m69446n(r11) == r0) goto L18;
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
                int r1 = r11.f82670d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L75
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L6a
            L1e:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f82671e
                r4 = r12
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                dx1.b r12 = dx1.C23616b.this
                yw1.d r1 = r11.f82673g
                r12.m69452f(r1)
                dx1.b r12 = dx1.C23616b.this
                aw3.e0 r12 = dx1.C23616b.m69437i(r12)
            L33:
                java.lang.Object r1 = r12.getValue()
                r5 = r1
                dx1.c0 r5 = (dx1.AbstractC23619c0) r5
                dx1.c0$b r5 = dx1.AbstractC23619c0.b.f82723a
                boolean r1 = r12.compareAndSet(r1, r5)
                if (r1 == 0) goto L33
                dx1.b$c$b r7 = new dx1.b$c$b
                dx1.b r12 = dx1.C23616b.this
                yw1.d r1 = r11.f82673g
                r10 = 0
                r7.<init>(r12, r1, r10)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                xv3.v0 r12 = xv3.C84078i.m264601b(r4, r5, r6, r7, r8, r9)
                dx1.b$c$a r7 = new dx1.b$c$a
                dx1.b r1 = dx1.C23616b.this
                yw1.d r5 = r11.f82673g
                r7.<init>(r1, r5, r10)
                r5 = 0
                xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
                r11.f82670d = r3
                java.lang.Object r12 = r12.mo264749l(r11)
                if (r12 != r0) goto L6a
                goto L74
            L6a:
                dx1.b r12 = dx1.C23616b.this
                r11.f82670d = r2
                java.lang.Object r11 = dx1.C23616b.m69439k(r12, r11)
                if (r11 != r0) goto L75
            L74:
                return r0
            L75:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: dx1.C23616b.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$filterDeals$1", m123675f = "DealDestinationUiModel.kt", m123676l = {109}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82680d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<ShoppingSearchCriteriaInput> f82682f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f82682f = abstractC46506w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23616b.this.new d(this.f82682f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f82680d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C23616b.this._uiState;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, AbstractC23619c0.b.f82723a));
                C23616b.this.resultUiModel.mo69441a(this.f82682f);
                C23616b.this.toggleUiModel.m61406l(DealDiscoveryResultInput.m270723b(C23616b.this.getDefaultResultInput(), null, null, null, this.f82682f, 7, null));
                C23616b c23616b = C23616b.this;
                this.f82680d = 1;
                if (c23616b.m69446n(this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel", m123675f = "DealDestinationUiModel.kt", m123676l = {58}, m123677m = "reduceState")
    /* renamed from: dx1.b$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f82683d;

        /* renamed from: f */
        public int f82685f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f82683d = obj;
            this.f82685f |= Integer.MIN_VALUE;
            return C23616b.this.m69446n(this);
        }
    }

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dx1.b$f */
    public static final class f<T> implements InterfaceC5606j {
        public f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v5, types: [dx1.c0$a] */
        /* JADX WARN: Type inference failed for: r10v9, types: [dx1.c0$d] */
        /* JADX WARN: Type inference failed for: r2v0, types: [dx1.c0$c] */
        /* JADX WARN: Type inference failed for: r8v2, types: [aw3.e0] */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC23619c0 abstractC23619c0, Continuation<? super Unit> continuation) {
            AbstractC23619c0.b cVar;
            Object value;
            int i14 = 2;
            DealDiscoveryResultInput dealDiscoveryResultInput = null;
            boolean z14 = false;
            if (abstractC23619c0 instanceof AbstractC23619c0.Success) {
                AbstractC23619c0.Success dVar = (AbstractC23619c0.Success) abstractC23619c0;
                cVar = new AbstractC23619c0.Success(DealDiscoveryResult.m69431b(dVar.getListingResult(), C23616b.this.m69445m(dVar.getListingResult()), null, 2, null), dealDiscoveryResultInput, i14, z14 ? 1 : 0);
            } else if (abstractC23619c0 instanceof AbstractC23619c0.NoDealResult) {
                AbstractC23619c0.NoDealResult cVar2 = (AbstractC23619c0.NoDealResult) abstractC23619c0;
                cVar = new AbstractC23619c0.NoDealResult(cVar2.getNoDealContent(), DealDiscoveryResult.m69431b(cVar2.getListingResult(), C23616b.this.m69445m(cVar2.getListingResult()), null, 2, null), null, 4, null);
            } else {
                cVar = abstractC23619c0 instanceof AbstractC23619c0.Error ? new AbstractC23619c0.Error(((AbstractC23619c0.Error) abstractC23619c0).getThrowable()) : AbstractC23619c0.b.f82723a;
            }
            ?? r84 = C23616b.this._uiState;
            do {
                value = r84.getValue();
            } while (!r84.compareAndSet(value, cVar));
            return Unit.f159932a;
        }
    }

    /* compiled from: DealDestinationUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDestinationUiModel$retry$1", m123675f = "DealDestinationUiModel.kt", m123676l = {118}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.b$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82687d;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23616b.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f82687d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C23616b.this._uiState;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, AbstractC23619c0.b.f82723a));
                C23616b.this.resultUiModel.mo69443d();
                C23616b.this.toggleUiModel.m61406l(C23616b.this.getDefaultResultInput());
                C23616b c23616b = C23616b.this;
                this.f82687d = 1;
                if (c23616b.m69446n(this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C23616b(@NotNull C23651z.a resultUiModelFactory, @NotNull C20966n.a toggleUiModelFactory, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(resultUiModelFactory, "resultUiModelFactory");
        Intrinsics.checkNotNullParameter(toggleUiModelFactory, "toggleUiModelFactory");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        InterfaceC5597e0<AbstractC23619c0> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC23619c0.b.f82723a);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.resultUiModel = resultUiModelFactory.create(coroutineScope);
        this.toggleUiModel = toggleUiModelFactory.create(coroutineScope);
        C84086k.m264625d(coroutineScope, null, null, new a(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static /* synthetic */ void m69440p(C23616b c23616b, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = C41063f.m123530q(EnumC7207d.f37504f, EnumC7207d.f37506h);
        }
        c23616b.m69447o(list);
    }

    @Override // dx1.AbstractC23617b0
    /* renamed from: a */
    public void mo69441a(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> filterCriteria) {
        Intrinsics.checkNotNullParameter(filterCriteria, "filterCriteria");
        C84086k.m264625d(this.coroutineScope, null, null, new d(filterCriteria, null), 3, null);
    }

    @Override // dx1.AbstractC23617b0
    @NotNull
    /* renamed from: c */
    public InterfaceC5625s0<AbstractC23619c0> mo69442c() {
        return this.uiState;
    }

    @Override // dx1.AbstractC23617b0
    /* renamed from: d */
    public void mo69443d() {
        C84086k.m264625d(this.coroutineScope, null, null, new g(null), 3, null);
    }

    /* renamed from: l */
    public void m69444l(@NotNull DealDiscoveryResultInput resultInput) {
        Intrinsics.checkNotNullParameter(resultInput, "resultInput");
        C84086k.m264625d(this.coroutineScope, null, null, new c(resultInput, null), 3, null);
    }

    /* renamed from: m */
    public final List<InterfaceC5666o> m69445m(DealDiscoveryResult dealListingResult) {
        ArrayList arrayList = new ArrayList();
        InterfaceC5666o interfaceC5666o = (InterfaceC5666o) CollectionsKt.firstOrNull(dealListingResult.m69434d());
        if (interfaceC5666o != null && (interfaceC5666o instanceof DealsHeaderData)) {
            arrayList.add(interfaceC5666o);
        }
        arrayList.add(new DealsTrackingToggleContainerData(this.toggleUiModel));
        arrayList.addAll(CollectionsKt.m123343m0(dealListingResult.m69434d(), 1));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m69446n(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof dx1.C23616b.e
            if (r0 == 0) goto L13
            r0 = r5
            dx1.b$e r0 = (dx1.C23616b.e) r0
            int r1 = r0.f82685f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82685f = r1
            goto L18
        L13:
            dx1.b$e r0 = new dx1.b$e
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f82683d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f82685f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r5)
            goto L48
        L31:
            kotlin.ResultKt.m122984b(r5)
            dx1.z r5 = r4.resultUiModel
            aw3.s0 r5 = r5.mo69442c()
            dx1.b$f r2 = new dx1.b$f
            r2.<init>()
            r0.f82685f = r3
            java.lang.Object r4 = r5.collect(r2, r0)
            if (r4 != r1) goto L48
            return r1
        L48:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: dx1.C23616b.m69446n(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: o */
    public final void m69447o(@NotNull List<? extends EnumC7207d> autoOperations) {
        Intrinsics.checkNotNullParameter(autoOperations, "autoOperations");
        this.toggleUiModel.m61417w(autoOperations);
    }
}

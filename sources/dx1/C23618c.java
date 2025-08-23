package dx1;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import ax1.DealSearchFormLinkData;
import ax1.DealsHeaderData;
import ax1.DealsTrackingCarouselContainerData;
import ax1.InterfaceC5666o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import du3.C23268a;
import dx1.AbstractC23619c0;
import dx1.C23651z;
import java.util.ArrayList;
import jx1.DealsSearchFormData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import nx1.AbstractC56391p;
import nx1.C56390o;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import xx1.C84338l;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealDiscoveryComponentUiModel.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010,\u001a\b\u0012\u0004\u0012\u00020%0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010*\u001a\u0004\b&\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010>\u001a\u0002098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Ldx1/c;", "Ldx1/b0;", "Ldx1/z$a;", "resultUiModelFactory", "Lnx1/o$a;", "searchFormUiModelFactory", "Lxx1/l$a;", "trackingCarouselFactory", "Lxv3/o0;", "coroutineScope", "<init>", "(Ldx1/z$a;Lnx1/o$a;Lxx1/l$a;Lxv3/o0;)V", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyw1/d;", "resultInput", "j", "(Lyw1/d;)V", "Lma/w0;", "Lmd0/ge3;", "filterCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;)V", "d", "()V", "Ldx1/a0;", "dealListingResult", "Lnx1/p$c;", "searchForm", "n", "(Ldx1/a0;Lnx1/p$c;)Ldx1/a0;", "b", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Law3/e0;", "Ldx1/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Law3/e0;", "_uiState", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "uiState", "Ldx1/z;", "e", "Ldx1/z;", "k", "()Ldx1/z;", "resultUiModel", "Lnx1/o;", PhoneLaunchActivity.TAG, "Lnx1/o;", "l", "()Lnx1/o;", "searchFormUiModel", "Lxx1/l;", "g", "Lxx1/l;", "m", "()Lxx1/l;", "trackingCarouselUiModel", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dx1.c */
/* loaded from: classes18.dex */
public final class C23618c extends AbstractC23617b0 {

    /* renamed from: h */
    public static final int f82690h = 8;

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
    public final C56390o searchFormUiModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C84338l trackingCarouselUiModel;

    /* compiled from: DealDiscoveryComponentUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ldx1/c$a;", "", "Lxv3/o0;", "coroutineScope", "Ldx1/c;", "create", "(Lxv3/o0;)Ldx1/c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.c$a */
    public interface a {
        @NotNull
        C23618c create(@NotNull InterfaceC84103o0 coroutineScope);
    }

    /* compiled from: DealDiscoveryComponentUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$fetchAllDeals$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {57, 59}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82697d;

        /* renamed from: e */
        public /* synthetic */ Object f82698e;

        /* renamed from: g */
        public final /* synthetic */ DealDiscoveryResultInput f82700g;

        /* compiled from: DealDiscoveryComponentUiModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$fetchAllDeals$1$fetchDealsJob$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dx1.c$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f82701d;

            /* renamed from: e */
            public final /* synthetic */ C23618c f82702e;

            /* renamed from: f */
            public final /* synthetic */ DealDiscoveryResultInput f82703f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C23618c c23618c, DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f82702e = c23618c;
                this.f82703f = dealDiscoveryResultInput;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f82702e, this.f82703f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f82701d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f82702e.getResultUiModel().m69557j(this.f82703f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: DealDiscoveryComponentUiModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$fetchAllDeals$1$fetchSearchFormJob$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dx1.c$b$b, reason: collision with other inner class name */
        public static final class C89644b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f82704d;

            /* renamed from: e */
            public final /* synthetic */ C23618c f82705e;

            /* renamed from: f */
            public final /* synthetic */ DealDiscoveryResultInput f82706f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89644b(C23618c c23618c, DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super C89644b> continuation) {
                super(2, continuation);
                this.f82705e = c23618c;
                this.f82706f = dealDiscoveryResultInput;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89644b(this.f82705e, this.f82706f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f82704d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f82705e.getSearchFormUiModel().m175669g(this.f82706f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89644b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f82700g = dealDiscoveryResultInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C23618c.this.new b(this.f82700g, continuation);
            bVar.f82698e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0083, code lost:
        
            if (r12.m69456o(r11) == r0) goto L18;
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
                int r1 = r11.f82697d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L86
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L7b
            L1e:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f82698e
                r4 = r12
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                dx1.c r12 = dx1.C23618c.this
                yw1.d r1 = r11.f82700g
                r12.m69452f(r1)
                dx1.c r12 = dx1.C23618c.this
                aw3.e0 r12 = dx1.C23618c.m69453g(r12)
            L33:
                java.lang.Object r1 = r12.getValue()
                r5 = r1
                dx1.c0 r5 = (dx1.AbstractC23619c0) r5
                dx1.c0$b r5 = dx1.AbstractC23619c0.b.f82723a
                boolean r1 = r12.compareAndSet(r1, r5)
                if (r1 == 0) goto L33
                dx1.c$b$a r7 = new dx1.c$b$a
                dx1.c r12 = dx1.C23618c.this
                yw1.d r1 = r11.f82700g
                r10 = 0
                r7.<init>(r12, r1, r10)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                xv3.v0 r12 = xv3.C84078i.m264601b(r4, r5, r6, r7, r8, r9)
                dx1.c$b$b r7 = new dx1.c$b$b
                dx1.c r1 = dx1.C23618c.this
                yw1.d r5 = r11.f82700g
                r7.<init>(r1, r5, r10)
                r5 = 0
                xv3.v0 r1 = xv3.C84078i.m264601b(r4, r5, r6, r7, r8, r9)
                dx1.c r4 = dx1.C23618c.this
                xx1.l r4 = r4.getTrackingCarouselUiModel()
                r4.m265399c()
                xv3.v0[] r4 = new xv3.InterfaceC84131v0[r2]
                r5 = 0
                r4[r5] = r12
                r4[r3] = r1
                r11.f82697d = r3
                java.lang.Object r12 = xv3.C84063f.m264516b(r4, r11)
                if (r12 != r0) goto L7b
                goto L85
            L7b:
                dx1.c r12 = dx1.C23618c.this
                r11.f82697d = r2
                java.lang.Object r11 = dx1.C23618c.m69455i(r12, r11)
                if (r11 != r0) goto L86
            L85:
                return r0
            L86:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: dx1.C23618c.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryComponentUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$filterDeals$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82707d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<ShoppingSearchCriteriaInput> f82709f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f82709f = abstractC46506w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23618c.this.new c(this.f82709f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f82707d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C23618c.this._uiState;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, AbstractC23619c0.b.f82723a));
                C23618c.this.getResultUiModel().mo69441a(this.f82709f);
                C23618c c23618c = C23618c.this;
                this.f82707d = 1;
                if (c23618c.m69456o(this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryComponentUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ldx1/c0;", "result", "Lnx1/p;", "searchForm", "<anonymous>", "(Ldx1/c0;Lnx1/p;)Ldx1/c0;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$reduceState$2", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.c$d */
    public static final class d extends SuspendLambda implements Function3<AbstractC23619c0, AbstractC56391p, Continuation<? super AbstractC23619c0>, Object> {

        /* renamed from: d */
        public int f82710d;

        /* renamed from: e */
        public /* synthetic */ Object f82711e;

        /* renamed from: f */
        public /* synthetic */ Object f82712f;

        public d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f82710d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC23619c0 abstractC23619c0 = (AbstractC23619c0) this.f82711e;
            AbstractC56391p abstractC56391p = (AbstractC56391p) this.f82712f;
            if ((abstractC23619c0 instanceof AbstractC23619c0.Success) && (abstractC56391p instanceof AbstractC56391p.c)) {
                AbstractC23619c0.Success success = (AbstractC23619c0.Success) abstractC23619c0;
                DealDiscoveryResultInput resultInput = success.getResultInput();
                if (resultInput != null) {
                    C23618c.this.getSearchFormUiModel().m175679q(resultInput);
                }
                return new AbstractC23619c0.Success(C23618c.this.m69461n(success.getListingResult(), (AbstractC56391p.c) abstractC56391p), null, 2, null);
            }
            if (!(abstractC23619c0 instanceof AbstractC23619c0.NoDealResult) || !(abstractC56391p instanceof AbstractC56391p.c)) {
                return ((abstractC23619c0 instanceof AbstractC23619c0.b) || (abstractC56391p instanceof AbstractC56391p.b)) ? AbstractC23619c0.b.f82723a : abstractC23619c0 instanceof AbstractC23619c0.Error ? new AbstractC23619c0.Error(((AbstractC23619c0.Error) abstractC23619c0).getThrowable()) : abstractC56391p instanceof AbstractC56391p.a ? new AbstractC23619c0.Error(((AbstractC56391p.a) abstractC56391p).getThrowable()) : AbstractC23619c0.b.f82723a;
            }
            AbstractC23619c0.NoDealResult noDealResult = (AbstractC23619c0.NoDealResult) abstractC23619c0;
            DealDiscoveryResultInput resultInput2 = noDealResult.getResultInput();
            if (resultInput2 != null) {
                C23618c.this.getSearchFormUiModel().m175679q(resultInput2);
            }
            return new AbstractC23619c0.NoDealResult(noDealResult.getNoDealContent(), C23618c.this.m69461n(noDealResult.getListingResult(), (AbstractC56391p.c) abstractC56391p), null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC23619c0 abstractC23619c0, AbstractC56391p abstractC56391p, Continuation<? super AbstractC23619c0> continuation) {
            d dVar = C23618c.this.new d(continuation);
            dVar.f82711e = abstractC23619c0;
            dVar.f82712f = abstractC56391p;
            return dVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryComponentUiModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dx1.c$e */
    public static final class e<T> implements InterfaceC5606j {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC23619c0 abstractC23619c0, Continuation<? super Unit> continuation) {
            Object value;
            InterfaceC5597e0 interfaceC5597e0 = C23618c.this._uiState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, abstractC23619c0));
            return Unit.f159932a;
        }
    }

    /* compiled from: DealDiscoveryComponentUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$retry$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {147, 148}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.c$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82715d;

        /* renamed from: e */
        public /* synthetic */ Object f82716e;

        /* compiled from: DealDiscoveryComponentUiModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$retry$1$fetchDealsJob$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dx1.c$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f82718d;

            /* renamed from: e */
            public final /* synthetic */ C23618c f82719e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C23618c c23618c, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f82719e = c23618c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f82719e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f82718d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f82719e.getResultUiModel().mo69443d();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: DealDiscoveryComponentUiModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryComponentUiModel$retry$1$fetchSearchFormJob$1", m123675f = "DealDiscoveryComponentUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dx1.c$f$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f82720d;

            /* renamed from: e */
            public final /* synthetic */ C23618c f82721e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C23618c c23618c, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f82721e = c23618c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f82721e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f82720d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f82721e.getSearchFormUiModel().m175678p();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = C23618c.this.new f(continuation);
            fVar.f82716e = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
        
            if (r11.m69456o(r10) == r0) goto L18;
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
                int r1 = r10.f82715d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r11)
                goto L7b
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.m122984b(r11)
                goto L70
            L1e:
                kotlin.ResultKt.m122984b(r11)
                java.lang.Object r11 = r10.f82716e
                r4 = r11
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                dx1.c r11 = dx1.C23618c.this
                aw3.e0 r11 = dx1.C23618c.m69453g(r11)
            L2c:
                java.lang.Object r1 = r11.getValue()
                r5 = r1
                dx1.c0 r5 = (dx1.AbstractC23619c0) r5
                dx1.c0$b r5 = dx1.AbstractC23619c0.b.f82723a
                boolean r1 = r11.compareAndSet(r1, r5)
                if (r1 == 0) goto L2c
                dx1.c$f$a r7 = new dx1.c$f$a
                dx1.c r11 = dx1.C23618c.this
                r1 = 0
                r7.<init>(r11, r1)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                xv3.v0 r11 = xv3.C84078i.m264601b(r4, r5, r6, r7, r8, r9)
                dx1.c$f$b r7 = new dx1.c$f$b
                dx1.c r5 = dx1.C23618c.this
                r7.<init>(r5, r1)
                r5 = 0
                xv3.v0 r1 = xv3.C84078i.m264601b(r4, r5, r6, r7, r8, r9)
                dx1.c r4 = dx1.C23618c.this
                xx1.l r4 = r4.getTrackingCarouselUiModel()
                r4.m265399c()
                xv3.v0[] r4 = new xv3.InterfaceC84131v0[r2]
                r5 = 0
                r4[r5] = r11
                r4[r3] = r1
                r10.f82715d = r3
                java.lang.Object r11 = xv3.C84063f.m264516b(r4, r10)
                if (r11 != r0) goto L70
                goto L7a
            L70:
                dx1.c r11 = dx1.C23618c.this
                r10.f82715d = r2
                java.lang.Object r10 = dx1.C23618c.m69455i(r11, r10)
                if (r10 != r0) goto L7b
            L7a:
                return r0
            L7b:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: dx1.C23618c.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C23618c(@NotNull C23651z.a resultUiModelFactory, @NotNull C56390o.a searchFormUiModelFactory, @NotNull C84338l.a trackingCarouselFactory, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(resultUiModelFactory, "resultUiModelFactory");
        Intrinsics.checkNotNullParameter(searchFormUiModelFactory, "searchFormUiModelFactory");
        Intrinsics.checkNotNullParameter(trackingCarouselFactory, "trackingCarouselFactory");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        InterfaceC5597e0<AbstractC23619c0> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC23619c0.b.f82723a);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.resultUiModel = resultUiModelFactory.create(coroutineScope);
        this.searchFormUiModel = searchFormUiModelFactory.create(coroutineScope);
        this.trackingCarouselUiModel = trackingCarouselFactory.create(coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public final Object m69456o(Continuation<? super Unit> continuation) {
        Object objCollect = C5608k.m25660K(this.resultUiModel.mo69442c(), this.searchFormUiModel.m175674l(), new d(null)).collect(new e(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    @Override // dx1.AbstractC23617b0
    /* renamed from: a */
    public void mo69441a(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> filterCriteria) {
        Intrinsics.checkNotNullParameter(filterCriteria, "filterCriteria");
        C84086k.m264625d(this.coroutineScope, null, null, new c(filterCriteria, null), 3, null);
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
        C84086k.m264625d(this.coroutineScope, null, null, new f(null), 3, null);
    }

    /* renamed from: j */
    public void m69457j(@NotNull DealDiscoveryResultInput resultInput) {
        Intrinsics.checkNotNullParameter(resultInput, "resultInput");
        C84086k.m264625d(this.coroutineScope, null, null, new b(resultInput, null), 3, null);
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final C23651z getResultUiModel() {
        return this.resultUiModel;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final C56390o getSearchFormUiModel() {
        return this.searchFormUiModel;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final C84338l getTrackingCarouselUiModel() {
        return this.trackingCarouselUiModel;
    }

    /* renamed from: n */
    public final DealDiscoveryResult m69461n(DealDiscoveryResult dealListingResult, AbstractC56391p.c searchForm) {
        DealsSearchFormData.DealsSearchFormLink searchFormLink;
        ArrayList arrayList = new ArrayList();
        DealsSearchFormData dealsSearchFormData = searchForm.getDealsSearchFormData();
        if (dealsSearchFormData != null && (searchFormLink = dealsSearchFormData.getSearchFormLink()) != null) {
            arrayList.add(new DealSearchFormLinkData(searchFormLink));
        }
        InterfaceC5666o interfaceC5666o = (InterfaceC5666o) CollectionsKt.firstOrNull(dealListingResult.m69434d());
        boolean z14 = false;
        if (interfaceC5666o != null && (interfaceC5666o instanceof DealsHeaderData)) {
            arrayList.add(interfaceC5666o);
            z14 = true;
        }
        arrayList.add(new DealsTrackingCarouselContainerData(this.trackingCarouselUiModel));
        if (z14) {
            arrayList.addAll(CollectionsKt.m123343m0(dealListingResult.m69434d(), 1));
        } else {
            arrayList.addAll(dealListingResult.m69434d());
        }
        return DealDiscoveryResult.m69431b(dealListingResult, arrayList, null, 2, null);
    }
}

package dx1;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import ax1.AbstractC5659h;
import ax1.C5662k;
import ax1.DealGroupHeaderData;
import ax1.DealGroupSectionSpacer;
import ax1.DealListingFiltersData;
import ax1.InterfaceC5655d;
import ax1.InterfaceC5666o;
import bx1.NoDealResultData;
import bx1.NoDealsFoundData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import dx1.AbstractC23619c0;
import ex1.C25933r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.QuickAccessFilterPillData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import md0.xc0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yw1.AbstractC86245c;
import yw1.C86247e;
import yw1.DealDiscoveryResultInput;
import yw1.DealSection;

/* compiled from: DealDiscoveryListingUiModel.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0019\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010-R \u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b(\u00102R.\u0010=\u001a\b\u0012\u0004\u0012\u000205048\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u0010\u0013\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006>"}, m122960d2 = {"Ldx1/z;", "Ldx1/b0;", "Lyw1/e;", "dealListingUseCase", "Lxv3/o0;", "coroutineScope", "<init>", "(Lyw1/e;Lxv3/o0;)V", "Lyw1/d;", "resultInput", "", "j", "(Lyw1/d;)V", "Lma/w0;", "Lmd0/ge3;", "filterCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;)V", "d", "()V", "Lmd0/xc0;", "type", "o", "(Lmd0/xc0;)V", "Lyw1/c;", "dealDiscoveryListingResult", "Ldx1/c0;", "p", "(Lyw1/c;)Ldx1/c0;", "Lyw1/c$b;", "", "Lax1/o;", "l", "(Lyw1/c$b;)Ljava/util/List;", "Lbx1/d;", "noDealResult", "k", "(Lbx1/d;)Ljava/util/List;", "b", "Lyw1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Law3/e0;", "Law3/e0;", "_uiState", "Law3/s0;", "e", "Law3/s0;", "()Law3/s0;", "uiState", "", "Lbx1/c;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "m", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "getNoDealSectionList$deal_discovery_productionRelease$annotations", "noDealSectionList", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dx1.z */
/* loaded from: classes18.dex */
public final class C23651z extends AbstractC23617b0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C86247e dealListingUseCase;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC23619c0> _uiState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC23619c0> uiState;

    /* renamed from: f, reason: from kotlin metadata */
    public List<NoDealResultData> noDealSectionList;

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ldx1/z$a;", "", "Lxv3/o0;", "coroutineScope", "Ldx1/z;", "create", "(Lxv3/o0;)Ldx1/z;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.z$a */
    public interface a {
        @NotNull
        C23651z create(@NotNull InterfaceC84103o0 coroutineScope);
    }

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryListingUiModel$fetchAllDeals$1", m123675f = "DealDiscoveryListingUiModel.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82822d;

        /* renamed from: e */
        public /* synthetic */ Object f82823e;

        /* renamed from: g */
        public final /* synthetic */ DealDiscoveryResultInput f82825g;

        /* compiled from: DealDiscoveryListingUiModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: dx1.z$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f82826d;

            /* renamed from: e */
            public final /* synthetic */ C23651z f82827e;

            public a(InterfaceC84103o0 interfaceC84103o0, C23651z c23651z) {
                this.f82826d = interfaceC84103o0;
                this.f82827e = c23651z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<? extends AbstractC86245c> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                Object value2;
                Object value3;
                Object value4;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AbstractC86245c abstractC86245c = (AbstractC86245c) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (abstractC86245c != null) {
                        C23651z c23651z = this.f82827e;
                        InterfaceC5597e0 interfaceC5597e0 = c23651z._uiState;
                        do {
                            value4 = interfaceC5597e0.getValue();
                        } while (!interfaceC5597e0.compareAndSet(value4, c23651z.m69563p(abstractC86245c)));
                    } else {
                        InterfaceC5597e0 interfaceC5597e02 = this.f82827e._uiState;
                        do {
                            value3 = interfaceC5597e02.getValue();
                        } while (!interfaceC5597e02.compareAndSet(value3, new AbstractC23619c0.Error(new NullPointerException("Data is null"))));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    InterfaceC5597e0 interfaceC5597e03 = this.f82827e._uiState;
                    do {
                        value2 = interfaceC5597e03.getValue();
                    } while (!interfaceC5597e03.compareAndSet(value2, AbstractC23619c0.b.f82723a));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC5597e0 interfaceC5597e04 = this.f82827e._uiState;
                    do {
                        value = interfaceC5597e04.getValue();
                    } while (!interfaceC5597e04.compareAndSet(value, new AbstractC23619c0.Error(((AbstractC76863d.Error) abstractC76863d).getThrowable())));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f82825g = dealDiscoveryResultInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C23651z.this.new b(this.f82825g, continuation);
            bVar.f82823e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r3, r6) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f82822d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L6e
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f82823e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r7)
                goto L59
            L22:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f82823e
                r1 = r7
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                dx1.z r7 = dx1.C23651z.this
                yw1.d r4 = r6.f82825g
                r7.m69452f(r4)
                dx1.z r7 = dx1.C23651z.this
                aw3.e0 r7 = dx1.C23651z.m69555h(r7)
            L37:
                java.lang.Object r4 = r7.getValue()
                r5 = r4
                dx1.c0 r5 = (dx1.AbstractC23619c0) r5
                dx1.c0$b r5 = dx1.AbstractC23619c0.b.f82723a
                boolean r4 = r7.compareAndSet(r4, r5)
                if (r4 == 0) goto L37
                dx1.z r7 = dx1.C23651z.this
                yw1.e r7 = dx1.C23651z.m69554g(r7)
                yw1.d r4 = r6.f82825g
                r6.f82823e = r1
                r6.f82822d = r3
                java.lang.Object r7 = r7.m270729a(r4, r6)
                if (r7 != r0) goto L59
                goto L6d
            L59:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                dx1.z$b$a r3 = new dx1.z$b$a
                dx1.z r4 = dx1.C23651z.this
                r3.<init>(r1, r4)
                r1 = 0
                r6.f82823e = r1
                r6.f82822d = r2
                java.lang.Object r6 = r7.collect(r3, r6)
                if (r6 != r0) goto L6e
            L6d:
                return r0
            L6e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: dx1.C23651z.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.DealDiscoveryListingUiModel$updateNoDealContent$1", m123675f = "DealDiscoveryListingUiModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dx1.z$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f82828d;

        /* renamed from: f */
        public final /* synthetic */ xc0 f82830f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(xc0 xc0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f82830f = xc0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C23651z.this.new c(this.f82830f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Object value;
            AbstractC23619c0.NoDealResult noDealResult;
            C23268a.m68194g();
            if (this.f82828d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC23619c0 value2 = C23651z.this.mo69442c().getValue();
            if (value2 instanceof AbstractC23619c0.NoDealResult) {
                C23651z c23651z = C23651z.this;
                if (c23651z.noDealSectionList != null) {
                    List<NoDealResultData> listM69560m = c23651z.m69560m();
                    xc0 xc0Var = this.f82830f;
                    Iterator<T> it = listM69560m.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((NoDealResultData) next).getErrorStateId() == xc0Var) {
                            break;
                        }
                    }
                    NoDealResultData noDealResultData = (NoDealResultData) next;
                    if (noDealResultData != null) {
                        InterfaceC5597e0 interfaceC5597e0 = C23651z.this._uiState;
                        do {
                            value = interfaceC5597e0.getValue();
                            noDealResult = (AbstractC23619c0.NoDealResult) value2;
                        } while (!interfaceC5597e0.compareAndSet(value, new AbstractC23619c0.NoDealResult(C25933r1.m76824l(noDealResultData), noDealResult.getListingResult(), noDealResult.getResultInput())));
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C23651z(@NotNull C86247e dealListingUseCase, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(dealListingUseCase, "dealListingUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.dealListingUseCase = dealListingUseCase;
        this.coroutineScope = coroutineScope;
        InterfaceC5597e0<AbstractC23619c0> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC23619c0.b.f82723a);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @Override // dx1.AbstractC23617b0
    /* renamed from: a */
    public void mo69441a(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> filterCriteria) {
        Intrinsics.checkNotNullParameter(filterCriteria, "filterCriteria");
        m69557j(DealDiscoveryResultInput.m270723b(getDefaultResultInput(), null, null, null, filterCriteria, 7, null));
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
        m69557j(getDefaultResultInput());
    }

    /* renamed from: j */
    public void m69557j(@NotNull DealDiscoveryResultInput resultInput) {
        Intrinsics.checkNotNullParameter(resultInput, "resultInput");
        C84086k.m264625d(this.coroutineScope, null, null, new b(resultInput, null), 3, null);
    }

    /* renamed from: k */
    public final List<InterfaceC5666o> m69558k(NoDealsFoundData noDealResult) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(noDealResult.getDealsHeader());
        List<AbstractC5659h> listM30435d = noDealResult.m30435d();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM30435d, 10));
        for (AbstractC5659h c5662k : listM30435d) {
            if (c5662k instanceof C5662k) {
                C5662k c5662k2 = (C5662k) c5662k;
                boolean z14 = c5662k2.getData().m97514a().size() > 2 && getDefaultResultInput().m270725c().m146515a() != null;
                QuickAccessFilterPillData data = c5662k2.getData();
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = getDefaultResultInput().m270727e().m146515a();
                if (shoppingSearchCriteriaInputM146515a == null) {
                    shoppingSearchCriteriaInputM146515a = new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null);
                }
                c5662k = new C5662k(data, shoppingSearchCriteriaInputM146515a, z14);
            }
            arrayList2.add(c5662k);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            arrayList.add(new DealListingFiltersData(arrayList2));
        }
        return arrayList;
    }

    /* renamed from: l */
    public final List<InterfaceC5666o> m69559l(AbstractC86245c.DealPresent dealDiscoveryListingResult) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(dealDiscoveryListingResult.getDealsListingData().getDealsHeader());
        List<AbstractC5659h> listM25883c = dealDiscoveryListingResult.getDealsListingData().m25883c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM25883c, 10));
        Iterator<T> it = listM25883c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AbstractC5659h c5662k = (AbstractC5659h) it.next();
            if (c5662k instanceof C5662k) {
                C5662k c5662k2 = (C5662k) c5662k;
                boolean z14 = c5662k2.getData().m97514a().size() > 2 && getDefaultResultInput().m270725c().m146515a() != null;
                QuickAccessFilterPillData data = c5662k2.getData();
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = getDefaultResultInput().m270727e().m146515a();
                if (shoppingSearchCriteriaInputM146515a == null) {
                    shoppingSearchCriteriaInputM146515a = new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null);
                }
                c5662k = new C5662k(data, shoppingSearchCriteriaInputM146515a, z14);
            }
            arrayList2.add(c5662k);
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            arrayList.add(new DealListingFiltersData(arrayList2));
        }
        for (DealSection dealSection : dealDiscoveryListingResult.getDealsListingData().m25882b()) {
            DealGroupHeaderData header = dealSection.getHeader();
            if (header != null) {
                arrayList.add(header);
            }
            Iterator<T> it4 = dealSection.m270731b().iterator();
            while (it4.hasNext()) {
                arrayList.add((InterfaceC5655d) it4.next());
            }
            InterfaceC5666o button = dealSection.getButton();
            if (button == null) {
                button = new DealGroupSectionSpacer(1);
            }
            arrayList.add(button);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: m */
    public final List<NoDealResultData> m69560m() {
        List<NoDealResultData> list = this.noDealSectionList;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("noDealSectionList");
        return null;
    }

    /* renamed from: n */
    public final void m69561n(@NotNull List<NoDealResultData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.noDealSectionList = list;
    }

    /* renamed from: o */
    public final void m69562o(@NotNull xc0 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C84086k.m264625d(this.coroutineScope, null, null, new c(type, null), 3, null);
    }

    /* renamed from: p */
    public final AbstractC23619c0 m69563p(AbstractC86245c dealDiscoveryListingResult) {
        Object next;
        if (dealDiscoveryListingResult instanceof AbstractC86245c.DealPresent) {
            AbstractC86245c.DealPresent dealPresent = (AbstractC86245c.DealPresent) dealDiscoveryListingResult;
            DealDiscoveryResultInput currentDealCriteriaInput = dealPresent.getDealsListingData().getCurrentDealCriteriaInput();
            if (currentDealCriteriaInput != null) {
                m69451e(currentDealCriteriaInput);
            }
            return new AbstractC23619c0.Success(new DealDiscoveryResult(m69559l(dealPresent), dealPresent.getDealsListingData().m25885e()), dealPresent.getDealsListingData().getCurrentDealCriteriaInput());
        }
        if (!(dealDiscoveryListingResult instanceof AbstractC86245c.NoDealResult)) {
            if (dealDiscoveryListingResult instanceof AbstractC86245c.DataFailure) {
                return new AbstractC23619c0.Error(((AbstractC86245c.DataFailure) dealDiscoveryListingResult).getThrowable());
            }
            throw new NoWhenBranchMatchedException();
        }
        NoDealsFoundData noDealResultData = ((AbstractC86245c.NoDealResult) dealDiscoveryListingResult).getNoDealResultData();
        m69561n(noDealResultData.m30436e());
        Iterator<T> it = noDealResultData.m30436e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((NoDealResultData) next).getErrorStateId() == noDealResultData.getStateType()) {
                break;
            }
        }
        NoDealResultData noDealResultData2 = (NoDealResultData) next;
        DealDiscoveryResultInput dealSearchCriteriaInput = noDealResultData.getDealSearchCriteriaInput();
        if (dealSearchCriteriaInput != null) {
            m69451e(dealSearchCriteriaInput);
        }
        return noDealResultData2 != null ? new AbstractC23619c0.NoDealResult(C25933r1.m76824l(noDealResultData2), new DealDiscoveryResult(m69558k(noDealResultData), noDealResultData.m30434c()), noDealResultData.getDealSearchCriteriaInput()) : new AbstractC23619c0.Error(new Throwable("No matching no-deal found"));
    }
}

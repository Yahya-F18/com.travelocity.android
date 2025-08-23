package nx1;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadData;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.RegionNames;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.Suggestion;
import du3.C23268a;
import jx1.AbstractC38409a;
import jx1.C38411c;
import jx1.DealsSearchFormData;
import jx1.EnumC38412d;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kx1.DealsSearchFormParams;
import kx1.DealsTravelers;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityInput;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import nx1.AbstractC56391p;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsSearchFormUiModel.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001/B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u000eJ!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00020\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\bH\u0000¢\u0006\u0004\b,\u0010\fJ\u000f\u0010-\u001a\u0004\u0018\u00010'¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020B0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020B0F8\u0006¢\u0006\f\n\u0004\b\u000b\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020K0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010DR\u001d\u0010N\u001a\b\u0012\u0004\u0012\u00020K0F8\u0006¢\u0006\f\n\u0004\b8\u0010G\u001a\u0004\bM\u0010I¨\u0006O"}, m122960d2 = {"Lnx1/o;", "", "Ljx1/c;", "dealsSearchFormUseCase", "Lxv3/o0;", "coroutineScope", "<init>", "(Ljx1/c;Lxv3/o0;)V", "Lyw1/d;", "searchFormCriteria", "", "g", "(Lyw1/d;)V", "p", "()V", "Ljx1/d;", "screenState", "o", "(Ljx1/d;)V", "n", "Lmd0/u40;", "contextInput", "Ln10/a;", "locationField", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "k", "(Lmd0/u40;Ln10/a;)Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "Lkotlin/Function1;", "Ljx1/a;", "onAction", "t", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "selectedSuggestions", "r", "(Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;)V", "", "j", "()Ljava/lang/String;", "Lq10/i;", "basicTravelerSelectorFragment", "s", "(Lq10/i;)V", "defaultResultInput", "q", "h", "()Lq10/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljx1/c;", "b", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "i", "()Ln0/i1;", "fullScreenComponentState", "d", "Lyw1/d;", "Lkx1/a;", "e", "Lkx1/a;", "dealsSearchFormParams", "Law3/e0;", "", PhoneLaunchActivity.TAG, "Law3/e0;", "_isSearchButtonClicked", "Law3/s0;", "Law3/s0;", "m", "()Law3/s0;", "isSearchButtonClicked", "Lnx1/p;", "_uiState", "l", "uiState", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nx1.o */
/* loaded from: classes18.dex */
public final class C56390o {

    /* renamed from: j */
    public static final int f223479j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C38411c dealsSearchFormUseCase;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC38412d> fullScreenComponentState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public DealDiscoveryResultInput searchFormCriteria;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public DealsSearchFormParams dealsSearchFormParams;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isSearchButtonClicked;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isSearchButtonClicked;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC56391p> _uiState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC56391p> uiState;

    /* compiled from: DealsSearchFormUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lnx1/o$a;", "", "Lxv3/o0;", "coroutineScope", "Lnx1/o;", "create", "(Lxv3/o0;)Lnx1/o;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx1.o$a */
    public interface a {
        @NotNull
        C56390o create(@NotNull InterfaceC84103o0 coroutineScope);
    }

    /* compiled from: DealsSearchFormUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormUiModel$fetchSearchForm$1", m123675f = "DealsSearchFormUiModel.kt", m123676l = {47, 47}, m123677m = "invokeSuspend")
    /* renamed from: nx1.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223489d;

        /* renamed from: f */
        public final /* synthetic */ DealDiscoveryResultInput f223491f;

        /* compiled from: DealsSearchFormUiModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nx1.o$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C56390o f223492d;

            /* compiled from: DealsSearchFormUiModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormUiModel$fetchSearchForm$1$1", m123675f = "DealsSearchFormUiModel.kt", m123676l = {49, 50, 57, 58}, m123677m = "emit")
            /* renamed from: nx1.o$b$a$a, reason: collision with other inner class name */
            public static final class C90018a extends ContinuationImpl {

                /* renamed from: d */
                public Object f223493d;

                /* renamed from: e */
                public /* synthetic */ Object f223494e;

                /* renamed from: f */
                public final /* synthetic */ a<T> f223495f;

                /* renamed from: g */
                public int f223496g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90018a(a<? super T> aVar, Continuation<? super C90018a> continuation) {
                    super(continuation);
                    this.f223495f = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f223494e = obj;
                    this.f223496g |= Integer.MIN_VALUE;
                    return this.f223495f.emit(null, this);
                }
            }

            public a(C56390o c56390o) {
                this.f223492d = c56390o;
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
            
                if (r7.emit(r9, r0) == r1) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00ba, code lost:
            
                if (r9.emit(r2, r0) == r1) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L48;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<jx1.DealsSearchFormData> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    Method dump skipped, instructions count: 231
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: nx1.C56390o.b.a.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DealDiscoveryResultInput dealDiscoveryResultInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f223491f = dealDiscoveryResultInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C56390o.this.new b(this.f223491f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        
            if (((aw3.InterfaceC5604i) r5).collect(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f223489d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L4b
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L39
            L1e:
                kotlin.ResultKt.m122984b(r5)
                nx1.o r5 = nx1.C56390o.this
                yw1.d r1 = r4.f223491f
                r5.m175679q(r1)
                nx1.o r5 = nx1.C56390o.this
                jx1.c r5 = nx1.C56390o.m175664b(r5)
                yw1.d r1 = r4.f223491f
                r4.f223489d = r3
                java.lang.Object r5 = r5.m114912a(r1, r4)
                if (r5 != r0) goto L39
                goto L4a
            L39:
                aw3.i r5 = (aw3.InterfaceC5604i) r5
                nx1.o$b$a r1 = new nx1.o$b$a
                nx1.o r3 = nx1.C56390o.this
                r1.<init>(r3)
                r4.f223489d = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L4b
            L4a:
                return r0
            L4b:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: nx1.C56390o.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsSearchFormUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormUiModel$getLocationFieldError$2$1", m123675f = "DealsSearchFormUiModel.kt", m123676l = {139}, m123677m = "invokeSuspend")
    /* renamed from: nx1.o$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223497d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C56390o.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f223497d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C56390o.this._isSearchButtonClicked;
                Boolean boolM123669a = Boxing.m123669a(false);
                this.f223497d = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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

    /* compiled from: DealsSearchFormUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormUiModel$updateSuggestion$1", m123675f = "DealsSearchFormUiModel.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "invokeSuspend")
    /* renamed from: nx1.o$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223499d;

        /* renamed from: f */
        public final /* synthetic */ Suggestion f223501f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Suggestion suggestion, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f223501f = suggestion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C56390o.this.new d(this.f223501f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b;
            DealsSearchFormData dealsSearchFormData;
            DealsSearchFormData dealsSearchFormData2;
            EgdsSearchFormLocationField locationField;
            String primaryDisplayName;
            RegionNames regionNames;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f223499d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC56391p.c cVar = (AbstractC56391p.c) C56390o.this._uiState.getValue();
                DealsSearchFormData dealsSearchFormDataM114903b = null;
                if (cVar == null || (dealsSearchFormData2 = cVar.getDealsSearchFormData()) == null || (locationField = dealsSearchFormData2.getLocationField()) == null) {
                    egdsSearchFormLocationFieldM167774b = null;
                } else {
                    Suggestion suggestion = this.f223501f;
                    if (suggestion == null || (regionNames = suggestion.getRegionNames()) == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) {
                        primaryDisplayName = "";
                    }
                    egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(locationField, null, null, null, null, null, null, null, null, null, null, null, null, null, null, primaryDisplayName, null, null, null, null, null, 1032191, null);
                }
                InterfaceC5597e0 interfaceC5597e0 = C56390o.this._uiState;
                if (cVar != null && (dealsSearchFormData = cVar.getDealsSearchFormData()) != null) {
                    dealsSearchFormDataM114903b = DealsSearchFormData.m114903b(dealsSearchFormData, egdsSearchFormLocationFieldM167774b, null, null, null, null, 30, null);
                }
                AbstractC56391p.c cVar2 = new AbstractC56391p.c(dealsSearchFormDataM114903b);
                this.f223499d = 1;
                if (interfaceC5597e0.emit(cVar2, this) == objM68194g) {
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

    /* compiled from: DealsSearchFormUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormUiModel$updateTravelerSelection$1", m123675f = "DealsSearchFormUiModel.kt", m123676l = {152}, m123677m = "invokeSuspend")
    /* renamed from: nx1.o$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223502d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C56390o.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DealsSearchFormData dealsSearchFormData;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f223502d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC56391p.c cVar = (AbstractC56391p.c) C56390o.this._uiState.getValue();
                InterfaceC5597e0 interfaceC5597e0 = C56390o.this._uiState;
                DealsSearchFormData dealsSearchFormDataM114903b = null;
                dealsSearchFormDataM114903b = null;
                if (cVar != null && (dealsSearchFormData = cVar.getDealsSearchFormData()) != null) {
                    DealsTravelers dealsTravelers = C56390o.this.dealsSearchFormParams.getDealsTravelers();
                    dealsSearchFormDataM114903b = DealsSearchFormData.m114903b(dealsSearchFormData, null, dealsTravelers != null ? dealsTravelers.getSelectorFragment() : null, null, null, null, 29, null);
                }
                AbstractC56391p.c cVar2 = new AbstractC56391p.c(dealsSearchFormDataM114903b);
                this.f223502d = 1;
                if (interfaceC5597e0.emit(cVar2, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsSearchFormUiModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormUiModel$validateSearchForm$2", m123675f = "DealsSearchFormUiModel.kt", m123676l = {108}, m123677m = "invokeSuspend")
    /* renamed from: nx1.o$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223504d;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C56390o.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f223504d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = C56390o.this._isSearchButtonClicked;
                Boolean boolM123669a = Boxing.m123669a(true);
                this.f223504d = 1;
                if (interfaceC5597e0.emit(boolM123669a, this) == objM68194g) {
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

    public C56390o(@NotNull C38411c dealsSearchFormUseCase, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(dealsSearchFormUseCase, "dealsSearchFormUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.dealsSearchFormUseCase = dealsSearchFormUseCase;
        this.coroutineScope = coroutineScope;
        this.fullScreenComponentState = C53513x2.m167685f(EnumC38412d.f148315f, null, 2, null);
        this.searchFormCriteria = new DealDiscoveryResultInput(null, null, null, null, 15, null);
        this.dealsSearchFormParams = new DealsSearchFormParams(null, null, 3, null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._isSearchButtonClicked = interfaceC5597e0M25784a;
        this.isSearchButtonClicked = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC56391p> interfaceC5597e0M25784a2 = C5629u0.m25784a(AbstractC56391p.b.f223507a);
        this._uiState = interfaceC5597e0M25784a2;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a2);
    }

    /* renamed from: g */
    public final void m175669g(@NotNull DealDiscoveryResultInput searchFormCriteria) {
        Intrinsics.checkNotNullParameter(searchFormCriteria, "searchFormCriteria");
        C84086k.m264625d(this.coroutineScope, null, null, new b(searchFormCriteria, null), 3, null);
    }

    /* renamed from: h */
    public final EGDSBasicTravelerSelectorFragment m175670h() {
        DealsTravelers dealsTravelers = this.dealsSearchFormParams.getDealsTravelers();
        if (dealsTravelers != null) {
            return dealsTravelers.m133413b();
        }
        return null;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC53449i1<EnumC38412d> m175671i() {
        return this.fullScreenComponentState;
    }

    @NotNull
    /* renamed from: j */
    public final String m175672j() {
        DealsSearchFormData dealsSearchFormData;
        AbstractC56391p.c cVar = (AbstractC56391p.c) this._uiState.getValue();
        EgdsSearchFormLocationField locationField = (cVar == null || (dealsSearchFormData = cVar.getDealsSearchFormData()) == null) ? null : dealsSearchFormData.getLocationField();
        String value = locationField != null ? locationField.getValue() : null;
        String str = "";
        if (value == null || value.length() == 0) {
            String errorMessage = locationField != null ? locationField.getErrorMessage() : null;
            if (errorMessage != null) {
                str = errorMessage;
            }
        }
        if (str.length() == 0) {
            C84086k.m264625d(this.coroutineScope, null, null, new c(null), 3, null);
        }
        return str;
    }

    @NotNull
    /* renamed from: k */
    public final DealsTypeaheadData m175673k(@NotNull ContextInput contextInput, EgdsSearchFormLocationField locationField) {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        AbstractC46506w0<String> abstractC46506w0M148364c;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        String strM146515a = (identityInputM146515a == null || (abstractC46506w0M148364c = identityInputM146515a.m148364c()) == null) ? null : abstractC46506w0M148364c.m146515a();
        String str = strM146515a == null ? "" : strM146515a;
        String duaid = identityInputM146515a != null ? identityInputM146515a.getDuaid() : null;
        String str2 = duaid == null ? "" : duaid;
        int siteId = contextInput.getSiteId();
        String locale = contextInput.getLocale();
        String placeholder = locationField != null ? locationField.getPlaceholder() : null;
        String str3 = placeholder == null ? "" : placeholder;
        TypeaheadInfoFragment typeaheadInfoFragment = (locationField == null || (action = locationField.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (info = openTypeaheadActionFragment.getInfo()) == null) ? null : info.getTypeaheadInfoFragment();
        String value = locationField != null ? locationField.getValue() : null;
        return new DealsTypeaheadData(str, str2, siteId, locale, str3, value == null ? "" : value, null, typeaheadInfoFragment, locationField, null, null, false, null, "MMM d", 7744, null);
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC5625s0<AbstractC56391p> m175674l() {
        return this.uiState;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC5625s0<Boolean> m175675m() {
        return this.isSearchButtonClicked;
    }

    /* renamed from: n */
    public final void m175676n() {
        this.fullScreenComponentState.setValue(EnumC38412d.f148315f);
    }

    /* renamed from: o */
    public final void m175677o(@NotNull EnumC38412d screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.fullScreenComponentState.setValue(screenState);
    }

    /* renamed from: p */
    public final void m175678p() {
        m175669g(this.searchFormCriteria);
    }

    /* renamed from: q */
    public final void m175679q(@NotNull DealDiscoveryResultInput defaultResultInput) {
        Intrinsics.checkNotNullParameter(defaultResultInput, "defaultResultInput");
        this.searchFormCriteria = defaultResultInput;
    }

    /* renamed from: r */
    public final void m175680r(Suggestion selectedSuggestions) {
        this.dealsSearchFormParams = DealsSearchFormParams.m133406c(this.dealsSearchFormParams, null, selectedSuggestions, 1, null);
        C84086k.m264625d(this.coroutineScope, null, null, new d(selectedSuggestions, null), 3, null);
        m175676n();
    }

    /* renamed from: s */
    public final void m175681s(@NotNull EGDSBasicTravelerSelectorFragment basicTravelerSelectorFragment) {
        Intrinsics.checkNotNullParameter(basicTravelerSelectorFragment, "basicTravelerSelectorFragment");
        DealsTravelers dealsTravelers = this.dealsSearchFormParams.getDealsTravelers();
        if (dealsTravelers != null) {
            dealsTravelers.m133422k(basicTravelerSelectorFragment);
        }
        m175676n();
        C84086k.m264625d(this.coroutineScope, null, null, new e(null), 3, null);
    }

    /* renamed from: t */
    public final void m175682t(@NotNull Function1<? super AbstractC38409a, Unit> onAction) {
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (m175672j().length() == 0) {
            onAction.invoke(new AbstractC38409a.OnSearchButtonClicked(this.dealsSearchFormParams.m133407a(new MutablePropertyReference0Impl(this) { // from class: nx1.o.f
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C56390o) this.receiver).searchFormCriteria;
                }
            })));
        } else {
            C84086k.m264625d(this.coroutineScope, null, null, new g(null), 3, null);
        }
    }
}

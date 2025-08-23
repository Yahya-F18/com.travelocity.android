package hb2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import hb2.C31739k2;
import java.util.List;
import kb2.AbstractC39132z1;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.TripsSubscriptionAttributesInput;
import org.jetbrains.annotations.NotNull;
import s30.TripsSaveItem;
import s30.TripsView;
import tv2.AbstractC74249l0;
import tv2.C74237f0;
import tv2.C74239g0;
import tv2.C74245j0;
import tv2.C74248l;
import tv2.C74250m;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: TripsSaveItem.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a®\u0001\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2.\b\u0002\u0010\u0013\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a}\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042.\b\u0002\u0010\u0013\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aM\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aA\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00042\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b!\u0010\"\u001aI\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010$\u001aM\u0010.\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b.\u0010/\u001a\u0085\u0001\u00109\u001a\u00020\u000b2*\u00103\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003020100\"\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u000302012\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u00105\u001a\u0002042\u0016\b\u0002\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\u0016\u00108\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000302\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002¢\u0006\u0004\b9\u0010:*F\u0010;\" \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0004\u0012\u00020\u000b0\u00112 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0004\u0012\u00020\u000b0\u0011¨\u0006@²\u0006\u000e\u0010<\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010=\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010?\u001a\u0004\u0018\u00010>8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkb2/s1;", "data", "", "swipe", "Lkotlin/Function1;", "Lkb2/k2;", "Lkotlin/ParameterName;", "name", "tripsView", "", "onResult", "Lkotlin/Function0;", "onDrawerClosed", "onClick", "onActionPerformed", "Lkotlin/Function2;", "Lcom/eg/shareduicomponents/legacy/trips/composables/FavoriteContent;", "onFavoriteContent", "R", "(Landroidx/compose/ui/Modifier;Lkb2/s1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "", "tag", "onSelectionChanged", "isHeartColored", "isLoading", "N", "(Landroidx/compose/ui/Modifier;Lkb2/s1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "I", "(Landroidx/compose/ui/Modifier;Lkb2/s1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/a;II)V", "Lkb2/z1$a;", "isEnabled", "B", "(Landroidx/compose/ui/Modifier;Lkb2/z1$a;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "F", "(Landroidx/compose/ui/Modifier;Lkb2/s1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "viewModel", "Lxv3/o0;", "scope", "Lvj0/d;", "signalProvider", "Ltv2/l;", "onAnchorPriceSignal", "Ltv2/g0;", "onSaveButtonActionSignal", "q0", "(Lkb2/s1;Lxv3/o0;Lvj0/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "Lkotlin/reflect/KClass;", "Ltv2/l0;", "signals", "Lkotlin/coroutines/CoroutineContext;", "signalDispatcher", "", "onError", "onSignal", "s0", "([Lkotlin/reflect/KClass;Lxv3/o0;Lvj0/d;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "FavoriteContent", "showDrawer", "saveItemWithOneClick", "Lmd0/z14;", "subscriptionAttributes", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.k2 */
/* loaded from: classes19.dex */
public final class C31739k2 {

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hb2.k2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsSaveItemVM f119280d;

        /* renamed from: e */
        public final /* synthetic */ String f119281e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f119282f;

        /* renamed from: g */
        public final /* synthetic */ boolean f119283g;

        /* renamed from: h */
        public final /* synthetic */ boolean f119284h;

        public a(TripsSaveItemVM tripsSaveItemVM, String str, Function0<Unit> function0, boolean z14, boolean z15) {
            this.f119280d = tripsSaveItemVM;
            this.f119281e = str;
            this.f119282f = function0;
            this.f119283g = z14;
            this.f119284h = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m94285h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m94286g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1908336883, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripSaveItemView.<anonymous> (TripsSaveItem.kt:231)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            TripsSaveItemVM tripsSaveItemVM = this.f119280d;
            String str = this.f119281e;
            interfaceC3048a.mo12271u(750299198);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f119282f);
            final Function0<Unit> function0 = this.f119282f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hb2.j2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31739k2.a.m94285h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C31739k2.m94220I(companion, tripsSaveItemVM, str, (Function0) objMo12199O, this.f119283g, this.f119284h, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94286g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.composables.TripsSaveItemKt$TripsSaveItem$4$1", m123675f = "TripsSaveItem.kt", m123676l = {166}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: hb2.k2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119285d;

        /* renamed from: e */
        public /* synthetic */ Object f119286e;

        /* renamed from: f */
        public final /* synthetic */ TripsSaveItemVM f119287f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f119288g;

        /* renamed from: h */
        public final /* synthetic */ boolean f119289h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<TripsSubscriptionAttributesInput> f119290i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f119291j;

        /* renamed from: k */
        public final /* synthetic */ ContextInput f119292k;

        /* compiled from: TripsSaveItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hb2.k2$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ TripsSaveItemVM f119293d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f119294e;

            public a(TripsSaveItemVM tripsSaveItemVM, Function0<Unit> function0) {
                this.f119293d = tripsSaveItemVM;
                this.f119294e = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(EnumC49272mm enumC49272mm, Continuation<? super Unit> continuation) {
                if (enumC49272mm == EnumC49272mm.f195810h && this.f119293d.m116824A()) {
                    this.f119294e.invoke();
                }
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hb2.k2$b$b, reason: collision with other inner class name */
        public static final class C89750b implements InterfaceC5604i<EnumC49272mm> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f119295d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: hb2.k2$b$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f119296d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.legacy.trips.composables.TripsSaveItemKt$TripsSaveItem$4$1$invokeSuspend$$inlined$mapNotNull$1$2", m123675f = "TripsSaveItem.kt", m123676l = {52}, m123677m = "emit")
                /* renamed from: hb2.k2$b$b$a$a, reason: collision with other inner class name */
                public static final class C89751a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f119297d;

                    /* renamed from: e */
                    public int f119298e;

                    public C89751a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f119297d = obj;
                        this.f119298e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f119296d = interfaceC5606j;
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
                        boolean r0 = r6 instanceof hb2.C31739k2.b.C89750b.a.C89751a
                        if (r0 == 0) goto L13
                        r0 = r6
                        hb2.k2$b$b$a$a r0 = (hb2.C31739k2.b.C89750b.a.C89751a) r0
                        int r1 = r0.f119298e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f119298e = r1
                        goto L18
                    L13:
                        hb2.k2$b$b$a$a r0 = new hb2.k2$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f119297d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f119298e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L53
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f119296d
                        md0.ck1 r5 = (md0.IdentityInput) r5
                        if (r5 == 0) goto L47
                        ma.w0 r5 = r5.m148362a()
                        if (r5 == 0) goto L47
                        java.lang.Object r5 = r5.m146515a()
                        md0.mm r5 = (md0.EnumC49272mm) r5
                        goto L48
                    L47:
                        r5 = 0
                    L48:
                        if (r5 == 0) goto L53
                        r0.f119298e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L53
                        return r1
                    L53:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: hb2.C31739k2.b.C89750b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C89750b(InterfaceC5604i interfaceC5604i) {
                this.f119295d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EnumC49272mm> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f119295d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TripsSaveItemVM tripsSaveItemVM, InterfaceC77835d interfaceC77835d, boolean z14, InterfaceC53449i1<TripsSubscriptionAttributesInput> interfaceC53449i1, Function0<Unit> function0, ContextInput contextInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f119287f = tripsSaveItemVM;
            this.f119288g = interfaceC77835d;
            this.f119289h = z14;
            this.f119290i = interfaceC53449i1;
            this.f119291j = function0;
            this.f119292k = contextInput;
        }

        /* renamed from: C */
        public static final IdentityInput m94287C(ContextInput contextInput) {
            AbstractC46506w0<IdentityInput> abstractC46506w0M158964h = contextInput.m158964h();
            if (abstractC46506w0M158964h != null) {
                return abstractC46506w0M158964h.m146515a();
            }
            return null;
        }

        /* renamed from: x */
        public static final Unit m94291x(TripsSaveItemVM tripsSaveItemVM, InterfaceC53449i1 interfaceC53449i1, C74248l c74248l) {
            String anchorPrice = c74248l.getPayload().getAnchorPrice();
            if (anchorPrice != null) {
                TripsSaveItem.SubscriptionAttributes subscriptionAttributes = tripsSaveItemVM.getSubscriptionAttributes();
                if ((subscriptionAttributes != null ? subscriptionAttributes.getAnchorPrice() : null) == null) {
                    C31739k2.m94236Y(interfaceC53449i1, new TripsSubscriptionAttributesInput(AbstractC46506w0.INSTANCE.m146518b(anchorPrice), null, 2, null));
                    tripsSaveItemVM.m116834K(new TripsSaveItem.SubscriptionAttributes(anchorPrice));
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m94292y(Function0 function0, C74239g0 c74239g0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f119287f, this.f119288g, this.f119289h, this.f119290i, this.f119291j, this.f119292k, continuation);
            bVar.f119286e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f119285d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f119286e;
                final TripsSaveItemVM tripsSaveItemVM = this.f119287f;
                InterfaceC77835d interfaceC77835d = this.f119288g;
                final InterfaceC53449i1<TripsSubscriptionAttributesInput> interfaceC53449i1 = this.f119290i;
                Function1 function1 = new Function1() { // from class: hb2.l2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31739k2.b.m94291x(tripsSaveItemVM, interfaceC53449i1, (C74248l) obj2);
                    }
                };
                final Function0<Unit> function0 = this.f119291j;
                C31739k2.m94271q0(tripsSaveItemVM, interfaceC84103o0, interfaceC77835d, function1, new Function1() { // from class: hb2.m2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31739k2.b.m94292y(function0, (C74239g0) obj2);
                    }
                });
                if (!this.f119289h) {
                    final ContextInput contextInput = this.f119292k;
                    C89750b c89750b = new C89750b(C53493s2.m167632s(new Function0() { // from class: hb2.n2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31739k2.b.m94287C(contextInput);
                        }
                    }));
                    a aVar = new a(this.f119287f, this.f119291j);
                    this.f119285d = 1;
                    if (c89750b.collect(aVar, this) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsSaveItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hb2.k2$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f119300a;

        static {
            int[] iArr = new int[TripsSaveItemVM.b.values().length];
            try {
                iArr[TripsSaveItemVM.b.f151674d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripsSaveItemVM.b.f151675e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f119300a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94213B(androidx.compose.p019ui.Modifier r22, final kb2.AbstractC39132z1.TripsSaveItemButtonView r23, final java.lang.String r24, final boolean r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31739k2.m94213B(androidx.compose.ui.Modifier, kb2.z1$a, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m94214C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m94215D(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m94216E(Modifier modifier, AbstractC39132z1.TripsSaveItemButtonView tripsSaveItemButtonView, String str, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94213B(modifier, tripsSaveItemButtonView, str, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94217F(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kb2.TripsSaveItemVM r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31739k2.m94217F(androidx.compose.ui.Modifier, kb2.s1, java.lang.String, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m94218G(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m94219H(Modifier modifier, TripsSaveItemVM tripsSaveItemVM, String str, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94217F(modifier, tripsSaveItemVM, str, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0114  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94220I(androidx.compose.p019ui.Modifier r17, final kb2.TripsSaveItemVM r18, final java.lang.String r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, boolean r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31739k2.m94220I(androidx.compose.ui.Modifier, kb2.s1, java.lang.String, kotlin.jvm.functions.Function0, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m94221J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m94222K(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m94223L(Function0 function0, boolean z14) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m94224M(Modifier modifier, TripsSaveItemVM tripsSaveItemVM, String str, Function0 function0, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94220I(modifier, tripsSaveItemVM, str, function0, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94225N(androidx.compose.p019ui.Modifier r18, final kb2.TripsSaveItemVM r19, final java.lang.String r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, boolean r22, boolean r23, kotlin.jvm.functions.Function4<? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31739k2.m94225N(androidx.compose.ui.Modifier, kb2.s1, java.lang.String, kotlin.jvm.functions.Function0, boolean, boolean, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m94226O() {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m94227P(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m94228Q(Modifier modifier, TripsSaveItemVM tripsSaveItemVM, String str, Function0 function0, boolean z14, boolean z15, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94225N(modifier, tripsSaveItemVM, str, function0, z14, z15, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94229R(androidx.compose.p019ui.Modifier r38, @org.jetbrains.annotations.NotNull final kb2.TripsSaveItemVM r39, boolean r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, kotlin.jvm.functions.Function4<? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31739k2.m94229R(androidx.compose.ui.Modifier, kb2.s1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m94230S() {
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final boolean m94231T(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: U */
    public static final void m94232U(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: V */
    public static final boolean m94233V(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: W */
    public static final void m94234W(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X */
    public static final TripsSubscriptionAttributesInput m94235X(InterfaceC53449i1<TripsSubscriptionAttributesInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: Y */
    public static final void m94236Y(InterfaceC53449i1<TripsSubscriptionAttributesInput> interfaceC53449i1, TripsSubscriptionAttributesInput tripsSubscriptionAttributesInput) {
        interfaceC53449i1.setValue(tripsSubscriptionAttributesInput);
    }

    /* renamed from: Z */
    public static final Unit m94237Z(Function1 function1, final InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, TripsSaveItemVM tripsSaveItemVM, TripsViewData tripsViewData) {
        TripsViewData tripsViewData2;
        TripsViewData tripsViewDataM116738b;
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        m94234W(interfaceC53449i1, false);
        if (C39129y1.m116903g(tripsViewData) != null) {
            tripsViewData2 = tripsViewData;
            tripsViewDataM116738b = TripsViewData.m116738b(tripsViewData2, null, null, null, new Function0() { // from class: hb2.n1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C31739k2.m94239a0(interfaceC53449i12);
                }
            }, 7, null);
        } else {
            tripsViewData2 = tripsViewData;
            tripsViewDataM116738b = tripsViewData2;
        }
        function1.invoke(tripsViewDataM116738b);
        interfaceC77835d.publish(new C74250m());
        List<TripsView.TripsSideEffect> listM116741d = tripsViewData2.m116741d();
        if (listM116741d == null) {
            return null;
        }
        for (TripsView.TripsSideEffect tripsSideEffect : listM116741d) {
            if (tripsSideEffect.getTripsChangeSaveItemState() != null) {
                tripsSaveItemVM.m116850q(tripsSideEffect, new Function1() { // from class: hb2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31739k2.m94241b0(interfaceC77835d, (C74245j0) obj);
                    }
                });
            }
            if (tripsSideEffect.getTripsSaveActionSheet() != null) {
                tripsSaveItemVM.m116849p(tripsSideEffect, new Function1() { // from class: hb2.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31739k2.m94243c0(interfaceC77835d, (C74237f0) obj);
                    }
                });
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m94239a0(InterfaceC53449i1 interfaceC53449i1) {
        m94265n0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m94241b0(InterfaceC77835d interfaceC77835d, C74245j0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC77835d.publish(signal);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m94243c0(InterfaceC77835d interfaceC77835d, C74237f0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC77835d.publish(signal);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m94245d0(Function1 function1, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m94247e0() {
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m94249f0(Function0 function0, TripsSaveItemVM tripsSaveItemVM, ContextInput contextInput, AbstractC74583o abstractC74583o, Context context, InterfaceC74590v interfaceC74590v, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        function0.invoke();
        tripsSaveItemVM.m116830G(contextInput, abstractC74583o);
        int i14 = c.f119300a[tripsSaveItemVM.m116842i(contextInput, abstractC74583o).ordinal()];
        if (i14 == 1) {
            tripsSaveItemVM.m116828E(context, interfaceC74590v);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            boolean zM116857x = tripsSaveItemVM.m116857x(abstractC74583o, contextInput);
            if (zM116857x) {
                m94232U(interfaceC53449i1, true);
            } else {
                if (zM116857x) {
                    throw new NoWhenBranchMatchedException();
                }
                m94265n0(interfaceC53449i12, true);
            }
            tripsSaveItemVM.m116833J(interfaceC74590v, z14);
        }
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m94251g0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m94253h0(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        function0.invoke();
        m94265n0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m94255i0(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, TripsViewData tripsViewData) {
        if (tripsViewData != null) {
        }
        m94265n0(interfaceC53449i1, false);
        m94234W(interfaceC53449i12, false);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m94257j0(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m94234W(interfaceC53449i1, true);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m94259k0(Modifier modifier, TripsSaveItemVM tripsSaveItemVM, boolean z14, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94229R(modifier, tripsSaveItemVM, z14, function1, function0, function02, function03, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m94261l0() {
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final boolean m94263m0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n0 */
    public static final void m94265n0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q0 */
    public static final void m94271q0(@NotNull final TripsSaveItemVM viewModel, @NotNull InterfaceC84103o0 scope, @NotNull InterfaceC77835d signalProvider, @NotNull final Function1<? super C74248l, Unit> onAnchorPriceSignal, @NotNull final Function1<? super C74239g0, Unit> onSaveButtonActionSignal) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(onAnchorPriceSignal, "onAnchorPriceSignal");
        Intrinsics.checkNotNullParameter(onSaveButtonActionSignal, "onSaveButtonActionSignal");
        m94277t0(new KClass[]{Reflection.m123839c(C74245j0.class), Reflection.m123839c(C74248l.class), Reflection.m123839c(C74239g0.class)}, scope, signalProvider, null, null, new Function1() { // from class: hb2.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C31739k2.m94273r0(viewModel, onSaveButtonActionSignal, onAnchorPriceSignal, (AbstractC74249l0) obj);
            }
        }, 24, null);
    }

    /* renamed from: r0 */
    public static final Unit m94273r0(TripsSaveItemVM tripsSaveItemVM, Function1 function1, Function1 function12, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74245j0) {
            C74245j0 c74245j0 = (C74245j0) signal;
            if (Intrinsics.m123810e(tripsSaveItemVM.getItemId(), c74245j0.getPayload().getItemId())) {
                tripsSaveItemVM.m116851r(c74245j0);
            }
        } else if (signal instanceof C74239g0) {
            if (tripsSaveItemVM.m116825B((C74239g0) signal)) {
                function1.invoke(signal);
            }
        } else if (signal instanceof C74248l) {
            function12.invoke(signal);
        }
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final void m94275s0(KClass<? extends AbstractC74249l0<?>>[] kClassArr, InterfaceC84103o0 interfaceC84103o0, InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1<? super Throwable, Unit> function1, Function1<? super AbstractC74249l0<?>, Unit> function12) {
        for (KClass<? extends AbstractC74249l0<?>> kClass : kClassArr) {
            interfaceC77835d.subscribe(kClass, interfaceC84103o0, coroutineContext, function1, function12);
        }
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m94277t0(KClass[] kClassArr, InterfaceC84103o0 interfaceC84103o0, InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            coroutineContext = C84060e1.m264496c();
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i14 & 16) != 0) {
            function1 = null;
        }
        m94275s0(kClassArr, interfaceC84103o0, interfaceC77835d, coroutineContext2, function1, function12);
    }
}

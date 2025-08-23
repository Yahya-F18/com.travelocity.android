package kp2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cf3.C8145a;
import com.expediagroup.egds.components.core.composables.C18424f;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gb3.C29275d;
import gb3.C29279h;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC73805a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp2.C41469a0;
import mp2.ValidationCallback;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import np2.C55839e;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import ro2.C65767a;
import sb3.EGDSErrorSummaryAttributes;
import tz2.InterfaceC74590v;
import uo2.C76118a;
import uo2.C76120c;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: BasicTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0089\u0001\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00042\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001ao\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00042\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 H\u0003¢\u0006\u0004\b\"\u0010#\u001a5\u0010$\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b'\u0010(¨\u0006+²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lq10/i;", "basicTravelerSelector", "Lro2/a;", "cabinClass", "Lkotlin/Function1;", "Lto2/a;", "", "cabinClassAction", "", "checkMaxTraveler", "showErrorForMaxTraveler", "Lkotlin/Function0;", "onPostExitAnimation", "onDoneClick", "onCloseClick", "D", "(Lq10/i;Lro2/a;Lkotlin/jvm/functions/Function1;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lnp2/e;", "viewModel", "e0", "(Lnp2/e;Lkotlin/jvm/functions/Function1;)V", "V", "(Lq10/i;Lnp2/e;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Y", "(Lnp2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "", "subTitles", "x", "(Lnp2/e;ZZLkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lkp2/a;", "basicData", "Ln0/i1;", "maxEnabled", "N", "(Lkp2/a;Lnp2/e;ZLn0/i1;Landroidx/compose/runtime/a;I)V", "S", "(Lq10/i;Lkotlin/jvm/functions/Function1;Lnp2/e;Landroidx/compose/runtime/a;I)V", "heading", "b0", "(Ljava/lang/String;Lnp2/e;Landroidx/compose/runtime/a;I)V", "Lmp2/e;", "validationCallback", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp2.a0 */
/* loaded from: classes2.dex */
public final class C41469a0 {

    /* compiled from: BasicTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kp2.a0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSBasicTravelerSelectorFragment f164836d;

        /* renamed from: e */
        public final /* synthetic */ C55839e f164837e;

        /* renamed from: f */
        public final /* synthetic */ boolean f164838f;

        /* renamed from: g */
        public final /* synthetic */ boolean f164839g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC73805a, Unit> f164840h;

        /* renamed from: i */
        public final /* synthetic */ Function1<EGDSBasicTravelerSelectorFragment, Unit> f164841i;

        /* renamed from: j */
        public final /* synthetic */ boolean f164842j;

        /* renamed from: k */
        public final /* synthetic */ boolean f164843k;

        /* renamed from: l */
        public final /* synthetic */ C8145a f164844l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f164845m;

        /* renamed from: n */
        public final /* synthetic */ Function1<EGDSBasicTravelerSelectorFragment, Unit> f164846n;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C55839e c55839e, boolean z14, boolean z15, Function1<? super InterfaceC73805a, Unit> function1, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function12, boolean z16, boolean z17, C8145a c8145a, Function0<Unit> function0, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function13) {
            this.f164836d = eGDSBasicTravelerSelectorFragment;
            this.f164837e = c55839e;
            this.f164838f = z14;
            this.f164839g = z15;
            this.f164840h = function1;
            this.f164841i = function12;
            this.f164842j = z16;
            this.f164843k = z17;
            this.f164844l = c8145a;
            this.f164845m = function0;
            this.f164846n = function13;
        }

        /* renamed from: i */
        public static final Unit m130774i(Function1 function1, boolean z14, boolean z15, C8145a c8145a, Function0 function0, EGDSBasicTravelerSelectorFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            if (z14 && z15) {
                c8145a.m33440f();
            } else {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m130775k(Function1 function1, boolean z14, boolean z15, C8145a c8145a, Function0 function0, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
            function1.invoke(eGDSBasicTravelerSelectorFragment);
            if (z14 && z15) {
                c8145a.m33440f();
            } else {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m130776h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-267295364, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.BasicTravelerSelector.<anonymous> (BasicTravelerSelector.kt:113)");
            }
            EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment = this.f164836d;
            C55839e c55839e = this.f164837e;
            boolean z14 = this.f164838f;
            boolean z15 = this.f164839g;
            Function1<InterfaceC73805a, Unit> function1 = this.f164840h;
            interfaceC3048a.mo12271u(-1067626111);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f164841i) | interfaceC3048a.mo12274v(this.f164842j) | interfaceC3048a.mo12274v(this.f164843k) | interfaceC3048a.mo12268t(this.f164844l) | interfaceC3048a.mo12268t(this.f164845m);
            final Function1<EGDSBasicTravelerSelectorFragment, Unit> function12 = this.f164841i;
            final boolean z16 = this.f164842j;
            final boolean z17 = this.f164843k;
            final C8145a c8145a = this.f164844l;
            final Function0<Unit> function0 = this.f164845m;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function13 = new Function1() { // from class: kp2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41469a0.a.m130774i(function12, z16, z17, c8145a, function0, (EGDSBasicTravelerSelectorFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(function13);
                objMo12199O = function13;
            }
            Function1 function14 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1067617566);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f164846n) | interfaceC3048a.mo12274v(this.f164842j) | interfaceC3048a.mo12274v(this.f164843k) | interfaceC3048a.mo12268t(this.f164844l) | interfaceC3048a.mo12268t(this.f164845m);
            final Function1<EGDSBasicTravelerSelectorFragment, Unit> function15 = this.f164846n;
            final boolean z18 = this.f164842j;
            final boolean z19 = this.f164843k;
            final C8145a c8145a2 = this.f164844l;
            final Function0<Unit> function02 = this.f164845m;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function16 = new Function1() { // from class: kp2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41469a0.a.m130775k(function15, z18, z19, c8145a2, function02, (EGDSBasicTravelerSelectorFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(function16);
                objMo12199O2 = function16;
            }
            interfaceC3048a.mo12262r();
            C41469a0.m130736V(eGDSBasicTravelerSelectorFragment, c55839e, z14, z15, function1, function14, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130776h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BasicTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kp2.a0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f164847d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f164847d = function2;
        }

        /* renamed from: a */
        public final void m130777a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-926733262, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.BasicTravelerSelector.<anonymous> (BasicTravelerSelector.kt:137)");
            }
            this.f164847d.invoke(interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m130777a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BasicTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.BasicTravelerSelectorKt$PopulateErrorSummaryForBasicTravelerSelector$1$1", m123675f = "BasicTravelerSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kp2.a0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164848d;

        /* renamed from: e */
        public final /* synthetic */ C55839e f164849e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3127m f164850f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f164851g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C55839e c55839e, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f164849e = c55839e;
            this.f164850f = interfaceC3127m;
            this.f164851g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f164849e, this.f164850f, this.f164851g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f164848d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f164849e.m174172D3()) {
                InterfaceC3127m.m13023e(this.f164850f, false, 1, null);
                this.f164851g.m13095g();
                this.f164849e.m174179T3();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m130715A(C55839e c55839e, boolean z14, EGDSTravelerStepInputFragment adults) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        c55839e.m174182a4(adults, z14);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m130716B(C55839e c55839e, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c55839e.m174186h4(it);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m130717C(C55839e c55839e, boolean z14, boolean z15, Function1 function1, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130769x(c55839e, z14, z15, function1, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m130718D(@org.jetbrains.annotations.NotNull final q10.EGDSBasicTravelerSelectorFragment r34, ro2.C65767a r35, kotlin.jvm.functions.Function1<? super kotlin.InterfaceC73805a, kotlin.Unit> r36, boolean r37, boolean r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r40, kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp2.C41469a0.m130718D(q10.i, ro2.a, kotlin.jvm.functions.Function1, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m130719E(InterfaceC73805a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m130720F(C8145a c8145a, C55839e c55839e, Function1 function1, Function0 function0) {
        if (!c8145a.m33438d()) {
            c55839e.m174187r3();
            if (c55839e.m174189t3()) {
                function1.invoke(c55839e.m174191v3());
            }
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m130721G(C55839e c55839e, Function1 function1) {
        m130750e0(c55839e, function1);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m130722H(C55839e c55839e, Function1 function1) {
        m130750e0(c55839e, function1);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m130723I(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C65767a c65767a, Function1 function1, boolean z14, boolean z15, Function0 function0, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130718D(eGDSBasicTravelerSelectorFragment, c65767a, function1, z14, z15, function0, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m130724J() {
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m130725K(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final C55839e m130726L(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, InterfaceC74590v interfaceC74590v, boolean z14, C65767a c65767a) {
        return new C55839e(eGDSBasicTravelerSelectorFragment, interfaceC74590v, false, z14, c65767a, 4, null);
    }

    /* renamed from: M */
    public static final Unit m130727M(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m130728N(BasicSelectionCallback basicSelectionCallback, final C55839e c55839e, final boolean z14, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        final BasicSelectionCallback basicSelectionCallback2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-482716998);
        if ((i14 & 6) == 0) {
            basicSelectionCallback2 = basicSelectionCallback;
            i15 = (interfaceC3048aMo12172C.mo12203Q(basicSelectionCallback2) ? 4 : 2) | i14;
        } else {
            basicSelectionCallback2 = basicSelectionCallback;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55839e) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-482716998, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.BasicTravelerSelectorChildrenSection (BasicTravelerSelector.kt:362)");
            }
            EGDSTravelerChildrenFragment children = basicSelectionCallback2.getChildren();
            interfaceC3048aMo12172C.mo12271u(779165928);
            if (children == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
                interfaceC3048aMo12172C.mo12271u(-1212619939);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(c55839e);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: kp2.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41469a0.m130729O(c55839e, z14, (EGDSTravelerChildrenFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C41508n0.m130816h(children, null, zBooleanValue, (Function1) objMo12199O, interfaceC3048a2, 0, 2);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a2, i17)), interfaceC3048a2, 0);
            EGDSTravelerInfantFragment infantsInSeat = basicSelectionCallback2.getInfantsInSeat();
            interfaceC3048a2.mo12271u(779180671);
            if (infantsInSeat == null) {
                i16 = i17;
            } else {
                interfaceC3048a2.mo12271u(-1212605077);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(c55839e);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: kp2.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41469a0.m130730P(c55839e, (EGDSTravelerInfantFragment) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                i16 = i17;
                C41523s0.m130831h(infantsInSeat, null, 0, 0, (Function1) objMo12199O2, interfaceC3048a3, 0, 14);
                interfaceC3048a2 = interfaceC3048a3;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            EGDSTravelerInfantFragment infantsOnLap = basicSelectionCallback2.getInfantsOnLap();
            if (infantsOnLap != null) {
                interfaceC3048a2.mo12271u(-1212594616);
                boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c55839e);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: kp2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41469a0.m130731Q(c55839e, (EGDSTravelerInfantFragment) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                C41523s0.m130831h(infantsOnLap, null, 0, 0, (Function1) objMo12199O3, interfaceC3048a4, 0, 14);
                interfaceC3048a2 = interfaceC3048a4;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41469a0.m130732R(basicSelectionCallback2, c55839e, z14, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m130729O(C55839e c55839e, boolean z14, EGDSTravelerChildrenFragment children) {
        Intrinsics.checkNotNullParameter(children, "children");
        c55839e.m174183b4(children, z14);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m130730P(C55839e c55839e, EGDSTravelerInfantFragment infantsInSeat) {
        Intrinsics.checkNotNullParameter(infantsInSeat, "infantsInSeat");
        c55839e.m174184f4(infantsInSeat);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m130731Q(C55839e c55839e, EGDSTravelerInfantFragment infantsOnLap) {
        Intrinsics.checkNotNullParameter(infantsOnLap, "infantsOnLap");
        c55839e.m174185g4(infantsOnLap);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m130732R(BasicSelectionCallback basicSelectionCallback, C55839e c55839e, boolean z14, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130728N(basicSelectionCallback, c55839e, z14, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m130733S(final EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, final Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, final C55839e c55839e, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1346769879);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSBasicTravelerSelectorFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55839e) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1346769879, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.BasicTravelerSelectorToolBar (BasicTravelerSelector.kt:400)");
            }
            interfaceC3048aMo12172C.mo12271u(-661099889);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c55839e) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41469a0.m130734T(c55839e, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String accessibility = eGDSBasicTravelerSelectorFragment.getCloseButton().getEgdsButton().getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            String str = accessibility;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            if (C76118a.m238294g(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(981176868);
                C29279h.m87161b(new AbstractC54976y.a(C76118a.m238292e(interfaceC3048aMo12172C, 0)), enumC54971t, function0, C3519q2.m15206a(Modifier.INSTANCE, "BasicTravelerSelectorEGDSTeamToolbar"), eGDSBasicTravelerSelectorFragment.getTitle(), null, null, true, str, null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 12586032, 0, 7776);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(981653276);
                C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, new EGDSToolBarNavigationItem(enumC54971t, null, false, str, function0, 6, null), new EGDSToolBarTitleItem(eGDSBasicTravelerSelectorFragment.getTitle(), null, null, 6, null), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "BasicTravelerSelectorToolBar"), null, interfaceC3048aMo12172C, 48, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41469a0.m130735U(eGDSBasicTravelerSelectorFragment, function1, c55839e, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m130734T(C55839e c55839e, Function1 function1) {
        c55839e.m174187r3();
        if (c55839e.m174189t3()) {
            function1.invoke(c55839e.m174191v3());
        } else {
            c55839e.m174181Z3();
        }
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m130735U(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, Function1 function1, C55839e c55839e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130733S(eGDSBasicTravelerSelectorFragment, function1, c55839e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015d  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m130736V(final q10.EGDSBasicTravelerSelectorFragment r31, final np2.C55839e r32, final boolean r33, final boolean r34, kotlin.jvm.functions.Function1<? super kotlin.InterfaceC73805a, kotlin.Unit> r35, final kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r36, final kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp2.C41469a0.m130736V(q10.i, np2.e, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W */
    public static final Unit m130737W(InterfaceC73805a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m130738X(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C55839e c55839e, boolean z14, boolean z15, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130736V(eGDSBasicTravelerSelectorFragment, c55839e, z14, z15, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m130739Y(final C55839e c55839e, final Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48112A5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2094767271);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c55839e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2094767271, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.PopulateDoneButton (BasicTravelerSelector.kt:235)");
            }
            if (C76118a.m238294g(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1868430677);
                fM48112A5 = C76118a.m238288a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1868432199);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i16 = i15;
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            String strM174171B3 = c55839e.m174171B3();
            Modifier modifierM15206a = C3519q2.m15206a(C76120c.m238302c(C2043r1.m7573h(c2024l.mo7508d(C1998d1.m7349l(companion, fM48112A5, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), companion2.m12799b()), 0.0f, 1, null)), "BasicTravelerSelectorDoneButton");
            interfaceC3048aMo12172C.mo12271u(1160575440);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c55839e) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41469a0.m130740Z(c55839e, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM15206a, null, strM174171B3, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41469a0.m130742a0(c55839e, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m130740Z(C55839e c55839e, Function1 function1) {
        c55839e.m174188s3();
        if (c55839e.m174189t3()) {
            function1.invoke(c55839e.m174191v3());
        } else {
            c55839e.m174181Z3();
        }
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m130742a0(C55839e c55839e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130739Y(c55839e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m130744b0(final String str, final C55839e c55839e, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1132904642);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c55839e) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1132904642, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.PopulateErrorSummaryForBasicTravelerSelector (BasicTravelerSelector.kt:445)");
            }
            interfaceC3048aMo12172C.mo12271u(1877382608);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            Boolean boolValueOf = Boolean.valueOf(c55839e.m174172D3());
            interfaceC3048aMo12172C.mo12271u(1877386839);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c55839e) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new c(c55839e, interfaceC3127m, c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            C18424f.m45871b(new EGDSErrorSummaryAttributes(str, null, 2, null), FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41469a0.m130746c0(str, c55839e, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m130746c0(String str, C55839e c55839e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m130744b0(str, c55839e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m130750e0(C55839e c55839e, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1) {
        c55839e.m174187r3();
        if (c55839e.m174189t3()) {
            function1.invoke(c55839e.m174191v3());
        } else {
            c55839e.m174181Z3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0173  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m130769x(final np2.C55839e r30, boolean r31, boolean r32, final kotlin.jvm.functions.Function1<? super kotlin.InterfaceC73805a, kotlin.Unit> r33, java.util.List<java.lang.String> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kp2.C41469a0.m130769x(np2.e, boolean, boolean, kotlin.jvm.functions.Function1, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final BasicSelectionCallback m130770y(InterfaceC53426d3<BasicSelectionCallback> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: z */
    public static final ValidationCallback m130771z(InterfaceC53426d3<ValidationCallback> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}

package td3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3089q;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3653b0;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.InterfaceC3669j0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import wd3.CheckboxCustomAttributes;
import wd3.EnumC79334c;
import zd3.C87139a;

/* compiled from: EGDSTeamCheckboxCustom.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001ao\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\b\b\u0002\u0010\u0014\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aj\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a4\u0010!\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\fH\u0003ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010'\u001a\u00020&2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, m122960d2 = {"Lwd3/a;", C20314k.a.f69536h, "Lkotlin/Function0;", "", "content", "Lkotlin/Function1;", "Lw1/a;", "onCheckChanged", "d", "(Lwd3/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/n;", "defaultConstraintSet", "", "focusable", "Lwd3/c;", "checkboxCustomPosition", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "state", "isEnabled", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/constraintlayout/compose/n;ZLwd3/c;Landroidx/compose/ui/Modifier;Ln0/i1;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "constraintSet", "enabled", "Lkotlin/ParameterName;", "name", "checkBoxContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;Landroidx/constraintlayout/compose/n;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "checkboxSize", "focused", "b", "(FLw1/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "currentState", "i", "(Lw1/a;)Lw1/a;", "", "h", "(Lwd3/c;)Ljava/lang/String;", "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: td3.c */
/* loaded from: classes8.dex */
public final class C72196c {

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f289528d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f289529e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super EnumC78664a, Unit> function1, EnumC78664a enumC78664a) {
            super(0);
            this.f289528d = function1;
            this.f289529e = enumC78664a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f289528d.invoke(C72196c.m225368i(this.f289529e));
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: td3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f289530d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3676n f289531e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f289532f;

        /* renamed from: g */
        public final /* synthetic */ boolean f289533g;

        /* compiled from: EGDSTeamCheckboxCustom.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: td3.c$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f289534d;

            /* renamed from: e */
            public final /* synthetic */ boolean f289535e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14) {
                super(2);
                this.f289534d = function3;
                this.f289535e = z14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1227613117, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.CheckboxContainer.<anonymous>.<anonymous> (EGDSTeamCheckboxCustom.kt:150)");
                }
                this.f289534d.invoke(Boolean.valueOf(this.f289535e), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: td3.c$b$b, reason: collision with other inner class name */
        public static final class C90156b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f289536d;

            /* renamed from: e */
            public final /* synthetic */ C3673l0 f289537e;

            /* renamed from: f */
            public final /* synthetic */ Function2 f289538f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90156b(C3673l0 c3673l0, Function2 function2, int i14) {
                super(2);
                this.f289537e = c3673l0;
                this.f289538f = function2;
                this.f289536d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                } else {
                    this.f289537e.m15715g(interfaceC3048a, 8);
                    this.f289538f.invoke(interfaceC3048a, Integer.valueOf((this.f289536d >> 18) & 14));
                }
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: td3.c$b$c */
        public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f289539d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3673l0 c3673l0) {
                super(1);
                this.f289539d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f289539d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: td3.c$b$d */
        public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f289540d;

            /* renamed from: e */
            public final /* synthetic */ C3673l0 f289541e;

            /* renamed from: f */
            public final /* synthetic */ Function2 f289542f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C3673l0 c3673l0, Function2 function2, int i14) {
                super(2);
                this.f289541e = c3673l0;
                this.f289542f = function2;
                this.f289540d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                } else {
                    this.f289541e.m15715g(interfaceC3048a, 8);
                    this.f289542f.invoke(interfaceC3048a, Integer.valueOf((this.f289540d >> 18) & 14));
                }
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: td3.c$b$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f289543d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f289543d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f289543d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, InterfaceC3676n interfaceC3676n, Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14) {
            super(2);
            this.f289530d = modifier;
            this.f289531e = interfaceC3676n;
            this.f289532f = function3;
            this.f289533g = z14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-612274365, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.CheckboxContainer.<anonymous> (EGDSTeamCheckboxCustom.kt:144)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(this.f289530d, null, false, 3, null), 0.0f, 1, null);
            InterfaceC3676n interfaceC3676n = this.f289531e;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1227613117, true, new a(this.f289532f, this.f289533g), interfaceC3048a, 54);
            interfaceC3048a.mo12197N(-270262697);
            C76914j.m240974n(0, 0, null, 7, null);
            interfaceC3048a.mo12197N(-270260906);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0L, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            InterfaceC53449i1<Long> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            InterfaceC3321k0 interfaceC3321k0M15573i = ConstraintLayoutKt.m15573i(257, interfaceC53449i1, interfaceC3676n, c3673l0, interfaceC3048a, 4144);
            if (interfaceC3676n instanceof AbstractC3653b0) {
                ((AbstractC3653b0) interfaceC3676n).m15621j(interfaceC53449i1);
            }
            c3673l0.m15711c(interfaceC3676n instanceof InterfaceC3669j0 ? (InterfaceC3669j0) interfaceC3676n : null);
            float forcedScaleFactor = c3673l0.getForcedScaleFactor();
            if (Float.isNaN(forcedScaleFactor)) {
                interfaceC3048a.mo12197N(-270259702);
                C3297c0.m13978a(C77028m.m241498f(modifierM7573h, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819901122, true, new C90156b(c3673l0, interfaceC76973aM241308e, 1572864)), interfaceC3321k0M15573i, interfaceC3048a, 48, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-270260292);
                Modifier modifierM12869a = C3089q.m12869a(modifierM7573h, c3673l0.getForcedScaleFactor());
                interfaceC3048a.mo12197N(-1990474327);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048a, 0);
                interfaceC3048a.mo12197N(1376089335);
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(companion2);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                interfaceC3048a.mo12211U();
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion3.m14359c());
                C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion3.m14360d());
                interfaceC3048a.mo12280x();
                function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                interfaceC3048a.mo12197N(-1253629305);
                C2024l c2024l = C2024l.f10204a;
                C3297c0.m13978a(C77028m.m241498f(modifierM12869a, false, new c(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819900598, true, new d(c3673l0, interfaceC76973aM241308e, 1572864)), interfaceC3321k0M15573i, interfaceC3048a, 48, 0);
                c3673l0.m15716h(c2024l, forcedScaleFactor, interfaceC3048a, 518);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
            }
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC78664a f289544d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3676n f289545e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f289546f;

        /* renamed from: g */
        public final /* synthetic */ boolean f289547g;

        /* renamed from: h */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f289548h;

        /* renamed from: i */
        public final /* synthetic */ Function3<Boolean, InterfaceC3048a, Integer, Unit> f289549i;

        /* renamed from: j */
        public final /* synthetic */ int f289550j;

        /* renamed from: k */
        public final /* synthetic */ int f289551k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(EnumC78664a enumC78664a, InterfaceC3676n interfaceC3676n, Modifier modifier, boolean z14, Function1<? super EnumC78664a, Unit> function1, Function3<? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f289544d = enumC78664a;
            this.f289545e = interfaceC3676n;
            this.f289546f = modifier;
            this.f289547g = z14;
            this.f289548h = function1;
            this.f289549i = function3;
            this.f289550j = i14;
            this.f289551k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72196c.m225360a(this.f289544d, this.f289545e, this.f289546f, this.f289547g, this.f289548h, this.f289549i, interfaceC3048a, C53512x1.m167679a(this.f289550j | 1), this.f289551k);
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: td3.c$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f289552d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241446b());
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: td3.c$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC78664a f289553d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EnumC78664a enumC78664a) {
            super(2);
            this.f289553d = enumC78664a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423154418, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.CheckboxSelector.<anonymous> (EGDSTeamCheckboxCustom.kt:175)");
            }
            EnumC78664a enumC78664a = EnumC78664a.Off;
            EnumC78664a enumC78664a2 = this.f289553d;
            if (enumC78664a != enumC78664a2) {
                C2801r1.m11139a(C72195b.m225351b(enumC78664a2, interfaceC3048a, 0), null, null, C72194a.f289521a.m225349c(interfaceC3048a, 6), interfaceC3048a, 56, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f289554d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f289555e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f289556f;

        /* renamed from: g */
        public final /* synthetic */ boolean f289557g;

        /* renamed from: h */
        public final /* synthetic */ int f289558h;

        /* renamed from: i */
        public final /* synthetic */ int f289559i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f14, EnumC78664a enumC78664a, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f289554d = f14;
            this.f289555e = enumC78664a;
            this.f289556f = modifier;
            this.f289557g = z14;
            this.f289558h = i14;
            this.f289559i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72196c.m225361b(this.f289554d, this.f289555e, this.f289556f, this.f289557g, interfaceC3048a, C53512x1.m167679a(this.f289558h | 1), this.f289559i);
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$g */
    public static final class g extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public static final g f289560d = new g();

        public g() {
            super(1);
        }

        /* renamed from: a */
        public final void m225369a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m225369a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CheckboxCustomAttributes f289561d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f289562e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f289563f;

        /* renamed from: g */
        public final /* synthetic */ int f289564g;

        /* renamed from: h */
        public final /* synthetic */ int f289565h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(CheckboxCustomAttributes checkboxCustomAttributes, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function1<? super EnumC78664a, Unit> function1, int i14, int i15) {
            super(2);
            this.f289561d = checkboxCustomAttributes;
            this.f289562e = function2;
            this.f289563f = function1;
            this.f289564g = i14;
            this.f289565h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72196c.m225363d(this.f289561d, this.f289562e, this.f289563f, interfaceC3048a, C53512x1.m167679a(this.f289564g | 1), this.f289565h);
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$i */
    public static final class i extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public static final i f289566d = new i();

        public i() {
            super(1);
        }

        /* renamed from: a */
        public final void m225370a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m225370a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: td3.c$j */
    public static final class j extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f289567d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f289568e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super EnumC78664a, Unit> function1, InterfaceC53449i1<EnumC78664a> interfaceC53449i1) {
            super(1);
            this.f289567d = function1;
            this.f289568e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m225371a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f289567d.invoke(it);
            this.f289568e.setValue(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m225371a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: td3.c$k */
    public static final class k extends Lambda implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f289569d;

        /* renamed from: e */
        public final /* synthetic */ EnumC79334c f289570e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f289571f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f289572g;

        /* renamed from: h */
        public final /* synthetic */ boolean f289573h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Modifier modifier, EnumC79334c enumC79334c, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, boolean z14) {
            super(3);
            this.f289569d = modifier;
            this.f289570e = enumC79334c;
            this.f289571f = function2;
            this.f289572g = interfaceC53449i1;
            this.f289573h = z14;
        }

        /* renamed from: a */
        public final void m225372a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1321413997, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.EGDSTeamCheckboxCustom.<anonymous> (EGDSTeamCheckboxCustom.kt:88)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C3352y.m14165b(this.f289569d, "contentRow"), "contentView");
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f289571f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM15206a2 = C3519q2.m15206a(C3352y.m14165b(this.f289569d, "checkboxButtonRow"), C72196c.m225367h(this.f289570e));
            InterfaceC53449i1<EnumC78664a> interfaceC53449i1 = this.f289572g;
            Modifier modifier = this.f289569d;
            boolean z15 = this.f289573h;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C72196c.m225361b(C42759h.m134762p(C18518c.f60317a.m48298Y0(interfaceC3048a, C18518c.f60318b) * C87139a.m273454a(interfaceC3048a, 0)), interfaceC53449i1.getValue(), C3519q2.m15206a(modifier, "EGDSTeamCheckboxCustom"), z15, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m225372a(bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3676n f289574d;

        /* renamed from: e */
        public final /* synthetic */ boolean f289575e;

        /* renamed from: f */
        public final /* synthetic */ EnumC79334c f289576f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f289577g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f289578h;

        /* renamed from: i */
        public final /* synthetic */ boolean f289579i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f289580j;

        /* renamed from: k */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f289581k;

        /* renamed from: l */
        public final /* synthetic */ int f289582l;

        /* renamed from: m */
        public final /* synthetic */ int f289583m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(InterfaceC3676n interfaceC3676n, boolean z14, EnumC79334c enumC79334c, Modifier modifier, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, boolean z15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function1<? super EnumC78664a, Unit> function1, int i14, int i15) {
            super(2);
            this.f289574d = interfaceC3676n;
            this.f289575e = z14;
            this.f289576f = enumC79334c;
            this.f289577g = modifier;
            this.f289578h = interfaceC53449i1;
            this.f289579i = z15;
            this.f289580j = function2;
            this.f289581k = function1;
            this.f289582l = i14;
            this.f289583m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C72196c.m225362c(this.f289574d, this.f289575e, this.f289576f, this.f289577g, this.f289578h, this.f289579i, this.f289580j, this.f289581k, interfaceC3048a, C53512x1.m167679a(this.f289582l | 1), this.f289583m);
        }
    }

    /* compiled from: EGDSTeamCheckboxCustom.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: td3.c$m */
    public /* synthetic */ class m {

        /* renamed from: a */
        public static final /* synthetic */ int[] f289584a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f289585b;

        static {
            int[] iArr = new int[EnumC79334c.values().length];
            try {
                iArr[EnumC79334c.f327088d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC79334c.f327089e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f289584a = iArr;
            int[] iArr2 = new int[EnumC78664a.values().length];
            try {
                iArr2[EnumC78664a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC78664a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC78664a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f289585b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0175  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m225360a(p689w1.EnumC78664a r25, androidx.constraintlayout.compose.InterfaceC3676n r26, androidx.compose.p019ui.Modifier r27, boolean r28, kotlin.jvm.functions.Function1<? super p689w1.EnumC78664a, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: td3.C72196c.m225360a(w1.a, androidx.constraintlayout.compose.n, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m225361b(float r19, p689w1.EnumC78664a r20, androidx.compose.p019ui.Modifier r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: td3.C72196c.m225361b(float, w1.a, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m225362c(androidx.constraintlayout.compose.InterfaceC3676n r22, boolean r23, wd3.EnumC79334c r24, androidx.compose.p019ui.Modifier r25, kotlin.InterfaceC53449i1<p689w1.EnumC78664a> r26, boolean r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super p689w1.EnumC78664a, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: td3.C72196c.m225362c(androidx.constraintlayout.compose.n, boolean, wd3.c, androidx.compose.ui.Modifier, n0.i1, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m225363d(@org.jetbrains.annotations.NotNull wd3.CheckboxCustomAttributes r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r14, kotlin.jvm.functions.Function1<? super p689w1.EnumC78664a, kotlin.Unit> r15, androidx.compose.runtime.InterfaceC3048a r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: td3.C72196c.m225363d(wd3.a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: h */
    public static final String m225367h(@NotNull EnumC79334c checkboxCustomPosition) {
        Intrinsics.checkNotNullParameter(checkboxCustomPosition, "checkboxCustomPosition");
        return checkboxCustomPosition == EnumC79334c.f327089e ? "trailingCheckbox" : "leadingCheckbox";
    }

    @NotNull
    /* renamed from: i */
    public static final EnumC78664a m225368i(@NotNull EnumC78664a currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        int i14 = m.f289585b[currentState.ordinal()];
        if (i14 == 1) {
            return EnumC78664a.Off;
        }
        if (i14 == 2) {
            return EnumC78664a.On;
        }
        if (i14 == 3) {
            return EnumC78664a.Off;
        }
        throw new NoWhenBranchMatchedException();
    }
}

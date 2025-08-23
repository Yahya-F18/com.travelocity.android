package androidx.compose.foundation.selection;

import androidx.compose.foundation.C2259n0;
import androidx.compose.foundation.InterfaceC1966l0;
import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p659v1.C77024i;
import p689w1.EnumC78664a;

/* compiled from: Toggleable.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aZ\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aT\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "value", "enabled", "Lv1/i;", "role", "Lkotlin/Function1;", "", "onValueChange", "b", "(Landroidx/compose/ui/Modifier;ZZLv1/i;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "La0/l;", "interactionSource", "Landroidx/compose/foundation/l0;", "indication", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;ZLa0/l;Landroidx/compose/foundation/l0;ZLv1/i;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Lw1/a;", "state", "Lkotlin/Function0;", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lw1/a;La0/l;Landroidx/compose/foundation/l0;ZLv1/i;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.selection.d */
/* loaded from: classes.dex */
public final class C2322d {

    /* compiled from: Toggleable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.d$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11708d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11709e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11710f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f11711g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, boolean z15, C77024i c77024i, Function1<? super Boolean, Unit> function1) {
            super(3);
            this.f11708d = z14;
            this.f11709e = z15;
            this.f11710f = c77024i;
            this.f11711g = function1;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8696a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC0016l interfaceC0016l;
            interfaceC3048a.mo12271u(290332169);
            if (C3049b.m12463J()) {
                C3049b.m12472S(290332169, i14, -1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:74)");
            }
            InterfaceC1966l0 interfaceC1966l0 = (InterfaceC1966l0) interfaceC3048a.mo12231e(C2259n0.m8482a());
            if (interfaceC1966l0 instanceof InterfaceC2265p0) {
                interfaceC3048a.mo12271u(-2130154122);
                interfaceC3048a.mo12262r();
                interfaceC0016l = null;
            } else {
                interfaceC3048a.mo12271u(-2130046149);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM8692a = C2322d.m8692a(Modifier.INSTANCE, this.f11708d, interfaceC0016l, interfaceC1966l0, this.f11709e, this.f11710f, this.f11711g);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8692a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8696a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.d$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1966l0 f11712d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11713e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11714f;

        /* renamed from: g */
        public final /* synthetic */ C77024i f11715g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f11716h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1966l0 interfaceC1966l0, boolean z14, boolean z15, C77024i c77024i, Function1 function1) {
            super(3);
            this.f11712d = interfaceC1966l0;
            this.f11713e = z14;
            this.f11714f = z15;
            this.f11715g = c77024i;
            this.f11716h = function1;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8697a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1525724089);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1525724089, i14, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            Modifier modifierThen = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, this.f11712d).then(new ToggleableElement(this.f11713e, interfaceC0016l, null, this.f11714f, this.f11715g, this.f11716h, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8697a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.d$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11717d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11718e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11719f;

        /* renamed from: g */
        public final /* synthetic */ Function1 f11720g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, boolean z15, C77024i c77024i, Function1 function1) {
            super(1);
            this.f11717d = z14;
            this.f11718e = z15;
            this.f11719f = c77024i;
            this.f11720g = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("toggleable");
            c3523r1.getProperties().m15356c("value", Boolean.valueOf(this.f11717d));
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f11718e));
            c3523r1.getProperties().m15356c("role", this.f11719f);
            c3523r1.getProperties().m15356c("onValueChange", this.f11720g);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.d$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1966l0 f11721d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78664a f11722e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11723f;

        /* renamed from: g */
        public final /* synthetic */ C77024i f11724g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f11725h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC1966l0 interfaceC1966l0, EnumC78664a enumC78664a, boolean z14, C77024i c77024i, Function0 function0) {
            super(3);
            this.f11721d = interfaceC1966l0;
            this.f11722e = enumC78664a;
            this.f11723f = z14;
            this.f11724g = c77024i;
            this.f11725h = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8698a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1525724089);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1525724089, i14, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            Modifier modifierThen = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, this.f11721d).then(new TriStateToggleableElement(this.f11722e, interfaceC0016l, null, this.f11723f, this.f11724g, this.f11725h, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8698a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m8692a(@NotNull Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z15, C77024i c77024i, @NotNull Function1<? super Boolean, Unit> function1) {
        return modifier.then(interfaceC1966l0 instanceof InterfaceC2265p0 ? new ToggleableElement(z14, interfaceC0016l, (InterfaceC2265p0) interfaceC1966l0, z15, c77024i, function1, null) : interfaceC1966l0 == null ? new ToggleableElement(z14, interfaceC0016l, null, z15, c77024i, function1, null) : interfaceC0016l != null ? C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0).then(new ToggleableElement(z14, interfaceC0016l, null, z15, c77024i, function1, null)) : C3093f.m12880c(Modifier.INSTANCE, null, new b(interfaceC1966l0, z14, z15, c77024i, function1), 1, null));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m8693b(@NotNull Modifier modifier, boolean z14, boolean z15, C77024i c77024i, @NotNull Function1<? super Boolean, Unit> function1) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new c(z14, z15, c77024i, function1) : C3513p1.m15202a(), new a(z14, z15, c77024i, function1));
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m8694c(@NotNull Modifier modifier, @NotNull EnumC78664a enumC78664a, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z14, C77024i c77024i, @NotNull Function0<Unit> function0) {
        return modifier.then(interfaceC1966l0 instanceof InterfaceC2265p0 ? new TriStateToggleableElement(enumC78664a, interfaceC0016l, (InterfaceC2265p0) interfaceC1966l0, z14, c77024i, function0, null) : interfaceC1966l0 == null ? new TriStateToggleableElement(enumC78664a, interfaceC0016l, null, z14, c77024i, function0, null) : interfaceC0016l != null ? C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0).then(new TriStateToggleableElement(enumC78664a, interfaceC0016l, null, z14, c77024i, function0, null)) : C3093f.m12880c(Modifier.INSTANCE, null, new d(interfaceC1966l0, enumC78664a, z14, c77024i, function0), 1, null));
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m8695d(Modifier modifier, EnumC78664a enumC78664a, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z14, C77024i c77024i, Function0 function0, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        boolean z15 = z14;
        if ((i14 & 16) != 0) {
            c77024i = null;
        }
        return m8694c(modifier, enumC78664a, interfaceC0016l, interfaceC1966l0, z15, c77024i, function0);
    }
}

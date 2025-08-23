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

/* compiled from: Selectable.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aT\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "selected", "enabled", "Lv1/i;", "role", "Lkotlin/Function0;", "", "onClick", "b", "(Landroidx/compose/ui/Modifier;ZZLv1/i;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "La0/l;", "interactionSource", "Landroidx/compose/foundation/l0;", "indication", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;ZLa0/l;Landroidx/compose/foundation/l0;ZLv1/i;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.selection.b */
/* loaded from: classes.dex */
public final class C2320b {

    /* compiled from: Selectable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.b$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11694d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11695e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11696f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f11697g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, boolean z15, C77024i c77024i, Function0<Unit> function0) {
            super(3);
            this.f11694d = z14;
            this.f11695e = z15;
            this.f11696f = c77024i;
            this.f11697g = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8689a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC0016l interfaceC0016l;
            interfaceC3048a.mo12271u(-2124609672);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2124609672, i14, -1, "androidx.compose.foundation.selection.selectable.<anonymous> (Selectable.kt:76)");
            }
            InterfaceC1966l0 interfaceC1966l0 = (InterfaceC1966l0) interfaceC3048a.mo12231e(C2259n0.m8482a());
            if (interfaceC1966l0 instanceof InterfaceC2265p0) {
                interfaceC3048a.mo12271u(-1412264498);
                interfaceC3048a.mo12262r();
                interfaceC0016l = null;
            } else {
                interfaceC3048a.mo12271u(-1412156525);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM8686a = C2320b.m8686a(Modifier.INSTANCE, this.f11694d, interfaceC0016l, interfaceC1966l0, this.f11695e, this.f11696f, this.f11697g);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8686a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8689a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.b$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1966l0 f11698d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11699e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11700f;

        /* renamed from: g */
        public final /* synthetic */ C77024i f11701g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f11702h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1966l0 interfaceC1966l0, boolean z14, boolean z15, C77024i c77024i, Function0 function0) {
            super(3);
            this.f11698d = interfaceC1966l0;
            this.f11699e = z14;
            this.f11700f = z15;
            this.f11701g = c77024i;
            this.f11702h = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8690a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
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
            Modifier modifierThen = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, this.f11698d).then(new SelectableElement(this.f11699e, interfaceC0016l, null, this.f11700f, this.f11701g, this.f11702h, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8690a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.selection.b$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11703d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11704e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11705f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f11706g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, boolean z15, C77024i c77024i, Function0 function0) {
            super(1);
            this.f11703d = z14;
            this.f11704e = z15;
            this.f11705f = c77024i;
            this.f11706g = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("selectable");
            c3523r1.getProperties().m15356c("selected", Boolean.valueOf(this.f11703d));
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f11704e));
            c3523r1.getProperties().m15356c("role", this.f11705f);
            c3523r1.getProperties().m15356c("onClick", this.f11706g);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m8686a(@NotNull Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z15, C77024i c77024i, @NotNull Function0<Unit> function0) {
        return modifier.then(interfaceC1966l0 instanceof InterfaceC2265p0 ? new SelectableElement(z14, interfaceC0016l, (InterfaceC2265p0) interfaceC1966l0, z15, c77024i, function0, null) : interfaceC1966l0 == null ? new SelectableElement(z14, interfaceC0016l, null, z15, c77024i, function0, null) : interfaceC0016l != null ? C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0).then(new SelectableElement(z14, interfaceC0016l, null, z15, c77024i, function0, null)) : C3093f.m12880c(Modifier.INSTANCE, null, new b(interfaceC1966l0, z14, z15, c77024i, function0), 1, null));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m8687b(@NotNull Modifier modifier, boolean z14, boolean z15, C77024i c77024i, @NotNull Function0<Unit> function0) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new c(z14, z15, c77024i, function0) : C3513p1.m15202a(), new a(z14, z15, c77024i, function0));
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m8688c(Modifier modifier, boolean z14, boolean z15, C77024i c77024i, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            c77024i = null;
        }
        return m8687b(modifier, z14, z15, c77024i, function0);
    }
}

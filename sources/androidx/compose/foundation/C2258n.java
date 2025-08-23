package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C1918i0;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p501p1.C59286m1;
import p501p1.InterfaceC59283l1;
import p659v1.C77024i;

/* compiled from: Clickable.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aX\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001av\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u008a\u0001\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0001*\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "", "onClickLabel", "Lv1/i;", "role", "Lkotlin/Function0;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "La0/l;", "interactionSource", "Landroidx/compose/foundation/l0;", "indication", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;La0/l;Landroidx/compose/foundation/l0;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "onLongClickLabel", "onLongClick", "onDoubleClick", "g", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lv1/i;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "e", "(Landroidx/compose/ui/Modifier;La0/l;Landroidx/compose/foundation/l0;ZLjava/lang/String;Lv1/i;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Lp1/l1;", "i", "(Lp1/l1;)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.n */
/* loaded from: classes.dex */
public final class C2258n {

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11303d;

        /* renamed from: e */
        public final /* synthetic */ String f11304e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11305f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f11306g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, String str, C77024i c77024i, Function0<Unit> function0) {
            super(3);
            this.f11303d = z14;
            this.f11304e = str;
            this.f11305f = c77024i;
            this.f11306g = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8477a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC0016l interfaceC0016l;
            interfaceC3048a.mo12271u(-756081143);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-756081143, i14, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:112)");
            }
            InterfaceC1966l0 interfaceC1966l0 = (InterfaceC1966l0) interfaceC3048a.mo12231e(C2259n0.m8482a());
            if (interfaceC1966l0 instanceof InterfaceC2265p0) {
                interfaceC3048a.mo12271u(617140216);
                interfaceC3048a.mo12262r();
                interfaceC0016l = null;
            } else {
                interfaceC3048a.mo12271u(617248189);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM8468a = C2258n.m8468a(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0, this.f11303d, this.f11304e, this.f11305f, this.f11306g);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8468a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8477a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1966l0 f11307d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11308e;

        /* renamed from: f */
        public final /* synthetic */ String f11309f;

        /* renamed from: g */
        public final /* synthetic */ C77024i f11310g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f11311h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1966l0 interfaceC1966l0, boolean z14, String str, C77024i c77024i, Function0 function0) {
            super(3);
            this.f11307d = interfaceC1966l0;
            this.f11308e = z14;
            this.f11309f = str;
            this.f11310g = c77024i;
            this.f11311h = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8478a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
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
            Modifier modifierThen = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, this.f11307d).then(new ClickableElement(interfaceC0016l, null, this.f11308e, this.f11309f, this.f11310g, this.f11311h, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8478a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11312d;

        /* renamed from: e */
        public final /* synthetic */ String f11313e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11314f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f11315g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, String str, C77024i c77024i, Function0 function0) {
            super(1);
            this.f11312d = z14;
            this.f11313e = str;
            this.f11314f = c77024i;
            this.f11315g = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("clickable");
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f11312d));
            c3523r1.getProperties().m15356c("onClickLabel", this.f11313e);
            c3523r1.getProperties().m15356c("role", this.f11314f);
            c3523r1.getProperties().m15356c("onClick", this.f11315g);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11316d;

        /* renamed from: e */
        public final /* synthetic */ String f11317e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11318f;

        /* renamed from: g */
        public final /* synthetic */ String f11319g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f11320h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f11321i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f11322j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, String str, C77024i c77024i, String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
            super(3);
            this.f11316d = z14;
            this.f11317e = str;
            this.f11318f = c77024i;
            this.f11319g = str2;
            this.f11320h = function0;
            this.f11321i = function02;
            this.f11322j = function03;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8479a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC0016l interfaceC0016l;
            interfaceC3048a.mo12271u(1969174843);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1969174843, i14, -1, "androidx.compose.foundation.combinedClickable.<anonymous> (Clickable.kt:252)");
            }
            InterfaceC1966l0 interfaceC1966l0 = (InterfaceC1966l0) interfaceC3048a.mo12231e(C2259n0.m8482a());
            if (interfaceC1966l0 instanceof InterfaceC2265p0) {
                interfaceC3048a.mo12271u(-1726989699);
                interfaceC3048a.mo12262r();
                interfaceC0016l = null;
            } else {
                interfaceC3048a.mo12271u(-1726881726);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM8472e = C2258n.m8472e(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0, this.f11316d, this.f11317e, this.f11318f, this.f11319g, this.f11320h, this.f11321i, this.f11322j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM8472e;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8479a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n$e */
    public static final class e extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1966l0 f11323d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11324e;

        /* renamed from: f */
        public final /* synthetic */ String f11325f;

        /* renamed from: g */
        public final /* synthetic */ C77024i f11326g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f11327h;

        /* renamed from: i */
        public final /* synthetic */ String f11328i;

        /* renamed from: j */
        public final /* synthetic */ Function0 f11329j;

        /* renamed from: k */
        public final /* synthetic */ Function0 f11330k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC1966l0 interfaceC1966l0, boolean z14, String str, C77024i c77024i, Function0 function0, String str2, Function0 function02, Function0 function03) {
            super(3);
            this.f11323d = interfaceC1966l0;
            this.f11324e = z14;
            this.f11325f = str;
            this.f11326g = c77024i;
            this.f11327h = function0;
            this.f11328i = str2;
            this.f11329j = function02;
            this.f11330k = function03;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8480a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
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
            Modifier modifierThen = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, this.f11323d).then(new CombinedClickableElement(interfaceC0016l, null, this.f11324e, this.f11325f, this.f11326g, this.f11327h, this.f11328i, this.f11329j, this.f11330k, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8480a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n$f */
    public static final class f extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f11331d;

        /* renamed from: e */
        public final /* synthetic */ String f11332e;

        /* renamed from: f */
        public final /* synthetic */ C77024i f11333f;

        /* renamed from: g */
        public final /* synthetic */ Function0 f11334g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f11335h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f11336i;

        /* renamed from: j */
        public final /* synthetic */ String f11337j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, String str, C77024i c77024i, Function0 function0, Function0 function02, Function0 function03, String str2) {
            super(1);
            this.f11331d = z14;
            this.f11332e = str;
            this.f11333f = c77024i;
            this.f11334g = function0;
            this.f11335h = function02;
            this.f11336i = function03;
            this.f11337j = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("combinedClickable");
            c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.f11331d));
            c3523r1.getProperties().m15356c("onClickLabel", this.f11332e);
            c3523r1.getProperties().m15356c("role", this.f11333f);
            c3523r1.getProperties().m15356c("onClick", this.f11334g);
            c3523r1.getProperties().m15356c("onDoubleClick", this.f11335h);
            c3523r1.getProperties().m15356c("onLongClick", this.f11336i);
            c3523r1.getProperties().m15356c("onLongClickLabel", this.f11337j);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/l1;", "node", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/l1;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.n$g */
    public static final class g extends Lambda implements Function1<InterfaceC59283l1, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f11338d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.BooleanRef booleanRef) {
            super(1);
            this.f11338d = booleanRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
        @Override // kotlin.jvm.functions.Function1
        @org.jetbrains.annotations.NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull p501p1.InterfaceC59283l1 r4) {
            /*
                r3 = this;
                kotlin.jvm.internal.Ref$BooleanRef r0 = r3.f11338d
                boolean r1 = r0.f160321d
                r2 = 1
                if (r1 != 0) goto L17
                java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode"
                kotlin.jvm.internal.Intrinsics.m123813h(r4, r1)
                androidx.compose.foundation.gestures.i0 r4 = (androidx.compose.foundation.gestures.C1918i0) r4
                boolean r4 = r4.getEnabled()
                if (r4 == 0) goto L15
                goto L17
            L15:
                r4 = 0
                goto L18
            L17:
                r4 = r2
            L18:
                r0.f160321d = r4
                kotlin.jvm.internal.Ref$BooleanRef r3 = r3.f11338d
                boolean r3 = r3.f160321d
                r3 = r3 ^ r2
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C2258n.g.invoke(p1.l1):java.lang.Boolean");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m8468a(@NotNull Modifier modifier, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z14, String str, C77024i c77024i, @NotNull Function0<Unit> function0) {
        Modifier modifierM12880c;
        if (interfaceC1966l0 instanceof InterfaceC2265p0) {
            modifierM12880c = new ClickableElement(interfaceC0016l, (InterfaceC2265p0) interfaceC1966l0, z14, str, c77024i, function0, null);
        } else if (interfaceC1966l0 == null) {
            modifierM12880c = new ClickableElement(interfaceC0016l, null, z14, str, c77024i, function0, null);
        } else if (interfaceC0016l != null) {
            modifierM12880c = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0).then(new ClickableElement(interfaceC0016l, null, z14, str, c77024i, function0, null));
        } else {
            modifierM12880c = C3093f.m12880c(Modifier.INSTANCE, null, new b(interfaceC1966l0, z14, str, c77024i, function0), 1, null);
        }
        return modifier.then(modifierM12880c);
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m8469b(Modifier modifier, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z14, String str, C77024i c77024i, Function0 function0, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        return m8468a(modifier, interfaceC0016l, interfaceC1966l0, z14, (i14 & 8) != 0 ? null : str, (i14 & 16) != 0 ? null : c77024i, function0);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m8470c(@NotNull Modifier modifier, boolean z14, String str, C77024i c77024i, @NotNull Function0<Unit> function0) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new c(z14, str, c77024i, function0) : C3513p1.m15202a(), new a(z14, str, c77024i, function0));
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m8471d(Modifier modifier, boolean z14, String str, C77024i c77024i, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            c77024i = null;
        }
        return m8470c(modifier, z14, str, c77024i, function0);
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m8472e(@NotNull Modifier modifier, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z14, String str, C77024i c77024i, String str2, Function0<Unit> function0, Function0<Unit> function02, @NotNull Function0<Unit> function03) {
        Modifier modifierM12880c;
        if (interfaceC1966l0 instanceof InterfaceC2265p0) {
            modifierM12880c = new CombinedClickableElement(interfaceC0016l, (InterfaceC2265p0) interfaceC1966l0, z14, str, c77024i, function03, str2, function0, function02, null);
        } else if (interfaceC1966l0 == null) {
            modifierM12880c = new CombinedClickableElement(interfaceC0016l, null, z14, str, c77024i, function03, str2, function0, function02, null);
        } else if (interfaceC0016l != null) {
            modifierM12880c = C2259n0.m8483b(Modifier.INSTANCE, interfaceC0016l, interfaceC1966l0).then(new CombinedClickableElement(interfaceC0016l, null, z14, str, c77024i, function03, str2, function0, function02, null));
        } else {
            modifierM12880c = C3093f.m12880c(Modifier.INSTANCE, null, new e(interfaceC1966l0, z14, str, c77024i, function03, str2, function0, function02), 1, null);
        }
        return modifier.then(modifierM12880c);
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m8473f(Modifier modifier, InterfaceC0016l interfaceC0016l, InterfaceC1966l0 interfaceC1966l0, boolean z14, String str, C77024i c77024i, String str2, Function0 function0, Function0 function02, Function0 function03, int i14, Object obj) {
        Function0 function04;
        Modifier modifier2;
        InterfaceC0016l interfaceC0016l2;
        InterfaceC1966l0 interfaceC1966l02;
        Function0 function05;
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        boolean z15 = z14;
        String str3 = (i14 & 8) != 0 ? null : str;
        C77024i c77024i2 = (i14 & 16) != 0 ? null : c77024i;
        String str4 = (i14 & 32) != 0 ? null : str2;
        Function0 function06 = (i14 & 64) != 0 ? null : function0;
        if ((i14 & 128) != 0) {
            function04 = null;
            modifier2 = modifier;
            interfaceC1966l02 = interfaceC1966l0;
            function05 = function03;
            interfaceC0016l2 = interfaceC0016l;
        } else {
            function04 = function02;
            modifier2 = modifier;
            interfaceC0016l2 = interfaceC0016l;
            interfaceC1966l02 = interfaceC1966l0;
            function05 = function03;
        }
        return m8472e(modifier2, interfaceC0016l2, interfaceC1966l02, z15, str3, c77024i2, str4, function06, function04, function05);
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m8474g(@NotNull Modifier modifier, boolean z14, String str, C77024i c77024i, String str2, Function0<Unit> function0, Function0<Unit> function02, @NotNull Function0<Unit> function03) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new f(z14, str, c77024i, function03, function02, function0, str2) : C3513p1.m15202a(), new d(z14, str, c77024i, str2, function0, function02, function03));
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m8475h(Modifier modifier, boolean z14, String str, C77024i c77024i, String str2, Function0 function0, Function0 function02, Function0 function03, int i14, Object obj) {
        Function0 function04;
        Function0 function05;
        String str3;
        Function0 function06;
        String str4;
        C77024i c77024i2;
        Modifier modifier2;
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            c77024i = null;
        }
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        if ((i14 & 16) != 0) {
            function0 = null;
        }
        if ((i14 & 32) != 0) {
            function04 = null;
            str3 = str2;
            function05 = function03;
            str4 = str;
            function06 = function0;
            modifier2 = modifier;
            c77024i2 = c77024i;
        } else {
            function04 = function02;
            function05 = function03;
            str3 = str2;
            function06 = function0;
            str4 = str;
            c77024i2 = c77024i;
            modifier2 = modifier;
        }
        return m8474g(modifier2, z14, str4, c77024i2, str3, function06, function04, function05);
    }

    /* renamed from: i */
    public static final boolean m8476i(@NotNull InterfaceC59283l1 interfaceC59283l1) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C59286m1.m185368c(interfaceC59283l1, C1918i0.INSTANCE, new g(booleanRef));
        return booleanRef.f160321d;
    }
}

package androidx.compose.foundation.layout;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowInsetsPadding.android.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0002\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0002¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.c2 */
/* loaded from: classes.dex */
public final class C1995c2 {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("imePadding");
        }
    }

    /* compiled from: WindowInsetsPadding.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m7309a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(359872873);
            if (C3049b.m12463J()) {
                C3049b.m12472S(359872873, i14, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            C2067z1 c2067z1M7661c = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6);
            boolean zMo12268t = interfaceC3048a.mo12268t(c2067z1M7661c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InsetsPaddingModifier(c2067z1M7661c.getIme());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return insetsPaddingModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m7309a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("navigationBarsPadding");
        }
    }

    /* compiled from: WindowInsetsPadding.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        public d() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m7310a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(359872873);
            if (C3049b.m12463J()) {
                C3049b.m12472S(359872873, i14, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            C2067z1 c2067z1M7661c = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6);
            boolean zMo12268t = interfaceC3048a.mo12268t(c2067z1M7661c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InsetsPaddingModifier(c2067z1M7661c.getNavigationBars());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return insetsPaddingModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m7310a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$e */
    public static final class e extends Lambda implements Function1<C3523r1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("safeContentPadding");
        }
    }

    /* compiled from: WindowInsetsPadding.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$f */
    public static final class f extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        public f() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m7311a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(359872873);
            if (C3049b.m12463J()) {
                C3049b.m12472S(359872873, i14, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            C2067z1 c2067z1M7661c = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6);
            boolean zMo12268t = interfaceC3048a.mo12268t(c2067z1M7661c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InsetsPaddingModifier(c2067z1M7661c.getSafeContent());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return insetsPaddingModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m7311a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$g */
    public static final class g extends Lambda implements Function1<C3523r1, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("safeDrawingPadding");
        }
    }

    /* compiled from: WindowInsetsPadding.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$h */
    public static final class h extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        public h() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m7312a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(359872873);
            if (C3049b.m12463J()) {
                C3049b.m12472S(359872873, i14, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            C2067z1 c2067z1M7661c = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6);
            boolean zMo12268t = interfaceC3048a.mo12268t(c2067z1M7661c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InsetsPaddingModifier(c2067z1M7661c.getSafeDrawing());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return insetsPaddingModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m7312a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$i */
    public static final class i extends Lambda implements Function1<C3523r1, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("statusBarsPadding");
        }
    }

    /* compiled from: WindowInsetsPadding.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$j */
    public static final class j extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        public j() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m7313a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(359872873);
            if (C3049b.m12463J()) {
                C3049b.m12472S(359872873, i14, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            C2067z1 c2067z1M7661c = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6);
            boolean zMo12268t = interfaceC3048a.mo12268t(c2067z1M7661c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InsetsPaddingModifier(c2067z1M7661c.getStatusBars());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return insetsPaddingModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m7313a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$k */
    public static final class k extends Lambda implements Function1<C3523r1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("systemBarsPadding");
        }
    }

    /* compiled from: WindowInsetsPadding.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.c2$l */
    public static final class l extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {
        public l() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m7314a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(359872873);
            if (C3049b.m12463J()) {
                C3049b.m12472S(359872873, i14, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            C2067z1 c2067z1M7661c = C2067z1.INSTANCE.m7661c(interfaceC3048a, 6);
            boolean zMo12268t = interfaceC3048a.mo12268t(c2067z1M7661c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InsetsPaddingModifier(c2067z1M7661c.getSystemBars());
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return insetsPaddingModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m7314a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m7303a(@NotNull Modifier modifier) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new a() : C3513p1.m15202a(), new b());
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m7304b(@NotNull Modifier modifier) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new c() : C3513p1.m15202a(), new d());
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m7305c(@NotNull Modifier modifier) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new e() : C3513p1.m15202a(), new f());
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m7306d(@NotNull Modifier modifier) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new g() : C3513p1.m15202a(), new h());
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m7307e(@NotNull Modifier modifier) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new i() : C3513p1.m15202a(), new j());
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m7308f(@NotNull Modifier modifier) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new k() : C3513p1.m15202a(), new l());
    }
}

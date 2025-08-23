package jb3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.BorderKt;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3088p;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: ModifierExtensions.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001e\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "isFocused", "d", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroidx/compose/ui/graphics/Color;", "e", "(Landroid/view/accessibility/AccessibilityManager;)J", "Lkotlin/Function0;", "", "onTabPressed", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "parentHorizontalPadding", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "Ll2/n;", "targetOffset", "Lv/a;", "Lv/n;", "animatable", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jb3.d */
/* loaded from: classes7.dex */
public final class C36375d {

    /* compiled from: ModifierExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jb3.d$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f139657d;

        /* compiled from: ModifierExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "keyEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: jb3.d$a$a, reason: collision with other inner class name */
        public static final class C89835a extends Lambda implements Function1<C3253c, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f139658d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89835a(Function0<Unit> function0) {
                super(1);
                this.f139658d = function0;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m108761a(@NotNull KeyEvent keyEvent) {
                boolean z14;
                Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
                if (C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13821b()) && C3252b.m13793p(C3255e.m13823a(keyEvent), C3252b.INSTANCE.m13804h())) {
                    this.f139658d.invoke();
                    z14 = true;
                } else {
                    z14 = false;
                }
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
                return m108761a(c3253c.getNativeKeyEvent());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(3);
            this.f139657d = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m108760a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1795866452);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1795866452, i14, -1, "com.expediagroup.egds.components.core.extensions.attachTabKeyListener.<anonymous> (ModifierExtensions.kt:73)");
            }
            interfaceC3048a.mo12271u(776100518);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f139657d);
            Function0<Unit> function0 = this.f139657d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89835a(function0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM13829a = C3256f.m13829a(composed, (Function1) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM13829a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m108760a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ModifierExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jb3.d$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final b f139659d = new b();

        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m108762a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1667480581);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1667480581, i14, -1, "com.expediagroup.egds.components.core.extensions.flipHorizontallyWithRtl.<anonymous> (ModifierExtensions.kt:43)");
            }
            Modifier modifierM12868a = C3088p.m12868a(composed, C57260b.m178533f(interfaceC3048a, 0) ? 180.0f : 0.0f);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12868a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m108762a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ModifierExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jb3.d$c */
    public static final class c extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f139660d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14) {
            super(3);
            this.f139660d = z14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m108763a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-774251465);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-774251465, i14, -1, "com.expediagroup.egds.components.core.extensions.focusBorderHighlight.<anonymous> (ModifierExtensions.kt:54)");
            }
            Modifier modifierM6646h = (this.f139660d && (((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).keyboard != 1)) ? BorderKt.m6646h(composed, C18518c.f60317a.m48516z4(interfaceC3048a, C18518c.f60318b), C36375d.m108758e((AccessibilityManager) ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSystemService(AccessibilityManager.class)), null, 4, null) : composed;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6646h;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m108763a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ModifierExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jb3.d$d */
    public static final class d extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ float f139661d;

        /* compiled from: ModifierExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: jb3.d$d$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f139662d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1) {
                super(1);
                this.f139662d = abstractC3298c1;
            }

            /* renamed from: a */
            public final void m108765a(@NotNull AbstractC3298c1.a layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                AbstractC3298c1.a.m14004i(layout, this.f139662d, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m108765a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14) {
            super(3);
            this.f139661d = f14;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m108764a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(j14, 0, C42753b.m134727l(j14) + (layout.mo6757S0(this.f139661d) * 2), 0, 0, 13, null));
            return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m108764a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m108755b(@NotNull Modifier modifier, @NotNull Function0<Unit> onTabPressed) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onTabPressed, "onTabPressed");
        return C3093f.m12880c(modifier, null, new a(onTabPressed), 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m108756c(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, b.f139659d, 1, null);
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m108757d(@NotNull Modifier modifier, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, new c(z14), 1, null);
    }

    /* renamed from: e */
    public static final long m108758e(AccessibilityManager accessibilityManager) {
        return (Build.VERSION.SDK_INT < 31 || accessibilityManager == null) ? ColorKt.Color(Color.parseColor("#6bc840")) : ColorKt.Color(accessibilityManager.getAccessibilityFocusColor());
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m108759f(@NotNull Modifier offsetParentHorizontalPadding, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(offsetParentHorizontalPadding, "$this$offsetParentHorizontalPadding");
        interfaceC3048a.mo12271u(-806248165);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-806248165, i14, -1, "com.expediagroup.egds.components.core.extensions.offsetParentHorizontalPadding (ModifierExtensions.kt:135)");
        }
        interfaceC3048a.mo12271u(-1814144436);
        boolean z14 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12277w(f14)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new d(f14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM14041a = C3303e0.m14041a(offsetParentHorizontalPadding, (Function3) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM14041a;
    }
}

package mb3;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3089q;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import mb3.C46596b;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p423m3.C46023c1;
import p423m3.C46032e2;

/* compiled from: EGDSModifiers.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0002¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: mb3.b */
/* loaded from: classes7.dex */
public final class C46596b {

    /* compiled from: EGDSModifiers.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: mb3.b$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final a f187255d = new a();

        /* compiled from: EGDSModifiers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: mb3.b$a$a, reason: collision with other inner class name */
        public static final class C89969a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ ViewTreeObserver f187256d;

            /* renamed from: e */
            public final /* synthetic */ View f187257e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC3127m f187258f;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"mb3/b$a$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: mb3.b$a$a$a, reason: collision with other inner class name */
            public static final class C89970a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ ViewTreeObserver f187259a;

                /* renamed from: b */
                public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f187260b;

                public C89970a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                    this.f187259a = viewTreeObserver;
                    this.f187260b = onGlobalLayoutListener;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    if (this.f187259a.isAlive()) {
                        this.f187259a.removeOnGlobalLayoutListener(this.f187260b);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89969a(ViewTreeObserver viewTreeObserver, View view, InterfaceC3127m interfaceC3127m) {
                super(1);
                this.f187256d = viewTreeObserver;
                this.f187257e = view;
                this.f187258f = interfaceC3127m;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final void m146825h(View view, Ref.BooleanRef wasKeyboardOpen, InterfaceC3127m focusManager) {
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(wasKeyboardOpen, "$wasKeyboardOpen");
                Intrinsics.checkNotNullParameter(focusManager, "$focusManager");
                C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
                boolean zM145189r = c46032e2M144965F != null ? c46032e2M144965F.m145189r(C46032e2.l.m145237d()) : true;
                if (wasKeyboardOpen.f160321d && !zM145189r) {
                    InterfaceC3127m.m13023e(focusManager, false, 1, null);
                }
                wasKeyboardOpen.f160321d = zM145189r;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final View view = this.f187257e;
                final InterfaceC3127m interfaceC3127m = this.f187258f;
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: mb3.a
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        C46596b.a.C89969a.m146825h(view, booleanRef, interfaceC3127m);
                    }
                };
                this.f187256d.addOnGlobalLayoutListener(onGlobalLayoutListener);
                return new C89970a(this.f187256d, onGlobalLayoutListener);
            }
        }

        public a() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m146823a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1708284119);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1708284119, i14, -1, "com.expediagroup.egds.components.core.internal.modifiers.clearFocusOnKeyboardDismiss.<anonymous> (EGDSModifiers.kt:59)");
            }
            View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            C90423g0.m167423c(viewTreeObserver, new C89969a(viewTreeObserver, view, interfaceC3127m), interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m146823a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSModifiers.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: mb3.b$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final b f187261d = new b();

        /* compiled from: EGDSModifiers.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: mb3.b$b$a */
        public static final class a extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ float f187262d;

            /* compiled from: EGDSModifiers.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: mb3.b$b$a$a, reason: collision with other inner class name */
            public static final class C89971a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC3298c1 f187263d;

                /* renamed from: e */
                public final /* synthetic */ int f187264e;

                /* renamed from: f */
                public final /* synthetic */ int f187265f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89971a(AbstractC3298c1 abstractC3298c1, int i14, int i15) {
                    super(1);
                    this.f187263d = abstractC3298c1;
                    this.f187264e = i14;
                    this.f187265f = i15;
                }

                /* renamed from: a */
                public final void m146829a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    AbstractC3298c1.a.m14006m(layout, this.f187263d, this.f187264e, this.f187265f, 0.0f, 4, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m146829a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f14) {
                super(3);
                this.f187262d = f14;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m146828a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Intrinsics.checkNotNullParameter(measurable, "measurable");
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(j14);
                float f14 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * this.f187262d;
                float f15 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() * this.f187262d;
                float f16 = 2;
                return InterfaceC3327m0.m14130T0(layout, (int) f14, (int) f15, null, new C89971a(abstractC3298c1Mo14089Y0, (int) ((f14 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / f16), (int) ((f15 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / f16)), 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
                return m146828a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
            }
        }

        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m146827a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1260026378);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1260026378, i14, -1, "com.expediagroup.egds.components.core.internal.modifiers.scaleProportionatelyWithFontScale.<anonymous> (EGDSModifiers.kt:31)");
            }
            float fM178530c = C57260b.m178530c(interfaceC3048a, 0);
            Modifier modifierM12869a = C3089q.m12869a(composed, fM178530c);
            interfaceC3048a.mo12271u(1528084974);
            boolean zMo12277w = interfaceC3048a.mo12277w(fM178530c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(fM178530c);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14041a = C3303e0.m14041a(modifierM12869a, (Function3) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14041a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m146827a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSModifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: mb3.b$c */
    public static final class c extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public static final c f187266d = new c();

        /* compiled from: EGDSModifiers.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: mb3.b$c$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f187267d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3298c1 abstractC3298c1) {
                super(1);
                this.f187267d = abstractC3298c1;
            }

            /* renamed from: a */
            public final void m146831a(@NotNull AbstractC3298c1.a layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                AbstractC3298c1.a.m14006m(layout, this.f187267d, 0, 0, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m146831a(aVar);
                return Unit.f159932a;
            }
        }

        public c() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3324l0 m146830a(@NotNull InterfaceC3327m0 layout, @NotNull InterfaceC3318j0 measurable, long j14) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(j14);
            int iMax = Integer.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            return InterfaceC3327m0.m14130T0(layout, iMax, iMax, null, new a(abstractC3298c1Mo14089Y0), 4, null);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
            return m146830a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m146820a(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, a.f187255d, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m146821b(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, b.f187261d, 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m146822c(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3303e0.m14041a(modifier, c.f187266d);
    }
}

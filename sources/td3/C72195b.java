package td3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3685s;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p689w1.EnumC78664a;

/* compiled from: CheckboxCustomExtensions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lw1/a;", "state", "", "focused", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;ZLandroidx/compose/runtime/a;I)F", "Lh1/c;", "b", "(Lw1/a;Landroidx/compose/runtime/a;I)Lh1/c;", "Landroidx/constraintlayout/compose/n;", "d", "()Landroidx/constraintlayout/compose/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: td3.b */
/* loaded from: classes8.dex */
public final class C72195b {

    /* compiled from: CheckboxCustomExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/s;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: td3.b$a */
    public static final class a extends Lambda implements Function1<C3685s, Unit> {

        /* renamed from: d */
        public static final a f289522d = new a();

        /* compiled from: CheckboxCustomExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: td3.b$a$a, reason: collision with other inner class name */
        public static final class C90154a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f289523d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90154a(C3662g c3662g) {
                super(1);
                this.f289523d = c3662g;
            }

            /* renamed from: a */
            public final void m225355a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getEnd(), this.f289523d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
                constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m225355a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: CheckboxCustomExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: td3.b$a$b */
        public static final class b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final b f289524d = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final void m225356a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m225356a(c3660f);
                return Unit.f159932a;
            }
        }

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m225354a(@NotNull C3685s ConstraintSet) {
            Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
            C3662g c3662gM15778p = ConstraintSet.m15778p("contentRow");
            C3662g c3662gM15778p2 = ConstraintSet.m15778p("checkboxButtonRow");
            ConstraintSet.m15777o(c3662gM15778p, new C90154a(c3662gM15778p2));
            ConstraintSet.m15777o(c3662gM15778p2, b.f289524d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3685s c3685s) {
            m225354a(c3685s);
            return Unit.f159932a;
        }
    }

    /* compiled from: CheckboxCustomExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/s;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: td3.b$b */
    public static final class b extends Lambda implements Function1<C3685s, Unit> {

        /* renamed from: d */
        public static final b f289525d = new b();

        /* compiled from: CheckboxCustomExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: td3.b$b$a */
        public static final class a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f289526d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3662g c3662g) {
                super(1);
                this.f289526d = c3662g;
            }

            /* renamed from: a */
            public final void m225358a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getStart(), this.f289526d.getEnd(), 0.0f, 0.0f, 6, null);
                constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m225358a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: CheckboxCustomExtensions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: td3.b$b$b, reason: collision with other inner class name */
        public static final class C90155b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C90155b f289527d = new C90155b();

            public C90155b() {
                super(1);
            }

            /* renamed from: a */
            public final void m225359a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m225359a(c3660f);
                return Unit.f159932a;
            }
        }

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m225357a(@NotNull C3685s ConstraintSet) {
            Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
            C3662g c3662gM15778p = ConstraintSet.m15778p("contentRow");
            C3662g c3662gM15778p2 = ConstraintSet.m15778p("checkboxButtonRow");
            ConstraintSet.m15777o(c3662gM15778p, new a(c3662gM15778p2));
            ConstraintSet.m15777o(c3662gM15778p2, C90155b.f289527d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3685s c3685s) {
            m225357a(c3685s);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final float m225350a(@NotNull EnumC78664a state, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48305Z0;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(-823337956);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-823337956, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.checkboxBorderWidth (CheckboxCustomExtensions.kt:16)");
        }
        boolean z15 = state != EnumC78664a.Off;
        if (z14 && z15) {
            interfaceC3048a.mo12271u(-1807784428);
            fM48305Z0 = C18518c.f60317a.m48251S0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-1807782441);
            fM48305Z0 = C18518c.f60317a.m48313a1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-206629082);
            fM48305Z0 = C18518c.f60317a.m48305Z0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48305Z0;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC31158c m225351b(@NotNull EnumC78664a state, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC31158c abstractC31158cM48565m;
        Intrinsics.checkNotNullParameter(state, "state");
        interfaceC3048a.mo12271u(-2089683315);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2089683315, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.checkbox_custom.getCheckboxIconPainter (CheckboxCustomExtensions.kt:28)");
        }
        if (EnumC78664a.Indeterminate == state) {
            interfaceC3048a.mo12271u(176343235);
            abstractC31158cM48565m = C18522g.f60324a.m48542K(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(176384868);
            abstractC31158cM48565m = C18522g.f60324a.m48565m(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158cM48565m;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC3676n m225352c() {
        return ConstraintLayoutKt.m15565a(a.f289522d);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC3676n m225353d() {
        return ConstraintLayoutKt.m15565a(b.f289525d);
    }
}

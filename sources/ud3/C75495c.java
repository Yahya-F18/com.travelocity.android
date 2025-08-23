package ud3;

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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioButtonExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"", "selected", "focused", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZZLandroidx/compose/runtime/a;I)F", "Landroidx/constraintlayout/compose/n;", "b", "()Landroidx/constraintlayout/compose/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ud3.c */
/* loaded from: classes8.dex */
public final class C75495c {

    /* compiled from: RadioButtonExtension.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/s;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ud3.c$a */
    public static final class a extends Lambda implements Function1<C3685s, Unit> {

        /* renamed from: d */
        public static final a f305758d = new a();

        /* compiled from: RadioButtonExtension.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ud3.c$a$a, reason: collision with other inner class name */
        public static final class C90185a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f305759d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90185a(C3662g c3662g) {
                super(1);
                this.f305759d = c3662g;
            }

            /* renamed from: a */
            public final void m236701a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getEnd(), this.f305759d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
                constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m236701a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: RadioButtonExtension.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ud3.c$a$b */
        public static final class b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final b f305760d = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final void m236702a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m236702a(c3660f);
                return Unit.f159932a;
            }
        }

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m236700a(@NotNull C3685s ConstraintSet) {
            Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
            C3662g c3662gM15778p = ConstraintSet.m15778p("contentRow");
            C3662g c3662gM15778p2 = ConstraintSet.m15778p("radioButtonRow");
            ConstraintSet.m15777o(c3662gM15778p, new C90185a(c3662gM15778p2));
            ConstraintSet.m15777o(c3662gM15778p2, b.f305760d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3685s c3685s) {
            m236700a(c3685s);
            return Unit.f159932a;
        }
    }

    /* compiled from: RadioButtonExtension.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/s;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ud3.c$b */
    public static final class b extends Lambda implements Function1<C3685s, Unit> {

        /* renamed from: d */
        public static final b f305761d = new b();

        /* compiled from: RadioButtonExtension.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ud3.c$b$a */
        public static final class a extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f305762d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3662g c3662g) {
                super(1);
                this.f305762d = c3662g;
            }

            /* renamed from: a */
            public final void m236704a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrain.getStart(), this.f305762d.getEnd(), 0.0f, 0.0f, 6, null);
                constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m236704a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: RadioButtonExtension.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ud3.c$b$b, reason: collision with other inner class name */
        public static final class C90186b extends Lambda implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C90186b f305763d = new C90186b();

            public C90186b() {
                super(1);
            }

            /* renamed from: a */
            public final void m236705a(@NotNull C3660f constrain) {
                Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
                InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m236705a(c3660f);
                return Unit.f159932a;
            }
        }

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m236703a(@NotNull C3685s ConstraintSet) {
            Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
            C3662g c3662gM15778p = ConstraintSet.m15778p("contentRow");
            C3662g c3662gM15778p2 = ConstraintSet.m15778p("radioButtonRow");
            ConstraintSet.m15777o(c3662gM15778p, new a(c3662gM15778p2));
            ConstraintSet.m15777o(c3662gM15778p2, C90186b.f305763d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3685s c3685s) {
            m236703a(c3685s);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC3676n m236697a() {
        return ConstraintLayoutKt.m15565a(a.f305758d);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3676n m236698b() {
        return ConstraintLayoutKt.m15565a(b.f305761d);
    }

    /* renamed from: c */
    public static final float m236699c(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48110A3;
        interfaceC3048a.mo12271u(-648057554);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-648057554, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.radio_button_custom.radioBorderWidth (RadioButtonExtension.kt:10)");
        }
        if (z14 && z15) {
            interfaceC3048a.mo12271u(-1699118537);
            fM48110A3 = C18518c.f60317a.m48507y3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(-1699116391);
            fM48110A3 = C18518c.f60317a.m48499x3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-1699114215);
            fM48110A3 = C18518c.f60317a.m48118B3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1699112133);
            fM48110A3 = C18518c.f60317a.m48110A3(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48110A3;
    }
}

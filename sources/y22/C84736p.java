package y22;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa1;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import y22.C84736p;

/* compiled from: LegendModifierExtension.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "contentDescription", "", "hasBorder", "Lmd0/pa1;", "cellTheme", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Boolean;Lmd0/pa1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/pa1;Landroidx/compose/runtime/a;I)J", "Landroidx/compose/foundation/shape/d;", "toggleShape", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/shape/d;Ljava/lang/Boolean;)Landroidx/compose/ui/Modifier;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y22.p */
/* loaded from: classes19.dex */
public final class C84736p {

    /* compiled from: LegendModifierExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y22.p$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f349010a;

        static {
            int[] iArr = new int[pa1.values().length];
            try {
                iArr[pa1.f197611g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pa1.f197613i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pa1.f197614j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f349010a = iArr;
        }
    }

    /* compiled from: LegendModifierExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y22.p$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ pa1 f349011d;

        /* renamed from: e */
        public final /* synthetic */ Boolean f349012e;

        /* renamed from: f */
        public final /* synthetic */ String f349013f;

        public b(pa1 pa1Var, Boolean bool, String str) {
            this.f349011d = pa1Var;
            this.f349012e = bool;
            this.f349013f = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m266755h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (str == null) {
                str = "";
            }
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m266756g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1155834350);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1155834350, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.legend.seatModifier.<anonymous> (LegendModifierExtension.kt:27)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48214N3(interfaceC3048a, i15));
            Modifier modifierM6777c = C1882e.m6777c(C3080h.m12843a(C84736p.m266753c(C1998d1.m7348k(C2043r1.m7574i(C2043r1.m7557A(C3519q2.m15206a(composed, "EGDSSeatMapButton"), c18518c.m48206M3(interfaceC3048a, i15)), c18518c.m48206M3(interfaceC3048a, i15)), c18518c.m48516z4(interfaceC3048a, i15)), roundedCornerShapeM8720d, this.f349012e), roundedCornerShapeM8720d), C84736p.m266751a(this.f349011d, interfaceC3048a, 0), roundedCornerShapeM8720d);
            interfaceC3048a.mo12271u(-1648900490);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f349013f);
            final String str = this.f349013f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: y22.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84736p.b.m266755h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6777c, false, (Function1) objMo12199O, 1, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM241498f;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m266756g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: LegendModifierExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y22.p$c */
    public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Boolean f349014d;

        /* renamed from: e */
        public final /* synthetic */ RoundedCornerShape f349015e;

        public c(Boolean bool, RoundedCornerShape roundedCornerShape) {
            this.f349014d = bool;
            this.f349015e = roundedCornerShape;
        }

        /* renamed from: a */
        public final Modifier m266757a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-905293666);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-905293666, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.legend.setSeatButtonBorder.<anonymous> (LegendModifierExtension.kt:69)");
            }
            if (Intrinsics.m123810e(this.f349014d, Boolean.FALSE)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return composed;
            }
            Modifier modifierM6643e = BorderKt.m6643e(composed, C1962k.m7183a(C18518c.f60317a.m48222O3(interfaceC3048a, C18518c.f60318b), C18516a.f60310a.m47044Ln(interfaceC3048a, C18516a.f60311b)), this.f349015e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6643e;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m266757a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final long m266751a(pa1 pa1Var, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        long jM47464c;
        interfaceC3048a.mo12271u(-839521973);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-839521973, i14, -1, "com.eg.shareduicomponents.flights.ancillary.seats.legend.getBackgroundColor (LegendModifierExtension.kt:47)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(63039707);
            i15 = pa1Var != null ? a.f349010a[pa1Var.ordinal()] : -1;
            if (i15 == 1) {
                interfaceC3048a.mo12271u(140583313);
                jM47464c = C18516a.f60310a.m47684k5(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(140585821);
                jM47464c = C18516a.f60310a.m47096Nn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else if (i15 != 3) {
                interfaceC3048a.mo12271u(140591333);
                jM47464c = C18516a.f60310a.m47018Kn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(140588718);
                jM47464c = C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(63437158);
            i15 = pa1Var != null ? a.f349010a[pa1Var.ordinal()] : -1;
            if (i15 == 1) {
                interfaceC3048a.mo12271u(140596134);
                jM47464c = C18516a.f60310a.m47464c(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(140598301);
                jM47464c = C18516a.f60310a.m47096Nn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else if (i15 != 3) {
                interfaceC3048a.mo12271u(140603813);
                jM47464c = C18516a.f60310a.m47018Kn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(140601198);
                jM47464c = C18516a.f60310a.m46992Jn(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47464c;
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m266752b(@NotNull Modifier modifier, String str, Boolean bool, pa1 pa1Var) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, new b(pa1Var, bool, str), 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m266753c(@NotNull Modifier modifier, @NotNull RoundedCornerShape toggleShape, Boolean bool) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(toggleShape, "toggleShape");
        return C3093f.m12880c(modifier, null, new c(bool, toggleShape), 1, null);
    }
}

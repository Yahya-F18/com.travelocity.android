package ya3;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.selection.C2322d;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: SeatButtonModifierExtension.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\r\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a.\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a&\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "seatName", "", "seatSpan", "contentDescription", "", "confirmed", "disabled", "checked", "Lkotlin/Function1;", "", "onClick", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/Color;", "seatBorderColor", "Ll2/h;", "seatCornerRadius", "seatBorderWidth", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;JFF)Landroidx/compose/ui/Modifier;", "Lya3/f;", "seatSelectionState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lya3/f;J)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ya3.c */
/* loaded from: classes7.dex */
public final class C85175c {

    /* compiled from: SeatButtonModifierExtension.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ya3.c$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f350613d;

        /* renamed from: e */
        public final /* synthetic */ boolean f350614e;

        /* renamed from: f */
        public final /* synthetic */ Integer f350615f;

        /* renamed from: g */
        public final /* synthetic */ boolean f350616g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f350617h;

        /* renamed from: i */
        public final /* synthetic */ String f350618i;

        /* renamed from: j */
        public final /* synthetic */ String f350619j;

        /* compiled from: SeatButtonModifierExtension.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ya3.c$a$a, reason: collision with other inner class name */
        public static final class C90334a extends Lambda implements Function1<Boolean, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<String, Unit> f350620d;

            /* renamed from: e */
            public final /* synthetic */ String f350621e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90334a(Function1<? super String, Unit> function1, String str) {
                super(1);
                this.f350620d = function1;
                this.f350621e = str;
            }

            /* renamed from: a */
            public final void m267781a(boolean z14) {
                this.f350620d.invoke(this.f350621e);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m267781a(bool.booleanValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SeatButtonModifierExtension.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ya3.c$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f350622d;

            /* renamed from: e */
            public final /* synthetic */ boolean f350623e;

            /* renamed from: f */
            public final /* synthetic */ boolean f350624f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z14, boolean z15) {
                super(1);
                this.f350622d = str;
                this.f350623e = z14;
                this.f350624f = z15;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String str = this.f350622d;
                if (str == null) {
                    str = "";
                }
                C77035t.m241632d0(semantics, str);
                C77035t.m241656p0(semantics, this.f350623e);
                if (this.f350624f) {
                    C77035t.m241647l(semantics);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, boolean z15, Integer num, boolean z16, Function1<? super String, Unit> function1, String str, String str2) {
            super(3);
            this.f350613d = z14;
            this.f350614e = z15;
            this.f350615f = num;
            this.f350616g = z16;
            this.f350617h = function1;
            this.f350618i = str;
            this.f350619j = str2;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m267780a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1540946474);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1540946474, i14, -1, "com.expediagroup.egds.components.core.composables.seatmap.seatModifier.<anonymous> (SeatButtonModifierExtension.kt:34)");
            }
            C85173a c85173a = C85173a.f350593a;
            long jM267769b = c85173a.m267769b(this.f350613d, this.f350614e, interfaceC3048a, 384, 0);
            long jM267768a = c85173a.m267768a(this.f350614e, interfaceC3048a, 48);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48214N3(interfaceC3048a, i15));
            float fM134762p = C42759h.m134762p(c18518c.m48206M3(interfaceC3048a, i15) * C57260b.m178530c(interfaceC3048a, 0));
            Modifier modifierM6777c = C1882e.m6777c(C3080h.m12843a(C85175c.m267779c(C1998d1.m7348k(C85175c.m267779c(C57260b.m178535h(C2043r1.m7574i(C2043r1.m7557A(C3519q2.m15206a(composed, "EGDSSeatMapButton"), C42759h.m134762p((this.f350615f != null ? r3.intValue() : 1) * fM134762p)), fM134762p), !this.f350616g, 0.0f, interfaceC3048a, 0, 2), (this.f350614e && this.f350613d) ? EnumC85178f.f350635d : EnumC85178f.f350636e, jM267769b), c18518c.m48516z4(interfaceC3048a, i15)), this.f350613d ? EnumC85178f.f350637f : EnumC85178f.f350638g, jM267769b), roundedCornerShapeM8720d), jM267768a, roundedCornerShapeM8720d);
            boolean z14 = this.f350613d;
            boolean z15 = !this.f350616g;
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241446b());
            interfaceC3048a.mo12271u(-2078617751);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f350617h) | interfaceC3048a.mo12268t(this.f350618i);
            Function1<String, Unit> function1 = this.f350617h;
            String str = this.f350618i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C90334a(function1, str);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8693b = C2322d.m8693b(modifierM6777c, z14, z15, c77024iM241438h, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(-2078615116);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f350619j) | interfaceC3048a.mo12274v(this.f350613d) | interfaceC3048a.mo12274v(this.f350616g);
            String str2 = this.f350619j;
            boolean z16 = this.f350613d;
            boolean z17 = this.f350616g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(str2, z16, z17);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8693b, false, (Function1) objMo12199O2, 1, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM241498f;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m267780a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: SeatButtonModifierExtension.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ya3.c$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ EnumC85178f f350625d;

        /* renamed from: e */
        public final /* synthetic */ long f350626e;

        /* compiled from: SeatButtonModifierExtension.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ya3.c$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f350627a;

            static {
                int[] iArr = new int[EnumC85178f.values().length];
                try {
                    iArr[EnumC85178f.f350635d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC85178f.f350637f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC85178f.f350638g.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f350627a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EnumC85178f enumC85178f, long j14) {
            super(3);
            this.f350625d = enumC85178f;
            this.f350626e = j14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m267782a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(626986116);
            if (C3049b.m12463J()) {
                C3049b.m12472S(626986116, i14, -1, "com.expediagroup.egds.components.core.composables.seatmap.setSeatButtonBorder.<anonymous> (SeatButtonModifierExtension.kt:97)");
            }
            int i15 = a.f350627a[this.f350625d.ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(-969552287);
                long j14 = this.f350626e;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                composed = C85175c.m267777a(composed, j14, c18518c.m48198L3(interfaceC3048a, i16), c18518c.m48230P3(interfaceC3048a, i16));
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(-969544880);
                long j15 = this.f350626e;
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                composed = C85175c.m267777a(composed, j15, c18518c2.m48214N3(interfaceC3048a, i17), c18518c2.m48230P3(interfaceC3048a, i17));
                interfaceC3048a.mo12262r();
            } else if (i15 != 3) {
                interfaceC3048a.mo12271u(-969532245);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-969538001);
                long j16 = this.f350626e;
                C18518c c18518c3 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                composed = C85175c.m267777a(composed, j16, c18518c3.m48214N3(interfaceC3048a, i18), c18518c3.m48222O3(interfaceC3048a, i18));
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m267782a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m267777a(@NotNull Modifier seatBorder, long j14, float f14, float f15) {
        Intrinsics.checkNotNullParameter(seatBorder, "$this$seatBorder");
        return BorderKt.m6643e(seatBorder, C1962k.m7183a(f15, j14), C2329e.m8720d(f14));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m267778b(@NotNull Modifier modifier, String str, Integer num, String str2, boolean z14, boolean z15, boolean z16, @NotNull Function1<? super String, Unit> onClick) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return C3093f.m12880c(modifier, null, new a(z16, z14, num, z15, onClick, str, str2), 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m267779c(@NotNull Modifier setSeatButtonBorder, @NotNull EnumC85178f seatSelectionState, long j14) {
        Intrinsics.checkNotNullParameter(setSeatButtonBorder, "$this$setSeatButtonBorder");
        Intrinsics.checkNotNullParameter(seatSelectionState, "seatSelectionState");
        return C3093f.m12880c(setSeatButtonBorder, null, new b(seatSelectionState, j14), 1, null);
    }
}

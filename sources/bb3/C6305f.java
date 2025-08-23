package bb3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.C2809s0;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.ArrayList;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.Deprecated;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import p724x1.TextStyle;

/* compiled from: EGDSTabs.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u001aU\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aX\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aL\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aL\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001aL\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aK\u0010&\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\"2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u001bH\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010(\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020\u0013H\u0001¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\u0013H\u0001¢\u0006\u0004\b,\u0010+\u001a\u000f\u0010-\u001a\u00020\u0013H\u0001¢\u0006\u0004\b-\u0010+\u001a\u000f\u0010.\u001a\u00020\u0013H\u0001¢\u0006\u0004\b.\u0010+\u001a\u000f\u0010/\u001a\u00020\u000bH\u0003¢\u0006\u0004\b/\u00100\u001a\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"Lkd3/b;", "style", "", "Lkd3/a;", "tabs", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "", "selectedTabIndex", "Lkotlin/Function1;", "", "onSelectedTab", "b", "(Lkd3/b;Ljava/util/List;Landroidx/compose/ui/Modifier;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "edgePadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkd3/b;Ljava/util/List;ILandroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IJLjava/util/List;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "e", "d", "Landroidx/compose/material/p3;", "tabPosition", "", "isNaturalWidth", PhoneLaunchActivity.TAG, "(Landroidx/compose/material/p3;ZLandroidx/compose/runtime/a;I)V", "isNatural", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lkotlin/Function0;", "onClick", "enabled", "selected", "g", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "q", "(Lkd3/b;Landroidx/compose/runtime/a;I)J", "u", "(Landroidx/compose/runtime/a;I)J", "r", "t", "s", "h", "(Landroidx/compose/runtime/a;I)V", "size", "p", "(I)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bb3.f */
/* loaded from: classes7.dex */
public final class C6305f {

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lbb3/c;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bb3.f$a */
    public static final class a extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32791d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(3);
            this.f32791d = i14;
        }

        /* renamed from: a */
        public final void m27658a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(361938365, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.CenteredTabs.<anonymous>.<anonymous> (EGDSTabs.kt:140)");
            }
            Modifier modifierM27666a = C6307h.f32866a.m27666a(Modifier.INSTANCE, tabPositions.get(this.f32791d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM27666a, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48494w6(interfaceC3048a, i15), 0.0f, 2, null), C6305f.m27656t(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m27658a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bb3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTab> f32792d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f32793e;

        /* renamed from: f */
        public final /* synthetic */ int f32794f;

        /* compiled from: EGDSTabs.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bb3.f$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f32795d;

            /* renamed from: e */
            public final /* synthetic */ int f32796e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f32795d = function1;
                this.f32796e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f32795d.invoke(Integer.valueOf(this.f32796e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTab> list, Function1<? super Integer, Unit> function1, int i14) {
            super(2);
            this.f32792d = list;
            this.f32793e = function1;
            this.f32794f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2054527164, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.CenteredTabs.<anonymous>.<anonymous> (EGDSTabs.kt:153)");
            }
            List<EGDSTab> list = this.f32792d;
            Function1<Integer, Unit> function1 = this.f32793e;
            int i15 = this.f32794f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTab eGDSTab = (EGDSTab) obj;
                String text = eGDSTab.getText();
                interfaceC3048a.mo12271u(622690621);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12283y(i16);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                C6305f.m27643g(true, text, function0, null, eGDSTab.getEnabled(), i15 == i16, interfaceC3048a, 6, 8);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32797d;

        /* renamed from: e */
        public final /* synthetic */ long f32798e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTab> f32799f;

        /* renamed from: g */
        public final /* synthetic */ float f32800g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f32801h;

        /* renamed from: i */
        public final /* synthetic */ int f32802i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, long j14, List<EGDSTab> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f32797d = i14;
            this.f32798e = j14;
            this.f32799f = list;
            this.f32800g = f14;
            this.f32801h = function1;
            this.f32802i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27637a(this.f32797d, this.f32798e, this.f32799f, this.f32800g, this.f32801h, interfaceC3048a, C53512x1.m167679a(this.f32802i | 1));
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC40124b f32804d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSTab> f32805e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f32806f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Integer> f32807g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f32808h;

        /* renamed from: i */
        public final /* synthetic */ int f32809i;

        /* renamed from: j */
        public final /* synthetic */ int f32810j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(AbstractC40124b abstractC40124b, List<EGDSTab> list, Modifier modifier, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1, int i14, int i15) {
            super(2);
            this.f32804d = abstractC40124b;
            this.f32805e = list;
            this.f32806f = modifier;
            this.f32807g = interfaceC53449i1;
            this.f32808h = function1;
            this.f32809i = i14;
            this.f32810j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27638b(this.f32804d, this.f32805e, this.f32806f, this.f32807g, this.f32808h, interfaceC3048a, C53512x1.m167679a(this.f32809i | 1), this.f32810j);
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC40124b f32811d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSTab> f32812e;

        /* renamed from: f */
        public final /* synthetic */ int f32813f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f32814g;

        /* renamed from: h */
        public final /* synthetic */ float f32815h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f32816i;

        /* renamed from: j */
        public final /* synthetic */ int f32817j;

        /* renamed from: k */
        public final /* synthetic */ int f32818k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(AbstractC40124b abstractC40124b, List<EGDSTab> list, int i14, Modifier modifier, float f14, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f32811d = abstractC40124b;
            this.f32812e = list;
            this.f32813f = i14;
            this.f32814g = modifier;
            this.f32815h = f14;
            this.f32816i = function1;
            this.f32817j = i15;
            this.f32818k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27639c(this.f32811d, this.f32812e, this.f32813f, this.f32814g, this.f32815h, this.f32816i, interfaceC3048a, C53512x1.m167679a(this.f32817j | 1), this.f32818k);
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bb3.f$g */
    public static final class g extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f32819d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f32820e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f32819d = interfaceC53449i1;
            this.f32820e = function1;
        }

        /* renamed from: a */
        public final void m27660a(int i14) {
            this.f32819d.setValue(Integer.valueOf(i14));
            this.f32820e.invoke(Integer.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m27660a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lbb3/c;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bb3.f$h */
    public static final class h extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32821d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14) {
            super(3);
            this.f32821d = i14;
        }

        /* renamed from: a */
        public final void m27661a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-707613256, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.EqualTabs.<anonymous> (EGDSTabs.kt:216)");
            }
            Modifier modifierM27666a = C6307h.f32866a.m27666a(Modifier.INSTANCE, tabPositions.get(this.f32821d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM27666a, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48462s6(interfaceC3048a, i15), 0.0f, 2, null), C6305f.m27656t(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m27661a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bb3.f$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTab> f32822d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f32823e;

        /* renamed from: f */
        public final /* synthetic */ int f32824f;

        /* compiled from: EGDSTabs.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bb3.f$i$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f32825d;

            /* renamed from: e */
            public final /* synthetic */ int f32826e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f32825d = function1;
                this.f32826e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f32825d.invoke(Integer.valueOf(this.f32826e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<EGDSTab> list, Function1<? super Integer, Unit> function1, int i14) {
            super(2);
            this.f32822d = list;
            this.f32823e = function1;
            this.f32824f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1681638472, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.EqualTabs.<anonymous> (EGDSTabs.kt:229)");
            }
            List<EGDSTab> list = this.f32822d;
            Function1<Integer, Unit> function1 = this.f32823e;
            int i15 = this.f32824f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTab eGDSTab = (EGDSTab) obj;
                String text = eGDSTab.getText();
                interfaceC3048a.mo12271u(-964675518);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12283y(i16);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                C6305f.m27643g(false, text, function0, null, eGDSTab.getEnabled(), i15 == i16, interfaceC3048a, 6, 8);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32827d;

        /* renamed from: e */
        public final /* synthetic */ long f32828e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTab> f32829f;

        /* renamed from: g */
        public final /* synthetic */ float f32830g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f32831h;

        /* renamed from: i */
        public final /* synthetic */ int f32832i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(int i14, long j14, List<EGDSTab> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f32827d = i14;
            this.f32828e = j14;
            this.f32829f = list;
            this.f32830g = f14;
            this.f32831h = function1;
            this.f32832i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27640d(this.f32827d, this.f32828e, this.f32829f, this.f32830g, this.f32831h, interfaceC3048a, C53512x1.m167679a(this.f32832i | 1));
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Landroidx/compose/material/p3;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bb3.f$k */
    public static final class k extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32833d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i14) {
            super(3);
            this.f32833d = i14;
        }

        /* renamed from: a */
        public final void m27662a(@NotNull List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1673724909, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.NaturalTabs.<anonymous> (EGDSTabs.kt:182)");
            }
            C6305f.m27642f(tabPositions.get(this.f32833d), true, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m27662a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bb3.f$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTab> f32834d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f32835e;

        /* renamed from: f */
        public final /* synthetic */ int f32836f;

        /* compiled from: EGDSTabs.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: bb3.f$l$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f32837d;

            /* renamed from: e */
            public final /* synthetic */ int f32838e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f32837d = function1;
                this.f32838e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f32837d.invoke(Integer.valueOf(this.f32838e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(List<EGDSTab> list, Function1<? super Integer, Unit> function1, int i14) {
            super(2);
            this.f32834d = list;
            this.f32835e = function1;
            this.f32836f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-439217683, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.NaturalTabs.<anonymous> (EGDSTabs.kt:188)");
            }
            List<EGDSTab> list = this.f32834d;
            Function1<Integer, Unit> function1 = this.f32835e;
            int i15 = this.f32836f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTab eGDSTab = (EGDSTab) obj;
                String text = eGDSTab.getText();
                interfaceC3048a.mo12271u(-1833301321);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12283y(i16);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                C6305f.m27643g(true, text, function0, null, eGDSTab.getEnabled(), i15 == i16, interfaceC3048a, 6, 8);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32839d;

        /* renamed from: e */
        public final /* synthetic */ long f32840e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTab> f32841f;

        /* renamed from: g */
        public final /* synthetic */ float f32842g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f32843h;

        /* renamed from: i */
        public final /* synthetic */ int f32844i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(int i14, long j14, List<EGDSTab> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f32839d = i14;
            this.f32840e = j14;
            this.f32841f = list;
            this.f32842g = f14;
            this.f32843h = function1;
            this.f32844i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27641e(this.f32839d, this.f32840e, this.f32841f, this.f32842g, this.f32843h, interfaceC3048a, C53512x1.m167679a(this.f32844i | 1));
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f32845d;

        /* renamed from: e */
        public final /* synthetic */ boolean f32846e;

        /* renamed from: f */
        public final /* synthetic */ int f32847f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(TabPosition tabPosition, boolean z14, int i14) {
            super(2);
            this.f32845d = tabPosition;
            this.f32846e = z14;
            this.f32847f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27642f(this.f32845d, this.f32846e, interfaceC3048a, C53512x1.m167679a(this.f32847f | 1));
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bb3.f$o */
    public static final class o extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f32848d;

        /* renamed from: e */
        public final /* synthetic */ boolean f32849e;

        /* renamed from: f */
        public final /* synthetic */ String f32850f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z14, boolean z15, String str) {
            super(3);
            this.f32848d = z14;
            this.f32849e = z15;
            this.f32850f = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2039q Tab, InterfaceC3048a interfaceC3048a, int i14) {
            long jM27654r;
            float fM48470t6;
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1005491456, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.TabItem.<anonymous> (EGDSTabs.kt:288)");
            }
            if (this.f32848d) {
                interfaceC3048a.mo12271u(-25901970);
                jM27654r = C6305f.m27657u(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-25841489);
                jM27654r = C6305f.m27654r(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228459J0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
            int iM99525a = C33519j.INSTANCE.m99525a();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48454r6 = c18518c.m48454r6(interfaceC3048a, i15);
            if (this.f32849e) {
                interfaceC3048a.mo12271u(-25507278);
                fM48470t6 = c18518c.m48502x6(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-25419052);
                fM48470t6 = c18518c.m48470t6(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7349l = C1998d1.m7349l(companion, fM48470t6, fM48454r6);
            C2711a4.m10603b(this.f32850f, modifierM7349l, jM27654r, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99525a), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a, 0, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f32851d;

        /* renamed from: e */
        public final /* synthetic */ String f32852e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f32853f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f32854g;

        /* renamed from: h */
        public final /* synthetic */ boolean f32855h;

        /* renamed from: i */
        public final /* synthetic */ boolean f32856i;

        /* renamed from: j */
        public final /* synthetic */ int f32857j;

        /* renamed from: k */
        public final /* synthetic */ int f32858k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z14, String str, Function0<Unit> function0, Modifier modifier, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f32851d = z14;
            this.f32852e = str;
            this.f32853f = function0;
            this.f32854g = modifier;
            this.f32855h = z15;
            this.f32856i = z16;
            this.f32857j = i14;
            this.f32858k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27643g(this.f32851d, this.f32852e, this.f32853f, this.f32854g, this.f32855h, this.f32856i, interfaceC3048a, C53512x1.m167679a(this.f32857j | 1), this.f32858k);
        }
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f32859d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i14) {
            super(2);
            this.f32859d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6305f.m27644h(interfaceC3048a, C53512x1.m167679a(this.f32859d | 1));
        }
    }

    /* renamed from: a */
    public static final void m27637a(int i14, long j14, List<EGDSTab> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1032434426);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1032434426, i15, -1, "com.expediagroup.egds.components.core.composables.tabs.CenteredTabs (EGDSTabs.kt:128)");
        }
        InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(companion, 0.0f, 1, null), j14, null, 2, null);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        int i16 = i15 << 3;
        C6303d.m27626a(i14, C2043r1.m7576k(C3519q2.m15206a(companion, "CenteredTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241308e(361938365, true, new a(i14), interfaceC3048aMo12172C, 54), C76975c.m241308e(2054527164, true, new b(list, function1, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1769472 | (i16 & 896) | (i16 & 57344), 8);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(i14, j14, list, f14, function1, i15));
        }
    }

    @Deprecated
    /* renamed from: b */
    public static final void m27638b(@NotNull AbstractC40124b style, @NotNull List<EGDSTab> tabs, Modifier modifier, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC53449i1<Integer> interfaceC53449i12;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1199306571);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i15 & 8) != 0) {
            interfaceC3048aMo12172C.mo12271u(-1419967814);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC53449i12 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        Function1<? super Integer, Unit> function12 = (i15 & 16) != 0 ? d.f32803d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1199306571, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.EGDSTabs (EGDSTabs.kt:67)");
        }
        interfaceC3048aMo12172C.mo12271u(-1419963938);
        boolean z14 = true;
        boolean z15 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(interfaceC53449i12)) || (i14 & 3072) == 2048;
        if ((((57344 & i14) ^ 24576) <= 16384 || !interfaceC3048aMo12172C.mo12268t(function12)) && (i14 & 24576) != 16384) {
            z14 = false;
        }
        boolean z16 = z15 | z14;
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new g(interfaceC53449i12, function12);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        Function1 function13 = (Function1) objMo12199O2;
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(modifier2, "EGDSTab");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        long jM27653q = m27653q(style, interfaceC3048aMo12172C, i14 & 14);
        int iIntValue = interfaceC53449i12.getValue().intValue();
        if (style.getIsCentered()) {
            interfaceC3048aMo12172C.mo12271u(693784917);
            m27637a(iIntValue, jM27653q, tabs, C42759h.m134762p(0), function13, interfaceC3048aMo12172C, 3584);
            interfaceC3048aMo12172C.mo12262r();
        } else if (style.getIsNaturalWidth()) {
            interfaceC3048aMo12172C.mo12271u(693932694);
            m27641e(iIntValue, jM27653q, tabs, C42759h.m134762p(0), function13, interfaceC3048aMo12172C, 3584);
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(694053656);
            m27640d(iIntValue, jM27653q, tabs, C42759h.m134762p(0), function13, interfaceC3048aMo12172C, 3584);
            interfaceC3048aMo12172C.mo12262r();
        }
        interfaceC3048aMo12172C.mo12271u(-1640175302);
        if (style.getHasDivier()) {
            m27644h(interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(style, tabs, modifier2, interfaceC53449i12, function12, i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m27639c(@NotNull AbstractC40124b style, @NotNull List<EGDSTab> tabs, int i14, Modifier modifier, float f14, @NotNull Function1<? super Integer, Unit> onSelectedTab, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(onSelectedTab, "onSelectedTab");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-720171993);
        Modifier modifier2 = (i16 & 8) != 0 ? Modifier.INSTANCE : modifier;
        float fM134762p = (i16 & 16) != 0 ? C42759h.m134762p(0) : f14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-720171993, i15, -1, "com.expediagroup.egds.components.core.composables.tabs.EGDSTabs (EGDSTabs.kt:107)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(modifier2, "EGDSTab");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        long jM27653q = m27653q(style, interfaceC3048aMo12172C, i15 & 14);
        if (style.getIsCentered()) {
            interfaceC3048aMo12172C.mo12271u(695254689);
            int i17 = i15 >> 3;
            m27637a(i14, jM27653q, tabs, fM134762p, onSelectedTab, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 512 | (i17 & 7168) | (57344 & i17));
            interfaceC3048aMo12172C.mo12262r();
        } else if (style.getIsNaturalWidth()) {
            interfaceC3048aMo12172C.mo12271u(695390562);
            int i18 = i15 >> 3;
            m27641e(i14, jM27653q, tabs, fM134762p, onSelectedTab, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 512 | (i18 & 7168) | (57344 & i18));
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(695499620);
            int i19 = i15 >> 3;
            m27640d(i14, jM27653q, tabs, fM134762p, onSelectedTab, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 512 | (i19 & 7168) | (57344 & i19));
            interfaceC3048aMo12172C.mo12262r();
        }
        interfaceC3048aMo12172C.mo12271u(-1640129030);
        if (style.getHasDivier()) {
            m27644h(interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(style, tabs, i14, modifier2, fM134762p, onSelectedTab, i15, i16));
        }
    }

    /* renamed from: d */
    public static final void m27640d(int i14, long j14, List<EGDSTab> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2008722270);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2008722270, i15, -1, "com.expediagroup.egds.components.core.composables.tabs.EqualTabs (EGDSTabs.kt:209)");
        }
        int i16 = i15 << 3;
        C6303d.m27627b(i14, C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "FixedTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241308e(-707613256, true, new h(i14), interfaceC3048aMo12172C, 54), C6301b.f32714a.m27617b(), C76975c.m241308e(-1681638472, true, new i(list, function1, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 14352384 | (i16 & 896) | (i16 & 57344), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(i14, j14, list, f14, function1, i15));
        }
    }

    /* renamed from: e */
    public static final void m27641e(int i14, long j14, List<EGDSTab> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(248673485);
        if (C3049b.m12463J()) {
            C3049b.m12472S(248673485, i15, -1, "com.expediagroup.egds.components.core.composables.tabs.NaturalTabs (EGDSTabs.kt:175)");
        }
        int i16 = i15 << 3;
        C2803r3.m11145a(i14, C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "NaturalTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241308e(1673724909, true, new k(i14), interfaceC3048aMo12172C, 54), C6301b.f32714a.m27616a(), C76975c.m241308e(-439217683, true, new l(list, function1, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 14352384 | (i16 & 896) | (i16 & 57344), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(i14, j14, list, f14, function1, i15));
        }
    }

    /* renamed from: f */
    public static final void m27642f(TabPosition tabPosition, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float fM48462s6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1176617531);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tabPosition) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1176617531, i15, -1, "com.expediagroup.egds.components.core.composables.tabs.TabIndicator (EGDSTabs.kt:247)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048aMo12172C, i16)));
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-697282418);
                fM48462s6 = c18518c.m48494w6(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-697197168);
                fM48462s6 = c18518c.m48462s6(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            }
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(modifierM12843a, fM48462s6, 0.0f, 2, null), m27656t(interfaceC3048aMo12172C, 0), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(tabPosition, z14, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m27643g(boolean r21, java.lang.String r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.p019ui.Modifier r24, boolean r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bb3.C6305f.m27643g(boolean, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final void m27644h(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2121893636);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2121893636, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.TabsDivider (EGDSTabs.kt:335)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "hasDivider"), m27655s(interfaceC3048aMo12172C, 0), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(i14));
        }
    }

    /* renamed from: p */
    public static final List<EGDSTab> m27652p(int i14) {
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        while (i15 < i14) {
            i15++;
            arrayList.add(new EGDSTab("Tab label " + i15, false, 2, null));
        }
        return arrayList;
    }

    /* renamed from: q */
    public static final long m27653q(@NotNull AbstractC40124b style, InterfaceC3048a interfaceC3048a, int i14) {
        long value;
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12271u(-1867714385);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1867714385, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.tabsBackgroundColor (EGDSTabs.kt:310)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        if (colorM13116j != null) {
            value = colorM13116j.getValue();
        } else if (style.getIsPrimary()) {
            interfaceC3048a.mo12271u(-2020411689);
            value = C18516a.f60310a.m47991vo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-2020344171);
            value = C18516a.f60310a.m48017wo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    /* renamed from: r */
    public static final long m27654r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-7752333);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-7752333, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.tabsDefaultTextColor (EGDSTabs.kt:324)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM48043xo = colorM13116j == null ? C18516a.f60310a.m48043xo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM48043xo;
    }

    /* renamed from: s */
    public static final long m27655s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-734625154);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-734625154, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.tabsDividerColor (EGDSTabs.kt:332)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM47965uo = colorM13116j == null ? C18516a.f60310a.m47965uo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47965uo;
    }

    /* renamed from: t */
    public static final long m27656t(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1625966361);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1625966361, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.tabsSelectedIndicatorColor (EGDSTabs.kt:328)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM48069yo = colorM13116j == null ? C18516a.f60310a.m48069yo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM48069yo;
    }

    /* renamed from: u */
    public static final long m27657u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1417897637);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1417897637, i14, -1, "com.expediagroup.egds.components.core.composables.tabs.tabsSelectedTextColor (EGDSTabs.kt:320)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM48095zo = colorM13116j == null ? C18516a.f60310a.m48095zo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM48095zo;
    }

    /* compiled from: EGDSTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bb3.f$d */
    public static final class d extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final d f32803d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m27659a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m27659a(int i14) {
        }
    }
}

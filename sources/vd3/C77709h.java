package vd3;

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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C72522f;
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
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;

/* compiled from: EGDSTeamTabsText.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aU\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aL\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001aL\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001aL\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001am\u0010'\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0#2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00192\b\b\u0002\u0010&\u001a\u00020\u0019H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\u000fH\u0001¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u000fH\u0001¢\u0006\u0004\b-\u0010,\u001a\u000f\u0010.\u001a\u00020\u000fH\u0001¢\u0006\u0004\b.\u0010,\u001a\u000f\u0010/\u001a\u00020\u000fH\u0001¢\u0006\u0004\b/\u0010,\u001a\u000f\u00100\u001a\u00020\u000bH\u0003¢\u0006\u0004\b0\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00062"}, m122960d2 = {"Lvd3/g;", "style", "", "Lvd3/f;", "tabs", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "", "selectedTabIndex", "Lkotlin/Function1;", "", "onSelectedTab", "b", "(Lvd3/g;Ljava/util/List;Landroidx/compose/ui/Modifier;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "Ll2/h;", "edgePadding", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IJLjava/util/List;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/material/p3;", "tabPosition", "", "isNaturalWidth", "e", "(Landroidx/compose/material/p3;ZLandroidx/compose/runtime/a;I)V", "isNatural", "", "primaryText", "secondaryText", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "accessibilitySubLabel", "Lkotlin/Function0;", "onClick", "enabled", "selected", PhoneLaunchActivity.TAG, "(ZLjava/lang/String;Ln0/i1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "n", "(Lvd3/g;Landroidx/compose/runtime/a;I)J", "r", "(Landroidx/compose/runtime/a;I)J", "o", "q", "p", "g", "(Landroidx/compose/runtime/a;I)V", "flights-shopping_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vd3.h */
/* loaded from: classes8.dex */
public final class C77709h {

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lvd3/c;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: vd3.h$a */
    public static final class a extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f316990d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(3);
            this.f316990d = i14;
        }

        /* renamed from: a */
        public final void m243761a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(895833931, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CenteredTabs.<anonymous>.<anonymous> (EGDSTeamTabsText.kt:85)");
            }
            Modifier modifierM243769a = C77711j.f317065a.m243769a(Modifier.INSTANCE, tabPositions.get(this.f316990d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM243769a, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48494w6(interfaceC3048a, i15), 0.0f, 2, null), C77709h.m243759q(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m243761a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: vd3.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTabsText> f316991d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f316992e;

        /* renamed from: f */
        public final /* synthetic */ int f316993f;

        /* compiled from: EGDSTeamTabsText.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: vd3.h$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f316994d;

            /* renamed from: e */
            public final /* synthetic */ int f316995e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f316994d = function1;
                this.f316995e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f316994d.invoke(Integer.valueOf(this.f316995e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTabsText> list, Function1<? super Integer, Unit> function1, int i14) {
            super(2);
            this.f316991d = list;
            this.f316992e = function1;
            this.f316993f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 11) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1643570506, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CenteredTabs.<anonymous>.<anonymous> (EGDSTeamTabsText.kt:98)");
            }
            List<EGDSTabsText> list = this.f316991d;
            Function1<Integer, Unit> function1 = this.f316992e;
            int i15 = this.f316993f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTabsText eGDSTabsText = (EGDSTabsText) obj;
                String primaryText = eGDSTabsText.getPrimaryText();
                InterfaceC53449i1<String> interfaceC53449i1M243738e = eGDSTabsText.m243738e();
                String primaryAccessibilityText = eGDSTabsText.getPrimaryAccessibilityText();
                String secondaryAccessibilityText = eGDSTabsText.getSecondaryAccessibilityText();
                interfaceC3048a2.mo12271u(-576302795);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a2.mo12262r();
                C77709h.m243748f(true, primaryText, interfaceC53449i1M243738e, primaryAccessibilityText, secondaryAccessibilityText, function0, null, eGDSTabsText.getEnabled(), i15 == i16, interfaceC3048a2, 6, 64);
                interfaceC3048a2 = interfaceC3048a;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f316996d;

        /* renamed from: e */
        public final /* synthetic */ long f316997e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTabsText> f316998f;

        /* renamed from: g */
        public final /* synthetic */ float f316999g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f317000h;

        /* renamed from: i */
        public final /* synthetic */ int f317001i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, long j14, List<EGDSTabsText> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f316996d = i14;
            this.f316997e = j14;
            this.f316998f = list;
            this.f316999g = f14;
            this.f317000h = function1;
            this.f317001i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243743a(this.f316996d, this.f316997e, this.f316998f, this.f316999g, this.f317000h, interfaceC3048a, C53512x1.m167679a(this.f317001i | 1));
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77708g f317003d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSTabsText> f317004e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f317005f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Integer> f317006g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f317007h;

        /* renamed from: i */
        public final /* synthetic */ int f317008i;

        /* renamed from: j */
        public final /* synthetic */ int f317009j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(AbstractC77708g abstractC77708g, List<EGDSTabsText> list, Modifier modifier, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1, int i14, int i15) {
            super(2);
            this.f317003d = abstractC77708g;
            this.f317004e = list;
            this.f317005f = modifier;
            this.f317006g = interfaceC53449i1;
            this.f317007h = function1;
            this.f317008i = i14;
            this.f317009j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243744b(this.f317003d, this.f317004e, this.f317005f, this.f317006g, this.f317007h, interfaceC3048a, C53512x1.m167679a(this.f317008i | 1), this.f317009j);
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: vd3.h$f */
    public static final class f extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f317010d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f317011e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f317010d = interfaceC53449i1;
            this.f317011e = function1;
        }

        /* renamed from: a */
        public final void m243763a(int i14) {
            this.f317010d.setValue(Integer.valueOf(i14));
            this.f317011e.invoke(Integer.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m243763a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lvd3/c;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: vd3.h$g */
    public static final class g extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f317012d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i14) {
            super(3);
            this.f317012d = i14;
        }

        /* renamed from: a */
        public final void m243764a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1679571386, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.EqualTabs.<anonymous> (EGDSTeamTabsText.kt:167)");
            }
            Modifier modifierM243769a = C77711j.f317065a.m243769a(Modifier.INSTANCE, tabPositions.get(this.f317012d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM243769a, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48462s6(interfaceC3048a, i15), 0.0f, 2, null), C77709h.m243759q(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m243764a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: vd3.h$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTabsText> f317013d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f317014e;

        /* renamed from: f */
        public final /* synthetic */ int f317015f;

        /* compiled from: EGDSTeamTabsText.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: vd3.h$h$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f317016d;

            /* renamed from: e */
            public final /* synthetic */ int f317017e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f317016d = function1;
                this.f317017e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f317016d.invoke(Integer.valueOf(this.f317017e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(List<EGDSTabsText> list, Function1<? super Integer, Unit> function1, int i14) {
            super(2);
            this.f317013d = list;
            this.f317014e = function1;
            this.f317015f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 11) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1450486714, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.EqualTabs.<anonymous> (EGDSTeamTabsText.kt:180)");
            }
            List<EGDSTabsText> list = this.f317013d;
            Function1<Integer, Unit> function1 = this.f317014e;
            int i15 = this.f317015f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTabsText eGDSTabsText = (EGDSTabsText) obj;
                String primaryText = eGDSTabsText.getPrimaryText();
                InterfaceC53449i1<String> interfaceC53449i1M243738e = eGDSTabsText.m243738e();
                String primaryAccessibilityText = eGDSTabsText.getPrimaryAccessibilityText();
                String secondaryAccessibilityText = eGDSTabsText.getSecondaryAccessibilityText();
                interfaceC3048a2.mo12271u(-551021174);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a2.mo12262r();
                C77709h.m243748f(false, primaryText, interfaceC53449i1M243738e, primaryAccessibilityText, secondaryAccessibilityText, function0, null, eGDSTabsText.getEnabled(), i15 == i16, interfaceC3048a2, 6, 64);
                interfaceC3048a2 = interfaceC3048a;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f317018d;

        /* renamed from: e */
        public final /* synthetic */ long f317019e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTabsText> f317020f;

        /* renamed from: g */
        public final /* synthetic */ float f317021g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f317022h;

        /* renamed from: i */
        public final /* synthetic */ int f317023i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(int i14, long j14, List<EGDSTabsText> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f317018d = i14;
            this.f317019e = j14;
            this.f317020f = list;
            this.f317021g = f14;
            this.f317022h = function1;
            this.f317023i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243745c(this.f317018d, this.f317019e, this.f317020f, this.f317021g, this.f317022h, interfaceC3048a, C53512x1.m167679a(this.f317023i | 1));
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Landroidx/compose/material/p3;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: vd3.h$j */
    public static final class j extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f317024d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i14) {
            super(3);
            this.f317024d = i14;
        }

        /* renamed from: a */
        public final void m243765a(@NotNull List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-239989381, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.NaturalTabs.<anonymous> (EGDSTeamTabsText.kt:130)");
            }
            C77709h.m243747e(tabPositions.get(this.f317024d), true, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m243765a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: vd3.h$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTabsText> f317025d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f317026e;

        /* renamed from: f */
        public final /* synthetic */ int f317027f;

        /* compiled from: EGDSTeamTabsText.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: vd3.h$k$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f317028d;

            /* renamed from: e */
            public final /* synthetic */ int f317029e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f317028d = function1;
                this.f317029e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f317028d.invoke(Integer.valueOf(this.f317029e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(List<EGDSTabsText> list, Function1<? super Integer, Unit> function1, int i14) {
            super(2);
            this.f317025d = list;
            this.f317026e = function1;
            this.f317027f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 11) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1695081605, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.NaturalTabs.<anonymous> (EGDSTeamTabsText.kt:136)");
            }
            List<EGDSTabsText> list = this.f317025d;
            Function1<Integer, Unit> function1 = this.f317026e;
            int i15 = this.f317027f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTabsText eGDSTabsText = (EGDSTabsText) obj;
                String primaryText = eGDSTabsText.getPrimaryText();
                InterfaceC53449i1<String> interfaceC53449i1M243738e = eGDSTabsText.m243738e();
                String primaryAccessibilityText = eGDSTabsText.getPrimaryAccessibilityText();
                String secondaryAccessibilityText = eGDSTabsText.getSecondaryAccessibilityText();
                interfaceC3048a2.mo12271u(602673983);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a2.mo12262r();
                C77709h.m243748f(true, primaryText, interfaceC53449i1M243738e, primaryAccessibilityText, secondaryAccessibilityText, function0, null, eGDSTabsText.getEnabled(), i15 == i16, interfaceC3048a2, 6, 64);
                interfaceC3048a2 = interfaceC3048a;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f317030d;

        /* renamed from: e */
        public final /* synthetic */ long f317031e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTabsText> f317032f;

        /* renamed from: g */
        public final /* synthetic */ float f317033g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f317034h;

        /* renamed from: i */
        public final /* synthetic */ int f317035i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(int i14, long j14, List<EGDSTabsText> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f317030d = i14;
            this.f317031e = j14;
            this.f317032f = list;
            this.f317033g = f14;
            this.f317034h = function1;
            this.f317035i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243746d(this.f317030d, this.f317031e, this.f317032f, this.f317033g, this.f317034h, interfaceC3048a, C53512x1.m167679a(this.f317035i | 1));
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f317036d;

        /* renamed from: e */
        public final /* synthetic */ boolean f317037e;

        /* renamed from: f */
        public final /* synthetic */ int f317038f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(TabPosition tabPosition, boolean z14, int i14) {
            super(2);
            this.f317036d = tabPosition;
            this.f317037e = z14;
            this.f317038f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243747e(this.f317036d, this.f317037e, interfaceC3048a, C53512x1.m167679a(this.f317038f | 1));
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: vd3.h$n */
    public static final class n extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f317039d;

        /* renamed from: e */
        public final /* synthetic */ boolean f317040e;

        /* renamed from: f */
        public final /* synthetic */ String f317041f;

        /* renamed from: g */
        public final /* synthetic */ String f317042g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f317043h;

        /* renamed from: i */
        public final /* synthetic */ String f317044i;

        /* compiled from: EGDSTeamTabsText.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: vd3.h$n$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f317045d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f317045d = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String str = this.f317045d;
                if (str != null) {
                    C77035t.m241632d0(semantics, str);
                }
            }
        }

        /* compiled from: EGDSTeamTabsText.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: vd3.h$n$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f317046d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f317046d = str;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String str = this.f317046d;
                if (str != null) {
                    C77035t.m241632d0(semantics, str);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z14, boolean z15, String str, String str2, InterfaceC53449i1<String> interfaceC53449i1, String str3) {
            super(3);
            this.f317039d = z14;
            this.f317040e = z15;
            this.f317041f = str;
            this.f317042g = str2;
            this.f317043h = interfaceC53449i1;
            this.f317044i = str3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2039q Tab, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48470t6;
            long jM243757o;
            boolean z14;
            long jM243757o2;
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1258623973, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.TabItem.<anonymous> (EGDSTeamTabsText.kt:245)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48454r6 = c18518c.m48454r6(interfaceC3048a, i15);
            if (this.f317039d) {
                interfaceC3048a.mo12271u(757162082);
                fM48470t6 = c18518c.m48502x6(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(757258244);
                fM48470t6 = c18518c.m48470t6(interfaceC3048a, i15);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7349l = C1998d1.m7349l(companion, fM48470t6, fM48454r6);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            boolean z15 = this.f317040e;
            String str = this.f317041f;
            String str2 = this.f317042g;
            InterfaceC53449i1<String> interfaceC53449i1 = this.f317043h;
            String str3 = this.f317044i;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (z15) {
                interfaceC3048a.mo12271u(-164793441);
                jM243757o = C77709h.m243760r(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-164725024);
                jM243757o = C77709h.m243757o(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            C72522f c72522f = C72522f.f292892a;
            int i16 = C72522f.f292893b;
            TextStyle textStyleM228459J0 = c72522f.m228459J0(interfaceC3048a, i16);
            C33519j.Companion companion3 = C33519j.INSTANCE;
            int iM99525a = companion3.m99525a();
            interfaceC3048a.mo12271u(548883227);
            boolean zMo12268t = interfaceC3048a.mo12268t(str);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(str);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2711a4.m10603b(str2, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), jM243757o, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99525a), 0L, 0, false, 0, 0, null, textStyleM228459J0, interfaceC3048a, 0, 0, 65016);
            String value = interfaceC53449i1.getValue();
            if (z15) {
                interfaceC3048a.mo12271u(-164227009);
                z14 = false;
                jM243757o2 = C77709h.m243760r(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                z14 = false;
                interfaceC3048a.mo12271u(-164158592);
                jM243757o2 = C77709h.m243757o(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            TextStyle textStyleM228457I0 = c72522f.m228457I0(interfaceC3048a, i16);
            int iM99525a2 = companion3.m99525a();
            interfaceC3048a.mo12271u(548901649);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(str3);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(str3);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2711a4.m10603b(value, C77028m.m241498f(companion, z14, (Function1) objMo12199O2, 1, null), jM243757o2, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99525a2), 0L, 0, false, 0, 0, null, textStyleM228457I0, interfaceC3048a, 0, 0, 65016);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f317047d;

        /* renamed from: e */
        public final /* synthetic */ String f317048e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f317049f;

        /* renamed from: g */
        public final /* synthetic */ String f317050g;

        /* renamed from: h */
        public final /* synthetic */ String f317051h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f317052i;

        /* renamed from: j */
        public final /* synthetic */ Modifier f317053j;

        /* renamed from: k */
        public final /* synthetic */ boolean f317054k;

        /* renamed from: l */
        public final /* synthetic */ boolean f317055l;

        /* renamed from: m */
        public final /* synthetic */ int f317056m;

        /* renamed from: n */
        public final /* synthetic */ int f317057n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z14, String str, InterfaceC53449i1<String> interfaceC53449i1, String str2, String str3, Function0<Unit> function0, Modifier modifier, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f317047d = z14;
            this.f317048e = str;
            this.f317049f = interfaceC53449i1;
            this.f317050g = str2;
            this.f317051h = str3;
            this.f317052i = function0;
            this.f317053j = modifier;
            this.f317054k = z15;
            this.f317055l = z16;
            this.f317056m = i14;
            this.f317057n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243748f(this.f317047d, this.f317048e, this.f317049f, this.f317050g, this.f317051h, this.f317052i, this.f317053j, this.f317054k, this.f317055l, interfaceC3048a, C53512x1.m167679a(this.f317056m | 1), this.f317057n);
        }
    }

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f317058d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i14) {
            super(2);
            this.f317058d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77709h.m243749g(interfaceC3048a, C53512x1.m167679a(this.f317058d | 1));
        }
    }

    /* renamed from: a */
    public static final void m243743a(int i14, long j14, List<EGDSTabsText> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-703472748);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-703472748, i15, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.CenteredTabs (EGDSTeamTabsText.kt:73)");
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
        C77705d.m243723a(i14, C2043r1.m7576k(C3519q2.m15206a(companion, "CenteredTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241308e(895833931, true, new a(i14), interfaceC3048aMo12172C, 54), C76975c.m241308e(1643570506, true, new b(list, function1, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1769472 | (i16 & 896) | (i16 & 57344), 8);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(i14, j14, list, f14, function1, i15));
        }
    }

    /* renamed from: b */
    public static final void m243744b(@NotNull AbstractC77708g style, @NotNull List<EGDSTabsText> tabs, Modifier modifier, InterfaceC53449i1<Integer> interfaceC53449i1, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC53449i1<Integer> interfaceC53449i12;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1519766986);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i15 & 8) != 0) {
            interfaceC3048aMo12172C.mo12271u(1832335580);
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
        Function1<? super Integer, Unit> function12 = (i15 & 16) != 0 ? d.f317002d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1519766986, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.EGDSTeamTabsText (EGDSTeamTabsText.kt:46)");
        }
        interfaceC3048aMo12172C.mo12271u(1832339456);
        boolean z14 = true;
        boolean z15 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(interfaceC53449i12)) || (i14 & 3072) == 2048;
        if ((((57344 & i14) ^ 24576) <= 16384 || !interfaceC3048aMo12172C.mo12268t(function12)) && (i14 & 24576) != 16384) {
            z14 = false;
        }
        boolean z16 = z15 | z14;
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new f(interfaceC53449i12, function12);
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
        long jM243756n = m243756n(style, interfaceC3048aMo12172C, i14 & 14);
        int iIntValue = interfaceC53449i12.getValue().intValue();
        if (style.getIsCentered()) {
            interfaceC3048aMo12172C.mo12271u(1457477075);
            m243743a(iIntValue, jM243756n, tabs, C42759h.m134762p(0), function13, interfaceC3048aMo12172C, 3584);
            interfaceC3048aMo12172C.mo12262r();
        } else if (style.getIsNaturalWidth()) {
            interfaceC3048aMo12172C.mo12271u(1457624852);
            m243746d(iIntValue, jM243756n, tabs, C42759h.m134762p(0), function13, interfaceC3048aMo12172C, 3584);
            interfaceC3048aMo12172C.mo12262r();
        } else {
            interfaceC3048aMo12172C.mo12271u(1457745814);
            m243745c(iIntValue, jM243756n, tabs, C42759h.m134762p(0), function13, interfaceC3048aMo12172C, 3584);
            interfaceC3048aMo12172C.mo12262r();
        }
        interfaceC3048aMo12172C.mo12271u(1709595900);
        if (style.getHasDivier()) {
            m243749g(interfaceC3048aMo12172C, 0);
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
    public static final void m243745c(int i14, long j14, List<EGDSTabsText> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1100296400);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1100296400, i15, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.EqualTabs (EGDSTeamTabsText.kt:160)");
        }
        int i16 = i15 << 3;
        C77705d.m243724b(i14, C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "FixedTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241308e(-1679571386, true, new g(i14), interfaceC3048aMo12172C, 54), C77703b.f316904a.m243719b(), C76975c.m241308e(-1450486714, true, new h(list, function1, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 14352384 | (i16 & 896) | (i16 & 57344), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(i14, j14, list, f14, function1, i15));
        }
    }

    /* renamed from: d */
    public static final void m243746d(int i14, long j14, List<EGDSTabsText> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-340468133);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-340468133, i15, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.NaturalTabs (EGDSTeamTabsText.kt:123)");
        }
        int i16 = i15 << 3;
        C2803r3.m11145a(i14, C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "NaturalTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241308e(-239989381, true, new j(i14), interfaceC3048aMo12172C, 54), C77703b.f316904a.m243718a(), C76975c.m241308e(-1695081605, true, new k(list, function1, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 14352384 | (i16 & 896) | (i16 & 57344), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(i14, j14, list, f14, function1, i15));
        }
    }

    /* renamed from: e */
    public static final void m243747e(TabPosition tabPosition, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float fM48462s6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1330430125);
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
                C3049b.m12472S(-1330430125, i15, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.TabIndicator (EGDSTeamTabsText.kt:201)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048aMo12172C, i16)));
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1510045130);
                fM48462s6 = c18518c.m48494w6(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1509959880);
                fM48462s6 = c18518c.m48462s6(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            }
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(modifierM12843a, fM48462s6, 0.0f, 2, null), m243759q(interfaceC3048aMo12172C, 0), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(tabPosition, z14, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243748f(boolean r25, java.lang.String r26, kotlin.InterfaceC53449i1<java.lang.String> r27, java.lang.String r28, java.lang.String r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.p019ui.Modifier r31, boolean r32, boolean r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vd3.C77709h.m243748f(boolean, java.lang.String, n0.i1, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final void m243749g(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1646689170);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1646689170, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.TabsDivider (EGDSTeamTabsText.kt:321)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "hasDivider"), m243758p(interfaceC3048aMo12172C, 0), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(i14));
        }
    }

    /* renamed from: n */
    public static final long m243756n(@NotNull AbstractC77708g style, InterfaceC3048a interfaceC3048a, int i14) {
        long value;
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12271u(-1895916976);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1895916976, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.tabsBackgroundColor (EGDSTeamTabsText.kt:296)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        if (colorM13116j != null) {
            value = colorM13116j.getValue();
        } else if (style.getIsPrimary()) {
            interfaceC3048a.mo12271u(-1236459921);
            value = C18516a.f60310a.m47991vo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1236392403);
            value = C18516a.f60310a.m48017wo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }

    /* renamed from: o */
    public static final long m243757o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1308750591);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1308750591, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.tabsDefaultTextColor (EGDSTeamTabsText.kt:310)");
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

    /* renamed from: p */
    public static final long m243758p(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1637406452);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1637406452, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.tabsDividerColor (EGDSTeamTabsText.kt:318)");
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

    /* renamed from: q */
    public static final long m243759q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(105745575);
        if (C3049b.m12463J()) {
            C3049b.m12472S(105745575, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.tabsSelectedIndicatorColor (EGDSTeamTabsText.kt:314)");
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

    /* renamed from: r */
    public static final long m243760r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(581158963);
        if (C3049b.m12463J()) {
            C3049b.m12472S(581158963, i14, -1, "com.expediagroup.egds.components.flights_shopping.composables.tabsText.tabsSelectedTextColor (EGDSTeamTabsText.kt:306)");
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

    /* compiled from: EGDSTeamTabsText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vd3.h$d */
    public static final class d extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final d f317002d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m243762a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m243762a(int i14) {
        }
    }
}

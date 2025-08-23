package ae3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.selection.C2319a;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.C2809s0;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import be3.EGDSTeamTabWithIconAndTextItem;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.landing_optimization.C18499R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd3.AbstractC40124b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42753b;
import p396l2.C42759h;
import p658v0.C76975c;
import p724x1.TextStyle;
import pc3.EnumC59867a;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamTabsIconAndText.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a_\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0012\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aO\u0010\u0014\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0013\u001aO\u0010\u0015\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aS\u0010$\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0 2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001a\u0010&\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u0000H\u0001ø\u0001\u0001¢\u0006\u0004\b&\u0010'\u001a\u0012\u0010(\u001a\u00020\u0010H\u0001ø\u0001\u0001¢\u0006\u0004\b(\u0010)\u001a\u0012\u0010*\u001a\u00020\u0010H\u0001ø\u0001\u0001¢\u0006\u0004\b*\u0010)\u001a\u0012\u0010+\u001a\u00020\u0010H\u0001ø\u0001\u0001¢\u0006\u0004\b+\u0010)\u001a\u0012\u0010,\u001a\u00020\u0010H\u0001ø\u0001\u0001¢\u0006\u0004\b,\u0010)\u001a\u0012\u0010-\u001a\u00020\u0010H\u0001ø\u0001\u0001¢\u0006\u0004\b-\u0010)\u001a\u000f\u0010.\u001a\u00020\fH\u0003¢\u0006\u0004\b.\u0010/\u001a\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00102\u001a~\u00109\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u00103\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\u00072)\b\u0002\u00108\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002040\u0002¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0 H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b9\u0010:\u001a\u008e\u0001\u0010<\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u00103\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\u00072)\b\u0002\u00108\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002040\u0002¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0 2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0 H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b<\u0010=\"\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006B"}, m122960d2 = {"Lkd3/b;", "style", "", "Lbe3/a;", "tabs", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "edgePadding", "", "selectedTabIndex", "Lkotlin/Function1;", "", "onSelectedTab", "d", "(Lkd3/b;Ljava/util/List;Landroidx/compose/ui/Modifier;FILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IJLjava/util/List;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "e", "Landroidx/compose/material/p3;", "tabPosition", "", "isNaturalWidth", "g", "(Landroidx/compose/material/p3;ZLandroidx/compose/runtime/a;I)V", "isNatural", "", TextNodeElement.JSON_PROPERTY_TEXT, "resource", "Lkotlin/Function0;", "onClick", "enabled", "selected", "h", "(ZLjava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "t", "(Lkd3/b;Landroidx/compose/runtime/a;I)J", "x", "(Landroidx/compose/runtime/a;I)J", "u", "s", "w", Defaults.ABLY_VERSION_PARAM, "i", "(Landroidx/compose/runtime/a;I)V", "size", "r", "(I)Ljava/util/List;", "contentColor", "Lae3/b;", "Lkotlin/ParameterName;", "name", "tabPositions", "indicator", "b", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", TabsElement.JSON_PROPERTY_DIVIDER, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lv/i;", "", "Lv/i;", "ScrollableTabRowScrollSpec", "landing-optimization_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae3.c */
/* loaded from: classes8.dex */
public final class C0748c {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC76910i<Float> f3658a = C76914j.m240974n(Constants.SWIPE_THRESHOLD_VELOCITY, 0, C76927m0.m241042d(), 2, null);

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lae3/b;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ae3.c$a */
    public static final class a extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3659d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(3);
            this.f3659d = i14;
        }

        /* renamed from: a */
        public final void m2443a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1694727408, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.CenteredTabs.<anonymous>.<anonymous> (EGDSTeamTabsIconAndText.kt:128)");
            }
            Modifier modifierM2457a = C0750e.f3802a.m2457a(Modifier.INSTANCE, tabPositions.get(this.f3659d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7574i(modifierM2457a, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), C0748c.m2441w(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m2443a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3660d;

        /* renamed from: e */
        public final /* synthetic */ int f3661e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f3662f;

        /* renamed from: g */
        public final /* synthetic */ int f3663g;

        /* compiled from: EGDSTeamTabsIconAndText.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ae3.c$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f3664d;

            /* renamed from: e */
            public final /* synthetic */ int f3665e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f3664d = function1;
                this.f3665e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f3664d.invoke(Integer.valueOf(this.f3665e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSTeamTabWithIconAndTextItem> list, int i14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f3660d = list;
            this.f3661e = i14;
            this.f3662f = function1;
            this.f3663g = i15;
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
                C3049b.m12472S(-402065009, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.CenteredTabs.<anonymous>.<anonymous> (EGDSTeamTabsIconAndText.kt:140)");
            }
            List<EGDSTeamTabWithIconAndTextItem> list = this.f3660d;
            int i15 = this.f3661e;
            Function1<Integer, Unit> function1 = this.f3662f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTeamTabWithIconAndTextItem eGDSTeamTabWithIconAndTextItem = (EGDSTeamTabWithIconAndTextItem) obj;
                String text = eGDSTeamTabWithIconAndTextItem.getText();
                int iconResource = eGDSTeamTabWithIconAndTextItem.getIconResource();
                boolean enabled = eGDSTeamTabWithIconAndTextItem.getEnabled();
                boolean z14 = i15 == i16;
                Modifier modifier = eGDSTeamTabWithIconAndTextItem.getModifier();
                Object objValueOf = Integer.valueOf(i16);
                interfaceC3048a.mo12197N(511388516);
                boolean zMo12268t = interfaceC3048a.mo12268t(objValueOf) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12221Z();
                C0748c.m2426h(true, text, iconResource, (Function0) objMo12199O, modifier, enabled, z14, interfaceC3048a, 6, 0);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3666d;

        /* renamed from: e */
        public final /* synthetic */ long f3667e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3668f;

        /* renamed from: g */
        public final /* synthetic */ float f3669g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f3670h;

        /* renamed from: i */
        public final /* synthetic */ int f3671i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, long j14, List<EGDSTeamTabWithIconAndTextItem> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f3666d = i14;
            this.f3667e = j14;
            this.f3668f = list;
            this.f3669g = f14;
            this.f3670h = function1;
            this.f3671i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2419a(this.f3666d, this.f3667e, this.f3668f, this.f3669g, this.f3670h, interfaceC3048a, C53512x1.m167679a(this.f3671i | 1));
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$d */
    public static final class d extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3672d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14) {
            super(3);
            this.f3672d = i14;
        }

        /* renamed from: a */
        public final void m2444a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1659976789, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamScrollableTabRow.<anonymous> (EGDSTeamTabsIconAndText.kt:376)");
            }
            C2799q3.f15321a.m11122b(C0750e.f3802a.m2457a(Modifier.INSTANCE, tabPositions.get(this.f3672d)), 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m2444a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.c$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f3673d;

        /* renamed from: e */
        public final /* synthetic */ float f3674e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3675f;

        /* renamed from: g */
        public final /* synthetic */ int f3676g;

        /* renamed from: h */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3677h;

        /* renamed from: i */
        public final /* synthetic */ int f3678i;

        /* compiled from: EGDSTeamTabsIconAndText.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ae3.c$e$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ float f3679d;

            /* renamed from: e */
            public final /* synthetic */ float f3680e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3681f;

            /* renamed from: g */
            public final /* synthetic */ C0749d f3682g;

            /* renamed from: h */
            public final /* synthetic */ int f3683h;

            /* renamed from: i */
            public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3684i;

            /* renamed from: j */
            public final /* synthetic */ int f3685j;

            /* compiled from: EGDSTeamTabsIconAndText.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ae3.c$e$a$a, reason: collision with other inner class name */
            public static final class C89039a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ int f3686d;

                /* renamed from: e */
                public final /* synthetic */ List<AbstractC3298c1> f3687e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC3328m1 f3688f;

                /* renamed from: g */
                public final /* synthetic */ C0749d f3689g;

                /* renamed from: h */
                public final /* synthetic */ int f3690h;

                /* renamed from: i */
                public final /* synthetic */ long f3691i;

                /* renamed from: j */
                public final /* synthetic */ Ref.IntRef f3692j;

                /* renamed from: k */
                public final /* synthetic */ Ref.IntRef f3693k;

                /* renamed from: l */
                public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3694l;

                /* renamed from: m */
                public final /* synthetic */ int f3695m;

                /* compiled from: EGDSTeamTabsIconAndText.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
                /* renamed from: ae3.c$e$a$a$a, reason: collision with other inner class name */
                public static final class C89040a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3696d;

                    /* renamed from: e */
                    public final /* synthetic */ List<CustomTabPosition> f3697e;

                    /* renamed from: f */
                    public final /* synthetic */ int f3698f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89040a(Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list, int i14) {
                        super(2);
                        this.f3696d = function3;
                        this.f3697e = list;
                        this.f3698f = i14;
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
                            C3049b.m12472S(624503561, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTeamTabsIconAndText.kt:430)");
                        }
                        this.f3696d.invoke(this.f3697e, interfaceC3048a, Integer.valueOf(((this.f3698f >> 12) & 112) | 8));
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89039a(int i14, List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, C0749d c0749d, int i15, long j14, Ref.IntRef intRef, Ref.IntRef intRef2, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i16) {
                    super(1);
                    this.f3686d = i14;
                    this.f3687e = list;
                    this.f3688f = interfaceC3328m1;
                    this.f3689g = c0749d;
                    this.f3690h = i15;
                    this.f3691i = j14;
                    this.f3692j = intRef;
                    this.f3693k = intRef2;
                    this.f3694l = function3;
                    this.f3695m = i16;
                }

                /* renamed from: a */
                public final void m2446a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    ArrayList arrayList = new ArrayList();
                    int i14 = this.f3686d;
                    List<AbstractC3298c1> list = this.f3687e;
                    InterfaceC3328m1 interfaceC3328m1 = this.f3688f;
                    int i15 = i14;
                    for (AbstractC3298c1 abstractC3298c1 : list) {
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i15, 0, 0.0f, 4, null);
                        arrayList.add(new CustomTabPosition(interfaceC3328m1.mo6764w(i15), interfaceC3328m1.mo6764w(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), null));
                        i15 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f3688f.mo13950C0(EnumC0751f.f3806e, C0746a.f3643a.m2412c());
                    long j14 = this.f3691i;
                    Ref.IntRef intRef = this.f3692j;
                    Ref.IntRef intRef2 = this.f3693k;
                    for (InterfaceC3318j0 interfaceC3318j0 : listMo13950C0) {
                        int i16 = intRef.f160326d;
                        long j15 = j14;
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, i16, i16, 0, 0, 8, null));
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1Mo14089Y0, 0, intRef2.f160326d - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                        j14 = j15;
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f3688f.mo13950C0(EnumC0751f.f3807f, C76975c.m241306c(624503561, true, new C89040a(this.f3694l, arrayList, this.f3695m)));
                    Ref.IntRef intRef3 = this.f3692j;
                    Ref.IntRef intRef4 = this.f3693k;
                    Iterator<T> it = listMo13950C02.iterator();
                    while (it.hasNext()) {
                        AbstractC3298c1.a.m14006m(layout, ((InterfaceC3318j0) it.next()).mo14089Y0(C42753b.INSTANCE.m134736c(intRef3.f160326d, intRef4.f160326d)), 0, 0, 0.0f, 4, null);
                    }
                    this.f3689g.m2456c(this.f3688f, this.f3686d, arrayList, this.f3690h);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m2446a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(float f14, float f15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C0749d c0749d, int i14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i15) {
                super(2);
                this.f3679d = f14;
                this.f3680e = f15;
                this.f3681f = function2;
                this.f3682g = c0749d;
                this.f3683h = i14;
                this.f3684i = function3;
                this.f3685j = i15;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m2445a(@NotNull InterfaceC3328m1 SubcomposeLayout, long j14) {
                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                int iMo6757S0 = SubcomposeLayout.mo6757S0(this.f3679d);
                int iMo6757S02 = SubcomposeLayout.mo6757S0(this.f3680e);
                long jM134719d = C42753b.m134719d(j14, iMo6757S0, 0, 0, 0, 14, null);
                List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC0751f.f3805d, this.f3681f);
                ArrayList<AbstractC3298c1> arrayList = new ArrayList(C41064g.m123540y(listMo13950C0, 10));
                Iterator<T> it = listMo13950C0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(jM134719d));
                }
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.f160326d = iMo6757S02 * 2;
                Ref.IntRef intRef2 = new Ref.IntRef();
                for (AbstractC3298c1 abstractC3298c1 : arrayList) {
                    intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                    intRef2.f160326d = Math.max(intRef2.f160326d, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                }
                return InterfaceC3327m0.m14130T0(SubcomposeLayout, intRef.f160326d, intRef2.f160326d, null, new C89039a(iMo6757S02, arrayList, SubcomposeLayout, this.f3682g, this.f3683h, j14, intRef, intRef2, this.f3684i, this.f3685j), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m2445a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(float f14, float f15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i15) {
            super(2);
            this.f3673d = f14;
            this.f3674e = f15;
            this.f3675f = function2;
            this.f3676g = i14;
            this.f3677h = function3;
            this.f3678i = i15;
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
                C3049b.m12472S(-1425152478, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamScrollableTabRow.<anonymous> (EGDSTeamTabsIconAndText.kt:388)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12197N(773894976);
            interfaceC3048a.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            interfaceC3048a.mo12221Z();
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12197N(511388516);
            boolean zMo12268t = interfaceC3048a.mo12268t(scrollStateM6664c) | interfaceC3048a.mo12268t(coroutineScope);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C0749d(scrollStateM6664c, coroutineScope);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            C3322k1.m14099a(C3080h.m12844b(C2319a.m8685a(ScrollKt.m6663b(C2043r1.m7563G(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12805h(), false, 2, null), scrollStateM6664c, false, null, false, 14, null))), new a(this.f3673d, this.f3674e, this.f3675f, (C0749d) objMo12199O2, this.f3676g, this.f3677h, this.f3678i), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3699d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f3700e;

        /* renamed from: f */
        public final /* synthetic */ long f3701f;

        /* renamed from: g */
        public final /* synthetic */ long f3702g;

        /* renamed from: h */
        public final /* synthetic */ float f3703h;

        /* renamed from: i */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3704i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3705j;

        /* renamed from: k */
        public final /* synthetic */ int f3706k;

        /* renamed from: l */
        public final /* synthetic */ int f3707l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(int i14, Modifier modifier, long j14, long j15, float f14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i15, int i16) {
            super(2);
            this.f3699d = i14;
            this.f3700e = modifier;
            this.f3701f = j14;
            this.f3702g = j15;
            this.f3703h = f14;
            this.f3704i = function3;
            this.f3705j = function2;
            this.f3706k = i15;
            this.f3707l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2420b(this.f3699d, this.f3700e, this.f3701f, this.f3702g, this.f3703h, this.f3704i, this.f3705j, interfaceC3048a, C53512x1.m167679a(this.f3706k | 1), this.f3707l);
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$g */
    public static final class g extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3708d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i14) {
            super(3);
            this.f3708d = i14;
        }

        /* renamed from: a */
        public final void m2447a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(397401990, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamTabRow.<anonymous> (EGDSTeamTabsIconAndText.kt:453)");
            }
            C2799q3.f15321a.m11122b(C0750e.f3802a.m2457a(Modifier.INSTANCE, tabPositions.get(this.f3708d)), 0.0f, 0L, interfaceC3048a, C2799q3.f15325e << 9, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m2447a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.c$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f3709d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3710e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3711f;

        /* renamed from: g */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3712g;

        /* renamed from: h */
        public final /* synthetic */ int f3713h;

        /* compiled from: EGDSTeamTabsIconAndText.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ae3.c$h$a */
        public static final class a extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3714d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3715e;

            /* renamed from: f */
            public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3716f;

            /* renamed from: g */
            public final /* synthetic */ int f3717g;

            /* compiled from: EGDSTeamTabsIconAndText.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ae3.c$h$a$a, reason: collision with other inner class name */
            public static final class C89041a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<AbstractC3298c1> f3718d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3328m1 f3719e;

                /* renamed from: f */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3720f;

                /* renamed from: g */
                public final /* synthetic */ int f3721g;

                /* renamed from: h */
                public final /* synthetic */ int f3722h;

                /* renamed from: i */
                public final /* synthetic */ long f3723i;

                /* renamed from: j */
                public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3724j;

                /* renamed from: k */
                public final /* synthetic */ List<CustomTabPosition> f3725k;

                /* renamed from: l */
                public final /* synthetic */ int f3726l;

                /* renamed from: m */
                public final /* synthetic */ int f3727m;

                /* compiled from: EGDSTeamTabsIconAndText.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
                /* renamed from: ae3.c$h$a$a$a, reason: collision with other inner class name */
                public static final class C89042a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3728d;

                    /* renamed from: e */
                    public final /* synthetic */ List<CustomTabPosition> f3729e;

                    /* renamed from: f */
                    public final /* synthetic */ int f3730f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89042a(Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list, int i14) {
                        super(2);
                        this.f3728d = function3;
                        this.f3729e = list;
                        this.f3730f = i14;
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
                            C3049b.m12472S(-581623739, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTeamTabsIconAndText.kt:493)");
                        }
                        this.f3728d.invoke(this.f3729e, interfaceC3048a, Integer.valueOf(((this.f3730f >> 12) & 112) | 8));
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89041a(List<? extends AbstractC3298c1> list, InterfaceC3328m1 interfaceC3328m1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15, long j14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, List<CustomTabPosition> list2, int i16, int i17) {
                    super(1);
                    this.f3718d = list;
                    this.f3719e = interfaceC3328m1;
                    this.f3720f = function2;
                    this.f3721g = i14;
                    this.f3722h = i15;
                    this.f3723i = j14;
                    this.f3724j = function3;
                    this.f3725k = list2;
                    this.f3726l = i16;
                    this.f3727m = i17;
                }

                /* renamed from: a */
                public final void m2449a(@NotNull AbstractC3298c1.a layout) {
                    Intrinsics.checkNotNullParameter(layout, "$this$layout");
                    List<AbstractC3298c1> list = this.f3718d;
                    int i14 = this.f3721g;
                    int i15 = this.f3722h;
                    int i16 = 0;
                    for (Object obj : list) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            C41063f.m123537x();
                        }
                        AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i16 * i14, (i15 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
                        i16 = i17;
                    }
                    List<InterfaceC3318j0> listMo13950C0 = this.f3719e.mo13950C0(EnumC0751f.f3806e, this.f3720f);
                    long j14 = this.f3723i;
                    int i18 = this.f3722h;
                    Iterator<T> it = listMo13950C0.iterator();
                    while (it.hasNext()) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) it.next()).mo14089Y0(j14);
                        AbstractC3298c1.a.m14006m(layout, abstractC3298c1Mo14089Y0, 0, i18 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), 0.0f, 4, null);
                    }
                    List<InterfaceC3318j0> listMo13950C02 = this.f3719e.mo13950C0(EnumC0751f.f3807f, C76975c.m241306c(-581623739, true, new C89042a(this.f3724j, this.f3725k, this.f3726l)));
                    int i19 = this.f3727m;
                    int i24 = this.f3722h;
                    Iterator<T> it4 = listMo13950C02.iterator();
                    while (it4.hasNext()) {
                        AbstractC3298c1.a.m14006m(layout, ((InterfaceC3318j0) it4.next()).mo14089Y0(C42753b.INSTANCE.m134736c(i19, i24)), 0, 0, 0.0f, 4, null);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m2449a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
                super(2);
                this.f3714d = function2;
                this.f3715e = function22;
                this.f3716f = function3;
                this.f3717g = i14;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m2448a(@NotNull InterfaceC3328m1 SubcomposeLayout, long j14) {
                Object next;
                Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                int iM134727l = C42753b.m134727l(j14);
                List<InterfaceC3318j0> listMo13950C0 = SubcomposeLayout.mo13950C0(EnumC0751f.f3805d, this.f3714d);
                int size = listMo13950C0.size();
                int i14 = iM134727l / size;
                List<InterfaceC3318j0> list = listMo13950C0;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (InterfaceC3318j0 interfaceC3318j0 : list) {
                    int i15 = i14;
                    long jM134719d = C42753b.m134719d(j14, i15, i14, 0, 0, 12, null);
                    i14 = i15;
                    arrayList.add(interfaceC3318j0.mo14089Y0(jM134719d));
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i16 = ((AbstractC3298c1) next).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                        do {
                            Object next2 = it.next();
                            int i17 = ((AbstractC3298c1) next2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                            if (i16 < i17) {
                                next = next2;
                                i16 = i17;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) next;
                int i18 = abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
                ArrayList arrayList2 = new ArrayList(size);
                for (int i19 = 0; i19 < size; i19++) {
                    arrayList2.add(new CustomTabPosition(C42759h.m134762p(SubcomposeLayout.mo6764w(i14) * i19), SubcomposeLayout.mo6764w(i14), null));
                }
                return InterfaceC3327m0.m14130T0(SubcomposeLayout, iM134727l, i18, null, new C89041a(arrayList, SubcomposeLayout, this.f3715e, i14, i18, j14, this.f3716f, arrayList2, this.f3717g, iM134727l), 4, null);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
                return m2448a(interfaceC3328m1, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f3709d = f14;
            this.f3710e = function2;
            this.f3711f = function22;
            this.f3712g = function3;
            this.f3713h = i14;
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
                C3049b.m12472S(632226301, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamTabRow.<anonymous> (EGDSTeamTabsIconAndText.kt:467)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f3709d, 0.0f, 2, null);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f3710e;
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f3711f;
            Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> function3 = this.f3712g;
            int i15 = this.f3713h;
            interfaceC3048a.mo12197N(1618982084);
            boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12268t(function22) | interfaceC3048a.mo12268t(function3);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function2, function22, function3, i15);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3322k1.m14099a(modifierM7350m, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3731d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f3732e;

        /* renamed from: f */
        public final /* synthetic */ long f3733f;

        /* renamed from: g */
        public final /* synthetic */ long f3734g;

        /* renamed from: h */
        public final /* synthetic */ float f3735h;

        /* renamed from: i */
        public final /* synthetic */ Function3<List<CustomTabPosition>, InterfaceC3048a, Integer, Unit> f3736i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3737j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f3738k;

        /* renamed from: l */
        public final /* synthetic */ int f3739l;

        /* renamed from: m */
        public final /* synthetic */ int f3740m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(int i14, Modifier modifier, long j14, long j15, float f14, Function3<? super List<CustomTabPosition>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, int i15, int i16) {
            super(2);
            this.f3731d = i14;
            this.f3732e = modifier;
            this.f3733f = j14;
            this.f3734g = j15;
            this.f3735h = f14;
            this.f3736i = function3;
            this.f3737j = function2;
            this.f3738k = function22;
            this.f3739l = i15;
            this.f3740m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2421c(this.f3731d, this.f3732e, this.f3733f, this.f3734g, this.f3735h, this.f3736i, this.f3737j, this.f3738k, interfaceC3048a, C53512x1.m167679a(this.f3739l | 1), this.f3740m);
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC40124b f3742d;

        /* renamed from: e */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3743e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f3744f;

        /* renamed from: g */
        public final /* synthetic */ float f3745g;

        /* renamed from: h */
        public final /* synthetic */ int f3746h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f3747i;

        /* renamed from: j */
        public final /* synthetic */ int f3748j;

        /* renamed from: k */
        public final /* synthetic */ int f3749k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(AbstractC40124b abstractC40124b, List<EGDSTeamTabWithIconAndTextItem> list, Modifier modifier, float f14, int i14, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f3742d = abstractC40124b;
            this.f3743e = list;
            this.f3744f = modifier;
            this.f3745g = f14;
            this.f3746h = i14;
            this.f3747i = function1;
            this.f3748j = i15;
            this.f3749k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2422d(this.f3742d, this.f3743e, this.f3744f, this.f3745g, this.f3746h, this.f3747i, interfaceC3048a, C53512x1.m167679a(this.f3748j | 1), this.f3749k);
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ae3.c$l */
    public static final class l extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f3750d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super Integer, Unit> function1) {
            super(1);
            this.f3750d = function1;
        }

        /* renamed from: a */
        public final void m2451a(int i14) {
            this.f3750d.invoke(Integer.valueOf(i14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m2451a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lae3/b;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ae3.c$m */
    public static final class m extends Lambda implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3751d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i14) {
            super(3);
            this.f3751d = i14;
        }

        /* renamed from: a */
        public final void m2452a(@NotNull List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-860064719, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EqualTabs.<anonymous> (EGDSTeamTabsIconAndText.kt:207)");
            }
            Modifier modifierM2457a = C0750e.f3802a.m2457a(Modifier.INSTANCE, tabPositions.get(this.f3751d));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM2457a, c18518c.m48518z6(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i15))), c18518c.m48462s6(interfaceC3048a, i15), 0.0f, 2, null), C0748c.m2441w(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m2452a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.c$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3752d;

        /* renamed from: e */
        public final /* synthetic */ int f3753e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f3754f;

        /* renamed from: g */
        public final /* synthetic */ int f3755g;

        /* compiled from: EGDSTeamTabsIconAndText.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ae3.c$n$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f3756d;

            /* renamed from: e */
            public final /* synthetic */ int f3757e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f3756d = function1;
                this.f3757e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f3756d.invoke(Integer.valueOf(this.f3757e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(List<EGDSTeamTabWithIconAndTextItem> list, int i14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f3752d = list;
            this.f3753e = i14;
            this.f3754f = function1;
            this.f3755g = i15;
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
                C3049b.m12472S(2146239025, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.EqualTabs.<anonymous> (EGDSTeamTabsIconAndText.kt:220)");
            }
            List<EGDSTeamTabWithIconAndTextItem> list = this.f3752d;
            int i15 = this.f3753e;
            Function1<Integer, Unit> function1 = this.f3754f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTeamTabWithIconAndTextItem eGDSTeamTabWithIconAndTextItem = (EGDSTeamTabWithIconAndTextItem) obj;
                String text = eGDSTeamTabWithIconAndTextItem.getText();
                int iconResource = eGDSTeamTabWithIconAndTextItem.getIconResource();
                boolean enabled = eGDSTeamTabWithIconAndTextItem.getEnabled();
                boolean z14 = i15 == i16;
                Modifier modifier = eGDSTeamTabWithIconAndTextItem.getModifier();
                Object objValueOf = Integer.valueOf(i16);
                interfaceC3048a.mo12197N(511388516);
                boolean zMo12268t = interfaceC3048a.mo12268t(objValueOf) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12221Z();
                C0748c.m2426h(false, text, iconResource, (Function0) objMo12199O, modifier, enabled, z14, interfaceC3048a, 6, 0);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3758d;

        /* renamed from: e */
        public final /* synthetic */ long f3759e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3760f;

        /* renamed from: g */
        public final /* synthetic */ float f3761g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f3762h;

        /* renamed from: i */
        public final /* synthetic */ int f3763i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(int i14, long j14, List<EGDSTeamTabWithIconAndTextItem> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f3758d = i14;
            this.f3759e = j14;
            this.f3760f = list;
            this.f3761g = f14;
            this.f3762h = function1;
            this.f3763i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2423e(this.f3758d, this.f3759e, this.f3760f, this.f3761g, this.f3762h, interfaceC3048a, C53512x1.m167679a(this.f3763i | 1));
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Landroidx/compose/material/p3;", "tabPositions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ae3.c$p */
    public static final class p extends Lambda implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3764d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i14) {
            super(3);
            this.f3764d = i14;
        }

        /* renamed from: a */
        public final void m2453a(@NotNull List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(810516131, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.NaturalTabs.<anonymous> (EGDSTeamTabsIconAndText.kt:171)");
            }
            C0748c.m2425g(tabPositions.get(this.f3764d), true, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m2453a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ae3.c$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3765d;

        /* renamed from: e */
        public final /* synthetic */ int f3766e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f3767f;

        /* renamed from: g */
        public final /* synthetic */ int f3768g;

        /* compiled from: EGDSTeamTabsIconAndText.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ae3.c$q$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f3769d;

            /* renamed from: e */
            public final /* synthetic */ int f3770e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f3769d = function1;
                this.f3770e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f3769d.invoke(Integer.valueOf(this.f3770e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(List<EGDSTeamTabWithIconAndTextItem> list, int i14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f3765d = list;
            this.f3766e = i14;
            this.f3767f = function1;
            this.f3768g = i15;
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
                C3049b.m12472S(-1668739933, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.NaturalTabs.<anonymous> (EGDSTeamTabsIconAndText.kt:177)");
            }
            List<EGDSTeamTabWithIconAndTextItem> list = this.f3765d;
            int i15 = this.f3766e;
            Function1<Integer, Unit> function1 = this.f3767f;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                EGDSTeamTabWithIconAndTextItem eGDSTeamTabWithIconAndTextItem = (EGDSTeamTabWithIconAndTextItem) obj;
                String text = eGDSTeamTabWithIconAndTextItem.getText();
                int iconResource = eGDSTeamTabWithIconAndTextItem.getIconResource();
                boolean enabled = eGDSTeamTabWithIconAndTextItem.getEnabled();
                boolean z14 = i15 == i16;
                Modifier modifier = eGDSTeamTabWithIconAndTextItem.getModifier();
                Object objValueOf = Integer.valueOf(i16);
                interfaceC3048a.mo12197N(511388516);
                boolean zMo12268t = interfaceC3048a.mo12268t(objValueOf) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function1, i16);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12221Z();
                C0748c.m2426h(true, text, iconResource, (Function0) objMo12199O, modifier, enabled, z14, interfaceC3048a, 6, 0);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3771d;

        /* renamed from: e */
        public final /* synthetic */ long f3772e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSTeamTabWithIconAndTextItem> f3773f;

        /* renamed from: g */
        public final /* synthetic */ float f3774g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f3775h;

        /* renamed from: i */
        public final /* synthetic */ int f3776i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(int i14, long j14, List<EGDSTeamTabWithIconAndTextItem> list, float f14, Function1<? super Integer, Unit> function1, int i15) {
            super(2);
            this.f3771d = i14;
            this.f3772e = j14;
            this.f3773f = list;
            this.f3774g = f14;
            this.f3775h = function1;
            this.f3776i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2424f(this.f3771d, this.f3772e, this.f3773f, this.f3774g, this.f3775h, interfaceC3048a, C53512x1.m167679a(this.f3776i | 1));
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TabPosition f3777d;

        /* renamed from: e */
        public final /* synthetic */ boolean f3778e;

        /* renamed from: f */
        public final /* synthetic */ int f3779f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(TabPosition tabPosition, boolean z14, int i14) {
            super(2);
            this.f3777d = tabPosition;
            this.f3778e = z14;
            this.f3779f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2425g(this.f3777d, this.f3778e, interfaceC3048a, C53512x1.m167679a(this.f3779f | 1));
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ae3.c$t */
    public static final class t extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f3780d;

        /* renamed from: e */
        public final /* synthetic */ boolean f3781e;

        /* renamed from: f */
        public final /* synthetic */ int f3782f;

        /* renamed from: g */
        public final /* synthetic */ int f3783g;

        /* renamed from: h */
        public final /* synthetic */ boolean f3784h;

        /* renamed from: i */
        public final /* synthetic */ String f3785i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(boolean z14, boolean z15, int i14, int i15, boolean z16, String str) {
            super(3);
            this.f3780d = z14;
            this.f3781e = z15;
            this.f3782f = i14;
            this.f3783g = i15;
            this.f3784h = z16;
            this.f3785i = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2039q Tab, InterfaceC3048a interfaceC3048a, int i14) {
            long jM2439u;
            long jM2439u2;
            float fM48470t6;
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1403544359, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.TabItem.<anonymous> (EGDSTeamTabsIconAndText.kt:282)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48454r6(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            if (!this.f3780d) {
                interfaceC3048a.mo12197N(-1712647687);
                jM2439u = C0748c.m2437s(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else if (this.f3781e) {
                interfaceC3048a.mo12197N(-1712647636);
                jM2439u = C0748c.m2442x(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1712647588);
                jM2439u = C0748c.m2439u(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            }
            C18470y.m46503d(this.f3782f, enumC59867a, modifierM7352o, null, jM2439u, interfaceC3048a, ((this.f3783g >> 6) & 14) | 48, 8);
            if (!this.f3780d) {
                interfaceC3048a.mo12197N(-1712647446);
                jM2439u2 = C0748c.m2437s(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else if (this.f3781e) {
                interfaceC3048a.mo12197N(-1712647395);
                jM2439u2 = C0748c.m2442x(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1712647347);
                jM2439u2 = C0748c.m2439u(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            }
            long j14 = jM2439u2;
            TextStyle textStyleM228459J0 = C72522f.f292892a.m228459J0(interfaceC3048a, C72522f.f292893b);
            int iM99525a = C33519j.INSTANCE.m99525a();
            float fM48454r6 = c18518c.m48454r6(interfaceC3048a, i15);
            if (this.f3784h) {
                interfaceC3048a.mo12197N(-1712647054);
                fM48470t6 = c18518c.m48502x6(interfaceC3048a, i15);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1712646965);
                fM48470t6 = c18518c.m48470t6(interfaceC3048a, i15);
                interfaceC3048a.mo12221Z();
            }
            C2711a4.m10603b(this.f3785i, C1998d1.m7349l(companion, fM48470t6, fM48454r6), j14, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99525a), 0L, 0, false, 0, 0, null, textStyleM228459J0, interfaceC3048a, (this.f3783g >> 3) & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f3786d;

        /* renamed from: e */
        public final /* synthetic */ String f3787e;

        /* renamed from: f */
        public final /* synthetic */ int f3788f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f3789g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f3790h;

        /* renamed from: i */
        public final /* synthetic */ boolean f3791i;

        /* renamed from: j */
        public final /* synthetic */ boolean f3792j;

        /* renamed from: k */
        public final /* synthetic */ int f3793k;

        /* renamed from: l */
        public final /* synthetic */ int f3794l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(boolean z14, String str, int i14, Function0<Unit> function0, Modifier modifier, boolean z15, boolean z16, int i15, int i16) {
            super(2);
            this.f3786d = z14;
            this.f3787e = str;
            this.f3788f = i14;
            this.f3789g = function0;
            this.f3790h = modifier;
            this.f3791i = z15;
            this.f3792j = z16;
            this.f3793k = i15;
            this.f3794l = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2426h(this.f3786d, this.f3787e, this.f3788f, this.f3789g, this.f3790h, this.f3791i, this.f3792j, interfaceC3048a, C53512x1.m167679a(this.f3793k | 1), this.f3794l);
        }
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$v */
    public static final class v extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f3795d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(int i14) {
            super(2);
            this.f3795d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C0748c.m2427i(interfaceC3048a, C53512x1.m167679a(this.f3795d | 1));
        }
    }

    /* renamed from: a */
    public static final void m2419a(int i14, long j14, List<EGDSTeamTabWithIconAndTextItem> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2079599228);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2079599228, i15, -1, "com.expediagroup.egds.components.landing_optimization.composables.CenteredTabs (EGDSTeamTabsIconAndText.kt:116)");
        }
        InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(companion, 0.0f, 1, null), j14, null, 2, null);
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12802e, false, interfaceC3048aMo12172C, 6);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM6778d);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        int i16 = i15 << 3;
        m2420b(i14, C2043r1.m7576k(C3519q2.m15206a(companion, "CenteredTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241305b(interfaceC3048aMo12172C, -1694727408, true, new a(i14)), C76975c.m241305b(interfaceC3048aMo12172C, -402065009, true, new b(list, i14, function1, i15)), interfaceC3048aMo12172C, (i15 & 14) | 1769472 | (i16 & 896) | (i16 & 57344), 8);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(i14, j14, list, f14, function1, i15));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2420b(int r23, androidx.compose.p019ui.Modifier r24, long r25, long r27, float r29, kotlin.jvm.functions.Function3<? super java.util.List<ae3.CustomTabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae3.C0748c.m2420b(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2421c(int r25, androidx.compose.p019ui.Modifier r26, long r27, long r29, float r31, kotlin.jvm.functions.Function3<? super java.util.List<ae3.CustomTabPosition>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae3.C0748c.m2421c(int, androidx.compose.ui.Modifier, long, long, float, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m2422d(@NotNull AbstractC40124b style, @NotNull List<EGDSTeamTabWithIconAndTextItem> tabs, Modifier modifier, float f14, int i14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-130213967);
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        float fM134762p = (i16 & 8) != 0 ? C42759h.m134762p(0) : f14;
        int i17 = (i16 & 16) != 0 ? 0 : i14;
        Function1<? super Integer, Unit> function12 = (i16 & 32) != 0 ? j.f3741d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-130213967, i15, -1, "com.expediagroup.egds.components.landing_optimization.composables.EGDSTeamTabsIconAndText (EGDSTeamTabsIconAndText.kt:90)");
        }
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function12);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new l(function12);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Function1 function13 = (Function1) objMo12199O;
        Modifier modifierM15206a = C3519q2.m15206a(modifier2, "EGDSTab");
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        long jM2438t = m2438t(style, interfaceC3048aMo12172C, AbstractC40124b.f156101e | (i15 & 14));
        if (style.getIsCentered()) {
            interfaceC3048aMo12172C.mo12197N(-651908809);
            m2419a(i17, jM2438t, tabs, fM134762p, function13, interfaceC3048aMo12172C, ((i15 >> 12) & 14) | 512 | (i15 & 7168));
            interfaceC3048aMo12172C.mo12221Z();
        } else if (style.getIsNaturalWidth()) {
            interfaceC3048aMo12172C.mo12197N(-651908653);
            m2424f(i17, jM2438t, tabs, fM134762p, function13, interfaceC3048aMo12172C, ((i15 >> 12) & 14) | 512 | (i15 & 7168));
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(-651908524);
            m2423e(i17, jM2438t, tabs, fM134762p, function13, interfaceC3048aMo12172C, ((i15 >> 12) & 14) | 512 | (i15 & 7168));
            interfaceC3048aMo12172C.mo12221Z();
        }
        interfaceC3048aMo12172C.mo12197N(1124284981);
        if (style.getHasDivier()) {
            m2427i(interfaceC3048aMo12172C, 0);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new k(style, tabs, modifier2, fM134762p, i17, function12, i15, i16));
    }

    /* renamed from: e */
    public static final void m2423e(int i14, long j14, List<EGDSTeamTabWithIconAndTextItem> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1310808296);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1310808296, i15, -1, "com.expediagroup.egds.components.landing_optimization.composables.EqualTabs (EGDSTeamTabsIconAndText.kt:200)");
        }
        int i16 = i15 << 3;
        m2421c(i14, C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "FixedTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241305b(interfaceC3048aMo12172C, -860064719, true, new m(i14)), C0746a.f3643a.m2411b(), C76975c.m241305b(interfaceC3048aMo12172C, 2146239025, true, new n(list, i14, function1, i15)), interfaceC3048aMo12172C, (i15 & 14) | 14352384 | (i16 & 896) | (i16 & 57344), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new o(i14, j14, list, f14, function1, i15));
    }

    /* renamed from: f */
    public static final void m2424f(int i14, long j14, List<EGDSTeamTabWithIconAndTextItem> list, float f14, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1260284029);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1260284029, i15, -1, "com.expediagroup.egds.components.landing_optimization.composables.NaturalTabs (EGDSTeamTabsIconAndText.kt:164)");
        }
        int i16 = i15 << 3;
        C2803r3.m11145a(i14, C2043r1.m7576k(C3519q2.m15206a(Modifier.INSTANCE, "NaturalTabs"), C18518c.f60317a.m48446q6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), j14, 0L, f14, C76975c.m241305b(interfaceC3048aMo12172C, 810516131, true, new p(i14)), C0746a.f3643a.m2410a(), C76975c.m241305b(interfaceC3048aMo12172C, -1668739933, true, new q(list, i14, function1, i15)), interfaceC3048aMo12172C, (i15 & 14) | 14352384 | (i16 & 896) | (i16 & 57344), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new r(i14, j14, list, f14, function1, i15));
    }

    /* renamed from: g */
    public static final void m2425g(TabPosition tabPosition, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float fM48462s6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(868981371);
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
                C3049b.m12472S(868981371, i15, -1, "com.expediagroup.egds.components.landing_optimization.composables.TabIndicator (EGDSTeamTabsIconAndText.kt:240)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048aMo12172C, i16)));
            if (z14) {
                interfaceC3048aMo12172C.mo12197N(310951172);
                fM48462s6 = c18518c.m48494w6(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                interfaceC3048aMo12172C.mo12197N(310951258);
                fM48462s6 = c18518c.m48462s6(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12221Z();
            }
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(modifierM12843a, fM48462s6, 0.0f, 2, null), m2441w(interfaceC3048aMo12172C, 0), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new s(tabPosition, z14, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2426h(boolean r22, java.lang.String r23, int r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.p019ui.Modifier r26, boolean r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae3.C0748c.m2426h(boolean, java.lang.String, int, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final void m2427i(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1432404730);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1432404730, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.TabsDivider (EGDSTeamTabsIconAndText.kt:347)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "hasDivider"), m2440v(interfaceC3048aMo12172C, 0), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new v(i14));
    }

    /* renamed from: r */
    public static final List<EGDSTeamTabWithIconAndTextItem> m2436r(int i14) {
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        while (i15 < i14) {
            i15++;
            arrayList.add(new EGDSTeamTabWithIconAndTextItem("Tab label " + i15, C18499R.drawable.icon__info_outline, null, false, 12, null));
        }
        return arrayList;
    }

    /* renamed from: s */
    public static final long m2437s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1920452317);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1920452317, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.tabDisabledItemColor (EGDSTeamTabsIconAndText.kt:336)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM47472c7 = colorM13116j == null ? C18516a.f60310a.m47472c7(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM47472c7;
    }

    /* renamed from: t */
    public static final long m2438t(@NotNull AbstractC40124b style, InterfaceC3048a interfaceC3048a, int i14) {
        long value;
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12197N(-958849819);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-958849819, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.tabsBackgroundColor (EGDSTeamTabsIconAndText.kt:318)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        if (colorM13116j != null) {
            value = colorM13116j.getValue();
        } else if (style.getIsPrimary()) {
            interfaceC3048a.mo12197N(1409295983);
            value = C18516a.f60310a.m47991vo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12221Z();
        } else {
            interfaceC3048a.mo12197N(1409296051);
            value = C18516a.f60310a.m48017wo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return value;
    }

    /* renamed from: u */
    public static final long m2439u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1849412337);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1849412337, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.tabsDefaultItemColor (EGDSTeamTabsIconAndText.kt:332)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM48043xo = colorM13116j == null ? C18516a.f60310a.m48043xo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM48043xo;
    }

    /* renamed from: v */
    public static final long m2440v(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2077492748);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2077492748, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.tabsDividerColor (EGDSTeamTabsIconAndText.kt:344)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM47965uo = colorM13116j == null ? C18516a.f60310a.m47965uo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM47965uo;
    }

    /* renamed from: w */
    public static final long m2441w(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1945640241);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1945640241, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.tabsSelectedIndicatorColor (EGDSTeamTabsIconAndText.kt:340)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM48069yo = colorM13116j == null ? C18516a.f60310a.m48069yo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM48069yo;
    }

    /* renamed from: x */
    public static final long m2442x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(1877470145);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1877470145, i14, -1, "com.expediagroup.egds.components.landing_optimization.composables.tabsSelectedItemColor (EGDSTeamTabsIconAndText.kt:328)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
        long jM48095zo = colorM13116j == null ? C18516a.f60310a.m48095zo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM48095zo;
    }

    /* compiled from: EGDSTeamTabsIconAndText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ae3.c$j */
    public static final class j extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final j f3741d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m2450a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m2450a(int i14) {
        }
    }
}

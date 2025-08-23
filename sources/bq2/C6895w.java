package bq2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2809s0;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bq2.C6895w;
import cb3.C7835a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.List;
import kd3.AbstractC40124b;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;

/* compiled from: TabsWithImages.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0085\u0001\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001as\u0010\u0018\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001as\u0010\u001a\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b\u001a\u0010\u0019\u001aw\u0010\u001b\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0095\u0001\u0010,\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120(2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010*\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020!H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b.\u0010/\u001a\u000f\u00100\u001a\u00020\u0016H\u0001¢\u0006\u0004\b0\u00101\u001a\u000f\u00102\u001a\u00020\u0016H\u0001¢\u0006\u0004\b2\u00101\u001a\u000f\u00103\u001a\u00020\u0016H\u0001¢\u0006\u0004\b3\u00101\u001a\u000f\u00104\u001a\u00020\u0016H\u0001¢\u0006\u0004\b4\u00101\u001a\u000f\u00105\u001a\u00020\u0012H\u0003¢\u0006\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lkd3/b;", "style", "", "Lbq2/m;", "tabs", "Lbq2/n;", "tabsAttributes", "", "selectedTabIndex", "Landroidx/compose/foundation/layout/f1;", "paddingBetweenTabs", "paddingForFirstItem", "paddingForLastItem", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "edgePadding", "Lkotlin/Function1;", "", "onSelectedTab", "u", "(Lkd3/b;Ljava/util/List;Lbq2/n;ILandroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "i", "(IJLjava/util/List;FLandroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Lbq2/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "m", "k", "Landroidx/compose/material/p3;", "tabPosition", SpacingElement.JSON_PROPERTY_PADDING, "o", "(Landroidx/compose/material/p3;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", "", "isNatural", "isFirstElement", "isLastElement", "", TextNodeElement.JSON_PROPERTY_TEXT, "imageResId", "Lkotlin/Function0;", "onClick", "enabled", "selected", "q", "(ZZZLjava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lbq2/n;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;ZZLandroidx/compose/runtime/a;III)V", "z", "(Lkd3/b;Landroidx/compose/runtime/a;I)J", "D", "(Landroidx/compose/runtime/a;I)J", "A", "C", "B", "s", "(Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bq2.w */
/* loaded from: classes2.dex */
public final class C6895w {

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.w$a */
    public static final class a implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f36035d;

        /* renamed from: e */
        public final /* synthetic */ List<Tab> f36036e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f36037f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f36038g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2006f1 f36039h;

        public a(int i14, List<Tab> list, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13) {
            this.f36035d = i14;
            this.f36036e = list;
            this.f36037f = interfaceC2006f1;
            this.f36038g = interfaceC2006f12;
            this.f36039h = interfaceC2006f13;
        }

        /* renamed from: a */
        public final void m29634a(List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC2006f1 interfaceC2006f1M7340c;
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1940507607, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CenteredTabs.<anonymous>.<anonymous> (TabsWithImages.kt:106)");
            }
            int i15 = this.f36035d;
            boolean z14 = i15 == 0;
            boolean z15 = i15 == C41063f.m123529p(this.f36036e);
            interfaceC3048a.mo12271u(265721208);
            if ((!z14 || (interfaceC2006f1M7340c = this.f36037f) == null) && ((!z15 || (interfaceC2006f1M7340c = this.f36038g) == null) && (interfaceC2006f1M7340c = this.f36039h) == null)) {
                interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48494w6(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM29573i = C6877e.m29573i(Modifier.INSTANCE, tabPositions.get(this.f36035d));
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7347j(C3080h.m12843a(C2043r1.m7574i(modifierM29573i, c18518c.m48518z6(interfaceC3048a, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i16))), interfaceC2006f1M7340c), C6895w.m29606C(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m29634a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bq2.w$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Tab> f36040d;

        /* renamed from: e */
        public final /* synthetic */ int f36041e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f36042f;

        /* renamed from: g */
        public final /* synthetic */ TabAttributes f36043g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2006f1 f36044h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2006f1 f36045i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC2006f1 f36046j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<Tab> list, int i14, Function1<? super Integer, Unit> function1, TabAttributes tabAttributes, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13) {
            this.f36040d = list;
            this.f36041e = i14;
            this.f36042f = function1;
            this.f36043g = tabAttributes;
            this.f36044h = interfaceC2006f1;
            this.f36045i = interfaceC2006f12;
            this.f36046j = interfaceC2006f13;
        }

        /* renamed from: h */
        public static final Unit m29636h(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m29637g(InterfaceC3048a interfaceC3048a, int i14) {
            Tab tab;
            boolean z14;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(241471032, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.CenteredTabs.<anonymous>.<anonymous> (TabsWithImages.kt:130)");
            }
            List<Tab> list = this.f36040d;
            int i15 = this.f36041e;
            final Function1<Integer, Unit> function1 = this.f36042f;
            TabAttributes tabAttributes = this.f36043g;
            InterfaceC2006f1 interfaceC2006f1 = this.f36044h;
            InterfaceC2006f1 interfaceC2006f12 = this.f36045i;
            InterfaceC2006f1 interfaceC2006f13 = this.f36046j;
            final int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                Tab tab2 = (Tab) obj;
                List<Tab> list2 = list;
                boolean z15 = i16 == 0;
                if (i16 == C41063f.m123529p(list2)) {
                    tab = tab2;
                    z14 = true;
                } else {
                    tab = tab2;
                    z14 = false;
                }
                Integer imageResId = tab.getImageResId();
                String text = tab.getText();
                boolean enabled = tab.getEnabled();
                boolean z16 = i15 == i16;
                interfaceC3048a2.mo12271u(-85856731);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16);
                boolean z17 = z15;
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bq2.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6895w.b.m29636h(function1, i16);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C6895w.m29624q(true, z17, z14, text, imageResId, (Function0) objMo12199O, null, tabAttributes, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, enabled, z16, interfaceC3048a2, 6, 0, 64);
                interfaceC3048a2 = interfaceC3048a;
                i16 = i17;
                list = list2;
                i15 = i15;
                function1 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29637g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.w$c */
    public static final class c implements Function3<List<? extends CustomTabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f36047d;

        /* renamed from: e */
        public final /* synthetic */ List<Tab> f36048e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f36049f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f36050g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2006f1 f36051h;

        public c(int i14, List<Tab> list, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13) {
            this.f36047d = i14;
            this.f36048e = list;
            this.f36049f = interfaceC2006f1;
            this.f36050g = interfaceC2006f12;
            this.f36051h = interfaceC2006f13;
        }

        /* renamed from: a */
        public final void m29638a(List<CustomTabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC2006f1 interfaceC2006f1M7338a;
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-350646596, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.EqualTabs.<anonymous> (TabsWithImages.kt:227)");
            }
            int i15 = this.f36047d;
            boolean z14 = i15 == 0;
            boolean z15 = i15 == C41063f.m123529p(this.f36048e);
            interfaceC3048a.mo12271u(975057343);
            if ((!z14 || (interfaceC2006f1M7338a = this.f36049f) == null) && ((!z15 || (interfaceC2006f1M7338a = this.f36050g) == null) && (interfaceC2006f1M7338a = this.f36051h) == null)) {
                interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48462s6(interfaceC3048a, C18518c.f60318b));
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM29573i = C6877e.m29573i(Modifier.INSTANCE, tabPositions.get(this.f36047d));
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7347j(C3080h.m12843a(C2043r1.m7574i(modifierM29573i, c18518c.m48518z6(interfaceC3048a, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048a, i16))), interfaceC2006f1M7338a), C6895w.m29606C(interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CustomTabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m29638a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bq2.w$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Tab> f36052d;

        /* renamed from: e */
        public final /* synthetic */ int f36053e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f36054f;

        /* renamed from: g */
        public final /* synthetic */ TabAttributes f36055g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2006f1 f36056h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2006f1 f36057i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC2006f1 f36058j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<Tab> list, int i14, Function1<? super Integer, Unit> function1, TabAttributes tabAttributes, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13) {
            this.f36052d = list;
            this.f36053e = i14;
            this.f36054f = function1;
            this.f36055g = tabAttributes;
            this.f36056h = interfaceC2006f1;
            this.f36057i = interfaceC2006f12;
            this.f36058j = interfaceC2006f13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m29640h(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m29641g(InterfaceC3048a interfaceC3048a, int i14) {
            Tab tab;
            boolean z14;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1891418300, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.EqualTabs.<anonymous> (TabsWithImages.kt:249)");
            }
            List<Tab> list = this.f36052d;
            int i15 = this.f36053e;
            final Function1<Integer, Unit> function1 = this.f36054f;
            TabAttributes tabAttributes = this.f36055g;
            InterfaceC2006f1 interfaceC2006f1 = this.f36056h;
            InterfaceC2006f1 interfaceC2006f12 = this.f36057i;
            InterfaceC2006f1 interfaceC2006f13 = this.f36058j;
            final int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                Tab tab2 = (Tab) obj;
                List<Tab> list2 = list;
                boolean z15 = i16 == 0;
                if (i16 == C41063f.m123529p(list2)) {
                    tab = tab2;
                    z14 = true;
                } else {
                    tab = tab2;
                    z14 = false;
                }
                Integer imageResId = tab.getImageResId();
                String text = tab.getText();
                boolean enabled = tab.getEnabled();
                boolean z16 = i15 == i16;
                interfaceC3048a2.mo12271u(-1076244038);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16);
                boolean z17 = z15;
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bq2.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6895w.d.m29640h(function1, i16);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C6895w.m29624q(false, z17, z14, text, imageResId, (Function0) objMo12199O, null, tabAttributes, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, enabled, z16, interfaceC3048a2, 6, 0, 64);
                interfaceC3048a2 = interfaceC3048a;
                i16 = i17;
                list = list2;
                i15 = i15;
                function1 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29641g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.w$e */
    public static final class e implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f36059d;

        /* renamed from: e */
        public final /* synthetic */ List<Tab> f36060e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2006f1 f36061f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f36062g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2006f1 f36063h;

        public e(int i14, List<Tab> list, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13) {
            this.f36059d = i14;
            this.f36060e = list;
            this.f36061f = interfaceC2006f1;
            this.f36062g = interfaceC2006f12;
            this.f36063h = interfaceC2006f13;
        }

        /* renamed from: a */
        public final void m29642a(List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC2006f1 interfaceC2006f1M7338a;
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1980906585, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.NaturalTabs.<anonymous> (TabsWithImages.kt:170)");
            }
            int i15 = this.f36059d;
            boolean z14 = i15 == 0;
            boolean z15 = i15 == C41063f.m123529p(this.f36060e);
            interfaceC3048a.mo12271u(1033533558);
            if ((!z14 || (interfaceC2006f1M7338a = this.f36061f) == null) && ((!z15 || (interfaceC2006f1M7338a = this.f36062g) == null) && (interfaceC2006f1M7338a = this.f36063h) == null)) {
                interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48494w6(interfaceC3048a, C18518c.f60318b));
            }
            interfaceC3048a.mo12262r();
            C6895w.m29622o(tabPositions.get(this.f36059d), interfaceC2006f1M7338a, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m29642a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bq2.w$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Tab> f36064d;

        /* renamed from: e */
        public final /* synthetic */ int f36065e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f36066f;

        /* renamed from: g */
        public final /* synthetic */ TabAttributes f36067g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2006f1 f36068h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2006f1 f36069i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC2006f1 f36070j;

        /* JADX WARN: Multi-variable type inference failed */
        public f(List<Tab> list, int i14, Function1<? super Integer, Unit> function1, TabAttributes tabAttributes, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13) {
            this.f36064d = list;
            this.f36065e = i14;
            this.f36066f = function1;
            this.f36067g = tabAttributes;
            this.f36068h = interfaceC2006f1;
            this.f36069i = interfaceC2006f12;
            this.f36070j = interfaceC2006f13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m29644h(Function1 function1, int i14) {
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m29645g(InterfaceC3048a interfaceC3048a, int i14) {
            Tab tab;
            boolean z14;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(14906791, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.NaturalTabs.<anonymous> (TabsWithImages.kt:188)");
            }
            List<Tab> list = this.f36064d;
            int i15 = this.f36065e;
            final Function1<Integer, Unit> function1 = this.f36066f;
            TabAttributes tabAttributes = this.f36067g;
            InterfaceC2006f1 interfaceC2006f1 = this.f36068h;
            InterfaceC2006f1 interfaceC2006f12 = this.f36069i;
            InterfaceC2006f1 interfaceC2006f13 = this.f36070j;
            final int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                Tab tab2 = (Tab) obj;
                List<Tab> list2 = list;
                boolean z15 = i16 == 0;
                if (i16 == C41063f.m123529p(list2)) {
                    tab = tab2;
                    z14 = true;
                } else {
                    tab = tab2;
                    z14 = false;
                }
                Integer imageResId = tab.getImageResId();
                String text = tab.getText();
                boolean enabled = tab.getEnabled();
                boolean z16 = i15 == i16;
                interfaceC3048a2.mo12271u(-1734128529);
                boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12283y(i16);
                boolean z17 = z15;
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bq2.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6895w.f.m29644h(function1, i16);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C6895w.m29624q(true, z17, z14, text, imageResId, (Function0) objMo12199O, null, tabAttributes, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, enabled, z16, interfaceC3048a2, 6, 0, 64);
                interfaceC3048a2 = interfaceC3048a;
                i16 = i17;
                list = list2;
                i15 = i15;
                function1 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29645g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TabsWithImages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bq2.w$g */
    public static final class g implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TabAttributes f36071d;

        /* renamed from: e */
        public final /* synthetic */ Integer f36072e;

        /* renamed from: f */
        public final /* synthetic */ boolean f36073f;

        /* renamed from: g */
        public final /* synthetic */ boolean f36074g;

        /* renamed from: h */
        public final /* synthetic */ String f36075h;

        public g(TabAttributes tabAttributes, Integer num, boolean z14, boolean z15, String str) {
            this.f36071d = tabAttributes;
            this.f36072e = num;
            this.f36073f = z14;
            this.f36074g = z15;
            this.f36075h = str;
        }

        /* renamed from: a */
        public final void m29646a(InterfaceC2039q Tab, InterfaceC3048a interfaceC3048a, int i14) {
            AbstractC62205g fillMaximumSize;
            InterfaceC2006f1 interfaceC2006f1;
            float fM48470t6;
            InterfaceC2006f1 interfaceC2006f1M7339b;
            int i15;
            long jM29604A;
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-910147479, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.TabItem.<anonymous> (TabsWithImages.kt:322)");
            }
            TabAttributes tabAttributes = this.f36071d;
            Modifier modifierM7347j = (tabAttributes != null ? tabAttributes.getImagePadding() : null) != null ? C1998d1.m7347j(Modifier.INSTANCE, this.f36071d.getImagePadding()) : Modifier.INSTANCE;
            Integer num = this.f36072e;
            interfaceC3048a.mo12271u(734392908);
            if (num == null) {
                interfaceC2006f1 = null;
            } else {
                Integer num2 = this.f36072e;
                TabAttributes tabAttributes2 = this.f36071d;
                Modifier modifier = modifierM7347j;
                AbstractC62206h.Local local = new AbstractC62206h.Local(num2.intValue(), false);
                if (tabAttributes2 == null || (fillMaximumSize = tabAttributes2.getImageSize()) == null) {
                    fillMaximumSize = new AbstractC62205g.FillMaximumSize(0.0f, 1, null);
                }
                interfaceC2006f1 = null;
                C18399a0.m45666b(local, modifier, null, fillMaximumSize, null, null, null, 0, false, null, null, null, null, interfaceC3048a, 0, 0, 8180);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(734401868);
            TabAttributes tabAttributes3 = this.f36071d;
            if ((tabAttributes3 != null ? tabAttributes3.getTextPadding() : interfaceC2006f1) != null) {
                interfaceC2006f1M7339b = this.f36071d.getTextPadding();
            } else {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM48454r6 = c18518c.m48454r6(interfaceC3048a, i16);
                if (this.f36073f) {
                    interfaceC3048a.mo12271u(1291852442);
                    fM48470t6 = c18518c.m48502x6(interfaceC3048a, i16);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1291940668);
                    fM48470t6 = c18518c.m48470t6(interfaceC3048a, i16);
                    interfaceC3048a.mo12262r();
                }
                interfaceC2006f1M7339b = C1998d1.m7339b(fM48470t6, fM48454r6);
            }
            interfaceC3048a.mo12262r();
            if (this.f36074g) {
                interfaceC3048a.mo12271u(1292118422);
                i15 = 0;
                jM29604A = C6895w.m29607D(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                i15 = 0;
                interfaceC3048a.mo12271u(1292178903);
                jM29604A = C6895w.m29604A(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            C2711a4.m10603b(this.f36075h, C1998d1.m7347j(Modifier.INSTANCE, interfaceC2006f1M7339b), jM29604A, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228459J0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, i15), interfaceC3048a, 0, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m29646a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final long m29604A(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(472190476);
        if (C3049b.m12463J()) {
            C3049b.m12472S(472190476, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.tabsDefaultTextColor (TabsWithImages.kt:372)");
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

    /* renamed from: B */
    public static final long m29605B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1674756321);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1674756321, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.tabsDividerColor (TabsWithImages.kt:380)");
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

    /* renamed from: C */
    public static final long m29606C(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-202283482);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-202283482, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.tabsSelectedIndicatorColor (TabsWithImages.kt:376)");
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

    /* renamed from: D */
    public static final long m29607D(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1171357158);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1171357158, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.tabsSelectedTextColor (TabsWithImages.kt:368)");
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

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f3  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29616i(final int r25, final long r26, final java.util.List<bq2.Tab> r28, final float r29, final androidx.compose.foundation.layout.InterfaceC2006f1 r30, final androidx.compose.foundation.layout.InterfaceC2006f1 r31, final androidx.compose.foundation.layout.InterfaceC2006f1 r32, bq2.TabAttributes r33, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6895w.m29616i(int, long, java.util.List, float, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, bq2.n, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m29617j(int i14, long j14, List list, float f14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, TabAttributes tabAttributes, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29616i(i14, j14, list, f14, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, tabAttributes, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29618k(final int r26, final long r27, final java.util.List<bq2.Tab> r29, final float r30, final androidx.compose.foundation.layout.InterfaceC2006f1 r31, androidx.compose.foundation.layout.InterfaceC2006f1 r32, androidx.compose.foundation.layout.InterfaceC2006f1 r33, bq2.TabAttributes r34, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6895w.m29618k(int, long, java.util.List, float, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, bq2.n, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m29619l(int i14, long j14, List list, float f14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, TabAttributes tabAttributes, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29618k(i14, j14, list, f14, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, tabAttributes, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f3  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29620m(final int r26, final long r27, final java.util.List<bq2.Tab> r29, final float r30, final androidx.compose.foundation.layout.InterfaceC2006f1 r31, final androidx.compose.foundation.layout.InterfaceC2006f1 r32, final androidx.compose.foundation.layout.InterfaceC2006f1 r33, bq2.TabAttributes r34, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6895w.m29620m(int, long, java.util.List, float, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, bq2.n, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m29621n(int i14, long j14, List list, float f14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, TabAttributes tabAttributes, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29620m(i14, j14, list, f14, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, tabAttributes, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m29622o(final TabPosition tabPosition, final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1369018715);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tabPosition) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1369018715, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.TabIndicator (TabsWithImages.kt:274)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7347j(C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048aMo12172C, i16))), interfaceC2006f1), m29606C(interfaceC3048aMo12172C, 0), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bq2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6895w.m29623p(tabPosition, interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m29623p(TabPosition tabPosition, InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29622o(tabPosition, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29624q(final boolean r30, final boolean r31, final boolean r32, final java.lang.String r33, final java.lang.Integer r34, final kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.p019ui.Modifier r36, bq2.TabAttributes r37, androidx.compose.foundation.layout.InterfaceC2006f1 r38, androidx.compose.foundation.layout.InterfaceC2006f1 r39, androidx.compose.foundation.layout.InterfaceC2006f1 r40, boolean r41, boolean r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6895w.m29624q(boolean, boolean, boolean, java.lang.String, java.lang.Integer, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, bq2.n, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m29625r(boolean z14, boolean z15, boolean z16, String str, Integer num, Function0 function0, Modifier modifier, TabAttributes tabAttributes, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, boolean z17, boolean z18, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29624q(z14, z15, z16, str, num, function0, modifier, tabAttributes, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, z17, z18, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m29626s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-243264997);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-243264997, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.TabsDivider (TabsWithImages.kt:383)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "hasDivider"), m29605B(interfaceC3048aMo12172C, 0), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bq2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6895w.m29627t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m29627t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29626s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29628u(@org.jetbrains.annotations.NotNull final kd3.AbstractC40124b r22, @org.jetbrains.annotations.NotNull final java.util.List<bq2.Tab> r23, bq2.TabAttributes r24, final int r25, androidx.compose.foundation.layout.InterfaceC2006f1 r26, androidx.compose.foundation.layout.InterfaceC2006f1 r27, androidx.compose.foundation.layout.InterfaceC2006f1 r28, androidx.compose.p019ui.Modifier r29, float r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bq2.C6895w.m29628u(kd3.b, java.util.List, bq2.n, int, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, androidx.compose.ui.Modifier, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m29629v(AbstractC40124b abstractC40124b, List list, TabAttributes tabAttributes, int i14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, Modifier modifier, float f14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29628u(abstractC40124b, list, tabAttributes, i14, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, modifier, f14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m29630w(AbstractC40124b abstractC40124b, List list, TabAttributes tabAttributes, int i14, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, InterfaceC2006f1 interfaceC2006f13, Modifier modifier, float f14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29628u(abstractC40124b, list, tabAttributes, i14, interfaceC2006f1, interfaceC2006f12, interfaceC2006f13, modifier, f14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final long m29633z(@NotNull AbstractC40124b style, InterfaceC3048a interfaceC3048a, int i14) {
        long value;
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12271u(-1779962800);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1779962800, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.tabs.tabsBackgroundColor (TabsWithImages.kt:358)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        if (colorM13116j != null) {
            value = colorM13116j.getValue();
        } else if (style.getIsPrimary()) {
            interfaceC3048a.mo12271u(-702680961);
            value = C18516a.f60310a.m47991vo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-702613443);
            value = C18516a.f60310a.m48017wo(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return value;
    }
}

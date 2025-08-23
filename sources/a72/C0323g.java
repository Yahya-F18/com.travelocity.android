package a72;

import a72.C0323g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d72.C21327m;
import d72.PropertyTypeAction;
import ge.EgdsCarousel;
import ge.EgdsDismissAction;
import ge.EgdsHeading;
import java.util.List;
import java.util.Set;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p658v0.C76975c;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import us.HomeDismissAction;
import us.HomeUiPrimaryButton;
import us.HomeUiSecondaryButton;
import us.PropertyTypesFiltersSection;
import w62.C78920h;

/* compiled from: PropertyTypesFilterSectionGridComponent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00062\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\n2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\u00062\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lus/l1;", "data", "La72/i;", "configuration", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lke/l;", "", "onClose", "Lkotlin/Function2;", "", "onMoreProperties", "Ld72/b;", "Lkotlin/ParameterName;", "name", "action", "onItemClicked", "onBackClicked", "g", "(Lus/l1;La72/i;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lus/l1$c;", "Lge/z1$a;", "r", "(Lus/l1$c;)Lge/z1$a;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a72.g */
/* loaded from: classes19.dex */
public final class C0323g {

    /* compiled from: PropertyTypesFilterSectionGridComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a72.g$a */
    public static final class a implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f1516d;

        /* renamed from: e */
        public final /* synthetic */ PropertyTypesFiltersSection f1517e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f1518f;

        /* renamed from: g */
        public final /* synthetic */ PropertyTypesGridConfiguration f1519g;

        /* renamed from: h */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f1520h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, PropertyTypesFiltersSection propertyTypesFiltersSection, Function2<? super String, ? super ClientSideAnalytics, Unit> function2, PropertyTypesGridConfiguration propertyTypesGridConfiguration, Function2<? super String, ? super ClientSideAnalytics, Unit> function22) {
            this.f1516d = modifier;
            this.f1517e = propertyTypesFiltersSection;
            this.f1518f = function2;
            this.f1519g = propertyTypesGridConfiguration;
            this.f1520h = function22;
        }

        /* renamed from: a */
        public final void m909a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Function2<String, ClientSideAnalytics, Unit> function2;
            EgdsHeading egdsHeading;
            Unit unit;
            Function2<String, ClientSideAnalytics, Unit> function22;
            HomeUiSecondaryButton homeUiSecondaryButton;
            EgdsHeading egdsHeading2;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(303090675, i14, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.properythemes.PropertyTypesFilterSectionGridComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PropertyTypesFilterSectionGridComponent.kt:106)");
            }
            String text = null;
            Modifier modifierM7571f = C2043r1.m7571f(this.f1516d, 0.0f, 1, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            PropertyTypesFiltersSection propertyTypesFiltersSection = this.f1517e;
            Function2<String, ClientSideAnalytics, Unit> function23 = this.f1518f;
            PropertyTypesGridConfiguration propertyTypesGridConfiguration = this.f1519g;
            Function2<String, ClientSideAnalytics, Unit> function24 = this.f1520h;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            PropertyTypesFiltersSection.Heading heading = propertyTypesFiltersSection.getHeading();
            String text2 = (heading == null || (egdsHeading2 = heading.getEgdsHeading()) == null) ? null : egdsHeading2.getText();
            interfaceC3048a2.mo12271u(272248604);
            if (text2 == null) {
                function2 = function24;
            } else {
                function2 = function24;
                C18465v0.m46468a(text2, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48183J4(interfaceC3048a2, C18518c.f60318b), 7, null), "next_click_title"), 0, 0, null, interfaceC3048a, AbstractC52073a.e.f208129f << 3, 56);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48215N4(interfaceC3048a2, C18518c.f60318b), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7421b(), companion.m12806i(), interfaceC3048a2, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(1667359722);
            int i15 = 0;
            for (Object obj : propertyTypesFiltersSection.m239276a()) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                PropertyTypesFiltersSection.Button button = (PropertyTypesFiltersSection.Button) obj;
                HomeUiPrimaryButton homeUiPrimaryButton = button.getHomeUiPrimaryButton();
                interfaceC3048a2.mo12271u(1667361788);
                if (homeUiPrimaryButton == null) {
                    unit = null;
                } else {
                    C78920h.m247754h(homeUiPrimaryButton, function23, C3519q2.m15206a(Modifier.INSTANCE, "more_properties_button"), interfaceC3048a2, 384, 0);
                    unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1667361435);
                if (unit != null || (homeUiSecondaryButton = button.getHomeUiSecondaryButton()) == null) {
                    function22 = function2;
                } else {
                    interfaceC3048a2.mo12271u(2031201452);
                    if (propertyTypesGridConfiguration.getShowBackButton()) {
                        function22 = function2;
                        C78920h.m247758l(homeUiSecondaryButton, function22, C3519q2.m15206a(Modifier.INSTANCE, "go_back_button"), interfaceC3048a2, 384, 0);
                    } else {
                        function22 = function2;
                    }
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1667390665);
                if (i15 < propertyTypesFiltersSection.m239276a().size() - 1) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48143E4(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                function2 = function22;
                i15 = i16;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            PropertyTypesFiltersSection.Subheading subheading = propertyTypesFiltersSection.getSubheading();
            if (subheading != null && (egdsHeading = subheading.getEgdsHeading()) != null) {
                text = egdsHeading.getText();
            }
            String str = text;
            interfaceC3048a2.mo12271u(272313727);
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048a2, C18518c.f60318b), 7, null), "next_click_subtitle"), 0, 0, null, interfaceC3048a, AbstractC52073a.e.f208129f << 3, 56);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m909a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyTypesFilterSectionGridComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a72.g$b */
    public static final class b implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyTypesFiltersSection f1521d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f1522e;

        /* renamed from: f */
        public final /* synthetic */ Set<String> f1523f;

        /* renamed from: g */
        public final /* synthetic */ Function1<PropertyTypeAction, Unit> f1524g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(PropertyTypesFiltersSection propertyTypesFiltersSection, InterfaceC53434f1 interfaceC53434f1, Set<String> set, Function1<? super PropertyTypeAction, Unit> function1) {
            this.f1521d = propertyTypesFiltersSection;
            this.f1522e = interfaceC53434f1;
            this.f1523f = set;
            this.f1524g = function1;
        }

        /* renamed from: a */
        public final void m910a(InterfaceC2119o items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1875082156, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.properythemes.PropertyTypesFilterSectionGridComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PropertyTypesFilterSectionGridComponent.kt:164)");
            }
            List<PropertyTypesFiltersSection.FilterItem> listM239278c = this.f1521d.m239278c();
            PropertyTypesFiltersSection.FilterItem filterItem = listM239278c != null ? listM239278c.get(i14) : null;
            if (filterItem != null) {
                C21327m.m62673j(C0323g.m908r(filterItem), this.f1522e, this.f1523f, false, i14, this.f1524g, interfaceC3048a, ((i15 << 9) & 57344) | 48, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m910a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyTypesFilterSectionGridComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: a72.g$c */
    public static final class c implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f1525d;

        /* renamed from: e */
        public final /* synthetic */ PropertyTypesGridConfiguration f1526e;

        /* renamed from: f */
        public final /* synthetic */ PropertyTypesFiltersSection f1527f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f1528g;

        /* renamed from: h */
        public final /* synthetic */ Function1<ClientSideAnalytics, Unit> f1529h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, PropertyTypesGridConfiguration propertyTypesGridConfiguration, PropertyTypesFiltersSection propertyTypesFiltersSection, InterfaceC74590v interfaceC74590v, Function1<? super ClientSideAnalytics, Unit> function1) {
            this.f1525d = modifier;
            this.f1526e = propertyTypesGridConfiguration;
            this.f1527f = propertyTypesFiltersSection;
            this.f1528g = interfaceC74590v;
            this.f1529h = function1;
        }

        /* renamed from: h */
        public static final Unit m912h(PropertyTypesFiltersSection propertyTypesFiltersSection, Function1 function1, InterfaceC74590v interfaceC74590v) {
            HomeDismissAction homeDismissAction;
            HomeDismissAction.DismissAction dismissAction;
            EgdsDismissAction egdsDismissAction;
            EgdsDismissAction.Analytics analytics;
            PropertyTypesFiltersSection.DismissAction dismissAction2 = propertyTypesFiltersSection.getDismissAction();
            ClientSideAnalytics clientSideAnalytics = (dismissAction2 == null || (homeDismissAction = dismissAction2.getHomeDismissAction()) == null || (dismissAction = homeDismissAction.getDismissAction()) == null || (egdsDismissAction = dismissAction.getEgdsDismissAction()) == null || (analytics = egdsDismissAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
            if (clientSideAnalytics != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            }
            function1.invoke(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m913g(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            String label;
            HomeDismissAction homeDismissAction;
            HomeDismissAction.DismissAction dismissAction;
            EgdsDismissAction egdsDismissAction;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-357098724, i14, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.properythemes.PropertyTypesFilterSectionGridComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PropertyTypesFilterSectionGridComponent.kt:176)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(this.f1525d, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48239Q4(interfaceC3048a, C18518c.f60318b), 0.0f, this.f1526e.getPaddingValues().getBottom(), 5, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            final PropertyTypesFiltersSection propertyTypesFiltersSection = this.f1527f;
            final InterfaceC74590v interfaceC74590v = this.f1528g;
            final Function1<ClientSideAnalytics, Unit> function1 = this.f1529h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            PropertyTypesFiltersSection.DismissAction dismissAction2 = propertyTypesFiltersSection.getDismissAction();
            if (dismissAction2 == null || (homeDismissAction = dismissAction2.getHomeDismissAction()) == null || (dismissAction = homeDismissAction.getDismissAction()) == null || (egdsDismissAction = dismissAction.getEgdsDismissAction()) == null || (label = egdsDismissAction.getLabel()) == null) {
                label = "Go Back to Homepage";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(label, EnumC72105i.f289077h, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "next_click_close_label");
            interfaceC3048a.mo12271u(272372125);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(propertyTypesFiltersSection) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: a72.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C0323g.c.m912h(propertyTypesFiltersSection, function1, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048a, AbstractC72106j.c.f289105k | 48, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m913g(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m897g(@org.jetbrains.annotations.NotNull final us.PropertyTypesFiltersSection r36, @org.jetbrains.annotations.NotNull final a72.PropertyTypesGridConfiguration r37, androidx.compose.p019ui.Modifier r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super d72.PropertyTypeAction, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a72.C0323g.m897g(us.l1, a72.i, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m898h(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m899i(PropertyTypesFiltersSection propertyTypesFiltersSection, final PropertyTypesGridConfiguration propertyTypesGridConfiguration, Modifier modifier, Function2 function2, Function2 function22, InterfaceC53434f1 interfaceC53434f1, Set set, Function1 function1, InterfaceC74590v interfaceC74590v, Function1 function12, InterfaceC2100c0 LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        InterfaceC2100c0.m7824c(LazyVerticalGrid, null, new Function1() { // from class: a72.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0323g.m900j(propertyTypesGridConfiguration, (InterfaceC2121q) obj);
            }
        }, null, C76975c.m241306c(303090675, true, new a(modifier, propertyTypesFiltersSection, function2, propertyTypesGridConfiguration, function22)), 5, null);
        List<PropertyTypesFiltersSection.FilterItem> listM239278c = propertyTypesFiltersSection.m239278c();
        InterfaceC2100c0.m7825h(LazyVerticalGrid, listM239278c != null ? listM239278c.size() : 0, null, null, null, C76975c.m241306c(1875082156, true, new b(propertyTypesFiltersSection, interfaceC53434f1, set, function1)), 14, null);
        InterfaceC2100c0.m7824c(LazyVerticalGrid, null, new Function1() { // from class: a72.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0323g.m901k(propertyTypesGridConfiguration, (InterfaceC2121q) obj);
            }
        }, null, C76975c.m241306c(-357098724, true, new c(modifier, propertyTypesGridConfiguration, propertyTypesFiltersSection, interfaceC74590v, function12)), 5, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final C2099c m900j(PropertyTypesGridConfiguration propertyTypesGridConfiguration, InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(propertyTypesGridConfiguration.getGridSpan()));
    }

    /* renamed from: k */
    public static final C2099c m901k(PropertyTypesGridConfiguration propertyTypesGridConfiguration, InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(propertyTypesGridConfiguration.getGridSpan()));
    }

    /* renamed from: l */
    public static final Unit m902l(PropertyTypesFiltersSection propertyTypesFiltersSection, PropertyTypesGridConfiguration propertyTypesGridConfiguration, Modifier modifier, Function1 function1, Function2 function2, Function1 function12, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m897g(propertyTypesFiltersSection, propertyTypesGridConfiguration, modifier, function1, function2, function12, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final int m903m(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: n */
    public static final void m904n(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: o */
    public static final int m905o(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: p */
    public static final void m906p(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: q */
    public static final Unit m907q(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m906p(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m904n(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: r */
    public static final EgdsCarousel.Item m908r(@NotNull PropertyTypesFiltersSection.FilterItem filterItem) {
        Intrinsics.checkNotNullParameter(filterItem, "<this>");
        return new EgdsCarousel.Item("PropertyTypesFiltersSection", filterItem.getEgdsCardCarouselItem(), null, null, null, null, filterItem.getHomeCarouselItem());
    }
}

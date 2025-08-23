package bf2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb3.C6305f;
import cd2.AbstractC7918j1;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p519pv.ShoppingSearchCategoriesFragment;
import p658v0.C76975c;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ThematicSearchCategoryTabs.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lbf2/g;", "data", "Lkotlin/Function1;", "Lcd2/j1;", "", "interaction", "p", "(Landroidx/compose/ui/Modifier;Lbf2/g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lpv/r2$b;", "clickstreamAnalytics", "Ltz2/v;", "tracking", "h", "(Lbf2/g;Lpv/r2$b;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "currentSelectedId", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf2.p */
/* loaded from: classes19.dex */
public final class C6468p {

    /* compiled from: ThematicSearchCategoryTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bf2.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f33657d;

        /* renamed from: e */
        public final /* synthetic */ ThematicSearchCategoryTabsData f33658e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSearchCategoriesFragment.ClickstreamAnalytics f33659f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f33660g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f33661h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, ThematicSearchCategoryTabsData thematicSearchCategoryTabsData, ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f33657d = modifier;
            this.f33658e = thematicSearchCategoryTabsData;
            this.f33659f = clickstreamAnalytics;
            this.f33660g = interfaceC74590v;
            this.f33661h = function1;
        }

        /* renamed from: a */
        public final void m28071a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1305042522, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.thematiccategorycarousel.ThematicSearchCategoryTabs.<anonymous> (ThematicSearchCategoryTabs.kt:41)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(C1882e.m6778d(this.f33657d, C18516a.f60310a.m47149Po(interfaceC3048a, C18516a.f60311b), null, 2, null), null, false, 3, null), 0.0f, 1, null), "ThematicSearchCategoryCarouselContainer");
            ThematicSearchCategoryTabsData thematicSearchCategoryTabsData = this.f33658e;
            ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics = this.f33659f;
            InterfaceC74590v interfaceC74590v = this.f33660g;
            Function1<AbstractC7918j1, Unit> function1 = this.f33661h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C6468p.m28060h(thematicSearchCategoryTabsData, clickstreamAnalytics, interfaceC74590v, function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m28071a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m28060h(@NotNull final ThematicSearchCategoryTabsData data, final ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(163288786);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i15 & 1027) == 1026 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(163288786, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.thematiccategorycarousel.CategoryTabs (ThematicSearchCategoryTabs.kt:62)");
            }
            final ArrayList arrayList2 = new ArrayList();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<ShoppingSearchCategoriesFragment.Tab> listM28048a = data.m28048a();
            if (listM28048a != null) {
                for (ShoppingSearchCategoriesFragment.Tab tab : listM28048a) {
                    ShoppingSearchCategoriesFragment.OnEGDSBasicTab onEGDSBasicTab = tab.getOnEGDSBasicTab();
                    String label = onEGDSBasicTab != null ? onEGDSBasicTab.getLabel() : null;
                    if (label == null) {
                        label = "";
                    }
                    arrayList2.add(new EGDSTab(label, false, 2, null));
                    ShoppingSearchCategoriesFragment.OnEGDSBasicTab onEGDSBasicTab2 = tab.getOnEGDSBasicTab();
                    String label2 = onEGDSBasicTab2 != null ? onEGDSBasicTab2.getLabel() : null;
                    if (label2 == null) {
                        label2 = "";
                    }
                    ShoppingSearchCategoriesFragment.OnEGDSBasicTab onEGDSBasicTab3 = tab.getOnEGDSBasicTab();
                    String tabId = onEGDSBasicTab3 != null ? onEGDSBasicTab3.getTabId() : null;
                    if (tabId == null) {
                        tabId = "";
                    }
                    linkedHashMap.put(label2, tabId);
                }
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(926067944);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: bf2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6468p.m28064l();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            Object[] objArr2 = new Object[0];
            interfaceC3048aMo12172C.mo12271u(926070178);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: bf2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6468p.m28065m(data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) C81225c.m256795d(objArr2, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 6);
            Object[] objArr3 = new Object[0];
            interfaceC3048aMo12172C.mo12271u(926074016);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: bf2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6468p.m28061i(data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) C81225c.m256795d(objArr3, null, null, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 6);
            AbstractC40124b.f fVar = AbstractC40124b.f.f156122f;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CategoryCarousel");
            interfaceC3048aMo12172C.mo12271u(926083799);
            boolean zMo12268t = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) | interfaceC3048aMo12172C.mo12203Q(linkedHashMap) | interfaceC3048aMo12172C.mo12203Q(arrayList2);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: bf2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6468p.m28062j(interfaceC53449i1, interfaceC53449i13, linkedHashMap, arrayList2, interaction, interfaceC53449i12, ((Integer) obj).intValue());
                    }
                };
                arrayList = arrayList2;
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O4 = function1;
            } else {
                arrayList = arrayList2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C6305f.m27638b(fVar, arrayList, modifierM15206a, interfaceC53449i13, (Function1) objMo12199O4, interfaceC3048aMo12172C, AbstractC40124b.f.f156124h | 384, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bf2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6468p.m28063k(data, clickstreamAnalytics, tracking, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final InterfaceC53449i1 m28061i(ThematicSearchCategoryTabsData thematicSearchCategoryTabsData) {
        Integer selectedTabIndex = thematicSearchCategoryTabsData.getSelectedTabIndex();
        return C53513x2.m167685f(Integer.valueOf(selectedTabIndex != null ? selectedTabIndex.intValue() : 0), null, 2, null);
    }

    /* renamed from: j */
    public static final Unit m28062j(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Map map, List list, Function1 function1, InterfaceC53449i1 interfaceC53449i13, int i14) {
        if (!Intrinsics.m123810e(m28066n(interfaceC53449i13), interfaceC53449i1.getValue())) {
            interfaceC53449i12.setValue(Integer.valueOf(i14));
            interfaceC53449i1.setValue(map.getOrDefault(((EGDSTab) list.get(i14)).getText(), ""));
            m28067o(interfaceC53449i13, (String) interfaceC53449i1.getValue());
            function1.invoke(new AbstractC7918j1.ThematicSearchCategoryClick((String) interfaceC53449i1.getValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m28063k(ThematicSearchCategoryTabsData thematicSearchCategoryTabsData, ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m28060h(thematicSearchCategoryTabsData, clickstreamAnalytics, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final InterfaceC53449i1 m28064l() {
        return C53513x2.m167685f("", null, 2, null);
    }

    /* renamed from: m */
    public static final InterfaceC53449i1 m28065m(ThematicSearchCategoryTabsData thematicSearchCategoryTabsData) {
        String selectedTabID = thematicSearchCategoryTabsData.getSelectedTabID();
        if (selectedTabID == null) {
            selectedTabID = "";
        }
        return C53513x2.m167685f(selectedTabID, null, 2, null);
    }

    /* renamed from: n */
    public static final String m28066n(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final void m28067o(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: p */
    public static final void m28068p(Modifier modifier, @NotNull final ThematicSearchCategoryTabsData data, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1268617249);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1268617249, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.thematiccategorycarousel.ThematicSearchCategoryTabs (ThematicSearchCategoryTabs.kt:31)");
            }
            List<ShoppingSearchCategoriesFragment.Tab> listM28048a = data.m28048a();
            if (listM28048a == null || listM28048a.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bf2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C6468p.m28069q(modifier2, data, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ShoppingSearchCategoriesFragment.ClickstreamAnalytics clickstreamAnalytics = data.getClickstreamAnalytics();
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-258349602);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-258310883);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            C24469a.m72288b(eGDSColorThemeM63419a, null, false, C76975c.m241308e(1305042522, true, new a(modifier2, data, clickstreamAnalytics, tracking, interaction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: bf2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6468p.m28070r(modifier2, data, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m28069q(Modifier modifier, ThematicSearchCategoryTabsData thematicSearchCategoryTabsData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28068p(modifier, thematicSearchCategoryTabsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m28070r(Modifier modifier, ThematicSearchCategoryTabsData thematicSearchCategoryTabsData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m28068p(modifier, thematicSearchCategoryTabsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

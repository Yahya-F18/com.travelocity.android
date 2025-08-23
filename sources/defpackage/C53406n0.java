package defpackage;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import defpackage.C53406n0;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.EGDSHeadingFragment;
import qr1.C62963h;
import re.CompareSectionFragment;
import re.LodgingCompareFeaturesCardFragment;
import s72.C68028d;
import s72.C68031g;
import s72.C68032h;
import s72.C68039o;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import vq1.C78233p;
import yq2.C85950d;

/* compiled from: ShoppingCompareFeatureCard.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lyq2/d;", "compareTableViewModel", "", "e", "(Lyq2/d;Landroidx/compose/runtime/a;I)V", "Lre/wi$c;", "featuresCard", "i", "(Lre/wi$c;Landroidx/compose/runtime/a;I)V", "shopping-compare_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0 */
/* loaded from: classes2.dex */
public final class C53406n0 {

    /* compiled from: ShoppingCompareFeatureCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCompareFeaturesCardFragment f214110d;

        /* renamed from: e */
        public final /* synthetic */ CompareSectionFragment.FeaturesCard f214111e;

        public a(LodgingCompareFeaturesCardFragment lodgingCompareFeaturesCardFragment, CompareSectionFragment.FeaturesCard featuresCard) {
            this.f214110d = lodgingCompareFeaturesCardFragment;
            this.f214111e = featuresCard;
        }

        /* renamed from: a */
        public final void m167355a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1216821439, i14, -1, "CompareFeaturesCard.<anonymous> (ShoppingCompareFeatureCard.kt:65)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            LodgingCompareFeaturesCardFragment lodgingCompareFeaturesCardFragment = this.f214110d;
            CompareSectionFragment.FeaturesCard featuresCard = this.f214111e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            LodgingCompareFeaturesCardFragment.Heading heading = lodgingCompareFeaturesCardFragment.getHeading();
            EGDSHeadingFragment eGDSHeadingFragment = heading != null ? heading.getEGDSHeadingFragment() : null;
            interfaceC3048a.mo12271u(-654469037);
            if (eGDSHeadingFragment != null) {
                C18465v0.m46468a(eGDSHeadingFragment.getText(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 60);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-654458816);
            if (featuresCard != null) {
                C53406n0.m167352i(featuresCard, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m167355a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingCompareFeatureCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n0$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CompareSectionFragment.FeaturesCard f214117d;

        public b(CompareSectionFragment.FeaturesCard featuresCard) {
            this.f214117d = featuresCard;
        }

        /* renamed from: h */
        public static final Unit m167366h(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m167367g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-546188032, i14, -1, "FeatureContent.<anonymous> (ShoppingCompareFeatureCard.kt:95)");
            }
            LodgingCompareFeaturesCardFragment.List list = this.f214117d.getLodgingCompareFeaturesCardFragment().getList();
            List<LodgingCompareFeaturesCardFragment.ListItem> listM202196a = list != null ? list.m202196a() : null;
            if (listM202196a != null) {
                for (LodgingCompareFeaturesCardFragment.ListItem listItem : listM202196a) {
                    final String text = listItem.getEgdsTextIconListItem().getText();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a2.mo12271u(135491038);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(text);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: o0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C53406n0.b.m167366h(text, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM241495c);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    Icon icon = listItem.getEgdsTextIconListItem().getIcon().getIcon();
                    Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048a2, 48, 0);
                    interfaceC3048a2.mo12271u(-1039594489);
                    if (numM195972m != null) {
                        C18470y.m46503d(numM195972m.intValue(), C68031g.m213507b(icon.getSize()), C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), 0.0f, 11, null), null, C68032h.m213511b(icon.getTheme()).m187179b(interfaceC3048a2, 0), interfaceC3048a2, 0, 8);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    C18465v0.m46468a(text, new AbstractC52073a.d(null, C68028d.m213499c(listItem.getEgdsTextIconListItem().getStyle()), 0, null, 13, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.d.f208128f << 3, 60);
                    interfaceC3048a.mo12244l();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m167367g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m167348e(@NotNull final C85950d compareTableViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(compareTableViewModel, "compareTableViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1374862318);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(compareTableViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1374862318, i15, -1, "CompareFeaturesCard (ShoppingCompareFeatureCard.kt:36)");
            }
            CompareSectionFragment.FeaturesCard featuresCard = compareTableViewModel.getFeaturesCard();
            if (featuresCard == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53406n0.m167349f(compareTableViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            LodgingCompareFeaturesCardFragment lodgingCompareFeaturesCardFragment = featuresCard.getLodgingCompareFeaturesCardFragment();
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-454254203);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(compareTableViewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53406n0.m167350g(compareTableViewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(-1216821439, true, new a(lodgingCompareFeaturesCardFragment, featuresCard), interfaceC3048aMo12172C, 54)), C68039o.m213525e(lodgingCompareFeaturesCardFragment.getBackgroundTheme()), null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C78233p.m245735z(modifierM7350m, "compare_features_card.presented", null, true, false, false, null, (Function0) objMo12199O, 34, null), "CompareFeaturesCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53406n0.m167351h(compareTableViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m167349f(C85950d c85950d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167348e(c85950d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m167350g(C85950d c85950d) {
        c85950d.m269878F3();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m167351h(C85950d c85950d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167348e(c85950d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m167352i(final CompareSectionFragment.FeaturesCard featuresCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-416747707);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(featuresCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-416747707, i15, -1, "FeatureContent (ShoppingCompareFeatureCard.kt:87)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i16);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C1997d0.m7318a(modifierM7352o, c2008g.m7435p(fM48128C5, companion.m12808k()), c2008g.m7436q(c18518c.m48120B5(interfaceC3048aMo12172C, i16), companion.m12809l()), 0, 0, null, C76975c.m241308e(-546188032, true, new b(featuresCard), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53406n0.m167353j(featuresCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m167353j(CompareSectionFragment.FeaturesCard featuresCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167352i(featuresCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

package n72;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.search.utils.Key;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import j72.AbstractC36213a;
import k72.C38802a0;
import ke.UiPrimaryButton;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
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
import l72.InterfaceC43220i;
import lt.ArticleByIDContent;
import lt.HelpArticleSearchBarContent;
import n72.C53834v;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;
import p423m3.C46032e2;
import qr1.C62963h;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: HelpArticleSearchBar.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006#²\u0006\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010!\u001a\u0004\u0018\u00010 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/k$b;", "state", "", "initialSearchInput", "Ll72/i;", "actionHandler", "", "s", "(Ln0/d3;Ljava/lang/String;Ll72/i;Landroidx/compose/runtime/a;II)V", "Llt/z1$a;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "onChange", "p", "(Llt/z1$a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Llt/z1$b;", "Lkotlin/Function0;", "onClick", "n", "(Llt/z1$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "O", "(Landroidx/compose/runtime/a;I)Ln0/d3;", "I", "(Landroidx/compose/runtime/a;I)V", Key.SEARCH_INPUT, "showSearchResult", "showArticles", "Lj72/a;", "articleSearchType", "isImeVisible", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n72.v */
/* loaded from: classes19.dex */
public final class C53834v {

    /* compiled from: HelpArticleSearchBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n72.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f215801d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<AbstractC36213a> f215802e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f215803f;

        public a(InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<AbstractC36213a> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            this.f215801d = interfaceC53449i1;
            this.f215802e = interfaceC53449i12;
            this.f215803f = interfaceC53449i13;
        }

        /* renamed from: h */
        public static final Unit m168732h(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC36213a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C53834v.m168726v(interfaceC53449i1, it);
            C53834v.m168693H(interfaceC53449i12, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m168733g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(331516964, i14, -1, "com.eg.shareduicomponents.helpcenter.search.HelpCenterSearch.<anonymous>.<anonymous> (HelpArticleSearchBar.kt:95)");
            }
            String strM168724t = C53834v.m168724t(this.f215801d);
            if (strM168724t == null) {
                strM168724t = "";
            }
            String str = strM168724t;
            interfaceC3048a.mo12271u(1858131332);
            final InterfaceC53449i1<AbstractC36213a> interfaceC53449i1 = this.f215802e;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f215803f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: n72.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53834v.a.m168732h(interfaceC53449i1, interfaceC53449i12, (AbstractC36213a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C53837y.m168738b(null, str, null, null, null, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, 805306368, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168733g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HelpArticleSearchBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n72.v$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<AbstractC36213a> f215804d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC43220i f215805e;

        public b(InterfaceC53449i1<AbstractC36213a> interfaceC53449i1, InterfaceC43220i interfaceC43220i) {
            this.f215804d = interfaceC53449i1;
            this.f215805e = interfaceC43220i;
        }

        /* renamed from: h */
        public static final Unit m168735h(ArticleByIDContent.HelpArticleClickStreamAnalytics it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m168736g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1061746573, i14, -1, "com.eg.shareduicomponents.helpcenter.search.HelpCenterSearch.<anonymous> (HelpArticleSearchBar.kt:121)");
            }
            AbstractC36213a abstractC36213aM168725u = C53834v.m168725u(this.f215804d);
            if (abstractC36213aM168725u != null) {
                InterfaceC43220i interfaceC43220i = this.f215805e;
                interfaceC3048a.mo12271u(1858169580);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: n72.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53834v.b.m168735h((ArticleByIDContent.HelpArticleClickStreamAnalytics) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C38802a0.m115996f(abstractC36213aM168725u, (Function1) objMo12199O, interfaceC43220i, interfaceC3048a, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168736g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"n72/v$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n72.v$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ View f215806a;

        /* renamed from: b */
        public final /* synthetic */ ViewTreeObserver.OnPreDrawListener f215807b;

        public c(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f215806a = view;
            this.f215807b = onPreDrawListener;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f215806a.getViewTreeObserver().removeOnPreDrawListener(this.f215807b);
        }
    }

    /* renamed from: A */
    public static final Unit m168686A(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m168691F(interfaceC53449i1, Boolean.FALSE);
        m168726v(interfaceC53449i12, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m168687B(InterfaceC53449i1 interfaceC53449i1) {
        m168693H(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m168688C(InterfaceC53449i1 interfaceC53449i1) {
        m168693H(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m168689D(InterfaceC53426d3 interfaceC53426d3, String str, InterfaceC43220i interfaceC43220i, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m168723s(interfaceC53426d3, str, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Boolean m168690E(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: F */
    public static final void m168691F(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
        interfaceC53449i1.setValue(bool);
    }

    /* renamed from: G */
    public static final boolean m168692G(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: H */
    public static final void m168693H(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: I */
    public static final void m168694I(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1842469530);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1842469530, i14, -1, "com.eg.shareduicomponents.helpcenter.search.HelpCenterSearchLoading (HelpArticleSearchBar.kt:208)");
            }
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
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
            C18449p0.m46231a(EnumC21643f.f74848f, EnumC21639b.f74831e, new AbstractC21638a.FillMaximumSize(0.0f, 1, null), interfaceC3048aMo12172C, (AbstractC21638a.FillMaximumSize.f74825b << 6) | 54, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n72.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53834v.m168695J(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m168695J(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168694I(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: O */
    public static final InterfaceC53426d3<Boolean> m168700O(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1352838775);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1352838775, i14, -1, "com.eg.shareduicomponents.helpcenter.search.keyboardAsState (HelpArticleSearchBar.kt:189)");
        }
        final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        interfaceC3048a.mo12271u(-395649524);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Object objMo12231e = interfaceC3048a.mo12231e(C3448c1.m14940u());
        interfaceC3048a.mo12271u(-395646550);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(view);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: n72.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C53834v.m168703R(view, interfaceC53449i1, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(objMo12231e, (Function1) objMo12199O2, interfaceC3048a, 0);
        InterfaceC53426d3<Boolean> interfaceC53426d3M167631r = C53493s2.m167631r(Boolean.valueOf(m168701P(interfaceC53449i1)), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    /* renamed from: P */
    public static final boolean m168701P(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Q */
    public static final void m168702Q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: R */
    public static final InterfaceC53418c0 m168703R(final View view, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: n72.k
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return C53834v.m168704S(view, interfaceC53449i1);
            }
        };
        view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        return new c(view, onPreDrawListener);
    }

    /* renamed from: S */
    public static final boolean m168704S(View view, InterfaceC53449i1 interfaceC53449i1) {
        C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
        boolean z14 = false;
        if (c46032e2M144965F != null && c46032e2M144965F.m145189r(C46032e2.l.m145237d())) {
            z14 = true;
        }
        m168702Q(interfaceC53449i1, z14);
        return true;
    }

    /* renamed from: n */
    public static final void m168718n(@NotNull final HelpArticleSearchBarContent.SearchButton data, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-784433553);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-784433553, i15, -1, "com.eg.shareduicomponents.helpcenter.search.HelpArticleSearchButton (HelpArticleSearchBar.kt:175)");
            }
            UiPrimaryButton.Icon icon2 = data.getUiPrimaryButton().getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1887483151);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340257k), new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null), null, false, false, false, null, 124, null), onClick, C3519q2.m15206a(Modifier.INSTANCE, "Search Button"), null, interfaceC3048aMo12172C, (i15 & 112) | 384, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n72.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53834v.m168719o(data, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m168719o(HelpArticleSearchBarContent.SearchButton searchButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168718n(searchButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168720p(@org.jetbrains.annotations.NotNull final lt.HelpArticleSearchBarContent.SearchBar r26, androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n72.C53834v.m168720p(lt.z1$a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m168721q(InterfaceC53449i1 interfaceC53449i1, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m168722r(HelpArticleSearchBarContent.SearchBar searchBar, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m168720p(searchBar, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168723s(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p358jt.HelpCenterSearchBarQuery.Data>> r28, java.lang.String r29, @org.jetbrains.annotations.NotNull final l72.InterfaceC43220i r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 989
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n72.C53834v.m168723s(n0.d3, java.lang.String, l72.i, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final String m168724t(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: u */
    public static final AbstractC36213a m168725u(InterfaceC53449i1<AbstractC36213a> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: v */
    public static final void m168726v(InterfaceC53449i1<AbstractC36213a> interfaceC53449i1, AbstractC36213a abstractC36213a) {
        interfaceC53449i1.setValue(abstractC36213a);
    }

    /* renamed from: w */
    public static final void m168727w(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: x */
    public static final Unit m168728x(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m168727w(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m168729y(InterfaceC53449i1 interfaceC53449i1) {
        m168691F(interfaceC53449i1, Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m168730z(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m168691F(interfaceC53449i1, Boolean.FALSE);
        m168726v(interfaceC53449i12, null);
        return Unit.f159932a;
    }
}

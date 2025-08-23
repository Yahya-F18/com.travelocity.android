package h32;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3330n0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import db3.EGDSColorTheme;
import h32.AbstractC31281d;
import h32.C31280c0;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.UUID;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p749xq.PackagesStaticCrossSellQuery;
import p819zq.CrossSellLegalDisclaimerDialogFragment;
import p819zq.CrossSellMessageItemFragment;
import p819zq.EgdsActionDialogFooterFragment;
import p819zq.PackageUIActionDialogFooterButton;
import p819zq.PackageUIButtonFragment;
import q30.UILinkActionFragment;
import re.EgdsButtonFragment;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: PackageStaticCrossSellCardLoaded.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0013\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a<\u0010\u001c\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f²\u0006\u000e\u0010\u001e\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lxq/b$k;", "data", "Lkotlin/Function1;", "Lh32/d;", "", "interaction", "Landroidx/compose/ui/Modifier;", "modifier", "t", "(Lxq/b$k;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lzq/z1;", "packageUIButtonFragment", "", "hasColorTheme", "G", "(Lzq/z1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "Lzq/b0;", "crossSellMessageItemFragment", "isHeader", Defaults.ABLY_VERSION_PARAM, "(Lzq/b0;ZLandroidx/compose/runtime/a;II)V", "Lzq/q;", "crossSellDialogFragment", "Lke/l;", "Lkotlin/ParameterName;", "name", "analytics", "onDismiss", "L", "(Lzq/q;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "showDialog", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h32.c0 */
/* loaded from: classes19.dex */
public final class C31280c0 {

    /* compiled from: PackageStaticCrossSellCardLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h32.c0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f117169d;

        /* renamed from: e */
        public final /* synthetic */ PackagesStaticCrossSellQuery.SearchResultListing f117170e;

        /* renamed from: f */
        public final /* synthetic */ Boolean f117171f;

        /* renamed from: g */
        public final /* synthetic */ PackagesStaticCrossSellQuery.CrossSell1 f117172g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f117173h;

        /* renamed from: i */
        public final /* synthetic */ PackagesStaticCrossSellQuery.Graphic f117174i;

        /* renamed from: j */
        public final /* synthetic */ CrossSellMessageItemFragment f117175j;

        /* renamed from: k */
        public final /* synthetic */ List<PackagesStaticCrossSellQuery.MessageItem> f117176k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC31281d, Unit> f117177l;

        /* renamed from: m */
        public final /* synthetic */ EGDSColorTheme f117178m;

        /* compiled from: PackageStaticCrossSellCardLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: h32.c0$a$a, reason: collision with other inner class name */
        public static final class C89740a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f117179d;

            /* renamed from: e */
            public final /* synthetic */ PackagesStaticCrossSellQuery.Graphic f117180e;

            /* renamed from: f */
            public final /* synthetic */ CrossSellMessageItemFragment f117181f;

            /* renamed from: g */
            public final /* synthetic */ List<PackagesStaticCrossSellQuery.MessageItem> f117182g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC31281d, Unit> f117183h;

            /* renamed from: i */
            public final /* synthetic */ EGDSColorTheme f117184i;

            /* JADX WARN: Multi-variable type inference failed */
            public C89740a(Modifier modifier, PackagesStaticCrossSellQuery.Graphic graphic, CrossSellMessageItemFragment crossSellMessageItemFragment, List<PackagesStaticCrossSellQuery.MessageItem> list, Function1<? super AbstractC31281d, Unit> function1, EGDSColorTheme eGDSColorTheme) {
                this.f117179d = modifier;
                this.f117180e = graphic;
                this.f117181f = crossSellMessageItemFragment;
                this.f117182g = list;
                this.f117183h = function1;
                this.f117184i = eGDSColorTheme;
            }

            /* renamed from: h */
            public static final Unit m93266h(InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f159932a;
            }

            /* JADX WARN: Type inference failed for: r6v2 */
            /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r6v4 */
            /* renamed from: g */
            public final void m93267g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                ?? r64;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1029795767, i14, -1, "com.eg.shareduicomponents.flights.crossSell.PackageStaticCrossSellCardLoaded.<anonymous>.<anonymous> (PackageStaticCrossSellCardLoaded.kt:90)");
                }
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                C2008g.e eVarM7435p = c2008g.m7435p(fM48120B5, companion.m12808k());
                InterfaceC3070c.c cVarM12806i = companion.m12806i();
                Modifier modifierM7352o = C1998d1.m7352o(this.f117179d, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48517z5(interfaceC3048a, i15), 4, null);
                PackagesStaticCrossSellQuery.Graphic graphic = this.f117180e;
                CrossSellMessageItemFragment crossSellMessageItemFragment = this.f117181f;
                List<PackagesStaticCrossSellQuery.MessageItem> list = this.f117182g;
                Function1<AbstractC31281d, Unit> function1 = this.f117183h;
                EGDSColorTheme eGDSColorTheme = this.f117184i;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12806i, interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
                interfaceC3048a.mo12271u(253759232);
                if (uIGraphicFragment == null) {
                    r64 = 0;
                } else {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(-887786727);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: h32.b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C31280c0.a.C89740a.m93266h((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    r64 = 0;
                    C31300m0.m93293m(uIGraphicFragment, C77028m.m241495c(companion3, (Function1) objMo12199O), true, interfaceC3048a, 384, 0);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM7352o2 = C1998d1.m7352o(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 11, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a, i15)), companion.m12808k(), interfaceC3048a, r64);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, r64);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C31280c0.m93257v(crossSellMessageItemFragment, r64, interfaceC3048a, r64, 2);
                interfaceC3048a.mo12271u(-887769478);
                for (PackagesStaticCrossSellQuery.MessageItem messageItem : list) {
                    if (messageItem.getCrossSellMessageItemFragment() != null) {
                        interfaceC3048a.mo12271u(-380058256);
                        C31280c0.m93257v(messageItem.getCrossSellMessageItemFragment(), r64, interfaceC3048a, 48, r64);
                        interfaceC3048a.mo12262r();
                    } else if (messageItem.getPackageUIButtonFragment() != null) {
                        interfaceC3048a.mo12271u(-380050766);
                        C31280c0.m93224G(messageItem.getPackageUIButtonFragment(), function1, eGDSColorTheme != null ? true : r64, interfaceC3048a, r64);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(1103605005);
                        interfaceC3048a.mo12262r();
                    }
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m93267g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC74590v interfaceC74590v, PackagesStaticCrossSellQuery.SearchResultListing searchResultListing, Boolean bool, PackagesStaticCrossSellQuery.CrossSell1 crossSell1, Modifier modifier, PackagesStaticCrossSellQuery.Graphic graphic, CrossSellMessageItemFragment crossSellMessageItemFragment, List<PackagesStaticCrossSellQuery.MessageItem> list, Function1<? super AbstractC31281d, Unit> function1, EGDSColorTheme eGDSColorTheme) {
            this.f117169d = interfaceC74590v;
            this.f117170e = searchResultListing;
            this.f117171f = bool;
            this.f117172g = crossSell1;
            this.f117173h = modifier;
            this.f117174i = graphic;
            this.f117175j = crossSellMessageItemFragment;
            this.f117176k = list;
            this.f117177l = function1;
            this.f117178m = eGDSColorTheme;
        }

        /* renamed from: h */
        public static final Unit m93263h(InterfaceC74590v interfaceC74590v, PackagesStaticCrossSellQuery.SearchResultListing searchResultListing) {
            C68042r.m213549l(interfaceC74590v, searchResultListing.getImpressionAnalytics().getClientSideAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93264g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1595399304, i14, -1, "com.eg.shareduicomponents.flights.crossSell.PackageStaticCrossSellCardLoaded.<anonymous> (PackageStaticCrossSellCardLoaded.kt:75)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC3048a.mo12271u(1512514877);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f117169d) | interfaceC3048a.mo12203Q(this.f117170e);
            final InterfaceC74590v interfaceC74590v = this.f117169d;
            final PackagesStaticCrossSellQuery.SearchResultListing searchResultListing = this.f117170e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: h32.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31280c0.a.m93263h(interfaceC74590v, searchResultListing);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1029795767, true, new C89740a(this.f117173h, this.f117174i, this.f117175j, this.f117176k, this.f117177l, this.f117178m), interfaceC3048a, 54), 2, null), C31279c.m93217a(this.f117172g.getTheme()), null, null, Intrinsics.m123810e(this.f117171f, Boolean.TRUE) ? EnumC68178c.f272728e : EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C78233p.m245735z(modifierM7573h, string, null, false, false, false, null, (Function0) objMo12199O, 62, null), "CROSS_SELL_CARD"), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93264g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m93218A(CrossSellMessageItemFragment crossSellMessageItemFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, crossSellMessageItemFragment.getCrossSellMessage());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final int m93219B(InterfaceC3330n0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo13994p0();
    }

    /* renamed from: C */
    public static final Unit m93220C(InterfaceC74590v interfaceC74590v, CrossSellLegalDisclaimerDialogFragment crossSellLegalDisclaimerDialogFragment, InterfaceC53449i1 interfaceC53449i1) {
        if (!m93259x(interfaceC53449i1)) {
            m93260y(interfaceC53449i1, true);
        }
        C68042r.m213549l(interfaceC74590v, crossSellLegalDisclaimerDialogFragment.getAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final int m93221D(InterfaceC3330n0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo13994p0();
    }

    /* renamed from: E */
    public static final Unit m93222E(CrossSellMessageItemFragment crossSellMessageItemFragment, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m93257v(crossSellMessageItemFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m93223F(CrossSellMessageItemFragment crossSellMessageItemFragment, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m93257v(crossSellMessageItemFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m93224G(final PackageUIButtonFragment packageUIButtonFragment, @NotNull final Function1<? super AbstractC31281d, Unit> interaction, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1060960221);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(packageUIButtonFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1060960221, i15, -1, "com.eg.shareduicomponents.flights.crossSell.PackageStaticCrossSellCardUIButton (PackageStaticCrossSellCardLoaded.kt:142)");
            }
            if (packageUIButtonFragment == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h32.z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C31280c0.m93225H(packageUIButtonFragment, interaction, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            final EgdsButtonFragment egdsButtonFragment = packageUIButtonFragment.getButton().getEgdsButtonFragment();
            final UILinkActionFragment uILinkActionFragment = packageUIButtonFragment.getAction().getUILinkActionFragment();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(z14 ? new AbstractC82441k.Secondary(EnumC82438h.f340252f) : new AbstractC82441k.Primary(EnumC82438h.f340252f), null, egdsButtonFragment.getPrimary(), false, false, false, null, 114, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-892624380);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsButtonFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: h32.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31280c0.m93226I(egdsButtonFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "CROSS_SELL_CARD_BUTTON");
            interfaceC3048aMo12172C.mo12271u(-892619091);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(uILinkActionFragment) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: h32.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31280c0.m93227J(uILinkActionFragment, interaction, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: h32.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31280c0.m93228K(packageUIButtonFragment, interaction, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m93225H(PackageUIButtonFragment packageUIButtonFragment, Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93224G(packageUIButtonFragment, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m93226I(EgdsButtonFragment egdsButtonFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = egdsButtonFragment.getAccessibility();
        if (accessibility == null && (accessibility = egdsButtonFragment.getPrimary()) == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m93227J(UILinkActionFragment uILinkActionFragment, Function1 function1, InterfaceC74590v interfaceC74590v) {
        if (uILinkActionFragment != null) {
            function1.invoke(new AbstractC31281d.a(uILinkActionFragment));
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(uILinkActionFragment.getAnalytics().getLinkName(), uILinkActionFragment.getAnalytics().getReferrerId(), vr0.f205000g));
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m93228K(PackageUIButtonFragment packageUIButtonFragment, Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93224G(packageUIButtonFragment, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m93229L(final CrossSellLegalDisclaimerDialogFragment crossSellLegalDisclaimerDialogFragment, @NotNull final Function1<? super ClientSideAnalytics, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CrossSellLegalDisclaimerDialogFragment.Dialog dialog;
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes;
        PackageUIActionDialogFooterButton packageUIActionDialogFooterButton;
        PackageUIActionDialogFooterButton packageUIActionDialogFooterButton2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-582196349);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(crossSellLegalDisclaimerDialogFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-582196349, i15, -1, "com.eg.shareduicomponents.flights.crossSell.ShowCrossSellDisclaimerDialog (PackageStaticCrossSellCardLoaded.kt:247)");
            }
            if (crossSellLegalDisclaimerDialogFragment == null || (dialog = crossSellLegalDisclaimerDialogFragment.getDialog()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h32.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C31280c0.m93230M(crossSellLegalDisclaimerDialogFragment, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EgdsActionDialogFooterFragment.OnEGDSInlineDialogFooter onEGDSInlineDialogFooter = dialog.getFooter().getEgdsActionDialogFooterFragment().getOnEGDSInlineDialogFooter();
            EgdsActionDialogFooterFragment.OnEGDSStackedDialogFooter onEGDSStackedDialogFooter = dialog.getFooter().getEgdsActionDialogFooterFragment().getOnEGDSStackedDialogFooter();
            CrossSellLegalDisclaimerDialogFragment.CloseAnalytics closeAnalytics = dialog.getCloseAnalytics();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes2 = null;
            final ClientSideAnalytics clientSideAnalytics = closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null;
            if (onEGDSInlineDialogFooter != null) {
                interfaceC3048aMo12172C.mo12271u(-2129847903);
                EgdsActionDialogFooterFragment.Button1 button1 = (EgdsActionDialogFooterFragment.Button1) CollectionsKt.firstOrNull(onEGDSInlineDialogFooter.m277521a());
                String primary = (button1 == null || (packageUIActionDialogFooterButton2 = button1.getPackageUIActionDialogFooterButton()) == null) ? null : packageUIActionDialogFooterButton2.getPrimary();
                interfaceC3048aMo12172C.mo12271u(-2129845109);
                if (primary != null) {
                    interfaceC3048aMo12172C.mo12271u(1015875737);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 112) == 32);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: h32.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C31280c0.m93231N(clientSideAnalytics, onDismiss);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    eGDSDialogButtonAttributes2 = new EGDSDialogButtonAttributes(primary, true, (Function0) objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (eGDSDialogButtonAttributes2 != null) {
                    interfaceC3048aMo12172C.mo12271u(-2129836519);
                    if (crossSellLegalDisclaimerDialogFragment.m277679b() != null && (!r1.isEmpty())) {
                        String string = ((String) CollectionsKt.m123361v0(crossSellLegalDisclaimerDialogFragment.m277679b())).toString();
                        EnumC46643c enumC46643c = EnumC46643c.f187444e;
                        EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes2};
                        interfaceC3048aMo12172C.mo12271u(1015889913);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 112) == 32);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: h32.n
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C31280c0.m93232O(clientSideAnalytics, onDismiss);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18450q.m46268e(string, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O2, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (onEGDSStackedDialogFooter != null) {
                interfaceC3048aMo12172C.mo12271u(-2129820345);
                EgdsActionDialogFooterFragment.Button button = (EgdsActionDialogFooterFragment.Button) CollectionsKt.firstOrNull(onEGDSStackedDialogFooter.m277522a());
                String primary2 = (button == null || (packageUIActionDialogFooterButton = button.getPackageUIActionDialogFooterButton()) == null) ? null : packageUIActionDialogFooterButton.getPrimary();
                interfaceC3048aMo12172C.mo12271u(-2129817589);
                if (primary2 == null) {
                    eGDSDialogButtonAttributes = null;
                } else {
                    interfaceC3048aMo12172C.mo12271u(1015903257);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 112) == 32);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: h32.o
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C31280c0.m93233P(clientSideAnalytics, onDismiss);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary2, true, (Function0) objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (eGDSDialogButtonAttributes != null) {
                    interfaceC3048aMo12172C.mo12271u(-2129808992);
                    if (crossSellLegalDisclaimerDialogFragment.m277679b() != null && (!r1.isEmpty())) {
                        List<String> listM277679b = crossSellLegalDisclaimerDialogFragment.m277679b();
                        String strValueOf = String.valueOf(listM277679b != null ? (String) CollectionsKt.firstOrNull(listM277679b) : null);
                        EGDSDialogButtonAttributes eGDSDialogButtonAttributes3 = eGDSDialogButtonAttributes;
                        EnumC46643c enumC46643c2 = EnumC46643c.f187444e;
                        EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = {eGDSDialogButtonAttributes3};
                        interfaceC3048aMo12172C.mo12271u(1015917657);
                        boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 112) == 32);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: h32.p
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C31280c0.m93234Q(clientSideAnalytics, onDismiss);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18450q.m46268e(strValueOf, enumC46643c2, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O4, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1599125359);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: h32.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31280c0.m93235R(crossSellLegalDisclaimerDialogFragment, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m93230M(CrossSellLegalDisclaimerDialogFragment crossSellLegalDisclaimerDialogFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93229L(crossSellLegalDisclaimerDialogFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m93231N(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m93232O(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m93233P(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m93234Q(ClientSideAnalytics clientSideAnalytics, Function1 function1) {
        if (clientSideAnalytics != null) {
            function1.invoke(clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m93235R(CrossSellLegalDisclaimerDialogFragment crossSellLegalDisclaimerDialogFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93229L(crossSellLegalDisclaimerDialogFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93255t(@org.jetbrains.annotations.NotNull final p749xq.PackagesStaticCrossSellQuery.SearchResultListing r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super h32.AbstractC31281d, kotlin.Unit> r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h32.C31280c0.m93255t(xq.b$k, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m93256u(PackagesStaticCrossSellQuery.SearchResultListing searchResultListing, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93255t(searchResultListing, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93257v(final p819zq.CrossSellMessageItemFragment r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h32.C31280c0.m93257v(zq.b0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final InterfaceC53449i1 m93258w() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: x */
    public static final boolean m93259x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m93260y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m93261z(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        m93260y(interfaceC53449i1, false);
        C68042r.m213549l(interfaceC74590v, analytics);
        return Unit.f159932a;
    }
}

package pm2;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3138t;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.packages.psr.common.MapConstants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import gd3.EGDSIconSpotlightAttributes;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContent;
import p214em.ShoppingProductContentItem;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p681vt.ProductHighlight;
import p794z.C86415f;
import pc3.EnumC59868b;
import pm2.C60594w;
import qr1.C62963h;
import rm2.C65726a;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import sl2.C69287u0;
import sl2.C69291v1;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;

/* compiled from: HighlightsModule.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u0017\u001a'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lvt/a;", "productHighlight", "", "isTablet", "", "T", "(Landroidx/compose/ui/Modifier;Lvt/a;ZLandroidx/compose/runtime/a;II)V", "H", "(Lvt/a;ZLandroidx/compose/runtime/a;I)V", "A", "(Lvt/a;Landroidx/compose/runtime/a;I)V", "Lem/i1;", "highlight", "x", "(Lem/i1;Landroidx/compose/runtime/a;I)V", "Li2/j;", "textAlign", "s", "(Lem/i1;ILandroidx/compose/runtime/a;II)V", "isTabletMode", "F", "(Landroidx/compose/ui/Modifier;Lvt/a;ZLandroidx/compose/runtime/a;I)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "P", "(ILvt/a;Landroidx/compose/runtime/a;I)V", "J", "highlights", "addSpacer", Defaults.ABLY_VERSION_PARAM, "(Lem/i1;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "minHeight", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pm2.w */
/* loaded from: classes2.dex */
public final class C60594w {

    /* compiled from: HighlightsModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pm2.w$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShoppingProductContentItem f240871d;

        public a(ShoppingProductContentItem shoppingProductContentItem) {
            this.f240871d = shoppingProductContentItem;
        }

        /* renamed from: a */
        public final void m189223a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1285038553, i14, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightContentCard.<anonymous> (HighlightsModule.kt:404)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C69287u0.m216423x(C1998d1.m7351n(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15)), this.f240871d, true, C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048a, i15)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048a, 24960, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m189223a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HighlightsModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pm2.w$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f240872d;

        /* renamed from: e */
        public final /* synthetic */ int f240873e;

        /* renamed from: f */
        public final /* synthetic */ List<C3143y> f240874f;

        /* renamed from: g */
        public final /* synthetic */ ProductHighlight f240875g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC42755d f240876h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f240877i;

        /* compiled from: HighlightsModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pm2.w$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f240878d;

            /* renamed from: e */
            public final /* synthetic */ ProductHighlight f240879e;

            public a(int i14, ProductHighlight productHighlight) {
                this.f240878d = i14;
                this.f240879e = productHighlight;
            }

            /* renamed from: a */
            public final void m189231a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1873598460, i14, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightsCarouselView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HighlightsModule.kt:380)");
                }
                C60594w.m189189P(this.f240878d, this.f240879e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m189231a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(float f14, int i14, List<C3143y> list, ProductHighlight productHighlight, InterfaceC42755d interfaceC42755d, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            this.f240872d = f14;
            this.f240873e = i14;
            this.f240874f = list;
            this.f240875g = productHighlight;
            this.f240876h = interfaceC42755d;
            this.f240877i = interfaceC53449i1;
        }

        /* renamed from: k */
        public static final Unit m189227k(int i14, int i15, List list, InterfaceC3136r focusProperties) {
            Intrinsics.checkNotNullParameter(focusProperties, "$this$focusProperties");
            if (i14 < i15 - 1) {
                focusProperties.mo13080y((C3143y) list.get(i14 + 1));
            }
            if (i14 > 0) {
                focusProperties.mo13075t((C3143y) list.get(i14 - 1));
            }
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m189228m(int i14, ProductHighlight productHighlight, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, i14);
            String strM206024c = C65726a.m206024c(productHighlight, i14);
            if (strM206024c != null) {
                C77035t.m241632d0(semantics, strM206024c);
            }
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m189229n(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
            float fMo6764w = interfaceC42755d.mo6764w(C42769r.m134845f(c42769r.getPackedValue()));
            if (C42759h.m134761m(fMo6764w, C60594w.m189184K(interfaceC53449i1)) > 0) {
                C60594w.m189185L(interfaceC53449i1, fMo6764w);
            }
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m189230i(InterfaceC2082c items, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(746147787, i16, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightsCarouselView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HighlightsModule.kt:348)");
            }
            Modifier modifierM7576k = C2043r1.m7576k(C2043r1.m7557A(Modifier.INSTANCE, this.f240872d), C60594w.m189184K(this.f240877i), 0.0f, 2, null);
            interfaceC3048a.mo12271u(-746927138);
            int i17 = i16 & 112;
            boolean zMo12283y = (i17 == 32) | interfaceC3048a.mo12283y(this.f240873e) | interfaceC3048a.mo12203Q(this.f240874f);
            final int i18 = this.f240873e;
            final List<C3143y> list = this.f240874f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pm2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60594w.b.m189227k(i14, i18, list, (InterfaceC3136r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM13102a = C3144z.m13102a(C3138t.m13085a(modifierM7576k, (Function1) objMo12199O), this.f240874f.get(i14));
            interfaceC3048a.mo12271u(-746914607);
            boolean zMo12203Q = (i17 == 32) | interfaceC3048a.mo12203Q(this.f240875g);
            final ProductHighlight productHighlight = this.f240875g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pm2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60594w.b.m189228m(i14, productHighlight, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM13102a, true, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(-746902229);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f240876h);
            final InterfaceC42755d interfaceC42755d = this.f240876h;
            final InterfaceC53449i1<C42759h> interfaceC53449i1 = this.f240877i;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: pm2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60594w.b.m189229n(interfaceC42755d, interfaceC53449i1, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(1873598460, true, new a(i14, this.f240875g), interfaceC3048a, 54)), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C3351x0.m14163a(modifierM241497e, (Function1) objMo12199O3), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m189230i(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    /* renamed from: A */
    public static final void m189174A(@NotNull final ProductHighlight productHighlight, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(productHighlight, "productHighlight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1066787786);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(productHighlight) ? 4 : 2) | i14 : i14;
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1066787786, i16, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightListItemsTabletView (HighlightsModule.kt:149)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1487516468);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pm2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60594w.m189178E((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ?? r64 = 0;
            int i17 = 1;
            Object obj = null;
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ShoppingProductContent shoppingProductContentM206029h = C65726a.m206029h(productHighlight);
            List<ShoppingProductContent.Item> listM74776d = shoppingProductContentM206029h != null ? shoppingProductContentM206029h.m74776d() : null;
            interfaceC3048aMo12172C.mo12271u(-1693974858);
            if (listM74776d != null) {
                final int i18 = 0;
                for (Object obj2 : listM74776d) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    ShoppingProductContent.Item item = (ShoppingProductContent.Item) obj2;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i24 = C18518c.f60318b;
                    Modifier modifierM7559C = C2043r1.m7559C(companion3, 0.0f, c18518c.m48207M4(interfaceC3048aMo12172C, i24), i17, obj);
                    interfaceC3048aMo12172C.mo12271u(2092541035);
                    boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i18);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12283y || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: pm2.u
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return C60594w.m189176C(i18, (InterfaceC77038w) obj3);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241498f2 = C77028m.m241498f(modifierM7559C, r64, (Function1) objMo12199O2, i17, obj);
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, r64);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f2);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = item.getShoppingProductContentItem().getOnShoppingProductContentGraphicsItem();
                    interfaceC3048aMo12172C.mo12271u(-121562289);
                    if (onShoppingProductContentGraphicsItem == null) {
                        i15 = 0;
                    } else {
                        ShoppingProductContentItem.LeadingIcon leadingIcon = onShoppingProductContentGraphicsItem.getLeadingIcon();
                        String id4 = (leadingIcon == null || (icon = leadingIcon.getIcon()) == null) ? null : icon.getId();
                        interfaceC3048aMo12172C.mo12271u(-121560914);
                        Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(-121559548);
                        if (numM195972m == null) {
                            i15 = 0;
                        } else {
                            int iIntValue = numM195972m.intValue();
                            Modifier modifierM15206a = C3519q2.m15206a(companion3, "productContentSectionHeaderIcon");
                            interfaceC3048aMo12172C.mo12271u(-2079846200);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new Function1() { // from class: pm2.v
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return C60594w.m189175B((InterfaceC77038w) obj3);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            i15 = 0;
                            C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, null, EnumC59868b.f237987i, 6, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O3), interfaceC3048aMo12172C, 0, 0);
                            Unit unit = Unit.f159932a;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7574i(companion3, c18518c.m48517z5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, i15);
                    m189215s(item.getShoppingProductContentItem(), C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, i15, i15);
                    interfaceC3048aMo12172C.mo12244l();
                    r64 = i15;
                    i18 = i19;
                    i17 = 1;
                    obj = null;
                }
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C60594w.m189177D(productHighlight, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m189175B(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m189176C(int i14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, i14);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m189177D(ProductHighlight productHighlight, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189174A(productHighlight, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m189178E(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m189179F(@NotNull final Modifier modifier, @NotNull final ProductHighlight productHighlight, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(productHighlight, "productHighlight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1678870949);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productHighlight) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1678870949, i15, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightListView (HighlightsModule.kt:256)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, z14 ? "PDPHighlightsArm2Tablet" : "PDPHighlightsArm2Mobile");
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C69291v1.m216454a0(null, C65726a.m206030i(productHighlight), AbstractC52077e.g.f208213b, companion.m12806i(), interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | 3072, 1);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-860474306);
                m189174A(productHighlight, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-860388405);
                ShoppingProductContent shoppingProductContentM206029h = C65726a.m206029h(productHighlight);
                List<ShoppingProductContent.Item> listM74776d = shoppingProductContentM206029h != null ? shoppingProductContentM206029h.m74776d() : null;
                if (listM74776d != null) {
                    Iterator<T> it = listM74776d.iterator();
                    while (it.hasNext()) {
                        m189220x(((ShoppingProductContent.Item) it.next()).getShoppingProductContentItem(), interfaceC3048aMo12172C, 0);
                    }
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60594w.m189180G(modifier, productHighlight, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m189180G(Modifier modifier, ProductHighlight productHighlight, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189179F(modifier, productHighlight, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m189181H(final ProductHighlight productHighlight, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        List<ShoppingProductContent.Item> listM74776d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1711027920);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(productHighlight) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1711027920, i15, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightsCard (HighlightsModule.kt:117)");
            }
            ShoppingProductContent shoppingProductContentM206029h = C65726a.m206029h(productHighlight);
            int size = (shoppingProductContentM206029h == null || (listM74776d = shoppingProductContentM206029h.m74776d()) == null) ? 0 : listM74776d.size();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1945424323);
                Modifier modifierM7555a = C2042r0.m7555a(Modifier.INSTANCE, EnumC2048t0.Max);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                ShoppingProductContent shoppingProductContentM206029h2 = C65726a.m206029h(productHighlight);
                List<ShoppingProductContent.Item> listM74776d2 = shoppingProductContentM206029h2 != null ? shoppingProductContentM206029h2.m74776d() : null;
                interfaceC3048aMo12172C.mo12271u(-729472898);
                if (listM74776d2 != null) {
                    int i16 = 0;
                    for (Object obj : listM74776d2) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            C41063f.m123537x();
                        }
                        m189218v(((ShoppingProductContent.Item) obj).getShoppingProductContentItem(), i16 != size + (-1), C3519q2.m15206a(C2043r1.m7569d(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f / size, false, 2, null), 0.0f, 1, null), "PDPHighlightsTablet"), interfaceC3048aMo12172C, 0);
                        i16 = i17;
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1945022284);
                ShoppingProductContent shoppingProductContentM206029h3 = C65726a.m206029h(productHighlight);
                List<ShoppingProductContent.Item> listM74776d3 = shoppingProductContentM206029h3 != null ? shoppingProductContentM206029h3.m74776d() : null;
                if (listM74776d3 != null) {
                    int i18 = 0;
                    for (Object obj2 : listM74776d3) {
                        int i19 = i18 + 1;
                        if (i18 < 0) {
                            C41063f.m123537x();
                        }
                        m189218v(((ShoppingProductContent.Item) obj2).getShoppingProductContentItem(), i18 != size + (-1), C3519q2.m15206a(Modifier.INSTANCE, "PDPHighlightsMobile"), interfaceC3048aMo12172C, 0);
                        i18 = i19;
                    }
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C60594w.m189182I(productHighlight, z14, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m189182I(ProductHighlight productHighlight, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189181H(productHighlight, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m189183J(@NotNull final Modifier modifier, @NotNull final ProductHighlight productHighlight, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        LazyListState lazyListState;
        List<ShoppingProductContent.Item> listM74776d;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(productHighlight, "productHighlight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(340895318);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productHighlight) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(340895318, i15, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightsCarouselView (HighlightsModule.kt:313)");
            }
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048aMo12172C.mo12271u(-644047964);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC1951z interfaceC1951zM271166d = C86415f.m271166d(lazyListStateM7737c, null, interfaceC3048aMo12172C, 0, 2);
            float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp);
            ShoppingProductContent shoppingProductContentM206029h = C65726a.m206029h(productHighlight);
            int size = (shoppingProductContentM206029h == null || (listM74776d = shoppingProductContentM206029h.m74776d()) == null) ? 0 : listM74776d.size();
            interfaceC3048aMo12172C.mo12271u(-644039388);
            final float fM48207M4 = z14 ? C18518c.f60317a.m48207M4(interfaceC3048aMo12172C, C18518c.f60318b) : C42759h.m134762p(fM134762p / 1.75f);
            interfaceC3048aMo12172C.mo12262r();
            final ArrayList arrayList = new ArrayList(size);
            for (int i16 = 0; i16 < size; i16++) {
                arrayList.add(new C3143y());
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, z14 ? "PDPHighlightsArm1Tablet" : "PDPHighlightsArm1Mobile");
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 7, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            final int i18 = size;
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C69291v1.m216454a0(null, C65726a.m206030i(productHighlight), AbstractC52077e.g.f208213b, companion.m12806i(), interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | 3072, 1);
            C2008g.f fVarM7434o2 = c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i17));
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1567996454);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pm2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60594w.m189186M((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, false, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(1568000722);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i18) | interfaceC3048aMo12172C.mo12277w(fM48207M4) | interfaceC3048aMo12172C.mo12203Q(arrayList) | interfaceC3048aMo12172C.mo12203Q(productHighlight) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O3 == companion3.m12453a()) {
                lazyListState = lazyListStateM7737c;
                Function1 function1 = new Function1() { // from class: pm2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60594w.m189187N(i18, fM48207M4, arrayList, productHighlight, interfaceC42755d, interfaceC53449i1, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O3 = function1;
            } else {
                lazyListState = lazyListStateM7737c;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7740b(modifierM241497e, lazyListState, null, false, fVarM7434o2, null, interfaceC1951zM271166d, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, MapConstants.MAP_PADDING);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60594w.m189188O(modifier, productHighlight, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final float m189184K(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: L */
    public static final void m189185L(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: M */
    public static final Unit m189186M(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m189187N(int i14, float f14, List list, ProductHighlight productHighlight, InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(746147787, true, new b(f14, i14, list, productHighlight, interfaceC42755d, interfaceC53449i1)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m189188O(Modifier modifier, ProductHighlight productHighlight, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189183J(modifier, productHighlight, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m189189P(final int i14, @NotNull final ProductHighlight productHighlight, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        List<ShoppingProductContent.Item> listM74776d;
        ShoppingProductContent.Item item;
        final ShoppingProductContentItem shoppingProductContentItem;
        Intrinsics.checkNotNullParameter(productHighlight, "productHighlight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2128007273);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(productHighlight) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2128007273, i16, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightsCarouselViewItem (HighlightsModule.kt:284)");
            }
            ShoppingProductContent shoppingProductContentM206029h = C65726a.m206029h(productHighlight);
            if (shoppingProductContentM206029h == null || (listM74776d = shoppingProductContentM206029h.m74776d()) == null || (item = listM74776d.get(i14)) == null || (shoppingProductContentItem = item.getShoppingProductContentItem()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C60594w.m189190Q(i14, productHighlight, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            String strM206026e = C65726a.m206026e(shoppingProductContentItem);
            if (strM206026e == null) {
                strM206026e = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(strM206026e, "toString(...)");
            }
            interfaceC3048aMo12172C.mo12271u(2056556870);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingProductContentItem) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pm2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60594w.m189191R(shoppingProductContentItem, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(companion, strM206026e, null, false, false, false, null, (Function0) objMo12199O, 62, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM245735z, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m189215s(shoppingProductContentItem, 0, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: pm2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60594w.m189192S(i14, productHighlight, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m189190Q(int i14, ProductHighlight productHighlight, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m189189P(i14, productHighlight, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m189191R(ShoppingProductContentItem shoppingProductContentItem, InterfaceC74590v interfaceC74590v) {
        C65726a.m206031j(shoppingProductContentItem, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m189192S(int i14, ProductHighlight productHighlight, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m189189P(i14, productHighlight, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189193T(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final p681vt.ProductHighlight r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.C60594w.m189193T(androidx.compose.ui.Modifier, vt.a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m189194U(Modifier modifier, ProductHighlight productHighlight, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m189193T(modifier, productHighlight, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ba  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189215s(@org.jetbrains.annotations.NotNull final p214em.ShoppingProductContentItem r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pm2.C60594w.m189215s(em.i1, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m189216t(ShoppingProductContentItem shoppingProductContentItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C65726a.m206023b(shoppingProductContentItem));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m189217u(ShoppingProductContentItem shoppingProductContentItem, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m189215s(shoppingProductContentItem, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m189218v(final ShoppingProductContentItem shoppingProductContentItem, final boolean z14, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(312568569);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingProductContentItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(312568569, i15, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightContentCard (HighlightsModule.kt:394)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-1285038553, true, new a(shoppingProductContentItem), interfaceC3048aMo12172C, 54)), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), modifier, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | ((i15 >> 3) & 112), 4);
            if (z14) {
                C2049t1.m7612a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60594w.m189219w(shoppingProductContentItem, z14, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m189219w(ShoppingProductContentItem shoppingProductContentItem, boolean z14, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189218v(shoppingProductContentItem, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m189220x(@NotNull final ShoppingProductContentItem highlight, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1375527232);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(highlight) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1375527232, i15, -1, "com.eg.shareduicomponents.product.highlights.ProductHighlightListItem (HighlightsModule.kt:190)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = highlight.getOnShoppingProductContentGraphicsItem();
            interfaceC3048aMo12172C.mo12271u(-416998241);
            if (onShoppingProductContentGraphicsItem != null) {
                ShoppingProductContentItem.LeadingIcon leadingIcon = onShoppingProductContentGraphicsItem.getLeadingIcon();
                String id4 = (leadingIcon == null || (icon = leadingIcon.getIcon()) == null) ? null : icon.getId();
                interfaceC3048aMo12172C.mo12271u(-416997026);
                Integer numM195972m = id4 != null ? C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-416995740);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "productContentSectionHeaderIcon");
                    interfaceC3048aMo12172C.mo12271u(1842601336);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: pm2.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C60594w.m189221y((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, null, EnumC59868b.f237987i, 6, null), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), interfaceC3048aMo12172C, 0, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            m189215s(highlight, 0, interfaceC3048aMo12172C, i15 & 14, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pm2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60594w.m189222z(highlight, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m189221y(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m189222z(ShoppingProductContentItem shoppingProductContentItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m189220x(shoppingProductContentItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

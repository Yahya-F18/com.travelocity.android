package tg2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import ge.EgdsButton;
import ig2.C34299g5;
import ig2.C34335j5;
import ig2.C34337j7;
import ig2.C34431s;
import ig2.C34457u3;
import ig2.C34504y6;
import java.util.List;
import ke.Mark;
import ke.UisPrimeClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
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
import kotlin.text.StringsKt;
import lg2.C43974a;
import md0.vr0;
import md0.wn3;
import md3.AbstractC52077e;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p497oy.AdditionalFeesSection;
import p497oy.Badge;
import p497oy.LodgingHeader;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import rg2.C65411b;
import s72.C68039o;
import s72.C68042r;
import sy.LodgingCategorizedUnit;
import sy.Offer;
import sy.PropertyUnit;
import sy.PropertyUnitCategorization;
import sy.RatePlan;
import tg2.C72553v;
import tz2.InterfaceC74590v;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vh2.C77793n;
import vp1.C78193g;
import vq1.C78226i;
import wc3.AbstractC79166b;
import wg2.AbstractC79450a;

/* compiled from: CompactRoomCard.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001aQ\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001aS\u0010\u001b\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001f\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010%\u001a\u0004\u0018\u00010$*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lig2/j7;", "viewModel", "Lkotlin/Function0;", "", "showDetailsOptions", "Landroidx/compose/ui/Modifier;", "modifier", "suitabilityChangeClicked", "Lkotlin/Function2;", "Ld1/g;", "", "onPriceGloballyPositioned", "B", "(Lig2/j7;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "z", "(Lig2/j7;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "s", "(Lig2/j7;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lsy/ca;", "offer", "", "isRightPriceAligned", "absTracker", "Lcom/eg/shareduicomponents/pricesummary/b;", "actionPattern", "G", "(Lsy/ca;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;I)V", "Lsy/qt;", "ratePlan", "q", "(Lsy/qt;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loy/s;", "Lpc3/a;", "size", "Lwc3/b;", "N", "(Loy/s;Lpc3/a;Landroidx/compose/runtime/a;I)Lwc3/b;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tg2.v */
/* loaded from: classes19.dex */
public final class C72553v {

    /* compiled from: CompactRoomCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tg2.v$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f292982d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f292983e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f292984f;

        /* renamed from: g */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f292985g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function2<? super C21061g, ? super Integer, Unit> function2) {
            this.f292982d = c34337j7;
            this.f292983e = interfaceC74590v;
            this.f292984f = function0;
            this.f292985g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m228618n(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m228619r(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m228620v(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: w */
        public static final Unit m228621w(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m228622x(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m228623m(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m228623m(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Function2<C21061g, Integer, Unit> function2;
            LodgingHeader lodgingHeader;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2105014153, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomCategorization.CompactRoomCard.<anonymous> (CompactRoomCard.kt:99)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C34337j7 c34337j7 = this.f292982d;
            InterfaceC74590v interfaceC74590v = this.f292983e;
            Function0<Unit> function0 = this.f292984f;
            Function2<C21061g, Integer, Unit> function22 = this.f292985g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-1024134590);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: tg2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72553v.a.m228618n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C72553v.m228612z(c34337j7, C77028m.m241497e(modifierM7573h2, true, (Function1) objMo12199O), interfaceC3048a, 0, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 1, null);
            interfaceC3048a.mo12271u(-1024123010);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: tg2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72553v.a.m228622x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7350m, true, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            LodgingCategorizedUnit.Header header = c34337j7.getData().getHeader();
            if (header != null) {
                function2 = function22;
                lodgingHeader = header.getLodgingHeader();
            } else {
                function2 = function22;
                lodgingHeader = null;
            }
            AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, fM48120B5, 0.0f, fM48120B5, c18518c.m48517z5(interfaceC3048a, i15), 2, null), "property_offers_header");
            interfaceC3048a.mo12271u(231185149);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tg2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72553v.a.m228619r((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Function2<C21061g, Integer, Unit> function23 = function2;
            C34335j5.m102182c(lodgingHeader, hVar, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O3), interfaceC3048a, AbstractC52077e.h.f208232k << 3, 0);
            C65411b.m204661b(c34337j7.getProminentRoomScore(), C3519q2.m15206a(C1998d1.m7352o(companion, fM48120B5, 0.0f, fM48120B5, c18518c.m48112A5(interfaceC3048a, i15), 2, null), "compact_room_score"), interfaceC3048a, 0, 0);
            C34299g5.m102101l(c34337j7.getData().m220226d(), c18518c.m48517z5(interfaceC3048a, i15), AbstractC79450a.a.f327665a, C1998d1.m7352o(C3519q2.m15206a(companion, "compact_room_features"), fM48120B5, 0.0f, fM48120B5, c18518c.m48112A5(interfaceC3048a, i15), 2, null), interfaceC3048a, 384, 0);
            float fM48517z5 = c18518c.m48517z5(interfaceC3048a, i15);
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion, "compact_room_rate_plan_messages"), fM48120B5, 0.0f, fM48120B5, c18518c.m48120B5(interfaceC3048a, i15), 2, null);
            interfaceC3048a.mo12271u(231240905);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion4.m12453a()) {
                objMo12199O4 = new Function1() { // from class: tg2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72553v.a.m228620v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C34457u3.m102378C2(c34337j7, interfaceC74590v, C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O4), C42759h.m134760k(fM48517z5), true, interfaceC3048a, 24576, 0);
            C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            Modifier modifierM7573h3 = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a.mo12271u(231265001);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion4.m12453a()) {
                objMo12199O5 = new Function1() { // from class: tg2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72553v.a.m228621w((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C72553v.m228605s(c34337j7, function0, fM48120B5, function23, C77028m.m241497e(modifierM7573h3, true, (Function1) objMo12199O5), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CompactRoomCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tg2.v$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AdditionalFeesSection> f292986d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f292987e;

        public b(List<AdditionalFeesSection> list, C20475j c20475j) {
            this.f292986d = list;
            this.f292987e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m228625h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m228626g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-50562958, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomCategorization.PriceSummarySection.<anonymous>.<anonymous>.<anonymous> (CompactRoomCard.kt:393)");
            }
            List<AdditionalFeesSection> list = this.f292986d;
            interfaceC3048a.mo12271u(-999307818);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f292987e);
            final C20475j c20475j = this.f292987e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tg2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72553v.b.m228625h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78193g.m245594i(list, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m228626g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m228573A(C34337j7 c34337j7, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228612z(c34337j7, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228574B(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tg2.C72553v.m228574B(ig2.j7, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m228575C(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m228576D(C34337j7 c34337j7, InterfaceC77038w semantics) {
        LodgingHeader lodgingHeader;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        LodgingCategorizedUnit.Header header = c34337j7.getData().getHeader();
        String text = (header == null || (lodgingHeader = header.getLodgingHeader()) == null) ? null : lodgingHeader.getText();
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(semantics, text);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m228577E(Function0 function0, InterfaceC74590v interfaceC74590v, C34337j7 c34337j7) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        function0.invoke();
        LodgingCategorizedUnit.FooterButton footerButton = c34337j7.getData().getFooterButton();
        C68042r.m213549l(interfaceC74590v, (footerButton == null || (egdsButton = footerButton.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m228578F(C34337j7 c34337j7, Function0 function0, Modifier modifier, Function0 function02, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228574B(c34337j7, function0, modifier, function02, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m228579G(final Offer offer, final boolean z14, final Function2<? super C21061g, ? super Integer, Unit> function2, final Function0<Unit> function0, final PriceSummaryActionPatternObject priceSummaryActionPatternObject, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function2<? super C21061g, ? super Integer, Unit> function22;
        final Function0<Unit> function02;
        final PriceSummaryActionPatternObject priceSummaryActionPatternObject2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(180700817);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryActionPatternObject) : interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function22 = function2;
            function02 = function0;
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(180700817, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomCategorization.PriceSummarySection (CompactRoomCard.kt:365)");
            }
            if (offer == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tg2.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C72553v.m228580H(offer, z14, function2, function0, priceSummaryActionPatternObject, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function22 = function2;
            function02 = function0;
            priceSummaryActionPatternObject2 = priceSummaryActionPatternObject;
            interfaceC3048aMo12172C.mo12271u(1351503977);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "compact_room_price");
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, z14 ? EnumC9444y1.f46095e : EnumC9444y1.f46094d, false, null, null, false, 60, null);
            interfaceC3048aMo12172C.mo12271u(1351515964);
            boolean z15 = false;
            boolean z16 = ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            if ((57344 & i15) == 16384 || ((i15 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject2))) {
                z15 = true;
            }
            boolean zMo12203Q = z16 | z15 | interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tg2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C72553v.m228581I(function22, function02, priceSummaryActionPatternObject2, c20475j, (AbstractC9428u1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C9373h3.m36875s0(offer, priceSummaryV2Config, modifierM15206a, (Function1) objMo12199O, interfaceC3048a2, (i15 & 14) | 384 | (PriceSummaryV2Config.f46072g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final Function2<? super C21061g, ? super Integer, Unit> function23 = function22;
            final Function0<Unit> function03 = function02;
            final PriceSummaryActionPatternObject priceSummaryActionPatternObject3 = priceSummaryActionPatternObject2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: tg2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72553v.m228583K(offer, z14, function23, function03, priceSummaryActionPatternObject3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m228580H(Offer offer, boolean z14, Function2 function2, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228579G(offer, z14, function2, function0, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m228581I(Function2 function2, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, final C20475j c20475j, AbstractC9428u1 action) {
        PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer;
        List<AdditionalFeesSection> listM138274b;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9428u1.LeadPriceGloballyPositioned) {
            AbstractC9428u1.LeadPriceGloballyPositioned leadPriceGloballyPositioned = (AbstractC9428u1.LeadPriceGloballyPositioned) action;
            function2.invoke(C21061g.m61887d(leadPriceGloballyPositioned.getOffset()), Integer.valueOf(leadPriceGloballyPositioned.getHeight()));
        } else if (action instanceof AbstractC9428u1.a) {
            function0.invoke();
        } else if (action instanceof AbstractC9428u1.HandleActionId) {
            if (priceSummaryActionPatternObject == null || (joinListContainer = priceSummaryActionPatternObject.getJoinListContainer()) == null || (listM138274b = C43974a.m138274b(joinListContainer, ((AbstractC9428u1.HandleActionId) action).getActionId(), priceSummaryActionPatternObject.m36756a())) == null) {
                return Unit.f159932a;
            }
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: tg2.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C72553v.m228582J(c20475j);
                }
            }, C76975c.m241306c(-50562958, true, new b(listM138274b, c20475j)), 0, 4, null), false, false, 6, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m228582J(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m228583K(Offer offer, boolean z14, Function2 function2, Function0 function0, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228579G(offer, z14, function2, function0, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final AbstractC79166b m228586N(@NotNull Badge badge, @NotNull EnumC59867a size, InterfaceC3048a interfaceC3048a, int i14) {
        Mark mark;
        Icon icon;
        Intrinsics.checkNotNullParameter(badge, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        interfaceC3048a.mo12271u(-771024714);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-771024714, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomCategorization.toGraphic (CompactRoomCard.kt:429)");
        }
        Badge.Icon_temp icon_temp = badge.getIcon_temp();
        String token = (icon_temp == null || (icon = icon_temp.getIcon()) == null) ? null : icon.getToken();
        interfaceC3048a.mo12271u(-434093974);
        Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
        interfaceC3048a.mo12262r();
        Badge.Mark mark2 = badge.getMark();
        String token2 = (mark2 == null || (mark = mark2.getMark()) == null) ? null : mark.getToken();
        Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
        if (numM195972m != null) {
            AbstractC79166b.a aVar = new AbstractC79166b.a(numM195972m.intValue(), size, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return aVar;
        }
        if (numM195972m2 == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        AbstractC79166b.b bVar = new AbstractC79166b.b(numM195972m2.intValue(), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bVar;
    }

    /* renamed from: q */
    public static final void m228603q(final RatePlan ratePlan, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Badge badge;
        RatePlan.Badge badge2;
        RatePlan.Badge badge3;
        Badge badge4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1544432468);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1544432468, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.roomCategorization.CompactCardPriceBadge (CompactRoomCard.kt:412)");
            }
            wn3 theme_temp = null;
            String text = (ratePlan == null || (badge3 = ratePlan.getBadge()) == null || (badge4 = badge3.getBadge()) == null) ? null : badge4.getText();
            Badge badge5 = (ratePlan == null || (badge2 = ratePlan.getBadge()) == null) ? null : badge2.getBadge();
            interfaceC3048aMo12172C.mo12271u(-1028478667);
            AbstractC79166b abstractC79166bM228586N = badge5 == null ? null : m228586N(badge5, EnumC59867a.f237979j, interfaceC3048aMo12172C, 48);
            interfaceC3048aMo12172C.mo12262r();
            if (text != null || abstractC79166bM228586N != null) {
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "compact_loyalty_badge");
                RatePlan.Badge badge6 = ratePlan.getBadge();
                if (badge6 != null && (badge = badge6.getBadge()) != null) {
                    theme_temp = badge.getTheme_temp();
                }
                C7810a.m32195a(C68039o.m213523c(theme_temp, EnumC77608b.f316456j), modifierM15206a, text, abstractC79166bM228586N, null, interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tg2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72553v.m228604r(ratePlan, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m228604r(RatePlan ratePlan, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228603q(ratePlan, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0166  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228605s(final ig2.C34337j7 r33, final kotlin.jvm.functions.Function0<kotlin.Unit> r34, final float r35, final kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.p019ui.Modifier r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tg2.C72553v.m228605s(ig2.j7, kotlin.jvm.functions.Function0, float, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m228606t(InterfaceC74590v interfaceC74590v, String str, C34337j7 c34337j7) {
        RatePlan ratePlan;
        String id4;
        String id5;
        InterfaceC74590v.a.m234672f(interfaceC74590v, TypeaheadConstants.DOT_VALUE + str + ".PriceDisclaimerDialog", "Price Disclaimer Dialog", null, null, 12, null);
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        Integer intOrNull2 = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        C34504y6.m102768j(interfaceC74590v, intOrNull2, intOrNull, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Modifier m228607u(RatePlan ratePlan, final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, final InterfaceC74590v interfaceC74590v, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        String id4 = ratePlan != null ? ratePlan.getId() : null;
        if (id4 == null) {
            id4 = "";
        }
        return C78226i.m245677h(conditional, id4, false, true, new Function0() { // from class: tg2.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C72553v.m228608v(uisPrimeClientSideAnalytics, interfaceC74590v);
            }
        }, 2, null);
    }

    /* renamed from: v */
    public static final Unit m228608v(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        if (uisPrimeClientSideAnalytics != null) {
            interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue(), C77793n.m244609E(uisPrimeClientSideAnalytics.m120756c()));
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m228609w(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v) {
        C34431s.m102358h(c34337j7.getData().m220238p(), interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m228610x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m228611y(C34337j7 c34337j7, Function0 function0, float f14, Function2 function2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228605s(c34337j7, function0, f14, function2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m228612z(final ig2.C34337j7 r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tg2.C72553v.m228612z(ig2.j7, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }
}

package kotlin;

import ac.AffiliatesCuratedTripItineraryDayContainerFragment;
import ac.AffiliatesCuratedTripItineraryFragment;
import ac.AffiliatesCuratedTripItineraryItemCardFragment;
import ac.AffiliatesStubTripsSaveItemFragment;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsImageCard;
import java.util.List;
import kb2.TripsViewData;
import ke.Image;
import ke.UiPrimaryButton;
import kotlin.C36727b8;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C69900h4;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import lj2.C44099k0;
import md0.EnumC48792ka;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesInwardLinkAction;
import p237fc.AffiliatesTripsSaveItemFragment;
import p307i2.C33519j;
import p378kc.AffiliatesCarousel;
import p378kc.AffiliatesCarouselItem;
import p378kc.AffiliatesIconText;
import p378kc.AffiliatesImageCarouselItem;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p497oy.LodgingPriceSection;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import re.EgdsStylizedTextFragment;
import ri2.C65483a;
import rz2.C66903q;
import s30.TripsSaveItem;
import sb3.EnumC68178c;
import sj1.C68800b2;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: CuratedTripsItineraryView.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0018\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001d\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aS\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b!\u0010\"\u001aG\u0010#\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b#\u0010\u0019\u001a\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010\u0011\u001aG\u0010&\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b&\u0010\u0019\u001a\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b'\u0010\"\u001aG\u0010(\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b(\u0010\u0019\u001aQ\u0010+\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b-\u0010\"\u001a\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b.\u0010\"\u001a\u0017\u0010/\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b/\u0010\"\u001a+\u00101\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b1\u00102\u001a7\u00109\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u000e\b\u0002\u00108\u001a\b\u0012\u0004\u0012\u00020\u000407H\u0003¢\u0006\u0004\b9\u0010:\u001a7\u0010>\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010=\u001a\u00020\u000e2\u0006\u00106\u001a\u0002052\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000407H\u0003¢\u0006\u0004\b>\u0010?¨\u0006A²\u0006\u0010\u0010@\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010@\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lac/t0$a;", "section", "Lkotlin/Function1;", "Lkb2/k2;", "", "handleSaveResult", "D0", "(Lac/t0$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "I", "(Landroidx/compose/runtime/a;I)V", "Lkc/ce;", "iconText", "Q", "(Lkc/ce;Landroidx/compose/runtime/a;I)V", "", "heading", "W", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lac/w0;", "item", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "showLoading", "g0", "(Lac/w0;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", IconElement.JSON_PROPERTY_ICON, "Landroidx/compose/ui/Modifier;", "modifier", "w0", "(Ljava/lang/Integer;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "U", "(Landroidx/compose/ui/Modifier;Lac/w0;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "e0", "(Lac/w0;Landroidx/compose/runtime/a;I)V", "K", "description", "S", "Y", "n0", "B0", "Lac/w0$j;", "tripsSaveItem", "y0", "(Lac/w0;Lac/w0$j;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "t0", "l0", "i0", "handleSeeLinkClick", "q0", "(Lac/w0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "onDismiss", "G0", "(Lac/w0;Ltz2/v;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmd0/ka;", "type", "url", "M0", "(Lmd0/ka;Ljava/lang/String;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "urlToLaunch", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.h4 */
/* loaded from: classes18.dex */
public final class C69900h4 {

    /* compiled from: CuratedTripsItineraryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.h4$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCuratedTripItineraryItemCardFragment f279931d;

        /* renamed from: e */
        public final /* synthetic */ int f279932e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f279933f;

        /* renamed from: g */
        public final /* synthetic */ Function1<TripsViewData, Unit> f279934g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> f279935h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, Function1<? super Boolean, Unit> function1, Function1<? super TripsViewData, Unit> function12, InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> interfaceC53449i1) {
            this.f279931d = affiliatesCuratedTripItineraryItemCardFragment;
            this.f279932e = i14;
            this.f279933f = function1;
            this.f279934g = function12;
            this.f279935h = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m218233h(InterfaceC53449i1 interfaceC53449i1, AffiliatesCuratedTripItineraryItemCardFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C69900h4.m218181a0(interfaceC53449i1, it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m218234g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            long jM48087zg;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1862701616, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryItemCard.<anonymous> (CuratedTripsItineraryView.kt:426)");
            }
            Modifier modifierM12843a = C3080h.m12843a(C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_card_view"), C2329e.m8720d(C42759h.m134762p(16)));
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-41258377);
                jM48087zg = C18516a.f60310a.m47790o5(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-41256427);
                jM48087zg = C18516a.f60310a.m48087zg(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM6778d = C1882e.m6778d(modifierM12843a, jM48087zg, null, 2, null);
            AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment = this.f279931d;
            int i15 = this.f279932e;
            Function1<Boolean, Unit> function1 = this.f279933f;
            Function1<TripsViewData, Unit> function12 = this.f279934g;
            final InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> interfaceC53449i1 = this.f279935h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
            C69900h4.m218142B0(affiliatesCuratedTripItineraryItemCardFragment, i15, function1, function12, interfaceC3048a, 0);
            C69900h4.m218229y0(affiliatesCuratedTripItineraryItemCardFragment, affiliatesCuratedTripItineraryItemCardFragment.getTripsSaveItem(), i15, function1, function12, interfaceC3048a, 0);
            C69900h4.m218219t0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, 0);
            C69900h4.m218207n0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, 0);
            C69900h4.m218197i0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, 0);
            C69900h4.m218203l0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1158341906);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sv1.g4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69900h4.a.m218233h(interfaceC53449i1, (AffiliatesCuratedTripItineraryItemCardFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C69900h4.m218213q0(affiliatesCuratedTripItineraryItemCardFragment, (Function1) objMo12199O, interfaceC3048a, 48);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m218234g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h4$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f279936d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f279936d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f279936d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.h4$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f279937d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f279938e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f279939f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesCuratedTripItineraryItemCardFragment f279940g;

        /* renamed from: h */
        public final /* synthetic */ int f279941h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f279942i;

        /* renamed from: j */
        public final /* synthetic */ Function1 f279943j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i15, Function1 function1, Function1 function12) {
            super(2);
            this.f279938e = constraintLayoutScope;
            this.f279939f = function0;
            this.f279940g = affiliatesCuratedTripItineraryItemCardFragment;
            this.f279941h = i15;
            this.f279942i = function1;
            this.f279943j = function12;
            this.f279937d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AffiliatesCuratedTripItineraryItemCardFragment.Heading heading;
            AffiliatesIconText affiliatesIconText;
            AffiliatesIconText.Graphic graphic;
            Icon icon;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f279938e.getHelpersHashCode();
            this.f279938e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f279938e;
            interfaceC3048a.mo12271u(-119616694);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment = this.f279940g;
            String token = (affiliatesCuratedTripItineraryItemCardFragment == null || (heading = affiliatesCuratedTripItineraryItemCardFragment.getHeading()) == null || (affiliatesIconText = heading.getAffiliatesIconText()) == null || (graphic = affiliatesIconText.getGraphic()) == null || (icon = graphic.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a.mo12271u(134691251);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(134693151);
            if (numM195972m != null) {
                Integer numValueOf = Integer.valueOf(numM195972m.intValue());
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-581732576);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new d(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C69900h4.m218225w0(numValueOf, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(134707737);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new e(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C69900h4.m218174U(constraintLayoutScope.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O2), this.f279940g, this.f279941h, this.f279942i, this.f279943j, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (this.f279938e.getHelpersHashCode() != helpersHashCode) {
                this.f279939f.invoke();
            }
        }
    }

    /* compiled from: CuratedTripsItineraryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h4$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f279944d;

        public d(C3662g c3662g) {
            this.f279944d = c3662g;
        }

        /* renamed from: a */
        public final void m218235a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f279944d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
            constrainAs.m15652s(companion.m15785a());
            constrainAs.m15655v(companion.m15788d());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218235a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsItineraryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.h4$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f279945d;

        public e(C3662g c3662g) {
            this.f279945d = c3662g;
        }

        /* renamed from: a */
        public final void m218236a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f279945d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m218236a(c3660f);
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final Unit m218140A0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem, int i14, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218229y0(affiliatesCuratedTripItineraryItemCardFragment, tripsSaveItem, i14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final void m218142B0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, final int i14, @NotNull final Function1<? super Boolean, Unit> showLoading, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment;
        Modifier modifierM7573h;
        String str;
        AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment2;
        C2024l c2024l;
        int i18;
        Modifier.Companion companion;
        AffiliatesCarousel affiliatesCarousel;
        List<AffiliatesCarousel.Item> listM118724a;
        AffiliatesCarousel.Item item2;
        AffiliatesCarouselItem affiliatesCarouselItem;
        AffiliatesImageCarouselItem affiliatesImageCarouselItem;
        AffiliatesImageCarouselItem.Card card;
        EgdsImageCard egdsImageCard;
        EgdsImageCard.Image image;
        Image image2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1693407103);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showLoading) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1693407103, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryTripImage (CuratedTripsItineraryView.kt:496)");
            }
            EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
            boolean z14 = (enumC43634cM137068a == EnumC43634c.f174739e || enumC43634cM137068a == EnumC43634c.f174738d) ? false : true;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "tag_itinerary_card_box");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l2 = C2024l.f10204a;
            AffiliatesCuratedTripItineraryItemCardFragment.Carousel carousel = item.getCarousel();
            String strM120543g = (carousel == null || (affiliatesCarousel = carousel.getAffiliatesCarousel()) == null || (listM118724a = affiliatesCarousel.m118724a()) == null || (item2 = listM118724a.get(0)) == null || (affiliatesCarouselItem = item2.getAffiliatesCarouselItem()) == null || (affiliatesImageCarouselItem = affiliatesCarouselItem.getAffiliatesImageCarouselItem()) == null || (card = affiliatesImageCarouselItem.getCard()) == null || (egdsImageCard = card.getEgdsImageCard()) == null || (image = egdsImageCard.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120543g();
            interfaceC3048aMo12172C.mo12271u(-1816468379);
            if (strM120543g == null) {
                str = strM120543g;
                affiliatesTripsSaveItemFragment = null;
            } else {
                if (z14) {
                    affiliatesTripsSaveItemFragment = null;
                    modifierM7573h = C2043r1.m7574i(C2043r1.m7573h(companion2, 0.0f, 1, null), C42759h.m134762p(270));
                } else {
                    affiliatesTripsSaveItemFragment = null;
                    modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
                }
                str = strM120543g;
                C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C3519q2.m15206a(companion2.then(modifierM7573h), "tag_itinerary_card_image_view"), null, null, z14 ? EnumC62199a.f247576m : EnumC62199a.f247571h, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 0, 0, 8172);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1816445743);
            if (str != null) {
                AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem = item.getTripsSaveItem();
                AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment3 = tripsSaveItem != null ? tripsSaveItem.getAffiliatesTripsSaveItemFragment() : affiliatesTripsSaveItemFragment;
                interfaceC3048aMo12172C.mo12271u(-1816443387);
                if (affiliatesTripsSaveItemFragment3 == null) {
                    i18 = i16;
                    companion = companion2;
                    c2024l = c2024l2;
                    affiliatesTripsSaveItemFragment2 = affiliatesTripsSaveItemFragment;
                } else {
                    Modifier modifierM15206a2 = C3519q2.m15206a(c2024l2.mo7508d(C1998d1.m7348k(companion2, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), companion3.m12811n()), "HotelCarouselHotelFavorite");
                    TripsSaveItem tripsSaveItem2 = affiliatesTripsSaveItemFragment3.getTripsSaveItem().getTripsSaveItem();
                    int i19 = i16 << 6;
                    int i24 = (i16 & 112) | 1572864 | (57344 & i19) | (i19 & 458752);
                    affiliatesTripsSaveItemFragment2 = affiliatesTripsSaveItemFragment;
                    c2024l = c2024l2;
                    int i25 = i17;
                    AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment4 = affiliatesTripsSaveItemFragment3;
                    i18 = i16;
                    companion = companion2;
                    C68800b2.m215011B0(modifierM15206a2, i25, tripsSaveItem2, affiliatesTripsSaveItemFragment4, showLoading, handleSaveResult, true, interfaceC3048aMo12172C, i24, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem3 = item.getTripsSaveItem();
                AffiliatesStubTripsSaveItemFragment affiliatesStubTripsSaveItemFragment = tripsSaveItem3 != null ? tripsSaveItem3.getAffiliatesStubTripsSaveItemFragment() : affiliatesTripsSaveItemFragment2;
                if (affiliatesStubTripsSaveItemFragment != null) {
                    C70006w5.m218495u(c2024l.mo7508d(C1998d1.m7348k(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), companion3.m12811n()), item, affiliatesStubTripsSaveItemFragment, interfaceC3048aMo12172C, (i18 << 3) & 112, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.n3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218144C0(item, i14, showLoading, handleSaveResult, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C0 */
    public static final Unit m218144C0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218142B0(affiliatesCuratedTripItineraryItemCardFragment, i14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final void m218146D0(@NotNull final AffiliatesCuratedTripItineraryFragment.Section section, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(106210068);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(section) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(106210068, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryView (CuratedTripsItineraryView.kt:77)");
            }
            if (section.getAffiliatesCuratedTripItinerarySeparatorContainerFragment().getContainer().getAffiliatesCuratedTripItineraryContainerFragment().getAffiliatesCuratedTripItineraryDayContainerFragment() != null) {
                interfaceC3048aMo12172C.mo12271u(1620046539);
                AffiliatesCuratedTripItineraryDayContainerFragment affiliatesCuratedTripItineraryDayContainerFragment = section.getAffiliatesCuratedTripItinerarySeparatorContainerFragment().getContainer().getAffiliatesCuratedTripItineraryContainerFragment().getAffiliatesCuratedTripItineraryDayContainerFragment();
                Modifier.Companion companion = Modifier.INSTANCE;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "tag_itinerary_view");
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                interfaceC3048aMo12172C.mo12271u(1408202132);
                m218170Q(affiliatesCuratedTripItineraryDayContainerFragment.getDayText().getAffiliatesIconText(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                AffiliatesText affiliatesText = affiliatesCuratedTripItineraryDayContainerFragment.m1636b().get(0).getAffiliatesSpannableText().m119443b().get(0).getAffiliatesText();
                String text = affiliatesText != null ? affiliatesText.getText() : null;
                interfaceC3048aMo12172C.mo12271u(1408209116);
                if (text != null) {
                    m218176W(text, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1408213743);
                int i18 = 0;
                for (Object obj : affiliatesCuratedTripItineraryDayContainerFragment.m1637c()) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        C41063f.m123537x();
                    }
                    AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment = ((AffiliatesCuratedTripItineraryDayContainerFragment.Item) obj).getAffiliatesCuratedTripItineraryItemCardFragment();
                    interfaceC3048aMo12172C.mo12271u(1408217100);
                    if (affiliatesCuratedTripItineraryItemCardFragment != null) {
                        interfaceC3048aMo12172C.mo12271u(299746784);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: sv1.x3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return C69900h4.m218148E0(((Boolean) obj2).booleanValue());
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m218193g0(affiliatesCuratedTripItineraryItemCardFragment, i18, (Function1) objMo12199O, handleSaveResult, interfaceC3048aMo12172C, ((i16 << 6) & 7168) | 384);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i18 = i19;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else if (section.getAffiliatesCuratedTripItinerarySeparatorContainerFragment().getContainer().getAffiliatesCuratedTripItineraryContainerFragment().getAffiliatesCuratedTripItineraryStayContainerFragment() != null) {
                interfaceC3048aMo12172C.mo12271u(1621743138);
                C70003w2.m218427E(section.getAffiliatesCuratedTripItinerarySeparatorContainerFragment().getContainer().getAffiliatesCuratedTripItineraryContainerFragment().getAffiliatesCuratedTripItineraryStayContainerFragment(), handleSaveResult, interfaceC3048aMo12172C, i16 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1622085440);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (section.getAffiliatesCuratedTripItinerarySeparatorContainerFragment().getShowSeparator()) {
                m218155I(interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.y3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C69900h4.m218150F0(section, handleSaveResult, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: E0 */
    public static final Unit m218148E0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m218150F0(AffiliatesCuratedTripItineraryFragment.Section section, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218146D0(section, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m218152G0(final AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, final InterfaceC74590v interfaceC74590v, final Context context, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripItineraryItemCardFragment.Action action;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction;
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton2;
        AffiliatesCuratedTripItineraryItemCardFragment.Action action2;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(607770898);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripItineraryItemCardFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(context) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(2130179863);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.a3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69900h4.m218154H0();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(607770898, i16, -1, "com.eg.shareduicomponents.curatedtrips.HandleSeeLinkClick (CuratedTripsItineraryView.kt:750)");
            }
            AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton = affiliatesCuratedTripItineraryItemCardFragment.getCtaButton();
            String url = null;
            String url2 = (ctaButton == null || (onAffiliatesButton2 = ctaButton.getOnAffiliatesButton()) == null || (action2 = onAffiliatesButton2.getAction()) == null || (affiliatesOutwardLinkAction = action2.getAffiliatesOutwardLinkAction()) == null) ? null : affiliatesOutwardLinkAction.getUrl();
            if (url2 != null) {
                affiliatesCuratedTripItineraryItemCardFragment.getCtaButton().getOnAffiliatesButton().getAction().getAffiliatesOutwardLinkAction().getUrl();
                C69881f.m218014g(interfaceC74590v, affiliatesCuratedTripItineraryItemCardFragment);
                C65483a.f262433a.m204831a(context, url2);
                function02.invoke();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.b3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C69900h4.m218156I0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC74590v, context, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton2 = affiliatesCuratedTripItineraryItemCardFragment.getCtaButton();
            if (ctaButton2 != null && (onAffiliatesButton = ctaButton2.getOnAffiliatesButton()) != null && (action = onAffiliatesButton.getAction()) != null && (affiliatesInwardLinkAction = action.getAffiliatesInwardLinkAction()) != null) {
                url = affiliatesInwardLinkAction.getUrl();
            }
            String str = url;
            if (str != null) {
                m218164M0(affiliatesCuratedTripItineraryItemCardFragment.getType(), str, context, function02, interfaceC3048aMo12172C, i16 & 8064);
                affiliatesCuratedTripItineraryItemCardFragment.getCtaButton().getOnAffiliatesButton().getAction().getAffiliatesInwardLinkAction().getUrl();
                C69881f.m218014g(interfaceC74590v, affiliatesCuratedTripItineraryItemCardFragment);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: sv1.c3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C69900h4.m218158J0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC74590v, context, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function02.invoke();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: sv1.d3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218160K0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC74590v, context, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m218154H0() {
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m218155I(InterfaceC3048a interfaceC3048a, final int i14) {
        long jM47016Kl;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(963109824);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(963109824, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripItineraryDaysSeparator (CuratedTripsItineraryView.kt:137)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_card_separator");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null), 0.0f, 1, null), c18518c.m48112A5(interfaceC3048aMo12172C, i15));
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-286202051);
                jM47016Kl = C18516a.f60310a.m48023x4(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-286200333);
                jM47016Kl = C18516a.f60310a.m47016Kl(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            BoxKt.m7200a(C1882e.m6778d(modifierM7574i, jM47016Kl, null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.z3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218157J(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I0 */
    public static final Unit m218156I0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, InterfaceC74590v interfaceC74590v, Context context, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218152G0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC74590v, context, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m218157J(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218155I(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m218158J0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, InterfaceC74590v interfaceC74590v, Context context, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218152G0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC74590v, context, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m218159K(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, final int i14, @NotNull final Function1<? super Boolean, Unit> showLoading, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        long jM47776nh;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(149731589);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showLoading) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(149731589, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryCard (CuratedTripsItineraryView.kt:347)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(887039937);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(887045535);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sv1.d4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69900h4.m218165N(item, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12843a = C3080h.m12843a(C3519q2.m15206a(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O2, 7, null), "tag_itinerary_card"), C2329e.m8720d(C42759h.m134762p(16)));
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(887052421);
                jM47776nh = C18516a.f60310a.m47790o5(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(887054250);
                jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6778d(modifierM12843a, jM47776nh, null, 2, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            AffiliatesText affiliatesText = item.m1929c().get(0).getAffiliatesSpannableText().m119443b().get(0).getAffiliatesText();
            String text = affiliatesText != null ? affiliatesText.getText() : null;
            interfaceC3048aMo12172C.mo12271u(-163773453);
            if (text != null) {
                m218172S(text, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 & 14;
            m218178Y(item, i17, showLoading, handleSaveResult, interfaceC3048aMo12172C, i16 & 8190);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (m218161L(interfaceC53449i1) != null) {
                InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
                interfaceC3048aMo12172C.mo12271u(-590163562);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: sv1.e4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69900h4.m218167O(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m218152G0(item, interfaceC74590vM234673a, context, (Function0) objMo12199O3, interfaceC3048aMo12172C, i18 | 3072, 0);
                Unit unit2 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.f4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218169P(item, i14, showLoading, handleSaveResult, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K0 */
    public static final Unit m218160K0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, InterfaceC74590v interfaceC74590v, Context context, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218152G0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC74590v, context, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final AffiliatesCuratedTripItineraryItemCardFragment m218161L(InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: M */
    public static final void m218163M(InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> interfaceC53449i1, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment) {
        interfaceC53449i1.setValue(affiliatesCuratedTripItineraryItemCardFragment);
    }

    /* renamed from: M0 */
    public static final void m218164M0(final EnumC48792ka enumC48792ka, final String str, final Context context, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-242400014);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC48792ka) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-242400014, i15, -1, "com.eg.shareduicomponents.curatedtrips.handleInwardLink (CuratedTripsItineraryView.kt:778)");
            }
            if (enumC48792ka == EnumC48792ka.f194213i || enumC48792ka == EnumC48792ka.f194214j) {
                interfaceC3048aMo12172C.mo12271u(-1376305386);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                    interfaceC3048aMo12172C.mo12271u(-1376301488);
                    boolean z14 = (i15 & 7168) == 2048;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: sv1.h3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C69900h4.m218166N0(interfaceC53449i1, function0);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C36727b8.m109828k(str, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                } else {
                    C65483a.m204830c(C65483a.f262433a, context, str, false, false, false, false, false, 124, null);
                    function0.invoke();
                }
            } else if (enumC48792ka == EnumC48792ka.f194211g) {
                C65483a.m204830c(C65483a.f262433a, context, str, false, false, false, false, false, 124, null);
                function0.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.i3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218168O0(enumC48792ka, str, context, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m218165N(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, InterfaceC53449i1 interfaceC53449i1) {
        m218163M(interfaceC53449i1, affiliatesCuratedTripItineraryItemCardFragment);
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m218166N0(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m218167O(InterfaceC53449i1 interfaceC53449i1) {
        m218163M(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m218168O0(EnumC48792ka enumC48792ka, String str, Context context, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218164M0(enumC48792ka, str, context, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m218169P(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218159K(affiliatesCuratedTripItineraryItemCardFragment, i14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m218170Q(@NotNull final AffiliatesIconText iconText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        int i16;
        Intrinsics.checkNotNullParameter(iconText, "iconText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(565315768);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(iconText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(565315768, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryDayView (CuratedTripsItineraryView.kt:153)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "tag_itinerary_day_view"), 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c2.m48477u5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Icon icon = iconText.getGraphic().getIcon();
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-175289934);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-175288167);
            if (numM195972m != null) {
                i16 = i17;
                c18518c = c18518c2;
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237976g, C3519q2.m15206a(companion, "tag_itinerary_day_icon"), null, Integer.valueOf(EnumC52075c.f208135f.getColor()), interfaceC3048aMo12172C, 432, 8);
            } else {
                c18518c = c18518c2;
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(iconText.getText().getEgdsStylizedTextFragment().getText(), new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7352o(C3519q2.m15206a(companion, "tag_itinerary_day_text"), C42759h.m134762p(c18518c.m48517z5(interfaceC3048aMo12172C, i16) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.y2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218171R(iconText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m218171R(AffiliatesIconText affiliatesIconText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218170Q(affiliatesIconText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m218172S(@NotNull final String description, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-381727326);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(description) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-381727326, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryDescription (CuratedTripsItineraryView.kt:390)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_description");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(description, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7352o(modifierM15206a, 0.0f, C42759h.m134762p(c18518c.m48517z5(interfaceC3048aMo12172C, i16) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 5, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.z2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218173T(description, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m218173T(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218172S(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218174U(androidx.compose.p019ui.Modifier r17, final ac.AffiliatesCuratedTripItineraryItemCardFragment r18, final int r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69900h4.m218174U(androidx.compose.ui.Modifier, ac.w0, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m218175V(Modifier modifier, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, Function1 function1, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m218174U(modifier, affiliatesCuratedTripItineraryItemCardFragment, i14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m218176W(@NotNull final String heading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(116330204);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(116330204, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryHeading (CuratedTripsItineraryView.kt:188)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_heading");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(heading, new AbstractC52073a.e(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7352o(modifierM15206a, 0.0f, C42759h.m134762p(c18518c.m48517z5(interfaceC3048aMo12172C, i16) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.j3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218177X(heading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m218177X(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218176W(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m218178Y(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, final int i14, @NotNull final Function1<? super Boolean, Unit> showLoading, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1933180110);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showLoading) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1933180110, i18, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryItemCard (CuratedTripsItineraryView.kt:409)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1728309132);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_egds_card_view");
            EnumC68178c enumC68178c = EnumC68178c.f272728e;
            interfaceC3048aMo12172C.mo12271u(-1728299798);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sv1.e3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69900h4.m218183b0(item, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46020j(false, modifierM15206a, (Function0) objMo12199O2, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(1862701616, true, new a(item, i17, showLoading, handleSaveResult, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24630, 6, 1000);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (m218179Z(interfaceC53449i1) != null) {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a2.mo12231e(C66903q.m209722U())).getTracking();
                interfaceC3048a2.mo12271u(-41227511);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: sv1.f3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69900h4.m218185c0(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                m218152G0(item, tracking, context, (Function0) objMo12199O3, interfaceC3048a2, (i18 & 14) | 3072, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.g3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218187d0(item, i14, showLoading, handleSaveResult, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final AffiliatesCuratedTripItineraryItemCardFragment m218179Z(InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: a0 */
    public static final void m218181a0(InterfaceC53449i1<AffiliatesCuratedTripItineraryItemCardFragment> interfaceC53449i1, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment) {
        interfaceC53449i1.setValue(affiliatesCuratedTripItineraryItemCardFragment);
    }

    /* renamed from: b0 */
    public static final Unit m218183b0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, InterfaceC53449i1 interfaceC53449i1) {
        m218181a0(interfaceC53449i1, affiliatesCuratedTripItineraryItemCardFragment);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m218185c0(InterfaceC53449i1 interfaceC53449i1) {
        m218181a0(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m218187d0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218178Y(affiliatesCuratedTripItineraryItemCardFragment, i14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m218189e0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1486217957);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1486217957, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryItemCardHeading (CuratedTripsItineraryView.kt:315)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), "tag_itinerary_card_heading_row");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C18465v0.m46468a(item.getHeading().getAffiliatesIconText().getText().getEgdsStylizedTextFragment().getText(), new AbstractC52073a.c(EnumC52076d.f208150g, EnumC52075c.f208135f, C33519j.INSTANCE.m99530f(), null, 8, null), C1998d1.m7352o(C3519q2.m15206a(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null), "tag_itinerary_card_heading"), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.c4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218191f0(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m218191f0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218189e0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m218193g0(final AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, final int i14, @NotNull final Function1<? super Boolean, Unit> showLoading, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i15) {
        AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment2;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1554379251);
        if ((i15 & 6) == 0) {
            affiliatesCuratedTripItineraryItemCardFragment2 = affiliatesCuratedTripItineraryItemCardFragment;
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripItineraryItemCardFragment2) ? 4 : 2) | i15;
        } else {
            affiliatesCuratedTripItineraryItemCardFragment2 = affiliatesCuratedTripItineraryItemCardFragment;
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showLoading) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1554379251, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryItemCardView (CuratedTripsItineraryView.kt:207)");
            }
            Modifier modifierM7561E = C2043r1.m7561E(C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_timeline_container"), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7561E, C42759h.m134762p(c18518c.m48120B5(interfaceC3048aMo12172C, i18) + c18518c.m48469t5(interfaceC3048aMo12172C, i18)), c18518c.m48128C5(interfaceC3048aMo12172C, i18), c18518c.m48128C5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18));
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7351n, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new c(constraintLayoutScope, 0, pairM15574j.m122968b(), affiliatesCuratedTripItineraryItemCardFragment2, i17, showLoading, handleSaveResult)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.u3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218195h0(affiliatesCuratedTripItineraryItemCardFragment, i14, showLoading, handleSaveResult, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m218195h0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, Function1 function1, Function1 function12, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218193g0(affiliatesCuratedTripItineraryItemCardFragment, i14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m218197i0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        AffiliatesIconText affiliatesIconText;
        AffiliatesIconText.Text text;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        AffiliatesIconText affiliatesIconText2;
        AffiliatesIconText.Graphic graphic;
        Icon icon;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(508380483);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(508380483, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryLocation (CuratedTripsItineraryView.kt:659)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 12, null), "tag_itinerary_card_location");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AffiliatesCuratedTripItineraryItemCardFragment.Location location = item.getLocation();
            String token = (location == null || (affiliatesIconText2 = location.getAffiliatesIconText()) == null || (graphic = affiliatesIconText2.getGraphic()) == null || (icon = graphic.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-503682742);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-503681193);
            if (numM195972m != null) {
                i16 = i17;
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237976g, C3519q2.m15206a(companion, "tag_itinerary_card_icon_location"), null, Integer.valueOf(EnumC52075c.f208135f.getColor()), interfaceC3048aMo12172C, 432, 8);
            } else {
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesCuratedTripItineraryItemCardFragment.Location location2 = item.getLocation();
            final String text2 = (location2 == null || (affiliatesIconText = location2.getAffiliatesIconText()) == null || (text = affiliatesIconText.getText()) == null || (egdsStylizedTextFragment = text.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getText();
            interfaceC3048aMo12172C.mo12271u(-503668971);
            if (text2 != null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), "tag_itinerary_card_text_location");
                interfaceC3048aMo12172C.mo12271u(1378953483);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(text2);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.v3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69900h4.m218199j0(text2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text2, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.w3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218201k0(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m218199j0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m218201k0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218197i0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m218203l0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1721388561);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1721388561, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryPrice (CuratedTripsItineraryView.kt:642)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_card_price"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            AffiliatesCuratedTripItineraryItemCardFragment.PriceSection priceSection = item.getPriceSection();
            LodgingPriceSection lodgingPriceSection = priceSection != null ? priceSection.getLodgingPriceSection() : null;
            interfaceC3048aMo12172C.mo12271u(113391601);
            if (lodgingPriceSection != null) {
                C44099k0.m138564o(lodgingPriceSection, null, false, 0, interfaceC3048aMo12172C, 3456, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.m3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218205m0(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m218205m0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218203l0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m218207n0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(483136960);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(483136960, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryReview (CuratedTripsItineraryView.kt:469)");
            }
            final String rating = item.getRating();
            if (rating != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_card_rating");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
                interfaceC3048aMo12172C.mo12271u(-523216049);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(rating);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.s3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69900h4.m218209o0(rating, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(rating, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.t3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218211p0(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m218209o0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m218211p0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218207n0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final void m218213q0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, @NotNull final Function1<? super AffiliatesCuratedTripItineraryItemCardFragment, Unit> handleSeeLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripItineraryItemCardFragment.Button button;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Icon icon;
        Icon icon2;
        AffiliatesCuratedTripItineraryItemCardFragment.OnAffiliatesButton onAffiliatesButton2;
        AffiliatesCuratedTripItineraryItemCardFragment.Button button2;
        UiPrimaryButton uiPrimaryButton2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(handleSeeLinkClick, "handleSeeLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-703977688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleSeeLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-703977688, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItinerarySeeLinkButton (CuratedTripsItineraryView.kt:695)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "tag_itinerary_card_see_link");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C3080h.m12843a(C1998d1.m7351n(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), C2329e.m8720d(C42759h.m134762p(8))), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1364118367);
            long jM47711l5 = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18516a.f60310a.m47711l5(interfaceC3048aMo12172C, C18516a.f60311b) : ColorKt.Color(4294177781L);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(modifierM7573h, jM47711l5, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton = item.getCtaButton();
            String strValueOf = String.valueOf((ctaButton == null || (onAffiliatesButton2 = ctaButton.getOnAffiliatesButton()) == null || (button2 = onAffiliatesButton2.getButton()) == null || (uiPrimaryButton2 = button2.getUiPrimaryButton()) == null) ? null : uiPrimaryButton2.getPrimary());
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "tag_itinerary_card_see_link_button");
            AbstractC72106j.c cVar = new AbstractC72106j.c(strValueOf, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(206612889);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(item) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sv1.q3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69900h4.m218215r0(handleSeeLinkClick, item);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a2, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            AffiliatesCuratedTripItineraryItemCardFragment.CtaButton ctaButton2 = item.getCtaButton();
            String token = (ctaButton2 == null || (onAffiliatesButton = ctaButton2.getOnAffiliatesButton()) == null || (button = onAffiliatesButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null || (icon = uiPrimaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(206621776);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(206623641);
            if (numM195972m != null) {
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237977h, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), "tag_itinerary_card_see_link_icon"), null, Integer.valueOf(EnumC52075c.f208135f.getColor()), interfaceC3048aMo12172C, 48, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.r3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218217s0(item, handleSeeLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final Unit m218215r0(Function1 function1, AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment) {
        function1.invoke(affiliatesCuratedTripItineraryItemCardFragment);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m218217s0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218213q0(affiliatesCuratedTripItineraryItemCardFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final void m218219t0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1549188768);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1549188768, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItinerarySubTitle (CuratedTripsItineraryView.kt:621)");
            }
            final String subtitle = item.getSubtitle();
            if (subtitle != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_itinerary_card_subtitle");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
                interfaceC3048aMo12172C.mo12271u(-1182114257);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(subtitle);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.o3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69900h4.m218221u0(subtitle, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(subtitle, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.p3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218223v0(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u0 */
    public static final Unit m218221u0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m218223v0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218219t0(affiliatesCuratedTripItineraryItemCardFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218225w0(final java.lang.Integer r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69900h4.m218225w0(java.lang.Integer, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x0 */
    public static final Unit m218227x0(Integer num, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218225w0(num, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final void m218229y0(@NotNull final AffiliatesCuratedTripItineraryItemCardFragment item, final AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem, final int i14, @NotNull final Function1<? super Boolean, Unit> showLoading, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Modifier.Companion companion;
        AffiliatesCarousel affiliatesCarousel;
        List<AffiliatesCarousel.Item> listM118724a;
        AffiliatesCarousel.Item item2;
        AffiliatesCarouselItem affiliatesCarouselItem;
        AffiliatesImageCarouselItem affiliatesImageCarouselItem;
        AffiliatesImageCarouselItem.Card card;
        EgdsImageCard egdsImageCard;
        EgdsImageCard.Image image;
        Image image2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(94036625);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsSaveItem) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showLoading) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(94036625, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryTitle (CuratedTripsItineraryView.kt:565)");
            }
            AffiliatesCuratedTripItineraryItemCardFragment.Carousel carousel = item.getCarousel();
            String strM120543g = (carousel == null || (affiliatesCarousel = carousel.getAffiliatesCarousel()) == null || (listM118724a = affiliatesCarousel.m118724a()) == null || (item2 = listM118724a.get(0)) == null || (affiliatesCarouselItem = item2.getAffiliatesCarouselItem()) == null || (affiliatesImageCarouselItem = affiliatesCarouselItem.getAffiliatesImageCarouselItem()) == null || (card = affiliatesImageCarouselItem.getCard()) == null || (egdsImageCard = card.getEgdsImageCard()) == null || (image = egdsImageCard.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120543g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, C3519q2.m15206a(companion2, "tag_itinerary_card_title"), 1.0f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7538e, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 8, null);
            interfaceC3048aMo12172C.mo12271u(-1179201987);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(item);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sv1.k3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69900h4.m218231z0(item, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesStubTripsSaveItemFragment affiliatesStubTripsSaveItemFragment = null;
            C18465v0.m46468a(item.getTitle(), new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(-1179193344);
            if (strM120543g == null) {
                AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment = tripsSaveItem != null ? tripsSaveItem.getAffiliatesTripsSaveItemFragment() : null;
                interfaceC3048aMo12172C.mo12271u(-1179191228);
                if (affiliatesTripsSaveItemFragment == null) {
                    companion = companion2;
                } else {
                    companion = companion2;
                    int i18 = i16 << 3;
                    C68800b2.m215011B0(C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 8, null), "HotelCarouselHotelFavorite"), i14, affiliatesTripsSaveItemFragment.getTripsSaveItem().getTripsSaveItem(), affiliatesTripsSaveItemFragment, showLoading, handleSaveResult, true, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 1572864 | (57344 & i18) | (i18 & 458752), 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                AffiliatesCuratedTripItineraryItemCardFragment.TripsSaveItem tripsSaveItem2 = item.getTripsSaveItem();
                if (tripsSaveItem2 != null) {
                    affiliatesStubTripsSaveItemFragment = tripsSaveItem2.getAffiliatesStubTripsSaveItemFragment();
                }
                AffiliatesStubTripsSaveItemFragment affiliatesStubTripsSaveItemFragment2 = affiliatesStubTripsSaveItemFragment;
                if (affiliatesStubTripsSaveItemFragment2 != null) {
                    C70006w5.m218495u(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 8, null), item, affiliatesStubTripsSaveItemFragment2, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.l3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69900h4.m218140A0(item, tripsSaveItem, i14, showLoading, handleSaveResult, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z0 */
    public static final Unit m218231z0(AffiliatesCuratedTripItineraryItemCardFragment affiliatesCuratedTripItineraryItemCardFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, affiliatesCuratedTripItineraryItemCardFragment.getTitle());
        return Unit.f159932a;
    }
}

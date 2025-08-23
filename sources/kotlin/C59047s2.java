package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C59047s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.C45635i1;
import ly1.C45670z0;
import ly1.LoginResultHandler;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationsGalleryQuery;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.InterfaceC84103o0;
import xy1.WishlistButton;

/* compiled from: ExploreAllGuidesView.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\u001ax\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0086\u0001\u0010\u001e\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008c\u0001\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006'²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwm/k$k;", "data", "Ln0/d3;", "", "", "", "savedDestinations", "Lly1/z0;", "wishlistViewModel", "Lkotlin/Function1;", "", "onTravelGuideClick", "Lly1/l0;", "Lkotlin/ParameterName;", "name", "onLoginResult", "onLoginFlow", "Liz2/c;", "forceRefresh", "E", "(Lwm/k$k;Ln0/d3;Lly1/z0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;I)V", "Lwm/k$l;", "heading", "C", "(Lwm/k$l;Landroidx/compose/runtime/a;I)V", "", "Lwm/k$e;", "cards", "Lke/l;", "scrollAnalytics", "u", "(Ljava/util/List;Lke/l;Ln0/d3;Lly1/z0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;I)V", "card", "isLastElement", "k", "(Lwm/k$e;Lke/l;ZLn0/d3;Lly1/z0;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oy1.s2 */
/* loaded from: classes18.dex */
public final class C59047s2 {

    /* compiled from: ExploreAllGuidesView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.s2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationsGalleryQuery.Card1 f234681d;

        /* renamed from: e */
        public final /* synthetic */ WishlistButton f234682e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f234683f;

        /* renamed from: g */
        public final /* synthetic */ C45670z0 f234684g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f234685h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f234686i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC35841c f234687j;

        /* renamed from: k */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f234688k;

        /* renamed from: l */
        public final /* synthetic */ Ref.FloatRef f234689l;

        /* renamed from: m */
        public final /* synthetic */ String f234690m;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DestinationsGalleryQuery.Card1 card1, WishlistButton wishlistButton, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, C45670z0 c45670z0, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC35841c interfaceC35841c, Function1<? super LoginResultHandler, Unit> function1, Ref.FloatRef floatRef, String str) {
            this.f234681d = card1;
            this.f234682e = wishlistButton;
            this.f234683f = interfaceC53426d3;
            this.f234684g = c45670z0;
            this.f234685h = contextInput;
            this.f234686i = interfaceC74590v;
            this.f234687j = interfaceC35841c;
            this.f234688k = function1;
            this.f234689l = floatRef;
            this.f234690m = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final Unit m184804m(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m184805n(Ref.FloatRef floatRef, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, floatRef.f160325d);
            floatRef.f160325d += 1.0f;
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m184806r(C45670z0 c45670z0, WishlistButton wishlistButton, ContextInput contextInput, InterfaceC74590v interfaceC74590v, InterfaceC35841c interfaceC35841c, Function1 function1) {
            c45670z0.m143905O3(wishlistButton, contextInput, interfaceC74590v, interfaceC35841c, function1);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m184807v(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m184808k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v6 */
        /* renamed from: k */
        public final void m184808k(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier.Companion companion;
            InterfaceC3070c.c cVar;
            ?? r122;
            Modifier.Companion companion2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(859792363, i14, -1, "com.eg.shareduicomponents.destination.gallery.ExploreAllGuidesCard.<anonymous> (ExploreAllGuidesView.kt:218)");
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1362629159);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: oy1.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59047s2.a.m184804m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion3, false, (Function1) objMo12199O, 1, null);
            DestinationsGalleryQuery.Card1 card1 = this.f234681d;
            final WishlistButton wishlistButton = this.f234682e;
            InterfaceC53426d3<Map<String, Boolean>> interfaceC53426d3 = this.f234683f;
            final C45670z0 c45670z0 = this.f234684g;
            final ContextInput contextInput = this.f234685h;
            final InterfaceC74590v interfaceC74590v = this.f234686i;
            final InterfaceC35841c interfaceC35841c = this.f234687j;
            final Function1<LoginResultHandler, Unit> function1 = this.f234688k;
            final Ref.FloatRef floatRef = this.f234689l;
            String str = this.f234690m;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion5.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion6.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion6.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion3, 0.333f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion5.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion6.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion6.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18399a0.m45666b(new AbstractC62206h.Remote(C45622e0.m143698b1(card1), false, null, false, 14, null), C2043r1.m7571f(companion3, 0.0f, 1, null), null, null, EnumC62199a.f247571h, null, null, 0, false, null, null, null, null, interfaceC3048a, 24624, 0, 8172);
            interfaceC3048a.mo12271u(-1934554165);
            if (wishlistButton == null) {
                companion = companion3;
                cVar = null;
                r122 = 0;
            } else {
                companion = companion3;
                cVar = null;
                r122 = 0;
                Modifier modifierM241498f2 = C77028m.m241498f(companion, false, new Function1() { // from class: oy1.p2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59047s2.a.m184805n(floatRef, (InterfaceC77038w) obj);
                    }
                }, 1, null);
                interfaceC3048a.mo12271u(1680630407);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c45670z0) | interfaceC3048a.mo12203Q(wishlistButton) | interfaceC3048a.mo12203Q(contextInput) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(interfaceC35841c) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: oy1.q2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C59047s2.a.m184806r(c45670z0, wishlistButton, contextInput, interfaceC74590v, interfaceC35841c, function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C45635i1.m143789q(modifierM241498f2, wishlistButton, interfaceC53426d3, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            Modifier.Companion companion7 = companion;
            Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion7, 0.666f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7348k(modifierM7538e2, c18518c.m48120B5(interfaceC3048a, i15)), cVar, r122, 3, cVar);
            interfaceC3048a.mo12271u(-1395494926);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: oy1.r2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59047s2.a.m184807v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7561E, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion5.m12808k(), interfaceC3048a, r122);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, r122);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM241495c);
            Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion5.m12809l(), interfaceC3048a, r122);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, r122);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, companion7);
            Function0<InterfaceC3377c> function0M14357a4 = companion6.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion6.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion6.m14362f());
            C18400a1.m45685a(null, new EGDSTypographyAttributes(C45622e0.m143686W0(card1), null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            interfaceC3048a.mo12271u(1680674725);
            if (str == null || str.length() <= 0) {
                companion2 = companion7;
            } else {
                companion2 = companion7;
                C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316550k, EnumC77608b.f316457k), C1998d1.m7352o(companion7, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), str, null, null, interfaceC3048a, AbstractC77610d.Standard.f316509e, 24);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C18465v0.m46468a(C45622e0.m143714h(card1), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(companion2, 0.0f, c18518c.m48517z5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ExploreAllGuidesView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.ExploreAllGuidesViewKt$ExploreAllGuidesView$1$1$1", m123675f = "ExploreAllGuidesView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oy1.s2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234691d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f234692e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f234693f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f234692e = interfaceC74590v;
            this.f234693f = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f234692e, this.f234693f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f234691d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C45622e0.m143643B1(this.f234692e, this.f234693f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m184768A(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: B */
    public static final int m184769B(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: C */
    public static final void m184770C(@NotNull final DestinationsGalleryQuery.Heading1 heading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(535019332);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(535019332, i15, -1, "com.eg.shareduicomponents.destination.gallery.ExploreAllGuidesHeading (ExploreAllGuidesView.kt:103)");
            }
            C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "ExploreAllGuidesHeading"), new EGDSTypographyAttributes(heading.getTitle(), null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59047s2.m184771D(heading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m184771D(DestinationsGalleryQuery.Heading1 heading1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184770C(heading1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m184772E(@NotNull final DestinationsGalleryQuery.ExploreAllGuides data, @NotNull final InterfaceC53426d3<? extends Map<String, Boolean>> savedDestinations, @NotNull final C45670z0 wishlistViewModel, @NotNull final Function1<? super String, Unit> onTravelGuideClick, @NotNull final Function1<? super LoginResultHandler, Unit> onLoginFlow, @NotNull final InterfaceC35841c forceRefresh, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(savedDestinations, "savedDestinations");
        Intrinsics.checkNotNullParameter(wishlistViewModel, "wishlistViewModel");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1883892671);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(savedDestinations) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoginFlow) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1883892671, i15, -1, "com.eg.shareduicomponents.destination.gallery.ExploreAllGuidesView (ExploreAllGuidesView.kt:70)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ClientSideAnalytics clientSideAnalyticsM143713g1 = C45622e0.m143713g1(data);
            ClientSideAnalytics clientSideAnalyticsM143725k1 = C45622e0.m143725k1(data);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1539774234);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143713g1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(tracking, clientSideAnalyticsM143713g1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48493w5(interfaceC3048aMo12172C, i16), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m184770C(data.getHeading(), interfaceC3048aMo12172C, 0);
            m184794u(data.m252664a(), clientSideAnalyticsM143725k1, savedDestinations, wishlistViewModel, onTravelGuideClick, onLoginFlow, forceRefresh, interfaceC3048aMo12172C, (i15 << 3) & 4194176);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59047s2.m184773F(data, savedDestinations, wishlistViewModel, onTravelGuideClick, onLoginFlow, forceRefresh, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m184773F(DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function1, Function1 function12, InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184772E(exploreAllGuides, interfaceC53426d3, c45670z0, function1, function12, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0155  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184784k(@org.jetbrains.annotations.NotNull final p709wm.DestinationsGalleryQuery.Card1 r35, ke.ClientSideAnalytics r36, final boolean r37, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends java.util.Map<java.lang.String, java.lang.Boolean>> r38, @org.jetbrains.annotations.NotNull final ly1.C45670z0 r39, @org.jetbrains.annotations.NotNull final iz2.InterfaceC35841c r40, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C59047s2.m184784k(wm.k$e, ke.l, boolean, n0.d3, ly1.z0, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final int m184785l(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: m */
    public static final void m184786m(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: n */
    public static final int m184787n(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: o */
    public static final void m184788o(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: p */
    public static final Unit m184789p(DestinationsGalleryQuery.Card1 card1, Ref.FloatRef floatRef, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C45622e0.m143686W0(card1) + ", " + C45622e0.m143714h(card1) + ", " + C45622e0.m143695a1(card1));
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, floatRef.f160325d);
        floatRef.f160325d = floatRef.f160325d + 1.0f;
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m184790q(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m184786m(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m184788o(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m184791r(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, boolean z14, ClientSideAnalytics clientSideAnalytics2, WishlistButton wishlistButton) {
        ClientSideAnalytics analytics;
        C45622e0.m143643B1(interfaceC74590v, clientSideAnalytics);
        if (z14) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
        }
        if (wishlistButton != null && (analytics = wishlistButton.getAnalytics()) != null) {
            C45622e0.m143643B1(interfaceC74590v, analytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m184792s(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function1 function1, DestinationsGalleryQuery.Card1 card1) {
        C45622e0.m143643B1(interfaceC74590v, clientSideAnalytics);
        function1.invoke(card1.getAction().getOnUILinkAction().getResource().getValue());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m184793t(DestinationsGalleryQuery.Card1 card1, ClientSideAnalytics clientSideAnalytics, boolean z14, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184784k(card1, clientSideAnalytics, z14, interfaceC53426d3, c45670z0, interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m184794u(@NotNull final List<DestinationsGalleryQuery.Card1> cards, @NotNull final ClientSideAnalytics clientSideAnalytics, @NotNull final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, @NotNull final C45670z0 c45670z0, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super LoginResultHandler, Unit> function12, @NotNull final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14) {
        final ClientSideAnalytics scrollAnalytics = clientSideAnalytics;
        InterfaceC53426d3<? extends Map<String, Boolean>> savedDestinations = interfaceC53426d3;
        C45670z0 wishlistViewModel = c45670z0;
        Function1<? super String, Unit> onTravelGuideClick = function1;
        Function1<? super LoginResultHandler, Unit> onLoginFlow = function12;
        InterfaceC35841c forceRefresh = interfaceC35841c;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(scrollAnalytics, "scrollAnalytics");
        Intrinsics.checkNotNullParameter(savedDestinations, "savedDestinations");
        Intrinsics.checkNotNullParameter(wishlistViewModel, "wishlistViewModel");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(58553801);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(cards) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scrollAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(savedDestinations) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoginFlow) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(forceRefresh) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(58553801, i16, -1, "com.eg.shareduicomponents.destination.gallery.ExploreAllGuidesCardList (ExploreAllGuidesView.kt:123)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(234980749);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(234982285);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ExploreAllGuidesCardList");
            interfaceC3048aMo12172C.mo12271u(234987359);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: oy1.g2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C59047s2.m184796w(interfaceC53449i12, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
            String referrerId = scrollAnalytics.getReferrerId();
            ComposableSize composableSize = new ComposableSize(m184799z(interfaceC53449i1), m184769B(interfaceC53449i12));
            interfaceC3048aMo12172C.mo12271u(235000718);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(scrollAnalytics);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: oy1.h2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C59047s2.m184797x(tracking, scrollAnalytics);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            interfaceC3048aMo12172C.mo12271u(-931671186);
            int i17 = 0;
            for (Object obj : cards) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                DestinationsGalleryQuery.Card1 card1 = (DestinationsGalleryQuery.Card1) obj;
                boolean z14 = true;
                if (i17 != cards.size() - 1) {
                    z14 = false;
                }
                int i19 = i16 << 3;
                int i24 = (i16 & 112) | (i19 & 7168) | (i19 & 57344) | (458752 & (i16 >> 3));
                int i25 = i16 << 6;
                m184784k(card1, scrollAnalytics, z14, savedDestinations, wishlistViewModel, forceRefresh, onTravelGuideClick, onLoginFlow, interfaceC3048aMo12172C, i24 | (3670016 & i25) | (i25 & 29360128), 0);
                scrollAnalytics = clientSideAnalytics;
                savedDestinations = interfaceC53426d3;
                wishlistViewModel = c45670z0;
                onTravelGuideClick = function1;
                onLoginFlow = function12;
                forceRefresh = interfaceC35841c;
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C59047s2.m184798y(cards, clientSideAnalytics, interfaceC53426d3, c45670z0, function1, function12, interfaceC35841c, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final void m184795v(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: w */
    public static final Unit m184796w(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m184795v(interfaceC53449i1, C42769r.m134846g(layoutCoordinates.mo14052b()));
        m184768A(interfaceC53449i12, C42769r.m134845f(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m184797x(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C45622e0.m143643B1(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m184798y(List list, ClientSideAnalytics clientSideAnalytics, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function1, Function1 function12, InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184794u(list, clientSideAnalytics, interfaceC53426d3, c45670z0, function1, function12, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final int m184799z(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }
}

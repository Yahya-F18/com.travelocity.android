package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.selection.C2320b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import hz1.C33410a;
import iz2.InterfaceC35841c;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationsGalleryQuery;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.InterfaceC84103o0;

/* compiled from: WishlistWizardPopularDestinations.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aW\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aO\u0010\u001a\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001f²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function1;", "", "", "onTravelGuideClick", "Lkotlin/Function0;", "", "isSelectedTypeahead", "Lhz1/a;", "wishListViewModel", "Ln0/d3;", "Luz2/d;", "Lwm/k$i;", "state", "Liz2/c;", "forceRefresh", "n", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lhz1/a;Ln0/d3;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lwm/k$k;", "data", "r", "(Lwm/k$k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lhz1/a;Landroidx/compose/runtime/a;I)V", "", "Lwm/k$e;", "cards", "Lke/l;", "scrollAnalytics", "g", "(Ljava/util/List;Lke/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lhz1/a;Landroidx/compose/runtime/a;I)V", "", "heightList", "widthList", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iz1.m, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90414m {

    /* compiled from: WishlistWizardPopularDestinations.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz1.m$a */
    public static final class a implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f137117d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f137118e;

        public a(InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12) {
            this.f137117d = interfaceC53449i1;
            this.f137118e = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m107148a(InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            C90414m.m107133i(this.f137117d, C42769r.m134845f(layoutCoordinates.mo14052b()));
            C90414m.m107135k(this.f137118e, C42769r.m134846g(layoutCoordinates.mo14052b()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m107148a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistWizardPopularDestinations.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz1.m$b */
    public static final class b implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f137119d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideAnalytics f137120e;

        /* renamed from: f */
        public final /* synthetic */ int f137121f;

        /* renamed from: g */
        public final /* synthetic */ List<DestinationsGalleryQuery.Card1> f137122g;

        /* renamed from: h */
        public final /* synthetic */ ClientSideAnalytics f137123h;

        public b(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, int i14, List<DestinationsGalleryQuery.Card1> list, ClientSideAnalytics clientSideAnalytics2) {
            this.f137119d = interfaceC74590v;
            this.f137120e = clientSideAnalytics;
            this.f137121f = i14;
            this.f137122g = list;
            this.f137123h = clientSideAnalytics2;
        }

        /* renamed from: a */
        public final void m107149a() {
            C45622e0.m143643B1(this.f137119d, this.f137120e);
            if (this.f137121f == this.f137122g.size() - 1) {
                C45622e0.m143643B1(this.f137119d, this.f137123h);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m107149a();
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistWizardPopularDestinations.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iz1.m$c */
    public static final class c implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Boolean> f137124d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f137125e;

        /* renamed from: f */
        public final /* synthetic */ int f137126f;

        /* renamed from: g */
        public final /* synthetic */ C33410a f137127g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f137128h;

        /* renamed from: i */
        public final /* synthetic */ ClientSideAnalytics f137129i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f137130j;

        /* renamed from: k */
        public final /* synthetic */ DestinationsGalleryQuery.Card1 f137131k;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<Boolean> function0, InterfaceC53434f1 interfaceC53434f1, int i14, C33410a c33410a, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function1<? super String, Unit> function1, DestinationsGalleryQuery.Card1 card1) {
            this.f137124d = function0;
            this.f137125e = interfaceC53434f1;
            this.f137126f = i14;
            this.f137127g = c33410a;
            this.f137128h = interfaceC74590v;
            this.f137129i = clientSideAnalytics;
            this.f137130j = function1;
            this.f137131k = card1;
        }

        /* renamed from: a */
        public final void m107150a() {
            int i14;
            if (this.f137124d.invoke().booleanValue()) {
                return;
            }
            InterfaceC53434f1 interfaceC53434f1 = this.f137125e;
            if (interfaceC53434f1.getIntValue() != this.f137126f) {
                this.f137127g.m99000w3().setValue(Boolean.TRUE);
                i14 = this.f137126f;
            } else {
                this.f137127g.m99000w3().setValue(Boolean.FALSE);
                i14 = -1;
            }
            interfaceC53434f1.setIntValue(i14);
            C45622e0.m143643B1(this.f137128h, this.f137129i);
            this.f137130j.invoke(this.f137131k.getAction().getOnUILinkAction().getResource().getValue());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m107150a();
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistWizardPopularDestinations.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: iz1.m$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationsGalleryQuery.Card1> f137132d;

        /* renamed from: e */
        public final /* synthetic */ int f137133e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Boolean> f137134f;

        /* compiled from: WishlistWizardPopularDestinations.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iz1.m$d$a */
        public static final class a implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<DestinationsGalleryQuery.Card1> f137135d;

            /* renamed from: e */
            public final /* synthetic */ int f137136e;

            public a(List<DestinationsGalleryQuery.Card1> list, int i14) {
                this.f137135d = list;
                this.f137136e = i14;
            }

            /* renamed from: a */
            public final void m107152a(InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                C77035t.m241632d0(clearAndSetSemantics, C45622e0.m143686W0(this.f137135d.get(this.f137136e)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m107152a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: WishlistWizardPopularDestinations.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: iz1.m$d$b */
        public static final class b implements Function1<InterfaceC3247z0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Boolean> f137137d;

            public b(Function0<Boolean> function0) {
                this.f137137d = function0;
            }

            /* renamed from: a */
            public final void m107153a(InterfaceC3247z0 graphicsLayer) {
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo13162c(this.f137137d.invoke().booleanValue() ? 0.3f : 1.0f);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
                m107153a(interfaceC3247z0);
                return Unit.f159932a;
            }
        }

        public d(List<DestinationsGalleryQuery.Card1> list, int i14, Function0<Boolean> function0) {
            this.f137132d = list;
            this.f137133e = i14;
            this.f137134f = function0;
        }

        /* renamed from: a */
        public final void m107151a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1342866682, i14, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.PopularDestinationList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WishlistWizardPopularDestinations.kt:224)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1920308395);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f137132d) | interfaceC3048a.mo12283y(this.f137133e);
            List<DestinationsGalleryQuery.Card1> list = this.f137132d;
            int i15 = this.f137133e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(list, i15);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(1920314582);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f137134f);
            Function0<Boolean> function0 = this.f137134f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(function0);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM13758a = C3244y0.m13758a(modifierM241495c, (Function1) objMo12199O2);
            List<DestinationsGalleryQuery.Card1> list2 = this.f137132d;
            int i16 = this.f137133e;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM13758a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18399a0.m45666b(new AbstractC62206h.Remote(C45622e0.m143698b1(list2.get(i16)), false, null, false, 14, null), InterfaceC2035o1.m7538e(c2038p1, companion, 0.333f, false, 2, null), null, null, EnumC62199a.f247571h, null, null, 0, false, null, null, null, null, interfaceC3048a, 24576, 0, 8172);
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 0.666f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7348k(modifierM7538e, c18518c.m48120B5(interfaceC3048a, i17)), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18400a1.m45685a(null, new EGDSTypographyAttributes(C45622e0.m143686W0(list2.get(i16)), null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            C18465v0.m46468a(C45622e0.m143714h(list2.get(i16)), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048a, i17), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m107151a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: iz1.m$e */
    public static final class e extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f137138d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list) {
            super(1);
            this.f137138d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f137138d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: iz1.m$f */
    public static final class f extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f137139d;

        /* renamed from: e */
        public final /* synthetic */ List f137140e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f137141f;

        /* renamed from: g */
        public final /* synthetic */ ClientSideAnalytics f137142g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f137143h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f137144i;

        /* renamed from: j */
        public final /* synthetic */ C33410a f137145j;

        /* renamed from: k */
        public final /* synthetic */ Function1 f137146k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1 f137147l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1 f137148m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, List list2, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53434f1 interfaceC53434f1, Function0 function0, C33410a c33410a, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            super(4);
            this.f137139d = list;
            this.f137140e = list2;
            this.f137141f = interfaceC74590v;
            this.f137142g = clientSideAnalytics;
            this.f137143h = interfaceC53434f1;
            this.f137144i = function0;
            this.f137145j = c33410a;
            this.f137146k = function1;
            this.f137147l = interfaceC53449i1;
            this.f137148m = interfaceC53449i12;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            int i17;
            int i18;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            int i19 = i16;
            if ((i19 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i19, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            DestinationsGalleryQuery.Card1 card1 = (DestinationsGalleryQuery.Card1) this.f137139d.get(i14);
            interfaceC3048a.mo12271u(-1907640579);
            ClientSideAnalytics clientSideAnalyticsM143707e1 = C45622e0.m143707e1((DestinationsGalleryQuery.Card1) this.f137140e.get(i14));
            ClientSideAnalytics clientSideAnalyticsM143723k = C45622e0.m143723k((DestinationsGalleryQuery.Card1) this.f137140e.get(i14));
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), "ExploreAllGuidesCard");
            interfaceC3048a.mo12271u(-1169908923);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new a(this.f137147l, this.f137148m);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O);
            String referrerId = clientSideAnalyticsM143707e1.getReferrerId();
            ComposableSize composableSize = new ComposableSize(C90414m.m107132h(this.f137147l), C90414m.m107134j(this.f137148m));
            interfaceC3048a.mo12271u(-1169890531);
            int i24 = (i19 & 112) ^ 48;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f137141f) | interfaceC3048a.mo12203Q(clientSideAnalyticsM143707e1) | ((i24 > 32 && interfaceC3048a.mo12283y(i14)) || (i19 & 48) == 32) | interfaceC3048a.mo12203Q(this.f137140e) | interfaceC3048a.mo12203Q(this.f137142g);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                i17 = i19;
                i18 = i24;
                Object bVar = new b(this.f137141f, clientSideAnalyticsM143707e1, i14, this.f137140e, this.f137142g);
                interfaceC3048a.mo12187I(bVar);
                objMo12199O2 = bVar;
            } else {
                i17 = i19;
                i18 = i24;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, true, null, (Function0) objMo12199O2, 44, null);
            boolean z14 = this.f137143h.getIntValue() == i14;
            interfaceC3048a.mo12271u(-1169877346);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f137144i) | ((i18 > 32 && interfaceC3048a.mo12283y(i14)) || (i17 & 48) == 32) | interfaceC3048a.mo12203Q(this.f137145j) | interfaceC3048a.mo12203Q(this.f137141f) | interfaceC3048a.mo12203Q(clientSideAnalyticsM143723k) | interfaceC3048a.mo12268t(this.f137146k) | interfaceC3048a.mo12203Q(card1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                Object cVar = new c(this.f137144i, this.f137143h, i14, this.f137145j, this.f137141f, clientSideAnalyticsM143723k, this.f137146k, card1);
                interfaceC3048a.mo12187I(cVar);
                objMo12199O3 = cVar;
            }
            interfaceC3048a.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1342866682, true, new d(this.f137140e, i14, this.f137144i), interfaceC3048a, 54), 2, null), null, null, null, this.f137143h.getIntValue() == i14 ? EnumC68178c.f272730g : EnumC68178c.f272728e, false, false, 110, null), C2320b.m8688c(modifierM245735z, z14, false, null, (Function0) objMo12199O3, 6, null), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: WishlistWizardPopularDestinations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.wizard.WishlistWizardPopularDestinationsKt$WizardExploreAllGuidesView$1$1$1", m123675f = "WishlistWizardPopularDestinations.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iz1.m$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f137149d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f137150e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f137151f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f137150e = interfaceC74590v;
            this.f137151f = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f137150e, this.f137151f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f137149d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C45622e0.m143643B1(this.f137150e, this.f137151f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m107131g(@NotNull final List<DestinationsGalleryQuery.Card1> cards, @NotNull final ClientSideAnalytics scrollAnalytics, @NotNull final Function1<? super String, Unit> onTravelGuideClick, @NotNull final Function0<Boolean> isSelectedTypeahead, @NotNull final C33410a wishListViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(scrollAnalytics, "scrollAnalytics");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        Intrinsics.checkNotNullParameter(isSelectedTypeahead, "isSelectedTypeahead");
        Intrinsics.checkNotNullParameter(wishListViewModel, "wishListViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-244839078);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cards) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scrollAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isSelectedTypeahead) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishListViewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-244839078, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.PopularDestinationList (WishlistWizardPopularDestinations.kt:157)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-750769201);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(-1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC53434f1.setIntValue(isSelectedTypeahead.invoke().booleanValue() ? -1 : interfaceC53434f1.getIntValue());
            interfaceC3048aMo12172C.mo12271u(-750764245);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-750762581);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "wishlistWizardPopularDestinations");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier modifierM7569d = C2043r1.m7569d(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, 0.0f, 0.0f, C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i16) + c18518c.m48144E5(interfaceC3048aMo12172C, i16)), 7, null);
            interfaceC3048aMo12172C.mo12271u(1389423940);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(cards) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(scrollAnalytics) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(wishListViewModel) | ((i15 & 896) == 256);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: iz1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90414m.m107136l(cards, tracking, scrollAnalytics, interfaceC53434f1, isSelectedTypeahead, wishListViewModel, onTravelGuideClick, interfaceC53449i1, interfaceC53449i12, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O4 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7739a(modifierM7569d, null, interfaceC2006f1M7342e, false, null, null, null, false, (Function1) objMo12199O4, interfaceC3048a2, 6, Constants.SWIPE_THRESHOLD_VELOCITY);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90414m.m107137m(cards, scrollAnalytics, onTravelGuideClick, isSelectedTypeahead, wishListViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final int m107132h(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: i */
    public static final void m107133i(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: j */
    public static final int m107134j(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: k */
    public static final void m107135k(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: l */
    public static final Unit m107136l(List list, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53434f1 interfaceC53434f1, Function0 function0, C33410a c33410a, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.mo7967j(list.size(), null, new e(list), C76975c.m241306c(-1091073711, true, new f(list, list, interfaceC74590v, clientSideAnalytics, interfaceC53434f1, function0, c33410a, function1, interfaceC53449i1, interfaceC53449i12)));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m107137m(List list, ClientSideAnalytics clientSideAnalytics, Function1 function1, Function0 function0, C33410a c33410a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107131g(list, clientSideAnalytics, function1, function0, c33410a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107138n(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.Boolean> r19, @org.jetbrains.annotations.NotNull final hz1.C33410a r20, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p709wm.DestinationsGalleryQuery.Data>> r21, iz2.InterfaceC35841c r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90414m.m107138n(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, hz1.a, n0.d3, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m107139o(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m107140p(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m107141q(Function1 function1, Function0 function0, C33410a c33410a, InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m107138n(function1, function0, c33410a, interfaceC53426d3, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m107142r(@NotNull final DestinationsGalleryQuery.ExploreAllGuides data, @NotNull Function1<? super String, Unit> onTravelGuideClick, @NotNull Function0<Boolean> isSelectedTypeahead, @NotNull C33410a wishListViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super String, Unit> function1;
        final Function0<Boolean> function0;
        final C33410a c33410a;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onTravelGuideClick, "onTravelGuideClick");
        Intrinsics.checkNotNullParameter(isSelectedTypeahead, "isSelectedTypeahead");
        Intrinsics.checkNotNullParameter(wishListViewModel, "wishListViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-778277817);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTravelGuideClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isSelectedTypeahead) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishListViewModel) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c33410a = wishListViewModel;
            function0 = isSelectedTypeahead;
            function1 = onTravelGuideClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-778277817, i15, -1, "com.eg.shareduicomponents.destination.wishlist.wizard.WizardExploreAllGuidesView (WishlistWizardPopularDestinations.kt:127)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ClientSideAnalytics clientSideAnalyticsM143713g1 = C45622e0.m143713g1(data);
            ClientSideAnalytics clientSideAnalyticsM143725k1 = C45622e0.m143725k1(data);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-2056276209);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143713g1);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(tracking, clientSideAnalyticsM143713g1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m107131g(data.m252664a(), clientSideAnalyticsM143725k1, onTravelGuideClick, isSelectedTypeahead, wishListViewModel, interfaceC3048aMo12172C, (i15 << 3) & 65408);
            function1 = onTravelGuideClick;
            function0 = isSelectedTypeahead;
            c33410a = wishListViewModel;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iz1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90414m.m107143s(data, function1, function0, c33410a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m107143s(DestinationsGalleryQuery.ExploreAllGuides exploreAllGuides, Function1 function1, Function0 function0, C33410a c33410a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107142r(exploreAllGuides, function1, function0, c33410a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

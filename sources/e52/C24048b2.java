package e52;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.google.accompanist.flowlayout.FlowKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import e52.AbstractC24049c;
import e52.C24048b2;
import ge.EgdsStandardLink;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p415lq.StandardMessagingCard;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import s72.C68042r;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: StandardMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022'\b\u0002\u0010\n\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0015\u001a!\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b%\u0010$\u001a\u0017\u0010&\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b&\u0010$\u001a!\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b)\u0010*\u001a\u0015\u0010,\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020+¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Llq/sh;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "link", "", "cardOnClick", "Le52/h;", "actionHandler", "Lkotlin/Function0;", "composableContent", "Lsb3/c;", "borderHighlight", "B", "(Llq/sh;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Le52/h;Lkotlin/jvm/functions/Function2;Lsb3/c;Landroidx/compose/runtime/a;II)V", "heading", "l", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", GrowthMobileProviderImpl.MESSAGE, "n", "Llq/sh$d;", "rightIcon", "z", "(Llq/sh$d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "Llq/sh$c;", OTUXParamsKeys.OT_UX_LINKS, "r", "(Ljava/util/List;Le52/h;Landroidx/compose/runtime/a;I)V", "Llq/fi;", "uiGraphFragment", "x", "(Llq/fi;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "t", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "p", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lge/x7;", "J", "(Lge/x7;)Ljava/lang/String;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.b2 */
/* loaded from: classes19.dex */
public final class C24048b2 {

    /* compiled from: StandardMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.b2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<StandardMessagingCard.Link> f84806d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f84807e;

        public a(List<StandardMessagingCard.Link> list, C24064h c24064h) {
            this.f84806d = list;
            this.f84807e = c24064h;
        }

        /* renamed from: h */
        public static final Unit m70835h(C24064h c24064h, FlightsActionAnalytics flightsActionAnalytics, EgdsStandardLink egdsStandardLink) {
            if (c24064h != null) {
                c24064h.mo70884b(new AbstractC24049c.LinkAction(flightsActionAnalytics, uq4.f202407h, egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri()));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m70836g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(16162352, i14, -1, "com.eg.shareduicomponents.flights.internal.InlineLinks.<anonymous> (StandardMessagingCard.kt:158)");
            }
            List<StandardMessagingCard.Link> list = this.f84806d;
            final C24064h c24064h = this.f84807e;
            for (StandardMessagingCard.Link link : list) {
                final EgdsStandardLink egdsStandardLink = link.getEgdsStandardLink();
                final FlightsActionAnalytics flightsActionAnalytics = new FlightsActionAnalytics(null, egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics(), null, 4, null);
                AbstractC72106j.c cVar = new AbstractC72106j.c(link.getEgdsStandardLink().getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EGDSStandardMessagingCardPrimaryLink");
                interfaceC3048a.mo12271u(918669224);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c24064h) | interfaceC3048a.mo12203Q(flightsActionAnalytics) | interfaceC3048a.mo12203Q(egdsStandardLink);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: e52.a2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24048b2.a.m70835h(c24064h, flightsActionAnalytics, egdsStandardLink);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048a, AbstractC72106j.c.f289105k | 48, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m70836g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: StandardMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.StandardMessagingCardKt$StandardMessagingCard$2$1$1", m123675f = "StandardMessagingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: e52.b2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f84808d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f84809e;

        /* renamed from: f */
        public final /* synthetic */ StandardMessagingCard.ImpressionTracking f84810f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, StandardMessagingCard.ImpressionTracking impressionTracking, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f84809e = interfaceC74590v;
            this.f84810f = impressionTracking;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f84809e, this.f84810f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f84808d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f84809e, this.f84810f.getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StandardMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: e52.b2$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ StandardMessagingCard f84811d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f84812e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f84813f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(StandardMessagingCard standardMessagingCard, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C24064h c24064h) {
            this.f84811d = standardMessagingCard;
            this.f84812e = function2;
            this.f84813f = c24064h;
        }

        /* renamed from: a */
        public final void m70837a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(9782208, i15, -1, "com.eg.shareduicomponents.flights.internal.StandardMessagingCard.<anonymous> (StandardMessagingCard.kt:68)");
            }
            StandardMessagingCard.Graphic graphic = this.f84811d.getGraphic();
            UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, it);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            StandardMessagingCard standardMessagingCard = this.f84811d;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f84812e;
            C24064h c24064h = this.f84813f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            interfaceC3048a.mo12271u(-775981694);
            if (uIGraphicFragment != null) {
                Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7511a(companion, 1.0f, false), 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
                if (uIGraphicFragment.getOnIcon() != null) {
                    interfaceC3048a.mo12271u(724229304);
                    C24048b2.m70827t(uIGraphicFragment, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else if (uIGraphicFragment.getOnIllustration() != null) {
                    interfaceC3048a.mo12271u(724384304);
                    C24048b2.m70829v(uIGraphicFragment, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else if (uIGraphicFragment.getOnMark() != null) {
                    interfaceC3048a.mo12271u(724538808);
                    C24048b2.m70831x(uIGraphicFragment, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(724650005);
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 5.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            C24048b2.m70819l(standardMessagingCard.getHeading(), interfaceC3048a, 0);
            C24048b2.m70821n(standardMessagingCard.getMessage(), interfaceC3048a, 0);
            List<StandardMessagingCard.Link> listM141708d = standardMessagingCard.m141708d();
            interfaceC3048a.mo12271u(962597962);
            if (listM141708d != null) {
                C24048b2.m70825r(listM141708d, c24064h, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(962601974);
            if (function2 != null) {
                function2.invoke(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C24048b2.m70833z(standardMessagingCard.getRightIcon(), C1998d1.m7352o(c2038p1.mo7511a(companion, 1.0f, false), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m70837a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m70798A(StandardMessagingCard.RightIcon rightIcon, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70833z(rightIcon, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70799B(@org.jetbrains.annotations.NotNull final p415lq.StandardMessagingCard r23, androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, e52.C24064h r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, sb3.EnumC68178c r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24048b2.m70799B(lq.sh, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, e52.h, kotlin.jvm.functions.Function2, sb3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m70800C(String str) {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m70801D(StandardMessagingCard standardMessagingCard, Function1 function1) {
        StandardMessagingCard.Link link;
        List<StandardMessagingCard.Link> listM141708d = standardMessagingCard.m141708d();
        EgdsStandardLink egdsStandardLink = (listM141708d == null || (link = (StandardMessagingCard.Link) CollectionsKt.firstOrNull(listM141708d)) == null) ? null : link.getEgdsStandardLink();
        String strM70807J = egdsStandardLink != null ? m70807J(egdsStandardLink) : null;
        if (function1 != null) {
            function1.invoke(strM70807J);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m70802E(StandardMessagingCard standardMessagingCard, Modifier modifier, Function1 function1, C24064h c24064h, Function2 function2, EnumC68178c enumC68178c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70799B(standardMessagingCard, modifier, function1, c24064h, function2, enumC68178c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: J */
    public static final String m70807J(@NotNull EgdsStandardLink data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getLinkAction().getUiLinkAction().getResource().getUri().getValue();
    }

    /* renamed from: l */
    public static final void m70819l(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1663703522);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1663703522, i15, -1, "com.eg.shareduicomponents.flights.internal.CardHeading (StandardMessagingCard.kt:112)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "EGDSStandardMessagingCardHeading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70820m(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m70820m(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70819l(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m70821n(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(33628029);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(33628029, i15, -1, "com.eg.shareduicomponents.flights.internal.CardMessage (StandardMessagingCard.kt:125)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70822o(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m70822o(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70821n(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m70823p(@NotNull final Icon icon, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(680294299);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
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
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(680294299, i16, -1, "com.eg.shareduicomponents.flights.internal.IconToEgdsIcon (StandardMessagingCard.kt:222)");
            }
            Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), C68031g.m213507b(icon.getSize()), modifier2, icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048aMo12172C, (i16 << 3) & 896, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70824q(icon, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m70824q(Icon icon, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70823p(icon, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m70825r(final List<StandardMessagingCard.Link> list, final C24064h c24064h, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-869546186);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-869546186, i15, -1, "com.eg.shareduicomponents.flights.internal.InlineLinks (StandardMessagingCard.kt:153)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            FlowKt.m49506c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), null, null, c18518c.m48144E5(interfaceC3048aMo12172C, i16), null, 0.0f, null, C76975c.m241308e(16162352, true, new a(list, c24064h), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 118);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70826s(list, c24064h, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m70826s(List list, C24064h c24064h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70825r(list, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m70827t(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-645845418);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-645845418, i15, -1, "com.eg.shareduicomponents.flights.internal.MessagingCardGraphicAsIcon (StandardMessagingCard.kt:212)");
            }
            UIGraphicFragment.OnIcon onIcon = uiGraphFragment.getOnIcon();
            Icon icon = onIcon != null ? onIcon.getIcon() : null;
            if (icon != null) {
                m70823p(icon, C3519q2.m15206a(Modifier.INSTANCE, "IconGraphic"), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70828u(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m70828u(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70827t(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m70829v(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1120521133);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1120521133, i15, -1, "com.eg.shareduicomponents.flights.internal.MessagingCardGraphicAsIllustration (StandardMessagingCard.kt:196)");
            }
            UIGraphicFragment.OnIllustration onIllustration = uiGraphFragment.getOnIllustration();
            if (onIllustration == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "IllustrationGraphic");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 14, null);
                String description = onIllustration.getDescription();
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(remote, modifierM15206a, description, new AbstractC62205g.SizeValue(c18518c.m48354f2(interfaceC3048aMo12172C, i16), c18518c.m48354f2(interfaceC3048aMo12172C, i16), null), EnumC62199a.f247572i, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8160);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.z1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70830w(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m70830w(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70829v(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m70831x(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Mark mark;
        Mark mark2;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1179303594);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1179303594, i15, -1, "com.eg.shareduicomponents.flights.internal.MessagingCardGraphicAsMark (StandardMessagingCard.kt:185)");
            }
            UIGraphicFragment.OnMark onMark = uiGraphFragment.getOnMark();
            String description = null;
            String token = (onMark == null || (mark2 = onMark.getMark()) == null) ? null : mark2.getToken();
            interfaceC3048aMo12172C.mo12271u(-669621721);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MarkGraphic");
                UIGraphicFragment.OnMark onMark2 = uiGraphFragment.getOnMark();
                if (onMark2 != null && (mark = onMark2.getMark()) != null) {
                    description = mark.getDescription();
                }
                C18430g0.m45932a(iIntValue, modifierM15206a, description, interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70832y(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m70832y(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m70831x(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m70833z(final StandardMessagingCard.RightIcon rightIcon, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1725028892);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rightIcon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1725028892, i15, -1, "com.eg.shareduicomponents.flights.internal.RightIcon (StandardMessagingCard.kt:135)");
            }
            if (rightIcon != null) {
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
                m70823p(rightIcon.getIcon(), C3519q2.m15206a(Modifier.INSTANCE, "rightIcon"), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.v1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24048b2.m70798A(rightIcon, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

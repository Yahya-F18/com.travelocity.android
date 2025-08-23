package xs1;

import a03.InterfaceC0087n;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.LazyListState;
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
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsBadge;
import ge.EgdsStandardBadge;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md.DashBoardAccountQuery;
import md.TravelProfileSummaryQuery;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68039o;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import ws2.C80830a;
import xv3.InterfaceC84103o0;

/* compiled from: ConnectionsProfileCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aO\u0010\u000f\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0011\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyColumnState", "", "visibility", "Lkotlin/Function0;", "", "viewPublicProfile", "e", "(Landroidx/compose/foundation/lazy/LazyListState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lmd/a$e;", "dashBoardValue", "Lmd/e$d;", "universalProfileState", "j", "(Ln0/d3;Ln0/d3;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "g", "(Ln0/d3;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;I)V", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs1.h */
/* loaded from: classes18.dex */
public final class C83916h {

    /* compiled from: ConnectionsProfileCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.connections.onegraphconnection.ConnectionsProfileCardKt$ConnectionsProfileCard$1$1", m123675f = "ConnectionsProfileCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xs1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f346208d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<DashBoardAccountQuery.Data> f346209e;

        /* renamed from: f */
        public final /* synthetic */ DashBoardAccountQuery f346210f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0087n<TravelProfileSummaryQuery.Data> f346211g;

        /* renamed from: h */
        public final /* synthetic */ TravelProfileSummaryQuery f346212h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<DashBoardAccountQuery.Data> interfaceC0087n, DashBoardAccountQuery dashBoardAccountQuery, InterfaceC0087n<TravelProfileSummaryQuery.Data> interfaceC0087n2, TravelProfileSummaryQuery travelProfileSummaryQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f346209e = interfaceC0087n;
            this.f346210f = dashBoardAccountQuery;
            this.f346211g = interfaceC0087n2;
            this.f346212h = travelProfileSummaryQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f346209e, this.f346210f, this.f346211g, this.f346212h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f346208d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f346209e, this.f346210f, null, null, false, 14, null);
            InterfaceC0087n.a.m243a(this.f346211g, this.f346212h, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConnectionsProfileCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<DashBoardAccountQuery.Data>> f346213d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<DashBoardAccountQuery.Data>> interfaceC53426d3) {
            this.f346213d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m264162a(InterfaceC3048a interfaceC3048a, int i14) {
            String str;
            Modifier.Companion companion;
            int i15;
            InterfaceC3048a interfaceC3048a2;
            Modifier.Companion companion2;
            DashBoardAccountQuery.UniversalProfile universalProfile;
            DashBoardAccountQuery.Dashboard dashboard;
            DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent;
            List<DashBoardAccountQuery.PublicProfileOption> listM146928c;
            DashBoardAccountQuery.PublicProfileOption publicProfileOption;
            DashBoardAccountQuery.Card card;
            DashBoardAccountQuery.RightIcon rightIcon;
            Icon icon;
            DashBoardAccountQuery.UniversalProfile universalProfile2;
            DashBoardAccountQuery.Dashboard dashboard2;
            DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent2;
            List<DashBoardAccountQuery.PublicProfileOption> listM146928c2;
            DashBoardAccountQuery.PublicProfileOption publicProfileOption2;
            DashBoardAccountQuery.Card card2;
            DashBoardAccountQuery.UniversalProfile universalProfile3;
            DashBoardAccountQuery.Dashboard dashboard3;
            DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent3;
            List<DashBoardAccountQuery.PublicProfileOption> listM146928c3;
            DashBoardAccountQuery.PublicProfileOption publicProfileOption3;
            DashBoardAccountQuery.Card card3;
            DashBoardAccountQuery.Graphic graphic;
            Icon icon2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-309953563, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleBottomProfileView.<anonymous> (ConnectionsProfileCard.kt:191)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i16)), "oneGraphProfileCardViewYourProfile");
            InterfaceC53426d3<AbstractC76863d<DashBoardAccountQuery.Data>> interfaceC53426d3 = this.f346213d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            DashBoardAccountQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
            String token = (dataMo240752a == null || (universalProfile3 = dataMo240752a.getUniversalProfile()) == null || (dashboard3 = universalProfile3.getDashboard()) == null || (onUniversalProfileDashboardComponent3 = dashboard3.getOnUniversalProfileDashboardComponent()) == null || (listM146928c3 = onUniversalProfileDashboardComponent3.m146928c()) == null || (publicProfileOption3 = (DashBoardAccountQuery.PublicProfileOption) CollectionsKt.m123365x0(listM146928c3, 0)) == null || (card3 = publicProfileOption3.getCard()) == null || (graphic = card3.getGraphic()) == null || (icon2 = graphic.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048a.mo12271u(-510045055);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-510041833);
            if (numM195972m != null) {
                companion = companion3;
                i15 = 0;
                str = "icon__";
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237977h, C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a, i16), 0.0f, 11, null), "oneGraphUniversalProfileIcon"), null, null, interfaceC3048a, 48, 24);
            } else {
                str = "icon__";
                companion = companion3;
                i15 = 0;
            }
            interfaceC3048a.mo12262r();
            DashBoardAccountQuery.Data dataMo240752a2 = interfaceC53426d3.getValue().mo240752a();
            String message = (dataMo240752a2 == null || (universalProfile2 = dataMo240752a2.getUniversalProfile()) == null || (dashboard2 = universalProfile2.getDashboard()) == null || (onUniversalProfileDashboardComponent2 = dashboard2.getOnUniversalProfileDashboardComponent()) == null || (listM146928c2 = onUniversalProfileDashboardComponent2.m146928c()) == null || (publicProfileOption2 = (DashBoardAccountQuery.PublicProfileOption) CollectionsKt.m123365x0(listM146928c2, i15)) == null || (card2 = publicProfileOption2.getCard()) == null) ? null : card2.getMessage();
            interfaceC3048a.mo12271u(-510018613);
            if (message != null) {
                Modifier.Companion companion5 = companion;
                companion2 = companion5;
                C18465v0.m46468a(message, new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99530f(), null, 10, null), C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion5, 1.0f, false, 2, null), "oneGraphUniversalProfileMessage"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                companion2 = companion;
            }
            interfaceC3048a2.mo12262r();
            DashBoardAccountQuery.Data dataMo240752a3 = interfaceC53426d3.getValue().mo240752a();
            String token2 = (dataMo240752a3 == null || (universalProfile = dataMo240752a3.getUniversalProfile()) == null || (dashboard = universalProfile.getDashboard()) == null || (onUniversalProfileDashboardComponent = dashboard.getOnUniversalProfileDashboardComponent()) == null || (listM146928c = onUniversalProfileDashboardComponent.m146928c()) == null || (publicProfileOption = (DashBoardAccountQuery.PublicProfileOption) CollectionsKt.m123365x0(listM146928c, i15)) == null || (card = publicProfileOption.getCard()) == null || (rightIcon = card.getRightIcon()) == null || (icon = rightIcon.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a2.mo12271u(-509991807);
            Integer numM195972m2 = token2 != null ? C62963h.m195972m(token2, str, interfaceC3048a2, 48, i15) : null;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-509988706);
            if (numM195972m2 != null) {
                C18470y.m46500a(numM195972m2.intValue(), EnumC59867a.f237977h, C3519q2.m15206a(companion2, "dashBoardProfileOptionIcon"), null, null, interfaceC3048a2, 432, 24);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264162a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConnectionsProfileCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.h$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<TravelProfileSummaryQuery.Data>> f346214d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC76863d<TravelProfileSummaryQuery.Data>> interfaceC53426d3) {
            this.f346214d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m264163a(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            TravelProfileSummaryQuery.UniversalProfile universalProfile;
            TravelProfileSummaryQuery.TravelerProfileSummary travelerProfileSummary;
            TravelProfileSummaryQuery.OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent;
            TravelProfileSummaryQuery.TierBadge tierBadge;
            TravelProfileSummaryQuery.Badge badge;
            EgdsBadge egdsBadge;
            TravelProfileSummaryQuery.UniversalProfile universalProfile2;
            TravelProfileSummaryQuery.TravelerProfileSummary travelerProfileSummary2;
            TravelProfileSummaryQuery.OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent2;
            TravelProfileSummaryQuery.UniversalProfile universalProfile3;
            TravelProfileSummaryQuery.TravelerProfileSummary travelerProfileSummary3;
            TravelProfileSummaryQuery.OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent3;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-254217151, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleCardUi.<anonymous>.<anonymous> (ConnectionsProfileCard.kt:104)");
            }
            InterfaceC53426d3<AbstractC76863d<TravelProfileSummaryQuery.Data>> interfaceC53426d3 = this.f346214d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(modifierM7538e, c18518c.m48128C5(interfaceC3048a, i16), c18518c.m48120B5(interfaceC3048a, i16), c18518c.m48128C5(interfaceC3048a, i16), c18518c.m48120B5(interfaceC3048a, i16)), "oneGraphProfileCardBasicInfoColumn");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            TravelProfileSummaryQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
            EgdsStandardBadge egdsStandardBadge = null;
            String title = (dataMo240752a == null || (universalProfile3 = dataMo240752a.getUniversalProfile()) == null || (travelerProfileSummary3 = universalProfile3.getTravelerProfileSummary()) == null || (onUniversalProfileTravelerProfileSummaryComponent3 = travelerProfileSummary3.getOnUniversalProfileTravelerProfileSummaryComponent()) == null) ? null : onUniversalProfileTravelerProfileSummaryComponent3.getTitle();
            interfaceC3048a.mo12271u(-763474425);
            if (title != null) {
                C18400a1.m45685a(C3519q2.m15206a(companion, "titleTravelerComposable"), new EGDSTypographyAttributes(title, null, true, null, null, 0, 58, null), AbstractC52077e.f.f208203b, interfaceC3048a, (AbstractC52077e.f.f208212k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), interfaceC3048a, 0);
            TravelProfileSummaryQuery.Data dataMo240752a2 = interfaceC53426d3.getValue().mo240752a();
            String email = (dataMo240752a2 == null || (universalProfile2 = dataMo240752a2.getUniversalProfile()) == null || (travelerProfileSummary2 = universalProfile2.getTravelerProfileSummary()) == null || (onUniversalProfileTravelerProfileSummaryComponent2 = travelerProfileSummary2.getOnUniversalProfileTravelerProfileSummaryComponent()) == null) ? null : onUniversalProfileTravelerProfileSummaryComponent2.getEmail();
            interfaceC3048a.mo12271u(-763447889);
            if (email == null) {
                i15 = i16;
            } else {
                i15 = i16;
                C18400a1.m45685a(C3519q2.m15206a(companion, "emailTravelerComposable"), new EGDSTypographyAttributes(email, null, true, null, null, 0, 58, null), AbstractC52077e.q.f208310b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.q.f208319k << 6), 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            TravelProfileSummaryQuery.Data dataMo240752a3 = interfaceC53426d3.getValue().mo240752a();
            if (dataMo240752a3 != null && (universalProfile = dataMo240752a3.getUniversalProfile()) != null && (travelerProfileSummary = universalProfile.getTravelerProfileSummary()) != null && (onUniversalProfileTravelerProfileSummaryComponent = travelerProfileSummary.getOnUniversalProfileTravelerProfileSummaryComponent()) != null && (tierBadge = onUniversalProfileTravelerProfileSummaryComponent.getTierBadge()) != null && (badge = tierBadge.getBadge()) != null && (egdsBadge = badge.getEgdsBadge()) != null) {
                egdsStandardBadge = egdsBadge.getEgdsStandardBadge();
            }
            interfaceC3048a.mo12271u(-1935697986);
            if (egdsStandardBadge != null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 11, null), "universalProfileBadge");
                String accessibility = egdsStandardBadge.getAccessibility();
                String text = egdsStandardBadge.getText();
                if (text == null) {
                    text = "";
                }
                C7810a.m32195a(new AbstractC77610d.Loyalty(C68039o.m213530j(egdsStandardBadge.getTheme()), EnumC77608b.f316457k), modifierM15206a2, text, null, accessibility, interfaceC3048a, AbstractC77610d.Loyalty.f316501e, 8);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264163a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264155e(@org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.LazyListState r19, boolean r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xs1.C83916h.m264155e(androidx.compose.foundation.lazy.LazyListState, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m264156f(LazyListState lazyListState, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264155e(lazyListState, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m264157g(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<DashBoardAccountQuery.Data>> dashBoardValue, @NotNull final Function0<Unit> viewPublicProfile, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48517z5;
        DashBoardAccountQuery.UniversalProfile universalProfile;
        DashBoardAccountQuery.Dashboard dashboard;
        DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent;
        List<DashBoardAccountQuery.PublicProfileOption> listM146928c;
        Intrinsics.checkNotNullParameter(dashBoardValue, "dashBoardValue");
        Intrinsics.checkNotNullParameter(viewPublicProfile, "viewPublicProfile");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1631658831);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dashBoardValue) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewPublicProfile) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1631658831, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleBottomProfileView (ConnectionsProfileCard.kt:168)");
            }
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            Modifier.Companion companion = Modifier.INSTANCE;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-330479486);
                fM48517z5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-330421950);
                fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, fM48517z5, 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            DashBoardAccountQuery.Data dataMo240752a = dashBoardValue.getValue().mo240752a();
            if (dataMo240752a != null && (universalProfile = dataMo240752a.getUniversalProfile()) != null && (dashboard = universalProfile.getDashboard()) != null && (onUniversalProfileDashboardComponent = dashboard.getOnUniversalProfileDashboardComponent()) != null && (listM146928c = onUniversalProfileDashboardComponent.m146928c()) != null && (!listM146928c.isEmpty())) {
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(682088152);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xs1.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83916h.m264158h(interfaceC74591w, viewPublicProfile);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-309953563, true, new b(dashBoardValue), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2258n.m8471d(modifierM7573h, false, null, null, (Function0) objMo12199O, 7, null), "oneGraphProfileCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83916h.m264159i(dashBoardValue, viewPublicProfile, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m264158h(InterfaceC74591w interfaceC74591w, Function0 function0) {
        C80830a.m255751B(C74592x.m234673a(interfaceC74591w), null, 1, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m264159i(InterfaceC53426d3 interfaceC53426d3, Function0 function0, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264157g(interfaceC53426d3, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264160j(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<md.DashBoardAccountQuery.Data>> r25, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<md.TravelProfileSummaryQuery.Data>> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xs1.C83916h.m264160j(n0.d3, n0.d3, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m264161k(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Function0 function0, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264160j(interfaceC53426d3, interfaceC53426d32, function0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

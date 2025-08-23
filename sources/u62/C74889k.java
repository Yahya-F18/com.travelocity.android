package u62;

import android.content.res.Resources;
import android.util.Log;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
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
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsDismissAction;
import ge.EgdsStandardLink;
import hq1.C32718a;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46996bm;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import p396l2.C42759h;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import s72.C68031g;
import s72.C68042r;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import u62.C74889k;
import us.HomeCard;
import us.HomeDismissAction;
import us.HomeUiSecondaryButton;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: FinishBookingCard.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u000626\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a½\u0001\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0007\u001a\u00020\u000626\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0001¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lus/f;", "card", "", "headingTitle", "Landroidx/compose/ui/Modifier;", "modifier", "", "isFnFVersion", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "resource", "Lke/l;", "clientSideAnalytics", "", "onClickAction", "Lkotlin/Function0;", "onClosedIconClicked", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lus/f;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "headText", "", "Lus/f$m;", "subTexts", "Lus/f$b;", "button", "Lus/f$i;", "link", "Lus/f$e;", "dismiss", "impressionAnalyticEvent", "onClosedClicked", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lke/c2;Ljava/lang/String;Ljava/util/List;Lus/f$b;Lus/f$i;Lus/f$e;Lke/l;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u62.k */
/* loaded from: classes19.dex */
public final class C74889k {

    /* compiled from: FinishBookingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u62.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f302780d;

        /* renamed from: e */
        public final /* synthetic */ String f302781e;

        /* renamed from: f */
        public final /* synthetic */ boolean f302782f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f302783g;

        /* renamed from: h */
        public final /* synthetic */ ClientSideAnalytics f302784h;

        /* renamed from: i */
        public final /* synthetic */ Image f302785i;

        /* renamed from: j */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f302786j;

        /* renamed from: k */
        public final /* synthetic */ UiLinkAction f302787k;

        /* renamed from: l */
        public final /* synthetic */ HomeCard.Button f302788l;

        /* renamed from: m */
        public final /* synthetic */ EgdsStandardLink f302789m;

        /* renamed from: n */
        public final /* synthetic */ String f302790n;

        /* renamed from: o */
        public final /* synthetic */ HomeCard.DismissAction f302791o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f302792p;

        /* renamed from: q */
        public final /* synthetic */ List<HomeCard.Secondary> f302793q;

        /* compiled from: FinishBookingCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: u62.k$a$a, reason: collision with other inner class name */
        public static final class C90170a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f302794d;

            /* renamed from: e */
            public final /* synthetic */ ClientSideAnalytics f302795e;

            /* renamed from: f */
            public final /* synthetic */ Image f302796f;

            /* renamed from: g */
            public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f302797g;

            /* renamed from: h */
            public final /* synthetic */ UiLinkAction f302798h;

            /* renamed from: i */
            public final /* synthetic */ HomeCard.Button f302799i;

            /* renamed from: j */
            public final /* synthetic */ EgdsStandardLink f302800j;

            /* renamed from: k */
            public final /* synthetic */ String f302801k;

            /* renamed from: l */
            public final /* synthetic */ HomeCard.DismissAction f302802l;

            /* renamed from: m */
            public final /* synthetic */ Function0<Unit> f302803m;

            /* renamed from: n */
            public final /* synthetic */ List<HomeCard.Secondary> f302804n;

            /* compiled from: FinishBookingCard.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingCardKt$FinishBookingCardComponent$1$1$1$2$1", m123675f = "FinishBookingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: u62.k$a$a$a, reason: collision with other inner class name */
            public static final class C90171a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f302805d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC74590v f302806e;

                /* renamed from: f */
                public final /* synthetic */ ClientSideAnalytics f302807f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90171a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super C90171a> continuation) {
                    super(2, continuation);
                    this.f302806e = interfaceC74590v;
                    this.f302807f = clientSideAnalytics;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90171a(this.f302806e, this.f302807f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f302805d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    C68042r.m213549l(this.f302806e, this.f302807f);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C90171a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90170a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Image image, Function2<? super String, ? super ClientSideAnalytics, Unit> function2, UiLinkAction uiLinkAction, HomeCard.Button button, EgdsStandardLink egdsStandardLink, String str, HomeCard.DismissAction dismissAction, Function0<Unit> function0, List<HomeCard.Secondary> list) {
                this.f302794d = interfaceC74590v;
                this.f302795e = clientSideAnalytics;
                this.f302796f = image;
                this.f302797g = function2;
                this.f302798h = uiLinkAction;
                this.f302799i = button;
                this.f302800j = egdsStandardLink;
                this.f302801k = str;
                this.f302802l = dismissAction;
                this.f302803m = function0;
                this.f302804n = list;
            }

            /* renamed from: C */
            public static final Unit m235223C(Image image) {
                Log.e("FinishBookingComponent", "Error loading image: " + (image != null ? image.m120543g() : null));
                return Unit.f159932a;
            }

            /* renamed from: r */
            public static final Unit m235230r(Function2 function2, UiLinkAction uiLinkAction) {
                String value;
                UiLinkAction.Resource resource;
                Uri uri;
                if (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) {
                    value = "";
                }
                function2.invoke(value, new ClientSideAnalytics("FinishBookingPropertyImage", "App.FinishYourBooking.HomeCard.PropertyImage.Clicked", vr0.f205000g));
                return Unit.f159932a;
            }

            /* renamed from: v */
            public static final Unit m235231v(HomeCard.Button button, Function2 function2) {
                String value;
                ClientSideAnalytics clientSideAnalytics;
                UiLinkAction.Analytics analytics;
                UiLinkAction.Resource resource;
                Uri uri;
                HomeUiSecondaryButton homeUiSecondaryButton;
                HomeUiSecondaryButton.Action action;
                UiLinkAction uiLinkAction = (button == null || (homeUiSecondaryButton = button.getHomeUiSecondaryButton()) == null || (action = homeUiSecondaryButton.getAction()) == null) ? null : action.getUiLinkAction();
                if (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) {
                    value = "";
                }
                if (uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
                    clientSideAnalytics = new ClientSideAnalytics("FinishBookingButton", "App.LS.checkout.button.Clicked", vr0.f205000g);
                }
                function2.invoke(value, clientSideAnalytics);
                return Unit.f159932a;
            }

            /* renamed from: w */
            public static final Unit m235232w(Function2 function2, UiLinkAction uiLinkAction) {
                String value;
                ClientSideAnalytics clientSideAnalytics;
                UiLinkAction.Analytics analytics;
                UiLinkAction.Resource resource;
                Uri uri;
                if (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) {
                    value = "";
                }
                if (uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
                    clientSideAnalytics = new ClientSideAnalytics("FinishBookingPropertyDetail", "App.LS.FinishBooking.property.detail", vr0.f205000g);
                }
                function2.invoke(value, clientSideAnalytics);
                return Unit.f159932a;
            }

            /* renamed from: x */
            public static final Unit m235233x(Function2 function2, UiLinkAction uiLinkAction) {
                String value;
                UiLinkAction.Resource resource;
                Uri uri;
                if (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (value = uri.getValue()) == null) {
                    value = "";
                }
                function2.invoke(value, new ClientSideAnalytics("FinishBookingPropertyTitle", "App.FinishYourBooking.HomeCard.PropertyTitle.Clicked", vr0.f205000g));
                return Unit.f159932a;
            }

            /* renamed from: y */
            public static final Unit m235234y(Function0 function0, EgdsDismissAction egdsDismissAction, InterfaceC74590v interfaceC74590v) {
                String referrerId;
                String linkName;
                EgdsDismissAction.Analytics analytics;
                function0.invoke();
                ClientSideAnalytics clientSideAnalytics = (egdsDismissAction == null || (analytics = egdsDismissAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
                if (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
                    referrerId = "App.LS.checkout.card.removed";
                }
                String str = referrerId;
                if (clientSideAnalytics == null || (linkName = clientSideAnalytics.getLinkName()) == null) {
                    linkName = "FinishYourBookingClose";
                }
                InterfaceC74590v.a.m234672f(interfaceC74590v, str, linkName, vr0.f205000g.toString(), null, 8, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m235235n(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* renamed from: n */
            public final void m235235n(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                EnumC62199a enumC62199aM96930d;
                long jM47115Og;
                String description;
                String text;
                HomeUiSecondaryButton homeUiSecondaryButton;
                HomeDismissAction.DismissAction dismissAction;
                HomeDismissAction.DismissIcon dismissIcon;
                String strM120541e;
                EnumC46996bm enumC46996bmM120540d;
                String strM120543g;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(512532499, i14, -1, "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingCardComponent.<anonymous>.<anonymous>.<anonymous> (FinishBookingCard.kt:122)");
                }
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM48461s5 = c18518c.m48461s5(interfaceC3048a, i15);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                C2008g.e eVarM7435p = c2008g.m7435p(fM48461s5, companion.m12808k());
                InterfaceC3070c.c cVarM12809l = companion.m12809l();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "FinishBookingCardRow");
                final Image image = this.f302796f;
                final Function2<String, ClientSideAnalytics, Unit> function2 = this.f302797g;
                final UiLinkAction uiLinkAction = this.f302798h;
                final HomeCard.Button button = this.f302799i;
                EgdsStandardLink egdsStandardLink = this.f302800j;
                String str = this.f302801k;
                HomeCard.DismissAction dismissAction2 = this.f302802l;
                final Function0<Unit> function0 = this.f302803m;
                final InterfaceC74590v interfaceC74590v = this.f302794d;
                List<HomeCard.Secondary> list = this.f302804n;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12809l, interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7557A(companion2, C42759h.m134762p(c18518c.m48135D4(interfaceC3048a, i15) + c18518c.m48112A5(interfaceC3048a, i15))), "FinishBookingCardImage");
                String str2 = "";
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote((image == null || (strM120543g = image.m120543g()) == null) ? "" : strM120543g, false, null, false, 14, null);
                if (image == null || (enumC46996bmM120540d = image.m120540d()) == null || (enumC62199aM96930d = C32718a.m96930d(enumC46996bmM120540d, EnumC62199a.f247576m)) == null) {
                    enumC62199aM96930d = EnumC62199a.f247576m;
                }
                EnumC62201c enumC62201c = EnumC62201c.f247587e;
                AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
                if (image != null && (strM120541e = image.m120541e()) != null) {
                    str2 = strM120541e;
                }
                interfaceC3048a.mo12271u(-572590330);
                boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(uiLinkAction);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: u62.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74889k.a.C90170a.m235230r(function2, uiLinkAction);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function02 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-572572490);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(image);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: u62.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74889k.a.C90170a.m235223C(image);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18399a0.m45666b(remote, modifierM15206a2, str2, fillMaxWidth, enumC62199aM96930d, null, enumC62201c, 0, false, function02, null, (Function0) objMo12199O2, null, interfaceC3048a, 1572864, 0, 5536);
                C2008g.m mVarM7436q = c2008g.m7436q(c18518c.m48461s5(interfaceC3048a, i15), companion.m12809l());
                InterfaceC3070c.b bVarM12808k = companion.m12808k();
                Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7348k(companion2, c18518c.m48120B5(interfaceC3048a, i15)), "FinishBookingCardPaddingColumn");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7436q, bVarM12808k, interfaceC3048a, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15206a3);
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
                C2008g.m mVarM7436q2 = c2008g.m7436q(c18518c.m48461s5(interfaceC3048a, i15), companion.m12809l());
                InterfaceC3070c.b bVarM12808k2 = companion.m12808k();
                Modifier modifierM15206a4 = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "FinishBookingCardContentColumn");
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(mVarM7436q2, bVarM12808k2, interfaceC3048a, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM15206a4);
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
                C2008g.e eVarM7435p2 = c2008g.m7435p(c18518c.m48120B5(interfaceC3048a, i15), companion.m12808k());
                InterfaceC3070c.c cVarM12809l2 = companion.m12809l();
                Modifier modifierM15206a5 = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 7, null), "FinishBookingCardHeadingRow");
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(eVarM7435p2, cVarM12809l2, interfaceC3048a, 48);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM15206a5);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7576k(companion2, C42759h.m134762p(c18518c.m48477u5(interfaceC3048a, i15) + c18518c.m48469t5(interfaceC3048a, i15)), 0.0f, 2, null), 1.0f, false, 2, null);
                interfaceC3048a.mo12271u(1046923795);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(uiLinkAction);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: u62.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74889k.a.C90170a.m235233x(function2, uiLinkAction);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C18400a1.m45686b(str, hVar, C3519q2.m15206a(C2258n.m8471d(modifierM7538e, false, null, null, (Function0) objMo12199O3, 7, null), "FinishBookingHeadingText"), null, true, EnumC39133a.f151750h, null, 0, interfaceC3048a, (AbstractC52077e.h.f208232k << 3) | 221184, 200);
                HomeDismissAction homeDismissAction = dismissAction2 != null ? dismissAction2.getHomeDismissAction() : null;
                Icon icon = (homeDismissAction == null || (dismissIcon = homeDismissAction.getDismissIcon()) == null) ? null : dismissIcon.getIcon();
                final EgdsDismissAction egdsDismissAction = (homeDismissAction == null || (dismissAction = homeDismissAction.getDismissAction()) == null) ? null : dismissAction.getEgdsDismissAction();
                int iM195970k = C62963h.m195970k(icon != null ? icon.getToken() : null, null, C18515R.drawable.icon__close, interfaceC3048a, 0, 1);
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(icon != null ? icon.getSize() : null);
                if (C2654u.m10476a(interfaceC3048a, 0)) {
                    interfaceC3048a.mo12271u(-1903542909);
                    jM47115Og = C18516a.f60310a.m47051M4(interfaceC3048a, C18516a.f60311b);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1903432766);
                    jM47115Og = C18516a.f60310a.m47115Og(interfaceC3048a, C18516a.f60311b);
                    interfaceC3048a.mo12262r();
                }
                long j14 = jM47115Og;
                if (icon == null || (description = icon.getDescription()) == null) {
                    description = "Close finish your booking card";
                }
                interfaceC3048a.mo12271u(1046990269);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12203Q(egdsDismissAction) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: u62.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74889k.a.C90170a.m235234y(function0, egdsDismissAction, interfaceC74590v);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C18470y.m46503d(iM195970k, enumC59867aM213507b, C3519q2.m15206a(C1998d1.m7348k(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O4, 7, null), c18518c.m48517z5(interfaceC3048a, i15)), "FinishBookingCloseIcon"), description, j14, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                C2008g.m mVarM7436q3 = c2008g.m7436q(c18518c.m48517z5(interfaceC3048a, i15), companion.m12809l());
                InterfaceC3070c.b bVarM12808k3 = companion.m12808k();
                Modifier modifierM15206a6 = C3519q2.m15206a(companion2, "FinishBookingCardSubTextColumn");
                InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(mVarM7436q3, bVarM12808k3, interfaceC3048a, 48);
                int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM15206a6);
                Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a5);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7539a3, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                    interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                    interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                }
                C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                interfaceC3048a.mo12271u(1047044579);
                if (list != null) {
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        C18465v0.m46468a(((HomeCard.Secondary) it4.next()).getEgdsText().getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "FinishBookingCardSubTexts"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    }
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM15206a7 = C3519q2.m15206a(C1998d1.m7352o(companion4, 0.0f, c18518c2.m48517z5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), "FinishBookingCardButton");
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340252f);
                String primary = (button == null || (homeUiSecondaryButton = button.getHomeUiSecondaryButton()) == null) ? null : homeUiSecondaryButton.getPrimary();
                interfaceC3048a.mo12271u(-165088252);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(button) | interfaceC3048a.mo12268t(function2);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: u62.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74889k.a.C90170a.m235231v(button, function2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O5, modifierM15206a7, null, primary, null, false, false, false, null, interfaceC3048a, 1572870, 936);
                Modifier modifierM15206a8 = C3519q2.m15206a(C1998d1.m7352o(companion4, 0.0f, c18518c2.m48517z5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), "FinishBookingCardLink");
                if (egdsStandardLink == null || (text = egdsStandardLink.getText()) == null) {
                    text = "View property details";
                }
                AbstractC72106j.c cVar = new AbstractC72106j.c(text, EnumC72105i.f289075f, false, false, 0.0f, 2, "", 24, null);
                interfaceC3048a.mo12271u(-165034374);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(uiLinkAction);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: u62.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C74889k.a.C90170a.m235232w(function2, uiLinkAction);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a8, (Function0) objMo12199O6, false, interfaceC3048a, AbstractC72106j.c.f289105k, 8);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                Unit unit2 = Unit.f159932a;
                interfaceC3048a.mo12271u(1834113993);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f302794d) | interfaceC3048a.mo12203Q(this.f302795e);
                InterfaceC74590v interfaceC74590v2 = this.f302794d;
                ClientSideAnalytics clientSideAnalytics = this.f302795e;
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O7 = new C90171a(interfaceC74590v2, clientSideAnalytics, null);
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit2, (Function2) objMo12199O7, interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, boolean z14, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Image image, Function2<? super String, ? super ClientSideAnalytics, Unit> function2, UiLinkAction uiLinkAction, HomeCard.Button button, EgdsStandardLink egdsStandardLink, String str2, HomeCard.DismissAction dismissAction, Function0<Unit> function0, List<HomeCard.Secondary> list) {
            this.f302780d = modifier;
            this.f302781e = str;
            this.f302782f = z14;
            this.f302783g = interfaceC74590v;
            this.f302784h = clientSideAnalytics;
            this.f302785i = image;
            this.f302786j = function2;
            this.f302787k = uiLinkAction;
            this.f302788l = button;
            this.f302789m = egdsStandardLink;
            this.f302790n = str2;
            this.f302791o = dismissAction;
            this.f302792p = function0;
            this.f302793q = list;
        }

        /* renamed from: a */
        public final void m235222a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-788282677, i14, -1, "com.eg.shareduicomponents.globalnav.finishbooking.FinishBookingCardComponent.<anonymous> (FinishBookingCard.kt:103)");
            }
            Modifier modifier = this.f302780d;
            String str = this.f302781e;
            boolean z14 = this.f302782f;
            InterfaceC74590v interfaceC74590v = this.f302783g;
            ClientSideAnalytics clientSideAnalytics = this.f302784h;
            Image image = this.f302785i;
            Function2<String, ClientSideAnalytics, Unit> function2 = this.f302786j;
            UiLinkAction uiLinkAction = this.f302787k;
            HomeCard.Button button = this.f302788l;
            EgdsStandardLink egdsStandardLink = this.f302789m;
            String str2 = this.f302790n;
            HomeCard.DismissAction dismissAction = this.f302791o;
            Function0<Unit> function0 = this.f302792p;
            List<HomeCard.Secondary> list = this.f302793q;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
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
            C18400a1.m45685a(null, new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), z14 ? AbstractC52077e.n.f208281b : AbstractC52077e.g.f208213b, interfaceC3048a, (AbstractC52077e.f208154a << 6) | (EGDSTypographyAttributes.f58720g << 3), 1);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48183J4(interfaceC3048a, i15)), interfaceC3048a, 0);
            C18436j.m46020j(false, C3519q2.m15206a(C2043r1.m7574i(companion2, C42759h.m134762p(c18518c.m48207M4(interfaceC3048a, i15) + c18518c.m48279V4(interfaceC3048a, i15))), "FinishBookingCard"), null, z14 ? EnumC68177b.f272713e : EnumC68177b.f272714f, EnumC68178c.f272727d, false, false, false, null, null, C76975c.m241308e(512532499, true, new C90170a(interfaceC74590v, clientSideAnalytics, image, function2, uiLinkAction, button, egdsStandardLink, str2, dismissAction, function0, list), interfaceC3048a, 54), interfaceC3048a, 24582, 6, 996);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m235222a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235218c(final us.HomeCard r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, androidx.compose.p019ui.Modifier r22, boolean r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74889k.m235218c(us.f, java.lang.String, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m235219d(HomeCard homeCard, String str, Modifier modifier, boolean z14, Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m235218c(homeCard, str, modifier, z14, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235220e(androidx.compose.p019ui.Modifier r24, java.lang.String r25, final ke.Image r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, final java.util.List<us.HomeCard.Secondary> r28, final us.HomeCard.Button r29, final us.HomeCard.Link r30, final us.HomeCard.DismissAction r31, final ke.ClientSideAnalytics r32, boolean r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u62.C74889k.m235220e(androidx.compose.ui.Modifier, java.lang.String, ke.c2, java.lang.String, java.util.List, us.f$b, us.f$i, us.f$e, ke.l, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m235221f(Modifier modifier, String str, Image image, String str2, List list, HomeCard.Button button, HomeCard.Link link, HomeCard.DismissAction dismissAction, ClientSideAnalytics clientSideAnalytics, boolean z14, Function2 function2, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m235220e(modifier, str, image, str2, list, button, link, dismissAction, clientSideAnalytics, z14, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}

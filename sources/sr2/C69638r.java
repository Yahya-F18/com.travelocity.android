package sr2;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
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
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import dq1.C22960f;
import ge.EgdsInlineLink;
import ge.EgdsParagraph;
import iz2.InterfaceC35840b;
import java.util.Iterator;
import java.util.List;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kb3.EnumC39133a;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ks2.C41694e;
import md0.io0;
import md0.vr0;
import md3.AbstractC52077e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62938s;
import qq1.C62940u;
import sb3.EGDSCardContent;
import sr2.C69638r;
import tz2.InterfaceC74590v;
import vq1.C78226i;
import z20.AdTransparencyTrigger;
import z20.BrandResultsListingFlightsAdFragment;
import z20.SponsoredContentAdBadge;
import z20.SponsoredContentBeacon;
import z20.SponsoredContentLogo;

/* compiled from: BrandResultsListingFlightsAd.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\\\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a²\u0001\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t0\u00042\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0003¢\u0006\u0004\b#\u0010$\u001a3\u0010%\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b%\u0010&\u001ad\u0010'\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t0\u0004H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lz20/k0;", "brlFlightsData", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ljs2/g;", "Lkotlin/ParameterName;", "name", "interaction", "", "Ljs2/f;", "onAction", "o", "(Lz20/k0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "brandName", "heading", "paragraph", "Lz20/q2;", "logo", "Lge/y4;", "callToAction", "Lz20/x1;", "badge", "Lz20/d;", "adTransparencyTrigger", "Lke/s;", "clientSideAnalyticsUrl", "Lke/s3$b;", "uiLinkAction", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "onView", "Lsb3/d;", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz20/q2;Lge/y4;Lz20/x1;Lz20/d;Lke/s;Lke/s3$b;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)Lsb3/d;", "y", "(Ljava/lang/String;Lz20/q2;Lz20/x1;Lz20/d;Landroidx/compose/runtime/a;I)V", "H", "(Lke/s;Lke/s3$b;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sr2.r */
/* loaded from: classes2.dex */
public final class C69638r {

    /* compiled from: BrandResultsListingFlightsAd.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sr2.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f279075d;

        /* renamed from: e */
        public final /* synthetic */ String f279076e;

        /* renamed from: f */
        public final /* synthetic */ SponsoredContentLogo f279077f;

        /* renamed from: g */
        public final /* synthetic */ SponsoredContentAdBadge f279078g;

        /* renamed from: h */
        public final /* synthetic */ AdTransparencyTrigger f279079h;

        /* renamed from: i */
        public final /* synthetic */ String f279080i;

        /* renamed from: j */
        public final /* synthetic */ String f279081j;

        /* renamed from: k */
        public final /* synthetic */ EgdsInlineLink f279082k;

        /* renamed from: l */
        public final /* synthetic */ ClientSideIncludeURLsAnalytics f279083l;

        /* renamed from: m */
        public final /* synthetic */ UiLinkAction.Resource f279084m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC74590v f279085n;

        /* renamed from: o */
        public final /* synthetic */ Function1<AbstractC37959g, Unit> f279086o;

        /* renamed from: p */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f279087p;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<Unit> function0, String str, SponsoredContentLogo sponsoredContentLogo, SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, String str2, String str3, EgdsInlineLink egdsInlineLink, ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics, UiLinkAction.Resource resource, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC37958f, Unit> function12) {
            this.f279075d = function0;
            this.f279076e = str;
            this.f279077f = sponsoredContentLogo;
            this.f279078g = sponsoredContentAdBadge;
            this.f279079h = adTransparencyTrigger;
            this.f279080i = str2;
            this.f279081j = str3;
            this.f279082k = egdsInlineLink;
            this.f279083l = clientSideIncludeURLsAnalytics;
            this.f279084m = resource;
            this.f279085n = interfaceC74590v;
            this.f279086o = function1;
            this.f279087p = function12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m217458k(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m217459m(EgdsInlineLink egdsInlineLink, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, egdsInlineLink.getText());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m217460n(ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics, UiLinkAction.Resource resource, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12) {
            C69638r.m217428H(clientSideIncludeURLsAnalytics, resource, interfaceC74590v, function1, function12);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m217461i(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1331575578, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.flights.CardContent.<anonymous> (BrandResultsListingFlightsAd.kt:132)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "BrandResultListingFlightAd");
            interfaceC3048a.mo12271u(687087213);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f279075d);
            final Function0<Unit> function0 = this.f279075d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sr2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69638r.a.m217458k(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "BrandResultListingFlightAd", false, false, (Function0) objMo12199O, 4, null);
            String str = this.f279076e;
            SponsoredContentLogo sponsoredContentLogo = this.f279077f;
            SponsoredContentAdBadge sponsoredContentAdBadge = this.f279078g;
            AdTransparencyTrigger adTransparencyTrigger = this.f279079h;
            String str2 = this.f279080i;
            String str3 = this.f279081j;
            final EgdsInlineLink egdsInlineLink = this.f279082k;
            final ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics = this.f279083l;
            final UiLinkAction.Resource resource = this.f279084m;
            final InterfaceC74590v interfaceC74590v = this.f279085n;
            final Function1<AbstractC37959g, Unit> function1 = this.f279086o;
            final Function1<AbstractC37958f, Unit> function12 = this.f279087p;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245677h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C69638r.m217453y(str, sponsoredContentLogo, sponsoredContentAdBadge, adTransparencyTrigger, interfaceC3048a, 0);
            C18400a1.m45686b(str2, AbstractC52077e.g.f208213b, null, null, false, null, null, 0, interfaceC3048a, AbstractC52077e.g.f208222k << 3, 252);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C62940u.m195924b(null, null, true, null, null, 0, new EgdsParagraph(str3, io0.f193081g), interfaceC3048a, 384, 59);
            interfaceC3048a.mo12271u(-1534476779);
            if (egdsInlineLink != null) {
                Modifier modifierM6657c = FocusableKt.m6657c(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), false, null, 3, null);
                interfaceC3048a.mo12271u(-670929091);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(egdsInlineLink);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: sr2.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69638r.a.m217459m(egdsInlineLink, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM6657c, (Function1) objMo12199O2);
                interfaceC3048a.mo12271u(-670926876);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(clientSideIncludeURLsAnalytics) | interfaceC3048a.mo12203Q(resource) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(function12);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: sr2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69638r.a.m217460n(clientSideIncludeURLsAnalytics, resource, interfaceC74590v, function1, function12);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O3 = obj;
                }
                interfaceC3048a.mo12262r();
                C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O3, modifierM241495c, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m217461i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m217421A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m217422B(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m217423C(SponsoredContentAdBadge sponsoredContentAdBadge, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = sponsoredContentAdBadge.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m217424D(SponsoredContentAdBadge sponsoredContentAdBadge, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = sponsoredContentAdBadge.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m217425E(String str, SponsoredContentLogo sponsoredContentLogo, SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m217453y(str, sponsoredContentLogo, sponsoredContentAdBadge, adTransparencyTrigger, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m217428H(ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics, UiLinkAction.Resource resource, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC37958f, Unit> function12) {
        Uri uri;
        HttpURI httpURI;
        String value;
        if (resource != null && (uri = resource.getUri()) != null && (httpURI = uri.getHttpURI()) != null && (value = httpURI.getValue()) != null) {
            function1.invoke(new AbstractC37959g.LinkActionInteraction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new iz2.HttpURI(value), null, 2, null)));
        }
        List<String> listM120889b = clientSideIncludeURLsAnalytics.m120889b();
        if (listM120889b != null) {
            Iterator<T> it = listM120889b.iterator();
            while (it.hasNext()) {
                function12.invoke(new AbstractC37958f.BeaconCallback((String) it.next()));
            }
        }
        ClientSideAnalytics clientSideAnalytics = clientSideIncludeURLsAnalytics.getClientSideAnalytics();
        InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f0  */
    /* JADX WARN: Type inference failed for: r10v6, types: [T, n0.i1] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217443o(@org.jetbrains.annotations.NotNull final z20.BrandResultsListingFlightsAdFragment r34, androidx.compose.p019ui.Modifier r35, kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sr2.C69638r.m217443o(z20.k0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m217444p(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m217445q(BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217443o(brandResultsListingFlightsAdFragment, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m217446r(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m217447s(Ref.ObjectRef objectRef, BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment, Function1 function1, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        SponsoredContentBeacon sponsoredContentBeacon;
        List<String> listM272005a;
        if (!((Boolean) ((InterfaceC53449i1) objectRef.f160328d).getValue()).booleanValue()) {
            BrandResultsListingFlightsAdFragment.Beacons beacons = brandResultsListingFlightsAdFragment.getBeacons();
            if (beacons != null && (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) != null && (listM272005a = sponsoredContentBeacon.m272005a()) != null) {
                Iterator<T> it = listM272005a.iterator();
                while (it.hasNext()) {
                    function1.invoke(new AbstractC37958f.BeaconCallback((String) it.next()));
                }
            }
            BrandResultsListingFlightsAdFragment.ImpressionAnalytics impressionAnalytics = brandResultsListingFlightsAdFragment.getImpressionAnalytics();
            if (impressionAnalytics != null && (clientSideAnalytics = impressionAnalytics.getClientSideAnalytics()) != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue(), null, 8, null);
            }
        }
        ((InterfaceC53449i1) objectRef.f160328d).setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m217448t(ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics, UiLinkAction.Resource resource, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12) {
        m217428H(clientSideIncludeURLsAnalytics, resource, interfaceC74590v, function1, function12);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final EGDSCardContent m217449u(String str, String str2, String str3, SponsoredContentLogo sponsoredContentLogo, EgdsInlineLink egdsInlineLink, SponsoredContentAdBadge sponsoredContentAdBadge, AdTransparencyTrigger adTransparencyTrigger, ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics, UiLinkAction.Resource resource, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC37959g, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        Function1<? super AbstractC37959g, Unit> function13;
        Function1<? super AbstractC37958f, Unit> function14;
        Function0<Unit> function02;
        interfaceC3048a.mo12271u(2143474043);
        if ((i16 & 1024) != 0) {
            interfaceC3048a.mo12271u(-2127820000);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sr2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217450v((AbstractC37959g) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function13 = (Function1) objMo12199O;
        } else {
            function13 = function1;
        }
        if ((i16 & 2048) != 0) {
            interfaceC3048a.mo12271u(-2127818304);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sr2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217451w((AbstractC37958f) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            function14 = (Function1) objMo12199O2;
        } else {
            function14 = function12;
        }
        if ((i16 & 4096) != 0) {
            interfaceC3048a.mo12271u(-2127817376);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: sr2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69638r.m217452x();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            function02 = (Function0) objMo12199O3;
        } else {
            function02 = function0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2143474043, i14, i15, "com.eg.shareduicomponents.sponsoredcontent.brl.flights.CardContent (BrandResultsListingFlightsAd.kt:131)");
        }
        EGDSCardContent eGDSCardContent = new EGDSCardContent(true, null, C76975c.m241308e(1331575578, true, new a(function02, str, sponsoredContentLogo, sponsoredContentAdBadge, adTransparencyTrigger, str2, str3, egdsInlineLink, clientSideIncludeURLsAnalytics, resource, interfaceC74590v, function13, function14), interfaceC3048a, 54), 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSCardContent;
    }

    /* renamed from: v */
    public static final Unit m217450v(AbstractC37959g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m217451w(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m217452x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m217453y(final String str, final SponsoredContentLogo sponsoredContentLogo, final SponsoredContentAdBadge sponsoredContentAdBadge, final AdTransparencyTrigger adTransparencyTrigger, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2026199325);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sponsoredContentLogo) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sponsoredContentAdBadge) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(adTransparencyTrigger) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2026199325, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.flights.HeaderContent (BrandResultsListingFlightsAd.kt:179)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-421234920);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: sr2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217454z((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM241498f, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 7, null);
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strM131420d = C41694e.m131420d(sponsoredContentLogo, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            InterfaceC3070c interfaceC3070cM12802e = companion3.m12802e();
            Modifier modifierM6657c = FocusableKt.m6657c(companion, false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(1863768439);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sr2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217421A((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            C41694e.m131418b(strM131420d, interfaceC3070cM12802e, str, C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null), 48, 0, true, 0.0f, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 1597488, 160);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            AbstractC52077e.o oVar = AbstractC52077e.o.f208290b;
            Modifier modifierMo7513c = c2038p1.mo7513c(InterfaceC2035o1.m7538e(c2038p1, C2042r0.m7555a(companion, EnumC2048t0.Min), 1.0f, false, 2, null), companion3.m12806i());
            interfaceC3048aMo12172C.mo12271u(1863781943);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sr2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217422B((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(str, oVar, C77028m.m241498f(modifierMo7513c, false, (Function1) objMo12199O3, 1, null), null, true, EnumC39133a.f151750h, null, 0, interfaceC3048aMo12172C, (i17 & 14) | 221184 | (AbstractC52077e.o.f208299k << 3), 200);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String text = sponsoredContentAdBadge.getText();
            interfaceC3048aMo12172C.mo12271u(1863792662);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sponsoredContentAdBadge);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: sr2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217423C(sponsoredContentAdBadge, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(companion, false, (Function1) objMo12199O4, 1, null);
            interfaceC3048aMo12172C.mo12271u(1863796534);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(sponsoredContentAdBadge);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new Function1() { // from class: sr2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69638r.m217424D(sponsoredContentAdBadge, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C22960f.m67283b(adTransparencyTrigger, text, modifierM241498f2, C77028m.m241498f(companion, false, (Function1) objMo12199O5, 1, null), interfaceC3048aMo12172C, (i17 >> 9) & 14, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sr2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69638r.m217425E(str, sponsoredContentLogo, sponsoredContentAdBadge, adTransparencyTrigger, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m217454z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }
}

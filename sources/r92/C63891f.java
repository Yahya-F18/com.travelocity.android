package r92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStylizedText;
import i92.C33921a;
import i92.C33925e;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l92.C43319j;
import nu.InsurtechBasicConfirmationModule;
import nu.InsurtechInformationElement;
import nu.InsurtechLegalInformationSection;
import nu.InsurtechNotificationSection;
import nu.InsurtechPurchaseConfirmationDetails;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechPrimaryButtonFragment;
import p390ku.InsurtechResourceLinkActionFragment;
import p390ku.InsurtechUIGraphic;
import p390ku.UpfunnelInsurtechSpannableText;
import p658v0.C76975c;
import qq1.C62919e0;
import s92.C68096f;
import t92.C71932b;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import y92.C85120d;

/* compiled from: InsurtechConfirmationComponent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002%\b\u0002\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f²\u0006\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnu/a;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "value", "", "onButtonClick", "e", "(Lnu/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lnu/m2;", "i", "(Lnu/m2;Landroidx/compose/runtime/a;I)V", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r92.f */
/* loaded from: classes19.dex */
public final class C63891f {

    /* compiled from: InsurtechConfirmationComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: r92.f$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechPurchaseConfirmationDetails f254755d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechNotificationSection f254756e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f254757f;

        /* compiled from: InsurtechConfirmationComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: r92.f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90096a extends FunctionReferenceImpl implements Function1<String, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<String> f254758d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90096a(InterfaceC53449i1<String> interfaceC53449i1) {
                super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechConfirmationDetailsSection$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
                this.f254758d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                C63891f.m198721n(this.f254758d, p04);
            }
        }

        public a(InsurtechPurchaseConfirmationDetails insurtechPurchaseConfirmationDetails, InsurtechNotificationSection insurtechNotificationSection, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f254755d = insurtechPurchaseConfirmationDetails;
            this.f254756e = insurtechNotificationSection;
            this.f254757f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m198724a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            InsurtechInformationElement.Text text;
            InsurtechNotificationSection.Message message;
            InsurtechNotificationSection.Graphic graphic;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(40515838, i15, -1, "com.eg.shareduicomponents.insurtech.internal.confirmation.InsurtechConfirmationDetailsSection.<anonymous> (InsurtechConfirmationComponent.kt:118)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, paddingValues);
            InsurtechPurchaseConfirmationDetails insurtechPurchaseConfirmationDetails = this.f254755d;
            InsurtechNotificationSection insurtechNotificationSection = this.f254756e;
            InterfaceC53449i1<String> interfaceC53449i1 = this.f254757f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InsurtechUIGraphic insurtechUIGraphic = (insurtechNotificationSection == null || (graphic = insurtechNotificationSection.getGraphic()) == null) ? null : graphic.getInsurtechUIGraphic();
            interfaceC3048a.mo12271u(-948231091);
            if (insurtechUIGraphic != null) {
                C71932b.m224511b(insurtechUIGraphic, C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, 11, null), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            EgdsStylizedText egdsStylizedText = (insurtechNotificationSection == null || (message = insurtechNotificationSection.getMessage()) == null) ? null : message.getEgdsStylizedText();
            interfaceC3048a.mo12271u(-948223020);
            if (egdsStylizedText != null) {
                C62919e0.m195855b(null, egdsStylizedText, 0, 0, 0, interfaceC3048a, 0, 29);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            C2809s0.m11172a(null, 0L, 0.0f, 0.0f, interfaceC3048a2, 0, 15);
            InsurtechLegalInformationSection insurtechLegalInformationSection = insurtechPurchaseConfirmationDetails.getFooter().getInsurtechLegalInformationSection();
            List<InsurtechLegalInformationSection.Content> listM175143b = insurtechLegalInformationSection != null ? insurtechLegalInformationSection.m175143b() : null;
            interfaceC3048a2.mo12271u(-337383919);
            if (listM175143b != null) {
                Iterator<T> it = listM175143b.iterator();
                while (it.hasNext()) {
                    InsurtechInformationElement.OnInsurtechInformationSection onInsurtechInformationSection = ((InsurtechLegalInformationSection.Content) it.next()).getInsurtechInformationElement().getOnInsurtechInformationSection();
                    UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText = (onInsurtechInformationSection == null || (text = onInsurtechInformationSection.getText()) == null) ? null : text.getUpfunnelInsurtechSpannableText();
                    interfaceC3048a2.mo12271u(-337378508);
                    if (upfunnelInsurtechSpannableText != null) {
                        Modifier modifierM7352o2 = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                        EnumC72105i enumC72105i = EnumC72105i.f289076g;
                        interfaceC3048a2.mo12271u(-639533075);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new C90096a(interfaceC53449i1);
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        interfaceC3048a2.mo12262r();
                        C85120d.m267624d(upfunnelInsurtechSpannableText, modifierM7352o2, enumC72105i, (Function1) ((KFunction) objMo12199O), interfaceC3048a, 3456, 0);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m198724a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechConfirmationComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r92.f$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f254759d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechConfirmationDetailsSection$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f254759d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C63891f.m198717j(this.f254759d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198712e(@org.jetbrains.annotations.NotNull final nu.InsurtechBasicConfirmationModule r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r92.C63891f.m198712e(nu.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m198713f(String str) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m198714g(InsurtechButtonFragment insurtechButtonFragment, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, Function1 function1, InsurtechActionFragment it) {
        InsurtechResourceLinkActionFragment.Link link;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        InsurtechResourceLinkActionFragment.Link link2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        HttpURI httpURI;
        InsurtechPrimaryButtonFragment.ButtonAction buttonAction;
        InsurtechActionFragment insurtechActionFragment;
        Intrinsics.checkNotNullParameter(it, "it");
        InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment = insurtechButtonFragment.getInsurtechPrimaryButtonFragment();
        InsurtechResourceLinkActionFragment insurtechResourceLinkActionFragment = (insurtechPrimaryButtonFragment == null || (buttonAction = insurtechPrimaryButtonFragment.getButtonAction()) == null || (insurtechActionFragment = buttonAction.getInsurtechActionFragment()) == null) ? null : insurtechActionFragment.getInsurtechResourceLinkActionFragment();
        String value = (insurtechResourceLinkActionFragment == null || (link2 = insurtechResourceLinkActionFragment.getLink()) == null || (uiLinkAction2 = link2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null || (httpURI = uri.getHttpURI()) == null) ? null : httpURI.getValue();
        C33925e.f128563a.m100893d(interfaceC74589u, new C33921a("POST_PURCHASE", "confirmation_screen", "insurtech_post_purchase_confirmation_cta_view_trip_details", C41076s.m123584f(TuplesKt.m122991a("url", value == null ? "" : value))));
        if (insurtechResourceLinkActionFragment != null && (link = insurtechResourceLinkActionFragment.getLink()) != null && (uiLinkAction = link.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
        }
        function1.invoke(value);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m198715h(InsurtechBasicConfirmationModule insurtechBasicConfirmationModule, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m198712e(insurtechBasicConfirmationModule, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m198716i(final InsurtechPurchaseConfirmationDetails insurtechPurchaseConfirmationDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechPurchaseConfirmationDetails.OnInsurtechConfirmationNotification onInsurtechConfirmationNotification;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1744730880);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechPurchaseConfirmationDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1744730880, i15, -1, "com.eg.shareduicomponents.insurtech.internal.confirmation.InsurtechConfirmationDetailsSection (InsurtechConfirmationComponent.kt:100)");
            }
            InsurtechPurchaseConfirmationDetails.Notice notice = insurtechPurchaseConfirmationDetails.getNotice();
            InsurtechNotificationSection insurtechNotificationSection = (notice == null || (onInsurtechConfirmationNotification = notice.getOnInsurtechConfirmationNotification()) == null) ? null : onInsurtechConfirmationNotification.getInsurtechNotificationSection();
            interfaceC3048aMo12172C.mo12271u(-777457979);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-777455370);
            C20520z c20520z = new C20520z();
            int i16 = C20520z.f70476c;
            c20520z.m59846d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46020j(true, C3519q2.m15206a(Modifier.INSTANCE, "ConfirmationComponentDetailsSection"), null, null, null, false, false, false, null, null, C76975c.m241308e(40515838, true, new a(insurtechPurchaseConfirmationDetails, insurtechNotificationSection, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 54, 6, 1020);
            String strM198720m = m198720m(interfaceC53449i1);
            if (strM198720m != null) {
                interfaceC3048aMo12172C.mo12271u(-102396143);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new b(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C68096f.m213731o(strM198720m, c20520z, (Function0) ((KFunction) objMo12199O2), interfaceC3048aMo12172C, (i16 << 3) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: r92.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63891f.m198719l(insurtechPurchaseConfirmationDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final void m198717j(InterfaceC53449i1<String> interfaceC53449i1) {
        m198718k(interfaceC53449i1, null);
    }

    /* renamed from: k */
    public static final void m198718k(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: l */
    public static final Unit m198719l(InsurtechPurchaseConfirmationDetails insurtechPurchaseConfirmationDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m198716i(insurtechPurchaseConfirmationDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final String m198720m(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n */
    public static final void m198721n(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m198718k(interfaceC53449i1, str);
    }
}

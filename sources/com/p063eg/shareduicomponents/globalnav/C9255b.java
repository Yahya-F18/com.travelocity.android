package com.p063eg.shareduicomponents.globalnav;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.globalnav.C9255b;
import db3.C21570a;
import db3.C21571b;
import db3.C21575f;
import db3.EGDSColorTheme;
import ge.EgdsBasicSectionHeading;
import ge.EgdsCardCarouselItem;
import ge.EgdsCarousel;
import ge.EgdsHeading;
import ge.EgdsStandardMessagingCard;
import ge.EgdsTextStandardListItem;
import ge.EgdsUnorderedList;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C20513v1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import na3.CarouselFreeScrollItemSpacingStyle;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42769r;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import s72.C68036l;
import s72.C68042r;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import us.EgdsInlineDialogFooter;
import us.HomeTextLinkListItem;
import us.ValuePropBannerCardItem;
import us.ValuePropositionBannerDisclosure;
import us.ValuePropositionBannerDisclosurePopover;
import us.ValuePropositionBannerFragment;
import uz2.AbstractC76863d;
import vx3.C78546a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82433c;
import xb3.EnumC82438h;
import yt.ValuePropositionBannerQuery;

/* compiled from: ValuePropCarousel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aM\u0010\u0018\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a1\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\"\u0010#¨\u0006*²\u0006\u000e\u0010$\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020'8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020'8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lyt/c$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "Q", "(Ln0/d3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lyt/c$c;", "data", "N", "(Landroidx/compose/ui/Modifier;Lyt/c$c;Landroidx/compose/runtime/a;II)V", "Lus/y1;", "disclosure", "Landroidx/compose/ui/graphics/Color;", "titleNIconColor", "dialogBgColor", "", "headingValueProp", "Ltz2/v;", "tracking", "", "headingAvailable", "o", "(Lus/y1;JJLjava/lang/String;Ltz2/v;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lge/b8;", "standardMessagingCard", "Landroid/content/Context;", "context", "E", "(Lge/b8;Landroid/content/Context;Ltz2/v;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lus/u1;", "valuePropCarouselItem", Defaults.ABLY_VERSION_PARAM, "(Lus/u1;Landroid/content/Context;Ltz2/v;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "isDialogShown", "dismissOnGesture", "showWebView", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.globalnav.b */
/* loaded from: classes19.dex */
public final class C9255b {

    /* compiled from: ValuePropCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.globalnav.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f45452d;

        /* renamed from: e */
        public final /* synthetic */ ValuePropositionBannerDisclosurePopover f45453e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f45454f;

        /* renamed from: g */
        public final /* synthetic */ ValuePropositionBannerDisclosurePopover.Details f45455g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f45456h;

        public a(Modifier modifier, ValuePropositionBannerDisclosurePopover valuePropositionBannerDisclosurePopover, Function0<Unit> function0, ValuePropositionBannerDisclosurePopover.Details details, InterfaceC74590v interfaceC74590v) {
            this.f45452d = modifier;
            this.f45453e = valuePropositionBannerDisclosurePopover;
            this.f45454f = function0;
            this.f45455g = details;
            this.f45456h = interfaceC74590v;
        }

        /* renamed from: k */
        public static final boolean m36394k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: m */
        public static final Unit m36395m(InterfaceC53449i1 interfaceC53449i1) {
            m36396n(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final void m36396n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: r */
        public static final Unit m36397r(UiLinkAction uiLinkAction, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = uiLinkAction.getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m36398v(HttpURI httpURI, InterfaceC74590v interfaceC74590v, UiLinkAction uiLinkAction, InterfaceC53449i1 interfaceC53449i1) {
            if (httpURI != null) {
                C68042r.m213549l(interfaceC74590v, uiLinkAction.getAnalytics().getClientSideAnalytics());
                m36396n(interfaceC53449i1, true);
            }
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v46 */
        /* JADX WARN: Type inference failed for: r0v47 */
        /* JADX WARN: Type inference failed for: r15v10, types: [int] */
        /* JADX WARN: Type inference failed for: r15v13 */
        /* JADX WARN: Type inference failed for: r15v21 */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r15v9 */
        /* renamed from: i */
        public final void m36399i(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String primary;
            ValuePropositionBannerDisclosurePopover.Footer footer;
            EgdsInlineDialogFooter egdsInlineDialogFooter;
            List<EgdsInlineDialogFooter.Button> listM239110a;
            EgdsInlineDialogFooter.Button button;
            InterfaceC53489r2 interfaceC53489r2;
            int i15;
            EgdsUnorderedList egdsUnorderedList;
            ValuePropositionBannerDisclosurePopover.Header header;
            EgdsBasicSectionHeading egdsBasicSectionHeading;
            EgdsBasicSectionHeading.Heading heading;
            EgdsHeading egdsHeading;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            int i16 = 2;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1228243947, i14, -1, "com.eg.shareduicomponents.globalnav.DisclosureTextAndIcon.<anonymous> (ValuePropCarousel.kt:264)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "VPDisclosureCentralSheetColumn");
            Modifier modifier = this.f45452d;
            ValuePropositionBannerDisclosurePopover valuePropositionBannerDisclosurePopover = this.f45453e;
            Function0<Unit> function0 = this.f45454f;
            ValuePropositionBannerDisclosurePopover.Details details = this.f45455g;
            InterfaceC74590v interfaceC74590v = this.f45456h;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a2 = C3519q2.m15206a(c2044s.mo7547a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 7, null), 0.2f, false), "VPDisclosureHeading");
            InterfaceC53489r2 interfaceC53489r22 = null;
            String text = (valuePropositionBannerDisclosurePopover == null || (header = valuePropositionBannerDisclosurePopover.getHeader()) == null || (egdsBasicSectionHeading = header.getEgdsBasicSectionHeading()) == null || (heading = egdsBasicSectionHeading.getHeading()) == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            interfaceC3048a2.mo12271u(-838200679);
            if (text == null) {
                text = C71330i.m223057b(C9253R.string.disclosureHeadingFallbackText, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            ?? r15 = 0;
            C2044s c2044s2 = c2044s;
            InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
            C18465v0.m46468a(text, new AbstractC52073a.e(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), modifierM15206a2, 0, 0, null, interfaceC3048a2, AbstractC52073a.e.f208129f << 3, 56);
            Modifier modifierMo7547a = c2044s2.mo7547a(companion2, 1.5f, false);
            int i17 = 1;
            Modifier modifierM6667f = ScrollKt.m6667f(modifierMo7547a, ScrollKt.m6664c(0, interfaceC3048a2, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            List<EgdsUnorderedList.ListItem> listM88383c = (details == null || (egdsUnorderedList = details.getEgdsUnorderedList()) == null) ? null : egdsUnorderedList.m88383c();
            interfaceC3048a2.mo12271u(-950776615);
            List<EgdsUnorderedList.ListItem> list = listM88383c;
            if (list != null && !list.isEmpty()) {
                r15 = r15;
                for (EgdsUnorderedList.ListItem listItem : listM88383c) {
                    if (listItem.getHomeTextLinkListItem() != null) {
                        interfaceC3048a2.mo12271u(-1385905202);
                        Modifier modifierM15206a3 = C3519q2.m15206a(c2044s2.mo7548c(modifier, InterfaceC3070c.INSTANCE.m12808k()), "VPDisclosureSubHeading");
                        HomeTextLinkListItem homeTextLinkListItem = listItem.getHomeTextLinkListItem();
                        Object text2 = homeTextLinkListItem != null ? homeTextLinkListItem.getText() : interfaceC53489r22;
                        interfaceC3048a2.mo12271u(-598884995);
                        ?? M223057b = text2;
                        if (text2 == null) {
                            M223057b = C71330i.m223057b(C9253R.string.disclosureSubHeadingFallbackTextForROW, interfaceC3048a2, r15);
                        }
                        interfaceC3048a2.mo12262r();
                        C18465v0.m46468a(M223057b, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM15206a3, 0, 0, null, interfaceC3048a2, AbstractC52073a.d.f208128f << 3, 56);
                        HomeTextLinkListItem homeTextLinkListItem2 = listItem.getHomeTextLinkListItem();
                        Intrinsics.m123812g(homeTextLinkListItem2);
                        final UiLinkAction uiLinkAction = homeTextLinkListItem2.getAction().getUiLinkAction();
                        final HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
                        interfaceC3048a2.mo12271u(-598860442);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                        if (objMo12199O == companion4.m12453a()) {
                            objMo12199O = C53513x2.m167685f(Boolean.FALSE, interfaceC53489r22, i16, interfaceC53489r22);
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048a2.mo12262r();
                        C2044s c2044s3 = c2044s2;
                        InterfaceC53489r2 interfaceC53489r23 = interfaceC53489r22;
                        boolean z14 = r15;
                        Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b), 7, null);
                        interfaceC3048a2.mo12271u(-598851263);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(uiLinkAction);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O2 == companion4.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: s62.g0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C9255b.a.m36397r(uiLinkAction, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a2.mo12262r();
                        Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, z14, (Function1) objMo12199O2, i17, interfaceC53489r23);
                        HomeTextLinkListItem homeTextLinkListItem3 = listItem.getHomeTextLinkListItem();
                        Intrinsics.m123812g(homeTextLinkListItem3);
                        AbstractC72106j.c cVar = new AbstractC72106j.c(String.valueOf(homeTextLinkListItem3.getSubText()), EnumC72105i.f289075f, false, false, 0.0f, 0, null, 124, null);
                        interfaceC3048a2.mo12271u(-598830365);
                        final InterfaceC74590v interfaceC74590v3 = interfaceC74590v2;
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(httpURI) | interfaceC3048a2.mo12203Q(interfaceC74590v3) | interfaceC3048a2.mo12203Q(uiLinkAction);
                        Object objMo12199O3 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == companion4.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: s62.h0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C9255b.a.m36398v(httpURI, interfaceC74590v3, uiLinkAction, interfaceC53449i1);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a2.mo12262r();
                        int i18 = AbstractC72106j.c.f289105k;
                        c2044s2 = c2044s3;
                        i15 = z14 ? 1 : 0;
                        interfaceC53489r2 = null;
                        C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O3, false, interfaceC3048a, i18, 8);
                        interfaceC3048a2 = interfaceC3048a;
                        boolean zM36394k = m36394k(interfaceC53449i1);
                        String value = httpURI != null ? httpURI.getValue() : null;
                        if (value == null) {
                            value = "";
                        }
                        interfaceC3048a2.mo12271u(-598806981);
                        Object objMo12199O4 = interfaceC3048a2.mo12199O();
                        if (objMo12199O4 == companion4.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: s62.i0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C9255b.a.m36395m(interfaceC53449i1);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a2.mo12262r();
                        C20513v1.m59823i(zM36394k, value, (Function0) objMo12199O4, interfaceC3048a2, 384);
                        interfaceC3048a2.mo12262r();
                        interfaceC74590v2 = interfaceC74590v3;
                    } else {
                        interfaceC53489r2 = interfaceC53489r22;
                        i15 = r15;
                        InterfaceC74590v interfaceC74590v4 = interfaceC74590v2;
                        if (listItem.getEgdsTextStandardListItem() != null) {
                            interfaceC3048a2.mo12271u(-1382975764);
                            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
                            Modifier modifierM15206a4 = C3519q2.m15206a(c2044s2.mo7548c(modifier, companion5.m12808k()), "VPDisclosureSubHeading");
                            EgdsTextStandardListItem egdsTextStandardListItem = listItem.getEgdsTextStandardListItem();
                            Object text3 = egdsTextStandardListItem != null ? egdsTextStandardListItem.getText() : interfaceC53489r2;
                            interfaceC3048a2.mo12271u(-598789477);
                            Object objM223057b = text3;
                            if (text3 == null) {
                                objM223057b = C71330i.m223057b(C9253R.string.disclosureSubHeadingFallbackText, interfaceC3048a2, i15);
                            }
                            interfaceC3048a2.mo12262r();
                            AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
                            int i19 = AbstractC52073a.d.f208128f;
                            C18465v0.m46468a(objM223057b, dVar, modifierM15206a4, 0, 0, null, interfaceC3048a2, i19 << 3, 56);
                            C2044s c2044s4 = c2044s2;
                            interfaceC74590v2 = interfaceC74590v4;
                            Modifier modifierM15206a5 = C3519q2.m15206a(c2044s4.mo7548c(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 7, null), companion5.m12808k()), "VPDisclosureSubText");
                            EgdsTextStandardListItem egdsTextStandardListItem2 = listItem.getEgdsTextStandardListItem();
                            Object subText = egdsTextStandardListItem2 != null ? egdsTextStandardListItem2.getSubText() : interfaceC53489r2;
                            interfaceC3048a2.mo12271u(-598754825);
                            Object objM223057b2 = subText;
                            if (subText == null) {
                                objM223057b2 = C71330i.m223057b(C9253R.string.disclosureFallbackSubText, interfaceC3048a2, i15);
                            }
                            interfaceC3048a2.mo12262r();
                            c2044s2 = c2044s4;
                            C18465v0.m46468a(objM223057b2, new AbstractC52073a.d(null, null, 0, null, 15, null), modifierM15206a5, 0, 0, null, interfaceC3048a2, i19 << 3, 56);
                            interfaceC3048a2.mo12262r();
                        } else {
                            interfaceC74590v2 = interfaceC74590v4;
                            interfaceC3048a2.mo12271u(-1381144098);
                            interfaceC3048a2.mo12262r();
                        }
                    }
                    r15 = i15;
                    interfaceC53489r22 = interfaceC53489r2;
                    i16 = 2;
                    i17 = 1;
                }
            }
            boolean z15 = r15;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, EnumC82433c.f340225g);
            AbstractC82436f.d dVar2 = AbstractC82436f.d.f340245d;
            if (valuePropositionBannerDisclosurePopover == null || (footer = valuePropositionBannerDisclosurePopover.getFooter()) == null || (egdsInlineDialogFooter = footer.getEgdsInlineDialogFooter()) == null || (listM239110a = egdsInlineDialogFooter.m239110a()) == null || (button = (EgdsInlineDialogFooter.Button) CollectionsKt.m123365x0(listM239110a, z15 ? 1 : 0)) == null || (primary = button.getPrimary()) == null) {
                primary = "CLOSE";
            }
            EGDSButtonKt.m45618g(tertiary, function0, C3519q2.m15206a(c2044s2.mo7547a(c2044s2.mo7548c(modifier, InterfaceC3070c.INSTANCE.m12807j()), 0.2f, z15), "VPDisclosureCloseButton"), dVar2, primary, null, false, false, false, null, interfaceC3048a, 3078, 992);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36399i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ValuePropCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.globalnav.b$b */
    public static final class b implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ValuePropositionBannerDisclosure f45457d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f45458e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f45459f;

        /* renamed from: g */
        public final /* synthetic */ long f45460g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f45461h;

        public b(ValuePropositionBannerDisclosure valuePropositionBannerDisclosure, Modifier modifier, InterfaceC74590v interfaceC74590v, long j14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f45457d = valuePropositionBannerDisclosure;
            this.f45458e = modifier;
            this.f45459f = interfaceC74590v;
            this.f45460g = j14;
            this.f45461h = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m36401h(ValuePropositionBannerDisclosure valuePropositionBannerDisclosure, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, String str) {
            String linkName;
            String referrerId;
            C9255b.m36384t(interfaceC53449i1, true);
            ValuePropositionBannerDisclosure.OpenAnalytics openAnalytics = valuePropositionBannerDisclosure.getOpenAnalytics();
            ClientSideAnalytics clientSideAnalytics = openAnalytics != null ? openAnalytics.getClientSideAnalytics() : null;
            String str2 = (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) ? str : referrerId;
            if (clientSideAnalytics == null || (linkName = clientSideAnalytics.getLinkName()) == null) {
                linkName = "ValuePropositionBannerDisclosureOpen";
            }
            InterfaceC74590v.a.m234672f(interfaceC74590v, str2, linkName, vr0.f205000g.toString(), null, 8, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36402g(String it, InterfaceC3048a interfaceC3048a, int i14) {
            ValuePropositionBannerDisclosure.Icon icon;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1323873192, i14, -1, "com.eg.shareduicomponents.globalnav.DisclosureTextAndIcon.<anonymous>.<anonymous> (ValuePropCarousel.kt:447)");
            }
            ValuePropositionBannerDisclosure valuePropositionBannerDisclosure = this.f45457d;
            Icon icon2 = (valuePropositionBannerDisclosure == null || (icon = valuePropositionBannerDisclosure.getIcon()) == null) ? null : icon.getIcon();
            String token = icon2 != null ? icon2.getToken() : null;
            interfaceC3048a.mo12271u(-837914150);
            Integer numValueOf = token != null ? Integer.valueOf(C62963h.m195970k(token, null, C18515R.drawable.icon__info_outline, interfaceC3048a, 0, 1)) : null;
            interfaceC3048a.mo12262r();
            if (numValueOf != null) {
                Modifier modifier = this.f45458e;
                final ValuePropositionBannerDisclosure valuePropositionBannerDisclosure2 = this.f45457d;
                final InterfaceC74590v interfaceC74590v = this.f45459f;
                long j14 = this.f45460g;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f45461h;
                int iIntValue = numValueOf.intValue();
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(icon2.getSize());
                Modifier modifierM7352o = C1998d1.m7352o(modifier, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12271u(-950502048);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(valuePropositionBannerDisclosure2) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final String str = "App.ValuePropositionBanner.InformationButton.Clicked";
                    objMo12199O = new Function0() { // from class: s62.j0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9255b.b.m36401h(valuePropositionBannerDisclosure2, interfaceC53449i1, interfaceC74590v, str);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18470y.m46503d(iIntValue, enumC59867aM213507b, C3519q2.m15206a(C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O, 7, null), "VPDisclosureIcon"), icon2.getDescription(), j14, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m36402g(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ValuePropCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.globalnav.b$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f45462d;

        /* renamed from: e */
        public final /* synthetic */ long f45463e;

        /* renamed from: f */
        public final /* synthetic */ Icon f45464f;

        /* renamed from: g */
        public final /* synthetic */ Context f45465g;

        /* renamed from: h */
        public final /* synthetic */ long f45466h;

        /* renamed from: i */
        public final /* synthetic */ ValuePropBannerCardItem f45467i;

        /* renamed from: j */
        public final /* synthetic */ long f45468j;

        /* renamed from: k */
        public final /* synthetic */ EgdsStandardMessagingCard f45469k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC74590v f45470l;

        public c(Modifier modifier, long j14, Icon icon, Context context, long j15, ValuePropBannerCardItem valuePropBannerCardItem, long j16, EgdsStandardMessagingCard egdsStandardMessagingCard, InterfaceC74590v interfaceC74590v) {
            this.f45462d = modifier;
            this.f45463e = j14;
            this.f45464f = icon;
            this.f45465g = context;
            this.f45466h = j15;
            this.f45467i = valuePropBannerCardItem;
            this.f45468j = j16;
            this.f45469k = egdsStandardMessagingCard;
            this.f45470l = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m36403a(InterfaceC3048a interfaceC3048a, int i14) {
            ValuePropBannerCardItem valuePropBannerCardItem;
            long j14;
            long j15;
            EgdsStandardMessagingCard egdsStandardMessagingCard;
            InterfaceC74590v interfaceC74590v;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1670583759, i14, -1, "com.eg.shareduicomponents.globalnav.ValuePropBannerCardItem.<anonymous> (ValuePropCarousel.kt:634)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(this.f45462d, 0.0f, 1, null), this.f45463e, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(modifierM6778d, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15)), "VPCardContentRow");
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Icon icon = this.f45464f;
            Context context = this.f45465g;
            Modifier modifier = this.f45462d;
            long j16 = this.f45466h;
            ValuePropBannerCardItem valuePropBannerCardItem2 = this.f45467i;
            long j17 = this.f45468j;
            EgdsStandardMessagingCard egdsStandardMessagingCard2 = this.f45469k;
            InterfaceC74590v interfaceC74590v2 = this.f45470l;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-2012326329);
            if (icon != null) {
                int iM213517a = C68036l.m213517a(context, icon.getToken());
                j14 = j16;
                egdsStandardMessagingCard = egdsStandardMessagingCard2;
                j15 = j17;
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7352o(modifier, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 11, null), c18518c.m48477u5(interfaceC3048a, i15)), c18518c.m48477u5(interfaceC3048a, i15)), "VPCardContentIcons");
                interfaceC74590v = interfaceC74590v2;
                valuePropBannerCardItem = valuePropBannerCardItem2;
                C18470y.m46503d(iM213517a, C68031g.m213507b(icon.getSize()), modifierM15206a2, icon.getDescription(), j14, interfaceC3048a, 0, 0);
            } else {
                valuePropBannerCardItem = valuePropBannerCardItem2;
                j14 = j16;
                j15 = j17;
                egdsStandardMessagingCard = egdsStandardMessagingCard2;
                interfaceC74590v = interfaceC74590v2;
            }
            interfaceC3048a.mo12262r();
            ValuePropBannerCardItem.Disclosure disclosure = valuePropBannerCardItem.getDisclosure();
            ValuePropositionBannerDisclosure valuePropositionBannerDisclosure = disclosure != null ? disclosure.getValuePropositionBannerDisclosure() : null;
            String message = egdsStandardMessagingCard != null ? egdsStandardMessagingCard.getMessage() : null;
            if (message == null) {
                message = "";
            }
            C9255b.m36379o(valuePropositionBannerDisclosure, j14, j15, message, interfaceC74590v, null, false, interfaceC3048a, 0, 96);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36403a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ValuePropCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.globalnav.b$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f45471d;

        /* renamed from: e */
        public final /* synthetic */ long f45472e;

        /* renamed from: f */
        public final /* synthetic */ Icon f45473f;

        /* renamed from: g */
        public final /* synthetic */ Context f45474g;

        /* renamed from: h */
        public final /* synthetic */ long f45475h;

        /* renamed from: i */
        public final /* synthetic */ EgdsStandardMessagingCard f45476i;

        public d(Modifier modifier, long j14, Icon icon, Context context, long j15, EgdsStandardMessagingCard egdsStandardMessagingCard) {
            this.f45471d = modifier;
            this.f45472e = j14;
            this.f45473f = icon;
            this.f45474g = context;
            this.f45475h = j15;
            this.f45476i = egdsStandardMessagingCard;
        }

        /* renamed from: a */
        public final void m36404a(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifier;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-224426887, i14, -1, "com.eg.shareduicomponents.globalnav.ValuePropCarouselCardItem.<anonymous> (ValuePropCarousel.kt:510)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(this.f45471d, 0.0f, 1, null), this.f45472e, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7349l(modifierM6778d, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15)), "VPCardContentRow");
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Icon icon = this.f45473f;
            Context context = this.f45474g;
            Modifier modifier2 = this.f45471d;
            long j14 = this.f45475h;
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f45476i;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-345583937);
            if (icon != null) {
                modifier = modifier2;
                C18470y.m46503d(C68036l.m213517a(context, icon.getToken()), C68031g.m213507b(icon.getSize()), C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7557A(C1998d1.m7352o(modifier2, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 11, null), c18518c.m48477u5(interfaceC3048a, i15)), c18518c.m48477u5(interfaceC3048a, i15)), "VPCardContentIcons"), icon.getDescription(), j14, interfaceC3048a, 0, 0);
            } else {
                modifier = modifier2;
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(egdsStandardMessagingCard.getMessage(), new AbstractC52073a.d(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(modifier, "VPCardContentText"), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36404a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ValuePropCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.globalnav.b$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f45477d;

        /* renamed from: e */
        public final /* synthetic */ String f45478e;

        /* renamed from: f */
        public final /* synthetic */ long f45479f;

        /* renamed from: g */
        public final /* synthetic */ ValuePropositionBannerDisclosure f45480g;

        /* renamed from: h */
        public final /* synthetic */ long f45481h;

        /* renamed from: i */
        public final /* synthetic */ long f45482i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f45483j;

        /* renamed from: k */
        public final /* synthetic */ List<EgdsCarousel.Item> f45484k;

        /* renamed from: l */
        public final /* synthetic */ Context f45485l;

        /* compiled from: ValuePropCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.eg.shareduicomponents.globalnav.b$e$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f45486d;

            /* renamed from: e */
            public final /* synthetic */ long f45487e;

            /* renamed from: f */
            public final /* synthetic */ ValuePropositionBannerDisclosure f45488f;

            /* renamed from: g */
            public final /* synthetic */ long f45489g;

            /* renamed from: h */
            public final /* synthetic */ long f45490h;

            /* renamed from: i */
            public final /* synthetic */ String f45491i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC74590v f45492j;

            /* renamed from: k */
            public final /* synthetic */ List<EgdsCarousel.Item> f45493k;

            /* renamed from: l */
            public final /* synthetic */ Context f45494l;

            /* compiled from: ValuePropCarousel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.eg.shareduicomponents.globalnav.b$e$a$a, reason: collision with other inner class name */
            public static final class C89378a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List<EgdsCarousel.Item> f45495d;

                /* renamed from: e */
                public final /* synthetic */ Context f45496e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC74590v f45497f;

                /* renamed from: g */
                public final /* synthetic */ Modifier f45498g;

                public C89378a(List<EgdsCarousel.Item> list, Context context, InterfaceC74590v interfaceC74590v, Modifier modifier) {
                    this.f45495d = list;
                    this.f45496e = context;
                    this.f45497f = interfaceC74590v;
                    this.f45498g = modifier;
                }

                /* renamed from: a */
                public final void m36409a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                    int i16;
                    EgdsCardCarouselItem.Card card;
                    Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
                    if ((i15 & 48) == 0) {
                        i16 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i15;
                    } else {
                        i16 = i15;
                    }
                    if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1893886408, i16, -1, "com.eg.shareduicomponents.globalnav.ValuePropCarouselComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ValuePropCarousel.kt:197)");
                    }
                    ValuePropBannerCardItem valuePropBannerCardItem = this.f45495d.get(i14).getValuePropBannerCardItem();
                    if (valuePropBannerCardItem != null) {
                        interfaceC3048a.mo12271u(1902276122);
                        C9255b.m36386v(valuePropBannerCardItem, this.f45496e, this.f45497f, this.f45498g, interfaceC3048a, 0, 0);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(1902662537);
                        EgdsCardCarouselItem egdsCardCarouselItem = this.f45495d.get(i14).getEgdsCardCarouselItem();
                        EgdsStandardMessagingCard egdsStandardMessagingCard = (egdsCardCarouselItem == null || (card = egdsCardCarouselItem.getCard()) == null) ? null : card.getEgdsStandardMessagingCard();
                        if (egdsStandardMessagingCard != null) {
                            C9255b.m36348E(egdsStandardMessagingCard, this.f45496e, this.f45497f, this.f45498g, interfaceC3048a, 0, 0);
                        }
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                    m36409a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }
            }

            public a(Modifier modifier, long j14, ValuePropositionBannerDisclosure valuePropositionBannerDisclosure, long j15, long j16, String str, InterfaceC74590v interfaceC74590v, List<EgdsCarousel.Item> list, Context context) {
                this.f45486d = modifier;
                this.f45487e = j14;
                this.f45488f = valuePropositionBannerDisclosure;
                this.f45489g = j15;
                this.f45490h = j16;
                this.f45491i = str;
                this.f45492j = interfaceC74590v;
                this.f45493k = list;
                this.f45494l = context;
            }

            /* renamed from: a */
            public final void m36408a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2105109143, i14, -1, "com.eg.shareduicomponents.globalnav.ValuePropCarouselComponent.<anonymous>.<anonymous> (ValuePropCarousel.kt:163)");
                }
                InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(this.f45486d, this.f45487e, null, 2, null), "VPBannerCardColumn");
                ValuePropositionBannerDisclosure valuePropositionBannerDisclosure = this.f45488f;
                long j14 = this.f45489g;
                long j15 = this.f45490h;
                String str = this.f45491i;
                InterfaceC74590v interfaceC74590v = this.f45492j;
                Modifier modifier = this.f45486d;
                List<EgdsCarousel.Item> list = this.f45493k;
                Context context = this.f45494l;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12808k, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                C9255b.m36379o(valuePropositionBannerDisclosure, j14, j15, str, interfaceC74590v, modifier, true, interfaceC3048a, 1572864, 0);
                ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 0, 1);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C46540c.m146579d(list.size(), scrollStateM6664c, C3519q2.m15206a(C2043r1.m7571f(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 5, null), 0.0f, 1, null), "VPCarousel"), false, false, null, new CarouselFreeScrollItemSpacingStyle(c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), null), null, null, null, null, null, null, null, C76975c.m241308e(-1893886408, true, new C89378a(list, context, interfaceC74590v, modifier), interfaceC3048a, 54), interfaceC3048a, CarouselFreeScrollItemSpacingStyle.f216060d << 18, 24576, 16312);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m36408a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public e(Modifier modifier, String str, long j14, ValuePropositionBannerDisclosure valuePropositionBannerDisclosure, long j15, long j16, InterfaceC74590v interfaceC74590v, List<EgdsCarousel.Item> list, Context context) {
            this.f45477d = modifier;
            this.f45478e = str;
            this.f45479f = j14;
            this.f45480g = valuePropositionBannerDisclosure;
            this.f45481h = j15;
            this.f45482i = j16;
            this.f45483j = interfaceC74590v;
            this.f45484k = list;
            this.f45485l = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m36406h(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36407g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(690004761, i14, -1, "com.eg.shareduicomponents.globalnav.ValuePropCarouselComponent.<anonymous> (ValuePropCarousel.kt:151)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(this.f45477d, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            interfaceC3048a.mo12271u(-300910660);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f45478e);
            final String str = this.f45478e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: s62.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9255b.e.m36406h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(false, C3519q2.m15206a(C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null), "VPBannerCard"), null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(2105109143, true, new a(this.f45477d, this.f45479f, this.f45480g, this.f45481h, this.f45482i, this.f45478e, this.f45483j, this.f45484k, this.f45485l), interfaceC3048a, 54), interfaceC3048a, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36407g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m36344A(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        m36388x(interfaceC53434f1, C42769r.m134846g(coordinates.mo14052b()));
        m36390z(interfaceC53434f12, C42769r.m134845f(coordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m36345B(InterfaceC74590v interfaceC74590v, EgdsStandardMessagingCard egdsStandardMessagingCard) {
        EgdsStandardMessagingCard.ImpressionTracking impressionTracking;
        ClientSideAnalytics clientSideAnalytics = (egdsStandardMessagingCard == null || (impressionTracking = egdsStandardMessagingCard.getImpressionTracking()) == null) ? null : impressionTracking.getClientSideAnalytics();
        String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        if (linkName == null) {
            linkName = "";
        }
        String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, referrerId != null ? referrerId : "", vr0.f205001h));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m36346C(EgdsStandardMessagingCard egdsStandardMessagingCard, InterfaceC77038w semantics) {
        String message;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (egdsStandardMessagingCard == null || (message = egdsStandardMessagingCard.getMessage()) == null) {
            message = "";
        }
        C77035t.m241632d0(semantics, message);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m36347D(ValuePropBannerCardItem valuePropBannerCardItem, Context context, InterfaceC74590v interfaceC74590v, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36386v(valuePropBannerCardItem, context, interfaceC74590v, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0217  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36348E(ge.EgdsStandardMessagingCard r35, final android.content.Context r36, final tz2.InterfaceC74590v r37, androidx.compose.p019ui.Modifier r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.globalnav.C9255b.m36348E(ge.b8, android.content.Context, tz2.v, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final int m36349F(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: G */
    public static final void m36350G(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: H */
    public static final int m36351H(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: I */
    public static final void m36352I(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: J */
    public static final Unit m36353J(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        m36350G(interfaceC53434f1, C42769r.m134846g(coordinates.mo14052b()));
        m36352I(interfaceC53434f12, C42769r.m134845f(coordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m36354K(InterfaceC74590v interfaceC74590v, EgdsStandardMessagingCard egdsStandardMessagingCard) {
        EgdsStandardMessagingCard.ImpressionTracking impressionTracking = egdsStandardMessagingCard.getImpressionTracking();
        ClientSideAnalytics clientSideAnalytics = impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null;
        String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
        if (linkName == null) {
            linkName = "";
        }
        String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(linkName, referrerId != null ? referrerId : "", vr0.f205001h));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m36355L(EgdsStandardMessagingCard egdsStandardMessagingCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, egdsStandardMessagingCard.getMessage());
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m36356M(EgdsStandardMessagingCard egdsStandardMessagingCard, Context context, InterfaceC74590v interfaceC74590v, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36348E(egdsStandardMessagingCard, context, interfaceC74590v, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m36357N(Modifier modifier, final ValuePropositionBannerQuery.ValuePropositionBanner valuePropositionBanner, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        long jM46970J1;
        long jM47308W1;
        long jM48102g;
        EGDSColorTheme eGDSColorThemeM63343a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-934156723);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(valuePropositionBanner) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            final Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-934156723, i16, -1, "com.eg.shareduicomponents.globalnav.ValuePropCarouselComponent (ValuePropCarousel.kt:128)");
            }
            if (valuePropositionBanner == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s62.x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C9255b.m36358O(modifier3, valuePropositionBanner, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) objMo12231e);
            ValuePropositionBannerFragment valuePropositionBannerFragment = valuePropositionBanner.getValuePropositionBannerFragment();
            List<EgdsCarousel.Item> listM88544b = valuePropositionBannerFragment.getCarousel().getEgdsCarousel().m88544b();
            String text = valuePropositionBannerFragment.getHeader().getValuePropositionBannerHeading().getText();
            ValuePropositionBannerFragment.Disclosure disclosure = valuePropositionBannerFragment.getDisclosure();
            ValuePropositionBannerDisclosure valuePropositionBannerDisclosure = disclosure != null ? disclosure.getValuePropositionBannerDisclosure() : null;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(375736549);
                jM46970J1 = C18516a.f60310a.m47051M4(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(375737541);
                jM46970J1 = C18516a.f60310a.m46970J1(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j14 = jM46970J1;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(375740661);
                jM47308W1 = C18516a.a.f60312a.m48098c(interfaceC3048aMo12172C, C18516a.a.f60313b);
            } else {
                interfaceC3048aMo12172C.mo12271u(375742149);
                jM47308W1 = C18516a.f60310a.m47308W1(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j15 = jM47308W1;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(375744902);
                jM48102g = C18516a.f60310a.m47115Og(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(375746291);
                jM48102g = C18516a.a.f60312a.m48102g(interfaceC3048aMo12172C, C18516a.a.f60313b);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j16 = jM48102g;
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(375749000);
                eGDSColorThemeM63343a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(375749738);
                eGDSColorThemeM63343a = C21570a.m63343a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(eGDSColorThemeM63343a, C76975c.m241308e(690004761, true, new e(modifier3, text, j15, valuePropositionBannerDisclosure, j14, j16, interfaceC74590vM234673a, listM88544b, context), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: s62.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9255b.m36359P(modifier2, valuePropositionBanner, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m36358O(Modifier modifier, ValuePropositionBannerQuery.ValuePropositionBanner valuePropositionBanner, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36357N(modifier, valuePropositionBanner, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m36359P(Modifier modifier, ValuePropositionBannerQuery.ValuePropositionBanner valuePropositionBanner, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36357N(modifier, valuePropositionBanner, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m36360Q(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ValuePropositionBannerQuery.Data>> state, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1608602534);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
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
                C3049b.m12472S(1608602534, i16, -1, "com.eg.shareduicomponents.globalnav.ValuePropositionBannerComponent (ValuePropCarousel.kt:104)");
            }
            AbstractC76863d<ValuePropositionBannerQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                m36357N(modifier, ((ValuePropositionBannerQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getValuePropositionBanner(), interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
            } else if (!(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                C78546a.b bVarM246645k = C78546a.INSTANCE.m246645k("ValuePropositionBannerComponent");
                ValuePropositionBannerQuery.Data data = (ValuePropositionBannerQuery.Data) ((AbstractC76863d.Error) value).mo240752a();
                bVarM246645k.mo246638c("Error state %s", data != null ? data.getValuePropositionBanner() : null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s62.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9255b.m36361R(state, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m36361R(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36360Q(interfaceC53426d3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013d  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36379o(final us.ValuePropositionBannerDisclosure r49, final long r50, final long r52, @org.jetbrains.annotations.NotNull final java.lang.String r54, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r55, androidx.compose.p019ui.Modifier r56, boolean r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.globalnav.C9255b.m36379o(us.y1, long, long, java.lang.String, tz2.v, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m36380p(ValuePropositionBannerDisclosurePopover valuePropositionBannerDisclosurePopover, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        String referrerId;
        String linkName;
        ValuePropositionBannerDisclosurePopover.CloseAnalytics closeAnalytics;
        m36384t(interfaceC53449i1, false);
        ClientSideAnalytics clientSideAnalytics = (valuePropositionBannerDisclosurePopover == null || (closeAnalytics = valuePropositionBannerDisclosurePopover.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics();
        if (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
            referrerId = "App.ValuePropositionBanner.Close.Clicked";
        }
        String str = referrerId;
        if (clientSideAnalytics == null || (linkName = clientSideAnalytics.getLinkName()) == null) {
            linkName = "ValuePropositionBannerDisclosureClose";
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, linkName, vr0.f205000g.toString(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m36381q(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m36382r(ValuePropositionBannerDisclosure valuePropositionBannerDisclosure, long j14, long j15, String str, InterfaceC74590v interfaceC74590v, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36379o(valuePropositionBannerDisclosure, j14, j15, str, interfaceC74590v, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m36383s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m36384t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final boolean m36385u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36386v(final us.ValuePropBannerCardItem r36, final android.content.Context r37, final tz2.InterfaceC74590v r38, androidx.compose.p019ui.Modifier r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.globalnav.C9255b.m36386v(us.u1, android.content.Context, tz2.v, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final int m36387w(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: x */
    public static final void m36388x(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: y */
    public static final int m36389y(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: z */
    public static final void m36390z(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}

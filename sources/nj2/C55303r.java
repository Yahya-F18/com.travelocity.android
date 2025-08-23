package nj2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2030n;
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
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73890v0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.EnumC52075c;
import mj2.OneKeyMessagingCardAction;
import nj2.C55303r;
import nu.InsurtechExperienceDialogTrigger;
import p396l2.C42759h;
import p604sw.AndroidOneKeyLoyaltyMessagingCardQuery;
import p655uw.OneKeyStandardMessagingCard;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pq1.C60875j;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68039o;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78226i;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: OneKeyLoyaltyMessagingCardBanner.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\r\u001a\u00020\f2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aC\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001c\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a?\u0010$\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lsw/b$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/c;", "border", "Lmj2/q;", "oneKeyMessagingCardAction", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "", "t", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lsb3/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "Luw/z0;", "loyaltyMessagingCard", "u", "(Luw/z0;Landroidx/compose/ui/Modifier;Lsb3/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "", "isInverse", "j", "(Luw/z0;Lmj2/q;ZLs72/s;Landroidx/compose/runtime/a;II)V", "", "markResource", "iconResource", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "markDescription", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "heading", "headingTestTag", "subHeading", "subHeadingTestTag", "Lmd3/c;", "theme", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd3/c;Landroidx/compose/runtime/a;II)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nj2.r */
/* loaded from: classes2.dex */
public final class C55303r {

    /* compiled from: OneKeyLoyaltyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyStandardMessagingCard.OnUIPrimaryButton f218947d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f218948e;

        /* renamed from: f */
        public final /* synthetic */ UISPrimePageIdentity f218949f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f218950g;

        public a(OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218947d = onUIPrimaryButton;
            this.f218948e = interfaceC74590v;
            this.f218949f = uISPrimePageIdentity;
            this.f218950g = oneKeyMessagingCardAction;
        }

        /* renamed from: h */
        public static final Unit m172100h(OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            Function1<String, Unit> function1M164605e;
            OneKeyStandardMessagingCard.OnUILinkAction onUILinkAction;
            OneKeyStandardMessagingCard.Resource1 resource;
            ClientSideAnalytics clientSideAnalyticsM233045c = C73890v0.m233045c(onUIPrimaryButton);
            if (clientSideAnalyticsM233045c != null) {
                C73890v0.m233047e(clientSideAnalyticsM233045c, interfaceC74590v, uISPrimePageIdentity);
            }
            if (oneKeyMessagingCardAction != null && (function1M164605e = oneKeyMessagingCardAction.m164605e()) != null) {
                OneKeyStandardMessagingCard.Action1 action = onUIPrimaryButton.getAction();
                function1M164605e.invoke((action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (resource = onUILinkAction.getResource()) == null) ? null : resource.getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172101g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-39828889, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.LoyaltyCardActionSection.<anonymous>.<anonymous>.<anonymous> (OneKeyLoyaltyMessagingCardBanner.kt:211)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardButtonPrimary");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), null, this.f218947d.getPrimary(), false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(2102370684);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f218947d) | interfaceC3048a.mo12203Q(this.f218948e) | interfaceC3048a.mo12203Q(this.f218949f) | interfaceC3048a.mo12268t(this.f218950g);
            final OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton = this.f218947d;
            final InterfaceC74590v interfaceC74590v = this.f218948e;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218949f;
            final OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218950g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55303r.a.m172100h(onUIPrimaryButton, interfaceC74590v, uISPrimePageIdentity, oneKeyMessagingCardAction);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172101g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyLoyaltyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.r$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyStandardMessagingCard.OnUITertiaryButton f218951d;

        /* renamed from: e */
        public final /* synthetic */ boolean f218952e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f218953f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f218954g;

        /* renamed from: h */
        public final /* synthetic */ OneKeyMessagingCardAction f218955h;

        public b(OneKeyStandardMessagingCard.OnUITertiaryButton onUITertiaryButton, boolean z14, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218951d = onUITertiaryButton;
            this.f218952e = z14;
            this.f218953f = interfaceC74590v;
            this.f218954g = uISPrimePageIdentity;
            this.f218955h = oneKeyMessagingCardAction;
        }

        /* renamed from: h */
        public static final Unit m172103h(OneKeyStandardMessagingCard.OnUITertiaryButton onUITertiaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            Function1<String, Unit> function1M164605e;
            OneKeyStandardMessagingCard.OnUILinkAction1 onUILinkAction;
            OneKeyStandardMessagingCard.Resource2 resource;
            ClientSideAnalytics clientSideAnalyticsM233046d = C73890v0.m233046d(onUITertiaryButton);
            if (clientSideAnalyticsM233046d != null) {
                C73890v0.m233047e(clientSideAnalyticsM233046d, interfaceC74590v, uISPrimePageIdentity);
            }
            if (oneKeyMessagingCardAction != null && (function1M164605e = oneKeyMessagingCardAction.m164605e()) != null) {
                OneKeyStandardMessagingCard.Action2 action = onUITertiaryButton.getAction();
                function1M164605e.invoke((action == null || (onUILinkAction = action.getOnUILinkAction()) == null || (resource = onUILinkAction.getResource()) == null) ? null : resource.getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172104g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1333706102, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.LoyaltyCardActionSection.<anonymous>.<anonymous>.<anonymous> (OneKeyLoyaltyMessagingCardBanner.kt:230)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardButtonTertiary");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null), null, this.f218951d.getPrimary(), this.f218952e, false, false, null, 114, null);
            interfaceC3048a.mo12271u(2102400989);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f218951d) | interfaceC3048a.mo12203Q(this.f218953f) | interfaceC3048a.mo12203Q(this.f218954g) | interfaceC3048a.mo12268t(this.f218955h);
            final OneKeyStandardMessagingCard.OnUITertiaryButton onUITertiaryButton = this.f218951d;
            final InterfaceC74590v interfaceC74590v = this.f218953f;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218954g;
            final OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218955h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55303r.b.m172103h(onUITertiaryButton, interfaceC74590v, uISPrimePageIdentity, oneKeyMessagingCardAction);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172104g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyLoyaltyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nj2.r$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> f218956d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68178c f218957e;

        /* renamed from: f */
        public final /* synthetic */ OneKeyMessagingCardAction f218958f;

        /* renamed from: g */
        public final /* synthetic */ UISPrimePageIdentity f218959g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data>> interfaceC53426d3, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f218956d = interfaceC53426d3;
            this.f218957e = enumC68178c;
            this.f218958f = oneKeyMessagingCardAction;
            this.f218959g = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m172105a(InterfaceC3048a interfaceC3048a, int i14) {
            AndroidOneKeyLoyaltyMessagingCardQuery.OneKeyLoyaltyMessagingCard oneKeyLoyaltyMessagingCard;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-986841832, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyMessagingCardBanner.<anonymous> (OneKeyLoyaltyMessagingCardBanner.kt:71)");
            }
            AbstractC76863d<AndroidOneKeyLoyaltyMessagingCardQuery.Data> value = this.f218956d.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(995846843);
                C60875j.m190242r(null, null, null, null, "skeletonLines", 0.0f, null, interfaceC3048a, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(995966999);
                AndroidOneKeyLoyaltyMessagingCardQuery.Data dataMo240752a = this.f218956d.getValue().mo240752a();
                OneKeyStandardMessagingCard oneKeyStandardMessagingCard = (dataMo240752a == null || (oneKeyLoyaltyMessagingCard = dataMo240752a.getOneKeyLoyaltyMessagingCard()) == null) ? null : oneKeyLoyaltyMessagingCard.getOneKeyStandardMessagingCard();
                if (oneKeyStandardMessagingCard != null) {
                    C55303r.m172095u(oneKeyStandardMessagingCard, null, this.f218957e, this.f218958f, this.f218959g, interfaceC3048a, UISPrimePageIdentity.f272094d << 12, 2);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(-660613748);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(996444244);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172105a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyLoyaltyMessagingCardBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.r$d */
    public static final class d implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyStandardMessagingCard f218960d;

        /* renamed from: e */
        public final /* synthetic */ UISPrimePageIdentity f218961e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68178c f218962f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f218963g;

        /* compiled from: OneKeyLoyaltyMessagingCardBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nj2.r$d$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f218964d;

            /* renamed from: e */
            public final /* synthetic */ OneKeyStandardMessagingCard f218965e;

            /* renamed from: f */
            public final /* synthetic */ boolean f218966f;

            /* renamed from: g */
            public final /* synthetic */ OneKeyMessagingCardAction f218967g;

            /* renamed from: h */
            public final /* synthetic */ boolean f218968h;

            /* renamed from: i */
            public final /* synthetic */ UISPrimePageIdentity f218969i;

            public a(float f14, OneKeyStandardMessagingCard oneKeyStandardMessagingCard, boolean z14, OneKeyMessagingCardAction oneKeyMessagingCardAction, boolean z15, UISPrimePageIdentity uISPrimePageIdentity) {
                this.f218964d = f14;
                this.f218965e = oneKeyStandardMessagingCard;
                this.f218966f = z14;
                this.f218967g = oneKeyMessagingCardAction;
                this.f218968h = z15;
                this.f218969i = uISPrimePageIdentity;
            }

            /* renamed from: a */
            public final void m172109a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Modifier.Companion companion;
                int i15;
                int i16;
                OneKeyStandardMessagingCard oneKeyStandardMessagingCard;
                OneKeyMessagingCardAction oneKeyMessagingCardAction;
                UISPrimePageIdentity uISPrimePageIdentity;
                int i17;
                List<OneKeyStandardMessagingCard.Button> listM240325b;
                List<OneKeyStandardMessagingCard.Link> listM240329f;
                OneKeyStandardMessagingCard.OnMark onMark;
                OneKeyStandardMessagingCard.OnIcon onIcon;
                Icon icon;
                OneKeyStandardMessagingCard.OnIcon onIcon2;
                Icon icon2;
                OneKeyStandardMessagingCard.OnMark onMark2;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1545586111, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyMessagingCardBanner.<anonymous>.<anonymous> (OneKeyLoyaltyMessagingCardBanner.kt:132)");
                }
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM7348k = C1998d1.m7348k(companion2, this.f218964d);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12809l = companion3.m12809l();
                C2008g c2008g = C2008g.f10113a;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i18));
                OneKeyStandardMessagingCard oneKeyStandardMessagingCard2 = this.f218965e;
                boolean z14 = this.f218966f;
                OneKeyMessagingCardAction oneKeyMessagingCardAction2 = this.f218967g;
                boolean z15 = this.f218968h;
                UISPrimePageIdentity uISPrimePageIdentity2 = this.f218969i;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12809l, interfaceC3048a, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
                OneKeyStandardMessagingCard.Graphic graphic = oneKeyStandardMessagingCard2.getGraphic();
                String description = null;
                String token = (graphic == null || (onMark2 = graphic.getOnMark()) == null) ? null : onMark2.getToken();
                OneKeyStandardMessagingCard.Graphic graphic2 = oneKeyStandardMessagingCard2.getGraphic();
                String token2 = (graphic2 == null || (onIcon2 = graphic2.getOnIcon()) == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getToken();
                OneKeyStandardMessagingCard.Graphic graphic3 = oneKeyStandardMessagingCard2.getGraphic();
                String description2 = (graphic3 == null || (onIcon = graphic3.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getDescription();
                OneKeyStandardMessagingCard.Graphic graphic4 = oneKeyStandardMessagingCard2.getGraphic();
                if (graphic4 != null && (onMark = graphic4.getOnMark()) != null) {
                    description = onMark.getDescription();
                }
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C55303r.m172090p(token, token2, description2, description, interfaceC3048a2, 0);
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                String heading = oneKeyStandardMessagingCard2.getHeading();
                interfaceC3048a2.mo12271u(-2043699529);
                if (heading != null) {
                    C55303r.m172088n(heading, "oneKeyMessagingCardHeading", oneKeyStandardMessagingCard2.getMessage(), "oneKeyMessagingCardSubheading", C68039o.m213537q(oneKeyStandardMessagingCard2.getBackground()), interfaceC3048a, 3120, 0);
                    interfaceC3048a2 = interfaceC3048a;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-2043682617);
                if (oneKeyStandardMessagingCard2.getHeading() == null) {
                    C55303r.m172088n(oneKeyStandardMessagingCard2.getMessage(), "oneKeyMessagingCardHeading", null, null, C68039o.m213537q(oneKeyStandardMessagingCard2.getBackground()), interfaceC3048a, 48, 12);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-2043668487);
                if (z14 || (((listM240325b = oneKeyStandardMessagingCard2.m240325b()) == null || listM240325b.isEmpty()) && ((listM240329f = oneKeyStandardMessagingCard2.m240329f()) == null || listM240329f.isEmpty()))) {
                    companion = companion2;
                    i15 = 0;
                    i16 = i18;
                    oneKeyStandardMessagingCard = oneKeyStandardMessagingCard2;
                    oneKeyMessagingCardAction = oneKeyMessagingCardAction2;
                    uISPrimePageIdentity = uISPrimePageIdentity2;
                    i17 = 48;
                } else {
                    Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048a2, i18), 0.0f, 0.0f, 13, null);
                    companion = companion2;
                    i17 = 48;
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a2, i18)), companion3.m12806i(), interfaceC3048a2, 48);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
                    Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                    i16 = i18;
                    i15 = 0;
                    oneKeyStandardMessagingCard = oneKeyStandardMessagingCard2;
                    oneKeyMessagingCardAction = oneKeyMessagingCardAction2;
                    uISPrimePageIdentity = uISPrimePageIdentity2;
                    C55303r.m172084j(oneKeyStandardMessagingCard, oneKeyMessagingCardAction, !z15, uISPrimePageIdentity, interfaceC3048a2, UISPrimePageIdentity.f272094d << 9, 0);
                    interfaceC3048a2.mo12244l();
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12271u(-25492224);
                if (z14) {
                    InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048a2, i16)), companion3.m12806i(), interfaceC3048a2, i17);
                    int iM167445a4 = C53447i.m167445a(interfaceC3048a2, i15);
                    InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, companion);
                    Function0<InterfaceC3377c> function0M14357a4 = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a4);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b3, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion4.m14358b();
                    if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                        interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                        interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion4.m14362f());
                    C55303r.m172084j(oneKeyStandardMessagingCard, oneKeyMessagingCardAction, !z15, uISPrimePageIdentity, interfaceC3048a2, UISPrimePageIdentity.f272094d << 9, 0);
                    interfaceC3048a.mo12244l();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m172109a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(OneKeyStandardMessagingCard oneKeyStandardMessagingCard, UISPrimePageIdentity uISPrimePageIdentity, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218960d = oneKeyStandardMessagingCard;
            this.f218961e = uISPrimePageIdentity;
            this.f218962f = enumC68178c;
            this.f218963g = oneKeyMessagingCardAction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m172107h(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity) {
            if (clientSideAnalytics != null) {
                String referrerId = clientSideAnalytics.getReferrerId();
                String linkName = clientSideAnalytics.getLinkName();
                vr0 eventType = clientSideAnalytics.getEventType();
                interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, C68042r.m213547j(uISPrimePageIdentity, null, 1, null));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172108g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            float fM48144E5;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1325868927, i15, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyMessagingCardBanner.<anonymous> (OneKeyLoyaltyMessagingCardBanner.kt:104)");
            }
            boolean z14 = C42759h.m134761m(BoxWithConstraints.mo7530f(), C42759h.m134762p((float) 575)) > 0;
            boolean z15 = this.f218960d.getBackground() == null;
            if (z15) {
                interfaceC3048a.mo12271u(-660568536);
                fM48144E5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-660567704);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            float f14 = fM48144E5;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            OneKeyStandardMessagingCard.ImpressionTracking impressionTracking = this.f218960d.getImpressionTracking();
            final ClientSideAnalytics clientSideAnalytics = impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null;
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            String str = referrerId + System.currentTimeMillis();
            String str2 = str == null ? "oneKeyMessagingCardBanner" : str;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyMessagingCardBanner");
            interfaceC3048a.mo12271u(-660552305);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(clientSideAnalytics) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(this.f218961e);
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218961e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55303r.d.m172107h(clientSideAnalytics, tracking, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(true, C78226i.m245677h(modifierM15206a, str2, false, false, (Function0) objMo12199O, 6, null), null, C68039o.m213527g(this.f218960d.getBackground()), this.f218962f, false, false, false, null, null, C76975c.m241308e(-1545586111, true, new a(f14, this.f218960d, z14, this.f218963g, z15, this.f218961e), interfaceC3048a, 54), interfaceC3048a, 6, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m172108g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172084j(p655uw.OneKeyStandardMessagingCard r28, mj2.OneKeyMessagingCardAction r29, boolean r30, s72.UISPrimePageIdentity r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55303r.m172084j(uw.z0, mj2.q, boolean, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m172085k(OneKeyStandardMessagingCard.Link link, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
        Function1<String, Unit> function1M164606f;
        C73890v0.m233047e(C73890v0.m233044b(link), interfaceC74590v, uISPrimePageIdentity);
        if (oneKeyMessagingCardAction != null && (function1M164606f = oneKeyMessagingCardAction.m164606f()) != null) {
            function1M164606f.invoke(link.getAction().getResource().getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m172086l(OneKeyStandardMessagingCard oneKeyStandardMessagingCard, OneKeyMessagingCardAction oneKeyMessagingCardAction, boolean z14, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172084j(oneKeyStandardMessagingCard, oneKeyMessagingCardAction, z14, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m172087m(InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
        Function1<String, Unit> function1M164605e;
        ClientSideAnalytics clientSideAnalyticsM233043a = C73890v0.m233043a(insurtechExperienceDialogTrigger);
        if (clientSideAnalyticsM233043a != null) {
            C73890v0.m233047e(clientSideAnalyticsM233043a, interfaceC74590v, uISPrimePageIdentity);
        }
        if (oneKeyMessagingCardAction != null && (function1M164605e = oneKeyMessagingCardAction.m164605e()) != null) {
            function1M164605e.invoke(insurtechExperienceDialogTrigger.getInsurtechDialogId());
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172088n(@org.jetbrains.annotations.NotNull final java.lang.String r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, java.lang.String r23, java.lang.String r24, @org.jetbrains.annotations.NotNull final md3.EnumC52075c r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55303r.m172088n(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m172089o(String str, String str2, String str3, String str4, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172088n(str, str2, str3, str4, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m172090p(final String str, final String str2, final String str3, final String str4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1439364317);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1439364317, i15, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.LoyaltyIcon (OneKeyLoyaltyMessagingCardBanner.kt:288)");
            }
            if (str != null) {
                interfaceC3048aMo12172C.mo12271u(930090832);
                Integer numM195972m = C62963h.m195972m(str, null, interfaceC3048aMo12172C, i15 & 14, 1);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48354f2(interfaceC3048aMo12172C, C18518c.f60318b)), str);
                    interfaceC3048aMo12172C.mo12271u(1868263480);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: nj2.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C55303r.m172091q((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18430g0.m45932a(iIntValue, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), str4, interfaceC3048aMo12172C, (i15 >> 3) & 896, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (str2 != null) {
                interfaceC3048aMo12172C.mo12271u(930105918);
                Integer numM195972m2 = C62963h.m195972m(str2, null, interfaceC3048aMo12172C, (i15 >> 3) & 14, 1);
                if (numM195972m2 != null) {
                    int iIntValue2 = numM195972m2.intValue();
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, str2);
                    interfaceC3048aMo12172C.mo12271u(1868275960);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: nj2.l
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C55303r.m172092r((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18470y.m46500a(iIntValue2, EnumC59867a.f237979j, C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O2, 1, null), str3 == null ? "" : str3, null, interfaceC3048aMo12172C, 48, 16);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1231082070);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55303r.m172093s(str, str2, str3, str4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m172091q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m172092r(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m172093s(String str, String str2, String str3, String str4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172090p(str, str2, str3, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172094t(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyMessagingCardQuery.Data>> r19, androidx.compose.p019ui.Modifier r20, sb3.EnumC68178c r21, mj2.OneKeyMessagingCardAction r22, s72.UISPrimePageIdentity r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55303r.m172094t(n0.d3, androidx.compose.ui.Modifier, sb3.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172095u(@org.jetbrains.annotations.NotNull final p655uw.OneKeyStandardMessagingCard r15, androidx.compose.p019ui.Modifier r16, sb3.EnumC68178c r17, mj2.OneKeyMessagingCardAction r18, s72.UISPrimePageIdentity r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55303r.m172095u(uw.z0, androidx.compose.ui.Modifier, sb3.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m172096v(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172094t(interfaceC53426d3, modifier, enumC68178c, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m172097w(OneKeyStandardMessagingCard oneKeyStandardMessagingCard, Modifier modifier, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172095u(oneKeyStandardMessagingCard, modifier, enumC68178c, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

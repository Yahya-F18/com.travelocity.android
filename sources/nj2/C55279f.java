package nj2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2815t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C73890v0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import mj2.OneKeyMessagingCardAction;
import nj2.C55279f;
import p396l2.C42759h;
import p655uw.OneKeyStandardMessagingCard;
import p658v0.C76975c;
import p667v9.C77422f;
import rz2.C66903q;
import s72.C68039o;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: OneKeyConfirmationLoyaltyMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Luw/z0;", "loyaltyMessagingCard", "Landroidx/compose/ui/Modifier;", "modifier", "Lsb3/c;", "border", "Lmj2/q;", "oneKeyMessagingCardAction", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "", "h", "(Luw/z0;Landroidx/compose/ui/Modifier;Lsb3/c;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "d", "(Luw/z0;Lmj2/q;Ls72/s;Landroidx/compose/runtime/a;II)V", "", "heading", "headingTestTag", "subHeading", "subHeadingTestTag", "Lmd3/c;", "theme", "", "isExpandedLayout", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd3/c;ZLandroidx/compose/runtime/a;II)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nj2.f */
/* loaded from: classes2.dex */
public final class C55279f {

    /* compiled from: OneKeyConfirmationLoyaltyMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyStandardMessagingCard.OnUIPrimaryButton f218804d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f218805e;

        /* renamed from: f */
        public final /* synthetic */ UISPrimePageIdentity f218806f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f218807g;

        public a(OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218804d = onUIPrimaryButton;
            this.f218805e = interfaceC74590v;
            this.f218806f = uISPrimePageIdentity;
            this.f218807g = oneKeyMessagingCardAction;
        }

        /* renamed from: h */
        public static final Unit m171999h(OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton, OneKeyMessagingCardAction oneKeyMessagingCardAction, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity) {
            Function1<String, Unit> function1M164605e;
            OneKeyStandardMessagingCard.OnUILinkAction onUILinkAction;
            OneKeyStandardMessagingCard.Resource1 resource;
            OneKeyStandardMessagingCard.OnUILinkAction onUILinkAction2;
            OneKeyStandardMessagingCard.Analytics1 analytics;
            ClientSideAnalytics clientSideAnalytics;
            OneKeyStandardMessagingCard.Action1 action = onUIPrimaryButton.getAction();
            if (action != null && (onUILinkAction2 = action.getOnUILinkAction()) != null && (analytics = onUILinkAction2.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
                C73890v0.m233047e(clientSideAnalytics, interfaceC74590v, uISPrimePageIdentity);
            }
            if (oneKeyMessagingCardAction != null && (function1M164605e = oneKeyMessagingCardAction.m164605e()) != null) {
                OneKeyStandardMessagingCard.Action1 action2 = onUIPrimaryButton.getAction();
                function1M164605e.invoke((action2 == null || (onUILinkAction = action2.getOnUILinkAction()) == null || (resource = onUILinkAction.getResource()) == null) ? null : resource.getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172000g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1868647954, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.ConfirmationLoyaltyCardActionSection.<anonymous>.<anonymous>.<anonymous> (OneKeyConfirmationLoyaltyMessagingCard.kt:160)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion, C77422f.m242884c(), 0.0f, 2, null);
            final OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton = this.f218804d;
            final InterfaceC74590v interfaceC74590v = this.f218805e;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218806f;
            final OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218807g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "oneKeyConfirmationLoyaltyMessagingCardButtonPrimary"), 0.0f, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), null, onUIPrimaryButton.getPrimary(), false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(235987984);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(onUIPrimaryButton) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(uISPrimePageIdentity) | interfaceC3048a.mo12268t(oneKeyMessagingCardAction);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55279f.a.m171999h(onUIPrimaryButton, oneKeyMessagingCardAction, interfaceC74590v, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7573h, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172000g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyConfirmationLoyaltyMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nj2.f$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyStandardMessagingCard f218808d;

        /* renamed from: e */
        public final /* synthetic */ UISPrimePageIdentity f218809e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68178c f218810f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyMessagingCardAction f218811g;

        /* compiled from: OneKeyConfirmationLoyaltyMessagingCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nj2.f$b$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f218812d;

            /* renamed from: e */
            public final /* synthetic */ boolean f218813e;

            /* renamed from: f */
            public final /* synthetic */ OneKeyStandardMessagingCard f218814f;

            /* renamed from: g */
            public final /* synthetic */ OneKeyMessagingCardAction f218815g;

            /* renamed from: h */
            public final /* synthetic */ UISPrimePageIdentity f218816h;

            public a(float f14, boolean z14, OneKeyStandardMessagingCard oneKeyStandardMessagingCard, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity) {
                this.f218812d = f14;
                this.f218813e = z14;
                this.f218814f = oneKeyStandardMessagingCard;
                this.f218815g = oneKeyMessagingCardAction;
                this.f218816h = uISPrimePageIdentity;
            }

            /* renamed from: a */
            public final void m172004a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                C18518c c18518c;
                int i15;
                int i16;
                boolean z14;
                C18518c c18518c2;
                String str;
                int i17;
                String str2;
                C18518c c18518c3;
                String str3;
                OneKeyStandardMessagingCard.OnMark onMark;
                OneKeyStandardMessagingCard.OnIcon onIcon;
                Icon icon;
                OneKeyStandardMessagingCard.OnIcon onIcon2;
                Icon icon2;
                OneKeyStandardMessagingCard.OnMark onMark2;
                OneKeyStandardMessagingCard.OnMark onMark3;
                OneKeyStandardMessagingCard.OnIcon onIcon3;
                Icon icon3;
                OneKeyStandardMessagingCard.OnIcon onIcon4;
                Icon icon4;
                OneKeyStandardMessagingCard.OnMark onMark4;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(383408761, i14, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyConfirmationLoyaltyMessagingCard.<anonymous>.<anonymous> (OneKeyConfirmationLoyaltyMessagingCard.kt:79)");
                }
                float f14 = this.f218812d;
                boolean z15 = this.f218813e;
                OneKeyStandardMessagingCard oneKeyStandardMessagingCard = this.f218814f;
                OneKeyMessagingCardAction oneKeyMessagingCardAction = this.f218815g;
                UISPrimePageIdentity uISPrimePageIdentity = this.f218816h;
                Modifier.Companion companion = Modifier.INSTANCE;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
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
                Modifier modifierM7348k = C1998d1.m7348k(companion, f14);
                InterfaceC3070c.c cVarM12806i = z15 ? companion2.m12806i() : companion2.m12809l();
                C18518c c18518c4 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c4.m48120B5(interfaceC3048a2, i18)), cVarM12806i, interfaceC3048a2, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048a2.mo12271u(453084868);
                if (z15) {
                    OneKeyStandardMessagingCard.Graphic graphic = oneKeyStandardMessagingCard.getGraphic();
                    String token = (graphic == null || (onMark4 = graphic.getOnMark()) == null) ? null : onMark4.getToken();
                    OneKeyStandardMessagingCard.Graphic graphic2 = oneKeyStandardMessagingCard.getGraphic();
                    String token2 = (graphic2 == null || (onIcon4 = graphic2.getOnIcon()) == null || (icon4 = onIcon4.getIcon()) == null) ? null : icon4.getToken();
                    OneKeyStandardMessagingCard.Graphic graphic3 = oneKeyStandardMessagingCard.getGraphic();
                    String description = (graphic3 == null || (onIcon3 = graphic3.getOnIcon()) == null || (icon3 = onIcon3.getIcon()) == null) ? null : icon3.getDescription();
                    OneKeyStandardMessagingCard.Graphic graphic4 = oneKeyStandardMessagingCard.getGraphic();
                    C55303r.m172090p(token, token2, description, (graphic4 == null || (onMark3 = graphic4.getOnMark()) == null) ? null : onMark3.getDescription(), interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                interfaceC3048a2.mo12271u(-820399993);
                if (z15) {
                    c18518c = c18518c4;
                    i15 = i18;
                    i16 = 0;
                } else {
                    InterfaceC3070c.b bVarM12804g = companion2.m12804g();
                    String description2 = null;
                    Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C77422f.m242883b(), 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048a2, 48);
                    int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, modifierM7350m);
                    Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                    if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                        interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                        interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                    OneKeyStandardMessagingCard.Graphic graphic5 = oneKeyStandardMessagingCard.getGraphic();
                    if (graphic5 == null || (onMark2 = graphic5.getOnMark()) == null) {
                        c18518c2 = c18518c4;
                        str = null;
                    } else {
                        String token3 = onMark2.getToken();
                        c18518c2 = c18518c4;
                        str = token3;
                    }
                    OneKeyStandardMessagingCard.Graphic graphic6 = oneKeyStandardMessagingCard.getGraphic();
                    if (graphic6 == null || (onIcon2 = graphic6.getOnIcon()) == null || (icon2 = onIcon2.getIcon()) == null) {
                        i17 = i18;
                        str2 = null;
                    } else {
                        String token4 = icon2.getToken();
                        i17 = i18;
                        str2 = token4;
                    }
                    OneKeyStandardMessagingCard.Graphic graphic7 = oneKeyStandardMessagingCard.getGraphic();
                    if (graphic7 == null || (onIcon = graphic7.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) {
                        c18518c3 = c18518c2;
                        str3 = null;
                    } else {
                        String description3 = icon.getDescription();
                        c18518c3 = c18518c2;
                        str3 = description3;
                    }
                    OneKeyStandardMessagingCard.Graphic graphic8 = oneKeyStandardMessagingCard.getGraphic();
                    if (graphic8 != null && (onMark = graphic8.getOnMark()) != null) {
                        description2 = onMark.getDescription();
                    }
                    i15 = i17;
                    i16 = 0;
                    c18518c = c18518c3;
                    C55303r.m172090p(str, str2, str3, description2, interfaceC3048a2, 0);
                    interfaceC3048a2.mo12244l();
                }
                interfaceC3048a2.mo12262r();
                String heading = oneKeyStandardMessagingCard.getHeading();
                interfaceC3048a2.mo12271u(-820366380);
                if (heading == null) {
                    z14 = z15;
                } else {
                    z14 = z15;
                    C55279f.m171992f(heading, "oneKeyConfirmationLoyaltyMessagingCardHeading", oneKeyStandardMessagingCard.getMessage(), "oneKeyConfirmationLoyaltyMessagingCardSubHeading", C68039o.m213537q(oneKeyStandardMessagingCard.getBackground()), z14, interfaceC3048a, 3120, 0);
                    interfaceC3048a2 = interfaceC3048a;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-820344407);
                if (oneKeyStandardMessagingCard.getHeading() == null) {
                    C55279f.m171992f(oneKeyStandardMessagingCard.getMessage(), "oneKeyConfirmationLoyaltyMessagingCardHeading", null, null, C68039o.m213537q(oneKeyStandardMessagingCard.getBackground()), z14, interfaceC3048a, 48, 12);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12271u(-2136664636);
                List<OneKeyStandardMessagingCard.Button> listM240325b = oneKeyStandardMessagingCard.m240325b();
                if (listM240325b != null && !listM240325b.isEmpty()) {
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C55279f.m171990d(oneKeyStandardMessagingCard, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a3, UISPrimePageIdentity.f272094d << 6, 0);
                    interfaceC3048a2 = interfaceC3048a3;
                }
                interfaceC3048a2.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048a2, i15)), interfaceC3048a2, i16);
                interfaceC3048a2.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m172004a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(OneKeyStandardMessagingCard oneKeyStandardMessagingCard, UISPrimePageIdentity uISPrimePageIdentity, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction) {
            this.f218808d = oneKeyStandardMessagingCard;
            this.f218809e = uISPrimePageIdentity;
            this.f218810f = enumC68178c;
            this.f218811g = oneKeyMessagingCardAction;
        }

        /* renamed from: h */
        public static final Unit m172002h(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity) {
            if (clientSideAnalytics != null) {
                C73890v0.m233047e(clientSideAnalytics, interfaceC74590v, uISPrimePageIdentity);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m172003g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1251752059, i15, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.OneKeyConfirmationLoyaltyMessagingCard.<anonymous> (OneKeyConfirmationLoyaltyMessagingCard.kt:54)");
            }
            boolean z14 = C42759h.m134761m(BoxWithConstraints.mo7530f(), C42759h.m134762p((float) 575)) > 0;
            if (this.f218808d.getBackground() == null) {
                interfaceC3048a.mo12271u(111030219);
                fM48144E5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(111031051);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            float f14 = fM48144E5;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            OneKeyStandardMessagingCard.ImpressionTracking impressionTracking = this.f218808d.getImpressionTracking();
            final ClientSideAnalytics clientSideAnalytics = impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null;
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            String str = referrerId + System.currentTimeMillis();
            String str2 = str == null ? "oneKeyConfirmationLoyaltyMessagingCard" : str;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "oneKeyConfirmationLoyaltyMessagingCard");
            interfaceC3048a.mo12271u(111047059);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(clientSideAnalytics) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(this.f218809e);
            final UISPrimePageIdentity uISPrimePageIdentity = this.f218809e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nj2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55279f.b.m172002h(clientSideAnalytics, tracking, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(true, C78226i.m245677h(modifierM15206a, str2, false, false, (Function0) objMo12199O, 6, null), null, C68039o.m213527g(this.f218808d.getBackground()), this.f218810f, false, false, false, null, null, C76975c.m241308e(383408761, true, new a(f14, z14, this.f218808d, this.f218811g, this.f218809e), interfaceC3048a, 54), interfaceC3048a, 6, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m172003g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m171990d(final OneKeyStandardMessagingCard oneKeyStandardMessagingCard, final OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        OneKeyStandardMessagingCard.OnUIPrimaryButton onUIPrimaryButton;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1510980525);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(oneKeyStandardMessagingCard) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyMessagingCardAction) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1510980525, i16, -1, "com.eg.shareduicomponents.onekeyloyaltymessagingcard.ConfirmationLoyaltyCardActionSection (OneKeyConfirmationLoyaltyMessagingCard.kt:153)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            List<OneKeyStandardMessagingCard.Button> listM240325b = oneKeyStandardMessagingCard.m240325b();
            if (listM240325b != null) {
                for (OneKeyStandardMessagingCard.Button button : listM240325b) {
                    interfaceC3048aMo12172C.mo12271u(1704309037);
                    if (button.getOnUIPrimaryButton() != null && (onUIPrimaryButton = button.getOnUIPrimaryButton()) != null) {
                        C53482q.m167585a(C2815t1.m11190c().m167645d(Boolean.FALSE), C76975c.m241308e(1868647954, true, new a(onUIPrimaryButton, tracking, uISPrimePageIdentity, oneKeyMessagingCardAction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nj2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55279f.m171991e(oneKeyStandardMessagingCard, oneKeyMessagingCardAction, uISPrimePageIdentity2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m171991e(OneKeyStandardMessagingCard oneKeyStandardMessagingCard, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171990d(oneKeyStandardMessagingCard, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171992f(final java.lang.String r23, final java.lang.String r24, java.lang.String r25, java.lang.String r26, final md3.EnumC52075c r27, final boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55279f.m171992f(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md3.c, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m171993g(String str, String str2, String str3, String str4, EnumC52075c enumC52075c, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171992f(str, str2, str3, str4, enumC52075c, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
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
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171994h(@org.jetbrains.annotations.NotNull final p655uw.OneKeyStandardMessagingCard r15, androidx.compose.p019ui.Modifier r16, sb3.EnumC68178c r17, mj2.OneKeyMessagingCardAction r18, s72.UISPrimePageIdentity r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nj2.C55279f.m171994h(uw.z0, androidx.compose.ui.Modifier, sb3.c, mj2.q, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m171995i(OneKeyStandardMessagingCard oneKeyStandardMessagingCard, Modifier modifier, EnumC68178c enumC68178c, OneKeyMessagingCardAction oneKeyMessagingCardAction, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171994h(oneKeyStandardMessagingCard, modifier, enumC68178c, oneKeyMessagingCardAction, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

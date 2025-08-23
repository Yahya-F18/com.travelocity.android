package sq2;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ge.EgdsOverlayButton;
import ke.ClientSideAnalytics;
import ke.UITertiaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l20.SocialShareButtonQuery;
import md0.go0;
import md0.kr4;
import md0.vr0;
import md0.xq4;
import md0.zq4;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import qr1.C62963h;
import s20.SocialShareButtonFragment;
import s20.SocialShareUISecondaryButton;
import s20.SocialShareUIiPrimaryButton;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: SocialShareButtonExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\t*\u00020\f¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\t*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0013\u001a\u00020\t*\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u00020\u0016*\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!\u001a\u0019\u0010$\u001a\u00020#*\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010(\u001a\u00020'*\u00020&¢\u0006\u0004\b(\u0010)\u001aE\u0010.\u001a\u0004\u0018\u00010-*\u00020&2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b.\u0010/\u001aS\u00102\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0004\b2\u00103\u001aO\u00107\u001a\u0004\u0018\u00010-2\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u00106\u001a\u0002052\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b7\u00108\u001a#\u00109\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Ll20/b$k;", "Lsq2/d;", "socialShareActionArgument", "Lxb3/h;", "size", "Lsq2/g;", "g", "(Ll20/b$k;Lsq2/d;Lxb3/h;)Lsq2/g;", "Ls20/u0;", "Lsq2/j0;", "l", "(Ls20/u0;)Lsq2/j0;", "Ls20/q0;", "k", "(Ls20/q0;)Lsq2/j0;", "Lke/d3;", "j", "(Lke/d3;)Lsq2/j0;", "Lge/d6;", "i", "(Lge/d6;)Lsq2/j0;", "Lke/d3$b;", "Lsq2/k0;", "n", "(Lke/d3$b;)Lsq2/k0;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "m", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lsq2/k0;", "Lke/l;", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lsq2/f;", "d", "(Lke/l;Ljava/lang/String;)Lsq2/f;", "Ll20/b$d;", "Lsq2/h;", "e", "(Ll20/b$d;Ljava/lang/String;)Lsq2/h;", "Ls20/j0$a;", "Lsq2/j;", PhoneLaunchActivity.TAG, "(Ls20/j0$a;)Lsq2/j;", "dataActionArgument", "clickAnalyticsPayLoad", "impressionAnalyticsPayLoad", "Lsq2/i0;", "h", "(Ls20/j0$a;Lxb3/h;Lsq2/d;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lsq2/i0;", "button", "clickAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsq2/j;Lsq2/d;Lxb3/h;Lsq2/f;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lsq2/i0;", "egdsButton", "Lxb3/k;", "buttonType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsq2/j0;Lxb3/k;Lsq2/f;Lsq2/d;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lsq2/i0;", "b", "(Lsq2/j0;Lxb3/h;)Lxb3/h;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sq2.i */
/* loaded from: classes2.dex */
public final class C69577i {
    /* renamed from: a */
    public static final SocialShareData m217340a(SocialShareButtonFragment socialShareButtonFragment, SocialShareActionArgument socialShareActionArgument, EnumC82438h enumC82438h, SocialShareButtonAnalyticsData socialShareButtonAnalyticsData, String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(278900618);
        SocialShareData socialShareDataM217342c = null;
        if ((i15 & 8) != 0) {
            socialShareButtonAnalyticsData = null;
        }
        if ((i15 & 16) != 0) {
            str = null;
        }
        if ((i15 & 32) != 0) {
            str2 = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(278900618, i14, -1, "com.eg.shareduicomponents.share.socialShareButton.getButtonData (SocialShareButtonExtensions.kt:186)");
        }
        String type = socialShareButtonFragment != null ? socialShareButtonFragment.getType() : null;
        if (Intrinsics.m123810e(type, xq4.INSTANCE.m162441a().getName())) {
            interfaceC3048a.mo12271u(122531262);
            SocialShareEGDSButtonData uiPrimaryButton = socialShareButtonFragment.getUiPrimaryButton();
            socialShareDataM217342c = m217342c(uiPrimaryButton, new AbstractC82441k.Primary(m217341b(uiPrimaryButton, enumC82438h)), socialShareButtonAnalyticsData, socialShareActionArgument, str, str2, interfaceC3048a, (i14 & 458752) | ((i14 >> 3) & 896) | ((i14 << 6) & 7168) | (57344 & i14), 0);
            interfaceC3048a.mo12262r();
        } else {
            SocialShareButtonAnalyticsData socialShareButtonAnalyticsData2 = socialShareButtonAnalyticsData;
            if (Intrinsics.m123810e(type, zq4.INSTANCE.m163540a().getName())) {
                interfaceC3048a.mo12271u(123019636);
                SocialShareEGDSButtonData uiSecondaryButton = socialShareButtonFragment.getUiSecondaryButton();
                socialShareDataM217342c = m217342c(uiSecondaryButton, new AbstractC82441k.Secondary(m217341b(uiSecondaryButton, enumC82438h)), socialShareButtonAnalyticsData2, socialShareActionArgument, null, null, interfaceC3048a, ((i14 >> 3) & 896) | ((i14 << 6) & 7168), 48);
                interfaceC3048a.mo12262r();
            } else if (Intrinsics.m123810e(type, kr4.INSTANCE.m152872a().getName())) {
                interfaceC3048a.mo12271u(123420249);
                SocialShareEGDSButtonData uiTertiaryButton = socialShareButtonFragment.getUiTertiaryButton();
                socialShareDataM217342c = m217342c(uiTertiaryButton, new AbstractC82441k.Tertiary(m217341b(uiTertiaryButton, enumC82438h), null, 2, null), socialShareButtonAnalyticsData2, socialShareActionArgument, null, null, interfaceC3048a, ((i14 >> 3) & 896) | ((i14 << 6) & 7168), 48);
                interfaceC3048a.mo12262r();
            } else if (Intrinsics.m123810e(type, go0.INSTANCE.m150631a().getName())) {
                interfaceC3048a.mo12271u(123790172);
                SocialShareEGDSButtonData egdsOverlayButton = socialShareButtonFragment.getEgdsOverlayButton();
                socialShareDataM217342c = m217342c(egdsOverlayButton, new AbstractC82441k.Overlay(m217341b(egdsOverlayButton, enumC82438h)), socialShareButtonAnalyticsData2, socialShareActionArgument, null, null, interfaceC3048a, ((i14 >> 3) & 896) | ((i14 << 6) & 7168), 48);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(124124693);
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return socialShareDataM217342c;
    }

    /* renamed from: b */
    public static final EnumC82438h m217341b(SocialShareEGDSButtonData socialShareEGDSButtonData, EnumC82438h enumC82438h) {
        String primary = socialShareEGDSButtonData != null ? socialShareEGDSButtonData.getPrimary() : null;
        return enumC82438h == null ? primary == null || primary.length() == 0 ? EnumC82438h.f340256j : EnumC82438h.f340253g : enumC82438h;
    }

    /* renamed from: c */
    public static final SocialShareData m217342c(SocialShareEGDSButtonData socialShareEGDSButtonData, AbstractC82441k abstractC82441k, SocialShareButtonAnalyticsData socialShareButtonAnalyticsData, SocialShareActionArgument socialShareActionArgument, String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        AbstractC82436f iconOnly;
        interfaceC3048a.mo12271u(1083150142);
        SocialShareData socialShareData = null;
        String str3 = (i15 & 16) != 0 ? null : str;
        String str4 = (i15 & 32) != 0 ? null : str2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1083150142, i14, -1, "com.eg.shareduicomponents.share.socialShareButton.getSocialShareButtonData (SocialShareButtonExtensions.kt:242)");
        }
        String primary = socialShareEGDSButtonData != null ? socialShareEGDSButtonData.getPrimary() : null;
        SocialShareIcon icon = socialShareEGDSButtonData != null ? socialShareEGDSButtonData.getIcon() : null;
        String token = icon != null ? icon.getToken() : null;
        interfaceC3048a.mo12271u(-1647553569);
        Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
        interfaceC3048a.mo12262r();
        if (numM195972m != null) {
            int iIntValue = numM195972m.intValue();
            iconOnly = (primary == null || primary.length() == 0) ? new AbstractC82436f.IconOnly(iIntValue, socialShareEGDSButtonData.getAccessibility()) : new AbstractC82436f.Leading(iIntValue, socialShareEGDSButtonData.getAccessibility());
        } else {
            iconOnly = AbstractC82436f.d.f340245d;
        }
        AbstractC82436f abstractC82436f = iconOnly;
        if (icon != null || (primary != null && primary.length() != 0)) {
            socialShareData = new SocialShareData(abstractC82441k, abstractC82436f, primary, socialShareEGDSButtonData.getAccessibility(), socialShareEGDSButtonData.getAnalyticsData(), socialShareButtonAnalyticsData, socialShareActionArgument, Color.m13116j(C71323b.m223039a(abstractC82441k.getBackgroundColors().getDefault(), interfaceC3048a, 0)), Color.m13116j(C71323b.m223039a(abstractC82441k.getIconColors().getDefault(), interfaceC3048a, 0)), str3, str4, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return socialShareData;
    }

    @NotNull
    /* renamed from: d */
    public static final SocialShareButtonAnalyticsData m217343d(@NotNull ClientSideAnalytics clientSideAnalytics, @NotNull String eventType) {
        String rawValue;
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        vr0 eventType2 = clientSideAnalytics.getEventType();
        if (eventType2 != null && (rawValue = eventType2.getRawValue()) != null) {
            eventType = rawValue;
        }
        return new SocialShareButtonAnalyticsData(eventType, clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
    }

    @NotNull
    /* renamed from: e */
    public static final SocialShareButtonErrorAnalyticsData m217344e(@NotNull SocialShareButtonQuery.ClientSideErrorToast clientSideErrorToast, @NotNull String eventType) {
        Intrinsics.checkNotNullParameter(clientSideErrorToast, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new SocialShareButtonErrorAnalyticsData(m217343d(clientSideErrorToast.getAnalytics().getClientSideAnalytics(), eventType), clientSideErrorToast.getText());
    }

    @NotNull
    /* renamed from: f */
    public static final SocialShareButtonFragment m217345f(@NotNull SocialShareButtonFragment.Button button) {
        EgdsOverlayButton egdsOverlayButton;
        UITertiaryButton uITertiaryButton;
        SocialShareUISecondaryButton socialShareUISecondaryButton;
        SocialShareUIiPrimaryButton socialShareUIiPrimaryButton;
        Intrinsics.checkNotNullParameter(button, "<this>");
        String str = button.get__typename();
        SocialShareButtonFragment.OnUIPrimaryButton onUIPrimaryButton = button.getOnUIPrimaryButton();
        SocialShareEGDSButtonData socialShareEGDSButtonDataM217348i = null;
        SocialShareEGDSButtonData socialShareEGDSButtonDataM217351l = (onUIPrimaryButton == null || (socialShareUIiPrimaryButton = onUIPrimaryButton.getSocialShareUIiPrimaryButton()) == null) ? null : m217351l(socialShareUIiPrimaryButton);
        SocialShareButtonFragment.OnUISecondaryButton onUISecondaryButton = button.getOnUISecondaryButton();
        SocialShareEGDSButtonData socialShareEGDSButtonDataM217350k = (onUISecondaryButton == null || (socialShareUISecondaryButton = onUISecondaryButton.getSocialShareUISecondaryButton()) == null) ? null : m217350k(socialShareUISecondaryButton);
        SocialShareButtonFragment.OnUITertiaryButton onUITertiaryButton = button.getOnUITertiaryButton();
        SocialShareEGDSButtonData socialShareEGDSButtonDataM217349j = (onUITertiaryButton == null || (uITertiaryButton = onUITertiaryButton.getUITertiaryButton()) == null) ? null : m217349j(uITertiaryButton);
        SocialShareButtonFragment.OnEGDSOverlayButton onEGDSOverlayButton = button.getOnEGDSOverlayButton();
        if (onEGDSOverlayButton != null && (egdsOverlayButton = onEGDSOverlayButton.getEgdsOverlayButton()) != null) {
            socialShareEGDSButtonDataM217348i = m217348i(egdsOverlayButton);
        }
        return new SocialShareButtonFragment(str, socialShareEGDSButtonDataM217351l, socialShareEGDSButtonDataM217350k, socialShareEGDSButtonDataM217349j, socialShareEGDSButtonDataM217348i);
    }

    @NotNull
    /* renamed from: g */
    public static final SocialShareButtonData m217346g(@NotNull SocialShareButtonQuery.SocialShareButton socialShareButton, SocialShareActionArgument socialShareActionArgument, EnumC82438h enumC82438h) {
        SocialShareButtonQuery.OnEGDSOverlayButton onEGDSOverlayButton;
        EgdsOverlayButton egdsOverlayButton;
        SocialShareButtonQuery.OnUITertiaryButton onUITertiaryButton;
        UITertiaryButton uITertiaryButton;
        SocialShareButtonQuery.OnUISecondaryButton onUISecondaryButton;
        SocialShareUISecondaryButton socialShareUISecondaryButton;
        SocialShareButtonQuery.OnUIPrimaryButton onUIPrimaryButton;
        SocialShareUIiPrimaryButton socialShareUIiPrimaryButton;
        Intrinsics.checkNotNullParameter(socialShareButton, "<this>");
        SocialShareButtonQuery.Button button = socialShareButton.getButton();
        SocialShareButtonQuery.ClickAnalytics clickAnalytics = socialShareButton.getClickAnalytics();
        ClientSideAnalytics clientSideAnalytics = clickAnalytics != null ? clickAnalytics.getClientSideAnalytics() : null;
        SocialShareButtonQuery.ClientSideErrorToast clientSideErrorToast = socialShareButton.getClientSideErrorToast();
        SocialShareButtonQuery.Button button2 = socialShareButton.getButton();
        return new SocialShareButtonData(clientSideAnalytics != null ? m217343d(clientSideAnalytics, MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK) : null, new SocialShareButtonFragment(button2 != null ? button2.get__typename() : null, (button == null || (onUIPrimaryButton = button.getOnUIPrimaryButton()) == null || (socialShareUIiPrimaryButton = onUIPrimaryButton.getSocialShareUIiPrimaryButton()) == null) ? null : m217351l(socialShareUIiPrimaryButton), (button == null || (onUISecondaryButton = button.getOnUISecondaryButton()) == null || (socialShareUISecondaryButton = onUISecondaryButton.getSocialShareUISecondaryButton()) == null) ? null : m217350k(socialShareUISecondaryButton), (button == null || (onUITertiaryButton = button.getOnUITertiaryButton()) == null || (uITertiaryButton = onUITertiaryButton.getUITertiaryButton()) == null) ? null : m217349j(uITertiaryButton), (button == null || (onEGDSOverlayButton = button.getOnEGDSOverlayButton()) == null || (egdsOverlayButton = onEGDSOverlayButton.getEgdsOverlayButton()) == null) ? null : m217348i(egdsOverlayButton)), socialShareButton.getStrategy(), m217344e(clientSideErrorToast, "CLIENT_SIDE_ERROR_TOAST"), socialShareActionArgument, enumC82438h);
    }

    /* renamed from: h */
    public static final SocialShareData m217347h(@NotNull SocialShareButtonFragment.Button button, EnumC82438h enumC82438h, SocialShareActionArgument socialShareActionArgument, String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        interfaceC3048a.mo12271u(-1701227701);
        EnumC82438h enumC82438h2 = (i15 & 1) != 0 ? null : enumC82438h;
        if ((i15 & 2) != 0) {
            socialShareActionArgument = null;
        }
        String str3 = (i15 & 4) != 0 ? null : str;
        String str4 = (i15 & 8) != 0 ? null : str2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1701227701, i14, -1, "com.eg.shareduicomponents.share.socialShareButton.toSocialShareData (SocialShareButtonExtensions.kt:167)");
        }
        int i16 = i14 << 3;
        SocialShareData socialShareDataM217340a = m217340a(m217345f(button), socialShareActionArgument, enumC82438h2, null, str3, str4, interfaceC3048a, ((i14 >> 3) & 112) | (i16 & 896) | (57344 & i16) | (i16 & 458752), 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return socialShareDataM217340a;
    }

    @NotNull
    /* renamed from: i */
    public static final SocialShareEGDSButtonData m217348i(@NotNull EgdsOverlayButton egdsOverlayButton) {
        ClientSideAnalytics clientSideAnalytics;
        Icon icon;
        Intrinsics.checkNotNullParameter(egdsOverlayButton, "<this>");
        String accessibility = egdsOverlayButton.getAccessibility();
        boolean disabled = egdsOverlayButton.getDisabled();
        String primary = egdsOverlayButton.getPrimary();
        EgdsOverlayButton.Icon icon2 = egdsOverlayButton.getIcon();
        SocialShareButtonAnalyticsData socialShareButtonAnalyticsDataM217343d = null;
        SocialShareIcon socialShareIconM217352m = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : m217352m(icon);
        EgdsOverlayButton.Analytics analytics = egdsOverlayButton.getAnalytics();
        if (analytics != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            socialShareButtonAnalyticsDataM217343d = m217343d(clientSideAnalytics, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION);
        }
        return new SocialShareEGDSButtonData(accessibility, disabled, primary, socialShareIconM217352m, socialShareButtonAnalyticsDataM217343d);
    }

    @NotNull
    /* renamed from: j */
    public static final SocialShareEGDSButtonData m217349j(@NotNull UITertiaryButton uITertiaryButton) {
        Intrinsics.checkNotNullParameter(uITertiaryButton, "<this>");
        UITertiaryButton.Analytics analytics = uITertiaryButton.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        String accessibility = uITertiaryButton.getAccessibility();
        boolean disabled = uITertiaryButton.getDisabled();
        String primary = uITertiaryButton.getPrimary();
        UITertiaryButton.Icon icon = uITertiaryButton.getIcon();
        return new SocialShareEGDSButtonData(accessibility, disabled, primary, icon != null ? m217353n(icon) : null, clientSideAnalytics != null ? m217343d(clientSideAnalytics, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION) : null);
    }

    @NotNull
    /* renamed from: k */
    public static final SocialShareEGDSButtonData m217350k(@NotNull SocialShareUISecondaryButton socialShareUISecondaryButton) {
        Icon icon;
        Intrinsics.checkNotNullParameter(socialShareUISecondaryButton, "<this>");
        SocialShareUISecondaryButton.Analytics analytics = socialShareUISecondaryButton.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        String accessibility = socialShareUISecondaryButton.getAccessibility();
        boolean disabled = socialShareUISecondaryButton.getDisabled();
        String primary = socialShareUISecondaryButton.getPrimary();
        SocialShareUISecondaryButton.Icon icon2 = socialShareUISecondaryButton.getIcon();
        return new SocialShareEGDSButtonData(accessibility, disabled, primary, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : m217352m(icon), clientSideAnalytics != null ? m217343d(clientSideAnalytics, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION) : null);
    }

    @NotNull
    /* renamed from: l */
    public static final SocialShareEGDSButtonData m217351l(@NotNull SocialShareUIiPrimaryButton socialShareUIiPrimaryButton) {
        Icon icon;
        Intrinsics.checkNotNullParameter(socialShareUIiPrimaryButton, "<this>");
        SocialShareUIiPrimaryButton.Analytics analytics = socialShareUIiPrimaryButton.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        String accessibility = socialShareUIiPrimaryButton.getAccessibility();
        boolean disabled = socialShareUIiPrimaryButton.getDisabled();
        String primary = socialShareUIiPrimaryButton.getPrimary();
        SocialShareUIiPrimaryButton.Icon icon2 = socialShareUIiPrimaryButton.getIcon();
        return new SocialShareEGDSButtonData(accessibility, disabled, primary, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : m217352m(icon), clientSideAnalytics != null ? m217343d(clientSideAnalytics, MJExtensionShareKt.SHARE_TRIP_EVENT_IMPRESSION) : null);
    }

    @NotNull
    /* renamed from: m */
    public static final SocialShareIcon m217352m(@NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        return new SocialShareIcon(icon.getDescription(), icon.getId(), icon.getToken(), icon.getSize(), icon.getTheme(), icon.getSpotLight(), icon.getTitle());
    }

    @NotNull
    /* renamed from: n */
    public static final SocialShareIcon m217353n(@NotNull UITertiaryButton.Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        Icon icon2 = icon.getIcon();
        return new SocialShareIcon(icon2.getDescription(), icon2.getId(), icon2.getToken(), icon2.getSize(), icon2.getTheme(), icon2.getSpotLight(), icon2.getTitle());
    }
}

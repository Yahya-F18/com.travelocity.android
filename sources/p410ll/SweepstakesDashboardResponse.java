package p410ll;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsSpannableText;
import ge.EgdsStandardBadge;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.hn0;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: SweepstakesDashboardResponse.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u0001:\u001e.5678$9:;!<\u001f=>?@0A&BC\u001d(+2DEFGHBI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001d\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b(\u00104¨\u0006I"}, m122960d2 = {"Lll/m2;", "Lma/m0;", "Lll/m2$i;", "clientSideAnalytics", "Lll/m2$o;", "headerSection", "Lll/m2$k;", "clientSideErrorDialog", "Lll/m2$z;", "serverSideErrorDialog", "Lll/m2$n;", "footerSection", "Lll/m2$f;", "bodySection", "Lll/m2$a0;", "signupPrompt", "<init>", "(Lll/m2$i;Lll/m2$o;Lll/m2$k;Lll/m2$z;Lll/m2$n;Lll/m2$f;Lll/m2$a0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lll/m2$i;", "b", "()Lll/m2$i;", "e", "Lll/m2$o;", "()Lll/m2$o;", PhoneLaunchActivity.TAG, "Lll/m2$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lll/m2$k;", "g", "Lll/m2$z;", "()Lll/m2$z;", "h", "Lll/m2$n;", "()Lll/m2$n;", "i", "Lll/m2$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lll/m2$f;", "j", "Lll/m2$a0;", "()Lll/m2$a0;", "o", "k", "z", "n", "a0", Defaults.ABLY_VERSION_PARAM, "r", "t", "p", "x", "m", "s", "b0", "y", "d0", "l", "q", "u", "w", "c0", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.m2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SweepstakesDashboardResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final HeaderSection headerSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideErrorDialog clientSideErrorDialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ServerSideErrorDialog serverSideErrorDialog;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FooterSection footerSection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final BodySection bodySection;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SignupPrompt signupPrompt;

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b&\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b \u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b#\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b(\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010+R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u0006/"}, m122960d2 = {"Lll/m2$a;", "", "Lll/m2$b0;", "standardBadge", "Lll/m2$c;", "actionButtonType", "", "heading", "description", "actionType", "campaignId", "triviaId", "shareText", "Lll/m2$y;", "rightNavIcon", "Lll/m2$d0;", "uiAction", "<init>", "(Lll/m2$b0;Lll/m2$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lll/m2$y;Lll/m2$d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lll/m2$b0;", "h", "()Lll/m2$b0;", "b", "Lll/m2$c;", "()Lll/m2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "d", PhoneLaunchActivity.TAG, "g", "i", "Lll/m2$y;", "()Lll/m2$y;", "j", "Lll/m2$d0;", "()Lll/m2$d0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final StandardBadge standardBadge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActionButtonType actionButtonType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String actionType;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String campaignId;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String triviaId;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String shareText;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final RightNavIcon rightNavIcon;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiAction uiAction;

        public Action1(StandardBadge standardBadge, ActionButtonType actionButtonType, String str, String str2, String str3, String str4, String str5, String str6, RightNavIcon rightNavIcon, @NotNull UiAction uiAction) {
            Intrinsics.checkNotNullParameter(uiAction, "uiAction");
            this.standardBadge = standardBadge;
            this.actionButtonType = actionButtonType;
            this.heading = str;
            this.description = str2;
            this.actionType = str3;
            this.campaignId = str4;
            this.triviaId = str5;
            this.shareText = str6;
            this.rightNavIcon = rightNavIcon;
            this.uiAction = uiAction;
        }

        /* renamed from: a, reason: from getter */
        public final ActionButtonType getActionButtonType() {
            return this.actionButtonType;
        }

        /* renamed from: b, reason: from getter */
        public final String getActionType() {
            return this.actionType;
        }

        /* renamed from: c, reason: from getter */
        public final String getCampaignId() {
            return this.campaignId;
        }

        /* renamed from: d, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: e, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.standardBadge, action1.standardBadge) && Intrinsics.m123810e(this.actionButtonType, action1.actionButtonType) && Intrinsics.m123810e(this.heading, action1.heading) && Intrinsics.m123810e(this.description, action1.description) && Intrinsics.m123810e(this.actionType, action1.actionType) && Intrinsics.m123810e(this.campaignId, action1.campaignId) && Intrinsics.m123810e(this.triviaId, action1.triviaId) && Intrinsics.m123810e(this.shareText, action1.shareText) && Intrinsics.m123810e(this.rightNavIcon, action1.rightNavIcon) && Intrinsics.m123810e(this.uiAction, action1.uiAction);
        }

        /* renamed from: f, reason: from getter */
        public final RightNavIcon getRightNavIcon() {
            return this.rightNavIcon;
        }

        /* renamed from: g, reason: from getter */
        public final String getShareText() {
            return this.shareText;
        }

        /* renamed from: h, reason: from getter */
        public final StandardBadge getStandardBadge() {
            return this.standardBadge;
        }

        public int hashCode() {
            StandardBadge standardBadge = this.standardBadge;
            int iHashCode = (standardBadge == null ? 0 : standardBadge.hashCode()) * 31;
            ActionButtonType actionButtonType = this.actionButtonType;
            int iHashCode2 = (iHashCode + (actionButtonType == null ? 0 : actionButtonType.hashCode())) * 31;
            String str = this.heading;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.actionType;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.campaignId;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.triviaId;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.shareText;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            RightNavIcon rightNavIcon = this.rightNavIcon;
            return ((iHashCode8 + (rightNavIcon != null ? rightNavIcon.hashCode() : 0)) * 31) + this.uiAction.hashCode();
        }

        /* renamed from: i, reason: from getter */
        public final String getTriviaId() {
            return this.triviaId;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final UiAction getUiAction() {
            return this.uiAction;
        }

        @NotNull
        public String toString() {
            return "Action1(standardBadge=" + this.standardBadge + ", actionButtonType=" + this.actionButtonType + ", heading=" + this.heading + ", description=" + this.description + ", actionType=" + this.actionType + ", campaignId=" + this.campaignId + ", triviaId=" + this.triviaId + ", shareText=" + this.shareText + ", rightNavIcon=" + this.rightNavIcon + ", uiAction=" + this.uiAction + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:¨\u0006;"}, m122960d2 = {"Lll/m2$a0;", "", "Lll/m2$d;", "backgroundImageUrl", "Lll/m2$g;", "checkbox", "Lll/m2$h;", "clientSideAnalytics", "Lll/m2$j;", "clientSideAnalyticsLogin", "Lll/m2$l;", "content", "Lll/m2$q;", "iconLogo", "Lll/m2$u;", "navigation", "Lll/m2$w;", "primaryButton", "Lll/m2$c0;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lll/m2$d;Lll/m2$g;Lll/m2$h;Lll/m2$j;Lll/m2$l;Lll/m2$q;Lll/m2$u;Lll/m2$w;Lll/m2$c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lll/m2$d;", "()Lll/m2$d;", "b", "Lll/m2$g;", "()Lll/m2$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lll/m2$h;", "()Lll/m2$h;", "d", "Lll/m2$j;", "()Lll/m2$j;", "e", "Lll/m2$l;", "()Lll/m2$l;", PhoneLaunchActivity.TAG, "Lll/m2$q;", "()Lll/m2$q;", "g", "Lll/m2$u;", "()Lll/m2$u;", "h", "Lll/m2$w;", "()Lll/m2$w;", "i", "Lll/m2$c0;", "()Lll/m2$c0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$a0, reason: from toString */
    public static final /* data */ class SignupPrompt {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final BackgroundImageUrl1 backgroundImageUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Checkbox checkbox;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics1 clientSideAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ClientSideAnalyticsLogin clientSideAnalyticsLogin;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Content1 content;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final IconLogo1 iconLogo;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Navigation1 navigation;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final PrimaryButton primaryButton;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final Summary summary;

        public SignupPrompt(BackgroundImageUrl1 backgroundImageUrl1, @NotNull Checkbox checkbox, @NotNull ClientSideAnalytics1 clientSideAnalytics, ClientSideAnalyticsLogin clientSideAnalyticsLogin, Content1 content1, IconLogo1 iconLogo1, Navigation1 navigation1, PrimaryButton primaryButton, Summary summary) {
            Intrinsics.checkNotNullParameter(checkbox, "checkbox");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.backgroundImageUrl = backgroundImageUrl1;
            this.checkbox = checkbox;
            this.clientSideAnalytics = clientSideAnalytics;
            this.clientSideAnalyticsLogin = clientSideAnalyticsLogin;
            this.content = content1;
            this.iconLogo = iconLogo1;
            this.navigation = navigation1;
            this.primaryButton = primaryButton;
            this.summary = summary;
        }

        /* renamed from: a, reason: from getter */
        public final BackgroundImageUrl1 getBackgroundImageUrl() {
            return this.backgroundImageUrl;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Checkbox getCheckbox() {
            return this.checkbox;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ClientSideAnalytics1 getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final ClientSideAnalyticsLogin getClientSideAnalyticsLogin() {
            return this.clientSideAnalyticsLogin;
        }

        /* renamed from: e, reason: from getter */
        public final Content1 getContent() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignupPrompt)) {
                return false;
            }
            SignupPrompt signupPrompt = (SignupPrompt) other;
            return Intrinsics.m123810e(this.backgroundImageUrl, signupPrompt.backgroundImageUrl) && Intrinsics.m123810e(this.checkbox, signupPrompt.checkbox) && Intrinsics.m123810e(this.clientSideAnalytics, signupPrompt.clientSideAnalytics) && Intrinsics.m123810e(this.clientSideAnalyticsLogin, signupPrompt.clientSideAnalyticsLogin) && Intrinsics.m123810e(this.content, signupPrompt.content) && Intrinsics.m123810e(this.iconLogo, signupPrompt.iconLogo) && Intrinsics.m123810e(this.navigation, signupPrompt.navigation) && Intrinsics.m123810e(this.primaryButton, signupPrompt.primaryButton) && Intrinsics.m123810e(this.summary, signupPrompt.summary);
        }

        /* renamed from: f, reason: from getter */
        public final IconLogo1 getIconLogo() {
            return this.iconLogo;
        }

        /* renamed from: g, reason: from getter */
        public final Navigation1 getNavigation() {
            return this.navigation;
        }

        /* renamed from: h, reason: from getter */
        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        public int hashCode() {
            BackgroundImageUrl1 backgroundImageUrl1 = this.backgroundImageUrl;
            int iHashCode = (((((backgroundImageUrl1 == null ? 0 : backgroundImageUrl1.hashCode()) * 31) + this.checkbox.hashCode()) * 31) + this.clientSideAnalytics.hashCode()) * 31;
            ClientSideAnalyticsLogin clientSideAnalyticsLogin = this.clientSideAnalyticsLogin;
            int iHashCode2 = (iHashCode + (clientSideAnalyticsLogin == null ? 0 : clientSideAnalyticsLogin.hashCode())) * 31;
            Content1 content1 = this.content;
            int iHashCode3 = (iHashCode2 + (content1 == null ? 0 : content1.hashCode())) * 31;
            IconLogo1 iconLogo1 = this.iconLogo;
            int iHashCode4 = (iHashCode3 + (iconLogo1 == null ? 0 : iconLogo1.hashCode())) * 31;
            Navigation1 navigation1 = this.navigation;
            int iHashCode5 = (iHashCode4 + (navigation1 == null ? 0 : navigation1.hashCode())) * 31;
            PrimaryButton primaryButton = this.primaryButton;
            int iHashCode6 = (iHashCode5 + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
            Summary summary = this.summary;
            return iHashCode6 + (summary != null ? summary.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        @NotNull
        public String toString() {
            return "SignupPrompt(backgroundImageUrl=" + this.backgroundImageUrl + ", checkbox=" + this.checkbox + ", clientSideAnalytics=" + this.clientSideAnalytics + ", clientSideAnalyticsLogin=" + this.clientSideAnalyticsLogin + ", content=" + this.content + ", iconLogo=" + this.iconLogo + ", navigation=" + this.navigation + ", primaryButton=" + this.primaryButton + ", summary=" + this.summary + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$b;", "", "", "__typename", "Lke/s3;", "uiLinkAction", "<init>", "(Ljava/lang/String;Lke/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s3;", "()Lke/s3;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction uiLinkAction;

        public Action(@NotNull String __typename, @NotNull UiLinkAction uiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            this.__typename = __typename;
            this.uiLinkAction = uiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.uiLinkAction, action.uiLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$b0;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$b0, reason: from toString */
    public static final /* data */ class StandardBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public StandardBadge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandardBadge)) {
                return false;
            }
            StandardBadge standardBadge = (StandardBadge) other;
            return Intrinsics.m123810e(this.__typename, standardBadge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, standardBadge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandardBadge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lll/m2$c;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "Lke/c4;", "uiSecondaryButton", "<init>", "(Ljava/lang/String;Lke/w3;Lke/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/w3;", "()Lke/w3;", "Lke/c4;", "()Lke/c4;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$c, reason: from toString */
    public static final /* data */ class ActionButtonType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UiSecondaryButton uiSecondaryButton;

        public ActionButtonType(@NotNull String __typename, UiPrimaryButton uiPrimaryButton, UiSecondaryButton uiSecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
            this.uiSecondaryButton = uiSecondaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
        }

        /* renamed from: b, reason: from getter */
        public final UiSecondaryButton getUiSecondaryButton() {
            return this.uiSecondaryButton;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionButtonType)) {
                return false;
            }
            ActionButtonType actionButtonType = (ActionButtonType) other;
            return Intrinsics.m123810e(this.__typename, actionButtonType.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, actionButtonType.uiPrimaryButton) && Intrinsics.m123810e(this.uiSecondaryButton, actionButtonType.uiSecondaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            int iHashCode2 = (iHashCode + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode())) * 31;
            UiSecondaryButton uiSecondaryButton = this.uiSecondaryButton;
            return iHashCode2 + (uiSecondaryButton != null ? uiSecondaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActionButtonType(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ", uiSecondaryButton=" + this.uiSecondaryButton + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$c0;", "", "", "__typename", "Lll/n;", "appGrowthSummary", "<init>", "(Ljava/lang/String;Lll/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/n;", "()Lll/n;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$c0, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthSummary appGrowthSummary;

        public Summary(@NotNull String __typename, @NotNull AppGrowthSummary appGrowthSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthSummary, "appGrowthSummary");
            this.__typename = __typename;
            this.appGrowthSummary = appGrowthSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthSummary getAppGrowthSummary() {
            return this.appGrowthSummary;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.__typename, summary.__typename) && Intrinsics.m123810e(this.appGrowthSummary, summary.appGrowthSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(__typename=" + this.__typename + ", appGrowthSummary=" + this.appGrowthSummary + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$d;", "", "", "__typename", "Lll/f;", "appGrowthImageFragment", "<init>", "(Ljava/lang/String;Lll/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f;", "()Lll/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$d, reason: from toString */
    public static final /* data */ class BackgroundImageUrl1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthImageFragment appGrowthImageFragment;

        public BackgroundImageUrl1(@NotNull String __typename, @NotNull AppGrowthImageFragment appGrowthImageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthImageFragment, "appGrowthImageFragment");
            this.__typename = __typename;
            this.appGrowthImageFragment = appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthImageFragment getAppGrowthImageFragment() {
            return this.appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackgroundImageUrl1)) {
                return false;
            }
            BackgroundImageUrl1 backgroundImageUrl1 = (BackgroundImageUrl1) other;
            return Intrinsics.m123810e(this.__typename, backgroundImageUrl1.__typename) && Intrinsics.m123810e(this.appGrowthImageFragment, backgroundImageUrl1.appGrowthImageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthImageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackgroundImageUrl1(__typename=" + this.__typename + ", appGrowthImageFragment=" + this.appGrowthImageFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$d0;", "", "", "__typename", "Lll/t;", "appGrowthUIAction", "<init>", "(Ljava/lang/String;Lll/t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/t;", "()Lll/t;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$d0, reason: from toString */
    public static final /* data */ class UiAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthUIAction appGrowthUIAction;

        public UiAction(@NotNull String __typename, @NotNull AppGrowthUIAction appGrowthUIAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthUIAction, "appGrowthUIAction");
            this.__typename = __typename;
            this.appGrowthUIAction = appGrowthUIAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthUIAction getAppGrowthUIAction() {
            return this.appGrowthUIAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiAction)) {
                return false;
            }
            UiAction uiAction = (UiAction) other;
            return Intrinsics.m123810e(this.__typename, uiAction.__typename) && Intrinsics.m123810e(this.appGrowthUIAction, uiAction.appGrowthUIAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthUIAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "UiAction(__typename=" + this.__typename + ", appGrowthUIAction=" + this.appGrowthUIAction + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$e;", "", "", "__typename", "Lll/f;", "appGrowthImageFragment", "<init>", "(Ljava/lang/String;Lll/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f;", "()Lll/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$e, reason: from toString */
    public static final /* data */ class BackgroundImageUrl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthImageFragment appGrowthImageFragment;

        public BackgroundImageUrl(@NotNull String __typename, @NotNull AppGrowthImageFragment appGrowthImageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthImageFragment, "appGrowthImageFragment");
            this.__typename = __typename;
            this.appGrowthImageFragment = appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthImageFragment getAppGrowthImageFragment() {
            return this.appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackgroundImageUrl)) {
                return false;
            }
            BackgroundImageUrl backgroundImageUrl = (BackgroundImageUrl) other;
            return Intrinsics.m123810e(this.__typename, backgroundImageUrl.__typename) && Intrinsics.m123810e(this.appGrowthImageFragment, backgroundImageUrl.appGrowthImageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthImageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackgroundImageUrl(__typename=" + this.__typename + ", appGrowthImageFragment=" + this.appGrowthImageFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lll/m2$f;", "", "", "heading", "description", "", "Lll/m2$a;", "actions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$f, reason: from toString */
    public static final /* data */ class BodySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Action1> actions;

        public BodySection(String str, String str2, List<Action1> list) {
            this.heading = str;
            this.description = str2;
            this.actions = list;
        }

        /* renamed from: a */
        public final List<Action1> m139303a() {
            return this.actions;
        }

        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BodySection)) {
                return false;
            }
            BodySection bodySection = (BodySection) other;
            return Intrinsics.m123810e(this.heading, bodySection.heading) && Intrinsics.m123810e(this.description, bodySection.description) && Intrinsics.m123810e(this.actions, bodySection.actions);
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<Action1> list = this.actions;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BodySection(heading=" + this.heading + ", description=" + this.description + ", actions=" + this.actions + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$g;", "", "", "__typename", "Lll/h2;", "sweepstakesCheckBox", "<init>", "(Ljava/lang/String;Lll/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/h2;", "()Lll/h2;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$g, reason: from toString */
    public static final /* data */ class Checkbox {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SweepstakesCheckBox sweepstakesCheckBox;

        public Checkbox(@NotNull String __typename, SweepstakesCheckBox sweepstakesCheckBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.sweepstakesCheckBox = sweepstakesCheckBox;
        }

        /* renamed from: a, reason: from getter */
        public final SweepstakesCheckBox getSweepstakesCheckBox() {
            return this.sweepstakesCheckBox;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Checkbox)) {
                return false;
            }
            Checkbox checkbox = (Checkbox) other;
            return Intrinsics.m123810e(this.__typename, checkbox.__typename) && Intrinsics.m123810e(this.sweepstakesCheckBox, checkbox.sweepstakesCheckBox);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SweepstakesCheckBox sweepstakesCheckBox = this.sweepstakesCheckBox;
            return iHashCode + (sweepstakesCheckBox == null ? 0 : sweepstakesCheckBox.hashCode());
        }

        @NotNull
        public String toString() {
            return "Checkbox(__typename=" + this.__typename + ", sweepstakesCheckBox=" + this.sweepstakesCheckBox + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$h;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$h, reason: from toString */
    public static final /* data */ class ClientSideAnalytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics1(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideAnalytics1)) {
                return false;
            }
            ClientSideAnalytics1 clientSideAnalytics1 = (ClientSideAnalytics1) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics1.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics1.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics1(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$i;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$i, reason: from toString */
    public static final /* data */ class ClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$j;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$j, reason: from toString */
    public static final /* data */ class ClientSideAnalyticsLogin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalyticsLogin(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideAnalyticsLogin)) {
                return false;
            }
            ClientSideAnalyticsLogin clientSideAnalyticsLogin = (ClientSideAnalyticsLogin) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalyticsLogin.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalyticsLogin.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalyticsLogin(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$k;", "", "", "__typename", "Lll/w1;", "errorDialog", "<init>", "(Ljava/lang/String;Lll/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/w1;", "()Lll/w1;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$k, reason: from toString */
    public static final /* data */ class ClientSideErrorDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorDialog errorDialog;

        public ClientSideErrorDialog(@NotNull String __typename, @NotNull ErrorDialog errorDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorDialog, "errorDialog");
            this.__typename = __typename;
            this.errorDialog = errorDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorDialog getErrorDialog() {
            return this.errorDialog;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideErrorDialog)) {
                return false;
            }
            ClientSideErrorDialog clientSideErrorDialog = (ClientSideErrorDialog) other;
            return Intrinsics.m123810e(this.__typename, clientSideErrorDialog.__typename) && Intrinsics.m123810e(this.errorDialog, clientSideErrorDialog.errorDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.errorDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideErrorDialog(__typename=" + this.__typename + ", errorDialog=" + this.errorDialog + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$l;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$l, reason: from toString */
    public static final /* data */ class Content1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public Content1(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content1)) {
                return false;
            }
            Content1 content1 = (Content1) other;
            return Intrinsics.m123810e(this.__typename, content1.__typename) && Intrinsics.m123810e(this.egdsSpannableText, content1.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content1(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lll/m2$m;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lll/m2$s;", "inlineContent", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$m, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InlineContent> inlineContent;

        public Content(@NotNull String text, @NotNull List<InlineContent> inlineContent) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
            this.text = text;
            this.inlineContent = inlineContent;
        }

        @NotNull
        /* renamed from: a */
        public final List<InlineContent> m139318a() {
            return this.inlineContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.text, content.text) && Intrinsics.m123810e(this.inlineContent, content.inlineContent);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.inlineContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(text=" + this.text + ", inlineContent=" + this.inlineContent + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lll/m2$n;", "", "Lll/m2$m;", "content", "<init>", "(Lll/m2$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lll/m2$m;", "()Lll/m2$m;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$n, reason: from toString */
    public static final /* data */ class FooterSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        public FooterSection(@NotNull Content content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FooterSection) && Intrinsics.m123810e(this.content, ((FooterSection) other).content);
        }

        public int hashCode() {
            return this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterSection(content=" + this.content + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b#\u0010\u0013R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-¨\u0006."}, m122960d2 = {"Lll/m2$o;", "", "Lll/m2$v;", "navigation", "Lll/m2$r;", "iconLogo", "Lll/m2$e;", "backgroundImageUrl", "", "name", "heading", "Lll/m2$t;", "link", "date", "Lll/m2$x;", "progressBar", "<init>", "(Lll/m2$v;Lll/m2$r;Lll/m2$e;Ljava/lang/String;Ljava/lang/String;Lll/m2$t;Ljava/lang/String;Lll/m2$x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lll/m2$v;", "g", "()Lll/m2$v;", "b", "Lll/m2$r;", "d", "()Lll/m2$r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lll/m2$e;", "()Lll/m2$e;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lll/m2$t;", "()Lll/m2$t;", "h", "Lll/m2$x;", "()Lll/m2$x;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$o, reason: from toString */
    public static final /* data */ class HeaderSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Navigation navigation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IconLogo iconLogo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final BackgroundImageUrl backgroundImageUrl;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Link link;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String date;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final ProgressBar progressBar;

        public HeaderSection(Navigation navigation, IconLogo iconLogo, BackgroundImageUrl backgroundImageUrl, String str, String str2, Link link, String str3, ProgressBar progressBar) {
            this.navigation = navigation;
            this.iconLogo = iconLogo;
            this.backgroundImageUrl = backgroundImageUrl;
            this.name = str;
            this.heading = str2;
            this.link = link;
            this.date = str3;
            this.progressBar = progressBar;
        }

        /* renamed from: a, reason: from getter */
        public final BackgroundImageUrl getBackgroundImageUrl() {
            return this.backgroundImageUrl;
        }

        /* renamed from: b, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: d, reason: from getter */
        public final IconLogo getIconLogo() {
            return this.iconLogo;
        }

        /* renamed from: e, reason: from getter */
        public final Link getLink() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderSection)) {
                return false;
            }
            HeaderSection headerSection = (HeaderSection) other;
            return Intrinsics.m123810e(this.navigation, headerSection.navigation) && Intrinsics.m123810e(this.iconLogo, headerSection.iconLogo) && Intrinsics.m123810e(this.backgroundImageUrl, headerSection.backgroundImageUrl) && Intrinsics.m123810e(this.name, headerSection.name) && Intrinsics.m123810e(this.heading, headerSection.heading) && Intrinsics.m123810e(this.link, headerSection.link) && Intrinsics.m123810e(this.date, headerSection.date) && Intrinsics.m123810e(this.progressBar, headerSection.progressBar);
        }

        /* renamed from: f, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: g, reason: from getter */
        public final Navigation getNavigation() {
            return this.navigation;
        }

        /* renamed from: h, reason: from getter */
        public final ProgressBar getProgressBar() {
            return this.progressBar;
        }

        public int hashCode() {
            Navigation navigation = this.navigation;
            int iHashCode = (navigation == null ? 0 : navigation.hashCode()) * 31;
            IconLogo iconLogo = this.iconLogo;
            int iHashCode2 = (iHashCode + (iconLogo == null ? 0 : iconLogo.hashCode())) * 31;
            BackgroundImageUrl backgroundImageUrl = this.backgroundImageUrl;
            int iHashCode3 = (iHashCode2 + (backgroundImageUrl == null ? 0 : backgroundImageUrl.hashCode())) * 31;
            String str = this.name;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.heading;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Link link = this.link;
            int iHashCode6 = (iHashCode5 + (link == null ? 0 : link.hashCode())) * 31;
            String str3 = this.date;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            ProgressBar progressBar = this.progressBar;
            return iHashCode7 + (progressBar != null ? progressBar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HeaderSection(navigation=" + this.navigation + ", iconLogo=" + this.iconLogo + ", backgroundImageUrl=" + this.backgroundImageUrl + ", name=" + this.name + ", heading=" + this.heading + ", link=" + this.link + ", date=" + this.date + ", progressBar=" + this.progressBar + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$p;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$p, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$q;", "", "", "__typename", "Lll/f;", "appGrowthImageFragment", "<init>", "(Ljava/lang/String;Lll/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f;", "()Lll/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$q, reason: from toString */
    public static final /* data */ class IconLogo1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthImageFragment appGrowthImageFragment;

        public IconLogo1(@NotNull String __typename, @NotNull AppGrowthImageFragment appGrowthImageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthImageFragment, "appGrowthImageFragment");
            this.__typename = __typename;
            this.appGrowthImageFragment = appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthImageFragment getAppGrowthImageFragment() {
            return this.appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IconLogo1)) {
                return false;
            }
            IconLogo1 iconLogo1 = (IconLogo1) other;
            return Intrinsics.m123810e(this.__typename, iconLogo1.__typename) && Intrinsics.m123810e(this.appGrowthImageFragment, iconLogo1.appGrowthImageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthImageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "IconLogo1(__typename=" + this.__typename + ", appGrowthImageFragment=" + this.appGrowthImageFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$r;", "", "", "__typename", "Lll/f;", "appGrowthImageFragment", "<init>", "(Ljava/lang/String;Lll/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f;", "()Lll/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$r, reason: from toString */
    public static final /* data */ class IconLogo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthImageFragment appGrowthImageFragment;

        public IconLogo(@NotNull String __typename, @NotNull AppGrowthImageFragment appGrowthImageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthImageFragment, "appGrowthImageFragment");
            this.__typename = __typename;
            this.appGrowthImageFragment = appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthImageFragment getAppGrowthImageFragment() {
            return this.appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IconLogo)) {
                return false;
            }
            IconLogo iconLogo = (IconLogo) other;
            return Intrinsics.m123810e(this.__typename, iconLogo.__typename) && Intrinsics.m123810e(this.appGrowthImageFragment, iconLogo.appGrowthImageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthImageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "IconLogo(__typename=" + this.__typename + ", appGrowthImageFragment=" + this.appGrowthImageFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lll/m2$s;", "", "", "__typename", "Lll/s0;", "eGDSPlainText", "Lll/n0;", "eGDSInlineLink", "<init>", "(Ljava/lang/String;Lll/s0;Lll/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lll/s0;", "()Lll/s0;", "Lll/n0;", "()Lll/n0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$s, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSPlainText eGDSPlainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EGDSInlineLink eGDSInlineLink;

        public InlineContent(@NotNull String __typename, EGDSPlainText eGDSPlainText, EGDSInlineLink eGDSInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSPlainText = eGDSPlainText;
            this.eGDSInlineLink = eGDSInlineLink;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSInlineLink getEGDSInlineLink() {
            return this.eGDSInlineLink;
        }

        /* renamed from: b, reason: from getter */
        public final EGDSPlainText getEGDSPlainText() {
            return this.eGDSPlainText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.eGDSPlainText, inlineContent.eGDSPlainText) && Intrinsics.m123810e(this.eGDSInlineLink, inlineContent.eGDSInlineLink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSPlainText eGDSPlainText = this.eGDSPlainText;
            int iHashCode2 = (iHashCode + (eGDSPlainText == null ? 0 : eGDSPlainText.hashCode())) * 31;
            EGDSInlineLink eGDSInlineLink = this.eGDSInlineLink;
            return iHashCode2 + (eGDSInlineLink != null ? eGDSInlineLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", eGDSPlainText=" + this.eGDSPlainText + ", eGDSInlineLink=" + this.eGDSInlineLink + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b&\u0010\u0010¨\u0006'"}, m122960d2 = {"Lll/m2$t;", "", "Lll/m2$b;", "action", "", "egdsElementId", "Lmd0/vm0;", "iconPosition", "Lll/m2$p;", IconElement.JSON_PROPERTY_ICON, "Lmd0/hn0;", "size", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lll/m2$b;Ljava/lang/String;Lmd0/vm0;Lll/m2$p;Lmd0/hn0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lll/m2$b;", "()Lll/m2$b;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vm0;", "d", "()Lmd0/vm0;", "Lll/m2$p;", "()Lll/m2$p;", "e", "Lmd0/hn0;", "()Lmd0/hn0;", PhoneLaunchActivity.TAG, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$t, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final vm0 iconPosition;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final hn0 size;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Link(@NotNull Action action, String str, vm0 vm0Var, Icon icon, @NotNull hn0 size, @NotNull String text) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(text, "text");
            this.action = action;
            this.egdsElementId = str;
            this.iconPosition = vm0Var;
            this.icon = icon;
            this.size = size;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        /* renamed from: c, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: d, reason: from getter */
        public final vm0 getIconPosition() {
            return this.iconPosition;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final hn0 getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.action, link.action) && Intrinsics.m123810e(this.egdsElementId, link.egdsElementId) && this.iconPosition == link.iconPosition && Intrinsics.m123810e(this.icon, link.icon) && this.size == link.size && Intrinsics.m123810e(this.text, link.text);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            String str = this.egdsElementId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            vm0 vm0Var = this.iconPosition;
            int iHashCode3 = (iHashCode2 + (vm0Var == null ? 0 : vm0Var.hashCode())) * 31;
            Icon icon = this.icon;
            return ((((iHashCode3 + (icon != null ? icon.hashCode() : 0)) * 31) + this.size.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(action=" + this.action + ", egdsElementId=" + this.egdsElementId + ", iconPosition=" + this.iconPosition + ", icon=" + this.icon + ", size=" + this.size + ", text=" + this.text + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$u;", "", "", "__typename", "Lll/j;", "appGrowthNavigationFragment", "<init>", "(Ljava/lang/String;Lll/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/j;", "()Lll/j;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$u, reason: from toString */
    public static final /* data */ class Navigation1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthNavigationFragment appGrowthNavigationFragment;

        public Navigation1(@NotNull String __typename, @NotNull AppGrowthNavigationFragment appGrowthNavigationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthNavigationFragment, "appGrowthNavigationFragment");
            this.__typename = __typename;
            this.appGrowthNavigationFragment = appGrowthNavigationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthNavigationFragment getAppGrowthNavigationFragment() {
            return this.appGrowthNavigationFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigation1)) {
                return false;
            }
            Navigation1 navigation1 = (Navigation1) other;
            return Intrinsics.m123810e(this.__typename, navigation1.__typename) && Intrinsics.m123810e(this.appGrowthNavigationFragment, navigation1.appGrowthNavigationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthNavigationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Navigation1(__typename=" + this.__typename + ", appGrowthNavigationFragment=" + this.appGrowthNavigationFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$v;", "", "", "__typename", "Lll/j;", "appGrowthNavigationFragment", "<init>", "(Ljava/lang/String;Lll/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/j;", "()Lll/j;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$v, reason: from toString */
    public static final /* data */ class Navigation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthNavigationFragment appGrowthNavigationFragment;

        public Navigation(@NotNull String __typename, @NotNull AppGrowthNavigationFragment appGrowthNavigationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthNavigationFragment, "appGrowthNavigationFragment");
            this.__typename = __typename;
            this.appGrowthNavigationFragment = appGrowthNavigationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthNavigationFragment getAppGrowthNavigationFragment() {
            return this.appGrowthNavigationFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigation)) {
                return false;
            }
            Navigation navigation = (Navigation) other;
            return Intrinsics.m123810e(this.__typename, navigation.__typename) && Intrinsics.m123810e(this.appGrowthNavigationFragment, navigation.appGrowthNavigationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthNavigationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Navigation(__typename=" + this.__typename + ", appGrowthNavigationFragment=" + this.appGrowthNavigationFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$w;", "", "", "__typename", "Lll/a;", "appGrowthButton", "<init>", "(Ljava/lang/String;Lll/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/a;", "()Lll/a;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$w, reason: from toString */
    public static final /* data */ class PrimaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthButton appGrowthButton;

        public PrimaryButton(@NotNull String __typename, @NotNull AppGrowthButton appGrowthButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthButton, "appGrowthButton");
            this.__typename = __typename;
            this.appGrowthButton = appGrowthButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthButton getAppGrowthButton() {
            return this.appGrowthButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.m123810e(this.__typename, primaryButton.__typename) && Intrinsics.m123810e(this.appGrowthButton, primaryButton.appGrowthButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(__typename=" + this.__typename + ", appGrowthButton=" + this.appGrowthButton + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$x;", "", "", "__typename", "Lll/f2;", "progressBarFragment", "<init>", "(Ljava/lang/String;Lll/f2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f2;", "()Lll/f2;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$x, reason: from toString */
    public static final /* data */ class ProgressBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProgressBarFragment progressBarFragment;

        public ProgressBar(@NotNull String __typename, @NotNull ProgressBarFragment progressBarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(progressBarFragment, "progressBarFragment");
            this.__typename = __typename;
            this.progressBarFragment = progressBarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProgressBarFragment getProgressBarFragment() {
            return this.progressBarFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProgressBar)) {
                return false;
            }
            ProgressBar progressBar = (ProgressBar) other;
            return Intrinsics.m123810e(this.__typename, progressBar.__typename) && Intrinsics.m123810e(this.progressBarFragment, progressBar.progressBarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.progressBarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProgressBar(__typename=" + this.__typename + ", progressBarFragment=" + this.progressBarFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$y;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$y, reason: from toString */
    public static final /* data */ class RightNavIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public RightNavIcon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightNavIcon)) {
                return false;
            }
            RightNavIcon rightNavIcon = (RightNavIcon) other;
            return Intrinsics.m123810e(this.__typename, rightNavIcon.__typename) && Intrinsics.m123810e(this.iconFragment, rightNavIcon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightNavIcon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: SweepstakesDashboardResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/m2$z;", "", "", "__typename", "Lll/w1;", "errorDialog", "<init>", "(Ljava/lang/String;Lll/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/w1;", "()Lll/w1;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.m2$z, reason: from toString */
    public static final /* data */ class ServerSideErrorDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorDialog errorDialog;

        public ServerSideErrorDialog(@NotNull String __typename, @NotNull ErrorDialog errorDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorDialog, "errorDialog");
            this.__typename = __typename;
            this.errorDialog = errorDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorDialog getErrorDialog() {
            return this.errorDialog;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerSideErrorDialog)) {
                return false;
            }
            ServerSideErrorDialog serverSideErrorDialog = (ServerSideErrorDialog) other;
            return Intrinsics.m123810e(this.__typename, serverSideErrorDialog.__typename) && Intrinsics.m123810e(this.errorDialog, serverSideErrorDialog.errorDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.errorDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSideErrorDialog(__typename=" + this.__typename + ", errorDialog=" + this.errorDialog + ")";
        }
    }

    public SweepstakesDashboardResponse(@NotNull ClientSideAnalytics clientSideAnalytics, HeaderSection headerSection, @NotNull ClientSideErrorDialog clientSideErrorDialog, ServerSideErrorDialog serverSideErrorDialog, FooterSection footerSection, BodySection bodySection, SignupPrompt signupPrompt) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
        Intrinsics.checkNotNullParameter(clientSideErrorDialog, "clientSideErrorDialog");
        this.clientSideAnalytics = clientSideAnalytics;
        this.headerSection = headerSection;
        this.clientSideErrorDialog = clientSideErrorDialog;
        this.serverSideErrorDialog = serverSideErrorDialog;
        this.footerSection = footerSection;
        this.bodySection = bodySection;
        this.signupPrompt = signupPrompt;
    }

    /* renamed from: a, reason: from getter */
    public final BodySection getBodySection() {
        return this.bodySection;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientSideErrorDialog getClientSideErrorDialog() {
        return this.clientSideErrorDialog;
    }

    /* renamed from: d, reason: from getter */
    public final FooterSection getFooterSection() {
        return this.footerSection;
    }

    /* renamed from: e, reason: from getter */
    public final HeaderSection getHeaderSection() {
        return this.headerSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesDashboardResponse)) {
            return false;
        }
        SweepstakesDashboardResponse sweepstakesDashboardResponse = (SweepstakesDashboardResponse) other;
        return Intrinsics.m123810e(this.clientSideAnalytics, sweepstakesDashboardResponse.clientSideAnalytics) && Intrinsics.m123810e(this.headerSection, sweepstakesDashboardResponse.headerSection) && Intrinsics.m123810e(this.clientSideErrorDialog, sweepstakesDashboardResponse.clientSideErrorDialog) && Intrinsics.m123810e(this.serverSideErrorDialog, sweepstakesDashboardResponse.serverSideErrorDialog) && Intrinsics.m123810e(this.footerSection, sweepstakesDashboardResponse.footerSection) && Intrinsics.m123810e(this.bodySection, sweepstakesDashboardResponse.bodySection) && Intrinsics.m123810e(this.signupPrompt, sweepstakesDashboardResponse.signupPrompt);
    }

    /* renamed from: f, reason: from getter */
    public final ServerSideErrorDialog getServerSideErrorDialog() {
        return this.serverSideErrorDialog;
    }

    /* renamed from: g, reason: from getter */
    public final SignupPrompt getSignupPrompt() {
        return this.signupPrompt;
    }

    public int hashCode() {
        int iHashCode = this.clientSideAnalytics.hashCode() * 31;
        HeaderSection headerSection = this.headerSection;
        int iHashCode2 = (((iHashCode + (headerSection == null ? 0 : headerSection.hashCode())) * 31) + this.clientSideErrorDialog.hashCode()) * 31;
        ServerSideErrorDialog serverSideErrorDialog = this.serverSideErrorDialog;
        int iHashCode3 = (iHashCode2 + (serverSideErrorDialog == null ? 0 : serverSideErrorDialog.hashCode())) * 31;
        FooterSection footerSection = this.footerSection;
        int iHashCode4 = (iHashCode3 + (footerSection == null ? 0 : footerSection.hashCode())) * 31;
        BodySection bodySection = this.bodySection;
        int iHashCode5 = (iHashCode4 + (bodySection == null ? 0 : bodySection.hashCode())) * 31;
        SignupPrompt signupPrompt = this.signupPrompt;
        return iHashCode5 + (signupPrompt != null ? signupPrompt.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SweepstakesDashboardResponse(clientSideAnalytics=" + this.clientSideAnalytics + ", headerSection=" + this.headerSection + ", clientSideErrorDialog=" + this.clientSideErrorDialog + ", serverSideErrorDialog=" + this.serverSideErrorDialog + ", footerSection=" + this.footerSection + ", bodySection=" + this.bodySection + ", signupPrompt=" + this.signupPrompt + ")";
    }
}

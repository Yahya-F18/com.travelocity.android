package p353jl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.sd2;
import md0.xy4;
import nl.C55390e;
import org.jetbrains.annotations.NotNull;
import p383kl.C40732s;
import p383kl.C40736u;
import p410ll.SweepstakesDashboardResponse;
import qa.InterfaceC62145g;

/* compiled from: SweepstakesUpdateMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Ljl/e;", "Lma/q0;", "Ljl/e$b;", "Lmd0/u40;", "context", "Lmd0/xy4;", "updateAction", "<init>", "(Lmd0/u40;Lmd0/xy4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/xy4;", "()Lmd0/xy4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl.e, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SweepstakesUpdateMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f142197d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final xy4 updateAction;

    /* compiled from: SweepstakesUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljl/e$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m110730a() {
            return "mutation SweepstakesUpdateMutation($context: ContextInput!, $updateAction: UpdateAction!) { sweepstakesUpdate(context: $context, updateAction: $updateAction) { __typename ...SweepstakesDashboardResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment AppGrowthNavigationFragment on AppGrowthNavigation { title toolbarIcon toolbarStyle icon { __typename ...iconFragment } accessibility clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment AppGrowthImageFragment on AppGrowthMediaItem { alt media { __typename ... on Image { description url } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment ProgressBarFragment on EGDSProgressBar { title progressDescription percent accessibilityLabel }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment ErrorDialog on AppGrowthDialog { closeAnalytics { referrerId } header { heading { accessibility egdsElementId text } subheading } details { listItems { text } } footer { buttons { __typename ...egdsButton } } }  fragment EGDSPlainText on EGDSPlainText { __typename accessibility text }  fragment EGDSInlineLink on EGDSInlineLink { action { analytics { __typename ...clientSideAnalytics } target resource { value } } size text }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment AppGrowthUIAction on AppGrowthUIAction { uiActionType campaignId actionId triviaId deeplink { __typename ...uiLinkAction } shareText clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment SweepstakesCheckBox on EGDSBasicCheckBox { __typename description egdsElementId enabled errorMessage label { text } name required state value checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment AppGrowthButton on AppGrowthButton { primary accessibility analytics { __typename ...clientSideAnalytics } action { __typename ...uiLinkAction } uiAction { __typename ...AppGrowthUIAction } style }  fragment AppGrowthSummary on AppGrowthSummary { heading description accessibility }  fragment SweepstakesDashboardResponse on SweepstakesDashboardQuery { clientSideAnalytics { __typename ...clientSideAnalytics } headerSection { navigation { __typename ...AppGrowthNavigationFragment } iconLogo { __typename ...AppGrowthImageFragment } backgroundImageUrl { __typename ...AppGrowthImageFragment } name heading link { action { __typename ...uiLinkAction } egdsElementId iconPosition icon { __typename ...iconFragment } size text } date progressBar { __typename ...ProgressBarFragment } } clientSideErrorDialog { __typename ...ErrorDialog } serverSideErrorDialog { __typename ...ErrorDialog } footerSection { content { text inlineContent { __typename ...EGDSPlainText ...EGDSInlineLink } } } bodySection { heading description actions { standardBadge { __typename ...egdsStandardBadge } actionButtonType { __typename ...uiPrimaryButton ...uiSecondaryButton } heading description actionType campaignId triviaId shareText rightNavIcon { __typename ...iconFragment } uiAction { __typename ...AppGrowthUIAction } } } signupPrompt { backgroundImageUrl { __typename ...AppGrowthImageFragment } checkbox { __typename ...SweepstakesCheckBox } clientSideAnalytics { __typename ...clientSideAnalytics } clientSideAnalyticsLogin { __typename ...clientSideAnalytics } content { __typename ...egdsSpannableText } iconLogo { __typename ...AppGrowthImageFragment } navigation { __typename ...AppGrowthNavigationFragment } primaryButton { __typename ...AppGrowthButton } summary { __typename ...AppGrowthSummary } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SweepstakesUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljl/e$b;", "Lma/q0$a;", "Ljl/e$c;", "sweepstakesUpdate", "<init>", "(Ljl/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljl/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljl/e$c;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.e$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SweepstakesUpdate sweepstakesUpdate;

        public Data(@NotNull SweepstakesUpdate sweepstakesUpdate) {
            Intrinsics.checkNotNullParameter(sweepstakesUpdate, "sweepstakesUpdate");
            this.sweepstakesUpdate = sweepstakesUpdate;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SweepstakesUpdate getSweepstakesUpdate() {
            return this.sweepstakesUpdate;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.sweepstakesUpdate, ((Data) other).sweepstakesUpdate);
        }

        public int hashCode() {
            return this.sweepstakesUpdate.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(sweepstakesUpdate=" + this.sweepstakesUpdate + ")";
        }
    }

    /* compiled from: SweepstakesUpdateMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/e$c;", "", "", "__typename", "Lll/m2;", "sweepstakesDashboardResponse", "<init>", "(Ljava/lang/String;Lll/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/m2;", "()Lll/m2;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.e$c, reason: from toString */
    public static final /* data */ class SweepstakesUpdate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SweepstakesDashboardResponse sweepstakesDashboardResponse;

        public SweepstakesUpdate(@NotNull String __typename, @NotNull SweepstakesDashboardResponse sweepstakesDashboardResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sweepstakesDashboardResponse, "sweepstakesDashboardResponse");
            this.__typename = __typename;
            this.sweepstakesDashboardResponse = sweepstakesDashboardResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SweepstakesDashboardResponse getSweepstakesDashboardResponse() {
            return this.sweepstakesDashboardResponse;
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
            if (!(other instanceof SweepstakesUpdate)) {
                return false;
            }
            SweepstakesUpdate sweepstakesUpdate = (SweepstakesUpdate) other;
            return Intrinsics.m123810e(this.__typename, sweepstakesUpdate.__typename) && Intrinsics.m123810e(this.sweepstakesDashboardResponse, sweepstakesUpdate.sweepstakesDashboardResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sweepstakesDashboardResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "SweepstakesUpdate(__typename=" + this.__typename + ", sweepstakesDashboardResponse=" + this.sweepstakesDashboardResponse + ")";
        }
    }

    public SweepstakesUpdateMutation(@NotNull ContextInput context, @NotNull xy4 updateAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        this.context = context;
        this.updateAction = updateAction;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40732s.f158446a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final xy4 getUpdateAction() {
        return this.updateAction;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m110730a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesUpdateMutation)) {
            return false;
        }
        SweepstakesUpdateMutation sweepstakesUpdateMutation = (SweepstakesUpdateMutation) other;
        return Intrinsics.m123810e(this.context, sweepstakesUpdateMutation.context) && this.updateAction == sweepstakesUpdateMutation.updateAction;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.updateAction.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ee559e7971a8e7d58bec4e6acb6764ca89f78740c9479256c99636357b307ef3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SweepstakesUpdateMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C55390e.f219302a.m172510a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40736u.f158458a.m122326a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SweepstakesUpdateMutation(context=" + this.context + ", updateAction=" + this.updateAction + ")";
    }
}

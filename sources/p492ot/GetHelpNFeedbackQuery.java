package p492ot;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p551qt.UniversalProfileHelpAndFeedbackFragment;
import pt.C60951e;
import pt.C60954h;
import qa.InterfaceC62145g;
import st.C69663b;

/* compiled from: GetHelpNFeedbackQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+1-(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b+\u00100¨\u00062"}, m122960d2 = {"Lot/b;", "Lma/y0;", "Lot/b$b;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lma/w0;", "Lmd0/nt4;", "universalProfileClientInfo", "<init>", "(Lmd0/u40;Lmd0/qu4;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qu4;", "Lma/w0;", "()Lma/w0;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class GetHelpNFeedbackQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f232132e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UniversalProfileClientInfoInput> universalProfileClientInfo;

    /* compiled from: GetHelpNFeedbackQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lot/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ot.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m182559a() {
            return "query GetHelpNFeedback($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput) { universalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { travelerInformation(universalProfileContext: $universalProfileContext) { __typename ...universalProfileHelpAndFeedbackFragment } } }  fragment universalProfileHeading on UniversalProfileHeading { description subtitle title }  fragment icon on Icon { id description size token theme title spotLight }  fragment profileStandardMessagingCard on EGDSStandardMessagingCard { heading message graphic { __typename ...icon } rightIcon { __typename ...icon } }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileRedirectAction on UniversalProfileRedirectAction { link: redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment universalProfileShowSheetActionFragment on UniversalProfileShowSheetAction { __typename analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment telURI on TelURI { phoneNumber }  fragment universalProfileCallPhoneNumberActionFragment on UniversalProfileCallPhoneNumberAction { __typename phone { __typename ...telURI } analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileBasicInformationSaveAction on UniversalProfileBasicInformationSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileAdditionalTravelerCreateAction on UniversalProfileAdditionalTravelerCreateAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileBasicInformationFormAction on UniversalProfileBasicInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileContactInformationFormAction on UniversalProfileContactInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutAction on UniversalProfileSignOutAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignInAction on UniversalProfileSignInAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutDialogLaunchAction on UniversalProfileSignOutDialogLaunchAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment universalProfileButton on UniversalProfileButton { action { __typename analytics { __typename ...universalProfileAnalyticEvent } ...universalProfileBasicInformationSaveAction ...universalProfileAdditionalTravelerCreateAction ...universalProfileBasicInformationFormAction ...universalProfileContactInformationFormAction ...universalProfileSignOutAction ...universalProfileSignInAction ...universalProfileRedirectAction ...universalProfileSignOutDialogLaunchAction } button { __typename ...egdsButton } }  fragment universalProfileImpressionAnalyticEvent on UniversalProfileImpressionAnalyticEvent { __typename eventName eventVersion payload }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment universalProfileSpannableText on EGDSSpannableText { text inlineContent { __typename ...egdsPlainTextFragment ...egdsStandardLink } }  fragment universalProfilePhoneLinkRowFragment on UniversalProfilePhoneLinkRow { __typename action { __typename ...universalProfileCallPhoneNumberActionFragment } leadingIcon { __typename ...icon } heading { __typename ...universalProfileSpannableText } }  fragment universalProfileCallLinksSheetFragment on UniversalProfileCallLinksSheet { __typename title cancelButton { __typename ...universalProfileButton } impression { __typename ...universalProfileImpressionAnalyticEvent } rows { __typename ...universalProfilePhoneLinkRowFragment } }  fragment universalProfileHelpAndFeedbackMessagingCardFragment on UniversalProfileHelpAndFeedbackMessagingCard { card { __typename ...profileStandardMessagingCard } type action { __typename ...universalProfileRedirectAction ...universalProfileShowSheetActionFragment ...universalProfileCallPhoneNumberActionFragment } sheet { __typename ...universalProfileCallLinksSheetFragment } }  fragment universalProfileVirtualAgentAction on UniversalProfileVirtualAgentAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment universalProfileVirtualAgentFragment on UniversalProfileVirtualAgentComponent { action { __typename ...universalProfileVirtualAgentAction } }  fragment universalProfileHelpAndFeedbackFragment on UniversalProfileHelpAndFeedbackComponent { heading { __typename ...universalProfileHeading } options { __typename ...universalProfileHelpAndFeedbackMessagingCardFragment } virtualAgentComponent { __typename ...universalProfileVirtualAgentFragment } analytics { __typename ...universalProfileImpressionAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: GetHelpNFeedbackQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lot/b$b;", "Lma/y0$a;", "Lot/b$d;", "universalProfile", "<init>", "(Lot/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lot/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lot/b$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ot.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfile universalProfile;

        public Data(@NotNull UniversalProfile universalProfile) {
            Intrinsics.checkNotNullParameter(universalProfile, "universalProfile");
            this.universalProfile = universalProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfile getUniversalProfile() {
            return this.universalProfile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.universalProfile, ((Data) other).universalProfile);
        }

        public int hashCode() {
            return this.universalProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(universalProfile=" + this.universalProfile + ")";
        }
    }

    /* compiled from: GetHelpNFeedbackQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lot/b$c;", "", "", "__typename", "Lqt/j;", "universalProfileHelpAndFeedbackFragment", "<init>", "(Ljava/lang/String;Lqt/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqt/j;", "()Lqt/j;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ot.b$c, reason: from toString */
    public static final /* data */ class TravelerInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragment;

        public TravelerInformation(@NotNull String __typename, UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileHelpAndFeedbackFragment = universalProfileHelpAndFeedbackFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileHelpAndFeedbackFragment getUniversalProfileHelpAndFeedbackFragment() {
            return this.universalProfileHelpAndFeedbackFragment;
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
            if (!(other instanceof TravelerInformation)) {
                return false;
            }
            TravelerInformation travelerInformation = (TravelerInformation) other;
            return Intrinsics.m123810e(this.__typename, travelerInformation.__typename) && Intrinsics.m123810e(this.universalProfileHelpAndFeedbackFragment, travelerInformation.universalProfileHelpAndFeedbackFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileHelpAndFeedbackFragment universalProfileHelpAndFeedbackFragment = this.universalProfileHelpAndFeedbackFragment;
            return iHashCode + (universalProfileHelpAndFeedbackFragment == null ? 0 : universalProfileHelpAndFeedbackFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "TravelerInformation(__typename=" + this.__typename + ", universalProfileHelpAndFeedbackFragment=" + this.universalProfileHelpAndFeedbackFragment + ")";
        }
    }

    /* compiled from: GetHelpNFeedbackQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lot/b$d;", "", "Lot/b$c;", "travelerInformation", "<init>", "(Lot/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lot/b$c;", "()Lot/b$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ot.b$d, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerInformation travelerInformation;

        public UniversalProfile(@NotNull TravelerInformation travelerInformation) {
            Intrinsics.checkNotNullParameter(travelerInformation, "travelerInformation");
            this.travelerInformation = travelerInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerInformation getTravelerInformation() {
            return this.travelerInformation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UniversalProfile) && Intrinsics.m123810e(this.travelerInformation, ((UniversalProfile) other).travelerInformation);
        }

        public int hashCode() {
            return this.travelerInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(travelerInformation=" + this.travelerInformation + ")";
        }
    }

    public GetHelpNFeedbackQuery(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull AbstractC46506w0<UniversalProfileClientInfoInput> universalProfileClientInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        this.context = context;
        this.universalProfileContext = universalProfileContext;
        this.universalProfileClientInfo = universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C60951e.f242576a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<UniversalProfileClientInfoInput> m182557b() {
        return this.universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m182559a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetHelpNFeedbackQuery)) {
            return false;
        }
        GetHelpNFeedbackQuery getHelpNFeedbackQuery = (GetHelpNFeedbackQuery) other;
        return Intrinsics.m123810e(this.context, getHelpNFeedbackQuery.context) && Intrinsics.m123810e(this.universalProfileContext, getHelpNFeedbackQuery.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, getHelpNFeedbackQuery.universalProfileClientInfo);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "9dcbff6c832c2510345b311db245d9cda6f2dfc86c5ab03989b473db707b6089";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "GetHelpNFeedback";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C69663b.f279179a.m217534a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C60954h.f242585a.m190385a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "GetHelpNFeedbackQuery(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ")";
    }
}

package p580rm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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
import p675vm.C78040h;
import qa.InterfaceC62145g;
import sm.C69310c0;
import sm.C69316f0;
import tm.UniversalProfileSignInComponent;
import tm.UniversalProfileTravelerInformation;

/* compiled from: UniversalProfileProfileBaseQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*0,'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lrm/h;", "Lma/y0;", "Lrm/h$b;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "<init>", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qu4;", "Lmd0/nt4;", "()Lmd0/nt4;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm.h, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileProfileBaseQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f263789e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfo;

    /* compiled from: UniversalProfileProfileBaseQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrm/h$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205993a() {
            return "query universalProfileProfileBaseQuery($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput!) { universalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { travelerInformation(universalProfileContext: $universalProfileContext) { __typename ...universalProfileTravelerInformation ...universalProfileSignInComponent } } }  fragment universalProfileHeading on UniversalProfileHeading { description subtitle title }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileBasicInformationSaveAction on UniversalProfileBasicInformationSaveAction { accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileAdditionalTravelerCreateAction on UniversalProfileAdditionalTravelerCreateAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileBasicInformationFormAction on UniversalProfileBasicInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileContactInformationFormAction on UniversalProfileContactInformationFormAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutAction on UniversalProfileSignOutAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignInAction on UniversalProfileSignInAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileRedirectAction on UniversalProfileRedirectAction { link: redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileSignOutDialogLaunchAction on UniversalProfileSignOutDialogLaunchAction { analytics { __typename ...universalProfileAnalyticEvent } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment universalProfileButton on UniversalProfileButton { action { __typename analytics { __typename ...universalProfileAnalyticEvent } ...universalProfileBasicInformationSaveAction ...universalProfileAdditionalTravelerCreateAction ...universalProfileBasicInformationFormAction ...universalProfileContactInformationFormAction ...universalProfileSignOutAction ...universalProfileSignInAction ...universalProfileRedirectAction ...universalProfileSignOutDialogLaunchAction } button { __typename ...egdsButton } }  fragment universalProfileAdditionalTravelerViewAction on UniversalProfileAdditionalTravelerViewAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment universalProfileUpdatePhoneAction on UniversalProfileUpdatePhoneAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment universalProfileStandardLink on UniversalProfileStandardLink { text disabled subtext action { __typename ...universalProfileAdditionalTravelerViewAction ...universalProfileRedirectAction ...universalProfileUpdatePhoneAction } }  fragment universalProfileDefaultAttribute on UniversalProfileDefaultAttribute { attribute value message updateAttribute { __typename ...universalProfileStandardLink } analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileInformation on UniversalProfileInformation { heading { __typename ...universalProfileHeading } edit { __typename ...universalProfileButton } information { __typename ...universalProfileDefaultAttribute } }  fragment profileStandardMessagingCard on EGDSStandardMessagingCard { heading message graphic { __typename ...icon } rightIcon { __typename ...icon } }  fragment universalProfileMoreDetailsMessagingCard on UniversalProfileMoreDetailsMessagingCard { type action { __typename ...universalProfileRedirectAction } card { __typename ...profileStandardMessagingCard } }  fragment universalProfileMoreDetails on UniversalProfileMoreDetails { heading { __typename ...universalProfileHeading } options { __typename ...universalProfileMoreDetailsMessagingCard } }  fragment egdsExpandoCard on EGDSExpandoCard { expanded expandedLabel collapsedLabel subtitle }  fragment universalProfileAdditionalTravelerContent on UniversalProfileAdditionalTravelerContent { travelers { __typename ...universalProfileStandardLink } addTravelerButton { __typename ...universalProfileButton } }  fragment universalProfileAdditionalTravelers on UniversalProfileAdditionalTravelers { container { __typename ...egdsExpandoCard } content { __typename ...universalProfileAdditionalTravelerContent } collapseAnalyticEvents { __typename ...universalProfileAnalyticEvent } expandAnalyticEvents { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileImpressionAnalyticEvent on UniversalProfileImpressionAnalyticEvent { __typename eventName eventVersion payload }  fragment universalProfileTravelerInformation on UniversalProfileTravelerInformation { heading { __typename ...universalProfileHeading } basicInformation { __typename ...universalProfileInformation } contactInformation { __typename ...universalProfileInformation } moreDetails { __typename ...universalProfileMoreDetails } additionalTravelers { __typename ...universalProfileAdditionalTravelers } analytics { __typename ...universalProfileImpressionAnalyticEvent } }  fragment profileIllustration on Illustration { description id url }  fragment universalProfileSignInComponent on UniversalProfileSignInComponent { signInButton { __typename ...universalProfileButton } illustration { dark { __typename ...profileIllustration } standard { __typename ...profileIllustration } } createAccountButton { __typename ...universalProfileButton } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UniversalProfileProfileBaseQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrm/h$b;", "Lma/y0$a;", "Lrm/h$d;", "universalProfile", "<init>", "(Lrm/h$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrm/h$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrm/h$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.h$b, reason: from toString */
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

    /* compiled from: UniversalProfileProfileBaseQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrm/h$c;", "", "", "__typename", "Ltm/zd;", "universalProfileTravelerInformation", "Ltm/ec;", "universalProfileSignInComponent", "<init>", "(Ljava/lang/String;Ltm/zd;Ltm/ec;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltm/zd;", "()Ltm/zd;", "Ltm/ec;", "()Ltm/ec;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.h$c, reason: from toString */
    public static final /* data */ class TravelerInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileTravelerInformation universalProfileTravelerInformation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileSignInComponent universalProfileSignInComponent;

        public TravelerInformation(@NotNull String __typename, UniversalProfileTravelerInformation universalProfileTravelerInformation, UniversalProfileSignInComponent universalProfileSignInComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileTravelerInformation = universalProfileTravelerInformation;
            this.universalProfileSignInComponent = universalProfileSignInComponent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileSignInComponent getUniversalProfileSignInComponent() {
            return this.universalProfileSignInComponent;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileTravelerInformation getUniversalProfileTravelerInformation() {
            return this.universalProfileTravelerInformation;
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
            if (!(other instanceof TravelerInformation)) {
                return false;
            }
            TravelerInformation travelerInformation = (TravelerInformation) other;
            return Intrinsics.m123810e(this.__typename, travelerInformation.__typename) && Intrinsics.m123810e(this.universalProfileTravelerInformation, travelerInformation.universalProfileTravelerInformation) && Intrinsics.m123810e(this.universalProfileSignInComponent, travelerInformation.universalProfileSignInComponent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileTravelerInformation universalProfileTravelerInformation = this.universalProfileTravelerInformation;
            int iHashCode2 = (iHashCode + (universalProfileTravelerInformation == null ? 0 : universalProfileTravelerInformation.hashCode())) * 31;
            UniversalProfileSignInComponent universalProfileSignInComponent = this.universalProfileSignInComponent;
            return iHashCode2 + (universalProfileSignInComponent != null ? universalProfileSignInComponent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TravelerInformation(__typename=" + this.__typename + ", universalProfileTravelerInformation=" + this.universalProfileTravelerInformation + ", universalProfileSignInComponent=" + this.universalProfileSignInComponent + ")";
        }
    }

    /* compiled from: UniversalProfileProfileBaseQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrm/h$d;", "", "Lrm/h$c;", "travelerInformation", "<init>", "(Lrm/h$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrm/h$c;", "()Lrm/h$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.h$d, reason: from toString */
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

    public UniversalProfileProfileBaseQuery(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull UniversalProfileClientInfoInput universalProfileClientInfo) {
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
        return C46463b.m146340d(C69310c0.f277774a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileClientInfoInput getUniversalProfileClientInfo() {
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
        return INSTANCE.m205993a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileProfileBaseQuery)) {
            return false;
        }
        UniversalProfileProfileBaseQuery universalProfileProfileBaseQuery = (UniversalProfileProfileBaseQuery) other;
        return Intrinsics.m123810e(this.context, universalProfileProfileBaseQuery.context) && Intrinsics.m123810e(this.universalProfileContext, universalProfileProfileBaseQuery.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, universalProfileProfileBaseQuery.universalProfileClientInfo);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c92d3342bd6a00c1d4af271ef58dcbc4dd01b20ae7e0dc129efcb5ab660b8e0a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "universalProfileProfileBaseQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C78040h.f319708a.m245226a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69316f0.f277790a.m216537a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileProfileBaseQuery(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ")";
    }
}

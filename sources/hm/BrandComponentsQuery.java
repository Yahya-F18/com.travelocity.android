package hm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import im.C34901a;
import im.C34904d;
import jm.UniversalProfileBrandComponentResponse;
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
import p411lm.C44345a;
import qa.InterfaceC62145g;

/* compiled from: BrandComponentsQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004*0,'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lhm/a;", "Lma/y0;", "Lhm/a$b;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "<init>", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qu4;", "Lmd0/nt4;", "()Lmd0/nt4;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hm.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BrandComponentsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f121764e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfo;

    /* compiled from: BrandComponentsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhm/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m95860a() {
            return "query brandComponents($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput!) { universalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { __typename travelerInformation(universalProfileContext: $universalProfileContext) { __typename ...universalProfileBrandComponentResponse } } }  fragment universalProfileHeading on UniversalProfileHeading { description subtitle title }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment communicationPreferencesAction on CommunicationPreferencesAction { __typename redirectUrl analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment communicationPreferencesMessagingCard on CommunicationPreferencesMessagingCard { __typename type card { __typename ...egdsStandardMessagingCard } commPrefsBrandExperienceType action { __typename ...communicationPreferencesAction } }  fragment communicationPreferencesOptionsComponent on CommunicationPreferencesOptionsComponent { __typename heading { __typename ...universalProfileHeading } options { __typename ...communicationPreferencesMessagingCard } }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileAdditionalTravelerViewAction on UniversalProfileAdditionalTravelerViewAction { redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileRedirectAction on UniversalProfileRedirectAction { link: redirectUrl analytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileUpdatePhoneAction on UniversalProfileUpdatePhoneAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment universalProfileStandardLink on UniversalProfileStandardLink { text disabled subtext action { __typename ...universalProfileAdditionalTravelerViewAction ...universalProfileRedirectAction ...universalProfileUpdatePhoneAction } }  fragment universalProfileCommunicationPreferencesManageEmailAction on UniversalProfileCommunicationPreferencesManageEmailAction { type url commPrefsBrandExperienceType }  fragment universalProfileStandardLinkManageEmail on UniversalProfileStandardLink { text disabled subtext action { __typename ...universalProfileCommunicationPreferencesManageEmailAction } }  fragment universalProfilePageViewAnalyticEvent on UniversalProfilePageViewAnalyticEvent { __typename eventName eventVersion payload }  fragment communicationPreferencesBrandComponent on CommunicationPreferencesBrandComponent { __typename title bookings { __typename ...communicationPreferencesOptionsComponent } shoppings { __typename ...communicationPreferencesOptionsComponent } commPrefsPrivacyStatement { __typename ...universalProfileStandardLink } manageEmailPreferences { __typename ...universalProfileStandardLinkManageEmail } messageBanner { __typename ...egdsStandardMessagingCard } analytics { __typename ...universalProfilePageViewAnalyticEvent } }  fragment universalProfileBrandComponentResponse on UniversalProfileCommunicationPreferences { __typename communicationBrandPreferences { __typename ...communicationPreferencesBrandComponent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: BrandComponentsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhm/a$b;", "Lma/y0$a;", "Lhm/a$d;", "universalProfile", "<init>", "(Lhm/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhm/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhm/a$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.a$b, reason: from toString */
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

    /* compiled from: BrandComponentsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhm/a$c;", "", "", "__typename", "Ljm/m0;", "universalProfileBrandComponentResponse", "<init>", "(Ljava/lang/String;Ljm/m0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm/m0;", "()Ljm/m0;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.a$c, reason: from toString */
    public static final /* data */ class TravelerInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileBrandComponentResponse universalProfileBrandComponentResponse;

        public TravelerInformation(@NotNull String __typename, UniversalProfileBrandComponentResponse universalProfileBrandComponentResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileBrandComponentResponse = universalProfileBrandComponentResponse;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileBrandComponentResponse getUniversalProfileBrandComponentResponse() {
            return this.universalProfileBrandComponentResponse;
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
            return Intrinsics.m123810e(this.__typename, travelerInformation.__typename) && Intrinsics.m123810e(this.universalProfileBrandComponentResponse, travelerInformation.universalProfileBrandComponentResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileBrandComponentResponse universalProfileBrandComponentResponse = this.universalProfileBrandComponentResponse;
            return iHashCode + (universalProfileBrandComponentResponse == null ? 0 : universalProfileBrandComponentResponse.hashCode());
        }

        @NotNull
        public String toString() {
            return "TravelerInformation(__typename=" + this.__typename + ", universalProfileBrandComponentResponse=" + this.universalProfileBrandComponentResponse + ")";
        }
    }

    /* compiled from: BrandComponentsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhm/a$d;", "", "", "__typename", "Lhm/a$c;", "travelerInformation", "<init>", "(Ljava/lang/String;Lhm/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhm/a$c;", "()Lhm/a$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.a$d, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerInformation travelerInformation;

        public UniversalProfile(@NotNull String __typename, @NotNull TravelerInformation travelerInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerInformation, "travelerInformation");
            this.__typename = __typename;
            this.travelerInformation = travelerInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerInformation getTravelerInformation() {
            return this.travelerInformation;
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
            if (!(other instanceof UniversalProfile)) {
                return false;
            }
            UniversalProfile universalProfile = (UniversalProfile) other;
            return Intrinsics.m123810e(this.__typename, universalProfile.__typename) && Intrinsics.m123810e(this.travelerInformation, universalProfile.travelerInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(__typename=" + this.__typename + ", travelerInformation=" + this.travelerInformation + ")";
        }
    }

    public BrandComponentsQuery(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull UniversalProfileClientInfoInput universalProfileClientInfo) {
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
        return C46463b.m146340d(C34901a.f133035a, false, 1, null);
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
        return INSTANCE.m95860a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandComponentsQuery)) {
            return false;
        }
        BrandComponentsQuery brandComponentsQuery = (BrandComponentsQuery) other;
        return Intrinsics.m123810e(this.context, brandComponentsQuery.context) && Intrinsics.m123810e(this.universalProfileContext, brandComponentsQuery.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, brandComponentsQuery.universalProfileClientInfo);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4c1251590ee52d4b9871b8df849b3264dbbf9647b5419ecfbd4d34aaf1287e5b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "brandComponents";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C44345a.f177887a.m139663a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C34904d.f133044a.m104402a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BrandComponentsQuery(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ")";
    }
}

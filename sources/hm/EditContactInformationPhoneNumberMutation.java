package hm;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import im.C34905e;
import im.C34908h;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfileSmsContactInformationRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p411lm.C44346b;
import qa.InterfaceC62145g;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileSuccessResponse;

/* compiled from: EditContactInformationPhoneNumberMutation.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,.0)B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b,\u00104¨\u00066"}, m122960d2 = {"Lhm/b;", "Lma/q0;", "Lhm/b$b;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/by4;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lmd0/by4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", "d", "()Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/nt4;", "()Lmd0/nt4;", "Lmd0/by4;", "()Lmd0/by4;", "e", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hm.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EditContactInformationPhoneNumberMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f121774f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileSmsContactInformationRequestInput request;

    /* compiled from: EditContactInformationPhoneNumberMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lhm/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m95870a() {
            return "mutation editContactInformationPhoneNumber($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput!, $request: UniversalProfileSmsContactInformationRequestInput!) { editUniversalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { __typename editContactInformationPhoneNumber(universalProfileContext: $universalProfileContext, request: $request) { __typename ...universalProfileSuccessResponse ...universalProfileErrorResponse } } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment egdsToast on EGDSToast { text }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileSuccessResponse on UniversalProfileSuccessResponse { analytics { __typename ...clickStreamEventFragment } message { toast { __typename ...egdsToast } } clickstreamAnalytics { __typename ...universalProfileAnalyticEvent } }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileErrorField on UniversalProfileErrorField { errorMessage universalProfileIdentifier }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment universalProfileErrorSummary on UniversalProfileErrorSummary { summary { __typename ...uiBanner } }  fragment universalProfileErrorResponse on UniversalProfileErrorResponse { analytics { __typename ...clickStreamEventFragment } accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } errorFields { __typename ...universalProfileErrorField } errorSummary { __typename ...universalProfileErrorSummary } clickstreamAnalytics { __typename ...universalProfileAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: EditContactInformationPhoneNumberMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lhm/b$b;", "Lma/q0$a;", "Lhm/b$d;", "editUniversalProfile", "<init>", "(Lhm/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhm/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lhm/b$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EditUniversalProfile editUniversalProfile;

        public Data(@NotNull EditUniversalProfile editUniversalProfile) {
            Intrinsics.checkNotNullParameter(editUniversalProfile, "editUniversalProfile");
            this.editUniversalProfile = editUniversalProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EditUniversalProfile getEditUniversalProfile() {
            return this.editUniversalProfile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.editUniversalProfile, ((Data) other).editUniversalProfile);
        }

        public int hashCode() {
            return this.editUniversalProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(editUniversalProfile=" + this.editUniversalProfile + ")";
        }
    }

    /* compiled from: EditContactInformationPhoneNumberMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhm/b$c;", "", "", "__typename", "Ltm/jd;", "universalProfileSuccessResponse", "Ltm/r7;", "universalProfileErrorResponse", "<init>", "(Ljava/lang/String;Ltm/jd;Ltm/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltm/jd;", "()Ltm/jd;", "Ltm/r7;", "()Ltm/r7;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.b$c, reason: from toString */
    public static final /* data */ class EditContactInformationPhoneNumber {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileSuccessResponse universalProfileSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileErrorResponse universalProfileErrorResponse;

        public EditContactInformationPhoneNumber(@NotNull String __typename, UniversalProfileSuccessResponse universalProfileSuccessResponse, UniversalProfileErrorResponse universalProfileErrorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileSuccessResponse = universalProfileSuccessResponse;
            this.universalProfileErrorResponse = universalProfileErrorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileErrorResponse getUniversalProfileErrorResponse() {
            return this.universalProfileErrorResponse;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileSuccessResponse getUniversalProfileSuccessResponse() {
            return this.universalProfileSuccessResponse;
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
            if (!(other instanceof EditContactInformationPhoneNumber)) {
                return false;
            }
            EditContactInformationPhoneNumber editContactInformationPhoneNumber = (EditContactInformationPhoneNumber) other;
            return Intrinsics.m123810e(this.__typename, editContactInformationPhoneNumber.__typename) && Intrinsics.m123810e(this.universalProfileSuccessResponse, editContactInformationPhoneNumber.universalProfileSuccessResponse) && Intrinsics.m123810e(this.universalProfileErrorResponse, editContactInformationPhoneNumber.universalProfileErrorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileSuccessResponse universalProfileSuccessResponse = this.universalProfileSuccessResponse;
            int iHashCode2 = (iHashCode + (universalProfileSuccessResponse == null ? 0 : universalProfileSuccessResponse.hashCode())) * 31;
            UniversalProfileErrorResponse universalProfileErrorResponse = this.universalProfileErrorResponse;
            return iHashCode2 + (universalProfileErrorResponse != null ? universalProfileErrorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EditContactInformationPhoneNumber(__typename=" + this.__typename + ", universalProfileSuccessResponse=" + this.universalProfileSuccessResponse + ", universalProfileErrorResponse=" + this.universalProfileErrorResponse + ")";
        }
    }

    /* compiled from: EditContactInformationPhoneNumberMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lhm/b$d;", "", "", "__typename", "Lhm/b$c;", "editContactInformationPhoneNumber", "<init>", "(Ljava/lang/String;Lhm/b$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lhm/b$c;", "()Lhm/b$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hm.b$d, reason: from toString */
    public static final /* data */ class EditUniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EditContactInformationPhoneNumber editContactInformationPhoneNumber;

        public EditUniversalProfile(@NotNull String __typename, @NotNull EditContactInformationPhoneNumber editContactInformationPhoneNumber) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(editContactInformationPhoneNumber, "editContactInformationPhoneNumber");
            this.__typename = __typename;
            this.editContactInformationPhoneNumber = editContactInformationPhoneNumber;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EditContactInformationPhoneNumber getEditContactInformationPhoneNumber() {
            return this.editContactInformationPhoneNumber;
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
            if (!(other instanceof EditUniversalProfile)) {
                return false;
            }
            EditUniversalProfile editUniversalProfile = (EditUniversalProfile) other;
            return Intrinsics.m123810e(this.__typename, editUniversalProfile.__typename) && Intrinsics.m123810e(this.editContactInformationPhoneNumber, editUniversalProfile.editContactInformationPhoneNumber);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.editContactInformationPhoneNumber.hashCode();
        }

        @NotNull
        public String toString() {
            return "EditUniversalProfile(__typename=" + this.__typename + ", editContactInformationPhoneNumber=" + this.editContactInformationPhoneNumber + ")";
        }
    }

    public EditContactInformationPhoneNumberMutation(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull UniversalProfileClientInfoInput universalProfileClientInfo, @NotNull UniversalProfileSmsContactInformationRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.universalProfileContext = universalProfileContext;
        this.universalProfileClientInfo = universalProfileClientInfo;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C34905e.f133045a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileSmsContactInformationRequestInput getRequest() {
        return this.request;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfileClientInfoInput getUniversalProfileClientInfo() {
        return this.universalProfileClientInfo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m95870a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditContactInformationPhoneNumberMutation)) {
            return false;
        }
        EditContactInformationPhoneNumberMutation editContactInformationPhoneNumberMutation = (EditContactInformationPhoneNumberMutation) other;
        return Intrinsics.m123810e(this.context, editContactInformationPhoneNumberMutation.context) && Intrinsics.m123810e(this.universalProfileContext, editContactInformationPhoneNumberMutation.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, editContactInformationPhoneNumberMutation.universalProfileClientInfo) && Intrinsics.m123810e(this.request, editContactInformationPhoneNumberMutation.request);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d0225307f0ad2dfede04a9aa7238aa336540bfa1126d8eb253eab7cc66207886";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "editContactInformationPhoneNumber";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C44346b.f177892a.m139664a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C34908h.f133054a.m104409a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "EditContactInformationPhoneNumberMutation(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ", request=" + this.request + ")";
    }
}

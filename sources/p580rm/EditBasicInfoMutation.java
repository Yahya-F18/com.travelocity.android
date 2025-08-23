package p580rm;

import com.expedia.cars.utils.ReqResponseLog;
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
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UniversalProfileBasicInformationRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p675vm.C78033a;
import qa.InterfaceC62145g;
import sm.C69305a;
import sm.C69311d;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileSuccessResponse;

/* compiled from: EditBasicInfoMutation.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-20*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b0\u00105¨\u00067"}, m122960d2 = {"Lrm/a;", "Lma/q0;", "Lrm/a$b;", "Lmd0/u40;", "context", "Lmd0/et4;", ReqResponseLog.KEY_REQUEST, "Lmd0/qu4;", "universalProfileContext", "Lma/w0;", "Lmd0/nt4;", "universalProfileClientInfo", "<init>", "(Lmd0/u40;Lmd0/et4;Lmd0/qu4;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/et4;", "()Lmd0/et4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/qu4;", "d", "()Lmd0/qu4;", "Lma/w0;", "()Lma/w0;", "e", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EditBasicInfoMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f263716f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileBasicInformationRequestInput request;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UniversalProfileClientInfoInput> universalProfileClientInfo;

    /* compiled from: EditBasicInfoMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrm/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205928a() {
            return "mutation editBasicInfo($context: ContextInput!, $request: UniversalProfileBasicInformationRequestInput!, $universalProfileContext: UniversalProfileContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput) { editUniversalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { editBasicInformation(request: $request, universalProfileContext: $universalProfileContext) { __typename ...universalProfileErrorResponse ...universalProfileSuccessResponse } } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment universalProfileAccountTakeOverWidget on UniversalProfileAccountTakeOverWidget { __typename ... on UniversalProfileAccountTakeOverCsrfWidget { content } }  fragment universalProfileErrorField on UniversalProfileErrorField { errorMessage universalProfileIdentifier }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment universalProfileErrorSummary on UniversalProfileErrorSummary { summary { __typename ...uiBanner } }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment universalProfileErrorResponse on UniversalProfileErrorResponse { analytics { __typename ...clickStreamEventFragment } accountTakeOverWidgets { __typename ...universalProfileAccountTakeOverWidget } errorFields { __typename ...universalProfileErrorField } errorSummary { __typename ...universalProfileErrorSummary } clickstreamAnalytics { __typename ...universalProfileAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment universalProfileSuccessResponse on UniversalProfileSuccessResponse { analytics { __typename ...clickStreamEventFragment } message { toast { __typename ...egdsToast } } clickstreamAnalytics { __typename ...universalProfileAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: EditBasicInfoMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrm/a$b;", "Lma/q0$a;", "Lrm/a$d;", "editUniversalProfile", "<init>", "(Lrm/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrm/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrm/a$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.a$b, reason: from toString */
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

    /* compiled from: EditBasicInfoMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrm/a$c;", "", "", "__typename", "Ltm/r7;", "universalProfileErrorResponse", "Ltm/jd;", "universalProfileSuccessResponse", "<init>", "(Ljava/lang/String;Ltm/r7;Ltm/jd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltm/r7;", "()Ltm/r7;", "Ltm/jd;", "()Ltm/jd;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.a$c, reason: from toString */
    public static final /* data */ class EditBasicInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileErrorResponse universalProfileErrorResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileSuccessResponse universalProfileSuccessResponse;

        public EditBasicInformation(@NotNull String __typename, UniversalProfileErrorResponse universalProfileErrorResponse, UniversalProfileSuccessResponse universalProfileSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileErrorResponse = universalProfileErrorResponse;
            this.universalProfileSuccessResponse = universalProfileSuccessResponse;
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
            if (!(other instanceof EditBasicInformation)) {
                return false;
            }
            EditBasicInformation editBasicInformation = (EditBasicInformation) other;
            return Intrinsics.m123810e(this.__typename, editBasicInformation.__typename) && Intrinsics.m123810e(this.universalProfileErrorResponse, editBasicInformation.universalProfileErrorResponse) && Intrinsics.m123810e(this.universalProfileSuccessResponse, editBasicInformation.universalProfileSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileErrorResponse universalProfileErrorResponse = this.universalProfileErrorResponse;
            int iHashCode2 = (iHashCode + (universalProfileErrorResponse == null ? 0 : universalProfileErrorResponse.hashCode())) * 31;
            UniversalProfileSuccessResponse universalProfileSuccessResponse = this.universalProfileSuccessResponse;
            return iHashCode2 + (universalProfileSuccessResponse != null ? universalProfileSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EditBasicInformation(__typename=" + this.__typename + ", universalProfileErrorResponse=" + this.universalProfileErrorResponse + ", universalProfileSuccessResponse=" + this.universalProfileSuccessResponse + ")";
        }
    }

    /* compiled from: EditBasicInfoMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrm/a$d;", "", "Lrm/a$c;", "editBasicInformation", "<init>", "(Lrm/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrm/a$c;", "()Lrm/a$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.a$d, reason: from toString */
    public static final /* data */ class EditUniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EditBasicInformation editBasicInformation;

        public EditUniversalProfile(@NotNull EditBasicInformation editBasicInformation) {
            Intrinsics.checkNotNullParameter(editBasicInformation, "editBasicInformation");
            this.editBasicInformation = editBasicInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EditBasicInformation getEditBasicInformation() {
            return this.editBasicInformation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditUniversalProfile) && Intrinsics.m123810e(this.editBasicInformation, ((EditUniversalProfile) other).editBasicInformation);
        }

        public int hashCode() {
            return this.editBasicInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "EditUniversalProfile(editBasicInformation=" + this.editBasicInformation + ")";
        }
    }

    public EditBasicInfoMutation(@NotNull ContextInput context, @NotNull UniversalProfileBasicInformationRequestInput request, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull AbstractC46506w0<UniversalProfileClientInfoInput> universalProfileClientInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        this.context = context;
        this.request = request;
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
        return C46463b.m146340d(C69305a.f277761a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileBasicInformationRequestInput getRequest() {
        return this.request;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<UniversalProfileClientInfoInput> m205926c() {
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
        return INSTANCE.m205928a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditBasicInfoMutation)) {
            return false;
        }
        EditBasicInfoMutation editBasicInfoMutation = (EditBasicInfoMutation) other;
        return Intrinsics.m123810e(this.context, editBasicInfoMutation.context) && Intrinsics.m123810e(this.request, editBasicInfoMutation.request) && Intrinsics.m123810e(this.universalProfileContext, editBasicInfoMutation.universalProfileContext) && Intrinsics.m123810e(this.universalProfileClientInfo, editBasicInfoMutation.universalProfileClientInfo);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.request.hashCode()) * 31) + this.universalProfileContext.hashCode()) * 31) + this.universalProfileClientInfo.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "91390092b81a870c490e0f944af60ce445a31b14c554d5a83a047914bedc32d7";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "editBasicInfo";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C78033a.f319673a.m245219a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69311d.f277777a.m216528a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "EditBasicInfoMutation(context=" + this.context + ", request=" + this.request + ", universalProfileContext=" + this.universalProfileContext + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ")";
    }
}

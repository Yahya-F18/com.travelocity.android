package p580rm;

import com.expedia.cars.utils.ReqResponseLog;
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
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfileGenerateAvatarUploadUrlRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p675vm.C78039g;
import qa.InterfaceC62145g;
import sm.C69308b0;
import sm.C69339y;
import tm.GenerateUploadUrlErrorResponseFragment;
import tm.UniversalProfileGenerateAvatarUploadUrlResponseFragment;

/* compiled from: UniversalProfileGenerateS3UploadUrlMutation.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,.1)B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b,\u00104¨\u00066"}, m122960d2 = {"Lrm/g;", "Lma/q0;", "Lrm/g$b;", "Lmd0/u40;", "context", "Lmd0/nt4;", "universalProfileClientInfo", "Lmd0/qu4;", "universalProfileContext", "Lmd0/xv4;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/nt4;Lmd0/qu4;Lmd0/xv4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/nt4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/nt4;", "Lmd0/qu4;", "d", "()Lmd0/qu4;", "Lmd0/xv4;", "()Lmd0/xv4;", "e", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rm.g, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileGenerateS3UploadUrlMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f263778f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileClientInfoInput universalProfileClientInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileGenerateAvatarUploadUrlRequestInput request;

    /* compiled from: UniversalProfileGenerateS3UploadUrlMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrm/g$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205984a() {
            return "mutation UniversalProfileGenerateS3UploadUrl($context: ContextInput!, $universalProfileClientInfo: UniversalProfileClientInfoInput!, $universalProfileContext: UniversalProfileContextInput!, $request: UniversalProfileGenerateAvatarUploadUrlRequestInput!) { editUniversalProfile(context: $context, universalProfileClientInfo: $universalProfileClientInfo) { generateAvatarUploadUrl(universalProfileContext: $universalProfileContext, request: $request) { __typename ...UniversalProfileGenerateAvatarUploadUrlResponseFragment ...GenerateUploadUrlErrorResponseFragment } } }  fragment UniversalProfileHttpHeaderFragment on UniversalProfileHttpHeader { key value }  fragment icon on Icon { id description size token theme title spotLight }  fragment UIBannerFragment on UIBanner { egdsElementId heading fullWidth icon { __typename ...icon } message }  fragment UniversalProfileErrorSummaryFragment on UniversalProfileErrorSummary { summary { __typename ...UIBannerFragment } }  fragment UniversalProfileAnalyticEventFragment on UniversalProfileAnalyticEvent { __typename eventName eventVersion payload }  fragment UniversalProfileAvatarUploadErrorSummaryFragment on UniversalProfileAvatarUploadErrorSummary { errorSummary { __typename ...UniversalProfileErrorSummaryFragment } analytics { __typename ...UniversalProfileAnalyticEventFragment } }  fragment UniversalProfileGenerateAvatarUploadUrlResponseFragment on UniversalProfileGenerateAvatarUploadUrlResponse { url additionalHeaders { __typename ...UniversalProfileHttpHeaderFragment } uploadFailureError { __typename ...UniversalProfileAvatarUploadErrorSummaryFragment } }  fragment universalProfileAccountTakeOverCsrfWidgetFragment on UniversalProfileAccountTakeOverCsrfWidget { content __typename }  fragment UniversalProfileAccountTakeOverWidgetFragment on UniversalProfileAccountTakeOverWidget { __typename ...universalProfileAccountTakeOverCsrfWidgetFragment }  fragment UniversalProfileErrorFieldFragment on UniversalProfileErrorField { errorMessage universalProfileIdentifier }  fragment GenerateUploadUrlErrorResponseFragment on UniversalProfileErrorResponse { accountTakeOverWidgets { __typename ...UniversalProfileAccountTakeOverWidgetFragment } errorFields { __typename ...UniversalProfileErrorFieldFragment } errorSummary { __typename ...UniversalProfileErrorSummaryFragment } clickstreamAnalytics { eventName eventVersion payload } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UniversalProfileGenerateS3UploadUrlMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrm/g$b;", "Lma/q0$a;", "Lrm/g$c;", "editUniversalProfile", "<init>", "(Lrm/g$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrm/g$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrm/g$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.g$b, reason: from toString */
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

    /* compiled from: UniversalProfileGenerateS3UploadUrlMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrm/g$c;", "", "Lrm/g$d;", "generateAvatarUploadUrl", "<init>", "(Lrm/g$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrm/g$d;", "()Lrm/g$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.g$c, reason: from toString */
    public static final /* data */ class EditUniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final GenerateAvatarUploadUrl generateAvatarUploadUrl;

        public EditUniversalProfile(@NotNull GenerateAvatarUploadUrl generateAvatarUploadUrl) {
            Intrinsics.checkNotNullParameter(generateAvatarUploadUrl, "generateAvatarUploadUrl");
            this.generateAvatarUploadUrl = generateAvatarUploadUrl;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GenerateAvatarUploadUrl getGenerateAvatarUploadUrl() {
            return this.generateAvatarUploadUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditUniversalProfile) && Intrinsics.m123810e(this.generateAvatarUploadUrl, ((EditUniversalProfile) other).generateAvatarUploadUrl);
        }

        public int hashCode() {
            return this.generateAvatarUploadUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "EditUniversalProfile(generateAvatarUploadUrl=" + this.generateAvatarUploadUrl + ")";
        }
    }

    /* compiled from: UniversalProfileGenerateS3UploadUrlMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrm/g$d;", "", "", "__typename", "Ltm/f8;", "universalProfileGenerateAvatarUploadUrlResponseFragment", "Ltm/f;", "generateUploadUrlErrorResponseFragment", "<init>", "(Ljava/lang/String;Ltm/f8;Ltm/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltm/f8;", "()Ltm/f8;", "Ltm/f;", "()Ltm/f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rm.g$d, reason: from toString */
    public static final /* data */ class GenerateAvatarUploadUrl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileGenerateAvatarUploadUrlResponseFragment universalProfileGenerateAvatarUploadUrlResponseFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final GenerateUploadUrlErrorResponseFragment generateUploadUrlErrorResponseFragment;

        public GenerateAvatarUploadUrl(@NotNull String __typename, UniversalProfileGenerateAvatarUploadUrlResponseFragment universalProfileGenerateAvatarUploadUrlResponseFragment, GenerateUploadUrlErrorResponseFragment generateUploadUrlErrorResponseFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileGenerateAvatarUploadUrlResponseFragment = universalProfileGenerateAvatarUploadUrlResponseFragment;
            this.generateUploadUrlErrorResponseFragment = generateUploadUrlErrorResponseFragment;
        }

        /* renamed from: a, reason: from getter */
        public final GenerateUploadUrlErrorResponseFragment getGenerateUploadUrlErrorResponseFragment() {
            return this.generateUploadUrlErrorResponseFragment;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileGenerateAvatarUploadUrlResponseFragment getUniversalProfileGenerateAvatarUploadUrlResponseFragment() {
            return this.universalProfileGenerateAvatarUploadUrlResponseFragment;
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
            if (!(other instanceof GenerateAvatarUploadUrl)) {
                return false;
            }
            GenerateAvatarUploadUrl generateAvatarUploadUrl = (GenerateAvatarUploadUrl) other;
            return Intrinsics.m123810e(this.__typename, generateAvatarUploadUrl.__typename) && Intrinsics.m123810e(this.universalProfileGenerateAvatarUploadUrlResponseFragment, generateAvatarUploadUrl.universalProfileGenerateAvatarUploadUrlResponseFragment) && Intrinsics.m123810e(this.generateUploadUrlErrorResponseFragment, generateAvatarUploadUrl.generateUploadUrlErrorResponseFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileGenerateAvatarUploadUrlResponseFragment universalProfileGenerateAvatarUploadUrlResponseFragment = this.universalProfileGenerateAvatarUploadUrlResponseFragment;
            int iHashCode2 = (iHashCode + (universalProfileGenerateAvatarUploadUrlResponseFragment == null ? 0 : universalProfileGenerateAvatarUploadUrlResponseFragment.hashCode())) * 31;
            GenerateUploadUrlErrorResponseFragment generateUploadUrlErrorResponseFragment = this.generateUploadUrlErrorResponseFragment;
            return iHashCode2 + (generateUploadUrlErrorResponseFragment != null ? generateUploadUrlErrorResponseFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GenerateAvatarUploadUrl(__typename=" + this.__typename + ", universalProfileGenerateAvatarUploadUrlResponseFragment=" + this.universalProfileGenerateAvatarUploadUrlResponseFragment + ", generateUploadUrlErrorResponseFragment=" + this.generateUploadUrlErrorResponseFragment + ")";
        }
    }

    public UniversalProfileGenerateS3UploadUrlMutation(@NotNull ContextInput context, @NotNull UniversalProfileClientInfoInput universalProfileClientInfo, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull UniversalProfileGenerateAvatarUploadUrlRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileClientInfo, "universalProfileClientInfo");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.universalProfileClientInfo = universalProfileClientInfo;
        this.universalProfileContext = universalProfileContext;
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
        return C46463b.m146340d(C69339y.f277845a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileGenerateAvatarUploadUrlRequestInput getRequest() {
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
        return INSTANCE.m205984a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileGenerateS3UploadUrlMutation)) {
            return false;
        }
        UniversalProfileGenerateS3UploadUrlMutation universalProfileGenerateS3UploadUrlMutation = (UniversalProfileGenerateS3UploadUrlMutation) other;
        return Intrinsics.m123810e(this.context, universalProfileGenerateS3UploadUrlMutation.context) && Intrinsics.m123810e(this.universalProfileClientInfo, universalProfileGenerateS3UploadUrlMutation.universalProfileClientInfo) && Intrinsics.m123810e(this.universalProfileContext, universalProfileGenerateS3UploadUrlMutation.universalProfileContext) && Intrinsics.m123810e(this.request, universalProfileGenerateS3UploadUrlMutation.request);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.universalProfileClientInfo.hashCode()) * 31) + this.universalProfileContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5304786f9a6c2c50f6e3c5df46b5e597bd4f1dea428e8a90840d1528d28147ab";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UniversalProfileGenerateS3UploadUrl";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C78039g.f319703a.m245225a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69308b0.f277770a.m216523a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileGenerateS3UploadUrlMutation(context=" + this.context + ", universalProfileClientInfo=" + this.universalProfileClientInfo + ", universalProfileContext=" + this.universalProfileContext + ", request=" + this.request + ")";
    }
}

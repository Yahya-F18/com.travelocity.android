package cy;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gy.C31013a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.UniversalProfileConfirmAvatarUploadRequestInput;
import md0.UniversalProfileContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p193dy.C23662b;
import p193dy.C23664d;
import p222ey.UniversalProfileAvatarUploadConfirmationComponentFragment;
import p222ey.UniversalProfileErrorResponseFragment;
import qa.InterfaceC62145g;

/* compiled from: EditUniversalProfileMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,0*'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lcy/a;", "Lma/q0;", "Lcy/a$c;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/mu4;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/qu4;Lmd0/mu4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qu4;", "Lmd0/mu4;", "()Lmd0/mu4;", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cy.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EditUniversalProfileMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f72132e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileConfirmAvatarUploadRequestInput request;

    /* compiled from: EditUniversalProfileMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcy/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m61323a() {
            return "mutation EditUniversalProfile($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!, $request: UniversalProfileConfirmAvatarUploadRequestInput!) { editUniversalProfile(context: $context, universalProfileClientInfo: { channelType: ANDROID } ) { confirmAvatarUpload(universalProfileContext: $universalProfileContext, request: $request) { __typename ...UniversalProfileAvatarUploadConfirmationComponentFragment ...UniversalProfileErrorResponseFragment } } }  fragment universalProfileAnalyticEvent on UniversalProfileAnalyticEvent { eventName eventVersion payload }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment UniversalProfileButtonFragment on UniversalProfileButton { button { __typename ...egdsButton } universalProfileIdentifier action { analytics { __typename ...universalProfileInteractionAnalyticEvent } } }  fragment UniversalProfileHeadingFragment on UniversalProfileHeading { title subtitle description }  fragment UniversalProfileCloseActionFragment on UniversalProfileCloseAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment UniversalProfileNavigationBarFragment on UniversalProfileNavigationBar { cancelButton { __typename ...UniversalProfileButtonFragment } dismissAction { __typename ...UniversalProfileCloseActionFragment } heading { __typename ...UniversalProfileHeadingFragment } }  fragment UniversalProfileAvatarUploadConfirmationComponentFragment on UniversalProfileAvatarUploadConfirmationComponent { __typename analytics { __typename ...universalProfileAnalyticEvent } confirmButton { __typename ...UniversalProfileButtonFragment } heading { __typename ...UniversalProfileHeadingFragment } navigationBar { __typename ...UniversalProfileNavigationBarFragment } }  fragment UIBannerFragment on UIBanner { egdsElementId heading fullWidth icon { __typename ...icon } message }  fragment UniversalProfileErrorSummaryFragment on UniversalProfileErrorSummary { summary { __typename ...UIBannerFragment } }  fragment UniversalProfileErrorResponseFragment on UniversalProfileErrorResponse { errorFields { errorMessage universalProfileIdentifier } errorSummary { __typename ...UniversalProfileErrorSummaryFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: EditUniversalProfileMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcy/a$b;", "", "", "__typename", "Ley/g1;", "universalProfileAvatarUploadConfirmationComponentFragment", "Ley/m3;", "universalProfileErrorResponseFragment", "<init>", "(Ljava/lang/String;Ley/g1;Ley/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ley/g1;", "()Ley/g1;", "Ley/m3;", "()Ley/m3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.a$b, reason: from toString */
    public static final /* data */ class ConfirmAvatarUpload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileAvatarUploadConfirmationComponentFragment universalProfileAvatarUploadConfirmationComponentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileErrorResponseFragment universalProfileErrorResponseFragment;

        public ConfirmAvatarUpload(@NotNull String __typename, UniversalProfileAvatarUploadConfirmationComponentFragment universalProfileAvatarUploadConfirmationComponentFragment, UniversalProfileErrorResponseFragment universalProfileErrorResponseFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileAvatarUploadConfirmationComponentFragment = universalProfileAvatarUploadConfirmationComponentFragment;
            this.universalProfileErrorResponseFragment = universalProfileErrorResponseFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileAvatarUploadConfirmationComponentFragment getUniversalProfileAvatarUploadConfirmationComponentFragment() {
            return this.universalProfileAvatarUploadConfirmationComponentFragment;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileErrorResponseFragment getUniversalProfileErrorResponseFragment() {
            return this.universalProfileErrorResponseFragment;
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
            if (!(other instanceof ConfirmAvatarUpload)) {
                return false;
            }
            ConfirmAvatarUpload confirmAvatarUpload = (ConfirmAvatarUpload) other;
            return Intrinsics.m123810e(this.__typename, confirmAvatarUpload.__typename) && Intrinsics.m123810e(this.universalProfileAvatarUploadConfirmationComponentFragment, confirmAvatarUpload.universalProfileAvatarUploadConfirmationComponentFragment) && Intrinsics.m123810e(this.universalProfileErrorResponseFragment, confirmAvatarUpload.universalProfileErrorResponseFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileAvatarUploadConfirmationComponentFragment universalProfileAvatarUploadConfirmationComponentFragment = this.universalProfileAvatarUploadConfirmationComponentFragment;
            int iHashCode2 = (iHashCode + (universalProfileAvatarUploadConfirmationComponentFragment == null ? 0 : universalProfileAvatarUploadConfirmationComponentFragment.hashCode())) * 31;
            UniversalProfileErrorResponseFragment universalProfileErrorResponseFragment = this.universalProfileErrorResponseFragment;
            return iHashCode2 + (universalProfileErrorResponseFragment != null ? universalProfileErrorResponseFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ConfirmAvatarUpload(__typename=" + this.__typename + ", universalProfileAvatarUploadConfirmationComponentFragment=" + this.universalProfileAvatarUploadConfirmationComponentFragment + ", universalProfileErrorResponseFragment=" + this.universalProfileErrorResponseFragment + ")";
        }
    }

    /* compiled from: EditUniversalProfileMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcy/a$c;", "Lma/q0$a;", "Lcy/a$d;", "editUniversalProfile", "<init>", "(Lcy/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcy/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcy/a$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.a$c, reason: from toString */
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

    /* compiled from: EditUniversalProfileMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcy/a$d;", "", "Lcy/a$b;", "confirmAvatarUpload", "<init>", "(Lcy/a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcy/a$b;", "()Lcy/a$b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.a$d, reason: from toString */
    public static final /* data */ class EditUniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConfirmAvatarUpload confirmAvatarUpload;

        public EditUniversalProfile(@NotNull ConfirmAvatarUpload confirmAvatarUpload) {
            Intrinsics.checkNotNullParameter(confirmAvatarUpload, "confirmAvatarUpload");
            this.confirmAvatarUpload = confirmAvatarUpload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ConfirmAvatarUpload getConfirmAvatarUpload() {
            return this.confirmAvatarUpload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditUniversalProfile) && Intrinsics.m123810e(this.confirmAvatarUpload, ((EditUniversalProfile) other).confirmAvatarUpload);
        }

        public int hashCode() {
            return this.confirmAvatarUpload.hashCode();
        }

        @NotNull
        public String toString() {
            return "EditUniversalProfile(confirmAvatarUpload=" + this.confirmAvatarUpload + ")";
        }
    }

    public EditUniversalProfileMutation(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext, @NotNull UniversalProfileConfirmAvatarUploadRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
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
        return C46463b.m146340d(C23662b.f82878a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileConfirmAvatarUploadRequestInput getRequest() {
        return this.request;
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
        return INSTANCE.m61323a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditUniversalProfileMutation)) {
            return false;
        }
        EditUniversalProfileMutation editUniversalProfileMutation = (EditUniversalProfileMutation) other;
        return Intrinsics.m123810e(this.context, editUniversalProfileMutation.context) && Intrinsics.m123810e(this.universalProfileContext, editUniversalProfileMutation.universalProfileContext) && Intrinsics.m123810e(this.request, editUniversalProfileMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.universalProfileContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "04dc43def6d04214e25a7e6b4db5d11ef4325c1df993d1ffd2de9a25c397d93c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "EditUniversalProfile";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C31013a.f116063a.m92505a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C23664d.f82884a.m69596a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "EditUniversalProfileMutation(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ", request=" + this.request + ")";
    }
}

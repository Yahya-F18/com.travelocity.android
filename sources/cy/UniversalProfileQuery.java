package cy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import gy.C31016d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p193dy.C23673m;
import p193dy.C23676p;
import p222ey.UniversalProfileAvatarFormComponentFragment;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004(,+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lcy/d;", "Lma/y0;", "Lcy/d$b;", "Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "<init>", "(Lmd0/u40;Lmd0/qu4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", "()Lmd0/qu4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cy.d, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f72162d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* compiled from: UniversalProfileQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcy/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m61349a() {
            return "query UniversalProfile($context: ContextInput!, $universalProfileContext: UniversalProfileContextInput!) { universalProfile(context: $context, universalProfileClientInfo: { channelType: ANDROID } ) { travelerAvatarForm(universalProfileContext: $universalProfileContext) { __typename ...UniversalProfileAvatarFormComponentFragment } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment universalProfileInteractionAnalyticEvent on UniversalProfileInteractionAnalyticEvent { __typename eventName eventVersion payload subType }  fragment UniversalProfileButtonFragment on UniversalProfileButton { button { __typename ...egdsButton } universalProfileIdentifier action { analytics { __typename ...universalProfileInteractionAnalyticEvent } } }  fragment UniversalProfileCloseActionFragment on UniversalProfileCloseAction { analytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment UniversalProfileHeadingFragment on UniversalProfileHeading { title subtitle description }  fragment UniversalProfileNavigationBarFragment on UniversalProfileNavigationBar { cancelButton { __typename ...UniversalProfileButtonFragment } dismissAction { __typename ...UniversalProfileCloseActionFragment } heading { __typename ...UniversalProfileHeadingFragment } }  fragment universalProfileImpressionAnalyticEvent on UniversalProfileImpressionAnalyticEvent { __typename eventName eventVersion payload }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSAvatarFragment on EGDSAvatar { border icon { __typename ...icon } image { __typename ...image } size text }  fragment UniversalProfileAvatarFragment on UniversalProfileAvatar { egdsAvatar { __typename ...EGDSAvatarFragment } }  fragment UniversalProfileAnalyticEventFragment on UniversalProfileAnalyticEvent { __typename eventName eventVersion payload }  fragment UniversalProfileDialogFragment on UniversalProfileDialog { analytics { __typename ...UniversalProfileAnalyticEventFragment } cancelButton { __typename ...UniversalProfileButtonFragment } confirmButton { __typename ...UniversalProfileButtonFragment } heading { __typename ...UniversalProfileHeadingFragment } title }  fragment UniversalProfileChoosePhotoSheetFragment on UniversalProfileChoosePhotoSheet { cancelButton { __typename ...UniversalProfileButtonFragment } description selectImageButton { __typename ...UniversalProfileButtonFragment } takePhotoButton { __typename ...UniversalProfileButtonFragment } title }  fragment UIBannerFragment on UIBanner { egdsElementId heading fullWidth icon { __typename ...icon } message }  fragment UniversalProfileErrorSummaryFragment on UniversalProfileErrorSummary { summary { __typename ...UIBannerFragment } }  fragment DimensionsFragment on Dimensions { __typename height width }  fragment UniversalProfileAvatarChangeComponentFragment on UniversalProfileAvatarChangeComponent { analytics { __typename ...universalProfileImpressionAnalyticEvent } avatar { __typename ...UniversalProfileAvatarFragment } appPermission { cameraAccess { __typename ...UniversalProfileDialogFragment } photoAccess { __typename ...UniversalProfileDialogFragment } } choosePhotoButton { __typename ...UniversalProfileButtonFragment action { analytics { __typename ...universalProfileInteractionAnalyticEvent } } } choosePhotoSheet { __typename ...UniversalProfileChoosePhotoSheetFragment } acceptedFileFormatsValidation { fileFormats errorSummary { __typename ...UniversalProfileErrorSummaryFragment } } minFileSizeValidation { sizeInMb errorSummary { __typename ...UniversalProfileErrorSummaryFragment } } minImageDimensionsValidation { imageDimensions { __typename ...DimensionsFragment } errorSummary { __typename ...UniversalProfileErrorSummaryFragment } } }  fragment UniversalProfileImageCropperFragment on UniversalProfileImageCropper { __typename zoomHeading zoomSensitivity zoomAnalytics { __typename ...universalProfileInteractionAnalyticEvent } }  fragment UniversalProfileImageUploadConfigurationFragment on UniversalProfileImageUploadConfiguration { __typename category uploadUrl }  fragment UniversalProfileAvatarCropComponentFragment on UniversalProfileAvatarCropComponent { __typename analytics { __typename ...universalProfileImpressionAnalyticEvent } choosePhotoButton { __typename ...UniversalProfileButtonFragment } discardUpdatesDialog { __typename ...UniversalProfileDialogFragment } imageCropper { __typename ...UniversalProfileImageCropperFragment } imageUploadConfiguration { __typename ...UniversalProfileImageUploadConfigurationFragment } saveButton { __typename ...UniversalProfileButtonFragment } maxFileSizeValidation { sizeInMb errorSummary { __typename ...UniversalProfileErrorSummaryFragment } } maxImageDimensionsValidation { imageDimensions { __typename ...DimensionsFragment } errorSummary { __typename ...UniversalProfileErrorSummaryFragment } } uploadFailureError { analytics { __typename ...universalProfileImpressionAnalyticEvent } errorSummary { __typename ...UniversalProfileErrorSummaryFragment } } uploadingText }  fragment UniversalProfileChangeAvatarFormFragment on UniversalProfileChangeAvatarFormComponent { navigationBar { __typename ...UniversalProfileNavigationBarFragment } changeSection { __typename ...UniversalProfileAvatarChangeComponentFragment } cropSection { __typename ...UniversalProfileAvatarCropComponentFragment } }  fragment UniversalProfileAvatarFormComponentFragment on UniversalProfileAvatarFormComponent { changeAvatarForm { __typename ...UniversalProfileChangeAvatarFormFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UniversalProfileQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcy/d$b;", "Lma/y0$a;", "Lcy/d$d;", "universalProfile", "<init>", "(Lcy/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcy/d$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcy/d$d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.d$b, reason: from toString */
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

    /* compiled from: UniversalProfileQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcy/d$c;", "", "", "__typename", "Ley/a1;", "universalProfileAvatarFormComponentFragment", "<init>", "(Ljava/lang/String;Ley/a1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/a1;", "()Ley/a1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.d$c, reason: from toString */
    public static final /* data */ class TravelerAvatarForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileAvatarFormComponentFragment universalProfileAvatarFormComponentFragment;

        public TravelerAvatarForm(@NotNull String __typename, UniversalProfileAvatarFormComponentFragment universalProfileAvatarFormComponentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileAvatarFormComponentFragment = universalProfileAvatarFormComponentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileAvatarFormComponentFragment getUniversalProfileAvatarFormComponentFragment() {
            return this.universalProfileAvatarFormComponentFragment;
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
            if (!(other instanceof TravelerAvatarForm)) {
                return false;
            }
            TravelerAvatarForm travelerAvatarForm = (TravelerAvatarForm) other;
            return Intrinsics.m123810e(this.__typename, travelerAvatarForm.__typename) && Intrinsics.m123810e(this.universalProfileAvatarFormComponentFragment, travelerAvatarForm.universalProfileAvatarFormComponentFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileAvatarFormComponentFragment universalProfileAvatarFormComponentFragment = this.universalProfileAvatarFormComponentFragment;
            return iHashCode + (universalProfileAvatarFormComponentFragment == null ? 0 : universalProfileAvatarFormComponentFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "TravelerAvatarForm(__typename=" + this.__typename + ", universalProfileAvatarFormComponentFragment=" + this.universalProfileAvatarFormComponentFragment + ")";
        }
    }

    /* compiled from: UniversalProfileQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcy/d$d;", "", "Lcy/d$c;", "travelerAvatarForm", "<init>", "(Lcy/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcy/d$c;", "()Lcy/d$c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cy.d$d, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerAvatarForm travelerAvatarForm;

        public UniversalProfile(@NotNull TravelerAvatarForm travelerAvatarForm) {
            Intrinsics.checkNotNullParameter(travelerAvatarForm, "travelerAvatarForm");
            this.travelerAvatarForm = travelerAvatarForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerAvatarForm getTravelerAvatarForm() {
            return this.travelerAvatarForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UniversalProfile) && Intrinsics.m123810e(this.travelerAvatarForm, ((UniversalProfile) other).travelerAvatarForm);
        }

        public int hashCode() {
            return this.travelerAvatarForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(travelerAvatarForm=" + this.travelerAvatarForm + ")";
        }
    }

    public UniversalProfileQuery(@NotNull ContextInput context, @NotNull UniversalProfileContextInput universalProfileContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        this.context = context;
        this.universalProfileContext = universalProfileContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C23673m.f82905a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m61349a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileQuery)) {
            return false;
        }
        UniversalProfileQuery universalProfileQuery = (UniversalProfileQuery) other;
        return Intrinsics.m123810e(this.context, universalProfileQuery.context) && Intrinsics.m123810e(this.universalProfileContext, universalProfileQuery.universalProfileContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.universalProfileContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "221c1d51b59d3526b73711604ca3b3b246404263085cc4388c2acc6ffc272063";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UniversalProfile";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31016d.f116078a.m92508a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C23676p.f82914a.m69617a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileQuery(context=" + this.context + ", universalProfileContext=" + this.universalProfileContext + ")";
    }
}

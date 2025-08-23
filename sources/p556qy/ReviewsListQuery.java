package p556qy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PaginationInput;
import md0.PropertySearchCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p588ry.C66747c3;
import p588ry.C66777i3;
import qa.InterfaceC62145g;
import sy.ReviewFlag;
import sy.ReviewsList;
import sy.WriteReviewLink;
import uy.C76809u;

/* compiled from: ReviewsListQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007+034-5(B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010/R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102¨\u00066"}, m122960d2 = {"Lqy/u;", "Lma/y0;", "Lqy/u$b;", "Lmd0/u40;", "context", "", "propertyId", "Lmd0/fm2;", "pagination", "Lmd0/w23;", "searchCriteria", "<init>", "(Lmd0/u40;Ljava/lang/String;Lmd0/fm2;Lmd0/w23;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/fm2;", "()Lmd0/fm2;", "d", "Lmd0/w23;", "()Lmd0/w23;", "e", "g", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.u, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ReviewsListQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f252968f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaginationInput pagination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertySearchCriteriaInput searchCriteria;

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/u$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197425a() {
            return "query ReviewsList($context: ContextInput!, $propertyId: String!, $pagination: PaginationInput!, $searchCriteria: PropertySearchCriteriaInput!) { propertyInfo(context: $context, propertyId: $propertyId) { id reviewInfo(pagination: $pagination, searchCriteria: $searchCriteria) { __typename ...reviewsList ...reviewFlag ...writeReviewLink summary { paginateAction { text } } reviewsExpando { collapsedLabel expandedLabel } impressionAnalytics } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsText on EGDSText { text }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment reviewItem on PropertyReview { id brandType disclaimer reviewScoreWithDescription { accessibilityLabel value } reviewAnalytics reviewAuthorAttribution { accessibilityLabel text } travelers submissionTimeLocalized themes { label icon { __typename ...icon } } title text photoSection { exitAnalytics { __typename ...clientSideAnalytics } intersectionAnalytics { __typename ...clientSideAnalytics } imageClickAnalytics { __typename ...clientSideAnalytics } navClickAnalytics { __typename ...clientSideAnalytics } } photos { description aspectRatio url thumbnailClickAnalytics { __typename ...clientSideAnalytics } } reviewFooter { messages { text { __typename ...egdsText } } } reviewInteractionSections { primaryDisplayString accessibilityLabel reviewInteractionType icon { __typename ...icon } feedbackAnalytics { __typename ...clientSideAnalytics } } managementResponses { header { text } response } translationInfo { loadingTranslationText originalReviewLocale seeOriginalText translationCallToActionLabel translatedBy { description } } highlightedText { inlineContent { __typename ... on EGDSStylizedText { text decorative } ... on EGDSPlainText { text } } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment messagingCardFragment on UIMessagingCard { graphic { __typename ... on Icon { token description __typename } } primary secondaries __typename }  fragment emptyStateFragment on UIEmptyState { heading body __typename }  fragment noResultsMessageFragment on PropertyReviews { noResultsMessage { __typename ...messagingCardFragment ...emptyStateFragment } }  fragment reviewsList on PropertyReviews { __typename reviews { __typename ...reviewItem } summary { totalCount { raw } } ...noResultsMessageFragment }  fragment reviewFlagDialog on PropertyReviewFlagDialog { toolbar { title icon { __typename ...icon } clientSideAnalytics { __typename ...clientSideAnalytics } } content { communityInfo partnerInfo partnerLink { value accessibilityLabel icon { __typename ...icon } link { clientSideAnalytics { __typename ...clientSideAnalytics } uri { value } } } flagOptions { label options { label optionValue isSelected } } primaryUIButton { primary icon { __typename ...icon } } } }  fragment reviewFlag on PropertyReviews { reviewFlag { reviewFlagDialog { __typename ...reviewFlagDialog trigger { icon { __typename ...icon } value } } reviewFlagToast { value } } }  fragment writeReviewLink on PropertyReviews { writeReviewLink { link { clientSideAnalytics { __typename ...clientSideAnalytics } uri { value } } value icon { __typename ...icon } accessibilityLabel } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/u$b;", "Lma/y0$a;", "Lqy/u$d;", "propertyInfo", "<init>", "(Lqy/u$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/u$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/u$d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfo propertyInfo;

        public Data(@NotNull PropertyInfo propertyInfo) {
            Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
            this.propertyInfo = propertyInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfo getPropertyInfo() {
            return this.propertyInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertyInfo, ((Data) other).propertyInfo);
        }

        public int hashCode() {
            return this.propertyInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertyInfo=" + this.propertyInfo + ")";
        }
    }

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lqy/u$c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$c, reason: from toString */
    public static final /* data */ class PaginateAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public PaginateAction(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaginateAction) && Intrinsics.m123810e(this.text, ((PaginateAction) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaginateAction(text=" + this.text + ")";
        }
    }

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/u$d;", "", "", "id", "Lqy/u$e;", "reviewInfo", "<init>", "(Ljava/lang/String;Lqy/u$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqy/u$e;", "()Lqy/u$e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$d, reason: from toString */
    public static final /* data */ class PropertyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewInfo reviewInfo;

        public PropertyInfo(@NotNull String id4, @NotNull ReviewInfo reviewInfo) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(reviewInfo, "reviewInfo");
            this.id = id4;
            this.reviewInfo = reviewInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ReviewInfo getReviewInfo() {
            return this.reviewInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyInfo)) {
                return false;
            }
            PropertyInfo propertyInfo = (PropertyInfo) other;
            return Intrinsics.m123810e(this.id, propertyInfo.id) && Intrinsics.m123810e(this.reviewInfo, propertyInfo.reviewInfo);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.reviewInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyInfo(id=" + this.id + ", reviewInfo=" + this.reviewInfo + ")";
        }
    }

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b'\u0010+¨\u0006,"}, m122960d2 = {"Lqy/u$e;", "", "", "__typename", "Lqy/u$g;", OTUXParamsKeys.OT_UX_SUMMARY, "Lqy/u$f;", "reviewsExpando", "impressionAnalytics", "Lsy/lw;", "reviewsList", "Lsy/nu;", "reviewFlag", "Lsy/h00;", "writeReviewLink", "<init>", "(Ljava/lang/String;Lqy/u$g;Lqy/u$f;Ljava/lang/String;Lsy/lw;Lsy/nu;Lsy/h00;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lqy/u$g;", "e", "()Lqy/u$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqy/u$f;", "()Lqy/u$f;", "d", "Lsy/lw;", "()Lsy/lw;", PhoneLaunchActivity.TAG, "Lsy/nu;", "()Lsy/nu;", "Lsy/h00;", "()Lsy/h00;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$e, reason: from toString */
    public static final /* data */ class ReviewInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ReviewsExpando reviewsExpando;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String impressionAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewsList reviewsList;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewFlag reviewFlag;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final WriteReviewLink writeReviewLink;

        public ReviewInfo(@NotNull String __typename, @NotNull Summary summary, ReviewsExpando reviewsExpando, String str, @NotNull ReviewsList reviewsList, @NotNull ReviewFlag reviewFlag, @NotNull WriteReviewLink writeReviewLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(reviewsList, "reviewsList");
            Intrinsics.checkNotNullParameter(reviewFlag, "reviewFlag");
            Intrinsics.checkNotNullParameter(writeReviewLink, "writeReviewLink");
            this.__typename = __typename;
            this.summary = summary;
            this.reviewsExpando = reviewsExpando;
            this.impressionAnalytics = str;
            this.reviewsList = reviewsList;
            this.reviewFlag = reviewFlag;
            this.writeReviewLink = writeReviewLink;
        }

        /* renamed from: a, reason: from getter */
        public final String getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ReviewFlag getReviewFlag() {
            return this.reviewFlag;
        }

        /* renamed from: c, reason: from getter */
        public final ReviewsExpando getReviewsExpando() {
            return this.reviewsExpando;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ReviewsList getReviewsList() {
            return this.reviewsList;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewInfo)) {
                return false;
            }
            ReviewInfo reviewInfo = (ReviewInfo) other;
            return Intrinsics.m123810e(this.__typename, reviewInfo.__typename) && Intrinsics.m123810e(this.summary, reviewInfo.summary) && Intrinsics.m123810e(this.reviewsExpando, reviewInfo.reviewsExpando) && Intrinsics.m123810e(this.impressionAnalytics, reviewInfo.impressionAnalytics) && Intrinsics.m123810e(this.reviewsList, reviewInfo.reviewsList) && Intrinsics.m123810e(this.reviewFlag, reviewInfo.reviewFlag) && Intrinsics.m123810e(this.writeReviewLink, reviewInfo.writeReviewLink);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final WriteReviewLink getWriteReviewLink() {
            return this.writeReviewLink;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.summary.hashCode()) * 31;
            ReviewsExpando reviewsExpando = this.reviewsExpando;
            int iHashCode2 = (iHashCode + (reviewsExpando == null ? 0 : reviewsExpando.hashCode())) * 31;
            String str = this.impressionAnalytics;
            return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.reviewsList.hashCode()) * 31) + this.reviewFlag.hashCode()) * 31) + this.writeReviewLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewInfo(__typename=" + this.__typename + ", summary=" + this.summary + ", reviewsExpando=" + this.reviewsExpando + ", impressionAnalytics=" + this.impressionAnalytics + ", reviewsList=" + this.reviewsList + ", reviewFlag=" + this.reviewFlag + ", writeReviewLink=" + this.writeReviewLink + ")";
        }
    }

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lqy/u$f;", "", "", "collapsedLabel", "expandedLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$f, reason: from toString */
    public static final /* data */ class ReviewsExpando {

        /* renamed from: c */
        public static final int f252984c = 0;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String collapsedLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String expandedLabel;

        public ReviewsExpando(@NotNull String collapsedLabel, @NotNull String expandedLabel) {
            Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
            Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
            this.collapsedLabel = collapsedLabel;
            this.expandedLabel = expandedLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCollapsedLabel() {
            return this.collapsedLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getExpandedLabel() {
            return this.expandedLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewsExpando)) {
                return false;
            }
            ReviewsExpando reviewsExpando = (ReviewsExpando) other;
            return Intrinsics.m123810e(this.collapsedLabel, reviewsExpando.collapsedLabel) && Intrinsics.m123810e(this.expandedLabel, reviewsExpando.expandedLabel);
        }

        public int hashCode() {
            return (this.collapsedLabel.hashCode() * 31) + this.expandedLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewsExpando(collapsedLabel=" + this.collapsedLabel + ", expandedLabel=" + this.expandedLabel + ")";
        }
    }

    /* compiled from: ReviewsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lqy/u$g;", "", "Lqy/u$c;", "paginateAction", "<init>", "(Lqy/u$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqy/u$c;", "()Lqy/u$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.u$g, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PaginateAction paginateAction;

        public Summary(PaginateAction paginateAction) {
            this.paginateAction = paginateAction;
        }

        /* renamed from: a, reason: from getter */
        public final PaginateAction getPaginateAction() {
            return this.paginateAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.m123810e(this.paginateAction, ((Summary) other).paginateAction);
        }

        public int hashCode() {
            PaginateAction paginateAction = this.paginateAction;
            if (paginateAction == null) {
                return 0;
            }
            return paginateAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(paginateAction=" + this.paginateAction + ")";
        }
    }

    public ReviewsListQuery(@NotNull ContextInput context, @NotNull String propertyId, @NotNull PaginationInput pagination, @NotNull PropertySearchCriteriaInput searchCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        this.context = context;
        this.propertyId = propertyId;
        this.pagination = pagination;
        this.searchCriteria = searchCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66747c3.f267429a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PaginationInput getPagination() {
        return this.pagination;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PropertySearchCriteriaInput getSearchCriteria() {
        return this.searchCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197425a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewsListQuery)) {
            return false;
        }
        ReviewsListQuery reviewsListQuery = (ReviewsListQuery) other;
        return Intrinsics.m123810e(this.context, reviewsListQuery.context) && Intrinsics.m123810e(this.propertyId, reviewsListQuery.propertyId) && Intrinsics.m123810e(this.pagination, reviewsListQuery.pagination) && Intrinsics.m123810e(this.searchCriteria, reviewsListQuery.searchCriteria);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.pagination.hashCode()) * 31) + this.searchCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c3fc3c1b8fefc39b4398e73eaa1d4157a4b9a30392f4b246e2ec3c8d0f7c040d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ReviewsList";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76809u.f311648a.m240607a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66777i3.f267509a.m209453a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ReviewsListQuery(context=" + this.context + ", propertyId=" + this.propertyId + ", pagination=" + this.pagination + ", searchCriteria=" + this.searchCriteria + ")";
    }
}

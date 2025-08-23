package p476og;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.PaginationInput;
import md0.PropertyReviewFiltersInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p538qg.PropertyReviewSummary;
import p538qg.PropertyReviews;
import pg.C60014a;
import pg.C60018e;
import qa.InterfaceC62145g;
import sg.C68663a;

/* compiled from: AndroidPropertyReviewsInfoQuery.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005,/.4)B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u000fJ\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b,\u00103¨\u00065"}, m122960d2 = {"Log/a;", "Lma/y0;", "Log/a$b;", "Lmd0/u40;", "context", "", "propertyId", "Lmd0/fm2;", "pagination", "Lma/w0;", "Lmd0/h23;", "filters", "<init>", "(Lmd0/u40;Ljava/lang/String;Lmd0/fm2;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/fm2;", "()Lmd0/fm2;", "Lma/w0;", "()Lma/w0;", "e", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: og.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidPropertyReviewsInfoQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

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
    public final AbstractC46506w0<PropertyReviewFiltersInput> filters;

    /* compiled from: AndroidPropertyReviewsInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Log/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: og.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m179521a() {
            return "query androidPropertyReviewsInfo($context: ContextInput!, $propertyId: String!, $pagination: PaginationInput!, $filters: PropertyReviewFiltersInput) { propertyInfo(context: $context, propertyId: $propertyId) { reviewInfo(pagination: $pagination, filters: $filters) { __typename summary { __typename ...PropertyReviewSummary } ...PropertyReviews } } }  fragment PropertyReviewSummary on PropertyReviewSummary { reviewSummaryDetails { formattedRatingOutOfMaxA11y { accessibilityLabel value } label ratingPercentage } overallScoreWithDescriptionA11y { accessibilityLabel value } propertyId reviewDisclaimer reviewDisclaimerUrl { value link { uri { value } } } propertyReviewCountDetails { shortDescription } totalCount { raw } }  fragment egdsText on EGDSText { text }  fragment PropertyReview on PropertyReview { submissionTimeLocalized reviewAuthorAttribution { text } id translationInfo { loadingTranslationText originalReviewLocale seeOriginalText translationCallToActionLabel } ratingOverallLabel { accessibilityLabel value } reviewFooter { messages { text { __typename ...egdsText } } } title text userLocation superlative }  fragment SortAndFilterViewModel on SortAndFilterViewModel { appliedFilterCount sortAndFilter { label title selected options { label optionValue isSelected } } }  fragment PropertyReviews on PropertyReviews { summary { totalCount { raw } } reviews { __typename ...PropertyReview } sortAndFilter { __typename ...SortAndFilterViewModel } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPropertyReviewsInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Log/a$b;", "Lma/y0$a;", "Log/a$c;", "propertyInfo", "<init>", "(Log/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Log/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Log/a$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: og.a$b, reason: from toString */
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

    /* compiled from: AndroidPropertyReviewsInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Log/a$c;", "", "Log/a$d;", "reviewInfo", "<init>", "(Log/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Log/a$d;", "()Log/a$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: og.a$c, reason: from toString */
    public static final /* data */ class PropertyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewInfo reviewInfo;

        public PropertyInfo(@NotNull ReviewInfo reviewInfo) {
            Intrinsics.checkNotNullParameter(reviewInfo, "reviewInfo");
            this.reviewInfo = reviewInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ReviewInfo getReviewInfo() {
            return this.reviewInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyInfo) && Intrinsics.m123810e(this.reviewInfo, ((PropertyInfo) other).reviewInfo);
        }

        public int hashCode() {
            return this.reviewInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyInfo(reviewInfo=" + this.reviewInfo + ")";
        }
    }

    /* compiled from: AndroidPropertyReviewsInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Log/a$d;", "", "", "__typename", "Log/a$e;", OTUXParamsKeys.OT_UX_SUMMARY, "Lqg/k;", "propertyReviews", "<init>", "(Ljava/lang/String;Log/a$e;Lqg/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Log/a$e;", "()Log/a$e;", "Lqg/k;", "()Lqg/k;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: og.a$d, reason: from toString */
    public static final /* data */ class ReviewInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Summary summary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyReviews propertyReviews;

        public ReviewInfo(@NotNull String __typename, @NotNull Summary summary, @NotNull PropertyReviews propertyReviews) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(summary, "summary");
            Intrinsics.checkNotNullParameter(propertyReviews, "propertyReviews");
            this.__typename = __typename;
            this.summary = summary;
            this.propertyReviews = propertyReviews;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyReviews getPropertyReviews() {
            return this.propertyReviews;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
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
            if (!(other instanceof ReviewInfo)) {
                return false;
            }
            ReviewInfo reviewInfo = (ReviewInfo) other;
            return Intrinsics.m123810e(this.__typename, reviewInfo.__typename) && Intrinsics.m123810e(this.summary, reviewInfo.summary) && Intrinsics.m123810e(this.propertyReviews, reviewInfo.propertyReviews);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.summary.hashCode()) * 31) + this.propertyReviews.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewInfo(__typename=" + this.__typename + ", summary=" + this.summary + ", propertyReviews=" + this.propertyReviews + ")";
        }
    }

    /* compiled from: AndroidPropertyReviewsInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Log/a$e;", "", "", "__typename", "Lqg/a;", "propertyReviewSummary", "<init>", "(Ljava/lang/String;Lqg/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqg/a;", "()Lqg/a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: og.a$e, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyReviewSummary propertyReviewSummary;

        public Summary(@NotNull String __typename, @NotNull PropertyReviewSummary propertyReviewSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyReviewSummary, "propertyReviewSummary");
            this.__typename = __typename;
            this.propertyReviewSummary = propertyReviewSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyReviewSummary getPropertyReviewSummary() {
            return this.propertyReviewSummary;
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
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.__typename, summary.__typename) && Intrinsics.m123810e(this.propertyReviewSummary, summary.propertyReviewSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyReviewSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(__typename=" + this.__typename + ", propertyReviewSummary=" + this.propertyReviewSummary + ")";
        }
    }

    public AndroidPropertyReviewsInfoQuery(@NotNull ContextInput context, @NotNull String propertyId, @NotNull PaginationInput pagination, @NotNull AbstractC46506w0<PropertyReviewFiltersInput> filters) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.context = context;
        this.propertyId = propertyId;
        this.pagination = pagination;
        this.filters = filters;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C60014a.f238606a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PropertyReviewFiltersInput> m179518b() {
        return this.filters;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PaginationInput getPagination() {
        return this.pagination;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m179521a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPropertyReviewsInfoQuery)) {
            return false;
        }
        AndroidPropertyReviewsInfoQuery androidPropertyReviewsInfoQuery = (AndroidPropertyReviewsInfoQuery) other;
        return Intrinsics.m123810e(this.context, androidPropertyReviewsInfoQuery.context) && Intrinsics.m123810e(this.propertyId, androidPropertyReviewsInfoQuery.propertyId) && Intrinsics.m123810e(this.pagination, androidPropertyReviewsInfoQuery.pagination) && Intrinsics.m123810e(this.filters, androidPropertyReviewsInfoQuery.filters);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.pagination.hashCode()) * 31) + this.filters.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7fb1fb30ae9d915da181360084be7325dcc3d45525b71fe1741c999455feab27";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPropertyReviewsInfo";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C68663a.f275131a.m214648a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C60018e.f238614a.m187460a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPropertyReviewsInfoQuery(context=" + this.context + ", propertyId=" + this.propertyId + ", pagination=" + this.pagination + ", filters=" + this.filters + ")";
    }

    public /* synthetic */ AndroidPropertyReviewsInfoQuery(ContextInput contextInput, String str, PaginationInput paginationInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, paginationInput, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}

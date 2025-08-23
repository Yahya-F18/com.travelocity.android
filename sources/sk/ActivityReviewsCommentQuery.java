package sk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.PaginationInput;
import md0.jc3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityReview;
import p779yk.C85656h;
import qa.InterfaceC62145g;
import tk.C72742a1;
import tk.C72752c1;

/* compiled from: ActivityReviewsCommentQuery.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005/$513BS\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J`\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0007HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b&\u0010\u0012J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0012R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b7\u00106R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00078\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b8\u00106¨\u00069"}, m122960d2 = {"Lsk/h;", "Lma/y0;", "Lsk/h$d;", "Lmd0/u40;", "context", "", "activityId", "Lma/w0;", "Lmd0/fm2;", "pagination", "", "Lmd0/u4;", "selections", "Lmd0/jc3;", "shoppingPath", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)Lsk/h;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", "d", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "e", "()Lma/w0;", PhoneLaunchActivity.TAG, "g", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk.h, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityReviewsCommentQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f276188g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaginationInput> pagination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivitySelectedValueInput>> selections;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<jc3> shoppingPath;

    /* compiled from: ActivityReviewsCommentQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsk/h$a;", "", "Lsk/h$e;", "reviewsComponent", "<init>", "(Lsk/h$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsk/h$e;", "()Lsk/h$e;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.h$a, reason: from toString */
    public static final /* data */ class ActivityReviews {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ReviewsComponent reviewsComponent;

        public ActivityReviews(ReviewsComponent reviewsComponent) {
            this.reviewsComponent = reviewsComponent;
        }

        /* renamed from: a, reason: from getter */
        public final ReviewsComponent getReviewsComponent() {
            return this.reviewsComponent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActivityReviews) && Intrinsics.m123810e(this.reviewsComponent, ((ActivityReviews) other).reviewsComponent);
        }

        public int hashCode() {
            ReviewsComponent reviewsComponent = this.reviewsComponent;
            if (reviewsComponent == null) {
                return 0;
            }
            return reviewsComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityReviews(reviewsComponent=" + this.reviewsComponent + ")";
        }
    }

    /* compiled from: ActivityReviewsCommentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsk/h$b;", "", "", "__typename", "Lwk/t6;", "activityReview", "<init>", "(Ljava/lang/String;Lwk/t6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/t6;", "()Lwk/t6;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.h$b, reason: from toString */
    public static final /* data */ class Comment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityReview activityReview;

        public Comment(@NotNull String __typename, @NotNull ActivityReview activityReview) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityReview, "activityReview");
            this.__typename = __typename;
            this.activityReview = activityReview;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityReview getActivityReview() {
            return this.activityReview;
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
            if (!(other instanceof Comment)) {
                return false;
            }
            Comment comment = (Comment) other;
            return Intrinsics.m123810e(this.__typename, comment.__typename) && Intrinsics.m123810e(this.activityReview, comment.activityReview);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityReview.hashCode();
        }

        @NotNull
        public String toString() {
            return "Comment(__typename=" + this.__typename + ", activityReview=" + this.activityReview + ")";
        }
    }

    /* compiled from: ActivityReviewsCommentQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lsk/h$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.h$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m215465a() {
            return "query ActivityReviewsCommentQuery($context: ContextInput!, $activityId: String!, $pagination: PaginationInput, $selections: [ActivitySelectedValueInput!], $shoppingPath: ShoppingPathType) { activityReviews(context: $context, activityId: $activityId, pagination: $pagination, selections: $selections, shoppingPath: $shoppingPath) { reviewsComponent { comments { __typename ...activityReview } } } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment activityReview on ActivityReview { author text reviewedOn formattedActivityDate formattedSubmissionDate overallScoreMessage { __typename ...egdsHeading } userLocation }";
        }

        public Companion() {
        }
    }

    /* compiled from: ActivityReviewsCommentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsk/h$d;", "Lma/y0$a;", "Lsk/h$a;", "activityReviews", "<init>", "(Lsk/h$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsk/h$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsk/h$a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.h$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityReviews activityReviews;

        public Data(@NotNull ActivityReviews activityReviews) {
            Intrinsics.checkNotNullParameter(activityReviews, "activityReviews");
            this.activityReviews = activityReviews;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityReviews getActivityReviews() {
            return this.activityReviews;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.activityReviews, ((Data) other).activityReviews);
        }

        public int hashCode() {
            return this.activityReviews.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(activityReviews=" + this.activityReviews + ")";
        }
    }

    /* compiled from: ActivityReviewsCommentQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lsk/h$e;", "", "", "Lsk/h$b;", "comments", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk.h$e, reason: from toString */
    public static final /* data */ class ReviewsComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Comment> comments;

        public ReviewsComponent(@NotNull List<Comment> comments) {
            Intrinsics.checkNotNullParameter(comments, "comments");
            this.comments = comments;
        }

        @NotNull
        /* renamed from: a */
        public final List<Comment> m215467a() {
            return this.comments;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReviewsComponent) && Intrinsics.m123810e(this.comments, ((ReviewsComponent) other).comments);
        }

        public int hashCode() {
            return this.comments.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewsComponent(comments=" + this.comments + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityReviewsCommentQuery(@NotNull ContextInput context, @NotNull String activityId, @NotNull AbstractC46506w0<PaginationInput> pagination, @NotNull AbstractC46506w0<? extends List<ActivitySelectedValueInput>> selections, @NotNull AbstractC46506w0<? extends jc3> shoppingPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        this.context = context;
        this.activityId = activityId;
        this.pagination = pagination;
        this.selections = selections;
        this.shoppingPath = shoppingPath;
    }

    /* renamed from: b */
    public static /* synthetic */ ActivityReviewsCommentQuery m215455b(ActivityReviewsCommentQuery activityReviewsCommentQuery, ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = activityReviewsCommentQuery.context;
        }
        if ((i14 & 2) != 0) {
            str = activityReviewsCommentQuery.activityId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = activityReviewsCommentQuery.pagination;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w02 = activityReviewsCommentQuery.selections;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w03 = activityReviewsCommentQuery.shoppingPath;
        }
        AbstractC46506w0 abstractC46506w04 = abstractC46506w03;
        AbstractC46506w0 abstractC46506w05 = abstractC46506w0;
        return activityReviewsCommentQuery.m215456a(contextInput, str, abstractC46506w05, abstractC46506w02, abstractC46506w04);
    }

    @NotNull
    /* renamed from: a */
    public final ActivityReviewsCommentQuery m215456a(@NotNull ContextInput context, @NotNull String activityId, @NotNull AbstractC46506w0<PaginationInput> pagination, @NotNull AbstractC46506w0<? extends List<ActivitySelectedValueInput>> selections, @NotNull AbstractC46506w0<? extends jc3> shoppingPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        return new ActivityReviewsCommentQuery(context, activityId, pagination, selections, shoppingPath);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C72742a1.f293667a, false, 1, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m215465a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PaginationInput> m215459e() {
        return this.pagination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityReviewsCommentQuery)) {
            return false;
        }
        ActivityReviewsCommentQuery activityReviewsCommentQuery = (ActivityReviewsCommentQuery) other;
        return Intrinsics.m123810e(this.context, activityReviewsCommentQuery.context) && Intrinsics.m123810e(this.activityId, activityReviewsCommentQuery.activityId) && Intrinsics.m123810e(this.pagination, activityReviewsCommentQuery.pagination) && Intrinsics.m123810e(this.selections, activityReviewsCommentQuery.selections) && Intrinsics.m123810e(this.shoppingPath, activityReviewsCommentQuery.shoppingPath);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<ActivitySelectedValueInput>> m215460f() {
        return this.selections;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<jc3> m215461g() {
        return this.shoppingPath;
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.activityId.hashCode()) * 31) + this.pagination.hashCode()) * 31) + this.selections.hashCode()) * 31) + this.shoppingPath.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5f66865cb2a35cb47fb75d48988adaaa717868427d135c6e1570f59245870561";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ActivityReviewsCommentQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C85656h.f353325a.m269079a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C72752c1.f293693a.m229149a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ActivityReviewsCommentQuery(context=" + this.context + ", activityId=" + this.activityId + ", pagination=" + this.pagination + ", selections=" + this.selections + ", shoppingPath=" + this.shoppingPath + ")";
    }
}

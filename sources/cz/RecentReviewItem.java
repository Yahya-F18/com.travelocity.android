package cz;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentReviewItem.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001e\u001b)/\u001fBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b#\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b\u001b\u0010%R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b \u0010\u0012R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010,\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lcz/i;", "Lma/m0;", "", "__typename", "id", "Lcz/i$e;", "reviewScoreWithDescription", TextNodeElement.JSON_PROPERTY_TEXT, "Lcz/i$d;", "reviewAuthorAttribution", "submissionTimeLocalized", "Lcz/i$c;", "readMore", "Lcz/i$b;", "interactionAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcz/i$e;Ljava/lang/String;Lcz/i$d;Ljava/lang/String;Lcz/i$c;Lcz/i$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lcz/i$e;", "()Lcz/i$e;", "g", "Lcz/i$d;", "()Lcz/i$d;", "i", "j", "Lcz/i$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcz/i$c;", "getReadMore$annotations", "()V", "k", "Lcz/i$b;", "b", "()Lcz/i$b;", "getInteractionAnalytics$annotations", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz.i, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class RecentReviewItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ReviewScoreWithDescription reviewScoreWithDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ReviewAuthorAttribution reviewAuthorAttribution;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String submissionTimeLocalized;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ReadMore readMore;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final InteractionAnalytics interactionAnalytics;

    /* compiled from: RecentReviewItem.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcz/i$a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.i$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public Action(String str) {
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && Intrinsics.m123810e(this.accessibility, ((Action) other).accessibility);
        }

        public int hashCode() {
            String str = this.accessibility;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: RecentReviewItem.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcz/i$b;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.i$b, reason: from toString */
    public static final /* data */ class InteractionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public InteractionAnalytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InteractionAnalytics)) {
                return false;
            }
            InteractionAnalytics interactionAnalytics = (InteractionAnalytics) other;
            return Intrinsics.m123810e(this.linkName, interactionAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, interactionAnalytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractionAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: RecentReviewItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcz/i$c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcz/i$a;", "action", "<init>", "(Ljava/lang/String;Lcz/i$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcz/i$a;", "()Lcz/i$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.i$c, reason: from toString */
    public static final /* data */ class ReadMore {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public ReadMore(@NotNull String text, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(action, "action");
            this.text = text;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadMore)) {
                return false;
            }
            ReadMore readMore = (ReadMore) other;
            return Intrinsics.m123810e(this.text, readMore.text) && Intrinsics.m123810e(this.action, readMore.action);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReadMore(text=" + this.text + ", action=" + this.action + ")";
        }
    }

    /* compiled from: RecentReviewItem.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcz/i$d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.i$d, reason: from toString */
    public static final /* data */ class ReviewAuthorAttribution {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public ReviewAuthorAttribution(String str) {
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReviewAuthorAttribution) && Intrinsics.m123810e(this.text, ((ReviewAuthorAttribution) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewAuthorAttribution(text=" + this.text + ")";
        }
    }

    /* compiled from: RecentReviewItem.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcz/i$e;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.i$e, reason: from toString */
    public static final /* data */ class ReviewScoreWithDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public ReviewScoreWithDescription(String str, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.accessibilityLabel = str;
            this.value = value;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewScoreWithDescription)) {
                return false;
            }
            ReviewScoreWithDescription reviewScoreWithDescription = (ReviewScoreWithDescription) other;
            return Intrinsics.m123810e(this.accessibilityLabel, reviewScoreWithDescription.accessibilityLabel) && Intrinsics.m123810e(this.value, reviewScoreWithDescription.value);
        }

        public int hashCode() {
            String str = this.accessibilityLabel;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewScoreWithDescription(accessibilityLabel=" + this.accessibilityLabel + ", value=" + this.value + ")";
        }
    }

    public RecentReviewItem(@NotNull String __typename, @NotNull String id4, ReviewScoreWithDescription reviewScoreWithDescription, @NotNull String text, ReviewAuthorAttribution reviewAuthorAttribution, @NotNull String submissionTimeLocalized, ReadMore readMore, InteractionAnalytics interactionAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(submissionTimeLocalized, "submissionTimeLocalized");
        this.__typename = __typename;
        this.id = id4;
        this.reviewScoreWithDescription = reviewScoreWithDescription;
        this.text = text;
        this.reviewAuthorAttribution = reviewAuthorAttribution;
        this.submissionTimeLocalized = submissionTimeLocalized;
        this.readMore = readMore;
        this.interactionAnalytics = interactionAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: b, reason: from getter */
    public final InteractionAnalytics getInteractionAnalytics() {
        return this.interactionAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ReadMore getReadMore() {
        return this.readMore;
    }

    /* renamed from: d, reason: from getter */
    public final ReviewAuthorAttribution getReviewAuthorAttribution() {
        return this.reviewAuthorAttribution;
    }

    /* renamed from: e, reason: from getter */
    public final ReviewScoreWithDescription getReviewScoreWithDescription() {
        return this.reviewScoreWithDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentReviewItem)) {
            return false;
        }
        RecentReviewItem recentReviewItem = (RecentReviewItem) other;
        return Intrinsics.m123810e(this.__typename, recentReviewItem.__typename) && Intrinsics.m123810e(this.id, recentReviewItem.id) && Intrinsics.m123810e(this.reviewScoreWithDescription, recentReviewItem.reviewScoreWithDescription) && Intrinsics.m123810e(this.text, recentReviewItem.text) && Intrinsics.m123810e(this.reviewAuthorAttribution, recentReviewItem.reviewAuthorAttribution) && Intrinsics.m123810e(this.submissionTimeLocalized, recentReviewItem.submissionTimeLocalized) && Intrinsics.m123810e(this.readMore, recentReviewItem.readMore) && Intrinsics.m123810e(this.interactionAnalytics, recentReviewItem.interactionAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSubmissionTimeLocalized() {
        return this.submissionTimeLocalized;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.id.hashCode()) * 31;
        ReviewScoreWithDescription reviewScoreWithDescription = this.reviewScoreWithDescription;
        int iHashCode2 = (((iHashCode + (reviewScoreWithDescription == null ? 0 : reviewScoreWithDescription.hashCode())) * 31) + this.text.hashCode()) * 31;
        ReviewAuthorAttribution reviewAuthorAttribution = this.reviewAuthorAttribution;
        int iHashCode3 = (((iHashCode2 + (reviewAuthorAttribution == null ? 0 : reviewAuthorAttribution.hashCode())) * 31) + this.submissionTimeLocalized.hashCode()) * 31;
        ReadMore readMore = this.readMore;
        int iHashCode4 = (iHashCode3 + (readMore == null ? 0 : readMore.hashCode())) * 31;
        InteractionAnalytics interactionAnalytics = this.interactionAnalytics;
        return iHashCode4 + (interactionAnalytics != null ? interactionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecentReviewItem(__typename=" + this.__typename + ", id=" + this.id + ", reviewScoreWithDescription=" + this.reviewScoreWithDescription + ", text=" + this.text + ", reviewAuthorAttribution=" + this.reviewAuthorAttribution + ", submissionTimeLocalized=" + this.submissionTimeLocalized + ", readMore=" + this.readMore + ", interactionAnalytics=" + this.interactionAnalytics + ")";
    }
}

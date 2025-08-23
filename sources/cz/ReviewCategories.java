package cz;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewCategories.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0014B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcz/p;", "Lma/m0;", "", "Lcz/p$b;", "reviewSummaryDetails", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cz.p, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ReviewCategories implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<ReviewSummaryDetail> reviewSummaryDetails;

    /* compiled from: ReviewCategories.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcz/p$a;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.p$a, reason: from toString */
    public static final /* data */ class FormattedRatingOutOfMaxA11y {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public FormattedRatingOutOfMaxA11y(String str, @NotNull String value) {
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
            if (!(other instanceof FormattedRatingOutOfMaxA11y)) {
                return false;
            }
            FormattedRatingOutOfMaxA11y formattedRatingOutOfMaxA11y = (FormattedRatingOutOfMaxA11y) other;
            return Intrinsics.m123810e(this.accessibilityLabel, formattedRatingOutOfMaxA11y.accessibilityLabel) && Intrinsics.m123810e(this.value, formattedRatingOutOfMaxA11y.value);
        }

        public int hashCode() {
            String str = this.accessibilityLabel;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormattedRatingOutOfMaxA11y(accessibilityLabel=" + this.accessibilityLabel + ", value=" + this.value + ")";
        }
    }

    /* compiled from: ReviewCategories.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcz/p$b;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "ratingPercentage", "Lcz/p$a;", "formattedRatingOutOfMaxA11y", "<init>", "(Ljava/lang/String;ILcz/p$a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcz/p$a;", "()Lcz/p$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cz.p$b, reason: from toString */
    public static final /* data */ class ReviewSummaryDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int ratingPercentage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final FormattedRatingOutOfMaxA11y formattedRatingOutOfMaxA11y;

        public ReviewSummaryDetail(@NotNull String label, int i14, @NotNull FormattedRatingOutOfMaxA11y formattedRatingOutOfMaxA11y) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(formattedRatingOutOfMaxA11y, "formattedRatingOutOfMaxA11y");
            this.label = label;
            this.ratingPercentage = i14;
            this.formattedRatingOutOfMaxA11y = formattedRatingOutOfMaxA11y;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FormattedRatingOutOfMaxA11y getFormattedRatingOutOfMaxA11y() {
            return this.formattedRatingOutOfMaxA11y;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: c, reason: from getter */
        public final int getRatingPercentage() {
            return this.ratingPercentage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewSummaryDetail)) {
                return false;
            }
            ReviewSummaryDetail reviewSummaryDetail = (ReviewSummaryDetail) other;
            return Intrinsics.m123810e(this.label, reviewSummaryDetail.label) && this.ratingPercentage == reviewSummaryDetail.ratingPercentage && Intrinsics.m123810e(this.formattedRatingOutOfMaxA11y, reviewSummaryDetail.formattedRatingOutOfMaxA11y);
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + Integer.hashCode(this.ratingPercentage)) * 31) + this.formattedRatingOutOfMaxA11y.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewSummaryDetail(label=" + this.label + ", ratingPercentage=" + this.ratingPercentage + ", formattedRatingOutOfMaxA11y=" + this.formattedRatingOutOfMaxA11y + ")";
        }
    }

    public ReviewCategories(List<ReviewSummaryDetail> list) {
        this.reviewSummaryDetails = list;
    }

    /* renamed from: a */
    public final List<ReviewSummaryDetail> m61502a() {
        return this.reviewSummaryDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReviewCategories) && Intrinsics.m123810e(this.reviewSummaryDetails, ((ReviewCategories) other).reviewSummaryDetails);
    }

    public int hashCode() {
        List<ReviewSummaryDetail> list = this.reviewSummaryDetails;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewCategories(reviewSummaryDetails=" + this.reviewSummaryDetails + ")";
    }
}

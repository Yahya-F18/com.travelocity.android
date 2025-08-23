package i00;

import a00.GuestImages;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import j00.C35861c;
import j00.C35877s;
import java.io.IOException;
import java.util.List;
import k00.ProductTextInfoSectionFragment;
import k00.ReviewCategoryFragment;
import k00.ReviewsCarouselCardFragment;
import k00.UISecondaryButtonFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m00.C45726a;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import re.EgdsStylizedTextFragment;

/* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0013,-(./0123456%789:;+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006<"}, m122960d2 = {"Li00/a;", "Lma/y0;", "Li00/a$d;", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "<init>", "(Lmd0/u40;Lmd0/jx2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/jx2;", "()Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "o", "r", PhoneLaunchActivity.TAG, "g", "h", "k", "l", "n", "p", "q", "e", "i", "j", "m", "s", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i00.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AndroidProductDetailPageReviewsOverviewComponentQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f126177d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Li00/a$a;", "", "Li00/a$e;", "heading", "", "Li00/a$i;", "items", "Li00/a$j;", "nextButton", "Li00/a$m;", "previousButton", "<init>", "(Li00/a$e;Ljava/util/List;Li00/a$j;Li00/a$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Li00/a$e;", "()Li00/a$e;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li00/a$j;", "()Li00/a$j;", "d", "Li00/a$m;", "()Li00/a$m;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$a, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Heading1 heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Item> items;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final NextButton nextButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PreviousButton previousButton;

        public Carousel(Heading1 heading1, List<Item> list, NextButton nextButton, PreviousButton previousButton) {
            this.heading = heading1;
            this.items = list;
            this.nextButton = nextButton;
            this.previousButton = previousButton;
        }

        /* renamed from: a, reason: from getter */
        public final Heading1 getHeading() {
            return this.heading;
        }

        /* renamed from: b */
        public final List<Item> m99110b() {
            return this.items;
        }

        /* renamed from: c, reason: from getter */
        public final NextButton getNextButton() {
            return this.nextButton;
        }

        /* renamed from: d, reason: from getter */
        public final PreviousButton getPreviousButton() {
            return this.previousButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Carousel)) {
                return false;
            }
            Carousel carousel = (Carousel) other;
            return Intrinsics.m123810e(this.heading, carousel.heading) && Intrinsics.m123810e(this.items, carousel.items) && Intrinsics.m123810e(this.nextButton, carousel.nextButton) && Intrinsics.m123810e(this.previousButton, carousel.previousButton);
        }

        public int hashCode() {
            Heading1 heading1 = this.heading;
            int iHashCode = (heading1 == null ? 0 : heading1.hashCode()) * 31;
            List<Item> list = this.items;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            NextButton nextButton = this.nextButton;
            int iHashCode3 = (iHashCode2 + (nextButton == null ? 0 : nextButton.hashCode())) * 31;
            PreviousButton previousButton = this.previousButton;
            return iHashCode3 + (previousButton != null ? previousButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Carousel(heading=" + this.heading + ", items=" + this.items + ", nextButton=" + this.nextButton + ", previousButton=" + this.previousButton + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$b;", "", "", "__typename", "Lk00/w;", "reviewCategoryFragment", "<init>", "(Ljava/lang/String;Lk00/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk00/w;", "()Lk00/w;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$b, reason: from toString */
    public static final /* data */ class Category {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReviewCategoryFragment reviewCategoryFragment;

        public Category(@NotNull String __typename, @NotNull ReviewCategoryFragment reviewCategoryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(reviewCategoryFragment, "reviewCategoryFragment");
            this.__typename = __typename;
            this.reviewCategoryFragment = reviewCategoryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ReviewCategoryFragment getReviewCategoryFragment() {
            return this.reviewCategoryFragment;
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
            if (!(other instanceof Category)) {
                return false;
            }
            Category category = (Category) other;
            return Intrinsics.m123810e(this.__typename, category.__typename) && Intrinsics.m123810e(this.reviewCategoryFragment, category.reviewCategoryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.reviewCategoryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Category(__typename=" + this.__typename + ", reviewCategoryFragment=" + this.reviewCategoryFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Li00/a$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m99115a() {
            return "query AndroidProductDetailPageReviewsOverviewComponent($context: ContextInput!, $productIdentifier: ProductIdentifierInput!) { reviewsOverview(context: $context, productIdentifier: $productIdentifier) { accessibility category { __typename ...reviewCategoryFragment } secondaryDisclaimer superlative { __typename ...egdsStylizedTextFragment } heading { __typename ...egdsStylizedTextFragment } images { __typename ...guestImages } impressionAnalytics { __typename ...clientSideAnalytics } noResultsMessage { __typename ...egdsStylizedTextFragment } overallRating { __typename ...egdsStylizedTextFragment } primaryDisclaimer { __typename ...productTextInfoSectionFragment } sectionHeading { __typename ...egdsStylizedTextFragment } seeAllReviewsButton { __typename ...uISecondaryButtonFragment } carousel { heading { __typename ...egdsStylizedTextFragment } items { __typename ...reviewsCarouselCardFragment } nextButton { __typename ...uISecondaryButtonFragment } previousButton { __typename ...uISecondaryButtonFragment } } tnlFields { key value } } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment reviewCategoryFragment on ReviewsCategorySection { categories { accessibility categoryScore { __typename ...egdsStylizedTextFragment } categoryType { __typename ...egdsStylizedTextFragment } } heading { __typename ...egdsStylizedTextFragment } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment guestImageButton on GuestImageButton { analytics button { accessibility analytics { __typename ...clientSideAnalytics } disabled icon { description } primary } }  fragment guestImages on GuestImages { carousel { closeAnalytics items { analytics image { __typename ...image } previewAnalytics } nextButton { __typename ...guestImageButton } previousButton { __typename ...guestImageButton } scrim { analytics icon { description } text { accessibility text } type } } heading { accessibility text theme weight } link { __typename ...guestImageButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsInlineLinkFragment on EGDSInlineLink { action { accessibility analytics { __typename ...clientSideAnalytics } resource { value __typename } target __typename } disabled linkSize: size text __typename }  fragment productSupportingMessageFragment on ProductSupportingMessage { __typename ... on EGDSPlainText { accessibility text __typename } ... on EGDSInlineLink { __typename ...egdsInlineLinkFragment } }  fragment popUpMessageFragment on PopUpMessage { title openAnalytics { __typename ...clientSideAnalytics } content { __typename ...productSupportingMessageFragment } }  fragment productTextInfoSectionFragment on ProductTextInfoSection { accessibilityText icon { __typename ...iconFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } message { __typename ...popUpMessageFragment } theme title { __typename ...egdsStylizedTextFragment } __typename }  fragment uISecondaryButtonFragment on UISecondaryButton { accessibility egdsElementId analytics { __typename ...clientSideAnalytics } accessibility primary icon { __typename ...iconFragment } }  fragment footerFragment on ReviewFooter { primary { __typename ...egdsStylizedTextFragment } text __typename }  fragment reviewOverviewEgdsStandardLinkFragment on EGDSStandardLink { __typename text icon { __typename ...iconFragment } action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ... on HttpURI { relativePath value } } target useRelativePath } egdsElementId disabled }  fragment reviewsCarouselCardFragment on ReviewsCarouselCard { id disclaimer { __typename ...egdsStylizedTextFragment } message footer { __typename ...footerFragment } heading { __typename ...egdsStylizedTextFragment } impressionAnalytics { __typename ...clientSideAnalytics } link { __typename ...reviewOverviewEgdsStandardLinkFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Li00/a$d;", "Lma/y0$a;", "Li00/a$o;", "reviewsOverview", "<init>", "(Li00/a$o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Li00/a$o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li00/a$o;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ReviewsOverview reviewsOverview;

        public Data(ReviewsOverview reviewsOverview) {
            this.reviewsOverview = reviewsOverview;
        }

        /* renamed from: a, reason: from getter */
        public final ReviewsOverview getReviewsOverview() {
            return this.reviewsOverview;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.reviewsOverview, ((Data) other).reviewsOverview);
        }

        public int hashCode() {
            ReviewsOverview reviewsOverview = this.reviewsOverview;
            if (reviewsOverview == null) {
                return 0;
            }
            return reviewsOverview.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(reviewsOverview=" + this.reviewsOverview + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$e;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$e, reason: from toString */
    public static final /* data */ class Heading1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public Heading1(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof Heading1)) {
                return false;
            }
            Heading1 heading1 = (Heading1) other;
            return Intrinsics.m123810e(this.__typename, heading1.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, heading1.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading1(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$f;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$f, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public Heading(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, heading.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$g;", "", "", "__typename", "La00/f;", "guestImages", "<init>", "(Ljava/lang/String;La00/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La00/f;", "()La00/f;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$g, reason: from toString */
    public static final /* data */ class Images {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GuestImages guestImages;

        public Images(@NotNull String __typename, @NotNull GuestImages guestImages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(guestImages, "guestImages");
            this.__typename = __typename;
            this.guestImages = guestImages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GuestImages getGuestImages() {
            return this.guestImages;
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
            if (!(other instanceof Images)) {
                return false;
            }
            Images images = (Images) other;
            return Intrinsics.m123810e(this.__typename, images.__typename) && Intrinsics.m123810e(this.guestImages, images.guestImages);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.guestImages.hashCode();
        }

        @NotNull
        public String toString() {
            return "Images(__typename=" + this.__typename + ", guestImages=" + this.guestImages + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$h;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$h, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$i;", "", "", "__typename", "Lk00/j0;", "reviewsCarouselCardFragment", "<init>", "(Ljava/lang/String;Lk00/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk00/j0;", "()Lk00/j0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$i, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ReviewsCarouselCardFragment reviewsCarouselCardFragment;

        public Item(@NotNull String __typename, ReviewsCarouselCardFragment reviewsCarouselCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.reviewsCarouselCardFragment = reviewsCarouselCardFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ReviewsCarouselCardFragment getReviewsCarouselCardFragment() {
            return this.reviewsCarouselCardFragment;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.reviewsCarouselCardFragment, item.reviewsCarouselCardFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ReviewsCarouselCardFragment reviewsCarouselCardFragment = this.reviewsCarouselCardFragment;
            return iHashCode + (reviewsCarouselCardFragment == null ? 0 : reviewsCarouselCardFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", reviewsCarouselCardFragment=" + this.reviewsCarouselCardFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$j;", "", "", "__typename", "Lk00/q0;", "uISecondaryButtonFragment", "<init>", "(Ljava/lang/String;Lk00/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk00/q0;", "()Lk00/q0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$j, reason: from toString */
    public static final /* data */ class NextButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UISecondaryButtonFragment uISecondaryButtonFragment;

        public NextButton(@NotNull String __typename, UISecondaryButtonFragment uISecondaryButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uISecondaryButtonFragment = uISecondaryButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UISecondaryButtonFragment getUISecondaryButtonFragment() {
            return this.uISecondaryButtonFragment;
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
            if (!(other instanceof NextButton)) {
                return false;
            }
            NextButton nextButton = (NextButton) other;
            return Intrinsics.m123810e(this.__typename, nextButton.__typename) && Intrinsics.m123810e(this.uISecondaryButtonFragment, nextButton.uISecondaryButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UISecondaryButtonFragment uISecondaryButtonFragment = this.uISecondaryButtonFragment;
            return iHashCode + (uISecondaryButtonFragment == null ? 0 : uISecondaryButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "NextButton(__typename=" + this.__typename + ", uISecondaryButtonFragment=" + this.uISecondaryButtonFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$k;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$k, reason: from toString */
    public static final /* data */ class NoResultsMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public NoResultsMessage(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof NoResultsMessage)) {
                return false;
            }
            NoResultsMessage noResultsMessage = (NoResultsMessage) other;
            return Intrinsics.m123810e(this.__typename, noResultsMessage.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, noResultsMessage.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NoResultsMessage(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$l;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$l, reason: from toString */
    public static final /* data */ class OverallRating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public OverallRating(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof OverallRating)) {
                return false;
            }
            OverallRating overallRating = (OverallRating) other;
            return Intrinsics.m123810e(this.__typename, overallRating.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, overallRating.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OverallRating(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$m;", "", "", "__typename", "Lk00/q0;", "uISecondaryButtonFragment", "<init>", "(Ljava/lang/String;Lk00/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk00/q0;", "()Lk00/q0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$m, reason: from toString */
    public static final /* data */ class PreviousButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UISecondaryButtonFragment uISecondaryButtonFragment;

        public PreviousButton(@NotNull String __typename, UISecondaryButtonFragment uISecondaryButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uISecondaryButtonFragment = uISecondaryButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final UISecondaryButtonFragment getUISecondaryButtonFragment() {
            return this.uISecondaryButtonFragment;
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
            if (!(other instanceof PreviousButton)) {
                return false;
            }
            PreviousButton previousButton = (PreviousButton) other;
            return Intrinsics.m123810e(this.__typename, previousButton.__typename) && Intrinsics.m123810e(this.uISecondaryButtonFragment, previousButton.uISecondaryButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UISecondaryButtonFragment uISecondaryButtonFragment = this.uISecondaryButtonFragment;
            return iHashCode + (uISecondaryButtonFragment == null ? 0 : uISecondaryButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "PreviousButton(__typename=" + this.__typename + ", uISecondaryButtonFragment=" + this.uISecondaryButtonFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$n;", "", "", "__typename", "Lk00/q;", "productTextInfoSectionFragment", "<init>", "(Ljava/lang/String;Lk00/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk00/q;", "()Lk00/q;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$n, reason: from toString */
    public static final /* data */ class PrimaryDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductTextInfoSectionFragment productTextInfoSectionFragment;

        public PrimaryDisclaimer(@NotNull String __typename, @NotNull ProductTextInfoSectionFragment productTextInfoSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productTextInfoSectionFragment, "productTextInfoSectionFragment");
            this.__typename = __typename;
            this.productTextInfoSectionFragment = productTextInfoSectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductTextInfoSectionFragment getProductTextInfoSectionFragment() {
            return this.productTextInfoSectionFragment;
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
            if (!(other instanceof PrimaryDisclaimer)) {
                return false;
            }
            PrimaryDisclaimer primaryDisclaimer = (PrimaryDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, primaryDisclaimer.__typename) && Intrinsics.m123810e(this.productTextInfoSectionFragment, primaryDisclaimer.productTextInfoSectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productTextInfoSectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryDisclaimer(__typename=" + this.__typename + ", productTextInfoSectionFragment=" + this.productTextInfoSectionFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b/\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b0\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b4\u00109R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b7\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b:\u0010?R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b=\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b/\u0010C\u001a\u0004\b@\u0010DR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bE\u0010GR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bH\u0010JR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b2\u0010K\u001a\u0004\b+\u0010LR\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bM\u0010A\u001a\u0004\bM\u0010B¨\u0006N"}, m122960d2 = {"Li00/a$o;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Li00/a$b;", "category", "secondaryDisclaimer", "Li00/a$r;", "superlative", "Li00/a$f;", "heading", "Li00/a$g;", "images", "Li00/a$h;", "impressionAnalytics", "Li00/a$k;", "noResultsMessage", "", "Li00/a$l;", "overallRating", "Li00/a$n;", "primaryDisclaimer", "Li00/a$p;", "sectionHeading", "Li00/a$q;", "seeAllReviewsButton", "Li00/a$a;", "carousel", "Li00/a$s;", "tnlFields", "<init>", "(Ljava/lang/String;Li00/a$b;Ljava/lang/String;Li00/a$r;Li00/a$f;Li00/a$g;Li00/a$h;Li00/a$k;Ljava/util/List;Li00/a$n;Li00/a$p;Li00/a$q;Li00/a$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Li00/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Li00/a$b;", "j", "d", "Li00/a$r;", "m", "()Li00/a$r;", "e", "Li00/a$f;", "()Li00/a$f;", PhoneLaunchActivity.TAG, "Li00/a$g;", "()Li00/a$g;", "g", "Li00/a$h;", "()Li00/a$h;", "h", "Li00/a$k;", "()Li00/a$k;", "i", "Ljava/util/List;", "()Ljava/util/List;", "Li00/a$n;", "()Li00/a$n;", "k", "Li00/a$p;", "()Li00/a$p;", "l", "Li00/a$q;", "()Li00/a$q;", "Li00/a$a;", "()Li00/a$a;", "n", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$o, reason: from toString */
    public static final /* data */ class ReviewsOverview {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Category category;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String secondaryDisclaimer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Superlative superlative;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Heading heading;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Images images;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final NoResultsMessage noResultsMessage;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final List<OverallRating> overallRating;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final PrimaryDisclaimer primaryDisclaimer;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final SectionHeading sectionHeading;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final SeeAllReviewsButton seeAllReviewsButton;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final Carousel carousel;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final List<TnlField> tnlFields;

        public ReviewsOverview(String str, Category category, String str2, Superlative superlative, Heading heading, Images images, ImpressionAnalytics impressionAnalytics, NoResultsMessage noResultsMessage, List<OverallRating> list, PrimaryDisclaimer primaryDisclaimer, SectionHeading sectionHeading, SeeAllReviewsButton seeAllReviewsButton, Carousel carousel, List<TnlField> list2) {
            this.accessibility = str;
            this.category = category;
            this.secondaryDisclaimer = str2;
            this.superlative = superlative;
            this.heading = heading;
            this.images = images;
            this.impressionAnalytics = impressionAnalytics;
            this.noResultsMessage = noResultsMessage;
            this.overallRating = list;
            this.primaryDisclaimer = primaryDisclaimer;
            this.sectionHeading = sectionHeading;
            this.seeAllReviewsButton = seeAllReviewsButton;
            this.carousel = carousel;
            this.tnlFields = list2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final Carousel getCarousel() {
            return this.carousel;
        }

        /* renamed from: c, reason: from getter */
        public final Category getCategory() {
            return this.category;
        }

        /* renamed from: d, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        /* renamed from: e, reason: from getter */
        public final Images getImages() {
            return this.images;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewsOverview)) {
                return false;
            }
            ReviewsOverview reviewsOverview = (ReviewsOverview) other;
            return Intrinsics.m123810e(this.accessibility, reviewsOverview.accessibility) && Intrinsics.m123810e(this.category, reviewsOverview.category) && Intrinsics.m123810e(this.secondaryDisclaimer, reviewsOverview.secondaryDisclaimer) && Intrinsics.m123810e(this.superlative, reviewsOverview.superlative) && Intrinsics.m123810e(this.heading, reviewsOverview.heading) && Intrinsics.m123810e(this.images, reviewsOverview.images) && Intrinsics.m123810e(this.impressionAnalytics, reviewsOverview.impressionAnalytics) && Intrinsics.m123810e(this.noResultsMessage, reviewsOverview.noResultsMessage) && Intrinsics.m123810e(this.overallRating, reviewsOverview.overallRating) && Intrinsics.m123810e(this.primaryDisclaimer, reviewsOverview.primaryDisclaimer) && Intrinsics.m123810e(this.sectionHeading, reviewsOverview.sectionHeading) && Intrinsics.m123810e(this.seeAllReviewsButton, reviewsOverview.seeAllReviewsButton) && Intrinsics.m123810e(this.carousel, reviewsOverview.carousel) && Intrinsics.m123810e(this.tnlFields, reviewsOverview.tnlFields);
        }

        /* renamed from: f, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: g, reason: from getter */
        public final NoResultsMessage getNoResultsMessage() {
            return this.noResultsMessage;
        }

        /* renamed from: h */
        public final List<OverallRating> m99144h() {
            return this.overallRating;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Category category = this.category;
            int iHashCode2 = (iHashCode + (category == null ? 0 : category.hashCode())) * 31;
            String str2 = this.secondaryDisclaimer;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Superlative superlative = this.superlative;
            int iHashCode4 = (iHashCode3 + (superlative == null ? 0 : superlative.hashCode())) * 31;
            Heading heading = this.heading;
            int iHashCode5 = (iHashCode4 + (heading == null ? 0 : heading.hashCode())) * 31;
            Images images = this.images;
            int iHashCode6 = (iHashCode5 + (images == null ? 0 : images.hashCode())) * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            int iHashCode7 = (iHashCode6 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
            NoResultsMessage noResultsMessage = this.noResultsMessage;
            int iHashCode8 = (iHashCode7 + (noResultsMessage == null ? 0 : noResultsMessage.hashCode())) * 31;
            List<OverallRating> list = this.overallRating;
            int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
            PrimaryDisclaimer primaryDisclaimer = this.primaryDisclaimer;
            int iHashCode10 = (iHashCode9 + (primaryDisclaimer == null ? 0 : primaryDisclaimer.hashCode())) * 31;
            SectionHeading sectionHeading = this.sectionHeading;
            int iHashCode11 = (iHashCode10 + (sectionHeading == null ? 0 : sectionHeading.hashCode())) * 31;
            SeeAllReviewsButton seeAllReviewsButton = this.seeAllReviewsButton;
            int iHashCode12 = (iHashCode11 + (seeAllReviewsButton == null ? 0 : seeAllReviewsButton.hashCode())) * 31;
            Carousel carousel = this.carousel;
            int iHashCode13 = (iHashCode12 + (carousel == null ? 0 : carousel.hashCode())) * 31;
            List<TnlField> list2 = this.tnlFields;
            return iHashCode13 + (list2 != null ? list2.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final PrimaryDisclaimer getPrimaryDisclaimer() {
            return this.primaryDisclaimer;
        }

        /* renamed from: j, reason: from getter */
        public final String getSecondaryDisclaimer() {
            return this.secondaryDisclaimer;
        }

        /* renamed from: k, reason: from getter */
        public final SectionHeading getSectionHeading() {
            return this.sectionHeading;
        }

        /* renamed from: l, reason: from getter */
        public final SeeAllReviewsButton getSeeAllReviewsButton() {
            return this.seeAllReviewsButton;
        }

        /* renamed from: m, reason: from getter */
        public final Superlative getSuperlative() {
            return this.superlative;
        }

        /* renamed from: n */
        public final List<TnlField> m99150n() {
            return this.tnlFields;
        }

        @NotNull
        public String toString() {
            return "ReviewsOverview(accessibility=" + this.accessibility + ", category=" + this.category + ", secondaryDisclaimer=" + this.secondaryDisclaimer + ", superlative=" + this.superlative + ", heading=" + this.heading + ", images=" + this.images + ", impressionAnalytics=" + this.impressionAnalytics + ", noResultsMessage=" + this.noResultsMessage + ", overallRating=" + this.overallRating + ", primaryDisclaimer=" + this.primaryDisclaimer + ", sectionHeading=" + this.sectionHeading + ", seeAllReviewsButton=" + this.seeAllReviewsButton + ", carousel=" + this.carousel + ", tnlFields=" + this.tnlFields + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$p;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$p, reason: from toString */
    public static final /* data */ class SectionHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public SectionHeading(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof SectionHeading)) {
                return false;
            }
            SectionHeading sectionHeading = (SectionHeading) other;
            return Intrinsics.m123810e(this.__typename, sectionHeading.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, sectionHeading.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SectionHeading(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$q;", "", "", "__typename", "Lk00/q0;", "uISecondaryButtonFragment", "<init>", "(Ljava/lang/String;Lk00/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk00/q0;", "()Lk00/q0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$q, reason: from toString */
    public static final /* data */ class SeeAllReviewsButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UISecondaryButtonFragment uISecondaryButtonFragment;

        public SeeAllReviewsButton(@NotNull String __typename, @NotNull UISecondaryButtonFragment uISecondaryButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISecondaryButtonFragment, "uISecondaryButtonFragment");
            this.__typename = __typename;
            this.uISecondaryButtonFragment = uISecondaryButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UISecondaryButtonFragment getUISecondaryButtonFragment() {
            return this.uISecondaryButtonFragment;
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
            if (!(other instanceof SeeAllReviewsButton)) {
                return false;
            }
            SeeAllReviewsButton seeAllReviewsButton = (SeeAllReviewsButton) other;
            return Intrinsics.m123810e(this.__typename, seeAllReviewsButton.__typename) && Intrinsics.m123810e(this.uISecondaryButtonFragment, seeAllReviewsButton.uISecondaryButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISecondaryButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeeAllReviewsButton(__typename=" + this.__typename + ", uISecondaryButtonFragment=" + this.uISecondaryButtonFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li00/a$r;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$r, reason: from toString */
    public static final /* data */ class Superlative {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public Superlative(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof Superlative)) {
                return false;
            }
            Superlative superlative = (Superlative) other;
            return Intrinsics.m123810e(this.__typename, superlative.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, superlative.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Superlative(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Li00/a$s;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i00.a$s, reason: from toString */
    public static final /* data */ class TnlField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public TnlField(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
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
            if (!(other instanceof TnlField)) {
                return false;
            }
            TnlField tnlField = (TnlField) other;
            return Intrinsics.m123810e(this.key, tnlField.key) && Intrinsics.m123810e(this.value, tnlField.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    public AndroidProductDetailPageReviewsOverviewComponentQuery(@NotNull ContextInput context, @NotNull ProductIdentifierInput productIdentifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        this.context = context;
        this.productIdentifier = productIdentifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C35861c.f137291a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ProductIdentifierInput getProductIdentifier() {
        return this.productIdentifier;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m99115a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidProductDetailPageReviewsOverviewComponentQuery)) {
            return false;
        }
        AndroidProductDetailPageReviewsOverviewComponentQuery androidProductDetailPageReviewsOverviewComponentQuery = (AndroidProductDetailPageReviewsOverviewComponentQuery) other;
        return Intrinsics.m123810e(this.context, androidProductDetailPageReviewsOverviewComponentQuery.context) && Intrinsics.m123810e(this.productIdentifier, androidProductDetailPageReviewsOverviewComponentQuery.productIdentifier);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.productIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c6d2c5653fcee53ceaace3bfb4cea4c9f1c271d1b04b9732968f4562a008a985";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AndroidProductDetailPageReviewsOverviewComponent";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C45726a.f183611a.m144073a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C35877s.f137339a.m107254a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidProductDetailPageReviewsOverviewComponentQuery(context=" + this.context + ", productIdentifier=" + this.productIdentifier + ")";
    }
}

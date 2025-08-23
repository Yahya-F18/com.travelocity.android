package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import nu.InsurtechClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechShoppingModuleBottomInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001b\u001eB1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lku/i8;", "Lma/m0;", "", "Lku/i8$a;", "disclaimers", "Lku/i8$b;", "egClickstreamAnalyticsData", "Lku/i8$c;", "link", "<init>", "(Ljava/util/List;Ljava/util/List;Lku/i8$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Lku/i8$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/i8$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.i8, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechShoppingModuleBottomInfoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Disclaimer> disclaimers;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<EgClickstreamAnalyticsDatum> egClickstreamAnalyticsData;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Link link;

    /* compiled from: InsurtechShoppingModuleBottomInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i8$a;", "", "", "__typename", "Lku/a3;", "insurtechInfoSectionFragment", "<init>", "(Ljava/lang/String;Lku/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/a3;", "()Lku/a3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i8$a, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechInfoSectionFragment insurtechInfoSectionFragment;

        public Disclaimer(@NotNull String __typename, InsurtechInfoSectionFragment insurtechInfoSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechInfoSectionFragment = insurtechInfoSectionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechInfoSectionFragment getInsurtechInfoSectionFragment() {
            return this.insurtechInfoSectionFragment;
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
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.__typename, disclaimer.__typename) && Intrinsics.m123810e(this.insurtechInfoSectionFragment, disclaimer.insurtechInfoSectionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechInfoSectionFragment insurtechInfoSectionFragment = this.insurtechInfoSectionFragment;
            return iHashCode + (insurtechInfoSectionFragment == null ? 0 : insurtechInfoSectionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Disclaimer(__typename=" + this.__typename + ", insurtechInfoSectionFragment=" + this.insurtechInfoSectionFragment + ")";
        }
    }

    /* compiled from: InsurtechShoppingModuleBottomInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i8$b;", "", "", "__typename", "Lnu/r;", "insurtechClickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/r;", "()Lnu/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i8$b, reason: from toString */
    public static final /* data */ class EgClickstreamAnalyticsDatum {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;

        public EgClickstreamAnalyticsDatum(@NotNull String __typename, @NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechClickstreamAnalyticsData, "insurtechClickstreamAnalyticsData");
            this.__typename = __typename;
            this.insurtechClickstreamAnalyticsData = insurtechClickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalyticsData getInsurtechClickstreamAnalyticsData() {
            return this.insurtechClickstreamAnalyticsData;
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
            if (!(other instanceof EgClickstreamAnalyticsDatum)) {
                return false;
            }
            EgClickstreamAnalyticsDatum egClickstreamAnalyticsDatum = (EgClickstreamAnalyticsDatum) other;
            return Intrinsics.m123810e(this.__typename, egClickstreamAnalyticsDatum.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalyticsData, egClickstreamAnalyticsDatum.insurtechClickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickstreamAnalyticsDatum(__typename=" + this.__typename + ", insurtechClickstreamAnalyticsData=" + this.insurtechClickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: InsurtechShoppingModuleBottomInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/i8$c;", "", "", "__typename", "Lku/o9;", "insurtechStandardLinkWrapper", "<init>", "(Ljava/lang/String;Lku/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/o9;", "()Lku/o9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.i8$c, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechStandardLinkWrapper insurtechStandardLinkWrapper;

        public Link(@NotNull String __typename, @NotNull InsurtechStandardLinkWrapper insurtechStandardLinkWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechStandardLinkWrapper, "insurtechStandardLinkWrapper");
            this.__typename = __typename;
            this.insurtechStandardLinkWrapper = insurtechStandardLinkWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechStandardLinkWrapper getInsurtechStandardLinkWrapper() {
            return this.insurtechStandardLinkWrapper;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.insurtechStandardLinkWrapper, link.insurtechStandardLinkWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechStandardLinkWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", insurtechStandardLinkWrapper=" + this.insurtechStandardLinkWrapper + ")";
        }
    }

    public InsurtechShoppingModuleBottomInfoFragment(List<Disclaimer> list, List<EgClickstreamAnalyticsDatum> list2, Link link) {
        this.disclaimers = list;
        this.egClickstreamAnalyticsData = list2;
        this.link = link;
    }

    /* renamed from: a */
    public final List<Disclaimer> m132146a() {
        return this.disclaimers;
    }

    /* renamed from: b */
    public final List<EgClickstreamAnalyticsDatum> m132147b() {
        return this.egClickstreamAnalyticsData;
    }

    /* renamed from: c, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechShoppingModuleBottomInfoFragment)) {
            return false;
        }
        InsurtechShoppingModuleBottomInfoFragment insurtechShoppingModuleBottomInfoFragment = (InsurtechShoppingModuleBottomInfoFragment) other;
        return Intrinsics.m123810e(this.disclaimers, insurtechShoppingModuleBottomInfoFragment.disclaimers) && Intrinsics.m123810e(this.egClickstreamAnalyticsData, insurtechShoppingModuleBottomInfoFragment.egClickstreamAnalyticsData) && Intrinsics.m123810e(this.link, insurtechShoppingModuleBottomInfoFragment.link);
    }

    public int hashCode() {
        List<Disclaimer> list = this.disclaimers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<EgClickstreamAnalyticsDatum> list2 = this.egClickstreamAnalyticsData;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Link link = this.link;
        return iHashCode2 + (link != null ? link.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechShoppingModuleBottomInfoFragment(disclaimers=" + this.disclaimers + ", egClickstreamAnalyticsData=" + this.egClickstreamAnalyticsData + ", link=" + this.link + ")";
    }
}

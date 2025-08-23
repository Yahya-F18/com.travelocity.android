package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.bn1;
import md0.yj0;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;

/* compiled from: VacDynamicCardFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\n4+)-$& 2\"/Bu\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b+\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b-\u0010.R(\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010!\u0012\u0004\b0\u00101\u001a\u0004\b \u0010#R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010!\u001a\u0004\b$\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010#¨\u00065"}, m122960d2 = {"Lte/m2;", "Lma/m0;", "", "Lte/m2$c;", "analytics", "Lte/m2$g;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lmd0/bn1;", "imagePosition", "Lte/m2$h;", "imageOverlays", "Lte/m2$a;", "action", "Lte/m2$e;", "elements", "Lte/m2$f;", "footer", "Lte/m2$d;", "content", "<init>", "(Ljava/util/List;Lte/m2$g;Lmd0/bn1;Ljava/util/List;Lte/m2$a;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "Lte/m2$g;", PhoneLaunchActivity.TAG, "()Lte/m2$g;", "Lmd0/bn1;", "h", "()Lmd0/bn1;", "g", "Lte/m2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lte/m2$a;", "i", "getElements$annotations", "()V", "j", "k", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.m2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VacDynamicCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final bn1 imagePosition;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ImageOverlay> imageOverlays;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Action1 action;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Element> elements;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Footer> footer;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<Content> content;

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/m2$a;", "", "", "__typename", "Lte/j0;", "dynamicCardActionFragment", "<init>", "(Ljava/lang/String;Lte/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/j0;", "()Lte/j0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DynamicCardActionFragment dynamicCardActionFragment;

        public Action1(@NotNull String __typename, @NotNull DynamicCardActionFragment dynamicCardActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dynamicCardActionFragment, "dynamicCardActionFragment");
            this.__typename = __typename;
            this.dynamicCardActionFragment = dynamicCardActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DynamicCardActionFragment getDynamicCardActionFragment() {
            return this.dynamicCardActionFragment;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.dynamicCardActionFragment, action1.dynamicCardActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dynamicCardActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", dynamicCardActionFragment=" + this.dynamicCardActionFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/m2$b;", "", "", "__typename", "Lte/j0;", "dynamicCardActionFragment", "<init>", "(Ljava/lang/String;Lte/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/j0;", "()Lte/j0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DynamicCardActionFragment dynamicCardActionFragment;

        public Action(@NotNull String __typename, @NotNull DynamicCardActionFragment dynamicCardActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dynamicCardActionFragment, "dynamicCardActionFragment");
            this.__typename = __typename;
            this.dynamicCardActionFragment = dynamicCardActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DynamicCardActionFragment getDynamicCardActionFragment() {
            return this.dynamicCardActionFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.dynamicCardActionFragment, action.dynamicCardActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dynamicCardActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", dynamicCardActionFragment=" + this.dynamicCardActionFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/m2$c;", "", "", "__typename", "Lre/pf0;", "vacAnalyticsFragment", "<init>", "(Ljava/lang/String;Lre/pf0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pf0;", "()Lre/pf0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$c, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacAnalyticsFragment vacAnalyticsFragment;

        public Analytic(@NotNull String __typename, @NotNull VacAnalyticsFragment vacAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacAnalyticsFragment, "vacAnalyticsFragment");
            this.__typename = __typename;
            this.vacAnalyticsFragment = vacAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacAnalyticsFragment getVacAnalyticsFragment() {
            return this.vacAnalyticsFragment;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.vacAnalyticsFragment, analytic.vacAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", vacAnalyticsFragment=" + this.vacAnalyticsFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/m2$d;", "", "", "__typename", "Lte/s1;", "dynamicCardGroupFragment", "<init>", "(Ljava/lang/String;Lte/s1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/s1;", "()Lte/s1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DynamicCardGroupFragment dynamicCardGroupFragment;

        public Content(@NotNull String __typename, DynamicCardGroupFragment dynamicCardGroupFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dynamicCardGroupFragment = dynamicCardGroupFragment;
        }

        /* renamed from: a, reason: from getter */
        public final DynamicCardGroupFragment getDynamicCardGroupFragment() {
            return this.dynamicCardGroupFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.dynamicCardGroupFragment, content.dynamicCardGroupFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DynamicCardGroupFragment dynamicCardGroupFragment = this.dynamicCardGroupFragment;
            return iHashCode + (dynamicCardGroupFragment == null ? 0 : dynamicCardGroupFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", dynamicCardGroupFragment=" + this.dynamicCardGroupFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lte/m2$e;", "", "", "__typename", "Lte/l1;", "dynamicCardContentFragment", "Lte/s1;", "dynamicCardGroupFragment", "Lte/a1;", "dynamicCardCompositionFragment", "<init>", "(Ljava/lang/String;Lte/l1;Lte/s1;Lte/a1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lte/l1;", "()Lte/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lte/s1;", "()Lte/s1;", "Lte/a1;", "()Lte/a1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$e, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DynamicCardContentFragment dynamicCardContentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DynamicCardGroupFragment dynamicCardGroupFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DynamicCardCompositionFragment dynamicCardCompositionFragment;

        public Element(@NotNull String __typename, DynamicCardContentFragment dynamicCardContentFragment, DynamicCardGroupFragment dynamicCardGroupFragment, DynamicCardCompositionFragment dynamicCardCompositionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dynamicCardContentFragment = dynamicCardContentFragment;
            this.dynamicCardGroupFragment = dynamicCardGroupFragment;
            this.dynamicCardCompositionFragment = dynamicCardCompositionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final DynamicCardCompositionFragment getDynamicCardCompositionFragment() {
            return this.dynamicCardCompositionFragment;
        }

        /* renamed from: b, reason: from getter */
        public final DynamicCardContentFragment getDynamicCardContentFragment() {
            return this.dynamicCardContentFragment;
        }

        /* renamed from: c, reason: from getter */
        public final DynamicCardGroupFragment getDynamicCardGroupFragment() {
            return this.dynamicCardGroupFragment;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.dynamicCardContentFragment, element.dynamicCardContentFragment) && Intrinsics.m123810e(this.dynamicCardGroupFragment, element.dynamicCardGroupFragment) && Intrinsics.m123810e(this.dynamicCardCompositionFragment, element.dynamicCardCompositionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DynamicCardContentFragment dynamicCardContentFragment = this.dynamicCardContentFragment;
            int iHashCode2 = (iHashCode + (dynamicCardContentFragment == null ? 0 : dynamicCardContentFragment.hashCode())) * 31;
            DynamicCardGroupFragment dynamicCardGroupFragment = this.dynamicCardGroupFragment;
            int iHashCode3 = (iHashCode2 + (dynamicCardGroupFragment == null ? 0 : dynamicCardGroupFragment.hashCode())) * 31;
            DynamicCardCompositionFragment dynamicCardCompositionFragment = this.dynamicCardCompositionFragment;
            return iHashCode3 + (dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", dynamicCardContentFragment=" + this.dynamicCardContentFragment + ", dynamicCardGroupFragment=" + this.dynamicCardGroupFragment + ", dynamicCardCompositionFragment=" + this.dynamicCardCompositionFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/m2$f;", "", "", "__typename", "Lte/l1;", "dynamicCardContentFragment", "<init>", "(Ljava/lang/String;Lte/l1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/l1;", "()Lte/l1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$f, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DynamicCardContentFragment dynamicCardContentFragment;

        public Footer(@NotNull String __typename, DynamicCardContentFragment dynamicCardContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dynamicCardContentFragment = dynamicCardContentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final DynamicCardContentFragment getDynamicCardContentFragment() {
            return this.dynamicCardContentFragment;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.dynamicCardContentFragment, footer.dynamicCardContentFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DynamicCardContentFragment dynamicCardContentFragment = this.dynamicCardContentFragment;
            return iHashCode + (dynamicCardContentFragment == null ? 0 : dynamicCardContentFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", dynamicCardContentFragment=" + this.dynamicCardContentFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lte/m2$g;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$g, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        public Image(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.m123810e(this.url, ((Image) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(url=" + this.url + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lte/m2$h;", "", "", "__typename", "Lte/m2$j;", "onDynamicCardOverlayToggle", "Lte/m2$i;", "onDynamicCardOverlayText", "<init>", "(Ljava/lang/String;Lte/m2$j;Lte/m2$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lte/m2$j;", "()Lte/m2$j;", "Lte/m2$i;", "()Lte/m2$i;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$h, reason: from toString */
    public static final /* data */ class ImageOverlay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnDynamicCardOverlayToggle onDynamicCardOverlayToggle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnDynamicCardOverlayText onDynamicCardOverlayText;

        public ImageOverlay(@NotNull String __typename, OnDynamicCardOverlayToggle onDynamicCardOverlayToggle, OnDynamicCardOverlayText onDynamicCardOverlayText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onDynamicCardOverlayToggle = onDynamicCardOverlayToggle;
            this.onDynamicCardOverlayText = onDynamicCardOverlayText;
        }

        /* renamed from: a, reason: from getter */
        public final OnDynamicCardOverlayText getOnDynamicCardOverlayText() {
            return this.onDynamicCardOverlayText;
        }

        /* renamed from: b, reason: from getter */
        public final OnDynamicCardOverlayToggle getOnDynamicCardOverlayToggle() {
            return this.onDynamicCardOverlayToggle;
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
            if (!(other instanceof ImageOverlay)) {
                return false;
            }
            ImageOverlay imageOverlay = (ImageOverlay) other;
            return Intrinsics.m123810e(this.__typename, imageOverlay.__typename) && Intrinsics.m123810e(this.onDynamicCardOverlayToggle, imageOverlay.onDynamicCardOverlayToggle) && Intrinsics.m123810e(this.onDynamicCardOverlayText, imageOverlay.onDynamicCardOverlayText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnDynamicCardOverlayToggle onDynamicCardOverlayToggle = this.onDynamicCardOverlayToggle;
            int iHashCode2 = (iHashCode + (onDynamicCardOverlayToggle == null ? 0 : onDynamicCardOverlayToggle.hashCode())) * 31;
            OnDynamicCardOverlayText onDynamicCardOverlayText = this.onDynamicCardOverlayText;
            return iHashCode2 + (onDynamicCardOverlayText != null ? onDynamicCardOverlayText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImageOverlay(__typename=" + this.__typename + ", onDynamicCardOverlayToggle=" + this.onDynamicCardOverlayToggle + ", onDynamicCardOverlayText=" + this.onDynamicCardOverlayText + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/m2$i;", "", "", "title", "Lmd0/yj0;", "position", "<init>", "(Ljava/lang/String;Lmd0/yj0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/yj0;", "()Lmd0/yj0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$i, reason: from toString */
    public static final /* data */ class OnDynamicCardOverlayText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final yj0 position;

        public OnDynamicCardOverlayText(@NotNull String title, @NotNull yj0 position) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(position, "position");
            this.title = title;
            this.position = position;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final yj0 getPosition() {
            return this.position;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDynamicCardOverlayText)) {
                return false;
            }
            OnDynamicCardOverlayText onDynamicCardOverlayText = (OnDynamicCardOverlayText) other;
            return Intrinsics.m123810e(this.title, onDynamicCardOverlayText.title) && this.position == onDynamicCardOverlayText.position;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.position.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDynamicCardOverlayText(title=" + this.title + ", position=" + this.position + ")";
        }
    }

    /* compiled from: VacDynamicCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lte/m2$j;", "", "Lmd0/yj0;", "position", "", "selected", "Lte/m2$b;", "action", "<init>", "(Lmd0/yj0;Ljava/lang/Boolean;Lte/m2$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/yj0;", "b", "()Lmd0/yj0;", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "Lte/m2$b;", "()Lte/m2$b;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.m2$j, reason: from toString */
    public static final /* data */ class OnDynamicCardOverlayToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final yj0 position;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean selected;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Action action;

        public OnDynamicCardOverlayToggle(@NotNull yj0 position, Boolean bool, Action action) {
            Intrinsics.checkNotNullParameter(position, "position");
            this.position = position;
            this.selected = bool;
            this.action = action;
        }

        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final yj0 getPosition() {
            return this.position;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getSelected() {
            return this.selected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDynamicCardOverlayToggle)) {
                return false;
            }
            OnDynamicCardOverlayToggle onDynamicCardOverlayToggle = (OnDynamicCardOverlayToggle) other;
            return this.position == onDynamicCardOverlayToggle.position && Intrinsics.m123810e(this.selected, onDynamicCardOverlayToggle.selected) && Intrinsics.m123810e(this.action, onDynamicCardOverlayToggle.action);
        }

        public int hashCode() {
            int iHashCode = this.position.hashCode() * 31;
            Boolean bool = this.selected;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Action action = this.action;
            return iHashCode2 + (action != null ? action.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnDynamicCardOverlayToggle(position=" + this.position + ", selected=" + this.selected + ", action=" + this.action + ")";
        }
    }

    public VacDynamicCardFragment(List<Analytic> list, Image image, bn1 bn1Var, List<ImageOverlay> list2, Action1 action1, List<Element> list3, List<Footer> list4, List<Content> list5) {
        this.analytics = list;
        this.image = image;
        this.imagePosition = bn1Var;
        this.imageOverlays = list2;
        this.action = action1;
        this.elements = list3;
        this.footer = list4;
        this.content = list5;
    }

    /* renamed from: a, reason: from getter */
    public final Action1 getAction() {
        return this.action;
    }

    /* renamed from: b */
    public final List<Analytic> m225879b() {
        return this.analytics;
    }

    /* renamed from: c */
    public final List<Content> m225880c() {
        return this.content;
    }

    /* renamed from: d */
    public final List<Element> m225881d() {
        return this.elements;
    }

    /* renamed from: e */
    public final List<Footer> m225882e() {
        return this.footer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacDynamicCardFragment)) {
            return false;
        }
        VacDynamicCardFragment vacDynamicCardFragment = (VacDynamicCardFragment) other;
        return Intrinsics.m123810e(this.analytics, vacDynamicCardFragment.analytics) && Intrinsics.m123810e(this.image, vacDynamicCardFragment.image) && this.imagePosition == vacDynamicCardFragment.imagePosition && Intrinsics.m123810e(this.imageOverlays, vacDynamicCardFragment.imageOverlays) && Intrinsics.m123810e(this.action, vacDynamicCardFragment.action) && Intrinsics.m123810e(this.elements, vacDynamicCardFragment.elements) && Intrinsics.m123810e(this.footer, vacDynamicCardFragment.footer) && Intrinsics.m123810e(this.content, vacDynamicCardFragment.content);
    }

    /* renamed from: f, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* renamed from: g */
    public final List<ImageOverlay> m225884g() {
        return this.imageOverlays;
    }

    /* renamed from: h, reason: from getter */
    public final bn1 getImagePosition() {
        return this.imagePosition;
    }

    public int hashCode() {
        List<Analytic> list = this.analytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Image image = this.image;
        int iHashCode2 = (iHashCode + (image == null ? 0 : image.hashCode())) * 31;
        bn1 bn1Var = this.imagePosition;
        int iHashCode3 = (iHashCode2 + (bn1Var == null ? 0 : bn1Var.hashCode())) * 31;
        List<ImageOverlay> list2 = this.imageOverlays;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Action1 action1 = this.action;
        int iHashCode5 = (iHashCode4 + (action1 == null ? 0 : action1.hashCode())) * 31;
        List<Element> list3 = this.elements;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Footer> list4 = this.footer;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Content> list5 = this.content;
        return iHashCode7 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VacDynamicCardFragment(analytics=" + this.analytics + ", image=" + this.image + ", imagePosition=" + this.imagePosition + ", imageOverlays=" + this.imageOverlays + ", action=" + this.action + ", elements=" + this.elements + ", footer=" + this.footer + ", content=" + this.content + ")";
    }
}

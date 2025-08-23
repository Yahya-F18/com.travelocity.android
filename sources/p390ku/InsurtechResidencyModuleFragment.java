package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: InsurtechResidencyModuleFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001e! -0\"Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001e\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b%\u0010*R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b(\u00103¨\u00064"}, m122960d2 = {"Lku/o6;", "Lma/m0;", "", "heading", "errorMessage", "Lku/o6$d;", "residencyDetails", "Lku/o6$c;", "graphic", "Lku/o6$e;", "residencyNotAvailable", "", "Lku/o6$a;", "content", "Lku/o6$b;", "egClickstreamAnalytics", "Lku/o6$f;", "toolTip", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lku/o6$d;Lku/o6$c;Lku/o6$e;Ljava/util/List;Ljava/util/List;Lku/o6$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lku/o6$d;", "()Lku/o6$d;", "g", "Lku/o6$c;", "()Lku/o6$c;", "h", "Lku/o6$e;", "()Lku/o6$e;", "i", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "j", "b", "k", "Lku/o6$f;", "()Lku/o6$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.o6, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechResidencyModuleFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ResidencyDetails residencyDetails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ResidencyNotAvailable residencyNotAvailable;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Content> content;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<EgClickstreamAnalytic> egClickstreamAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ToolTip toolTip;

    /* compiled from: InsurtechResidencyModuleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/o6$a;", "", "", "__typename", "Lku/xa;", "insurtechTextWrapperElement", "<init>", "(Ljava/lang/String;Lku/xa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/xa;", "()Lku/xa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.o6$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechTextWrapperElement insurtechTextWrapperElement;

        public Content(@NotNull String __typename, @NotNull InsurtechTextWrapperElement insurtechTextWrapperElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechTextWrapperElement, "insurtechTextWrapperElement");
            this.__typename = __typename;
            this.insurtechTextWrapperElement = insurtechTextWrapperElement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechTextWrapperElement getInsurtechTextWrapperElement() {
            return this.insurtechTextWrapperElement;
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
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.insurtechTextWrapperElement, content.insurtechTextWrapperElement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechTextWrapperElement.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", insurtechTextWrapperElement=" + this.insurtechTextWrapperElement + ")";
        }
    }

    /* compiled from: InsurtechResidencyModuleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/o6$b;", "", "", "__typename", "Lnu/r;", "insurtechClickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/r;", "()Lnu/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.o6$b, reason: from toString */
    public static final /* data */ class EgClickstreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;

        public EgClickstreamAnalytic(@NotNull String __typename, @NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData) {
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
            if (!(other instanceof EgClickstreamAnalytic)) {
                return false;
            }
            EgClickstreamAnalytic egClickstreamAnalytic = (EgClickstreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egClickstreamAnalytic.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalyticsData, egClickstreamAnalytic.insurtechClickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickstreamAnalytic(__typename=" + this.__typename + ", insurtechClickstreamAnalyticsData=" + this.insurtechClickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: InsurtechResidencyModuleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/o6$c;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.o6$c, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: InsurtechResidencyModuleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/o6$d;", "", "", "__typename", "Lku/z6;", "insurtechResidencySectionFragment", "<init>", "(Ljava/lang/String;Lku/z6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/z6;", "()Lku/z6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.o6$d, reason: from toString */
    public static final /* data */ class ResidencyDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechResidencySectionFragment insurtechResidencySectionFragment;

        public ResidencyDetails(@NotNull String __typename, @NotNull InsurtechResidencySectionFragment insurtechResidencySectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechResidencySectionFragment, "insurtechResidencySectionFragment");
            this.__typename = __typename;
            this.insurtechResidencySectionFragment = insurtechResidencySectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechResidencySectionFragment getInsurtechResidencySectionFragment() {
            return this.insurtechResidencySectionFragment;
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
            if (!(other instanceof ResidencyDetails)) {
                return false;
            }
            ResidencyDetails residencyDetails = (ResidencyDetails) other;
            return Intrinsics.m123810e(this.__typename, residencyDetails.__typename) && Intrinsics.m123810e(this.insurtechResidencySectionFragment, residencyDetails.insurtechResidencySectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechResidencySectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResidencyDetails(__typename=" + this.__typename + ", insurtechResidencySectionFragment=" + this.insurtechResidencySectionFragment + ")";
        }
    }

    /* compiled from: InsurtechResidencyModuleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/o6$e;", "", "", "__typename", "Lku/u;", "insurtechBanner", "<init>", "(Ljava/lang/String;Lku/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/u;", "()Lku/u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.o6$e, reason: from toString */
    public static final /* data */ class ResidencyNotAvailable {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBanner insurtechBanner;

        public ResidencyNotAvailable(@NotNull String __typename, @NotNull InsurtechBanner insurtechBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBanner, "insurtechBanner");
            this.__typename = __typename;
            this.insurtechBanner = insurtechBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBanner getInsurtechBanner() {
            return this.insurtechBanner;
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
            if (!(other instanceof ResidencyNotAvailable)) {
                return false;
            }
            ResidencyNotAvailable residencyNotAvailable = (ResidencyNotAvailable) other;
            return Intrinsics.m123810e(this.__typename, residencyNotAvailable.__typename) && Intrinsics.m123810e(this.insurtechBanner, residencyNotAvailable.insurtechBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResidencyNotAvailable(__typename=" + this.__typename + ", insurtechBanner=" + this.insurtechBanner + ")";
        }
    }

    /* compiled from: InsurtechResidencyModuleFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/o6$f;", "", "", "__typename", "Lnu/b0;", "insurtechExperienceDialogTrigger", "<init>", "(Ljava/lang/String;Lnu/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/b0;", "()Lnu/b0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.o6$f, reason: from toString */
    public static final /* data */ class ToolTip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger;

        public ToolTip(@NotNull String __typename, @NotNull InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechExperienceDialogTrigger, "insurtechExperienceDialogTrigger");
            this.__typename = __typename;
            this.insurtechExperienceDialogTrigger = insurtechExperienceDialogTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechExperienceDialogTrigger getInsurtechExperienceDialogTrigger() {
            return this.insurtechExperienceDialogTrigger;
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
            if (!(other instanceof ToolTip)) {
                return false;
            }
            ToolTip toolTip = (ToolTip) other;
            return Intrinsics.m123810e(this.__typename, toolTip.__typename) && Intrinsics.m123810e(this.insurtechExperienceDialogTrigger, toolTip.insurtechExperienceDialogTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechExperienceDialogTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolTip(__typename=" + this.__typename + ", insurtechExperienceDialogTrigger=" + this.insurtechExperienceDialogTrigger + ")";
        }
    }

    public InsurtechResidencyModuleFragment(String str, String str2, ResidencyDetails residencyDetails, Graphic graphic, ResidencyNotAvailable residencyNotAvailable, List<Content> list, List<EgClickstreamAnalytic> list2, ToolTip toolTip) {
        this.heading = str;
        this.errorMessage = str2;
        this.residencyDetails = residencyDetails;
        this.graphic = graphic;
        this.residencyNotAvailable = residencyNotAvailable;
        this.content = list;
        this.egClickstreamAnalytics = list2;
        this.toolTip = toolTip;
    }

    /* renamed from: a */
    public final List<Content> m132382a() {
        return this.content;
    }

    /* renamed from: b */
    public final List<EgClickstreamAnalytic> m132383b() {
        return this.egClickstreamAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: d, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechResidencyModuleFragment)) {
            return false;
        }
        InsurtechResidencyModuleFragment insurtechResidencyModuleFragment = (InsurtechResidencyModuleFragment) other;
        return Intrinsics.m123810e(this.heading, insurtechResidencyModuleFragment.heading) && Intrinsics.m123810e(this.errorMessage, insurtechResidencyModuleFragment.errorMessage) && Intrinsics.m123810e(this.residencyDetails, insurtechResidencyModuleFragment.residencyDetails) && Intrinsics.m123810e(this.graphic, insurtechResidencyModuleFragment.graphic) && Intrinsics.m123810e(this.residencyNotAvailable, insurtechResidencyModuleFragment.residencyNotAvailable) && Intrinsics.m123810e(this.content, insurtechResidencyModuleFragment.content) && Intrinsics.m123810e(this.egClickstreamAnalytics, insurtechResidencyModuleFragment.egClickstreamAnalytics) && Intrinsics.m123810e(this.toolTip, insurtechResidencyModuleFragment.toolTip);
    }

    /* renamed from: f, reason: from getter */
    public final ResidencyDetails getResidencyDetails() {
        return this.residencyDetails;
    }

    /* renamed from: g, reason: from getter */
    public final ResidencyNotAvailable getResidencyNotAvailable() {
        return this.residencyNotAvailable;
    }

    /* renamed from: h, reason: from getter */
    public final ToolTip getToolTip() {
        return this.toolTip;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ResidencyDetails residencyDetails = this.residencyDetails;
        int iHashCode3 = (iHashCode2 + (residencyDetails == null ? 0 : residencyDetails.hashCode())) * 31;
        Graphic graphic = this.graphic;
        int iHashCode4 = (iHashCode3 + (graphic == null ? 0 : graphic.hashCode())) * 31;
        ResidencyNotAvailable residencyNotAvailable = this.residencyNotAvailable;
        int iHashCode5 = (iHashCode4 + (residencyNotAvailable == null ? 0 : residencyNotAvailable.hashCode())) * 31;
        List<Content> list = this.content;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<EgClickstreamAnalytic> list2 = this.egClickstreamAnalytics;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ToolTip toolTip = this.toolTip;
        return iHashCode7 + (toolTip != null ? toolTip.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechResidencyModuleFragment(heading=" + this.heading + ", errorMessage=" + this.errorMessage + ", residencyDetails=" + this.residencyDetails + ", graphic=" + this.graphic + ", residencyNotAvailable=" + this.residencyNotAvailable + ", content=" + this.content + ", egClickstreamAnalytics=" + this.egClickstreamAnalytics + ", toolTip=" + this.toolTip + ")";
    }
}

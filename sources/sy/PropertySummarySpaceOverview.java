package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.PropertyInfoContent;

/* compiled from: PropertySummarySpaceOverview.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lsy/ip;", "Lma/m0;", "Lsy/ip$b;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lsy/ip$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/ip$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/ip$b;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ip, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySummarySpaceOverview implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Summary summary;

    /* compiled from: PropertySummarySpaceOverview.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ip$a;", "", "", "__typename", "Loy/yb;", "propertyInfoContent", "<init>", "(Ljava/lang/String;Loy/yb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/yb;", "()Loy/yb;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ip$a, reason: from toString */
    public static final /* data */ class SpaceOverview {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfoContent propertyInfoContent;

        public SpaceOverview(@NotNull String __typename, @NotNull PropertyInfoContent propertyInfoContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyInfoContent, "propertyInfoContent");
            this.__typename = __typename;
            this.propertyInfoContent = propertyInfoContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfoContent getPropertyInfoContent() {
            return this.propertyInfoContent;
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
            if (!(other instanceof SpaceOverview)) {
                return false;
            }
            SpaceOverview spaceOverview = (SpaceOverview) other;
            return Intrinsics.m123810e(this.__typename, spaceOverview.__typename) && Intrinsics.m123810e(this.propertyInfoContent, spaceOverview.propertyInfoContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyInfoContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "SpaceOverview(__typename=" + this.__typename + ", propertyInfoContent=" + this.propertyInfoContent + ")";
        }
    }

    /* compiled from: PropertySummarySpaceOverview.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/ip$b;", "", "Lsy/ip$a;", "spaceOverview", "<init>", "(Lsy/ip$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/ip$a;", "()Lsy/ip$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ip$b, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SpaceOverview spaceOverview;

        public Summary(SpaceOverview spaceOverview) {
            this.spaceOverview = spaceOverview;
        }

        /* renamed from: a, reason: from getter */
        public final SpaceOverview getSpaceOverview() {
            return this.spaceOverview;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Summary) && Intrinsics.m123810e(this.spaceOverview, ((Summary) other).spaceOverview);
        }

        public int hashCode() {
            SpaceOverview spaceOverview = this.spaceOverview;
            if (spaceOverview == null) {
                return 0;
            }
            return spaceOverview.hashCode();
        }

        @NotNull
        public String toString() {
            return "Summary(spaceOverview=" + this.spaceOverview + ")";
        }
    }

    public PropertySummarySpaceOverview(Summary summary) {
        this.summary = summary;
    }

    /* renamed from: a, reason: from getter */
    public final Summary getSummary() {
        return this.summary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PropertySummarySpaceOverview) && Intrinsics.m123810e(this.summary, ((PropertySummarySpaceOverview) other).summary);
    }

    public int hashCode() {
        Summary summary = this.summary;
        if (summary == null) {
            return 0;
        }
        return summary.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertySummarySpaceOverview(summary=" + this.summary + ")";
    }
}

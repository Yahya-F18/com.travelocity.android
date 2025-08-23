package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsIconRating;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ax1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyOverview.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, m122960d2 = {"Lsy/gm;", "Lma/m0;", "", "vipMessaging", "Lmd0/ax1;", "inventoryType", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, PillElement.JSON_PROPERTY_LABEL, "Lsy/gm$a;", "propertyRating", "<init>", "(Ljava/lang/String;Lmd0/ax1;Ljava/lang/String;Ljava/lang/String;Lsy/gm$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lmd0/ax1;", "b", "()Lmd0/ax1;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lsy/gm$a;", "()Lsy/gm$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.gm, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyOverview implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String vipMessaging;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ax1 inventoryType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PropertyRating propertyRating;

    /* compiled from: PropertyOverview.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/gm$a;", "", "", "__typename", "Lge/i4;", "egdsIconRating", "<init>", "(Ljava/lang/String;Lge/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i4;", "()Lge/i4;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.gm$a, reason: from toString */
    public static final /* data */ class PropertyRating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsIconRating egdsIconRating;

        public PropertyRating(@NotNull String __typename, @NotNull EgdsIconRating egdsIconRating) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsIconRating, "egdsIconRating");
            this.__typename = __typename;
            this.egdsIconRating = egdsIconRating;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsIconRating getEgdsIconRating() {
            return this.egdsIconRating;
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
            if (!(other instanceof PropertyRating)) {
                return false;
            }
            PropertyRating propertyRating = (PropertyRating) other;
            return Intrinsics.m123810e(this.__typename, propertyRating.__typename) && Intrinsics.m123810e(this.egdsIconRating, propertyRating.egdsIconRating);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsIconRating.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyRating(__typename=" + this.__typename + ", egdsIconRating=" + this.egdsIconRating + ")";
        }
    }

    public PropertyOverview(String str, ax1 ax1Var, String str2, String str3, PropertyRating propertyRating) {
        this.vipMessaging = str;
        this.inventoryType = ax1Var;
        this.accessibilityLabel = str2;
        this.label = str3;
        this.propertyRating = propertyRating;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: b, reason: from getter */
    public final ax1 getInventoryType() {
        return this.inventoryType;
    }

    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final PropertyRating getPropertyRating() {
        return this.propertyRating;
    }

    /* renamed from: e, reason: from getter */
    public final String getVipMessaging() {
        return this.vipMessaging;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyOverview)) {
            return false;
        }
        PropertyOverview propertyOverview = (PropertyOverview) other;
        return Intrinsics.m123810e(this.vipMessaging, propertyOverview.vipMessaging) && this.inventoryType == propertyOverview.inventoryType && Intrinsics.m123810e(this.accessibilityLabel, propertyOverview.accessibilityLabel) && Intrinsics.m123810e(this.label, propertyOverview.label) && Intrinsics.m123810e(this.propertyRating, propertyOverview.propertyRating);
    }

    public int hashCode() {
        String str = this.vipMessaging;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ax1 ax1Var = this.inventoryType;
        int iHashCode2 = (iHashCode + (ax1Var == null ? 0 : ax1Var.hashCode())) * 31;
        String str2 = this.accessibilityLabel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PropertyRating propertyRating = this.propertyRating;
        return iHashCode4 + (propertyRating != null ? propertyRating.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyOverview(vipMessaging=" + this.vipMessaging + ", inventoryType=" + this.inventoryType + ", accessibilityLabel=" + this.accessibilityLabel + ", label=" + this.label + ", propertyRating=" + this.propertyRating + ")";
    }
}

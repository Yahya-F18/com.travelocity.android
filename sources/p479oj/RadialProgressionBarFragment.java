package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadialProgressionBarFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u000e¨\u0006$"}, m122960d2 = {"Loj/j4;", "Lma/m0;", "", "__typename", "radialTitle", "radialSubtitle", "theme", "", "percent", "secondaryPercent", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "I", "b", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.j4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class RadialProgressionBarFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String radialTitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String radialSubtitle;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String theme;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int percent;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer secondaryPercent;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    public RadialProgressionBarFragment(@NotNull String __typename, String str, String str2, String str3, int i14, Integer num, @NotNull String accessibilityLabel) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.__typename = __typename;
        this.radialTitle = str;
        this.radialSubtitle = str2;
        this.theme = str3;
        this.percent = i14;
        this.secondaryPercent = num;
        this.accessibilityLabel = accessibilityLabel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: b, reason: from getter */
    public final int getPercent() {
        return this.percent;
    }

    /* renamed from: c, reason: from getter */
    public final String getRadialSubtitle() {
        return this.radialSubtitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getRadialTitle() {
        return this.radialTitle;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getSecondaryPercent() {
        return this.secondaryPercent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadialProgressionBarFragment)) {
            return false;
        }
        RadialProgressionBarFragment radialProgressionBarFragment = (RadialProgressionBarFragment) other;
        return Intrinsics.m123810e(this.__typename, radialProgressionBarFragment.__typename) && Intrinsics.m123810e(this.radialTitle, radialProgressionBarFragment.radialTitle) && Intrinsics.m123810e(this.radialSubtitle, radialProgressionBarFragment.radialSubtitle) && Intrinsics.m123810e(this.theme, radialProgressionBarFragment.theme) && this.percent == radialProgressionBarFragment.percent && Intrinsics.m123810e(this.secondaryPercent, radialProgressionBarFragment.secondaryPercent) && Intrinsics.m123810e(this.accessibilityLabel, radialProgressionBarFragment.accessibilityLabel);
    }

    /* renamed from: f, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.radialTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.radialSubtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.theme;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.percent)) * 31;
        Integer num = this.secondaryPercent;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + this.accessibilityLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "RadialProgressionBarFragment(__typename=" + this.__typename + ", radialTitle=" + this.radialTitle + ", radialSubtitle=" + this.radialSubtitle + ", theme=" + this.theme + ", percent=" + this.percent + ", secondaryPercent=" + this.secondaryPercent + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }
}

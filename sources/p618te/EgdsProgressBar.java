package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsProgressBar.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lte/w1;", "Lma/m0;", "", "__typename", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "", "percent", "progressDescription", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "I", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.w1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsProgressBar implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int percent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String progressDescription;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String title;

    public EgdsProgressBar(@NotNull String __typename, @NotNull String accessibilityLabel, int i14, String str, String str2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.__typename = __typename;
        this.accessibilityLabel = accessibilityLabel;
        this.percent = i14;
        this.progressDescription = str;
        this.title = str2;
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
    public final String getProgressDescription() {
        return this.progressDescription;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsProgressBar)) {
            return false;
        }
        EgdsProgressBar egdsProgressBar = (EgdsProgressBar) other;
        return Intrinsics.m123810e(this.__typename, egdsProgressBar.__typename) && Intrinsics.m123810e(this.accessibilityLabel, egdsProgressBar.accessibilityLabel) && this.percent == egdsProgressBar.percent && Intrinsics.m123810e(this.progressDescription, egdsProgressBar.progressDescription) && Intrinsics.m123810e(this.title, egdsProgressBar.title);
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.accessibilityLabel.hashCode()) * 31) + Integer.hashCode(this.percent)) * 31;
        String str = this.progressDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsProgressBar(__typename=" + this.__typename + ", accessibilityLabel=" + this.accessibilityLabel + ", percent=" + this.percent + ", progressDescription=" + this.progressDescription + ", title=" + this.title + ")";
    }
}

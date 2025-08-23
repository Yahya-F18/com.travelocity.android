package ac2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShopWithPointsToggleData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001e"}, m122960d2 = {"Lac2/b;", "", "", "checked", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lke/l;", "analytics", PillElement.JSON_PROPERTY_LABEL, "enabled", "<init>", "(ZLjava/lang/String;Lke/l;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Ljava/lang/String;", "Lke/l;", "()Lke/l;", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShopWithPointsToggleData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    public ShopWithPointsToggleData(boolean z14, @NotNull String accessibilityLabel, ClientSideAnalytics clientSideAnalytics, @NotNull String label, boolean z15) {
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        Intrinsics.checkNotNullParameter(label, "label");
        this.checked = z14;
        this.accessibilityLabel = accessibilityLabel;
        this.analytics = clientSideAnalytics;
        this.label = label;
        this.enabled = z15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShopWithPointsToggleData)) {
            return false;
        }
        ShopWithPointsToggleData shopWithPointsToggleData = (ShopWithPointsToggleData) other;
        return this.checked == shopWithPointsToggleData.checked && Intrinsics.m123810e(this.accessibilityLabel, shopWithPointsToggleData.accessibilityLabel) && Intrinsics.m123810e(this.analytics, shopWithPointsToggleData.analytics) && Intrinsics.m123810e(this.label, shopWithPointsToggleData.label) && this.enabled == shopWithPointsToggleData.enabled;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.checked) * 31) + this.accessibilityLabel.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return ((((iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "ShopWithPointsToggleData(checked=" + this.checked + ", accessibilityLabel=" + this.accessibilityLabel + ", analytics=" + this.analytics + ", label=" + this.label + ", enabled=" + this.enabled + ")";
    }
}

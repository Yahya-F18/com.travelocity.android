package p32;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsIconAndLabel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lp32/n;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lp32/r;", IconElement.JSON_PROPERTY_ICON, PillElement.JSON_PROPERTY_LABEL, "Lp32/c0;", "subText", "<init>", "(Ljava/lang/String;Lp32/r;Ljava/lang/String;Lp32/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp32/r;", "()Lp32/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lp32/c0;", "()Lp32/c0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsIconAndLabel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SubText subText;

    public FlightsIconAndLabel(String str, Icon icon, @NotNull String label, SubText c59428c0) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.accessibility = str;
        this.icon = icon;
        this.label = label;
        this.subText = c59428c0;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final SubText getSubText() {
        return this.subText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsIconAndLabel)) {
            return false;
        }
        FlightsIconAndLabel flightsIconAndLabel = (FlightsIconAndLabel) other;
        return Intrinsics.m123810e(this.accessibility, flightsIconAndLabel.accessibility) && Intrinsics.m123810e(this.icon, flightsIconAndLabel.icon) && Intrinsics.m123810e(this.label, flightsIconAndLabel.label) && Intrinsics.m123810e(this.subText, flightsIconAndLabel.subText);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31) + this.label.hashCode()) * 31;
        SubText c59428c0 = this.subText;
        return iHashCode2 + (c59428c0 != null ? c59428c0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsIconAndLabel(accessibility=" + this.accessibility + ", icon=" + this.icon + ", label=" + this.label + ", subText=" + this.subText + ")";
    }
}

package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lxe3/d;", "", "", "normalizedValue", "Lxe3/e;", PillElement.JSON_PROPERTY_LABEL, "<init>", "(FLxe3/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "Lxe3/e;", "()Lxe3/e;", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.d, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class Legend {

    /* renamed from: c */
    public static final int f341239c = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float normalizedValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LegendLabel label;

    public Legend(float f14, LegendLabel legendLabel) {
        this.normalizedValue = f14;
        this.label = legendLabel;
    }

    /* renamed from: a, reason: from getter */
    public final LegendLabel getLabel() {
        return this.label;
    }

    /* renamed from: b, reason: from getter */
    public final float getNormalizedValue() {
        return this.normalizedValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Legend)) {
            return false;
        }
        Legend legend = (Legend) other;
        return Float.compare(this.normalizedValue, legend.normalizedValue) == 0 && Intrinsics.m123810e(this.label, legend.label);
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.normalizedValue) * 31;
        LegendLabel legendLabel = this.label;
        return iHashCode + (legendLabel == null ? 0 : legendLabel.hashCode());
    }

    @NotNull
    public String toString() {
        return "Legend(normalizedValue=" + this.normalizedValue + ", label=" + this.label + ")";
    }
}

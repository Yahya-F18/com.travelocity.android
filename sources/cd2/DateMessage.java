package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcd2/g;", "", "", PillElement.JSON_PROPERTY_LABEL, "accessibilityText", "Lmd3/d;", TextElement.JSON_PROPERTY_WEIGHT, "Lmd3/c;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd3/d;Lmd3/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd3/d;", "d", "()Lmd3/d;", "Lmd3/c;", "()Lmd3/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DateMessage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC52076d weight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC52075c theme;

    public DateMessage(@NotNull String label, @NotNull String accessibilityText, @NotNull EnumC52076d weight, @NotNull EnumC52075c theme) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.label = label;
        this.accessibilityText = accessibilityText;
        this.weight = weight;
        this.theme = theme;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC52075c getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC52076d getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateMessage)) {
            return false;
        }
        DateMessage dateMessage = (DateMessage) other;
        return Intrinsics.m123810e(this.label, dateMessage.label) && Intrinsics.m123810e(this.accessibilityText, dateMessage.accessibilityText) && this.weight == dateMessage.weight && this.theme == dateMessage.theme;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.accessibilityText.hashCode()) * 31) + this.weight.hashCode()) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "DateMessage(label=" + this.label + ", accessibilityText=" + this.accessibilityText + ", weight=" + this.weight + ", theme=" + this.theme + ")";
    }
}

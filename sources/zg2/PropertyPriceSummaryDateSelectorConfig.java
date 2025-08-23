package zg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.EnumC73855f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyPriceSummaryDateSelector.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lzg2/f0;", "", "Ltp1/f;", "lodgingTemplate", "", "showDatePickerField", "<init>", "(Ltp1/f;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltp1/f;", "()Ltp1/f;", "b", "Z", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg2.f0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyPriceSummaryDateSelectorConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC73855f lodgingTemplate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showDatePickerField;

    public PropertyPriceSummaryDateSelectorConfig(@NotNull EnumC73855f lodgingTemplate, boolean z14) {
        Intrinsics.checkNotNullParameter(lodgingTemplate, "lodgingTemplate");
        this.lodgingTemplate = lodgingTemplate;
        this.showDatePickerField = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC73855f getLodgingTemplate() {
        return this.lodgingTemplate;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getShowDatePickerField() {
        return this.showDatePickerField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyPriceSummaryDateSelectorConfig)) {
            return false;
        }
        PropertyPriceSummaryDateSelectorConfig propertyPriceSummaryDateSelectorConfig = (PropertyPriceSummaryDateSelectorConfig) other;
        return this.lodgingTemplate == propertyPriceSummaryDateSelectorConfig.lodgingTemplate && this.showDatePickerField == propertyPriceSummaryDateSelectorConfig.showDatePickerField;
    }

    public int hashCode() {
        return (this.lodgingTemplate.hashCode() * 31) + Boolean.hashCode(this.showDatePickerField);
    }

    @NotNull
    public String toString() {
        return "PropertyPriceSummaryDateSelectorConfig(lodgingTemplate=" + this.lodgingTemplate + ", showDatePickerField=" + this.showDatePickerField + ")";
    }
}

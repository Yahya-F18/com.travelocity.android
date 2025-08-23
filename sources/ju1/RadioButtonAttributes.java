package ju1;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioGroupFieldState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lju1/j;", "", "", "value", "Lad3/a;", "egdsRadioButtonAttributes", "<init>", "(Ljava/lang/String;Lad3/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lad3/a;", "()Lad3/a;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ju1.j, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RadioButtonAttributes {

    /* renamed from: c */
    public static final int f147600c = EGDSRadioButtonAttributes.f3222g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSRadioButtonAttributes egdsRadioButtonAttributes;

    public RadioButtonAttributes(@NotNull String value, @NotNull EGDSRadioButtonAttributes egdsRadioButtonAttributes) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(egdsRadioButtonAttributes, "egdsRadioButtonAttributes");
        this.value = value;
        this.egdsRadioButtonAttributes = egdsRadioButtonAttributes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSRadioButtonAttributes getEgdsRadioButtonAttributes() {
        return this.egdsRadioButtonAttributes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioButtonAttributes)) {
            return false;
        }
        RadioButtonAttributes radioButtonAttributes = (RadioButtonAttributes) other;
        return Intrinsics.m123810e(this.value, radioButtonAttributes.value) && Intrinsics.m123810e(this.egdsRadioButtonAttributes, radioButtonAttributes.egdsRadioButtonAttributes);
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + this.egdsRadioButtonAttributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "RadioButtonAttributes(value=" + this.value + ", egdsRadioButtonAttributes=" + this.egdsRadioButtonAttributes + ")";
    }
}

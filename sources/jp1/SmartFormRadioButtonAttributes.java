package jp1;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormRadioGroupField.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljp1/l;", "", "", "trackingId", "value", "Lad3/a;", "radioButtonAttributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lad3/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lad3/a;", "()Lad3/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SmartFormRadioButtonAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String trackingId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSRadioButtonAttributes radioButtonAttributes;

    public SmartFormRadioButtonAttributes(String str, @NotNull String value, @NotNull EGDSRadioButtonAttributes radioButtonAttributes) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(radioButtonAttributes, "radioButtonAttributes");
        this.trackingId = str;
        this.value = value;
        this.radioButtonAttributes = radioButtonAttributes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSRadioButtonAttributes getRadioButtonAttributes() {
        return this.radioButtonAttributes;
    }

    /* renamed from: b, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormRadioButtonAttributes)) {
            return false;
        }
        SmartFormRadioButtonAttributes smartFormRadioButtonAttributes = (SmartFormRadioButtonAttributes) other;
        return Intrinsics.m123810e(this.trackingId, smartFormRadioButtonAttributes.trackingId) && Intrinsics.m123810e(this.value, smartFormRadioButtonAttributes.value) && Intrinsics.m123810e(this.radioButtonAttributes, smartFormRadioButtonAttributes.radioButtonAttributes);
    }

    public int hashCode() {
        String str = this.trackingId;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.value.hashCode()) * 31) + this.radioButtonAttributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormRadioButtonAttributes(trackingId=" + this.trackingId + ", value=" + this.value + ", radioButtonAttributes=" + this.radioButtonAttributes + ")";
    }
}

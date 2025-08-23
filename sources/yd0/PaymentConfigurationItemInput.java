package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentConfigurationItemInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, m122960d2 = {"Lyd0/j0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyd0/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyd0/l0;", "()Lyd0/l0;", "entryUrn", "b", "Ljava/lang/String;", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "value", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.j0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentConfigurationItemInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85261l0 entryUrn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String key;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC85261l0 getEntryUrn() {
        return this.entryUrn;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getKey() {
        return this.key;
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
        if (!(other instanceof PaymentConfigurationItemInput)) {
            return false;
        }
        PaymentConfigurationItemInput paymentConfigurationItemInput = (PaymentConfigurationItemInput) other;
        return this.entryUrn == paymentConfigurationItemInput.entryUrn && Intrinsics.m123810e(this.key, paymentConfigurationItemInput.key) && Intrinsics.m123810e(this.value, paymentConfigurationItemInput.value);
    }

    public int hashCode() {
        return (((this.entryUrn.hashCode() * 31) + this.key.hashCode()) * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentConfigurationItemInput(entryUrn=" + this.entryUrn + ", key=" + this.key + ", value=" + this.value + ")";
    }
}

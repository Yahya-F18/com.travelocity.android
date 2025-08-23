package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentConfigurationItemInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lmd0/sn2;", "", "Lmd0/ao2;", "entryUrn", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Lmd0/ao2;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ao2;", "()Lmd0/ao2;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.sn2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentConfigurationItemInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ao2 entryUrn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String key;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    public PaymentConfigurationItemInput(@NotNull ao2 entryUrn, @NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(entryUrn, "entryUrn");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.entryUrn = entryUrn;
        this.key = key;
        this.value = value;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ao2 getEntryUrn() {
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

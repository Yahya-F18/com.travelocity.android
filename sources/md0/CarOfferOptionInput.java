package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarOfferOptionInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, m122960d2 = {"Lmd0/uw;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/tw;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/tw;", "()Lmd0/tw;", "optionAction", "b", "Ljava/lang/String;", "optionToken", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.uw, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CarOfferOptionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC50781tw optionAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String optionToken;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC50781tw getOptionAction() {
        return this.optionAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOptionToken() {
        return this.optionToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarOfferOptionInput)) {
            return false;
        }
        CarOfferOptionInput carOfferOptionInput = (CarOfferOptionInput) other;
        return this.optionAction == carOfferOptionInput.optionAction && Intrinsics.m123810e(this.optionToken, carOfferOptionInput.optionToken);
    }

    public int hashCode() {
        return (this.optionAction.hashCode() * 31) + this.optionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarOfferOptionInput(optionAction=" + this.optionAction + ", optionToken=" + this.optionToken + ")";
    }
}

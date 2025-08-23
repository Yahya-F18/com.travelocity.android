package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lpw1/v2;", "", "Lmd0/u40;", "contextInput", "Lmd0/qu4;", "universalProfileContext", "<init>", "(Lmd0/u40;Lmd0/qu4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/qu4;", "()Lmd0/qu4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.v2, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class InputParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalProfileContextInput universalProfileContext;

    public InputParams(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput) {
        this.contextInput = contextInput;
        this.universalProfileContext = universalProfileContextInput;
    }

    /* renamed from: a, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    /* renamed from: b, reason: from getter */
    public final UniversalProfileContextInput getUniversalProfileContext() {
        return this.universalProfileContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputParams)) {
            return false;
        }
        InputParams inputParams = (InputParams) other;
        return Intrinsics.m123810e(this.contextInput, inputParams.contextInput) && Intrinsics.m123810e(this.universalProfileContext, inputParams.universalProfileContext);
    }

    public int hashCode() {
        ContextInput contextInput = this.contextInput;
        int iHashCode = (contextInput == null ? 0 : contextInput.hashCode()) * 31;
        UniversalProfileContextInput universalProfileContextInput = this.universalProfileContext;
        return iHashCode + (universalProfileContextInput != null ? universalProfileContextInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InputParams(contextInput=" + this.contextInput + ", universalProfileContext=" + this.universalProfileContext + ")";
    }
}

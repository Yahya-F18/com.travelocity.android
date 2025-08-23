package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GroundTransfersTravelerDetailsInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/lf1;", "", "", "count", "Lmd0/mf1;", "type", "<init>", "(ILmd0/mf1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Lmd0/mf1;", "()Lmd0/mf1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lf1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class GroundTransfersTravelerDetailsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int count;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final mf1 type;

    public GroundTransfersTravelerDetailsInput(int i14, @NotNull mf1 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.count = i14;
        this.type = type;
    }

    /* renamed from: a, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final mf1 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroundTransfersTravelerDetailsInput)) {
            return false;
        }
        GroundTransfersTravelerDetailsInput groundTransfersTravelerDetailsInput = (GroundTransfersTravelerDetailsInput) other;
        return this.count == groundTransfersTravelerDetailsInput.count && this.type == groundTransfersTravelerDetailsInput.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.count) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroundTransfersTravelerDetailsInput(count=" + this.count + ", type=" + this.type + ")";
    }
}

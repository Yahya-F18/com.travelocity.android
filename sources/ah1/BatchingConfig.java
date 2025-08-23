package ah1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BatchingConfig.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lah1/b;", "", "", "batchSize", "Lah1/c;", "rule", "<init>", "(ILah1/c;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Lah1/c;", "()Lah1/c;", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BatchingConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int batchSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC0860c rule;

    /* JADX WARN: Multi-variable type inference failed */
    public BatchingConfig() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final int getBatchSize() {
        return this.batchSize;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC0860c getRule() {
        return this.rule;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchingConfig)) {
            return false;
        }
        BatchingConfig batchingConfig = (BatchingConfig) other;
        return this.batchSize == batchingConfig.batchSize && this.rule == batchingConfig.rule;
    }

    public int hashCode() {
        return (Integer.hashCode(this.batchSize) * 31) + this.rule.hashCode();
    }

    @NotNull
    public String toString() {
        return "BatchingConfig(batchSize=" + this.batchSize + ", rule=" + this.rule + ")";
    }

    public BatchingConfig(int i14, @NotNull EnumC0860c rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.batchSize = i14;
        this.rule = rule;
    }

    public /* synthetic */ BatchingConfig(int i14, EnumC0860c enumC0860c, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 1 : i14, (i15 & 2) != 0 ? EnumC0860c.f4217f : enumC0860c);
    }
}

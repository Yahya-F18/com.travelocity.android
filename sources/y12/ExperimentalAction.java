package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.wt0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ly12/m;", "", "Lmd0/wt0;", "type", "Ly12/p;", "data", "Ly12/n;", "analytics", "<init>", "(Lmd0/wt0;Ly12/p;Ly12/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/wt0;", "getType", "()Lmd0/wt0;", "b", "Ly12/p;", "()Ly12/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/n;", "()Ly12/n;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ExperimentalAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final wt0 type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExperimentalLink data;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ExperimentalAnalytics analytics;

    public ExperimentalAction(@NotNull wt0 type, @NotNull ExperimentalLink data, ExperimentalAnalytics c84638n) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.type = type;
        this.data = data;
        this.analytics = c84638n;
    }

    /* renamed from: a, reason: from getter */
    public final ExperimentalAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ExperimentalLink getData() {
        return this.data;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalAction)) {
            return false;
        }
        ExperimentalAction experimentalAction = (ExperimentalAction) other;
        return this.type == experimentalAction.type && Intrinsics.m123810e(this.data, experimentalAction.data) && Intrinsics.m123810e(this.analytics, experimentalAction.analytics);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.data.hashCode()) * 31;
        ExperimentalAnalytics c84638n = this.analytics;
        return iHashCode + (c84638n == null ? 0 : c84638n.hashCode());
    }

    @NotNull
    public String toString() {
        return "ExperimentalAction(type=" + this.type + ", data=" + this.data + ", analytics=" + this.analytics + ")";
    }
}

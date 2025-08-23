package tj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ltj0/l;", "Ltj0/o;", "", "view", "", "", "featureFlags", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getView", "e", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "setFeatureFlags", "(Ljava/util/Map;)V", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.l, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FeatureFlagsEvaluated extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String view;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<String, ? extends Object> featureFlags;

    public /* synthetic */ FeatureFlagsEvaluated(String str, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, map);
    }

    @NotNull
    /* renamed from: c */
    public final Map<String, Object> m228899c() {
        return this.featureFlags;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlagsEvaluated)) {
            return false;
        }
        FeatureFlagsEvaluated featureFlagsEvaluated = (FeatureFlagsEvaluated) other;
        return Intrinsics.m123810e(this.view, featureFlagsEvaluated.view) && Intrinsics.m123810e(this.featureFlags, featureFlagsEvaluated.featureFlags);
    }

    public int hashCode() {
        String str = this.view;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.featureFlags.hashCode();
    }

    @NotNull
    public String toString() {
        return "FeatureFlagsEvaluated(view=" + this.view + ", featureFlags=" + this.featureFlags + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureFlagsEvaluated(String str, @NotNull Map<String, ? extends Object> featureFlags) {
        super(str == null ? "" : str, null, 2, null);
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.view = str;
        this.featureFlags = featureFlags;
    }
}

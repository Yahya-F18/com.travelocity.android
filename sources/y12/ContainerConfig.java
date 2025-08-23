package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContainerConfig.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u001f\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ly12/i;", "", "Ly12/v;", "flex", "Ly12/m;", "Lcom/eg/shareduicomponents/fastTrack/domain/ActionContainer;", "action", "Ly12/d0;", "Lcom/eg/shareduicomponents/fastTrack/domain/ImpressionContainer;", "impression", "<init>", "(Ly12/v;Ly12/m;Ly12/d0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/v;", "b", "()Ly12/v;", "Ly12/m;", "()Ly12/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/d0;", "()Ly12/d0;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ContainerConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlexContainer flex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ExperimentalAction action;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ImpressionTrackerConfig impression;

    public ContainerConfig(FlexContainer flexContainer, ExperimentalAction experimentalAction, ImpressionTrackerConfig impressionTrackerConfig) {
        this.flex = flexContainer;
        this.action = experimentalAction;
        this.impression = impressionTrackerConfig;
    }

    /* renamed from: a, reason: from getter */
    public final ExperimentalAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final FlexContainer getFlex() {
        return this.flex;
    }

    /* renamed from: c, reason: from getter */
    public final ImpressionTrackerConfig getImpression() {
        return this.impression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerConfig)) {
            return false;
        }
        ContainerConfig containerConfig = (ContainerConfig) other;
        return Intrinsics.m123810e(this.flex, containerConfig.flex) && Intrinsics.m123810e(this.action, containerConfig.action) && Intrinsics.m123810e(this.impression, containerConfig.impression);
    }

    public int hashCode() {
        FlexContainer flexContainer = this.flex;
        int iHashCode = (flexContainer == null ? 0 : flexContainer.hashCode()) * 31;
        ExperimentalAction experimentalAction = this.action;
        int iHashCode2 = (iHashCode + (experimentalAction == null ? 0 : experimentalAction.hashCode())) * 31;
        ImpressionTrackerConfig impressionTrackerConfig = this.impression;
        return iHashCode2 + (impressionTrackerConfig != null ? impressionTrackerConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ContainerConfig(flex=" + this.flex + ", action=" + this.action + ", impression=" + this.impression + ")";
    }
}

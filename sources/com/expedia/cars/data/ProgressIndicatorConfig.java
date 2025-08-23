package com.expedia.cars.data;

import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProgressIndicatorConfig.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/data/ProgressIndicatorConfig;", "", "delayTime", "", "progressIncrement", "", "maxProgress", "color", "", "<init>", "(JFFI)V", "getDelayTime", "()J", "getProgressIncrement", "()F", "getMaxProgress", "getColor", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ProgressIndicatorConfig {
    public static final int $stable = 0;
    private final int color;
    private final long delayTime;
    private final float maxProgress;
    private final float progressIncrement;

    public ProgressIndicatorConfig() {
        this(0L, 0.0f, 0.0f, 0, 15, null);
    }

    public static /* synthetic */ ProgressIndicatorConfig copy$default(ProgressIndicatorConfig progressIndicatorConfig, long j14, float f14, float f15, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            j14 = progressIndicatorConfig.delayTime;
        }
        long j15 = j14;
        if ((i15 & 2) != 0) {
            f14 = progressIndicatorConfig.progressIncrement;
        }
        float f16 = f14;
        if ((i15 & 4) != 0) {
            f15 = progressIndicatorConfig.maxProgress;
        }
        float f17 = f15;
        if ((i15 & 8) != 0) {
            i14 = progressIndicatorConfig.color;
        }
        return progressIndicatorConfig.copy(j15, f16, f17, i14);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDelayTime() {
        return this.delayTime;
    }

    /* renamed from: component2, reason: from getter */
    public final float getProgressIncrement() {
        return this.progressIncrement;
    }

    /* renamed from: component3, reason: from getter */
    public final float getMaxProgress() {
        return this.maxProgress;
    }

    /* renamed from: component4, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    @NotNull
    public final ProgressIndicatorConfig copy(long delayTime, float progressIncrement, float maxProgress, int color) {
        return new ProgressIndicatorConfig(delayTime, progressIncrement, maxProgress, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressIndicatorConfig)) {
            return false;
        }
        ProgressIndicatorConfig progressIndicatorConfig = (ProgressIndicatorConfig) other;
        return this.delayTime == progressIndicatorConfig.delayTime && Float.compare(this.progressIncrement, progressIndicatorConfig.progressIncrement) == 0 && Float.compare(this.maxProgress, progressIndicatorConfig.maxProgress) == 0 && this.color == progressIndicatorConfig.color;
    }

    public final int getColor() {
        return this.color;
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final float getMaxProgress() {
        return this.maxProgress;
    }

    public final float getProgressIncrement() {
        return this.progressIncrement;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.delayTime) * 31) + Float.hashCode(this.progressIncrement)) * 31) + Float.hashCode(this.maxProgress)) * 31) + Integer.hashCode(this.color);
    }

    @NotNull
    public String toString() {
        return "ProgressIndicatorConfig(delayTime=" + this.delayTime + ", progressIncrement=" + this.progressIncrement + ", maxProgress=" + this.maxProgress + ", color=" + this.color + ")";
    }

    public ProgressIndicatorConfig(long j14, float f14, float f15, int i14) {
        this.delayTime = j14;
        this.progressIncrement = f14;
        this.maxProgress = f15;
        this.color = i14;
    }

    public /* synthetic */ ProgressIndicatorConfig(long j14, float f14, float f15, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 500L : j14, (i15 & 2) != 0 ? 0.01f : f14, (i15 & 4) != 0 ? 0.9f : f15, (i15 & 8) != 0 ? C18515R.color.loading_bar__fill__background_color : i14);
    }
}

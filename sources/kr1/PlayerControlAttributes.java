package kr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlayerControlAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lkr1/d;", "", "", "playerVolume", "", "videoRepeatMode", "videoScalingMode", "<init>", "(FILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kr1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PlayerControlAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float playerVolume;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int videoRepeatMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer videoScalingMode;

    public PlayerControlAttributes() {
        this(0.0f, 0, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final float getPlayerVolume() {
        return this.playerVolume;
    }

    /* renamed from: b, reason: from getter */
    public final int getVideoRepeatMode() {
        return this.videoRepeatMode;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getVideoScalingMode() {
        return this.videoScalingMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerControlAttributes)) {
            return false;
        }
        PlayerControlAttributes playerControlAttributes = (PlayerControlAttributes) other;
        return Float.compare(this.playerVolume, playerControlAttributes.playerVolume) == 0 && this.videoRepeatMode == playerControlAttributes.videoRepeatMode && Intrinsics.m123810e(this.videoScalingMode, playerControlAttributes.videoScalingMode);
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.playerVolume) * 31) + Integer.hashCode(this.videoRepeatMode)) * 31;
        Integer num = this.videoScalingMode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlayerControlAttributes(playerVolume=" + this.playerVolume + ", videoRepeatMode=" + this.videoRepeatMode + ", videoScalingMode=" + this.videoScalingMode + ")";
    }

    public PlayerControlAttributes(float f14, int i14, Integer num) {
        this.playerVolume = f14;
        this.videoRepeatMode = i14;
        this.videoScalingMode = num;
    }

    public /* synthetic */ PlayerControlAttributes(float f14, int i14, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 1.0f : f14, (i15 & 2) != 0 ? 1 : i14, (i15 & 4) != 0 ? 1 : num);
    }
}

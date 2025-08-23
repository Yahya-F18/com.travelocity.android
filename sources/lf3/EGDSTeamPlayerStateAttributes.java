package lf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamPlayerStateAttributes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Llf3/k;", "", "", "currentPlaybackPosition", "", "currentPlayerVolume", "<init>", "(JF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "F", "()F", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.k, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamPlayerStateAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long currentPlaybackPosition;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float currentPlayerVolume;

    public EGDSTeamPlayerStateAttributes(long j14, float f14) {
        this.currentPlaybackPosition = j14;
        this.currentPlayerVolume = f14;
    }

    /* renamed from: a, reason: from getter */
    public final long getCurrentPlaybackPosition() {
        return this.currentPlaybackPosition;
    }

    /* renamed from: b, reason: from getter */
    public final float getCurrentPlayerVolume() {
        return this.currentPlayerVolume;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamPlayerStateAttributes)) {
            return false;
        }
        EGDSTeamPlayerStateAttributes eGDSTeamPlayerStateAttributes = (EGDSTeamPlayerStateAttributes) other;
        return this.currentPlaybackPosition == eGDSTeamPlayerStateAttributes.currentPlaybackPosition && Float.compare(this.currentPlayerVolume, eGDSTeamPlayerStateAttributes.currentPlayerVolume) == 0;
    }

    public int hashCode() {
        return (Long.hashCode(this.currentPlaybackPosition) * 31) + Float.hashCode(this.currentPlayerVolume);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamPlayerStateAttributes(currentPlaybackPosition=" + this.currentPlaybackPosition + ", currentPlayerVolume=" + this.currentPlayerVolume + ")";
    }
}

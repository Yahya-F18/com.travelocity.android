package lf3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamLocalPlayerStateHolder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u001b\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u001c\u0010\u0017R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Llf3/e;", "", "", "volumeTokenElement", "playPauseTokenElement", "expandCollapseTokenElement", "closedCaptionTokenElement", "", "isPlayerPlaying", "<init>", "(IIIIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "j", "(I)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "g", PhoneLaunchActivity.TAG, "e", "Z", "()Z", "i", "(Z)V", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.e, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamLocalPlayerStateHolder {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int volumeTokenElement;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int playPauseTokenElement;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int expandCollapseTokenElement;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int closedCaptionTokenElement;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isPlayerPlaying;

    public EGDSTeamLocalPlayerStateHolder(int i14, int i15, int i16, int i17, boolean z14) {
        this.volumeTokenElement = i14;
        this.playPauseTokenElement = i15;
        this.expandCollapseTokenElement = i16;
        this.closedCaptionTokenElement = i17;
        this.isPlayerPlaying = z14;
    }

    /* renamed from: a, reason: from getter */
    public final int getClosedCaptionTokenElement() {
        return this.closedCaptionTokenElement;
    }

    /* renamed from: b, reason: from getter */
    public final int getExpandCollapseTokenElement() {
        return this.expandCollapseTokenElement;
    }

    /* renamed from: c, reason: from getter */
    public final int getPlayPauseTokenElement() {
        return this.playPauseTokenElement;
    }

    /* renamed from: d, reason: from getter */
    public final int getVolumeTokenElement() {
        return this.volumeTokenElement;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsPlayerPlaying() {
        return this.isPlayerPlaying;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamLocalPlayerStateHolder)) {
            return false;
        }
        EGDSTeamLocalPlayerStateHolder eGDSTeamLocalPlayerStateHolder = (EGDSTeamLocalPlayerStateHolder) other;
        return this.volumeTokenElement == eGDSTeamLocalPlayerStateHolder.volumeTokenElement && this.playPauseTokenElement == eGDSTeamLocalPlayerStateHolder.playPauseTokenElement && this.expandCollapseTokenElement == eGDSTeamLocalPlayerStateHolder.expandCollapseTokenElement && this.closedCaptionTokenElement == eGDSTeamLocalPlayerStateHolder.closedCaptionTokenElement && this.isPlayerPlaying == eGDSTeamLocalPlayerStateHolder.isPlayerPlaying;
    }

    /* renamed from: f */
    public final void m137681f(int i14) {
        this.closedCaptionTokenElement = i14;
    }

    /* renamed from: g */
    public final void m137682g(int i14) {
        this.expandCollapseTokenElement = i14;
    }

    /* renamed from: h */
    public final void m137683h(int i14) {
        this.playPauseTokenElement = i14;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.volumeTokenElement) * 31) + Integer.hashCode(this.playPauseTokenElement)) * 31) + Integer.hashCode(this.expandCollapseTokenElement)) * 31) + Integer.hashCode(this.closedCaptionTokenElement)) * 31) + Boolean.hashCode(this.isPlayerPlaying);
    }

    /* renamed from: i */
    public final void m137684i(boolean z14) {
        this.isPlayerPlaying = z14;
    }

    /* renamed from: j */
    public final void m137685j(int i14) {
        this.volumeTokenElement = i14;
    }

    @NotNull
    public String toString() {
        return "EGDSTeamLocalPlayerStateHolder(volumeTokenElement=" + this.volumeTokenElement + ", playPauseTokenElement=" + this.playPauseTokenElement + ", expandCollapseTokenElement=" + this.expandCollapseTokenElement + ", closedCaptionTokenElement=" + this.closedCaptionTokenElement + ", isPlayerPlaying=" + this.isPlayerPlaying + ")";
    }
}

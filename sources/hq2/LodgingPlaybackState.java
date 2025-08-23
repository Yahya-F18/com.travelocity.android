package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPlaybackState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lhq2/i;", "", "Ll10/v0;", "playbackField", "Lge/m1;", "playbackCloseButton", "", "collapsePlayback", "<init>", "(Ll10/v0;Lge/m1;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/v0;Lge/m1;Z)Lhq2/i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ll10/v0;", "e", "()Ll10/v0;", "b", "Lge/m1;", "d", "()Lge/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingPlaybackState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSSearchPlaybackFragment playbackField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsButton playbackCloseButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean collapsePlayback;

    public LodgingPlaybackState() {
        this(null, null, false, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingPlaybackState m96988b(LodgingPlaybackState lodgingPlaybackState, EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, EgdsButton egdsButton, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSSearchPlaybackFragment = lodgingPlaybackState.playbackField;
        }
        if ((i14 & 2) != 0) {
            egdsButton = lodgingPlaybackState.playbackCloseButton;
        }
        if ((i14 & 4) != 0) {
            z14 = lodgingPlaybackState.collapsePlayback;
        }
        return lodgingPlaybackState.m96989a(eGDSSearchPlaybackFragment, egdsButton, z14);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingPlaybackState m96989a(EGDSSearchPlaybackFragment playbackField, EgdsButton playbackCloseButton, boolean collapsePlayback) {
        return new LodgingPlaybackState(playbackField, playbackCloseButton, collapsePlayback);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getCollapsePlayback() {
        return this.collapsePlayback;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsButton getPlaybackCloseButton() {
        return this.playbackCloseButton;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSSearchPlaybackFragment getPlaybackField() {
        return this.playbackField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPlaybackState)) {
            return false;
        }
        LodgingPlaybackState lodgingPlaybackState = (LodgingPlaybackState) other;
        return Intrinsics.m123810e(this.playbackField, lodgingPlaybackState.playbackField) && Intrinsics.m123810e(this.playbackCloseButton, lodgingPlaybackState.playbackCloseButton) && this.collapsePlayback == lodgingPlaybackState.collapsePlayback;
    }

    public int hashCode() {
        EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment = this.playbackField;
        int iHashCode = (eGDSSearchPlaybackFragment == null ? 0 : eGDSSearchPlaybackFragment.hashCode()) * 31;
        EgdsButton egdsButton = this.playbackCloseButton;
        return ((iHashCode + (egdsButton != null ? egdsButton.hashCode() : 0)) * 31) + Boolean.hashCode(this.collapsePlayback);
    }

    @NotNull
    public String toString() {
        return "LodgingPlaybackState(playbackField=" + this.playbackField + ", playbackCloseButton=" + this.playbackCloseButton + ", collapsePlayback=" + this.collapsePlayback + ")";
    }

    public LodgingPlaybackState(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, EgdsButton egdsButton, boolean z14) {
        this.playbackField = eGDSSearchPlaybackFragment;
        this.playbackCloseButton = egdsButton;
        this.collapsePlayback = z14;
    }

    public /* synthetic */ LodgingPlaybackState(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, EgdsButton egdsButton, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSSearchPlaybackFragment, (i14 & 2) != 0 ? null : egdsButton, (i14 & 4) != 0 ? false : z14);
    }
}

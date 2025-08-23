package qs2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlayerAttributes.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b\t\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lqs2/a;", "", "Lqs2/b;", "playerType", "", "resizeMode", "currentPlayerIndex", "", "autoPlay", "isCurrentActivePlayer", "", "viewViewedTimeThreshold", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "<init>", "(Lqs2/b;IIZZJLjava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqs2/b;", "getPlayerType", "()Lqs2/b;", "b", "I", "getResizeMode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCurrentPlayerIndex", "d", "Z", "getAutoPlay", "()Z", "e", PhoneLaunchActivity.TAG, "J", "()J", "g", "Ljava/lang/Float;", "getAspectRatio", "()Ljava/lang/Float;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PlayerAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC63019b playerType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int resizeMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int currentPlayerIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean autoPlay;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isCurrentActivePlayer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long viewViewedTimeThreshold;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Float aspectRatio;

    public PlayerAttributes(@NotNull InterfaceC63019b playerType, int i14, int i15, boolean z14, boolean z15, long j14, Float f14) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        this.playerType = playerType;
        this.resizeMode = i14;
        this.currentPlayerIndex = i15;
        this.autoPlay = z14;
        this.isCurrentActivePlayer = z15;
        this.viewViewedTimeThreshold = j14;
        this.aspectRatio = f14;
    }

    /* renamed from: a, reason: from getter */
    public final long getViewViewedTimeThreshold() {
        return this.viewViewedTimeThreshold;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerAttributes)) {
            return false;
        }
        PlayerAttributes playerAttributes = (PlayerAttributes) other;
        return Intrinsics.m123810e(this.playerType, playerAttributes.playerType) && this.resizeMode == playerAttributes.resizeMode && this.currentPlayerIndex == playerAttributes.currentPlayerIndex && this.autoPlay == playerAttributes.autoPlay && this.isCurrentActivePlayer == playerAttributes.isCurrentActivePlayer && this.viewViewedTimeThreshold == playerAttributes.viewViewedTimeThreshold && Intrinsics.m123810e(this.aspectRatio, playerAttributes.aspectRatio);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.playerType.hashCode() * 31) + Integer.hashCode(this.resizeMode)) * 31) + Integer.hashCode(this.currentPlayerIndex)) * 31) + Boolean.hashCode(this.autoPlay)) * 31) + Boolean.hashCode(this.isCurrentActivePlayer)) * 31) + Long.hashCode(this.viewViewedTimeThreshold)) * 31;
        Float f14 = this.aspectRatio;
        return iHashCode + (f14 == null ? 0 : f14.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlayerAttributes(playerType=" + this.playerType + ", resizeMode=" + this.resizeMode + ", currentPlayerIndex=" + this.currentPlayerIndex + ", autoPlay=" + this.autoPlay + ", isCurrentActivePlayer=" + this.isCurrentActivePlayer + ", viewViewedTimeThreshold=" + this.viewViewedTimeThreshold + ", aspectRatio=" + this.aspectRatio + ")";
    }

    public /* synthetic */ PlayerAttributes(InterfaceC63019b interfaceC63019b, int i14, int i15, boolean z14, boolean z15, long j14, Float f14, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC63019b, (i16 & 2) != 0 ? 0 : i14, i15, (i16 & 8) != 0 ? false : z14, (i16 & 16) != 0 ? true : z15, (i16 & 32) != 0 ? 0L : j14, (i16 & 64) != 0 ? null : f14);
    }
}

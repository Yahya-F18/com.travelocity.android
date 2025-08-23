package kr1;

import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonVideoPlayerAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b\u0019\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b\"\u0010(¨\u0006)"}, m122960d2 = {"Lkr1/a;", "", "Lkr1/d;", "playerControlAttributes", "", "useAsynchronousQueueingMode", "Lkr1/b;", "customLoadControlAttributes", "Lkr1/c;", "trackSelectorAttributes", "useMediaPlaylist", "", "Landroidx/media3/exoplayer/source/l;", "playlistMediaSources", "<init>", "(Lkr1/d;ZLkr1/b;Lkr1/c;ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkr1/d;", "b", "()Lkr1/d;", "Z", "e", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Ljava/util/List;", "()Ljava/util/List;", "Lkr1/b;", "()Lkr1/b;", "Lkr1/c;", "()Lkr1/c;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kr1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CommonVideoPlayerAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PlayerControlAttributes playerControlAttributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean useAsynchronousQueueingMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean useMediaPlaylist;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<InterfaceC4434l> playlistMediaSources;

    public CommonVideoPlayerAttributes() {
        this(null, false, null, null, false, null, 63, null);
    }

    /* renamed from: a */
    public final C41578b m131046a() {
        return null;
    }

    /* renamed from: b, reason: from getter */
    public final PlayerControlAttributes getPlayerControlAttributes() {
        return this.playerControlAttributes;
    }

    /* renamed from: c */
    public final List<InterfaceC4434l> m131048c() {
        return this.playlistMediaSources;
    }

    /* renamed from: d */
    public final C41579c m131049d() {
        return null;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getUseAsynchronousQueueingMode() {
        return this.useAsynchronousQueueingMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonVideoPlayerAttributes)) {
            return false;
        }
        CommonVideoPlayerAttributes commonVideoPlayerAttributes = (CommonVideoPlayerAttributes) other;
        return Intrinsics.m123810e(this.playerControlAttributes, commonVideoPlayerAttributes.playerControlAttributes) && this.useAsynchronousQueueingMode == commonVideoPlayerAttributes.useAsynchronousQueueingMode && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(null, null) && this.useMediaPlaylist == commonVideoPlayerAttributes.useMediaPlaylist && Intrinsics.m123810e(this.playlistMediaSources, commonVideoPlayerAttributes.playlistMediaSources);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getUseMediaPlaylist() {
        return this.useMediaPlaylist;
    }

    public int hashCode() {
        PlayerControlAttributes playerControlAttributes = this.playerControlAttributes;
        int iHashCode = (((((playerControlAttributes == null ? 0 : playerControlAttributes.hashCode()) * 31) + Boolean.hashCode(this.useAsynchronousQueueingMode)) * 29791) + Boolean.hashCode(this.useMediaPlaylist)) * 31;
        List<InterfaceC4434l> list = this.playlistMediaSources;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommonVideoPlayerAttributes(playerControlAttributes=" + this.playerControlAttributes + ", useAsynchronousQueueingMode=" + this.useAsynchronousQueueingMode + ", customLoadControlAttributes=" + ((Object) null) + ", trackSelectorAttributes=" + ((Object) null) + ", useMediaPlaylist=" + this.useMediaPlaylist + ", playlistMediaSources=" + this.playlistMediaSources + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommonVideoPlayerAttributes(PlayerControlAttributes playerControlAttributes, boolean z14, C41578b c41578b, C41579c c41579c, boolean z15, List<? extends InterfaceC4434l> list) {
        this.playerControlAttributes = playerControlAttributes;
        this.useAsynchronousQueueingMode = z14;
        this.useMediaPlaylist = z15;
        this.playlistMediaSources = list;
    }

    public /* synthetic */ CommonVideoPlayerAttributes(PlayerControlAttributes playerControlAttributes, boolean z14, C41578b c41578b, C41579c c41579c, boolean z15, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : playerControlAttributes, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : c41578b, (i14 & 8) != 0 ? null : c41579c, (i14 & 16) != 0 ? false : z15, (i14 & 32) != 0 ? null : list);
    }
}

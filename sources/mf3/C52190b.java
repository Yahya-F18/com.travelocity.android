package mf3;

import androidx.media3.exoplayer.InterfaceC4371k;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoUtils.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Lmf3/b;", "", "<init>", "()V", "Landroidx/media3/exoplayer/k;", "player", "", "j", "(Landroidx/media3/exoplayer/k;)Z", "", IconElement.JSON_PROPERTY_ICON, "i", "(I)Z", "h", "k", PhoneLaunchActivity.TAG, "g", "isVideoPlaying", "d", "(Z)I", "isPlayerMuted", "e", "b", "()I", "closedCaptionAvailable", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mf3.b */
/* loaded from: classes6.dex */
public final class C52190b {

    /* renamed from: a */
    @NotNull
    public static final C52190b f208905a = new C52190b();

    /* renamed from: a */
    public final int m164198a(boolean closedCaptionAvailable) {
        return !closedCaptionAvailable ? C18515R.drawable.icon__closed_caption_disabled : C18515R.drawable.icon__closed_caption;
    }

    /* renamed from: b */
    public final int m164199b() {
        return C18515R.drawable.icon__expand;
    }

    /* renamed from: c */
    public final int m164200c() {
        return C18515R.drawable.icon__more_horiz;
    }

    /* renamed from: d */
    public final int m164201d(boolean isVideoPlaying) {
        return isVideoPlaying ? C18515R.drawable.icon__pause : C18515R.drawable.icon__play_arrow;
    }

    /* renamed from: e */
    public final int m164202e(boolean isPlayerMuted) {
        return isPlayerMuted ? C18515R.drawable.icon__volume_off : C18515R.drawable.icon__volume_up;
    }

    /* renamed from: f */
    public final boolean m164203f(int icon) {
        return icon == C18515R.drawable.icon__closed_caption;
    }

    /* renamed from: g */
    public final boolean m164204g(int icon) {
        return icon == C18515R.drawable.icon__closed_caption_disabled;
    }

    /* renamed from: h */
    public final boolean m164205h(int icon) {
        return icon == C18515R.drawable.icon__expand;
    }

    /* renamed from: i */
    public final boolean m164206i(int icon) {
        return icon == C18515R.drawable.icon__play_arrow;
    }

    /* renamed from: j */
    public final boolean m164207j(@NotNull InterfaceC4371k player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return player.mo20964b0() == 0.0f;
    }

    /* renamed from: k */
    public final boolean m164208k(int icon) {
        return icon == C18515R.drawable.icon__volume_off;
    }
}

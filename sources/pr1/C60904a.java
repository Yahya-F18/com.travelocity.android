package pr1;

import android.content.Context;
import androidx.media3.exoplayer.C4367j;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kr1.CommonVideoPlayerAttributes;
import kr1.PlayerControlAttributes;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoPlayerBuilder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroid/content/Context;", "context", "Lkr1/a;", "commonVideoPlayerAttributes", "Landroidx/media3/exoplayer/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Lkr1/a;)Landroidx/media3/exoplayer/k;", "Landroidx/media3/exoplayer/j;", "b", "(Landroid/content/Context;)Landroidx/media3/exoplayer/j;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pr1.a */
/* loaded from: classes18.dex */
public final class C60904a {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC4371k m190276a(@NotNull Context context, CommonVideoPlayerAttributes commonVideoPlayerAttributes) {
        PlayerControlAttributes playerControlAttributes;
        PlayerControlAttributes playerControlAttributes2;
        PlayerControlAttributes playerControlAttributes3;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4371k.b bVar = new InterfaceC4371k.b(context);
        if (commonVideoPlayerAttributes != null && commonVideoPlayerAttributes.getUseAsynchronousQueueingMode()) {
            bVar.m20590i(m190277b(context));
        }
        if (commonVideoPlayerAttributes != null) {
            commonVideoPlayerAttributes.m131046a();
        }
        if (commonVideoPlayerAttributes != null) {
            commonVideoPlayerAttributes.m131049d();
        }
        if (((commonVideoPlayerAttributes == null || (playerControlAttributes3 = commonVideoPlayerAttributes.getPlayerControlAttributes()) == null) ? null : playerControlAttributes3.getVideoScalingMode()) != null) {
            bVar.m20591j(commonVideoPlayerAttributes.getPlayerControlAttributes().getVideoScalingMode().intValue());
        }
        float playerVolume = (commonVideoPlayerAttributes == null || (playerControlAttributes2 = commonVideoPlayerAttributes.getPlayerControlAttributes()) == null) ? 1.0f : playerControlAttributes2.getPlayerVolume();
        int videoRepeatMode = (commonVideoPlayerAttributes == null || (playerControlAttributes = commonVideoPlayerAttributes.getPlayerControlAttributes()) == null) ? 1 : playerControlAttributes.getVideoRepeatMode();
        InterfaceC4371k interfaceC4371kM20588g = bVar.m20588g();
        interfaceC4371kM20588g.mo20976h(playerVolume);
        interfaceC4371kM20588g.mo20980i0(videoRepeatMode);
        Intrinsics.checkNotNullExpressionValue(interfaceC4371kM20588g, "apply(...)");
        if (commonVideoPlayerAttributes != null && commonVideoPlayerAttributes.getUseMediaPlaylist() && commonVideoPlayerAttributes.m131048c() != null) {
            interfaceC4371kM20588g.mo20575N(commonVideoPlayerAttributes.m131048c());
            interfaceC4371kM20588g.mo20963b();
        }
        return interfaceC4371kM20588g;
    }

    /* renamed from: b */
    public static final C4367j m190277b(Context context) {
        C4367j c4367jM20560j = new C4367j(context).m20560j();
        Intrinsics.checkNotNullExpressionValue(c4367jM20560j, "forceEnableMediaCodecAsynchronousQueueing(...)");
        return c4367jM20560j;
    }
}

package com.expedia.bookings.androidcommon.videoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.media3.exoplayer.source.C4440r;
import androidx.media3.p022ui.PlayerView;
import com.expedia.bookings.androidcommon.videoplayer.Media3VideoPlayerKt;
import com.expedia.bookings.androidcommon.videoplayer.VideoState;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p200e5.C24023t;
import p396l2.C42759h;
import p658v0.C76975c;
import pc3.EnumC59867a;

/* compiled from: Media3VideoPlayer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a9\u0010\u0016\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"", "videoURL", "", "shouldPlay", "Landroidx/media3/exoplayer/k;", "player", "isCarousel", "Landroidx/media3/datasource/a$a;", "factory", "", "MediaVideoPlayer", "(Ljava/lang/String;ZLandroidx/media3/exoplayer/k;ZLandroidx/media3/datasource/a$a;Landroidx/compose/runtime/a;I)V", "CarouselPlayerView", "(Landroidx/media3/exoplayer/k;Landroidx/compose/runtime/a;I)V", "FullPlayer", "Ln0/d3;", "Lcom/expedia/bookings/androidcommon/videoplayer/VideoState;", "videoState", "Landroidx/compose/ui/Modifier;", "errorModifier", "loadingModifier", "handleError", "HandleState", "(Ln0/d3;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "modifier", "isError", "Error", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class Media3VideoPlayerKt {

    /* compiled from: Media3VideoPlayer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.videoplayer.Media3VideoPlayerKt$FullPlayer$1 */
    public static final class C106531 implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ InterfaceC4371k $player;

        public C106531(Context context, InterfaceC4371k interfaceC4371k) {
            this.$context = context;
            this.$player = interfaceC4371k;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PlayerView invoke$lambda$2$lambda$1(Context context, InterfaceC4371k interfaceC4371k, InterfaceC2030n interfaceC2030n, Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PlayerView playerView = new PlayerView(context);
            playerView.setPlayer(interfaceC4371k);
            playerView.setUseController(false);
            playerView.setResizeMode(C42759h.m134761m(interfaceC2030n.mo7530f(), C42759h.m134762p((float) 400)) < 0 ? 4 : 2);
            return playerView;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(final InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1694800487, i14, -1, "com.expedia.bookings.androidcommon.videoplayer.FullPlayer.<anonymous> (Media3VideoPlayer.kt:84)");
            }
            interfaceC3048a.mo12271u(2081413131);
            boolean zMo12203Q = ((i14 & 14) == 4) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.$player);
            final Context context = this.$context;
            final InterfaceC4371k interfaceC4371k = this.$player;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.videoplayer.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Media3VideoPlayerKt.C106531.invoke$lambda$2$lambda$1(context, interfaceC4371k, BoxWithConstraints, (Context) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C3593e.m15452a((Function1) objMo12199O, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048a, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarouselPlayerView(@NotNull final InterfaceC4371k player, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(player, "player");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1087622227);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(player) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1087622227, i15, -1, "com.expedia.bookings.androidcommon.videoplayer.CarouselPlayerView (Media3VideoPlayer.kt:63)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(1389806277);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(player);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.videoplayer.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Media3VideoPlayerKt.CarouselPlayerView$lambda$7$lambda$6(context, player, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a((Function1) objMo12199O, C2012h.m7455b(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), 0.5625f, false, 2, null), null, interfaceC3048aMo12172C, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.videoplayer.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Media3VideoPlayerKt.CarouselPlayerView$lambda$8(player, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerView CarouselPlayerView$lambda$7$lambda$6(Context context, InterfaceC4371k interfaceC4371k, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerView playerView = new PlayerView(context);
        playerView.setPlayer(interfaceC4371k);
        playerView.setUseController(false);
        return playerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselPlayerView$lambda$8(InterfaceC4371k interfaceC4371k, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarouselPlayerView(interfaceC4371k, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void Error(Modifier modifier, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1044679243);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1044679243, i15, -1, "com.expedia.bookings.androidcommon.videoplayer.Error (Media3VideoPlayer.kt:121)");
            }
            if (z14) {
                modifier2 = modifier;
                C18470y.m46503d(C18515R.drawable.icon__auto_renew, EnumC59867a.f237978i, modifier2, null, Color.INSTANCE.m13139i(), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 24624, 8);
            } else {
                modifier2 = modifier;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.videoplayer.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Media3VideoPlayerKt.Error$lambda$11(modifier2, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Error$lambda$11(Modifier modifier, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        Error(modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void FullPlayer(@NotNull final InterfaceC4371k player, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(player, "player");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1521151235);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(player) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1521151235, i15, -1, "com.expedia.bookings.androidcommon.videoplayer.FullPlayer (Media3VideoPlayer.kt:81)");
            }
            C2027m.m7517a(null, null, false, C76975c.m241308e(1694800487, true, new C106531((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), player), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.videoplayer.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Media3VideoPlayerKt.FullPlayer$lambda$9(player, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullPlayer$lambda$9(InterfaceC4371k interfaceC4371k, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FullPlayer(interfaceC4371k, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void HandleState(@NotNull final InterfaceC53426d3<? extends VideoState> videoState, @SuppressLint({"ModifierParameter"}) @NotNull final Modifier errorModifier, @NotNull final Modifier loadingModifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(errorModifier, "errorModifier");
        Intrinsics.checkNotNullParameter(loadingModifier, "loadingModifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-908316534);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(videoState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(errorModifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(loadingModifier) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            boolean z16 = i17 != 0 ? true : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-908316534, i16, -1, "com.expedia.bookings.androidcommon.videoplayer.HandleState (Media3VideoPlayer.kt:105)");
            }
            interfaceC3048aMo12172C.mo12271u(42922248);
            if (z16) {
                Error(errorModifier, Intrinsics.m123810e(videoState.getValue(), VideoState.Error.INSTANCE), interfaceC3048aMo12172C, (i16 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18422e0.m45865a(loadingModifier, null, Intrinsics.m123810e(videoState.getValue(), VideoState.Loading.INSTANCE), null, interfaceC3048aMo12172C, (i16 >> 6) & 14, 10);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.videoplayer.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Media3VideoPlayerKt.HandleState$lambda$10(videoState, errorModifier, loadingModifier, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleState$lambda$10(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Modifier modifier2, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        HandleState(interfaceC53426d3, modifier, modifier2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void MediaVideoPlayer(@NotNull final String videoURL, final boolean z14, @NotNull final InterfaceC4371k player, final boolean z15, @NotNull final InterfaceC4223a.a factory, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(videoURL, "videoURL");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(factory, "factory");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1726033884);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(videoURL) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(player) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(factory) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1726033884, i15, -1, "com.expedia.bookings.androidcommon.videoplayer.MediaVideoPlayer (Media3VideoPlayer.kt:37)");
            }
            C24023t c24023tM70687b = C24023t.m70687b(videoURL);
            Intrinsics.checkNotNullExpressionValue(c24023tM70687b, "fromUri(...)");
            C4440r c4440rMo20414d = new C4440r.b(factory).mo20414d(c24023tM70687b);
            Intrinsics.checkNotNullExpressionValue(c4440rMo20414d, "createMediaSource(...)");
            player.mo20579k(c4440rMo20414d, true);
            interfaceC3048aMo12172C.mo12271u(-1028913130);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(player) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Media3VideoPlayerKt$MediaVideoPlayer$1$1(player, z14, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = (i15 >> 6) & 14;
            C90423g0.m167427g(player, (Function2) objMo12199O, interfaceC3048aMo12172C, i16);
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(-1028906299);
                CarouselPlayerView(player, interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1028905027);
                FullPlayer(player, interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1028904179);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(player);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.videoplayer.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Media3VideoPlayerKt.MediaVideoPlayer$lambda$3$lambda$2(player, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.videoplayer.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Media3VideoPlayerKt.MediaVideoPlayer$lambda$4(videoURL, z14, player, z15, factory, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 MediaVideoPlayer$lambda$3$lambda$2(final InterfaceC4371k interfaceC4371k, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new InterfaceC53418c0() { // from class: com.expedia.bookings.androidcommon.videoplayer.Media3VideoPlayerKt$MediaVideoPlayer$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                interfaceC4371k.release();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaVideoPlayer$lambda$4(String str, boolean z14, InterfaceC4371k interfaceC4371k, boolean z15, InterfaceC4223a.a aVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MediaVideoPlayer(str, z14, interfaceC4371k, z15, aVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

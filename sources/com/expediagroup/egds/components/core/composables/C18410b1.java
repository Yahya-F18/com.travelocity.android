package com.expediagroup.egds.components.core.composables;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.media3.p022ui.PlayerView;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18410b1;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import du3.C23268a;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p200e5.C24023t;
import p200e5.InterfaceC24027x;
import p396l2.C42759h;
import p607t1.C71330i;
import pd3.C59954c;
import pd3.EnumC59952a;
import pd3.InterfaceC59953b;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import sb3.AbstractC68185j;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSVideo.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a]\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a}\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ag\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010#\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b#\u0010$\u001ak\u0010*\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010)\u001a\u00020\tH\u0003¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\fH\u0003¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b/\u00100\u001ae\u00104\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0006\u00102\u001a\u0002012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010)\u001a\u00020\tH\u0003¢\u0006\u0004\b4\u00105\u001a?\u00107\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b7\u00108\u001a'\u0010<\u001a\u00020\u00002\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b<\u0010=\u001a\u0017\u0010?\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0000H\u0001¢\u0006\u0004\b?\u0010@\u001a\u0017\u0010B\u001a\u00020A2\u0006\u0010>\u001a\u00020\u0000H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0013\u0010D\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\bD\u0010E\"\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010G¨\u0006R²\u0006\u000e\u0010I\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010K\u001a\u0004\u0018\u00010J8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010L\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010M\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010N\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010O\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010P\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010Q\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "videoUrl", "Lpd3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "Landroidx/compose/ui/Modifier;", "modifier", "thumbNailUrl", "Lqc3/a;", "thumbnailAspectRatio", "", "playWhenReady", "Lkotlin/Function1;", "", "onPlayerStateChange", "j", "(Ljava/lang/String;Lpd3/a;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqc3/a;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroid/view/View$OnTouchListener;", "ytPlayerOnTouchListener", "showFullscreenButtonInYtPlayer", "openYtFullscreenInLandscape", "i", "(Ljava/lang/String;Lpd3/a;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqc3/a;ZLkotlin/jvm/functions/Function1;Landroid/view/View$OnTouchListener;ZZLandroidx/compose/runtime/a;II)V", "onTouchListener", "showFullscreenButton", "openFullScreenInLandscape", "k", "(Ljava/lang/String;Lpd3/a;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroid/view/View$OnTouchListener;ZZLandroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "Landroid/webkit/WebChromeClient;", "O", "(Landroid/content/Context;Z)Landroid/webkit/WebChromeClient;", "", "Le5/t$k;", "subtitleConfigurations", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lpd3/a;Lqc3/a;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/media3/exoplayer/k;", "player", "showPlayPauseButton", "showBuffer", "showSubtitles", "t", "(Landroidx/media3/exoplayer/k;Lpd3/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "q", "(Landroidx/compose/runtime/a;I)V", "videoThumbnail", "s", "(Ljava/lang/String;Lqc3/a;Landroidx/compose/runtime/a;I)V", "Landroidx/media3/ui/PlayerView;", "playerView", "showPlayPause", "L", "(Landroidx/media3/exoplayer/k;Landroidx/media3/ui/PlayerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "showThumbnail", "r", "(Landroidx/media3/exoplayer/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", FigureElement.JSON_PROPERTY_RATIO, "videoId", "N", "(FLjava/lang/String;Z)Ljava/lang/String;", "youtubeUrl", "K", "(Ljava/lang/String;)Ljava/lang/String;", "", "M", "(Ljava/lang/String;)Ljava/lang/Void;", "J", "(Ljava/lang/String;)Z", "Ll2/h;", "F", "videoButtonSize", "isPlaying", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "isPlayerReady", "initialPlay", "shouldShowBuffer", "shouldShowPlayButton", "shouldShowThumbnail", "playReady", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.b1 */
/* loaded from: classes7.dex */
public final class C18410b1 {

    /* renamed from: a */
    public static final float f56340a = C42759h.m134762p(52);

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$a0 */
    public static final class a0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4371k f56342d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59952a f56343e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f56344f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f56345g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f56346h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56347i;

        /* renamed from: j */
        public final /* synthetic */ int f56348j;

        /* renamed from: k */
        public final /* synthetic */ int f56349k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(InterfaceC4371k interfaceC4371k, EnumC59952a enumC59952a, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13, boolean z14, int i14, int i15) {
            super(2);
            this.f56342d = interfaceC4371k;
            this.f56343e = enumC59952a;
            this.f56344f = function1;
            this.f56345g = function12;
            this.f56346h = function13;
            this.f56347i = z14;
            this.f56348j = i14;
            this.f56349k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45767t(this.f56342d, this.f56343e, this.f56344f, this.f56345g, this.f56346h, this.f56347i, interfaceC3048a, C53512x1.m167679a(this.f56348j | 1), this.f56349k);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSVideoKt$EGDSDirectVideoPlayer$2", m123675f = "EGDSVideo.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f56350d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4371k f56351e;

        /* renamed from: f */
        public final /* synthetic */ C24023t f56352f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56353g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4371k interfaceC4371k, C24023t c24023t, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f56351e = interfaceC4371k;
            this.f56352f = c24023t;
            this.f56353g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f56351e, this.f56352f, this.f56353g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f56350d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f56351e.mo20946Q(C18410b1.m45755h(this.f56353g));
            this.f56351e.mo70635t(this.f56352f);
            this.f56351e.mo20963b();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"com/expediagroup/egds/components/core/composables/b1$b0", "Le5/x$d;", "", "state", "", "onPlaybackStateChanged", "(I)V", "", "isPlaying", "onIsPlayingChanged", "(Z)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$b0 */
    public static final class b0 implements InterfaceC24027x.d {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f56354d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f56355e;

        /* renamed from: f */
        public final /* synthetic */ PlayerView f56356f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC4371k f56357g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56358h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f56359i;

        /* JADX WARN: Multi-variable type inference failed */
        public b0(Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, PlayerView playerView, InterfaceC4371k interfaceC4371k, boolean z14, Function1<? super Boolean, Unit> function13) {
            this.f56354d = function1;
            this.f56355e = function12;
            this.f56356f = playerView;
            this.f56357g = interfaceC4371k;
            this.f56358h = z14;
            this.f56359i = function13;
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onIsPlayingChanged(boolean isPlaying) {
            super.onIsPlayingChanged(isPlaying);
            this.f56359i.invoke(Boolean.valueOf(isPlaying));
        }

        @Override // p200e5.InterfaceC24027x.d
        public void onPlaybackStateChanged(int state) {
            super.onPlaybackStateChanged(state);
            if (state == 2) {
                this.f56354d.invoke(Boolean.TRUE);
                this.f56355e.invoke(Boolean.FALSE);
                this.f56356f.m21853w();
            } else {
                if (state != 3) {
                    return;
                }
                this.f56354d.invoke(Boolean.FALSE);
                if (!this.f56357g.mo21007v()) {
                    this.f56355e.invoke(Boolean.TRUE);
                } else {
                    this.f56356f.m21839F();
                    this.f56356f.setShowSubtitleButton(this.f56358h);
                }
            }
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$c */
    public static final class c extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4149x f56360d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4371k f56361e;

        /* compiled from: EGDSVideo.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.b1$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f56362a;

            static {
                int[] iArr = new int[AbstractC4126q.a.values().length];
                try {
                    iArr[AbstractC4126q.a.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AbstractC4126q.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f56362a = iArr;
            }
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/expediagroup/egds/components/core/composables/b1$c$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.b1$c$b */
        public static final class b implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC4149x f56363a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f56364b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC4371k f56365c;

            public b(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u, InterfaceC4371k interfaceC4371k) {
                this.f56363a = interfaceC4149x;
                this.f56364b = interfaceC4139u;
                this.f56365c = interfaceC4371k;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f56363a.getLifecycle().mo18746d(this.f56364b);
                this.f56365c.release();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC4149x interfaceC4149x, InterfaceC4371k interfaceC4371k) {
            super(1);
            this.f56360d = interfaceC4149x;
            this.f56361e = interfaceC4371k;
        }

        /* renamed from: h */
        public static final void m45776h(InterfaceC4371k player, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(player, "$player");
            Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(event, "event");
            int i14 = a.f56362a[event.ordinal()];
            if (i14 == 1) {
                player.mo70627f();
            } else if (i14 == 2) {
                player.mo70624c();
            } else {
                if (i14 != 3) {
                    return;
                }
                player.stop();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            final InterfaceC4371k interfaceC4371k = this.f56361e;
            InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expediagroup.egds.components.core.composables.c1
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                    C18410b1.c.m45776h(interfaceC4371k, interfaceC4149x, aVar);
                }
            };
            this.f56360d.getLifecycle().mo18743a(interfaceC4139u);
            return new b(this.f56360d, interfaceC4139u, this.f56361e);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"com/expediagroup/egds/components/core/composables/b1$c0", "Landroid/webkit/WebChromeClient;", "Landroid/view/View;", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/View;", "getCustomView", "()Landroid/view/View;", "setCustomView", "(Landroid/view/View;)V", "customView", "b", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "getCustomViewCallback", "()Landroid/webkit/WebChromeClient$CustomViewCallback;", "setCustomViewCallback", "(Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "customViewCallback", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$c0 */
    public static final class c0 extends WebChromeClient {

        /* renamed from: a, reason: from kotlin metadata */
        public View customView;

        /* renamed from: b, reason: from kotlin metadata */
        public WebChromeClient.CustomViewCallback customViewCallback;

        /* renamed from: c */
        public final /* synthetic */ Context f56368c;

        /* renamed from: d */
        public final /* synthetic */ boolean f56369d;

        public c0(Context context, boolean z14) {
            this.f56368c = context;
            this.f56369d = z14;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Window window;
            Window window2;
            View decorView;
            View decorView2 = null;
            if (this.customView != null) {
                Context context = this.f56368c;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null && (window2 = activity.getWindow()) != null && (decorView = window2.getDecorView()) != null) {
                    ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(this.customView);
                    }
                }
                View view = this.customView;
                if (view != null) {
                    view.setVisibility(8);
                }
                this.customView = null;
            }
            if (this.f56369d) {
                Context context2 = this.f56368c;
                Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity2 != null) {
                    activity2.setRequestedOrientation(-1);
                }
            }
            Context context3 = this.f56368c;
            Activity activity3 = context3 instanceof Activity ? (Activity) context3 : null;
            if (activity3 != null && (window = activity3.getWindow()) != null) {
                decorView2 = window.getDecorView();
            }
            if (decorView2 == null) {
                return;
            }
            decorView2.setSystemUiVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(@NotNull View view, @NotNull WebChromeClient.CustomViewCallback callback) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (this.customView != null) {
                callback.onCustomViewHidden();
                return;
            }
            this.customView = view;
            this.customViewCallback = callback;
            Context context = this.f56368c;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                if (this.f56369d) {
                    activity.setRequestedOrientation(0);
                }
                activity.addContentView(this.customView, new ViewGroup.LayoutParams(-1, -1));
                activity.getWindow().getDecorView().setSystemUiVisibility(4);
            }
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "showPlayPause", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$d */
    public static final class d extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56370d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f56370d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45778a(boolean z14) {
            C18410b1.m45752e(this.f56370d, z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45778a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "showBuffer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$e */
    public static final class e extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56371d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f56371d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45779a(boolean z14) {
            C18410b1.m45750c(this.f56371d, z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45779a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$f */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56372d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f56372d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45780a(boolean z14) {
            C18410b1.m45754g(this.f56372d, z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45780a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$g */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56373d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f56373d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45781a(boolean z14) {
            C18410b1.m45752e(this.f56373d, z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45781a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56374d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56375e;

        /* renamed from: f */
        public final /* synthetic */ String f56376f;

        /* renamed from: g */
        public final /* synthetic */ EnumC59952a f56377g;

        /* renamed from: h */
        public final /* synthetic */ EnumC62199a f56378h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56379i;

        /* renamed from: j */
        public final /* synthetic */ List<C24023t.k> f56380j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Boolean, Unit> f56381k;

        /* renamed from: l */
        public final /* synthetic */ int f56382l;

        /* renamed from: m */
        public final /* synthetic */ int f56383m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, Modifier modifier, String str2, EnumC59952a enumC59952a, EnumC62199a enumC62199a, boolean z14, List<? extends C24023t.k> list, Function1<? super Boolean, Unit> function1, int i14, int i15) {
            super(2);
            this.f56374d = str;
            this.f56375e = modifier;
            this.f56376f = str2;
            this.f56377g = enumC59952a;
            this.f56378h = enumC62199a;
            this.f56379i = z14;
            this.f56380j = list;
            this.f56381k = function1;
            this.f56382l = i14;
            this.f56383m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45748a(this.f56374d, this.f56375e, this.f56376f, this.f56377g, this.f56378h, this.f56379i, this.f56380j, this.f56381k, interfaceC3048a, C53512x1.m167679a(this.f56382l | 1), this.f56383m);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56385d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59952a f56386e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56387f;

        /* renamed from: g */
        public final /* synthetic */ String f56388g;

        /* renamed from: h */
        public final /* synthetic */ EnumC62199a f56389h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56390i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f56391j;

        /* renamed from: k */
        public final /* synthetic */ int f56392k;

        /* renamed from: l */
        public final /* synthetic */ int f56393l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(String str, EnumC59952a enumC59952a, Modifier modifier, String str2, EnumC62199a enumC62199a, boolean z14, Function1<? super Boolean, Unit> function1, int i14, int i15) {
            super(2);
            this.f56385d = str;
            this.f56386e = enumC59952a;
            this.f56387f = modifier;
            this.f56388g = str2;
            this.f56389h = enumC62199a;
            this.f56390i = z14;
            this.f56391j = function1;
            this.f56392k = i14;
            this.f56393l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45757j(this.f56385d, this.f56386e, this.f56387f, this.f56388g, this.f56389h, this.f56390i, this.f56391j, interfaceC3048a, C53512x1.m167679a(this.f56392k | 1), this.f56393l);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56395d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59952a f56396e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56397f;

        /* renamed from: g */
        public final /* synthetic */ String f56398g;

        /* renamed from: h */
        public final /* synthetic */ EnumC62199a f56399h;

        /* renamed from: i */
        public final /* synthetic */ boolean f56400i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f56401j;

        /* renamed from: k */
        public final /* synthetic */ View.OnTouchListener f56402k;

        /* renamed from: l */
        public final /* synthetic */ boolean f56403l;

        /* renamed from: m */
        public final /* synthetic */ boolean f56404m;

        /* renamed from: n */
        public final /* synthetic */ int f56405n;

        /* renamed from: o */
        public final /* synthetic */ int f56406o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(String str, EnumC59952a enumC59952a, Modifier modifier, String str2, EnumC62199a enumC62199a, boolean z14, Function1<? super Boolean, Unit> function1, View.OnTouchListener onTouchListener, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f56395d = str;
            this.f56396e = enumC59952a;
            this.f56397f = modifier;
            this.f56398g = str2;
            this.f56399h = enumC62199a;
            this.f56400i = z14;
            this.f56401j = function1;
            this.f56402k = onTouchListener;
            this.f56403l = z15;
            this.f56404m = z16;
            this.f56405n = i14;
            this.f56406o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45756i(this.f56395d, this.f56396e, this.f56397f, this.f56398g, this.f56399h, this.f56400i, this.f56401j, this.f56402k, this.f56403l, this.f56404m, interfaceC3048a, C53512x1.m167679a(this.f56405n | 1), this.f56406o);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/Context;", "context", "Landroid/webkit/WebView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroid/webkit/WebView;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$n */
    public static final class n extends Lambda implements Function1<Context, WebView> {

        /* renamed from: d */
        public final /* synthetic */ View.OnTouchListener f56408d;

        /* renamed from: e */
        public final /* synthetic */ boolean f56409e;

        /* renamed from: f */
        public final /* synthetic */ float f56410f;

        /* renamed from: g */
        public final /* synthetic */ String f56411g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56412h;

        /* renamed from: i */
        public final /* synthetic */ q f56413i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(View.OnTouchListener onTouchListener, boolean z14, float f14, String str, boolean z15, q qVar) {
            super(1);
            this.f56408d = onTouchListener;
            this.f56409e = z14;
            this.f56410f = f14;
            this.f56411g = str;
            this.f56412h = z15;
            this.f56413i = qVar;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WebView invoke(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            WebView webView = new WebView(context);
            View.OnTouchListener onTouchListener = this.f56408d;
            boolean z14 = this.f56409e;
            float f14 = this.f56410f;
            String str = this.f56411g;
            boolean z15 = this.f56412h;
            q qVar = this.f56413i;
            webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.setOnTouchListener(onTouchListener);
            webView.setWebChromeClient(C18410b1.m45747O(context, z14));
            webView.loadData(C18410b1.m45746N(f14, str, z15), "text/html", "UTF-8");
            webView.addJavascriptInterface(new C59954c(qVar), "Android");
            return webView;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/webkit/WebView;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/webkit/WebView;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$o */
    public static final class o extends Lambda implements Function1<WebView, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<WebView> f56414d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC53449i1<WebView> interfaceC53449i1) {
            super(1);
            this.f56414d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m45786a(@NotNull WebView it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C18410b1.m45762o(this.f56414d, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(WebView webView) {
            m45786a(webView);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56415d;

        /* renamed from: e */
        public final /* synthetic */ EnumC59952a f56416e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56417f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f56418g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f56419h;

        /* renamed from: i */
        public final /* synthetic */ View.OnTouchListener f56420i;

        /* renamed from: j */
        public final /* synthetic */ boolean f56421j;

        /* renamed from: k */
        public final /* synthetic */ boolean f56422k;

        /* renamed from: l */
        public final /* synthetic */ int f56423l;

        /* renamed from: m */
        public final /* synthetic */ int f56424m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(String str, EnumC59952a enumC59952a, boolean z14, Modifier modifier, Function1<? super Boolean, Unit> function1, View.OnTouchListener onTouchListener, boolean z15, boolean z16, int i14, int i15) {
            super(2);
            this.f56415d = str;
            this.f56416e = enumC59952a;
            this.f56417f = z14;
            this.f56418g = modifier;
            this.f56419h = function1;
            this.f56420i = onTouchListener;
            this.f56421j = z15;
            this.f56422k = z16;
            this.f56423l = i14;
            this.f56424m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45758k(this.f56415d, this.f56416e, this.f56417f, this.f56418g, this.f56419h, this.f56420i, this.f56421j, this.f56422k, interfaceC3048a, C53512x1.m167679a(this.f56423l | 1), this.f56424m);
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"com/expediagroup/egds/components/core/composables/b1$q", "Lpd3/b;", "", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$q */
    public static final class q implements InterfaceC59953b {

        /* renamed from: a */
        public final /* synthetic */ Function1<Boolean, Unit> f56425a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56426b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56427c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56428d;

        /* JADX WARN: Multi-variable type inference failed */
        public q(Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            this.f56425a = function1;
            this.f56426b = interfaceC53449i1;
            this.f56427c = interfaceC53449i12;
            this.f56428d = interfaceC53449i13;
        }

        @Override // pd3.InterfaceC59953b
        /* renamed from: a */
        public void mo45787a(int state) {
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f56428d;
            boolean zM45760m = false;
            if (state == -1) {
                C18410b1.m45763p(this.f56427c, true);
            } else if (state != 0) {
                if (state == 1) {
                    C18410b1.m45759l(this.f56426b, false);
                    zM45760m = true;
                } else if (state != 2) {
                    zM45760m = C18410b1.m45760m(interfaceC53449i1);
                }
            }
            C18410b1.m45761n(interfaceC53449i1, zM45760m);
            this.f56425a.invoke(Boolean.valueOf(C18410b1.m45760m(this.f56428d)));
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56429d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i14) {
            super(2);
            this.f56429d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45764q(interfaceC3048a, C53512x1.m167679a(this.f56429d | 1));
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$s */
    public static final class s extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f56430d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f56431e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f56432f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC4371k interfaceC4371k) {
            super(0);
            this.f56430d = function1;
            this.f56431e = function12;
            this.f56432f = interfaceC4371k;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function1<Boolean, Unit> function1 = this.f56430d;
            Boolean bool = Boolean.FALSE;
            function1.invoke(bool);
            this.f56431e.invoke(bool);
            this.f56432f.mo70627f();
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4371k f56433d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f56434e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f56435f;

        /* renamed from: g */
        public final /* synthetic */ int f56436g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public t(InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, int i14) {
            super(2);
            this.f56433d = interfaceC4371k;
            this.f56434e = function1;
            this.f56435f = function12;
            this.f56436g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45765r(this.f56433d, this.f56434e, this.f56435f, interfaceC3048a, C53512x1.m167679a(this.f56436g | 1));
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56437d;

        /* renamed from: e */
        public final /* synthetic */ EnumC62199a f56438e;

        /* renamed from: f */
        public final /* synthetic */ int f56439f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, EnumC62199a enumC62199a, int i14) {
            super(2);
            this.f56437d = str;
            this.f56438e = enumC62199a;
            this.f56439f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18410b1.m45766s(this.f56437d, this.f56438e, interfaceC3048a, C53512x1.m167679a(this.f56439f | 1));
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/content/Context;", "it", "Landroidx/media3/ui/PlayerView;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/media3/ui/PlayerView;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$y */
    public static final class y extends Lambda implements Function1<Context, PlayerView> {

        /* renamed from: d */
        public final /* synthetic */ PlayerView f56443d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(PlayerView playerView) {
            super(1);
            this.f56443d = playerView;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PlayerView invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f56443d;
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/media3/ui/PlayerView;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/media3/ui/PlayerView;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$z */
    public static final class z extends Lambda implements Function1<PlayerView, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4371k f56444d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f56445e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f56446f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f56447g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56448h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13, boolean z14) {
            super(1);
            this.f56444d = interfaceC4371k;
            this.f56445e = function1;
            this.f56446f = function12;
            this.f56447g = function13;
            this.f56448h = z14;
        }

        /* renamed from: a */
        public final void m45792a(@NotNull PlayerView it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C18410b1.m45744L(this.f56444d, it, this.f56445e, this.f56446f, this.f56447g, this.f56448h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlayerView playerView) {
            m45792a(playerView);
            return Unit.f159932a;
        }
    }

    /* renamed from: J */
    public static final boolean m45742J(String str) {
        return StringsKt.m130297S(str, "youtube", true) || StringsKt.m130297S(str, "youtu.be", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m45743K(@org.jetbrains.annotations.NotNull java.lang.String r13) {
        /*
            java.lang.String r0 = "youtubeUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.net.URI r0 = new java.net.URI     // Catch: java.lang.Exception -> Le4
            r0.<init>(r13)     // Catch: java.lang.Exception -> Le4
            java.lang.String r1 = r0.getHost()
            java.lang.String r2 = "getHost(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r3 = "youtube.com"
            r4 = 0
            r5 = 2
            r6 = 0
            boolean r1 = kotlin.text.StringsKt.m130301U(r1, r3, r4, r5, r6)
            if (r1 == 0) goto L61
            java.lang.String r1 = r0.getQuery()
            if (r1 == 0) goto L61
            java.lang.String r7 = r0.getQuery()
            java.lang.String r0 = "getQuery(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String r0 = "&"
            java.lang.String[] r8 = new java.lang.String[]{r0}
            r11 = 6
            r12 = 0
            r9 = 0
            r10 = 0
            java.util.List r0 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L41:
            boolean r1 = r0.hasNext()
            java.lang.String r2 = "v="
            if (r1 == 0) goto L57
            java.lang.Object r1 = r0.next()
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = kotlin.text.C41405k.m130413P(r3, r2, r4, r5, r6)
            if (r3 == 0) goto L41
            goto L58
        L57:
            r1 = r6
        L58:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Lcf
            java.lang.String r6 = kotlin.text.StringsKt.m130322e1(r1, r2, r6, r5, r6)
            goto Lcf
        L61:
            java.lang.String r1 = r0.getHost()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r7 = "youtu.be"
            boolean r1 = kotlin.text.StringsKt.m130301U(r1, r7, r4, r5, r6)
            java.lang.String r7 = "getPath(...)"
            if (r1 == 0) goto L80
            java.lang.String r0 = r0.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            java.lang.String r1 = "/"
            java.lang.String r6 = kotlin.text.StringsKt.m130322e1(r0, r1, r6, r5, r6)
            goto Lcf
        L80:
            java.lang.String r1 = r0.getHost()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = kotlin.text.StringsKt.m130301U(r1, r3, r4, r5, r6)
            if (r1 == 0) goto La8
            java.lang.String r1 = r0.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            java.lang.String r8 = "/embed/"
            boolean r1 = kotlin.text.C41405k.m130413P(r1, r8, r4, r5, r6)
            if (r1 == 0) goto La8
            java.lang.String r0 = r0.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            java.lang.String r6 = kotlin.text.StringsKt.m130322e1(r0, r8, r6, r5, r6)
            goto Lcf
        La8:
            java.lang.String r1 = r0.getHost()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            boolean r1 = kotlin.text.StringsKt.m130301U(r1, r3, r4, r5, r6)
            if (r1 == 0) goto Ldb
            java.lang.String r1 = r0.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            java.lang.String r2 = "/shorts/"
            boolean r1 = kotlin.text.C41405k.m130413P(r1, r2, r4, r5, r6)
            if (r1 == 0) goto Ldb
            java.lang.String r0 = r0.getPath()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            java.lang.String r6 = kotlin.text.StringsKt.m130322e1(r0, r2, r6, r5, r6)
        Lcf:
            if (r6 == 0) goto Ld2
            return r6
        Ld2:
            m45745M(r13)
            kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
            r13.<init>()
            throw r13
        Ldb:
            m45745M(r13)
            kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
            r13.<init>()
            throw r13
        Le4:
            m45745M(r13)
            kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
            r13.<init>()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18410b1.m45743K(java.lang.String):java.lang.String");
    }

    /* renamed from: L */
    public static final void m45744L(InterfaceC4371k interfaceC4371k, PlayerView playerView, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13, boolean z14) {
        interfaceC4371k.mo20928C(new b0(function1, function12, playerView, interfaceC4371k, z14, function13));
    }

    /* renamed from: M */
    public static final Void m45745M(String str) {
        throw new IllegalArgumentException("Invalid YouTube URL: " + str + ".\n Following formats are supported:\n * 1. https://www.youtube.com/watch?v=U422ljZiXbo\n * 2. https://www.youtube.com/embed/U422ljZiXbo\n * 3. https://youtu.be/U422ljZiXbo\n * 4. https://www.youtube.com/shorts/U422ljZiXbo");
    }

    /* renamed from: N */
    public static final String m45746N(float f14, String str, boolean z14) {
        return "\n    <!DOCTYPE html>\n    <html>\n    <head>\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no\">\n        <style type=\"text/css\">\n          body {\n            margin: 0;\n            padding: 0;\n            overflow-x: hidden;\n          }\n        </style>\n    </head>\n    <body>\n    <div id=\"player\"></div>\n    <script>\n      var tag = document.createElement('script');\n      tag.src = \"https://www.youtube.com/iframe_api\";\n      var firstScriptTag = document.getElementsByTagName('script')[0];\n      firstScriptTag.parentNode.insertBefore(tag, firstScriptTag);\n\n      var player;\n      function onYouTubeIframeAPIReady() {\n        var width = document.documentElement.clientWidth;\n        var desiredAspectRatio = " + f14 + ";  // Desired aspect ratio\n        var height = width / desiredAspectRatio;\n        document.getElementById('player').style.width = width + 'px';\n        document.getElementById('player').style.height = height + 'px';\n        player = new YT.Player('player', {\n          height: height,\n          width: width,\n          videoId: '" + str + "',\n          playerVars: {\n          'controls': 1,  // Show native controls\n          'rel': 0,       // Don't show related videos\n          'showinfo': 0,  // Don’t show video title and player actions\n          'fs': " + (z14 ? "1" : "0") + "        // enable/disable full screen button\n          },\n          events: {\n            'onReady': onPlayerReady,\n            'onStateChange': onPlayerStateChange,\n            'onError': onPlayerError\n          }\n        });\n      }\n\n      function onPlayerReady(event) {\n        Android.onStateChange(YT.PlayerState.UNSTARTED);\n      }\n\n      function onPlayerStateChange(event) {\n        Android.onStateChange(event.data);\n        if (event.data == YT.PlayerState.ENDED) {\n            player.seekTo(0);\n            player.pauseVideo();\n        }\n      }\n\n      function onPlayerError(event) {\n        console.error('Player error:', event);\n      }\n    </script>\n    </body>\n    </html>\n    ";
    }

    @NotNull
    /* renamed from: O */
    public static final WebChromeClient m45747O(@NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new c0(context, z14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45748a(@org.jetbrains.annotations.NotNull java.lang.String r20, androidx.compose.p019ui.Modifier r21, java.lang.String r22, @org.jetbrains.annotations.NotNull pd3.EnumC59952a r23, qc3.EnumC62199a r24, boolean r25, java.util.List<? extends p200e5.C24023t.k> r26, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18410b1.m45748a(java.lang.String, androidx.compose.ui.Modifier, java.lang.String, pd3.a, qc3.a, boolean, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final boolean m45749b(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: c */
    public static final void m45750c(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: d */
    public static final boolean m45751d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m45752e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f */
    public static final boolean m45753f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m45754g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final boolean m45755h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    @kotlin.Deprecated
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45756i(@org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull pd3.EnumC59952a r26, androidx.compose.p019ui.Modifier r27, java.lang.String r28, qc3.EnumC62199a r29, boolean r30, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r31, android.view.View.OnTouchListener r32, boolean r33, boolean r34, androidx.compose.runtime.InterfaceC3048a r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18410b1.m45756i(java.lang.String, pd3.a, androidx.compose.ui.Modifier, java.lang.String, qc3.a, boolean, kotlin.jvm.functions.Function1, android.view.View$OnTouchListener, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    @kotlin.Deprecated
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45757j(@org.jetbrains.annotations.NotNull java.lang.String r20, @org.jetbrains.annotations.NotNull pd3.EnumC59952a r21, androidx.compose.p019ui.Modifier r22, java.lang.String r23, qc3.EnumC62199a r24, boolean r25, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18410b1.m45757j(java.lang.String, pd3.a, androidx.compose.ui.Modifier, java.lang.String, qc3.a, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45758k(@org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull pd3.EnumC59952a r26, boolean r27, androidx.compose.p019ui.Modifier r28, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r29, android.view.View.OnTouchListener r30, boolean r31, boolean r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18410b1.m45758k(java.lang.String, pd3.a, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, android.view.View$OnTouchListener, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final void m45759l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final boolean m45760m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m45761n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final void m45762o(InterfaceC53449i1<WebView> interfaceC53449i1, WebView webView) {
        interfaceC53449i1.setValue(webView);
    }

    /* renamed from: p */
    public static final void m45763p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final void m45764q(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(238202427);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(238202427, i14, -1, "com.expediagroup.egds.components.core.composables.PlayerBuffer (EGDSVideo.kt:555)");
            }
            C18422e0.m45866b(AbstractC68185j.d.f272779i, C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), null, interfaceC3048aMo12172C, 6, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(i14));
        }
    }

    /* renamed from: r */
    public static final void m45765r(InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2139515108);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2139515108, i14, -1, "com.expediagroup.egds.components.core.composables.PlayerButton (EGDSVideo.kt:621)");
        }
        AbstractC62206h.Local local = new AbstractC62206h.Local(C18376R.drawable.exo_styled_controls_play, false);
        float f14 = f56340a;
        C18399a0.m45666b(local, null, C71330i.m223057b(C18376R.string.play_video_content_description, interfaceC3048aMo12172C, 0), new AbstractC62205g.SizeValue(f14, f14, null), null, null, null, 0, false, new s(function1, function12, interfaceC4371k), null, null, null, interfaceC3048aMo12172C, 0, 0, 7666);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t(interfaceC4371k, function1, function12, i14));
        }
    }

    /* renamed from: s */
    public static final void m45766s(String str, EnumC62199a enumC62199a, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        EnumC62199a enumC62199a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1327553659);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC62199a) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            enumC62199a2 = enumC62199a;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1327553659, i16, -1, "com.expediagroup.egds.components.core.composables.PlayerThumbnail (EGDSVideo.kt:566)");
            }
            if (str.length() > 0) {
                enumC62199a2 = enumC62199a;
                C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), null, null, null, enumC62199a2, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, (i16 << 9) & 57344, 0, 8174);
            } else {
                enumC62199a2 = enumC62199a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new u(str, enumC62199a2, i14));
        }
    }

    /* renamed from: t */
    public static final void m45767t(InterfaceC4371k interfaceC4371k, EnumC59952a enumC59952a, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1830390404);
        Function1<? super Boolean, Unit> function14 = (i15 & 4) != 0 ? v.f56440d : function1;
        Function1<? super Boolean, Unit> function15 = (i15 & 8) != 0 ? w.f56441d : function12;
        Function1<? super Boolean, Unit> function16 = (i15 & 16) != 0 ? x.f56442d : function13;
        boolean z15 = (i15 & 32) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(1830390404, i16, -1, "com.expediagroup.egds.components.core.composables.VideoPlayerView (EGDSVideo.kt:526)");
        } else {
            i16 = i14;
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048aMo12172C.mo12271u(-1594192088);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        Object obj = objMo12199O;
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            PlayerView playerView = new PlayerView(context);
            playerView.setPlayer(interfaceC4371k);
            playerView.setShowNextButton(false);
            playerView.setShowPreviousButton(false);
            interfaceC3048aMo12172C.mo12187I(playerView);
            obj = playerView;
        }
        interfaceC3048aMo12172C.mo12262r();
        Function1<? super Boolean, Unit> function17 = function15;
        Function1<? super Boolean, Unit> function18 = function14;
        C3593e.m15452a(new y((PlayerView) obj), C3519q2.m15206a(C2043r1.m7571f(C2012h.m7455b(Modifier.INSTANCE, enumC59952a.m187326b(), false, 2, null), 0.0f, 1, null), "EGDSVideo"), new z(interfaceC4371k, function16, function17, function18, z15), interfaceC3048aMo12172C, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a0(interfaceC4371k, enumC59952a, function18, function17, function16, z15, i16, i15));
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$a */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final a f56341d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45774a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45774a(boolean z14) {
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$i */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final i f56384d = new i();

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45782a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45782a(boolean z14) {
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$k */
    public static final class k extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final k f56394d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45783a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45783a(boolean z14) {
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$m */
    public static final class m extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final m f56407d = new m();

        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45784a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45784a(boolean z14) {
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$v */
    public static final class v extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final v f56440d = new v();

        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45788a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45788a(boolean z14) {
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$w */
    public static final class w extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final w f56441d = new w();

        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45789a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45789a(boolean z14) {
        }
    }

    /* compiled from: EGDSVideo.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b1$x */
    public static final class x extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final x f56442d = new x();

        public x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m45790a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m45790a(boolean z14) {
        }
    }
}

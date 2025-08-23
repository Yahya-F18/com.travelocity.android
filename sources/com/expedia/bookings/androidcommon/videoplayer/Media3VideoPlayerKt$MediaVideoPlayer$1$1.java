package com.expedia.bookings.androidcommon.videoplayer;

import androidx.media3.exoplayer.InterfaceC4371k;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: Media3VideoPlayer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.videoplayer.Media3VideoPlayerKt$MediaVideoPlayer$1$1", m123675f = "Media3VideoPlayer.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class Media3VideoPlayerKt$MediaVideoPlayer$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC4371k $player;
    final /* synthetic */ boolean $shouldPlay;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Media3VideoPlayerKt$MediaVideoPlayer$1$1(InterfaceC4371k interfaceC4371k, boolean z14, Continuation<? super Media3VideoPlayerKt$MediaVideoPlayer$1$1> continuation) {
        super(2, continuation);
        this.$player = interfaceC4371k;
        this.$shouldPlay = z14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Media3VideoPlayerKt$MediaVideoPlayer$1$1(this.$player, this.$shouldPlay, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$player.mo20963b();
        this.$player.mo20980i0(1);
        if (this.$shouldPlay) {
            this.$player.mo21007v();
            this.$player.mo70627f();
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((Media3VideoPlayerKt$MediaVideoPlayer$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}

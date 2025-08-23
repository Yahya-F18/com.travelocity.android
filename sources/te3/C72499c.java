package te3;

import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.InterfaceC4371k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlayerListener.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aR\u0010\r\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u000b0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/media3/exoplayer/k;", "", "payload", "", "playerPlaybackPosition", "", "deleteMessagesAfterDelivery", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "", "onHandleMessageCallback", "b", "(Landroidx/media3/exoplayer/k;Ljava/lang/String;JZLkotlin/jvm/functions/Function1;)V", "one-graph_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: te3.c */
/* loaded from: classes9.dex */
public final class C72499c {
    /* renamed from: b */
    public static final void m226623b(@NotNull InterfaceC4371k interfaceC4371k, @NotNull String payload, long j14, boolean z14, @NotNull final Function1<Object, Unit> onHandleMessageCallback) {
        Intrinsics.checkNotNullParameter(interfaceC4371k, "<this>");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(onHandleMessageCallback, "onHandleMessageCallback");
        interfaceC4371k.mo20576P(new C4347g2.b() { // from class: te3.b
            @Override // androidx.media3.exoplayer.C4347g2.b
            /* renamed from: n */
            public final void mo790n(int i14, Object obj) {
                C72499c.m226624c(onHandleMessageCallback, i14, obj);
            }
        }).m20369n(payload).m20370o(j14).m20368m(z14).m20367l();
    }

    /* renamed from: c */
    public static final void m226624c(Function1 onHandleMessageCallback, int i14, Object obj) {
        Intrinsics.checkNotNullParameter(onHandleMessageCallback, "$onHandleMessageCallback");
        onHandleMessageCallback.invoke(obj);
    }
}

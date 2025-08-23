package ts2;

import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlayerExtensions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a`\u0010\u000f\u001a\u00020\r*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\r0\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/media3/exoplayer/k;", "", "payload", "", "playerPlaybackPosition", "", "messageType", "", "deleteMessagesAfterDelivery", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "", "onHandleMessageCallback", "b", "(Landroidx/media3/exoplayer/k;Ljava/lang/String;JIZLkotlin/jvm/functions/Function1;)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ts2.c */
/* loaded from: classes2.dex */
public final class C74125c {
    /* renamed from: b */
    public static final void m233701b(@NotNull InterfaceC4371k interfaceC4371k, String str, long j14, int i14, boolean z14, @NotNull final Function1<Object, Unit> onHandleMessageCallback) {
        Intrinsics.checkNotNullParameter(interfaceC4371k, "<this>");
        Intrinsics.checkNotNullParameter(onHandleMessageCallback, "onHandleMessageCallback");
        interfaceC4371k.mo20576P(new C4347g2.b() { // from class: ts2.b
            @Override // androidx.media3.exoplayer.C4347g2.b
            /* renamed from: n */
            public final void mo790n(int i15, Object obj) {
                C74125c.m233703d(onHandleMessageCallback, i15, obj);
            }
        }).m20369n(str).m20370o(j14).m20371p(i14).m20368m(z14).m20367l();
    }

    /* renamed from: c */
    public static /* synthetic */ void m233702c(InterfaceC4371k interfaceC4371k, String str, long j14, int i14, boolean z14, Function1 function1, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = null;
        }
        if ((i15 & 4) != 0) {
            i14 = SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES;
        }
        if ((i15 & 8) != 0) {
            z14 = true;
        }
        String str2 = str;
        m233701b(interfaceC4371k, str2, j14, i14, z14, function1);
    }

    /* renamed from: d */
    public static final void m233703d(Function1 function1, int i14, Object obj) {
        function1.invoke(obj);
    }
}

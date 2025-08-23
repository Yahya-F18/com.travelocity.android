package jh0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh0.C27269i;
import jh0.C36627b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vh0.ViewEvent;

/* compiled from: SessionMetricDispatcher.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\ba\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, m122960d2 = {"Ljh0/d;", "", "", "sessionId", "Lfh0/i$c;", "startReason", "", "ntpOffsetAtStartMs", "", "backgroundEventTracking", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lfh0/i$c;JZ)V", "ntpOffsetAtEndMs", "g", "(Ljava/lang/String;J)V", "b", "(Ljava/lang/String;)V", "Lvh0/e;", "viewEvent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lvh0/e;)V", "errorKind", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljh0/b$b;", "missedEventType", "e", "(Ljava/lang/String;Ljh0/b$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: jh0.d */
/* loaded from: classes17.dex */
public interface InterfaceC36629d {
    /* renamed from: a */
    void mo109451a(@NotNull String sessionId, @NotNull ViewEvent viewEvent);

    /* renamed from: b */
    void mo109452b(@NotNull String sessionId);

    /* renamed from: c */
    void mo109453c(@NotNull String sessionId);

    /* renamed from: d */
    void mo109454d(@NotNull String sessionId, String errorKind);

    /* renamed from: e */
    void mo109455e(@NotNull String sessionId, @NotNull C36627b.b missedEventType);

    /* renamed from: f */
    void mo109456f(@NotNull String sessionId, @NotNull C27269i.c startReason, long ntpOffsetAtStartMs, boolean backgroundEventTracking);

    /* renamed from: g */
    void mo109457g(@NotNull String sessionId, long ntpOffsetAtEndMs);
}

package gz2;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealTimeDataSource.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000bR\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R.\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0\u001a0\u00198&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b0\u001a0\u00198&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lgz2/a;", "", "auth", "", "d", "(Ljava/lang/Object;)V", "forceConnect", "()V", "", "subscriptionId", "e", "(Ljava/lang/String;)V", "disconnect", "token", "updateAuthToken", "Law3/i;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Law3/i;", "setMessageFlow", "(Law3/i;)V", "messageFlow", PhoneLaunchActivity.TAG, "setNonMessageFlow", "nonMessageFlow", "Law3/i0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/i0;", "setWebSocketChannelState", "(Law3/i0;)V", "webSocketChannelState", "b", "setWebSocketConnectionState", "webSocketConnectionState", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gz2.a */
/* loaded from: classes2.dex */
public interface InterfaceC31119a {
    @NotNull
    /* renamed from: a */
    InterfaceC5605i0<Pair<VacWebsocketType, String>> mo92794a();

    @NotNull
    /* renamed from: b */
    InterfaceC5605i0<Pair<VacWebsocketType, String>> mo92795b();

    @NotNull
    /* renamed from: c */
    InterfaceC5604i<CPCEEvent> mo92796c();

    /* renamed from: d */
    void mo92797d(@NotNull Object auth);

    void disconnect();

    /* renamed from: e */
    void mo92798e(@NotNull String subscriptionId);

    @NotNull
    /* renamed from: f */
    InterfaceC5604i<CPCEEvent> mo92799f();

    void forceConnect();

    void updateAuthToken(@NotNull String token);
}

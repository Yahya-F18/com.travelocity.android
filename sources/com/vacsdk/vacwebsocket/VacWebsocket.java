package com.vacsdk.vacwebsocket;

import aw3.InterfaceC5595d0;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import com.vacsdk.vacwebsocket.provider.WebSocketProvider;
import com.vacsdk.vacwebsocket.provider.ably.AblyProvider;
import com.vacsdk.vacwebsocket.utils.WebSocketContext;
import com.vacsdk.vacwebsocket.utils.WebsocketProviderName;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacWebsocket.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t0\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u0010J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/VacWebsocket;", "", "Lcom/vacsdk/vacwebsocket/utils/WebSocketContext;", "websocketContext", "<init>", "(Lcom/vacsdk/vacwebsocket/utils/WebSocketContext;)V", "", "auth", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "websocketStatus", "", "connect", "(Ljava/lang/String;Law3/d0;)V", "forceConnect", "()V", "channelName", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "payloadStateFlow", "subscribe", "(Ljava/lang/String;Law3/d0;Law3/d0;)V", "subscriptionId", "unsubscribe", "(Ljava/lang/String;)V", "disconnect", "token", "updateAuthToken", "Lcom/vacsdk/vacwebsocket/provider/WebSocketProvider;", "websocketProvider", "Lcom/vacsdk/vacwebsocket/provider/WebSocketProvider;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class VacWebsocket {
    private WebSocketProvider websocketProvider;

    /* compiled from: VacWebsocket.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebsocketProviderName.values().length];
            try {
                iArr[WebsocketProviderName.ABLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VacWebsocket() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void connect(@NotNull String auth, @NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        WebSocketProvider webSocketProvider = this.websocketProvider;
        if (webSocketProvider == null) {
            Intrinsics.m123828w("websocketProvider");
            webSocketProvider = null;
        }
        webSocketProvider.connect(auth, websocketStatus);
    }

    public final void disconnect() {
        WebSocketProvider webSocketProvider = this.websocketProvider;
        if (webSocketProvider == null) {
            Intrinsics.m123828w("websocketProvider");
            webSocketProvider = null;
        }
        webSocketProvider.disconnect();
    }

    public final void forceConnect() {
        WebSocketProvider webSocketProvider = this.websocketProvider;
        if (webSocketProvider == null) {
            Intrinsics.m123828w("websocketProvider");
            webSocketProvider = null;
        }
        webSocketProvider.forceConnect();
    }

    public final void subscribe(@NotNull String channelName, @NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus, @NotNull InterfaceC5595d0<CPCEEvent> payloadStateFlow) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        Intrinsics.checkNotNullParameter(payloadStateFlow, "payloadStateFlow");
        WebSocketProvider webSocketProvider = this.websocketProvider;
        if (webSocketProvider == null) {
            Intrinsics.m123828w("websocketProvider");
            webSocketProvider = null;
        }
        webSocketProvider.subscribe(channelName, websocketStatus, payloadStateFlow);
    }

    public final void unsubscribe(@NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        WebSocketProvider webSocketProvider = this.websocketProvider;
        if (webSocketProvider == null) {
            Intrinsics.m123828w("websocketProvider");
            webSocketProvider = null;
        }
        webSocketProvider.unsubscribe(subscriptionId);
    }

    public final void updateAuthToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        WebSocketProvider webSocketProvider = this.websocketProvider;
        if (webSocketProvider == null) {
            Intrinsics.m123828w("websocketProvider");
            webSocketProvider = null;
        }
        webSocketProvider.updateAuthToken(token);
    }

    public VacWebsocket(@NotNull WebSocketContext websocketContext) {
        Intrinsics.checkNotNullParameter(websocketContext, "websocketContext");
        if (WhenMappings.$EnumSwitchMapping$0[websocketContext.getWebsocketProviderName().ordinal()] == 1) {
            this.websocketProvider = new AblyProvider(websocketContext.getEnableLibraryLogOutput());
        }
    }

    public /* synthetic */ VacWebsocket(WebSocketContext webSocketContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new WebSocketContext(false, null, 3, null) : webSocketContext);
    }
}

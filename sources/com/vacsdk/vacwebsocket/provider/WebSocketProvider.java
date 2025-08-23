package com.vacsdk.vacwebsocket.provider;

import aw3.InterfaceC5595d0;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebSocketProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00050\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00050\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH&¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/provider/WebSocketProvider;", "", "", "auth", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "websocketStatus", "", "connect", "(Ljava/lang/String;Law3/d0;)V", "forceConnect", "()V", "subscriptionId", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "payloadStateFlow", "subscribe", "(Ljava/lang/String;Law3/d0;Law3/d0;)V", "unsubscribe", "(Ljava/lang/String;)V", "disconnect", "token", "updateAuthToken", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public interface WebSocketProvider {
    void connect(@NotNull String auth, @NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus);

    void disconnect();

    void forceConnect();

    void subscribe(@NotNull String subscriptionId, @NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus, @NotNull InterfaceC5595d0<CPCEEvent> payloadStateFlow);

    void unsubscribe(@NotNull String subscriptionId);

    void updateAuthToken(@NotNull String token);
}

package com.vacsdk.vacwebsocket.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebSocketContext.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/utils/WebSocketContext;", "", "enableLibraryLogOutput", "", "websocketProviderName", "Lcom/vacsdk/vacwebsocket/utils/WebsocketProviderName;", "(ZLcom/vacsdk/vacwebsocket/utils/WebsocketProviderName;)V", "getEnableLibraryLogOutput", "()Z", "getWebsocketProviderName", "()Lcom/vacsdk/vacwebsocket/utils/WebsocketProviderName;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class WebSocketContext {
    private final boolean enableLibraryLogOutput;

    @NotNull
    private final WebsocketProviderName websocketProviderName;

    /* JADX WARN: Multi-variable type inference failed */
    public WebSocketContext() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ WebSocketContext copy$default(WebSocketContext webSocketContext, boolean z14, WebsocketProviderName websocketProviderName, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = webSocketContext.enableLibraryLogOutput;
        }
        if ((i14 & 2) != 0) {
            websocketProviderName = webSocketContext.websocketProviderName;
        }
        return webSocketContext.copy(z14, websocketProviderName);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnableLibraryLogOutput() {
        return this.enableLibraryLogOutput;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final WebsocketProviderName getWebsocketProviderName() {
        return this.websocketProviderName;
    }

    @NotNull
    public final WebSocketContext copy(boolean enableLibraryLogOutput, @NotNull WebsocketProviderName websocketProviderName) {
        Intrinsics.checkNotNullParameter(websocketProviderName, "websocketProviderName");
        return new WebSocketContext(enableLibraryLogOutput, websocketProviderName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebSocketContext)) {
            return false;
        }
        WebSocketContext webSocketContext = (WebSocketContext) other;
        return this.enableLibraryLogOutput == webSocketContext.enableLibraryLogOutput && this.websocketProviderName == webSocketContext.websocketProviderName;
    }

    public final boolean getEnableLibraryLogOutput() {
        return this.enableLibraryLogOutput;
    }

    @NotNull
    public final WebsocketProviderName getWebsocketProviderName() {
        return this.websocketProviderName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z14 = this.enableLibraryLogOutput;
        ?? r04 = z14;
        if (z14) {
            r04 = 1;
        }
        return (r04 * 31) + this.websocketProviderName.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebSocketContext(enableLibraryLogOutput=" + this.enableLibraryLogOutput + ", websocketProviderName=" + this.websocketProviderName + ')';
    }

    public WebSocketContext(boolean z14, @NotNull WebsocketProviderName websocketProviderName) {
        Intrinsics.checkNotNullParameter(websocketProviderName, "websocketProviderName");
        this.enableLibraryLogOutput = z14;
        this.websocketProviderName = websocketProviderName;
    }

    public /* synthetic */ WebSocketContext(boolean z14, WebsocketProviderName websocketProviderName, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? WebsocketProviderName.ABLY : websocketProviderName);
    }
}

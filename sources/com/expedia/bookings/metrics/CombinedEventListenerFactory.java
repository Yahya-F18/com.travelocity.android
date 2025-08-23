package com.expedia.bookings.metrics;

import com.expedia.bookings.utils.networklogging.NetworkCallLoggingEventListenerFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import sg0.C68665a;

/* compiled from: CombinedEventListenerFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/metrics/CombinedEventListenerFactory;", "Lokhttp3/EventListener$Factory;", "Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingEventListenerFactory;", "networkCallLoggingEventListenerFactory", "Lsg0/a$a;", "datadogEventListenerFactory", "<init>", "(Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingEventListenerFactory;Lsg0/a$a;)V", "Lokhttp3/Call;", "call", "Lokhttp3/EventListener;", "create", "(Lokhttp3/Call;)Lokhttp3/EventListener;", "Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingEventListenerFactory;", "Lsg0/a$a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CombinedEventListenerFactory implements EventListener.Factory {
    public static final int $stable = 8;

    @NotNull
    private final C68665a.a datadogEventListenerFactory;

    @NotNull
    private final NetworkCallLoggingEventListenerFactory networkCallLoggingEventListenerFactory;

    public CombinedEventListenerFactory(@NotNull NetworkCallLoggingEventListenerFactory networkCallLoggingEventListenerFactory, @NotNull C68665a.a datadogEventListenerFactory) {
        Intrinsics.checkNotNullParameter(networkCallLoggingEventListenerFactory, "networkCallLoggingEventListenerFactory");
        Intrinsics.checkNotNullParameter(datadogEventListenerFactory, "datadogEventListenerFactory");
        this.networkCallLoggingEventListenerFactory = networkCallLoggingEventListenerFactory;
        this.datadogEventListenerFactory = datadogEventListenerFactory;
    }

    @Override // okhttp3.EventListener.Factory
    @NotNull
    public EventListener create(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        final EventListener eventListenerCreate = this.networkCallLoggingEventListenerFactory.create(call);
        final EventListener eventListenerCreate2 = this.datadogEventListenerFactory.create(call);
        return new EventListener() { // from class: com.expedia.bookings.metrics.CombinedEventListenerFactory.create.1
            @Override // okhttp3.EventListener
            public void callEnd(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.callEnd(call2);
                eventListenerCreate2.callEnd(call2);
            }

            @Override // okhttp3.EventListener
            public void callFailed(Call call2, IOException ioe) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(ioe, "ioe");
                eventListenerCreate.callFailed(call2, ioe);
                eventListenerCreate2.callFailed(call2, ioe);
            }

            @Override // okhttp3.EventListener
            public void callStart(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.callStart(call2);
                eventListenerCreate2.callStart(call2);
            }

            @Override // okhttp3.EventListener
            public void connectEnd(Call call2, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                eventListenerCreate.connectEnd(call2, inetSocketAddress, proxy, protocol);
                eventListenerCreate2.connectEnd(call2, inetSocketAddress, proxy, protocol);
            }

            @Override // okhttp3.EventListener
            public void connectStart(Call call2, InetSocketAddress inetSocketAddress, Proxy proxy) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                eventListenerCreate.connectStart(call2, inetSocketAddress, proxy);
                eventListenerCreate2.connectStart(call2, inetSocketAddress, proxy);
            }

            @Override // okhttp3.EventListener
            public void dnsEnd(Call call2, String domainName, List<? extends InetAddress> inetAddressList) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(domainName, "domainName");
                Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
                eventListenerCreate.dnsEnd(call2, domainName, inetAddressList);
                eventListenerCreate2.dnsEnd(call2, domainName, inetAddressList);
            }

            @Override // okhttp3.EventListener
            public void dnsStart(Call call2, String domainName) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(domainName, "domainName");
                eventListenerCreate.dnsStart(call2, domainName);
                eventListenerCreate2.dnsStart(call2, domainName);
            }

            @Override // okhttp3.EventListener
            public void requestBodyEnd(Call call2, long byteCount) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.requestBodyEnd(call2, byteCount);
                eventListenerCreate2.requestBodyEnd(call2, byteCount);
            }

            @Override // okhttp3.EventListener
            public void requestBodyStart(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.requestBodyStart(call2);
                eventListenerCreate2.requestBodyStart(call2);
            }

            @Override // okhttp3.EventListener
            public void requestHeadersEnd(Call call2, Request request) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(request, "request");
                eventListenerCreate.requestHeadersEnd(call2, request);
                eventListenerCreate2.requestHeadersEnd(call2, request);
            }

            @Override // okhttp3.EventListener
            public void requestHeadersStart(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.requestHeadersStart(call2);
                eventListenerCreate2.requestHeadersStart(call2);
            }

            @Override // okhttp3.EventListener
            public void responseBodyEnd(Call call2, long byteCount) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.responseBodyEnd(call2, byteCount);
                eventListenerCreate2.responseBodyEnd(call2, byteCount);
            }

            @Override // okhttp3.EventListener
            public void responseBodyStart(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.responseBodyStart(call2);
                eventListenerCreate2.responseBodyStart(call2);
            }

            @Override // okhttp3.EventListener
            public void responseHeadersEnd(Call call2, Response response) {
                Intrinsics.checkNotNullParameter(call2, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                eventListenerCreate.responseHeadersEnd(call2, response);
                eventListenerCreate2.responseHeadersEnd(call2, response);
            }

            @Override // okhttp3.EventListener
            public void responseHeadersStart(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.responseHeadersStart(call2);
                eventListenerCreate2.responseHeadersStart(call2);
            }

            @Override // okhttp3.EventListener
            public void secureConnectEnd(Call call2, Handshake handshake) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.secureConnectEnd(call2, handshake);
                eventListenerCreate2.secureConnectEnd(call2, handshake);
            }

            @Override // okhttp3.EventListener
            public void secureConnectStart(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "call");
                eventListenerCreate.secureConnectStart(call2);
                eventListenerCreate2.secureConnectStart(call2);
            }
        };
    }
}

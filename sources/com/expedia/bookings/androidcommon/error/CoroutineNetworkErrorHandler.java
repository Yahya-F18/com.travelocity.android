package com.expedia.bookings.androidcommon.error;

import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.services.NonFatalLogger;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLProtocolException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84091l0;

/* compiled from: CoroutineNetworkErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0018\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "Lxv3/l0;", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "<init>", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", Element.JSON_PROPERTY_KEY, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CoroutineNetworkErrorHandler implements InterfaceC84091l0 {
    public static final int $stable = 8;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    public CoroutineNetworkErrorHandler(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        this.nonFatalLogger = nonFatalLogger;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC84091l0.a.m264645a(this, r14, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) InterfaceC84091l0.a.m264646b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public CoroutineContext.Key<?> getKey() {
        return InterfaceC84091l0.INSTANCE;
    }

    @Override // xv3.InterfaceC84091l0
    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (!(exception instanceof UnknownHostException) && !(exception instanceof ConnectException) && !(exception instanceof SocketTimeoutException) && !(exception instanceof SSLHandshakeException) && !(exception instanceof StreamResetException) && !(exception instanceof SSLProtocolException) && !(exception instanceof ApolloNetworkException) && !(exception instanceof IOException) && !(exception instanceof IllegalStateException)) {
            throw exception;
        }
        this.nonFatalLogger.logException(exception);
        Log.m40556e("CoroutineNetworkErrorHandler", "e:" + exception);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return InterfaceC84091l0.a.m264647c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return InterfaceC84091l0.a.m264648d(this, coroutineContext);
    }
}

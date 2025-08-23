package com.expedia.bookings.utils;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: RedirectionUrlResolver.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JN\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H¦@¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/utils/IRedirectionUrlResolver;", "", "", "url", "Lxv3/o0;", "scope", "", "shouldInterceptRedirectedURL", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "finalUrl", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "resolveAsync", "(Ljava/lang/String;Lxv3/o0;ZLkotlin/jvm/functions/Function1;)V", "", "connectionTimeOutSeconds", "Ljava/net/HttpURLConnection;", "connection", "resolveRedirects", "(Ljava/lang/String;ILjava/net/HttpURLConnection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveRedirectsUpto200Responsecode", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IRedirectionUrlResolver {

    /* compiled from: RedirectionUrlResolver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void resolveAsync$default(IRedirectionUrlResolver iRedirectionUrlResolver, String str, InterfaceC84103o0 interfaceC84103o0, boolean z14, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveAsync");
            }
            if ((i14 & 4) != 0) {
                z14 = true;
            }
            iRedirectionUrlResolver.resolveAsync(str, interfaceC84103o0, z14, function1);
        }

        public static /* synthetic */ Object resolveRedirects$default(IRedirectionUrlResolver iRedirectionUrlResolver, String str, int i14, HttpURLConnection httpURLConnection, Continuation continuation, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveRedirects");
            }
            if ((i15 & 2) != 0) {
                i14 = 10;
            }
            if ((i15 & 4) != 0) {
                httpURLConnection = null;
            }
            return iRedirectionUrlResolver.resolveRedirects(str, i14, httpURLConnection, continuation);
        }

        public static /* synthetic */ Object resolveRedirectsUpto200Responsecode$default(IRedirectionUrlResolver iRedirectionUrlResolver, String str, int i14, Continuation continuation, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveRedirectsUpto200Responsecode");
            }
            if ((i15 & 2) != 0) {
                i14 = 10;
            }
            return iRedirectionUrlResolver.resolveRedirectsUpto200Responsecode(str, i14, continuation);
        }
    }

    void resolveAsync(@NotNull String url, @NotNull InterfaceC84103o0 scope, boolean shouldInterceptRedirectedURL, @NotNull Function1<? super String, Unit> listener);

    Object resolveRedirects(@NotNull String str, int i14, HttpURLConnection httpURLConnection, @NotNull Continuation<? super String> continuation);

    Object resolveRedirectsUpto200Responsecode(@NotNull String str, int i14, @NotNull Continuation<? super String> continuation);
}

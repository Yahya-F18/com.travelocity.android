package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class UserAgentInterceptor implements Interceptor {

    @NotNull
    private final UserAgentStringProvider userAgentStringProvider;

    public UserAgentInterceptor(@NotNull UserAgentStringProvider userAgentStringProvider) {
        this.userAgentStringProvider = userAgentStringProvider;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader("User-Agent", this.userAgentStringProvider.userAgentString());
        return chain.proceed(builderNewBuilder.build());
    }
}

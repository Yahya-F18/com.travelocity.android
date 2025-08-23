package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import com.qualtrics.digital.RequestInterceptor;
import com.quantummetric.instrument.internal.C20008dt;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSource;

/* renamed from: com.quantummetric.instrument.internal.ct */
/* loaded from: classes11.dex */
public final class C19980ct implements Interceptor {
    /* renamed from: a */
    private static Buffer m56717a(Response response, boolean z14) {
        if (response.body() == null || z14) {
            return null;
        }
        try {
            BufferedSource source = response.body().getSource();
            source.request(2147483647L);
            return source.getBufferField().clone();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        boolean z14;
        Object objM57081a;
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (C20008dt.m57088b(responseProceed.headers().toMultimap().get(RequestInterceptor.CONTENT_TYPE))) {
            objM57081a = C20008dt.m57081a(C20008dt.b.f67685c);
            z14 = true;
        } else {
            z14 = false;
            objM57081a = responseProceed;
        }
        if (C19985cy.m56806a().m56816b()) {
            try {
                if (C19985cy.m56806a().m56822h().m57102a(request.url().getUrl(), true)) {
                    C20008dt.m57083a(C20008dt.m57080a(request.url().getUrl(), request.method(), responseProceed.receivedResponseAtMillis() - responseProceed.sentRequestAtMillis(), responseProceed.sentRequestAtMillis(), responseProceed.code(), request, objM57081a, m56717a(responseProceed, z14), request.headers().toMultimap(), responseProceed.headers().toMultimap()));
                }
            } catch (Exception unused) {
            }
        }
        return responseProceed;
    }
}

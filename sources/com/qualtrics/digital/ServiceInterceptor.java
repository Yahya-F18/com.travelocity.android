package com.qualtrics.digital;

import android.util.Log;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class ServiceInterceptor implements Interceptor {
    private static final int ALLOWED_RETRY_ATTEMPTS = 2;
    private String mAppName;

    public ServiceInterceptor(String str) {
        this.mAppName = str;
    }

    private String stacktraceToString(Throwable th4) {
        StringWriter stringWriter = new StringWriter();
        th4.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        try {
            Request requestBuild = chain.request().newBuilder().addHeader("Referer", this.mAppName).build();
            Response responseProceed = chain.proceed(requestBuild);
            int i14 = 0;
            while (i14 < 2 && !responseProceed.isSuccessful()) {
                i14++;
                responseProceed.close();
                responseProceed = chain.proceed(requestBuild);
            }
            if (responseProceed.isSuccessful()) {
                return responseProceed;
            }
            throw new IOException(String.format(Locale.US, "Invalid response received from requested url: %s. ResponseBody: %s, ResponseCode:%d", requestBuild.url(), responseProceed.body(), Integer.valueOf(responseProceed.code())));
        } catch (Throwable th4) {
            logCrash(th4);
            throw th4;
        }
    }

    public void logCrash(Throwable th4) {
        try {
            QualtricsLog.logError(th4.getMessage() + "\\n" + stacktraceToString(th4));
        } catch (Exception unused) {
            Log.e("Qualtrics", "Unknown Error from okhttp");
        }
    }
}

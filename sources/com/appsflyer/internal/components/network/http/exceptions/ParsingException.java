package com.appsflyer.internal.components.network.http.exceptions;

import androidx.annotation.NonNull;
import com.appsflyer.internal.AFd1aSDK;
import java.io.IOException;

/* loaded from: classes12.dex */
public class ParsingException extends IOException {

    @NonNull
    private final AFd1aSDK<String> getMonetizationNetwork;

    public ParsingException(String str, Throwable th4, @NonNull AFd1aSDK<String> aFd1aSDK) {
        super(str, th4);
        this.getMonetizationNetwork = aFd1aSDK;
    }

    @NonNull
    public AFd1aSDK<String> getRawResponse() {
        return this.getMonetizationNetwork;
    }
}

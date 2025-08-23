package com.expedia.cars.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/utils/NetworkExceptions;", "", "<init>", "()V", "APOLLO_NO_NETWORK_EXCEPTION", "", "APOLLO_NO_NETWORK_HTTP_EXCEPTION", "UNKNOWN_HOST_EXCEPTION", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NetworkExceptions {
    public static final int $stable = 0;

    @NotNull
    public static final String APOLLO_NO_NETWORK_EXCEPTION = "ApolloNetworkException";

    @NotNull
    public static final String APOLLO_NO_NETWORK_HTTP_EXCEPTION = "ApolloHttpException";

    @NotNull
    public static final NetworkExceptions INSTANCE = new NetworkExceptions();

    @NotNull
    public static final String UNKNOWN_HOST_EXCEPTION = "UnknownHostException";

    private NetworkExceptions() {
    }
}

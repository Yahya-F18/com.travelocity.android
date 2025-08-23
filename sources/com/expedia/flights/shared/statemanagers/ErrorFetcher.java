package com.expedia.flights.shared.statemanagers;

import java.util.Map;
import kotlin.Metadata;
import p415lq.ErrorMessaging;

/* compiled from: ErrorFetcher.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;", "", "Llq/f1;", "getErrorData", "()Llq/f1;", "", "", "getExtensionData", "()Ljava/util/Map;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ErrorFetcher {
    ErrorMessaging getErrorData();

    Map<String, Object> getExtensionData();
}

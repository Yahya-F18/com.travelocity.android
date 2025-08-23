package com.expedia.flights.shared.statemanagers;

import com.expedia.flights.shared.Screen;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import p415lq.ErrorMessaging;

/* compiled from: ResultsErrorHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\rJ[\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u000fH&¢\u0006\u0004\b\f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;", "", "", "resetResultsErrorRetryCount", "()V", "Lcom/expedia/flights/shared/Screen;", "screen", "Llq/f1;", "errorMessaging", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "setErrorData", "(Lcom/expedia/flights/shared/Screen;Llq/f1;Ljava/util/Map;)V", "cachedErrorMessaging", "Lkotlin/Pair;", "errorToolbarData", "(Lcom/expedia/flights/shared/Screen;Llq/f1;Llq/f1;Ljava/util/Map;Lkotlin/Pair;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ResultsErrorHandler {
    void resetResultsErrorRetryCount();

    void setErrorData(@NotNull Screen screen, ErrorMessaging errorMessaging, Map<String, ? extends Object> extensions);

    void setErrorData(@NotNull Screen screen, ErrorMessaging errorMessaging, ErrorMessaging cachedErrorMessaging, Map<String, ? extends Object> extensions, Pair<String, String> errorToolbarData);
}

package com.expedia.bookings.services.graphql;

import com.expedia.cars.utils.ReqResponseLog;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import ma.C46469e;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQlResponseLogger.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J?\u0010\u000b\u001a\u00020\n2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/GraphQlResponseLogger;", "", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "Lna/f;", "headers", "", "", "additionalData", "", "logResponseEvent", "(Lma/e;Ljava/util/List;Ljava/util/Map;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GraphQlResponseLogger {
    void logResponseEvent(@NotNull C46469e<?> response, @NotNull List<HttpHeader> headers, Map<String, String> additionalData);
}

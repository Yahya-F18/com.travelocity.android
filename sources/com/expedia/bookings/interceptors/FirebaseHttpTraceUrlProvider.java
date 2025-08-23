package com.expedia.bookings.interceptors;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import ma.C46467d;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirebaseHttpTraceUrlProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/FirebaseHttpTraceUrlProvider;", "", "Lma/d;", ReqResponseLog.KEY_REQUEST, "", "url", "(Lma/d;)Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FirebaseHttpTraceUrlProvider {
    @NotNull
    String url(@NotNull C46467d<?> request);
}

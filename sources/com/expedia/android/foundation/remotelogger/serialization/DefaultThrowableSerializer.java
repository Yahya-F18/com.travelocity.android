package com.expedia.android.foundation.remotelogger.serialization;

import com.expedia.android.foundation.remotelogger.serialization.model.ThrowableSerializer;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DefaultThrowableSerializer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/serialization/DefaultThrowableSerializer;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;", "()V", "getStackTrace", "", "throwable", "", "serialize", "Lorg/json/JSONObject;", "t", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultThrowableSerializer implements ThrowableSerializer {
    private final String getStackTrace(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringWriter.toString()");
        return string;
    }

    @Override // com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer
    @NotNull
    public JSONObject serialize(@NotNull Throwable t14) throws JSONException {
        Intrinsics.checkNotNullParameter(t14, "t");
        String stackTrace = getStackTrace(t14);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(GrowthMobileProviderImpl.MESSAGE, t14.getMessage());
        jSONObject.put("stacktrace", stackTrace);
        return jSONObject;
    }
}

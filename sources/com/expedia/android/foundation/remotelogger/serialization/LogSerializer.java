package com.expedia.android.foundation.remotelogger.serialization;

import com.expedia.android.foundation.remotelogger.internal.model.CompositeProperties;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.android.foundation.remotelogger.model.Properties;
import com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer;
import com.expedia.android.foundation.remotelogger.serialization.model.LogPropertiesSerializer;
import com.expedia.android.foundation.remotelogger.serialization.model.ThrowableSerializer;
import com.google.gson.C19424b;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.InterfaceC19423a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kw3.C42335b;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LogSerializer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/serialization/LogSerializer;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/JsonSerializer;", "Lcom/expedia/android/foundation/remotelogger/model/Log;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;", "logPropertiesSerializer", "Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;", "throwableSerializer", "<init>", "(Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;)V", "t", "Lorg/json/JSONObject;", "serialize", "(Lcom/expedia/android/foundation/remotelogger/model/Log;)Lorg/json/JSONObject;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;", "Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;", "Lcom/google/gson/e;", "gson", "Lcom/google/gson/e;", "Companion", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LogSerializer implements JsonSerializer<Log> {
    public static final int SCHEMA_VERSION = 1;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final LogPropertiesSerializer logPropertiesSerializer;

    @NotNull
    private final ThrowableSerializer throwableSerializer;

    public LogSerializer(@NotNull LogPropertiesSerializer logPropertiesSerializer, @NotNull ThrowableSerializer throwableSerializer) {
        Intrinsics.checkNotNullParameter(logPropertiesSerializer, "logPropertiesSerializer");
        Intrinsics.checkNotNullParameter(throwableSerializer, "throwableSerializer");
        this.logPropertiesSerializer = logPropertiesSerializer;
        this.throwableSerializer = throwableSerializer;
        C19427e c19427eM53935c = new C19428f().m53933a(new InterfaceC19423a() { // from class: com.expedia.android.foundation.remotelogger.serialization.LogSerializer$gson$1
            @Override // com.google.gson.InterfaceC19423a
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }

            @Override // com.google.gson.InterfaceC19423a
            public boolean shouldSkipField(C19424b f14) {
                if (Intrinsics.m123810e(f14 == null ? null : f14.m53885b(), Log.class)) {
                    return Intrinsics.m123810e(f14.m53884a(), C42335b.class) || Intrinsics.m123810e(f14.m53884a(), Properties.class) || f14.m53884a().isAssignableFrom(Throwable.class);
                }
                return false;
            }
        }).m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "GsonBuilder()\n        .a…     })\n        .create()");
        this.gson = c19427eM53935c;
    }

    @Override // com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer
    @NotNull
    public JSONObject serialize(@NotNull Log t14) throws JSONException {
        Intrinsics.checkNotNullParameter(t14, "t");
        JSONObject jSONObject = new JSONObject(this.gson.m53917x(t14));
        jSONObject.put("schemaVersion", 1);
        jSONObject.put("timestamp", t14.getTimestamp().toString());
        if (t14.getProperties() instanceof CompositeProperties) {
            CompositeProperties compositeProperties = (CompositeProperties) t14.getProperties();
            Properties log = compositeProperties.getLog();
            JSONObject jSONObjectSerialize = log == null ? null : this.logPropertiesSerializer.serialize(log);
            JSONObject global = compositeProperties.getGlobal();
            if (global != null) {
                if (jSONObjectSerialize == null) {
                    jSONObjectSerialize = new JSONObject();
                }
                jSONObjectSerialize.put("global", global);
            }
            if (jSONObjectSerialize != null) {
                jSONObject.put("properties", jSONObjectSerialize);
            }
        }
        Throwable throwable = t14.getThrowable();
        if (throwable == null) {
            return jSONObject;
        }
        jSONObject.put("error", this.throwableSerializer.serialize(throwable));
        return jSONObject;
    }
}

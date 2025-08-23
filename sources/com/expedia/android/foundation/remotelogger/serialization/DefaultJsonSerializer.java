package com.expedia.android.foundation.remotelogger.serialization;

import com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer;
import com.google.gson.C19427e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: DefaultJsonSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/serialization/DefaultJsonSerializer;", "T", "Lcom/expedia/android/foundation/remotelogger/serialization/model/JsonSerializer;", "<init>", "()V", "t", "Lorg/json/JSONObject;", "serialize", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "Lcom/google/gson/e;", "gson", "Lcom/google/gson/e;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class DefaultJsonSerializer<T> implements JsonSerializer<T> {

    @NotNull
    private final C19427e gson = new C19427e();

    @Override // com.expedia.android.foundation.remotelogger.serialization.model.JsonSerializer
    @NotNull
    public JSONObject serialize(T t14) {
        return new JSONObject(this.gson.m53917x(t14));
    }
}

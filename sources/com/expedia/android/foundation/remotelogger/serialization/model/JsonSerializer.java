package com.expedia.android.foundation.remotelogger.serialization.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: JsonSerializer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/serialization/model/JsonSerializer;", "T", "", "serialize", "Lorg/json/JSONObject;", "t", "(Ljava/lang/Object;)Lorg/json/JSONObject;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface JsonSerializer<T> {
    @NotNull
    JSONObject serialize(T t14);
}

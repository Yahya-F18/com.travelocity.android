package com.expedia.android.foundation.remotelogger.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: JsonProperties.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/JsonProperties;", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "jsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "getJsonObject", "()Lorg/json/JSONObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class JsonProperties implements Properties {

    @NotNull
    private final JSONObject jsonObject;

    public JsonProperties(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.jsonObject = jsonObject;
    }

    public static /* synthetic */ JsonProperties copy$default(JsonProperties jsonProperties, JSONObject jSONObject, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            jSONObject = jsonProperties.jsonObject;
        }
        return jsonProperties.copy(jSONObject);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final JsonProperties copy(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new JsonProperties(jsonObject);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof JsonProperties) && Intrinsics.m123810e(this.jsonObject, ((JsonProperties) other).jsonObject);
    }

    @NotNull
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public int hashCode() {
        return this.jsonObject.hashCode();
    }

    @NotNull
    public String toString() {
        return "JsonProperties(jsonObject=" + this.jsonObject + ')';
    }
}

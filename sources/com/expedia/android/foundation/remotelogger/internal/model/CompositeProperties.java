package com.expedia.android.foundation.remotelogger.internal.model;

import com.expedia.android.foundation.remotelogger.model.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: CompositeProperties.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/model/CompositeProperties;", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "global", "Lorg/json/JSONObject;", "log", "(Lorg/json/JSONObject;Lcom/expedia/android/foundation/remotelogger/model/Properties;)V", "getGlobal", "()Lorg/json/JSONObject;", "getLog", "()Lcom/expedia/android/foundation/remotelogger/model/Properties;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CompositeProperties implements Properties {
    private final JSONObject global;
    private final Properties log;

    public CompositeProperties(JSONObject jSONObject, Properties properties) {
        this.global = jSONObject;
        this.log = properties;
    }

    public static /* synthetic */ CompositeProperties copy$default(CompositeProperties compositeProperties, JSONObject jSONObject, Properties properties, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            jSONObject = compositeProperties.global;
        }
        if ((i14 & 2) != 0) {
            properties = compositeProperties.log;
        }
        return compositeProperties.copy(jSONObject, properties);
    }

    /* renamed from: component1, reason: from getter */
    public final JSONObject getGlobal() {
        return this.global;
    }

    /* renamed from: component2, reason: from getter */
    public final Properties getLog() {
        return this.log;
    }

    @NotNull
    public final CompositeProperties copy(JSONObject global, Properties log) {
        return new CompositeProperties(global, log);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeProperties)) {
            return false;
        }
        CompositeProperties compositeProperties = (CompositeProperties) other;
        return Intrinsics.m123810e(this.global, compositeProperties.global) && Intrinsics.m123810e(this.log, compositeProperties.log);
    }

    public final JSONObject getGlobal() {
        return this.global;
    }

    public final Properties getLog() {
        return this.log;
    }

    public int hashCode() {
        JSONObject jSONObject = this.global;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        Properties properties = this.log;
        return iHashCode + (properties != null ? properties.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CompositeProperties(global=" + this.global + ", log=" + this.log + ')';
    }
}

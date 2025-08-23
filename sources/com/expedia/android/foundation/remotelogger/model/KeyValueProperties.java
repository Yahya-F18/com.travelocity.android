package com.expedia.android.foundation.remotelogger.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyValueProperties.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00040\u0003HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/KeyValueProperties;", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "keyValues", "", "Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "", "(Ljava/util/List;)V", "getKeyValues", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class KeyValueProperties implements Properties {

    @NotNull
    private final List<KeyValue<? extends Object>> keyValues;

    /* JADX WARN: Multi-variable type inference failed */
    public KeyValueProperties(@NotNull List<? extends KeyValue<? extends Object>> keyValues) {
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        this.keyValues = keyValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyValueProperties copy$default(KeyValueProperties keyValueProperties, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = keyValueProperties.keyValues;
        }
        return keyValueProperties.copy(list);
    }

    @NotNull
    public final List<KeyValue<? extends Object>> component1() {
        return this.keyValues;
    }

    @NotNull
    public final KeyValueProperties copy(@NotNull List<? extends KeyValue<? extends Object>> keyValues) {
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        return new KeyValueProperties(keyValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KeyValueProperties) && Intrinsics.m123810e(this.keyValues, ((KeyValueProperties) other).keyValues);
    }

    @NotNull
    public final List<KeyValue<? extends Object>> getKeyValues() {
        return this.keyValues;
    }

    public int hashCode() {
        return this.keyValues.hashCode();
    }

    @NotNull
    public String toString() {
        return "KeyValueProperties(keyValues=" + this.keyValues + ')';
    }
}

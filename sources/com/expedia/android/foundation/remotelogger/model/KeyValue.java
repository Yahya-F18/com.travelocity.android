package com.expedia.android.foundation.remotelogger.model;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyValueProperties.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "T", "", Element.JSON_PROPERTY_KEY, "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "equals", "", "other", "hashCode", "", "toString", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class KeyValue<T> {

    @NotNull
    private final String key;
    private final T value;

    public KeyValue(@NotNull String key, T t14) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.value = t14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyValue copy$default(KeyValue keyValue, String str, Object obj, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            str = keyValue.key;
        }
        if ((i14 & 2) != 0) {
            obj = keyValue.value;
        }
        return keyValue.copy(str, obj);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final T component2() {
        return this.value;
    }

    @NotNull
    public final KeyValue<T> copy(@NotNull String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new KeyValue<>(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyValue)) {
            return false;
        }
        KeyValue keyValue = (KeyValue) other;
        return Intrinsics.m123810e(this.key, keyValue.key) && Intrinsics.m123810e(this.value, keyValue.value);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final T getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        T t14 = this.value;
        return iHashCode + (t14 == null ? 0 : t14.hashCode());
    }

    @NotNull
    public String toString() {
        return "KeyValue(key=" + this.key + ", value=" + this.value + ')';
    }
}

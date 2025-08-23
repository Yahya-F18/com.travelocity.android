package com.expedia.bookings.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InvokeStatus.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B)\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0002\"\u0004\b\u0001\u0010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00100\u0012H\u0016J\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005HÆ\u0003J8\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/utils/InvokeSuccess;", "T", "Lcom/expedia/bookings/utils/InvokeStatus;", "data", "extensionsMap", "", "", "", "<init>", "(Ljava/lang/Object;Ljava/util/Map;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getExtensionsMap", "()Ljava/util/Map;", "mapping", "R", "mapper", "Lkotlin/Function1;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/Map;)Lcom/expedia/bookings/utils/InvokeSuccess;", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class InvokeSuccess<T> extends InvokeStatus<T> {
    public static final int $stable = 8;
    private final T data;
    private final Map<String, Object> extensionsMap;

    public InvokeSuccess(T t14, Map<String, ? extends Object> map) {
        super(null);
        this.data = t14;
        this.extensionsMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvokeSuccess copy$default(InvokeSuccess invokeSuccess, Object obj, Map map, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = invokeSuccess.data;
        }
        if ((i14 & 2) != 0) {
            map = invokeSuccess.extensionsMap;
        }
        return invokeSuccess.copy(obj, map);
    }

    public final T component1() {
        return this.data;
    }

    public final Map<String, Object> component2() {
        return this.extensionsMap;
    }

    @NotNull
    public final InvokeSuccess<T> copy(T data, Map<String, ? extends Object> extensionsMap) {
        return new InvokeSuccess<>(data, extensionsMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvokeSuccess)) {
            return false;
        }
        InvokeSuccess invokeSuccess = (InvokeSuccess) other;
        return Intrinsics.m123810e(this.data, invokeSuccess.data) && Intrinsics.m123810e(this.extensionsMap, invokeSuccess.extensionsMap);
    }

    public final T getData() {
        return this.data;
    }

    public final Map<String, Object> getExtensionsMap() {
        return this.extensionsMap;
    }

    public int hashCode() {
        T t14 = this.data;
        int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
        Map<String, Object> map = this.extensionsMap;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.utils.InvokeStatus
    @NotNull
    public <R> InvokeStatus<R> mapping(@NotNull Function1<? super T, ? extends R> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new InvokeSuccess(mapper.invoke(this.data), null, 2, 0 == true ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "InvokeSuccess(data=" + this.data + ", extensionsMap=" + this.extensionsMap + ")";
    }

    public /* synthetic */ InvokeSuccess(Object obj, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i14 & 2) != 0 ? null : map);
    }
}

package com.expedia.cars.data;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerResponse.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0003JJ\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/data/ServerResponse;", "T", "", "data", "extensionsMap", "", "", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Object;Ljava/util/Map;Ljava/lang/Exception;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getExtensionsMap", "()Ljava/util/Map;", "getError", "()Ljava/lang/Exception;", "component1", "component2", "component3", "copy", "(Ljava/lang/Object;Ljava/util/Map;Ljava/lang/Exception;)Lcom/expedia/cars/data/ServerResponse;", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ServerResponse<T> {
    public static final int $stable = 8;
    private final T data;
    private final Exception error;
    private final Map<String, Object> extensionsMap;

    public ServerResponse(T t14, Map<String, ? extends Object> map, Exception exc) {
        this.data = t14;
        this.extensionsMap = map;
        this.error = exc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServerResponse copy$default(ServerResponse serverResponse, Object obj, Map map, Exception exc, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = serverResponse.data;
        }
        if ((i14 & 2) != 0) {
            map = serverResponse.extensionsMap;
        }
        if ((i14 & 4) != 0) {
            exc = serverResponse.error;
        }
        return serverResponse.copy(obj, map, exc);
    }

    public final T component1() {
        return this.data;
    }

    public final Map<String, Object> component2() {
        return this.extensionsMap;
    }

    /* renamed from: component3, reason: from getter */
    public final Exception getError() {
        return this.error;
    }

    @NotNull
    public final ServerResponse<T> copy(T data, Map<String, ? extends Object> extensionsMap, Exception error) {
        return new ServerResponse<>(data, extensionsMap, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerResponse)) {
            return false;
        }
        ServerResponse serverResponse = (ServerResponse) other;
        return Intrinsics.m123810e(this.data, serverResponse.data) && Intrinsics.m123810e(this.extensionsMap, serverResponse.extensionsMap) && Intrinsics.m123810e(this.error, serverResponse.error);
    }

    public final T getData() {
        return this.data;
    }

    public final Exception getError() {
        return this.error;
    }

    public final Map<String, Object> getExtensionsMap() {
        return this.extensionsMap;
    }

    public int hashCode() {
        T t14 = this.data;
        int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
        Map<String, Object> map = this.extensionsMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Exception exc = this.error;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ServerResponse(data=" + this.data + ", extensionsMap=" + this.extensionsMap + ", error=" + this.error + ")";
    }

    public /* synthetic */ ServerResponse(Object obj, Map map, Exception exc, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, map, (i14 & 4) != 0 ? null : exc);
    }
}

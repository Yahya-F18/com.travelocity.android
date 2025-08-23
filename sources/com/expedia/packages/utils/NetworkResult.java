package com.expedia.packages.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: NetworkCallUtil.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ@\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/utils/NetworkResult;", "T", "", "Luz2/d;", "data", "", "", "extensionsMap", "<init>", "(Luz2/d;Ljava/util/Map;)V", "component1", "()Luz2/d;", "component2", "()Ljava/util/Map;", "copy", "(Luz2/d;Ljava/util/Map;)Lcom/expedia/packages/utils/NetworkResult;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", "getData", "Ljava/util/Map;", "getExtensionsMap", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class NetworkResult<T> {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC76863d<T> data;
    private final Map<String, Object> extensionsMap;

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkResult(@NotNull AbstractC76863d<? extends T> data, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.extensionsMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkResult copy$default(NetworkResult networkResult, AbstractC76863d abstractC76863d, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC76863d = networkResult.data;
        }
        if ((i14 & 2) != 0) {
            map = networkResult.extensionsMap;
        }
        return networkResult.copy(abstractC76863d, map);
    }

    @NotNull
    public final AbstractC76863d<T> component1() {
        return this.data;
    }

    public final Map<String, Object> component2() {
        return this.extensionsMap;
    }

    @NotNull
    public final NetworkResult<T> copy(@NotNull AbstractC76863d<? extends T> data, Map<String, ? extends Object> extensionsMap) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new NetworkResult<>(data, extensionsMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkResult)) {
            return false;
        }
        NetworkResult networkResult = (NetworkResult) other;
        return Intrinsics.m123810e(this.data, networkResult.data) && Intrinsics.m123810e(this.extensionsMap, networkResult.extensionsMap);
    }

    @NotNull
    public final AbstractC76863d<T> getData() {
        return this.data;
    }

    public final Map<String, Object> getExtensionsMap() {
        return this.extensionsMap;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        Map<String, Object> map = this.extensionsMap;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public String toString() {
        return "NetworkResult(data=" + this.data + ", extensionsMap=" + this.extensionsMap + ")";
    }

    public /* synthetic */ NetworkResult(AbstractC76863d abstractC76863d, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC76863d, (i14 & 2) != 0 ? null : map);
    }
}

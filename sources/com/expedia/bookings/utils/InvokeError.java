package com.expedia.bookings.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InvokeStatus.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0001\"\u0004\b\u0000\u0010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00100\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/utils/InvokeError;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "throwable", "", "extensionsMap", "", "", "", "<init>", "(Ljava/lang/Throwable;Ljava/util/Map;)V", "getThrowable", "()Ljava/lang/Throwable;", "getExtensionsMap", "()Ljava/util/Map;", "mapping", "R", "mapper", "Lkotlin/Function1;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class InvokeError extends InvokeStatus {
    public static final int $stable = 8;
    private final Map<String, Object> extensionsMap;

    @NotNull
    private final Throwable throwable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvokeError(@NotNull Throwable throwable, Map<String, ? extends Object> map) {
        super(null);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.throwable = throwable;
        this.extensionsMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvokeError copy$default(InvokeError invokeError, Throwable th4, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            th4 = invokeError.throwable;
        }
        if ((i14 & 2) != 0) {
            map = invokeError.extensionsMap;
        }
        return invokeError.copy(th4, map);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final Map<String, Object> component2() {
        return this.extensionsMap;
    }

    @NotNull
    public final InvokeError copy(@NotNull Throwable throwable, Map<String, ? extends Object> extensionsMap) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return new InvokeError(throwable, extensionsMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvokeError)) {
            return false;
        }
        InvokeError invokeError = (InvokeError) other;
        return Intrinsics.m123810e(this.throwable, invokeError.throwable) && Intrinsics.m123810e(this.extensionsMap, invokeError.extensionsMap);
    }

    public final Map<String, Object> getExtensionsMap() {
        return this.extensionsMap;
    }

    @NotNull
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        int iHashCode = this.throwable.hashCode() * 31;
        Map<String, Object> map = this.extensionsMap;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    @Override // com.expedia.bookings.utils.InvokeStatus
    @NotNull
    public <R> InvokeStatus<R> mapping(@NotNull Function1<?, ? extends R> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new InvokeError(this.throwable, this.extensionsMap);
    }

    @NotNull
    public String toString() {
        return "InvokeError(throwable=" + this.throwable + ", extensionsMap=" + this.extensionsMap + ")";
    }

    public /* synthetic */ InvokeError(Throwable th4, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(th4, (i14 & 2) != 0 ? null : map);
    }
}

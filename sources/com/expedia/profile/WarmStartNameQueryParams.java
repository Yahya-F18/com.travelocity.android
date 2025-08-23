package com.expedia.profile;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.t52;
import org.jetbrains.annotations.NotNull;

/* compiled from: WarmStartNameRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lcom/expedia/profile/WarmStartNameQueryParams;", "", "Lmd0/t52;", "strategyType", "", "expUserId", "Lma/w0;", "viewId", "<init>", "(Lmd0/t52;Ljava/lang/String;Lma/w0;)V", "component1", "()Lmd0/t52;", "component2", "()Ljava/lang/String;", "component3", "()Lma/w0;", "copy", "(Lmd0/t52;Ljava/lang/String;Lma/w0;)Lcom/expedia/profile/WarmStartNameQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/t52;", "getStrategyType", "Ljava/lang/String;", "getExpUserId", "Lma/w0;", "getViewId", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class WarmStartNameQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final String expUserId;

    @NotNull
    private final t52 strategyType;

    @NotNull
    private final AbstractC46506w0<String> viewId;

    public WarmStartNameQueryParams(@NotNull t52 strategyType, @NotNull String expUserId, @NotNull AbstractC46506w0<String> viewId) {
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        this.strategyType = strategyType;
        this.expUserId = expUserId;
        this.viewId = viewId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WarmStartNameQueryParams copy$default(WarmStartNameQueryParams warmStartNameQueryParams, t52 t52Var, String str, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            t52Var = warmStartNameQueryParams.strategyType;
        }
        if ((i14 & 2) != 0) {
            str = warmStartNameQueryParams.expUserId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = warmStartNameQueryParams.viewId;
        }
        return warmStartNameQueryParams.copy(t52Var, str, abstractC46506w0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final t52 getStrategyType() {
        return this.strategyType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    public final AbstractC46506w0<String> component3() {
        return this.viewId;
    }

    @NotNull
    public final WarmStartNameQueryParams copy(@NotNull t52 strategyType, @NotNull String expUserId, @NotNull AbstractC46506w0<String> viewId) {
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        return new WarmStartNameQueryParams(strategyType, expUserId, viewId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WarmStartNameQueryParams)) {
            return false;
        }
        WarmStartNameQueryParams warmStartNameQueryParams = (WarmStartNameQueryParams) other;
        return this.strategyType == warmStartNameQueryParams.strategyType && Intrinsics.m123810e(this.expUserId, warmStartNameQueryParams.expUserId) && Intrinsics.m123810e(this.viewId, warmStartNameQueryParams.viewId);
    }

    @NotNull
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    public final t52 getStrategyType() {
        return this.strategyType;
    }

    @NotNull
    public final AbstractC46506w0<String> getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        return (((this.strategyType.hashCode() * 31) + this.expUserId.hashCode()) * 31) + this.viewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "WarmStartNameQueryParams(strategyType=" + this.strategyType + ", expUserId=" + this.expUserId + ", viewId=" + this.viewId + ")";
    }
}

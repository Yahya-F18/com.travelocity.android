package com.expedia.hotels.externalModules.recentActivity;

import fo.DiscoveryRecentActivityModuleQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentlyActivityQuery.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0003\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/hotels/externalModules/recentActivity/RecentlyActivityQuery;", "", "", "isValidQuery", "Lfo/c;", "query", "<init>", "(ZLfo/c;)V", "component1", "()Z", "component2", "()Lfo/c;", "copy", "(ZLfo/c;)Lcom/expedia/hotels/externalModules/recentActivity/RecentlyActivityQuery;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Lfo/c;", "getQuery", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RecentlyActivityQuery {
    public static final int $stable = 8;
    private final boolean isValidQuery;

    @NotNull
    private final DiscoveryRecentActivityModuleQuery query;

    public RecentlyActivityQuery(boolean z14, @NotNull DiscoveryRecentActivityModuleQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.isValidQuery = z14;
        this.query = query;
    }

    public static /* synthetic */ RecentlyActivityQuery copy$default(RecentlyActivityQuery recentlyActivityQuery, boolean z14, DiscoveryRecentActivityModuleQuery discoveryRecentActivityModuleQuery, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = recentlyActivityQuery.isValidQuery;
        }
        if ((i14 & 2) != 0) {
            discoveryRecentActivityModuleQuery = recentlyActivityQuery.query;
        }
        return recentlyActivityQuery.copy(z14, discoveryRecentActivityModuleQuery);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsValidQuery() {
        return this.isValidQuery;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DiscoveryRecentActivityModuleQuery getQuery() {
        return this.query;
    }

    @NotNull
    public final RecentlyActivityQuery copy(boolean isValidQuery, @NotNull DiscoveryRecentActivityModuleQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return new RecentlyActivityQuery(isValidQuery, query);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentlyActivityQuery)) {
            return false;
        }
        RecentlyActivityQuery recentlyActivityQuery = (RecentlyActivityQuery) other;
        return this.isValidQuery == recentlyActivityQuery.isValidQuery && Intrinsics.m123810e(this.query, recentlyActivityQuery.query);
    }

    @NotNull
    public final DiscoveryRecentActivityModuleQuery getQuery() {
        return this.query;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isValidQuery) * 31) + this.query.hashCode();
    }

    public final boolean isValidQuery() {
        return this.isValidQuery;
    }

    @NotNull
    public String toString() {
        return "RecentlyActivityQuery(isValidQuery=" + this.isValidQuery + ", query=" + this.query + ")";
    }
}

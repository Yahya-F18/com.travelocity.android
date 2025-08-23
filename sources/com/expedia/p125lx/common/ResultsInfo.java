package com.expedia.p125lx.common;

import com.expedia.bookings.data.p075lx.LxSearchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;

/* compiled from: ResultsInfo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, m122960d2 = {"Lcom/expedia/lx/common/ResultsInfo;", "", "", "Lcom/expedia/lx/common/LXSearchResultCard;", "resultCards", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "lxSearchParams", "Lmf/d$l;", "searchSummary", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/lx/LxSearchParams;Lmf/d$l;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/data/lx/LxSearchParams;", "component3", "()Lmf/d$l;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/data/lx/LxSearchParams;Lmf/d$l;)Lcom/expedia/lx/common/ResultsInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getResultCards", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "getLxSearchParams", "Lmf/d$l;", "getSearchSummary", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ResultsInfo {
    public static final int $stable = 8;

    @NotNull
    private final LxSearchParams lxSearchParams;

    @NotNull
    private final List<LXSearchResultCard> resultCards;

    @NotNull
    private final AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary;

    public ResultsInfo(@NotNull List<LXSearchResultCard> resultCards, @NotNull LxSearchParams lxSearchParams, @NotNull AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary) {
        Intrinsics.checkNotNullParameter(resultCards, "resultCards");
        Intrinsics.checkNotNullParameter(lxSearchParams, "lxSearchParams");
        Intrinsics.checkNotNullParameter(searchSummary, "searchSummary");
        this.resultCards = resultCards;
        this.lxSearchParams = lxSearchParams;
        this.searchSummary = searchSummary;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResultsInfo copy$default(ResultsInfo resultsInfo, List list, LxSearchParams lxSearchParams, AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = resultsInfo.resultCards;
        }
        if ((i14 & 2) != 0) {
            lxSearchParams = resultsInfo.lxSearchParams;
        }
        if ((i14 & 4) != 0) {
            searchSummary = resultsInfo.searchSummary;
        }
        return resultsInfo.copy(list, lxSearchParams, searchSummary);
    }

    @NotNull
    public final List<LXSearchResultCard> component1() {
        return this.resultCards;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LxSearchParams getLxSearchParams() {
        return this.lxSearchParams;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AndroidActivityResultsActivitySearchQuery.SearchSummary getSearchSummary() {
        return this.searchSummary;
    }

    @NotNull
    public final ResultsInfo copy(@NotNull List<LXSearchResultCard> resultCards, @NotNull LxSearchParams lxSearchParams, @NotNull AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary) {
        Intrinsics.checkNotNullParameter(resultCards, "resultCards");
        Intrinsics.checkNotNullParameter(lxSearchParams, "lxSearchParams");
        Intrinsics.checkNotNullParameter(searchSummary, "searchSummary");
        return new ResultsInfo(resultCards, lxSearchParams, searchSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultsInfo)) {
            return false;
        }
        ResultsInfo resultsInfo = (ResultsInfo) other;
        return Intrinsics.m123810e(this.resultCards, resultsInfo.resultCards) && Intrinsics.m123810e(this.lxSearchParams, resultsInfo.lxSearchParams) && Intrinsics.m123810e(this.searchSummary, resultsInfo.searchSummary);
    }

    @NotNull
    public final LxSearchParams getLxSearchParams() {
        return this.lxSearchParams;
    }

    @NotNull
    public final List<LXSearchResultCard> getResultCards() {
        return this.resultCards;
    }

    @NotNull
    public final AndroidActivityResultsActivitySearchQuery.SearchSummary getSearchSummary() {
        return this.searchSummary;
    }

    public int hashCode() {
        return (((this.resultCards.hashCode() * 31) + this.lxSearchParams.hashCode()) * 31) + this.searchSummary.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResultsInfo(resultCards=" + this.resultCards + ", lxSearchParams=" + this.lxSearchParams + ", searchSummary=" + this.searchSummary + ")";
    }
}

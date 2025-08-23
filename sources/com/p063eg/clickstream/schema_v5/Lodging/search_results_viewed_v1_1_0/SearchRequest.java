package com.p063eg.clickstream.schema_v5.Lodging.search_results_viewed_v1_1_0;

import com.expedia.dealdiscovery.util.TrackingUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchRequest.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/SearchRequest;", "", "searchId", "", "<init>", "(Ljava/lang/String;)V", "getSearchId", "()Ljava/lang/String;", "setSearchId", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class SearchRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c(TrackingUtils.SEARCH_ID)
    @NotNull
    private String searchId;

    /* compiled from: SearchRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/SearchRequest$Builder;", "", "searchId", "", "<init>", "(Ljava/lang/String;)V", "build", "Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/SearchRequest;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private String searchId;

        public Builder(@NotNull String searchId) {
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            this.searchId = searchId;
        }

        @NotNull
        public final SearchRequest build() {
            return new SearchRequest(this.searchId);
        }

        @NotNull
        public final Builder searchId(@NotNull String searchId) {
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            this.searchId = searchId;
            return this;
        }
    }

    /* compiled from: SearchRequest.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/SearchRequest$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/SearchRequest$Builder;", "searchId", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull String searchId) {
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            return new Builder(searchId);
        }

        private Companion() {
        }
    }

    public SearchRequest(@NotNull String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.searchId = searchId;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull String str) {
        return INSTANCE.builder(str);
    }

    public static /* synthetic */ SearchRequest copy$default(SearchRequest searchRequest, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchRequest.searchId;
        }
        return searchRequest.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSearchId() {
        return this.searchId;
    }

    @NotNull
    public final SearchRequest copy(@NotNull String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return new SearchRequest(searchId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchRequest) && Intrinsics.m123810e(this.searchId, ((SearchRequest) other).searchId);
    }

    @NotNull
    public final String getSearchId() {
        return this.searchId;
    }

    public int hashCode() {
        return this.searchId.hashCode();
    }

    public final void setSearchId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchId = str;
    }

    @NotNull
    public String toString() {
        return "SearchRequest(searchId=" + this.searchId + ")";
    }
}

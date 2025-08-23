package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import java.util.List;
import kotlin.Metadata;
import np3.InterfaceC55851c;

/* compiled from: DealsTypeaheadResponse.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadResponse;", "", "<init>", "()V", "query", "", "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "requestId", "getRequestId", "setRequestId", "suggestions", "", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "getSuggestions", "()Ljava/util/List;", "setSuggestions", "(Ljava/util/List;)V", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class DealsTypeaheadResponse {
    public static final int $stable = 8;

    @InterfaceC55851c("q")
    private String query;

    @InterfaceC55851c("rid")
    private String requestId;

    @InterfaceC55851c("sr")
    private List<Suggestion> suggestions;

    public final String getQuery() {
        return this.query;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final List<Suggestion> getSuggestions() {
        return this.suggestions;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setSuggestions(List<Suggestion> list) {
        this.suggestions = list;
    }
}

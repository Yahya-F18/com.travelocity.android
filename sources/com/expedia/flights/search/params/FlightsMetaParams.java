package com.expedia.flights.search.params;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FlightsMetaParams.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B%\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R.\u0010\u0002\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsMetaParams;", "Ljava/io/Serializable;", "queryParams", "", "Lkotlin/Pair;", "", "<init>", "(Ljava/util/List;)V", "getQueryParams", "()Ljava/util/List;", "setQueryParams", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class FlightsMetaParams implements Serializable {
    public static final int $stable = 8;
    private List<Pair<String, String>> queryParams;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsMetaParams() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final List<Pair<String, String>> getQueryParams() {
        return this.queryParams;
    }

    public final void setQueryParams(List<Pair<String, String>> list) {
        this.queryParams = list;
    }

    public FlightsMetaParams(List<Pair<String, String>> list) {
        this.queryParams = list;
    }

    public /* synthetic */ FlightsMetaParams(List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : list);
    }
}

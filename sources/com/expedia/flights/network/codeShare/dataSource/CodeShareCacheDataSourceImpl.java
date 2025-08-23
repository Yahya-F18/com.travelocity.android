package com.expedia.flights.network.codeShare.dataSource;

import androidx.collection.C1738a0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.SideSheetQueryContextInput;
import org.jetbrains.annotations.NotNull;
import to.AndroidFlightsSearchCodeShareResultsQuery;
import uz2.AbstractC76863d;

/* compiled from: CodeShareCacheDataSource.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSourceImpl;", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;", "", "maxSize", "<init>", "(I)V", "", Element.JSON_PROPERTY_KEY, "Luz2/d;", "Lto/a$b;", "getFromCache", "(Ljava/lang/String;)Luz2/d;", "data", "", "saveToCache", "(Ljava/lang/String;Luz2/d;)V", "Lto/a;", "query", "pageHeaderValue", "generateCacheKey", "(Lto/a;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/collection/a0;", "cache", "Landroidx/collection/a0;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CodeShareCacheDataSourceImpl implements CodeShareCacheDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C1738a0<String, AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data>> cache;

    public CodeShareCacheDataSourceImpl() {
        this(0, 1, null);
    }

    @Override // com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource
    @NotNull
    public String generateCacheKey(@NotNull AndroidFlightsSearchCodeShareResultsQuery query, @NotNull String pageHeaderValue) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        SideSheetQueryContextInput sideSheetQueryContextInputM146515a = query.m232754p().m146515a();
        String journeyContinuationId = sideSheetQueryContextInputM146515a != null ? sideSheetQueryContextInputM146515a.getJourneyContinuationId() : null;
        return journeyContinuationId == null ? "" : journeyContinuationId;
    }

    @Override // com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource
    public AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data> getFromCache(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.cache.get(key);
    }

    @Override // com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource
    public void saveToCache(@NotNull String key, @NotNull AbstractC76863d<AndroidFlightsSearchCodeShareResultsQuery.Data> data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        this.cache.put(key, data);
    }

    public CodeShareCacheDataSourceImpl(int i14) {
        this.cache = new C1738a0<>(i14);
    }

    public /* synthetic */ CodeShareCacheDataSourceImpl(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 10 : i14);
    }
}

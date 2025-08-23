package com.expedia.bookings.interceptors.customheader;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpKeyValueDataSource.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/customheader/NoOpKeyValueDataSource;", "Lcom/expedia/bookings/interceptors/customheader/KeyValueDataSource;", "Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;", "<init>", "()V", "add", "", Element.JSON_PROPERTY_KEY, "", "value", "modify", "getOrNull", "getEntries", "", "remove", "clear", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NoOpKeyValueDataSource implements KeyValueDataSource<CustomHeaderData> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.interceptors.customheader.KeyValueDataSource
    public void add(@NotNull String key, @NotNull CustomHeaderData value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.expedia.bookings.interceptors.customheader.KeyValueDataSource
    @NotNull
    public Map<String, CustomHeaderData> getEntries() {
        return C41077t.m123590j();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.bookings.interceptors.customheader.KeyValueDataSource
    public CustomHeaderData getOrNull(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.expedia.bookings.interceptors.customheader.KeyValueDataSource
    public void modify(@NotNull String key, @NotNull CustomHeaderData value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.expedia.bookings.interceptors.customheader.KeyValueDataSource
    public void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.expedia.bookings.interceptors.customheader.KeyValueDataSource
    public void clear() {
    }
}

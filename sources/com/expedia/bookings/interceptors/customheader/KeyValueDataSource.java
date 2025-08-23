package com.expedia.bookings.interceptors.customheader;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyValueDataSource.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u000eH&J\b\u0010\u000f\u001a\u00020\u0004H&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/customheader/KeyValueDataSource;", "T", "", "add", "", Element.JSON_PROPERTY_KEY, "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "remove", "modify", "getOrNull", "(Ljava/lang/String;)Ljava/lang/Object;", "getEntries", "", "clear", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface KeyValueDataSource<T> {
    void add(@NotNull String key, T value);

    void clear();

    @NotNull
    Map<String, T> getEntries();

    T getOrNull(@NotNull String key);

    void modify(@NotNull String key, T value);

    void remove(@NotNull String key);
}

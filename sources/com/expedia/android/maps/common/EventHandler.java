package com.expedia.android.maps.common;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.common.Event;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/common/EventHandler;", "T", "Lcom/expedia/android/maps/common/Event;", "", "handleEvent", "", "event", "(Lcom/expedia/android/maps/common/Event;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EventHandler<T extends Event> {
    void handleEvent(@NotNull T event);
}

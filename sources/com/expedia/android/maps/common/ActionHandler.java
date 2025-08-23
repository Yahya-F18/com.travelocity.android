package com.expedia.android.maps.common;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.api.configuration.DefaultConfiguration;
import com.expedia.android.maps.common.Action;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bà\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/common/ActionHandler;", "T", "Lcom/expedia/android/maps/common/Action;", "", "handleAction", "", "action", "(Lcom/expedia/android/maps/common/Action;)V", "getLogger", "Lcom/expedia/android/maps/api/EGMapLogger;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ActionHandler<T extends Action> {

    /* compiled from: ActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static <T extends Action> EGMapLogger getLogger(@NotNull ActionHandler<T> actionHandler) {
            return DefaultConfiguration.INSTANCE.getMapLogger();
        }
    }

    @NotNull
    EGMapLogger getLogger();

    void handleAction(@NotNull T action);
}

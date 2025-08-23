package com.expedia.android.maps.common;

import android.content.Context;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.BoundsExhaustive;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.extensions.ram.RamExtensionsKt;
import com.expedia.android.maps.presenter.EGMapAction;
import com.expedia.android.maps.presenter.EGMapEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapProvider.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b`\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0006J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u0018\u0010\u0007\u001a\u00020\bX¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u00020\bX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/android/maps/common/EGMapProvider;", "E", "Lcom/expedia/android/maps/presenter/EGMapEvent;", "Lcom/expedia/android/maps/common/EGMapProviderLifecycle;", "Lcom/expedia/android/maps/common/ViewComponent;", "Lcom/expedia/android/maps/presenter/EGMapAction;", "Lcom/expedia/android/maps/common/EventHandler;", "startTime", "", "getStartTime", "()J", "setStartTime", "(J)V", "currentRamUsage", "getCurrentRamUsage", "setCurrentRamUsage", "getCameraState", "Lcom/expedia/android/maps/api/EGCameraState;", "getViewport", "Lcom/expedia/android/maps/api/BoundsExhaustive;", "setCameraToInitialState", "", "cameraState", "setInitialRamData", "context", "Landroid/content/Context;", "logRam", "event", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapProvider<E extends EGMapEvent> extends EGMapProviderLifecycle, ViewComponent<EGMapAction>, EventHandler<E> {

    /* compiled from: EGMapProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static <E extends EGMapEvent> void logRam(@NotNull EGMapProvider<E> eGMapProvider, @NotNull Context context, @NotNull String event) {
            EGMapLogger logger;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(event, "event");
            Map<String, String> mapM123594n = C41077t.m123594n(TuplesKt.m122991a("event", event), TuplesKt.m122991a("totalRamMB", String.valueOf(RamExtensionsKt.getTotalRam(context))), TuplesKt.m122991a("durationInMilliseconds", String.valueOf(RamExtensionsKt.getDurationInMilliseconds(eGMapProvider.getStartTime()))), TuplesKt.m122991a("initialRamValueMB", String.valueOf(eGMapProvider.getCurrentRamUsage())), TuplesKt.m122991a("finalRamValueMB", String.valueOf(RamExtensionsKt.getCurrentRam(context))));
            ActionHandler<EGMapAction> actionHandler = eGMapProvider.getActionHandler();
            if (actionHandler == null || (logger = actionHandler.getLogger()) == null) {
                return;
            }
            logger.log(event, mapM123594n);
        }

        public static <E extends EGMapEvent> void setInitialRamData(@NotNull EGMapProvider<E> eGMapProvider, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            eGMapProvider.setCurrentRamUsage(RamExtensionsKt.getCurrentRam(context));
            eGMapProvider.setStartTime(System.currentTimeMillis());
        }
    }

    @NotNull
    EGCameraState getCameraState();

    long getCurrentRamUsage();

    long getStartTime();

    @NotNull
    BoundsExhaustive getViewport();

    void logRam(@NotNull Context context, @NotNull String event);

    void setCameraToInitialState(EGCameraState cameraState);

    void setCurrentRamUsage(long j14);

    void setInitialRamData(@NotNull Context context);

    void setStartTime(long j14);
}

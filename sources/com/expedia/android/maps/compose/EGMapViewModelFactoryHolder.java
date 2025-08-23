package com.expedia.android.maps.compose;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.android.maps.viewmodel.EGMapViewModel;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMap.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R^\u0010\r\u001a>\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/maps/compose/EGMapViewModelFactoryHolder;", "", "<init>", "()V", "Lkotlin/Function7;", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "", "Ln0/i1;", "Lcom/expedia/android/maps/api/MapFeature;", "Landroidx/compose/foundation/layout/f1;", "Lcom/expedia/android/maps/compose/EGMapExperimentalProperties;", "Lcom/expedia/android/maps/viewmodel/EGMapViewModel;", "egMapViewModelFactory", "Lkotlin/jvm/functions/Function7;", "getEgMapViewModelFactory", "()Lkotlin/jvm/functions/Function7;", "setEgMapViewModelFactory", "(Lkotlin/jvm/functions/Function7;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGMapViewModelFactoryHolder {

    @NotNull
    public static final EGMapViewModelFactoryHolder INSTANCE = new EGMapViewModelFactoryHolder();

    @NotNull
    private static Function7<? super EGMapConfiguration, ? super MapStates.CameraState, ? super Boolean, ? super InterfaceC53449i1<MapFeature>, ? super InterfaceC2006f1, ? super Boolean, ? super EGMapExperimentalProperties, EGMapViewModel> egMapViewModelFactory = new Function7() { // from class: com.expedia.android.maps.compose.d
        @Override // kotlin.jvm.functions.Function7
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
            return EGMapViewModelFactoryHolder.egMapViewModelFactory$lambda$0((EGMapConfiguration) obj, (MapStates.CameraState) obj2, ((Boolean) obj3).booleanValue(), (InterfaceC53449i1) obj4, (InterfaceC2006f1) obj5, ((Boolean) obj6).booleanValue(), (EGMapExperimentalProperties) obj7);
        }
    };
    public static final int $stable = 8;

    private EGMapViewModelFactoryHolder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGMapViewModel egMapViewModelFactory$lambda$0(EGMapConfiguration config, MapStates.CameraState cameraState, boolean z14, InterfaceC53449i1 selectedFeatureState, InterfaceC2006f1 interfaceC2006f1, boolean z15, EGMapExperimentalProperties properties) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(selectedFeatureState, "selectedFeatureState");
        Intrinsics.checkNotNullParameter(properties, "properties");
        return new EGMapViewModel(config, z14, cameraState, selectedFeatureState, interfaceC2006f1, z15, properties, null, null, 384, null);
    }

    @NotNull
    public final Function7<EGMapConfiguration, MapStates.CameraState, Boolean, InterfaceC53449i1<MapFeature>, InterfaceC2006f1, Boolean, EGMapExperimentalProperties, EGMapViewModel> getEgMapViewModelFactory() {
        return egMapViewModelFactory;
    }

    public final void setEgMapViewModelFactory(@NotNull Function7<? super EGMapConfiguration, ? super MapStates.CameraState, ? super Boolean, ? super InterfaceC53449i1<MapFeature>, ? super InterfaceC2006f1, ? super Boolean, ? super EGMapExperimentalProperties, EGMapViewModel> function7) {
        Intrinsics.checkNotNullParameter(function7, "<set-?>");
        egMapViewModelFactory = function7;
    }
}

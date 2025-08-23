package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.EGMapCameraMoveEndedListener;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingMapSearchResults.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.productsearchresults.presentation.components.lodging.LodgingMapSearchResultsKt$sam$com_expedia_android_maps_api_EGMapCameraMoveEndedListener$0 */
/* loaded from: classes6.dex */
public final class C17469x1007bd4c implements EGMapCameraMoveEndedListener, FunctionAdapter {
    private final /* synthetic */ Function2 function;

    public C17469x1007bd4c(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof EGMapCameraMoveEndedListener) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.expedia.android.maps.api.EGMapCameraMoveEndedListener
    public final /* synthetic */ void onCameraMoveEnded(EGCameraState eGCameraState, CameraMoveReason cameraMoveReason) {
        this.function.invoke(eGCameraState, cameraMoveReason);
    }
}

package com.expedia.packages.psr.common.sharedUI.compose.map;

import com.expedia.android.maps.api.EGMapExternalActionProvider;
import com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesMap.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$sam$com_expedia_android_maps_api_EGMapExternalActionProvider$0 */
/* loaded from: classes6.dex */
public final class C16586x9971b8f5 implements EGMapExternalActionProvider, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    public C16586x9971b8f5(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof EGMapExternalActionProvider) && (obj instanceof FunctionAdapter)) {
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

    @Override // com.expedia.android.maps.api.EGMapExternalActionProvider
    public final /* synthetic */ void provideActionDelegate(EGMapExternalActionsDelegate eGMapExternalActionsDelegate) {
        this.function.invoke(eGMapExternalActionsDelegate);
    }
}

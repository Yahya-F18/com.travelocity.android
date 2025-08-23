package com.expedia.android.maps.viewmodel;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;

/* compiled from: MapUIState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/layout/f1;", "Ll2/t;", "layoutDirection", "", "isEmpty", "(Landroidx/compose/foundation/layout/f1;Ll2/t;)Z", "p", "l", "isEqual", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Ll2/t;)Z", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MapUIStateKt {
    public static final boolean isEmpty(@NotNull InterfaceC2006f1 interfaceC2006f1, @NotNull EnumC42771t layoutDirection) {
        Intrinsics.checkNotNullParameter(interfaceC2006f1, "<this>");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        float f14 = 0;
        return C42759h.m134764r(interfaceC2006f1.getTop(), C42759h.m134762p(f14)) && C42759h.m134764r(interfaceC2006f1.getBottom(), C42759h.m134762p(f14)) && C42759h.m134764r(interfaceC2006f1.mo7410b(layoutDirection), C42759h.m134762p(f14)) && C42759h.m134764r(interfaceC2006f1.mo7411c(layoutDirection), C42759h.m134762p(f14));
    }

    public static final boolean isEqual(@NotNull InterfaceC2006f1 interfaceC2006f1, @NotNull InterfaceC2006f1 p14, @NotNull EnumC42771t l14) {
        Intrinsics.checkNotNullParameter(interfaceC2006f1, "<this>");
        Intrinsics.checkNotNullParameter(p14, "p");
        Intrinsics.checkNotNullParameter(l14, "l");
        return C42759h.m134764r(interfaceC2006f1.mo7410b(l14), p14.mo7410b(l14)) && C42759h.m134764r(interfaceC2006f1.getTop(), p14.getTop()) && C42759h.m134764r(interfaceC2006f1.mo7411c(l14), p14.mo7411c(l14)) && C42759h.m134764r(interfaceC2006f1.getBottom(), p14.getBottom());
    }
}

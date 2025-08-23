package com.expedia.android.maps.extensions.api;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMarkerExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004*\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMarker;", "", "recycleBitmap", "(Lcom/expedia/android/maps/api/EGMarker;)V", "Lkotlin/Pair;", "", "anchorPoint", "(Lcom/expedia/android/maps/api/EGMarker;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGMarkerExtensionsKt {
    public static final Pair<Float, Float> anchorPoint(@NotNull EGMarker eGMarker, InterfaceC3048a interfaceC3048a, int i14) {
        Pair<Float, Float> pairInvoke;
        Intrinsics.checkNotNullParameter(eGMarker, "<this>");
        interfaceC3048a.mo12197N(-1825540974);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1825540974, i14, -1, "com.expedia.android.maps.extensions.api.anchorPoint (EGMarkerExtensions.kt:12)");
        }
        if (eGMarker instanceof EGMarker.BitmapMarker) {
            interfaceC3048a.mo12197N(346197929);
            interfaceC3048a.mo12221Z();
            pairInvoke = ((EGMarker.BitmapMarker) eGMarker).getAnchorPoint();
        } else if (eGMarker instanceof EGMarker.BitmapObfuscateMarker) {
            interfaceC3048a.mo12197N(346199785);
            interfaceC3048a.mo12221Z();
            pairInvoke = ((EGMarker.BitmapObfuscateMarker) eGMarker).getAnchorPoint();
        } else if (eGMarker instanceof EGMarker.ObfuscateMarker) {
            interfaceC3048a.mo12197N(2142305151);
            interfaceC3048a.mo12221Z();
            pairInvoke = null;
        } else if (eGMarker instanceof EGMarker.ComposableMarker) {
            interfaceC3048a.mo12197N(346203142);
            pairInvoke = ((EGMarker.ComposableMarker) eGMarker).getAnchorPoint().invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        } else {
            if (!(eGMarker instanceof EGMarker.ComposeObfuscateMarker)) {
                interfaceC3048a.mo12197N(346196578);
                interfaceC3048a.mo12221Z();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12197N(346205318);
            pairInvoke = ((EGMarker.ComposeObfuscateMarker) eGMarker).getAnchorPoint().invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return pairInvoke;
    }

    public static final void recycleBitmap(@NotNull EGMarker eGMarker) {
        Intrinsics.checkNotNullParameter(eGMarker, "<this>");
        if (eGMarker instanceof EGMarker.BitmapMarker) {
            ((EGMarker.BitmapMarker) eGMarker).getImage().recycle();
        } else if (eGMarker instanceof EGMarker.BitmapObfuscateMarker) {
            ((EGMarker.BitmapObfuscateMarker) eGMarker).getImage().recycle();
        }
    }
}

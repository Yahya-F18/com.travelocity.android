package com.expedia.android.maps.google;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.foundation.ImageKt;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: AdvancedMarkerComposeView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMarker;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/compose/runtime/c;", "compositionContext", "Landroidx/compose/ui/platform/AbstractComposeView;", "toAdvancedMarkerComposeView", "(Lcom/expedia/android/maps/api/EGMarker;Landroid/content/Context;Landroid/view/ViewGroup;Landroidx/compose/runtime/c;)Landroidx/compose/ui/platform/AbstractComposeView;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AdvancedMarkerComposeViewKt {
    public static final AbstractComposeView toAdvancedMarkerComposeView(@NotNull final EGMarker eGMarker, @NotNull Context context, @NotNull ViewGroup parent, @NotNull AbstractC3050c compositionContext) {
        Function2<InterfaceC3048a, Integer, Unit> mapPin;
        Intrinsics.checkNotNullParameter(eGMarker, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(compositionContext, "compositionContext");
        if (eGMarker instanceof EGMarker.BitmapMarker) {
            mapPin = C76975c.m241306c(-2039992016, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.android.maps.google.AdvancedMarkerComposeViewKt$toAdvancedMarkerComposeView$composableContent$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2039992016, i14, -1, "com.expedia.android.maps.google.toAdvancedMarkerComposeView.<anonymous> (AdvancedMarkerComposeView.kt:29)");
                    }
                    ImageKt.m6660b(((EGMarker.BitmapMarker) eGMarker).getImageBitmap(), "", null, null, null, 0.0f, null, 0, interfaceC3048a, 48, 252);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            });
        } else if (eGMarker instanceof EGMarker.BitmapObfuscateMarker) {
            mapPin = C76975c.m241306c(-474857895, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.android.maps.google.AdvancedMarkerComposeViewKt$toAdvancedMarkerComposeView$composableContent$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-474857895, i14, -1, "com.expedia.android.maps.google.toAdvancedMarkerComposeView.<anonymous> (AdvancedMarkerComposeView.kt:37)");
                    }
                    ImageKt.m6660b(((EGMarker.BitmapObfuscateMarker) eGMarker).getImageBitmap(), "", null, null, null, 0.0f, null, 0, interfaceC3048a, 48, 252);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            });
        } else if (eGMarker instanceof EGMarker.ComposableMarker) {
            mapPin = ((EGMarker.ComposableMarker) eGMarker).getMapPin();
        } else {
            if (!(eGMarker instanceof EGMarker.ComposeObfuscateMarker)) {
                if (eGMarker instanceof EGMarker.ObfuscateMarker) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            mapPin = ((EGMarker.ComposeObfuscateMarker) eGMarker).getMapPin();
        }
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(mapPin);
        NoDrawContainerView noDrawContainerView = new NoDrawContainerView(context);
        parent.addView(noDrawContainerView);
        noDrawContainerView.addView(composeView);
        composeView.setParentCompositionContext(compositionContext);
        noDrawContainerView.removeView(composeView);
        return composeView;
    }
}

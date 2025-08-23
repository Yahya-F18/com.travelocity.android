package com.expedia.productdetails.presentation;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DevicePaddingModifiers.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "internalPadding", "pdpContainerComponentTopPadding-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "pdpContainerComponentTopPadding", "pdpContainerComponentBottomPadding-3ABfNKs", "pdpContainerComponentBottomPadding", "pdpContainerComponentHorizontalPadding-3ABfNKs", "pdpContainerComponentHorizontalPadding", "getPaddingBasedOnDeviceTypeWithInternalAdjustment-8Feqmps", "(FLandroidx/compose/runtime/a;I)F", "getPaddingBasedOnDeviceTypeWithInternalAdjustment", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DevicePaddingModifiersKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getPaddingBasedOnDeviceTypeWithInternalAdjustment-8Feqmps, reason: not valid java name */
    public static final float m280040getPaddingBasedOnDeviceTypeWithInternalAdjustment8Feqmps(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        interfaceC3048a.mo12271u(-2014782004);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2014782004, i14, -1, "com.expedia.productdetails.presentation.getPaddingBasedOnDeviceTypeWithInternalAdjustment (DevicePaddingModifiers.kt:73)");
        }
        if (C43635d.m137068a(interfaceC3048a, 0).ordinal() >= EnumC43634c.f174740f.ordinal()) {
            interfaceC3048a.mo12271u(-398095881);
            fM134762p = C42759h.m134762p(C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b) - f14);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-398006601);
            fM134762p = C42759h.m134762p(C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b) - f14);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    @NotNull
    /* renamed from: pdpContainerComponentBottomPadding-3ABfNKs, reason: not valid java name */
    public static final Modifier m280041pdpContainerComponentBottomPadding3ABfNKs(@NotNull Modifier pdpContainerComponentBottomPadding, final float f14) {
        Intrinsics.checkNotNullParameter(pdpContainerComponentBottomPadding, "$this$pdpContainerComponentBottomPadding");
        return C3093f.m12880c(pdpContainerComponentBottomPadding, null, new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: com.expedia.productdetails.presentation.DevicePaddingModifiersKt$pdpContainerComponentBottomPadding$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return invoke(modifier, interfaceC3048a, num.intValue());
            }

            public final Modifier invoke(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                interfaceC3048a.mo12271u(1371970971);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1371970971, i14, -1, "com.expedia.productdetails.presentation.pdpContainerComponentBottomPadding.<anonymous> (DevicePaddingModifiers.kt:45)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(composed, 0.0f, 0.0f, 0.0f, C42759h.m134762p(C18518c.f60317a.m48232P5(interfaceC3048a, C18518c.f60318b) - f14), 7, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7352o;
            }
        }, 1, null);
    }

    /* renamed from: pdpContainerComponentBottomPadding-3ABfNKs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m280042pdpContainerComponentBottomPadding3ABfNKs$default(Modifier modifier, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        return m280041pdpContainerComponentBottomPadding3ABfNKs(modifier, f14);
    }

    @NotNull
    /* renamed from: pdpContainerComponentHorizontalPadding-3ABfNKs, reason: not valid java name */
    public static final Modifier m280043pdpContainerComponentHorizontalPadding3ABfNKs(@NotNull Modifier pdpContainerComponentHorizontalPadding, final float f14) {
        Intrinsics.checkNotNullParameter(pdpContainerComponentHorizontalPadding, "$this$pdpContainerComponentHorizontalPadding");
        return C3093f.m12880c(pdpContainerComponentHorizontalPadding, null, new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: com.expedia.productdetails.presentation.DevicePaddingModifiersKt$pdpContainerComponentHorizontalPadding$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return invoke(modifier, interfaceC3048a, num.intValue());
            }

            public final Modifier invoke(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                interfaceC3048a.mo12271u(-516928940);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-516928940, i14, -1, "com.expedia.productdetails.presentation.pdpContainerComponentHorizontalPadding.<anonymous> (DevicePaddingModifiers.kt:59)");
                }
                Modifier modifierM7350m = C1998d1.m7350m(composed, DevicePaddingModifiersKt.m280040getPaddingBasedOnDeviceTypeWithInternalAdjustment8Feqmps(f14, interfaceC3048a, 0), 0.0f, 2, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7350m;
            }
        }, 1, null);
    }

    /* renamed from: pdpContainerComponentHorizontalPadding-3ABfNKs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(Modifier modifier, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        return m280043pdpContainerComponentHorizontalPadding3ABfNKs(modifier, f14);
    }

    @NotNull
    /* renamed from: pdpContainerComponentTopPadding-3ABfNKs, reason: not valid java name */
    public static final Modifier m280045pdpContainerComponentTopPadding3ABfNKs(@NotNull Modifier pdpContainerComponentTopPadding, final float f14) {
        Intrinsics.checkNotNullParameter(pdpContainerComponentTopPadding, "$this$pdpContainerComponentTopPadding");
        return C3093f.m12880c(pdpContainerComponentTopPadding, null, new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: com.expedia.productdetails.presentation.DevicePaddingModifiersKt$pdpContainerComponentTopPadding$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return invoke(modifier, interfaceC3048a, num.intValue());
            }

            public final Modifier invoke(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                interfaceC3048a.mo12271u(-1633295881);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1633295881, i14, -1, "com.expedia.productdetails.presentation.pdpContainerComponentTopPadding.<anonymous> (DevicePaddingModifiers.kt:32)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(composed, 0.0f, C42759h.m134762p(C18518c.f60317a.m48232P5(interfaceC3048a, C18518c.f60318b) - f14), 0.0f, 0.0f, 13, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7352o;
            }
        }, 1, null);
    }

    /* renamed from: pdpContainerComponentTopPadding-3ABfNKs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m280046pdpContainerComponentTopPadding3ABfNKs$default(Modifier modifier, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        return m280045pdpContainerComponentTopPadding3ABfNKs(modifier, f14);
    }
}

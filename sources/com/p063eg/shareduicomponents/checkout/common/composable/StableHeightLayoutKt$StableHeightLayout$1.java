package com.p063eg.shareduicomponents.checkout.common.composable;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import p396l2.C42753b;

/* compiled from: StableHeightLayout.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class StableHeightLayoutKt$StableHeightLayout$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ Function0<Boolean> f44614a;

    /* renamed from: b */
    public final /* synthetic */ Ref.IntRef f44615b;

    public StableHeightLayoutKt$StableHeightLayout$1(Function0<Boolean> function0, Ref.IntRef intRef) {
        this.f44614a = function0;
        this.f44615b = intRef;
    }

    /* renamed from: g */
    public static final Unit m35718g(AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m35719i(AbstractC3298c1 abstractC3298c1, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(InterfaceC3327m0 Layout, List<? extends InterfaceC3318j0> measurables, long j14) {
        final AbstractC3298c1 abstractC3298c1Mo14089Y0;
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        if (measurables.size() > 1) {
            throw new IllegalStateException("StableHeightLayout should have only one child composable");
        }
        if (measurables.isEmpty()) {
            return InterfaceC3327m0.m14130T0(Layout, 0, 0, null, new Function1() { // from class: com.eg.shareduicomponents.checkout.common.composable.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StableHeightLayoutKt$StableHeightLayout$1.m35718g((AbstractC3298c1.a) obj);
                }
            }, 4, null);
        }
        if (this.f44614a.invoke().booleanValue() || this.f44615b.f160326d <= 0) {
            abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) CollectionsKt.m123361v0(measurables)).mo14089Y0(j14);
        } else {
            abstractC3298c1Mo14089Y0 = ((InterfaceC3318j0) CollectionsKt.m123361v0(measurables)).mo14089Y0(C42753b.m134718c(j14, C42753b.m134729n(j14), C42753b.m134727l(j14), this.f44615b.f160326d, this.f44615b.f160326d));
        }
        if (this.f44614a.invoke().booleanValue()) {
            this.f44615b.f160326d = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }
        return InterfaceC3327m0.m14130T0(Layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: com.eg.shareduicomponents.checkout.common.composable.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StableHeightLayoutKt$StableHeightLayout$1.m35719i(abstractC3298c1Mo14089Y0, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }
}

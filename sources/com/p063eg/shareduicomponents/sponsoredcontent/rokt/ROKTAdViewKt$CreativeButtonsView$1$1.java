package com.p063eg.shareduicomponents.sponsoredcontent.rokt;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p396l2.C42753b;

/* compiled from: ROKTAdView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
final class ROKTAdViewKt$CreativeButtonsView$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ int f46284a;

    /* renamed from: b */
    public static final Unit m37112b(boolean z14, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, int i14, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        if (z14) {
            int i15 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            AbstractC3298c1.a.m14006m(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(layout, abstractC3298c12, 0, i15, 0.0f, 4, null);
        } else {
            int i16 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + i14;
            AbstractC3298c1.a.m14006m(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(layout, abstractC3298c12, i16, 0, 0.0f, 4, null);
        }
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(InterfaceC3327m0 Layout, List<? extends InterfaceC3318j0> measurables, long j14) {
        final AbstractC3298c1 abstractC3298c1Mo14089Y0;
        final AbstractC3298c1 abstractC3298c1Mo14089Y02;
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        int iM134727l = C42753b.m134727l(j14);
        int i14 = (iM134727l - this.f46284a) / 2;
        final boolean z14 = measurables.get(0).mo14134W0(C42753b.m134726k(j14)) > i14 || measurables.get(1).mo14134W0(C42753b.m134726k(j14)) > i14;
        if (z14) {
            long jM134738e = C42753b.INSTANCE.m134738e(iM134727l);
            abstractC3298c1Mo14089Y0 = measurables.get(0).mo14089Y0(jM134738e);
            abstractC3298c1Mo14089Y02 = measurables.get(1).mo14089Y0(jM134738e);
        } else {
            long jM134738e2 = C42753b.INSTANCE.m134738e(i14);
            abstractC3298c1Mo14089Y0 = measurables.get(0).mo14089Y0(jM134738e2);
            abstractC3298c1Mo14089Y02 = measurables.get(1).mo14089Y0(jM134738e2);
        }
        int i15 = z14 ? abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + this.f46284a + abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : Math.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), abstractC3298c1Mo14089Y02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        final int i16 = this.f46284a;
        return InterfaceC3327m0.m14130T0(Layout, iM134727l, i15, null, new Function1() { // from class: com.eg.shareduicomponents.sponsoredcontent.rokt.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ROKTAdViewKt$CreativeButtonsView$1$1.m37112b(z14, abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, i16, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }
}

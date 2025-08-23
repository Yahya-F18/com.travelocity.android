package com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42753b;

/* compiled from: SpannableTextAlignedStart.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
final class SpannableTextAlignedStartKt$SpannableTextAlignedStart$2$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public static final SpannableTextAlignedStartKt$SpannableTextAlignedStart$2$1 f44722a = new SpannableTextAlignedStartKt$SpannableTextAlignedStart$2$1();

    /* renamed from: b */
    public static final Unit m35810b(List list, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, Ref.IntRef intRef5, AbstractC3298c1.a layout) {
        AbstractC3298c1.a aVar;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) it.next();
            if (intRef.f160326d + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() > intRef2.f160326d && intRef3.f160326d != abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) {
                intRef4.f160326d += intRef5.f160326d;
                intRef.f160326d = 0;
                intRef5.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else if (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() > intRef5.f160326d) {
                intRef5.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
            intRef3.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            int i14 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            int i15 = intRef5.f160326d;
            if (i14 < i15) {
                int i16 = i15 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                int i17 = intRef.f160326d;
                int i18 = intRef4.f160326d + i16;
                aVar = layout;
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, i17, i18, 0.0f, 4, null);
            } else {
                aVar = layout;
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, intRef.f160326d, intRef4.f160326d, 0.0f, 4, null);
            }
            intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            layout = aVar;
        }
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(InterfaceC3327m0 Layout, List<? extends InterfaceC3318j0> measurables, long j14) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        List<? extends InterfaceC3318j0> list = measurables;
        final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(j14));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.IntRef intRef3 = new Ref.IntRef();
        int iM123529p = C41063f.m123529p(arrayList);
        final Ref.IntRef intRef4 = new Ref.IntRef();
        final Ref.IntRef intRef5 = new Ref.IntRef();
        intRef5.f160326d = C42753b.m134727l(j14);
        int i14 = 0;
        int i15 = 0;
        for (Object obj : arrayList) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
            if (intRef2.f160326d + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() > intRef5.f160326d && intRef4.f160326d != abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) {
                intRef.f160326d += intRef3.f160326d;
                intRef2.f160326d = 0;
                intRef3.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else if (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() > intRef3.f160326d) {
                intRef3.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
            intRef4.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            int i17 = intRef2.f160326d + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            intRef2.f160326d = i17;
            if (i15 == iM123529p) {
                i14 = intRef3.f160326d;
            }
            if (i15 == iM123529p && intRef.f160326d == 0) {
                intRef5.f160326d = i17;
            }
            i15 = i16;
        }
        int i18 = intRef.f160326d + i14;
        intRef.f160326d = 0;
        intRef2.f160326d = 0;
        intRef3.f160326d = 0;
        return InterfaceC3327m0.m14130T0(Layout, intRef5.f160326d, i18, null, new Function1() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return SpannableTextAlignedStartKt$SpannableTextAlignedStart$2$1.m35810b(arrayList, intRef2, intRef5, intRef4, intRef, intRef3, (AbstractC3298c1.a) obj2);
            }
        }, 4, null);
    }
}

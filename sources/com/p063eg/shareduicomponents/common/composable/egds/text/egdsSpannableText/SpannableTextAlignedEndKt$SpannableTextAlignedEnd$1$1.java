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
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpannableTextAlignedEnd.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
final class SpannableTextAlignedEndKt$SpannableTextAlignedEnd$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public static final SpannableTextAlignedEndKt$SpannableTextAlignedEnd$1$1 f44721a = new SpannableTextAlignedEndKt$SpannableTextAlignedEnd$1$1();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Unit m35808b(List list, Ref.IntRef intRef, int i14, Ref.IntRef intRef2, Ref.IntRef intRef3, Ref.IntRef intRef4, List list2, Ref.IntRef intRef5, AbstractC3298c1.a aVar) {
        AbstractC3298c1.a layout = aVar;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) it.next();
            if (intRef.f160326d + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() > i14 && intRef2.f160326d != abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) {
                intRef3.f160326d += intRef4.f160326d;
                intRef.f160326d = ((Number) list2.get(intRef5.f160326d)).intValue();
                intRef4.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                intRef5.f160326d++;
            } else if (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() > intRef4.f160326d) {
                intRef4.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
            intRef2.f160326d = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            int i15 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            int i16 = intRef4.f160326d;
            if (i15 < i16) {
                AbstractC3298c1.a.m14006m(layout, abstractC3298c1, intRef.f160326d, intRef3.f160326d + (i16 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), 0.0f, 4, null);
            } else {
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, intRef.f160326d, intRef3.f160326d, 0.0f, 4, null);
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
        Triple tripleM35815b = C9075c0.m35815b(arrayList, j14);
        int iIntValue = ((Number) tripleM35815b.m122988d()).intValue();
        final int iIntValue2 = ((Number) tripleM35815b.m122989e()).intValue();
        final List list2 = (List) tripleM35815b.m122990f();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.f160326d = ((Number) list2.get(0)).intValue();
        final Ref.IntRef intRef4 = new Ref.IntRef();
        final Ref.IntRef intRef5 = new Ref.IntRef();
        intRef5.f160326d = 1;
        return InterfaceC3327m0.m14130T0(Layout, iIntValue2, iIntValue, null, new Function1() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpannableTextAlignedEndKt$SpannableTextAlignedEnd$1$1.m35808b(arrayList, intRef3, iIntValue2, intRef, intRef2, intRef4, list2, intRef5, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }
}

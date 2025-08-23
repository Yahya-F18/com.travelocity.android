package com.p063eg.shareduicomponents.pricesummary;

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
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42753b;
import p396l2.C42759h;

/* compiled from: PriceSummary.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class PriceSummaryKt$MeasureUnconstrainedViewWidth$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ Function1<C42759h, Unit> f45689a;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceSummaryKt$MeasureUnconstrainedViewWidth$1$1(Function1<? super C42759h, Unit> function1) {
        this.f45689a = function1;
    }

    /* renamed from: b */
    public static final Unit m36748b(List list, Ref.IntRef intRef, Function1 function1, InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) it.next();
            AbstractC3298c1.a aVar = layout;
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, intRef.f160326d, 0, 0.0f, 4, null);
            int i14 = intRef.f160326d + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            intRef.f160326d = i14;
            function1.invoke(C42759h.m134760k(interfaceC3327m0.mo6764w(i14)));
            layout = aVar;
        }
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(final InterfaceC3327m0 Layout, List<? extends InterfaceC3318j0> measurables, long j14) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 14, null);
        List<? extends InterfaceC3318j0> list = measurables;
        final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(jM134719d));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        int iM134729n = C42753b.m134729n(j14);
        int iM134728m = C42753b.m134728m(j14);
        final Function1<C42759h, Unit> function1 = this.f45689a;
        return InterfaceC3327m0.m14130T0(Layout, iM134729n, iM134728m, null, new Function1() { // from class: com.eg.shareduicomponents.pricesummary.p1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PriceSummaryKt$MeasureUnconstrainedViewWidth$1$1.m36748b(arrayList, intRef, function1, Layout, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }
}

package com.p063eg.shareduicomponents.destination.besttimetogo;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DestinationBestTimeToGoGraph.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class DestinationBestTimeToGoGraphKt$Tabs$measurePolicy$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC53449i1<Float> f45030a;

    /* renamed from: b */
    public final /* synthetic */ int f45031b;

    /* compiled from: DestinationBestTimeToGoGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoGraphKt$Tabs$measurePolicy$1$1$a */
    public /* synthetic */ class C9143a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f45032a;

        static {
            int[] iArr = new int[EnumC9183k1.values().length];
            try {
                iArr[EnumC9183k1.f45168d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9183k1.f45169e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9183k1.f45170f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45032a = iArr;
        }
    }

    public DestinationBestTimeToGoGraphKt$Tabs$measurePolicy$1$1(InterfaceC53449i1<Float> interfaceC53449i1, int i14) {
        this.f45030a = interfaceC53449i1;
        this.f45031b = i14;
    }

    /* renamed from: b */
    public static final Unit m36114b(List list, Ref.IntRef intRef, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) it.next();
            AbstractC3298c1.a aVar = layout;
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, intRef.f160326d, 0, 0.0f, 4, null);
            intRef.f160326d += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            layout = aVar;
        }
        return Unit.f159932a;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(InterfaceC3327m0 MeasurePolicy, List<? extends InterfaceC3318j0> measurables, long j14) {
        int i14;
        Object obj;
        Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        List<? extends InterfaceC3318j0> list = measurables;
        final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC3318j0) it.next()).mo14089Y0(j14));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        int i15 = C9143a.f45032a[DestinationBestTimeToGoGraphKt.f45028g.ordinal()];
        if (i15 == 1) {
            i14 = 0;
        } else {
            if (i15 != 2 && i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i14 = -((int) this.f45030a.getValue().floatValue());
        }
        intRef.f160326d = i14;
        Iterator it4 = arrayList.iterator();
        if (it4.hasNext()) {
            Object next = it4.next();
            if (it4.hasNext()) {
                int i16 = ((AbstractC3298c1) next).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                do {
                    Object next2 = it4.next();
                    int i17 = ((AbstractC3298c1) next2).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                    if (i16 < i17) {
                        next = next2;
                        i16 = i17;
                    }
                } while (it4.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
        return InterfaceC3327m0.m14130T0(MeasurePolicy, this.f45031b, abstractC3298c1 != null ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0, null, new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.y0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DestinationBestTimeToGoGraphKt$Tabs$measurePolicy$1$1.m36114b(arrayList, intRef, (AbstractC3298c1.a) obj2);
            }
        }, 4, null);
    }
}

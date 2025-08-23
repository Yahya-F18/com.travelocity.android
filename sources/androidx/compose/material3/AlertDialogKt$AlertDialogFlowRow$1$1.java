package androidx.compose.material3;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: AlertDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class AlertDialogKt$AlertDialogFlowRow$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ float f16005a;

    /* renamed from: b */
    public final /* synthetic */ float f16006b;

    /* compiled from: AlertDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1$a */
    public static final class C2848a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<List<AbstractC3298c1>> f16007d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3327m0 f16008e;

        /* renamed from: f */
        public final /* synthetic */ float f16009f;

        /* renamed from: g */
        public final /* synthetic */ int f16010g;

        /* renamed from: h */
        public final /* synthetic */ List<Integer> f16011h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2848a(List<List<AbstractC3298c1>> list, InterfaceC3327m0 interfaceC3327m0, float f14, int i14, List<Integer> list2) {
            super(1);
            this.f16007d = list;
            this.f16008e = interfaceC3327m0;
            this.f16009f = f14;
            this.f16010g = i14;
            this.f16011h = list2;
        }

        /* renamed from: a */
        public final void m11390a(@NotNull AbstractC3298c1.a aVar) {
            List<List<AbstractC3298c1>> list = this.f16007d;
            InterfaceC3327m0 interfaceC3327m0 = this.f16008e;
            float f14 = this.f16009f;
            int i14 = this.f16010g;
            List<Integer> list2 = this.f16011h;
            int size = list.size();
            for (int i15 = 0; i15 < size; i15++) {
                List<AbstractC3298c1> list3 = list.get(i15);
                int size2 = list3.size();
                int[] iArr = new int[size2];
                int i16 = 0;
                while (i16 < size2) {
                    iArr[i16] = list3.get(i16).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + (i16 < C41063f.m123529p(list3) ? interfaceC3327m0.mo6757S0(f14) : 0);
                    i16++;
                }
                C2008g.e eVarM7422c = C2008g.f10113a.m7422c();
                int[] iArr2 = new int[size2];
                for (int i17 = 0; i17 < size2; i17++) {
                    iArr2[i17] = 0;
                }
                eVarM7422c.mo7442b(interfaceC3327m0, i14, iArr, interfaceC3327m0.getLayoutDirection(), iArr2);
                int size3 = list3.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    AbstractC3298c1.a.m14004i(aVar, list3.get(i18), iArr2[i18], list2.get(i15).intValue(), 0.0f, 4, null);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11390a(aVar);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    private static final boolean m11388a(List<AbstractC3298c1> list, Ref.IntRef intRef, InterfaceC3327m0 interfaceC3327m0, float f14, long j14, AbstractC3298c1 abstractC3298c1) {
        return list.isEmpty() || (intRef.f160326d + interfaceC3327m0.mo6757S0(f14)) + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() <= C42753b.m134727l(j14);
    }

    /* renamed from: b */
    private static final void m11389b(List<List<AbstractC3298c1>> list, Ref.IntRef intRef, InterfaceC3327m0 interfaceC3327m0, float f14, List<AbstractC3298c1> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
        if (!list.isEmpty()) {
            intRef.f160326d += interfaceC3327m0.mo6757S0(f14);
        }
        list.add(0, CollectionsKt.m123352q1(list2));
        list3.add(Integer.valueOf(intRef2.f160326d));
        list4.add(Integer.valueOf(intRef.f160326d));
        intRef.f160326d += intRef2.f160326d;
        intRef3.f160326d = Math.max(intRef3.f160326d, intRef4.f160326d);
        list2.clear();
        intRef4.f160326d = 0;
        intRef2.f160326d = 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        ArrayList arrayList4 = new ArrayList();
        Ref.IntRef intRef3 = new Ref.IntRef();
        Ref.IntRef intRef4 = new Ref.IntRef();
        float f14 = this.f16005a;
        float f15 = this.f16006b;
        int size = list.size();
        int i14 = 0;
        while (i14 < size) {
            ArrayList arrayList5 = arrayList;
            Ref.IntRef intRef5 = intRef2;
            AbstractC3298c1 abstractC3298c1Mo14089Y0 = list.get(i14).mo14089Y0(j14);
            int i15 = i14;
            Ref.IntRef intRef6 = intRef3;
            intRef3 = intRef6;
            int i16 = size;
            if (m11388a(arrayList4, intRef6, interfaceC3327m0, f14, j14, abstractC3298c1Mo14089Y0)) {
                arrayList = arrayList5;
                intRef2 = intRef5;
            } else {
                arrayList = arrayList5;
                intRef2 = intRef5;
                m11389b(arrayList, intRef2, interfaceC3327m0, f15, arrayList4, arrayList2, intRef4, arrayList3, intRef, intRef3);
            }
            if (!arrayList4.isEmpty()) {
                intRef3.f160326d += interfaceC3327m0.mo6757S0(f14);
            }
            arrayList4.add(abstractC3298c1Mo14089Y0);
            intRef3.f160326d += abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            intRef4.f160326d = Math.max(intRef4.f160326d, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            i14 = i15 + 1;
            size = i16;
        }
        if (!arrayList4.isEmpty()) {
            m11389b(arrayList, intRef2, interfaceC3327m0, this.f16006b, arrayList4, arrayList2, intRef4, arrayList3, intRef, intRef3);
        }
        int iMax = Math.max(intRef.f160326d, C42753b.m134729n(j14));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iMax, Math.max(intRef2.f160326d, C42753b.m134728m(j14)), null, new C2848a(arrayList, interfaceC3327m0, this.f16005a, iMax, arrayList3), 4, null);
    }
}

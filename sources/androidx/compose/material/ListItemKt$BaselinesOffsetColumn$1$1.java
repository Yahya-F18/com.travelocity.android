package androidx.compose.material;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;

/* compiled from: ListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class ListItemKt$BaselinesOffsetColumn$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ List<C42759h> f13847a;

    /* compiled from: ListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.ListItemKt$BaselinesOffsetColumn$1$1$a */
    public static final class C2673a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC3298c1> f13848d;

        /* renamed from: e */
        public final /* synthetic */ Integer[] f13849e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2673a(List<? extends AbstractC3298c1> list, Integer[] numArr) {
            super(1);
            this.f13848d = list;
            this.f13849e = numArr;
        }

        /* renamed from: a */
        public final void m10541a(@NotNull AbstractC3298c1.a aVar) {
            List<AbstractC3298c1> list = this.f13848d;
            Integer[] numArr = this.f13849e;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                AbstractC3298c1.a.m14006m(aVar, list.get(i14), 0, numArr[i14].intValue(), 0.0f, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10541a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        int i14;
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, Integer.MAX_VALUE, 3, null);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            arrayList.add(list.get(i15).mo14089Y0(jM134719d));
        }
        int size2 = arrayList.size();
        Integer numValueOf = 0;
        for (int i16 = 0; i16 < size2; i16++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((AbstractC3298c1) arrayList.get(i16)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()));
        }
        int iIntValue = numValueOf.intValue();
        int size3 = arrayList.size();
        Integer[] numArr = new Integer[size3];
        for (int i17 = 0; i17 < size3; i17++) {
            numArr[i17] = 0;
        }
        List<C42759h> list2 = this.f13847a;
        int size4 = arrayList.size();
        int i18 = 0;
        for (int i19 = 0; i19 < size4; i19++) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) arrayList.get(i19);
            if (i19 > 0) {
                int i24 = i19 - 1;
                i14 = ((AbstractC3298c1) arrayList.get(i24)).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - ((AbstractC3298c1) arrayList.get(i24)).mo14137Z0(C3293b.m13970b());
            } else {
                i14 = 0;
            }
            int iMax = Math.max(0, (interfaceC3327m0.mo6757S0(list2.get(i19).m134769v()) - abstractC3298c1.mo14137Z0(C3293b.m13969a())) - i14);
            numArr[i19] = Integer.valueOf(iMax + i18);
            i18 += iMax + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iIntValue, i18, null, new C2673a(arrayList, numArr), 4, null);
    }
}

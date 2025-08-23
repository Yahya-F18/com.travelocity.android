package androidx.compose.material3;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: TimePicker.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class TimePickerKt$CircularLayout$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ float f16394a;

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.TimePickerKt$CircularLayout$1$1$a */
    public static final class C2916a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16395d;

        /* renamed from: e */
        public final /* synthetic */ List<AbstractC3298c1> f16396e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f16397f;

        /* renamed from: g */
        public final /* synthetic */ long f16398g;

        /* renamed from: h */
        public final /* synthetic */ float f16399h;

        /* renamed from: i */
        public final /* synthetic */ float f16400i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2916a(AbstractC3298c1 abstractC3298c1, List<? extends AbstractC3298c1> list, AbstractC3298c1 abstractC3298c12, long j14, float f14, float f15) {
            super(1);
            this.f16395d = abstractC3298c1;
            this.f16396e = list;
            this.f16397f = abstractC3298c12;
            this.f16398g = j14;
            this.f16399h = f14;
            this.f16400i = f15;
        }

        /* renamed from: a */
        public final void m11516a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1 abstractC3298c1 = this.f16395d;
            if (abstractC3298c1 != null) {
                AbstractC3298c1.a.m14004i(aVar, abstractC3298c1, 0, 0, 0.0f, 4, null);
            }
            List<AbstractC3298c1> list = this.f16396e;
            long j14 = this.f16398g;
            float f14 = this.f16399h;
            float f15 = this.f16400i;
            int size = list.size();
            int i14 = 0;
            while (i14 < size) {
                AbstractC3298c1 abstractC3298c12 = list.get(i14);
                double d14 = f14;
                double d15 = (i14 * f15) - 1.5707963267948966d;
                AbstractC3298c1.a.m14004i(aVar, abstractC3298c12, C38171b.m114354c((Math.cos(d15) * d14) + ((C42753b.m134727l(j14) / 2) - (abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2))), C38171b.m114354c((d14 * Math.sin(d15)) + ((C42753b.m134726k(j14) / 2) - (abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() / 2))), 0.0f, 4, null);
                i14++;
                list = list;
                j14 = j14;
            }
            AbstractC3298c1 abstractC3298c13 = this.f16397f;
            if (abstractC3298c13 != null) {
                AbstractC3298c1.a.m14004i(aVar, abstractC3298c13, (C42753b.m134729n(this.f16398g) - this.f16397f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (C42753b.m134728m(this.f16398g) - this.f16397f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11516a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        InterfaceC3318j0 interfaceC3318j0;
        InterfaceC3318j0 interfaceC3318j02;
        float fMo6765w1 = interfaceC3327m0.mo6765w1(this.f16394a);
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3318j0 interfaceC3318j03 = list.get(i15);
            InterfaceC3318j0 interfaceC3318j04 = interfaceC3318j03;
            if (C3352y.m14164a(interfaceC3318j04) != EnumC3001u.Selector && C3352y.m14164a(interfaceC3318j04) != EnumC3001u.InnerCircle) {
                arrayList.add(interfaceC3318j03);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i16 = 0; i16 < size2; i16++) {
            arrayList2.add(((InterfaceC3318j0) arrayList.get(i16)).mo14089Y0(jM134719d));
        }
        int size3 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size3) {
                interfaceC3318j0 = null;
                break;
            }
            interfaceC3318j0 = list.get(i17);
            if (C3352y.m14164a(interfaceC3318j0) == EnumC3001u.Selector) {
                break;
            }
            i17++;
        }
        InterfaceC3318j0 interfaceC3318j05 = interfaceC3318j0;
        int size4 = list.size();
        while (true) {
            if (i14 >= size4) {
                interfaceC3318j02 = null;
                break;
            }
            interfaceC3318j02 = list.get(i14);
            if (C3352y.m14164a(interfaceC3318j02) == EnumC3001u.InnerCircle) {
                break;
            }
            i14++;
        }
        InterfaceC3318j0 interfaceC3318j06 = interfaceC3318j02;
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134729n(j14), C42753b.m134728m(j14), null, new C2916a(interfaceC3318j05 != null ? interfaceC3318j05.mo14089Y0(jM134719d) : null, arrayList2, interfaceC3318j06 != null ? interfaceC3318j06.mo14089Y0(jM134719d) : null, j14, fMo6765w1, 6.2831855f / arrayList2.size()), 4, null);
    }
}

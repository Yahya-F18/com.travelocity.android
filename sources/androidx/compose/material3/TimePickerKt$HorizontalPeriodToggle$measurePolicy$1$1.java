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
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p394l0.C42559t;
import p396l2.C42753b;

/* compiled from: TimePicker.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* loaded from: classes.dex */
final class TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public static final TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1 f16401a = new TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1();

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1$a */
    public static final class C2917a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC3298c1> f16402d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f16403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2917a(List<? extends AbstractC3298c1> list, AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f16402d = list;
            this.f16403e = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m11517a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f16402d.get(0), 0, 0, 0.0f, 4, null);
            AbstractC3298c1.a.m14004i(aVar, this.f16402d.get(1), this.f16402d.get(0).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), 0, 0.0f, 4, null);
            AbstractC3298c1.a.m14004i(aVar, this.f16403e, this.f16402d.get(0).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() - (this.f16403e.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2), 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11517a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(i14);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "Spacer")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, interfaceC3327m0.mo6757S0(C42559t.f169553a.m134052a()), 0, 0, 12, null));
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    InterfaceC3318j0 interfaceC3318j02 = list.get(i15);
                    if (!Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "Spacer")) {
                        arrayList.add(interfaceC3318j02);
                    }
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size3 = arrayList.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    arrayList2.add(((InterfaceC3318j0) arrayList.get(i16)).mo14089Y0(C42753b.m134719d(j14, 0, C42753b.m134727l(j14) / 2, 0, 0, 12, null)));
                }
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134727l(j14), C42753b.m134726k(j14), null, new C2917a(arrayList2, abstractC3298c1Mo14089Y0), 4, null);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}

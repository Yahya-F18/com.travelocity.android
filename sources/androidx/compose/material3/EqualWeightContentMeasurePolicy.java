package androidx.compose.material3;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: ExpressiveNavigationBar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"Landroidx/compose/material3/EqualWeightContentMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "<init>", "()V", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class EqualWeightContentMeasurePolicy implements InterfaceC3321k0 {

    /* compiled from: ExpressiveNavigationBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.EqualWeightContentMeasurePolicy$b */
    public static final class C2854b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC3298c1> f16035d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2854b(List<? extends AbstractC3298c1> list) {
            super(1);
            this.f16035d = list;
        }

        /* renamed from: a */
        public final void m11396a(@NotNull AbstractC3298c1.a aVar) {
            List<AbstractC3298c1> list = this.f16035d;
            int size = list.size();
            int i14 = 0;
            int i15 = 0;
            while (i14 < size) {
                AbstractC3298c1 abstractC3298c1 = list.get(i14);
                AbstractC3298c1.a aVar2 = aVar;
                AbstractC3298c1.a.m14006m(aVar2, abstractC3298c1, i15, 0, 0.0f, 4, null);
                i15 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
                i14++;
                aVar = aVar2;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11396a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        ArrayList arrayList;
        int iM134727l = C42753b.m134727l(j14);
        int iM134728m = C42753b.m134728m(j14);
        int size = list.size();
        if (size < 1) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134727l, iM134728m, null, C2853a.f16034d, 4, null);
        }
        int i14 = 0;
        if (C42753b.m134723h(j14)) {
            int i15 = iM134727l / size;
            int size2 = list.size();
            for (int i16 = 0; i16 < size2; i16++) {
                int iMo14136o0 = list.get(i16).mo14136o0(i15);
                if (iM134728m < iMo14136o0) {
                    iM134728m = C41123b.m123974l(iMo14136o0, C42753b.m134726k(j14));
                }
            }
            ArrayList arrayList2 = new ArrayList(list.size());
            int size3 = list.size();
            while (i14 < size3) {
                arrayList2.add(list.get(i14).mo14089Y0(C42754c.m134745g(j14, C42753b.INSTANCE.m134736c(i15, iM134728m))));
                i14++;
            }
            arrayList = arrayList2;
        } else {
            arrayList = new ArrayList(list.size());
            int size4 = list.size();
            while (i14 < size4) {
                arrayList.add(list.get(i14).mo14089Y0(C42754c.m134745g(j14, C42753b.INSTANCE.m134737d(iM134728m))));
                i14++;
            }
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134727l, iM134728m, null, new C2854b(arrayList), 4, null);
    }

    /* compiled from: ExpressiveNavigationBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.EqualWeightContentMeasurePolicy$a */
    public static final class C2853a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final C2853a f16034d = new C2853a();

        public C2853a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11395a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m11395a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}

package androidx.compose.foundation.text;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42766o;

/* compiled from: BasicText.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0010\u001a\u00020\u000f*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/text/TextMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "", "Ld1/i;", "placements", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class TextMeasurePolicy implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> shouldMeasureLinks;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<List<C21063i>> placements;

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.TextMeasurePolicy$a */
    public static final class C2362a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Pair<AbstractC3298c1, C42765n>> f12016d;

        /* renamed from: e */
        public final /* synthetic */ List<Pair<AbstractC3298c1, Function0<C42765n>>> f12017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2362a(List<? extends Pair<? extends AbstractC3298c1, C42765n>> list, List<? extends Pair<? extends AbstractC3298c1, ? extends Function0<C42765n>>> list2) {
            super(1);
            this.f12016d = list;
            this.f12017e = list2;
        }

        /* renamed from: a */
        public final void m8845a(@NotNull AbstractC3298c1.a aVar) {
            List<Pair<AbstractC3298c1, C42765n>> list = this.f12016d;
            if (list != null) {
                int size = list.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Pair<AbstractC3298c1, C42765n> pair = list.get(i14);
                    AbstractC3298c1.a.m14005k(aVar, pair.m122967a(), pair.m122968b().getPackedValue(), 0.0f, 2, null);
                }
            }
            List<Pair<AbstractC3298c1, Function0<C42765n>>> list2 = this.f12017e;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    Pair<AbstractC3298c1, Function0<C42765n>> pair2 = list2.get(i15);
                    AbstractC3298c1 abstractC3298c1M122967a = pair2.m122967a();
                    Function0<C42765n> function0M122968b = pair2.m122968b();
                    AbstractC3298c1.a.m14005k(aVar, abstractC3298c1M122967a, function0M122968b != null ? function0M122968b.invoke().getPackedValue() : C42765n.INSTANCE.m134818a(), 0.0f, 2, null);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8845a(aVar);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextMeasurePolicy(@NotNull Function0<Boolean> function0, @NotNull Function0<? extends List<C21063i>> function02) {
        this.shouldMeasureLinks = function0;
        this.placements = function02;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(i14);
            if (!(interfaceC3318j0.getParentData() instanceof TextRangeLayoutModifier)) {
                arrayList.add(interfaceC3318j0);
            }
        }
        List<C21063i> listInvoke = this.placements.invoke();
        ArrayList arrayList2 = null;
        if (listInvoke != null) {
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            for (int i15 = 0; i15 < size2; i15++) {
                C21063i c21063i = listInvoke.get(i15);
                Pair pair = c21063i != null ? new Pair(((InterfaceC3318j0) arrayList.get(i15)).mo14089Y0(C42754c.m134740b(0, (int) Math.floor(c21063i.m61937v()), 0, (int) Math.floor(c21063i.m61929n()), 5, null)), C42765n.m134802b(C42766o.m134819a(Math.round(c21063i.m61930o()), Math.round(c21063i.m61933r())))) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i16 = 0; i16 < size3; i16++) {
            InterfaceC3318j0 interfaceC3318j02 = list.get(i16);
            if (interfaceC3318j02.getParentData() instanceof TextRangeLayoutModifier) {
                arrayList4.add(interfaceC3318j02);
            }
        }
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134727l(j14), C42753b.m134726k(j14), null, new C2362a(arrayList2, C2373d.m8951j(arrayList4, this.shouldMeasureLinks)), 4, null);
    }
}

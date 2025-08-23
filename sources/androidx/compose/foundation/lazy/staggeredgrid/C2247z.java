package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.C2152b0;
import androidx.compose.foundation.lazy.layout.C2187t;
import androidx.compose.foundation.lazy.layout.InterfaceC2185s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.C53473n2;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84454k;

/* compiled from: LazyStaggeredGridScrollPosition.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%RD\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R$\u0010\u001c\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R+\u0010\u0016\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R$\u0010\u0013\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b0\u0010*R+\u0010\u0017\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u0016\u00106\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00107R\u0017\u0010<\u001a\u0002098\u0006¢\u0006\f\n\u0004\b\u0018\u0010:\u001a\u0004\b1\u0010;¨\u0006="}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/z;", "", "", "initialIndices", "initialOffsets", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "targetIndex", "laneCount", "fillIndices", "<init>", "([I[ILkotlin/jvm/functions/Function2;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", "measureResult", "", "l", "(Landroidx/compose/foundation/lazy/staggeredgrid/v;)V", "scrollOffsets", "m", "([I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "h", "(II)V", "Landroidx/compose/foundation/lazy/layout/s;", "itemProvider", "indices", "n", "(Landroidx/compose/foundation/lazy/layout/s;[I)[I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([I)I", "offsets", "b", "([I[I)I", "k", "([I[I)V", "Lkotlin/jvm/functions/Function2;", "<set-?>", "[I", "d", "()[I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/f1;", "()I", "i", "(I)V", "g", "e", PhoneLaunchActivity.TAG, "j", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/b0;", "Landroidx/compose/foundation/lazy/layout/b0;", "()Landroidx/compose/foundation/lazy/layout/b0;", "nearestRangeState", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.z */
/* loaded from: classes.dex */
public final class C2247z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, Integer, int[]> fillIndices;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] indices;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 index;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public int[] scrollOffsets;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 scrollOffset;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hadFirstNotEmptyLayout;

    /* renamed from: g, reason: from kotlin metadata */
    public Object lastKnownFirstItemKey;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C2152b0 nearestRangeState;

    /* JADX WARN: Multi-variable type inference failed */
    public C2247z(@NotNull int[] iArr, @NotNull int[] iArr2, @NotNull Function2<? super Integer, ? super Integer, int[]> function2) {
        this.fillIndices = function2;
        this.indices = iArr;
        this.index = C53473n2.m167575a(m8423a(iArr));
        this.scrollOffsets = iArr2;
        this.scrollOffset = C53473n2.m167575a(m8424b(iArr, iArr2));
        Integer numM123212J0 = ArraysKt___ArraysKt.m123212J0(iArr);
        this.nearestRangeState = new C2152b0(numM123212J0 != null ? numM123212J0.intValue() : 0, 90, 200);
    }

    /* renamed from: a */
    public final int m8423a(int[] indices) {
        int i14 = Integer.MAX_VALUE;
        for (int i15 : indices) {
            if (i15 <= 0) {
                return 0;
            }
            if (i14 > i15) {
                i14 = i15;
            }
        }
        if (i14 == Integer.MAX_VALUE) {
            return 0;
        }
        return i14;
    }

    /* renamed from: b */
    public final int m8424b(int[] indices, int[] offsets) {
        int iM8423a = m8423a(indices);
        int length = offsets.length;
        int iMin = Integer.MAX_VALUE;
        for (int i14 = 0; i14 < length; i14++) {
            if (indices[i14] == iM8423a) {
                iMin = Math.min(iMin, offsets[i14]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    /* renamed from: c */
    public final int m8425c() {
        return this.index.getIntValue();
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final int[] getIndices() {
        return this.indices;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C2152b0 getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* renamed from: f */
    public final int m8428f() {
        return this.scrollOffset.getIntValue();
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final int[] getScrollOffsets() {
        return this.scrollOffsets;
    }

    /* renamed from: h */
    public final void m8430h(int index, int scrollOffset) {
        int[] iArrInvoke = this.fillIndices.invoke(Integer.valueOf(index), Integer.valueOf(this.indices.length));
        int length = iArrInvoke.length;
        int[] iArr = new int[length];
        for (int i14 = 0; i14 < length; i14++) {
            iArr[i14] = scrollOffset;
        }
        m8433k(iArrInvoke, iArr);
        this.nearestRangeState.m8014s(index);
        this.lastKnownFirstItemKey = null;
    }

    /* renamed from: i */
    public final void m8431i(int i14) {
        this.index.setIntValue(i14);
    }

    /* renamed from: j */
    public final void m8432j(int i14) {
        this.scrollOffset.setIntValue(i14);
    }

    /* renamed from: k */
    public final void m8433k(int[] indices, int[] offsets) {
        this.indices = indices;
        m8431i(m8423a(indices));
        this.scrollOffsets = offsets;
        m8432j(m8424b(indices, offsets));
    }

    /* renamed from: l */
    public final void m8434l(@NotNull C2243v measureResult) {
        C2245x c2245x;
        int iM8423a = m8423a(measureResult.getFirstVisibleItemIndices());
        List<C2245x> listMo8351h = measureResult.mo8351h();
        int size = listMo8351h.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                c2245x = null;
                break;
            }
            c2245x = listMo8351h.get(i14);
            if (c2245x.getIndex() == iM8423a) {
                break;
            } else {
                i14++;
            }
        }
        C2245x c2245x2 = c2245x;
        this.lastKnownFirstItemKey = c2245x2 != null ? c2245x2.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String() : null;
        this.nearestRangeState.m8014s(iM8423a);
        if (this.hadFirstNotEmptyLayout || measureResult.getTotalItemsCount() > 0) {
            this.hadFirstNotEmptyLayout = true;
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                m8433k(measureResult.getFirstVisibleItemIndices(), measureResult.getFirstVisibleItemScrollOffsets());
                Unit unit = Unit.f159932a;
            } finally {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            }
        }
    }

    /* renamed from: m */
    public final void m8435m(@NotNull int[] scrollOffsets) {
        this.scrollOffsets = scrollOffsets;
        m8432j(m8424b(this.indices, scrollOffsets));
    }

    @NotNull
    /* renamed from: n */
    public final int[] m8436n(@NotNull InterfaceC2185s itemProvider, @NotNull int[] indices) {
        Object obj = this.lastKnownFirstItemKey;
        Integer numM123253e0 = ArraysKt___ArraysKt.m123253e0(indices, 0);
        int iM8207a = C2187t.m8207a(itemProvider, obj, numM123253e0 != null ? numM123253e0.intValue() : 0);
        if (ArraysKt___ArraysKt.m123217M(indices, iM8207a)) {
            return indices;
        }
        this.nearestRangeState.m8014s(iM8207a);
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            int[] iArrInvoke = this.fillIndices.invoke(Integer.valueOf(iM8207a), Integer.valueOf(indices.length));
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            this.indices = iArrInvoke;
            m8431i(m8423a(iArrInvoke));
            return iArrInvoke;
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }
}

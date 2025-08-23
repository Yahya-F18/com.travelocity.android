package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.C2176n0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42757f;
import p396l2.C42769r;
import xv3.C84107p0;

/* compiled from: LazyStaggeredGridMeasureResult.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\" \u0010\u000f\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/q;", "", "itemIndex", "Landroidx/compose/foundation/lazy/staggeredgrid/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/q;I)Landroidx/compose/foundation/lazy/staggeredgrid/i;", "", "[I", "EmptyArray", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", "b", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", "()Landroidx/compose/foundation/lazy/staggeredgrid/v;", "getEmptyLazyStaggeredGridLayoutInfo$annotations", "()V", "EmptyLazyStaggeredGridLayoutInfo", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.w */
/* loaded from: classes.dex */
public final class C2244w {

    /* renamed from: a */
    @NotNull
    public static final int[] f11251a;

    /* renamed from: b */
    @NotNull
    public static final C2243v f11252b;

    /* compiled from: LazyStaggeredGridMeasureResult.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/i;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.w$b */
    public static final class b extends Lambda implements Function1<InterfaceC2230i, Integer> {

        /* renamed from: d */
        public final /* synthetic */ int f11256d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14) {
            super(1);
            this.f11256d = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull InterfaceC2230i interfaceC2230i) {
            return Integer.valueOf(interfaceC2230i.getIndex() - this.f11256d);
        }
    }

    static {
        int[] iArr = new int[0];
        f11251a = iArr;
        f11252b = new C2243v(iArr, iArr, 0.0f, new a(), false, false, false, new C2219c0(iArr, iArr), new C2221d0(new C2176n0()), C42757f.m134756b(1.0f, 0.0f, 2, null), 0, C41063f.m123527n(), C42769r.INSTANCE.m134850a(), 0, 0, 0, 0, 0, C84107p0.m264714a(EmptyCoroutineContext.f160155d), null);
    }

    /* renamed from: a */
    public static final InterfaceC2230i m8409a(@NotNull InterfaceC2238q interfaceC2238q, int i14) {
        if (interfaceC2238q.mo8351h().isEmpty()) {
            return null;
        }
        int index = ((InterfaceC2230i) CollectionsKt.m123361v0(interfaceC2238q.mo8351h())).getIndex();
        if (i14 > ((InterfaceC2230i) CollectionsKt.m123304G0(interfaceC2238q.mo8351h())).getIndex() || index > i14) {
            return null;
        }
        return (InterfaceC2230i) CollectionsKt.m123365x0(interfaceC2238q.mo8351h(), C41063f.m123525l(interfaceC2238q.mo8351h(), 0, 0, new b(i14), 3, null));
    }

    @NotNull
    /* renamed from: b */
    public static final C2243v m8410b() {
        return f11252b;
    }

    /* compiled from: LazyStaggeredGridMeasureResult.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"androidx/compose/foundation/lazy/staggeredgrid/w$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.w$a */
    public static final class a implements InterfaceC3324l0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<AbstractC3290a, Integer> alignmentLines = C41077t.m123590j();

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getHeight, reason: from getter */
        public int getF18745b() {
            return this.height;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getWidth, reason: from getter */
        public int getF18744a() {
            return this.width;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
        }
    }
}

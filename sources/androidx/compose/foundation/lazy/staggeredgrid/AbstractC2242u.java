package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.InterfaceC2150a0;
import androidx.compose.foundation.lazy.layout.InterfaceC2191v;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: LazyStaggeredGridMeasure.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JR\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010'R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/u;", "Landroidx/compose/foundation/lazy/layout/a0;", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "", "isVertical", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/x;", "measureScope", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "resolvedSlots", "<init>", "(ZLandroidx/compose/foundation/lazy/staggeredgrid/j;Landroidx/compose/foundation/lazy/layout/x;Landroidx/compose/foundation/lazy/staggeredgrid/c0;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Landroidx/compose/foundation/lazy/staggeredgrid/f0;", "span", "e", "(IJ)Landroidx/compose/foundation/lazy/staggeredgrid/x;", "lane", "Ll2/b;", "constraints", "d", "(IIIJ)Landroidx/compose/foundation/lazy/staggeredgrid/x;", "", Element.JSON_PROPERTY_KEY, "contentType", "", "Landroidx/compose/ui/layout/c1;", "placeables", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/x;", "slot", "b", "(II)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "Landroidx/compose/foundation/lazy/layout/x;", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "Landroidx/compose/foundation/lazy/layout/v;", PhoneLaunchActivity.TAG, "()Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.u */
/* loaded from: classes.dex */
public abstract class AbstractC2242u implements InterfaceC2150a0<C2245x> {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2231j itemProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2195x measureScope;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2219c0 resolvedSlots;

    public AbstractC2242u(boolean z14, @NotNull InterfaceC2231j interfaceC2231j, @NotNull InterfaceC2195x interfaceC2195x, @NotNull C2219c0 c2219c0) {
        this.isVertical = z14;
        this.itemProvider = interfaceC2231j;
        this.measureScope = interfaceC2195x;
        this.resolvedSlots = c2219c0;
    }

    /* renamed from: b */
    public final long m8395b(int slot, int span) {
        int i14;
        if (span == 1) {
            i14 = this.resolvedSlots.getSizes()[slot];
        } else {
            int i15 = this.resolvedSlots.getPositions()[slot];
            int i16 = (slot + span) - 1;
            i14 = (this.resolvedSlots.getPositions()[i16] + this.resolvedSlots.getSizes()[i16]) - i15;
        }
        return this.isVertical ? C42753b.INSTANCE.m134738e(i14) : C42753b.INSTANCE.m134737d(i14);
    }

    @NotNull
    /* renamed from: c */
    public abstract C2245x mo8372c(int index, int lane, int span, @NotNull Object key, Object contentType, @NotNull List<? extends AbstractC3298c1> placeables, long constraints);

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2150a0
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2245x mo7951a(int index, int lane, int span, long constraints) {
        return mo8372c(index, lane, span, this.itemProvider.mo7894c(index), this.itemProvider.mo7895d(index), this.measureScope.mo8217S(index, constraints), constraints);
    }

    @NotNull
    /* renamed from: e */
    public final C2245x m8397e(int index, long span) {
        Object objMo7894c = this.itemProvider.mo7894c(index);
        Object objMo7895d = this.itemProvider.mo7895d(index);
        int length = this.resolvedSlots.getSizes().length;
        int i14 = (int) (span >> 32);
        int iM123974l = C41123b.m123974l(i14, length - 1);
        int iM123974l2 = C41123b.m123974l(((int) (span & 4294967295L)) - i14, length - iM123974l);
        long jM8395b = m8395b(iM123974l, iM123974l2);
        return mo8372c(index, iM123974l, iM123974l2, objMo7894c, objMo7895d, this.measureScope.mo8217S(index, jM8395b), jM8395b);
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC2191v m8398f() {
        return this.itemProvider.mo8320a();
    }
}

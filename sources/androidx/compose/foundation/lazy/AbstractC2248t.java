package androidx.compose.foundation.lazy;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: LazyListMeasuredItemProvider.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u001d\u0010#\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010'\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, m122960d2 = {"Landroidx/compose/foundation/lazy/t;", "Landroidx/compose/foundation/lazy/layout/a0;", "Landroidx/compose/foundation/lazy/s;", "Ll2/b;", "constraints", "", "isVertical", "Landroidx/compose/foundation/lazy/m;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/x;", "measureScope", "<init>", "(JZLandroidx/compose/foundation/lazy/m;Landroidx/compose/foundation/lazy/layout/x;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "lane", "span", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIIJ)Landroidx/compose/foundation/lazy/s;", "d", "(IJ)Landroidx/compose/foundation/lazy/s;", "", Element.JSON_PROPERTY_KEY, "contentType", "", "Landroidx/compose/ui/layout/c1;", "placeables", "b", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/m;", "Landroidx/compose/foundation/lazy/layout/x;", "J", PhoneLaunchActivity.TAG, "()J", "childConstraints", "Landroidx/compose/foundation/lazy/layout/v;", "g", "()Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.t */
/* loaded from: classes.dex */
public abstract class AbstractC2248t implements InterfaceC2150a0<C2206s> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2200m itemProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2195x measureScope;

    /* renamed from: c, reason: from kotlin metadata */
    public final long childConstraints;

    public /* synthetic */ AbstractC2248t(long j14, boolean z14, InterfaceC2200m interfaceC2200m, InterfaceC2195x interfaceC2195x, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, z14, interfaceC2200m, interfaceC2195x);
    }

    /* renamed from: e */
    public static /* synthetic */ C2206s m8437e(AbstractC2248t abstractC2248t, int i14, long j14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if ((i15 & 2) != 0) {
            j14 = abstractC2248t.childConstraints;
        }
        return abstractC2248t.m8439d(i14, j14);
    }

    @NotNull
    /* renamed from: b */
    public abstract C2206s mo8236b(int index, @NotNull Object key, Object contentType, @NotNull List<? extends AbstractC3298c1> placeables, long constraints);

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2150a0
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2206s mo7951a(int index, int lane, int span, long constraints) {
        return m8439d(index, constraints);
    }

    @NotNull
    /* renamed from: d */
    public final C2206s m8439d(int index, long constraints) {
        return mo8236b(index, this.itemProvider.mo7894c(index), this.itemProvider.mo7895d(index), this.measureScope.mo8217S(index, constraints), constraints);
    }

    /* renamed from: f, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC2191v m8441g() {
        return this.itemProvider.mo8225a();
    }

    public AbstractC2248t(long j14, boolean z14, InterfaceC2200m interfaceC2200m, InterfaceC2195x interfaceC2195x) {
        this.itemProvider = interfaceC2200m;
        this.measureScope = interfaceC2195x;
        this.childConstraints = C42754c.m134740b(0, z14 ? C42753b.m134727l(j14) : Integer.MAX_VALUE, 0, z14 ? Integer.MAX_VALUE : C42753b.m134726k(j14), 5, null);
    }
}

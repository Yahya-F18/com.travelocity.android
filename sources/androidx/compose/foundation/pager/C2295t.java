package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3310g1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42770s;
import p794z.InterfaceC86420k;
import xv3.InterfaceC84103o0;

/* compiled from: PagerMeasureResult.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b1\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BÁ\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b/\u0010.R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b'\u00104R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b6\u0010.R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u00108\u001a\u0004\b5\u00109R\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b:\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\b>\u0010=R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010,\u001a\u0004\bE\u0010.\"\u0004\bF\u0010GR\"\u0010\u0016\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00108\u001a\u0004\bH\u00109\"\u0004\bI\u0010JR\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b2\u0010MR\u0017\u0010\u001a\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b>\u00108\u001a\u0004\bN\u00109R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\bO\u0010*R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b<\u0010(\u001a\u0004\bP\u0010*R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bE\u0010Q\u001a\u0004\bK\u0010RR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u00060S8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bX\u0010.R'\u0010_\u001a\u0015\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020!\u0018\u00010Z¢\u0006\u0002\b\\8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b`\u0010.R\u001a\u0010d\u001a\u00020b8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b+\u0010cR\u0014\u0010e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0011\u0010f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bD\u00109\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006g"}, m122960d2 = {"Landroidx/compose/foundation/pager/t;", "Landroidx/compose/foundation/pager/m;", "Landroidx/compose/ui/layout/l0;", "", "Landroidx/compose/foundation/pager/d;", "visiblePagesInfo", "", "pageSize", "pageSpacing", "afterContentPadding", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "viewportStartOffset", "viewportEndOffset", "", "reverseLayout", "beyondViewportPageCount", "firstVisiblePage", "currentPage", "", "currentPageOffsetFraction", "firstVisiblePageScrollOffset", "canScrollForward", "Lz/k;", "snapPosition", "measureResult", "remeasureNeeded", "extraPagesBefore", "extraPagesAfter", "Lxv3/o0;", "coroutineScope", "<init>", "(Ljava/util/List;IIILandroidx/compose/foundation/gestures/c0;IIZILandroidx/compose/foundation/pager/d;Landroidx/compose/foundation/pager/d;FIZLz/k;Landroidx/compose/ui/layout/l0;ZLjava/util/List;Ljava/util/List;Lxv3/o0;)V", "", "x", "()V", "delta", "t", "(I)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "j", "()Ljava/util/List;", "b", "I", "h", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "d", "e", "Landroidx/compose/foundation/gestures/c0;", "()Landroidx/compose/foundation/gestures/c0;", PhoneLaunchActivity.TAG, "g", "i", "Z", "()Z", "l", "Landroidx/compose/foundation/pager/d;", "r", "()Landroidx/compose/foundation/pager/d;", "p", "F", "q", "()F", "setCurrentPageOffsetFraction", "(F)V", "m", "s", "setFirstVisiblePageScrollOffset", "(I)V", "n", "setCanScrollForward", "(Z)V", "o", "Lz/k;", "()Lz/k;", "getRemeasureNeeded", "getExtraPagesBefore", "getExtraPagesAfter", "Lxv3/o0;", "()Lxv3/o0;", "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "Ll2/r;", "()J", "viewportSize", "beforeContentPadding", "canScrollBackward", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.t */
/* loaded from: classes.dex */
public final class C2295t implements InterfaceC2288m, InterfaceC3324l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<C2279d> visiblePagesInfo;

    /* renamed from: b, reason: from kotlin metadata */
    public final int pageSize;

    /* renamed from: c, reason: from kotlin metadata */
    public final int pageSpacing;

    /* renamed from: d, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC1906c0 orientation;

    /* renamed from: f, reason: from kotlin metadata */
    public final int viewportStartOffset;

    /* renamed from: g, reason: from kotlin metadata */
    public final int viewportEndOffset;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean reverseLayout;

    /* renamed from: i, reason: from kotlin metadata */
    public final int beyondViewportPageCount;

    /* renamed from: j, reason: from kotlin metadata */
    public final C2279d firstVisiblePage;

    /* renamed from: k, reason: from kotlin metadata */
    public final C2279d currentPage;

    /* renamed from: l, reason: from kotlin metadata */
    public float currentPageOffsetFraction;

    /* renamed from: m, reason: from kotlin metadata */
    public int firstVisiblePageScrollOffset;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean canScrollForward;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC86420k snapPosition;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean remeasureNeeded;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final List<C2279d> extraPagesBefore;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<C2279d> extraPagesAfter;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC3324l0 f11618t;

    public C2295t(@NotNull List<C2279d> list, int i14, int i15, int i16, @NotNull EnumC1906c0 enumC1906c0, int i17, int i18, boolean z14, int i19, C2279d c2279d, C2279d c2279d2, float f14, int i24, boolean z15, @NotNull InterfaceC86420k interfaceC86420k, @NotNull InterfaceC3324l0 interfaceC3324l0, boolean z16, @NotNull List<C2279d> list2, @NotNull List<C2279d> list3, @NotNull InterfaceC84103o0 interfaceC84103o0) {
        this.visiblePagesInfo = list;
        this.pageSize = i14;
        this.pageSpacing = i15;
        this.afterContentPadding = i16;
        this.orientation = enumC1906c0;
        this.viewportStartOffset = i17;
        this.viewportEndOffset = i18;
        this.reverseLayout = z14;
        this.beyondViewportPageCount = i19;
        this.firstVisiblePage = c2279d;
        this.currentPage = c2279d2;
        this.currentPageOffsetFraction = f14;
        this.firstVisiblePageScrollOffset = i24;
        this.canScrollForward = z15;
        this.snapPosition = interfaceC86420k;
        this.remeasureNeeded = z16;
        this.extraPagesBefore = list2;
        this.extraPagesAfter = list3;
        this.coroutineScope = interfaceC84103o0;
        this.f11618t = interfaceC3324l0;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC1906c0 getOrientation() {
        return this.orientation;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: b */
    public long mo8575b() {
        return C42770s.m134851a(getWidth(), getHeight());
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: c, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: d */
    public int mo8577d() {
        return -getViewportStartOffset();
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    @NotNull
    /* renamed from: e, reason: from getter */
    public InterfaceC86420k getSnapPosition() {
        return this.snapPosition;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: f, reason: from getter */
    public boolean getReverseLayout() {
        return this.reverseLayout;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: g, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    public int getHeight() {
        return this.f11618t.getHeight();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    public int getWidth() {
        return this.f11618t.getWidth();
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: h, reason: from getter */
    public int getPageSize() {
        return this.pageSize;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: i, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    @NotNull
    /* renamed from: j */
    public List<C2279d> mo8583j() {
        return this.visiblePagesInfo;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: k, reason: from getter */
    public int getPageSpacing() {
        return this.pageSpacing;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2288m
    /* renamed from: l, reason: from getter */
    public int getBeyondViewportPageCount() {
        return this.beyondViewportPageCount;
    }

    /* renamed from: m */
    public final boolean m8606m() {
        C2279d c2279d = this.firstVisiblePage;
        return ((c2279d != null ? c2279d.getIndex() : 0) == 0 && this.firstVisiblePageScrollOffset == 0) ? false : true;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    /* renamed from: p, reason: from getter */
    public final C2279d getCurrentPage() {
        return this.currentPage;
    }

    /* renamed from: q, reason: from getter */
    public final float getCurrentPageOffsetFraction() {
        return this.currentPageOffsetFraction;
    }

    /* renamed from: r, reason: from getter */
    public final C2279d getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* renamed from: s, reason: from getter */
    public final int getFirstVisiblePageScrollOffset() {
        return this.firstVisiblePageScrollOffset;
    }

    /* renamed from: t */
    public final boolean m8613t(int delta) {
        int i14;
        int pageSize = getPageSize() + getPageSpacing();
        if (!this.remeasureNeeded && !mo8583j().isEmpty() && this.firstVisiblePage != null && (i14 = this.firstVisiblePageScrollOffset - delta) >= 0 && i14 < pageSize) {
            float f14 = pageSize != 0 ? delta / pageSize : 0.0f;
            float f15 = this.currentPageOffsetFraction - f14;
            if (this.currentPage != null && f15 < 0.5f && f15 > -0.5f) {
                C2279d c2279d = (C2279d) CollectionsKt.m123361v0(mo8583j());
                C2279d c2279d2 = (C2279d) CollectionsKt.m123304G0(mo8583j());
                if (delta >= 0 ? Math.min(getViewportStartOffset() - c2279d.getOffset(), getViewportEndOffset() - c2279d2.getOffset()) > delta : Math.min((c2279d.getOffset() + pageSize) - getViewportStartOffset(), (c2279d2.getOffset() + pageSize) - getViewportEndOffset()) > (-delta)) {
                    this.currentPageOffsetFraction -= f14;
                    this.firstVisiblePageScrollOffset -= delta;
                    List<C2279d> listMo8583j = mo8583j();
                    int size = listMo8583j.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        listMo8583j.get(i15).m8551a(delta);
                    }
                    List<C2279d> list = this.extraPagesBefore;
                    int size2 = list.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        list.get(i16).m8551a(delta);
                    }
                    List<C2279d> list2 = this.extraPagesAfter;
                    int size3 = list2.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        list2.get(i17).m8551a(delta);
                    }
                    if (!this.canScrollForward && delta > 0) {
                        this.canScrollForward = true;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    @NotNull
    /* renamed from: v */
    public Map<AbstractC3290a, Integer> mo7684v() {
        return this.f11618t.mo7684v();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: w */
    public Function1<InterfaceC3310g1, Unit> mo7685w() {
        return this.f11618t.mo7685w();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: x */
    public void mo7686x() {
        this.f11618t.mo7686x();
    }

    public /* synthetic */ C2295t(List list, int i14, int i15, int i16, EnumC1906c0 enumC1906c0, int i17, int i18, boolean z14, int i19, C2279d c2279d, C2279d c2279d2, float f14, int i24, boolean z15, InterfaceC86420k interfaceC86420k, InterfaceC3324l0 interfaceC3324l0, boolean z16, List list2, List list3, InterfaceC84103o0 interfaceC84103o0, int i25, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i14, i15, i16, enumC1906c0, i17, i18, z14, i19, c2279d, c2279d2, f14, i24, z15, interfaceC86420k, interfaceC3324l0, z16, (i25 & 131072) != 0 ? C41063f.m123527n() : list2, (i25 & 262144) != 0 ? C41063f.m123527n() : list3, interfaceC84103o0);
    }
}

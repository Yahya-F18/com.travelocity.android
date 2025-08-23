package androidx.compose.foundation.lazy;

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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import xv3.InterfaceC84103o0;

/* compiled from: LazyListMeasureResult.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b2\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u009f\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 H\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0007¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010:R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b@\u00104R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001d\u0010\u0013\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bE\u0010OR\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\bA\u0010.R\u001a\u0010\u0017\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010,\u001a\u0004\bI\u0010.R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010,\u001a\u0004\b=\u0010.R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u00102\u001a\u0004\bP\u00104R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010Q\u001a\u0004\b'\u0010RR\u001a\u0010\u001c\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b1\u0010.R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010,\u001a\u0004\b?\u0010.R \u0010W\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u00050S8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bX\u0010.R'\u0010_\u001a\u0015\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020 \u0018\u00010Z¢\u0006\u0002\b\\8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b`\u0010.R\u0011\u0010b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bM\u00104R\u001a\u0010d\u001a\u00020c8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b+\u0010LR\u0014\u0010e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006f"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "Landroidx/compose/foundation/lazy/q;", "Landroidx/compose/ui/layout/l0;", "Landroidx/compose/foundation/lazy/s;", "firstVisibleItem", "", "firstVisibleItemScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lxv3/o0;", "coroutineScope", "Ll2/d;", "density", "Ll2/b;", "childConstraints", "", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Landroidx/compose/foundation/lazy/s;IZFLandroidx/compose/ui/layout/l0;FZLxv3/o0;Ll2/d;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/c0;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "x", "()V", "delta", "updateAnimations", "r", "(IZ)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/s;", "o", "()Landroidx/compose/foundation/lazy/s;", "b", "I", "p", "()I", "setFirstVisibleItemScrollOffset", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "k", "()Z", "setCanScrollForward", "(Z)V", "d", "F", "getConsumedScroll", "()F", "setConsumedScroll", "(F)V", "e", "q", PhoneLaunchActivity.TAG, "getRemeasureNeeded", "g", "Lxv3/o0;", "m", "()Lxv3/o0;", "h", "Ll2/d;", "n", "()Ll2/d;", "i", "J", "l", "()J", "j", "Ljava/util/List;", "()Ljava/util/List;", "getReverseLayout", "Landroidx/compose/foundation/gestures/c0;", "()Landroidx/compose/foundation/gestures/c0;", "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "canScrollBackward", "Ll2/r;", "viewportSize", "beforeContentPadding", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LazyListMeasureResult implements InterfaceC2204q, InterfaceC3324l0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final C2206s firstVisibleItem;

    /* renamed from: b, reason: from kotlin metadata */
    public int firstVisibleItemScrollOffset;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean canScrollForward;

    /* renamed from: d, reason: from kotlin metadata */
    public float consumedScroll;

    /* renamed from: e, reason: from kotlin metadata */
    public final float scrollBackAmount;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean remeasureNeeded;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: i, reason: from kotlin metadata */
    public final long childConstraints;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<C2206s> visibleItemsInfo;

    /* renamed from: k, reason: from kotlin metadata */
    public final int viewportStartOffset;

    /* renamed from: l, reason: from kotlin metadata */
    public final int viewportEndOffset;

    /* renamed from: m, reason: from kotlin metadata */
    public final int totalItemsCount;

    /* renamed from: n, reason: from kotlin metadata */
    public final boolean reverseLayout;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final EnumC1906c0 orientation;

    /* renamed from: p, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: q, reason: from kotlin metadata */
    public final int mainAxisItemSpacing;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC3324l0 f10393r;

    public /* synthetic */ LazyListMeasureResult(C2206s c2206s, int i14, boolean z14, float f14, InterfaceC3324l0 interfaceC3324l0, float f15, boolean z15, InterfaceC84103o0 interfaceC84103o0, InterfaceC42755d interfaceC42755d, long j14, List list, int i15, int i16, int i17, boolean z16, EnumC1906c0 enumC1906c0, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2206s, i14, z14, f14, interfaceC3324l0, f15, z15, interfaceC84103o0, interfaceC42755d, j14, list, i15, i16, i17, z16, enumC1906c0, i18, i19);
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC1906c0 getOrientation() {
        return this.orientation;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: b */
    public long mo7667b() {
        return C42770s.m134851a(getF19146a(), getF19147b());
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: c, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: d */
    public int mo7669d() {
        return -getViewportStartOffset();
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: e, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: f, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: g, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: getHeight */
    public int getF19147b() {
        return this.f10393r.getF19147b();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: getWidth */
    public int getF19146a() {
        return this.f10393r.getF19146a();
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    @NotNull
    /* renamed from: h */
    public List<C2206s> mo7673h() {
        return this.visibleItemsInfo;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2204q
    /* renamed from: i, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    /* renamed from: j */
    public final boolean m7675j() {
        C2206s c2206s = this.firstVisibleItem;
        return ((c2206s != null ? c2206s.getIndex() : 0) == 0 && this.firstVisibleItemScrollOffset == 0) ? false : true;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* renamed from: l, reason: from getter */
    public final long getChildConstraints() {
        return this.childConstraints;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    /* renamed from: o, reason: from getter */
    public final C2206s getFirstVisibleItem() {
        return this.firstVisibleItem;
    }

    /* renamed from: p, reason: from getter */
    public final int getFirstVisibleItemScrollOffset() {
        return this.firstVisibleItemScrollOffset;
    }

    /* renamed from: q, reason: from getter */
    public final float getScrollBackAmount() {
        return this.scrollBackAmount;
    }

    /* renamed from: r */
    public final boolean m7683r(int delta, boolean updateAnimations) {
        C2206s c2206s;
        if (!this.remeasureNeeded && !mo7673h().isEmpty() && (c2206s = this.firstVisibleItem) != null) {
            int mainAxisSizeWithSpacings = c2206s.getMainAxisSizeWithSpacings();
            int i14 = this.firstVisibleItemScrollOffset - delta;
            if (i14 >= 0 && i14 < mainAxisSizeWithSpacings) {
                C2206s c2206s2 = (C2206s) CollectionsKt.m123361v0(mo7673h());
                C2206s c2206s3 = (C2206s) CollectionsKt.m123304G0(mo7673h());
                if (!c2206s2.getNonScrollableItem() && !c2206s3.getNonScrollableItem() && (delta >= 0 ? Math.min(getViewportStartOffset() - c2206s2.getOffset(), getViewportEndOffset() - c2206s3.getOffset()) > delta : Math.min((c2206s2.getOffset() + c2206s2.getMainAxisSizeWithSpacings()) - getViewportStartOffset(), (c2206s3.getOffset() + c2206s3.getMainAxisSizeWithSpacings()) - getViewportEndOffset()) > (-delta))) {
                    this.firstVisibleItemScrollOffset -= delta;
                    List<C2206s> listMo7673h = mo7673h();
                    int size = listMo7673h.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        listMo7673h.get(i15).m8245b(delta, updateAnimations);
                    }
                    this.consumedScroll = delta;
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
        return this.f10393r.mo7684v();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: w */
    public Function1<InterfaceC3310g1, Unit> mo7685w() {
        return this.f10393r.mo7685w();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: x */
    public void mo7686x() {
        this.f10393r.mo7686x();
    }

    public LazyListMeasureResult(C2206s c2206s, int i14, boolean z14, float f14, InterfaceC3324l0 interfaceC3324l0, float f15, boolean z15, InterfaceC84103o0 interfaceC84103o0, InterfaceC42755d interfaceC42755d, long j14, List<C2206s> list, int i15, int i16, int i17, boolean z16, EnumC1906c0 enumC1906c0, int i18, int i19) {
        this.firstVisibleItem = c2206s;
        this.firstVisibleItemScrollOffset = i14;
        this.canScrollForward = z14;
        this.consumedScroll = f14;
        this.scrollBackAmount = f15;
        this.remeasureNeeded = z15;
        this.coroutineScope = interfaceC84103o0;
        this.density = interfaceC42755d;
        this.childConstraints = j14;
        this.visibleItemsInfo = list;
        this.viewportStartOffset = i15;
        this.viewportEndOffset = i16;
        this.totalItemsCount = i17;
        this.reverseLayout = z16;
        this.orientation = enumC1906c0;
        this.afterContentPadding = i18;
        this.mainAxisItemSpacing = i19;
        this.f10393r = interfaceC3324l0;
    }
}

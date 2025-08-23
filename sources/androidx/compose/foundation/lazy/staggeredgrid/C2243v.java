package androidx.compose.foundation.lazy.staggeredgrid;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import xv3.InterfaceC84103o0;

/* compiled from: LazyStaggeredGridMeasureResult.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B¥\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\u0006\u0010\u001c\u001a\u00020\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\u0013\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,\"\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\b\u000b\u0010>R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b3\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010N\u001a\u0004\b;\u0010OR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010P\u001a\u0004\bD\u0010QR \u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bF\u0010R\u001a\u0004\b-\u0010SR\u001a\u0010\u001a\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010N\u001a\u0004\bT\u0010OR\u001a\u0010\u001b\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010N\u001a\u0004\bU\u0010OR\u001a\u0010\u001c\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010N\u001a\u0004\b7\u0010OR\u001a\u0010\u001d\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010N\u001a\u0004\b1\u0010OR\u001a\u0010\u001e\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010N\u001a\u0004\bA\u0010OR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010_\u001a\u00020[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b)\u0010^R \u0010d\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00130`8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\be\u0010OR'\u0010l\u001a\u0015\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020#\u0018\u00010g¢\u0006\u0002\bi8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bm\u0010OR\u0011\u0010o\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bB\u0010>\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006p"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/v;", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "Landroidx/compose/ui/layout/l0;", "", "firstVisibleItemIndices", "firstVisibleItemScrollOffsets", "", "consumedScroll", "measureResult", "", "canScrollForward", "isVertical", "remeasureNeeded", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "spanProvider", "Ll2/d;", "density", "", "totalItemsCount", "", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "visibleItemsInfo", "Ll2/r;", "viewportSize", "viewportStartOffset", "viewportEndOffset", "beforeContentPadding", "afterContentPadding", "mainAxisItemSpacing", "Lxv3/o0;", "coroutineScope", "<init>", "([I[IFLandroidx/compose/ui/layout/l0;ZZZLandroidx/compose/foundation/lazy/staggeredgrid/c0;Landroidx/compose/foundation/lazy/staggeredgrid/d0;Ll2/d;ILjava/util/List;JIIIIILxv3/o0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "x", "()V", "delta", "q", "(I)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[I", "k", "()[I", "b", "l", "setFirstVisibleItemScrollOffsets", "([I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "j", "()F", "setConsumedScroll", "(F)V", "d", "Landroidx/compose/ui/layout/l0;", "getMeasureResult", "()Landroidx/compose/ui/layout/l0;", "e", "Z", "i", "()Z", "setCanScrollForward", "(Z)V", PhoneLaunchActivity.TAG, "g", "getRemeasureNeeded", "h", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "m", "()Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "n", "()Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "Ll2/d;", "getDensity", "()Ll2/d;", "I", "()I", "Ljava/util/List;", "()Ljava/util/List;", "J", "()J", "p", "o", "r", "s", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Landroidx/compose/foundation/gestures/c0;", "t", "Landroidx/compose/foundation/gestures/c0;", "()Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "canScrollBackward", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.v */
/* loaded from: classes.dex */
public final class C2243v implements InterfaceC2238q, InterfaceC3324l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final int[] firstVisibleItemIndices;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] firstVisibleItemScrollOffsets;

    /* renamed from: c, reason: from kotlin metadata */
    public float consumedScroll;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3324l0 measureResult;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean canScrollForward;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean remeasureNeeded;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C2219c0 slots;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C2221d0 spanProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: k, reason: from kotlin metadata */
    public final int totalItemsCount;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<C2245x> visibleItemsInfo;

    /* renamed from: m, reason: from kotlin metadata */
    public final long viewportSize;

    /* renamed from: n, reason: from kotlin metadata */
    public final int viewportStartOffset;

    /* renamed from: o, reason: from kotlin metadata */
    public final int viewportEndOffset;

    /* renamed from: p, reason: from kotlin metadata */
    public final int beforeContentPadding;

    /* renamed from: q, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: r, reason: from kotlin metadata */
    public final int mainAxisItemSpacing;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final EnumC1906c0 orientation;

    public /* synthetic */ C2243v(int[] iArr, int[] iArr2, float f14, InterfaceC3324l0 interfaceC3324l0, boolean z14, boolean z15, boolean z16, C2219c0 c2219c0, C2221d0 c2221d0, InterfaceC42755d interfaceC42755d, int i14, List list, long j14, int i15, int i16, int i17, int i18, int i19, InterfaceC84103o0 interfaceC84103o0, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, iArr2, f14, interfaceC3324l0, z14, z15, z16, c2219c0, c2221d0, interfaceC42755d, i14, list, j14, i15, i16, i17, i18, i19, interfaceC84103o0);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC1906c0 getOrientation() {
        return this.orientation;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    /* renamed from: b, reason: from getter */
    public long getViewportSize() {
        return this.viewportSize;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    /* renamed from: c, reason: from getter */
    public int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    /* renamed from: d, reason: from getter */
    public int getBeforeContentPadding() {
        return this.beforeContentPadding;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    /* renamed from: e, reason: from getter */
    public int getTotalItemsCount() {
        return this.totalItemsCount;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    /* renamed from: f, reason: from getter */
    public int getMainAxisItemSpacing() {
        return this.mainAxisItemSpacing;
    }

    /* renamed from: g */
    public final boolean m8399g() {
        return this.firstVisibleItemIndices[0] != 0 || this.firstVisibleItemScrollOffsets[0] > 0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: getHeight */
    public int getF19147b() {
        return this.measureResult.getF19147b();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: getWidth */
    public int getF19146a() {
        return this.measureResult.getF19146a();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2238q
    @NotNull
    /* renamed from: h */
    public List<C2245x> mo8351h() {
        return this.visibleItemsInfo;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getCanScrollForward() {
        return this.canScrollForward;
    }

    /* renamed from: j, reason: from getter */
    public final float getConsumedScroll() {
        return this.consumedScroll;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final int[] getFirstVisibleItemIndices() {
        return this.firstVisibleItemIndices;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final int[] getFirstVisibleItemScrollOffsets() {
        return this.firstVisibleItemScrollOffsets;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final C2219c0 getSlots() {
        return this.slots;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final C2221d0 getSpanProvider() {
        return this.spanProvider;
    }

    /* renamed from: o, reason: from getter */
    public int getViewportEndOffset() {
        return this.viewportEndOffset;
    }

    /* renamed from: p, reason: from getter */
    public int getViewportStartOffset() {
        return this.viewportStartOffset;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ad, code lost:
    
        return false;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m8408q(int r10) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.C2243v.m8408q(int):boolean");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    @NotNull
    /* renamed from: v */
    public Map<AbstractC3290a, Integer> mo7684v() {
        return this.measureResult.mo7684v();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: w */
    public Function1<InterfaceC3310g1, Unit> mo7685w() {
        return this.measureResult.mo7685w();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
    /* renamed from: x */
    public void mo7686x() {
        this.measureResult.mo7686x();
    }

    public C2243v(int[] iArr, int[] iArr2, float f14, InterfaceC3324l0 interfaceC3324l0, boolean z14, boolean z15, boolean z16, C2219c0 c2219c0, C2221d0 c2221d0, InterfaceC42755d interfaceC42755d, int i14, List<C2245x> list, long j14, int i15, int i16, int i17, int i18, int i19, InterfaceC84103o0 interfaceC84103o0) {
        this.firstVisibleItemIndices = iArr;
        this.firstVisibleItemScrollOffsets = iArr2;
        this.consumedScroll = f14;
        this.measureResult = interfaceC3324l0;
        this.canScrollForward = z14;
        this.isVertical = z15;
        this.remeasureNeeded = z16;
        this.slots = c2219c0;
        this.spanProvider = c2221d0;
        this.density = interfaceC42755d;
        this.totalItemsCount = i14;
        this.visibleItemsInfo = list;
        this.viewportSize = j14;
        this.viewportStartOffset = i15;
        this.viewportEndOffset = i16;
        this.beforeContentPadding = i17;
        this.afterContentPadding = i18;
        this.mainAxisItemSpacing = i19;
        this.coroutineScope = interfaceC84103o0;
        this.orientation = z15 ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal;
    }
}

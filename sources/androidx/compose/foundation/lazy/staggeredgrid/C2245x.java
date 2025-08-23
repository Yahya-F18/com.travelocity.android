package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.C2175n;
import androidx.compose.foundation.lazy.layout.InterfaceC2199z;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42770s;

/* compiled from: LazyStaggeredGridMeasure.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J/\u0010'\u001a\u00020 2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010-\u001a\u00020 2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020 2\u0006\u00101\u001a\u00020\u0003¢\u0006\u0004\b2\u00100J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\r\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u00109R\u001a\u0010\u000e\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\b@\u00109R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00107R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010;\u001a\u0004\bG\u0010=R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bD\u0010LR\"\u0010P\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010A\u001a\u0004\bM\u0010C\"\u0004\bN\u0010OR\u0017\u0010R\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u00107\u001a\u0004\bQ\u00109R\u001a\u0010S\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bJ\u00109R\u0017\u0010V\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bU\u00109R\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00107R\u0016\u0010X\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00107R\u0016\u0010Y\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00107R\"\u0010Z\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010A\u001a\u0004\bW\u0010C\"\u0004\bF\u0010OR \u0010\\\u001a\u00020[8\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bN\u0010K\u001a\u0004\b:\u0010LR*\u0010^\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020\u001a8\u0016@RX\u0096\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010K\u001a\u0004\b>\u0010LR\u0018\u0010\u001d\u001a\u00020\u0003*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010_R\u0014\u0010`\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00109R\u0011\u0010#\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bT\u00109\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006a"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/x;", "Landroidx/compose/foundation/lazy/staggeredgrid/i;", "Landroidx/compose/foundation/lazy/layout/z;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "", "Landroidx/compose/ui/layout/c1;", "placeables", "", "isVertical", "spacing", "lane", "span", "beforeContentPadding", "afterContentPadding", "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Ll2/b;", "constraints", "<init>", "(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(I)Ljava/lang/Object;", "Ll2/n;", "m", "(I)J", "mainAxis", "crossAxis", "mainAxisLayoutSize", "", "s", "(III)V", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "i", "(IIII)V", "Landroidx/compose/ui/layout/c1$a;", "scope", "Landroidx/compose/foundation/lazy/staggeredgrid/r;", "context", "r", "(Landroidx/compose/ui/layout/c1$a;Landroidx/compose/foundation/lazy/staggeredgrid/r;)V", "u", "(I)V", "delta", "h", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "b", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "d", "Z", "g", "()Z", "e", "n", PhoneLaunchActivity.TAG, "getContentType", "j", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "k", "J", "()J", "q", "t", "(Z)V", "isVisible", "getMainAxisSize", "mainAxisSize", "mainAxisSizeWithSpacings", "o", "getCrossAxisSize", "crossAxisSize", "p", "minMainAxisOffset", "maxMainAxisOffset", "nonScrollableItem", "Ll2/r;", "size", "<set-?>", "offset", "(J)I", "placeablesCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.x */
/* loaded from: classes.dex */
public final class C2245x implements InterfaceC2230i, InterfaceC2199z {

    /* renamed from: a, reason: from kotlin metadata */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC3298c1> placeables;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: e, reason: from kotlin metadata */
    public final int lane;

    /* renamed from: f, reason: from kotlin metadata */
    public final int span;

    /* renamed from: g, reason: from kotlin metadata */
    public final int beforeContentPadding;

    /* renamed from: h, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: i, reason: from kotlin metadata */
    public final Object contentType;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LazyLayoutItemAnimator<C2245x> animator;

    /* renamed from: k, reason: from kotlin metadata */
    public final long constraints;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isVisible;

    /* renamed from: m, reason: from kotlin metadata */
    public final int mainAxisSize;

    /* renamed from: n, reason: from kotlin metadata */
    public final int mainAxisSizeWithSpacings;

    /* renamed from: o, reason: from kotlin metadata */
    public final int crossAxisSize;

    /* renamed from: p, reason: from kotlin metadata */
    public int mainAxisLayoutSize;

    /* renamed from: q, reason: from kotlin metadata */
    public int minMainAxisOffset;

    /* renamed from: r, reason: from kotlin metadata */
    public int maxMainAxisOffset;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean nonScrollableItem;

    /* renamed from: t, reason: from kotlin metadata */
    public final long size;

    /* renamed from: u, reason: from kotlin metadata */
    public long offset;

    public /* synthetic */ C2245x(int i14, Object obj, List list, boolean z14, int i15, int i16, int i17, int i18, int i19, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, obj, list, z14, i15, i16, i17, i18, i19, obj2, lazyLayoutItemAnimator, j14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: a */
    public int mo7935a() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2230i
    /* renamed from: b, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2230i
    /* renamed from: c, reason: from getter */
    public long getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: d, reason: from getter */
    public int getSpan() {
        return this.span;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: e, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: f */
    public void mo7938f(boolean z14) {
        this.nonScrollableItem = z14;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: g, reason: from getter */
    public boolean getIsVertical() {
        return this.isVertical;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2230i, androidx.compose.foundation.lazy.layout.InterfaceC2199z
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    @NotNull
    public Object getKey() {
        return this.key;
    }

    /* renamed from: h */
    public final void m8412h(int delta) {
        if (getNonScrollableItem()) {
            return;
        }
        long offset = getOffset();
        int iM134810j = getIsVertical() ? C42765n.m134810j(offset) : C42765n.m134810j(offset) + delta;
        boolean isVertical = getIsVertical();
        int iM134811k = C42765n.m134811k(offset);
        if (isVertical) {
            iM134811k += delta;
        }
        this.offset = C42766o.m134819a(iM134810j, iM134811k);
        int iMo7935a = mo7935a();
        for (int i14 = 0; i14 < iMo7935a; i14++) {
            C2175n c2175nM7980e = this.animator.m7980e(getKey(), i14);
            if (c2175nM7980e != null) {
                long rawOffset = c2175nM7980e.getRawOffset();
                int iM134810j2 = getIsVertical() ? C42765n.m134810j(rawOffset) : Integer.valueOf(C42765n.m134810j(rawOffset) + delta).intValue();
                boolean isVertical2 = getIsVertical();
                int iM134811k2 = C42765n.m134811k(rawOffset);
                if (isVertical2) {
                    iM134811k2 += delta;
                }
                c2175nM7980e.m8133J(C42766o.m134819a(iM134810j2, iM134811k2));
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: i */
    public void mo7940i(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        if (getIsVertical()) {
            layoutWidth = layoutHeight;
        }
        m8418s(mainAxisOffset, crossAxisOffset, layoutWidth);
    }

    /* renamed from: j */
    public final int m8413j(long j14) {
        return getIsVertical() ? C42765n.m134811k(j14) : C42765n.m134810j(j14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: k, reason: from getter */
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: l */
    public Object mo7942l(int index) {
        return this.placeables.get(index).mo14135a();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: m */
    public long mo7943m(int index) {
        return getOffset();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: n, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    /* renamed from: o */
    public final int m8414o() {
        return !getIsVertical() ? C42765n.m134810j(getOffset()) : C42765n.m134811k(getOffset());
    }

    /* renamed from: p, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* renamed from: r */
    public final void m8417r(@NotNull AbstractC3298c1.a scope, @NotNull C2239r context) {
        C28691c layer;
        AbstractC3298c1.a aVar;
        int iM134810j;
        int iM134811k;
        if (this.mainAxisLayoutSize == -1) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List<AbstractC3298c1> list = this.placeables;
        int size = list.size();
        int i14 = 0;
        while (i14 < size) {
            AbstractC3298c1 abstractC3298c1 = list.get(i14);
            int i15 = this.minMainAxisOffset - (getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            int i16 = this.maxMainAxisOffset;
            long offset = getOffset();
            C2175n c2175nM7980e = this.animator.m7980e(getKey(), i14);
            if (c2175nM7980e != null) {
                long jM134814n = C42765n.m134814n(offset, c2175nM7980e.m8141r());
                if ((m8413j(offset) <= i15 && m8413j(jM134814n) <= i15) || (m8413j(offset) >= i16 && m8413j(jM134814n) >= i16)) {
                    c2175nM7980e.m8137n();
                }
                layer = c2175nM7980e.getLayer();
                offset = jM134814n;
            } else {
                layer = null;
            }
            if (context.m8367p()) {
                if (getIsVertical()) {
                    iM134810j = C42765n.m134810j(offset);
                } else {
                    iM134810j = (this.mainAxisLayoutSize - C42765n.m134810j(offset)) - (getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                }
                if (getIsVertical()) {
                    iM134811k = (this.mainAxisLayoutSize - C42765n.m134811k(offset)) - (getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                } else {
                    iM134811k = C42765n.m134811k(offset);
                }
                offset = C42766o.m134819a(iM134810j, iM134811k);
            }
            long jM134814n2 = C42765n.m134814n(offset, context.m8355d());
            if (c2175nM7980e != null) {
                c2175nM7980e.m8128E(jM134814n2);
            }
            if (layer != null) {
                aVar = scope;
                AbstractC3298c1.a.m14010u(aVar, abstractC3298c1, jM134814n2, layer, 0.0f, 4, null);
            } else {
                aVar = scope;
                AbstractC3298c1.a.m14009t(aVar, abstractC3298c1, jM134814n2, 0.0f, null, 6, null);
            }
            i14++;
            scope = aVar;
        }
    }

    /* renamed from: s */
    public final void m8418s(int mainAxis, int crossAxis, int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
        this.offset = getIsVertical() ? C42766o.m134819a(crossAxis, mainAxis) : C42766o.m134819a(mainAxis, crossAxis);
    }

    /* renamed from: t */
    public final void m8419t(boolean z14) {
        this.isVisible = z14;
    }

    @NotNull
    public String toString() {
        return super.toString();
    }

    /* renamed from: u */
    public final void m8420u(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2245x(int i14, Object obj, List<? extends AbstractC3298c1> list, boolean z14, int i15, int i16, int i17, int i18, int i19, Object obj2, LazyLayoutItemAnimator<C2245x> lazyLayoutItemAnimator, long j14) {
        Integer numValueOf;
        this.index = i14;
        this.key = obj;
        this.placeables = list;
        this.isVertical = z14;
        this.lane = i16;
        this.span = i17;
        this.beforeContentPadding = i18;
        this.afterContentPadding = i19;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j14;
        int i24 = 1;
        this.isVisible = true;
        Integer num = null;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) list.get(0);
            numValueOf = Integer.valueOf(getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            int iM123529p = C41063f.m123529p(list);
            if (1 <= iM123529p) {
                int i25 = 1;
                while (true) {
                    AbstractC3298c1 abstractC3298c12 = (AbstractC3298c1) list.get(i25);
                    Integer numValueOf2 = Integer.valueOf(getIsVertical() ? abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i25 == iM123529p) {
                        break;
                    } else {
                        i25++;
                    }
                }
            }
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        this.mainAxisSize = iIntValue;
        this.mainAxisSizeWithSpacings = C41123b.m123969g(iIntValue + i15, 0);
        List<AbstractC3298c1> list2 = this.placeables;
        if (!list2.isEmpty()) {
            AbstractC3298c1 abstractC3298c13 = list2.get(0);
            Integer numValueOf3 = Integer.valueOf(getIsVertical() ? abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            int iM123529p2 = C41063f.m123529p(list2);
            if (1 <= iM123529p2) {
                while (true) {
                    AbstractC3298c1 abstractC3298c14 = list2.get(i24);
                    Integer numValueOf4 = Integer.valueOf(getIsVertical() ? abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i24 == iM123529p2) {
                        break;
                    } else {
                        i24++;
                    }
                }
            }
            num = numValueOf3;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        this.crossAxisSize = iIntValue2;
        this.mainAxisLayoutSize = -1;
        this.size = getIsVertical() ? C42770s.m134851a(iIntValue2, this.mainAxisSize) : C42770s.m134851a(this.mainAxisSize, iIntValue2);
        this.offset = C42765n.INSTANCE.m134818a();
    }
}

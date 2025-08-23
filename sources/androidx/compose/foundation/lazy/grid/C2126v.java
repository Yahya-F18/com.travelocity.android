package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.C2175n;
import androidx.compose.foundation.lazy.layout.InterfaceC2199z;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42770s;
import p396l2.EnumC42771t;

/* compiled from: LazyGridMeasuredItem.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b \u0010!J/\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J=\u0010+\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020&2\u0006\u00100\u001a\u00020\u0003¢\u0006\u0004\b1\u0010/J\u0015\u00104\u001a\u00020&2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bC\u00109R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00107R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00107R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010HR\u001a\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010;\u001a\u0004\bL\u0010=R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010MR \u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b \u0010J\u001a\u0004\bD\u0010NR\u001a\u0010\u001a\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u00107\u001a\u0004\bO\u00109R\u001a\u0010\u001b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00107\u001a\u0004\bB\u00109R\u0017\u0010R\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bP\u00107\u001a\u0004\bQ\u00109R\u001a\u0010S\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bK\u00109R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00107R\u0016\u0010V\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00107R\u0016\u0010W\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00107R \u0010Y\u001a\u00020X8\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\b:\u0010NR*\u0010[\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u00138\u0016@RX\u0096\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b.\u0010J\u001a\u0004\b>\u0010NR$\u0010)\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\\\u00107\u001a\u0004\bI\u00109R$\u0010*\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b]\u00107\u001a\u0004\bG\u00109R\"\u0010`\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010?\u001a\u0004\bU\u0010A\"\u0004\bE\u0010_R\u0018\u0010b\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010aR\u0018\u0010R\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010cR\u0014\u0010d\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00109\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006e"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/v;", "Landroidx/compose/foundation/lazy/grid/k;", "Landroidx/compose/foundation/lazy/layout/z;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", Element.JSON_PROPERTY_KEY, "", "isVertical", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "Ll2/t;", "layoutDirection", "beforeContentPadding", "afterContentPadding", "", "Landroidx/compose/ui/layout/c1;", "placeables", "Ll2/n;", "visualOffset", "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Ll2/b;", "constraints", "lane", "span", "<init>", "(ILjava/lang/Object;ZIIZLl2/t;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(I)Ljava/lang/Object;", "m", "(I)J", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "i", "(IIII)V", "row", LayoutFlexConstants.DIR_VERTICAL, "u", "(IIIIII)V", "mainAxisLayoutSize", Defaults.ABLY_VERSION_PARAM, "(I)V", "delta", "o", "Landroidx/compose/ui/layout/c1$a;", "scope", "t", "(Landroidx/compose/ui/layout/c1$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "b", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "g", "()Z", "d", "getCrossAxisSize", "e", PhoneLaunchActivity.TAG, "Ll2/t;", "h", "Ljava/util/List;", "j", "J", "k", "getContentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "()J", "n", "p", "q", "mainAxisSize", "mainAxisSizeWithSpacings", "r", "s", "minMainAxisOffset", "maxMainAxisOffset", "Ll2/r;", "size", "<set-?>", "offset", "w", "x", "y", "(Z)V", "nonScrollableItem", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/c1;)I", "placeablesCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.v */
/* loaded from: classes.dex */
public final class C2126v implements InterfaceC2115k, InterfaceC2199z {

    /* renamed from: a, reason: from kotlin metadata */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: d, reason: from kotlin metadata */
    public final int crossAxisSize;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean reverseLayout;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t layoutDirection;

    /* renamed from: g, reason: from kotlin metadata */
    public final int beforeContentPadding;

    /* renamed from: h, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC3298c1> placeables;

    /* renamed from: j, reason: from kotlin metadata */
    public final long visualOffset;

    /* renamed from: k, reason: from kotlin metadata */
    public final Object contentType;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LazyLayoutItemAnimator<C2126v> animator;

    /* renamed from: m, reason: from kotlin metadata */
    public final long constraints;

    /* renamed from: n, reason: from kotlin metadata */
    public final int lane;

    /* renamed from: o, reason: from kotlin metadata */
    public final int span;

    /* renamed from: p, reason: from kotlin metadata */
    public final int mainAxisSize;

    /* renamed from: q, reason: from kotlin metadata */
    public final int mainAxisSizeWithSpacings;

    /* renamed from: r, reason: from kotlin metadata */
    public int mainAxisLayoutSize;

    /* renamed from: s, reason: from kotlin metadata */
    public int minMainAxisOffset;

    /* renamed from: t, reason: from kotlin metadata */
    public int maxMainAxisOffset;

    /* renamed from: u, reason: from kotlin metadata */
    public final long size;

    /* renamed from: v, reason: from kotlin metadata */
    public long offset;

    /* renamed from: w, reason: from kotlin metadata */
    public int row;

    /* renamed from: x, reason: from kotlin metadata */
    public int column;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean nonScrollableItem;

    public /* synthetic */ C2126v(int i14, Object obj, boolean z14, int i15, int i16, boolean z15, EnumC42771t enumC42771t, int i17, int i18, List list, long j14, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j15, int i19, int i24, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, obj, z14, i15, i16, z15, enumC42771t, i17, i18, list, j14, obj2, lazyLayoutItemAnimator, j15, i19, i24);
    }

    /* renamed from: p */
    private final int m7933p(long j14) {
        return getIsVertical() ? C42765n.m134811k(j14) : C42765n.m134810j(j14);
    }

    /* renamed from: r */
    private final int m7934r(AbstractC3298c1 abstractC3298c1) {
        return getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: a */
    public int mo7935a() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2115k
    /* renamed from: b, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2115k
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

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2115k, androidx.compose.foundation.lazy.layout.InterfaceC2199z
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    @NotNull
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2115k
    /* renamed from: h, reason: from getter */
    public int getColumn() {
        return this.column;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: i */
    public void mo7940i(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        m7949u(mainAxisOffset, crossAxisOffset, layoutWidth, layoutHeight, -1, -1);
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2115k
    /* renamed from: j, reason: from getter */
    public int getRow() {
        return this.row;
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
    public final void m7945o(int delta) {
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

    /* renamed from: q, reason: from getter */
    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    /* renamed from: s, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    /* renamed from: t */
    public final void m7948t(@NotNull AbstractC3298c1.a scope) {
        C28691c layer;
        AbstractC3298c1.a aVar;
        int iM134810j;
        int iM134811k;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int iMo7935a = mo7935a();
        int i14 = 0;
        while (i14 < iMo7935a) {
            AbstractC3298c1 abstractC3298c1 = this.placeables.get(i14);
            int iM7934r = this.minMainAxisOffset - m7934r(abstractC3298c1);
            int i15 = this.maxMainAxisOffset;
            long offset = getOffset();
            C2175n c2175nM7980e = this.animator.m7980e(getKey(), i14);
            if (c2175nM7980e != null) {
                long jM134814n = C42765n.m134814n(offset, c2175nM7980e.m8141r());
                if ((m7933p(offset) <= iM7934r && m7933p(jM134814n) <= iM7934r) || (m7933p(offset) >= i15 && m7933p(jM134814n) >= i15)) {
                    c2175nM7980e.m8137n();
                }
                layer = c2175nM7980e.getLayer();
                offset = jM134814n;
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                if (getIsVertical()) {
                    iM134810j = C42765n.m134810j(offset);
                } else {
                    iM134810j = (this.mainAxisLayoutSize - C42765n.m134810j(offset)) - m7934r(abstractC3298c1);
                }
                if (getIsVertical()) {
                    iM134811k = (this.mainAxisLayoutSize - C42765n.m134811k(offset)) - m7934r(abstractC3298c1);
                } else {
                    iM134811k = C42765n.m134811k(offset);
                }
                offset = C42766o.m134819a(iM134810j, iM134811k);
            }
            long jM134814n2 = C42765n.m134814n(offset, this.visualOffset);
            if (c2175nM7980e != null) {
                c2175nM7980e.m8128E(jM134814n2);
            }
            if (!getIsVertical()) {
                aVar = scope;
                C28691c c28691c = layer;
                if (c28691c != null) {
                    AbstractC3298c1.a.m14010u(aVar, abstractC3298c1, jM134814n2, c28691c, 0.0f, 4, null);
                } else {
                    AbstractC3298c1.a.m14009t(aVar, abstractC3298c1, jM134814n2, 0.0f, null, 6, null);
                }
            } else if (layer != null) {
                aVar = scope;
                AbstractC3298c1.a.m14000A(aVar, abstractC3298c1, jM134814n2, layer, 0.0f, 4, null);
            } else {
                aVar = scope;
                AbstractC3298c1.a.m14012z(aVar, abstractC3298c1, jM134814n2, 0.0f, null, 6, null);
            }
            i14++;
            scope = aVar;
        }
    }

    /* renamed from: u */
    public final void m7949u(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight, int row, int column) {
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        if (!getIsVertical()) {
            layoutWidth = layoutHeight;
        }
        if (getIsVertical() && this.layoutDirection == EnumC42771t.Rtl) {
            crossAxisOffset = (layoutWidth - crossAxisOffset) - this.crossAxisSize;
        }
        this.offset = getIsVertical() ? C42766o.m134819a(crossAxisOffset, mainAxisOffset) : C42766o.m134819a(mainAxisOffset, crossAxisOffset);
        this.row = row;
        this.column = column;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    /* renamed from: v */
    public final void m7950v(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2126v(int i14, Object obj, boolean z14, int i15, int i16, boolean z15, EnumC42771t enumC42771t, int i17, int i18, List<? extends AbstractC3298c1> list, long j14, Object obj2, LazyLayoutItemAnimator<C2126v> lazyLayoutItemAnimator, long j15, int i19, int i24) {
        this.index = i14;
        this.key = obj;
        this.isVertical = z14;
        this.crossAxisSize = i15;
        this.reverseLayout = z15;
        this.layoutDirection = enumC42771t;
        this.beforeContentPadding = i17;
        this.afterContentPadding = i18;
        this.placeables = list;
        this.visualOffset = j14;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j15;
        this.lane = i19;
        this.span = i24;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i25 = 0; i25 < size; i25++) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) list.get(i25);
            iMax = Math.max(iMax, getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = C41123b.m123969g(i16 + iMax, 0);
        this.size = getIsVertical() ? C42770s.m134851a(this.crossAxisSize, iMax) : C42770s.m134851a(iMax, this.crossAxisSize);
        this.offset = C42765n.INSTANCE.m134818a();
        this.row = -1;
        this.column = -1;
    }
}

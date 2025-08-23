package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.C2175n;
import androidx.compose.foundation.lazy.layout.InterfaceC2199z;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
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
import p396l2.EnumC42771t;

/* compiled from: LazyListMeasuredItem.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0015\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020%2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\b¢\u0006\u0004\b1\u00102J\u001d\u00106\u001a\u00020%2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010<R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00109R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00109R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00109R\u001a\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010K\u001a\u0004\bN\u0010MR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR \u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bQ\u0010J\u001a\u0004\bC\u0010RR$\u0010U\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b6\u00109\u001a\u0004\bT\u0010;R\u001a\u0010W\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u00109\u001a\u0004\bV\u0010;R\u001a\u0010X\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b+\u00109\u001a\u0004\bO\u0010;R\u001a\u0010Z\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\bY\u00109\u001a\u0004\bA\u0010;R\u001a\u0010\\\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u00109\u001a\u0004\bI\u0010;R\u0017\u0010^\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b]\u00109\u001a\u0004\b=\u0010;R\"\u0010a\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010>\u001a\u0004\bQ\u0010@\"\u0004\bE\u0010`R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00109R\u0016\u0010d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u00109R\u0016\u0010f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00109R\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u00020\u0003*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010kR\u0014\u0010m\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010;R\u0018\u0010o\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010n\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006p"}, m122960d2 = {"Landroidx/compose/foundation/lazy/s;", "Landroidx/compose/foundation/lazy/l;", "Landroidx/compose/foundation/lazy/layout/z;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Landroidx/compose/ui/layout/c1;", "placeables", "", "isVertical", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Ll2/t;", "layoutDirection", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "Ll2/n;", "visualOffset", "", Element.JSON_PROPERTY_KEY, "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Ll2/b;", "constraints", "<init>", "(ILjava/util/List;ZLandroidx/compose/ui/c$b;Landroidx/compose/ui/c$c;Ll2/t;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "l", "(I)Ljava/lang/Object;", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "i", "(IIII)V", "q", "(III)V", "mainAxisLayoutSize", "r", "(I)V", "m", "(I)J", "delta", "updateAnimations", "b", "(IZ)V", "Landroidx/compose/ui/layout/c1$a;", "scope", "isLookingAhead", "p", "(Landroidx/compose/ui/layout/c1$a;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIndex", "()I", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "g", "()Z", "d", "Landroidx/compose/ui/c$b;", "e", "Landroidx/compose/ui/c$c;", PhoneLaunchActivity.TAG, "Ll2/t;", "h", "j", "k", "J", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "getContentType", "n", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "o", "()J", "<set-?>", "getOffset", "offset", "getSize", "size", "lane", "s", "span", "t", "mainAxisSizeWithSpacings", "u", "crossAxisSize", Defaults.ABLY_VERSION_PARAM, "(Z)V", "nonScrollableItem", "w", "x", "minMainAxisOffset", "y", "maxMainAxisOffset", "", "z", "[I", "placeableOffsets", "(J)I", "mainAxis", "placeablesCount", "(Landroidx/compose/ui/layout/c1;)I", "mainAxisSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.s */
/* loaded from: classes.dex */
public final class C2206s implements InterfaceC2135l, InterfaceC2199z {

    /* renamed from: a, reason: from kotlin metadata */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC3298c1> placeables;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC3070c.b horizontalAlignment;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC3070c.c verticalAlignment;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t layoutDirection;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean reverseLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public final int beforeContentPadding;

    /* renamed from: i, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: j, reason: from kotlin metadata */
    public final int spacing;

    /* renamed from: k, reason: from kotlin metadata */
    public final long visualOffset;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: m, reason: from kotlin metadata */
    public final Object contentType;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final LazyLayoutItemAnimator<C2206s> animator;

    /* renamed from: o, reason: from kotlin metadata */
    public final long constraints;

    /* renamed from: p, reason: from kotlin metadata */
    public int offset;

    /* renamed from: q, reason: from kotlin metadata */
    public final int size;

    /* renamed from: r, reason: from kotlin metadata */
    public final int lane;

    /* renamed from: s, reason: from kotlin metadata */
    public final int span;

    /* renamed from: t, reason: from kotlin metadata */
    public final int mainAxisSizeWithSpacings;

    /* renamed from: u, reason: from kotlin metadata */
    public final int crossAxisSize;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean nonScrollableItem;

    /* renamed from: w, reason: from kotlin metadata */
    public int mainAxisLayoutSize;

    /* renamed from: x, reason: from kotlin metadata */
    public int minMainAxisOffset;

    /* renamed from: y, reason: from kotlin metadata */
    public int maxMainAxisOffset;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final int[] placeableOffsets;

    public /* synthetic */ C2206s(int i14, List list, boolean z14, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, EnumC42771t enumC42771t, boolean z15, int i15, int i16, int i17, long j14, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, list, z14, bVar, cVar, enumC42771t, z15, i15, i16, i17, j14, obj, obj2, lazyLayoutItemAnimator, j15);
    }

    /* renamed from: h */
    private final int m8244h(long j14) {
        return getIsVertical() ? C42765n.m134811k(j14) : C42765n.m134810j(j14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: a */
    public int mo7935a() {
        return this.placeables.size();
    }

    /* renamed from: b */
    public final void m8245b(int delta, boolean updateAnimations) {
        if (getNonScrollableItem()) {
            return;
        }
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i14 = 0; i14 < length; i14++) {
            if ((getIsVertical() && i14 % 2 == 1) || (!getIsVertical() && i14 % 2 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i14] = iArr[i14] + delta;
            }
        }
        if (updateAnimations) {
            int iMo7935a = mo7935a();
            for (int i15 = 0; i15 < iMo7935a; i15++) {
                C2175n c2175nM7980e = this.animator.m7980e(getKey(), i15);
                if (c2175nM7980e != null) {
                    long rawOffset = c2175nM7980e.getRawOffset();
                    int iM134810j = getIsVertical() ? C42765n.m134810j(rawOffset) : Integer.valueOf(C42765n.m134810j(rawOffset) + delta).intValue();
                    boolean isVertical = getIsVertical();
                    int iM134811k = C42765n.m134811k(rawOffset);
                    if (isVertical) {
                        iM134811k += delta;
                    }
                    c2175nM7980e.m8133J(C42766o.m134819a(iM134810j, iM134811k));
                }
            }
        }
    }

    /* renamed from: c, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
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

    @Override // androidx.compose.foundation.lazy.InterfaceC2135l, androidx.compose.foundation.lazy.layout.InterfaceC2199z
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2135l, androidx.compose.foundation.lazy.layout.InterfaceC2199z
    @NotNull
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2135l
    public int getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2135l
    public int getSize() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: i */
    public void mo7940i(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        m8250q(mainAxisOffset, layoutWidth, layoutHeight);
    }

    /* renamed from: j */
    public final int m8247j(AbstractC3298c1 abstractC3298c1) {
        return getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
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
        int[] iArr = this.placeableOffsets;
        int i14 = index * 2;
        return C42766o.m134819a(iArr[i14], iArr[i14 + 1]);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2199z
    /* renamed from: n, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    /* renamed from: o, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    /* renamed from: p */
    public final void m8249p(@NotNull AbstractC3298c1.a scope, boolean isLookingAhead) {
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
            int iM8247j = this.minMainAxisOffset - m8247j(abstractC3298c1);
            int i15 = this.maxMainAxisOffset;
            long jMo7943m = mo7943m(i14);
            C2175n c2175nM7980e = this.animator.m7980e(getKey(), i14);
            if (c2175nM7980e != null) {
                if (isLookingAhead) {
                    c2175nM7980e.m8129F(jMo7943m);
                } else {
                    if (!C42765n.m134809i(c2175nM7980e.getLookaheadOffset(), C2175n.INSTANCE.m8150a())) {
                        jMo7943m = c2175nM7980e.getLookaheadOffset();
                    }
                    long jM134814n = C42765n.m134814n(jMo7943m, c2175nM7980e.m8141r());
                    if ((m8244h(jMo7943m) <= iM8247j && m8244h(jM134814n) <= iM8247j) || (m8244h(jMo7943m) >= i15 && m8244h(jM134814n) >= i15)) {
                        c2175nM7980e.m8137n();
                    }
                    jMo7943m = jM134814n;
                }
                layer = c2175nM7980e.getLayer();
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                if (getIsVertical()) {
                    iM134810j = C42765n.m134810j(jMo7943m);
                } else {
                    iM134810j = (this.mainAxisLayoutSize - C42765n.m134810j(jMo7943m)) - m8247j(abstractC3298c1);
                }
                if (getIsVertical()) {
                    iM134811k = (this.mainAxisLayoutSize - C42765n.m134811k(jMo7943m)) - m8247j(abstractC3298c1);
                } else {
                    iM134811k = C42765n.m134811k(jMo7943m);
                }
                jMo7943m = C42766o.m134819a(iM134810j, iM134811k);
            }
            long jM134814n2 = C42765n.m134814n(jMo7943m, this.visualOffset);
            if (!isLookingAhead && c2175nM7980e != null) {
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

    /* renamed from: q */
    public final void m8250q(int mainAxisOffset, int layoutWidth, int layoutHeight) {
        int i14;
        this.offset = mainAxisOffset;
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        List<AbstractC3298c1> list = this.placeables;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC3298c1 abstractC3298c1 = list.get(i15);
            int i16 = i15 * 2;
            if (getIsVertical()) {
                int[] iArr = this.placeableOffsets;
                InterfaceC3070c.b bVar = this.horizontalAlignment;
                if (bVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i16] = bVar.mo12813a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i16 + 1] = mainAxisOffset;
                i14 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i16] = mainAxisOffset;
                int i17 = i16 + 1;
                InterfaceC3070c.c cVar = this.verticalAlignment;
                if (cVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr2[i17] = cVar.mo12814a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), layoutHeight);
                i14 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            mainAxisOffset += i14;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    /* renamed from: r */
    public final void m8251r(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2206s(int i14, List<? extends AbstractC3298c1> list, boolean z14, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, EnumC42771t enumC42771t, boolean z15, int i15, int i16, int i17, long j14, Object obj, Object obj2, LazyLayoutItemAnimator<C2206s> lazyLayoutItemAnimator, long j15) {
        this.index = i14;
        this.placeables = list;
        this.isVertical = z14;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
        this.layoutDirection = enumC42771t;
        this.reverseLayout = z15;
        this.beforeContentPadding = i15;
        this.afterContentPadding = i16;
        this.spacing = i17;
        this.visualOffset = j14;
        this.key = obj;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j15;
        this.span = 1;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int i18 = 0;
        int iMax = 0;
        for (int i19 = 0; i19 < size; i19++) {
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) list.get(i19);
            i18 += getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            iMax = Math.max(iMax, !getIsVertical() ? abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        }
        this.size = i18;
        this.mainAxisSizeWithSpacings = C41123b.m123969g(getSize() + this.spacing, 0);
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }
}

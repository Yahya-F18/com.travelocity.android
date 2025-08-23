package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.C2371c0;
import androidx.compose.foundation.text.selection.Selection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: SelectionAdjustment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\t*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0011\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a#\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\"\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/d0;", "Landroidx/compose/foundation/text/selection/p;", "info", "Landroidx/compose/foundation/text/selection/q$a;", "previousSelectionAnchor", "l", "(Landroidx/compose/foundation/text/selection/d0;Landroidx/compose/foundation/text/selection/p;Landroidx/compose/foundation/text/selection/q$a;)Landroidx/compose/foundation/text/selection/q$a;", "", "currentRawOffset", "", "isStart", "j", "(Landroidx/compose/foundation/text/selection/p;IZ)Z", "currentLine", "currentOffset", "otherOffset", "crossed", "k", "(Landroidx/compose/foundation/text/selection/p;IIIZZ)Landroidx/compose/foundation/text/selection/q$a;", "layout", "Landroidx/compose/foundation/text/selection/c;", "boundaryFunction", "Landroidx/compose/foundation/text/selection/q;", "e", "(Landroidx/compose/foundation/text/selection/d0;Landroidx/compose/foundation/text/selection/c;)Landroidx/compose/foundation/text/selection/q;", "slot", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/selection/p;ZZILandroidx/compose/foundation/text/selection/c;)Landroidx/compose/foundation/text/selection/q$a;", "h", "(Landroidx/compose/foundation/text/selection/q;Landroidx/compose/foundation/text/selection/d0;)Landroidx/compose/foundation/text/selection/q;", "i", "newOffset", "g", "(Landroidx/compose/foundation/text/selection/q$a;Landroidx/compose/foundation/text/selection/p;I)Landroidx/compose/foundation/text/selection/q$a;", "currentRawLine", "anchorSnappedToWordBoundary", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.x */
/* loaded from: classes.dex */
public final class C2637x {

    /* compiled from: SelectionAdjustment.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q$a;", "g", "()Landroidx/compose/foundation/text/selection/q$a;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.x$a */
    public static final class a extends Lambda implements Function0<Selection.AnchorInfo> {

        /* renamed from: d */
        public final /* synthetic */ C2622p f13585d;

        /* renamed from: e */
        public final /* synthetic */ int f13586e;

        /* renamed from: f */
        public final /* synthetic */ int f13587f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2599d0 f13588g;

        /* renamed from: h */
        public final /* synthetic */ Lazy<Integer> f13589h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2622p c2622p, int i14, int i15, InterfaceC2599d0 interfaceC2599d0, Lazy<Integer> lazy) {
            super(0);
            this.f13585d = c2622p;
            this.f13586e = i14;
            this.f13587f = i15;
            this.f13588g = interfaceC2599d0;
            this.f13589h = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Selection.AnchorInfo invoke() {
            return C2637x.m10356k(this.f13585d, C2637x.m10358m(this.f13589h), this.f13586e, this.f13587f, this.f13588g.getIsStartHandle(), this.f13588g.mo9993c() == EnumC2600e.CROSSED);
        }
    }

    /* compiled from: SelectionAdjustment.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.x$b */
    public static final class b extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ C2622p f13590d;

        /* renamed from: e */
        public final /* synthetic */ int f13591e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2622p c2622p, int i14) {
            super(0);
            this.f13590d = c2622p;
            this.f13591e = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f13590d.getTextLayoutResult().m257705q(this.f13591e));
        }
    }

    /* renamed from: e */
    public static final Selection m10350e(InterfaceC2599d0 interfaceC2599d0, InterfaceC2596c interfaceC2596c) {
        boolean z14 = interfaceC2599d0.mo9993c() == EnumC2600e.CROSSED;
        return new Selection(m10351f(interfaceC2599d0.mo9997g(), z14, true, interfaceC2599d0.getStartSlot(), interfaceC2596c), m10351f(interfaceC2599d0.mo9996f(), z14, false, interfaceC2599d0.getEndSlot(), interfaceC2596c), z14);
    }

    /* renamed from: f */
    public static final Selection.AnchorInfo m10351f(C2622p c2622p, boolean z14, boolean z15, int i14, InterfaceC2596c interfaceC2596c) {
        int rawStartHandleOffset = z15 ? c2622p.getRawStartHandleOffset() : c2622p.getRawEndHandleOffset();
        if (i14 != c2622p.getSlot()) {
            return c2622p.m10208a(rawStartHandleOffset);
        }
        long jMo9980a = interfaceC2596c.mo9980a(c2622p, rawStartHandleOffset);
        return c2622p.m10208a(z14 ^ z15 ? C81433t0.m257767n(jMo9980a) : C81433t0.m257762i(jMo9980a));
    }

    /* renamed from: g */
    public static final Selection.AnchorInfo m10352g(Selection.AnchorInfo anchorInfo, C2622p c2622p, int i14) {
        return Selection.AnchorInfo.m10234b(anchorInfo, c2622p.getTextLayoutResult().m257692c(i14), i14, 0L, 4, null);
    }

    @NotNull
    /* renamed from: h */
    public static final Selection m10353h(@NotNull Selection selection, @NotNull InterfaceC2599d0 interfaceC2599d0) {
        if (C2603f0.m10017d(selection, interfaceC2599d0)) {
            return (interfaceC2599d0.getSize() > 1 || interfaceC2599d0.getPreviousSelection() == null || interfaceC2599d0.getInfo().m10210c().length() == 0) ? selection : m10354i(selection, interfaceC2599d0);
        }
        return selection;
    }

    /* renamed from: i */
    public static final Selection m10354i(Selection selection, InterfaceC2599d0 interfaceC2599d0) {
        C2622p c2622pMo9992b = interfaceC2599d0.getInfo();
        String strM10210c = c2622pMo9992b.m10210c();
        int rawStartHandleOffset = c2622pMo9992b.getRawStartHandleOffset();
        int length = strM10210c.length();
        if (rawStartHandleOffset == 0) {
            int iM8938a = C2371c0.m8938a(strM10210c, 0);
            return interfaceC2599d0.getIsStartHandle() ? Selection.m10227b(selection, m10352g(selection.getStart(), c2622pMo9992b, iM8938a), null, true, 2, null) : Selection.m10227b(selection, null, m10352g(selection.getEnd(), c2622pMo9992b, iM8938a), false, 1, null);
        }
        if (rawStartHandleOffset == length) {
            int iM8939b = C2371c0.m8939b(strM10210c, length);
            return interfaceC2599d0.getIsStartHandle() ? Selection.m10227b(selection, m10352g(selection.getStart(), c2622pMo9992b, iM8939b), null, false, 2, null) : Selection.m10227b(selection, null, m10352g(selection.getEnd(), c2622pMo9992b, iM8939b), true, 1, null);
        }
        Selection selectionMo9994d = interfaceC2599d0.getPreviousSelection();
        boolean z14 = selectionMo9994d != null && selectionMo9994d.getHandlesCrossed();
        int iM8939b2 = interfaceC2599d0.getIsStartHandle() ^ z14 ? C2371c0.m8939b(strM10210c, rawStartHandleOffset) : C2371c0.m8938a(strM10210c, rawStartHandleOffset);
        return interfaceC2599d0.getIsStartHandle() ? Selection.m10227b(selection, m10352g(selection.getStart(), c2622pMo9992b, iM8939b2), null, z14, 2, null) : Selection.m10227b(selection, null, m10352g(selection.getEnd(), c2622pMo9992b, iM8939b2), z14, 1, null);
    }

    /* renamed from: j */
    public static final boolean m10355j(C2622p c2622p, int i14, boolean z14) {
        if (c2622p.getRawPreviousHandleOffset() == -1) {
            return true;
        }
        if (i14 == c2622p.getRawPreviousHandleOffset()) {
            return false;
        }
        return z14 ^ (c2622p.m10211d() == EnumC2600e.CROSSED) ? i14 < c2622p.getRawPreviousHandleOffset() : i14 > c2622p.getRawPreviousHandleOffset();
    }

    /* renamed from: k */
    public static final Selection.AnchorInfo m10356k(C2622p c2622p, int i14, int i15, int i16, boolean z14, boolean z15) {
        long jM257689C = c2622p.getTextLayoutResult().m257689C(i15);
        int iM257767n = c2622p.getTextLayoutResult().m257705q(C81433t0.m257767n(jM257689C)) == i14 ? C81433t0.m257767n(jM257689C) : i14 >= c2622p.getTextLayoutResult().m257703n() ? c2622p.getTextLayoutResult().m257709u(c2622p.getTextLayoutResult().m257703n() - 1) : c2622p.getTextLayoutResult().m257709u(i14);
        int iM257762i = c2622p.getTextLayoutResult().m257705q(C81433t0.m257762i(jM257689C)) == i14 ? C81433t0.m257762i(jM257689C) : i14 >= c2622p.getTextLayoutResult().m257703n() ? TextLayoutResult.m257686p(c2622p.getTextLayoutResult(), c2622p.getTextLayoutResult().m257703n() - 1, false, 2, null) : TextLayoutResult.m257686p(c2622p.getTextLayoutResult(), i14, false, 2, null);
        if (iM257767n == i16) {
            return c2622p.m10208a(iM257762i);
        }
        if (iM257762i == i16) {
            return c2622p.m10208a(iM257767n);
        }
        if (!(z14 ^ z15) ? i15 >= iM257767n : i15 > iM257762i) {
            iM257767n = iM257762i;
        }
        return c2622p.m10208a(iM257767n);
    }

    /* renamed from: l */
    public static final Selection.AnchorInfo m10357l(InterfaceC2599d0 interfaceC2599d0, C2622p c2622p, Selection.AnchorInfo anchorInfo) {
        int rawStartHandleOffset = interfaceC2599d0.getIsStartHandle() ? c2622p.getRawStartHandleOffset() : c2622p.getRawEndHandleOffset();
        if ((interfaceC2599d0.getIsStartHandle() ? interfaceC2599d0.getStartSlot() : interfaceC2599d0.getEndSlot()) != c2622p.getSlot()) {
            return c2622p.m10208a(rawStartHandleOffset);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159891f;
        Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new b(c2622p, rawStartHandleOffset));
        Lazy lazyM122955a2 = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new a(c2622p, rawStartHandleOffset, interfaceC2599d0.getIsStartHandle() ? c2622p.getRawEndHandleOffset() : c2622p.getRawStartHandleOffset(), interfaceC2599d0, lazyM122955a));
        if (c2622p.getSelectableId() != anchorInfo.getSelectableId()) {
            return m10359n(lazyM122955a2);
        }
        int rawPreviousHandleOffset = c2622p.getRawPreviousHandleOffset();
        if (rawStartHandleOffset == rawPreviousHandleOffset) {
            return anchorInfo;
        }
        if (m10358m(lazyM122955a) != c2622p.getTextLayoutResult().m257705q(rawPreviousHandleOffset)) {
            return m10359n(lazyM122955a2);
        }
        int offset = anchorInfo.getOffset();
        long jM257689C = c2622p.getTextLayoutResult().m257689C(offset);
        return !m10355j(c2622p, rawStartHandleOffset, interfaceC2599d0.getIsStartHandle()) ? c2622p.m10208a(rawStartHandleOffset) : (offset == C81433t0.m257767n(jM257689C) || offset == C81433t0.m257762i(jM257689C)) ? m10359n(lazyM122955a2) : c2622p.m10208a(rawStartHandleOffset);
    }

    /* renamed from: m */
    public static final int m10358m(Lazy<Integer> lazy) {
        return lazy.getValue().intValue();
    }

    /* renamed from: n */
    public static final Selection.AnchorInfo m10359n(Lazy<Selection.AnchorInfo> lazy) {
        return lazy.getValue();
    }
}

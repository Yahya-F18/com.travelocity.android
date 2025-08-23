package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p307i2.EnumC33518i;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: SelectionLayout.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\b*\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Lx1/o0;", "layoutResult", "", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "Lx1/t0;", "previousSelectionRange", "", "isStartOfSelection", "isStartHandle", "Landroidx/compose/foundation/text/selection/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/o0;IIIJZZ)Landroidx/compose/foundation/text/selection/d0;", "Landroidx/compose/foundation/text/selection/f;", "x", "y", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/selection/f;Landroidx/compose/foundation/text/selection/f;)Landroidx/compose/foundation/text/selection/f;", "offset", "Li2/i;", "b", "(Lx1/o0;I)Li2/i;", "e", "(Lx1/o0;I)Z", "Landroidx/compose/foundation/text/selection/q;", "layout", "d", "(Landroidx/compose/foundation/text/selection/q;Landroidx/compose/foundation/text/selection/d0;)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.f0 */
/* loaded from: classes.dex */
public final class C2603f0 {

    /* compiled from: SelectionLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.f0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13359a;

        static {
            int[] iArr = new int[EnumC2602f.values().length];
            try {
                iArr[EnumC2602f.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2602f.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2602f.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13359a = iArr;
        }
    }

    /* compiled from: SelectionLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/p;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.f0$b */
    public static final class b extends Lambda implements Function1<C2622p, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f13360d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.BooleanRef booleanRef) {
            super(1);
            this.f13360d = booleanRef;
        }

        /* renamed from: a */
        public final void m10020a(@NotNull C2622p c2622p) {
            if (c2622p.m10210c().length() > 0) {
                this.f13360d.f160321d = false;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2622p c2622p) {
            m10020a(c2622p);
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final EnumC33518i m10015b(TextLayoutResult c81423o0, int i14) {
        return m10018e(c81423o0, i14) ? c81423o0.m257713y(i14) : c81423o0.m257692c(i14);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC2599d0 m10016c(@NotNull TextLayoutResult c81423o0, int i14, int i15, int i16, long j14, boolean z14, boolean z15) {
        return new SingleSelectionLayout(z15, 1, 1, z14 ? null : new Selection(new Selection.AnchorInfo(m10015b(c81423o0, C81433t0.m257767n(j14)), C81433t0.m257767n(j14), 1L), new Selection.AnchorInfo(m10015b(c81423o0, C81433t0.m257762i(j14)), C81433t0.m257762i(j14), 1L), C81433t0.m257766m(j14)), new C2622p(1L, 1, i14, i15, i16, c81423o0));
    }

    /* renamed from: d */
    public static final boolean m10017d(Selection c2624q, InterfaceC2599d0 interfaceC2599d0) {
        if (c2624q == null || interfaceC2599d0 == null) {
            return true;
        }
        if (c2624q.getStart().getSelectableId() == c2624q.getEnd().getSelectableId()) {
            return c2624q.getStart().getOffset() == c2624q.getEnd().getOffset();
        }
        if ((c2624q.getHandlesCrossed() ? c2624q.getStart() : c2624q.getEnd()).getOffset() != 0) {
            return false;
        }
        if (interfaceC2599d0.mo9999i().m10219l() != (c2624q.getHandlesCrossed() ? c2624q.getEnd() : c2624q.getStart()).getOffset()) {
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f160321d = true;
        interfaceC2599d0.mo10001k(new b(booleanRef));
        return booleanRef.f160321d;
    }

    /* renamed from: e */
    public static final boolean m10018e(TextLayoutResult c81423o0, int i14) {
        if (c81423o0.getLayoutInput().getText().length() != 0) {
            int iM257705q = c81423o0.m257705q(i14);
            if (i14 != 0 && iM257705q == c81423o0.m257705q(i14 - 1)) {
                return false;
            }
            if (i14 != c81423o0.getLayoutInput().getText().length() && iM257705q == c81423o0.m257705q(i14 + 1)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC2602f m10019f(@NotNull EnumC2602f enumC2602f, @NotNull EnumC2602f enumC2602f2) {
        int[] iArr = a.f13359a;
        int i14 = iArr[enumC2602f2.ordinal()];
        if (i14 == 1) {
            return EnumC2602f.BEFORE;
        }
        if (i14 != 2) {
            if (i14 == 3) {
                return EnumC2602f.AFTER;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i15 = iArr[enumC2602f.ordinal()];
        if (i15 == 1) {
            return EnumC2602f.BEFORE;
        }
        if (i15 == 2) {
            return EnumC2602f.ON;
        }
        if (i15 == 3) {
            return EnumC2602f.AFTER;
        }
        throw new NoWhenBranchMatchedException();
    }
}

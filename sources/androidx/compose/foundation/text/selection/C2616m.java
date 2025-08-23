package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p396l2.C42769r;
import p724x1.TextLayoutResult;

/* compiled from: MultiWidgetSelectionDelegate.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a6\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0012\u001a\u00020\u0010*\u00020\u000b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\fj\b\u0012\u0004\u0012\u00020\u0006`\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\"\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\"\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019\u001a#\u0010\u001c\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"\u001a\"\u0010#\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/e0;", "Lx1/o0;", "textLayoutResult", "Ld1/g;", "localPosition", "previousHandlePosition", "", "selectableId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/e0;Lx1/o0;JJJ)V", "Landroidx/compose/foundation/text/selection/q$a;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "selectableIdOrderingComparator", "currentSelectableId", "", "currentTextLength", "e", "(Landroidx/compose/foundation/text/selection/q$a;Ljava/util/Comparator;JI)I", "position", "Ld1/i;", "bounds", "Landroidx/compose/foundation/text/selection/f;", PhoneLaunchActivity.TAG, "(JLd1/i;)Landroidx/compose/foundation/text/selection/f;", "g", "anchorSelectableId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/selection/e0;JJ)Landroidx/compose/foundation/text/selection/f;", "currentDirection", "otherDirection", "", "h", "(Landroidx/compose/foundation/text/selection/f;Landroidx/compose/foundation/text/selection/f;)Z", "d", "(JLx1/o0;)I", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.m */
/* loaded from: classes.dex */
public final class C2616m {
    /* renamed from: a */
    public static final void m10178a(@NotNull C2601e0 c2601e0, @NotNull TextLayoutResult textLayoutResult, long j14, long j15, long j16) {
        EnumC2602f enumC2602f;
        EnumC2602f enumC2602f2;
        long j17;
        EnumC2602f enumC2602fM10179b;
        EnumC2602f enumC2602f3;
        EnumC2602f enumC2602f4;
        EnumC2602f enumC2602f5;
        EnumC2602f enumC2602f6;
        int iM10181d;
        int iM10182e;
        Selection.AnchorInfo start;
        Selection.AnchorInfo end;
        C21063i c21063i = new C21063i(0.0f, 0.0f, C42769r.m134846g(textLayoutResult.getSize()), C42769r.m134845f(textLayoutResult.getSize()));
        EnumC2602f enumC2602fM10183f = m10183f(j14, c21063i);
        EnumC2602f enumC2602fM10184g = m10184g(j14, c21063i);
        if (c2601e0.getIsStartHandle()) {
            Selection previousSelection = c2601e0.getPreviousSelection();
            enumC2602f = enumC2602fM10184g;
            enumC2602f2 = enumC2602fM10183f;
            EnumC2602f enumC2602fM10179b2 = m10179b(enumC2602f2, enumC2602f, c2601e0, j16, previousSelection != null ? previousSelection.getEnd() : null);
            j17 = j16;
            enumC2602f5 = enumC2602f2;
            enumC2602f4 = enumC2602fM10179b2;
            enumC2602f3 = enumC2602f4;
            enumC2602f6 = enumC2602f3;
            enumC2602fM10179b = enumC2602f;
        } else {
            enumC2602f = enumC2602fM10184g;
            enumC2602f2 = enumC2602fM10183f;
            Selection previousSelection2 = c2601e0.getPreviousSelection();
            j17 = j16;
            enumC2602fM10179b = m10179b(enumC2602f2, enumC2602f, c2601e0, j17, previousSelection2 != null ? previousSelection2.getStart() : null);
            enumC2602f3 = enumC2602f2;
            enumC2602f4 = enumC2602f;
            enumC2602f5 = enumC2602fM10179b;
            enumC2602f6 = enumC2602f5;
        }
        if (m10185h(C2603f0.m10019f(enumC2602f2, enumC2602f), enumC2602f6)) {
            int length = textLayoutResult.getLayoutInput().getText().length();
            if (c2601e0.getIsStartHandle()) {
                iM10182e = m10181d(j14, textLayoutResult);
                Selection previousSelection3 = c2601e0.getPreviousSelection();
                iM10181d = (previousSelection3 == null || (end = previousSelection3.getEnd()) == null) ? iM10182e : m10182e(end, c2601e0.m10010g(), j17, length);
            } else {
                iM10181d = m10181d(j14, textLayoutResult);
                Selection previousSelection4 = c2601e0.getPreviousSelection();
                iM10182e = (previousSelection4 == null || (start = previousSelection4.getStart()) == null) ? iM10181d : m10182e(start, c2601e0.m10010g(), j17, length);
            }
            c2601e0.m10004a(j17, iM10182e, enumC2602f5, enumC2602fM10179b, iM10181d, enumC2602f3, enumC2602f4, C21062h.m61912d(j15) ? -1 : m10181d(j15, textLayoutResult), textLayoutResult);
        }
    }

    /* renamed from: b */
    public static final EnumC2602f m10179b(EnumC2602f enumC2602f, EnumC2602f enumC2602f2, C2601e0 c2601e0, long j14, Selection.AnchorInfo anchorInfo) {
        EnumC2602f enumC2602fM10180c;
        return (anchorInfo == null || (enumC2602fM10180c = m10180c(c2601e0, anchorInfo.getSelectableId(), j14)) == null) ? C2603f0.m10019f(enumC2602f, enumC2602f2) : enumC2602fM10180c;
    }

    /* renamed from: c */
    public static final EnumC2602f m10180c(C2601e0 c2601e0, long j14, long j15) {
        int iCompare = c2601e0.m10010g().compare(Long.valueOf(j14), Long.valueOf(j15));
        return iCompare < 0 ? EnumC2602f.BEFORE : iCompare > 0 ? EnumC2602f.AFTER : EnumC2602f.ON;
    }

    /* renamed from: d */
    public static final int m10181d(long j14, TextLayoutResult textLayoutResult) {
        if (C21061g.m61897n(j14) <= 0.0f) {
            return 0;
        }
        return C21061g.m61897n(j14) >= textLayoutResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() ? textLayoutResult.getLayoutInput().getText().length() : textLayoutResult.m257712x(j14);
    }

    /* renamed from: e */
    public static final int m10182e(Selection.AnchorInfo anchorInfo, Comparator<Long> comparator, long j14, int i14) {
        int iCompare = comparator.compare(Long.valueOf(anchorInfo.getSelectableId()), Long.valueOf(j14));
        if (iCompare < 0) {
            return 0;
        }
        return iCompare > 0 ? i14 : anchorInfo.getOffset();
    }

    /* renamed from: f */
    public static final EnumC2602f m10183f(long j14, C21063i c21063i) {
        return C21061g.m61896m(j14) < c21063i.m61930o() ? EnumC2602f.BEFORE : C21061g.m61896m(j14) > c21063i.m61931p() ? EnumC2602f.AFTER : EnumC2602f.ON;
    }

    /* renamed from: g */
    public static final EnumC2602f m10184g(long j14, C21063i c21063i) {
        return C21061g.m61897n(j14) < c21063i.m61933r() ? EnumC2602f.BEFORE : C21061g.m61897n(j14) > c21063i.m61924i() ? EnumC2602f.AFTER : EnumC2602f.ON;
    }

    /* renamed from: h */
    public static final boolean m10185h(EnumC2602f enumC2602f, EnumC2602f enumC2602f2) {
        return enumC2602f == EnumC2602f.ON || enumC2602f != enumC2602f2;
    }
}

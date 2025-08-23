package androidx.compose.foundation.text.selection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42769r;
import p724x1.TextLayoutResult;

/* compiled from: TextSelectionDelegate.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lx1/o0;", "textLayoutResult", "", "offset", "", "isStart", "areHandlesCrossed", "Ld1/g;", "b", "(Lx1/o0;IZZ)J", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;IZZ)F", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.v0 */
/* loaded from: classes.dex */
public final class C2635v0 {
    /* renamed from: a */
    public static final float m10329a(@NotNull TextLayoutResult textLayoutResult, int i14, boolean z14, boolean z15) {
        return textLayoutResult.m257699j(i14, textLayoutResult.m257692c(((!z14 || z15) && (z14 || !z15)) ? Math.max(i14 + (-1), 0) : i14) == textLayoutResult.m257713y(i14));
    }

    /* renamed from: b */
    public static final long m10330b(@NotNull TextLayoutResult textLayoutResult, int i14, boolean z14, boolean z15) {
        int iM257705q = textLayoutResult.m257705q(i14);
        return iM257705q >= textLayoutResult.m257703n() ? C21061g.INSTANCE.m61907b() : C21062h.m61909a(C41123b.m123978p(m10329a(textLayoutResult, i14, z14, z15), 0.0f, C42769r.m134846g(textLayoutResult.getSize())), C41123b.m123978p(textLayoutResult.m257702m(iM257705q), 0.0f, C42769r.m134845f(textLayoutResult.getSize())));
    }
}

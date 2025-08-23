package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiParagraph.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a<\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"", "Lx1/q;", "paragraphInfoList", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;I)I", "", "y", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;F)I", "Lx1/t0;", "range", "Lkotlin/Function1;", "", "action", "d", "(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V", "lineIndex", "b", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.n */
/* loaded from: classes.dex */
public final class C81420n {
    /* renamed from: a */
    public static final int m257671a(@NotNull List<ParagraphInfo> list, int i14) {
        int endIndex = ((ParagraphInfo) CollectionsKt.m123304G0(list)).getEndIndex();
        if (i14 > ((ParagraphInfo) CollectionsKt.m123304G0(list)).getEndIndex()) {
            throw new IllegalArgumentException(("Index " + i14 + " should be less or equal than last line's end " + endIndex).toString());
        }
        int size = list.size() - 1;
        int i15 = 0;
        while (i15 <= size) {
            int i16 = (i15 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i16);
            char c14 = paragraphInfo.getStartIndex() > i14 ? (char) 1 : paragraphInfo.getEndIndex() <= i14 ? (char) 65535 : (char) 0;
            if (c14 < 0) {
                i15 = i16 + 1;
            } else {
                if (c14 <= 0) {
                    return i16;
                }
                size = i16 - 1;
            }
        }
        return -(i15 + 1);
    }

    /* renamed from: b */
    public static final int m257672b(@NotNull List<ParagraphInfo> list, int i14) {
        int size = list.size() - 1;
        int i15 = 0;
        while (i15 <= size) {
            int i16 = (i15 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i16);
            char c14 = paragraphInfo.getStartLineIndex() > i14 ? (char) 1 : paragraphInfo.getEndLineIndex() <= i14 ? (char) 65535 : (char) 0;
            if (c14 < 0) {
                i15 = i16 + 1;
            } else {
                if (c14 <= 0) {
                    return i16;
                }
                size = i16 - 1;
            }
        }
        return -(i15 + 1);
    }

    /* renamed from: c */
    public static final int m257673c(@NotNull List<ParagraphInfo> list, float f14) {
        if (f14 <= 0.0f) {
            return 0;
        }
        if (f14 >= ((ParagraphInfo) CollectionsKt.m123304G0(list)).getBottom()) {
            return C41063f.m123529p(list);
        }
        int size = list.size() - 1;
        int i14 = 0;
        while (i14 <= size) {
            int i15 = (i14 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i15);
            char c14 = paragraphInfo.getTop() > f14 ? (char) 1 : paragraphInfo.getBottom() <= f14 ? (char) 65535 : (char) 0;
            if (c14 < 0) {
                i14 = i15 + 1;
            } else {
                if (c14 <= 0) {
                    return i15;
                }
                size = i15 - 1;
            }
        }
        return -(i14 + 1);
    }

    /* renamed from: d */
    public static final void m257674d(@NotNull List<ParagraphInfo> list, long j14, @NotNull Function1<? super ParagraphInfo, Unit> function1) {
        int size = list.size();
        for (int iM257671a = m257671a(list, C81433t0.m257765l(j14)); iM257671a < size; iM257671a++) {
            ParagraphInfo paragraphInfo = list.get(iM257671a);
            if (paragraphInfo.getStartIndex() >= C81433t0.m257764k(j14)) {
                return;
            }
            if (paragraphInfo.getStartIndex() != paragraphInfo.getEndIndex()) {
                function1.invoke(paragraphInfo);
            }
        }
    }
}

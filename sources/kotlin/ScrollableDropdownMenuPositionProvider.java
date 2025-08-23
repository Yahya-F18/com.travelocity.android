package kotlin;

import androidx.compose.p019ui.window.InterfaceC3639m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42761j;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: ScrollableDropDownMenu.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R)\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00102\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b1\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, m122960d2 = {"Lua3/h;", "Landroidx/compose/ui/window/m;", "Ll2/h;", "topInsetHeight", "Ll2/j;", "contentOffset", "Ll2/d;", "density", "Lkotlin/Function2;", "Ll2/p;", "", "onPositionCalculated", "<init>", "(FJLl2/d;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getTopInsetHeight-D9Ej5fM", "()F", "b", "J", "getContentOffset-RKDOV3M", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/d;", "getDensity", "()Ll2/d;", "d", "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "e", "menuVerticalMargin", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ScrollableDropdownMenuPositionProvider implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float topInsetHeight;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long contentOffset;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<C42767p, C42767p, Unit> onPositionCalculated;

    /* renamed from: e, reason: from kotlin metadata */
    public final float menuVerticalMargin;

    public /* synthetic */ ScrollableDropdownMenuPositionProvider(float f14, long j14, InterfaceC42755d interfaceC42755d, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, j14, interfaceC42755d, function2);
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        Sequence sequenceM130118l;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int iMo6757S0 = this.density.mo6757S0(this.topInsetHeight);
        int iMo6757S02 = this.density.mo6757S0(this.menuVerticalMargin);
        int iMo6757S03 = this.density.mo6757S0(C42761j.m134779e(this.contentOffset));
        int iMo6757S04 = this.density.mo6757S0(C42761j.m134780f(this.contentOffset));
        int left = anchorBounds.getLeft() + iMo6757S03;
        int right = (anchorBounds.getRight() - iMo6757S03) - C42769r.m134846g(popupContentSize);
        int iM134846g = C42769r.m134846g(windowSize) - C42769r.m134846g(popupContentSize);
        if (layoutDirection == EnumC42771t.Ltr) {
            Integer numValueOf = Integer.valueOf(left);
            Integer numValueOf2 = Integer.valueOf(right);
            if (anchorBounds.getLeft() < 0) {
                iM134846g = 0;
            }
            sequenceM130118l = SequencesKt__SequencesKt.m130118l(numValueOf, numValueOf2, Integer.valueOf(iM134846g));
        } else {
            Integer numValueOf3 = Integer.valueOf(right);
            Integer numValueOf4 = Integer.valueOf(left);
            if (anchorBounds.getRight() <= C42769r.m134846g(windowSize)) {
                iM134846g = 0;
            }
            sequenceM130118l = SequencesKt__SequencesKt.m130118l(numValueOf3, numValueOf4, Integer.valueOf(iM134846g));
        }
        Iterator it = sequenceM130118l.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue >= 0 && iIntValue + C42769r.m134846g(popupContentSize) <= C42769r.m134846g(windowSize)) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            right = num.intValue();
        }
        int iMax = Math.max(anchorBounds.getBottom() + iMo6757S04, iMo6757S02);
        int top = (anchorBounds.getTop() - iMo6757S04) - C42769r.m134845f(popupContentSize);
        Iterator it4 = SequencesKt__SequencesKt.m130118l(Integer.valueOf(iMax), Integer.valueOf(top), Integer.valueOf(anchorBounds.getTop() - (C42769r.m134845f(popupContentSize) / 2)), Integer.valueOf((C42769r.m134845f(windowSize) - C42769r.m134845f(popupContentSize)) - iMo6757S02)).iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            int iIntValue2 = ((Number) next2).intValue();
            if (iIntValue2 >= iMo6757S02 && iIntValue2 + C42769r.m134845f(popupContentSize) <= C42769r.m134845f(windowSize) - iMo6757S02) {
                obj = next2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            top = num2.intValue();
        }
        int iM123969g = C41123b.m123969g(top, iMo6757S0 + iMo6757S02);
        this.onPositionCalculated.invoke(anchorBounds, new C42767p(right, iM123969g, C42769r.m134846g(popupContentSize) + right, C42769r.m134845f(popupContentSize) + iM123969g));
        return C42766o.m134819a(right, iM123969g);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollableDropdownMenuPositionProvider)) {
            return false;
        }
        ScrollableDropdownMenuPositionProvider scrollableDropdownMenuPositionProvider = (ScrollableDropdownMenuPositionProvider) other;
        return C42759h.m134764r(this.topInsetHeight, scrollableDropdownMenuPositionProvider.topInsetHeight) && C42761j.m134778d(this.contentOffset, scrollableDropdownMenuPositionProvider.contentOffset) && Intrinsics.m123810e(this.density, scrollableDropdownMenuPositionProvider.density) && Intrinsics.m123810e(this.onPositionCalculated, scrollableDropdownMenuPositionProvider.onPositionCalculated);
    }

    public int hashCode() {
        return (((((C42759h.m134765t(this.topInsetHeight) * 31) + C42761j.m134781g(this.contentOffset)) * 31) + this.density.hashCode()) * 31) + this.onPositionCalculated.hashCode();
    }

    @NotNull
    public String toString() {
        return "ScrollableDropdownMenuPositionProvider(topInsetHeight=" + C42759h.m134766u(this.topInsetHeight) + ", contentOffset=" + C42761j.m134782h(this.contentOffset) + ", density=" + this.density + ", onPositionCalculated=" + this.onPositionCalculated + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScrollableDropdownMenuPositionProvider(float f14, long j14, InterfaceC42755d density, Function2<? super C42767p, ? super C42767p, Unit> onPositionCalculated) {
        Intrinsics.checkNotNullParameter(density, "density");
        Intrinsics.checkNotNullParameter(onPositionCalculated, "onPositionCalculated");
        this.topInsetHeight = f14;
        this.contentOffset = j14;
        this.density = density;
        this.onPositionCalculated = onPositionCalculated;
        this.menuVerticalMargin = C42759h.m134762p(48);
    }
}

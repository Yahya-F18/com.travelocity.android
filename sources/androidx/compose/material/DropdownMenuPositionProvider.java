package androidx.compose.material;

import androidx.compose.p019ui.window.InterfaceC3639m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import p396l2.C42761j;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: Menu.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ2\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, m122960d2 = {"Landroidx/compose/material/b1;", "Landroidx/compose/ui/window/m;", "Ll2/j;", "contentOffset", "Ll2/d;", "density", "Lkotlin/Function2;", "Ll2/p;", "", "onPositionCalculated", "<init>", "(JLl2/d;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getContentOffset-RKDOV3M", "()J", "b", "Ll2/d;", "getDensity", "()Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.b1, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class DropdownMenuPositionProvider implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long contentOffset;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<C42767p, C42767p, Unit> onPositionCalculated;

    public /* synthetic */ DropdownMenuPositionProvider(long j14, InterfaceC42755d interfaceC42755d, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, interfaceC42755d, function2);
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        Sequence sequenceM130118l;
        Object obj;
        Object next;
        int iMo6757S0 = this.density.mo6757S0(C2715b2.m10636j());
        int iMo6757S02 = this.density.mo6757S0(C42761j.m134779e(this.contentOffset));
        EnumC42771t enumC42771t = EnumC42771t.Ltr;
        int i14 = iMo6757S02 * (layoutDirection == enumC42771t ? 1 : -1);
        int iMo6757S03 = this.density.mo6757S0(C42761j.m134780f(this.contentOffset));
        int left = anchorBounds.getLeft() + i14;
        int right = (anchorBounds.getRight() - C42769r.m134846g(popupContentSize)) + i14;
        int iM134846g = C42769r.m134846g(windowSize) - C42769r.m134846g(popupContentSize);
        if (layoutDirection == enumC42771t) {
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
        int iMax = Math.max(anchorBounds.getBottom() + iMo6757S03, iMo6757S0);
        int top = (anchorBounds.getTop() - C42769r.m134845f(popupContentSize)) + iMo6757S03;
        Iterator it4 = SequencesKt__SequencesKt.m130118l(Integer.valueOf(iMax), Integer.valueOf(top), Integer.valueOf((anchorBounds.getTop() - (C42769r.m134845f(popupContentSize) / 2)) + iMo6757S03), Integer.valueOf((C42769r.m134845f(windowSize) - C42769r.m134845f(popupContentSize)) - iMo6757S0)).iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            int iIntValue2 = ((Number) next2).intValue();
            if (iIntValue2 >= iMo6757S0 && iIntValue2 + C42769r.m134845f(popupContentSize) <= C42769r.m134845f(windowSize) - iMo6757S0) {
                obj = next2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            top = num2.intValue();
        }
        this.onPositionCalculated.invoke(anchorBounds, new C42767p(right, top, C42769r.m134846g(popupContentSize) + right, C42769r.m134845f(popupContentSize) + top));
        return C42766o.m134819a(right, top);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) other;
        return C42761j.m134778d(this.contentOffset, dropdownMenuPositionProvider.contentOffset) && Intrinsics.m123810e(this.density, dropdownMenuPositionProvider.density) && Intrinsics.m123810e(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    public int hashCode() {
        return (((C42761j.m134781g(this.contentOffset) * 31) + this.density.hashCode()) * 31) + this.onPositionCalculated.hashCode();
    }

    @NotNull
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) C42761j.m134782h(this.contentOffset)) + ", density=" + this.density + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DropdownMenuPositionProvider(long j14, InterfaceC42755d interfaceC42755d, Function2<? super C42767p, ? super C42767p, Unit> function2) {
        this.contentOffset = j14;
        this.density = interfaceC42755d;
        this.onPositionCalculated = function2;
    }
}

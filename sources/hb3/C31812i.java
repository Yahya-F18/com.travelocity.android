package hb3;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.window.InterfaceC3639m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;

/* compiled from: EGDSToolTip.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, m122960d2 = {"Lhb3/i;", "Landroidx/compose/ui/window/m;", "Landroidx/compose/ui/c;", "alignment", "Ll2/n;", "offset", "", "centerPositionX", "horizontalPaddingInPx", "Lkotlin/Function1;", "", "onArrowPositionX", "<init>", "(Landroidx/compose/ui/c;JFFLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/p;", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "Landroidx/compose/ui/c;", "getAlignment", "()Landroidx/compose/ui/c;", "b", "J", "getOffset-nOcc-ac", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "getCenterPositionX", "()F", "d", "getHorizontalPaddingInPx", "e", "Lkotlin/jvm/functions/Function1;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hb3.i */
/* loaded from: classes7.dex */
public final class C31812i implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3070c alignment;

    /* renamed from: b, reason: from kotlin metadata */
    public final long offset;

    /* renamed from: c, reason: from kotlin metadata */
    public final float centerPositionX;

    /* renamed from: d, reason: from kotlin metadata */
    public final float horizontalPaddingInPx;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Unit> onArrowPositionX;

    public /* synthetic */ C31812i(InterfaceC3070c interfaceC3070c, long j14, float f14, float f15, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3070c, j14, f14, f15, function1);
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        Intrinsics.checkNotNullParameter(anchorBounds, "anchorBounds");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        long jM134819a = C42766o.m134819a(0, 0);
        InterfaceC3070c interfaceC3070c = this.alignment;
        C42769r.Companion companion = C42769r.INSTANCE;
        long jMo12797a = interfaceC3070c.mo12797a(companion.m134850a(), C42770s.m134851a(anchorBounds.m134834l(), anchorBounds.m134828f()), layoutDirection);
        long jMo12797a2 = this.alignment.mo12797a(companion.m134850a(), C42770s.m134851a(C42769r.m134846g(popupContentSize), C42769r.m134845f(popupContentSize)), layoutDirection);
        long jM134814n = C42765n.m134814n(C42765n.m134813m(C42765n.m134814n(C42765n.m134814n(jM134819a, C42766o.m134819a(anchorBounds.getLeft(), anchorBounds.getTop())), jMo12797a), C42766o.m134819a(C42765n.m134810j(jMo12797a2), C42765n.m134811k(jMo12797a2))), C42766o.m134819a(C42765n.m134810j(this.offset) * (layoutDirection == EnumC42771t.Ltr ? 1 : -1), C42765n.m134811k(this.offset)));
        float f14 = this.centerPositionX - this.horizontalPaddingInPx;
        float fM134846g = (C42769r.m134846g(windowSize) - this.centerPositionX) - this.horizontalPaddingInPx;
        int iM134846g = C42769r.m134846g(popupContentSize);
        int iM134810j = C42765n.m134810j(C42770s.m134852b(popupContentSize));
        float f15 = this.horizontalPaddingInPx * 2;
        float fM134846g2 = C42769r.m134846g(windowSize) - f15;
        float f16 = iM134810j;
        if (f16 <= f14 && f16 <= fM134846g) {
            long jM134819a2 = C42766o.m134819a(((int) this.centerPositionX) - iM134810j, C42765n.m134811k(jM134814n));
            this.onArrowPositionX.invoke(Float.valueOf(f16 - this.horizontalPaddingInPx));
            return jM134819a2;
        }
        if (iM134846g >= fM134846g2) {
            long jM134819a3 = C42766o.m134819a(C42765n.m134810j(C42770s.m134852b(windowSize)) - iM134810j, C42765n.m134811k(jM134814n));
            this.onArrowPositionX.invoke(Float.valueOf((this.centerPositionX - C42765n.m134810j(jM134819a3)) - this.horizontalPaddingInPx));
            return jM134819a3;
        }
        if (f16 > fM134846g) {
            long jM134819a4 = C42766o.m134819a((int) this.centerPositionX, C42765n.m134811k(jM134814n));
            this.onArrowPositionX.invoke(Float.valueOf((f16 + (f16 - fM134846g)) - f15));
            return jM134819a4;
        }
        if (f16 <= f14) {
            this.onArrowPositionX.invoke(Float.valueOf(this.centerPositionX));
            return jM134814n;
        }
        long jM134819a5 = C42766o.m134819a(0, C42765n.m134811k(jM134814n));
        this.onArrowPositionX.invoke(Float.valueOf(this.centerPositionX - this.horizontalPaddingInPx));
        return jM134819a5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C31812i(InterfaceC3070c alignment, long j14, float f14, float f15, Function1<? super Float, Unit> onArrowPositionX) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(onArrowPositionX, "onArrowPositionX");
        this.alignment = alignment;
        this.offset = j14;
        this.centerPositionX = f14;
        this.horizontalPaddingInPx = f15;
        this.onArrowPositionX = onArrowPositionX;
    }
}

package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: FlowLayout.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJi\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010%\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020(2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006:À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/layout/h0;", "Landroidx/compose/foundation/layout/k1;", "Landroidx/compose/ui/layout/c1;", "", "j", "(Landroidx/compose/ui/layout/c1;)I", "g", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIIIZ)J", "", "placeables", "Landroidx/compose/ui/layout/m0;", "measureScope", "beforeCrossAxisAlignmentLine", "", "mainAxisPositions", "mainAxisLayoutSize", "crossAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Landroidx/compose/ui/layout/l0;", "i", "([Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/m0;I[III[IIII)Landroidx/compose/ui/layout/l0;", "placeable", "Landroidx/compose/foundation/layout/m1;", "rowColumnParentData", "Ll2/t;", "layoutDirection", "n", "(Landroidx/compose/ui/layout/c1;Landroidx/compose/foundation/layout/m1;ILl2/t;I)I", "childrenMainAxisSize", "", "b", "(I[I[ILandroidx/compose/ui/layout/m0;)V", "p", "()Z", "isHorizontal", "Landroidx/compose/foundation/layout/g$e;", "s", "()Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/g$m;", "o", "()Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/u;", "k", "()Landroidx/compose/foundation/layout/u;", "crossAxisAlignment", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.h0 */
/* loaded from: classes.dex */
public interface InterfaceC2013h0 extends InterfaceC2023k1 {

    /* compiled from: FlowLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.h0$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int[] f10158d;

        /* renamed from: e */
        public final /* synthetic */ int f10159e;

        /* renamed from: f */
        public final /* synthetic */ int f10160f;

        /* renamed from: g */
        public final /* synthetic */ int f10161g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3298c1[] f10162h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2013h0 f10163i;

        /* renamed from: j */
        public final /* synthetic */ int f10164j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3327m0 f10165k;

        /* renamed from: l */
        public final /* synthetic */ int f10166l;

        /* renamed from: m */
        public final /* synthetic */ int[] f10167m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int[] iArr, int i14, int i15, int i16, AbstractC3298c1[] abstractC3298c1Arr, InterfaceC2013h0 interfaceC2013h0, int i17, InterfaceC3327m0 interfaceC3327m0, int i18, int[] iArr2) {
            super(1);
            this.f10158d = iArr;
            this.f10159e = i14;
            this.f10160f = i15;
            this.f10161g = i16;
            this.f10162h = abstractC3298c1Arr;
            this.f10163i = interfaceC2013h0;
            this.f10164j = i17;
            this.f10165k = interfaceC3327m0;
            this.f10166l = i18;
            this.f10167m = iArr2;
        }

        /* renamed from: a */
        public final void m7461a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a aVar2;
            int[] iArr = this.f10158d;
            int i14 = iArr != null ? iArr[this.f10159e] : 0;
            int i15 = this.f10160f;
            while (i15 < this.f10161g) {
                AbstractC3298c1 abstractC3298c1 = this.f10162h[i15];
                Intrinsics.m123812g(abstractC3298c1);
                int iM7457n = this.f10163i.m7457n(abstractC3298c1, C2020j1.m7505d(abstractC3298c1), this.f10164j, this.f10165k.getLayoutDirection(), this.f10166l) + i14;
                if (this.f10163i.getIsHorizontal()) {
                    aVar2 = aVar;
                    AbstractC3298c1.a.m14004i(aVar2, abstractC3298c1, this.f10167m[i15 - this.f10160f], iM7457n, 0.0f, 4, null);
                } else {
                    aVar2 = aVar;
                    AbstractC3298c1.a.m14004i(aVar2, abstractC3298c1, iM7457n, this.f10167m[i15 - this.f10160f], 0.0f, 4, null);
                }
                i15++;
                aVar = aVar2;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7461a(aVar);
            return Unit.f159932a;
        }
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: a */
    default long mo7216a(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return getIsHorizontal() ? C2032n1.m7536a(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax) : C2036p.m7540b(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: b */
    default void mo7217b(int mainAxisLayoutSize, @NotNull int[] childrenMainAxisSize, @NotNull int[] mainAxisPositions, @NotNull InterfaceC3327m0 measureScope) {
        if (getIsHorizontal()) {
            getHorizontalArrangement().mo7442b(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
        } else {
            getVerticalArrangement().mo7443c(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
        }
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: g */
    default int mo7218g(@NotNull AbstractC3298c1 abstractC3298c1) {
        return getIsHorizontal() ? abstractC3298c1.mo13994p0() : abstractC3298c1.mo13993o1();
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    @NotNull
    /* renamed from: i */
    default InterfaceC3324l0 mo7219i(@NotNull AbstractC3298c1[] placeables, @NotNull InterfaceC3327m0 measureScope, int beforeCrossAxisAlignmentLine, @NotNull int[] mainAxisPositions, int mainAxisLayoutSize, int crossAxisLayoutSize, int[] crossAxisOffset, int currentLineIndex, int startIndex, int endIndex) {
        int i14;
        int i15;
        if (getIsHorizontal()) {
            i15 = mainAxisLayoutSize;
            i14 = crossAxisLayoutSize;
        } else {
            i14 = mainAxisLayoutSize;
            i15 = crossAxisLayoutSize;
        }
        return InterfaceC3327m0.m14130T0(measureScope, i15, i14, null, new a(crossAxisOffset, currentLineIndex, startIndex, endIndex, placeables, this, crossAxisLayoutSize, measureScope, beforeCrossAxisAlignmentLine, mainAxisPositions), 4, null);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: j */
    default int mo7220j(@NotNull AbstractC3298c1 abstractC3298c1) {
        return getIsHorizontal() ? abstractC3298c1.mo13993o1() : abstractC3298c1.mo13994p0();
    }

    @NotNull
    /* renamed from: k */
    AbstractC2050u getCrossAxisAlignment();

    /* renamed from: n */
    default int m7457n(@NotNull AbstractC3298c1 placeable, RowColumnParentData rowColumnParentData, int crossAxisLayoutSize, @NotNull EnumC42771t layoutDirection, int beforeCrossAxisAlignmentLine) {
        AbstractC2050u abstractC2050uMo7456k;
        if (rowColumnParentData == null || (abstractC2050uMo7456k = rowColumnParentData.getCrossAxisAlignment()) == null) {
            abstractC2050uMo7456k = getCrossAxisAlignment();
        }
        int iMo7218g = crossAxisLayoutSize - mo7218g(placeable);
        if (getIsHorizontal()) {
            layoutDirection = EnumC42771t.Ltr;
        }
        return abstractC2050uMo7456k.mo7613a(iMo7218g, layoutDirection, placeable, beforeCrossAxisAlignmentLine);
    }

    @NotNull
    /* renamed from: o */
    C2008g.m getVerticalArrangement();

    /* renamed from: p */
    boolean getIsHorizontal();

    @NotNull
    /* renamed from: s */
    C2008g.e getHorizontalArrangement();
}

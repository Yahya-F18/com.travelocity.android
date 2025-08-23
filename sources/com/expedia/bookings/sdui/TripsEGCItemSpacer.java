package com.expedia.bookings.sdui;

import android.content.res.Resources;
import android.graphics.Rect;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.sdui.extensions.RecyclerViewExtensionsKt;
import com.expediagroup.egds.tokens.C18515R;
import e53.EnumC24123c;
import j23.AbstractC36062d;
import j23.C36070l;
import j23.EnumC36065g;
import j23.InterfaceC36064f;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGCItemSpacer.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0010\"\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010 \u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J9\u0010#\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010&J+\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010'\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b)\u0010*R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00105\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010:R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010:¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsEGCItemSpacer;", "Lj23/f;", "Landroid/content/res/Resources;", "resources", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "screenDimensionSource", "", "bottomSpace", "Lj23/l;", "recyclerViewAdapter", "", "enableGridLayout", "isTlAdaptiveLayoutExpEnabled", "<init>", "(Landroid/content/res/Resources;Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;Ljava/lang/Integer;Lj23/l;Ljava/lang/Boolean;Z)V", "Lj23/g;", "componentViewType", "position", "shouldApplyGridPadding", "(Lj23/g;I)Z", "Landroid/graphics/Rect;", "outRect", "itemCount", "horizontal", "", "applyGridPadding", "(Landroid/graphics/Rect;Lj23/g;III)V", "currentViewType", "isLastComponent", "isSecondLastComponent", "isLeftItemInGrid", "isStandaloneComponent", "calculateGridBottomPadding", "(Lj23/g;ZZZZ)I", "previousViewType", "getItemOffsets", "(Landroid/graphics/Rect;Lj23/g;IILj23/g;)V", "isContainerThemeAdaptive", "(I)Z", "currentType", "previousType", "getAdaptiveTopSpacing", "(Lj23/g;Lj23/g;I)Ljava/lang/Integer;", "Lj23/l;", "Ljava/lang/Boolean;", "Z", "spacingOne", "I", "spacingTwo", "spacingThree", "spacingSix", "spacingTwelve", "dynamicBottom", "screenWidth", "Ljava/lang/Integer;", "horizontalPageMargin", "", "typesWithNoTopPadding", "Ljava/util/Set;", "typesWithNoHorizontalPadding", "sublistHeader", "sublistChildren", "typesWithNoBottomPadding", "typesWithTopSpacingSix", "adaptiveComponentTypes", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsEGCItemSpacer implements InterfaceC36064f {
    public static final int $stable = 8;

    @NotNull
    private final Set<EnumC36065g> adaptiveComponentTypes;
    private final int dynamicBottom;
    private final Boolean enableGridLayout;
    private final int horizontalPageMargin;
    private final boolean isTlAdaptiveLayoutExpEnabled;
    private final C36070l recyclerViewAdapter;
    private final Integer screenWidth;
    private final int spacingOne;
    private final int spacingSix;
    private final int spacingThree;
    private final int spacingTwelve;
    private final int spacingTwo;

    @NotNull
    private final Set<EnumC36065g> sublistChildren;

    @NotNull
    private final Set<EnumC36065g> sublistHeader;

    @NotNull
    private final Set<EnumC36065g> typesWithNoBottomPadding;

    @NotNull
    private final Set<EnumC36065g> typesWithNoHorizontalPadding;

    @NotNull
    private final Set<EnumC36065g> typesWithNoTopPadding;

    @NotNull
    private final Set<EnumC36065g> typesWithTopSpacingSix;

    /* compiled from: TripsEGCItemSpacer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC36065g.values().length];
            try {
                iArr[EnumC36065g.f138311d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36065g.f138331v0.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsEGCItemSpacer(@NotNull Resources resources, ScreenDimensionSource screenDimensionSource, Integer num, C36070l c36070l, Boolean bool, boolean z14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.recyclerViewAdapter = c36070l;
        this.enableGridLayout = bool;
        this.isTlAdaptiveLayoutExpEnabled = z14;
        this.spacingOne = resources.getDimensionPixelSize(C18515R.dimen.spacing__1x);
        this.spacingTwo = resources.getDimensionPixelSize(C18515R.dimen.spacing__2x);
        this.spacingThree = resources.getDimensionPixelSize(C18515R.dimen.spacing__3x);
        int dimensionPixelSize = resources.getDimensionPixelSize(C18515R.dimen.spacing__6x);
        this.spacingSix = dimensionPixelSize;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C18515R.dimen.spacing__12x);
        this.spacingTwelve = dimensionPixelSize2;
        this.dynamicBottom = num != null ? num.intValue() : dimensionPixelSize2;
        Integer numValueOf = screenDimensionSource != null ? Integer.valueOf(screenDimensionSource.getWidth()) : null;
        this.screenWidth = numValueOf;
        if (numValueOf != null) {
            dimensionPixelSize = resources.getDimensionPixelSize(numValueOf.intValue() < 600 ? C18515R.dimen.standard__spacing__layout_min_page_margin_small : C18515R.dimen.standard__spacing__layout_min_page_margin_large);
        }
        this.horizontalPageMargin = dimensionPixelSize;
        EnumC36065g enumC36065g = EnumC36065g.f138322o;
        EnumC36065g enumC36065g2 = EnumC36065g.f138313f;
        EnumC36065g enumC36065g3 = EnumC36065g.f138285L;
        EnumC36065g enumC36065g4 = EnumC36065g.f138317j;
        EnumC36065g enumC36065g5 = EnumC36065g.f138325r;
        EnumC36065g enumC36065g6 = EnumC36065g.f138297R;
        EnumC36065g enumC36065g7 = EnumC36065g.f138308X;
        EnumC36065g enumC36065g8 = EnumC36065g.f138331v0;
        this.typesWithNoTopPadding = C41081x.m123634j(enumC36065g, enumC36065g2, enumC36065g3, enumC36065g4, enumC36065g5, enumC36065g6, enumC36065g7, enumC36065g8);
        EnumC36065g enumC36065g9 = EnumC36065g.f138320m;
        EnumC36065g enumC36065g10 = EnumC36065g.f138295Q;
        this.typesWithNoHorizontalPadding = C41081x.m123634j(enumC36065g9, enumC36065g, enumC36065g10, enumC36065g6, enumC36065g7);
        this.sublistHeader = C41080w.m123628d(enumC36065g10);
        this.sublistChildren = C41080w.m123628d(enumC36065g6);
        this.typesWithNoBottomPadding = C41080w.m123628d(enumC36065g6);
        this.typesWithTopSpacingSix = C41081x.m123634j(EnumC36065g.f138324q, enumC36065g9, EnumC36065g.f138327t);
        this.adaptiveComponentTypes = C41081x.m123634j(EnumC36065g.f138311d, enumC36065g8);
    }

    private final void applyGridPadding(Rect outRect, EnumC36065g componentViewType, int position, int itemCount, int horizontal) {
        boolean z14;
        boolean z15;
        C36070l c36070l = this.recyclerViewAdapter;
        if (c36070l != null) {
            int iCalculateConsecutiveComponentIndex = RecyclerViewExtensionsKt.calculateConsecutiveComponentIndex(c36070l, position, componentViewType);
            boolean z16 = position == itemCount + (-1);
            boolean z17 = position == itemCount + (-2);
            boolean z18 = iCalculateConsecutiveComponentIndex % 2 == 0;
            if (RecyclerViewExtensionsKt.isStandaloneComponent(c36070l, componentViewType, position) && componentViewType == EnumC36065g.f138311d) {
                z14 = z16;
                z15 = true;
            } else {
                z14 = z16;
                z15 = false;
            }
            int iCalculateGridBottomPadding = calculateGridBottomPadding(componentViewType, z14, z17, z18, z15);
            if (z15) {
                int i14 = this.horizontalPageMargin;
                outRect.set(i14, this.spacingTwo, i14, iCalculateGridBottomPadding);
                return;
            }
            int i15 = componentViewType == EnumC36065g.f138311d ? this.spacingTwo : this.spacingOne;
            if (z18) {
                outRect.set(horizontal, i15, this.spacingTwo, iCalculateGridBottomPadding);
            } else {
                outRect.set(this.spacingTwo, i15, horizontal, iCalculateGridBottomPadding);
            }
        }
    }

    private final int calculateGridBottomPadding(EnumC36065g currentViewType, boolean isLastComponent, boolean isSecondLastComponent, boolean isLeftItemInGrid, boolean isStandaloneComponent) {
        if (isLastComponent) {
            return this.dynamicBottom;
        }
        if (!isStandaloneComponent && isSecondLastComponent && isLeftItemInGrid) {
            return this.dynamicBottom;
        }
        if (currentViewType == EnumC36065g.f138331v0) {
            return 0;
        }
        return this.spacingTwo;
    }

    private final boolean shouldApplyGridPadding(EnumC36065g componentViewType, int position) {
        return this.adaptiveComponentTypes.contains(componentViewType) && Intrinsics.m123810e(this.enableGridLayout, Boolean.TRUE) && this.isTlAdaptiveLayoutExpEnabled && isContainerThemeAdaptive(position);
    }

    public final Integer getAdaptiveTopSpacing(@NotNull EnumC36065g currentType, EnumC36065g previousType, int position) {
        Intrinsics.checkNotNullParameter(currentType, "currentType");
        boolean z14 = this.adaptiveComponentTypes.contains(currentType) && previousType == currentType && isContainerThemeAdaptive(position);
        Integer num = this.screenWidth;
        boolean z15 = (num != null ? num.intValue() : 0) < 600;
        if (this.isTlAdaptiveLayoutExpEnabled && z15) {
            if (currentType == EnumC36065g.f138312e && CollectionsKt.m123339k0(this.adaptiveComponentTypes, previousType) && isContainerThemeAdaptive(position - 1)) {
                return Integer.valueOf(this.spacingSix);
            }
            if (z14) {
                int i14 = WhenMappings.$EnumSwitchMapping$0[currentType.ordinal()];
                if (i14 == 1) {
                    return Integer.valueOf(this.spacingSix);
                }
                if (i14 != 2) {
                    return null;
                }
                return Integer.valueOf(this.spacingThree);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    @Override // j23.InterfaceC36064f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getItemOffsets(@org.jetbrains.annotations.NotNull android.graphics.Rect r9, @org.jetbrains.annotations.NotNull j23.EnumC36065g r10, int r11, int r12, j23.EnumC36065g r13) {
        /*
            r8 = this;
            java.lang.String r0 = "outRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "componentViewType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Integer r0 = r8.getAdaptiveTopSpacing(r10, r13, r11)
            r1 = 0
            if (r0 == 0) goto L17
            int r13 = r0.intValue()
            goto L5d
        L17:
            j23.g r0 = j23.EnumC36065g.f138313f
            if (r10 != r0) goto L20
            if (r11 != 0) goto L20
            int r13 = r8.spacingThree
            goto L5d
        L20:
            java.util.Set<j23.g> r0 = r8.typesWithNoTopPadding
            boolean r0 = r0.contains(r10)
            if (r0 != 0) goto L56
            j23.g r0 = j23.EnumC36065g.f138325r
            if (r13 != r0) goto L2d
            goto L56
        L2d:
            java.util.Set<j23.g> r0 = r8.typesWithTopSpacingSix
            boolean r0 = r0.contains(r10)
            if (r0 != 0) goto L5b
            j23.g r0 = j23.EnumC36065g.f138327t
            if (r13 != r0) goto L3a
            goto L5b
        L3a:
            j23.g r0 = j23.EnumC36065g.f138265B
            if (r10 != r0) goto L41
            int r13 = r8.spacingTwelve
            goto L5d
        L41:
            java.util.Set<j23.g> r0 = r8.sublistHeader
            boolean r0 = r0.contains(r10)
            if (r0 == 0) goto L58
            java.util.Set<j23.g> r0 = r8.sublistChildren
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r13 = kotlin.collections.CollectionsKt.m123339k0(r0, r13)
            if (r13 == 0) goto L56
            int r13 = r8.spacingTwo
            goto L5d
        L56:
            r13 = r1
            goto L5d
        L58:
            int r13 = r8.spacingThree
            goto L5d
        L5b:
            int r13 = r8.spacingSix
        L5d:
            int r0 = r12 + (-1)
            if (r11 != r0) goto L6c
            java.util.Set<j23.g> r0 = r8.typesWithNoBottomPadding
            boolean r0 = r0.contains(r10)
            if (r0 != 0) goto L6c
            int r0 = r8.dynamicBottom
            goto L6d
        L6c:
            r0 = r1
        L6d:
            java.util.Set<j23.g> r2 = r8.typesWithNoHorizontalPadding
            boolean r2 = r2.contains(r10)
            if (r2 == 0) goto L77
        L75:
            r7 = r1
            goto L7a
        L77:
            int r1 = r8.horizontalPageMargin
            goto L75
        L7a:
            boolean r1 = r8.shouldApplyGridPadding(r10, r11)
            if (r1 == 0) goto L89
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r2.applyGridPadding(r3, r4, r5, r6, r7)
            return
        L89:
            r3 = r9
            r3.set(r7, r13, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.TripsEGCItemSpacer.getItemOffsets(android.graphics.Rect, j23.g, int, int, j23.g):void");
    }

    public final boolean isContainerThemeAdaptive(int position) {
        List<AbstractC36062d<?>> currentList;
        AbstractC36062d abstractC36062d;
        C36070l c36070l = this.recyclerViewAdapter;
        Object objMo107865b = (c36070l == null || (currentList = c36070l.getCurrentList()) == null || (abstractC36062d = (AbstractC36062d) CollectionsKt.m123365x0(currentList, position)) == null) ? null : abstractC36062d.mo107865b();
        TripsFullBleedImageCardViewModel tripsFullBleedImageCardViewModel = objMo107865b instanceof TripsFullBleedImageCardViewModel ? (TripsFullBleedImageCardViewModel) objMo107865b : null;
        EnumC24123c containerTheme = tripsFullBleedImageCardViewModel != null ? tripsFullBleedImageCardViewModel.getContainerTheme() : null;
        EnumC24123c enumC24123c = EnumC24123c.f85172e;
        if (containerTheme == enumC24123c) {
            return true;
        }
        TripsImageSlimCardViewModel tripsImageSlimCardViewModel = objMo107865b instanceof TripsImageSlimCardViewModel ? (TripsImageSlimCardViewModel) objMo107865b : null;
        return (tripsImageSlimCardViewModel != null ? tripsImageSlimCardViewModel.getContainerTheme() : null) == enumC24123c;
    }

    public /* synthetic */ TripsEGCItemSpacer(Resources resources, ScreenDimensionSource screenDimensionSource, Integer num, C36070l c36070l, Boolean bool, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(resources, (i14 & 2) != 0 ? null : screenDimensionSource, (i14 & 4) != 0 ? null : num, (i14 & 8) != 0 ? null : c36070l, (i14 & 16) != 0 ? null : bool, (i14 & 32) != 0 ? false : z14);
    }
}

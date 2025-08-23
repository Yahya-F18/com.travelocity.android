package com.expedia.bookings.launch.widget;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchListDividerDecoration.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/LaunchListDividerDecoration;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "", "marginOne", "I", "marginThree", "marginSix", "marginTwelve", "", "typesTopMargin0", "Ljava/util/Set;", "typesTopMargin1", "typesTopMargin3", "typesTopMargin12", "typesNoHorizontalMargin", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchListDividerDecoration extends RecyclerView.AbstractC4677o {
    public static final int $stable = 8;
    private final int marginOne;
    private final int marginSix;
    private final int marginThree;
    private final int marginTwelve;

    @NotNull
    private final Set<Integer> typesNoHorizontalMargin;

    @NotNull
    private final Set<Integer> typesTopMargin0;

    @NotNull
    private final Set<Integer> typesTopMargin1;

    @NotNull
    private final Set<Integer> typesTopMargin12;

    @NotNull
    private final Set<Integer> typesTopMargin3;

    public LaunchListDividerDecoration(@NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.marginOne = fetchResources.dimenPixelSize(C18515R.dimen.spacing__1x);
        this.marginThree = fetchResources.dimenPixelSize(C18515R.dimen.spacing__3x);
        this.marginSix = fetchResources.dimenPixelSize(C18515R.dimen.spacing__6x);
        this.marginTwelve = fetchResources.dimenPixelSize(C18515R.dimen.spacing__12x);
        int i14 = LaunchDataItem.BRAND_HEADER;
        Integer numValueOf = Integer.valueOf(i14);
        int i15 = LaunchDataItem.LOB_VIEW;
        Integer numValueOf2 = Integer.valueOf(i15);
        int i16 = LaunchDataItem.SIMPLIFIED_LOB_VIEW;
        Integer numValueOf3 = Integer.valueOf(i16);
        int i17 = LaunchDataItem.COLLAPSED_LOB_VIEW;
        this.typesTopMargin0 = C41081x.m123634j(numValueOf, numValueOf2, numValueOf3, Integer.valueOf(i17));
        this.typesTopMargin1 = C41080w.m123628d(Integer.valueOf(LaunchDataItem.SECTION_SUBHEADER_VIEW));
        this.typesTopMargin3 = C41081x.m123634j(Integer.valueOf(LaunchDataItem.TRIPS_SEE_ALL_BUTTON), Integer.valueOf(LaunchDataItem.MERCHANDISING));
        this.typesTopMargin12 = C41080w.m123628d(Integer.valueOf(LaunchDataItem.SECTION_HEADER_VIEW));
        this.typesNoHorizontalMargin = C41081x.m123634j(Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(LaunchDataItem.MEGA_HERO_VIEW));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getItemOffsets(@org.jetbrains.annotations.NotNull android.graphics.Rect r6, @org.jetbrains.annotations.NotNull android.view.View r7, @org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView r8, @org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView.C4659a0 r9) {
        /*
            r5 = this;
            java.lang.String r0 = "outRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r7 = r8.getChildAdapterPosition(r7)
            androidx.recyclerview.widget.RecyclerView$h r8 = r8.getAdapter()
            r9 = 0
            if (r8 == 0) goto Lb2
            if (r7 < 0) goto Lb2
            int r0 = r8.getItemCount()
            if (r7 >= r0) goto Lb2
            int r0 = r8.getItemViewType(r7)
            if (r7 <= 0) goto L38
            int r1 = r7 + (-1)
            int r1 = r8.getItemViewType(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L39
        L38:
            r1 = 0
        L39:
            java.util.Set<java.lang.Integer> r2 = r5.typesNoHorizontalMargin
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L47
            r2 = r9
            goto L49
        L47:
            int r2 = r5.marginSix
        L49:
            java.util.Set<java.lang.Integer> r3 = r5.typesTopMargin0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L57
            r1 = r9
            goto La0
        L57:
            java.util.Set<java.lang.Integer> r3 = r5.typesTopMargin1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L66
            int r1 = r5.marginOne
            goto La0
        L66:
            java.util.Set<java.lang.Integer> r3 = r5.typesTopMargin3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L75
            int r1 = r5.marginThree
            goto La0
        L75:
            java.util.Set<java.lang.Integer> r3 = r5.typesTopMargin12
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L84
            int r1 = r5.marginTwelve
            goto La0
        L84:
            int r3 = com.expedia.bookings.androidcommon.utils.LaunchDataItem.SECTION_HEADER_VIEW
            if (r1 != 0) goto L89
            goto L8f
        L89:
            int r4 = r1.intValue()
            if (r4 == r3) goto L9e
        L8f:
            int r3 = com.expedia.bookings.androidcommon.utils.LaunchDataItem.SECTION_SUBHEADER_VIEW
            if (r1 != 0) goto L94
            goto L9b
        L94:
            int r1 = r1.intValue()
            if (r1 != r3) goto L9b
            goto L9e
        L9b:
            int r1 = r5.marginSix
            goto La0
        L9e:
            int r1 = r5.marginThree
        La0:
            int r3 = com.expedia.bookings.androidcommon.utils.LaunchDataItem.MERCHANDISING
            if (r0 != r3) goto Lae
            int r8 = r8.getItemCount()
            int r8 = r8 + (-1)
            if (r7 != r8) goto Lae
            int r9 = r5.marginTwelve
        Lae:
            r6.set(r2, r1, r2, r9)
            return
        Lb2:
            r6.set(r9, r9, r9, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.widget.LaunchListDividerDecoration.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$a0):void");
    }
}

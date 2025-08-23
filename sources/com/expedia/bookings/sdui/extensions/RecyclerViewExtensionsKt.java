package com.expedia.bookings.sdui.extensions;

import androidx.recyclerview.widget.RecyclerView;
import j23.EnumC36065g;
import kotlin.C7543h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecyclerViewExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a)\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/recyclerview/widget/RecyclerView$h;", "", "position", "offset", "Lj23/g;", "getEGComponentViewTypeAtPosition", "(Landroidx/recyclerview/widget/RecyclerView$h;II)Lj23/g;", "egComponentViewType", "", "isStandaloneComponent", "(Landroidx/recyclerview/widget/RecyclerView$h;Lj23/g;I)Z", "componentType", "calculateConsecutiveComponentIndex", "(Landroidx/recyclerview/widget/RecyclerView$h;ILj23/g;)I", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RecyclerViewExtensionsKt {
    public static final int calculateConsecutiveComponentIndex(@NotNull RecyclerView.AbstractC4670h<?> abstractC4670h, int i14, @NotNull EnumC36065g componentType) {
        Intrinsics.checkNotNullParameter(abstractC4670h, "<this>");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            i15 = getEGComponentViewTypeAtPosition$default(abstractC4670h, i16, 0, 2, null) == componentType ? i15 + 1 : 0;
        }
        return i15;
    }

    public static final EnumC36065g getEGComponentViewTypeAtPosition(@NotNull RecyclerView.AbstractC4670h<?> abstractC4670h, int i14, int i15) {
        Intrinsics.checkNotNullParameter(abstractC4670h, "<this>");
        int i16 = i14 + i15;
        IntRange intRangeM123966D = C41123b.m123966D(0, abstractC4670h.getItemCount());
        int first = intRangeM123966D.getFirst();
        if (i16 <= intRangeM123966D.getLast() && first <= i16) {
            int itemViewType = abstractC4670h.getItemViewType(i16);
            C7543h c7543h = C7543h.f38867a;
            if (c7543h.m31527b(itemViewType)) {
                return c7543h.m31526a(itemViewType);
            }
        }
        return null;
    }

    public static /* synthetic */ EnumC36065g getEGComponentViewTypeAtPosition$default(RecyclerView.AbstractC4670h abstractC4670h, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return getEGComponentViewTypeAtPosition(abstractC4670h, i14, i15);
    }

    public static final boolean isStandaloneComponent(@NotNull RecyclerView.AbstractC4670h<?> abstractC4670h, @NotNull EnumC36065g egComponentViewType, int i14) {
        Intrinsics.checkNotNullParameter(abstractC4670h, "<this>");
        Intrinsics.checkNotNullParameter(egComponentViewType, "egComponentViewType");
        if (getEGComponentViewTypeAtPosition$default(abstractC4670h, i14, 0, 2, null) != egComponentViewType) {
            return false;
        }
        return ((getEGComponentViewTypeAtPosition(abstractC4670h, i14, 1) == egComponentViewType) || (getEGComponentViewTypeAtPosition(abstractC4670h, i14, -1) == egComponentViewType)) ? false : true;
    }
}

package com.expedia.bookings.sdui.triplist;

import androidx.recyclerview.widget.GridLayoutManager;
import com.expedia.bookings.sdui.TripsFullBleedImageCardViewModel;
import com.expedia.bookings.sdui.TripsImageSlimCardViewModel;
import com.expedia.bookings.sdui.extensions.RecyclerViewExtensionsKt;
import e53.EnumC24123c;
import j23.AbstractC36062d;
import j23.C36070l;
import j23.EnumC36065g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdaptiveSpanSizeLookup.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/AdaptiveSpanSizeLookup;", "Landroidx/recyclerview/widget/GridLayoutManager$c;", "Lj23/l;", "adapter", "<init>", "(Lj23/l;)V", "", "position", "getSpanSize", "(I)I", "Lj23/l;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AdaptiveSpanSizeLookup extends GridLayoutManager.AbstractC4652c {
    public static final int $stable = C36070l.f138343h;

    @NotNull
    private final C36070l adapter;

    public AdaptiveSpanSizeLookup(@NotNull C36070l adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC4652c
    public int getSpanSize(int position) {
        List<AbstractC36062d<?>> currentList = this.adapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        AbstractC36062d abstractC36062d = (AbstractC36062d) CollectionsKt.m123365x0(currentList, position);
        Object viewModel = abstractC36062d != null ? abstractC36062d.getViewModel() : null;
        if (!(viewModel instanceof TripsFullBleedImageCardViewModel)) {
            return ((viewModel instanceof TripsImageSlimCardViewModel) && ((TripsImageSlimCardViewModel) viewModel).getContainerTheme() == EnumC24123c.f85172e) ? 1 : 2;
        }
        TripsFullBleedImageCardViewModel tripsFullBleedImageCardViewModel = (TripsFullBleedImageCardViewModel) viewModel;
        EnumC24123c containerTheme = tripsFullBleedImageCardViewModel.getContainerTheme();
        EnumC24123c enumC24123c = EnumC24123c.f85172e;
        return (!(containerTheme == enumC24123c && RecyclerViewExtensionsKt.isStandaloneComponent(this.adapter, EnumC36065g.f138311d, position)) && tripsFullBleedImageCardViewModel.getContainerTheme() == enumC24123c) ? 1 : 2;
    }
}

package com.expedia.hotels.searchresults.infoDialog;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: HotelInfoDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R1\u0010\b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u0007*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialogViewModel;", "", "<init>", "()V", "Lvt3/b;", "", "", "kotlin.jvm.PlatformType", "featuredAmenitiesStream", "Lvt3/b;", "getFeaturedAmenitiesStream", "()Lvt3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelInfoDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<List<String>> featuredAmenitiesStream;

    public HotelInfoDialogViewModel() {
        C78332b<List<String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.featuredAmenitiesStream = c78332bM246056c;
    }

    @NotNull
    public final C78332b<List<String>> getFeaturedAmenitiesStream() {
        return this.featuredAmenitiesStream;
    }
}

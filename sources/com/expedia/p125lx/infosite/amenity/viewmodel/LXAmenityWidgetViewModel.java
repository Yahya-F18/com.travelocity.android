package com.expedia.p125lx.infosite.amenity.viewmodel;

import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.amenity.data.AmenityInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXAmenityWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "Lcom/expedia/lx/infosite/amenity/data/AmenityInfo;", "getAmenityStream", "()Lvt3/b;", "amenityStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXAmenityWidgetViewModel {
    @NotNull
    C78332b<List<AmenityInfo>> getAmenityStream();

    @NotNull
    LXDependencySource getLxDependencySource();
}

package com.expedia.p125lx.infosite.amenity.viewmodel;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.amenity.data.AmenityInfo;
import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.List;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityIcon;
import vt3.C78332b;

/* compiled from: LXAmenityWidgetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R4\u0010\u0014\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0012 \u0013*\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModelImpl;", "Lcom/expedia/lx/infosite/amenity/viewmodel/LXAmenityWidgetViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "", "Lwk/y1;", "features", "Lcom/expedia/lx/infosite/data/DistanceIconObject;", "distanceIconObject", "", "prepareAmenities", "(Ljava/util/List;Lcom/expedia/lx/infosite/data/DistanceIconObject;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "Lcom/expedia/lx/infosite/amenity/data/AmenityInfo;", "kotlin.jvm.PlatformType", "amenityStream", "Lvt3/b;", "getAmenityStream", "()Lvt3/b;", "", "defaultIcon", "I", "numOfAmenitiesToBeShown", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXAmenityWidgetViewModelImpl implements LXAmenityWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<List<AmenityInfo>> amenityStream;
    private final int defaultIcon;

    @NotNull
    private final LXDependencySource lxDependencySource;
    private final int numOfAmenitiesToBeShown;

    public LXAmenityWidgetViewModelImpl(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<List<AmenityInfo>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.amenityStream = c78332bM246056c;
        this.defaultIcon = C18515R.drawable.icon__done;
        this.numOfAmenitiesToBeShown = 3;
    }

    public static /* synthetic */ void prepareAmenities$default(LXAmenityWidgetViewModelImpl lXAmenityWidgetViewModelImpl, List list, DistanceIconObject distanceIconObject, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            distanceIconObject = null;
        }
        lXAmenityWidgetViewModelImpl.prepareAmenities(list, distanceIconObject);
    }

    @Override // com.expedia.p125lx.infosite.amenity.viewmodel.LXAmenityWidgetViewModel
    @NotNull
    public C78332b<List<AmenityInfo>> getAmenityStream() {
        return this.amenityStream;
    }

    @Override // com.expedia.p125lx.infosite.amenity.viewmodel.LXAmenityWidgetViewModel
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    public final void prepareAmenities(List<ActivityIcon> features, DistanceIconObject distanceIconObject) {
        List<ActivityIcon> listI1;
        ArrayList arrayList = new ArrayList();
        if (features != null && (listI1 = CollectionsKt.m123336i1(features, this.numOfAmenitiesToBeShown)) != null) {
            for (ActivityIcon activityIcon : listI1) {
                Integer iconDrawableIdFromName = getLxDependencySource().getNamedDrawableFinder().getIconDrawableIdFromName(activityIcon.getIcon().getIcon().getId());
                int i14 = this.defaultIcon;
                if (iconDrawableIdFromName != null && iconDrawableIdFromName.intValue() == i14) {
                    arrayList.add(new AmenityInfo(iconDrawableIdFromName.intValue(), activityIcon.getLabel(), C10001R.color.success_green, C10001R.color.success_green, getLxDependencySource().getFontProvider().getFont(EnumC72525i.f292907j)));
                } else {
                    arrayList.add(new AmenityInfo(iconDrawableIdFromName != null ? iconDrawableIdFromName.intValue() : this.defaultIcon, activityIcon.getLabel(), 0, 0, getLxDependencySource().getFontProvider().getFont(EnumC72525i.f292902e), 12, null));
                }
            }
        }
        if (distanceIconObject != null) {
            arrayList.add(new AmenityInfo(distanceIconObject.getIcon(), distanceIconObject.getLabel(), 0, 0, getLxDependencySource().getFontProvider().getFont(EnumC72525i.f292902e), 12, null));
        }
        getAmenityStream().onNext(arrayList);
    }
}

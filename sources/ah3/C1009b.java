package ah3;

import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lah3/b;", "", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "", "", "templateKeyComponents", "b", "(Ljava/util/List;)Ljava/util/List;", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah3.b */
/* loaded from: classes6.dex */
public final class C1009b {

    /* renamed from: c */
    public static final int f4930c = 8;

    /* renamed from: d */
    @NotNull
    public static final List<String> f4931d = C41063f.m123530q(EnumC1008a.f4920h.getId(), EnumC1008a.f4924l.getId());

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UserState userState;

    public C1009b(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        this.userState = userState;
    }

    @NotNull
    /* renamed from: a */
    public final Set<KeyComponent> m3111a() {
        ScreenId screenId = ScreenId.MERCHANDISING;
        int i14 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        KeyComponentValidator keyComponentValidator = null;
        return C41081x.m123634j(new KeyComponent(screenId, EnumC1008a.f4922j, C41063f.m123530q("CollectionLodgingCarouselComponentLoad", "DiscoveryPackageCollection", "DiscoveryFlightCollection"), null, 8, null), new KeyComponent(screenId, EnumC1008a.f4923k, C41062e.m123518e("CollectionLodgingCarouselComponentLoad"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4920h, C41062e.m123518e("managedBannerContent"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4921i, C41062e.m123518e("TravelContentText"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4924l, C41062e.m123518e("TravelContentText"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4919g, C41062e.m123518e("TravelContentText"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4925m, C41062e.m123518e("TravelContentText"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4918f, C41062e.m123518e("LodgingSearchFormQuery"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, EnumC1008a.f4917e, C41062e.m123518e("ProductSelectorQuery"), keyComponentValidator, i14, defaultConstructorMarker));
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m3112b(@NotNull List<String> templateKeyComponents) {
        Intrinsics.checkNotNullParameter(templateKeyComponents, "templateKeyComponents");
        ArrayList arrayList = new ArrayList();
        for (Object obj : templateKeyComponents) {
            String str = (String) obj;
            Set<KeyComponent> setM3111a = m3111a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(setM3111a, 10));
            Iterator<T> it = setM3111a.iterator();
            while (it.hasNext()) {
                arrayList2.add(((KeyComponent) it.next()).getComponentId().getId());
            }
            if (arrayList2.contains(str)) {
                arrayList.add(obj);
            }
        }
        if (!this.userState.isUserAuthenticated()) {
            return CollectionsKt.m123336i1(arrayList, 4);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!f4931d.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        return CollectionsKt.m123336i1(arrayList3, 4);
    }
}

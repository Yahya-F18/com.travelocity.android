package zw2;

import bd0.MapIcon;
import bd0.TripMapResponse;
import bd0.TripUIFullScreenMap;
import bd0.TripUIStaticMap;
import bd0.TripsUICloseMapFloatingActionButton;
import bd0.TripsUIStaticMapAction;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EgdsBasicMap;
import ke.EgdsDynamicMapConfig;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import md0.on0;
import md0.sn0;
import md0.uh1;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;
import zc0.SharedUIAndroid_TabletTripMapQuery;

/* compiled from: TripsFullScreenTabletMapDefaultData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lzw2/o0;", "", "<init>", "()V", "Lke/n0;", "b", "Lke/n0;", "egdsMap", "Lbd0/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbd0/l;", "getTripsFullScreenMap", "()Lbd0/l;", "tripsFullScreenMap", "Lbd0/h$a;", "d", "Lbd0/h$a;", "tripsFullScreenMapResponse", "Lbd0/o0$b;", "e", "Lbd0/o0$b;", "tripFullScreenButton", "Lzc0/a$c;", PhoneLaunchActivity.TAG, "Lzc0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzc0/a$c;", "tripsTabletMapDataProvider", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zw2.o0 */
/* loaded from: classes2.dex */
public final class C88808o0 {

    /* renamed from: a */
    @NotNull
    public static final C88808o0 f367296a = new C88808o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EgdsBasicMap egdsMap;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final TripUIFullScreenMap tripsFullScreenMap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final TripMapResponse.FullScreenMap tripsFullScreenMapResponse;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final TripsUIStaticMapAction.CloseButton tripFullScreenButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final SharedUIAndroid_TabletTripMapQuery.TripMap tripsTabletMapDataProvider;

    /* renamed from: g */
    public static final int f367302g;

    static {
        EgdsBasicMap egdsBasicMap = new EgdsBasicMap(new EgdsBasicMap.Center("", new Coordinates(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE)), null, 0, null, C41063f.m123527n(), on0.f197148h, new EgdsBasicMap.Config("", new EgdsDynamicMapConfig("Access Token", null, null, sn0.f200916g, null), null), null, null);
        egdsMap = egdsBasicMap;
        TripUIFullScreenMap.Map map = new TripUIFullScreenMap.Map("", egdsBasicMap);
        List listM123527n = C41063f.m123527n();
        vr0 vr0Var = vr0.f205000g;
        TripsUICloseMapFloatingActionButton.Analytics analytics = new TripsUICloseMapFloatingActionButton.Analytics("", new ClientSideAnalytics("", "", vr0Var));
        uh1 uh1Var = uh1.SMALL;
        Boolean bool = Boolean.FALSE;
        TripUIFullScreenMap tripUIFullScreenMap = new TripUIFullScreenMap(map, null, listM123527n, new TripUIFullScreenMap.CloseButton("", new TripsUICloseMapFloatingActionButton("", analytics, new TripsUICloseMapFloatingActionButton.Icon("", new MapIcon("", "close", uh1Var, null, "icon__close", bool)))), C41062e.m123518e(new TripUIFullScreenMap.EnrichedCard("", null, null, null)));
        tripsFullScreenMap = tripUIFullScreenMap;
        TripMapResponse.FullScreenMap fullScreenMap = new TripMapResponse.FullScreenMap("", tripUIFullScreenMap);
        tripsFullScreenMapResponse = fullScreenMap;
        TripsUIStaticMapAction.CloseButton closeButton = new TripsUIStaticMapAction.CloseButton("", new TripsUICloseMapFloatingActionButton("", new TripsUICloseMapFloatingActionButton.Analytics("", new ClientSideAnalytics("", "", vr0Var)), new TripsUICloseMapFloatingActionButton.Icon("", new MapIcon("", "close", uh1Var, null, "icon__close", bool))));
        tripFullScreenButton = closeButton;
        tripsTabletMapDataProvider = new SharedUIAndroid_TabletTripMapQuery.TripMap("", new TripMapResponse(fullScreenMap, new TripMapResponse.StaticMap("", new TripUIStaticMap(new TripUIStaticMap.Map("", egdsBasicMap), new TripUIStaticMap.OpenMapAction("", new TripsUIStaticMapAction(new TripsUIStaticMapAction.Content(closeButton, new TripsUIStaticMapAction.Map("", new TripUIFullScreenMap(new TripUIFullScreenMap.Map("", egdsBasicMap), null, C41063f.m123527n(), new TripUIFullScreenMap.CloseButton("", closeButton.getTripsUICloseMapFloatingActionButton()), C41062e.m123518e(new TripUIFullScreenMap.EnrichedCard("", null, null, null))))), new TripsUIStaticMapAction.Analytics("", new ClientSideAnalytics("", "", null))))))));
        f367302g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final SharedUIAndroid_TabletTripMapQuery.TripMap m279109a() {
        return tripsTabletMapDataProvider;
    }
}

package tv1;

import ac.AffiliatesCuratedTripMapFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import android.content.Context;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import ke.EgdsBasicMap;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import uk1.C75879b;
import yq1.DynamicMapData;
import yq1.DynamicMapMarkers;

/* compiled from: MapFactory.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lke/n0;", "", "isStaticMap", "Lyq1/a;", PhoneLaunchActivity.TAG, "(Lke/n0;Z)Lyq1/a;", "Landroid/content/Context;", "context", "Ln0/i1;", "Ltv1/w;", "isContentShow", "", "selectedFeatureId", "Ltz2/v;", "tracking", "Lac/o2;", "curatedTrip", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ln0/i1;Ln0/i1;Ltz2/v;Lac/o2;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tv1.v */
/* loaded from: classes18.dex */
public final class C74223v {
    @NotNull
    /* renamed from: c */
    public static final EGMapConfiguration m233924c(@NotNull Context context, @NotNull final InterfaceC53449i1<SelectedItem> isContentShow, @NotNull final InterfaceC53449i1<String> selectedFeatureId, @NotNull final InterfaceC74590v tracking, final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isContentShow, "isContentShow");
        Intrinsics.checkNotNullParameter(selectedFeatureId, "selectedFeatureId");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        return new EGMapConfiguration(5.0f, null, null, true, false, 0, 0, 0, 0, 0, 0, 5.0f, 18.0f, 0, null, new C74220s(context, false), C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED), null, null, new EGMapFeatureClickedListener() { // from class: tv1.t
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                C74223v.m233925d(selectedFeatureId, isContentShow, affiliatesCuratedTripSuccessResponseFragment, tracking, mapFeature);
            }
        }, null, new EGMapClickedListener() { // from class: tv1.u
            @Override // com.expedia.android.maps.api.EGMapClickedListener
            public final void onMapClick(EGLatLng eGLatLng) {
                C74223v.m233926e(isContentShow, eGLatLng);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new EGMapStyleConfiguration(false, false, false, false, false, null, null, null, null, null, 1022, null), null, null, -2725914, 447, null);
    }

    /* renamed from: d */
    public static final void m233925d(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC74590v interfaceC74590v, MapFeature it) {
        AffiliatesCuratedTripSuccessResponseFragment.Map map;
        AffiliatesCuratedTripMapFragment affiliatesCuratedTripMapFragment;
        List<AffiliatesCuratedTripMapFragment.Card> listM1448a;
        Object next;
        AffiliatesCuratedTripMapFragment.SelectAction selectAction;
        List<AffiliatesCuratedTripMapFragment.Analytic> listM1464a;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it.getId());
        interfaceC53449i12.setValue(new SelectedItem(true, it));
        if (affiliatesCuratedTripSuccessResponseFragment == null || (map = affiliatesCuratedTripSuccessResponseFragment.getMap()) == null || (affiliatesCuratedTripMapFragment = map.getAffiliatesCuratedTripMapFragment()) == null || (listM1448a = affiliatesCuratedTripMapFragment.m1448a()) == null) {
            return;
        }
        Iterator<T> it4 = listM1448a.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            } else {
                next = it4.next();
                if (Intrinsics.m123810e(((AffiliatesCuratedTripMapFragment.Card) next).getId(), it.getId())) {
                    break;
                }
            }
        }
        AffiliatesCuratedTripMapFragment.Card card = (AffiliatesCuratedTripMapFragment.Card) next;
        if (card == null || (selectAction = card.getSelectAction()) == null || (listM1464a = selectAction.m1464a()) == null) {
            return;
        }
        Iterator<T> it5 = listM1464a.iterator();
        while (it5.hasNext()) {
            C75879b.m237767X(interfaceC74590v, null, ((AffiliatesCuratedTripMapFragment.Analytic) it5.next()).getPayload(), 1, null);
        }
    }

    /* renamed from: e */
    public static final void m233926e(InterfaceC53449i1 interfaceC53449i1, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(new SelectedItem(false, null, 2, null));
    }

    @NotNull
    /* renamed from: f */
    public static final DynamicMapData m233927f(@NotNull EgdsBasicMap egdsBasicMap, boolean z14) {
        Intrinsics.checkNotNullParameter(egdsBasicMap, "<this>");
        EgdsBasicMap.Bounds bounds = egdsBasicMap.getBounds();
        EgdsBasicMap.Center center = egdsBasicMap.getCenter();
        EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions = egdsBasicMap.getCenteredBoundsOptions();
        Integer zoom = egdsBasicMap.getZoom();
        EgdsBasicMap.Config config = egdsBasicMap.getConfig();
        String label = egdsBasicMap.getLabel();
        return new DynamicMapData(bounds, center, centeredBoundsOptions, egdsBasicMap.getInitialViewport(), zoom, new DynamicMapMarkers(egdsBasicMap.m120770i()), config, label, z14, null, 512, null);
    }

    /* renamed from: g */
    public static /* synthetic */ DynamicMapData m233928g(EgdsBasicMap egdsBasicMap, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m233927f(egdsBasicMap, z14);
    }
}

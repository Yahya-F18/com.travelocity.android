package zw2;

import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ir1.EnumC35430a;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jr1.C37918i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import le3.AbstractC43729c;
import le3.EGDSMapPinData;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMapFactory.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0015\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#J/\u0010$\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%R*\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&¨\u0006'"}, m122960d2 = {"Lzw2/y0;", "Lcom/expedia/android/maps/api/MarkerFactory;", "Lkotlin/Function2;", "Lcom/expedia/android/maps/api/MapFeature;", "Lle3/a;", "Lcom/expedia/android/maps/api/EGMarker;", "Lcom/eg/shareduicomponents/trips/tripsMap/EGMarkerGenerator;", "markerGenerator", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "mapFeature", "generateEGMarker", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/api/EGMarker;", "", PillElement.JSON_PROPERTY_LABEL, "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "isSaved", "pinText", "isFocalMarker", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/expedia/android/maps/api/MapFeature;ZLjava/lang/String;Z)Lle3/a;", "qualifiers", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)I", "feature", "g", "(Lcom/expedia/android/maps/api/MapFeature;Z)Lle3/a;", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "generateClusterMarker", "(Lcom/expedia/android/maps/clustering/EGMapCluster;)Lcom/expedia/android/maps/api/EGMarker;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/expedia/android/maps/api/MapFeature;)Lle3/a;", "e", "(ZZLcom/expedia/android/maps/api/MapFeature;Ljava/lang/String;)Lle3/a;", "Lkotlin/jvm/functions/Function2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.y0 */
/* loaded from: classes2.dex */
public final class C88828y0 implements MarkerFactory {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<MapFeature, EGDSMapPinData, EGMarker> markerGenerator;

    /* JADX WARN: Multi-variable type inference failed */
    public C88828y0(@NotNull Function2<? super MapFeature, ? super EGDSMapPinData, ? extends EGMarker> markerGenerator) {
        Intrinsics.checkNotNullParameter(markerGenerator, "markerGenerator");
        this.markerGenerator = markerGenerator;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSMapPinData m279185b(C88828y0 c88828y0, MapFeature mapFeature, boolean z14, String str, boolean z15, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        return c88828y0.m279186a(mapFeature, z14, str, z15);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSMapPinData m279186a(@NotNull MapFeature mapFeature, boolean isSaved, @NotNull String pinText, boolean isFocalMarker) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        Intrinsics.checkNotNullParameter(pinText, "pinText");
        for (String str : mapFeature.get_qualifiers()) {
            if (Intrinsics.m123810e(str, EnumC35430a.f135356q.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135334A.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135364y.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135353n.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135346g.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135354o.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135355p.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135349j.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135347h.getValue())) {
                return new EGDSMapPinData(mapFeature.getIsHighlighted(), isSaved, !isFocalMarker ? new AbstractC43729c.g(m279190f(str)) : new AbstractC43729c.f(m279190f(str)), pinText, null, 0, null, null, 240, null);
            }
            if (Intrinsics.m123810e(str, EnumC35430a.f135363x.getValue())) {
                return new EGDSMapPinData(mapFeature.getIsHighlighted(), isSaved, new AbstractC43729c.b(m279190f(str)), pinText, null, 0, null, null, 240, null);
            }
        }
        return new EGDSMapPinData(mapFeature.getIsHighlighted(), isSaved, AbstractC43729c.d.f175097b, pinText, null, 0, null, null, 240, null);
    }

    /* renamed from: c */
    public final EGDSMapPinData m279187c(MapFeature mapFeature) {
        boolean zContains = mapFeature.get_qualifiers().contains(EnumC35430a.f135352m.getValue());
        boolean zContains2 = mapFeature.get_qualifiers().contains(EnumC35430a.f135365z.getValue());
        String strM279188d = !C41405k.m130398A(mapFeature.getName(), "null", false) ? m279188d(mapFeature.getName()) : "";
        return C88789g.m279017b(mapFeature, EnumC88776b1.f367143e) ? m279191g(mapFeature, zContains2) : mapFeature.get_qualifiers().contains(EnumC35430a.f135363x.getValue()) ? m279185b(this, mapFeature, zContains2, strM279188d, false, 8, null) : m279189e(zContains, zContains2, mapFeature, strM279188d);
    }

    @NotNull
    /* renamed from: d */
    public final String m279188d(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        List<String> listSplit$default = StringsKt.split$default(label, new String[]{" "}, false, 0, 6, null);
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        int i14 = 1;
        for (String str : listSplit$default) {
            if (sb4.length() + str.length() > 20) {
                i14++;
                if (i14 > 3) {
                    break;
                }
                sb5.append((CharSequence) sb4);
                sb5.append("\n");
                sb4 = new StringBuilder();
            }
            sb4.append(str);
            sb4.append(" ");
        }
        sb5.append((CharSequence) sb4);
        if (i14 > 3) {
            sb5.append("....");
        }
        String string = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: e */
    public final EGDSMapPinData m279189e(boolean isFocalMarker, boolean isSaved, MapFeature mapFeature, String pinText) {
        return m279186a(mapFeature, isSaved, pinText, isFocalMarker);
    }

    /* renamed from: f */
    public final int m279190f(@NotNull String qualifiers) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return Intrinsics.m123810e(qualifiers, EnumC35430a.f135347h.getValue()) ? C18376R.drawable.icon__lob_flights : Intrinsics.m123810e(qualifiers, EnumC35430a.f135346g.getValue()) ? C18376R.drawable.icon__lob_activities : Intrinsics.m123810e(qualifiers, EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : Intrinsics.m123810e(qualifiers, EnumC35430a.f135353n.getValue()) ? C18376R.drawable.icon__shopping_cart : Intrinsics.m123810e(qualifiers, EnumC35430a.f135356q.getValue()) ? C18376R.drawable.icon__train : Intrinsics.m123810e(qualifiers, EnumC35430a.f135334A.getValue()) ? C18376R.drawable.icon__directions_bus : Intrinsics.m123810e(qualifiers, EnumC35430a.f135349j.getValue()) ? C18376R.drawable.icon__lob_cars : Intrinsics.m123810e(qualifiers, EnumC35430a.f135364y.getValue()) ? C18376R.drawable.icon__local_dining : C18376R.drawable.icon__circle_filled;
    }

    @NotNull
    /* renamed from: g */
    public final EGDSMapPinData m279191g(@NotNull MapFeature feature, boolean isSaved) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        boolean zM123810e = Intrinsics.m123810e(feature.getPrice(), "null");
        String str = FlightsConstants.MINUS_OPERATOR;
        if (!zM123810e) {
            String price = feature.getPrice();
            if (price.length() != 0) {
                str = price;
            }
        }
        String str2 = str;
        Set<String> set = feature.get_qualifiers();
        return new EGDSMapPinData(feature.getIsHighlighted(), isSaved, new AbstractC43729c.j(Integer.valueOf(set.contains(EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : set.contains(EnumC35430a.f135336C.getValue()) ? C18376R.drawable.icon__lob_vacation_rentals : C18376R.drawable.icon__circle_filled)), str2, null, 0, null, null, 240, null);
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) {
        String strName;
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        if (cluster.getClusterID().isEmpty()) {
            strName = cluster.getType().name();
        } else {
            Iterator<T> it = cluster.getClusterID().iterator();
            String str = "";
            while (it.hasNext()) {
                str = ((Object) str) + ((String) it.next());
            }
            strName = str;
        }
        return C37918i.m113625u(new EGDSMapPinData(false, false, AbstractC43729c.e.f175098b, cluster.getMapFeatures().size() + " " + ((Object) strName), null, 0, null, null, 243, null), cluster, null, 2, null);
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        return this.markerGenerator.invoke(mapFeature, m279187c(mapFeature));
    }
}

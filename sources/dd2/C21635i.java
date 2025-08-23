package dd2;

import ae2.C0709j1;
import ae2.PropertyMapConfiguration;
import android.content.res.Resources;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ir1.EnumC35430a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import sb2.C68175f;

/* compiled from: PropertyCardContentProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroid/content/res/Resources;", "resources", "Lae2/j1;", "mapListViewModel", "Lae2/x0;", "b", "(Landroid/content/res/Resources;Lae2/j1;)Lae2/x0;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dd2.i */
/* loaded from: classes19.dex */
public final class C21635i {
    /* renamed from: b */
    public static final PropertyMapConfiguration m63549b(Resources resources, C0709j1 c0709j1) {
        C68175f c68175f = new C68175f(resources, c0709j1);
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EnumC35430a enumC35430a = EnumC35430a.f135349j;
        return new PropertyMapConfiguration(false, false, null, false, false, new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, c68175f, setM123628d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new EGMapFeatureConfiguration(C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), MapFeature.MarkerType.PRICE)), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnClick.SELECT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT))), null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.HIGHLIGHTED_LABEL), Float.valueOf(20.0f)), TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.Status.Available.INSTANCE.getLabel()), Float.valueOf(10.0f))), null, null, null, null, null, null, null, C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), 3)), null, C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(null, null, 0.0f, 0.0f, 0, false, 0.0f, null, 0, null, 1023, null))), null, 90064, null), new EGMapGesturesConfiguration(false, false, false, false, 10, null), null, null, null, -98321, 463, null), null, false, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, null);
    }
}

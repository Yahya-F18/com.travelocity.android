package yp2;

import android.content.Context;
import android.location.Location;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jk3.C37047j;
import jk3.InterfaceC37038a;
import jk3.InterfaceC37044g;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocationPermissionsUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ljk3/a;", "", "d", "(Ljk3/a;)Z", "Landroid/content/Context;", "context", "locationPermissionState", "", "b", "(Landroid/content/Context;Ljk3/a;)Ljava/lang/String;", "currentLocationTitle", "Landroid/location/Location;", "location", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroid/location/Location;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "locationPermissions", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yp2.d */
/* loaded from: classes2.dex */
public final class C85875d {

    /* renamed from: a */
    @NotNull
    public static final List<String> f354161a = C41063f.m123530q("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");

    @NotNull
    /* renamed from: a */
    public static final SuggestionV4 m269607a(@NotNull String currentLocationTitle, @NotNull Location location) {
        Intrinsics.checkNotNullParameter(currentLocationTitle, "currentLocationTitle");
        Intrinsics.checkNotNullParameter(location, "location");
        return new SuggestionV4(null, null, Constants.SEARCH_TYPE_CURRENT_LOCATION, null, new RegionNames(null, currentLocationTitle, currentLocationTitle, null, currentLocationTitle, null), null, new Coordinates(String.valueOf(location.getLatitude()), String.valueOf(location.getLongitude())), null, null, null, null, null, null, null, null, null, null, 122888, null);
    }

    @NotNull
    /* renamed from: b */
    public static final String m269608b(@NotNull Context context, @NotNull InterfaceC37038a locationPermissionState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationPermissionState, "locationPermissionState");
        List<InterfaceC37044g> listMo110654b = locationPermissionState.mo110654b();
        if (!(listMo110654b instanceof Collection) || !listMo110654b.isEmpty()) {
            Iterator<T> it = listMo110654b.iterator();
            while (it.hasNext()) {
                if (C37047j.m110685f(((InterfaceC37044g) it.next()).getStatus())) {
                    String string = context.getString(C9454R.string.typeahead_current_location);
                    Intrinsics.m123812g(string);
                    return string;
                }
            }
        }
        String string2 = context.getString(C9454R.string.typeahead_location_sharing_disabled);
        Intrinsics.m123812g(string2);
        return string2;
    }

    @NotNull
    /* renamed from: c */
    public static final List<String> m269609c() {
        return f354161a;
    }

    /* renamed from: d */
    public static final boolean m269610d(@NotNull InterfaceC37038a interfaceC37038a) {
        Intrinsics.checkNotNullParameter(interfaceC37038a, "<this>");
        List<InterfaceC37044g> listMo110654b = interfaceC37038a.mo110654b();
        if ((listMo110654b instanceof Collection) && listMo110654b.isEmpty()) {
            return false;
        }
        Iterator<T> it = listMo110654b.iterator();
        while (it.hasNext()) {
            if (C37047j.m110685f(((InterfaceC37044g) it.next()).getStatus())) {
                return true;
            }
        }
        return false;
    }
}

package wp3;

import android.location.Location;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapClickListeners.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nRG\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012RG\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R;\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0014\u0010\u0019\"\u0004\b\u001a\u0010\u001bR;\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bRG\u0010$\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0007\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012RG\u0010(\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0007\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012¨\u0006)"}, m122960d2 = {"Lwp3/a0;", "", "<init>", "()V", "Lwp3/p;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "()Lwp3/p;", "h", "(Lwp3/p;)V", "indoorStateChangeListener", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/LatLng;", "", "b", "()Lkotlin/jvm/functions/Function1;", "i", "(Lkotlin/jvm/functions/Function1;)V", "onMapClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "k", "onMapLongClick", "Lkotlin/Function0;", "()Lkotlin/jvm/functions/Function0;", "j", "(Lkotlin/jvm/functions/Function0;)V", "onMapLoaded", "", "e", "l", "onMyLocationButtonClick", "Landroid/location/Location;", PhoneLaunchActivity.TAG, "m", "onMyLocationClick", "Lcom/google/android/gms/maps/model/PointOfInterest;", "g", "n", "onPOIClick", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.a0 */
/* loaded from: classes10.dex */
public final class C80148a0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 indoorStateChangeListener = C53513x2.m167685f(C80181j.f331308a, null, 2, null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMapClick = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMapLongClick = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMapLoaded = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMyLocationButtonClick = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMyLocationClick = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onPOIClick = C53513x2.m167685f(null, null, 2, null);

    @NotNull
    /* renamed from: a */
    public final InterfaceC80199p m253228a() {
        return (InterfaceC80199p) this.indoorStateChangeListener.getValue();
    }

    /* renamed from: b */
    public final Function1<LatLng, Unit> m253229b() {
        return (Function1) this.onMapClick.getValue();
    }

    /* renamed from: c */
    public final Function0<Unit> m253230c() {
        return (Function0) this.onMapLoaded.getValue();
    }

    /* renamed from: d */
    public final Function1<LatLng, Unit> m253231d() {
        return (Function1) this.onMapLongClick.getValue();
    }

    /* renamed from: e */
    public final Function0<Boolean> m253232e() {
        return (Function0) this.onMyLocationButtonClick.getValue();
    }

    /* renamed from: f */
    public final Function1<Location, Unit> m253233f() {
        return (Function1) this.onMyLocationClick.getValue();
    }

    /* renamed from: g */
    public final Function1<PointOfInterest, Unit> m253234g() {
        return (Function1) this.onPOIClick.getValue();
    }

    /* renamed from: h */
    public final void m253235h(@NotNull InterfaceC80199p interfaceC80199p) {
        Intrinsics.checkNotNullParameter(interfaceC80199p, "<set-?>");
        this.indoorStateChangeListener.setValue(interfaceC80199p);
    }

    /* renamed from: i */
    public final void m253236i(Function1<? super LatLng, Unit> function1) {
        this.onMapClick.setValue(function1);
    }

    /* renamed from: j */
    public final void m253237j(Function0<Unit> function0) {
        this.onMapLoaded.setValue(function0);
    }

    /* renamed from: k */
    public final void m253238k(Function1<? super LatLng, Unit> function1) {
        this.onMapLongClick.setValue(function1);
    }

    /* renamed from: l */
    public final void m253239l(Function0<Boolean> function0) {
        this.onMyLocationButtonClick.setValue(function0);
    }

    /* renamed from: m */
    public final void m253240m(Function1<? super Location, Unit> function1) {
        this.onMyLocationClick.setValue(function1);
    }

    /* renamed from: n */
    public final void m253241n(Function1<? super PointOfInterest, Unit> function1) {
        this.onPOIClick.setValue(function1);
    }
}

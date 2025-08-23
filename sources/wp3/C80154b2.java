package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.Polygon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wp3.InterfaceC80182j0;

/* compiled from: Polygon.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwp3/b2;", "Lwp3/j0;", "Lcom/google/android/gms/maps/model/Polygon;", "polygon", "Lkotlin/Function1;", "", "onPolygonClick", "<init>", "(Lcom/google/android/gms/maps/model/Polygon;Lkotlin/jvm/functions/Function1;)V", "b", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/google/android/gms/maps/model/Polygon;", "e", "()Lcom/google/android/gms/maps/model/Polygon;", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;)V", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.b2 */
/* loaded from: classes10.dex */
public final class C80154b2 implements InterfaceC80182j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Polygon polygon;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Polygon, Unit> onPolygonClick;

    public C80154b2(@NotNull Polygon polygon, @NotNull Function1<? super Polygon, Unit> onPolygonClick) {
        Intrinsics.checkNotNullParameter(polygon, "polygon");
        Intrinsics.checkNotNullParameter(onPolygonClick, "onPolygonClick");
        this.polygon = polygon;
        this.onPolygonClick = onPolygonClick;
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: a */
    public void mo253294a() {
        InterfaceC80182j0.a.m253374b(this);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: b */
    public void mo253295b() {
        this.polygon.remove();
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: c */
    public void mo253296c() {
        InterfaceC80182j0.a.m253373a(this);
    }

    @NotNull
    /* renamed from: d */
    public final Function1<Polygon, Unit> m253297d() {
        return this.onPolygonClick;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Polygon getPolygon() {
        return this.polygon;
    }

    /* renamed from: f */
    public final void m253299f(@NotNull Function1<? super Polygon, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onPolygonClick = function1;
    }
}

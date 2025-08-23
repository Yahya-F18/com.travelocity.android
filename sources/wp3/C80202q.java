package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.GroundOverlay;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.Polyline;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wp3.InterfaceC80182j0;

/* compiled from: InputHandler.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b'\b\u0000\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016RG\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dRG\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dRG\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dRG\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dRG\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dRG\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dRG\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0019\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dRG\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001dRG\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dRG\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010\u001dRG\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001d¨\u00064"}, m122960d2 = {"Lwp3/q;", "Lwp3/j0;", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/Circle;", "", "onCircleClick", "Lcom/google/android/gms/maps/model/GroundOverlay;", "onGroundOverlayClick", "Lcom/google/android/gms/maps/model/Polygon;", "onPolygonClick", "Lcom/google/android/gms/maps/model/Polyline;", "onPolylineClick", "Lcom/google/android/gms/maps/model/Marker;", "", "onMarkerClick", "onInfoWindowClick", "onInfoWindowClose", "onInfoWindowLongClick", "onMarkerDrag", "onMarkerDragEnd", "onMarkerDragStart", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "d", "()Lkotlin/jvm/functions/Function1;", "setOnCircleClick", "(Lkotlin/jvm/functions/Function1;)V", "b", "e", "setOnGroundOverlayClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "setOnPolygonClick", "n", "setOnPolylineClick", "i", "setOnMarkerClick", PhoneLaunchActivity.TAG, "setOnInfoWindowClick", "g", "setOnInfoWindowClose", "h", "setOnInfoWindowLongClick", "j", "setOnMarkerDrag", "k", "setOnMarkerDragEnd", "l", "setOnMarkerDragStart", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp3.q */
/* loaded from: classes10.dex */
public final class C80202q implements InterfaceC80182j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onCircleClick;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onGroundOverlayClick;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onPolygonClick;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onPolylineClick;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMarkerClick;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onInfoWindowClick;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onInfoWindowClose;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onInfoWindowLongClick;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMarkerDrag;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMarkerDragEnd;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 onMarkerDragStart;

    public C80202q() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: a */
    public void mo253294a() {
        InterfaceC80182j0.a.m253374b(this);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: b */
    public void mo253295b() {
        InterfaceC80182j0.a.m253375c(this);
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: c */
    public void mo253296c() {
        InterfaceC80182j0.a.m253373a(this);
    }

    /* renamed from: d */
    public final Function1<Circle, Unit> m253425d() {
        return (Function1) this.onCircleClick.getValue();
    }

    /* renamed from: e */
    public final Function1<GroundOverlay, Unit> m253426e() {
        return (Function1) this.onGroundOverlayClick.getValue();
    }

    /* renamed from: f */
    public final Function1<Marker, Unit> m253427f() {
        return (Function1) this.onInfoWindowClick.getValue();
    }

    /* renamed from: g */
    public final Function1<Marker, Unit> m253428g() {
        return (Function1) this.onInfoWindowClose.getValue();
    }

    /* renamed from: h */
    public final Function1<Marker, Unit> m253429h() {
        return (Function1) this.onInfoWindowLongClick.getValue();
    }

    /* renamed from: i */
    public final Function1<Marker, Boolean> m253430i() {
        return (Function1) this.onMarkerClick.getValue();
    }

    /* renamed from: j */
    public final Function1<Marker, Unit> m253431j() {
        return (Function1) this.onMarkerDrag.getValue();
    }

    /* renamed from: k */
    public final Function1<Marker, Unit> m253432k() {
        return (Function1) this.onMarkerDragEnd.getValue();
    }

    /* renamed from: l */
    public final Function1<Marker, Unit> m253433l() {
        return (Function1) this.onMarkerDragStart.getValue();
    }

    /* renamed from: m */
    public final Function1<Polygon, Unit> m253434m() {
        return (Function1) this.onPolygonClick.getValue();
    }

    /* renamed from: n */
    public final Function1<Polyline, Unit> m253435n() {
        return (Function1) this.onPolylineClick.getValue();
    }

    public C80202q(Function1<? super Circle, Unit> function1, Function1<? super GroundOverlay, Unit> function12, Function1<? super Polygon, Unit> function13, Function1<? super Polyline, Unit> function14, Function1<? super Marker, Boolean> function15, Function1<? super Marker, Unit> function16, Function1<? super Marker, Unit> function17, Function1<? super Marker, Unit> function18, Function1<? super Marker, Unit> function19, Function1<? super Marker, Unit> function110, Function1<? super Marker, Unit> function111) {
        this.onCircleClick = C53513x2.m167685f(function1, null, 2, null);
        this.onGroundOverlayClick = C53513x2.m167685f(function12, null, 2, null);
        this.onPolygonClick = C53513x2.m167685f(function13, null, 2, null);
        this.onPolylineClick = C53513x2.m167685f(function14, null, 2, null);
        this.onMarkerClick = C53513x2.m167685f(function15, null, 2, null);
        this.onInfoWindowClick = C53513x2.m167685f(function16, null, 2, null);
        this.onInfoWindowClose = C53513x2.m167685f(function17, null, 2, null);
        this.onInfoWindowLongClick = C53513x2.m167685f(function18, null, 2, null);
        this.onMarkerDrag = C53513x2.m167685f(function19, null, 2, null);
        this.onMarkerDragEnd = C53513x2.m167685f(function110, null, 2, null);
        this.onMarkerDragStart = C53513x2.m167685f(function111, null, 2, null);
    }

    public /* synthetic */ C80202q(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, Function1 function110, Function1 function111, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : function1, (i14 & 2) != 0 ? null : function12, (i14 & 4) != 0 ? null : function13, (i14 & 8) != 0 ? null : function14, (i14 & 16) != 0 ? null : function15, (i14 & 32) != 0 ? null : function16, (i14 & 64) != 0 ? null : function17, (i14 & 128) != 0 ? null : function18, (i14 & 256) != 0 ? null : function19, (i14 & 512) != 0 ? null : function110, (i14 & 1024) != 0 ? null : function111);
    }
}

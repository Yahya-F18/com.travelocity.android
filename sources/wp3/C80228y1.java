package wp3;

import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.Marker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Marker.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\b\u0000\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR.\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010-\u001a\u0004\b(\u0010.\"\u0004\b/\u00100R0\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010-\u001a\u0004\b%\u0010.\"\u0004\b1\u00100¨\u00062"}, m122960d2 = {"Lwp3/y1;", "Lwp3/j0;", "Landroidx/compose/runtime/c;", "compositionContext", "Lcom/google/android/gms/maps/model/Marker;", "marker", "Lwp3/z1;", "markerState", "Lkotlin/Function1;", "", "onMarkerClick", "", "onInfoWindowClick", "onInfoWindowClose", "onInfoWindowLongClick", "infoWindow", "infoContent", "<init>", "(Landroidx/compose/runtime/c;Lcom/google/android/gms/maps/model/Marker;Lwp3/z1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/runtime/c;", "d", "()Landroidx/compose/runtime/c;", "Lcom/google/android/gms/maps/model/Marker;", "g", "()Lcom/google/android/gms/maps/model/Marker;", "Lwp3/z1;", "h", "()Lwp3/z1;", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "r", "(Lkotlin/jvm/functions/Function1;)V", "e", "i", "o", PhoneLaunchActivity.TAG, "j", "p", "k", "q", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "n", "(Lkotlin/jvm/functions/Function3;)V", "m", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.y1 */
/* loaded from: classes10.dex */
public final class C80228y1 implements InterfaceC80182j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3050c compositionContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Marker marker;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C80231z1 markerState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Marker, Boolean> onMarkerClick;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Marker, Unit> onInfoWindowClick;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Marker, Unit> onInfoWindowClose;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Marker, Unit> onInfoWindowLongClick;

    /* renamed from: h, reason: from kotlin metadata */
    public Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> infoWindow;

    /* renamed from: i, reason: from kotlin metadata */
    public Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> infoContent;

    public C80228y1(@NotNull AbstractC3050c compositionContext, @NotNull Marker marker, @NotNull C80231z1 markerState, @NotNull Function1<? super Marker, Boolean> onMarkerClick, @NotNull Function1<? super Marker, Unit> onInfoWindowClick, @NotNull Function1<? super Marker, Unit> onInfoWindowClose, @NotNull Function1<? super Marker, Unit> onInfoWindowLongClick, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function32) {
        Intrinsics.checkNotNullParameter(compositionContext, "compositionContext");
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(markerState, "markerState");
        Intrinsics.checkNotNullParameter(onMarkerClick, "onMarkerClick");
        Intrinsics.checkNotNullParameter(onInfoWindowClick, "onInfoWindowClick");
        Intrinsics.checkNotNullParameter(onInfoWindowClose, "onInfoWindowClose");
        Intrinsics.checkNotNullParameter(onInfoWindowLongClick, "onInfoWindowLongClick");
        this.compositionContext = compositionContext;
        this.marker = marker;
        this.markerState = markerState;
        this.onMarkerClick = onMarkerClick;
        this.onInfoWindowClick = onInfoWindowClick;
        this.onInfoWindowClose = onInfoWindowClose;
        this.onInfoWindowLongClick = onInfoWindowLongClick;
        this.infoWindow = function3;
        this.infoContent = function32;
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: a */
    public void mo253294a() {
        this.markerState.m253558e(null);
        this.marker.remove();
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: b */
    public void mo253295b() {
        this.markerState.m253558e(null);
        this.marker.remove();
    }

    @Override // wp3.InterfaceC80182j0
    /* renamed from: c */
    public void mo253296c() {
        this.markerState.m253558e(this.marker);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC3050c getCompositionContext() {
        return this.compositionContext;
    }

    /* renamed from: e */
    public final Function3<Marker, InterfaceC3048a, Integer, Unit> m253538e() {
        return this.infoContent;
    }

    /* renamed from: f */
    public final Function3<Marker, InterfaceC3048a, Integer, Unit> m253539f() {
        return this.infoWindow;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Marker getMarker() {
        return this.marker;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final C80231z1 getMarkerState() {
        return this.markerState;
    }

    @NotNull
    /* renamed from: i */
    public final Function1<Marker, Unit> m253542i() {
        return this.onInfoWindowClick;
    }

    @NotNull
    /* renamed from: j */
    public final Function1<Marker, Unit> m253543j() {
        return this.onInfoWindowClose;
    }

    @NotNull
    /* renamed from: k */
    public final Function1<Marker, Unit> m253544k() {
        return this.onInfoWindowLongClick;
    }

    @NotNull
    /* renamed from: l */
    public final Function1<Marker, Boolean> m253545l() {
        return this.onMarkerClick;
    }

    /* renamed from: m */
    public final void m253546m(Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
        this.infoContent = function3;
    }

    /* renamed from: n */
    public final void m253547n(Function3<? super Marker, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
        this.infoWindow = function3;
    }

    /* renamed from: o */
    public final void m253548o(@NotNull Function1<? super Marker, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onInfoWindowClick = function1;
    }

    /* renamed from: p */
    public final void m253549p(@NotNull Function1<? super Marker, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onInfoWindowClose = function1;
    }

    /* renamed from: q */
    public final void m253550q(@NotNull Function1<? super Marker, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onInfoWindowLongClick = function1;
    }

    /* renamed from: r */
    public final void m253551r(@NotNull Function1<? super Marker, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onMarkerClick = function1;
    }
}

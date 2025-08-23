package com.google.maps.android.compose.streetview;

import androidx.compose.runtime.AbstractApplier;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.maps.StreetViewPanorama;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wp3.InterfaceC80182j0;
import xp3.C83584a;

/* compiled from: StreetViewPanoramaApplier.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/google/maps/android/compose/streetview/StreetViewPanoramaApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Lwp3/j0;", "Lcom/google/android/gms/maps/StreetViewPanorama;", "streetViewPanorama", "<init>", "(Lcom/google/android/gms/maps/StreetViewPanorama;)V", "", "onClear", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "instance", "insertBottomUp", "(ILwp3/j0;)V", "insertTopDown", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "count", "move", "(III)V", "remove", "(II)V", "Lcom/google/android/gms/maps/StreetViewPanorama;", "getStreetViewPanorama", "()Lcom/google/android/gms/maps/StreetViewPanorama;", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class StreetViewPanoramaApplier extends AbstractApplier<InterfaceC80182j0> {
    public static final int $stable = 8;

    @NotNull
    private final StreetViewPanorama streetViewPanorama;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreetViewPanoramaApplier(@NotNull StreetViewPanorama streetViewPanorama) {
        super(C83584a.f344634a);
        Intrinsics.checkNotNullParameter(streetViewPanorama, "streetViewPanorama");
        this.streetViewPanorama = streetViewPanorama;
    }

    @NotNull
    public final StreetViewPanorama getStreetViewPanorama() {
        return this.streetViewPanorama;
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertTopDown(int index, @NotNull InterfaceC80182j0 instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onEndChanges() {
        super.onEndChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertBottomUp(int index, @NotNull InterfaceC80182j0 instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        instance.mo253296c();
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public void onClear() {
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void remove(int index, int count) {
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void move(int from, int to4, int count) {
    }
}

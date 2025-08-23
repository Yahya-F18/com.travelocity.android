package com.expedia.p125lx.searchresults.currentlocation;

import android.location.Location;
import com.expedia.bookings.utils.RetrofitUtils;
import com.expedia.util.Optional;
import kotlin.Unit;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* loaded from: classes6.dex */
public class LXCurrentLocationSuggestionObserver implements InterfaceC80856x<Location> {
    public InterfaceC83962c disposable;
    private boolean isLocationEmittedOnce;
    public C78332b<Optional<Location>> currentLocationSuggestionStream = C78332b.m246056c();
    public C78332b<Unit> showNoInternetErrorStream = C78332b.m246056c();
    public C78332b<Throwable> currentLocationFailureStream = C78332b.m246056c();

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        this.currentLocationSuggestionStream.onNext(new Optional<>(null));
        if (RetrofitUtils.isNetworkError(th4)) {
            this.showNoInternetErrorStream.onNext(Unit.f159932a);
        } else {
            this.currentLocationFailureStream.onNext(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        this.disposable = interfaceC83962c;
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(Location location) {
        if (this.isLocationEmittedOnce) {
            return;
        }
        this.currentLocationSuggestionStream.onNext(new Optional<>(location));
        this.isLocationEmittedOnce = true;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
    }
}

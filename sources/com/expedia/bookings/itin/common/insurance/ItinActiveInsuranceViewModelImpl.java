package com.expedia.bookings.itin.common.insurance;

import androidx.view.AbstractC4086d1;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: ItinActiveInsuranceViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BI\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModelImpl;", "Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "Landroidx/lifecycle/d1;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "itinInsuranceUtil", "", "type", "Lxs3/b;", "compositeDisposable", "<init>", "(Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;Ljava/lang/String;Lxs3/b;)V", "", "onCleared", "()V", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "Ljava/lang/String;", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/b;", "activeInsuranceTextSubject", "Lvt3/b;", "getActiveInsuranceTextSubject", "()Lvt3/b;", "", "showActiveInsuranceViewSubject", "getShowActiveInsuranceViewSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinActiveInsuranceViewModelImpl extends AbstractC4086d1 implements ItinActiveInsuranceViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> activeInsuranceTextSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final ItinInsuranceUtil itinInsuranceUtil;

    @NotNull
    private final C78332b<Boolean> showActiveInsuranceViewSubject;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker;

    @NotNull
    private final String type;

    public ItinActiveInsuranceViewModelImpl(@NotNull C78331a<Itin> itinSubject, @NotNull final StringSource stringSource, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinInsuranceUtil itinInsuranceUtil, @NotNull String type, @NotNull C83961b compositeDisposable) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(itinInsuranceUtil, "itinInsuranceUtil");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        this.itinIdentifier = itinIdentifier;
        this.itinInsuranceUtil = itinInsuranceUtil;
        this.type = type;
        this.compositeDisposable = compositeDisposable;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.activeInsuranceTextSubject = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showActiveInsuranceViewSubject = c78332bM246056c2;
        InterfaceC83962c interfaceC83962cSubscribe = itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                Insurance insurance;
                Intrinsics.m123812g(itin);
                String str = ItinActiveInsuranceViewModelImpl.this.type;
                String uniqueId = ItinActiveInsuranceViewModelImpl.this.itinIdentifier.getUniqueId();
                if (uniqueId == null) {
                    uniqueId = "";
                }
                if (TripExtensionsKt.getProductBookingStatus(itin, str, uniqueId) == BookingStatus.CANCELLED && ItinActiveInsuranceViewModelImpl.this.tripsFeatureEligibilityChecker.isEligibleForInsurancePlayback(itin, ItinActiveInsuranceViewModelImpl.this.itinIdentifier.getUniqueId()) && (insurance = ItinActiveInsuranceViewModelImpl.this.itinInsuranceUtil.getInsurance(itin, ItinActiveInsuranceViewModelImpl.this.itinIdentifier.getUniqueId())) != null) {
                    ItinActiveInsuranceViewModelImpl itinActiveInsuranceViewModelImpl = ItinActiveInsuranceViewModelImpl.this;
                    StringSource stringSource2 = stringSource;
                    if (insurance.getBookingStatus() != BookingStatus.BOOKED) {
                        itinActiveInsuranceViewModelImpl.getShowActiveInsuranceViewSubject().onNext(Boolean.FALSE);
                        return;
                    }
                    itinActiveInsuranceViewModelImpl.getShowActiveInsuranceViewSubject().onNext(Boolean.TRUE);
                    C78332b<String> activeInsuranceTextSubject = itinActiveInsuranceViewModelImpl.getActiveInsuranceTextSubject();
                    int i14 = C9867R.string.itin_insurance_active_booking_cancelled_text_TEMPLATE;
                    String displayName = insurance.getDisplayName();
                    Intrinsics.m123812g(displayName);
                    activeInsuranceTextSubject.onNext(stringSource2.fetchWithPhrase(i14, C41076s.m123584f(TuplesKt.m122991a("displayname", displayName))));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel
    @NotNull
    public C78332b<String> getActiveInsuranceTextSubject() {
        return this.activeInsuranceTextSubject;
    }

    @Override // com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel
    @NotNull
    public C78332b<Boolean> getShowActiveInsuranceViewSubject() {
        return this.showActiveInsuranceViewSubject;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        getCompositeDisposable().m264282e();
    }
}

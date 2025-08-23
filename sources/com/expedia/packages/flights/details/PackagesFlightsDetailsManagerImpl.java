package com.expedia.packages.flights.details;

import com.expedia.flights.details.FlightsDetailsManager;
import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: PackagesFlightsDetailsManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/flights/details/PackagesFlightsDetailsManagerImpl;", "Lcom/expedia/flights/details/FlightsDetailsManager;", "<init>", "()V", "", "selectedFare", "Lvt3/a;", "Lcom/expedia/flights/pricedrop/data/PdrpSelectedState;", "priceDropProtectionSubject", "", "shouldFireCallForNextLeg", "(ILvt3/a;)Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesFlightsDetailsManagerImpl implements FlightsDetailsManager {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesFlightsDetailsManagerImpl INSTANCE = new PackagesFlightsDetailsManagerImpl();

    private PackagesFlightsDetailsManagerImpl() {
    }

    @Override // com.expedia.flights.details.FlightsDetailsManager
    public boolean shouldFireCallForNextLeg(int selectedFare, @NotNull C78331a<PdrpSelectedState> priceDropProtectionSubject) {
        Intrinsics.checkNotNullParameter(priceDropProtectionSubject, "priceDropProtectionSubject");
        return true;
    }
}

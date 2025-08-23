package ib2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db2.C21565v;
import kb2.C39048b1;
import kb2.C39049b2;
import kb2.InterfaceC39110s0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsComposableElementOrContainer;
import s30.TripsFlexContainer;
import s30.TripsFormContainer;
import s30.TripsImageSlimCard;
import s30.TripsSectionContainer;
import s30.TripsSlimCard;

/* compiled from: TripsComposableElementAndContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lib2/a;", "", "<init>", "()V", "Ls30/i5;", "data", "Lkb2/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/i5;)Lkb2/s0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ib2.a */
/* loaded from: classes19.dex */
public final class C33993a {

    /* renamed from: a */
    @NotNull
    public static final C33993a f128972a = new C33993a();

    /* renamed from: a */
    public InterfaceC39110s0 m101151a(@NotNull TripsComposableElementOrContainer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TripsFormContainer tripsFormContainer = data.getTripsFormContainer();
        TripsSectionContainer tripsSectionContainer = data.getTripsSectionContainer();
        TripsFlexContainer tripsFlexContainer = data.getTripsFlexContainer();
        TripsImageSlimCard tripsImageSlimCard = data.getTripsImageSlimCard();
        TripsSlimCard tripsSlimCard = data.getTripsSlimCard();
        if (tripsFormContainer != null) {
            return C33995c.f128974a.m101153a(tripsFormContainer);
        }
        if (tripsSectionContainer != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsSectionContainer.get__typename());
        }
        if (tripsFlexContainer != null) {
            return (InterfaceC39110s0) C21565v.m63341a(tripsFlexContainer.get__typename());
        }
        if (tripsImageSlimCard != null) {
            return C39048b1.m116607b(tripsImageSlimCard);
        }
        if (tripsSlimCard != null) {
            return C39049b2.m116608a(tripsSlimCard);
        }
        return null;
    }
}

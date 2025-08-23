package com.expedia.packages.network.selectProducts;

import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.shared.data.CarNaturalKey;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.Room;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.shared.data.Traveler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.CarNaturalKeyInput;
import md0.DateInput;
import md0.FlightNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.TravelerDetailsInput;
import md0.ax1;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PackagesSelectProductsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepositoryImpl;", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsRepository;", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;)V", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "selectedProperty", "Lmd0/t13;", "getPropertyNaturalKeyInput", "(Lcom/expedia/packages/shared/data/PropertyNaturalKey;)Lmd0/t13;", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "selectedFlight", "Lmd0/py0;", "getFlightNaturalKeyInput", "(Lcom/expedia/packages/shared/data/FlightNaturalKey;)Lmd0/py0;", "Lcom/expedia/packages/shared/data/CarNaturalKey;", "selectedCar", "Lmd0/pw;", "getCarNaturalKeyInput", "(Lcom/expedia/packages/shared/data/CarNaturalKey;)Lmd0/pw;", "", "dealMarker", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectedProducts", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "selectProducts", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)Lws3/q;", "Lcom/expedia/packages/network/selectProducts/PackagesSelectProductsNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSelectProductsRepositoryImpl implements PackagesSelectProductsRepository {
    public static final int $stable = 8;

    @NotNull
    private final PackagesSelectProductsNetworkDataSource networkDataSource;

    public PackagesSelectProductsRepositoryImpl(@NotNull PackagesSelectProductsNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    private final CarNaturalKeyInput getCarNaturalKeyInput(CarNaturalKey selectedCar) {
        if (selectedCar != null) {
            return new CarNaturalKeyInput(selectedCar.getOfferToken(), null, 2, null);
        }
        return null;
    }

    private final FlightNaturalKeyInput getFlightNaturalKeyInput(FlightNaturalKey selectedFlight) {
        if (selectedFlight == null) {
            return null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(selectedFlight.getAncillaryId());
        String offerToken = selectedFlight.getOfferToken();
        List<String> productToken = selectedFlight.getProductToken();
        List<Traveler> travelers = selectedFlight.getTravelers();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(travelers, 10));
        for (Traveler traveler : travelers) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(traveler.getAge()), traveler.getType()));
        }
        return new FlightNaturalKeyInput(abstractC46506w0M146519c, null, offerToken, productToken, arrayList, 2, null);
    }

    private final PropertyNaturalKeyInput getPropertyNaturalKeyInput(PropertyNaturalKey selectedProperty) {
        if (selectedProperty == null) {
            return null;
        }
        DateInput dateInput = new DateInput(selectedProperty.getCheckIn().getDay(), selectedProperty.getCheckIn().getMonth(), selectedProperty.getCheckIn().getYear());
        DateInput dateInput2 = new DateInput(selectedProperty.getCheckOut().getDay(), selectedProperty.getCheckOut().getMonth(), selectedProperty.getCheckOut().getYear());
        String propertyId = selectedProperty.getPropertyId();
        ax1 inventoryType = selectedProperty.getInventoryType();
        String ratePlanId = selectedProperty.getRatePlanId();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(selectedProperty.getRatePlanType());
        String roomTypeId = selectedProperty.getRoomTypeId();
        List<Room> rooms = selectedProperty.getRooms();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(rooms, 10));
        for (Room room : rooms) {
            arrayList.add(new PropertyRoomInput(room.getChildAges(), room.getNumberOfAdults(), null, 4, null));
        }
        return new PropertyNaturalKeyInput(null, dateInput, dateInput2, null, propertyId, inventoryType, null, null, null, null, null, ratePlanId, abstractC46506w0M146519c, arrayList, roomTypeId, AbstractC46506w0.INSTANCE.m146519c(selectedProperty.getShoppingPath()), 1993, null);
    }

    @Override // com.expedia.packages.network.selectProducts.PackagesSelectProductsRepository
    @NotNull
    public AbstractC80849q<EGResult<MultiItemSessionData>> selectProducts(String dealMarker, @NotNull String sessionId, String priceToken, @NotNull SelectedProducts selectedProducts) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(selectedProducts, "selectedProducts");
        return this.networkDataSource.selectProducts(dealMarker, sessionId, priceToken, getPropertyNaturalKeyInput(selectedProducts.getSelectedProperty()), getFlightNaturalKeyInput(selectedProducts.getSelectedFlight()), getCarNaturalKeyInput(selectedProducts.getSelectedCar()));
    }
}

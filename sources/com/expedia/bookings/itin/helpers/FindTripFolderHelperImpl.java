package com.expedia.bookings.itin.helpers;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.data.TripFolderProductSource;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindTripFolderHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/helpers/FindTripFolderHelperImpl;", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "jsonToFolderUtil", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;)V", "getTripFolderIdFor", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "getTripFolderProductFor", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "uniqueId", FlightsConstants.LEG_NUMBER, "getTripFolderFor", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolderId", "getTripFolderIdFromItinId", "itinId", "getTripFolderIdFromUniqueId", "getTripFolderFromUniqueId", "getTripFolderIdFromItinNum", "itinNum", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FindTripFolderHelperImpl implements FindTripFolderHelper {
    public static final int $stable = 8;

    @NotNull
    private final FolderProvider jsonToFolderUtil;

    public FindTripFolderHelperImpl(@NotNull FolderProvider jsonToFolderUtil) {
        Intrinsics.checkNotNullParameter(jsonToFolderUtil, "jsonToFolderUtil");
        this.jsonToFolderUtil = jsonToFolderUtil;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public TripFolder getTripFolderFor(@NotNull String tripFolderId) {
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        return this.jsonToFolderUtil.getTripFolderDetails(tripFolderId);
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public TripFolder getTripFolderFromUniqueId(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        String tripFolderIdFromUniqueId = getTripFolderIdFromUniqueId(uniqueId);
        if (tripFolderIdFromUniqueId != null) {
            return getTripFolderFor(tripFolderIdFromUniqueId);
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public String getTripFolderIdFor(@NotNull ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        List<TripFolder> tripFolders = this.jsonToFolderUtil.getTripFolders();
        ArrayList<Pair> arrayList = new ArrayList();
        for (TripFolder tripFolder : tripFolders) {
            List<TripFolderProduct> products = tripFolder.getProducts();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(products, 10));
            Iterator<T> it = products.iterator();
            while (it.hasNext()) {
                arrayList2.add(new Pair(tripFolder.getTripFolderId(), ((TripFolderProduct) it.next()).getSourceId()));
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (Pair pair : arrayList) {
            String str = (String) pair.m122967a();
            TripFolderProductSource tripFolderProductSource = (TripFolderProductSource) pair.m122968b();
            if (Intrinsics.m123810e(tripFolderProductSource.getTripId(), identifier.getItinId()) && Intrinsics.m123810e(tripFolderProductSource.getUniqueID(), identifier.getUniqueId()) && Intrinsics.m123810e(tripFolderProductSource.getLegNumber(), identifier.getLegNumber())) {
                return str;
            }
            arrayList3.add(Unit.f159932a);
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public String getTripFolderIdFromItinId(@NotNull String itinId) {
        Intrinsics.checkNotNullParameter(itinId, "itinId");
        List<TripFolder> tripFolders = this.jsonToFolderUtil.getTripFolders();
        ArrayList<Pair> arrayList = new ArrayList();
        for (TripFolder tripFolder : tripFolders) {
            List<TripFolderProduct> products = tripFolder.getProducts();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(products, 10));
            Iterator<T> it = products.iterator();
            while (it.hasNext()) {
                arrayList2.add(new Pair(tripFolder.getTripFolderId(), ((TripFolderProduct) it.next()).getSourceId()));
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (Pair pair : arrayList) {
            String str = (String) pair.m122967a();
            if (Intrinsics.m123810e(((TripFolderProductSource) pair.m122968b()).getTripId(), itinId)) {
                return str;
            }
            arrayList3.add(Unit.f159932a);
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public String getTripFolderIdFromItinNum(@NotNull String itinNum) {
        Intrinsics.checkNotNullParameter(itinNum, "itinNum");
        for (TripFolder tripFolder : this.jsonToFolderUtil.getTripFolders()) {
            Iterator<T> it = tripFolder.getTripDetails().iterator();
            while (it.hasNext()) {
                Itin itin = ((ItinDetailsResponse) it.next()).getItin();
                if (Intrinsics.m123810e(itin != null ? itin.getTripNumber() : null, itinNum)) {
                    return tripFolder.getTripFolderId();
                }
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public String getTripFolderIdFromUniqueId(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List<TripFolder> tripFolders = this.jsonToFolderUtil.getTripFolders();
        ArrayList<Pair> arrayList = new ArrayList();
        for (TripFolder tripFolder : tripFolders) {
            List<TripFolderProduct> products = tripFolder.getProducts();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(products, 10));
            Iterator<T> it = products.iterator();
            while (it.hasNext()) {
                arrayList2.add(new Pair(tripFolder.getTripFolderId(), ((TripFolderProduct) it.next()).getSourceId()));
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (Pair pair : arrayList) {
            String str = (String) pair.m122967a();
            if (Intrinsics.m123810e(((TripFolderProductSource) pair.m122968b()).getUniqueID(), uniqueId)) {
                return str;
            }
            arrayList3.add(Unit.f159932a);
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public TripFolderProduct getTripFolderProductFor(@NotNull String uniqueId) {
        Object next;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List<TripFolder> tripFolders = this.jsonToFolderUtil.getTripFolders();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tripFolders.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((TripFolder) it.next()).getProducts());
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (Intrinsics.m123810e(((TripFolderProduct) next).getSourceId().getUniqueID(), uniqueId)) {
                break;
            }
        }
        return (TripFolderProduct) next;
    }

    @Override // com.expedia.bookings.itin.helpers.FindTripFolderHelper
    public TripFolderProduct getTripFolderProductFor(@NotNull String uniqueId, String legNumber) {
        Object next;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List<TripFolder> tripFolders = this.jsonToFolderUtil.getTripFolders();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tripFolders.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((TripFolder) it.next()).getProducts());
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            TripFolderProduct tripFolderProduct = (TripFolderProduct) next;
            if (Intrinsics.m123810e(tripFolderProduct.getSourceId().getUniqueID(), uniqueId) && Intrinsics.m123810e(tripFolderProduct.getSourceId().getLegNumber(), legNumber)) {
                break;
            }
        }
        return (TripFolderProduct) next;
    }
}

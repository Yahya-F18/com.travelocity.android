package e60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g60.C28922c0;
import g60.C28923c1;
import g60.C28942g0;
import g60.C28948h1;
import g60.C28972m0;
import g60.C28997r0;
import g60.C29026x;
import g60.C29027x0;
import g60.TripsUIItemCardMenuItemChangeDates;
import g60.TripsUIItemCardMenuItemMoveConnectedItem;
import g60.TripsUIItemCardMenuItemPriceAlerts;
import g60.TripsUIItemCardMenuItemRemoveItemFromTrip;
import g60.TripsUIItemCardMenuItemSaveToTrip;
import g60.TripsUIItemCardMenuItemUpdateTrip;
import g60.TripsUIItemCardMenuViewPackage;
import g60.TripsUIMenuItemLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItemCardMenuItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/t2;", "Lma/a;", "Le60/s2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/s2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/s2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.t2 */
/* loaded from: classes16.dex */
public final class C24220t2 implements InterfaceC46460a<TripsUIItemCardMenuItem> {

    /* renamed from: a */
    @NotNull
    public static final C24220t2 f85620a = new C24220t2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f85622c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardMenuItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        TripsUIItemCardMenuItemChangeDates tripsUIItemCardMenuItemChangeDatesFromJson;
        TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItemFromJson;
        TripsUIItemCardMenuItemPriceAlerts tripsUIItemCardMenuItemPriceAlertsFromJson;
        TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTripFromJson;
        TripsUIItemCardMenuItemSaveToTrip tripsUIItemCardMenuItemSaveToTripFromJson;
        TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTripFromJson;
        TripsUIItemCardMenuViewPackage tripsUIItemCardMenuViewPackageFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIMenuItemLink tripsUIMenuItemLinkFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemChangeDates"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemChangeDatesFromJson = C29026x.f107721a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemChangeDatesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemMoveConnectedItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemMoveConnectedItemFromJson = C28922c0.f107318a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemMoveConnectedItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemPriceAlerts"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemPriceAlertsFromJson = C28942g0.f107401a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemPriceAlertsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemRemoveItemFromTrip"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemRemoveItemFromTripFromJson = C28972m0.f107500a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemRemoveItemFromTripFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemSaveToTrip"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemSaveToTripFromJson = C28997r0.f107610a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemSaveToTripFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemUpdateTrip"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemUpdateTripFromJson = C29027x0.f107724a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemUpdateTripFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuViewPackage"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuViewPackageFromJson = C28923c1.f107321a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuViewPackageFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIMenuItemLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIMenuItemLinkFromJson = C28948h1.f107419a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIItemCardMenuItem(strFromJson, tripsUIItemCardMenuItemChangeDatesFromJson, tripsUIItemCardMenuItemMoveConnectedItemFromJson, tripsUIItemCardMenuItemPriceAlertsFromJson, tripsUIItemCardMenuItemRemoveItemFromTripFromJson, tripsUIItemCardMenuItemSaveToTripFromJson, tripsUIItemCardMenuItemUpdateTripFromJson, tripsUIItemCardMenuViewPackageFromJson, tripsUIMenuItemLinkFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardMenuItem value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUIItemCardMenuItemChangeDates() != null) {
            C29026x.f107721a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemChangeDates());
        }
        if (value.getTripsUIItemCardMenuItemMoveConnectedItem() != null) {
            C28922c0.f107318a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemMoveConnectedItem());
        }
        if (value.getTripsUIItemCardMenuItemPriceAlerts() != null) {
            C28942g0.f107401a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemPriceAlerts());
        }
        if (value.getTripsUIItemCardMenuItemRemoveItemFromTrip() != null) {
            C28972m0.f107500a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemRemoveItemFromTrip());
        }
        if (value.getTripsUIItemCardMenuItemSaveToTrip() != null) {
            C28997r0.f107610a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemSaveToTrip());
        }
        if (value.getTripsUIItemCardMenuItemUpdateTrip() != null) {
            C29027x0.f107724a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemUpdateTrip());
        }
        if (value.getTripsUIItemCardMenuViewPackage() != null) {
            C28923c1.f107321a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuViewPackage());
        }
        if (value.getTripsUIMenuItemLink() != null) {
            C28948h1.f107419a.toJson(writer, customScalarAdapters, value.getTripsUIMenuItemLink());
        }
    }
}

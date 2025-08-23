package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import u90.TripsUIItineraryCardMenu;

/* compiled from: TripsUIItineraryCardMenuImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/l3;", "Lma/a;", "Lu90/k3$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/k3$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/k3$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.l3 */
/* loaded from: classes16.dex */
public final class C75181l3 implements InterfaceC46460a<TripsUIItineraryCardMenu.Item> {

    /* renamed from: a */
    @NotNull
    public static final C75181l3 f303567a = new C75181l3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f303569c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItineraryCardMenu.Item fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        RefreshItineraryItem refreshItineraryItemM235746a;
        RemoveItineraryItem removeItineraryItemM235867a;
        UnSaveItemFromItinerary unSaveItemFromItineraryM235416a;
        TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNoteM235422a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DeleteItineraryNote deleteItineraryNoteM235434a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemRefreshItineraryItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            refreshItineraryItemM235746a = C75193n.f303631a.fromJson(reader, customScalarAdapters);
        } else {
            refreshItineraryItemM235746a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemRemoveItemFromItinerary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            removeItineraryItemM235867a = C75233s.f303784a.fromJson(reader, customScalarAdapters);
        } else {
            removeItineraryItemM235867a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemUnSaveItemFromItinerary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            unSaveItemFromItineraryM235416a = C75096a7.f303228a.fromJson(reader, customScalarAdapters);
        } else {
            unSaveItemFromItineraryM235416a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemEditNote"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardMenuItemEditNoteM235422a = C75099b1.f303237a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardMenuItemEditNoteM235422a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardMenuItemDeleteNote"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            deleteItineraryNoteM235434a = C75105c.f303255a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIItineraryCardMenu.Item(strFromJson, refreshItineraryItemM235746a, removeItineraryItemM235867a, unSaveItemFromItineraryM235416a, tripsUIItemCardMenuItemEditNoteM235422a, deleteItineraryNoteM235434a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItineraryCardMenu.Item value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getRefreshItineraryItem() != null) {
            C75193n.f303631a.toJson(writer, customScalarAdapters, value.getRefreshItineraryItem());
        }
        if (value.getRemoveItineraryItem() != null) {
            C75233s.f303784a.toJson(writer, customScalarAdapters, value.getRemoveItineraryItem());
        }
        if (value.getUnSaveItemFromItinerary() != null) {
            C75096a7.f303228a.toJson(writer, customScalarAdapters, value.getUnSaveItemFromItinerary());
        }
        if (value.getTripsUIItemCardMenuItemEditNote() != null) {
            C75099b1.f303237a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardMenuItemEditNote());
        }
        if (value.getDeleteItineraryNote() != null) {
            C75105c.f303255a.toJson(writer, customScalarAdapters, value.getDeleteItineraryNote());
        }
    }
}

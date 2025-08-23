package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import u90.TripsUIItineraryItemSaveToggle;

/* compiled from: TripsUIItineraryItemSaveToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/g5;", "Lma/a;", "Lu90/e5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/e5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/e5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.g5 */
/* loaded from: classes16.dex */
public final class C75143g5 implements InterfaceC46460a<TripsUIItineraryItemSaveToggle> {

    /* renamed from: a */
    @NotNull
    public static final C75143g5 f303419a = new C75143g5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "toggle");

    /* renamed from: c */
    public static final int f303421c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItineraryItemSaveToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsUISaveItineraryItem tripsUISaveItineraryItemFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIUnsaveItineraryItem tripsUIUnsaveItineraryItemFromJson = null;
        String strFromJson = null;
        TripsUIItineraryItemSaveToggle.Toggle toggle = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                toggle = (TripsUIItineraryItemSaveToggle.Toggle) C46463b.m146339c(C75135f5.f303384a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUISaveItineraryItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUISaveItineraryItemFromJson = C75176k6.f303539a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUISaveItineraryItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIUnsaveItineraryItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIUnsaveItineraryItemFromJson = C75264v6.f303888a.fromJson(reader, customScalarAdapters);
        }
        if (toggle != null) {
            return new TripsUIItineraryItemSaveToggle(strFromJson, toggle, tripsUISaveItineraryItemFromJson, tripsUIUnsaveItineraryItemFromJson);
        }
        C46471f.m146418a(reader, "toggle");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItineraryItemSaveToggle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("toggle");
        C46463b.m146339c(C75135f5.f303384a, true).toJson(writer, customScalarAdapters, value.getToggle());
        if (value.getTripsUISaveItineraryItem() != null) {
            C75176k6.f303539a.toJson(writer, customScalarAdapters, value.getTripsUISaveItineraryItem());
        }
        if (value.getTripsUIUnsaveItineraryItem() != null) {
            C75264v6.f303888a.toJson(writer, customScalarAdapters, value.getTripsUIUnsaveItineraryItem());
        }
    }
}

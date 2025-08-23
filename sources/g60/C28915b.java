package g60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: TripsSaveItemAttributesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lg60/b;", "Lma/a;", "Lg60/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lg60/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lg60/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.b */
/* loaded from: classes16.dex */
public final class C28915b implements InterfaceC46460a<TripsSaveItemAttributes> {

    /* renamed from: a */
    @NotNull
    public static final C28915b f107291a = new C28915b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f107293c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsSaveItemAttributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        TripsUISaveActivityAttributes tripsUISaveActivityAttributesFromJson;
        TripsUISaveCarOfferAttributes tripsUISaveCarOfferAttributesFromJson;
        TripsUISaveFlightSearchAttributes tripsUISaveFlightSearchAttributesFromJson;
        TripsUISavePackageAttributes tripsUISavePackageAttributesFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUISaveStayAttributes tripsUISaveStayAttributesFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveActivityAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUISaveActivityAttributesFromJson = C28969l2.f107491a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUISaveActivityAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveCarOfferAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUISaveCarOfferAttributesFromJson = C29009t2.f107666a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUISaveCarOfferAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveFlightSearchAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUISaveFlightSearchAttributesFromJson = C29024w2.f107714a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUISaveFlightSearchAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSavePackageAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUISavePackageAttributesFromJson = C29034y2.f107756a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUISavePackageAttributesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsSaveStayAttributes"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUISaveStayAttributesFromJson = C28930d3.f107354a.fromJson(reader, customScalarAdapters);
        }
        return new TripsSaveItemAttributes(strFromJson, tripsUISaveActivityAttributesFromJson, tripsUISaveCarOfferAttributesFromJson, tripsUISaveFlightSearchAttributesFromJson, tripsUISavePackageAttributesFromJson, tripsUISaveStayAttributesFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsSaveItemAttributes value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUISaveActivityAttributes() != null) {
            C28969l2.f107491a.toJson(writer, customScalarAdapters, value.getTripsUISaveActivityAttributes());
        }
        if (value.getTripsUISaveCarOfferAttributes() != null) {
            C29009t2.f107666a.toJson(writer, customScalarAdapters, value.getTripsUISaveCarOfferAttributes());
        }
        if (value.getTripsUISaveFlightSearchAttributes() != null) {
            C29024w2.f107714a.toJson(writer, customScalarAdapters, value.getTripsUISaveFlightSearchAttributes());
        }
        if (value.getTripsUISavePackageAttributes() != null) {
            C29034y2.f107756a.toJson(writer, customScalarAdapters, value.getTripsUISavePackageAttributes());
        }
        if (value.getTripsUISaveStayAttributes() != null) {
            C28930d3.f107354a.toJson(writer, customScalarAdapters, value.getTripsUISaveStayAttributes());
        }
    }
}

package z10;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import z10.SoftPackagesFragment;

/* compiled from: SoftPackagesFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lz10/v0;", "Lma/a;", "Lz10/p0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lz10/p0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lz10/p0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z10.v0 */
/* loaded from: classes15.dex */
public final class C86491v0 implements InterfaceC46460a<SoftPackagesFragment> {

    /* renamed from: a */
    @NotNull
    public static final C86491v0 f356949a = new C86491v0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actionURL", "addCar", "addFlight", "addHotel", "origin", "datesForHotelStay", "maxNumberOfDaysSelected", "maxBookableTravelers", "maxTravelersErrorMessage", "maxDateRangeErrorMessage", "validDaysUpperBoundInclusive", "__typename");

    /* renamed from: c */
    public static final int f356951c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SoftPackagesFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SoftPackagesFragment.AddCar addCar = null;
        SoftPackagesFragment.AddFlight addFlight = null;
        SoftPackagesFragment.AddHotel addHotel = null;
        SoftPackagesFragment.Origin origin = null;
        SoftPackagesFragment.DatesForHotelStay datesForHotelStay = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    addCar = (SoftPackagesFragment.AddCar) C46463b.m146338b(C46463b.m146339c(C86481q0.f356919a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    addFlight = (SoftPackagesFragment.AddFlight) C46463b.m146338b(C46463b.m146339c(C86483r0.f356925a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    addHotel = (SoftPackagesFragment.AddHotel) C46463b.m146338b(C46463b.m146339c(C86485s0.f356931a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    origin = (SoftPackagesFragment.Origin) C46463b.m146338b(C46463b.m146339c(C86489u0.f356943a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    datesForHotelStay = (SoftPackagesFragment.DatesForHotelStay) C46463b.m146338b(C46463b.m146339c(C86487t0.f356937a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str = strFromJson;
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    str = strFromJson;
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    str = strFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    str = strFromJson;
                    validDaysUpperBoundInclusive = (SoftPackagesFragment.ValidDaysUpperBoundInclusive) C46463b.m146338b(C46463b.m146340d(C86493w0.f356955a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson4 != null) {
                        return new SoftPackagesFragment(strFromJson, addCar, addFlight, addHotel, origin, datesForHotelStay, numFromJson, numFromJson2, strFromJson2, strFromJson3, validDaysUpperBoundInclusive, strFromJson4);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SoftPackagesFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actionURL");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getActionURL());
        writer.mo193593r0("addCar");
        C46463b.m146338b(C46463b.m146339c(C86481q0.f356919a, true)).toJson(writer, customScalarAdapters, value.getAddCar());
        writer.mo193593r0("addFlight");
        C46463b.m146338b(C46463b.m146339c(C86483r0.f356925a, true)).toJson(writer, customScalarAdapters, value.getAddFlight());
        writer.mo193593r0("addHotel");
        C46463b.m146338b(C46463b.m146339c(C86485s0.f356931a, true)).toJson(writer, customScalarAdapters, value.getAddHotel());
        writer.mo193593r0("origin");
        C46463b.m146338b(C46463b.m146339c(C86489u0.f356943a, true)).toJson(writer, customScalarAdapters, value.getOrigin());
        writer.mo193593r0("datesForHotelStay");
        C46463b.m146338b(C46463b.m146339c(C86487t0.f356937a, true)).toJson(writer, customScalarAdapters, value.getDatesForHotelStay());
        writer.mo193593r0("maxNumberOfDaysSelected");
        C46496r0<Integer> c46496r02 = C46463b.f186417k;
        c46496r02.toJson(writer, customScalarAdapters, value.getMaxNumberOfDaysSelected());
        writer.mo193593r0("maxBookableTravelers");
        c46496r02.toJson(writer, customScalarAdapters, value.getMaxBookableTravelers());
        writer.mo193593r0("maxTravelersErrorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getMaxTravelersErrorMessage());
        writer.mo193593r0("maxDateRangeErrorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getMaxDateRangeErrorMessage());
        writer.mo193593r0("validDaysUpperBoundInclusive");
        C46463b.m146338b(C46463b.m146340d(C86493w0.f356955a, false, 1, null)).toJson(writer, customScalarAdapters, value.getValidDaysUpperBoundInclusive());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}

package x00;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import x00.CarsSearchFormFragment;

/* compiled from: CarsSearchFormFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx00/f;", "Lma/a;", "Lx00/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx00/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx00/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x00.f */
/* loaded from: classes15.dex */
public final class C81241f implements InterfaceC46460a<CarsSearchFormFragment> {

    /* renamed from: a */
    @NotNull
    public static final C81241f f335479a = new C81241f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "playback", "egdsElementId", "actionURL", "errorSummary", "pickUpLocation", "dropOffLocation", "dates", "pickUpTime", "dropOffTime", "driverAgeCheck", ClickstreamConstants.SEARCH_CATEGORY, "localDateFormat", "searchLocation");

    /* renamed from: c */
    public static final int f335481c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarsSearchFormFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CarsSearchFormFragment.Playback playback = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        CarsSearchFormFragment.ErrorSummary errorSummary = null;
        CarsSearchFormFragment.PickUpLocation pickUpLocation = null;
        CarsSearchFormFragment.DropOffLocation dropOffLocation = null;
        CarsSearchFormFragment.Dates dates = null;
        CarsSearchFormFragment.PickUpTime pickUpTime = null;
        CarsSearchFormFragment.DropOffTime dropOffTime = null;
        CarsSearchFormFragment.DriverAgeCheck driverAgeCheck = null;
        CarsSearchFormFragment.Search search = null;
        String strFromJson4 = null;
        CarsSearchFormFragment.SearchLocation searchLocation = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    playback = (CarsSearchFormFragment.Playback) C46463b.m146338b(C46463b.m146339c(C81249n.f335503a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    errorSummary = (CarsSearchFormFragment.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C81246k.f335494a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    pickUpLocation = (CarsSearchFormFragment.PickUpLocation) C46463b.m146338b(C46463b.m146339c(C81247l.f335497a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    dropOffLocation = (CarsSearchFormFragment.DropOffLocation) C46463b.m146338b(C46463b.m146339c(C81244i.f335488a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dates = (CarsSearchFormFragment.Dates) C46463b.m146338b(C46463b.m146339c(C81242g.f335482a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    pickUpTime = (CarsSearchFormFragment.PickUpTime) C46463b.m146338b(C46463b.m146339c(C81248m.f335500a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    dropOffTime = (CarsSearchFormFragment.DropOffTime) C46463b.m146338b(C46463b.m146339c(C81245j.f335491a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    driverAgeCheck = (CarsSearchFormFragment.DriverAgeCheck) C46463b.m146338b(C46463b.m146339c(C81243h.f335485a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    search = (CarsSearchFormFragment.Search) C46463b.m146338b(C46463b.m146339c(C81250o.f335506a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    searchLocation = (CarsSearchFormFragment.SearchLocation) C46463b.m146338b(C46463b.m146339c(C81251p.f335509a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new CarsSearchFormFragment(strFromJson, playback, strFromJson2, strFromJson3, errorSummary, pickUpLocation, dropOffLocation, dates, pickUpTime, dropOffTime, driverAgeCheck, search, strFromJson4, searchLocation);
                    }
                    C46471f.m146418a(reader, "actionURL");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarsSearchFormFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("playback");
        C46463b.m146338b(C46463b.m146339c(C81249n.f335503a, true)).toJson(writer, customScalarAdapters, value.getPlayback());
        writer.mo193593r0("egdsElementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("actionURL");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getActionURL());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C81246k.f335494a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("pickUpLocation");
        C46463b.m146338b(C46463b.m146339c(C81247l.f335497a, true)).toJson(writer, customScalarAdapters, value.getPickUpLocation());
        writer.mo193593r0("dropOffLocation");
        C46463b.m146338b(C46463b.m146339c(C81244i.f335488a, true)).toJson(writer, customScalarAdapters, value.getDropOffLocation());
        writer.mo193593r0("dates");
        C46463b.m146338b(C46463b.m146339c(C81242g.f335482a, true)).toJson(writer, customScalarAdapters, value.getDates());
        writer.mo193593r0("pickUpTime");
        C46463b.m146338b(C46463b.m146339c(C81248m.f335500a, true)).toJson(writer, customScalarAdapters, value.getPickUpTime());
        writer.mo193593r0("dropOffTime");
        C46463b.m146338b(C46463b.m146339c(C81245j.f335491a, true)).toJson(writer, customScalarAdapters, value.getDropOffTime());
        writer.mo193593r0("driverAgeCheck");
        C46463b.m146338b(C46463b.m146339c(C81243h.f335485a, true)).toJson(writer, customScalarAdapters, value.getDriverAgeCheck());
        writer.mo193593r0(ClickstreamConstants.SEARCH_CATEGORY);
        C46463b.m146338b(C46463b.m146339c(C81250o.f335506a, true)).toJson(writer, customScalarAdapters, value.getSearch());
        writer.mo193593r0("localDateFormat");
        c46496r0.toJson(writer, customScalarAdapters, value.getLocalDateFormat());
        writer.mo193593r0("searchLocation");
        C46463b.m146338b(C46463b.m146339c(C81251p.f335509a, true)).toJson(writer, customScalarAdapters, value.getSearchLocation());
    }
}

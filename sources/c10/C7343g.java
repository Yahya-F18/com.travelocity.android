package c10;

import c10.FlightSearchFormFragment;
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

/* compiled from: FlightSearchFormFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lc10/g;", "Lma/a;", "Lc10/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lc10/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lc10/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c10.g */
/* loaded from: classes15.dex */
public final class C7343g implements InterfaceC46460a<FlightSearchFormFragment> {

    /* renamed from: a */
    @NotNull
    public static final C7343g f38108a = new C7343g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "actionURL", "localDateFormat", "maxAllowedLegs", "flightTypeSelector", "errorSummary", "elements", ClickstreamConstants.SEARCH_CATEGORY, "addLeg", "removeLeg", "legHeading", "legs", "searchLocation", "searchFormAnalytics", "travelersComposition", "playback", "softPackages");

    /* renamed from: c */
    public static final int f38110c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002b. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightSearchFormFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Integer numFromJson = null;
        FlightSearchFormFragment.FlightTypeSelector flightTypeSelector = null;
        FlightSearchFormFragment.ErrorSummary errorSummary = null;
        List listFromJson = null;
        FlightSearchFormFragment.Search search = null;
        FlightSearchFormFragment.AddLeg addLeg = null;
        FlightSearchFormFragment.RemoveLeg removeLeg = null;
        FlightSearchFormFragment.LegHeading legHeading = null;
        List listFromJson2 = null;
        FlightSearchFormFragment.SearchLocation searchLocation = null;
        FlightSearchFormFragment.SearchFormAnalytics searchFormAnalytics = null;
        FlightSearchFormFragment.TravelersComposition travelersComposition = null;
        FlightSearchFormFragment.Playback playback = null;
        FlightSearchFormFragment.SoftPackages softPackages = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = strFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 2:
                    str = strFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 3:
                    str = strFromJson2;
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 4:
                    str = strFromJson2;
                    flightTypeSelector = (FlightSearchFormFragment.FlightTypeSelector) C46463b.m146338b(C46463b.m146339c(C7344h.f38111a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 5:
                    str = strFromJson2;
                    errorSummary = (FlightSearchFormFragment.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C7342f.f38105a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 6:
                    str = strFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C7341e.f38102a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 7:
                    str = strFromJson2;
                    search = (FlightSearchFormFragment.Search) C46463b.m146338b(C46463b.m146339c(C7350n.f38129a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 8:
                    str = strFromJson2;
                    addLeg = (FlightSearchFormFragment.AddLeg) C46463b.m146338b(C46463b.m146339c(C7338b.f38093a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 9:
                    str = strFromJson2;
                    removeLeg = (FlightSearchFormFragment.RemoveLeg) C46463b.m146338b(C46463b.m146339c(C7349m.f38126a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 10:
                    str = strFromJson2;
                    legHeading = (FlightSearchFormFragment.LegHeading) C46463b.m146338b(C46463b.m146339c(C7346j.f38117a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 11:
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C7345i.f38114a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 12:
                    searchLocation = (FlightSearchFormFragment.SearchLocation) C46463b.m146338b(C46463b.m146339c(C7352p.f38135a, true)).fromJson(reader, customScalarAdapters);
                case 13:
                    str2 = strFromJson;
                    str = strFromJson2;
                    searchFormAnalytics = (FlightSearchFormFragment.SearchFormAnalytics) C46463b.m146338b(C46463b.m146340d(C7351o.f38132a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 14:
                    travelersComposition = (FlightSearchFormFragment.TravelersComposition) C46463b.m146338b(C46463b.m146339c(C7354r.f38141a, true)).fromJson(reader, customScalarAdapters);
                case 15:
                    playback = (FlightSearchFormFragment.Playback) C46463b.m146338b(C46463b.m146339c(C7348l.f38123a, true)).fromJson(reader, customScalarAdapters);
                case 16:
                    softPackages = (FlightSearchFormFragment.SoftPackages) C46463b.m146338b(C46463b.m146339c(C7353q.f38138a, true)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "actionURL");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "elements");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 != null) {
                return new FlightSearchFormFragment(strFromJson, strFromJson2, strFromJson3, numFromJson, flightTypeSelector, errorSummary, listFromJson, search, addLeg, removeLeg, legHeading, listFromJson2, searchLocation, searchFormAnalytics, travelersComposition, playback, softPackages);
            }
            C46471f.m146418a(reader, "legs");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightSearchFormFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("actionURL");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActionURL());
        writer.mo193593r0("localDateFormat");
        c46496r0.toJson(writer, customScalarAdapters, value.getLocalDateFormat());
        writer.mo193593r0("maxAllowedLegs");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMaxAllowedLegs());
        writer.mo193593r0("flightTypeSelector");
        C46463b.m146338b(C46463b.m146339c(C7344h.f38111a, true)).toJson(writer, customScalarAdapters, value.getFlightTypeSelector());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C7342f.f38105a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C7341e.f38102a, true)).toJson(writer, customScalarAdapters, value.m30911d());
        writer.mo193593r0(ClickstreamConstants.SEARCH_CATEGORY);
        C46463b.m146338b(C46463b.m146339c(C7350n.f38129a, true)).toJson(writer, customScalarAdapters, value.getSearch());
        writer.mo193593r0("addLeg");
        C46463b.m146338b(C46463b.m146339c(C7338b.f38093a, true)).toJson(writer, customScalarAdapters, value.getAddLeg());
        writer.mo193593r0("removeLeg");
        C46463b.m146338b(C46463b.m146339c(C7349m.f38126a, true)).toJson(writer, customScalarAdapters, value.getRemoveLeg());
        writer.mo193593r0("legHeading");
        C46463b.m146338b(C46463b.m146339c(C7346j.f38117a, true)).toJson(writer, customScalarAdapters, value.getLegHeading());
        writer.mo193593r0("legs");
        C46463b.m146337a(C46463b.m146340d(C7345i.f38114a, false, 1, null)).toJson(writer, customScalarAdapters, value.m30915h());
        writer.mo193593r0("searchLocation");
        C46463b.m146338b(C46463b.m146339c(C7352p.f38135a, true)).toJson(writer, customScalarAdapters, value.getSearchLocation());
        writer.mo193593r0("searchFormAnalytics");
        C46463b.m146338b(C46463b.m146340d(C7351o.f38132a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSearchFormAnalytics());
        writer.mo193593r0("travelersComposition");
        C46463b.m146338b(C46463b.m146339c(C7354r.f38141a, true)).toJson(writer, customScalarAdapters, value.getTravelersComposition());
        writer.mo193593r0("playback");
        C46463b.m146338b(C46463b.m146339c(C7348l.f38123a, true)).toJson(writer, customScalarAdapters, value.getPlayback());
        writer.mo193593r0("softPackages");
        C46463b.m146338b(C46463b.m146339c(C7353q.f38138a, true)).toJson(writer, customScalarAdapters, value.getSoftPackages());
    }
}

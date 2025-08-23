package p296hp;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailCoordinateInformationSearch;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailCoordinateInformationSearchImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhp/d0;", "Lma/a;", "Lhp/b0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhp/b0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhp/b0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.d0 */
/* loaded from: classes14.dex */
public final class C32582d0 implements InterfaceC46460a<FlightsDetailCoordinateInformationSearch> {

    /* renamed from: a */
    @NotNull
    public static final C32582d0 f122448a = new C32582d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("flightDetailsWarningInfo", NotificationMessage.NOTIF_KEY_SUB_TITLE, "isLayoverAirport", "titleAndAccessibilityMessage", "terminal", "journeyDateTime");

    /* renamed from: c */
    public static final int f122450c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailCoordinateInformationSearch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        FlightsDetailCoordinateInformationSearch.FlightDetailsWarningInfo flightDetailsWarningInfo = null;
        String strFromJson = null;
        FlightsDetailCoordinateInformationSearch.TitleAndAccessibilityMessage titleAndAccessibilityMessage = null;
        FlightsDetailCoordinateInformationSearch.Terminal terminal = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson;
                flightDetailsWarningInfo = (FlightsDetailCoordinateInformationSearch.FlightDetailsWarningInfo) C46463b.m146338b(C46463b.m146339c(C32577c0.f122433a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                bool = boolFromJson;
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                bool = boolFromJson;
                titleAndAccessibilityMessage = (FlightsDetailCoordinateInformationSearch.TitleAndAccessibilityMessage) C46463b.m146340d(C32597g0.f122508a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                bool = boolFromJson;
                terminal = (FlightsDetailCoordinateInformationSearch.Terminal) C46463b.m146338b(C46463b.m146339c(C32592f0.f122486a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                bool = boolFromJson;
                listFromJson = C46463b.m146337a(C46463b.m146339c(C32587e0.f122469a, true)).fromJson(reader, customScalarAdapters);
            }
            boolFromJson = bool;
        }
        Boolean bool2 = boolFromJson;
        if (strFromJson == null) {
            C46471f.m146418a(reader, NotificationMessage.NOTIF_KEY_SUB_TITLE);
            throw new KotlinNothingValueException();
        }
        if (bool2 == null) {
            C46471f.m146418a(reader, "isLayoverAirport");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = bool2.booleanValue();
        if (titleAndAccessibilityMessage == null) {
            C46471f.m146418a(reader, "titleAndAccessibilityMessage");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightsDetailCoordinateInformationSearch(flightDetailsWarningInfo, strFromJson, zBooleanValue, titleAndAccessibilityMessage, terminal, listFromJson);
        }
        C46471f.m146418a(reader, "journeyDateTime");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailCoordinateInformationSearch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("flightDetailsWarningInfo");
        C46463b.m146338b(C46463b.m146339c(C32577c0.f122433a, true)).toJson(writer, customScalarAdapters, value.getFlightDetailsWarningInfo());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("isLayoverAirport");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsLayoverAirport()));
        writer.mo193593r0("titleAndAccessibilityMessage");
        C46463b.m146340d(C32597g0.f122508a, false, 1, null).toJson(writer, customScalarAdapters, value.getTitleAndAccessibilityMessage());
        writer.mo193593r0("terminal");
        C46463b.m146338b(C46463b.m146339c(C32592f0.f122486a, true)).toJson(writer, customScalarAdapters, value.getTerminal());
        writer.mo193593r0("journeyDateTime");
        C46463b.m146337a(C46463b.m146339c(C32587e0.f122469a, true)).toJson(writer, customScalarAdapters, value.m96439b());
    }
}

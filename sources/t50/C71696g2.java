package t50;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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
import t50.TripsUIDateSelectorAttributes;

/* compiled from: TripsUIDateSelectorAttributesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/g2;", "Lma/a;", "Lt50/a2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/a2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/a2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.g2 */
/* loaded from: classes16.dex */
public final class C71696g2 implements InterfaceC46460a<TripsUIDateSelectorAttributes> {

    /* renamed from: a */
    @NotNull
    public static final C71696g2 f287375a = new C71696g2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("startDateInputLabel", "endDateInputLabel", "startDate", "endDate", C20314k.a.f69542n, "minDateRange", "maxDateRange", "midnightBookingOffset", "daysBookableInAdvance", "bottomContainer", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "clickstreamAnalytics", "analytics", "isSingleDateSelection");

    /* renamed from: c */
    public static final int f287377c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIDateSelectorAttributes fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        TripsUIDateSelectorAttributes.StartDate startDate = null;
        TripsUIDateSelectorAttributes.EndDate endDate = null;
        String strFromJson3 = null;
        Integer numFromJson3 = null;
        Integer numFromJson4 = null;
        TripsUIDateSelectorAttributes.BottomContainer bottomContainer = null;
        String strFromJson4 = null;
        TripsUIDateSelectorAttributes.ClickstreamAnalytics clickstreamAnalytics = null;
        TripsUIDateSelectorAttributes.Analytics analytics = null;
        Boolean boolFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    num = numFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    num = numFromJson2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    num = numFromJson2;
                    startDate = (TripsUIDateSelectorAttributes.StartDate) C46463b.m146338b(C46463b.m146339c(C71689f2.f287351a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    num = numFromJson2;
                    endDate = (TripsUIDateSelectorAttributes.EndDate) C46463b.m146338b(C46463b.m146339c(C71682e2.f287331a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    num = numFromJson2;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    num = numFromJson2;
                    numFromJson4 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    num = numFromJson2;
                    numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    num = numFromJson2;
                    bottomContainer = (TripsUIDateSelectorAttributes.BottomContainer) C46463b.m146338b(C46463b.m146339c(C71668c2.f287290a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    num = numFromJson2;
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    num = numFromJson2;
                    clickstreamAnalytics = (TripsUIDateSelectorAttributes.ClickstreamAnalytics) C46463b.m146339c(C71675d2.f287310a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    num = numFromJson2;
                    analytics = (TripsUIDateSelectorAttributes.Analytics) C46463b.m146339c(C71661b2.f287260a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    num = numFromJson2;
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Integer num2 = numFromJson2;
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, C20314k.a.f69542n);
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "minDateRange");
                        throw new KotlinNothingValueException();
                    }
                    Integer num3 = numFromJson3;
                    int iIntValue = numFromJson.intValue();
                    if (num2 == null) {
                        C46471f.m146418a(reader, "maxDateRange");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue2 = num2.intValue();
                    if (num3 == null) {
                        C46471f.m146418a(reader, "daysBookableInAdvance");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue3 = num3.intValue();
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (clickstreamAnalytics == null) {
                        C46471f.m146418a(reader, "clickstreamAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics != null) {
                        return new TripsUIDateSelectorAttributes(strFromJson, strFromJson2, startDate, endDate, strFromJson3, iIntValue, iIntValue2, numFromJson4, iIntValue3, bottomContainer, strFromJson4, clickstreamAnalytics, analytics, boolFromJson);
                    }
                    C46471f.m146418a(reader, "analytics");
                    throw new KotlinNothingValueException();
            }
            numFromJson2 = num;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIDateSelectorAttributes value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("startDateInputLabel");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getStartDateInputLabel());
        writer.mo193593r0("endDateInputLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getEndDateInputLabel());
        writer.mo193593r0("startDate");
        C46463b.m146338b(C46463b.m146339c(C71689f2.f287351a, true)).toJson(writer, customScalarAdapters, value.getStartDate());
        writer.mo193593r0("endDate");
        C46463b.m146338b(C46463b.m146339c(C71682e2.f287331a, true)).toJson(writer, customScalarAdapters, value.getEndDate());
        writer.mo193593r0(C20314k.a.f69542n);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLocale());
        writer.mo193593r0("minDateRange");
        InterfaceC46460a<Integer> interfaceC46460a2 = C46463b.f186408b;
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMinDateRange()));
        writer.mo193593r0("maxDateRange");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxDateRange()));
        writer.mo193593r0("midnightBookingOffset");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMidnightBookingOffset());
        writer.mo193593r0("daysBookableInAdvance");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDaysBookableInAdvance()));
        writer.mo193593r0("bottomContainer");
        C46463b.m146338b(C46463b.m146339c(C71668c2.f287290a, true)).toJson(writer, customScalarAdapters, value.getBottomContainer());
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146339c(C71675d2.f287310a, true).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C71661b2.f287260a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("isSingleDateSelection");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getIsSingleDateSelection());
    }
}

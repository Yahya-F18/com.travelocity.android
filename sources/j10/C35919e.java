package j10;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSDateRangePickerFragment;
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
import md0.am0;
import nd0.C54615r9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSDateRangePickerFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lj10/e;", "Lma/a;", "Lj10/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lj10/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lj10/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j10.e */
/* loaded from: classes15.dex */
public final class C35919e implements InterfaceC46460a<EGDSDateRangePickerFragment> {

    /* renamed from: a */
    @NotNull
    public static final C35919e f137646a = new C35919e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "clearButtonText", "dateFormat", "dateRangeFormat", "datePickerContent", "endDatePlaceholderText", "firstDayOfWeek", "footerText", "maxNumberOfDaysSelected", "sameDaySelectionAllowed", "selectedEndDate", "selectedStartDate", "showClearDatesButton", "startDatePlaceholderText", "validDaysLowerBoundInclusive", "validDaysUpperBoundInclusive", "submitButtonAnalytics", "startDateButtonAnalytics", "endDateButtonAnalytics", "clearDatesButtonAnalytics", "nextButtonAnalytics", "previousButtonAnalytics", "flexibleDateContent");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0037. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSDateRangePickerFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        EGDSDateRangePickerFragment.DateRangeFormat dateRangeFormat = null;
        List list = null;
        String strFromJson4 = null;
        am0 am0VarFromJson = null;
        String strFromJson5 = null;
        Integer numFromJson = null;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate = null;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate = null;
        Boolean boolFromJson2 = null;
        String strFromJson6 = null;
        EGDSDateRangePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = null;
        EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = null;
        EGDSDateRangePickerFragment.SubmitButtonAnalytics submitButtonAnalytics = null;
        EGDSDateRangePickerFragment.StartDateButtonAnalytics startDateButtonAnalytics = null;
        EGDSDateRangePickerFragment.EndDateButtonAnalytics endDateButtonAnalytics = null;
        EGDSDateRangePickerFragment.ClearDatesButtonAnalytics clearDatesButtonAnalytics = null;
        EGDSDateRangePickerFragment.NextButtonAnalytics nextButtonAnalytics = null;
        EGDSDateRangePickerFragment.PreviousButtonAnalytics previousButtonAnalytics = null;
        EGDSDateRangePickerFragment.FlexibleDateContent flexibleDateContent = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 1:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                case 2:
                    str = strFromJson;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    strFromJson = str;
                case 3:
                    str = strFromJson;
                    dateRangeFormat = (EGDSDateRangePickerFragment.DateRangeFormat) C46463b.m146338b(C46463b.m146340d(C35917d.f137640a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    strFromJson = str;
                case 4:
                    bool = boolFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35915c.f137636a, true))).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 5:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 6:
                    am0VarFromJson = C54615r9.f217015a.fromJson(reader, customScalarAdapters);
                case 7:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 8:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                case 9:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                case 10:
                    bool = boolFromJson;
                    selectedEndDate = (EGDSDateRangePickerFragment.SelectedEndDate) C46463b.m146338b(C46463b.m146339c(C35931k.f137690a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 11:
                    bool = boolFromJson;
                    selectedStartDate = (EGDSDateRangePickerFragment.SelectedStartDate) C46463b.m146338b(C46463b.m146339c(C35933l.f137694a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 12:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                case 13:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 14:
                    bool = boolFromJson;
                    validDaysLowerBoundInclusive = (EGDSDateRangePickerFragment.ValidDaysLowerBoundInclusive) C46463b.m146338b(C46463b.m146339c(C35937o.f137702a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 15:
                    bool = boolFromJson;
                    validDaysUpperBoundInclusive = (EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive) C46463b.m146338b(C46463b.m146339c(C35938p.f137704a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 16:
                    bool = boolFromJson;
                    submitButtonAnalytics = (EGDSDateRangePickerFragment.SubmitButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35936n.f137700a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 17:
                    bool = boolFromJson;
                    startDateButtonAnalytics = (EGDSDateRangePickerFragment.StartDateButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35935m.f137698a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 18:
                    bool = boolFromJson;
                    endDateButtonAnalytics = (EGDSDateRangePickerFragment.EndDateButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35921f.f137650a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 19:
                    bool = boolFromJson;
                    clearDatesButtonAnalytics = (EGDSDateRangePickerFragment.ClearDatesButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35913b.f137632a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 20:
                    bool = boolFromJson;
                    nextButtonAnalytics = (EGDSDateRangePickerFragment.NextButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35927i.f137682a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 21:
                    bool = boolFromJson;
                    previousButtonAnalytics = (EGDSDateRangePickerFragment.PreviousButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35929j.f137686a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
                case 22:
                    bool = boolFromJson;
                    flexibleDateContent = (EGDSDateRangePickerFragment.FlexibleDateContent) C46463b.m146338b(C46463b.m146339c(C35923g.f137674a, true)).fromJson(reader, customScalarAdapters);
                    boolFromJson = bool;
            }
            Boolean bool2 = boolFromJson;
            if (strFromJson == null) {
                C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
                throw new KotlinNothingValueException();
            }
            if (strFromJson3 == null) {
                C46471f.m146418a(reader, "dateFormat");
                throw new KotlinNothingValueException();
            }
            if (strFromJson4 == null) {
                C46471f.m146418a(reader, "endDatePlaceholderText");
                throw new KotlinNothingValueException();
            }
            if (am0VarFromJson == null) {
                C46471f.m146418a(reader, "firstDayOfWeek");
                throw new KotlinNothingValueException();
            }
            if (bool2 == null) {
                C46471f.m146418a(reader, "sameDaySelectionAllowed");
                throw new KotlinNothingValueException();
            }
            boolean zBooleanValue = bool2.booleanValue();
            if (strFromJson6 != null) {
                return new EGDSDateRangePickerFragment(strFromJson, strFromJson2, strFromJson3, dateRangeFormat, list, strFromJson4, am0VarFromJson, strFromJson5, numFromJson, zBooleanValue, selectedEndDate, selectedStartDate, boolFromJson2, strFromJson6, validDaysLowerBoundInclusive, validDaysUpperBoundInclusive, submitButtonAnalytics, startDateButtonAnalytics, endDateButtonAnalytics, clearDatesButtonAnalytics, nextButtonAnalytics, previousButtonAnalytics, flexibleDateContent);
            }
            C46471f.m146418a(reader, "startDatePlaceholderText");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSDateRangePickerFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("clearButtonText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getClearButtonText());
        writer.mo193593r0("dateFormat");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDateFormat());
        writer.mo193593r0("dateRangeFormat");
        C46463b.m146338b(C46463b.m146340d(C35917d.f137640a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDateRangeFormat());
        writer.mo193593r0("datePickerContent");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35915c.f137636a, true))).toJson(writer, customScalarAdapters, value.m107409g());
        writer.mo193593r0("endDatePlaceholderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getEndDatePlaceholderText());
        writer.mo193593r0("firstDayOfWeek");
        C54615r9.f217015a.toJson(writer, customScalarAdapters, value.getFirstDayOfWeek());
        writer.mo193593r0("footerText");
        c46496r0.toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("maxNumberOfDaysSelected");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMaxNumberOfDaysSelected());
        writer.mo193593r0("sameDaySelectionAllowed");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSameDaySelectionAllowed()));
        writer.mo193593r0("selectedEndDate");
        C46463b.m146338b(C46463b.m146339c(C35931k.f137690a, true)).toJson(writer, customScalarAdapters, value.getSelectedEndDate());
        writer.mo193593r0("selectedStartDate");
        C46463b.m146338b(C46463b.m146339c(C35933l.f137694a, true)).toJson(writer, customScalarAdapters, value.getSelectedStartDate());
        writer.mo193593r0("showClearDatesButton");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getShowClearDatesButton());
        writer.mo193593r0("startDatePlaceholderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getStartDatePlaceholderText());
        writer.mo193593r0("validDaysLowerBoundInclusive");
        C46463b.m146338b(C46463b.m146339c(C35937o.f137702a, true)).toJson(writer, customScalarAdapters, value.getValidDaysLowerBoundInclusive());
        writer.mo193593r0("validDaysUpperBoundInclusive");
        C46463b.m146338b(C46463b.m146339c(C35938p.f137704a, true)).toJson(writer, customScalarAdapters, value.getValidDaysUpperBoundInclusive());
        writer.mo193593r0("submitButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35936n.f137700a, true)).toJson(writer, customScalarAdapters, value.getSubmitButtonAnalytics());
        writer.mo193593r0("startDateButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35935m.f137698a, true)).toJson(writer, customScalarAdapters, value.getStartDateButtonAnalytics());
        writer.mo193593r0("endDateButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35921f.f137650a, true)).toJson(writer, customScalarAdapters, value.getEndDateButtonAnalytics());
        writer.mo193593r0("clearDatesButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35913b.f137632a, true)).toJson(writer, customScalarAdapters, value.getClearDatesButtonAnalytics());
        writer.mo193593r0("nextButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35927i.f137682a, true)).toJson(writer, customScalarAdapters, value.getNextButtonAnalytics());
        writer.mo193593r0("previousButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35929j.f137686a, true)).toJson(writer, customScalarAdapters, value.getPreviousButtonAnalytics());
        writer.mo193593r0("flexibleDateContent");
        C46463b.m146338b(C46463b.m146339c(C35923g.f137674a, true)).toJson(writer, customScalarAdapters, value.getFlexibleDateContent());
    }
}

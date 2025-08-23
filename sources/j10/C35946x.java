package j10;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EGDSSingleDatePickerFragment;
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
import md0.am0;
import nd0.C54615r9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSSingleDatePickerFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lj10/x;", "Lma/a;", "Lj10/u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lj10/u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lj10/u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j10.x */
/* loaded from: classes15.dex */
public final class C35946x implements InterfaceC46460a<EGDSSingleDatePickerFragment> {

    /* renamed from: a */
    @NotNull
    public static final C35946x f137753a = new C35946x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "clearButtonText", "clearDatesButtonAnalytics", "dateFormat", "datePickerContent", "firstDayOfWeek", "footerText", "selectedStartDate", "showClearDatesButton", "startDateButtonAnalytics", "startDatePlaceholderText", "submitButtonAnalytics", "validDaysLowerBoundInclusive", "validDaysUpperBoundInclusive", "__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSSingleDatePickerFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        EGDSSingleDatePickerFragment.ClearDatesButtonAnalytics clearDatesButtonAnalytics = null;
        String strFromJson3 = null;
        List list = null;
        am0 am0VarFromJson = null;
        String strFromJson4 = null;
        EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate = null;
        Boolean boolFromJson = null;
        EGDSSingleDatePickerFragment.StartDateButtonAnalytics startDateButtonAnalytics = null;
        String strFromJson5 = null;
        EGDSSingleDatePickerFragment.SubmitButtonAnalytics submitButtonAnalytics = null;
        EGDSSingleDatePickerFragment.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = null;
        EGDSSingleDatePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = null;
        String strFromJson6 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clearDatesButtonAnalytics = (EGDSSingleDatePickerFragment.ClearDatesButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35944v.f137749a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35945w.f137751a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    am0VarFromJson = C54615r9.f217015a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    selectedStartDate = (EGDSSingleDatePickerFragment.SelectedStartDate) C46463b.m146338b(C46463b.m146339c(C35947y.f137755a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    startDateButtonAnalytics = (EGDSSingleDatePickerFragment.StartDateButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35948z.f137757a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    submitButtonAnalytics = (EGDSSingleDatePickerFragment.SubmitButtonAnalytics) C46463b.m146338b(C46463b.m146339c(C35912a0.f137630a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    validDaysLowerBoundInclusive = (EGDSSingleDatePickerFragment.ValidDaysLowerBoundInclusive) C46463b.m146338b(C46463b.m146339c(C35914b0.f137634a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    validDaysUpperBoundInclusive = (EGDSSingleDatePickerFragment.ValidDaysUpperBoundInclusive) C46463b.m146338b(C46463b.m146339c(C35916c0.f137638a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "dateFormat");
                        throw new KotlinNothingValueException();
                    }
                    if (am0VarFromJson == null) {
                        C46471f.m146418a(reader, "firstDayOfWeek");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "startDatePlaceholderText");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 != null) {
                        return new EGDSSingleDatePickerFragment(strFromJson, strFromJson2, clearDatesButtonAnalytics, strFromJson3, list, am0VarFromJson, strFromJson4, selectedStartDate, boolFromJson, startDateButtonAnalytics, strFromJson5, submitButtonAnalytics, validDaysLowerBoundInclusive, validDaysUpperBoundInclusive, strFromJson6);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSSingleDatePickerFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("clearButtonText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getClearButtonText());
        writer.mo193593r0("clearDatesButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35944v.f137749a, true)).toJson(writer, customScalarAdapters, value.getClearDatesButtonAnalytics());
        writer.mo193593r0("dateFormat");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDateFormat());
        writer.mo193593r0("datePickerContent");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C35945w.f137751a, true))).toJson(writer, customScalarAdapters, value.m107565g());
        writer.mo193593r0("firstDayOfWeek");
        C54615r9.f217015a.toJson(writer, customScalarAdapters, value.getFirstDayOfWeek());
        writer.mo193593r0("footerText");
        c46496r0.toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("selectedStartDate");
        C46463b.m146338b(C46463b.m146339c(C35947y.f137755a, true)).toJson(writer, customScalarAdapters, value.getSelectedStartDate());
        writer.mo193593r0("showClearDatesButton");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getShowClearDatesButton());
        writer.mo193593r0("startDateButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35948z.f137757a, true)).toJson(writer, customScalarAdapters, value.getStartDateButtonAnalytics());
        writer.mo193593r0("startDatePlaceholderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getStartDatePlaceholderText());
        writer.mo193593r0("submitButtonAnalytics");
        C46463b.m146338b(C46463b.m146339c(C35912a0.f137630a, true)).toJson(writer, customScalarAdapters, value.getSubmitButtonAnalytics());
        writer.mo193593r0("validDaysLowerBoundInclusive");
        C46463b.m146338b(C46463b.m146339c(C35914b0.f137634a, true)).toJson(writer, customScalarAdapters, value.getValidDaysLowerBoundInclusive());
        writer.mo193593r0("validDaysUpperBoundInclusive");
        C46463b.m146338b(C46463b.m146339c(C35916c0.f137638a, true)).toJson(writer, customScalarAdapters, value.getValidDaysUpperBoundInclusive());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}

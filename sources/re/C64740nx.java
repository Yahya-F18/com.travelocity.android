package re;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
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
import ma.InterfaceC46460a;
import md0.am0;
import nd0.C54615r9;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.InquiryFormEGDSDateRangePickerFragment;

/* compiled from: InquiryFormEGDSDateRangePickerFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/nx;", "Lma/a;", "Lre/mx;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/mx;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/mx;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.nx */
/* loaded from: classes13.dex */
public final class C64740nx implements InterfaceC46460a<InquiryFormEGDSDateRangePickerFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64740nx f258790a = new C64740nx();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "firstDayOfWeek", "maxNumberOfDaysSelected", "dateFormat", "startDatePlaceholderText", "endDatePlaceholderText", "selectedStartDate", "selectedEndDate", "showClearDatesButton");

    /* renamed from: c */
    public static final int f258792c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InquiryFormEGDSDateRangePickerFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        am0 am0VarFromJson = null;
        Integer numFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        InquiryFormEGDSDateRangePickerFragment.SelectedStartDate selectedStartDate = null;
        InquiryFormEGDSDateRangePickerFragment.SelectedEndDate selectedEndDate = null;
        Boolean boolFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    am0VarFromJson = C54615r9.f217015a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    selectedStartDate = (InquiryFormEGDSDateRangePickerFragment.SelectedStartDate) C46463b.m146338b(C46463b.m146339c(C64845px.f259318a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    selectedEndDate = (InquiryFormEGDSDateRangePickerFragment.SelectedEndDate) C46463b.m146338b(C46463b.m146339c(C64794ox.f259060a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (am0VarFromJson == null) {
                        C46471f.m146418a(reader, "firstDayOfWeek");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "dateFormat");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "startDatePlaceholderText");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new InquiryFormEGDSDateRangePickerFragment(strFromJson, am0VarFromJson, numFromJson, strFromJson2, strFromJson3, strFromJson4, selectedStartDate, selectedEndDate, boolFromJson);
                    }
                    C46471f.m146418a(reader, "endDatePlaceholderText");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InquiryFormEGDSDateRangePickerFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("firstDayOfWeek");
        C54615r9.f217015a.toJson(writer, customScalarAdapters, value.getFirstDayOfWeek());
        writer.mo193593r0("maxNumberOfDaysSelected");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMaxNumberOfDaysSelected());
        writer.mo193593r0("dateFormat");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDateFormat());
        writer.mo193593r0("startDatePlaceholderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getStartDatePlaceholderText());
        writer.mo193593r0("endDatePlaceholderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getEndDatePlaceholderText());
        writer.mo193593r0("selectedStartDate");
        C46463b.m146338b(C46463b.m146339c(C64845px.f259318a, true)).toJson(writer, customScalarAdapters, value.getSelectedStartDate());
        writer.mo193593r0("selectedEndDate");
        C46463b.m146338b(C46463b.m146339c(C64794ox.f259060a, true)).toJson(writer, customScalarAdapters, value.getSelectedEndDate());
        writer.mo193593r0("showClearDatesButton");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getShowClearDatesButton());
    }
}

package gq2;

import ap2.C5046a;
import ap2.C5052g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import cp2.EnumC20426g;
import ge.EgdsCardinalLocalizedText;
import ge.TemplateModel;
import hq2.EnumC32725d;
import hq2.LodgingErrorMessageData;
import hq2.LodgingLocationState;
import hq2.LodgingValidationData;
import hq2.SoftPackagesState;
import j10.EGDSDateRangePickerFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.ArrayList;
import java.util.List;
import ke.Date;
import kotlin.C73823s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSMaxLengthInputValidationFragment;
import l10.EGDSMinLengthInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSameValueInputValidationFragment;
import md0.kl0;
import md0.kr2;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EgdsSearchFormTravelersField;
import yp2.C85872a;
import yp2.C85873b;
import yp2.C85874c;
import yp2.C85878g;
import yp2.C85879h;
import yp2.C85881j;
import z10.SoftPackagesFragment;

/* compiled from: LodgingValidator.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010*¨\u0006+"}, m122960d2 = {"Lgq2/g;", "", "Lap2/g;", "dateUtils", "<init>", "(Lap2/g;)V", "Lhq2/u;", "validationData", "", "Lhq2/d;", "d", "(Lhq2/u;)Ljava/util/List;", "errors", "Ll10/j;", "errorSummary", "", "b", "(Ljava/util/List;Ll10/j;)Ljava/lang/String;", "Lhq2/c;", "errorMessageData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhq2/c;)Ljava/lang/String;", "Ln10/a;", "location", "e", "(Ln10/a;)Ljava/util/List;", "Lj10/f0;", "datePicker", "Lcp2/g;", "flexibleDatesMode", "Lhq2/v;", "softPackages", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj10/f0;Lcp2/g;Lhq2/v;)Ljava/util/List;", "Lq10/k1;", "travelerSelectorField", "g", "(Lq10/k1;Lhq2/v;)Ljava/util/List;", "Lhq2/h;", "locationState", PhoneLaunchActivity.TAG, "(Lhq2/v;Lhq2/h;)Ljava/util/List;", "Lap2/g;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.g */
/* loaded from: classes2.dex */
public final class C30579g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* compiled from: LodgingValidator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gq2.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114253a;

        static {
            int[] iArr = new int[EnumC32725d.values().length];
            try {
                iArr[EnumC32725d.f123074d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC32725d.f123075e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC32725d.f123077g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC32725d.f123076f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC32725d.f123078h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC32725d.f123081k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC32725d.f123079i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC32725d.f123080j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC32725d.f123082l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f114253a = iArr;
        }
    }

    public C30579g(@NotNull C5052g dateUtils) {
        Intrinsics.checkNotNullParameter(dateUtils, "dateUtils");
        this.dateUtils = dateUtils;
    }

    @NotNull
    /* renamed from: a */
    public final String m91289a(@NotNull LodgingErrorMessageData errorMessageData) {
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM269623f;
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM23878v;
        LodgingLocationState originState;
        EgdsSearchFormLocationField locationField;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM269623f2;
        LodgingLocationState originState2;
        EgdsSearchFormLocationField locationField2;
        EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragmentM269625h;
        Intrinsics.checkNotNullParameter(errorMessageData, "errorMessageData");
        EnumC32725d lodgingErrorType = errorMessageData.getLodgingErrorType();
        String errorMessage = null;
        switch (lodgingErrorType == null ? -1 : a.f114253a[lodgingErrorType.ordinal()]) {
            case -1:
                errorMessage = "";
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                EgdsSearchFormLocationField location = errorMessageData.getLocation();
                if (location != null && (eGDSRequiredInputValidationFragmentM269623f = C85878g.m269623f(location)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM269623f.getErrorMessage();
                    break;
                }
                break;
            case 2:
                EgdsSearchFormLocationField location2 = errorMessageData.getLocation();
                if (location2 != null && (eGDSMinLengthInputValidationFragmentM269621d = C85878g.m269621d(location2)) != null) {
                    errorMessage = eGDSMinLengthInputValidationFragmentM269621d.getErrorMessage();
                    break;
                }
                break;
            case 3:
                EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(errorMessageData.getDatePicker());
                if (eGDSMaxLengthInputValidationFragmentM23877u != null) {
                    errorMessage = eGDSMaxLengthInputValidationFragmentM23877u.getErrorMessage();
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
                EgdsSearchFormDatePickerField datePicker = errorMessageData.getDatePicker();
                if (datePicker != null && (eGDSRequiredInputValidationFragmentM23878v = C5046a.m23878v(datePicker)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM23878v.getErrorMessage();
                    break;
                }
                break;
            case 7:
                SoftPackagesState softPackages = errorMessageData.getSoftPackages();
                if (softPackages != null && (originState = softPackages.getOriginState()) != null && (locationField = originState.getLocationField()) != null && (eGDSRequiredInputValidationFragmentM269623f2 = C85878g.m269623f(locationField)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM269623f2.getErrorMessage();
                    break;
                }
                break;
            case 8:
                SoftPackagesState softPackages2 = errorMessageData.getSoftPackages();
                if (softPackages2 != null && (originState2 = softPackages2.getOriginState()) != null && (locationField2 = originState2.getLocationField()) != null && (eGDSSameValueInputValidationFragmentM269625h = C85878g.m269625h(locationField2)) != null) {
                    errorMessage = eGDSSameValueInputValidationFragmentM269625h.getErrorMessage();
                    break;
                }
                break;
            case 9:
                SoftPackagesState softPackages3 = errorMessageData.getSoftPackages();
                if (softPackages3 != null) {
                    errorMessage = softPackages3.getMaxTravelersErrorMessage();
                    break;
                }
                break;
        }
        return errorMessage == null ? "" : errorMessage;
    }

    @NotNull
    /* renamed from: b */
    public final String m91290b(@NotNull List<? extends EnumC32725d> errors, EGDSErrorSummaryFragment errorSummary) {
        EgdsCardinalLocalizedText egdsCardinalLocalizedTextM269602a;
        String key;
        TemplateModel templateModel;
        Intrinsics.checkNotNullParameter(errors, "errors");
        if (errors.isEmpty() || errorSummary == null || (egdsCardinalLocalizedTextM269602a = C85873b.m269602a(errorSummary)) == null) {
            return "";
        }
        String strM130407J = null;
        String strM269605b = errors.size() > 1 ? C85874c.m269605b(egdsCardinalLocalizedTextM269602a.m88236e(), kr2.f194518h) : null;
        String strM269605b2 = C85874c.m269605b(egdsCardinalLocalizedTextM269602a.m88236e(), C85874c.m269606c(errors.size()));
        String str = strM269605b2 == null ? strM269605b : strM269605b2;
        EgdsCardinalLocalizedText.Model model = (EgdsCardinalLocalizedText.Model) CollectionsKt.firstOrNull(egdsCardinalLocalizedTextM269602a.m88234c());
        if (model == null || (templateModel = model.getTemplateModel()) == null || (key = templateModel.getKey()) == null) {
            key = "errorCount";
        }
        if (str != null) {
            strM130407J = C41405k.m130407J(str, "${" + key + "}", String.valueOf(errors.size()), false, 4, null);
        }
        return strM130407J == null ? "" : strM130407J;
    }

    /* renamed from: c */
    public final List<EnumC32725d> m91291c(EgdsSearchFormDatePickerField datePicker, EnumC20426g flexibleDatesMode, SoftPackagesState softPackages) {
        SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        ArrayList arrayList = new ArrayList();
        if (flexibleDatesMode != EnumC20426g.f70187e) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePicker);
            Date date = (eGDSDateRangePickerFragmentM23859c == null || (selectedStartDate = eGDSDateRangePickerFragmentM23859c.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
            Date date2 = (eGDSDateRangePickerFragmentM23859c == null || (selectedEndDate = eGDSDateRangePickerFragmentM23859c.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
            String value = datePicker != null ? datePicker.getValue() : null;
            if (value == null || value.length() == 0) {
                EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(datePicker);
                if (eGDSDateRangePickerFragmentM23859c2 != null ? Intrinsics.m123810e(eGDSDateRangePickerFragmentM23859c2.getShowClearDatesButton(), Boolean.FALSE) : false) {
                    arrayList.add(EnumC32725d.f123076f);
                }
            } else if (date != null && date2 != null) {
                int iM23923b = this.dateUtils.m23923b(date, date2);
                EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(datePicker);
                if (iM23923b >= (eGDSMaxLengthInputValidationFragmentM23877u != null ? eGDSMaxLengthInputValidationFragmentM23877u.getMaxLength() : 29)) {
                    arrayList.add(EnumC32725d.f123077g);
                } else if (iM23923b == 0) {
                    arrayList.add(EnumC32725d.f123078h);
                }
                if (softPackages != null && (validDaysUpperBoundInclusive = softPackages.getValidDaysUpperBoundInclusive()) != null && C73823s.f298277a.m232865e(date2, C85881j.m269685g(validDaysUpperBoundInclusive).getDate())) {
                    arrayList.add(EnumC32725d.f123081k);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final List<EnumC32725d> m91292d(@NotNull LodgingValidationData validationData) {
        Intrinsics.checkNotNullParameter(validationData, "validationData");
        LodgingLocationState locationState = validationData.getLocationState();
        List<EnumC32725d> listM91293e = m91293e(locationState != null ? locationState.getLocationField() : null);
        List<EnumC32725d> listM91291c = m91291c(validationData.getDatePicker(), validationData.getFlexibleDatesMode(), validationData.getSoftPackages());
        return CollectionsKt.m123319V0(CollectionsKt.m123319V0(CollectionsKt.m123319V0(listM91293e, listM91291c), m91295g(validationData.getTravelerSelectorField(), validationData.getSoftPackages())), m91294f(validationData.getSoftPackages(), validationData.getLocationState()));
    }

    /* renamed from: e */
    public final List<EnumC32725d> m91293e(EgdsSearchFormLocationField location) {
        ArrayList arrayList = new ArrayList();
        String value = location != null ? location.getValue() : null;
        if (value == null || value.length() == 0) {
            arrayList.add(EnumC32725d.f123074d);
            return arrayList;
        }
        int length = value.length();
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d = C85878g.m269621d(location);
        if (length < (eGDSMinLengthInputValidationFragmentM269621d != null ? eGDSMinLengthInputValidationFragmentM269621d.getMinLength() : -1)) {
            arrayList.add(EnumC32725d.f123075e);
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List<EnumC32725d> m91294f(SoftPackagesState softPackages, LodgingLocationState locationState) {
        EgdsSearchFormLocationField locationField;
        SuggestionV4 suggestion;
        HierarchyInfo hierarchyInfo;
        Airport airport;
        EgdsSearchFormLocationField locationField2;
        EgdsSearchFormLocationField locationField3;
        SuggestionV4 suggestion2;
        HierarchyInfo hierarchyInfo2;
        Airport airport2;
        EgdsSearchFormLocationField locationField4;
        ArrayList arrayList = new ArrayList();
        if (softPackages != null) {
            EGDSBasicCheckBoxFragment addFlight = softPackages.getAddFlight();
            String regionId = null;
            boolean z14 = (addFlight != null ? addFlight.getState() : null) == kl0.f194392g;
            LodgingLocationState originState = softPackages.getOriginState();
            String value = (originState == null || (locationField4 = originState.getLocationField()) == null) ? null : locationField4.getValue();
            LodgingLocationState originState2 = softPackages.getOriginState();
            String airportCode = (originState2 == null || (suggestion2 = originState2.getSuggestion()) == null || (hierarchyInfo2 = suggestion2.getHierarchyInfo()) == null || (airport2 = hierarchyInfo2.getAirport()) == null) ? null : airport2.getAirportCode();
            LodgingLocationState originState3 = softPackages.getOriginState();
            String regionId2 = (originState3 == null || (locationField3 = originState3.getLocationField()) == null) ? null : locationField3.getRegionId();
            String value2 = (locationState == null || (locationField2 = locationState.getLocationField()) == null) ? null : locationField2.getValue();
            String airportCode2 = (locationState == null || (suggestion = locationState.getSuggestion()) == null || (hierarchyInfo = suggestion.getHierarchyInfo()) == null || (airport = hierarchyInfo.getAirport()) == null) ? null : airport.getAirportCode();
            if (locationState != null && (locationField = locationState.getLocationField()) != null) {
                regionId = locationField.getRegionId();
            }
            boolean zM123810e = Intrinsics.m123810e(value2, value);
            boolean zM269597e = C85872a.m269597e(regionId2, regionId);
            boolean zM269597e2 = C85872a.m269597e(airportCode, airportCode2);
            if (z14) {
                if (value == null || value.length() == 0) {
                    arrayList.add(EnumC32725d.f123079i);
                    return arrayList;
                }
                if (zM123810e || zM269597e || zM269597e2) {
                    arrayList.add(EnumC32725d.f123080j);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public final List<EnumC32725d> m91295g(EgdsSearchFormTravelersField travelerSelectorField, SoftPackagesState softPackages) {
        Integer maxBookableTravelers;
        ArrayList arrayList = new ArrayList();
        int iH1 = CollectionsKt.m123334h1(C85879h.m269635G(travelerSelectorField).values()) + C41064g.m123538A(C85879h.m269636H(travelerSelectorField).values()).size() + C41064g.m123538A(C85879h.m269638J(travelerSelectorField).values()).size() + C41064g.m123538A(C85879h.m269637I(travelerSelectorField).values()).size();
        int iIntValue = (softPackages == null || (maxBookableTravelers = softPackages.getMaxBookableTravelers()) == null) ? Integer.MAX_VALUE : maxBookableTravelers.intValue();
        if (C85881j.m269686h(softPackages) && iH1 > iIntValue) {
            arrayList.add(EnumC32725d.f123082l);
        }
        return arrayList;
    }

    public /* synthetic */ C30579g(C5052g c5052g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C5052g() : c5052g);
    }
}

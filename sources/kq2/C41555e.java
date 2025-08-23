package kq2;

import ap2.C5046a;
import ap2.C5052g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e20.PackagesSearchFormFragment;
import ge.EgdsCardinalLocalizedText;
import ge.TemplateModel;
import j10.EGDSDateRangePickerFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.ArrayList;
import java.util.List;
import ke.Date;
import kotlin.C73823s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSMaxLengthInputValidationFragment;
import l10.EGDSMinLengthInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSameValueInputValidationFragment;
import lq2.EnumC45076i;
import lq2.PackagesErrorMessageData;
import lq2.PackagesValidationData;
import md0.ak2;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import yp2.C85873b;
import yp2.C85874c;
import yp2.C85878g;

/* compiled from: PackagesValidator.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015JQ\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010#\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&¨\u0006'"}, m122960d2 = {"Lkq2/e;", "", "Lap2/g;", "dateUtils", "<init>", "(Lap2/g;)V", "Llq2/r;", "validationData", "", "Llq2/i;", "d", "(Llq2/r;)Ljava/util/List;", "errors", "Le20/a$b;", "errorSummary", "", "b", "(Ljava/util/List;Le20/a$b;)Ljava/lang/String;", "Llq2/h;", "errorMessageData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llq2/h;)Ljava/lang/String;", "Ln10/a;", "originLocation", "destinationLocation", "originalAirportCode", "destinationAirportCode", "Lmd0/ak2;", "packageType", "e", "(Ln10/a;Ln10/a;Ljava/lang/String;Ljava/lang/String;Lmd0/ak2;)Ljava/util/List;", "Lj10/f0;", "datePicker", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj10/f0;)Ljava/util/List;", "partialStayDatePicker", PhoneLaunchActivity.TAG, "(Lj10/f0;Lj10/f0;)Ljava/util/List;", "Lap2/g;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kq2.e */
/* loaded from: classes2.dex */
public final class C41555e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* compiled from: PackagesValidator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kq2.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f165146a;

        static {
            int[] iArr = new int[EnumC45076i.values().length];
            try {
                iArr[EnumC45076i.f181056d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC45076i.f181057e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC45076i.f181058f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC45076i.f181059g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC45076i.f181060h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC45076i.f181062j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC45076i.f181061i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC45076i.f181063k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC45076i.f181064l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC45076i.f181066n.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC45076i.f181065m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC45076i.f181067o.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f165146a = iArr;
        }
    }

    public C41555e(@NotNull C5052g dateUtils) {
        Intrinsics.checkNotNullParameter(dateUtils, "dateUtils");
        this.dateUtils = dateUtils;
    }

    @NotNull
    /* renamed from: a */
    public final String m130956a(@NotNull PackagesErrorMessageData errorMessageData) {
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM269623f;
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM269623f2;
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d2;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM23878v;
        EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM23878v2;
        Intrinsics.checkNotNullParameter(errorMessageData, "errorMessageData");
        EnumC45076i packagesErrorType = errorMessageData.getPackagesErrorType();
        String errorMessage = null;
        switch (packagesErrorType == null ? -1 : a.f165146a[packagesErrorType.ordinal()]) {
            case -1:
                errorMessage = "";
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                EgdsSearchFormLocationField originLocation = errorMessageData.getOriginLocation();
                if (originLocation != null && (eGDSRequiredInputValidationFragmentM269623f = C85878g.m269623f(originLocation)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM269623f.getErrorMessage();
                    break;
                }
                break;
            case 2:
                EgdsSearchFormLocationField originLocation2 = errorMessageData.getOriginLocation();
                if (originLocation2 != null && (eGDSMinLengthInputValidationFragmentM269621d = C85878g.m269621d(originLocation2)) != null) {
                    errorMessage = eGDSMinLengthInputValidationFragmentM269621d.getErrorMessage();
                    break;
                }
                break;
            case 3:
                EgdsSearchFormLocationField destinationLocation = errorMessageData.getDestinationLocation();
                if (destinationLocation != null && (eGDSRequiredInputValidationFragmentM269623f2 = C85878g.m269623f(destinationLocation)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM269623f2.getErrorMessage();
                    break;
                }
                break;
            case 4:
                EgdsSearchFormLocationField destinationLocation2 = errorMessageData.getDestinationLocation();
                if (destinationLocation2 != null && (eGDSMinLengthInputValidationFragmentM269621d2 = C85878g.m269621d(destinationLocation2)) != null) {
                    errorMessage = eGDSMinLengthInputValidationFragmentM269621d2.getErrorMessage();
                    break;
                }
                break;
            case 5:
                EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragmentM269624g = C85878g.m269624g(errorMessageData.m142215c());
                if (eGDSSameValueInputValidationFragmentM269624g != null) {
                    errorMessage = eGDSSameValueInputValidationFragmentM269624g.getErrorMessage();
                    break;
                }
                break;
            case 6:
                EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u2 = C5046a.m23877u(errorMessageData.getDatePicker());
                if (eGDSMaxLengthInputValidationFragmentM23877u2 != null) {
                    errorMessage = eGDSMaxLengthInputValidationFragmentM23877u2.getErrorMessage();
                    break;
                }
                break;
            case 7:
            case 8:
                EgdsSearchFormDatePickerField datePicker = errorMessageData.getDatePicker();
                if (datePicker != null && (eGDSRequiredInputValidationFragmentM23878v = C5046a.m23878v(datePicker)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM23878v.getErrorMessage();
                    break;
                }
                break;
            case 9:
                errorMessage = errorMessageData.getPartialStayOutsideOfTripError();
                break;
            case 10:
                EgdsSearchFormDatePickerField partialStayDatePicker = errorMessageData.getPartialStayDatePicker();
                if (partialStayDatePicker != null && (eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(partialStayDatePicker)) != null) {
                    errorMessage = eGDSMaxLengthInputValidationFragmentM23877u.getErrorMessage();
                    break;
                }
                break;
            case 11:
            case 12:
                EgdsSearchFormDatePickerField partialStayDatePicker2 = errorMessageData.getPartialStayDatePicker();
                if (partialStayDatePicker2 != null && (eGDSRequiredInputValidationFragmentM23878v2 = C5046a.m23878v(partialStayDatePicker2)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM23878v2.getErrorMessage();
                    break;
                }
                break;
        }
        return errorMessage == null ? "" : errorMessage;
    }

    @NotNull
    /* renamed from: b */
    public final String m130957b(@NotNull List<? extends EnumC45076i> errors, PackagesSearchFormFragment.ErrorSummary errorSummary) {
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        EgdsCardinalLocalizedText egdsCardinalLocalizedTextM269602a;
        String key;
        String strM130407J;
        TemplateModel templateModel;
        Intrinsics.checkNotNullParameter(errors, "errors");
        if (errors.isEmpty() || errorSummary == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null || (egdsCardinalLocalizedTextM269602a = C85873b.m269602a(eGDSErrorSummaryFragment)) == null) {
            return "";
        }
        String strM269605b = C85874c.m269605b(egdsCardinalLocalizedTextM269602a.m88236e(), C85874c.m269606c(errors.size()));
        EgdsCardinalLocalizedText.Model model = (EgdsCardinalLocalizedText.Model) CollectionsKt.firstOrNull(egdsCardinalLocalizedTextM269602a.m88234c());
        if (model == null || (templateModel = model.getTemplateModel()) == null || (key = templateModel.getKey()) == null) {
            key = "errorCount";
        }
        if (strM269605b != null) {
            strM130407J = C41405k.m130407J(strM269605b, "${" + key + "}", String.valueOf(errors.size()), false, 4, null);
        } else {
            strM130407J = null;
        }
        return strM130407J == null ? "" : strM130407J;
    }

    /* renamed from: c */
    public final List<EnumC45076i> m130958c(EgdsSearchFormDatePickerField datePicker) {
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        ArrayList arrayList = new ArrayList();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePicker);
        Date date = (eGDSDateRangePickerFragmentM23859c == null || (selectedStartDate = eGDSDateRangePickerFragmentM23859c.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        Date date2 = (eGDSDateRangePickerFragmentM23859c == null || (selectedEndDate = eGDSDateRangePickerFragmentM23859c.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        String value = datePicker != null ? datePicker.getValue() : null;
        if (value == null || value.length() == 0) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(datePicker);
            if (eGDSDateRangePickerFragmentM23859c2 != null ? Intrinsics.m123810e(eGDSDateRangePickerFragmentM23859c2.getShowClearDatesButton(), Boolean.FALSE) : false) {
                arrayList.add(EnumC45076i.f181061i);
            }
        } else if (date != null && date2 != null) {
            int iM23923b = this.dateUtils.m23923b(date, date2);
            EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(datePicker);
            if (iM23923b >= (eGDSMaxLengthInputValidationFragmentM23877u != null ? eGDSMaxLengthInputValidationFragmentM23877u.getMaxLength() : 29)) {
                arrayList.add(EnumC45076i.f181062j);
                return arrayList;
            }
            if (iM23923b == 0) {
                arrayList.add(EnumC45076i.f181063k);
                return arrayList;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final List<EnumC45076i> m130959d(@NotNull PackagesValidationData validationData) {
        Intrinsics.checkNotNullParameter(validationData, "validationData");
        List<EnumC45076i> listM130960e = m130960e(validationData.getOriginLocation(), validationData.getDestinationLocation(), validationData.getOriginLocationAirportCode(), validationData.getDestinationLocationAirportCode(), validationData.getPackageType());
        List<EnumC45076i> listM130958c = m130958c(validationData.getDatePicker());
        return CollectionsKt.m123319V0(CollectionsKt.m123319V0(listM130960e, listM130958c), m130961f(validationData.getDatePicker(), validationData.getPartialStayDatePicker()));
    }

    /* renamed from: e */
    public final List<EnumC45076i> m130960e(EgdsSearchFormLocationField originLocation, EgdsSearchFormLocationField destinationLocation, String originalAirportCode, String destinationAirportCode, ak2 packageType) {
        ArrayList arrayList = new ArrayList();
        String value = destinationLocation != null ? destinationLocation.getValue() : null;
        if (value == null || value.length() == 0) {
            arrayList.add(EnumC45076i.f181058f);
        } else {
            int length = value.length();
            EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d = C85878g.m269621d(destinationLocation);
            if (length < (eGDSMinLengthInputValidationFragmentM269621d != null ? eGDSMinLengthInputValidationFragmentM269621d.getMinLength() : -1)) {
                arrayList.add(EnumC45076i.f181059g);
            }
        }
        if (C41554d.m130951b(packageType)) {
            String value2 = originLocation != null ? originLocation.getValue() : null;
            if (value2 == null || value2.length() == 0) {
                arrayList.add(EnumC45076i.f181056d);
            } else {
                int length2 = value2.length();
                EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d2 = C85878g.m269621d(originLocation);
                if (length2 < (eGDSMinLengthInputValidationFragmentM269621d2 != null ? eGDSMinLengthInputValidationFragmentM269621d2.getMinLength() : -1)) {
                    arrayList.add(EnumC45076i.f181057e);
                    return arrayList;
                }
                if (Intrinsics.m123810e(value2, value)) {
                    arrayList.add(EnumC45076i.f181060h);
                    return arrayList;
                }
                if (originalAirportCode != null && destinationAirportCode != null && Intrinsics.m123810e(originalAirportCode, destinationAirportCode)) {
                    arrayList.add(EnumC45076i.f181060h);
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List<EnumC45076i> m130961f(EgdsSearchFormDatePickerField datePicker, EgdsSearchFormDatePickerField partialStayDatePicker) {
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate2;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate2;
        ArrayList arrayList = new ArrayList();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePicker);
        Date date = (eGDSDateRangePickerFragmentM23859c == null || (selectedStartDate2 = eGDSDateRangePickerFragmentM23859c.getSelectedStartDate()) == null) ? null : selectedStartDate2.getDate();
        Date date2 = (eGDSDateRangePickerFragmentM23859c == null || (selectedEndDate2 = eGDSDateRangePickerFragmentM23859c.getSelectedEndDate()) == null) ? null : selectedEndDate2.getDate();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(partialStayDatePicker);
        Date date3 = (eGDSDateRangePickerFragmentM23859c2 == null || (selectedStartDate = eGDSDateRangePickerFragmentM23859c2.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        Date date4 = (eGDSDateRangePickerFragmentM23859c2 == null || (selectedEndDate = eGDSDateRangePickerFragmentM23859c2.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        String value = partialStayDatePicker != null ? partialStayDatePicker.getValue() : null;
        if (value == null || value.length() == 0) {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c3 = C5046a.m23859c(partialStayDatePicker);
            if (eGDSDateRangePickerFragmentM23859c3 != null ? Intrinsics.m123810e(eGDSDateRangePickerFragmentM23859c3.getShowClearDatesButton(), Boolean.FALSE) : false) {
                arrayList.add(EnumC45076i.f181065m);
            }
        } else if (date != null && date2 != null && date3 != null && date4 != null) {
            C73823s c73823s = C73823s.f298277a;
            boolean z14 = c73823s.m232867g(date3, date) || c73823s.m232865e(date3, date);
            boolean z15 = c73823s.m232867g(date4, date2) || c73823s.m232866f(date4, date2);
            int iM23923b = this.dateUtils.m23923b(date3, date4);
            EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(partialStayDatePicker);
            int maxLength = eGDSMaxLengthInputValidationFragmentM23877u != null ? eGDSMaxLengthInputValidationFragmentM23877u.getMaxLength() : 29;
            if (!z14 || !z15) {
                arrayList.add(EnumC45076i.f181064l);
                return arrayList;
            }
            if (iM23923b == 0) {
                arrayList.add(EnumC45076i.f181067o);
                return arrayList;
            }
            if (iM23923b >= maxLength) {
                arrayList.add(EnumC45076i.f181066n);
                return arrayList;
            }
        }
        return arrayList;
    }

    public /* synthetic */ C41555e(C5052g c5052g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C5052g() : c5052g);
    }
}

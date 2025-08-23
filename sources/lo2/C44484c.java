package lo2;

import ap2.C5046a;
import ap2.C5052g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCardinalLocalizedText;
import ge.TemplateModel;
import j10.EGDSDateRangePickerFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.ArrayList;
import java.util.List;
import ke.Date;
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
import md0.kr2;
import mo2.ActivityErrorMessageData;
import mo2.ActivityValidationData;
import mo2.EnumC52669b;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import yp2.C85873b;
import yp2.C85874c;
import yp2.C85878g;

/* compiled from: ActivityValidator.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Llo2/c;", "", "Lap2/g;", "dateUtils", "<init>", "(Lap2/g;)V", "Lmo2/l;", "validationData", "", "Lmo2/b;", "d", "(Lmo2/l;)Ljava/util/List;", "errors", "Ll10/j;", "errorSummary", "", "b", "(Ljava/util/List;Ll10/j;)Ljava/lang/String;", "Lmo2/a;", "errorMessageData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmo2/a;)Ljava/lang/String;", "Ln10/a;", "location", "e", "(Ln10/a;)Ljava/util/List;", "Lj10/f0;", "datePicker", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj10/f0;)Ljava/util/List;", "Lap2/g;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lo2.c */
/* loaded from: classes2.dex */
public final class C44484c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* compiled from: ActivityValidator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lo2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f178587a;

        static {
            int[] iArr = new int[EnumC52669b.values().length];
            try {
                iArr[EnumC52669b.f210803d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC52669b.f210804e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC52669b.f210805f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC52669b.f210806g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f178587a = iArr;
        }
    }

    public C44484c(@NotNull C5052g dateUtils) {
        Intrinsics.checkNotNullParameter(dateUtils, "dateUtils");
        this.dateUtils = dateUtils;
    }

    @NotNull
    /* renamed from: a */
    public final String m139986a(@NotNull ActivityErrorMessageData errorMessageData) {
        String errorMessage;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM269623f;
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentM23878v;
        EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u;
        Intrinsics.checkNotNullParameter(errorMessageData, "errorMessageData");
        EnumC52669b activityErrorType = errorMessageData.getActivityErrorType();
        int i14 = activityErrorType == null ? -1 : a.f178587a[activityErrorType.ordinal()];
        if (i14 != -1) {
            errorMessage = null;
            if (i14 == 1) {
                EgdsSearchFormLocationField location = errorMessageData.getLocation();
                if (location != null && (eGDSRequiredInputValidationFragmentM269623f = C85878g.m269623f(location)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM269623f.getErrorMessage();
                }
            } else if (i14 == 2) {
                EgdsSearchFormLocationField location2 = errorMessageData.getLocation();
                if (location2 != null && (eGDSMinLengthInputValidationFragmentM269621d = C85878g.m269621d(location2)) != null) {
                    errorMessage = eGDSMinLengthInputValidationFragmentM269621d.getErrorMessage();
                }
            } else if (i14 == 3) {
                EgdsSearchFormDatePickerField datePicker = errorMessageData.getDatePicker();
                if (datePicker != null && (eGDSRequiredInputValidationFragmentM23878v = C5046a.m23878v(datePicker)) != null) {
                    errorMessage = eGDSRequiredInputValidationFragmentM23878v.getErrorMessage();
                }
            } else {
                if (i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                EgdsSearchFormDatePickerField datePicker2 = errorMessageData.getDatePicker();
                if (datePicker2 != null && (eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(datePicker2)) != null) {
                    errorMessage = eGDSMaxLengthInputValidationFragmentM23877u.getErrorMessage();
                }
            }
        } else {
            errorMessage = "";
        }
        return errorMessage == null ? "" : errorMessage;
    }

    @NotNull
    /* renamed from: b */
    public final String m139987b(@NotNull List<? extends EnumC52669b> errors, EGDSErrorSummaryFragment errorSummary) {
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
    public final List<EnumC52669b> m139988c(EgdsSearchFormDatePickerField datePicker) {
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
                arrayList.add(EnumC52669b.f210805f);
            }
        } else if (date != null && date2 != null) {
            int iM23923b = this.dateUtils.m23923b(date, date2);
            EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentM23877u = C5046a.m23877u(datePicker);
            if (iM23923b >= (eGDSMaxLengthInputValidationFragmentM23877u != null ? eGDSMaxLengthInputValidationFragmentM23877u.getMaxLength() : 29)) {
                arrayList.add(EnumC52669b.f210806g);
                return arrayList;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final List<EnumC52669b> m139989d(@NotNull ActivityValidationData validationData) {
        Intrinsics.checkNotNullParameter(validationData, "validationData");
        return CollectionsKt.m123319V0(m139990e(validationData.getLocationField()), m139988c(validationData.getDatePicker()));
    }

    /* renamed from: e */
    public final List<EnumC52669b> m139990e(EgdsSearchFormLocationField location) {
        ArrayList arrayList = new ArrayList();
        String value = location != null ? location.getValue() : null;
        if (value == null || value.length() == 0) {
            arrayList.add(EnumC52669b.f210803d);
            return arrayList;
        }
        int length = value.length();
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentM269621d = C85878g.m269621d(location);
        if (length < (eGDSMinLengthInputValidationFragmentM269621d != null ? eGDSMinLengthInputValidationFragmentM269621d.getMinLength() : -1)) {
            arrayList.add(EnumC52669b.f210804e);
        }
        return arrayList;
    }

    public /* synthetic */ C44484c(C5052g c5052g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C5052g() : c5052g);
    }
}

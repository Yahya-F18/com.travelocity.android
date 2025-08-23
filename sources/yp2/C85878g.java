package yp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C73824t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSInputValidationFragment;
import l10.EGDSMinLengthInputValidationFragment;
import l10.EGDSRequiredInputValidationFragment;
import l10.EGDSSameValueInputValidationFragment;
import l10.EGDSSearchFormLocationsFieldFragment;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: SearchFormLocationFieldUtils.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001c\u0010\f\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001c\u0010\u0010\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\" \u0010\u0010\u001a\u0004\u0018\u00010\r*\b\u0012\u0004\u0012\u00020\u00120\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017\"\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017\"\u001a\u0010 \u001a\u0004\u0018\u00010\u0015*\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010\"\u001a\u0004\u0018\u00010\u0015*\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\"\u001c\u0010&\u001a\u0004\u0018\u00010#*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Ln10/a;", "Ln10/e0;", "i", "(Ln10/a;)Ln10/e0;", "typeaheadInfoFragment", "Ll10/s;", "d", "(Ln10/a;)Ll10/s;", "minLengthInputValidation", "Ll10/y;", PhoneLaunchActivity.TAG, "(Ln10/a;)Ll10/y;", "requiredInputValidation", "Ll10/a0;", "h", "(Ln10/a;)Ll10/a0;", "sameValueInputValidation", "", "Ll10/j0$d;", "g", "(Ljava/util/List;)Ll10/a0;", "Lke/l;", "e", "(Ln10/a;)Lke/l;", "openFormAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "closeFormAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "changeLocationAnalytics", "Lq10/a;", "b", "(Lq10/a;)Lke/l;", "checkedTrackAnalytics", "j", "uncheckedTrackAnalytics", "", "k", "(Ln10/a;)Ljava/lang/Boolean;", "isDestination", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp2.g */
/* loaded from: classes2.dex */
public final class C85878g {
    /* renamed from: a */
    public static final ClientSideAnalytics m269618a(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (egdsSearchFormLocationField == null || (changeAnalytics = egdsSearchFormLocationField.getChangeAnalytics()) == null || (searchFormClientSideAnalyticsFragment = changeAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return C73824t.m232872d(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m269619b(@NotNull EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment) {
        Intrinsics.checkNotNullParameter(eGDSBasicCheckBoxFragment, "<this>");
        EGDSBasicCheckBoxFragment.CheckedAnalytics checkedAnalytics = eGDSBasicCheckBoxFragment.getCheckedAnalytics();
        if (checkedAnalytics != null) {
            return checkedAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m269620c(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        EgdsSearchFormLocationField.CloseAnalytics closeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (egdsSearchFormLocationField == null || (closeAnalytics = egdsSearchFormLocationField.getCloseAnalytics()) == null || (searchFormClientSideAnalyticsFragment = closeAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return C73824t.m232872d(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: d */
    public static final EGDSMinLengthInputValidationFragment m269621d(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        List<EgdsSearchFormLocationField.Validation> listM167794u;
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        if (egdsSearchFormLocationField != null && (listM167794u = egdsSearchFormLocationField.m167794u()) != null) {
            Iterator<T> it = listM167794u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsSearchFormLocationField.Validation) next).getEGDSInputValidationFragment().getEGDSMinLengthInputValidationFragment() != null) {
                    break;
                }
            }
            EgdsSearchFormLocationField.Validation validation = (EgdsSearchFormLocationField.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSMinLengthInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m269622e(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (egdsSearchFormLocationField == null || (action = egdsSearchFormLocationField.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (analytics = openTypeaheadActionFragment.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return C73824t.m232872d(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: f */
    public static final EGDSRequiredInputValidationFragment m269623f(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        List<EgdsSearchFormLocationField.Validation> listM167794u;
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        if (egdsSearchFormLocationField != null && (listM167794u = egdsSearchFormLocationField.m167794u()) != null) {
            Iterator<T> it = listM167794u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsSearchFormLocationField.Validation) next).getEGDSInputValidationFragment().getEGDSRequiredInputValidationFragment() != null) {
                    break;
                }
            }
            EgdsSearchFormLocationField.Validation validation = (EgdsSearchFormLocationField.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSRequiredInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final EGDSSameValueInputValidationFragment m269624g(@NotNull List<EGDSSearchFormLocationsFieldFragment.Validation> list) {
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EGDSSearchFormLocationsFieldFragment.Validation) next).getEGDSInputValidationFragment().getEGDSSameValueInputValidationFragment() != null) {
                break;
            }
        }
        EGDSSearchFormLocationsFieldFragment.Validation validation = (EGDSSearchFormLocationsFieldFragment.Validation) next;
        if (validation == null || (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) == null) {
            return null;
        }
        return eGDSInputValidationFragment.getEGDSSameValueInputValidationFragment();
    }

    /* renamed from: h */
    public static final EGDSSameValueInputValidationFragment m269625h(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        List<EgdsSearchFormLocationField.Validation> listM167794u;
        Object next;
        EGDSInputValidationFragment eGDSInputValidationFragment;
        if (egdsSearchFormLocationField != null && (listM167794u = egdsSearchFormLocationField.m167794u()) != null) {
            Iterator<T> it = listM167794u.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsSearchFormLocationField.Validation) next).getEGDSInputValidationFragment().getEGDSSameValueInputValidationFragment() != null) {
                    break;
                }
            }
            EgdsSearchFormLocationField.Validation validation = (EgdsSearchFormLocationField.Validation) next;
            if (validation != null && (eGDSInputValidationFragment = validation.getEGDSInputValidationFragment()) != null) {
                return eGDSInputValidationFragment.getEGDSSameValueInputValidationFragment();
            }
        }
        return null;
    }

    /* renamed from: i */
    public static final TypeaheadInfoFragment m269626i(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        if (egdsSearchFormLocationField == null || (action = egdsSearchFormLocationField.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (info = openTypeaheadActionFragment.getInfo()) == null) {
            return null;
        }
        return info.getTypeaheadInfoFragment();
    }

    /* renamed from: j */
    public static final ClientSideAnalytics m269627j(@NotNull EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment) {
        Intrinsics.checkNotNullParameter(eGDSBasicCheckBoxFragment, "<this>");
        EGDSBasicCheckBoxFragment.UncheckedAnalytics uncheckedAnalytics = eGDSBasicCheckBoxFragment.getUncheckedAnalytics();
        if (uncheckedAnalytics != null) {
            return uncheckedAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: k */
    public static final Boolean m269628k(EgdsSearchFormLocationField egdsSearchFormLocationField) {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Info info;
        TypeaheadInfoFragment typeaheadInfoFragment;
        if (egdsSearchFormLocationField == null || (action = egdsSearchFormLocationField.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (info = openTypeaheadActionFragment.getInfo()) == null || (typeaheadInfoFragment = info.getTypeaheadInfoFragment()) == null) {
            return null;
        }
        return Boolean.valueOf(typeaheadInfoFragment.getIsDestination());
    }
}

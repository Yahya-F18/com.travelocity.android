package yp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C73824t;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSSearchFormSelectActionFragment;
import l10.EgdsSearchFormInputField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.SearchFormClientSideAnalyticsFragment;
import sb3.Option;

/* compiled from: SearchFormInputFieldUtils.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\" \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u001a\u0010\r\u001a\u00020\u0007*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0013\u001a\u00020\u0001*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0006*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, m122960d2 = {"Ll10/q1;", "", "optionValue", "Lke/l;", PhoneLaunchActivity.TAG, "(Ll10/q1;Ljava/lang/String;)Lke/l;", "", "Lsb3/t;", "d", "(Ll10/q1;)Ljava/util/List;", "optionList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll10/q1;)Lsb3/t;", "firstSelectedOptionOrDefault", "b", "(Ll10/q1;)Lke/l;", "analytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/q1;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ll10/q0$c;", "e", UrlParamsAndKeys.optionsParam, "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yp2.f */
/* loaded from: classes2.dex */
public final class C85877f {
    @NotNull
    /* renamed from: a */
    public static final String m269612a(EgdsSearchFormInputField egdsSearchFormInputField) {
        EgdsSearchFormInputField.Action action;
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment;
        String accessibility = (egdsSearchFormInputField == null || (action = egdsSearchFormInputField.getAction()) == null || (eGDSSearchFormSelectActionFragment = action.getEGDSSearchFormSelectActionFragment()) == null) ? null : eGDSSearchFormSelectActionFragment.getAccessibility();
        return accessibility == null ? "" : accessibility;
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m269613b(EgdsSearchFormInputField egdsSearchFormInputField) {
        EgdsSearchFormInputField.Action action;
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment;
        EGDSSearchFormSelectActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (egdsSearchFormInputField == null || (action = egdsSearchFormInputField.getAction()) == null || (eGDSSearchFormSelectActionFragment = action.getEGDSSearchFormSelectActionFragment()) == null || (analytics = eGDSSearchFormSelectActionFragment.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return C73824t.m232872d(searchFormClientSideAnalyticsFragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final sb3.Option m269614c(l10.EgdsSearchFormInputField r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L39
            java.util.List r1 = m269616e(r5)
            if (r1 == 0) goto L39
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()
            r3 = r2
            l10.q0$c r3 = (l10.EGDSSearchFormSelectActionFragment.Option) r3
            q10.f r3 = r3.getEGDSBasicOptionFragment()
            if (r3 == 0) goto L2d
            java.lang.Boolean r3 = r3.getSelected()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r4)
            goto L2e
        L2d:
            r3 = 0
        L2e:
            if (r3 == 0) goto Lf
            goto L32
        L31:
            r2 = r0
        L32:
            l10.q0$c r2 = (l10.EGDSSearchFormSelectActionFragment.Option) r2
            if (r2 != 0) goto L37
            goto L39
        L37:
            r0 = r2
            goto L48
        L39:
            if (r5 == 0) goto L48
            java.util.List r5 = m269616e(r5)
            if (r5 == 0) goto L48
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            r0 = r5
            l10.q0$c r0 = (l10.EGDSSearchFormSelectActionFragment.Option) r0
        L48:
            if (r0 == 0) goto L5f
            q10.f r5 = r0.getEGDSBasicOptionFragment()
            if (r5 != 0) goto L51
            goto L5f
        L51:
            sb3.t r0 = new sb3.t
            java.lang.String r1 = r5.getLabel()
            java.lang.String r5 = r5.getValue()
            r0.<init>(r1, r5)
            return r0
        L5f:
            sb3.t r5 = new sb3.t
            java.lang.String r0 = ""
            r5.<init>(r0, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yp2.C85877f.m269614c(l10.q1):sb3.t");
    }

    @NotNull
    /* renamed from: d */
    public static final List<Option> m269615d(EgdsSearchFormInputField egdsSearchFormInputField) {
        List<EGDSSearchFormSelectActionFragment.Option> listM269616e;
        if (egdsSearchFormInputField == null || (listM269616e = m269616e(egdsSearchFormInputField)) == null) {
            return C41063f.m123527n();
        }
        List<EGDSSearchFormSelectActionFragment.Option> list = listM269616e;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (EGDSSearchFormSelectActionFragment.Option option : list) {
            EGDSBasicOptionFragment eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment();
            String label = eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null;
            String str = "";
            if (label == null) {
                label = "";
            }
            EGDSBasicOptionFragment eGDSBasicOptionFragment2 = option.getEGDSBasicOptionFragment();
            String value = eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getValue() : null;
            if (value != null) {
                str = value;
            }
            arrayList.add(new Option(label, str));
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final List<EGDSSearchFormSelectActionFragment.Option> m269616e(EgdsSearchFormInputField egdsSearchFormInputField) {
        EgdsSearchFormInputField.Action action;
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment;
        if (egdsSearchFormInputField == null || (action = egdsSearchFormInputField.getAction()) == null || (eGDSSearchFormSelectActionFragment = action.getEGDSSearchFormSelectActionFragment()) == null) {
            return null;
        }
        return eGDSSearchFormSelectActionFragment.m134534d();
    }

    /* renamed from: f */
    public static final ClientSideAnalytics m269617f(EgdsSearchFormInputField egdsSearchFormInputField, String str) {
        EgdsSearchFormInputField.Action action;
        EGDSSearchFormSelectActionFragment eGDSSearchFormSelectActionFragment;
        List<EGDSSearchFormSelectActionFragment.Option> listM134534d;
        Object next;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        EGDSBasicOptionFragment.ChangeAnalytics changeAnalytics;
        if (egdsSearchFormInputField != null && (action = egdsSearchFormInputField.getAction()) != null && (eGDSSearchFormSelectActionFragment = action.getEGDSSearchFormSelectActionFragment()) != null && (listM134534d = eGDSSearchFormSelectActionFragment.m134534d()) != null) {
            Iterator<T> it = listM134534d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EGDSBasicOptionFragment eGDSBasicOptionFragment2 = ((EGDSSearchFormSelectActionFragment.Option) next).getEGDSBasicOptionFragment();
                if (Intrinsics.m123810e(eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getValue() : null, str)) {
                    break;
                }
            }
            EGDSSearchFormSelectActionFragment.Option option = (EGDSSearchFormSelectActionFragment.Option) next;
            if (option != null && (eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment()) != null && (changeAnalytics = eGDSBasicOptionFragment.getChangeAnalytics()) != null) {
                return changeAnalytics.getClientSideAnalytics();
            }
        }
        return null;
    }
}

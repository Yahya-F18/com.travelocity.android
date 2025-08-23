package ap2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import cp2.CalendarFlexDateOption;
import cp2.CalendarFlexDateState;
import ge.EgdsBasicCheckBox;
import ge.EgdsToggleButton;
import ge.EgdsToggleButtonGroup;
import h10.EGDSDatePickerFlexibilityCalendarContentFragment;
import h10.EGDSDatePickerFlexibilityDatesContentFragment;
import h10.EGDSDatePickerFlexibleMonthsFragment;
import h10.EGDSDatePickerFlexibleNightsFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import re.EgdsBasicPillFragment;
import re.IconFragment;

/* compiled from: DateSelectorStateUtils.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\b*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0010\u001a\u00020\u0000*\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a1\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "newState", "Lh10/k;", "baseContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lh10/k;)Lh10/k;", "", "Lh10/a$a;", "Lcp2/b;", "g", "(Ljava/util/List;)Lcp2/b;", "Lj10/q$b;", "Lbp2/e;", "flexibleDatesIncWeekendExtData", "", "isSingle", "h", "(Lj10/q$b;Lbp2/e;Z)Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;", "", "nightPillValue", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "Lh10/k$b;", "e", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lh10/k;)Lh10/k$b;", "Lh10/k$a;", "d", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/fields/dateselector/state/FlexibleDatesContentState;Lh10/k;)Lh10/k$a;", "flexibleDates", "", "default", "b", "(Lh10/k;Ljava/lang/Integer;)Ljava/lang/Integer;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh10/k;Ljava/util/Set;)Ljava/util/Set;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ap2.e */
/* loaded from: classes2.dex */
public final class C5050e {

    /* compiled from: DateSelectorStateUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ap2.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27439a;

        static {
            int[] iArr = new int[EnumC78664a.values().length];
            try {
                iArr[EnumC78664a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78664a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78664a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27439a = iArr;
        }
    }

    /* renamed from: a */
    public static final Set<Integer> m23900a(EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, Set<Integer> set) {
        List<EgdsToggleButtonGroup.Option> listM23873q = C5046a.m23873q(eGDSDatePickerFlexibilityDatesContentFragment);
        if (listM23873q != null) {
            set = new LinkedHashSet<>();
            int i14 = 0;
            for (Object obj : listM23873q) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                if (((EgdsToggleButtonGroup.Option) obj).getEgdsToggleButton().getSelected()) {
                    set.add(Integer.valueOf(i14));
                }
                i14 = i15;
            }
        }
        return set;
    }

    /* renamed from: b */
    public static final Integer m23901b(EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment, Integer num) {
        List<EGDSDatePickerFlexibleNightsFragment.Option> listM23875s = C5046a.m23875s(eGDSDatePickerFlexibilityDatesContentFragment);
        if (listM23875s != null) {
            int i14 = 0;
            for (Object obj : listM23875s) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                if (((EGDSDatePickerFlexibleNightsFragment.Option) obj).getEgdsBasicPillFragment().getSelected()) {
                    return Integer.valueOf(i14);
                }
                i14 = i15;
            }
        }
        return num;
    }

    @NotNull
    /* renamed from: c */
    public static final EGDSDatePickerFlexibilityDatesContentFragment m23902c(@NotNull FlexibleDatesContentState newState, @NotNull EGDSDatePickerFlexibilityDatesContentFragment baseContent) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(baseContent, "baseContent");
        return baseContent.m92949a(m23904e(newState, baseContent), m23903d(newState, baseContent));
    }

    /* renamed from: d */
    public static final EGDSDatePickerFlexibilityDatesContentFragment.MonthsSelection m23903d(FlexibleDatesContentState flexibleDatesContentState, EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment) {
        List listM123527n;
        EGDSDatePickerFlexibleMonthsFragment.ToggleOptions toggleOptions;
        EGDSDatePickerFlexibleMonthsFragment.ToggleOptions toggleOptions2;
        EgdsToggleButtonGroup egdsToggleButtonGroup;
        List<EgdsToggleButtonGroup.Option> listM88467a;
        EGDSDatePickerFlexibilityDatesContentFragment.MonthsSelection monthsSelection = eGDSDatePickerFlexibilityDatesContentFragment.getMonthsSelection();
        EGDSDatePickerFlexibleMonthsFragment eGDSDatePickerFlexibleMonthsFragment = monthsSelection != null ? monthsSelection.getEGDSDatePickerFlexibleMonthsFragment() : null;
        if (eGDSDatePickerFlexibleMonthsFragment == null || (toggleOptions2 = eGDSDatePickerFlexibleMonthsFragment.getToggleOptions()) == null || (egdsToggleButtonGroup = toggleOptions2.getEgdsToggleButtonGroup()) == null || (listM88467a = egdsToggleButtonGroup.m88467a()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EgdsToggleButtonGroup.Option> list = listM88467a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                EgdsToggleButtonGroup.Option option = (EgdsToggleButtonGroup.Option) obj;
                EgdsToggleButton egdsToggleButton = option.getEgdsToggleButton();
                Set<Integer> setM36944f = flexibleDatesContentState.m36944f();
                listM123527n.add(EgdsToggleButtonGroup.Option.m88468b(option, null, EgdsToggleButton.m88418b(egdsToggleButton, null, null, null, null, setM36944f != null ? setM36944f.contains(Integer.valueOf(i14)) : false, null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null), 1, null));
                i14 = i15;
            }
        }
        String str = (eGDSDatePickerFlexibleMonthsFragment == null || (toggleOptions = eGDSDatePickerFlexibleMonthsFragment.getToggleOptions()) == null) ? null : toggleOptions.get__typename();
        if (str == null) {
            str = "";
        }
        EGDSDatePickerFlexibleMonthsFragment.ToggleOptions toggleOptions3 = new EGDSDatePickerFlexibleMonthsFragment.ToggleOptions(str, new EgdsToggleButtonGroup(listM123527n));
        EGDSDatePickerFlexibilityDatesContentFragment.MonthsSelection monthsSelection2 = eGDSDatePickerFlexibilityDatesContentFragment.getMonthsSelection();
        String str2 = monthsSelection2 != null ? monthsSelection2.get__typename() : null;
        if (str2 == null) {
            str2 = "";
        }
        String heading = eGDSDatePickerFlexibleMonthsFragment != null ? eGDSDatePickerFlexibleMonthsFragment.getHeading() : null;
        String subHeading = eGDSDatePickerFlexibleMonthsFragment != null ? eGDSDatePickerFlexibleMonthsFragment.getSubHeading() : null;
        return new EGDSDatePickerFlexibilityDatesContentFragment.MonthsSelection(str2, new EGDSDatePickerFlexibleMonthsFragment(heading, subHeading != null ? subHeading : "", toggleOptions3));
    }

    /* renamed from: e */
    public static final EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection m23904e(FlexibleDatesContentState flexibleDatesContentState, EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment) {
        List listM123527n;
        kl0 kl0Var;
        EgdsBasicCheckBox.CheckboxLabel checkboxLabel;
        EGDSDatePickerFlexibleNightsFragment.IncludeWeekend includeWeekend;
        EGDSDatePickerFlexibleNightsFragment.IncludeWeekend includeWeekend2;
        List<EGDSDatePickerFlexibleNightsFragment.Option> listM92973c;
        Integer selectedNight = flexibleDatesContentState.getSelectedNight();
        int iIntValue = selectedNight != null ? selectedNight.intValue() : 0;
        EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection nightsSelection = eGDSDatePickerFlexibilityDatesContentFragment.getNightsSelection();
        EGDSDatePickerFlexibleNightsFragment eGDSDatePickerFlexibleNightsFragment = nightsSelection != null ? nightsSelection.getEGDSDatePickerFlexibleNightsFragment() : null;
        if (eGDSDatePickerFlexibleNightsFragment == null || (listM92973c = eGDSDatePickerFlexibleNightsFragment.m92973c()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EGDSDatePickerFlexibleNightsFragment.Option> list = listM92973c;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                EGDSDatePickerFlexibleNightsFragment.Option option = (EGDSDatePickerFlexibleNightsFragment.Option) obj;
                listM123527n.add(EGDSDatePickerFlexibleNightsFragment.Option.m92976b(option, null, EgdsBasicPillFragment.m200767b(option.getEgdsBasicPillFragment(), null, null, false, null, null, null, null, null, null, i14 == iIntValue, null, null, 3583, null), 1, null));
                i14 = i15;
            }
        }
        EgdsBasicCheckBox egdsBasicCheckBox = (eGDSDatePickerFlexibleNightsFragment == null || (includeWeekend2 = eGDSDatePickerFlexibleNightsFragment.getIncludeWeekend()) == null) ? null : includeWeekend2.getEgdsBasicCheckBox();
        String str = (eGDSDatePickerFlexibleNightsFragment == null || (includeWeekend = eGDSDatePickerFlexibleNightsFragment.getIncludeWeekend()) == null) ? null : includeWeekend.get__typename();
        if (str == null) {
            str = "";
        }
        String name = egdsBasicCheckBox != null ? egdsBasicCheckBox.getName() : null;
        boolean checkboxRequired = egdsBasicCheckBox != null ? egdsBasicCheckBox.getCheckboxRequired() : false;
        String description = egdsBasicCheckBox != null ? egdsBasicCheckBox.getDescription() : null;
        String egdsElementId = egdsBasicCheckBox != null ? egdsBasicCheckBox.getEgdsElementId() : null;
        EgdsBasicCheckBox.CheckedAnalytics checkedAnalytics = egdsBasicCheckBox != null ? egdsBasicCheckBox.getCheckedAnalytics() : null;
        boolean enabled = egdsBasicCheckBox != null ? egdsBasicCheckBox.getEnabled() : true;
        String errorMessage = egdsBasicCheckBox != null ? egdsBasicCheckBox.getErrorMessage() : null;
        String text = (egdsBasicCheckBox == null || (checkboxLabel = egdsBasicCheckBox.getCheckboxLabel()) == null) ? null : checkboxLabel.getText();
        if (text == null) {
            text = "";
        }
        EgdsBasicCheckBox.CheckboxLabel checkboxLabel2 = new EgdsBasicCheckBox.CheckboxLabel(text);
        int i16 = a.f27439a[flexibleDatesContentState.getMustIncludeWeekendState().ordinal()];
        if (i16 == 1) {
            kl0Var = kl0.f194392g;
        } else if (i16 == 2) {
            kl0Var = kl0.f194394i;
        } else {
            if (i16 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            kl0Var = kl0.f194393h;
        }
        EGDSDatePickerFlexibleNightsFragment.IncludeWeekend includeWeekend3 = new EGDSDatePickerFlexibleNightsFragment.IncludeWeekend(str, new EgdsBasicCheckBox(name, checkboxLabel2, egdsElementId, description, kl0Var, enabled, errorMessage, egdsBasicCheckBox != null ? egdsBasicCheckBox.getValue() : null, checkboxRequired, checkedAnalytics, egdsBasicCheckBox != null ? egdsBasicCheckBox.getUncheckedAnalytics() : null));
        EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection nightsSelection2 = eGDSDatePickerFlexibilityDatesContentFragment.getNightsSelection();
        String str2 = nightsSelection2 != null ? nightsSelection2.get__typename() : null;
        return new EGDSDatePickerFlexibilityDatesContentFragment.NightsSelection(str2 != null ? str2 : "", new EGDSDatePickerFlexibleNightsFragment(eGDSDatePickerFlexibleNightsFragment != null ? eGDSDatePickerFlexibleNightsFragment.getHeading() : null, includeWeekend3, listM123527n));
    }

    /* renamed from: f */
    public static final boolean m23905f(@NotNull String nightPillValue) {
        Intrinsics.checkNotNullParameter(nightPillValue, "nightPillValue");
        return StringsKt.m130301U(nightPillValue, "WEEK", false, 2, null) || StringsKt.m130301U(nightPillValue, "MONTH", false, 2, null) || new Regex("6_DAY.+7_DAY").m130249b(nightPillValue);
    }

    @NotNull
    /* renamed from: g */
    public static final CalendarFlexDateState m23906g(List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list) {
        IconFragment iconFragment;
        if (list == null) {
            return new CalendarFlexDateState(0, null, 3, null);
        }
        int iM23880x = C5046a.m23880x(list);
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            EgdsBasicPillFragment egdsBasicPillFragment = ((EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption) it.next()).getEgdsBasicPillFragment();
            String primary = egdsBasicPillFragment.getPrimary();
            if (primary == null) {
                primary = "";
            }
            EgdsBasicPillFragment.Icon icon = egdsBasicPillFragment.getIcon();
            arrayList.add(new CalendarFlexDateOption(primary, (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken()));
        }
        return new CalendarFlexDateState(iM23880x, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState m23907h(@org.jetbrains.annotations.NotNull j10.EGDSOpenDatePickerActionFragment.DatePicker r10, @org.jetbrains.annotations.NotNull bp2.FlexibleDatesIncludeWeekendExtData r11, boolean r12) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "flexibleDatesIncWeekendExtData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState r1 = new com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState
            w1.a r5 = r11.getLastIncludeWeekendState()
            java.lang.Boolean r6 = r11.getIncludeWeekendEnabled()
            boolean r7 = r11.getIsIncludeWeekendForciblyPrevSelection()
            r8 = 7
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r12 == 0) goto L23
            goto L29
        L23:
            h10.k r10 = ap2.C5046a.m23868l(r10)
            if (r10 != 0) goto L2a
        L29:
            return r1
        L2a:
            ge.u r12 = ap2.C5046a.m23876t(r10)
            java.lang.Integer r0 = r1.getSelectedNight()
            java.lang.Integer r2 = m23901b(r10, r0)
            if (r2 == 0) goto L58
            int r0 = r2.intValue()
            java.util.List r3 = ap2.C5046a.m23875s(r10)
            if (r3 == 0) goto L55
            java.lang.Object r0 = r3.get(r0)
            h10.r$b r0 = (h10.EGDSDatePickerFlexibleNightsFragment.Option) r0
            if (r0 == 0) goto L55
            re.hs r0 = r0.getEgdsBasicPillFragment()
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getValue()
            goto L56
        L55:
            r0 = 0
        L56:
            if (r0 != 0) goto L5a
        L58:
            java.lang.String r0 = ""
        L5a:
            r3 = 0
            r4 = 1
            if (r12 == 0) goto L6e
            md0.kl0 r5 = r12.getState()
            md0.kl0 r6 = md0.kl0.f194392g
            if (r5 != r6) goto L68
            r5 = r4
            goto L69
        L68:
            r5 = r3
        L69:
            w1.a r5 = p689w1.C78665b.m247018a(r5)
            goto L72
        L6e:
            w1.a r5 = r1.getMustIncludeWeekendState()
        L72:
            java.lang.Boolean r11 = r11.getIncludeWeekendEnabled()
            if (r11 != 0) goto L87
            if (r12 == 0) goto L81
            boolean r11 = r12.getEnabled()
            if (r11 != r4) goto L81
            r3 = r4
        L81:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r3)
        L85:
            r6 = r11
            goto L8c
        L87:
            java.lang.Boolean r11 = r1.getIncludeWeekendEnabled()
            goto L85
        L8c:
            boolean r7 = m23905f(r0)
            java.util.Set r11 = r1.m36944f()
            java.util.Set r4 = m23900a(r10, r11)
            r8 = 8
            r9 = 0
            r3 = r5
            r5 = 0
            com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState r10 = com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState.m36939b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ap2.C5050e.m23907h(j10.q$b, bp2.e, boolean):com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState");
    }
}

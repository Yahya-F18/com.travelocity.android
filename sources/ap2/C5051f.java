package ap2;

import bp2.DatePickerPricingInsightsData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cp2.DateSelectorFeatures;
import cp2.LegalTextState;
import ge.EgdsBasicCheckBox;
import ge.EgdsToggleButton;
import ge.EgdsToggleButtonGroup;
import h10.EGDSDatePickerFlexibilityCalendarContentFragment;
import h10.EGDSDatePickerFlexibilityDatesContentFragment;
import h10.EGDSDatePickerFlexibleNightsFragment;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import kotlin.C73824t;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import q10.SearchFormClientSideAnalyticsFragment;
import re.EgdsBasicPillFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: DateSelectorTracker.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u001aJ\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u0013¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u001aJ\u000f\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00105R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00106¨\u00067"}, m122960d2 = {"Lap2/f;", "", "Lj10/q$b;", "datePicker", "Lcp2/d;", "features", "Ltz2/v;", "tracking", "<init>", "(Lj10/q$b;Lcp2/d;Ltz2/v;)V", "Lbp2/b;", "pricingInsightsData", "", "n", "(Lbp2/b;)V", "Lke/l;", "clientSideAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;)V", "", "show", "Lcp2/h;", "legalTextState", PhoneLaunchActivity.TAG, "(ZLcp2/h;)V", "m", "()V", "k", "d", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "h", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw1/a;", "state", "g", "(Lw1/a;)V", "selectedNight", "j", "(Ljava/lang/Integer;)V", "monthIndex", "isSelected", "i", "(IZ)V", "Lq10/u1;", "analytics", "b", "(Lq10/u1;)V", "l", "e", "Lj10/q$b;", "Lcp2/d;", "Ltz2/v;", "Lbp2/b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap2.f */
/* loaded from: classes2.dex */
public final class C5051f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGDSOpenDatePickerActionFragment.DatePicker datePicker;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DateSelectorFeatures features;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public DatePickerPricingInsightsData pricingInsightsData;

    public C5051f(@NotNull EGDSOpenDatePickerActionFragment.DatePicker datePicker, @NotNull DateSelectorFeatures features, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.datePicker = datePicker;
        this.features = features;
        this.tracking = tracking;
        this.pricingInsightsData = new DatePickerPricingInsightsData(null, null, 3, null);
    }

    /* renamed from: a */
    public final void m23908a(ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(this.tracking, clientSideAnalytics);
    }

    /* renamed from: b */
    public final void m23909b(SearchFormClientSideAnalyticsFragment analytics) {
        m23908a(analytics != null ? C73824t.m232872d(analytics) : null);
    }

    /* renamed from: c */
    public final void m23910c() {
        EGDSDateRangePickerFragment.ClearDatesButtonAnalytics clearDatesButtonAnalytics;
        EGDSSingleDatePickerFragment.ClearDatesButtonAnalytics clearDatesButtonAnalytics2;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment = null;
        if (this.features.getIsSingle()) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = this.datePicker.getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment != null && (clearDatesButtonAnalytics2 = eGDSSingleDatePickerFragment.getClearDatesButtonAnalytics()) != null) {
                searchFormClientSideAnalyticsFragment = clearDatesButtonAnalytics2.getSearchFormClientSideAnalyticsFragment();
            }
        } else {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = this.datePicker.getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment != null && (clearDatesButtonAnalytics = eGDSDateRangePickerFragment.getClearDatesButtonAnalytics()) != null) {
                searchFormClientSideAnalyticsFragment = clearDatesButtonAnalytics.getSearchFormClientSideAnalyticsFragment();
            }
        }
        m23909b(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: d */
    public final void m23911d() {
        m23912e();
    }

    /* renamed from: e */
    public final void m23912e() {
        EGDSDateRangePickerFragment.EndDateButtonAnalytics endDateButtonAnalytics;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = this.datePicker.getEGDSDateRangePickerFragment();
        m23909b((eGDSDateRangePickerFragment == null || (endDateButtonAnalytics = eGDSDateRangePickerFragment.getEndDateButtonAnalytics()) == null) ? null : endDateButtonAnalytics.getSearchFormClientSideAnalyticsFragment());
    }

    /* renamed from: f */
    public final void m23913f(boolean show, @NotNull LegalTextState legalTextState) {
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        m23908a(show ? legalTextState.getOpenAnalytics() : legalTextState.getCloseAnalytics());
    }

    /* renamed from: g */
    public final void m23914g(@NotNull EnumC78664a state) {
        EgdsBasicCheckBox.UncheckedAnalytics uncheckedAnalytics;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        EgdsBasicCheckBox.CheckedAnalytics checkedAnalytics;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics2;
        Intrinsics.checkNotNullParameter(state, "state");
        EgdsBasicCheckBox egdsBasicCheckBoxM23876t = C5046a.m23876t(C5046a.m23868l(this.datePicker));
        ClientSideAnalytics clientSideAnalytics = null;
        ClientSideAnalytics clientSideAnalytics2 = (egdsBasicCheckBoxM23876t == null || (checkedAnalytics = egdsBasicCheckBoxM23876t.getCheckedAnalytics()) == null || (clientSideIncludeURLsAnalytics2 = checkedAnalytics.getClientSideIncludeURLsAnalytics()) == null) ? null : clientSideIncludeURLsAnalytics2.getClientSideAnalytics();
        if (egdsBasicCheckBoxM23876t != null && (uncheckedAnalytics = egdsBasicCheckBoxM23876t.getUncheckedAnalytics()) != null && (clientSideIncludeURLsAnalytics = uncheckedAnalytics.getClientSideIncludeURLsAnalytics()) != null) {
            clientSideAnalytics = clientSideIncludeURLsAnalytics.getClientSideAnalytics();
        }
        if (state != EnumC78664a.On) {
            clientSideAnalytics2 = clientSideAnalytics;
        }
        m23908a(clientSideAnalytics2);
    }

    /* renamed from: h */
    public final void m23915h(int index) {
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> listM92912a;
        EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption flexibleDateOption;
        EgdsBasicPillFragment egdsBasicPillFragment;
        EgdsBasicPillFragment.SelectAnalytics selectAnalytics;
        EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragmentM23864h = C5046a.m23864h(this.datePicker);
        m23908a(C73824t.m232873e((eGDSDatePickerFlexibilityCalendarContentFragmentM23864h == null || (listM92912a = eGDSDatePickerFlexibilityCalendarContentFragmentM23864h.m92912a()) == null || (flexibleDateOption = listM92912a.get(index)) == null || (egdsBasicPillFragment = flexibleDateOption.getEgdsBasicPillFragment()) == null || (selectAnalytics = egdsBasicPillFragment.getSelectAnalytics()) == null) ? null : selectAnalytics.getOnClientSideAnalytics()));
    }

    /* renamed from: i */
    public final void m23916i(int monthIndex, boolean isSelected) {
        List<EgdsToggleButtonGroup.Option> listM23873q;
        EgdsToggleButtonGroup.Option option;
        EgdsToggleButton egdsToggleButton;
        EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragmentM23868l = C5046a.m23868l(this.datePicker);
        if (eGDSDatePickerFlexibilityDatesContentFragmentM23868l == null || (listM23873q = C5046a.m23873q(eGDSDatePickerFlexibilityDatesContentFragmentM23868l)) == null || (option = (EgdsToggleButtonGroup.Option) CollectionsKt.m123365x0(listM23873q, monthIndex)) == null || (egdsToggleButton = option.getEgdsToggleButton()) == null) {
            return;
        }
        EgdsToggleButton.SelectedAnalytics selectedAnalytics = egdsToggleButton.getSelectedAnalytics();
        ClientSideAnalytics clientSideAnalytics = selectedAnalytics != null ? selectedAnalytics.getClientSideAnalytics() : null;
        EgdsToggleButton.UnselectedAnalytics unselectedAnalytics = egdsToggleButton.getUnselectedAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = unselectedAnalytics != null ? unselectedAnalytics.getClientSideAnalytics() : null;
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (!isSelected) {
            clientSideAnalytics = clientSideAnalytics2;
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
    }

    /* renamed from: j */
    public final void m23917j(Integer selectedNight) {
        List<EGDSDatePickerFlexibleNightsFragment.Option> listM23875s;
        EGDSDatePickerFlexibleNightsFragment.Option option;
        EgdsBasicPillFragment egdsBasicPillFragment;
        EgdsBasicPillFragment.SelectAnalytics selectAnalytics;
        if (selectedNight != null) {
            EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragmentM23868l = C5046a.m23868l(this.datePicker);
            m23908a(C73824t.m232873e((eGDSDatePickerFlexibilityDatesContentFragmentM23868l == null || (listM23875s = C5046a.m23875s(eGDSDatePickerFlexibilityDatesContentFragmentM23868l)) == null || (option = (EGDSDatePickerFlexibleNightsFragment.Option) CollectionsKt.m123365x0(listM23875s, selectedNight.intValue())) == null || (egdsBasicPillFragment = option.getEgdsBasicPillFragment()) == null || (selectAnalytics = egdsBasicPillFragment.getSelectAnalytics()) == null) ? null : selectAnalytics.getOnClientSideAnalytics()));
        }
    }

    /* renamed from: k */
    public final void m23918k() {
        m23919l();
    }

    /* renamed from: l */
    public final void m23919l() {
        EGDSDateRangePickerFragment.StartDateButtonAnalytics startDateButtonAnalytics;
        EGDSSingleDatePickerFragment.StartDateButtonAnalytics startDateButtonAnalytics2;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment = null;
        if (this.features.getIsSingle()) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = this.datePicker.getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment != null && (startDateButtonAnalytics2 = eGDSSingleDatePickerFragment.getStartDateButtonAnalytics()) != null) {
                searchFormClientSideAnalyticsFragment = startDateButtonAnalytics2.getSearchFormClientSideAnalyticsFragment();
            }
        } else {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = this.datePicker.getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment != null && (startDateButtonAnalytics = eGDSDateRangePickerFragment.getStartDateButtonAnalytics()) != null) {
                searchFormClientSideAnalyticsFragment = startDateButtonAnalytics.getSearchFormClientSideAnalyticsFragment();
            }
        }
        m23909b(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: m */
    public final void m23920m() {
        EGDSDateRangePickerFragment.SubmitButtonAnalytics submitButtonAnalytics;
        EGDSSingleDatePickerFragment.SubmitButtonAnalytics submitButtonAnalytics2;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment = null;
        if (this.features.getIsSingle()) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = this.datePicker.getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment != null && (submitButtonAnalytics2 = eGDSSingleDatePickerFragment.getSubmitButtonAnalytics()) != null) {
                searchFormClientSideAnalyticsFragment = submitButtonAnalytics2.getSearchFormClientSideAnalyticsFragment();
            }
        } else {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = this.datePicker.getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment != null && (submitButtonAnalytics = eGDSDateRangePickerFragment.getSubmitButtonAnalytics()) != null) {
                searchFormClientSideAnalyticsFragment = submitButtonAnalytics.getSearchFormClientSideAnalyticsFragment();
            }
        }
        m23909b(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: n */
    public final void m23921n(@NotNull DatePickerPricingInsightsData pricingInsightsData) {
        Intrinsics.checkNotNullParameter(pricingInsightsData, "pricingInsightsData");
        this.pricingInsightsData = pricingInsightsData;
    }
}

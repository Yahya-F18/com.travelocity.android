package gq2;

import ap2.C5046a;
import ap2.C5053h;
import ap2.C5056k;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SearchDetail;
import cp2.LegalTextState;
import hq2.EnumC32725d;
import hq2.LodgingDateSelectorState;
import hq2.LodgingErrorMessageData;
import hq2.LodgingLocationState;
import hq2.LodgingPlaybackState;
import hq2.LodgingSearchFormUIState;
import hq2.LodgingTravelerSelectorState;
import hq2.LodgingValidationData;
import hq2.ValuePropsState;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Iterator;
import kotlin.C73824t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp2.C41533v1;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchPlaybackFragment;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelersFragment;
import q10.EgdsSearchFormTravelersField;
import vp2.C78195b;
import yp2.C85872a;
import yp2.C85879h;
import yp2.C85881j;
import z10.EGDSSearchFormMoreInfoTriggerFragment;
import z10.EGUisMicroMessageFragment;
import z10.LodgingSearchFormFragment;
import z10.SearchFormAdaptExSuccessEventFragment;
import z10.SearchFormMessagingFragment;

/* compiled from: LodgingSearchFormMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u0004\u0018\u00010&2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00104¨\u00065"}, m122960d2 = {"Lgq2/e;", "", "Lap2/k;", "priceInsightsManager", "<init>", "(Lap2/k;)V", "Lz10/q;", "formFragment", "Lhq2/h;", "h", "(Lz10/q;)Lhq2/h;", "Lhq2/a;", "e", "(Lz10/q;)Lhq2/a;", "Lhq2/t;", "j", "(Lz10/q;)Lhq2/t;", "Ll10/j;", "g", "(Lz10/q;)Ll10/j;", "Lhq2/i;", "i", "(Lz10/q;)Lhq2/i;", "Lhq2/p;", "state", "Lhq2/u;", "k", "(Lhq2/p;)Lhq2/u;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", "Lj10/q$b;", "oldDatePickerField", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Lj10/q$b;)Lj10/q$b;", "Lq10/i;", "oldBasicTravelerSelector", "b", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Lq10/i;)Lq10/i;", "Lq10/s;", "oldRoomsTravelerSelector", "d", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Lq10/s;)Lq10/s;", "Lhq2/d;", "error", "Lhq2/c;", PhoneLaunchActivity.TAG, "(Lhq2/d;Lhq2/p;)Lhq2/c;", "", "usePlayBack", "Lhq2/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz10/q;Z)Lhq2/w;", "Lap2/k;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.e */
/* loaded from: classes2.dex */
public final class C30577e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C5056k priceInsightsManager;

    public C30577e(@NotNull C5056k priceInsightsManager) {
        Intrinsics.checkNotNullParameter(priceInsightsManager, "priceInsightsManager");
        this.priceInsightsManager = priceInsightsManager;
    }

    @NotNull
    /* renamed from: a */
    public final ValuePropsState m91267a(@NotNull LodgingSearchFormFragment formFragment, boolean usePlayBack) {
        SearchFormMessagingFragment searchFormMessagingFragment;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        if (usePlayBack) {
            return new ValuePropsState(null, null, 3, null);
        }
        LodgingSearchFormFragment.ValuePropMessage valuePropMessage = formFragment.getValuePropMessage();
        if (valuePropMessage == null || (searchFormMessagingFragment = valuePropMessage.getSearchFormMessagingFragment()) == null) {
            return new ValuePropsState(null, null, 3, null);
        }
        SearchFormMessagingFragment.MoreInfoTrigger moreInfoTrigger = searchFormMessagingFragment.getMoreInfoTrigger();
        EGDSSearchFormMoreInfoTriggerFragment eGDSSearchFormMoreInfoTriggerFragment = moreInfoTrigger != null ? moreInfoTrigger.getEGDSSearchFormMoreInfoTriggerFragment() : null;
        if (eGDSSearchFormMoreInfoTriggerFragment == null) {
            return new ValuePropsState(searchFormMessagingFragment, null, 2, null);
        }
        String text = eGDSSearchFormMoreInfoTriggerFragment.getText();
        String text2 = eGDSSearchFormMoreInfoTriggerFragment.getTriggerAction().getText();
        EGDSSearchFormMoreInfoTriggerFragment.Analytics analytics = eGDSSearchFormMoreInfoTriggerFragment.getTriggerAction().getAnalytics();
        return new ValuePropsState(searchFormMessagingFragment, new LegalTextState(false, false, text, text2, analytics != null ? analytics.getClientSideAnalytics() : null, eGDSSearchFormMoreInfoTriggerFragment.getTriggerAction().getSheet().getEGDSSearchFormMoreInfoTriggerSheetFragment().getCloseAnalytics().getClientSideAnalytics(), eGDSSearchFormMoreInfoTriggerFragment.getTriggerAction().getSheet().getEGDSSearchFormMoreInfoTriggerSheetFragment().getCloseAccessibility(), 3, null));
    }

    /* renamed from: b */
    public final EGDSBasicTravelerSelectorFragment m91268b(@NotNull SearchDetail searchDetail, EGDSBasicTravelerSelectorFragment oldBasicTravelerSelector) {
        EGDSBasicTravelerSelectorFragment.Travelers travelers;
        EGDSTravelersFragment eGDSTravelersFragment;
        Intrinsics.checkNotNullParameter(searchDetail, "searchDetail");
        if (oldBasicTravelerSelector == null || (travelers = oldBasicTravelerSelector.getTravelers()) == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null) {
            return null;
        }
        return EGDSBasicTravelerSelectorFragment.m192685b(oldBasicTravelerSelector, null, null, null, null, C41533v1.m130902j(eGDSTravelersFragment, searchDetail), null, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null);
    }

    /* renamed from: c */
    public final EGDSOpenDatePickerActionFragment.DatePicker m91269c(@NotNull SearchDetail searchDetail, EGDSOpenDatePickerActionFragment.DatePicker oldDatePickerField) {
        Intrinsics.checkNotNullParameter(searchDetail, "searchDetail");
        if (oldDatePickerField == null) {
            return null;
        }
        LocalDateTime localDateTimeM23929b = C5053h.m23929b(searchDetail.getStartDate());
        LocalDate localDate = localDateTimeM23929b != null ? localDateTimeM23929b.toLocalDate() : null;
        LocalDateTime localDateTimeM23929b2 = C5053h.m23929b(searchDetail.getEndDate());
        return C5046a.m23847C(localDate, localDateTimeM23929b2 != null ? localDateTimeM23929b2.toLocalDate() : null, oldDatePickerField, null, 8, null);
    }

    /* renamed from: d */
    public final EGDSRoomsTravelerSelectorFragment m91270d(@NotNull SearchDetail searchDetail, EGDSRoomsTravelerSelectorFragment oldRoomsTravelerSelector) {
        Intrinsics.checkNotNullParameter(searchDetail, "searchDetail");
        if (oldRoomsTravelerSelector == null) {
            return null;
        }
        return EGDSRoomsTravelerSelectorFragment.m192841b(oldRoomsTravelerSelector, null, null, null, null, null, null, C41533v1.m130901i(oldRoomsTravelerSelector, searchDetail), null, 191, null);
    }

    @NotNull
    /* renamed from: e */
    public final LodgingDateSelectorState m91271e(@NotNull LodgingSearchFormFragment formFragment) {
        EGUisMicroMessageFragment eGUisMicroMessageFragment;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;
        SearchFormAdaptExSuccessEventFragment searchFormAdaptExSuccessEventFragment;
        SearchFormAdaptExSuccessEventFragment.DatePrefill datePrefill;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m271378c().iterator();
        while (true) {
            eGUisMicroMessageFragment = null;
            if (!it.hasNext()) {
                egdsSearchFormDatePickerField = null;
                break;
            }
            EgdsSearchFormDatePickerField egdsSearchFormDatePickerField2 = ((LodgingSearchFormFragment.Element) it.next()).getEGDSSearchFormElementFragment().getEgdsSearchFormDatePickerField();
            if (egdsSearchFormDatePickerField2 != null) {
                egdsSearchFormDatePickerField = egdsSearchFormDatePickerField2;
                break;
            }
        }
        LodgingSearchFormFragment.AdaptExSuccessEvent adaptExSuccessEvent = formFragment.getAdaptExSuccessEvent();
        if (adaptExSuccessEvent != null && (searchFormAdaptExSuccessEventFragment = adaptExSuccessEvent.getSearchFormAdaptExSuccessEventFragment()) != null && (datePrefill = searchFormAdaptExSuccessEventFragment.getDatePrefill()) != null) {
            eGUisMicroMessageFragment = datePrefill.getEGUisMicroMessageFragment();
        }
        return new LodgingDateSelectorState(egdsSearchFormDatePickerField, null, false, false, false, null, false, this.priceInsightsManager.m23940f().getValue(), eGUisMicroMessageFragment, null, null, null, C73824t.m232869a(formFragment), 3710, null);
    }

    @NotNull
    /* renamed from: f */
    public final LodgingErrorMessageData m91272f(EnumC32725d error, @NotNull LodgingSearchFormUIState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new LodgingErrorMessageData(state.getLocation().getLocationField(), state.getDateSelector().getDatePickerField(), state.getSoftPackages(), error);
    }

    /* renamed from: g */
    public final EGDSErrorSummaryFragment m91273g(@NotNull LodgingSearchFormFragment formFragment) {
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        LodgingSearchFormFragment.ErrorSummary errorSummary = formFragment.getErrorSummary();
        if (errorSummary != null) {
            return errorSummary.getEGDSErrorSummaryFragment();
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public final LodgingLocationState m91274h(@NotNull LodgingSearchFormFragment formFragment) {
        EgdsSearchFormLocationField egdsSearchFormLocationField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m271378c().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormLocationField = null;
                break;
            }
            egdsSearchFormLocationField = ((LodgingSearchFormFragment.Element) it.next()).getEGDSSearchFormElementFragment().getEgdsSearchFormLocationField();
            if (egdsSearchFormLocationField != null) {
                break;
            }
        }
        EgdsSearchFormLocationField egdsSearchFormLocationField2 = egdsSearchFormLocationField;
        return new LodgingLocationState(egdsSearchFormLocationField2, false, null, C85872a.m269601i(egdsSearchFormLocationField2), null, 22, null);
    }

    @NotNull
    /* renamed from: i */
    public final LodgingPlaybackState m91275i(@NotNull LodgingSearchFormFragment formFragment) {
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        LodgingSearchFormFragment.Playback playback = formFragment.getPlayback();
        EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment = playback != null ? playback.getEGDSSearchPlaybackFragment() : null;
        LodgingSearchFormFragment.Playback playback2 = formFragment.getPlayback();
        return new LodgingPlaybackState(playback2 != null ? playback2.getEGDSSearchPlaybackFragment() : null, eGDSSearchPlaybackFragment != null ? C78195b.m245605a(eGDSSearchPlaybackFragment) : null, false, 4, null);
    }

    @NotNull
    /* renamed from: j */
    public final LodgingTravelerSelectorState m91276j(@NotNull LodgingSearchFormFragment formFragment) {
        EgdsSearchFormTravelersField egdsSearchFormTravelersField;
        Intrinsics.checkNotNullParameter(formFragment, "formFragment");
        Iterator<T> it = formFragment.m271378c().iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsSearchFormTravelersField = null;
                break;
            }
            EgdsSearchFormTravelersField egdsSearchFormTravelersField2 = ((LodgingSearchFormFragment.Element) it.next()).getEGDSSearchFormElementFragment().getEgdsSearchFormTravelersField();
            if (egdsSearchFormTravelersField2 != null) {
                egdsSearchFormTravelersField = egdsSearchFormTravelersField2;
                break;
            }
        }
        return new LodgingTravelerSelectorState(egdsSearchFormTravelersField != null ? EgdsSearchFormTravelersField.m192729b(egdsSearchFormTravelersField, null, null, null, null, null, null, null, null, null, false, null, null, C85879h.m269658g(egdsSearchFormTravelersField), 4095, null) : null, false, null, 6, null);
    }

    @NotNull
    /* renamed from: k */
    public final LodgingValidationData m91277k(@NotNull LodgingSearchFormUIState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new LodgingValidationData(state.getLocation(), state.getDateSelector().getDatePickerField(), state.getDateSelector().getFlexibleDatesMode(), state.getTravelerSelector().getTravelerSelectorField(), C85881j.m269686h(state.getSoftPackages()) ? state.getSoftPackages() : null);
    }
}

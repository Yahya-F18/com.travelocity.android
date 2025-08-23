package hq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingFocusTriggerRequester;
import iq2.EnumC35392w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormUIState.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b1\b\u0081\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"Jª\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010-\u001a\u0004\b?\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b@\u0010FR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bB\u0010G\u001a\u0004\b4\u0010HR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b2\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b>\u0010NR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b.\u0010O\u001a\u0004\bL\u0010PR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b5\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bR\u0010T\u001a\u0004\bU\u0010VR\u0011\u0010W\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\bD\u0010\"¨\u0006X"}, m122960d2 = {"Lhq2/p;", "", "", "shouldLoadForm", "Liq2/w;", "screenMode", "showError", "", "errorMessage", "Ll10/j;", "errorSummary", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;", "focusTriggerRequester", "isLoading", "Lhq2/i;", "playback", "Lhq2/h;", "location", "Lhq2/a;", "dateSelector", "Lhq2/t;", "travelerSelector", "Lhq2/f;", "formInput", "Ll10/c0;", "searchButton", "Lhq2/v;", "softPackages", "Lhq2/w;", "valuePropsState", "<init>", "(ZLiq2/w;ZLjava/lang/String;Ll10/j;Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;ZLhq2/i;Lhq2/h;Lhq2/a;Lhq2/t;Lhq2/f;Ll10/c0;Lhq2/v;Lhq2/w;)V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "s", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLiq2/w;ZLjava/lang/String;Ll10/j;Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;ZLhq2/i;Lhq2/h;Lhq2/a;Lhq2/t;Lhq2/f;Ll10/c0;Lhq2/v;Lhq2/w;)Lhq2/p;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "m", "()Z", "b", "Liq2/w;", "k", "()Liq2/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "n", "d", "Ljava/lang/String;", "e", "Ll10/j;", "()Ll10/j;", PhoneLaunchActivity.TAG, "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;", "()Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingFocusTriggerRequester;", "g", "r", "h", "Lhq2/i;", "j", "()Lhq2/i;", "i", "Lhq2/h;", "()Lhq2/h;", "Lhq2/a;", "()Lhq2/a;", "Lhq2/t;", "p", "()Lhq2/t;", "l", "Lhq2/f;", "()Lhq2/f;", "Ll10/c0;", "()Ll10/c0;", "Lhq2/v;", "o", "()Lhq2/v;", "Lhq2/w;", "q", "()Lhq2/w;", "lodgingSRPParams", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.p, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingSearchFormUIState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean shouldLoadForm;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC35392w screenMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showError;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EGDSErrorSummaryFragment errorSummary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingFocusTriggerRequester focusTriggerRequester;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isLoading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingPlaybackState playback;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingLocationState location;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingDateSelectorState dateSelector;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingTravelerSelectorState travelerSelector;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingInputFormParams formInput;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final EGDSSearchFormButtonFragment searchButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final SoftPackagesState softPackages;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final ValuePropsState valuePropsState;

    public LodgingSearchFormUIState() {
        this(false, null, false, null, null, null, false, null, null, null, null, null, null, null, null, 32767, null);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingSearchFormUIState m97024a(boolean shouldLoadForm, @NotNull EnumC35392w screenMode, boolean showError, @NotNull String errorMessage, EGDSErrorSummaryFragment errorSummary, @NotNull LodgingFocusTriggerRequester focusTriggerRequester, boolean isLoading, @NotNull LodgingPlaybackState playback, @NotNull LodgingLocationState location, @NotNull LodgingDateSelectorState dateSelector, @NotNull LodgingTravelerSelectorState travelerSelector, @NotNull LodgingInputFormParams formInput, EGDSSearchFormButtonFragment searchButton, @NotNull SoftPackagesState softPackages, @NotNull ValuePropsState valuePropsState) {
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(focusTriggerRequester, "focusTriggerRequester");
        Intrinsics.checkNotNullParameter(playback, "playback");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(formInput, "formInput");
        Intrinsics.checkNotNullParameter(softPackages, "softPackages");
        Intrinsics.checkNotNullParameter(valuePropsState, "valuePropsState");
        return new LodgingSearchFormUIState(shouldLoadForm, screenMode, showError, errorMessage, errorSummary, focusTriggerRequester, isLoading, playback, location, dateSelector, travelerSelector, formInput, searchButton, softPackages, valuePropsState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final LodgingDateSelectorState getDateSelector() {
        return this.dateSelector;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSErrorSummaryFragment getErrorSummary() {
        return this.errorSummary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingSearchFormUIState)) {
            return false;
        }
        LodgingSearchFormUIState lodgingSearchFormUIState = (LodgingSearchFormUIState) other;
        return this.shouldLoadForm == lodgingSearchFormUIState.shouldLoadForm && this.screenMode == lodgingSearchFormUIState.screenMode && this.showError == lodgingSearchFormUIState.showError && Intrinsics.m123810e(this.errorMessage, lodgingSearchFormUIState.errorMessage) && Intrinsics.m123810e(this.errorSummary, lodgingSearchFormUIState.errorSummary) && Intrinsics.m123810e(this.focusTriggerRequester, lodgingSearchFormUIState.focusTriggerRequester) && this.isLoading == lodgingSearchFormUIState.isLoading && Intrinsics.m123810e(this.playback, lodgingSearchFormUIState.playback) && Intrinsics.m123810e(this.location, lodgingSearchFormUIState.location) && Intrinsics.m123810e(this.dateSelector, lodgingSearchFormUIState.dateSelector) && Intrinsics.m123810e(this.travelerSelector, lodgingSearchFormUIState.travelerSelector) && Intrinsics.m123810e(this.formInput, lodgingSearchFormUIState.formInput) && Intrinsics.m123810e(this.searchButton, lodgingSearchFormUIState.searchButton) && Intrinsics.m123810e(this.softPackages, lodgingSearchFormUIState.softPackages) && Intrinsics.m123810e(this.valuePropsState, lodgingSearchFormUIState.valuePropsState);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final LodgingFocusTriggerRequester getFocusTriggerRequester() {
        return this.focusTriggerRequester;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final LodgingInputFormParams getFormInput() {
        return this.formInput;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final LodgingLocationState getLocation() {
        return this.location;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.shouldLoadForm) * 31) + this.screenMode.hashCode()) * 31) + Boolean.hashCode(this.showError)) * 31) + this.errorMessage.hashCode()) * 31;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment = this.errorSummary;
        int iHashCode2 = (((((((((((((((iHashCode + (eGDSErrorSummaryFragment == null ? 0 : eGDSErrorSummaryFragment.hashCode())) * 31) + this.focusTriggerRequester.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + this.playback.hashCode()) * 31) + this.location.hashCode()) * 31) + this.dateSelector.hashCode()) * 31) + this.travelerSelector.hashCode()) * 31) + this.formInput.hashCode()) * 31;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.searchButton;
        return ((((iHashCode2 + (eGDSSearchFormButtonFragment != null ? eGDSSearchFormButtonFragment.hashCode() : 0)) * 31) + this.softPackages.hashCode()) * 31) + this.valuePropsState.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final LodgingSRPParams m97031i() {
        return m97041s();
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final LodgingPlaybackState getPlayback() {
        return this.playback;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final EnumC35392w getScreenMode() {
        return this.screenMode;
    }

    /* renamed from: l, reason: from getter */
    public final EGDSSearchFormButtonFragment getSearchButton() {
        return this.searchButton;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getShouldLoadForm() {
        return this.shouldLoadForm;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getShowError() {
        return this.showError;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final SoftPackagesState getSoftPackages() {
        return this.softPackages;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final LodgingTravelerSelectorState getTravelerSelector() {
        return this.travelerSelector;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final ValuePropsState getValuePropsState() {
        return this.valuePropsState;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams m97041s() {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hq2.LodgingSearchFormUIState.m97041s():com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams");
    }

    @NotNull
    public String toString() {
        return "LodgingSearchFormUIState(shouldLoadForm=" + this.shouldLoadForm + ", screenMode=" + this.screenMode + ", showError=" + this.showError + ", errorMessage=" + this.errorMessage + ", errorSummary=" + this.errorSummary + ", focusTriggerRequester=" + this.focusTriggerRequester + ", isLoading=" + this.isLoading + ", playback=" + this.playback + ", location=" + this.location + ", dateSelector=" + this.dateSelector + ", travelerSelector=" + this.travelerSelector + ", formInput=" + this.formInput + ", searchButton=" + this.searchButton + ", softPackages=" + this.softPackages + ", valuePropsState=" + this.valuePropsState + ")";
    }

    public LodgingSearchFormUIState(boolean z14, @NotNull EnumC35392w screenMode, boolean z15, @NotNull String errorMessage, EGDSErrorSummaryFragment eGDSErrorSummaryFragment, @NotNull LodgingFocusTriggerRequester focusTriggerRequester, boolean z16, @NotNull LodgingPlaybackState playback, @NotNull LodgingLocationState location, @NotNull LodgingDateSelectorState dateSelector, @NotNull LodgingTravelerSelectorState travelerSelector, @NotNull LodgingInputFormParams formInput, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, @NotNull SoftPackagesState softPackages, @NotNull ValuePropsState valuePropsState) {
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(focusTriggerRequester, "focusTriggerRequester");
        Intrinsics.checkNotNullParameter(playback, "playback");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(formInput, "formInput");
        Intrinsics.checkNotNullParameter(softPackages, "softPackages");
        Intrinsics.checkNotNullParameter(valuePropsState, "valuePropsState");
        this.shouldLoadForm = z14;
        this.screenMode = screenMode;
        this.showError = z15;
        this.errorMessage = errorMessage;
        this.errorSummary = eGDSErrorSummaryFragment;
        this.focusTriggerRequester = focusTriggerRequester;
        this.isLoading = z16;
        this.playback = playback;
        this.location = location;
        this.dateSelector = dateSelector;
        this.travelerSelector = travelerSelector;
        this.formInput = formInput;
        this.searchButton = eGDSSearchFormButtonFragment;
        this.softPackages = softPackages;
        this.valuePropsState = valuePropsState;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LodgingSearchFormUIState(boolean r35, iq2.EnumC35392w r36, boolean r37, java.lang.String r38, l10.EGDSErrorSummaryFragment r39, com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingFocusTriggerRequester r40, boolean r41, hq2.LodgingPlaybackState r42, hq2.LodgingLocationState r43, hq2.LodgingDateSelectorState r44, hq2.LodgingTravelerSelectorState r45, hq2.LodgingInputFormParams r46, l10.EGDSSearchFormButtonFragment r47, hq2.SoftPackagesState r48, hq2.ValuePropsState r49, int r50, kotlin.jvm.internal.DefaultConstructorMarker r51) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hq2.LodgingSearchFormUIState.<init>(boolean, iq2.w, boolean, java.lang.String, l10.j, com.eg.shareduicomponents.searchtools.forms.lodging.v2.state.LodgingFocusTriggerRequester, boolean, hq2.i, hq2.h, hq2.a, hq2.t, hq2.f, l10.c0, hq2.v, hq2.w, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

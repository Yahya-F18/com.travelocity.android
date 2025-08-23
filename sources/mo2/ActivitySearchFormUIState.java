package mo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.activity.state.ActivityFocusTriggerRequester;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import md0.zl2;
import no2.EnumC55768h0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchFormUIState.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b(\b\u0081\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ \u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b-\u00108R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b6\u0010=R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010&\u001a\u0004\b?\u0010(R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b@\u0010.\u001a\u0004\b0\u0010\u001fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b+\u0010A\u001a\u0004\b2\u0010BR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\bC\u0010(R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b'\u0010D\u001a\u0004\b@\u0010ER\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b?\u0010F\u001a\u0004\b>\u0010G¨\u0006H"}, m122960d2 = {"Lmo2/h;", "", "", "shouldLoadForm", "Lno2/h0;", "screenMode", "", "title", "fullScreenMode", "Lmo2/n;", "location", "Lmo2/m;", "dateSelector", "Ll10/c0;", "searchButton", "Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;", "focusTriggerRequester", "showError", "errorMessage", "Ll10/j;", "errorSummary", "useSearchLocationBFF", "Lmd0/zl2;", "pageLocation", "Lmo2/f;", "paddings", "<init>", "(ZLno2/h0;Ljava/lang/String;ZLmo2/n;Lmo2/m;Ll10/c0;Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;ZLjava/lang/String;Ll10/j;ZLmd0/zl2;Lmo2/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLno2/h0;Ljava/lang/String;ZLmo2/n;Lmo2/m;Ll10/c0;Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;ZLjava/lang/String;Ll10/j;ZLmd0/zl2;Lmo2/f;)Lmo2/h;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "m", "()Z", "b", "Lno2/h0;", "k", "()Lno2/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "o", "d", "g", "e", "Lmo2/n;", "h", "()Lmo2/n;", PhoneLaunchActivity.TAG, "Lmo2/m;", "()Lmo2/m;", "Ll10/c0;", "l", "()Ll10/c0;", "Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;", "()Lcom/eg/shareduicomponents/searchtools/forms/activity/state/ActivityFocusTriggerRequester;", "i", "n", "j", "Ll10/j;", "()Ll10/j;", "getUseSearchLocationBFF", "Lmd0/zl2;", "()Lmd0/zl2;", "Lmo2/f;", "()Lmo2/f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActivitySearchFormUIState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean shouldLoadForm;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC55768h0 screenMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean fullScreenMode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocationState location;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateSelectorState dateSelector;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EGDSSearchFormButtonFragment searchButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityFocusTriggerRequester focusTriggerRequester;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean showError;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final EGDSErrorSummaryFragment errorSummary;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean useSearchLocationBFF;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivitySearchFormPaddings paddings;

    public ActivitySearchFormUIState() {
        this(false, null, null, false, null, null, null, null, false, null, null, false, null, null, 16383, null);
    }

    @NotNull
    /* renamed from: a */
    public final ActivitySearchFormUIState m165465a(boolean shouldLoadForm, @NotNull EnumC55768h0 screenMode, @NotNull String title, boolean fullScreenMode, @NotNull LocationState location, @NotNull DateSelectorState dateSelector, EGDSSearchFormButtonFragment searchButton, @NotNull ActivityFocusTriggerRequester focusTriggerRequester, boolean showError, @NotNull String errorMessage, EGDSErrorSummaryFragment errorSummary, boolean useSearchLocationBFF, @NotNull zl2 pageLocation, @NotNull ActivitySearchFormPaddings paddings) {
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        Intrinsics.checkNotNullParameter(focusTriggerRequester, "focusTriggerRequester");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(paddings, "paddings");
        return new ActivitySearchFormUIState(shouldLoadForm, screenMode, title, fullScreenMode, location, dateSelector, searchButton, focusTriggerRequester, showError, errorMessage, errorSummary, useSearchLocationBFF, pageLocation, paddings);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DateSelectorState getDateSelector() {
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
        if (!(other instanceof ActivitySearchFormUIState)) {
            return false;
        }
        ActivitySearchFormUIState activitySearchFormUIState = (ActivitySearchFormUIState) other;
        return this.shouldLoadForm == activitySearchFormUIState.shouldLoadForm && this.screenMode == activitySearchFormUIState.screenMode && Intrinsics.m123810e(this.title, activitySearchFormUIState.title) && this.fullScreenMode == activitySearchFormUIState.fullScreenMode && Intrinsics.m123810e(this.location, activitySearchFormUIState.location) && Intrinsics.m123810e(this.dateSelector, activitySearchFormUIState.dateSelector) && Intrinsics.m123810e(this.searchButton, activitySearchFormUIState.searchButton) && Intrinsics.m123810e(this.focusTriggerRequester, activitySearchFormUIState.focusTriggerRequester) && this.showError == activitySearchFormUIState.showError && Intrinsics.m123810e(this.errorMessage, activitySearchFormUIState.errorMessage) && Intrinsics.m123810e(this.errorSummary, activitySearchFormUIState.errorSummary) && this.useSearchLocationBFF == activitySearchFormUIState.useSearchLocationBFF && this.pageLocation == activitySearchFormUIState.pageLocation && Intrinsics.m123810e(this.paddings, activitySearchFormUIState.paddings);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ActivityFocusTriggerRequester getFocusTriggerRequester() {
        return this.focusTriggerRequester;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getFullScreenMode() {
        return this.fullScreenMode;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final LocationState getLocation() {
        return this.location;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.shouldLoadForm) * 31) + this.screenMode.hashCode()) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.fullScreenMode)) * 31) + this.location.hashCode()) * 31) + this.dateSelector.hashCode()) * 31;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.searchButton;
        int iHashCode2 = (((((((iHashCode + (eGDSSearchFormButtonFragment == null ? 0 : eGDSSearchFormButtonFragment.hashCode())) * 31) + this.focusTriggerRequester.hashCode()) * 31) + Boolean.hashCode(this.showError)) * 31) + this.errorMessage.hashCode()) * 31;
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment = this.errorSummary;
        return ((((((iHashCode2 + (eGDSErrorSummaryFragment != null ? eGDSErrorSummaryFragment.hashCode() : 0)) * 31) + Boolean.hashCode(this.useSearchLocationBFF)) * 31) + this.pageLocation.hashCode()) * 31) + this.paddings.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final ActivitySearchFormPaddings getPaddings() {
        return this.paddings;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final EnumC55768h0 getScreenMode() {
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
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "ActivitySearchFormUIState(shouldLoadForm=" + this.shouldLoadForm + ", screenMode=" + this.screenMode + ", title=" + this.title + ", fullScreenMode=" + this.fullScreenMode + ", location=" + this.location + ", dateSelector=" + this.dateSelector + ", searchButton=" + this.searchButton + ", focusTriggerRequester=" + this.focusTriggerRequester + ", showError=" + this.showError + ", errorMessage=" + this.errorMessage + ", errorSummary=" + this.errorSummary + ", useSearchLocationBFF=" + this.useSearchLocationBFF + ", pageLocation=" + this.pageLocation + ", paddings=" + this.paddings + ")";
    }

    public ActivitySearchFormUIState(boolean z14, @NotNull EnumC55768h0 screenMode, @NotNull String title, boolean z15, @NotNull LocationState location, @NotNull DateSelectorState dateSelector, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, @NotNull ActivityFocusTriggerRequester focusTriggerRequester, boolean z16, @NotNull String errorMessage, EGDSErrorSummaryFragment eGDSErrorSummaryFragment, boolean z17, @NotNull zl2 pageLocation, @NotNull ActivitySearchFormPaddings paddings) {
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        Intrinsics.checkNotNullParameter(focusTriggerRequester, "focusTriggerRequester");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(paddings, "paddings");
        this.shouldLoadForm = z14;
        this.screenMode = screenMode;
        this.title = title;
        this.fullScreenMode = z15;
        this.location = location;
        this.dateSelector = dateSelector;
        this.searchButton = eGDSSearchFormButtonFragment;
        this.focusTriggerRequester = focusTriggerRequester;
        this.showError = z16;
        this.errorMessage = errorMessage;
        this.errorSummary = eGDSErrorSummaryFragment;
        this.useSearchLocationBFF = z17;
        this.pageLocation = pageLocation;
        this.paddings = paddings;
    }

    public /* synthetic */ ActivitySearchFormUIState(boolean z14, EnumC55768h0 enumC55768h0, String str, boolean z15, LocationState locationState, DateSelectorState dateSelectorState, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, ActivityFocusTriggerRequester activityFocusTriggerRequester, boolean z16, String str2, EGDSErrorSummaryFragment eGDSErrorSummaryFragment, boolean z17, zl2 zl2Var, ActivitySearchFormPaddings activitySearchFormPaddings, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? EnumC55768h0.f221048d : enumC55768h0, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? new LocationState(null, false, null, null, null, null, 63, null) : locationState, (i14 & 32) != 0 ? new DateSelectorState(null, false, null, 7, null) : dateSelectorState, (i14 & 64) != 0 ? null : eGDSSearchFormButtonFragment, (i14 & 128) != 0 ? new ActivityFocusTriggerRequester(false, 0L, 2, null) : activityFocusTriggerRequester, (i14 & 256) != 0 ? false : z16, (i14 & 512) == 0 ? str2 : "", (i14 & 1024) == 0 ? eGDSErrorSummaryFragment : null, (i14 & 2048) == 0 ? z17 : false, (i14 & 4096) != 0 ? zl2.f207716l : zl2Var, (i14 & Segment.SIZE) != 0 ? new ActivitySearchFormPaddings(null, null, null, 7, null) : activitySearchFormPaddings);
    }
}

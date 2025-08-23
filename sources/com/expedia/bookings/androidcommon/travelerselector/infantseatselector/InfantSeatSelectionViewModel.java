package com.expedia.bookings.androidcommon.travelerselector.infantseatselector;

import android.content.Context;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.InfantSeatSelectionChangeListener;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfantSeatSelectionViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", "", "travelerSelectionInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "airLineAgeRules", "", "infantSeatSelectionChangeListener", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/InfantSeatSelectionChangeListener;", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/InfantSeatSelectionChangeListener;)V", "isInfantInSeat", "", "()Z", "showAirlineLink", "getShowAirlineLink", "onAirlineRuleClick", "", "context", "Landroid/content/Context;", "onInfantSeatPreferenceChange", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InfantSeatSelectionViewModel {
    public static final int $stable = 8;
    private final String airLineAgeRules;

    @NotNull
    private final InfantSeatSelectionChangeListener infantSeatSelectionChangeListener;
    private final boolean isInfantInSeat;
    private final boolean showAirlineLink;

    @NotNull
    private final TravelerSelectionInfo travelerSelectionInfo;

    public InfantSeatSelectionViewModel(@NotNull TravelerSelectionInfo travelerSelectionInfo, String str, @NotNull InfantSeatSelectionChangeListener infantSeatSelectionChangeListener) {
        Intrinsics.checkNotNullParameter(travelerSelectionInfo, "travelerSelectionInfo");
        Intrinsics.checkNotNullParameter(infantSeatSelectionChangeListener, "infantSeatSelectionChangeListener");
        this.travelerSelectionInfo = travelerSelectionInfo;
        this.airLineAgeRules = str;
        this.infantSeatSelectionChangeListener = infantSeatSelectionChangeListener;
        this.isInfantInSeat = travelerSelectionInfo.isInfantInSeat();
        this.showAirlineLink = str != null;
    }

    public final boolean getShowAirlineLink() {
        return this.showAirlineLink;
    }

    /* renamed from: isInfantInSeat, reason: from getter */
    public final boolean getIsInfantInSeat() {
        return this.isInfantInSeat;
    }

    public final void onAirlineRuleClick(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.airLineAgeRules != null) {
            new ChromeTabsHelper(this.airLineAgeRules).showInfoInChromeTab(context);
        }
    }

    public final void onInfantSeatPreferenceChange(boolean isInfantInSeat) {
        this.travelerSelectionInfo.setInfantInSeat(isInfantInSeat);
        this.infantSeatSelectionChangeListener.onSeatSelectionChanged();
    }
}

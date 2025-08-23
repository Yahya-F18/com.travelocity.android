package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/LobAction;", "Lcom/expedia/bookings/androidcommon/action/EGAction;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "actionTypeId", "", "getActionTypeId", "()Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/action/NavigateToCarsSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToCruiseSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToFlightsSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToLXSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToLodgingSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToPackagesSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToURLAction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LobAction extends EGAction {

    /* compiled from: LobAction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getActionTypeId(@NotNull LobAction lobAction) {
            return "lob_action";
        }
    }

    @Override // com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    String getActionTypeId();

    @NotNull
    LineOfBusiness getLob();
}

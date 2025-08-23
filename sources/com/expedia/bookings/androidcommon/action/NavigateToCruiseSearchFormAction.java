package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.action.LobAction;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToCruiseSearchFormAction.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToCruiseSearchFormAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "Lcom/expedia/bookings/androidcommon/action/LobAction;", "<init>", "()V", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLob", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NavigateToCruiseSearchFormAction implements NavigateFromStorefrontAction, LobAction {
    public static final int $stable = 0;

    @NotNull
    public static final NavigateToCruiseSearchFormAction INSTANCE = new NavigateToCruiseSearchFormAction();

    @NotNull
    private static final LineOfBusiness lob = LineOfBusiness.CRUISE;

    private NavigateToCruiseSearchFormAction() {
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction, com.expedia.bookings.androidcommon.action.EGAction
    @NotNull
    public String getActionTypeId() {
        return LobAction.DefaultImpls.getActionTypeId(this);
    }

    @Override // com.expedia.bookings.androidcommon.action.LobAction
    @NotNull
    public LineOfBusiness getLob() {
        return lob;
    }
}

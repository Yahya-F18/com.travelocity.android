package com.expedia.bookings.androidcommon.socialshare;

import android.content.Context;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\f¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/GrowthButtonViewModel;", "", "", "dismissError", "()V", "Landroid/content/Context;", "context", "onClick", "(Landroid/content/Context;)V", "Law3/s0;", "", "getShowLoading", "()Law3/s0;", "showLoading", "Law3/i;", "getShouldShow", "()Law3/i;", "shouldShow", "getShowError", "showError", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GrowthButtonViewModel {
    void dismissError();

    @NotNull
    InterfaceC5604i<Boolean> getShouldShow();

    @NotNull
    InterfaceC5625s0<Boolean> getShowError();

    @NotNull
    InterfaceC5625s0<Boolean> getShowLoading();

    void onClick(@NotNull Context context);
}

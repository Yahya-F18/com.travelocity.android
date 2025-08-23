package com.expedia.bookings.activity;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenSourceLicenseWebViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/activity/OpenSourceLicenseWebViewViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "isLoading", "", "setLoading", "(Z)V", "Law3/e0;", "_loadingState", "Law3/e0;", "Law3/s0;", "loadingState", "Law3/s0;", "getLoadingState", "()Law3/s0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OpenSourceLicenseWebViewViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _loadingState;

    @NotNull
    private final InterfaceC5625s0<Boolean> loadingState;

    public OpenSourceLicenseWebViewViewModel() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._loadingState = interfaceC5597e0M25784a;
        this.loadingState = interfaceC5597e0M25784a;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getLoadingState() {
        return this.loadingState;
    }

    public final void setLoading(boolean isLoading) {
        this._loadingState.setValue(Boolean.valueOf(isLoading));
    }
}

package com.expedia.bookings.privacy.gdpr.tcf;

import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.androidcommon.gdpr.tcf.TcStringProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TcfDataModule.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H'¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/TcfDataModule;", "", "bindsTcfStatusManager", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "impl", "Lcom/expedia/bookings/privacy/gdpr/tcf/GdprConsentManagerImpl;", "provideTcfStatusProvider", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/TcStringProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TcfDataModule {
    @NotNull
    GdprConsentManager bindsTcfStatusManager(@NotNull GdprConsentManagerImpl impl);

    @NotNull
    TcStringProvider provideTcfStatusProvider(@NotNull GdprConsentManager impl);
}

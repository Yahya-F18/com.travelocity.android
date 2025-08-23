package com.expedia.bookings.androidcommon.sponsoredcontent;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.apollographql.type.PrivacyTrackingState;
import kotlin.Metadata;
import md0.mw2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrivacyTrackingConfig.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sponsoredcontent/PrivacyTrackingConfig;", "", "Lmd0/mw2;", "privacyTrackingState", "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "convertBexToExpediaTrackingState", "(Lmd0/mw2;)Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "Law3/s0;", "getPrivacyTrackingStateFlow", "()Law3/s0;", "privacyTrackingStateFlow", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PrivacyTrackingConfig {
    @NotNull
    PrivacyTrackingState convertBexToExpediaTrackingState(@NotNull mw2 privacyTrackingState);

    @NotNull
    InterfaceC5625s0<mw2> getPrivacyTrackingStateFlow();
}

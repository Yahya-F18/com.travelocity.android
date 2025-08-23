package com.expedia.bookings.androidcommon.gdpr.tcf;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: GdprConsentManager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/TcStringProvider;", "", "isGdprApplicable", "()Z", "Law3/i;", "isAdvertisingAllowed", "()Law3/i;", "isLegacyAdvertisingAllowed", "shouldShowBanner", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "update", "allowed", "setLegacyAdvertisingAllowed", "(Z)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GdprConsentManager extends TcStringProvider {
    @NotNull
    InterfaceC5604i<Boolean> isAdvertisingAllowed();

    boolean isGdprApplicable();

    @NotNull
    InterfaceC5604i<Boolean> isLegacyAdvertisingAllowed();

    void setLegacyAdvertisingAllowed(boolean allowed);

    Object shouldShowBanner(@NotNull Continuation<? super Boolean> continuation);

    Object update(@NotNull Continuation<? super Unit> continuation);
}

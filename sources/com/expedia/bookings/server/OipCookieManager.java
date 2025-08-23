package com.expedia.bookings.server;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OipCookieManager.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/server/OipCookieManager;", "", "", "getGdpr", "()Ljava/lang/Boolean;", "setGdpr", "(Ljava/lang/Boolean;)V", "gdpr", "Law3/i;", "getGdprFlow", "()Law3/i;", "gdprFlow", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OipCookieManager {
    Boolean getGdpr();

    @NotNull
    InterfaceC5604i<Boolean> getGdprFlow();

    void setGdpr(Boolean bool);
}

package com.expedia.bookings.deeplink;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.HttpUrl;

/* compiled from: HelpCenterDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/HelpCenterDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "Ljava/io/Serializable;", "helpCenterUrl", "Lokhttp3/HttpUrl;", "<init>", "(Lokhttp3/HttpUrl;)V", "getHelpCenterUrl", "()Lokhttp3/HttpUrl;", "setHelpCenterUrl", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HelpCenterDeepLink implements DeepLink, Serializable {
    private HttpUrl helpCenterUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public HelpCenterDeepLink() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final HttpUrl getHelpCenterUrl() {
        return this.helpCenterUrl;
    }

    public final void setHelpCenterUrl(HttpUrl httpUrl) {
        this.helpCenterUrl = httpUrl;
    }

    public HelpCenterDeepLink(HttpUrl httpUrl) {
        this.helpCenterUrl = httpUrl;
    }

    public /* synthetic */ HelpCenterDeepLink(HttpUrl httpUrl, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : httpUrl);
    }
}

package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationDeeplink.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ConversationDeeplink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "Lokhttp3/HttpUrl;", "<init>", "(Lokhttp3/HttpUrl;)V", "getUrl", "()Lokhttp3/HttpUrl;", "isUrlValid", "", "()Z", "setUrlValid", "(Z)V", "openInboxScreenOnBack", "getOpenInboxScreenOnBack", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ConversationDeeplink implements DeepLink {
    private boolean isUrlValid;
    private final boolean openInboxScreenOnBack;

    @NotNull
    private final HttpUrl url;

    public ConversationDeeplink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.openInboxScreenOnBack = true;
    }

    public final boolean getOpenInboxScreenOnBack() {
        return this.openInboxScreenOnBack;
    }

    @NotNull
    public final HttpUrl getUrl() {
        return this.url;
    }

    /* renamed from: isUrlValid, reason: from getter */
    public final boolean getIsUrlValid() {
        return this.isUrlValid;
    }

    public final void setUrlValid(boolean z14) {
        this.isUrlValid = z14;
    }
}

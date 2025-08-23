package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ComparePropertiesDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ComparePropertiesDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ComparePropertiesDeepLink implements DeepLink {
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public ComparePropertiesDeepLink() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final String getUrl() {
        return this.url;
    }

    public ComparePropertiesDeepLink(String str) {
        this.url = str;
    }

    public /* synthetic */ ComparePropertiesDeepLink(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str);
    }
}

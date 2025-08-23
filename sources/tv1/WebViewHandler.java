package tv1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CuratedTripsMap.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltv1/x;", "", "", "isOpen", "", "url", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "setOpen", "(Z)V", "Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv1.x, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class WebViewHandler {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean isOpen;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public String url;

    /* JADX WARN: Multi-variable type inference failed */
    public WebViewHandler() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebViewHandler)) {
            return false;
        }
        WebViewHandler webViewHandler = (WebViewHandler) other;
        return this.isOpen == webViewHandler.isOpen && Intrinsics.m123810e(this.url, webViewHandler.url);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isOpen) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "WebViewHandler(isOpen=" + this.isOpen + ", url=" + this.url + ")";
    }

    public WebViewHandler(boolean z14, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.isOpen = z14;
        this.url = url;
    }

    public /* synthetic */ WebViewHandler(boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? "" : str);
    }
}

package com.expedia.bookings.data;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareResponse.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/ShareResponse;", "", "deeplinkURL", "", "imageURL", GrowthMobileProviderImpl.MESSAGE, "title", "absoluteDeeplinkURL", "controlParameters", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getDeeplinkURL", "()Ljava/lang/String;", "getImageURL", "getMessage", "getTitle", "getAbsoluteDeeplinkURL", "getControlParameters", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ShareResponse {

    @NotNull
    private final String absoluteDeeplinkURL;

    @NotNull
    private final Map<String, String> controlParameters;

    @NotNull
    private final String deeplinkURL;

    @NotNull
    private final String imageURL;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    public ShareResponse(@NotNull String deeplinkURL, @NotNull String imageURL, @NotNull String message, @NotNull String title, @NotNull String absoluteDeeplinkURL, @NotNull Map<String, String> controlParameters) {
        Intrinsics.checkNotNullParameter(deeplinkURL, "deeplinkURL");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(absoluteDeeplinkURL, "absoluteDeeplinkURL");
        Intrinsics.checkNotNullParameter(controlParameters, "controlParameters");
        this.deeplinkURL = deeplinkURL;
        this.imageURL = imageURL;
        this.message = message;
        this.title = title;
        this.absoluteDeeplinkURL = absoluteDeeplinkURL;
        this.controlParameters = controlParameters;
    }

    public static /* synthetic */ ShareResponse copy$default(ShareResponse shareResponse, String str, String str2, String str3, String str4, String str5, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shareResponse.deeplinkURL;
        }
        if ((i14 & 2) != 0) {
            str2 = shareResponse.imageURL;
        }
        if ((i14 & 4) != 0) {
            str3 = shareResponse.message;
        }
        if ((i14 & 8) != 0) {
            str4 = shareResponse.title;
        }
        if ((i14 & 16) != 0) {
            str5 = shareResponse.absoluteDeeplinkURL;
        }
        if ((i14 & 32) != 0) {
            map = shareResponse.controlParameters;
        }
        String str6 = str5;
        Map map2 = map;
        return shareResponse.copy(str, str2, str3, str4, str6, map2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDeeplinkURL() {
        return this.deeplinkURL;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getAbsoluteDeeplinkURL() {
        return this.absoluteDeeplinkURL;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.controlParameters;
    }

    @NotNull
    public final ShareResponse copy(@NotNull String deeplinkURL, @NotNull String imageURL, @NotNull String message, @NotNull String title, @NotNull String absoluteDeeplinkURL, @NotNull Map<String, String> controlParameters) {
        Intrinsics.checkNotNullParameter(deeplinkURL, "deeplinkURL");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(absoluteDeeplinkURL, "absoluteDeeplinkURL");
        Intrinsics.checkNotNullParameter(controlParameters, "controlParameters");
        return new ShareResponse(deeplinkURL, imageURL, message, title, absoluteDeeplinkURL, controlParameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareResponse)) {
            return false;
        }
        ShareResponse shareResponse = (ShareResponse) other;
        return Intrinsics.m123810e(this.deeplinkURL, shareResponse.deeplinkURL) && Intrinsics.m123810e(this.imageURL, shareResponse.imageURL) && Intrinsics.m123810e(this.message, shareResponse.message) && Intrinsics.m123810e(this.title, shareResponse.title) && Intrinsics.m123810e(this.absoluteDeeplinkURL, shareResponse.absoluteDeeplinkURL) && Intrinsics.m123810e(this.controlParameters, shareResponse.controlParameters);
    }

    @NotNull
    public final String getAbsoluteDeeplinkURL() {
        return this.absoluteDeeplinkURL;
    }

    @NotNull
    public final Map<String, String> getControlParameters() {
        return this.controlParameters;
    }

    @NotNull
    public final String getDeeplinkURL() {
        return this.deeplinkURL;
    }

    @NotNull
    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.deeplinkURL.hashCode() * 31) + this.imageURL.hashCode()) * 31) + this.message.hashCode()) * 31) + this.title.hashCode()) * 31) + this.absoluteDeeplinkURL.hashCode()) * 31) + this.controlParameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShareResponse(deeplinkURL=" + this.deeplinkURL + ", imageURL=" + this.imageURL + ", message=" + this.message + ", title=" + this.title + ", absoluteDeeplinkURL=" + this.absoluteDeeplinkURL + ", controlParameters=" + this.controlParameters + ")";
    }
}

package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Overlay;", "", "askUserConsentHeader", "", "askUserConsentText", "imageURL", "optOutText", "optInText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAskUserConsentHeader", "()Ljava/lang/String;", "getAskUserConsentText", "getImageURL", "getOptOutText", "getOptInText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Overlay {

    @NotNull
    private final String askUserConsentHeader;

    @NotNull
    private final String askUserConsentText;

    @NotNull
    private final String imageURL;

    @NotNull
    private final String optInText;

    @NotNull
    private final String optOutText;

    public Overlay(@NotNull String askUserConsentHeader, @NotNull String askUserConsentText, @NotNull String imageURL, @NotNull String optOutText, @NotNull String optInText) {
        Intrinsics.checkNotNullParameter(askUserConsentHeader, "askUserConsentHeader");
        Intrinsics.checkNotNullParameter(askUserConsentText, "askUserConsentText");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(optOutText, "optOutText");
        Intrinsics.checkNotNullParameter(optInText, "optInText");
        this.askUserConsentHeader = askUserConsentHeader;
        this.askUserConsentText = askUserConsentText;
        this.imageURL = imageURL;
        this.optOutText = optOutText;
        this.optInText = optInText;
    }

    public static /* synthetic */ Overlay copy$default(Overlay overlay, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = overlay.askUserConsentHeader;
        }
        if ((i14 & 2) != 0) {
            str2 = overlay.askUserConsentText;
        }
        if ((i14 & 4) != 0) {
            str3 = overlay.imageURL;
        }
        if ((i14 & 8) != 0) {
            str4 = overlay.optOutText;
        }
        if ((i14 & 16) != 0) {
            str5 = overlay.optInText;
        }
        String str6 = str5;
        String str7 = str3;
        return overlay.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAskUserConsentHeader() {
        return this.askUserConsentHeader;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAskUserConsentText() {
        return this.askUserConsentText;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getOptOutText() {
        return this.optOutText;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getOptInText() {
        return this.optInText;
    }

    @NotNull
    public final Overlay copy(@NotNull String askUserConsentHeader, @NotNull String askUserConsentText, @NotNull String imageURL, @NotNull String optOutText, @NotNull String optInText) {
        Intrinsics.checkNotNullParameter(askUserConsentHeader, "askUserConsentHeader");
        Intrinsics.checkNotNullParameter(askUserConsentText, "askUserConsentText");
        Intrinsics.checkNotNullParameter(imageURL, "imageURL");
        Intrinsics.checkNotNullParameter(optOutText, "optOutText");
        Intrinsics.checkNotNullParameter(optInText, "optInText");
        return new Overlay(askUserConsentHeader, askUserConsentText, imageURL, optOutText, optInText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Overlay)) {
            return false;
        }
        Overlay overlay = (Overlay) other;
        return Intrinsics.m123810e(this.askUserConsentHeader, overlay.askUserConsentHeader) && Intrinsics.m123810e(this.askUserConsentText, overlay.askUserConsentText) && Intrinsics.m123810e(this.imageURL, overlay.imageURL) && Intrinsics.m123810e(this.optOutText, overlay.optOutText) && Intrinsics.m123810e(this.optInText, overlay.optInText);
    }

    @NotNull
    public final String getAskUserConsentHeader() {
        return this.askUserConsentHeader;
    }

    @NotNull
    public final String getAskUserConsentText() {
        return this.askUserConsentText;
    }

    @NotNull
    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    public final String getOptInText() {
        return this.optInText;
    }

    @NotNull
    public final String getOptOutText() {
        return this.optOutText;
    }

    public int hashCode() {
        return (((((((this.askUserConsentHeader.hashCode() * 31) + this.askUserConsentText.hashCode()) * 31) + this.imageURL.hashCode()) * 31) + this.optOutText.hashCode()) * 31) + this.optInText.hashCode();
    }

    @NotNull
    public String toString() {
        return "Overlay(askUserConsentHeader=" + this.askUserConsentHeader + ", askUserConsentText=" + this.askUserConsentText + ", imageURL=" + this.imageURL + ", optOutText=" + this.optOutText + ", optInText=" + this.optInText + ")";
    }
}

package com.expedia.bookings.itin.tripstore.data;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/RulesWithURL;", "", "textAndURL", "", "url", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTextAndURL", "()Ljava/lang/String;", "getUrl", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RulesWithURL {
    private final String text;
    private final String textAndURL;
    private final String url;

    public RulesWithURL(String str, String str2, String str3) {
        this.textAndURL = str;
        this.url = str2;
        this.text = str3;
    }

    public static /* synthetic */ RulesWithURL copy$default(RulesWithURL rulesWithURL, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = rulesWithURL.textAndURL;
        }
        if ((i14 & 2) != 0) {
            str2 = rulesWithURL.url;
        }
        if ((i14 & 4) != 0) {
            str3 = rulesWithURL.text;
        }
        return rulesWithURL.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTextAndURL() {
        return this.textAndURL;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final RulesWithURL copy(String textAndURL, String url, String text) {
        return new RulesWithURL(textAndURL, url, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RulesWithURL)) {
            return false;
        }
        RulesWithURL rulesWithURL = (RulesWithURL) other;
        return Intrinsics.m123810e(this.textAndURL, rulesWithURL.textAndURL) && Intrinsics.m123810e(this.url, rulesWithURL.url) && Intrinsics.m123810e(this.text, rulesWithURL.text);
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextAndURL() {
        return this.textAndURL;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.textAndURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RulesWithURL(textAndURL=" + this.textAndURL + ", url=" + this.url + ", text=" + this.text + ")";
    }
}

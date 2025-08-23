package com.expedia.bookings.itin.tripstore.data;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarRule;", "", "ruleName", "", TextNodeElement.JSON_PROPERTY_TEXT, "url", "textAndURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRuleName", "()Ljava/lang/String;", "getText", "getUrl", "getTextAndURL", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarRule {
    private final String ruleName;
    private final String text;
    private final String textAndURL;
    private final String url;

    public CarRule(String str, String str2, String str3, String str4) {
        this.ruleName = str;
        this.text = str2;
        this.url = str3;
        this.textAndURL = str4;
    }

    public static /* synthetic */ CarRule copy$default(CarRule carRule, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carRule.ruleName;
        }
        if ((i14 & 2) != 0) {
            str2 = carRule.text;
        }
        if ((i14 & 4) != 0) {
            str3 = carRule.url;
        }
        if ((i14 & 8) != 0) {
            str4 = carRule.textAndURL;
        }
        return carRule.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRuleName() {
        return this.ruleName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTextAndURL() {
        return this.textAndURL;
    }

    @NotNull
    public final CarRule copy(String ruleName, String text, String url, String textAndURL) {
        return new CarRule(ruleName, text, url, textAndURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarRule)) {
            return false;
        }
        CarRule carRule = (CarRule) other;
        return Intrinsics.m123810e(this.ruleName, carRule.ruleName) && Intrinsics.m123810e(this.text, carRule.text) && Intrinsics.m123810e(this.url, carRule.url) && Intrinsics.m123810e(this.textAndURL, carRule.textAndURL);
    }

    public final String getRuleName() {
        return this.ruleName;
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
        String str = this.ruleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textAndURL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarRule(ruleName=" + this.ruleName + ", text=" + this.text + ", url=" + this.url + ", textAndURL=" + this.textAndURL + ")";
    }
}

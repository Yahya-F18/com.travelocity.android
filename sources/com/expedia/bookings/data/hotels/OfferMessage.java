package com.expedia.bookings.data.hotels;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferMessage.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/OfferMessage;", "", GrowthMobileProviderImpl.MESSAGE, "", "theme", "type", "mark", "Lcom/expedia/bookings/data/hotels/Mark;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Mark;)V", "getMessage", "()Ljava/lang/String;", "getTheme", "getType", "getMark", "()Lcom/expedia/bookings/data/hotels/Mark;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OfferMessage {
    private final Mark mark;
    private final String message;
    private final String theme;
    private final String type;

    public OfferMessage(String str, String str2, String str3, Mark mark) {
        this.message = str;
        this.theme = str2;
        this.type = str3;
        this.mark = mark;
    }

    public static /* synthetic */ OfferMessage copy$default(OfferMessage offerMessage, String str, String str2, String str3, Mark mark, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = offerMessage.message;
        }
        if ((i14 & 2) != 0) {
            str2 = offerMessage.theme;
        }
        if ((i14 & 4) != 0) {
            str3 = offerMessage.type;
        }
        if ((i14 & 8) != 0) {
            mark = offerMessage.mark;
        }
        return offerMessage.copy(str, str2, str3, mark);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final Mark getMark() {
        return this.mark;
    }

    @NotNull
    public final OfferMessage copy(String message, String theme, String type, Mark mark) {
        return new OfferMessage(message, theme, type, mark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferMessage)) {
            return false;
        }
        OfferMessage offerMessage = (OfferMessage) other;
        return Intrinsics.m123810e(this.message, offerMessage.message) && Intrinsics.m123810e(this.theme, offerMessage.theme) && Intrinsics.m123810e(this.type, offerMessage.type) && Intrinsics.m123810e(this.mark, offerMessage.mark);
    }

    public final Mark getMark() {
        return this.mark;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.theme;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Mark mark = this.mark;
        return iHashCode3 + (mark != null ? mark.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OfferMessage(message=" + this.message + ", theme=" + this.theme + ", type=" + this.type + ", mark=" + this.mark + ")";
    }

    public /* synthetic */ OfferMessage(String str, String str2, String str3, Mark mark, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : mark);
    }
}

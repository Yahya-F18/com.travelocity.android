package tn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageModuleTracking.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltn1/b;", "", "", "Ltn1/a;", "messageError", "Ltn1/e;", "priceChange", "<init>", "(Ljava/util/List;Ltn1/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ltn1/e;", "()Ltn1/e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class MessageModuleAnalyticsPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<MessageError> messageError;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final MessagePriceChange priceChange;

    /* JADX WARN: Multi-variable type inference failed */
    public MessageModuleAnalyticsPayload() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final List<MessageError> m232617a() {
        return this.messageError;
    }

    /* renamed from: b, reason: from getter */
    public final MessagePriceChange getPriceChange() {
        return this.priceChange;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageModuleAnalyticsPayload)) {
            return false;
        }
        MessageModuleAnalyticsPayload messageModuleAnalyticsPayload = (MessageModuleAnalyticsPayload) other;
        return Intrinsics.m123810e(this.messageError, messageModuleAnalyticsPayload.messageError) && Intrinsics.m123810e(this.priceChange, messageModuleAnalyticsPayload.priceChange);
    }

    public int hashCode() {
        List<MessageError> list = this.messageError;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        MessagePriceChange messagePriceChange = this.priceChange;
        return iHashCode + (messagePriceChange != null ? messagePriceChange.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageModuleAnalyticsPayload(messageError=" + this.messageError + ", priceChange=" + this.priceChange + ")";
    }

    public MessageModuleAnalyticsPayload(List<MessageError> list, MessagePriceChange messagePriceChange) {
        this.messageError = list;
        this.priceChange = messagePriceChange;
    }

    public /* synthetic */ MessageModuleAnalyticsPayload(List list, MessagePriceChange messagePriceChange, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : list, (i14 & 2) != 0 ? null : messagePriceChange);
    }
}

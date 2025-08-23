package x11;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.activity.ConversationActivityKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkFlowListItem.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001\u0013BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u0017R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\u0017¨\u0006%"}, m122960d2 = {"Lx11/f;", "", "", CancelUrlParams.intent, "automationStatus", "productLine", "orderLineId", AppsFlyerProperties.CHANNEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getIntent", "setIntent", "(Ljava/lang/String;)V", "b", "getAutomationStatus", "setAutomationStatus", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getProductLine", "setProductLine", "d", "getOrderLineId", "setOrderLineId", "e", "getChannel", "setChannel", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x11.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class WorkFlowListItem {

    /* renamed from: g */
    public static final int f336660g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(CancelUrlParams.intent)
    public String intent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("automation_status")
    public String automationStatus;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_line")
    public String productLine;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ConversationActivityKt.ORDER_LINE_ID_ARG)
    public String orderLineId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(AppsFlyerProperties.CHANNEL)
    public String channel;

    public WorkFlowListItem() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkFlowListItem)) {
            return false;
        }
        WorkFlowListItem workFlowListItem = (WorkFlowListItem) other;
        return Intrinsics.m123810e(this.intent, workFlowListItem.intent) && Intrinsics.m123810e(this.automationStatus, workFlowListItem.automationStatus) && Intrinsics.m123810e(this.productLine, workFlowListItem.productLine) && Intrinsics.m123810e(this.orderLineId, workFlowListItem.orderLineId) && Intrinsics.m123810e(this.channel, workFlowListItem.channel);
    }

    public int hashCode() {
        String str = this.intent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.automationStatus;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productLine;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.orderLineId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.channel;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WorkFlowListItem(intent=" + this.intent + ", automationStatus=" + this.automationStatus + ", productLine=" + this.productLine + ", orderLineId=" + this.orderLineId + ", channel=" + this.channel + ")";
    }

    public WorkFlowListItem(String str, String str2, String str3, String str4, String str5) {
        this.intent = str;
        this.automationStatus = str2;
        this.productLine = str3;
        this.orderLineId = str4;
        this.channel = str5;
    }

    public /* synthetic */ WorkFlowListItem(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5);
    }
}

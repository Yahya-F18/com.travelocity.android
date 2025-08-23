package com.expedia.bookings.data.chatbot;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotUrlRequestParams.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/chatbot/ChatBotUrlRequestParams;", "", "tripFolderId", "", "pageLocation", "pageName", CancelUrlParams.intent, "product", "Lcom/expedia/bookings/data/chatbot/ProductType;", CancelUrlParams.orderNumber, "orderLineId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/chatbot/ProductType;Ljava/lang/String;Ljava/lang/String;)V", "getTripFolderId", "()Ljava/lang/String;", "getPageLocation", "getPageName", "getIntent", "getProduct", "()Lcom/expedia/bookings/data/chatbot/ProductType;", "getOrderNumber", "getOrderLineId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChatBotUrlRequestParams {
    private final String intent;
    private final String orderLineId;
    private final String orderNumber;

    @NotNull
    private final String pageLocation;

    @NotNull
    private final String pageName;

    @NotNull
    private final ProductType product;
    private final String tripFolderId;

    public ChatBotUrlRequestParams(String str, @NotNull String pageLocation, @NotNull String pageName, String str2, @NotNull ProductType product, String str3, String str4) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(product, "product");
        this.tripFolderId = str;
        this.pageLocation = pageLocation;
        this.pageName = pageName;
        this.intent = str2;
        this.product = product;
        this.orderNumber = str3;
        this.orderLineId = str4;
    }

    public static /* synthetic */ ChatBotUrlRequestParams copy$default(ChatBotUrlRequestParams chatBotUrlRequestParams, String str, String str2, String str3, String str4, ProductType productType, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = chatBotUrlRequestParams.tripFolderId;
        }
        if ((i14 & 2) != 0) {
            str2 = chatBotUrlRequestParams.pageLocation;
        }
        if ((i14 & 4) != 0) {
            str3 = chatBotUrlRequestParams.pageName;
        }
        if ((i14 & 8) != 0) {
            str4 = chatBotUrlRequestParams.intent;
        }
        if ((i14 & 16) != 0) {
            productType = chatBotUrlRequestParams.product;
        }
        if ((i14 & 32) != 0) {
            str5 = chatBotUrlRequestParams.orderNumber;
        }
        if ((i14 & 64) != 0) {
            str6 = chatBotUrlRequestParams.orderLineId;
        }
        String str7 = str5;
        String str8 = str6;
        ProductType productType2 = productType;
        String str9 = str3;
        return chatBotUrlRequestParams.copy(str, str2, str9, str4, productType2, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripFolderId() {
        return this.tripFolderId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final ProductType getProduct() {
        return this.product;
    }

    /* renamed from: component6, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    /* renamed from: component7, reason: from getter */
    public final String getOrderLineId() {
        return this.orderLineId;
    }

    @NotNull
    public final ChatBotUrlRequestParams copy(String tripFolderId, @NotNull String pageLocation, @NotNull String pageName, String intent, @NotNull ProductType product, String orderNumber, String orderLineId) {
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(product, "product");
        return new ChatBotUrlRequestParams(tripFolderId, pageLocation, pageName, intent, product, orderNumber, orderLineId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatBotUrlRequestParams)) {
            return false;
        }
        ChatBotUrlRequestParams chatBotUrlRequestParams = (ChatBotUrlRequestParams) other;
        return Intrinsics.m123810e(this.tripFolderId, chatBotUrlRequestParams.tripFolderId) && Intrinsics.m123810e(this.pageLocation, chatBotUrlRequestParams.pageLocation) && Intrinsics.m123810e(this.pageName, chatBotUrlRequestParams.pageName) && Intrinsics.m123810e(this.intent, chatBotUrlRequestParams.intent) && this.product == chatBotUrlRequestParams.product && Intrinsics.m123810e(this.orderNumber, chatBotUrlRequestParams.orderNumber) && Intrinsics.m123810e(this.orderLineId, chatBotUrlRequestParams.orderLineId);
    }

    public final String getIntent() {
        return this.intent;
    }

    public final String getOrderLineId() {
        return this.orderLineId;
    }

    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    public final String getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final ProductType getProduct() {
        return this.product;
    }

    public final String getTripFolderId() {
        return this.tripFolderId;
    }

    public int hashCode() {
        String str = this.tripFolderId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.pageName.hashCode()) * 31;
        String str2 = this.intent;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.product.hashCode()) * 31;
        String str3 = this.orderNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.orderLineId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChatBotUrlRequestParams(tripFolderId=" + this.tripFolderId + ", pageLocation=" + this.pageLocation + ", pageName=" + this.pageName + ", intent=" + this.intent + ", product=" + this.product + ", orderNumber=" + this.orderNumber + ", orderLineId=" + this.orderLineId + ")";
    }
}

package com.expedia.bookings.notification.notificationtest;

import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TestNotificationContentSF.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010<\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010@\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0013HÆ\u0003J \u0001\u0010E\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020\u00072\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\fHÖ\u0001J\t\u0010J\u001a\u00020\u0004HÖ\u0001R.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010 \"\u0004\b3\u0010\"R \u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010 \"\u0004\b5\u0010\"R \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006K"}, m122960d2 = {"Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceRequest;", "", "subscriberKeys", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "Override", "", "MessageText", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "mutableContent", "", "MessageCategory", "Lcom/expedia/bookings/notification/notificationtest/MessageCategory;", "Sound", "Badge", "OpenDirect", "CustomPayload", "Lcom/expedia/bookings/notification/notificationtest/CustomPayload;", "<init>", "(Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/bookings/notification/notificationtest/MessageCategory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/notification/notificationtest/CustomPayload;)V", "getSubscriberKeys", "()Ljava/util/ArrayList;", "setSubscriberKeys", "(Ljava/util/ArrayList;)V", "getOverride", "()Ljava/lang/Boolean;", "setOverride", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMessageText", "()Ljava/lang/String;", "setMessageText", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getSubtitle", "setSubtitle", "getMutableContent", "()Ljava/lang/Integer;", "setMutableContent", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMessageCategory", "()Lcom/expedia/bookings/notification/notificationtest/MessageCategory;", "setMessageCategory", "(Lcom/expedia/bookings/notification/notificationtest/MessageCategory;)V", "getSound", "setSound", "getBadge", "setBadge", "getOpenDirect", "setOpenDirect", "getCustomPayload", "()Lcom/expedia/bookings/notification/notificationtest/CustomPayload;", "setCustomPayload", "(Lcom/expedia/bookings/notification/notificationtest/CustomPayload;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/util/ArrayList;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/expedia/bookings/notification/notificationtest/MessageCategory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/notification/notificationtest/CustomPayload;)Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesForceRequest;", "equals", "other", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TestNotificationSalesForceRequest {
    public static final int $stable = 8;

    @InterfaceC55851c("Badge")
    private String Badge;

    @InterfaceC55851c("CustomPayload")
    private CustomPayload CustomPayload;

    @InterfaceC55851c("MessageCategory")
    private MessageCategory MessageCategory;

    @InterfaceC55851c("MessageText")
    private String MessageText;

    @InterfaceC55851c("OpenDirect")
    private String OpenDirect;

    @InterfaceC55851c("Override")
    private Boolean Override;

    @InterfaceC55851c("Sound")
    private String Sound;

    @InterfaceC55851c("mutable-content")
    private Integer mutableContent;

    @InterfaceC55851c("subscriberKeys")
    @NotNull
    private ArrayList<String> subscriberKeys;

    @InterfaceC55851c(NotificationMessage.NOTIF_KEY_SUB_TITLE)
    private String subtitle;

    @InterfaceC55851c("title")
    private String title;

    public TestNotificationSalesForceRequest() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ TestNotificationSalesForceRequest copy$default(TestNotificationSalesForceRequest testNotificationSalesForceRequest, ArrayList arrayList, Boolean bool, String str, String str2, String str3, Integer num, MessageCategory messageCategory, String str4, String str5, String str6, CustomPayload customPayload, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            arrayList = testNotificationSalesForceRequest.subscriberKeys;
        }
        if ((i14 & 2) != 0) {
            bool = testNotificationSalesForceRequest.Override;
        }
        if ((i14 & 4) != 0) {
            str = testNotificationSalesForceRequest.MessageText;
        }
        if ((i14 & 8) != 0) {
            str2 = testNotificationSalesForceRequest.title;
        }
        if ((i14 & 16) != 0) {
            str3 = testNotificationSalesForceRequest.subtitle;
        }
        if ((i14 & 32) != 0) {
            num = testNotificationSalesForceRequest.mutableContent;
        }
        if ((i14 & 64) != 0) {
            messageCategory = testNotificationSalesForceRequest.MessageCategory;
        }
        if ((i14 & 128) != 0) {
            str4 = testNotificationSalesForceRequest.Sound;
        }
        if ((i14 & 256) != 0) {
            str5 = testNotificationSalesForceRequest.Badge;
        }
        if ((i14 & 512) != 0) {
            str6 = testNotificationSalesForceRequest.OpenDirect;
        }
        if ((i14 & 1024) != 0) {
            customPayload = testNotificationSalesForceRequest.CustomPayload;
        }
        String str7 = str6;
        CustomPayload customPayload2 = customPayload;
        String str8 = str4;
        String str9 = str5;
        Integer num2 = num;
        MessageCategory messageCategory2 = messageCategory;
        String str10 = str3;
        String str11 = str;
        return testNotificationSalesForceRequest.copy(arrayList, bool, str11, str2, str10, num2, messageCategory2, str8, str9, str7, customPayload2);
    }

    @NotNull
    public final ArrayList<String> component1() {
        return this.subscriberKeys;
    }

    /* renamed from: component10, reason: from getter */
    public final String getOpenDirect() {
        return this.OpenDirect;
    }

    /* renamed from: component11, reason: from getter */
    public final CustomPayload getCustomPayload() {
        return this.CustomPayload;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getOverride() {
        return this.Override;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessageText() {
        return this.MessageText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getMutableContent() {
        return this.mutableContent;
    }

    /* renamed from: component7, reason: from getter */
    public final MessageCategory getMessageCategory() {
        return this.MessageCategory;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSound() {
        return this.Sound;
    }

    /* renamed from: component9, reason: from getter */
    public final String getBadge() {
        return this.Badge;
    }

    @NotNull
    public final TestNotificationSalesForceRequest copy(@NotNull ArrayList<String> subscriberKeys, Boolean Override, String MessageText, String title, String subtitle, Integer mutableContent, MessageCategory MessageCategory, String Sound, String Badge, String OpenDirect, CustomPayload CustomPayload) {
        Intrinsics.checkNotNullParameter(subscriberKeys, "subscriberKeys");
        return new TestNotificationSalesForceRequest(subscriberKeys, Override, MessageText, title, subtitle, mutableContent, MessageCategory, Sound, Badge, OpenDirect, CustomPayload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestNotificationSalesForceRequest)) {
            return false;
        }
        TestNotificationSalesForceRequest testNotificationSalesForceRequest = (TestNotificationSalesForceRequest) other;
        return Intrinsics.m123810e(this.subscriberKeys, testNotificationSalesForceRequest.subscriberKeys) && Intrinsics.m123810e(this.Override, testNotificationSalesForceRequest.Override) && Intrinsics.m123810e(this.MessageText, testNotificationSalesForceRequest.MessageText) && Intrinsics.m123810e(this.title, testNotificationSalesForceRequest.title) && Intrinsics.m123810e(this.subtitle, testNotificationSalesForceRequest.subtitle) && Intrinsics.m123810e(this.mutableContent, testNotificationSalesForceRequest.mutableContent) && Intrinsics.m123810e(this.MessageCategory, testNotificationSalesForceRequest.MessageCategory) && Intrinsics.m123810e(this.Sound, testNotificationSalesForceRequest.Sound) && Intrinsics.m123810e(this.Badge, testNotificationSalesForceRequest.Badge) && Intrinsics.m123810e(this.OpenDirect, testNotificationSalesForceRequest.OpenDirect) && Intrinsics.m123810e(this.CustomPayload, testNotificationSalesForceRequest.CustomPayload);
    }

    public final String getBadge() {
        return this.Badge;
    }

    public final CustomPayload getCustomPayload() {
        return this.CustomPayload;
    }

    public final MessageCategory getMessageCategory() {
        return this.MessageCategory;
    }

    public final String getMessageText() {
        return this.MessageText;
    }

    public final Integer getMutableContent() {
        return this.mutableContent;
    }

    public final String getOpenDirect() {
        return this.OpenDirect;
    }

    public final Boolean getOverride() {
        return this.Override;
    }

    public final String getSound() {
        return this.Sound;
    }

    @NotNull
    public final ArrayList<String> getSubscriberKeys() {
        return this.subscriberKeys;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.subscriberKeys.hashCode() * 31;
        Boolean bool = this.Override;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.MessageText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.mutableContent;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        MessageCategory messageCategory = this.MessageCategory;
        int iHashCode7 = (iHashCode6 + (messageCategory == null ? 0 : messageCategory.hashCode())) * 31;
        String str4 = this.Sound;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.Badge;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.OpenDirect;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CustomPayload customPayload = this.CustomPayload;
        return iHashCode10 + (customPayload != null ? customPayload.hashCode() : 0);
    }

    public final void setBadge(String str) {
        this.Badge = str;
    }

    public final void setCustomPayload(CustomPayload customPayload) {
        this.CustomPayload = customPayload;
    }

    public final void setMessageCategory(MessageCategory messageCategory) {
        this.MessageCategory = messageCategory;
    }

    public final void setMessageText(String str) {
        this.MessageText = str;
    }

    public final void setMutableContent(Integer num) {
        this.mutableContent = num;
    }

    public final void setOpenDirect(String str) {
        this.OpenDirect = str;
    }

    public final void setOverride(Boolean bool) {
        this.Override = bool;
    }

    public final void setSound(String str) {
        this.Sound = str;
    }

    public final void setSubscriberKeys(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.subscriberKeys = arrayList;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "TestNotificationSalesForceRequest(subscriberKeys=" + this.subscriberKeys + ", Override=" + this.Override + ", MessageText=" + this.MessageText + ", title=" + this.title + ", subtitle=" + this.subtitle + ", mutableContent=" + this.mutableContent + ", MessageCategory=" + this.MessageCategory + ", Sound=" + this.Sound + ", Badge=" + this.Badge + ", OpenDirect=" + this.OpenDirect + ", CustomPayload=" + this.CustomPayload + ")";
    }

    public TestNotificationSalesForceRequest(@NotNull ArrayList<String> subscriberKeys, Boolean bool, String str, String str2, String str3, Integer num, MessageCategory messageCategory, String str4, String str5, String str6, CustomPayload customPayload) {
        Intrinsics.checkNotNullParameter(subscriberKeys, "subscriberKeys");
        this.subscriberKeys = subscriberKeys;
        this.Override = bool;
        this.MessageText = str;
        this.title = str2;
        this.subtitle = str3;
        this.mutableContent = num;
        this.MessageCategory = messageCategory;
        this.Sound = str4;
        this.Badge = str5;
        this.OpenDirect = str6;
        this.CustomPayload = customPayload;
    }

    public /* synthetic */ TestNotificationSalesForceRequest(ArrayList arrayList, Boolean bool, String str, String str2, String str3, Integer num, MessageCategory messageCategory, String str4, String str5, String str6, CustomPayload customPayload, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new ArrayList() : arrayList, (i14 & 2) != 0 ? Boolean.TRUE : bool, (i14 & 4) != 0 ? "New information available!" : str, (i14 & 8) != 0 ? "Boost your winnings!" : str2, (i14 & 16) != 0 ? "Check your app to see what else is in store." : str3, (i14 & 32) != 0 ? 1 : num, (i14 & 64) != 0 ? new MessageCategory(null, 1, null) : messageCategory, (i14 & 128) != 0 ? "MyFile.caf" : str4, (i14 & 256) != 0 ? "+1" : str5, (i14 & 512) != 0 ? "expda://trips" : str6, (i14 & 1024) != 0 ? new CustomPayload(null, null, 3, null) : customPayload);
    }
}

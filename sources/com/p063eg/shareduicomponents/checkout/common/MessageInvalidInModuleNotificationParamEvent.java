package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJZ\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u000e¨\u0006*"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/MessageInvalidInModuleNotificationParamEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "notificationInModuleModuleName", "notificationInModuleMessageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/xx1;", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;)Lcom/eg/shareduicomponents/checkout/common/MessageInvalidInModuleNotificationParamEvent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "getNotificationInModuleModuleName", "getNotificationInModuleMessageName", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class MessageInvalidInModuleNotificationParamEvent extends AbstractC9032a {
    public static final int $stable = 0;

    @NotNull
    private final String checkoutSessionId;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;

    @NotNull
    private final String moduleName;
    private final String notificationInModuleMessageName;
    private final String notificationInModuleModuleName;

    @NotNull
    private final String type;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MessageInvalidInModuleNotificationParamEvent(String str, String str2, String str3, String str4, xx1 xx1Var, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        String str7 = (i14 & 2) != 0 ? "default" : str2;
        if ((i14 & 4) != 0) {
            str3 = str + "_module_invalid_inmodule_notification_param";
        }
        this(str, str7, str3, str4, xx1Var, str5, str6);
    }

    public static /* synthetic */ MessageInvalidInModuleNotificationParamEvent copy$default(MessageInvalidInModuleNotificationParamEvent messageInvalidInModuleNotificationParamEvent, String str, String str2, String str3, String str4, xx1 xx1Var, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messageInvalidInModuleNotificationParamEvent.moduleName;
        }
        if ((i14 & 2) != 0) {
            str2 = messageInvalidInModuleNotificationParamEvent.type;
        }
        if ((i14 & 4) != 0) {
            str3 = messageInvalidInModuleNotificationParamEvent.message;
        }
        if ((i14 & 8) != 0) {
            str4 = messageInvalidInModuleNotificationParamEvent.checkoutSessionId;
        }
        if ((i14 & 16) != 0) {
            xx1Var = messageInvalidInModuleNotificationParamEvent.lineOfBusiness;
        }
        if ((i14 & 32) != 0) {
            str5 = messageInvalidInModuleNotificationParamEvent.notificationInModuleModuleName;
        }
        if ((i14 & 64) != 0) {
            str6 = messageInvalidInModuleNotificationParamEvent.notificationInModuleMessageName;
        }
        String str7 = str5;
        String str8 = str6;
        xx1 xx1Var2 = xx1Var;
        String str9 = str3;
        return messageInvalidInModuleNotificationParamEvent.copy(str, str2, str9, str4, xx1Var2, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: component6, reason: from getter */
    public final String getNotificationInModuleModuleName() {
        return this.notificationInModuleModuleName;
    }

    /* renamed from: component7, reason: from getter */
    public final String getNotificationInModuleMessageName() {
        return this.notificationInModuleMessageName;
    }

    @NotNull
    public final MessageInvalidInModuleNotificationParamEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, String notificationInModuleModuleName, String notificationInModuleMessageName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new MessageInvalidInModuleNotificationParamEvent(moduleName, type, message, checkoutSessionId, lineOfBusiness, notificationInModuleModuleName, notificationInModuleMessageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageInvalidInModuleNotificationParamEvent)) {
            return false;
        }
        MessageInvalidInModuleNotificationParamEvent messageInvalidInModuleNotificationParamEvent = (MessageInvalidInModuleNotificationParamEvent) other;
        return Intrinsics.m123810e(this.moduleName, messageInvalidInModuleNotificationParamEvent.moduleName) && Intrinsics.m123810e(this.type, messageInvalidInModuleNotificationParamEvent.type) && Intrinsics.m123810e(this.message, messageInvalidInModuleNotificationParamEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, messageInvalidInModuleNotificationParamEvent.checkoutSessionId) && this.lineOfBusiness == messageInvalidInModuleNotificationParamEvent.lineOfBusiness && Intrinsics.m123810e(this.notificationInModuleModuleName, messageInvalidInModuleNotificationParamEvent.notificationInModuleModuleName) && Intrinsics.m123810e(this.notificationInModuleMessageName, messageInvalidInModuleNotificationParamEvent.notificationInModuleMessageName);
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getMessage() {
        return this.message;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getModuleName() {
        return this.moduleName;
    }

    public final String getNotificationInModuleMessageName() {
        return this.notificationInModuleMessageName;
    }

    public final String getNotificationInModuleModuleName() {
        return this.notificationInModuleModuleName;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31;
        String str = this.notificationInModuleModuleName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.notificationInModuleMessageName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageInvalidInModuleNotificationParamEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", notificationInModuleModuleName=" + this.notificationInModuleModuleName + ", notificationInModuleMessageName=" + this.notificationInModuleMessageName + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageInvalidInModuleNotificationParamEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, String str, String str2) {
        super(false, false, 3, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.moduleName = moduleName;
        this.type = type;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.notificationInModuleModuleName = str;
        this.notificationInModuleMessageName = str2;
    }
}

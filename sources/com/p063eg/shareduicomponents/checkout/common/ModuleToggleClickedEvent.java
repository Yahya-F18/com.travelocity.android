package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006,"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleToggleClickedEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "orderId", "", "burnAmountApplied", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmd0/xx1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Z", "component7", "()Lmd0/xx1;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLmd0/xx1;)Lcom/eg/shareduicomponents/checkout/common/ModuleToggleClickedEvent;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "getOrderId", "Z", "getBurnAmountApplied", "Lmd0/xx1;", "getLineOfBusiness", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleToggleClickedEvent extends AbstractC9032a {
    public static final int $stable = 0;
    private final boolean burnAmountApplied;

    @NotNull
    private final String checkoutSessionId;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;

    @NotNull
    private final String moduleName;
    private final String orderId;

    @NotNull
    private final String type;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModuleToggleClickedEvent(String str, String str2, String str3, String str4, String str5, boolean z14, xx1 xx1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i14 & 2) != 0 ? "default" : str2;
        if ((i14 & 4) != 0) {
            str3 = str + "_module_toggle_clicked";
        }
        this(str, str6, str3, str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? false : z14, xx1Var);
    }

    public static /* synthetic */ ModuleToggleClickedEvent copy$default(ModuleToggleClickedEvent moduleToggleClickedEvent, String str, String str2, String str3, String str4, String str5, boolean z14, xx1 xx1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = moduleToggleClickedEvent.moduleName;
        }
        if ((i14 & 2) != 0) {
            str2 = moduleToggleClickedEvent.type;
        }
        if ((i14 & 4) != 0) {
            str3 = moduleToggleClickedEvent.message;
        }
        if ((i14 & 8) != 0) {
            str4 = moduleToggleClickedEvent.checkoutSessionId;
        }
        if ((i14 & 16) != 0) {
            str5 = moduleToggleClickedEvent.orderId;
        }
        if ((i14 & 32) != 0) {
            z14 = moduleToggleClickedEvent.burnAmountApplied;
        }
        if ((i14 & 64) != 0) {
            xx1Var = moduleToggleClickedEvent.lineOfBusiness;
        }
        boolean z15 = z14;
        xx1 xx1Var2 = xx1Var;
        String str6 = str5;
        String str7 = str3;
        return moduleToggleClickedEvent.copy(str, str2, str7, str4, str6, z15, xx1Var2);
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

    /* renamed from: component5, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getBurnAmountApplied() {
        return this.burnAmountApplied;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    public final ModuleToggleClickedEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, String orderId, boolean burnAmountApplied, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new ModuleToggleClickedEvent(moduleName, type, message, checkoutSessionId, orderId, burnAmountApplied, lineOfBusiness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleToggleClickedEvent)) {
            return false;
        }
        ModuleToggleClickedEvent moduleToggleClickedEvent = (ModuleToggleClickedEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleToggleClickedEvent.moduleName) && Intrinsics.m123810e(this.type, moduleToggleClickedEvent.type) && Intrinsics.m123810e(this.message, moduleToggleClickedEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleToggleClickedEvent.checkoutSessionId) && Intrinsics.m123810e(this.orderId, moduleToggleClickedEvent.orderId) && this.burnAmountApplied == moduleToggleClickedEvent.burnAmountApplied && this.lineOfBusiness == moduleToggleClickedEvent.lineOfBusiness;
    }

    public final boolean getBurnAmountApplied() {
        return this.burnAmountApplied;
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

    public final String getOrderId() {
        return this.orderId;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31;
        String str = this.orderId;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.burnAmountApplied)) * 31) + this.lineOfBusiness.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModuleToggleClickedEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", orderId=" + this.orderId + ", burnAmountApplied=" + this.burnAmountApplied + ", lineOfBusiness=" + this.lineOfBusiness + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleToggleClickedEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, String str, boolean z14, @NotNull xx1 lineOfBusiness) {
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
        this.orderId = str;
        this.burnAmountApplied = z14;
        this.lineOfBusiness = lineOfBusiness;
    }
}

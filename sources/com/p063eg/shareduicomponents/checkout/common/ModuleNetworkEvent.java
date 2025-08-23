package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import java.util.List;
import jm1.EnumC37261o1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jj\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0018R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b2\u0010\u0011¨\u00063"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleNetworkEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", "Ljm1/o1;", "operationStatus", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "errors", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljm1/o1;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljm1/o1;", "component4", "component5", "component6", "()Lmd0/xx1;", "component7", "()Ljava/util/List;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljm1/o1;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Ljava/lang/String;)Lcom/eg/shareduicomponents/checkout/common/ModuleNetworkEvent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "Ljm1/o1;", "getOperationStatus", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "Ljava/util/List;", "getErrors", "getReason", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleNetworkEvent extends AbstractC9032a {
    public static final int $stable = 8;

    @NotNull
    private final String checkoutSessionId;
    private final List<String> errors;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;

    @NotNull
    private final String moduleName;

    @NotNull
    private final EnumC37261o1 operationStatus;
    private final String reason;

    @NotNull
    private final String type;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModuleNetworkEvent(String str, String str2, EnumC37261o1 enumC37261o1, String str3, String str4, xx1 xx1Var, List list, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i14 & 2) != 0 ? "default" : str2;
        if ((i14 & 8) != 0) {
            str3 = str + "_module_module_network_" + enumC37261o1;
        }
        this(str, str6, enumC37261o1, str3, str4, xx1Var, (i14 & 64) != 0 ? null : list, (i14 & 128) != 0 ? null : str5);
    }

    public static /* synthetic */ ModuleNetworkEvent copy$default(ModuleNetworkEvent moduleNetworkEvent, String str, String str2, EnumC37261o1 enumC37261o1, String str3, String str4, xx1 xx1Var, List list, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = moduleNetworkEvent.moduleName;
        }
        if ((i14 & 2) != 0) {
            str2 = moduleNetworkEvent.type;
        }
        if ((i14 & 4) != 0) {
            enumC37261o1 = moduleNetworkEvent.operationStatus;
        }
        if ((i14 & 8) != 0) {
            str3 = moduleNetworkEvent.message;
        }
        if ((i14 & 16) != 0) {
            str4 = moduleNetworkEvent.checkoutSessionId;
        }
        if ((i14 & 32) != 0) {
            xx1Var = moduleNetworkEvent.lineOfBusiness;
        }
        if ((i14 & 64) != 0) {
            list = moduleNetworkEvent.errors;
        }
        if ((i14 & 128) != 0) {
            str5 = moduleNetworkEvent.reason;
        }
        List list2 = list;
        String str6 = str5;
        String str7 = str4;
        xx1 xx1Var2 = xx1Var;
        return moduleNetworkEvent.copy(str, str2, enumC37261o1, str3, str7, xx1Var2, list2, str6);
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
    public final EnumC37261o1 getOperationStatus() {
        return this.operationStatus;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public final List<String> component7() {
        return this.errors;
    }

    /* renamed from: component8, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final ModuleNetworkEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull EnumC37261o1 operationStatus, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, List<String> errors, String reason) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new ModuleNetworkEvent(moduleName, type, operationStatus, message, checkoutSessionId, lineOfBusiness, errors, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleNetworkEvent)) {
            return false;
        }
        ModuleNetworkEvent moduleNetworkEvent = (ModuleNetworkEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleNetworkEvent.moduleName) && Intrinsics.m123810e(this.type, moduleNetworkEvent.type) && this.operationStatus == moduleNetworkEvent.operationStatus && Intrinsics.m123810e(this.message, moduleNetworkEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleNetworkEvent.checkoutSessionId) && this.lineOfBusiness == moduleNetworkEvent.lineOfBusiness && Intrinsics.m123810e(this.errors, moduleNetworkEvent.errors) && Intrinsics.m123810e(this.reason, moduleNetworkEvent.reason);
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    public final List<String> getErrors() {
        return this.errors;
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

    @NotNull
    public final EnumC37261o1 getOperationStatus() {
        return this.operationStatus;
    }

    public final String getReason() {
        return this.reason;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.operationStatus.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31;
        List<String> list = this.errors;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.reason;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModuleNetworkEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", operationStatus=" + this.operationStatus + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", errors=" + this.errors + ", reason=" + this.reason + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleNetworkEvent(@NotNull String moduleName, @NotNull String type, @NotNull EnumC37261o1 operationStatus, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, List<String> list, String str) {
        super(false, false, 3, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.moduleName = moduleName;
        this.type = type;
        this.operationStatus = operationStatus;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.errors = list;
        this.reason = str;
    }
}

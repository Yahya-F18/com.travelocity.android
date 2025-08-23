package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jf\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0018J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0018R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001aR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b0\u0010\u0011¨\u00061"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleValidationFailedEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "errorCount", "", "errorFields", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ILjava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/xx1;", "component6", "()I", "component7", "()Ljava/util/List;", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ILjava/util/List;Ljava/lang/String;)Lcom/eg/shareduicomponents/checkout/common/ModuleValidationFailedEvent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "I", "getErrorCount", "Ljava/util/List;", "getErrorFields", "getReason", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleValidationFailedEvent extends AbstractC9032a {
    public static final int $stable = 8;

    @NotNull
    private final String checkoutSessionId;
    private final int errorCount;

    @NotNull
    private final List<String> errorFields;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;

    @NotNull
    private final String moduleName;

    @NotNull
    private final String reason;

    @NotNull
    private final String type;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModuleValidationFailedEvent(String str, String str2, String str3, String str4, xx1 xx1Var, int i14, List list, String str5, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i15 & 2) != 0 ? "default" : str2;
        if ((i15 & 4) != 0) {
            str3 = str + "_module_client_side_validation_failed";
        }
        this(str, str6, str3, str4, xx1Var, i14, list, (i15 & 128) != 0 ? "Client side validation failed" : str5);
    }

    public static /* synthetic */ ModuleValidationFailedEvent copy$default(ModuleValidationFailedEvent moduleValidationFailedEvent, String str, String str2, String str3, String str4, xx1 xx1Var, int i14, List list, String str5, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = moduleValidationFailedEvent.moduleName;
        }
        if ((i15 & 2) != 0) {
            str2 = moduleValidationFailedEvent.type;
        }
        if ((i15 & 4) != 0) {
            str3 = moduleValidationFailedEvent.message;
        }
        if ((i15 & 8) != 0) {
            str4 = moduleValidationFailedEvent.checkoutSessionId;
        }
        if ((i15 & 16) != 0) {
            xx1Var = moduleValidationFailedEvent.lineOfBusiness;
        }
        if ((i15 & 32) != 0) {
            i14 = moduleValidationFailedEvent.errorCount;
        }
        if ((i15 & 64) != 0) {
            list = moduleValidationFailedEvent.errorFields;
        }
        if ((i15 & 128) != 0) {
            str5 = moduleValidationFailedEvent.reason;
        }
        List list2 = list;
        String str6 = str5;
        xx1 xx1Var2 = xx1Var;
        int i16 = i14;
        return moduleValidationFailedEvent.copy(str, str2, str3, str4, xx1Var2, i16, list2, str6);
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
    public final int getErrorCount() {
        return this.errorCount;
    }

    @NotNull
    public final List<String> component7() {
        return this.errorFields;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final ModuleValidationFailedEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, int errorCount, @NotNull List<String> errorFields, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(errorFields, "errorFields");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new ModuleValidationFailedEvent(moduleName, type, message, checkoutSessionId, lineOfBusiness, errorCount, errorFields, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleValidationFailedEvent)) {
            return false;
        }
        ModuleValidationFailedEvent moduleValidationFailedEvent = (ModuleValidationFailedEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleValidationFailedEvent.moduleName) && Intrinsics.m123810e(this.type, moduleValidationFailedEvent.type) && Intrinsics.m123810e(this.message, moduleValidationFailedEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleValidationFailedEvent.checkoutSessionId) && this.lineOfBusiness == moduleValidationFailedEvent.lineOfBusiness && this.errorCount == moduleValidationFailedEvent.errorCount && Intrinsics.m123810e(this.errorFields, moduleValidationFailedEvent.errorFields) && Intrinsics.m123810e(this.reason, moduleValidationFailedEvent.reason);
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    @NotNull
    public final List<String> getErrorFields() {
        return this.errorFields;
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
    public final String getReason() {
        return this.reason;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + Integer.hashCode(this.errorCount)) * 31) + this.errorFields.hashCode()) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModuleValidationFailedEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", errorCount=" + this.errorCount + ", errorFields=" + this.errorFields + ", reason=" + this.reason + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleValidationFailedEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, int i14, @NotNull List<String> errorFields, @NotNull String reason) {
        super(false, false, 3, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(errorFields, "errorFields");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.moduleName = moduleName;
        this.type = type;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.errorCount = i14;
        this.errorFields = errorFields;
        this.reason = reason;
    }
}

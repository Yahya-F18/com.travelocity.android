package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJr\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b0\u0010\u0011R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u0010\u001b¨\u00063"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleUpdateFailureEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "errors", "reason", "", "values", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/xx1;", "component6", "()Ljava/util/List;", "component7", "component8", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)Lcom/eg/shareduicomponents/checkout/common/ModuleUpdateFailureEvent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "Ljava/util/List;", "getErrors", "getReason", "Ljava/util/Map;", "getValues", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleUpdateFailureEvent extends AbstractC9032a {
    public static final int $stable = 8;

    @NotNull
    private final String checkoutSessionId;

    @NotNull
    private final List<String> errors;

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

    @NotNull
    private final Map<String, String> values;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModuleUpdateFailureEvent(String str, String str2, String str3, String str4, xx1 xx1Var, List list, String str5, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i14 & 2) != 0 ? "default" : str2;
        if ((i14 & 4) != 0) {
            str3 = str + "_module_update_failure";
        }
        this(str, str6, str3, str4, xx1Var, list, str5, (i14 & 128) != 0 ? C41077t.m123590j() : map);
    }

    public static /* synthetic */ ModuleUpdateFailureEvent copy$default(ModuleUpdateFailureEvent moduleUpdateFailureEvent, String str, String str2, String str3, String str4, xx1 xx1Var, List list, String str5, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = moduleUpdateFailureEvent.moduleName;
        }
        if ((i14 & 2) != 0) {
            str2 = moduleUpdateFailureEvent.type;
        }
        if ((i14 & 4) != 0) {
            str3 = moduleUpdateFailureEvent.message;
        }
        if ((i14 & 8) != 0) {
            str4 = moduleUpdateFailureEvent.checkoutSessionId;
        }
        if ((i14 & 16) != 0) {
            xx1Var = moduleUpdateFailureEvent.lineOfBusiness;
        }
        if ((i14 & 32) != 0) {
            list = moduleUpdateFailureEvent.errors;
        }
        if ((i14 & 64) != 0) {
            str5 = moduleUpdateFailureEvent.reason;
        }
        if ((i14 & 128) != 0) {
            map = moduleUpdateFailureEvent.values;
        }
        String str6 = str5;
        Map map2 = map;
        xx1 xx1Var2 = xx1Var;
        List list2 = list;
        return moduleUpdateFailureEvent.copy(str, str2, str3, str4, xx1Var2, list2, str6, map2);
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

    @NotNull
    public final List<String> component6() {
        return this.errors;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final Map<String, String> component8() {
        return this.values;
    }

    @NotNull
    public final ModuleUpdateFailureEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, @NotNull List<String> errors, @NotNull String reason, @NotNull Map<String, String> values) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(values, "values");
        return new ModuleUpdateFailureEvent(moduleName, type, message, checkoutSessionId, lineOfBusiness, errors, reason, values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleUpdateFailureEvent)) {
            return false;
        }
        ModuleUpdateFailureEvent moduleUpdateFailureEvent = (ModuleUpdateFailureEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleUpdateFailureEvent.moduleName) && Intrinsics.m123810e(this.type, moduleUpdateFailureEvent.type) && Intrinsics.m123810e(this.message, moduleUpdateFailureEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleUpdateFailureEvent.checkoutSessionId) && this.lineOfBusiness == moduleUpdateFailureEvent.lineOfBusiness && Intrinsics.m123810e(this.errors, moduleUpdateFailureEvent.errors) && Intrinsics.m123810e(this.reason, moduleUpdateFailureEvent.reason) && Intrinsics.m123810e(this.values, moduleUpdateFailureEvent.values);
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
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
    public final String getReason() {
        return this.reason;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    @NotNull
    public final Map<String, String> getValues() {
        return this.values;
    }

    public int hashCode() {
        return (((((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.errors.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.values.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModuleUpdateFailureEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", errors=" + this.errors + ", reason=" + this.reason + ", values=" + this.values + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleUpdateFailureEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, @NotNull List<String> errors, @NotNull String reason, @NotNull Map<String, String> values) {
        super(false, false, 3, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(values, "values");
        this.moduleName = moduleName;
        this.type = type;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.errors = errors;
        this.reason = reason;
        this.values = values;
    }
}

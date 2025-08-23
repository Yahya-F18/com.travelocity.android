package f92;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceCheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u0013R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b.\u0010\u0013R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lf92/e;", "Lf92/c;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "orderId", "", "errors", "reason", "", "moduleLoadFailureRetryCount", "statusCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "getType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getCheckoutSessionId", "e", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", PhoneLaunchActivity.TAG, "getOrderId", "g", "Ljava/util/List;", "getErrors", "()Ljava/util/List;", "h", "getReason", "i", "I", "getModuleLoadFailureRetryCount", "j", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModuleErrorEvent extends AbstractC26618c {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String orderId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> errors;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reason;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int moduleLoadFailureRetryCount;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer statusCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModuleErrorEvent(String str, String str2, String str3, String str4, xx1 xx1Var, String str5, List list, String str6, int i14, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8 = (i15 & 2) != 0 ? "default" : str2;
        if ((i15 & 4) != 0) {
            str7 = str + "_module_error";
        } else {
            str7 = str3;
        }
        this(str, str8, str7, str4, xx1Var, (i15 & 32) != 0 ? null : str5, list, str6, (i15 & 256) != 0 ? 0 : i14, (i15 & 512) != 0 ? -1 : num);
    }

    @Override // f92.AbstractC26618c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleErrorEvent)) {
            return false;
        }
        ModuleErrorEvent moduleErrorEvent = (ModuleErrorEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleErrorEvent.moduleName) && Intrinsics.m123810e(this.type, moduleErrorEvent.type) && Intrinsics.m123810e(this.message, moduleErrorEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleErrorEvent.checkoutSessionId) && this.lineOfBusiness == moduleErrorEvent.lineOfBusiness && Intrinsics.m123810e(this.orderId, moduleErrorEvent.orderId) && Intrinsics.m123810e(this.errors, moduleErrorEvent.errors) && Intrinsics.m123810e(this.reason, moduleErrorEvent.reason) && this.moduleLoadFailureRetryCount == moduleErrorEvent.moduleLoadFailureRetryCount && Intrinsics.m123810e(this.statusCode, moduleErrorEvent.statusCode);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31;
        String str = this.orderId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errors.hashCode()) * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.moduleLoadFailureRetryCount)) * 31;
        Integer num = this.statusCode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModuleErrorEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", orderId=" + this.orderId + ", errors=" + this.errors + ", reason=" + this.reason + ", moduleLoadFailureRetryCount=" + this.moduleLoadFailureRetryCount + ", statusCode=" + this.statusCode + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleErrorEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, String str, @NotNull List<String> errors, @NotNull String reason, int i14, Integer num) {
        super(null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.moduleName = moduleName;
        this.type = type;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.orderId = str;
        this.errors = errors;
        this.reason = reason;
        this.moduleLoadFailureRetryCount = i14;
        this.statusCode = num;
    }
}

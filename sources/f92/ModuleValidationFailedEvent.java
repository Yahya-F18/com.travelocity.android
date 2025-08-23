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
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0013R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010\u0011¨\u0006."}, m122960d2 = {"Lf92/m;", "Lf92/c;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "errorCount", "", "errorFields", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ILjava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "getType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getCheckoutSessionId", "e", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", PhoneLaunchActivity.TAG, "I", "getErrorCount", "g", "Ljava/util/List;", "getErrorFields", "()Ljava/util/List;", "h", "getReason", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModuleValidationFailedEvent extends AbstractC26618c {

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
    public final int errorCount;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> errorFields;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reason;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModuleValidationFailedEvent(String str, String str2, String str3, String str4, xx1 xx1Var, int i14, List list, String str5, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i15 & 2) != 0 ? "default" : str2;
        if ((i15 & 4) != 0) {
            str3 = str + "_module_client_side_validation_failed";
        }
        this(str, str6, str3, str4, xx1Var, i14, list, (i15 & 128) != 0 ? "Client side validation failed" : str5);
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
        if (!(other instanceof ModuleValidationFailedEvent)) {
            return false;
        }
        ModuleValidationFailedEvent moduleValidationFailedEvent = (ModuleValidationFailedEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleValidationFailedEvent.moduleName) && Intrinsics.m123810e(this.type, moduleValidationFailedEvent.type) && Intrinsics.m123810e(this.message, moduleValidationFailedEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleValidationFailedEvent.checkoutSessionId) && this.lineOfBusiness == moduleValidationFailedEvent.lineOfBusiness && this.errorCount == moduleValidationFailedEvent.errorCount && Intrinsics.m123810e(this.errorFields, moduleValidationFailedEvent.errorFields) && Intrinsics.m123810e(this.reason, moduleValidationFailedEvent.reason);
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
        super(null);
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

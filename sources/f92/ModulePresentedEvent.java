package f92;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceCheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lf92/i;", "Lf92/c;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "orderId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "getType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getCheckoutSessionId", "e", "getOrderId", PhoneLaunchActivity.TAG, "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModulePresentedEvent extends AbstractC26618c {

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
    public final String orderId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModulePresentedEvent(String str, String str2, String str3, String str4, String str5, xx1 xx1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i14 & 2) != 0 ? "default" : str2;
        if ((i14 & 4) != 0) {
            str3 = str + "_module_presented";
        }
        this(str, str6, str3, str4, (i14 & 16) != 0 ? null : str5, xx1Var);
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
        if (!(other instanceof ModulePresentedEvent)) {
            return false;
        }
        ModulePresentedEvent modulePresentedEvent = (ModulePresentedEvent) other;
        return Intrinsics.m123810e(this.moduleName, modulePresentedEvent.moduleName) && Intrinsics.m123810e(this.type, modulePresentedEvent.type) && Intrinsics.m123810e(this.message, modulePresentedEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, modulePresentedEvent.checkoutSessionId) && Intrinsics.m123810e(this.orderId, modulePresentedEvent.orderId) && this.lineOfBusiness == modulePresentedEvent.lineOfBusiness;
    }

    public int hashCode() {
        int iHashCode = ((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31;
        String str = this.orderId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.lineOfBusiness.hashCode();
    }

    @NotNull
    public String toString() {
        return "ModulePresentedEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", orderId=" + this.orderId + ", lineOfBusiness=" + this.lineOfBusiness + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModulePresentedEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, String str, @NotNull xx1 lineOfBusiness) {
        super(null);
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
        this.lineOfBusiness = lineOfBusiness;
    }
}

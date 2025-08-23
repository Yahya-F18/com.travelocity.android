package jm1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0016\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u000e¨\u0006&"}, m122960d2 = {"Ljm1/a2;", "", "", "moduleName", "Ljm1/n1;", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "errorMessage", "", "throwable", "additionalInformation", "bookingIdentifier", "<init>", "(Ljava/lang/String;Ljm1/n1;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "Ljm1/n1;", "getOperationName", "()Ljm1/n1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "e", "Ljava/lang/Object;", "()Ljava/lang/Object;", PhoneLaunchActivity.TAG, "getBookingIdentifier", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.a2, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class UpdateSignalPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC37258n1 operationName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Throwable throwable;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Object additionalInformation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bookingIdentifier;

    public UpdateSignalPayload(@NotNull String moduleName, @NotNull EnumC37258n1 operationName, String str, Throwable th4, Object obj, @NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        this.moduleName = moduleName;
        this.operationName = operationName;
        this.errorMessage = str;
        this.throwable = th4;
        this.additionalInformation = obj;
        this.bookingIdentifier = bookingIdentifier;
    }

    /* renamed from: a, reason: from getter */
    public final Object getAdditionalInformation() {
        return this.additionalInformation;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateSignalPayload)) {
            return false;
        }
        UpdateSignalPayload updateSignalPayload = (UpdateSignalPayload) other;
        return Intrinsics.m123810e(this.moduleName, updateSignalPayload.moduleName) && this.operationName == updateSignalPayload.operationName && Intrinsics.m123810e(this.errorMessage, updateSignalPayload.errorMessage) && Intrinsics.m123810e(this.throwable, updateSignalPayload.throwable) && Intrinsics.m123810e(this.additionalInformation, updateSignalPayload.additionalInformation) && Intrinsics.m123810e(this.bookingIdentifier, updateSignalPayload.bookingIdentifier);
    }

    public int hashCode() {
        int iHashCode = ((this.moduleName.hashCode() * 31) + this.operationName.hashCode()) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th4 = this.throwable;
        int iHashCode3 = (iHashCode2 + (th4 == null ? 0 : th4.hashCode())) * 31;
        Object obj = this.additionalInformation;
        return ((iHashCode3 + (obj != null ? obj.hashCode() : 0)) * 31) + this.bookingIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateSignalPayload(moduleName=" + this.moduleName + ", operationName=" + this.operationName + ", errorMessage=" + this.errorMessage + ", throwable=" + this.throwable + ", additionalInformation=" + this.additionalInformation + ", bookingIdentifier=" + this.bookingIdentifier + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UpdateSignalPayload(String str, EnumC37258n1 enumC37258n1, String str2, Throwable th4, Object obj, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj2;
        String str4;
        String str5;
        Throwable th5;
        String str6;
        str = (i14 & 1) != 0 ? "" : str;
        str2 = (i14 & 4) != 0 ? null : str2;
        th4 = (i14 & 8) != 0 ? null : th4;
        if ((i14 & 16) != 0) {
            obj2 = null;
            str5 = str2;
            str4 = str3;
            str6 = str;
            th5 = th4;
        } else {
            obj2 = obj;
            str4 = str3;
            str5 = str2;
            th5 = th4;
            str6 = str;
        }
        this(str6, enumC37258n1, str5, th5, obj2, str4);
    }
}

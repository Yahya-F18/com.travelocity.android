package f92;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceCheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0081\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0014¨\u00062"}, m122960d2 = {"Lf92/g;", "Lf92/c;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "didRetryModuleLoad", "", "statusCode", "exceptionType", "moduleLoadRetryCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZLjava/lang/Integer;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "getType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getCheckoutSessionId", "e", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", PhoneLaunchActivity.TAG, "Z", "getDidRetryModuleLoad", "()Z", "g", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "h", "getExceptionType", "i", "I", "getModuleLoadRetryCount", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModuleLoadRetryEvent extends AbstractC26618c {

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
    public final boolean didRetryModuleLoad;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Integer statusCode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String exceptionType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int moduleLoadRetryCount;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ModuleLoadRetryEvent(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, md0.xx1 r15, boolean r16, java.lang.Integer r17, java.lang.String r18, int r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 4
            if (r1 == 0) goto L17
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r11)
            java.lang.String r1 = "_module_load_retry"
            r13.append(r1)
            java.lang.String r13 = r13.toString()
        L17:
            r3 = r13
            r13 = r0 & 32
            r1 = 0
            if (r13 == 0) goto L1f
            r6 = r1
            goto L21
        L1f:
            r6 = r16
        L21:
            r13 = r0 & 64
            if (r13 == 0) goto L2c
            r13 = -1
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r7 = r13
            goto L2e
        L2c:
            r7 = r17
        L2e:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L3b
            r9 = r1
            r0 = r10
            r2 = r12
            r4 = r14
            r5 = r15
            r8 = r18
            r1 = r11
            goto L44
        L3b:
            r9 = r19
            r0 = r10
            r1 = r11
            r2 = r12
            r4 = r14
            r5 = r15
            r8 = r18
        L44:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.ModuleLoadRetryEvent.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md0.xx1, boolean, java.lang.Integer, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
        if (!(other instanceof ModuleLoadRetryEvent)) {
            return false;
        }
        ModuleLoadRetryEvent moduleLoadRetryEvent = (ModuleLoadRetryEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleLoadRetryEvent.moduleName) && Intrinsics.m123810e(this.type, moduleLoadRetryEvent.type) && Intrinsics.m123810e(this.message, moduleLoadRetryEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleLoadRetryEvent.checkoutSessionId) && this.lineOfBusiness == moduleLoadRetryEvent.lineOfBusiness && this.didRetryModuleLoad == moduleLoadRetryEvent.didRetryModuleLoad && Intrinsics.m123810e(this.statusCode, moduleLoadRetryEvent.statusCode) && Intrinsics.m123810e(this.exceptionType, moduleLoadRetryEvent.exceptionType) && this.moduleLoadRetryCount == moduleLoadRetryEvent.moduleLoadRetryCount;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + Boolean.hashCode(this.didRetryModuleLoad)) * 31;
        Integer num = this.statusCode;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.exceptionType.hashCode()) * 31) + Integer.hashCode(this.moduleLoadRetryCount);
    }

    @NotNull
    public String toString() {
        return "ModuleLoadRetryEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", didRetryModuleLoad=" + this.didRetryModuleLoad + ", statusCode=" + this.statusCode + ", exceptionType=" + this.exceptionType + ", moduleLoadRetryCount=" + this.moduleLoadRetryCount + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleLoadRetryEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean z14, Integer num, @NotNull String exceptionType, int i14) {
        super(null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        this.moduleName = moduleName;
        this.type = type;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.didRetryModuleLoad = z14;
        this.statusCode = num;
        this.exceptionType = exceptionType;
        this.moduleLoadRetryCount = i14;
    }
}

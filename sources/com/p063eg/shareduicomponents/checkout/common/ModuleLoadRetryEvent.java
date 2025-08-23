package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010\u001aJv\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0013J\u0010\u0010$\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b$\u0010\u001fJ\u001a\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b4\u0010\u0013R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b\u000f\u0010\u001a¨\u00067"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleLoadRetryEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "didRetryModuleLoad", "", "statusCode", "exceptionType", "moduleLoadRetryCount", "isBigBatchView", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZLjava/lang/Integer;Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/xx1;", "component6", "()Z", "component7", "()Ljava/lang/Integer;", "component8", "component9", "()I", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZLjava/lang/Integer;Ljava/lang/String;IZ)Lcom/eg/shareduicomponents/checkout/common/ModuleLoadRetryEvent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "Z", "getDidRetryModuleLoad", "Ljava/lang/Integer;", "getStatusCode", "getExceptionType", "I", "getModuleLoadRetryCount", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleLoadRetryEvent extends AbstractC9032a {
    public static final int $stable = 0;

    @NotNull
    private final String checkoutSessionId;
    private final boolean didRetryModuleLoad;

    @NotNull
    private final String exceptionType;
    private final boolean isBigBatchView;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;
    private final int moduleLoadRetryCount;

    @NotNull
    private final String moduleName;
    private final Integer statusCode;

    @NotNull
    private final String type;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ModuleLoadRetryEvent(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, md0.xx1 r18, boolean r19, java.lang.Integer r20, java.lang.String r21, int r22, boolean r23, int r24, kotlin.jvm.internal.DefaultConstructorMarker r25) {
        /*
            r13 = this;
            r0 = r24
            r1 = r0 & 4
            if (r1 == 0) goto L19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r14)
            java.lang.String r2 = "_module_load_retry"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r5 = r1
            goto L1b
        L19:
            r5 = r16
        L1b:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L22
            r8 = r2
            goto L24
        L22:
            r8 = r19
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2f
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r9 = r1
            goto L31
        L2f:
            r9 = r20
        L31:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L37
            r11 = r2
            goto L39
        L37:
            r11 = r22
        L39:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L48
            r12 = r2
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r10 = r21
            r2 = r13
            goto L53
        L48:
            r12 = r23
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r10 = r21
        L53:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.checkout.common.ModuleLoadRetryEvent.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md0.xx1, boolean, java.lang.Integer, java.lang.String, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ ModuleLoadRetryEvent copy$default(ModuleLoadRetryEvent moduleLoadRetryEvent, String str, String str2, String str3, String str4, xx1 xx1Var, boolean z14, Integer num, String str5, int i14, boolean z15, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = moduleLoadRetryEvent.moduleName;
        }
        if ((i15 & 2) != 0) {
            str2 = moduleLoadRetryEvent.type;
        }
        if ((i15 & 4) != 0) {
            str3 = moduleLoadRetryEvent.message;
        }
        if ((i15 & 8) != 0) {
            str4 = moduleLoadRetryEvent.checkoutSessionId;
        }
        if ((i15 & 16) != 0) {
            xx1Var = moduleLoadRetryEvent.lineOfBusiness;
        }
        if ((i15 & 32) != 0) {
            z14 = moduleLoadRetryEvent.didRetryModuleLoad;
        }
        if ((i15 & 64) != 0) {
            num = moduleLoadRetryEvent.statusCode;
        }
        if ((i15 & 128) != 0) {
            str5 = moduleLoadRetryEvent.exceptionType;
        }
        if ((i15 & 256) != 0) {
            i14 = moduleLoadRetryEvent.moduleLoadRetryCount;
        }
        if ((i15 & 512) != 0) {
            z15 = moduleLoadRetryEvent.isBigBatchView;
        }
        int i16 = i14;
        boolean z16 = z15;
        Integer num2 = num;
        String str6 = str5;
        xx1 xx1Var2 = xx1Var;
        boolean z17 = z14;
        return moduleLoadRetryEvent.copy(str, str2, str3, str4, xx1Var2, z17, num2, str6, i16, z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsBigBatchView() {
        return this.isBigBatchView;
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
    public final boolean getDidRetryModuleLoad() {
        return this.didRetryModuleLoad;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getExceptionType() {
        return this.exceptionType;
    }

    /* renamed from: component9, reason: from getter */
    public final int getModuleLoadRetryCount() {
        return this.moduleLoadRetryCount;
    }

    @NotNull
    public final ModuleLoadRetryEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean didRetryModuleLoad, Integer statusCode, @NotNull String exceptionType, int moduleLoadRetryCount, boolean isBigBatchView) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        return new ModuleLoadRetryEvent(moduleName, type, message, checkoutSessionId, lineOfBusiness, didRetryModuleLoad, statusCode, exceptionType, moduleLoadRetryCount, isBigBatchView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleLoadRetryEvent)) {
            return false;
        }
        ModuleLoadRetryEvent moduleLoadRetryEvent = (ModuleLoadRetryEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleLoadRetryEvent.moduleName) && Intrinsics.m123810e(this.type, moduleLoadRetryEvent.type) && Intrinsics.m123810e(this.message, moduleLoadRetryEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleLoadRetryEvent.checkoutSessionId) && this.lineOfBusiness == moduleLoadRetryEvent.lineOfBusiness && this.didRetryModuleLoad == moduleLoadRetryEvent.didRetryModuleLoad && Intrinsics.m123810e(this.statusCode, moduleLoadRetryEvent.statusCode) && Intrinsics.m123810e(this.exceptionType, moduleLoadRetryEvent.exceptionType) && this.moduleLoadRetryCount == moduleLoadRetryEvent.moduleLoadRetryCount && this.isBigBatchView == moduleLoadRetryEvent.isBigBatchView;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    public final boolean getDidRetryModuleLoad() {
        return this.didRetryModuleLoad;
    }

    @NotNull
    public final String getExceptionType() {
        return this.exceptionType;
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

    public final int getModuleLoadRetryCount() {
        return this.moduleLoadRetryCount;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getModuleName() {
        return this.moduleName;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + Boolean.hashCode(this.didRetryModuleLoad)) * 31;
        Integer num = this.statusCode;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.exceptionType.hashCode()) * 31) + Integer.hashCode(this.moduleLoadRetryCount)) * 31) + Boolean.hashCode(this.isBigBatchView);
    }

    public final boolean isBigBatchView() {
        return this.isBigBatchView;
    }

    @NotNull
    public String toString() {
        return "ModuleLoadRetryEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", didRetryModuleLoad=" + this.didRetryModuleLoad + ", statusCode=" + this.statusCode + ", exceptionType=" + this.exceptionType + ", moduleLoadRetryCount=" + this.moduleLoadRetryCount + ", isBigBatchView=" + this.isBigBatchView + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleLoadRetryEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean z14, Integer num, @NotNull String exceptionType, int i14, boolean z15) {
        super(false, false, 3, null);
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
        this.isBigBatchView = z15;
    }
}

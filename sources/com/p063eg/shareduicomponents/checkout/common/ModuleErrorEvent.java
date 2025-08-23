package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0088\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0015J\u0010\u0010(\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b(\u0010 J\u001a\u0010+\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b0\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b4\u0010\u0015R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b7\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b;\u0010\"R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\b\u0011\u0010$¨\u0006="}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleErrorEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "orderId", "", "errors", "reason", "", "moduleLoadFailureRetryCount", "statusCode", "", "isBigBatchView", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/Integer;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/xx1;", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "()I", "component10", "()Ljava/lang/Integer;", "component11", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/Integer;Z)Lcom/eg/shareduicomponents/checkout/common/ModuleErrorEvent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "getOrderId", "Ljava/util/List;", "getErrors", "getReason", "I", "getModuleLoadFailureRetryCount", "Ljava/lang/Integer;", "getStatusCode", "Z", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleErrorEvent extends AbstractC9032a {
    public static final int $stable = 8;

    @NotNull
    private final String checkoutSessionId;

    @NotNull
    private final List<String> errors;
    private final boolean isBigBatchView;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;
    private final int moduleLoadFailureRetryCount;

    @NotNull
    private final String moduleName;
    private final String orderId;

    @NotNull
    private final String reason;
    private final Integer statusCode;

    @NotNull
    private final String type;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ModuleErrorEvent(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, md0.xx1 r19, java.lang.String r20, java.util.List r21, java.lang.String r22, int r23, java.lang.Integer r24, boolean r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r14 = this;
            r0 = r26
            r1 = r0 & 2
            if (r1 == 0) goto La
            java.lang.String r1 = "default"
            r4 = r1
            goto Lc
        La:
            r4 = r16
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L23
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r15)
            java.lang.String r2 = "_module_error"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r5 = r1
            goto L25
        L23:
            r5 = r17
        L25:
            r1 = r0 & 32
            if (r1 == 0) goto L2c
            r1 = 0
            r8 = r1
            goto L2e
        L2c:
            r8 = r20
        L2e:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 0
            if (r1 == 0) goto L35
            r11 = r2
            goto L37
        L35:
            r11 = r23
        L37:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L42
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12 = r1
            goto L44
        L42:
            r12 = r24
        L44:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L54
            r13 = r2
            r3 = r15
            r6 = r18
            r7 = r19
            r9 = r21
            r10 = r22
            r2 = r14
            goto L60
        L54:
            r13 = r25
            r2 = r14
            r3 = r15
            r6 = r18
            r7 = r19
            r9 = r21
            r10 = r22
        L60:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.checkout.common.ModuleErrorEvent.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md0.xx1, java.lang.String, java.util.List, java.lang.String, int, java.lang.Integer, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ ModuleErrorEvent copy$default(ModuleErrorEvent moduleErrorEvent, String str, String str2, String str3, String str4, xx1 xx1Var, String str5, List list, String str6, int i14, Integer num, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = moduleErrorEvent.moduleName;
        }
        if ((i15 & 2) != 0) {
            str2 = moduleErrorEvent.type;
        }
        if ((i15 & 4) != 0) {
            str3 = moduleErrorEvent.message;
        }
        if ((i15 & 8) != 0) {
            str4 = moduleErrorEvent.checkoutSessionId;
        }
        if ((i15 & 16) != 0) {
            xx1Var = moduleErrorEvent.lineOfBusiness;
        }
        if ((i15 & 32) != 0) {
            str5 = moduleErrorEvent.orderId;
        }
        if ((i15 & 64) != 0) {
            list = moduleErrorEvent.errors;
        }
        if ((i15 & 128) != 0) {
            str6 = moduleErrorEvent.reason;
        }
        if ((i15 & 256) != 0) {
            i14 = moduleErrorEvent.moduleLoadFailureRetryCount;
        }
        if ((i15 & 512) != 0) {
            num = moduleErrorEvent.statusCode;
        }
        if ((i15 & 1024) != 0) {
            z14 = moduleErrorEvent.isBigBatchView;
        }
        Integer num2 = num;
        boolean z15 = z14;
        String str7 = str6;
        int i16 = i14;
        String str8 = str5;
        List list2 = list;
        xx1 xx1Var2 = xx1Var;
        String str9 = str3;
        return moduleErrorEvent.copy(str, str2, str9, str4, xx1Var2, str8, list2, str7, i16, num2, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* renamed from: component11, reason: from getter */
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
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final List<String> component7() {
        return this.errors;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* renamed from: component9, reason: from getter */
    public final int getModuleLoadFailureRetryCount() {
        return this.moduleLoadFailureRetryCount;
    }

    @NotNull
    public final ModuleErrorEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, String orderId, @NotNull List<String> errors, @NotNull String reason, int moduleLoadFailureRetryCount, Integer statusCode, boolean isBigBatchView) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new ModuleErrorEvent(moduleName, type, message, checkoutSessionId, lineOfBusiness, orderId, errors, reason, moduleLoadFailureRetryCount, statusCode, isBigBatchView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleErrorEvent)) {
            return false;
        }
        ModuleErrorEvent moduleErrorEvent = (ModuleErrorEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleErrorEvent.moduleName) && Intrinsics.m123810e(this.type, moduleErrorEvent.type) && Intrinsics.m123810e(this.message, moduleErrorEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleErrorEvent.checkoutSessionId) && this.lineOfBusiness == moduleErrorEvent.lineOfBusiness && Intrinsics.m123810e(this.orderId, moduleErrorEvent.orderId) && Intrinsics.m123810e(this.errors, moduleErrorEvent.errors) && Intrinsics.m123810e(this.reason, moduleErrorEvent.reason) && this.moduleLoadFailureRetryCount == moduleErrorEvent.moduleLoadFailureRetryCount && Intrinsics.m123810e(this.statusCode, moduleErrorEvent.statusCode) && this.isBigBatchView == moduleErrorEvent.isBigBatchView;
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

    public final int getModuleLoadFailureRetryCount() {
        return this.moduleLoadFailureRetryCount;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getModuleName() {
        return this.moduleName;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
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
        int iHashCode = ((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31;
        String str = this.orderId;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errors.hashCode()) * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.moduleLoadFailureRetryCount)) * 31;
        Integer num = this.statusCode;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.isBigBatchView);
    }

    public final boolean isBigBatchView() {
        return this.isBigBatchView;
    }

    @NotNull
    public String toString() {
        return "ModuleErrorEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", orderId=" + this.orderId + ", errors=" + this.errors + ", reason=" + this.reason + ", moduleLoadFailureRetryCount=" + this.moduleLoadFailureRetryCount + ", statusCode=" + this.statusCode + ", isBigBatchView=" + this.isBigBatchView + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleErrorEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, String str, @NotNull List<String> errors, @NotNull String reason, int i14, Integer num, boolean z14) {
        super(false, false, 3, null);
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
        this.isBigBatchView = z14;
    }
}

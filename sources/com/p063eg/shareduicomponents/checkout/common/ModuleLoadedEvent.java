package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import jm1.EnumC37213c0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0010\u0010!\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u008a\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0017J\u0010\u0010+\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b+\u0010&J\u001a\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b3\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b4\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b8\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b9\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b:\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b<\u0010\"R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b>\u0010$R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010&R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b\u0013\u0010\u001e¨\u0006A"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ModuleLoadedEvent;", "Lcom/eg/shareduicomponents/checkout/common/a;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "moduleHasValidationStep", "paymentNoCPMView", "orderId", "", "moduleLoadTime", "Ljm1/c0;", "dataSource", "", "moduleLoadFailureRetryCount", "isBigBatchView", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZZLjava/lang/String;JLjm1/c0;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/xx1;", "component6", "()Z", "component7", "component8", "component9", "()J", "component10", "()Ljm1/c0;", "component11", "()I", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZZLjava/lang/String;JLjm1/c0;IZ)Lcom/eg/shareduicomponents/checkout/common/ModuleLoadedEvent;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getModuleName", "getType", "getMessage", "getCheckoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "Z", "getModuleHasValidationStep", "getPaymentNoCPMView", "getOrderId", "J", "getModuleLoadTime", "Ljm1/c0;", "getDataSource", "I", "getModuleLoadFailureRetryCount", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ModuleLoadedEvent extends AbstractC9032a {
    public static final int $stable = 0;

    @NotNull
    private final String checkoutSessionId;

    @InterfaceC55851c("data_source")
    @NotNull
    private final EnumC37213c0 dataSource;
    private final boolean isBigBatchView;

    @NotNull
    private final xx1 lineOfBusiness;

    @NotNull
    private final String message;
    private final boolean moduleHasValidationStep;
    private final int moduleLoadFailureRetryCount;

    @InterfaceC55851c("module_load_time")
    private final long moduleLoadTime;

    @NotNull
    private final String moduleName;
    private final String orderId;
    private final boolean paymentNoCPMView;

    @NotNull
    private final String type;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ModuleLoadedEvent(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, md0.xx1 r21, boolean r22, boolean r23, java.lang.String r24, long r25, jm1.EnumC37213c0 r27, int r28, boolean r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r16 = this;
            r0 = r30
            r1 = r0 & 2
            if (r1 == 0) goto La
            java.lang.String r1 = "default"
            r4 = r1
            goto Lc
        La:
            r4 = r18
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r3 = r17
            r1.append(r3)
            java.lang.String r2 = "_module_loaded"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r5 = r1
            goto L29
        L25:
            r3 = r17
            r5 = r19
        L29:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L30
            r8 = r2
            goto L32
        L30:
            r8 = r22
        L32:
            r1 = r0 & 64
            if (r1 == 0) goto L38
            r9 = r2
            goto L3a
        L38:
            r9 = r23
        L3a:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L41
            r1 = 0
            r10 = r1
            goto L43
        L41:
            r10 = r24
        L43:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L49
            r14 = r2
            goto L4b
        L49:
            r14 = r28
        L4b:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L5b
            r15 = r2
            r6 = r20
            r7 = r21
            r11 = r25
            r13 = r27
            r2 = r16
            goto L67
        L5b:
            r15 = r29
            r2 = r16
            r6 = r20
            r7 = r21
            r11 = r25
            r13 = r27
        L67:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.checkout.common.ModuleLoadedEvent.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md0.xx1, boolean, boolean, java.lang.String, long, jm1.c0, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ ModuleLoadedEvent copy$default(ModuleLoadedEvent moduleLoadedEvent, String str, String str2, String str3, String str4, xx1 xx1Var, boolean z14, boolean z15, String str5, long j14, EnumC37213c0 enumC37213c0, int i14, boolean z16, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = moduleLoadedEvent.moduleName;
        }
        return moduleLoadedEvent.copy(str, (i15 & 2) != 0 ? moduleLoadedEvent.type : str2, (i15 & 4) != 0 ? moduleLoadedEvent.message : str3, (i15 & 8) != 0 ? moduleLoadedEvent.checkoutSessionId : str4, (i15 & 16) != 0 ? moduleLoadedEvent.lineOfBusiness : xx1Var, (i15 & 32) != 0 ? moduleLoadedEvent.moduleHasValidationStep : z14, (i15 & 64) != 0 ? moduleLoadedEvent.paymentNoCPMView : z15, (i15 & 128) != 0 ? moduleLoadedEvent.orderId : str5, (i15 & 256) != 0 ? moduleLoadedEvent.moduleLoadTime : j14, (i15 & 512) != 0 ? moduleLoadedEvent.dataSource : enumC37213c0, (i15 & 1024) != 0 ? moduleLoadedEvent.moduleLoadFailureRetryCount : i14, (i15 & 2048) != 0 ? moduleLoadedEvent.isBigBatchView : z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final EnumC37213c0 getDataSource() {
        return this.dataSource;
    }

    /* renamed from: component11, reason: from getter */
    public final int getModuleLoadFailureRetryCount() {
        return this.moduleLoadFailureRetryCount;
    }

    /* renamed from: component12, reason: from getter */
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
    public final boolean getModuleHasValidationStep() {
        return this.moduleHasValidationStep;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getPaymentNoCPMView() {
        return this.paymentNoCPMView;
    }

    /* renamed from: component8, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component9, reason: from getter */
    public final long getModuleLoadTime() {
        return this.moduleLoadTime;
    }

    @NotNull
    public final ModuleLoadedEvent copy(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean moduleHasValidationStep, boolean paymentNoCPMView, String orderId, long moduleLoadTime, @NotNull EnumC37213c0 dataSource, int moduleLoadFailureRetryCount, boolean isBigBatchView) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return new ModuleLoadedEvent(moduleName, type, message, checkoutSessionId, lineOfBusiness, moduleHasValidationStep, paymentNoCPMView, orderId, moduleLoadTime, dataSource, moduleLoadFailureRetryCount, isBigBatchView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleLoadedEvent)) {
            return false;
        }
        ModuleLoadedEvent moduleLoadedEvent = (ModuleLoadedEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleLoadedEvent.moduleName) && Intrinsics.m123810e(this.type, moduleLoadedEvent.type) && Intrinsics.m123810e(this.message, moduleLoadedEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleLoadedEvent.checkoutSessionId) && this.lineOfBusiness == moduleLoadedEvent.lineOfBusiness && this.moduleHasValidationStep == moduleLoadedEvent.moduleHasValidationStep && this.paymentNoCPMView == moduleLoadedEvent.paymentNoCPMView && Intrinsics.m123810e(this.orderId, moduleLoadedEvent.orderId) && this.moduleLoadTime == moduleLoadedEvent.moduleLoadTime && this.dataSource == moduleLoadedEvent.dataSource && this.moduleLoadFailureRetryCount == moduleLoadedEvent.moduleLoadFailureRetryCount && this.isBigBatchView == moduleLoadedEvent.isBigBatchView;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
    public final EnumC37213c0 getDataSource() {
        return this.dataSource;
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

    public final boolean getModuleHasValidationStep() {
        return this.moduleHasValidationStep;
    }

    public final int getModuleLoadFailureRetryCount() {
        return this.moduleLoadFailureRetryCount;
    }

    public final long getModuleLoadTime() {
        return this.moduleLoadTime;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getModuleName() {
        return this.moduleName;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final boolean getPaymentNoCPMView() {
        return this.paymentNoCPMView;
    }

    @Override // com.p063eg.shareduicomponents.checkout.common.AbstractC9032a
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + Boolean.hashCode(this.moduleHasValidationStep)) * 31) + Boolean.hashCode(this.paymentNoCPMView)) * 31;
        String str = this.orderId;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.moduleLoadTime)) * 31) + this.dataSource.hashCode()) * 31) + Integer.hashCode(this.moduleLoadFailureRetryCount)) * 31) + Boolean.hashCode(this.isBigBatchView);
    }

    public final boolean isBigBatchView() {
        return this.isBigBatchView;
    }

    @NotNull
    public String toString() {
        return "ModuleLoadedEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", moduleHasValidationStep=" + this.moduleHasValidationStep + ", paymentNoCPMView=" + this.paymentNoCPMView + ", orderId=" + this.orderId + ", moduleLoadTime=" + this.moduleLoadTime + ", dataSource=" + this.dataSource + ", moduleLoadFailureRetryCount=" + this.moduleLoadFailureRetryCount + ", isBigBatchView=" + this.isBigBatchView + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleLoadedEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean z14, boolean z15, String str, long j14, @NotNull EnumC37213c0 dataSource, int i14, boolean z16) {
        super(false, false, 3, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.moduleName = moduleName;
        this.type = type;
        this.message = message;
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.moduleHasValidationStep = z14;
        this.paymentNoCPMView = z15;
        this.orderId = str;
        this.moduleLoadTime = j14;
        this.dataSource = dataSource;
        this.moduleLoadFailureRetryCount = i14;
        this.isBigBatchView = z16;
    }
}

package f92;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceCheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b#\b\u0081\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u0018¨\u0006<"}, m122960d2 = {"Lf92/h;", "Lf92/c;", "", "moduleName", "type", GrowthMobileProviderImpl.MESSAGE, "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "moduleHasValidationStep", "paymentNoCPMView", "orderId", "", "moduleLoadTime", "Lf92/b;", "dataSource", "", "moduleLoadFailureRetryCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZZLjava/lang/String;JLf92/b;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getModuleName", "b", "getType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getCheckoutSessionId", "e", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", PhoneLaunchActivity.TAG, "Z", "getModuleHasValidationStep", "()Z", "g", "getPaymentNoCPMView", "h", "getOrderId", "i", "J", "getModuleLoadTime", "()J", "j", "Lf92/b;", "getDataSource", "()Lf92/b;", "k", "I", "getModuleLoadFailureRetryCount", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ModuleLoadedEvent extends AbstractC26618c {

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
    public final boolean moduleHasValidationStep;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean paymentNoCPMView;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String orderId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("module_load_time")
    public final long moduleLoadTime;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("data_source")
    @NotNull
    public final EnumC26617b dataSource;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int moduleLoadFailureRetryCount;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ModuleLoadedEvent(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, md0.xx1 r20, boolean r21, boolean r22, java.lang.String r23, long r24, f92.EnumC26617b r26, int r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 2
            if (r1 == 0) goto La
            java.lang.String r1 = "default"
            r4 = r1
            goto Lc
        La:
            r4 = r17
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r3 = r16
            r1.append(r3)
            java.lang.String r2 = "_module_loaded"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r5 = r1
            goto L29
        L25:
            r3 = r16
            r5 = r18
        L29:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L30
            r8 = r2
            goto L32
        L30:
            r8 = r21
        L32:
            r1 = r0 & 64
            if (r1 == 0) goto L38
            r9 = r2
            goto L3a
        L38:
            r9 = r22
        L3a:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L41
            r1 = 0
            r10 = r1
            goto L43
        L41:
            r10 = r23
        L43:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L52
            r14 = r2
            r6 = r19
            r7 = r20
            r11 = r24
            r13 = r26
            r2 = r15
            goto L5d
        L52:
            r14 = r27
            r2 = r15
            r6 = r19
            r7 = r20
            r11 = r24
            r13 = r26
        L5d:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.ModuleLoadedEvent.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, md0.xx1, boolean, boolean, java.lang.String, long, f92.b, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
        if (!(other instanceof ModuleLoadedEvent)) {
            return false;
        }
        ModuleLoadedEvent moduleLoadedEvent = (ModuleLoadedEvent) other;
        return Intrinsics.m123810e(this.moduleName, moduleLoadedEvent.moduleName) && Intrinsics.m123810e(this.type, moduleLoadedEvent.type) && Intrinsics.m123810e(this.message, moduleLoadedEvent.message) && Intrinsics.m123810e(this.checkoutSessionId, moduleLoadedEvent.checkoutSessionId) && this.lineOfBusiness == moduleLoadedEvent.lineOfBusiness && this.moduleHasValidationStep == moduleLoadedEvent.moduleHasValidationStep && this.paymentNoCPMView == moduleLoadedEvent.paymentNoCPMView && Intrinsics.m123810e(this.orderId, moduleLoadedEvent.orderId) && this.moduleLoadTime == moduleLoadedEvent.moduleLoadTime && this.dataSource == moduleLoadedEvent.dataSource && this.moduleLoadFailureRetryCount == moduleLoadedEvent.moduleLoadFailureRetryCount;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.moduleName.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode()) * 31) + this.checkoutSessionId.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + Boolean.hashCode(this.moduleHasValidationStep)) * 31) + Boolean.hashCode(this.paymentNoCPMView)) * 31;
        String str = this.orderId;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.moduleLoadTime)) * 31) + this.dataSource.hashCode()) * 31) + Integer.hashCode(this.moduleLoadFailureRetryCount);
    }

    @NotNull
    public String toString() {
        return "ModuleLoadedEvent(moduleName=" + this.moduleName + ", type=" + this.type + ", message=" + this.message + ", checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", moduleHasValidationStep=" + this.moduleHasValidationStep + ", paymentNoCPMView=" + this.paymentNoCPMView + ", orderId=" + this.orderId + ", moduleLoadTime=" + this.moduleLoadTime + ", dataSource=" + this.dataSource + ", moduleLoadFailureRetryCount=" + this.moduleLoadFailureRetryCount + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModuleLoadedEvent(@NotNull String moduleName, @NotNull String type, @NotNull String message, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, boolean z14, boolean z15, String str, long j14, @NotNull EnumC26617b dataSource, int i14) {
        super(null);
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
    }
}

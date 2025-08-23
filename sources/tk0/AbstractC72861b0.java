package tk0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jm1.EnumC37233h0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModuleState.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\t\t\n\u0006\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Ltk0/b0;", "", "", "moduleHasValidationStep", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "g", "d", PhoneLaunchActivity.TAG, "e", "Ltk0/b0$a;", "Ltk0/b0$b;", "Ltk0/b0$c;", "Ltk0/b0$d;", "Ltk0/b0$e;", "Ltk0/b0$f;", "Ltk0/b0$g;", "Ltk0/b0$h;", "Ltk0/b0$i;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.b0 */
/* loaded from: classes17.dex */
public abstract class AbstractC72861b0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean moduleHasValidationStep;

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/b0$a;", "Ltk0/b0;", "Ljm1/h0;", "type", "<init>", "(Ljm1/h0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljm1/h0;", "()Ljm1/h0;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$a, reason: from toString */
    public static final /* data */ class LoadFailure extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC37233h0 type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadFailure(@NotNull EnumC37233h0 type) {
            super(false, null);
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC37233h0 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadFailure) && this.type == ((LoadFailure) other).type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadFailure(type=" + this.type + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltk0/b0$b;", "Ltk0/b0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$b */
    public static final /* data */ class b extends AbstractC72861b0 {

        /* renamed from: b */
        @NotNull
        public static final b f293943b = new b();

        public b() {
            super(false, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1555360063;
        }

        @NotNull
        public String toString() {
            return "LoadInitiated";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/b0$c;", "Ltk0/b0;", "", "hasValidationStep", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$c, reason: from toString */
    public static final /* data */ class LoadSuccess extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public LoadSuccess(boolean z14) {
            super(z14, null);
            this.hasValidationStep = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadSuccess) && this.hasValidationStep == ((LoadSuccess) other).hasValidationStep;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "LoadSuccess(hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltk0/b0$d;", "Ltk0/b0;", "", "errorCount", "", "hasValidationStep", "<init>", "(Ljava/lang/Integer;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$d, reason: from toString */
    public static final /* data */ class ModuleValidationStateUpdate extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer errorCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public ModuleValidationStateUpdate(Integer num, boolean z14) {
            super(z14, null);
            this.errorCount = num;
            this.hasValidationStep = z14;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getErrorCount() {
            return this.errorCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModuleValidationStateUpdate)) {
                return false;
            }
            ModuleValidationStateUpdate moduleValidationStateUpdate = (ModuleValidationStateUpdate) other;
            return Intrinsics.m123810e(this.errorCount, moduleValidationStateUpdate.errorCount) && this.hasValidationStep == moduleValidationStateUpdate.hasValidationStep;
        }

        public int hashCode() {
            Integer num = this.errorCount;
            return ((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "ModuleValidationStateUpdate(errorCount=" + this.errorCount + ", hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Ltk0/b0$e;", "Ltk0/b0;", "", "errorMessage", "", "throwable", "", "additionalInformation", "", "hasValidationStep", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/Object;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getErrorMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "d", "Ljava/lang/Object;", "getAdditionalInformation", "()Ljava/lang/Object;", "e", "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$e, reason: from toString */
    public static final /* data */ class UpdateFailed extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String errorMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Throwable throwable;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Object additionalInformation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public UpdateFailed(String str, Throwable th4, Object obj, boolean z14) {
            super(z14, null);
            this.errorMessage = str;
            this.throwable = th4;
            this.additionalInformation = obj;
            this.hasValidationStep = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateFailed)) {
                return false;
            }
            UpdateFailed updateFailed = (UpdateFailed) other;
            return Intrinsics.m123810e(this.errorMessage, updateFailed.errorMessage) && Intrinsics.m123810e(this.throwable, updateFailed.throwable) && Intrinsics.m123810e(this.additionalInformation, updateFailed.additionalInformation) && this.hasValidationStep == updateFailed.hasValidationStep;
        }

        public int hashCode() {
            String str = this.errorMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Throwable th4 = this.throwable;
            int iHashCode2 = (iHashCode + (th4 == null ? 0 : th4.hashCode())) * 31;
            Object obj = this.additionalInformation;
            return ((iHashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "UpdateFailed(errorMessage=" + this.errorMessage + ", throwable=" + this.throwable + ", additionalInformation=" + this.additionalInformation + ", hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/b0$f;", "Ltk0/b0;", "", "hasValidationStep", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$f, reason: from toString */
    public static final /* data */ class UpdateSuccess extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public UpdateSuccess(boolean z14) {
            super(z14, null);
            this.hasValidationStep = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateSuccess) && this.hasValidationStep == ((UpdateSuccess) other).hasValidationStep;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "UpdateSuccess(hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ltk0/b0$g;", "Ltk0/b0;", "", "errorCount", "", "hasValidationStep", "<init>", "(Ljava/lang/Integer;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$g, reason: from toString */
    public static final /* data */ class ValidationFailure extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer errorCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public ValidationFailure(Integer num, boolean z14) {
            super(z14, null);
            this.errorCount = num;
            this.hasValidationStep = z14;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getErrorCount() {
            return this.errorCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ValidationFailure)) {
                return false;
            }
            ValidationFailure validationFailure = (ValidationFailure) other;
            return Intrinsics.m123810e(this.errorCount, validationFailure.errorCount) && this.hasValidationStep == validationFailure.hasValidationStep;
        }

        public int hashCode() {
            Integer num = this.errorCount;
            return ((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "ValidationFailure(errorCount=" + this.errorCount + ", hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/b0$h;", "Ltk0/b0;", "", "hasValidationStep", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$h, reason: from toString */
    public static final /* data */ class ValidationInitiated extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public ValidationInitiated(boolean z14) {
            super(z14, null);
            this.hasValidationStep = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidationInitiated) && this.hasValidationStep == ((ValidationInitiated) other).hasValidationStep;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "ValidationInitiated(hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    /* compiled from: ModuleState.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltk0/b0$i;", "Ltk0/b0;", "", "hasValidationStep", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Z", "getHasValidationStep", "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.b0$i, reason: from toString */
    public static final /* data */ class ValidationSuccess extends AbstractC72861b0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean hasValidationStep;

        public ValidationSuccess(boolean z14) {
            super(z14, null);
            this.hasValidationStep = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidationSuccess) && this.hasValidationStep == ((ValidationSuccess) other).hasValidationStep;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasValidationStep);
        }

        @NotNull
        public String toString() {
            return "ValidationSuccess(hasValidationStep=" + this.hasValidationStep + ")";
        }
    }

    public /* synthetic */ AbstractC72861b0(boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getModuleHasValidationStep() {
        return this.moduleHasValidationStep;
    }

    public AbstractC72861b0(boolean z14) {
        this.moduleHasValidationStep = z14;
    }
}

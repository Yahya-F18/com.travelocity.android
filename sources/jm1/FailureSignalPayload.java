package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.EGError;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Ljm1/g0;", "", "", "throwable", "", "Luz2/b;", "error", "Ljm1/h0;", "type", "<init>", "(Ljava/lang/Throwable;Ljava/util/List;Ljm1/h0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", "b", "Ljava/util/List;", "getError", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljm1/h0;", "()Ljm1/h0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.g0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class FailureSignalPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Throwable throwable;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGError> error;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC37233h0 type;

    public FailureSignalPayload(Throwable th4, @NotNull List<EGError> error, @NotNull EnumC37233h0 type) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(type, "type");
        this.throwable = th4;
        this.error = error;
        this.type = type;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC37233h0 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FailureSignalPayload)) {
            return false;
        }
        FailureSignalPayload failureSignalPayload = (FailureSignalPayload) other;
        return Intrinsics.m123810e(this.throwable, failureSignalPayload.throwable) && Intrinsics.m123810e(this.error, failureSignalPayload.error) && this.type == failureSignalPayload.type;
    }

    public int hashCode() {
        Throwable th4 = this.throwable;
        return ((((th4 == null ? 0 : th4.hashCode()) * 31) + this.error.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "FailureSignalPayload(throwable=" + this.throwable + ", error=" + this.error + ", type=" + this.type + ")";
    }

    public /* synthetic */ FailureSignalPayload(Throwable th4, List list, EnumC37233h0 enumC37233h0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : th4, list, enumC37233h0);
    }
}

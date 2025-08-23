package com.p063eg.shareduicomponents.identity.atos;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ATOError.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/atos/CancellationError;", "Lcom/eg/shareduicomponents/identity/atos/ATOError;", "", "type", "errorMessage", "", "statusCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getType", "g", "getErrorMessage", "h", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class CancellationError extends ATOError {

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String type;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer statusCode;

    public /* synthetic */ CancellationError(String str, String str2, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : num);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancellationError)) {
            return false;
        }
        CancellationError cancellationError = (CancellationError) other;
        return Intrinsics.m123810e(this.type, cancellationError.type) && Intrinsics.m123810e(this.errorMessage, cancellationError.errorMessage) && Intrinsics.m123810e(this.statusCode, cancellationError.statusCode);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.statusCode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "CancellationError(type=" + this.type + ", errorMessage=" + this.errorMessage + ", statusCode=" + this.statusCode + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancellationError(@NotNull String type, String str, Integer num) {
        super(str, num);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.errorMessage = str;
        this.statusCode = num;
    }
}

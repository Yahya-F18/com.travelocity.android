package com.p063eg.shareduicomponents.identity.atos;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ATOError.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/atos/ERROR;", "Lcom/eg/shareduicomponents/identity/atos/CaptchaError;", "", "errorMessage", "", "statusCode", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "h", "Ljava/lang/String;", "getErrorMessage", "i", "Ljava/lang/Integer;", "getStatusCode", "()Ljava/lang/Integer;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final /* data */ class ERROR extends CaptchaError {

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer statusCode;

    public /* synthetic */ ERROR(String str, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : num);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ERROR)) {
            return false;
        }
        ERROR error = (ERROR) other;
        return Intrinsics.m123810e(this.errorMessage, error.errorMessage) && Intrinsics.m123810e(this.statusCode, error.statusCode);
    }

    public int hashCode() {
        String str = this.errorMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.statusCode;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "ERROR(errorMessage=" + this.errorMessage + ", statusCode=" + this.statusCode + ")";
    }

    public ERROR(String str, Integer num) {
        super(str, num, null);
        this.errorMessage = str;
        this.statusCode = num;
    }
}

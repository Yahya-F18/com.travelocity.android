package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import jm1.EnumC37258n1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutException.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/ApiFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", GrowthMobileProviderImpl.MESSAGE, "Ljm1/n1;", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "", "cause", "<init>", "(Ljava/lang/String;Ljm1/n1;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getMessage", "e", "Ljm1/n1;", "getOperationName", "()Ljm1/n1;", PhoneLaunchActivity.TAG, "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ApiFailedException extends Exception {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC37258n1 operationName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Throwable cause;

    public /* synthetic */ ApiFailedException(String str, EnumC37258n1 enumC37258n1, Throwable th4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, enumC37258n1, (i14 & 4) != 0 ? null : th4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiFailedException)) {
            return false;
        }
        ApiFailedException apiFailedException = (ApiFailedException) other;
        return Intrinsics.m123810e(this.message, apiFailedException.message) && this.operationName == apiFailedException.operationName && Intrinsics.m123810e(this.cause, apiFailedException.cause);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = ((this.message.hashCode() * 31) + this.operationName.hashCode()) * 31;
        Throwable th4 = this.cause;
        return iHashCode + (th4 == null ? 0 : th4.hashCode());
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "ApiFailedException(message=" + this.message + ", operationName=" + this.operationName + ", cause=" + this.cause + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiFailedException(@NotNull String message, @NotNull EnumC37258n1 operationName, Throwable th4) {
        super(message, th4);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        this.message = message;
        this.operationName = operationName;
        this.cause = th4;
    }
}

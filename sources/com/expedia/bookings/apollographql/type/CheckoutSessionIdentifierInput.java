package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSessionIdentifierInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CheckoutSessionIdentifierInput;", "", "Lma/w0;", "", "sessionId", "<init>", "(Lma/w0;)V", "component1", "()Lma/w0;", "copy", "(Lma/w0;)Lcom/expedia/bookings/apollographql/type/CheckoutSessionIdentifierInput;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getSessionId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutSessionIdentifierInput {

    @NotNull
    private final AbstractC46506w0<String> sessionId;

    /* JADX WARN: Multi-variable type inference failed */
    public CheckoutSessionIdentifierInput() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutSessionIdentifierInput copy$default(CheckoutSessionIdentifierInput checkoutSessionIdentifierInput, AbstractC46506w0 abstractC46506w0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = checkoutSessionIdentifierInput.sessionId;
        }
        return checkoutSessionIdentifierInput.copy(abstractC46506w0);
    }

    @NotNull
    public final AbstractC46506w0<String> component1() {
        return this.sessionId;
    }

    @NotNull
    public final CheckoutSessionIdentifierInput copy(@NotNull AbstractC46506w0<String> sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new CheckoutSessionIdentifierInput(sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckoutSessionIdentifierInput) && Intrinsics.m123810e(this.sessionId, ((CheckoutSessionIdentifierInput) other).sessionId);
    }

    @NotNull
    public final AbstractC46506w0<String> getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.sessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutSessionIdentifierInput(sessionId=" + this.sessionId + ")";
    }

    public CheckoutSessionIdentifierInput(@NotNull AbstractC46506w0<String> sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.sessionId = sessionId;
    }

    public /* synthetic */ CheckoutSessionIdentifierInput(AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}

package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ma.C46493q;
import ma.C46500t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutDetails.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CheckoutDetails;", "", "<init>", "()V", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CheckoutDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final C46493q __getSession_isValidate = new C46493q.a("isValidate").m146467a();

    @NotNull
    private static final C46493q __getSession_sessionID = new C46493q.a("sessionID").m146467a();

    @NotNull
    private static final C46500t0 type = new C46500t0.a("CheckoutDetails").m146488a();

    /* compiled from: CheckoutDetails.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CheckoutDetails$Companion;", "", "<init>", "()V", "Lma/q;", "__getSession_isValidate", "Lma/q;", "get__getSession_isValidate", "()Lma/q;", "__getSession_sessionID", "get__getSession_sessionID", "Lma/t0;", "type", "Lma/t0;", "getType", "()Lma/t0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C46500t0 getType() {
            return CheckoutDetails.type;
        }

        @NotNull
        public final C46493q get__getSession_isValidate() {
            return CheckoutDetails.__getSession_isValidate;
        }

        @NotNull
        public final C46493q get__getSession_sessionID() {
            return CheckoutDetails.__getSession_sessionID;
        }

        private Companion() {
        }
    }
}

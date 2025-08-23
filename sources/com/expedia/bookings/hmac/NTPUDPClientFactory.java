package com.expedia.bookings.hmac;

import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import yw3.C86322a;

/* compiled from: NTPUDPClientFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/hmac/NTPUDPClientFactory;", "", "<init>", "()V", "Lyw3/a;", "createClient", "()Lyw3/a;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NTPUDPClientFactory {
    @NotNull
    public final C86322a createClient() {
        C86322a c86322a = new C86322a();
        c86322a.m265300d(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
        return c86322a;
    }
}

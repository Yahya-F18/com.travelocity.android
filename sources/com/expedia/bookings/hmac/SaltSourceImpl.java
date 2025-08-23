package com.expedia.bookings.hmac;

import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaltSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/hmac/SaltSourceImpl;", "Lcom/expedia/bookings/hmac/SaltSource;", "<init>", "()V", "alphaNumericChars", "", "salt", "length", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SaltSourceImpl implements SaltSource {

    @NotNull
    private final String alphaNumericChars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    @Override // com.expedia.bookings.hmac.SaltSource
    @NotNull
    public String salt(int length) {
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < length; i14++) {
            sb4.append(this.alphaNumericChars.charAt(new Random().nextInt(this.alphaNumericChars.length())));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

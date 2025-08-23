package com.expedia.bookings.extensions;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import ma.Error;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "Lma/h0;", "Ljava/io/IOException;", "toIOException", "(Ljava/util/List;)Ljava/io/IOException;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ApolloExtensionsKt {
    @NotNull
    public static final IOException toIOException(List<Error> list) {
        Error error;
        String message = (list == null || (error = (Error) CollectionsKt.firstOrNull(list)) == null) ? null : error.getMessage();
        if (message == null) {
            message = "";
        }
        return new IOException(message);
    }
}

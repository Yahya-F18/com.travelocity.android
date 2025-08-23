package com.apollographql.apollo.exception;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import na.HttpHeader;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* compiled from: Exceptions.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/apollographql/apollo/exception/ApolloHttpException;", "Lcom/apollographql/apollo/exception/ApolloException;", "", "statusCode", "", "Lna/f;", "headers", "Lokio/BufferedSource;", "body", "", GrowthMobileProviderImpl.MESSAGE, "", "cause", "<init>", "(ILjava/util/List;Lokio/BufferedSource;Ljava/lang/String;Ljava/lang/Throwable;)V", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "e", "Ljava/util/List;", "getHeaders", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lokio/BufferedSource;", "getBody", "()Lokio/BufferedSource;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ApolloHttpException extends ApolloException {

    /* renamed from: d, reason: from kotlin metadata */
    public final int statusCode;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<HttpHeader> headers;

    /* renamed from: f, reason: from kotlin metadata */
    public final BufferedSource body;

    public /* synthetic */ ApolloHttpException(int i14, List list, BufferedSource bufferedSource, String str, Throwable th4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, list, bufferedSource, str, (i15 & 16) != 0 ? null : th4);
    }

    /* renamed from: a, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApolloHttpException(int i14, @NotNull List<HttpHeader> headers, BufferedSource bufferedSource, @NotNull String message, Throwable th4) {
        super(message, th4, null);
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i14;
        this.headers = headers;
        this.body = bufferedSource;
    }
}

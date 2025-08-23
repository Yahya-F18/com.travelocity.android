package com.apollographql.apollo.exception;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Exceptions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/apollographql/apollo/exception/ApolloWebSocketClosedException;", "Lcom/apollographql/apollo/exception/ApolloException;", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "reason", "", "cause", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "d", "I", "getCode", "()I", "e", "Ljava/lang/String;", "getReason", "()Ljava/lang/String;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ApolloWebSocketClosedException extends ApolloException {

    /* renamed from: d, reason: from kotlin metadata */
    public final int code;

    /* renamed from: e, reason: from kotlin metadata */
    public final String reason;

    public /* synthetic */ ApolloWebSocketClosedException(int i14, String str, Throwable th4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : str, (i15 & 4) != 0 ? null : th4);
    }

    public ApolloWebSocketClosedException(int i14, String str, Throwable th4) {
        super("WebSocket Closed code='" + i14 + "' reason='" + str + '\'', th4, null);
        this.code = i14;
        this.reason = str;
    }
}

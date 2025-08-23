package com.apollographql.apollo.exception;

import au3.C5427b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Exceptions.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/apollographql/apollo/exception/ApolloCompositeException;", "Lcom/apollographql/apollo/exception/ApolloException;", "", "first", "second", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class ApolloCompositeException extends ApolloException {
    public ApolloCompositeException(Throwable th4, Throwable th5) {
        super("Multiple exceptions happened", th5, null);
        if (th4 != null) {
            C5427b.m25156a(this, th4);
        }
        if (th5 != null) {
            C5427b.m25156a(this, th5);
        }
    }
}

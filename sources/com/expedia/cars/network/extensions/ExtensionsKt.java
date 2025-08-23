package com.expedia.cars.network.extensions;

import com.apollographql.apollo.exception.ApolloException;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.network.carapi.CarsServerException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.Error;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lma/u0$a;", "T", "Lma/e;", "bodyOrThrow", "(Lma/e;)Lma/u0$a;", "Lcom/expedia/cars/data/ServerResponse;", "dataOrThrowExt", "(Lma/e;)Lcom/expedia/cars/data/ServerResponse;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ExtensionsKt {
    @NotNull
    public static final <T extends InterfaceC46502u0.a> T bodyOrThrow(@NotNull C46469e<T> c46469e) throws Exception {
        Error error;
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        T t14 = (T) c46469e.data;
        if (t14 != null) {
            Intrinsics.m123812g(t14);
            return t14;
        }
        List<Error> list = c46469e.errors;
        String message = (list == null || (error = (Error) CollectionsKt.firstOrNull(list)) == null) ? null : error.getMessage();
        if (message == null) {
            message = "";
        }
        throw new Exception(message);
    }

    @NotNull
    public static final <T extends InterfaceC46502u0.a> ServerResponse<T> dataOrThrowExt(@NotNull C46469e<T> c46469e) {
        String message;
        Error error;
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        D d14 = c46469e.data;
        if (d14 != 0) {
            return new ServerResponse<>(d14, c46469e.extensions, null, 4, null);
        }
        ApolloException apolloException = c46469e.exception;
        if (apolloException == null || (message = apolloException.getMessage()) == null) {
            List<Error> list = c46469e.errors;
            message = (list == null || (error = (Error) CollectionsKt.firstOrNull(list)) == null) ? null : error.getMessage();
            if (message == null) {
                message = "";
            }
        }
        throw new CarsServerException(message, c46469e.extensions);
    }
}

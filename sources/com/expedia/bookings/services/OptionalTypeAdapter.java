package com.expedia.bookings.services;

import com.google.gson.AbstractC19433k;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OptionalTypeAdapter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u00022\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/OptionalTypeAdapter;", "T", "Lcom/google/gson/q;", "Lma/w0;", "Lcom/google/gson/j;", "<init>", "()V", "Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/i;", "context", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lma/w0;", "src", "typeOfSrc", "Lcom/google/gson/p;", "serialize", "(Lma/w0;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OptionalTypeAdapter<T> implements InterfaceC19439q<AbstractC46506w0<? extends T>>, InterfaceC19432j<AbstractC46506w0<? extends T>> {
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    public AbstractC46506w0<T> deserialize(@NotNull AbstractC19433k json, @NotNull Type typeOfT, @NotNull InterfaceC19431i context) throws JsonParseException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        return AbstractC46506w0.INSTANCE.m146519c(context.mo53954a(json, ((ParameterizedType) typeOfT).getActualTypeArguments()[0]));
    }

    @Override // com.google.gson.InterfaceC19439q
    public AbstractC19433k serialize(AbstractC46506w0<? extends T> src, Type typeOfSrc, InterfaceC19438p context) {
        if (context != null) {
            return context.serialize(src);
        }
        return null;
    }
}

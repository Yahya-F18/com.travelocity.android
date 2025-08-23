package com.expedia.cars.utils;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.ISODateTimeFormat;

/* compiled from: GsonCustomSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003:\u0001\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/utils/LocalDateSerializer;", "Lcom/google/gson/j;", "Lorg/joda/time/LocalDate;", "Lcom/google/gson/q;", "<init>", "()V", "Lcom/google/gson/k;", "je", "Ljava/lang/reflect/Type;", "type", "Lcom/google/gson/i;", "jdc", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lorg/joda/time/LocalDate;", "src", "typeOfSrc", "Lcom/google/gson/p;", "context", "serialize", "(Lorg/joda/time/LocalDate;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", "Companion", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LocalDateSerializer implements InterfaceC19432j<LocalDate>, InterfaceC19439q<LocalDate> {
    public static final int $stable = 0;
    private static final DateTimeFormatter DATE_FORMAT = ISODateTimeFormat.date();

    @Override // com.google.gson.InterfaceC19432j
    public LocalDate deserialize(@NotNull AbstractC19433k je4, @NotNull Type type, @NotNull InterfaceC19431i jdc) throws JsonParseException {
        Intrinsics.checkNotNullParameter(je4, "je");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(jdc, "jdc");
        String strMo53949o = je4.mo53949o();
        Intrinsics.m123812g(strMo53949o);
        if (strMo53949o.length() == 0) {
            return null;
        }
        return DATE_FORMAT.parseLocalDate(strMo53949o);
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(LocalDate src, @NotNull Type typeOfSrc, @NotNull InterfaceC19438p context) {
        String strPrint;
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        if (src == null) {
            strPrint = "";
        } else {
            strPrint = DATE_FORMAT.print(src);
            Intrinsics.m123812g(strPrint);
        }
        return new C19437o(strPrint);
    }
}

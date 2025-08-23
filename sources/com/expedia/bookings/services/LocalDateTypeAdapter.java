package com.expedia.bookings.services;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: LocalDateTypeAdapter.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/services/LocalDateTypeAdapter;", "Lcom/google/gson/q;", "Lorg/joda/time/LocalDate;", "Lcom/google/gson/j;", "", "pattern", "<init>", "(Ljava/lang/String;)V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/p;", "context", "Lcom/google/gson/k;", "serialize", "(Lorg/joda/time/LocalDate;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "typeOfT", "Lcom/google/gson/i;", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lorg/joda/time/LocalDate;", "Ljava/lang/String;", "getPattern", "()Ljava/lang/String;", "Lorg/joda/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "fmt", "Lorg/joda/time/format/DateTimeFormatter;", "getFmt", "()Lorg/joda/time/format/DateTimeFormatter;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LocalDateTypeAdapter implements InterfaceC19439q<LocalDate>, InterfaceC19432j<LocalDate> {
    private final DateTimeFormatter fmt;

    @NotNull
    private final String pattern;

    public LocalDateTypeAdapter(@NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.pattern = pattern;
        this.fmt = DateTimeFormat.forPattern(pattern);
    }

    public final DateTimeFormatter getFmt() {
        return this.fmt;
    }

    @NotNull
    public final String getPattern() {
        return this.pattern;
    }

    @Override // com.google.gson.InterfaceC19432j
    public LocalDate deserialize(@NotNull AbstractC19433k json, @NotNull Type typeOfT, @NotNull InterfaceC19431i context) throws JsonParseException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (json.mo53949o() == null) {
            return null;
        }
        String strMo53949o = json.mo53949o();
        Intrinsics.checkNotNullExpressionValue(strMo53949o, "getAsString(...)");
        if (strMo53949o.length() == 0) {
            return null;
        }
        return this.fmt.parseLocalDate(json.mo53949o());
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(@NotNull LocalDate src, @NotNull Type typeOfSrc, @NotNull InterfaceC19438p context) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C19437o(this.fmt.print(src));
    }
}

package com.expedia.bookings.apollographql.type;

import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TextTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/TextTheme;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "EMPHASIS", "INVERSE", "LOYALTY", "NEGATIVE", "POSITIVE", "PRIMARY", "SECONDARY", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TextTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextTheme[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final TextTheme EMPHASIS = new TextTheme("EMPHASIS", 0, "EMPHASIS");
    public static final TextTheme INVERSE = new TextTheme("INVERSE", 1, "INVERSE");
    public static final TextTheme LOYALTY = new TextTheme("LOYALTY", 2, "LOYALTY");
    public static final TextTheme NEGATIVE = new TextTheme("NEGATIVE", 3, "NEGATIVE");
    public static final TextTheme POSITIVE = new TextTheme("POSITIVE", 4, "POSITIVE");
    public static final TextTheme PRIMARY = new TextTheme("PRIMARY", 5, "PRIMARY");
    public static final TextTheme SECONDARY = new TextTheme("SECONDARY", 6, "SECONDARY");
    public static final TextTheme UNKNOWN__ = new TextTheme("UNKNOWN__", 7, "UNKNOWN__");

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;

    /* compiled from: TextTheme.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/TextTheme$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/TextTheme;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/TextTheme;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/TextTheme;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<TextTheme> getKnownEntries() {
            return C41063f.m123530q(TextTheme.EMPHASIS, TextTheme.INVERSE, TextTheme.LOYALTY, TextTheme.NEGATIVE, TextTheme.POSITIVE, TextTheme.PRIMARY, TextTheme.SECONDARY);
        }

        @NotNull
        public final C46474g0 getType() {
            return TextTheme.type;
        }

        @Deprecated
        @NotNull
        public final TextTheme[] knownValues() {
            return (TextTheme[]) getKnownEntries().toArray(new TextTheme[0]);
        }

        @NotNull
        public final TextTheme safeValueOf(@NotNull String rawValue) {
            TextTheme next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<TextTheme> it = TextTheme.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            TextTheme textTheme = next;
            return textTheme == null ? TextTheme.UNKNOWN__ : textTheme;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ TextTheme[] $values() {
        return new TextTheme[]{EMPHASIS, INVERSE, LOYALTY, NEGATIVE, POSITIVE, PRIMARY, SECONDARY, UNKNOWN__};
    }

    static {
        TextTheme[] textThemeArr$values = $values();
        $VALUES = textThemeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(textThemeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("TextTheme", C41063f.m123530q("EMPHASIS", "INVERSE", "LOYALTY", "NEGATIVE", "POSITIVE", "PRIMARY", "SECONDARY"));
    }

    private TextTheme(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<TextTheme> getEntries() {
        return $ENTRIES;
    }

    public static TextTheme valueOf(String str) {
        return (TextTheme) Enum.valueOf(TextTheme.class, str);
    }

    public static TextTheme[] values() {
        return (TextTheme[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}

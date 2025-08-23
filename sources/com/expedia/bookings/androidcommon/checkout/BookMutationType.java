package com.expedia.bookings.androidcommon.checkout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutLoggingEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/BookMutationType;", "", "<init>", "(Ljava/lang/String;I)V", "UPDATE_AND_BOOK", "BOOK_PRODUCT", "WEB_BOOKING", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BookMutationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookMutationType[] $VALUES;
    public static final BookMutationType UPDATE_AND_BOOK = new BookMutationType("UPDATE_AND_BOOK", 0);
    public static final BookMutationType BOOK_PRODUCT = new BookMutationType("BOOK_PRODUCT", 1);
    public static final BookMutationType WEB_BOOKING = new BookMutationType("WEB_BOOKING", 2);

    private static final /* synthetic */ BookMutationType[] $values() {
        return new BookMutationType[]{UPDATE_AND_BOOK, BOOK_PRODUCT, WEB_BOOKING};
    }

    static {
        BookMutationType[] bookMutationTypeArr$values = $values();
        $VALUES = bookMutationTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bookMutationTypeArr$values);
    }

    private BookMutationType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BookMutationType> getEntries() {
        return $ENTRIES;
    }

    public static BookMutationType valueOf(String str) {
        return (BookMutationType) Enum.valueOf(BookMutationType.class, str);
    }

    public static BookMutationType[] values() {
        return (BookMutationType[]) $VALUES.clone();
    }
}

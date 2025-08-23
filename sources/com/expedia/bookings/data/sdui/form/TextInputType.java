package com.expedia.bookings.data.sdui.form;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TextInputType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/form/TextInputType;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD", "INFO", "CLEAR", MFADialogViewModel.PASSWORD, "PAYMENT", "PHONE", "NUMBER", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TextInputType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextInputType[] $VALUES;
    public static final TextInputType STANDARD = new TextInputType("STANDARD", 0);
    public static final TextInputType INFO = new TextInputType("INFO", 1);
    public static final TextInputType CLEAR = new TextInputType("CLEAR", 2);
    public static final TextInputType PASSWORD = new TextInputType(MFADialogViewModel.PASSWORD, 3);
    public static final TextInputType PAYMENT = new TextInputType("PAYMENT", 4);
    public static final TextInputType PHONE = new TextInputType("PHONE", 5);
    public static final TextInputType NUMBER = new TextInputType("NUMBER", 6);

    private static final /* synthetic */ TextInputType[] $values() {
        return new TextInputType[]{STANDARD, INFO, CLEAR, PASSWORD, PAYMENT, PHONE, NUMBER};
    }

    static {
        TextInputType[] textInputTypeArr$values = $values();
        $VALUES = textInputTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(textInputTypeArr$values);
    }

    private TextInputType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TextInputType> getEntries() {
        return $ENTRIES;
    }

    public static TextInputType valueOf(String str) {
        return (TextInputType) Enum.valueOf(TextInputType.class, str);
    }

    public static TextInputType[] values() {
        return (TextInputType[]) $VALUES.clone();
    }
}

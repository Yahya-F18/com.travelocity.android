package com.p063eg.android.core.template.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TemplateState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/core/template/models/ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "GENERIC", "FILE_NOT_FOUND", "DECODING_ERROR", "NETWORK", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ErrorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType GENERIC = new ErrorType("GENERIC", 0);
    public static final ErrorType FILE_NOT_FOUND = new ErrorType("FILE_NOT_FOUND", 1);
    public static final ErrorType DECODING_ERROR = new ErrorType("DECODING_ERROR", 2);
    public static final ErrorType NETWORK = new ErrorType("NETWORK", 3);

    private static final /* synthetic */ ErrorType[] $values() {
        return new ErrorType[]{GENERIC, FILE_NOT_FOUND, DECODING_ERROR, NETWORK};
    }

    static {
        ErrorType[] errorTypeArr$values = $values();
        $VALUES = errorTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(errorTypeArr$values);
    }

    private ErrorType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }
}

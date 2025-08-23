package com.expedia.android.design.component.dialog;

import com.expedia.android.design.C9671R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DialogContent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/DialogButtonStyle;", "", "layout", "", "<init>", "(Ljava/lang/String;II)V", "getLayout", "()I", "PRIMARY", "TERTIARY", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DialogButtonStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DialogButtonStyle[] $VALUES;
    public static final DialogButtonStyle PRIMARY = new DialogButtonStyle("PRIMARY", 0, C9671R.layout.uds_dialog_primary_button);
    public static final DialogButtonStyle TERTIARY = new DialogButtonStyle("TERTIARY", 1, C9671R.layout.uds_dialog_tertiary_button);
    private final int layout;

    private static final /* synthetic */ DialogButtonStyle[] $values() {
        return new DialogButtonStyle[]{PRIMARY, TERTIARY};
    }

    static {
        DialogButtonStyle[] dialogButtonStyleArr$values = $values();
        $VALUES = dialogButtonStyleArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(dialogButtonStyleArr$values);
    }

    private DialogButtonStyle(String str, int i14, int i15) {
        this.layout = i15;
    }

    @NotNull
    public static EnumEntries<DialogButtonStyle> getEntries() {
        return $ENTRIES;
    }

    public static DialogButtonStyle valueOf(String str) {
        return (DialogButtonStyle) Enum.valueOf(DialogButtonStyle.class, str);
    }

    public static DialogButtonStyle[] values() {
        return (DialogButtonStyle[]) $VALUES.clone();
    }

    public final int getLayout() {
        return this.layout;
    }
}

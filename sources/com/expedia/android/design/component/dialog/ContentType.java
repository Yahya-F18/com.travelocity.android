package com.expedia.android.design.component.dialog;

import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DialogContent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/android/design/component/dialog/ContentType;", "", "color", "", "size", "type", "<init>", "(Ljava/lang/String;IIII)V", "getColor", "()I", "getSize", "getType", "TITLE", "PLAIN", "ERROR", "BULLET", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ContentType[] $VALUES;
    private final int color;
    private final int size;
    private final int type;
    public static final ContentType TITLE = new ContentType("TITLE", 0, C18515R.color.text__primary__text_color, C18515R.dimen.font__size__500, 1);
    public static final ContentType PLAIN = new ContentType("PLAIN", 1, C18515R.color.text__secondary__text_color, C18515R.dimen.font__size__300, 0);
    public static final ContentType ERROR = new ContentType("ERROR", 2, C18515R.color.accent__5, C18515R.dimen.font__size__300, 3);
    public static final ContentType BULLET = new ContentType("BULLET", 3, C18515R.color.text__secondary__text_color, C18515R.dimen.font__size__300, 0);

    private static final /* synthetic */ ContentType[] $values() {
        return new ContentType[]{TITLE, PLAIN, ERROR, BULLET};
    }

    static {
        ContentType[] contentTypeArr$values = $values();
        $VALUES = contentTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(contentTypeArr$values);
    }

    private ContentType(String str, int i14, int i15, int i16, int i17) {
        this.color = i15;
        this.size = i16;
        this.type = i17;
    }

    @NotNull
    public static EnumEntries<ContentType> getEntries() {
        return $ENTRIES;
    }

    public static ContentType valueOf(String str) {
        return (ContentType) Enum.valueOf(ContentType.class, str);
    }

    public static ContentType[] values() {
        return (ContentType[]) $VALUES.clone();
    }

    public final int getColor() {
        return this.color;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getType() {
        return this.type;
    }
}

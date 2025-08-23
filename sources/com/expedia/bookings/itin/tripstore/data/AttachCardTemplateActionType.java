package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AttachCardTemplate.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/AttachCardTemplateActionType;", "", "<init>", "(Ljava/lang/String;I)V", "BANNER", "BUTTON", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AttachCardTemplateActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AttachCardTemplateActionType[] $VALUES;
    public static final AttachCardTemplateActionType BANNER = new AttachCardTemplateActionType("BANNER", 0);
    public static final AttachCardTemplateActionType BUTTON = new AttachCardTemplateActionType("BUTTON", 1);

    private static final /* synthetic */ AttachCardTemplateActionType[] $values() {
        return new AttachCardTemplateActionType[]{BANNER, BUTTON};
    }

    static {
        AttachCardTemplateActionType[] attachCardTemplateActionTypeArr$values = $values();
        $VALUES = attachCardTemplateActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(attachCardTemplateActionTypeArr$values);
    }

    private AttachCardTemplateActionType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AttachCardTemplateActionType> getEntries() {
        return $ENTRIES;
    }

    public static AttachCardTemplateActionType valueOf(String str) {
        return (AttachCardTemplateActionType) Enum.valueOf(AttachCardTemplateActionType.class, str);
    }

    public static AttachCardTemplateActionType[] values() {
        return (AttachCardTemplateActionType[]) $VALUES.clone();
    }
}

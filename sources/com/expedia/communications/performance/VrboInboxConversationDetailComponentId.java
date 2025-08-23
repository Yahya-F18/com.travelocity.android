package com.expedia.communications.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VrboInboxConversationDetailComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/communications/performance/VrboInboxConversationDetailComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "TOP_BAR_VIEW", "MESSAGES_LIST_VIEW", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class VrboInboxConversationDetailComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VrboInboxConversationDetailComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final VrboInboxConversationDetailComponentId TOP_BAR_VIEW = new VrboInboxConversationDetailComponentId("TOP_BAR_VIEW", 0, "vrbo_inbox_conversation_detail_top_bar_view");
    public static final VrboInboxConversationDetailComponentId MESSAGES_LIST_VIEW = new VrboInboxConversationDetailComponentId("MESSAGES_LIST_VIEW", 1, "vrbo_inbox_conversation_messages_list_view");

    private static final /* synthetic */ VrboInboxConversationDetailComponentId[] $values() {
        return new VrboInboxConversationDetailComponentId[]{TOP_BAR_VIEW, MESSAGES_LIST_VIEW};
    }

    static {
        VrboInboxConversationDetailComponentId[] vrboInboxConversationDetailComponentIdArr$values = $values();
        $VALUES = vrboInboxConversationDetailComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(vrboInboxConversationDetailComponentIdArr$values);
    }

    private VrboInboxConversationDetailComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<VrboInboxConversationDetailComponentId> getEntries() {
        return $ENTRIES;
    }

    public static VrboInboxConversationDetailComponentId valueOf(String str) {
        return (VrboInboxConversationDetailComponentId) Enum.valueOf(VrboInboxConversationDetailComponentId.class, str);
    }

    public static VrboInboxConversationDetailComponentId[] values() {
        return (VrboInboxConversationDetailComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}

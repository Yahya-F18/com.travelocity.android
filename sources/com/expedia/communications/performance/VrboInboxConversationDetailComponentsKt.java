package com.expedia.communications.performance;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: VrboInboxConversationDetailComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, m122960d2 = {"getVrboInboxConversationDetailComponentsIds", "", "", "getVrboInboxConversationDetailComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class VrboInboxConversationDetailComponentsKt {
    @NotNull
    public static final Set<KeyComponent> getVrboInboxConversationDetailComponents() {
        ScreenId screenId = ScreenId.VRBO_INBOX_CONVERSATION_DETAIL;
        return C41081x.m123634j(new KeyComponent(screenId, VrboInboxConversationDetailComponentId.TOP_BAR_VIEW, C41062e.m123518e("VrboInboxConversationDetailTopBar"), null, 8, null), new KeyComponent(screenId, VrboInboxConversationDetailComponentId.MESSAGES_LIST_VIEW, C41062e.m123518e("VrboInboxConversationDetailMessagesList"), null, 8, null));
    }

    @NotNull
    public static final List<String> getVrboInboxConversationDetailComponentsIds() {
        Set<KeyComponent> vrboInboxConversationDetailComponents = getVrboInboxConversationDetailComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(vrboInboxConversationDetailComponents, 10));
        Iterator<T> it = vrboInboxConversationDetailComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}

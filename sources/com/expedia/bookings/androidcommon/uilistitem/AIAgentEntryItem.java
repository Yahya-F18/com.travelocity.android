package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AIAgentEntryItem.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J?\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentEntryItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "id", "", "action", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "aiAgentType", "Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentType;", "romieBannerTnLData", "Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;", "chatGptBannerData", "Lcom/expedia/bookings/androidcommon/uilistitem/ChatGptBannerData;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentType;Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;Lcom/expedia/bookings/androidcommon/uilistitem/ChatGptBannerData;)V", "getId", "()Ljava/lang/String;", "getAction", "()Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "getAiAgentType", "()Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentType;", "getRomieBannerTnLData", "()Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;", "getChatGptBannerData", "()Lcom/expedia/bookings/androidcommon/uilistitem/ChatGptBannerData;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AIAgentEntryItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final StorefrontAction action;

    @NotNull
    private final AIAgentType aiAgentType;

    @NotNull
    private final BlockViewType blockViewType;
    private final ChatGptBannerData chatGptBannerData;

    @NotNull
    private final String id;
    private final TnLChatBannerData romieBannerTnLData;

    public AIAgentEntryItem(@NotNull String id4, @NotNull StorefrontAction action, @NotNull AIAgentType aiAgentType, TnLChatBannerData tnLChatBannerData, ChatGptBannerData chatGptBannerData) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(aiAgentType, "aiAgentType");
        this.id = id4;
        this.action = action;
        this.aiAgentType = aiAgentType;
        this.romieBannerTnLData = tnLChatBannerData;
        this.chatGptBannerData = chatGptBannerData;
        this.blockViewType = BlockViewType.AI_AGENT_ENTRY;
    }

    public static /* synthetic */ AIAgentEntryItem copy$default(AIAgentEntryItem aIAgentEntryItem, String str, StorefrontAction storefrontAction, AIAgentType aIAgentType, TnLChatBannerData tnLChatBannerData, ChatGptBannerData chatGptBannerData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = aIAgentEntryItem.id;
        }
        if ((i14 & 2) != 0) {
            storefrontAction = aIAgentEntryItem.action;
        }
        if ((i14 & 4) != 0) {
            aIAgentType = aIAgentEntryItem.aiAgentType;
        }
        if ((i14 & 8) != 0) {
            tnLChatBannerData = aIAgentEntryItem.romieBannerTnLData;
        }
        if ((i14 & 16) != 0) {
            chatGptBannerData = aIAgentEntryItem.chatGptBannerData;
        }
        ChatGptBannerData chatGptBannerData2 = chatGptBannerData;
        AIAgentType aIAgentType2 = aIAgentType;
        return aIAgentEntryItem.copy(str, storefrontAction, aIAgentType2, tnLChatBannerData, chatGptBannerData2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final StorefrontAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final AIAgentType getAiAgentType() {
        return this.aiAgentType;
    }

    /* renamed from: component4, reason: from getter */
    public final TnLChatBannerData getRomieBannerTnLData() {
        return this.romieBannerTnLData;
    }

    /* renamed from: component5, reason: from getter */
    public final ChatGptBannerData getChatGptBannerData() {
        return this.chatGptBannerData;
    }

    @NotNull
    public final AIAgentEntryItem copy(@NotNull String id4, @NotNull StorefrontAction action, @NotNull AIAgentType aiAgentType, TnLChatBannerData romieBannerTnLData, ChatGptBannerData chatGptBannerData) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(aiAgentType, "aiAgentType");
        return new AIAgentEntryItem(id4, action, aiAgentType, romieBannerTnLData, chatGptBannerData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIAgentEntryItem)) {
            return false;
        }
        AIAgentEntryItem aIAgentEntryItem = (AIAgentEntryItem) other;
        return Intrinsics.m123810e(this.id, aIAgentEntryItem.id) && Intrinsics.m123810e(this.action, aIAgentEntryItem.action) && this.aiAgentType == aIAgentEntryItem.aiAgentType && Intrinsics.m123810e(this.romieBannerTnLData, aIAgentEntryItem.romieBannerTnLData) && Intrinsics.m123810e(this.chatGptBannerData, aIAgentEntryItem.chatGptBannerData);
    }

    @NotNull
    public final StorefrontAction getAction() {
        return this.action;
    }

    @NotNull
    public final AIAgentType getAiAgentType() {
        return this.aiAgentType;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final ChatGptBannerData getChatGptBannerData() {
        return this.chatGptBannerData;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final TnLChatBannerData getRomieBannerTnLData() {
        return this.romieBannerTnLData;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.action.hashCode()) * 31) + this.aiAgentType.hashCode()) * 31;
        TnLChatBannerData tnLChatBannerData = this.romieBannerTnLData;
        int iHashCode2 = (iHashCode + (tnLChatBannerData == null ? 0 : tnLChatBannerData.hashCode())) * 31;
        ChatGptBannerData chatGptBannerData = this.chatGptBannerData;
        return iHashCode2 + (chatGptBannerData != null ? chatGptBannerData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIAgentEntryItem(id=" + this.id + ", action=" + this.action + ", aiAgentType=" + this.aiAgentType + ", romieBannerTnLData=" + this.romieBannerTnLData + ", chatGptBannerData=" + this.chatGptBannerData + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ AIAgentEntryItem(java.lang.String r2, com.expedia.bookings.androidcommon.action.StorefrontAction r3, com.expedia.bookings.androidcommon.uilistitem.AIAgentType r4, com.expedia.bookings.androidcommon.uilistitem.TnLChatBannerData r5, com.expedia.bookings.androidcommon.uilistitem.ChatGptBannerData r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r2 = "ai_agent_card"
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            com.expedia.bookings.androidcommon.action.NavigateToChatGptAction r3 = com.expedia.bookings.androidcommon.action.NavigateToChatGptAction.INSTANCE
        Lc:
            r8 = r7 & 8
            r0 = 0
            if (r8 == 0) goto L12
            r5 = r0
        L12:
            r7 = r7 & 16
            if (r7 == 0) goto L1d
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L23
        L1d:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L23:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.uilistitem.AIAgentEntryItem.<init>(java.lang.String, com.expedia.bookings.androidcommon.action.StorefrontAction, com.expedia.bookings.androidcommon.uilistitem.AIAgentType, com.expedia.bookings.androidcommon.uilistitem.TnLChatBannerData, com.expedia.bookings.androidcommon.uilistitem.ChatGptBannerData, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}

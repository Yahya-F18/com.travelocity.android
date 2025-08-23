package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ChatbotIntentValueInput;
import md0.ConversationContextInput;
import md0.VirtualAgentControlAttributeInput;
import md0.d50;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010%\u001a\u0004\b\u001a\u0010&\"\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b!\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b+\u0010\u0013R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b)\u0010&\"\u0004\b,\u0010(¨\u0006-"}, m122960d2 = {"Lvx2/j;", "", "Lmd0/x40;", "conversationContext", "Lmd0/d50;", "mode", "", "fetchHeader", "", "Lmd0/y05;", "conversationAttributesInput", "", "deviceToken", "pageName", "Lmd0/oz;", "intentMessage", "<init>", "(Lmd0/x40;Lmd0/d50;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/x40;", "b", "()Lmd0/x40;", "Lmd0/d50;", PhoneLaunchActivity.TAG, "()Lmd0/d50;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "e", "Ljava/lang/String;", "g", "setIntentMessage", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ChatOptions {

    /* renamed from: h */
    public static final int f321670h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConversationContextInput conversationContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final d50 mode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean fetchHeader;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public List<VirtualAgentControlAttributeInput> conversationAttributesInput;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String deviceToken;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String pageName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public List<ChatbotIntentValueInput> intentMessage;

    public ChatOptions(@NotNull ConversationContextInput conversationContext, @NotNull d50 mode, boolean z14, @NotNull List<VirtualAgentControlAttributeInput> conversationAttributesInput, String str, String str2, List<ChatbotIntentValueInput> list) {
        Intrinsics.checkNotNullParameter(conversationContext, "conversationContext");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(conversationAttributesInput, "conversationAttributesInput");
        this.conversationContext = conversationContext;
        this.mode = mode;
        this.fetchHeader = z14;
        this.conversationAttributesInput = conversationAttributesInput;
        this.deviceToken = str;
        this.pageName = str2;
        this.intentMessage = list;
    }

    @NotNull
    /* renamed from: a */
    public final List<VirtualAgentControlAttributeInput> m246491a() {
        return this.conversationAttributesInput;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ConversationContextInput getConversationContext() {
        return this.conversationContext;
    }

    /* renamed from: c, reason: from getter */
    public final String getDeviceToken() {
        return this.deviceToken;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getFetchHeader() {
        return this.fetchHeader;
    }

    /* renamed from: e */
    public final List<ChatbotIntentValueInput> m246495e() {
        return this.intentMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatOptions)) {
            return false;
        }
        ChatOptions chatOptions = (ChatOptions) other;
        return Intrinsics.m123810e(this.conversationContext, chatOptions.conversationContext) && this.mode == chatOptions.mode && this.fetchHeader == chatOptions.fetchHeader && Intrinsics.m123810e(this.conversationAttributesInput, chatOptions.conversationAttributesInput) && Intrinsics.m123810e(this.deviceToken, chatOptions.deviceToken) && Intrinsics.m123810e(this.pageName, chatOptions.pageName) && Intrinsics.m123810e(this.intentMessage, chatOptions.intentMessage);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final d50 getMode() {
        return this.mode;
    }

    /* renamed from: g, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* renamed from: h */
    public final void m246498h(@NotNull List<VirtualAgentControlAttributeInput> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.conversationAttributesInput = list;
    }

    public int hashCode() {
        int iHashCode = ((((((this.conversationContext.hashCode() * 31) + this.mode.hashCode()) * 31) + Boolean.hashCode(this.fetchHeader)) * 31) + this.conversationAttributesInput.hashCode()) * 31;
        String str = this.deviceToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pageName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ChatbotIntentValueInput> list = this.intentMessage;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChatOptions(conversationContext=" + this.conversationContext + ", mode=" + this.mode + ", fetchHeader=" + this.fetchHeader + ", conversationAttributesInput=" + this.conversationAttributesInput + ", deviceToken=" + this.deviceToken + ", pageName=" + this.pageName + ", intentMessage=" + this.intentMessage + ")";
    }

    public /* synthetic */ ChatOptions(ConversationContextInput conversationContextInput, d50 d50Var, boolean z14, List list, String str, String str2, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationContextInput, (i14 & 2) != 0 ? d50.f189635g : d50Var, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? C41063f.m123527n() : list, (i14 & 16) != 0 ? null : str, (i14 & 32) != 0 ? "" : str2, (i14 & 64) != 0 ? C41063f.m123527n() : list2);
    }
}

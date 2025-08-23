package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationInitializationConfigsInput.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010!R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b%\u0010!R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b&\u0010!R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b'\u0010!R%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b(\u0010!R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b,\u0010!¨\u0006-"}, m122960d2 = {"Lmd0/z40;", "", "Lma/w0;", "Lmd0/w40;", C20314k.a.f69536h, "Lmd0/a50;", "conversation", "", "Lmd0/y05;", "conversationAttributes", "Lmd0/g50;", "conversationType", "", "forceNewConversation", "Lmd0/oz;", "intentPayload", "Lmd0/d50;", "mode", "Lmd0/hm2;", "participant", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/d50;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "getAttributes$annotations", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "Lmd0/d50;", "()Lmd0/d50;", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.z40, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ConversationInitializationConfigsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ConversationAttributesInput> attributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ConversationInput> conversation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<VirtualAgentControlAttributeInput>> conversationAttributes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<g50> conversationType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> forceNewConversation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ChatbotIntentValueInput>> intentPayload;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final d50 mode;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ParticipantInput> participant;

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationInitializationConfigsInput(@NotNull AbstractC46506w0<ConversationAttributesInput> attributes, @NotNull AbstractC46506w0<ConversationInput> conversation, @NotNull AbstractC46506w0<? extends List<VirtualAgentControlAttributeInput>> conversationAttributes, @NotNull AbstractC46506w0<? extends g50> conversationType, @NotNull AbstractC46506w0<Boolean> forceNewConversation, @NotNull AbstractC46506w0<? extends List<ChatbotIntentValueInput>> intentPayload, @NotNull d50 mode, @NotNull AbstractC46506w0<ParticipantInput> participant) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(conversationAttributes, "conversationAttributes");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        Intrinsics.checkNotNullParameter(forceNewConversation, "forceNewConversation");
        Intrinsics.checkNotNullParameter(intentPayload, "intentPayload");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(participant, "participant");
        this.attributes = attributes;
        this.conversation = conversation;
        this.conversationAttributes = conversationAttributes;
        this.conversationType = conversationType;
        this.forceNewConversation = forceNewConversation;
        this.intentPayload = intentPayload;
        this.mode = mode;
        this.participant = participant;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ConversationAttributesInput> m163211a() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ConversationInput> m163212b() {
        return this.conversation;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<VirtualAgentControlAttributeInput>> m163213c() {
        return this.conversationAttributes;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<g50> m163214d() {
        return this.conversationType;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m163215e() {
        return this.forceNewConversation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationInitializationConfigsInput)) {
            return false;
        }
        ConversationInitializationConfigsInput conversationInitializationConfigsInput = (ConversationInitializationConfigsInput) other;
        return Intrinsics.m123810e(this.attributes, conversationInitializationConfigsInput.attributes) && Intrinsics.m123810e(this.conversation, conversationInitializationConfigsInput.conversation) && Intrinsics.m123810e(this.conversationAttributes, conversationInitializationConfigsInput.conversationAttributes) && Intrinsics.m123810e(this.conversationType, conversationInitializationConfigsInput.conversationType) && Intrinsics.m123810e(this.forceNewConversation, conversationInitializationConfigsInput.forceNewConversation) && Intrinsics.m123810e(this.intentPayload, conversationInitializationConfigsInput.intentPayload) && this.mode == conversationInitializationConfigsInput.mode && Intrinsics.m123810e(this.participant, conversationInitializationConfigsInput.participant);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<ChatbotIntentValueInput>> m163216f() {
        return this.intentPayload;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final d50 getMode() {
        return this.mode;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ParticipantInput> m163218h() {
        return this.participant;
    }

    public int hashCode() {
        return (((((((((((((this.attributes.hashCode() * 31) + this.conversation.hashCode()) * 31) + this.conversationAttributes.hashCode()) * 31) + this.conversationType.hashCode()) * 31) + this.forceNewConversation.hashCode()) * 31) + this.intentPayload.hashCode()) * 31) + this.mode.hashCode()) * 31) + this.participant.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConversationInitializationConfigsInput(attributes=" + this.attributes + ", conversation=" + this.conversation + ", conversationAttributes=" + this.conversationAttributes + ", conversationType=" + this.conversationType + ", forceNewConversation=" + this.forceNewConversation + ", intentPayload=" + this.intentPayload + ", mode=" + this.mode + ", participant=" + this.participant + ")";
    }

    public /* synthetic */ ConversationInitializationConfigsInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, d50 d50Var, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, d50Var, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}

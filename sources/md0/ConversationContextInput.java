package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationContextInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0094\u0001\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b#\u0010\u001eR(\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u001eR\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b'\u0010\u001e¨\u0006("}, m122960d2 = {"Lmd0/x40;", "", "Lma/w0;", "Lmd0/w40;", C20314k.a.f69536h, "", "Lmd0/df1;", "conversationHistoryAttributes", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Lmd0/g50;", "conversationType", "participantId", "partnerId", "", "sentAfterOffset", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lmd0/x40;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "getPartnerId$annotations", "()V", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.x40, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ConversationContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ConversationAttributesInput> attributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> conversationHistoryAttributes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> conversationId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<g50> conversationType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> participantId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> partnerId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> sentAfterOffset;

    public ConversationContextInput() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ConversationContextInput m162102b(ConversationContextInput conversationContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = conversationContextInput.attributes;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = conversationContextInput.conversationHistoryAttributes;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = conversationContextInput.conversationId;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = conversationContextInput.conversationType;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = conversationContextInput.participantId;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w06 = conversationContextInput.partnerId;
        }
        if ((i14 & 64) != 0) {
            abstractC46506w07 = conversationContextInput.sentAfterOffset;
        }
        AbstractC46506w0 abstractC46506w08 = abstractC46506w06;
        AbstractC46506w0 abstractC46506w09 = abstractC46506w07;
        AbstractC46506w0 abstractC46506w010 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w011 = abstractC46506w03;
        return conversationContextInput.m162103a(abstractC46506w0, abstractC46506w02, abstractC46506w011, abstractC46506w04, abstractC46506w010, abstractC46506w08, abstractC46506w09);
    }

    @NotNull
    /* renamed from: a */
    public final ConversationContextInput m162103a(@NotNull AbstractC46506w0<ConversationAttributesInput> attributes, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> conversationHistoryAttributes, @NotNull AbstractC46506w0<String> conversationId, @NotNull AbstractC46506w0<? extends g50> conversationType, @NotNull AbstractC46506w0<String> participantId, @NotNull AbstractC46506w0<String> partnerId, @NotNull AbstractC46506w0<Integer> sentAfterOffset) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(conversationHistoryAttributes, "conversationHistoryAttributes");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(sentAfterOffset, "sentAfterOffset");
        return new ConversationContextInput(attributes, conversationHistoryAttributes, conversationId, conversationType, participantId, partnerId, sentAfterOffset);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ConversationAttributesInput> m162104c() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<GraphQLPairInput>> m162105d() {
        return this.conversationHistoryAttributes;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m162106e() {
        return this.conversationId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationContextInput)) {
            return false;
        }
        ConversationContextInput conversationContextInput = (ConversationContextInput) other;
        return Intrinsics.m123810e(this.attributes, conversationContextInput.attributes) && Intrinsics.m123810e(this.conversationHistoryAttributes, conversationContextInput.conversationHistoryAttributes) && Intrinsics.m123810e(this.conversationId, conversationContextInput.conversationId) && Intrinsics.m123810e(this.conversationType, conversationContextInput.conversationType) && Intrinsics.m123810e(this.participantId, conversationContextInput.participantId) && Intrinsics.m123810e(this.partnerId, conversationContextInput.partnerId) && Intrinsics.m123810e(this.sentAfterOffset, conversationContextInput.sentAfterOffset);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<g50> m162107f() {
        return this.conversationType;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m162108g() {
        return this.participantId;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m162109h() {
        return this.partnerId;
    }

    public int hashCode() {
        return (((((((((((this.attributes.hashCode() * 31) + this.conversationHistoryAttributes.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.conversationType.hashCode()) * 31) + this.participantId.hashCode()) * 31) + this.partnerId.hashCode()) * 31) + this.sentAfterOffset.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<Integer> m162110i() {
        return this.sentAfterOffset;
    }

    @NotNull
    public String toString() {
        return "ConversationContextInput(attributes=" + this.attributes + ", conversationHistoryAttributes=" + this.conversationHistoryAttributes + ", conversationId=" + this.conversationId + ", conversationType=" + this.conversationType + ", participantId=" + this.participantId + ", partnerId=" + this.partnerId + ", sentAfterOffset=" + this.sentAfterOffset + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationContextInput(@NotNull AbstractC46506w0<ConversationAttributesInput> attributes, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> conversationHistoryAttributes, @NotNull AbstractC46506w0<String> conversationId, @NotNull AbstractC46506w0<? extends g50> conversationType, @NotNull AbstractC46506w0<String> participantId, @NotNull AbstractC46506w0<String> partnerId, @NotNull AbstractC46506w0<Integer> sentAfterOffset) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(conversationHistoryAttributes, "conversationHistoryAttributes");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(sentAfterOffset, "sentAfterOffset");
        this.attributes = attributes;
        this.conversationHistoryAttributes = conversationHistoryAttributes;
        this.conversationId = conversationId;
        this.conversationType = conversationType;
        this.participantId = participantId;
        this.partnerId = partnerId;
        this.sentAfterOffset = sentAfterOffset;
    }

    public /* synthetic */ ConversationContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07);
    }
}

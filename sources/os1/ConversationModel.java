package os1;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import os1.AbstractC58315b;
import p699wb.CommunicationCenterConversationViewQuery;
import ps1.AttachmentUploadResponse;
import ps1.EnumC60919c;
import re.CommunicationCenterAttachmentListFragment;
import re.CommunicationCenterAttachmentMetadataFragment;
import re.CommunicationCenterMessageDescriptionFragment;
import re.CommunicationCenterMessageFragment;

/* compiled from: ConversationModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\rR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010#¨\u0006%"}, m122960d2 = {"Los1/a;", "", "", "id", "Los1/b;", "state", "Lwb/h$e;", "conversation", "<init>", "(Ljava/lang/String;Los1/b;Lwb/h$e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Los1/b;Lwb/h$e;)Los1/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Los1/b;", "g", "()Los1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/h$e;", "d", "()Lwb/h$e;", PhoneLaunchActivity.TAG, GrowthMobileProviderImpl.MESSAGE, "", "Lps1/e;", "()Ljava/util/List;", "attachments", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: os1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ConversationModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC58315b state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final CommunicationCenterConversationViewQuery.Conversation conversation;

    public ConversationModel(@NotNull String id4, @NotNull AbstractC58315b state, @NotNull CommunicationCenterConversationViewQuery.Conversation conversation) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.id = id4;
        this.state = state;
        this.conversation = conversation;
    }

    /* renamed from: b */
    public static /* synthetic */ ConversationModel m182498b(ConversationModel conversationModel, String str, AbstractC58315b abstractC58315b, CommunicationCenterConversationViewQuery.Conversation conversation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = conversationModel.id;
        }
        if ((i14 & 2) != 0) {
            abstractC58315b = conversationModel.state;
        }
        if ((i14 & 4) != 0) {
            conversation = conversationModel.conversation;
        }
        return conversationModel.m182499a(str, abstractC58315b, conversation);
    }

    @NotNull
    /* renamed from: a */
    public final ConversationModel m182499a(@NotNull String id4, @NotNull AbstractC58315b state, @NotNull CommunicationCenterConversationViewQuery.Conversation conversation) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return new ConversationModel(id4, state, conversation);
    }

    @NotNull
    /* renamed from: c */
    public final List<AttachmentUploadResponse> m182500c() {
        List<CommunicationCenterMessageFragment.AttachmentList> listM199920b = this.conversation.getCommunicationCenterMessageFragment().m199920b();
        if (listM199920b == null) {
            listM199920b = C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM199920b.iterator();
        while (it.hasNext()) {
            CommunicationCenterAttachmentListFragment.Metadata metadata = ((CommunicationCenterMessageFragment.AttachmentList) it.next()).getCommunicationCenterAttachmentListFragment().getMetadata();
            AttachmentUploadResponse attachmentUploadResponse = null;
            CommunicationCenterAttachmentMetadataFragment communicationCenterAttachmentMetadataFragment = metadata != null ? metadata.getCommunicationCenterAttachmentMetadataFragment() : null;
            if ((communicationCenterAttachmentMetadataFragment != null ? communicationCenterAttachmentMetadataFragment.getMediaUrl() : null) != null) {
                UUID uuidFromString = UUID.fromString(communicationCenterAttachmentMetadataFragment.getUniqueAttachmentId());
                Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
                String name = communicationCenterAttachmentMetadataFragment.getName();
                String str = name == null ? "" : name;
                AttachmentUploadResponse attachmentUploadResponse2 = new AttachmentUploadResponse(uuidFromString, "", communicationCenterAttachmentMetadataFragment.getMediaUrl(), communicationCenterAttachmentMetadataFragment.getMediaUrl(), EnumC60919c.f242484e, str, communicationCenterAttachmentMetadataFragment.getFileSize() != null ? r2.intValue() : -1L, System.currentTimeMillis());
                String mediaType = communicationCenterAttachmentMetadataFragment.getMediaType();
                attachmentUploadResponse2.m190311i(mediaType != null ? mediaType : "");
                attachmentUploadResponse = attachmentUploadResponse2;
            }
            if (attachmentUploadResponse != null) {
                arrayList.add(attachmentUploadResponse);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CommunicationCenterConversationViewQuery.Conversation getConversation() {
        return this.conversation;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationModel)) {
            return false;
        }
        ConversationModel conversationModel = (ConversationModel) other;
        return Intrinsics.m123810e(this.id, conversationModel.id) && Intrinsics.m123810e(this.state, conversationModel.state) && Intrinsics.m123810e(this.conversation, conversationModel.conversation);
    }

    @NotNull
    /* renamed from: f */
    public final String m182503f() {
        CommunicationCenterMessageDescriptionFragment communicationCenterMessageDescriptionFragment;
        CommunicationCenterMessageFragment.Description description = this.conversation.getCommunicationCenterMessageFragment().getDescription();
        String text = (description == null || (communicationCenterMessageDescriptionFragment = description.getCommunicationCenterMessageDescriptionFragment()) == null) ? null : communicationCenterMessageDescriptionFragment.getText();
        return text == null ? "" : text;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final AbstractC58315b getState() {
        return this.state;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.conversation.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConversationModel(id=" + this.id + ", state=" + this.state + ", conversation=" + this.conversation + ")";
    }

    public /* synthetic */ ConversationModel(String str, AbstractC58315b abstractC58315b, CommunicationCenterConversationViewQuery.Conversation conversation, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "1" : str, (i14 & 2) != 0 ? AbstractC58315b.c.f232073a : abstractC58315b, conversation);
    }
}

package ns1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.serde.Key;
import ge.EgdsButton;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.MessageAttachmentsInput;
import md0.b50;
import md0.uq4;
import md0.vr0;
import md0.w20;
import org.jetbrains.annotations.NotNull;
import os1.AbstractC58315b;
import os1.ConversationModel;
import p699wb.CommunicationCenterConversationViewQuery;
import p699wb.CommunicationCenterSendMessageMutation;
import ps1.AttachmentUploadResponse;
import re.CommunicationCenterAttachmentListFragment;
import re.CommunicationCenterAttachmentMetadataFragment;
import re.CommunicationCenterButton;
import re.CommunicationCenterConversationMetadataFragment;
import re.CommunicationCenterMessageDescriptionFragment;
import re.CommunicationCenterMessageFragment;
import re.CommunicationCenterMessageInputFragment;
import re.CommunicationCenterUiLinkAction;
import re.EgdsButtonFragment;
import re.IconFragment;
import re.UiLinkActionFragment;
import s72.C68042r;
import tr1.C74043a;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import wr1.C80807d;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: ConversationDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 X2\u00020\u0001:\u0001YB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J]\u0010 \u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\fH\u0002¢\u0006\u0004\b$\u0010\u0011JO\u0010(\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\u0006\u0010'\u001a\u00020&2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.JO\u00106\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000426\u00105\u001a2\u0012\u0013\u0012\u001100¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u0013\u0012\u00110\"¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u000f0/H\u0002¢\u0006\u0004\b6\u00107J-\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0002¢\u0006\u0004\b;\u0010<J#\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0002¢\u0006\u0004\b>\u0010?J#\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0002¢\u0006\u0004\bA\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\"\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\f0N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR#\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\f0R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V¨\u0006Z"}, m122960d2 = {"Lns1/m;", "Landroidx/lifecycle/d1;", "La03/j;", "viewModel", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Ltr1/a;", "analytics", "Ltz2/u;", "telemetryProvider", "<init>", "(La03/j;Ljava/lang/String;Ltr1/a;Ltz2/u;)V", "", "Lwb/h$e;", "conversationList", "", "y3", "(Ljava/util/List;)V", GrowthMobileProviderImpl.MESSAGE, "messageId", "Lre/mh;", "messageInput", "Lre/vg;", Key.METADATA, "Lps1/e;", "uploadedAttachments", "Lmd0/u40;", "context", "Lbk0/d;", "viewMetadata", "Lke/l;", "sendMessageWithAttachmentAnalytics", "r3", "(Ljava/lang/String;Ljava/lang/String;Lre/mh;Lre/vg;Ljava/util/List;Lmd0/u40;Lbk0/d;Lke/l;)V", "Los1/a;", "convList", "B3", "msg", "", "isRetry", "z3", "(Ljava/lang/String;Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLbk0/d;)V", "msgId", "Los1/b;", "state", "C3", "(Ljava/lang/String;Los1/b;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "conv", "callback", "s3", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "generatedMessageId", "q3", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "w3", "(Ljava/lang/String;Ljava/util/List;)Lwb/h$e;", "Lre/dh$b;", "t3", "(Ljava/util/List;)Ljava/util/List;", "Lre/dh$a;", "v3", "d", "La03/j;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Ltr1/a;", "getAnalytics", "()Ltr1/a;", "g", "Ltz2/u;", "x3", "()Ltz2/u;", "Law3/e0;", "h", "Law3/e0;", "_conversationModelListState", "Law3/s0;", "i", "Law3/s0;", "u3", "()Law3/s0;", "conversationModelListState", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ns1.m */
/* loaded from: classes18.dex */
public final class C55993m extends AbstractC4086d1 {

    /* renamed from: k */
    public static final int f222252k = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String conversationId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C74043a analytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<List<ConversationModel>> _conversationModelListState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<ConversationModel>> conversationModelListState;

    public C55993m(@NotNull C0083j viewModel, @NotNull String conversationId, @NotNull C74043a analytics, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.viewModel = viewModel;
        this.conversationId = conversationId;
        this.analytics = analytics;
        this.telemetryProvider = telemetryProvider;
        InterfaceC5597e0<List<ConversationModel>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._conversationModelListState = interfaceC5597e0M25784a;
        this.conversationModelListState = interfaceC5597e0M25784a;
    }

    /* renamed from: A3 */
    public static final Unit m174752A3(C55993m c55993m, String str, boolean z14, String str2, List list, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            CommunicationCenterSendMessageMutation.SendCommunicationCenterMessage sendCommunicationCenterMessage = ((CommunicationCenterSendMessageMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getSendCommunicationCenterMessage();
            if (C80807d.m255703c(sendCommunicationCenterMessage)) {
                c55993m.m174757C3(str, AbstractC58315b.d.f232074a);
            } else {
                c55993m.m174757C3(str, AbstractC58315b.a.f232071a);
            }
            InterfaceC74589u.a.m234666c(c55993m.telemetryProvider, new SystemEvent("SharedUIAndroid_CommunicationCenterSendMessageMutation", EnumC86408b.f356600e), C41076s.m123584f(new Pair("status", C80807d.m255703c(sendCommunicationCenterMessage) ? "success" : "failed")), null, null, 12, null);
            c55993m.analytics.m233484v(sendCommunicationCenterMessage);
        } else if (result instanceof AbstractC76863d.Loading) {
            if (z14) {
                c55993m.m174757C3(str, AbstractC58315b.b.f232072a);
            } else {
                c55993m.m174758q3(str, str2, list);
            }
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            c55993m.m174757C3(str, AbstractC58315b.a.f232071a);
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            CommunicationCenterSendMessageMutation.Data data = (CommunicationCenterSendMessageMutation.Data) error.mo240752a();
            c55993m.analytics.m233484v(data != null ? data.getSendCommunicationCenterMessage() : null);
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c != null) {
                Iterator<T> it = listM240754c.iterator();
                while (it.hasNext()) {
                    InterfaceC74589u.a.m234666c(c55993m.telemetryProvider, new SystemEvent("SharedUIAndroid_CommunicationCenterSendMessageMutation", EnumC86408b.f356602g), C41076s.m123584f(new Pair("error", ((EGError) it.next()).getMessage())), null, null, 12, null);
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: D3 */
    public static final Unit m174753D3(AbstractC58315b abstractC58315b, C55993m c55993m, int i14, ConversationModel convToUpdate) {
        Intrinsics.checkNotNullParameter(convToUpdate, "convToUpdate");
        ConversationModel conversationModelM182498b = ConversationModel.m182498b(convToUpdate, null, abstractC58315b, null, 5, null);
        List<ConversationModel> listT1 = CollectionsKt.m123358t1(c55993m._conversationModelListState.getValue());
        listT1.set(i14, conversationModelM182498b);
        c55993m.m174756B3(listT1);
        return Unit.f159932a;
    }

    /* renamed from: B3 */
    public final void m174756B3(List<ConversationModel> convList) {
        this._conversationModelListState.setValue(convList);
    }

    /* renamed from: C3 */
    public final void m174757C3(String msgId, final AbstractC58315b state) {
        m174760s3(msgId, new Function2() { // from class: ns1.l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C55993m.m174753D3(state, this, ((Integer) obj).intValue(), (ConversationModel) obj2);
            }
        });
    }

    @NotNull
    public final C74043a getAnalytics() {
        return this.analytics;
    }

    /* renamed from: q3 */
    public final void m174758q3(String generatedMessageId, String msg, List<AttachmentUploadResponse> uploadedAttachments) {
        ConversationModel conversationModel = new ConversationModel(generatedMessageId, AbstractC58315b.b.f232072a, m174764w3(msg, uploadedAttachments));
        List<ConversationModel> listT1 = CollectionsKt.m123358t1(this._conversationModelListState.getValue());
        listT1.add(0, conversationModel);
        m174756B3(listT1);
    }

    /* renamed from: r3 */
    public final void m174759r3(@NotNull String message, String messageId, @NotNull CommunicationCenterMessageInputFragment messageInput, @NotNull CommunicationCenterConversationMetadataFragment metadata, @NotNull List<AttachmentUploadResponse> uploadedAttachments, @NotNull ContextInput context, ViewMetadata viewMetadata, ClientSideAnalytics sendMessageWithAttachmentAnalytics) {
        String string;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageInput, "messageInput");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(uploadedAttachments, "uploadedAttachments");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsEmpty = uploadedAttachments.isEmpty();
        if (!zIsEmpty && sendMessageWithAttachmentAnalytics != null) {
            C68042r.m213549l(this.analytics.getTracking(), sendMessageWithAttachmentAnalytics);
        }
        if (StringsKt.m130339n0(message) && zIsEmpty) {
            return;
        }
        String str = this.conversationId;
        if (messageId == null) {
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            string = uuidRandomUUID.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = messageId;
        }
        m174767z3(str, context, message, string, uploadedAttachments, messageId != null, viewMetadata);
        if (messageId == null) {
            this.analytics.m233485w(messageInput);
        } else {
            this.analytics.m233486x(metadata);
        }
    }

    /* renamed from: s3 */
    public final void m174760s3(String msgId, Function2<? super Integer, ? super ConversationModel, Unit> callback) {
        int iNextIndex;
        List<ConversationModel> value = this._conversationModelListState.getValue();
        ListIterator<ConversationModel> listIterator = value.listIterator(value.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            } else if (Intrinsics.m123810e(listIterator.previous().getId(), msgId)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0) {
            callback.invoke(Integer.valueOf(iNextIndex), this._conversationModelListState.getValue().get(iNextIndex));
        }
    }

    /* renamed from: t3 */
    public final List<CommunicationCenterMessageFragment.AttachmentList> m174761t3(List<AttachmentUploadResponse> uploadedAttachments) {
        List<AttachmentUploadResponse> list = uploadedAttachments;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (AttachmentUploadResponse attachmentUploadResponse : list) {
            Companion.EnumC90016a enumC90016aM174771a = Companion.EnumC90016a.INSTANCE.m174771a(attachmentUploadResponse.getMediaType());
            IconFragment iconFragment = new IconFragment("", enumC90016aM174771a.getId(), enumC90016aM174771a.getToken(), null, null, null, null, null);
            arrayList.add(new CommunicationCenterMessageFragment.AttachmentList("", new CommunicationCenterAttachmentListFragment(new CommunicationCenterAttachmentListFragment.Action("", new UiLinkActionFragment("", null, new UiLinkActionFragment.Resource("", attachmentUploadResponse.getDownloadUrl()), uq4.f202407h)), new CommunicationCenterAttachmentListFragment.Button("", new EgdsButtonFragment(null, false, attachmentUploadResponse.getFileName(), new EgdsButtonFragment.Icon("", iconFragment))), new CommunicationCenterAttachmentListFragment.Metadata("", new CommunicationCenterAttachmentMetadataFragment(attachmentUploadResponse.getFileName(), attachmentUploadResponse.getMediaType(), attachmentUploadResponse.getDownloadUrl(), attachmentUploadResponse.getAttachmentId().toString(), enumC90016aM174771a.getIsDocument(), Integer.valueOf((int) attachmentUploadResponse.getFileSize()), new CommunicationCenterAttachmentMetadataFragment.Icon("", iconFragment))))));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<List<ConversationModel>> m174762u3() {
        return this.conversationModelListState;
    }

    /* renamed from: v3 */
    public final List<CommunicationCenterMessageFragment.Attachment> m174763v3(List<AttachmentUploadResponse> uploadedAttachments) {
        List<AttachmentUploadResponse> list = uploadedAttachments;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (AttachmentUploadResponse attachmentUploadResponse : list) {
            arrayList.add(new CommunicationCenterMessageFragment.Attachment("", new CommunicationCenterButton(new CommunicationCenterButton.Action("", new CommunicationCenterUiLinkAction(null, new CommunicationCenterUiLinkAction.Resource(attachmentUploadResponse.getDownloadUrl()), uq4.f202407h, new CommunicationCenterUiLinkAction.Analytics("", new ClientSideAnalytics("", "", vr0.f205000g)))), new CommunicationCenterButton.Button("", new EgdsButton("", null, false, new EgdsButton.Icon("", new Icon("attach_file", "", null, "icon__attach_file", null, null, null)), attachmentUploadResponse.getFileName(), null)))));
        }
        return arrayList;
    }

    /* renamed from: w3 */
    public final CommunicationCenterConversationViewQuery.Conversation m174764w3(String message, List<AttachmentUploadResponse> uploadedAttachments) {
        return new CommunicationCenterConversationViewQuery.Conversation("", new CommunicationCenterMessageFragment(w20.f205205i, !uploadedAttachments.isEmpty() ? m174763v3(uploadedAttachments) : null, m174761t3(uploadedAttachments), null, null, !StringsKt.m130339n0(message) ? new CommunicationCenterMessageFragment.Description("", new CommunicationCenterMessageDescriptionFragment(message, null, C41062e.m123518e(new CommunicationCenterMessageDescriptionFragment.TextList("", new EgdsPlainText(message, null), null)))) : null, b50.f188356h, null, "", null, null));
    }

    @NotNull
    /* renamed from: x3, reason: from getter */
    public final InterfaceC74589u getTelemetryProvider() {
        return this.telemetryProvider;
    }

    /* renamed from: y3 */
    public final void m174766y3(@NotNull List<CommunicationCenterConversationViewQuery.Conversation> conversationList) {
        Intrinsics.checkNotNullParameter(conversationList, "conversationList");
        List<CommunicationCenterConversationViewQuery.Conversation> list = conversationList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            i14++;
            arrayList.add(new ConversationModel(String.valueOf(i14), null, (CommunicationCenterConversationViewQuery.Conversation) it.next(), 2, null));
        }
        m174756B3(CollectionsKt.m123322Y0(arrayList));
    }

    /* renamed from: z3 */
    public final void m174767z3(String conversationId, ContextInput context, final String msg, final String messageId, final List<AttachmentUploadResponse> uploadedAttachments, final boolean isRetry, ViewMetadata viewMetadata) {
        AbstractC46506w0 abstractC46506w0M146517a;
        C0083j c0083j = this.viewModel;
        if (uploadedAttachments.isEmpty()) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        } else {
            List<AttachmentUploadResponse> list = uploadedAttachments;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String string = ((AttachmentUploadResponse) it.next()).getAttachmentId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add(string);
            }
            abstractC46506w0M146517a = new AbstractC46506w0.Present(new MessageAttachmentsInput(new AbstractC46506w0.Present(arrayList)));
        }
        C0083j.m232r3(c0083j, new CommunicationCenterSendMessageMutation(context, conversationId, msg, abstractC46506w0M146517a), null, viewMetadata, new Function1() { // from class: ns1.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55993m.m174752A3(this.f222244d, messageId, isRetry, msg, uploadedAttachments, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}

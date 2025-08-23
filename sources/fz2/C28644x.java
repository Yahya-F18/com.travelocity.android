package fz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.p063eg.clickstream.serde.Key;
import com.vacsdk.vacwebsocket.model.MessageData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41399e;
import kotlin.text.Regex;
import ma.C46466c0;
import ma.C46504v0;
import md0.hn0;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import p618te.VacDynamicCardFragment;
import p618te.VacQuickReplyItem;
import p618te.VirtualAgentControlFileItemFragment;
import p618te.VirtualAgentControlInboundCardMessageFragment;
import p618te.VirtualAgentControlInboundDynamicCardMessageFragment;
import p618te.VirtualAgentControlInboundFileMessageFragment;
import p618te.VirtualAgentControlInboundMessageFragment;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlInboundQuickReplyFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p618te.VirtualAgentControlOutboundFileMessageElementFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;
import p618te.VirtualAgentControlOutboundTextMessageElementFragment;
import p699wb.C79090n1;
import qa.C62139a;
import re.VirtualAgentControlChatHistoryFragment;
import ry2.C66871a;
import vx2.InboundMsgData;
import wx2.C81041b;
import wx2.EnumC81040a;

/* compiled from: VirtualAgentJsonToGraphQlConvertor.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J+\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u00100.j\b\u0012\u0004\u0012\u00020\u0010`/2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b0\u00101J\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002030\f2\u0006\u00102\u001a\u00020!H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b8\u00107J\u0017\u0010:\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010;J!\u0010@\u001a\u0004\u0018\u00010\u00102\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u0004\u0018\u00010\u00102\u0006\u0010=\u001a\u00020\t2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Lfz2/x;", "", "<init>", "()V", "Lfz2/v;", "outboundMessageData", "Lre/pg0$a;", "k", "(Lfz2/v;)Lre/pg0$a;", "Lte/n9;", "s", "(Lfz2/v;)Lte/n9;", "", "Lte/n9$a;", "r", "(Lfz2/v;)Ljava/util/List;", "", "date", "timeStamp", "bold", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lre/pg0$a;", "Lfz2/u;", "outboundMessageElementData", "b", "(Lfz2/u;)Lre/pg0$a;", "j", "q", "(Lfz2/u;)Lte/n9;", "p", "(Lfz2/u;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "jsonStr", "Lte/b8;", "l", "(Ljava/lang/String;)Lte/b8;", "Lte/m2;", "m", "(Ljava/lang/String;)Lte/m2;", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Lcom/vacsdk/vacwebsocket/model/MessageData;", "messageData", "Lvx2/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageData;)Lvx2/x;", "conversation", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "h", "(Ljava/util/List;)Ljava/util/HashSet;", "inboundMessageFrag", "Lte/z3;", "i", "(Lte/b8;)Ljava/util/List;", "o", "(Ljava/lang/String;)Lre/pg0$a;", "n", "jsonString", "e", "(Ljava/lang/String;)Ljava/lang/String;", "Lte/d8;", "it", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(Lte/d8;I)Ljava/lang/String;", "g", "(Lte/n9;I)Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz2.x */
/* loaded from: classes2.dex */
public final class C28644x {
    /* renamed from: a */
    public final InboundMsgData m85341a(@NotNull String conversationId, @NotNull MessageData messageData) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageData, "messageData");
        String strM85345e = m85345e(messageData.getText());
        try {
            VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragmentM85352l = m85352l(messageData.getText());
            if (virtualAgentControlInboundMessageFragmentM85352l != null) {
                return new InboundMsgData(new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlInboundMessageGroup", null, new VirtualAgentControlInboundMessageGroupFragment("", C41062e.m123518e(new VirtualAgentControlInboundMessageGroupFragment.Message("VirtualAgentControlInboundMessage", virtualAgentControlInboundMessageFragmentM85352l)), "", "VirtualAgentControlInboundMessageGroup"), null, null), m85349i(virtualAgentControlInboundMessageFragmentM85352l), strM85345e, conversationId);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public final VirtualAgentControlChatHistoryFragment.Message m85342b(@NotNull VacOutboundMessageElementFileData outboundMessageElementData) {
        Intrinsics.checkNotNullParameter(outboundMessageElementData, "outboundMessageElementData");
        return m85350j(outboundMessageElementData);
    }

    @NotNull
    /* renamed from: c */
    public final VirtualAgentControlChatHistoryFragment.Message m85343c(@NotNull VacOutboundMessageElementTextData outboundMessageData) {
        Intrinsics.checkNotNullParameter(outboundMessageData, "outboundMessageData");
        return m85351k(outboundMessageData);
    }

    @NotNull
    /* renamed from: d */
    public final VirtualAgentControlChatHistoryFragment.Message m85344d(@NotNull String date, @NotNull String timeStamp, List<String> bold) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        return new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlChatHistoryFragment", new VirtualAgentControlMessageSeparatorFragment(date, timeStamp, "VirtualAgentControlMessageSeparatorFragment", bold != null ? new VirtualAgentControlMessageSeparatorFragment.Style(bold) : null), null, null, null);
    }

    /* renamed from: e */
    public final String m85345e(String jsonString) {
        AbstractC19433k abstractC19433kM53965D;
        try {
            C19435m c19435m = (C19435m) new C19427e().m53906l(jsonString, C19435m.class);
            C19435m c19435mM53967F = c19435m != null ? c19435m.m53967F(Key.METADATA) : null;
            if (c19435mM53967F != null && (abstractC19433kM53965D = c19435mM53967F.m53965D("messageId")) != null) {
                String strMo53949o = abstractC19433kM53965D.mo53949o();
                if (strMo53949o != null) {
                    return strMo53949o;
                }
            }
            return "";
        } catch (Exception e14) {
            C81041b.f334779a.m256330d(EnumC81040a.f334775g, "CustomQueue:getMessageID", e14.getMessage(), C41076s.m123584f(TuplesKt.m122991a("payload", jsonString)));
            return "";
        }
    }

    /* renamed from: f */
    public final String m85346f(VirtualAgentControlInboundMessageGroupFragment it, int index) {
        VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragment = it.m225506b().get(index).getVirtualAgentControlInboundMessageFragment();
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = virtualAgentControlInboundMessageFragment.getVirtualAgentControlInboundDynamicCardMessageFragment();
        String messageId = virtualAgentControlInboundDynamicCardMessageFragment != null ? virtualAgentControlInboundDynamicCardMessageFragment.getMetadata().getOnVirtualAgentControlMessageMetadata().getMessageId() : null;
        VirtualAgentControlInboundCardMessageFragment virtualAgentControlInboundCardMessageFragment = virtualAgentControlInboundMessageFragment.getVirtualAgentControlInboundCardMessageFragment();
        if (virtualAgentControlInboundCardMessageFragment != null) {
            messageId = virtualAgentControlInboundCardMessageFragment.getMetadata().getOnVirtualAgentControlMessageMetadata().getMessageId();
        }
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = virtualAgentControlInboundMessageFragment.getVirtualAgentControlInboundTextMessageFragment();
        if (virtualAgentControlInboundTextMessageFragment != null) {
            messageId = virtualAgentControlInboundTextMessageFragment.getMetadata().getOnVirtualAgentControlMessageMetadata().getMessageId();
        }
        VirtualAgentControlInboundFileMessageFragment virtualAgentControlInboundFileMessageFragment = virtualAgentControlInboundMessageFragment.getVirtualAgentControlInboundFileMessageFragment();
        return virtualAgentControlInboundFileMessageFragment != null ? virtualAgentControlInboundFileMessageFragment.getMetadata().getOnVirtualAgentControlMessageMetadata().getMessageId() : messageId;
    }

    /* renamed from: g */
    public final String m85347g(VirtualAgentControlOutboundMessageElementGroupFragment it, int index) {
        String messageId;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata;
        String messageId2;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata2;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message = it.m226031a().get(index);
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment = message.getVirtualAgentControlOutboundFileMessageElementFragment();
        if (virtualAgentControlOutboundFileMessageElementFragment == null || (metadata2 = virtualAgentControlOutboundFileMessageElementFragment.getMetadata()) == null || (messageId = metadata2.getMessageId()) == null) {
            messageId = null;
        }
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = message.getVirtualAgentControlOutboundTextMessageElementFragment();
        return (virtualAgentControlOutboundTextMessageElementFragment == null || (metadata = virtualAgentControlOutboundTextMessageElementFragment.getMetadata()) == null || (messageId2 = metadata.getMessageId()) == null) ? messageId : messageId2;
    }

    @NotNull
    /* renamed from: h */
    public final HashSet<String> m85348h(@NotNull List<VirtualAgentControlChatHistoryFragment.Message> conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        HashSet<String> hashSet = new HashSet<>();
        for (VirtualAgentControlChatHistoryFragment.Message message : conversation) {
            VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment = message.getVirtualAgentControlInboundMessageGroupFragment();
            if (virtualAgentControlInboundMessageGroupFragment != null) {
                int size = virtualAgentControlInboundMessageGroupFragment.m225506b().size();
                for (int i14 = 0; i14 < size; i14++) {
                    String strM85346f = m85346f(virtualAgentControlInboundMessageGroupFragment, i14);
                    if (strM85346f != null) {
                        hashSet.add(strM85346f);
                    }
                }
            }
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = message.getVirtualAgentControlOutboundMessageElementGroupFragment();
            if (virtualAgentControlOutboundMessageElementGroupFragment != null) {
                int size2 = virtualAgentControlOutboundMessageElementGroupFragment.m226031a().size();
                for (int i15 = 0; i15 < size2; i15++) {
                    String strM85347g = m85347g(virtualAgentControlOutboundMessageElementGroupFragment, i15);
                    if (strM85347g != null) {
                        hashSet.add(strM85347g);
                    }
                }
            }
        }
        return hashSet;
    }

    @NotNull
    /* renamed from: i */
    public final List<VacQuickReplyItem> m85349i(@NotNull VirtualAgentControlInboundMessageFragment inboundMessageFrag) {
        List<VirtualAgentControlInboundQuickReplyFragment.QuickReply> listM225607c;
        List<VirtualAgentControlInboundTextMessageFragment.QuickReply> listM226006e;
        List<VirtualAgentControlInboundDynamicCardMessageFragment.QuickReply> listM226198i;
        Intrinsics.checkNotNullParameter(inboundMessageFrag, "inboundMessageFrag");
        ArrayList arrayList = new ArrayList();
        VirtualAgentControlInboundDynamicCardMessageFragment virtualAgentControlInboundDynamicCardMessageFragment = inboundMessageFrag.getVirtualAgentControlInboundDynamicCardMessageFragment();
        if (virtualAgentControlInboundDynamicCardMessageFragment != null && (listM226198i = virtualAgentControlInboundDynamicCardMessageFragment.m226198i()) != null) {
            Iterator<T> it = listM226198i.iterator();
            while (it.hasNext()) {
                arrayList.add(((VirtualAgentControlInboundDynamicCardMessageFragment.QuickReply) it.next()).getVacQuickReplyItem());
            }
        }
        VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragment = inboundMessageFrag.getVirtualAgentControlInboundTextMessageFragment();
        if (virtualAgentControlInboundTextMessageFragment != null && (listM226006e = virtualAgentControlInboundTextMessageFragment.m226006e()) != null) {
            Iterator<T> it4 = listM226006e.iterator();
            while (it4.hasNext()) {
                arrayList.add(((VirtualAgentControlInboundTextMessageFragment.QuickReply) it4.next()).getVacQuickReplyItem());
            }
        }
        VirtualAgentControlInboundQuickReplyFragment virtualAgentControlInboundQuickReplyFragment = inboundMessageFrag.getVirtualAgentControlInboundQuickReplyFragment();
        if (virtualAgentControlInboundQuickReplyFragment != null && (listM225607c = virtualAgentControlInboundQuickReplyFragment.m225607c()) != null) {
            Iterator<T> it5 = listM225607c.iterator();
            while (it5.hasNext()) {
                arrayList.add(((VirtualAgentControlInboundQuickReplyFragment.QuickReply) it5.next()).getVacQuickReplyItem());
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: j */
    public final VirtualAgentControlChatHistoryFragment.Message m85350j(@NotNull VacOutboundMessageElementFileData outboundMessageElementData) {
        Intrinsics.checkNotNullParameter(outboundMessageElementData, "outboundMessageElementData");
        return new VirtualAgentControlChatHistoryFragment.Message("virtualAgentControlOutboundMessageElementGroup", null, null, m85357q(outboundMessageElementData), null);
    }

    @NotNull
    /* renamed from: k */
    public final VirtualAgentControlChatHistoryFragment.Message m85351k(@NotNull VacOutboundMessageElementTextData outboundMessageData) {
        Intrinsics.checkNotNullParameter(outboundMessageData, "outboundMessageData");
        return new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlOutboundMessageGroup", null, null, m85359s(outboundMessageData), null);
    }

    /* renamed from: l */
    public final VirtualAgentControlInboundMessageFragment m85352l(@NotNull String jsonStr) {
        C79090n1.VirtualAgentControlAndroidParse virtualAgentControlAndroidParse;
        C79090n1.Component component;
        VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment;
        List<VirtualAgentControlInboundMessageGroupFragment.Message> listM225506b;
        VirtualAgentControlInboundMessageGroupFragment.Message message;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            C79090n1.Data data = (C79090n1.Data) C46504v0.m146508f(new C79090n1(), C62139a.m193571c(new Buffer().writeUtf8(C41399e.m130387f("\n            {\n                \"data\": {\n                    \"virtualAgentControlAndroidParse\": {\n                        \"component\": {\n                            \"__typename\": \"VirtualAgentControlInboundMessageGroup\",\n                             \"messages\": [" + jsonStr + "]\n                        }\n                    }\n                }\n            }\n            "))), C46466c0.f186428i, null, 4, null).data;
            if (data == null || (virtualAgentControlAndroidParse = data.getVirtualAgentControlAndroidParse()) == null || (component = virtualAgentControlAndroidParse.getComponent()) == null || (virtualAgentControlInboundMessageGroupFragment = component.getVirtualAgentControlInboundMessageGroupFragment()) == null || (listM225506b = virtualAgentControlInboundMessageGroupFragment.m225506b()) == null || (message = listM225506b.get(0)) == null) {
                return null;
            }
            return message.getVirtualAgentControlInboundMessageFragment();
        } catch (Exception e14) {
            C81041b.f334779a.m256330d(EnumC81040a.f334775g, "parseJsonAsResponse", e14.getMessage(), C41076s.m123584f(TuplesKt.m122991a("payload", jsonStr)));
            return null;
        }
    }

    /* renamed from: m */
    public final VacDynamicCardFragment m85353m(@NotNull String jsonStr) {
        C79090n1.VirtualAgentControlAndroidParse virtualAgentControlAndroidParse;
        C79090n1.Component component;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            C79090n1.Data data = (C79090n1.Data) C46504v0.m146510h(new C79090n1(), C62139a.m193571c(new Buffer().writeUtf8(C41399e.m130387f("\n            {\n                \"data\": {\n                    \"virtualAgentControlAndroidParse\": {\n                        \"component\": " + jsonStr + "\n                    }\n                }\n            }\n            "))), null, null, null, 14, null).data;
            VacDynamicCardFragment vacDynamicCardFragment = (data == null || (virtualAgentControlAndroidParse = data.getVirtualAgentControlAndroidParse()) == null || (component = virtualAgentControlAndroidParse.getComponent()) == null) ? null : component.getVacDynamicCardFragment();
            if (vacDynamicCardFragment != null) {
                return vacDynamicCardFragment;
            }
            throw new NullPointerException("DCFParsing_failed");
        } catch (Exception e14) {
            VacDynamicCardFragment vacDynamicCardFragmentM209649a = C66871a.m209649a();
            C81041b.f334779a.m256330d(EnumC81040a.f334775g, "parseJsonDynamicCard", e14.getMessage(), C41076s.m123584f(TuplesKt.m122991a("payload", jsonStr)));
            return vacDynamicCardFragmentM209649a;
        }
    }

    /* renamed from: n */
    public final VirtualAgentControlChatHistoryFragment.Message m85354n(@NotNull String jsonStr) {
        C79090n1.Data data;
        C79090n1.VirtualAgentControlAndroidParse virtualAgentControlAndroidParse;
        C79090n1.Component component;
        VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            data = (C79090n1.Data) C46504v0.m146508f(new C79090n1(), C62139a.m193571c(new Buffer().writeUtf8(C41399e.m130387f("\n            {\n                \"data\": {\n                    \"virtualAgentControlAndroidParse\": {\n                        \"component\": {\n                            \"__typename\": \"VirtualAgentControlOutboundMessageElementGroup\",\n                             \"messages\": [" + jsonStr + "]\n                        }\n                    }\n                }\n            }\n            "))), C46466c0.f186428i, null, 4, null).data;
        } catch (Exception e14) {
            C81041b.f334779a.m256330d(EnumC81040a.f334775g, "parseJsonOutboundFileMessageElement", e14.getMessage(), C41076s.m123584f(TuplesKt.m122991a("payload", jsonStr)));
        }
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment = (data == null || (virtualAgentControlAndroidParse = data.getVirtualAgentControlAndroidParse()) == null || (component = virtualAgentControlAndroidParse.getComponent()) == null || (virtualAgentControlOutboundMessageElementGroupFragment = component.getVirtualAgentControlOutboundMessageElementGroupFragment()) == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message = listM226031a.get(0)) == null) ? null : message.getVirtualAgentControlOutboundFileMessageElementFragment();
        if (virtualAgentControlOutboundFileMessageElementFragment == null) {
            return null;
        }
        String status = virtualAgentControlOutboundFileMessageElementFragment.getStatus();
        if (status == null) {
            status = "";
        }
        return new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlOutboundMessageElementGroup", null, null, new VirtualAgentControlOutboundMessageElementGroupFragment(C41062e.m123518e(new VirtualAgentControlOutboundMessageElementGroupFragment.Message("VirtualAgentControlOutboundMessageElement", virtualAgentControlOutboundFileMessageElementFragment, null)), status, "VirtualAgentControlOutboundMessageElementGroup"), null);
    }

    /* renamed from: o */
    public final VirtualAgentControlChatHistoryFragment.Message m85355o(@NotNull String jsonStr) {
        C79090n1.Data data;
        C79090n1.VirtualAgentControlAndroidParse virtualAgentControlAndroidParse;
        C79090n1.Component component;
        VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            data = (C79090n1.Data) C46504v0.m146508f(new C79090n1(), C62139a.m193571c(new Buffer().writeUtf8(C41399e.m130387f("\n            {\n                \"data\": {\n                    \"virtualAgentControlAndroidParse\": {\n                        \"component\": {\n                            \"__typename\": \"VirtualAgentControlOutboundMessageElementGroup\",\n                             \"messages\": [" + jsonStr + "]\n                        }\n                    }\n                }\n            }\n            "))), C46466c0.f186428i, null, 4, null).data;
        } catch (Exception e14) {
            C81041b.f334779a.m256330d(EnumC81040a.f334775g, "parseJsonOutboundTextMessageElement", e14.getMessage(), C41076s.m123584f(TuplesKt.m122991a("payload", jsonStr)));
        }
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment = (data == null || (virtualAgentControlAndroidParse = data.getVirtualAgentControlAndroidParse()) == null || (component = virtualAgentControlAndroidParse.getComponent()) == null || (virtualAgentControlOutboundMessageElementGroupFragment = component.getVirtualAgentControlOutboundMessageElementGroupFragment()) == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message = listM226031a.get(0)) == null) ? null : message.getVirtualAgentControlOutboundTextMessageElementFragment();
        if (virtualAgentControlOutboundTextMessageElementFragment == null) {
            return null;
        }
        String status = virtualAgentControlOutboundTextMessageElementFragment.getStatus();
        if (status == null) {
            status = "";
        }
        return new VirtualAgentControlChatHistoryFragment.Message("VirtualAgentControlOutboundMessageGroup", null, null, new VirtualAgentControlOutboundMessageElementGroupFragment(C41062e.m123518e(new VirtualAgentControlOutboundMessageElementGroupFragment.Message("VirtualAgentControlOutboundMessageElement", null, virtualAgentControlOutboundTextMessageElementFragment)), status, "VirtualAgentControlOutboundMessageElementGroup"), null);
    }

    @NotNull
    /* renamed from: p */
    public final List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> m85356p(@NotNull VacOutboundMessageElementFileData outboundMessageElementData) {
        Intrinsics.checkNotNullParameter(outboundMessageElementData, "outboundMessageElementData");
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata = new VirtualAgentControlOutboundFileMessageElementFragment.Metadata(outboundMessageElementData.getMessageId(), outboundMessageElementData.getTimeStamp(), outboundMessageElementData.getNewMessageAccessibilityAnnouncement(), outboundMessageElementData.getAccessibilityLabel(), "VirtualAgentControlMessageMetadata");
        String status = outboundMessageElementData.getStatus();
        VirtualAgentControlFileItemFragment.Icon icon = new VirtualAgentControlFileItemFragment.Icon("upload_attachment");
        hn0 hn0Var = hn0.f192393i;
        return C41062e.m123518e(new VirtualAgentControlOutboundMessageElementGroupFragment.Message("VirtualAgentControlOutboundMessageElement", new VirtualAgentControlOutboundFileMessageElementFragment(C41062e.m123518e(new VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList("", new VirtualAgentControlFileItemFragment(new VirtualAgentControlFileItemFragment.AttachmentLink("", new VirtualAgentControlFileItemFragment.OnEGDSStandardLink(outboundMessageElementData.getName(), false, hn0Var, icon, new VirtualAgentControlFileItemFragment.Action(false, new VirtualAgentControlFileItemFragment.Resource("", new VirtualAgentControlFileItemFragment.OnURI(outboundMessageElementData.getMediaURL(), "")), new Regex("\\$\\{filename\\}").replace(new Regex("\\$\\{filetype\\}").replace(outboundMessageElementData.getAttachmentAccessibilityLabelTemplate(), outboundMessageElementData.getMediaType()), outboundMessageElementData.getName()), ""), "")), new VirtualAgentControlFileItemFragment.AttachmentMetadata(outboundMessageElementData.getMediaType(), outboundMessageElementData.getMediaURL(), outboundMessageElementData.getName(), outboundMessageElementData.getMessageId())))), status, metadata, ""), null));
    }

    @NotNull
    /* renamed from: q */
    public final VirtualAgentControlOutboundMessageElementGroupFragment m85357q(@NotNull VacOutboundMessageElementFileData outboundMessageElementData) {
        Intrinsics.checkNotNullParameter(outboundMessageElementData, "outboundMessageElementData");
        return new VirtualAgentControlOutboundMessageElementGroupFragment(m85356p(outboundMessageElementData), outboundMessageElementData.getStatus(), "VirtualAgentControlOutboundMessageElementGroup");
    }

    @NotNull
    /* renamed from: r */
    public final List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> m85358r(@NotNull VacOutboundMessageElementTextData outboundMessageData) {
        Intrinsics.checkNotNullParameter(outboundMessageData, "outboundMessageData");
        String messageId = outboundMessageData.getMessageId();
        String timeStamp = outboundMessageData.getTimeStamp();
        return C41062e.m123518e(new VirtualAgentControlOutboundMessageElementGroupFragment.Message("VirtualAgentControlOutboundMessage", null, new VirtualAgentControlOutboundTextMessageElementFragment(outboundMessageData.getMessage(), outboundMessageData.getStatus(), null, new VirtualAgentControlOutboundTextMessageElementFragment.Metadata(messageId, outboundMessageData.getNewMessageAccessibilityAnnouncement(), outboundMessageData.getAccessibilityLabel(), timeStamp, "VirtualAgentControlMessageMetadata"), "VirtualAgentControlOutboundMessage")));
    }

    @NotNull
    /* renamed from: s */
    public final VirtualAgentControlOutboundMessageElementGroupFragment m85359s(@NotNull VacOutboundMessageElementTextData outboundMessageData) {
        Intrinsics.checkNotNullParameter(outboundMessageData, "outboundMessageData");
        return new VirtualAgentControlOutboundMessageElementGroupFragment(m85358r(outboundMessageData), outboundMessageData.getStatus(), "VirtualAgentControlOutboundMessageElementGroup");
    }
}

package px2;

import android.content.Context;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import fz2.C28633m;
import fz2.VacOutboundMessageElementFileData;
import fz2.VacOutboundMessageElementTextData;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import p618te.VacQuickReplyItem;
import p699wb.ActiveConversationQuery;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import p699wb.VirtualAgentControlCoachmarkQuery;
import re.VirtualAgentControlChatHistoryFragment;
import vx2.AbstractC78544y;
import vx2.C78511f;
import vx2.EnumC78540u;
import vx2.ParticipantData;

/* compiled from: ConversationDataSource.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0010H&¢\u0006\u0004\b\u001c\u0010\u001aJ%\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0007H&¢\u0006\u0004\b*\u0010\u001fJ\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b,\u0010-J9\u00101\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00022\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H&¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u000203H&¢\u0006\u0004\b5\u00106J#\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u0007072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b9\u0010:J'\u0010<\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010;\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u0007H&¢\u0006\u0004\b<\u0010\u001fJ\u001f\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b>\u0010:J!\u0010@\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010?\u001a\u0004\u0018\u00010=H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H&¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0010H&¢\u0006\u0004\bD\u0010\u001aJ\u0017\u0010F\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\u0004H&¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00102\b\u0010I\u001a\u0004\u0018\u00010HH&¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u00102\u0006\u0010L\u001a\u00020\u0002H&¢\u0006\u0004\bM\u0010\u0018J\u001f\u0010Q\u001a\u00020\u00102\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u0002H&¢\u0006\u0004\bQ\u0010RJ\u0019\u0010U\u001a\u00020\u00102\b\u0010T\u001a\u0004\u0018\u00010SH&¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u00102\u0006\u0010X\u001a\u00020WH&¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u0004H&¢\u0006\u0004\b\\\u0010GR.\u0010d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u00020^0]8&@&X¦\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR.\u0010g\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020\u00020^0]8&@&X¦\u000e¢\u0006\f\u001a\u0004\be\u0010a\"\u0004\bf\u0010cR\"\u0010m\u001a\b\u0012\u0004\u0012\u00020h078&@&X¦\u000e¢\u0006\f\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010p\u001a\b\u0012\u0004\u0012\u000203078&@&X¦\u000e¢\u0006\f\u001a\u0004\bn\u0010j\"\u0004\bo\u0010lR$\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010q8&@&X¦\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001e\u0010z\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010\u0018R\u001f\u0010\u0080\u0001\u001a\u0004\u0018\u00010{8&@&X¦\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u001f\u0010\u0081\u0001\u001a\u00020\u00048&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010C\"\u0005\b\u0082\u0001\u0010GR\u001f\u0010\u0085\u0001\u001a\u00020\u00048&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010C\"\u0005\b\u0084\u0001\u0010GR/\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008d\u0001"}, m122960d2 = {"Lpx2/a;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "isSameChat", "Law3/s0;", "", "Lre/pg0$a;", "i", "(Ljava/lang/String;Ljava/lang/Boolean;)Law3/s0;", "Lvx2/c0;", "x2", "(Ljava/lang/String;)Law3/s0;", "messageId", "status", "", "n3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "token", "subscriptionId", "l2", "(Ljava/lang/String;Ljava/lang/String;)V", "h0", "(Ljava/lang/String;)V", "g1", "()V", "A0", "T0", "conversation", "D2", "(Ljava/lang/String;Ljava/util/List;)V", "Lfz2/v;", "outboundMessage", "J2", "(Ljava/lang/String;Lfz2/v;)V", "Lfz2/u;", "outboundMessageElement", "j1", "(Ljava/lang/String;Lfz2/u;)V", "Lwb/b$e;", "participants", "E0", "Lte/z3;", "H2", "(Ljava/lang/String;)Ljava/util/List;", "separatorData", "timeStamp", "bold", "y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lvx2/y;", "indicatorStatus", "g2", "(Lvx2/y;)V", "Law3/e0;", "Lwb/o1$a;", "M2", "(Ljava/lang/String;)Law3/e0;", "chatBotPopList", "m0", "Lwb/p1$d;", "k2", "chatCoachMark", "g", "(Ljava/lang/String;Lwb/p1$d;)V", "F1", "()Z", "Y0", "value", "F0", "(Z)V", "Lte/y1$b;", "chatCapabilities", "b2", "(Lte/y1$b;)V", "author", "t", "Landroid/content/Context;", "appContext", "conversationType", "o", "(Landroid/content/Context;Ljava/lang/String;)V", "Lte/y1$c;", "notificationConfig", "f1", "(Lte/y1$c;)V", "Lvx2/f;", "chatFooterStates", "V", "(Lvx2/f;)V", "notificationSound", "L1", "Law3/i0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/i0;", "setWebSocketChannelState", "(Law3/i0;)V", "webSocketChannelState", "b", "setWebSocketConnectionState", "webSocketConnectionState", "", "n", "()Law3/e0;", "setWeSocketDisonnectTimeState", "(Law3/e0;)V", "weSocketDisonnectTimeState", "e1", "setTypingIndicatorState", "typingIndicatorState", "Law3/d0;", "y", "()Law3/d0;", "setConversationReadEvent", "(Law3/d0;)V", "conversationReadEvent", "Q", "()Ljava/lang/String;", "setActiveConversationId", "activeConversationId", "Lfz2/m;", "l", "()Lfz2/m;", "setMenuSettingsUtil", "(Lfz2/m;)V", "menuSettingsUtil", "isSendInitialPromptMessageCalled", Defaults.ABLY_VERSION_PARAM, "M0", "q1", "isSkipWelcomeMessage", "", "Lvx2/u;", "i2", "()Ljava/util/Map;", "setConversationMap", "(Ljava/util/Map;)V", "conversationMap", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: px2.a */
/* loaded from: classes2.dex */
public interface InterfaceC61538a {

    /* compiled from: ConversationDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: px2.a$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC5625s0 m192197a(InterfaceC61538a interfaceC61538a, String str, Boolean bool, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchConversationFromCache");
            }
            if ((i14 & 2) != 0) {
                bool = Boolean.FALSE;
            }
            return interfaceC61538a.mo192181i(str, bool);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ void m192198b(InterfaceC61538a interfaceC61538a, String str, String str2, String str3, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateListWithSeparator");
            }
            if ((i14 & 8) != 0) {
                list = null;
            }
            interfaceC61538a.mo192196y0(str, str2, str3, list);
        }
    }

    /* renamed from: A0 */
    void mo192158A0();

    /* renamed from: D2 */
    void mo192159D2(@NotNull String conversationId, @NotNull List<VirtualAgentControlChatHistoryFragment.Message> conversation);

    /* renamed from: E0 */
    void mo192160E0(@NotNull String conversationId, List<ActiveConversationQuery.Participant> participants);

    /* renamed from: F0 */
    void mo192161F0(boolean value);

    /* renamed from: F1 */
    boolean mo192162F1();

    @NotNull
    /* renamed from: H2 */
    List<VacQuickReplyItem> mo192163H2(@NotNull String conversationId);

    /* renamed from: J2 */
    void mo192164J2(@NotNull String conversationId, @NotNull VacOutboundMessageElementTextData outboundMessage);

    /* renamed from: L1 */
    void mo192165L1(boolean notificationSound);

    /* renamed from: M0 */
    boolean mo192166M0();

    @NotNull
    /* renamed from: M2 */
    InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>> mo192167M2(@NotNull String conversationId);

    /* renamed from: Q */
    String mo192168Q();

    /* renamed from: T0 */
    void mo192169T0();

    /* renamed from: V */
    void mo192170V(@NotNull C78511f chatFooterStates);

    /* renamed from: Y0 */
    void mo192171Y0();

    @NotNull
    /* renamed from: a */
    InterfaceC5605i0<Pair<VacWebsocketType, String>> mo192172a();

    @NotNull
    /* renamed from: b */
    InterfaceC5605i0<Pair<VacWebsocketType, String>> mo192173b();

    /* renamed from: b2 */
    void mo192174b2(VacChatConfigFragment.ChatCapabilities chatCapabilities);

    @NotNull
    /* renamed from: e1 */
    InterfaceC5597e0<AbstractC78544y> mo192175e1();

    /* renamed from: f1 */
    void mo192176f1(VacChatConfigFragment.NotificationConfig notificationConfig);

    /* renamed from: g */
    void mo192177g(@NotNull String conversationId, VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark chatCoachMark);

    /* renamed from: g1 */
    void mo192178g1();

    /* renamed from: g2 */
    void mo192179g2(@NotNull AbstractC78544y indicatorStatus);

    /* renamed from: h0 */
    void mo192180h0(@NotNull String token);

    @NotNull
    /* renamed from: i */
    InterfaceC5625s0<List<VirtualAgentControlChatHistoryFragment.Message>> mo192181i(@NotNull String conversationId, Boolean isSameChat);

    @NotNull
    /* renamed from: i2 */
    Map<String, EnumC78540u> mo192182i2();

    /* renamed from: j1 */
    void mo192183j1(@NotNull String conversationId, @NotNull VacOutboundMessageElementFileData outboundMessageElement);

    @NotNull
    /* renamed from: k2 */
    InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> mo192184k2(@NotNull String conversationId);

    /* renamed from: l */
    C28633m mo192185l();

    /* renamed from: l2 */
    void mo192186l2(@NotNull String token, @NotNull String subscriptionId);

    /* renamed from: m0 */
    void mo192187m0(@NotNull String conversationId, List<VirtualAgentControlChatbotPopupQuery.Child> chatBotPopList);

    @NotNull
    /* renamed from: n */
    InterfaceC5597e0<Integer> mo192188n();

    /* renamed from: n3 */
    void mo192189n3(@NotNull String conversationId, String messageId, String status);

    /* renamed from: o */
    void mo192190o(@NotNull Context appContext, @NotNull String conversationType);

    /* renamed from: q1 */
    void mo192191q1(boolean z14);

    /* renamed from: t */
    void mo192192t(@NotNull String author);

    /* renamed from: v */
    void mo192193v(boolean z14);

    @NotNull
    /* renamed from: x2 */
    InterfaceC5625s0<List<ParticipantData>> mo192194x2(@NotNull String conversationId);

    @NotNull
    /* renamed from: y */
    InterfaceC5595d0<Object> mo192195y();

    /* renamed from: y0 */
    void mo192196y0(@NotNull String conversationId, @NotNull String separatorData, @NotNull String timeStamp, List<String> bold);
}

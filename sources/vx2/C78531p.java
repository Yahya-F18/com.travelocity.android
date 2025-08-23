package vx2;

import androidx.compose.foundation.lazy.LazyListState;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu3.C20691b;
import ge.EgdsToast;
import io.ably.lib.transport.Defaults;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41067j;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import p618te.VacQuickReplyItem;
import p699wb.CreateConversationMutation;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import p699wb.VirtualAgentControlCoachmarkQuery;
import p760y0.SnapshotStateList;
import re.VirtualAgentControlChatHistoryFragment;

/* compiled from: ChatModel.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\bJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\bJ\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\bJ\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\bJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J3\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00042\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u0003J\u0017\u00101\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102R\u001e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0017038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001f\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0017078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010;R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00105R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0006¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00105R\u001f\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n078\u0006¢\u0006\f\n\u0004\bI\u00109\u001a\u0004\bJ\u0010;R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\r038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u00105R\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\r078\u0006¢\u0006\f\n\u0004\bN\u00109\u001a\u0004\bO\u0010;R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u00105R\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0006¢\u0006\f\n\u0004\b:\u00109\u001a\u0004\bS\u0010;R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001b038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u00105R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001b078\u0006¢\u0006\f\n\u0004\bW\u00109\u001a\u0004\bX\u0010;R\u001c\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u00105R\u001f\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f078\u0006¢\u0006\f\n\u0004\bS\u00109\u001a\u0004\b\\\u0010;R\"\u0010b\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010\bR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00105R \u0010e\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u00109\u001a\u0004\bd\u0010;R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u00105R \u0010h\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u00109\u001a\u0004\bI\u0010;R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u00105R \u0010l\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u00109\u001a\u0004\bk\u0010;R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u00105R \u0010n\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u00109\u001a\u0004\bZ\u0010;R \u0010s\u001a\b\u0012\u0004\u0012\u00020p0o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010q\u001a\u0004\bN\u0010rR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020p0$8\u0006¢\u0006\f\n\u0004\b.\u0010t\u001a\u0004\bU\u0010uR \u0010y\u001a\b\u0012\u0004\u0012\u00020w0o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bx\u0010q\u001a\u0004\bL\u0010rR\"\u0010\u007f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\bj\u0010~R+\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020%0o8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b1\u0010q\u001a\u0004\bQ\u0010r\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00105R\u001e\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0006¢\u0006\f\n\u0004\b!\u00109\u001a\u0004\bf\u0010;R\u001f\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00105R\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/078\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\bD\u0010;R\u001d\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u0004038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00105R!\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u0004078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u00109\u001a\u0004\bW\u0010;R'\u0010+\u001a\u0004\u0018\u00010*8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0019\u0010\u0088\u0001\u001a\u0005\bG\u0010\u0089\u0001\"\u0005\b\u008a\u0001\u0010-¨\u0006\u008b\u0001"}, m122960d2 = {"Lvx2/p;", "", "<init>", "()V", "", "value", "", "R", "(Z)V", "S", "Lge/ua;", "M", "(Lge/ua;)V", "Lvx2/y;", "P", "(Lvx2/y;)V", "H", "J", "N", "O", "G", "I", "L", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "K", "(Landroidx/compose/foundation/lazy/LazyListState;)V", "", "data", "Q", "(Ljava/lang/String;)V", "Lvx2/m0;", "dialog", "F", "(Lvx2/m0;)V", "showQuickReplyBool", "", "Lte/z3;", "newList", "quickReplySelected", "T", "(ZLjava/util/List;Lte/z3;)V", "Lte/y1;", "chatConfig", "E", "(Lte/y1;)V", "A", "Lwb/n$a;", "aiAgentMarker", "D", "(Lwb/n$a;)V", "Law3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "_lazyListState", "Law3/s0;", "b", "Law3/s0;", "l", "()Law3/s0;", "lazyListState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "mutableShowErrorBanner", "d", "r", "showErrorBanner", "e", "mutableShowErrorScreen", PhoneLaunchActivity.TAG, "s", "showErrorScreen", "g", "mutableShowSettingsToast", "h", "u", "showSettingsToast", "i", "mutableIsTypingIndicatorVisible", "j", "z", "isTypingIndicatorVisible", "k", "mutableShowDebugInfo", "p", "showDebugInfo", "m", "mutableShowWebView", "n", Defaults.ABLY_VERSION_PARAM, "showWebView", "o", "_showDialog", "q", "showDialog", "Z", "x", "()Z", "setEmbedded$virtual_agent_productionRelease", "isEmbedded", "mutableIsFetchChatContainerSuccess", "y", "isFetchChatContainerSuccess", "t", "mutableFireChatAnalytic", "fireChatAnalytic", "mutableIsReportAProblemVisible", "w", "getIssReportAProblemVisible$virtual_agent_productionRelease", "issReportAProblemVisible", "mutableShouldShowRetryIcon", "shouldShowRetryIcon", "Ly0/v;", "Lre/pg0$a;", "Ly0/v;", "()Ly0/v;", "internalListData", "Ljava/util/List;", "()Ljava/util/List;", "listData", "Lwb/o1$a;", "B", "internalChatBotPopUpListItems", "Ln0/i1;", "Lwb/p1$d;", "C", "Ln0/i1;", "()Ln0/i1;", "virtualAgentControlCoachmark", "setInternalQuickReplyList$virtual_agent_productionRelease", "(Ly0/v;)V", "internalQuickReplyList", "mutableShowQuickReply", "showQuickReply", "_aiAgentMarker", "mutablePlayNotificationSound", "playNotificationSound", "Lte/y1;", "()Lte/y1;", "setChatConfig$virtual_agent_productionRelease", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vx2.p */
/* loaded from: classes2.dex */
public final class C78531p {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final List<VirtualAgentControlChatHistoryFragment.Message> listData;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<VirtualAgentControlChatbotPopupQuery.Child> internalChatBotPopUpListItems;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> virtualAgentControlCoachmark;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<VacQuickReplyItem> internalQuickReplyList;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableShowQuickReply;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showQuickReply;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<CreateConversationMutation.AiAgentMarker> _aiAgentMarker;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CreateConversationMutation.AiAgentMarker> aiAgentMarker;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Boolean> mutablePlayNotificationSound;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> playNotificationSound;

    /* renamed from: K, reason: from kotlin metadata */
    public VacChatConfigFragment chatConfig;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<LazyListState> _lazyListState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<LazyListState> lazyListState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableShowErrorBanner;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showErrorBanner;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableShowErrorScreen;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showErrorScreen;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EgdsToast> mutableShowSettingsToast;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<EgdsToast> showSettingsToast;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC78544y> mutableIsTypingIndicatorVisible;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC78544y> isTypingIndicatorVisible;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableShowDebugInfo;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showDebugInfo;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> mutableShowWebView;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> showWebView;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<VacDialogData> _showDialog;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<VacDialogData> showDialog;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isEmbedded;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableIsFetchChatContainerSuccess;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isFetchChatContainerSuccess;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableFireChatAnalytic;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> fireChatAnalytic;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableIsReportAProblemVisible;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> issReportAProblemVisible;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableShouldShowRetryIcon;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> shouldShowRetryIcon;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> internalListData;

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vx2.p$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Boolean.valueOf(((VacQuickReplyItem) t15).getIsSticky()), Boolean.valueOf(((VacQuickReplyItem) t14).getIsSticky()));
        }
    }

    public C78531p() {
        InterfaceC5597e0<LazyListState> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._lazyListState = interfaceC5597e0M25784a;
        this.lazyListState = C5608k.m25678b(interfaceC5597e0M25784a);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this.mutableShowErrorBanner = interfaceC5597e0M25784a2;
        this.showErrorBanner = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this.mutableShowErrorScreen = interfaceC5597e0M25784a3;
        this.showErrorScreen = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<EgdsToast> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this.mutableShowSettingsToast = interfaceC5597e0M25784a4;
        this.showSettingsToast = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5597e0<AbstractC78544y> interfaceC5597e0M25784a5 = C5629u0.m25784a(new TypingIndicatorEvent(false, "", null, null, 12, null));
        this.mutableIsTypingIndicatorVisible = interfaceC5597e0M25784a5;
        this.isTypingIndicatorVisible = C5608k.m25678b(interfaceC5597e0M25784a5);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a6 = C5629u0.m25784a(bool);
        this.mutableShowDebugInfo = interfaceC5597e0M25784a6;
        this.showDebugInfo = C5608k.m25678b(interfaceC5597e0M25784a6);
        InterfaceC5597e0<String> interfaceC5597e0M25784a7 = C5629u0.m25784a("");
        this.mutableShowWebView = interfaceC5597e0M25784a7;
        this.showWebView = C5608k.m25678b(interfaceC5597e0M25784a7);
        InterfaceC5597e0<VacDialogData> interfaceC5597e0M25784a8 = C5629u0.m25784a(null);
        this._showDialog = interfaceC5597e0M25784a8;
        this.showDialog = C5608k.m25678b(interfaceC5597e0M25784a8);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a9 = C5629u0.m25784a(bool);
        this.mutableIsFetchChatContainerSuccess = interfaceC5597e0M25784a9;
        this.isFetchChatContainerSuccess = C5608k.m25678b(interfaceC5597e0M25784a9);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a10 = C5629u0.m25784a(bool);
        this.mutableFireChatAnalytic = interfaceC5597e0M25784a10;
        this.fireChatAnalytic = C5608k.m25678b(interfaceC5597e0M25784a10);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a11 = C5629u0.m25784a(bool);
        this.mutableIsReportAProblemVisible = interfaceC5597e0M25784a11;
        this.issReportAProblemVisible = C5608k.m25678b(interfaceC5597e0M25784a11);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a12 = C5629u0.m25784a(bool);
        this.mutableShouldShowRetryIcon = interfaceC5597e0M25784a12;
        this.shouldShowRetryIcon = C5608k.m25678b(interfaceC5597e0M25784a12);
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM167619f = C53493s2.m167619f();
        this.internalListData = snapshotStateListM167619f;
        this.listData = snapshotStateListM167619f;
        this.internalChatBotPopUpListItems = C53493s2.m167619f();
        this.virtualAgentControlCoachmark = C53513x2.m167685f(null, null, 2, null);
        this.internalQuickReplyList = C53493s2.m167619f();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a13 = C5629u0.m25784a(bool);
        this.mutableShowQuickReply = interfaceC5597e0M25784a13;
        this.showQuickReply = C5608k.m25678b(interfaceC5597e0M25784a13);
        InterfaceC5597e0<CreateConversationMutation.AiAgentMarker> interfaceC5597e0M25784a14 = C5629u0.m25784a(null);
        this._aiAgentMarker = interfaceC5597e0M25784a14;
        this.aiAgentMarker = C5608k.m25678b(interfaceC5597e0M25784a14);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a15 = C5629u0.m25784a(bool);
        this.mutablePlayNotificationSound = interfaceC5597e0M25784a15;
        this.playNotificationSound = C5608k.m25678b(interfaceC5597e0M25784a15);
    }

    /* renamed from: B */
    public static final boolean m246519B(VacQuickReplyItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getIsEndChat();
    }

    /* renamed from: C */
    public static final boolean m246520C(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: U */
    public static /* synthetic */ void m246521U(C78531p c78531p, boolean z14, List list, VacQuickReplyItem vacQuickReplyItem, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = null;
        }
        if ((i14 & 4) != 0) {
            vacQuickReplyItem = null;
        }
        c78531p.m246547T(z14, list, vacQuickReplyItem);
    }

    /* renamed from: V */
    public static final boolean m246522V(VacQuickReplyItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.getIsSticky();
    }

    /* renamed from: W */
    public static final boolean m246523W(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: X */
    public static final boolean m246524X(VacQuickReplyItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getIsSticky();
    }

    /* renamed from: A */
    public final void m246530A() {
        SnapshotStateList<VacQuickReplyItem> snapshotStateList = this.internalQuickReplyList;
        final Function1 function1 = new Function1() { // from class: vx2.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C78531p.m246519B((VacQuickReplyItem) obj));
            }
        };
        snapshotStateList.removeIf(new Predicate() { // from class: vx2.o
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C78531p.m246520C(function1, obj);
            }
        });
    }

    /* renamed from: D */
    public final void m246531D(CreateConversationMutation.AiAgentMarker aiAgentMarker) {
        this._aiAgentMarker.setValue(aiAgentMarker);
    }

    /* renamed from: E */
    public final void m246532E(VacChatConfigFragment chatConfig) {
        this.chatConfig = chatConfig;
    }

    /* renamed from: F */
    public final void m246533F(VacDialogData dialog) {
        this._showDialog.setValue(dialog);
    }

    /* renamed from: G */
    public final void m246534G(boolean value) {
        this.isEmbedded = value;
    }

    /* renamed from: H */
    public final void m246535H(boolean value) {
        this.mutableIsFetchChatContainerSuccess.setValue(Boolean.valueOf(value));
    }

    /* renamed from: I */
    public final void m246536I(boolean value) {
        this.mutableFireChatAnalytic.setValue(Boolean.valueOf(value));
    }

    /* renamed from: J */
    public final void m246537J(boolean value) {
        this.mutableIsReportAProblemVisible.setValue(Boolean.valueOf(value));
    }

    /* renamed from: K */
    public final void m246538K(@NotNull LazyListState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._lazyListState.setValue(state);
    }

    /* renamed from: L */
    public final void m246539L(boolean value) {
        this.mutablePlayNotificationSound.setValue(Boolean.valueOf(value));
    }

    /* renamed from: M */
    public final void m246540M(EgdsToast value) {
        this.mutableShowSettingsToast.setValue(value);
    }

    /* renamed from: N */
    public final void m246541N(boolean value) {
        this.mutableShouldShowRetryIcon.setValue(Boolean.valueOf(value));
    }

    /* renamed from: O */
    public final void m246542O(boolean value) {
        this.mutableShowDebugInfo.setValue(Boolean.valueOf(value));
    }

    /* renamed from: P */
    public final void m246543P(@NotNull AbstractC78544y value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mutableIsTypingIndicatorVisible.setValue(value);
    }

    /* renamed from: Q */
    public final void m246544Q(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mutableShowWebView.setValue(data);
    }

    /* renamed from: R */
    public final void m246545R(boolean value) {
        this.mutableShowErrorBanner.setValue(Boolean.valueOf(value));
    }

    /* renamed from: S */
    public final void m246546S(boolean value) {
        this.mutableShowErrorScreen.setValue(Boolean.valueOf(value));
    }

    /* renamed from: T */
    public final void m246547T(boolean showQuickReplyBool, List<VacQuickReplyItem> newList, VacQuickReplyItem quickReplySelected) {
        if (!showQuickReplyBool) {
            SnapshotStateList<VacQuickReplyItem> snapshotStateList = this.internalQuickReplyList;
            final Function1 function1 = new Function1() { // from class: vx2.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C78531p.m246522V((VacQuickReplyItem) obj));
                }
            };
            snapshotStateList.removeIf(new Predicate() { // from class: vx2.l
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return C78531p.m246523W(function1, obj);
                }
            });
        }
        if (quickReplySelected != null && quickReplySelected.getIsSticky()) {
            this.internalQuickReplyList.remove(quickReplySelected);
        }
        SnapshotStateList<VacQuickReplyItem> snapshotStateList2 = this.internalQuickReplyList;
        C41068k.m123558S(snapshotStateList2, new Function1() { // from class: vx2.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C78531p.m246524X((VacQuickReplyItem) obj));
            }
        });
        if (newList == null) {
            newList = C41063f.m123527n();
        }
        snapshotStateList2.addAll(newList);
        SnapshotStateList<VacQuickReplyItem> snapshotStateList3 = this.internalQuickReplyList;
        boolean z14 = true;
        if (snapshotStateList3.size() > 1) {
            C41067j.m123543D(snapshotStateList3, new a());
        }
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this.mutableShowQuickReply;
        if (!showQuickReplyBool && this.internalQuickReplyList.isEmpty()) {
            z14 = false;
        }
        interfaceC5597e0.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5625s0<CreateConversationMutation.AiAgentMarker> m246548f() {
        return this.aiAgentMarker;
    }

    /* renamed from: g, reason: from getter */
    public final VacChatConfigFragment getChatConfig() {
        return this.chatConfig;
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC5625s0<Boolean> m246550h() {
        return this.fireChatAnalytic;
    }

    @NotNull
    /* renamed from: i */
    public final SnapshotStateList<VirtualAgentControlChatbotPopupQuery.Child> m246551i() {
        return this.internalChatBotPopUpListItems;
    }

    @NotNull
    /* renamed from: j */
    public final SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> m246552j() {
        return this.internalListData;
    }

    @NotNull
    /* renamed from: k */
    public final SnapshotStateList<VacQuickReplyItem> m246553k() {
        return this.internalQuickReplyList;
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC5625s0<LazyListState> m246554l() {
        return this.lazyListState;
    }

    @NotNull
    /* renamed from: m */
    public final List<VirtualAgentControlChatHistoryFragment.Message> m246555m() {
        return this.listData;
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC5625s0<Boolean> m246556n() {
        return this.playNotificationSound;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC5625s0<Boolean> m246557o() {
        return this.shouldShowRetryIcon;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC5625s0<Boolean> m246558p() {
        return this.showDebugInfo;
    }

    @NotNull
    /* renamed from: q */
    public final InterfaceC5625s0<VacDialogData> m246559q() {
        return this.showDialog;
    }

    @NotNull
    /* renamed from: r */
    public final InterfaceC5625s0<Boolean> m246560r() {
        return this.showErrorBanner;
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC5625s0<Boolean> m246561s() {
        return this.showErrorScreen;
    }

    @NotNull
    /* renamed from: t */
    public final InterfaceC5625s0<Boolean> m246562t() {
        return this.showQuickReply;
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC5625s0<EgdsToast> m246563u() {
        return this.showSettingsToast;
    }

    @NotNull
    /* renamed from: v */
    public final InterfaceC5625s0<String> m246564v() {
        return this.showWebView;
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> m246565w() {
        return this.virtualAgentControlCoachmark;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getIsEmbedded() {
        return this.isEmbedded;
    }

    @NotNull
    /* renamed from: y */
    public final InterfaceC5625s0<Boolean> m246567y() {
        return this.isFetchChatContainerSuccess;
    }

    @NotNull
    /* renamed from: z */
    public final InterfaceC5625s0<AbstractC78544y> m246568z() {
        return this.isTypingIndicatorVisible;
    }
}

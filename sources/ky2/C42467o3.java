package ky2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import du3.C23268a;
import fg1.Event;
import ge.EgdsToast;
import ix2.C35724g;
import ix2.C35733p;
import ix2.ClientSideAttributes;
import ix2.EnumC35722e;
import ix2.EnumC35727j;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import k22.AttachmentData;
import k22.DownloadStatusObserver;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ky2.C42467o3;
import ly2.C45678h;
import ma.AbstractC46506w0;
import md0.VirtualAgentControlMessageInput;
import my2.C53369a;
import my2.C53387s;
import my2.C53388t;
import my2.EnumC53389u;
import my2.EnumC53390v;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p618te.VacChatConfigFragment;
import p618te.VacMenuItemAction;
import p618te.VirtualAgentControlInboundMessageFragment;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlInboundQuickReplyFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.ChatWindowUIQuery;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import p699wb.VirtualAgentControlCoachmarkQuery;
import p760y0.SnapshotStateList;
import py2.InterfaceC61682e;
import py2.InterfaceC61684g;
import re.VacAnalyticsFragment;
import re.VirtualAgentControlChatHistoryFragment;
import sb3.EnumC68193r;
import sy2.C71225d;
import uy2.C76840i;
import uy2.C76851t;
import vx2.AbstractC78518i0;
import vx2.AbstractC78528n0;
import vx2.AbstractC78530o0;
import vx2.ActionSourceData;
import vx2.C78508d0;
import vx2.C78511f;
import vx2.C78515h;
import vx2.C78531p;
import vx2.C78533q;
import vx2.EnumC78542w;
import vx2.InterfaceC78517i;
import vx2.ParticipantData;
import vx2.VacChatFooterData;
import vx2.VacChatHeaderData;
import vx2.VacConversationIntro;
import vx2.VacDialogData;
import vx2.VacReportProblemData;
import vx2.VacToolbarData;
import vy2.C78606j;
import vy2.C78610n;
import xv3.InterfaceC84103o0;

/* compiled from: VacChat.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001af\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00030\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a°\u0004\u0010@\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u000b2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u000b26\u0010'\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110%¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00030$2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00030\u000b2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00030\u000b2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020+0\u000b2>\u00100\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020.0-¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00030$2\u0006\u00102\u001a\u0002012M\u00108\u001aI\u0012\u0015\u0012\u0013\u0018\u000104¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(5\u0012\u0013\u0012\u001106¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(7\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u0003032#\u0010;\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u000109¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(:\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\"\b\u0002\u0010?\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020>\u0018\u00010-0=\u0012\u0004\u0012\u00020\u00030\u000bH\u0007¢\u0006\u0004\b@\u0010A\u001a-\u0010H\u001a\u00020\u00032\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010-¢\u0006\u0004\bH\u0010I\u001aÔ\u0003\u0010S\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010O\u001a\u00020N2\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u000b2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u000b26\u0010'\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110%¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00030$2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00030\u000b2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00030\u000b2>\u00100\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020.0-¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00030$2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020+0\u000b2\u0006\u00102\u001a\u0002012\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\"\b\u0002\u0010?\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020>\u0018\u00010-0=\u0012\u0004\u0012\u00020\u00030\u000b2\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0004\bS\u0010T\u001aâ\u0003\u0010X\u001a\u00020\u00032\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010O\u001a\u00020N2\b\u0010M\u001a\u0004\u0018\u00010L2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010U\u001a\u0004\u0018\u00010P2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001b0V2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u000b26\u0010'\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110%¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00030$2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u000b2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00030\u000b2>\u00100\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020.0-¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00030$2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020+0\u000b2\u0006\u00102\u001a\u0002012\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\"\b\u0002\u0010?\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020>\u0018\u00010-0=\u0012\u0004\u0012\u00020\u00030\u000b2\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\bX\u0010Y\u001a1\u0010]\u001a\u00020\u00032\b\u0010Z\u001a\u0004\u0018\u00010P2\b\u0010\\\u001a\u0004\u0018\u00010[2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001b0VH\u0003¢\u0006\u0004\b]\u0010^\u001aF\u0010a\u001a\u00020\u00032\b\b\u0002\u0010_\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002!\u0010`\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00030\u000bH\u0003¢\u0006\u0004\ba\u0010b\u001aP\u0010h\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010K\u001a\u00020J2!\u0010e\u001a\u001d\u0012\u0013\u0012\u00110c¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(d\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020f0-H\u0003¢\u0006\u0004\bh\u0010i¨\u0006j"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "chatInitialized", "Lvx2/i;", "chatViewModel", "", "isOnLandscapeAppShellMode", "Lpy2/g;", "router", "Lkotlin/Function1;", "Lvx2/i0;", "Lkotlin/ParameterName;", "name", Key.EVENTS, "vacChatEventsCallback", "T", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lvx2/i;ZLpy2/g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lvx2/q;", "chatWindowUIQueryStates", "Lvx2/p;", "chatWindowStates", "Lvx2/f;", "chatFooterStates", "Lvx2/d0;", "chatParticipationState", "", "conversationType", "fetchCoachMarkQuery", "Lmd0/u25;", "messageInput", "sendMessage", "id", "Lk22/c;", "downloadObserverProvider", "Lkotlin/Function2;", "Lk22/a;", "attachmentData", "attachmentClick", "Lvx2/a;", "src", "actionClick", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "uploadObserverProvider", "", "Landroid/net/Uri;", "files", "uploadFiles", "Lvx2/h;", "chatHeaderState", "Lkotlin/Function3;", "Lte/y1$c;", "notificationConfig", "Landroid/content/Context;", "appContext", "setMenuSettingsUtil", "Lte/x3;", "action", "menuItemClicked", "forceConnectWebSocket", "Lma/w0;", "Lmd0/df1;", "getPaginatedChatHistory", "B", "(Landroidx/compose/ui/Modifier;Lvx2/q;Lvx2/p;Lvx2/f;Lvx2/d0;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lvx2/h;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lix2/n;", "tracker", "Lix2/b;", "clientSideAttributes", "Lwb/f$a;", "vacAnalyticsList", "b0", "(Lix2/n;Lix2/b;Ljava/util/List;)V", "Lvx2/o0;", "headerData", "Lvx2/l0;", "conversationIntro", "Lvx2/j0;", "footerData", "Lvx2/n0;", "feedbackFormData", "skipToMostRecentLabel", "W", "(Landroidx/compose/ui/Modifier;Lvx2/o0;Lvx2/l0;Lvx2/j0;Lvx2/n0;Lvx2/p;Lvx2/f;Lvx2/d0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lvx2/h;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;IIII)V", "feedbackFormDataWithAction", "Ln0/i1;", "messageContentState", "N", "(Lvx2/o0;Lvx2/j0;Lvx2/l0;Landroidx/compose/ui/Modifier;Lvx2/n0;Lkotlin/jvm/functions/Function1;Ln0/i1;Lvx2/p;Lvx2/f;Lvx2/d0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lvx2/h;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;IIII)V", "feedbackFormUIData", "Landroidx/compose/material/f2;", "bottomSheetPosition", "I", "(Lvx2/n0;Landroidx/compose/material/f2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "isEmbedded", "vacChatEvents", "K", "(ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lvx2/w;", "headerClick", "iconAction", "Lvx2/c0;", "chatParticipants", "w", "(Landroidx/compose/ui/Modifier;Lvx2/o0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.o3 */
/* loaded from: classes2.dex */
public final class C42467o3 {

    /* compiled from: VacChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatKt$FetchChatData$3$1", m123675f = "VacChat.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.o3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168535d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35731n f168536e;

        /* renamed from: f */
        public final /* synthetic */ ChatWindowUIQuery.Chat f168537f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f168538g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC35731n interfaceC35731n, ChatWindowUIQuery.Chat chat, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f168536e = interfaceC35731n;
            this.f168537f = chat;
            this.f168538g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f168536e, this.f168537f, this.f168538g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168535d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC35731n interfaceC35731n = this.f168536e;
            ChatWindowUIQuery.Chat chat = this.f168537f;
            interfaceC35731n.mo98848j(C35724g.m106887c(chat != null ? chat.m248345a() : null));
            InterfaceC35731n.a.m106906a(this.f168536e, EnumC35727j.f136782d, null, 2, null);
            this.f168538g.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatKt$FetchChatData$4$1", m123675f = "VacChat.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.o3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168539d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f168540e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78530o0 f168541f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35731n f168542g;

        /* renamed from: h */
        public final /* synthetic */ ChatWindowUIQuery.Chat f168543h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53426d3<Boolean> interfaceC53426d3, AbstractC78530o0 abstractC78530o0, InterfaceC35731n interfaceC35731n, ChatWindowUIQuery.Chat chat, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f168540e = interfaceC53426d3;
            this.f168541f = abstractC78530o0;
            this.f168542g = interfaceC35731n;
            this.f168543h = chat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f168540e, this.f168541f, this.f168542g, this.f168543h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168539d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f168540e.getValue().booleanValue()) {
                ClientSideAttributes clientSideAttributes = new ClientSideAttributes(this.f168541f instanceof VacChatHeaderData ? EnumC35722e.f136754e : EnumC35722e.f136755f, null, null, null, 14, null);
                InterfaceC35731n interfaceC35731n = this.f168542g;
                ChatWindowUIQuery.Chat chat = this.f168543h;
                C42467o3.m133717b0(interfaceC35731n, clientSideAttributes, chat != null ? chat.m248345a() : null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f168544d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0) {
            super(1);
            this.f168544d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f168544d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.o3$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: A */
        public final /* synthetic */ Function2 f168545A;

        /* renamed from: B */
        public final /* synthetic */ Function1 f168546B;

        /* renamed from: C */
        public final /* synthetic */ InterfaceC53426d3 f168547C;

        /* renamed from: D */
        public final /* synthetic */ boolean f168548D;

        /* renamed from: E */
        public final /* synthetic */ InterfaceC53449i1 f168549E;

        /* renamed from: F */
        public final /* synthetic */ Function1 f168550F;

        /* renamed from: G */
        public final /* synthetic */ String f168551G;

        /* renamed from: H */
        public final /* synthetic */ InterfaceC53449i1 f168552H;

        /* renamed from: I */
        public final /* synthetic */ InterfaceC53449i1 f168553I;

        /* renamed from: J */
        public final /* synthetic */ InterfaceC53426d3 f168554J;

        /* renamed from: K */
        public final /* synthetic */ VacChatFooterData f168555K;

        /* renamed from: L */
        public final /* synthetic */ InterfaceC53449i1 f168556L;

        /* renamed from: M */
        public final /* synthetic */ InterfaceC53449i1 f168557M;

        /* renamed from: N */
        public final /* synthetic */ InterfaceC53426d3 f168558N;

        /* renamed from: O */
        public final /* synthetic */ String f168559O;

        /* renamed from: P */
        public final /* synthetic */ Context f168560P;

        /* renamed from: Q */
        public final /* synthetic */ String f168561Q;

        /* renamed from: d */
        public final /* synthetic */ int f168562d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f168563e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f168564f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78530o0 f168565g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1 f168566h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1 f168567i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3514p2 f168568j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC35731n f168569k;

        /* renamed from: l */
        public final /* synthetic */ Function1 f168570l;

        /* renamed from: m */
        public final /* synthetic */ C78515h f168571m;

        /* renamed from: n */
        public final /* synthetic */ C78508d0 f168572n;

        /* renamed from: o */
        public final /* synthetic */ Function0 f168573o;

        /* renamed from: p */
        public final /* synthetic */ C78531p f168574p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1 f168575q;

        /* renamed from: r */
        public final /* synthetic */ LazyListState f168576r;

        /* renamed from: s */
        public final /* synthetic */ VacConversationIntro f168577s;

        /* renamed from: t */
        public final /* synthetic */ AbstractC78528n0 f168578t;

        /* renamed from: u */
        public final /* synthetic */ InterfaceC53449i1 f168579u;

        /* renamed from: v */
        public final /* synthetic */ Boolean f168580v;

        /* renamed from: w */
        public final /* synthetic */ Function1 f168581w;

        /* renamed from: x */
        public final /* synthetic */ Function1 f168582x;

        /* renamed from: y */
        public final /* synthetic */ Function2 f168583y;

        /* renamed from: z */
        public final /* synthetic */ Function1 f168584z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, AbstractC78530o0 abstractC78530o0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3514p2 interfaceC3514p2, InterfaceC35731n interfaceC35731n, Function1 function1, C78515h c78515h, C78508d0 c78508d0, Function0 function02, C78531p c78531p, InterfaceC53449i1 interfaceC53449i13, LazyListState lazyListState, VacConversationIntro vacConversationIntro, AbstractC78528n0 abstractC78528n0, InterfaceC53449i1 interfaceC53449i14, Boolean bool, Function1 function12, Function1 function13, Function2 function2, Function1 function14, Function2 function22, Function1 function15, InterfaceC53426d3 interfaceC53426d3, boolean z14, InterfaceC53449i1 interfaceC53449i15, Function1 function16, String str, InterfaceC53449i1 interfaceC53449i16, InterfaceC53449i1 interfaceC53449i17, InterfaceC53426d3 interfaceC53426d32, VacChatFooterData vacChatFooterData, InterfaceC53449i1 interfaceC53449i18, InterfaceC53449i1 interfaceC53449i19, InterfaceC53426d3 interfaceC53426d33, String str2, Context context, String str3) {
            super(2);
            this.f168563e = constraintLayoutScope;
            this.f168564f = function0;
            this.f168565g = abstractC78530o0;
            this.f168566h = interfaceC53449i1;
            this.f168567i = interfaceC53449i12;
            this.f168568j = interfaceC3514p2;
            this.f168569k = interfaceC35731n;
            this.f168570l = function1;
            this.f168571m = c78515h;
            this.f168572n = c78508d0;
            this.f168573o = function02;
            this.f168574p = c78531p;
            this.f168575q = interfaceC53449i13;
            this.f168576r = lazyListState;
            this.f168577s = vacConversationIntro;
            this.f168578t = abstractC78528n0;
            this.f168579u = interfaceC53449i14;
            this.f168580v = bool;
            this.f168581w = function12;
            this.f168582x = function13;
            this.f168583y = function2;
            this.f168584z = function14;
            this.f168545A = function22;
            this.f168546B = function15;
            this.f168547C = interfaceC53426d3;
            this.f168548D = z14;
            this.f168549E = interfaceC53449i15;
            this.f168550F = function16;
            this.f168551G = str;
            this.f168552H = interfaceC53449i16;
            this.f168553I = interfaceC53449i17;
            this.f168554J = interfaceC53426d32;
            this.f168555K = vacChatFooterData;
            this.f168556L = interfaceC53449i18;
            this.f168557M = interfaceC53449i19;
            this.f168558N = interfaceC53426d33;
            this.f168559O = str2;
            this.f168560P = context;
            this.f168561Q = str3;
            this.f168562d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C3662g c3662g;
            C3662g c3662g2;
            C3662g c3662g3;
            C3662g c3662g4;
            C3662g c3662g5;
            C3662g c3662g6;
            Object rVar;
            C3662g c3662g7;
            C3662g c3662g8;
            Modifier.Companion companion;
            int i15;
            ConstraintLayoutScope constraintLayoutScope;
            C3662g c3662g9;
            C3662g c3662g10;
            C3662g c3662g11;
            Modifier.Companion companion2;
            float fM48112A5;
            float f14;
            C3662g c3662g12;
            ConstraintLayoutScope constraintLayoutScope2;
            InterfaceC3048a interfaceC3048a2;
            String messageId;
            VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment;
            List<VirtualAgentControlInboundMessageGroupFragment.Message> listM225506b;
            VirtualAgentControlInboundMessageGroupFragment.Message message;
            VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragment;
            VirtualAgentControlInboundQuickReplyFragment virtualAgentControlInboundQuickReplyFragment;
            VirtualAgentControlInboundQuickReplyFragment.Metadata metadata;
            VirtualAgentControlInboundQuickReplyFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
            C3662g c3662g13;
            C3662g c3662g14;
            Modifier modifier;
            AbstractC78530o0 abstractC78530o0;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f168563e.getHelpersHashCode();
            this.f168563e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope3 = this.f168563e;
            interfaceC3048a.mo12271u(244001553);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope3.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            C3662g c3662gM15587e = c3648aM15582q.m15587e();
            C3662g c3662gM15588f = c3648aM15582q.m15588f();
            C3662g c3662gM15589g = c3648aM15582q.m15589g();
            C3662g c3662gM15590h = c3648aM15582q.m15590h();
            C3662g c3662gM15591i = c3648aM15582q.m15591i();
            interfaceC3048a.mo12271u(284962764);
            if (this.f168565g != null) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(284966386);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f168566h) | interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(this.f168567i) | interfaceC3048a.mo12268t(c3662gM15588f) | interfaceC3048a.mo12268t(c3662gM15585c);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    c3662g13 = c3662gM15585c;
                    c3662g14 = c3662gM15588f;
                    objMo12199O = new f(this.f168566h, c3662gM15584b, this.f168567i, c3662g14, c3662g13);
                    c3662g4 = c3662gM15584b;
                    interfaceC3048a.mo12187I(objMo12199O);
                } else {
                    c3662g13 = c3662gM15585c;
                    c3662g14 = c3662gM15588f;
                    c3662g4 = c3662gM15584b;
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope3.m15580o(companion3, c3662gM15583a, (Function1) objMo12199O);
                AbstractC78530o0 abstractC78530o02 = this.f168565g;
                interfaceC3048a.mo12271u(284977734);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f168568j) | interfaceC3048a.mo12203Q(this.f168569k) | interfaceC3048a.mo12268t(this.f168570l) | interfaceC3048a.mo12203Q(this.f168571m);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    modifier = modifierM15580o;
                    abstractC78530o0 = abstractC78530o02;
                    objMo12199O2 = new n(this.f168568j, this.f168569k, this.f168570l, this.f168571m);
                    interfaceC3048a.mo12187I(objMo12199O2);
                } else {
                    modifier = modifierM15580o;
                    abstractC78530o0 = abstractC78530o02;
                }
                interfaceC3048a.mo12262r();
                Modifier modifier2 = modifier;
                c3662g = c3662gM15590h;
                c3662g2 = c3662gM15591i;
                c3662g3 = c3662g14;
                c3662g5 = c3662g13;
                C42467o3.m133738w(modifier2, abstractC78530o0, (Function1) objMo12199O2, this.f168572n.m246469a(), interfaceC3048a, 0);
            } else {
                c3662g = c3662gM15590h;
                c3662g2 = c3662gM15591i;
                c3662g3 = c3662gM15588f;
                c3662g4 = c3662gM15584b;
                c3662g5 = c3662gM15585c;
            }
            interfaceC3048a.mo12262r();
            if (((Boolean) this.f168566h.getValue()).booleanValue()) {
                interfaceC3048a.mo12271u(245005239);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(285001908);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f168565g) | interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new o(this.f168565g, c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope3.m15580o(companion4, c3662g4, (Function1) objMo12199O3);
                interfaceC3048a.mo12271u(285006652);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f168570l);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new p(this.f168570l);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C42467o3.m133698K(true, modifierM15580o2, (Function1) objMo12199O4, interfaceC3048a, 6, 0);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
                i15 = helpersHashCode;
            } else {
                interfaceC3048a.mo12271u(245550684);
                boolean zBooleanValue = ((Boolean) this.f168567i.getValue()).booleanValue();
                Function0 function0 = this.f168573o;
                Modifier.Companion companion5 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(285014850);
                boolean zMo12268t5 = interfaceC3048a.mo12268t(this.f168565g) | interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662g5);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new q(this.f168565g, c3662gM15583a, c3662g5);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C3662g c3662g15 = c3662g5;
                C3662g c3662g16 = c3662g3;
                C3662g c3662g17 = c3662g2;
                C3662g c3662g18 = c3662g;
                C71225d.m222844d(zBooleanValue, function0, null, null, constraintLayoutScope3.m15580o(companion5, c3662g3, (Function1) objMo12199O5), interfaceC3048a, 0, 12);
                List<VirtualAgentControlChatHistoryFragment.Message> listM246555m = this.f168574p.m246555m();
                interfaceC3048a.mo12271u(285026228);
                boolean zMo12268t6 = interfaceC3048a.mo12268t(this.f168567i) | interfaceC3048a.mo12268t(c3662g16) | interfaceC3048a.mo12268t(this.f168565g) | interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(this.f168575q) | interfaceC3048a.mo12268t(c3662gM15586d) | interfaceC3048a.mo12268t(c3662gM15587e);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12268t6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    c3662g6 = c3662gM15586d;
                    c3662g7 = c3662gM15587e;
                    c3662g8 = c3662gM15589g;
                    companion = companion5;
                    rVar = new r(this.f168567i, c3662g16, this.f168565g, c3662gM15583a, this.f168575q, c3662g6, c3662g7);
                    interfaceC3048a.mo12187I(rVar);
                } else {
                    c3662g6 = c3662gM15586d;
                    c3662g7 = c3662gM15587e;
                    c3662g8 = c3662gM15589g;
                    rVar = objMo12199O6;
                    companion = companion5;
                }
                interfaceC3048a.mo12262r();
                Modifier.Companion companion6 = companion;
                C3662g c3662g19 = c3662g8;
                C3662g c3662g20 = c3662g7;
                C3662g c3662g21 = c3662g6;
                i15 = helpersHashCode;
                C42483r2.m133811p(listM246555m, constraintLayoutScope3.m15580o(companion, c3662g15, (Function1) rVar), this.f168576r, this.f168577s, this.f168578t, this.f168579u, this.f168580v, this.f168574p.m246551i(), this.f168581w, this.f168582x, this.f168583y, this.f168584z, this.f168545A, this.f168546B, this.f168547C, this.f168574p, this.f168548D, this.f168549E, this.f168550F, this.f168551G, this.f168572n.m246469a(), interfaceC3048a, 0, 0, 0, 0);
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
                interfaceC3048a3.mo12271u(285068819);
                if (((Boolean) this.f168575q.getValue()).booleanValue()) {
                    VirtualAgentControlChatHistoryFragment.Message message2 = (VirtualAgentControlChatHistoryFragment.Message) CollectionsKt.m123306I0(this.f168574p.m246555m());
                    if (message2 == null || (virtualAgentControlInboundMessageGroupFragment = message2.getVirtualAgentControlInboundMessageGroupFragment()) == null || (listM225506b = virtualAgentControlInboundMessageGroupFragment.m225506b()) == null || (message = (VirtualAgentControlInboundMessageGroupFragment.Message) CollectionsKt.m123306I0(listM225506b)) == null || (virtualAgentControlInboundMessageFragment = message.getVirtualAgentControlInboundMessageFragment()) == null || (virtualAgentControlInboundQuickReplyFragment = virtualAgentControlInboundMessageFragment.getVirtualAgentControlInboundQuickReplyFragment()) == null || (metadata = virtualAgentControlInboundQuickReplyFragment.getMetadata()) == null || (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) == null || (messageId = onVirtualAgentControlMessageMetadata.getMessageId()) == null) {
                        messageId = "";
                    }
                    String str = messageId;
                    interfaceC3048a3.mo12271u(285083959);
                    Object objMo12199O7 = interfaceC3048a3.mo12199O();
                    InterfaceC3048a.Companion companion7 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O7 == companion7.m12453a()) {
                        objMo12199O7 = s.f168627d;
                        interfaceC3048a3.mo12187I(objMo12199O7);
                    }
                    interfaceC3048a3.mo12262r();
                    companion2 = companion6;
                    Modifier modifierM241498f = C77028m.m241498f(companion2, false, (Function1) objMo12199O7, 1, null);
                    interfaceC3048a3.mo12271u(285086534);
                    c3662g9 = c3662g15;
                    c3662g11 = c3662g20;
                    boolean zMo12268t7 = interfaceC3048a3.mo12268t(c3662g9) | interfaceC3048a3.mo12268t(c3662g11);
                    Object objMo12199O8 = interfaceC3048a3.mo12199O();
                    if (zMo12268t7 || objMo12199O8 == companion7.m12453a()) {
                        objMo12199O8 = new t(c3662g9, c3662g11);
                        interfaceC3048a3.mo12187I(objMo12199O8);
                    }
                    interfaceC3048a3.mo12262r();
                    constraintLayoutScope = constraintLayoutScope3;
                    c3662g10 = c3662g21;
                    C42474p4.m133786b(constraintLayoutScope.m15580o(modifierM241498f, c3662g10, (Function1) objMo12199O8), str, this.f168574p.m246553k(), this.f168584z, interfaceC3048a3, 0);
                } else {
                    constraintLayoutScope = constraintLayoutScope3;
                    c3662g9 = c3662g15;
                    c3662g10 = c3662g21;
                    c3662g11 = c3662g20;
                    companion2 = companion6;
                }
                interfaceC3048a3.mo12262r();
                InterfaceC53449i1 interfaceC53449i1 = this.f168552H;
                VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark virtualAgentControlCoachmark = interfaceC53449i1 != null ? (VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark) interfaceC53449i1.getValue() : null;
                interfaceC3048a3.mo12271u(285100192);
                if (virtualAgentControlCoachmark == null) {
                    constraintLayoutScope2 = constraintLayoutScope;
                    c3662g12 = c3662g10;
                    f14 = 0.0f;
                } else {
                    EnumC53389u enumC53389u = EnumC53389u.f214027f;
                    VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark virtualAgentControlCoachmark2 = virtualAgentControlCoachmark;
                    String text = virtualAgentControlCoachmark2.getText();
                    String heading = virtualAgentControlCoachmark2.getHeading();
                    if (StringsKt.m130339n0(this.f168559O)) {
                        interfaceC3048a3.mo12271u(171857511);
                        fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a3, C18518c.f60318b);
                        interfaceC3048a3.mo12262r();
                    } else {
                        interfaceC3048a3.mo12271u(171854759);
                        fM48112A5 = C18518c.f60317a.m48468t4(interfaceC3048a3, C18518c.f60318b);
                        interfaceC3048a3.mo12262r();
                    }
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7351n(companion2, fM48112A5, c18518c.m48461s5(interfaceC3048a3, i16), c18518c.m48476u4(interfaceC3048a3, i16), c18518c.m48461s5(interfaceC3048a3, i16)), 0.0f, 1, null);
                    interfaceC3048a3.mo12271u(171866457);
                    boolean zMo12268t8 = interfaceC3048a3.mo12268t(c3662g11);
                    Object objMo12199O9 = interfaceC3048a3.mo12199O();
                    if (zMo12268t8 || objMo12199O9 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O9 = new u(c3662g11);
                        interfaceC3048a3.mo12187I(objMo12199O9);
                    }
                    interfaceC3048a3.mo12262r();
                    Modifier modifierM7643d = C2066z0.m7643d(constraintLayoutScope.m15580o(modifierM7573h, c3662g18, (Function1) objMo12199O9), c18518c.m48380i4(interfaceC3048a3, i16), c18518c.m48183J4(interfaceC3048a3, i16));
                    Unit unit = Unit.f159932a;
                    interfaceC3048a3.mo12271u(171876116);
                    Object objMo12199O10 = interfaceC3048a3.mo12199O();
                    InterfaceC3048a.Companion companion8 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O10 == companion8.m12453a()) {
                        objMo12199O10 = new v(null);
                        interfaceC3048a3.mo12187I(objMo12199O10);
                    }
                    interfaceC3048a3.mo12262r();
                    Modifier modifierM144485d = C45869m0.m144485d(modifierM7643d, unit, (Function2) objMo12199O10);
                    VirtualAgentControlCoachmarkQuery.Button button = virtualAgentControlCoachmark2.getButton();
                    String primary = button != null ? button.getPrimary() : null;
                    interfaceC3048a3.mo12271u(171880970);
                    boolean zMo12203Q = interfaceC3048a3.mo12203Q(this.f168560P) | interfaceC3048a3.mo12268t(this.f168561Q) | interfaceC3048a3.mo12268t(this.f168552H);
                    Object objMo12199O11 = interfaceC3048a3.mo12199O();
                    if (zMo12203Q || objMo12199O11 == companion8.m12453a()) {
                        objMo12199O11 = new w(this.f168560P, this.f168561Q, this.f168552H);
                        interfaceC3048a3.mo12187I(objMo12199O11);
                    }
                    Function0 function02 = (Function0) objMo12199O11;
                    interfaceC3048a3.mo12262r();
                    f14 = 0.0f;
                    c3662g12 = c3662g10;
                    constraintLayoutScope2 = constraintLayoutScope;
                    C53387s.m167290h(text, heading, modifierM144485d, primary, enumC53389u, function02, interfaceC3048a3, 24576, 0);
                    interfaceC3048a3 = interfaceC3048a3;
                }
                interfaceC3048a3.mo12262r();
                SnapshotStateList<VirtualAgentControlChatbotPopupQuery.Child> snapshotStateListM246551i = this.f168574p.m246551i();
                Modifier modifierM7573h2 = C2043r1.m7573h(companion2, f14, 1, null);
                interfaceC3048a3.mo12271u(285150730);
                boolean zMo12268t9 = interfaceC3048a3.mo12268t(c3662g11);
                Object objMo12199O12 = interfaceC3048a3.mo12199O();
                if (zMo12268t9 || objMo12199O12 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O12 = new g(c3662g11);
                    interfaceC3048a3.mo12187I(objMo12199O12);
                }
                interfaceC3048a3.mo12262r();
                Modifier modifierM15580o3 = constraintLayoutScope2.m15580o(modifierM7573h2, c3662g19, (Function1) objMo12199O12);
                InterfaceC53449i1 interfaceC53449i12 = this.f168553I;
                interfaceC3048a3.mo12271u(285156559);
                Object objMo12199O13 = interfaceC3048a3.mo12199O();
                InterfaceC3048a.Companion companion9 = InterfaceC3048a.INSTANCE;
                if (objMo12199O13 == companion9.m12453a()) {
                    objMo12199O13 = new h(this.f168553I);
                    interfaceC3048a3.mo12187I(objMo12199O13);
                }
                interfaceC3048a3.mo12262r();
                C45678h.m143923g(modifierM15580o3, interfaceC53449i12, snapshotStateListM246551i, (Function1) objMo12199O13, interfaceC3048a3, 3120, 0);
                interfaceC3048a3.mo12271u(285159613);
                if (this.f168554J.getValue() != null) {
                    interfaceC3048a3.mo12271u(285160927);
                    Object objMo12199O14 = interfaceC3048a3.mo12199O();
                    if (objMo12199O14 == companion9.m12453a()) {
                        objMo12199O14 = new C2749h3();
                        interfaceC3048a3.mo12187I(objMo12199O14);
                    }
                    C2749h3 c2749h3 = (C2749h3) objMo12199O14;
                    interfaceC3048a3.mo12262r();
                    EnumC68193r enumC68193r = EnumC68193r.f272842d;
                    Modifier modifierM7573h3 = C2043r1.m7573h(companion2, f14, 1, null);
                    interfaceC3048a3.mo12271u(285171024);
                    boolean zMo12268t10 = interfaceC3048a3.mo12268t(c3662g11);
                    Object objMo12199O15 = interfaceC3048a3.mo12199O();
                    if (zMo12268t10 || objMo12199O15 == companion9.m12453a()) {
                        objMo12199O15 = new i(c3662g11);
                        interfaceC3048a3.mo12187I(objMo12199O15);
                    }
                    interfaceC3048a3.mo12262r();
                    C18467w0.m46480b(C3274k.m13892a(constraintLayoutScope2.m15580o(modifierM7573h3, c3662g17, (Function1) objMo12199O15), 1.0f), c2749h3, enumC68193r, interfaceC3048a, 432, 0);
                    interfaceC3048a3 = interfaceC3048a;
                    Object value = this.f168554J.getValue();
                    Intrinsics.m123813h(value, "null cannot be cast to non-null type com.bex.graphqlmodels.egds.elements.fragment.EgdsToast");
                    EgdsToast egdsToast = (EgdsToast) value;
                    String text2 = egdsToast.getText();
                    interfaceC3048a3.mo12271u(285179098);
                    boolean zMo12203Q2 = interfaceC3048a3.mo12203Q(egdsToast) | interfaceC3048a3.mo12203Q(this.f168574p);
                    Object objMo12199O16 = interfaceC3048a3.mo12199O();
                    if (zMo12203Q2 || objMo12199O16 == companion9.m12453a()) {
                        objMo12199O16 = new j(c2749h3, egdsToast, this.f168574p, null);
                        interfaceC3048a3.mo12187I(objMo12199O16);
                    }
                    interfaceC3048a3.mo12262r();
                    C90423g0.m167427g(text2, (Function2) objMo12199O16, interfaceC3048a3, 0);
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048a3.mo12271u(285198135);
                Object objMo12199O17 = interfaceC3048a3.mo12199O();
                if (objMo12199O17 == companion9.m12453a()) {
                    objMo12199O17 = k.f168603d;
                    interfaceC3048a3.mo12187I(objMo12199O17);
                }
                interfaceC3048a3.mo12262r();
                Modifier modifierM241498f2 = C77028m.m241498f(companion2, false, (Function1) objMo12199O17, 1, null);
                interfaceC3048a3.mo12271u(285200472);
                boolean zMo12268t11 = interfaceC3048a3.mo12268t(this.f168575q) | interfaceC3048a3.mo12268t(c3662g12) | interfaceC3048a3.mo12268t(c3662g9);
                Object objMo12199O18 = interfaceC3048a3.mo12199O();
                if (zMo12268t11 || objMo12199O18 == companion9.m12453a()) {
                    objMo12199O18 = new l(this.f168575q, c3662g12, c3662g9);
                    interfaceC3048a3.mo12187I(objMo12199O18);
                }
                interfaceC3048a3.mo12262r();
                Modifier modifierM15580o4 = constraintLayoutScope2.m15580o(modifierM241498f2, c3662g11, (Function1) objMo12199O18);
                SnapshotStateList<VirtualAgentControlChatbotPopupQuery.Child> snapshotStateListM246551i2 = this.f168574p.m246551i();
                VacChatFooterData vacChatFooterData = this.f168555K;
                InterfaceC53449i1 interfaceC53449i13 = this.f168556L;
                interfaceC3048a3.mo12271u(285210692);
                boolean zMo12203Q3 = interfaceC3048a3.mo12203Q(this.f168569k) | interfaceC3048a3.mo12268t(this.f168581w);
                Object objMo12199O19 = interfaceC3048a3.mo12199O();
                if (zMo12203Q3 || objMo12199O19 == companion9.m12453a()) {
                    objMo12199O19 = new m(this.f168569k, this.f168581w);
                    interfaceC3048a3.mo12187I(objMo12199O19);
                }
                interfaceC3048a3.mo12262r();
                C42412f2.m133577T(vacChatFooterData, modifierM15580o4, interfaceC53449i13, snapshotStateListM246551i2, (Function1) objMo12199O19, this.f168570l, this.f168545A, this.f168553I, this.f168557M, interfaceC3048a, 113246208, 0);
                interfaceC3048a2 = interfaceC3048a;
                if (this.f168558N.getValue() != null) {
                    C76840i.m240681p((VacDialogData) this.f168558N.getValue(), this.f168574p, interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12262r();
            if (this.f168563e.getHelpersHashCode() != i15) {
                this.f168564f.invoke();
            }
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatKt$ShowVacScreen$4$1$1", m123675f = "VacChat.kt", m123676l = {517}, m123677m = "invokeSuspend")
    /* renamed from: ky2.o3$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168585d;

        /* renamed from: e */
        public /* synthetic */ Object f168586e;

        /* renamed from: f */
        public final /* synthetic */ Context f168587f;

        /* renamed from: g */
        public final /* synthetic */ String f168588g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> f168589h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, String str, InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f168587f = context;
            this.f168588g = str;
            this.f168589h = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final Unit m133743n(Context context, String str, InterfaceC53449i1 interfaceC53449i1, String str2) {
            C53369a.m167252d(context, str);
            interfaceC53449i1.setValue(null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f168587f, this.f168588g, this.f168589h, continuation);
            eVar.f168586e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f168585d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f168586e;
                String key = EnumC53390v.f214032f.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String();
                final Context context = this.f168587f;
                final String str = this.f168588g;
                final InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC53449i1 = this.f168589h;
                Function1 function1 = new Function1() { // from class: ky2.p3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C42467o3.e.m133743n(context, str, interfaceC53449i1, (String) obj2);
                    }
                };
                this.f168585d = 1;
                if (C53388t.m167311b(interfaceC45853e0, key, function1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168590d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168591e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168592f;

        /* renamed from: g */
        public final /* synthetic */ C3662g f168593g;

        /* renamed from: h */
        public final /* synthetic */ C3662g f168594h;

        public f(InterfaceC53449i1<Boolean> interfaceC53449i1, C3662g c3662g, InterfaceC53449i1<Boolean> interfaceC53449i12, C3662g c3662g2, C3662g c3662g3) {
            this.f168590d = interfaceC53449i1;
            this.f168591e = c3662g;
            this.f168592f = interfaceC53449i12;
            this.f168593g = c3662g2;
            this.f168594h = c3662g3;
        }

        /* renamed from: a */
        public final void m133744a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            if (this.f168590d.getValue().booleanValue()) {
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168591e.getTop(), 0.0f, 0.0f, 6, null);
            } else if (this.f168592f.getValue().booleanValue()) {
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168593g.getTop(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168594h.getTop(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133744a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f168595d;

        public g(C3662g c3662g) {
            this.f168595d = c3662g;
        }

        /* renamed from: a */
        public final void m133745a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168595d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133745a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$h */
    public static final class h implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f168596d;

        public h(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            this.f168596d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m133746a(TextFieldValue it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f168596d.setValue(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            m133746a(textFieldValue);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f168597d;

        public i(C3662g c3662g) {
            this.f168597d = c3662g;
        }

        /* renamed from: a */
        public final void m133747a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168597d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133747a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatKt$ShowVacScreen$5$13$1", m123675f = "VacChat.kt", m123676l = {678}, m123677m = "invokeSuspend")
    /* renamed from: ky2.o3$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168598d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f168599e;

        /* renamed from: f */
        public final /* synthetic */ EgdsToast f168600f;

        /* renamed from: g */
        public final /* synthetic */ C78531p f168601g;

        /* compiled from: VacChat.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ky2.o3$j$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f168602a;

            static {
                int[] iArr = new int[EnumC2754i3.values().length];
                try {
                    iArr[EnumC2754i3.ActionPerformed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2754i3.Dismissed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f168602a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2749h3 c2749h3, EgdsToast egdsToast, C78531p c78531p, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f168599e = c2749h3;
            this.f168600f = egdsToast;
            this.f168601g = c78531p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f168599e, this.f168600f, this.f168601g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            j jVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f168598d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f168599e;
                String text = this.f168600f.getText();
                this.f168598d = 1;
                jVar = this;
                obj = C2749h3.m10859e(c2749h3, text, null, null, jVar, 6, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                jVar = this;
            }
            C78531p c78531p = jVar.f168601g;
            int i15 = a.f168602a[((EnumC2754i3) obj).ordinal()];
            if (i15 != 1) {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                c78531p.m246540M(null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$k */
    public static final class k implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final k f168603d = new k();

        /* renamed from: a */
        public final void m133748a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, -2.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m133748a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$l */
    public static final class l implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168604d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168605e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f168606f;

        public l(InterfaceC53449i1<Boolean> interfaceC53449i1, C3662g c3662g, C3662g c3662g2) {
            this.f168604d = interfaceC53449i1;
            this.f168605e = c3662g;
            this.f168606f = c3662g2;
        }

        /* renamed from: a */
        public final void m133749a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            if (this.f168604d.getValue().booleanValue()) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168605e.getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168606f.getBottom(), 0.0f, 0.0f, 6, null);
            }
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133749a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.o3$m */
    public static final class m implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35731n f168607d;

        /* renamed from: e */
        public final /* synthetic */ Function1<VirtualAgentControlMessageInput, Unit> f168608e;

        /* JADX WARN: Multi-variable type inference failed */
        public m(InterfaceC35731n interfaceC35731n, Function1<? super VirtualAgentControlMessageInput, Unit> function1) {
            this.f168607d = interfaceC35731n;
            this.f168608e = function1;
        }

        /* renamed from: a */
        public final void m133750a(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(input);
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            String string = uuidRandomUUID.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            VirtualAgentControlMessageInput virtualAgentControlMessageInput = new VirtualAgentControlMessageInput(null, null, null, null, null, null, null, abstractC46506w0M146519c, string, 127, null);
            InterfaceC35731n.a.m106906a(this.f168607d, EnumC35727j.f136785g, null, 2, null);
            this.f168608e.invoke(virtualAgentControlMessageInput);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m133750a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$n */
    public static final class n implements Function1<EnumC78542w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3514p2 f168609d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35731n f168610e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC78518i0, Unit> f168611f;

        /* renamed from: g */
        public final /* synthetic */ C78515h f168612g;

        /* compiled from: VacChat.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ky2.o3$n$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f168613a;

            static {
                int[] iArr = new int[EnumC78542w.values().length];
                try {
                    iArr[EnumC78542w.f321804d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC78542w.f321805e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f168613a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public n(InterfaceC3514p2 interfaceC3514p2, InterfaceC35731n interfaceC35731n, Function1<? super AbstractC78518i0, Unit> function1, C78515h c78515h) {
            this.f168609d = interfaceC3514p2;
            this.f168610e = interfaceC35731n;
            this.f168611f = function1;
            this.f168612g = c78515h;
        }

        /* renamed from: a */
        public final void m133751a(EnumC78542w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC3514p2 interfaceC3514p2 = this.f168609d;
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14995b();
            }
            int i14 = a.f168613a[it.ordinal()];
            if (i14 == 1) {
                InterfaceC35731n.a.m106906a(this.f168610e, EnumC35727j.f136783e, null, 2, null);
                this.f168611f.invoke(AbstractC78518i0.c.f321666a);
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f168612g.m246486b(true);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78542w enumC78542w) {
            m133751a(enumC78542w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$o */
    public static final class o implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC78530o0 f168614d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168615e;

        public o(AbstractC78530o0 abstractC78530o0, C3662g c3662g) {
            this.f168614d = abstractC78530o0;
            this.f168615e = c3662g;
        }

        /* renamed from: a */
        public final void m133752a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            if (this.f168614d != null) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168615e.getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133752a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$p */
    public static final class p implements Function1<AbstractC78518i0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC78518i0, Unit> f168616d;

        /* JADX WARN: Multi-variable type inference failed */
        public p(Function1<? super AbstractC78518i0, Unit> function1) {
            this.f168616d = function1;
        }

        /* renamed from: a */
        public final void m133753a(AbstractC78518i0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f168616d.invoke(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC78518i0 abstractC78518i0) {
            m133753a(abstractC78518i0);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$q */
    public static final class q implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC78530o0 f168617d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168618e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f168619f;

        public q(AbstractC78530o0 abstractC78530o0, C3662g c3662g, C3662g c3662g2) {
            this.f168617d = abstractC78530o0;
            this.f168618e = c3662g;
            this.f168619f = c3662g2;
        }

        /* renamed from: a */
        public final void m133754a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            if (this.f168617d != null) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168618e.getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            }
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168619f.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133754a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$r */
    public static final class r implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168620d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168621e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC78530o0 f168622f;

        /* renamed from: g */
        public final /* synthetic */ C3662g f168623g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f168624h;

        /* renamed from: i */
        public final /* synthetic */ C3662g f168625i;

        /* renamed from: j */
        public final /* synthetic */ C3662g f168626j;

        public r(InterfaceC53449i1<Boolean> interfaceC53449i1, C3662g c3662g, AbstractC78530o0 abstractC78530o0, C3662g c3662g2, InterfaceC53449i1<Boolean> interfaceC53449i12, C3662g c3662g3, C3662g c3662g4) {
            this.f168620d = interfaceC53449i1;
            this.f168621e = c3662g;
            this.f168622f = abstractC78530o0;
            this.f168623g = c3662g2;
            this.f168624h = interfaceC53449i12;
            this.f168625i = c3662g3;
            this.f168626j = c3662g4;
        }

        /* renamed from: a */
        public final void m133755a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            if (this.f168620d.getValue().booleanValue()) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168621e.getBottom(), 0.0f, 0.0f, 6, null);
            } else if (this.f168622f != null) {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168623g.getBottom(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            }
            if (this.f168624h.getValue().booleanValue()) {
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168625i.getTop(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168626j.getTop(), 0.0f, 0.0f, 6, null);
            }
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133755a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$s */
    public static final class s implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final s f168627d = new s();

        /* renamed from: a */
        public final void m133756a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, -3.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m133756a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$t */
    public static final class t implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f168628d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168629e;

        public t(C3662g c3662g, C3662g c3662g2) {
            this.f168628d = c3662g;
            this.f168629e = c3662g2;
        }

        /* renamed from: a */
        public final void m133757a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f168628d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168629e.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133757a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$u */
    public static final class u implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f168630d;

        public u(C3662g c3662g) {
            this.f168630d = c3662g;
        }

        /* renamed from: a */
        public final void m133758a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f168630d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133758a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatKt$ShowVacScreen$5$9$2$1", m123675f = "VacChat.kt", m123676l = {642}, m123677m = "invokeSuspend")
    /* renamed from: ky2.o3$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168631d;

        /* renamed from: e */
        public /* synthetic */ Object f168632e;

        public v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = new v(continuation);
            vVar.f168632e = obj;
            return vVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f168631d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f168632e;
                String key = EnumC53390v.f214032f.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String();
                this.f168631d = 1;
                if (C53388t.m167310a(interfaceC45853e0, key, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.o3$w */
    public static final class w implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f168633d;

        /* renamed from: e */
        public final /* synthetic */ String f168634e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> f168635f;

        public w(Context context, String str, InterfaceC53449i1<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC53449i1) {
            this.f168633d = context;
            this.f168634e = str;
            this.f168635f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m133759a() {
            C53369a.m167252d(this.f168633d, this.f168634e);
            this.f168635f.setValue(null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m133759a();
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ky2/o3$x", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.o3$x */
    public static final class x implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f168636a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f168637b;

        public x(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f168636a = abstractC4126q;
            this.f168637b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f168636a.mo18746d(this.f168637b);
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatKt$VacChat$1$1", m123675f = "VacChat.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ky2.o3$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168638d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC78517i f168639e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC61684g f168640f;

        /* renamed from: g */
        public final /* synthetic */ Context f168641g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f168642h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(InterfaceC78517i interfaceC78517i, InterfaceC61684g interfaceC61684g, Context context, Function0<Unit> function0, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f168639e = interfaceC78517i;
            this.f168640f = interfaceC61684g;
            this.f168641g = context;
            this.f168642h = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m133761n(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.f168639e, this.f168640f, this.f168641g, this.f168642h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f168638d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC78517i interfaceC78517i = this.f168639e;
            if (interfaceC78517i instanceof InterfaceC61682e) {
                ((InterfaceC61682e) interfaceC78517i).mo192457p(this.f168640f, this.f168641g);
            }
            InterfaceC78517i interfaceC78517i2 = this.f168639e;
            final Function0<Unit> function0 = this.f168642h;
            interfaceC78517i2.mo219033r2(new Function0() { // from class: ky2.q3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C42467o3.y.m133761n(function0);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VacChat.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.o3$z */
    public static final class z implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC78517i f168643d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f168644e;

        /* renamed from: f */
        public final /* synthetic */ String f168645f;

        /* renamed from: g */
        public final /* synthetic */ boolean f168646g;

        /* renamed from: h */
        public final /* synthetic */ Context f168647h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC78518i0, Unit> f168648i;

        /* JADX WARN: Multi-variable type inference failed */
        public z(InterfaceC78517i interfaceC78517i, Modifier modifier, String str, boolean z14, Context context, Function1<? super AbstractC78518i0, Unit> function1) {
            this.f168643d = interfaceC78517i;
            this.f168644e = modifier;
            this.f168645f = str;
            this.f168646g = z14;
            this.f168647h = context;
            this.f168648i = function1;
        }

        /* renamed from: C */
        public static final Unit m133762C(Context context, String str, InterfaceC78517i interfaceC78517i) {
            if (C53369a.m167253e(context, str, interfaceC78517i.getChatWindowStates().getChatConfig())) {
                interfaceC78517i.mo218990F2();
            }
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final UploadStatusObserver m133763D(InterfaceC78517i interfaceC78517i, String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return interfaceC78517i.mo219008a1(id4);
        }

        /* renamed from: E */
        public static final Unit m133764E(InterfaceC78517i interfaceC78517i, InterfaceC35731n interfaceC35731n, String str, List files) {
            Intrinsics.checkNotNullParameter(files, "files");
            interfaceC78517i.mo219040w0(files, str, interfaceC35731n);
            return Unit.f159932a;
        }

        /* renamed from: F */
        public static final Unit m133765F(InterfaceC78517i interfaceC78517i, VacChatConfigFragment.NotificationConfig notificationConfig, Context appContext, String conversationType) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(conversationType, "conversationType");
            interfaceC78517i.mo219001Q2(notificationConfig, appContext, conversationType);
            return Unit.f159932a;
        }

        /* renamed from: G */
        public static final Unit m133766G(InterfaceC78517i interfaceC78517i, Context context, String str, VacMenuItemAction vacMenuItemAction) {
            interfaceC78517i.mo219005Y1(context, str, vacMenuItemAction);
            return Unit.f159932a;
        }

        /* renamed from: H */
        public static final Unit m133767H(InterfaceC78517i interfaceC78517i) {
            interfaceC78517i.mo219018g0();
            return Unit.f159932a;
        }

        /* renamed from: I */
        public static final Unit m133768I(InterfaceC78517i interfaceC78517i, AbstractC46506w0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC78517i.mo219038u1(it);
            return Unit.f159932a;
        }

        /* renamed from: J */
        public static final Unit m133769J(Context context, String str, InterfaceC78517i interfaceC78517i, VirtualAgentControlMessageInput messageInput) {
            Intrinsics.checkNotNullParameter(messageInput, "messageInput");
            if (C53369a.m167253e(context, str, interfaceC78517i.getChatWindowStates().getChatConfig())) {
                C53369a.m167250b(context, str);
            }
            interfaceC78517i.mo114994I0(messageInput);
            return Unit.f159932a;
        }

        /* renamed from: K */
        public static final DownloadStatusObserver m133770K(InterfaceC78517i interfaceC78517i, String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            return interfaceC78517i.mo219011d(id4);
        }

        /* renamed from: L */
        public static final Unit m133771L(InterfaceC78517i interfaceC78517i, InterfaceC35731n interfaceC35731n, String id4, AttachmentData attachmentData) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(attachmentData, "attachmentData");
            interfaceC78517i.mo218986C1(id4, attachmentData, interfaceC35731n);
            return Unit.f159932a;
        }

        /* renamed from: M */
        public static final Unit m133772M(InterfaceC78517i interfaceC78517i, ActionSourceData srcActionData) {
            Intrinsics.checkNotNullParameter(srcActionData, "srcActionData");
            interfaceC78517i.mo219003X2(srcActionData);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m133784y(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x01a2  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01ad  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x01d0  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0211  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x021c  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x023f  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0247  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x026a  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0272  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x02a9  */
        /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
        /* renamed from: y */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m133784y(androidx.compose.runtime.InterfaceC3048a r25, int r26) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 685
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ky2.C42467o3.z.m133784y(androidx.compose.runtime.a, int):void");
        }
    }

    /* renamed from: A */
    public static final Unit m133688A(Modifier modifier, AbstractC78530o0 abstractC78530o0, Function1 function1, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133738w(modifier, abstractC78530o0, function1, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a0  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133689B(androidx.compose.p019ui.Modifier r47, @org.jetbrains.annotations.NotNull final vx2.C78533q r48, @org.jetbrains.annotations.NotNull final vx2.C78531p r49, @org.jetbrains.annotations.NotNull final vx2.C78511f r50, @org.jetbrains.annotations.NotNull final vx2.C78508d0 r51, @org.jetbrains.annotations.NotNull final java.lang.String r52, boolean r53, kotlin.jvm.functions.Function0<kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.VirtualAgentControlMessageInput, kotlin.Unit> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r57, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r58, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r59, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r60, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r61, @org.jetbrains.annotations.NotNull vx2.C78515h r62, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super p618te.VacChatConfigFragment.NotificationConfig, ? super android.content.Context, ? super java.lang.String, kotlin.Unit> r63, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p618te.VacMenuItemAction, kotlin.Unit> r64, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r65, kotlin.jvm.functions.Function1<? super ma.AbstractC46506w0<? extends java.util.List<md0.GraphQLPairInput>>, kotlin.Unit> r66, androidx.compose.runtime.InterfaceC3048a r67, final int r68, final int r69, final int r70) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42467o3.m133689B(androidx.compose.ui.Modifier, vx2.q, vx2.p, vx2.f, vx2.d0, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, vx2.h, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m133690C(Function1 function1, AbstractC78518i0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m133691D(Function1 function1, C78515h c78515h, VacMenuItemAction vacMenuItemAction) {
        function1.invoke(vacMenuItemAction);
        c78515h.m246486b(false);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m133692E(C78515h c78515h) {
        c78515h.m246486b(false);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m133693F(Modifier modifier, C78533q c78533q, C78531p c78531p, C78511f c78511f, C78508d0 c78508d0, String str, boolean z14, Function0 function0, Function1 function1, Function1 function12, Function2 function2, Function1 function13, Function1 function14, Function1 function15, Function2 function22, C78515h c78515h, Function3 function3, Function1 function16, Function0 function02, Function1 function17, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m133689B(modifier, c78533q, c78531p, c78511f, c78508d0, str, z14, function0, function1, function12, function2, function13, function14, function15, function22, c78515h, function3, function16, function02, function17, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m133694G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m133695H(AbstractC46506w0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m133696I(final AbstractC78528n0 abstractC78528n0, final C2738f2 c2738f2, final InterfaceC53449i1<String> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1293475966);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC78528n0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1293475966, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.FetchFormView (VacChat.kt:735)");
            }
            if (abstractC78528n0 != null && (abstractC78528n0 instanceof VacReportProblemData) && c2738f2 != null) {
                C76851t.m240713t((VacReportProblemData) abstractC78528n0, c2738f2, interfaceC53449i1, interfaceC3048aMo12172C, (i15 & 896) | (C2738f2.f14586e << 3) | (i15 & 112));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.z2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42467o3.m133697J(abstractC78528n0, c2738f2, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m133697J(AbstractC78528n0 abstractC78528n0, C2738f2 c2738f2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133696I(abstractC78528n0, c2738f2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133698K(boolean r22, androidx.compose.p019ui.Modifier r23, final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42467o3.m133698K(boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m133699L(InterfaceC35731n interfaceC35731n, Function1 function1) {
        InterfaceC35731n.a.m106906a(interfaceC35731n, EnumC35727j.f136788j, null, 2, null);
        function1.invoke(AbstractC78518i0.c.f321666a);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m133700M(boolean z14, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m133698K(z14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:346:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133701N(final vx2.AbstractC78530o0 r47, final vx2.VacChatFooterData r48, final vx2.VacConversationIntro r49, androidx.compose.p019ui.Modifier r50, final vx2.AbstractC78528n0 r51, final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r52, final kotlin.InterfaceC53449i1<java.lang.String> r53, final vx2.C78531p r54, final vx2.C78511f r55, final vx2.C78508d0 r56, final java.lang.String r57, final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r58, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r59, final kotlin.jvm.functions.Function1<? super md0.VirtualAgentControlMessageInput, kotlin.Unit> r60, final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r61, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r62, final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r63, final vx2.C78515h r64, final kotlin.jvm.functions.Function0<kotlin.Unit> r65, boolean r66, kotlin.jvm.functions.Function1<? super ma.AbstractC46506w0<? extends java.util.List<md0.GraphQLPairInput>>, kotlin.Unit> r67, final java.lang.String r68, androidx.compose.runtime.InterfaceC3048a r69, final int r70, final int r71, final int r72, final int r73) {
        /*
            Method dump skipped, instructions count: 1717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42467o3.m133701N(vx2.o0, vx2.j0, vx2.l0, androidx.compose.ui.Modifier, vx2.n0, kotlin.jvm.functions.Function1, n0.i1, vx2.p, vx2.f, vx2.d0, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, vx2.h, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m133702O(AbstractC46506w0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final InterfaceC53418c0 m133703P(InterfaceC4149x interfaceC4149x, final C78531p c78531p, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: ky2.a3
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C42467o3.m133704Q(c78531p, interfaceC4149x2, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new x(lifecycle, interfaceC4139u);
    }

    /* renamed from: Q */
    public static final void m133704Q(C78531p c78531p, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_START) {
            c78531p.m246539L(true);
        } else if (event == AbstractC4126q.a.ON_STOP || event == AbstractC4126q.a.ON_PAUSE) {
            c78531p.m246539L(false);
        }
    }

    /* renamed from: R */
    public static final Unit m133705R(C78531p c78531p) {
        c78531p.m246544Q("");
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m133706S(AbstractC78530o0 abstractC78530o0, VacChatFooterData vacChatFooterData, VacConversationIntro vacConversationIntro, Modifier modifier, AbstractC78528n0 abstractC78528n0, Function1 function1, InterfaceC53449i1 interfaceC53449i1, C78531p c78531p, C78511f c78511f, C78508d0 c78508d0, String str, Function1 function12, Function2 function2, Function1 function13, Function1 function14, Function2 function22, Function1 function15, C78515h c78515h, Function0 function0, boolean z14, Function1 function16, String str2, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m133701N(abstractC78530o0, vacChatFooterData, vacConversationIntro, modifier, abstractC78528n0, function1, interfaceC53449i1, c78531p, c78511f, c78508d0, str, function12, function2, function13, function14, function22, function15, c78515h, function0, z14, function16, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0129  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133707T(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final vx2.InterfaceC78517i r30, boolean r31, py2.InterfaceC61684g r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42467o3.m133707T(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, vx2.i, boolean, py2.g, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m133708U(InterfaceC78517i interfaceC78517i) {
        interfaceC78517i.getChatWindowStates().m246542O(false);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m133709V(Modifier modifier, Function0 function0, InterfaceC78517i interfaceC78517i, boolean z14, InterfaceC61684g interfaceC61684g, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133707T(modifier, function0, interfaceC78517i, z14, interfaceC61684g, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017c  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133710W(androidx.compose.p019ui.Modifier r34, final vx2.AbstractC78530o0 r35, final vx2.VacConversationIntro r36, @org.jetbrains.annotations.NotNull final vx2.VacChatFooterData r37, vx2.AbstractC78528n0 r38, @org.jetbrains.annotations.NotNull final vx2.C78531p r39, @org.jetbrains.annotations.NotNull final vx2.C78511f r40, @org.jetbrains.annotations.NotNull final vx2.C78508d0 r41, @org.jetbrains.annotations.NotNull final java.lang.String r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.VirtualAgentControlMessageInput, kotlin.Unit> r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, k22.DownloadStatusObserver> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super k22.AttachmentData, kotlin.Unit> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.ActionSourceData, kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver> r49, @org.jetbrains.annotations.NotNull final vx2.C78515h r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r51, boolean r52, kotlin.jvm.functions.Function1<? super ma.AbstractC46506w0<? extends java.util.List<md0.GraphQLPairInput>>, kotlin.Unit> r53, final java.lang.String r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42467o3.m133710W(androidx.compose.ui.Modifier, vx2.o0, vx2.l0, vx2.j0, vx2.n0, vx2.p, vx2.f, vx2.d0, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, vx2.h, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m133711X(AbstractC46506w0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m133712Y(Modifier modifier, AbstractC78530o0 abstractC78530o0, VacConversationIntro vacConversationIntro, VacChatFooterData vacChatFooterData, AbstractC78528n0 abstractC78528n0, C78531p c78531p, C78511f c78511f, C78508d0 c78508d0, String str, Function1 function1, Function1 function12, Function2 function2, Function1 function13, Function1 function14, Function2 function22, Function1 function15, C78515h c78515h, Function0 function0, boolean z14, Function1 function16, String str2, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m133710W(modifier, abstractC78530o0, vacConversationIntro, vacChatFooterData, abstractC78528n0, c78531p, c78511f, c78508d0, str, function1, function12, function2, function13, function14, function22, function15, c78515h, function0, z14, function16, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m133717b0(@NotNull InterfaceC35731n tracker, @NotNull ClientSideAttributes clientSideAttributes, List<ChatWindowUIQuery.Analytic> list) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                VacAnalyticsFragment vacAnalyticsFragment = ((ChatWindowUIQuery.Analytic) it.next()).getVacAnalyticsFragment();
                if ((vacAnalyticsFragment != null ? vacAnalyticsFragment.getOnVirtualAgentControlOutcomeAnalyticEvent() : null) == null || !Intrinsics.m123810e(vacAnalyticsFragment.getOnVirtualAgentControlOutcomeAnalyticEvent().getEventName(), Event.INSTANCE.m80697a().m80696a().getEventName())) {
                    vacAnalyticsFragment = null;
                }
                if (vacAnalyticsFragment != null) {
                    arrayList.add(vacAnalyticsFragment);
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                InterfaceC35731n.a.m106908c(tracker, (VacAnalyticsFragment) it4.next(), clientSideAttributes, null, null, null, 28, null);
            }
        }
    }

    /* renamed from: w */
    public static final void m133738w(Modifier modifier, final AbstractC78530o0 abstractC78530o0, final Function1<? super EnumC78542w, Unit> function1, List<ParticipantData> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        final List<ParticipantData> list2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-652625653);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC78530o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            list2 = list;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-652625653, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.ComposeHeaderOrToolbar (VacChat.kt:805)");
            }
            final InterfaceC35731n interfaceC35731n = (InterfaceC35731n) interfaceC3048aMo12172C.mo12231e(C35733p.m106914c());
            if (abstractC78530o0 instanceof VacToolbarData) {
                interfaceC3048aMo12172C.mo12271u(-1098190880);
                VacToolbarData vacToolbarData = (VacToolbarData) abstractC78530o0;
                interfaceC3048aMo12172C.mo12271u(-1836537901);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35731n) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ky2.b3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42467o3.m133739x(interfaceC35731n, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                C78610n.m246875d(vacToolbarData, modifier2, false, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 << 3) & 112, 4);
                interfaceC3048aMo12172C.mo12262r();
                list2 = list;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1097927039);
                Intrinsics.m123813h(abstractC78530o0, "null cannot be cast to non-null type com.eg.shareduicomponents.virtualAgent.chatbot.common.VacChatHeaderData");
                VacChatHeaderData vacChatHeaderData = (VacChatHeaderData) abstractC78530o0;
                interfaceC3048aMo12172C.mo12271u(-1836526277);
                int i16 = i15 & 896;
                boolean z14 = i16 == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ky2.c3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42467o3.m133740y(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1836528788);
                boolean z15 = i16 == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ky2.e3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C42467o3.m133741z(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                C78606j.m246849i(vacChatHeaderData, modifier2, function0, (Function0) objMo12199O3, list, interfaceC3048aMo12172C, (i15 << 3) & 57456, 0);
                list2 = list;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier3 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.f3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42467o3.m133688A(modifier3, abstractC78530o0, function1, list2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m133739x(InterfaceC35731n interfaceC35731n, Function1 function1) {
        InterfaceC35731n.a.m106906a(interfaceC35731n, EnumC35727j.f136783e, null, 2, null);
        function1.invoke(EnumC78542w.f321804d);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m133740y(Function1 function1) {
        function1.invoke(EnumC78542w.f321805e);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m133741z(Function1 function1) {
        function1.invoke(EnumC78542w.f321804d);
        return Unit.f159932a;
    }
}

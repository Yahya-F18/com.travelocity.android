package ux2;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import fz2.C28621a;
import fz2.C28638r;
import fz2.C28640t;
import fz2.C28644x;
import fz2.VacOutboundMessageElementFileData;
import fz2.VacOutboundMessageElementTextData;
import gy2.C31093a;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import ix2.InterfaceC35731n;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import k22.AttachmentData;
import k22.DownloadStatusObserver;
import k22.InterfaceC38625d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.AuthenticationConfigInput;
import md0.ClientContextInput;
import md0.ContextInput;
import md0.ConversationContextInput;
import md0.GraphQLPairInput;
import md0.IdentityInput;
import md0.VirtualAgentControlMessageInput;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p618te.VacChatConfigFragment;
import p618te.VacMenuItemAction;
import p618te.VirtualAgentControlFileItemFragment;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p618te.VirtualAgentControlOutboundFileMessageElementFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;
import p618te.VirtualAgentControlOutboundTextMessageElementFragment;
import p699wb.ActiveConversationQuery;
import p699wb.ChatWindowUIQuery;
import p699wb.SendMessageMutation;
import p699wb.VacConfigQuery;
import p760y0.SnapshotStateList;
import py2.C61681d;
import re.VirtualAgentControlChatHistoryFragment;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vx2.ActionSourceData;
import vx2.C78508d0;
import vx2.C78511f;
import vx2.C78515h;
import vx2.C78531p;
import vx2.C78532p0;
import vx2.C78533q;
import vx2.ClearAllIndicatorEvent;
import vx2.ConversationConfigs;
import vx2.InterfaceC78517i;
import wx2.C81041b;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCentreViewModel.kt */
@Metadata(m122959d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0014JM\u00102\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\t2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\t04H\u0016¢\u0006\u0004\b6\u00107J%\u0010;\u001a\u00020\t2\u0014\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000209\u0018\u00010\u001e08H\u0016¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u00020\t2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\t04¢\u0006\u0004\b=\u00107J\u0017\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\tH\u0000¢\u0006\u0004\bA\u0010\u0014J\u000f\u0010B\u001a\u00020\u0010H\u0000¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D08H\u0000¢\u0006\u0004\bE\u0010FJ'\u0010K\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020+H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010G\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010SJ/\u0010V\u001a\u00020\t2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020T0\u001e2\b\u0010G\u001a\u0004\u0018\u00010\u000e2\u0006\u0010J\u001a\u00020+H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020X2\u0006\u0010G\u001a\u00020\u000eH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010\u0014J\u000f\u0010\\\u001a\u00020\tH\u0016¢\u0006\u0004\b\\\u0010\u0014J)\u0010b\u001a\u00020\t2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020\u000e2\b\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\bb\u0010cJ)\u0010f\u001a\u00020\t2\b\u0010e\u001a\u0004\u0018\u00010d2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020\u000eH\u0016¢\u0006\u0004\bf\u0010gR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010h\u001a\u0004\bi\u0010jR\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010kR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u00101\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010oR\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R#\u0010\u0095\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0092\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R&\u0010\u0099\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010{\u001a\u0005\b\u0097\u0001\u0010\u0019\"\u0005\b\u0098\u0001\u0010\u000bR&\u0010\u009d\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010{\u001a\u0005\b\u009b\u0001\u0010\u0019\"\u0005\b\u009c\u0001\u0010\u000bR0\u0010£\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009e\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\b¡\u0001\u0010F\"\u0005\b¢\u0001\u0010<R&\u0010§\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¤\u0001\u0010{\u001a\u0005\b¥\u0001\u0010\u0019\"\u0005\b¦\u0001\u0010\u000bR\u001e\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010\u0094\u0001R&\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070ª\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010·\u0001\u001a\u00030°\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¿\u0001\u001a\u00030¸\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010Ç\u0001\u001a\u00030À\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R*\u0010Ï\u0001\u001a\u00030È\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R(\u0010,\u001a\u00020+8\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R*\u0010Ý\u0001\u001a\u00030Ö\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R(\u0010ã\u0001\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\bÞ\u0001\u0010o\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R*\u0010ç\u0001\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\bä\u0001\u0010o\u001a\u0006\bå\u0001\u0010à\u0001\"\u0006\bæ\u0001\u0010â\u0001R*\u0010ï\u0001\u001a\u00030è\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R.\u0010ò\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e088\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0006\bð\u0001\u0010 \u0001\u001a\u0004\bp\u0010F\"\u0005\bñ\u0001\u0010<R,\u0010ù\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001¨\u0006ú\u0001"}, m122960d2 = {"Lux2/d;", "Landroidx/lifecycle/d1;", "Lvx2/i;", "Lmd0/x40;", "conversationContextInput", "<init>", "(Lmd0/x40;)V", "", "fetchHeader", "", "C3", "(Z)V", "Lmd0/u25;", GrowthMobileProviderImpl.MESSAGE, "", "umid", "Lxv3/b2;", "P3", "(Lmd0/u25;Ljava/lang/String;)Lxv3/b2;", "y3", "()V", "format", "B3", "(Ljava/lang/String;)Ljava/lang/String;", "z3", "()Z", "messageID", "status", "Y3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lwb/b$c;", "data", "Lre/pg0$a;", "A3", "(Ljava/util/List;)Ljava/util/List;", "K3", "Loz2/a;", "commonVMComponent", "Lmd0/u40;", "context", "Ltz2/u;", "telemetry", "Lix2/n;", "trackingProvider", "Lk22/d;", "fileManager", "Lfz2/r;", "uriToFileConvertor", "pointOfSale", "L3", "(Loz2/a;Lmd0/u40;Ltz2/u;Lix2/n;Lk22/d;Lfz2/r;Ljava/lang/String;Z)V", "Lkotlin/Function0;", "onSuccess", "r2", "(Lkotlin/jvm/functions/Function0;)V", "Lma/w0;", "Lmd0/df1;", "conversationHistoryAttributes", "u1", "(Lma/w0;)V", "G3", "messageInput", "I0", "(Lmd0/u25;)V", "E3", "D3", "()Lxv3/b2;", "Lmd0/x00;", "H3", "()Lma/w0;", "id", "Lk22/a;", "attachmentData", "tracker", "C1", "(Ljava/lang/String;Lk22/a;Lix2/n;)V", "Lvx2/a;", "actionSourceData", "X2", "(Lvx2/a;)V", "Lk22/c;", "d", "(Ljava/lang/String;)Lk22/c;", "Landroid/net/Uri;", "fileList", "w0", "(Ljava/util/List;Ljava/lang/String;Lix2/n;)V", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "a1", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "F2", "g0", "Landroid/content/Context;", "appContext", "conversationType", "Lte/x3;", "action", "Y1", "(Landroid/content/Context;Ljava/lang/String;Lte/x3;)V", "Lte/y1$c;", "notificationConfig", "Q2", "(Lte/y1$c;Landroid/content/Context;Ljava/lang/String;)V", "Lmd0/x40;", "e", "()Lmd0/x40;", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lk22/d;", "g", "Ljava/lang/String;", "h", "authToken", "i", "Lfz2/r;", "j", "Ltz2/u;", "getTelemetry", "()Ltz2/u;", "V3", "(Ltz2/u;)V", "k", "Z", "isFirstMessageSent", "Lfz2/t;", "l", "Lfz2/t;", "updater", "Lfz2/x;", "m", "Lfz2/x;", "convertor", "Lfz2/a;", "n", "Lfz2/a;", "attachmentHandler", "Lpy2/d;", "o", "Lpy2/d;", "actionHandler", "Lgy2/a;", "p", "Lgy2/a;", "vacExperienceApiProxy", "Law3/e0;", "", "q", "Law3/e0;", "loadingStart", "r", "getVacConfigPresent$virtual_agent_productionRelease", "X3", "vacConfigPresent", "s", "getActiveConversationPresent$virtual_agent_productionRelease", "Q3", "activeConversationPresent", "Lmd0/km;", "t", "Lma/w0;", "F3", "R3", "authenticationConfig", "u", "getViewModelInitialized", "setViewModelInitialized", "viewModelInitialized", Defaults.ABLY_VERSION_PARAM, "mutableIsFetchActiveConversationSuccess", "Law3/s0;", "w", "Law3/s0;", "I3", "()Law3/s0;", "fetchActiveConversationSuccess", "Lvx2/f;", "x", "Lvx2/f;", "K0", "()Lvx2/f;", "setChatFooterStates", "(Lvx2/f;)V", "chatFooterStates", "Lvx2/h;", "y", "Lvx2/h;", "v0", "()Lvx2/h;", "setChatHeaderState", "(Lvx2/h;)V", "chatHeaderState", "Lvx2/d0;", "z", "Lvx2/d0;", "d0", "()Lvx2/d0;", "setChatParticipantStates", "(Lvx2/d0;)V", "chatParticipantStates", "Lvx2/q;", "A", "Lvx2/q;", "e2", "()Lvx2/q;", "setChatWindowUIQueryStates", "(Lvx2/q;)V", "chatWindowUIQueryStates", "B", "Lix2/n;", "getTrackingProvider", "()Lix2/n;", "W3", "(Lix2/n;)V", "Lvx2/p;", "C", "Lvx2/p;", "i1", "()Lvx2/p;", "setChatWindowStates", "(Lvx2/p;)V", "chatWindowStates", "D", "J3", "()Ljava/lang/String;", "U3", "(Ljava/lang/String;)V", "sessionID", "E", "s2", "S3", "duaId", "Lvx2/s;", "F", "Lvx2/s;", "n1", "()Lvx2/s;", "setConversationConfigs", "(Lvx2/s;)V", "conversationConfigs", "G", "setBuildVersion", "buildVersion", "H", "Ljava/lang/Long;", "getInitializedTime", "()Ljava/lang/Long;", "T3", "(Ljava/lang/Long;)V", "initializedTime", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ux2.d */
/* loaded from: classes2.dex */
public final class C76780d extends AbstractC4086d1 implements InterfaceC78517i {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public C78533q chatWindowUIQueryStates;

    /* renamed from: B, reason: from kotlin metadata */
    public InterfaceC35731n trackingProvider;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public C78531p chatWindowStates;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public String sessionID;

    /* renamed from: E, reason: from kotlin metadata */
    public String duaId;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public ConversationConfigs conversationConfigs;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public AbstractC46506w0<String> buildVersion;

    /* renamed from: H, reason: from kotlin metadata */
    public Long initializedTime;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ConversationContextInput conversationContextInput;

    /* renamed from: e, reason: from kotlin metadata */
    public ContextInput context;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC38625d fileManager;

    /* renamed from: g, reason: from kotlin metadata */
    public String pointOfSale;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String authToken;

    /* renamed from: i, reason: from kotlin metadata */
    public C28638r uriToFileConvertor;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC74589u telemetry;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isFirstMessageSent;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C28640t updater;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C28644x convertor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public C28621a attachmentHandler;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public C61681d actionHandler;

    /* renamed from: p, reason: from kotlin metadata */
    public C31093a vacExperienceApiProxy;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Long> loadingStart;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean vacConfigPresent;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean activeConversationPresent;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public AbstractC46506w0<AuthenticationConfigInput> authenticationConfig;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean viewModelInitialized;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableIsFetchActiveConversationSuccess;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> fetchActiveConversationSuccess;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public C78511f chatFooterStates;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public C78515h chatHeaderState;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public C78508d0 chatParticipantStates;

    /* compiled from: CommunicationCentreViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.viewmodel.CommunicationCentreViewModel$fetchChatWindowUIQuery$1", m123675f = "CommunicationCentreViewModel.kt", m123676l = {177, 177}, m123677m = "invokeSuspend")
    /* renamed from: ux2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311490d;

        /* renamed from: f */
        public final /* synthetic */ ChatWindowUIQuery f311492f;

        /* compiled from: CommunicationCentreViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ux2.d$a$a, reason: collision with other inner class name */
        public static final class C90200a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C76780d f311493d;

            public C90200a(C76780d c76780d) {
                this.f311493d = c76780d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ChatWindowUIQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f311493d.getChatWindowUIQueryStates().m246603b(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ChatWindowUIQuery chatWindowUIQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f311492f = chatWindowUIQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76780d.this.new a(this.f311492f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        
            if (((aw3.InterfaceC5625s0) r5).collect(r1, r4) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f311490d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L16:
                kotlin.ResultKt.m122984b(r5)
                goto L4c
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L3a
            L1e:
                kotlin.ResultKt.m122984b(r5)
                ux2.d r5 = ux2.C76780d.this
                gy2.a r5 = ux2.C76780d.m240541v3(r5)
                if (r5 != 0) goto L2f
                java.lang.String r5 = "vacExperienceApiProxy"
                kotlin.jvm.internal.Intrinsics.m123828w(r5)
                r5 = 0
            L2f:
                wb.f r1 = r4.f311492f
                r4.f311490d = r3
                java.lang.Object r5 = r5.m92729p(r1, r4)
                if (r5 != r0) goto L3a
                goto L4b
            L3a:
                aw3.s0 r5 = (aw3.InterfaceC5625s0) r5
                ux2.d$a$a r1 = new ux2.d$a$a
                ux2.d r3 = ux2.C76780d.this
                r1.<init>(r3)
                r4.f311490d = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ux2.C76780d.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCentreViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.viewmodel.CommunicationCentreViewModel$getActiveConversation$1", m123675f = "CommunicationCentreViewModel.kt", m123676l = {413, 413}, m123677m = "invokeSuspend")
    /* renamed from: ux2.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311494d;

        /* compiled from: CommunicationCentreViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ux2.d$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C76780d f311496d;

            public a(C76780d c76780d) {
                this.f311496d = c76780d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ActiveConversationQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f311496d.getChatWindowStates().m246546S(true);
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f311496d.loadingStart.setValue(Boxing.m123673e(System.currentTimeMillis()));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f311496d.mutableIsFetchActiveConversationSuccess.setValue(Boxing.m123669a(true));
                    ActiveConversationQuery.VirtualAgentControlMessages virtualAgentControlMessages = ((ActiveConversationQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getVirtualAgentControlMessages();
                    List<ActiveConversationQuery.Message> listM248220a = virtualAgentControlMessages != null ? virtualAgentControlMessages.m248220a() : null;
                    this.f311496d.m240556Q3(true);
                    Boxing.m123669a(this.f311496d.getChatWindowStates().m246552j().addAll(0, this.f311496d.m240546A3(listM248220a)));
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76780d.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
        
            if (((aw3.InterfaceC5625s0) r9).collect(r1, r8) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f311494d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L16:
                kotlin.ResultKt.m122984b(r9)
                goto L7f
            L1a:
                kotlin.ResultKt.m122984b(r9)
                goto L6d
            L1e:
                kotlin.ResultKt.m122984b(r9)
                ux2.d r9 = ux2.C76780d.this
                ma.w0 r9 = r9.m240550F3()
                java.lang.Object r9 = r9.m146515a()
                md0.km r9 = (md0.AuthenticationConfigInput) r9
                r1 = 0
                if (r9 != 0) goto L36
                md0.km r9 = new md0.km
                r4 = 3
                r9.<init>(r1, r1, r4, r1)
            L36:
                ux2.d r4 = ux2.C76780d.this
                md0.u40 r4 = ux2.C76780d.m240538s3(r4)
                if (r4 != 0) goto L44
                java.lang.String r4 = "context"
                kotlin.jvm.internal.Intrinsics.m123828w(r4)
                r4 = r1
            L44:
                ux2.d r5 = ux2.C76780d.this
                md0.x40 r5 = r5.getConversationContextInput()
                ux2.d r6 = ux2.C76780d.this
                ma.w0 r6 = r6.m240552H3()
                wb.b r7 = new wb.b
                r7.<init>(r9, r4, r5, r6)
                ux2.d r9 = ux2.C76780d.this
                gy2.a r9 = ux2.C76780d.m240541v3(r9)
                if (r9 != 0) goto L63
                java.lang.String r9 = "vacExperienceApiProxy"
                kotlin.jvm.internal.Intrinsics.m123828w(r9)
                goto L64
            L63:
                r1 = r9
            L64:
                r8.f311494d = r3
                java.lang.Object r9 = r1.m92719d(r7, r8)
                if (r9 != r0) goto L6d
                goto L7e
            L6d:
                aw3.s0 r9 = (aw3.InterfaceC5625s0) r9
                ux2.d$b$a r1 = new ux2.d$b$a
                ux2.d r3 = ux2.C76780d.this
                r1.<init>(r3)
                r8.f311494d = r2
                java.lang.Object r8 = r9.collect(r1, r8)
                if (r8 != r0) goto L7f
            L7e:
                return r0
            L7f:
                kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
                r8.<init>()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ux2.C76780d.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCentreViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.viewmodel.CommunicationCentreViewModel$getChatConfigs$1", m123675f = "CommunicationCentreViewModel.kt", m123676l = {190, 190}, m123677m = "invokeSuspend")
    /* renamed from: ux2.d$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311497d;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f311499f;

        /* compiled from: CommunicationCentreViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ux2.d$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C76780d f311500d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f311501e;

            public a(C76780d c76780d, Function0<Unit> function0) {
                this.f311500d = c76780d;
                this.f311501e = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<VacConfigQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f311500d.loadingStart.setValue(null);
                    this.f311500d.getChatWindowStates().m246546S(true);
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f311500d.loadingStart.setValue(Boxing.m123673e(System.currentTimeMillis()));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f311500d.m240563X3(true);
                    VacConfigQuery.VirtualAgentControlConfiguration virtualAgentControlConfiguration = ((VacConfigQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getVirtualAgentControlConfiguration();
                    C76780d c76780d = this.f311500d;
                    Function0<Unit> function0 = this.f311501e;
                    C78532p0.f321752a.m246593r(virtualAgentControlConfiguration.getLocalizationContent().getLocalizationContentFragment());
                    String authToken = virtualAgentControlConfiguration.getAuthToken();
                    if (authToken == null) {
                        authToken = "";
                    }
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    c76780d.m240557R3(companion.m146519c(new AuthenticationConfigInput(companion.m146519c(authToken), null, 2, null)));
                    c76780d.authToken = authToken;
                    if (StringsKt.m130339n0(authToken)) {
                        c76780d.getChatWindowStates().m246546S(true);
                    } else {
                        function0.invoke();
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f311499f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76780d.this.new c(this.f311499f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
        
            if (((aw3.InterfaceC5625s0) r6).collect(r1, r5) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f311497d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L16:
                kotlin.ResultKt.m122984b(r6)
                goto L61
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L4d
            L1e:
                kotlin.ResultKt.m122984b(r6)
                wb.l1 r6 = new wb.l1
                ux2.d r1 = ux2.C76780d.this
                md0.u40 r1 = ux2.C76780d.m240538s3(r1)
                r4 = 0
                if (r1 != 0) goto L32
                java.lang.String r1 = "context"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                r1 = r4
            L32:
                r6.<init>(r4, r1, r3, r4)
                ux2.d r1 = ux2.C76780d.this
                gy2.a r1 = ux2.C76780d.m240541v3(r1)
                if (r1 != 0) goto L43
                java.lang.String r1 = "vacExperienceApiProxy"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                goto L44
            L43:
                r4 = r1
            L44:
                r5.f311497d = r3
                java.lang.Object r6 = r4.m92731r(r6, r5)
                if (r6 != r0) goto L4d
                goto L60
            L4d:
                aw3.s0 r6 = (aw3.InterfaceC5625s0) r6
                ux2.d$c$a r1 = new ux2.d$c$a
                ux2.d r3 = ux2.C76780d.this
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r5.f311499f
                r1.<init>(r3, r4)
                r5.f311497d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L61
            L60:
                return r0
            L61:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ux2.C76780d.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCentreViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.viewmodel.CommunicationCentreViewModel$sendMessageMutation$1", m123675f = "CommunicationCentreViewModel.kt", m123676l = {267, 267}, m123677m = "invokeSuspend")
    /* renamed from: ux2.d$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311502d;

        /* renamed from: f */
        public final /* synthetic */ VirtualAgentControlMessageInput f311504f;

        /* renamed from: g */
        public final /* synthetic */ String f311505g;

        /* compiled from: CommunicationCentreViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ux2.d$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C76780d f311506d;

            /* renamed from: e */
            public final /* synthetic */ String f311507e;

            public a(C76780d c76780d, String str) {
                this.f311506d = c76780d;
                this.f311507e = str;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<SendMessageMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                SendMessageMutation.SendMessage sendMessage;
                SendMessageMutation.SendMessage sendMessage2;
                SendMessageMutation.SendMessage sendMessage3;
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    Boxing.m123672d(Log.d("SendMutation", "Loading"));
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    C76780d c76780d = this.f311506d;
                    String str = this.f311507e;
                    c76780d.m240564Y3(str, str, C78532p0.f321752a.m246595t());
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SendMessageMutation.Data data = (SendMessageMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    C76780d c76780d2 = this.f311506d;
                    String deliveryStatus = null;
                    String messageId = (data == null || (sendMessage3 = data.getSendMessage()) == null) ? null : sendMessage3.getMessageId();
                    String umid = (data == null || (sendMessage2 = data.getSendMessage()) == null) ? null : sendMessage2.getUmid();
                    if (data != null && (sendMessage = data.getSendMessage()) != null) {
                        deliveryStatus = sendMessage.getDeliveryStatus();
                    }
                    c76780d2.m240564Y3(messageId, umid, deliveryStatus);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(VirtualAgentControlMessageInput virtualAgentControlMessageInput, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f311504f = virtualAgentControlMessageInput;
            this.f311505g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76780d.this.new d(this.f311504f, this.f311505g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
        
            if (((aw3.InterfaceC5625s0) r9).collect(r1, r8) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f311502d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L16:
                kotlin.ResultKt.m122984b(r9)
                goto L6f
            L1a:
                kotlin.ResultKt.m122984b(r9)
                goto L5b
            L1e:
                kotlin.ResultKt.m122984b(r9)
                wb.e1 r9 = new wb.e1
                ux2.d r1 = ux2.C76780d.this
                md0.u40 r1 = ux2.C76780d.m240538s3(r1)
                r4 = 0
                if (r1 != 0) goto L32
                java.lang.String r1 = "context"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                r1 = r4
            L32:
                md0.u25 r5 = r8.f311504f
                ux2.d r6 = ux2.C76780d.this
                md0.x40 r6 = r6.getConversationContextInput()
                ux2.d r7 = ux2.C76780d.this
                ma.w0 r7 = r7.m240550F3()
                r9.<init>(r1, r5, r6, r7)
                ux2.d r1 = ux2.C76780d.this
                gy2.a r1 = ux2.C76780d.m240541v3(r1)
                if (r1 != 0) goto L51
                java.lang.String r1 = "vacExperienceApiProxy"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                goto L52
            L51:
                r4 = r1
            L52:
                r8.f311502d = r3
                java.lang.Object r9 = r4.m92725l(r9, r8)
                if (r9 != r0) goto L5b
                goto L6e
            L5b:
                aw3.s0 r9 = (aw3.InterfaceC5625s0) r9
                ux2.d$d$a r1 = new ux2.d$d$a
                ux2.d r3 = ux2.C76780d.this
                java.lang.String r4 = r8.f311505g
                r1.<init>(r3, r4)
                r8.f311502d = r2
                java.lang.Object r8 = r9.collect(r1, r8)
                if (r8 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
                r8.<init>()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: ux2.C76780d.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C76780d(@NotNull ConversationContextInput conversationContextInput) {
        Intrinsics.checkNotNullParameter(conversationContextInput, "conversationContextInput");
        this.conversationContextInput = conversationContextInput;
        this.authToken = "";
        this.updater = new C28640t();
        this.convertor = new C28644x();
        this.attachmentHandler = new C28621a();
        this.actionHandler = new C61681d();
        this.loadingStart = C5629u0.m25784a(null);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        this.authenticationConfig = companion.m146519c(new AuthenticationConfigInput(companion.m146519c(""), null, 2, null));
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this.mutableIsFetchActiveConversationSuccess = interfaceC5597e0M25784a;
        this.fetchActiveConversationSuccess = C5608k.m25678b(interfaceC5597e0M25784a);
        this.chatFooterStates = new C78511f();
        this.chatHeaderState = new C78515h();
        this.chatParticipantStates = new C78508d0();
        this.chatWindowUIQueryStates = new C78533q();
        this.chatWindowStates = new C78531p();
        this.sessionID = "";
        this.conversationConfigs = new ConversationConfigs(null, null, null, null, null, 31, null);
        this.buildVersion = companion.m146517a();
    }

    /* renamed from: C3 */
    private final void m240528C3(boolean fetchHeader) {
        ContextInput contextInput = this.context;
        if (contextInput == null) {
            Intrinsics.m123828w("context");
            contextInput = null;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(new ChatWindowUIQuery(contextInput, null, AbstractC46506w0.INSTANCE.m146519c(new ConversationContextInput(getConversationContextInput().m162104c(), null, null, getConversationContextInput().m162107f(), null, null, null, 118, null)), fetchHeader, 2, null), null), 3, null);
    }

    /* renamed from: K3 */
    private final void m240529K3() {
        String partnerGuid;
        InterfaceC38625d interfaceC38625d;
        C28638r c28638r;
        VacChatConfigFragment.ChannelOrigin channelOrigin;
        VacChatConfigFragment chatConfig = getChatWindowStates().getChatConfig();
        if (chatConfig == null || (channelOrigin = chatConfig.getChannelOrigin()) == null || (partnerGuid = channelOrigin.getPartnerGuid()) == null) {
            partnerGuid = "eb11b92f-bdeb-4f5f-b97e-4cde5b2f9dc3";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("/partners/%s/conversations/", Arrays.copyOf(new Object[]{partnerGuid}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        C28621a c28621a = this.attachmentHandler;
        String str2 = this.authToken;
        String str3 = this.pointOfSale;
        if (str3 == null) {
            Intrinsics.m123828w("pointOfSale");
            str3 = null;
        }
        String str4 = this.pointOfSale;
        if (str4 == null) {
            Intrinsics.m123828w("pointOfSale");
            str4 = null;
        }
        String str5 = str4 + "/vacservice/api/v2" + str + getConversationContextInput().m162106e() + AgentHeaderCreator.AGENT_DIVIDER;
        InterfaceC38625d interfaceC38625d2 = this.fileManager;
        if (interfaceC38625d2 == null) {
            Intrinsics.m123828w("fileManager");
            interfaceC38625d = null;
        } else {
            interfaceC38625d = interfaceC38625d2;
        }
        C28638r c28638r2 = this.uriToFileConvertor;
        if (c28638r2 == null) {
            Intrinsics.m123828w("uriToFileConvertor");
            c28638r = null;
        } else {
            c28638r = c28638r2;
        }
        c28621a.m85230v(str2, str3, str5, interfaceC38625d, c28638r, C4089e1.m18680a(this));
    }

    /* renamed from: M3 */
    public static final Unit m240530M3(C76780d c76780d, VacOutboundMessageElementFileData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c76780d.updater.m85319k(c76780d.getChatWindowStates().m246552j(), it);
        return Unit.f159932a;
    }

    /* renamed from: N3 */
    public static final Unit m240531N3(C76780d c76780d, String umid, String str) {
        Intrinsics.checkNotNullParameter(umid, "umid");
        c76780d.m240564Y3(umid, umid, str);
        return Unit.f159932a;
    }

    /* renamed from: O3 */
    public static final Unit m240532O3(C76780d c76780d, VirtualAgentControlMessageInput message, String umid) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(umid, "umid");
        c76780d.m240533P3(message, umid);
        return Unit.f159932a;
    }

    /* renamed from: P3 */
    private final InterfaceC84046b2 m240533P3(VirtualAgentControlMessageInput message, String umid) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(message, umid, null), 3, null);
    }

    /* renamed from: y3 */
    private final void m240544y3() {
        if (this.isFirstMessageSent) {
            return;
        }
        this.isFirstMessageSent = true;
        if (m240545z3()) {
            String strM240547B3 = m240547B3("yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX");
            C28640t.m85308m(this.updater, getChatWindowStates().m246552j(), strM240547B3, strM240547B3, null, 8, null);
        }
    }

    /* renamed from: z3 */
    private final boolean m240545z3() {
        VirtualAgentControlChatHistoryFragment.Message messagePrevious;
        List<VirtualAgentControlChatHistoryFragment.Message> listM246555m = getChatWindowStates().m246555m();
        ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = listM246555m.listIterator(listM246555m.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                messagePrevious = null;
                break;
            }
            messagePrevious = listIterator.previous();
            if (messagePrevious.getVirtualAgentControlMessageSeparatorFragment() != null) {
                break;
            }
        }
        VirtualAgentControlChatHistoryFragment.Message message = messagePrevious;
        if (message == null) {
            return true;
        }
        VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment = message.getVirtualAgentControlMessageSeparatorFragment();
        String primary = virtualAgentControlMessageSeparatorFragment != null ? virtualAgentControlMessageSeparatorFragment.getPrimary() : null;
        try {
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            return true ^ Intrinsics.m123810e(Instant.parse(primary).atZone(zoneIdSystemDefault).toLocalDate(), LocalDate.now(zoneIdSystemDefault));
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: A3 */
    public final List<VirtualAgentControlChatHistoryFragment.Message> m240546A3(List<ActiveConversationQuery.Message> data) {
        if (data == null) {
            return C41063f.m123527n();
        }
        List<ActiveConversationQuery.Message> list = data;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ActiveConversationQuery.Message message : list) {
            arrayList.add(new VirtualAgentControlChatHistoryFragment.Message(message.get__typename(), message.getVirtualAgentControlMessageSeparatorFragment(), message.getVirtualAgentControlInboundMessageGroupFragment(), message.getVirtualAgentControlOutboundMessageElementGroupFragment(), message.getVirtualAgentControlMessageLoaderFragment()));
        }
        return arrayList;
    }

    /* renamed from: B3 */
    public final String m240547B3(String format) {
        String str = ZonedDateTime.now(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(format));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: C1 */
    public void mo218986C1(@NotNull String id4, @NotNull AttachmentData attachmentData, @NotNull InterfaceC35731n tracker) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(attachmentData, "attachmentData");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        m240529K3();
        this.attachmentHandler.m85214f(id4, attachmentData, tracker);
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC84046b2 m240548D3() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    /* renamed from: E3 */
    public final void m240549E3() {
        if (this.activeConversationPresent) {
            return;
        }
        m240548D3();
    }

    @NotNull
    /* renamed from: F3 */
    public final AbstractC46506w0<AuthenticationConfigInput> m240550F3() {
        return this.authenticationConfig;
    }

    /* renamed from: G3 */
    public final void m240551G3(@NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(onSuccess, null), 3, null);
    }

    @NotNull
    /* renamed from: H3 */
    public final AbstractC46506w0<ClientContextInput> m240552H3() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String id4 = ZoneId.systemDefault().getId();
        Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
        return companion.m146519c(new ClientContextInput(id4));
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: I0 */
    public void mo114994I0(@NotNull VirtualAgentControlMessageInput messageInput) {
        VacOutboundMessageElementTextData vacOutboundMessageElementTextData;
        Intrinsics.checkNotNullParameter(messageInput, "messageInput");
        if (Intrinsics.m123810e(messageInput.m158927j().m146515a(), "_DEBUG_")) {
            getChatWindowStates().m246542O(true);
            return;
        }
        String umid = messageInput.getUmid();
        if (umid.length() == 0) {
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            umid = uuidRandomUUID.toString();
            Intrinsics.checkNotNullExpressionValue(umid, "toString(...)");
        }
        String str = umid;
        String strM146515a = messageInput.m158927j().m146515a();
        if (strM146515a != null) {
            C78532p0 c78532p0 = C78532p0.f321752a;
            vacOutboundMessageElementTextData = new VacOutboundMessageElementTextData(strM146515a, str, null, c78532p0.m246597v(), c78532p0.m246587l(), null, 32, null);
        } else {
            vacOutboundMessageElementTextData = null;
        }
        m240544y3();
        if (vacOutboundMessageElementTextData != null) {
            this.updater.m85316h(getChatWindowStates().m246552j(), vacOutboundMessageElementTextData);
        }
        m240533P3(new VirtualAgentControlMessageInput(null, null, null, null, null, null, null, messageInput.m158927j(), str, 127, null), str);
    }

    @NotNull
    /* renamed from: I3 */
    public final InterfaceC5625s0<Boolean> m240553I3() {
        return this.fetchActiveConversationSuccess;
    }

    @NotNull
    /* renamed from: J3, reason: from getter */
    public String getSessionID() {
        return this.sessionID;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: K0, reason: from getter */
    public C78511f getChatFooterStates() {
        return this.chatFooterStates;
    }

    /* renamed from: L3 */
    public final void m240555L3(@NotNull InterfaceC59117a commonVMComponent, @NotNull ContextInput context, @NotNull InterfaceC74589u telemetry, @NotNull InterfaceC35731n trackingProvider, @NotNull InterfaceC38625d fileManager, @NotNull C28638r uriToFileConvertor, @NotNull String pointOfSale, boolean fetchHeader) {
        IdentityInput identityInputM146515a;
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(uriToFileConvertor, "uriToFileConvertor");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        if (this.viewModelInitialized) {
            return;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        m240560U3(uuidRandomUUID.toString());
        this.vacExperienceApiProxy = C31093a.INSTANCE.m92734a().m92733b(commonVMComponent).m92732a();
        C81041b c81041b = C81041b.f334779a;
        c81041b.m256329c(getSessionID(), telemetry);
        this.context = context;
        m240561V3(telemetry);
        m240562W3(trackingProvider);
        this.fileManager = fileManager;
        this.uriToFileConvertor = uriToFileConvertor;
        this.pointOfSale = pointOfSale;
        this.viewModelInitialized = true;
        getChatWindowStates().m246534G(true);
        m240528C3(fetchHeader);
        fileManager.mo115498e();
        AbstractC46506w0<IdentityInput> abstractC46506w0M158964h = context.m158964h();
        m240558S3((abstractC46506w0M158964h == null || (identityInputM146515a = abstractC46506w0M158964h.m146515a()) == null) ? null : identityInputM146515a.getDuaid());
        m240559T3(Long.valueOf(System.currentTimeMillis()));
        c81041b.m256332g(getConversationContextInput().m162106e().m146515a(), getConversationContextInput().m162108g().m146515a(), getConversationContextInput().m162107f().m146515a());
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: Q2 */
    public void mo219001Q2(VacChatConfigFragment.NotificationConfig notificationConfig, @NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
    }

    /* renamed from: Q3 */
    public final void m240556Q3(boolean z14) {
        this.activeConversationPresent = z14;
    }

    /* renamed from: R3 */
    public final void m240557R3(@NotNull AbstractC46506w0<AuthenticationConfigInput> abstractC46506w0) {
        Intrinsics.checkNotNullParameter(abstractC46506w0, "<set-?>");
        this.authenticationConfig = abstractC46506w0;
    }

    /* renamed from: S3 */
    public void m240558S3(String str) {
        this.duaId = str;
    }

    /* renamed from: T3 */
    public void m240559T3(Long l14) {
        this.initializedTime = l14;
    }

    /* renamed from: U3 */
    public void m240560U3(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionID = str;
    }

    /* renamed from: V3 */
    public final void m240561V3(@NotNull InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<set-?>");
        this.telemetry = interfaceC74589u;
    }

    /* renamed from: W3 */
    public void m240562W3(@NotNull InterfaceC35731n interfaceC35731n) {
        Intrinsics.checkNotNullParameter(interfaceC35731n, "<set-?>");
        this.trackingProvider = interfaceC35731n;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: X2 */
    public void mo219003X2(@NotNull ActionSourceData actionSourceData) {
        Intrinsics.checkNotNullParameter(actionSourceData, "actionSourceData");
        this.actionHandler.m192452e(actionSourceData, getChatWindowStates());
    }

    /* renamed from: X3 */
    public final void m240563X3(boolean z14) {
        this.vacConfigPresent = z14;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: Y1 */
    public void mo219005Y1(@NotNull Context appContext, @NotNull String conversationType, VacMenuItemAction action) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
    }

    /* renamed from: Y3 */
    public final void m240564Y3(String messageID, String umid, String status) {
        int iNextIndex;
        VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata;
        int iNextIndex2;
        String name;
        String mediaType;
        String mediaUrl;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message;
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment;
        List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> listM225797a;
        VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList attachmentList;
        VirtualAgentControlFileItemFragment virtualAgentControlFileItemFragment;
        String primary;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a2;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message2;
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a3;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message3;
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment2;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a4;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message4;
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment2;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata2;
        String str = (messageID == null || messageID.length() == 0) ? umid == null ? "" : umid : messageID;
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM246552j = getChatWindowStates().m246552j();
        ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = snapshotStateListM246552j.listIterator(snapshotStateListM246552j.size());
        while (true) {
            iNextIndex = -1;
            attachmentMetadata = null;
            primary = null;
            primary = null;
            primary = null;
            primary = null;
            attachmentMetadata = null;
            attachmentMetadata = null;
            attachmentMetadata = null;
            attachmentMetadata = null;
            attachmentMetadata = null;
            attachmentMetadata = null;
            if (!listIterator.hasPrevious()) {
                iNextIndex2 = -1;
                break;
            }
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = listIterator.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
            if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment == null || (listM226031a4 = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message4 = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a4, 0)) == null || (virtualAgentControlOutboundTextMessageElementFragment2 = message4.getVirtualAgentControlOutboundTextMessageElementFragment()) == null || (metadata2 = virtualAgentControlOutboundTextMessageElementFragment2.getMetadata()) == null) ? null : metadata2.getMessageId(), umid)) {
                iNextIndex2 = listIterator.nextIndex();
                break;
            }
        }
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM246552j2 = getChatWindowStates().m246552j();
        ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator2 = snapshotStateListM246552j2.listIterator(snapshotStateListM246552j2.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            }
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment2 = listIterator2.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
            if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment2 == null || (listM226031a3 = virtualAgentControlOutboundMessageElementGroupFragment2.m226031a()) == null || (message3 = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a3, 0)) == null || (virtualAgentControlOutboundFileMessageElementFragment2 = message3.getVirtualAgentControlOutboundFileMessageElementFragment()) == null || (metadata = virtualAgentControlOutboundFileMessageElementFragment2.getMetadata()) == null) ? null : metadata.getMessageId(), umid)) {
                iNextIndex = listIterator2.nextIndex();
                break;
            }
        }
        if (iNextIndex2 >= 0 || iNextIndex >= 0) {
            if (iNextIndex2 >= 0) {
                C28644x c28644x = this.convertor;
                VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment3 = getChatWindowStates().m246552j().get(iNextIndex2).getVirtualAgentControlOutboundMessageElementGroupFragment();
                if (virtualAgentControlOutboundMessageElementGroupFragment3 != null && (listM226031a2 = virtualAgentControlOutboundMessageElementGroupFragment3.m226031a()) != null && (message2 = listM226031a2.get(0)) != null && (virtualAgentControlOutboundTextMessageElementFragment = message2.getVirtualAgentControlOutboundTextMessageElementFragment()) != null) {
                    primary = virtualAgentControlOutboundTextMessageElementFragment.getPrimary();
                }
                getChatWindowStates().m246552j().set(iNextIndex2, c28644x.m85343c(new VacOutboundMessageElementTextData(primary == null ? "" : primary, str, null, status, C78532p0.f321752a.m246587l(), null, 32, null)));
                return;
            }
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment4 = getChatWindowStates().m246552j().get(iNextIndex).getVirtualAgentControlOutboundMessageElementGroupFragment();
            if (virtualAgentControlOutboundMessageElementGroupFragment4 != null && (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment4.m226031a()) != null && (message = listM226031a.get(0)) != null && (virtualAgentControlOutboundFileMessageElementFragment = message.getVirtualAgentControlOutboundFileMessageElementFragment()) != null && (listM225797a = virtualAgentControlOutboundFileMessageElementFragment.m225797a()) != null && (attachmentList = (VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList) CollectionsKt.m123304G0(listM225797a)) != null && (virtualAgentControlFileItemFragment = attachmentList.getVirtualAgentControlFileItemFragment()) != null) {
                attachmentMetadata = virtualAgentControlFileItemFragment.getAttachmentMetadata();
            }
            C28644x c28644x2 = this.convertor;
            String str2 = umid == null ? "" : umid;
            if (attachmentMetadata == null || (name = attachmentMetadata.getName()) == null) {
                name = "";
            }
            String str3 = (attachmentMetadata == null || (mediaUrl = attachmentMetadata.getMediaUrl()) == null) ? "" : mediaUrl;
            String str4 = (attachmentMetadata == null || (mediaType = attachmentMetadata.getMediaType()) == null) ? "" : mediaType;
            C78532p0 c78532p0 = C78532p0.f321752a;
            getChatWindowStates().m246552j().set(iNextIndex, c28644x2.m85342b(new VacOutboundMessageElementFileData(name, str3, str4, str2, null, status, c78532p0.m246587l(), c78532p0.m246586k(), null, 256, null)));
        }
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: a1 */
    public UploadStatusObserver mo219008a1(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        m240529K3();
        return this.attachmentHandler.m85220l(id4);
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: d */
    public DownloadStatusObserver mo219011d(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        m240529K3();
        return this.attachmentHandler.m85216h(id4);
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: d0, reason: from getter */
    public C78508d0 getChatParticipantStates() {
        return this.chatParticipantStates;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: e, reason: from getter */
    public ConversationContextInput getConversationContextInput() {
        return this.conversationContextInput;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: e2, reason: from getter */
    public C78533q getChatWindowUIQueryStates() {
        return this.chatWindowUIQueryStates;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    public InterfaceC35731n getTrackingProvider() {
        InterfaceC35731n interfaceC35731n = this.trackingProvider;
        if (interfaceC35731n != null) {
            return interfaceC35731n;
        }
        Intrinsics.m123828w("trackingProvider");
        return null;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: h */
    public AbstractC46506w0<String> mo219020h() {
        return this.buildVersion;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: i1, reason: from getter */
    public C78531p getChatWindowStates() {
        return this.chatWindowStates;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: n1, reason: from getter */
    public ConversationConfigs getConversationConfigs() {
        return this.conversationConfigs;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: r2 */
    public void mo219033r2(@NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        getChatWindowStates().m246543P(new ClearAllIndicatorEvent(null, null, 3, null));
        getChatFooterStates().m246477b(true);
        if (this.vacConfigPresent) {
            return;
        }
        m240551G3(onSuccess);
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: s2, reason: from getter */
    public String getDuaId() {
        return this.duaId;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: u1 */
    public void mo219038u1(@NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> conversationHistoryAttributes) {
        Intrinsics.checkNotNullParameter(conversationHistoryAttributes, "conversationHistoryAttributes");
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: v0, reason: from getter */
    public C78515h getChatHeaderState() {
        return this.chatHeaderState;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: w0 */
    public void mo219040w0(@NotNull List<? extends Uri> fileList, String id4, @NotNull InterfaceC35731n tracker) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        m240529K3();
        m240544y3();
        this.attachmentHandler.m85231w(fileList, new Function1() { // from class: ux2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76780d.m240530M3(this.f311456d, (VacOutboundMessageElementFileData) obj);
            }
        }, new Function2() { // from class: ux2.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C76780d.m240531N3(this.f311457d, (String) obj, (String) obj2);
            }
        }, new Function2() { // from class: ux2.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C76780d.m240532O3(this.f311458d, (VirtualAgentControlMessageInput) obj, (String) obj2);
            }
        }, id4, tracker);
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: F2 */
    public void mo218990F2() {
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: g0 */
    public void mo219018g0() {
    }
}

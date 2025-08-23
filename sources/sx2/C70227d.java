package sx2;

import android.content.Context;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatusObserver;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import fz2.C28621a;
import fz2.C28627g;
import fz2.C28633m;
import fz2.C28638r;
import fz2.C28643w;
import fz2.VacOutboundMessageElementFileData;
import fz2.VacOutboundMessageElementTextData;
import gy2.C31093a;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import ix2.InterfaceC35731n;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import jx2.C38415c;
import jx2.C38417e;
import k22.AttachmentData;
import k22.DownloadStatusObserver;
import k22.InterfaceC38625d;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41069l;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ClientContextInput;
import md0.ContextInput;
import md0.ConversationContextInput;
import md0.GraphQLPairInput;
import md0.VirtualAgentControlAttributeInput;
import md0.VirtualAgentControlConversationEventInput;
import md0.VirtualAgentControlMessageInput;
import md0.f50;
import md0.im2;
import md0.m25;
import md0.m35;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p618te.AblyConfigFragment;
import p618te.VacChatConfigFragment;
import p618te.VacMenuItemAction;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p618te.WebSocketConfigFragment;
import p699wb.ChatWindowUIQuery;
import p699wb.CreateConversationMutation;
import p699wb.SendConversationEventMutation;
import p699wb.SendMessageMutation;
import p699wb.VacChatHistoryQuery;
import p699wb.VacConfigQuery;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import p699wb.VirtualAgentControlCoachmarkQuery;
import px2.InterfaceC61538a;
import py2.C61681d;
import py2.InterfaceC61682e;
import py2.InterfaceC61684g;
import re.VirtualAgentControlChatHistoryFragment;
import si2.C68779c;
import sx2.C70227d;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vx2.AbstractC78518i0;
import vx2.AbstractC78544y;
import vx2.ActionSourceData;
import vx2.C78508d0;
import vx2.C78511f;
import vx2.C78515h;
import vx2.C78531p;
import vx2.C78532p0;
import vx2.C78533q;
import vx2.ChatOptions;
import vx2.ClearAllIndicatorEvent;
import vx2.ConversationConfigs;
import vx2.EnumC78540u;
import vx2.InterfaceC78517i;
import vx2.ParticipantData;
import vx2.TypingIndicatorEvent;
import vx2.WebSocketConfigs;
import w12.EnumC78671a;
import wx2.C81041b;
import wx2.EnumC81040a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ChatViewModel.kt */
@Metadata(m122959d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u00020\u001f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\u001bJ\u0019\u0010)\u001a\u0004\u0018\u00010\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010&J\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u001bJ\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u001bJ\u001f\u00100\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0002¢\u0006\u0004\b2\u0010\u001bJ\u000f\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u0010\u001bJ\u0017\u00106\u001a\u00020\u001f2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J-\u0010;\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u00010\u00122\b\u00109\u001a\u0004\u0018\u00010\u00122\b\u0010:\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0014H\u0002¢\u0006\u0004\b=\u0010>J\u001d\u0010B\u001a\u00020\u00142\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000eH\u0002¢\u0006\u0004\bD\u0010\u001bJM\u0010T\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u001d\u0010V\u001a\u00020\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001dH\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u000eH\u0016¢\u0006\u0004\bX\u0010\u001bJ\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\bY\u0010\u0010J'\u0010^\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020KH\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020`2\u0006\u0010Z\u001a\u00020\u0012H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ/\u0010i\u001a\u00020\u000e2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020g0?2\b\u0010Z\u001a\u0004\u0018\u00010\u00122\u0006\u0010]\u001a\u00020KH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020k2\u0006\u0010Z\u001a\u00020\u0012H\u0016¢\u0006\u0004\bl\u0010mJ)\u0010s\u001a\u00020\u000e2\u0006\u0010o\u001a\u00020n2\u0006\u0010p\u001a\u00020\u00122\b\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\bs\u0010tJ)\u0010w\u001a\u00020\u000e2\b\u0010v\u001a\u0004\u0018\u00010u2\u0006\u0010o\u001a\u00020n2\u0006\u0010p\u001a\u00020\u0012H\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u000e2\u0006\u00105\u001a\u00020yH\u0016¢\u0006\u0004\bz\u0010{J\"\u0010\u007f\u001a\u00020\u000e2\b\u0010}\u001a\u0004\u0018\u00010|2\u0006\u0010~\u001a\u00020nH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0005\b\u0081\u0001\u0010&J\u0011\u0010\u0082\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0005\b\u0082\u0001\u0010\u001bJ\u0011\u0010\u0083\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0083\u0001\u0010\u001bJ\u0011\u0010\u0084\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u001bJ*\u0010\u0087\u0001\u001a\u00020\u000e2\u0016\u0010\u0086\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010?0\u0011H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u0011H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u000eH\u0014¢\u0006\u0005\b\u008c\u0001\u0010\u001bR\u001d\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\ba\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\t\u001a\u00020\b8\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u009f\u0001\u001a\u00030\u0098\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¯\u0001\u001a\u00030¨\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010·\u0001\u001a\u00030°\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¿\u0001\u001a\u00030¸\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R)\u0010Æ\u0001\u001a\u00020K8\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R*\u0010Í\u0001\u001a\u00030Ç\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\b\u0090\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R)\u0010Ô\u0001\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R+\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010Ï\u0001\u001a\u0006\bÖ\u0001\u0010Ñ\u0001\"\u0006\b×\u0001\u0010Ó\u0001R0\u0010Û\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010Ù\u0001\u001a\u0006\b¡\u0001\u0010\u008b\u0001\"\u0006\bÚ\u0001\u0010\u0088\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001e\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R#\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140ã\u00018\u0006¢\u0006\u0010\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0019\u0010é\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ý\u0001R\u0018\u0010M\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bê\u0001\u0010Ï\u0001R\u001a\u0010î\u0001\u001a\u00030ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u001a\u0010ò\u0001\u001a\u00030ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0018\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u0018\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R*\u0010\u0080\u0002\u001a\u00030ù\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R\u0018\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0019\u0010\u0084\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010Ý\u0001R\u001a\u0010\u0088\u0002\u001a\u00030\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001a\u0010\u008c\u0002\u001a\u00030\u0089\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0019\u0010\u008e\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010Ý\u0001R*\u0010\u0096\u0002\u001a\u00030\u008f\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002\"\u0006\b\u0094\u0002\u0010\u0095\u0002R\u001a\u0010\u009a\u0002\u001a\u00030\u0097\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001a\u0010\u009d\u0002\u001a\u00030\u009b\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u009c\u0002R'\u0010 \u0002\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u008b\u0002\u0010Ý\u0001\u001a\u0005\b\u009e\u0002\u0010>\"\u0005\b\u009f\u0002\u0010\u0019R\u001a\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010¦\u0002\u001a\u0005\u0018\u00010£\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R\u0019\u0010¨\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010Ý\u0001R\u0019\u0010ª\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010Ý\u0001R\u001e\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0002\u0010á\u0001R&\u0010¯\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140ã\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010å\u0001\u001a\u0006\b®\u0002\u0010ç\u0001R\u001e\u0010±\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0002\u0010á\u0001R&\u0010´\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140ã\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b²\u0002\u0010å\u0001\u001a\u0006\b³\u0002\u0010ç\u0001R\u0019\u0010¶\u0002\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0002\u0010Ý\u0001¨\u0006·\u0002"}, m122960d2 = {"Lsx2/d;", "Landroidx/lifecycle/d1;", "Lvx2/i;", "Lpy2/e;", "Lpx2/a;", "cds", "Lvx2/j;", "chatOptions", "Lsi2/c;", "networkStateMonitor", "<init>", "(Lpx2/a;Lvx2/j;Lsi2/c;)V", "Lmd0/u25;", "messageInput", "", "r4", "(Lmd0/u25;)V", "Lma/w0;", "", "payload", "", "y4", "(Lma/w0;)Z", "fetchHeader", "b4", "(Z)V", "W3", "()V", "s4", "Lkotlin/Function0;", "onSuccess", "Lxv3/b2;", "g4", "(Lkotlin/jvm/functions/Function0;)Lxv3/b2;", "Z3", "(Lmd0/u25;)Lxv3/b2;", "K4", "d4", "()Lxv3/b2;", "l4", "dateValue", "j4", "(Ljava/lang/String;)Ljava/lang/String;", "e4", "N4", "C4", GrowthMobileProviderImpl.MESSAGE, "umid", "E4", "(Lmd0/u25;Ljava/lang/String;)Lxv3/b2;", "M4", "Y3", "Lmd0/i15;", "event", "D4", "(Lmd0/i15;)Lxv3/b2;", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "messageId", "status", "n3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "X3", "()Z", "", "Lmd0/y05;", "list", "z4", "(Ljava/util/List;)Z", "c4", "Loz2/a;", "commonVMComponent", "Ltz2/u;", "telemetry", "Lmd0/u40;", "contextInput", "Lix2/n;", "tracking", "pointOfSale", "Lk22/d;", "fileManager", "Lfz2/r;", "uriToFileConvertor", "Ltz2/o;", "experimentProvider", "t4", "(Loz2/a;Ltz2/u;Lmd0/u40;Lix2/n;Ljava/lang/String;Lk22/d;Lfz2/r;Ltz2/o;)V", "r2", "(Lkotlin/jvm/functions/Function0;)V", "B4", "I0", "id", "Lk22/a;", "attachmentData", "tracker", "C1", "(Ljava/lang/String;Lk22/a;Lix2/n;)V", "Lk22/c;", "d", "(Ljava/lang/String;)Lk22/c;", "Lvx2/a;", "actionSourceData", "X2", "(Lvx2/a;)V", "Landroid/net/Uri;", "fileList", "w0", "(Ljava/util/List;Ljava/lang/String;Lix2/n;)V", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "a1", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "Landroid/content/Context;", "appContext", "conversationType", "Lte/x3;", "action", "Y1", "(Landroid/content/Context;Ljava/lang/String;Lte/x3;)V", "Lte/y1$c;", "notificationConfig", "Q2", "(Lte/y1$c;Landroid/content/Context;Ljava/lang/String;)V", "Lvx2/i0;", "A4", "(Lvx2/i0;)V", "Lpy2/g;", "router", "context", "p", "(Lpy2/g;Landroid/content/Context;)V", "q4", "p4", "g0", "F2", "Lmd0/df1;", "conversationHistoryAttributes", "u1", "(Lma/w0;)V", "Lmd0/x00;", "i4", "()Lma/w0;", "onCleared", "Lpx2/a;", "f4", "()Lpx2/a;", "e", "Lvx2/j;", "h4", "()Lvx2/j;", PhoneLaunchActivity.TAG, "Lsi2/c;", "getNetworkStateMonitor", "()Lsi2/c;", "Lvx2/p;", "g", "Lvx2/p;", "i1", "()Lvx2/p;", "setChatWindowStates", "(Lvx2/p;)V", "chatWindowStates", "Lvx2/f;", "h", "Lvx2/f;", "K0", "()Lvx2/f;", "setChatFooterStates", "(Lvx2/f;)V", "chatFooterStates", "Lvx2/h;", "i", "Lvx2/h;", "v0", "()Lvx2/h;", "setChatHeaderState", "(Lvx2/h;)V", "chatHeaderState", "Lvx2/q;", "j", "Lvx2/q;", "e2", "()Lvx2/q;", "setChatWindowUIQueryStates", "(Lvx2/q;)V", "chatWindowUIQueryStates", "Lvx2/d0;", "k", "Lvx2/d0;", "d0", "()Lvx2/d0;", "setChatParticipantStates", "(Lvx2/d0;)V", "chatParticipantStates", "l", "Lix2/n;", "getTrackingProvider", "()Lix2/n;", "J4", "(Lix2/n;)V", "trackingProvider", "Lmd0/x40;", "m", "Lmd0/x40;", "()Lmd0/x40;", "G4", "(Lmd0/x40;)V", "conversationContextInput", "n", "Ljava/lang/String;", "m4", "()Ljava/lang/String;", "I4", "(Ljava/lang/String;)V", "sessionID", "o", "s2", "H4", "duaId", "Lma/w0;", "F4", "buildVersion", "q", "Z", "chatConfigPresent", "Law3/e0;", "r", "Law3/e0;", "_isFirstMessageSent", "Law3/s0;", "s", "Law3/s0;", "isFirstMessageSent", "()Law3/s0;", "t", "webSocketCredsPresent", "u", "Lpy2/d;", Defaults.ABLY_VERSION_PARAM, "Lpy2/d;", "actionHandler", "Lfz2/a;", "w", "Lfz2/a;", "attachmentHandler", "x", "Lk22/d;", "y", "Lfz2/r;", "z", "Ltz2/o;", "Lgy2/a;", "A", "Lgy2/a;", "n4", "()Lgy2/a;", "L4", "(Lgy2/a;)V", "vacExperienceApiProxy", "B", "Lmd0/u40;", "C", "convoCreated", "", "D", "I", "reauthCount", "", "E", "J", "reauthTime", "F", "isReAuthenticationEnabled", "Lvx2/s;", "G", "Lvx2/s;", "n1", "()Lvx2/s;", "setConversationConfigs", "(Lvx2/s;)V", "conversationConfigs", "Lfz2/w;", "H", "Lfz2/w;", "viewModelUtility", "Lfz2/g;", "Lfz2/g;", "chatEventUtils", "o4", "setViewModelInitialized$virtual_agent_productionRelease", "viewModelInitialized", "K", "Lte/y1$c;", "Ljava/util/Timer;", "L", "Ljava/util/Timer;", "heartbeatTimer", "M", "isPaginationEnabled", "N", "isPaginationHistoryLoading", "O", "mutableIsCreateConversationSuccess", "P", "k4", "fetchCreateConversationSuccess", "Q", "mutableIsActiveConversationSuccess", "R", "x4", "isActiveConversationSuccess", "S", "playNotificationSoundOnLaunch", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sx2.d */
/* loaded from: classes2.dex */
public class C70227d extends AbstractC4086d1 implements InterfaceC78517i, InterfaceC61682e {

    /* renamed from: A, reason: from kotlin metadata */
    public C31093a vacExperienceApiProxy;

    /* renamed from: B, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean convoCreated;

    /* renamed from: D, reason: from kotlin metadata */
    public int reauthCount;

    /* renamed from: E, reason: from kotlin metadata */
    public long reauthTime;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isReAuthenticationEnabled;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public ConversationConfigs conversationConfigs;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public C28643w viewModelUtility;

    /* renamed from: I, reason: from kotlin metadata */
    public C28627g chatEventUtils;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean viewModelInitialized;

    /* renamed from: K, reason: from kotlin metadata */
    public VacChatConfigFragment.NotificationConfig notificationConfig;

    /* renamed from: L, reason: from kotlin metadata */
    public Timer heartbeatTimer;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean isPaginationEnabled;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean isPaginationHistoryLoading;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableIsCreateConversationSuccess;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> fetchCreateConversationSuccess;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableIsActiveConversationSuccess;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isActiveConversationSuccess;

    /* renamed from: S, reason: from kotlin metadata */
    public boolean playNotificationSoundOnLaunch;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61538a cds;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ChatOptions chatOptions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C68779c networkStateMonitor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C78531p chatWindowStates;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public C78511f chatFooterStates;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public C78515h chatHeaderState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public C78533q chatWindowUIQueryStates;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public C78508d0 chatParticipantStates;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC35731n trackingProvider;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public ConversationContextInput conversationContextInput;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String sessionID;

    /* renamed from: o, reason: from kotlin metadata */
    public String duaId;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public AbstractC46506w0<String> buildVersion;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean chatConfigPresent;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isFirstMessageSent;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isFirstMessageSent;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean webSocketCredsPresent;

    /* renamed from: u, reason: from kotlin metadata */
    public String pointOfSale;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public C61681d actionHandler;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public C28621a attachmentHandler;

    /* renamed from: x, reason: from kotlin metadata */
    public InterfaceC38625d fileManager;

    /* renamed from: y, reason: from kotlin metadata */
    public C28638r uriToFileConvertor;

    /* renamed from: z, reason: from kotlin metadata */
    public AbstractC74583o experimentProvider;

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$1", m123675f = "ChatViewModel.kt", m123676l = {175}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281203d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$a$a, reason: collision with other inner class name */
        public static final class C90142a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281205d;

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sx2.d$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90143a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f281206a;

                static {
                    int[] iArr = new int[VacWebsocketType.values().length];
                    try {
                        iArr[VacWebsocketType.VAC_CHANNEL_ATTACHED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_CHANNEL_FAILED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f281206a = iArr;
                }
            }

            public C90142a(C70227d c70227d) {
                this.f281205d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends VacWebsocketType, String> pair, Continuation<? super Unit> continuation) {
                int i14 = C90143a.f281206a[pair.m122970e().ordinal()];
                if (i14 == 1) {
                    if (this.f281205d.getChatWindowStates().m246561s().getValue().booleanValue()) {
                        this.f281205d.getChatWindowStates().m246546S(false);
                    }
                    if (this.f281205d.convoCreated) {
                        this.f281205d.getChatFooterStates().m246477b(true);
                    } else {
                        C81041b.f334779a.m256331f(EnumC81040a.f334775g, "WebSocketConnection", C41076s.m123584f(TuplesKt.m122991a("payload", "Web Socket Connection Established")));
                        C70227d.m218968a4(this.f281205d, null, 1, null);
                    }
                } else if (i14 == 2) {
                    this.f281205d.getChatWindowStates().m246546S(true);
                    this.f281205d.getChatFooterStates().m246477b(false);
                } else if (i14 == 3) {
                    System.out.println((Object) "vac: from channel");
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281203d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Pair<VacWebsocketType, String>> interfaceC5605i0Mo192172a = C70227d.this.getCds().mo192172a();
                C90142a c90142a = new C90142a(C70227d.this);
                this.f281203d = 1;
                if (interfaceC5605i0Mo192172a.collect(c90142a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$2", m123675f = "ChatViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281207d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281209d;

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sx2.d$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90144a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f281210a;

                static {
                    int[] iArr = new int[VacWebsocketType.values().length];
                    try {
                        iArr[VacWebsocketType.VAC_CONNECTION_CONNECTED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_CONNECTION_DISCONNECTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_CONNECTION_FAILED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_WEBSOCKET_LIB_WS_REFETCH_TOKEN.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_WEBSOCKET_LIB_WS_TOKEN_ERROR.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    f281210a = iArr;
                }
            }

            public a(C70227d c70227d) {
                this.f281209d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends VacWebsocketType, String> pair, Continuation<? super Unit> continuation) {
                switch (C90144a.f281210a[pair.m122970e().ordinal()]) {
                    case 1:
                        C38417e.m114918b(C38417e.f148333a, C38415c.h.f148331c, false, null, 6, null);
                        this.f281209d.reauthTime = System.currentTimeMillis();
                        this.f281209d.getChatWindowStates().m246545R(false);
                        if (this.f281209d.convoCreated) {
                            this.f281209d.getChatFooterStates().m246477b(true);
                            if (this.f281209d.heartbeatTimer == null) {
                                this.f281209d.m218999M4();
                                break;
                            }
                        }
                        break;
                    case 2:
                        this.f281209d.getChatWindowStates().m246545R(true);
                        this.f281209d.getChatFooterStates().m246477b(false);
                        this.f281209d.getCds().mo192179g2(new ClearAllIndicatorEvent(null, null, 3, null));
                        this.f281209d.m219006Y3();
                        break;
                    case 3:
                        this.f281209d.getChatWindowStates().m246546S(true);
                        this.f281209d.getChatFooterStates().m246477b(false);
                        this.f281209d.m219006Y3();
                        break;
                    case 4:
                        if (!this.f281209d.isReAuthenticationEnabled) {
                            this.f281209d.getCds().mo192180h0("");
                            this.f281209d.getChatWindowStates().m246546S(true);
                            break;
                        } else {
                            this.f281209d.m219010c4();
                            break;
                        }
                    case 5:
                    case 6:
                        C81041b.f334779a.m256330d(EnumC81040a.f334775g, "VacWebsocketLibraryError", pair.m122970e().toString(), C41076s.m123584f(TuplesKt.m122991a("payload", pair.m122971f())));
                        break;
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281207d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Pair<VacWebsocketType, String>> interfaceC5605i0Mo192173b = C70227d.this.getCds().mo192173b();
                a aVar = new a(C70227d.this);
                this.f281207d = 1;
                if (interfaceC5605i0Mo192173b.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$3", m123675f = "ChatViewModel.kt", m123676l = {264}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281211d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281213d;

            public a(C70227d c70227d) {
                this.f281213d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC78544y abstractC78544y, Continuation<? super Unit> continuation) {
                this.f281213d.getChatWindowStates().m246543P(this.f281213d.getCds().mo192175e1().getValue());
                return Unit.f159932a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281211d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<AbstractC78544y> interfaceC5597e0Mo192175e1 = C70227d.this.getCds().mo192175e1();
                a aVar = new a(C70227d.this);
                this.f281211d = 1;
                if (interfaceC5597e0Mo192175e1.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$4", m123675f = "ChatViewModel.kt", m123676l = {270}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281214d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281216d;

            public a(C70227d c70227d) {
                this.f281216d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                C28627g c28627g = this.f281216d.chatEventUtils;
                if (c28627g == null) {
                    Intrinsics.m123828w("chatEventUtils");
                    c28627g = null;
                }
                c28627g.m85253f();
                return Unit.f159932a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281214d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Object> interfaceC5595d0Mo192195y = C70227d.this.getCds().mo192195y();
                a aVar = new a(C70227d.this);
                this.f281214d = 1;
                if (interfaceC5595d0Mo192195y.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$5", m123675f = "ChatViewModel.kt", m123676l = {275}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281217d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281219d;

            public a(C70227d c70227d) {
                this.f281219d = c70227d;
            }

            /* renamed from: a */
            public final Object m219047a(boolean z14, Continuation<? super Unit> continuation) {
                this.f281219d.getCds().mo192165L1(z14);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m219047a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281217d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> interfaceC5625s0M246556n = C70227d.this.getChatWindowStates().m246556n();
                a aVar = new a(C70227d.this);
                this.f281217d = 1;
                if (interfaceC5625s0M246556n.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sx2.d$f */
    public /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f281220a;

        static {
            int[] iArr = new int[m25.values().length];
            try {
                iArr[m25.f195457j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f281220a = iArr;
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$cancelHeartbeatTimer$1", m123675f = "ChatViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281221d;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VacChatConfigFragment.ChatCapabilities chatCapabilities;
            VacChatConfigFragment.PresenceConfig presenceConfig;
            C23268a.m68194g();
            if (this.f281221d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            VacChatConfigFragment chatConfig = C70227d.this.getChatWindowStates().getChatConfig();
            C28627g c28627g = null;
            VacChatConfigFragment.PresenceConfig presenceConfig2 = new VacChatConfigFragment.PresenceConfig((chatConfig == null || (chatCapabilities = chatConfig.getChatCapabilities()) == null || (presenceConfig = chatCapabilities.getPresenceConfig()) == null) ? null : presenceConfig.getHeartbeatIntervalInMillis(), m35.f195496h);
            C28627g c28627g2 = C70227d.this.chatEventUtils;
            if (c28627g2 == null) {
                Intrinsics.m123828w("chatEventUtils");
            } else {
                c28627g = c28627g2;
            }
            c28627g.m85252e(presenceConfig2);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$createConversation$1", m123675f = "ChatViewModel.kt", m123676l = {624, 624}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281223d;

        /* renamed from: f */
        public final /* synthetic */ VirtualAgentControlMessageInput f281225f;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sx2.d$h$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281226d;

            /* renamed from: e */
            public final /* synthetic */ VirtualAgentControlMessageInput f281227e;

            public a(C70227d c70227d, VirtualAgentControlMessageInput virtualAgentControlMessageInput) {
                this.f281226d = c70227d;
                this.f281227e = virtualAgentControlMessageInput;
            }

            /* renamed from: c */
            public static final Unit m219049c(C70227d c70227d, VirtualAgentControlConversationEventInput event) {
                Intrinsics.checkNotNullParameter(event, "event");
                c70227d.m218988D4(event);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CreateConversationMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                String participantId;
                VacChatConfigFragment.ChatCapabilities chatCapabilities;
                CreateConversationMutation.OnCreateConversationSuccess onCreateConversationSuccess;
                CreateConversationMutation.OnCreateConversationSuccess onCreateConversationSuccess2;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f281226d.getChatWindowStates().m246546S(true);
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CreateConversationMutation.Data data = (CreateConversationMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    CreateConversationMutation.VirtualAgentControlCreateConversation virtualAgentControlCreateConversation = data.getVirtualAgentControlCreateConversation();
                    CreateConversationMutation.Identifiers identifiers = (virtualAgentControlCreateConversation == null || (onCreateConversationSuccess2 = virtualAgentControlCreateConversation.getOnCreateConversationSuccess()) == null) ? null : onCreateConversationSuccess2.getIdentifiers();
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    ConversationContextInput conversationContextInput = new ConversationContextInput(this.f281226d.getConversationContextInput().m162104c(), null, companion.m146519c(identifiers != null ? identifiers.getConversationId() : null), this.f281226d.getConversationContextInput().m162107f(), companion.m146519c(identifiers != null ? identifiers.getParticipantId() : null), null, null, 98, null);
                    CreateConversationMutation.VirtualAgentControlCreateConversation virtualAgentControlCreateConversation2 = data.getVirtualAgentControlCreateConversation();
                    this.f281226d.getChatWindowStates().m246531D((virtualAgentControlCreateConversation2 == null || (onCreateConversationSuccess = virtualAgentControlCreateConversation2.getOnCreateConversationSuccess()) == null) ? null : onCreateConversationSuccess.getAiAgentMarker());
                    InterfaceC61538a cds = this.f281226d.getCds();
                    VacChatConfigFragment chatConfig = this.f281226d.getChatWindowStates().getChatConfig();
                    cds.mo192174b2(chatConfig != null ? chatConfig.getChatCapabilities() : null);
                    this.f281226d.getConversationConfigs().m246620h(identifiers != null ? identifiers.getConversationId() : null);
                    this.f281226d.m218992G4(conversationContextInput);
                    this.f281226d.convoCreated = true;
                    this.f281226d.getChatFooterStates().m246477b(true);
                    C70227d c70227d = this.f281226d;
                    InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this.f281226d);
                    final C70227d c70227d2 = this.f281226d;
                    c70227d.chatEventUtils = new C28627g(interfaceC84103o0M18680a, new Function1() { // from class: sx2.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C70227d.h.a.m219049c(c70227d2, (VirtualAgentControlConversationEventInput) obj);
                        }
                    });
                    C70227d c70227d3 = this.f281226d;
                    VacChatConfigFragment chatConfig2 = c70227d3.getChatWindowStates().getChatConfig();
                    c70227d3.notificationConfig = (chatConfig2 == null || (chatCapabilities = chatConfig2.getChatCapabilities()) == null) ? null : chatCapabilities.getNotificationConfig();
                    this.f281226d.m218997K4();
                    C81041b.f334779a.m256332g(identifiers != null ? identifiers.getConversationId() : null, identifiers != null ? identifiers.getParticipantId() : null, this.f281226d.getConversationContextInput().m162107f().m146515a());
                    if (identifiers != null && (participantId = identifiers.getParticipantId()) != null) {
                        this.f281226d.getCds().mo192192t(participantId);
                    }
                    this.f281226d.getCds().mo192170V(this.f281226d.getChatFooterStates());
                    this.f281226d.m218999M4();
                    VirtualAgentControlMessageInput virtualAgentControlMessageInput = this.f281227e;
                    if (virtualAgentControlMessageInput != null) {
                        this.f281226d.m219034r4(virtualAgentControlMessageInput);
                    }
                    String strM146515a = conversationContextInput.m162106e().m146515a();
                    if (strM146515a != null) {
                        this.f281226d.getCds().mo192182i2().put(strM146515a, EnumC78540u.f321798d);
                    }
                    this.f281226d.mutableIsCreateConversationSuccess.setValue(Boxing.m123669a(true));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(VirtualAgentControlMessageInput virtualAgentControlMessageInput, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f281225f = virtualAgentControlMessageInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new h(this.f281225f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0116, code lost:
        
            if (((aw3.InterfaceC5625s0) r2).collect(r4, r18) == r1) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 287
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$fetchChatWindowUIQuery$1", m123675f = "ChatViewModel.kt", m123676l = {387, 387}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281228d;

        /* renamed from: f */
        public final /* synthetic */ ChatWindowUIQuery f281230f;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$i$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281231d;

            public a(C70227d c70227d) {
                this.f281231d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ChatWindowUIQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f281231d.getChatWindowUIQueryStates().m246603b(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ChatWindowUIQuery chatWindowUIQuery, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f281230f = chatWindowUIQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new i(this.f281230f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (((aw3.InterfaceC5625s0) r5).collect(r1, r4) == r0) goto L15;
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
                int r1 = r4.f281228d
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
                goto L44
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
                sx2.d r5 = sx2.C70227d.this
                gy2.a r5 = r5.m219029n4()
                wb.f r1 = r4.f281230f
                r4.f281228d = r3
                java.lang.Object r5 = r5.m92729p(r1, r4)
                if (r5 != r0) goto L32
                goto L43
            L32:
                aw3.s0 r5 = (aw3.InterfaceC5625s0) r5
                sx2.d$i$a r1 = new sx2.d$i$a
                sx2.d r3 = sx2.C70227d.this
                r1.<init>(r3)
                r4.f281228d = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$fetchCoachMarkQuery$1", m123675f = "ChatViewModel.kt", m123676l = {761}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281232d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$j$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281234d;

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sx2.d$j$a$a, reason: collision with other inner class name */
            public static final class C90145a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ C70227d f281235d;

                public C90145a(C70227d c70227d) {
                    this.f281235d = c70227d;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC76863d<VirtualAgentControlCoachmarkQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Error) && !(abstractC76863d instanceof AbstractC76863d.Loading)) {
                        if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        String conversationId = this.f281235d.getConversationConfigs().getConversationId();
                        if (conversationId != null) {
                            this.f281235d.getCds().mo192177g(conversationId, ((VirtualAgentControlCoachmarkQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getVirtualAgentControlCoachmark());
                        }
                    }
                    return Unit.f159932a;
                }
            }

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$fetchCoachMarkQuery$1$1$1", m123675f = "ChatViewModel.kt", m123676l = {769, 770}, m123677m = "emit")
            /* renamed from: sx2.d$j$a$b */
            public static final class b extends ContinuationImpl {

                /* renamed from: d */
                public Object f281236d;

                /* renamed from: e */
                public /* synthetic */ Object f281237e;

                /* renamed from: f */
                public final /* synthetic */ a<T> f281238f;

                /* renamed from: g */
                public int f281239g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f281238f = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f281237e = obj;
                    this.f281239g |= Integer.MIN_VALUE;
                    return this.f281238f.emit(null, this);
                }
            }

            public a(C70227d c70227d) {
                this.f281234d = c70227d;
            }

            /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
            
                if (((aw3.InterfaceC5625s0) r9).collect(r8, r0) == r1) goto L28;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(p699wb.VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof sx2.C70227d.j.a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    sx2.d$j$a$b r0 = (sx2.C70227d.j.a.b) r0
                    int r1 = r0.f281239g
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f281239g = r1
                    goto L18
                L13:
                    sx2.d$j$a$b r0 = new sx2.d$j$a$b
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.f281237e
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f281239g
                    r3 = 0
                    r4 = 2
                    r5 = 1
                    if (r2 == 0) goto L3d
                    if (r2 == r5) goto L35
                    if (r2 == r4) goto L31
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L31:
                    kotlin.ResultKt.m122984b(r9)
                    goto L8c
                L35:
                    java.lang.Object r7 = r0.f281236d
                    sx2.d r7 = (sx2.C70227d) r7
                    kotlin.ResultKt.m122984b(r9)
                    goto L7a
                L3d:
                    kotlin.ResultKt.m122984b(r9)
                    if (r8 != 0) goto L92
                    sx2.d r8 = r7.f281234d
                    vx2.s r8 = r8.getConversationConfigs()
                    ma.w0 r8 = r8.m246613a()
                    java.lang.Object r8 = r8.m146515a()
                    md0.km r8 = (md0.AuthenticationConfigInput) r8
                    if (r8 == 0) goto L92
                    sx2.d r7 = r7.f281234d
                    md0.u40 r9 = sx2.C70227d.m218980w3(r7)
                    if (r9 != 0) goto L62
                    java.lang.String r9 = "contextInput"
                    kotlin.jvm.internal.Intrinsics.m123828w(r9)
                    r9 = r3
                L62:
                    md0.x40 r2 = r7.getConversationContextInput()
                    wb.p1 r6 = new wb.p1
                    r6.<init>(r8, r9, r2)
                    gy2.a r8 = r7.m219029n4()
                    r0.f281236d = r7
                    r0.f281239g = r5
                    java.lang.Object r9 = r8.m92727n(r6, r0)
                    if (r9 != r1) goto L7a
                    goto L8b
                L7a:
                    aw3.s0 r9 = (aw3.InterfaceC5625s0) r9
                    sx2.d$j$a$a r8 = new sx2.d$j$a$a
                    r8.<init>(r7)
                    r0.f281236d = r3
                    r0.f281239g = r4
                    java.lang.Object r7 = r9.collect(r8, r0)
                    if (r7 != r1) goto L8c
                L8b:
                    return r1
                L8c:
                    kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
                    r7.<init>()
                    throw r7
                L92:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.j.a.emit(wb.p1$d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281232d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String conversationId = C70227d.this.getConversationConfigs().getConversationId();
                if (conversationId == null) {
                    return Unit.f159932a;
                }
                C70227d c70227d = C70227d.this;
                InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC5597e0Mo192184k2 = c70227d.getCds().mo192184k2(conversationId);
                a aVar = new a(c70227d);
                this.f281232d = 1;
                if (interfaceC5597e0Mo192184k2.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$fetchDataSourceToken$1", m123675f = "ChatViewModel.kt", m123676l = {1122, 1122}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281240d;

        /* renamed from: f */
        public final /* synthetic */ VacConfigQuery f281242f;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$k$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281243d;

            public a(C70227d c70227d) {
                this.f281243d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<VacConfigQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                WebSocketConfigFragment webSocketConfigFragment;
                WebSocketConfigFragment.AblyConfig ablyConfig;
                AblyConfigFragment ablyConfigFragment;
                String token;
                String str = "";
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f281243d.reauthTime = System.currentTimeMillis();
                    VacConfigQuery.WebSocket webSocket = ((VacConfigQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getVirtualAgentControlConfiguration().getWebSocket();
                    if (webSocket != null && (webSocketConfigFragment = webSocket.getWebSocketConfigFragment()) != null && (ablyConfig = webSocketConfigFragment.getAblyConfig()) != null && (ablyConfigFragment = ablyConfig.getAblyConfigFragment()) != null && (token = ablyConfigFragment.getToken()) != null) {
                        str = token;
                    }
                    this.f281243d.getCds().mo192180h0(str);
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f281243d.reauthTime = System.currentTimeMillis();
                    this.f281243d.getCds().mo192180h0("");
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(VacConfigQuery vacConfigQuery, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f281242f = vacConfigQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new k(this.f281242f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (((aw3.InterfaceC5625s0) r5).collect(r1, r4) == r0) goto L15;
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
                int r1 = r4.f281240d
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
                goto L44
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
                sx2.d r5 = sx2.C70227d.this
                gy2.a r5 = r5.m219029n4()
                wb.l1 r1 = r4.f281242f
                r4.f281240d = r3
                java.lang.Object r5 = r5.m92731r(r1, r4)
                if (r5 != r0) goto L32
                goto L43
            L32:
                aw3.s0 r5 = (aw3.InterfaceC5625s0) r5
                sx2.d$k$a r1 = new sx2.d$k$a
                sx2.d r3 = sx2.C70227d.this
                r1.<init>(r3)
                r4.f281240d = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                r4.<init>()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$fetchVacChatbotPopupQuery$1", m123675f = "ChatViewModel.kt", m123676l = {738, 738}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f281244d;

        /* renamed from: e */
        public int f281245e;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$l$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281247d;

            public a(C70227d c70227d) {
                this.f281247d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<VirtualAgentControlChatbotPopupQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (!(abstractC76863d instanceof AbstractC76863d.Error) && !(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String conversationId = this.f281247d.getConversationConfigs().getConversationId();
                    if (conversationId != null) {
                        this.f281247d.getCds().mo192187m0(conversationId, ((VirtualAgentControlChatbotPopupQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getVirtualAgentControlChatbotPopup().m248916a());
                    }
                }
                return Unit.f159932a;
            }
        }

        public l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new l(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        
            if (((aw3.InterfaceC5625s0) r9).collect(r4, r8) == r0) goto L20;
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
                int r1 = r8.f281245e
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 == r3) goto L17
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L17:
                kotlin.ResultKt.m122984b(r9)
                goto L70
            L1b:
                java.lang.Object r1 = r8.f281244d
                sx2.d r1 = (sx2.C70227d) r1
                kotlin.ResultKt.m122984b(r9)
                goto L5e
            L23:
                kotlin.ResultKt.m122984b(r9)
                sx2.d r9 = sx2.C70227d.this
                vx2.s r9 = r9.getConversationConfigs()
                ma.w0 r9 = r9.m246613a()
                java.lang.Object r9 = r9.m146515a()
                md0.km r9 = (md0.AuthenticationConfigInput) r9
                if (r9 == 0) goto L76
                sx2.d r1 = sx2.C70227d.this
                md0.u40 r5 = sx2.C70227d.m218980w3(r1)
                if (r5 != 0) goto L46
                java.lang.String r5 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r5)
                r5 = r2
            L46:
                md0.x40 r6 = r1.getConversationContextInput()
                wb.o1 r7 = new wb.o1
                r7.<init>(r9, r5, r6)
                gy2.a r9 = r1.m219029n4()
                r8.f281244d = r1
                r8.f281245e = r4
                java.lang.Object r9 = r9.m92730q(r7, r8)
                if (r9 != r0) goto L5e
                goto L6f
            L5e:
                aw3.s0 r9 = (aw3.InterfaceC5625s0) r9
                sx2.d$l$a r4 = new sx2.d$l$a
                r4.<init>(r1)
                r8.f281244d = r2
                r8.f281245e = r3
                java.lang.Object r8 = r9.collect(r4, r8)
                if (r8 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
                r8.<init>()
                throw r8
            L76:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$getActiveConversation$1", m123675f = "ChatViewModel.kt", m123676l = {918, 918}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f281248d;

        /* renamed from: e */
        public int f281249e;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$m$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281251d;

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$getActiveConversation$1$1$1", m123675f = "ChatViewModel.kt", m123676l = {953}, m123677m = "emit")
            /* renamed from: sx2.d$m$a$a, reason: collision with other inner class name */
            public static final class C90146a extends ContinuationImpl {

                /* renamed from: d */
                public Object f281252d;

                /* renamed from: e */
                public /* synthetic */ Object f281253e;

                /* renamed from: f */
                public final /* synthetic */ a<T> f281254f;

                /* renamed from: g */
                public int f281255g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90146a(a<? super T> aVar, Continuation<? super C90146a> continuation) {
                    super(continuation);
                    this.f281254f = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f281253e = obj;
                    this.f281255g |= Integer.MIN_VALUE;
                    return this.f281254f.emit(null, this);
                }
            }

            public a(C70227d c70227d) {
                this.f281251d = c70227d;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<p699wb.ActiveConversationQuery.Data> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.IllegalStateException, java.io.IOException, java.lang.SecurityException, java.lang.IllegalArgumentException {
                /*
                    Method dump skipped, instructions count: 381
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.m.a.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new m(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
        
            if (((aw3.InterfaceC5625s0) r10).collect(r4, r9) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f281249e
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L23
                if (r1 == r4) goto L1b
                if (r1 == r3) goto L17
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L17:
                kotlin.ResultKt.m122984b(r10)
                goto L74
            L1b:
                java.lang.Object r1 = r9.f281248d
                sx2.d r1 = (sx2.C70227d) r1
                kotlin.ResultKt.m122984b(r10)
                goto L62
            L23:
                kotlin.ResultKt.m122984b(r10)
                sx2.d r10 = sx2.C70227d.this
                vx2.s r10 = r10.getConversationConfigs()
                ma.w0 r10 = r10.m246613a()
                java.lang.Object r10 = r10.m146515a()
                md0.km r10 = (md0.AuthenticationConfigInput) r10
                if (r10 == 0) goto L7a
                sx2.d r1 = sx2.C70227d.this
                md0.u40 r5 = sx2.C70227d.m218980w3(r1)
                if (r5 != 0) goto L46
                java.lang.String r5 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r5)
                r5 = r2
            L46:
                md0.x40 r6 = r1.getConversationContextInput()
                ma.w0 r7 = r1.m219023i4()
                wb.b r8 = new wb.b
                r8.<init>(r10, r5, r6, r7)
                gy2.a r10 = r1.m219029n4()
                r9.f281248d = r1
                r9.f281249e = r4
                java.lang.Object r10 = r10.m92719d(r8, r9)
                if (r10 != r0) goto L62
                goto L73
            L62:
                aw3.s0 r10 = (aw3.InterfaceC5625s0) r10
                sx2.d$m$a r4 = new sx2.d$m$a
                r4.<init>(r1)
                r9.f281248d = r2
                r9.f281249e = r3
                java.lang.Object r9 = r10.collect(r4, r9)
                if (r9 != r0) goto L74
            L73:
                return r0
            L74:
                kotlin.KotlinNothingValueException r9 = new kotlin.KotlinNothingValueException
                r9.<init>()
                throw r9
            L7a:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$getChatCreds$1", m123675f = "ChatViewModel.kt", m123676l = {523, 523}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281256d;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f281258f;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$n$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281259d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f281260e;

            public a(C70227d c70227d, Function0<Unit> function0) {
                this.f281259d = c70227d;
                this.f281260e = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<VacConfigQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f281259d.getChatWindowStates().m246546S(true);
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f281259d.chatConfigPresent = true;
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    VacConfigQuery.VirtualAgentControlConfiguration virtualAgentControlConfiguration = ((VacConfigQuery.Data) success.mo240752a()).getVirtualAgentControlConfiguration();
                    C70227d c70227d = this.f281259d;
                    Function0<Unit> function0 = this.f281260e;
                    C78532p0.f321752a.m246593r(virtualAgentControlConfiguration.getLocalizationContent().getLocalizationContentFragment());
                    String authToken = virtualAgentControlConfiguration.getAuthToken();
                    if (authToken == null) {
                        authToken = "";
                    }
                    c70227d.getConversationConfigs().m246619g(authToken);
                    if (StringsKt.m130339n0(authToken)) {
                        c70227d.getChatWindowStates().m246546S(true);
                    } else {
                        function0.invoke();
                        if (c70227d.getCds().getWebSocketConnected()) {
                            C70227d.m218968a4(c70227d, null, 1, null);
                        } else {
                            VacConfigQuery.WebSocket webSocket = ((VacConfigQuery.Data) success.mo240752a()).getVirtualAgentControlConfiguration().getWebSocket();
                            WebSocketConfigFragment webSocketConfigFragment = webSocket != null ? webSocket.getWebSocketConfigFragment() : null;
                            if (webSocketConfigFragment != null) {
                                String token = webSocketConfigFragment.getAblyConfig().getAblyConfigFragment().getToken();
                                String subscriptionId = webSocketConfigFragment.getSubscriptionId();
                                c70227d.getConversationConfigs().m246618f(webSocketConfigFragment.getAblyConfig().getAblyConfigFragment().getClientId());
                                c70227d.getConversationConfigs().m246621i(new WebSocketConfigs(token, subscriptionId));
                                C38417e.m114918b(C38417e.f148333a, C38415c.i.f148332c, false, null, 6, null);
                                c70227d.getCds().mo192186l2(token, subscriptionId);
                                c70227d.webSocketCredsPresent = true;
                            }
                        }
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Function0<Unit> function0, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f281258f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new n(this.f281258f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x007a, code lost:
        
            if (((aw3.InterfaceC5625s0) r12).collect(r1, r11) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f281256d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L16:
                kotlin.ResultKt.m122984b(r12)
                goto L7d
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto L69
            L1e:
                kotlin.ResultKt.m122984b(r12)
                sx2.d r12 = sx2.C70227d.this
                px2.a r12 = r12.getCds()
                vx2.g0 r4 = new vx2.g0
                r9 = 12
                r10 = 0
                r5 = 1
                java.lang.String r6 = ""
                r7 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r12.mo192179g2(r4)
                wb.l1 r12 = new wb.l1
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                sx2.d r4 = sx2.C70227d.this
                vx2.s r4 = r4.getConversationConfigs()
                java.lang.String r4 = r4.getClientId()
                ma.w0 r1 = r1.m146519c(r4)
                sx2.d r4 = sx2.C70227d.this
                md0.u40 r4 = sx2.C70227d.m218980w3(r4)
                if (r4 != 0) goto L57
                java.lang.String r4 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r4)
                r4 = 0
            L57:
                r12.<init>(r1, r4)
                sx2.d r1 = sx2.C70227d.this
                gy2.a r1 = r1.m219029n4()
                r11.f281256d = r3
                java.lang.Object r12 = r1.m92731r(r12, r11)
                if (r12 != r0) goto L69
                goto L7c
            L69:
                aw3.s0 r12 = (aw3.InterfaceC5625s0) r12
                sx2.d$n$a r1 = new sx2.d$n$a
                sx2.d r3 = sx2.C70227d.this
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r11.f281258f
                r1.<init>(r3, r4)
                r11.f281256d = r2
                java.lang.Object r11 = r12.collect(r1, r11)
                if (r11 != r0) goto L7d
            L7c:
                return r0
            L7d:
                kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException
                r11.<init>()
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$getPaginatedChatHistory$1", m123675f = "ChatViewModel.kt", m123676l = {817, 817}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$o */
    public static final class o extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f281261d;

        /* renamed from: e */
        public Object f281262e;

        /* renamed from: f */
        public int f281263f;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<List<GraphQLPairInput>> f281265h;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sx2.d$o$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281266d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC46506w0<List<GraphQLPairInput>> f281267e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C70227d c70227d, AbstractC46506w0<? extends List<GraphQLPairInput>> abstractC46506w0) {
                this.f281266d = c70227d;
                this.f281267e = abstractC46506w0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<VacChatHistoryQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                VirtualAgentControlChatHistoryFragment virtualAgentControlChatHistoryFragment;
                List<VirtualAgentControlChatHistoryFragment.Message> listM202333a;
                String strM219024j4;
                String primary;
                VacChatHistoryQuery.Meta meta;
                C28633m c28633mMo192185l;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f281266d.isPaginationHistoryLoading = false;
                    if (Intrinsics.m123810e(this.f281267e, AbstractC46506w0.a.f186573b)) {
                        this.f281266d.getChatWindowStates().m246546S(true);
                    } else {
                        this.f281266d.getChatWindowStates().m246541N(true);
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f281266d.getChatWindowStates().m246541N(false);
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (this.f281266d.getChatWindowStates().m246556n().getValue().booleanValue() && this.f281266d.playNotificationSoundOnLaunch && (c28633mMo192185l = this.f281266d.getCds().getMenuSettingsUtil()) != null && c28633mMo192185l.getEnableSound()) {
                        C28633m c28633mMo192185l2 = this.f281266d.getCds().getMenuSettingsUtil();
                        if (c28633mMo192185l2 != null) {
                            c28633mMo192185l2.m85286c();
                        }
                        this.f281266d.playNotificationSoundOnLaunch = false;
                    }
                    this.f281266d.isPaginationHistoryLoading = false;
                    String str = null;
                    this.f281266d.getCds().mo192179g2(new ClearAllIndicatorEvent(null, null, 3, null));
                    C28627g c28627g = this.f281266d.chatEventUtils;
                    if (c28627g == null) {
                        Intrinsics.m123828w("chatEventUtils");
                        c28627g = null;
                    }
                    c28627g.m85253f();
                    String conversationId = this.f281266d.getConversationConfigs().getConversationId();
                    if (conversationId != null) {
                        C70227d c70227d = this.f281266d;
                        if (!c70227d.getChatWindowStates().m246552j().isEmpty() && c70227d.getChatWindowStates().m246552j().get(0).getVirtualAgentControlMessageLoaderFragment() != null) {
                            c70227d.getChatWindowStates().m246552j().remove(0);
                        }
                        InterfaceC61538a cds = c70227d.getCds();
                        C28643w c28643w = c70227d.viewModelUtility;
                        AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                        VacChatHistoryQuery.VacChatContent vacChatContent = ((VacChatHistoryQuery.Data) success.mo240752a()).getVacChatContent();
                        cds.mo192160E0(conversationId, c28643w.m85338b((vacChatContent == null || (meta = vacChatContent.getMeta()) == null) ? null : meta.m248731a()));
                        VacChatHistoryQuery.VacChatContent vacChatContent2 = ((VacChatHistoryQuery.Data) success.mo240752a()).getVacChatContent();
                        if (vacChatContent2 != null && (virtualAgentControlChatHistoryFragment = vacChatContent2.getVirtualAgentControlChatHistoryFragment()) != null && (listM202333a = virtualAgentControlChatHistoryFragment.m202333a()) != null) {
                            List<VirtualAgentControlChatHistoryFragment.Message> listT1 = CollectionsKt.m123358t1(listM202333a);
                            Iterator<T> it = C41069l.m123563X(listT1).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment = ((VirtualAgentControlChatHistoryFragment.Message) it.next()).getVirtualAgentControlMessageSeparatorFragment();
                                String strM219024j42 = (virtualAgentControlMessageSeparatorFragment == null || (primary = virtualAgentControlMessageSeparatorFragment.getPrimary()) == null) ? null : c70227d.m219024j4(primary);
                                if (strM219024j42 != null) {
                                    str = strM219024j42;
                                    break;
                                }
                            }
                            Iterator<VirtualAgentControlChatHistoryFragment.Message> it4 = c70227d.getChatWindowStates().m246552j().iterator();
                            if (str != null) {
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment2 = it4.next().getVirtualAgentControlMessageSeparatorFragment();
                                    if (virtualAgentControlMessageSeparatorFragment2 != null && (strM219024j4 = c70227d.m219024j4(virtualAgentControlMessageSeparatorFragment2.getPrimary())) != null) {
                                        if (Intrinsics.m123810e(str, strM219024j4)) {
                                            it4.remove();
                                        }
                                    }
                                }
                            }
                            listT1.addAll(c70227d.getChatWindowStates().m246552j());
                            c70227d.getCds().mo192159D2(conversationId, listT1);
                        }
                        c70227d.getTrackingProvider().mo98844f(ConversationContextInput.m162102b(c70227d.getChatOptions().getConversationContext(), null, null, AbstractC46506w0.INSTANCE.m146519c(conversationId), c70227d.getChatOptions().getConversationContext().m162107f(), null, null, null, 115, null));
                    }
                    this.f281266d.m219000N4();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(AbstractC46506w0<? extends List<GraphQLPairInput>> abstractC46506w0, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f281265h = abstractC46506w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new o(this.f281265h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
        
            if (((aw3.InterfaceC5625s0) r2).collect(r3, r18) == r1) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r0 = r18
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f281263f
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L2d
                if (r2 == r4) goto L1e
                if (r2 == r3) goto L19
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L19:
                kotlin.ResultKt.m122984b(r19)
                goto La6
            L1e:
                java.lang.Object r2 = r0.f281262e
                ma.w0 r2 = (ma.AbstractC46506w0) r2
                java.lang.Object r4 = r0.f281261d
                sx2.d r4 = (sx2.C70227d) r4
                kotlin.ResultKt.m122984b(r19)
                r9 = r2
                r2 = r19
                goto L91
            L2d:
                kotlin.ResultKt.m122984b(r19)
                sx2.d r2 = sx2.C70227d.this
                vx2.s r2 = r2.getConversationConfigs()
                ma.w0 r2 = r2.m246613a()
                java.lang.Object r2 = r2.m146515a()
                md0.km r2 = (md0.AuthenticationConfigInput) r2
                if (r2 == 0) goto Lac
                sx2.d r6 = sx2.C70227d.this
                ma.w0<java.util.List<md0.df1>> r9 = r0.f281265h
                md0.u40 r7 = sx2.C70227d.m218980w3(r6)
                if (r7 != 0) goto L52
                java.lang.String r7 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r7)
                r7 = r5
            L52:
                md0.x40 r8 = r6.getConversationContextInput()
                r15 = 125(0x7d, float:1.75E-43)
                r16 = 0
                r10 = r7
                r7 = r8
                r8 = 0
                r11 = r10
                r10 = 0
                r12 = r11
                r11 = 0
                r13 = r12
                r12 = 0
                r14 = r13
                r13 = 0
                r17 = r14
                r14 = 0
                r3 = r17
                md0.x40 r7 = md0.ConversationContextInput.m162102b(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                ma.w0 r8 = r6.m219023i4()
                wb.k1 r10 = new wb.k1
                r10.<init>(r2, r3, r7, r8)
                vx2.p r2 = r6.getChatWindowStates()
                r3 = 0
                r2.m246541N(r3)
                gy2.a r2 = r6.m219029n4()
                r0.f281261d = r6
                r0.f281262e = r9
                r0.f281263f = r4
                java.lang.Object r2 = r2.m92728o(r10, r0)
                if (r2 != r1) goto L90
                goto La5
            L90:
                r4 = r6
            L91:
                aw3.s0 r2 = (aw3.InterfaceC5625s0) r2
                sx2.d$o$a r3 = new sx2.d$o$a
                r3.<init>(r4, r9)
                r0.f281261d = r5
                r0.f281262e = r5
                r4 = 2
                r0.f281263f = r4
                java.lang.Object r0 = r2.collect(r3, r0)
                if (r0 != r1) goto La6
            La5:
                return r1
            La6:
                kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                r0.<init>()
                throw r0
            Lac:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$getWebsocketCred$1", m123675f = "ChatViewModel.kt", m123676l = {568, 568}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$p */
    public static final class p extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281268d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$p$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281270d;

            public a(C70227d c70227d) {
                this.f281270d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<VacConfigQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f281270d.getChatWindowStates().m246546S(true);
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    C78532p0.f321752a.m246593r(((VacConfigQuery.Data) success.mo240752a()).getVirtualAgentControlConfiguration().getLocalizationContent().getLocalizationContentFragment());
                    VacConfigQuery.WebSocket webSocket = ((VacConfigQuery.Data) success.mo240752a()).getVirtualAgentControlConfiguration().getWebSocket();
                    WebSocketConfigFragment webSocketConfigFragment = webSocket != null ? webSocket.getWebSocketConfigFragment() : null;
                    if (webSocketConfigFragment != null) {
                        C70227d c70227d = this.f281270d;
                        String token = webSocketConfigFragment.getAblyConfig().getAblyConfigFragment().getToken();
                        String subscriptionId = webSocketConfigFragment.getSubscriptionId();
                        c70227d.getConversationConfigs().m246618f(webSocketConfigFragment.getAblyConfig().getAblyConfigFragment().getClientId());
                        c70227d.getConversationConfigs().m246621i(new WebSocketConfigs(token, subscriptionId));
                        c70227d.getCds().mo192186l2(token, subscriptionId);
                        c70227d.webSocketCredsPresent = true;
                    }
                }
                return Unit.f159932a;
            }
        }

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new p(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
        
            if (((aw3.InterfaceC5625s0) r6).collect(r1, r5) == r0) goto L18;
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
                int r1 = r5.f281268d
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
                goto L65
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L53
            L1e:
                kotlin.ResultKt.m122984b(r6)
                wb.l1 r6 = new wb.l1
                ma.w0$b r1 = ma.AbstractC46506w0.INSTANCE
                sx2.d r4 = sx2.C70227d.this
                vx2.s r4 = r4.getConversationConfigs()
                java.lang.String r4 = r4.getClientId()
                ma.w0 r1 = r1.m146519c(r4)
                sx2.d r4 = sx2.C70227d.this
                md0.u40 r4 = sx2.C70227d.m218980w3(r4)
                if (r4 != 0) goto L41
                java.lang.String r4 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r4)
                r4 = 0
            L41:
                r6.<init>(r1, r4)
                sx2.d r1 = sx2.C70227d.this
                gy2.a r1 = r1.m219029n4()
                r5.f281268d = r3
                java.lang.Object r6 = r1.m92731r(r6, r5)
                if (r6 != r0) goto L53
                goto L64
            L53:
                aw3.s0 r6 = (aw3.InterfaceC5625s0) r6
                sx2.d$p$a r1 = new sx2.d$p$a
                sx2.d r3 = sx2.C70227d.this
                r1.<init>(r3)
                r5.f281268d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sx2.d$q */
    public /* synthetic */ class q extends FunctionReferenceImpl implements Function1<VirtualAgentControlMessageInput, Unit> {
        public q(Object obj) {
            super(1, obj, C70227d.class, "sendMessage", "sendMessage(Lcom/bex/graphqlmodels/type/VirtualAgentControlMessageInput;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(VirtualAgentControlMessageInput virtualAgentControlMessageInput) {
            m219060r(virtualAgentControlMessageInput);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m219060r(VirtualAgentControlMessageInput p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C70227d) this.receiver).mo114994I0(p04);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$sendConversationEventMutation$1", m123675f = "ChatViewModel.kt", m123676l = {1063}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$r */
    public static final class r extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281271d;

        /* renamed from: f */
        public final /* synthetic */ VirtualAgentControlConversationEventInput f281273f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(VirtualAgentControlConversationEventInput virtualAgentControlConversationEventInput, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f281273f = virtualAgentControlConversationEventInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new r(this.f281273f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281271d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ContextInput contextInput = C70227d.this.contextInput;
                if (contextInput == null) {
                    Intrinsics.m123828w("contextInput");
                    contextInput = null;
                }
                SendConversationEventMutation sendConversationEventMutation = new SendConversationEventMutation(contextInput, C70227d.this.getConversationContextInput(), this.f281273f, C70227d.this.getConversationConfigs().m246613a());
                C31093a c31093aM219029n4 = C70227d.this.m219029n4();
                this.f281271d = 1;
                if (c31093aM219029n4.m92724k(sendConversationEventMutation, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$sendMessageMutation$1", m123675f = "ChatViewModel.kt", m123676l = {996, 996}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281274d;

        /* renamed from: f */
        public final /* synthetic */ VirtualAgentControlMessageInput f281276f;

        /* renamed from: g */
        public final /* synthetic */ String f281277g;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$s$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281278d;

            /* renamed from: e */
            public final /* synthetic */ String f281279e;

            public a(C70227d c70227d, String str) {
                this.f281278d = c70227d;
                this.f281279e = str;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<SendMessageMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    C70227d c70227d = this.f281278d;
                    c70227d.m218969n3(c70227d.getConversationConfigs().getConversationId(), this.f281279e, C78532p0.f321752a.m246595t());
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SendMessageMutation.Data data = (SendMessageMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    C70227d c70227d2 = this.f281278d;
                    String conversationId = c70227d2.getConversationConfigs().getConversationId();
                    SendMessageMutation.SendMessage sendMessage = data.getSendMessage();
                    String umid = sendMessage != null ? sendMessage.getUmid() : null;
                    SendMessageMutation.SendMessage sendMessage2 = data.getSendMessage();
                    c70227d2.m218969n3(conversationId, umid, sendMessage2 != null ? sendMessage2.getDeliveryStatus() : null);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(VirtualAgentControlMessageInput virtualAgentControlMessageInput, String str, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f281276f = virtualAgentControlMessageInput;
            this.f281277g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new s(this.f281276f, this.f281277g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
        
            if (((aw3.InterfaceC5625s0) r11).collect(r1, r10) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f281274d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L16:
                kotlin.ResultKt.m122984b(r11)
                goto L77
            L1a:
                kotlin.ResultKt.m122984b(r11)
                goto L63
            L1e:
                kotlin.ResultKt.m122984b(r11)
                sx2.d r11 = sx2.C70227d.this
                vx2.p r4 = r11.getChatWindowStates()
                r8 = 6
                r9 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                vx2.C78531p.m246521U(r4, r5, r6, r7, r8, r9)
                wb.e1 r11 = new wb.e1
                sx2.d r1 = sx2.C70227d.this
                md0.u40 r1 = sx2.C70227d.m218980w3(r1)
                if (r1 != 0) goto L3f
                java.lang.String r1 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                r1 = 0
            L3f:
                md0.u25 r4 = r10.f281276f
                sx2.d r5 = sx2.C70227d.this
                md0.x40 r5 = r5.getConversationContextInput()
                sx2.d r6 = sx2.C70227d.this
                vx2.s r6 = r6.getConversationConfigs()
                ma.w0 r6 = r6.m246613a()
                r11.<init>(r1, r4, r5, r6)
                sx2.d r1 = sx2.C70227d.this
                gy2.a r1 = r1.m219029n4()
                r10.f281274d = r3
                java.lang.Object r11 = r1.m92725l(r11, r10)
                if (r11 != r0) goto L63
                goto L76
            L63:
                aw3.s0 r11 = (aw3.InterfaceC5625s0) r11
                sx2.d$s$a r1 = new sx2.d$s$a
                sx2.d r3 = sx2.C70227d.this
                java.lang.String r4 = r10.f281277g
                r1.<init>(r3, r4)
                r10.f281274d = r2
                java.lang.Object r10 = r11.collect(r1, r10)
                if (r10 != r0) goto L77
            L76:
                return r0
            L77:
                kotlin.KotlinNothingValueException r10 = new kotlin.KotlinNothingValueException
                r10.<init>()
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: sx2.C70227d.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$setUpList$1", m123675f = "ChatViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$t */
    public static final class t extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281280d;

        /* renamed from: e */
        public /* synthetic */ Object f281281e;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$setUpList$1$1$1", m123675f = "ChatViewModel.kt", m123676l = {686}, m123677m = "invokeSuspend")
        /* renamed from: sx2.d$t$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f281283d;

            /* renamed from: e */
            public final /* synthetic */ C70227d f281284e;

            /* renamed from: f */
            public final /* synthetic */ String f281285f;

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sx2.d$t$a$a, reason: collision with other inner class name */
            public static final class C90147a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ C70227d f281286d;

                /* renamed from: e */
                public final /* synthetic */ String f281287e;

                public C90147a(C70227d c70227d, String str) {
                    this.f281286d = c70227d;
                    this.f281287e = str;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<VirtualAgentControlChatHistoryFragment.Message> list, Continuation<? super Unit> continuation) {
                    this.f281286d.getChatWindowStates().m246552j().clear();
                    List<VirtualAgentControlChatHistoryFragment.Message> list2 = list;
                    this.f281286d.getChatWindowStates().m246552j().addAll(list2);
                    C78531p.m246521U(this.f281286d.getChatWindowStates(), !r2.isEmpty(), CollectionsKt.m123358t1(this.f281286d.getCds().mo192163H2(this.f281287e)), null, 4, null);
                    if (!list2.isEmpty()) {
                        this.f281286d.m219002W3();
                    }
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C70227d c70227d, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f281284e = c70227d;
                this.f281285f = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f281284e, this.f281285f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f281283d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0 interfaceC5625s0M192197a = InterfaceC61538a.a.m192197a(this.f281284e.getCds(), this.f281285f, null, 2, null);
                    C90147a c90147a = new C90147a(this.f281284e, this.f281285f);
                    this.f281283d = 1;
                    if (interfaceC5625s0M192197a.collect(c90147a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$setUpList$1$1$2", m123675f = "ChatViewModel.kt", m123676l = {695}, m123677m = "invokeSuspend")
        /* renamed from: sx2.d$t$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f281288d;

            /* renamed from: e */
            public final /* synthetic */ C70227d f281289e;

            /* renamed from: f */
            public final /* synthetic */ String f281290f;

            /* compiled from: ChatViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sx2.d$t$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ C70227d f281291d;

                public a(C70227d c70227d) {
                    this.f281291d = c70227d;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark virtualAgentControlCoachmark, Continuation<? super Unit> continuation) {
                    this.f281291d.getChatWindowStates().m246565w().setValue(virtualAgentControlCoachmark);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C70227d c70227d, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f281289e = c70227d;
                this.f281290f = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f281289e, this.f281290f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f281288d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC5597e0Mo192184k2 = this.f281289e.getCds().mo192184k2(this.f281290f);
                    a aVar = new a(this.f281289e);
                    this.f281288d = 1;
                    if (interfaceC5597e0Mo192184k2.collect(aVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            t tVar = C70227d.this.new t(continuation);
            tVar.f281281e = obj;
            return tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f281280d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f281281e;
            String conversationId = C70227d.this.getConversationConfigs().getConversationId();
            if (conversationId != null) {
                C70227d c70227d = C70227d.this;
                if (c70227d.getCds().mo192181i(conversationId, Boxing.m123669a(true)).getValue().isEmpty()) {
                    c70227d.getCds().mo192179g2(new TypingIndicatorEvent(true, "", null, null, 12, null));
                    c70227d.m219026l4();
                } else {
                    c70227d.getCds().mo192169T0();
                    C28627g c28627g = c70227d.chatEventUtils;
                    if (c28627g == null) {
                        Intrinsics.m123828w("chatEventUtils");
                        c28627g = null;
                    }
                    c28627g.m85253f();
                }
                C84086k.m264625d(interfaceC84103o0, null, null, new a(c70227d, conversationId, null), 3, null);
                C84086k.m264625d(interfaceC84103o0, null, null, new b(c70227d, conversationId, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((t) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$setUpList$2", m123675f = "ChatViewModel.kt", m123676l = {703}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$u */
    public static final class u extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281292d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sx2.d$u$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281294d;

            public a(C70227d c70227d) {
                this.f281294d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<ParticipantData> list, Continuation<? super Unit> continuation) {
                VacChatConfigFragment.ChatCapabilities chatCapabilities;
                VacChatConfigFragment chatConfig = this.f281294d.getChatWindowStates().getChatConfig();
                boolean z14 = true;
                if ((chatConfig == null || (chatCapabilities = chatConfig.getChatCapabilities()) == null) ? false : Intrinsics.m123810e(chatCapabilities.getEnableTagging(), Boxing.m123669a(true))) {
                    this.f281294d.m219013d4();
                }
                List<ParticipantData> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z14 = false;
                } else {
                    for (ParticipantData participantData : list2) {
                        if (participantData.getParticipantType() == f50.f190870g && participantData.getParticipantsState() != im2.f193056j) {
                            break;
                        }
                    }
                    z14 = false;
                }
                if (!z14) {
                    this.f281294d.getChatWindowStates().m246530A();
                }
                this.f281294d.getChatParticipantStates().m246470b(list);
                return Unit.f159932a;
            }
        }

        public u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new u(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281292d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String conversationId = C70227d.this.getConversationConfigs().getConversationId();
                if (conversationId == null) {
                    return Unit.f159932a;
                }
                C70227d c70227d = C70227d.this;
                InterfaceC5625s0<List<ParticipantData>> interfaceC5625s0Mo192194x2 = c70227d.getCds().mo192194x2(conversationId);
                a aVar = new a(c70227d);
                this.f281292d = 1;
                if (interfaceC5625s0Mo192194x2.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((u) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$setUpList$3", m123675f = "ChatViewModel.kt", m123676l = {723}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281295d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$v$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281297d;

            public a(C70227d c70227d) {
                this.f281297d = c70227d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<VirtualAgentControlChatbotPopupQuery.Child> list, Continuation<? super Unit> continuation) {
                this.f281297d.getChatWindowStates().m246551i().clear();
                this.f281297d.getChatWindowStates().m246551i().addAll(list);
                return Unit.f159932a;
            }
        }

        public v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new v(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281295d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String conversationId = C70227d.this.getConversationConfigs().getConversationId();
                if (conversationId == null) {
                    return Unit.f159932a;
                }
                C70227d c70227d = C70227d.this;
                InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC5597e0Mo192167M2 = c70227d.getCds().mo192167M2(conversationId);
                a aVar = new a(c70227d);
                this.f281295d = 1;
                if (interfaceC5597e0Mo192167M2.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"sx2/d$w", "Ljava/util/TimerTask;", "", "run", "()V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sx2.d$w */
    public static final class w extends TimerTask {

        /* renamed from: e */
        public final /* synthetic */ VacChatConfigFragment.PresenceConfig f281299e;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$startHeartbeatTimer$1$1$run$1", m123675f = "ChatViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: sx2.d$w$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f281300d;

            /* renamed from: e */
            public final /* synthetic */ C70227d f281301e;

            /* renamed from: f */
            public final /* synthetic */ VacChatConfigFragment.PresenceConfig f281302f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C70227d c70227d, VacChatConfigFragment.PresenceConfig presenceConfig, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f281301e = c70227d;
                this.f281302f = presenceConfig;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f281301e, this.f281302f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f281300d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.f281301e.getCds().getWebSocketConnected()) {
                    C28627g c28627g = this.f281301e.chatEventUtils;
                    if (c28627g == null) {
                        Intrinsics.m123828w("chatEventUtils");
                        c28627g = null;
                    }
                    c28627g.m85252e(this.f281302f);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public w(VacChatConfigFragment.PresenceConfig presenceConfig) {
            this.f281299e = presenceConfig;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C84086k.m264625d(C4089e1.m18680a(C70227d.this), null, null, new a(C70227d.this, this.f281299e, null), 3, null);
        }
    }

    /* compiled from: ChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.viewmodel.ChatViewModel$subscribeToMissedMessages$1", m123675f = "ChatViewModel.kt", m123676l = {964}, m123677m = "invokeSuspend")
    /* renamed from: sx2.d$x */
    public static final class x extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f281303d;

        /* compiled from: ChatViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sx2.d$x$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C70227d f281305d;

            public a(C70227d c70227d) {
                this.f281305d = c70227d;
            }

            /* renamed from: a */
            public final Object m219066a(int i14, Continuation<? super Unit> continuation) {
                if (i14 > 0) {
                    this.f281305d.m218987C4();
                }
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m219066a(((Number) obj).intValue(), continuation);
            }
        }

        public x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C70227d.this.new x(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f281303d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C70227d.this.getCds().mo192188n().m25602i().getValue().intValue() != 0) {
                    return Unit.f159932a;
                }
                InterfaceC5597e0<Integer> interfaceC5597e0Mo192188n = C70227d.this.getCds().mo192188n();
                a aVar = new a(C70227d.this);
                this.f281303d = 1;
                if (interfaceC5597e0Mo192188n.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((x) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C70227d(@NotNull InterfaceC61538a cds, @NotNull ChatOptions chatOptions, @NotNull C68779c networkStateMonitor) {
        Intrinsics.checkNotNullParameter(cds, "cds");
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(networkStateMonitor, "networkStateMonitor");
        this.cds = cds;
        this.chatOptions = chatOptions;
        this.networkStateMonitor = networkStateMonitor;
        this.chatWindowStates = new C78531p();
        this.chatFooterStates = new C78511f();
        this.chatHeaderState = new C78515h();
        this.chatWindowUIQueryStates = new C78533q();
        this.chatParticipantStates = new C78508d0();
        this.conversationContextInput = chatOptions.getConversationContext();
        this.sessionID = "";
        this.duaId = "";
        this.buildVersion = AbstractC46506w0.INSTANCE.m146517a();
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._isFirstMessageSent = interfaceC5597e0M25784a;
        this.isFirstMessageSent = C5608k.m25678b(interfaceC5597e0M25784a);
        this.actionHandler = new C61681d();
        this.attachmentHandler = new C28621a();
        this.conversationConfigs = new ConversationConfigs(getConversationContextInput().m162106e().m146515a(), null, null, null, null, 30, null);
        this.viewModelUtility = new C28643w();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this.mutableIsCreateConversationSuccess = interfaceC5597e0M25784a2;
        this.fetchCreateConversationSuccess = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this.mutableIsActiveConversationSuccess = interfaceC5597e0M25784a3;
        this.isActiveConversationSuccess = interfaceC5597e0M25784a3;
        this.playNotificationSoundOnLaunch = true;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(null), 3, null);
    }

    /* renamed from: a4 */
    public static /* synthetic */ InterfaceC84046b2 m218968a4(C70227d c70227d, VirtualAgentControlMessageInput virtualAgentControlMessageInput, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createConversation");
        }
        if ((i14 & 1) != 0) {
            virtualAgentControlMessageInput = null;
        }
        return c70227d.m219007Z3(virtualAgentControlMessageInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n3 */
    public final void m218969n3(String conversationId, String messageId, String status) {
        if (conversationId != null) {
            this.cds.mo192189n3(conversationId, messageId, status);
        }
    }

    /* renamed from: u4 */
    public static final Unit m218977u4(C70227d c70227d, VacOutboundMessageElementFileData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String conversationId = c70227d.getConversationConfigs().getConversationId();
        if (conversationId != null) {
            c70227d.cds.mo192183j1(conversationId, it);
        }
        return Unit.f159932a;
    }

    /* renamed from: v4 */
    public static final Unit m218979v4(C70227d c70227d, String umid, String str) {
        Intrinsics.checkNotNullParameter(umid, "umid");
        InterfaceC61538a interfaceC61538a = c70227d.cds;
        String conversationId = c70227d.getConversationConfigs().getConversationId();
        Intrinsics.m123812g(conversationId);
        interfaceC61538a.mo192189n3(conversationId, umid, str);
        return Unit.f159932a;
    }

    /* renamed from: w4 */
    public static final Unit m218981w4(C70227d c70227d, VirtualAgentControlMessageInput message, String umid) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(umid, "umid");
        c70227d.m218989E4(message, umid);
        return Unit.f159932a;
    }

    /* renamed from: A4 */
    public void mo114993A4(@NotNull AbstractC78518i0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC78518i0.UserTyping) {
            C28627g c28627g = this.chatEventUtils;
            if (c28627g == null) {
                Intrinsics.m123828w("chatEventUtils");
                c28627g = null;
            }
            c28627g.m85254g(((AbstractC78518i0.UserTyping) event).getIsUserTyping());
        }
    }

    /* renamed from: B4 */
    public void m218985B4() {
        this.cds.mo192158A0();
        m219006Y3();
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: C1 */
    public void mo218986C1(@NotNull String id4, @NotNull AttachmentData attachmentData, @NotNull InterfaceC35731n tracker) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(attachmentData, "attachmentData");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        m219036s4();
        this.attachmentHandler.m85214f(id4, attachmentData, tracker);
    }

    /* renamed from: C4 */
    public final void m218987C4() {
        this.cds.mo192161F0(true);
        m219026l4();
    }

    /* renamed from: D4 */
    public final InterfaceC84046b2 m218988D4(VirtualAgentControlConversationEventInput event) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new r(event, null), 3, null);
    }

    /* renamed from: E4 */
    public final InterfaceC84046b2 m218989E4(VirtualAgentControlMessageInput message, String umid) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new s(message, umid, null), 3, null);
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: F2 */
    public void mo218990F2() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new j(null), 3, null);
    }

    /* renamed from: F4 */
    public void m218991F4(@NotNull AbstractC46506w0<String> abstractC46506w0) {
        Intrinsics.checkNotNullParameter(abstractC46506w0, "<set-?>");
        this.buildVersion = abstractC46506w0;
    }

    /* renamed from: G4 */
    public void m218992G4(@NotNull ConversationContextInput conversationContextInput) {
        Intrinsics.checkNotNullParameter(conversationContextInput, "<set-?>");
        this.conversationContextInput = conversationContextInput;
    }

    /* renamed from: H4 */
    public void m218993H4(String str) {
        this.duaId = str;
    }

    /* renamed from: I0 */
    public void mo114994I0(@NotNull VirtualAgentControlMessageInput messageInput) {
        Intrinsics.checkNotNullParameter(messageInput, "messageInput");
        if (Intrinsics.m123810e(messageInput.m158927j().m146515a(), "_DEBUG_")) {
            getChatWindowStates().m246542O(true);
            return;
        }
        if (this.cds.mo192182i2().get(this.cds.getActiveConversationId()) != EnumC78540u.f321799e) {
            m219034r4(messageInput);
            return;
        }
        this.cds.mo192179g2(new ClearAllIndicatorEvent(null, null, 3, null));
        if (m219042y4(messageInput.m158926i())) {
            this.cds.mo192161F0(true);
            m218968a4(this, null, 1, null);
        } else {
            this.cds.mo192161F0(true);
            m219007Z3(messageInput);
        }
    }

    /* renamed from: I4 */
    public void m218994I4(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionID = str;
    }

    /* renamed from: J4 */
    public void m218995J4(@NotNull InterfaceC35731n interfaceC35731n) {
        Intrinsics.checkNotNullParameter(interfaceC35731n, "<set-?>");
        this.trackingProvider = interfaceC35731n;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: K0, reason: from getter */
    public C78511f getChatFooterStates() {
        return this.chatFooterStates;
    }

    /* renamed from: K4 */
    public final void m218997K4() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new t(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new u(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new v(null), 3, null);
    }

    /* renamed from: L4 */
    public final void m218998L4(@NotNull C31093a c31093a) {
        Intrinsics.checkNotNullParameter(c31093a, "<set-?>");
        this.vacExperienceApiProxy = c31093a;
    }

    /* renamed from: M4 */
    public final void m218999M4() {
        Integer heartbeatIntervalInMillis;
        VacChatConfigFragment.ChatCapabilities chatCapabilities;
        this.heartbeatTimer = new Timer();
        if (Intrinsics.m123810e(this.cds.getActiveConversationId(), getConversationConfigs().getConversationId())) {
            VacChatConfigFragment chatConfig = getChatWindowStates().getChatConfig();
            VacChatConfigFragment.PresenceConfig presenceConfig = (chatConfig == null || (chatCapabilities = chatConfig.getChatCapabilities()) == null) ? null : chatCapabilities.getPresenceConfig();
            if ((presenceConfig != null ? presenceConfig.getMode() : null) != m35.f195495g || (heartbeatIntervalInMillis = presenceConfig.getHeartbeatIntervalInMillis()) == null) {
                return;
            }
            long jIntValue = heartbeatIntervalInMillis.intValue();
            Timer timer = this.heartbeatTimer;
            if (timer != null) {
                timer.schedule(new w(presenceConfig), 0L, jIntValue);
            }
        }
    }

    /* renamed from: N4 */
    public final void m219000N4() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new x(null), 3, null);
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: Q2 */
    public void mo219001Q2(VacChatConfigFragment.NotificationConfig notificationConfig, @NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        this.cds.mo192176f1(notificationConfig);
        C28633m c28633mMo192185l = this.cds.getMenuSettingsUtil();
        if (c28633mMo192185l != null) {
            c28633mMo192185l.m85287d(appContext, conversationType);
        }
    }

    /* renamed from: W3 */
    public final void m219002W3() {
        if (this._isFirstMessageSent.getValue().booleanValue()) {
            return;
        }
        this._isFirstMessageSent.setValue(Boolean.TRUE);
        if (m219004X3()) {
            String strM85339c = this.viewModelUtility.m85339c("yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX");
            String conversationId = getConversationConfigs().getConversationId();
            if (conversationId != null) {
                InterfaceC61538a.a.m192198b(this.cds, conversationId, strM85339c, strM85339c, null, 8, null);
            }
        }
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: X2 */
    public void mo219003X2(@NotNull ActionSourceData actionSourceData) {
        Intrinsics.checkNotNullParameter(actionSourceData, "actionSourceData");
        this.actionHandler.m192452e(actionSourceData, getChatWindowStates());
        this.actionHandler.m192453f(actionSourceData, getChatWindowStates());
        this.actionHandler.m192454h(actionSourceData, getChatWindowStates(), getTrackingProvider());
    }

    /* renamed from: X3 */
    public final boolean m219004X3() {
        Iterator it = CollectionsKt.m123322Y0(getChatWindowStates().m246555m()).iterator();
        while (it.hasNext()) {
            VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment = ((VirtualAgentControlChatHistoryFragment.Message) it.next()).getVirtualAgentControlMessageSeparatorFragment();
            if (virtualAgentControlMessageSeparatorFragment != null) {
                String primary = virtualAgentControlMessageSeparatorFragment.getPrimary();
                try {
                    ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    if (Intrinsics.m123810e(Instant.parse(primary).atZone(zoneIdSystemDefault).toLocalDate(), LocalDate.now(zoneIdSystemDefault))) {
                        return false;
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return true;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: Y1 */
    public void mo219005Y1(@NotNull Context appContext, @NotNull String conversationType, VacMenuItemAction action) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        m25 eventType = action != null ? action.getEventType() : null;
        if ((eventType == null ? -1 : f.f281220a[eventType.ordinal()]) == 1) {
            this.cds.mo192190o(appContext, conversationType);
        }
    }

    /* renamed from: Y3 */
    public final void m219006Y3() {
        Timer timer = this.heartbeatTimer;
        if (timer != null) {
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.heartbeatTimer;
            if (timer2 != null) {
                timer2.purge();
            }
            this.heartbeatTimer = null;
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(null), 3, null);
        }
    }

    /* renamed from: Z3 */
    public final InterfaceC84046b2 m219007Z3(VirtualAgentControlMessageInput messageInput) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new h(messageInput, null), 3, null);
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: a1 */
    public UploadStatusObserver mo219008a1(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.attachmentHandler.m85220l(id4);
    }

    /* renamed from: b4 */
    public final void m219009b4(boolean fetchHeader) {
        ContextInput contextInput = this.contextInput;
        if (contextInput == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new i(new ChatWindowUIQuery(contextInput, null, AbstractC46506w0.INSTANCE.m146519c(new ConversationContextInput(getConversationContextInput().m162104c(), null, null, getConversationContextInput().m162107f(), null, null, null, 118, null)), fetchHeader, 2, null), null), 3, null);
    }

    /* renamed from: c4 */
    public final void m219010c4() {
        this.reauthCount++;
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(getConversationConfigs().getClientId());
        ContextInput contextInput = this.contextInput;
        if (contextInput == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new k(new VacConfigQuery(abstractC46506w0M146519c, contextInput), null), 3, null);
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: d */
    public DownloadStatusObserver mo219011d(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        m219036s4();
        return this.attachmentHandler.m85216h(id4);
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: d0, reason: from getter */
    public C78508d0 getChatParticipantStates() {
        return this.chatParticipantStates;
    }

    /* renamed from: d4 */
    public final InterfaceC84046b2 m219013d4() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new l(null), 3, null);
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

    /* renamed from: e4 */
    public final InterfaceC84046b2 m219016e4() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new m(null), 3, null);
    }

    @NotNull
    /* renamed from: f4, reason: from getter */
    public final InterfaceC61538a getCds() {
        return this.cds;
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: g0 */
    public void mo219018g0() {
        this.cds.mo192178g1();
    }

    /* renamed from: g4 */
    public final InterfaceC84046b2 m219019g4(Function0<Unit> onSuccess) {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new n(onSuccess, null), 3, null);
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

    @NotNull
    /* renamed from: h4, reason: from getter */
    public final ChatOptions getChatOptions() {
        return this.chatOptions;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: i1, reason: from getter */
    public C78531p getChatWindowStates() {
        return this.chatWindowStates;
    }

    @NotNull
    /* renamed from: i4 */
    public final AbstractC46506w0<ClientContextInput> m219023i4() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String id4 = ZoneId.systemDefault().getId();
        Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
        return companion.m146519c(new ClientContextInput(id4));
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.time.ZonedDateTime] */
    /* renamed from: j4 */
    public final String m219024j4(String dateValue) {
        try {
            return ZonedDateTime.parse(dateValue).withZoneSameInstant(ZoneId.systemDefault()).toLocalDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.getDefault()));
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    /* renamed from: k4 */
    public final InterfaceC5625s0<Boolean> m219025k4() {
        return this.fetchCreateConversationSuccess;
    }

    /* renamed from: l4 */
    public final void m219026l4() {
        if (this.isPaginationEnabled) {
            mo219038u1(AbstractC46506w0.INSTANCE.m146517a());
        } else {
            m219016e4();
        }
    }

    @NotNull
    /* renamed from: m4, reason: from getter */
    public String getSessionID() {
        return this.sessionID;
    }

    @Override // vx2.InterfaceC78517i
    @NotNull
    /* renamed from: n1, reason: from getter */
    public ConversationConfigs getConversationConfigs() {
        return this.conversationConfigs;
    }

    @NotNull
    /* renamed from: n4 */
    public final C31093a m219029n4() {
        C31093a c31093a = this.vacExperienceApiProxy;
        if (c31093a != null) {
            return c31093a;
        }
        Intrinsics.m123828w("vacExperienceApiProxy");
        return null;
    }

    /* renamed from: o4, reason: from getter */
    public final boolean getViewModelInitialized() {
        return this.viewModelInitialized;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.cds.mo192171Y0();
        super.onCleared();
    }

    @Override // py2.InterfaceC61682e
    /* renamed from: p */
    public void mo192457p(InterfaceC61684g router, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (router != null) {
            this.actionHandler.m192455k(router);
        }
        this.actionHandler.m192456l(new q(this));
    }

    /* renamed from: p4 */
    public final void m219031p4() {
        if (this.webSocketCredsPresent) {
            return;
        }
        m219032q4();
    }

    @NotNull
    /* renamed from: q4 */
    public final InterfaceC84046b2 m219032q4() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new p(null), 3, null);
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: r2 */
    public void mo219033r2(@NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (this.chatConfigPresent) {
            return;
        }
        m219019g4(onSuccess);
    }

    /* renamed from: r4 */
    public final void m219034r4(VirtualAgentControlMessageInput messageInput) {
        VacOutboundMessageElementTextData vacOutboundMessageElementTextData;
        String umid = messageInput.getUmid();
        if (umid.length() == 0) {
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            umid = uuidRandomUUID.toString();
            Intrinsics.checkNotNullExpressionValue(umid, "toString(...)");
        }
        VirtualAgentControlMessageInput virtualAgentControlMessageInputM158918b = VirtualAgentControlMessageInput.m158918b(messageInput, null, null, null, null, null, null, null, null, umid, SuggestionResultType.REGION, null);
        String strM146515a = messageInput.m158927j().m146515a();
        if (strM146515a != null) {
            String umid2 = virtualAgentControlMessageInputM158918b.getUmid();
            C78532p0 c78532p0 = C78532p0.f321752a;
            vacOutboundMessageElementTextData = new VacOutboundMessageElementTextData(strM146515a, umid2, null, c78532p0.m246597v(), c78532p0.m246587l(), null, 32, null);
        } else {
            vacOutboundMessageElementTextData = null;
        }
        String conversationId = getConversationConfigs().getConversationId();
        if (conversationId != null && vacOutboundMessageElementTextData != null) {
            this.cds.mo192164J2(conversationId, vacOutboundMessageElementTextData);
        }
        m218989E4(virtualAgentControlMessageInputM158918b, virtualAgentControlMessageInputM158918b.getUmid());
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: s2, reason: from getter */
    public String getDuaId() {
        return this.duaId;
    }

    /* renamed from: s4 */
    public final void m219036s4() {
        String partnerGuid;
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
        String conversationAuth = getConversationConfigs().getConversationAuth();
        if (conversationAuth == null) {
            conversationAuth = "";
        }
        String str2 = this.pointOfSale;
        if (str2 == null) {
            Intrinsics.m123828w("pointOfSale");
            str2 = null;
        }
        String str3 = this.pointOfSale;
        if (str3 == null) {
            Intrinsics.m123828w("pointOfSale");
            str3 = null;
        }
        String conversationId = getConversationConfigs().getConversationId();
        String str4 = str3 + "/vacservice/api/v2" + str + (conversationId != null ? conversationId : "") + AgentHeaderCreator.AGENT_DIVIDER;
        InterfaceC38625d interfaceC38625d = this.fileManager;
        if (interfaceC38625d == null) {
            Intrinsics.m123828w("fileManager");
            interfaceC38625d = null;
        }
        C28638r c28638r2 = this.uriToFileConvertor;
        if (c28638r2 == null) {
            Intrinsics.m123828w("uriToFileConvertor");
            c28638r = null;
        } else {
            c28638r = c28638r2;
        }
        c28621a.m85230v(conversationAuth, str2, str4, interfaceC38625d, c28638r, C4089e1.m18680a(this));
    }

    /* renamed from: t4 */
    public final void m219037t4(@NotNull InterfaceC59117a commonVMComponent, @NotNull InterfaceC74589u telemetry, @NotNull ContextInput contextInput, @NotNull InterfaceC35731n tracking, @NotNull String pointOfSale, @NotNull InterfaceC38625d fileManager, @NotNull C28638r uriToFileConvertor, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(commonVMComponent, "commonVMComponent");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(uriToFileConvertor, "uriToFileConvertor");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        if (this.viewModelInitialized) {
            return;
        }
        this.viewModelInitialized = true;
        m218995J4(tracking);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        m218994I4(uuidRandomUUID.toString());
        m218998L4(C31093a.INSTANCE.m92734a().m92733b(commonVMComponent).m92732a());
        this.contextInput = contextInput;
        this.pointOfSale = pointOfSale;
        this.fileManager = fileManager;
        this.uriToFileConvertor = uriToFileConvertor;
        this.experimentProvider = experimentProvider;
        getChatWindowStates().m246534G(!this.chatOptions.getFetchHeader());
        this.isPaginationEnabled = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322477X0.getId()).isVariant1();
        this.isReAuthenticationEnabled = experimentProvider.resolveExperimentAndLog(EnumC78671a.f322487Z0.getId()).isVariant1();
        C81041b.f334779a.m256329c(getSessionID(), telemetry);
        m219009b4(this.chatOptions.getFetchHeader());
    }

    @Override // vx2.InterfaceC78517i
    /* renamed from: u1 */
    public void mo219038u1(@NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> conversationHistoryAttributes) {
        Intrinsics.checkNotNullParameter(conversationHistoryAttributes, "conversationHistoryAttributes");
        if (this.isPaginationHistoryLoading) {
            return;
        }
        this.isPaginationHistoryLoading = true;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new o(conversationHistoryAttributes, null), 3, null);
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
        m219036s4();
        this.attachmentHandler.m85231w(fileList, new Function1() { // from class: sx2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C70227d.m218977u4(this.f281158d, (VacOutboundMessageElementFileData) obj);
            }
        }, new Function2() { // from class: sx2.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C70227d.m218979v4(this.f281159d, (String) obj, (String) obj2);
            }
        }, new Function2() { // from class: sx2.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C70227d.m218981w4(this.f281160d, (VirtualAgentControlMessageInput) obj, (String) obj2);
            }
        }, id4, tracker);
    }

    @NotNull
    /* renamed from: x4 */
    public final InterfaceC5625s0<Boolean> m219041x4() {
        return this.isActiveConversationSuccess;
    }

    /* renamed from: y4 */
    public final boolean m219042y4(AbstractC46506w0<String> payload) {
        String strM146515a = payload.m146515a();
        if (strM146515a == null) {
            return false;
        }
        AbstractC19433k abstractC19433kM53965D = ((C19435m) new C19427e().m53906l(strM146515a, C19435m.class)).m53965D(CancelUrlParams.intent);
        return Intrinsics.m123810e(abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null, "FAKE_INTENT");
    }

    /* renamed from: z4 */
    public final boolean m219043z4(List<VirtualAgentControlAttributeInput> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((VirtualAgentControlAttributeInput) next).getKey(), "forceNewConversation")) {
                break;
            }
        }
        VirtualAgentControlAttributeInput virtualAgentControlAttributeInput = (VirtualAgentControlAttributeInput) next;
        if (virtualAgentControlAttributeInput != null) {
            return C41405k.m130398A(virtualAgentControlAttributeInput.getValue(), InterfaceC20301b.a.f69438p, true);
        }
        return true;
    }
}

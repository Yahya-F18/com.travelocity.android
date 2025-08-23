package px2;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import com.vacsdk.vacwebsocket.model.Message;
import com.vacsdk.vacwebsocket.model.MessageData;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import fz2.C28629i;
import fz2.C28631k;
import fz2.C28633m;
import fz2.C28640t;
import fz2.C28644x;
import fz2.VacOutboundMessageElementFileData;
import fz2.VacOutboundMessageElementTextData;
import gz2.C31120b;
import gz2.InterfaceC31119a;
import io.ably.lib.transport.Defaults;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.f50;
import org.jetbrains.annotations.NotNull;
import p618te.VacChatConfigFragment;
import p618te.VacQuickReplyItem;
import p618te.VirtualAgentControlFileItemFragment;
import p618te.VirtualAgentControlInboundMessageFragment;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlInboundTextMessageFragment;
import p618te.VirtualAgentControlMessageSeparatorFragment;
import p618te.VirtualAgentControlOutboundFileMessageElementFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;
import p618te.VirtualAgentControlOutboundTextMessageElementFragment;
import p699wb.ActiveConversationQuery;
import p699wb.VirtualAgentControlChatbotPopupQuery;
import p699wb.VirtualAgentControlCoachmarkQuery;
import p760y0.SnapshotStateList;
import qx2.C63360b;
import qx2.C63361c;
import qx2.C63368j;
import re.VirtualAgentControlChatHistoryFragment;
import rx2.C66729a;
import vx2.AbstractC78544y;
import vx2.C78511f;
import vx2.ClearAllIndicatorEvent;
import vx2.EnumC78540u;
import vx2.InboundMsgData;
import vx2.ParticipantData;
import vx2.TypingIndicatorEvent;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012JK\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001c2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010.J7\u00100\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001cH\u0016¢\u0006\u0004\b0\u00101J5\u00106\u001a\u00020\u00102\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001022\u0006\u00105\u001a\u0002032\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u001c082\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u000e\u0010<\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?082\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010;J!\u0010B\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bB\u0010CJ-\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u001c0E2\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010D\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bF\u0010GJ#\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u001c0E2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010JJ%\u0010L\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010K\u001a\b\u0012\u0004\u0012\u0002030\u001cH\u0016¢\u0006\u0004\bL\u0010>J\u001f\u0010O\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u001f\u0010S\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ'\u0010W\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020U\u0018\u00010\u001cH\u0016¢\u0006\u0004\bW\u0010>J+\u0010Y\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010X\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bY\u0010\"J\u000f\u0010Z\u001a\u00020\u0010H\u0016¢\u0006\u0004\bZ\u0010\u0012J\u001f\u0010]\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\u0007H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u0007H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0010H\u0016¢\u0006\u0004\ba\u0010\u0012J\u000f\u0010b\u001a\u00020\u0010H\u0016¢\u0006\u0004\bb\u0010\u0012J\u000f\u0010c\u001a\u00020\tH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\u00102\u0006\u0010e\u001a\u00020\tH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0010H\u0016¢\u0006\u0004\bh\u0010\u0012J\u0019\u0010k\u001a\u00020\u00102\b\u0010j\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bk\u0010lJ\u0019\u0010o\u001a\u00020\u00102\b\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020\u00102\u0006\u0010q\u001a\u00020\u0007H\u0016¢\u0006\u0004\br\u0010`J\u001f\u0010v\u001a\u00020\u00102\u0006\u0010t\u001a\u00020s2\u0006\u0010u\u001a\u00020\u0007H\u0016¢\u0006\u0004\bv\u0010wJ\u0017\u0010z\u001a\u00020\u00102\u0006\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00102\u0006\u0010|\u001a\u00020\tH\u0016¢\u0006\u0004\b}\u0010gJ\u001a\u0010\u0080\u0001\u001a\u00020\u00102\u0006\u0010\u007f\u001a\u00020~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0005\b\u0082\u0001\u0010`J\u0011\u0010\u0083\u0001\u001a\u00020\u0010H\u0014¢\u0006\u0005\b\u0083\u0001\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R>\u0010\u008f\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u00070\u0087\u00010\u0086\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R>\u0010\u0093\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u00070\u0087\u00010\u0086\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u008a\u0001\u001a\u0006\b\u0091\u0001\u0010\u008c\u0001\"\u0006\b\u0092\u0001\u0010\u008e\u0001R;\u0010\u009a\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0094\u0001088\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\bB\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R0\u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u0001088\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u0095\u0001\u001a\u0006\b\u009d\u0001\u0010\u0097\u0001\"\u0006\b\u009e\u0001\u0010\u0099\u0001R.\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020~088\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\bF\u0010\u0095\u0001\u001a\u0006\b \u0001\u0010\u0097\u0001\"\u0006\b¡\u0001\u0010\u0099\u0001R,\u0010ª\u0001\u001a\u0005\u0018\u00010£\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R&\u0010°\u0001\u001a\t\u0012\u0004\u0012\u00020~0«\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R'\u0010´\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b¦\u0001\u0010±\u0001\u001a\u0005\b²\u0001\u0010d\"\u0005\b³\u0001\u0010gR8\u0010º\u0001\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u001c080µ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R4\u0010¼\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010?080µ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010·\u0001\u001a\u0006\b»\u0001\u0010¹\u0001R7\u0010¾\u0001\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u001c080µ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bv\u0010·\u0001\u001a\u0006\b½\u0001\u0010¹\u0001R7\u0010Ä\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030¿\u00010µ\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010·\u0001\u001a\u0006\bÁ\u0001\u0010¹\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R0\u0010Æ\u0001\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u001c080µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010·\u0001R*\u0010Ì\u0001\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0005\bË\u0001\u0010`R*\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÍ\u0001\u0010È\u0001\u001a\u0006\bÎ\u0001\u0010Ê\u0001\"\u0005\bÏ\u0001\u0010`R\u0017\u0010Ó\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\br\u0010Ò\u0001R\u0018\u0010×\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R1\u0010Þ\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00070Ø\u0001j\t\u0012\u0004\u0012\u00020\u0007`Ù\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Û\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R*\u0010ä\u0001\u001a\u0004\u0018\u00010i8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0005\bã\u0001\u0010lR)\u0010æ\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00070Ø\u0001j\t\u0012\u0004\u0012\u00020\u0007`Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010Û\u0001R3\u0010î\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010è\u00010ç\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bé\u0001\u0010ë\u0001\"\u0006\bì\u0001\u0010í\u0001R\u001a\u0010ò\u0001\u001a\u00030ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0019\u0010ô\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010±\u0001R\u0018\u0010ø\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0018\u0010y\u001a\u00020x8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R'\u0010ü\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bû\u0001\u0010±\u0001\u001a\u0005\bü\u0001\u0010d\"\u0005\bÚ\u0001\u0010gR'\u0010\u0080\u0002\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bý\u0001\u0010±\u0001\u001a\u0005\bþ\u0001\u0010d\"\u0005\bÿ\u0001\u0010gR\u0019\u0010\u0082\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010±\u0001¨\u0006\u0083\u0002"}, m122960d2 = {"Lpx2/c;", "Landroidx/lifecycle/d1;", "Lpx2/a;", "Lgz2/a;", "realTimeDataSource", "<init>", "(Lgz2/a;)V", "", "jsonString", "", "A3", "(Ljava/lang/String;)Z", "participantId", "participantType", "J3", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "D3", "()V", "Lvx2/x;", "inboundMessage", "t3", "(Lvx2/x;)V", "F3", "E3", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantEventMarker", "timeStamp", "", "bold", "K3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "messageId", "M3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eventId", "Lcom/vacsdk/vacwebsocket/model/MessageData;", "messageData", "B3", "(Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageData;)V", "Lcom/vacsdk/vacwebsocket/model/Message;", GrowthMobileProviderImpl.MESSAGE, "C3", "(Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Message;Ljava/lang/String;)V", "Lte/z3;", "H2", "(Ljava/lang/String;)Ljava/util/List;", "separatorData", "y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Ly0/v;", "Lre/pg0$a;", "list", ModuleResponse.JSON_PROPERTY_ELEMENT, "L3", "(Ly0/v;Lre/pg0$a;Ljava/lang/String;Ljava/lang/String;)V", "Law3/e0;", "Lwb/o1$a;", "M2", "(Ljava/lang/String;)Law3/e0;", "chatBotPopList", "m0", "(Ljava/lang/String;Ljava/util/List;)V", "Lwb/p1$d;", "k2", "virtualAgentControlCoachMark", "g", "(Ljava/lang/String;Lwb/p1$d;)V", "isSameChat", "Law3/s0;", "i", "(Ljava/lang/String;Ljava/lang/Boolean;)Law3/s0;", "Lvx2/c0;", "x2", "(Ljava/lang/String;)Law3/s0;", "conversation", "D2", "Lfz2/v;", "outboundMessage", "J2", "(Ljava/lang/String;Lfz2/v;)V", "Lfz2/u;", "outboundMessageElement", "j1", "(Ljava/lang/String;Lfz2/u;)V", "Lwb/b$e;", "participants", "E0", "status", "n3", "g1", "token", "subscriptionId", "l2", "(Ljava/lang/String;Ljava/lang/String;)V", "h0", "(Ljava/lang/String;)V", "A0", "T0", "F1", "()Z", "value", "F0", "(Z)V", "Y0", "Lte/y1$b;", "chatCapabilities", "b2", "(Lte/y1$b;)V", "Lte/y1$c;", "notificationConfig", "f1", "(Lte/y1$c;)V", "author", "t", "Landroid/content/Context;", "appContext", "conversationType", "o", "(Landroid/content/Context;Ljava/lang/String;)V", "Lvx2/f;", "chatFooterStates", "V", "(Lvx2/f;)V", "notificationSound", "L1", "Lvx2/y;", "indicatorStatus", "g2", "(Lvx2/y;)V", "s3", "onCleared", "d", "Lgz2/a;", "Law3/i0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "e", "Law3/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/i0;", "setWebSocketChannelState", "(Law3/i0;)V", "webSocketChannelState", PhoneLaunchActivity.TAG, "b", "setWebSocketConnectionState", "webSocketConnectionState", "", "Law3/e0;", "x3", "()Law3/e0;", "setMessageParamsState", "(Law3/e0;)V", "messageParamsState", "", "h", "n", "setWeSocketDisonnectTimeState", "weSocketDisonnectTimeState", "e1", "setTypingIndicatorState", "typingIndicatorState", "Lfz2/m;", "j", "Lfz2/m;", "l", "()Lfz2/m;", "H3", "(Lfz2/m;)V", "menuSettingsUtil", "", "k", "Ljava/util/List;", "u3", "()Ljava/util/List;", "activeIndicatorList", "Z", "z3", "I3", "webSocketConnected", "", "m", "Ljava/util/Map;", "getVacChatBotPopList$virtual_agent_productionRelease", "()Ljava/util/Map;", "vacChatBotPopList", "getVacChatCoachMark$virtual_agent_productionRelease", "vacChatCoachMark", "y3", "participantMap", "Lvx2/u;", "p", "i2", "setConversationMap", "(Ljava/util/Map;)V", "conversationMap", "q", "_messageMap", "r", "Ljava/lang/String;", "Q", "()Ljava/lang/String;", "G3", "activeConversationId", "s", "v3", "setCurrentAuthor$virtual_agent_productionRelease", "currentAuthor", "Lfz2/t;", "Lfz2/t;", "updater", "Lfz2/x;", "u", "Lfz2/x;", "convertorUtil", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", Defaults.ABLY_VERSION_PARAM, "Ljava/util/HashSet;", "w3", "()Ljava/util/HashSet;", "messageIDSet", "w", "Lte/y1$b;", "getVacChatCapabilities$virtual_agent_productionRelease", "()Lte/y1$b;", "setVacChatCapabilities$virtual_agent_productionRelease", "vacChatCapabilities", "x", "unreadMessageSet", "Law3/d0;", "", "y", "Law3/d0;", "()Law3/d0;", "setConversationReadEvent", "(Law3/d0;)V", "conversationReadEvent", "Lfz2/k;", "z", "Lfz2/k;", "inboundMessagesQueue", "A", "enqueue", "Lfz2/i;", "B", "Lfz2/i;", "footerUtil", "C", "Lvx2/f;", "D", "isSendInitialPromptMessageCalled", "E", "M0", "q1", "isSkipWelcomeMessage", "F", "shouldPlayNotificationSound", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: px2.c */
/* loaded from: classes2.dex */
public final class C61540c extends AbstractC4086d1 implements InterfaceC61538a {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean enqueue;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final C28629i footerUtil;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public C78511f chatFooterStates;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isSendInitialPromptMessageCalled;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isSkipWelcomeMessage;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean shouldPlayNotificationSound;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC31119a realTimeDataSource;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5605i0<? extends Pair<? extends VacWebsocketType, String>> webSocketChannelState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5605i0<? extends Pair<? extends VacWebsocketType, String>> webSocketConnectionState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Map<String, String>> messageParamsState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Integer> weSocketDisonnectTimeState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AbstractC78544y> typingIndicatorState;

    /* renamed from: j, reason: from kotlin metadata */
    public C28633m menuSettingsUtil;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC78544y> activeIndicatorList;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean webSocketConnected;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>>> vacChatBotPopList;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark>> vacChatCoachMark;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC5597e0<List<ParticipantData>>> participantMap;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public Map<String, EnumC78540u> conversationMap;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>>> _messageMap;

    /* renamed from: r, reason: from kotlin metadata */
    public String activeConversationId;

    /* renamed from: s, reason: from kotlin metadata */
    public String currentAuthor;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C28640t updater;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C28644x convertorUtil;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final HashSet<String> messageIDSet;

    /* renamed from: w, reason: from kotlin metadata */
    public VacChatConfigFragment.ChatCapabilities vacChatCapabilities;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final HashSet<String> unreadMessageSet;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5595d0<Object> conversationReadEvent;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public C28631k inboundMessagesQueue;

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$1", m123675f = "ConversationDataSourceImpl.kt", m123676l = {130}, m123677m = "invokeSuspend")
    /* renamed from: px2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244710d;

        /* compiled from: ConversationDataSourceImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: px2.c$a$a, reason: collision with other inner class name */
        public static final class C90054a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C61540c f244712d;

            /* compiled from: ConversationDataSourceImpl.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: px2.c$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90055a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f244713a;

                static {
                    int[] iArr = new int[VacWebsocketType.values().length];
                    try {
                        iArr[VacWebsocketType.VAC_CHANNEL_ATTACHED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[VacWebsocketType.VAC_CHANNEL_FAILED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f244713a = iArr;
                }
            }

            public C90054a(C61540c c61540c) {
                this.f244712d = c61540c;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends VacWebsocketType, String> pair, Continuation<? super Unit> continuation) {
                int i14 = C90055a.f244713a[pair.m122970e().ordinal()];
                if (i14 == 1) {
                    this.f244712d.m192211I3(true);
                } else if (i14 == 2) {
                    System.out.println((Object) "vac: from channel");
                } else if (i14 == 3) {
                    this.f244712d.m192211I3(false);
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244710d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Pair<VacWebsocketType, String>> interfaceC5605i0Mo192172a = C61540c.this.mo192172a();
                C90054a c90054a = new C90054a(C61540c.this);
                this.f244710d = 1;
                if (interfaceC5605i0Mo192172a.collect(c90054a, this) == objM68194g) {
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

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$2", m123675f = "ConversationDataSourceImpl.kt", m123676l = {150}, m123677m = "invokeSuspend")
    /* renamed from: px2.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244714d;

        /* compiled from: ConversationDataSourceImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: px2.c$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C61540c f244716d;

            /* compiled from: ConversationDataSourceImpl.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: px2.c$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90056a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f244717a;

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
                    f244717a = iArr;
                }
            }

            public a(C61540c c61540c) {
                this.f244716d = c61540c;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends VacWebsocketType, String> pair, Continuation<? super Unit> continuation) {
                int i14 = C90056a.f244717a[pair.m122970e().ordinal()];
                if (i14 == 1) {
                    this.f244716d.m192211I3(true);
                } else if (i14 == 2 || i14 == 3) {
                    this.f244716d.m192211I3(false);
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244714d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Pair<VacWebsocketType, String>> interfaceC5605i0Mo192173b = C61540c.this.mo192173b();
                a aVar = new a(C61540c.this);
                this.f244714d = 1;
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

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$3", m123675f = "ConversationDataSourceImpl.kt", m123676l = {165}, m123677m = "invokeSuspend")
    /* renamed from: px2.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244718d;

        /* compiled from: ConversationDataSourceImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: px2.c$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C61540c f244720d;

            public a(C61540c c61540c) {
                this.f244720d = c61540c;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(CPCEEvent cPCEEvent, Continuation<? super Unit> continuation) {
                if (this.f244720d._messageMap.containsKey(cPCEEvent.getConversationId())) {
                    C61540c c61540c = this.f244720d;
                    C63360b.m197040a(c61540c, cPCEEvent, c61540c.getCurrentAuthor(), this.f244720d.getActiveConversationId());
                }
                return Unit.f159932a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244718d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<CPCEEvent> interfaceC5604iMo92799f = C61540c.this.realTimeDataSource.mo92799f();
                a aVar = new a(C61540c.this);
                this.f244718d = 1;
                if (interfaceC5604iMo92799f.collect(aVar, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$4", m123675f = "ConversationDataSourceImpl.kt", m123676l = {173}, m123677m = "invokeSuspend")
    /* renamed from: px2.c$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244721d;

        /* compiled from: ConversationDataSourceImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: px2.c$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C61540c f244723d;

            public a(C61540c c61540c) {
                this.f244723d = c61540c;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(CPCEEvent cPCEEvent, Continuation<? super Unit> continuation) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                MessageData data;
                Map<String, String> params;
                Object objEmit;
                MessageData data2;
                VirtualAgentControlInboundTextMessageFragment.Metadata metadata;
                VirtualAgentControlInboundTextMessageFragment.OnVirtualAgentControlMessageMetadata onVirtualAgentControlMessageMetadata;
                Message message = cPCEEvent.getMessage();
                if (message != null && (data2 = message.getData()) != null) {
                    C61540c c61540c = this.f244723d;
                    VirtualAgentControlInboundTextMessageFragment virtualAgentControlInboundTextMessageFragmentM197041a = C63361c.m197041a(cPCEEvent);
                    if ((virtualAgentControlInboundTextMessageFragmentM197041a == null || (metadata = virtualAgentControlInboundTextMessageFragmentM197041a.getMetadata()) == null || (onVirtualAgentControlMessageMetadata = metadata.getOnVirtualAgentControlMessageMetadata()) == null) ? false : Intrinsics.m123810e(onVirtualAgentControlMessageMetadata.getIsActivityIndicatorMessage(), Boxing.m123669a(true))) {
                        C63361c.m197042b(c61540c, cPCEEvent);
                    } else {
                        c61540c.m192204B3(cPCEEvent.getConversationId(), cPCEEvent.getEventId(), data2);
                    }
                }
                Message message2 = cPCEEvent.getMessage();
                return (message2 == null || (data = message2.getData()) == null || (params = data.getParams()) == null || (objEmit = this.f244723d.m192221x3().emit(params, continuation)) != C23268a.m68194g()) ? Unit.f159932a : objEmit;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244721d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<CPCEEvent> interfaceC5604iMo92796c = C61540c.this.realTimeDataSource.mo92796c();
                a aVar = new a(C61540c.this);
                this.f244721d = 1;
                if (interfaceC5604iMo92796c.collect(aVar, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$5", m123675f = "ConversationDataSourceImpl.kt", m123676l = {190}, m123677m = "invokeSuspend")
    /* renamed from: px2.c$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244724d;

        /* compiled from: ConversationDataSourceImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: px2.c$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C61540c f244726d;

            public a(C61540c c61540c) {
                this.f244726d = c61540c;
            }

            @Override // aw3.InterfaceC5606j
            public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                this.f244726d.m192207E3();
                return Unit.f159932a;
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244724d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Object> interfaceC5595d0M85280g = C61540c.this.inboundMessagesQueue.m85280g();
                a aVar = new a(C61540c.this);
                this.f244724d = 1;
                if (interfaceC5595d0M85280g.collect(aVar, this) == objM68194g) {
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

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$connectDataSource$1", m123675f = "ConversationDataSourceImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: px2.c$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244727d;

        /* renamed from: f */
        public final /* synthetic */ String f244729f;

        /* renamed from: g */
        public final /* synthetic */ String f244730g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f244729f = str;
            this.f244730g = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new f(this.f244729f, this.f244730g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244727d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!C61540c.this.m192223z3()) {
                C61540c.this.realTimeDataSource.mo92797d(this.f244729f);
                C61540c.this.realTimeDataSource.mo92798e(this.f244730g);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.chatwrapper.cds.ConversationDataSourceImpl$sendMessageReceivedEvent$1", m123675f = "ConversationDataSourceImpl.kt", m123676l = {679, 584}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: px2.c$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f244731d;

        /* renamed from: e */
        public Object f244732e;

        /* renamed from: f */
        public int f244733f;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C61540c.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC35699a interfaceC35699aM106817b;
            C61540c c61540c;
            Throwable th4;
            InterfaceC35699a interfaceC35699a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244733f;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    interfaceC35699aM106817b = C35705g.m106817b(false, 1, null);
                    c61540c = C61540c.this;
                    this.f244731d = interfaceC35699aM106817b;
                    this.f244732e = c61540c;
                    this.f244733f = 1;
                    if (interfaceC35699aM106817b.mo106785d(null, this) != objM68194g) {
                    }
                    return objM68194g;
                }
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC35699a = (InterfaceC35699a) this.f244731d;
                    try {
                        ResultKt.m122984b(obj);
                        Unit unit = Unit.f159932a;
                        interfaceC35699a.mo106786e(null);
                        return Unit.f159932a;
                    } catch (Throwable th5) {
                        th4 = th5;
                        interfaceC35699a.mo106786e(null);
                        throw th4;
                    }
                }
                c61540c = (C61540c) this.f244732e;
                InterfaceC35699a interfaceC35699a2 = (InterfaceC35699a) this.f244731d;
                ResultKt.m122984b(obj);
                interfaceC35699aM106817b = interfaceC35699a2;
                InterfaceC5595d0<Object> interfaceC5595d0Mo192195y = c61540c.mo192195y();
                this.f244731d = interfaceC35699aM106817b;
                this.f244732e = null;
                this.f244733f = 2;
                if (interfaceC5595d0Mo192195y.emit(null, this) != objM68194g) {
                    interfaceC35699a = interfaceC35699aM106817b;
                    Unit unit2 = Unit.f159932a;
                    interfaceC35699a.mo106786e(null);
                    return Unit.f159932a;
                }
                return objM68194g;
            } catch (Throwable th6) {
                InterfaceC35699a interfaceC35699a3 = interfaceC35699aM106817b;
                th4 = th6;
                interfaceC35699a = interfaceC35699a3;
                interfaceC35699a.mo106786e(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C61540c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: A0 */
    public void mo192158A0() {
        if (this.webSocketConnected) {
            this.realTimeDataSource.disconnect();
            this.webSocketConnected = false;
        }
    }

    /* renamed from: A3 */
    public final boolean m192203A3(String jsonString) {
        return (StringsKt.m130301U(jsonString, "tripUpdated", false, 2, null) || StringsKt.m130301U(jsonString, "tripCreated", false, 2, null)) ? false : true;
    }

    /* renamed from: B3 */
    public final void m192204B3(@NotNull String conversationId, @NotNull String eventId, @NotNull MessageData messageData) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        InboundMsgData inboundMsgDataM85341a;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(messageData, "messageData");
        if (messageData.getText() == null) {
            return;
        }
        if (Intrinsics.m123810e(conversationId, getActiveConversationId())) {
            this.footerUtil.m85266b(this.chatFooterStates, messageData);
        }
        if (getIsSkipWelcomeMessage()) {
            mo192191q1(false);
            mo192175e1().setValue(new TypingIndicatorEvent(false, eventId, this.currentAuthor, null, 8, null));
            return;
        }
        if (!m192203A3(messageData.getText()) || (inboundMsgDataM85341a = this.convertorUtil.m85341a(conversationId, messageData)) == null) {
            return;
        }
        if (Intrinsics.m123810e(conversationId, getActiveConversationId()) && this.enqueue) {
            if (this.shouldPlayNotificationSound) {
                m192206D3();
            }
            this.inboundMessagesQueue.m85275b(inboundMsgDataM85341a);
            mo192175e1().setValue(new TypingIndicatorEvent(false, eventId, this.currentAuthor, null, 8, null));
            return;
        }
        if (this._messageMap.containsKey(conversationId)) {
            if (this.shouldPlayNotificationSound) {
                m192206D3();
            }
            m192217t3(inboundMsgDataM85341a);
            if (Intrinsics.m123810e(getActiveConversationId(), conversationId)) {
                mo192175e1().setValue(new TypingIndicatorEvent(false, eventId, this.currentAuthor, null, 8, null));
            }
        }
    }

    /* renamed from: C3 */
    public final void m192205C3(@NotNull String messageId, @NotNull Message message, @NotNull String conversationId) {
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM167634u = (interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null) ? null : C53493s2.m167634u(value);
        Intrinsics.m123813h(snapshotStateListM167634u, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList<com.bex.graphqlmodels.fragment.VirtualAgentControlChatHistoryFragment.Message>");
        m192216s3(messageId);
        if (Intrinsics.m123810e(message.getData().getMessageType(), "TEXT")) {
            this.updater.m85318j(snapshotStateListM167634u, message.getData().getText());
        } else if (Intrinsics.m123810e(message.getData().getMessageType(), "FILE")) {
            this.updater.m85317i(snapshotStateListM167634u, message.getData().getText());
        }
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e02 = this._messageMap.get(conversationId);
        if (interfaceC5597e02 != null) {
            while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), snapshotStateListM167634u)) {
            }
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: D2 */
    public void mo192159D2(@NotNull String conversationId, @NotNull List<VirtualAgentControlChatHistoryFragment.Message> conversation) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.messageIDSet.addAll(this.convertorUtil.m85348h(conversation));
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        if (interfaceC5597e0 != null) {
            while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), conversation)) {
            }
        }
        mo192169T0();
    }

    /* renamed from: D3 */
    public final void m192206D3() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        C28633m menuSettingsUtil;
        C28633m menuSettingsUtil2 = getMenuSettingsUtil();
        if (menuSettingsUtil2 == null || !menuSettingsUtil2.getEnableSound() || (menuSettingsUtil = getMenuSettingsUtil()) == null) {
            return;
        }
        menuSettingsUtil.m85286c();
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: E0 */
    public void mo192160E0(@NotNull String conversationId, List<ActiveConversationQuery.Participant> participants) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C63368j.m197056i(this, conversationId, participants);
    }

    /* renamed from: E3 */
    public final void m192207E3() {
        String timestamp;
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        InboundMsgData inboundMsgDataM85279f = this.inboundMessagesQueue.m85279f();
        while (inboundMsgDataM85279f != null) {
            String activeConversationId = getActiveConversationId();
            if (activeConversationId == null || activeConversationId.length() == 0) {
                break;
            }
            if (inboundMsgDataM85279f.getInboundMsg().getVirtualAgentControlInboundMessageGroupFragment() != null) {
                m192217t3(inboundMsgDataM85279f);
            }
            VirtualAgentControlMessageSeparatorFragment virtualAgentControlMessageSeparatorFragment = inboundMsgDataM85279f.getInboundMsg().getVirtualAgentControlMessageSeparatorFragment();
            if (virtualAgentControlMessageSeparatorFragment != null && (timestamp = virtualAgentControlMessageSeparatorFragment.getTimestamp()) != null) {
                InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(inboundMsgDataM85279f.getConversationId());
                m192214L3((interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null) ? null : C53493s2.m167634u(value), inboundMsgDataM85279f.getInboundMsg(), inboundMsgDataM85279f.getConversationId(), timestamp);
            }
            this.inboundMessagesQueue.m85277d();
            inboundMsgDataM85279f = this.inboundMessagesQueue.m85279f();
        }
        mo192161F0(false);
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: F0 */
    public void mo192161F0(boolean value) {
        this.enqueue = value;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: F1, reason: from getter */
    public boolean getWebSocketConnected() {
        return this.webSocketConnected;
    }

    /* renamed from: F3 */
    public final void m192208F3() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new g(null), 3, null);
    }

    /* renamed from: G3 */
    public void m192209G3(String str) {
        this.activeConversationId = str;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: H2 */
    public List<VacQuickReplyItem> mo192163H2(@NotNull String conversationId) {
        List<VacQuickReplyItem> listM85349i;
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        VirtualAgentControlChatHistoryFragment.Message message;
        VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment;
        List<VirtualAgentControlInboundMessageGroupFragment.Message> listM225506b;
        VirtualAgentControlInboundMessageGroupFragment.Message message2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        VirtualAgentControlInboundMessageFragment virtualAgentControlInboundMessageFragment = (interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null || (message = (VirtualAgentControlChatHistoryFragment.Message) CollectionsKt.m123306I0(value)) == null || (virtualAgentControlInboundMessageGroupFragment = message.getVirtualAgentControlInboundMessageGroupFragment()) == null || (listM225506b = virtualAgentControlInboundMessageGroupFragment.m225506b()) == null || (message2 = (VirtualAgentControlInboundMessageGroupFragment.Message) CollectionsKt.m123306I0(listM225506b)) == null) ? null : message2.getVirtualAgentControlInboundMessageFragment();
        return (virtualAgentControlInboundMessageFragment == null || (listM85349i = this.convertorUtil.m85349i(virtualAgentControlInboundMessageFragment)) == null) ? C41063f.m123527n() : listM85349i;
    }

    /* renamed from: H3 */
    public void m192210H3(C28633m c28633m) {
        this.menuSettingsUtil = c28633m;
    }

    /* renamed from: I3 */
    public final void m192211I3(boolean z14) {
        this.webSocketConnected = z14;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: J2 */
    public void mo192164J2(@NotNull String conversationId, @NotNull VacOutboundMessageElementTextData outboundMessage) {
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(outboundMessage, "outboundMessage");
        this.messageIDSet.add(outboundMessage.getMessageId());
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM167634u = (interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null) ? null : C53493s2.m167634u(value);
        C28640t c28640t = this.updater;
        Intrinsics.m123813h(snapshotStateListM167634u, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList<com.bex.graphqlmodels.fragment.VirtualAgentControlChatHistoryFragment.Message>");
        c28640t.m85316h(snapshotStateListM167634u, outboundMessage);
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e02 = this._messageMap.get(conversationId);
        if (interfaceC5597e02 != null) {
            while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), snapshotStateListM167634u)) {
            }
        }
    }

    /* renamed from: J3 */
    public final boolean m192212J3(String participantId, String participantType) {
        String str;
        List<f50> listM226370e;
        VacChatConfigFragment.ChatCapabilities chatCapabilities = this.vacChatCapabilities;
        Boolean showParticipantEventMarker = chatCapabilities != null ? chatCapabilities.getShowParticipantEventMarker() : null;
        f50 f50VarValueOf = participantType != null ? f50.valueOf(participantType) : null;
        VacChatConfigFragment.ChatCapabilities chatCapabilities2 = this.vacChatCapabilities;
        return Intrinsics.m123810e(showParticipantEventMarker, Boolean.TRUE) && ((chatCapabilities2 == null || (listM226370e = chatCapabilities2.m226370e()) == null) ? false : CollectionsKt.m123339k0(listM226370e, f50VarValueOf)) && (str = this.currentAuthor) != null && !Intrinsics.m123810e(str, participantId);
    }

    /* renamed from: K3 */
    public final void m192213K3(@NotNull String conversationId, String participantId, @NotNull String participantEventMarker, @NotNull String timeStamp, List<String> bold, String participantType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(participantEventMarker, "participantEventMarker");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        if (m192212J3(participantId, participantType)) {
            if (!Intrinsics.m123810e(getActiveConversationId(), conversationId) || !this.enqueue) {
                mo192196y0(conversationId, participantEventMarker, timeStamp, bold);
            } else {
                this.inboundMessagesQueue.m85275b(new InboundMsgData(this.convertorUtil.m85344d(participantEventMarker, timeStamp, bold), null, "", conversationId, 2, null));
            }
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: L1 */
    public void mo192165L1(boolean notificationSound) {
        this.shouldPlayNotificationSound = notificationSound;
    }

    /* renamed from: L3 */
    public final void m192214L3(SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> list, @NotNull VirtualAgentControlChatHistoryFragment.Message element, @NotNull String conversationId, @NotNull String timeStamp) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        if (list != null) {
            this.updater.m85310b(list, element, timeStamp);
            InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
            if (interfaceC5597e0 != null) {
                while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), list)) {
                }
            }
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: M0, reason: from getter */
    public boolean getIsSkipWelcomeMessage() {
        return this.isSkipWelcomeMessage;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: M2 */
    public InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>> mo192167M2(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>>> map = this.vacChatBotPopList;
        InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC5597e0M25784a = map.get(conversationId);
        if (interfaceC5597e0M25784a == null) {
            interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        return interfaceC5597e0M25784a;
    }

    /* renamed from: M3 */
    public final void m192215M3(@NotNull String conversationId, @NotNull String messageId, @NotNull String timeStamp) {
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM167634u = (interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null) ? null : C53493s2.m167634u(value);
        if (snapshotStateListM167634u != null) {
            this.updater.m85321n(snapshotStateListM167634u, messageId, timeStamp);
            InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e02 = this._messageMap.get(conversationId);
            if (interfaceC5597e02 != null) {
                while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), snapshotStateListM167634u)) {
                }
            }
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: Q, reason: from getter */
    public String getActiveConversationId() {
        return this.activeConversationId;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: T0 */
    public void mo192169T0() {
        this.inboundMessagesQueue.m85278e();
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: V */
    public void mo192170V(@NotNull C78511f chatFooterStates) {
        Intrinsics.checkNotNullParameter(chatFooterStates, "chatFooterStates");
        this.chatFooterStates = chatFooterStates;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: Y0 */
    public void mo192171Y0() {
        m192209G3(null);
        mo192161F0(true);
        this.inboundMessagesQueue.m85276c();
        mo192179g2(new ClearAllIndicatorEvent(null, null, 3, null));
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: a */
    public InterfaceC5605i0<Pair<VacWebsocketType, String>> mo192172a() {
        return this.webSocketChannelState;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: b */
    public InterfaceC5605i0<Pair<VacWebsocketType, String>> mo192173b() {
        return this.webSocketConnectionState;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: b2 */
    public void mo192174b2(VacChatConfigFragment.ChatCapabilities chatCapabilities) {
        this.vacChatCapabilities = chatCapabilities;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: e1 */
    public InterfaceC5597e0<AbstractC78544y> mo192175e1() {
        return this.typingIndicatorState;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: f1 */
    public void mo192176f1(VacChatConfigFragment.NotificationConfig notificationConfig) {
        m192210H3(new C28633m(notificationConfig));
        C28633m menuSettingsUtil = getMenuSettingsUtil();
        if (menuSettingsUtil != null) {
            menuSettingsUtil.m85285b();
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: g */
    public void mo192177g(@NotNull String conversationId, VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark virtualAgentControlCoachMark) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark>> map = this.vacChatCoachMark;
        InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC5597e0M25784a = map.get(conversationId);
        if (interfaceC5597e0M25784a == null) {
            interfaceC5597e0M25784a = C5629u0.m25784a(null);
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC5597e0 = interfaceC5597e0M25784a;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), virtualAgentControlCoachMark)) {
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: g1 */
    public void mo192178g1() {
        this.realTimeDataSource.forceConnect();
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: g2 */
    public void mo192179g2(@NotNull AbstractC78544y indicatorStatus) {
        Intrinsics.checkNotNullParameter(indicatorStatus, "indicatorStatus");
        mo192175e1().setValue(indicatorStatus);
        if (indicatorStatus instanceof ClearAllIndicatorEvent) {
            this.activeIndicatorList.clear();
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: h0 */
    public void mo192180h0(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.realTimeDataSource.updateAuthToken(token);
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: i */
    public InterfaceC5625s0<List<VirtualAgentControlChatHistoryFragment.Message>> mo192181i(@NotNull String conversationId, Boolean isSameChat) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (Intrinsics.m123810e(isSameChat, Boolean.TRUE) && getActiveConversationId() != null) {
            Map<String, InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>>> map = this._messageMap;
            InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0M25784a = map.get(getActiveConversationId());
            if (interfaceC5597e0M25784a == null) {
                interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
            }
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        m192209G3(conversationId);
        Map<String, InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>>> map2 = this._messageMap;
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0M25784a2 = map2.get(conversationId);
        if (interfaceC5597e0M25784a2 == null) {
            interfaceC5597e0M25784a2 = C5629u0.m25784a(C41063f.m123527n());
            map2.put(conversationId, interfaceC5597e0M25784a2);
        }
        return interfaceC5597e0M25784a2;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: i2 */
    public Map<String, EnumC78540u> mo192182i2() {
        return this.conversationMap;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: j1 */
    public void mo192183j1(@NotNull String conversationId, @NotNull VacOutboundMessageElementFileData outboundMessageElement) {
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(outboundMessageElement, "outboundMessageElement");
        this.messageIDSet.add(outboundMessageElement.getMessageId());
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM167634u = (interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null) ? null : C53493s2.m167634u(value);
        C28640t c28640t = this.updater;
        Intrinsics.m123813h(snapshotStateListM167634u, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList<com.bex.graphqlmodels.fragment.VirtualAgentControlChatHistoryFragment.Message>");
        c28640t.m85319k(snapshotStateListM167634u, outboundMessageElement);
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e02 = this._messageMap.get(conversationId);
        if (interfaceC5597e02 != null) {
            while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), snapshotStateListM167634u)) {
            }
        }
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: k2 */
    public InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> mo192184k2(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark>> map = this.vacChatCoachMark;
        InterfaceC5597e0<VirtualAgentControlCoachmarkQuery.VirtualAgentControlCoachmark> interfaceC5597e0M25784a = map.get(conversationId);
        if (interfaceC5597e0M25784a == null) {
            interfaceC5597e0M25784a = C5629u0.m25784a(null);
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        return interfaceC5597e0M25784a;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: l, reason: from getter */
    public C28633m getMenuSettingsUtil() {
        return this.menuSettingsUtil;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: l2 */
    public void mo192186l2(@NotNull String token, @NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(token, subscriptionId, null), 3, null);
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: m0 */
    public void mo192187m0(@NotNull String conversationId, List<VirtualAgentControlChatbotPopupQuery.Child> chatBotPopList) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>>> map = this.vacChatBotPopList;
        InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC5597e0M25784a = map.get(conversationId);
        if (interfaceC5597e0M25784a == null) {
            interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        InterfaceC5597e0<List<VirtualAgentControlChatbotPopupQuery.Child>> interfaceC5597e0 = interfaceC5597e0M25784a;
        do {
        } while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), chatBotPopList == null ? C41063f.m123527n() : chatBotPopList));
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: n */
    public InterfaceC5597e0<Integer> mo192188n() {
        return this.weSocketDisonnectTimeState;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: n3 */
    public void mo192189n3(@NotNull String conversationId, String messageId, String status) {
        Integer numValueOf;
        Integer numValueOf2;
        String name;
        String mediaUrl;
        String mediaType;
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        List<VirtualAgentControlChatHistoryFragment.Message> listT1;
        VirtualAgentControlFileItemFragment.AttachmentLink attachmentLink;
        VirtualAgentControlFileItemFragment.OnEGDSStandardLink onEGDSStandardLink;
        VirtualAgentControlFileItemFragment.Action action;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata;
        VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata;
        VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata2;
        VirtualAgentControlFileItemFragment.AttachmentMetadata attachmentMetadata3;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata2;
        List<VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList> listM225797a;
        VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList attachmentList;
        List<VirtualAgentControlChatHistoryFragment.Message> value2;
        VirtualAgentControlChatHistoryFragment.Message message;
        VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message2;
        List<VirtualAgentControlChatHistoryFragment.Message> value3;
        List<VirtualAgentControlChatHistoryFragment.Message> listT12;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata3;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata4;
        List<VirtualAgentControlChatHistoryFragment.Message> value4;
        VirtualAgentControlChatHistoryFragment.Message message3;
        VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment2;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a2;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message4;
        List<VirtualAgentControlChatHistoryFragment.Message> value5;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a3;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message5;
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment;
        VirtualAgentControlOutboundFileMessageElementFragment.Metadata metadata5;
        List<VirtualAgentControlChatHistoryFragment.Message> value6;
        int iNextIndex;
        List<VirtualAgentControlOutboundMessageElementGroupFragment.Message> listM226031a4;
        VirtualAgentControlOutboundMessageElementGroupFragment.Message message6;
        VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment;
        VirtualAgentControlOutboundTextMessageElementFragment.Metadata metadata6;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        int iNextIndex2 = -1;
        String accessibility = null;
        if (interfaceC5597e0 == null || (value6 = interfaceC5597e0.getValue()) == null) {
            numValueOf = null;
        } else {
            ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator = value6.listIterator(value6.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment3 = listIterator.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
                if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment3 == null || (listM226031a4 = virtualAgentControlOutboundMessageElementGroupFragment3.m226031a()) == null || (message6 = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a4, 0)) == null || (virtualAgentControlOutboundTextMessageElementFragment = message6.getVirtualAgentControlOutboundTextMessageElementFragment()) == null || (metadata6 = virtualAgentControlOutboundTextMessageElementFragment.getMetadata()) == null) ? null : metadata6.getMessageId(), messageId)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            numValueOf = Integer.valueOf(iNextIndex);
        }
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e02 = this._messageMap.get(conversationId);
        if (interfaceC5597e02 == null || (value5 = interfaceC5597e02.getValue()) == null) {
            numValueOf2 = null;
        } else {
            ListIterator<VirtualAgentControlChatHistoryFragment.Message> listIterator2 = value5.listIterator(value5.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment4 = listIterator2.previous().getVirtualAgentControlOutboundMessageElementGroupFragment();
                if (Intrinsics.m123810e((virtualAgentControlOutboundMessageElementGroupFragment4 == null || (listM226031a3 = virtualAgentControlOutboundMessageElementGroupFragment4.m226031a()) == null || (message5 = (VirtualAgentControlOutboundMessageElementGroupFragment.Message) CollectionsKt.m123365x0(listM226031a3, 0)) == null || (virtualAgentControlOutboundFileMessageElementFragment = message5.getVirtualAgentControlOutboundFileMessageElementFragment()) == null || (metadata5 = virtualAgentControlOutboundFileMessageElementFragment.getMetadata()) == null) ? null : metadata5.getMessageId(), messageId)) {
                    iNextIndex2 = listIterator2.nextIndex();
                    break;
                }
            }
            numValueOf2 = Integer.valueOf(iNextIndex2);
        }
        if (numValueOf != null && numValueOf.intValue() >= 0) {
            InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e03 = this._messageMap.get(conversationId);
            VirtualAgentControlOutboundTextMessageElementFragment virtualAgentControlOutboundTextMessageElementFragment2 = (interfaceC5597e03 == null || (value4 = interfaceC5597e03.getValue()) == null || (message3 = value4.get(numValueOf.intValue())) == null || (virtualAgentControlOutboundMessageElementGroupFragment2 = message3.getVirtualAgentControlOutboundMessageElementGroupFragment()) == null || (listM226031a2 = virtualAgentControlOutboundMessageElementGroupFragment2.m226031a()) == null || (message4 = listM226031a2.get(0)) == null) ? null : message4.getVirtualAgentControlOutboundTextMessageElementFragment();
            C28644x c28644x = this.convertorUtil;
            String primary = virtualAgentControlOutboundTextMessageElementFragment2 != null ? virtualAgentControlOutboundTextMessageElementFragment2.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
            String str = messageId == null ? "" : messageId;
            String timeStamp = (virtualAgentControlOutboundTextMessageElementFragment2 == null || (metadata4 = virtualAgentControlOutboundTextMessageElementFragment2.getMetadata()) == null) ? null : metadata4.getTimeStamp();
            if (virtualAgentControlOutboundTextMessageElementFragment2 != null && (metadata3 = virtualAgentControlOutboundTextMessageElementFragment2.getMetadata()) != null) {
                accessibility = metadata3.getMessageContextAccessibilityLabel();
            }
            VirtualAgentControlChatHistoryFragment.Message messageM85343c = c28644x.m85343c(new VacOutboundMessageElementTextData(primary, str, timeStamp, status, accessibility == null ? "" : accessibility, null, 32, null));
            InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e04 = this._messageMap.get(conversationId);
            if (interfaceC5597e04 != null) {
                do {
                    value3 = interfaceC5597e04.getValue();
                    listT12 = CollectionsKt.m123358t1(value3);
                    listT12.set(numValueOf.intValue(), messageM85343c);
                } while (!interfaceC5597e04.compareAndSet(value3, listT12));
                return;
            }
            return;
        }
        if (numValueOf2 == null || numValueOf2.intValue() < 0) {
            return;
        }
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e05 = this._messageMap.get(conversationId);
        VirtualAgentControlOutboundFileMessageElementFragment virtualAgentControlOutboundFileMessageElementFragment2 = (interfaceC5597e05 == null || (value2 = interfaceC5597e05.getValue()) == null || (message = value2.get(numValueOf2.intValue())) == null || (virtualAgentControlOutboundMessageElementGroupFragment = message.getVirtualAgentControlOutboundMessageElementGroupFragment()) == null || (listM226031a = virtualAgentControlOutboundMessageElementGroupFragment.m226031a()) == null || (message2 = listM226031a.get(0)) == null) ? null : message2.getVirtualAgentControlOutboundFileMessageElementFragment();
        VirtualAgentControlFileItemFragment virtualAgentControlFileItemFragment = (virtualAgentControlOutboundFileMessageElementFragment2 == null || (listM225797a = virtualAgentControlOutboundFileMessageElementFragment2.m225797a()) == null || (attachmentList = (VirtualAgentControlOutboundFileMessageElementFragment.AttachmentList) CollectionsKt.m123361v0(listM225797a)) == null) ? null : attachmentList.getVirtualAgentControlFileItemFragment();
        C28644x c28644x2 = this.convertorUtil;
        String str2 = messageId == null ? "" : messageId;
        String timeStamp2 = (virtualAgentControlOutboundFileMessageElementFragment2 == null || (metadata2 = virtualAgentControlOutboundFileMessageElementFragment2.getMetadata()) == null) ? null : metadata2.getTimeStamp();
        if (virtualAgentControlFileItemFragment == null || (attachmentMetadata3 = virtualAgentControlFileItemFragment.getAttachmentMetadata()) == null || (name = attachmentMetadata3.getName()) == null) {
            name = "";
        }
        if (virtualAgentControlFileItemFragment == null || (attachmentMetadata2 = virtualAgentControlFileItemFragment.getAttachmentMetadata()) == null || (mediaUrl = attachmentMetadata2.getMediaUrl()) == null) {
            mediaUrl = "";
        }
        if (virtualAgentControlFileItemFragment == null || (attachmentMetadata = virtualAgentControlFileItemFragment.getAttachmentMetadata()) == null || (mediaType = attachmentMetadata.getMediaType()) == null) {
            mediaType = "";
        }
        String messageContextAccessibilityLabel = (virtualAgentControlOutboundFileMessageElementFragment2 == null || (metadata = virtualAgentControlOutboundFileMessageElementFragment2.getMetadata()) == null) ? null : metadata.getMessageContextAccessibilityLabel();
        if (messageContextAccessibilityLabel == null) {
            messageContextAccessibilityLabel = "";
        }
        if (virtualAgentControlFileItemFragment != null && (attachmentLink = virtualAgentControlFileItemFragment.getAttachmentLink()) != null && (onEGDSStandardLink = attachmentLink.getOnEGDSStandardLink()) != null && (action = onEGDSStandardLink.getAction()) != null) {
            accessibility = action.getAccessibility();
        }
        VirtualAgentControlChatHistoryFragment.Message messageM85342b = c28644x2.m85342b(new VacOutboundMessageElementFileData(name, mediaUrl, mediaType, str2, timeStamp2, status, messageContextAccessibilityLabel, accessibility == null ? "" : accessibility, null, 256, null));
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e06 = this._messageMap.get(conversationId);
        if (interfaceC5597e06 != null) {
            do {
                value = interfaceC5597e06.getValue();
                listT1 = CollectionsKt.m123358t1(value);
                listT1.set(numValueOf2.intValue(), messageM85342b);
            } while (!interfaceC5597e06.compareAndSet(value, listT1));
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: o */
    public void mo192190o(@NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        C28633m menuSettingsUtil = getMenuSettingsUtil();
        if (menuSettingsUtil != null) {
            menuSettingsUtil.m85288e(appContext, conversationType);
        }
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.realTimeDataSource.disconnect();
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: q1 */
    public void mo192191q1(boolean z14) {
        this.isSkipWelcomeMessage = z14;
    }

    /* renamed from: s3 */
    public void m192216s3(String messageId) {
        if (messageId != null) {
            this.messageIDSet.add(messageId);
        }
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: t */
    public void mo192192t(@NotNull String author) {
        Intrinsics.checkNotNullParameter(author, "author");
        this.currentAuthor = author;
    }

    /* renamed from: t3 */
    public final void m192217t3(InboundMsgData inboundMessage) {
        String messageId = inboundMessage.getMessageId();
        String conversationId = inboundMessage.getConversationId();
        if (this.messageIDSet.contains(messageId)) {
            return;
        }
        this.messageIDSet.add(messageId);
        Map<String, InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>>> map = this._messageMap;
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0M25784a = map.get(conversationId);
        if (interfaceC5597e0M25784a == null) {
            interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        SnapshotStateList<VirtualAgentControlChatHistoryFragment.Message> snapshotStateListM167634u = C53493s2.m167634u(interfaceC5597e0M25784a.getValue());
        this.updater.m85315g(snapshotStateListM167634u, inboundMessage);
        if (Intrinsics.m123810e(conversationId, getActiveConversationId())) {
            m192208F3();
        } else {
            this.unreadMessageSet.add(conversationId);
        }
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        if (interfaceC5597e0 != null) {
            while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), snapshotStateListM167634u)) {
            }
        }
    }

    @NotNull
    /* renamed from: u3 */
    public final List<AbstractC78544y> m192218u3() {
        return this.activeIndicatorList;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: v */
    public void mo192193v(boolean z14) {
        this.isSendInitialPromptMessageCalled = z14;
    }

    /* renamed from: v3, reason: from getter */
    public final String getCurrentAuthor() {
        return this.currentAuthor;
    }

    @NotNull
    /* renamed from: w3 */
    public final HashSet<String> m192220w3() {
        return this.messageIDSet;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: x2 */
    public InterfaceC5625s0<List<ParticipantData>> mo192194x2(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, InterfaceC5597e0<List<ParticipantData>>> map = this.participantMap;
        InterfaceC5597e0<List<ParticipantData>> interfaceC5597e0M25784a = map.get(conversationId);
        if (interfaceC5597e0M25784a == null) {
            interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
            map.put(conversationId, interfaceC5597e0M25784a);
        }
        return interfaceC5597e0M25784a;
    }

    @NotNull
    /* renamed from: x3 */
    public InterfaceC5597e0<Map<String, String>> m192221x3() {
        return this.messageParamsState;
    }

    @Override // px2.InterfaceC61538a
    @NotNull
    /* renamed from: y */
    public InterfaceC5595d0<Object> mo192195y() {
        return this.conversationReadEvent;
    }

    @Override // px2.InterfaceC61538a
    /* renamed from: y0 */
    public void mo192196y0(@NotNull String conversationId, @NotNull String separatorData, @NotNull String timeStamp, List<String> bold) {
        List<VirtualAgentControlChatHistoryFragment.Message> value;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(separatorData, "separatorData");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        InterfaceC5597e0<List<VirtualAgentControlChatHistoryFragment.Message>> interfaceC5597e0 = this._messageMap.get(conversationId);
        m192214L3((interfaceC5597e0 == null || (value = interfaceC5597e0.getValue()) == null) ? null : C53493s2.m167634u(value), this.convertorUtil.m85344d(separatorData, timeStamp, bold), conversationId, timeStamp);
    }

    @NotNull
    /* renamed from: y3 */
    public final Map<String, InterfaceC5597e0<List<ParticipantData>>> m192222y3() {
        return this.participantMap;
    }

    /* renamed from: z3 */
    public final boolean m192223z3() {
        return this.webSocketConnected;
    }

    public /* synthetic */ C61540c(InterfaceC31119a interfaceC31119a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C31120b(null, 1, null) : interfaceC31119a);
    }

    public C61540c(@NotNull InterfaceC31119a realTimeDataSource) {
        Intrinsics.checkNotNullParameter(realTimeDataSource, "realTimeDataSource");
        this.realTimeDataSource = realTimeDataSource;
        this.webSocketChannelState = realTimeDataSource.mo92794a();
        this.webSocketConnectionState = realTimeDataSource.mo92795b();
        this.messageParamsState = C5629u0.m25784a(C41077t.m123590j());
        this.weSocketDisonnectTimeState = C66729a.m209371a(mo192173b());
        this.typingIndicatorState = C5629u0.m25784a(new TypingIndicatorEvent(false, "", null, null, 12, null));
        this.activeIndicatorList = new ArrayList();
        this.vacChatBotPopList = new LinkedHashMap();
        this.vacChatCoachMark = new LinkedHashMap();
        this.participantMap = new LinkedHashMap();
        this.conversationMap = new LinkedHashMap();
        this._messageMap = new LinkedHashMap();
        this.updater = new C28640t();
        this.convertorUtil = new C28644x();
        this.messageIDSet = new HashSet<>();
        this.unreadMessageSet = new HashSet<>();
        this.conversationReadEvent = C5609k0.m25715b(0, 0, null, 7, null);
        this.inboundMessagesQueue = new C28631k();
        this.enqueue = true;
        this.footerUtil = new C28629i();
        this.chatFooterStates = new C78511f();
        this.isSendInitialPromptMessageCalled = true;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(null), 3, null);
    }
}

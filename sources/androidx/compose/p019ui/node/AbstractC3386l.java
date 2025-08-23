package androidx.compose.p019ui.node;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3152a2;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.C3309g0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21060f;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21067m;
import p165d1.C21068n;
import p165d1.MutableRect;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59261e0;
import p501p1.C59269h;
import p501p1.C59291o0;
import p501p1.C59293p0;
import p501p1.C59295q0;
import p501p1.C59296r;
import p501p1.C59304v;
import p501p1.C59311y0;
import p501p1.InterfaceC59251b;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59306w;
import p501p1.InterfaceC59307w0;
import p501p1.InterfaceC59309x0;
import p501p1.InterfaceC59313z0;
import p659v1.C77026k;
import p760y0.AbstractC84454k;

/* compiled from: NodeCoordinator.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 ª\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004«\u0002¬\u0002B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J@\u0010/\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100JH\u00102\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103JH\u00104\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u00101\u001a\u00020\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00103J\u0013\u00105\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b5\u00106J\"\u0010:\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00002\u0006\u00109\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\"\u0010<\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00002\u0006\u00109\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010;J*\u0010?\u001a\u00020)2\u0006\u00107\u001a\u00020\u00002\u0006\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00002\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020\u00182\u0006\u0010F\u001a\u00020A2\u0006\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u001e\u0010K\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\t¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0018H\u0010¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0018H&¢\u0006\u0004\bQ\u0010PJ\u001f\u0010U\u001a\u00020\u00182\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020RH\u0014¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0018H\u0000¢\u0006\u0004\bW\u0010PJ\r\u0010X\u001a\u00020\u0018¢\u0006\u0004\bX\u0010PJ=\u0010Y\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u0019H\u0014ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ*\u0010\\\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u001bH\u0014ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020\u0018¢\u0006\u0004\b^\u0010PJE\u0010_\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010[\u001a\u0004\u0018\u00010\u001bø\u0001\u0000¢\u0006\u0004\b_\u0010\u001eJ\u001f\u0010`\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b`\u0010#J!\u0010a\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\ba\u0010#J\r\u0010b\u001a\u00020\u0018¢\u0006\u0004\bb\u0010PJ2\u0010d\u001a\u00020\u00182\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\b\u0002\u0010c\u001a\u00020\t¢\u0006\u0004\bd\u0010eJ8\u0010f\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\bf\u0010gJ:\u0010h\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bh\u0010gJ\r\u0010j\u001a\u00020i¢\u0006\u0004\bj\u0010kJ\u001a\u0010m\u001a\u00020)2\u0006\u0010l\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bm\u0010JJ\u001a\u0010o\u001a\u00020)2\u0006\u0010n\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bo\u0010JJ\u001a\u0010q\u001a\u00020)2\u0006\u0010p\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bq\u0010JJ\"\u0010t\u001a\u00020)2\u0006\u0010r\u001a\u00020\u00032\u0006\u0010s\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\bt\u0010uJ*\u0010v\u001a\u00020)2\u0006\u0010r\u001a\u00020\u00032\u0006\u0010s\u001a\u00020)2\u0006\u0010>\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bv\u0010wJ\"\u0010x\u001a\u00020\u00182\u0006\u0010r\u001a\u00020\u00032\u0006\u00109\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\bx\u0010yJ\u001a\u0010z\u001a\u00020\u00182\u0006\u00109\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\bz\u0010{J\u001f\u0010|\u001a\u00020i2\u0006\u0010r\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\b|\u0010}J\u001a\u0010~\u001a\u00020)2\u0006\u0010p\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b~\u0010JJ%\u0010\u007f\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010>\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J'\u0010\u0081\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010>\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J$\u0010\u0084\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0004¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u000f\u0010\u0086\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0086\u0001\u0010PJ\u000f\u0010\u0087\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0087\u0001\u0010PJ-\u0010\u0089\u0001\u001a\u00020\u00182\u0006\u0010F\u001a\u00020A2\u0006\u0010C\u001a\u00020\t2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\tH\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001d\u0010\u008b\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001d\u0010\u008d\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u008e\u0001\u0010PJ\u0011\u0010\u008f\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u008f\u0001\u0010PJ\u001b\u0010\u0091\u0001\u001a\u00020\u00002\u0007\u0010\u0090\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u00020\t¢\u0006\u0005\b\u0093\u0001\u0010NJ\u001f\u0010\u0096\u0001\u001a\u00030\u0094\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0004ø\u0001\u0000¢\u0006\u0005\b\u0096\u0001\u0010JJ'\u0010\u0097\u0001\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0004ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R&\u0010 \u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010q\u001a\u0005\b\u009e\u0001\u0010N\"\u0005\b\u009f\u0001\u0010&R&\u0010¤\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010q\u001a\u0005\b¢\u0001\u0010N\"\u0005\b£\u0001\u0010&R+\u0010«\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R+\u0010¯\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010¦\u0001\u001a\u0006\b\u00ad\u0001\u0010¨\u0001\"\u0006\b®\u0001\u0010ª\u0001R\u0018\u0010±\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b°\u0001\u0010qR\u0018\u0010³\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010qRO\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\u001a\u0010´\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00198\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001a\u0010À\u0001\u001a\u00030½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Ã\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R)\u0010Ì\u0001\u001a\u0012\u0012\u0005\u0012\u00030É\u0001\u0012\u0004\u0012\u00020R\u0018\u00010È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R7\u0010\u0013\u001a\u00020\u00122\u0007\u0010´\u0001\u001a\u00020\u00128\u0016@TX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R1\u0010\u0015\u001a\u00020\u00142\u0007\u0010´\u0001\u001a\u00020\u00148\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Â\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R3\u0010á\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00180Þ\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bÍ\u0001\u0010ß\u0001\u0012\u0005\bà\u0001\u0010PR\u001e\u0010å\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R(\u0010è\u0001\u001a\u00020\t2\u0007\u0010´\u0001\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\bæ\u0001\u0010q\u001a\u0005\bç\u0001\u0010NR.\u0010[\u001a\u0005\u0018\u00010é\u00012\n\u0010´\u0001\u001a\u0005\u0018\u00010é\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bv\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u0018\u0010ò\u0001\u001a\u00030ï\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bð\u0001\u0010ñ\u0001R\u0017\u0010õ\u0001\u001a\u00020\u000b8&X¦\u0004¢\u0006\b\u001a\u0006\bó\u0001\u0010ô\u0001R\u0018\u0010ø\u0001\u001a\u00030½\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bö\u0001\u0010÷\u0001R\u0017\u0010ú\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\bù\u0001\u0010Ô\u0001R\u0017\u0010ü\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\bû\u0001\u0010Ô\u0001R\u0019\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bý\u0001\u0010þ\u0001R\u0017\u0010\u0082\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R\u001b\u0010\u0085\u0002\u001a\u00030\u0083\u00028Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010Ï\u0001R\u0018\u0010\u0089\u0002\u001a\u00030\u0086\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010þ\u0001R\u0016\u0010\u008d\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0002\u0010NR\u0016\u0010\u008e\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0002\u0010NR,\u0010\u0094\u0002\u001a\u00030Ä\u00012\b\u0010\u008f\u0002\u001a\u00030Ä\u00018P@PX\u0090\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R0\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0095\u00022\n\u0010´\u0001\u001a\u0005\u0018\u00010\u0095\u00028&@dX¦\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002\"\u0006\b\u0098\u0002\u0010\u0099\u0002R\u001a\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009b\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0016\u0010 \u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010\u0081\u0002R\u0017\u0010£\u0002\u001a\u00020A8DX\u0084\u0004¢\u0006\b\u001a\u0006\b¡\u0002\u0010¢\u0002R\u001e\u0010¦\u0002\u001a\u00030¤\u00028@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¥\u0002\u0010Ï\u0001R\u0016\u0010¨\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b§\u0002\u0010NR\u001b\u0010\u0095\u0001\u001a\u00030\u0094\u00018Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b©\u0002\u0010Ï\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u00ad\u0002"}, m122960d2 = {"Landroidx/compose/ui/node/l;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/w;", "Lp1/x0;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "includeTail", "Landroidx/compose/ui/Modifier$a;", "Q2", "(Z)Landroidx/compose/ui/Modifier$a;", "Lp1/p0;", "type", "O2", "(I)Z", "Ll2/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Lg1/c;", "explicitLayer", "h3", "(JFLkotlin/jvm/functions/Function1;Lg1/c;)V", "Landroidx/compose/ui/graphics/d0;", "canvas", "graphicsLayer", "v2", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "invokeOnLayoutChange", "C3", "(Z)V", "Landroidx/compose/ui/node/l$f;", "hitTestSource", "Ld1/g;", "pointerPosition", "Lp1/r;", "hitTestResult", "isTouchEvent", "isInLayer", "R2", "(Landroidx/compose/ui/Modifier$a;Landroidx/compose/ui/node/l$f;JLp1/r;ZZ)V", "distanceFromEdge", "S2", "(Landroidx/compose/ui/Modifier$a;Landroidx/compose/ui/node/l$f;JLp1/r;ZZF)V", "t3", "u3", "(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/node/l;", "ancestor", "Landroidx/compose/ui/graphics/f1;", "matrix", "z3", "(Landroidx/compose/ui/node/l;[F)V", "y3", "offset", "includeMotionFrameOfReference", "q2", "(Landroidx/compose/ui/node/l;JZ)J", "Ld1/e;", "rect", "clipBounds", "p2", "(Landroidx/compose/ui/node/l;Ld1/e;Z)V", "bounds", "A2", "(Ld1/e;Z)V", "Y2", "(J)J", "P2", "(I)Landroidx/compose/ui/Modifier$a;", "X2", "()Z", "Y1", "()V", "w2", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "c3", "(II)V", "Z2", "d3", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "x1", "(JFLg1/c;)V", "l3", "i3", "t2", "g3", "e3", "forceUpdateLayerParameters", "A3", "(Lkotlin/jvm/functions/Function1;Z)V", "T2", "(Landroidx/compose/ui/node/l$f;JLp1/r;ZZ)V", "U2", "Ld1/i;", "x3", "()Ld1/i;", "relativeToScreen", "r", "relativeToWindow", "A0", "relativeToLocal", "Z", "sourceCoordinates", "relativeToSource", "s0", "(Landroidx/compose/ui/layout/w;J)J", "M", "(Landroidx/compose/ui/layout/w;JZ)J", "B0", "(Landroidx/compose/ui/layout/w;[F)V", "P0", "([F)V", "i0", "(Landroidx/compose/ui/layout/w;Z)Ld1/i;", "l0", "v3", "(JZ)J", "y2", "Landroidx/compose/ui/graphics/j1;", "paint", "u2", "(Landroidx/compose/ui/graphics/d0;Landroidx/compose/ui/graphics/j1;)V", "b3", "f3", "clipToMinimumTouchTargetSize", "j3", "(Ld1/e;ZZ)V", "E3", "(J)Z", "W2", "V2", "a3", "other", "x2", "(Landroidx/compose/ui/node/l;)Landroidx/compose/ui/node/l;", "s3", "Ld1/m;", "minimumTouchTargetSize", "r2", "s2", "(JJ)F", "s", "Landroidx/compose/ui/node/LayoutNode;", "w0", "()Landroidx/compose/ui/node/LayoutNode;", "t", "getForcePlaceWithLookaheadOffset$ui_release", "n3", "forcePlaceWithLookaheadOffset", "u", "C2", "m3", "forceMeasureWithLookaheadConstraints", Defaults.ABLY_VERSION_PARAM, "Landroidx/compose/ui/node/l;", "L2", "()Landroidx/compose/ui/node/l;", "q3", "(Landroidx/compose/ui/node/l;)V", "wrapped", "w", "M2", "r3", "wrappedBy", "x", "released", "y", "isClipping", "<set-?>", "z", "Lkotlin/jvm/functions/Function1;", "getLayerBlock", "()Lkotlin/jvm/functions/Function1;", "Ll2/d;", "A", "Ll2/d;", "layerDensity", "Ll2/t;", "B", "Ll2/t;", "layerLayoutDirection", "C", "F", "lastLayerAlpha", "Landroidx/compose/ui/layout/l0;", "D", "Landroidx/compose/ui/layout/l0;", "_measureResult", "", "Landroidx/compose/ui/layout/a;", "E", "Ljava/util/Map;", "oldAlignmentLines", "J", "Q1", "()J", "p3", "(J)V", "G", "N2", "()F", "setZIndex", "(F)V", "H", "Ld1/e;", "_rectCache", "Lp1/v;", "I", "Lp1/v;", "layerPositionalProperties", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "getDrawBlock$annotations", "drawBlock", "Lkotlin/Function0;", "K", "Lkotlin/jvm/functions/Function0;", "invalidateParentLayer", "L", "D2", "lastLayerDrawingWasSkipped", "Lp1/w0;", "Lp1/w0;", "F2", "()Lp1/w0;", "N", "Lg1/c;", "Lp1/y0;", "J2", "()Lp1/y0;", "snapshotObserver", "K2", "()Landroidx/compose/ui/Modifier$a;", "tail", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "getDensity", "density", "t1", "fontScale", "O1", "()Landroidx/compose/ui/node/h;", LocalState.JSON_PROPERTY_PARENT, "L1", "()Landroidx/compose/ui/layout/w;", "coordinates", "Ll2/r;", "b", "size", "Lp1/b;", "B2", "()Lp1/b;", "alignmentLinesOwner", "K1", "child", "M1", "hasMeasureResult", "isAttached", "value", "N1", "()Landroidx/compose/ui/layout/l0;", "o3", "(Landroidx/compose/ui/layout/l0;)V", "measureResult", "Landroidx/compose/ui/node/i;", "G2", "()Landroidx/compose/ui/node/i;", "setLookaheadDelegate", "(Landroidx/compose/ui/node/i;)V", "lookaheadDelegate", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", "k0", "parentLayoutCoordinates", "I2", "()Ld1/e;", "rectCache", "Ll2/b;", "E2", "lastMeasurementConstraints", "d0", "isValidOwnerScope", "H2", "O", "e", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.l */
/* loaded from: classes.dex */
public abstract class AbstractC3386l extends AbstractC3382h implements InterfaceC3318j0, InterfaceC3348w, InterfaceC59309x0 {

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: P */
    @NotNull
    public static final Function1<AbstractC3386l, Unit> f19175P = d.f19205d;

    /* renamed from: Q */
    @NotNull
    public static final Function1<AbstractC3386l, Unit> f19176Q = c.f19204d;

    /* renamed from: R */
    @NotNull
    public static final C3152a2 f19177R = new C3152a2();

    /* renamed from: S */
    @NotNull
    public static final C59304v f19178S = new C59304v();

    /* renamed from: T */
    @NotNull
    public static final float[] f19179T = C3171f1.m13282c(null, 1, null);

    /* renamed from: U */
    @NotNull
    public static final f f19180U = new a();

    /* renamed from: V */
    @NotNull
    public static final f f19181V = new b();

    /* renamed from: D, reason: from kotlin metadata */
    public InterfaceC3324l0 _measureResult;

    /* renamed from: E, reason: from kotlin metadata */
    public Map<AbstractC3290a, Integer> oldAlignmentLines;

    /* renamed from: G, reason: from kotlin metadata */
    public float zIndex;

    /* renamed from: H, reason: from kotlin metadata */
    public MutableRect _rectCache;

    /* renamed from: I, reason: from kotlin metadata */
    public C59304v layerPositionalProperties;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean lastLayerDrawingWasSkipped;

    /* renamed from: M, reason: from kotlin metadata */
    public InterfaceC59307w0 layer;

    /* renamed from: N, reason: from kotlin metadata */
    public C28691c explicitLayer;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode layoutNode;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean forcePlaceWithLookaheadOffset;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean forceMeasureWithLookaheadConstraints;

    /* renamed from: v, reason: from kotlin metadata */
    public AbstractC3386l wrapped;

    /* renamed from: w, reason: from kotlin metadata */
    public AbstractC3386l wrappedBy;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean released;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isClipping;

    /* renamed from: z, reason: from kotlin metadata */
    public Function1<? super InterfaceC3247z0, Unit> layerBlock;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d layerDensity = getLayoutNode().getDensity();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layerLayoutDirection = getLayoutNode().getLayoutDirection();

    /* renamed from: C, reason: from kotlin metadata */
    public float lastLayerAlpha = 0.8f;

    /* renamed from: F, reason: from kotlin metadata */
    public long position = C42765n.INSTANCE.m134818a();

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC3162d0, C28691c, Unit> drawBlock = new g();

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> invalidateParentLayer = new j();

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"androidx/compose/ui/node/l$a", "Landroidx/compose/ui/node/l$f;", "Lp1/p0;", "Lp1/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Landroidx/compose/ui/Modifier$a;", "node", "", "b", "(Landroidx/compose/ui/Modifier$a;)Z", "Landroidx/compose/ui/node/LayoutNode;", "parentLayoutNode", "d", "(Landroidx/compose/ui/node/LayoutNode;)Z", "layoutNode", "Ld1/g;", "pointerPosition", "Lp1/r;", "hitTestResult", "isTouchEvent", "isInLayer", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;JLp1/r;ZZ)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.l$a */
    public static final class a implements f {
        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: a */
        public int mo14684a() {
            return C59293p0.m185387a(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.ui.Modifier$a] */
        /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.ui.Modifier$a] */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v11 */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.Modifier$a] */
        /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: b */
        public boolean mo14685b(@NotNull Modifier.AbstractC3066a node) {
            int iM185387a = C59293p0.m185387a(16);
            C59138b c59138b = null;
            while (node != 0) {
                if (node instanceof InterfaceC59256c1) {
                    if (((InterfaceC59256c1) node).mo14340G()) {
                        return true;
                    }
                } else if ((node.getKindSet() & iM185387a) != 0 && (node instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate$ui_release = node.getDelegate();
                    int i14 = 0;
                    node = node;
                    while (delegate$ui_release != null) {
                        if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                            i14++;
                            if (i14 == 1) {
                                node = delegate$ui_release;
                            } else {
                                if (c59138b == null) {
                                    c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (node != 0) {
                                    c59138b.m185067c(node);
                                    node = 0;
                                }
                                c59138b.m185067c(delegate$ui_release);
                            }
                        }
                        delegate$ui_release = delegate$ui_release.getChild();
                        node = node;
                    }
                    if (i14 == 1) {
                    }
                }
                node = C59269h.m185265g(c59138b);
            }
            return false;
        }

        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: c */
        public void mo14686c(@NotNull LayoutNode layoutNode, long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer) {
            layoutNode.m14322z0(pointerPosition, hitTestResult, isTouchEvent, isInLayer);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: d */
        public boolean mo14687d(@NotNull LayoutNode parentLayoutNode) {
            return true;
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"androidx/compose/ui/node/l$b", "Landroidx/compose/ui/node/l$f;", "Lp1/p0;", "Lp1/g1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Landroidx/compose/ui/Modifier$a;", "node", "", "b", "(Landroidx/compose/ui/Modifier$a;)Z", "Landroidx/compose/ui/node/LayoutNode;", "parentLayoutNode", "d", "(Landroidx/compose/ui/node/LayoutNode;)Z", "layoutNode", "Ld1/g;", "pointerPosition", "Lp1/r;", "hitTestResult", "isTouchEvent", "isInLayer", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;JLp1/r;ZZ)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.l$b */
    public static final class b implements f {
        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: a */
        public int mo14684a() {
            return C59293p0.m185387a(8);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: b */
        public boolean mo14685b(@NotNull Modifier.AbstractC3066a node) {
            return false;
        }

        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: c */
        public void mo14686c(@NotNull LayoutNode layoutNode, long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer) {
            layoutNode.m14205B0(pointerPosition, hitTestResult, isTouchEvent, isInLayer);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3386l.f
        /* renamed from: d */
        public boolean mo14687d(@NotNull LayoutNode parentLayoutNode) {
            C77026k c77026kM14222I = parentLayoutNode.m14222I();
            boolean z14 = false;
            if (c77026kM14222I != null && c77026kM14222I.getIsClearingSemantics()) {
                z14 = true;
            }
            return !z14;
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/l;", "coordinator", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/l;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.node.l$c */
    public static final class c extends Lambda implements Function1<AbstractC3386l, Unit> {

        /* renamed from: d */
        public static final c f19204d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m14688a(@NotNull AbstractC3386l abstractC3386l) {
            InterfaceC59307w0 layer = abstractC3386l.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3386l abstractC3386l) {
            m14688a(abstractC3386l);
            return Unit.f159932a;
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/l;", "coordinator", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/l;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.node.l$d */
    public static final class d extends Lambda implements Function1<AbstractC3386l, Unit> {

        /* renamed from: d */
        public static final d f19205d = new d();

        public d() {
            super(1);
        }

        /* renamed from: a */
        public final void m14689a(@NotNull AbstractC3386l abstractC3386l) {
            if (abstractC3386l.mo14271d0()) {
                C59304v c59304v = abstractC3386l.layerPositionalProperties;
                if (c59304v == null) {
                    AbstractC3386l.m14608D3(abstractC3386l, false, 1, null);
                    return;
                }
                AbstractC3386l.f19178S.m185464b(c59304v);
                AbstractC3386l.m14608D3(abstractC3386l, false, 1, null);
                if (AbstractC3386l.f19178S.m185465c(c59304v)) {
                    return;
                }
                LayoutNode layoutNode = abstractC3386l.getLayoutNode();
                C3380f layoutDelegate = layoutNode.getLayoutDelegate();
                if (layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
                    if (layoutDelegate.getCoordinatesAccessedDuringModifierPlacement() || layoutDelegate.getCoordinatesAccessedDuringPlacement()) {
                        LayoutNode.m14200w1(layoutNode, false, 1, null);
                    }
                    layoutDelegate.getMeasurePassDelegate().m14510Z1();
                }
                InterfaceC3387m owner = layoutNode.getOwner();
                if (owner != null) {
                    owner.mo14699c(layoutNode);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3386l abstractC3386l) {
            m14689a(abstractC3386l);
            return Unit.f159932a;
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/node/l$e;", "", "<init>", "()V", "Landroidx/compose/ui/node/l$f;", "PointerInputSource", "Landroidx/compose/ui/node/l$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/node/l$f;", "SemanticsSource", "b", "", "ExpectAttachedLayoutCoordinates", "Ljava/lang/String;", "UnmeasuredError", "Landroidx/compose/ui/graphics/a2;", "graphicsLayerScope", "Landroidx/compose/ui/graphics/a2;", "Lkotlin/Function1;", "Landroidx/compose/ui/node/l;", "", "onCommitAffectingLayer", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLayerParams", "Lp1/v;", "tmpLayerPositionalProperties", "Lp1/v;", "Landroidx/compose/ui/graphics/f1;", "tmpMatrix", "[F", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.l$e, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final f m14690a() {
            return AbstractC3386l.f19180U;
        }

        @NotNull
        /* renamed from: b */
        public final f m14691b() {
            return AbstractC3386l.f19181V;
        }

        public Companion() {
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H&ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/l$f;", "", "Lp1/p0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Landroidx/compose/ui/Modifier$a;", "node", "", "b", "(Landroidx/compose/ui/Modifier$a;)Z", "Landroidx/compose/ui/node/LayoutNode;", "parentLayoutNode", "d", "(Landroidx/compose/ui/node/LayoutNode;)Z", "layoutNode", "Ld1/g;", "pointerPosition", "Lp1/r;", "hitTestResult", "isTouchEvent", "isInLayer", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;JLp1/r;ZZ)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.l$f */
    public interface f {
        /* renamed from: a */
        int mo14684a();

        /* renamed from: b */
        boolean mo14685b(@NotNull Modifier.AbstractC3066a node);

        /* renamed from: c */
        void mo14686c(@NotNull LayoutNode layoutNode, long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer);

        /* renamed from: d */
        boolean mo14687d(@NotNull LayoutNode parentLayoutNode);
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/compose/ui/graphics/d0;", "canvas", "Lg1/c;", "parentLayer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.node.l$g */
    public static final class g extends Lambda implements Function2<InterfaceC3162d0, C28691c, Unit> {

        /* compiled from: NodeCoordinator.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.node.l$g$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3386l f19207d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3162d0 f19208e;

            /* renamed from: f */
            public final /* synthetic */ C28691c f19209f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3386l abstractC3386l, InterfaceC3162d0 interfaceC3162d0, C28691c c28691c) {
                super(0);
                this.f19207d = abstractC3386l;
                this.f19208e = interfaceC3162d0;
                this.f19209f = c28691c;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19207d.m14677v2(this.f19208e, this.f19209f);
            }
        }

        public g() {
            super(2);
        }

        /* renamed from: a */
        public final void m14692a(@NotNull InterfaceC3162d0 interfaceC3162d0, C28691c c28691c) {
            if (!AbstractC3386l.this.getLayoutNode().mo13974G()) {
                AbstractC3386l.this.lastLayerDrawingWasSkipped = true;
            } else {
                AbstractC3386l.this.m14609J2().m185483i(AbstractC3386l.this, AbstractC3386l.f19176Q, new a(AbstractC3386l.this, interfaceC3162d0, c28691c));
                AbstractC3386l.this.lastLayerDrawingWasSkipped = false;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3162d0 interfaceC3162d0, C28691c c28691c) {
            m14692a(interfaceC3162d0, c28691c);
            return Unit.f159932a;
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.l$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier.AbstractC3066a f19211e;

        /* renamed from: f */
        public final /* synthetic */ f f19212f;

        /* renamed from: g */
        public final /* synthetic */ long f19213g;

        /* renamed from: h */
        public final /* synthetic */ C59296r f19214h;

        /* renamed from: i */
        public final /* synthetic */ boolean f19215i;

        /* renamed from: j */
        public final /* synthetic */ boolean f19216j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Modifier.AbstractC3066a abstractC3066a, f fVar, long j14, C59296r c59296r, boolean z14, boolean z15) {
            super(0);
            this.f19211e = abstractC3066a;
            this.f19212f = fVar;
            this.f19213g = j14;
            this.f19214h = c59296r;
            this.f19215i = z14;
            this.f19216j = z15;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AbstractC3386l.this.m14644R2(C59291o0.m185385b(this.f19211e, this.f19212f.mo14684a(), C59293p0.m185387a(2)), this.f19212f, this.f19213g, this.f19214h, this.f19215i, this.f19216j);
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.l$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier.AbstractC3066a f19218e;

        /* renamed from: f */
        public final /* synthetic */ f f19219f;

        /* renamed from: g */
        public final /* synthetic */ long f19220g;

        /* renamed from: h */
        public final /* synthetic */ C59296r f19221h;

        /* renamed from: i */
        public final /* synthetic */ boolean f19222i;

        /* renamed from: j */
        public final /* synthetic */ boolean f19223j;

        /* renamed from: k */
        public final /* synthetic */ float f19224k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Modifier.AbstractC3066a abstractC3066a, f fVar, long j14, C59296r c59296r, boolean z14, boolean z15, float f14) {
            super(0);
            this.f19218e = abstractC3066a;
            this.f19219f = fVar;
            this.f19220g = j14;
            this.f19221h = c59296r;
            this.f19222i = z14;
            this.f19223j = z15;
            this.f19224k = f14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AbstractC3386l.this.m14645S2(C59291o0.m185385b(this.f19218e, this.f19219f.mo14684a(), C59293p0.m185387a(2)), this.f19219f, this.f19220g, this.f19221h, this.f19222i, this.f19223j, this.f19224k);
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.l$j */
    public static final class j extends Lambda implements Function0<Unit> {
        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AbstractC3386l wrappedBy = AbstractC3386l.this.getWrappedBy();
            if (wrappedBy != null) {
                wrappedBy.m14647V2();
            }
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.l$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier.AbstractC3066a f19227e;

        /* renamed from: f */
        public final /* synthetic */ f f19228f;

        /* renamed from: g */
        public final /* synthetic */ long f19229g;

        /* renamed from: h */
        public final /* synthetic */ C59296r f19230h;

        /* renamed from: i */
        public final /* synthetic */ boolean f19231i;

        /* renamed from: j */
        public final /* synthetic */ boolean f19232j;

        /* renamed from: k */
        public final /* synthetic */ float f19233k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Modifier.AbstractC3066a abstractC3066a, f fVar, long j14, C59296r c59296r, boolean z14, boolean z15, float f14) {
            super(0);
            this.f19227e = abstractC3066a;
            this.f19228f = fVar;
            this.f19229g = j14;
            this.f19230h = c59296r;
            this.f19231i = z14;
            this.f19232j = z15;
            this.f19233k = f14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AbstractC3386l.this.m14674t3(C59291o0.m185385b(this.f19227e, this.f19228f.mo14684a(), C59293p0.m185387a(2)), this.f19228f, this.f19229g, this.f19230h, this.f19231i, this.f19232j, this.f19233k);
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.l$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC3247z0, Unit> f19234d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(Function1<? super InterfaceC3247z0, Unit> function1) {
            super(0);
            this.f19234d = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f19234d.invoke(AbstractC3386l.f19177R);
            AbstractC3386l.f19177R.m13189y0();
        }
    }

    public AbstractC3386l(@NotNull LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
    }

    /* renamed from: B3 */
    public static /* synthetic */ void m14607B3(AbstractC3386l abstractC3386l, Function1 function1, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        abstractC3386l.m14628A3(function1, z14);
    }

    /* renamed from: D3 */
    public static /* synthetic */ void m14608D3(AbstractC3386l abstractC3386l, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        abstractC3386l.m14631C3(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J2 */
    public final C59311y0 m14609J2() {
        return C59261e0.m185254b(getLayoutNode()).getSnapshotObserver();
    }

    /* renamed from: k3 */
    public static /* synthetic */ void m14620k3(AbstractC3386l abstractC3386l, MutableRect mutableRect, boolean z14, boolean z15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        abstractC3386l.m14660j3(mutableRect, z14, z15);
    }

    /* renamed from: w3 */
    public static /* synthetic */ long m14625w3(AbstractC3386l abstractC3386l, long j14, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return abstractC3386l.m14678v3(j14, z14);
    }

    /* renamed from: z2 */
    public static /* synthetic */ long m14626z2(AbstractC3386l abstractC3386l, long j14, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return abstractC3386l.m14681y2(j14, z14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: A0 */
    public long mo14046A0(long relativeToWindow) {
        if (!isAttached()) {
            C56809a.m177183b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        InterfaceC3348w interfaceC3348wM14159d = C3350x.m14159d(this);
        return mo14058s0(interfaceC3348wM14159d, C21061g.m61900q(C59261e0.m185254b(getLayoutNode()).mo14704j(relativeToWindow), C3350x.m14161f(interfaceC3348wM14159d)));
    }

    /* renamed from: A2 */
    public final void m14627A2(MutableRect bounds, boolean clipBounds) {
        float fM134810j = C42765n.m134810j(getPosition());
        bounds.m61880i(bounds.getLeft() - fM134810j);
        bounds.m61881j(bounds.getRight() - fM134810j);
        float fM134811k = C42765n.m134811k(getPosition());
        bounds.m61882k(bounds.getTop() - fM134811k);
        bounds.m61879h(bounds.getBottom() - fM134811k);
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.mo14855a(bounds, true);
            if (this.isClipping && clipBounds) {
                bounds.m61876e(0.0f, 0.0f, C42769r.m134846g(mo14052b()), C42769r.m134845f(mo14052b()));
                bounds.m61877f();
            }
        }
    }

    /* renamed from: A3 */
    public final void m14628A3(Function1<? super InterfaceC3247z0, Unit> layerBlock, boolean forceUpdateLayerParameters) {
        InterfaceC3387m owner;
        if (!(layerBlock == null || this.explicitLayer == null)) {
            C56809a.m177182a("layerBlock can't be provided when explicitLayer is provided");
        }
        LayoutNode layoutNode = getLayoutNode();
        boolean z14 = (!forceUpdateLayerParameters && this.layerBlock == layerBlock && Intrinsics.m123810e(this.layerDensity, layoutNode.getDensity()) && this.layerLayoutDirection == layoutNode.getLayoutDirection()) ? false : true;
        this.layerDensity = layoutNode.getDensity();
        this.layerLayoutDirection = layoutNode.getLayoutDirection();
        if (!layoutNode.m14235M0() || layerBlock == null) {
            this.layerBlock = null;
            InterfaceC59307w0 interfaceC59307w0 = this.layer;
            if (interfaceC59307w0 != null) {
                interfaceC59307w0.destroy();
                layoutNode.m14211D1(true);
                this.invalidateParentLayer.invoke();
                if (isAttached() && (owner = layoutNode.getOwner()) != null) {
                    owner.mo14709q(layoutNode);
                }
            }
            this.layer = null;
            this.lastLayerDrawingWasSkipped = false;
            return;
        }
        this.layerBlock = layerBlock;
        if (this.layer != null) {
            if (z14) {
                m14608D3(this, false, 1, null);
                return;
            }
            return;
        }
        InterfaceC59307w0 interfaceC59307w0M14696t = InterfaceC3387m.m14696t(C59261e0.m185254b(layoutNode), this.drawBlock, this.invalidateParentLayer, null, 4, null);
        interfaceC59307w0M14696t.mo14860f(getMeasuredSize());
        interfaceC59307w0M14696t.mo14864j(getPosition());
        this.layer = interfaceC59307w0M14696t;
        m14608D3(this, false, 1, null);
        layoutNode.m14211D1(true);
        this.invalidateParentLayer.invoke();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: B0 */
    public void mo14047B0(@NotNull InterfaceC3348w sourceCoordinates, @NotNull float[] matrix) {
        AbstractC3386l abstractC3386lM14676u3 = m14676u3(sourceCoordinates);
        abstractC3386lM14676u3.m14651Z2();
        AbstractC3386l abstractC3386lM14679x2 = m14679x2(abstractC3386lM14676u3);
        C3171f1.m13287h(matrix);
        abstractC3386lM14676u3.m14683z3(abstractC3386lM14679x2, matrix);
        m14682y3(abstractC3386lM14679x2, matrix);
    }

    @NotNull
    /* renamed from: B2 */
    public InterfaceC59251b m14629B2() {
        return getLayoutNode().getLayoutDelegate().m14438r();
    }

    /* renamed from: C2, reason: from getter */
    public final boolean getForceMeasureWithLookaheadConstraints() {
        return this.forceMeasureWithLookaheadConstraints;
    }

    /* renamed from: C3 */
    public final void m14631C3(boolean invokeOnLayoutChange) {
        InterfaceC3387m owner;
        if (this.explicitLayer != null) {
            return;
        }
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 == null) {
            if (this.layerBlock == null) {
                return;
            }
            C56809a.m177183b("null layer with a non-null layerBlock");
            return;
        }
        Function1<? super InterfaceC3247z0, Unit> function1 = this.layerBlock;
        if (function1 == null) {
            C56809a.m177184c("updateLayerParameters requires a non-null layerBlock");
            throw new KotlinNothingValueException();
        }
        C3152a2 c3152a2 = f19177R;
        c3152a2.m13177m0();
        c3152a2.m13178o0(getLayoutNode().getDensity());
        c3152a2.m13180p0(getLayoutNode().getLayoutDirection());
        c3152a2.m13184s0(C42770s.m134855e(mo14052b()));
        m14609J2().m185483i(this, f19175P, new l(function1));
        C59304v c59304v = this.layerPositionalProperties;
        if (c59304v == null) {
            c59304v = new C59304v();
            this.layerPositionalProperties = c59304v;
        }
        c59304v.m185463a(c3152a2);
        interfaceC59307w0.mo14862h(c3152a2);
        this.isClipping = c3152a2.getClip();
        this.lastLayerAlpha = c3152a2.getAlpha();
        if (!invokeOnLayoutChange || (owner = getLayoutNode().getOwner()) == null) {
            return;
        }
        owner.mo14709q(getLayoutNode());
    }

    /* renamed from: D2, reason: from getter */
    public final boolean getLastLayerDrawingWasSkipped() {
        return this.lastLayerDrawingWasSkipped;
    }

    /* renamed from: E2 */
    public final long m14633E2() {
        return getMeasurementConstraints();
    }

    /* renamed from: E3 */
    public final boolean m14634E3(long pointerPosition) {
        if (!C21062h.m61910b(pointerPosition)) {
            return false;
        }
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        return interfaceC59307w0 == null || !this.isClipping || interfaceC59307w0.mo14861g(pointerPosition);
    }

    /* renamed from: F2, reason: from getter */
    public final InterfaceC59307w0 getLayer() {
        return this.layer;
    }

    /* renamed from: G2 */
    public abstract AbstractC3383i getLookaheadDelegate();

    /* renamed from: H2 */
    public final long m14636H2() {
        return this.layerDensity.mo6753A(getLayoutNode().getViewConfiguration().mo14334g());
    }

    @NotNull
    /* renamed from: I2 */
    public final MutableRect m14637I2() {
        MutableRect mutableRect = this._rectCache;
        if (mutableRect != null) {
            return mutableRect;
        }
        MutableRect mutableRect2 = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
        this._rectCache = mutableRect2;
        return mutableRect2;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: K1 */
    public AbstractC3382h mo14534K1() {
        return this.wrapped;
    }

    @NotNull
    /* renamed from: K2 */
    public abstract Modifier.AbstractC3066a mo14379K2();

    /* renamed from: L2, reason: from getter */
    public final AbstractC3386l getWrapped() {
        return this.wrapped;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: M */
    public long mo14048M(@NotNull InterfaceC3348w sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (sourceCoordinates instanceof C3309g0) {
            ((C3309g0) sourceCoordinates).m14051a().m14651Z2();
            return C21061g.m61904u(sourceCoordinates.mo14048M(this, C21061g.m61904u(relativeToSource), includeMotionFrameOfReference));
        }
        AbstractC3386l abstractC3386lM14676u3 = m14676u3(sourceCoordinates);
        abstractC3386lM14676u3.m14651Z2();
        AbstractC3386l abstractC3386lM14679x2 = m14679x2(abstractC3386lM14676u3);
        while (abstractC3386lM14676u3 != abstractC3386lM14679x2) {
            relativeToSource = abstractC3386lM14676u3.m14678v3(relativeToSource, includeMotionFrameOfReference);
            abstractC3386lM14676u3 = abstractC3386lM14676u3.wrappedBy;
            Intrinsics.m123812g(abstractC3386lM14676u3);
        }
        return m14667q2(abstractC3386lM14679x2, relativeToSource, includeMotionFrameOfReference);
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: M1 */
    public boolean mo14536M1() {
        return this._measureResult != null;
    }

    /* renamed from: M2, reason: from getter */
    public final AbstractC3386l getWrappedBy() {
        return this.wrappedBy;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    @NotNull
    /* renamed from: N1 */
    public InterfaceC3324l0 mo14537N1() {
        InterfaceC3324l0 interfaceC3324l0 = this._measureResult;
        if (interfaceC3324l0 != null) {
            return interfaceC3324l0;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    /* renamed from: N2, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: O1 */
    public AbstractC3382h mo14538O1() {
        return this.wrappedBy;
    }

    /* renamed from: O2 */
    public final boolean m14641O2(int type) {
        Modifier.AbstractC3066a abstractC3066aM14643Q2 = m14643Q2(C59295q0.m185396i(type));
        return abstractC3066aM14643Q2 != null && C59269h.m185263e(abstractC3066aM14643Q2, type);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: P0 */
    public void mo14049P0(@NotNull float[] matrix) {
        InterfaceC3387m interfaceC3387mM185254b = C59261e0.m185254b(getLayoutNode());
        m14683z3(m14676u3(C3350x.m14159d(this)), matrix);
        interfaceC3387mM185254b.mo14768f(matrix);
    }

    /* renamed from: P2 */
    public final Modifier.AbstractC3066a m14642P2(int type) {
        boolean zM185396i = C59295q0.m185396i(type);
        Modifier.AbstractC3066a abstractC3066aMo14379K2 = mo14379K2();
        if (!zM185396i && (abstractC3066aMo14379K2 = abstractC3066aMo14379K2.getParent()) == null) {
            return null;
        }
        for (Modifier.AbstractC3066a abstractC3066aM14643Q2 = m14643Q2(zM185396i); abstractC3066aM14643Q2 != null && (abstractC3066aM14643Q2.getAggregateChildKindSet() & type) != 0; abstractC3066aM14643Q2 = abstractC3066aM14643Q2.getChild()) {
            if ((abstractC3066aM14643Q2.getKindSet() & type) != 0) {
                return abstractC3066aM14643Q2;
            }
            if (abstractC3066aM14643Q2 == abstractC3066aMo14379K2) {
                return null;
            }
        }
        return null;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: Q1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    /* renamed from: Q2 */
    public final Modifier.AbstractC3066a m14643Q2(boolean includeTail) {
        Modifier.AbstractC3066a abstractC3066aMo14379K2;
        if (getLayoutNode().m14297o0() == this) {
            return getLayoutNode().getNodes().getHead();
        }
        if (!includeTail) {
            AbstractC3386l abstractC3386l = this.wrappedBy;
            if (abstractC3386l != null) {
                return abstractC3386l.mo14379K2();
            }
            return null;
        }
        AbstractC3386l abstractC3386l2 = this.wrappedBy;
        if (abstractC3386l2 == null || (abstractC3066aMo14379K2 = abstractC3386l2.mo14379K2()) == null) {
            return null;
        }
        return abstractC3066aMo14379K2.getChild();
    }

    /* renamed from: R2 */
    public final void m14644R2(Modifier.AbstractC3066a abstractC3066a, f fVar, long j14, C59296r c59296r, boolean z14, boolean z15) {
        if (abstractC3066a == null) {
            mo14380U2(fVar, j14, c59296r, z14, z15);
        } else {
            c59296r.m185415w(abstractC3066a, z15, new h(abstractC3066a, fVar, j14, c59296r, z14, z15));
        }
    }

    /* renamed from: S2 */
    public final void m14645S2(Modifier.AbstractC3066a abstractC3066a, f fVar, long j14, C59296r c59296r, boolean z14, boolean z15, float f14) {
        if (abstractC3066a == null) {
            mo14380U2(fVar, j14, c59296r, z14, z15);
        } else {
            c59296r.m185416y(abstractC3066a, f14, z15, new i(abstractC3066a, fVar, j14, c59296r, z14, z15, f14));
        }
    }

    /* renamed from: T2 */
    public final void m14646T2(@NotNull f hitTestSource, long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        Modifier.AbstractC3066a abstractC3066aM14642P2 = m14642P2(hitTestSource.mo14684a());
        if (!m14634E3(pointerPosition)) {
            if (isTouchEvent) {
                float fM14671s2 = m14671s2(pointerPosition, m14636H2());
                if (Float.isInfinite(fM14671s2) || Float.isNaN(fM14671s2) || !hitTestResult.m185403B(fM14671s2, false)) {
                    return;
                }
                m14645S2(abstractC3066aM14642P2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, false, fM14671s2);
                return;
            }
            return;
        }
        if (abstractC3066aM14642P2 == null) {
            mo14380U2(hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer);
            return;
        }
        if (m14648W2(pointerPosition)) {
            m14644R2(abstractC3066aM14642P2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer);
            return;
        }
        float fM14671s22 = !isTouchEvent ? Float.POSITIVE_INFINITY : m14671s2(pointerPosition, m14636H2());
        if (Float.isInfinite(fM14671s22) || Float.isNaN(fM14671s22) || !hitTestResult.m185403B(fM14671s22, isInLayer)) {
            m14674t3(abstractC3066aM14642P2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer, fM14671s22);
        } else {
            m14645S2(abstractC3066aM14642P2, hitTestSource, pointerPosition, hitTestResult, isTouchEvent, isInLayer, fM14671s22);
        }
    }

    /* renamed from: U2 */
    public void mo14380U2(@NotNull f hitTestSource, long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        AbstractC3386l abstractC3386l = this.wrapped;
        if (abstractC3386l != null) {
            abstractC3386l.m14646T2(hitTestSource, m14626z2(abstractC3386l, pointerPosition, false, 2, null), hitTestResult, isTouchEvent, isInLayer);
        }
    }

    /* renamed from: V2 */
    public void m14647V2() {
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.invalidate();
            return;
        }
        AbstractC3386l abstractC3386l = this.wrappedBy;
        if (abstractC3386l != null) {
            abstractC3386l.m14647V2();
        }
    }

    /* renamed from: W2 */
    public final boolean m14648W2(long pointerPosition) {
        float fM61896m = C21061g.m61896m(pointerPosition);
        float fM61897n = C21061g.m61897n(pointerPosition);
        return fM61896m >= 0.0f && fM61897n >= 0.0f && fM61896m < ((float) mo13993o1()) && fM61897n < ((float) mo13994p0());
    }

    /* renamed from: X2 */
    public final boolean m14649X2() {
        if (this.layer != null && this.lastLayerAlpha <= 0.0f) {
            return true;
        }
        AbstractC3386l abstractC3386l = this.wrappedBy;
        if (abstractC3386l != null) {
            return abstractC3386l.m14649X2();
        }
        return false;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: Y1 */
    public void mo14548Y1() {
        C28691c c28691c = this.explicitLayer;
        if (c28691c != null) {
            mo13998x1(getPosition(), this.zIndex, c28691c);
        } else {
            mo13999z1(getPosition(), this.zIndex, this.layerBlock);
        }
    }

    /* renamed from: Y2 */
    public final long m14650Y2(long pointerPosition) {
        float fM61896m = C21061g.m61896m(pointerPosition);
        float fMax = Math.max(0.0f, fM61896m < 0.0f ? -fM61896m : fM61896m - mo13993o1());
        float fM61897n = C21061g.m61897n(pointerPosition);
        return C21062h.m61909a(fMax, Math.max(0.0f, fM61897n < 0.0f ? -fM61897n : fM61897n - mo13994p0()));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: Z */
    public long mo14050Z(long relativeToLocal) {
        return C59261e0.m185254b(getLayoutNode()).mo14708p(mo14056l0(relativeToLocal));
    }

    /* renamed from: Z2 */
    public final void m14651Z2() {
        getLayoutNode().getLayoutDelegate().m14426S();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // androidx.compose.p019ui.layout.InterfaceC3330n0, androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: a */
    public Object getParentData() {
        if (!getLayoutNode().getNodes().m185352r(C59293p0.m185387a(64))) {
            return null;
        }
        mo14379K2();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (Modifier.AbstractC3066a tail = getLayoutNode().getNodes().getTail(); tail != null; tail = tail.getParent()) {
            if ((C59293p0.m185387a(64) & tail.getKindSet()) != 0) {
                int iM185387a = C59293p0.m185387a(64);
                C59138b c59138b = null;
                AbstractC59275j abstractC59275jM185265g = tail;
                while (abstractC59275jM185265g != 0) {
                    if (abstractC59275jM185265g instanceof InterfaceC59313z0) {
                        objectRef.f160328d = ((InterfaceC59313z0) abstractC59275jM185265g).modifyParentData(getLayoutNode().getDensity(), objectRef.f160328d);
                    } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                        Modifier.AbstractC3066a delegate$ui_release = abstractC59275jM185265g.getDelegate();
                        int i14 = 0;
                        abstractC59275jM185265g = abstractC59275jM185265g;
                        while (delegate$ui_release != null) {
                            if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                i14++;
                                if (i14 == 1) {
                                    abstractC59275jM185265g = delegate$ui_release;
                                } else {
                                    if (c59138b == null) {
                                        c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                    }
                                    if (abstractC59275jM185265g != 0) {
                                        c59138b.m185067c(abstractC59275jM185265g);
                                        abstractC59275jM185265g = 0;
                                    }
                                    c59138b.m185067c(delegate$ui_release);
                                }
                            }
                            delegate$ui_release = delegate$ui_release.getChild();
                            abstractC59275jM185265g = abstractC59275jM185265g;
                        }
                        if (i14 == 1) {
                        }
                    }
                    abstractC59275jM185265g = C59269h.m185265g(c59138b);
                }
            }
        }
        return objectRef.f160328d;
    }

    /* renamed from: a3 */
    public void m14652a3() {
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.invalidate();
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: b */
    public final long mo14052b() {
        return getMeasuredSize();
    }

    /* renamed from: b3 */
    public final void m14653b3() {
        m14628A3(this.layerBlock, true);
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: c3 */
    public void m14654c3(int width, int height) {
        AbstractC3386l abstractC3386l;
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.mo14860f(C42770s.m134851a(width, height));
        } else if (getLayoutNode().mo13974G() && (abstractC3386l = this.wrappedBy) != null) {
            abstractC3386l.m14647V2();
        }
        m13988D1(C42770s.m134851a(width, height));
        if (this.layerBlock != null) {
            m14631C3(false);
        }
        int iM185387a = C59293p0.m185387a(4);
        boolean zM185396i = C59295q0.m185396i(iM185387a);
        Modifier.AbstractC3066a abstractC3066aMo14379K2 = mo14379K2();
        if (zM185396i || (abstractC3066aMo14379K2 = abstractC3066aMo14379K2.getParent()) != null) {
            for (Modifier.AbstractC3066a abstractC3066aM14643Q2 = m14643Q2(zM185396i); abstractC3066aM14643Q2 != null && (abstractC3066aM14643Q2.getAggregateChildKindSet() & iM185387a) != 0; abstractC3066aM14643Q2 = abstractC3066aM14643Q2.getChild()) {
                if ((abstractC3066aM14643Q2.getKindSet() & iM185387a) != 0) {
                    AbstractC59275j abstractC59275jM185265g = abstractC3066aM14643Q2;
                    C59138b c59138b = null;
                    while (abstractC59275jM185265g != 0) {
                        if (abstractC59275jM185265g instanceof InterfaceC59290o) {
                            ((InterfaceC59290o) abstractC59275jM185265g).onMeasureResultChanged();
                        } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                            Modifier.AbstractC3066a delegate$ui_release = abstractC59275jM185265g.getDelegate();
                            int i14 = 0;
                            abstractC59275jM185265g = abstractC59275jM185265g;
                            while (delegate$ui_release != null) {
                                if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                    i14++;
                                    if (i14 == 1) {
                                        abstractC59275jM185265g = delegate$ui_release;
                                    } else {
                                        if (c59138b == null) {
                                            c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                        }
                                        if (abstractC59275jM185265g != 0) {
                                            c59138b.m185067c(abstractC59275jM185265g);
                                            abstractC59275jM185265g = 0;
                                        }
                                        c59138b.m185067c(delegate$ui_release);
                                    }
                                }
                                delegate$ui_release = delegate$ui_release.getChild();
                                abstractC59275jM185265g = abstractC59275jM185265g;
                            }
                            if (i14 == 1) {
                            }
                        }
                        abstractC59275jM185265g = C59269h.m185265g(c59138b);
                    }
                }
                if (abstractC3066aM14643Q2 == abstractC3066aMo14379K2) {
                    break;
                }
            }
        }
        InterfaceC3387m owner = getLayoutNode().getOwner();
        if (owner != null) {
            owner.mo14709q(getLayoutNode());
        }
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return (this.layer == null || this.released || !getLayoutNode().m14235M0()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* renamed from: d3 */
    public final void m14655d3() {
        Modifier.AbstractC3066a parent;
        if (m14641O2(C59293p0.m185387a(128))) {
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                int iM185387a = C59293p0.m185387a(128);
                boolean zM185396i = C59295q0.m185396i(iM185387a);
                if (!zM185396i) {
                    parent = mo14379K2().getParent();
                    if (parent == null) {
                    }
                    Unit unit = Unit.f159932a;
                    companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                }
                parent = mo14379K2();
                for (Modifier.AbstractC3066a abstractC3066aM14643Q2 = m14643Q2(zM185396i); abstractC3066aM14643Q2 != null && (abstractC3066aM14643Q2.getAggregateChildKindSet() & iM185387a) != 0; abstractC3066aM14643Q2 = abstractC3066aM14643Q2.getChild()) {
                    if ((abstractC3066aM14643Q2.getKindSet() & iM185387a) != 0) {
                        C59138b c59138b = null;
                        AbstractC59275j abstractC59275jM185265g = abstractC3066aM14643Q2;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59306w) {
                                ((InterfaceC59306w) abstractC59275jM185265g).mo279716onRemeasuredozmzZPI(getMeasuredSize());
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate$ui_release = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate$ui_release != null) {
                                    if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate$ui_release;
                                        } else {
                                            if (c59138b == null) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b.m185067c(delegate$ui_release);
                                        }
                                    }
                                    delegate$ui_release = delegate$ui_release.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    if (abstractC3066aM14643Q2 == parent) {
                        break;
                    }
                }
                Unit unit2 = Unit.f159932a;
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: e3 */
    public final void m14656e3() {
        int iM185387a = C59293p0.m185387a(128);
        boolean zM185396i = C59295q0.m185396i(iM185387a);
        Modifier.AbstractC3066a abstractC3066aMo14379K2 = mo14379K2();
        if (!zM185396i && (abstractC3066aMo14379K2 = abstractC3066aMo14379K2.getParent()) == null) {
            return;
        }
        for (Modifier.AbstractC3066a abstractC3066aM14643Q2 = m14643Q2(zM185396i); abstractC3066aM14643Q2 != null && (abstractC3066aM14643Q2.getAggregateChildKindSet() & iM185387a) != 0; abstractC3066aM14643Q2 = abstractC3066aM14643Q2.getChild()) {
            if ((abstractC3066aM14643Q2.getKindSet() & iM185387a) != 0) {
                AbstractC59275j abstractC59275jM185265g = abstractC3066aM14643Q2;
                C59138b c59138b = null;
                while (abstractC59275jM185265g != 0) {
                    if (abstractC59275jM185265g instanceof InterfaceC59306w) {
                        ((InterfaceC59306w) abstractC59275jM185265g).onPlaced(this);
                    } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                        Modifier.AbstractC3066a delegate$ui_release = abstractC59275jM185265g.getDelegate();
                        int i14 = 0;
                        abstractC59275jM185265g = abstractC59275jM185265g;
                        while (delegate$ui_release != null) {
                            if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                i14++;
                                if (i14 == 1) {
                                    abstractC59275jM185265g = delegate$ui_release;
                                } else {
                                    if (c59138b == null) {
                                        c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                    }
                                    if (abstractC59275jM185265g != 0) {
                                        c59138b.m185067c(abstractC59275jM185265g);
                                        abstractC59275jM185265g = 0;
                                    }
                                    c59138b.m185067c(delegate$ui_release);
                                }
                            }
                            delegate$ui_release = delegate$ui_release.getChild();
                            abstractC59275jM185265g = abstractC59275jM185265g;
                        }
                        if (i14 == 1) {
                        }
                    }
                    abstractC59275jM185265g = C59269h.m185265g(c59138b);
                }
            }
            if (abstractC3066aM14643Q2 == abstractC3066aMo14379K2) {
                return;
            }
        }
    }

    /* renamed from: f3 */
    public final void m14657f3() {
        this.released = true;
        this.invalidateParentLayer.invoke();
        m14661l3();
    }

    /* renamed from: g3 */
    public void mo14381g3(@NotNull InterfaceC3162d0 canvas, C28691c graphicsLayer) {
        AbstractC3386l abstractC3386l = this.wrapped;
        if (abstractC3386l != null) {
            abstractC3386l.m14673t2(canvas, graphicsLayer);
        }
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return getLayoutNode().getDensity().getDensity();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return getLayoutNode().getLayoutDirection();
    }

    /* renamed from: h3 */
    public final void m14658h3(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock, C28691c explicitLayer) {
        if (explicitLayer != null) {
            if (!(layerBlock == null)) {
                C56809a.m177182a("both ways to create layers shouldn't be used together");
            }
            if (this.explicitLayer != explicitLayer) {
                this.explicitLayer = null;
                m14607B3(this, null, false, 2, null);
                this.explicitLayer = explicitLayer;
            }
            if (this.layer == null) {
                InterfaceC59307w0 interfaceC59307w0Mo14702h = C59261e0.m185254b(getLayoutNode()).mo14702h(this.drawBlock, this.invalidateParentLayer, explicitLayer);
                interfaceC59307w0Mo14702h.mo14860f(getMeasuredSize());
                interfaceC59307w0Mo14702h.mo14864j(position);
                this.layer = interfaceC59307w0Mo14702h;
                getLayoutNode().m14211D1(true);
                this.invalidateParentLayer.invoke();
            }
        } else {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
                m14607B3(this, null, false, 2, null);
            }
            m14607B3(this, layerBlock, false, 2, null);
        }
        if (!C42765n.m134809i(getPosition(), position)) {
            m14666p3(position);
            getLayoutNode().getLayoutDelegate().getMeasurePassDelegate().m14510Z1();
            InterfaceC59307w0 interfaceC59307w0 = this.layer;
            if (interfaceC59307w0 != null) {
                interfaceC59307w0.mo14864j(position);
            } else {
                AbstractC3386l abstractC3386l = this.wrappedBy;
                if (abstractC3386l != null) {
                    abstractC3386l.m14647V2();
                }
            }
            m14542S1(this);
            InterfaceC3387m owner = getLayoutNode().getOwner();
            if (owner != null) {
                owner.mo14709q(getLayoutNode());
            }
        }
        this.zIndex = zIndex;
        if (getIsPlacingForAlignment()) {
            return;
        }
        m14532I1(mo14537N1());
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    @NotNull
    /* renamed from: i0 */
    public C21063i mo14054i0(@NotNull InterfaceC3348w sourceCoordinates, boolean clipBounds) {
        if (!isAttached()) {
            C56809a.m177183b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!sourceCoordinates.isAttached()) {
            C56809a.m177183b("LayoutCoordinates " + sourceCoordinates + " is not attached!");
        }
        AbstractC3386l abstractC3386lM14676u3 = m14676u3(sourceCoordinates);
        abstractC3386lM14676u3.m14651Z2();
        AbstractC3386l abstractC3386lM14679x2 = m14679x2(abstractC3386lM14676u3);
        MutableRect mutableRectM14637I2 = m14637I2();
        mutableRectM14637I2.m61880i(0.0f);
        mutableRectM14637I2.m61882k(0.0f);
        mutableRectM14637I2.m61881j(C42769r.m134846g(sourceCoordinates.mo14052b()));
        mutableRectM14637I2.m61879h(C42769r.m134845f(sourceCoordinates.mo14052b()));
        AbstractC3386l abstractC3386l = abstractC3386lM14676u3;
        while (abstractC3386l != abstractC3386lM14679x2) {
            boolean z14 = clipBounds;
            m14620k3(abstractC3386l, mutableRectM14637I2, z14, false, 4, null);
            if (mutableRectM14637I2.m61877f()) {
                return C21063i.INSTANCE.m61942a();
            }
            abstractC3386l = abstractC3386l.wrappedBy;
            Intrinsics.m123812g(abstractC3386l);
            clipBounds = z14;
        }
        m14665p2(abstractC3386lM14679x2, mutableRectM14637I2, clipBounds);
        return C21060f.m61883a(mutableRectM14637I2);
    }

    /* renamed from: i3 */
    public final void m14659i3(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock, C28691c layer) {
        m14658h3(C42765n.m134814n(position, getApparentToRealOffset()), zIndex, layerBlock, layer);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    public boolean isAttached() {
        return mo14379K2().getIsAttached();
    }

    /* renamed from: j3 */
    public final void m14660j3(@NotNull MutableRect bounds, boolean clipBounds, boolean clipToMinimumTouchTargetSize) {
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            if (this.isClipping) {
                if (clipToMinimumTouchTargetSize) {
                    long jM14636H2 = m14636H2();
                    float fM61968i = C21067m.m61968i(jM14636H2) / 2.0f;
                    float fM61966g = C21067m.m61966g(jM14636H2) / 2.0f;
                    bounds.m61876e(-fM61968i, -fM61966g, C42769r.m134846g(mo14052b()) + fM61968i, C42769r.m134845f(mo14052b()) + fM61966g);
                } else if (clipBounds) {
                    bounds.m61876e(0.0f, 0.0f, C42769r.m134846g(mo14052b()), C42769r.m134845f(mo14052b()));
                }
                if (bounds.m61877f()) {
                    return;
                }
            }
            interfaceC59307w0.mo14855a(bounds, false);
        }
        float fM134810j = C42765n.m134810j(getPosition());
        bounds.m61880i(bounds.getLeft() + fM134810j);
        bounds.m61881j(bounds.getRight() + fM134810j);
        float fM134811k = C42765n.m134811k(getPosition());
        bounds.m61882k(bounds.getTop() + fM134811k);
        bounds.m61879h(bounds.getBottom() + fM134811k);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: k0 */
    public final InterfaceC3348w mo14055k0() {
        if (!isAttached()) {
            C56809a.m177183b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m14651Z2();
        return getLayoutNode().m14297o0().wrappedBy;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: l0 */
    public long mo14056l0(long relativeToLocal) {
        if (!isAttached()) {
            C56809a.m177183b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m14651Z2();
        long jM14625w3 = relativeToLocal;
        for (AbstractC3386l abstractC3386l = this; abstractC3386l != null; abstractC3386l = abstractC3386l.wrappedBy) {
            jM14625w3 = m14625w3(abstractC3386l, jM14625w3, false, 2, null);
        }
        return jM14625w3;
    }

    /* renamed from: l3 */
    public final void m14661l3() {
        if (this.layer != null) {
            if (this.explicitLayer != null) {
                this.explicitLayer = null;
            }
            m14607B3(this, null, false, 2, null);
            LayoutNode.m14200w1(getLayoutNode(), false, 1, null);
        }
    }

    /* renamed from: m3 */
    public final void m14662m3(boolean z14) {
        this.forceMeasureWithLookaheadConstraints = z14;
    }

    /* renamed from: n3 */
    public final void m14663n3(boolean z14) {
        this.forcePlaceWithLookaheadOffset = z14;
    }

    /* renamed from: o3 */
    public void m14664o3(@NotNull InterfaceC3324l0 interfaceC3324l0) {
        InterfaceC3324l0 interfaceC3324l02 = this._measureResult;
        if (interfaceC3324l0 != interfaceC3324l02) {
            this._measureResult = interfaceC3324l0;
            if (interfaceC3324l02 == null || interfaceC3324l0.getWidth() != interfaceC3324l02.getWidth() || interfaceC3324l0.getHeight() != interfaceC3324l02.getHeight()) {
                m14654c3(interfaceC3324l0.getWidth(), interfaceC3324l0.getHeight());
            }
            Map<AbstractC3290a, Integer> map = this.oldAlignmentLines;
            if (((map == null || map.isEmpty()) && interfaceC3324l0.mo7684v().isEmpty()) || Intrinsics.m123810e(interfaceC3324l0.mo7684v(), this.oldAlignmentLines)) {
                return;
            }
            m14629B2().getAlignmentLines().m185228m();
            Map linkedHashMap = this.oldAlignmentLines;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(interfaceC3324l0.mo7684v());
        }
    }

    /* renamed from: p2 */
    public final void m14665p2(AbstractC3386l ancestor, MutableRect rect, boolean clipBounds) {
        if (ancestor == this) {
            return;
        }
        AbstractC3386l abstractC3386l = this.wrappedBy;
        if (abstractC3386l != null) {
            abstractC3386l.m14665p2(ancestor, rect, clipBounds);
        }
        m14627A2(rect, clipBounds);
    }

    /* renamed from: p3 */
    public void m14666p3(long j14) {
        this.position = j14;
    }

    /* renamed from: q2 */
    public final long m14667q2(AbstractC3386l ancestor, long offset, boolean includeMotionFrameOfReference) {
        if (ancestor == this) {
            return offset;
        }
        AbstractC3386l abstractC3386l = this.wrappedBy;
        return (abstractC3386l == null || Intrinsics.m123810e(ancestor, abstractC3386l)) ? m14681y2(offset, includeMotionFrameOfReference) : m14681y2(abstractC3386l.m14667q2(ancestor, offset, includeMotionFrameOfReference), includeMotionFrameOfReference);
    }

    /* renamed from: q3 */
    public final void m14668q3(AbstractC3386l abstractC3386l) {
        this.wrapped = abstractC3386l;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: r */
    public long mo14057r(long relativeToScreen) {
        if (!isAttached()) {
            C56809a.m177183b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return mo14058s0(C3350x.m14159d(this), C59261e0.m185254b(getLayoutNode()).mo14779r(relativeToScreen));
    }

    /* renamed from: r2 */
    public final long m14669r2(long minimumTouchTargetSize) {
        return C21068n.m61976a(Math.max(0.0f, (C21067m.m61968i(minimumTouchTargetSize) - mo13993o1()) / 2.0f), Math.max(0.0f, (C21067m.m61966g(minimumTouchTargetSize) - mo13994p0()) / 2.0f));
    }

    /* renamed from: r3 */
    public final void m14670r3(AbstractC3386l abstractC3386l) {
        this.wrappedBy = abstractC3386l;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: s0 */
    public long mo14058s0(@NotNull InterfaceC3348w sourceCoordinates, long relativeToSource) {
        return mo14048M(sourceCoordinates, relativeToSource, true);
    }

    /* renamed from: s2 */
    public final float m14671s2(long pointerPosition, long minimumTouchTargetSize) {
        if (mo13993o1() >= C21067m.m61968i(minimumTouchTargetSize) && mo13994p0() >= C21067m.m61966g(minimumTouchTargetSize)) {
            return Float.POSITIVE_INFINITY;
        }
        long jM14669r2 = m14669r2(minimumTouchTargetSize);
        float fM61968i = C21067m.m61968i(jM14669r2);
        float fM61966g = C21067m.m61966g(jM14669r2);
        long jM14650Y2 = m14650Y2(pointerPosition);
        if ((fM61968i > 0.0f || fM61966g > 0.0f) && C21061g.m61896m(jM14650Y2) <= fM61968i && C21061g.m61897n(jM14650Y2) <= fM61966g) {
            return C21061g.m61895l(jM14650Y2);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: s3 */
    public final boolean m14672s3() {
        Modifier.AbstractC3066a abstractC3066aM14643Q2 = m14643Q2(C59295q0.m185396i(C59293p0.m185387a(16)));
        if (abstractC3066aM14643Q2 != null && abstractC3066aM14643Q2.getIsAttached()) {
            int iM185387a = C59293p0.m185387a(16);
            if (!abstractC3066aM14643Q2.getNode().getIsAttached()) {
                C56809a.m177183b("visitLocalDescendants called on an unattached node");
            }
            Modifier.AbstractC3066a node = abstractC3066aM14643Q2.getNode();
            if ((node.getAggregateChildKindSet() & iM185387a) != 0) {
                while (node != null) {
                    if ((node.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = node;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59256c1) {
                                if (((InterfaceC59256c1) abstractC59275jM185265g).mo9030D1()) {
                                    return true;
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate$ui_release = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                while (delegate$ui_release != null) {
                                    if ((delegate$ui_release.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate$ui_release;
                                        } else {
                                            if (c59138b == null) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b.m185067c(delegate$ui_release);
                                        }
                                    }
                                    delegate$ui_release = delegate$ui_release.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    node = node.getChild();
                }
            }
        }
        return false;
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return getLayoutNode().getDensity().getFontScale();
    }

    /* renamed from: t2 */
    public final void m14673t2(@NotNull InterfaceC3162d0 canvas, C28691c graphicsLayer) {
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.mo14856b(canvas, graphicsLayer);
            return;
        }
        float fM134810j = C42765n.m134810j(getPosition());
        float fM134811k = C42765n.m134811k(getPosition());
        canvas.mo13196b(fM134810j, fM134811k);
        m14677v2(canvas, graphicsLayer);
        canvas.mo13196b(-fM134810j, -fM134811k);
    }

    /* renamed from: t3 */
    public final void m14674t3(Modifier.AbstractC3066a abstractC3066a, f fVar, long j14, C59296r c59296r, boolean z14, boolean z15, float f14) {
        if (abstractC3066a == null) {
            mo14380U2(fVar, j14, c59296r, z14, z15);
        } else if (fVar.mo14685b(abstractC3066a)) {
            c59296r.m185406E(abstractC3066a, f14, z15, new k(abstractC3066a, fVar, j14, c59296r, z14, z15, f14));
        } else {
            m14674t3(C59291o0.m185385b(abstractC3066a, fVar.mo14684a(), C59293p0.m185387a(2)), fVar, j14, c59296r, z14, z15, f14);
        }
    }

    /* renamed from: u2 */
    public final void m14675u2(@NotNull InterfaceC3162d0 canvas, @NotNull InterfaceC3187j1 paint) {
        canvas.m13263j(new C21063i(0.5f, 0.5f, C42769r.m134846g(getMeasuredSize()) - 0.5f, C42769r.m134845f(getMeasuredSize()) - 0.5f), paint);
    }

    /* renamed from: u3 */
    public final AbstractC3386l m14676u3(InterfaceC3348w interfaceC3348w) {
        AbstractC3386l abstractC3386lM14051a;
        C3309g0 c3309g0 = interfaceC3348w instanceof C3309g0 ? (C3309g0) interfaceC3348w : null;
        if (c3309g0 != null && (abstractC3386lM14051a = c3309g0.m14051a()) != null) {
            return abstractC3386lM14051a;
        }
        Intrinsics.m123813h(interfaceC3348w, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (AbstractC3386l) interfaceC3348w;
    }

    /* renamed from: v2 */
    public final void m14677v2(InterfaceC3162d0 canvas, C28691c graphicsLayer) {
        Modifier.AbstractC3066a abstractC3066aM14642P2 = m14642P2(C59293p0.m185387a(4));
        if (abstractC3066aM14642P2 == null) {
            mo14381g3(canvas, graphicsLayer);
        } else {
            getLayoutNode().m14268c0().m185243a(canvas, C42770s.m134855e(mo14052b()), this, abstractC3066aM14642P2, graphicsLayer);
        }
    }

    /* renamed from: v3 */
    public long m14678v3(long position, boolean includeMotionFrameOfReference) {
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            position = interfaceC59307w0.mo14859e(position, false);
        }
        return (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) ? C42766o.m134821c(position, getPosition()) : position;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h, p501p1.InterfaceC59270h0
    @NotNull
    /* renamed from: w0, reason: from getter */
    public LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    /* renamed from: w2 */
    public abstract void mo14382w2();

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: x1 */
    public void mo13998x1(long position, float zIndex, @NotNull C28691c layer) {
        if (!this.forcePlaceWithLookaheadOffset) {
            m14658h3(position, zIndex, null, layer);
            return;
        }
        AbstractC3383i abstractC3383iMo14376G2 = getLookaheadDelegate();
        Intrinsics.m123812g(abstractC3383iMo14376G2);
        m14658h3(abstractC3383iMo14376G2.getPosition(), zIndex, null, layer);
    }

    @NotNull
    /* renamed from: x2 */
    public final AbstractC3386l m14679x2(@NotNull AbstractC3386l other) {
        LayoutNode layoutNode = other.getLayoutNode();
        LayoutNode layoutNode2 = getLayoutNode();
        if (layoutNode == layoutNode2) {
            Modifier.AbstractC3066a abstractC3066aMo14379K2 = other.mo14379K2();
            Modifier.AbstractC3066a abstractC3066aMo14379K22 = mo14379K2();
            int iM185387a = C59293p0.m185387a(2);
            if (!abstractC3066aMo14379K22.getNode().getIsAttached()) {
                C56809a.m177183b("visitLocalAncestors called on an unattached node");
            }
            for (Modifier.AbstractC3066a parent = abstractC3066aMo14379K22.getNode().getParent(); parent != null; parent = parent.getParent()) {
                if ((parent.getKindSet() & iM185387a) != 0 && parent == abstractC3066aMo14379K2) {
                    return other;
                }
            }
            return this;
        }
        while (layoutNode.getDepth() > layoutNode2.getDepth()) {
            layoutNode = layoutNode.m14301q0();
            Intrinsics.m123812g(layoutNode);
        }
        while (layoutNode2.getDepth() > layoutNode.getDepth()) {
            layoutNode2 = layoutNode2.m14301q0();
            Intrinsics.m123812g(layoutNode2);
        }
        while (layoutNode != layoutNode2) {
            layoutNode = layoutNode.m14301q0();
            layoutNode2 = layoutNode2.m14301q0();
            if (layoutNode == null || layoutNode2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode2 != getLayoutNode()) {
            if (layoutNode != other.getLayoutNode()) {
                return layoutNode.m14243Q();
            }
            return other;
        }
        return this;
    }

    @NotNull
    /* renamed from: x3 */
    public final C21063i m14680x3() {
        if (!isAttached()) {
            return C21063i.INSTANCE.m61942a();
        }
        InterfaceC3348w interfaceC3348wM14159d = C3350x.m14159d(this);
        MutableRect mutableRectM14637I2 = m14637I2();
        long jM14669r2 = m14669r2(m14636H2());
        mutableRectM14637I2.m61880i(-C21067m.m61968i(jM14669r2));
        mutableRectM14637I2.m61882k(-C21067m.m61966g(jM14669r2));
        mutableRectM14637I2.m61881j(mo13993o1() + C21067m.m61968i(jM14669r2));
        mutableRectM14637I2.m61879h(mo13994p0() + C21067m.m61966g(jM14669r2));
        while (this != interfaceC3348wM14159d) {
            this.m14660j3(mutableRectM14637I2, false, true);
            if (mutableRectM14637I2.m61877f()) {
                return C21063i.INSTANCE.m61942a();
            }
            this = this.wrappedBy;
            Intrinsics.m123812g(this);
        }
        return C21060f.m61883a(mutableRectM14637I2);
    }

    /* renamed from: y2 */
    public long m14681y2(long position, boolean includeMotionFrameOfReference) {
        if (includeMotionFrameOfReference || !getIsPlacedUnderMotionFrameOfReference()) {
            position = C42766o.m134820b(position, getPosition());
        }
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        return interfaceC59307w0 != null ? interfaceC59307w0.mo14859e(position, true) : position;
    }

    /* renamed from: y3 */
    public final void m14682y3(AbstractC3386l ancestor, float[] matrix) {
        if (Intrinsics.m123810e(ancestor, this)) {
            return;
        }
        AbstractC3386l abstractC3386l = this.wrappedBy;
        Intrinsics.m123812g(abstractC3386l);
        abstractC3386l.m14682y3(ancestor, matrix);
        if (!C42765n.m134809i(getPosition(), C42765n.INSTANCE.m134818a())) {
            float[] fArr = f19179T;
            C3171f1.m13287h(fArr);
            C3171f1.m13296q(fArr, -C42765n.m134810j(getPosition()), -C42765n.m134811k(getPosition()), 0.0f, 4, null);
            C3171f1.m13293n(matrix, fArr);
        }
        InterfaceC59307w0 interfaceC59307w0 = this.layer;
        if (interfaceC59307w0 != null) {
            interfaceC59307w0.mo14863i(matrix);
        }
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: z1 */
    public void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
        if (!this.forcePlaceWithLookaheadOffset) {
            m14658h3(position, zIndex, layerBlock, null);
            return;
        }
        AbstractC3383i abstractC3383iMo14376G2 = getLookaheadDelegate();
        Intrinsics.m123812g(abstractC3383iMo14376G2);
        m14658h3(abstractC3383iMo14376G2.getPosition(), zIndex, layerBlock, null);
    }

    /* renamed from: z3 */
    public final void m14683z3(AbstractC3386l ancestor, float[] matrix) {
        while (!Intrinsics.m123810e(this, ancestor)) {
            InterfaceC59307w0 interfaceC59307w0 = this.layer;
            if (interfaceC59307w0 != null) {
                interfaceC59307w0.mo14857c(matrix);
            }
            if (!C42765n.m134809i(this.getPosition(), C42765n.INSTANCE.m134818a())) {
                float[] fArr = f19179T;
                C3171f1.m13287h(fArr);
                C3171f1.m13296q(fArr, C42765n.m134810j(r0), C42765n.m134811k(r0), 0.0f, 4, null);
                C3171f1.m13293n(matrix, fArr);
            }
            this = this.wrappedBy;
            Intrinsics.m123812g(this);
        }
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    @NotNull
    /* renamed from: L1 */
    public InterfaceC3348w mo14535L1() {
        return this;
    }
}

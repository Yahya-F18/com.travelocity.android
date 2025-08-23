package androidx.compose.p019ui.node;

import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.InterfaceC3077e;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3294b0;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.p019ui.layout.ModifierInfo;
import androidx.compose.p019ui.node.C3380f;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3535u1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.viewinterop.AndroidViewHolder;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Comparator;
import java.util.List;
import kotlin.InterfaceC53452j;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42753b;
import p396l2.C42762k;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59248a;
import p501p1.AbstractC59275j;
import p501p1.C59255c0;
import p501p1.C59261e0;
import p501p1.C59269h;
import p501p1.C59276j0;
import p501p1.C59285m0;
import p501p1.C59293p0;
import p501p1.C59295q0;
import p501p1.C59296r;
import p501p1.C59302u;
import p501p1.InterfaceC59251b;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59306w;
import p501p1.InterfaceC59307w0;
import p501p1.InterfaceC59309x0;
import p659v1.C77026k;
import p659v1.C77028m;

/* compiled from: LayoutNode.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 °\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0007È\u0001\u0082\u0001è\u0002\u007fB\u001b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\u000eH\u0000¢\u0006\u0004\b$\u0010\u0010J\u0017\u0010'\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0000H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010\u0010J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0000¢\u0006\u0004\b1\u0010\u0010J'\u00104\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0000¢\u0006\u0004\b6\u0010\u0010J\u0017\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\b;\u0010\u0010J\u000f\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bB\u0010@J\u0015\u0010C\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\bC\u0010@J\u0015\u0010D\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\bE\u0010@J\u0015\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bF\u0010@J\u0015\u0010G\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\bG\u0010@J\u0015\u0010H\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n¢\u0006\u0004\bH\u0010@J\u000f\u0010I\u001a\u00020\u000eH\u0000¢\u0006\u0004\bI\u0010\u0010J\u000f\u0010J\u001a\u00020\u000eH\u0000¢\u0006\u0004\bJ\u0010\u0010J\u001f\u0010L\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\n2\u0006\u0010K\u001a\u00020\nH\u0000¢\u0006\u0004\bL\u00100J\u000f\u0010M\u001a\u00020\u000eH\u0000¢\u0006\u0004\bM\u0010\u0010J\u000f\u0010N\u001a\u00020\u000eH\u0000¢\u0006\u0004\bN\u0010\u0010J!\u0010S\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020O2\b\u0010R\u001a\u0004\u0018\u00010QH\u0000¢\u0006\u0004\bS\u0010TJ6\u0010[\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020W2\b\b\u0002\u0010Y\u001a\u00020\b2\b\b\u0002\u0010Z\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b[\u0010\\J6\u0010^\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020U2\u0006\u0010]\u001a\u00020W2\b\b\u0002\u0010Y\u001a\u00020\b2\b\b\u0002\u0010Z\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b^\u0010\\J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u0000H\u0000¢\u0006\u0004\b`\u0010\u0014J-\u0010d\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\b2\b\b\u0002\u0010b\u001a\u00020\b2\b\b\u0002\u0010c\u001a\u00020\bH\u0000¢\u0006\u0004\bd\u0010eJ-\u0010f\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\b2\b\b\u0002\u0010b\u001a\u00020\b2\b\b\u0002\u0010c\u001a\u00020\bH\u0000¢\u0006\u0004\bf\u0010eJ\u000f\u0010g\u001a\u00020\u000eH\u0000¢\u0006\u0004\bg\u0010\u0010J\u000f\u0010h\u001a\u00020\u000eH\u0000¢\u0006\u0004\bh\u0010\u0010J\u0019\u0010i\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\bH\u0000¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\u000e2\b\b\u0002\u0010a\u001a\u00020\bH\u0000¢\u0006\u0004\bk\u0010jJ\u000f\u0010K\u001a\u00020\u000eH\u0000¢\u0006\u0004\bK\u0010\u0010J\u0015\u0010n\u001a\b\u0012\u0004\u0012\u00020m0lH\u0016¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\u000eH\u0000¢\u0006\u0004\bp\u0010\u0010J\u001e\u0010s\u001a\u00020\b2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010qH\u0000ø\u0001\u0000¢\u0006\u0004\bs\u0010tJ\u001e\u0010u\u001a\u00020\b2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010qH\u0000ø\u0001\u0000¢\u0006\u0004\bu\u0010tJ\u000f\u0010v\u001a\u00020\u000eH\u0000¢\u0006\u0004\bv\u0010\u0010J\u000f\u0010w\u001a\u00020\u000eH\u0000¢\u0006\u0004\bw\u0010\u0010J\u000f\u0010x\u001a\u00020\u000eH\u0000¢\u0006\u0004\bx\u0010\u0010J\u000f\u0010y\u001a\u00020\u000eH\u0000¢\u0006\u0004\by\u0010\u0010J\u000f\u0010z\u001a\u00020\u000eH\u0016¢\u0006\u0004\bz\u0010\u0010J\u000f\u0010{\u001a\u00020\u000eH\u0016¢\u0006\u0004\b{\u0010\u0010J\u000f\u0010|\u001a\u00020\u000eH\u0000¢\u0006\u0004\b|\u0010\u0010J\u000f\u0010}\u001a\u00020\u000eH\u0000¢\u0006\u0004\b}\u0010\u0010J\u000f\u0010~\u001a\u00020\u000eH\u0016¢\u0006\u0004\b~\u0010\u0010J\u000f\u0010\u007f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u007f\u0010\u0010J\u0011\u0010\u0080\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0010R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0081\u0001R(\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R8\u0010\u008b\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020\n8W@WX\u0097\u000e¢\u0006\u001e\n\u0005\b\u007f\u0010\u0083\u0001\u0012\u0005\b\u008a\u0001\u0010\u0010\u001a\u0006\b\u0089\u0001\u0010\u0085\u0001\"\u0006\b\u0082\u0001\u0010\u0087\u0001R'\u0010\u008f\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bz\u0010\u0081\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0005\b\u008e\u0001\u0010jR5\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00008\u0000@BX\u0080\u000e¢\u0006\u0017\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0005\b\u0095\u0001\u0010\u0014R\u0019\u0010\u0098\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0083\u0001R\u001e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\"\u0010 \u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¡\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010\u0081\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0092\u0001R,\u00108\u001a\u0004\u0018\u0001072\t\u0010\u0088\u0001\u001a\u0004\u0018\u0001078\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b{\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R3\u0010®\u0001\u001a\f\u0018\u00010¦\u0001j\u0005\u0018\u0001`§\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R(\u0010\u0015\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010\u0083\u0001\u001a\u0006\b°\u0001\u0010\u0085\u0001\"\u0006\b±\u0001\u0010\u0087\u0001R\u0019\u0010³\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u0081\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001e\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010\u009f\u0001R\u0018\u0010º\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001f\u0010\u0081\u0001R3\u0010Á\u0001\u001a\u00030»\u00012\b\u0010¼\u0001\u001a\u00030»\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b9\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\b\u0091\u0001\u0010À\u0001R\u001a\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010Â\u0001R3\u0010Ê\u0001\u001a\u00030Ä\u00012\b\u0010¼\u0001\u001a\u00030Ä\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b#\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R3\u0010Ñ\u0001\u001a\u00030Ë\u00012\b\u0010¼\u0001\u001a\u00030Ë\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b\u0017\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R4\u0010Ø\u0001\u001a\u00030Ò\u00012\b\u0010¼\u0001\u001a\u00030Ò\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b\u009e\u0001\u0010×\u0001R3\u0010Þ\u0001\u001a\u00030Ù\u00012\b\u0010¼\u0001\u001a\u00030Ù\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0005\b;\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\b\u009a\u0001\u0010Ý\u0001R)\u0010å\u0001\u001a\u00030ß\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bK\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010æ\u0001\u001a\u00030ß\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bS\u0010à\u0001R/\u0010ë\u0001\u001a\u00020\b8\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\bç\u0001\u0010\u0081\u0001\u0012\u0005\bê\u0001\u0010\u0010\u001a\u0006\bè\u0001\u0010\u008d\u0001\"\u0005\bé\u0001\u0010jR \u0010ñ\u0001\u001a\u00030ì\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bí\u0001\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R \u0010ö\u0001\u001a\u00030ò\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bè\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R,\u0010þ\u0001\u001a\u0005\u0018\u00010÷\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R\u001c\u0010\u0082\u0002\u001a\u0005\u0018\u00010ÿ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R(\u0010\u0086\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0083\u0002\u0010\u0081\u0001\u001a\u0006\b\u0084\u0002\u0010\u008d\u0001\"\u0005\b\u0085\u0002\u0010jR\u0019\u0010\u0089\u0002\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u001b\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0088\u0002R8\u0010\u0092\u0002\u001a\u0011\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u008c\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R8\u0010\u0095\u0002\u001a\u0011\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u008c\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008d\u0002\u001a\u0006\b\u0093\u0002\u0010\u008f\u0002\"\u0006\b\u0094\u0002\u0010\u0091\u0002R(\u0010\u0098\u0002\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÛ\u0001\u0010\u0081\u0001\u001a\u0006\b\u0096\u0002\u0010\u008d\u0001\"\u0005\b\u0097\u0002\u0010jR*\u0010\u009a\u0002\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\bÆ\u0001\u0010\u0081\u0001\u001a\u0006\b\u0099\u0002\u0010\u008d\u0001R\u0018\u0010\u009e\u0002\u001a\u00030\u009b\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u001a\u0010¡\u0002\u001a\u0005\u0018\u00010ÿ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u0016\u0010¤\u0002\u001a\u0004\u0018\u00010\b8F¢\u0006\b\u001a\u0006\b¢\u0002\u0010£\u0002R\u001c\u0010¦\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000l8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¥\u0002\u0010oR\u001d\u0010¨\u0002\u001a\t\u0012\u0005\u0012\u00030§\u00020l8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0002\u0010oR\u001d\u0010©\u0002\u001a\t\u0012\u0005\u0012\u00030§\u00020l8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bø\u0001\u0010oR\u001e\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000\u009d\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bª\u0002\u0010«\u0002R\u001c\u0010\u00ad\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000l8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010oR\u0019\u0010¯\u0002\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010\u0094\u0001R\u0017\u0010±\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\b\u001a\u0006\b°\u0002\u0010\u008d\u0001R\u0018\u0010µ\u0002\u001a\u00030²\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b³\u0002\u0010´\u0002R\u001f\u0010¹\u0002\u001a\n\u0018\u00010¶\u0002R\u00030ò\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b·\u0002\u0010¸\u0002R\u001d\u0010½\u0002\u001a\b0º\u0002R\u00030ò\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010¼\u0002R\u001a\u0010¿\u0002\u001a\u0005\u0018\u00010´\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010¾\u0002R%\u0010Â\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000\u009d\u00018@X\u0081\u0004¢\u0006\u000f\u0012\u0005\bÁ\u0002\u0010\u0010\u001a\u0006\bÀ\u0002\u0010«\u0002R\u0017\u0010Ä\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÃ\u0002\u0010\u008d\u0001R\u0017\u0010Æ\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÅ\u0002\u0010\u008d\u0001R\u0016\u0010A\u001a\u00020\n8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0002\u0010\u0085\u0001R\u0016\u0010>\u001a\u00020\n8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÈ\u0002\u0010\u0085\u0001R\u0017\u0010É\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bç\u0001\u0010\u008d\u0001R\u0018\u0010Í\u0002\u001a\u00030Ê\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bË\u0002\u0010Ì\u0002R\u0017\u0010Î\u0002\u001a\u00020\b8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010\u008d\u0001R\u0014\u0010Ð\u0002\u001a\u00020\b8F¢\u0006\b\u001a\u0006\bÏ\u0002\u0010\u008d\u0001R\u0017\u0010Ò\u0002\u001a\u00020\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÑ\u0002\u0010\u0085\u0001R\u0018\u0010Ô\u0002\u001a\u00030ß\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÓ\u0002\u0010â\u0001R\u0018\u0010Ö\u0002\u001a\u00030ß\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÕ\u0002\u0010â\u0001R\u0018\u0010Ø\u0002\u001a\u00030ÿ\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b×\u0002\u0010 \u0002R\u0018\u0010Ú\u0002\u001a\u00030ÿ\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÙ\u0002\u0010 \u0002R\u0017\u0010Û\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bí\u0001\u0010\u008d\u0001R(\u0010\u001e\u001a\u00020\u001d2\u0007\u0010¼\u0001\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bÜ\u0002\u0010Ý\u0002\"\u0005\b\u0097\u0001\u0010 R\u0018\u0010à\u0002\u001a\u00030Þ\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010ß\u0002R\u0017\u0010â\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010\u008d\u0001R\u0017\u0010ä\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bã\u0002\u0010\u008d\u0001R\u0017\u0010å\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u008d\u0001R\u0017\u0010ç\u0002\u001a\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bæ\u0002\u0010\u008d\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006é\u0002"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Ln0/j;", "Landroidx/compose/ui/layout/e1;", "Lp1/x0;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/node/c;", "", "Landroidx/compose/ui/node/m$b;", "", "isVirtual", "", "semanticsId", "<init>", "(ZI)V", "", "l1", "()V", "L0", "child", "h1", "(Landroidx/compose/ui/node/LayoutNode;)V", "depth", "", Defaults.ABLY_VERSION_PARAM, "(I)Ljava/lang/String;", "Lp1/u;", "n0", "()Lp1/u;", "i1", "Landroidx/compose/ui/Modifier;", "modifier", "r", "(Landroidx/compose/ui/Modifier;)V", "A1", "E0", "u", "M1", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "S", "()Landroid/view/View;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "instance", "D0", "(ILandroidx/compose/ui/node/LayoutNode;)V", "j1", "count", "p1", "(II)V", "o1", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "g1", "(III)V", "K0", "Landroidx/compose/ui/node/m;", "owner", "s", "(Landroidx/compose/ui/node/m;)V", "x", "toString", "()Ljava/lang/String;", OTUXParamsKeys.OT_UX_HEIGHT, "f1", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "e1", "b1", "a1", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "c1", "Z0", "Y0", "F0", "J0", "y", "k1", "q1", "T0", "Landroidx/compose/ui/graphics/d0;", "canvas", "Lg1/c;", "graphicsLayer", "z", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "Ld1/g;", "pointerPosition", "Lp1/r;", "hitTestResult", "isTouchEvent", "isInLayer", "z0", "(JLp1/r;ZZ)V", "hitSemanticsEntities", "B0", "it", "z1", "forceRequest", "scheduleMeasureAndLayout", "invalidateIntrinsics", "x1", "(ZZZ)V", "t1", "H0", "I0", "v1", "(Z)V", "r1", "", "Landroidx/compose/ui/layout/p0;", "k0", "()Ljava/util/List;", "G0", "Ll2/b;", "constraints", "R0", "(Ll2/b;)Z", "m1", "U0", "X0", "V0", "W0", PhoneLaunchActivity.TAG, "l", "t", "B1", "k", "e", "b", "Z", "d", "I", "s0", "()I", "K1", "(I)V", "<set-?>", "J", "getCompositeKeyHash$annotations", "compositeKeyHash", "Q0", "()Z", "setVirtualLookaheadRoot$ui_release", "isVirtualLookaheadRoot", "newRoot", "g", "Landroidx/compose/ui/node/LayoutNode;", "b0", "()Landroidx/compose/ui/node/LayoutNode;", "G1", "lookaheadRoot", "h", "virtualChildrenCount", "Lp1/j0;", "i", "Lp1/j0;", "_foldedChildren", "Lp0/b;", "j", "Lp0/b;", "_unfoldedChildren", "unfoldedVirtualChildrenListDirty", "_foldedParent", "Landroidx/compose/ui/node/m;", "p0", "()Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", "m", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "T", "()Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "E1", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "interopViewFactoryHolder", "n", "M", "setDepth$ui_release", "o", "ignoreRemeasureRequests", "Lv1/k;", "p", "Lv1/k;", "_collapsedSemantics", "q", "_zSortedChildren", "zSortedChildrenInvalidated", "Landroidx/compose/ui/layout/k0;", "value", "Landroidx/compose/ui/layout/k0;", "g0", "()Landroidx/compose/ui/layout/k0;", "(Landroidx/compose/ui/layout/k0;)V", "measurePolicy", "Lp1/u;", "intrinsicsPolicy", "Ll2/d;", "Ll2/d;", "L", "()Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;)V", "density", "Ll2/t;", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/t;)V", "layoutDirection", "Landroidx/compose/ui/platform/c3;", "w", "Landroidx/compose/ui/platform/c3;", "u0", "()Landroidx/compose/ui/platform/c3;", "(Landroidx/compose/ui/platform/c3;)V", "viewConfiguration", "Ln0/r;", "Ln0/r;", "K", "()Ln0/r;", "(Ln0/r;)V", "compositionLocalMap", "Landroidx/compose/ui/node/LayoutNode$e;", "Landroidx/compose/ui/node/LayoutNode$e;", "U", "()Landroidx/compose/ui/node/LayoutNode$e;", "F1", "(Landroidx/compose/ui/node/LayoutNode$e;)V", "intrinsicsUsageByParent", "previousIntrinsicsUsageByParent", "A", "C", "C1", "getCanMultiMeasure$ui_release$annotations", "canMultiMeasure", "Lp1/m0;", "B", "Lp1/m0;", "m0", "()Lp1/m0;", "nodes", "Landroidx/compose/ui/node/f;", "Landroidx/compose/ui/node/f;", "V", "()Landroidx/compose/ui/node/f;", "layoutDelegate", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "D", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "t0", "()Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "L1", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "subcompositionsState", "Landroidx/compose/ui/node/l;", "E", "Landroidx/compose/ui/node/l;", "_innerLayerCoordinator", "F", "getInnerLayerCoordinatorIsDirty$ui_release", "D1", "innerLayerCoordinatorIsDirty", "G", "Landroidx/compose/ui/Modifier;", "_modifier", "H", "pendingModifier", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnAttach$ui_release", "()Lkotlin/jvm/functions/Function1;", "I1", "(Lkotlin/jvm/functions/Function1;)V", "onAttach", "getOnDetach$ui_release", "J1", "onDetach", "l0", "H1", "needsOnPositionedDispatch", "N0", "isDeactivated", "", "w0", "()F", "zIndex", "R", "()Landroidx/compose/ui/node/l;", "innerLayerCoordinator", "P0", "()Ljava/lang/Boolean;", "isPlacedInLookahead", "N", "foldedChildren", "Landroidx/compose/ui/layout/j0;", "childMeasurables", "childLookaheadMeasurables", "y0", "()Lp0/b;", "_children", "children", "q0", LocalState.JSON_PROPERTY_PARENT, "M0", "isAttached", "Landroidx/compose/ui/node/LayoutNode$d;", "X", "()Landroidx/compose/ui/node/LayoutNode$d;", "layoutState", "Landroidx/compose/ui/node/f$a;", "a0", "()Landroidx/compose/ui/node/f$a;", "lookaheadPassDelegate", "Landroidx/compose/ui/node/f$b;", "e0", "()Landroidx/compose/ui/node/f$b;", "measurePassDelegate", "()Lv1/k;", "collapsedSemantics", "x0", "getZSortedChildren$annotations", "zSortedChildren", "d0", "isValidOwnerScope", "O", "hasFixedInnerContentConstraints", "v0", "P", "alignmentLinesRequired", "Lp1/c0;", "c0", "()Lp1/c0;", "mDrawScope", "isPlaced", "O0", "isPlacedByParent", "r0", "placeOrder", "h0", "measuredByParent", "i0", "measuredByParentInLookahead", "Q", "innerCoordinator", "o0", "outerCoordinator", "applyingModifierOnAttach", "j0", "()Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/w;", "()Landroidx/compose/ui/layout/w;", "coordinates", "f0", "measurePending", "W", "layoutPending", "lookaheadMeasurePending", "Y", "lookaheadLayoutPending", "NoIntrinsicsMeasurePolicy", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LayoutNode implements InterfaceC53452j, InterfaceC3304e1, InterfaceC59309x0, InterfaceC3294b0, InterfaceC3377c, InterfaceC3387m.b {

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: N */
    public static final int f18930N = 8;

    /* renamed from: O */
    @NotNull
    public static final NoIntrinsicsMeasurePolicy f18931O = new NoIntrinsicsMeasurePolicy() { // from class: androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1
        @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
        /* renamed from: c */
        public /* bridge */ /* synthetic */ InterfaceC3324l0 mo6306c(InterfaceC3327m0 interfaceC3327m0, List list, long j14) {
            return (InterfaceC3324l0) m14324j(interfaceC3327m0, list, j14);
        }

        @NotNull
        /* renamed from: j */
        public Void m14324j(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    };

    /* renamed from: P */
    @NotNull
    public static final Function0<LayoutNode> f18932P = C3367a.f18971d;

    /* renamed from: Q */
    @NotNull
    public static final InterfaceC3450c3 f18933Q = new C3368b();

    /* renamed from: R */
    @NotNull
    public static final Comparator<LayoutNode> f18934R = new Comparator() { // from class: p1.a0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LayoutNode.m14191n((LayoutNode) obj, (LayoutNode) obj2);
        }
    };

    /* renamed from: A, reason: from kotlin metadata */
    public boolean canMultiMeasure;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final C59285m0 nodes;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final C3380f layoutDelegate;

    /* renamed from: D, reason: from kotlin metadata */
    public LayoutNodeSubcompositionsState subcompositionsState;

    /* renamed from: E, reason: from kotlin metadata */
    public AbstractC3386l _innerLayerCoordinator;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean innerLayerCoordinatorIsDirty;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public Modifier _modifier;

    /* renamed from: H, reason: from kotlin metadata */
    public Modifier pendingModifier;

    /* renamed from: I, reason: from kotlin metadata */
    public Function1<? super InterfaceC3387m, Unit> onAttach;

    /* renamed from: J, reason: from kotlin metadata */
    public Function1<? super InterfaceC3387m, Unit> onDetach;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean needsOnPositionedDispatch;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean isDeactivated;
    private LayoutNode _foldedParent;

    /* renamed from: d, reason: from kotlin metadata */
    public int semanticsId;

    /* renamed from: e, reason: from kotlin metadata */
    public int compositeKeyHash;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isVirtualLookaheadRoot;

    /* renamed from: g, reason: from kotlin metadata */
    public LayoutNode lookaheadRoot;

    /* renamed from: h, reason: from kotlin metadata */
    public int virtualChildrenCount;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C59276j0<LayoutNode> _foldedChildren;
    private final boolean isVirtual;

    /* renamed from: j, reason: from kotlin metadata */
    public C59138b<LayoutNode> _unfoldedChildren;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean unfoldedVirtualChildrenListDirty;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC3387m owner;

    /* renamed from: m, reason: from kotlin metadata */
    public AndroidViewHolder interopViewFactoryHolder;

    /* renamed from: n, reason: from kotlin metadata */
    public int depth;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean ignoreRemeasureRequests;

    /* renamed from: p, reason: from kotlin metadata */
    public C77026k _collapsedSemantics;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C59138b<LayoutNode> _zSortedChildren;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean zSortedChildrenInvalidated;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3321k0 measurePolicy;

    /* renamed from: t, reason: from kotlin metadata */
    public C59302u intrinsicsPolicy;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3450c3 viewConfiguration;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53486r compositionLocalMap;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public EnumC3371e intrinsicsUsageByParent;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public EnumC3371e previousIntrinsicsUsageByParent;

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\b\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0011\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ)\u0010\u0012\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "", "error", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/layout/s;", "", "Landroidx/compose/ui/layout/r;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "", "i", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)Ljava/lang/Void;", OTUXParamsKeys.OT_UX_WIDTH, "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static abstract class NoIntrinsicsMeasurePolicy implements InterfaceC3321k0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String error;

        public NoIntrinsicsMeasurePolicy(@NotNull String str) {
            this.error = str;
        }

        @NotNull
        /* renamed from: a */
        public Void m14325a(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            throw new IllegalStateException(this.error.toString());
        }

        @NotNull
        /* renamed from: b */
        public Void m14326b(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo6307d(InterfaceC3340s interfaceC3340s, List list, int i14) {
            return ((Number) m14327g(interfaceC3340s, list, i14)).intValue();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
        /* renamed from: e */
        public /* bridge */ /* synthetic */ int mo6308e(InterfaceC3340s interfaceC3340s, List list, int i14) {
            return ((Number) m14328i(interfaceC3340s, list, i14)).intValue();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
        /* renamed from: f */
        public /* bridge */ /* synthetic */ int mo6309f(InterfaceC3340s interfaceC3340s, List list, int i14) {
            return ((Number) m14325a(interfaceC3340s, list, i14)).intValue();
        }

        @NotNull
        /* renamed from: g */
        public Void m14327g(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
        /* renamed from: h */
        public /* bridge */ /* synthetic */ int mo6310h(InterfaceC3340s interfaceC3340s, List list, int i14) {
            return ((Number) m14326b(interfaceC3340s, list, i14)).intValue();
        }

        @NotNull
        /* renamed from: i */
        public Void m14328i(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            throw new IllegalStateException(this.error.toString());
        }
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "g", "()Landroidx/compose/ui/node/LayoutNode;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.node.LayoutNode$a */
    public static final class C3367a extends Lambda implements Function0<LayoutNode> {

        /* renamed from: d */
        public static final C3367a f18971d = new C3367a();

        public C3367a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final LayoutNode invoke() {
            return new LayoutNode(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, m122960d2 = {"androidx/compose/ui/node/LayoutNode$b", "Landroidx/compose/ui/platform/c3;", "", PhoneLaunchActivity.TAG, "()J", "longPressTimeoutMillis", "e", "doubleTapTimeoutMillis", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "doubleTapMinTimeMillis", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "touchSlop", "Ll2/k;", "g", "minimumTouchTargetSize", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.LayoutNode$b */
    public static final class C3368b implements InterfaceC3450c3 {
        @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
        /* renamed from: a */
        public long mo14330a() {
            return 40L;
        }

        @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
        /* renamed from: c */
        public float mo14331c() {
            return 16.0f;
        }

        @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
        /* renamed from: e */
        public long mo14332e() {
            return 300L;
        }

        @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
        /* renamed from: f */
        public long mo14333f() {
            return 400L;
        }

        @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
        /* renamed from: g */
        public long mo14334g() {
            return C42762k.INSTANCE.m134798b();
        }
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode$c;", "", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "Constructor", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/jvm/functions/Function0;", "Ljava/util/Comparator;", "ZComparator", "Ljava/util/Comparator;", "b", "()Ljava/util/Comparator;", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ErrorMeasurePolicy", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.LayoutNode$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Function0<LayoutNode> m14335a() {
            return LayoutNode.f18932P;
        }

        @NotNull
        /* renamed from: b */
        public final Comparator<LayoutNode> m14336b() {
            return LayoutNode.f18934R;
        }

        public Companion() {
        }
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.LayoutNode$d */
    public enum EnumC3370d {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode$e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.LayoutNode$e */
    public enum EnumC3371e {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.LayoutNode$f */
    public /* synthetic */ class C3372f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18982a;

        static {
            int[] iArr = new int[EnumC3370d.values().length];
            try {
                iArr[EnumC3370d.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f18982a = iArr;
        }
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.LayoutNode$g */
    public static final class C3373g extends Lambda implements Function0<Unit> {
        public C3373g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LayoutNode.this.getLayoutDelegate().m14421N();
        }
    }

    /* compiled from: LayoutNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.LayoutNode$h */
    public static final class C3374h extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<C77026k> f18985e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3374h(Ref.ObjectRef<C77026k> objectRef) {
            super(0);
            this.f18985e = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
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
        /* JADX WARN: Type inference failed for: r5v7, types: [T, v1.k] */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C59285m0 nodes = LayoutNode.this.getNodes();
            int iM185387a = C59293p0.m185387a(8);
            Ref.ObjectRef<C77026k> objectRef = this.f18985e;
            if ((nodes.m185343i() & iM185387a) != 0) {
                for (Modifier.AbstractC3066a tail = nodes.getTail(); tail != null; tail = tail.getParent()) {
                    if ((tail.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = tail;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59268g1) {
                                InterfaceC59268g1 interfaceC59268g1 = (InterfaceC59268g1) abstractC59275jM185265g;
                                if (interfaceC59268g1.getIsClearingSemantics()) {
                                    ?? c77026k = new C77026k();
                                    objectRef.f160328d = c77026k;
                                    c77026k.m241490w(true);
                                }
                                if (interfaceC59268g1.getMergeDescendants()) {
                                    objectRef.f160328d.m241491y(true);
                                }
                                interfaceC59268g1.applySemantics(objectRef.f160328d);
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
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutNode() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    /* renamed from: A0 */
    public static /* synthetic */ void m14187A0(LayoutNode layoutNode, long j14, C59296r c59296r, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        boolean z16 = z14;
        if ((i14 & 8) != 0) {
            z15 = true;
        }
        layoutNode.m14322z0(j14, c59296r, z16, z15);
    }

    /* renamed from: C0 */
    public static /* synthetic */ void m14188C0(LayoutNode layoutNode, long j14, C59296r c59296r, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            z15 = true;
        }
        layoutNode.m14205B0(j14, c59296r, z14, z15);
    }

    /* renamed from: S0 */
    public static /* synthetic */ boolean m14189S0(LayoutNode layoutNode, C42753b c42753b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c42753b = layoutNode.layoutDelegate.m14446z();
        }
        return layoutNode.m14246R0(c42753b);
    }

    /* renamed from: n */
    public static final int m14191n(LayoutNode layoutNode, LayoutNode layoutNode2) {
        return layoutNode.m14199w0() == layoutNode2.m14199w0() ? Intrinsics.m123814i(layoutNode.m14304r0(), layoutNode2.m14304r0()) : Float.compare(layoutNode.m14199w0(), layoutNode2.m14199w0());
    }

    /* renamed from: n1 */
    public static /* synthetic */ boolean m14192n1(LayoutNode layoutNode, C42753b c42753b, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c42753b = layoutNode.layoutDelegate.m14445y();
        }
        return layoutNode.m14295m1(c42753b);
    }

    /* renamed from: s1 */
    public static /* synthetic */ void m14196s1(LayoutNode layoutNode, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        layoutNode.m14305r1(z14);
    }

    /* renamed from: u1 */
    public static /* synthetic */ void m14197u1(LayoutNode layoutNode, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            z16 = true;
        }
        layoutNode.m14310t1(z14, z15, z16);
    }

    /* renamed from: w */
    public static /* synthetic */ String m14198w(LayoutNode layoutNode, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return layoutNode.m14313v(i14);
    }

    /* renamed from: w0 */
    private final float m14199w0() {
        return m14273e0().m14505S1();
    }

    /* renamed from: w1 */
    public static /* synthetic */ void m14200w1(LayoutNode layoutNode, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        layoutNode.m14315v1(z14);
    }

    /* renamed from: y1 */
    public static /* synthetic */ void m14201y1(LayoutNode layoutNode, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            z16 = true;
        }
        layoutNode.m14318x1(z14, z15, z16);
    }

    /* renamed from: A */
    public final boolean m14202A() {
        InterfaceC59251b interfaceC59251bM14410C;
        AbstractC59248a abstractC59248aMo14482v;
        C3380f c3380f = this.layoutDelegate;
        return c3380f.m14438r().mo14482v().m185226k() || !((interfaceC59251bM14410C = c3380f.m14410C()) == null || (abstractC59248aMo14482v = interfaceC59251bM14410C.mo14482v()) == null || !abstractC59248aMo14482v.m185226k());
    }

    /* renamed from: A1 */
    public final void m14203A1() {
        this.nodes.m185359y();
    }

    /* renamed from: B */
    public final boolean m14204B() {
        return this.pendingModifier != null;
    }

    /* renamed from: B0 */
    public final void m14205B0(long pointerPosition, @NotNull C59296r hitSemanticsEntities, boolean isTouchEvent, boolean isInLayer) {
        m14297o0().m14646T2(AbstractC3386l.INSTANCE.m14691b(), AbstractC3386l.m14626z2(m14297o0(), pointerPosition, false, 2, null), hitSemanticsEntities, true, isInLayer);
    }

    /* renamed from: B1 */
    public final void m14206B1() {
        C59138b<LayoutNode> c59138bM14320y0 = m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                EnumC3371e enumC3371e = layoutNode.previousIntrinsicsUsageByParent;
                layoutNode.intrinsicsUsageByParent = enumC3371e;
                if (enumC3371e != EnumC3371e.NotUsed) {
                    layoutNode.m14206B1();
                }
                i14++;
            } while (i14 < iM185079q);
        }
    }

    /* renamed from: C, reason: from getter */
    public final boolean getCanMultiMeasure() {
        return this.canMultiMeasure;
    }

    /* renamed from: C1 */
    public final void m14208C1(boolean z14) {
        this.canMultiMeasure = z14;
    }

    @NotNull
    /* renamed from: D */
    public final List<InterfaceC3318j0> m14209D() {
        C3380f.a aVarM14263a0 = m14263a0();
        Intrinsics.m123812g(aVarM14263a0);
        return aVarM14263a0.m14454J1();
    }

    /* renamed from: D0 */
    public final void m14210D0(int index, @NotNull LayoutNode instance) {
        if (!(instance._foldedParent == null)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Cannot insert ");
            sb4.append(instance);
            sb4.append(" because it already has a parent. This tree: ");
            sb4.append(m14198w(this, 0, 1, null));
            sb4.append(" Other tree: ");
            LayoutNode layoutNode = instance._foldedParent;
            sb4.append(layoutNode != null ? m14198w(layoutNode, 0, 1, null) : null);
            C56809a.m177183b(sb4.toString());
        }
        if (!(instance.owner == null)) {
            C56809a.m177183b("Cannot insert " + instance + " because it already has an owner. This tree: " + m14198w(this, 0, 1, null) + " Other tree: " + m14198w(instance, 0, 1, null));
        }
        instance._foldedParent = this;
        this._foldedChildren.m185287a(index, instance);
        m14288j1();
        if (instance.isVirtual) {
            this.virtualChildrenCount++;
        }
        m14232L0();
        InterfaceC3387m interfaceC3387m = this.owner;
        if (interfaceC3387m != null) {
            instance.m14306s(interfaceC3387m);
        }
        if (instance.layoutDelegate.m14439s() > 0) {
            C3380f c3380f = this.layoutDelegate;
            c3380f.m14430W(c3380f.m14439s() + 1);
        }
    }

    /* renamed from: D1 */
    public final void m14211D1(boolean z14) {
        this.innerLayerCoordinatorIsDirty = z14;
    }

    @NotNull
    /* renamed from: E */
    public final List<InterfaceC3318j0> m14212E() {
        return m14273e0().m14500N1();
    }

    /* renamed from: E0 */
    public final void m14213E0() {
        if (this.nodes.m185351q(C59293p0.m185387a(1024) | C59293p0.m185387a(2048) | C59293p0.m185387a(4096))) {
            for (Modifier.AbstractC3066a head = this.nodes.getHead(); head != null; head = head.getChild()) {
                if (((C59293p0.m185387a(1024) & head.getKindSet()) != 0) | ((C59293p0.m185387a(2048) & head.getKindSet()) != 0) | ((C59293p0.m185387a(4096) & head.getKindSet()) != 0)) {
                    C59295q0.m185388a(head);
                }
            }
        }
    }

    /* renamed from: E1 */
    public final void m14214E1(AndroidViewHolder androidViewHolder) {
        this.interopViewFactoryHolder = androidViewHolder;
    }

    @NotNull
    /* renamed from: F */
    public final List<LayoutNode> m14215F() {
        return m14320y0().m185072j();
    }

    /* renamed from: F0 */
    public final void m14216F0() {
        AbstractC3386l abstractC3386lM14245R = m14245R();
        if (abstractC3386lM14245R != null) {
            abstractC3386lM14245R.m14647V2();
            return;
        }
        LayoutNode layoutNodeM14301q0 = m14301q0();
        if (layoutNodeM14301q0 != null) {
            layoutNodeM14301q0.m14216F0();
        }
    }

    /* renamed from: F1 */
    public final void m14217F1(@NotNull EnumC3371e enumC3371e) {
        this.intrinsicsUsageByParent = enumC3371e;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3294b0
    /* renamed from: G */
    public boolean mo13974G() {
        return m14273e0().mo14451G();
    }

    /* renamed from: G0 */
    public final void m14218G0() {
        AbstractC3386l abstractC3386lM14297o0 = m14297o0();
        AbstractC3386l abstractC3386lM14243Q = m14243Q();
        while (abstractC3386lM14297o0 != abstractC3386lM14243Q) {
            Intrinsics.m123813h(abstractC3386lM14297o0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C3379e c3379e = (C3379e) abstractC3386lM14297o0;
            InterfaceC59307w0 layer = c3379e.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
            abstractC3386lM14297o0 = c3379e.getWrapped();
        }
        InterfaceC59307w0 layer2 = m14243Q().getLayer();
        if (layer2 != null) {
            layer2.invalidate();
        }
    }

    /* renamed from: G1 */
    public final void m14219G1(LayoutNode layoutNode) {
        if (Intrinsics.m123810e(layoutNode, this.lookaheadRoot)) {
            return;
        }
        this.lookaheadRoot = layoutNode;
        if (layoutNode != null) {
            this.layoutDelegate.m14437q();
            AbstractC3386l wrapped = m14243Q().getWrapped();
            for (AbstractC3386l abstractC3386lM14297o0 = m14297o0(); !Intrinsics.m123810e(abstractC3386lM14297o0, wrapped) && abstractC3386lM14297o0 != null; abstractC3386lM14297o0 = abstractC3386lM14297o0.getWrapped()) {
                abstractC3386lM14297o0.mo14382w2();
            }
        }
        m14220H0();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3294b0
    @NotNull
    /* renamed from: H */
    public InterfaceC3348w mo13975H() {
        return m14243Q();
    }

    /* renamed from: H0 */
    public final void m14220H0() {
        if (this.lookaheadRoot != null) {
            m14197u1(this, false, false, false, 7, null);
        } else {
            m14201y1(this, false, false, false, 7, null);
        }
    }

    /* renamed from: H1 */
    public final void m14221H1(boolean z14) {
        this.needsOnPositionedDispatch = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, v1.k] */
    /* renamed from: I */
    public final C77026k m14222I() {
        if (!m14235M0() || getIsDeactivated()) {
            return null;
        }
        if (!this.nodes.m185352r(C59293p0.m185387a(8)) || this._collapsedSemantics != null) {
            return this._collapsedSemantics;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = new C77026k();
        C59261e0.m185254b(this).getSnapshotObserver().m185484j(this, new C3374h(objectRef));
        T t14 = objectRef.f160328d;
        this._collapsedSemantics = (C77026k) t14;
        return (C77026k) t14;
    }

    /* renamed from: I0 */
    public final void m14223I0() {
        if (m14254W() || m14275f0() || this.needsOnPositionedDispatch) {
            return;
        }
        C59261e0.m185254b(this).mo14699c(this);
    }

    /* renamed from: I1 */
    public final void m14224I1(Function1<? super InterfaceC3387m, Unit> function1) {
        this.onAttach = function1;
    }

    /* renamed from: J, reason: from getter */
    public int getCompositeKeyHash() {
        return this.compositeKeyHash;
    }

    /* renamed from: J0 */
    public final void m14226J0() {
        this.layoutDelegate.m14420M();
    }

    /* renamed from: J1 */
    public final void m14227J1(Function1<? super InterfaceC3387m, Unit> function1) {
        this.onDetach = function1;
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public InterfaceC53486r getCompositionLocalMap() {
        return this.compositionLocalMap;
    }

    /* renamed from: K0 */
    public final void m14229K0() {
        this._collapsedSemantics = null;
        C59261e0.m185254b(this).mo14715y();
    }

    /* renamed from: K1 */
    public void m14230K1(int i14) {
        this.semanticsId = i14;
    }

    @NotNull
    /* renamed from: L, reason: from getter */
    public InterfaceC42755d getDensity() {
        return this.density;
    }

    /* renamed from: L0 */
    public final void m14232L0() {
        LayoutNode layoutNode;
        if (this.virtualChildrenCount > 0) {
            this.unfoldedVirtualChildrenListDirty = true;
        }
        if (!this.isVirtual || (layoutNode = this._foldedParent) == null) {
            return;
        }
        layoutNode.m14232L0();
    }

    /* renamed from: L1 */
    public final void m14233L1(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState) {
        this.subcompositionsState = layoutNodeSubcompositionsState;
    }

    /* renamed from: M, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    /* renamed from: M0 */
    public boolean m14235M0() {
        return this.owner != null;
    }

    /* renamed from: M1 */
    public final void m14236M1() {
        if (this.virtualChildrenCount > 0) {
            m14293l1();
        }
    }

    @NotNull
    /* renamed from: N */
    public final List<LayoutNode> m14237N() {
        return this._foldedChildren.m185288b();
    }

    /* renamed from: N0, reason: from getter */
    public boolean getIsDeactivated() {
        return this.isDeactivated;
    }

    /* renamed from: O */
    public final boolean m14239O() {
        long jM14633E2 = m14243Q().m14633E2();
        return C42753b.m134725j(jM14633E2) && C42753b.m134724i(jM14633E2);
    }

    /* renamed from: O0 */
    public final boolean m14240O0() {
        return m14273e0().m14508V1();
    }

    /* renamed from: P */
    public int m14241P() {
        return this.layoutDelegate.m14444x();
    }

    /* renamed from: P0 */
    public final Boolean m14242P0() {
        C3380f.a aVarM14263a0 = m14263a0();
        if (aVarM14263a0 != null) {
            return Boolean.valueOf(aVarM14263a0.mo14451G());
        }
        return null;
    }

    @NotNull
    /* renamed from: Q */
    public final AbstractC3386l m14243Q() {
        return this.nodes.getInnerCoordinator();
    }

    /* renamed from: Q0, reason: from getter */
    public final boolean getIsVirtualLookaheadRoot() {
        return this.isVirtualLookaheadRoot;
    }

    /* renamed from: R */
    public final AbstractC3386l m14245R() {
        if (this.innerLayerCoordinatorIsDirty) {
            AbstractC3386l abstractC3386lM14243Q = m14243Q();
            AbstractC3386l wrappedBy = m14297o0().getWrappedBy();
            this._innerLayerCoordinator = null;
            while (true) {
                if (Intrinsics.m123810e(abstractC3386lM14243Q, wrappedBy)) {
                    break;
                }
                if ((abstractC3386lM14243Q != null ? abstractC3386lM14243Q.getLayer() : null) != null) {
                    this._innerLayerCoordinator = abstractC3386lM14243Q;
                    break;
                }
                abstractC3386lM14243Q = abstractC3386lM14243Q != null ? abstractC3386lM14243Q.getWrappedBy() : null;
            }
        }
        AbstractC3386l abstractC3386l = this._innerLayerCoordinator;
        if (abstractC3386l == null || abstractC3386l.getLayer() != null) {
            return abstractC3386l;
        }
        C56809a.m177184c("layer was not set");
        throw new KotlinNothingValueException();
    }

    /* renamed from: R0 */
    public final boolean m14246R0(C42753b constraints) {
        if (constraints == null || this.lookaheadRoot == null) {
            return false;
        }
        C3380f.a aVarM14263a0 = m14263a0();
        Intrinsics.m123812g(aVarM14263a0);
        return aVarM14263a0.m14471Z1(constraints.getValue());
    }

    /* renamed from: S */
    public View m14247S() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            return androidViewHolder.getInteropView();
        }
        return null;
    }

    /* renamed from: T, reason: from getter */
    public final AndroidViewHolder getInteropViewFactoryHolder() {
        return this.interopViewFactoryHolder;
    }

    /* renamed from: T0 */
    public final void m14249T0() {
        if (this.intrinsicsUsageByParent == EnumC3371e.NotUsed) {
            m14311u();
        }
        C3380f.a aVarM14263a0 = m14263a0();
        Intrinsics.m123812g(aVarM14263a0);
        aVarM14263a0.m14472a2();
    }

    @NotNull
    /* renamed from: U, reason: from getter */
    public final EnumC3371e getIntrinsicsUsageByParent() {
        return this.intrinsicsUsageByParent;
    }

    /* renamed from: U0 */
    public final void m14251U0() {
        this.layoutDelegate.m14422O();
    }

    @NotNull
    /* renamed from: V, reason: from getter */
    public final C3380f getLayoutDelegate() {
        return this.layoutDelegate;
    }

    /* renamed from: V0 */
    public final void m14253V0() {
        this.layoutDelegate.m14423P();
    }

    /* renamed from: W */
    public final boolean m14254W() {
        return this.layoutDelegate.m14408A();
    }

    /* renamed from: W0 */
    public final void m14255W0() {
        this.layoutDelegate.m14424Q();
    }

    @NotNull
    /* renamed from: X */
    public final EnumC3370d m14256X() {
        return this.layoutDelegate.m14409B();
    }

    /* renamed from: X0 */
    public final void m14257X0() {
        this.layoutDelegate.m14425R();
    }

    /* renamed from: Y */
    public final boolean m14258Y() {
        return this.layoutDelegate.m14413F();
    }

    /* renamed from: Y0 */
    public final int m14259Y0(int width) {
        return m14296n0().m185449b(width);
    }

    /* renamed from: Z */
    public final boolean m14260Z() {
        return this.layoutDelegate.m14414G();
    }

    /* renamed from: Z0 */
    public final int m14261Z0(int height) {
        return m14296n0().m185450c(height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: a */
    public void mo14262a(@NotNull EnumC42771t enumC42771t) {
        if (this.layoutDirection != enumC42771t) {
            this.layoutDirection = enumC42771t;
            m14285i1();
            C59285m0 c59285m0 = this.nodes;
            int iM185387a = C59293p0.m185387a(4);
            if ((c59285m0.m185343i() & iM185387a) != 0) {
                for (Modifier.AbstractC3066a head = c59285m0.getHead(); head != null; head = head.getChild()) {
                    if ((head.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = head;
                        C59138b c59138b = null;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC59290o) {
                                InterfaceC59290o interfaceC59290o = (InterfaceC59290o) abstractC59275jM185265g;
                                if (interfaceC59290o instanceof InterfaceC3077e) {
                                    ((InterfaceC3077e) interfaceC59290o).mo12830c1();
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
                    if ((head.getAggregateChildKindSet() & iM185387a) == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: a0 */
    public final C3380f.a m14263a0() {
        return this.layoutDelegate.m14415H();
    }

    /* renamed from: a1 */
    public final int m14264a1(int width) {
        return m14296n0().m185451d(width);
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: b */
    public void mo13928b() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.mo13928b();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.subcompositionsState;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.mo13928b();
        }
        AbstractC3386l wrapped = m14243Q().getWrapped();
        for (AbstractC3386l abstractC3386lM14297o0 = m14297o0(); !Intrinsics.m123810e(abstractC3386lM14297o0, wrapped) && abstractC3386lM14297o0 != null; abstractC3386lM14297o0 = abstractC3386lM14297o0.getWrapped()) {
            abstractC3386lM14297o0.m14657f3();
        }
    }

    /* renamed from: b0, reason: from getter */
    public final LayoutNode getLookaheadRoot() {
        return this.lookaheadRoot;
    }

    /* renamed from: b1 */
    public final int m14266b1(int height) {
        return m14296n0().m185452e(height);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: c */
    public void mo14267c(@NotNull InterfaceC42755d interfaceC42755d) {
        if (Intrinsics.m123810e(this.density, interfaceC42755d)) {
            return;
        }
        this.density = interfaceC42755d;
        m14285i1();
        for (Modifier.AbstractC3066a head = this.nodes.getHead(); head != null; head = head.getChild()) {
            if ((C59293p0.m185387a(16) & head.getKindSet()) != 0) {
                ((InterfaceC59256c1) head).mo144525s1();
            } else if (head instanceof InterfaceC3077e) {
                ((InterfaceC3077e) head).mo12830c1();
            }
        }
    }

    @NotNull
    /* renamed from: c0 */
    public final C59255c0 m14268c0() {
        return C59261e0.m185254b(this).getSharedDrawScope();
    }

    /* renamed from: c1 */
    public final int m14269c1(int width) {
        return m14296n0().m185453f(width);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: d */
    public void mo14270d(int i14) {
        this.compositeKeyHash = i14;
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return m14235M0();
    }

    /* renamed from: d1 */
    public final int m14272d1(int height) {
        return m14296n0().m185454g(height);
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: e */
    public void mo13929e() {
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.mo13929e();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.subcompositionsState;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.mo13929e();
        }
        this.isDeactivated = true;
        m14203A1();
        if (m14235M0()) {
            m14229K0();
        }
    }

    @NotNull
    /* renamed from: e0 */
    public final C3380f.b m14273e0() {
        return this.layoutDelegate.m14416I();
    }

    /* renamed from: e1 */
    public final int m14274e1(int width) {
        return m14296n0().m185455h(width);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3304e1
    /* renamed from: f */
    public void mo14042f() {
        LayoutNode layoutNode;
        if (this.lookaheadRoot != null) {
            layoutNode = this;
            m14197u1(layoutNode, false, false, false, 5, null);
        } else {
            layoutNode = this;
            m14201y1(layoutNode, false, false, false, 5, null);
        }
        C42753b c42753bM14445y = layoutNode.layoutDelegate.m14445y();
        if (c42753bM14445y != null) {
            InterfaceC3387m interfaceC3387m = layoutNode.owner;
            if (interfaceC3387m != null) {
                interfaceC3387m.mo14703i(layoutNode, c42753bM14445y.getValue());
                return;
            }
            return;
        }
        InterfaceC3387m interfaceC3387m2 = layoutNode.owner;
        if (interfaceC3387m2 != null) {
            InterfaceC3387m.m14693b(interfaceC3387m2, false, 1, null);
        }
    }

    /* renamed from: f0 */
    public final boolean m14275f0() {
        return this.layoutDelegate.m14417J();
    }

    /* renamed from: f1 */
    public final int m14276f1(int height) {
        return m14296n0().m185456i(height);
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: g */
    public void mo14277g(@NotNull InterfaceC3321k0 interfaceC3321k0) {
        if (Intrinsics.m123810e(this.measurePolicy, interfaceC3321k0)) {
            return;
        }
        this.measurePolicy = interfaceC3321k0;
        C59302u c59302u = this.intrinsicsPolicy;
        if (c59302u != null) {
            c59302u.m185458k(getMeasurePolicy());
        }
        m14220H0();
    }

    @NotNull
    /* renamed from: g0, reason: from getter */
    public InterfaceC3321k0 getMeasurePolicy() {
        return this.measurePolicy;
    }

    /* renamed from: g1 */
    public final void m14279g1(int from, int to4, int count) {
        if (from == to4) {
            return;
        }
        for (int i14 = 0; i14 < count; i14++) {
            this._foldedChildren.m185287a(from > to4 ? to4 + i14 : (to4 + count) - 2, this._foldedChildren.m185293g(from > to4 ? from + i14 : from));
        }
        m14288j1();
        m14232L0();
        m14220H0();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3294b0
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: h */
    public void mo14280h(@NotNull Modifier modifier) {
        if (!(!this.isVirtual || get_modifier() == Modifier.INSTANCE)) {
            C56809a.m177182a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (getIsDeactivated()) {
            C56809a.m177182a("modifier is updated when deactivated");
        }
        if (m14235M0()) {
            m14303r(modifier);
        } else {
            this.pendingModifier = modifier;
        }
    }

    @NotNull
    /* renamed from: h0 */
    public final EnumC3371e m14281h0() {
        return m14273e0().m14503Q1();
    }

    /* renamed from: h1 */
    public final void m14282h1(LayoutNode child) {
        if (child.layoutDelegate.m14439s() > 0) {
            this.layoutDelegate.m14430W(r0.m14439s() - 1);
        }
        if (this.owner != null) {
            child.m14316x();
        }
        child._foldedParent = null;
        child.m14297o0().m14670r3(null);
        if (child.isVirtual) {
            this.virtualChildrenCount--;
            C59138b<LayoutNode> c59138bM185292f = child._foldedChildren.m185292f();
            int iM185079q = c59138bM185292f.getSize();
            if (iM185079q > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM185292f.m185078p();
                int i14 = 0;
                do {
                    layoutNodeArrM185078p[i14].m14297o0().m14670r3(null);
                    i14++;
                } while (i14 < iM185079q);
            }
        }
        m14232L0();
        m14288j1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: i */
    public void mo14283i(@NotNull InterfaceC53486r interfaceC53486r) {
        this.compositionLocalMap = interfaceC53486r;
        mo14267c((InterfaceC42755d) interfaceC53486r.mo167597a(C3448c1.m14926g()));
        mo14262a((EnumC42771t) interfaceC53486r.mo167597a(C3448c1.m14932m()));
        mo14286j((InterfaceC3450c3) interfaceC53486r.mo167597a(C3448c1.m14939t()));
        C59285m0 c59285m0 = this.nodes;
        int iM185387a = C59293p0.m185387a(32768);
        if ((c59285m0.m185343i() & iM185387a) != 0) {
            for (Modifier.AbstractC3066a head = c59285m0.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM185387a) != 0) {
                    AbstractC59275j abstractC59275jM185265g = head;
                    C59138b c59138b = null;
                    while (abstractC59275jM185265g != 0) {
                        if (abstractC59275jM185265g instanceof InterfaceC59260e) {
                            Modifier.AbstractC3066a node = ((InterfaceC59260e) abstractC59275jM185265g).getNode();
                            if (node.getIsAttached()) {
                                C59295q0.m185392e(node);
                            } else {
                                node.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(true);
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
                if ((head.getAggregateChildKindSet() & iM185387a) == 0) {
                    return;
                }
            }
        }
    }

    @NotNull
    /* renamed from: i0 */
    public final EnumC3371e m14284i0() {
        EnumC3371e enumC3371eM14460N1;
        C3380f.a aVarM14263a0 = m14263a0();
        return (aVarM14263a0 == null || (enumC3371eM14460N1 = aVarM14263a0.m14460N1()) == null) ? EnumC3371e.NotUsed : enumC3371eM14460N1;
    }

    /* renamed from: i1 */
    public final void m14285i1() {
        m14220H0();
        LayoutNode layoutNodeM14301q0 = m14301q0();
        if (layoutNodeM14301q0 != null) {
            layoutNodeM14301q0.m14216F0();
        }
        m14218G0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // androidx.compose.p019ui.node.InterfaceC3377c
    /* renamed from: j */
    public void mo14286j(@NotNull InterfaceC3450c3 interfaceC3450c3) {
        if (Intrinsics.m123810e(this.viewConfiguration, interfaceC3450c3)) {
            return;
        }
        this.viewConfiguration = interfaceC3450c3;
        C59285m0 c59285m0 = this.nodes;
        int iM185387a = C59293p0.m185387a(16);
        if ((c59285m0.m185343i() & iM185387a) != 0) {
            for (Modifier.AbstractC3066a head = c59285m0.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM185387a) != 0) {
                    AbstractC59275j abstractC59275jM185265g = head;
                    C59138b c59138b = null;
                    while (abstractC59275jM185265g != 0) {
                        if (abstractC59275jM185265g instanceof InterfaceC59256c1) {
                            ((InterfaceC59256c1) abstractC59275jM185265g).mo144520E1();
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
                if ((head.getAggregateChildKindSet() & iM185387a) == 0) {
                    return;
                }
            }
        }
    }

    @NotNull
    /* renamed from: j0, reason: from getter */
    public Modifier get_modifier() {
        return this._modifier;
    }

    /* renamed from: j1 */
    public final void m14288j1() {
        if (!this.isVirtual) {
            this.zSortedChildrenInvalidated = true;
            return;
        }
        LayoutNode layoutNodeM14301q0 = m14301q0();
        if (layoutNodeM14301q0 != null) {
            layoutNodeM14301q0.m14288j1();
        }
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: k */
    public void mo13930k() {
        if (!m14235M0()) {
            C56809a.m177182a("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder = this.interopViewFactoryHolder;
        if (androidViewHolder != null) {
            androidViewHolder.mo13930k();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.subcompositionsState;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.mo13930k();
        }
        if (getIsDeactivated()) {
            this.isDeactivated = false;
            m14229K0();
        } else {
            m14203A1();
        }
        m14230K1(C77028m.m241496d());
        this.nodes.m185354t();
        this.nodes.m185360z();
        m14323z1(this);
    }

    @NotNull
    /* renamed from: k0 */
    public List<ModifierInfo> m14289k0() {
        return this.nodes.m185348n();
    }

    /* renamed from: k1 */
    public final void m14290k1(int x14, int y14) {
        AbstractC3298c1.a placementScope;
        AbstractC3386l abstractC3386lM14243Q;
        if (this.intrinsicsUsageByParent == EnumC3371e.NotUsed) {
            m14311u();
        }
        LayoutNode layoutNodeM14301q0 = m14301q0();
        if (layoutNodeM14301q0 == null || (abstractC3386lM14243Q = layoutNodeM14301q0.m14243Q()) == null || (placementScope = abstractC3386lM14243Q.getPlacementScope()) == null) {
            placementScope = C59261e0.m185254b(this).getPlacementScope();
        }
        AbstractC3298c1.a.m14006m(placementScope, m14273e0(), x14, y14, 0.0f, 4, null);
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
    @Override // androidx.compose.p019ui.node.InterfaceC3387m.b
    /* renamed from: l */
    public void mo14291l() {
        AbstractC3386l abstractC3386lM14243Q = m14243Q();
        int iM185387a = C59293p0.m185387a(128);
        boolean zM185396i = C59295q0.m185396i(iM185387a);
        Modifier.AbstractC3066a abstractC3066aMo14379K2 = abstractC3386lM14243Q.mo14379K2();
        if (!zM185396i && (abstractC3066aMo14379K2 = abstractC3066aMo14379K2.getParent()) == null) {
            return;
        }
        for (Modifier.AbstractC3066a abstractC3066aM14643Q2 = abstractC3386lM14243Q.m14643Q2(zM185396i); abstractC3066aM14643Q2 != null && (abstractC3066aM14643Q2.getAggregateChildKindSet() & iM185387a) != 0; abstractC3066aM14643Q2 = abstractC3066aM14643Q2.getChild()) {
            if ((abstractC3066aM14643Q2.getKindSet() & iM185387a) != 0) {
                AbstractC59275j abstractC59275jM185265g = abstractC3066aM14643Q2;
                C59138b c59138b = null;
                while (abstractC59275jM185265g != 0) {
                    if (abstractC59275jM185265g instanceof InterfaceC59306w) {
                        ((InterfaceC59306w) abstractC59275jM185265g).onPlaced(m14243Q());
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

    /* renamed from: l0, reason: from getter */
    public final boolean getNeedsOnPositionedDispatch() {
        return this.needsOnPositionedDispatch;
    }

    /* renamed from: l1 */
    public final void m14293l1() {
        if (this.unfoldedVirtualChildrenListDirty) {
            int i14 = 0;
            this.unfoldedVirtualChildrenListDirty = false;
            C59138b<LayoutNode> c59138b = this._unfoldedChildren;
            if (c59138b == null) {
                c59138b = new C59138b<>(new LayoutNode[16], 0);
                this._unfoldedChildren = c59138b;
            }
            c59138b.m185073k();
            C59138b<LayoutNode> c59138bM185292f = this._foldedChildren.m185292f();
            int iM185079q = c59138bM185292f.getSize();
            if (iM185079q > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM185292f.m185078p();
                do {
                    LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                    if (layoutNode.isVirtual) {
                        c59138b.m185070h(c59138b.getSize(), layoutNode.m14320y0());
                    } else {
                        c59138b.m185067c(layoutNode);
                    }
                    i14++;
                } while (i14 < iM185079q);
            }
            this.layoutDelegate.m14421N();
        }
    }

    @NotNull
    /* renamed from: m0, reason: from getter */
    public final C59285m0 getNodes() {
        return this.nodes;
    }

    /* renamed from: m1 */
    public final boolean m14295m1(C42753b constraints) {
        if (constraints == null) {
            return false;
        }
        if (this.intrinsicsUsageByParent == EnumC3371e.NotUsed) {
            m14308t();
        }
        return m14273e0().m14514g2(constraints.getValue());
    }

    /* renamed from: n0 */
    public final C59302u m14296n0() {
        C59302u c59302u = this.intrinsicsPolicy;
        if (c59302u != null) {
            return c59302u;
        }
        C59302u c59302u2 = new C59302u(this, getMeasurePolicy());
        this.intrinsicsPolicy = c59302u2;
        return c59302u2;
    }

    @NotNull
    /* renamed from: o0 */
    public final AbstractC3386l m14297o0() {
        return this.nodes.getOuterCoordinator();
    }

    /* renamed from: o1 */
    public final void m14298o1() {
        int iM185291e = this._foldedChildren.m185291e();
        while (true) {
            iM185291e--;
            if (-1 >= iM185291e) {
                this._foldedChildren.m185289c();
                return;
            }
            m14282h1(this._foldedChildren.m185290d(iM185291e));
        }
    }

    /* renamed from: p0, reason: from getter */
    public final InterfaceC3387m getOwner() {
        return this.owner;
    }

    /* renamed from: p1 */
    public final void m14300p1(int index, int count) {
        if (!(count >= 0)) {
            C56809a.m177182a("count (" + count + ") must be greater than 0");
        }
        int i14 = (count + index) - 1;
        if (index > i14) {
            return;
        }
        while (true) {
            m14282h1(this._foldedChildren.m185290d(i14));
            this._foldedChildren.m185293g(i14);
            if (i14 == index) {
                return;
            } else {
                i14--;
            }
        }
    }

    /* renamed from: q0 */
    public final LayoutNode m14301q0() {
        LayoutNode layoutNode = this._foldedParent;
        while (layoutNode != null && layoutNode.isVirtual) {
            layoutNode = layoutNode._foldedParent;
        }
        return layoutNode;
    }

    /* renamed from: q1 */
    public final void m14302q1() {
        if (this.intrinsicsUsageByParent == EnumC3371e.NotUsed) {
            m14311u();
        }
        m14273e0().m14515h2();
    }

    /* renamed from: r */
    public final void m14303r(Modifier modifier) {
        this._modifier = modifier;
        this.nodes.m185339F(modifier);
        this.layoutDelegate.m14436c0();
        if (this.lookaheadRoot == null && this.nodes.m185352r(C59293p0.m185387a(512))) {
            m14219G1(this);
        }
    }

    /* renamed from: r0 */
    public final int m14304r0() {
        return m14273e0().m14504R1();
    }

    /* renamed from: r1 */
    public final void m14305r1(boolean forceRequest) {
        InterfaceC3387m interfaceC3387m;
        if (this.isVirtual || (interfaceC3387m = this.owner) == null) {
            return;
        }
        interfaceC3387m.mo14707n(this, true, forceRequest);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m14306s(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.node.InterfaceC3387m r7) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.node.LayoutNode.m14306s(androidx.compose.ui.node.m):void");
    }

    /* renamed from: s0, reason: from getter */
    public int getSemanticsId() {
        return this.semanticsId;
    }

    /* renamed from: t */
    public final void m14308t() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = EnumC3371e.NotUsed;
        C59138b<LayoutNode> c59138bM14320y0 = m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                if (layoutNode.intrinsicsUsageByParent != EnumC3371e.NotUsed) {
                    layoutNode.m14308t();
                }
                i14++;
            } while (i14 < iM185079q);
        }
    }

    /* renamed from: t0, reason: from getter */
    public final LayoutNodeSubcompositionsState getSubcompositionsState() {
        return this.subcompositionsState;
    }

    /* renamed from: t1 */
    public final void m14310t1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        if (!(this.lookaheadRoot != null)) {
            C56809a.m177183b("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        InterfaceC3387m interfaceC3387m = this.owner;
        if (interfaceC3387m == null || this.ignoreRemeasureRequests || this.isVirtual) {
            return;
        }
        interfaceC3387m.mo14705k(this, true, forceRequest, scheduleMeasureAndLayout);
        if (invalidateIntrinsics) {
            C3380f.a aVarM14263a0 = m14263a0();
            Intrinsics.m123812g(aVarM14263a0);
            aVarM14263a0.m14462P1(forceRequest);
        }
    }

    @NotNull
    public String toString() {
        return C3535u1.m15225a(this, null) + " children: " + m14215F().size() + " measurePolicy: " + getMeasurePolicy();
    }

    /* renamed from: u */
    public final void m14311u() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = EnumC3371e.NotUsed;
        C59138b<LayoutNode> c59138bM14320y0 = m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                if (layoutNode.intrinsicsUsageByParent == EnumC3371e.InLayoutBlock) {
                    layoutNode.m14311u();
                }
                i14++;
            } while (i14 < iM185079q);
        }
    }

    @NotNull
    /* renamed from: u0, reason: from getter */
    public InterfaceC3450c3 getViewConfiguration() {
        return this.viewConfiguration;
    }

    /* renamed from: v */
    public final String m14313v(int depth) {
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < depth; i14++) {
            sb4.append("  ");
        }
        sb4.append("|-");
        sb4.append(toString());
        sb4.append('\n');
        C59138b<LayoutNode> c59138bM14320y0 = m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i15 = 0;
            do {
                sb4.append(layoutNodeArrM185078p[i15].m14313v(depth + 1));
                i15++;
            } while (i15 < iM185079q);
        }
        String string = sb4.toString();
        if (depth != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* renamed from: v0 */
    public int m14314v0() {
        return this.layoutDelegate.m14419L();
    }

    /* renamed from: v1 */
    public final void m14315v1(boolean forceRequest) {
        InterfaceC3387m interfaceC3387m;
        if (this.isVirtual || (interfaceC3387m = this.owner) == null) {
            return;
        }
        InterfaceC3387m.m14695o(interfaceC3387m, this, false, forceRequest, 2, null);
    }

    /* renamed from: x */
    public final void m14316x() {
        InterfaceC3387m interfaceC3387m = this.owner;
        if (interfaceC3387m == null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Cannot detach node that is already detached!  Tree: ");
            LayoutNode layoutNodeM14301q0 = m14301q0();
            sb4.append(layoutNodeM14301q0 != null ? m14198w(layoutNodeM14301q0, 0, 1, null) : null);
            C56809a.m177184c(sb4.toString());
            throw new KotlinNothingValueException();
        }
        LayoutNode layoutNodeM14301q02 = m14301q0();
        if (layoutNodeM14301q02 != null) {
            layoutNodeM14301q02.m14216F0();
            layoutNodeM14301q02.m14220H0();
            C3380f.b bVarM14273e0 = m14273e0();
            EnumC3371e enumC3371e = EnumC3371e.NotUsed;
            bVarM14273e0.m14517j2(enumC3371e);
            C3380f.a aVarM14263a0 = m14263a0();
            if (aVarM14263a0 != null) {
                aVarM14263a0.m14475c2(enumC3371e);
            }
        }
        this.layoutDelegate.m14429V();
        Function1<? super InterfaceC3387m, Unit> function1 = this.onDetach;
        if (function1 != null) {
            function1.invoke(interfaceC3387m);
        }
        if (this.nodes.m185352r(C59293p0.m185387a(8))) {
            m14229K0();
        }
        this.nodes.m185334A();
        this.ignoreRemeasureRequests = true;
        C59138b<LayoutNode> c59138bM185292f = this._foldedChildren.m185292f();
        int iM185079q = c59138bM185292f.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM185292f.m185078p();
            int i14 = 0;
            do {
                layoutNodeArrM185078p[i14].m14316x();
                i14++;
            } while (i14 < iM185079q);
        }
        this.ignoreRemeasureRequests = false;
        this.nodes.m185355u();
        interfaceC3387m.mo14713w(this);
        this.owner = null;
        m14219G1(null);
        this.depth = 0;
        m14273e0().m14511c2();
        C3380f.a aVarM14263a02 = m14263a0();
        if (aVarM14263a02 != null) {
            aVarM14263a02.m14469W1();
        }
    }

    @NotNull
    /* renamed from: x0 */
    public final C59138b<LayoutNode> m14317x0() {
        if (this.zSortedChildrenInvalidated) {
            this._zSortedChildren.m185073k();
            C59138b<LayoutNode> c59138b = this._zSortedChildren;
            c59138b.m185070h(c59138b.getSize(), m14320y0());
            this._zSortedChildren.m185065D(f18934R);
            this.zSortedChildrenInvalidated = false;
        }
        return this._zSortedChildren;
    }

    /* renamed from: x1 */
    public final void m14318x1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        InterfaceC3387m interfaceC3387m;
        if (this.ignoreRemeasureRequests || this.isVirtual || (interfaceC3387m = this.owner) == null) {
            return;
        }
        InterfaceC3387m.m14697z(interfaceC3387m, this, false, forceRequest, scheduleMeasureAndLayout, 2, null);
        if (invalidateIntrinsics) {
            m14273e0().m14506T1(forceRequest);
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
    /* renamed from: y */
    public final void m14319y() {
        if (m14256X() != EnumC3370d.Idle || m14254W() || m14275f0() || getIsDeactivated() || !mo13974G()) {
            return;
        }
        C59285m0 c59285m0 = this.nodes;
        int iM185387a = C59293p0.m185387a(256);
        if ((c59285m0.m185343i() & iM185387a) != 0) {
            for (Modifier.AbstractC3066a head = c59285m0.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM185387a) != 0) {
                    AbstractC59275j abstractC59275jM185265g = head;
                    C59138b c59138b = null;
                    while (abstractC59275jM185265g != 0) {
                        if (abstractC59275jM185265g instanceof InterfaceC59294q) {
                            InterfaceC59294q interfaceC59294q = (InterfaceC59294q) abstractC59275jM185265g;
                            interfaceC59294q.onGloballyPositioned(C59269h.m185266h(interfaceC59294q, C59293p0.m185387a(256)));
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
                if ((head.getAggregateChildKindSet() & iM185387a) == 0) {
                    return;
                }
            }
        }
    }

    @NotNull
    /* renamed from: y0 */
    public final C59138b<LayoutNode> m14320y0() {
        m14236M1();
        if (this.virtualChildrenCount == 0) {
            return this._foldedChildren.m185292f();
        }
        C59138b<LayoutNode> c59138b = this._unfoldedChildren;
        Intrinsics.m123812g(c59138b);
        return c59138b;
    }

    /* renamed from: z */
    public final void m14321z(@NotNull InterfaceC3162d0 canvas, C28691c graphicsLayer) {
        m14297o0().m14673t2(canvas, graphicsLayer);
    }

    /* renamed from: z0 */
    public final void m14322z0(long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        m14297o0().m14646T2(AbstractC3386l.INSTANCE.m14690a(), AbstractC3386l.m14626z2(m14297o0(), pointerPosition, false, 2, null), hitTestResult, isTouchEvent, isInLayer);
    }

    /* renamed from: z1 */
    public final void m14323z1(@NotNull LayoutNode it) {
        if (C3372f.f18982a[it.m14256X().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + it.m14256X());
        }
        if (it.m14260Z()) {
            m14197u1(it, true, false, false, 6, null);
            return;
        }
        if (it.m14258Y()) {
            it.m14305r1(true);
        }
        if (it.m14275f0()) {
            m14201y1(it, true, false, false, 6, null);
        } else if (it.m14254W()) {
            it.m14315v1(true);
        }
    }

    public LayoutNode(boolean z14, int i14) {
        this.isVirtual = z14;
        this.semanticsId = i14;
        this._foldedChildren = new C59276j0<>(new C59138b(new LayoutNode[16], 0), new C3373g());
        this._zSortedChildren = new C59138b<>(new LayoutNode[16], 0);
        this.zSortedChildrenInvalidated = true;
        this.measurePolicy = f18931O;
        this.density = C59261e0.f235548a;
        this.layoutDirection = EnumC42771t.Ltr;
        this.viewConfiguration = f18933Q;
        this.compositionLocalMap = InterfaceC53486r.INSTANCE.m167598a();
        EnumC3371e enumC3371e = EnumC3371e.NotUsed;
        this.intrinsicsUsageByParent = enumC3371e;
        this.previousIntrinsicsUsageByParent = enumC3371e;
        this.nodes = new C59285m0(this);
        this.layoutDelegate = new C3380f(this);
        this.innerLayerCoordinatorIsDirty = true;
        this._modifier = Modifier.INSTANCE;
    }

    public /* synthetic */ LayoutNode(boolean z14, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? C77028m.m241496d() : i14);
    }
}

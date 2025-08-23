package androidx.compose.runtime;

import androidx.collection.C1744c0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC53474o;
import kotlin.C53412b;
import kotlin.C53414b1;
import kotlin.C53417c;
import kotlin.C53419c1;
import kotlin.C53421c3;
import kotlin.C53430e2;
import kotlin.C53446h3;
import kotlin.C53463l0;
import kotlin.C53468m1;
import kotlin.C53471n0;
import kotlin.C53476o1;
import kotlin.C53483q0;
import kotlin.C53490s;
import kotlin.C53493s2;
import kotlin.C53494t;
import kotlin.C53504v1;
import kotlin.C53519z0;
import kotlin.InterfaceC53408a0;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53440g2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53452j;
import kotlin.InterfaceC53456j3;
import kotlin.InterfaceC53462l;
import kotlin.InterfaceC53472n1;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53508w1;
import kotlin.InterfaceC53514y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p460o0.C56446a;
import p460o0.C56447b;
import p460o0.C56448c;
import p500p0.C59137a;
import p500p0.C59142f;
import p523q0.InterfaceC61734f;
import p658v0.C76975c;
import p658v0.C76978f;
import p658v0.IntRef;
import p760y0.C84436b;
import p795z0.C86426d;
import p795z0.InterfaceC86423a;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u0000â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0002\u009f\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0004Ú\u0002ì\u0001BI\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u000f\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010\u0014J\u0019\u0010\"\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020'2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020'2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u00020'H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0002¢\u0006\u0004\b4\u0010\u0014J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u0010\u0014J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\u0014J!\u0010:\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b:\u0010;J6\u0010?\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010<\u001a\u0004\u0018\u00010\u001b2\u0006\u0010>\u001a\u00020=2\b\u00109\u001a\u0004\u0018\u00010\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J!\u0010C\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\b\u0010B\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u000207H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00122\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0012H\u0002¢\u0006\u0004\bK\u0010\u0014J\u0017\u0010M\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u0017H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\u0017H\u0002¢\u0006\u0004\bP\u0010QJ/\u0010U\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u0017H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\bW\u0010NJ\u0017\u0010X\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\bX\u0010NJ\u001f\u0010Z\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u0017H\u0002¢\u0006\u0004\bZ\u0010QJ\u000f\u0010[\u001a\u00020\u0012H\u0002¢\u0006\u0004\b[\u0010\u0014J'\u0010_\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\u00172\u0006\u0010^\u001a\u00020\u0017H\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u0017H\u0002¢\u0006\u0004\bb\u0010QJ/\u0010e\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00172\u0006\u0010c\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u00172\u0006\u0010d\u001a\u00020\u0017H\u0002¢\u0006\u0004\be\u0010VJ\u001b\u0010g\u001a\u00020\u0017*\u00020f2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u0012H\u0002¢\u0006\u0004\bi\u0010\u0014J\u000f\u0010j\u001a\u00020\u0012H\u0002¢\u0006\u0004\bj\u0010\u0014J9\u0010p\u001a\u00020\u00122\u000e\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0k2\u0006\u0010m\u001a\u00020'2\b\u0010n\u001a\u0004\u0018\u00010\u001b2\u0006\u0010o\u001a\u000207H\u0002¢\u0006\u0004\bp\u0010qJ+\u0010v\u001a\u00020\u00122\u001a\u0010u\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020t\u0012\u0006\u0012\u0004\u0018\u00010t0s0rH\u0002¢\u0006\u0004\bv\u0010wJf\u0010\u007f\u001a\u00028\u0000\"\u0004\b\u0000\u0010x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00172\u001c\b\u0002\u0010|\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020{\u0012\u0006\u0012\u0004\u0018\u00010\u001b0s0r2\f\u0010~\u001a\b\u0012\u0004\u0012\u00028\u00000}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J8\u0010\u0083\u0001\u001a\u00020\u00122\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u001b0\u0081\u00012\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010}H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001b*\u00020f2\u0006\u0010L\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0087\u0001\u0010\u0014J\u0011\u0010\u0088\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0014J\u001b\u0010\u008a\u0001\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020$H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u008c\u0001\u0010\u0014J\u001a\u0010\u008e\u0001\u001a\u00020\u00122\u0007\u0010\u008d\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u008e\u0001\u0010\u001aJ\u0011\u0010\u008f\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u0014J\u0011\u0010\u0090\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u0014J\u0011\u0010\u0091\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0091\u0001\u0010\u0014J\u0019\u0010\u0092\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0005\b\u0092\u0001\u0010\u001aJ\u0011\u0010\u0093\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0093\u0001\u0010\u0014J\u0019\u0010\u0094\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0005\b\u0094\u0001\u0010\u001aJ\u0011\u0010\u0095\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0095\u0001\u0010\u0014J\u0011\u0010\u0096\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0096\u0001\u0010\u0014J\u0011\u0010\u0097\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0097\u0001\u0010\u0014J#\u0010\u0098\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0005\b\u0098\u0001\u0010\u001eJ\u0011\u0010\u0099\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b\u0099\u0001\u0010\u0014J\u0011\u0010\u009a\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b\u009a\u0001\u0010\u0014J\u0011\u0010\u009b\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0014J\u0011\u0010\u009c\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b\u009c\u0001\u0010\u0014J\u0011\u0010\u009d\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0005\b\u009d\u0001\u0010\u0014J\u0011\u0010\u009e\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0014J\u0011\u0010\u009f\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u009f\u0001\u0010\u0014J(\u0010¡\u0001\u001a\u00020\u0012\"\u0005\b\u0000\u0010\u0098\u00012\r\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00028\u00000}H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b£\u0001\u0010\u0014J\u0011\u0010¤\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¤\u0001\u0010\u0014J#\u0010¥\u0001\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0005\b¥\u0001\u0010\u001eJ\u0011\u0010¦\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¦\u0001\u0010\u0014J\u0011\u0010§\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b§\u0001\u0010\u0014J\u0011\u0010¨\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b¨\u0001\u0010\u0014J\u000f\u0010©\u0001\u001a\u00020\u0012¢\u0006\u0005\b©\u0001\u0010\u0014J\u000f\u0010ª\u0001\u001a\u00020\u0012¢\u0006\u0005\bª\u0001\u0010\u0014J\u001a\u0010¬\u0001\u001a\u00020\u00122\u0007\u0010«\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b¬\u0001\u0010\u001aJI\u0010¯\u0001\u001a\u00020\u0012\"\u0005\b\u0000\u0010¡\u0001\"\u0005\b\u0001\u0010\u0098\u00012\u0006\u0010!\u001a\u00028\u00002\u001f\u0010~\u001a\u001b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u00ad\u0001¢\u0006\u0003\b®\u0001H\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0014\u0010±\u0001\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0014\u0010³\u0001\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0006\b³\u0001\u0010²\u0001J\u001c\u0010´\u0001\u001a\u0002072\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001c\u0010¶\u0001\u001a\u0002072\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0006\b¶\u0001\u0010µ\u0001J\u001a\u0010·\u0001\u001a\u0002072\u0006\u0010!\u001a\u000207H\u0017¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001b\u0010º\u0001\u001a\u0002072\u0007\u0010!\u001a\u00030¹\u0001H\u0017¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001b\u0010½\u0001\u001a\u0002072\u0007\u0010!\u001a\u00030¼\u0001H\u0017¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001b\u0010À\u0001\u001a\u0002072\u0007\u0010!\u001a\u00030¿\u0001H\u0017¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Â\u0001\u001a\u0002072\u0006\u0010!\u001a\u00020\u0017H\u0017¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001b\u0010Ä\u0001\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0005\bÄ\u0001\u0010#J\u001b\u0010Å\u0001\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0005\bÅ\u0001\u0010#J!\u0010Ç\u0001\u001a\u00020\u00122\r\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120}H\u0016¢\u0006\u0006\bÇ\u0001\u0010¢\u0001J\u001d\u0010x\u001a\u00020\u00122\u000b\u0010!\u001a\u0007\u0012\u0002\b\u00030È\u0001H\u0017¢\u0006\u0005\bx\u0010É\u0001J\u0011\u0010Ê\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bÊ\u0001\u0010\u0014J)\u0010Í\u0001\u001a\u00020\u00122\u0015\u0010Ì\u0001\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030È\u00010Ë\u0001H\u0017¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u0011\u0010Ï\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bÏ\u0001\u0010\u0014J(\u0010Ñ\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0098\u00012\r\u0010\u0018\u001a\t\u0012\u0004\u0012\u00028\u00000Ð\u0001H\u0017¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u0012\u0010Ó\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J&\u0010×\u0001\u001a\u0002072\u0007\u0010Õ\u0001\u001a\u00020{2\t\u0010Ö\u0001\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0011\u0010Ù\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bÙ\u0001\u0010\u0014J\u0011\u0010Ú\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\bÚ\u0001\u0010\u0014J\u001a\u0010Ü\u0001\u001a\u00020\u00122\u0007\u0010Û\u0001\u001a\u000207H\u0017¢\u0006\u0005\bÜ\u0001\u0010JJ\u001a\u0010Ý\u0001\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0015\u0010à\u0001\u001a\u0005\u0018\u00010ß\u0001H\u0017¢\u0006\u0006\bà\u0001\u0010á\u0001J(\u0010â\u0001\u001a\u00020\u00122\n\u0010!\u001a\u0006\u0012\u0002\b\u00030k2\b\u0010n\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0006\bâ\u0001\u0010ã\u0001J-\u0010ä\u0001\u001a\u00020\u00122\u001a\u0010u\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020t\u0012\u0006\u0012\u0004\u0018\u00010t0s0rH\u0017¢\u0006\u0005\bä\u0001\u0010wJ6\u0010å\u0001\u001a\u00020\u00122\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u001b0\u0081\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00120}H\u0000¢\u0006\u0006\bå\u0001\u0010\u0084\u0001J \u0010æ\u0001\u001a\u00020\u00122\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00120}H\u0000¢\u0006\u0006\bæ\u0001\u0010¢\u0001J(\u0010ç\u0001\u001a\u0002072\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u001b0\u0081\u0001H\u0000¢\u0006\u0006\bç\u0001\u0010è\u0001J\u0014\u0010é\u0001\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0006\bé\u0001\u0010²\u0001J\u001b\u0010ê\u0001\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0005\bê\u0001\u0010#J\u001c\u0010ì\u0001\u001a\u00020\u00122\b\u0010Õ\u0001\u001a\u00030ë\u0001H\u0016¢\u0006\u0006\bì\u0001\u0010í\u0001R!\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0003\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010ñ\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010ò\u0001R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010ó\u0001R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010õ\u0001R\u001e\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bâ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010ø\u0001R \u0010û\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010A0ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010ú\u0001R\u001b\u0010ý\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010ü\u0001R\u0019\u0010ÿ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ê\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010ê\u0001R\u0018\u0010c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010ê\u0001R\u0018\u0010\u0083\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u0082\u0002R\u001c\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0084\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010\u0085\u0002R\u001c\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0087\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0088\u0002R\u0019\u0010\u008a\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u0093\u0001R\u0019\u0010\u008b\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010\u0093\u0001R\u0019\u0010\u008d\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u0093\u0001R\u001e\u0010|\u001a\n\u0012\u0005\u0012\u00030\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0090\u0002R\u0018\u0010\u0091\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010\u0082\u0002R\u0019\u0010\u0093\u0002\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u0092\u0002R\"\u0010\u0096\u0002\u001a\u000b\u0012\u0004\u0012\u00020'\u0018\u00010\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0002R\u0019\u0010\u0097\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010\u0093\u0001R\u0018\u0010\u0098\u0002\u001a\u00030\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0082\u0002R\u0019\u0010\u0099\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0093\u0001R\u0019\u0010\u009a\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010ê\u0001R\u0019\u0010\u009b\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010ê\u0001R\u0019\u0010\u009c\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010ê\u0001R\u0019\u0010\u009e\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u0093\u0001R\u0018\u0010¡\u0002\u001a\u00030\u009f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010 \u0002R\u001e\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u00020{0ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010ú\u0001R*\u0010¦\u0002\u001a\u0002072\u0007\u0010£\u0002\u001a\u0002078\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\bï\u0001\u0010\u0093\u0001\u001a\u0006\b¤\u0002\u0010¥\u0002R*\u0010¨\u0002\u001a\u0002072\u0007\u0010£\u0002\u001a\u0002078\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\bà\u0001\u0010\u0093\u0001\u001a\u0006\b§\u0002\u0010¥\u0002R)\u0010®\u0002\u001a\u00020f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R)\u0010´\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¯\u0002\u0010ò\u0001\u001a\u0006\b°\u0002\u0010±\u0002\"\u0006\b²\u0002\u0010³\u0002R\u001a\u0010·\u0002\u001a\u00030µ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010¶\u0002R\u0019\u0010¸\u0002\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0093\u0001R\u001b\u0010¹\u0002\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0092\u0002R+\u0010¿\u0002\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bº\u0002\u0010õ\u0001\u001a\u0006\b»\u0002\u0010¼\u0002\"\u0006\b½\u0002\u0010¾\u0002R\u0018\u0010Â\u0002\u001a\u00030À\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010Á\u0002R\u0019\u0010Ä\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010Ã\u0002R\u001a\u0010Ç\u0002\u001a\u00030Å\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Æ\u0002R0\u0010F\u001a\u0002072\u0007\u0010£\u0002\u001a\u0002078\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\bÈ\u0002\u0010\u0093\u0001\u0012\u0005\bÉ\u0002\u0010\u0014\u001a\u0006\b\u009d\u0002\u0010¥\u0002R1\u0010Í\u0002\u001a\u00020\u00172\u0007\u0010£\u0002\u001a\u00020\u00178\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\b¶\u0001\u0010ê\u0001\u0012\u0005\bÌ\u0002\u0010\u0014\u001a\u0006\bÊ\u0002\u0010Ë\u0002R\u001d\u0010Ð\u0002\u001a\u0004\u0018\u00010\u001b*\u00020f8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÎ\u0002\u0010Ï\u0002R\u0017\u0010Ò\u0002\u001a\u0002078@X\u0080\u0004¢\u0006\b\u001a\u0006\bÑ\u0002\u0010¥\u0002R\u0018\u0010Õ\u0002\u001a\u00030Ó\u00028WX\u0096\u0004¢\u0006\b\u001a\u0006\b¯\u0002\u0010Ô\u0002R\u001e\u0010×\u0002\u001a\u0002078VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÖ\u0002\u0010\u0014\u001a\u0006\b\u008c\u0002\u0010¥\u0002R\u001e\u0010Ù\u0002\u001a\u0002078VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bØ\u0002\u0010\u0014\u001a\u0006\bô\u0001\u0010¥\u0002R\u0017\u0010Û\u0002\u001a\u00020\u00178VX\u0096\u0004¢\u0006\b\u001a\u0006\bÚ\u0002\u0010Ë\u0002R\u0018\u0010Þ\u0002\u001a\u00030Ü\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÈ\u0002\u0010Ý\u0002R\u0018\u0010á\u0002\u001a\u00030ß\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010à\u0002R\u0019\u0010ä\u0002\u001a\u0004\u0018\u00010{8@X\u0080\u0004¢\u0006\b\u001a\u0006\bâ\u0002\u0010ã\u0002R\u001a\u0010æ\u0002\u001a\u0005\u0018\u00010ë\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bº\u0002\u0010å\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006ç\u0002"}, m122960d2 = {"Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/a;", "Ln0/e;", "applier", "Landroidx/compose/runtime/c;", "parentContext", "Landroidx/compose/runtime/i;", "slotTable", "", "Ln0/d2;", "abandonSet", "Lo0/a;", "changes", "lateChanges", "Ln0/y;", "composition", "<init>", "(Ln0/e;Landroidx/compose/runtime/c;Landroidx/compose/runtime/i;Ljava/util/Set;Lo0/a;Lo0/a;Ln0/y;)V", "", "u1", "()V", "B0", "a0", "", Element.JSON_PROPERTY_KEY, "q1", "(I)V", "", "dataKey", "r1", "(ILjava/lang/Object;)V", "z0", "n1", "value", "A1", "(Ljava/lang/Object;)V", "Ln0/c;", "h1", "()Ln0/c;", "Ln0/n1;", "s0", "()Ln0/n1;", "group", "t0", "(I)Ln0/n1;", "parentScope", "currentProviders", "z1", "(Ln0/n1;Ln0/n1;)Ln0/n1;", "providers", "f1", "(Ln0/n1;)V", "C0", "r0", "G0", "", "isNode", "data", "s1", "(ZLjava/lang/Object;)V", "objectKey", "Landroidx/compose/runtime/f;", "kind", "p1", "(ILjava/lang/Object;ILjava/lang/Object;)V", "Ln0/m1;", "newPending", "D0", "(ZLn0/m1;)V", "expectedNodeCount", "inserting", "E0", "(IZ)V", "y0", "(Z)V", "c1", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Q0", "(I)I", "newCount", "y1", "(II)V", "groupLocation", "recomposeGroup", "recomposeIndex", "W0", "(IIII)I", "Y0", "C1", "count", "x1", "o0", "oldGroup", "newGroup", "commonRoot", "g1", "(III)V", "nearestCommonRoot", "x0", "rGroupIndex", "recomposeKey", "q0", "Landroidx/compose/runtime/h;", "N0", "(Landroidx/compose/runtime/h;I)I", "o1", "l0", "Ln0/z0;", "content", "locals", "parameter", "force", "R0", "(Ln0/z0;Ln0/n1;Ljava/lang/Object;Z)V", "", "Lkotlin/Pair;", "Ln0/c1;", "references", "O0", "(Ljava/util/List;)V", "R", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "Landroidx/compose/runtime/g;", "invalidations", "Lkotlin/Function0;", "block", "a1", "(Ln0/y;Ln0/y;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lp0/f;", "invalidationsRequested", "w0", "(Lp0/f;Lkotlin/jvm/functions/Function2;)V", "V0", "(Landroidx/compose/runtime/h;I)Ljava/lang/Object;", "D1", "E1", "anchor", "e1", "(Ln0/c;)V", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "groupBeingRemoved", "j1", "i1", "F0", "n0", "N", "Z", "u", "r", "S", "J", "T", "Y", "m0", "K", "v0", "u0", "G", "n", "factory", "V", "(Lkotlin/jvm/functions/Function0;)V", "j", "l", "o", "M", "U", "x", "t1", "A0", "marker", "h", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "T0", "()Ljava/lang/Object;", "U0", "t", "(Ljava/lang/Object;)Z", "Q", Defaults.ABLY_VERSION_PARAM, "(Z)Z", "", "w", "(F)Z", "", "z", "(J)Z", "", "A", "(D)Z", "y", "(I)Z", "B1", "w1", "effect", "m", "Ln0/v1;", "(Ln0/v1;)V", "k", "", "values", "D", "([Ln0/v1;)V", "W", "Ln0/o;", "e", "(Ln0/o;)Ljava/lang/Object;", "s", "()Landroidx/compose/runtime/c;", "scope", "instance", "v1", "(Landroidx/compose/runtime/g;Ljava/lang/Object;)Z", "m1", "p", "changed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "C", "(I)Landroidx/compose/runtime/a;", "Ln0/i2;", "F", "()Ln0/i2;", PhoneLaunchActivity.TAG, "(Ln0/z0;Ljava/lang/Object;)V", "P0", "p0", "X0", "Z0", "(Lp0/f;)Z", "O", "I", "Ln0/w1;", "b", "(Ln0/w1;)V", "Ln0/e;", "E", "()Ln0/e;", "Landroidx/compose/runtime/c;", "Landroidx/compose/runtime/i;", "Ljava/util/Set;", "d", "Lo0/a;", "Ln0/y;", "I0", "()Ln0/y;", "Ln0/c3;", "Ln0/c3;", "pendingStack", "Ln0/m1;", "pending", "i", "nodeIndex", "groupNodeCount", "Ln0/l0;", "Ln0/l0;", "parentStateStack", "", "[I", "nodeCountOverrides", "Landroidx/collection/c0;", "Landroidx/collection/c0;", "nodeCountVirtualOverrides", "forceRecomposeScopes", "forciblyRecompose", "q", "nodeExpected", "", "Ln0/n0;", "Ljava/util/List;", "entersStack", "Ln0/n1;", "parentProvider", "Lp0/a;", "Lp0/a;", "providerUpdates", "providersInvalid", "providersInvalidStack", "reusing", "reusingGroup", "childrenComposing", "compositionToken", "B", "sourceMarkersEnabled", "androidx/compose/runtime/ComposerImpl$c", "Landroidx/compose/runtime/ComposerImpl$c;", "derivedStateObserver", "invalidateStack", "<set-?>", "S0", "()Z", "isComposing", "isDisposed$runtime_release", "isDisposed", "Landroidx/compose/runtime/h;", "M0", "()Landroidx/compose/runtime/h;", "l1", "(Landroidx/compose/runtime/h;)V", "reader", "H", "getInsertTable$runtime_release", "()Landroidx/compose/runtime/i;", "setInsertTable$runtime_release", "(Landroidx/compose/runtime/i;)V", "insertTable", "Landroidx/compose/runtime/j;", "Landroidx/compose/runtime/j;", "writer", "writerHasAProvider", "providerCache", "L", "K0", "()Lo0/a;", "setDeferredChanges$runtime_release", "(Lo0/a;)V", "deferredChanges", "Lo0/b;", "Lo0/b;", "changeListWriter", "Ln0/c;", "insertAnchor", "Lo0/c;", "Lo0/c;", "insertFixups", "P", "getInserting$annotations", "X", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", "L0", "(Landroidx/compose/runtime/h;)Ljava/lang/Object;", "node", "H0", "areChildrenComposing", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "applyCoroutineContext", "getDefaultsInvalid$annotations", "defaultsInvalid", "getSkipping$annotations", "skipping", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "currentMarker", "Lz0/a;", "()Lz0/a;", "compositionData", "Ln0/r;", "()Ln0/r;", "currentCompositionLocalMap", "J0", "()Landroidx/compose/runtime/g;", "currentRecomposeScope", "()Ln0/w1;", "recomposeScope", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ComposerImpl implements InterfaceC3048a {

    /* renamed from: A, reason: from kotlin metadata */
    public int compositionToken;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean sourceMarkersEnabled;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final C3020c derivedStateObserver;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final C53421c3<C3054g> invalidateStack;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isComposing;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isDisposed;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public SlotReader reader;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public C3056i insertTable;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public SlotWriter writer;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean writerHasAProvider;

    /* renamed from: K, reason: from kotlin metadata */
    public InterfaceC53472n1 providerCache;

    /* renamed from: L, reason: from kotlin metadata */
    public C56446a deferredChanges;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final C56447b changeListWriter;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public C53417c insertAnchor;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public C56448c insertFixups;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean inserting;

    /* renamed from: Q, reason: from kotlin metadata */
    public int compoundKeyHash;

    @NotNull
    private final InterfaceC53427e<?> applier;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C3056i slotTable;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<InterfaceC53425d2> abandonSet;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C56446a changes;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C56446a lateChanges;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53514y composition;

    /* renamed from: h, reason: from kotlin metadata */
    public C53468m1 pending;

    /* renamed from: i, reason: from kotlin metadata */
    public int nodeIndex;

    /* renamed from: j, reason: from kotlin metadata */
    public int groupNodeCount;

    /* renamed from: k, reason: from kotlin metadata */
    public int rGroupIndex;

    /* renamed from: m, reason: from kotlin metadata */
    public int[] nodeCountOverrides;

    /* renamed from: n, reason: from kotlin metadata */
    public C1744c0 nodeCountVirtualOverrides;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean forceRecomposeScopes;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean forciblyRecompose;

    @NotNull
    private final AbstractC3050c parentContext;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean nodeExpected;

    /* renamed from: u, reason: from kotlin metadata */
    public C59137a<InterfaceC53472n1> providerUpdates;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean providersInvalid;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean reusing;

    /* renamed from: z, reason: from kotlin metadata */
    public int childrenComposing;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C53421c3<C53468m1> pendingStack = new C53421c3<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 parentStateStack = new C53463l0();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<C53471n0> invalidations = new ArrayList();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 entersStack = new C53463l0();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53472n1 parentProvider = C76978f.m241326a();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 providersInvalidStack = new C53463l0();

    /* renamed from: y, reason: from kotlin metadata */
    public int reusingGroup = -1;

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0010¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0010¢\u0006\u0004\b'\u0010\rJ\u000f\u0010(\u001a\u00020\u000bH\u0010¢\u0006\u0004\b(\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b-\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)2\u0006\u00101\u001a\u00020.H\u0010¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b4\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0005\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b-\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0006\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\b;\u0010:R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R0\u0010D\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010&R\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020E0\"8\u0006¢\u0006\f\n\u0004\b;\u0010@\u001a\u0004\bF\u0010BR+\u0010L\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010I\u001a\u0004\bJ\u0010\u001e\"\u0004\bK\u0010!R\u0014\u0010M\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:R\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, m122960d2 = {"Landroidx/compose/runtime/ComposerImpl$b;", "Landroidx/compose/runtime/c;", "", "compoundHashKey", "", "collectingParameterInformation", "collectingSourceInformation", "Ln0/t;", "observerHolder", "<init>", "(Landroidx/compose/runtime/ComposerImpl;IZZLn0/t;)V", "", "u", "()V", "Landroidx/compose/runtime/a;", "composer", "p", "(Landroidx/compose/runtime/a;)V", "s", "Ln0/y;", "composition", "t", "(Ln0/y;)V", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/y;Lkotlin/jvm/functions/Function2;)V", "l", "Ln0/n1;", "g", "()Ln0/n1;", "scope", "y", "(Ln0/n1;)V", "", "Lz0/a;", "table", "o", "(Ljava/util/Set;)V", "r", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/c1;", "reference", "k", "(Ln0/c1;)V", "b", "Ln0/b1;", "n", "(Ln0/c1;)Ln0/b1;", "data", "m", "(Ln0/c1;Ln0/b1;)V", "q", "I", "h", "()I", "Z", "e", "()Z", PhoneLaunchActivity.TAG, "d", "Ln0/t;", "j", "()Ln0/t;", "Ljava/util/Set;", "getInspectionTables", "()Ljava/util/Set;", "setInspectionTables", "inspectionTables", "Landroidx/compose/runtime/ComposerImpl;", Defaults.ABLY_VERSION_PARAM, "composers", "<set-?>", "Ln0/i1;", "w", "x", "compositionLocalScope", "collectingCallByInformation", "Lkotlin/coroutines/CoroutineContext;", "i", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.ComposerImpl$b */
    public final class C3019b extends AbstractC3050c {

        /* renamed from: a, reason: from kotlin metadata */
        public final int compoundHashKey;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean collectingParameterInformation;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean collectingSourceInformation;

        /* renamed from: d, reason: from kotlin metadata */
        public final C53494t observerHolder;

        /* renamed from: e, reason: from kotlin metadata */
        public Set<Set<InterfaceC86423a>> inspectionTables;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final Set<ComposerImpl> composers = new LinkedHashSet();

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 compositionLocalScope = C53493s2.m167623j(C76978f.m241326a(), C53493s2.m167630q());

        public C3019b(int i14, boolean z14, boolean z15, C53494t c53494t) {
            this.compoundHashKey = i14;
            this.collectingParameterInformation = z14;
            this.collectingSourceInformation = z15;
            this.observerHolder = c53494t;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: a */
        public void mo12290a(@NotNull InterfaceC53514y composition, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
            ComposerImpl.this.parentContext.mo12290a(composition, content);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: b */
        public void mo12291b(@NotNull C53419c1 reference) {
            ComposerImpl.this.parentContext.mo12291b(reference);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: c */
        public void mo12292c() {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.childrenComposing--;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: d */
        public boolean mo12293d() {
            return ComposerImpl.this.parentContext.mo12293d();
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: e, reason: from getter */
        public boolean getCollectingParameterInformation() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: f, reason: from getter */
        public boolean getCollectingSourceInformation() {
            return this.collectingSourceInformation;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        @NotNull
        /* renamed from: g */
        public InterfaceC53472n1 mo12296g() {
            return m12312w();
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: h, reason: from getter */
        public int getCompoundHashKey() {
            return this.compoundHashKey;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        @NotNull
        /* renamed from: i */
        public CoroutineContext getEffectCoroutineContext() {
            return ComposerImpl.this.parentContext.getEffectCoroutineContext();
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: j, reason: from getter */
        public C53494t getObserverHolder() {
            return this.observerHolder;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: k */
        public void mo12300k(@NotNull C53419c1 reference) {
            ComposerImpl.this.parentContext.mo12300k(reference);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: l */
        public void mo12301l(@NotNull InterfaceC53514y composition) {
            ComposerImpl.this.parentContext.mo12301l(ComposerImpl.this.getComposition());
            ComposerImpl.this.parentContext.mo12301l(composition);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: m */
        public void mo12302m(@NotNull C53419c1 reference, @NotNull C53414b1 data) {
            ComposerImpl.this.parentContext.mo12302m(reference, data);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: n */
        public C53414b1 mo12303n(@NotNull C53419c1 reference) {
            return ComposerImpl.this.parentContext.mo12303n(reference);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: o */
        public void mo12304o(@NotNull Set<InterfaceC86423a> table) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(table);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: p */
        public void mo12305p(@NotNull InterfaceC3048a composer) {
            Intrinsics.m123813h(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.mo12305p((ComposerImpl) composer);
            this.composers.add(composer);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: q */
        public void mo12306q(@NotNull InterfaceC53514y composition) {
            ComposerImpl.this.parentContext.mo12306q(composition);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: r */
        public void mo12307r() {
            ComposerImpl.this.childrenComposing++;
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: s */
        public void mo12308s(@NotNull InterfaceC3048a composer) {
            Set<Set<InterfaceC86423a>> set = this.inspectionTables;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    Intrinsics.m123813h(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((ComposerImpl) composer).slotTable);
                }
            }
            TypeIntrinsics.m123872a(this.composers).remove(composer);
        }

        @Override // androidx.compose.runtime.AbstractC3050c
        /* renamed from: t */
        public void mo12309t(@NotNull InterfaceC53514y composition) {
            ComposerImpl.this.parentContext.mo12309t(composition);
        }

        /* renamed from: u */
        public final void m12310u() {
            if (this.composers.isEmpty()) {
                return;
            }
            Set<Set<InterfaceC86423a>> set = this.inspectionTables;
            if (set != null) {
                for (ComposerImpl composerImpl : this.composers) {
                    Iterator<Set<InterfaceC86423a>> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().remove(composerImpl.slotTable);
                    }
                }
            }
            this.composers.clear();
        }

        @NotNull
        /* renamed from: v */
        public final Set<ComposerImpl> m12311v() {
            return this.composers;
        }

        /* renamed from: w */
        public final InterfaceC53472n1 m12312w() {
            return (InterfaceC53472n1) this.compositionLocalScope.getValue();
        }

        /* renamed from: x */
        public final void m12313x(InterfaceC53472n1 interfaceC53472n1) {
            this.compositionLocalScope.setValue(interfaceC53472n1);
        }

        /* renamed from: y */
        public final void m12314y(@NotNull InterfaceC53472n1 scope) {
            m12313x(scope);
        }
    }

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"androidx/compose/runtime/ComposerImpl$c", "Ln0/a0;", "Landroidx/compose/runtime/e;", "derivedState", "", "b", "(Landroidx/compose/runtime/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.ComposerImpl$c */
    public static final class C3020c implements InterfaceC53408a0 {
        public C3020c() {
        }

        @Override // kotlin.InterfaceC53408a0
        /* renamed from: a */
        public void mo12315a(@NotNull InterfaceC3052e<?> derivedState) {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.childrenComposing--;
        }

        @Override // kotlin.InterfaceC53408a0
        /* renamed from: b */
        public void mo12316b(@NotNull InterfaceC3052e<?> derivedState) {
            ComposerImpl.this.childrenComposing++;
        }
    }

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.ComposerImpl$d */
    public static final class C3021d extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ C56446a f17623e;

        /* renamed from: f */
        public final /* synthetic */ SlotReader f17624f;

        /* renamed from: g */
        public final /* synthetic */ C53419c1 f17625g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3021d(C56446a c56446a, SlotReader slotReader, C53419c1 c53419c1) {
            super(0);
            this.f17623e = c56446a;
            this.f17624f = slotReader;
            this.f17625g = c53419c1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C56447b c56447b = ComposerImpl.this.changeListWriter;
            C56446a c56446a = this.f17623e;
            ComposerImpl composerImpl = ComposerImpl.this;
            SlotReader slotReader = this.f17624f;
            C53419c1 c53419c1 = this.f17625g;
            C56446a c56446aM175894o = c56447b.getChangeList();
            try {
                c56447b.m175870T(c56446a);
                SlotReader reader = composerImpl.getReader();
                int[] iArr = composerImpl.nodeCountOverrides;
                C59137a c59137a = composerImpl.providerUpdates;
                composerImpl.nodeCountOverrides = null;
                composerImpl.providerUpdates = null;
                try {
                    composerImpl.m12246l1(slotReader);
                    C56447b c56447b2 = composerImpl.changeListWriter;
                    boolean zM175895p = c56447b2.getImplicitRootStart();
                    try {
                        c56447b2.m175871U(false);
                        composerImpl.m12206R0(c53419c1.m167380c(), c53419c1.getLocals(), c53419c1.getParameter(), true);
                        c56447b2.m175871U(zM175895p);
                        Unit unit = Unit.f159932a;
                    } catch (Throwable th4) {
                        c56447b2.m175871U(zM175895p);
                        throw th4;
                    }
                } finally {
                    composerImpl.m12246l1(reader);
                    composerImpl.nodeCountOverrides = iArr;
                    composerImpl.providerUpdates = c59137a;
                }
            } finally {
                c56447b.m175870T(c56446aM175894o);
            }
        }
    }

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.ComposerImpl$e */
    public static final class C3022e extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ C53419c1 f17627e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3022e(C53419c1 c53419c1) {
            super(0);
            this.f17627e = c53419c1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ComposerImpl.this.m12206R0(this.f17627e.m167380c(), this.f17627e.getLocals(), this.f17627e.getParameter(), true);
        }
    }

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.ComposerImpl$f */
    public static final class C3023f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53519z0<Object> f17628d;

        /* renamed from: e */
        public final /* synthetic */ Object f17629e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3023f(C53519z0<Object> c53519z0, Object obj) {
            super(2);
            this.f17628d = c53519z0;
            this.f17629e = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(316014703, i14, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3293)");
            }
            this.f17628d.m167695a().invoke(this.f17629e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public ComposerImpl(@NotNull InterfaceC53427e<?> interfaceC53427e, @NotNull AbstractC3050c abstractC3050c, @NotNull C3056i c3056i, @NotNull Set<InterfaceC53425d2> set, @NotNull C56446a c56446a, @NotNull C56446a c56446a2, @NotNull InterfaceC53514y interfaceC53514y) {
        this.applier = interfaceC53427e;
        this.parentContext = abstractC3050c;
        this.slotTable = c3056i;
        this.abandonSet = set;
        this.changes = c56446a;
        this.lateChanges = c56446a2;
        this.composition = interfaceC53514y;
        this.sourceMarkersEnabled = abstractC3050c.getCollectingSourceInformation() || abstractC3050c.mo12293d();
        this.derivedStateObserver = new C3020c();
        this.invalidateStack = new C53421c3<>();
        SlotReader slotReaderM12613E = c3056i.m12613E();
        slotReaderM12613E.m12586d();
        this.reader = slotReaderM12613E;
        C3056i c3056i2 = new C3056i();
        if (abstractC3050c.getCollectingSourceInformation()) {
            c3056i2.m12625p();
        }
        if (abstractC3050c.mo12293d()) {
            c3056i2.m12624o();
        }
        this.insertTable = c3056i2;
        SlotWriter slotWriterM12614F = c3056i2.m12614F();
        slotWriterM12614F.m12682L(true);
        this.writer = slotWriterM12614F;
        this.changeListWriter = new C56447b(this, this.changes);
        SlotReader slotReaderM12613E2 = this.insertTable.m12613E();
        try {
            C53417c c53417cM12583a = slotReaderM12613E2.m12583a(0);
            slotReaderM12613E2.m12586d();
            this.insertAnchor = c53417cM12583a;
            this.insertFixups = new C56448c();
        } catch (Throwable th4) {
            slotReaderM12613E2.m12586d();
            throw th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b1 */
    public static /* synthetic */ Object m12155b1(ComposerImpl composerImpl, InterfaceC53514y interfaceC53514y, InterfaceC53514y interfaceC53514y2, Integer num, List list, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC53514y = null;
        }
        if ((i14 & 2) != 0) {
            interfaceC53514y2 = null;
        }
        if ((i14 & 4) != 0) {
            num = null;
        }
        if ((i14 & 8) != 0) {
            list = C41063f.m123527n();
        }
        return composerImpl.m12225a1(interfaceC53514y, interfaceC53514y2, num, list, function0);
    }

    /* renamed from: k1 */
    public static final int m12165k1(ComposerImpl composerImpl, int i14, boolean z14, int i15) {
        SlotReader slotReader = composerImpl.reader;
        if (!slotReader.m12566F(i14)) {
            if (!slotReader.m12587e(i14)) {
                if (slotReader.m12570J(i14)) {
                    return 1;
                }
                return slotReader.m12574N(i14);
            }
            int iM12565E = slotReader.m12565E(i14) + i14;
            int iM12165k1 = 0;
            for (int iM12565E2 = i14 + 1; iM12565E2 < iM12565E; iM12565E2 += slotReader.m12565E(iM12565E2)) {
                boolean zM12570J = slotReader.m12570J(iM12565E2);
                if (zM12570J) {
                    composerImpl.changeListWriter.m175888i();
                    composerImpl.changeListWriter.m175902w(slotReader.m12572L(iM12565E2));
                }
                iM12165k1 += m12165k1(composerImpl, iM12565E2, zM12570J || z14, zM12570J ? 0 : i15 + iM12165k1);
                if (zM12570J) {
                    composerImpl.changeListWriter.m175888i();
                    composerImpl.changeListWriter.m175853A();
                }
            }
            if (slotReader.m12570J(i14)) {
                return 1;
            }
            return iM12165k1;
        }
        int iM12563C = slotReader.m12563C(i14);
        Object objM12564D = slotReader.m12564D(i14);
        if (iM12563C != 126665345 || !(objM12564D instanceof C53519z0)) {
            if (iM12563C != 206 || !Intrinsics.m123810e(objM12564D, C3049b.m12459F())) {
                if (slotReader.m12570J(i14)) {
                    return 1;
                }
                return slotReader.m12574N(i14);
            }
            Object objM12562B = slotReader.m12562B(i14, 0);
            C3018a c3018a = objM12562B instanceof C3018a ? (C3018a) objM12562B : null;
            if (c3018a != null) {
                for (ComposerImpl composerImpl2 : c3018a.getRef().m12311v()) {
                    composerImpl2.m12240i1();
                    composerImpl.parentContext.mo12306q(composerImpl2.getComposition());
                }
            }
            return slotReader.m12574N(i14);
        }
        C53519z0 c53519z0 = (C53519z0) objM12564D;
        Object objM12562B2 = slotReader.m12562B(i14, 0);
        C53417c c53417cM12583a = slotReader.m12583a(i14);
        List listM12495w = C3049b.m12495w(composerImpl.invalidations, i14, slotReader.m12565E(i14) + i14);
        ArrayList arrayList = new ArrayList(listM12495w.size());
        int size = listM12495w.size();
        for (int i16 = 0; i16 < size; i16++) {
            C53471n0 c53471n0 = (C53471n0) listM12495w.get(i16);
            arrayList.add(TuplesKt.m122991a(c53471n0.getScope(), c53471n0.getInstances()));
        }
        C53419c1 c53419c1 = new C53419c1(c53519z0, objM12562B2, composerImpl.getComposition(), composerImpl.slotTable, c53417cM12583a, arrayList, composerImpl.m12269t0(i14));
        composerImpl.parentContext.mo12291b(c53419c1);
        composerImpl.changeListWriter.m175862L();
        composerImpl.changeListWriter.m175864N(composerImpl.getComposition(), composerImpl.parentContext, c53419c1);
        if (!z14) {
            return slotReader.m12574N(i14);
        }
        composerImpl.changeListWriter.m175889j(i15, i14);
        return 0;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: A */
    public boolean mo12166A(double value) {
        Object objM12210T0 = m12210T0();
        if ((objM12210T0 instanceof Double) && value == ((Number) objM12210T0).doubleValue()) {
            return false;
        }
        m12171B1(Double.valueOf(value));
        return true;
    }

    /* renamed from: A0 */
    public final void m12167A0() {
        if (!(!this.isComposing && this.reusingGroup == 100)) {
            C53476o1.m167579a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    /* renamed from: A1 */
    public final void m12168A1(Object value) {
        m12210T0();
        m12171B1(value);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: B, reason: from getter */
    public boolean getInserting() {
        return this.inserting;
    }

    /* renamed from: B0 */
    public final void m12170B0() {
        m12287z0();
        this.parentContext.mo12292c();
        m12287z0();
        this.changeListWriter.m175890k();
        m12182F0();
        this.reader.m12586d();
        this.forciblyRecompose = false;
        this.providersInvalid = C3049b.m12487o(this.providersInvalidStack.m167485i());
    }

    @PublishedApi
    /* renamed from: B1 */
    public final void m12171B1(Object value) {
        if (getInserting()) {
            this.writer.m12743p1(value);
            return;
        }
        if (!this.reader.getHadNext()) {
            C56447b c56447b = this.changeListWriter;
            SlotReader slotReader = this.reader;
            c56447b.m175877a(slotReader.m12583a(slotReader.getParent()), value);
            return;
        }
        int iM12599q = this.reader.m12599q() - 1;
        if (!this.changeListWriter.m175896q()) {
            this.changeListWriter.m175880b0(value, iM12599q);
            return;
        }
        C56447b c56447b2 = this.changeListWriter;
        SlotReader slotReader2 = this.reader;
        c56447b2.m175875Y(value, slotReader2.m12583a(slotReader2.getParent()), iM12599q);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    @NotNull
    /* renamed from: C */
    public InterfaceC3048a mo12172C(int key) {
        mo12271u(key);
        m12245l0();
        return this;
    }

    /* renamed from: C0 */
    public final void m12173C0() {
        if (this.writer.getClosed()) {
            SlotWriter slotWriterM12614F = this.insertTable.m12614F();
            this.writer = slotWriterM12614F;
            slotWriterM12614F.m12711Z0();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
    }

    /* renamed from: C1 */
    public final int m12174C1(int group) {
        int i14;
        if (group >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i14 = iArr[group]) < 0) ? this.reader.m12574N(group) : i14;
        }
        C1744c0 c1744c0 = this.nodeCountVirtualOverrides;
        if (c1744c0 == null || !c1744c0.m6117a(group)) {
            return 0;
        }
        return c1744c0.m6119c(group);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: D */
    public void mo12175D(@NotNull C53504v1<?>[] values) {
        InterfaceC53472n1 interfaceC53472n1M12288z1;
        InterfaceC53472n1 interfaceC53472n1M12266s0 = m12266s0();
        m12264r1(201, C3049b.m12457D());
        boolean z14 = true;
        boolean z15 = false;
        if (getInserting()) {
            interfaceC53472n1M12288z1 = m12288z1(interfaceC53472n1M12266s0, C53490s.m167613d(values, interfaceC53472n1M12266s0, null, 4, null));
            this.writerHasAProvider = true;
        } else {
            Object objM12561A = this.reader.m12561A(0);
            Intrinsics.m123813h(objM12561A, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC53472n1 interfaceC53472n1 = (InterfaceC53472n1) objM12561A;
            Object objM12561A2 = this.reader.m12561A(1);
            Intrinsics.m123813h(objM12561A2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC53472n1 interfaceC53472n12 = (InterfaceC53472n1) objM12561A2;
            InterfaceC53472n1 interfaceC53472n1M167612c = C53490s.m167612c(values, interfaceC53472n1M12266s0, interfaceC53472n12);
            if (mo12229d() && !this.reusing && Intrinsics.m123810e(interfaceC53472n12, interfaceC53472n1M167612c)) {
                m12252n1();
                interfaceC53472n1M12288z1 = interfaceC53472n1;
            } else {
                interfaceC53472n1M12288z1 = m12288z1(interfaceC53472n1M12266s0, interfaceC53472n1M167612c);
                if (!this.reusing && Intrinsics.m123810e(interfaceC53472n1M12288z1, interfaceC53472n1)) {
                    z14 = false;
                }
                z15 = z14;
            }
        }
        if (z15 && !getInserting()) {
            m12234f1(interfaceC53472n1M12288z1);
        }
        this.providersInvalidStack.m167486j(C3049b.m12488p(this.providersInvalid));
        this.providersInvalid = z15;
        this.providerCache = interfaceC53472n1M12288z1;
        m12258p1(202, C3049b.m12454A(), C3053f.INSTANCE.m12520a(), interfaceC53472n1M12288z1);
    }

    /* renamed from: D0 */
    public final void m12176D0(boolean isNode, C53468m1 newPending) {
        this.pendingStack.m167393h(this.pending);
        this.pending = newPending;
        this.parentStateStack.m167486j(this.groupNodeCount);
        this.parentStateStack.m167486j(this.rGroupIndex);
        this.parentStateStack.m167486j(this.nodeIndex);
        if (isNode) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    /* renamed from: D1 */
    public final void m12177D1() {
        if (!this.nodeExpected) {
            C3049b.m12491s("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    @NotNull
    /* renamed from: E */
    public InterfaceC53427e<?> mo12178E() {
        return this.applier;
    }

    /* renamed from: E0 */
    public final void m12179E0(int expectedNodeCount, boolean inserting) {
        C53468m1 c53468m1M167392g = this.pendingStack.m167392g();
        if (c53468m1M167392g != null && !inserting) {
            c53468m1M167392g.m167502l(c53468m1M167392g.getGroupIndex() + 1);
        }
        this.pending = c53468m1M167392g;
        this.nodeIndex = this.parentStateStack.m167485i() + expectedNodeCount;
        this.rGroupIndex = this.parentStateStack.m167485i();
        this.groupNodeCount = this.parentStateStack.m167485i() + expectedNodeCount;
    }

    /* renamed from: E1 */
    public final void m12180E1() {
        if (this.nodeExpected) {
            C3049b.m12491s("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: F */
    public InterfaceC53450i2 mo12181F() {
        C53417c c53417cM12583a;
        Function1<InterfaceC53462l, Unit> function1M12539h;
        C3054g c3054g = null;
        C3054g c3054gM167392g = this.invalidateStack.m167389d() ? this.invalidateStack.m167392g() : null;
        if (c3054gM167392g != null) {
            c3054gM167392g.m12530E(false);
        }
        if (c3054gM167392g != null && (function1M12539h = c3054gM167392g.m12539h(this.compositionToken)) != null) {
            this.changeListWriter.m175885f(function1M12539h, getComposition());
        }
        if (c3054gM167392g != null && !c3054gM167392g.m12547p() && (c3054gM167392g.m12548q() || this.forceRecomposeScopes)) {
            if (c3054gM167392g.getAnchor() == null) {
                if (getInserting()) {
                    SlotWriter slotWriter = this.writer;
                    c53417cM12583a = slotWriter.m12668E(slotWriter.getParent());
                } else {
                    SlotReader slotReader = this.reader;
                    c53417cM12583a = slotReader.m12583a(slotReader.getParent());
                }
                c3054gM167392g.m12526A(c53417cM12583a);
            }
            c3054gM167392g.m12528C(false);
            c3054g = c3054gM167392g;
        }
        m12284y0(false);
        return c3054g;
    }

    /* renamed from: F0 */
    public final void m12182F0() {
        this.changeListWriter.m175893n();
        if (!this.pendingStack.m167388c()) {
            C3049b.m12491s("Start/end imbalance");
        }
        m12251n0();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: G */
    public void mo12183G() {
        m12258p1(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null, C3053f.INSTANCE.m12521b(), null);
        this.nodeExpected = true;
    }

    /* renamed from: G0 */
    public final void m12184G0() {
        C3056i c3056i = new C3056i();
        if (this.sourceMarkersEnabled) {
            c3056i.m12625p();
        }
        if (this.parentContext.mo12293d()) {
            c3056i.m12624o();
        }
        this.insertTable = c3056i;
        SlotWriter slotWriterM12614F = c3056i.m12614F();
        slotWriterM12614F.m12682L(true);
        this.writer = slotWriterM12614F;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    @NotNull
    /* renamed from: H */
    public CoroutineContext mo12185H() {
        return this.parentContext.getEffectCoroutineContext();
    }

    /* renamed from: H0 */
    public final boolean m12186H0() {
        return this.childrenComposing > 0;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: I */
    public void mo12187I(Object value) {
        m12279w1(value);
    }

    @NotNull
    /* renamed from: I0, reason: from getter */
    public InterfaceC53514y getComposition() {
        return this.composition;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: J */
    public void mo12189J() {
        m12287z0();
        C3054g c3054gM12190J0 = m12190J0();
        if (c3054gM12190J0 == null || !c3054gM12190J0.m12548q()) {
            return;
        }
        c3054gM12190J0.m12527B(true);
    }

    /* renamed from: J0 */
    public final C3054g m12190J0() {
        C53421c3<C3054g> c53421c3 = this.invalidateStack;
        if (this.childrenComposing == 0 && c53421c3.m167389d()) {
            return c53421c3.m167390e();
        }
        return null;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: K */
    public void mo12191K() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.m12625p();
        this.insertTable.m12625p();
        this.writer.m12760y1();
    }

    /* renamed from: K0, reason: from getter */
    public final C56446a getDeferredChanges() {
        return this.deferredChanges;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: L */
    public InterfaceC53508w1 mo12193L() {
        return m12190J0();
    }

    /* renamed from: L0 */
    public final Object m12194L0(SlotReader slotReader) {
        return slotReader.m12572L(slotReader.getParent());
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: M */
    public void mo12195M() {
        if (this.reusing && this.reader.getParent() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        m12284y0(false);
    }

    @NotNull
    /* renamed from: M0, reason: from getter */
    public final SlotReader getReader() {
        return this.reader;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: N */
    public void mo12197N(int key) {
        m12258p1(key, null, C3053f.INSTANCE.m12520a(), null);
    }

    /* renamed from: N0 */
    public final int m12198N0(SlotReader slotReader, int i14) {
        Object objM12608z;
        if (!slotReader.m12567G(i14)) {
            int iM12563C = slotReader.m12563C(i14);
            return (iM12563C != 207 || (objM12608z = slotReader.m12608z(i14)) == null || Intrinsics.m123810e(objM12608z, InterfaceC3048a.INSTANCE.m12453a())) ? iM12563C : objM12608z.hashCode();
        }
        Object objM12564D = slotReader.m12564D(i14);
        if (objM12564D == null) {
            return 0;
        }
        if (objM12564D instanceof Enum) {
            return ((Enum) objM12564D).ordinal();
        }
        if (objM12564D instanceof C53519z0) {
            return 126665345;
        }
        return objM12564D.hashCode();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: O */
    public Object mo12199O() {
        return m12212U0();
    }

    /* renamed from: O0 */
    public final void m12200O0(List<Pair<C53419c1, C53419c1>> references) throws Throwable {
        C56447b c56447b;
        C56446a c56446a;
        C56447b c56447b2;
        C56446a c56446a2;
        C3056i slotTable;
        C53417c anchor;
        SlotReader slotReader;
        C59137a c59137a;
        C56446a c56446a3;
        C56447b c56447b3;
        C56446a c56446aM175894o;
        C56447b c56447b4;
        C56446a c56446a4;
        int i14;
        int i15;
        C3056i slotTable2;
        C56447b c56447b5 = this.changeListWriter;
        C56446a c56446a5 = this.lateChanges;
        C56446a c56446aM175894o2 = c56447b5.getChangeList();
        try {
            c56447b5.m175870T(c56446a5);
            this.changeListWriter.m175868R();
            int size = references.size();
            int i16 = 0;
            int i17 = 0;
            while (i17 < size) {
                try {
                    Pair<C53419c1, C53419c1> pair = references.get(i17);
                    C53419c1 c53419c1M122967a = pair.m122967a();
                    C53419c1 c53419c1M122968b = pair.m122968b();
                    C53417c anchor2 = c53419c1M122967a.getAnchor();
                    int iM12621j = c53419c1M122967a.getSlotTable().m12621j(anchor2);
                    IntRef intRef = new IntRef(i16, 1, null);
                    this.changeListWriter.m175884e(intRef, anchor2);
                    if (c53419c1M122968b == null) {
                        if (Intrinsics.m123810e(c53419c1M122967a.getSlotTable(), this.insertTable)) {
                            m12263r0();
                        }
                        SlotReader slotReaderM12613E = c53419c1M122967a.getSlotTable().m12613E();
                        try {
                            slotReaderM12613E.m12577Q(iM12621j);
                            this.changeListWriter.m175905z(iM12621j);
                            C56446a c56446a6 = new C56446a();
                            m12155b1(this, null, null, null, null, new C3021d(c56446a6, slotReaderM12613E, c53419c1M122967a), 15, null);
                            this.changeListWriter.m175898s(c56446a6, intRef);
                            Unit unit = Unit.f159932a;
                            slotReaderM12613E.m12586d();
                            i15 = size;
                            c56447b2 = c56447b5;
                            c56446a2 = c56446aM175894o2;
                            i14 = i17;
                        } finally {
                        }
                    } else {
                        C53414b1 c53414b1Mo12303n = this.parentContext.mo12303n(c53419c1M122968b);
                        if (c53414b1Mo12303n == null || (slotTable = c53414b1Mo12303n.getSlotTable()) == null) {
                            slotTable = c53419c1M122968b.getSlotTable();
                        }
                        if (c53414b1Mo12303n == null || (slotTable2 = c53414b1Mo12303n.getSlotTable()) == null || (anchor = slotTable2.m12620b(0)) == null) {
                            anchor = c53419c1M122968b.getAnchor();
                        }
                        List<? extends Object> listM12489q = C3049b.m12489q(slotTable, anchor);
                        if (!listM12489q.isEmpty()) {
                            this.changeListWriter.m175879b(listM12489q, intRef);
                            if (Intrinsics.m123810e(c53419c1M122967a.getSlotTable(), this.slotTable)) {
                                int iM12621j2 = this.slotTable.m12621j(anchor2);
                                m12282x1(iM12621j2, m12174C1(iM12621j2) + listM12489q.size());
                            }
                        }
                        this.changeListWriter.m175881c(c53414b1Mo12303n, this.parentContext, c53419c1M122968b, c53419c1M122967a);
                        SlotReader slotReaderM12613E2 = slotTable.m12613E();
                        try {
                            SlotReader reader = getReader();
                            int[] iArr = this.nodeCountOverrides;
                            C59137a c59137a2 = this.providerUpdates;
                            this.nodeCountOverrides = null;
                            this.providerUpdates = null;
                            try {
                                m12246l1(slotReaderM12613E2);
                                int iM12621j3 = slotTable.m12621j(anchor);
                                slotReaderM12613E2.m12577Q(iM12621j3);
                                this.changeListWriter.m175905z(iM12621j3);
                                c56446a3 = new C56446a();
                                c56447b3 = this.changeListWriter;
                                c56446aM175894o = c56447b3.getChangeList();
                                try {
                                    c56447b3.m175870T(c56446a3);
                                    slotReader = slotReaderM12613E2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    c59137a = c59137a2;
                                    slotReader = slotReaderM12613E2;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                c59137a = c59137a2;
                                slotReader = slotReaderM12613E2;
                            }
                            try {
                                C56447b c56447b6 = this.changeListWriter;
                                i14 = i17;
                                boolean zM175895p = c56447b6.getImplicitRootStart();
                                i15 = size;
                                try {
                                    c56447b6.m175871U(false);
                                    try {
                                        c59137a = c59137a2;
                                        c56447b2 = c56447b5;
                                        c56446a2 = c56446aM175894o2;
                                        c56446a4 = c56446aM175894o;
                                        c56447b4 = c56447b3;
                                        try {
                                            m12225a1(c53419c1M122968b.getComposition(), c53419c1M122967a.getComposition(), Integer.valueOf(slotReader.getCurrent()), c53419c1M122968b.m167381d(), new C3022e(c53419c1M122967a));
                                            try {
                                                c56447b6.m175871U(zM175895p);
                                                try {
                                                    c56447b4.m175870T(c56446a4);
                                                    this.changeListWriter.m175898s(c56446a3, intRef);
                                                    Unit unit2 = Unit.f159932a;
                                                    try {
                                                        m12246l1(reader);
                                                        this.nodeCountOverrides = iArr;
                                                        this.providerUpdates = c59137a;
                                                        try {
                                                            slotReader.m12586d();
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            c56447b = c56447b2;
                                                            c56446a = c56446a2;
                                                            c56447b.m175870T(c56446a);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        slotReader.m12586d();
                                                        throw th;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    m12246l1(reader);
                                                    this.nodeCountOverrides = iArr;
                                                    this.providerUpdates = c59137a;
                                                    throw th;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                c56447b4.m175870T(c56446a4);
                                                throw th;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            c56447b6.m175871U(zM175895p);
                                            throw th;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        c59137a = c59137a2;
                                        c56446a4 = c56446aM175894o;
                                        c56447b4 = c56447b3;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    c59137a = c59137a2;
                                    c56447b4 = c56447b3;
                                    c56446a4 = c56446aM175894o;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                c59137a = c59137a2;
                                c56447b4 = c56447b3;
                                c56446a4 = c56446aM175894o;
                                c56447b4.m175870T(c56446a4);
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            slotReader = slotReaderM12613E2;
                        }
                    }
                    this.changeListWriter.m175873W();
                    i17 = i14 + 1;
                    size = i15;
                    c56447b5 = c56447b2;
                    c56446aM175894o2 = c56446a2;
                    i16 = 0;
                } catch (Throwable th15) {
                    th = th15;
                    c56447b2 = c56447b5;
                    c56446a2 = c56446aM175894o2;
                }
            }
            C56447b c56447b7 = c56447b5;
            C56446a c56446a7 = c56446aM175894o2;
            this.changeListWriter.m175887h();
            this.changeListWriter.m175905z(0);
            c56447b7.m175870T(c56446a7);
        } catch (Throwable th16) {
            th = th16;
            c56447b = c56447b5;
            c56446a = c56446aM175894o2;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    @NotNull
    /* renamed from: P */
    public InterfaceC86423a mo12201P() {
        return this.slotTable;
    }

    /* renamed from: P0 */
    public void m12202P0(@NotNull List<Pair<C53419c1, C53419c1>> references) {
        try {
            m12200O0(references);
            m12251n0();
        } catch (Throwable th4) {
            m12224a0();
            throw th4;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: Q */
    public boolean mo12203Q(Object value) {
        if (m12210T0() == value) {
            return false;
        }
        m12171B1(value);
        return true;
    }

    /* renamed from: Q0 */
    public final int m12204Q0(int index) {
        return (-2) - index;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: R */
    public void mo12205R(@NotNull C53504v1<?> value) {
        InterfaceC53456j3<?> interfaceC53456j3;
        InterfaceC53472n1 interfaceC53472n1M12266s0 = m12266s0();
        m12264r1(201, C3049b.m12457D());
        Object objMo12199O = mo12199O();
        if (Intrinsics.m123810e(objMo12199O, InterfaceC3048a.INSTANCE.m12453a())) {
            interfaceC53456j3 = null;
        } else {
            Intrinsics.m123813h(objMo12199O, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            interfaceC53456j3 = (InterfaceC53456j3) objMo12199O;
        }
        AbstractC53474o<?> abstractC53474oM167653b = value.m167653b();
        Intrinsics.m123813h(abstractC53474oM167653b, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        InterfaceC53456j3<?> interfaceC53456j3Mo167577b = abstractC53474oM167653b.mo167577b(value, interfaceC53456j3);
        boolean zM123810e = Intrinsics.m123810e(interfaceC53456j3Mo167577b, interfaceC53456j3);
        if (!zM123810e) {
            mo12187I(interfaceC53456j3Mo167577b);
        }
        boolean z14 = true;
        boolean z15 = false;
        if (getInserting()) {
            if (value.getCanOverride() || !C53490s.m167610a(interfaceC53472n1M12266s0, abstractC53474oM167653b)) {
                interfaceC53472n1M12266s0 = interfaceC53472n1M12266s0.mo167574m(abstractC53474oM167653b, interfaceC53456j3Mo167577b);
            }
            this.writerHasAProvider = true;
        } else {
            SlotReader slotReader = this.reader;
            Object objM12608z = slotReader.m12608z(slotReader.getCurrent());
            Intrinsics.m123813h(objM12608z, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC53472n1 interfaceC53472n1 = (InterfaceC53472n1) objM12608z;
            interfaceC53472n1M12266s0 = (!(mo12229d() && zM123810e) && (value.getCanOverride() || !C53490s.m167610a(interfaceC53472n1M12266s0, abstractC53474oM167653b))) ? interfaceC53472n1M12266s0.mo167574m(abstractC53474oM167653b, interfaceC53456j3Mo167577b) : interfaceC53472n1;
            if (!this.reusing && interfaceC53472n1 == interfaceC53472n1M12266s0) {
                z14 = false;
            }
            z15 = z14;
        }
        if (z15 && !getInserting()) {
            m12234f1(interfaceC53472n1M12266s0);
        }
        this.providersInvalidStack.m167486j(C3049b.m12488p(this.providersInvalid));
        this.providersInvalid = z15;
        this.providerCache = interfaceC53472n1M12266s0;
        m12258p1(202, C3049b.m12454A(), C3053f.INSTANCE.m12520a(), interfaceC53472n1M12266s0);
    }

    /* renamed from: R0 */
    public final void m12206R0(C53519z0<Object> content, InterfaceC53472n1 locals, Object parameter, boolean force) {
        mo12209T(126665345, content);
        m12168A1(parameter);
        int compoundKeyHash = getCompoundKeyHash();
        try {
            this.compoundKeyHash = 126665345;
            boolean z14 = false;
            if (getInserting()) {
                SlotWriter.m12658v0(this.writer, 0, 1, null);
            }
            if (!getInserting() && !Intrinsics.m123810e(this.reader.m12594l(), locals)) {
                z14 = true;
            }
            if (z14) {
                m12234f1(locals);
            }
            m12258p1(202, C3049b.m12454A(), C3053f.INSTANCE.m12520a(), locals);
            this.providerCache = null;
            if (!getInserting() || force) {
                boolean z15 = this.providersInvalid;
                this.providersInvalid = z14;
                C53412b.m167371d(this, C76975c.m241306c(316014703, true, new C3023f(content, parameter)));
                this.providersInvalid = z15;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.mo12300k(new C53419c1(content, parameter, getComposition(), this.insertTable, slotWriter.m12668E(slotWriter.m12675H0(slotWriter.getParent())), C41063f.m123527n(), m12266s0()));
            }
            m12287z0();
            this.providerCache = null;
            this.compoundKeyHash = compoundKeyHash;
            mo12219Y();
        } catch (Throwable th4) {
            m12287z0();
            this.providerCache = null;
            this.compoundKeyHash = compoundKeyHash;
            mo12219Y();
            throw th4;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: S */
    public void mo12207S() {
        m12258p1(-127, null, C3053f.INSTANCE.m12520a(), null);
    }

    /* renamed from: S0, reason: from getter */
    public final boolean getIsComposing() {
        return this.isComposing;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: T */
    public void mo12209T(int key, Object dataKey) {
        m12258p1(key, dataKey, C3053f.INSTANCE.m12520a(), null);
    }

    @PublishedApi
    /* renamed from: T0 */
    public final Object m12210T0() {
        if (getInserting()) {
            m12180E1();
            return InterfaceC3048a.INSTANCE.m12453a();
        }
        Object objM12571K = this.reader.m12571K();
        return (!this.reusing || (objM12571K instanceof InterfaceC53440g2)) ? objM12571K : InterfaceC3048a.INSTANCE.m12453a();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: U */
    public void mo12211U() {
        this.reusing = false;
    }

    @PublishedApi
    /* renamed from: U0 */
    public final Object m12212U0() {
        if (getInserting()) {
            m12180E1();
            return InterfaceC3048a.INSTANCE.m12453a();
        }
        Object objM12571K = this.reader.m12571K();
        return (!this.reusing || (objM12571K instanceof InterfaceC53440g2)) ? objM12571K instanceof C53430e2 ? ((C53430e2) objM12571K).getWrapped() : objM12571K : InterfaceC3048a.INSTANCE.m12453a();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: V */
    public <T> void mo12213V(@NotNull Function0<? extends T> factory) {
        m12177D1();
        if (!getInserting()) {
            C3049b.m12491s("createNode() can only be called when inserting");
        }
        int iM167481e = this.parentStateStack.m167481e();
        SlotWriter slotWriter = this.writer;
        C53417c c53417cM12668E = slotWriter.m12668E(slotWriter.getParent());
        this.groupNodeCount++;
        this.insertFixups.m175907b(factory, iM167481e, c53417cM12668E);
    }

    /* renamed from: V0 */
    public final Object m12214V0(SlotReader slotReader, int i14) {
        return slotReader.m12572L(i14);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: W */
    public void mo12215W() {
        m12287z0();
        m12287z0();
        this.providersInvalid = C3049b.m12487o(this.providersInvalidStack.m167485i());
        this.providerCache = null;
    }

    /* renamed from: W0 */
    public final int m12216W0(int groupLocation, int group, int recomposeGroup, int recomposeIndex) {
        int iM12576P = this.reader.m12576P(group);
        while (iM12576P != recomposeGroup && !this.reader.m12570J(iM12576P)) {
            iM12576P = this.reader.m12576P(iM12576P);
        }
        if (this.reader.m12570J(iM12576P)) {
            recomposeIndex = 0;
        }
        if (iM12576P == group) {
            return recomposeIndex;
        }
        int iM12174C1 = (m12174C1(iM12576P) - this.reader.m12574N(group)) + recomposeIndex;
        loop1: while (recomposeIndex < iM12174C1 && iM12576P != groupLocation) {
            iM12576P++;
            while (iM12576P < groupLocation) {
                int iM12565E = this.reader.m12565E(iM12576P) + iM12576P;
                if (groupLocation >= iM12565E) {
                    recomposeIndex += this.reader.m12570J(iM12576P) ? 1 : m12174C1(iM12576P);
                    iM12576P = iM12565E;
                }
            }
            break loop1;
        }
        return recomposeIndex;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: X, reason: from getter */
    public int getCompoundKeyHash() {
        return this.compoundKeyHash;
    }

    /* renamed from: X0 */
    public final void m12218X0(@NotNull Function0<Unit> block) {
        if (this.isComposing) {
            C3049b.m12491s("Preparing a composition while composing is not supported");
        }
        this.isComposing = true;
        try {
            block.invoke();
        } finally {
            this.isComposing = false;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: Y */
    public void mo12219Y() {
        m12287z0();
    }

    /* renamed from: Y0 */
    public final int m12220Y0(int group) {
        int iM12576P = this.reader.m12576P(group) + 1;
        int i14 = 0;
        while (iM12576P < group) {
            if (!this.reader.m12567G(iM12576P)) {
                i14++;
            }
            iM12576P += this.reader.m12565E(iM12576P);
        }
        return i14;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: Z */
    public void mo12221Z() {
        m12287z0();
    }

    /* renamed from: Z0 */
    public final boolean m12222Z0(@NotNull C59142f<C3054g, Object> invalidationsRequested) {
        if (!this.changes.m175827c()) {
            C3049b.m12491s("Expected applyChanges() to have been called");
        }
        if (invalidationsRequested.m185104e() <= 0 && this.invalidations.isEmpty() && !this.forciblyRecompose) {
            return false;
        }
        m12278w0(invalidationsRequested, null);
        return this.changes.m175828d();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: a */
    public int mo12223a() {
        return getInserting() ? -this.writer.getParent() : this.reader.getParent();
    }

    /* renamed from: a0 */
    public final void m12224a0() {
        m12251n0();
        this.pendingStack.m167386a();
        this.parentStateStack.m167477a();
        this.entersStack.m167477a();
        this.providersInvalidStack.m167477a();
        this.providerUpdates = null;
        this.insertFixups.m175906a();
        this.compoundKeyHash = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.forciblyRecompose = false;
        this.reusingGroup = -1;
        if (!this.reader.getClosed()) {
            this.reader.m12586d();
        }
        if (this.writer.getClosed()) {
            return;
        }
        m12184G0();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    /* renamed from: a1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <R> R m12225a1(kotlin.InterfaceC53514y r7, kotlin.InterfaceC53514y r8, java.lang.Integer r9, java.util.List<? extends kotlin.Pair<androidx.compose.runtime.C3054g, ? extends java.lang.Object>> r10, kotlin.jvm.functions.Function0<? extends R> r11) {
        /*
            r6 = this;
            boolean r0 = r6.isComposing
            int r1 = r6.nodeIndex
            r2 = 1
            r6.isComposing = r2     // Catch: java.lang.Throwable -> L26
            r2 = 0
            r6.nodeIndex = r2     // Catch: java.lang.Throwable -> L26
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L26
        Le:
            if (r2 >= r3) goto L2f
            java.lang.Object r4 = r10.get(r2)     // Catch: java.lang.Throwable -> L26
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Throwable -> L26
            java.lang.Object r5 = r4.m122967a()     // Catch: java.lang.Throwable -> L26
            androidx.compose.runtime.g r5 = (androidx.compose.runtime.C3054g) r5     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r4.m122968b()     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L28
            r6.m12276v1(r5, r4)     // Catch: java.lang.Throwable -> L26
            goto L2c
        L26:
            r7 = move-exception
            goto L48
        L28:
            r4 = 0
            r6.m12276v1(r5, r4)     // Catch: java.lang.Throwable -> L26
        L2c:
            int r2 = r2 + 1
            goto Le
        L2f:
            if (r7 == 0) goto L3f
            if (r9 == 0) goto L38
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L26
            goto L39
        L38:
            r9 = -1
        L39:
            java.lang.Object r7 = r7.mo12336g(r8, r9, r11)     // Catch: java.lang.Throwable -> L26
            if (r7 != 0) goto L43
        L3f:
            java.lang.Object r7 = r11.invoke()     // Catch: java.lang.Throwable -> L26
        L43:
            r6.isComposing = r0
            r6.nodeIndex = r1
            return r7
        L48:
            r6.isComposing = r0
            r6.nodeIndex = r1
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m12225a1(n0.y, n0.y, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: b */
    public void mo12226b(@NotNull InterfaceC53508w1 scope) {
        C3054g c3054g = scope instanceof C3054g ? (C3054g) scope : null;
        if (c3054g == null) {
            return;
        }
        c3054g.m12533H(true);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: c */
    public void mo12227c(boolean changed) {
        if (!(this.groupNodeCount == 0)) {
            C3049b.m12491s("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        if (!changed) {
            m12255o1();
            return;
        }
        int current = this.reader.getCurrent();
        int end = this.reader.getEnd();
        this.changeListWriter.m175883d();
        C3049b.m12469P(this.invalidations, current, end);
        this.reader.m12580T();
    }

    /* renamed from: c1 */
    public final void m12228c1() {
        boolean z14 = this.isComposing;
        this.isComposing = true;
        int parent = this.reader.getParent();
        int iM12565E = this.reader.m12565E(parent) + parent;
        int i14 = this.nodeIndex;
        int compoundKeyHash = getCompoundKeyHash();
        int i15 = this.groupNodeCount;
        int i16 = this.rGroupIndex;
        C53471n0 c53471n0M12498z = C3049b.m12498z(this.invalidations, this.reader.getCurrent(), iM12565E);
        boolean z15 = false;
        int i17 = parent;
        while (c53471n0M12498z != null) {
            int location = c53471n0M12498z.getLocation();
            C3049b.m12468O(this.invalidations, location);
            if (c53471n0M12498z.m167571d()) {
                this.reader.m12577Q(location);
                int current = this.reader.getCurrent();
                m12236g1(i17, current, parent);
                this.nodeIndex = m12216W0(location, current, parent, i14);
                this.rGroupIndex = m12220Y0(current);
                int iM12576P = this.reader.m12576P(current);
                this.compoundKeyHash = m12260q0(iM12576P, m12220Y0(iM12576P), parent, compoundKeyHash);
                this.providerCache = null;
                c53471n0M12498z.getScope().m12538g(this);
                this.providerCache = null;
                this.reader.m12578R(parent);
                i17 = current;
                z15 = true;
            } else {
                this.invalidateStack.m167393h(c53471n0M12498z.getScope());
                c53471n0M12498z.getScope().m12556y();
                this.invalidateStack.m167392g();
            }
            c53471n0M12498z = C3049b.m12498z(this.invalidations, this.reader.getCurrent(), iM12565E);
        }
        if (z15) {
            m12236g1(i17, parent, parent);
            this.reader.m12580T();
            int iM12174C1 = m12174C1(parent);
            this.nodeIndex = i14 + iM12174C1;
            this.groupNodeCount = i15 + iM12174C1;
            this.rGroupIndex = i16;
        } else {
            m12255o1();
        }
        this.compoundKeyHash = compoundKeyHash;
        this.isComposing = z14;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: d */
    public boolean mo12229d() {
        C3054g c3054gM12190J0;
        return (getInserting() || this.reusing || this.providersInvalid || (c3054gM12190J0 = m12190J0()) == null || c3054gM12190J0.m12545n() || this.forciblyRecompose) ? false : true;
    }

    /* renamed from: d1 */
    public final void m12230d1() {
        m12242j1(this.reader.getCurrent());
        this.changeListWriter.m175866P();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: e */
    public <T> T mo12231e(@NotNull AbstractC53474o<T> key) {
        return (T) C53490s.m167611b(m12266s0(), key);
    }

    /* renamed from: e1 */
    public final void m12232e1(C53417c anchor) {
        if (this.insertFixups.m175910e()) {
            this.changeListWriter.m175899t(anchor, this.insertTable);
        } else {
            this.changeListWriter.m175900u(anchor, this.insertTable, this.insertFixups);
            this.insertFixups = new C56448c();
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: f */
    public void mo12233f(@NotNull C53519z0<?> value, Object parameter) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        m12206R0(value, m12266s0(), parameter, false);
    }

    /* renamed from: f1 */
    public final void m12234f1(InterfaceC53472n1 providers) {
        C59137a<InterfaceC53472n1> c59137a = this.providerUpdates;
        if (c59137a == null) {
            c59137a = new C59137a<>(0, 1, null);
            this.providerUpdates = c59137a;
        }
        c59137a.m185061b(this.reader.getCurrent(), providers);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: g */
    public <V, T> void mo12235g(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        if (getInserting()) {
            this.insertFixups.m175911f(value, block);
        } else {
            this.changeListWriter.m175878a0(value, block);
        }
    }

    /* renamed from: g1 */
    public final void m12236g1(int oldGroup, int newGroup, int commonRoot) {
        SlotReader slotReader = this.reader;
        int iM12465L = C3049b.m12465L(slotReader, oldGroup, newGroup, commonRoot);
        while (oldGroup > 0 && oldGroup != iM12465L) {
            if (slotReader.m12570J(oldGroup)) {
                this.changeListWriter.m175853A();
            }
            oldGroup = slotReader.m12576P(oldGroup);
        }
        m12281x0(newGroup, iM12465L);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: h */
    public void mo12237h(int marker) {
        if (marker < 0) {
            int i14 = -marker;
            SlotWriter slotWriter = this.writer;
            while (true) {
                int parent = slotWriter.getParent();
                if (parent <= i14) {
                    return;
                } else {
                    m12284y0(slotWriter.m12750t0(parent));
                }
            }
        } else {
            if (getInserting()) {
                SlotWriter slotWriter2 = this.writer;
                while (getInserting()) {
                    m12284y0(slotWriter2.m12750t0(slotWriter2.getParent()));
                }
            }
            SlotReader slotReader = this.reader;
            while (true) {
                int parent2 = slotReader.getParent();
                if (parent2 <= marker) {
                    return;
                } else {
                    m12284y0(slotReader.m12570J(parent2));
                }
            }
        }
    }

    /* renamed from: h1 */
    public final C53417c m12238h1() {
        int i14;
        int i15;
        if (getInserting()) {
            if (!C3049b.m12462I(this.writer)) {
                return null;
            }
            int currentGroup = this.writer.getCurrentGroup() - 1;
            int iM12675H0 = this.writer.m12675H0(currentGroup);
            while (true) {
                int i16 = iM12675H0;
                i15 = currentGroup;
                currentGroup = i16;
                if (currentGroup == this.writer.getParent() || currentGroup < 0) {
                    break;
                }
                iM12675H0 = this.writer.m12675H0(currentGroup);
            }
            return this.writer.m12668E(i15);
        }
        if (!C3049b.m12461H(this.reader)) {
            return null;
        }
        int current = this.reader.getCurrent() - 1;
        int iM12576P = this.reader.m12576P(current);
        while (true) {
            int i17 = iM12576P;
            i14 = current;
            current = i17;
            if (current == this.reader.getParent() || current < 0) {
                break;
            }
            iM12576P = this.reader.m12576P(current);
        }
        return this.reader.m12583a(i14);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    @NotNull
    /* renamed from: i */
    public InterfaceC53486r mo12239i() {
        return m12266s0();
    }

    /* renamed from: i1 */
    public final void m12240i1() {
        if (this.slotTable.m12626q()) {
            C56446a c56446a = new C56446a();
            this.deferredChanges = c56446a;
            SlotReader slotReaderM12613E = this.slotTable.m12613E();
            try {
                this.reader = slotReaderM12613E;
                C56447b c56447b = this.changeListWriter;
                C56446a c56446aM175894o = c56447b.getChangeList();
                try {
                    c56447b.m175870T(c56446a);
                    m12242j1(0);
                    this.changeListWriter.m175863M();
                    c56447b.m175870T(c56446aM175894o);
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    c56447b.m175870T(c56446aM175894o);
                    throw th4;
                }
            } finally {
                slotReaderM12613E.m12586d();
            }
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: j */
    public void mo12241j() {
        m12177D1();
        if (getInserting()) {
            C3049b.m12491s("useNode() called while inserting");
        }
        Object objM12194L0 = m12194L0(this.reader);
        this.changeListWriter.m175902w(objM12194L0);
        if (this.reusing && (objM12194L0 instanceof InterfaceC53452j)) {
            this.changeListWriter.m175882c0(objM12194L0);
        }
    }

    /* renamed from: j1 */
    public final void m12242j1(int groupBeingRemoved) {
        m12165k1(this, groupBeingRemoved, false, 0);
        this.changeListWriter.m175888i();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: k */
    public void mo12243k() {
        m12287z0();
        m12287z0();
        this.providersInvalid = C3049b.m12487o(this.providersInvalidStack.m167485i());
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: l */
    public void mo12244l() {
        m12284y0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12245l0() {
        /*
            r4 = this;
            boolean r0 = r4.getInserting()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"
            if (r0 == 0) goto L24
            androidx.compose.runtime.g r0 = new androidx.compose.runtime.g
            n0.y r2 = r4.getComposition()
            kotlin.jvm.internal.Intrinsics.m123813h(r2, r1)
            androidx.compose.runtime.CompositionImpl r2 = (androidx.compose.runtime.CompositionImpl) r2
            r0.<init>(r2)
            n0.c3<androidx.compose.runtime.g> r1 = r4.invalidateStack
            r1.m167393h(r0)
            r4.m12171B1(r0)
            int r4 = r4.compositionToken
            r0.m12534I(r4)
            return
        L24:
            java.util.List<n0.n0> r0 = r4.invalidations
            androidx.compose.runtime.h r2 = r4.reader
            int r2 = r2.getParent()
            n0.n0 r0 = androidx.compose.runtime.C3049b.m12485m(r0, r2)
            androidx.compose.runtime.h r2 = r4.reader
            java.lang.Object r2 = r2.m12571K()
            androidx.compose.runtime.a$a r3 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r3 = r3.m12453a()
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            if (r3 == 0) goto L54
            androidx.compose.runtime.g r2 = new androidx.compose.runtime.g
            n0.y r3 = r4.getComposition()
            kotlin.jvm.internal.Intrinsics.m123813h(r3, r1)
            androidx.compose.runtime.CompositionImpl r3 = (androidx.compose.runtime.CompositionImpl) r3
            r2.<init>(r3)
            r4.m12171B1(r2)
            goto L5b
        L54:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.Intrinsics.m123813h(r2, r1)
            androidx.compose.runtime.g r2 = (androidx.compose.runtime.C3054g) r2
        L5b:
            if (r0 != 0) goto L69
            boolean r0 = r2.m12544m()
            r1 = 0
            if (r0 == 0) goto L67
            r2.m12529D(r1)
        L67:
            if (r0 == 0) goto L6a
        L69:
            r1 = 1
        L6a:
            r2.m12530E(r1)
            n0.c3<androidx.compose.runtime.g> r0 = r4.invalidateStack
            r0.m167393h(r2)
            int r4 = r4.compositionToken
            r2.m12534I(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m12245l0():void");
    }

    /* renamed from: l1 */
    public final void m12246l1(@NotNull SlotReader slotReader) {
        this.reader = slotReader;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: m */
    public void mo12247m(@NotNull Function0<Unit> effect) {
        this.changeListWriter.m175872V(effect);
    }

    /* renamed from: m0 */
    public final void m12248m0() {
        this.providerUpdates = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* renamed from: m1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m12249m1() {
        /*
            r9 = this;
            java.util.List<n0.n0> r0 = r9.invalidations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc
            r9.m12252n1()
            return
        Lc:
            androidx.compose.runtime.h r0 = r9.reader
            int r1 = r0.m12596n()
            java.lang.Object r2 = r0.m12597o()
            java.lang.Object r3 = r0.m12594l()
            int r4 = r9.rGroupIndex
            r5 = 207(0xcf, float:2.9E-43)
            r6 = 3
            if (r2 != 0) goto L57
            if (r3 == 0) goto L46
            if (r1 != r5) goto L46
            androidx.compose.runtime.a$a r7 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r7 = r7.m12453a()
            boolean r7 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r7)
            if (r7 != 0) goto L46
            int r7 = r3.hashCode()
            int r8 = r9.getCompoundKeyHash()
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r4
            r9.compoundKeyHash = r7
            goto L75
        L46:
            int r7 = r9.getCompoundKeyHash()
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r1
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r4
        L54:
            r9.compoundKeyHash = r7
            goto L75
        L57:
            boolean r7 = r2 instanceof java.lang.Enum
            if (r7 == 0) goto L70
            r7 = r2
            java.lang.Enum r7 = (java.lang.Enum) r7
            int r7 = r7.ordinal()
        L62:
            int r8 = r9.getCompoundKeyHash()
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            goto L54
        L70:
            int r7 = r2.hashCode()
            goto L62
        L75:
            boolean r7 = r0.m12569I()
            r8 = 0
            r9.m12267s1(r7, r8)
            r9.m12228c1()
            r0.m12589g()
            if (r2 != 0) goto Lc3
            if (r3 == 0) goto Lae
            if (r1 != r5) goto Lae
            androidx.compose.runtime.a$a r0 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r0 = r0.m12453a()
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r0)
            if (r0 != 0) goto Lae
            int r0 = r3.hashCode()
            int r1 = r9.getCompoundKeyHash()
            r1 = r1 ^ r4
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            return
        Lae:
            int r0 = r9.getCompoundKeyHash()
            r0 = r0 ^ r4
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            int r1 = java.lang.Integer.hashCode(r1)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            return
        Lc3:
            boolean r0 = r2 instanceof java.lang.Enum
            if (r0 == 0) goto Le1
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r0 = r2.ordinal()
            int r1 = r9.getCompoundKeyHash()
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            return
        Le1:
            int r0 = r2.hashCode()
            int r1 = r9.getCompoundKeyHash()
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m12249m1():void");
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: n */
    public void mo12250n() {
        m12258p1(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null, C3053f.INSTANCE.m12522c(), null);
        this.nodeExpected = true;
    }

    /* renamed from: n0 */
    public final void m12251n0() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compoundKeyHash = 0;
        this.nodeExpected = false;
        this.changeListWriter.m175869S();
        this.invalidateStack.m167386a();
        m12254o0();
    }

    /* renamed from: n1 */
    public final void m12252n1() {
        this.groupNodeCount += this.reader.m12579S();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: o */
    public void mo12253o(int key, Object dataKey) {
        if (!getInserting() && this.reader.m12596n() == key && !Intrinsics.m123810e(this.reader.m12594l(), dataKey) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.getCurrent();
            this.reusing = true;
        }
        m12258p1(key, null, C3053f.INSTANCE.m12520a(), dataKey);
    }

    /* renamed from: o0 */
    public final void m12254o0() {
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    /* renamed from: o1 */
    public final void m12255o1() {
        this.groupNodeCount = this.reader.m12604v();
        this.reader.m12580T();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: p */
    public void mo12256p() {
        if (!(this.groupNodeCount == 0)) {
            C3049b.m12491s("No nodes can be emitted before calling skipAndEndGroup");
        }
        C3054g c3054gM12190J0 = m12190J0();
        if (c3054gM12190J0 != null) {
            c3054gM12190J0.m12557z();
        }
        if (this.invalidations.isEmpty()) {
            m12255o1();
        } else {
            m12228c1();
        }
    }

    /* renamed from: p0 */
    public final void m12257p0(@NotNull C59142f<C3054g, Object> invalidationsRequested, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        if (!this.changes.m175827c()) {
            C3049b.m12491s("Expected applyChanges() to have been called");
        }
        m12278w0(invalidationsRequested, content);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /* renamed from: p1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12258p1(int r11, java.lang.Object r12, int r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m12258p1(int, java.lang.Object, int, java.lang.Object):void");
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: q */
    public boolean mo12259q() {
        C3054g c3054gM12190J0;
        return !mo12229d() || this.providersInvalid || ((c3054gM12190J0 = m12190J0()) != null && c3054gM12190J0.m12543l());
    }

    /* renamed from: q0 */
    public final int m12260q0(int group, int rGroupIndex, int recomposeGroup, int recomposeKey) {
        if (group == recomposeGroup) {
            return recomposeKey;
        }
        int iM12198N0 = m12198N0(this.reader, group);
        if (iM12198N0 == 126665345) {
            return iM12198N0;
        }
        int iM12576P = this.reader.m12576P(group);
        if (iM12576P != recomposeGroup) {
            recomposeKey = m12260q0(iM12576P, m12220Y0(iM12576P), recomposeGroup, recomposeKey);
        }
        if (this.reader.m12567G(group)) {
            rGroupIndex = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(recomposeKey, 3) ^ iM12198N0, 3) ^ rGroupIndex;
    }

    /* renamed from: q1 */
    public final void m12261q1(int key) {
        m12258p1(key, null, C3053f.INSTANCE.m12520a(), null);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: r */
    public void mo12262r() {
        m12287z0();
    }

    /* renamed from: r0 */
    public final void m12263r0() {
        C3049b.m12470Q(this.writer.getClosed());
        m12184G0();
    }

    /* renamed from: r1 */
    public final void m12264r1(int key, Object dataKey) {
        m12258p1(key, dataKey, C3053f.INSTANCE.m12520a(), null);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    @NotNull
    /* renamed from: s */
    public AbstractC3050c mo12265s() {
        ComposerImpl composerImpl;
        m12264r1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, C3049b.m12459F());
        if (getInserting()) {
            SlotWriter.m12658v0(this.writer, 0, 1, null);
        }
        Object objM12210T0 = m12210T0();
        C3018a c3018a = objM12210T0 instanceof C3018a ? (C3018a) objM12210T0 : null;
        if (c3018a == null) {
            int compoundKeyHash = getCompoundKeyHash();
            boolean z14 = this.forceRecomposeScopes;
            boolean z15 = this.sourceMarkersEnabled;
            InterfaceC53514y composition = getComposition();
            CompositionImpl compositionImpl = composition instanceof CompositionImpl ? (CompositionImpl) composition : null;
            C53494t observerHolder = compositionImpl != null ? compositionImpl.getObserverHolder() : null;
            composerImpl = this;
            c3018a = new C3018a(composerImpl.new C3019b(compoundKeyHash, z14, z15, observerHolder));
            composerImpl.m12171B1(c3018a);
        } else {
            composerImpl = this;
        }
        c3018a.getRef().m12314y(composerImpl.m12266s0());
        composerImpl.m12287z0();
        return c3018a.getRef();
    }

    /* renamed from: s0 */
    public final InterfaceC53472n1 m12266s0() {
        InterfaceC53472n1 interfaceC53472n1 = this.providerCache;
        return interfaceC53472n1 != null ? interfaceC53472n1 : m12269t0(this.reader.getParent());
    }

    /* renamed from: s1 */
    public final void m12267s1(boolean isNode, Object data) {
        if (isNode) {
            this.reader.m12582V();
            return;
        }
        if (data != null && this.reader.m12594l() != data) {
            this.changeListWriter.m175876Z(data);
        }
        this.reader.m12581U();
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: t */
    public boolean mo12268t(Object value) {
        if (Intrinsics.m123810e(m12210T0(), value)) {
            return false;
        }
        m12171B1(value);
        return true;
    }

    /* renamed from: t0 */
    public final InterfaceC53472n1 m12269t0(int group) {
        InterfaceC53472n1 interfaceC53472n1M185060a;
        if (getInserting() && this.writerHasAProvider) {
            int parent = this.writer.getParent();
            while (parent > 0) {
                if (this.writer.m12732k0(parent) == 202 && Intrinsics.m123810e(this.writer.m12734l0(parent), C3049b.m12454A())) {
                    Object objM12728i0 = this.writer.m12728i0(parent);
                    Intrinsics.m123813h(objM12728i0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    InterfaceC53472n1 interfaceC53472n1 = (InterfaceC53472n1) objM12728i0;
                    this.providerCache = interfaceC53472n1;
                    return interfaceC53472n1;
                }
                parent = this.writer.m12675H0(parent);
            }
        }
        if (this.reader.getGroupsSize() > 0) {
            while (group > 0) {
                if (this.reader.m12563C(group) == 202 && Intrinsics.m123810e(this.reader.m12564D(group), C3049b.m12454A())) {
                    C59137a<InterfaceC53472n1> c59137a = this.providerUpdates;
                    if (c59137a == null || (interfaceC53472n1M185060a = c59137a.m185060a(group)) == null) {
                        Object objM12608z = this.reader.m12608z(group);
                        Intrinsics.m123813h(objM12608z, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC53472n1M185060a = (InterfaceC53472n1) objM12608z;
                    }
                    this.providerCache = interfaceC53472n1M185060a;
                    return interfaceC53472n1M185060a;
                }
                group = this.reader.m12576P(group);
            }
        }
        InterfaceC53472n1 interfaceC53472n12 = this.parentProvider;
        this.providerCache = interfaceC53472n12;
        return interfaceC53472n12;
    }

    /* renamed from: t1 */
    public final void m12270t1() {
        this.reusingGroup = 100;
        this.reusing = true;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: u */
    public void mo12271u(int key) {
        if (this.pending != null) {
            m12258p1(key, null, C3053f.INSTANCE.m12520a(), null);
            return;
        }
        m12180E1();
        this.compoundKeyHash = this.rGroupIndex ^ Integer.rotateLeft(Integer.rotateLeft(getCompoundKeyHash(), 3) ^ key, 3);
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        if (getInserting()) {
            slotReader.m12585c();
            this.writer.m12733k1(key, InterfaceC3048a.INSTANCE.m12453a());
            m12176D0(false, null);
            return;
        }
        if (slotReader.m12596n() == key && !slotReader.m12601s()) {
            slotReader.m12581U();
            m12176D0(false, null);
            return;
        }
        if (!slotReader.m12568H()) {
            int i14 = this.nodeIndex;
            int current = slotReader.getCurrent();
            m12230d1();
            this.changeListWriter.m175867Q(i14, slotReader.m12579S());
            C3049b.m12469P(this.invalidations, current, slotReader.getCurrent());
        }
        slotReader.m12585c();
        this.inserting = true;
        this.providerCache = null;
        m12173C0();
        SlotWriter slotWriter = this.writer;
        slotWriter.m12676I();
        int currentGroup = slotWriter.getCurrentGroup();
        slotWriter.m12733k1(key, InterfaceC3048a.INSTANCE.m12453a());
        this.insertAnchor = slotWriter.m12668E(currentGroup);
        m12176D0(false, null);
    }

    /* renamed from: u0 */
    public final void m12272u0() {
        this.invalidateStack.m167386a();
        this.invalidations.clear();
        this.changes.m175825a();
        this.providerUpdates = null;
    }

    /* renamed from: u1 */
    public final void m12273u1() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.m12613E();
        m12261q1(100);
        this.parentContext.mo12307r();
        this.parentProvider = this.parentContext.mo12296g();
        this.providersInvalidStack.m167486j(C3049b.m12488p(this.providersInvalid));
        this.providersInvalid = mo12268t(this.parentProvider);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.getCollectingParameterInformation();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = this.parentContext.getCollectingSourceInformation();
        }
        Set<InterfaceC86423a> set = (Set) C53490s.m167611b(this.parentProvider, C86426d.m271211a());
        if (set != null) {
            set.add(this.slotTable);
            this.parentContext.mo12304o(set);
        }
        m12261q1(this.parentContext.getCompoundHashKey());
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: v */
    public boolean mo12274v(boolean value) {
        Object objM12210T0 = m12210T0();
        if ((objM12210T0 instanceof Boolean) && value == ((Boolean) objM12210T0).booleanValue()) {
            return false;
        }
        m12171B1(Boolean.valueOf(value));
        return true;
    }

    /* renamed from: v0 */
    public final void m12275v0() {
        C53446h3 c53446h3 = C53446h3.f214163a;
        Object objM167443a = c53446h3.m167443a("Compose:Composer.dispose");
        try {
            this.parentContext.mo12308s(this);
            m12272u0();
            mo12178E().clear();
            this.isDisposed = true;
            Unit unit = Unit.f159932a;
            c53446h3.m167444b(objM167443a);
        } catch (Throwable th4) {
            C53446h3.f214163a.m167444b(objM167443a);
            throw th4;
        }
    }

    /* renamed from: v1 */
    public final boolean m12276v1(@NotNull C3054g scope, Object instance) {
        C53417c anchor = scope.getAnchor();
        if (anchor == null) {
            return false;
        }
        int iM167376d = anchor.m167376d(this.reader.getTable());
        if (!this.isComposing || iM167376d < this.reader.getCurrent()) {
            return false;
        }
        C3049b.m12460G(this.invalidations, iM167376d, scope, instance);
        return true;
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: w */
    public boolean mo12277w(float value) {
        Object objM12210T0 = m12210T0();
        if ((objM12210T0 instanceof Float) && value == ((Number) objM12210T0).floatValue()) {
            return false;
        }
        m12171B1(Float.valueOf(value));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12278w0(p500p0.C59142f<androidx.compose.runtime.C3054g, java.lang.Object> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl.m12278w0(p0.f, kotlin.jvm.functions.Function2):void");
    }

    @PublishedApi
    /* renamed from: w1 */
    public final void m12279w1(Object value) {
        if (value instanceof InterfaceC53425d2) {
            if (getInserting()) {
                this.changeListWriter.m175865O((InterfaceC53425d2) value);
            }
            this.abandonSet.add(value);
            value = new C53430e2((InterfaceC53425d2) value, m12238h1());
        }
        m12171B1(value);
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: x */
    public void mo12280x() {
        this.reusing = this.reusingGroup >= 0;
    }

    /* renamed from: x0 */
    public final void m12281x0(int group, int nearestCommonRoot) {
        if (group <= 0 || group == nearestCommonRoot) {
            return;
        }
        m12281x0(this.reader.m12576P(group), nearestCommonRoot);
        if (this.reader.m12570J(group)) {
            this.changeListWriter.m175902w(m12214V0(this.reader, group));
        }
    }

    /* renamed from: x1 */
    public final void m12282x1(int group, int count) {
        if (m12174C1(group) != count) {
            if (group < 0) {
                C1744c0 c1744c0 = this.nodeCountVirtualOverrides;
                if (c1744c0 == null) {
                    c1744c0 = new C1744c0(0, 1, null);
                    this.nodeCountVirtualOverrides = c1744c0;
                }
                c1744c0.m6014q(group, count);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int[] iArr2 = new int[this.reader.getGroupsSize()];
                ArraysKt___ArraysJvmKt.m123166x(iArr2, -1, 0, 0, 6, null);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[group] = count;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: y */
    public boolean mo12283y(int value) {
        Object objM12210T0 = m12210T0();
        if ((objM12210T0 instanceof Integer) && value == ((Number) objM12210T0).intValue()) {
            return false;
        }
        m12171B1(Integer.valueOf(value));
        return true;
    }

    /* renamed from: y0 */
    public final void m12284y0(boolean isNode) {
        int iHashCode;
        List<C53483q0> list;
        List<C53483q0> list2;
        int iHashCode2;
        int iM167483g = this.parentStateStack.m167483g() - 1;
        if (getInserting()) {
            int parent = this.writer.getParent();
            int iM12732k0 = this.writer.m12732k0(parent);
            Object objM12734l0 = this.writer.m12734l0(parent);
            Object objM12728i0 = this.writer.m12728i0(parent);
            if (objM12734l0 != null) {
                iHashCode2 = Integer.hashCode(objM12734l0 instanceof Enum ? ((Enum) objM12734l0).ordinal() : objM12734l0.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else if (objM12728i0 == null || iM12732k0 != 207 || Intrinsics.m123810e(objM12728i0, InterfaceC3048a.INSTANCE.m12453a())) {
                iHashCode2 = Integer.rotateRight(iM167483g ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(iM12732k0);
            } else {
                this.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(iM167483g ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(objM12728i0.hashCode()), 3);
            }
            this.compoundKeyHash = Integer.rotateRight(iHashCode2, 3);
        } else {
            int parent2 = this.reader.getParent();
            int iM12563C = this.reader.m12563C(parent2);
            Object objM12564D = this.reader.m12564D(parent2);
            Object objM12608z = this.reader.m12608z(parent2);
            if (objM12564D != null) {
                iHashCode = Integer.hashCode(objM12564D instanceof Enum ? ((Enum) objM12564D).ordinal() : objM12564D.hashCode()) ^ Integer.rotateRight(getCompoundKeyHash(), 3);
            } else if (objM12608z == null || iM12563C != 207 || Intrinsics.m123810e(objM12608z, InterfaceC3048a.INSTANCE.m12453a())) {
                iHashCode = Integer.rotateRight(iM167483g ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(iM12563C);
            } else {
                this.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(iM167483g ^ getCompoundKeyHash(), 3) ^ Integer.hashCode(objM12608z.hashCode()), 3);
            }
            this.compoundKeyHash = Integer.rotateRight(iHashCode, 3);
        }
        int i14 = this.groupNodeCount;
        C53468m1 c53468m1 = this.pending;
        if (c53468m1 != null && c53468m1.m167492b().size() > 0) {
            List<C53483q0> listM167492b = c53468m1.m167492b();
            List<C53483q0> listM167496f = c53468m1.m167496f();
            Set setM265697e = C84436b.m265697e(listM167496f);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listM167496f.size();
            int size2 = listM167492b.size();
            int i15 = 0;
            int i16 = 0;
            int iM167505o = 0;
            while (i15 < size2) {
                C53483q0 c53483q0 = listM167492b.get(i15);
                if (setM265697e.contains(c53483q0)) {
                    list = listM167492b;
                    if (!linkedHashSet.contains(c53483q0)) {
                        if (i16 < size) {
                            C53483q0 c53483q02 = listM167496f.get(i16);
                            if (c53483q02 != c53483q0) {
                                int iM167497g = c53468m1.m167497g(c53483q02);
                                linkedHashSet.add(c53483q02);
                                if (iM167497g != iM167505o) {
                                    int iM167505o2 = c53468m1.m167505o(c53483q02);
                                    list2 = listM167496f;
                                    this.changeListWriter.m175903x(c53468m1.getStartIndex() + iM167497g, iM167505o + c53468m1.getStartIndex(), iM167505o2);
                                    c53468m1.m167500j(iM167497g, iM167505o, iM167505o2);
                                } else {
                                    list2 = listM167496f;
                                }
                            } else {
                                list2 = listM167496f;
                                i15++;
                            }
                            i16++;
                            iM167505o += c53468m1.m167505o(c53483q02);
                            listM167492b = list;
                            listM167496f = list2;
                        }
                    }
                    listM167492b = list;
                } else {
                    this.changeListWriter.m175867Q(c53468m1.m167497g(c53483q0) + c53468m1.getStartIndex(), c53483q0.getNodes());
                    c53468m1.m167504n(c53483q0.getLocation(), 0);
                    this.changeListWriter.m175904y(c53483q0.getLocation());
                    this.reader.m12577Q(c53483q0.getLocation());
                    m12230d1();
                    this.reader.m12579S();
                    list = listM167492b;
                    C3049b.m12469P(this.invalidations, c53483q0.getLocation(), c53483q0.getLocation() + this.reader.m12565E(c53483q0.getLocation()));
                }
                i15++;
                listM167492b = list;
            }
            this.changeListWriter.m175888i();
            if (listM167492b.size() > 0) {
                this.changeListWriter.m175904y(this.reader.m12595m());
                this.reader.m12580T();
            }
        }
        int i17 = this.nodeIndex;
        while (!this.reader.m12568H()) {
            int current = this.reader.getCurrent();
            m12230d1();
            this.changeListWriter.m175867Q(i17, this.reader.m12579S());
            C3049b.m12469P(this.invalidations, current, this.reader.getCurrent());
        }
        boolean inserting = getInserting();
        if (inserting) {
            if (isNode) {
                this.insertFixups.m175908c();
                i14 = 1;
            }
            this.reader.m12588f();
            int parent3 = this.writer.getParent();
            this.writer.m12698T();
            if (!this.reader.m12602t()) {
                int iM12204Q0 = m12204Q0(parent3);
                this.writer.m12700U();
                this.writer.m12682L(true);
                m12232e1(this.insertAnchor);
                this.inserting = false;
                if (!this.slotTable.isEmpty()) {
                    m12282x1(iM12204Q0, 0);
                    m12285y1(iM12204Q0, i14);
                }
            }
        } else {
            if (isNode) {
                this.changeListWriter.m175853A();
            }
            int iM12605w = this.reader.m12605w();
            if (iM12605w > 0) {
                this.changeListWriter.m175874X(iM12605w);
            }
            this.changeListWriter.m175886g();
            int parent4 = this.reader.getParent();
            if (i14 != m12174C1(parent4)) {
                m12285y1(parent4, i14);
            }
            if (isNode) {
                i14 = 1;
            }
            this.reader.m12589g();
            this.changeListWriter.m175888i();
        }
        m12179E0(i14, inserting);
    }

    /* renamed from: y1 */
    public final void m12285y1(int group, int newCount) {
        int iM12174C1 = m12174C1(group);
        if (iM12174C1 != newCount) {
            int i14 = newCount - iM12174C1;
            int iM167387b = this.pendingStack.m167387b() - 1;
            while (group != -1) {
                int iM12174C12 = m12174C1(group) + i14;
                m12282x1(group, iM12174C12);
                int i15 = iM167387b;
                while (true) {
                    if (-1 < i15) {
                        C53468m1 c53468m1M167391f = this.pendingStack.m167391f(i15);
                        if (c53468m1M167391f != null && c53468m1M167391f.m167504n(group, iM12174C12)) {
                            iM167387b = i15 - 1;
                            break;
                        }
                        i15--;
                    } else {
                        break;
                    }
                }
                if (group < 0) {
                    group = this.reader.getParent();
                } else if (this.reader.m12570J(group)) {
                    return;
                } else {
                    group = this.reader.m12576P(group);
                }
            }
        }
    }

    @Override // androidx.compose.runtime.InterfaceC3048a
    /* renamed from: z */
    public boolean mo12286z(long value) {
        Object objM12210T0 = m12210T0();
        if ((objM12210T0 instanceof Long) && value == ((Number) objM12210T0).longValue()) {
            return false;
        }
        m12171B1(Long.valueOf(value));
        return true;
    }

    /* renamed from: z0 */
    public final void m12287z0() {
        m12284y0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, n0.n1] */
    /* renamed from: z1 */
    public final InterfaceC53472n1 m12288z1(InterfaceC53472n1 parentScope, InterfaceC53472n1 currentProviders) {
        InterfaceC61734f.a<AbstractC53474o<Object>, InterfaceC53456j3<Object>> aVarBuilder2 = parentScope.builder2();
        aVarBuilder2.putAll(currentProviders);
        ?? Build2 = aVarBuilder2.build2();
        m12264r1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, C3049b.m12458E());
        m12168A1(Build2);
        m12168A1(currentProviders);
        m12287z0();
        return Build2;
    }

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/runtime/ComposerImpl$a;", "Ln0/g2;", "Landroidx/compose/runtime/ComposerImpl$b;", "Landroidx/compose/runtime/ComposerImpl;", "ref", "<init>", "(Landroidx/compose/runtime/ComposerImpl$b;)V", "", "b", "()V", "e", PhoneLaunchActivity.TAG, "d", "Landroidx/compose/runtime/ComposerImpl$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/runtime/ComposerImpl$b;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.ComposerImpl$a */
    public static final class C3018a implements InterfaceC53440g2 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C3019b ref;

        public C3018a(@NotNull C3019b c3019b) {
            this.ref = c3019b;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C3019b getRef() {
            return this.ref;
        }

        @Override // kotlin.InterfaceC53425d2
        /* renamed from: e */
        public void mo6436e() {
            this.ref.m12310u();
        }

        @Override // kotlin.InterfaceC53425d2
        /* renamed from: f */
        public void mo6437f() {
            this.ref.m12310u();
        }

        @Override // kotlin.InterfaceC53425d2
        /* renamed from: b */
        public void mo6433b() {
        }
    }
}

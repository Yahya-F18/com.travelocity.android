package fh0;

import android.util.Log;
import bf0.InterfaceC6448a;
import bh0.C6534g;
import cf0.DatadogContext;
import cf0.UserInfo;
import com.datadog.android.rum.internal.anr.ANRException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dh0.RumContext;
import dh0.Time;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import fh0.C27269i;
import hf0.InterfaceC32015a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import jh0.C36630e;
import jh0.InterfaceC36626a;
import jh0.InterfaceC36629d;
import jh0.InterfaceC36633h;
import jh0.ViewInitializationMetricsState;
import kf0.ThreadDump;
import kh0.C40471c;
import kh0.InternalInteractionContext;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import lh0.C43982b;
import lh0.InternalResourceContext;
import mf0.EnumC52158b;
import mf0.EnumC52160d;
import mh0.InterfaceC52252a;
import nh0.AbstractC55134h;
import nh0.InterfaceC55128b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import qg0.C62323d;
import rh0.C65438c;
import rh0.C65439d;
import rh0.C65441f;
import sf0.InterfaceC68649b;
import sh0.InterfaceC68723l;
import sh0.InterfaceC68724m;
import sh0.VitalInfo;
import uh0.InterfaceC75626a;
import vh0.ActionEvent;
import vh0.ErrorEvent;
import vh0.LongTaskEvent;
import vh0.ViewEvent;
import zg0.C87222a;
import zg0.EnumC87224c;
import zg0.EnumC87228g;

/* compiled from: RumViewScope.kt */
@Metadata(m122959d1 = {"\u0000®\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000 Ô\u00012\u00020\u0001:\u0002£\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J%\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b.\u0010/J%\u00100\u001a\u00020-2\u0006\u0010*\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0002¢\u0006\u0004\b0\u0010/J%\u00102\u001a\u00020-2\u0006\u0010*\u001a\u0002012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b2\u00103J%\u00105\u001a\u00020-2\u0006\u0010*\u001a\u0002042\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b5\u00106J%\u00108\u001a\u00020-2\u0006\u0010*\u001a\u0002072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b8\u00109J%\u0010;\u001a\u00020-2\u0006\u0010*\u001a\u00020:2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b;\u0010<J%\u0010>\u001a\u00020-2\u0006\u0010*\u001a\u00020=2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b>\u0010?J%\u0010A\u001a\u00020-2\u0006\u0010*\u001a\u00020@2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020-2\u0006\u0010*\u001a\u00020CH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020-2\u0006\u0010*\u001a\u00020FH\u0003¢\u0006\u0004\bG\u0010HJ%\u0010J\u001a\u00020-2\u0006\u0010*\u001a\u00020I2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\u00020-2\u0006\u0010*\u001a\u00020L2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bM\u0010NJ%\u0010P\u001a\u00020-2\u0006\u0010*\u001a\u00020O2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bP\u0010QJ%\u0010R\u001a\u00020-2\u0006\u0010*\u001a\u00020O2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bR\u0010QJ\u0019\u0010T\u001a\u00020-2\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bT\u0010UJ%\u0010V\u001a\u00020-2\u0006\u0010*\u001a\u00020O2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bV\u0010QJ%\u0010X\u001a\u00020-2\u0006\u0010*\u001a\u00020W2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\bX\u0010YJ%\u0010[\u001a\u00020-2\u0006\u0010*\u001a\u00020Z2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b[\u0010\\J%\u0010^\u001a\u00020-2\u0006\u0010*\u001a\u00020]2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\b^\u0010_J%\u0010a\u001a\u00020-2\u0006\u0010*\u001a\u00020`2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020-2\u0006\u0010*\u001a\u00020cH\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020-2\u0006\u0010*\u001a\u00020fH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020-2\u0006\u0010*\u001a\u00020iH\u0002¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020-2\u0006\u0010*\u001a\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ5\u0010q\u001a\u00020-2\u0006\u0010*\u001a\u00020O2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+2\u000e\b\u0002\u0010p\u001a\b\u0012\u0004\u0012\u00020-0oH\u0003¢\u0006\u0004\bq\u0010rJ/\u0010u\u001a\u00020-2\u0006\u0010*\u001a\u00020O2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+2\b\b\u0002\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bu\u0010vJ\u001f\u0010w\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010*\u001a\u00020OH\u0002¢\u0006\u0004\bw\u0010xJ%\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020-2\u0006\u0010*\u001a\u00020OH\u0002¢\u0006\u0004\b{\u0010|J\u001c\u0010\u007f\u001a\u0004\u0018\u00010\u001b2\b\u0010~\u001a\u0004\u0018\u00010}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0015\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J8\u0010\u0086\u0001\u001a\u0011\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0085\u00012\u0015\u0010\u0084\u0001\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J)\u0010\u0089\u0001\u001a\u00020-2\u0007\u0010*\u001a\u00030\u0088\u00012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J)\u0010\u008c\u0001\u001a\u00020-2\u0007\u0010*\u001a\u00030\u008b\u00012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0003¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J)\u0010\u008f\u0001\u001a\u00020-2\u0007\u0010*\u001a\u00030\u008e\u00012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J)\u0010\u0092\u0001\u001a\u00020-2\u0007\u0010*\u001a\u00030\u0091\u00012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0012\u0010\u0094\u0001\u001a\u00020-H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0012\u0010\u0096\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\"\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001*\u00030\u0098\u00012\u0006\u0010*\u001a\u00020=H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J*\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010*\u001a\u00020O2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0017¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0013\u0010\u009f\u0001\u001a\u00030\u009e\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0012\u0010¡\u0001\u001a\u00020\u001bH\u0016¢\u0006\u0006\b¡\u0001\u0010\u0097\u0001R\u0016\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010¥\u0001R\u001e\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001e\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001e\u0010\u0014\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\u001e\u0010\u0015\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010°\u0001\u001a\u0006\b´\u0001\u0010²\u0001R\u001e\u0010\u0016\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010°\u0001\u001a\u0006\b¶\u0001\u0010²\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001e\u0010\u001a\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010\u0094\u0001R\u001d\u0010\u001e\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b¾\u0001\u0010.\u001a\u0006\b¿\u0001\u0010À\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010Á\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010Â\u0001R\u0017\u0010$\u001a\u0004\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010Ã\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010Ä\u0001R\u001f\u0010É\u0001\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R.\u0010Í\u0001\u001a\u0011\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÅ\u0001\u0010Ì\u0001R'\u0010Î\u0001\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010Ë\u0001R&\u0010Ï\u0001\u001a\u0011\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010Ë\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Æ\u0001R2\u0010Ö\u0001\u001a\u00020\f2\u0007\u0010Ò\u0001\u001a\u00020\f8\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Æ\u0001\u001a\u0006\bÐ\u0001\u0010È\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R\u001e\u0010Ù\u0001\u001a\t\u0012\u0004\u0012\u00020\f0×\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010Ø\u0001R\u0016\u0010Û\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010MR(\u0010à\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b[\u0010M\u001a\u0006\bÜ\u0001\u0010Ý\u0001\"\u0006\bÞ\u0001\u0010ß\u0001R+\u0010å\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bA\u0010á\u0001\u001a\u0006\bÓ\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R\u0016\u0010æ\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010MR\u001f\u0010ç\u0001\u001a\u00030Ú\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010M\u001a\u0006\bÊ\u0001\u0010Ý\u0001R*\u0010ë\u0001\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010¢\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0005\bê\u0001\u0010UR,\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010Ë\u0001\u001a\u0006\bì\u0001\u0010Ì\u0001R\u0018\u0010î\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010MR\u0019\u0010ï\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010MR\u0018\u0010ñ\u0001\u001a\u00030ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010aR\u0018\u0010ò\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010MR\u0018\u0010ó\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010MR\u0018\u0010ô\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010MR\u0018\u0010õ\u0001\u001a\u00030Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010MR(\u0010ø\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bd\u0010M\u001a\u0006\bö\u0001\u0010Ý\u0001\"\u0006\b÷\u0001\u0010ß\u0001R(\u0010û\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bX\u0010M\u001a\u0006\bù\u0001\u0010Ý\u0001\"\u0006\bú\u0001\u0010ß\u0001R(\u0010þ\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bG\u0010M\u001a\u0006\bü\u0001\u0010Ý\u0001\"\u0006\bý\u0001\u0010ß\u0001R(\u0010\u0081\u0002\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b8\u0010M\u001a\u0006\bÿ\u0001\u0010Ý\u0001\"\u0006\b\u0080\u0002\u0010ß\u0001R(\u0010\u0084\u0002\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b;\u0010M\u001a\u0006\b\u0082\u0002\u0010Ý\u0001\"\u0006\b\u0083\u0002\u0010ß\u0001R(\u0010\u0087\u0002\u001a\u00030Ú\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b2\u0010M\u001a\u0006\b\u0085\u0002\u0010Ý\u0001\"\u0006\b\u0086\u0002\u0010ß\u0001R,\u0010\u0089\u0002\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030Ú\u00010\u0085\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bJ\u0010Ë\u0001\u001a\u0006\b\u0088\u0002\u0010Ì\u0001R-\u0010\u008b\u0002\u001a\u0011\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0085\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b5\u0010Ë\u0001\u001a\u0006\b\u008a\u0002\u0010Ì\u0001R(\u0010\u008f\u0002\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bD\u0010\u0094\u0001\u001a\u0006\b\u008c\u0002\u0010\u0097\u0001\"\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001c\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u0090\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0091\u0002R)\u0010\u0099\u0002\u001a\u00030\u0093\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\by\u0010\u0094\u0002\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R\u001a\u0010\u009b\u0002\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u009a\u0002R)\u0010\u009e\u0002\u001a\u00030\u0093\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b{\u0010\u0094\u0002\u001a\u0006\b\u009c\u0002\u0010\u0096\u0002\"\u0006\b\u009d\u0002\u0010\u0098\u0002R\u001b\u0010\u009f\u0002\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u009a\u0002R)\u0010¢\u0002\u001a\u00030\u0093\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bu\u0010\u0094\u0002\u001a\u0006\b \u0002\u0010\u0096\u0002\"\u0006\b¡\u0002\u0010\u0098\u0002R%\u0010¥\u0002\u001a\u0010\u0012\u0005\u0012\u00030£\u0002\u0012\u0004\u0012\u00020}0\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0002\u0010Ë\u0001¨\u0006¦\u0002"}, m122960d2 = {"Lfh0/m;", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "Ljh0/d;", "sessionEndedMetricDispatcher", "Lfh0/h;", Element.JSON_PROPERTY_KEY, "Ldh0/d;", "eventTime", "", "", "", "initialAttributes", "Lfh0/j;", "viewChangedListener", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lsh0/m;", "cpuVitalMonitor", "memoryVitalMonitor", "frameRateVitalMonitor", "Lbh0/g;", "featuresContextResolver", "Lfh0/n;", "type", "", "trackFrustrations", "", "sampleRate", "Lkh0/c;", "interactionToNextViewMetricResolver", "Llh0/b;", "networkSettledMetricResolver", "Lmh0/a;", "slowFramesListener", "Ljh0/h;", "viewEndedMetricDispatcher", "<init>", "(Lfh0/g;Lhf0/a;Ljh0/d;Lfh0/h;Ldh0/d;Ljava/util/Map;Lfh0/j;Lsf0/b;Lsh0/m;Lsh0/m;Lsh0/m;Lbh0/g;Lfh0/n;ZFLkh0/c;Llh0/b;Lmh0/a;Ljh0/h;)V", "Lfh0/e$i;", "event", "Lff0/a;", "writer", "", "F", "(Lfh0/e$i;Lff0/a;)V", "i0", "Lfh0/e$y;", "R", "(Lfh0/e$y;Lff0/a;)V", "Lfh0/e$e0;", "T", "(Lfh0/e$e0;Lff0/a;)V", "Lfh0/e$w;", "P", "(Lfh0/e$w;Lff0/a;)V", "Lfh0/e$x;", "Q", "(Lfh0/e$x;Lff0/a;)V", "Lfh0/e$d;", "B", "(Lfh0/e$d;Lff0/a;)V", "Lfh0/e$c;", "A", "(Lfh0/e$c;Lff0/a;)V", "Lfh0/e$g0;", "U", "(Lfh0/e$g0;)V", "Lfh0/e$u;", "O", "(Lfh0/e$u;)V", "Lfh0/e$d0;", "S", "(Lfh0/e$d0;Lff0/a;)V", "Lfh0/e$m;", "J", "(Lfh0/e$m;Lff0/a;)V", "Lfh0/e;", "p", "(Lfh0/e;Lff0/a;)V", "o", "scope", "g0", "(Lfh0/g;)V", "q", "Lfh0/e$r;", "N", "(Lfh0/e$r;Lff0/a;)V", "Lfh0/e$b;", "z", "(Lfh0/e$b;Lff0/a;)V", "Lfh0/e$o;", "L", "(Lfh0/e$o;Lff0/a;)V", "Lfh0/e$l;", "I", "(Lfh0/e$l;Lff0/a;)V", "Lfh0/e$q;", "M", "(Lfh0/e$q;)V", "Lfh0/e$a;", "y", "(Lfh0/e$a;)V", "Lfh0/e$k;", "H", "(Lfh0/e$k;)V", "Lfh0/e$n;", "K", "(Lfh0/e$n;)V", "Lkotlin/Function0;", "sideEffect", "d0", "(Lfh0/e;Lff0/a;Lkotlin/jvm/functions/Function0;)V", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "a0", "(Lfh0/e;Lff0/a;Lff0/c;)V", "h0", "(Lhf0/a;Lfh0/e;)V", "W", "(Lhf0/a;)Ljava/util/Map;", "Y", "(Lfh0/e;)V", "Lsh0/k;", "refreshRateInfo", "X", "(Lsh0/k;)Ljava/lang/Boolean;", "Lvh0/e$m;", "V", "()Lvh0/e$m;", C20314k.a.f69536h, "", "n", "(Ljava/util/Map;)Ljava/util/Map;", "Lfh0/e$j;", "G", "(Lfh0/e$j;Lff0/a;)V", "Lfh0/e$g;", "E", "(Lfh0/e$g;Lff0/a;)V", "Lfh0/e$e;", "C", "(Lfh0/e$e;Lff0/a;)V", "Lfh0/e$f;", "D", "(Lfh0/e$f;Lff0/a;)V", "Z", "()V", "x", "()Z", "Lvh0/b$e$a;", "Lvh0/b$e;", "f0", "(Lvh0/b$e$a;Lfh0/e$d;)Lvh0/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/e;Lff0/a;)Lfh0/g;", "Ldh0/b;", "d", "()Ldh0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfh0/g;", "b", "Lhf0/a;", "Ljh0/d;", "Lfh0/h;", "t", "()Lfh0/h;", "e", "Lfh0/j;", PhoneLaunchActivity.TAG, "Lsf0/b;", "getFirstPartyHostHeaderTypeResolver$dd_sdk_android_rum_release", "()Lsf0/b;", "g", "Lsh0/m;", "getCpuVitalMonitor$dd_sdk_android_rum_release", "()Lsh0/m;", "h", "getMemoryVitalMonitor$dd_sdk_android_rum_release", "i", "getFrameRateVitalMonitor$dd_sdk_android_rum_release", "j", "Lbh0/g;", "k", "Lfh0/n;", "getType$dd_sdk_android_rum_release", "()Lfh0/n;", "l", "m", "u", "()F", "Lkh0/c;", "Llh0/b;", "Lmh0/a;", "Ljh0/h;", "r", "Ljava/lang/String;", "getUrl$dd_sdk_android_rum_release", "()Ljava/lang/String;", "url", "s", "Ljava/util/Map;", "()Ljava/util/Map;", "eventAttributes", "globalAttributes", "internalAttributes", Defaults.ABLY_VERSION_PARAM, "sessionId", "value", "w", "c0", "(Ljava/lang/String;)V", "viewId", "", "Ljava/util/Set;", "oldViewIds", "", "startedNanos", "getStoppedNanos$dd_sdk_android_rum_release", "()J", "setStoppedNanos$dd_sdk_android_rum_release", "(J)V", "stoppedNanos", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setViewLoadingTime$dd_sdk_android_rum_release", "(Ljava/lang/Long;)V", "viewLoadingTime", "serverTimeOffsetInMs", "eventTimestamp", "getActiveActionScope$dd_sdk_android_rum_release", "()Lfh0/g;", "setActiveActionScope$dd_sdk_android_rum_release", "activeActionScope", "getActiveResourceScopes$dd_sdk_android_rum_release", "activeResourceScopes", "resourceCount", "actionCount", "", "frustrationCount", "errorCount", "crashCount", "longTaskCount", "frozenFrameCount", "getPendingResourceCount$dd_sdk_android_rum_release", "setPendingResourceCount$dd_sdk_android_rum_release", "pendingResourceCount", "getPendingActionCount$dd_sdk_android_rum_release", "setPendingActionCount$dd_sdk_android_rum_release", "pendingActionCount", "getPendingErrorCount$dd_sdk_android_rum_release", "setPendingErrorCount$dd_sdk_android_rum_release", "pendingErrorCount", "getPendingLongTaskCount$dd_sdk_android_rum_release", "setPendingLongTaskCount$dd_sdk_android_rum_release", "pendingLongTaskCount", "getPendingFrozenFrameCount$dd_sdk_android_rum_release", "setPendingFrozenFrameCount$dd_sdk_android_rum_release", "pendingFrozenFrameCount", "getVersion$dd_sdk_android_rum_release", "setVersion$dd_sdk_android_rum_release", "version", "getCustomTimings$dd_sdk_android_rum_release", "customTimings", "getFeatureFlags$dd_sdk_android_rum_release", "featureFlags", "getStopped$dd_sdk_android_rum_release", "setStopped$dd_sdk_android_rum_release", "(Z)V", "stopped", "", "Ljava/lang/Double;", "cpuTicks", "Lsh0/l;", "Lsh0/l;", "getCpuVitalListener$dd_sdk_android_rum_release", "()Lsh0/l;", "setCpuVitalListener$dd_sdk_android_rum_release", "(Lsh0/l;)V", "cpuVitalListener", "Lsh0/k;", "lastMemoryInfo", "getMemoryVitalListener$dd_sdk_android_rum_release", "setMemoryVitalListener$dd_sdk_android_rum_release", "memoryVitalListener", "lastFrameRateInfo", "getFrameRateVitalListener$dd_sdk_android_rum_release", "setFrameRateVitalListener$dd_sdk_android_rum_release", "frameRateVitalListener", "Lzg0/g;", "b0", "performanceMetrics", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh0.m */
/* loaded from: classes17.dex */
public class C27273m implements InterfaceC27267g {

    /* renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d0 */
    public static final long f100129d0 = TimeUnit.SECONDS.toNanos(1);

    /* renamed from: e0 */
    public static final long f100130e0 = TimeUnit.MILLISECONDS.toNanos(700);

    /* renamed from: A, reason: from kotlin metadata */
    public Long viewLoadingTime;

    /* renamed from: B, reason: from kotlin metadata */
    public final long serverTimeOffsetInMs;

    /* renamed from: C, reason: from kotlin metadata */
    public final long eventTimestamp;

    /* renamed from: D, reason: from kotlin metadata */
    public InterfaceC27267g activeActionScope;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, InterfaceC27267g> activeResourceScopes;

    /* renamed from: F, reason: from kotlin metadata */
    public long resourceCount;

    /* renamed from: G, reason: from kotlin metadata */
    public long actionCount;

    /* renamed from: H, reason: from kotlin metadata */
    public int frustrationCount;

    /* renamed from: I, reason: from kotlin metadata */
    public long errorCount;

    /* renamed from: J, reason: from kotlin metadata */
    public long crashCount;

    /* renamed from: K, reason: from kotlin metadata */
    public long longTaskCount;

    /* renamed from: L, reason: from kotlin metadata */
    public long frozenFrameCount;

    /* renamed from: M, reason: from kotlin metadata */
    public long pendingResourceCount;

    /* renamed from: N, reason: from kotlin metadata */
    public long pendingActionCount;

    /* renamed from: O, reason: from kotlin metadata */
    public long pendingErrorCount;

    /* renamed from: P, reason: from kotlin metadata */
    public long pendingLongTaskCount;

    /* renamed from: Q, reason: from kotlin metadata */
    public long pendingFrozenFrameCount;

    /* renamed from: R, reason: from kotlin metadata */
    public long version;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Long> customTimings;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> featureFlags;

    /* renamed from: U, reason: from kotlin metadata */
    public boolean stopped;

    /* renamed from: V, reason: from kotlin metadata */
    public Double cpuTicks;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public InterfaceC68723l cpuVitalListener;

    /* renamed from: X, reason: from kotlin metadata */
    public VitalInfo lastMemoryInfo;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public InterfaceC68723l memoryVitalListener;

    /* renamed from: Z, reason: from kotlin metadata */
    public VitalInfo lastFrameRateInfo;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27267g parentScope;

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public InterfaceC68723l frameRateVitalListener;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public final Map<EnumC87228g, VitalInfo> performanceMetrics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36629d sessionEndedMetricDispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RumScopeKey key;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC27270j viewChangedListener;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68649b firstPartyHostHeaderTypeResolver;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m cpuVitalMonitor;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m memoryVitalMonitor;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68724m frameRateVitalMonitor;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C6534g featuresContextResolver;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final EnumC27274n type;

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean trackFrustrations;

    /* renamed from: m, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C40471c interactionToNextViewMetricResolver;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C43982b networkSettledMetricResolver;

    /* renamed from: p, reason: from kotlin metadata */
    public final InterfaceC52252a slowFramesListener;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36633h viewEndedMetricDispatcher;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> eventAttributes;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public Map<String, ? extends Object> globalAttributes;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> internalAttributes;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String sessionId;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public String viewId;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Set<String> oldViewIds;

    /* renamed from: y, reason: from kotlin metadata */
    public final long startedNanos;

    /* renamed from: z, reason: from kotlin metadata */
    public long stoppedNanos;

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$a */
    public static final class a extends Lambda implements Function1<Map<String, Object>, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m81071a(@NotNull Map<String, Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.putAll(C27273m.this.getInitialContext().m64077p());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
            m81071a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0083\u0001\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u0004\u0018\u00010%*\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b(\u0010$J\u0017\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00106\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00107\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b7\u00104R\u0014\u00108\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b8\u00104R\u0014\u00109\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b9\u00104R\u0014\u0010;\u001a\u00020:8\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u0002028\u0000X\u0080T¢\u0006\u0006\n\u0004\b=\u00104¨\u0006>"}, m122960d2 = {"Lfh0/m$b;", "", "<init>", "()V", "Lfh0/g;", "parentScope", "Ljh0/d;", "sessionEndedMetricDispatcher", "Lhf0/a;", "sdkCore", "Lfh0/e$y;", "event", "Lfh0/j;", "viewChangedListener", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lsh0/m;", "cpuVitalMonitor", "memoryVitalMonitor", "frameRateVitalMonitor", "", "trackFrustrations", "", "sampleRate", "Lkh0/c;", "interactionToNextViewMetricResolver", "Luh0/a;", "networkSettledResourceIdentifier", "Lmh0/a;", "slowFramesListener", "Lfh0/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/g;Ljh0/d;Lhf0/a;Lfh0/e$y;Lfh0/j;Lsf0/b;Lsh0/m;Lsh0/m;Lsh0/m;ZFLkh0/c;Luh0/a;Lmh0/a;)Lfh0/m;", "Lsh0/k;", "Lvh0/e$y;", "g", "(Lsh0/k;)Lvh0/e$y;", "Lmf0/d;", "h", "(Lfh0/e$y;)Lmf0/d;", PhoneLaunchActivity.TAG, "", "value", "e", "(D)D", "", "ONE_SECOND_NS", "J", "d", "()J", "", "ACTION_DROPPED_WARNING", "Ljava/lang/String;", "ADDING_VIEW_LOADING_TIME_DEBUG_MESSAGE_FORMAT", "NEGATIVE_DURATION_WARNING_MESSAGE", "OVERWRITING_VIEW_LOADING_TIME_WARNING_MESSAGE_FORMAT", "RUM_CONTEXT_UPDATE_IGNORED_AT_ACTION_UPDATE_MESSAGE", "RUM_CONTEXT_UPDATE_IGNORED_AT_STOP_VIEW_MESSAGE", "", "SLOW_RENDERED_THRESHOLD_FPS", "I", "ZERO_DURATION_WARNING_MESSAGE", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: c */
        public final C27273m m81074c(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, @NotNull InterfaceC32015a sdkCore, @NotNull AbstractC27265e.StartView event, InterfaceC27270j viewChangedListener, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull InterfaceC68724m cpuVitalMonitor, @NotNull InterfaceC68724m memoryVitalMonitor, @NotNull InterfaceC68724m frameRateVitalMonitor, boolean trackFrustrations, float sampleRate, @NotNull C40471c interactionToNextViewMetricResolver, @NotNull InterfaceC75626a networkSettledResourceIdentifier, InterfaceC52252a slowFramesListener) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
            Intrinsics.checkNotNullParameter(cpuVitalMonitor, "cpuVitalMonitor");
            Intrinsics.checkNotNullParameter(memoryVitalMonitor, "memoryVitalMonitor");
            Intrinsics.checkNotNullParameter(frameRateVitalMonitor, "frameRateVitalMonitor");
            Intrinsics.checkNotNullParameter(interactionToNextViewMetricResolver, "interactionToNextViewMetricResolver");
            Intrinsics.checkNotNullParameter(networkSettledResourceIdentifier, "networkSettledResourceIdentifier");
            C43982b c43982b = new C43982b(networkSettledResourceIdentifier, sdkCore.getInternalLogger());
            EnumC27274n enumC27274n = EnumC27274n.FOREGROUND;
            return new C27273m(parentScope, sdkCore, sessionEndedMetricDispatcher, event.getKey(), event.getEventTime(), event.m80943b(), viewChangedListener, firstPartyHostHeaderTypeResolver, cpuVitalMonitor, memoryVitalMonitor, frameRateVitalMonitor, null, enumC27274n, trackFrustrations, sampleRate, interactionToNextViewMetricResolver, c43982b, slowFramesListener, new C36630e(enumC27274n, sdkCore.getInternalLogger(), m81079h(event), 0.0f, 8, null), 2048, null);
        }

        /* renamed from: d */
        public final long m81075d() {
            return C27273m.f100129d0;
        }

        /* renamed from: e */
        public final double m81076e(double value) {
            return value == MapConstants.DEFAULT_COORDINATE ? MapConstants.DEFAULT_COORDINATE : 1.0d / value;
        }

        /* renamed from: f */
        public final ViewEvent.FlutterBuildTime m81077f(VitalInfo vitalInfo) {
            double dM81076e = m81076e(vitalInfo.getMaxValue());
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return new ViewEvent.FlutterBuildTime(Double.valueOf(dM81076e * timeUnit.toNanos(1L)), Double.valueOf(m81076e(vitalInfo.getMinValue()) * timeUnit.toNanos(1L)), Double.valueOf(m81076e(vitalInfo.getMeanValue()) * timeUnit.toNanos(1L)), null, 8, null);
        }

        /* renamed from: g */
        public final ViewEvent.FlutterBuildTime m81078g(VitalInfo vitalInfo) {
            return new ViewEvent.FlutterBuildTime(Double.valueOf(vitalInfo.getMinValue()), Double.valueOf(vitalInfo.getMaxValue()), Double.valueOf(vitalInfo.getMeanValue()), null, 8, null);
        }

        /* renamed from: h */
        public final EnumC52160d m81079h(AbstractC27265e.StartView startView) {
            Object obj = startView.m80943b().get(EnumC52158b.VIEW_SCOPE_INSTRUMENTATION_TYPE.getString());
            if (obj instanceof EnumC52160d) {
                return (EnumC52160d) obj;
            }
            return null;
        }

        public Companion() {
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, m122960d2 = {"fh0/m$c", "Lsh0/l;", "Lsh0/k;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsh0/k;)V", "", "D", "initialTickCount", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$c */
    public static final class c implements InterfaceC68723l {

        /* renamed from: a, reason: from kotlin metadata */
        public double initialTickCount = Double.NaN;

        public c() {
        }

        @Override // sh0.InterfaceC68723l
        /* renamed from: a */
        public void mo81080a(@NotNull VitalInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            if (Double.isNaN(this.initialTickCount)) {
                this.initialTickCount = info.getMaxValue();
            } else {
                C27273m.this.cpuTicks = Double.valueOf(info.getMaxValue() - this.initialTickCount);
            }
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"fh0/m$d", "Lsh0/l;", "Lsh0/k;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsh0/k;)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$d */
    public static final class d implements InterfaceC68723l {
        public d() {
        }

        @Override // sh0.InterfaceC68723l
        /* renamed from: a */
        public void mo81080a(@NotNull VitalInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            C27273m.this.lastFrameRateInfo = info;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$e */
    public static final class e extends Lambda implements Function1<Map<String, Object>, Unit> {
        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m81081a(@NotNull Map<String, Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.remove(C27273m.this.getViewId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
            m81081a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"fh0/m$f", "Lsh0/l;", "Lsh0/k;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsh0/k;)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$f */
    public static final class f implements InterfaceC68723l {
        public f() {
        }

        @Override // sh0.InterfaceC68723l
        /* renamed from: a */
        public void mo81080a(@NotNull VitalInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            C27273m.this.lastMemoryInfo = info;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: fh0.m$g */
    public static final class g extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: e */
        public final /* synthetic */ RumContext f100192e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC27265e.AddError f100193f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, Object> f100194g;

        /* renamed from: h */
        public final /* synthetic */ String f100195h;

        /* renamed from: i */
        public final /* synthetic */ boolean f100196i;

        /* renamed from: j */
        public final /* synthetic */ String f100197j;

        /* renamed from: k */
        public final /* synthetic */ String f100198k;

        /* renamed from: l */
        public final /* synthetic */ Map<String, Object> f100199l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RumContext rumContext, AbstractC27265e.AddError addError, Map<String, Object> map, String str, boolean z14, String str2, String str3, Map<String, Object> map2) {
            super(1);
            this.f100192e = rumContext;
            this.f100193f = addError;
            this.f100194g = map;
            this.f100195h = str;
            this.f100196i = z14;
            this.f100197j = str2;
            this.f100198k = str3;
            this.f100199l = map2;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            String str;
            String syntheticsResultId;
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            UserInfo userInfo = datadogContext.getUserInfo();
            C6534g c6534g = C27273m.this.featuresContextResolver;
            String viewId = this.f100192e.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            boolean zM28453a = c6534g.m28453a(datadogContext, viewId);
            String syntheticsTestId = this.f100192e.getSyntheticsTestId();
            ErrorEvent.Synthetics synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = this.f100192e.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? null : new ErrorEvent.Synthetics(this.f100192e.getSyntheticsTestId(), this.f100192e.getSyntheticsResultId(), null, 4, null);
            ErrorEvent.y yVar = synthetics == null ? ErrorEvent.y.USER : ErrorEvent.y.SYNTHETICS;
            String appBuildId = datadogContext.getAppBuildId();
            long timestamp = C27273m.this.serverTimeOffsetInMs + this.f100193f.getEventTime().getTimestamp();
            ErrorEvent.Context context = new ErrorEvent.Context(this.f100194g);
            ErrorEvent.b0 b0VarM80859v = C27264d.m80859v(this.f100193f.getSource());
            String stacktrace = this.f100193f.getStacktrace();
            if (stacktrace != null) {
                str = stacktrace;
            } else {
                Throwable throwable = this.f100193f.getThrowable();
                if (throwable != null) {
                    stacktrace = C62323d.m194186a(throwable);
                    str = stacktrace;
                } else {
                    str = null;
                }
            }
            ErrorEvent.n0 n0VarM80860w = C27264d.m80860w(this.f100193f.getSourceType());
            ErrorEvent.e eVarM81054f0 = C27273m.this.m81054f0(ErrorEvent.e.INSTANCE, this.f100193f);
            List<ThreadDump> listM80894g = this.f100193f.m80894g();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM80894g, 10));
            for (ThreadDump threadDump : listM80894g) {
                arrayList.add(new ErrorEvent.Thread(threadDump.getName(), threadDump.getCrashed(), threadDump.getStack(), threadDump.getState()));
            }
            ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
            Long timeSinceAppStartNs = this.f100193f.getTimeSinceAppStartNs();
            ErrorEvent.Error error = new ErrorEvent.Error(null, this.f100195h, b0VarM80859v, str, null, Boolean.valueOf(this.f100196i), this.f100197j, this.f100198k, eVarM81054f0, null, null, n0VarM80860w, null, arrayList2, null, null, null, null, timeSinceAppStartNs != null ? Long.valueOf(TimeUnit.NANOSECONDS.toMillis(timeSinceAppStartNs.longValue())) : null, 251409, null);
            String actionId = this.f100192e.getActionId();
            ErrorEvent.Action action = actionId != null ? new ErrorEvent.Action(C41062e.m123518e(actionId)) : null;
            String viewId2 = this.f100192e.getViewId();
            String str2 = viewId2 == null ? "" : viewId2;
            String viewName = this.f100192e.getViewName();
            String viewUrl = this.f100192e.getViewUrl();
            return new ErrorEvent(timestamp, new ErrorEvent.Application(this.f100192e.getApplicationId()), datadogContext.getService(), datadogContext.getVersion(), null, appBuildId, new ErrorEvent.ErrorEventSession(this.f100192e.getSessionId(), yVar, Boolean.valueOf(zM28453a)), C27264d.m80834D(ErrorEvent.z.INSTANCE, datadogContext.getSource(), C27273m.this.sdkCore.getInternalLogger()), new ErrorEvent.ErrorEventView(str2, null, viewUrl == null ? "" : viewUrl, viewName, null, 18, null), C65438c.m204705a(userInfo) ? new ErrorEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null, null, C27264d.m80847j(datadogContext.getNetworkInfo()), null, synthetics, null, new ErrorEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null), new ErrorEvent.Device(C27264d.m80849l(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture()), new ErrorEvent.Dd(new ErrorEvent.DdSession(null, C27264d.m80850m(this.f100192e.getSessionStartReason()), 1, null), new ErrorEvent.Configuration(Float.valueOf(C27273m.this.getSampleRate()), null, 2, null), null, 4, null), new ErrorEvent.Context(this.f100199l), action, null, error, null, context, 5264400, null);
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$h */
    public static final class h extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100200d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RumContext rumContext) {
            super(1);
            this.f100200d = rumContext;
        }

        /* renamed from: a */
        public final void m81083a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100200d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171541u(viewId, new AbstractC55134h.Error(null, null, 3, null));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m81083a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$i */
    public static final class i extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100201d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(RumContext rumContext) {
            super(1);
            this.f100201d = rumContext;
        }

        /* renamed from: a */
        public final void m81084a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100201d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171540l(viewId, new AbstractC55134h.Error(null, null, 3, null));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m81084a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: fh0.m$j */
    public static final class j extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: e */
        public final /* synthetic */ RumContext f100203e;

        /* renamed from: f */
        public final /* synthetic */ long f100204f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC27265e.AddLongTask f100205g;

        /* renamed from: h */
        public final /* synthetic */ boolean f100206h;

        /* renamed from: i */
        public final /* synthetic */ Map<String, Object> f100207i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(RumContext rumContext, long j14, AbstractC27265e.AddLongTask addLongTask, boolean z14, Map<String, Object> map) {
            super(1);
            this.f100203e = rumContext;
            this.f100204f = j14;
            this.f100205g = addLongTask;
            this.f100206h = z14;
            this.f100207i = map;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            String syntheticsResultId;
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            UserInfo userInfo = datadogContext.getUserInfo();
            C6534g c6534g = C27273m.this.featuresContextResolver;
            String viewId = this.f100203e.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            boolean zM28453a = c6534g.m28453a(datadogContext, viewId);
            String syntheticsTestId = this.f100203e.getSyntheticsTestId();
            LongTaskEvent.Synthetics synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = this.f100203e.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? null : new LongTaskEvent.Synthetics(this.f100203e.getSyntheticsTestId(), this.f100203e.getSyntheticsResultId(), null, 4, null);
            LongTaskEvent.w wVar = synthetics == null ? LongTaskEvent.w.USER : LongTaskEvent.w.SYNTHETICS;
            long millis = this.f100204f - TimeUnit.NANOSECONDS.toMillis(this.f100205g.getDurationNs());
            LongTaskEvent.LongTask longTask = new LongTaskEvent.LongTask(null, null, null, this.f100205g.getDurationNs(), null, null, null, null, Boolean.valueOf(this.f100206h), null, 759, null);
            String actionId = this.f100203e.getActionId();
            LongTaskEvent.Action action = actionId != null ? new LongTaskEvent.Action(C41062e.m123518e(actionId)) : null;
            String viewId2 = this.f100203e.getViewId();
            String str = viewId2 == null ? "" : viewId2;
            String viewName = this.f100203e.getViewName();
            String viewUrl = this.f100203e.getViewUrl();
            return new LongTaskEvent(millis, new LongTaskEvent.Application(this.f100203e.getApplicationId()), datadogContext.getService(), datadogContext.getVersion(), null, null, new LongTaskEvent.LongTaskEventSession(this.f100203e.getSessionId(), wVar, Boolean.valueOf(zM28453a)), C27264d.m80835E(LongTaskEvent.x.INSTANCE, datadogContext.getSource(), C27273m.this.sdkCore.getInternalLogger()), new LongTaskEvent.LongTaskEventView(str, null, viewUrl == null ? "" : viewUrl, viewName, 2, null), C65438c.m204705a(userInfo) ? new LongTaskEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null, null, C27264d.m80851n(datadogContext.getNetworkInfo()), null, synthetics, null, new LongTaskEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null), new LongTaskEvent.Device(C27264d.m80852o(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture()), new LongTaskEvent.Dd(new LongTaskEvent.DdSession(null, C27264d.m80853p(this.f100203e.getSessionStartReason()), 1, null), new LongTaskEvent.Configuration(Float.valueOf(C27273m.this.getSampleRate()), null, 2, null), null, null, 12, null), new LongTaskEvent.Context(this.f100207i), action, null, longTask, 1070128, null);
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$k */
    public static final class k extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100208d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55134h f100209e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(RumContext rumContext, AbstractC55134h abstractC55134h) {
            super(1);
            this.f100208d = rumContext;
            this.f100209e = abstractC55134h;
        }

        /* renamed from: a */
        public final void m81086a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100208d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171541u(viewId, this.f100209e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m81086a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$l */
    public static final class l extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100210d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55134h f100211e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(RumContext rumContext, AbstractC55134h abstractC55134h) {
            super(1);
            this.f100210d = rumContext;
            this.f100211e = abstractC55134h;
        }

        /* renamed from: a */
        public final void m81087a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100210d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171540l(viewId, this.f100211e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m81087a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$m */
    public static final class m extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100212d;

        /* renamed from: e */
        public final /* synthetic */ C27273m f100213e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC27265e.ApplicationStarted f100214f;

        /* renamed from: g */
        public final /* synthetic */ Map<String, Object> f100215g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(RumContext rumContext, C27273m c27273m, AbstractC27265e.ApplicationStarted applicationStarted, Map<String, Object> map) {
            super(1);
            this.f100212d = rumContext;
            this.f100213e = c27273m;
            this.f100214f = applicationStarted;
            this.f100215g = map;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            String syntheticsResultId;
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            UserInfo userInfo = datadogContext.getUserInfo();
            String syntheticsTestId = this.f100212d.getSyntheticsTestId();
            ActionEvent.Synthetics synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = this.f100212d.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? null : new ActionEvent.Synthetics(this.f100212d.getSyntheticsTestId(), this.f100212d.getSyntheticsResultId(), null, 4, null);
            ActionEvent.f fVar = synthetics == null ? ActionEvent.f.USER : ActionEvent.f.SYNTHETICS;
            long eventTimestamp = this.f100213e.getEventTimestamp();
            ActionEvent.ActionEventAction actionEventAction = new ActionEvent.ActionEventAction(ActionEvent.d.APPLICATION_START, UUID.randomUUID().toString(), Long.valueOf(this.f100214f.getApplicationStartupNanos()), null, null, new ActionEvent.Error(0L), new ActionEvent.Crash(0L), new ActionEvent.LongTask(0L), new ActionEvent.Resource(0L), 24, null);
            String viewId = this.f100212d.getViewId();
            String str = viewId == null ? "" : viewId;
            String viewName = this.f100212d.getViewName();
            String viewUrl = this.f100212d.getViewUrl();
            ActionEvent.ActionEventView actionEventView = new ActionEvent.ActionEventView(str, null, viewUrl == null ? "" : viewUrl, viewName, null, 18, null);
            ActionEvent.Usr usr = C65438c.m204705a(userInfo) ? new ActionEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null;
            return new ActionEvent(eventTimestamp, new ActionEvent.Application(this.f100212d.getApplicationId()), datadogContext.getService(), datadogContext.getVersion(), null, null, new ActionEvent.ActionEventSession(this.f100212d.getSessionId(), fVar, Boolean.FALSE), C27264d.m80833C(ActionEvent.g.INSTANCE, datadogContext.getSource(), this.f100213e.sdkCore.getInternalLogger()), actionEventView, usr, null, C27264d.m80844g(datadogContext.getNetworkInfo()), null, synthetics, null, new ActionEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null), new ActionEvent.Device(C27264d.m80845h(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture()), new ActionEvent.Dd(new ActionEvent.DdSession(null, C27264d.m80846i(this.f100212d.getSessionStartReason()), 1, null), new ActionEvent.Configuration(Float.valueOf(this.f100213e.getSampleRate()), null, 2, null), null, null, 12, null), new ActionEvent.Context(this.f100215g), null, actionEventAction, 545840, null);
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$n */
    public static final class n extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100216d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55134h.Action f100217e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(RumContext rumContext, AbstractC55134h.Action action) {
            super(1);
            this.f100216d = rumContext;
            this.f100217e = action;
        }

        /* renamed from: a */
        public final void m81089a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100216d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171541u(viewId, this.f100217e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m81089a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$o */
    public static final class o extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100218d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55134h.Action f100219e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(RumContext rumContext, AbstractC55134h.Action action) {
            super(1);
            this.f100218d = rumContext;
            this.f100219e = action;
        }

        /* renamed from: a */
        public final void m81090a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100218d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171540l(viewId, this.f100219e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m81090a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$p */
    public static final class p extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC27265e.StartAction f100220d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(AbstractC27265e.StartAction startAction) {
            super(0);
            this.f100220d = startAction;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "RUM Action (%s on %s) was dropped, because another action is still active for the same view", Arrays.copyOf(new Object[]{this.f100220d.getType(), this.f100220d.getName()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$q */
    public static final class q extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC27265e.StopView f100222e;

        /* compiled from: RumViewScope.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "currentRumContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: fh0.m$q$a */
        public static final class a extends Lambda implements Function1<Map<String, Object>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C27273m f100223d;

            /* renamed from: e */
            public final /* synthetic */ RumContext f100224e;

            /* compiled from: RumViewScope.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
            /* renamed from: fh0.m$q$a$a, reason: collision with other inner class name */
            public static final class C89695a extends Lambda implements Function0<String> {

                /* renamed from: d */
                public static final C89695a f100225d = new C89695a();

                public C89695a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Trying to update global RUM context when StopView event arrived, but the context doesn't reference this view.";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C27273m c27273m, RumContext rumContext) {
                super(1);
                this.f100223d = c27273m;
                this.f100224e = rumContext;
            }

            /* renamed from: a */
            public final void m81091a(@NotNull Map<String, Object> currentRumContext) {
                Intrinsics.checkNotNullParameter(currentRumContext, "currentRumContext");
                if (Intrinsics.m123810e(currentRumContext.get("session_id"), this.f100223d.sessionId) && !Intrinsics.m123810e(currentRumContext.get("view_id"), this.f100223d.getViewId())) {
                    InterfaceC6448a.b.m28025a(this.f100223d.sdkCore.getInternalLogger(), InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.MAINTAINER, C89695a.f100225d, null, false, null, 56, null);
                } else {
                    currentRumContext.clear();
                    currentRumContext.putAll(this.f100224e.m64077p());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
                m81091a(map);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(AbstractC27265e.StopView stopView) {
            super(0);
            this.f100222e = stopView;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RumContext initialContext = C27273m.this.getInitialContext();
            C27273m.this.sdkCore.mo63819r("rum", new a(C27273m.this, initialContext.m64064b((32377 & 1) != 0 ? initialContext.applicationId : null, (32377 & 2) != 0 ? initialContext.sessionId : null, (32377 & 4) != 0 ? initialContext.isSessionActive : false, (32377 & 8) != 0 ? initialContext.viewId : null, (32377 & 16) != 0 ? initialContext.viewName : null, (32377 & 32) != 0 ? initialContext.viewUrl : null, (32377 & 64) != 0 ? initialContext.actionId : null, (32377 & 128) != 0 ? initialContext.sessionState : null, (32377 & 256) != 0 ? initialContext.sessionStartReason : null, (32377 & 512) != 0 ? initialContext.viewType : EnumC27274n.NONE, (32377 & 1024) != 0 ? initialContext.syntheticsTestId : null, (32377 & 2048) != 0 ? initialContext.syntheticsResultId : null, (32377 & 4096) != 0 ? initialContext.viewTimestamp : 0L, (32377 & Segment.SIZE) != 0 ? initialContext.viewTimestampOffset : 0L, (32377 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? initialContext.hasReplay : false)));
            C27273m.this.m81062r().putAll(this.f100222e.m80901b());
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$r */
    public static final class r extends Lambda implements Function0<String> {
        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The computed duration for the view: %s was 0. In order to keep the view we forced it to 1ns.", Arrays.copyOf(new Object[]{C27273m.this.getKey().getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$s */
    public static final class s extends Lambda implements Function0<String> {
        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The computed duration for the view: %s was negative. In order to keep the view we forced it to 1ns.", Arrays.copyOf(new Object[]{C27273m.this.getKey().getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: fh0.m$t */
    public static final class t extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: A */
        public final /* synthetic */ ViewEvent.FlutterBuildTime f100228A;

        /* renamed from: B */
        public final /* synthetic */ ViewEvent.FlutterBuildTime f100229B;

        /* renamed from: C */
        public final /* synthetic */ ViewEvent.Performance f100230C;

        /* renamed from: D */
        public final /* synthetic */ Map<String, Object> f100231D;

        /* renamed from: E */
        public final /* synthetic */ long f100232E;

        /* renamed from: d */
        public final /* synthetic */ RumContext f100233d;

        /* renamed from: e */
        public final /* synthetic */ C27273m f100234e;

        /* renamed from: f */
        public final /* synthetic */ Map<String, Object> f100235f;

        /* renamed from: g */
        public final /* synthetic */ long f100236g;

        /* renamed from: h */
        public final /* synthetic */ long f100237h;

        /* renamed from: i */
        public final /* synthetic */ long f100238i;

        /* renamed from: j */
        public final /* synthetic */ long f100239j;

        /* renamed from: k */
        public final /* synthetic */ long f100240k;

        /* renamed from: l */
        public final /* synthetic */ long f100241l;

        /* renamed from: m */
        public final /* synthetic */ boolean f100242m;

        /* renamed from: n */
        public final /* synthetic */ long f100243n;

        /* renamed from: o */
        public final /* synthetic */ Double f100244o;

        /* renamed from: p */
        public final /* synthetic */ VitalInfo f100245p;

        /* renamed from: q */
        public final /* synthetic */ VitalInfo f100246q;

        /* renamed from: r */
        public final /* synthetic */ int f100247r;

        /* renamed from: s */
        public final /* synthetic */ Ref.ObjectRef<Long> f100248s;

        /* renamed from: t */
        public final /* synthetic */ Long f100249t;

        /* renamed from: u */
        public final /* synthetic */ ViewEvent.CustomTimings f100250u;

        /* renamed from: v */
        public final /* synthetic */ boolean f100251v;

        /* renamed from: w */
        public final /* synthetic */ List<ViewEvent.SlowFrame> f100252w;

        /* renamed from: x */
        public final /* synthetic */ Double f100253x;

        /* renamed from: y */
        public final /* synthetic */ Double f100254y;

        /* renamed from: z */
        public final /* synthetic */ ViewEvent.FlutterBuildTime f100255z;

        /* compiled from: RumViewScope.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "currentRumContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
        /* renamed from: fh0.m$t$a */
        public static final class a extends Lambda implements Function1<Map<String, Object>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f100256d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z14) {
                super(1);
                this.f100256d = z14;
            }

            /* renamed from: a */
            public final void m81093a(@NotNull Map<String, Object> currentRumContext) {
                Intrinsics.checkNotNullParameter(currentRumContext, "currentRumContext");
                currentRumContext.put("view_has_replay", Boolean.valueOf(this.f100256d));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
                m81093a(map);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(RumContext rumContext, C27273m c27273m, Map<String, Object> map, long j14, long j15, long j16, long j17, long j18, long j19, boolean z14, long j24, Double d14, VitalInfo vitalInfo, VitalInfo vitalInfo2, int i14, Ref.ObjectRef<Long> objectRef, Long l14, ViewEvent.CustomTimings customTimings, boolean z15, List<ViewEvent.SlowFrame> list, Double d15, Double d16, ViewEvent.FlutterBuildTime flutterBuildTime, ViewEvent.FlutterBuildTime flutterBuildTime2, ViewEvent.FlutterBuildTime flutterBuildTime3, ViewEvent.Performance performance, Map<String, Object> map2, long j25) {
            super(1);
            this.f100233d = rumContext;
            this.f100234e = c27273m;
            this.f100235f = map;
            this.f100236g = j14;
            this.f100237h = j15;
            this.f100238i = j16;
            this.f100239j = j17;
            this.f100240k = j18;
            this.f100241l = j19;
            this.f100242m = z14;
            this.f100243n = j24;
            this.f100244o = d14;
            this.f100245p = vitalInfo;
            this.f100246q = vitalInfo2;
            this.f100247r = i14;
            this.f100248s = objectRef;
            this.f100249t = l14;
            this.f100250u = customTimings;
            this.f100251v = z15;
            this.f100252w = list;
            this.f100253x = d15;
            this.f100254y = d16;
            this.f100255z = flutterBuildTime;
            this.f100228A = flutterBuildTime2;
            this.f100229B = flutterBuildTime3;
            this.f100230C = performance;
            this.f100231D = map2;
            this.f100232E = j25;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            UserInfo userInfo;
            String str;
            boolean z14;
            Double dValueOf;
            Double d14;
            String syntheticsResultId;
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            String viewId = this.f100233d.getViewId();
            String str2 = viewId == null ? "" : viewId;
            UserInfo userInfo2 = datadogContext.getUserInfo();
            boolean zM28453a = this.f100234e.featuresContextResolver.m28453a(datadogContext, str2);
            this.f100234e.sdkCore.mo63819r("rum", new a(zM28453a));
            ViewEvent.ReplayStats replayStats = new ViewEvent.ReplayStats(Long.valueOf(this.f100234e.featuresContextResolver.m28454b(datadogContext, str2)), null, null, 6, null);
            String syntheticsTestId = this.f100233d.getSyntheticsTestId();
            ViewEvent.Synthetics synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = this.f100233d.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? null : new ViewEvent.Synthetics(this.f100233d.getSyntheticsTestId(), this.f100233d.getSyntheticsResultId(), null, 4, null);
            ViewEvent.z0 z0Var = synthetics == null ? ViewEvent.z0.USER : ViewEvent.z0.SYNTHETICS;
            long eventTimestamp = this.f100234e.getEventTimestamp();
            ViewEvent.Context context = new ViewEvent.Context(this.f100235f);
            String viewName = this.f100233d.getViewName();
            String viewUrl = this.f100233d.getViewUrl();
            String str3 = viewUrl != null ? viewUrl : "";
            ViewEvent.Action action = new ViewEvent.Action(this.f100236g);
            ViewEvent.Resource resource = new ViewEvent.Resource(this.f100237h);
            ViewEvent.Error error = new ViewEvent.Error(this.f100238i);
            ViewEvent.Crash crash = new ViewEvent.Crash(this.f100239j);
            ViewEvent.LongTask longTask = new ViewEvent.LongTask(this.f100240k);
            ViewEvent.FrozenFrame frozenFrame = new ViewEvent.FrozenFrame(this.f100241l);
            boolean z15 = !this.f100242m;
            if (this.f100243n < C27273m.INSTANCE.m81075d() || (d14 = this.f100244o) == null) {
                userInfo = userInfo2;
                str = str3;
                z14 = zM28453a;
                dValueOf = null;
            } else {
                userInfo = userInfo2;
                str = str3;
                z14 = zM28453a;
                dValueOf = Double.valueOf((d14.doubleValue() * r18.m81075d()) / this.f100243n);
            }
            VitalInfo vitalInfo = this.f100245p;
            Double dValueOf2 = vitalInfo != null ? Double.valueOf(vitalInfo.getMeanValue()) : null;
            VitalInfo vitalInfo2 = this.f100245p;
            Double dValueOf3 = vitalInfo2 != null ? Double.valueOf(vitalInfo2.getMaxValue()) : null;
            VitalInfo vitalInfo3 = this.f100246q;
            Double dValueOf4 = vitalInfo3 != null ? Double.valueOf(vitalInfo3.getMeanValue()) : null;
            VitalInfo vitalInfo4 = this.f100246q;
            ViewEvent viewEvent = new ViewEvent(eventTimestamp, new ViewEvent.Application(this.f100233d.getApplicationId()), datadogContext.getService(), datadogContext.getVersion(), null, null, new ViewEvent.ViewEventSession(this.f100233d.getSessionId(), z0Var, Boolean.valueOf(z14), Boolean.valueOf(this.f100233d.getIsSessionActive()), null, 16, null), C27264d.m80837G(ViewEvent.a1.INSTANCE, datadogContext.getSource(), this.f100234e.sdkCore.getInternalLogger()), new ViewEvent.ViewEventView(str2, null, str, viewName, this.f100234e.getViewLoadingTime(), this.f100249t, this.f100248s.f160328d, null, this.f100243n, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this.f100250u, Boolean.valueOf(z15), Boolean.valueOf(this.f100251v), action, error, crash, longTask, frozenFrame, this.f100252w, resource, new ViewEvent.Frustration(this.f100247r), null, dValueOf2, dValueOf3, this.f100244o, dValueOf, dValueOf4, vitalInfo4 != null ? Double.valueOf(vitalInfo4.getMinValue()) : null, this.f100253x, this.f100254y, this.f100255z, this.f100228A, this.f100229B, this.f100230C, 67108482, 32, null), C65438c.m204705a(userInfo) ? new ViewEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null, null, C27264d.m80863z(datadogContext.getNetworkInfo()), null, synthetics, null, new ViewEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null), new ViewEvent.Device(C27264d.m80831A(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture()), new ViewEvent.Dd(new ViewEvent.DdSession(null, C27264d.m80832B(this.f100233d.getSessionStartReason()), 1, null), new ViewEvent.Configuration(Float.valueOf(this.f100234e.getSampleRate()), null, null, 6, null), null, this.f100232E, null, replayStats, null, 84, null), new ViewEvent.Context(this.f100231D), null, context, null, 2642992, null);
            C27273m c27273m = this.f100234e;
            c27273m.sessionEndedMetricDispatcher.mo109451a(c27273m.sessionId, viewEvent);
            return viewEvent;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$u */
    public static final class u extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final u f100257d = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "", "currentRumContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$v */
    public static final class v extends Lambda implements Function1<Map<String, Object>, Unit> {

        /* renamed from: e */
        public final /* synthetic */ RumContext f100259e;

        /* compiled from: RumViewScope.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: fh0.m$v$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final a f100260d = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Trying to update active action in the global RUM context, but the context doesn't reference this view.";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(RumContext rumContext) {
            super(1);
            this.f100259e = rumContext;
        }

        /* renamed from: a */
        public final void m81094a(@NotNull Map<String, Object> currentRumContext) {
            Intrinsics.checkNotNullParameter(currentRumContext, "currentRumContext");
            if (Intrinsics.m123810e(currentRumContext.get("session_id"), C27273m.this.sessionId) && !Intrinsics.m123810e(currentRumContext.get("view_id"), C27273m.this.getViewId())) {
                InterfaceC6448a.b.m28025a(C27273m.this.sdkCore.getInternalLogger(), InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.MAINTAINER, a.f100260d, null, false, null, 56, null);
            } else {
                currentRumContext.clear();
                currentRumContext.putAll(this.f100259e.m64077p());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map) {
            m81094a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$w */
    public static final class w extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ long f100261d;

        /* renamed from: e */
        public final /* synthetic */ String f100262e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(long j14, String str) {
            super(0);
            this.f100261d = j14;
            this.f100262e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "View loading time %dns added to the view %s", Arrays.copyOf(new Object[]{Long.valueOf(this.f100261d), this.f100262e}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lpg0/a$a;", "g", "()Lpg0/a$a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$x */
    public static final class x extends Lambda implements Function0<AbstractC60023a.a> {

        /* renamed from: d */
        public static final x f100263d = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC60023a.a invoke() {
            return new AbstractC60023a.a.C90042a(false, false, false, null, 8, null);
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.m$y */
    public static final class y extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f100264d;

        /* renamed from: e */
        public final /* synthetic */ Long f100265e;

        /* renamed from: f */
        public final /* synthetic */ long f100266f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(String str, Long l14, long j14) {
            super(0);
            this.f100264d = str;
            this.f100265e = l14;
            this.f100266f = j14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "View loading time already exists for the view %s. Replacing the existing %d ns view loading time with the new %d ns loading time.", Arrays.copyOf(new Object[]{this.f100264d, this.f100265e, Long.valueOf(this.f100266f)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumViewScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lpg0/a$a;", "g", "()Lpg0/a$a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.m$z */
    public static final class z extends Lambda implements Function0<AbstractC60023a.a> {

        /* renamed from: d */
        public static final z f100267d = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC60023a.a invoke() {
            return new AbstractC60023a.a.C90042a(true, false, false, null, 8, null);
        }
    }

    public C27273m(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, @NotNull RumScopeKey key, @NotNull Time eventTime, @NotNull Map<String, ? extends Object> initialAttributes, InterfaceC27270j interfaceC27270j, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull InterfaceC68724m cpuVitalMonitor, @NotNull InterfaceC68724m memoryVitalMonitor, @NotNull InterfaceC68724m frameRateVitalMonitor, @NotNull C6534g featuresContextResolver, @NotNull EnumC27274n type, boolean z14, float f14, @NotNull C40471c interactionToNextViewMetricResolver, @NotNull C43982b networkSettledMetricResolver, InterfaceC52252a interfaceC52252a, @NotNull InterfaceC36633h viewEndedMetricDispatcher) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(initialAttributes, "initialAttributes");
        Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
        Intrinsics.checkNotNullParameter(cpuVitalMonitor, "cpuVitalMonitor");
        Intrinsics.checkNotNullParameter(memoryVitalMonitor, "memoryVitalMonitor");
        Intrinsics.checkNotNullParameter(frameRateVitalMonitor, "frameRateVitalMonitor");
        Intrinsics.checkNotNullParameter(featuresContextResolver, "featuresContextResolver");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interactionToNextViewMetricResolver, "interactionToNextViewMetricResolver");
        Intrinsics.checkNotNullParameter(networkSettledMetricResolver, "networkSettledMetricResolver");
        Intrinsics.checkNotNullParameter(viewEndedMetricDispatcher, "viewEndedMetricDispatcher");
        this.parentScope = parentScope;
        this.sdkCore = sdkCore;
        this.sessionEndedMetricDispatcher = sessionEndedMetricDispatcher;
        this.key = key;
        this.viewChangedListener = interfaceC27270j;
        this.firstPartyHostHeaderTypeResolver = firstPartyHostHeaderTypeResolver;
        this.cpuVitalMonitor = cpuVitalMonitor;
        this.memoryVitalMonitor = memoryVitalMonitor;
        this.frameRateVitalMonitor = frameRateVitalMonitor;
        this.featuresContextResolver = featuresContextResolver;
        this.type = type;
        this.trackFrustrations = z14;
        this.sampleRate = f14;
        this.interactionToNextViewMetricResolver = interactionToNextViewMetricResolver;
        this.networkSettledMetricResolver = networkSettledMetricResolver;
        this.slowFramesListener = interfaceC52252a;
        this.viewEndedMetricDispatcher = viewEndedMetricDispatcher;
        this.url = C41405k.m130406I(key.getUrl(), '.', '/', false, 4, null);
        this.eventAttributes = C41077t.m123589B(initialAttributes);
        this.globalAttributes = m81047W(sdkCore);
        this.internalAttributes = new LinkedHashMap();
        this.sessionId = parentScope.getInitialContext().getSessionId();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.viewId = string;
        this.oldViewIds = new LinkedHashSet();
        long nanoTime = eventTime.getNanoTime();
        this.startedNanos = nanoTime;
        this.stoppedNanos = eventTime.getNanoTime();
        long serverTimeOffsetMs = sdkCore.mo28031i().getServerTimeOffsetMs();
        this.serverTimeOffsetInMs = serverTimeOffsetMs;
        this.eventTimestamp = eventTime.getTimestamp() + serverTimeOffsetMs;
        this.activeResourceScopes = new LinkedHashMap();
        this.version = 1L;
        this.customTimings = new LinkedHashMap();
        this.featureFlags = new LinkedHashMap();
        this.cpuVitalListener = new c();
        this.memoryVitalListener = new f();
        this.frameRateVitalListener = new d();
        this.performanceMetrics = new LinkedHashMap();
        sdkCore.mo63819r("rum", new a());
        cpuVitalMonitor.mo214791b(this.cpuVitalListener);
        memoryVitalMonitor.mo214791b(this.memoryVitalListener);
        frameRateVitalMonitor.mo214791b(this.frameRateVitalListener);
        RumContext initialContext = parentScope.getInitialContext();
        if (initialContext.getSyntheticsTestId() != null) {
            Log.i("DatadogSynthetics", "_dd.application.id=" + initialContext.getApplicationId());
            Log.i("DatadogSynthetics", "_dd.session.id=" + initialContext.getSessionId());
            Log.i("DatadogSynthetics", "_dd.view.id=" + this.viewId);
        }
        networkSettledMetricResolver.m138322g(eventTime.getNanoTime());
        interactionToNextViewMetricResolver.m121502c(this.viewId, eventTime.getNanoTime());
        if (interfaceC52252a != null) {
            interfaceC52252a.m164329d(this.viewId, nanoTime);
        }
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m81014b0(C27273m c27273m, AbstractC27265e abstractC27265e, InterfaceC27076a interfaceC27076a, EnumC27078c enumC27078c, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendViewUpdate");
        }
        if ((i14 & 4) != 0) {
            enumC27078c = EnumC27078c.DEFAULT;
        }
        c27273m.m81051a0(abstractC27265e, interfaceC27076a, enumC27078c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e0 */
    public static /* synthetic */ void m81016e0(C27273m c27273m, AbstractC27265e abstractC27265e, InterfaceC27076a interfaceC27076a, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopScope");
        }
        if ((i14 & 4) != 0) {
            function0 = u.f100257d;
        }
        c27273m.m81053d0(abstractC27265e, interfaceC27076a, function0);
    }

    /* renamed from: A */
    public final void m81025A(AbstractC27265e.AddCustomTiming event, InterfaceC27076a<Object> writer) {
        if (this.stopped) {
            return;
        }
        this.customTimings.put(event.getName(), Long.valueOf(Math.max(event.getEventTime().getNanoTime() - this.startedNanos, 1L)));
        m81014b0(this, event, writer, null, 4, null);
    }

    /* renamed from: B */
    public final void m81026B(AbstractC27265e.AddError event, InterfaceC27076a<Object> writer) {
        String canonicalName;
        String message;
        String message2;
        m81060p(event, writer);
        if (this.stopped) {
            return;
        }
        RumContext initialContext = getInitialContext();
        Map<String, Object> mapM81058n = m81058n(event.m80889b());
        Object objRemove = mapM81058n.remove("_dd.error.is_crash");
        boolean z14 = Intrinsics.m123810e(objRemove instanceof Boolean ? (Boolean) objRemove : null, Boolean.TRUE) || event.getIsFatal();
        Object objRemove2 = mapM81058n.remove("_dd.error.fingerprint");
        String str = objRemove2 instanceof String ? (String) objRemove2 : null;
        if (this.crashCount <= 0 || !z14) {
            String type = event.getType();
            if (type == null) {
                Throwable throwable = event.getThrowable();
                canonicalName = throwable != null ? throwable.getClass().getCanonicalName() : null;
            } else {
                canonicalName = type;
            }
            Throwable throwable2 = event.getThrowable();
            if (throwable2 == null || (message = throwable2.getMessage()) == null) {
                message = "";
            }
            if (StringsKt.m130339n0(message) || Intrinsics.m123810e(event.getMessage(), message)) {
                message2 = event.getMessage();
            } else {
                message2 = event.getMessage() + ": " + message;
            }
            String str2 = message2;
            Map mapM123589B = C41077t.m123589B(this.featureFlags);
            EnumC27078c enumC27078c = z14 ? EnumC27078c.CRASH : EnumC27078c.DEFAULT;
            C65441f c65441fM204706a = C65439d.m204706a(this.sdkCore, writer, enumC27078c, new g(initialContext, event, mapM123589B, str2, z14, str, canonicalName, mapM81058n));
            if (!z14) {
                c65441fM204706a.m204720k(new h(initialContext));
                c65441fM204706a.m204721l(new i(initialContext));
            }
            c65441fM204706a.m204722m();
            if (!z14) {
                this.pendingErrorCount++;
                return;
            }
            this.errorCount++;
            this.crashCount++;
            m81051a0(event, writer, enumC27078c);
        }
    }

    /* renamed from: C */
    public final void m81027C(AbstractC27265e.AddFeatureFlagEvaluation event, InterfaceC27076a<Object> writer) {
        if (this.stopped || Intrinsics.m123810e(event.getValue(), this.featureFlags.get(event.getName()))) {
            return;
        }
        this.featureFlags.put(event.getName(), event.getValue());
        m81014b0(this, event, writer, null, 4, null);
        m81050Z();
    }

    /* renamed from: D */
    public final void m81028D(AbstractC27265e.AddFeatureFlagEvaluations event, InterfaceC27076a<Object> writer) {
        if (this.stopped) {
            return;
        }
        boolean z14 = false;
        for (Map.Entry<String, Object> entry : event.m80903b().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!Intrinsics.m123810e(value, this.featureFlags.get(key))) {
                this.featureFlags.put(key, value);
                z14 = true;
            }
        }
        if (z14) {
            m81014b0(this, event, writer, null, 4, null);
            m81050Z();
        }
    }

    /* renamed from: E */
    public final void m81029E(AbstractC27265e.AddLongTask event, InterfaceC27076a<Object> writer) {
        m81060p(event, writer);
        if (this.stopped) {
            return;
        }
        RumContext initialContext = getInitialContext();
        Map<String, Object> mapM81058n = m81058n(C41076s.m123584f(TuplesKt.m122991a("long_task.target", event.getTarget())));
        long timestamp = event.getEventTime().getTimestamp() + this.serverTimeOffsetInMs;
        boolean z14 = event.getDurationNs() > f100130e0;
        InterfaceC52252a interfaceC52252a = this.slowFramesListener;
        if (interfaceC52252a != null) {
            interfaceC52252a.m164327a(event.getDurationNs());
        }
        C65441f c65441fM204707b = C65439d.m204707b(this.sdkCore, writer, null, new j(initialContext, timestamp, event, z14, mapM81058n), 2, null);
        AbstractC55134h abstractC55134h = z14 ? AbstractC55134h.c.f218228a : AbstractC55134h.d.f218229a;
        c65441fM204707b.m204720k(new k(initialContext, abstractC55134h));
        c65441fM204707b.m204721l(new l(initialContext, abstractC55134h));
        c65441fM204707b.m204722m();
        this.pendingLongTaskCount++;
        if (z14) {
            this.pendingFrozenFrameCount++;
        }
    }

    /* renamed from: F */
    public final void m81030F(AbstractC27265e.AddViewLoadingTime event, InterfaceC27076a<Object> writer) {
        if (this.stopped) {
            return;
        }
        if (this.viewLoadingTime == null || event.getOverwrite()) {
            m81057i0(event, writer);
        }
    }

    /* renamed from: G */
    public final void m81031G(AbstractC27265e.ApplicationStarted event, InterfaceC27076a<Object> writer) {
        this.pendingActionCount++;
        RumContext initialContext = getInitialContext();
        C65441f c65441fM204707b = C65439d.m204707b(this.sdkCore, writer, null, new m(initialContext, this, event, C41077t.m123589B(this.globalAttributes)), 2, null);
        AbstractC55134h.Action action = new AbstractC55134h.Action(0, ActionEvent.d.APPLICATION_START, event.getApplicationStartupNanos());
        c65441fM204707b.m204720k(new n(initialContext, action));
        c65441fM204707b.m204721l(new o(initialContext, action));
        c65441fM204707b.m204722m();
    }

    /* renamed from: H */
    public final void m81032H(AbstractC27265e.ErrorDropped event) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingErrorCount--;
            if (event.getResourceId() != null) {
                this.networkSettledMetricResolver.m138319d(event.getResourceId());
            }
        }
    }

    /* renamed from: I */
    public final void m81033I(AbstractC27265e.ErrorSent event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingErrorCount--;
            this.errorCount++;
            if (event.getResourceId() != null && event.getResourceEndTimestampInNanos() != null) {
                this.networkSettledMetricResolver.m138321f(new InternalResourceContext(event.getResourceId(), event.getResourceEndTimestampInNanos().longValue()));
            }
            m81014b0(this, event, writer, null, 4, null);
        }
    }

    /* renamed from: J */
    public final void m81034J(AbstractC27265e.KeepAlive event, InterfaceC27076a<Object> writer) {
        m81060p(event, writer);
        if (this.stopped) {
            return;
        }
        m81014b0(this, event, writer, null, 4, null);
    }

    /* renamed from: K */
    public final void m81035K(AbstractC27265e.LongTaskDropped event) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingLongTaskCount--;
            if (event.getIsFrozenFrame()) {
                this.pendingFrozenFrameCount--;
            }
        }
    }

    /* renamed from: L */
    public final void m81036L(AbstractC27265e.LongTaskSent event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingLongTaskCount--;
            this.longTaskCount++;
            if (event.getIsFrozenFrame()) {
                this.pendingFrozenFrameCount--;
                this.frozenFrameCount++;
            }
            m81014b0(this, event, writer, null, 4, null);
        }
    }

    /* renamed from: M */
    public final void m81037M(AbstractC27265e.ResourceDropped event) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.networkSettledMetricResolver.m138319d(event.getResourceId());
            this.pendingResourceCount--;
        }
    }

    /* renamed from: N */
    public final void m81038N(AbstractC27265e.ResourceSent event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingResourceCount--;
            this.resourceCount++;
            this.networkSettledMetricResolver.m138321f(new InternalResourceContext(event.getResourceId(), event.getResourceEndTimestampInNanos()));
            m81014b0(this, event, writer, null, 4, null);
        }
    }

    /* renamed from: O */
    public final void m81039O(AbstractC27265e.SetInternalViewAttribute event) {
        if (this.stopped) {
            return;
        }
        this.internalAttributes.put(event.getKey(), event.getValue());
    }

    /* renamed from: P */
    public final void m81040P(AbstractC27265e.StartAction event, InterfaceC27076a<Object> writer) {
        m81060p(event, writer);
        if (this.stopped) {
            return;
        }
        if (this.activeActionScope == null) {
            m81055g0(C27262b.INSTANCE.m80820a(this, this.sdkCore, event, this.serverTimeOffsetInMs, this.featuresContextResolver, this.trackFrustrations, this.sampleRate));
            this.pendingActionCount++;
        } else {
            if (event.getType() != EnumC87224c.CUSTOM || event.getWaitForStop()) {
                InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new p(event), null, false, null, 56, null);
                return;
            }
            InterfaceC27267g interfaceC27267gM80820a = C27262b.INSTANCE.m80820a(this, this.sdkCore, event, this.serverTimeOffsetInMs, this.featuresContextResolver, this.trackFrustrations, this.sampleRate);
            this.pendingActionCount++;
            interfaceC27267gM80820a.mo80805c(new AbstractC27265e.SendCustomActionNow(null, 1, null), writer);
        }
    }

    /* renamed from: Q */
    public final void m81041Q(AbstractC27265e.StartResource event, InterfaceC27076a<Object> writer) {
        m81060p(event, writer);
        if (this.stopped) {
            return;
        }
        this.activeResourceScopes.put(event.getKey(), C27266f.INSTANCE.m80970a(this, this.sdkCore, AbstractC27265e.StartResource.m80937c(event, null, null, null, m81058n(event.m80939d()), null, 23, null), this.firstPartyHostHeaderTypeResolver, this.serverTimeOffsetInMs, this.featuresContextResolver, this.sampleRate, this.networkSettledMetricResolver));
        this.pendingResourceCount++;
    }

    /* renamed from: R */
    public final void m81042R(AbstractC27265e.StartView event, InterfaceC27076a<Object> writer) {
        m81016e0(this, event, writer, null, 4, null);
    }

    /* renamed from: S */
    public final void m81043S(AbstractC27265e.StopSession event, InterfaceC27076a<Object> writer) {
        m81016e0(this, event, writer, null, 4, null);
    }

    /* renamed from: T */
    public final void m81044T(AbstractC27265e.StopView event, InterfaceC27076a<Object> writer) {
        m81060p(event, writer);
        if (!Intrinsics.m123810e(event.getKey().getId(), this.key.getId()) || this.stopped) {
            return;
        }
        m81053d0(event, writer, new q(event));
    }

    /* renamed from: U */
    public final void m81045U(AbstractC27265e.UpdatePerformanceMetric event) {
        if (this.stopped) {
            return;
        }
        double value = event.getValue();
        VitalInfo vitalInfoM214816a = this.performanceMetrics.get(event.getMetric());
        if (vitalInfoM214816a == null) {
            vitalInfoM214816a = VitalInfo.INSTANCE.m214816a();
        }
        int sampleCount = vitalInfoM214816a.getSampleCount() + 1;
        this.performanceMetrics.put(event.getMetric(), new VitalInfo(sampleCount, Math.min(value, vitalInfoM214816a.getMinValue()), Math.max(value, vitalInfoM214816a.getMaxValue()), ((vitalInfoM214816a.getSampleCount() * vitalInfoM214816a.getMeanValue()) + value) / sampleCount));
    }

    /* renamed from: V */
    public final ViewEvent.CustomTimings m81046V() {
        if (this.customTimings.isEmpty()) {
            return null;
        }
        return new ViewEvent.CustomTimings(new LinkedHashMap(this.customTimings));
    }

    /* renamed from: W */
    public final Map<String, Object> m81047W(InterfaceC32015a sdkCore) {
        return C41077t.m123604x(C87222a.m274015a(sdkCore).getAttributes());
    }

    /* renamed from: X */
    public final Boolean m81048X(VitalInfo refreshRateInfo) {
        if (refreshRateInfo == null) {
            return null;
        }
        return Boolean.valueOf(refreshRateInfo.getMeanValue() < 55.0d);
    }

    /* renamed from: Y */
    public final void m81049Y(AbstractC27265e event) {
        long nanoTime = event.getEventTime().getNanoTime();
        this.stoppedNanos = nanoTime;
        long j14 = nanoTime - this.startedNanos;
        this.viewEndedMetricDispatcher.mo109461b(j14);
        if (j14 != 0) {
            if (j14 < 0) {
                this.sdkCore.getInternalLogger().mo28023e(InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new s(), null, false, C41077t.m123594n(TuplesKt.m122991a("view.start_ns", Long.valueOf(this.startedNanos)), TuplesKt.m122991a("view.end_ns", Long.valueOf(event.getEventTime().getNanoTime())), TuplesKt.m122991a("view.name", this.key.getName())));
                this.stoppedNanos = this.startedNanos + 1;
                return;
            }
            return;
        }
        if (this.type != EnumC27274n.BACKGROUND || !(event instanceof AbstractC27265e.AddError) || !((AbstractC27265e.AddError) event).getIsFatal()) {
            this.sdkCore.getInternalLogger().mo28023e(InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new r(), null, false, C41076s.m123584f(TuplesKt.m122991a("view.name", this.key.getName())));
        }
        this.stoppedNanos = this.startedNanos + 1;
    }

    /* renamed from: Z */
    public final void m81050Z() {
        InterfaceC27270j interfaceC27270j = this.viewChangedListener;
        if (interfaceC27270j != null) {
            interfaceC27270j.mo80825b(new RumViewInfo(this.key, this.eventAttributes, getIsActive()));
        }
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: a */
    public boolean getIsActive() {
        return !this.stopped;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Long] */
    /* renamed from: a0 */
    public final void m81051a0(AbstractC27265e event, InterfaceC27076a<Object> writer, EnumC27078c eventType) {
        boolean z14;
        long j14;
        ViewEvent.Performance performance;
        boolean zM81068x = m81068x();
        Long lM138318c = this.networkSettledMetricResolver.m138318c();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = this.interactionToNextViewMetricResolver.m121506g(this.viewId);
        ViewInitializationMetricsState viewInitializationMetricsStateM121500a = this.interactionToNextViewMetricResolver.m121500a(this.viewId);
        if (objectRef.f160328d == 0 && viewInitializationMetricsStateM121500a.getNoValueReason() == InterfaceC36626a.a.DISABLED) {
            Object obj = this.internalAttributes.get("_dd.view.custom_inv_value");
            objectRef.f160328d = obj instanceof Long ? (Long) obj : 0;
        }
        long j15 = this.version + 1;
        this.version = j15;
        long j16 = this.actionCount;
        long j17 = this.errorCount;
        long j18 = this.resourceCount;
        long j19 = this.crashCount;
        long j24 = this.longTaskCount;
        long j25 = this.frozenFrameCount;
        Double d14 = this.cpuTicks;
        int i14 = this.frustrationCount;
        VitalInfo vitalInfo = this.performanceMetrics.get(EnumC87228g.FLUTTER_BUILD_TIME);
        ViewEvent.FlutterBuildTime flutterBuildTimeM81078g = vitalInfo != null ? INSTANCE.m81078g(vitalInfo) : null;
        VitalInfo vitalInfo2 = this.performanceMetrics.get(EnumC87228g.FLUTTER_RASTER_TIME);
        ViewEvent.FlutterBuildTime flutterBuildTimeM81078g2 = vitalInfo2 != null ? INSTANCE.m81078g(vitalInfo2) : null;
        VitalInfo vitalInfo3 = this.performanceMetrics.get(EnumC87228g.JS_FRAME_TIME);
        ViewEvent.FlutterBuildTime flutterBuildTimeM81077f = vitalInfo3 != null ? INSTANCE.m81077f(vitalInfo3) : null;
        if (!this.stopped) {
            m81049Y(event);
        }
        long j26 = this.stoppedNanos - this.startedNanos;
        RumContext initialContext = getInitialContext();
        ViewEvent.CustomTimings customTimingsM81046V = m81046V();
        VitalInfo vitalInfo4 = this.lastMemoryInfo;
        VitalInfo vitalInfo5 = this.lastFrameRateInfo;
        Boolean boolM81048X = m81048X(vitalInfo5);
        boolean zBooleanValue = boolM81048X != null ? boolM81048X.booleanValue() : false;
        Map mapM123589B = C41077t.m123589B(this.featureFlags);
        Map mapM123589B2 = C41077t.m123589B(C41077t.m123597q(this.eventAttributes, this.globalAttributes));
        InterfaceC52252a interfaceC52252a = this.slowFramesListener;
        if (interfaceC52252a != null) {
            interfaceC52252a.m164328b(this.viewId, zM81068x, j26);
        }
        if (!zM81068x || getInitialContext().getSessionState() == C27269i.d.NOT_TRACKED) {
            z14 = zM81068x;
        } else {
            z14 = zM81068x;
            this.viewEndedMetricDispatcher.mo109460a(this.interactionToNextViewMetricResolver.m121500a(this.viewId), this.networkSettledMetricResolver.m138317b());
        }
        Object obj2 = this.internalAttributes.get("_dd.performance.first_build_complete");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null) {
            j14 = j26;
            performance = new ViewEvent.Performance(null, null, null, null, null, new ViewEvent.Fbc(number.longValue()), 31, null);
        } else {
            j14 = j26;
            performance = null;
        }
        C65439d.m204706a(this.sdkCore, writer, eventType, new t(initialContext, this, mapM123589B, j16, j18, j17, j19, j24, j25, z14, j14, d14, vitalInfo4, vitalInfo5, i14, objectRef, lM138318c, customTimingsM81046V, zBooleanValue, null, null, null, flutterBuildTimeM81078g, flutterBuildTimeM81078g2, flutterBuildTimeM81077f, performance, mapM123589B2, j15)).m204722m();
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: c */
    public InterfaceC27267g mo80805c(@NotNull AbstractC27265e event, @NotNull InterfaceC27076a<Object> writer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(writer, "writer");
        m81056h0(this.sdkCore, event);
        if (event instanceof AbstractC27265e.ResourceSent) {
            m81038N((AbstractC27265e.ResourceSent) event, writer);
        } else if (event instanceof AbstractC27265e.ActionSent) {
            m81070z((AbstractC27265e.ActionSent) event, writer);
        } else if (event instanceof AbstractC27265e.ErrorSent) {
            m81033I((AbstractC27265e.ErrorSent) event, writer);
        } else if (event instanceof AbstractC27265e.LongTaskSent) {
            m81036L((AbstractC27265e.LongTaskSent) event, writer);
        } else if (event instanceof AbstractC27265e.ResourceDropped) {
            m81037M((AbstractC27265e.ResourceDropped) event);
        } else if (event instanceof AbstractC27265e.ActionDropped) {
            m81069y((AbstractC27265e.ActionDropped) event);
        } else if (event instanceof AbstractC27265e.ErrorDropped) {
            m81032H((AbstractC27265e.ErrorDropped) event);
        } else if (event instanceof AbstractC27265e.LongTaskDropped) {
            m81035K((AbstractC27265e.LongTaskDropped) event);
        } else if (event instanceof AbstractC27265e.StartView) {
            m81042R((AbstractC27265e.StartView) event, writer);
        } else if (event instanceof AbstractC27265e.StopView) {
            m81044T((AbstractC27265e.StopView) event, writer);
        } else if (event instanceof AbstractC27265e.StartAction) {
            m81040P((AbstractC27265e.StartAction) event, writer);
        } else if (event instanceof AbstractC27265e.StartResource) {
            m81041Q((AbstractC27265e.StartResource) event, writer);
        } else if (event instanceof AbstractC27265e.AddError) {
            m81026B((AbstractC27265e.AddError) event, writer);
        } else if (event instanceof AbstractC27265e.AddLongTask) {
            m81029E((AbstractC27265e.AddLongTask) event, writer);
        } else if (event instanceof AbstractC27265e.SetInternalViewAttribute) {
            m81039O((AbstractC27265e.SetInternalViewAttribute) event);
        } else if (event instanceof AbstractC27265e.AddFeatureFlagEvaluation) {
            m81027C((AbstractC27265e.AddFeatureFlagEvaluation) event, writer);
        } else if (event instanceof AbstractC27265e.AddFeatureFlagEvaluations) {
            m81028D((AbstractC27265e.AddFeatureFlagEvaluations) event, writer);
        } else if (event instanceof AbstractC27265e.ApplicationStarted) {
            m81031G((AbstractC27265e.ApplicationStarted) event, writer);
        } else if (event instanceof AbstractC27265e.AddCustomTiming) {
            m81025A((AbstractC27265e.AddCustomTiming) event, writer);
        } else if (event instanceof AbstractC27265e.KeepAlive) {
            m81034J((AbstractC27265e.KeepAlive) event, writer);
        } else if (event instanceof AbstractC27265e.StopSession) {
            m81043S((AbstractC27265e.StopSession) event, writer);
        } else if (event instanceof AbstractC27265e.UpdatePerformanceMetric) {
            m81045U((AbstractC27265e.UpdatePerformanceMetric) event);
        } else if (event instanceof AbstractC27265e.AddViewLoadingTime) {
            m81030F((AbstractC27265e.AddViewLoadingTime) event, writer);
        } else {
            m81060p(event, writer);
        }
        if (!m81068x()) {
            return this;
        }
        this.sdkCore.mo63819r("session-replay", new e());
        return null;
    }

    /* renamed from: c0 */
    public final void m81052c0(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.oldViewIds.add(this.viewId);
        this.viewId = value;
        RumContext initialContext = getInitialContext();
        if (initialContext.getSyntheticsTestId() != null) {
            Log.i("DatadogSynthetics", "_dd.application.id=" + initialContext.getApplicationId());
            Log.i("DatadogSynthetics", "_dd.session.id=" + initialContext.getSessionId());
            Log.i("DatadogSynthetics", "_dd.view.id=" + this.viewId);
        }
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: d */
    public RumContext getInitialContext() {
        RumContext initialContext = this.parentScope.getInitialContext();
        if (!Intrinsics.m123810e(initialContext.getSessionId(), this.sessionId)) {
            this.sessionId = initialContext.getSessionId();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            m81052c0(string);
        }
        String str = this.viewId;
        String name = this.key.getName();
        String str2 = this.url;
        InterfaceC27267g interfaceC27267g = this.activeActionScope;
        C27262b c27262b = interfaceC27267g instanceof C27262b ? (C27262b) interfaceC27267g : null;
        return initialContext.m64064b((32377 & 1) != 0 ? initialContext.applicationId : null, (32377 & 2) != 0 ? initialContext.sessionId : null, (32377 & 4) != 0 ? initialContext.isSessionActive : false, (32377 & 8) != 0 ? initialContext.viewId : str, (32377 & 16) != 0 ? initialContext.viewName : name, (32377 & 32) != 0 ? initialContext.viewUrl : str2, (32377 & 64) != 0 ? initialContext.actionId : c27262b != null ? c27262b.getActionId() : null, (32377 & 128) != 0 ? initialContext.sessionState : null, (32377 & 256) != 0 ? initialContext.sessionStartReason : null, (32377 & 512) != 0 ? initialContext.viewType : this.type, (32377 & 1024) != 0 ? initialContext.syntheticsTestId : null, (32377 & 2048) != 0 ? initialContext.syntheticsResultId : null, (32377 & 4096) != 0 ? initialContext.viewTimestamp : this.eventTimestamp, (32377 & Segment.SIZE) != 0 ? initialContext.viewTimestampOffset : this.serverTimeOffsetInMs, (32377 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? initialContext.hasReplay : false);
    }

    /* renamed from: d0 */
    public final void m81053d0(AbstractC27265e event, InterfaceC27076a<Object> writer, Function0<Unit> sideEffect) {
        if (this.stopped) {
            return;
        }
        sideEffect.invoke();
        this.stopped = true;
        m81049Y(event);
        m81014b0(this, event, writer, null, 4, null);
        m81060p(event, writer);
        m81050Z();
        this.cpuVitalMonitor.mo214790a(this.cpuVitalListener);
        this.memoryVitalMonitor.mo214790a(this.memoryVitalListener);
        this.frameRateVitalMonitor.mo214790a(this.frameRateVitalListener);
        this.networkSettledMetricResolver.m138323h();
    }

    /* renamed from: f0 */
    public final ErrorEvent.e m81054f0(ErrorEvent.e.Companion companion, AbstractC27265e.AddError addError) {
        if (addError.getThrowable() != null) {
            return addError.getThrowable() instanceof ANRException ? ErrorEvent.e.ANR : ErrorEvent.e.EXCEPTION;
        }
        if (addError.getStacktrace() != null) {
            return ErrorEvent.e.EXCEPTION;
        }
        return null;
    }

    /* renamed from: g0 */
    public final void m81055g0(InterfaceC27267g scope) {
        this.activeActionScope = scope;
        this.sdkCore.mo63819r("rum", new v(getInitialContext()));
    }

    /* renamed from: h0 */
    public final void m81056h0(InterfaceC32015a sdkCore, AbstractC27265e event) {
        if (this.stopped || (event instanceof AbstractC27265e.StartView)) {
            return;
        }
        this.globalAttributes = m81047W(sdkCore);
    }

    /* renamed from: i0 */
    public final void m81057i0(AbstractC27265e.AddViewLoadingTime event, InterfaceC27076a<Object> writer) {
        InterfaceC6448a internalLogger = this.sdkCore.getInternalLogger();
        String name = this.key.getName();
        Long l14 = this.viewLoadingTime;
        long nanoTime = event.getEventTime().getNanoTime() - this.startedNanos;
        if (l14 == null) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.DEBUG, InterfaceC6448a.d.USER, new w(nanoTime, name), null, false, null, 56, null);
            InterfaceC6448a.b.m28027c(internalLogger, 0.0f, x.f100263d, 1, null);
        } else if (event.getOverwrite()) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new y(name, l14, nanoTime), null, false, null, 56, null);
            InterfaceC6448a.b.m28027c(internalLogger, 0.0f, z.f100267d, 1, null);
        }
        this.viewLoadingTime = Long.valueOf(nanoTime);
        this.viewEndedMetricDispatcher.mo109462c(nanoTime);
        m81014b0(this, event, writer, null, 4, null);
    }

    /* renamed from: n */
    public final Map<String, Object> m81058n(Map<String, ? extends Object> attributes) {
        Map<String, Object> mapM123589B = C41077t.m123589B(attributes);
        mapM123589B.putAll(this.globalAttributes);
        return mapM123589B;
    }

    /* renamed from: o */
    public final void m81059o(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        InterfaceC27267g interfaceC27267g = this.activeActionScope;
        if (interfaceC27267g == null || interfaceC27267g.mo80805c(event, writer) != null) {
            return;
        }
        m81055g0(null);
    }

    /* renamed from: p */
    public final void m81060p(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        m81061q(event, writer);
        m81059o(event, writer);
    }

    /* renamed from: q */
    public final void m81061q(AbstractC27265e event, InterfaceC27076a<Object> writer) {
        Iterator<Map.Entry<Object, InterfaceC27267g>> it = this.activeResourceScopes.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().mo80805c(event, writer) == null) {
                if ((event instanceof AbstractC27265e.StopResourceWithError) || (event instanceof AbstractC27265e.StopResourceWithStackTrace)) {
                    this.pendingResourceCount--;
                    this.pendingErrorCount++;
                }
                it.remove();
            }
        }
    }

    @NotNull
    /* renamed from: r */
    public final Map<String, Object> m81062r() {
        return this.eventAttributes;
    }

    /* renamed from: s, reason: from getter */
    public final long getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final RumScopeKey getKey() {
        return this.key;
    }

    /* renamed from: u, reason: from getter */
    public final float getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* renamed from: w, reason: from getter */
    public final Long getViewLoadingTime() {
        return this.viewLoadingTime;
    }

    /* renamed from: x */
    public final boolean m81068x() {
        return this.stopped && this.activeResourceScopes.isEmpty() && ((this.pendingActionCount + this.pendingResourceCount) + this.pendingErrorCount) + this.pendingLongTaskCount <= 0;
    }

    /* renamed from: y */
    public final void m81069y(AbstractC27265e.ActionDropped event) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingActionCount--;
        }
    }

    /* renamed from: z */
    public final void m81070z(AbstractC27265e.ActionSent event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(event.getViewId(), this.viewId) || this.oldViewIds.contains(event.getViewId())) {
            this.pendingActionCount--;
            this.actionCount++;
            this.frustrationCount += event.getFrustrationCount();
            this.interactionToNextViewMetricResolver.m121501b(new InternalInteractionContext(event.getViewId(), event.getType(), event.getEventEndTimestampInNanos()));
            m81014b0(this, event, writer, null, 4, null);
        }
    }

    public /* synthetic */ C27273m(InterfaceC27267g interfaceC27267g, InterfaceC32015a interfaceC32015a, InterfaceC36629d interfaceC36629d, RumScopeKey rumScopeKey, Time time, Map map, InterfaceC27270j interfaceC27270j, InterfaceC68649b interfaceC68649b, InterfaceC68724m interfaceC68724m, InterfaceC68724m interfaceC68724m2, InterfaceC68724m interfaceC68724m3, C6534g c6534g, EnumC27274n enumC27274n, boolean z14, float f14, C40471c c40471c, C43982b c43982b, InterfaceC52252a interfaceC52252a, InterfaceC36633h interfaceC36633h, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC27267g, interfaceC32015a, interfaceC36629d, rumScopeKey, time, map, interfaceC27270j, interfaceC68649b, interfaceC68724m, interfaceC68724m2, interfaceC68724m3, (i14 & 2048) != 0 ? new C6534g() : c6534g, (i14 & 4096) != 0 ? EnumC27274n.FOREGROUND : enumC27274n, z14, f14, c40471c, c43982b, interfaceC52252a, interfaceC36633h);
    }
}

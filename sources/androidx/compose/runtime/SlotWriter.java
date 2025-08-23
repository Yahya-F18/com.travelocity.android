package androidx.compose.runtime;

import androidx.collection.C1750e0;
import androidx.collection.C1752f0;
import androidx.collection.C1764l0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.C53417c;
import kotlin.C53458k0;
import kotlin.C53463l0;
import kotlin.C53469m2;
import kotlin.C53476o1;
import kotlin.C53488r1;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\bU\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u0000 ý\u00012\u00020\u0001:\u0002±\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0019J\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010*J\u001f\u00101\u001a\u00020\f2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105J'\u00106\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b6\u0010&J!\u00107\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010*JG\u0010A\u001a\u00020\f2\u0006\u0010<\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2&\u0010@\u001a\"\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u00010=j\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u0001`?H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010E\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010&J\u0017\u0010F\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010GJ\u001b\u0010K\u001a\u00020\t*\u00020J2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010GJ\u001b\u0010O\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010LJ\u001b\u0010P\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010LJ#\u0010Q\u001a\u00020\u000f*\u00020J2\u0006\u0010N\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010RJ\u001b\u0010S\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010LJ\u001b\u0010T\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bT\u0010LJ/\u0010W\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b^\u0010GJ\u0015\u0010_\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b_\u0010\u0014J\u0015\u0010`\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b`\u0010GJ\u0015\u0010a\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\ba\u0010GJ\u0017\u0010b\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bb\u0010cJ\u0015\u0010d\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bd\u0010GJ\u0017\u0010e\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\be\u0010cJ\u0015\u0010f\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bf\u0010\u0014J\u0015\u0010g\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bg\u0010\u0014J\u001d\u0010h\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\bh\u00102J\u0017\u0010i\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bi\u0010cJ\u0017\u0010j\u001a\u0004\u0018\u00010\u00012\u0006\u0010Y\u001a\u00020>¢\u0006\u0004\bj\u0010kJ\u0015\u0010l\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bl\u0010GJ\u0015\u0010n\u001a\u00020\u000f2\u0006\u0010m\u001a\u00020\f¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\u000f¢\u0006\u0004\bp\u0010\u0017J\u0019\u0010q\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bq\u0010\bJ\u001f\u0010r\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020>2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\u00020\u000f2\u0006\u0010t\u001a\u00020\t¢\u0006\u0004\bu\u0010\u0019J\u0017\u0010v\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u000f¢\u0006\u0004\bx\u0010\u0017J\u0017\u0010y\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\by\u0010wJ\u001f\u0010z\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020>2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bz\u0010sJ\u0017\u0010{\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b{\u0010wJ!\u0010|\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b|\u0010}J\u001d\u0010~\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b~\u0010]J*\u0010\u007f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0012\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\"\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010Y\u001a\u00020>2\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J#\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0085\u0001\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0088\u0001\u0010GJ\u001a\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0089\u0001\u0010GJ\u001a\u0010\u008a\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u008a\u0001\u0010GJ\u0018\u0010\u008c\u0001\u001a\u00020\u000f2\u0007\u0010\u008b\u0001\u001a\u00020\t¢\u0006\u0005\b\u008c\u0001\u0010\u0019J\u000f\u0010\u008d\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008d\u0001\u0010\u0017J\u000f\u0010\u008e\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008e\u0001\u0010\u0017J\u000f\u0010\u008f\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008f\u0001\u0010\u0017J\u000f\u0010\u0090\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0090\u0001\u0010\u0017J\"\u0010\u0092\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0092\u0001\u00108J!\u0010\u0093\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0093\u0001\u00108J,\u0010\u0094\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\t¢\u0006\u0005\b\u0096\u0001\u0010!J\u0017\u0010\u0097\u0001\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0005\b\u0097\u0001\u0010\u0019J\u0018\u0010\u0098\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020>¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\t¢\u0006\u0005\b\u009a\u0001\u0010!J\u0010\u0010\u009b\u0001\u001a\u00020\f¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0018\u0010\u009e\u0001\u001a\u00020\u000f2\u0007\u0010\u009d\u0001\u001a\u00020\t¢\u0006\u0005\b\u009e\u0001\u0010\u0019J1\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020>0 \u00012\u0006\u0010Y\u001a\u00020>2\u0007\u0010\u009d\u0001\u001a\u00020\t2\u0007\u0010\u009f\u0001\u001a\u00020\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001J2\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020>0 \u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\t2\t\b\u0002\u0010£\u0001\u001a\u00020\f¢\u0006\u0006\b¤\u0001\u0010¥\u0001J0\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020>0 \u00012\u0007\u0010\u009d\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010¨\u0001\u001a\u00020>2\b\b\u0002\u0010'\u001a\u00020\t¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010ª\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0005\bª\u0001\u0010\u0019J\u0018\u0010«\u0001\u001a\u00020\t2\u0006\u0010Y\u001a\u00020>¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0013\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0016¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u001c\u0010°\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0006\b°\u0001\u0010©\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R\u0019\u0010·\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\"\u0010»\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R+\u0010À\u0001\u001a\u0014\u0012\u0004\u0012\u00020>0¼\u0001j\t\u0012\u0004\u0012\u00020>`½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R8\u0010@\u001a\"\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u00010=j\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u000203\u0018\u0001`?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R#\u0010Ç\u0001\u001a\f\u0012\u0005\u0012\u00030Ä\u0001\u0018\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010É\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u008e\u0001R\u0019\u0010Ë\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008e\u0001R\u0019\u0010Í\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010\u008e\u0001R\u0019\u0010Ï\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010\u008e\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010\u008e\u0001R\u0019\u0010Ó\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010\u008e\u0001R\u0019\u0010Õ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010\u008e\u0001R\u0019\u0010×\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010\u008e\u0001R\u0019\u0010Ù\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010\u008e\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0018\u0010ß\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ü\u0001R\u0018\u0010á\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010Ü\u0001R+\u0010ä\u0001\u001a\u0014\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010â\u0001\u0018\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Æ\u0001R)\u0010è\u0001\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bæ\u0001\u0010\u008e\u0001\u001a\u0005\bç\u0001\u0010!R)\u0010ë\u0001\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bé\u0001\u0010\u008e\u0001\u001a\u0005\bê\u0001\u0010!R(\u0010\"\u001a\u00020\t2\u0007\u0010å\u0001\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bì\u0001\u0010\u008e\u0001\u001a\u0005\bí\u0001\u0010!R*\u0010ð\u0001\u001a\u00020\f2\u0007\u0010å\u0001\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bï\u0001\u0010\u009c\u0001R\u001b\u0010ó\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0015\u0010V\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bô\u0001\u0010!R\u0013\u0010ö\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010!R\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b÷\u0001\u0010\u009c\u0001R\u0014\u0010ù\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bø\u0001\u0010\u009c\u0001R\u0014\u0010û\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bú\u0001\u0010\u009c\u0001R\u0015\u0010,\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010!¨\u0006þ\u0001"}, m122960d2 = {"Landroidx/compose/runtime/j;", "", "Landroidx/compose/runtime/i;", "table", "<init>", "(Landroidx/compose/runtime/i;)V", "value", "L0", "(Ljava/lang/Object;)Ljava/lang/Object;", "", Element.JSON_PROPERTY_KEY, "objectKey", "", "isNode", "aux", "", "l1", "(ILjava/lang/Object;ZLjava/lang/Object;)V", "group", "N", "(I)Z", "M", "M0", "()V", "s1", "(I)V", "Ln0/r1;", "set", "t1", "(ILn0/r1;)V", "J", "T0", "S0", "()I", LocalState.JSON_PROPERTY_PARENT, "endGroup", "firstChild", "X", "(III)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "z0", "B0", "(II)V", "K", "size", "q0", "r0", "start", "len", "P0", "(II)Z", "Ln0/k0;", "h1", "(I)Ln0/k0;", "Q0", "x1", "(ILjava/lang/Object;)V", "previousGapStart", "newGapStart", "q1", "gapStart", "Ljava/util/HashMap;", "Ln0/c;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "N0", "(IILjava/util/HashMap;)Z", "originalLocation", "newLocation", "w0", "j0", "(I)I", "dataIndex", "R", "", "I0", "([II)I", "P", PlaceTypes.ADDRESS, "Q", "c1", "u1", "([III)V", "G0", "H", "gapLen", "capacity", "S", "(IIII)I", "anchor", "O", "(III)I", "K0", "(II)I", "J0", "t0", "F0", "k0", "l0", "(I)Ljava/lang/Object;", "m0", "i0", "p0", "n0", "o0", "D0", "E0", "(Ln0/c;)Ljava/lang/Object;", "H0", "normalClose", "L", "(Z)V", "R0", "p1", "G", "(Ln0/c;Ljava/lang/Object;)V", "count", "n1", "r1", "(Ljava/lang/Object;)V", "y1", "v1", "w1", "W0", "V0", "(ILjava/lang/Object;)Ljava/lang/Object;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "U0", "(IILjava/lang/Object;)Ljava/lang/Object;", "X0", "()Ljava/lang/Object;", "b1", "(Ln0/c;I)Ljava/lang/Object;", "groupIndex", "a1", "(II)Ljava/lang/Object;", "g1", "f1", "e1", "amount", "D", "Z0", "I", "U", "j1", "dataKey", "k1", "m1", "i1", "(ILjava/lang/Object;Ljava/lang/Object;)V", "T", "V", "W", "(Ln0/c;)V", "Y0", "O0", "()Z", "offset", "y0", "writer", "", "C0", "(Ln0/c;ILandroidx/compose/runtime/j;)Ljava/util/List;", "removeSourceGroup", "x0", "(Landroidx/compose/runtime/i;IZ)Ljava/util/List;", "A0", "(ILandroidx/compose/runtime/i;I)Ljava/util/List;", "E", "(I)Ln0/c;", "u0", "F", "(Ln0/c;)I", "", "toString", "()Ljava/lang/String;", "o1", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/runtime/i;", "h0", "()Landroidx/compose/runtime/i;", "b", "[I", "groups", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Ljava/lang/Object;", "slots", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "anchors", "e", "Ljava/util/HashMap;", "Landroidx/collection/e0;", "Landroidx/collection/f0;", PhoneLaunchActivity.TAG, "Landroidx/collection/e0;", "calledByMap", "g", "groupGapStart", "h", "groupGapLen", "i", "currentSlot", "j", "currentSlotEnd", "k", "slotsGapStart", "l", "slotsGapLen", "m", "slotsGapOwner", "n", "insertCount", "o", "nodeCount", "Ln0/l0;", "p", "Ln0/l0;", "startStack", "q", "endStack", "r", "nodeCountStack", "Landroidx/collection/l0;", "s", "deferredSlotWrites", "<set-?>", "t", "c0", "currentGroup", "u", "d0", "currentGroupEnd", Defaults.ABLY_VERSION_PARAM, "e0", "w", "Z", "closed", "x", "Ln0/r1;", "pendingRecalculateMarks", "Y", "g0", "slotsSize", "s0", "b0", "collectingSourceInformation", "a0", "collectingCalledInformation", "f0", "y", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.j, reason: from toString */
/* loaded from: classes.dex */
public final class SlotWriter {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: z */
    public static final int f17810z = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C3056i table;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] groups;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Object[] slots;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ArrayList<C53417c> anchors;

    /* renamed from: e, reason: from kotlin metadata */
    public HashMap<C53417c, C53458k0> sourceInformationMap;

    /* renamed from: f, reason: from kotlin metadata */
    public C1750e0<C1752f0> calledByMap;

    /* renamed from: g, reason: from kotlin metadata */
    public int groupGapStart;

    /* renamed from: h, reason: from kotlin metadata */
    public int groupGapLen;

    /* renamed from: i, reason: from kotlin metadata */
    public int currentSlot;

    /* renamed from: j, reason: from kotlin metadata */
    public int currentSlotEnd;

    /* renamed from: k, reason: from kotlin metadata */
    public int slotsGapStart;

    /* renamed from: l, reason: from kotlin metadata */
    public int slotsGapLen;

    /* renamed from: m, reason: from kotlin metadata */
    public int slotsGapOwner;

    /* renamed from: n, reason: from kotlin metadata */
    public int insertCount;

    /* renamed from: o, reason: from kotlin metadata */
    public int nodeCount;

    /* renamed from: s, reason: from kotlin metadata */
    public C1750e0<C1764l0<Object>> deferredSlotWrites;

    /* renamed from: t, reason: from kotlin metadata */
    public int currentGroup;

    /* renamed from: u, reason: from kotlin metadata */
    public int currentGroupEnd;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean closed;

    /* renamed from: x, reason: from kotlin metadata */
    public C53488r1 pendingRecalculateMarks;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 startStack = new C53463l0();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 endStack = new C53463l0();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C53463l0 nodeCountStack = new C53463l0();

    /* renamed from: v, reason: from kotlin metadata */
    public int parent = -1;

    /* compiled from: SlotTable.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/runtime/j$a;", "", "<init>", "()V", "Landroidx/compose/runtime/j;", "fromWriter", "", "fromIndex", "toWriter", "", "updateFromCursor", "updateToCursor", "removeSourceGroup", "", "Ln0/c;", "b", "(Landroidx/compose/runtime/j;ILandroidx/compose/runtime/j;ZZZ)Ljava/util/List;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ List m12763c(Companion companion, SlotWriter slotWriter, int i14, SlotWriter slotWriter2, boolean z14, boolean z15, boolean z16, int i15, Object obj) {
            if ((i15 & 32) != 0) {
                z16 = true;
            }
            return companion.m12764b(slotWriter, i14, slotWriter2, z14, z15, z16);
        }

        /* renamed from: b */
        public final List<C53417c> m12764b(SlotWriter fromWriter, int fromIndex, SlotWriter toWriter, boolean updateFromCursor, boolean updateToCursor, boolean removeSourceGroup) {
            boolean zM12691P0;
            List<C53417c> listM123527n;
            int i14;
            int iM12736m0 = fromWriter.m12736m0(fromIndex);
            int i15 = fromIndex + iM12736m0;
            int iM12690P = fromWriter.m12690P(fromIndex);
            int iM12690P2 = fromWriter.m12690P(i15);
            int i16 = iM12690P2 - iM12690P;
            boolean zM12684M = fromWriter.m12684M(fromIndex);
            toWriter.m12744q0(iM12736m0);
            toWriter.m12746r0(i16, toWriter.getCurrentGroup());
            if (fromWriter.groupGapStart < i15) {
                fromWriter.m12761z0(i15);
            }
            if (fromWriter.slotsGapStart < iM12690P2) {
                fromWriter.m12664B0(iM12690P2, i15);
            }
            int[] iArr = toWriter.groups;
            int currentGroup = toWriter.getCurrentGroup();
            ArraysKt___ArraysJvmKt.m123152j(fromWriter.groups, iArr, currentGroup * 5, fromIndex * 5, i15 * 5);
            Object[] objArr = toWriter.slots;
            int i17 = toWriter.currentSlot;
            ArraysKt___ArraysJvmKt.m123154l(fromWriter.slots, objArr, i17, iM12690P, iM12690P2);
            int parent = toWriter.getParent();
            C53469m2.m167536b0(iArr, currentGroup, parent);
            int i18 = currentGroup - fromIndex;
            int i19 = currentGroup + iM12736m0;
            int iM12692Q = i17 - toWriter.m12692Q(iArr, currentGroup);
            int i24 = toWriter.slotsGapOwner;
            int i25 = toWriter.slotsGapLen;
            int length = objArr.length;
            int i26 = i24;
            int i27 = currentGroup;
            while (true) {
                zM12691P0 = false;
                if (i27 >= i19) {
                    break;
                }
                if (i27 != currentGroup) {
                    i14 = iM12692Q;
                    C53469m2.m167536b0(iArr, i27, C53469m2.m167526T(iArr, i27) + i18);
                } else {
                    i14 = iM12692Q;
                }
                int i28 = i19;
                C53469m2.m167530X(iArr, i27, toWriter.m12696S(toWriter.m12692Q(iArr, i27) + i14, i26 >= i27 ? toWriter.slotsGapStart : 0, i25, length));
                if (i27 == i26) {
                    i26++;
                }
                i27++;
                i19 = i28;
                iM12692Q = i14;
            }
            int i29 = i19;
            toWriter.slotsGapOwner = i26;
            int iM167522P = C53469m2.m167522P(fromWriter.anchors, fromIndex, fromWriter.m12722f0());
            int iM167522P2 = C53469m2.m167522P(fromWriter.anchors, i15, fromWriter.m12722f0());
            if (iM167522P < iM167522P2) {
                ArrayList arrayList = fromWriter.anchors;
                ArrayList arrayList2 = new ArrayList(iM167522P2 - iM167522P);
                for (int i34 = iM167522P; i34 < iM167522P2; i34++) {
                    C53417c c53417c = (C53417c) arrayList.get(i34);
                    c53417c.m167375c(c53417c.getLocation() + i18);
                    arrayList2.add(c53417c);
                }
                toWriter.anchors.addAll(C53469m2.m167522P(toWriter.anchors, toWriter.getCurrentGroup(), toWriter.m12722f0()), arrayList2);
                arrayList.subList(iM167522P, iM167522P2).clear();
                listM123527n = arrayList2;
            } else {
                listM123527n = C41063f.m123527n();
            }
            if (!listM123527n.isEmpty()) {
                HashMap map = fromWriter.sourceInformationMap;
                HashMap map2 = toWriter.sourceInformationMap;
                if (map != null && map2 != null) {
                    int size = listM123527n.size();
                    for (int i35 = 0; i35 < size; i35++) {
                        C53417c c53417c2 = listM123527n.get(i35);
                        C53458k0 c53458k0 = (C53458k0) map.get(c53417c2);
                        if (c53458k0 != null) {
                            map.remove(c53417c2);
                            map2.put(c53417c2, c53458k0);
                        }
                    }
                }
            }
            int parent2 = toWriter.getParent();
            C53458k0 c53458k0M12727h1 = toWriter.m12727h1(parent);
            if (c53458k0M12727h1 != null) {
                int iM167515I = parent2 + 1;
                int currentGroup2 = toWriter.getCurrentGroup();
                int i36 = -1;
                while (iM167515I < currentGroup2) {
                    i36 = iM167515I;
                    iM167515I = C53469m2.m167515I(toWriter.groups, iM167515I) + iM167515I;
                }
                c53458k0M12727h1.m167463b(toWriter, i36, currentGroup2);
            }
            int iM12675H0 = fromWriter.m12675H0(fromIndex);
            if (removeSourceGroup) {
                if (updateFromCursor) {
                    boolean z14 = iM12675H0 >= 0;
                    if (z14) {
                        fromWriter.m12731j1();
                        fromWriter.m12666D(iM12675H0 - fromWriter.getCurrentGroup());
                        fromWriter.m12731j1();
                    }
                    fromWriter.m12666D(fromIndex - fromWriter.getCurrentGroup());
                    boolean zM12689O0 = fromWriter.m12689O0();
                    if (z14) {
                        fromWriter.m12711Z0();
                        fromWriter.m12698T();
                        fromWriter.m12711Z0();
                        fromWriter.m12698T();
                    }
                    zM12691P0 = zM12689O0;
                } else {
                    zM12691P0 = fromWriter.m12691P0(fromIndex, iM12736m0);
                    fromWriter.m12693Q0(iM12690P, i16, fromIndex - 1);
                }
            }
            if (zM12691P0) {
                C3049b.m12491s("Unexpectedly removed anchors");
            }
            toWriter.nodeCount += C53469m2.m167520N(iArr, currentGroup) ? 1 : C53469m2.m167523Q(iArr, currentGroup);
            if (updateToCursor) {
                toWriter.currentGroup = i29;
                toWriter.currentSlot = i17 + i16;
            }
            if (zM12684M) {
                toWriter.m12749s1(parent);
            }
            return listM123527n;
        }

        public Companion() {
        }
    }

    public SlotWriter(@NotNull C3056i c3056i) {
        this.table = c3056i;
        this.groups = c3056i.getGroups();
        this.slots = c3056i.getSlots();
        this.anchors = c3056i.m12627s();
        this.sourceInformationMap = c3056i.m12609A();
        this.calledByMap = c3056i.m12628t();
        this.groupGapStart = c3056i.getGroupsSize();
        this.groupGapLen = (this.groups.length / 5) - c3056i.getGroupsSize();
        this.slotsGapStart = c3056i.getSlotsSize();
        this.slotsGapLen = this.slots.length - c3056i.getSlotsSize();
        this.slotsGapOwner = c3056i.getGroupsSize();
        this.currentGroupEnd = c3056i.getGroupsSize();
    }

    /* renamed from: v0 */
    public static /* synthetic */ void m12658v0(SlotWriter slotWriter, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = slotWriter.parent;
        }
        slotWriter.m12752u0(i14);
    }

    @NotNull
    /* renamed from: A0 */
    public final List<C53417c> m12663A0(int offset, @NotNull C3056i table, int index) {
        C3049b.m12470Q(this.insertCount <= 0 && m12736m0(this.currentGroup + offset) == 1);
        int i14 = this.currentGroup;
        int i15 = this.currentSlot;
        int i16 = this.currentSlotEnd;
        m12666D(offset);
        m12731j1();
        m12676I();
        SlotWriter slotWriterM12614F = table.m12614F();
        try {
            List<C53417c> listM12763c = Companion.m12763c(INSTANCE, slotWriterM12614F, index, this, false, true, false, 32, null);
            slotWriterM12614F.m12682L(true);
            m12700U();
            m12698T();
            this.currentGroup = i14;
            this.currentSlot = i15;
            this.currentSlotEnd = i16;
            return listM12763c;
        } catch (Throwable th4) {
            slotWriterM12614F.m12682L(false);
            throw th4;
        }
    }

    /* renamed from: B0 */
    public final void m12664B0(int index, int group) {
        int i14 = this.slotsGapLen;
        int i15 = this.slotsGapStart;
        int i16 = this.slotsGapOwner;
        if (i15 != index) {
            Object[] objArr = this.slots;
            if (index < i15) {
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, index + i14, index, i15);
            } else {
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, i15, i15 + i14, index + i14);
            }
        }
        int iMin = Math.min(group + 1, m12722f0());
        if (i16 != iMin) {
            int length = this.slots.length - i14;
            if (iMin < i16) {
                int iM12730j0 = m12730j0(iMin);
                int iM12730j02 = m12730j0(i16);
                int i17 = this.groupGapStart;
                while (iM12730j0 < iM12730j02) {
                    int iM167512F = C53469m2.m167512F(this.groups, iM12730j0);
                    if (!(iM167512F >= 0)) {
                        C3049b.m12491s("Unexpected anchor value, expected a positive anchor");
                    }
                    C53469m2.m167530X(this.groups, iM12730j0, -((length - iM167512F) + 1));
                    iM12730j0++;
                    if (iM12730j0 == i17) {
                        iM12730j0 += this.groupGapLen;
                    }
                }
            } else {
                int iM12730j03 = m12730j0(i16);
                int iM12730j04 = m12730j0(iMin);
                while (iM12730j03 < iM12730j04) {
                    int iM167512F2 = C53469m2.m167512F(this.groups, iM12730j03);
                    if (!(iM167512F2 < 0)) {
                        C3049b.m12491s("Unexpected anchor value, expected a negative anchor");
                    }
                    C53469m2.m167530X(this.groups, iM12730j03, iM167512F2 + length + 1);
                    iM12730j03++;
                    if (iM12730j03 == this.groupGapStart) {
                        iM12730j03 += this.groupGapLen;
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = index;
    }

    @NotNull
    /* renamed from: C0 */
    public final List<C53417c> m12665C0(@NotNull C53417c anchor, int offset, @NotNull SlotWriter writer) {
        C3049b.m12470Q(writer.insertCount > 0);
        C3049b.m12470Q(this.insertCount == 0);
        C3049b.m12470Q(anchor.m167374b());
        int iM12670F = m12670F(anchor) + offset;
        int i14 = this.currentGroup;
        C3049b.m12470Q(i14 <= iM12670F && iM12670F < this.currentGroupEnd);
        int iM12675H0 = m12675H0(iM12670F);
        int iM12736m0 = m12736m0(iM12670F);
        int iM12671F0 = m12750t0(iM12670F) ? 1 : m12671F0(iM12670F);
        List<C53417c> listM12763c = Companion.m12763c(INSTANCE, this, iM12670F, writer, false, false, false, 32, null);
        m12749s1(iM12675H0);
        boolean z14 = iM12671F0 > 0;
        while (iM12675H0 >= i14) {
            int iM12730j0 = m12730j0(iM12675H0);
            int[] iArr = this.groups;
            C53469m2.m167531Y(iArr, iM12730j0, C53469m2.m167515I(iArr, iM12730j0) - iM12736m0);
            if (z14) {
                if (C53469m2.m167520N(this.groups, iM12730j0)) {
                    z14 = false;
                } else {
                    int[] iArr2 = this.groups;
                    C53469m2.m167534a0(iArr2, iM12730j0, C53469m2.m167523Q(iArr2, iM12730j0) - iM12671F0);
                }
            }
            iM12675H0 = m12675H0(iM12675H0);
        }
        if (z14) {
            C3049b.m12470Q(this.nodeCount >= iM12671F0);
            this.nodeCount -= iM12671F0;
        }
        return listM12763c;
    }

    /* renamed from: D */
    public final void m12666D(int amount) {
        boolean z14 = false;
        if (!(amount >= 0)) {
            C3049b.m12491s("Cannot seek backwards");
        }
        if (!(this.insertCount <= 0)) {
            C53476o1.m167580b("Cannot call seek() while inserting");
        }
        if (amount == 0) {
            return;
        }
        int i14 = this.currentGroup + amount;
        if (i14 >= this.parent && i14 <= this.currentGroupEnd) {
            z14 = true;
        }
        if (!z14) {
            C3049b.m12491s("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')');
        }
        this.currentGroup = i14;
        int iM12692Q = m12692Q(this.groups, m12730j0(i14));
        this.currentSlot = iM12692Q;
        this.currentSlotEnd = iM12692Q;
    }

    /* renamed from: D0 */
    public final Object m12667D0(int index) {
        int iM12730j0 = m12730j0(index);
        if (C53469m2.m167520N(this.groups, iM12730j0)) {
            return this.slots[m12694R(m12673G0(this.groups, iM12730j0))];
        }
        return null;
    }

    @NotNull
    /* renamed from: E */
    public final C53417c m12668E(int index) {
        ArrayList<C53417c> arrayList = this.anchors;
        int iM167527U = C53469m2.m167527U(arrayList, index, m12722f0());
        if (iM167527U >= 0) {
            return arrayList.get(iM167527U);
        }
        if (index > this.groupGapStart) {
            index = -(m12722f0() - index);
        }
        C53417c c53417c = new C53417c(index);
        arrayList.add(-(iM167527U + 1), c53417c);
        return c53417c;
    }

    /* renamed from: E0 */
    public final Object m12669E0(@NotNull C53417c anchor) {
        return m12667D0(anchor.m167377e(this));
    }

    /* renamed from: F */
    public final int m12670F(@NotNull C53417c anchor) {
        int iM167373a = anchor.getLocation();
        return iM167373a < 0 ? m12722f0() + iM167373a : iM167373a;
    }

    /* renamed from: F0 */
    public final int m12671F0(int index) {
        return C53469m2.m167523Q(this.groups, m12730j0(index));
    }

    /* renamed from: G */
    public final void m12672G(@NotNull C53417c anchor, Object value) {
        if (!(this.insertCount == 0)) {
            C3049b.m12491s("Can only append a slot if not current inserting");
        }
        int i14 = this.currentSlot;
        int i15 = this.currentSlotEnd;
        int iM12670F = m12670F(anchor);
        int iM12692Q = m12692Q(this.groups, m12730j0(iM12670F + 1));
        this.currentSlot = iM12692Q;
        this.currentSlotEnd = iM12692Q;
        m12746r0(1, iM12670F);
        if (i14 >= iM12692Q) {
            i14++;
            i15++;
        }
        this.slots[iM12692Q] = value;
        this.currentSlot = i14;
        this.currentSlotEnd = i15;
    }

    /* renamed from: G0 */
    public final int m12673G0(int[] iArr, int i14) {
        return m12692Q(iArr, i14);
    }

    /* renamed from: H */
    public final int m12674H(int[] iArr, int i14) {
        return m12692Q(iArr, i14) + C53469m2.m167511E(C53469m2.m167514H(iArr, i14) >> 29);
    }

    /* renamed from: H0 */
    public final int m12675H0(int index) {
        return m12677I0(this.groups, index);
    }

    /* renamed from: I */
    public final void m12676I() {
        int i14 = this.insertCount;
        this.insertCount = i14 + 1;
        if (i14 == 0) {
            m12699T0();
        }
    }

    /* renamed from: I0 */
    public final int m12677I0(int[] iArr, int i14) {
        return m12679J0(C53469m2.m167526T(iArr, m12730j0(i14)));
    }

    /* renamed from: J */
    public final boolean m12678J(int group) {
        int iM12736m0 = group + 1;
        int iM12736m02 = group + m12736m0(group);
        while (iM12736m0 < iM12736m02) {
            if (C53469m2.m167509C(this.groups, m12730j0(iM12736m0))) {
                return true;
            }
            iM12736m0 += m12736m0(iM12736m0);
        }
        return false;
    }

    /* renamed from: J0 */
    public final int m12679J0(int index) {
        return index > -2 ? index : (m12722f0() + index) - (-2);
    }

    /* renamed from: K */
    public final void m12680K() {
        int i14 = this.slotsGapStart;
        ArraysKt___ArraysJvmKt.m123164v(this.slots, null, i14, this.slotsGapLen + i14);
    }

    /* renamed from: K0 */
    public final int m12681K0(int index, int gapStart) {
        return index < gapStart ? index : -((m12722f0() - index) + 2);
    }

    /* renamed from: L */
    public final void m12682L(boolean normalClose) {
        this.closed = true;
        if (normalClose && this.startStack.m167480d()) {
            m12761z0(m12722f0());
            m12664B0(this.slots.length - this.slotsGapLen, this.groupGapStart);
            m12680K();
            m12685M0();
        }
        this.table.m12623n(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap, this.calledByMap);
    }

    /* renamed from: L0 */
    public final Object m12683L0(Object value) {
        Object objM12707X0 = m12707X0();
        m12705W0(value);
        return objM12707X0;
    }

    /* renamed from: M */
    public final boolean m12684M(int group) {
        return group >= 0 && C53469m2.m167509C(this.groups, m12730j0(group));
    }

    /* renamed from: M0 */
    public final void m12685M0() {
        C53488r1 c53488r1 = this.pendingRecalculateMarks;
        if (c53488r1 != null) {
            while (c53488r1.m167606b()) {
                m12751t1(c53488r1.m167608d(), c53488r1);
            }
        }
    }

    /* renamed from: N */
    public final boolean m12686N(int group) {
        return group >= 0 && C53469m2.m167510D(this.groups, m12730j0(group));
    }

    /* renamed from: N0 */
    public final boolean m12687N0(int gapStart, int size, HashMap<C53417c, C53458k0> sourceInformationMap) {
        int i14 = size + gapStart;
        int iM167522P = C53469m2.m167522P(this.anchors, i14, m12708Y() - this.groupGapLen);
        if (iM167522P >= this.anchors.size()) {
            iM167522P--;
        }
        int i15 = iM167522P + 1;
        int i16 = 0;
        while (iM167522P >= 0) {
            C53417c c53417c = this.anchors.get(iM167522P);
            int iM12670F = m12670F(c53417c);
            if (iM12670F < gapStart) {
                break;
            }
            if (iM12670F < i14) {
                c53417c.m167375c(Integer.MIN_VALUE);
                if (sourceInformationMap != null) {
                    sourceInformationMap.remove(c53417c);
                }
                if (i16 == 0) {
                    i16 = iM167522P + 1;
                }
                i15 = iM167522P;
            }
            iM167522P--;
        }
        boolean z14 = i15 < i16;
        if (z14) {
            this.anchors.subList(i15, i16).clear();
        }
        return z14;
    }

    /* renamed from: O */
    public final int m12688O(int anchor, int gapLen, int capacity) {
        return anchor < 0 ? (capacity - gapLen) + anchor + 1 : anchor;
    }

    /* renamed from: O0 */
    public final boolean m12689O0() {
        C53417c c53417cM12741o1;
        if (!(this.insertCount == 0)) {
            C3049b.m12491s("Cannot remove group while inserting");
        }
        int i14 = this.currentGroup;
        int i15 = this.currentSlot;
        int iM12692Q = m12692Q(this.groups, m12730j0(i14));
        int iM12709Y0 = m12709Y0();
        C53458k0 c53458k0M12727h1 = m12727h1(this.parent);
        if (c53458k0M12727h1 != null && (c53417cM12741o1 = m12741o1(i14)) != null) {
            c53458k0M12727h1.m167468g(c53417cM12741o1);
        }
        C53488r1 c53488r1 = this.pendingRecalculateMarks;
        if (c53488r1 != null) {
            while (c53488r1.m167606b() && c53488r1.m167607c() >= i14) {
                c53488r1.m167608d();
            }
        }
        boolean zM12691P0 = m12691P0(i14, this.currentGroup - i14);
        m12693Q0(iM12692Q, this.currentSlot - iM12692Q, i14 - 1);
        this.currentGroup = i14;
        this.currentSlot = i15;
        this.nodeCount -= iM12709Y0;
        return zM12691P0;
    }

    /* renamed from: P */
    public final int m12690P(int index) {
        return m12692Q(this.groups, m12730j0(index));
    }

    /* renamed from: P0 */
    public final boolean m12691P0(int start, int len) {
        if (len > 0) {
            ArrayList<C53417c> arrayList = this.anchors;
            m12761z0(start);
            zM12687N0 = arrayList.isEmpty() ? false : m12687N0(start, len, this.sourceInformationMap);
            this.groupGapStart = start;
            this.groupGapLen += len;
            int i14 = this.slotsGapOwner;
            if (i14 > start) {
                this.slotsGapOwner = Math.max(start, i14 - len);
            }
            int i15 = this.currentGroupEnd;
            if (i15 >= this.groupGapStart) {
                this.currentGroupEnd = i15 - len;
            }
            int i16 = this.parent;
            if (m12686N(i16)) {
                m12749s1(i16);
            }
        }
        return zM12687N0;
    }

    /* renamed from: Q */
    public final int m12692Q(int[] iArr, int i14) {
        return i14 >= m12708Y() ? this.slots.length - this.slotsGapLen : m12688O(C53469m2.m167512F(iArr, i14), this.slotsGapLen, this.slots.length);
    }

    /* renamed from: Q0 */
    public final void m12693Q0(int start, int len, int group) {
        if (len > 0) {
            int i14 = this.slotsGapLen;
            int i15 = start + len;
            m12664B0(i15, group);
            this.slotsGapStart = start;
            this.slotsGapLen = i14 + len;
            ArraysKt___ArraysJvmKt.m123164v(this.slots, null, start, i15);
            int i16 = this.currentSlotEnd;
            if (i16 >= start) {
                this.currentSlotEnd = i16 - len;
            }
        }
    }

    /* renamed from: R */
    public final int m12694R(int dataIndex) {
        return dataIndex < this.slotsGapStart ? dataIndex : dataIndex + this.slotsGapLen;
    }

    /* renamed from: R0 */
    public final void m12695R0() {
        if (!(this.insertCount == 0)) {
            C3049b.m12491s("Cannot reset when inserting");
        }
        m12685M0();
        this.currentGroup = 0;
        this.currentGroupEnd = m12708Y() - this.groupGapLen;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
        this.nodeCount = 0;
    }

    /* renamed from: S */
    public final int m12696S(int index, int gapStart, int gapLen, int capacity) {
        return index > gapStart ? -(((capacity - gapLen) - index) + 1) : index;
    }

    /* renamed from: S0 */
    public final int m12697S0() {
        int iM12708Y = (m12708Y() - this.groupGapLen) - this.endStack.m167485i();
        this.currentGroupEnd = iM12708Y;
        return iM12708Y;
    }

    /* renamed from: T */
    public final int m12698T() {
        C1764l0<Object> c1764l0M6180c;
        boolean z14 = this.insertCount > 0;
        int i14 = this.currentGroup;
        int i15 = this.currentGroupEnd;
        int i16 = this.parent;
        int iM12730j0 = m12730j0(i16);
        int i17 = this.nodeCount;
        int i18 = i14 - i16;
        boolean zM167520N = C53469m2.m167520N(this.groups, iM12730j0);
        if (z14) {
            C1750e0<C1764l0<Object>> c1750e0 = this.deferredSlotWrites;
            if (c1750e0 != null && (c1764l0M6180c = c1750e0.m6180c(i16)) != null) {
                Object[] objArr = c1764l0M6180c.content;
                int i19 = c1764l0M6180c._size;
                for (int i24 = 0; i24 < i19; i24++) {
                    m12683L0(objArr[i24]);
                }
                c1750e0.m6047q(i16);
            }
            C53469m2.m167531Y(this.groups, iM12730j0, i18);
            C53469m2.m167534a0(this.groups, iM12730j0, i17);
            this.nodeCount = this.nodeCountStack.m167485i() + (zM167520N ? 1 : i17);
            int iM12677I0 = m12677I0(this.groups, i16);
            this.parent = iM12677I0;
            int iM12722f0 = iM12677I0 < 0 ? m12722f0() : m12730j0(iM12677I0 + 1);
            int iM12692Q = iM12722f0 >= 0 ? m12692Q(this.groups, iM12722f0) : 0;
            this.currentSlot = iM12692Q;
            this.currentSlotEnd = iM12692Q;
            return i17;
        }
        if (!(i14 == i15)) {
            C3049b.m12491s("Expected to be at the end of a group");
        }
        int iM167515I = C53469m2.m167515I(this.groups, iM12730j0);
        int iM167523Q = C53469m2.m167523Q(this.groups, iM12730j0);
        C53469m2.m167531Y(this.groups, iM12730j0, i18);
        C53469m2.m167534a0(this.groups, iM12730j0, i17);
        int iM167485i = this.startStack.m167485i();
        m12697S0();
        this.parent = iM167485i;
        int iM12677I02 = m12677I0(this.groups, i16);
        int iM167485i2 = this.nodeCountStack.m167485i();
        this.nodeCount = iM167485i2;
        if (iM12677I02 == iM167485i) {
            this.nodeCount = iM167485i2 + (zM167520N ? 0 : i17 - iM167523Q);
            return i17;
        }
        int i25 = i18 - iM167515I;
        int i26 = zM167520N ? 0 : i17 - iM167523Q;
        if (i25 != 0 || i26 != 0) {
            while (iM12677I02 != 0 && iM12677I02 != iM167485i && (i26 != 0 || i25 != 0)) {
                int iM12730j02 = m12730j0(iM12677I02);
                if (i25 != 0) {
                    C53469m2.m167531Y(this.groups, iM12730j02, C53469m2.m167515I(this.groups, iM12730j02) + i25);
                }
                if (i26 != 0) {
                    int[] iArr = this.groups;
                    C53469m2.m167534a0(iArr, iM12730j02, C53469m2.m167523Q(iArr, iM12730j02) + i26);
                }
                if (C53469m2.m167520N(this.groups, iM12730j02)) {
                    i26 = 0;
                }
                iM12677I02 = m12677I0(this.groups, iM12677I02);
            }
        }
        this.nodeCount += i26;
        return i17;
    }

    /* renamed from: T0 */
    public final void m12699T0() {
        this.endStack.m167486j((m12708Y() - this.groupGapLen) - this.currentGroupEnd);
    }

    /* renamed from: U */
    public final void m12700U() {
        if (!(this.insertCount > 0)) {
            C53476o1.m167580b("Unbalanced begin/end insert");
        }
        int i14 = this.insertCount - 1;
        this.insertCount = i14;
        if (i14 == 0) {
            if (!(this.nodeCountStack.getTos() == this.startStack.getTos())) {
                C3049b.m12491s("startGroup/endGroup mismatch while inserting");
            }
            m12697S0();
        }
    }

    /* renamed from: U0 */
    public final Object m12701U0(int group, int index, Object value) {
        int iM12694R = m12694R(m12719d1(group, index));
        Object[] objArr = this.slots;
        Object obj = objArr[iM12694R];
        objArr[iM12694R] = value;
        return obj;
    }

    /* renamed from: V */
    public final void m12702V(int index) {
        boolean z14 = false;
        if (!(this.insertCount <= 0)) {
            C3049b.m12491s("Cannot call ensureStarted() while inserting");
        }
        int i14 = this.parent;
        if (i14 != index) {
            if (index >= i14 && index < this.currentGroupEnd) {
                z14 = true;
            }
            if (!z14) {
                C3049b.m12491s("Started group at " + index + " must be a subgroup of the group at " + i14);
            }
            int i15 = this.currentGroup;
            int i16 = this.currentSlot;
            int i17 = this.currentSlotEnd;
            this.currentGroup = index;
            m12731j1();
            this.currentGroup = i15;
            this.currentSlot = i16;
            this.currentSlotEnd = i17;
        }
    }

    /* renamed from: V0 */
    public final Object m12703V0(int index, Object value) {
        return m12701U0(this.currentGroup, index, value);
    }

    /* renamed from: W */
    public final void m12704W(@NotNull C53417c anchor) {
        m12702V(anchor.m167377e(this));
    }

    /* renamed from: W0 */
    public final void m12705W0(Object value) {
        if (!(this.currentSlot <= this.currentSlotEnd)) {
            C3049b.m12491s("Writing to an invalid slot");
        }
        this.slots[m12694R(this.currentSlot - 1)] = value;
    }

    /* renamed from: X */
    public final void m12706X(int parent, int endGroup, int firstChild) {
        int iM12681K0 = m12681K0(parent, this.groupGapStart);
        while (firstChild < endGroup) {
            C53469m2.m167536b0(this.groups, m12730j0(firstChild), iM12681K0);
            int iM167515I = C53469m2.m167515I(this.groups, m12730j0(firstChild)) + firstChild;
            m12706X(firstChild, iM167515I, firstChild + 1);
            firstChild = iM167515I;
        }
    }

    /* renamed from: X0 */
    public final Object m12707X0() {
        if (this.insertCount > 0) {
            m12746r0(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i14 = this.currentSlot;
        this.currentSlot = i14 + 1;
        return objArr[m12694R(i14)];
    }

    /* renamed from: Y */
    public final int m12708Y() {
        return this.groups.length / 5;
    }

    /* renamed from: Y0 */
    public final int m12709Y0() {
        int iM12730j0 = m12730j0(this.currentGroup);
        int iM167515I = this.currentGroup + C53469m2.m167515I(this.groups, iM12730j0);
        this.currentGroup = iM167515I;
        this.currentSlot = m12692Q(this.groups, m12730j0(iM167515I));
        if (C53469m2.m167520N(this.groups, iM12730j0)) {
            return 1;
        }
        return C53469m2.m167523Q(this.groups, iM12730j0);
    }

    /* renamed from: Z, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* renamed from: Z0 */
    public final void m12711Z0() {
        int i14 = this.currentGroupEnd;
        this.currentGroup = i14;
        this.currentSlot = m12692Q(this.groups, m12730j0(i14));
    }

    /* renamed from: a0 */
    public final boolean m12712a0() {
        return this.calledByMap != null;
    }

    /* renamed from: a1 */
    public final Object m12713a1(int groupIndex, int index) {
        int iM12717c1 = m12717c1(this.groups, m12730j0(groupIndex));
        int iM12692Q = m12692Q(this.groups, m12730j0(groupIndex + 1));
        int i14 = index + iM12717c1;
        if (iM12717c1 > i14 || i14 >= iM12692Q) {
            return InterfaceC3048a.INSTANCE.m12453a();
        }
        return this.slots[m12694R(i14)];
    }

    /* renamed from: b0 */
    public final boolean m12714b0() {
        return this.sourceInformationMap != null;
    }

    /* renamed from: b1 */
    public final Object m12715b1(@NotNull C53417c anchor, int index) {
        return m12713a1(m12670F(anchor), index);
    }

    /* renamed from: c0, reason: from getter */
    public final int getCurrentGroup() {
        return this.currentGroup;
    }

    /* renamed from: c1 */
    public final int m12717c1(int[] iArr, int i14) {
        return i14 >= m12708Y() ? this.slots.length - this.slotsGapLen : m12688O(C53469m2.m167528V(iArr, i14), this.slotsGapLen, this.slots.length);
    }

    /* renamed from: d0, reason: from getter */
    public final int getCurrentGroupEnd() {
        return this.currentGroupEnd;
    }

    /* renamed from: d1 */
    public final int m12719d1(int group, int index) {
        int iM12717c1 = m12717c1(this.groups, m12730j0(group));
        int i14 = iM12717c1 + index;
        if (!(i14 >= iM12717c1 && i14 < m12692Q(this.groups, m12730j0(group + 1)))) {
            C3049b.m12491s("Write to an invalid slot index " + index + " for group " + group);
        }
        return i14;
    }

    /* renamed from: e0, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    /* renamed from: e1 */
    public final int m12721e1(int groupIndex) {
        return m12692Q(this.groups, m12730j0(groupIndex + m12736m0(groupIndex)));
    }

    /* renamed from: f0 */
    public final int m12722f0() {
        return m12708Y() - this.groupGapLen;
    }

    /* renamed from: f1 */
    public final int m12723f1(int groupIndex) {
        return m12692Q(this.groups, m12730j0(groupIndex + 1));
    }

    /* renamed from: g0 */
    public final int m12724g0() {
        return this.slots.length - this.slotsGapLen;
    }

    /* renamed from: g1 */
    public final int m12725g1(int groupIndex) {
        return m12717c1(this.groups, m12730j0(groupIndex));
    }

    @NotNull
    /* renamed from: h0, reason: from getter */
    public final C3056i getTable() {
        return this.table;
    }

    /* renamed from: h1 */
    public final C53458k0 m12727h1(int group) {
        C53417c c53417cM12741o1;
        HashMap<C53417c, C53458k0> map = this.sourceInformationMap;
        if (map == null || (c53417cM12741o1 = m12741o1(group)) == null) {
            return null;
        }
        return map.get(c53417cM12741o1);
    }

    /* renamed from: i0 */
    public final Object m12728i0(int index) {
        int iM12730j0 = m12730j0(index);
        return C53469m2.m167516J(this.groups, iM12730j0) ? this.slots[m12674H(this.groups, iM12730j0)] : InterfaceC3048a.INSTANCE.m12453a();
    }

    /* renamed from: i1 */
    public final void m12729i1(int key, Object objectKey, Object aux) {
        m12735l1(key, objectKey, false, aux);
    }

    /* renamed from: j0 */
    public final int m12730j0(int index) {
        return index < this.groupGapStart ? index : index + this.groupGapLen;
    }

    /* renamed from: j1 */
    public final void m12731j1() {
        if (!(this.insertCount == 0)) {
            C3049b.m12491s("Key must be supplied when inserting");
        }
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        m12735l1(0, companion.m12453a(), false, companion.m12453a());
    }

    /* renamed from: k0 */
    public final int m12732k0(int index) {
        return C53469m2.m167521O(this.groups, m12730j0(index));
    }

    /* renamed from: k1 */
    public final void m12733k1(int key, Object dataKey) {
        m12735l1(key, dataKey, false, InterfaceC3048a.INSTANCE.m12453a());
    }

    /* renamed from: l0 */
    public final Object m12734l0(int index) {
        int iM12730j0 = m12730j0(index);
        if (C53469m2.m167518L(this.groups, iM12730j0)) {
            return this.slots[C53469m2.m167525S(this.groups, iM12730j0)];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* renamed from: l1 */
    public final void m12735l1(int key, Object objectKey, boolean isNode, Object aux) {
        int iM167515I;
        C53458k0 c53458k0M12727h1;
        int i14 = this.parent;
        Object[] objArr = this.insertCount > 0;
        this.nodeCountStack.m167486j(this.nodeCount);
        if (objArr == true) {
            int i15 = this.currentGroup;
            int iM12692Q = m12692Q(this.groups, m12730j0(i15));
            m12744q0(1);
            this.currentSlot = iM12692Q;
            this.currentSlotEnd = iM12692Q;
            int iM12730j0 = m12730j0(i15);
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            ?? r122 = objectKey != companion.m12453a() ? 1 : 0;
            ?? r132 = (isNode || aux == companion.m12453a()) ? 0 : 1;
            int iM12696S = m12696S(iM12692Q, this.slotsGapStart, this.slotsGapLen, this.slots.length);
            if (iM12696S >= 0 && this.slotsGapOwner < i15) {
                iM12696S = -(((this.slots.length - this.slotsGapLen) - iM12696S) + 1);
            }
            C53469m2.m167519M(this.groups, iM12730j0, key, isNode, r122, r132, this.parent, iM12696S);
            int i16 = (isNode ? 1 : 0) + r122 + r132;
            if (i16 > 0) {
                m12746r0(i16, i15);
                Object[] objArr2 = this.slots;
                int i17 = this.currentSlot;
                if (isNode) {
                    objArr2[i17] = aux;
                    i17++;
                }
                if (r122 != 0) {
                    objArr2[i17] = objectKey;
                    i17++;
                }
                if (r132 != 0) {
                    objArr2[i17] = aux;
                    i17++;
                }
                this.currentSlot = i17;
            }
            this.nodeCount = 0;
            iM167515I = i15 + 1;
            this.parent = i15;
            this.currentGroup = iM167515I;
            if (i14 >= 0 && (c53458k0M12727h1 = m12727h1(i14)) != null) {
                c53458k0M12727h1.m167470i(this, i15);
            }
        } else {
            this.startStack.m167486j(i14);
            m12699T0();
            int i18 = this.currentGroup;
            int iM12730j02 = m12730j0(i18);
            if (!Intrinsics.m123810e(aux, InterfaceC3048a.INSTANCE.m12453a())) {
                if (isNode) {
                    m12754v1(aux);
                } else {
                    m12747r1(aux);
                }
            }
            this.currentSlot = m12717c1(this.groups, iM12730j02);
            this.currentSlotEnd = m12692Q(this.groups, m12730j0(this.currentGroup + 1));
            this.nodeCount = C53469m2.m167523Q(this.groups, iM12730j02);
            this.parent = i18;
            this.currentGroup = i18 + 1;
            iM167515I = i18 + C53469m2.m167515I(this.groups, iM12730j02);
        }
        this.currentGroupEnd = iM167515I;
    }

    /* renamed from: m0 */
    public final int m12736m0(int index) {
        return C53469m2.m167515I(this.groups, m12730j0(index));
    }

    /* renamed from: m1 */
    public final void m12737m1(int key, Object objectKey) {
        m12735l1(key, objectKey, true, InterfaceC3048a.INSTANCE.m12453a());
    }

    /* renamed from: n0 */
    public final boolean m12738n0(int index) {
        return m12740o0(index, this.currentGroup);
    }

    /* renamed from: n1 */
    public final void m12739n1(int count) {
        C3049b.m12470Q(count > 0);
        int i14 = this.parent;
        int iM12717c1 = m12717c1(this.groups, m12730j0(i14));
        int iM12692Q = m12692Q(this.groups, m12730j0(i14 + 1)) - count;
        C3049b.m12470Q(iM12692Q >= iM12717c1);
        m12693Q0(iM12692Q, count, i14);
        int i15 = this.currentSlot;
        if (i15 >= iM12717c1) {
            this.currentSlot = i15 - count;
        }
    }

    /* renamed from: o0 */
    public final boolean m12740o0(int index, int group) {
        int iM167479c;
        int iM12708Y;
        if (group == this.parent) {
            iM12708Y = this.currentGroupEnd;
        } else if (group <= this.startStack.m167484h(0) && (iM167479c = this.startStack.m167479c(group)) >= 0) {
            iM12708Y = (m12708Y() - this.groupGapLen) - this.endStack.m167482f(iM167479c);
        } else {
            int iM12736m0 = m12736m0(group);
            iM12708Y = iM12736m0 + group;
        }
        return index > group && index < iM12708Y;
    }

    /* renamed from: o1 */
    public final C53417c m12741o1(int group) {
        if (group < 0 || group >= m12722f0()) {
            return null;
        }
        return C53469m2.m167513G(this.anchors, group, m12722f0());
    }

    /* renamed from: p0 */
    public final boolean m12742p0(int index) {
        int i14 = this.parent;
        if (index <= i14 || index >= this.currentGroupEnd) {
            return i14 == 0 && index == 0;
        }
        return true;
    }

    /* renamed from: p1 */
    public final Object m12743p1(Object value) {
        if (this.insertCount <= 0 || this.currentSlot == this.slotsGapStart) {
            return m12683L0(value);
        }
        C1750e0<C1764l0<Object>> c1750e0 = this.deferredSlotWrites;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i14 = 1;
        int i15 = 0;
        if (c1750e0 == null) {
            c1750e0 = new C1750e0<>(i15, i14, defaultConstructorMarker);
        }
        this.deferredSlotWrites = c1750e0;
        int i16 = this.parent;
        C1764l0<Object> c1764l0M6180c = c1750e0.m6180c(i16);
        if (c1764l0M6180c == null) {
            c1764l0M6180c = new C1764l0<>(i15, i14, defaultConstructorMarker);
            c1750e0.m6050t(i16, c1764l0M6180c);
        }
        c1764l0M6180c.m6144e(value);
        return InterfaceC3048a.INSTANCE.m12453a();
    }

    /* renamed from: q0 */
    public final void m12744q0(int size) {
        if (size > 0) {
            int i14 = this.currentGroup;
            m12761z0(i14);
            int i15 = this.groupGapStart;
            int i16 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i17 = length - i16;
            if (i16 < size) {
                int iMax = Math.max(Math.max(length * 2, i17 + size), 32);
                int[] iArr2 = new int[iMax * 5];
                int i18 = iMax - i17;
                ArraysKt___ArraysJvmKt.m123152j(iArr, iArr2, 0, 0, i15 * 5);
                ArraysKt___ArraysJvmKt.m123152j(iArr, iArr2, (i15 + i18) * 5, (i16 + i15) * 5, length * 5);
                this.groups = iArr2;
                i16 = i18;
            }
            int i19 = this.currentGroupEnd;
            if (i19 >= i15) {
                this.currentGroupEnd = i19 + size;
            }
            int i24 = i15 + size;
            this.groupGapStart = i24;
            this.groupGapLen = i16 - size;
            int iM12696S = m12696S(i17 > 0 ? m12690P(i14 + size) : 0, this.slotsGapOwner >= i15 ? this.slotsGapStart : 0, this.slotsGapLen, this.slots.length);
            for (int i25 = i15; i25 < i24; i25++) {
                C53469m2.m167530X(this.groups, i25, iM12696S);
            }
            int i26 = this.slotsGapOwner;
            if (i26 >= i15) {
                this.slotsGapOwner = i26 + size;
            }
        }
    }

    /* renamed from: q1 */
    public final void m12745q1(int previousGapStart, int newGapStart) {
        C53417c c53417c;
        int iM167373a;
        C53417c c53417c2;
        int iM167373a2;
        int i14;
        int iM12708Y = m12708Y() - this.groupGapLen;
        if (previousGapStart >= newGapStart) {
            for (int iM167522P = C53469m2.m167522P(this.anchors, newGapStart, iM12708Y); iM167522P < this.anchors.size() && (iM167373a = (c53417c = this.anchors.get(iM167522P)).getLocation()) >= 0; iM167522P++) {
                c53417c.m167375c(-(iM12708Y - iM167373a));
            }
            return;
        }
        for (int iM167522P2 = C53469m2.m167522P(this.anchors, previousGapStart, iM12708Y); iM167522P2 < this.anchors.size() && (iM167373a2 = (c53417c2 = this.anchors.get(iM167522P2)).getLocation()) < 0 && (i14 = iM167373a2 + iM12708Y) < newGapStart; iM167522P2++) {
            c53417c2.m167375c(i14);
        }
    }

    /* renamed from: r0 */
    public final void m12746r0(int size, int group) {
        if (size > 0) {
            m12664B0(this.currentSlot, group);
            int i14 = this.slotsGapStart;
            int i15 = this.slotsGapLen;
            if (i15 < size) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i16 = length - i15;
                int iMax = Math.max(Math.max(length * 2, i16 + size), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i17 = 0; i17 < iMax; i17++) {
                    objArr2[i17] = null;
                }
                int i18 = iMax - i16;
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, 0, 0, i14);
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr2, i14 + i18, i15 + i14, length);
                this.slots = objArr2;
                i15 = i18;
            }
            int i19 = this.currentSlotEnd;
            if (i19 >= i14) {
                this.currentSlotEnd = i19 + size;
            }
            this.slotsGapStart = i14 + size;
            this.slotsGapLen = i15 - size;
        }
    }

    /* renamed from: r1 */
    public final void m12747r1(Object value) {
        int iM12730j0 = m12730j0(this.currentGroup);
        if (!C53469m2.m167516J(this.groups, iM12730j0)) {
            C3049b.m12491s("Updating the data of a group that was not created with a data slot");
        }
        this.slots[m12694R(m12674H(this.groups, iM12730j0))] = value;
    }

    /* renamed from: s0 */
    public final boolean m12748s0() {
        int i14 = this.currentGroup;
        return i14 < this.currentGroupEnd && C53469m2.m167520N(this.groups, m12730j0(i14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s1 */
    public final void m12749s1(int group) {
        if (group >= 0) {
            C53488r1 c53488r1 = this.pendingRecalculateMarks;
            if (c53488r1 == null) {
                c53488r1 = new C53488r1(null, 1, 0 == true ? 1 : 0);
                this.pendingRecalculateMarks = c53488r1;
            }
            c53488r1.m167605a(group);
        }
    }

    /* renamed from: t0 */
    public final boolean m12750t0(int index) {
        return C53469m2.m167520N(this.groups, m12730j0(index));
    }

    /* renamed from: t1 */
    public final void m12751t1(int group, C53488r1 set) {
        int iM12730j0 = m12730j0(group);
        boolean zM12678J = m12678J(group);
        if (C53469m2.m167510D(this.groups, iM12730j0) != zM12678J) {
            C53469m2.m167529W(this.groups, iM12730j0, zM12678J);
            int iM12675H0 = m12675H0(group);
            if (iM12675H0 >= 0) {
                set.m167605a(iM12675H0);
            }
        }
    }

    @NotNull
    public String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + m12722f0() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    /* renamed from: u0 */
    public final void m12752u0(int group) {
        int iM12730j0 = m12730j0(group);
        if (C53469m2.m167517K(this.groups, iM12730j0)) {
            return;
        }
        C53469m2.m167532Z(this.groups, iM12730j0, true);
        if (C53469m2.m167510D(this.groups, iM12730j0)) {
            return;
        }
        m12749s1(m12675H0(group));
    }

    /* renamed from: u1 */
    public final void m12753u1(int[] iArr, int i14, int i15) {
        C53469m2.m167530X(iArr, i14, m12696S(i15, this.slotsGapStart, this.slotsGapLen, this.slots.length));
    }

    /* renamed from: v1 */
    public final void m12754v1(Object value) {
        m12758x1(this.currentGroup, value);
    }

    /* renamed from: w0 */
    public final void m12755w0(int originalLocation, int newLocation, int size) {
        C53417c c53417c;
        int iM12670F;
        int i14 = size + originalLocation;
        int iM12722f0 = m12722f0();
        int iM167522P = C53469m2.m167522P(this.anchors, originalLocation, iM12722f0);
        ArrayList arrayList = new ArrayList();
        if (iM167522P >= 0) {
            while (iM167522P < this.anchors.size() && (iM12670F = m12670F((c53417c = this.anchors.get(iM167522P)))) >= originalLocation && iM12670F < i14) {
                arrayList.add(c53417c);
                this.anchors.remove(iM167522P);
            }
        }
        int i15 = newLocation - originalLocation;
        int size2 = arrayList.size();
        for (int i16 = 0; i16 < size2; i16++) {
            C53417c c53417c2 = (C53417c) arrayList.get(i16);
            int iM12670F2 = m12670F(c53417c2) + i15;
            if (iM12670F2 >= this.groupGapStart) {
                c53417c2.m167375c(-(iM12722f0 - iM12670F2));
            } else {
                c53417c2.m167375c(iM12670F2);
            }
            this.anchors.add(C53469m2.m167522P(this.anchors, iM12670F2, iM12722f0), c53417c2);
        }
    }

    /* renamed from: w1 */
    public final void m12756w1(@NotNull C53417c anchor, Object value) {
        m12758x1(anchor.m167377e(this), value);
    }

    @NotNull
    /* renamed from: x0 */
    public final List<C53417c> m12757x0(@NotNull C3056i table, int index, boolean removeSourceGroup) {
        C3049b.m12470Q(this.insertCount > 0);
        if (index != 0 || this.currentGroup != 0 || this.table.getGroupsSize() != 0 || C53469m2.m167515I(table.getGroups(), index) != table.getGroupsSize()) {
            SlotWriter slotWriterM12614F = table.m12614F();
            try {
                List<C53417c> listM12764b = INSTANCE.m12764b(slotWriterM12614F, index, this, true, true, removeSourceGroup);
                slotWriterM12614F.m12682L(true);
                return listM12764b;
            } catch (Throwable th4) {
                slotWriterM12614F.m12682L(false);
                throw th4;
            }
        }
        int[] iArr = this.groups;
        Object[] objArr = this.slots;
        ArrayList<C53417c> arrayList = this.anchors;
        HashMap<C53417c, C53458k0> map = this.sourceInformationMap;
        C1750e0<C1752f0> c1750e0 = this.calledByMap;
        int[] iArrM12629u = table.getGroups();
        int iM12630v = table.getGroupsSize();
        Object[] objArrM12631w = table.getSlots();
        int iM12632y = table.getSlotsSize();
        HashMap<C53417c, C53458k0> mapM12609A = table.m12609A();
        C1750e0<C1752f0> c1750e0M12628t = table.m12628t();
        this.groups = iArrM12629u;
        this.slots = objArrM12631w;
        this.anchors = table.m12627s();
        this.groupGapStart = iM12630v;
        this.groupGapLen = (iArrM12629u.length / 5) - iM12630v;
        this.slotsGapStart = iM12632y;
        this.slotsGapLen = objArrM12631w.length - iM12632y;
        this.slotsGapOwner = iM12630v;
        this.sourceInformationMap = mapM12609A;
        this.calledByMap = c1750e0M12628t;
        table.m12616H(iArr, 0, objArr, 0, arrayList, map, c1750e0);
        return this.anchors;
    }

    /* renamed from: x1 */
    public final void m12758x1(int index, Object value) {
        int iM12730j0 = m12730j0(index);
        int[] iArr = this.groups;
        if (!(iM12730j0 < iArr.length && C53469m2.m167520N(iArr, iM12730j0))) {
            C3049b.m12491s("Updating the node of a group at " + index + " that was not created with as a node group");
        }
        this.slots[m12694R(m12673G0(this.groups, iM12730j0))] = value;
    }

    /* renamed from: y0 */
    public final void m12759y0(int offset) {
        boolean z14 = true;
        if (!(this.insertCount == 0)) {
            C3049b.m12491s("Cannot move a group while inserting");
        }
        if (!(offset >= 0)) {
            C3049b.m12491s("Parameter offset is out of bounds");
        }
        if (offset == 0) {
            return;
        }
        int i14 = this.currentGroup;
        int i15 = this.parent;
        int i16 = this.currentGroupEnd;
        int iM167515I = i14;
        for (int i17 = offset; i17 > 0; i17--) {
            iM167515I += C53469m2.m167515I(this.groups, m12730j0(iM167515I));
            if (!(iM167515I <= i16)) {
                C3049b.m12491s("Parameter offset is out of bounds");
            }
        }
        int iM167515I2 = C53469m2.m167515I(this.groups, m12730j0(iM167515I));
        int iM12692Q = m12692Q(this.groups, m12730j0(this.currentGroup));
        int iM12692Q2 = m12692Q(this.groups, m12730j0(iM167515I));
        int i18 = iM167515I + iM167515I2;
        int iM12692Q3 = m12692Q(this.groups, m12730j0(i18));
        int i19 = iM12692Q3 - iM12692Q2;
        m12746r0(i19, Math.max(this.currentGroup - 1, 0));
        m12744q0(iM167515I2);
        int[] iArr = this.groups;
        int iM12730j0 = m12730j0(i18) * 5;
        ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, m12730j0(i14) * 5, iM12730j0, (iM167515I2 * 5) + iM12730j0);
        if (i19 > 0) {
            Object[] objArr = this.slots;
            ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, iM12692Q, m12694R(iM12692Q2 + i19), m12694R(iM12692Q3 + i19));
        }
        int i24 = iM12692Q2 + i19;
        int i25 = i24 - iM12692Q;
        int i26 = this.slotsGapStart;
        int i27 = this.slotsGapLen;
        int length = this.slots.length;
        int i28 = this.slotsGapOwner;
        int i29 = i14 + iM167515I2;
        int i34 = i14;
        while (i34 < i29) {
            boolean z15 = z14;
            int iM12730j02 = m12730j0(i34);
            int i35 = i34;
            int i36 = i25;
            m12753u1(iArr, iM12730j02, m12696S(m12692Q(iArr, iM12730j02) - i25, i28 < iM12730j02 ? 0 : i26, i27, length));
            i34 = i35 + 1;
            z14 = z15;
            i25 = i36;
        }
        m12755w0(i18, i14, iM167515I2);
        if (m12691P0(i18, iM167515I2)) {
            C3049b.m12491s("Unexpectedly removed anchors");
        }
        m12706X(i15, this.currentGroupEnd, i14);
        if (i19 > 0) {
            m12693Q0(i24, i19, i18 - 1);
        }
    }

    /* renamed from: y1 */
    public final void m12760y1() {
        this.sourceInformationMap = this.table.m12609A();
        this.calledByMap = this.table.m12628t();
    }

    /* renamed from: z0 */
    public final void m12761z0(int index) {
        int i14 = this.groupGapLen;
        int i15 = this.groupGapStart;
        if (i15 != index) {
            if (!this.anchors.isEmpty()) {
                m12745q1(i15, index);
            }
            if (i14 > 0) {
                int[] iArr = this.groups;
                int i16 = index * 5;
                int i17 = i14 * 5;
                int i18 = i15 * 5;
                if (index < i15) {
                    ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, i17 + i16, i16, i18);
                } else {
                    ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, i18, i18 + i17, i16 + i17);
                }
            }
            if (index < i15) {
                i15 = index + i14;
            }
            int iM12708Y = m12708Y();
            C3049b.m12470Q(i15 < iM12708Y);
            while (i15 < iM12708Y) {
                int iM167526T = C53469m2.m167526T(this.groups, i15);
                int iM12681K0 = m12681K0(m12679J0(iM167526T), index);
                if (iM12681K0 != iM167526T) {
                    C53469m2.m167536b0(this.groups, i15, iM12681K0);
                }
                i15++;
                if (i15 == index) {
                    i15 += i14;
                }
            }
        }
        this.groupGapStart = index;
    }
}

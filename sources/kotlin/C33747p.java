package kotlin;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.navigation.NavBackStackEntryState;
import androidx.view.AbstractC1524s;
import androidx.view.AbstractC4126q;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.AbstractC33737j0;
import kotlin.C33744n;
import kotlin.C33748q;
import kotlin.C33751t;
import kotlin.C33752u;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import zv3.EnumC88742a;

/* compiled from: NavController.kt */
@Metadata(m122959d1 = {"\u0000ä\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000 \u0083\u00022\u00020\u0001:\u0006¤\u0001©\u0001\u00ad\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJb\u0010\u0019\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJP\u0010\u001e\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010#\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b#\u0010$J1\u0010(\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u001cH\u0002¢\u0006\u0004\b/\u0010-J\u0019\u00102\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u000100H\u0003¢\u0006\u0004\b2\u00103J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u0004\u0018\u00010\r*\u00020\r2\b\b\u0001\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b9\u0010:J5\u0010=\u001a\u00020\t2\u0006\u0010;\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u0001002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b=\u0010>J5\u0010@\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020 2\b\u0010<\u001a\u0004\u0018\u0001002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b@\u0010AJ%\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002¢\u0006\u0004\bC\u0010DJ9\u0010G\u001a\u00020\t2\u0006\u0010;\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u0001002\u0006\u0010\u0017\u001a\u00020\u00062\u000e\b\u0002\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010JJ\u0019\u0010K\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u001cH\u0017¢\u0006\u0004\bM\u0010-J!\u0010N\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001cH\u0017¢\u0006\u0004\bN\u0010OJ)\u0010P\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\bP\u0010$J)\u0010R\u001a\u00020\u001c2\u0006\u0010Q\u001a\u0002062\u0006\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\bR\u0010SJ%\u0010V\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\t0TH\u0000¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u001cH\u0017¢\u0006\u0004\bX\u0010-J\u000f\u0010Y\u001a\u00020\tH\u0000¢\u0006\u0004\bY\u0010JJ\u0015\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\bZ\u0010[J\u0019\u0010]\u001a\u00020\t2\b\b\u0001\u0010\\\u001a\u00020 H\u0017¢\u0006\u0004\b]\u0010^J#\u0010_\u001a\u00020\t2\b\b\u0001\u0010\\\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0004\b_\u0010`J!\u0010c\u001a\u00020\t2\u0006\u0010b\u001a\u00020a2\b\u00101\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0004\bc\u0010dJ\u0019\u0010g\u001a\u00020\u001c2\b\u0010f\u001a\u0004\u0018\u00010eH\u0017¢\u0006\u0004\bg\u0010hJ\u001b\u0010i\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\bi\u0010jJ\u0019\u0010l\u001a\u00020\t2\b\b\u0001\u0010k\u001a\u00020 H\u0017¢\u0006\u0004\bl\u0010^J#\u0010m\u001a\u00020\t2\b\b\u0001\u0010k\u001a\u00020 2\b\u0010<\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0004\bm\u0010`J-\u0010n\u001a\u00020\t2\b\b\u0001\u0010k\u001a\u00020 2\b\u0010<\u001a\u0004\u0018\u0001002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bn\u0010oJ7\u0010p\u001a\u00020\t2\b\b\u0001\u0010k\u001a\u00020 2\b\u0010<\u001a\u0004\u0018\u0001002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020\t2\u0006\u00105\u001a\u00020rH\u0017¢\u0006\u0004\bs\u0010tJ!\u0010u\u001a\u00020\t2\u0006\u00105\u001a\u00020r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020\t2\u0006\u0010x\u001a\u00020wH\u0017¢\u0006\u0004\by\u0010zJ!\u0010{\u001a\u00020\t2\u0006\u0010x\u001a\u00020w2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b{\u0010|J+\u0010}\u001a\u00020\t2\u0006\u0010x\u001a\u00020w2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b}\u0010~J\u001b\u0010\u0081\u0001\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J4\u0010\u0086\u0001\u001a\u00020\t2\u0006\u0010Q\u001a\u0002062\u001a\u0010\u0085\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\u0003\b\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J2\u0010\u0088\u0001\u001a\u00020\t2\u0006\u0010Q\u001a\u0002062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0013\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0014\u0010\u008d\u0001\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u0090\u0001\u001a\u00020\t2\t\u0010\u008f\u0001\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0005\b\u0090\u0001\u00103J\u001c\u0010\u0093\u0001\u001a\u00020\t2\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0017¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001c\u0010\u0097\u0001\u001a\u00020\t2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0017¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\t2\u0007\u0010\u0099\u0001\u001a\u00020\u001cH\u0017¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\t2\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0017¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001c\u0010 \u0001\u001a\u00020\u00062\b\b\u0001\u0010!\u001a\u00020 H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0018\u0010¢\u0001\u001a\u00020\u00062\u0006\u0010Q\u001a\u000206¢\u0006\u0006\b¢\u0001\u0010£\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010¬\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001b\u0010²\u0001\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001b\u0010µ\u0001\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R#\u0010º\u0001\u001a\f\u0012\u0005\u0012\u00030·\u0001\u0018\u00010¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010¼\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010\u0088\u0001R%\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060%8WX\u0096\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R$\u0010Å\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R)\u0010Ë\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0Æ\u00018\u0006¢\u0006\u0010\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001R$\u0010Ï\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R%\u0010Ò\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ð\u00010Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Î\u0001R&\u0010Ô\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u0001060Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Î\u0001R)\u0010Õ\u0001\u001a\u0015\u0012\u0004\u0012\u000206\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0Ì\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010Î\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ú\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010Ù\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010Ü\u0001R\u001e\u0010á\u0001\u001a\n\u0012\u0005\u0012\u00030ß\u00010Þ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010à\u0001R*\u0010è\u0001\u001a\u00030â\u00018@@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R\u0017\u0010ë\u0001\u001a\u00030é\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bi\u0010ê\u0001R\u0017\u0010î\u0001\u001a\u00030ì\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010í\u0001R\u0018\u0010ï\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010\u0088\u0001R\u001a\u0010ò\u0001\u001a\u00030ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010ñ\u0001R1\u0010ô\u0001\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\u0012\t\u0012\u00070ó\u0001R\u00020\u00000Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010Î\u0001R6\u0010ö\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010õ\u0001R6\u0010÷\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010õ\u0001R$\u0010ù\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010Î\u0001R\u0019\u0010ü\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u001e\u0010\u0080\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R!\u0010\u0085\u0002\u001a\u00030¬\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002R\u001e\u0010\u0089\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060\u0086\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R#\u0010\u008d\u0002\u001a\t\u0012\u0004\u0012\u00020\u00060\u008a\u00028\u0006¢\u0006\u0010\n\u0006\bä\u0001\u0010\u008b\u0002\u001a\u0006\bú\u0001\u0010\u008c\u0002R\u0017\u0010\u008f\u0002\u001a\u00020 8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u008e\u0002R(\u0010b\u001a\u00020a2\u0006\u0010b\u001a\u00020a8W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0002\u0010\u0090\u0002\"\u0006\b\u0091\u0002\u0010\u0092\u0002R,\u0010\u0093\u0002\u001a\u00030ð\u00012\b\u0010\u0093\u0002\u001a\u00030ð\u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002\"\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0019\u0010\u0099\u0002\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010\u0098\u0002R\u0019\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\bø\u0001\u0010\u009a\u0002R\u0019\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\bû\u0001\u0010\u009a\u0002¨\u0006\u009d\u0002"}, m122960d2 = {"Li7/p;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Li7/n;", "child", LocalState.JSON_PROPERTY_PARENT, "", "N", "(Li7/n;Li7/n;)V", "Li7/j0;", "Li7/u;", "", "entries", "Li7/d0;", "navOptions", "Li7/j0$a;", "navigatorExtras", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "backStackEntry", "handler", "c0", "(Li7/j0;Ljava/util/List;Li7/d0;Li7/j0$a;Lkotlin/jvm/functions/Function1;)V", "popUpTo", "", "saveState", "l0", "(Li7/j0;Li7/n;ZLkotlin/jvm/functions/Function1;)V", "", "destinationId", "inclusive", "m0", "(IZZ)Z", "Lkotlin/collections/ArrayDeque;", "Landroidx/navigation/NavBackStackEntryState;", "savedState", "o0", "(Li7/n;ZLkotlin/collections/ArrayDeque;)V", "p", "(I)Z", "B0", "()Z", "C0", "r", "Landroid/os/Bundle;", "startDestinationArgs", "e0", "(Landroid/os/Bundle;)V", "", "deepLink", "", Defaults.ABLY_VERSION_PARAM, "([I)Ljava/lang/String;", "u", "(Li7/u;I)Li7/u;", "node", "args", "X", "(Li7/u;Landroid/os/Bundle;Li7/d0;Li7/j0$a;)V", "id", "s0", "(ILandroid/os/Bundle;Li7/d0;Li7/j0$a;)Z", "backStackState", "L", "(Lkotlin/collections/ArrayDeque;)Ljava/util/List;", "finalArgs", "restoredEntries", "n", "(Li7/u;Landroid/os/Bundle;Li7/n;Ljava/util/List;)V", "F0", "()V", "D0", "(Li7/n;)Li7/n;", "f0", "g0", "(IZ)Z", "h0", PlaceTypes.ROUTE, "i0", "(Ljava/lang/String;ZZ)Z", "Lkotlin/Function0;", "onComplete", "k0", "(Li7/n;Lkotlin/jvm/functions/Function0;)V", "d0", "E0", "q0", "()Ljava/util/List;", "graphResId", "u0", "(I)V", "v0", "(ILandroid/os/Bundle;)V", "Li7/x;", "graph", "x0", "(Li7/x;Landroid/os/Bundle;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "K", "(Landroid/content/Intent;)Z", "t", "(I)Li7/u;", "resId", "O", "P", "Q", "(ILandroid/os/Bundle;Li7/d0;)V", "R", "(ILandroid/os/Bundle;Li7/d0;Li7/j0$a;)V", "Landroid/net/Uri;", "S", "(Landroid/net/Uri;)V", "T", "(Landroid/net/Uri;Li7/d0;)V", "Li7/t;", ReqResponseLog.KEY_REQUEST, "U", "(Li7/t;)V", "V", "(Li7/t;Li7/d0;)V", "W", "(Li7/t;Li7/d0;Li7/j0$a;)V", "Li7/w;", "directions", "Y", "(Li7/w;)V", "Li7/e0;", "Lkotlin/ExtensionFunctionType;", "builder", "a0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Z", "(Ljava/lang/String;Li7/d0;Li7/j0$a;)V", "Li7/s;", "q", "()Li7/s;", "t0", "()Landroid/os/Bundle;", "navState", "r0", "Landroidx/lifecycle/x;", "owner", "y0", "(Landroidx/lifecycle/x;)V", "Landroidx/activity/t;", "dispatcher", "z0", "(Landroidx/activity/t;)V", "enabled", "s", "(Z)V", "Landroidx/lifecycle/h1;", "viewModelStore", "A0", "(Landroidx/lifecycle/h1;)V", "x", "(I)Li7/n;", "y", "(Ljava/lang/String;)Li7/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "z", "()Landroid/content/Context;", "Landroid/app/Activity;", "b", "Landroid/app/Activity;", "activity", "Li7/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li7/c0;", "inflater", "d", "Li7/x;", "_graph", "e", "Landroid/os/Bundle;", "navigatorStateToRestore", "", "Landroid/os/Parcelable;", PhoneLaunchActivity.TAG, "[Landroid/os/Parcelable;", "backStackToRestore", "g", "deepLinkHandled", "h", "Lkotlin/collections/ArrayDeque;", "w", "()Lkotlin/collections/ArrayDeque;", "backQueue", "Law3/e0;", "i", "Law3/e0;", "_visibleEntries", "Law3/s0;", "j", "Law3/s0;", "J", "()Law3/s0;", "visibleEntries", "", "k", "Ljava/util/Map;", "childToParentEntries", "Ljava/util/concurrent/atomic/AtomicInteger;", "l", "parentToChildCount", "m", "backStackMap", "backStackStates", "o", "Landroidx/lifecycle/x;", "lifecycleOwner", "Landroidx/activity/t;", "onBackPressedDispatcher", "Li7/q;", "Li7/q;", "viewModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Li7/p$c;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onDestinationChangedListeners", "Landroidx/lifecycle/q$b;", "Landroidx/lifecycle/q$b;", "F", "()Landroidx/lifecycle/q$b;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/q$b;)V", "hostLifecycleState", "Landroidx/lifecycle/w;", "Landroidx/lifecycle/w;", "lifecycleObserver", "Landroidx/activity/s;", "Landroidx/activity/s;", "onBackPressedCallback", "enableOnBackPressedCallback", "Li7/k0;", "Li7/k0;", "_navigatorProvider", "Li7/p$b;", "navigatorState", "Lkotlin/jvm/functions/Function1;", "addToBackStackHandler", "popFromBackStackHandler", "A", "entrySavedState", "B", "I", "dispatchReentrantCount", "", "C", "Ljava/util/List;", "backStackEntriesToDispatch", "D", "Lkotlin/Lazy;", "G", "()Li7/c0;", "navInflater", "Law3/d0;", "E", "Law3/d0;", "_currentBackStackEntryFlow", "Law3/i;", "Law3/i;", "()Law3/i;", "currentBackStackEntryFlow", "()I", "destinationCountOnBackStack", "()Li7/x;", "w0", "(Li7/x;)V", "navigatorProvider", "H", "()Li7/k0;", "setNavigatorProvider", "(Li7/k0;)V", "()Li7/u;", "currentDestination", "()Li7/n;", "currentBackStackEntry", "previousBackStackEntry", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.p */
/* loaded from: classes12.dex */
public class C33747p {

    /* renamed from: H */
    public static boolean f127459H = true;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Map<C33744n, Boolean> entrySavedState;

    /* renamed from: B, reason: from kotlin metadata */
    public int dispatchReentrantCount;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final List<C33744n> backStackEntriesToDispatch;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy navInflater;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<C33744n> _currentBackStackEntryFlow;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<C33744n> currentBackStackEntryFlow;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public Activity activity;

    /* renamed from: c, reason: from kotlin metadata */
    public C33723c0 inflater;

    /* renamed from: d, reason: from kotlin metadata */
    public C33755x _graph;

    /* renamed from: e, reason: from kotlin metadata */
    public Bundle navigatorStateToRestore;

    /* renamed from: f, reason: from kotlin metadata */
    public Parcelable[] backStackToRestore;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean deepLinkHandled;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<C33744n> backQueue;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<C33744n>> _visibleEntries;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<C33744n>> visibleEntries;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<C33744n, C33744n> childToParentEntries;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<C33744n, AtomicInteger> parentToChildCount;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, String> backStackMap;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ArrayDeque<NavBackStackEntryState>> backStackStates;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC4149x lifecycleOwner;

    /* renamed from: p, reason: from kotlin metadata */
    public C1525t onBackPressedDispatcher;

    /* renamed from: q, reason: from kotlin metadata */
    public C33748q viewModel;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<c> onDestinationChangedListeners;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public AbstractC4126q.b hostLifecycleState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4147w lifecycleObserver;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1524s onBackPressedCallback;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean enableOnBackPressedCallback;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public C33739k0 _navigatorProvider;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Map<AbstractC33737j0<? extends C33752u>, b> navigatorState;

    /* renamed from: y, reason: from kotlin metadata */
    public Function1<? super C33744n, Unit> addToBackStackHandler;

    /* renamed from: z, reason: from kotlin metadata */
    public Function1<? super C33744n, Unit> popFromBackStackHandler;

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Li7/p$b;", "Li7/l0;", "Li7/j0;", "Li7/u;", "navigator", "<init>", "(Li7/p;Li7/j0;)V", "Li7/n;", "backStackEntry", "", "i", "(Li7/n;)V", "m", "destination", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;Landroid/os/Bundle;)Li7/n;", "popUpTo", "", "saveState", "g", "(Li7/n;Z)V", "h", "entry", "e", "Li7/j0;", "getNavigator", "()Li7/j0;", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.p$b */
    public final class b extends AbstractC33741l0 {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final AbstractC33737j0<? extends C33752u> navigator;

        /* renamed from: h */
        public final /* synthetic */ C33747p f127493h;

        /* compiled from: NavController.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: i7.p$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: e */
            public final /* synthetic */ C33744n f127495e;

            /* renamed from: f */
            public final /* synthetic */ boolean f127496f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C33744n c33744n, boolean z14) {
                super(0);
                this.f127495e = c33744n;
                this.f127496f = z14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                b.super.mo100197g(this.f127495e, this.f127496f);
            }
        }

        public b(@NotNull C33747p c33747p, AbstractC33737j0<? extends C33752u> navigator) {
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            this.f127493h = c33747p;
            this.navigator = navigator;
        }

        @Override // kotlin.AbstractC33741l0
        @NotNull
        /* renamed from: a */
        public C33744n mo100191a(@NotNull C33752u destination, Bundle arguments) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return C33744n.Companion.m100224b(C33744n.INSTANCE, this.f127493h.getContext(), destination, arguments, this.f127493h.m100258F(), this.f127493h.viewModel, null, null, 96, null);
        }

        @Override // kotlin.AbstractC33741l0
        /* renamed from: e */
        public void mo100195e(@NotNull C33744n entry) {
            C33748q c33748q;
            Intrinsics.checkNotNullParameter(entry, "entry");
            boolean zM123810e = Intrinsics.m123810e(this.f127493h.entrySavedState.get(entry), Boolean.TRUE);
            super.mo100195e(entry);
            this.f127493h.entrySavedState.remove(entry);
            if (this.f127493h.m100304w().contains(entry)) {
                if (getIsNavigating()) {
                    return;
                }
                this.f127493h.m100257E0();
                this.f127493h._visibleEntries.mo25601h(this.f127493h.m100294q0());
                return;
            }
            this.f127493h.m100255D0(entry);
            if (entry.getLifecycle().getState().m18755b(AbstractC4126q.b.CREATED)) {
                entry.m100222m(AbstractC4126q.b.DESTROYED);
            }
            ArrayDeque<C33744n> arrayDequeM100304w = this.f127493h.m100304w();
            if (arrayDequeM100304w == null || !arrayDequeM100304w.isEmpty()) {
                Iterator<C33744n> it = arrayDequeM100304w.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m123810e(it.next().getId(), entry.getId())) {
                        break;
                    }
                }
                if (!zM123810e && (c33748q = this.f127493h.viewModel) != null) {
                    c33748q.m100327p3(entry.getId());
                }
            } else if (!zM123810e) {
                c33748q.m100327p3(entry.getId());
            }
            this.f127493h.m100257E0();
            this.f127493h._visibleEntries.mo25601h(this.f127493h.m100294q0());
        }

        @Override // kotlin.AbstractC33741l0
        /* renamed from: g */
        public void mo100197g(@NotNull C33744n popUpTo, boolean saveState) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            AbstractC33737j0 abstractC33737j0Mo100178e = this.f127493h._navigatorProvider.mo100178e(popUpTo.getDestination().getNavigatorName());
            if (!Intrinsics.m123810e(abstractC33737j0Mo100178e, this.navigator)) {
                Object obj = this.f127493h.navigatorState.get(abstractC33737j0Mo100178e);
                Intrinsics.m123812g(obj);
                ((b) obj).mo100197g(popUpTo, saveState);
            } else {
                Function1 function1 = this.f127493h.popFromBackStackHandler;
                if (function1 == null) {
                    this.f127493h.m100287k0(popUpTo, new a(popUpTo, saveState));
                } else {
                    function1.invoke(popUpTo);
                    super.mo100197g(popUpTo, saveState);
                }
            }
        }

        @Override // kotlin.AbstractC33741l0
        /* renamed from: h */
        public void mo100198h(@NotNull C33744n popUpTo, boolean saveState) {
            Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
            super.mo100198h(popUpTo, saveState);
            this.f127493h.entrySavedState.put(popUpTo, Boolean.valueOf(saveState));
        }

        @Override // kotlin.AbstractC33741l0
        /* renamed from: i */
        public void mo100199i(@NotNull C33744n backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            AbstractC33737j0 abstractC33737j0Mo100178e = this.f127493h._navigatorProvider.mo100178e(backStackEntry.getDestination().getNavigatorName());
            if (!Intrinsics.m123810e(abstractC33737j0Mo100178e, this.navigator)) {
                Object obj = this.f127493h.navigatorState.get(abstractC33737j0Mo100178e);
                if (obj != null) {
                    ((b) obj).mo100199i(backStackEntry);
                    return;
                }
                throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
            }
            Function1 function1 = this.f127493h.addToBackStackHandler;
            if (function1 != null) {
                function1.invoke(backStackEntry);
                m100311m(backStackEntry);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
        }

        /* renamed from: m */
        public final void m100311m(@NotNull C33744n backStackEntry) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            super.mo100199i(backStackEntry);
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Li7/p$c;", "", "Li7/p;", "controller", "Li7/u;", "destination", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/p;Li7/u;Landroid/os/Bundle;)V", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.p$c */
    public interface c {
        /* renamed from: a */
        void m100312a(@NotNull C33747p controller, @NotNull C33752u destination, Bundle arguments);
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/content/Context;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroid/content/Context;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$d */
    public static final class d extends Lambda implements Function1<Context, Context> {

        /* renamed from: d */
        public static final d f127497d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof ContextWrapper) {
                return ((ContextWrapper) it).getBaseContext();
            }
            return null;
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/e0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/e0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$e */
    public static final class e extends Lambda implements Function1<C33727e0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33752u f127498d;

        /* renamed from: e */
        public final /* synthetic */ C33747p f127499e;

        /* compiled from: NavController.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/d;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
        /* renamed from: i7.p$e$a */
        public static final class a extends Lambda implements Function1<C33724d, Unit> {

            /* renamed from: d */
            public static final a f127500d = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final void m100315a(@NotNull C33724d anim) {
                Intrinsics.checkNotNullParameter(anim, "$this$anim");
                anim.m100057e(0);
                anim.m100058f(0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C33724d c33724d) {
                m100315a(c33724d);
                return Unit.f159932a;
            }
        }

        /* compiled from: NavController.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/m0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/m0;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
        /* renamed from: i7.p$e$b */
        public static final class b extends Lambda implements Function1<C33743m0, Unit> {

            /* renamed from: d */
            public static final b f127501d = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final void m100316a(@NotNull C33743m0 popUpTo) {
                Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
                popUpTo.m100209d(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C33743m0 c33743m0) {
                m100316a(c33743m0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C33752u c33752u, C33747p c33747p) {
            super(1);
            this.f127498d = c33752u;
            this.f127499e = c33747p;
        }

        /* renamed from: a */
        public final void m100314a(@NotNull C33727e0 navOptions) {
            Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
            navOptions.m100082a(a.f127500d);
            C33752u c33752u = this.f127498d;
            if (c33752u instanceof C33755x) {
                Sequence<C33752u> sequenceM100401c = C33752u.INSTANCE.m100401c(c33752u);
                C33747p c33747p = this.f127499e;
                for (C33752u c33752u2 : sequenceM100401c) {
                    C33752u c33752uM100252C = c33747p.m100252C();
                    if (Intrinsics.m123810e(c33752u2, c33752uM100252C != null ? c33752uM100252C.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String() : null)) {
                        return;
                    }
                }
                if (C33747p.f127459H) {
                    navOptions.m100084c(C33755x.INSTANCE.m100422a(this.f127499e.m100256E()).getId(), b.f127501d);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33727e0 c33727e0) {
            m100314a(c33727e0);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Li7/c0;", "g", "()Li7/c0;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$f */
    public static final class f extends Lambda implements Function0<C33723c0> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C33723c0 invoke() {
            C33723c0 c33723c0 = C33747p.this.inflater;
            return c33723c0 == null ? new C33723c0(C33747p.this.getContext(), C33747p.this._navigatorProvider) : c33723c0;
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$g */
    public static final class g extends Lambda implements Function1<C33744n, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f127503d;

        /* renamed from: e */
        public final /* synthetic */ C33747p f127504e;

        /* renamed from: f */
        public final /* synthetic */ C33752u f127505f;

        /* renamed from: g */
        public final /* synthetic */ Bundle f127506g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.BooleanRef booleanRef, C33747p c33747p, C33752u c33752u, Bundle bundle) {
            super(1);
            this.f127503d = booleanRef;
            this.f127504e = c33747p;
            this.f127505f = c33752u;
            this.f127506g = bundle;
        }

        /* renamed from: a */
        public final void m100318a(@NotNull C33744n it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f127503d.f160321d = true;
            C33747p.m100247o(this.f127504e, this.f127505f, this.f127506g, it, null, 8, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n) {
            m100318a(c33744n);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"i7/p$h", "Landroidx/activity/s;", "", "handleOnBackPressed", "()V", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.p$h */
    public static final class h extends AbstractC1524s {
        public h() {
            super(false);
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackPressed() {
            C33747p.this.m100283f0();
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "entry", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$i */
    public static final class i extends Lambda implements Function1<C33744n, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f127508d;

        /* renamed from: e */
        public final /* synthetic */ Ref.BooleanRef f127509e;

        /* renamed from: f */
        public final /* synthetic */ C33747p f127510f;

        /* renamed from: g */
        public final /* synthetic */ boolean f127511g;

        /* renamed from: h */
        public final /* synthetic */ ArrayDeque<NavBackStackEntryState> f127512h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C33747p c33747p, boolean z14, ArrayDeque<NavBackStackEntryState> arrayDeque) {
            super(1);
            this.f127508d = booleanRef;
            this.f127509e = booleanRef2;
            this.f127510f = c33747p;
            this.f127511g = z14;
            this.f127512h = arrayDeque;
        }

        /* renamed from: a */
        public final void m100319a(@NotNull C33744n entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.f127508d.f160321d = true;
            this.f127509e.f160321d = true;
            this.f127510f.m100291o0(entry, this.f127511g, this.f127512h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n) {
            m100319a(c33744n);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/u;", "destination", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;)Li7/u;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$j */
    public static final class j extends Lambda implements Function1<C33752u, C33752u> {

        /* renamed from: d */
        public static final j f127513d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33752u invoke(@NotNull C33752u destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            C33755x parent = destination.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            if (parent == null || parent.getStartDestId() != destination.getId()) {
                return null;
            }
            return destination.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/u;", "destination", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$k */
    public static final class k extends Lambda implements Function1<C33752u, Boolean> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C33752u destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return Boolean.valueOf(!C33747p.this.backStackMap.containsKey(Integer.valueOf(destination.getId())));
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/u;", "destination", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;)Li7/u;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$l */
    public static final class l extends Lambda implements Function1<C33752u, C33752u> {

        /* renamed from: d */
        public static final l f127515d = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33752u invoke(@NotNull C33752u destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            C33755x parent = destination.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            if (parent == null || parent.getStartDestId() != destination.getId()) {
                return null;
            }
            return destination.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/u;", "destination", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$m */
    public static final class m extends Lambda implements Function1<C33752u, Boolean> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C33752u destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return Boolean.valueOf(!C33747p.this.backStackMap.containsKey(Integer.valueOf(destination.getId())));
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$n */
    public static final class n extends Lambda implements Function1<String, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ String f127517d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str) {
            super(1);
            this.f127517d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            return Boolean.valueOf(Intrinsics.m123810e(str, this.f127517d));
        }
    }

    /* compiled from: NavController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "entry", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;)V"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.p$o */
    public static final class o extends Lambda implements Function1<C33744n, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f127518d;

        /* renamed from: e */
        public final /* synthetic */ List<C33744n> f127519e;

        /* renamed from: f */
        public final /* synthetic */ Ref.IntRef f127520f;

        /* renamed from: g */
        public final /* synthetic */ C33747p f127521g;

        /* renamed from: h */
        public final /* synthetic */ Bundle f127522h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Ref.BooleanRef booleanRef, List<C33744n> list, Ref.IntRef intRef, C33747p c33747p, Bundle bundle) {
            super(1);
            this.f127518d = booleanRef;
            this.f127519e = list;
            this.f127520f = intRef;
            this.f127521g = c33747p;
            this.f127522h = bundle;
        }

        /* renamed from: a */
        public final void m100325a(@NotNull C33744n entry) {
            List<C33744n> listM123527n;
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.f127518d.f160321d = true;
            int iIndexOf = this.f127519e.indexOf(entry);
            if (iIndexOf != -1) {
                int i14 = iIndexOf + 1;
                listM123527n = this.f127519e.subList(this.f127520f.f160326d, i14);
                this.f127520f.f160326d = i14;
            } else {
                listM123527n = C41063f.m123527n();
            }
            this.f127521g.m100290n(entry.getDestination(), this.f127522h, entry, listM123527n);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n) {
            m100325a(c33744n);
            return Unit.f159932a;
        }
    }

    public C33747p(@NotNull Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Iterator it = SequencesKt__SequencesKt.m130115i(context, d.f127497d).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.activity = (Activity) next;
        this.backQueue = new ArrayDeque<>();
        InterfaceC5597e0<List<C33744n>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._visibleEntries = interfaceC5597e0M25784a;
        this.visibleEntries = C5608k.m25678b(interfaceC5597e0M25784a);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new CopyOnWriteArrayList<>();
        this.hostLifecycleState = AbstractC4126q.b.INITIALIZED;
        this.lifecycleObserver = new InterfaceC4139u() { // from class: i7.o
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C33747p.m100230M(this.f127457d, interfaceC4149x, aVar);
            }
        };
        this.onBackPressedCallback = new h();
        this.enableOnBackPressedCallback = true;
        this._navigatorProvider = new C33739k0();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        C33739k0 c33739k0 = this._navigatorProvider;
        c33739k0.m100175b(new C33757z(c33739k0));
        this._navigatorProvider.m100175b(new C33722c(this.context));
        this.backStackEntriesToDispatch = new ArrayList();
        this.navInflater = LazyKt__LazyJVMKt.m122956b(new f());
        InterfaceC5595d0<C33744n> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, EnumC88742a.f367005e, 2, null);
        this._currentBackStackEntryFlow = interfaceC5595d0M25715b;
        this.currentBackStackEntryFlow = C5608k.m25676a(interfaceC5595d0M25715b);
    }

    /* renamed from: M */
    public static final void m100230M(C33747p this$0, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC4126q.b bVarM18750i = event.m18750i();
        Intrinsics.checkNotNullExpressionValue(bVarM18750i, "event.targetState");
        this$0.hostLifecycleState = bVarM18750i;
        if (this$0._graph != null) {
            Iterator<C33744n> it = this$0.m100304w().iterator();
            while (it.hasNext()) {
                it.next().m100219j(event);
            }
        }
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m100233b0(C33747p c33747p, String str, C33725d0 c33725d0, AbstractC33737j0.a aVar, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i14 & 2) != 0) {
            c33725d0 = null;
        }
        if ((i14 & 4) != 0) {
            aVar = null;
        }
        c33747p.m100278Z(str, c33725d0, aVar);
    }

    /* renamed from: j0 */
    public static /* synthetic */ boolean m100242j0(C33747p c33747p, String str, boolean z14, boolean z15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        return c33747p.m100286i0(str, z14, z15);
    }

    /* renamed from: n0 */
    public static /* synthetic */ boolean m100246n0(C33747p c33747p, int i14, boolean z14, boolean z15, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i15 & 4) != 0) {
            z15 = false;
        }
        return c33747p.m100289m0(i14, z14, z15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public static /* synthetic */ void m100247o(C33747p c33747p, C33752u c33752u, Bundle bundle, C33744n c33744n, List list, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
        }
        if ((i14 & 8) != 0) {
            list = C41063f.m123527n();
        }
        c33747p.m100290n(c33752u, bundle, c33744n, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p0 */
    public static /* synthetic */ void m100248p0(C33747p c33747p, C33744n c33744n, boolean z14, ArrayDeque arrayDeque, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            arrayDeque = new ArrayDeque();
        }
        c33747p.m100291o0(c33744n, z14, arrayDeque);
    }

    /* renamed from: A */
    public C33744n m100249A() {
        return m100304w().m123133u();
    }

    /* renamed from: A0 */
    public void mo100020A0(@NotNull C4098h1 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        C33748q c33748q = this.viewModel;
        C33748q.Companion bVar = C33748q.INSTANCE;
        if (Intrinsics.m123810e(c33748q, bVar.m100328a(viewModelStore))) {
            return;
        }
        if (!m100304w().isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.viewModel = bVar.m100328a(viewModelStore);
    }

    @NotNull
    /* renamed from: B */
    public final InterfaceC5604i<C33744n> m100250B() {
        return this.currentBackStackEntryFlow;
    }

    /* renamed from: B0 */
    public final boolean m100251B0() {
        int i14 = 0;
        if (!this.deepLinkHandled) {
            return false;
        }
        Activity activity = this.activity;
        Intrinsics.m123812g(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        Intrinsics.m123812g(extras);
        int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
        Intrinsics.m123812g(intArray);
        List<Integer> listM123264j1 = ArraysKt___ArraysKt.m123264j1(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
        int iIntValue = ((Number) C41068k.m123554O(listM123264j1)).intValue();
        if (parcelableArrayList != null) {
        }
        if (listM123264j1.isEmpty()) {
            return false;
        }
        C33752u c33752uM100300u = m100300u(m100256E(), iIntValue);
        if (c33752uM100300u instanceof C33755x) {
            iIntValue = C33755x.INSTANCE.m100422a((C33755x) c33752uM100300u).getId();
        }
        C33752u c33752uM100252C = m100252C();
        if (c33752uM100252C == null || iIntValue != c33752uM100252C.getId()) {
            return false;
        }
        C33750s c33750sM100293q = m100293q();
        Bundle bundleM99648b = C33545c.m99648b(TuplesKt.m122991a("android-support-nav:controller:deepLinkIntent", intent));
        Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
        if (bundle != null) {
            bundleM99648b.putAll(bundle);
        }
        c33750sM100293q.m100363f(bundleM99648b);
        for (Object obj : listM123264j1) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            c33750sM100293q.m100358a(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i14) : null);
            i14 = i15;
        }
        c33750sM100293q.m100360c().m16493q();
        Activity activity2 = this.activity;
        if (activity2 == null) {
            return true;
        }
        activity2.finish();
        return true;
    }

    /* renamed from: C */
    public C33752u m100252C() {
        C33744n c33744nM100249A = m100249A();
        if (c33744nM100249A != null) {
            return c33744nM100249A.getDestination();
        }
        return null;
    }

    /* renamed from: C0 */
    public final boolean m100253C0() {
        C33752u c33752uM100252C = m100252C();
        Intrinsics.m123812g(c33752uM100252C);
        int id4 = c33752uM100252C.getId();
        for (C33755x parent = c33752uM100252C.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String(); parent != null; parent = parent.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String()) {
            if (parent.getStartDestId() != id4) {
                Bundle bundle = new Bundle();
                Activity activity = this.activity;
                if (activity != null) {
                    Intrinsics.m123812g(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.activity;
                        Intrinsics.m123812g(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.activity;
                            Intrinsics.m123812g(activity3);
                            bundle.putParcelable("android-support-nav:controller:deepLinkIntent", activity3.getIntent());
                            C33755x c33755x = this._graph;
                            Intrinsics.m123812g(c33755x);
                            Activity activity4 = this.activity;
                            Intrinsics.m123812g(activity4);
                            Intent intent = activity4.getIntent();
                            Intrinsics.checkNotNullExpressionValue(intent, "activity!!.intent");
                            C33752u.b bVarMo100381B = c33755x.mo100381B(new C33751t(intent));
                            if (bVarMo100381B != null) {
                                bundle.putAll(bVarMo100381B.getDestination().m100390n(bVarMo100381B.getMatchingArgs()));
                            }
                        }
                    }
                }
                C33750s.m100357k(new C33750s(this), parent.getId(), null, 2, null).m100363f(bundle).m100360c().m16493q();
                Activity activity5 = this.activity;
                if (activity5 == null) {
                    return true;
                }
                activity5.finish();
                return true;
            }
            id4 = parent.getId();
        }
        return false;
    }

    /* renamed from: D */
    public final int m100254D() {
        ArrayDeque<C33744n> arrayDequeM100304w = m100304w();
        int i14 = 0;
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return 0;
        }
        Iterator<C33744n> it = arrayDequeM100304w.iterator();
        while (it.hasNext()) {
            if (!(it.next().getDestination() instanceof C33755x) && (i14 = i14 + 1) < 0) {
                C41063f.m123536w();
            }
        }
        return i14;
    }

    /* renamed from: D0 */
    public final C33744n m100255D0(@NotNull C33744n child) {
        Intrinsics.checkNotNullParameter(child, "child");
        C33744n c33744nRemove = this.childToParentEntries.remove(child);
        if (c33744nRemove == null) {
            return null;
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(c33744nRemove);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            b bVar = this.navigatorState.get(this._navigatorProvider.mo100178e(c33744nRemove.getDestination().getNavigatorName()));
            if (bVar != null) {
                bVar.mo100195e(c33744nRemove);
            }
            this.parentToChildCount.remove(c33744nRemove);
        }
        return c33744nRemove;
    }

    @NotNull
    /* renamed from: E */
    public C33755x m100256E() {
        C33755x c33755x = this._graph;
        if (c33755x == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        if (c33755x != null) {
            return c33755x;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavGraph");
    }

    /* renamed from: E0 */
    public final void m100257E0() {
        C33752u parent;
        AtomicInteger atomicInteger;
        InterfaceC5625s0<Set<C33744n>> interfaceC5625s0M100193c;
        Set<C33744n> value;
        List<C33744n> listT1 = CollectionsKt.m123358t1(m100304w());
        if (listT1.isEmpty()) {
            return;
        }
        C33752u destination = ((C33744n) CollectionsKt.m123304G0(listT1)).getDestination();
        if (destination instanceof InterfaceC33726e) {
            Iterator it = CollectionsKt.m123322Y0(listT1).iterator();
            while (it.hasNext()) {
                parent = ((C33744n) it.next()).getDestination();
                if (!(parent instanceof C33755x) && !(parent instanceof InterfaceC33726e)) {
                    break;
                }
            }
            parent = null;
        } else {
            parent = null;
        }
        HashMap map = new HashMap();
        for (C33744n c33744n : CollectionsKt.m123322Y0(listT1)) {
            AbstractC4126q.b maxLifecycle = c33744n.getMaxLifecycle();
            C33752u destination2 = c33744n.getDestination();
            if (destination != null && destination2.getId() == destination.getId()) {
                AbstractC4126q.b bVar = AbstractC4126q.b.RESUMED;
                if (maxLifecycle != bVar) {
                    b bVar2 = this.navigatorState.get(get_navigatorProvider().mo100178e(c33744n.getDestination().getNavigatorName()));
                    if (Intrinsics.m123810e((bVar2 == null || (interfaceC5625s0M100193c = bVar2.m100193c()) == null || (value = interfaceC5625s0M100193c.getValue()) == null) ? null : Boolean.valueOf(value.contains(c33744n)), Boolean.TRUE) || ((atomicInteger = this.parentToChildCount.get(c33744n)) != null && atomicInteger.get() == 0)) {
                        map.put(c33744n, AbstractC4126q.b.STARTED);
                    } else {
                        map.put(c33744n, bVar);
                    }
                }
                destination = destination.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            } else if (parent == null || destination2.getId() != parent.getId()) {
                c33744n.m100222m(AbstractC4126q.b.CREATED);
            } else {
                if (maxLifecycle == AbstractC4126q.b.RESUMED) {
                    c33744n.m100222m(AbstractC4126q.b.STARTED);
                } else {
                    AbstractC4126q.b bVar3 = AbstractC4126q.b.STARTED;
                    if (maxLifecycle != bVar3) {
                        map.put(c33744n, bVar3);
                    }
                }
                parent = parent.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            }
        }
        for (C33744n c33744n2 : listT1) {
            AbstractC4126q.b bVar4 = (AbstractC4126q.b) map.get(c33744n2);
            if (bVar4 != null) {
                c33744n2.m100222m(bVar4);
            } else {
                c33744n2.m100223n();
            }
        }
    }

    @NotNull
    /* renamed from: F */
    public final AbstractC4126q.b m100258F() {
        return this.lifecycleOwner == null ? AbstractC4126q.b.CREATED : this.hostLifecycleState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m100259F0() {
        /*
            r2 = this;
            androidx.activity.s r0 = r2.onBackPressedCallback
            boolean r1 = r2.enableOnBackPressedCallback
            if (r1 == 0) goto Le
            int r2 = r2.m100254D()
            r1 = 1
            if (r2 <= r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            r0.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C33747p.m100259F0():void");
    }

    @NotNull
    /* renamed from: G */
    public C33723c0 m100260G() {
        return (C33723c0) this.navInflater.getValue();
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public C33739k0 get_navigatorProvider() {
        return this._navigatorProvider;
    }

    /* renamed from: I */
    public C33744n m100262I() {
        Object next;
        Iterator it = CollectionsKt.m123322Y0(m100304w()).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it4 = SequencesKt__SequencesKt.m130109c(it).iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (!(((C33744n) next).getDestination() instanceof C33755x)) {
                break;
            }
        }
        return (C33744n) next;
    }

    @NotNull
    /* renamed from: J */
    public final InterfaceC5625s0<List<C33744n>> m100263J() {
        return this.visibleEntries;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m100264K(android.content.Intent r20) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C33747p.m100264K(android.content.Intent):boolean");
    }

    /* renamed from: L */
    public final List<C33744n> m100265L(ArrayDeque<NavBackStackEntryState> backStackState) {
        C33752u c33752uM100256E;
        ArrayList arrayList = new ArrayList();
        C33744n c33744nM123133u = m100304w().m123133u();
        if (c33744nM123133u == null || (c33752uM100256E = c33744nM123133u.getDestination()) == null) {
            c33752uM100256E = m100256E();
        }
        if (backStackState != null) {
            for (NavBackStackEntryState navBackStackEntryState : backStackState) {
                C33752u c33752uM100300u = m100300u(c33752uM100256E, navBackStackEntryState.getDestinationId());
                if (c33752uM100300u == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + C33752u.INSTANCE.m100400b(this.context, navBackStackEntryState.getDestinationId()) + " cannot be found from the current destination " + c33752uM100256E).toString());
                }
                arrayList.add(navBackStackEntryState.m22023c(this.context, c33752uM100300u, m100258F(), this.viewModel));
                c33752uM100256E = c33752uM100300u;
            }
        }
        return arrayList;
    }

    /* renamed from: N */
    public final void m100266N(C33744n child, C33744n parent) {
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.parentToChildCount.get(parent);
        Intrinsics.m123812g(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    /* renamed from: O */
    public void m100267O(int resId) {
        m100268P(resId, null);
    }

    /* renamed from: P */
    public void m100268P(int resId, Bundle args) {
        m100269Q(resId, args, null);
    }

    /* renamed from: Q */
    public void m100269Q(int resId, Bundle args, C33725d0 navOptions) {
        m100270R(resId, args, navOptions, null);
    }

    /* renamed from: R */
    public void m100270R(int resId, Bundle args, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        int iM100148b;
        C33752u destination = m100304w().isEmpty() ? this._graph : m100304w().last().getDestination();
        if (destination == null) {
            throw new IllegalStateException("no current navigation node");
        }
        C33732h c33732hM100392q = destination.m100392q(resId);
        Bundle bundle = null;
        if (c33732hM100392q != null) {
            if (navOptions == null) {
                navOptions = c33732hM100392q.getNavOptions();
            }
            iM100148b = c33732hM100392q.getDestinationId();
            Bundle bundleM100147a = c33732hM100392q.getDefaultArguments();
            if (bundleM100147a != null) {
                bundle = new Bundle();
                bundle.putAll(bundleM100147a);
            }
        } else {
            iM100148b = resId;
        }
        if (args != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putAll(args);
        }
        if (iM100148b == 0 && navOptions != null && navOptions.getPopUpToId() != -1) {
            m100284g0(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive());
            return;
        }
        if (iM100148b == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        C33752u c33752uM100298t = m100298t(iM100148b);
        if (c33752uM100298t != null) {
            m100276X(c33752uM100298t, bundle, navOptions, navigatorExtras);
            return;
        }
        C33752u.Companion companion = C33752u.INSTANCE;
        String strM100400b = companion.m100400b(this.context, iM100148b);
        if (c33732hM100392q == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strM100400b + " cannot be found from the current destination " + destination);
        }
        throw new IllegalArgumentException(("Navigation destination " + strM100400b + " referenced from action " + companion.m100400b(this.context, resId) + " cannot be found from the current destination " + destination).toString());
    }

    /* renamed from: S */
    public void m100271S(@NotNull Uri deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        m100273U(new C33751t(deepLink, null, null));
    }

    /* renamed from: T */
    public void m100272T(@NotNull Uri deepLink, C33725d0 navOptions) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        m100275W(new C33751t(deepLink, null, null), navOptions, null);
    }

    /* renamed from: U */
    public void m100273U(@NotNull C33751t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        m100274V(request, null);
    }

    /* renamed from: V */
    public void m100274V(@NotNull C33751t request, C33725d0 navOptions) {
        Intrinsics.checkNotNullParameter(request, "request");
        m100275W(request, navOptions, null);
    }

    /* renamed from: W */
    public void m100275W(@NotNull C33751t request, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(request, "request");
        C33755x c33755x = this._graph;
        Intrinsics.m123812g(c33755x);
        C33752u.b bVarMo100381B = c33755x.mo100381B(request);
        if (bVarMo100381B == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + request + " cannot be found in the navigation graph " + this._graph);
        }
        Bundle bundleM100390n = bVarMo100381B.getDestination().m100390n(bVarMo100381B.getMatchingArgs());
        if (bundleM100390n == null) {
            bundleM100390n = new Bundle();
        }
        C33752u destination = bVarMo100381B.getDestination();
        Intent intent = new Intent();
        intent.setDataAndType(request.getUri(), request.getMimeType());
        intent.setAction(request.getAction());
        bundleM100390n.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        m100276X(destination, bundleM100390n, navOptions, navigatorExtras);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0106 A[LOOP:1: B:35:0x0100->B:37:0x0106, LOOP_END] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m100276X(kotlin.C33752u r20, android.os.Bundle r21, kotlin.C33725d0 r22, kotlin.AbstractC33737j0.a r23) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C33747p.m100276X(i7.u, android.os.Bundle, i7.d0, i7.j0$a):void");
    }

    /* renamed from: Y */
    public void m100277Y(@NotNull InterfaceC33754w directions) {
        Intrinsics.checkNotNullParameter(directions, "directions");
        m100269Q(directions.getActionId(), directions.getCom.expediagroup.ui.platform.mojo.protocol.model.Condition.JSON_PROPERTY_ARGUMENTS java.lang.String(), null);
    }

    @JvmOverloads
    /* renamed from: Z */
    public final void m100278Z(@NotNull String route, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        C33751t.a.Companion c89788a = C33751t.a.INSTANCE;
        Uri uri = Uri.parse(C33752u.INSTANCE.m100399a(route));
        Intrinsics.m123811f(uri, "Uri.parse(this)");
        m100275W(c89788a.m100378a(uri).m100376a(), navOptions, navigatorExtras);
    }

    /* renamed from: a0 */
    public final void m100279a0(@NotNull String route, @NotNull Function1<? super C33727e0, Unit> builder) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(builder, "builder");
        m100233b0(this, route, C90413f0.m100093a(builder), null, 4, null);
    }

    /* renamed from: c0 */
    public final void m100280c0(AbstractC33737j0<? extends C33752u> abstractC33737j0, List<C33744n> list, C33725d0 c33725d0, AbstractC33737j0.a aVar, Function1<? super C33744n, Unit> function1) {
        this.addToBackStackHandler = function1;
        abstractC33737j0.mo100164e(list, c33725d0, aVar);
        this.addToBackStackHandler = null;
    }

    /* renamed from: d0 */
    public boolean m100281d0() {
        Intent intent;
        if (m100254D() != 1) {
            return m100283f0();
        }
        Activity activity = this.activity;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? m100251B0() : m100253C0();
    }

    /* renamed from: e0 */
    public final void m100282e0(Bundle startDestinationArgs) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle = this.navigatorStateToRestore;
        if (bundle != null && (stringArrayList = bundle.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                String name = it.next();
                C33739k0 c33739k0 = this._navigatorProvider;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                AbstractC33737j0 abstractC33737j0Mo100178e = c33739k0.mo100178e(name);
                Bundle bundle2 = bundle.getBundle(name);
                if (bundle2 != null) {
                    abstractC33737j0Mo100178e.mo100167h(bundle2);
                }
            }
        }
        Parcelable[] parcelableArr = this.backStackToRestore;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelable;
                C33752u c33752uM100298t = m100298t(navBackStackEntryState.getDestinationId());
                if (c33752uM100298t == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + C33752u.INSTANCE.m100400b(this.context, navBackStackEntryState.getDestinationId()) + " cannot be found from the current destination " + m100252C());
                }
                C33744n c33744nM22023c = navBackStackEntryState.m22023c(this.context, c33752uM100298t, m100258F(), this.viewModel);
                AbstractC33737j0<? extends C33752u> abstractC33737j0Mo100178e2 = this._navigatorProvider.mo100178e(c33752uM100298t.getNavigatorName());
                Map<AbstractC33737j0<? extends C33752u>, b> map = this.navigatorState;
                b bVar = map.get(abstractC33737j0Mo100178e2);
                if (bVar == null) {
                    bVar = new b(this, abstractC33737j0Mo100178e2);
                    map.put(abstractC33737j0Mo100178e2, bVar);
                }
                m100304w().add(c33744nM22023c);
                bVar.m100311m(c33744nM22023c);
                C33755x parent = c33744nM22023c.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
                if (parent != null) {
                    m100266N(c33744nM22023c, m100306x(parent.getId()));
                }
            }
            m100259F0();
            this.backStackToRestore = null;
        }
        Collection<AbstractC33737j0<? extends C33752u>> collectionValues = this._navigatorProvider.m100179f().values();
        ArrayList<AbstractC33737j0<? extends C33752u>> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((AbstractC33737j0) obj).getIsAttached()) {
                arrayList.add(obj);
            }
        }
        for (AbstractC33737j0<? extends C33752u> abstractC33737j0 : arrayList) {
            Map<AbstractC33737j0<? extends C33752u>, b> map2 = this.navigatorState;
            b bVar2 = map2.get(abstractC33737j0);
            if (bVar2 == null) {
                bVar2 = new b(this, abstractC33737j0);
                map2.put(abstractC33737j0, bVar2);
            }
            abstractC33737j0.mo100165f(bVar2);
        }
        if (this._graph == null || !m100304w().isEmpty()) {
            m100295r();
            return;
        }
        if (!this.deepLinkHandled && (activity = this.activity) != null) {
            Intrinsics.m123812g(activity);
            if (m100264K(activity.getIntent())) {
                return;
            }
        }
        C33755x c33755x = this._graph;
        Intrinsics.m123812g(c33755x);
        m100276X(c33755x, startDestinationArgs, null, null);
    }

    /* renamed from: f0 */
    public boolean m100283f0() {
        if (m100304w().isEmpty()) {
            return false;
        }
        C33752u c33752uM100252C = m100252C();
        Intrinsics.m123812g(c33752uM100252C);
        return m100284g0(c33752uM100252C.getId(), true);
    }

    /* renamed from: g0 */
    public boolean m100284g0(int destinationId, boolean inclusive) {
        return m100285h0(destinationId, inclusive, false);
    }

    /* renamed from: h0 */
    public boolean m100285h0(int destinationId, boolean inclusive, boolean saveState) {
        return m100289m0(destinationId, inclusive, saveState) && m100295r();
    }

    @JvmOverloads
    /* renamed from: i0 */
    public final boolean m100286i0(@NotNull String route, boolean inclusive, boolean saveState) {
        Intrinsics.checkNotNullParameter(route, "route");
        return m100285h0(C33752u.INSTANCE.m100399a(route).hashCode(), inclusive, saveState);
    }

    /* renamed from: k0 */
    public final void m100287k0(@NotNull C33744n popUpTo, @NotNull Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        int iIndexOf = m100304w().indexOf(popUpTo);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i14 = iIndexOf + 1;
        if (i14 != m100304w().size()) {
            m100289m0(m100304w().get(i14).getDestination().getId(), true, false);
        }
        m100248p0(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        m100259F0();
        m100295r();
    }

    /* renamed from: l0 */
    public final void m100288l0(AbstractC33737j0<? extends C33752u> abstractC33737j0, C33744n c33744n, boolean z14, Function1<? super C33744n, Unit> function1) {
        this.popFromBackStackHandler = function1;
        abstractC33737j0.mo100169j(c33744n, z14);
        this.popFromBackStackHandler = null;
    }

    /* renamed from: m0 */
    public final boolean m100289m0(int destinationId, boolean inclusive, boolean saveState) {
        C33752u destination;
        C33747p c33747p;
        boolean z14;
        if (m100304w().isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.m123322Y0(m100304w()).iterator();
        while (true) {
            if (!it.hasNext()) {
                destination = null;
                break;
            }
            destination = ((C33744n) it.next()).getDestination();
            AbstractC33737j0 abstractC33737j0Mo100178e = this._navigatorProvider.mo100178e(destination.getNavigatorName());
            if (inclusive || destination.getId() != destinationId) {
                arrayList.add(abstractC33737j0Mo100178e);
            }
            if (destination.getId() == destinationId) {
                break;
            }
        }
        if (destination == null) {
            Log.i("NavController", "Ignoring popBackStack to destination " + C33752u.INSTANCE.m100400b(this.context, destinationId) + " as it was not found on the current back stack");
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayDeque<NavBackStackEntryState> arrayDeque = new ArrayDeque<>();
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                c33747p = this;
                z14 = saveState;
                break;
            }
            AbstractC33737j0<? extends C33752u> abstractC33737j0 = (AbstractC33737j0) it4.next();
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            c33747p = this;
            z14 = saveState;
            c33747p.m100288l0(abstractC33737j0, this.m100304w().last(), z14, new i(booleanRef2, booleanRef, c33747p, z14, arrayDeque));
            if (!booleanRef2.f160321d) {
                break;
            }
            this = c33747p;
            saveState = z14;
        }
        if (z14) {
            if (!inclusive) {
                for (C33752u c33752u : SequencesKt___SequencesKt.m130128H(SequencesKt__SequencesKt.m130115i(destination, j.f127513d), c33747p.new k())) {
                    Map<Integer, String> map = c33747p.backStackMap;
                    Integer numValueOf = Integer.valueOf(c33752u.getId());
                    NavBackStackEntryState navBackStackEntryStateM123131s = arrayDeque.m123131s();
                    map.put(numValueOf, navBackStackEntryStateM123131s != null ? navBackStackEntryStateM123131s.getId() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                NavBackStackEntryState navBackStackEntryStateFirst = arrayDeque.first();
                Iterator it5 = SequencesKt___SequencesKt.m130128H(SequencesKt__SequencesKt.m130115i(c33747p.m100298t(navBackStackEntryStateFirst.getDestinationId()), l.f127515d), c33747p.new m()).iterator();
                while (it5.hasNext()) {
                    c33747p.backStackMap.put(Integer.valueOf(((C33752u) it5.next()).getId()), navBackStackEntryStateFirst.getId());
                }
                c33747p.backStackStates.put(navBackStackEntryStateFirst.getId(), arrayDeque);
            }
        }
        c33747p.m100259F0();
        return booleanRef.f160321d;
    }

    /* renamed from: n */
    public final void m100290n(C33752u node, Bundle finalArgs, C33744n backStackEntry, List<C33744n> restoredEntries) {
        C33747p c33747p;
        Bundle bundle;
        ArrayDeque<C33744n> arrayDeque;
        C33752u destination;
        List<C33744n> list;
        C33744n c33744n;
        C33755x c33755x;
        C33744n c33744nPrevious;
        C33744n c33744nPrevious2;
        List<C33744n> list2 = restoredEntries;
        C33752u destination2 = backStackEntry.getDestination();
        if (destination2 instanceof InterfaceC33726e) {
            c33747p = this;
        } else {
            while (!m100304w().isEmpty() && (m100304w().last().getDestination() instanceof InterfaceC33726e)) {
                c33747p = this;
                if (!m100246n0(c33747p, m100304w().last().getDestination().getId(), true, false, 4, null)) {
                    break;
                }
            }
            c33747p = this;
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        C33744n c33744n2 = null;
        if (node instanceof C33755x) {
            C33752u c33752u = destination2;
            while (true) {
                Intrinsics.m123812g(c33752u);
                C33755x parent = c33752u.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
                if (parent != null) {
                    ListIterator<C33744n> listIterator = list2.listIterator(list2.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            c33744nPrevious2 = listIterator.previous();
                            if (Intrinsics.m123810e(c33744nPrevious2.getDestination(), parent)) {
                                break;
                            }
                        } else {
                            c33744nPrevious2 = null;
                            break;
                        }
                    }
                    C33744n c33744nM100224b = c33744nPrevious2;
                    if (c33744nM100224b == null) {
                        bundle = finalArgs;
                        destination = destination2;
                        c33744nM100224b = C33744n.Companion.m100224b(C33744n.INSTANCE, c33747p.context, parent, bundle, c33747p.m100258F(), c33747p.viewModel, null, null, 96, null);
                    } else {
                        bundle = finalArgs;
                        destination = destination2;
                    }
                    arrayDeque2.addFirst(c33744nM100224b);
                    if (c33747p.m100304w().isEmpty() || c33747p.m100304w().last().getDestination() != parent) {
                        c33744n = backStackEntry;
                        list = restoredEntries;
                        arrayDeque = arrayDeque2;
                    } else {
                        list = restoredEntries;
                        arrayDeque = arrayDeque2;
                        c33744n = backStackEntry;
                        m100248p0(c33747p, c33747p.m100304w().last(), false, null, 6, null);
                    }
                } else {
                    bundle = finalArgs;
                    arrayDeque = arrayDeque2;
                    destination = destination2;
                    list = list2;
                    c33744n = backStackEntry;
                }
                if (parent == null || parent == node) {
                    break;
                }
                list2 = list;
                c33752u = parent;
                arrayDeque2 = arrayDeque;
                destination2 = destination;
            }
        } else {
            bundle = finalArgs;
            arrayDeque = arrayDeque2;
            destination = destination2;
            list = list2;
            c33744n = backStackEntry;
        }
        C33752u destination3 = arrayDeque.isEmpty() ? destination : ((C33744n) arrayDeque.first()).getDestination();
        while (destination3 != null && c33747p.m100298t(destination3.getId()) == null) {
            C33755x parent2 = destination3.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            if (parent2 != null) {
                ListIterator<C33744n> listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        c33744nPrevious = listIterator2.previous();
                        if (Intrinsics.m123810e(c33744nPrevious.getDestination(), parent2)) {
                            break;
                        }
                    } else {
                        c33744nPrevious = null;
                        break;
                    }
                }
                C33744n c33744nM100224b2 = c33744nPrevious;
                if (c33744nM100224b2 == null) {
                    c33755x = parent2;
                    c33744nM100224b2 = C33744n.Companion.m100224b(C33744n.INSTANCE, c33747p.context, c33755x, parent2.m100390n(bundle), c33747p.m100258F(), c33747p.viewModel, null, null, 96, null);
                } else {
                    c33755x = parent2;
                }
                arrayDeque.addFirst(c33744nM100224b2);
            } else {
                c33755x = parent2;
            }
            destination3 = c33755x;
        }
        if (!arrayDeque.isEmpty()) {
            destination = ((C33744n) arrayDeque.first()).getDestination();
        }
        while (!c33747p.m100304w().isEmpty() && (c33747p.m100304w().last().getDestination() instanceof C33755x) && ((C33755x) c33747p.m100304w().last().getDestination()).m100411N(destination.getId(), false) == null) {
            m100248p0(c33747p, c33747p.m100304w().last(), false, null, 6, null);
        }
        C33744n c33744nM123131s = c33747p.m100304w().m123131s();
        if (c33744nM123131s == null) {
            c33744nM123131s = (C33744n) arrayDeque.m123131s();
        }
        if (!Intrinsics.m123810e(c33744nM123131s != null ? c33744nM123131s.getDestination() : null, c33747p._graph)) {
            ListIterator<C33744n> listIterator3 = list.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                C33744n c33744nPrevious3 = listIterator3.previous();
                C33752u destination4 = c33744nPrevious3.getDestination();
                C33755x c33755x2 = c33747p._graph;
                Intrinsics.m123812g(c33755x2);
                if (Intrinsics.m123810e(destination4, c33755x2)) {
                    c33744n2 = c33744nPrevious3;
                    break;
                }
            }
            C33744n c33744nM100224b3 = c33744n2;
            if (c33744nM100224b3 == null) {
                C33744n.Companion companion = C33744n.INSTANCE;
                Context context = c33747p.context;
                C33755x c33755x3 = c33747p._graph;
                Intrinsics.m123812g(c33755x3);
                C33755x c33755x4 = c33747p._graph;
                Intrinsics.m123812g(c33755x4);
                c33744nM100224b3 = C33744n.Companion.m100224b(companion, context, c33755x3, c33755x4.m100390n(bundle), c33747p.m100258F(), c33747p.viewModel, null, null, 96, null);
            }
            arrayDeque.addFirst(c33744nM100224b3);
        }
        for (C33744n c33744n3 : arrayDeque) {
            b bVar = c33747p.navigatorState.get(c33747p._navigatorProvider.mo100178e(c33744n3.getDestination().getNavigatorName()));
            if (bVar == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + node.getNavigatorName() + " should already be created").toString());
            }
            bVar.m100311m(c33744n3);
        }
        c33747p.m100304w().addAll(arrayDeque);
        c33747p.m100304w().add(c33744n);
        for (C33744n c33744n4 : CollectionsKt.m123320W0(arrayDeque, c33744n)) {
            C33755x parent3 = c33744n4.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            if (parent3 != null) {
                c33747p.m100266N(c33744n4, c33747p.m100306x(parent3.getId()));
            }
        }
    }

    /* renamed from: o0 */
    public final void m100291o0(C33744n popUpTo, boolean saveState, ArrayDeque<NavBackStackEntryState> savedState) {
        C33748q c33748q;
        InterfaceC5625s0<Set<C33744n>> interfaceC5625s0M100193c;
        Set<C33744n> value;
        C33744n c33744nLast = m100304w().last();
        if (!Intrinsics.m123810e(c33744nLast, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.getDestination() + ", which is not the top of the back stack (" + c33744nLast.getDestination() + ')').toString());
        }
        m100304w().removeLast();
        b bVar = this.navigatorState.get(get_navigatorProvider().mo100178e(c33744nLast.getDestination().getNavigatorName()));
        boolean z14 = true;
        if ((bVar == null || (interfaceC5625s0M100193c = bVar.m100193c()) == null || (value = interfaceC5625s0M100193c.getValue()) == null || !value.contains(c33744nLast)) && !this.parentToChildCount.containsKey(c33744nLast)) {
            z14 = false;
        }
        AbstractC4126q.b bVarMo18744b = c33744nLast.getLifecycle().getState();
        AbstractC4126q.b bVar2 = AbstractC4126q.b.CREATED;
        if (bVarMo18744b.m18755b(bVar2)) {
            if (saveState) {
                c33744nLast.m100222m(bVar2);
                savedState.addFirst(new NavBackStackEntryState(c33744nLast));
            }
            if (z14) {
                c33744nLast.m100222m(bVar2);
            } else {
                c33744nLast.m100222m(AbstractC4126q.b.DESTROYED);
                m100255D0(c33744nLast);
            }
        }
        if (saveState || z14 || (c33748q = this.viewModel) == null) {
            return;
        }
        c33748q.m100327p3(c33744nLast.getId());
    }

    /* renamed from: p */
    public final boolean m100292p(int destinationId) {
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).m100201k(true);
        }
        boolean zM100297s0 = m100297s0(destinationId, null, null, null);
        Iterator<T> it4 = this.navigatorState.values().iterator();
        while (it4.hasNext()) {
            ((b) it4.next()).m100201k(false);
        }
        return zM100297s0 && m100289m0(destinationId, true, false);
    }

    @NotNull
    /* renamed from: q */
    public C33750s m100293q() {
        return new C33750s(this);
    }

    @NotNull
    /* renamed from: q0 */
    public final List<C33744n> m100294q0() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            Set<C33744n> value = ((b) it.next()).m100193c().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                C33744n c33744n = (C33744n) obj;
                if (!arrayList.contains(c33744n) && !c33744n.getMaxLifecycle().m18755b(AbstractC4126q.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        ArrayDeque<C33744n> arrayDequeM100304w = m100304w();
        ArrayList arrayList3 = new ArrayList();
        for (C33744n c33744n2 : arrayDequeM100304w) {
            C33744n c33744n3 = c33744n2;
            if (!arrayList.contains(c33744n3) && c33744n3.getMaxLifecycle().m18755b(AbstractC4126q.b.STARTED)) {
                arrayList3.add(c33744n2);
            }
        }
        C41068k.m123544E(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((C33744n) obj2).getDestination() instanceof C33755x)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    /* renamed from: r */
    public final boolean m100295r() {
        while (!m100304w().isEmpty() && (m100304w().last().getDestination() instanceof C33755x)) {
            m100248p0(this, m100304w().last(), false, null, 6, null);
        }
        C33744n c33744nM123133u = m100304w().m123133u();
        if (c33744nM123133u != null) {
            this.backStackEntriesToDispatch.add(c33744nM123133u);
        }
        this.dispatchReentrantCount++;
        m100257E0();
        int i14 = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i14;
        if (i14 == 0) {
            List<C33744n> listT1 = CollectionsKt.m123358t1(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (C33744n c33744n : listT1) {
                Iterator<c> it = this.onDestinationChangedListeners.iterator();
                while (it.hasNext()) {
                    it.next().m100312a(this, c33744n.getDestination(), c33744n.getArguments());
                }
                this._currentBackStackEntryFlow.mo25601h(c33744n);
            }
            this._visibleEntries.mo25601h(m100294q0());
        }
        return c33744nM123133u != null;
    }

    /* renamed from: r0 */
    public void m100296r0(Bundle navState) {
        if (navState == null) {
            return;
        }
        navState.setClassLoader(this.context.getClassLoader());
        this.navigatorStateToRestore = navState.getBundle("android-support-nav:controller:navigatorState");
        this.backStackToRestore = navState.getParcelableArray("android-support-nav:controller:backStack");
        this.backStackStates.clear();
        int[] intArray = navState.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList<String> stringArrayList = navState.getStringArrayList("android-support-nav:controller:backStackIds");
        if (intArray != null && stringArrayList != null) {
            int length = intArray.length;
            int i14 = 0;
            int i15 = 0;
            while (i14 < length) {
                this.backStackMap.put(Integer.valueOf(intArray[i14]), stringArrayList.get(i15));
                i14++;
                i15++;
            }
        }
        ArrayList<String> stringArrayList2 = navState.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String id4 : stringArrayList2) {
                Parcelable[] parcelableArray = navState.getParcelableArray("android-support-nav:controller:backStackStates:" + id4);
                if (parcelableArray != null) {
                    Map<String, ArrayDeque<NavBackStackEntryState>> map = this.backStackStates;
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    ArrayDeque<NavBackStackEntryState> arrayDeque = new ArrayDeque<>(parcelableArray.length);
                    Iterator itM123776a = ArrayIteratorKt.m123776a(parcelableArray);
                    while (itM123776a.hasNext()) {
                        Parcelable parcelable = (Parcelable) itM123776a.next();
                        if (parcelable == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        }
                        arrayDeque.add((NavBackStackEntryState) parcelable);
                    }
                    map.put(id4, arrayDeque);
                }
            }
        }
        this.deepLinkHandled = navState.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    /* renamed from: s */
    public void mo100021s(boolean enabled) {
        this.enableOnBackPressedCallback = enabled;
        m100259F0();
    }

    /* renamed from: s0 */
    public final boolean m100297s0(int id4, Bundle args, C33725d0 navOptions, AbstractC33737j0.a navigatorExtras) {
        C33744n c33744n;
        C33752u destination;
        if (!this.backStackMap.containsKey(Integer.valueOf(id4))) {
            return false;
        }
        String str = this.backStackMap.get(Integer.valueOf(id4));
        C41068k.m123549J(this.backStackMap.values(), new n(str));
        List<C33744n> listM100265L = m100265L((ArrayDeque) TypeIntrinsics.m123875d(this.backStackStates).remove(str));
        ArrayList<List<C33744n>> arrayList = new ArrayList();
        ArrayList<C33744n> arrayList2 = new ArrayList();
        for (Object obj : listM100265L) {
            if (!(((C33744n) obj).getDestination() instanceof C33755x)) {
                arrayList2.add(obj);
            }
        }
        for (C33744n c33744n2 : arrayList2) {
            List list = (List) CollectionsKt.m123306I0(arrayList);
            if (Intrinsics.m123810e((list == null || (c33744n = (C33744n) CollectionsKt.m123304G0(list)) == null || (destination = c33744n.getDestination()) == null) ? null : destination.getNavigatorName(), c33744n2.getDestination().getNavigatorName())) {
                list.add(c33744n2);
            } else {
                arrayList.add(C41063f.m123533t(c33744n2));
            }
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        for (List<C33744n> list2 : arrayList) {
            C33747p c33747p = this;
            Bundle bundle = args;
            c33747p.m100280c0(this._navigatorProvider.mo100178e(((C33744n) CollectionsKt.m123361v0(list2)).getDestination().getNavigatorName()), list2, navOptions, navigatorExtras, new o(booleanRef, listM100265L, new Ref.IntRef(), c33747p, bundle));
            args = bundle;
            this = c33747p;
        }
        return booleanRef.f160321d;
    }

    /* renamed from: t */
    public final C33752u m100298t(int destinationId) {
        C33752u destination;
        C33755x c33755x = this._graph;
        if (c33755x == null) {
            return null;
        }
        Intrinsics.m123812g(c33755x);
        if (c33755x.getId() == destinationId) {
            return this._graph;
        }
        C33744n c33744nM123133u = m100304w().m123133u();
        if (c33744nM123133u == null || (destination = c33744nM123133u.getDestination()) == null) {
            destination = this._graph;
            Intrinsics.m123812g(destination);
        }
        return m100300u(destination, destinationId);
    }

    /* renamed from: t0 */
    public Bundle m100299t0() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, AbstractC33737j0<? extends C33752u>> entry : this._navigatorProvider.m100179f().entrySet()) {
            String key = entry.getKey();
            Bundle bundleMo100168i = entry.getValue().mo100168i();
            if (bundleMo100168i != null) {
                arrayList.add(key);
                bundle2.putBundle(key, bundleMo100168i);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        }
        if (!m100304w().isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[m100304w().size()];
            Iterator<C33744n> it = m100304w().iterator();
            int i14 = 0;
            while (it.hasNext()) {
                parcelableArr[i14] = new NavBackStackEntryState(it.next());
                i14++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i15 = 0;
            for (Map.Entry<Integer, String> entry2 : this.backStackMap.entrySet()) {
                int iIntValue = entry2.getKey().intValue();
                String value = entry2.getValue();
                iArr[i15] = iIntValue;
                arrayList2.add(value);
                i15++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry<String, ArrayDeque<NavBackStackEntryState>> entry3 : this.backStackStates.entrySet()) {
                String key2 = entry3.getKey();
                ArrayDeque<NavBackStackEntryState> value2 = entry3.getValue();
                arrayList3.add(key2);
                Parcelable[] parcelableArr2 = new Parcelable[value2.size()];
                int i16 = 0;
                for (NavBackStackEntryState navBackStackEntryState : value2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    parcelableArr2[i16] = navBackStackEntryState;
                    i16 = i17;
                }
                bundle.putParcelableArray("android-support-nav:controller:backStackStates:" + key2, parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (this.deepLinkHandled) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.deepLinkHandled);
        }
        return bundle;
    }

    /* renamed from: u */
    public final C33752u m100300u(C33752u c33752u, int i14) {
        C33755x parent;
        if (c33752u.getId() == i14) {
            return c33752u;
        }
        if (c33752u instanceof C33755x) {
            parent = (C33755x) c33752u;
        } else {
            parent = c33752u.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
            Intrinsics.m123812g(parent);
        }
        return parent.m100410M(i14);
    }

    /* renamed from: u0 */
    public void m100301u0(int graphResId) {
        m100307x0(m100260G().m100046b(graphResId), null);
    }

    /* renamed from: v */
    public final String m100302v(int[] deepLink) {
        C33755x c33755x;
        C33755x c33755x2 = this._graph;
        int length = deepLink.length;
        int i14 = 0;
        while (true) {
            C33752u c33752uM100410M = null;
            if (i14 >= length) {
                return null;
            }
            int i15 = deepLink[i14];
            if (i14 == 0) {
                C33755x c33755x3 = this._graph;
                Intrinsics.m123812g(c33755x3);
                if (c33755x3.getId() == i15) {
                    c33752uM100410M = this._graph;
                }
            } else {
                Intrinsics.m123812g(c33755x2);
                c33752uM100410M = c33755x2.m100410M(i15);
            }
            if (c33752uM100410M == null) {
                return C33752u.INSTANCE.m100400b(this.context, i15);
            }
            if (i14 != deepLink.length - 1 && (c33752uM100410M instanceof C33755x)) {
                while (true) {
                    c33755x = (C33755x) c33752uM100410M;
                    Intrinsics.m123812g(c33755x);
                    if (!(c33755x.m100410M(c33755x.getStartDestId()) instanceof C33755x)) {
                        break;
                    }
                    c33752uM100410M = c33755x.m100410M(c33755x.getStartDestId());
                }
                c33755x2 = c33755x;
            }
            i14++;
        }
    }

    /* renamed from: v0 */
    public void m100303v0(int graphResId, Bundle startDestinationArgs) {
        m100307x0(m100260G().m100046b(graphResId), startDestinationArgs);
    }

    @NotNull
    /* renamed from: w */
    public ArrayDeque<C33744n> m100304w() {
        return this.backQueue;
    }

    /* renamed from: w0 */
    public void m100305w0(@NotNull C33755x graph) {
        Intrinsics.checkNotNullParameter(graph, "graph");
        m100307x0(graph, null);
    }

    @NotNull
    /* renamed from: x */
    public C33744n m100306x(int destinationId) {
        C33744n c33744nPrevious;
        ArrayDeque<C33744n> arrayDequeM100304w = m100304w();
        ListIterator<C33744n> listIterator = arrayDequeM100304w.listIterator(arrayDequeM100304w.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c33744nPrevious = null;
                break;
            }
            c33744nPrevious = listIterator.previous();
            if (c33744nPrevious.getDestination().getId() == destinationId) {
                break;
            }
        }
        C33744n c33744n = c33744nPrevious;
        if (c33744n != null) {
            return c33744n;
        }
        throw new IllegalArgumentException(("No destination with ID " + destinationId + " is on the NavController's back stack. The current destination is " + m100252C()).toString());
    }

    /* renamed from: x0 */
    public void m100307x0(@NotNull C33755x graph, Bundle startDestinationArgs) {
        C33747p c33747p;
        Intrinsics.checkNotNullParameter(graph, "graph");
        if (!Intrinsics.m123810e(this._graph, graph)) {
            C33755x c33755x = this._graph;
            if (c33755x != null) {
                for (Integer id4 : new ArrayList(this.backStackMap.keySet())) {
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    m100292p(id4.intValue());
                }
                c33747p = this;
                m100246n0(c33747p, c33755x.getId(), true, false, 4, null);
            } else {
                c33747p = this;
            }
            c33747p._graph = graph;
            c33747p.m100282e0(startDestinationArgs);
            return;
        }
        int iM6002o = graph.m100414R().m6002o();
        for (int i14 = 0; i14 < iM6002o; i14++) {
            C33752u newDestination = graph.m100414R().m6003p(i14);
            C33755x c33755x2 = this._graph;
            Intrinsics.m123812g(c33755x2);
            c33755x2.m100414R().m6001n(i14, newDestination);
            ArrayDeque<C33744n> arrayDequeM100304w = m100304w();
            ArrayList<C33744n> arrayList = new ArrayList();
            for (C33744n c33744n : arrayDequeM100304w) {
                C33744n c33744n2 = c33744n;
                if (newDestination != null && c33744n2.getDestination().getId() == newDestination.getId()) {
                    arrayList.add(c33744n);
                }
            }
            for (C33744n c33744n3 : arrayList) {
                Intrinsics.checkNotNullExpressionValue(newDestination, "newDestination");
                c33744n3.m100221l(newDestination);
            }
        }
    }

    @NotNull
    /* renamed from: y */
    public final C33744n m100308y(@NotNull String route) {
        C33744n c33744nPrevious;
        Intrinsics.checkNotNullParameter(route, "route");
        ArrayDeque<C33744n> arrayDequeM100304w = m100304w();
        ListIterator<C33744n> listIterator = arrayDequeM100304w.listIterator(arrayDequeM100304w.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c33744nPrevious = null;
                break;
            }
            c33744nPrevious = listIterator.previous();
            if (Intrinsics.m123810e(c33744nPrevious.getDestination().getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String(), route)) {
                break;
            }
        }
        C33744n c33744n = c33744nPrevious;
        if (c33744n != null) {
            return c33744n;
        }
        throw new IllegalArgumentException(("No destination with route " + route + " is on the NavController's back stack. The current destination is " + m100252C()).toString());
    }

    /* renamed from: y0 */
    public void mo100022y0(@NotNull InterfaceC4149x owner) {
        AbstractC4126q lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (Intrinsics.m123810e(owner, this.lifecycleOwner)) {
            return;
        }
        InterfaceC4149x interfaceC4149x = this.lifecycleOwner;
        if (interfaceC4149x != null && (lifecycle = interfaceC4149x.getLifecycle()) != null) {
            lifecycle.mo18746d(this.lifecycleObserver);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().mo18743a(this.lifecycleObserver);
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: z0 */
    public void mo100023z0(@NotNull C1525t dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        if (Intrinsics.m123810e(dispatcher, this.onBackPressedDispatcher)) {
            return;
        }
        InterfaceC4149x interfaceC4149x = this.lifecycleOwner;
        if (interfaceC4149x == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        this.onBackPressedCallback.remove();
        this.onBackPressedDispatcher = dispatcher;
        dispatcher.m4805i(interfaceC4149x, this.onBackPressedCallback);
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        lifecycle.mo18746d(this.lifecycleObserver);
        lifecycle.mo18743a(this.lifecycleObserver);
    }
}

package p559r0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.C53476o1;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p523q0.InterfaceC61733e;
import p627u0.C74598a;
import p627u0.C74601d;
import p627u0.C74602e;

/* compiled from: PersistentVectorBuilder.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0012\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0001\u0010\u001eJ\u0017\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 JA\u0010%\u001a\u00020$2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b%\u0010&JA\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J?\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010+\u001a\u00020\n2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070,H\u0002¢\u0006\u0004\b.\u0010/JG\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0014\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002¢\u0006\u0004\b2\u00103JO\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0014\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060,H\u0002¢\u0006\u0004\b5\u00106J1\u00108\u001a\u00020$2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b8\u00109JI\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J]\u0010C\u001a\u00020$2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u00107\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bC\u0010DJW\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010E\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bF\u0010GJm\u0010J\u001a\u00020$2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u00107\u001a\u00020\n2\u000e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010I\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\bL\u0010MJ;\u0010N\u001a\u0004\u0018\u00010\u00072\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\bN\u0010OJ?\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010P\u001a\u00020:H\u0002¢\u0006\u0004\bQ\u0010RJ1\u0010S\u001a\u00020$2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\bS\u0010TJA\u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010P\u001a\u00020:H\u0002¢\u0006\u0004\bU\u0010RJ#\u0010X\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150VH\u0002¢\u0006\u0004\bX\u0010YJ1\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\bZ\u0010\u001cJ7\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00107\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b[\u0010\\J3\u0010_\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u0006\u0010]\u001a\u00020\n2\u0006\u0010^\u001a\u00020:H\u0002¢\u0006\u0004\b_\u0010`JC\u0010b\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020:H\u0002¢\u0006\u0004\bb\u0010cJw\u0010g\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010d\u001a\u00020\n2\u0006\u0010^\u001a\u00020:2\u0014\u0010f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060e2\u0014\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060eH\u0002¢\u0006\u0004\bg\u0010hJG\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010i\u001a\u00028\u00002\u0006\u0010j\u001a\u00020:H\u0002¢\u0006\u0004\bk\u0010=J%\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060l2\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\nH\u0000¢\u0006\u0004\bo\u0010\u000fJ\u0015\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010sJ\u001d\u0010t\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010r\u001a\u00020$2\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010vJ%\u0010t\u001a\u00020\u00152\u0006\u00107\u001a\u00020\n2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0016¢\u0006\u0004\bt\u0010wJ\u0018\u0010x\u001a\u00028\u00002\u0006\u00107\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00028\u00002\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\bz\u0010yJ\u001d\u0010{\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0016¢\u0006\u0004\b{\u0010uJ!\u0010|\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V¢\u0006\u0004\b|\u0010YJ \u0010}\u001a\u00028\u00002\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u007fH\u0096\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u00012\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0083\u0001\u0010nR\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R!\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u0087\u0001R \u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0087\u0001R'\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010\u000f\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R<\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0011\u0010\u0092\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0087\u0001\u001a\u0005\b\u0094\u0001\u0010 R7\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000f\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\bz\u0010\u0087\u0001\u001a\u0005\b\u0095\u0001\u0010 R(\u0010\u0010\u001a\u00020\n2\u0007\u0010\u0092\u0001\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u008a\u0001\u001a\u0005\b\u0097\u0001\u0010\u000f¨\u0006\u0098\u0001"}, m122960d2 = {"Lr0/f;", "E", "Lkotlin/collections/AbstractMutableList;", "Lq0/e$a;", "Lq0/e;", "vector", "", "", "vectorRoot", "vectorTail", "", "rootShift", "<init>", "(Lq0/e;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "W", "()I", "size", "b0", "(I)I", "a0", "buffer", "", "y", "([Ljava/lang/Object;)Z", "B", "([Ljava/lang/Object;)[Ljava/lang/Object;", "distance", "C", "([Ljava/lang/Object;I)[Ljava/lang/Object;", ModuleResponse.JSON_PROPERTY_ELEMENT, "(Ljava/lang/Object;)[Ljava/lang/Object;", "D", "()[Ljava/lang/Object;", "root", "filledTail", "newTail", "", "L", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "tail", "shift", "M", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "bufferIndex", "", "sourceIterator", "o", "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;", "rootSize", "buffers", "K", "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "buffersIterator", "J", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "w", "([Ljava/lang/Object;ILjava/lang/Object;)V", "Lr0/d;", "elementCarry", Defaults.ABLY_VERSION_PARAM, "([Ljava/lang/Object;IILjava/lang/Object;Lr0/d;)[Ljava/lang/Object;", "", "elements", "rightShift", "nullBuffers", "nextBuffer", "u", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "startLeafIndex", "Y", "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "startBuffer", "startBufferSize", "Z", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "n", "(I)[Ljava/lang/Object;", "U", "([Ljava/lang/Object;III)Ljava/lang/Object;", "tailCarry", "T", "([Ljava/lang/Object;IILr0/d;)[Ljava/lang/Object;", "H", "([Ljava/lang/Object;II)V", "G", "Lkotlin/Function1;", "predicate", "Q", "(Lkotlin/jvm/functions/Function1;)Z", "V", "F", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "tailSize", "bufferRef", "R", "(Lkotlin/jvm/functions/Function1;ILr0/d;)I", "bufferSize", "P", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILr0/d;)I", "toBufferSize", "", "recyclableBuffers", "N", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILr0/d;Ljava/util/List;Ljava/util/List;)I", "e", "oldElementCarry", "X", "", "A", "(I)Ljava/util/ListIterator;", "p", "build", "()Lq0/e;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/lang/Object;)V", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "j", "removeAll", "S", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "d", "Lq0/e;", "[Ljava/lang/Object;", PhoneLaunchActivity.TAG, "g", "I", "s", "setRootShift$runtime_release", "(I)V", "Lu0/e;", "h", "Lu0/e;", "ownership", "<set-?>", "i", "q", "t", "k", "b", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r0.f */
/* loaded from: classes.dex */
public final class C63498f<E> extends AbstractMutableList<E> implements InterfaceC61733e.a<E> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC61733e<? extends E> vector;

    /* renamed from: e, reason: from kotlin metadata */
    public Object[] vectorRoot;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Object[] vectorTail;

    /* renamed from: g, reason: from kotlin metadata */
    public int rootShift;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public C74602e ownership = new C74602e();

    /* renamed from: i, reason: from kotlin metadata */
    public Object[] root;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Object[] tail;

    /* renamed from: k, reason: from kotlin metadata */
    public int size;

    /* compiled from: PersistentVectorBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "E", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: r0.f$a */
    public static final class a extends Lambda implements Function1<E, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection<E> f253326d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Collection<? extends E> collection) {
            super(1);
            this.f253326d = collection;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(E e14) {
            return Boolean.valueOf(this.f253326d.contains(e14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return invoke((a) obj);
        }
    }

    public C63498f(@NotNull InterfaceC61733e<? extends E> interfaceC61733e, Object[] objArr, @NotNull Object[] objArr2, int i14) {
        this.vector = interfaceC61733e;
        this.vectorRoot = objArr;
        this.vectorTail = objArr2;
        this.rootShift = i14;
        this.root = this.vectorRoot;
        this.tail = this.vectorTail;
        this.size = this.vector.size();
    }

    /* renamed from: G */
    private final Object[] m197686G(Object[] root, int shift, int rootSize, C63496d tailCarry) {
        Object[] objArrM197686G;
        int iM197733a = C63504l.m197733a(rootSize - 1, shift);
        if (shift == 5) {
            tailCarry.m197673b(root[iM197733a]);
            objArrM197686G = null;
        } else {
            Object obj = root[iM197733a];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM197686G = m197686G((Object[]) obj, shift - 5, rootSize, tailCarry);
        }
        if (objArrM197686G == null && iM197733a == 0) {
            return null;
        }
        Object[] objArrM197692B = m197692B(root);
        objArrM197692B[iM197733a] = objArrM197686G;
        return objArrM197692B;
    }

    /* renamed from: T */
    private final Object[] m197687T(Object[] root, int shift, int index, C63496d tailCarry) {
        int iM197733a = C63504l.m197733a(index, shift);
        if (shift == 0) {
            Object obj = root[iM197733a];
            Object[] objArrM123154l = ArraysKt___ArraysJvmKt.m123154l(root, m197692B(root), iM197733a, iM197733a + 1, 32);
            objArrM123154l[31] = tailCarry.getValue();
            tailCarry.m197673b(obj);
            return objArrM123154l;
        }
        int iM197733a2 = root[31] == null ? C63504l.m197733a(m197688W() - 1, shift) : 31;
        Object[] objArrM197692B = m197692B(root);
        int i14 = shift - 5;
        int i15 = iM197733a + 1;
        if (i15 <= iM197733a2) {
            while (true) {
                Object obj2 = objArrM197692B[iM197733a2];
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrM197692B[iM197733a2] = m197687T((Object[]) obj2, i14, 0, tailCarry);
                if (iM197733a2 == i15) {
                    break;
                }
                iM197733a2--;
            }
        }
        Object obj3 = objArrM197692B[iM197733a];
        Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM197692B[iM197733a] = m197687T((Object[]) obj3, i14, index, tailCarry);
        return objArrM197692B;
    }

    /* renamed from: W */
    private final int m197688W() {
        if (size() <= 32) {
            return 0;
        }
        return C63504l.m197736d(size());
    }

    /* renamed from: n */
    private final Object[] m197689n(int index) {
        if (m197688W() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        Intrinsics.m123812g(objArr);
        for (int i14 = this.rootShift; i14 > 0; i14 -= 5) {
            Object[] objArr2 = objArr[C63504l.m197733a(index, i14)];
            Intrinsics.m123813h(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    /* renamed from: v */
    private final Object[] m197690v(Object[] root, int shift, int index, Object element, C63496d elementCarry) {
        Object obj;
        int iM197733a = C63504l.m197733a(index, shift);
        if (shift == 0) {
            elementCarry.m197673b(root[31]);
            Object[] objArrM123154l = ArraysKt___ArraysJvmKt.m123154l(root, m197692B(root), iM197733a + 1, iM197733a, 31);
            objArrM123154l[iM197733a] = element;
            return objArrM123154l;
        }
        Object[] objArrM197692B = m197692B(root);
        int i14 = shift - 5;
        Object obj2 = objArrM197692B[iM197733a];
        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrM197692B[iM197733a] = m197690v((Object[]) obj2, i14, index, element, elementCarry);
        while (true) {
            iM197733a++;
            if (iM197733a >= 32 || (obj = objArrM197692B[iM197733a]) == null) {
                break;
            }
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM197692B[iM197733a] = m197690v((Object[]) obj, i14, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrM197692B;
    }

    /* renamed from: A */
    public final ListIterator<Object[]> m197691A(int index) {
        Object[] objArr = this.root;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iM197688W = m197688W() >> 5;
        C74601d.m234692b(index, iM197688W);
        int i14 = this.rootShift;
        return i14 == 0 ? new C63501i(objArr, index) : new C63503k(objArr, index, iM197688W, i14 / 5);
    }

    /* renamed from: B */
    public final Object[] m197692B(Object[] buffer) {
        return buffer == null ? m197694D() : m197721y(buffer) ? buffer : ArraysKt___ArraysJvmKt.m123158p(buffer, m197694D(), 0, 0, C41123b.m123974l(buffer.length, 32), 6, null);
    }

    /* renamed from: C */
    public final Object[] m197693C(Object[] buffer, int distance) {
        return m197721y(buffer) ? ArraysKt___ArraysJvmKt.m123154l(buffer, buffer, distance, 0, 32 - distance) : ArraysKt___ArraysJvmKt.m123154l(buffer, m197694D(), distance, 0, 32 - distance);
    }

    /* renamed from: D */
    public final Object[] m197694D() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ownership;
        return objArr;
    }

    /* renamed from: E */
    public final Object[] m197695E(Object element) {
        Object[] objArr = new Object[33];
        objArr[0] = element;
        objArr[32] = this.ownership;
        return objArr;
    }

    /* renamed from: F */
    public final Object[] m197696F(Object[] root, int index, int shift) {
        if (!(shift >= 0)) {
            C53476o1.m167579a("shift should be positive");
        }
        if (shift == 0) {
            return root;
        }
        int iM197733a = C63504l.m197733a(index, shift);
        Object obj = root[iM197733a];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objM197696F = m197696F((Object[]) obj, index, shift - 5);
        if (iM197733a < 31) {
            int i14 = iM197733a + 1;
            if (root[i14] != null) {
                if (m197721y(root)) {
                    ArraysKt___ArraysJvmKt.m123164v(root, null, i14, 32);
                }
                root = ArraysKt___ArraysJvmKt.m123154l(root, m197694D(), 0, 0, i14);
            }
        }
        if (objM197696F == root[iM197733a]) {
            return root;
        }
        Object[] objArrM197692B = m197692B(root);
        objArrM197692B[iM197733a] = objM197696F;
        return objArrM197692B;
    }

    /* renamed from: H */
    public final void m197697H(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            this.root = null;
            if (root == null) {
                root = new Object[0];
            }
            this.tail = root;
            this.size = rootSize;
            this.rootShift = shift;
            return;
        }
        C63496d c63496d = new C63496d(null);
        Intrinsics.m123812g(root);
        Object[] objArrM197686G = m197686G(root, shift, rootSize, c63496d);
        Intrinsics.m123812g(objArrM197686G);
        Object value = c63496d.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.tail = (Object[]) value;
        this.size = rootSize;
        if (objArrM197686G[1] == null) {
            this.root = (Object[]) objArrM197686G[0];
            this.rootShift = shift - 5;
        } else {
            this.root = objArrM197686G;
            this.rootShift = shift;
        }
    }

    /* renamed from: J */
    public final Object[] m197698J(Object[] root, int rootSize, int shift, Iterator<Object[]> buffersIterator) {
        if (!buffersIterator.hasNext()) {
            C53476o1.m167579a("invalid buffersIterator");
        }
        if (!(shift >= 0)) {
            C53476o1.m167579a("negative shift");
        }
        if (shift == 0) {
            return buffersIterator.next();
        }
        Object[] objArrM197692B = m197692B(root);
        int iM197733a = C63504l.m197733a(rootSize, shift);
        int i14 = shift - 5;
        objArrM197692B[iM197733a] = m197698J((Object[]) objArrM197692B[iM197733a], rootSize, i14, buffersIterator);
        while (true) {
            iM197733a++;
            if (iM197733a >= 32 || !buffersIterator.hasNext()) {
                break;
            }
            objArrM197692B[iM197733a] = m197698J((Object[]) objArrM197692B[iM197733a], 0, i14, buffersIterator);
        }
        return objArrM197692B;
    }

    /* renamed from: K */
    public final Object[] m197699K(Object[] root, int rootSize, Object[][] buffers) {
        Iterator<Object[]> itM123776a = ArrayIteratorKt.m123776a(buffers);
        int i14 = rootSize >> 5;
        int i15 = this.rootShift;
        Object[] objArrM197698J = i14 < (1 << i15) ? m197698J(root, rootSize, i15, itM123776a) : m197692B(root);
        while (itM123776a.hasNext()) {
            this.rootShift += 5;
            objArrM197698J = m197695E(objArrM197698J);
            int i16 = this.rootShift;
            m197698J(objArrM197698J, 1 << i16, i16, itM123776a);
        }
        return objArrM197698J;
    }

    /* renamed from: L */
    public final void m197700L(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i14 = this.rootShift;
        if (size > (1 << i14)) {
            this.root = m197701M(m197695E(root), filledTail, this.rootShift + 5);
            this.tail = newTail;
            this.rootShift += 5;
            this.size = size() + 1;
            return;
        }
        if (root == null) {
            this.root = filledTail;
            this.tail = newTail;
            this.size = size() + 1;
        } else {
            this.root = m197701M(root, filledTail, i14);
            this.tail = newTail;
            this.size = size() + 1;
        }
    }

    /* renamed from: M */
    public final Object[] m197701M(Object[] root, Object[] tail, int shift) {
        int iM197733a = C63504l.m197733a(size() - 1, shift);
        Object[] objArrM197692B = m197692B(root);
        if (shift == 5) {
            objArrM197692B[iM197733a] = tail;
            return objArrM197692B;
        }
        objArrM197692B[iM197733a] = m197701M((Object[]) objArrM197692B[iM197733a], tail, shift - 5);
        return objArrM197692B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public final int m197702N(Function1<? super E, Boolean> predicate, Object[] buffer, int bufferSize, int toBufferSize, C63496d bufferRef, List<Object[]> recyclableBuffers, List<Object[]> buffers) {
        if (m197721y(buffer)) {
            recyclableBuffers.add(buffer);
        }
        Object value = bufferRef.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        Object[] objArrRemove = objArr;
        for (int i14 = 0; i14 < bufferSize; i14++) {
            Object obj = buffer[i14];
            if (!predicate.invoke(obj).booleanValue()) {
                if (toBufferSize == 32) {
                    objArrRemove = !recyclableBuffers.isEmpty() ? recyclableBuffers.remove(recyclableBuffers.size() - 1) : m197694D();
                    toBufferSize = 0;
                }
                objArrRemove[toBufferSize] = obj;
                toBufferSize++;
            }
        }
        bufferRef.m197673b(objArrRemove);
        if (objArr != bufferRef.getValue()) {
            buffers.add(objArr);
        }
        return toBufferSize;
    }

    /* renamed from: P */
    public final int m197703P(Function1<? super E, Boolean> predicate, Object[] buffer, int bufferSize, C63496d bufferRef) {
        Object[] objArrM197692B = buffer;
        int i14 = bufferSize;
        boolean z14 = false;
        for (int i15 = 0; i15 < bufferSize; i15++) {
            Object obj = buffer[i15];
            if (predicate.invoke(obj).booleanValue()) {
                if (!z14) {
                    objArrM197692B = m197692B(buffer);
                    z14 = true;
                    i14 = i15;
                }
            } else if (z14) {
                objArrM197692B[i14] = obj;
                i14++;
            }
        }
        bufferRef.m197673b(objArrM197692B);
        return i14;
    }

    /* renamed from: Q */
    public final boolean m197704Q(Function1<? super E, Boolean> predicate) {
        Object[] objArrM197698J;
        int iM197712a0 = m197712a0();
        C63496d c63496d = new C63496d(null);
        if (this.root == null) {
            return m197705R(predicate, iM197712a0, c63496d) != iM197712a0;
        }
        ListIterator<Object[]> listIteratorM197691A = m197691A(0);
        int iM197703P = 32;
        while (iM197703P == 32 && listIteratorM197691A.hasNext()) {
            iM197703P = m197703P(predicate, listIteratorM197691A.next(), 32, c63496d);
        }
        if (iM197703P == 32) {
            C74598a.m234687a(!listIteratorM197691A.hasNext());
            int iM197705R = m197705R(predicate, iM197712a0, c63496d);
            if (iM197705R == 0) {
                m197697H(this.root, size(), this.rootShift);
            }
            return iM197705R != iM197712a0;
        }
        int iPreviousIndex = listIteratorM197691A.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iM197702N = iM197703P;
        while (listIteratorM197691A.hasNext()) {
            iM197702N = m197702N(predicate, listIteratorM197691A.next(), 32, iM197702N, c63496d, arrayList2, arrayList);
        }
        int iM197702N2 = m197702N(predicate, this.tail, iM197712a0, iM197702N, c63496d, arrayList2, arrayList);
        Object value = c63496d.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        ArraysKt___ArraysJvmKt.m123164v(objArr, null, iM197702N2, 32);
        if (arrayList.isEmpty()) {
            objArrM197698J = this.root;
            Intrinsics.m123812g(objArrM197698J);
        } else {
            objArrM197698J = m197698J(this.root, iPreviousIndex, this.rootShift, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.root = m197708V(objArrM197698J, size);
        this.tail = objArr;
        this.size = size + iM197702N2;
        return true;
    }

    /* renamed from: R */
    public final int m197705R(Function1<? super E, Boolean> predicate, int tailSize, C63496d bufferRef) {
        int iM197703P = m197703P(predicate, this.tail, tailSize, bufferRef);
        if (iM197703P == tailSize) {
            C74598a.m234687a(bufferRef.getValue() == this.tail);
            return tailSize;
        }
        Object value = bufferRef.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        ArraysKt___ArraysJvmKt.m123164v(objArr, null, iM197703P, tailSize);
        this.tail = objArr;
        this.size = size() - (tailSize - iM197703P);
        return iM197703P;
    }

    /* renamed from: S */
    public final boolean m197706S(@NotNull Function1<? super E, Boolean> predicate) {
        boolean zM197704Q = m197704Q(predicate);
        if (zM197704Q) {
            ((AbstractList) this).modCount++;
        }
        return zM197704Q;
    }

    /* renamed from: U */
    public final Object m197707U(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        C74598a.m234687a(index < size);
        if (size == 1) {
            Object obj = this.tail[0];
            m197697H(root, rootSize, shift);
            return obj;
        }
        Object[] objArr = this.tail;
        Object obj2 = objArr[index];
        Object[] objArrM123154l = ArraysKt___ArraysJvmKt.m123154l(objArr, m197692B(objArr), index, index + 1, size);
        objArrM123154l[size - 1] = null;
        this.root = root;
        this.tail = objArrM123154l;
        this.size = (rootSize + size) - 1;
        this.rootShift = shift;
        return obj2;
    }

    /* renamed from: V */
    public final Object[] m197708V(Object[] root, int size) {
        if (!((size & 31) == 0)) {
            C53476o1.m167579a("invalid size");
        }
        if (size == 0) {
            this.rootShift = 0;
            return null;
        }
        int i14 = size - 1;
        while (true) {
            int i15 = this.rootShift;
            if ((i14 >> i15) != 0) {
                return m197696F(root, i14, i15);
            }
            this.rootShift = i15 - 5;
            Object[] objArr = root[0];
            Intrinsics.m123813h(objArr, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            root = objArr;
        }
    }

    /* renamed from: X */
    public final Object[] m197709X(Object[] root, int shift, int index, E e14, C63496d oldElementCarry) {
        int iM197733a = C63504l.m197733a(index, shift);
        Object[] objArrM197692B = m197692B(root);
        if (shift != 0) {
            Object obj = objArrM197692B[iM197733a];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrM197692B[iM197733a] = m197709X((Object[]) obj, shift - 5, index, e14, oldElementCarry);
            return objArrM197692B;
        }
        if (objArrM197692B != root) {
            ((AbstractList) this).modCount++;
        }
        oldElementCarry.m197673b(objArrM197692B[iM197733a]);
        objArrM197692B[iM197733a] = e14;
        return objArrM197692B;
    }

    /* renamed from: Y */
    public final Object[] m197710Y(int startLeafIndex, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator<Object[]> listIteratorM197691A = m197691A(m197688W() >> 5);
        while (listIteratorM197691A.previousIndex() != startLeafIndex) {
            Object[] objArrPrevious = listIteratorM197691A.previous();
            ArraysKt___ArraysJvmKt.m123154l(objArrPrevious, nextBuffer, 0, 32 - rightShift, 32);
            nextBuffer = m197693C(objArrPrevious, rightShift);
            nullBuffers--;
            buffers[nullBuffers] = nextBuffer;
        }
        return listIteratorM197691A.previous();
    }

    /* renamed from: Z */
    public final void m197711Z(Collection<? extends E> elements, int index, Object[] startBuffer, int startBufferSize, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArrM197694D;
        if (!(nullBuffers >= 1)) {
            C53476o1.m167579a("requires at least one nullBuffer");
        }
        Object[] objArrM197692B = m197692B(startBuffer);
        buffers[0] = objArrM197692B;
        int i14 = index & 31;
        int size = ((index + elements.size()) - 1) & 31;
        int i15 = (startBufferSize - i14) + size;
        if (i15 < 32) {
            ArraysKt___ArraysJvmKt.m123154l(objArrM197692B, nextBuffer, size + 1, i14, startBufferSize);
        } else {
            int i16 = i15 - 31;
            if (nullBuffers == 1) {
                objArrM197694D = objArrM197692B;
            } else {
                objArrM197694D = m197694D();
                nullBuffers--;
                buffers[nullBuffers] = objArrM197694D;
            }
            int i17 = startBufferSize - i16;
            ArraysKt___ArraysJvmKt.m123154l(objArrM197692B, nextBuffer, 0, i17, startBufferSize);
            ArraysKt___ArraysJvmKt.m123154l(objArrM197692B, objArrM197694D, size + 1, i14, i17);
            nextBuffer = objArrM197694D;
        }
        Iterator<? extends E> it = elements.iterator();
        m197714o(objArrM197692B, i14, it);
        for (int i18 = 1; i18 < nullBuffers; i18++) {
            buffers[i18] = m197714o(m197694D(), 0, it);
        }
        m197714o(nextBuffer, 0, it);
    }

    /* renamed from: a0 */
    public final int m197712a0() {
        return m197713b0(size());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        ((AbstractList) this).modCount++;
        int iM197712a0 = m197712a0();
        if (iM197712a0 < 32) {
            Object[] objArrM197692B = m197692B(this.tail);
            objArrM197692B[iM197712a0] = element;
            this.tail = objArrM197692B;
            this.size = size() + 1;
        } else {
            m197700L(this.root, this.tail, m197695E(element));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iM197712a0 = m197712a0();
        Iterator<? extends E> it = elements.iterator();
        if (32 - iM197712a0 >= elements.size()) {
            this.tail = m197714o(m197692B(this.tail), iM197712a0, it);
            this.size = size() + elements.size();
        } else {
            int size = ((elements.size() + iM197712a0) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = m197714o(m197692B(this.tail), iM197712a0, it);
            for (int i14 = 1; i14 < size; i14++) {
                objArr[i14] = m197714o(m197694D(), 0, it);
            }
            this.root = m197699K(this.root, m197688W(), objArr);
            this.tail = m197714o(m197694D(), 0, it);
            this.size = size() + elements.size();
        }
        return true;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    /* renamed from: b0 */
    public final int m197713b0(int size) {
        return size <= 32 ? size : size - C63504l.m197736d(size);
    }

    @Override // p523q0.InterfaceC61733e.a
    @NotNull
    public InterfaceC61733e<E> build() {
        C63497e c63497e;
        if (this.root == this.vectorRoot && this.tail == this.vectorTail) {
            c63497e = this.vector;
        } else {
            this.ownership = new C74602e();
            Object[] objArr = this.root;
            this.vectorRoot = objArr;
            Object[] objArr2 = this.tail;
            this.vectorTail = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.root;
                Intrinsics.m123812g(objArr3);
                c63497e = new C63497e(objArr3, this.tail, size(), this.rootShift);
            } else if (objArr2.length == 0) {
                c63497e = C63504l.m197734b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.tail, size());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                c63497e = new C63502j(objArrCopyOf);
            }
        }
        this.vector = c63497e;
        return (InterfaceC61733e<E>) c63497e;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        C74601d.m234691a(index, size());
        return (E) m197689n(index)[index & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return listIterator();
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: j */
    public E mo123118j(int index) {
        C74601d.m234691a(index, size());
        ((AbstractList) this).modCount++;
        int iM197688W = m197688W();
        if (index >= iM197688W) {
            return (E) m197707U(this.root, iM197688W, this.rootShift, index - iM197688W);
        }
        C63496d c63496d = new C63496d(this.tail[0]);
        Object[] objArr = this.root;
        Intrinsics.m123812g(objArr);
        m197707U(m197687T(objArr, this.rootShift, index, c63496d), iM197688W, this.rootShift, 0);
        return (E) c63496d.getValue();
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    /* renamed from: o */
    public final Object[] m197714o(Object[] buffer, int bufferIndex, Iterator<? extends Object> sourceIterator) {
        while (bufferIndex < 32 && sourceIterator.hasNext()) {
            buffer[bufferIndex] = sourceIterator.next();
            bufferIndex++;
        }
        return buffer;
    }

    /* renamed from: p */
    public final int m197715p() {
        return ((AbstractList) this).modCount;
    }

    /* renamed from: q, reason: from getter */
    public final Object[] getRoot() {
        return this.root;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        return m197706S(new a(elements));
    }

    /* renamed from: s, reason: from getter */
    public final int getRootShift() {
        return this.rootShift;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        C74601d.m234691a(index, size());
        if (m197688W() > index) {
            C63496d c63496d = new C63496d(null);
            Object[] objArr = this.root;
            Intrinsics.m123812g(objArr);
            this.root = m197709X(objArr, this.rootShift, index, element, c63496d);
            return (E) c63496d.getValue();
        }
        Object[] objArrM197692B = m197692B(this.tail);
        if (objArrM197692B != this.tail) {
            ((AbstractList) this).modCount++;
        }
        int i14 = index & 31;
        E e14 = (E) objArrM197692B[i14];
        objArrM197692B[i14] = element;
        this.tail = objArrM197692B;
        return e14;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final Object[] getTail() {
        return this.tail;
    }

    /* renamed from: u */
    public final void m197719u(Collection<? extends E> elements, int index, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArr;
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        int i14 = index >> 5;
        Object[] objArrM197710Y = m197710Y(i14, rightShift, buffers, nullBuffers, nextBuffer);
        int iM197688W = nullBuffers - (((m197688W() >> 5) - 1) - i14);
        if (iM197688W < nullBuffers) {
            Object[] objArr2 = buffers[iM197688W];
            Intrinsics.m123812g(objArr2);
            objArr = objArr2;
        } else {
            objArr = nextBuffer;
        }
        m197711Z(elements, index, objArrM197710Y, 32, buffers, iM197688W, objArr);
    }

    /* renamed from: w */
    public final void m197720w(Object[] root, int index, E element) {
        int iM197712a0 = m197712a0();
        Object[] objArrM197692B = m197692B(this.tail);
        if (iM197712a0 < 32) {
            ArraysKt___ArraysJvmKt.m123154l(this.tail, objArrM197692B, index + 1, index, iM197712a0);
            objArrM197692B[index] = element;
            this.root = root;
            this.tail = objArrM197692B;
            this.size = size() + 1;
            return;
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        ArraysKt___ArraysJvmKt.m123154l(objArr, objArrM197692B, index + 1, index, 31);
        objArrM197692B[index] = element;
        m197700L(root, objArrM197692B, m197695E(obj));
    }

    /* renamed from: y */
    public final boolean m197721y(Object[] buffer) {
        return buffer.length == 33 && buffer[32] == this.ownership;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int index) {
        C74601d.m234692b(index, size());
        return new C63500h(this, index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        C74601d.m234692b(index, size());
        if (index == size()) {
            add(element);
            return;
        }
        ((AbstractList) this).modCount++;
        int iM197688W = m197688W();
        if (index >= iM197688W) {
            m197720w(this.root, index - iM197688W, element);
            return;
        }
        C63496d c63496d = new C63496d(null);
        Object[] objArr = this.root;
        Intrinsics.m123812g(objArr);
        m197720w(m197690v(objArr, this.rootShift, index, element, c63496d), 0, c63496d.getValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, @NotNull Collection<? extends E> elements) {
        C63498f<E> c63498f;
        Collection<? extends E> collection;
        Object[] objArrM123154l;
        Object[][] objArr;
        C74601d.m234692b(index, size());
        if (index == size()) {
            return addAll(elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i14 = (index >> 5) << 5;
        int size = (((size() - i14) + elements.size()) - 1) / 32;
        if (size == 0) {
            C74598a.m234687a(index >= m197688W());
            int i15 = index & 31;
            int size2 = ((index + elements.size()) - 1) & 31;
            Object[] objArr2 = this.tail;
            Object[] objArrM123154l2 = ArraysKt___ArraysJvmKt.m123154l(objArr2, m197692B(objArr2), size2 + 1, i15, m197712a0());
            m197714o(objArrM123154l2, i15, elements.iterator());
            this.tail = objArrM123154l2;
            this.size = size() + elements.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iM197712a0 = m197712a0();
        int iM197713b0 = m197713b0(size() + elements.size());
        if (index >= m197688W()) {
            objArrM123154l = m197694D();
            objArr = objArr3;
            c63498f = this;
            collection = elements;
            c63498f.m197711Z(collection, index, this.tail, iM197712a0, objArr, size, objArrM123154l);
        } else {
            c63498f = this;
            collection = elements;
            if (iM197713b0 > iM197712a0) {
                int i16 = iM197713b0 - iM197712a0;
                Object[] objArrM197693C = c63498f.m197693C(c63498f.tail, i16);
                c63498f.m197719u(collection, index, i16, objArr3, size, objArrM197693C);
                objArr = objArr3;
                objArrM123154l = objArrM197693C;
            } else {
                int i17 = iM197712a0 - iM197713b0;
                objArrM123154l = ArraysKt___ArraysJvmKt.m123154l(c63498f.tail, c63498f.m197694D(), 0, i17, iM197712a0);
                int i18 = 32 - i17;
                Object[] objArrM197693C2 = c63498f.m197693C(c63498f.tail, i18);
                int i19 = size - 1;
                objArr3[i19] = objArrM197693C2;
                c63498f.m197719u(collection, index, i18, objArr3, i19, objArrM197693C2);
                collection = collection;
                objArr = objArr3;
                c63498f = c63498f;
            }
        }
        c63498f.root = c63498f.m197699K(c63498f.root, i14, objArr);
        c63498f.tail = objArrM123154l;
        c63498f.size = c63498f.size() + collection.size();
        return true;
    }
}

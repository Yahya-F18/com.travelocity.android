package p591s0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import kotlin.C53476o1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import org.jetbrains.annotations.NotNull;
import p627u0.C74598a;
import p627u0.C74602e;
import p627u0.DeltaCounter;

/* compiled from: TrieNode.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b*\b\u0000\u0018\u0000 ]*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0002{\u000fB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J3\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0002\u0010!J?\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J?\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b(\u0010)J?\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-J5\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/JQ\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b4\u00105JK\u00106\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107JS\u00108\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00028\u00002\u0006\u00102\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u00109J]\u0010@\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00028\u00002\u0006\u0010<\u001a\u00028\u00012\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00028\u00002\u0006\u0010?\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b@\u0010AJ-\u0010B\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010-JA\u0010C\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bC\u0010DJ%\u0010F\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010E\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bL\u0010MJ-\u0010N\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\bN\u0010OJ?\u0010P\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bP\u0010QJ%\u0010E\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bE\u0010RJ9\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bS\u0010TJA\u0010U\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\bU\u0010QJ?\u0010Y\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010X\u001a\u00020W2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\bY\u0010ZJ[\u0010[\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0004H\u0002¢\u0006\u0004\b]\u0010^J#\u0010_\u001a\u00020\u00132\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b_\u0010`JW\u0010b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bb\u0010cJ_\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0001\u0010dJ\u000f\u0010e\u001a\u00020\u0004H\u0000¢\u0006\u0004\be\u0010^J\u0017\u0010f\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bf\u0010\u0015J\u0017\u0010g\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bi\u0010hJ#\u0010j\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010&\u001a\u00020\u0004H\u0000¢\u0006\u0004\bj\u0010GJ%\u0010l\u001a\u00020\u00132\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\bl\u0010mJ'\u0010n\u001a\u0004\u0018\u00018\u00012\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\bn\u0010oJQ\u0010p\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u00103\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bp\u0010qJ;\u0010r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\br\u0010sJM\u0010t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bt\u0010uJ3\u0010v\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\bv\u0010wJG\u0010x\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00103\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bx\u0010yJO\u0010z\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010k\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00103\u001a\u00020\u00042\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\bz\u0010uR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010CR\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010|R5\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u000e\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0000@BX\u0080\u000e¢\u0006\r\n\u0004\b4\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0081\u0001"}, m122960d2 = {"Ls0/t;", "K", "V", "", "", "dataMap", "nodeMap", "", "buffer", "Lu0/e;", "ownedBy", "<init>", "(II[Ljava/lang/Object;Lu0/e;)V", "(II[Ljava/lang/Object;)V", "Ls0/t$b;", "b", "()Ls0/t$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "positionMask", "", "r", "(I)Z", "keyIndex", "t", "(I)Ljava/lang/Object;", "W", Element.JSON_PROPERTY_KEY, "value", "s", "(ILjava/lang/Object;Ljava/lang/Object;)Ls0/t;", "owner", "B", "(ILjava/lang/Object;Ljava/lang/Object;Lu0/e;)Ls0/t;", "(ILjava/lang/Object;)Ls0/t;", "Ls0/f;", "mutator", "M", "(ILjava/lang/Object;Ls0/f;)Ls0/t;", "nodeIndex", "newNode", "U", "(IILs0/t;)Ls0/t;", "L", "(ILs0/t;Lu0/e;)Ls0/t;", "S", "(II)Ls0/t;", "J", "(IILu0/e;)Ls0/t;", "newKeyHash", "newKey", "newValue", "shift", "d", "(IIILjava/lang/Object;Ljava/lang/Object;ILu0/e;)[Ljava/lang/Object;", Defaults.ABLY_VERSION_PARAM, "(IIILjava/lang/Object;Ljava/lang/Object;I)Ls0/t;", "C", "(IIILjava/lang/Object;Ljava/lang/Object;ILu0/e;)Ls0/t;", "keyHash1", "key1", "value1", "keyHash2", "key2", "value2", "u", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILu0/e;)Ls0/t;", "R", "I", "(IILs0/f;)Ls0/t;", "i", "j", "(I)Ls0/t;", "A", "(ILs0/f;)Ls0/t;", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Z", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "(Ljava/lang/Object;Ljava/lang/Object;)Ls0/t$b;", "w", "(Ljava/lang/Object;Ljava/lang/Object;Ls0/f;)Ls0/t;", "(Ljava/lang/Object;)Ls0/t;", "z", "(Ljava/lang/Object;Ls0/f;)Ls0/t;", "y", "otherNode", "Lu0/b;", "intersectionCounter", "x", "(Ls0/t;Lu0/b;Lu0/e;)Ls0/t;", "F", "(Ls0/t;IILu0/b;Ls0/f;)Ls0/t;", "e", "()I", "l", "(Ls0/t;)Z", "targetNode", "T", "(Ls0/t;Ls0/t;II)Ls0/t;", "(Ls0/t;Ls0/t;IILu0/e;)Ls0/t;", "m", "q", "n", "(I)I", "O", "N", "keyHash", "k", "(ILjava/lang/Object;I)Z", "o", "(ILjava/lang/Object;I)Ljava/lang/Object;", "E", "(Ls0/t;ILu0/b;Ls0/f;)Ls0/t;", "P", "(ILjava/lang/Object;Ljava/lang/Object;I)Ls0/t$b;", "D", "(ILjava/lang/Object;Ljava/lang/Object;ILs0/f;)Ls0/t;", "Q", "(ILjava/lang/Object;I)Ls0/t;", "G", "(ILjava/lang/Object;ILs0/f;)Ls0/t;", "H", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu0/e;", "<set-?>", "[Ljava/lang/Object;", "p", "()[Ljava/lang/Object;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s0.t */
/* loaded from: classes.dex */
public final class C66944t<K, V> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f267951f = 8;

    /* renamed from: g */
    @NotNull
    public static final C66944t f267952g = new C66944t(0, 0, new Object[0]);

    /* renamed from: a, reason: from kotlin metadata */
    public int dataMap;

    /* renamed from: b, reason: from kotlin metadata */
    public int nodeMap;

    /* renamed from: c, reason: from kotlin metadata */
    public final C74602e ownedBy;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Object[] buffer;

    /* compiled from: TrieNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ls0/t$a;", "", "<init>", "()V", "Ls0/t;", "", "EMPTY", "Ls0/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls0/t;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s0.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C66944t m209851a() {
            return C66944t.f267952g;
        }

        public Companion() {
        }
    }

    /* compiled from: TrieNode.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ls0/t$b;", "K", "V", "", "Ls0/t;", "node", "", "sizeDelta", "<init>", "(Ls0/t;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls0/t;", "()Ls0/t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls0/t;)V", "b", "I", "()I", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s0.t$b */
    public static final class b<K, V> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public C66944t<K, V> node;

        /* renamed from: b, reason: from kotlin metadata */
        public final int sizeDelta;

        public b(@NotNull C66944t<K, V> c66944t, int i14) {
            this.node = c66944t;
            this.sizeDelta = i14;
        }

        @NotNull
        /* renamed from: a */
        public final C66944t<K, V> m209852a() {
            return this.node;
        }

        /* renamed from: b, reason: from getter */
        public final int getSizeDelta() {
            return this.sizeDelta;
        }

        /* renamed from: c */
        public final void m209854c(@NotNull C66944t<K, V> c66944t) {
            this.node = c66944t;
        }
    }

    public C66944t(int i14, int i15, @NotNull Object[] objArr, C74602e c74602e) {
        this.dataMap = i14;
        this.nodeMap = i15;
        this.ownedBy = c74602e;
        this.buffer = objArr;
    }

    /* renamed from: A */
    public final C66944t<K, V> m209803A(int i14, C66930f<K, V> mutator) {
        mutator.m209793j(mutator.size() - 1);
        mutator.m209791g(m209825W(i14));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new C66944t<>(0, 0, C66948x.m209874h(this.buffer, i14), mutator.getOwnership());
        }
        this.buffer = C66948x.m209874h(this.buffer, i14);
        return this;
    }

    /* renamed from: B */
    public final C66944t<K, V> m209804B(int positionMask, K key, V value, C74602e owner) {
        int iM209838n = m209838n(positionMask);
        if (this.ownedBy != owner) {
            return new C66944t<>(positionMask | this.dataMap, this.nodeMap, C66948x.m209873g(this.buffer, iM209838n, key, value), owner);
        }
        this.buffer = C66948x.m209873g(this.buffer, iM209838n, key, value);
        this.dataMap = positionMask | this.dataMap;
        return this;
    }

    /* renamed from: C */
    public final C66944t<K, V> m209805C(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift, C74602e owner) {
        if (this.ownedBy != owner) {
            return new C66944t<>(this.dataMap ^ positionMask, this.nodeMap | positionMask, m209828d(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner), owner);
        }
        this.buffer = m209828d(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner);
        this.dataMap ^= positionMask;
        this.nodeMap |= positionMask;
        return this;
    }

    @NotNull
    /* renamed from: D */
    public final C66944t<K, V> m209806D(int keyHash, K key, V value, int shift, @NotNull C66930f<K, V> mutator) {
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            int iM209838n = m209838n(iM209872f);
            if (Intrinsics.m123810e(key, m209844t(iM209838n))) {
                mutator.m209791g(m209825W(iM209838n));
                return m209825W(iM209838n) == value ? this : m209815M(iM209838n, value, mutator);
            }
            mutator.m209793j(mutator.size() + 1);
            return m209805C(iM209838n, iM209872f, keyHash, key, value, shift, mutator.getOwnership());
        }
        if (!m209842r(iM209872f)) {
            mutator.m209793j(mutator.size() + 1);
            return m209804B(iM209872f, key, value, mutator.getOwnership());
        }
        int iM209817O = m209817O(iM209872f);
        C66944t<K, V> c66944tM209816N = m209816N(iM209817O);
        C66944t<K, V> c66944tM209847w = shift == 30 ? c66944tM209816N.m209847w(key, value, mutator) : c66944tM209816N.m209806D(keyHash, key, value, shift + 5, mutator);
        return c66944tM209816N == c66944tM209847w ? this : m209814L(iM209817O, c66944tM209847w, mutator.getOwnership());
    }

    @NotNull
    /* renamed from: E */
    public final C66944t<K, V> m209807E(@NotNull C66944t<K, V> otherNode, int shift, @NotNull DeltaCounter intersectionCounter, @NotNull C66930f<K, V> mutator) {
        if (this == otherNode) {
            intersectionCounter.m234689b(m209829e());
            return this;
        }
        int i14 = shift;
        if (i14 > 30) {
            return m209848x(otherNode, intersectionCounter, mutator.getOwnership());
        }
        int i15 = this.nodeMap | otherNode.nodeMap;
        int i16 = this.dataMap;
        int i17 = otherNode.dataMap;
        int i18 = (i16 ^ i17) & (~i15);
        int i19 = i16 & i17;
        while (i19 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i19);
            if (Intrinsics.m123810e(m209844t(m209838n(iLowestOneBit)), otherNode.m209844t(otherNode.m209838n(iLowestOneBit)))) {
                i18 |= iLowestOneBit;
            } else {
                i15 |= iLowestOneBit;
            }
            i19 ^= iLowestOneBit;
        }
        int i24 = 0;
        if (!((i15 & i18) == 0)) {
            C53476o1.m167580b("Check failed.");
        }
        C66944t<K, V> c66944t = (Intrinsics.m123810e(this.ownedBy, mutator.getOwnership()) && this.dataMap == i18 && this.nodeMap == i15) ? this : new C66944t<>(i18, i15, new Object[(Integer.bitCount(i18) * 2) + Integer.bitCount(i15)]);
        int i25 = i15;
        int i26 = 0;
        while (i25 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i25);
            Object[] objArr = c66944t.buffer;
            objArr[(objArr.length - 1) - i26] = m209808F(otherNode, iLowestOneBit2, i14, intersectionCounter, mutator);
            i26++;
            i25 ^= iLowestOneBit2;
            i14 = shift;
        }
        while (i18 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i18);
            int i27 = i24 * 2;
            if (otherNode.m209841q(iLowestOneBit3)) {
                int iM209838n = otherNode.m209838n(iLowestOneBit3);
                c66944t.buffer[i27] = otherNode.m209844t(iM209838n);
                c66944t.buffer[i27 + 1] = otherNode.m209825W(iM209838n);
                if (m209841q(iLowestOneBit3)) {
                    intersectionCounter.m234690c(intersectionCounter.getCount() + 1);
                }
            } else {
                int iM209838n2 = m209838n(iLowestOneBit3);
                c66944t.buffer[i27] = m209844t(iM209838n2);
                c66944t.buffer[i27 + 1] = m209825W(iM209838n2);
            }
            i24++;
            i18 ^= iLowestOneBit3;
        }
        return m209836l(c66944t) ? this : otherNode.m209836l(c66944t) ? otherNode : c66944t;
    }

    /* renamed from: F */
    public final C66944t<K, V> m209808F(C66944t<K, V> otherNode, int positionMask, int shift, DeltaCounter intersectionCounter, C66930f<K, V> mutator) {
        if (m209842r(positionMask)) {
            C66944t<K, V> c66944tM209816N = m209816N(m209817O(positionMask));
            if (otherNode.m209842r(positionMask)) {
                return c66944tM209816N.m209807E(otherNode.m209816N(otherNode.m209817O(positionMask)), shift + 5, intersectionCounter, mutator);
            }
            if (!otherNode.m209841q(positionMask)) {
                return c66944tM209816N;
            }
            int iM209838n = otherNode.m209838n(positionMask);
            K kM209844t = otherNode.m209844t(iM209838n);
            V vM209825W = otherNode.m209825W(iM209838n);
            int size = mutator.size();
            C66944t<K, V> c66944tM209806D = c66944tM209816N.m209806D(kM209844t != null ? kM209844t.hashCode() : 0, kM209844t, vM209825W, shift + 5, mutator);
            if (mutator.size() == size) {
                intersectionCounter.m234690c(intersectionCounter.getCount() + 1);
            }
            return c66944tM209806D;
        }
        if (!otherNode.m209842r(positionMask)) {
            int iM209838n2 = m209838n(positionMask);
            K kM209844t2 = m209844t(iM209838n2);
            V vM209825W2 = m209825W(iM209838n2);
            int iM209838n3 = otherNode.m209838n(positionMask);
            K kM209844t3 = otherNode.m209844t(iM209838n3);
            return m209845u(kM209844t2 != null ? kM209844t2.hashCode() : 0, kM209844t2, vM209825W2, kM209844t3 != null ? kM209844t3.hashCode() : 0, kM209844t3, otherNode.m209825W(iM209838n3), shift + 5, mutator.getOwnership());
        }
        C66944t<K, V> c66944tM209816N2 = otherNode.m209816N(otherNode.m209817O(positionMask));
        if (!m209841q(positionMask)) {
            return c66944tM209816N2;
        }
        int iM209838n4 = m209838n(positionMask);
        K kM209844t4 = m209844t(iM209838n4);
        int i14 = shift + 5;
        if (!c66944tM209816N2.m209835k(kM209844t4 != null ? kM209844t4.hashCode() : 0, kM209844t4, i14)) {
            return c66944tM209816N2.m209806D(kM209844t4 != null ? kM209844t4.hashCode() : 0, kM209844t4, m209825W(iM209838n4), i14, mutator);
        }
        intersectionCounter.m234690c(intersectionCounter.getCount() + 1);
        return c66944tM209816N2;
    }

    /* renamed from: G */
    public final C66944t<K, V> m209809G(int keyHash, K key, int shift, @NotNull C66930f<K, V> mutator) {
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            int iM209838n = m209838n(iM209872f);
            if (Intrinsics.m123810e(key, m209844t(iM209838n))) {
                return m209811I(iM209838n, iM209872f, mutator);
            }
        } else if (m209842r(iM209872f)) {
            int iM209817O = m209817O(iM209872f);
            C66944t<K, V> c66944tM209816N = m209816N(iM209817O);
            return m209813K(c66944tM209816N, shift == 30 ? c66944tM209816N.m209850z(key, mutator) : c66944tM209816N.m209809G(keyHash, key, shift + 5, mutator), iM209817O, iM209872f, mutator.getOwnership());
        }
        return this;
    }

    /* renamed from: H */
    public final C66944t<K, V> m209810H(int keyHash, K key, V value, int shift, @NotNull C66930f<K, V> mutator) {
        C66930f<K, V> c66930f;
        C66944t<K, V> c66944tM209810H;
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            int iM209838n = m209838n(iM209872f);
            return (Intrinsics.m123810e(key, m209844t(iM209838n)) && Intrinsics.m123810e(value, m209825W(iM209838n))) ? m209811I(iM209838n, iM209872f, mutator) : this;
        }
        if (!m209842r(iM209872f)) {
            return this;
        }
        int iM209817O = m209817O(iM209872f);
        C66944t<K, V> c66944tM209816N = m209816N(iM209817O);
        if (shift == 30) {
            c66944tM209810H = c66944tM209816N.m209849y(key, value, mutator);
            c66930f = mutator;
        } else {
            c66930f = mutator;
            c66944tM209810H = c66944tM209816N.m209810H(keyHash, key, value, shift + 5, c66930f);
        }
        return m209813K(c66944tM209816N, c66944tM209810H, iM209817O, iM209872f, c66930f.getOwnership());
    }

    /* renamed from: I */
    public final C66944t<K, V> m209811I(int keyIndex, int positionMask, C66930f<K, V> mutator) {
        mutator.m209793j(mutator.size() - 1);
        mutator.m209791g(m209825W(keyIndex));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new C66944t<>(positionMask ^ this.dataMap, this.nodeMap, C66948x.m209874h(this.buffer, keyIndex), mutator.getOwnership());
        }
        this.buffer = C66948x.m209874h(this.buffer, keyIndex);
        this.dataMap ^= positionMask;
        return this;
    }

    /* renamed from: J */
    public final C66944t<K, V> m209812J(int nodeIndex, int positionMask, C74602e owner) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        if (this.ownedBy != owner) {
            return new C66944t<>(this.dataMap, this.nodeMap ^ positionMask, C66948x.m209875i(objArr, nodeIndex), owner);
        }
        this.buffer = C66948x.m209875i(objArr, nodeIndex);
        this.nodeMap ^= positionMask;
        return this;
    }

    /* renamed from: K */
    public final C66944t<K, V> m209813K(C66944t<K, V> targetNode, C66944t<K, V> newNode, int nodeIndex, int positionMask, C74602e owner) {
        return newNode == null ? m209812J(nodeIndex, positionMask, owner) : (this.ownedBy == owner || targetNode != newNode) ? m209814L(nodeIndex, newNode, owner) : this;
    }

    /* renamed from: L */
    public final C66944t<K, V> m209814L(int nodeIndex, C66944t<K, V> newNode, C74602e owner) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1 && newNode.buffer.length == 2 && newNode.nodeMap == 0) {
            newNode.dataMap = this.nodeMap;
            return newNode;
        }
        if (this.ownedBy == owner) {
            objArr[nodeIndex] = newNode;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[nodeIndex] = newNode;
        return new C66944t<>(this.dataMap, this.nodeMap, objArrCopyOf, owner);
    }

    /* renamed from: M */
    public final C66944t<K, V> m209815M(int keyIndex, V value, C66930f<K, V> mutator) {
        if (this.ownedBy == mutator.getOwnership()) {
            this.buffer[keyIndex + 1] = value;
            return this;
        }
        mutator.m209790f(mutator.getModCount() + 1);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[keyIndex + 1] = value;
        return new C66944t<>(this.dataMap, this.nodeMap, objArrCopyOf, mutator.getOwnership());
    }

    @NotNull
    /* renamed from: N */
    public final C66944t<K, V> m209816N(int nodeIndex) {
        Object obj = this.buffer[nodeIndex];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C66944t) obj;
    }

    /* renamed from: O */
    public final int m209817O(int positionMask) {
        return (this.buffer.length - 1) - Integer.bitCount(this.nodeMap & (positionMask - 1));
    }

    /* renamed from: P */
    public final b<K, V> m209818P(int keyHash, K key, V value, int shift) {
        b<K, V> bVarM209818P;
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            int iM209838n = m209838n(iM209872f);
            if (!Intrinsics.m123810e(key, m209844t(iM209838n))) {
                return m209846v(iM209838n, iM209872f, keyHash, key, value, shift).m209826b();
            }
            if (m209825W(iM209838n) == value) {
                return null;
            }
            return m209824V(iM209838n, value).m209827c();
        }
        if (!m209842r(iM209872f)) {
            return m209843s(iM209872f, key, value).m209826b();
        }
        int iM209817O = m209817O(iM209872f);
        C66944t<K, V> c66944tM209816N = m209816N(iM209817O);
        if (shift == 30) {
            bVarM209818P = c66944tM209816N.m209832h(key, value);
            if (bVarM209818P == null) {
                return null;
            }
        } else {
            bVarM209818P = c66944tM209816N.m209818P(keyHash, key, value, shift + 5);
            if (bVarM209818P == null) {
                return null;
            }
        }
        bVarM209818P.m209854c(m209823U(iM209817O, iM209872f, bVarM209818P.m209852a()));
        return bVarM209818P;
    }

    /* renamed from: Q */
    public final C66944t<K, V> m209819Q(int keyHash, K key, int shift) {
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            int iM209838n = m209838n(iM209872f);
            return Intrinsics.m123810e(key, m209844t(iM209838n)) ? m209820R(iM209838n, iM209872f) : this;
        }
        if (!m209842r(iM209872f)) {
            return this;
        }
        int iM209817O = m209817O(iM209872f);
        C66944t<K, V> c66944tM209816N = m209816N(iM209817O);
        return m209822T(c66944tM209816N, shift == 30 ? c66944tM209816N.m209833i(key) : c66944tM209816N.m209819Q(keyHash, key, shift + 5), iM209817O, iM209872f);
    }

    /* renamed from: R */
    public final C66944t<K, V> m209820R(int keyIndex, int positionMask) {
        Object[] objArr = this.buffer;
        if (objArr.length == 2) {
            return null;
        }
        return new C66944t<>(positionMask ^ this.dataMap, this.nodeMap, C66948x.m209874h(objArr, keyIndex));
    }

    /* renamed from: S */
    public final C66944t<K, V> m209821S(int nodeIndex, int positionMask) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        return new C66944t<>(this.dataMap, this.nodeMap ^ positionMask, C66948x.m209875i(objArr, nodeIndex));
    }

    /* renamed from: T */
    public final C66944t<K, V> m209822T(C66944t<K, V> targetNode, C66944t<K, V> newNode, int nodeIndex, int positionMask) {
        return newNode == null ? m209821S(nodeIndex, positionMask) : targetNode != newNode ? m209823U(nodeIndex, positionMask, newNode) : this;
    }

    /* renamed from: U */
    public final C66944t<K, V> m209823U(int nodeIndex, int positionMask, C66944t<K, V> newNode) {
        Object[] objArr = newNode.buffer;
        if (objArr.length != 2 || newNode.nodeMap != 0) {
            Object[] objArr2 = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[nodeIndex] = newNode;
            return new C66944t<>(this.dataMap, this.nodeMap, objArrCopyOf);
        }
        if (this.buffer.length == 1) {
            newNode.dataMap = this.nodeMap;
            return newNode;
        }
        return new C66944t<>(this.dataMap ^ positionMask, this.nodeMap ^ positionMask, C66948x.m209877k(this.buffer, nodeIndex, m209838n(positionMask), objArr[0], objArr[1]));
    }

    /* renamed from: V */
    public final C66944t<K, V> m209824V(int keyIndex, V value) {
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[keyIndex + 1] = value;
        return new C66944t<>(this.dataMap, this.nodeMap, objArrCopyOf);
    }

    /* renamed from: W */
    public final V m209825W(int keyIndex) {
        return (V) this.buffer[keyIndex + 1];
    }

    /* renamed from: b */
    public final b<K, V> m209826b() {
        return new b<>(this, 1);
    }

    /* renamed from: c */
    public final b<K, V> m209827c() {
        return new b<>(this, 0);
    }

    /* renamed from: d */
    public final Object[] m209828d(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift, C74602e owner) {
        K kM209844t = m209844t(keyIndex);
        return C66948x.m209876j(this.buffer, keyIndex, m209817O(positionMask) + 1, m209845u(kM209844t != null ? kM209844t.hashCode() : 0, kM209844t, m209825W(keyIndex), newKeyHash, newKey, newValue, shift + 5, owner));
    }

    /* renamed from: e */
    public final int m209829e() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int iBitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i14 = iBitCount * 2; i14 < length; i14++) {
            iBitCount += m209816N(i14).m209829e();
        }
        return iBitCount;
    }

    /* renamed from: f */
    public final boolean m209830f(K key) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (!Intrinsics.m123810e(key, this.buffer[iM123930o])) {
                if (iM123930o != iM123931p) {
                    iM123930o += iM123932q;
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final V m209831g(K key) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q <= 0 || iM123930o > iM123931p) && (iM123932q >= 0 || iM123931p > iM123930o)) {
            return null;
        }
        while (!Intrinsics.m123810e(key, m209844t(iM123930o))) {
            if (iM123930o == iM123931p) {
                return null;
            }
            iM123930o += iM123932q;
        }
        return m209825W(iM123930o);
    }

    /* renamed from: h */
    public final b<K, V> m209832h(K key, V value) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (!Intrinsics.m123810e(key, m209844t(iM123930o))) {
                if (iM123930o != iM123931p) {
                    iM123930o += iM123932q;
                }
            }
            if (value == m209825W(iM123930o)) {
                return null;
            }
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iM123930o + 1] = value;
            return new C66944t(0, 0, objArrCopyOf).m209827c();
        }
        return new C66944t(0, 0, C66948x.m209873g(this.buffer, 0, key, value)).m209826b();
    }

    /* renamed from: i */
    public final C66944t<K, V> m209833i(K key) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (!Intrinsics.m123810e(key, m209844t(iM123930o))) {
                if (iM123930o != iM123931p) {
                    iM123930o += iM123932q;
                }
            }
            return m209834j(iM123930o);
        }
        return this;
    }

    /* renamed from: j */
    public final C66944t<K, V> m209834j(int i14) {
        Object[] objArr = this.buffer;
        if (objArr.length == 2) {
            return null;
        }
        return new C66944t<>(0, 0, C66948x.m209874h(objArr, i14));
    }

    /* renamed from: k */
    public final boolean m209835k(int keyHash, K key, int shift) {
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            return Intrinsics.m123810e(key, m209844t(m209838n(iM209872f)));
        }
        if (!m209842r(iM209872f)) {
            return false;
        }
        C66944t<K, V> c66944tM209816N = m209816N(m209817O(iM209872f));
        return shift == 30 ? c66944tM209816N.m209830f(key) : c66944tM209816N.m209835k(keyHash, key, shift + 5);
    }

    /* renamed from: l */
    public final boolean m209836l(C66944t<K, V> otherNode) {
        if (this == otherNode) {
            return true;
        }
        if (this.nodeMap != otherNode.nodeMap || this.dataMap != otherNode.dataMap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (this.buffer[i14] != otherNode.buffer[i14]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final int m209837m() {
        return Integer.bitCount(this.dataMap);
    }

    /* renamed from: n */
    public final int m209838n(int positionMask) {
        return Integer.bitCount(this.dataMap & (positionMask - 1)) * 2;
    }

    /* renamed from: o */
    public final V m209839o(int keyHash, K key, int shift) {
        int iM209872f = 1 << C66948x.m209872f(keyHash, shift);
        if (m209841q(iM209872f)) {
            int iM209838n = m209838n(iM209872f);
            if (Intrinsics.m123810e(key, m209844t(iM209838n))) {
                return m209825W(iM209838n);
            }
            return null;
        }
        if (!m209842r(iM209872f)) {
            return null;
        }
        C66944t<K, V> c66944tM209816N = m209816N(m209817O(iM209872f));
        return shift == 30 ? c66944tM209816N.m209831g(key) : c66944tM209816N.m209839o(keyHash, key, shift + 5);
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final Object[] getBuffer() {
        return this.buffer;
    }

    /* renamed from: q */
    public final boolean m209841q(int positionMask) {
        return (this.dataMap & positionMask) != 0;
    }

    /* renamed from: r */
    public final boolean m209842r(int positionMask) {
        return (this.nodeMap & positionMask) != 0;
    }

    /* renamed from: s */
    public final C66944t<K, V> m209843s(int positionMask, K key, V value) {
        return new C66944t<>(positionMask | this.dataMap, this.nodeMap, C66948x.m209873g(this.buffer, m209838n(positionMask), key, value));
    }

    /* renamed from: t */
    public final K m209844t(int keyIndex) {
        return (K) this.buffer[keyIndex];
    }

    /* renamed from: u */
    public final C66944t<K, V> m209845u(int keyHash1, K key1, V value1, int keyHash2, K key2, V value2, int shift, C74602e owner) {
        if (shift > 30) {
            return new C66944t<>(0, 0, new Object[]{key1, value1, key2, value2}, owner);
        }
        int iM209872f = C66948x.m209872f(keyHash1, shift);
        int iM209872f2 = C66948x.m209872f(keyHash2, shift);
        if (iM209872f != iM209872f2) {
            return new C66944t<>((1 << iM209872f) | (1 << iM209872f2), 0, iM209872f < iM209872f2 ? new Object[]{key1, value1, key2, value2} : new Object[]{key2, value2, key1, value1}, owner);
        }
        return new C66944t<>(0, 1 << iM209872f, new Object[]{m209845u(keyHash1, key1, value1, keyHash2, key2, value2, shift + 5, owner)}, owner);
    }

    /* renamed from: v */
    public final C66944t<K, V> m209846v(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift) {
        return new C66944t<>(this.dataMap ^ positionMask, this.nodeMap | positionMask, m209828d(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, null));
    }

    /* renamed from: w */
    public final C66944t<K, V> m209847w(K key, V value, C66930f<K, V> mutator) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (!Intrinsics.m123810e(key, m209844t(iM123930o))) {
                if (iM123930o != iM123931p) {
                    iM123930o += iM123932q;
                }
            }
            mutator.m209791g(m209825W(iM123930o));
            if (this.ownedBy == mutator.getOwnership()) {
                this.buffer[iM123930o + 1] = value;
                return this;
            }
            mutator.m209790f(mutator.getModCount() + 1);
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iM123930o + 1] = value;
            return new C66944t<>(0, 0, objArrCopyOf, mutator.getOwnership());
        }
        mutator.m209793j(mutator.size() + 1);
        return new C66944t<>(0, 0, C66948x.m209873g(this.buffer, 0, key, value), mutator.getOwnership());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public final C66944t<K, V> m209848x(C66944t<K, V> otherNode, DeltaCounter intersectionCounter, C74602e owner) {
        C74598a.m234687a(this.nodeMap == 0);
        C74598a.m234687a(this.dataMap == 0);
        C74598a.m234687a(otherNode.nodeMap == 0);
        C74598a.m234687a(otherNode.dataMap == 0);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.buffer.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int length = this.buffer.length;
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, otherNode.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (true) {
                if (m209830f(otherNode.buffer[iM123930o])) {
                    intersectionCounter.m234690c(intersectionCounter.getCount() + 1);
                } else {
                    Object[] objArr2 = otherNode.buffer;
                    objArrCopyOf[length] = objArr2[iM123930o];
                    objArrCopyOf[length + 1] = objArr2[iM123930o + 1];
                    length += 2;
                }
                if (iM123930o == iM123931p) {
                    break;
                }
                iM123930o += iM123932q;
            }
        }
        if (length == this.buffer.length) {
            return this;
        }
        if (length == otherNode.buffer.length) {
            return otherNode;
        }
        if (length == objArrCopyOf.length) {
            return new C66944t<>(0, 0, objArrCopyOf, owner);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        return new C66944t<>(0, 0, objArrCopyOf2, owner);
    }

    /* renamed from: y */
    public final C66944t<K, V> m209849y(K key, V value, C66930f<K, V> mutator) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (true) {
                if (!Intrinsics.m123810e(key, m209844t(iM123930o)) || !Intrinsics.m123810e(value, m209825W(iM123930o))) {
                    if (iM123930o == iM123931p) {
                        break;
                    }
                    iM123930o += iM123932q;
                } else {
                    return m209803A(iM123930o, mutator);
                }
            }
        }
        return this;
    }

    /* renamed from: z */
    public final C66944t<K, V> m209850z(K key, C66930f<K, V> mutator) {
        IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.buffer.length), 2);
        int iM123930o = intProgressionM123964B.getFirst();
        int iM123931p = intProgressionM123964B.getLast();
        int iM123932q = intProgressionM123964B.getStep();
        if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
            while (!Intrinsics.m123810e(key, m209844t(iM123930o))) {
                if (iM123930o != iM123931p) {
                    iM123930o += iM123932q;
                }
            }
            return m209803A(iM123930o, mutator);
        }
        return this;
    }

    public C66944t(int i14, int i15, @NotNull Object[] objArr) {
        this(i14, i15, objArr, null);
    }
}

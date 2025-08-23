package kotlin.collections;

import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.TuplesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.C41398d;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Arrays.kt */
@Metadata(m122959d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b(\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a/\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\t\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\r\u001a\u00020\u0004*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0011\u001a\u00020\u0004*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0015\u001a\u00020\u0004*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0004*\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001c\u0010\u001c\u001a\u00020\u0004*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b \u0010\u001f\u001a\u0013\u0010!\u001a\u0004\u0018\u00010\u0010*\u00020\u000f¢\u0006\u0004\b!\u0010\"\u001a)\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010&\u001a\u0004\u0018\u00010\u0010*\u00020\u000f2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b&\u0010'\u001a,\u0010(\u001a\u00020\u0010\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b(\u0010)\u001a\u0019\u0010*\u001a\u00020\u0010*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010,\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b.\u0010/\u001a\u0019\u00100\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b2\u00103\u001a\u0019\u00104\u001a\u00020\u0010*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001b¢\u0006\u0004\b4\u00105\u001a\u001f\u00106\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b6\u0010\u001f\u001a,\u00107\u001a\u00020\u0010\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b7\u0010)\u001a\u0019\u00108\u001a\u00020\u0010*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b8\u0010+\u001a\u0019\u00109\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b9\u0010-\u001a\u0019\u0010:\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b:\u0010/\u001a\u0019\u0010;\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b;\u00101\u001a\u0019\u0010<\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b<\u00103\u001a\u0019\u0010=\u001a\u00020\u0010*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001b¢\u0006\u0004\b=\u00105\u001a!\u0010>\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b>\u0010\u001f\u001a\u001f\u0010?\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b?\u0010\u001f\u001a\u0011\u0010@\u001a\u00020\u001b*\u00020\u001a¢\u0006\u0004\b@\u0010A\u001a!\u0010B\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bB\u0010\u001f\u001a-\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010C\u001a\u00020\u0010¢\u0006\u0004\bE\u0010F\u001a-\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010C\u001a\u00020\u0010¢\u0006\u0004\bG\u0010F\u001a+\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\b\b\u0000\u0010\u0001*\u00020H*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0001\u0010I\u001a?\u0010M\u001a\u00028\u0000\"\u0010\b\u0000\u0010K*\n\u0012\u0006\b\u0000\u0012\u00028\u00010J\"\b\b\u0001\u0010\u0001*\u00020H*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00022\u0006\u0010L\u001a\u00028\u0000¢\u0006\u0004\bM\u0010N\u001a+\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010R\u001a-\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010C\u001a\u00020\u0010¢\u0006\u0004\bS\u0010F\u001a-\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010C\u001a\u00020\u0010¢\u0006\u0004\bT\u0010F\u001aC\u0010X\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u001a\u0010W\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Uj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`V¢\u0006\u0004\bX\u0010Y\u001aA\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u001a\u0010W\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Uj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`V¢\u0006\u0004\bZ\u0010[\u001a9\u0010\\\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u0010K*\n\u0012\u0006\b\u0000\u0012\u00028\u00000J*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0006\u0010L\u001a\u00028\u0001¢\u0006\u0004\b\\\u0010N\u001a/\u0010_\u001a\u0012\u0012\u0004\u0012\u00028\u00000]j\b\u0012\u0004\u0012\u00028\u0000`^\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\b_\u0010`\u001a%\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000D\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\ba\u0010I\u001a\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\b0D*\u00020\u0007¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\f0D*\u00020\u000b¢\u0006\u0004\bd\u0010e\u001a\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00100D*\u00020\u000f¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00140D*\u00020\u0013¢\u0006\u0004\bh\u0010i\u001a\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020k0D*\u00020j¢\u0006\u0004\bl\u0010m\u001a\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020o0D*\u00020n¢\u0006\u0004\bp\u0010q\u001a\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00040D*\u00020\u0017¢\u0006\u0004\br\u0010s\u001a\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020\u001b0D*\u00020\u001a¢\u0006\u0004\bt\u0010u\u001a%\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000v\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0004\bw\u0010I\u001a\u0017\u0010x\u001a\b\u0012\u0004\u0012\u00020\b0v*\u00020\u0007¢\u0006\u0004\bx\u0010c\u001a\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020\f0v*\u00020\u000b¢\u0006\u0004\by\u0010e\u001a\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00100v*\u00020\u000f¢\u0006\u0004\bz\u0010g\u001a\u0017\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00140v*\u00020\u0013¢\u0006\u0004\b{\u0010i\u001a\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020k0v*\u00020j¢\u0006\u0004\b|\u0010m\u001a\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020o0v*\u00020n¢\u0006\u0004\b}\u0010q\u001a\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00040v*\u00020\u0017¢\u0006\u0004\b~\u0010s\u001a\u0017\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u001b0v*\u00020\u001a¢\u0006\u0004\b\u007f\u0010u\u001a)\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0080\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001aJ\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00028\u00010D\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010E*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0014\u0010\u0084\u0001\u001a\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0083\u0001H\u0086\bø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a0\u0010\u0089\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u0088\u00010\u0087\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0016\u0010\u008b\u0001\u001a\u00020\u0010*\u00020\u000fH\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0017\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0007¢\u0006\u0005\b\u008d\u0001\u0010\"\u001a\u0016\u0010\u008e\u0001\u001a\u00020\u0010*\u00020\u000fH\u0007¢\u0006\u0006\b\u008e\u0001\u0010\u008c\u0001\u001a\u0017\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0010*\u00020\u000fH\u0007¢\u0006\u0005\b\u008f\u0001\u0010\"\u001aO\u0010\u0092\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0091\u00010D\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010E*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u000f\u0010\u0090\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0002H\u0086\u0004¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001\u001aN\u0010\u0094\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0091\u00010D\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010E*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u000e\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0087\u0001H\u0086\u0004¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0092\u0001\u0010 \u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u000f\b\u0001\u0010\u0098\u0001*\b0\u0096\u0001j\u0003`\u0097\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\u0007\u0010\u0099\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u009b\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00102\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0019\b\u0002\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0083\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001\u001a\u0084\u0001\u0010¢\u0001\u001a\u00028\u0000\"\u000f\b\u0000\u0010\u0098\u0001*\b0\u0096\u0001j\u0003`\u0097\u0001*\u00020\u00072\u0007\u0010\u0099\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u009b\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00102\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0019\b\u0002\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0083\u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001\u001a\u0084\u0001\u0010¤\u0001\u001a\u00028\u0000\"\u000f\b\u0000\u0010\u0098\u0001*\b0\u0096\u0001j\u0003`\u0097\u0001*\u00020\u001a2\u0007\u0010\u0099\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u009b\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00102\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0019\b\u0002\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0083\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001\u001ay\u0010§\u0001\u001a\u00030¦\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u009b\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00102\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0019\b\u0002\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0083\u0001¢\u0006\u0006\b§\u0001\u0010¨\u0001\u001ak\u0010©\u0001\u001a\u00030¦\u0001*\u00020\u00072\n\b\u0002\u0010\u009b\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00102\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0019\b\u0002\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0083\u0001¢\u0006\u0006\b©\u0001\u0010ª\u0001\u001ak\u0010«\u0001\u001a\u00030¦\u0001*\u00020\u001a2\n\b\u0002\u0010\u009b\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009c\u0001\u001a\u00030\u009a\u00012\n\b\u0002\u0010\u009d\u0001\u001a\u00030\u009a\u00012\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00102\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0019\b\u0002\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0083\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001\u001a)\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0087\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b\u00ad\u0001\u0010\u008a\u0001\u001a)\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000®\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001\u001a\u0014\u0010±\u0001\u001a\u00020\u0010*\u00020\u000f¢\u0006\u0006\b±\u0001\u0010\u008c\u0001\"%\u0010P\u001a\u00020O\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00028F¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001\"\u0017\u0010P\u001a\u00020O*\u00020\u000f8F¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001\"&\u0010¸\u0001\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00028F¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0018\u0010¸\u0001\u001a\u00020\u0010*\u00020\u000f8F¢\u0006\b\u001a\u0006\b¹\u0001\u0010\u008c\u0001\"\u0018\u0010¸\u0001\u001a\u00020\u0010*\u00020\u00138F¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001\"\u0018\u0010¸\u0001\u001a\u00020\u0010*\u00020j8F¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006¾\u0001"}, m122960d2 = {"Lkotlin/internal/OnlyInputTypes;", "T", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "O", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "K", "([BB)Z", "", "", "P", "([SS)Z", "", "", "M", "([II)Z", "", "", "N", "([JJ)Z", "", "Q", "([ZZ)Z", "", "", "L", "([CC)Z", "V", "([Ljava/lang/Object;)Ljava/lang/Object;", "X", "W", "([I)Ljava/lang/Integer;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "f0", "([Ljava/lang/Object;I)Ljava/lang/Object;", "e0", "([II)Ljava/lang/Integer;", "k0", "([Ljava/lang/Object;Ljava/lang/Object;)I", "g0", "([BB)I", "l0", "([SS)I", "i0", "([II)I", "j0", "([JJ)I", "m0", "([ZZ)I", "h0", "([CC)I", "x0", "C0", "y0", "D0", "A0", "B0", "E0", "z0", "F0", "M0", "L0", "([C)C", "N0", "n", "", "R", "([Ljava/lang/Object;I)Ljava/util/List;", "S", "", "([Ljava/lang/Object;)Ljava/util/List;", "", "C", "destination", "U", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "Lkotlin/ranges/IntRange;", "indices", "O0", "([Ljava/lang/Object;Lkotlin/ranges/IntRange;)[Ljava/lang/Object;", "S0", "T0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "P0", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "Q0", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "U0", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "V0", "([Ljava/lang/Object;)Ljava/util/HashSet;", "c1", "W0", "([B)Ljava/util/List;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "([S)Ljava/util/List;", "a1", "([I)Ljava/util/List;", "b1", "([J)Ljava/util/List;", "", "", "Z0", "([F)Ljava/util/List;", "", "", "Y0", "([D)Ljava/util/List;", "e1", "([Z)Ljava/util/List;", "X0", "([C)Ljava/util/List;", "", "l1", "f1", "m1", "j1", "k1", "i1", "h1", "n1", "g1", "", "o1", "([Ljava/lang/Object;)Ljava/util/Set;", "Lkotlin/Function1;", "transform", "G0", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "Lkotlin/collections/IndexedValue;", "p1", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "I0", "([I)I", "H0", "K0", "J0", "other", "Lkotlin/Pair;", "r1", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "q1", "([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "p0", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "n0", "([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "o0", "([CLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "t0", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "r0", "([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "s0", "([CLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "I", "Lkotlin/sequences/Sequence;", "J", "([Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "R0", "Z", "([Ljava/lang/Object;)Lkotlin/ranges/IntRange;", "Y", "([I)Lkotlin/ranges/IntRange;", "d0", "([Ljava/lang/Object;)I", "lastIndex", "b0", "c0", "([J)I", "a0", "([F)I", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/ArraysKt")
@SourceDebugExtension
/* loaded from: classes11.dex */
public class ArraysKt___ArraysKt extends ArraysKt___ArraysJvmKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: _Arrays.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "", "g", "()Ljava/util/Iterator;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.collections.ArraysKt___ArraysKt$a */
    public static final class C41047a<T> extends Lambda implements Function0<Iterator<? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ T[] f160007d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41047a(T[] tArr) {
            super(0);
            this.f160007d = tArr;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return ArrayIteratorKt.m123776a(this.f160007d);
        }
    }

    /* renamed from: A0 */
    public static int m123201A0(@NotNull int[] iArr, int i14) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i15 = length - 1;
                if (i14 == iArr[length]) {
                    return length;
                }
                if (i15 < 0) {
                    break;
                }
                length = i15;
            }
        }
        return -1;
    }

    /* renamed from: B0 */
    public static int m123202B0(@NotNull long[] jArr, long j14) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i14 = length - 1;
                if (j14 == jArr[length]) {
                    return length;
                }
                if (i14 < 0) {
                    break;
                }
                length = i14;
            }
        }
        return -1;
    }

    /* renamed from: C0 */
    public static <T> int m123203C0(@NotNull T[] tArr, T t14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (t14 == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i14 < 0) {
                        break;
                    }
                    length = i14;
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i15 = length2 - 1;
                    if (Intrinsics.m123810e(t14, tArr[length2])) {
                        return length2;
                    }
                    if (i15 < 0) {
                        break;
                    }
                    length2 = i15;
                }
            }
        }
        return -1;
    }

    /* renamed from: D0 */
    public static int m123204D0(@NotNull short[] sArr, short s14) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i14 = length - 1;
                if (s14 == sArr[length]) {
                    return length;
                }
                if (i14 < 0) {
                    break;
                }
                length = i14;
            }
        }
        return -1;
    }

    /* renamed from: E0 */
    public static final int m123205E0(@NotNull boolean[] zArr, boolean z14) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i14 = length - 1;
                if (z14 == zArr[length]) {
                    return length;
                }
                if (i14 < 0) {
                    break;
                }
                length = i14;
            }
        }
        return -1;
    }

    /* renamed from: F0 */
    public static <T> T m123206F0(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[tArr.length - 1];
    }

    @NotNull
    /* renamed from: G0 */
    public static <T, R> List<R> m123207G0(@NotNull T[] tArr, @NotNull Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t14 : tArr) {
            arrayList.add(transform.invoke(t14));
        }
        return arrayList;
    }

    @SinceKotlin
    /* renamed from: H0 */
    public static Integer m123208H0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i14 = iArr[0];
        int iM123247b0 = m123247b0(iArr);
        int i15 = 1;
        if (1 <= iM123247b0) {
            while (true) {
                int i16 = iArr[i15];
                if (i14 < i16) {
                    i14 = i16;
                }
                if (i15 == iM123247b0) {
                    break;
                }
                i15++;
            }
        }
        return Integer.valueOf(i14);
    }

    @NotNull
    /* renamed from: I */
    public static <T> Iterable<T> m123209I(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return tArr.length == 0 ? C41063f.m123527n() : new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(tArr);
    }

    @SinceKotlin
    @JvmName
    /* renamed from: I0 */
    public static int m123210I0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i14 = iArr[0];
        int iM123247b0 = m123247b0(iArr);
        int i15 = 1;
        if (1 <= iM123247b0) {
            while (true) {
                int i16 = iArr[i15];
                if (i14 < i16) {
                    i14 = i16;
                }
                if (i15 == iM123247b0) {
                    break;
                }
                i15++;
            }
        }
        return i14;
    }

    @NotNull
    /* renamed from: J */
    public static <T> Sequence<T> m123211J(@NotNull final T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return tArr.length == 0 ? SequencesKt__SequencesKt.m130111e() : new Sequence<T>() { // from class: kotlin.collections.ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator<T> iterator() {
                return ArrayIteratorKt.m123776a(tArr);
            }
        };
    }

    @SinceKotlin
    /* renamed from: J0 */
    public static Integer m123212J0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i14 = iArr[0];
        int iM123247b0 = m123247b0(iArr);
        int i15 = 1;
        if (1 <= iM123247b0) {
            while (true) {
                int i16 = iArr[i15];
                if (i14 > i16) {
                    i14 = i16;
                }
                if (i15 == iM123247b0) {
                    break;
                }
                i15++;
            }
        }
        return Integer.valueOf(i14);
    }

    /* renamed from: K */
    public static boolean m123213K(@NotNull byte[] bArr, byte b14) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return m123257g0(bArr, b14) >= 0;
    }

    @SinceKotlin
    @JvmName
    /* renamed from: K0 */
    public static int m123214K0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i14 = iArr[0];
        int iM123247b0 = m123247b0(iArr);
        int i15 = 1;
        if (1 <= iM123247b0) {
            while (true) {
                int i16 = iArr[i15];
                if (i14 > i16) {
                    i14 = i16;
                }
                if (i15 == iM123247b0) {
                    break;
                }
                i15++;
            }
        }
        return i14;
    }

    /* renamed from: L */
    public static boolean m123215L(@NotNull char[] cArr, char c14) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return m123259h0(cArr, c14) >= 0;
    }

    /* renamed from: L0 */
    public static char m123216L0(@NotNull char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* renamed from: M */
    public static boolean m123217M(@NotNull int[] iArr, int i14) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return m123261i0(iArr, i14) >= 0;
    }

    /* renamed from: M0 */
    public static <T> T m123218M0(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* renamed from: N */
    public static boolean m123219N(@NotNull long[] jArr, long j14) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return m123263j0(jArr, j14) >= 0;
    }

    /* renamed from: N0 */
    public static <T> T m123220N0(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: O */
    public static <T> boolean m123221O(@NotNull T[] tArr, T t14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return m123265k0(tArr, t14) >= 0;
    }

    @NotNull
    /* renamed from: O0 */
    public static <T> T[] m123222O0(@NotNull T[] tArr, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? (T[]) ArraysKt___ArraysJvmKt.m123160r(tArr, 0, 0) : (T[]) ArraysKt___ArraysJvmKt.m123160r(tArr, indices.getStart().intValue(), indices.mo123923k().intValue() + 1);
    }

    /* renamed from: P */
    public static boolean m123223P(@NotNull short[] sArr, short s14) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return m123267l0(sArr, s14) >= 0;
    }

    @NotNull
    /* renamed from: P0 */
    public static final <T> T[] m123224P0(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        Intrinsics.checkNotNullExpressionValue(tArr2, "copyOf(...)");
        ArraysKt___ArraysJvmKt.m123143G(tArr2, comparator);
        return tArr2;
    }

    /* renamed from: Q */
    public static final boolean m123225Q(@NotNull boolean[] zArr, boolean z14) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return m123269m0(zArr, z14) >= 0;
    }

    @NotNull
    /* renamed from: Q0 */
    public static <T> List<T> m123226Q0(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return ArraysKt___ArraysJvmKt.m123146d(m123224P0(tArr, comparator));
    }

    @NotNull
    /* renamed from: R */
    public static <T> List<T> m123227R(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (i14 >= 0) {
            return m123232T0(tArr, C41123b.m123969g(tArr.length - i14, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
    }

    /* renamed from: R0 */
    public static int m123228R0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i14 = 0;
        for (int i15 : iArr) {
            i14 += i15;
        }
        return i14;
    }

    @NotNull
    /* renamed from: S */
    public static <T> List<T> m123229S(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (i14 >= 0) {
            return m123230S0(tArr, C41123b.m123969g(tArr.length - i14, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: S0 */
    public static final <T> List<T> m123230S0(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
        }
        if (i14 == 0) {
            return C41063f.m123527n();
        }
        if (i14 >= tArr.length) {
            return m123250c1(tArr);
        }
        if (i14 == 1) {
            return C41062e.m123518e(tArr[0]);
        }
        ArrayList arrayList = new ArrayList(i14);
        int i15 = 0;
        for (T t14 : tArr) {
            arrayList.add(t14);
            i15++;
            if (i15 == i14) {
                break;
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: T */
    public static <T> List<T> m123231T(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return (List) m123233U(tArr, new ArrayList());
    }

    @NotNull
    /* renamed from: T0 */
    public static <T> List<T> m123232T0(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
        }
        if (i14 == 0) {
            return C41063f.m123527n();
        }
        int length = tArr.length;
        if (i14 >= length) {
            return m123250c1(tArr);
        }
        if (i14 == 1) {
            return C41062e.m123518e(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = length - i14; i15 < length; i15++) {
            arrayList.add(tArr[i15]);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: U */
    public static final <C extends Collection<? super T>, T> C m123233U(@NotNull T[] tArr, @NotNull C destination) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (T t14 : tArr) {
            if (t14 != null) {
                destination.add(t14);
            }
        }
        return destination;
    }

    @NotNull
    /* renamed from: U0 */
    public static final <T, C extends Collection<? super T>> C m123234U0(@NotNull T[] tArr, @NotNull C destination) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (T t14 : tArr) {
            destination.add(t14);
        }
        return destination;
    }

    /* renamed from: V */
    public static <T> T m123235V(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @NotNull
    /* renamed from: V0 */
    public static <T> HashSet<T> m123236V0(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return (HashSet) m123234U0(tArr, new HashSet(C41076s.m123583e(tArr.length)));
    }

    /* renamed from: W */
    public static Integer m123237W(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    @NotNull
    /* renamed from: W0 */
    public static List<Byte> m123238W0(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        return length != 0 ? length != 1 ? m123256f1(bArr) : C41062e.m123518e(Byte.valueOf(bArr[0])) : C41063f.m123527n();
    }

    /* renamed from: X */
    public static <T> T m123239X(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    @NotNull
    /* renamed from: X0 */
    public static List<Character> m123240X0(@NotNull char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        return length != 0 ? length != 1 ? m123258g1(cArr) : C41062e.m123518e(Character.valueOf(cArr[0])) : C41063f.m123527n();
    }

    @NotNull
    /* renamed from: Y */
    public static IntRange m123241Y(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new IntRange(0, m123247b0(iArr));
    }

    @NotNull
    /* renamed from: Y0 */
    public static List<Double> m123242Y0(@NotNull double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        return length != 0 ? length != 1 ? m123260h1(dArr) : C41062e.m123518e(Double.valueOf(dArr[0])) : C41063f.m123527n();
    }

    @NotNull
    /* renamed from: Z */
    public static <T> IntRange m123243Z(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return new IntRange(0, m123251d0(tArr));
    }

    @NotNull
    /* renamed from: Z0 */
    public static List<Float> m123244Z0(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? m123262i1(fArr) : C41062e.m123518e(Float.valueOf(fArr[0])) : C41063f.m123527n();
    }

    /* renamed from: a0 */
    public static int m123245a0(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return fArr.length - 1;
    }

    @NotNull
    /* renamed from: a1 */
    public static List<Integer> m123246a1(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? m123264j1(iArr) : C41062e.m123518e(Integer.valueOf(iArr[0])) : C41063f.m123527n();
    }

    /* renamed from: b0 */
    public static int m123247b0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length - 1;
    }

    @NotNull
    /* renamed from: b1 */
    public static List<Long> m123248b1(@NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        return length != 0 ? length != 1 ? m123266k1(jArr) : C41062e.m123518e(Long.valueOf(jArr[0])) : C41063f.m123527n();
    }

    /* renamed from: c0 */
    public static int m123249c0(@NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return jArr.length - 1;
    }

    @NotNull
    /* renamed from: c1 */
    public static <T> List<T> m123250c1(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? m123268l1(tArr) : C41062e.m123518e(tArr[0]) : C41063f.m123527n();
    }

    /* renamed from: d0 */
    public static <T> int m123251d0(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return tArr.length - 1;
    }

    @NotNull
    /* renamed from: d1 */
    public static List<Short> m123252d1(@NotNull short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        return length != 0 ? length != 1 ? m123270m1(sArr) : C41062e.m123518e(Short.valueOf(sArr[0])) : C41063f.m123527n();
    }

    /* renamed from: e0 */
    public static Integer m123253e0(@NotNull int[] iArr, int i14) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        if (i14 < 0 || i14 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i14]);
    }

    @NotNull
    /* renamed from: e1 */
    public static List<Boolean> m123254e1(@NotNull boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        return length != 0 ? length != 1 ? m123272n1(zArr) : C41062e.m123518e(Boolean.valueOf(zArr[0])) : C41063f.m123527n();
    }

    /* renamed from: f0 */
    public static <T> T m123255f0(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (i14 < 0 || i14 >= tArr.length) {
            return null;
        }
        return tArr[i14];
    }

    @NotNull
    /* renamed from: f1 */
    public static final List<Byte> m123256f1(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b14 : bArr) {
            arrayList.add(Byte.valueOf(b14));
        }
        return arrayList;
    }

    /* renamed from: g0 */
    public static int m123257g0(@NotNull byte[] bArr, byte b14) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (b14 == bArr[i14]) {
                return i14;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: g1 */
    public static final List<Character> m123258g1(@NotNull char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c14 : cArr) {
            arrayList.add(Character.valueOf(c14));
        }
        return arrayList;
    }

    /* renamed from: h0 */
    public static final int m123259h0(@NotNull char[] cArr, char c14) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (c14 == cArr[i14]) {
                return i14;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: h1 */
    public static final List<Double> m123260h1(@NotNull double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d14 : dArr) {
            arrayList.add(Double.valueOf(d14));
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public static int m123261i0(@NotNull int[] iArr, int i14) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        for (int i15 = 0; i15 < length; i15++) {
            if (i14 == iArr[i15]) {
                return i15;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: i1 */
    public static final List<Float> m123262i1(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f14 : fArr) {
            arrayList.add(Float.valueOf(f14));
        }
        return arrayList;
    }

    /* renamed from: j0 */
    public static int m123263j0(@NotNull long[] jArr, long j14) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (j14 == jArr[i14]) {
                return i14;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: j1 */
    public static List<Integer> m123264j1(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i14 : iArr) {
            arrayList.add(Integer.valueOf(i14));
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public static <T> int m123265k0(@NotNull T[] tArr, T t14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        int i14 = 0;
        if (t14 == null) {
            int length = tArr.length;
            while (i14 < length) {
                if (tArr[i14] == null) {
                    return i14;
                }
                i14++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i14 < length2) {
            if (Intrinsics.m123810e(t14, tArr[i14])) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    @NotNull
    /* renamed from: k1 */
    public static final List<Long> m123266k1(@NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j14 : jArr) {
            arrayList.add(Long.valueOf(j14));
        }
        return arrayList;
    }

    /* renamed from: l0 */
    public static int m123267l0(@NotNull short[] sArr, short s14) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (s14 == sArr[i14]) {
                return i14;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: l1 */
    public static <T> List<T> m123268l1(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return new ArrayList(C41063f.m123522i(tArr));
    }

    /* renamed from: m0 */
    public static final int m123269m0(@NotNull boolean[] zArr, boolean z14) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (z14 == zArr[i14]) {
                return i14;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: m1 */
    public static final List<Short> m123270m1(@NotNull short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s14 : sArr) {
            arrayList.add(Short.valueOf(s14));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: n0 */
    public static final <A extends Appendable> A m123271n0(@NotNull byte[] bArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super Byte, ? extends CharSequence> function1) throws IOException {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i15 = 0;
        for (byte b14 : bArr) {
            i15++;
            if (i15 > 1) {
                buffer.append(separator);
            }
            if (i14 >= 0 && i15 > i14) {
                break;
            }
            if (function1 != null) {
                buffer.append(function1.invoke(Byte.valueOf(b14)));
            } else {
                buffer.append(String.valueOf((int) b14));
            }
        }
        if (i14 >= 0 && i15 > i14) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @NotNull
    /* renamed from: n1 */
    public static final List<Boolean> m123272n1(@NotNull boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z14 : zArr) {
            arrayList.add(Boolean.valueOf(z14));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: o0 */
    public static final <A extends Appendable> A m123273o0(@NotNull char[] cArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super Character, ? extends CharSequence> function1) throws IOException {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i15 = 0;
        for (char c14 : cArr) {
            i15++;
            if (i15 > 1) {
                buffer.append(separator);
            }
            if (i14 >= 0 && i15 > i14) {
                break;
            }
            if (function1 != null) {
                buffer.append(function1.invoke(Character.valueOf(c14)));
            } else {
                buffer.append(c14);
            }
        }
        if (i14 >= 0 && i15 > i14) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @NotNull
    /* renamed from: o1 */
    public static <T> Set<T> m123274o1(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        return length != 0 ? length != 1 ? (Set) m123234U0(tArr, new LinkedHashSet(C41076s.m123583e(tArr.length))) : C41080w.m123628d(tArr[0]) : C41081x.m123629e();
    }

    @NotNull
    /* renamed from: p0 */
    public static final <T, A extends Appendable> A m123275p0(@NotNull T[] tArr, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i15 = 0;
        for (T t14 : tArr) {
            i15++;
            if (i15 > 1) {
                buffer.append(separator);
            }
            if (i14 >= 0 && i15 > i14) {
                break;
            }
            C41398d.m130382a(buffer, t14, function1);
        }
        if (i14 >= 0 && i15 > i14) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @NotNull
    /* renamed from: p1 */
    public static <T> Iterable<IndexedValue<T>> m123276p1(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return new IndexingIterable(new C41047a(tArr));
    }

    @NotNull
    /* renamed from: q1 */
    public static <T, R> List<Pair<T, R>> m123278q1(@NotNull T[] tArr, @NotNull Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(other, 10), length));
        int i14 = 0;
        for (R r14 : other) {
            if (i14 >= length) {
                break;
            }
            arrayList.add(TuplesKt.m122991a(tArr[i14], r14));
            i14++;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: r0 */
    public static final String m123279r0(@NotNull byte[] bArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super Byte, ? extends CharSequence> function1) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        String string = ((StringBuilder) m123271n0(bArr, new StringBuilder(), separator, prefix, postfix, i14, truncated, function1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: r1 */
    public static <T, R> List<Pair<T, R>> m123280r1(@NotNull T[] tArr, @NotNull R[] other) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i14 = 0; i14 < iMin; i14++) {
            arrayList.add(TuplesKt.m122991a(tArr[i14], other[i14]));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: s0 */
    public static final String m123281s0(@NotNull char[] cArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super Character, ? extends CharSequence> function1) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        String string = ((StringBuilder) m123273o0(cArr, new StringBuilder(), separator, prefix, postfix, i14, truncated, function1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: t0 */
    public static final <T> String m123282t0(@NotNull T[] tArr, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        String string = ((StringBuilder) m123275p0(tArr, new StringBuilder(), separator, prefix, postfix, i14, truncated, function1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: u0 */
    public static /* synthetic */ String m123283u0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i14, CharSequence charSequence4, Function1 function1, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i15 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i15 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i15 & 8) != 0) {
            i14 = -1;
        }
        if ((i15 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i15 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return m123279r0(bArr, charSequence, charSequence2, charSequence3, i14, charSequence5, function12);
    }

    /* renamed from: v0 */
    public static /* synthetic */ String m123284v0(char[] cArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i14, CharSequence charSequence4, Function1 function1, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i15 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i15 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i15 & 8) != 0) {
            i14 = -1;
        }
        if ((i15 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i15 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return m123281s0(cArr, charSequence, charSequence2, charSequence3, i14, charSequence5, function12);
    }

    /* renamed from: w0 */
    public static /* synthetic */ String m123285w0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i14, CharSequence charSequence4, Function1 function1, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i15 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i15 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i15 & 8) != 0) {
            i14 = -1;
        }
        if ((i15 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i15 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return m123282t0(objArr, charSequence, charSequence2, charSequence3, i14, charSequence5, function12);
    }

    /* renamed from: x0 */
    public static <T> T m123286x0(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[m123251d0(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: y0 */
    public static int m123287y0(@NotNull byte[] bArr, byte b14) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i14 = length - 1;
                if (b14 == bArr[length]) {
                    return length;
                }
                if (i14 < 0) {
                    break;
                }
                length = i14;
            }
        }
        return -1;
    }

    /* renamed from: z0 */
    public static final int m123288z0(@NotNull char[] cArr, char c14) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i14 = length - 1;
                if (c14 == cArr[length]) {
                    return length;
                }
                if (i14 < 0) {
                    break;
                }
                length = i14;
            }
        }
        return -1;
    }
}

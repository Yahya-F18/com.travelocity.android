package kotlin.collections;

import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.TuplesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.text.C41398d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: _Collections.kt */
@Metadata(m122959d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001aF\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u000b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\n\u001a\u001d\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0015\u0010\u0011\u001a\u001f\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0016\u0010\u0014\u001a'\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u0007\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a*\u0010\u001b\u001a\u00020\u0007\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001d\u0010\u0011\u001a\u001d\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u001e\u0010\u0014\u001a\u001f\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u001f\u0010\u0011\u001a\u001f\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b \u0010\u0014\u001a'\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b&\u0010\u0011\u001a\u001d\u0010'\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b'\u0010\u0014\u001a\u001f\u0010(\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b(\u0010\u0011\u001a\u001f\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b)\u0010\u0014\u001a+\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,\u001a+\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.\u001a=\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a)\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0001*\u000202*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b3\u00104\u001a=\u00108\u001a\u00028\u0000\"\u0010\b\u0000\u00106*\n\u0012\u0006\b\u0000\u0012\u00028\u000105\"\b\b\u0001\u0010\u0001*\u000202*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00022\u0006\u00107\u001a\u00028\u0000¢\u0006\u0004\b8\u00109\u001a+\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=\u001a+\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b>\u0010,\u001a+\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b?\u0010.\u001a#\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b@\u00104\u001a-\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000A*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bB\u00104\u001a?\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010E\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Cj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`D¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010I\u001a\u00020H*\b\u0012\u0004\u0012\u00020\u00040!¢\u0006\u0004\bI\u0010J\u001a\u0017\u0010M\u001a\u00020L*\b\u0012\u0004\u0012\u00020K0!¢\u0006\u0004\bM\u0010N\u001a\u0017\u0010Q\u001a\u00020P*\b\u0012\u0004\u0012\u00020O0!¢\u0006\u0004\bQ\u0010R\u001a\u0017\u0010T\u001a\u00020S*\b\u0012\u0004\u0012\u00020\u00070!¢\u0006\u0004\bT\u0010U\u001a\u0017\u0010X\u001a\u00020W*\b\u0012\u0004\u0012\u00020V0!¢\u0006\u0004\bX\u0010Y\u001a7\u0010Z\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u00106*\n\u0012\u0006\b\u0000\u0012\u00028\u000005*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00107\u001a\u00028\u0001¢\u0006\u0004\bZ\u00109\u001a-\u0010]\u001a\u0012\u0012\u0004\u0012\u00028\u00000[j\b\u0012\u0004\u0012\u00028\u0000`\\\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b]\u0010^\u001a#\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b_\u00104\u001a#\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000`\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\ba\u00104\u001a#\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000`\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000!¢\u0006\u0004\bb\u0010c\u001a#\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000d\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\be\u0010f\u001aC\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010g*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bi\u00101\u001a)\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000j0\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bk\u0010l\u001a#\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bm\u00104\u001a4\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000d\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\bo\u0010p\u001a4\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000d\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\bq\u0010p\u001a#\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000r\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bs\u0010f\u001a4\u0010t\u001a\b\u0012\u0004\u0012\u00028\u00000d\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0004¢\u0006\u0004\bt\u0010p\u001a7\u0010u\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bu\u0010v\u001a\u001d\u0010w\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bw\u0010x\u001a)\u0010y\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000A*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\by\u0010z\u001a\u001b\u0010{\u001a\u0004\u0018\u00010O*\b\u0012\u0004\u0012\u00020O0\u0002H\u0007¢\u0006\u0004\b{\u0010|\u001a+\u0010}\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000A*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b}\u0010z\u001a=\u0010~\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010E\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Cj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`DH\u0007¢\u0006\u0004\b~\u0010\u007f\u001a\u001d\u0010\u0080\u0001\u001a\u0004\u0018\u00010O*\b\u0012\u0004\u0012\u00020O0\u0002H\u0007¢\u0006\u0005\b\u0080\u0001\u0010|\u001a-\u0010\u0081\u0001\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000A*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0005\b\u0081\u0001\u0010z\u001a?\u0010\u0082\u0001\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010E\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Cj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`DH\u0007¢\u0006\u0005\b\u0082\u0001\u0010\u007f\u001a6\u0010\u0084\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u0007H\u0007¢\u0006\u0005\b\u0084\u0001\u0010,\u001aQ\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010g*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u00072\u0018\u0010h\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00028\u00010\u000bH\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a1\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a8\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a1\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u0088\u0001\u001a1\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a8\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u008b\u0001\u001a8\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000!2\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001\u001aM\u0010\u0094\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u0004H\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001ag\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010g*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u00042\u0018\u0010h\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00028\u00010\u000bH\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001aJ\u0010\u0099\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0098\u00010\u0012\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010g*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0004¢\u0006\u0006\b\u0099\u0001\u0010\u008b\u0001\u001a\u008e\u0001\u0010¤\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u000f\b\u0001\u0010\u009c\u0001*\b0\u009a\u0001j\u0003`\u009b\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0007\u0010\u009d\u0001\u001a\u00028\u00012\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009e\u00012\n\b\u0002\u0010 \u0001\u001a\u00030\u009e\u00012\n\b\u0002\u0010¡\u0001\u001a\u00030\u009e\u00012\t\b\u0002\u0010¢\u0001\u001a\u00020\u00072\n\b\u0002\u0010£\u0001\u001a\u00030\u009e\u00012\u0017\b\u0002\u0010h\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u000b¢\u0006\u0006\b¤\u0001\u0010¥\u0001\u001au\u0010§\u0001\u001a\u00030¦\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u009e\u00012\n\b\u0002\u0010 \u0001\u001a\u00030\u009e\u00012\n\b\u0002\u0010¡\u0001\u001a\u00030\u009e\u00012\t\b\u0002\u0010¢\u0001\u001a\u00020\u00072\n\b\u0002\u0010£\u0001\u001a\u00030\u009e\u00012\u0017\b\u0002\u0010h\u001a\u0011\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u000b¢\u0006\u0006\b§\u0001\u0010¨\u0001\u001a'\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000©\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001\u001a\u001c\u0010¬\u0001\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006®\u0001"}, m122960d2 = {"Lkotlin/internal/OnlyInputTypes;", "T", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "k0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Z", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "o0", "(Ljava/lang/Iterable;I)Ljava/lang/Object;", "Lkotlin/Function1;", "defaultValue", "p0", "(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "q0", "u0", "(Ljava/lang/Iterable;)Ljava/lang/Object;", "", "v0", "(Ljava/util/List;)Ljava/lang/Object;", "w0", "firstOrNull", "x0", "(Ljava/util/List;I)Ljava/lang/Object;", "y0", "(Ljava/lang/Iterable;Ljava/lang/Object;)I", "z0", "(Ljava/util/List;Ljava/lang/Object;)I", "F0", "G0", "H0", "I0", "", "Lkotlin/random/Random;", "random", "X0", "(Ljava/util/Collection;Lkotlin/random/Random;)Ljava/lang/Object;", "Z0", "a1", "b1", "c1", "n", "m0", "(Ljava/lang/Iterable;I)Ljava/util/List;", "n0", "(Ljava/util/List;I)Ljava/util/List;", "predicate", "r0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "s0", "(Ljava/lang/Iterable;)Ljava/util/List;", "", "C", "destination", "t0", "(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/Collection;", "Lkotlin/ranges/IntRange;", "indices", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Ljava/util/List;Lkotlin/ranges/IntRange;)Ljava/util/List;", "i1", "j1", "Y0", "", "e1", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "f1", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;", "", "k1", "(Ljava/util/Collection;)[Z", "", "", "l1", "(Ljava/util/Collection;)[C", "", "", "n1", "(Ljava/util/Collection;)[F", "", "p1", "(Ljava/util/Collection;)[I", "", "", "r1", "(Ljava/util/Collection;)[J", "m1", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "o1", "(Ljava/lang/Iterable;)Ljava/util/HashSet;", "q1", "", "s1", "t1", "(Ljava/util/Collection;)Ljava/util/List;", "", "v1", "(Ljava/lang/Iterable;)Ljava/util/Set;", "R", "transform", "J0", "Lkotlin/collections/IndexedValue;", "A1", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "l0", "other", "A0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;", "g1", "", "u1", "w1", "f0", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "g0", "(Ljava/lang/Iterable;)Z", "M0", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;", "L0", "(Ljava/lang/Iterable;)Ljava/lang/Float;", "K0", "N0", "(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/lang/Object;", "P0", "O0", "Q0", "size", "i0", "j0", "(Ljava/lang/Iterable;ILkotlin/jvm/functions/Function1;)Ljava/util/List;", "S0", "(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;", "elements", "R0", "(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;", "U0", "W0", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;", "T0", "V0", "(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;", "step", "partialWindows", "x1", "(Ljava/lang/Iterable;IIZ)Ljava/util/List;", "y1", "(Ljava/lang/Iterable;IIZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lkotlin/Pair;", "B1", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "B0", "(Ljava/lang/Iterable;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "D0", "(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lkotlin/sequences/Sequence;", "h0", "(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;", "h1", "(Ljava/lang/Iterable;)I", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
/* loaded from: classes11.dex */
public class CollectionsKt___CollectionsKt extends C41070m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: _Collections.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "T", "it", "", "invoke", "(I)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.collections.CollectionsKt___CollectionsKt$a */
    public static final class C41048a<T> extends Lambda implements Function1<Integer, T> {

        /* renamed from: d */
        public final /* synthetic */ int f160015d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41048a(int i14) {
            super(1);
            this.f160015d = i14;
        }

        public final T invoke(int i14) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f160015d + '.');
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: _Collections.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "", "g", "()Ljava/util/Iterator;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.collections.CollectionsKt___CollectionsKt$b */
    public static final class C41049b<T> extends Lambda implements Function0<Iterator<? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ Iterable<T> f160016d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C41049b(Iterable<? extends T> iterable) {
            super(0);
            this.f160016d = iterable;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke() {
            return this.f160016d.iterator();
        }
    }

    @NotNull
    /* renamed from: A0 */
    public static <T> Set<T> m123296A0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> other) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Set<T> setM123360u1 = m123360u1(iterable);
        C41068k.m123557R(setM123360u1, other);
        return setM123360u1;
    }

    @NotNull
    /* renamed from: A1 */
    public static <T> Iterable<IndexedValue<T>> m123297A1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return new IndexingIterable(new C41049b(iterable));
    }

    @NotNull
    /* renamed from: B0 */
    public static final <T, A extends Appendable> A m123298B0(@NotNull Iterable<? extends T> iterable, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i15 = 0;
        for (T t14 : iterable) {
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
    /* renamed from: B1 */
    public static <T, R> List<Pair<T, R>> m123299B1(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends R> other) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it4 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(iterable, 10), C41064g.m123540y(other, 10)));
        while (it.hasNext() && it4.hasNext()) {
            arrayList.add(TuplesKt.m122991a(it.next(), it4.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: D0 */
    public static final <T> String m123301D0(@NotNull Iterable<? extends T> iterable, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i14, @NotNull CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        String string = ((StringBuilder) m123298B0(iterable, new StringBuilder(), separator, prefix, postfix, i14, truncated, function1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: E0 */
    public static /* synthetic */ String m123302E0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i14, CharSequence charSequence4, Function1 function1, int i15, Object obj) {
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
        return m123301D0(iterable, charSequence, charSequence2, charSequence3, i14, charSequence5, function12);
    }

    /* renamed from: F0 */
    public static <T> T m123303F0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m123304G0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* renamed from: G0 */
    public static <T> T m123304G0(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(C41063f.m123529p(list));
    }

    /* renamed from: H0 */
    public static <T> T m123305H0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* renamed from: I0 */
    public static <T> T m123306I0(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    @NotNull
    /* renamed from: J0 */
    public static <T, R> List<R> m123307J0(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    @SinceKotlin
    /* renamed from: K0 */
    public static <T extends Comparable<? super T>> T m123308K0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @SinceKotlin
    /* renamed from: L0 */
    public static Float m123309L0(@NotNull Iterable<Float> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @SinceKotlin
    @JvmName
    @NotNull
    /* renamed from: M0 */
    public static <T extends Comparable<? super T>> T m123310M0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    /* renamed from: N0 */
    public static <T> T m123311N0(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (T) it.next();
        while (it.hasNext()) {
            Object obj2 = (T) it.next();
            if (comparator.compare(obj, obj2) < 0) {
                obj = (T) obj2;
            }
        }
        return (T) obj;
    }

    @SinceKotlin
    /* renamed from: O0 */
    public static <T extends Comparable<? super T>> T m123312O0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @SinceKotlin
    /* renamed from: P0 */
    public static Float m123313P0(@NotNull Iterable<Float> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    /* renamed from: Q0 */
    public static <T> T m123314Q0(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object obj = (T) it.next();
        while (it.hasNext()) {
            Object obj2 = (T) it.next();
            if (comparator.compare(obj, obj2) > 0) {
                obj = (T) obj2;
            }
        }
        return (T) obj;
    }

    @NotNull
    /* renamed from: R0 */
    public static <T> List<T> m123315R0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection collectionM123546G = C41068k.m123546G(elements);
        if (collectionM123546G.isEmpty()) {
            return m123352q1(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t14 : iterable) {
            if (!collectionM123546G.contains(t14)) {
                arrayList.add(t14);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: S0 */
    public static <T> List<T> m123316S0(@NotNull Iterable<? extends T> iterable, T t14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
        boolean z14 = false;
        for (T t15 : iterable) {
            boolean z15 = true;
            if (!z14 && Intrinsics.m123810e(t15, t14)) {
                z14 = true;
                z15 = false;
            }
            if (z15) {
                arrayList.add(t15);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: T0 */
    public static <T> List<T> m123317T0(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (iterable instanceof Collection) {
            return m123319V0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        C41068k.m123544E(arrayList, iterable);
        C41068k.m123544E(arrayList, elements);
        return arrayList;
    }

    @NotNull
    /* renamed from: U0 */
    public static <T> List<T> m123318U0(@NotNull Iterable<? extends T> iterable, T t14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m123320W0((Collection) iterable, t14);
        }
        ArrayList arrayList = new ArrayList();
        C41068k.m123544E(arrayList, iterable);
        arrayList.add(t14);
        return arrayList;
    }

    @NotNull
    /* renamed from: V0 */
    public static <T> List<T> m123319V0(@NotNull Collection<? extends T> collection, @NotNull Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C41068k.m123544E(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    @NotNull
    /* renamed from: W0 */
    public static <T> List<T> m123320W0(@NotNull Collection<? extends T> collection, T t14) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t14);
        return arrayList;
    }

    @SinceKotlin
    /* renamed from: X0 */
    public static <T> T m123321X0(@NotNull Collection<? extends T> collection, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) m123347o0(collection, random.mo123908e(collection.size()));
    }

    @NotNull
    /* renamed from: Y0 */
    public static <T> List<T> m123322Y0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return m123352q1(iterable);
        }
        List<T> listM123356s1 = m123356s1(iterable);
        C41070m.m123569d0(listM123356s1);
        return listM123356s1;
    }

    /* renamed from: Z0 */
    public static <T> T m123323Z0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m123324a1((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* renamed from: a1 */
    public static <T> T m123324a1(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* renamed from: b1 */
    public static <T> T m123325b1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    /* renamed from: c1 */
    public static <T> T m123326c1(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    @NotNull
    /* renamed from: d1 */
    public static <T> List<T> m123327d1(@NotNull List<? extends T> list, @NotNull IntRange indices) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(indices, "indices");
        return indices.isEmpty() ? C41063f.m123527n() : m123352q1(list.subList(indices.getStart().intValue(), indices.mo123923k().intValue() + 1));
    }

    @NotNull
    /* renamed from: e1 */
    public static <T extends Comparable<? super T>> List<T> m123328e1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> listM123356s1 = m123356s1(iterable);
            C41067j.m123542C(listM123356s1);
            return listM123356s1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m123352q1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        ArraysKt___ArraysJvmKt.m123142F((Comparable[]) array);
        return ArraysKt___ArraysJvmKt.m123146d(array);
    }

    /* renamed from: f0 */
    public static <T> boolean m123329f0(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: f1 */
    public static <T> List<T> m123330f1(@NotNull Iterable<? extends T> iterable, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listM123356s1 = m123356s1(iterable);
            C41067j.m123543D(listM123356s1, comparator);
            return listM123356s1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m123352q1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        ArraysKt___ArraysJvmKt.m123143G(array, comparator);
        return ArraysKt___ArraysJvmKt.m123146d(array);
    }

    public static <T> T firstOrNull(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: g0 */
    public static <T> boolean m123331g0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    @NotNull
    /* renamed from: g1 */
    public static <T> Set<T> m123332g1(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> other) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Set<T> setM123360u1 = m123360u1(iterable);
        C41068k.m123550K(setM123360u1, other);
        return setM123360u1;
    }

    @NotNull
    /* renamed from: h0 */
    public static <T> Sequence<T> m123333h0(@NotNull final Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return new Sequence<T>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator<T> iterator() {
                return iterable.iterator();
            }
        };
    }

    @JvmName
    /* renamed from: h1 */
    public static int m123334h1(@NotNull Iterable<Integer> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: i0 */
    public static <T> List<List<T>> m123335i0(@NotNull Iterable<? extends T> iterable, int i14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return m123366x1(iterable, i14, i14, true);
    }

    @NotNull
    /* renamed from: i1 */
    public static <T> List<T> m123336i1(@NotNull Iterable<? extends T> iterable, int i14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
        }
        if (i14 == 0) {
            return C41063f.m123527n();
        }
        if (iterable instanceof Collection) {
            if (i14 >= ((Collection) iterable).size()) {
                return m123352q1(iterable);
            }
            if (i14 == 1) {
                return C41062e.m123518e(m123359u0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i14);
        Iterator<? extends T> it = iterable.iterator();
        int i15 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i15++;
            if (i15 == i14) {
                break;
            }
        }
        return C41063f.m123534u(arrayList);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: j0 */
    public static <T, R> List<R> m123337j0(@NotNull Iterable<? extends T> iterable, int i14, @NotNull Function1<? super List<? extends T>, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return m123368y1(iterable, i14, i14, true, transform);
    }

    @NotNull
    /* renamed from: j1 */
    public static <T> List<T> m123338j1(@NotNull List<? extends T> list, int i14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
        }
        if (i14 == 0) {
            return C41063f.m123527n();
        }
        int size = list.size();
        if (i14 >= size) {
            return m123352q1(list);
        }
        if (i14 == 1) {
            return C41062e.m123518e(m123304G0(list));
        }
        ArrayList arrayList = new ArrayList(i14);
        if (list instanceof RandomAccess) {
            for (int i15 = size - i14; i15 < size; i15++) {
                arrayList.add(list.get(i15));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i14);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public static <T> boolean m123339k0(@NotNull Iterable<? extends T> iterable, T t14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(t14) : m123367y0(iterable, t14) >= 0;
    }

    @NotNull
    /* renamed from: k1 */
    public static boolean[] m123340k1(@NotNull Collection<Boolean> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            zArr[i14] = it.next().booleanValue();
            i14++;
        }
        return zArr;
    }

    @NotNull
    /* renamed from: l0 */
    public static <T> List<T> m123341l0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return m123352q1(m123360u1(iterable));
    }

    @NotNull
    /* renamed from: l1 */
    public static char[] m123342l1(@NotNull Collection<Character> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        char[] cArr = new char[collection.size()];
        Iterator<Character> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            cArr[i14] = it.next().charValue();
            i14++;
        }
        return cArr;
    }

    @NotNull
    /* renamed from: m0 */
    public static <T> List<T> m123343m0(@NotNull Iterable<? extends T> iterable, int i14) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
        }
        if (i14 == 0) {
            return m123352q1(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i14;
            if (size <= 0) {
                return C41063f.m123527n();
            }
            if (size == 1) {
                return C41062e.m123518e(m123303F0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i14 < size2) {
                        arrayList.add(((List) iterable).get(i14));
                        i14++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i14);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i15 = 0;
        for (T t14 : iterable) {
            if (i15 >= i14) {
                arrayList.add(t14);
            } else {
                i15++;
            }
        }
        return C41063f.m123534u(arrayList);
    }

    @NotNull
    /* renamed from: m1 */
    public static <T, C extends Collection<? super T>> C m123344m1(@NotNull Iterable<? extends T> iterable, @NotNull C destination) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    @NotNull
    /* renamed from: n0 */
    public static <T> List<T> m123345n0(@NotNull List<? extends T> list, int i14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i14 >= 0) {
            return m123336i1(list, C41123b.m123969g(list.size() - i14, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i14 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: n1 */
    public static float[] m123346n1(@NotNull Collection<Float> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            fArr[i14] = it.next().floatValue();
            i14++;
        }
        return fArr;
    }

    /* renamed from: o0 */
    public static final <T> T m123347o0(@NotNull Iterable<? extends T> iterable, int i14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i14) : (T) m123349p0(iterable, i14, new C41048a(i14));
    }

    @NotNull
    /* renamed from: o1 */
    public static <T> HashSet<T> m123348o1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return (HashSet) m123344m1(iterable, new HashSet(C41076s.m123583e(C41064g.m123540y(iterable, 12))));
    }

    /* renamed from: p0 */
    public static final <T> T m123349p0(@NotNull Iterable<? extends T> iterable, int i14, @NotNull Function1<? super Integer, ? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i14 < 0 || i14 >= list.size()) ? defaultValue.invoke(Integer.valueOf(i14)) : (T) list.get(i14);
        }
        if (i14 < 0) {
            return defaultValue.invoke(Integer.valueOf(i14));
        }
        int i15 = 0;
        for (T t14 : iterable) {
            int i16 = i15 + 1;
            if (i14 == i15) {
                return t14;
            }
            i15 = i16;
        }
        return defaultValue.invoke(Integer.valueOf(i14));
    }

    @NotNull
    /* renamed from: p1 */
    public static int[] m123350p1(@NotNull Collection<Integer> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            iArr[i14] = it.next().intValue();
            i14++;
        }
        return iArr;
    }

    /* renamed from: q0 */
    public static <T> T m123351q0(@NotNull Iterable<? extends T> iterable, int i14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m123365x0((List) iterable, i14);
        }
        if (i14 < 0) {
            return null;
        }
        int i15 = 0;
        for (T t14 : iterable) {
            int i16 = i15 + 1;
            if (i14 == i15) {
                return t14;
            }
            i15 = i16;
        }
        return null;
    }

    @NotNull
    /* renamed from: q1 */
    public static <T> List<T> m123352q1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C41063f.m123534u(m123356s1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C41063f.m123527n();
        }
        if (size != 1) {
            return m123358t1(collection);
        }
        return C41062e.m123518e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    @NotNull
    /* renamed from: r0 */
    public static <T> List<T> m123353r0(@NotNull Iterable<? extends T> iterable, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t14 : iterable) {
            if (predicate.invoke(t14).booleanValue()) {
                arrayList.add(t14);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: r1 */
    public static long[] m123354r1(@NotNull Collection<Long> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            jArr[i14] = it.next().longValue();
            i14++;
        }
        return jArr;
    }

    @NotNull
    /* renamed from: s0 */
    public static <T> List<T> m123355s0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return (List) m123357t0(iterable, new ArrayList());
    }

    @NotNull
    /* renamed from: s1 */
    public static final <T> List<T> m123356s1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? m123358t1((Collection) iterable) : (List) m123344m1(iterable, new ArrayList());
    }

    @NotNull
    /* renamed from: t0 */
    public static final <C extends Collection<? super T>, T> C m123357t0(@NotNull Iterable<? extends T> iterable, @NotNull C destination) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (T t14 : iterable) {
            if (t14 != null) {
                destination.add(t14);
            }
        }
        return destination;
    }

    @NotNull
    /* renamed from: t1 */
    public static <T> List<T> m123358t1(@NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return new ArrayList(collection);
    }

    /* renamed from: u0 */
    public static <T> T m123359u0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m123361v0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    @NotNull
    /* renamed from: u1 */
    public static <T> Set<T> m123360u1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m123344m1(iterable, new LinkedHashSet());
    }

    /* renamed from: v0 */
    public static <T> T m123361v0(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    @NotNull
    /* renamed from: v1 */
    public static <T> Set<T> m123362v1(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return C41081x.m123633i((Set) m123344m1(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C41081x.m123629e();
        }
        if (size != 1) {
            return (Set) m123344m1(iterable, new LinkedHashSet(C41076s.m123583e(collection.size())));
        }
        return C41080w.m123628d(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* renamed from: w0 */
    public static <T> T m123363w0(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @NotNull
    /* renamed from: w1 */
    public static <T> Set<T> m123364w1(@NotNull Iterable<? extends T> iterable, @NotNull Iterable<? extends T> other) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Set<T> setM123360u1 = m123360u1(iterable);
        C41068k.m123544E(setM123360u1, other);
        return setM123360u1;
    }

    /* renamed from: x0 */
    public static <T> T m123365x0(@NotNull List<? extends T> list, int i14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i14 < 0 || i14 >= list.size()) {
            return null;
        }
        return list.get(i14);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: x1 */
    public static <T> List<List<T>> m123366x1(@NotNull Iterable<? extends T> iterable, int i14, int i15, boolean z14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        SlidingWindowKt.m123398a(i14, i15);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM123399b = SlidingWindowKt.m123399b(iterable.iterator(), i14, i15, z14, false);
            while (itM123399b.hasNext()) {
                arrayList.add((List) itM123399b.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i15) + (size % i15 == 0 ? 0 : 1));
        int i16 = 0;
        while (i16 >= 0 && i16 < size) {
            int iM123974l = C41123b.m123974l(i14, size - i16);
            if (iM123974l < i14 && !z14) {
                return arrayList2;
            }
            ArrayList arrayList3 = new ArrayList(iM123974l);
            for (int i17 = 0; i17 < iM123974l; i17++) {
                arrayList3.add(list.get(i17 + i16));
            }
            arrayList2.add(arrayList3);
            i16 += i15;
        }
        return arrayList2;
    }

    /* renamed from: y0 */
    public static <T> int m123367y0(@NotNull Iterable<? extends T> iterable, T t14) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t14);
        }
        int i14 = 0;
        for (T t15 : iterable) {
            if (i14 < 0) {
                C41063f.m123537x();
            }
            if (Intrinsics.m123810e(t14, t15)) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: y1 */
    public static final <T, R> List<R> m123368y1(@NotNull Iterable<? extends T> iterable, int i14, int i15, boolean z14, @NotNull Function1<? super List<? extends T>, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        SlidingWindowKt.m123398a(i14, i15);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itM123399b = SlidingWindowKt.m123399b(iterable.iterator(), i14, i15, z14, true);
            while (itM123399b.hasNext()) {
                arrayList.add(transform.invoke((List) itM123399b.next()));
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        int i16 = 0;
        ArrayList arrayList2 = new ArrayList((size / i15) + (size % i15 == 0 ? 0 : 1));
        MovingSubList movingSubList = new MovingSubList(list);
        while (i16 >= 0 && i16 < size) {
            int iM123974l = C41123b.m123974l(i14, size - i16);
            if (!z14 && iM123974l < i14) {
                return arrayList2;
            }
            movingSubList.m123387b(i16, iM123974l + i16);
            arrayList2.add(transform.invoke(movingSubList));
            i16 += i15;
        }
        return arrayList2;
    }

    /* renamed from: z0 */
    public static <T> int m123369z0(@NotNull List<? extends T> list, T t14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.indexOf(t14);
    }

    /* renamed from: z1 */
    public static /* synthetic */ List m123370z1(Iterable iterable, int i14, int i15, boolean z14, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 1;
        }
        if ((i16 & 4) != 0) {
            z14 = false;
        }
        return m123366x1(iterable, i14, i15, z14);
    }
}

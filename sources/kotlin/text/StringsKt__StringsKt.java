package kotlin.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Strings.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u000b\u0010\n\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\f\u0010\n\u001a#\u0010\u0010\u001a\u00020\b*\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0018\u001a\u00020\u0017*\u00020\bH\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%\u001a#\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b&\u0010#\u001a#\u0010'\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b'\u0010%\u001a#\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b(\u0010#\u001a#\u0010)\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b)\u0010%\u001a#\u0010*\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b*\u0010#\u001a#\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b+\u0010%\u001a)\u0010/\u001a\u00020\b*\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b/\u00100\u001a!\u00101\u001a\u00020\b*\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r¢\u0006\u0004\b1\u00102\u001a\u0019\u00103\u001a\u00020\b*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b3\u00104\u001a\u0019\u00106\u001a\u00020\u0000*\u00020\u00002\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107\u001a\u0019\u00109\u001a\u00020\u0000*\u00020\u00002\u0006\u00108\u001a\u00020\b¢\u0006\u0004\b9\u00107\u001a!\u0010:\u001a\u00020\u0000*\u00020\u00002\u0006\u00105\u001a\u00020\b2\u0006\u00108\u001a\u00020\b¢\u0006\u0004\b:\u0010;\u001a\u0019\u0010<\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b<\u00107\u001a+\u0010=\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b=\u0010>\u001a+\u0010?\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b?\u0010>\u001a;\u0010D\u001a\u00020\u0014*\u00020\b2\u0006\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u0014H\u0000¢\u0006\u0004\bD\u0010E\u001a#\u0010G\u001a\u00020\u0014*\u00020\b2\u0006\u0010F\u001a\u00020\u00022\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bG\u0010H\u001a#\u0010I\u001a\u00020\u0014*\u00020\b2\u0006\u0010F\u001a\u00020\u00022\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bI\u0010H\u001a#\u0010J\u001a\u00020\u0014*\u00020\b2\u0006\u00105\u001a\u00020\b2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bJ\u0010K\u001a#\u0010L\u001a\u00020\u0014*\u00020\b2\u0006\u00108\u001a\u00020\b2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bL\u0010K\u001a-\u0010M\u001a\u00020\r*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bM\u0010N\u001a-\u0010O\u001a\u00020\r*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bO\u0010N\u001a=\u0010Q\u001a\u00020\r*\u00020\b2\u0006\u0010A\u001a\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u00142\b\b\u0002\u0010P\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010R\u001aG\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000\u0018\u00010U*\u00020\b2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00000S2\u0006\u0010,\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\u0014H\u0002¢\u0006\u0004\bV\u0010W\u001aA\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000\u0018\u00010U*\u00020\b2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00000S2\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bX\u0010Y\u001a-\u0010Z\u001a\u00020\r*\u00020\b2\u0006\u0010F\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\bZ\u0010[\u001a-\u0010]\u001a\u00020\r*\u00020\b2\u0006\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\b]\u0010^\u001a-\u0010_\u001a\u00020\r*\u00020\b2\u0006\u0010F\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\b_\u0010[\u001a-\u0010`\u001a\u00020\r*\u00020\b2\u0006\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u0014¢\u0006\u0004\b`\u0010^\u001a&\u0010a\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\b2\b\b\u0002\u0010C\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\ba\u0010K\u001a&\u0010b\u001a\u00020\u0014*\u00020\b2\u0006\u0010F\u001a\u00020\u00022\b\b\u0002\u0010C\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\bb\u0010H\u001a?\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001a0e*\u00020\b2\u0006\u0010c\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u00142\b\b\u0002\u0010d\u001a\u00020\rH\u0002¢\u0006\u0004\bf\u0010g\u001aG\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001a0e*\u00020\b2\u000e\u0010c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000h2\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\u00142\b\b\u0002\u0010d\u001a\u00020\rH\u0002¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010l\u001a\u00020k2\u0006\u0010d\u001a\u00020\rH\u0000¢\u0006\u0004\bl\u0010m\u001a?\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00000e*\u00020\b2\u0012\u0010c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000h\"\u00020\u00002\b\b\u0002\u0010C\u001a\u00020\u00142\b\b\u0002\u0010d\u001a\u00020\r¢\u0006\u0004\bn\u0010o\u001a?\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00000p*\u00020\b2\u0012\u0010c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000h\"\u00020\u00002\b\b\u0002\u0010C\u001a\u00020\u00142\b\b\u0002\u0010d\u001a\u00020\r¢\u0006\u0004\bq\u0010r\u001a7\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00000p*\u00020\b2\n\u0010c\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u0010C\u001a\u00020\u00142\b\b\u0002\u0010d\u001a\u00020\r¢\u0006\u0004\bs\u0010t\u001a1\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00000p*\u00020\b2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\rH\u0002¢\u0006\u0004\bu\u0010v\u001a\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00000e*\u00020\b¢\u0006\u0004\bw\u0010x\u001a\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00000p*\u00020\b¢\u0006\u0004\by\u0010z\u001a\u001f\u0010{\u001a\u00020\u0014*\u0004\u0018\u00010\b2\b\u0010A\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b{\u0010|\u001a\u001f\u0010}\u001a\u00020\u0014*\u0004\u0018\u00010\b2\b\u0010A\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b}\u0010|\u001a\u0013\u0010~\u001a\u00020\u0014*\u00020\u0000H\u0007¢\u0006\u0004\b~\u0010\u007f\u001a\u0018\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0014*\u00020\u0000H\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0018\u0010\u0084\u0001\u001a\u00020\u001a*\u00020\b8F¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0018\u0010\u0087\u0001\u001a\u00020\r*\u00020\b8F¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0088\u0001"}, m122960d2 = {"", "", "", "chars", "u1", "(Ljava/lang/String;[C)Ljava/lang/String;", "y1", "w1", "", "t1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "x1", "v1", "", "length", "padChar", "w0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "x0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "n0", "(Ljava/lang/CharSequence;)Z", "Lkotlin/collections/CharIterator;", "o0", "(Ljava/lang/CharSequence;)Lkotlin/collections/CharIterator;", "Lkotlin/ranges/IntRange;", "range", "a1", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "Z0", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "j1", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "k1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b1", "c1", "n1", "o1", "f1", "g1", "startIndex", "endIndex", "replacement", "N0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "E0", "(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;", "F0", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/CharSequence;", "prefix", "D0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "G0", "I0", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "H0", "J0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "L0", "thisOffset", "other", "otherOffset", "ignoreCase", "C0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "V0", "(Ljava/lang/CharSequence;CZ)Z", "X", "W0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "Y", "m0", "(Ljava/lang/CharSequence;[CIZ)I", "t0", "last", "i0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "c0", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "b0", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZ)Lkotlin/Pair;", "g0", "(Ljava/lang/CharSequence;CIZ)I", "string", "h0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "p0", "q0", "S", "R", "delimiters", "limit", "Lkotlin/sequences/Sequence;", "y0", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/Sequence;", "", "z0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", "", "O0", "(I)V", "T0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lkotlin/sequences/Sequence;", "", "Q0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "P0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "R0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "u0", "(Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;", "v0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "V", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "W", "r1", "(Ljava/lang/String;)Z", "s1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "e0", "(Ljava/lang/CharSequence;)Lkotlin/ranges/IntRange;", "indices", "f0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/StringsKt")
@SourceDebugExtension
/* loaded from: classes11.dex */
public class StringsKt__StringsKt extends C41405k {

    /* compiled from: Strings.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "currentIndex", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;I)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: kotlin.text.StringsKt__StringsKt$a */
    public static final class C41392a extends Lambda implements Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {

        /* renamed from: d */
        public final /* synthetic */ char[] f164501d;

        /* renamed from: e */
        public final /* synthetic */ boolean f164502e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41392a(char[] cArr, boolean z14) {
            super(2);
            this.f164501d = cArr;
            this.f164502e = z14;
        }

        /* renamed from: a */
        public final Pair<Integer, Integer> m130364a(CharSequence $receiver, int i14) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            int iM130337m0 = StringsKt__StringsKt.m130337m0($receiver, this.f164501d, i14, this.f164502e);
            if (iM130337m0 < 0) {
                return null;
            }
            return TuplesKt.m122991a(Integer.valueOf(iM130337m0), 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
            return m130364a(charSequence, num.intValue());
        }
    }

    /* compiled from: Strings.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "currentIndex", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;I)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: kotlin.text.StringsKt__StringsKt$b */
    public static final class C41393b extends Lambda implements Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f164503d;

        /* renamed from: e */
        public final /* synthetic */ boolean f164504e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41393b(List<String> list, boolean z14) {
            super(2);
            this.f164503d = list;
            this.f164504e = z14;
        }

        /* renamed from: a */
        public final Pair<Integer, Integer> m130365a(CharSequence $receiver, int i14) {
            Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
            Pair pairM130317c0 = StringsKt__StringsKt.m130317c0($receiver, this.f164503d, i14, this.f164504e, false);
            if (pairM130317c0 != null) {
                return TuplesKt.m122991a(pairM130317c0.m122970e(), Integer.valueOf(((String) pairM130317c0.m122971f()).length()));
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
            return m130365a(charSequence, num.intValue());
        }
    }

    /* compiled from: Strings.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/ranges/IntRange;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/ranges/IntRange;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.text.StringsKt__StringsKt$c */
    public static final class C41394c extends Lambda implements Function1<IntRange, String> {

        /* renamed from: d */
        public final /* synthetic */ CharSequence f164505d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41394c(CharSequence charSequence) {
            super(1);
            this.f164505d = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(IntRange it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return StringsKt__StringsKt.m130312Z0(this.f164505d, it);
        }
    }

    /* renamed from: A0 */
    public static /* synthetic */ Sequence m130277A0(CharSequence charSequence, char[] cArr, int i14, boolean z14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            z14 = false;
        }
        if ((i16 & 8) != 0) {
            i15 = 0;
        }
        return m130361y0(charSequence, cArr, i14, z14, i15);
    }

    /* renamed from: B0 */
    public static /* synthetic */ Sequence m130278B0(CharSequence charSequence, String[] strArr, int i14, boolean z14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            z14 = false;
        }
        if ((i16 & 8) != 0) {
            i15 = 0;
        }
        return m130363z0(charSequence, strArr, i14, z14, i15);
    }

    /* renamed from: C0 */
    public static final boolean m130279C0(@NotNull CharSequence charSequence, int i14, @NotNull CharSequence other, int i15, int i16, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i15 < 0 || i14 < 0 || i14 > charSequence.length() - i16 || i15 > other.length() - i16) {
            return false;
        }
        for (int i17 = 0; i17 < i16; i17++) {
            if (!C41395a.m130381f(charSequence.charAt(i14 + i17), other.charAt(i15 + i17), z14)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: D0 */
    public static String m130280D0(@NotNull String str, @NotNull CharSequence prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!m130310Y0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: E0 */
    public static final CharSequence m130281E0(@NotNull CharSequence charSequence, int i14, int i15) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i15 < i14) {
            throw new IndexOutOfBoundsException("End index (" + i15 + ") is less than start index (" + i14 + ").");
        }
        if (i15 == i14) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb4 = new StringBuilder(charSequence.length() - (i15 - i14));
        sb4.append(charSequence, 0, i14);
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append(charSequence, i15, charSequence.length());
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        return sb4;
    }

    @NotNull
    /* renamed from: F0 */
    public static CharSequence m130282F0(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        return m130281E0(charSequence, range.getStart().intValue(), range.mo123923k().intValue() + 1);
    }

    @NotNull
    /* renamed from: G0 */
    public static String m130283G0(@NotNull String str, @NotNull CharSequence suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!m130313a0(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: H0 */
    public static String m130284H0(@NotNull String str, @NotNull CharSequence delimiter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        return m130285I0(str, delimiter, delimiter);
    }

    @NotNull
    /* renamed from: I0 */
    public static final String m130285I0(@NotNull String str, @NotNull CharSequence prefix, @NotNull CharSequence suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !m130310Y0(str, prefix, false, 2, null) || !m130313a0(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: J0 */
    public static final String m130286J0(@NotNull String str, @NotNull String delimiter, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130335l0 = m130335l0(str, delimiter, 0, false, 6, null);
        return iM130335l0 == -1 ? missingDelimiterValue : m130290N0(str, iM130335l0 + delimiter.length(), str.length(), replacement).toString();
    }

    /* renamed from: K0 */
    public static /* synthetic */ String m130287K0(String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str4 = str;
        }
        return m130286J0(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: L0 */
    public static final String m130288L0(@NotNull String str, @NotNull String delimiter, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130349s0 = m130349s0(str, delimiter, 0, false, 6, null);
        return iM130349s0 == -1 ? missingDelimiterValue : m130290N0(str, iM130349s0 + delimiter.length(), str.length(), replacement).toString();
    }

    /* renamed from: M0 */
    public static /* synthetic */ String m130289M0(String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str4 = str;
        }
        return m130288L0(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: N0 */
    public static CharSequence m130290N0(@NotNull CharSequence charSequence, int i14, int i15, @NotNull CharSequence replacement) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        if (i15 >= i14) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(charSequence, 0, i14);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            sb4.append(replacement);
            sb4.append(charSequence, i15, charSequence.length());
            Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            return sb4;
        }
        throw new IndexOutOfBoundsException("End index (" + i15 + ") is less than start index (" + i14 + ").");
    }

    /* renamed from: O0 */
    public static final void m130291O0(int i14) {
        if (i14 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i14).toString());
    }

    @NotNull
    /* renamed from: P0 */
    public static final List<String> m130292P0(@NotNull CharSequence charSequence, @NotNull char[] delimiters, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m130296R0(charSequence, String.valueOf(delimiters[0]), z14, i14);
        }
        Iterable iterableM130133m = SequencesKt___SequencesKt.m130133m(m130277A0(charSequence, delimiters, 0, z14, i14, 2, null));
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterableM130133m, 10));
        Iterator it = iterableM130133m.iterator();
        while (it.hasNext()) {
            arrayList.add(m130312Z0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: Q0 */
    public static final List<String> m130294Q0(@NotNull CharSequence charSequence, @NotNull String[] delimiters, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m130296R0(charSequence, str, z14, i14);
            }
        }
        Iterable iterableM130133m = SequencesKt___SequencesKt.m130133m(m130278B0(charSequence, delimiters, 0, z14, i14, 2, null));
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterableM130133m, 10));
        Iterator it = iterableM130133m.iterator();
        while (it.hasNext()) {
            arrayList.add(m130312Z0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    /* renamed from: R */
    public static final boolean m130295R(@NotNull CharSequence charSequence, char c14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return m130333k0(charSequence, c14, 0, z14, 2, null) >= 0;
    }

    /* renamed from: R0 */
    public static final List<String> m130296R0(CharSequence charSequence, String str, boolean z14, int i14) {
        m130291O0(i14);
        int length = 0;
        int iM130327h0 = m130327h0(charSequence, str, 0, z14);
        if (iM130327h0 == -1 || i14 == 1) {
            return C41062e.m123518e(charSequence.toString());
        }
        boolean z15 = i14 > 0;
        ArrayList arrayList = new ArrayList(z15 ? C41123b.m123974l(i14, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM130327h0).toString());
            length = str.length() + iM130327h0;
            if (z15 && arrayList.size() == i14 - 1) {
                break;
            }
            iM130327h0 = m130327h0(charSequence, str, length, z14);
        } while (iM130327h0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* renamed from: S */
    public static boolean m130297S(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof String ? m130335l0(charSequence, (String) other, 0, z14, 2, null) >= 0 : m130331j0(charSequence, other, 0, charSequence.length(), z14, false, 16, null) >= 0;
    }

    /* renamed from: S0 */
    public static /* synthetic */ List m130298S0(CharSequence charSequence, char[] cArr, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m130292P0(charSequence, cArr, z14, i14);
    }

    /* renamed from: T */
    public static /* synthetic */ boolean m130299T(CharSequence charSequence, char c14, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130295R(charSequence, c14, z14);
    }

    @NotNull
    /* renamed from: T0 */
    public static final Sequence<String> m130300T0(@NotNull CharSequence charSequence, @NotNull String[] delimiters, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        return SequencesKt___SequencesKt.m130121A(m130278B0(charSequence, delimiters, 0, z14, i14, 2, null), new C41394c(charSequence));
    }

    /* renamed from: U */
    public static /* synthetic */ boolean m130301U(CharSequence charSequence, CharSequence charSequence2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130297S(charSequence, charSequence2, z14);
    }

    /* renamed from: U0 */
    public static /* synthetic */ Sequence m130302U0(CharSequence charSequence, String[] strArr, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m130300T0(charSequence, strArr, z14, i14);
    }

    /* renamed from: V */
    public static final boolean m130303V(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return C41405k.m130398A((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i14 = 0; i14 < length; i14++) {
            if (!C41395a.m130381f(charSequence.charAt(i14), charSequence2.charAt(i14), true)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: V0 */
    public static final boolean m130304V0(@NotNull CharSequence charSequence, char c14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && C41395a.m130381f(charSequence.charAt(0), c14, z14);
    }

    /* renamed from: W */
    public static final boolean m130305W(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return Intrinsics.m123810e(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i14 = 0; i14 < length; i14++) {
            if (charSequence.charAt(i14) != charSequence2.charAt(i14)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: W0 */
    public static final boolean m130306W0(@NotNull CharSequence charSequence, @NotNull CharSequence prefix, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return (!z14 && (charSequence instanceof String) && (prefix instanceof String)) ? C41405k.m130413P((String) charSequence, (String) prefix, false, 2, null) : m130279C0(charSequence, 0, prefix, 0, prefix.length(), z14);
    }

    /* renamed from: X */
    public static final boolean m130307X(@NotNull CharSequence charSequence, char c14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && C41395a.m130381f(charSequence.charAt(m130323f0(charSequence)), c14, z14);
    }

    /* renamed from: X0 */
    public static /* synthetic */ boolean m130308X0(CharSequence charSequence, char c14, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130304V0(charSequence, c14, z14);
    }

    /* renamed from: Y */
    public static final boolean m130309Y(@NotNull CharSequence charSequence, @NotNull CharSequence suffix, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return (!z14 && (charSequence instanceof String) && (suffix instanceof String)) ? C41405k.m130421z((String) charSequence, (String) suffix, false, 2, null) : m130279C0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z14);
    }

    /* renamed from: Y0 */
    public static /* synthetic */ boolean m130310Y0(CharSequence charSequence, CharSequence charSequence2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130306W0(charSequence, charSequence2, z14);
    }

    /* renamed from: Z */
    public static /* synthetic */ boolean m130311Z(CharSequence charSequence, char c14, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130307X(charSequence, c14, z14);
    }

    @NotNull
    /* renamed from: Z0 */
    public static final String m130312Z0(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.mo123923k().intValue() + 1).toString();
    }

    /* renamed from: a0 */
    public static /* synthetic */ boolean m130313a0(CharSequence charSequence, CharSequence charSequence2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130309Y(charSequence, charSequence2, z14);
    }

    @NotNull
    /* renamed from: a1 */
    public static String m130314a1(@NotNull String str, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        String strSubstring = str.substring(range.getStart().intValue(), range.mo123923k().intValue() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: b0 */
    public static final Pair<Integer, String> m130315b0(@NotNull CharSequence charSequence, @NotNull Collection<String> strings, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(strings, "strings");
        return m130317c0(charSequence, strings, i14, z14, false);
    }

    @NotNull
    /* renamed from: b1 */
    public static String m130316b1(@NotNull String str, char c14, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130333k0 = m130333k0(str, c14, 0, false, 6, null);
        if (iM130333k0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM130333k0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: c0 */
    public static final Pair<Integer, String> m130317c0(CharSequence charSequence, Collection<String> collection, int i14, boolean z14, boolean z15) {
        CharSequence charSequence2;
        Object next;
        boolean z16;
        Object next2;
        if (!z14 && collection.size() == 1) {
            String str = (String) CollectionsKt.m123323Z0(collection);
            int iM130335l0 = !z15 ? m130335l0(charSequence, str, i14, false, 4, null) : m130349s0(charSequence, str, i14, false, 4, null);
            if (iM130335l0 < 0) {
                return null;
            }
            return TuplesKt.m122991a(Integer.valueOf(iM130335l0), str);
        }
        CharSequence charSequence3 = charSequence;
        IntProgression intRange = !z15 ? new IntRange(C41123b.m123969g(i14, 0), charSequence3.length()) : C41123b.m123986x(C41123b.m123974l(i14, m130323f0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iM123930o = intRange.getFirst();
            int iM123931p = intRange.getLast();
            int iM123932q = intRange.getStep();
            if ((iM123932q > 0 && iM123930o <= iM123931p) || (iM123932q < 0 && iM123931p <= iM123930o)) {
                int i15 = iM123930o;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z16 = z14;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z16 = z14;
                        if (C41405k.m130401D(str2, 0, (String) charSequence3, i15, str2.length(), z16)) {
                            break;
                        }
                        z14 = z16;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i15 == iM123931p) {
                            break;
                        }
                        i15 += iM123932q;
                        z14 = z16;
                    } else {
                        return TuplesKt.m122991a(Integer.valueOf(i15), str3);
                    }
                }
            }
        } else {
            boolean z17 = z14;
            int iM123930o2 = intRange.getFirst();
            int iM123931p2 = intRange.getLast();
            int iM123932q2 = intRange.getStep();
            if ((iM123932q2 > 0 && iM123930o2 <= iM123931p2) || (iM123932q2 < 0 && iM123931p2 <= iM123930o2)) {
                int i16 = iM123930o2;
                while (true) {
                    Iterator<T> it4 = collection.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it4.next();
                        String str4 = (String) next;
                        boolean z18 = z17;
                        charSequence2 = charSequence3;
                        z17 = z18;
                        if (m130279C0(str4, 0, charSequence2, i16, str4.length(), z18)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i16 == iM123931p2) {
                            break;
                        }
                        i16 += iM123932q2;
                        charSequence3 = charSequence2;
                    } else {
                        return TuplesKt.m122991a(Integer.valueOf(i16), str5);
                    }
                }
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: c1 */
    public static String m130318c1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130335l0 = m130335l0(str, delimiter, 0, false, 6, null);
        if (iM130335l0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM130335l0 + delimiter.length(), str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: d0 */
    public static /* synthetic */ Pair m130319d0(CharSequence charSequence, Collection collection, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        return m130315b0(charSequence, collection, i14, z14);
    }

    /* renamed from: d1 */
    public static /* synthetic */ String m130320d1(String str, char c14, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = str;
        }
        return m130316b1(str, c14, str2);
    }

    @NotNull
    /* renamed from: e0 */
    public static IntRange m130321e0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new IntRange(0, charSequence.length() - 1);
    }

    /* renamed from: e1 */
    public static /* synthetic */ String m130322e1(String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str3 = str;
        }
        return m130318c1(str, str2, str3);
    }

    /* renamed from: f0 */
    public static int m130323f0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    @NotNull
    /* renamed from: f1 */
    public static String m130324f1(@NotNull String str, char c14, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130347r0 = m130347r0(str, c14, 0, false, 6, null);
        if (iM130347r0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM130347r0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: g0 */
    public static final int m130325g0(@NotNull CharSequence charSequence, char c14, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z14 || !(charSequence instanceof String)) ? m130337m0(charSequence, new char[]{c14}, i14, z14) : ((String) charSequence).indexOf(c14, i14);
    }

    @NotNull
    /* renamed from: g1 */
    public static String m130326g1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130349s0 = m130349s0(str, delimiter, 0, false, 6, null);
        if (iM130349s0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM130349s0 + delimiter.length(), str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: h0 */
    public static final int m130327h0(@NotNull CharSequence charSequence, @NotNull String string, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z14 || !(charSequence instanceof String)) ? m130331j0(charSequence, string, i14, charSequence.length(), z14, false, 16, null) : ((String) charSequence).indexOf(string, i14);
    }

    /* renamed from: h1 */
    public static /* synthetic */ String m130328h1(String str, char c14, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = str;
        }
        return m130324f1(str, c14, str2);
    }

    /* renamed from: i0 */
    public static final int m130329i0(CharSequence charSequence, CharSequence charSequence2, int i14, int i15, boolean z14, boolean z15) {
        IntProgression intRange = !z15 ? new IntRange(C41123b.m123969g(i14, 0), C41123b.m123974l(i15, charSequence.length())) : C41123b.m123986x(C41123b.m123974l(i14, m130323f0(charSequence)), C41123b.m123969g(i15, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM123930o = intRange.getFirst();
            int iM123931p = intRange.getLast();
            int iM123932q = intRange.getStep();
            if ((iM123932q <= 0 || iM123930o > iM123931p) && (iM123932q >= 0 || iM123931p > iM123930o)) {
                return -1;
            }
            int i16 = iM123930o;
            while (true) {
                boolean z16 = z14;
                if (C41405k.m130401D((String) charSequence2, 0, (String) charSequence, i16, charSequence2.length(), z16)) {
                    return i16;
                }
                if (i16 == iM123931p) {
                    return -1;
                }
                i16 += iM123932q;
                z14 = z16;
            }
        } else {
            boolean z17 = z14;
            int iM123930o2 = intRange.getFirst();
            int iM123931p2 = intRange.getLast();
            int iM123932q2 = intRange.getStep();
            if ((iM123932q2 <= 0 || iM123930o2 > iM123931p2) && (iM123932q2 >= 0 || iM123931p2 > iM123930o2)) {
                return -1;
            }
            int i17 = iM123930o2;
            while (true) {
                boolean z18 = z17;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z17 = z18;
                if (m130279C0(charSequence4, 0, charSequence3, i17, charSequence2.length(), z18)) {
                    return i17;
                }
                if (i17 == iM123931p2) {
                    return -1;
                }
                i17 += iM123932q2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    /* renamed from: i1 */
    public static /* synthetic */ String m130330i1(String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str3 = str;
        }
        return m130326g1(str, str2, str3);
    }

    /* renamed from: j0 */
    public static /* synthetic */ int m130331j0(CharSequence charSequence, CharSequence charSequence2, int i14, int i15, boolean z14, boolean z15, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            z15 = false;
        }
        return m130329i0(charSequence, charSequence2, i14, i15, z14, z15);
    }

    @NotNull
    /* renamed from: j1 */
    public static String m130332j1(@NotNull String str, char c14, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130333k0 = m130333k0(str, c14, 0, false, 6, null);
        if (iM130333k0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM130333k0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: k0 */
    public static /* synthetic */ int m130333k0(CharSequence charSequence, char c14, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        return m130325g0(charSequence, c14, i14, z14);
    }

    @NotNull
    /* renamed from: k1 */
    public static final String m130334k1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130335l0 = m130335l0(str, delimiter, 0, false, 6, null);
        if (iM130335l0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM130335l0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: l0 */
    public static /* synthetic */ int m130335l0(CharSequence charSequence, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        return m130327h0(charSequence, str, i14, z14);
    }

    /* renamed from: l1 */
    public static /* synthetic */ String m130336l1(String str, char c14, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = str;
        }
        return m130332j1(str, c14, str2);
    }

    /* renamed from: m0 */
    public static final int m130337m0(@NotNull CharSequence charSequence, @NotNull char[] chars, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z14 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ArraysKt___ArraysKt.m123216L0(chars), i14);
        }
        int iM123969g = C41123b.m123969g(i14, 0);
        int iM130323f0 = m130323f0(charSequence);
        if (iM123969g > iM130323f0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iM123969g);
            for (char c14 : chars) {
                if (C41395a.m130381f(c14, cCharAt, z14)) {
                    return iM123969g;
                }
            }
            if (iM123969g == iM130323f0) {
                return -1;
            }
            iM123969g++;
        }
    }

    /* renamed from: m1 */
    public static /* synthetic */ String m130338m1(String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str3 = str;
        }
        return m130334k1(str, str2, str3);
    }

    /* renamed from: n0 */
    public static boolean m130339n0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i14 = 0; i14 < charSequence.length(); i14++) {
            if (!CharsKt__CharJVMKt.m130183b(charSequence.charAt(i14))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: n1 */
    public static final String m130340n1(@NotNull String str, char c14, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130347r0 = m130347r0(str, c14, 0, false, 6, null);
        if (iM130347r0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM130347r0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: o0 */
    public static final CharIterator m130341o0(@NotNull final CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new CharIterator() { // from class: kotlin.text.StringsKt__StringsKt$iterator$1

            /* renamed from: d, reason: from kotlin metadata */
            public int index;

            @Override // kotlin.collections.CharIterator
            /* renamed from: a */
            public char mo123294a() {
                CharSequence charSequence2 = charSequence;
                int i14 = this.index;
                this.index = i14 + 1;
                return charSequence2.charAt(i14);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < charSequence.length();
            }
        };
    }

    @NotNull
    /* renamed from: o1 */
    public static String m130342o1(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM130349s0 = m130349s0(str, delimiter, 0, false, 6, null);
        if (iM130349s0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM130349s0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: p0 */
    public static final int m130343p0(@NotNull CharSequence charSequence, char c14, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z14 || !(charSequence instanceof String)) ? m130351t0(charSequence, new char[]{c14}, i14, z14) : ((String) charSequence).lastIndexOf(c14, i14);
    }

    /* renamed from: p1 */
    public static /* synthetic */ String m130344p1(String str, char c14, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = str;
        }
        return m130340n1(str, c14, str2);
    }

    /* renamed from: q0 */
    public static final int m130345q0(@NotNull CharSequence charSequence, @NotNull String string, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z14 || !(charSequence instanceof String)) ? m130329i0(charSequence, string, i14, 0, z14, true) : ((String) charSequence).lastIndexOf(string, i14);
    }

    /* renamed from: q1 */
    public static /* synthetic */ String m130346q1(String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str3 = str;
        }
        return m130342o1(str, str2, str3);
    }

    /* renamed from: r0 */
    public static /* synthetic */ int m130347r0(CharSequence charSequence, char c14, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = m130323f0(charSequence);
        }
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        return m130343p0(charSequence, c14, i14, z14);
    }

    @SinceKotlin
    /* renamed from: r1 */
    public static boolean m130348r1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.m123810e(str, InterfaceC20301b.a.f69438p)) {
            return true;
        }
        if (Intrinsics.m123810e(str, "false")) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: " + str);
    }

    /* renamed from: s0 */
    public static /* synthetic */ int m130349s0(CharSequence charSequence, String str, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = m130323f0(charSequence);
        }
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        return m130345q0(charSequence, str, i14, z14);
    }

    @SinceKotlin
    /* renamed from: s1 */
    public static Boolean m130350s1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.m123810e(str, InterfaceC20301b.a.f69438p)) {
            return Boolean.TRUE;
        }
        if (Intrinsics.m123810e(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, String[] strArr, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return m130294Q0(charSequence, strArr, z14, i14);
    }

    /* renamed from: t0 */
    public static final int m130351t0(@NotNull CharSequence charSequence, @NotNull char[] chars, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z14 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ArraysKt___ArraysKt.m123216L0(chars), i14);
        }
        for (int iM123974l = C41123b.m123974l(i14, m130323f0(charSequence)); -1 < iM123974l; iM123974l--) {
            char cCharAt = charSequence.charAt(iM123974l);
            for (char c14 : chars) {
                if (C41395a.m130381f(c14, cCharAt, z14)) {
                    return iM123974l;
                }
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: t1 */
    public static CharSequence m130352t1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i14 = 0;
        boolean z14 = false;
        while (i14 <= length) {
            boolean zM130183b = CharsKt__CharJVMKt.m130183b(charSequence.charAt(!z14 ? i14 : length));
            if (z14) {
                if (!zM130183b) {
                    break;
                }
                length--;
            } else if (zM130183b) {
                i14++;
            } else {
                z14 = true;
            }
        }
        return charSequence.subSequence(i14, length + 1);
    }

    @NotNull
    /* renamed from: u0 */
    public static final Sequence<String> m130353u0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return m130302U0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    @NotNull
    /* renamed from: u1 */
    public static String m130354u1(@NotNull String str, @NotNull char... chars) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        int i14 = 0;
        boolean z14 = false;
        while (i14 <= length) {
            boolean zM123215L = ArraysKt___ArraysKt.m123215L(chars, str.charAt(!z14 ? i14 : length));
            if (z14) {
                if (!zM123215L) {
                    break;
                }
                length--;
            } else if (zM123215L) {
                i14++;
            } else {
                z14 = true;
            }
        }
        return str.subSequence(i14, length + 1).toString();
    }

    @NotNull
    /* renamed from: v0 */
    public static List<String> m130355v0(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return SequencesKt___SequencesKt.m130130J(m130353u0(charSequence));
    }

    @NotNull
    /* renamed from: v1 */
    public static CharSequence m130356v1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i14 = length - 1;
            if (!CharsKt__CharJVMKt.m130183b(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i14 < 0) {
                return "";
            }
            length = i14;
        }
    }

    @NotNull
    /* renamed from: w0 */
    public static final CharSequence m130357w0(@NotNull CharSequence charSequence, int i14, char c14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException("Desired length " + i14 + " is less than zero.");
        }
        if (i14 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb4 = new StringBuilder(i14);
        int length = i14 - charSequence.length();
        int i15 = 1;
        if (1 <= length) {
            while (true) {
                sb4.append(c14);
                if (i15 == length) {
                    break;
                }
                i15++;
            }
        }
        sb4.append(charSequence);
        return sb4;
    }

    @NotNull
    /* renamed from: w1 */
    public static String m130358w1(@NotNull String str, @NotNull char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i14 = length - 1;
                if (!ArraysKt___ArraysKt.m123215L(chars, str.charAt(length))) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i14 < 0) {
                    break;
                }
                length = i14;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    @NotNull
    /* renamed from: x0 */
    public static String m130359x0(@NotNull String str, int i14, char c14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130357w0(str, i14, c14).toString();
    }

    @NotNull
    /* renamed from: x1 */
    public static CharSequence m130360x1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length();
        for (int i14 = 0; i14 < length; i14++) {
            if (!CharsKt__CharJVMKt.m130183b(charSequence.charAt(i14))) {
                return charSequence.subSequence(i14, charSequence.length());
            }
        }
        return "";
    }

    /* renamed from: y0 */
    public static final Sequence<IntRange> m130361y0(CharSequence charSequence, char[] cArr, int i14, boolean z14, int i15) {
        m130291O0(i15);
        return new DelimitedRangesSequence(charSequence, i14, i15, new C41392a(cArr, z14));
    }

    @NotNull
    /* renamed from: y1 */
    public static String m130362y1(@NotNull String str, @NotNull char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length();
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!ArraysKt___ArraysKt.m123215L(chars, str.charAt(i14))) {
                charSequenceSubSequence = str.subSequence(i14, str.length());
                break;
            }
            i14++;
        }
        return charSequenceSubSequence.toString();
    }

    /* renamed from: z0 */
    public static final Sequence<IntRange> m130363z0(CharSequence charSequence, String[] strArr, int i14, boolean z14, int i15) {
        m130291O0(i15);
        return new DelimitedRangesSequence(charSequence, i14, i15, new C41393b(ArraysKt___ArraysJvmKt.m123146d(strArr), z14));
    }
}

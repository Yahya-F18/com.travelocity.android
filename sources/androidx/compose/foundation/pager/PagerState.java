package androidx.compose.foundation.pager;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.C1914g0;
import androidx.compose.foundation.gestures.C1930o0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.C2158e0;
import androidx.compose.foundation.lazy.layout.C2160f0;
import androidx.compose.foundation.lazy.layout.C2165i;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2161g;
import androidx.compose.foundation.lazy.layout.InterfaceC2192v0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import androidx.compose.p019ui.layout.RemeasurementModifier;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ju3.C38171b;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p396l2.C42754c;
import p396l2.InterfaceC42755d;
import p760y0.AbstractC84454k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PagerState.kt */
@Metadata(m122959d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\"\u0010%\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\b\b\u0003\u0010$\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b%\u0010&J%\u0010(\u001a\u00020\u000e*\u00020'2\u0006\u0010#\u001a\u00020\u00022\b\b\u0003\u0010$\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020\u000e*\u00020'2\u0006\u0010*\u001a\u00020\u0002H\u0007¢\u0006\u0004\b+\u0010,J'\u00101\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0018H\u0000¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u000e2\b\b\u0001\u0010#\u001a\u00020\u00022\b\b\u0003\u0010$\u001a\u00020\u0004¢\u0006\u0004\b2\u0010\nJ2\u00105\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\b\b\u0003\u0010$\u001a\u00020\u00042\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020\u000403H\u0086@¢\u0006\u0004\b5\u00106JA\u0010>\u001a\u00020\u000e2\u0006\u00108\u001a\u0002072'\u0010=\u001a#\b\u0001\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0:\u0012\u0006\u0012\u0004\u0018\u00010;09¢\u0006\u0002\b<H\u0096@¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\rJ!\u0010D\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010A\u001a\u00020\u0018H\u0000¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0002¢\u0006\u0004\bE\u0010FJ!\u0010K\u001a\u00020\u00022\u0006\u0010H\u001a\u00020G2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\bI\u0010JR1\u0010T\u001a\u00020L2\u0006\u0010M\u001a\u00020L8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010[\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R$\u0010_\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b_\u0010\\\u001a\u0004\b`\u0010^R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0016\u0010e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0014\u0010h\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR$\u0010j\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bj\u0010\\\u001a\u0004\bk\u0010^R\u0016\u0010l\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010\\R\"\u0010m\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010\u001c\"\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010\\R\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010nR\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00110w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010OR\"\u0010z\u001a\u00020y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR \u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R1\u0010\u008a\u0001\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\b\u0087\u0001\u0010^\"\u0006\b\u0088\u0001\u0010\u0089\u0001R1\u0010\u008e\u0001\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u0086\u0001\u001a\u0005\b\u008c\u0001\u0010^\"\u0006\b\u008d\u0001\u0010\u0089\u0001R\u001f\u0010\u0092\u0001\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010^R\u001e\u0010*\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0090\u0001\u001a\u0005\b\u0094\u0001\u0010^R \u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R \u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010 \u0001\u001a\u00030\u009f\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R7\u0010ª\u0001\u001a\u0005\u0018\u00010¤\u00012\t\u0010M\u001a\u0005\u0018\u00010¤\u00018@@BX\u0080\u008e\u0002¢\u0006\u0017\n\u0005\b¥\u0001\u0010O\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R \u0010¬\u0001\u001a\u00030«\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R-\u0010±\u0001\u001a\u00030°\u00018\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0005\b±\u0001\u0010c\u001a\u0005\b²\u0001\u0010Q\"\u0005\b³\u0001\u0010SR \u0010µ\u0001\u001a\u00030´\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R%\u0010º\u0001\u001a\u00030¹\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\bº\u0001\u0010O\u001a\u0006\b»\u0001\u0010¼\u0001R%\u0010½\u0001\u001a\u00030¹\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b½\u0001\u0010O\u001a\u0006\b¾\u0001\u0010¼\u0001R/\u0010Â\u0001\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¿\u0001\u0010O\u001a\u0005\bÀ\u0001\u0010\u001c\"\u0005\bÁ\u0001\u0010qR/\u0010Æ\u0001\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bÃ\u0001\u0010O\u001a\u0005\bÄ\u0001\u0010\u001c\"\u0005\bÅ\u0001\u0010qR\u001c\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÇ\u0001\u0010OR\u001c\u0010È\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bÈ\u0001\u0010OR\u0016\u0010Ê\u0001\u001a\u00020\u00028&X¦\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010^R\u0016\u0010Ì\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010^R\u0014\u0010Ï\u0001\u001a\u00020\u001d8F¢\u0006\b\u001a\u0006\bÍ\u0001\u0010Î\u0001R\u0016\u0010Ñ\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010^R\u0016\u0010Ó\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010^R\u0016\u0010Õ\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010^R\u0017\u0010Ø\u0001\u001a\u00020\u00048@X\u0080\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001R\u0015\u0010Ü\u0001\u001a\u00030Ù\u00018F¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010^R\u0013\u0010\u0005\u001a\u00020\u00048F¢\u0006\b\u001a\u0006\bÞ\u0001\u0010×\u0001R!\u0010ä\u0001\u001a\u00030ß\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\bà\u0001\u0010á\u0001*\u0006\bâ\u0001\u0010ã\u0001R\u0016\u0010å\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bå\u0001\u0010\u001cR\u0016\u0010ç\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010\u001cR\u0016\u0010é\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bè\u0001\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006ê\u0001"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/foundation/gestures/n0;", "", "currentPage", "", "currentPageOffsetFraction", "Landroidx/compose/foundation/lazy/layout/v0;", "prefetchScheduler", "<init>", "(IFLandroidx/compose/foundation/lazy/layout/v0;)V", "(IF)V", "delta", "performScroll", "(F)F", "", "awaitScrollDependencies", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/pager/t;", "result", "tryRunPrefetch", "(Landroidx/compose/foundation/pager/t;)V", "coerceInPageRange", "(I)I", "scrollDelta", "", "isGestureActionMatchesScroll", "(F)Z", "isNotGestureAction", "()Z", "Landroidx/compose/foundation/pager/m;", "info", "notifyPrefetch", "(FLandroidx/compose/foundation/pager/m;)V", "cancelPrefetchIfVisibleItemsChanged", "(Landroidx/compose/foundation/pager/m;)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "pageOffsetFraction", "scrollToPage", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/h0;", "updateCurrentPage", "(Landroidx/compose/foundation/gestures/h0;IF)V", "targetPage", "updateTargetPage", "(Landroidx/compose/foundation/gestures/h0;I)V", "offsetFraction", "forceRemeasure", "snapToItem$foundation_release", "(IFZ)V", "snapToItem", "requestScrollToPage", "Lv/i;", "animationSpec", "animateScrollToPage", "(IFLv/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "(Landroidx/compose/foundation/pager/t;Z)V", "applyMeasureResult", "getOffsetDistanceInPages", "(I)F", "Landroidx/compose/foundation/pager/q;", "itemProvider", "matchScrollPositionWithKey$foundation_release", "(Landroidx/compose/foundation/pager/q;I)I", "matchScrollPositionWithKey", "Ld1/g;", "<set-?>", "upDownDifference$delegate", "Ln0/i1;", "getUpDownDifference-F1C5BW0$foundation_release", "()J", "setUpDownDifference-k-4lQ0M$foundation_release", "(J)V", "upDownDifference", "Landroidx/compose/foundation/lazy/layout/g;", "animatedScrollScope", "Landroidx/compose/foundation/lazy/layout/g;", "Landroidx/compose/foundation/pager/PagerScrollPosition;", "scrollPosition", "Landroidx/compose/foundation/pager/PagerScrollPosition;", "firstVisiblePage", "I", "getFirstVisiblePage$foundation_release", "()I", "firstVisiblePageOffset", "getFirstVisiblePageOffset$foundation_release", "", "maxScrollOffset", "J", "minScrollOffset", "accumulator", "F", "previousPassDelta", "scrollableState", "Landroidx/compose/foundation/gestures/n0;", "layoutWithMeasurement", "getLayoutWithMeasurement$foundation_release", "layoutWithoutMeasurement", "prefetchingEnabled", "Z", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/f0$b;", "currentPrefetchHandle", "Landroidx/compose/foundation/lazy/layout/f0$b;", "wasPrefetchingForward", "Ln0/i1;", "pagerLayoutInfoState", "Ll2/d;", "density", "Ll2/d;", "getDensity$foundation_release", "()Ll2/d;", "setDensity$foundation_release", "(Ll2/d;)V", "La0/l;", "internalInteractionSource", "La0/l;", "getInternalInteractionSource$foundation_release", "()La0/l;", "programmaticScrollTargetPage$delegate", "Ln0/f1;", "getProgrammaticScrollTargetPage", "setProgrammaticScrollTargetPage", "(I)V", "programmaticScrollTargetPage", "settledPageState$delegate", "getSettledPageState", "setSettledPageState", "settledPageState", "settledPage$delegate", "Ln0/d3;", "getSettledPage", "settledPage", "targetPage$delegate", "getTargetPage", "Landroidx/compose/foundation/lazy/layout/f0;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/f0;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/f0;", "Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/i;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/i;", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "Landroidx/compose/ui/layout/e1;", "remeasurement$delegate", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/e1;", "setRemeasurement", "(Landroidx/compose/ui/layout/e1;)V", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "Ll2/b;", "premeasureConstraints", "getPremeasureConstraints-msEJaDk$foundation_release", "setPremeasureConstraints-BRTryo0$foundation_release", "Landroidx/compose/foundation/lazy/layout/e0;", "pinnedPages", "Landroidx/compose/foundation/lazy/layout/e0;", "getPinnedPages$foundation_release", "()Landroidx/compose/foundation/lazy/layout/e0;", "Landroidx/compose/foundation/lazy/layout/q0;", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "()Ln0/i1;", "measurementScopeInvalidator", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "canScrollForward$delegate", "getCanScrollForward", "setCanScrollForward", "canScrollForward", "canScrollBackward$delegate", "getCanScrollBackward", "setCanScrollBackward", "canScrollBackward", "isLastScrollForwardState", "isLastScrollBackwardState", "getPageCount", "pageCount", "getNumMeasurePasses$foundation_release", "numMeasurePasses", "getLayoutInfo", "()Landroidx/compose/foundation/pager/m;", "layoutInfo", "getPageSpacing$foundation_release", "pageSpacing", "getPageSize$foundation_release", "pageSize", "getPageSizeWithSpacing$foundation_release", "pageSizeWithSpacing", "getPositionThresholdFraction$foundation_release", "()F", "positionThresholdFraction", "La0/j;", "getInteractionSource", "()La0/j;", "interactionSource", "getCurrentPage", "getCurrentPageOffsetFraction", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/pager/PagerState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "getLastScrolledForward", "lastScrolledForward", "getLastScrolledBackward", "lastScrolledBackward", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public abstract class PagerState implements InterfaceC1928n0 {
    public static final int $stable = 0;
    private float accumulator;

    @NotNull
    private final InterfaceC2161g animatedScrollScope;

    @NotNull
    private final AwaitFirstLayoutModifier awaitLayoutModifier;

    @NotNull
    private final C2165i beyondBoundsInfo;

    /* renamed from: canScrollBackward$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 canScrollBackward;

    /* renamed from: canScrollForward$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 canScrollForward;
    private C2160f0.b currentPrefetchHandle;

    @NotNull
    private InterfaceC42755d density;
    private int firstVisiblePage;
    private int firstVisiblePageOffset;
    private int indexToPrefetch;

    @NotNull
    private final InterfaceC0016l internalInteractionSource;

    @NotNull
    private final InterfaceC53449i1<Boolean> isLastScrollBackwardState;

    @NotNull
    private final InterfaceC53449i1<Boolean> isLastScrollForwardState;
    private int layoutWithMeasurement;
    private int layoutWithoutMeasurement;
    private long maxScrollOffset;

    @NotNull
    private final InterfaceC53449i1<Unit> measurementScopeInvalidator;
    private long minScrollOffset;

    @NotNull
    private InterfaceC53449i1<C2295t> pagerLayoutInfoState;

    @NotNull
    private final C2158e0 pinnedPages;

    @NotNull
    private final InterfaceC53449i1<Unit> placementScopeInvalidator;

    @NotNull
    private final C2160f0 prefetchState;
    private boolean prefetchingEnabled;
    private long premeasureConstraints;
    private float previousPassDelta;

    /* renamed from: programmaticScrollTargetPage$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53434f1 programmaticScrollTargetPage;

    /* renamed from: remeasurement$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 remeasurement;

    @NotNull
    private final RemeasurementModifier remeasurementModifier;

    @NotNull
    private final PagerScrollPosition scrollPosition;

    @NotNull
    private final InterfaceC1928n0 scrollableState;

    /* renamed from: settledPage$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 settledPage;

    /* renamed from: settledPageState$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53434f1 settledPageState;

    /* renamed from: targetPage$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 targetPage;

    /* renamed from: upDownDifference$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 upDownDifference;
    private boolean wasPrefetchingForward;

    /* compiled from: PagerState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerState", m123675f = "PagerState.kt", m123676l = {605, 613}, m123677m = "animateScrollToPage")
    /* renamed from: androidx.compose.foundation.pager.PagerState$a */
    public static final class C2266a extends ContinuationImpl {

        /* renamed from: d */
        public Object f11374d;

        /* renamed from: e */
        public Object f11375e;

        /* renamed from: f */
        public int f11376f;

        /* renamed from: g */
        public float f11377g;

        /* renamed from: h */
        public /* synthetic */ Object f11378h;

        /* renamed from: j */
        public int f11380j;

        public C2266a(Continuation<? super C2266a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11378h = obj;
            this.f11380j |= Integer.MIN_VALUE;
            return PagerState.this.animateScrollToPage(0, 0.0f, null, this);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/h0;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.PagerState$b */
    public static final class C2267b extends Lambda implements Function2<InterfaceC1916h0, Integer, Unit> {
        public C2267b() {
            super(2);
        }

        /* renamed from: a */
        public final void m8515a(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14) {
            PagerState.this.updateTargetPage(interfaceC1916h0, i14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1916h0 interfaceC1916h0, Integer num) {
            m8515a(interfaceC1916h0, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", m123675f = "PagerState.kt", m123676l = {576}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.pager.PagerState$c */
    public static final class C2268c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11382d;

        public C2268c(Continuation<? super C2268c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return PagerState.this.new C2268c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11382d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = PagerState.this;
                this.f11382d = 1;
                if (C1914g0.m6878e(pagerState, null, this, 1, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C2268c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerState", m123675f = "PagerState.kt", m123676l = {629, 634}, m123677m = "scroll$suspendImpl")
    /* renamed from: androidx.compose.foundation.pager.PagerState$d */
    public static final class C2269d extends ContinuationImpl {

        /* renamed from: d */
        public Object f11384d;

        /* renamed from: e */
        public Object f11385e;

        /* renamed from: f */
        public Object f11386f;

        /* renamed from: g */
        public /* synthetic */ Object f11387g;

        /* renamed from: i */
        public int f11389i;

        public C2269d(Continuation<? super C2269d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11387g = obj;
            this.f11389i |= Integer.MIN_VALUE;
            return PagerState.scroll$suspendImpl(PagerState.this, null, null, this);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", m123675f = "PagerState.kt", m123676l = {498}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.pager.PagerState$e */
    public static final class C2270e extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11390d;

        /* renamed from: f */
        public final /* synthetic */ float f11392f;

        /* renamed from: g */
        public final /* synthetic */ int f11393g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2270e(float f14, int i14, Continuation<? super C2270e> continuation) {
            super(2, continuation);
            this.f11392f = f14;
            this.f11393g = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return PagerState.this.new C2270e(this.f11392f, this.f11393g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11390d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = PagerState.this;
                this.f11390d = 1;
                if (pagerState.awaitScrollDependencies(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            float f14 = this.f11392f;
            double d14 = f14;
            boolean z14 = false;
            if (-0.5d <= d14 && d14 <= 0.5d) {
                z14 = true;
            }
            if (z14) {
                PagerState.this.snapToItem$foundation_release(PagerState.this.coerceInPageRange(this.f11393g), this.f11392f, true);
                return Unit.f159932a;
            }
            throw new IllegalArgumentException(("pageOffsetFraction " + f14 + " is not within the range -0.5 to 0.5").toString());
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((C2270e) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.PagerState$f */
    public static final class C2271f extends Lambda implements Function1<Float, Float> {
        public C2271f() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Float m8517a(float f14) {
            return Float.valueOf(PagerState.this.performScroll(f14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m8517a(f14.floatValue());
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.PagerState$g */
    public static final class C2272g extends Lambda implements Function0<Integer> {
        public C2272g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(PagerState.this.isScrollInProgress() ? PagerState.this.getSettledPageState() : PagerState.this.getCurrentPage());
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.PagerState$h */
    public static final class C2273h extends Lambda implements Function0<Integer> {
        public C2273h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(PagerState.this.coerceInPageRange(!PagerState.this.isScrollInProgress() ? PagerState.this.getCurrentPage() : PagerState.this.getProgrammaticScrollTargetPage() != -1 ? PagerState.this.getProgrammaticScrollTargetPage() : Math.abs(PagerState.this.getCurrentPageOffsetFraction()) >= Math.abs(PagerState.this.getPositionThresholdFraction$foundation_release()) ? PagerState.this.getLastScrolledForward() ? PagerState.this.getFirstVisiblePage() + 1 : PagerState.this.getFirstVisiblePage() : PagerState.this.getCurrentPage()));
        }
    }

    public PagerState() {
        this(0, 0.0f, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateScrollToPage$default(PagerState pagerState, int i14, float f14, InterfaceC76910i interfaceC76910i, Continuation continuation, int i15, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i15 & 2) != 0) {
            f14 = 0.0f;
        }
        if ((i15 & 4) != 0) {
            interfaceC76910i = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
        }
        return pagerState.animateScrollToPage(i14, f14, interfaceC76910i, continuation);
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(PagerState pagerState, C2295t c2295t, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        pagerState.applyMeasureResult$foundation_release(c2295t, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitScrollDependencies(Continuation<? super Unit> continuation) throws Throwable {
        Object objWaitForFirstLayout = this.awaitLayoutModifier.waitForFirstLayout(continuation);
        return objWaitForFirstLayout == C23268a.m68194g() ? objWaitForFirstLayout : Unit.f159932a;
    }

    private final void cancelPrefetchIfVisibleItemsChanged(InterfaceC2288m info) {
        if (this.indexToPrefetch == -1 || info.mo8583j().isEmpty()) {
            return;
        }
        if (this.indexToPrefetch != (this.wasPrefetchingForward ? ((InterfaceC2280e) CollectionsKt.m123304G0(info.mo8583j())).getIndex() + info.getBeyondViewportPageCount() + 1 : (((InterfaceC2280e) CollectionsKt.m123361v0(info.mo8583j())).getIndex() - info.getBeyondViewportPageCount()) - 1)) {
            this.indexToPrefetch = -1;
            C2160f0.b bVar = this.currentPrefetchHandle;
            if (bVar != null) {
                bVar.cancel();
            }
            this.currentPrefetchHandle = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int coerceInPageRange(int i14) {
        if (getPageCount() > 0) {
            return C41123b.m123979q(i14, 0, getPageCount() - 1);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getProgrammaticScrollTargetPage() {
        return this.programmaticScrollTargetPage.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSettledPageState() {
        return this.settledPageState.getIntValue();
    }

    private final boolean isGestureActionMatchesScroll(float scrollDelta) {
        if (getLayoutInfo().getOrientation() == EnumC1906c0.Vertical) {
            if (Math.signum(scrollDelta) == Math.signum(-C21061g.m61897n(m279746getUpDownDifferenceF1C5BW0$foundation_release()))) {
                return true;
            }
        } else if (Math.signum(scrollDelta) == Math.signum(-C21061g.m61896m(m279746getUpDownDifferenceF1C5BW0$foundation_release()))) {
            return true;
        }
        return isNotGestureAction();
    }

    private final boolean isNotGestureAction() {
        return ((int) C21061g.m61896m(m279746getUpDownDifferenceF1C5BW0$foundation_release())) == 0 && ((int) C21061g.m61897n(m279746getUpDownDifferenceF1C5BW0$foundation_release())) == 0;
    }

    public static /* synthetic */ int matchScrollPositionWithKey$foundation_release$default(PagerState pagerState, C2292q c2292q, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: matchScrollPositionWithKey");
        }
        if ((i15 & 2) != 0) {
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                int iM8505b = pagerState.scrollPosition.m8505b();
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                i14 = iM8505b;
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }
        return pagerState.matchScrollPositionWithKey$foundation_release(c2292q, i14);
    }

    private final void notifyPrefetch(float delta, InterfaceC2288m info) {
        C2160f0.b bVar;
        C2160f0.b bVar2;
        C2160f0.b bVar3;
        if (this.prefetchingEnabled && !info.mo8583j().isEmpty()) {
            boolean z14 = delta > 0.0f;
            int index = z14 ? ((InterfaceC2280e) CollectionsKt.m123304G0(info.mo8583j())).getIndex() + info.getBeyondViewportPageCount() + 1 : (((InterfaceC2280e) CollectionsKt.m123361v0(info.mo8583j())).getIndex() - info.getBeyondViewportPageCount()) - 1;
            if (index < 0 || index >= getPageCount()) {
                return;
            }
            if (index != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z14 && (bVar3 = this.currentPrefetchHandle) != null) {
                    bVar3.cancel();
                }
                this.wasPrefetchingForward = z14;
                this.indexToPrefetch = index;
                this.currentPrefetchHandle = this.prefetchState.m8059e(index, this.premeasureConstraints);
            }
            if (z14) {
                if ((((InterfaceC2280e) CollectionsKt.m123304G0(info.mo8583j())).getOffset() + (info.getPageSize() + info.getPageSpacing())) - info.getViewportEndOffset() >= delta || (bVar2 = this.currentPrefetchHandle) == null) {
                    return;
                }
                bVar2.mo8011a();
                return;
            }
            if (info.getViewportStartOffset() - ((InterfaceC2280e) CollectionsKt.m123361v0(info.mo8583j())).getOffset() >= (-delta) || (bVar = this.currentPrefetchHandle) == null) {
                return;
            }
            bVar.mo8011a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float performScroll(float delta) {
        long jM8614a = C2298w.m8614a(this);
        float f14 = this.accumulator + delta;
        long jM114357f = C38171b.m114357f(f14);
        this.accumulator = f14 - jM114357f;
        if (Math.abs(delta) < 1.0E-4f) {
            return delta;
        }
        long j14 = jM8614a + jM114357f;
        long jM123981s = C41123b.m123981s(j14, this.minScrollOffset, this.maxScrollOffset);
        boolean z14 = j14 != jM123981s;
        long j15 = jM123981s - jM8614a;
        float f15 = j15;
        this.previousPassDelta = f15;
        if (Math.abs(j15) != 0) {
            this.isLastScrollForwardState.setValue(Boolean.valueOf(f15 > 0.0f));
            this.isLastScrollBackwardState.setValue(Boolean.valueOf(f15 < 0.0f));
        }
        C2295t value = this.pagerLayoutInfoState.getValue();
        int i14 = (int) j15;
        if (value.m8613t(-i14)) {
            applyMeasureResult$foundation_release(value, true);
            C2182q0.m8182d(this.placementScopeInvalidator);
            this.layoutWithoutMeasurement++;
        } else {
            this.scrollPosition.m8504a(i14);
            InterfaceC3304e1 remeasurement$foundation_release = getRemeasurement$foundation_release();
            if (remeasurement$foundation_release != null) {
                remeasurement$foundation_release.mo14042f();
            }
            this.layoutWithMeasurement++;
        }
        return (z14 ? Long.valueOf(j15) : Float.valueOf(delta)).floatValue();
    }

    public static /* synthetic */ void requestScrollToPage$default(PagerState pagerState, int i14, float f14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if ((i15 & 2) != 0) {
            f14 = 0.0f;
        }
        pagerState.requestScrollToPage(i14, f14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r8.scroll(r6, r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object scroll$suspendImpl(androidx.compose.foundation.pager.PagerState r5, androidx.compose.foundation.EnumC2657v0 r6, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.InterfaceC1916h0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.pager.PagerState.C2269d
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.pager.PagerState$d r0 = (androidx.compose.foundation.pager.PagerState.C2269d) r0
            int r1 = r0.f11389i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11389i = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$d r0 = new androidx.compose.foundation.pager.PagerState$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f11387g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f11389i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f11384d
            androidx.compose.foundation.pager.PagerState r5 = (androidx.compose.foundation.pager.PagerState) r5
            kotlin.ResultKt.m122984b(r8)
            goto L7b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.f11386f
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.f11385e
            r6 = r5
            androidx.compose.foundation.v0 r6 = (androidx.compose.foundation.EnumC2657v0) r6
            java.lang.Object r5 = r0.f11384d
            androidx.compose.foundation.pager.PagerState r5 = (androidx.compose.foundation.pager.PagerState) r5
            kotlin.ResultKt.m122984b(r8)
            goto L5c
        L4a:
            kotlin.ResultKt.m122984b(r8)
            r0.f11384d = r5
            r0.f11385e = r6
            r0.f11386f = r7
            r0.f11389i = r4
            java.lang.Object r8 = r5.awaitScrollDependencies(r0)
            if (r8 != r1) goto L5c
            goto L7a
        L5c:
            boolean r8 = r5.isScrollInProgress()
            if (r8 != 0) goto L69
            int r8 = r5.getCurrentPage()
            r5.setSettledPageState(r8)
        L69:
            androidx.compose.foundation.gestures.n0 r8 = r5.scrollableState
            r0.f11384d = r5
            r2 = 0
            r0.f11385e = r2
            r0.f11386f = r2
            r0.f11389i = r3
            java.lang.Object r6 = r8.scroll(r6, r7, r0)
            if (r6 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r6 = -1
            r5.setProgrammaticScrollTargetPage(r6)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.scroll$suspendImpl(androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.v0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object scrollToPage$default(PagerState pagerState, int i14, float f14, Continuation continuation, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i15 & 2) != 0) {
            f14 = 0.0f;
        }
        return pagerState.scrollToPage(i14, f14, continuation);
    }

    private final void setCanScrollBackward(boolean z14) {
        this.canScrollBackward.setValue(Boolean.valueOf(z14));
    }

    private final void setCanScrollForward(boolean z14) {
        this.canScrollForward.setValue(Boolean.valueOf(z14));
    }

    private final void setProgrammaticScrollTargetPage(int i14) {
        this.programmaticScrollTargetPage.setIntValue(i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRemeasurement(InterfaceC3304e1 interfaceC3304e1) {
        this.remeasurement.setValue(interfaceC3304e1);
    }

    private final void setSettledPageState(int i14) {
        this.settledPageState.setIntValue(i14);
    }

    private final void tryRunPrefetch(C2295t result) {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            if (Math.abs(this.previousPassDelta) > 0.5f && this.prefetchingEnabled && isGestureActionMatchesScroll(this.previousPassDelta)) {
                notifyPrefetch(this.previousPassDelta, result);
            }
            Unit unit = Unit.f159932a;
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    public static /* synthetic */ void updateCurrentPage$default(PagerState pagerState, InterfaceC1916h0 interfaceC1916h0, int i14, float f14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCurrentPage");
        }
        if ((i15 & 2) != 0) {
            f14 = 0.0f;
        }
        pagerState.updateCurrentPage(interfaceC1916h0, i14, f14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (androidx.compose.foundation.pager.C2275a0.m8525d(r1, r10, r3, r4, r5, r6) == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateScrollToPage(int r10, float r11, @org.jetbrains.annotations.NotNull kotlin.InterfaceC76910i<java.lang.Float> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.pager.PagerState.C2266a
            if (r0 == 0) goto L14
            r0 = r13
            androidx.compose.foundation.pager.PagerState$a r0 = (androidx.compose.foundation.pager.PagerState.C2266a) r0
            int r1 = r0.f11380j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f11380j = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.foundation.pager.PagerState$a r0 = new androidx.compose.foundation.pager.PagerState$a
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.f11378h
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f11380j
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L49
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.m122984b(r13)
            goto La3
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            float r11 = r6.f11377g
            int r10 = r6.f11376f
            java.lang.Object r9 = r6.f11375e
            r12 = r9
            v.i r12 = (kotlin.InterfaceC76910i) r12
            java.lang.Object r9 = r6.f11374d
            androidx.compose.foundation.pager.PagerState r9 = (androidx.compose.foundation.pager.PagerState) r9
            kotlin.ResultKt.m122984b(r13)
        L47:
            r4 = r12
            goto L75
        L49:
            kotlin.ResultKt.m122984b(r13)
            int r13 = r9.getCurrentPage()
            if (r10 != r13) goto L5b
            float r13 = r9.getCurrentPageOffsetFraction()
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 != 0) goto L5b
            goto L61
        L5b:
            int r13 = r9.getPageCount()
            if (r13 != 0) goto L64
        L61:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        L64:
            r6.f11374d = r9
            r6.f11375e = r12
            r6.f11376f = r10
            r6.f11377g = r11
            r6.f11380j = r3
            java.lang.Object r13 = r9.awaitScrollDependencies(r6)
            if (r13 != r0) goto L47
            goto La2
        L75:
            double r12 = (double) r11
            r7 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r1 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r1 > 0) goto La6
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r12 > 0) goto La6
            int r10 = r9.coerceInPageRange(r10)
            int r12 = r9.getPageSizeWithSpacing$foundation_release()
            float r12 = (float) r12
            float r3 = r11 * r12
            androidx.compose.foundation.lazy.layout.g r1 = r9.animatedScrollScope
            androidx.compose.foundation.pager.PagerState$b r5 = new androidx.compose.foundation.pager.PagerState$b
            r5.<init>()
            r9 = 0
            r6.f11374d = r9
            r6.f11375e = r9
            r6.f11380j = r2
            r2 = r10
            java.lang.Object r9 = androidx.compose.foundation.pager.C2275a0.m8522a(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto La3
        La2:
            return r0
        La3:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        La6:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "pageOffsetFraction "
            r9.append(r10)
            r9.append(r11)
            java.lang.String r10 = " is not within the range -0.5 to 0.5"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.PagerState.animateScrollToPage(int, float, v.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void applyMeasureResult$foundation_release(@NotNull C2295t result, boolean visibleItemsStayedTheSame) {
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m8513j(result.getCurrentPageOffsetFraction());
        } else {
            this.scrollPosition.m8514k(result);
            cancelPrefetchIfVisibleItemsChanged(result);
        }
        this.pagerLayoutInfoState.setValue(result);
        setCanScrollForward(result.getCanScrollForward());
        setCanScrollBackward(result.m8606m());
        C2279d firstVisiblePage = result.getFirstVisiblePage();
        if (firstVisiblePage != null) {
            this.firstVisiblePage = firstVisiblePage.getIndex();
        }
        this.firstVisiblePageOffset = result.getFirstVisiblePageScrollOffset();
        tryRunPrefetch(result);
        this.maxScrollOffset = C2275a0.m8528g(result, getPageCount());
        this.minScrollOffset = C2275a0.m8529h(result, getPageCount());
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    @NotNull
    /* renamed from: getAwaitLayoutModifier$foundation_release, reason: from getter */
    public final AwaitFirstLayoutModifier getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    @NotNull
    /* renamed from: getBeyondBoundsInfo$foundation_release, reason: from getter */
    public final C2165i getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    public final int getCurrentPage() {
        return this.scrollPosition.m8505b();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.scrollPosition.m8506c();
    }

    @NotNull
    /* renamed from: getDensity$foundation_release, reason: from getter */
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    /* renamed from: getFirstVisiblePage$foundation_release, reason: from getter */
    public final int getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* renamed from: getFirstVisiblePageOffset$foundation_release, reason: from getter */
    public final int getFirstVisiblePageOffset() {
        return this.firstVisiblePageOffset;
    }

    @NotNull
    public final InterfaceC0014j getInteractionSource() {
        return this.internalInteractionSource;
    }

    @NotNull
    /* renamed from: getInternalInteractionSource$foundation_release, reason: from getter */
    public final InterfaceC0016l getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    public boolean getLastScrolledBackward() {
        return this.isLastScrollBackwardState.getValue().booleanValue();
    }

    public boolean getLastScrolledForward() {
        return this.isLastScrollForwardState.getValue().booleanValue();
    }

    @NotNull
    public final InterfaceC2288m getLayoutInfo() {
        return this.pagerLayoutInfoState.getValue();
    }

    /* renamed from: getLayoutWithMeasurement$foundation_release, reason: from getter */
    public final int getLayoutWithMeasurement() {
        return this.layoutWithMeasurement;
    }

    @NotNull
    /* renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final InterfaceC53449i1<Unit> m279743getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
        return this.measurementScopeInvalidator;
    }

    @NotNull
    public final IntRange getNearestRange$foundation_release() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    public final int getNumMeasurePasses$foundation_release() {
        return this.layoutWithMeasurement + this.layoutWithoutMeasurement;
    }

    public final float getOffsetDistanceInPages(int page) {
        if (page >= 0 && page <= getPageCount()) {
            return (page - getCurrentPage()) - getCurrentPageOffsetFraction();
        }
        throw new IllegalArgumentException(("page " + page + " is not within the range 0 to " + getPageCount()).toString());
    }

    public abstract int getPageCount();

    public final int getPageSize$foundation_release() {
        return this.pagerLayoutInfoState.getValue().getPageSize();
    }

    public final int getPageSizeWithSpacing$foundation_release() {
        return getPageSize$foundation_release() + getPageSpacing$foundation_release();
    }

    public final int getPageSpacing$foundation_release() {
        return this.pagerLayoutInfoState.getValue().getPageSpacing();
    }

    @NotNull
    /* renamed from: getPinnedPages$foundation_release, reason: from getter */
    public final C2158e0 getPinnedPages() {
        return this.pinnedPages;
    }

    @NotNull
    /* renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release, reason: not valid java name */
    public final InterfaceC53449i1<Unit> m279744getPlacementScopeInvalidatorzYiylxw$foundation_release() {
        return this.placementScopeInvalidator;
    }

    public final float getPositionThresholdFraction$foundation_release() {
        return Math.min(this.density.mo6765w1(C2275a0.m8530i()), getPageSize$foundation_release() / 2.0f) / getPageSize$foundation_release();
    }

    @NotNull
    /* renamed from: getPrefetchState$foundation_release, reason: from getter */
    public final C2160f0 getPrefetchState() {
        return this.prefetchState;
    }

    /* renamed from: getPrefetchingEnabled$foundation_release, reason: from getter */
    public final boolean getPrefetchingEnabled() {
        return this.prefetchingEnabled;
    }

    /* renamed from: getPremeasureConstraints-msEJaDk$foundation_release, reason: not valid java name and from getter */
    public final long getPremeasureConstraints() {
        return this.premeasureConstraints;
    }

    public final InterfaceC3304e1 getRemeasurement$foundation_release() {
        return (InterfaceC3304e1) this.remeasurement.getValue();
    }

    @NotNull
    /* renamed from: getRemeasurementModifier$foundation_release, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    public final int getSettledPage() {
        return ((Number) this.settledPage.getValue()).intValue();
    }

    public final int getTargetPage() {
        return ((Number) this.targetPage.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getUpDownDifference-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m279746getUpDownDifferenceF1C5BW0$foundation_release() {
        return ((C21061g) this.upDownDifference.getValue()).getPackedValue();
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final int matchScrollPositionWithKey$foundation_release(@NotNull C2292q itemProvider, int currentPage) {
        return this.scrollPosition.m8508e(itemProvider, currentPage);
    }

    public final void requestScrollToPage(int page, float pageOffsetFraction) {
        if (isScrollInProgress()) {
            C84086k.m264625d(this.pagerLayoutInfoState.getValue().getCoroutineScope(), null, null, new C2268c(null), 3, null);
        }
        snapToItem$foundation_release(page, pageOffsetFraction, false);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public Object scroll(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return scroll$suspendImpl(this, enumC2657v0, function2, continuation);
    }

    public final Object scrollToPage(int i14, float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM6972a = InterfaceC1928n0.m6972a(this, null, new C2270e(f14, i14, null), continuation, 1, null);
        return objM6972a == C23268a.m68194g() ? objM6972a : Unit.f159932a;
    }

    public final void setDensity$foundation_release(@NotNull InterfaceC42755d interfaceC42755d) {
        this.density = interfaceC42755d;
    }

    public final void setPrefetchingEnabled$foundation_release(boolean z14) {
        this.prefetchingEnabled = z14;
    }

    /* renamed from: setPremeasureConstraints-BRTryo0$foundation_release, reason: not valid java name */
    public final void m279747setPremeasureConstraintsBRTryo0$foundation_release(long j14) {
        this.premeasureConstraints = j14;
    }

    /* renamed from: setUpDownDifference-k-4lQ0M$foundation_release, reason: not valid java name */
    public final void m279748setUpDownDifferencek4lQ0M$foundation_release(long j14) {
        this.upDownDifference.setValue(C21061g.m61887d(j14));
    }

    public final void snapToItem$foundation_release(int page, float offsetFraction, boolean forceRemeasure) {
        this.scrollPosition.m8509f(page, offsetFraction);
        if (!forceRemeasure) {
            C2182q0.m8182d(this.measurementScopeInvalidator);
            return;
        }
        InterfaceC3304e1 remeasurement$foundation_release = getRemeasurement$foundation_release();
        if (remeasurement$foundation_release != null) {
            remeasurement$foundation_release.mo14042f();
        }
    }

    public final void updateCurrentPage(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14, float f14) {
        snapToItem$foundation_release(i14, f14, true);
    }

    public final void updateTargetPage(@NotNull InterfaceC1916h0 interfaceC1916h0, int i14) {
        setProgrammaticScrollTargetPage(coerceInPageRange(i14));
    }

    public PagerState(int i14, float f14, InterfaceC2192v0 interfaceC2192v0) {
        double d14 = f14;
        if (-0.5d > d14 || d14 > 0.5d) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f14 + " is not within the range -0.5 to 0.5").toString());
        }
        this.upDownDifference = C53513x2.m167685f(C21061g.m61887d(C21061g.INSTANCE.m61908c()), null, 2, null);
        this.animatedScrollScope = C2291p.m8587a(this);
        PagerScrollPosition pagerScrollPosition = new PagerScrollPosition(i14, f14, this);
        this.scrollPosition = pagerScrollPosition;
        this.firstVisiblePage = i14;
        this.maxScrollOffset = Long.MAX_VALUE;
        this.scrollableState = C1930o0.m6976a(new C2271f());
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = C53493s2.m167623j(C2275a0.m8531j(), C53493s2.m167625l());
        this.density = C2275a0.f11401c;
        this.internalInteractionSource = C0015k.m16a();
        this.programmaticScrollTargetPage = C53473n2.m167575a(-1);
        this.settledPageState = C53473n2.m167575a(i14);
        this.settledPage = C53493s2.m167618e(C53493s2.m167633t(), new C2272g());
        this.targetPage = C53493s2.m167618e(C53493s2.m167633t(), new C2273h());
        this.prefetchState = new C2160f0(interfaceC2192v0, null, 2, null);
        this.beyondBoundsInfo = new C2165i();
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.remeasurement = C53513x2.m167685f(null, null, 2, null);
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.pager.PagerState$remeasurementModifier$1
            @Override // androidx.compose.p019ui.layout.RemeasurementModifier
            public void onRemeasurementAvailable(@NotNull InterfaceC3304e1 remeasurement) {
                this.this$0.setRemeasurement(remeasurement);
            }

            @Override // androidx.compose.p019ui.layout.RemeasurementModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
            @NotNull
            public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
                return super.then(modifier);
            }
        };
        this.premeasureConstraints = C42754c.m134740b(0, 0, 0, 0, 15, null);
        this.pinnedPages = new C2158e0();
        pagerScrollPosition.getNearestRangeState();
        this.placementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        this.measurementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C53513x2.m167685f(bool, null, 2, null);
        this.canScrollBackward = C53513x2.m167685f(bool, null, 2, null);
        this.isLastScrollForwardState = C53513x2.m167685f(bool, null, 2, null);
        this.isLastScrollBackwardState = C53513x2.m167685f(bool, null, 2, null);
    }

    public /* synthetic */ PagerState(int i14, float f14, InterfaceC2192v0 interfaceC2192v0, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? 0.0f : f14, (i15 & 4) != 0 ? null : interfaceC2192v0);
    }

    public /* synthetic */ PagerState(int i14, float f14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? 0.0f : f14);
    }

    public PagerState(int i14, float f14) {
        this(i14, f14, null);
    }
}

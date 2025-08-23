package androidx.compose.foundation.text.selection;

import android.view.KeyEvent;
import androidx.collection.AbstractC1781u;
import androidx.collection.C1754g0;
import androidx.collection.C1756h0;
import androidx.collection.C1779t;
import androidx.collection.C1783v;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.foundation.text.input.internal.C2476m3;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.EnumC3536u2;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.platform.InterfaceC3528s2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu3.C20691b;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p367k1.C38596b;
import p367k1.InterfaceC38595a;
import p396l2.C42769r;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import p724x1.C81400d;

/* compiled from: SelectionManager.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b \b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0012\u001a\u00020\u0006*\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u0014*\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$J*\u0010'\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020&2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0019H\u0000¢\u0006\u0004\b3\u00104J5\u0010:\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\n\u0012\b\u0012\u0004\u0012\u00020*09082\u0006\u00106\u001a\u0002052\b\u00107\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001fH\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0000¢\u0006\u0004\b>\u0010\bJ\u000f\u0010?\u001a\u00020\u001fH\u0000¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020\u001fH\u0000¢\u0006\u0004\b@\u0010=J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0000¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0006H\u0000¢\u0006\u0004\bD\u0010\bJ\r\u0010E\u001a\u00020\u0006¢\u0006\u0004\bE\u0010\bJ\u0015\u0010G\u001a\u00020F2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bG\u0010HJ4\u0010K\u001a\u00020\u001f2\b\u0010I\u001a\u0004\u0018\u00010\u00102\u0006\u0010J\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0000ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ2\u0010M\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0000ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u001fH\u0001¢\u0006\u0004\bO\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001f0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TRF\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020\u00060\u000f2\u0014\u0010X\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020\u00060\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010g\u001a\u0004\u0018\u00010`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010w\u001a\u0004\u0018\u00010p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u007f\u001a\u00020x8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R1\u0010\u0085\u0001\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u00020\u001f8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0081\u0001\u0010T\u001a\u0005\b\u0082\u0001\u0010=\"\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010J\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R5\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u00104\"\u0006\b\u008c\u0001\u0010\u008d\u0001R8\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020\u00108@@BX\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0017\n\u0005\b\u008f\u0001\u0010T\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R8\u0010\u0098\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020\u00108@@BX\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0017\n\u0005\b\u0095\u0001\u0010T\u001a\u0006\b\u0096\u0001\u0010\u0091\u0001\"\u0006\b\u0097\u0001\u0010\u0093\u0001R;\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0004\b\u001c\u0010T\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R;\u0010 \u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0004\bD\u0010T\u001a\u0006\b\u009e\u0001\u0010\u009a\u0001\"\u0006\b\u009f\u0001\u0010\u009c\u0001R7\u0010¦\u0001\u001a\u0005\u0018\u00010¡\u00012\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010¡\u00018F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0004\b\u0012\u0010T\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R;\u0010©\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0016\n\u0004\b1\u0010T\u001a\u0006\b§\u0001\u0010\u009a\u0001\"\u0006\b¨\u0001\u0010\u009c\u0001R2\u0010°\u0001\u001a\u0004\u0018\u00010&8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b\u008b\u0001\u0010ª\u0001\u0012\u0005\b¯\u0001\u0010\b\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R/\u0010³\u0001\u001a\u00020\u001f2\u0007\u0010\u0088\u0001\u001a\u00020\u001f8\u0000@@X\u0080\u000e¢\u0006\u0015\n\u0004\b\f\u0010e\u001a\u0005\b±\u0001\u0010=\"\u0006\b²\u0001\u0010\u0084\u0001R\u0016\u0010µ\u0001\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010=R.\u0010º\u0001\u001a\u0004\u0018\u00010*2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010*8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010½\u0001\u001a\u00020\u001f2\u0007\u0010\u0088\u0001\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b»\u0001\u0010=\"\u0006\b¼\u0001\u0010\u0084\u0001R\u0014\u0010À\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Á\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/h0;", "", "Landroidx/compose/foundation/text/selection/m0;", "selectionRegistrar", "<init>", "(Landroidx/compose/foundation/text/selection/m0;)V", "", "k0", "()V", "j0", "n0", "Ld1/i;", "s", "()Ld1/i;", "Lm1/e0;", "Lkotlin/Function1;", "Ld1/g;", "onTap", "p", "(Lm1/e0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "block", "M", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "offset", "n", "(Landroidx/compose/ui/layout/w;J)J", "position", "", "isStartHandle", "Landroidx/compose/foundation/text/selection/w;", "adjustment", "i0", "(JZLandroidx/compose/foundation/text/selection/w;)V", "previousHandlePosition", "Landroidx/compose/foundation/text/selection/d0;", "E", "(JJZ)Landroidx/compose/foundation/text/selection/d0;", "selectionLayout", "Landroidx/compose/foundation/text/selection/q;", "newSelection", "R", "(Landroidx/compose/foundation/text/selection/d0;Landroidx/compose/foundation/text/selection/q;)V", "Landroidx/compose/foundation/text/selection/q$a;", "anchor", "Landroidx/compose/foundation/text/selection/o;", "q", "(Landroidx/compose/foundation/text/selection/q$a;)Landroidx/compose/foundation/text/selection/o;", "O", "()Landroidx/compose/ui/layout/w;", "", "selectableId", "previousSelection", "Lkotlin/Pair;", "Landroidx/collection/u;", "Q", "(JLandroidx/compose/foundation/text/selection/q;)Lkotlin/Pair;", "I", "()Z", "P", "L", "K", "Lx1/d;", "C", "()Lx1/d;", "o", "N", "Landroidx/compose/foundation/text/i0;", "H", "(Z)Landroidx/compose/foundation/text/i0;", "newPosition", "previousPosition", "m0", "(Ld1/g;JZLandroidx/compose/foundation/text/selection/w;)Z", "l0", "(JJZLandroidx/compose/foundation/text/selection/w;)Z", "h0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/selection/m0;", "Ln0/i1;", "b", "Ln0/i1;", "_selection", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "_isInTouchMode", "newOnSelectionChange", "d", "Lkotlin/jvm/functions/Function1;", "B", "()Lkotlin/jvm/functions/Function1;", "c0", "(Lkotlin/jvm/functions/Function1;)V", "onSelectionChange", "Lk1/a;", "e", "Lk1/a;", "getHapticFeedBack", "()Lk1/a;", "Z", "(Lk1/a;)V", "hapticFeedBack", "Landroidx/compose/ui/platform/a1;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/platform/a1;", "getClipboardManager", "()Landroidx/compose/ui/platform/a1;", "S", "(Landroidx/compose/ui/platform/a1;)V", "clipboardManager", "Landroidx/compose/ui/platform/s2;", "g", "Landroidx/compose/ui/platform/s2;", "getTextToolbar", "()Landroidx/compose/ui/platform/s2;", "g0", "(Landroidx/compose/ui/platform/s2;)V", "textToolbar", "Landroidx/compose/ui/focus/y;", "h", "Landroidx/compose/ui/focus/y;", "y", "()Landroidx/compose/ui/focus/y;", "setFocusRequester", "(Landroidx/compose/ui/focus/y;)V", "focusRequester", "<set-?>", "i", "z", "a0", "(Z)V", "hasFocus", "j", "Ld1/g;", "value", "k", "Landroidx/compose/ui/layout/w;", "r", "T", "(Landroidx/compose/ui/layout/w;)V", "containerLayoutCoordinates", "l", "u", "()J", "V", "(J)V", "dragBeginPosition", "m", Defaults.ABLY_VERSION_PARAM, "W", "dragTotalDistance", "G", "()Ld1/g;", "f0", "(Ld1/g;)V", "startHandlePosition", "x", "Y", "endHandlePosition", "Landroidx/compose/foundation/text/k;", "w", "()Landroidx/compose/foundation/text/k;", "X", "(Landroidx/compose/foundation/text/k;)V", "draggingHandle", "t", "U", "currentDragPosition", "Landroidx/compose/foundation/text/selection/d0;", "getPreviousSelectionLayout$foundation_release", "()Landroidx/compose/foundation/text/selection/d0;", "setPreviousSelectionLayout$foundation_release", "(Landroidx/compose/foundation/text/selection/d0;)V", "getPreviousSelectionLayout$foundation_release$annotations", "previousSelectionLayout", "getShowToolbar$foundation_release", "e0", "showToolbar", "F", "shouldShowMagnifier", "D", "()Landroidx/compose/foundation/text/selection/q;", "d0", "(Landroidx/compose/foundation/text/selection/q;)V", "selection", "J", "b0", "isInTouchMode", "A", "()Landroidx/compose/ui/Modifier;", "modifier", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.h0 */
/* loaded from: classes.dex */
public final class C2607h0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2617m0 selectionRegistrar;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC38595a hapticFeedBack;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC3438a1 clipboardManager;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC3528s2 textToolbar;

    /* renamed from: j, reason: from kotlin metadata */
    public C21061g previousPosition;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC3348w containerLayoutCoordinates;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 dragBeginPosition;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 dragTotalDistance;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 startHandlePosition;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 endHandlePosition;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 draggingHandle;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentDragPosition;

    /* renamed from: r, reason: from kotlin metadata */
    public InterfaceC2599d0 previousSelectionLayout;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean showToolbar;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Selection> _selection = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> _isInTouchMode = C53513x2.m167685f(Boolean.TRUE, null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Selection, Unit> onSelectionChange = new q();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public C3143y focusRequester = new C3143y();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 hasFocus = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "selectableId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$a */
    public static final class a extends Lambda implements Function1<Long, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m10111a(long j14) {
            if (C2607h0.this.selectionRegistrar.mo10162f().m6245a(j14)) {
                C2607h0.this.m10094k0();
                C2607h0.this.m10098n0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m10111a(l14.longValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"", "isInTouchMode", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Ld1/g;", "rawPosition", "Landroidx/compose/foundation/text/selection/w;", "selectionMode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/ui/layout/w;JLandroidx/compose/foundation/text/selection/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$b */
    public static final class b extends Lambda implements Function4<Boolean, InterfaceC3348w, C21061g, InterfaceC2636w, Unit> {
        public b() {
            super(4);
        }

        /* renamed from: a */
        public final void m10112a(boolean z14, @NotNull InterfaceC3348w interfaceC3348w, long j14, @NotNull InterfaceC2636w interfaceC2636w) {
            long jMo14052b = interfaceC3348w.mo14052b();
            C21063i c21063i = new C21063i(0.0f, 0.0f, C42769r.m134846g(jMo14052b), C42769r.m134845f(jMo14052b));
            if (!C2609i0.m10130d(c21063i, j14)) {
                j14 = C2476m3.m9553a(j14, c21063i);
            }
            long jM10097n = C2607h0.this.m10097n(interfaceC3348w, j14);
            if (C21062h.m61911c(jM10097n)) {
                C2607h0.this.m10085b0(z14);
                C2607h0.this.m10092i0(jM10097n, false, interfaceC2636w);
                C2607h0.this.getFocusRequester().m13095g();
                C2607h0.this.m10088e0(false);
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3348w interfaceC3348w, C21061g c21061g, InterfaceC2636w interfaceC2636w) {
            m10112a(bool.booleanValue(), interfaceC3348w, c21061g.getPackedValue(), interfaceC2636w);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "isInTouchMode", "", "selectableId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZJ)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$c */
    public static final class c extends Lambda implements Function2<Boolean, Long, Unit> {
        public c() {
            super(2);
        }

        /* renamed from: a */
        public final void m10113a(boolean z14, long j14) {
            C2607h0 c2607h0 = C2607h0.this;
            Pair<Selection, AbstractC1781u<Selection>> pairM10074Q = c2607h0.m10074Q(j14, c2607h0.m10061D());
            Selection selectionM122967a = pairM10074Q.m122967a();
            AbstractC1781u<Selection> abstractC1781uM122968b = pairM10074Q.m122968b();
            if (!Intrinsics.m123810e(selectionM122967a, C2607h0.this.m10061D())) {
                C2607h0.this.selectionRegistrar.m10199v(abstractC1781uM122968b);
                C2607h0.this.m10059B().invoke(selectionM122967a);
            }
            C2607h0.this.m10085b0(z14);
            C2607h0.this.getFocusRequester().m13095g();
            C2607h0.this.m10088e0(false);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Long l14) {
            m10113a(bool.booleanValue(), l14.longValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\n¢\u0006\u0004\b\n\u0010\u000b"}, m122960d2 = {"", "isInTouchMode", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Ld1/g;", "newPosition", "previousPosition", "isStartHandle", "Landroidx/compose/foundation/text/selection/w;", "selectionMode", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/ui/layout/w;JJZLandroidx/compose/foundation/text/selection/w;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$d */
    public static final class d extends Lambda implements Function6<Boolean, InterfaceC3348w, C21061g, C21061g, Boolean, InterfaceC2636w, Boolean> {
        public d() {
            super(6);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m10114a(boolean z14, @NotNull InterfaceC3348w interfaceC3348w, long j14, long j15, boolean z15, @NotNull InterfaceC2636w interfaceC2636w) {
            long jM10097n = C2607h0.this.m10097n(interfaceC3348w, j14);
            long jM10097n2 = C2607h0.this.m10097n(interfaceC3348w, j15);
            C2607h0.this.m10085b0(z14);
            return Boolean.valueOf(C2607h0.this.m10096m0(C21061g.m61887d(jM10097n), jM10097n2, z15, interfaceC2636w));
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Boolean mo10115p(Boolean bool, InterfaceC3348w interfaceC3348w, C21061g c21061g, C21061g c21061g2, Boolean bool2, InterfaceC2636w interfaceC2636w) {
            return m10114a(bool.booleanValue(), interfaceC3348w, c21061g.getPackedValue(), c21061g2.getPackedValue(), bool2.booleanValue(), interfaceC2636w);
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.h0$e */
    public static final class e extends Lambda implements Function0<Unit> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2607h0.this.m10088e0(true);
            C2607h0.this.m10081X(null);
            C2607h0.this.m10078U(null);
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "selectableKey", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$f */
    public static final class f extends Lambda implements Function1<Long, Unit> {
        public f() {
            super(1);
        }

        /* renamed from: a */
        public final void m10116a(long j14) {
            if (C2607h0.this.selectionRegistrar.mo10162f().m6245a(j14)) {
                C2607h0.this.m10071N();
                C2607h0.this.m10087d0(null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m10116a(l14.longValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "selectableId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$g */
    public static final class g extends Lambda implements Function1<Long, Unit> {
        public g() {
            super(1);
        }

        /* renamed from: a */
        public final void m10117a(long j14) {
            Selection.AnchorInfo end;
            Selection.AnchorInfo start;
            Selection selectionM10061D = C2607h0.this.m10061D();
            if (selectionM10061D != null && (start = selectionM10061D.getStart()) != null && j14 == start.getSelectableId()) {
                C2607h0.this.m10089f0(null);
            }
            Selection selectionM10061D2 = C2607h0.this.m10061D();
            if (selectionM10061D2 != null && (end = selectionM10061D2.getEnd()) != null && j14 == end.getSelectableId()) {
                C2607h0.this.m10082Y(null);
            }
            if (C2607h0.this.selectionRegistrar.mo10162f().m6245a(j14)) {
                C2607h0.this.m10098n0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m10117a(l14.longValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionManager$detectNonConsumingTap$2", m123675f = "SelectionManager.kt", m123676l = {739}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.h0$h */
    public static final class h extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13415d;

        /* renamed from: e */
        public /* synthetic */ Object f13416e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C21061g, Unit> f13417f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super C21061g, Unit> function1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f13417f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.f13417f, continuation);
            hVar.f13416e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13415d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f13416e;
                this.f13415d = 1;
                obj = C1934q0.m7071l(interfaceC45848c, null, this, 1, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            PointerInputChange pointerInputChange = (PointerInputChange) obj;
            if (pointerInputChange != null) {
                this.f13417f.invoke(C21061g.m61887d(pointerInputChange.getPosition()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.h0$i */
    public static final class i<T> implements Comparator {

        /* renamed from: d */
        public final /* synthetic */ C1754g0 f13418d;

        public i(C1754g0 c1754g0) {
            this.f13418d = c1754g0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(this.f13418d.m6233b(((Number) t14).longValue())), Integer.valueOf(this.f13418d.m6233b(((Number) t15).longValue())));
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"androidx/compose/foundation/text/selection/h0$j", "Landroidx/compose/foundation/text/i0;", "Ld1/g;", "point", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "startPoint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "delta", "b", "d", "()V", "onStop", "onCancel", "e", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.h0$j */
    public static final class j implements InterfaceC2395i0 {

        /* renamed from: a */
        public final /* synthetic */ boolean f13419a;

        /* renamed from: b */
        public final /* synthetic */ C2607h0 f13420b;

        public j(boolean z14, C2607h0 c2607h0) {
            this.f13419a = z14;
            this.f13420b = c2607h0;
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: a */
        public void mo9034a(long point) {
            InterfaceC3348w interfaceC3348wMo10177r;
            C21061g c21061gM10064G = this.f13419a ? this.f13420b.m10064G() : this.f13420b.m10108x();
            if (c21061gM10064G != null) {
                c21061gM10064G.getPackedValue();
                Selection selectionM10061D = this.f13420b.m10061D();
                if (selectionM10061D == null) {
                    return;
                }
                InterfaceC2620o interfaceC2620oM10101q = this.f13420b.m10101q(this.f13419a ? selectionM10061D.getStart() : selectionM10061D.getEnd());
                if (interfaceC2620oM10101q == null || (interfaceC3348wMo10177r = interfaceC2620oM10101q.mo10177r()) == null) {
                    return;
                }
                long jMo10170f = interfaceC2620oM10101q.mo10170f(selectionM10061D, this.f13419a);
                if (C21062h.m61912d(jMo10170f)) {
                    return;
                }
                long jM9981a = C2597c0.m9981a(jMo10170f);
                C2607h0 c2607h0 = this.f13420b;
                c2607h0.m10078U(C21061g.m61887d(c2607h0.m10072O().mo14058s0(interfaceC3348wMo10177r, jM9981a)));
                this.f13420b.m10081X(this.f13419a ? EnumC2569k.SelectionStart : EnumC2569k.SelectionEnd);
                this.f13420b.m10088e0(false);
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: b */
        public void mo9035b(long delta) {
            if (this.f13420b.m10107w() == null) {
                return;
            }
            C2607h0 c2607h0 = this.f13420b;
            c2607h0.m10080W(C21061g.m61901r(c2607h0.m10106v(), delta));
            long jM61901r = C21061g.m61901r(this.f13420b.m10105u(), this.f13420b.m10106v());
            if (this.f13420b.m10096m0(C21061g.m61887d(jM61901r), this.f13420b.m10105u(), this.f13419a, InterfaceC2636w.INSTANCE.m10342l())) {
                this.f13420b.m10079V(jM61901r);
                this.f13420b.m10080W(C21061g.INSTANCE.m61908c());
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: c */
        public void mo9036c(long startPoint) {
            if (this.f13420b.m10107w() == null) {
                return;
            }
            Selection selectionM10061D = this.f13420b.m10061D();
            Intrinsics.m123812g(selectionM10061D);
            InterfaceC2620o interfaceC2620oM6247c = this.f13420b.selectionRegistrar.m10190m().m6247c((this.f13419a ? selectionM10061D.getStart() : selectionM10061D.getEnd()).getSelectableId());
            if (interfaceC2620oM6247c == null) {
                throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
            }
            InterfaceC2620o interfaceC2620o = interfaceC2620oM6247c;
            InterfaceC3348w interfaceC3348wMo10177r = interfaceC2620o.mo10177r();
            if (interfaceC3348wMo10177r == null) {
                throw new IllegalStateException("Current selectable should have layout coordinates.");
            }
            long jMo10170f = interfaceC2620o.mo10170f(selectionM10061D, this.f13419a);
            if (C21062h.m61912d(jMo10170f)) {
                return;
            }
            long jM9981a = C2597c0.m9981a(jMo10170f);
            C2607h0 c2607h0 = this.f13420b;
            c2607h0.m10079V(c2607h0.m10072O().mo14058s0(interfaceC3348wMo10177r, jM9981a));
            this.f13420b.m10080W(C21061g.INSTANCE.m61908c());
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: d */
        public void mo9037d() {
            m10118e();
        }

        /* renamed from: e */
        public final void m10118e() {
            this.f13420b.m10088e0(true);
            this.f13420b.m10081X(null);
            this.f13420b.m10078U(null);
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onCancel() {
            m10118e();
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onStop() {
            m10118e();
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.h0$k */
    public static final class k extends Lambda implements Function0<Unit> {
        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2607h0.this.m10071N();
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$l */
    public static final class l extends Lambda implements Function1<InterfaceC3348w, Unit> {
        public l() {
            super(1);
        }

        /* renamed from: a */
        public final void m10119a(@NotNull InterfaceC3348w interfaceC3348w) {
            C2607h0.this.m10077T(interfaceC3348w);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m10119a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "focusState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$m */
    public static final class m extends Lambda implements Function1<InterfaceC3114f0, Unit> {
        public m() {
            super(1);
        }

        /* renamed from: a */
        public final void m10120a(@NotNull InterfaceC3114f0 interfaceC3114f0) {
            if (!interfaceC3114f0.mo12972a() && C2607h0.this.m10110z()) {
                C2607h0.this.m10071N();
            }
            C2607h0.this.m10084a0(interfaceC3114f0.mo12972a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m10120a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$n */
    public static final class n extends Lambda implements Function1<Boolean, Unit> {
        public n() {
            super(1);
        }

        /* renamed from: a */
        public final void m10121a(boolean z14) {
            C2607h0.this.m10085b0(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m10121a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$o */
    public static final class o extends Lambda implements Function1<C3253c, Boolean> {
        public o() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m10122a(@NotNull KeyEvent keyEvent) {
            boolean z14;
            if (C2611j0.m10137b(keyEvent)) {
                C2607h0.this.m10099o();
                z14 = true;
            } else {
                z14 = false;
            }
            return Boolean.valueOf(z14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
            return m10122a(c3253c.getNativeKeyEvent());
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1", m123675f = "SelectionManager.kt", m123676l = {746}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.h0$p */
    public static final class p extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f13426d;

        /* renamed from: e */
        public /* synthetic */ Object f13427e;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f13429g;

        /* compiled from: SelectionManager.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.h0$p$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f13430d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(1);
                this.f13430d = function0;
            }

            /* renamed from: a */
            public final void m10123a(long j14) {
                this.f13430d.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m10123a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function0<Unit> function0, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f13429g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            p pVar = C2607h0.this.new p(this.f13429g, continuation);
            pVar.f13427e = obj;
            return pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f13426d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f13427e;
                C2607h0 c2607h0 = C2607h0.this;
                a aVar = new a(this.f13429g);
                this.f13426d = 1;
                if (c2607h0.m10100p(interfaceC45853e0, aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/q;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$q */
    public static final class q extends Lambda implements Function1<Selection, Unit> {
        public q() {
            super(1);
        }

        /* renamed from: a */
        public final void m10124a(Selection selection) {
            C2607h0.this.m10087d0(selection);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Selection selection) {
            m10124a(selection);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q;", "newSelection", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/q;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.h0$r */
    public static final class r extends Lambda implements Function1<Selection, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<Selection, Unit> f13433e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(Function1<? super Selection, Unit> function1) {
            super(1);
            this.f13433e = function1;
        }

        /* renamed from: a */
        public final void m10125a(Selection selection) {
            C2607h0.this.m10087d0(selection);
            this.f13433e.invoke(selection);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Selection selection) {
            m10125a(selection);
            return Unit.f159932a;
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.h0$s */
    public /* synthetic */ class s extends FunctionReferenceImpl implements Function0<Unit> {
        public s(Object obj) {
            super(0, obj, C2607h0.class, "toolbarCopy", "toolbarCopy()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C2607h0) this.receiver).m10093j0();
        }
    }

    /* compiled from: SelectionManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.h0$t */
    public /* synthetic */ class t extends FunctionReferenceImpl implements Function0<Unit> {
        public t(Object obj) {
            super(0, obj, C2607h0.class, "selectAll", "selectAll$foundation_release()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C2607h0) this.receiver).m10073P();
        }
    }

    public C2607h0(@NotNull C2617m0 c2617m0) {
        this.selectionRegistrar = c2617m0;
        C21061g.Companion companion = C21061g.INSTANCE;
        this.dragBeginPosition = C53513x2.m167685f(C21061g.m61887d(companion.m61908c()), null, 2, null);
        this.dragTotalDistance = C53513x2.m167685f(C21061g.m61887d(companion.m61908c()), null, 2, null);
        this.startHandlePosition = C53513x2.m167685f(null, null, 2, null);
        this.endHandlePosition = C53513x2.m167685f(null, null, 2, null);
        this.draggingHandle = C53513x2.m167685f(null, null, 2, null);
        this.currentDragPosition = C53513x2.m167685f(null, null, 2, null);
        c2617m0.m10193p(new a());
        c2617m0.m10198u(new b());
        c2617m0.m10197t(new c());
        c2617m0.m10195r(new d());
        c2617m0.m10196s(new e());
        c2617m0.m10194q(new f());
        c2617m0.m10192o(new g());
    }

    @NotNull
    /* renamed from: A */
    public final Modifier m10058A() {
        Modifier modifierM10138c = Modifier.INSTANCE;
        Modifier modifierM13829a = C3256f.m13829a(C2639z.m10389r(FocusableKt.m6657c(C3107c.m12936a(C3144z.m13102a(C3343t0.m14150a(m10070M(modifierM10138c, new k()), new l()), this.focusRequester), new m()), false, null, 3, null), new n()), new o());
        if (m10063F()) {
            modifierM10138c = C2611j0.m10138c(modifierM10138c, this);
        }
        return modifierM13829a.then(modifierM10138c);
    }

    @NotNull
    /* renamed from: B */
    public final Function1<Selection, Unit> m10059B() {
        return this.onSelectionChange;
    }

    /* renamed from: C */
    public final C81400d m10060C() {
        if (m10061D() == null || this.selectionRegistrar.mo10162f().m6250f()) {
            return null;
        }
        C81400d.a aVar = new C81400d.a(0, 1, null);
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(m10072O());
        int size = listM10200w.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2620o interfaceC2620o = listM10200w.get(i14);
            Selection selectionM6247c = this.selectionRegistrar.mo10162f().m6247c(interfaceC2620o.getSelectableId());
            if (selectionM6247c != null) {
                C81400d text = interfaceC2620o.getText();
                aVar.m257449h(selectionM6247c.getHandlesCrossed() ? text.subSequence(selectionM6247c.getEnd().getOffset(), selectionM6247c.getStart().getOffset()) : text.subSequence(selectionM6247c.getStart().getOffset(), selectionM6247c.getEnd().getOffset()));
            }
        }
        return aVar.m257458q();
    }

    /* renamed from: D */
    public final Selection m10061D() {
        return this._selection.getValue();
    }

    /* renamed from: E */
    public final InterfaceC2599d0 m10062E(long position, long previousHandlePosition, boolean isStartHandle) {
        InterfaceC3348w interfaceC3348wM10072O = m10072O();
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(interfaceC3348wM10072O);
        C1754g0 c1754g0M6242a = C1779t.m6242a();
        int size = listM10200w.size();
        for (int i14 = 0; i14 < size; i14++) {
            c1754g0M6242a.m6076n(listM10200w.get(i14).getSelectableId(), i14);
        }
        C2601e0 c2601e0 = new C2601e0(position, previousHandlePosition, interfaceC3348wM10072O, isStartHandle, C21062h.m61912d(previousHandlePosition) ? null : m10061D(), new i(c1754g0M6242a), null);
        int size2 = listM10200w.size();
        for (int i15 = 0; i15 < size2; i15++) {
            listM10200w.get(i15).mo10175k(c2601e0);
        }
        return c2601e0.m10005b();
    }

    /* renamed from: F */
    public final boolean m10063F() {
        return (m10107w() == null || !m10067J() || m10069L()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    public final C21061g m10064G() {
        return (C21061g) this.startHandlePosition.getValue();
    }

    @NotNull
    /* renamed from: H */
    public final InterfaceC2395i0 m10065H(boolean isStartHandle) {
        return new j(isStartHandle, this);
    }

    /* renamed from: I */
    public final boolean m10066I() {
        Selection selectionM6247c;
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(m10072O());
        if (listM10200w.isEmpty()) {
            return true;
        }
        int size = listM10200w.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2620o interfaceC2620o = listM10200w.get(i14);
            C81400d text = interfaceC2620o.getText();
            if (text.length() != 0 && ((selectionM6247c = this.selectionRegistrar.mo10162f().m6247c(interfaceC2620o.getSelectableId())) == null || Math.abs(selectionM6247c.getStart().getOffset() - selectionM6247c.getEnd().getOffset()) != text.length())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: J */
    public final boolean m10067J() {
        return this._isInTouchMode.getValue().booleanValue();
    }

    /* renamed from: K */
    public final boolean m10068K() {
        Selection selectionM10061D = m10061D();
        if (selectionM10061D == null || Intrinsics.m123810e(selectionM10061D.getStart(), selectionM10061D.getEnd())) {
            return false;
        }
        if (selectionM10061D.getStart().getSelectableId() == selectionM10061D.getEnd().getSelectableId()) {
            return true;
        }
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(m10072O());
        int size = listM10200w.size();
        for (int i14 = 0; i14 < size; i14++) {
            Selection selectionM6247c = this.selectionRegistrar.mo10162f().m6247c(listM10200w.get(i14).getSelectableId());
            if (selectionM6247c != null && selectionM6247c.getStart().getOffset() != selectionM6247c.getEnd().getOffset()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: L */
    public final boolean m10069L() {
        Selection selectionM10061D = m10061D();
        if (selectionM10061D == null) {
            return true;
        }
        return Intrinsics.m123810e(selectionM10061D.getStart(), selectionM10061D.getEnd());
    }

    /* renamed from: M */
    public final Modifier m10070M(Modifier modifier, Function0<Unit> function0) {
        return m10110z() ? C45869m0.m144485d(modifier, Unit.f159932a, new p(function0, null)) : modifier;
    }

    /* renamed from: N */
    public final void m10071N() {
        InterfaceC38595a interfaceC38595a;
        this.selectionRegistrar.m10199v(C1783v.m6258a());
        m10088e0(false);
        if (m10061D() != null) {
            this.onSelectionChange.invoke(null);
            if (!m10067J() || (interfaceC38595a = this.hapticFeedBack) == null) {
                return;
            }
            interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
        }
    }

    @NotNull
    /* renamed from: O */
    public final InterfaceC3348w m10072O() {
        InterfaceC3348w interfaceC3348w = this.containerLayoutCoordinates;
        if (interfaceC3348w == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (interfaceC3348w.isAttached()) {
            return interfaceC3348w;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    /* renamed from: P */
    public final void m10073P() {
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(m10072O());
        if (listM10200w.isEmpty()) {
            return;
        }
        C1756h0 c1756h0M6260c = C1783v.m6260c();
        int size = listM10200w.size();
        Selection selection = null;
        Selection selection2 = null;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2620o interfaceC2620o = listM10200w.get(i14);
            Selection selectionMo10174j = interfaceC2620o.mo10174j();
            if (selectionMo10174j != null) {
                if (selection == null) {
                    selection = selectionMo10174j;
                }
                c1756h0M6260c.m6089o(interfaceC2620o.getSelectableId(), selectionMo10174j);
                selection2 = selectionMo10174j;
            }
        }
        if (c1756h0M6260c.m6250f()) {
            return;
        }
        if (selection != selection2) {
            Intrinsics.m123812g(selection);
            Selection.AnchorInfo start = selection.getStart();
            Intrinsics.m123812g(selection2);
            selection = new Selection(start, selection2.getEnd(), false);
        }
        this.selectionRegistrar.m10199v(c1756h0M6260c);
        this.onSelectionChange.invoke(selection);
        this.previousSelectionLayout = null;
    }

    @NotNull
    /* renamed from: Q */
    public final Pair<Selection, AbstractC1781u<Selection>> m10074Q(long selectableId, Selection previousSelection) {
        InterfaceC38595a interfaceC38595a;
        C1756h0 c1756h0M6260c = C1783v.m6260c();
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(m10072O());
        int size = listM10200w.size();
        Selection selectionM10134h = null;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2620o interfaceC2620o = listM10200w.get(i14);
            Selection selectionMo10174j = interfaceC2620o.getSelectableId() == selectableId ? interfaceC2620o.mo10174j() : null;
            if (selectionMo10174j != null) {
                c1756h0M6260c.m6093s(interfaceC2620o.getSelectableId(), selectionMo10174j);
            }
            selectionM10134h = C2609i0.m10134h(selectionM10134h, selectionMo10174j);
        }
        if (m10067J() && !Intrinsics.m123810e(selectionM10134h, previousSelection) && (interfaceC38595a = this.hapticFeedBack) != null) {
            interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
        }
        return new Pair<>(selectionM10134h, c1756h0M6260c);
    }

    /* renamed from: R */
    public final void m10075R(InterfaceC2599d0 selectionLayout, Selection newSelection) {
        InterfaceC38595a interfaceC38595a;
        if (m10091h0() && (interfaceC38595a = this.hapticFeedBack) != null) {
            interfaceC38595a.mo115458a(C38596b.INSTANCE.m115462b());
        }
        this.selectionRegistrar.m10199v(selectionLayout.mo10002l(newSelection));
        this.onSelectionChange.invoke(newSelection);
    }

    /* renamed from: S */
    public final void m10076S(InterfaceC3438a1 interfaceC3438a1) {
        this.clipboardManager = interfaceC3438a1;
    }

    /* renamed from: T */
    public final void m10077T(InterfaceC3348w interfaceC3348w) {
        this.containerLayoutCoordinates = interfaceC3348w;
        if (!m10110z() || m10061D() == null) {
            return;
        }
        C21061g c21061gM61887d = interfaceC3348w != null ? C21061g.m61887d(C3350x.m14162g(interfaceC3348w)) : null;
        if (Intrinsics.m123810e(this.previousPosition, c21061gM61887d)) {
            return;
        }
        this.previousPosition = c21061gM61887d;
        m10094k0();
        m10098n0();
    }

    /* renamed from: U */
    public final void m10078U(C21061g c21061g) {
        this.currentDragPosition.setValue(c21061g);
    }

    /* renamed from: V */
    public final void m10079V(long j14) {
        this.dragBeginPosition.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: W */
    public final void m10080W(long j14) {
        this.dragTotalDistance.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: X */
    public final void m10081X(EnumC2569k enumC2569k) {
        this.draggingHandle.setValue(enumC2569k);
    }

    /* renamed from: Y */
    public final void m10082Y(C21061g c21061g) {
        this.endHandlePosition.setValue(c21061g);
    }

    /* renamed from: Z */
    public final void m10083Z(InterfaceC38595a interfaceC38595a) {
        this.hapticFeedBack = interfaceC38595a;
    }

    /* renamed from: a0 */
    public final void m10084a0(boolean z14) {
        this.hasFocus.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: b0 */
    public final void m10085b0(boolean z14) {
        if (this._isInTouchMode.getValue().booleanValue() != z14) {
            this._isInTouchMode.setValue(Boolean.valueOf(z14));
            m10098n0();
        }
    }

    /* renamed from: c0 */
    public final void m10086c0(@NotNull Function1<? super Selection, Unit> function1) {
        this.onSelectionChange = new r(function1);
    }

    /* renamed from: d0 */
    public final void m10087d0(Selection selection) {
        this._selection.setValue(selection);
        if (selection != null) {
            m10094k0();
        }
    }

    /* renamed from: e0 */
    public final void m10088e0(boolean z14) {
        this.showToolbar = z14;
        m10098n0();
    }

    /* renamed from: f0 */
    public final void m10089f0(C21061g c21061g) {
        this.startHandlePosition.setValue(c21061g);
    }

    /* renamed from: g0 */
    public final void m10090g0(InterfaceC3528s2 interfaceC3528s2) {
        this.textToolbar = interfaceC3528s2;
    }

    /* renamed from: h0 */
    public final boolean m10091h0() {
        if (m10067J()) {
            List<InterfaceC2620o> listM10191n = this.selectionRegistrar.m10191n();
            int size = listM10191n.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (listM10191n.get(i14).getText().length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i0 */
    public final void m10092i0(long position, boolean isStartHandle, InterfaceC2636w adjustment) {
        this.previousSelectionLayout = null;
        m10095l0(position, C21061g.INSTANCE.m61907b(), isStartHandle, adjustment);
    }

    /* renamed from: j0 */
    public final void m10093j0() {
        m10099o();
        m10071N();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10094k0() {
        /*
            r11 = this;
            androidx.compose.foundation.text.selection.q r0 = r11.m10061D()
            androidx.compose.ui.layout.w r1 = r11.containerLayoutCoordinates
            r2 = 0
            if (r0 == 0) goto L14
            androidx.compose.foundation.text.selection.q$a r3 = r0.getStart()
            if (r3 == 0) goto L14
            androidx.compose.foundation.text.selection.o r3 = r11.m10101q(r3)
            goto L15
        L14:
            r3 = r2
        L15:
            if (r0 == 0) goto L22
            androidx.compose.foundation.text.selection.q$a r4 = r0.getEnd()
            if (r4 == 0) goto L22
            androidx.compose.foundation.text.selection.o r4 = r11.m10101q(r4)
            goto L23
        L22:
            r4 = r2
        L23:
            if (r3 == 0) goto L2a
            androidx.compose.ui.layout.w r5 = r3.mo10177r()
            goto L2b
        L2a:
            r5 = r2
        L2b:
            if (r4 == 0) goto L32
            androidx.compose.ui.layout.w r6 = r4.mo10177r()
            goto L33
        L32:
            r6 = r2
        L33:
            if (r0 == 0) goto La0
            if (r1 == 0) goto La0
            boolean r7 = r1.isAttached()
            if (r7 == 0) goto La0
            if (r5 != 0) goto L42
            if (r6 != 0) goto L42
            goto La0
        L42:
            d1.i r7 = androidx.compose.foundation.text.selection.C2609i0.m10135i(r1)
            if (r5 == 0) goto L6f
            r8 = 1
            long r8 = r3.mo10170f(r0, r8)
            boolean r3 = p165d1.C21062h.m61912d(r8)
            if (r3 == 0) goto L54
            goto L6f
        L54:
            long r8 = r1.mo14058s0(r5, r8)
            d1.g r3 = p165d1.C21061g.m61887d(r8)
            long r8 = r3.getPackedValue()
            androidx.compose.foundation.text.k r5 = r11.m10107w()
            androidx.compose.foundation.text.k r10 = androidx.compose.foundation.text.EnumC2569k.SelectionStart
            if (r5 == r10) goto L70
            boolean r5 = androidx.compose.foundation.text.selection.C2609i0.m10130d(r7, r8)
            if (r5 == 0) goto L6f
            goto L70
        L6f:
            r3 = r2
        L70:
            r11.m10089f0(r3)
            if (r6 == 0) goto L9c
            r3 = 0
            long r3 = r4.mo10170f(r0, r3)
            boolean r0 = p165d1.C21062h.m61912d(r3)
            if (r0 == 0) goto L81
            goto L9c
        L81:
            long r0 = r1.mo14058s0(r6, r3)
            d1.g r0 = p165d1.C21061g.m61887d(r0)
            long r3 = r0.getPackedValue()
            androidx.compose.foundation.text.k r1 = r11.m10107w()
            androidx.compose.foundation.text.k r5 = androidx.compose.foundation.text.EnumC2569k.SelectionEnd
            if (r1 == r5) goto L9b
            boolean r1 = androidx.compose.foundation.text.selection.C2609i0.m10130d(r7, r3)
            if (r1 == 0) goto L9c
        L9b:
            r2 = r0
        L9c:
            r11.m10082Y(r2)
            return
        La0:
            r11.m10089f0(r2)
            r11.m10082Y(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2607h0.m10094k0():void");
    }

    /* renamed from: l0 */
    public final boolean m10095l0(long position, long previousHandlePosition, boolean isStartHandle, @NotNull InterfaceC2636w adjustment) {
        m10081X(isStartHandle ? EnumC2569k.SelectionStart : EnumC2569k.SelectionEnd);
        m10078U(C21061g.m61887d(position));
        InterfaceC2599d0 interfaceC2599d0M10062E = m10062E(position, previousHandlePosition, isStartHandle);
        if (!interfaceC2599d0M10062E.mo9995e(this.previousSelectionLayout)) {
            return false;
        }
        Selection selectionMo10307a = adjustment.mo10307a(interfaceC2599d0M10062E);
        if (!Intrinsics.m123810e(selectionMo10307a, m10061D())) {
            m10075R(interfaceC2599d0M10062E, selectionMo10307a);
        }
        this.previousSelectionLayout = interfaceC2599d0M10062E;
        return true;
    }

    /* renamed from: m0 */
    public final boolean m10096m0(C21061g newPosition, long previousPosition, boolean isStartHandle, @NotNull InterfaceC2636w adjustment) {
        if (newPosition == null) {
            return false;
        }
        return m10095l0(newPosition.getPackedValue(), previousPosition, isStartHandle, adjustment);
    }

    /* renamed from: n */
    public final long m10097n(InterfaceC3348w layoutCoordinates, long offset) {
        InterfaceC3348w interfaceC3348w = this.containerLayoutCoordinates;
        return (interfaceC3348w == null || !interfaceC3348w.isAttached()) ? C21061g.INSTANCE.m61907b() : m10072O().mo14058s0(layoutCoordinates, offset);
    }

    /* renamed from: n0 */
    public final void m10098n0() {
        InterfaceC3528s2 interfaceC3528s2;
        if (m10110z() && (interfaceC3528s2 = this.textToolbar) != null) {
            if (!this.showToolbar || !m10067J()) {
                if (interfaceC3528s2.getStatus() == EnumC3536u2.Shown) {
                    interfaceC3528s2.mo15125b();
                }
            } else {
                C21063i c21063iM10103s = m10103s();
                if (c21063iM10103s == null) {
                    return;
                }
                InterfaceC3528s2.m15218c(interfaceC3528s2, c21063iM10103s, m10068K() ? new s(this) : null, null, null, m10066I() ? null : new t(this), 12, null);
            }
        }
    }

    /* renamed from: o */
    public final void m10099o() {
        InterfaceC3438a1 interfaceC3438a1;
        C81400d c81400dM10060C = m10060C();
        if (c81400dM10060C != null) {
            if (c81400dM10060C.length() <= 0) {
                c81400dM10060C = null;
            }
            if (c81400dM10060C == null || (interfaceC3438a1 = this.clipboardManager) == null) {
                return;
            }
            interfaceC3438a1.mo14889c(c81400dM10060C);
        }
    }

    /* renamed from: p */
    public final Object m10100p(InterfaceC45853e0 interfaceC45853e0, Function1<? super C21061g, Unit> function1, Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new h(function1, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: q */
    public final InterfaceC2620o m10101q(@NotNull Selection.AnchorInfo anchor) {
        return this.selectionRegistrar.m10190m().m6247c(anchor.getSelectableId());
    }

    /* renamed from: r, reason: from getter */
    public final InterfaceC3348w getContainerLayoutCoordinates() {
        return this.containerLayoutCoordinates;
    }

    /* renamed from: s */
    public final C21063i m10103s() {
        InterfaceC3348w interfaceC3348w;
        if (m10061D() == null || (interfaceC3348w = this.containerLayoutCoordinates) == null || !interfaceC3348w.isAttached()) {
            return null;
        }
        List<InterfaceC2620o> listM10200w = this.selectionRegistrar.m10200w(m10072O());
        ArrayList arrayList = new ArrayList(listM10200w.size());
        int size = listM10200w.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC2620o interfaceC2620o = listM10200w.get(i14);
            Selection selectionM6247c = this.selectionRegistrar.mo10162f().m6247c(interfaceC2620o.getSelectableId());
            Pair pairM122991a = selectionM6247c != null ? TuplesKt.m122991a(interfaceC2620o, selectionM6247c) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        List listM10131e = C2609i0.m10131e(arrayList);
        if (listM10131e.isEmpty()) {
            return null;
        }
        C21063i c21063iM10133g = C2609i0.m10133g(listM10131e, interfaceC3348w);
        if (Intrinsics.m123810e(c21063iM10133g, C2609i0.f13437a)) {
            return null;
        }
        C21063i c21063iM61939x = C2609i0.m10135i(interfaceC3348w).m61939x(c21063iM10133g);
        if (c21063iM61939x.m61937v() < 0.0f || c21063iM61939x.m61929n() < 0.0f) {
            return null;
        }
        C21063i c21063iM61917B = c21063iM61939x.m61917B(C3350x.m14161f(interfaceC3348w));
        return C21063i.m61915h(c21063iM61917B, 0.0f, 0.0f, 0.0f, c21063iM61917B.m61924i() + (C2597c0.m9982b() * 4), 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final C21061g m10104t() {
        return (C21061g) this.currentDragPosition.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final long m10105u() {
        return ((C21061g) this.dragBeginPosition.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final long m10106v() {
        return ((C21061g) this.dragTotalDistance.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final EnumC2569k m10107w() {
        return (EnumC2569k) this.draggingHandle.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public final C21061g m10108x() {
        return (C21061g) this.endHandlePosition.getValue();
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final C3143y getFocusRequester() {
        return this.focusRequester;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public final boolean m10110z() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }
}

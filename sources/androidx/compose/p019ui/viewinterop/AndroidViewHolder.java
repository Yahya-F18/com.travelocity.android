package androidx.compose.p019ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.input.nestedscroll.C3262b;
import androidx.compose.p019ui.input.nestedscroll.C3263c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.compose.p019ui.platform.C3510o3;
import androidx.compose.p019ui.platform.C3555z1;
import androidx.compose.p019ui.viewinterop.AndroidViewHolder;
import androidx.compose.runtime.AbstractC3050c;
import androidx.view.C90393j1;
import androidx.view.C90395a;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.InterfaceC53452j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42757f;
import p396l2.C42777z;
import p396l2.InterfaceC42755d;
import p421m1.C45855f0;
import p423m3.C46046i0;
import p423m3.InterfaceC46042h0;
import p461o1.C56809a;
import p501p1.C59311y0;
import p501p1.InterfaceC59309x0;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p695w7.InterfaceC78944e;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AndroidViewHolder.android.kt */
@Metadata(m122959d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000 Ì\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\"B9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010 J\u001f\u0010%\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u001e¢\u0006\u0004\b'\u0010 J7\u0010-\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0014¢\u0006\u0004\b-\u0010.J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u001e2\u0006\u00102\u001a\u00020(H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001eH\u0014¢\u0006\u0004\b5\u0010 J\u000f\u00106\u001a\u00020\u001eH\u0014¢\u0006\u0004\b6\u0010 J%\u0010<\u001a\u0004\u0018\u00010;2\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u001e¢\u0006\u0004\bB\u0010 J\u0017\u0010D\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020\tH\u0014¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u00020(2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020(H\u0016¢\u0006\u0004\bJ\u0010KJ/\u0010N\u001a\u00020(2\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r2\u0006\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\tH\u0016¢\u0006\u0004\bP\u0010QJ/\u0010R\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\r2\u0006\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\r2\u0006\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\bT\u0010UJG\u0010[\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\r2\u0006\u0010V\u001a\u00020\t2\u0006\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010M\u001a\u00020\t2\u0006\u0010Z\u001a\u000207H\u0016¢\u0006\u0004\b[\u0010\\J?\u0010[\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\r2\u0006\u0010V\u001a\u00020\t2\u0006\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010]J7\u0010`\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\r2\u0006\u0010^\u001a\u00020\t2\u0006\u0010_\u001a\u00020\t2\u0006\u0010Z\u001a\u0002072\u0006\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\b`\u0010aJ/\u0010e\u001a\u00020(2\u0006\u0010?\u001a\u00020\r2\u0006\u0010c\u001a\u00020b2\u0006\u0010d\u001a\u00020b2\u0006\u0010Z\u001a\u00020(H\u0016¢\u0006\u0004\be\u0010fJ'\u0010g\u001a\u00020(2\u0006\u0010?\u001a\u00020\r2\u0006\u0010c\u001a\u00020b2\u0006\u0010d\u001a\u00020bH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020(H\u0016¢\u0006\u0004\bi\u0010KR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010lR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR6\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001e0r2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001e0r8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R9\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0r2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001e0r8\u0006@DX\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010u\u001a\u0005\b\u0080\u0001\u0010w\"\u0005\b\u0081\u0001\u0010yR9\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0r2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001e0r8\u0006@DX\u0086\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010u\u001a\u0005\b\u0083\u0001\u0010w\"\u0005\b\u0084\u0001\u0010yR2\u0010\u008c\u0001\u001a\u00030\u0086\u00012\u0007\u0010s\u001a\u00030\u0086\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b*\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R8\u0010\u0093\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bB\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R3\u0010\u009b\u0001\u001a\u00030\u0094\u00012\u0007\u0010s\u001a\u00030\u0094\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R8\u0010\u009e\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0094\u0001\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0016\u0010\u008e\u0001\u001a\u0006\b\u009c\u0001\u0010\u0090\u0001\"\u0006\b\u009d\u0001\u0010\u0092\u0001R6\u0010¥\u0001\u001a\u0005\u0018\u00010\u009f\u00012\t\u0010s\u001a\u0005\u0018\u00010\u009f\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b'\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R7\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010s\u001a\u0005\u0018\u00010¦\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010uR\u001c\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¯\u0001\u0010uR7\u0010³\u0001\u001a\u0011\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b+\u0010\u008e\u0001\u001a\u0006\b±\u0001\u0010\u0090\u0001\"\u0006\b²\u0001\u0010\u0092\u0001R\u0016\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010·\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¶\u0001\u0010kR\u0018\u0010¹\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u0010kR\u0018\u0010½\u0001\u001a\u00030º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010¿\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¾\u0001\u0010|R\u001d\u0010Å\u0001\u001a\u00030À\u00018\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u0018\u0010É\u0001\u001a\u00030Æ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0016\u0010Ë\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010K¨\u0006Í\u0001"}, m122960d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Lm3/h0;", "Ln0/j;", "Lp1/x0;", "Landroid/content/Context;", "context", "Landroidx/compose/runtime/c;", "parentContext", "", "compositeKeyHash", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "Landroid/view/View;", "view", "Landroidx/compose/ui/node/m;", "owner", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/c;ILandroidx/compose/ui/input/nestedscroll/b;Landroid/view/View;Landroidx/compose/ui/node/m;)V", "min", "max", "preferred", "o", "(III)I", "Landroidx/compose/ui/viewinterop/InteropView;", "getInteropView", "()Landroid/view/View;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "", "k", "()V", "e", "b", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "p", "", "changed", "l", "t", "r", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "onAttachedToWindow", "onDetachedFromWindow", "", "location", "Landroid/graphics/Rect;", "dirty", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "m", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/graphics/Region;", "region", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "shouldDelayChildPressedState", "()Z", "axes", "type", "onStartNestedScroll", "(Landroid/view/View;Landroid/view/View;II)Z", "getNestedScrollAxes", "()I", "onNestedScrollAccepted", "(Landroid/view/View;Landroid/view/View;II)V", "onStopNestedScroll", "(Landroid/view/View;I)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "consumed", "onNestedScroll", "(Landroid/view/View;IIIII[I)V", "(Landroid/view/View;IIIII)V", "dx", "dy", "onNestedPreScroll", "(Landroid/view/View;II[II)V", "", "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "isNestedScrollingEnabled", "d", "I", "Landroidx/compose/ui/input/nestedscroll/b;", PhoneLaunchActivity.TAG, "Landroid/view/View;", "getView", "g", "Landroidx/compose/ui/node/m;", "Lkotlin/Function0;", "value", "h", "Lkotlin/jvm/functions/Function0;", "getUpdate", "()Lkotlin/jvm/functions/Function0;", "setUpdate", "(Lkotlin/jvm/functions/Function0;)V", "update", "i", "Z", "hasUpdateBlock", "<set-?>", "j", "getReset", "setReset", "reset", "getRelease", "setRelease", "release", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "modifier", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnModifierChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnModifierChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "Ll2/d;", "n", "Ll2/d;", "getDensity", "()Ll2/d;", "setDensity", "(Ll2/d;)V", "density", "getOnDensityChanged$ui_release", "setOnDensityChanged$ui_release", "onDensityChanged", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/x;", "getLifecycleOwner", "()Landroidx/lifecycle/x;", "setLifecycleOwner", "(Landroidx/lifecycle/x;)V", "lifecycleOwner", "Lw7/e;", "q", "Lw7/e;", "getSavedStateRegistryOwner", "()Lw7/e;", "setSavedStateRegistryOwner", "(Lw7/e;)V", "savedStateRegistryOwner", "runUpdate", "s", "runInvalidate", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "onRequestDisallowInterceptTouchEvent", "u", "[I", Defaults.ABLY_VERSION_PARAM, "lastWidthMeasureSpec", "w", "lastHeightMeasureSpec", "Lm3/i0;", "x", "Lm3/i0;", "nestedScrollingParentHelper", "y", "isDrawing", "Landroidx/compose/ui/node/LayoutNode;", "z", "Landroidx/compose/ui/node/LayoutNode;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lp1/y0;", "getSnapshotObserver", "()Lp1/y0;", "snapshotObserver", "d0", "isValidOwnerScope", "A", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public class AndroidViewHolder extends ViewGroup implements InterfaceC46042h0, InterfaceC53452j, InterfaceC59309x0 {

    /* renamed from: B */
    public static final int f19921B = 8;

    /* renamed from: C */
    @NotNull
    public static final Function1<AndroidViewHolder, Unit> f19922C = C3567a.f19946d;

    /* renamed from: d, reason: from kotlin metadata */
    public final int compositeKeyHash;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C3262b dispatcher;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3387m owner;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> update;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean hasUpdateBlock;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> reset;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> release;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Modifier modifier;

    /* renamed from: m, reason: from kotlin metadata */
    public Function1<? super Modifier, Unit> onModifierChanged;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density;

    /* renamed from: o, reason: from kotlin metadata */
    public Function1<? super InterfaceC42755d, Unit> onDensityChanged;

    /* renamed from: p, reason: from kotlin metadata */
    public InterfaceC4149x lifecycleOwner;

    /* renamed from: q, reason: from kotlin metadata */
    public InterfaceC78944e savedStateRegistryOwner;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> runUpdate;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> runInvalidate;

    /* renamed from: t, reason: from kotlin metadata */
    public Function1<? super Boolean, Unit> onRequestDisallowInterceptTouchEvent;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final int[] location;

    /* renamed from: v, reason: from kotlin metadata */
    public int lastWidthMeasureSpec;

    /* renamed from: w, reason: from kotlin metadata */
    public int lastHeightMeasureSpec;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final C46046i0 nestedScrollingParentHelper;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isDrawing;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode layoutNode;

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "it", "", "g", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$a */
    public static final class C3567a extends Lambda implements Function1<AndroidViewHolder, Unit> {

        /* renamed from: d */
        public static final C3567a f19946d = new C3567a();

        public C3567a() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final void m15412h(Function0 function0) {
            function0.invoke();
        }

        /* renamed from: g */
        public final void m15413g(@NotNull AndroidViewHolder androidViewHolder) {
            Handler handler = androidViewHolder.getHandler();
            final Function0 function0 = androidViewHolder.runUpdate;
            handler.post(new Runnable() { // from class: androidx.compose.ui.viewinterop.c
                @Override // java.lang.Runnable
                public final void run() {
                    AndroidViewHolder.C3567a.m15412h(function0);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AndroidViewHolder androidViewHolder) {
            m15413g(androidViewHolder);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$c */
    public static final class C3569c extends Lambda implements Function1<Modifier, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LayoutNode f19947d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f19948e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3569c(LayoutNode layoutNode, Modifier modifier) {
            super(1);
            this.f19947d = layoutNode;
            this.f19948e = modifier;
        }

        /* renamed from: a */
        public final void m15414a(@NotNull Modifier modifier) {
            this.f19947d.mo14280h(modifier.then(this.f19948e));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier) {
            m15414a(modifier);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$d */
    public static final class C3570d extends Lambda implements Function1<InterfaceC42755d, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LayoutNode f19949d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3570d(LayoutNode layoutNode) {
            super(1);
            this.f19949d = layoutNode;
        }

        /* renamed from: a */
        public final void m15415a(@NotNull InterfaceC42755d interfaceC42755d) {
            this.f19949d.mo14267c(interfaceC42755d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC42755d interfaceC42755d) {
            m15415a(interfaceC42755d);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/m;", "owner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/m;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$e */
    public static final class C3571e extends Lambda implements Function1<InterfaceC3387m, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LayoutNode f19950d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3571e(LayoutNode layoutNode) {
            super(1);
            this.f19950d = layoutNode;
        }

        /* renamed from: a */
        public final void m15416a(@NotNull InterfaceC3387m interfaceC3387m) {
            AndroidComposeView androidComposeView = interfaceC3387m instanceof AndroidComposeView ? (AndroidComposeView) interfaceC3387m : null;
            if (androidComposeView != null) {
                androidComposeView.m14760X(AndroidViewHolder.this, this.f19950d);
            }
            ViewParent parent = AndroidViewHolder.this.getView().getParent();
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            if (parent != androidViewHolder) {
                androidViewHolder.addView(androidViewHolder.getView());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3387m interfaceC3387m) {
            m15416a(interfaceC3387m);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/m;", "owner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/m;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$f */
    public static final class C3572f extends Lambda implements Function1<InterfaceC3387m, Unit> {
        public C3572f() {
            super(1);
        }

        /* renamed from: a */
        public final void m15417a(@NotNull InterfaceC3387m interfaceC3387m) {
            AndroidComposeView androidComposeView = interfaceC3387m instanceof AndroidComposeView ? (AndroidComposeView) interfaceC3387m : null;
            if (androidComposeView != null) {
                androidComposeView.m14753H0(AndroidViewHolder.this);
            }
            AndroidViewHolder.this.removeAllViewsInLayout();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3387m interfaceC3387m) {
            m15417a(interfaceC3387m);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$g */
    public static final class C3573g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final C3573g f19951d = new C3573g();

        public C3573g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$h */
    public static final class C3574h extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LayoutNode f19952d;
        final /* synthetic */ AndroidViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3574h(LayoutNode layoutNode, AndroidViewHolder androidViewHolder) {
            super(1);
            this.f19952d = layoutNode;
            this.this$0 = androidViewHolder;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            LayoutNode layoutNode = this.f19952d;
            AndroidViewHolder androidViewHolder2 = this.this$0;
            InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26244f.getDrawContext().mo77857b();
            if (androidViewHolder.getView().getVisibility() != 8) {
                androidViewHolder.isDrawing = true;
                InterfaceC3387m owner = layoutNode.getOwner();
                AndroidComposeView androidComposeView = owner instanceof AndroidComposeView ? (AndroidComposeView) owner : null;
                if (androidComposeView != null) {
                    androidComposeView.m14770g0(androidViewHolder2, C3157c.m13233d(interfaceC3162d0Mo77857b));
                }
                androidViewHolder.isDrawing = false;
            }
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$i */
    public static final class C3575i extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LayoutNode f19953d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3575i(LayoutNode layoutNode) {
            super(1);
            this.f19953d = layoutNode;
        }

        /* renamed from: a */
        public final void m15418a(@NotNull InterfaceC3348w interfaceC3348w) {
            C3592d.m15448f(AndroidViewHolder.this, this.f19953d);
            AndroidViewHolder.this.owner.mo14700d(AndroidViewHolder.this);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m15418a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", m123675f = "AndroidViewHolder.android.kt", m123676l = {565, 570}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$j */
    public static final class C3576j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f19954d;

        /* renamed from: e */
        public final /* synthetic */ boolean f19955e;

        /* renamed from: f */
        public final /* synthetic */ long f19956f;
        final /* synthetic */ AndroidViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3576j(boolean z14, AndroidViewHolder androidViewHolder, long j14, Continuation<? super C3576j> continuation) {
            super(2, continuation);
            this.f19955e = z14;
            this.this$0 = androidViewHolder;
            this.f19956f = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C3576j(this.f19955e, this.this$0, this.f19956f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r4.m13837a(r5, r7, r10) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        
            if (r1.m13837a(r2, r4, r10) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f19954d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L17:
                kotlin.ResultKt.m122984b(r11)
                goto L53
            L1b:
                kotlin.ResultKt.m122984b(r11)
                boolean r11 = r10.f19955e
                if (r11 != 0) goto L3a
                androidx.compose.ui.viewinterop.AndroidViewHolder r11 = r10.this$0
                androidx.compose.ui.input.nestedscroll.b r4 = androidx.compose.p019ui.viewinterop.AndroidViewHolder.m15399c(r11)
                l2.y$a r11 = p396l2.C42776y.INSTANCE
                long r5 = r11.m134908a()
                long r7 = r10.f19956f
                r10.f19954d = r3
                r9 = r10
                java.lang.Object r10 = r4.m13837a(r5, r7, r9)
                if (r10 != r0) goto L53
                goto L52
            L3a:
                r6 = r10
                androidx.compose.ui.viewinterop.AndroidViewHolder r10 = r6.this$0
                androidx.compose.ui.input.nestedscroll.b r1 = androidx.compose.p019ui.viewinterop.AndroidViewHolder.m15399c(r10)
                r10 = r2
                long r2 = r6.f19956f
                l2.y$a r11 = p396l2.C42776y.INSTANCE
                long r4 = r11.m134908a()
                r6.f19954d = r10
                java.lang.Object r10 = r1.m13837a(r2, r4, r6)
                if (r10 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.viewinterop.AndroidViewHolder.C3576j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C3576j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", m123675f = "AndroidViewHolder.android.kt", m123676l = {583}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$k */
    public static final class C3577k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f19957d;

        /* renamed from: e */
        public final /* synthetic */ long f19958e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3577k(long j14, Continuation<? super C3577k> continuation) {
            super(2, continuation);
            this.f19958e = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AndroidViewHolder.this.new C3577k(this.f19958e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f19957d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C3262b c3262b = AndroidViewHolder.this.dispatcher;
                long j14 = this.f19958e;
                this.f19957d = 1;
                if (c3262b.m13839c(j14, this) == objM68194g) {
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
            return ((C3577k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$l */
    public static final class C3578l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C3578l f19959d = new C3578l();

        public C3578l() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$m */
    public static final class C3581m extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C3581m f19963d = new C3581m();

        public C3581m() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$n */
    public static final class C3582n extends Lambda implements Function0<Unit> {
        public C3582n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AndroidViewHolder.this.getLayoutNode().m14216F0();
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$o */
    public static final class C3583o extends Lambda implements Function0<Unit> {
        public C3583o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (AndroidViewHolder.this.hasUpdateBlock && AndroidViewHolder.this.isAttachedToWindow()) {
                ViewParent parent = AndroidViewHolder.this.getView().getParent();
                AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
                if (parent == androidViewHolder) {
                    androidViewHolder.getSnapshotObserver().m185483i(AndroidViewHolder.this, AndroidViewHolder.f19922C, AndroidViewHolder.this.getUpdate());
                }
            }
        }
    }

    /* compiled from: AndroidViewHolder.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$p */
    public static final class C3584p extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C3584p f19964d = new C3584p();

        public C3584p() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    public AndroidViewHolder(@NotNull Context context, AbstractC3050c abstractC3050c, int i14, @NotNull C3262b c3262b, @NotNull View view, @NotNull InterfaceC3387m interfaceC3387m) {
        super(context);
        this.compositeKeyHash = i14;
        this.dispatcher = c3262b;
        this.view = view;
        this.owner = interfaceC3387m;
        if (abstractC3050c != null) {
            C3510o3.m15199i(this, abstractC3050c);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.update = C3584p.f19964d;
        this.reset = C3581m.f19963d;
        this.release = C3578l.f19959d;
        Modifier.Companion companion = Modifier.INSTANCE;
        this.modifier = companion;
        this.density = C42757f.m134756b(1.0f, 0.0f, 2, null);
        this.runUpdate = new C3583o();
        this.runInvalidate = new C3582n();
        this.location = new int[2];
        this.lastWidthMeasureSpec = Integer.MIN_VALUE;
        this.lastHeightMeasureSpec = Integer.MIN_VALUE;
        this.nestedScrollingParentHelper = new C46046i0(this);
        final LayoutNode layoutNode = new LayoutNode(false, 0, 3, null);
        layoutNode.m14214E1(this);
        Modifier modifierM14150a = C3343t0.m14150a(C3082j.m12847b(C45855f0.m144415a(C77028m.m241497e(C3263c.m13849a(companion, C3592d.f20002a, c3262b), true, C3573g.f19951d), this), new C3574h(layoutNode, this)), new C3575i(layoutNode));
        layoutNode.mo14270d(i14);
        layoutNode.mo14280h(this.modifier.then(modifierM14150a));
        this.onModifierChanged = new C3569c(layoutNode, modifierM14150a);
        layoutNode.mo14267c(this.density);
        this.onDensityChanged = new C3570d(layoutNode);
        layoutNode.m14224I1(new C3571e(layoutNode));
        layoutNode.m14227J1(new C3572f());
        layoutNode.mo14277g(new InterfaceC3321k0() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5

            /* compiled from: AndroidViewHolder.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$b */
            public static final class C3580b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {
                final /* synthetic */ AndroidViewHolder $this_run;

                /* renamed from: d */
                public final /* synthetic */ LayoutNode f19962d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C3580b(AndroidViewHolder androidViewHolder, LayoutNode layoutNode) {
                    super(1);
                    this.$this_run = androidViewHolder;
                    this.f19962d = layoutNode;
                }

                /* renamed from: a */
                public final void m15422a(@NotNull AbstractC3298c1.a aVar) {
                    C3592d.m15448f(this.$this_run, this.f19962d);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m15422a(aVar);
                    return Unit.f159932a;
                }
            }

            /* renamed from: a */
            public final int m15419a(int width) {
                AndroidViewHolder androidViewHolder = this.$this_run;
                ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
                Intrinsics.m123812g(layoutParams);
                androidViewHolder.measure(androidViewHolder.m15409o(0, width, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
                return this.$this_run.getMeasuredHeight();
            }

            /* renamed from: b */
            public final int m15420b(int height) {
                AndroidViewHolder androidViewHolder = this.$this_run;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                AndroidViewHolder androidViewHolder2 = this.$this_run;
                ViewGroup.LayoutParams layoutParams = androidViewHolder2.getLayoutParams();
                Intrinsics.m123812g(layoutParams);
                androidViewHolder.measure(iMakeMeasureSpec, androidViewHolder2.m15409o(0, height, layoutParams.height));
                return this.$this_run.getMeasuredWidth();
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            @NotNull
            /* renamed from: c */
            public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                if (this.$this_run.getChildCount() == 0) {
                    return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134729n(j14), C42753b.m134728m(j14), null, C3579a.f19961d, 4, null);
                }
                if (C42753b.m134729n(j14) != 0) {
                    this.$this_run.getChildAt(0).setMinimumWidth(C42753b.m134729n(j14));
                }
                if (C42753b.m134728m(j14) != 0) {
                    this.$this_run.getChildAt(0).setMinimumHeight(C42753b.m134728m(j14));
                }
                AndroidViewHolder androidViewHolder = this.$this_run;
                int iM134729n = C42753b.m134729n(j14);
                int iM134727l = C42753b.m134727l(j14);
                ViewGroup.LayoutParams layoutParams = this.$this_run.getLayoutParams();
                Intrinsics.m123812g(layoutParams);
                int iM15409o = androidViewHolder.m15409o(iM134729n, iM134727l, layoutParams.width);
                AndroidViewHolder androidViewHolder2 = this.$this_run;
                int iM134728m = C42753b.m134728m(j14);
                int iM134726k = C42753b.m134726k(j14);
                ViewGroup.LayoutParams layoutParams2 = this.$this_run.getLayoutParams();
                Intrinsics.m123812g(layoutParams2);
                androidViewHolder.measure(iM15409o, androidViewHolder2.m15409o(iM134728m, iM134726k, layoutParams2.height));
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, this.$this_run.getMeasuredWidth(), this.$this_run.getMeasuredHeight(), null, new C3580b(this.$this_run, layoutNode), 4, null);
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            /* renamed from: d */
            public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i15) {
                return m15419a(i15);
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            /* renamed from: e */
            public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i15) {
                return m15420b(i15);
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            /* renamed from: f */
            public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i15) {
                return m15419a(i15);
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            /* renamed from: h */
            public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i15) {
                return m15420b(i15);
            }

            /* compiled from: AndroidViewHolder.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$a */
            public static final class C3579a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public static final C3579a f19961d = new C3579a();

                public C3579a() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m15421a(aVar);
                    return Unit.f159932a;
                }

                /* renamed from: a */
                public final void m15421a(@NotNull AbstractC3298c1.a aVar) {
                }
            }
        });
        this.layoutNode = layoutNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C59311y0 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            C56809a.m177183b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.owner.getSnapshotObserver();
    }

    /* renamed from: n */
    public static final void m15407n(Function0 function0) {
        function0.invoke();
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: b */
    public void mo13928b() {
        this.release.invoke();
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return isAttachedToWindow();
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: e */
    public void mo13929e() {
        this.reset.invoke();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.location);
        int[] iArr = this.location;
        int i14 = iArr[0];
        region.op(i14, iArr[1], i14 + getWidth(), this.location[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @NotNull
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    @NotNull
    public final InterfaceC42755d getDensity() {
        return this.density;
    }

    /* renamed from: getInteropView, reason: from getter */
    public final View getView() {
        return this.view;
    }

    @NotNull
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC4149x getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @NotNull
    public final Modifier getModifier() {
        return this.modifier;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.m145293a();
    }

    public final Function1<InterfaceC42755d, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    public final Function1<Modifier, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    @NotNull
    public final Function0<Unit> getRelease() {
        return this.release;
    }

    @NotNull
    public final Function0<Unit> getReset() {
        return this.reset;
    }

    public final InterfaceC78944e getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    @NotNull
    public final Function0<Unit> getUpdate() {
        return this.update;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] location, Rect dirty) {
        super.invalidateChildInParent(location, dirty);
        m15408m();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.view.isNestedScrollingEnabled();
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: k */
    public void mo13930k() {
        if (this.view.getParent() != this) {
            addView(this.view);
        } else {
            this.reset.invoke();
        }
    }

    /* renamed from: m */
    public final void m15408m() {
        if (!this.isDrawing) {
            this.layoutNode.m14216F0();
            return;
        }
        View view = this.view;
        final Function0<Unit> function0 = this.runInvalidate;
        view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.b
            @Override // java.lang.Runnable
            public final void run() {
                AndroidViewHolder.m15407n(function0);
            }
        });
    }

    /* renamed from: o */
    public final int m15409o(int min, int max, int preferred) {
        return (preferred >= 0 || min == max) ? View.MeasureSpec.makeMeasureSpec(C41123b.m123979q(preferred, min, max), 1073741824) : (preferred != -2 || max == Integer.MAX_VALUE) ? (preferred != -1 || max == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(max, 1073741824) : View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(@NotNull View child, @NotNull View target) {
        super.onDescendantInvalidated(child, target);
        m15408m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().m185478a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l14, int t14, int r14, int b14) {
        this.view.layout(0, 0, r14 - l14, b14 - t14);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            return;
        }
        if (this.view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.view.measure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.view.getMeasuredWidth(), this.view.getMeasuredHeight());
        this.lastWidthMeasureSpec = widthMeasureSpec;
        this.lastHeightMeasureSpec = heightMeasureSpec;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NotNull View target, float velocityX, float velocityY, boolean consumed) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        C84086k.m264625d(this.dispatcher.m13841e(), null, null, new C3576j(consumed, this, C42777z.m134909a(C3592d.m15450h(velocityX), C3592d.m15450h(velocityY)), null), 3, null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NotNull View target, float velocityX, float velocityY) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        C84086k.m264625d(this.dispatcher.m13841e(), null, null, new C3577k(C42777z.m134909a(C3592d.m15450h(velocityX), C3592d.m15450h(velocityY)), null), 3, null);
        return false;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedPreScroll(@NotNull View target, int dx4, int dy3, @NotNull int[] consumed, int type) {
        if (isNestedScrollingEnabled()) {
            long jM13840d = this.dispatcher.m13840d(C21062h.m61909a(C3592d.m15449g(dx4), C3592d.m15449g(dy3)), C3592d.m15451i(type));
            consumed[0] = C3555z1.m15392b(C21061g.m61896m(jM13840d));
            consumed[1] = C3555z1.m15392b(C21061g.m61897n(jM13840d));
        }
    }

    @Override // p423m3.InterfaceC46042h0
    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, @NotNull int[] consumed) {
        if (isNestedScrollingEnabled()) {
            long jM13838b = this.dispatcher.m13838b(C21062h.m61909a(C3592d.m15449g(dxConsumed), C3592d.m15449g(dyConsumed)), C21062h.m61909a(C3592d.m15449g(dxUnconsumed), C3592d.m15449g(dyUnconsumed)), C3592d.m15451i(type));
            consumed[0] = C3555z1.m15392b(C21061g.m61896m(jM13838b));
            consumed[1] = C3555z1.m15392b(C21061g.m61897n(jM13838b));
        }
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScrollAccepted(@NotNull View child, @NotNull View target, int axes, int type) {
        this.nestedScrollingParentHelper.m145295c(child, target, axes, type);
    }

    @Override // p423m3.InterfaceC46038g0
    public boolean onStartNestedScroll(@NotNull View child, @NotNull View target, int axes, int type) {
        return ((axes & 2) == 0 && (axes & 1) == 0) ? false : true;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onStopNestedScroll(@NotNull View target, int type) {
        this.nestedScrollingParentHelper.m145297e(target, type);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
    }

    /* renamed from: p */
    public final void m15410p() {
        int i14;
        int i15 = this.lastWidthMeasureSpec;
        if (i15 == Integer.MIN_VALUE || (i14 = this.lastHeightMeasureSpec) == Integer.MIN_VALUE) {
            return;
        }
        measure(i15, i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        Function1<? super Boolean, Unit> function1 = this.onRequestDisallowInterceptTouchEvent;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(disallowIntercept));
        }
        super.requestDisallowInterceptTouchEvent(disallowIntercept);
    }

    public final void setDensity(@NotNull InterfaceC42755d interfaceC42755d) {
        if (interfaceC42755d != this.density) {
            this.density = interfaceC42755d;
            Function1<? super InterfaceC42755d, Unit> function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(interfaceC42755d);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC4149x interfaceC4149x) {
        if (interfaceC4149x != this.lifecycleOwner) {
            this.lifecycleOwner = interfaceC4149x;
            C90393j1.m18708b(this, interfaceC4149x);
        }
    }

    public final void setModifier(@NotNull Modifier modifier) {
        if (modifier != this.modifier) {
            this.modifier = modifier;
            Function1<? super Modifier, Unit> function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(modifier);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(Function1<? super InterfaceC42755d, Unit> function1) {
        this.onDensityChanged = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super Modifier, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    public final void setRelease(@NotNull Function0<Unit> function0) {
        this.release = function0;
    }

    public final void setReset(@NotNull Function0<Unit> function0) {
        this.reset = function0;
    }

    public final void setSavedStateRegistryOwner(InterfaceC78944e interfaceC78944e) {
        if (interfaceC78944e != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = interfaceC78944e;
            C90395a.m22834b(this, interfaceC78944e);
        }
    }

    public final void setUpdate(@NotNull Function0<Unit> function0) {
        this.update = function0;
        this.hasUpdateBlock = true;
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // p423m3.InterfaceC46038g0
    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        if (isNestedScrollingEnabled()) {
            this.dispatcher.m13838b(C21062h.m61909a(C3592d.m15449g(dxConsumed), C3592d.m15449g(dyConsumed)), C21062h.m61909a(C3592d.m15449g(dxUnconsumed), C3592d.m15449g(dyUnconsumed)), C3592d.m15451i(type));
        }
    }
}

package androidx.compose.p019ui.window;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.platform.InterfaceC3470g3;
import androidx.compose.p019ui.window.PopupLayout;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90393j1;
import androidx.view.C90394k1;
import androidx.view.C90395a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.material.card.MaterialCardView;
import io.ably.lib.transport.Defaults;
import java.util.UUID;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42768q;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p760y0.C84471z;

/* compiled from: AndroidPopup.android.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\r\b\u0001\u0018\u0000 ¢\u00012\u00020\u00012\u00020\u0002:\u0001HBQ\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0017J#\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0017¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0014¢\u0006\u0004\b*\u0010\u0017J\u000f\u0010+\u001a\u00020\u0004H\u0014¢\u0006\u0004\b+\u0010\u0017J\u001f\u00101\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0010¢\u0006\u0004\b/\u00100J7\u0010:\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020,2\u0006\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020,H\u0010¢\u0006\u0004\b8\u00109J\u0017\u0010=\u001a\u0002022\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J5\u0010?\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0004¢\u0006\u0004\bE\u0010\u0017J\u000f\u0010F\u001a\u00020\u0004H\u0001¢\u0006\u0004\bF\u0010\u0017J\r\u0010G\u001a\u00020\u0004¢\u0006\u0004\bG\u0010\u0017J\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u0010\u0017J\u0019\u0010J\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020,H\u0016¢\u0006\u0004\bL\u0010MR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010NR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010OR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010UR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010VR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010XR \u0010]\u001a\u00020\u001f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b?\u0010Z\u0012\u0004\b\\\u0010\u0017\u001a\u0004\b[\u0010!R\"\u0010c\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010h\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010\u001eR5\u0010p\u001a\u0004\u0018\u00010i2\b\u0010j\u001a\u0004\u0018\u00010i8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR/\u0010B\u001a\u0004\u0018\u00010A2\b\u0010j\u001a\u0004\u0018\u00010A8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010k\u001a\u0004\bq\u0010r\"\u0004\bs\u0010DR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001b\u0010|\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001b\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R<\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b\u008d\u0001\u0010k\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0095\u0001\u001a\u0002022\u0006\u0010j\u001a\u0002028\u0014@RX\u0094\u000e¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010{R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0017\u0010\u009c\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009e\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009b\u0001R\u0017\u0010¡\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006£\u0001"}, m122960d2 = {"Landroidx/compose/ui/window/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/g3;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/n;", "properties", "", "testTag", "Landroid/view/View;", "composeView", "Ll2/d;", "density", "Landroidx/compose/ui/window/m;", "initialPositionProvider", "Ljava/util/UUID;", "popupId", "Landroidx/compose/ui/window/j;", "popupLayoutHelper", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/n;Ljava/lang/String;Landroid/view/View;Ll2/d;Landroidx/compose/ui/window/m;Ljava/util/UUID;Landroidx/compose/ui/window/j;)V", "d", "()V", "e", "m", "(Landroidx/compose/ui/window/n;)V", "Ll2/t;", "layoutDirection", "i", "(Ll2/t;)V", "Landroid/view/WindowManager$LayoutParams;", "b", "()Landroid/view/WindowManager$LayoutParams;", "h", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "content", "g", "(Landroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)V", "Content", "(Landroidx/compose/runtime/a;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "widthMeasureSpec", "heightMeasureSpec", "internalOnMeasure$ui_release", "(II)V", "internalOnMeasure", "", "changed", "left", "top", "right", "bottom", "internalOnLayout$ui_release", "(ZIIII)V", "internalOnLayout", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "j", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/n;Ljava/lang/String;Ll2/t;)V", "Landroidx/compose/ui/layout/w;", "parentLayoutCoordinates", "l", "(Landroidx/compose/ui/layout/w;)V", PhoneLaunchActivity.TAG, "k", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "setLayoutDirection", "(I)V", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/window/n;", "Ljava/lang/String;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "Landroid/view/View;", "Landroidx/compose/ui/window/j;", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "windowManager", "Landroid/view/WindowManager$LayoutParams;", "getParams$ui_release", "getParams$ui_release$annotations", Navigation.CAR_SEARCH_PARAMS, "Landroidx/compose/ui/window/m;", "getPositionProvider", "()Landroidx/compose/ui/window/m;", "setPositionProvider", "(Landroidx/compose/ui/window/m;)V", "positionProvider", "Ll2/t;", "getParentLayoutDirection", "()Ll2/t;", "setParentLayoutDirection", "parentLayoutDirection", "Ll2/r;", "<set-?>", "Ln0/i1;", "getPopupContentSize-bOM6tXw", "()Ll2/r;", "setPopupContentSize-fhxjrPA", "(Ll2/r;)V", "popupContentSize", "getParentLayoutCoordinates", "()Landroidx/compose/ui/layout/w;", "setParentLayoutCoordinates", "Ll2/p;", "o", "Ll2/p;", "parentBounds", "p", "Ln0/d3;", "getCanCalculatePosition", "()Z", "canCalculatePosition", "Ll2/h;", "q", "F", "maxSupportedElevation", "Landroid/graphics/Rect;", "r", "Landroid/graphics/Rect;", "previousWindowVisibleFrame", "Ly0/z;", "s", "Ly0/z;", "snapshotStateObserver", "", "t", "Ljava/lang/Object;", "backCallback", "u", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", Defaults.ABLY_VERSION_PARAM, "Z", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "", "w", "[I", "locationOnScreen", "getDisplayWidth", "()I", "displayWidth", "getDisplayHeight", "displayHeight", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "x", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
/* loaded from: classes.dex */
public final class PopupLayout extends AbstractComposeView implements InterfaceC3470g3 {

    /* renamed from: y */
    public static final int f20109y = 8;

    /* renamed from: z */
    @NotNull
    public static final Function1<PopupLayout, Unit> f20110z = C3620b.f20131d;

    /* renamed from: d, reason: from kotlin metadata */
    public Function0<Unit> onDismissRequest;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C3640n properties;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String testTag;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final View composeView;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3636j popupLayoutHelper;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final WindowManager windowManager;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final WindowManager.LayoutParams params;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3639m positionProvider;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t parentLayoutDirection;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 popupContentSize;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 parentLayoutCoordinates;

    /* renamed from: o, reason: from kotlin metadata */
    public C42767p parentBounds;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 canCalculatePosition;

    /* renamed from: q, reason: from kotlin metadata */
    public final float maxSupportedElevation;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Rect previousWindowVisibleFrame;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C84471z snapshotStateObserver;

    /* renamed from: t, reason: from kotlin metadata */
    public Object backCallback;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 content;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final int[] locationOnScreen;

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/compose/ui/window/PopupLayout$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.PopupLayout$a */
    public static final class C3619a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@NotNull View view, @NotNull Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/window/PopupLayout;", "popupLayout", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/window/PopupLayout;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.window.PopupLayout$b */
    public static final class C3620b extends Lambda implements Function1<PopupLayout, Unit> {

        /* renamed from: d */
        public static final C3620b f20131d = new C3620b();

        public C3620b() {
            super(1);
        }

        /* renamed from: a */
        public final void m15529a(@NotNull PopupLayout popupLayout) {
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.m15528n();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupLayout popupLayout) {
            m15529a(popupLayout);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.PopupLayout$d */
    public static final class C3622d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f20133e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3622d(int i14) {
            super(2);
            this.f20133e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            PopupLayout.this.Content(interfaceC3048a, C53512x1.m167679a(this.f20133e | 1));
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.PopupLayout$e */
    public /* synthetic */ class C3623e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20134a;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            try {
                iArr[EnumC42771t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42771t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20134a = iArr;
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.window.PopupLayout$f */
    public static final class C3624f extends Lambda implements Function0<Boolean> {
        public C3624f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            InterfaceC3348w parentLayoutCoordinates = PopupLayout.this.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null || !parentLayoutCoordinates.isAttached()) {
                parentLayoutCoordinates = null;
            }
            return Boolean.valueOf((parentLayoutCoordinates == null || PopupLayout.this.m279801getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "command", "g", "(Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.window.PopupLayout$g */
    public static final class C3625g extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        public C3625g() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final void m15531h(Function0 function0) {
            function0.invoke();
        }

        /* renamed from: g */
        public final void m15532g(@NotNull final Function0<Unit> function0) {
            Handler handler = PopupLayout.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                function0.invoke();
                return;
            }
            Handler handler2 = PopupLayout.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.window.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        PopupLayout.C3625g.m15531h(function0);
                    }
                });
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            m15532g(function0);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.PopupLayout$h */
    public static final class C3626h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.LongRef f20137d;

        /* renamed from: e */
        public final /* synthetic */ PopupLayout f20138e;

        /* renamed from: f */
        public final /* synthetic */ C42767p f20139f;

        /* renamed from: g */
        public final /* synthetic */ long f20140g;

        /* renamed from: h */
        public final /* synthetic */ long f20141h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3626h(Ref.LongRef longRef, PopupLayout popupLayout, C42767p c42767p, long j14, long j15) {
            super(0);
            this.f20137d = longRef;
            this.f20138e = popupLayout;
            this.f20139f = c42767p;
            this.f20140g = j14;
            this.f20141h = j15;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f20137d.f160327d = this.f20138e.getPositionProvider().mo10126a(this.f20139f, this.f20140g, this.f20138e.getParentLayoutDirection(), this.f20141h);
        }
    }

    public /* synthetic */ PopupLayout(Function0 function0, C3640n c3640n, String str, View view, InterfaceC42755d interfaceC42755d, InterfaceC3639m interfaceC3639m, UUID uuid, InterfaceC3636j interfaceC3636j, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, c3640n, str, view, interfaceC42755d, interfaceC3639m, uuid, (i14 & 128) != 0 ? new C3637k() : interfaceC3636j);
    }

    private final Function2<InterfaceC3048a, Integer, Unit> getContent() {
        return (Function2) this.content.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC3348w getParentLayoutCoordinates() {
        return (InterfaceC3348w) this.parentLayoutCoordinates.getValue();
    }

    private final void setContent(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        this.content.setValue(function2);
    }

    private final void setParentLayoutCoordinates(InterfaceC3348w interfaceC3348w) {
        this.parentLayoutCoordinates.setValue(interfaceC3348w);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void Content(InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-857613600);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-857613600, i15, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)");
            }
            getContent().invoke(interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new C3622d(i14));
        }
    }

    /* renamed from: b */
    public final WindowManager.LayoutParams m15516b() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
        layoutParams.flags = AndroidPopup_androidKt.m15499i(this.properties, AndroidPopup_androidKt.m15500j(this.composeView));
        layoutParams.type = 1002;
        layoutParams.token = this.composeView.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.composeView.getContext().getResources().getString(C3067R.string.default_popup_window_title));
        return layoutParams;
    }

    /* renamed from: c */
    public final void m15517c() {
        C90393j1.m18708b(this, null);
        this.windowManager.removeViewImmediate(this);
    }

    /* renamed from: d */
    public final void m15518d() {
        if (!this.properties.getDismissOnBackPress() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.backCallback == null) {
            this.backCallback = C3629c.m15534b(this.onDismissRequest);
        }
        C3629c.m15536d(this, this.backCallback);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@NotNull KeyEvent event) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (event.getKeyCode() == 4 && this.properties.getDismissOnBackPress()) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(event);
            }
            if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(event, this);
                }
                return true;
            }
            if (event.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(event) && !event.isCanceled()) {
                Function0<Unit> function0 = this.onDismissRequest;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }

    /* renamed from: e */
    public final void m15519e() {
        if (Build.VERSION.SDK_INT >= 33) {
            C3629c.m15537e(this, this.backCallback);
        }
        this.backCallback = null;
    }

    /* renamed from: f */
    public final void m15520f() {
        int[] iArr = this.locationOnScreen;
        int i14 = iArr[0];
        int i15 = iArr[1];
        this.composeView.getLocationOnScreen(iArr);
        int[] iArr2 = this.locationOnScreen;
        if (i14 == iArr2[0] && i15 == iArr2[1]) {
            return;
        }
        m15525k();
    }

    /* renamed from: g */
    public final void m15521g(@NotNull AbstractC3050c parent, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.canCalculatePosition.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: getParams$ui_release, reason: from getter */
    public final WindowManager.LayoutParams getParams() {
        return this.params;
    }

    @NotNull
    public final EnumC42771t getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C42769r m279801getPopupContentSizebOM6tXw() {
        return (C42769r) this.popupContentSize.getValue();
    }

    @NotNull
    public final InterfaceC3639m getPositionProvider() {
        return this.positionProvider;
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    @NotNull
    public final String getTestTag() {
        return this.testTag;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3470g3
    public /* bridge */ /* synthetic */ View getViewRoot() {
        return super.getViewRoot();
    }

    /* renamed from: h */
    public final void m15522h() {
        this.windowManager.addView(this, this.params);
    }

    /* renamed from: i */
    public final void m15523i(EnumC42771t layoutDirection) {
        int i14 = C3623e.f20134a[layoutDirection.ordinal()];
        int i15 = 1;
        if (i14 == 1) {
            i15 = 0;
        } else if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i15);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void internalOnLayout$ui_release(boolean changed, int left, int top, int right, int bottom) {
        View childAt;
        super.internalOnLayout$ui_release(changed, left, top, right, bottom);
        if (this.properties.getUsePlatformDefaultWidth() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.params.width = childAt.getMeasuredWidth();
        this.params.height = childAt.getMeasuredHeight();
        this.popupLayoutHelper.mo15554a(this.windowManager, this, this.params);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView
    public void internalOnMeasure$ui_release(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.properties.getUsePlatformDefaultWidth()) {
            super.internalOnMeasure$ui_release(widthMeasureSpec, heightMeasureSpec);
        } else {
            super.internalOnMeasure$ui_release(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
        }
    }

    /* renamed from: j */
    public final void m15524j(Function0<Unit> onDismissRequest, @NotNull C3640n properties, @NotNull String testTag, @NotNull EnumC42771t layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.testTag = testTag;
        m15527m(properties);
        m15523i(layoutDirection);
    }

    /* renamed from: k */
    public final void m15525k() {
        InterfaceC3348w parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.isAttached()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jMo14052b = parentLayoutCoordinates.mo14052b();
            long jM14162g = C3350x.m14162g(parentLayoutCoordinates);
            C42767p c42767pM134838a = C42768q.m134838a(C42766o.m134819a(Math.round(C21061g.m61896m(jM14162g)), Math.round(C21061g.m61897n(jM14162g))), jMo14052b);
            if (Intrinsics.m123810e(c42767pM134838a, this.parentBounds)) {
                return;
            }
            this.parentBounds = c42767pM134838a;
            m15528n();
        }
    }

    /* renamed from: l */
    public final void m15526l(@NotNull InterfaceC3348w parentLayoutCoordinates) {
        setParentLayoutCoordinates(parentLayoutCoordinates);
        m15525k();
    }

    /* renamed from: m */
    public final void m15527m(C3640n properties) {
        if (Intrinsics.m123810e(this.properties, properties)) {
            return;
        }
        if (properties.getUsePlatformDefaultWidth() && !this.properties.getUsePlatformDefaultWidth()) {
            WindowManager.LayoutParams layoutParams = this.params;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.properties = properties;
        this.params.flags = AndroidPopup_androidKt.m15499i(properties, AndroidPopup_androidKt.m15500j(this.composeView));
        this.popupLayoutHelper.mo15554a(this.windowManager, this, this.params);
    }

    /* renamed from: n */
    public final void m15528n() {
        C42769r c42769rM279801getPopupContentSizebOM6tXw;
        C42767p c42767p = this.parentBounds;
        if (c42767p == null || (c42769rM279801getPopupContentSizebOM6tXw = m279801getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long packedValue = c42769rM279801getPopupContentSizebOM6tXw.getPackedValue();
        Rect rect = this.previousWindowVisibleFrame;
        this.popupLayoutHelper.mo15556c(this.composeView, rect);
        C42767p c42767pM15501k = AndroidPopup_androidKt.m15501k(rect);
        long jM134851a = C42770s.m134851a(c42767pM15501k.m134834l(), c42767pM15501k.m134828f());
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.f160327d = C42765n.INSTANCE.m134818a();
        this.snapshotStateObserver.m265940o(this, f20110z, new C3626h(longRef, this, c42767p, jM134851a, packedValue));
        this.params.x = C42765n.m134810j(longRef.f160327d);
        this.params.y = C42765n.m134811k(longRef.f160327d);
        if (this.properties.getExcludeFromSystemGesture()) {
            this.popupLayoutHelper.mo15555b(this, C42769r.m134846g(jM134851a), C42769r.m134845f(jM134851a));
        }
        this.popupLayoutHelper.mo15554a(this.windowManager, this, this.params);
    }

    @Override // androidx.compose.p019ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.snapshotStateObserver.m265944s();
        m15518d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.snapshotStateObserver.m265945t();
        this.snapshotStateObserver.m265935j();
        m15519e();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.properties.getDismissOnClickOutside()) {
            return super.onTouchEvent(event);
        }
        if (event != null && event.getAction() == 0 && (event.getX() < 0.0f || event.getX() >= getWidth() || event.getY() < 0.0f || event.getY() >= getHeight())) {
            Function0<Unit> function0 = this.onDismissRequest;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (event == null || event.getAction() != 4) {
            return super.onTouchEvent(event);
        }
        Function0<Unit> function02 = this.onDismissRequest;
        if (function02 != null) {
            function02.invoke();
        }
        return true;
    }

    public final void setParentLayoutDirection(@NotNull EnumC42771t enumC42771t) {
        this.parentLayoutDirection = enumC42771t;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m279802setPopupContentSizefhxjrPA(C42769r c42769r) {
        this.popupContentSize.setValue(c42769r);
    }

    public final void setPositionProvider(@NotNull InterfaceC3639m interfaceC3639m) {
        this.positionProvider = interfaceC3639m;
    }

    public final void setTestTag(@NotNull String str) {
        this.testTag = str;
    }

    public PopupLayout(Function0<Unit> function0, @NotNull C3640n c3640n, @NotNull String str, @NotNull View view, @NotNull InterfaceC42755d interfaceC42755d, @NotNull InterfaceC3639m interfaceC3639m, @NotNull UUID uuid, @NotNull InterfaceC3636j interfaceC3636j) {
        super(view.getContext(), null, 0, 6, null);
        this.onDismissRequest = function0;
        this.properties = c3640n;
        this.testTag = str;
        this.composeView = view;
        this.popupLayoutHelper = interfaceC3636j;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = m15516b();
        this.positionProvider = interfaceC3639m;
        this.parentLayoutDirection = EnumC42771t.Ltr;
        this.popupContentSize = C53513x2.m167685f(null, null, 2, null);
        this.parentLayoutCoordinates = C53513x2.m167685f(null, null, 2, null);
        this.canCalculatePosition = C53493s2.m167617d(new C3624f());
        float fM134762p = C42759h.m134762p(8);
        this.maxSupportedElevation = fM134762p;
        this.previousWindowVisibleFrame = new Rect();
        this.snapshotStateObserver = new C84471z(new C3625g());
        setId(R.id.content);
        C90393j1.m18708b(this, C90393j1.m18707a(view));
        C90394k1.m18713b(this, C90394k1.m18712a(view));
        C90395a.m22834b(this, C90395a.m22833a(view));
        setTag(C3067R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(interfaceC42755d.mo6765w1(fM134762p));
        setOutlineProvider(new C3619a());
        this.content = C53513x2.m167685f(C3631e.f20149a.m15539a(), null, 2, null);
        this.locationOnScreen = new int[2];
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3470g3
    @NotNull
    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int layoutDirection) {
    }
}

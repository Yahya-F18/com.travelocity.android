package androidx.compose.p019ui.node;

import android.view.View;
import androidx.compose.p019ui.focus.InterfaceC3133p;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3301d1;
import androidx.compose.p019ui.modifier.C3360e;
import androidx.compose.p019ui.platform.InterfaceC3438a1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.platform.InterfaceC3469g2;
import androidx.compose.p019ui.platform.InterfaceC3471h;
import androidx.compose.p019ui.platform.InterfaceC3485j3;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.p019ui.platform.InterfaceC3528s2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC7402n;
import kotlin.InterfaceC7400m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p003a1.C0100i;
import p003a1.InterfaceC0095d;
import p050c1.InterfaceC7330c;
import p166d2.C21176s0;
import p257g1.C28691c;
import p367k1.InterfaceC38595a;
import p395l1.InterfaceC42629b;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.InterfaceC45863j0;
import p421m1.InterfaceC45880u;
import p501p1.C59255c0;
import p501p1.C59311y0;
import p501p1.InterfaceC59307w0;

/* compiled from: Owner.kt */
@Metadata(m122959d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u0000 ±\u00012\u00020\u0001:\u0003\u0019²\u0001J5\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H&ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H&ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH&ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010 Jc\u0010-\u001a\u00020,28\u0010(\u001a4\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0015\u0012\u0013\u0018\u00010&¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\b0!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0)2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010&H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b1\u0010\u000eJ\u001b\u00105\u001a\u00020\b2\n\u00104\u001a\u000602j\u0002`3H'¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\b0)H&¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\bH&¢\u0006\u0004\b:\u00100J\u0017\u0010<\u001a\u00020\b2\u0006\u00107\u001a\u00020;H&¢\u0006\u0004\b<\u0010=J9\u0010D\u001a\u00020@2'\u0010C\u001a#\b\u0001\u0012\u0004\u0012\u00020>\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0?\u0012\u0006\u0012\u0004\u0018\u00010A0!¢\u0006\u0002\bBH¦@¢\u0006\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001a\u0010i\u001a\u00020e8gX§\u0004¢\u0006\f\u0012\u0004\bh\u00100\u001a\u0004\bf\u0010gR\u001c\u0010n\u001a\u0004\u0018\u00010j8gX§\u0004¢\u0006\f\u0012\u0004\bm\u00100\u001a\u0004\bk\u0010lR\u0014\u0010r\u001a\u00020o8&X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8&X¦\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0014\u0010~\u001a\u00020{8&X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u008b\u0001\u001a\u00030\u0087\u00018&X§\u0004¢\u0006\u000f\u0012\u0005\b\u008a\u0001\u00100\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R)\u0010\u0098\u0001\u001a\u00020\u00042\u0007\u0010\u0094\u0001\u001a\u00020\u00048&@gX¦\u000e¢\u0006\u000f\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0005\b\u0097\u0001\u0010\u001aR\u0018\u0010\u009c\u0001\u001a\u00030\u0099\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010 \u0001\u001a\u00030\u009d\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¨\u0001\u001a\u00030¥\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006³\u0001À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/m;", "Lm1/j0;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", "affectsLookahead", "forceRequest", "scheduleMeasureAndLayout", "", "k", "(Landroidx/compose/ui/node/LayoutNode;ZZZ)V", "n", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V", "node", Defaults.ABLY_VERSION_PARAM, "w", "Ld1/g;", "localPosition", "p", "(J)J", "positionInWindow", "j", "sendPointerUpdate", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V", "Ll2/b;", "constraints", "i", "(Landroidx/compose/ui/node/LayoutNode;J)V", "s", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/d0;", "Lkotlin/ParameterName;", "name", "canvas", "Lg1/c;", "parentLayer", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "explicitLayer", "Lp1/w0;", "h", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lg1/c;)Lp1/w0;", "y", "()V", "q", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "view", "d", "(Landroid/view/View;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "x", "(Lkotlin/jvm/functions/Function0;)V", "l", "Landroidx/compose/ui/node/m$b;", "g", "(Landroidx/compose/ui/node/m$b;)V", "Landroidx/compose/ui/platform/g2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "session", "u", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "root", "Lp1/c0;", "getSharedDrawScope", "()Lp1/c0;", "sharedDrawScope", "Lk1/a;", "getHapticFeedBack", "()Lk1/a;", "hapticFeedBack", "Ll1/b;", "getInputModeManager", "()Ll1/b;", "inputModeManager", "Landroidx/compose/ui/platform/a1;", "getClipboardManager", "()Landroidx/compose/ui/platform/a1;", "clipboardManager", "Landroidx/compose/ui/platform/h;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/h;", "accessibilityManager", "Landroidx/compose/ui/graphics/x0;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Landroidx/compose/ui/platform/s2;", "getTextToolbar", "()Landroidx/compose/ui/platform/s2;", "textToolbar", "La1/i;", "getAutofillTree", "()La1/i;", "getAutofillTree$annotations", "autofillTree", "La1/d;", "getAutofill", "()La1/d;", "getAutofill$annotations", "autofill", "Ll2/d;", "getDensity", "()Ll2/d;", "density", "Ld2/s0;", "getTextInputService", "()Ld2/s0;", "textInputService", "Landroidx/compose/ui/platform/p2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/p2;", "softwareKeyboardController", "Lm1/u;", "getPointerIconService", "()Lm1/u;", "pointerIconService", "Landroidx/compose/ui/focus/p;", "getFocusOwner", "()Landroidx/compose/ui/focus/p;", "focusOwner", "Landroidx/compose/ui/platform/j3;", "getWindowInfo", "()Landroidx/compose/ui/platform/j3;", "windowInfo", "Lc2/m$b;", "getFontLoader", "()Lc2/m$b;", "getFontLoader$annotations", "fontLoader", "Lc2/n$b;", "getFontFamilyResolver", "()Lc2/n$b;", "fontFamilyResolver", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "<set-?>", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "showLayoutBounds", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "viewConfiguration", "Lp1/y0;", "getSnapshotObserver", "()Lp1/y0;", "snapshotObserver", "Landroidx/compose/ui/modifier/e;", "getModifierLocalManager", "()Landroidx/compose/ui/modifier/e;", "modifierLocalManager", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/compose/ui/layout/c1$a;", "getPlacementScope", "()Landroidx/compose/ui/layout/c1$a;", "placementScope", "Lc1/c;", "getDragAndDropManager", "()Lc1/c;", "dragAndDropManager", "d0", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.node.m */
/* loaded from: classes.dex */
public interface InterfaceC3387m extends InterfaceC45863j0 {

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f19236a;

    /* compiled from: Owner.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/node/m$a;", "", "<init>", "()V", "", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "setEnableExtraAssertions", "(Z)V", "enableExtraAssertions", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.m$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f19236a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        public static boolean enableExtraAssertions;

        /* renamed from: a */
        public final boolean m14716a() {
            return enableExtraAssertions;
        }
    }

    /* compiled from: Owner.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/m$b;", "", "", "l", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.m$b */
    public interface b {
        /* renamed from: l */
        void mo14291l();
    }

    /* renamed from: b */
    static /* synthetic */ void m14693b(InterfaceC3387m interfaceC3387m, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        interfaceC3387m.mo14698a(z14);
    }

    /* renamed from: e */
    static /* synthetic */ void m14694e(InterfaceC3387m interfaceC3387m, LayoutNode layoutNode, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        interfaceC3387m.mo14710s(layoutNode, z14);
    }

    /* renamed from: o */
    static /* synthetic */ void m14695o(InterfaceC3387m interfaceC3387m, LayoutNode layoutNode, boolean z14, boolean z15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        interfaceC3387m.mo14707n(layoutNode, z14, z15);
    }

    /* renamed from: t */
    static /* synthetic */ InterfaceC59307w0 m14696t(InterfaceC3387m interfaceC3387m, Function2 function2, Function0 function0, C28691c c28691c, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i14 & 4) != 0) {
            c28691c = null;
        }
        return interfaceC3387m.mo14702h(function2, function0, c28691c);
    }

    /* renamed from: z */
    static /* synthetic */ void m14697z(InterfaceC3387m interfaceC3387m, LayoutNode layoutNode, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        if ((i14 & 8) != 0) {
            z16 = true;
        }
        interfaceC3387m.mo14705k(layoutNode, z14, z15, z16);
    }

    /* renamed from: a */
    void mo14698a(boolean sendPointerUpdate);

    /* renamed from: c */
    void mo14699c(@NotNull LayoutNode layoutNode);

    /* renamed from: d */
    void mo14700d(@NotNull View view);

    /* renamed from: g */
    void mo14701g(@NotNull b listener);

    @NotNull
    InterfaceC3471h getAccessibilityManager();

    InterfaceC0095d getAutofill();

    @NotNull
    C0100i getAutofillTree();

    @NotNull
    InterfaceC3438a1 getClipboardManager();

    @NotNull
    CoroutineContext getCoroutineContext();

    @NotNull
    InterfaceC42755d getDensity();

    @NotNull
    InterfaceC7330c getDragAndDropManager();

    @NotNull
    InterfaceC3133p getFocusOwner();

    @NotNull
    AbstractC7402n.b getFontFamilyResolver();

    @NotNull
    InterfaceC7400m.b getFontLoader();

    @NotNull
    InterfaceC3241x0 getGraphicsContext();

    @NotNull
    InterfaceC38595a getHapticFeedBack();

    @NotNull
    InterfaceC42629b getInputModeManager();

    @NotNull
    EnumC42771t getLayoutDirection();

    @NotNull
    C3360e getModifierLocalManager();

    @NotNull
    default AbstractC3298c1.a getPlacementScope() {
        return C3301d1.m14030b(this);
    }

    @NotNull
    InterfaceC45880u getPointerIconService();

    @NotNull
    LayoutNode getRoot();

    @NotNull
    C59255c0 getSharedDrawScope();

    boolean getShowLayoutBounds();

    @NotNull
    C59311y0 getSnapshotObserver();

    @NotNull
    InterfaceC3514p2 getSoftwareKeyboardController();

    @NotNull
    C21176s0 getTextInputService();

    @NotNull
    InterfaceC3528s2 getTextToolbar();

    @NotNull
    InterfaceC3450c3 getViewConfiguration();

    @NotNull
    InterfaceC3485j3 getWindowInfo();

    @NotNull
    /* renamed from: h */
    InterfaceC59307w0 mo14702h(@NotNull Function2<? super InterfaceC3162d0, ? super C28691c, Unit> drawBlock, @NotNull Function0<Unit> invalidateParentLayer, C28691c explicitLayer);

    /* renamed from: i */
    void mo14703i(@NotNull LayoutNode layoutNode, long constraints);

    /* renamed from: j */
    long mo14704j(long positionInWindow);

    /* renamed from: k */
    void mo14705k(@NotNull LayoutNode layoutNode, boolean affectsLookahead, boolean forceRequest, boolean scheduleMeasureAndLayout);

    /* renamed from: l */
    void mo14706l();

    /* renamed from: n */
    void mo14707n(@NotNull LayoutNode layoutNode, boolean affectsLookahead, boolean forceRequest);

    /* renamed from: p */
    long mo14708p(long localPosition);

    /* renamed from: q */
    void mo14709q(@NotNull LayoutNode layoutNode);

    /* renamed from: s */
    void mo14710s(@NotNull LayoutNode layoutNode, boolean affectsLookahead);

    void setShowLayoutBounds(boolean z14);

    /* renamed from: u */
    Object mo14711u(@NotNull Function2<? super InterfaceC3469g2, ? super Continuation<?>, ? extends Object> function2, @NotNull Continuation<?> continuation);

    /* renamed from: v */
    void mo14712v(@NotNull LayoutNode node);

    /* renamed from: w */
    void mo14713w(@NotNull LayoutNode node);

    /* renamed from: x */
    void mo14714x(@NotNull Function0<Unit> listener);

    /* renamed from: y */
    void mo14715y();
}

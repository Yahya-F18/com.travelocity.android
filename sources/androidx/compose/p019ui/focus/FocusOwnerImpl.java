package androidx.compose.p019ui.focus;

import android.view.KeyEvent;
import androidx.collection.C1758i0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.InterfaceC3260j;
import androidx.compose.p019ui.input.rotary.InterfaceC3270b;
import androidx.compose.p019ui.input.rotary.RotaryScrollEvent;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.EnumC42771t;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59293p0;
import p501p1.InterfaceC59266g;

/* compiled from: FocusOwnerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B¬\u0001\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012:\u0010\u000e\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u0016\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ2\u0010!\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$J:\u0010(\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u000b2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J(\u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\r2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u00020&H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00042\u0006\u00105\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00042\u0006\u00105\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0011\u0010>\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H\u0002¢\u0006\u0004\b@\u0010\u001bJ\u0015\u0010C\u001a\u0004\u0018\u00010B*\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u001a\u0010E\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0002ø\u0001\u0000¢\u0006\u0004\bE\u00100RH\u0010\u000e\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010FR/\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010JR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010JR\"\u0010P\u001a\u00020&8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u00107R\u0014\u0010S\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010RR\u001a\u0010W\u001a\u00020T8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010U\u001a\u0004\bG\u0010VR\u001a\u0010\\\u001a\u00020X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010^R\u0014\u0010c\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006d"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Landroidx/compose/ui/focus/p;", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "onRequestApplyChangesListener", "Lkotlin/Function2;", "Landroidx/compose/ui/focus/e;", "Lkotlin/ParameterName;", "name", "focusDirection", "Ld1/i;", "previouslyFocusedRect", "", "onRequestFocusForOwner", "onMoveFocusInterop", "onClearFocusForOwner", "onFocusRectInterop", "Ll2/t;", "onLayoutDirection", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "q", "(Landroidx/compose/ui/focus/e;Ld1/i;)Z", Defaults.ABLY_VERSION_PARAM, "(ILd1/i;)Z", "o", "()V", "force", "p", "(Z)V", "refreshFocusEvents", "clearOwnerFocus", "g", "(ZZZI)Z", "i", "(I)Z", "focusedRect", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILd1/i;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "Landroidx/compose/ui/input/key/c;", "keyEvent", "onFocusedItem", "k", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "d", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/input/rotary/d;", "event", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/input/rotary/d;)Z", "node", "j", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/focus/g;", "h", "(Landroidx/compose/ui/focus/g;)V", "Landroidx/compose/ui/focus/u;", "m", "(Landroidx/compose/ui/focus/u;)V", "n", "()Ld1/i;", "t", "Lp1/g;", "Landroidx/compose/ui/Modifier$a;", "u", "(Lp1/g;)Landroidx/compose/ui/Modifier$a;", "w", "Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "e", "Landroidx/compose/ui/focus/FocusTargetNode;", "s", "()Landroidx/compose/ui/focus/FocusTargetNode;", "setRootFocusNode$ui_release", "rootFocusNode", "Landroidx/compose/ui/focus/l;", "Landroidx/compose/ui/focus/l;", "focusInvalidationManager", "Landroidx/compose/ui/focus/k0;", "Landroidx/compose/ui/focus/k0;", "()Landroidx/compose/ui/focus/k0;", "focusTransactionManager", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/collection/i0;", "Landroidx/collection/i0;", "keysCurrentlyDown", "Landroidx/compose/ui/focus/f0;", "l", "()Landroidx/compose/ui/focus/f0;", "rootState", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class FocusOwnerImpl implements InterfaceC3133p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<C3111e, C21063i, Boolean> onRequestFocusForOwner;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<C3111e, Boolean> onMoveFocusInterop;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onClearFocusForOwner;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<C21063i> onFocusRectInterop;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<EnumC42771t> onLayoutDirection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C3125l focusInvalidationManager;

    /* renamed from: j, reason: from kotlin metadata */
    public C1758i0 keysCurrentlyDown;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public FocusTargetNode rootFocusNode = new FocusTargetNode();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3124k0 focusTransactionManager = new C3124k0();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Modifier modifier = C3138t.m13085a(Modifier.INSTANCE, C3098e.f17938d).then(new ModifierNodeElement<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public int hashCode() {
            return this.this$0.getRootFocusNode().hashCode();
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void inspectableProperties(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("RootFocusTarget");
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
            return super.then(modifier);
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void update(@NotNull FocusTargetNode node) {
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        @NotNull
        /* renamed from: create */
        public FocusTargetNode getNode() {
            return this.this$0.getRootFocusNode();
        }
    });

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$a */
    public /* synthetic */ class C3094a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17933a;

        static {
            int[] iArr = new int[EnumC3105b.values().length];
            try {
                iArr[EnumC3105b.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3105b.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3105b.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3105b.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17933a = iArr;
        }
    }

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$b */
    public static final class C3095b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C3095b f17934d = new C3095b();

        public C3095b() {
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

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$c */
    public /* synthetic */ class C3096c extends FunctionReferenceImpl implements Function0<Unit> {
        public C3096c(Object obj) {
            super(0, obj, FocusOwnerImpl.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((FocusOwnerImpl) this.receiver).m12904t();
        }
    }

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$d */
    public static final class C3097d extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ FocusTargetNode f17935d;

        /* renamed from: e */
        public final /* synthetic */ FocusOwnerImpl f17936e;

        /* renamed from: f */
        public final /* synthetic */ Function1<FocusTargetNode, Boolean> f17937f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3097d(FocusTargetNode focusTargetNode, FocusOwnerImpl focusOwnerImpl, Function1<? super FocusTargetNode, Boolean> function1) {
            super(1);
            this.f17935d = focusTargetNode;
            this.f17936e = focusOwnerImpl;
            this.f17937f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
            boolean zBooleanValue;
            if (Intrinsics.m123810e(focusTargetNode, this.f17935d)) {
                zBooleanValue = false;
            } else {
                if (Intrinsics.m123810e(focusTargetNode, this.f17936e.getRootFocusNode())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = this.f17937f.invoke(focusTargetNode).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/focus/r;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/r;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$e */
    public static final class C3098e extends Lambda implements Function1<InterfaceC3136r, Unit> {

        /* renamed from: d */
        public static final C3098e f17938d = new C3098e();

        public C3098e() {
            super(1);
        }

        /* renamed from: a */
        public final void m12909a(@NotNull InterfaceC3136r interfaceC3136r) {
            interfaceC3136r.mo13073r(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3136r interfaceC3136r) {
            m12909a(interfaceC3136r);
            return Unit.f159932a;
        }
    }

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$f */
    public static final class C3099f extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<Boolean> f17939d;

        /* renamed from: e */
        public final /* synthetic */ int f17940e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3099f(Ref.ObjectRef<Boolean> objectRef, int i14) {
            super(1);
            this.f17939d = objectRef;
            this.f17940e = i14;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
            this.f17939d.f160328d = C3126l0.m13019l(focusTargetNode, this.f17940e);
            Boolean bool = this.f17939d.f160328d;
            return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        }
    }

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.focus.FocusOwnerImpl$g */
    public static final class C3100g extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ int f17941d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3100g(int i14) {
            super(1);
            this.f17941d = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull FocusTargetNode focusTargetNode) {
            Boolean boolM13019l = C3126l0.m13019l(focusTargetNode, this.f17941d);
            return Boolean.valueOf(boolM13019l != null ? boolM13019l.booleanValue() : false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FocusOwnerImpl(@NotNull Function1<? super Function0<Unit>, Unit> function1, @NotNull Function2<? super C3111e, ? super C21063i, Boolean> function2, @NotNull Function1<? super C3111e, Boolean> function12, @NotNull Function0<Unit> function0, @NotNull Function0<C21063i> function02, @NotNull Function0<? extends EnumC42771t> function03) {
        this.onRequestFocusForOwner = function2;
        this.onMoveFocusInterop = function12;
        this.onClearFocusForOwner = function0;
        this.onFocusRectInterop = function02;
        this.onLayoutDirection = function03;
        this.focusInvalidationManager = new C3125l(function1, new C3096c(this));
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: a */
    public Boolean mo12888a(int focusDirection, C21063i focusedRect, @NotNull Function1<? super FocusTargetNode, Boolean> onFound) {
        FocusTargetNode focusTargetNodeM13025b = C3128m0.m13025b(this.rootFocusNode);
        if (focusTargetNodeM13025b != null) {
            C3143y c3143yM13024a = C3128m0.m13024a(focusTargetNodeM13025b, focusDirection, this.onLayoutDirection.invoke());
            C3143y.Companion companion = C3143y.INSTANCE;
            if (Intrinsics.m123810e(c3143yM13024a, companion.m13097b())) {
                return null;
            }
            if (!Intrinsics.m123810e(c3143yM13024a, companion.m13098c())) {
                return Boolean.valueOf(c3143yM13024a.m13091c(onFound));
            }
        } else {
            focusTargetNodeM13025b = null;
        }
        return C3128m0.m13028e(this.rootFocusNode, focusDirection, this.onLayoutDirection.invoke(), focusedRect, new C3097d(focusTargetNodeM13025b, this, onFound));
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    @NotNull
    /* renamed from: b, reason: from getter */
    public C3124k0 getFocusTransactionManager() {
        return this.focusTransactionManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: d */
    public boolean mo12890d(@NotNull KeyEvent keyEvent) {
        InterfaceC3260j interfaceC3260j;
        int size;
        C59285m0 nodes;
        AbstractC59275j abstractC59275jM185265g;
        C59285m0 nodes2;
        if (this.focusInvalidationManager.m13002b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNodeM13025b = C3128m0.m13025b(this.rootFocusNode);
        if (focusTargetNodeM13025b != null) {
            int iM185387a = C59293p0.m185387a(131072);
            if (!focusTargetNodeM13025b.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.AbstractC3066a node = focusTargetNodeM13025b.getNode();
            LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNodeM13025b);
            loop0: while (true) {
                if (layoutNodeM185271m == null) {
                    abstractC59275jM185265g = 0;
                    break;
                }
                if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iM185387a) != 0) {
                            C59138b c59138b = null;
                            abstractC59275jM185265g = node;
                            while (abstractC59275jM185265g != 0) {
                                if (abstractC59275jM185265g instanceof InterfaceC3260j) {
                                    break loop0;
                                }
                                if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                    Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                    int i14 = 0;
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM185387a) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                abstractC59275jM185265g = delegate;
                                            } else {
                                                if (c59138b == null) {
                                                    c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                }
                                                if (abstractC59275jM185265g != 0) {
                                                    c59138b.m185067c(abstractC59275jM185265g);
                                                    abstractC59275jM185265g = 0;
                                                }
                                                c59138b.m185067c(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        abstractC59275jM185265g = abstractC59275jM185265g;
                                    }
                                    if (i14 == 1) {
                                    }
                                }
                                abstractC59275jM185265g = C59269h.m185265g(c59138b);
                            }
                        }
                        node = node.getParent();
                    }
                }
                layoutNodeM185271m = layoutNodeM185271m.m14301q0();
                node = (layoutNodeM185271m == null || (nodes2 = layoutNodeM185271m.getNodes()) == null) ? null : nodes2.getTail();
            }
            interfaceC3260j = (InterfaceC3260j) abstractC59275jM185265g;
        } else {
            interfaceC3260j = null;
        }
        if (interfaceC3260j != null) {
            int iM185387a2 = C59293p0.m185387a(131072);
            if (!interfaceC3260j.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.AbstractC3066a parent = interfaceC3260j.getNode().getParent();
            LayoutNode layoutNodeM185271m2 = C59269h.m185271m(interfaceC3260j);
            ArrayList arrayList = null;
            while (layoutNodeM185271m2 != null) {
                if ((layoutNodeM185271m2.getNodes().getHead().getAggregateChildKindSet() & iM185387a2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iM185387a2) != 0) {
                            Modifier.AbstractC3066a abstractC3066aM185265g = parent;
                            C59138b c59138b2 = null;
                            while (abstractC3066aM185265g != null) {
                                if (abstractC3066aM185265g instanceof InterfaceC3260j) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC3066aM185265g);
                                } else if ((abstractC3066aM185265g.getKindSet() & iM185387a2) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                    int i15 = 0;
                                    for (Modifier.AbstractC3066a delegate2 = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iM185387a2) != 0) {
                                            i15++;
                                            if (i15 == 1) {
                                                abstractC3066aM185265g = delegate2;
                                            } else {
                                                if (c59138b2 == null) {
                                                    c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                }
                                                if (abstractC3066aM185265g != null) {
                                                    c59138b2.m185067c(abstractC3066aM185265g);
                                                    abstractC3066aM185265g = null;
                                                }
                                                c59138b2.m185067c(delegate2);
                                            }
                                        }
                                    }
                                    if (i15 == 1) {
                                    }
                                }
                                abstractC3066aM185265g = C59269h.m185265g(c59138b2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                layoutNodeM185271m2 = layoutNodeM185271m2.m14301q0();
                parent = (layoutNodeM185271m2 == null || (nodes = layoutNodeM185271m2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i16 = size - 1;
                    if (((InterfaceC3260j) arrayList.get(size)).mo13777v(keyEvent)) {
                        return true;
                    }
                    if (i16 < 0) {
                        break;
                    }
                    size = i16;
                }
            }
            AbstractC59275j node2 = interfaceC3260j.getNode();
            C59138b c59138b3 = null;
            while (node2 != 0) {
                if (node2 instanceof InterfaceC3260j) {
                    if (((InterfaceC3260j) node2).mo13777v(keyEvent)) {
                        return true;
                    }
                } else if ((node2.getKindSet() & iM185387a2) != 0 && (node2 instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate3 = node2.getDelegate();
                    int i17 = 0;
                    node2 = node2;
                    while (delegate3 != null) {
                        if ((delegate3.getKindSet() & iM185387a2) != 0) {
                            i17++;
                            if (i17 == 1) {
                                node2 = delegate3;
                            } else {
                                if (c59138b3 == null) {
                                    c59138b3 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (node2 != 0) {
                                    c59138b3.m185067c(node2);
                                    node2 = 0;
                                }
                                c59138b3.m185067c(delegate3);
                            }
                        }
                        delegate3 = delegate3.getChild();
                        node2 = node2;
                    }
                    if (i17 == 1) {
                    }
                }
                node2 = C59269h.m185265g(c59138b3);
            }
            AbstractC59275j node3 = interfaceC3260j.getNode();
            C59138b c59138b4 = null;
            while (node3 != 0) {
                if (node3 instanceof InterfaceC3260j) {
                    if (((InterfaceC3260j) node3).mo13776M(keyEvent)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iM185387a2) != 0 && (node3 instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate4 = node3.getDelegate();
                    int i18 = 0;
                    node3 = node3;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iM185387a2) != 0) {
                            i18++;
                            if (i18 == 1) {
                                node3 = delegate4;
                            } else {
                                if (c59138b4 == null) {
                                    c59138b4 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (node3 != 0) {
                                    c59138b4.m185067c(node3);
                                    node3 = 0;
                                }
                                c59138b4.m185067c(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                    }
                    if (i18 == 1) {
                    }
                }
                node3 = C59269h.m185265g(c59138b4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    if (((InterfaceC3260j) arrayList.get(i19)).mo13776M(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: f */
    public boolean mo12891f(@NotNull RotaryScrollEvent event) {
        InterfaceC3270b interfaceC3270b;
        int size;
        C59285m0 nodes;
        AbstractC59275j abstractC59275jM185265g;
        C59285m0 nodes2;
        if (this.focusInvalidationManager.m13002b()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        FocusTargetNode focusTargetNodeM13025b = C3128m0.m13025b(this.rootFocusNode);
        if (focusTargetNodeM13025b != null) {
            int iM185387a = C59293p0.m185387a(Http2.INITIAL_MAX_FRAME_SIZE);
            if (!focusTargetNodeM13025b.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.AbstractC3066a node = focusTargetNodeM13025b.getNode();
            LayoutNode layoutNodeM185271m = C59269h.m185271m(focusTargetNodeM13025b);
            loop0: while (true) {
                if (layoutNodeM185271m == null) {
                    abstractC59275jM185265g = 0;
                    break;
                }
                if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iM185387a) != 0) {
                            C59138b c59138b = null;
                            abstractC59275jM185265g = node;
                            while (abstractC59275jM185265g != 0) {
                                if (abstractC59275jM185265g instanceof InterfaceC3270b) {
                                    break loop0;
                                }
                                if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                    Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                    int i14 = 0;
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM185387a) != 0) {
                                            i14++;
                                            if (i14 == 1) {
                                                abstractC59275jM185265g = delegate;
                                            } else {
                                                if (c59138b == null) {
                                                    c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                }
                                                if (abstractC59275jM185265g != 0) {
                                                    c59138b.m185067c(abstractC59275jM185265g);
                                                    abstractC59275jM185265g = 0;
                                                }
                                                c59138b.m185067c(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        abstractC59275jM185265g = abstractC59275jM185265g;
                                    }
                                    if (i14 == 1) {
                                    }
                                }
                                abstractC59275jM185265g = C59269h.m185265g(c59138b);
                            }
                        }
                        node = node.getParent();
                    }
                }
                layoutNodeM185271m = layoutNodeM185271m.m14301q0();
                node = (layoutNodeM185271m == null || (nodes2 = layoutNodeM185271m.getNodes()) == null) ? null : nodes2.getTail();
            }
            interfaceC3270b = (InterfaceC3270b) abstractC59275jM185265g;
        } else {
            interfaceC3270b = null;
        }
        if (interfaceC3270b != null) {
            int iM185387a2 = C59293p0.m185387a(Http2.INITIAL_MAX_FRAME_SIZE);
            if (!interfaceC3270b.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.AbstractC3066a parent = interfaceC3270b.getNode().getParent();
            LayoutNode layoutNodeM185271m2 = C59269h.m185271m(interfaceC3270b);
            ArrayList arrayList = null;
            while (layoutNodeM185271m2 != null) {
                if ((layoutNodeM185271m2.getNodes().getHead().getAggregateChildKindSet() & iM185387a2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iM185387a2) != 0) {
                            Modifier.AbstractC3066a abstractC3066aM185265g = parent;
                            C59138b c59138b2 = null;
                            while (abstractC3066aM185265g != null) {
                                if (abstractC3066aM185265g instanceof InterfaceC3270b) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC3066aM185265g);
                                } else if ((abstractC3066aM185265g.getKindSet() & iM185387a2) != 0 && (abstractC3066aM185265g instanceof AbstractC59275j)) {
                                    int i15 = 0;
                                    for (Modifier.AbstractC3066a delegate2 = ((AbstractC59275j) abstractC3066aM185265g).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iM185387a2) != 0) {
                                            i15++;
                                            if (i15 == 1) {
                                                abstractC3066aM185265g = delegate2;
                                            } else {
                                                if (c59138b2 == null) {
                                                    c59138b2 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                                }
                                                if (abstractC3066aM185265g != null) {
                                                    c59138b2.m185067c(abstractC3066aM185265g);
                                                    abstractC3066aM185265g = null;
                                                }
                                                c59138b2.m185067c(delegate2);
                                            }
                                        }
                                    }
                                    if (i15 == 1) {
                                    }
                                }
                                abstractC3066aM185265g = C59269h.m185265g(c59138b2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                layoutNodeM185271m2 = layoutNodeM185271m2.m14301q0();
                parent = (layoutNodeM185271m2 == null || (nodes = layoutNodeM185271m2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i16 = size - 1;
                    if (((InterfaceC3270b) arrayList.get(size)).mo13882I0(event)) {
                        return true;
                    }
                    if (i16 < 0) {
                        break;
                    }
                    size = i16;
                }
            }
            AbstractC59275j node2 = interfaceC3270b.getNode();
            C59138b c59138b3 = null;
            while (node2 != 0) {
                if (node2 instanceof InterfaceC3270b) {
                    if (((InterfaceC3270b) node2).mo13882I0(event)) {
                        return true;
                    }
                } else if ((node2.getKindSet() & iM185387a2) != 0 && (node2 instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate3 = node2.getDelegate();
                    int i17 = 0;
                    node2 = node2;
                    while (delegate3 != null) {
                        if ((delegate3.getKindSet() & iM185387a2) != 0) {
                            i17++;
                            if (i17 == 1) {
                                node2 = delegate3;
                            } else {
                                if (c59138b3 == null) {
                                    c59138b3 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (node2 != 0) {
                                    c59138b3.m185067c(node2);
                                    node2 = 0;
                                }
                                c59138b3.m185067c(delegate3);
                            }
                        }
                        delegate3 = delegate3.getChild();
                        node2 = node2;
                    }
                    if (i17 == 1) {
                    }
                }
                node2 = C59269h.m185265g(c59138b3);
            }
            AbstractC59275j node3 = interfaceC3270b.getNode();
            C59138b c59138b4 = null;
            while (node3 != 0) {
                if (node3 instanceof InterfaceC3270b) {
                    if (((InterfaceC3270b) node3).mo13883m1(event)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iM185387a2) != 0 && (node3 instanceof AbstractC59275j)) {
                    Modifier.AbstractC3066a delegate4 = node3.getDelegate();
                    int i18 = 0;
                    node3 = node3;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iM185387a2) != 0) {
                            i18++;
                            if (i18 == 1) {
                                node3 = delegate4;
                            } else {
                                if (c59138b4 == null) {
                                    c59138b4 = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                }
                                if (node3 != 0) {
                                    c59138b4.m185067c(node3);
                                    node3 = 0;
                                }
                                c59138b4.m185067c(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                    }
                    if (i18 == 1) {
                    }
                }
                node3 = C59269h.m185265g(c59138b4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    if (((InterfaceC3270b) arrayList.get(i19)).mo13883m1(event)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: g */
    public boolean mo12892g(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection) {
        boolean zM13010c;
        C3124k0 focusTransactionManager = getFocusTransactionManager();
        C3095b c3095b = C3095b.f17934d;
        try {
            if (focusTransactionManager.ongoingTransaction) {
                focusTransactionManager.m12997g();
            }
            focusTransactionManager.m12996f();
            if (c3095b != null) {
                focusTransactionManager.cancellationListener.m185067c(c3095b);
            }
            if (!force) {
                int i14 = C3094a.f17933a[C3126l0.m13013f(this.rootFocusNode, focusDirection).ordinal()];
                zM13010c = (i14 == 1 || i14 == 2 || i14 == 3) ? false : C3126l0.m13010c(this.rootFocusNode, force, refreshFocusEvents);
            }
            if (zM13010c && clearOwnerFocus) {
                this.onClearFocusForOwner.invoke();
            }
            return zM13010c;
        } finally {
            focusTransactionManager.m12998h();
        }
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    @NotNull
    public Modifier getModifier() {
        return this.modifier;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: h */
    public void mo12893h(@NotNull InterfaceC3115g node) {
        this.focusInvalidationManager.m13005e(node);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Boolean] */
    @Override // androidx.compose.p019ui.focus.InterfaceC3127m
    /* renamed from: i */
    public boolean mo12894i(int focusDirection) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = Boolean.FALSE;
        Boolean boolMo12888a = mo12888a(focusDirection, this.onFocusRectInterop.invoke(), new C3099f(objectRef, focusDirection));
        if (boolMo12888a == null || objectRef.f160328d == 0) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.m123810e(boolMo12888a, bool) && Intrinsics.m123810e(objectRef.f160328d, bool)) {
            return true;
        }
        return C3135q.m13066a(focusDirection) ? mo12892g(false, true, false, focusDirection) && m12906v(focusDirection, null) : this.onMoveFocusInterop.invoke(C3111e.m12950i(focusDirection)).booleanValue();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: j */
    public void mo12895j(@NotNull FocusTargetNode node) {
        this.focusInvalidationManager.m13007g(node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v14, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v15, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v19, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo12896k(@org.jetbrains.annotations.NotNull android.view.KeyEvent r17, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<java.lang.Boolean> r18) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.FocusOwnerImpl.mo12896k(android.view.KeyEvent, kotlin.jvm.functions.Function0):boolean");
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    @NotNull
    /* renamed from: l */
    public InterfaceC3114f0 mo12897l() {
        return this.rootFocusNode.m12922O1();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: m */
    public void mo12898m(@NotNull InterfaceC3139u node) {
        this.focusInvalidationManager.m13006f(node);
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: n */
    public C21063i mo12899n() {
        FocusTargetNode focusTargetNodeM13025b = C3128m0.m13025b(this.rootFocusNode);
        if (focusTargetNodeM13025b != null) {
            return C3128m0.m13027d(focusTargetNodeM13025b);
        }
        return null;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: o */
    public void mo12900o() {
        C3124k0 focusTransactionManager = getFocusTransactionManager();
        if (focusTransactionManager.ongoingTransaction) {
            C3126l0.m13010c(this.rootFocusNode, true, true);
            return;
        }
        try {
            focusTransactionManager.m12996f();
            C3126l0.m13010c(this.rootFocusNode, true, true);
        } finally {
            focusTransactionManager.m12998h();
        }
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3127m
    /* renamed from: p */
    public void mo12901p(boolean force) {
        mo12892g(force, true, true, C3111e.INSTANCE.m12959c());
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3133p
    /* renamed from: q */
    public boolean mo12902q(C3111e focusDirection, C21063i previouslyFocusedRect) {
        return this.onRequestFocusForOwner.invoke(focusDirection, previouslyFocusedRect).booleanValue();
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final FocusTargetNode getRootFocusNode() {
        return this.rootFocusNode;
    }

    /* renamed from: t */
    public final void m12904t() {
        if (this.rootFocusNode.m12922O1() == EnumC3116g0.Inactive) {
            this.onClearFocusForOwner.invoke();
        }
    }

    /* renamed from: u */
    public final Modifier.AbstractC3066a m12905u(InterfaceC59266g interfaceC59266g) {
        int iM185387a = C59293p0.m185387a(1024) | C59293p0.m185387a(Segment.SIZE);
        if (!interfaceC59266g.getNode().getIsAttached()) {
            C56809a.m177183b("visitLocalDescendants called on an unattached node");
        }
        Modifier.AbstractC3066a node = interfaceC59266g.getNode();
        Modifier.AbstractC3066a abstractC3066a = null;
        if ((node.getAggregateChildKindSet() & iM185387a) != 0) {
            for (Modifier.AbstractC3066a child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iM185387a) != 0) {
                    if ((C59293p0.m185387a(1024) & child.getKindSet()) != 0) {
                        return abstractC3066a;
                    }
                    abstractC3066a = child;
                }
            }
        }
        return abstractC3066a;
    }

    /* renamed from: v */
    public boolean m12906v(int focusDirection, C21063i previouslyFocusedRect) {
        Boolean boolMo12888a = mo12888a(focusDirection, previouslyFocusedRect, new C3100g(focusDirection));
        if (boolMo12888a != null) {
            return boolMo12888a.booleanValue();
        }
        return false;
    }

    /* renamed from: w */
    public final boolean m12907w(KeyEvent keyEvent) {
        long jM13823a = C3255e.m13823a(keyEvent);
        int iM13824b = C3255e.m13824b(keyEvent);
        C3254d.Companion companion = C3254d.INSTANCE;
        if (C3254d.m13819e(iM13824b, companion.m13820a())) {
            C1758i0 c1758i0 = this.keysCurrentlyDown;
            if (c1758i0 == null) {
                c1758i0 = new C1758i0(3);
                this.keysCurrentlyDown = c1758i0;
            }
            c1758i0.m6102l(jM13823a);
        } else if (C3254d.m13819e(iM13824b, companion.m13821b())) {
            C1758i0 c1758i02 = this.keysCurrentlyDown;
            if (c1758i02 == null || !c1758i02.m6263a(jM13823a)) {
                return false;
            }
            C1758i0 c1758i03 = this.keysCurrentlyDown;
            if (c1758i03 != null) {
                c1758i03.m6103m(jM13823a);
            }
        }
        return true;
    }
}

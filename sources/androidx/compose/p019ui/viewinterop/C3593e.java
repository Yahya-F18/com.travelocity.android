package androidx.compose.p019ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;
import p695w7.InterfaceC78944e;
import p723x0.C81232j;
import p723x0.InterfaceC81230h;

/* compiled from: AndroidView.android.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a^\u0010 \u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$\"(\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\b%8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m122960d2 = {"Landroid/view/View;", "T", "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "Landroidx/compose/ui/Modifier;", "modifier", "", "update", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "onReset", "onRelease", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "d", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "Ln0/i3;", "", "compositeKeyHash", "Ll2/d;", "density", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lw7/e;", "savedStateRegistryOwner", "Ll2/t;", "layoutDirection", "Ln0/r;", "compositionLocalMap", "g", "(Landroidx/compose/runtime/a;Landroidx/compose/ui/Modifier;ILl2/d;Landroidx/lifecycle/x;Lw7/e;Ll2/t;Ln0/r;)V", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "NoOpUpdate", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.viewinterop.e */
/* loaded from: classes.dex */
public final class C3593e {

    /* renamed from: a */
    @NotNull
    public static final Function1<View, Unit> f20003a = h.f20021d;

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.e$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Context, T> f20004d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f20005e;

        /* renamed from: f */
        public final /* synthetic */ Function1<T, Unit> f20006f;

        /* renamed from: g */
        public final /* synthetic */ int f20007g;

        /* renamed from: h */
        public final /* synthetic */ int f20008h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function12, int i14, int i15) {
            super(2);
            this.f20004d = function1;
            this.f20005e = modifier;
            this.f20006f = function12;
            this.f20007g = i14;
            this.f20008h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3593e.m15452a(this.f20004d, this.f20005e, this.f20006f, interfaceC3048a, C53512x1.m167679a(this.f20007g | 1), this.f20008h);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$b */
    public static final class b<T> extends Lambda implements Function2<LayoutNode, Function1<? super T, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final b f20009d = new b();

        public b() {
            super(2);
        }

        /* renamed from: a */
        public final void m15459a(@NotNull LayoutNode layoutNode, @NotNull Function1<? super T, Unit> function1) {
            C3593e.m15457f(layoutNode).setResetBlock(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Object obj) {
            m15459a(layoutNode, (Function1) obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$c */
    public static final class c<T> extends Lambda implements Function2<LayoutNode, Function1<? super T, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final c f20010d = new c();

        public c() {
            super(2);
        }

        /* renamed from: a */
        public final void m15460a(@NotNull LayoutNode layoutNode, @NotNull Function1<? super T, Unit> function1) {
            C3593e.m15457f(layoutNode).setUpdateBlock(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Object obj) {
            m15460a(layoutNode, (Function1) obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$d */
    public static final class d<T> extends Lambda implements Function2<LayoutNode, Function1<? super T, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final d f20011d = new d();

        public d() {
            super(2);
        }

        /* renamed from: a */
        public final void m15461a(@NotNull LayoutNode layoutNode, @NotNull Function1<? super T, Unit> function1) {
            C3593e.m15457f(layoutNode).setReleaseBlock(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Object obj) {
            m15461a(layoutNode, (Function1) obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$e */
    public static final class e<T> extends Lambda implements Function2<LayoutNode, Function1<? super T, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final e f20012d = new e();

        public e() {
            super(2);
        }

        /* renamed from: a */
        public final void m15462a(@NotNull LayoutNode layoutNode, @NotNull Function1<? super T, Unit> function1) {
            C3593e.m15457f(layoutNode).setUpdateBlock(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Object obj) {
            m15462a(layoutNode, (Function1) obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function1;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$f */
    public static final class f<T> extends Lambda implements Function2<LayoutNode, Function1<? super T, ? extends Unit>, Unit> {

        /* renamed from: d */
        public static final f f20013d = new f();

        public f() {
            super(2);
        }

        /* renamed from: a */
        public final void m15463a(@NotNull LayoutNode layoutNode, @NotNull Function1<? super T, Unit> function1) {
            C3593e.m15457f(layoutNode).setReleaseBlock(function1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Object obj) {
            m15463a(layoutNode, (Function1) obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.e$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Context, T> f20014d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f20015e;

        /* renamed from: f */
        public final /* synthetic */ Function1<T, Unit> f20016f;

        /* renamed from: g */
        public final /* synthetic */ Function1<T, Unit> f20017g;

        /* renamed from: h */
        public final /* synthetic */ Function1<T, Unit> f20018h;

        /* renamed from: i */
        public final /* synthetic */ int f20019i;

        /* renamed from: j */
        public final /* synthetic */ int f20020j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function12, Function1<? super T, Unit> function13, Function1<? super T, Unit> function14, int i14, int i15) {
            super(2);
            this.f20014d = function1;
            this.f20015e = modifier;
            this.f20016f = function12;
            this.f20017g = function13;
            this.f20018h = function14;
            this.f20019i = i14;
            this.f20020j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3593e.m15453b(this.f20014d, this.f20015e, this.f20016f, this.f20017g, this.f20018h, interfaceC3048a, C53512x1.m167679a(this.f20019i | 1), this.f20020j);
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "g", "()Landroidx/compose/ui/node/LayoutNode;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$i */
    public static final class i extends Lambda implements Function0<LayoutNode> {

        /* renamed from: d */
        public final /* synthetic */ Context f20022d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Context, T> f20023e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3050c f20024f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC81230h f20025g;

        /* renamed from: h */
        public final /* synthetic */ int f20026h;

        /* renamed from: i */
        public final /* synthetic */ View f20027i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Context context, Function1<? super Context, ? extends T> function1, AbstractC3050c abstractC3050c, InterfaceC81230h interfaceC81230h, int i14, View view) {
            super(0);
            this.f20022d = context;
            this.f20023e = function1;
            this.f20024f = abstractC3050c;
            this.f20025g = interfaceC81230h;
            this.f20026h = i14;
            this.f20027i = view;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final LayoutNode invoke() {
            Context context = this.f20022d;
            Function1<Context, T> function1 = this.f20023e;
            AbstractC3050c abstractC3050c = this.f20024f;
            InterfaceC81230h interfaceC81230h = this.f20025g;
            int i14 = this.f20026h;
            KeyEvent.Callback callback = this.f20027i;
            Intrinsics.m123813h(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            return new ViewFactoryHolder(context, function1, abstractC3050c, interfaceC81230h, i14, (InterfaceC3387m) callback).getLayoutNode();
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/Modifier;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/Modifier;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$j */
    public static final class j extends Lambda implements Function2<LayoutNode, Modifier, Unit> {

        /* renamed from: d */
        public static final j f20028d = new j();

        public j() {
            super(2);
        }

        /* renamed from: a */
        public final void m15466a(@NotNull LayoutNode layoutNode, @NotNull Modifier modifier) {
            C3593e.m15457f(layoutNode).setModifier(modifier);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Modifier modifier) {
            m15466a(layoutNode, modifier);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Ll2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Ll2/d;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$k */
    public static final class k extends Lambda implements Function2<LayoutNode, InterfaceC42755d, Unit> {

        /* renamed from: d */
        public static final k f20029d = new k();

        public k() {
            super(2);
        }

        /* renamed from: a */
        public final void m15467a(@NotNull LayoutNode layoutNode, @NotNull InterfaceC42755d interfaceC42755d) {
            C3593e.m15457f(layoutNode).setDensity(interfaceC42755d);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, InterfaceC42755d interfaceC42755d) {
            m15467a(layoutNode, interfaceC42755d);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/lifecycle/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Landroidx/lifecycle/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$l */
    public static final class l extends Lambda implements Function2<LayoutNode, InterfaceC4149x, Unit> {

        /* renamed from: d */
        public static final l f20030d = new l();

        public l() {
            super(2);
        }

        /* renamed from: a */
        public final void m15468a(@NotNull LayoutNode layoutNode, @NotNull InterfaceC4149x interfaceC4149x) {
            C3593e.m15457f(layoutNode).setLifecycleOwner(interfaceC4149x);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, InterfaceC4149x interfaceC4149x) {
            m15468a(layoutNode, interfaceC4149x);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Lw7/e;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lw7/e;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$m */
    public static final class m extends Lambda implements Function2<LayoutNode, InterfaceC78944e, Unit> {

        /* renamed from: d */
        public static final m f20031d = new m();

        public m() {
            super(2);
        }

        /* renamed from: a */
        public final void m15469a(@NotNull LayoutNode layoutNode, @NotNull InterfaceC78944e interfaceC78944e) {
            C3593e.m15457f(layoutNode).setSavedStateRegistryOwner(interfaceC78944e);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, InterfaceC78944e interfaceC78944e) {
            m15469a(layoutNode, interfaceC78944e);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Ll2/t;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Ll2/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$n */
    public static final class n extends Lambda implements Function2<LayoutNode, EnumC42771t, Unit> {

        /* renamed from: d */
        public static final n f20032d = new n();

        /* compiled from: AndroidView.android.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.viewinterop.e$n$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f20033a;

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
                f20033a = iArr;
            }
        }

        public n() {
            super(2);
        }

        /* renamed from: a */
        public final void m15470a(@NotNull LayoutNode layoutNode, @NotNull EnumC42771t enumC42771t) {
            ViewFactoryHolder viewFactoryHolderM15457f = C3593e.m15457f(layoutNode);
            int i14 = a.f20033a[enumC42771t.ordinal()];
            int i15 = 1;
            if (i14 == 1) {
                i15 = 0;
            } else if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            viewFactoryHolderM15457f.setLayoutDirection(i15);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, EnumC42771t enumC42771t) {
            m15470a(layoutNode, enumC42771t);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final <T extends View> void m15452a(@NotNull Function1<? super Context, ? extends T> function1, Modifier modifier, Function1<? super T, Unit> function12, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Modifier modifier2;
        Function1<? super T, Unit> function13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1783766393);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function13 = function12;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                function12 = f20003a;
            }
            Function1<? super T, Unit> function14 = function12;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1783766393, i16, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:107)");
            }
            m15453b(function1, modifier3, null, f20003a, function14, interfaceC3048aMo12172C, (i16 & 14) | 3072 | (i16 & 112) | (57344 & (i16 << 6)), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function13 = function14;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(function1, modifier2, function13, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends android.view.View> void m15453b(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> r21, androidx.compose.p019ui.Modifier r22, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r23, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.viewinterop.C3593e.m15453b(kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final <T extends View> Function0<LayoutNode> m15455d(Function1<? super Context, ? extends T> function1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(2030558801, i14, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:266)");
        }
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048a, 0);
        InterfaceC81230h interfaceC81230h = (InterfaceC81230h) interfaceC3048a.mo12231e(C81232j.m256827d());
        View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
        boolean zMo12203Q = interfaceC3048a.mo12203Q(context) | ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(function1)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(abstractC3050cM167448d) | interfaceC3048a.mo12203Q(interfaceC81230h) | interfaceC3048a.mo12283y(iM167445a) | interfaceC3048a.mo12203Q(view);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object iVar = new i(context, function1, abstractC3050cM167448d, interfaceC81230h, iM167445a, view);
            interfaceC3048a.mo12187I(iVar);
            objMo12199O = iVar;
        }
        Function0<LayoutNode> function0 = (Function0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return function0;
    }

    @NotNull
    /* renamed from: e */
    public static final Function1<View, Unit> m15456e() {
        return f20003a;
    }

    /* renamed from: f */
    public static final <T extends View> ViewFactoryHolder<T> m15457f(LayoutNode layoutNode) {
        AndroidViewHolder interopViewFactoryHolder = layoutNode.getInteropViewFactoryHolder();
        if (interopViewFactoryHolder != null) {
            return (ViewFactoryHolder) interopViewFactoryHolder;
        }
        C56809a.m177184c("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* renamed from: g */
    public static final <T extends View> void m15458g(InterfaceC3048a interfaceC3048a, Modifier modifier, int i14, InterfaceC42755d interfaceC42755d, InterfaceC4149x interfaceC4149x, InterfaceC78944e interfaceC78944e, EnumC42771t enumC42771t, InterfaceC53486r interfaceC53486r) {
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        C53451i3.m167457c(interfaceC3048a, interfaceC53486r, companion.m14363g());
        C53451i3.m167457c(interfaceC3048a, modifier, j.f20028d);
        C53451i3.m167457c(interfaceC3048a, interfaceC42755d, k.f20029d);
        C53451i3.m167457c(interfaceC3048a, interfaceC4149x, l.f20030d);
        C53451i3.m167457c(interfaceC3048a, interfaceC78944e, m.f20031d);
        C53451i3.m167457c(interfaceC3048a, enumC42771t, n.f20032d);
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048a.mo12169B() || !Intrinsics.m123810e(interfaceC3048a.mo12199O(), Integer.valueOf(i14))) {
            interfaceC3048a.mo12187I(Integer.valueOf(i14));
            interfaceC3048a.mo12235g(Integer.valueOf(i14), function2M14358b);
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroid/view/View;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.viewinterop.e$h */
    public static final class h extends Lambda implements Function1<View, Unit> {

        /* renamed from: d */
        public static final h f20021d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m15464a(view);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m15464a(@NotNull View view) {
        }
    }
}

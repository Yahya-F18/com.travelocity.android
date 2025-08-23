package androidx.compose.p019ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.p019ui.input.nestedscroll.C3262b;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.platform.InterfaceC3470g3;
import androidx.compose.runtime.AbstractC3050c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81230h;

/* compiled from: AndroidView.android.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004BI\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013BK\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0014\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\t\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b*\u0010+\"\u0004\b,\u0010-RB\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103RB\u00108\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103RB\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00142\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010/\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\u0014\u0010?\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, m122960d2 = {"Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Landroid/view/View;", "T", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/platform/g3;", "Landroid/content/Context;", "context", "Landroidx/compose/runtime/c;", "parentContext", "typedView", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "Lx0/h;", "saveStateRegistry", "", "compositeKeyHash", "Landroidx/compose/ui/node/m;", "owner", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/c;Landroid/view/View;Landroidx/compose/ui/input/nestedscroll/b;Lx0/h;ILandroidx/compose/ui/node/m;)V", "Lkotlin/Function1;", "factory", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/c;Lx0/h;ILandroidx/compose/ui/node/m;)V", "", "s", "()V", "t", "Landroid/view/View;", "D", "Landroidx/compose/ui/input/nestedscroll/b;", "getDispatcher", "()Landroidx/compose/ui/input/nestedscroll/b;", "E", "Lx0/h;", "F", "I", "", "G", "Ljava/lang/String;", "saveStateKey", "Lx0/h$a;", "value", "H", "Lx0/h$a;", "setSavableRegistryEntry", "(Lx0/h$a;)V", "savableRegistryEntry", "Lkotlin/jvm/functions/Function1;", "getUpdateBlock", "()Lkotlin/jvm/functions/Function1;", "setUpdateBlock", "(Lkotlin/jvm/functions/Function1;)V", "updateBlock", "J", "getResetBlock", "setResetBlock", "resetBlock", "K", "getReleaseBlock", "setReleaseBlock", "releaseBlock", "getViewRoot", "()Landroid/view/View;", "viewRoot", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder implements InterfaceC3470g3 {

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final C3262b dispatcher;

    /* renamed from: E, reason: from kotlin metadata */
    public final InterfaceC81230h saveStateRegistry;

    /* renamed from: F, reason: from kotlin metadata */
    public final int compositeKeyHash;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final String saveStateKey;

    /* renamed from: H, reason: from kotlin metadata */
    public InterfaceC81230h.a savableRegistryEntry;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public Function1<? super T, Unit> updateBlock;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public Function1<? super T, Unit> resetBlock;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public Function1<? super T, Unit> releaseBlock;

    @NotNull
    private final T typedView;

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "Landroid/view/View;", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.ViewFactoryHolder$a */
    public static final class C3585a extends Lambda implements Function0<Object> {

        /* renamed from: d */
        public final /* synthetic */ ViewFactoryHolder<T> f19973d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3585a(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f19973d = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            ((ViewFactoryHolder) this.f19973d).typedView.saveHierarchyState(sparseArray);
            return sparseArray;
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "Landroid/view/View;", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.ViewFactoryHolder$b */
    public static final class C3586b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ViewFactoryHolder<T> f19974d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3586b(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f19974d = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f19974d.getReleaseBlock().invoke(((ViewFactoryHolder) this.f19974d).typedView);
            this.f19974d.m15426t();
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "Landroid/view/View;", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.ViewFactoryHolder$c */
    public static final class C3587c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ViewFactoryHolder<T> f19975d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3587c(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f19975d = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f19975d.getResetBlock().invoke(((ViewFactoryHolder) this.f19975d).typedView);
        }
    }

    /* compiled from: AndroidView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "Landroid/view/View;", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.viewinterop.ViewFactoryHolder$d */
    public static final class C3588d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ViewFactoryHolder<T> f19976d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3588d(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.f19976d = viewFactoryHolder;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f19976d.getUpdateBlock().invoke(((ViewFactoryHolder) this.f19976d).typedView);
        }
    }

    public /* synthetic */ ViewFactoryHolder(Context context, AbstractC3050c abstractC3050c, View view, C3262b c3262b, InterfaceC81230h interfaceC81230h, int i14, InterfaceC3387m interfaceC3387m, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : abstractC3050c, view, (i15 & 8) != 0 ? new C3262b() : c3262b, interfaceC81230h, i14, interfaceC3387m);
    }

    private final void setSavableRegistryEntry(InterfaceC81230h.a aVar) {
        InterfaceC81230h.a aVar2 = this.savableRegistryEntry;
        if (aVar2 != null) {
            aVar2.mo256822a();
        }
        this.savableRegistryEntry = aVar;
    }

    @NotNull
    public final C3262b getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public final Function1<T, Unit> getReleaseBlock() {
        return this.releaseBlock;
    }

    @NotNull
    public final Function1<T, Unit> getResetBlock() {
        return this.resetBlock;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3470g3
    public /* bridge */ /* synthetic */ AbstractComposeView getSubCompositionView() {
        return super.getSubCompositionView();
    }

    @NotNull
    public final Function1<T, Unit> getUpdateBlock() {
        return this.updateBlock;
    }

    /* renamed from: s */
    public final void m15425s() {
        InterfaceC81230h interfaceC81230h = this.saveStateRegistry;
        if (interfaceC81230h != null) {
            setSavableRegistryEntry(interfaceC81230h.mo8095b(this.saveStateKey, new C3585a(this)));
        }
    }

    public final void setReleaseBlock(@NotNull Function1<? super T, Unit> function1) {
        this.releaseBlock = function1;
        setRelease(new C3586b(this));
    }

    public final void setResetBlock(@NotNull Function1<? super T, Unit> function1) {
        this.resetBlock = function1;
        setReset(new C3587c(this));
    }

    public final void setUpdateBlock(@NotNull Function1<? super T, Unit> function1) {
        this.updateBlock = function1;
        setUpdate(new C3588d(this));
    }

    /* renamed from: t */
    public final void m15426t() {
        setSavableRegistryEntry(null);
    }

    public ViewFactoryHolder(Context context, AbstractC3050c abstractC3050c, T t14, C3262b c3262b, InterfaceC81230h interfaceC81230h, int i14, InterfaceC3387m interfaceC3387m) {
        super(context, abstractC3050c, i14, c3262b, t14, interfaceC3387m);
        this.typedView = t14;
        this.dispatcher = c3262b;
        this.saveStateRegistry = interfaceC81230h;
        this.compositeKeyHash = i14;
        setClipChildren(false);
        String strValueOf = String.valueOf(i14);
        this.saveStateKey = strValueOf;
        Object objMo8099f = interfaceC81230h != null ? interfaceC81230h.mo8099f(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objMo8099f instanceof SparseArray ? (SparseArray) objMo8099f : null;
        if (sparseArray != null) {
            t14.restoreHierarchyState(sparseArray);
        }
        m15425s();
        this.updateBlock = C3593e.m15456e();
        this.resetBlock = C3593e.m15456e();
        this.releaseBlock = C3593e.m15456e();
    }

    public ViewFactoryHolder(@NotNull Context context, @NotNull Function1<? super Context, ? extends T> function1, AbstractC3050c abstractC3050c, InterfaceC81230h interfaceC81230h, int i14, @NotNull InterfaceC3387m interfaceC3387m) {
        this(context, abstractC3050c, function1.invoke(context), null, interfaceC81230h, i14, interfaceC3387m, 8, null);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3470g3
    @NotNull
    public View getViewRoot() {
        return this;
    }
}

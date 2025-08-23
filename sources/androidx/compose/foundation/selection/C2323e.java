package androidx.compose.foundation.selection;

import androidx.compose.foundation.C2261o;
import androidx.compose.foundation.InterfaceC2265p0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p501p1.C59271h1;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.C78665b;

/* compiled from: Toggleable.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJR\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\f*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/foundation/selection/e;", "Landroidx/compose/foundation/o;", "", "value", "La0/l;", "interactionSource", "Landroidx/compose/foundation/p0;", "indicationNodeFactory", "enabled", "Lv1/i;", "role", "Lkotlin/Function1;", "", "onValueChange", "<init>", "(ZLa0/l;Landroidx/compose/foundation/p0;ZLv1/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e2", "(ZLa0/l;Landroidx/compose/foundation/p0;ZLv1/i;Lkotlin/jvm/functions/Function1;)V", "Lv1/w;", "N1", "(Lv1/w;)V", "x", "Z", "y", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "z", "Lkotlin/jvm/functions/Function0;", "get_onClick", "()Lkotlin/jvm/functions/Function0;", "_onClick", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.selection.e */
/* loaded from: classes.dex */
public final class C2323e extends C2261o {

    /* renamed from: x, reason: from kotlin metadata */
    public boolean value;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Boolean, Unit> onValueChange;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> _onClick;

    /* compiled from: Toggleable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.selection.e$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f11729d;

        /* renamed from: e */
        public final /* synthetic */ boolean f11730e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Boolean, Unit> function1, boolean z14) {
            super(0);
            this.f11729d = function1;
            this.f11730e = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f11729d.invoke(Boolean.valueOf(!this.f11730e));
        }
    }

    /* compiled from: Toggleable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.selection.e$b */
    public static final class b extends Lambda implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2323e.this.onValueChange.invoke(Boolean.valueOf(!C2323e.this.value));
        }
    }

    public /* synthetic */ C2323e(boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z15, C77024i c77024i, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, interfaceC0016l, interfaceC2265p0, z15, c77024i, function1);
    }

    @Override // androidx.compose.foundation.AbstractC1865a
    /* renamed from: N1 */
    public void mo6694N1(@NotNull InterfaceC77038w interfaceC77038w) {
        C77035t.m241596C0(interfaceC77038w, C78665b.m247018a(this.value));
    }

    /* renamed from: e2 */
    public final void m8701e2(boolean value, InterfaceC0016l interactionSource, InterfaceC2265p0 indicationNodeFactory, boolean enabled, C77024i role, @NotNull Function1<? super Boolean, Unit> onValueChange) {
        if (this.value != value) {
            this.value = value;
            C59271h1.m185274b(this);
        }
        this.onValueChange = onValueChange;
        super.m8488b2(interactionSource, indicationNodeFactory, enabled, null, role, this._onClick);
    }

    public C2323e(boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z15, C77024i c77024i, Function1<? super Boolean, Unit> function1) {
        super(interfaceC0016l, interfaceC2265p0, z15, null, c77024i, new a(function1, z14), null);
        this.value = z14;
        this.onValueChange = function1;
        this._onClick = new b();
    }
}

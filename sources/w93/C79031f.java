package w93;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18525j;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.C77496c;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import w93.C79031f;

/* compiled from: EGDSModifiersCheckout.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "b", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)F", "", "enabled", "disabledOpacity", "d", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "", "errorMessage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "checkout_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w93.f */
/* loaded from: classes7.dex */
public final class C79031f {

    /* compiled from: EGDSModifiersCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: w93.f$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f324393d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTextInputError");
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: EGDSModifiersCheckout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: w93.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f324394d;

        /* renamed from: e */
        public final /* synthetic */ int f324395e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, int i14) {
            super(2);
            this.f324394d = str;
            this.f324395e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79031f.m248095a(this.f324394d, interfaceC3048a, C53512x1.m167679a(this.f324395e | 1));
        }
    }

    /* compiled from: EGDSModifiersCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: w93.f$c */
    public static final class c extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final c f324396d = new c();

        /* compiled from: EGDSModifiersCheckout.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: w93.f$c$a */
        public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ ViewTreeObserver f324397d;

            /* renamed from: e */
            public final /* synthetic */ View f324398e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC3127m f324399f;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"w93/f$c$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: w93.f$c$a$a, reason: collision with other inner class name */
            public static final class C90283a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ ViewTreeObserver f324400a;

                /* renamed from: b */
                public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f324401b;

                public C90283a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                    this.f324400a = viewTreeObserver;
                    this.f324401b = onGlobalLayoutListener;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    if (this.f324400a.isAlive()) {
                        this.f324400a.removeOnGlobalLayoutListener(this.f324401b);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ViewTreeObserver viewTreeObserver, View view, InterfaceC3127m interfaceC3127m) {
                super(1);
                this.f324397d = viewTreeObserver;
                this.f324398e = view;
                this.f324399f = interfaceC3127m;
            }

            /* renamed from: h */
            public static final void m248101h(View view, Ref.BooleanRef wasKeyboardOpen, InterfaceC3127m focusManager) {
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(wasKeyboardOpen, "$wasKeyboardOpen");
                Intrinsics.checkNotNullParameter(focusManager, "$focusManager");
                C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
                boolean zM145189r = c46032e2M144965F != null ? c46032e2M144965F.m145189r(C46032e2.l.m145237d()) : true;
                if (wasKeyboardOpen.f160321d && !zM145189r) {
                    InterfaceC3127m.m13023e(focusManager, false, 1, null);
                }
                wasKeyboardOpen.f160321d = zM145189r;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                final View view = this.f324398e;
                final InterfaceC3127m interfaceC3127m = this.f324399f;
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: w93.g
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        C79031f.c.a.m248101h(view, booleanRef, interfaceC3127m);
                    }
                };
                this.f324397d.addOnGlobalLayoutListener(onGlobalLayoutListener);
                return new C90283a(this.f324397d, onGlobalLayoutListener);
            }
        }

        public c() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m248099a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-680793499);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-680793499, i14, -1, "com.expediagroup.egds.components.checkout.composables.modifiers.clearFocusOnKeyboardDismiss.<anonymous> (EGDSModifiersCheckout.kt:74)");
            }
            View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            C90423g0.m167423c(viewTreeObserver, new a(viewTreeObserver, view, interfaceC3127m), interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m248099a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: EGDSModifiersCheckout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: w93.f$d */
    public static final class d extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f324402d;

        /* renamed from: e */
        public final /* synthetic */ float f324403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, float f14) {
            super(3);
            this.f324402d = z14;
            this.f324403e = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m248103a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-465852846);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-465852846, i14, -1, "com.expediagroup.egds.components.checkout.composables.modifiers.resolveAlpha.<anonymous> (EGDSModifiersCheckout.kt:116)");
            }
            boolean z14 = this.f324402d;
            float f14 = this.f324403e;
            if (!z14) {
                composed = C3073a.m12816a(composed, f14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m248103a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m248095a(@NotNull String errorMessage, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-618924988);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(errorMessage) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-618924988, i15, -1, "com.expediagroup.egds.components.checkout.composables.modifiers.InputErrorMessage (EGDSModifiersCheckout.kt:123)");
            }
            if (errorMessage.length() > 0) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(errorMessage, C77028m.m241498f(Modifier.INSTANCE, false, a.f324393d, 1, null), C77496c.f315887a.m243175c(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C72522f.f292892a.m228477T(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 0, 65528);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(errorMessage, i14));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m248096b(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, c.f324396d, 1, null);
    }

    /* renamed from: c */
    public static final float m248097c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(393337612);
        if (C3049b.m12463J()) {
            C3049b.m12472S(393337612, i14, -1, "com.expediagroup.egds.components.checkout.composables.modifiers.getSystemFontScale (EGDSModifiersCheckout.kt:101)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m248098d(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(1632078474);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1632078474, i14, -1, "com.expediagroup.egds.components.checkout.composables.modifiers.resolveAlpha (EGDSModifiersCheckout.kt:115)");
        }
        Modifier modifierM12880c = C3093f.m12880c(modifier, null, new d(z14, f14), 1, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM12880c;
    }
}

package kotlin;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.ComponentActivity;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.C46079q1;
import p658v0.C76975c;

/* compiled from: FullScreenDialog.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a+\u0010\u0004\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismiss", "content", "d", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.x, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90411x {

    /* compiled from: FullScreenDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f123918d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f123918d = function2;
        }

        /* renamed from: a */
        public final void m97601a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(271990730, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.FullScreenDialog.<anonymous> (FullScreenDialog.kt:49)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f123918d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m97601a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"hr2/x$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr2.x$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ Window f123919a;

        /* renamed from: b */
        public final /* synthetic */ View f123920b;

        /* renamed from: c */
        public final /* synthetic */ boolean f123921c;

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef f123922d;

        /* renamed from: e */
        public final /* synthetic */ int f123923e;

        public b(Window window, View view, boolean z14, Ref.ObjectRef objectRef, int i14) {
            this.f123919a = window;
            this.f123920b = view;
            this.f123921c = z14;
            this.f123922d = objectRef;
            this.f123923e = i14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            Window window = this.f123919a;
            if (window != null) {
                C46079q1.m145379a(window, this.f123920b).m145425e(!this.f123921c);
                if (((Integer) this.f123922d.f160328d) != null) {
                    this.f123919a.setStatusBarColor(this.f123923e);
                }
            }
        }
    }

    /* renamed from: d */
    public static final void m97597d(@NotNull final Function0<Unit> onDismiss, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Window window;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-690287935);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-690287935, i15, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.FullScreenDialog (FullScreenDialog.kt:24)");
            }
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(C18516a.f60310a.m46966In(interfaceC3048aMo12172C, C18516a.f60311b));
            interfaceC3048aMo12172C.mo12271u(-1093911955);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
                objMo12199O = Integer.valueOf((componentActivity == null || (window = componentActivity.getWindow()) == null) ? DefaultPolylineConfiguration.color : window.getStatusBarColor());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final int iIntValue = ((Number) objMo12199O).intValue();
            interfaceC3048aMo12172C.mo12262r();
            final EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            final boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1093903840);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hr2.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90411x.m97598e(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            AndroidDialog_androidKt.m15483a((Function0) objMo12199O2, new C3632f(true, true, null, false, false, 4, null), C76975c.m241308e(271990730, true, new a(content), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 432, 0);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1093890196);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(view) | interfaceC3048aMo12172C.mo12283y(iM279789toArgb8_81llA) | interfaceC3048aMo12172C.mo12268t(eGDSColorTheme) | interfaceC3048aMo12172C.mo12274v(zM10476a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: hr2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90411x.m97599f(view, iM279789toArgb8_81llA, eGDSColorTheme, zM10476a, iIntValue, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O3 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O3, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hr2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90411x.m97600g(onDismiss, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m97598e(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Integer] */
    /* renamed from: f */
    public static final InterfaceC53418c0 m97599f(View view, int i14, EGDSColorTheme eGDSColorTheme, boolean z14, int i15, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Context context = view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            objectRef.f160328d = Integer.valueOf(i14);
            window.setStatusBarColor(ColorKt.m279789toArgb8_81llA(eGDSColorTheme.getScrimOpacityHigh()));
            C46079q1.m145379a(window, view).m145425e(false);
        }
        return new b(window, view, z14, objectRef, i15);
    }

    /* renamed from: g */
    public static final Unit m97600g(Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97597d(function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

package vq1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.Deprecated;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import vq1.C78226i;

/* compiled from: AppearedOnScreen.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f²\u0006\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "uniqueKeyName", "", "reportOnlyFirstTime", "reportOnNewRecomposition", "Lkotlin/Function0;", "", "appeared", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "Landroid/app/Activity;", "n", "(Landroid/content/Context;)Landroid/app/Activity;", "Landroidx/lifecycle/q;", "Landroidx/lifecycle/q$b;", "i", "(Landroidx/lifecycle/q;Landroidx/compose/runtime/a;I)Landroidx/lifecycle/q$b;", "Landroidx/compose/ui/layout/w;", "", "screenHeightInPx", "o", "(Landroidx/compose/ui/layout/w;F)Z", "Landroid/util/SparseBooleanArray;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/util/SparseBooleanArray;", "seenMap", "isVisible", "seen", "state", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vq1.i */
/* loaded from: classes18.dex */
public final class C78226i {

    /* renamed from: a */
    @NotNull
    public static final SparseBooleanArray f320469a = new SparseBooleanArray();

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vq1/i$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq1.i$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f320477a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f320478b;

        public b(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f320477a = abstractC4126q;
            this.f320478b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f320477a.mo18746d(this.f320478b);
        }
    }

    @Deprecated
    @NotNull
    /* renamed from: g */
    public static final Modifier m245676g(@NotNull Modifier modifier, @NotNull String uniqueKeyName, boolean z14, boolean z15, @NotNull Function0<Unit> appeared) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(uniqueKeyName, "uniqueKeyName");
        Intrinsics.checkNotNullParameter(appeared, "appeared");
        return C3093f.m12880c(modifier, null, new a(uniqueKeyName, z15, z14, appeared), 1, null);
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m245677h(Modifier modifier, String str, boolean z14, boolean z15, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        return m245676g(modifier, str, z14, z15, function0);
    }

    /* renamed from: i */
    public static final AbstractC4126q.b m245678i(final AbstractC4126q abstractC4126q, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(68488168);
        if (C3049b.m12463J()) {
            C3049b.m12472S(68488168, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.collectState (AppearedOnScreen.kt:127)");
        }
        interfaceC3048a.mo12271u(-889042327);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(abstractC4126q.getState(), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-889039957);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC4126q);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: vq1.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C78226i.m245681l(abstractC4126q, interfaceC53449i1, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(abstractC4126q, (Function1) objMo12199O2, interfaceC3048a, i14 & 14);
        AbstractC4126q.b bVarM245679j = m245679j(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bVarM245679j;
    }

    /* renamed from: j */
    public static final AbstractC4126q.b m245679j(InterfaceC53449i1<AbstractC4126q.b> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final void m245680k(InterfaceC53449i1<AbstractC4126q.b> interfaceC53449i1, AbstractC4126q.b bVar) {
        interfaceC53449i1.setValue(bVar);
    }

    /* renamed from: l */
    public static final InterfaceC53418c0 m245681l(final AbstractC4126q abstractC4126q, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: vq1.e
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C78226i.m245682m(abstractC4126q, interfaceC53449i1, interfaceC4149x, aVar);
            }
        };
        abstractC4126q.mo18743a(interfaceC4139u);
        return new b(abstractC4126q, interfaceC4139u);
    }

    /* renamed from: m */
    public static final void m245682m(AbstractC4126q abstractC4126q, InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        m245680k(interfaceC53449i1, abstractC4126q.getState());
    }

    /* renamed from: n */
    public static final Activity m245683n(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            throw new IllegalStateException("unable to find Activity");
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m245683n(baseContext);
    }

    /* renamed from: o */
    public static final boolean m245684o(InterfaceC3348w interfaceC3348w, float f14) {
        return interfaceC3348w.isAttached() && C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) + ((float) 100) <= f14;
    }

    /* compiled from: AppearedOnScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq1.i$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ String f320470d;

        /* renamed from: e */
        public final /* synthetic */ boolean f320471e;

        /* renamed from: f */
        public final /* synthetic */ boolean f320472f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f320473g;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vq1/i$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vq1.i$a$a, reason: collision with other inner class name */
        public static final class C90257a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ View f320474a;

            /* renamed from: b */
            public final /* synthetic */ boolean f320475b;

            /* renamed from: c */
            public final /* synthetic */ int f320476c;

            public C90257a(View view, boolean z14, int i14) {
                this.f320474a = view;
                this.f320475b = z14;
                this.f320476c = i14;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                Context context = this.f320474a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (C78226i.m245683n(context).isChangingConfigurations() || !this.f320475b) {
                    return;
                }
                C78226i.f320469a.delete(this.f320476c);
            }
        }

        public a(String str, boolean z14, boolean z15, Function0<Unit> function0) {
            this.f320470d = str;
            this.f320471e = z14;
            this.f320472f = z15;
            this.f320473g = function0;
        }

        /* renamed from: k */
        public static final Boolean m245688k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: m */
        public static final InterfaceC53418c0 m245689m(View view, boolean z14, int i14, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new C90257a(view, z14, i14);
        }

        /* renamed from: n */
        public static final Unit m245690n(InterfaceC42755d interfaceC42755d, Configuration configuration, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m245691r(interfaceC53449i1, Boolean.valueOf(C78226i.m245684o(it, interfaceC42755d.mo6765w1(C42759h.m134762p(configuration.screenHeightDp)))));
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final void m245691r(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
            interfaceC53449i1.setValue(bool);
        }

        /* renamed from: v */
        public static final boolean m245692v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: w */
        public static final void m245693w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: x */
        public static final InterfaceC53418c0 m245694x(boolean z14, int i14, boolean z15, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C53423d0 scope) {
            Intrinsics.checkNotNullParameter(scope, "$this$scope");
            if (z14 && Intrinsics.m123810e(m245688k(interfaceC53449i1), Boolean.TRUE)) {
                if (!m245692v(interfaceC53449i12)) {
                    m245693w(interfaceC53449i12, true);
                    if (!C78226i.f320469a.get(i14) || !z15) {
                        C78226i.f320469a.put(i14, true);
                        function0.invoke();
                    }
                }
            } else if (!z14 || (Intrinsics.m123810e(m245688k(interfaceC53449i1), Boolean.FALSE) && !z15)) {
                m245693w(interfaceC53449i12, false);
                C78226i.f320469a.delete(i14);
            }
            return new b();
        }

        /* renamed from: i */
        public final Modifier m245695i(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            final int i15;
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1939027412);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1939027412, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.appearedOnScreen.<anonymous> (AppearedOnScreen.kt:66)");
            }
            final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            final boolean zM18755b = C78226i.m245678i(((InterfaceC4149x) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle(), interfaceC3048a, 0).m18755b(AbstractC4126q.b.RESUMED);
            interfaceC3048a.mo12271u(-565817320);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            final Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            int iHashCode = this.f320470d.hashCode();
            interfaceC3048a.mo12271u(-565811757);
            int iM167445a = this.f320471e ? C53447i.m167445a(interfaceC3048a, 0) : 0;
            interfaceC3048a.mo12262r();
            int i16 = iHashCode + iM167445a;
            interfaceC3048a.mo12271u(-565809048);
            boolean zMo12283y = interfaceC3048a.mo12283y(i16);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(C78226i.f320469a.get(i16)), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            Object[] objArr = {Boolean.valueOf(zM18755b), m245688k(interfaceC53449i1), Boolean.valueOf(m245692v(interfaceC53449i12)), Boolean.valueOf(this.f320472f), this.f320473g};
            interfaceC3048a.mo12271u(-565797903);
            boolean zMo12274v = interfaceC3048a.mo12274v(zM18755b) | interfaceC3048a.mo12268t(interfaceC53449i12) | interfaceC3048a.mo12283y(i16) | interfaceC3048a.mo12274v(this.f320472f) | interfaceC3048a.mo12268t(this.f320473g);
            final boolean z14 = this.f320472f;
            final Function0<Unit> function0 = this.f320473g;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O3 == companion.m12453a()) {
                i15 = i16;
                Object obj = new Function1() { // from class: vq1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78226i.a.m245694x(zM18755b, i15, z14, function0, interfaceC53449i1, interfaceC53449i12, (C53423d0) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O3 = obj;
            } else {
                i15 = i16;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167424d(objArr, (Function1) objMo12199O3, interfaceC3048a, 0);
            Integer numValueOf = Integer.valueOf(i15);
            interfaceC3048a.mo12271u(-565775148);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(view) | interfaceC3048a.mo12274v(this.f320471e) | interfaceC3048a.mo12283y(i15);
            final boolean z15 = this.f320471e;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: vq1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78226i.a.m245689m(view, z15, i15, (C53423d0) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(numValueOf, (Function1) objMo12199O4, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-565765038);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(configuration);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: vq1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78226i.a.m245690n(interfaceC42755d, configuration, interfaceC53449i1, (InterfaceC3348w) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245695i(modifier, interfaceC3048a, num.intValue());
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vq1/i$a$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vq1.i$a$b */
        public static final class b implements InterfaceC53418c0 {
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
            }
        }
    }
}

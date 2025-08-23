package pk0;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C33744n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import uk0.C75871h;
import vk0.C77899d;
import xk0.C83129c;
import ym1.ErrorScreenIdentifiers;

/* compiled from: NavGraph.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pk0.a */
/* loaded from: classes17.dex */
public final class C60427a {

    /* renamed from: a */
    @NotNull
    public static final C60427a f240345a = new C60427a();

    /* renamed from: b */
    @NotNull
    public static Function3<C33744n, InterfaceC3048a, Integer, Unit> f240346b = C76975c.m241306c(179581373, false, a.f240349d);

    /* renamed from: c */
    @NotNull
    public static Function3<C33744n, InterfaceC3048a, Integer, Unit> f240347c = C76975c.m241306c(469586416, false, b.f240350d);

    /* renamed from: d */
    @NotNull
    public static Function3<C33744n, InterfaceC3048a, Integer, Unit> f240348d = C76975c.m241306c(-1225012983, false, c.f240351d);

    /* compiled from: NavGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk0.a$a */
    public static final class a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f240349d = new a();

        /* renamed from: a */
        public final void m188811a(C33744n backStack, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(backStack, "backStack");
            if (C3049b.m12463J()) {
                C3049b.m12472S(179581373, i14, -1, "com.eg.checkout.navigation.ComposableSingletons$NavGraphKt.lambda-1.<anonymous> (NavGraph.kt:59)");
            }
            Bundle arguments = backStack.getArguments();
            Unit unit = null;
            String string = arguments != null ? arguments.getString("url") : null;
            if (string != null) {
                String strDecode = Uri.decode(string);
                Intrinsics.m123812g(strDecode);
                C83129c.m262338c(strDecode, null, interfaceC3048a, 0, 2);
                unit = Unit.f159932a;
            }
            if (unit == null) {
                throw new IllegalStateException("Web View URL is null.");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m188811a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NavGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk0.a$b */
    public static final class b implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f240350d = new b();

        /* renamed from: a */
        public final void m188812a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(469586416, i14, -1, "com.eg.checkout.navigation.ComposableSingletons$NavGraphKt.lambda-2.<anonymous> (NavGraph.kt:134)");
            }
            Bundle arguments = it.getArguments();
            Unit unit = null;
            String string = arguments != null ? arguments.getString("orderId") : null;
            if (string != null) {
                C75871h.m237665h(string, null, null, interfaceC3048a, 0, 6);
                unit = Unit.f159932a;
            }
            if (unit == null) {
                throw new IllegalStateException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m188812a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NavGraph.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk0.a$c */
    public static final class c implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final c f240351d = new c();

        /* renamed from: a */
        public final void m188813a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1225012983, i14, -1, "com.eg.checkout.navigation.ComposableSingletons$NavGraphKt.lambda-3.<anonymous> (NavGraph.kt:159)");
            }
            Bundle arguments = it.getArguments();
            if (arguments == null || (string = arguments.getString("errorToken")) == null) {
                string = "";
            }
            Bundle arguments2 = it.getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("errorModule")) == null) {
                string2 = "";
            }
            Bundle arguments3 = it.getArguments();
            String string3 = arguments3 != null ? arguments3.getString("errorReasonUrn") : null;
            Bundle arguments4 = it.getArguments();
            String string4 = arguments4 != null ? arguments4.getString("errorDescription") : null;
            C77899d.m244869d(new ErrorScreenIdentifiers(string, string2, string4 != null ? string4 : "", string3), null, null, interfaceC3048a, ErrorScreenIdentifiers.f353588e, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m188813a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<C33744n, InterfaceC3048a, Integer, Unit> m188808a() {
        return f240346b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<C33744n, InterfaceC3048a, Integer, Unit> m188809b() {
        return f240347c;
    }

    @NotNull
    /* renamed from: c */
    public final Function3<C33744n, InterfaceC3048a, Integer, Unit> m188810c() {
        return f240348d;
    }
}

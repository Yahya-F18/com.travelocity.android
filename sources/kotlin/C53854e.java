package kotlin;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import g82.InterfaceC29132d;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import si2.C68779c;

/* compiled from: ErrorExtension.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lkotlin/Function0;", "", "retry", "Lg82/d;", "smsOTPNavigationActionHandler", "e", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;Lg82/d;Landroidx/compose/runtime/a;I)V", "", "networkUnavailable", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n82.e */
/* loaded from: classes19.dex */
public final class C53854e {
    /* renamed from: e */
    public static final void m168754e(@NotNull final Throwable th4, @NotNull final Function0<Unit> retry, final InterfaceC29132d interfaceC29132d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(th4, "<this>");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2117169335);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(th4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC29132d) : interfaceC3048aMo12172C.mo12203Q(interfaceC29132d) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2117169335, i15, -1, "com.eg.shareduicomponents.identity.smsotp.errorScreen.ShowErrorPage (ErrorExtension.kt:16)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-284671447);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C68779c(context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-284669109);
            boolean zM214976e = ((C68779c) objMo12199O).m214976e();
            boolean z14 = true;
            if (!zM214976e || (th4 instanceof ApolloNetworkException)) {
                interfaceC3048aMo12172C.mo12271u(-284665931);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                if (m168756g(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(-284656398);
                    boolean z15 = (i15 & 112) == 32;
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: n82.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C53854e.m168758i(retry, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function0 function0 = (Function0) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-284661793);
                    boolean z16 = (i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC29132d));
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: n82.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C53854e.m168759j(interfaceC29132d, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90425m.m168771b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-284651028);
            if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(interfaceC29132d))) {
                z14 = false;
            }
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: n82.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53854e.m168760k(interfaceC29132d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90424k.m168765e(retry, (Function0) objMo12199O5, interfaceC3048aMo12172C, (i15 >> 3) & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n82.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53854e.m168755f(th4, retry, interfaceC29132d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m168755f(Throwable th4, Function0 function0, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168754e(th4, function0, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final boolean m168756g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m168757h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public static final Unit m168758i(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m168757h(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m168759j(InterfaceC29132d interfaceC29132d, InterfaceC53449i1 interfaceC53449i1) {
        m168757h(interfaceC53449i1, false);
        if (interfaceC29132d != null) {
            interfaceC29132d.onBackButtonClicked();
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m168760k(InterfaceC29132d interfaceC29132d) {
        if (interfaceC29132d != null) {
            interfaceC29132d.onBackButtonClicked();
        }
        return Unit.f159932a;
    }
}

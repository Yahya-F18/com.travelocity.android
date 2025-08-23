package kotlin;

import android.net.Uri;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p224f.C26147e;
import p224f.C26148f;
import p255g.C28651f;
import p255g.C28653h;
import p255g.C28655j;

/* compiled from: FilePicker.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aj\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\b0\n2>\u0010\t\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0000H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "", "Landroid/net/Uri;", "uriList", "", "resultUri", "Lkotlin/Function1;", "Lty2/n;", "type", "d", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function1;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ty2.d, reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Function2 {

    /* compiled from: FilePicker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ty2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f301565a;

        static {
            int[] iArr = new int[EnumC74563n.values().length];
            try {
                iArr[EnumC74563n.f301582d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC74563n.f301583e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f301565a = iArr;
        }
    }

    @NotNull
    /* renamed from: d */
    public static final Function1<EnumC74563n, Unit> m234613d(@NotNull final kotlin.jvm.functions.Function2<? super String, ? super List<? extends Uri>, Unit> resultUri, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(resultUri, "resultUri");
        interfaceC3048a.mo12271u(1320031684);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1320031684, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.filepicker.filePicker (FilePicker.kt:10)");
        }
        C28653h c28653h = new C28653h(5);
        interfaceC3048a.mo12271u(-859920270);
        int i15 = (i14 & 14) ^ 6;
        boolean z14 = true;
        boolean z15 = (i15 > 4 && interfaceC3048a.mo12268t(resultUri)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: ty2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Function2.m234614e(resultUri, (List) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        final C21024h c21024hM61603a = C21019c.m61603a(c28653h, (Function1) objMo12199O, interfaceC3048a, 0);
        C28651f c28651f = new C28651f();
        interfaceC3048a.mo12271u(-859915086);
        if ((i15 <= 4 || !interfaceC3048a.mo12268t(resultUri)) && (i14 & 6) != 4) {
            z14 = false;
        }
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: ty2.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Function2.m234615f(resultUri, (List) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        final C21024h c21024hM61603a2 = C21019c.m61603a(c28651f, (Function1) objMo12199O2, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-859912471);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: ty2.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Function2.m234616g(c21024hM61603a, c21024hM61603a2, (EnumC74563n) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function1<EnumC74563n, Unit> function1 = (Function1) objMo12199O3;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return function1;
    }

    /* renamed from: e */
    public static final Unit m234614e(kotlin.jvm.functions.Function2 function2, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(null, it);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m234615f(kotlin.jvm.functions.Function2 function2, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(null, it);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m234616g(C21024h<C26147e, List<Uri>> c21024h, C21024h<String[], List<Uri>> c21024h2, EnumC74563n enumC74563n) {
        int i14 = a.f301565a[enumC74563n.ordinal()];
        if (i14 == 1) {
            c21024h.m77483a(C26148f.m77501a(C28655j.c.f106332a));
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c21024h2.m77483a(new String[]{"text/plain", "application/pdf", "image/jpeg", "image/png", "image/gif"});
        }
        return Unit.f159932a;
    }
}

package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21574e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;

/* compiled from: LoadingDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a3\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/f;", "properties", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/f;Landroidx/compose/runtime/a;II)V", "g", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.l0 */
/* loaded from: classes18.dex */
public final class C20482l0 {

    /* compiled from: LoadingDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cq1.l0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f70374d;

        public a(String str) {
            this.f70374d = str;
        }

        /* renamed from: a */
        public final void m59718a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-484230061, i14, -1, "com.eg.shareduicomponents.common.composable.LoadingDialog.<anonymous> (LoadingDialog.kt:30)");
            }
            C20482l0.m59716g(this.f70374d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m59718a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoadingDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cq1.l0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f70375d;

        public b(String str) {
            this.f70375d = str;
        }

        /* renamed from: a */
        public final void m59719a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1739682416, i14, -1, "com.eg.shareduicomponents.common.composable.LoadingDialogContent.<anonymous> (LoadingDialog.kt:42)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7349l = C1998d1.m7349l(companion, C71327f.m223050a(C18515R.dimen.dialog__full_screen__spacing_inner_horiz, interfaceC3048a, 0), C71327f.m223050a(C18515R.dimen.dialog__full_screen__spacing_inner_vert, interfaceC3048a, 0));
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            String str = this.f70375d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7349l);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C20497q0.m59786c(null, null, interfaceC3048a, 0, 3);
            C2711a4.m10603b(str, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__4x, interfaceC3048a, 0), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C21574e.f74567a.m63401c(interfaceC3048a, C21574e.f74568b).getBody2(), interfaceC3048a, 0, 0, 65532);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m59719a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m59713d(java.lang.String r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.p019ui.window.C3632f r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C20482l0.m59713d(java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.window.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m59714e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m59715f(String str, Function0 function0, C3632f c3632f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m59713d(str, function0, c3632f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m59716g(@NotNull final String text, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-349970868);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-349970868, i15, -1, "com.eg.shareduicomponents.common.composable.LoadingDialogContent (LoadingDialog.kt:36)");
            }
            C2774l3.m10993a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C21574e.f74567a.m63400b(interfaceC3048aMo12172C, C21574e.f74568b).getMedium(), C71323b.m223039a(C18515R.color.dialog__background_color, interfaceC3048aMo12172C, 0), 0L, null, 0.0f, C76975c.m241308e(-1739682416, true, new b(text), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cq1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20482l0.m59717h(text, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m59717h(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m59716g(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

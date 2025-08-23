package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ce1.Event;
import ce1.Experience;
import ce1.UserAccountFailed;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import java.util.UUID;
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
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import tz2.InterfaceC74590v;
import vq1.C78226i;

/* compiled from: UniversalProfileLoadingStateErrorScreen.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\r\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "pageNameDetailed", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "onRefresh", "g", "(Ljava/lang/String;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lmd3/a;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Landroidx/compose/ui/Modifier;", "modifier", "e", "(Lkotlin/jvm/functions/Function0;Lmd3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv1.r1 */
/* loaded from: classes18.dex */
public final class C88693r1 {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278633e(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, md3.AbstractC52073a r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C88693r1.m278633e(kotlin.jvm.functions.Function0, md3.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m278634f(Function0 function0, AbstractC52073a abstractC52073a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278633e(function0, abstractC52073a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m278635g(final String str, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> onRefresh, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-644879950);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRefresh) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-644879950, i15, -1, "com.eg.shareduicomponents.customerprofile.common.UniversalProfileLoadingStateErrorScreen (UniversalProfileLoadingStateErrorScreen.kt:41)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1913469825);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: zv1.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88693r1.m278636h();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
            String str2 = (String) objM256795d;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), 0.0f, 1, null), "errorContainer");
            interfaceC3048aMo12172C.mo12271u(1913479162);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 14) == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: zv1.o1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88693r1.m278637i(tracking, str);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, str2, false, false, (Function0) objMo12199O2, 6, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245677h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m278633e(onRefresh, null, null, interfaceC3048aMo12172C, (i15 >> 6) & 14, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zv1.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88693r1.m278638j(str, tracking, onRefresh, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final String m278636h() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: i */
    public static final Unit m278637i(InterfaceC74590v interfaceC74590v, String str) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, new UserAccountFailed(new Event(null, null, null, 7, null), new Experience("User Account", str)), null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m278638j(String str, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278635g(str, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

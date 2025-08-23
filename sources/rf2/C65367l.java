package rf2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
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
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import sy.LodgingComplexDialog;

/* compiled from: LodgingComplexFullScreenDialog.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lsy/k5;", "lodgingComplexDialog", "", "b", "(Lsy/k5;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rf2.l */
/* loaded from: classes19.dex */
public final class C65367l {
    /* renamed from: b */
    public static final void m204518b(@NotNull final LodgingComplexDialog lodgingComplexDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(lodgingComplexDialog, "lodgingComplexDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-682008258);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(lodgingComplexDialog) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-682008258, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.LodgingComplexFullScreenDialog (LodgingComplexFullScreenDialog.kt:22)");
            }
            float fM223050a = C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0);
            float fM223050a2 = C71327f.m223050a(C18515R.dimen.spacing__4x, interfaceC3048aMo12172C, 0);
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7349l(C3519q2.m15206a(Modifier.INSTANCE, "LodgingComplexFullScreenDialog"), fM223050a, fM223050a2), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<LodgingComplexDialog.Content> listM220589a = lodgingComplexDialog.m220589a();
            interfaceC3048aMo12172C.mo12271u(1196073220);
            if (listM220589a != null) {
                for (LodgingComplexDialog.Content content : listM220589a) {
                    LodgingComplexDialog.Title title = content.getTitle();
                    String text = title != null ? title.getText() : null;
                    interfaceC3048aMo12172C.mo12271u(1196074499);
                    if (text != null) {
                        C18400a1.m45685a(null, new EGDSTypographyAttributes(text, null, true, null, null, 0, 58, null), AbstractC52077e.i.f208233b, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3), 1);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, fM223050a2), interfaceC3048aMo12172C, 0);
                    List<String> listM220593a = content.m220593a();
                    interfaceC3048aMo12172C.mo12271u(1196086571);
                    if (listM220593a != null) {
                        Iterator<T> it = listM220593a.iterator();
                        while (it.hasNext()) {
                            C18400a1.m45685a(null, new EGDSTypographyAttributes((String) it.next(), null, true, null, null, 0, 58, null), AbstractC52077e.p.f208300b, interfaceC3048aMo12172C, (AbstractC52077e.p.f208309k << 6) | (EGDSTypographyAttributes.f58720g << 3), 1);
                            C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, fM223050a2), interfaceC3048aMo12172C, 0);
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rf2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65367l.m204519c(lodgingComplexDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m204519c(LodgingComplexDialog lodgingComplexDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204518b(lodgingComplexDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

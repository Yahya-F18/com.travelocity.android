package n72;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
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
import ge.EgdsBulletedList;
import ge.EgdsPlainText;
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
import lt.HelpArticleSearchError;
import md3.AbstractC52077e;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import qq1.C62942w;

/* compiled from: ArticleBySearchTermError.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Llt/d2;", "data", "", "b", "(Llt/d2;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n72.b */
/* loaded from: classes19.dex */
public final class C53814b {
    /* renamed from: b */
    public static final void m168673b(@NotNull final HelpArticleSearchError data, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-666984150);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-666984150, i15, -1, "com.eg.shareduicomponents.helpcenter.search.ArticleBySearchTermErrorView (ArticleBySearchTermError.kt:15)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Search Error");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18400a1.m45685a(null, new EGDSTypographyAttributes(data.getHelpArticleSearchSubHeading(), null, false, null, null, 0, 62, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            interfaceC3048aMo12172C.mo12271u(1756021976);
            for (HelpArticleSearchError.HelpArticleSearchErrorMessage helpArticleSearchErrorMessage : data.m142581a()) {
                EgdsPlainText egdsPlainText = helpArticleSearchErrorMessage.getEgdsPlainText();
                interfaceC3048aMo12172C.mo12271u(1756023867);
                if (egdsPlainText != null) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62942w.m195928b(egdsPlainText, null, 0, 0, null, interfaceC3048a2, 0, 30);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsBulletedList egdsBulletedList = helpArticleSearchErrorMessage.getEgdsBulletedList();
                interfaceC3048aMo12172C.mo12271u(1756028414);
                if (egdsBulletedList != null) {
                    C58214b.m182112b(null, egdsBulletedList, interfaceC3048aMo12172C, 0, 1);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n72.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53814b.m168674c(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m168674c(HelpArticleSearchError helpArticleSearchError, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m168673b(helpArticleSearchError, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

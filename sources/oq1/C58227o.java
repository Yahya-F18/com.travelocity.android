package oq1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import ge.EgdsTextIconLinkListItem;
import ge.EgdsTextIconListItem;
import ge.EgdsTextStandardListItem;
import ge.EgdsUnorderedList;
import java.util.ArrayList;
import java.util.List;
import ke.HttpURI;
import kotlin.C20513v1;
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
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qq1.C62915c0;
import qq1.C62934o;
import rz2.C66903q;
import s72.C68028d;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemView;

/* compiled from: EGDSUnorderedList.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lge/vb;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Lge/vb;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lge/vb$a;", "list", "Landroid/content/Context;", "context", "Luc3/j;", "n", "(Ljava/util/List;Landroid/content/Context;)Luc3/j;", "Lge/k9;", "g", "(Lge/k9;Landroidx/compose/runtime/a;I)V", "", "showWebView", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oq1.o */
/* loaded from: classes18.dex */
public final class C58227o {

    /* compiled from: EGDSUnorderedList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oq1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsTextIconListItem f231586d;

        public a(EgdsTextIconListItem egdsTextIconListItem) {
            this.f231586d = egdsTextIconListItem;
        }

        /* renamed from: a */
        public final void m182149a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(703688003, i14, -1, "com.eg.shareduicomponents.common.composable.egds.list.getUnorderedListStyle.<anonymous>.<anonymous>.<anonymous> (EGDSUnorderedList.kt:71)");
            }
            C62934o.m195910c(null, C58215c.m182116b(this.f231586d), 0.0f, new AbstractC52073a.d(null, null, 0, null, 15, null), interfaceC3048a, AbstractC52073a.d.f208128f << 9, 5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m182149a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSUnorderedList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oq1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsTextIconLinkListItem f231587d;

        public b(EgdsTextIconLinkListItem egdsTextIconLinkListItem) {
            this.f231587d = egdsTextIconLinkListItem;
        }

        /* renamed from: a */
        public final void m182150a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(696438752, i14, -1, "com.eg.shareduicomponents.common.composable.egds.list.getUnorderedListStyle.<anonymous>.<anonymous>.<anonymous> (EGDSUnorderedList.kt:82)");
            }
            C58227o.m182141g(this.f231587d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m182150a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m182139e(@NotNull final EgdsUnorderedList data, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1388443259);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1388443259, i16, -1, "com.eg.shareduicomponents.common.composable.egds.list.EGDSUnorderedList (EGDSUnorderedList.kt:37)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            List<EgdsUnorderedList.ListItem> listM88383c = data.m88383c();
            interfaceC3048aMo12172C.mo12271u(-1637762408);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM88383c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m182148n(data.m88383c(), context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18412c0.m45797c(new EGDSListAttributes(C68028d.m213498b(data.getSize()), (AbstractC75458j) objMo12199O), C3519q2.m15206a(modifier, "EGDSUnorderedList"), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58227o.m182140f(data, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m182140f(EgdsUnorderedList egdsUnorderedList, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m182139e(egdsUnorderedList, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m182141g(final EgdsTextIconLinkListItem egdsTextIconLinkListItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1968707338);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsTextIconLinkListItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1968707338, i15, -1, "com.eg.shareduicomponents.common.composable.egds.list.IconLinkText (EGDSUnorderedList.kt:91)");
            }
            interfaceC3048aMo12172C.mo12271u(790344691);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final HttpURI httpURI = egdsTextIconLinkListItem.getAction().getResource().getUri().getHttpURI();
            EgdsStandardLink egdsStandardLinkM182117c = C58215c.m182117c(egdsTextIconLinkListItem);
            interfaceC3048aMo12172C.mo12271u(790351794);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(httpURI) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(egdsTextIconLinkListItem);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: oq1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58227o.m182142h(httpURI, interfaceC74590vM234673a, egdsTextIconLinkListItem, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62915c0.m195844f(egdsStandardLinkM182117c, (Function0) objMo12199O2, null, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), null, interfaceC3048aMo12172C, 0, 20);
            boolean zM182145k = m182145k(interfaceC53449i1);
            String value = httpURI != null ? httpURI.getValue() : null;
            if (value == null) {
                value = "";
            }
            interfaceC3048aMo12172C.mo12271u(790361480);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: oq1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58227o.m182143i(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C20513v1.m59823i(zM182145k, value, (Function0) objMo12199O3, interfaceC3048aMo12172C, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58227o.m182144j(egdsTextIconLinkListItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m182142h(HttpURI httpURI, InterfaceC74590v interfaceC74590v, EgdsTextIconLinkListItem egdsTextIconLinkListItem, InterfaceC53449i1 interfaceC53449i1) {
        if (httpURI != null) {
            C68042r.m213549l(interfaceC74590v, egdsTextIconLinkListItem.getAction().getAnalytics().getClientSideAnalytics());
            m182146l(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m182143i(InterfaceC53449i1 interfaceC53449i1) {
        m182146l(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m182144j(EgdsTextIconLinkListItem egdsTextIconLinkListItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182141g(egdsTextIconLinkListItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final boolean m182145k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m182146l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final AbstractC75458j m182148n(List<EgdsUnorderedList.ListItem> list, Context context) {
        ArrayList arrayList = new ArrayList();
        for (EgdsUnorderedList.ListItem listItem : list) {
            EgdsTextStandardListItem egdsTextStandardListItem = listItem.getEgdsTextStandardListItem();
            if (egdsTextStandardListItem != null) {
                arrayList.addAll(C58215c.m182115a(egdsTextStandardListItem, context));
            }
            EgdsTextIconListItem egdsTextIconListItem = listItem.getEgdsTextIconListItem();
            if (egdsTextIconListItem != null) {
                arrayList.add(new EGDSListItemView(false, C76975c.m241306c(703688003, true, new a(egdsTextIconListItem)), 1, null));
            }
            EgdsTextIconLinkListItem egdsTextIconLinkListItem = listItem.getEgdsTextIconLinkListItem();
            if (egdsTextIconLinkListItem != null) {
                arrayList.add(new EGDSListItemView(false, C76975c.m241306c(696438752, true, new b(egdsTextIconLinkListItem)), 1, null));
            }
        }
        return new AbstractC75458j.d(arrayList);
    }
}

package oq1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18412c0;
import ge.EgdsNestedLevelOneList;
import ge.EgdsTextIconListItem;
import ge.EgdsTextIconsList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import s72.C68028d;
import uc3.AbstractC75458j;
import uc3.EGDSListIconItem;

/* compiled from: EGDSTextIconList.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lge/y9;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lge/y9;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "section", "Landroid/content/Context;", "context", "Luc3/j;", "d", "(Lge/y9;Landroid/content/Context;)Luc3/j;", "Lge/u9;", "item", "", "", "e", "(Lge/u9;Landroid/content/Context;)Ljava/util/List;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oq1.g */
/* loaded from: classes18.dex */
public final class C58219g {
    /* renamed from: b */
    public static final void m182123b(@NotNull final EgdsTextIconsList data, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1349150540);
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
                C3049b.m12472S(-1349150540, i16, -1, "com.eg.shareduicomponents.common.composable.egds.list.EGDSTextIconList (EGDSTextIconList.kt:22)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1480913678);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m182125d(data, context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18412c0.m45799e(C68028d.m213498b(data.getSize()), (AbstractC75458j) objMo12199O, C3519q2.m15206a(modifier, "EGDSTextIconList"), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58219g.m182124c(data, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m182124c(EgdsTextIconsList egdsTextIconsList, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m182123b(egdsTextIconsList, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC75458j m182125d(EgdsTextIconsList egdsTextIconsList, @NotNull Context context) {
        List<EgdsTextIconsList.ListItem> listM88518c;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (egdsTextIconsList != null && (listM88518c = egdsTextIconsList.m88518c()) != null) {
            Iterator<T> it = listM88518c.iterator();
            while (it.hasNext()) {
                arrayList.addAll(m182126e(((EgdsTextIconsList.ListItem) it.next()).getEgdsTextIconListItem(), context));
            }
        }
        return new AbstractC75458j.b(CollectionsKt.m123352q1(arrayList));
    }

    /* renamed from: e */
    public static final List<Object> m182126e(EgdsTextIconListItem egdsTextIconListItem, Context context) {
        EgdsTextIconListItem.Icon icon;
        Icon icon2;
        String token;
        Integer numM195973n;
        EgdsNestedLevelOneList egdsNestedLevelOneList;
        ArrayList arrayList = new ArrayList();
        if (egdsTextIconListItem != null && (icon = egdsTextIconListItem.getIcon()) != null && (icon2 = icon.getIcon()) != null && (token = icon2.getToken()) != null && (numM195973n = C62963h.m195973n(token, context, null, 2, null)) != null) {
            arrayList.add(new EGDSListIconItem(numM195973n.intValue(), egdsTextIconListItem.getText(), C68028d.m213497a(egdsTextIconListItem.getStyle())));
            EgdsTextIconListItem.NestedLevelOneList nestedLevelOneList = egdsTextIconListItem.getNestedLevelOneList();
            if (nestedLevelOneList != null && (egdsNestedLevelOneList = nestedLevelOneList.getEgdsNestedLevelOneList()) != null && !egdsNestedLevelOneList.m88136a().isEmpty()) {
                arrayList.addAll(C58222j.m182131b(egdsNestedLevelOneList, context));
            }
        }
        return arrayList;
    }
}

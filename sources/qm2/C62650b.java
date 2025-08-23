package qm2;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsBulletedList;
import ge.EgdsTextStandardListItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.qq0;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContent;
import p214em.ShoppingProductContentItem;

/* compiled from: ProductFamilyModuleList.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lem/x0;", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lem/x0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qm2.b */
/* loaded from: classes2.dex */
public final class C62650b {
    /* renamed from: b */
    public static final void m194970b(@NotNull final ShoppingProductContent shoppingProductContent, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(shoppingProductContent, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1428592499);
        if ((Integer.MIN_VALUE & i15) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(shoppingProductContent) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 1;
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
                C3049b.m12472S(1428592499, i16, -1, "com.eg.shareduicomponents.product.highlights.common.component.ProductFamilyModuleList (ProductFamilyModuleList.kt:15)");
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = shoppingProductContent.m74776d().iterator();
            while (it.hasNext()) {
                ShoppingProductContentItem.OnEGDSPlainText onEGDSPlainText = ((ShoppingProductContent.Item) it.next()).getShoppingProductContentItem().getOnEGDSPlainText();
                String text = onEGDSPlainText != null ? onEGDSPlainText.getText() : null;
                if (text == null) {
                    text = "";
                }
                arrayList.add(new EgdsBulletedList.ListItem("", new EgdsTextStandardListItem(text, null, null, null)));
            }
            C58214b.m182112b(C3519q2.m15206a(modifier, "FamilyModuleHighlightsList"), new EgdsBulletedList(null, qq0.f198549h, arrayList, ""), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qm2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62650b.m194971c(shoppingProductContent, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m194971c(ShoppingProductContent shoppingProductContent, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m194970b(shoppingProductContent, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

package oq1;

import android.content.Context;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsNestedLevelOneIconListItem;
import ge.EgdsNestedLevelOneList;
import ge.EgdsNestedLevelOneStandardListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.rq0;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import s72.C68028d;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListIconItem;
import uc3.EGDSListItem;
import uc3.EGDSListItemList;

/* compiled from: EGDSTextListSection.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lge/r5;", "list", "Landroid/content/Context;", "context", "", "Luc3/f;", "b", "(Lge/r5;Landroid/content/Context;)Ljava/util/List;", "Luc3/i;", "size", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luc3/i;Lge/r5;Landroid/content/Context;)Luc3/f;", "d", "(Luc3/i;Lge/r5;)Luc3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oq1.j */
/* loaded from: classes18.dex */
public final class C58222j {

    /* compiled from: EGDSTextListSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oq1.j$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f231574a;

        static {
            int[] iArr = new int[rq0.values().length];
            try {
                iArr[rq0.f199329i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rq0.f199327g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rq0.f199330j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[rq0.f199328h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f231574a = iArr;
        }
    }

    /* renamed from: a */
    public static final EGDSListItemList m182130a(AbstractC75457i abstractC75457i, EgdsNestedLevelOneList egdsNestedLevelOneList) {
        List<EgdsNestedLevelOneList.Item> listM88136a = egdsNestedLevelOneList.m88136a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88136a, 10));
        Iterator<T> it = listM88136a.iterator();
        while (it.hasNext()) {
            EgdsNestedLevelOneStandardListItem egdsNestedLevelOneStandardListItem = ((EgdsNestedLevelOneList.Item) it.next()).getEgdsNestedLevelOneStandardListItem();
            String text = egdsNestedLevelOneStandardListItem != null ? egdsNestedLevelOneStandardListItem.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new EGDSListItem(text, null, 2, null));
        }
        return new EGDSListItemList(new EGDSListAttributes(abstractC75457i, new AbstractC75458j.a(arrayList)));
    }

    @NotNull
    /* renamed from: b */
    public static final List<EGDSListItemList> m182131b(@NotNull EgdsNestedLevelOneList list, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        AbstractC75457i abstractC75457iM213498b = C68028d.m213498b(list.getSize());
        int i14 = a.f231574a[list.getType().ordinal()];
        if (i14 == 1) {
            arrayList.add(m182134e(abstractC75457iM213498b, list));
            return arrayList;
        }
        if (i14 == 2) {
            arrayList.add(m182130a(abstractC75457iM213498b, list));
            return arrayList;
        }
        if (i14 == 3) {
            arrayList.add(m182133d(abstractC75457iM213498b, list));
            return arrayList;
        }
        if (i14 != 4) {
            return arrayList;
        }
        arrayList.add(m182132c(abstractC75457iM213498b, list, context));
        return arrayList;
    }

    /* renamed from: c */
    public static final EGDSListItemList m182132c(AbstractC75457i abstractC75457i, EgdsNestedLevelOneList egdsNestedLevelOneList, Context context) {
        EgdsNestedLevelOneIconListItem.Icon icon;
        Icon icon2;
        String token;
        Integer numM195973n;
        List<EgdsNestedLevelOneList.Item> listM88136a = egdsNestedLevelOneList.m88136a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM88136a.iterator();
        while (it.hasNext()) {
            EgdsNestedLevelOneIconListItem egdsNestedLevelOneIconListItem = ((EgdsNestedLevelOneList.Item) it.next()).getEgdsNestedLevelOneIconListItem();
            EGDSListIconItem eGDSListIconItem = null;
            if (egdsNestedLevelOneIconListItem != null && (icon = egdsNestedLevelOneIconListItem.getIcon()) != null && (icon2 = icon.getIcon()) != null && (token = icon2.getToken()) != null && (numM195973n = C62963h.m195973n(token, context, null, 2, null)) != null) {
                eGDSListIconItem = new EGDSListIconItem(numM195973n.intValue(), egdsNestedLevelOneIconListItem.getText(), null, 4, null);
            }
            if (eGDSListIconItem != null) {
                arrayList.add(eGDSListIconItem);
            }
        }
        return new EGDSListItemList(new EGDSListAttributes(abstractC75457i, new AbstractC75458j.b(arrayList)));
    }

    /* renamed from: d */
    public static final EGDSListItemList m182133d(AbstractC75457i abstractC75457i, EgdsNestedLevelOneList egdsNestedLevelOneList) {
        List<EgdsNestedLevelOneList.Item> listM88136a = egdsNestedLevelOneList.m88136a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88136a, 10));
        Iterator<T> it = listM88136a.iterator();
        while (it.hasNext()) {
            EgdsNestedLevelOneStandardListItem egdsNestedLevelOneStandardListItem = ((EgdsNestedLevelOneList.Item) it.next()).getEgdsNestedLevelOneStandardListItem();
            String text = egdsNestedLevelOneStandardListItem != null ? egdsNestedLevelOneStandardListItem.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new EGDSListItem(text, null, 2, null));
        }
        return new EGDSListItemList(new EGDSListAttributes(abstractC75457i, new AbstractC75458j.c(arrayList)));
    }

    /* renamed from: e */
    public static final EGDSListItemList m182134e(AbstractC75457i abstractC75457i, EgdsNestedLevelOneList egdsNestedLevelOneList) {
        List<EgdsNestedLevelOneList.Item> listM88136a = egdsNestedLevelOneList.m88136a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88136a, 10));
        Iterator<T> it = listM88136a.iterator();
        while (it.hasNext()) {
            EgdsNestedLevelOneStandardListItem egdsNestedLevelOneStandardListItem = ((EgdsNestedLevelOneList.Item) it.next()).getEgdsNestedLevelOneStandardListItem();
            String text = egdsNestedLevelOneStandardListItem != null ? egdsNestedLevelOneStandardListItem.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new EGDSListItem(text, null, 2, null));
        }
        return new EGDSListItemList(new EGDSListAttributes(abstractC75457i, new AbstractC75458j.d(arrayList)));
    }
}

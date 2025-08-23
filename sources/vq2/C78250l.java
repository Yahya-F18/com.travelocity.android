package vq2;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jd3.C36530m;
import jd3.C36532o;
import jd3.EGDSTableHeader;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.e02;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import re.CompareCellContentFragment;
import re.CompareTextItemsFragment;

/* compiled from: TableSourceOps.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lvq2/l;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq2.l */
/* loaded from: classes2.dex */
public final class C78250l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TableSourceOps.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lvq2/l$a;", "", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lvq2/a;", "dataSource", "Ly0/v;", "b", "(ILjava/util/List;)Ly0/v;", "", "row", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V", "", "EmptyCellToken", "Ljava/lang/String;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq2.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m245797a(List<Object> row) {
            CompareTextItemsFragment compareTextItemsFragment;
            List<CompareTextItemsFragment.Item> listM200150a;
            CompareTextItemsFragment.Text text;
            EgdsStylizedText egdsStylizedText;
            int size = row.size();
            int i14 = 0;
            for (Object obj : row) {
                if ((obj instanceof CompareCellContentFragment) && (compareTextItemsFragment = ((CompareCellContentFragment) obj).getCompareTextItemsFragment()) != null && (listM200150a = compareTextItemsFragment.m200150a()) != null) {
                    for (CompareTextItemsFragment.Item item : listM200150a) {
                        String text2 = (item == null || (text = item.getText()) == null || (egdsStylizedText = text.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
                        if (text2 != null && text2.equals(FlightsConstants.MINUS_OPERATOR)) {
                            i14++;
                        }
                    }
                }
            }
            if (size == i14) {
                row.clear();
            }
        }

        @NotNull
        /* renamed from: b */
        public final SnapshotStateList<CompareDataSource> m245798b(int index, @NotNull List<CompareDataSource> dataSource) {
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            List<CompareDataSource> list = dataSource;
            ArrayList<List<Object>> arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CollectionsKt.m123358t1(((CompareDataSource) it.next()).getSource().getEgdsTableRowSource().m109150a()));
            }
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((CompareDataSource) it4.next()).getTheme());
            }
            List listT1 = CollectionsKt.m123358t1(arrayList2);
            for (List<Object> list2 : arrayList) {
                if (index < list2.size()) {
                    list2.remove(index);
                    C78250l.INSTANCE.m245797a(list2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList) {
                if (!((List) obj).isEmpty()) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList3, 10));
            int i14 = 0;
            for (Object obj2 : arrayList3) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                List list3 = (List) obj2;
                List list4 = list3;
                ArrayList arrayList5 = new ArrayList(C41064g.m123540y(list4, 10));
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    it5.next();
                    arrayList5.add(new EGDSTableHeader("", null, 2, null));
                }
                C36530m c36530m = new C36530m(arrayList5, list3);
                e02 e02Var = (e02) CollectionsKt.m123365x0(listT1, i14);
                if (e02Var == null) {
                    e02Var = e02.f190140i;
                }
                arrayList4.add(new CompareDataSource(new C36532o(c36530m), e02Var));
                i14 = i15;
            }
            return C53493s2.m167634u(arrayList4);
        }

        public Companion() {
        }
    }
}

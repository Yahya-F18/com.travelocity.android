package kotlin;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jd3.C36530m;
import jd3.C36532o;
import jd3.CellTemplate;
import jd3.EGDSTableCellAttributes;
import jd3.EGDSTableCellStyle;
import jd3.EGDSTableDataItem;
import jd3.EGDSTableHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.w72;
import org.jetbrains.annotations.NotNull;
import p479oj.RewardsTierProgressionFragment;

/* compiled from: TierProgressionTableMapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u0016\u001a#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lgo2/m;", "", "<init>", "()V", "Loj/u4;", "data", "Lgo2/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loj/u4;)Lgo2/l;", "Loj/u4$c;", "tier", "Lmd0/w72;", "type", "b", "(Loj/u4$c;Lmd0/w72;)Ljava/lang/Object;", "Lkotlin/Function1;", "Ljd3/j;", "Lkotlin/ParameterName;", "name", "dataItem", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/w72;)Lkotlin/jvm/functions/Function1;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: go2.m */
/* loaded from: classes2.dex */
public final class C30514m {

    /* compiled from: TierProgressionTableMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: go2.m$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113985a;

        static {
            int[] iArr = new int[w72.values().length];
            try {
                iArr[w72.f205292g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w72.f205293h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w72.f205294i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f113985a = iArr;
        }
    }

    /* renamed from: a */
    public final Function1<EGDSTableDataItem, Function2<InterfaceC3048a, Integer, Unit>> m91052a(w72 type) {
        int i14 = a.f113985a[type.ordinal()];
        if (i14 == 1) {
            return C90408s.m91067m();
        }
        if (i14 == 2) {
            return C90408s.m91069o();
        }
        if (i14 == 3) {
            return C90408s.m91063i();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public final Object m91053b(RewardsTierProgressionFragment.Tier tier, w72 type) {
        int i14 = a.f113985a[type.ordinal()];
        if (i14 == 1) {
            return tier.getBadge().getEGDSLoyaltyBadgeFragment();
        }
        if (i14 == 2) {
            return tier.getTripElementRange();
        }
        if (i14 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public final TierProgressionTable m91054c(@NotNull RewardsTierProgressionFragment data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<RewardsTierProgressionFragment.Header> listM180638a = data.m180638a();
        if (listM180638a == null || listM180638a.isEmpty() || data.m180639b().isEmpty()) {
            return null;
        }
        List<RewardsTierProgressionFragment.Header> listM180638a2 = data.m180638a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM180638a2, 10));
        Iterator<T> it = listM180638a2.iterator();
        while (it.hasNext()) {
            arrayList.add(new EGDSTableHeader(((RewardsTierProgressionFragment.Header) it.next()).getTitle(), null, 2, null));
        }
        List listQ1 = CollectionsKt.m123352q1(arrayList);
        List<RewardsTierProgressionFragment.Tier> listM180639b = data.m180639b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM180639b, 10));
        for (RewardsTierProgressionFragment.Tier tier : listM180639b) {
            List<RewardsTierProgressionFragment.Header> listM180638a3 = data.m180638a();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it4 = listM180638a3.iterator();
            while (it4.hasNext()) {
                Object objM91053b = m91053b(tier, ((RewardsTierProgressionFragment.Header) it4.next()).getContentType());
                if (objM91053b != null) {
                    arrayList3.add(objM91053b);
                }
            }
            arrayList2.add(new C36532o(new C36530m(listQ1, CollectionsKt.m123352q1(arrayList3))));
        }
        List listQ12 = CollectionsKt.m123352q1(arrayList2);
        List<RewardsTierProgressionFragment.Header> listM180638a4 = data.m180638a();
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM180638a4, 10));
        Iterator<T> it5 = listM180638a4.iterator();
        while (it5.hasNext()) {
            arrayList4.add(new CellTemplate(C90408s.m91065k(), m91052a(((RewardsTierProgressionFragment.Header) it5.next()).getContentType()), new EGDSTableCellAttributes(new EGDSTableCellStyle(InterfaceC3070c.INSTANCE.m12805h(), 0.0f, null, 6, null), null, 2, null)));
        }
        return new TierProgressionTable(listQ12, arrayList4);
    }
}

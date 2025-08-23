package p22;

import android.content.Context;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import er.FlightsAncillarySelectFragment;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qr1.C62963h;
import re.IconFragment;
import s72.C68042r;
import sb3.IconData;
import sb3.Option;
import tz2.InterfaceC74590v;

/* compiled from: FlightsJourneyDropdown.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ler/o;", "flightsAncillarySelectFragment", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "", "onOptionSelected", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ler/o;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lge/v0$c;", "selectOptions", "Ljava/util/ArrayList;", "Lsb3/t;", "Lkotlin/collections/ArrayList;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/ArrayList;", "dropdownFilterOptions", "Lge/c0;", "g", "(Lsb3/t;Ljava/util/List;)Lge/c0;", "Lre/kx;", "Landroid/content/Context;", "context", "Lsb3/s;", "h", "(Lre/kx;Landroid/content/Context;)Lsb3/s;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p22.c */
/* loaded from: classes19.dex */
public final class C59373c {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"UnrememberedMutableState"})
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m185779c(@org.jetbrains.annotations.NotNull final er.FlightsAncillarySelectFragment r23, int r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p22.C59373c.m185779c(er.o, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m185780d(List list, InterfaceC74590v interfaceC74590v, Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EgdsBasicOption egdsBasicOptionM185783g = m185783g(it, list);
        if (egdsBasicOptionM185783g != null) {
            EgdsBasicOption.ChangeAnalytics changeAnalytics = egdsBasicOptionM185783g.getChangeAnalytics();
            C68042r.m213549l(interfaceC74590v, changeAnalytics != null ? changeAnalytics.getClientSideAnalytics() : null);
            function1.invoke(Integer.valueOf(Integer.parseInt(it.getIdentifier())));
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m185781e(FlightsAncillarySelectFragment flightsAncillarySelectFragment, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m185779c(flightsAncillarySelectFragment, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final ArrayList<Option> m185782f(List<EgdsBasicSelect.Option> list) {
        ArrayList<Option> arrayList = new ArrayList<>();
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            EgdsBasicOption egdsBasicOption = ((EgdsBasicSelect.Option) obj).getEgdsBasicOption();
            if (egdsBasicOption != null) {
                arrayList.add(new Option(egdsBasicOption.getLabel(), String.valueOf(i14)));
            }
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: g */
    public static final EgdsBasicOption m185783g(Option option, List<EgdsBasicSelect.Option> list) {
        Object next;
        EgdsBasicOption egdsBasicOption;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicOption egdsBasicOption2 = ((EgdsBasicSelect.Option) next).getEgdsBasicOption();
            if (Intrinsics.m123810e(egdsBasicOption2 != null ? egdsBasicOption2.getLabel() : null, option.getLabel())) {
                break;
            }
        }
        EgdsBasicSelect.Option option2 = (EgdsBasicSelect.Option) next;
        if (option2 == null || (egdsBasicOption = option2.getEgdsBasicOption()) == null) {
            return null;
        }
        return egdsBasicOption;
    }

    /* renamed from: h */
    public static final IconData m185784h(IconFragment iconFragment, Context context) {
        Integer numM195971l = C62963h.m195971l(iconFragment.getId(), context, "icon__");
        if (numM195971l != null) {
            return new IconData(numM195971l.intValue(), iconFragment.getDescription(), null, 4, null);
        }
        return null;
    }
}

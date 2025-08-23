package dh3;

import androidx.compose.foundation.lazy.InterfaceC2252x;
import c02.AbstractC7318s;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m02.C45783m2;
import m02.ListCollectionDiscoveryStyle;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import qc3.EnumC62199a;
import sb3.EnumC68177b;
import ug3.InterfaceC75622c;
import uz2.AbstractC76863d;
import zz1.DiscoveryCardsProperties;

/* compiled from: CollectionLodgingLazyListScope.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aY\u0010\u0010\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "pageName", "Luz2/d;", "Lfo/b$r;", "result", "Lkotlin/Function1;", "Lug3/c$b;", "", "onAction", "Ldh3/f;", "collectionLodgingListPaddings", "", "keepPriceOrder", "b", "(Landroidx/compose/foundation/lazy/x;ILjava/lang/String;Luz2/d;Lkotlin/jvm/functions/Function1;Ldh3/f;Z)V", "merchandising_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh3.e */
/* loaded from: classes6.dex */
public final class C21860e {
    /* renamed from: b */
    public static final void m64181b(@NotNull InterfaceC2252x interfaceC2252x, int i14, @NotNull final String pageName, @NotNull final AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> result, @NotNull final Function1<? super InterfaceC75622c.CollectionLodgingListAction, Unit> onAction, CollectionLodgingListPaddings collectionLodgingListPaddings, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        C45783m2.m144254d(interfaceC2252x, result, "CollectionsModule" + i14, new ListCollectionDiscoveryStyle(new DiscoveryCardsProperties(nh0.f196374h, EnumC68177b.f272713e, null, null, EnumC62199a.f247568e, false, null, false, null, false, null, null, null, false, 16364, null), new DiscoveryModuleProperties(null, null, null, false, null, collectionLodgingListPaddings != null ? collectionLodgingListPaddings.getHorizontalPadding() : null, null, 95, null), collectionLodgingListPaddings != null ? collectionLodgingListPaddings.getCardsVerticalArrangement() : null, z14, null), null, new Function1() { // from class: dh3.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C21860e.m64182c(result, onAction, pageName, (AbstractC7318s) obj);
            }
        }, 8, null);
    }

    /* renamed from: c */
    public static final Unit m64182c(AbstractC76863d abstractC76863d, Function1 function1, String str, AbstractC7318s interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        AbstractC76863d.Success success = abstractC76863d instanceof AbstractC76863d.Success ? (AbstractC76863d.Success) abstractC76863d : null;
        if (success != null) {
            function1.invoke(new InterfaceC75622c.CollectionLodgingListAction(((CollectionLodgingCarouselComponentLoadQuery.Data) success.mo240752a()).getCollectionLodgingCarousel(), interaction, str));
        }
        return Unit.f159932a;
    }
}

package lt1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wb3.AbstractC79138a;
import wb3.EGDSBannerLink;

/* compiled from: UIBannerExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "Lke/h3$a;", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "Lwb3/a;", "b", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lwb3/a;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lt1.o */
/* loaded from: classes18.dex */
public final class C45282o {
    /* renamed from: b */
    public static final AbstractC79138a m143004b(@NotNull List<UiBanner.Action> list, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            final UiLinkAction uiLinkAction = ((UiBanner.Action) it.next()).getUiLinkAction();
            String accessibility = uiLinkAction.getAccessibility();
            AbstractC79138a.Link link = accessibility != null ? new AbstractC79138a.Link(new EGDSBannerLink(accessibility, new Function0() { // from class: lt1.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C45282o.m143005c(onLinkClick, uiLinkAction);
                }
            })) : null;
            if (link != null) {
                arrayList.add(link);
            }
        }
        AbstractC79138a.Link link2 = (AbstractC79138a.Link) CollectionsKt.firstOrNull(arrayList);
        if (link2 == null) {
            return null;
        }
        if (arrayList.size() > 1) {
            return new AbstractC79138a.StackedLinks(link2.getLink(), ((AbstractC79138a.Link) arrayList.get(1)).getLink());
        }
        return link2;
    }

    /* renamed from: c */
    public static final Unit m143005c(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(uiLinkAction);
        return Unit.f159932a;
    }
}

package n72;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j72.AbstractC36213a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.C43216e;
import l72.C43225n;
import lt.ArticleLink;
import lt.MoreHelpArticles;
import org.jetbrains.annotations.NotNull;
import p358jt.ArticlesBySearchTermQuery;
import uz2.AbstractC76863d;

/* compiled from: ArticlesBySearchTerm.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/d$c;", "state", "Lkotlin/Function1;", "Lj72/a;", "", "onArticleLinkClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n72.e */
/* loaded from: classes19.dex */
public final class C53817e {
    /* renamed from: c */
    public static final void m168677c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ArticlesBySearchTermQuery.Data>> state, @NotNull final Function1<? super AbstractC36213a, Unit> onArticleLinkClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onArticleLinkClick, "onArticleLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1841586308);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onArticleLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1841586308, i15, -1, "com.eg.shareduicomponents.helpcenter.search.ArticlesBySearchTerm (ArticlesBySearchTerm.kt:17)");
            }
            AbstractC76863d<ArticlesBySearchTermQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(829952745);
                ArticlesBySearchTermQuery.ArticlesBySearchTerm articlesBySearchTerm = ((ArticlesBySearchTermQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchHelpArticles().getArticlesBySearchTerm();
                if (articlesBySearchTerm.getHelpArticleSearchError() != null) {
                    interfaceC3048aMo12172C.mo12271u(-287477588);
                    C53814b.m168673b(articlesBySearchTerm.getHelpArticleSearchError(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit = Unit.f159932a;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-287356533);
                    MoreHelpArticles moreHelpArticles = articlesBySearchTerm.getMoreHelpArticles();
                    if (moreHelpArticles != null) {
                        interfaceC3048aMo12172C.mo12271u(-173096763);
                        boolean z14 = (i15 & 112) == 32;
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: n72.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C53817e.m168678d(onArticleLinkClick, (ArticleLink) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C43216e.m136386e(moreHelpArticles, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(830911172);
                C43225n.m136412b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-111776537);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(830979434);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n72.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53817e.m168679e(state, onArticleLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m168678d(Function1 function1, ArticleLink articleLink) {
        Intrinsics.checkNotNullParameter(articleLink, "articleLink");
        function1.invoke(new AbstractC36213a.ByArticleID(articleLink.getHelpArticleId(), articleLink.getProduct(), articleLink.getProductId()));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m168679e(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m168677c(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

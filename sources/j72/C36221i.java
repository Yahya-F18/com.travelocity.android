package j72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import h72.C31485b;
import j72.AbstractC36213a;
import j72.C36221i;
import k72.C38802a0;
import k72.C38809d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43220i;
import lt.ArticleByIDContent;
import lt.HelpArticleClickStreamAnalytics;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpArticlesQuery;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: HelpArticles.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/h$c;", "state", "Lj72/a;", "initialInput", "Ll72/i;", "actionHandler", "", PhoneLaunchActivity.TAG, "(Ln0/d3;Lj72/a;Ll72/i;Landroidx/compose/runtime/a;II)V", "helpArticlesQueryData", "h", "(Ljt/h$c;Lj72/a;Ll72/i;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "articleSearchType", "Llt/i$c;", "helpArticleClickStreamAnalytics", "r", "(Ltz2/v;Lj72/a;Llt/i$c;)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j72.i */
/* loaded from: classes19.dex */
public final class C36221i {

    /* compiled from: HelpArticles.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j72.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC36213a f138984d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC43220i f138985e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<ArticleByIDContent.HelpArticleClickStreamAnalytics> f138986f;

        public a(AbstractC36213a abstractC36213a, InterfaceC43220i interfaceC43220i, InterfaceC53449i1<ArticleByIDContent.HelpArticleClickStreamAnalytics> interfaceC53449i1) {
            this.f138984d = abstractC36213a;
            this.f138985e = interfaceC43220i;
            this.f138986f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m108340h(InterfaceC53449i1 interfaceC53449i1, ArticleByIDContent.HelpArticleClickStreamAnalytics it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C36221i.m108336p(interfaceC53449i1, it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m108341g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1578883400, i14, -1, "com.eg.shareduicomponents.helpcenter.helparticles.HelpArticlesQueryResponseHandler.<anonymous>.<anonymous> (HelpArticles.kt:87)");
            }
            AbstractC36213a abstractC36213a = this.f138984d;
            interfaceC3048a.mo12271u(1578446845);
            final InterfaceC53449i1<ArticleByIDContent.HelpArticleClickStreamAnalytics> interfaceC53449i1 = this.f138986f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: j72.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36221i.a.m108340h(interfaceC53449i1, (ArticleByIDContent.HelpArticleClickStreamAnalytics) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C38802a0.m115996f(abstractC36213a, (Function1) objMo12199O, this.f138985e, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m108341g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m108326f(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<HelpArticlesQuery.Data>> state, AbstractC36213a abstractC36213a, @NotNull InterfaceC43220i actionHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final InterfaceC43220i interfaceC43220i;
        final AbstractC36213a abstractC36213a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1215855433);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC36213a) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC43220i = actionHandler;
            abstractC36213a2 = abstractC36213a;
        } else {
            if (i17 != 0) {
                abstractC36213a = null;
            }
            AbstractC36213a abstractC36213a3 = abstractC36213a;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1215855433, i16, -1, "com.eg.shareduicomponents.helpcenter.helparticles.HelpArticles (HelpArticles.kt:38)");
            }
            AbstractC76863d<HelpArticlesQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1603966762);
                m108328h((HelpArticlesQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), abstractC36213a3, actionHandler, interfaceC3048aMo12172C, i16 & 1008, 0);
                interfaceC43220i = actionHandler;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC43220i = actionHandler;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-1603726977);
                    C38809d0.m116015c(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1603665814);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            abstractC36213a2 = abstractC36213a3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j72.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36221i.m108327g(state, abstractC36213a2, interfaceC43220i, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m108327g(InterfaceC53426d3 interfaceC53426d3, AbstractC36213a abstractC36213a, InterfaceC43220i interfaceC43220i, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108326f(interfaceC53426d3, abstractC36213a, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m108328h(@org.jetbrains.annotations.NotNull final p358jt.HelpArticlesQuery.Data r25, j72.AbstractC36213a r26, @org.jetbrains.annotations.NotNull final l72.InterfaceC43220i r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.C36221i.m108328h(jt.h$c, j72.a, l72.i, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m108329i(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m108338r(interfaceC74590v, m108332l(interfaceC53449i1), m108335o(interfaceC53449i12));
        m108333m(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m108330j(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m108338r(interfaceC74590v, m108332l(interfaceC53449i1), m108335o(interfaceC53449i12));
        m108333m(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m108331k(HelpArticlesQuery.Data data, AbstractC36213a abstractC36213a, InterfaceC43220i interfaceC43220i, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108328h(data, abstractC36213a, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final AbstractC36213a m108332l(InterfaceC53449i1<AbstractC36213a> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m108333m(InterfaceC53449i1<AbstractC36213a> interfaceC53449i1, AbstractC36213a abstractC36213a) {
        interfaceC53449i1.setValue(abstractC36213a);
    }

    /* renamed from: n */
    public static final Unit m108334n(InterfaceC53449i1 interfaceC53449i1, AbstractC36213a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m108333m(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final ArticleByIDContent.HelpArticleClickStreamAnalytics m108335o(InterfaceC53449i1<ArticleByIDContent.HelpArticleClickStreamAnalytics> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m108336p(InterfaceC53449i1<ArticleByIDContent.HelpArticleClickStreamAnalytics> interfaceC53449i1, ArticleByIDContent.HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics) {
        interfaceC53449i1.setValue(helpArticleClickStreamAnalytics);
    }

    /* renamed from: r */
    public static final void m108338r(@NotNull InterfaceC74590v tracking, AbstractC36213a abstractC36213a, ArticleByIDContent.HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics) {
        String productId;
        String category;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (helpArticleClickStreamAnalytics == null) {
            if (abstractC36213a instanceof AbstractC36213a.ByArticleID) {
                String productId2 = ((AbstractC36213a.ByArticleID) abstractC36213a).getProductId();
                if (productId2 != null) {
                    C31485b.m93680d(tracking, productId2);
                    return;
                }
                return;
            }
            if (abstractC36213a instanceof AbstractC36213a.ByArticleProduct) {
                String productId3 = ((AbstractC36213a.ByArticleProduct) abstractC36213a).getProductId();
                if (productId3 != null) {
                    C31485b.m93680d(tracking, productId3);
                    return;
                }
                return;
            }
            if (!(abstractC36213a instanceof AbstractC36213a.ByArticleCategory) || (category = ((AbstractC36213a.ByArticleCategory) abstractC36213a).getCategory()) == null) {
                return;
            }
            C31485b.m93680d(tracking, category);
            return;
        }
        HelpArticleClickStreamAnalytics.Article article = helpArticleClickStreamAnalytics.getHelpArticleClickStreamAnalytics().getArticle();
        if (article != null) {
            if (abstractC36213a instanceof AbstractC36213a.ByArticleID) {
                String productId4 = ((AbstractC36213a.ByArticleID) abstractC36213a).getProductId();
                if (productId4 != null) {
                    String articleGroup = article.getOnHelpArticleEventPayload().getArticleGroup();
                    if (articleGroup == null) {
                        articleGroup = "";
                    }
                    String articleName = article.getOnHelpArticleEventPayload().getArticleName();
                    C31485b.m93678b(tracking, articleGroup, productId4, articleName != null ? articleName : "");
                    return;
                }
                return;
            }
            if (!(abstractC36213a instanceof AbstractC36213a.ByArticleProduct) || (productId = ((AbstractC36213a.ByArticleProduct) abstractC36213a).getProductId()) == null) {
                return;
            }
            String articleGroup2 = article.getOnHelpArticleEventPayload().getArticleGroup();
            if (articleGroup2 == null) {
                articleGroup2 = "";
            }
            String articleName2 = article.getOnHelpArticleEventPayload().getArticleName();
            C31485b.m93678b(tracking, articleGroup2, productId, articleName2 != null ? articleName2 : "");
        }
    }
}

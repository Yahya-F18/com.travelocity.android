package k72;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import h72.C31485b;
import i72.C33800s0;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import j72.AbstractC36213a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l72.C43218g;
import l72.C43225n;
import l72.HelpCenterUrlParams;
import l72.InterfaceC43220i;
import lt.ArticleByIDContent;
import lt.ArticleOrderList;
import lt.ArticleSpannableText;
import lt.ArticleUnorderedList;
import lt.MoreAboutFragment;
import md0.uh1;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p358jt.ArticleByIDQuery;
import p658v0.C76975c;
import qq1.C62919e0;
import qq1.C62938s;
import qq1.C62942w;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: ArticleById.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\f\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0015\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u001a\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001f\u001a]\u0010*\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010&\u001a\u00020%2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0004\b*\u0010+\u001a+\u0010,\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b,\u0010\u0013\u001a\u0015\u0010/\u001a\u00020.*\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/b$c;", "state", "Lkotlin/Function1;", "Lj72/a;", "", "onArticleLinkClick", "Llt/i$c;", "onHelpArticleClickStreamAnalytics", "Ll72/i;", "actionHandler", "o", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ll72/i;Landroidx/compose/runtime/a;I)V", "Ljt/b$a;", "data", "q", "(Ljt/b$a;Lkotlin/jvm/functions/Function1;Ll72/i;Landroidx/compose/runtime/a;I)V", "s", "(Ljt/b$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Llt/i;", "z", "(Llt/i;Lkotlin/jvm/functions/Function1;Ll72/i;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "", "showContactUs", Defaults.ABLY_VERSION_PARAM, "(Ln0/i1;Ll72/i;Landroidx/compose/runtime/a;I)V", "Lke/s3$b;", "urlResource", "J", "(Lke/s3$b;)Z", "K", "Ltz2/v;", "tracking", "Lke/s3;", "uiLinkAction", "Landroid/content/Context;", "context", "", "product", "productId", "I", "(Ltz2/v;Lke/s3;Lkotlin/jvm/functions/Function1;Landroid/content/Context;Ln0/i1;Ljava/lang/String;Ljava/lang/String;)V", "F", "Lmd0/um0;", "Lmd3/a;", "L", "(Lmd0/um0;)Lmd3/a;", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k72.r */
/* loaded from: classes19.dex */
public final class C38836r {

    /* compiled from: ArticleById.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.ArticleByIdKt$ArticleByIdView$1$1", m123675f = "ArticleById.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: k72.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f150233d;

        /* renamed from: e */
        public final /* synthetic */ ArticleByIDQuery.ArticlesById f150234e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f150235f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArticleByIDQuery.ArticlesById articlesById, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f150234e = articlesById;
            this.f150235f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f150234e, this.f150235f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArticleByIDContent.HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics;
            C23268a.m68194g();
            if (this.f150233d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ArticleByIDContent articleByIDContent = this.f150234e.getArticleByIDContent();
            if (articleByIDContent != null && (helpArticleClickStreamAnalytics = articleByIDContent.getHelpArticleClickStreamAnalytics()) != null) {
                C31485b.m93683g(this.f150235f, helpArticleClickStreamAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ArticleById.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k72.r$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC43220i f150236d;

        public b(InterfaceC43220i interfaceC43220i) {
            this.f150236d = interfaceC43220i;
        }

        /* renamed from: a */
        public final void m116093a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1242605262, i14, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.ContactUsSheet.<anonymous> (ArticleById.kt:281)");
            }
            C33800s0.m100499b(null, null, null, null, false, null, null, null, C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b)), this.f150236d, interfaceC3048a, 0, SuggestionResultType.REGION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m116093a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ArticleById.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k72.r$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f150237a;

        static {
            int[] iArr = new int[um0.values().length];
            try {
                iArr[um0.f202300g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[um0.f202301h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[um0.f202302i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[um0.f202303j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[um0.f202304k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[um0.f202305l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[um0.f202306m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[um0.f202307n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f150237a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m116055A(InterfaceC74590v interfaceC74590v, Function1 function1, Context context, InterfaceC53449i1 interfaceC53449i1, ArticleByIDContent articleByIDContent, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m116063I(interfaceC74590v, it, function1, context, interfaceC53449i1, articleByIDContent.getProductTitle(), articleByIDContent.getProductId());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m116056B(InterfaceC74590v interfaceC74590v, EgdsInlineLink egdsInlineLink, Function1 function1, Context context, InterfaceC53449i1 interfaceC53449i1, ArticleByIDContent articleByIDContent) {
        m116063I(interfaceC74590v, egdsInlineLink.getLinkAction().getUiLinkAction(), function1, context, interfaceC53449i1, articleByIDContent.getProductTitle(), articleByIDContent.getProductId());
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m116057C(InterfaceC74590v interfaceC74590v, Function1 function1, Context context, InterfaceC53449i1 interfaceC53449i1, ArticleByIDContent articleByIDContent, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        m116063I(interfaceC74590v, uiLinkAction, function1, context, interfaceC53449i1, articleByIDContent.getProductTitle(), articleByIDContent.getProductId());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m116058D(InterfaceC74590v interfaceC74590v, Function1 function1, Context context, InterfaceC53449i1 interfaceC53449i1, ArticleByIDContent articleByIDContent, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        m116063I(interfaceC74590v, uiLinkAction, function1, context, interfaceC53449i1, articleByIDContent.getProductTitle(), articleByIDContent.getProductId());
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m116059E(ArticleByIDContent articleByIDContent, Function1 function1, InterfaceC43220i interfaceC43220i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116092z(articleByIDContent, function1, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public static final void m116060F(final ArticleByIDQuery.ArticlesById articlesById, final Function1<? super AbstractC36213a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        String str;
        int i15;
        char c14;
        C62959d c62959dM195969j;
        ArticleByIDContent.Category category;
        int i16;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(282422132);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(articlesById) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i18 = i17;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(282422132, i18, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.Footer (ArticleById.kt:335)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Article By ID Footer");
            int i19 = 6;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            ArticleByIDContent articleByIDContent = articlesById.getArticleByIDContent();
            String moreAboutCategory = articleByIDContent != null ? articleByIDContent.getMoreAboutCategory() : null;
            interfaceC3048aMo12172C.mo12271u(-260751284);
            if (moreAboutCategory == null) {
                str = 0;
                i15 = 0;
            } else {
                str = 0;
                i15 = 0;
                C62942w.m195928b(new EgdsPlainText(moreAboutCategory, null), null, 0, 0, null, interfaceC3048aMo12172C, 0, 30);
            }
            interfaceC3048aMo12172C.mo12262r();
            ArticleByIDContent articleByIDContent2 = articlesById.getArticleByIDContent();
            List<ArticleByIDContent.Category> listM142671a = articleByIDContent2 != null ? articleByIDContent2.m142671a() : str;
            interfaceC3048aMo12172C.mo12271u(-260746406);
            if (listM142671a != null) {
                for (ArticleByIDContent.Category category2 : listM142671a) {
                    C2008g.f fVarM7424e2 = C2008g.f10113a.m7424e();
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(fVarM7424e2, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, i19);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i15);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2038p1 c2038p12 = C2038p1.f10238a;
                    MoreAboutFragment.Icon icon2 = category2.getMoreAboutFragment().getIcon();
                    if (icon2 == null || (icon = icon2.getIcon()) == null) {
                        c14 = 2;
                        c62959dM195969j = str;
                    } else {
                        c14 = 2;
                        c62959dM195969j = C62963h.m195969j(icon, uh1.EXTRA_SMALL, str, 2, str);
                    }
                    interfaceC3048aMo12172C.mo12271u(1588252415);
                    if (c62959dM195969j != null) {
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        category = category2;
                        i16 = 6;
                        C62963h.m195963d(null, c62959dM195969j, Integer.valueOf(C18515R.color.fill_action__default), null, null, null, interfaceC3048a2, C62959d.f251130g << 3, 57);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                    } else {
                        category = category2;
                        i16 = 6;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    String headingText = category.getMoreAboutFragment().getHeadingText();
                    interfaceC3048aMo12172C.mo12271u(1588264054);
                    final ArticleByIDContent.Category category3 = category;
                    int i24 = (interfaceC3048aMo12172C.mo12203Q(tracking) ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(articlesById) ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(category3) ? 1 : 0) | ((i18 & 112) == 32 ? 1 : i15);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (i24 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: k72.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C38836r.m116061G(tracking, articlesById, category3, function1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C43218g.m136394b(headingText, "", (Function0) objMo12199O, interfaceC3048aMo12172C, 48);
                    interfaceC3048aMo12172C.mo12244l();
                    i19 = i16;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38836r.m116062H(articlesById, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m116061G(InterfaceC74590v interfaceC74590v, ArticleByIDQuery.ArticlesById articlesById, ArticleByIDContent.Category category, Function1 function1) {
        C31485b.m93677a(interfaceC74590v, articlesById.getArticleByIDContent().getHelpArticleClickStreamAnalytics(), category.getMoreAboutFragment().getHeadingText());
        function1.invoke(new AbstractC36213a.ByArticleCategory(category.getMoreAboutFragment().getHeadingText()));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m116062H(ArticleByIDQuery.ArticlesById articlesById, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116060F(articlesById, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m116063I(@NotNull InterfaceC74590v tracking, @NotNull UiLinkAction uiLinkAction, @NotNull Function1<? super AbstractC36213a, Unit> onArticleLinkClick, @NotNull Context context, @NotNull InterfaceC53449i1<Boolean> showContactUs, String str, String str2) {
        String strI1;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        Intrinsics.checkNotNullParameter(onArticleLinkClick, "onArticleLinkClick");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(showContactUs, "showContactUs");
        UiLinkAction.Resource resource = uiLinkAction.getResource();
        String value = uiLinkAction.getResource().getUri().getValue();
        if (m116064J(resource)) {
            strI1 = StringsKt.m130330i1(value, AgentHeaderCreator.AGENT_DIVIDER, null, 2, null);
            onArticleLinkClick.invoke(new AbstractC36213a.ByArticleID(strI1, str, str2));
        } else {
            if (m116065K(resource)) {
                showContactUs.setValue(Boolean.TRUE);
            } else {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(value)));
            }
            strI1 = "";
        }
        if (str == null) {
            str = strI1;
        }
        C31485b.m93679c(tracking, strI1, str, str2, value);
    }

    /* renamed from: J */
    public static final boolean m116064J(UiLinkAction.Resource resource) {
        String relativePath;
        HttpURI httpURI = resource.getUri().getHttpURI();
        if (httpURI != null && (relativePath = httpURI.getRelativePath()) != null) {
            List<String> listM136407a = HelpCenterUrlParams.a.f172800a.m136407a();
            if ((listM136407a instanceof Collection) && listM136407a.isEmpty()) {
                return false;
            }
            Iterator<T> it = listM136407a.iterator();
            while (it.hasNext()) {
                if (StringsKt.m130301U(relativePath, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: K */
    public static final boolean m116065K(UiLinkAction.Resource resource) {
        String relativePath;
        HttpURI httpURI = resource.getUri().getHttpURI();
        if (httpURI != null && (relativePath = httpURI.getRelativePath()) != null) {
            List<String> listM136408a = HelpCenterUrlParams.b.f172803a.m136408a();
            if ((listM136408a instanceof Collection) && listM136408a.isEmpty()) {
                return false;
            }
            Iterator<T> it = listM136408a.iterator();
            while (it.hasNext()) {
                if (StringsKt.m130301U(relativePath, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: L */
    public static final AbstractC52073a m116066L(um0 um0Var) {
        switch (um0Var == null ? -1 : c.f150237a[um0Var.ordinal()]) {
            case 1:
                return new AbstractC52073a.g(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 2:
                return new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 3:
                return new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 4:
                return new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 5:
                return new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 6:
                return new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 7:
                return new AbstractC52073a.a(EnumC52076d.f208149f, null, 0, null, 14, null);
            case 8:
                return new AbstractC52073a.a(EnumC52076d.f208149f, null, 0, null, 14, null);
            default:
                return new AbstractC52073a.a(EnumC52076d.f208148e, null, 0, null, 14, null);
        }
    }

    /* renamed from: o */
    public static final void m116081o(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ArticleByIDQuery.Data>> state, @NotNull final Function1<? super AbstractC36213a, Unit> onArticleLinkClick, @NotNull final Function1<? super ArticleByIDContent.HelpArticleClickStreamAnalytics, Unit> onHelpArticleClickStreamAnalytics, @NotNull final InterfaceC43220i actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ArticleByIDContent.HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onArticleLinkClick, "onArticleLinkClick");
        Intrinsics.checkNotNullParameter(onHelpArticleClickStreamAnalytics, "onHelpArticleClickStreamAnalytics");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1110451384);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onArticleLinkClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onHelpArticleClickStreamAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1110451384, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.ArticleById (ArticleById.kt:63)");
            }
            AbstractC76863d<ArticleByIDQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1498604912);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                m116083q(((ArticleByIDQuery.Data) success.mo240752a()).getSearchHelpArticles().getArticlesById(), onArticleLinkClick, actionHandler, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | (i15 & 112));
                ArticleByIDContent articleByIDContent = ((ArticleByIDQuery.Data) success.mo240752a()).getSearchHelpArticles().getArticlesById().getArticleByIDContent();
                if (articleByIDContent != null && (helpArticleClickStreamAnalytics = articleByIDContent.getHelpArticleClickStreamAnalytics()) != null) {
                    onHelpArticleClickStreamAnalytics.invoke(helpArticleClickStreamAnalytics);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1498995419);
                C43225n.m136412b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1499051777);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38836r.m116082p(state, onArticleLinkClick, onHelpArticleClickStreamAnalytics, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m116082p(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, InterfaceC43220i interfaceC43220i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116081o(interfaceC53426d3, function1, function12, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m116083q(@NotNull final ArticleByIDQuery.ArticlesById data, @NotNull final Function1<? super AbstractC36213a, Unit> onArticleLinkClick, @NotNull final InterfaceC43220i actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onArticleLinkClick, "onArticleLinkClick");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-24732080);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onArticleLinkClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-24732080, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.ArticleByIdView (ArticleById.kt:88)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ArticleByIDContent articleByIDContent = data.getArticleByIDContent();
            ArticleByIDContent.HelpArticleContent helpArticleContent = articleByIDContent != null ? articleByIDContent.getHelpArticleContent() : null;
            interfaceC3048aMo12172C.mo12271u(-681909135);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(helpArticleContent, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(companion, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "Article By Id View");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = i15 & WebSocketProtocol.PAYLOAD_SHORT;
            m116085s(data, onArticleLinkClick, interfaceC3048aMo12172C, i16);
            C18436j.m46023m(C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "Help Articles Content Dividers"), interfaceC3048aMo12172C, 6);
            m116092z(data.getArticleByIDContent(), onArticleLinkClick, actionHandler, interfaceC3048aMo12172C, i15 & 1008);
            C18436j.m46023m(C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "Help Articles Content Dividers"), interfaceC3048aMo12172C, 6);
            m116060F(data, onArticleLinkClick, interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38836r.m116084r(data, onArticleLinkClick, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m116084r(ArticleByIDQuery.ArticlesById articlesById, Function1 function1, InterfaceC43220i interfaceC43220i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116083q(articlesById, function1, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0188  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m116085s(final p358jt.ArticleByIDQuery.ArticlesById r11, final kotlin.jvm.functions.Function1<? super j72.AbstractC36213a, kotlin.Unit> r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k72.C38836r.m116085s(jt.b$a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: t */
    public static final Unit m116086t(ArticleByIDQuery.ArticlesById articlesById, Function1 function1, InterfaceC74590v interfaceC74590v) {
        String productId;
        ArticleByIDContent.HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics;
        ArticleByIDContent articleByIDContent = articlesById.getArticleByIDContent();
        if (articleByIDContent != null && (helpArticleClickStreamAnalytics = articleByIDContent.getHelpArticleClickStreamAnalytics()) != null) {
            C31485b.m93682f(interfaceC74590v, helpArticleClickStreamAnalytics);
        }
        ArticleByIDContent articleByIDContent2 = articlesById.getArticleByIDContent();
        if (articleByIDContent2 == null || (productId = articleByIDContent2.getProductId()) == null || productId.length() <= 0) {
            ArticleByIDContent articleByIDContent3 = articlesById.getArticleByIDContent();
            function1.invoke(new AbstractC36213a.ByArticleCategory(articleByIDContent3 != null ? articleByIDContent3.getProductTitle() : null));
        } else {
            function1.invoke(new AbstractC36213a.ByArticleProduct(articlesById.getArticleByIDContent().getProductTitle(), articlesById.getArticleByIDContent().getProductId()));
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m116087u(ArticleByIDQuery.ArticlesById articlesById, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116085s(articlesById, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m116088v(final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC43220i interfaceC43220i, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-574049649);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC43220i) : interfaceC3048aMo12172C.mo12203Q(interfaceC43220i) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-574049649, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.ContactUsSheet (ArticleById.kt:274)");
            }
            if (interfaceC53449i1.getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-462851831);
                int i16 = i15 & 14;
                boolean z14 = i16 == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: k72.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38836r.m116089w(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                AbstractC7990d.e eVar = new AbstractC7990d.e("Contact us", (Function0) objMo12199O, null, null, null, null, false, C76975c.m241308e(1242605262, true, new b(interfaceC43220i), interfaceC3048aMo12172C, 54), 124, null);
                interfaceC3048aMo12172C.mo12271u(-462840567);
                boolean z15 = i16 == 4;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: k72.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38836r.m116090x(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87006f.m273043a(null, null, (Function0) objMo12199O2, eVar, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24576, 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38836r.m116091y(interfaceC53449i1, interfaceC43220i, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m116089w(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m116090x(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m116091y(InterfaceC53449i1 interfaceC53449i1, InterfaceC43220i interfaceC43220i, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116088v(interfaceC53449i1, interfaceC43220i, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [ge.h7] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [ge.h7] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r11v30, types: [int] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* renamed from: z */
    public static final void m116092z(ArticleByIDContent articleByIDContent, final Function1<? super AbstractC36213a, Unit> function1, final InterfaceC43220i interfaceC43220i, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53449i1 interfaceC53449i1;
        int i15;
        EgdsSpannableText egdsSpannableText;
        int i16;
        final InterfaceC74590v interfaceC74590v;
        final Context context;
        boolean z14;
        final InterfaceC53449i1 interfaceC53449i12;
        Object obj;
        int i17;
        InterfaceC74590v interfaceC74590v2;
        EgdsInlineLink egdsInlineLink;
        Context context2;
        InterfaceC53449i1 interfaceC53449i13;
        Object obj2;
        boolean z15;
        final Context context3;
        final InterfaceC74590v interfaceC74590v3;
        ?? r24;
        Object obj3;
        boolean z16;
        final InterfaceC53449i1 interfaceC53449i14;
        ?? r112;
        Object obj4;
        ArticleByIDContent.HelpArticleContent helpArticleContent;
        final ArticleByIDContent articleByIDContent2 = articleByIDContent;
        final Function1<? super AbstractC36213a, Unit> function12 = function1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-624635482);
        int i18 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(articleByIDContent2) ? 4 : 2) | i14 : i14;
        int i19 = 32;
        if ((i14 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i18 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC43220i) : interfaceC3048aMo12172C.mo12203Q(interfaceC43220i) ? 256 : 128;
        }
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-624635482, i18, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.Content (ArticleById.kt:181)");
            }
            Context context4 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(1266816498);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Article By ID Content");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<ArticleByIDContent.HelpArticlePortableTextContent> listM142684a = (articleByIDContent2 == null || (helpArticleContent = articleByIDContent2.getHelpArticleContent()) == null) ? null : helpArticleContent.m142684a();
            interfaceC3048aMo12172C.mo12271u(1774699500);
            if (listM142684a == null) {
                interfaceC53449i1 = interfaceC53449i15;
                i15 = i18;
            } else {
                for (ArticleByIDContent.HelpArticlePortableTextContent helpArticlePortableTextContent : listM142684a) {
                    interfaceC3048aMo12172C.mo12271u(1774698619);
                    EgdsHeading egdsHeading = helpArticlePortableTextContent.getEgdsHeading();
                    String text = egdsHeading != null ? egdsHeading.getText() : null;
                    interfaceC3048aMo12172C.mo12271u(1774700465);
                    if (text == null) {
                        egdsSpannableText = null;
                    } else {
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        egdsSpannableText = null;
                        C18465v0.m46468a(text, m116066L(egdsHeading.getHeadingType()), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 60);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12262r();
                    ArticleSpannableText articleSpannableText = helpArticlePortableTextContent.getArticleSpannableText();
                    EgdsSpannableText egdsSpannableTextM116049t = articleSpannableText != null ? C38831o0.m116049t(articleSpannableText) : egdsSpannableText;
                    interfaceC3048aMo12172C.mo12271u(1774709548);
                    if (egdsSpannableTextM116049t == null) {
                        i16 = i18;
                        interfaceC74590v = tracking;
                        context = context4;
                        z14 = false;
                        interfaceC53449i12 = interfaceC53449i15;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-886873785);
                        if (Intrinsics.m123810e(egdsSpannableTextM116049t.getText(), "")) {
                            i16 = i18;
                            interfaceC74590v = tracking;
                            context = context4;
                            z14 = false;
                            interfaceC53449i12 = interfaceC53449i15;
                        } else {
                            interfaceC3048aMo12172C.mo12271u(720017287);
                            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i18 & 112) == i19) | interfaceC3048aMo12172C.mo12203Q(context4) | interfaceC3048aMo12172C.mo12203Q(articleByIDContent2);
                            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                int i24 = i18;
                                interfaceC74590v = tracking;
                                context = context4;
                                interfaceC53449i12 = interfaceC53449i15;
                                i16 = i24;
                                Function1 function13 = new Function1() { // from class: k72.i
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) {
                                        return C38836r.m116055A(interfaceC74590v, function12, context, interfaceC53449i12, articleByIDContent2, (UiLinkAction) obj5);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(function13);
                                objMo12199O2 = function13;
                            } else {
                                i16 = i18;
                                interfaceC74590v = tracking;
                                context = context4;
                                interfaceC53449i12 = interfaceC53449i15;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            z14 = false;
                            C38831o0.m116036g(egdsSpannableTextM116049t, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    final EgdsInlineLink egdsInlineLink2 = helpArticlePortableTextContent.getEgdsInlineLink();
                    interfaceC3048aMo12172C.mo12271u(1774726946);
                    if (egdsInlineLink2 == null) {
                        interfaceC74590v2 = interfaceC74590v;
                        context2 = context;
                        interfaceC53449i13 = interfaceC53449i12;
                        i17 = i19;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(720033431);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(egdsInlineLink2) | ((i16 & 112) == i19 ? true : z14) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(articleByIDContent2);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            i17 = i19;
                            final ArticleByIDContent articleByIDContent3 = articleByIDContent2;
                            final InterfaceC53449i1 interfaceC53449i16 = interfaceC53449i12;
                            final Context context5 = context;
                            obj = new Function0() { // from class: k72.j
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C38836r.m116056B(interfaceC74590v, egdsInlineLink2, function1, context5, interfaceC53449i16, articleByIDContent3);
                                }
                            };
                            interfaceC74590v2 = interfaceC74590v;
                            egdsInlineLink = egdsInlineLink2;
                            context2 = context5;
                            interfaceC53449i13 = interfaceC53449i16;
                            interfaceC3048aMo12172C.mo12187I(obj);
                        } else {
                            interfaceC74590v2 = interfaceC74590v;
                            egdsInlineLink = egdsInlineLink2;
                            context2 = context;
                            interfaceC53449i13 = interfaceC53449i12;
                            obj = objMo12199O3;
                            i17 = i19;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C62938s.m195917d(egdsInlineLink, (Function0) obj, null, interfaceC3048aMo12172C, 0, 4);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EgdsPlainText egdsPlainText = helpArticlePortableTextContent.getEgdsPlainText();
                    interfaceC3048aMo12172C.mo12271u(1774741702);
                    if (egdsPlainText == null) {
                        articleByIDContent2 = articleByIDContent;
                        obj2 = "";
                        i19 = i17;
                        r24 = z14;
                        context3 = context2;
                        interfaceC74590v3 = interfaceC74590v2;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-886841631);
                        if (Intrinsics.m123810e(egdsPlainText.getText(), "")) {
                            articleByIDContent2 = articleByIDContent;
                            obj2 = "";
                            i19 = i17;
                            z15 = z14;
                            context3 = context2;
                            interfaceC74590v3 = interfaceC74590v2;
                        } else {
                            z15 = z14;
                            context3 = context2;
                            obj2 = "";
                            articleByIDContent2 = articleByIDContent;
                            i19 = i17;
                            interfaceC74590v3 = interfaceC74590v2;
                            C62942w.m195928b(egdsPlainText, null, 0, 0, null, interfaceC3048aMo12172C, 0, 30);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit4 = Unit.f159932a;
                        r24 = z15;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EgdsStylizedText egdsStylizedText = helpArticlePortableTextContent.getEgdsStylizedText();
                    interfaceC3048aMo12172C.mo12271u(1774746773);
                    if (egdsStylizedText != null) {
                        interfaceC3048aMo12172C.mo12271u(-886836560);
                        if (!Intrinsics.m123810e(egdsStylizedText.getText(), obj2)) {
                            C62919e0.m195855b(null, egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Unit unit5 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1774752647);
                    C38831o0.m116039j(helpArticlePortableTextContent.getArticleSearchFormSelectAction(), context3, interfaceC3048aMo12172C, r24);
                    Unit unit6 = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12262r();
                    ArticleOrderList articleOrderList = helpArticlePortableTextContent.getArticleOrderList();
                    ?? M116050u = articleOrderList != null ? C38831o0.m116050u(articleOrderList) : egdsSpannableText;
                    interfaceC3048aMo12172C.mo12271u(1774757671);
                    if (M116050u == 0) {
                        r112 = r24;
                        interfaceC53449i14 = interfaceC53449i13;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(720064249);
                        boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v3) | ((i16 & 112) == i19 ? true : r24) | interfaceC3048aMo12172C.mo12203Q(context3) | interfaceC3048aMo12172C.mo12203Q(articleByIDContent2);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            z16 = r24;
                            interfaceC53449i14 = interfaceC53449i13;
                            obj3 = new Function1() { // from class: k72.k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return C38836r.m116057C(interfaceC74590v3, function1, context3, interfaceC53449i14, articleByIDContent2, (UiLinkAction) obj5);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(obj3);
                        } else {
                            z16 = r24;
                            obj3 = objMo12199O4;
                            interfaceC53449i14 = interfaceC53449i13;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C38831o0.m116045p(M116050u, (Function1) obj3, interfaceC3048aMo12172C, z16 ? 1 : 0);
                        r112 = z16;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    ArticleUnorderedList articleUnorderedList = helpArticlePortableTextContent.getArticleUnorderedList();
                    ?? M116051v = articleUnorderedList != null ? C38831o0.m116051v(articleUnorderedList) : egdsSpannableText;
                    interfaceC3048aMo12172C.mo12271u(1774773735);
                    if (M116051v == 0) {
                        function12 = function1;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(720080313);
                        boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v3) | ((i16 & 112) == i19 ? true : r112) | interfaceC3048aMo12172C.mo12203Q(context3) | interfaceC3048aMo12172C.mo12203Q(articleByIDContent2);
                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            function12 = function1;
                            obj4 = new Function1() { // from class: k72.l
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return C38836r.m116058D(interfaceC74590v3, function12, context3, interfaceC53449i14, articleByIDContent2, (UiLinkAction) obj5);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(obj4);
                        } else {
                            obj4 = objMo12199O5;
                            function12 = function1;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C38831o0.m116045p(M116051v, (Function1) obj4, interfaceC3048aMo12172C, r112);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC53449i15 = interfaceC53449i14;
                    context4 = context3;
                    tracking = interfaceC74590v3;
                    i18 = i16;
                }
                interfaceC53449i1 = interfaceC53449i15;
                i15 = i18;
                Unit unit7 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            m116088v(interfaceC53449i1, interfaceC43220i, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return C38836r.m116059E(articleByIDContent2, function12, interfaceC43220i, i14, (InterfaceC3048a) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }
}

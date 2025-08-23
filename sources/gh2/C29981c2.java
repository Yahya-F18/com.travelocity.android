package gh2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az.AndroidPropertyTranslateReviewQuery;
import az.RecentReviewsComponentQuery;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.Navigation;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import cz.PropertyReview;
import cz.RecentReviewItem;
import gh2.AbstractC30062p;
import gh2.C29981c2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import ke.ClientSideImpressionEventAnalytics;
import kh2.C40489h;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.bm0;
import md0.u53;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p556qy.ReviewsListQuery;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p724x1.TextLayoutResult;
import qr1.C62959d;
import qr1.C62963h;
import ra1.Event;
import ra1.Experience;
import ra1.ReviewPresented;
import rz2.C66903q;
import sy.ReviewItem;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import ye3.C85325a;
import ze3.EnumC87178c;
import ze3.SearchHighlightData;
import ze3.SearchHighlightDataItem;

/* compiled from: ReviewsListItem.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aD\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000e0\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001ax\u0010 \u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eH\u0001¢\u0006\u0004\b \u0010!\u001aQ\u0010'\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000e0\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e0\tH\u0003¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b*\u0010+\u001a7\u00100\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u0006H\u0003¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b2\u0010+\u001a\u0019\u00104\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b4\u0010+\u001a#\u00106\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u00020\u0006H\u0003¢\u0006\u0004\b6\u00107\u001a\u001f\u0010;\u001a\u00020\u000e2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108H\u0003¢\u0006\u0004\b;\u0010<\u001a/\u0010@\u001a\u00020\u000e2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001eH\u0003¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u0004H\u0003¢\u0006\u0004\bC\u0010+\u001aQ\u0010J\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010D\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010G\u001a\u0004\u0018\u00010\u00042\b\u0010H\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010I\u001a\u00020\u0006H\u0003¢\u0006\u0004\bJ\u0010K\u001a1\u0010N\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010M\u001a\u00020LH\u0003¢\u0006\u0004\bN\u0010O\u001a!\u0010P\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00042\b\b\u0002\u0010M\u001a\u00020LH\u0003¢\u0006\u0004\bP\u0010Q\u001a\u0013\u0010S\u001a\u00020R*\u00020EH\u0000¢\u0006\u0004\bS\u0010T\u001aL\u0010W\u001a\u00020\u000e2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U082\b\b\u0002\u0010I\u001a\u00020\u00062#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tH\u0003¢\u0006\u0004\bW\u0010X\u001a#\u0010Y\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010I\u001a\u00020\u0006H\u0003¢\u0006\u0004\bY\u00107\u001aX\u0010]\u001a\u00020\u000e2\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u0001082\b\b\u0002\u0010\\\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tH\u0003¢\u0006\u0004\b]\u0010^\u001a\u0013\u0010_\u001a\u00020\u0006*\u00020ZH\u0002¢\u0006\u0004\b_\u0010`\u001aD\u0010a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020Z2\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tH\u0003¢\u0006\u0004\ba\u0010b\u001a'\u0010e\u001a\u00020\u000e2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c082\b\b\u0002\u0010I\u001a\u00020\u0006H\u0003¢\u0006\u0004\be\u0010f\u001a'\u0010h\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\bh\u0010i\u001a\u001b\u0010l\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010m¨\u0006n"}, m122960d2 = {"Lsy/jv;", "item", "Lqy/u$f;", "expando", "", "propertyId", "", "alreadyUpvoted", "isOverlay", "Lkotlin/Function1;", "Lgh2/p;", "Lkotlin/ParameterName;", "name", "interaction", "", "reviewInteraction", "q0", "(Lsy/jv;Lqy/u$f;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Laz/b$h;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "selectedId", "launchShowAllReviews", "Ltz2/v;", "tracker", "W", "(Laz/b$h;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lcz/a;", "translatedReview", "Lgh2/h5;", "translationStatus", "Lkotlin/Function0;", "translateInteraction", "p0", "(Lsy/jv;Lqy/u$f;Lcz/a;Lgh2/h5;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "La03/n;", "Laz/a$b;", "translateReviewViewModel", "setTranslatedReview", "setTranslationStatus", "O", "(La03/n;Lcz/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "d0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lmd3/e;", "style", "isFromTheRecentReviews", "C0", "(Ljava/lang/String;Ljava/lang/String;Lmd3/e;ZLandroidx/compose/runtime/a;II)V", "b0", "travelers", "U0", "time", "O0", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "", "Lsy/jv$w;", "themes", "Q", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lsy/jv$z;", "translationInfo", "onClick", "Q0", "(Lsy/jv$z;Lgh2/h5;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "title", "K0", "showTranslation", "Lsy/jv$d;", "highlightedText", "expandedAccessibilityText", "collapsedAccessibilityText", "isNativePLVCEnabled", "E0", "(Ljava/lang/String;Lqy/u$f;ZLsy/jv$d;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "", "maxLines", "f0", "(ZLsy/jv$d;Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "I0", "(Ljava/lang/String;ILandroidx/compose/runtime/a;II)V", "Lze3/a;", "b1", "(Lsy/jv$d;)Lze3/a;", "Lsy/jv$p;", "photos", "y0", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "M0", "Lsy/jv$t;", "interactions", "upvoteReportEnabled", "m0", "(Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "c1", "(Lsy/jv$t;)Z", "h0", "(Lsy/jv$t;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsy/jv$k;", "responses", "T", "(Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "tracking", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Ltz2/v;Lsy/jv;Z)V", "Lmd0/u53;", "interactionType", "a1", "(Lsy/jv;Lmd0/u53;)Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh2.c2 */
/* loaded from: classes19.dex */
public final class C29981c2 {

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gh2.c2$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RecentReviewItem f111887d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f111888e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f111889f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(RecentReviewItem recentReviewItem, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super String, Unit> function1) {
            this.f111887d = recentReviewItem;
            this.f111888e = interfaceC53449i1;
            this.f111889f = function1;
        }

        /* renamed from: i */
        public static final Unit m89545i(InterfaceC53449i1 interfaceC53449i1, TextLayoutResult textLayout) {
            Intrinsics.checkNotNullParameter(textLayout, "textLayout");
            interfaceC53449i1.setValue(Boolean.valueOf(textLayout.m257698i()));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m89546k(Function1 function1, RecentReviewItem recentReviewItem) {
            function1.invoke(recentReviewItem.getId());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m89547h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Modifier.Companion companion;
            int i16;
            String text;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1553397814, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.RecentReviewItem.<anonymous> (ReviewsListItem.kt:173)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion2, it);
            final RecentReviewItem recentReviewItem = this.f111887d;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f111888e;
            final Function1<String, Unit> function1 = this.f111889f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            RecentReviewItem.ReviewScoreWithDescription reviewScoreWithDescription = recentReviewItem.getReviewScoreWithDescription();
            String value = reviewScoreWithDescription != null ? reviewScoreWithDescription.getValue() : null;
            RecentReviewItem.ReviewScoreWithDescription reviewScoreWithDescription2 = recentReviewItem.getReviewScoreWithDescription();
            C29981c2.m89440C0(value, reviewScoreWithDescription2 != null ? reviewScoreWithDescription2.getAccessibilityLabel() : null, AbstractC52077e.i.f208233b, true, interfaceC3048a, (AbstractC52077e.i.f208242k << 6) | 3072, 0);
            String text2 = recentReviewItem.getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            int iM99604b = C33529t.INSTANCE.m99604b();
            interfaceC3048a.mo12271u(368951322);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: gh2.a2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29981c2.a.m89545i(interfaceC53449i1, (TextLayoutResult) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text2, cVar, null, iM99604b, 4, (Function1) objMo12199O, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 224256, 4);
            interfaceC3048a.mo12271u(368956151);
            if (interfaceC53449i1.getValue().booleanValue()) {
                RecentReviewItem.ReadMore readMore = recentReviewItem.getReadMore();
                if (readMore == null || (text = readMore.getText()) == null) {
                    text = "";
                }
                AbstractC72106j.c cVar2 = new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                companion = companion2;
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048a.mo12271u(368964567);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(recentReviewItem);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion4.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: gh2.b2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C29981c2.a.m89546k(function1, recentReviewItem);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                i16 = 0;
                C18409b0.m45711a(cVar2, modifierM7352o, (Function0) objMo12199O2, false, interfaceC3048a, AbstractC72106j.c.f289105k, 8);
            } else {
                companion = companion2;
                i16 = 0;
            }
            interfaceC3048a.mo12262r();
            C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null), interfaceC3048a, i16);
            RecentReviewItem.ReviewAuthorAttribution reviewAuthorAttribution = recentReviewItem.getReviewAuthorAttribution();
            C29981c2.m89491b0(reviewAuthorAttribution != null ? reviewAuthorAttribution.getText() : null, interfaceC3048a, i16);
            C29981c2.m89464O0(recentReviewItem.getSubmissionTimeLocalized(), true, interfaceC3048a, 48, i16);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m89547h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.c2$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f111890d;

        /* renamed from: e */
        public final /* synthetic */ ReviewItem.HighlightedText f111891e;

        /* renamed from: f */
        public final /* synthetic */ String f111892f;

        public b(boolean z14, ReviewItem.HighlightedText highlightedText, String str) {
            this.f111890d = z14;
            this.f111891e = highlightedText;
            this.f111892f = str;
        }

        /* renamed from: a */
        public final void m89548a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(472244812, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewText.<anonymous>.<anonymous> (ReviewsListItem.kt:529)");
            }
            C29981c2.m89502f0(this.f111890d, this.f111891e, this.f111892f, 3, interfaceC3048a, 3072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89548a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.c2$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f111893d;

        /* renamed from: e */
        public final /* synthetic */ ReviewItem.HighlightedText f111894e;

        /* renamed from: f */
        public final /* synthetic */ String f111895f;

        public c(boolean z14, ReviewItem.HighlightedText highlightedText, String str) {
            this.f111893d = z14;
            this.f111894e = highlightedText;
            this.f111895f = str;
        }

        /* renamed from: a */
        public final void m89549a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2031751072, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewText.<anonymous>.<anonymous> (ReviewsListItem.kt:537)");
            }
            C29981c2.m89502f0(this.f111893d, this.f111894e, this.f111895f, Integer.MAX_VALUE, interfaceC3048a, 3072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89549a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.c2$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f111896a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f111897b;

        static {
            int[] iArr = new int[EnumC30019h5.values().length];
            try {
                iArr[EnumC30019h5.f112024d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC30019h5.f112028h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC30019h5.f112026f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC30019h5.f112027g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC30019h5.f112025e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f111896a = iArr;
            int[] iArr2 = new int[u53.values().length];
            try {
                iArr2[u53.f202039g.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[u53.f202042j.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f111897b = iArr2;
        }
    }

    /* renamed from: A0 */
    public static final Unit m89436A0(Function1 function1, List list, ReviewItem.Photo photo) {
        function1.invoke(new AbstractC30062p.a(list.indexOf(photo), list));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m89438B0(List list, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89540y0(list, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0178  */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89440C0(final java.lang.String r19, final java.lang.String r20, md3.AbstractC52077e r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89440C0(java.lang.String, java.lang.String, md3.e, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D0 */
    public static final Unit m89442D0(String str, String str2, AbstractC52077e abstractC52077e, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89440C0(str, str2, abstractC52077e, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fd  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89444E0(java.lang.String r23, final p556qy.ReviewsListQuery.ReviewsExpando r24, final boolean r25, final sy.ReviewItem.HighlightedText r26, final java.lang.String r27, final java.lang.String r28, boolean r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89444E0(java.lang.String, qy.u$f, boolean, sy.jv$d, java.lang.String, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F0 */
    public static final InterfaceC53449i1 m89446F0() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: G0 */
    public static final Unit m89448G0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m89450H0(String str, ReviewsListQuery.ReviewsExpando reviewsExpando, boolean z14, ReviewItem.HighlightedText highlightedText, String str2, String str3, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89444E0(str, reviewsExpando, z14, highlightedText, str2, str3, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89452I0(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = 844123181(0x32504c2d, float:1.2124514E-8)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r19
            goto L41
        L2f:
            r4 = r9 & 48
            if (r4 != 0) goto L2c
            r4 = r19
            boolean r5 = r6.mo12283y(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L52
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L52
        L4e:
            r6.mo12256p()
            goto La1
        L52:
            if (r3 == 0) goto L58
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = r3
        L58:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L64
            r3 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewTextPlain (ReviewsListItem.kt:588)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r5)
        L64:
            md3.a$c r11 = new md3.a$c
            r16 = 15
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.p019ui.Modifier.INSTANCE
            java.lang.String r3 = "ReviewTextPlain"
            androidx.compose.ui.Modifier r1 = androidx.compose.p019ui.platform.C3519q2.m15206a(r1, r3)
            i2.t$a r3 = p307i2.C33529t.INSTANCE
            int r3 = r3.m99604b()
            r5 = r2 & 14
            r5 = r5 | 3456(0xd80, float:4.843E-42)
            int r7 = md3.AbstractC52073a.c.f208127f
            int r7 = r7 << 3
            r5 = r5 | r7
            int r2 = r2 << 9
            r7 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r7
            r7 = r5 | r2
            r8 = 32
            r5 = 0
            r2 = r1
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto La1
            androidx.compose.runtime.C3049b.m12471R()
        La1:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Laf
            gh2.m0 r2 = new gh2.m0
            r2.<init>()
            r1.mo12535a(r2)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89452I0(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J0 */
    public static final Unit m89454J0(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m89452I0(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final void m89456K0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-700309205);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-700309205, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewTitle (ReviewsListItem.kt:488)");
            }
            AbstractC52077e abstractC52077e = C36490a.m109008e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())) ? AbstractC52077e.i.f208233b : AbstractC52077e.g.f208213b;
            String str2 = !StringsKt.m130339n0(str) ? str : null;
            if (str2 != null) {
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str2, null, true, null, null, 0, 58, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18400a1.m45685a(C3519q2.m15206a(companion, "usertitle"), eGDSTypographyAttributes, abstractC52077e, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.f208154a << 6), 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89458L0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L0 */
    public static final Unit m89458L0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89456K0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89460M0(final java.lang.String r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89460M0(java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N0 */
    public static final Unit m89462N0(String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89460M0(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m89463O(final InterfaceC0087n<AndroidPropertyTranslateReviewQuery.Data> interfaceC0087n, final PropertyReview propertyReview, final Function1<? super PropertyReview, Unit> function1, final Function1<? super EnumC30019h5, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AndroidPropertyTranslateReviewQuery.PropertyInfo propertyInfo;
        AndroidPropertyTranslateReviewQuery.Review review;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-761846345);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC0087n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertyReview) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-761846345, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.CollectTranslation (ReviewsListItem.kt:285)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087n.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            AbstractC76863d abstractC76863d = (AbstractC76863d) interfaceC53426d3M242495c.getValue();
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                if (propertyReview == null) {
                    AndroidPropertyTranslateReviewQuery.Data data = (AndroidPropertyTranslateReviewQuery.Data) ((AbstractC76863d) interfaceC53426d3M242495c.getValue()).mo240752a();
                    function1.invoke((data == null || (propertyInfo = data.getPropertyInfo()) == null || (review = propertyInfo.getReview()) == null) ? null : review.getPropertyReview());
                    function12.invoke(EnumC30019h5.f112026f);
                }
            } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                function12.invoke(EnumC30019h5.f112028h);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89465P(interfaceC0087n, propertyReview, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89464O0(final java.lang.String r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89464O0(java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m89465P(InterfaceC0087n interfaceC0087n, PropertyReview propertyReview, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89463O(interfaceC0087n, propertyReview, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m89466P0(String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89464O0(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m89467Q(final List<ReviewItem.Theme> list, InterfaceC3048a interfaceC3048a, final int i14) {
        float fM48112A5;
        AbstractC52073a abstractC52073a;
        Icon icon;
        C62959d c62959dM195969j;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2102067018);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2102067018, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.LikedDisliked (ReviewsListItem.kt:400)");
            }
            if (list == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.u0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C29981c2.m89469R(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean zM109008e = C36490a.m109008e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            if (zM109008e) {
                interfaceC3048aMo12172C.mo12271u(-1022931496);
                fM48112A5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1022889832);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(244100159);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = zM109008e ? new AbstractC52073a.c(null, null, 0, null, 15, null) : new AbstractC52073a.b(null, null, 0, null, 15, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            AbstractC52073a abstractC52073a2 = (AbstractC52073a) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(fM48112A5);
            Modifier.Companion companion = Modifier.INSTANCE;
            int i16 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(-1784424538);
            for (ReviewItem.Theme theme : list) {
                ReviewItem.Icon icon2 = theme.getIcon();
                if (icon2 == null || (icon = icon2.getIcon()) == null || (c62959dM195969j = C62963h.m195969j(icon, null, null, 1, null)) == null || theme.getLabel() == null) {
                    abstractC52073a = abstractC52073a2;
                } else {
                    InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    C62963h.m195963d(null, c62959dM195969j, null, null, "themeicon", null, interfaceC3048aMo12172C, (C62959d.f251130g << 3) | 24576, 45);
                    C2049t1.m7612a(C2043r1.m7557A(companion3, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    abstractC52073a = abstractC52073a2;
                    C18465v0.m46468a(theme.getLabel(), abstractC52073a, C3519q2.m15206a(companion3, "themetext"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384, 56);
                    interfaceC3048aMo12172C.mo12244l();
                }
                abstractC52073a2 = abstractC52073a;
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (zM109008e) {
                interfaceC3048aMo12172C.mo12271u(518038605);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(518123917);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: gh2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89471S(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ff  */
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89468Q0(final sy.ReviewItem.TranslationInfo r35, final gh2.EnumC30019h5 r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89468Q0(sy.jv$z, gh2.h5, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: R */
    public static final Unit m89469R(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89467Q(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m89470R0(ReviewItem.TranslationInfo translationInfo, EnumC30019h5 enumC30019h5, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89468Q0(translationInfo, enumC30019h5, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m89471S(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89467Q(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m89472S0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89473T(final java.util.List<sy.ReviewItem.ManagementResponse> r28, boolean r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89473T(java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T0 */
    public static final Unit m89474T0(ReviewItem.TranslationInfo translationInfo, EnumC30019h5 enumC30019h5, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89468Q0(translationInfo, enumC30019h5, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m89475U(List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89473T(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final void m89476U0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-88416442);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-88416442, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.TraveledWith (ReviewsListItem.kt:368)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "travelers"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89478V0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m89477V(List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89473T(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m89478V0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89476U0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m89479W(@NotNull final RecentReviewsComponentQuery.Review review, @NotNull final Function1<? super String, Unit> launchShowAllReviews, @NotNull final InterfaceC74590v tracker, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(review, "review");
        Intrinsics.checkNotNullParameter(launchShowAllReviews, "launchShowAllReviews");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(932323976);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(review) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchShowAllReviews) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracker) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(932323976, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.RecentReviewItem (ReviewsListItem.kt:143)");
            }
            final RecentReviewItem recentReviewItem = review.getRecentReviewItem();
            interfaceC3048aMo12172C.mo12271u(492798318);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48207M4(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(492805039);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: gh2.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29981c2.m89488a0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7574i, true, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(492806639);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(recentReviewItem);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: gh2.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29981c2.m89481X(recentReviewItem, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(492819604);
            boolean zMo12268t2 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(recentReviewItem) | interfaceC3048aMo12172C.mo12203Q(tracker);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: gh2.t1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29981c2.m89483Y(launchShowAllReviews, recentReviewItem, tracker);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(true, modifierM241495c, (Function0) objMo12199O4, null, null, false, false, false, null, null, C76975c.m241308e(-1553397814, true, new a(recentReviewItem, interfaceC53449i1, launchShowAllReviews), interfaceC3048aMo12172C, 54), interfaceC3048a2, 6, 6, 1016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89485Z(review, launchShowAllReviews, tracker, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m89481X(RecentReviewItem recentReviewItem, InterfaceC77038w clearAndSetSemantics) {
        String value;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        RecentReviewItem.ReviewScoreWithDescription reviewScoreWithDescription = recentReviewItem.getReviewScoreWithDescription();
        if (reviewScoreWithDescription == null || (value = reviewScoreWithDescription.getAccessibilityLabel()) == null) {
            RecentReviewItem.ReviewScoreWithDescription reviewScoreWithDescription2 = recentReviewItem.getReviewScoreWithDescription();
            value = reviewScoreWithDescription2 != null ? reviewScoreWithDescription2.getValue() : "";
        }
        String text = recentReviewItem.getText();
        RecentReviewItem.ReviewAuthorAttribution reviewAuthorAttribution = recentReviewItem.getReviewAuthorAttribution();
        String text2 = reviewAuthorAttribution != null ? reviewAuthorAttribution.getText() : null;
        C77035t.m241632d0(clearAndSetSemantics, value + " " + text + " " + text2 + " " + recentReviewItem.getSubmissionTimeLocalized());
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m89483Y(Function1 function1, RecentReviewItem recentReviewItem, InterfaceC74590v interfaceC74590v) {
        function1.invoke(recentReviewItem.getId());
        RecentReviewItem.InteractionAnalytics interactionAnalytics = recentReviewItem.getInteractionAnalytics();
        if (interactionAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, interactionAnalytics.getReferrerId(), interactionAnalytics.getLinkName(), vr0.f205000g.toString(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m89485Z(RecentReviewsComponentQuery.Review review, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89479W(review, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m89488a0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final String m89489a1(@NotNull ReviewItem reviewItem, @NotNull u53 interactionType) {
        Object next;
        Intrinsics.checkNotNullParameter(reviewItem, "<this>");
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        List<ReviewItem.ReviewInteractionSection> listM220471n = reviewItem.m220471n();
        if (listM220471n != null) {
            Iterator<T> it = listM220471n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ReviewItem.ReviewInteractionSection) next).getReviewInteractionType() == interactionType) {
                    break;
                }
            }
            ReviewItem.ReviewInteractionSection reviewInteractionSection = (ReviewItem.ReviewInteractionSection) next;
            if (reviewInteractionSection != null) {
                return reviewInteractionSection.getAccessibilityLabel();
            }
        }
        return null;
    }

    /* renamed from: b0 */
    public static final void m89491b0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1219855446);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1219855446, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewAuthor (ReviewsListItem.kt:354)");
            }
            String str2 = (str == null || StringsKt.m130339n0(str)) ? null : str;
            if (str2 != null) {
                C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "author"), new EGDSTypographyAttributes(str2, null, true, null, null, 0, 58, null), AbstractC52077e.i.f208233b, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89494c0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: b1 */
    public static final SearchHighlightData m89492b1(@NotNull ReviewItem.HighlightedText highlightedText) {
        String text;
        Intrinsics.checkNotNullParameter(highlightedText, "<this>");
        ArrayList arrayList = new ArrayList();
        for (ReviewItem.InlineContent inlineContent : highlightedText.m220484a()) {
            ReviewItem.OnEGDSPlainText onEGDSPlainText = inlineContent.getOnEGDSPlainText();
            ReviewItem.OnEGDSStylizedText onEGDSStylizedText = null;
            if (onEGDSPlainText != null && (text = onEGDSPlainText.getText()) != null) {
                if (StringsKt.m130339n0(text)) {
                    text = null;
                }
                if (text != null) {
                    arrayList.add(new SearchHighlightDataItem(text, null, 2, null));
                }
            }
            ReviewItem.OnEGDSStylizedText onEGDSStylizedText2 = inlineContent.getOnEGDSStylizedText();
            if (onEGDSStylizedText2 != null) {
                if (!StringsKt.m130339n0(onEGDSStylizedText2.getText()) && onEGDSStylizedText2.getDecorative() == bm0.f188608g) {
                    onEGDSStylizedText = onEGDSStylizedText2;
                }
                if (onEGDSStylizedText != null) {
                    arrayList.add(new SearchHighlightDataItem(onEGDSStylizedText.getText(), EnumC87178c.f360863e));
                }
            }
        }
        return new SearchHighlightData(arrayList);
    }

    /* renamed from: c0 */
    public static final Unit m89494c0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89491b0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final boolean m89495c1(ReviewItem.ReviewInteractionSection reviewInteractionSection) {
        return (reviewInteractionSection.getIcon() == null || reviewInteractionSection.getPrimaryDisplayString() == null) ? false : true;
    }

    /* renamed from: d0 */
    public static final void m89497d0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1308620614);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1308620614, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewDisclaimer (ReviewsListItem.kt:309)");
            }
            String str2 = (str == null || StringsKt.m130339n0(str)) ? null : str;
            if (str2 != null) {
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18465v0.m46468a(str2, bVar, C3519q2.m15206a(companion, "disclaimer"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89500e0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d1 */
    public static final void m89498d1(InterfaceC74590v interfaceC74590v, ReviewItem reviewItem, boolean z14) {
        InterfaceC74590v interfaceC74590v2;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        ReviewItem.ImpressionAnalytics impressionAnalytics = reviewItem.getImpressionAnalytics();
        if (impressionAnalytics == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) {
            interfaceC74590v2 = interfaceC74590v;
        } else {
            interfaceC74590v2 = interfaceC74590v;
            InterfaceC74590v.a.m234672f(interfaceC74590v2, clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getEvent(), vr0.f205001h.getRawValue(), null, 8, null);
        }
        String reviewAnalytics = reviewItem.getReviewAnalytics();
        if (reviewAnalytics != null) {
            interfaceC74590v2.track(ReviewPresented.INSTANCE.m198787a(new Event(null, null, null, z14 ? "reviews_overlay" : "pdp", null, 23, null), new Experience("Product Details")).m198786a(), reviewAnalytics);
        }
    }

    /* renamed from: e0 */
    public static final Unit m89500e0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89497d0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m89502f0(final boolean z14, final ReviewItem.HighlightedText highlightedText, final String str, int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-434691987);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(highlightedText) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-434691987, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewHighlightedOrPlainText (ReviewsListItem.kt:573)");
            }
            if (z14 || highlightedText == null) {
                i17 = i14;
                interfaceC3048aMo12172C.mo12271u(-1261114494);
                m89452I0(str, i17, interfaceC3048aMo12172C, (i16 >> 6) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1261274299);
                i17 = i14;
                C85325a.m268122a(m89492b1(highlightedText), null, i17, interfaceC3048aMo12172C, SearchHighlightData.f360858b | ((i16 >> 3) & 896), 2);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final int i18 = i17;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89504g0(z14, highlightedText, str, i18, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m89504g0(boolean z14, ReviewItem.HighlightedText highlightedText, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89502f0(z14, highlightedText, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026e  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89506h0(final sy.ReviewItem.ReviewInteractionSection r23, boolean r24, final kotlin.jvm.functions.Function1<? super gh2.AbstractC30062p, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89506h0(sy.jv$t, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i0 */
    public static final Unit m89508i0(boolean z14, ReviewItem.ReviewInteractionSection reviewInteractionSection, Function1 function1) {
        if (z14) {
            return Unit.f159932a;
        }
        int i14 = d.f111897b[reviewInteractionSection.getReviewInteractionType().ordinal()];
        if (i14 == 1) {
            function1.invoke(AbstractC30062p.c.f112149a);
        } else if (i14 == 2) {
            function1.invoke(AbstractC30062p.b.f112148a);
        }
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m89510j0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m89512k0(ReviewItem.ReviewInteractionSection reviewInteractionSection, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibilityLabel = reviewInteractionSection.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m89514l0(ReviewItem.ReviewInteractionSection reviewInteractionSection, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89506h0(reviewInteractionSection, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m89516m0(final List<ReviewItem.ReviewInteractionSection> list, boolean z14, boolean z15, Function1<? super AbstractC30062p, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super AbstractC30062p, Unit> function12;
        boolean z16;
        final boolean z17;
        final Function1<? super AbstractC30062p, Unit> function13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2011271726);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z17 = z15;
            function13 = function1;
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            boolean z18 = i18 != 0 ? false : z15;
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(2081747938);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: gh2.g1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29981c2.m89518n0((AbstractC30062p) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = (Function1) objMo12199O;
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2011271726, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewInteractions (ReviewsListItem.kt:700)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "reviewinteractions");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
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
            interfaceC3048aMo12172C.mo12271u(508235553);
            if (list != null) {
                for (ReviewItem.ReviewInteractionSection reviewInteractionSection : list) {
                    if (m89495c1(reviewInteractionSection) && (!(reviewInteractionSection.getReviewInteractionType() == u53.f202039g || reviewInteractionSection.getReviewInteractionType() == u53.f202042j) || z14)) {
                        z16 = z18;
                        m89506h0(reviewInteractionSection, z16, function12, interfaceC3048aMo12172C, (i16 >> 3) & 1008, 0);
                    } else {
                        z16 = z18;
                    }
                    z18 = z16;
                }
            }
            boolean z19 = z18;
            interfaceC3048aMo12172C.mo12262r();
            ReviewItem.ReviewInteractionSection reviewInteractionSectionM121553q = C40489h.m121553q();
            interfaceC3048aMo12172C.mo12271u(508252867);
            if (reviewInteractionSectionM121553q != null) {
                m89506h0(reviewInteractionSectionM121553q, z19, function12, interfaceC3048aMo12172C, (i16 >> 3) & 1008, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z17 = z19;
            function13 = function12;
        }
        final boolean z24 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.h1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29981c2.m89520o0(list, z24, z17, function13, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n0 */
    public static final Unit m89518n0(AbstractC30062p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m89520o0(List list, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89516m0(list, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0113  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89522p0(@org.jetbrains.annotations.NotNull final sy.ReviewItem r32, final p556qy.ReviewsListQuery.ReviewsExpando r33, final cz.PropertyReview r34, @org.jetbrains.annotations.NotNull final gh2.EnumC30019h5 r35, boolean r36, final boolean r37, kotlin.jvm.functions.Function1<? super gh2.AbstractC30062p, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89522p0(sy.jv, qy.u$f, cz.a, gh2.h5, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01da  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89524q0(@org.jetbrains.annotations.NotNull final sy.ReviewItem r18, final p556qy.ReviewsListQuery.ReviewsExpando r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, boolean r21, final boolean r22, kotlin.jvm.functions.Function1<? super gh2.AbstractC30062p, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89524q0(sy.jv, qy.u$f, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r0 */
    public static final Unit m89526r0(AbstractC30062p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m89528s0(AbstractC30062p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m89530t0(InterfaceC74591w interfaceC74591w, ReviewItem reviewItem, boolean z14) {
        m89498d1(interfaceC74591w.getTracking(), reviewItem, z14);
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m89532u0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m89534v0(ReviewItem reviewItem, ReviewsListQuery.ReviewsExpando reviewsExpando, PropertyReview propertyReview, EnumC30019h5 enumC30019h5, boolean z14, boolean z15, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89522p0(reviewItem, reviewsExpando, propertyReview, enumC30019h5, z14, z15, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m89536w0(EnumC30019h5 enumC30019h5, Function1 function1, InterfaceC0087n interfaceC0087n, AndroidPropertyTranslateReviewQuery androidPropertyTranslateReviewQuery) {
        int i14 = d.f111896a[enumC30019h5.ordinal()];
        if (i14 == 1 || i14 == 2) {
            function1.invoke(EnumC30019h5.f112025e);
            InterfaceC0087n.a.m243a(interfaceC0087n, androidPropertyTranslateReviewQuery, null, null, false, 14, null);
        } else if (i14 == 3) {
            function1.invoke(EnumC30019h5.f112027g);
        } else if (i14 == 4) {
            function1.invoke(EnumC30019h5.f112026f);
        }
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m89538x0(ReviewItem reviewItem, ReviewsListQuery.ReviewsExpando reviewsExpando, String str, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89524q0(reviewItem, reviewsExpando, str, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89540y0(final java.util.List<sy.ReviewItem.Photo> r38, boolean r39, kotlin.jvm.functions.Function1<? super gh2.AbstractC30062p, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C29981c2.m89540y0(java.util.List, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z0 */
    public static final Unit m89542z0(AbstractC30062p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}

package vy1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.destination.C9142R;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import du3.C23268a;
import ik3.C34874g;
import ik3.PagerState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.C45645n;
import ly1.EnumC45615c;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import ma3.C46540c;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.uq4;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import na3.CarouselFreeScrollVisibleItemStyle;
import ny1.C56410h;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p183dn.DestinationMapMarker;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCard;
import p183dn.DestinationRecommendationCardContent;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationRecommendationHeading;
import p183dn.DestinationRecommendationIcon;
import p183dn.DestinationRecommendationImageAttribution;
import p183dn.DestinationRecommendationMap;
import p183dn.DestinationRecommendationMapButton;
import p183dn.DestinationRecommendationMessaging;
import p275h1.AbstractC31158c;
import p396l2.C42769r;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationRecommendationNeighborhoodQuery;
import p724x1.C81400d;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import vq1.C78233p;
import vq1.ComposableSize;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001aG\u0010\u0016\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001b\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a1\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\tH\u0003¢\u0006\u0004\b#\u0010\f\u001a3\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010/\u001a\u00020.2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b/\u00100\u001a\u0019\u00101\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0003¢\u0006\u0004\b1\u00102\u001a)\u00107\u001a\u00020\u00062\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b7\u00108\u001a%\u0010=\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000f2\u0006\u0010<\u001a\u00020;H\u0003¢\u0006\u0004\b=\u0010>\u001a%\u0010?\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000f2\u0006\u0010<\u001a\u00020;H\u0003¢\u0006\u0004\b?\u0010>\u001a%\u0010@\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000f2\u0006\u0010<\u001a\u00020;H\u0003¢\u0006\u0004\b@\u0010>\u001a\u0017\u0010A\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010C\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0017\u0010E\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bE\u0010D\u001aI\u0010J\u001a\u00020\u00062\u0006\u00106\u001a\u0002052\u0006\u0010<\u001a\u00020;2\u0006\u0010G\u001a\u00020F2\b\u0010I\u001a\u0004\u0018\u00010H2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u000fH\u0002¢\u0006\u0004\bJ\u0010K\u001a\u001f\u0010P\u001a\u00020O2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020LH\u0002¢\u0006\u0004\bP\u0010Q\u001a\u001f\u0010S\u001a\u0002092\u0006\u0010R\u001a\u00020O2\u0006\u0010<\u001a\u00020;H\u0003¢\u0006\u0004\bS\u0010T\u001a\u001f\u0010U\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\bU\u0010V¨\u0006Y²\u0006\u000e\u0010W\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010X\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010W\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010X\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwm/g$d;", "data", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalyticsData", "", "J", "(Lwm/g$d;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "", "title", "G0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "tabs", "Ln0/i1;", "", "neighborhoodTabIndex", "Lik3/f;", "carouselState", "Lkotlin/Function1;", "onSelectTab", "D0", "(Ljava/util/List;Ln0/i1;Lik3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ldn/t2;", "carouselItems", "descriptionHeading", "v0", "(Ljava/util/List;Ljava/lang/String;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "carouselItem", "n0", "(Ldn/t2;Ljava/lang/String;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "r0", "(Ldn/t2;Lly1/m0;Landroidx/compose/runtime/a;I)V", "url", "t0", "Lwm/g$a;", "card", "Ldn/w3$a;", "map", "x0", "(Lwm/g$a;Ldn/w3$a;Lly1/f0;Lly1/m0;Landroidx/compose/runtime/a;I)V", "Ldn/f4;", "button", "Y", "(Ldn/f4;Lly1/m0;Landroidx/compose/runtime/a;I)V", "Lke/l;", "O0", "(Ldn/f4;)Lke/l;", "i0", "(Ldn/f4;Landroidx/compose/runtime/a;I)V", "Ldn/x3;", "mapButton", "Ldn/d2$a;", "markerPosition", "A0", "(Ldn/x3;Ldn/d2$a;Lly1/f0;Landroidx/compose/runtime/a;I)V", "", "showDialog", "Landroid/content/Context;", "context", "I0", "(Ln0/i1;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "T", "O", "R0", "(Landroid/content/Context;)Z", "U0", "(Landroid/content/Context;)V", "V0", "Ltz2/v;", "tracking", "Ldn/k2;", "analytics", "T0", "(Ldn/d2$a;Landroid/content/Context;Ltz2/v;Ldn/k2;Lly1/f0;Ln0/i1;)V", "", C20311h.a.f69492b, C20311h.a.f69493c, "Landroid/content/Intent;", "Q0", "(DD)Landroid/content/Intent;", "mapIntent", "S0", "(Landroid/content/Intent;Landroid/content/Context;)Z", "P0", "(Ldn/t2;Ljava/lang/String;)Ljava/lang/String;", "columnWidth", "columnHeight", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vy1.l0 */
/* loaded from: classes18.dex */
public final class C78575l0 {

    /* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy1.l0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationRecommendationMessaging f321977d;

        public a(DestinationRecommendationMessaging destinationRecommendationMessaging) {
            this.f321977d = destinationRecommendationMessaging;
        }

        /* renamed from: a */
        public final void m246818a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-212382177, i14, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCTA.<anonymous> (DestinationRecommendationNeighborhoodsContainer.kt:489)");
            }
            C78575l0.m246783i0(this.f321977d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246818a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy1.l0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationRecommendationCardImage f321978d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f321979e;

        public b(DestinationRecommendationCardImage destinationRecommendationCardImage, InterfaceC45644m0 interfaceC45644m0) {
            this.f321978d = destinationRecommendationCardImage;
            this.f321979e = interfaceC45644m0;
        }

        /* renamed from: a */
        public final void m246819a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-59738445, i14, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCard.<anonymous> (DestinationRecommendationNeighborhoodsContainer.kt:278)");
            }
            C78575l0.m246801r0(this.f321978d, this.f321979e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246819a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy1.l0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationRecommendationImageAttribution f321980d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f321981e;

        public c(DestinationRecommendationImageAttribution destinationRecommendationImageAttribution, InterfaceC45644m0 interfaceC45644m0) {
            this.f321980d = destinationRecommendationImageAttribution;
            this.f321981e = interfaceC45644m0;
        }

        /* renamed from: a */
        public final void m246820a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(177612305, i14, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCardContent.<anonymous> (DestinationRecommendationNeighborhoodsContainer.kt:303)");
            }
            C45645n.m143834k(this.f321980d, C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b), this.f321981e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246820a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy1.l0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationRecommendationCardImage f321982d;

        public d(DestinationRecommendationCardImage destinationRecommendationCardImage) {
            this.f321982d = destinationRecommendationCardImage;
        }

        /* renamed from: a */
        public final void m246821a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1845998461, i14, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCardContent.<anonymous> (DestinationRecommendationNeighborhoodsContainer.kt:312)");
            }
            DestinationRecommendationCardImage.Image image = this.f321982d.getImage();
            String url = image != null ? image.getUrl() : null;
            if (url == null) {
                url = "";
            }
            C78575l0.m246805t0(url, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246821a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vy1.l0$e */
    public static final class e implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationRecommendationCardImage> f321983d;

        /* renamed from: e */
        public final /* synthetic */ String f321984e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC45644m0 f321985f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f321986g;

        public e(List<DestinationRecommendationCardImage> list, String str, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
            this.f321983d = list;
            this.f321984e = str;
            this.f321985f = interfaceC45644m0;
            this.f321986g = externalDestinationAnalyticsData;
        }

        /* renamed from: a */
        public final void m246822a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(621590665, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCarousel.<anonymous> (DestinationRecommendationNeighborhoodsContainer.kt:243)");
            }
            C78575l0.m246793n0(this.f321983d.get(i14), this.f321984e, this.f321985f, this.f321986g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m246822a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationRecommendationNeighborhoodsContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.neigborhoods.DestinationRecommendationNeighborhoodsContainerKt$NeighborhoodTabs$2$1$1", m123675f = "DestinationRecommendationNeighborhoodsContainer.kt", m123676l = {218}, m123677m = "invokeSuspend")
    /* renamed from: vy1.l0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f321987d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f321988e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(PagerState pagerState, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f321988e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f321988e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f321987d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f321988e;
                this.f321987d = 1;
                if (PagerState.m104307s(pagerState, 0, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A0 */
    public static final void m246719A0(final DestinationRecommendationMapButton destinationRecommendationMapButton, final DestinationMapMarker.MarkerPosition markerPosition, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final ExternalDestinationAnalyticsData externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1916900217);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationMapButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(markerPosition) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1916900217, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodMapButton (DestinationRecommendationNeighborhoodsContainer.kt:580)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String primary = destinationRecommendationMapButton.getButton().getPrimary();
            if (primary == null) {
                primary = "";
            }
            String str = primary;
            DestinationRecommendationMapButton.Analytics analytics = destinationRecommendationMapButton.getButton().getAnalytics();
            DestinationRecommendationAnalytics destinationRecommendationAnalytics = analytics != null ? analytics.getDestinationRecommendationAnalytics() : null;
            interfaceC3048aMo12172C.mo12271u(1155699611);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1155700936);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                m246735I0(interfaceC53449i1, context, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
            Integer numM143697b0 = C45622e0.m143697b0(destinationRecommendationMapButton, interfaceC3048aMo12172C, i15 & 14);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, new AbstractC82436f.Leading(numM143697b0 != null ? numM143697b0.intValue() : C18376R.drawable.icon__map, null, 2, null), str, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(1155715200);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(markerPosition) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                final DestinationRecommendationAnalytics destinationRecommendationAnalytics2 = destinationRecommendationAnalytics;
                Function0 function0 = new Function0() { // from class: vy1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246721B0(markerPosition, context, tracking, destinationRecommendationAnalytics2, externalDestinationAnalyticsData2, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O2 = function0;
            } else {
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i16), 5, null), "NeighborhoodMapButton"), null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246723C0(destinationRecommendationMapButton, markerPosition, externalDestinationAnalyticsData2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B0 */
    public static final Unit m246721B0(DestinationMapMarker.MarkerPosition markerPosition, Context context, InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1 interfaceC53449i1) {
        m246757T0(markerPosition, context, interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData, interfaceC53449i1);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m246723C0(DestinationRecommendationMapButton destinationRecommendationMapButton, DestinationMapMarker.MarkerPosition markerPosition, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246719A0(destinationRecommendationMapButton, markerPosition, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final void m246725D0(final List<String> list, final InterfaceC53449i1<Integer> interfaceC53449i1, final PagerState pagerState, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-693198116);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-693198116, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodTabs (DestinationRecommendationNeighborhoodsContainer.kt:209)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            AbstractC40124b.e eVar = AbstractC40124b.e.f156120f;
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else {
                    arrayList.add(new EGDSTab((String) it.next(), false, 2, null));
                }
            }
            interfaceC3048aMo12172C.mo12271u(-578784838);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vy1.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78575l0.m246727E0(coroutineScope, function1, pagerState, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C56410h.m175706g(eVar, arrayList, interfaceC53449i1, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, AbstractC40124b.e.f156121g | ((i15 << 3) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246729F0(list, interfaceC53449i1, pagerState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E0 */
    public static final Unit m246727E0(InterfaceC84103o0 interfaceC84103o0, Function1 function1, PagerState pagerState, int i14) {
        C84086k.m264625d(interfaceC84103o0, null, null, new f(pagerState, null), 3, null);
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m246729F0(List list, InterfaceC53449i1 interfaceC53449i1, PagerState pagerState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246725D0(list, interfaceC53449i1, pagerState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m246731G0(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1974005679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1974005679, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodsMainTitle (DestinationRecommendationNeighborhoodsContainer.kt:189)");
            }
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18400a1.m45686b(str, gVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "DestinationRecommendationNeighborhoodTitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (AbstractC52077e.g.f208222k << 3), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246733H0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m246733H0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246731G0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final void m246735I0(final InterfaceC53449i1<Boolean> interfaceC53449i1, final Context context, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1488914716);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1488914716, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NoAppToShowMapDialog (DestinationRecommendationNeighborhoodsContainer.kt:620)");
            }
            if (m246753R0(context)) {
                interfaceC3048aMo12172C.mo12271u(-301823528);
                m246746O(interfaceC53449i1, context, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-301763047);
                m246756T(interfaceC53449i1, context, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246737J0(interfaceC53449i1, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final void m246736J(@NotNull final DestinationRecommendationNeighborhoodQuery.DestinationRecommendation data, @NotNull InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        DestinationRecommendationMap destinationRecommendationMap;
        DestinationRecommendationCardContent.Heading heading;
        DestinationRecommendationHeading destinationRecommendationHeading;
        final InterfaceC45644m0 linkClickListener = interfaceC45644m0;
        final ExternalDestinationAnalyticsData externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1474682162);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData2) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1474682162, i16, -1, "com.eg.shareduicomponents.destination.neigborhoods.DestinationRecommendationNeighborhoodsContainer (DestinationRecommendationNeighborhoodsContainer.kt:141)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (data.m252520a().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78575l0.m246738K(data, linkClickListener, externalDestinationAnalyticsData2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = data.getImpression().getDestinationRecommendationAnalytics();
            Modifier.Companion companion = Modifier.INSTANCE;
            String referrerId = destinationRecommendationAnalytics.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(1912868348);
            int i17 = i16 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | (i17 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vy1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246740L(tracking, destinationRecommendationAnalytics, externalDestinationAnalyticsData2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C78226i.m245677h(companion, referrerId, false, false, (Function0) objMo12199O, 6, null), 0.0f, 1, null), "DestinationRecommendationNeighborhoodContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            m246731G0(data.getHeading().getDestinationRecommendationHeading().getTitle(), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            List<DestinationRecommendationNeighborhoodQuery.Card> listM252520a = data.m252520a();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM252520a.iterator();
            while (it.hasNext()) {
                String strM143660J0 = C45622e0.m143660J0((DestinationRecommendationNeighborhoodQuery.Card) it.next());
                if (strM143660J0 != null) {
                    arrayList.add(strM143660J0);
                }
            }
            interfaceC3048aMo12172C.mo12271u(-1718243559);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            PagerState pagerStateM104334a = C34874g.m104334a(0, interfaceC3048aMo12172C, 6, 0);
            interfaceC3048aMo12172C.mo12271u(-1718238241);
            boolean zMo12203Q2 = (i17 == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vy1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78575l0.m246742M(tracking, data, externalDestinationAnalyticsData2, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m246725D0(arrayList, interfaceC53449i1, pagerStateM104334a, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48);
            List<DestinationRecommendationCardImage> listM143649E = C45622e0.m143649E(data.m252520a().get(((Number) interfaceC53449i1.getValue()).intValue()));
            DestinationRecommendationNeighborhoodQuery.Card card = data.m252520a().get(((Number) interfaceC53449i1.getValue()).intValue());
            DestinationRecommendationCardContent destinationRecommendationCardContentM143659J = C45622e0.m143659J(card);
            String title = (destinationRecommendationCardContentM143659J == null || (heading = destinationRecommendationCardContentM143659J.getHeading()) == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getTitle();
            if (title == null) {
                title = "";
            }
            m246809v0(listM143649E, title, linkClickListener, externalDestinationAnalyticsData2, interfaceC3048aMo12172C, (i16 << 3) & 8064);
            DestinationRecommendationNeighborhoodQuery.Map map = data.getMap();
            m246813x0(card, (map == null || (destinationRecommendationMap = map.getDestinationRecommendationMap()) == null) ? null : destinationRecommendationMap.getMap(), externalDestinationAnalyticsData, interfaceC45644m0, interfaceC3048aMo12172C, i17 | ((i16 << 6) & 7168));
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            linkClickListener = interfaceC45644m0;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: vy1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246744N(data, linkClickListener, externalDestinationAnalyticsData2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J0 */
    public static final Unit m246737J0(InterfaceC53449i1 interfaceC53449i1, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246735I0(interfaceC53449i1, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m246738K(DestinationRecommendationNeighborhoodQuery.DestinationRecommendation destinationRecommendation, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246736J(destinationRecommendation, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m246740L(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m246742M(InterfaceC74590v interfaceC74590v, DestinationRecommendationNeighborhoodQuery.DestinationRecommendation destinationRecommendation, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14) {
        C45622e0.m143640A1(interfaceC74590v, C45622e0.m143658I0(destinationRecommendation.m252520a().get(i14)), externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m246744N(DestinationRecommendationNeighborhoodQuery.DestinationRecommendation destinationRecommendation, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246736J(destinationRecommendation, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m246746O(final InterfaceC53449i1<Boolean> interfaceC53449i1, final Context context, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1828658170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1828658170, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.GoToSettingsDialog (DestinationRecommendationNeighborhoodsContainer.kt:658)");
            }
            String strM223057b = C71330i.m223057b(C9142R.string.dialog_go_to_settings_heading, interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C9142R.string.dialog_go_to_settings_description, interfaceC3048aMo12172C, 0);
            boolean z14 = false;
            EnumC46643c enumC46643c = EnumC46643c.f187443d;
            String strM223057b3 = C71330i.m223057b(C9142R.string.dialog_cancel, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-51247343);
            int i16 = i15 & 14;
            boolean z15 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vy1.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246748P(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(strM223057b3, false, (Function0) objMo12199O);
            String strM223057b4 = C71330i.m223057b(C9142R.string.dialog_go_to_settings, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-51240973);
            boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vy1.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246750Q(interfaceC53449i1, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strM223057b4, false, (Function0) objMo12199O2)};
            interfaceC3048aMo12172C.mo12271u(-51237007);
            if (i16 == 4) {
                z14 = true;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: vy1.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246752R(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(strM223057b, strM223057b2, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246754S(interfaceC53449i1, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O0 */
    public static final ClientSideAnalytics m246747O0(DestinationRecommendationMessaging destinationRecommendationMessaging) {
        vr0 eventType;
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143738p;
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143738p2;
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143738p3;
        String linkName = null;
        String referrerId = (destinationRecommendationMessaging == null || (destinationRecommendationAnalyticsM143738p3 = C45622e0.m143738p(destinationRecommendationMessaging)) == null) ? null : destinationRecommendationAnalyticsM143738p3.getReferrerId();
        if (referrerId == null) {
            referrerId = "";
        }
        if (destinationRecommendationMessaging != null && (destinationRecommendationAnalyticsM143738p2 = C45622e0.m143738p(destinationRecommendationMessaging)) != null) {
            linkName = destinationRecommendationAnalyticsM143738p2.getLinkName();
        }
        String str = linkName != null ? linkName : "";
        if (destinationRecommendationMessaging == null || (destinationRecommendationAnalyticsM143738p = C45622e0.m143738p(destinationRecommendationMessaging)) == null || (eventType = destinationRecommendationAnalyticsM143738p.getEventType()) == null) {
            eventType = vr0.f205001h;
        }
        return new ClientSideAnalytics(str, referrerId, eventType);
    }

    /* renamed from: P */
    public static final Unit m246748P(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final String m246749P0(DestinationRecommendationCardImage destinationRecommendationCardImage, String str) {
        String description;
        DestinationRecommendationImageAttribution destinationRecommendationImageAttribution;
        DestinationRecommendationCardImage.Image image = destinationRecommendationCardImage.getImage();
        if (image == null || (description = image.getDescription()) == null) {
            return "";
        }
        DestinationRecommendationCardImage.Attribution attribution = destinationRecommendationCardImage.getAttribution();
        String text = (attribution == null || (destinationRecommendationImageAttribution = attribution.getDestinationRecommendationImageAttribution()) == null) ? null : destinationRecommendationImageAttribution.getText();
        return str + ". " + description + ". " + (text != null ? text : "");
    }

    /* renamed from: Q */
    public static final Unit m246750Q(InterfaceC53449i1 interfaceC53449i1, Context context) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        m246761V0(context);
        return Unit.f159932a;
    }

    /* renamed from: Q0 */
    public static final Intent m246751Q0(double d14, double d15) {
        return new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d14 + "," + d15));
    }

    /* renamed from: R */
    public static final Unit m246752R(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final boolean m246753R0(Context context) throws PackageManager.NameNotFoundException {
        try {
            Intrinsics.m123812g(context.getPackageManager().getApplicationInfo("com.google.android.apps.maps", 0));
            return !r2.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: S */
    public static final Unit m246754S(InterfaceC53449i1 interfaceC53449i1, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246746O(interfaceC53449i1, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: S0 */
    public static final boolean m246755S0(Intent intent, Context context) {
        return intent.resolveActivity(context.getPackageManager()) != null;
    }

    /* renamed from: T */
    public static final void m246756T(final InterfaceC53449i1<Boolean> interfaceC53449i1, final Context context, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(992164248);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(992164248, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.MapDownloadDialog (DestinationRecommendationNeighborhoodsContainer.kt:632)");
            }
            String strM223057b = C71330i.m223057b(C9142R.string.dialog_download_map_heading, interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C9142R.string.dialog_download_map_description, interfaceC3048aMo12172C, 0);
            boolean z14 = false;
            EnumC46643c enumC46643c = EnumC46643c.f187443d;
            String strM223057b3 = C71330i.m223057b(C9142R.string.dialog_cancel, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-507174367);
            int i16 = i15 & 14;
            boolean z15 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vy1.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246758U(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(strM223057b3, false, (Function0) objMo12199O);
            String strM223057b4 = C71330i.m223057b(C9142R.string.dialog_download, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-507168183);
            boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vy1.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246760V(interfaceC53449i1, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strM223057b4, false, (Function0) objMo12199O2)};
            interfaceC3048aMo12172C.mo12271u(-507164031);
            if (i16 == 4) {
                z14 = true;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: vy1.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246762W(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(strM223057b, strM223057b2, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246763X(interfaceC53449i1, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T0 */
    public static final void m246757T0(DestinationMapMarker.MarkerPosition markerPosition, Context context, InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        Intent intentM246751Q0 = m246751Q0(markerPosition.getLatitude(), markerPosition.getLongitude());
        if (m246755S0(intentM246751Q0, context)) {
            C0149a.startActivity(context, intentM246751Q0, null);
        } else {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
    }

    /* renamed from: U */
    public static final Unit m246758U(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final void m246759U0(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        String string = context.getString(C9142R.string.dialog_maps);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        intent.setData(Uri.parse("market://search?q=" + string));
        if (m246755S0(intent, context)) {
            C0149a.startActivity(context, intent, null);
        }
    }

    /* renamed from: V */
    public static final Unit m246760V(InterfaceC53449i1 interfaceC53449i1, Context context) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        m246759U0(context);
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final void m246761V0(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", "com.google.android.apps.maps", null));
        if (m246755S0(intent, context)) {
            C0149a.startActivity(context, intent, null);
        }
    }

    /* renamed from: W */
    public static final Unit m246762W(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m246763X(InterfaceC53449i1 interfaceC53449i1, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246756T(interfaceC53449i1, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m246764Y(@NotNull final DestinationRecommendationMessaging button, @NotNull final InterfaceC45644m0 linkClickListener, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14 = false;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(346339438);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(button) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(346339438, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCTA (DestinationRecommendationNeighborhoodsContainer.kt:451)");
            }
            interfaceC3048aMo12172C.mo12271u(-865437959);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-865436199);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "NeighborhoodCTA");
            interfaceC3048aMo12172C.mo12271u(-865426356);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vy1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78575l0.m246773d0(button, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(-865417212);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: vy1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78575l0.m246775e0(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM241497e, (Function1) objMo12199O4);
            DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143738p = C45622e0.m143738p(button);
            String referrerId = destinationRecommendationAnalyticsM143738p != null ? destinationRecommendationAnalyticsM143738p.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(m246769b0(interfaceC53449i12), m246765Z(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(-865404087);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(button);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: vy1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246777f0(tracking, button);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-212382177, true, new a(button), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            interfaceC3048aMo12172C.mo12271u(-865391963);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(button);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(linkClickListener))) {
                z14 = true;
            }
            boolean z15 = z14 | zMo12203Q3;
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: vy1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246779g0(tracking, button, linkClickListener);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM245735z, (Function0) objMo12199O6, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246781h0(button, linkClickListener, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final int m246765Z(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: a0 */
    public static final void m246767a0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: b0 */
    public static final int m246769b0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: c0 */
    public static final void m246771c0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: d0 */
    public static final Unit m246773d0(DestinationRecommendationMessaging destinationRecommendationMessaging, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String strM143732n = C45622e0.m143732n(destinationRecommendationMessaging);
        if (strM143732n == null) {
            strM143732n = "";
        }
        C77035t.m241670w0(semantics, new C81400d(strM143732n, null, null, 6, null));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m246775e0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m246767a0(interfaceC53449i1, C42769r.m134846g(it.mo14052b()));
        m246771c0(interfaceC53449i12, C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m246777f0(InterfaceC74590v interfaceC74590v, DestinationRecommendationMessaging destinationRecommendationMessaging) {
        C45622e0.m143643B1(interfaceC74590v, m246747O0(destinationRecommendationMessaging));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m246779g0(InterfaceC74590v interfaceC74590v, DestinationRecommendationMessaging destinationRecommendationMessaging, InterfaceC45644m0 interfaceC45644m0) {
        uq4 target;
        DestinationRecommendationMessaging.Link link;
        DestinationRecommendationMessaging.Action action;
        DestinationRecommendationMessaging.Resource resource;
        DestinationRecommendationMessaging.Link link2;
        DestinationRecommendationMessaging.Action action2;
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143751t0 = C45622e0.m143751t0(destinationRecommendationMessaging);
        String value = null;
        if (destinationRecommendationAnalyticsM143751t0 == null) {
            DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143751t02 = C45622e0.m143751t0(destinationRecommendationMessaging);
            String linkName = destinationRecommendationAnalyticsM143751t02 != null ? destinationRecommendationAnalyticsM143751t02.getLinkName() : null;
            if (linkName == null) {
                linkName = "";
            }
            DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143751t03 = C45622e0.m143751t0(destinationRecommendationMessaging);
            String referrerId = destinationRecommendationAnalyticsM143751t03 != null ? destinationRecommendationAnalyticsM143751t03.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143751t04 = C45622e0.m143751t0(destinationRecommendationMessaging);
            vr0 eventType = destinationRecommendationAnalyticsM143751t04 != null ? destinationRecommendationAnalyticsM143751t04.getEventType() : null;
            DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143751t05 = C45622e0.m143751t0(destinationRecommendationMessaging);
            List<DestinationRecommendationAnalytics.UisPrimeMessage> listM66101d = destinationRecommendationAnalyticsM143751t05 != null ? destinationRecommendationAnalyticsM143751t05.m66101d() : null;
            if (listM66101d == null) {
                listM66101d = C41063f.m123527n();
            }
            destinationRecommendationAnalyticsM143751t0 = new DestinationRecommendationAnalytics(linkName, referrerId, eventType, listM66101d);
        }
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143751t0, null);
        EnumC45615c.Companion companion = EnumC45615c.INSTANCE;
        List<DestinationRecommendationMessaging.Link> listM65885c = destinationRecommendationMessaging.m65885c();
        if (listM65885c == null || (link2 = (DestinationRecommendationMessaging.Link) CollectionsKt.m123361v0(listM65885c)) == null || (action2 = link2.getAction()) == null || (target = action2.getTarget()) == null) {
            target = uq4.f202408i;
        }
        EnumC45615c enumC45615cM143614a = companion.m143614a(target);
        List<DestinationRecommendationMessaging.Link> listM65885c2 = destinationRecommendationMessaging.m65885c();
        if (listM65885c2 != null && (link = (DestinationRecommendationMessaging.Link) CollectionsKt.m123361v0(listM65885c2)) != null && (action = link.getAction()) != null && (resource = action.getResource()) != null) {
            value = resource.getValue();
        }
        interfaceC45644m0.onLinkClicked(enumC45615cM143614a, value != null ? value : "");
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m246781h0(DestinationRecommendationMessaging destinationRecommendationMessaging, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246764Y(destinationRecommendationMessaging, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m246783i0(final DestinationRecommendationMessaging destinationRecommendationMessaging, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47571g;
        String str;
        DestinationRecommendationIcon destinationRecommendationIconM143718i0;
        DestinationRecommendationIcon destinationRecommendationIconM143715h0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1786500481);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationMessaging) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1786500481, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCTAButton (DestinationRecommendationNeighborhoodsContainer.kt:523)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(companion, companion2.m12806i(), false, 2, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String id4 = (destinationRecommendationMessaging == null || (destinationRecommendationIconM143715h0 = C45622e0.m143715h0(destinationRecommendationMessaging)) == null) ? null : destinationRecommendationIconM143715h0.getId();
            interfaceC3048aMo12172C.mo12271u(-1349996187);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1349994462);
            if (numM195972m == null) {
                str = "icon__";
            } else {
                int iIntValue = numM195972m.intValue();
                interfaceC3048aMo12172C.mo12271u(-1203162354);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vy1.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78575l0.m246785j0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                DestinationRecommendationIcon destinationRecommendationIconM143715h02 = C45622e0.m143715h0(destinationRecommendationMessaging);
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(destinationRecommendationIconM143715h02 != null ? destinationRecommendationIconM143715h02.getSize() : null);
                if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                    interfaceC3048aMo12172C.mo12271u(1356864210);
                    jM47571g = C18516a.f60310a.m47491d(interfaceC3048aMo12172C, C18516a.f60311b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1356938610);
                    jM47571g = C18516a.f60310a.m47571g(interfaceC3048aMo12172C, C18516a.f60311b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                str = "icon__";
                C18470y.m46502c(abstractC31158cM223049c, enumC59867aM213507b, jM47571g, modifierM241495c, null, interfaceC3048aMo12172C, 0, 16);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1349974097);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vy1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78575l0.m246787k0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c2 = C77028m.m241495c(modifierM7538e, (Function1) objMo12199O2);
            String message = destinationRecommendationMessaging != null ? destinationRecommendationMessaging.getMessage() : null;
            if (message == null) {
                message = "";
            }
            C18465v0.m46468a(message, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM241495c2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            Modifier modifierM7566a = C2043r1.m7566a(companion, c18518c.m48215N4(interfaceC3048aMo12172C, i16), c18518c.m48215N4(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7422c(), companion2.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7566a);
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
            String id5 = (destinationRecommendationMessaging == null || (destinationRecommendationIconM143718i0 = C45622e0.m143718i0(destinationRecommendationMessaging)) == null) ? null : destinationRecommendationIconM143718i0.getId();
            interfaceC3048aMo12172C.mo12271u(-1203129309);
            Integer numM195972m2 = id5 == null ? null : C62963h.m195972m(id5, str, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1203127213);
            if (numM195972m2 != null) {
                int iIntValue2 = numM195972m2.intValue();
                interfaceC3048aMo12172C.mo12271u(90125453);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion4.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: vy1.s
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78575l0.m246789l0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c3 = C77028m.m241495c(companion, (Function1) objMo12199O3);
                AbstractC31158c abstractC31158cM223049c2 = C71326e.m223049c(iIntValue2, interfaceC3048aMo12172C, 0);
                DestinationRecommendationIcon destinationRecommendationIconM143718i02 = C45622e0.m143718i0(destinationRecommendationMessaging);
                C18470y.m46501b(abstractC31158cM223049c2, C68031g.m213507b(destinationRecommendationIconM143718i02 != null ? destinationRecommendationIconM143718i02.getSize() : null), modifierM241495c3, null, null, interfaceC3048aMo12172C, 0, 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246791m0(destinationRecommendationMessaging, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m246785j0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m246787k0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m246789l0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m246791m0(DestinationRecommendationMessaging destinationRecommendationMessaging, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246783i0(destinationRecommendationMessaging, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m246793n0(final DestinationRecommendationCardImage destinationRecommendationCardImage, final String str, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(555880375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationCardImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(555880375, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCard (DestinationRecommendationNeighborhoodsContainer.kt:271)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = destinationRecommendationCardImage.getImpression().getDestinationRecommendationAnalytics();
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-59738445, true, new b(destinationRecommendationCardImage, interfaceC45644m0), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            String referrerId = destinationRecommendationAnalytics.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(-1064944524);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vy1.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78575l0.m246795o0(interfaceC74590vM234673a, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion, referrerId, false, false, (Function0) objMo12199O, 6, null);
            interfaceC3048aMo12172C.mo12271u(-1064941170);
            boolean zMo12203Q2 = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationCardImage);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vy1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78575l0.m246797p0(destinationRecommendationCardImage, str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, C77028m.m241498f(modifierM245677h, false, (Function1) objMo12199O2, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246799q0(destinationRecommendationCardImage, str, interfaceC45644m0, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m246795o0(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m246797p0(DestinationRecommendationCardImage destinationRecommendationCardImage, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, m246749P0(destinationRecommendationCardImage, str));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m246799q0(DestinationRecommendationCardImage destinationRecommendationCardImage, String str, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246793n0(destinationRecommendationCardImage, str, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246801r0(final p183dn.DestinationRecommendationCardImage r7, final ly1.InterfaceC45644m0 r8, androidx.compose.runtime.InterfaceC3048a r9, final int r10) {
        /*
            r0 = -1159804832(0xffffffffbadec860, float:-0.0016996972)
            androidx.compose.runtime.a r4 = r9.mo12172C(r0)
            r9 = r10 & 6
            if (r9 != 0) goto L16
            boolean r9 = r4.mo12203Q(r7)
            if (r9 == 0) goto L13
            r9 = 4
            goto L14
        L13:
            r9 = 2
        L14:
            r9 = r9 | r10
            goto L17
        L16:
            r9 = r10
        L17:
            r1 = r10 & 48
            if (r1 != 0) goto L30
            r1 = r10 & 64
            if (r1 != 0) goto L24
            boolean r1 = r4.mo12268t(r8)
            goto L28
        L24:
            boolean r1 = r4.mo12203Q(r8)
        L28:
            if (r1 == 0) goto L2d
            r1 = 32
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r9 = r9 | r1
        L30:
            r1 = r9 & 19
            r2 = 18
            if (r1 != r2) goto L42
            boolean r1 = r4.mo12229d()
            if (r1 != 0) goto L3d
            goto L42
        L3d:
            r4.mo12256p()
            goto Lcf
        L42:
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L4e
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCardContent (DestinationRecommendationNeighborhoodsContainer.kt:296)"
            androidx.compose.runtime.C3049b.m12472S(r0, r9, r1, r2)
        L4e:
            dn.t2$a r9 = r7.getAttribution()
            r0 = 0
            if (r9 == 0) goto L5a
            dn.r3 r9 = r9.getDestinationRecommendationImageAttribution()
            goto L5b
        L5a:
            r9 = r0
        L5b:
            r1 = 0
            if (r9 == 0) goto Lac
            java.lang.String r2 = r9.getText()
            int r2 = r2.length()
            r3 = 1
            if (r2 <= 0) goto L6b
            r2 = r3
            goto L6c
        L6b:
            r2 = r1
        L6c:
            if (r2 == 0) goto Lac
            r0 = -1839339337(0xffffffff925de8b7, float:-7.0022147E-28)
            r4.mo12271u(r0)
            bd3.c$a r1 = new bd3.c$a
            bd3.a$b r0 = new bd3.a$b
            vy1.l0$c r2 = new vy1.l0$c
            r2.<init>(r9, r8)
            r9 = 177612305(0xa962611, float:1.4458794E-32)
            r5 = 54
            v0.a r9 = p658v0.C76975c.m241308e(r9, r3, r2, r4, r5)
            r0.<init>(r9)
            r1.<init>(r0)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.p019ui.Modifier.INSTANCE
            java.lang.String r0 = "NeighborhoodCardContentAttribution"
            androidx.compose.ui.Modifier r2 = androidx.compose.p019ui.platform.C3519q2.m15206a(r9, r0)
            vy1.l0$d r9 = new vy1.l0$d
            r9.<init>(r7)
            r0 = -1845998461(0xffffffff91f84c83, float:-3.9174655E-28)
            v0.a r3 = p658v0.C76975c.m241308e(r0, r3, r9, r4, r5)
            int r9 = bd3.AbstractC6422c.a.f33425b
            r5 = r9 | 432(0x1b0, float:6.05E-43)
            r6 = 0
            xa3.C81911b.m259384a(r1, r2, r3, r4, r5, r6)
            r4.mo12262r()
            goto Lc6
        Lac:
            r9 = -1838755297(0xffffffff9266d21f, float:-7.2834198E-28)
            r4.mo12271u(r9)
            dn.t2$b r9 = r7.getImage()
            if (r9 == 0) goto Lbc
            java.lang.String r0 = r9.getUrl()
        Lbc:
            if (r0 != 0) goto Lc0
            java.lang.String r0 = ""
        Lc0:
            m246805t0(r0, r4, r1)
            r4.mo12262r()
        Lc6:
            boolean r9 = androidx.compose.runtime.C3049b.m12463J()
            if (r9 == 0) goto Lcf
            androidx.compose.runtime.C3049b.m12471R()
        Lcf:
            n0.i2 r9 = r4.mo12181F()
            if (r9 == 0) goto Ldd
            vy1.p r0 = new vy1.p
            r0.<init>()
            r9.mo12535a(r0)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vy1.C78575l0.m246801r0(dn.t2, ly1.m0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: s0 */
    public static final Unit m246803s0(DestinationRecommendationCardImage destinationRecommendationCardImage, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246801r0(destinationRecommendationCardImage, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final void m246805t0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1549143755);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1549143755, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCardContentImage (DestinationRecommendationNeighborhoodsContainer.kt:320)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "NeighborhoodCardContentImage"), "", new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247573j, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1597872, 0, 8096);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246807u0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u0 */
    public static final Unit m246807u0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246805t0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final void m246809v0(final List<DestinationRecommendationCardImage> list, final String str, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1248756397);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1248756397, i15, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodCarousel (DestinationRecommendationNeighborhoodsContainer.kt:230)");
            }
            if (list.size() > 1) {
                interfaceC3048aMo12172C.mo12271u(-583880374);
                C46540c.m146582g(list.size(), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "DestinationRecommendationNeighborhoodCarousel"), null, null, new CarouselFreeScrollVisibleItemStyle(1, 2, 4), null, null, null, false, false, null, null, null, null, C76975c.m241308e(621590665, true, new e(list, str, interfaceC45644m0, externalDestinationAnalyticsData), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, CarouselFreeScrollVisibleItemStyle.f216068d << 12, 24576, 16364);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-583091083);
                Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                m246793n0((DestinationRecommendationCardImage) CollectionsKt.m123361v0(list), str, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048aMo12172C, i15 & 8176);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246811w0(list, str, interfaceC45644m0, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w0 */
    public static final Unit m246811w0(List list, String str, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246809v0(list, str, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final void m246813x0(final DestinationRecommendationNeighborhoodQuery.Card card, final DestinationRecommendationMap.Map map, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        final DestinationRecommendationNeighborhoodQuery.Card card2;
        int i15;
        DestinationRecommendationMap.Map map2;
        DestinationMapMarker.MarkerPosition markerPositionM143760w0;
        DestinationRecommendationCardContent.OnEGDSParagraph onEGDSParagraph;
        DestinationRecommendationHeading destinationRecommendationHeading;
        final InterfaceC45644m0 interfaceC45644m02 = interfaceC45644m0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(632914446);
        if ((i14 & 6) == 0) {
            card2 = card;
            i15 = (interfaceC3048aMo12172C.mo12203Q(card2) ? 4 : 2) | i14;
        } else {
            card2 = card;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(map) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m02) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m02) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            map2 = map;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(632914446, i16, -1, "com.eg.shareduicomponents.destination.neigborhoods.NeighborhoodDescription (DestinationRecommendationNeighborhoodsContainer.kt:337)");
            }
            DestinationRecommendationCardContent destinationRecommendationCardContentM143659J = C45622e0.m143659J(card2);
            if (destinationRecommendationCardContentM143659J == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vy1.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C78575l0.m246815y0(card2, map, externalDestinationAnalyticsData, interfaceC45644m02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            map2 = map;
            DestinationRecommendationCard.Button button = card.getDestinationRecommendationCard().getButton();
            ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 8, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            DestinationRecommendationCardContent.Heading heading = destinationRecommendationCardContentM143659J.getHeading();
            String text = null;
            String title = (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) ? null : destinationRecommendationHeading.getTitle();
            if (title == null) {
                title = "";
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18400a1.m45686b(title, AbstractC52077e.h.f208223b, C3519q2.m15206a(InterfaceC2035o1.m7538e(C2038p1.f10238a, C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 5, null), 1.0f, false, 2, null), "NeighborhoodDescriptionTitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 24576, 232);
            DestinationRecommendationMapButton destinationRecommendationMapButton = button != null ? button.getDestinationRecommendationMapButton() : null;
            if (map2 != null) {
                String action = destinationRecommendationMapButton != null ? destinationRecommendationMapButton.getAction() : null;
                if (action == null) {
                    action = "";
                }
                markerPositionM143760w0 = C45622e0.m143760w0(map2, action);
            } else {
                markerPositionM143760w0 = null;
            }
            interfaceC3048aMo12172C.mo12271u(-381286971);
            if (destinationRecommendationMapButton != null && markerPositionM143760w0 != null) {
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                m246719A0(destinationRecommendationMapButton, markerPositionM143760w0, externalDestinationAnalyticsData, interfaceC3048aMo12172C, i16 & 896);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            DestinationRecommendationCardContent.Content content = destinationRecommendationCardContentM143659J.getContent();
            if (content != null && (onEGDSParagraph = content.getOnEGDSParagraph()) != null) {
                text = onEGDSParagraph.getText();
            }
            String str = text;
            interfaceC3048aMo12172C.mo12271u(227308762);
            if (!(str == null || str.length() == 0)) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                C18400a1.m45686b(str, AbstractC52077e.p.f208300b, C3519q2.m15206a(companion, "NeighborhoodDescriptionSubtitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.p.f208309k << 3) | 24960, 232);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            DestinationRecommendationMessaging destinationRecommendationMessagingM143750t = C45622e0.m143750t(card);
            interfaceC3048aMo12172C.mo12271u(227323400);
            if (destinationRecommendationMessagingM143750t == null) {
                interfaceC45644m02 = interfaceC45644m0;
            } else {
                interfaceC45644m02 = interfaceC45644m0;
                m246764Y(destinationRecommendationMessagingM143750t, interfaceC45644m02, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final DestinationRecommendationMap.Map map3 = map2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: vy1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78575l0.m246817z0(card, map3, externalDestinationAnalyticsData, interfaceC45644m02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y0 */
    public static final Unit m246815y0(DestinationRecommendationNeighborhoodQuery.Card card, DestinationRecommendationMap.Map map, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246813x0(card, map, externalDestinationAnalyticsData, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m246817z0(DestinationRecommendationNeighborhoodQuery.Card card, DestinationRecommendationMap.Map map, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m246813x0(card, map, externalDestinationAnalyticsData, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

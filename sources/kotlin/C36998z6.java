package kotlin;

import ac.AffiliateCarouselFragment;
import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C36998z6;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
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
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p176dc.AffiliateTravelerShopQuery;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p237fc.AffiliatesTravelShopDestinationData;
import p237fc.ErrorResponse;
import p237fc.SuccessResponse;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesTravelerCommonHeader;
import p378kc.AffiliatesTravelerErrorViewFragment;
import p396l2.C42759h;
import p607t1.C71323b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import tk1.C72895b;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import ys1.AbstractC86032e;
import ys1.C86044i;

/* compiled from: AffiliatesTravelerShop.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a#\u0010\b\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000f\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0012\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a!\u0010\u001c\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010$\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n2\b\b\u0002\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b(\u0010)¨\u0006-²\u0006\f\u0010*\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u0010\u0010,\u001a\u0004\u0018\u00010+8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Q", "(Landroidx/compose/runtime/a;I)V", "S", "Ln0/d3;", "Luz2/d;", "Ldc/a$c;", "state", "N", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "", "Lfc/b6$r;", "impressionAnalytics", "Ltz2/v;", "tracking", "b0", "(Ljava/util/List;Ltz2/v;)V", "Lfc/w5$c;", "a0", "Ldc/a$a;", "data", "I", "(Ldc/a$a;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "Lfc/b6$k;", "creatorImage", "Landroidx/compose/ui/Modifier;", "modifier", "D", "(Lfc/b6$k;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "x", "(Ldc/a$a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "filteredCuratedTripsIds", "", "isFiltered", "U", "(Ldc/a$a;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "Lfc/b6$c0;", "shopDetails", "r", "(Lfc/b6$c0;Landroidx/compose/runtime/a;I)V", "showTitleInToolbar", "Lfc/p1;", "filteredData", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.z6 */
/* loaded from: classes18.dex */
public final class C36998z6 {

    /* compiled from: AffiliatesTravelerShop.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliatesTravelerShopKt$AffiliateTravelerShopItems$1$1", m123675f = "AffiliatesTravelerShop.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jj1.z6$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141978d;

        /* renamed from: e */
        public /* synthetic */ Object f141979e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f141980f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141981g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<AffiliatesTravelShopDestinationData> f141982h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<AffiliatesTravelShopDestinationData> interfaceC53449i12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f141980f = interfaceC77835d;
            this.f141981g = interfaceC53449i1;
            this.f141982h = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m110539n(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C72895b c72895b) {
            C36998z6.m110485B(interfaceC53449i1, c72895b.getPayload().getIsFiltered());
            C36998z6.m110537z(interfaceC53449i12, c72895b.getPayload().getSelectedFilterData());
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f141980f, this.f141981g, this.f141982h, continuation);
            aVar.f141979e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141978d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f141979e;
            InterfaceC77835d interfaceC77835d = this.f141980f;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f141981g;
            final InterfaceC53449i1<AffiliatesTravelShopDestinationData> interfaceC53449i12 = this.f141982h;
            Function1 function1 = new Function1() { // from class: jj1.y6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C36998z6.a.m110539n(interfaceC53449i1, interfaceC53449i12, (C72895b) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C72895b.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerShop.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliatesTravelerShopKt$AffiliateTravelerShopResponseHandler$1$1$1", m123675f = "AffiliatesTravelerShop.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: jj1.z6$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141983d;

        /* renamed from: e */
        public final /* synthetic */ SuccessResponse f141984e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f141985f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SuccessResponse successResponse, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f141984e = successResponse;
            this.f141985f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f141984e, this.f141985f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AffiliateCarouselFragment affiliateCarouselFragment;
            List<AffiliateCarouselFragment.ImpressionAnalytic> listM1316a;
            C23268a.m68194g();
            if (this.f141983d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            SuccessResponse.CuratedTrips curatedTrips = this.f141984e.getCuratedTrips();
            if (curatedTrips != null && (affiliateCarouselFragment = curatedTrips.getAffiliateCarouselFragment()) != null && (listM1316a = affiliateCarouselFragment.m1316a()) != null) {
                InterfaceC74590v interfaceC74590v = this.f141985f;
                Iterator<T> it = listM1316a.iterator();
                while (it.hasNext()) {
                    C75879b.m237729K0(interfaceC74590v, "Travel Shop", ((AffiliateCarouselFragment.ImpressionAnalytic) it.next()).getPayload());
                }
            }
            C36998z6.m110513b0(this.f141984e.m79297f(), this.f141985f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerShop.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.AffiliatesTravelerShopKt$AffiliateTravelerShopResponseHandler$2$1$1", m123675f = "AffiliatesTravelerShop.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.z6$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141986d;

        /* renamed from: e */
        public final /* synthetic */ ErrorResponse f141987e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f141988f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ErrorResponse errorResponse, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f141987e = errorResponse;
            this.f141988f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f141987e, this.f141988f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141986d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C36998z6.m110511a0(this.f141987e.m79985c(), this.f141988f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final boolean m110484A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final void m110485B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public static final Unit m110486C(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110535x(affiliatesTravelerShopDetails, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m110487D(final SuccessResponse.CreatorImage creatorImage, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String strM120541e;
        InterfaceC3048a interfaceC3048a2;
        Image image;
        String strM120543g;
        Image image2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2053129214);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(creatorImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2053129214, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateTravelerShopProfileImage (AffiliatesTravelerShop.kt:249)");
            }
            final boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            final long jM47433am = c18516a.m47433am(interfaceC3048aMo12172C, i16);
            final long jM47790o5 = c18516a.m47790o5(interfaceC3048aMo12172C, i16);
            float f14 = 84;
            Modifier modifierM13892a = C3274k.m13892a(C2066z0.m7643d(C2043r1.m7587v(C3519q2.m15206a(Modifier.INSTANCE, "profileImageCanvas"), C42759h.m134762p(f14)), C42759h.m134762p(C42759h.m134762p(23) - C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), C42759h.m134762p(-C42759h.m134762p(C42759h.m134762p(f14) / 2))), 1.0f);
            interfaceC3048aMo12172C.mo12271u(-1158420963);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.k6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36998z6.m110488E((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM13892a, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-1158420494);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM10476a) | interfaceC3048aMo12172C.mo12286z(jM47790o5) | interfaceC3048aMo12172C.mo12286z(jM47433am);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: jj1.l6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36998z6.m110489F(zM10476a, jM47790o5, jM47433am, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1965l.m7193a(modifierM241495c, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (creatorImage == null || (image2 = creatorImage.getImage()) == null || (strM120541e = image2.m120541e()) == null) {
                strM120541e = "";
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote((creatorImage == null || (image = creatorImage.getImage()) == null || (strM120543g = image.m120543g()) == null) ? "" : strM120543g, false, null, false, 14, null);
            float f15 = 80;
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(C42759h.m134762p(f15), C42759h.m134762p(f15), null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            interfaceC3048aMo12172C.mo12271u(-1158402159);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: jj1.m6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36998z6.m110490G((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241498f(modifier, false, (Function1) objMo12199O3, 1, null), strM120541e, sizeValue, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8096);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.n6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110491H(creatorImage, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m110488E(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m110489F(boolean z14, long j14, long j15, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC26244f.m77887a1(Canvas, z14 ? j14 : j15, 0.0f, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m110490G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m110491H(SuccessResponse.CreatorImage creatorImage, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110487D(creatorImage, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m110492I(@NotNull final AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1248739732);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1248739732, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateTravelerShopResponseHandler (AffiliatesTravelerShop.kt:162)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            SuccessResponse successResponse = data.getSuccessResponse();
            interfaceC3048aMo12172C.mo12271u(1801235576);
            if (successResponse != null) {
                String shopName = data.getSuccessResponse().getShopDetails().getShopName();
                AffiliatesTravelerCommonHeader affiliatesTravelerCommonHeader = successResponse.getShopHeader().getAffiliatesTravelerCommonHeader();
                List<SuccessResponse.ImpressionAnalytic> listM79297f = successResponse.m79297f();
                interfaceC3048aMo12172C.mo12271u(-597554784);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(successResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(successResponse, interfaceC74590vM234673a, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(listM79297f, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                final ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
                final float fM134762p = C42759h.m134762p(660);
                interfaceC3048aMo12172C.mo12271u(-955152411);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: jj1.s6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(C36998z6.m110493J(scrollStateM6664c, fM134762p));
                        }
                    });
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(companion, "scrollableColumn"), scrollStateM6664c, false, null, false, 14, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
                int i16 = i15;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                m110533v(data, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12244l();
                if (m110494K(interfaceC53426d3)) {
                    interfaceC3048aMo12172C.mo12271u(455387209);
                    C36966w7.m110455g(affiliatesTravelerCommonHeader, shopName, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(455484332);
                    C36966w7.m110460l(affiliatesTravelerCommonHeader, shopName, c2024l.mo7508d(companion, companion2.m12810m()), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ErrorResponse errorResponse = data.getErrorResponse();
            if (errorResponse != null) {
                List<ErrorResponse.ImpressionAnalytic> listM79985c = errorResponse.m79985c();
                interfaceC3048aMo12172C.mo12271u(-597515568);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(errorResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new c(errorResponse, interfaceC74590vM234673a, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(listM79985c, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
                AffiliatesTravelerErrorViewFragment affiliatesTravelerErrorViewFragment = errorResponse.getErrorView().getAffiliatesTravelerErrorViewFragment();
                interfaceC3048aMo12172C.mo12271u(-597505355);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: jj1.t6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36998z6.m110495L(context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C36709a2.m109725s(affiliatesTravelerErrorViewFragment, false, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0, 2);
                Unit unit2 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.u6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110496M(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final boolean m110493J(ScrollState scrollState, float f14) {
        return ((float) scrollState.m6678j()) > f14;
    }

    /* renamed from: K */
    public static final boolean m110494K(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: L */
    public static final Unit m110495L(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m110496M(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110492I(affiliatesTravelerShopDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110497N(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p176dc.AffiliateTravelerShopQuery.Data>> r8, androidx.compose.runtime.InterfaceC3048a r9, final int r10) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36998z6.m110497N(n0.d3, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: O */
    public static final Unit m110498O(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m110499P(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110497N(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m110500Q(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1754318620);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1754318620, i14, -1, "com.eg.shareduicomponents.affiliate.LaunchConnections (AffiliatesTravelerShop.kt:89)");
            }
            C86044i.m270196d(AbstractC86032e.b.f354903b.getRoute() + "?userToken={userToken}", interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.h6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110501R(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m110501R(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110500Q(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m110502S(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1182758673);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1182758673, i14, -1, "com.eg.shareduicomponents.affiliate.LaunchPublicProfile (AffiliatesTravelerShop.kt:94)");
            }
            C86044i.m270196d(AbstractC86032e.a.f354902b.getRoute(), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.p6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110503T(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m110503T(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110502S(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014e  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110504U(p176dc.AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails r24, java.util.List<java.lang.String> r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36998z6.m110504U(dc.a$a, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m110505V(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110504U(affiliatesTravelerShopDetails, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m110511a0(List<ErrorResponse.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C75879b.m237775Z1(interfaceC74590v, ((ErrorResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Travel Shop");
            }
        }
    }

    /* renamed from: b0 */
    public static final void m110513b0(List<SuccessResponse.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = ((SuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent();
                if (affiliatesImpressionAnalyticEvent != null) {
                    C75879b.m237787c2(interfaceC74590v, affiliatesImpressionAnalyticEvent, "Travel Shop");
                }
            }
        }
    }

    /* renamed from: r */
    public static final void m110529r(final SuccessResponse.ShopDetails shopDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String strM120543g;
        InterfaceC3048a interfaceC3048a2;
        SuccessResponse.ShopImage shopImage;
        Image image;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1047259473);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shopDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1047259473, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateTravelerShopHeroImage (AffiliatesTravelerShop.kt:388)");
            }
            final long jM223039a = C71323b.m223039a(C18515R.color.light_1__scrim, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-792523091);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.x6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36998z6.m110530s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "headerImage");
            interfaceC3048aMo12172C.mo12271u(-792519944);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM223039a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: jj1.i6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36998z6.m110531t(jM223039a, (InterfaceC26241c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C3082j.m12849d(modifierM15206a, (Function1) objMo12199O2), 0.0f, 1, null);
            if (shopDetails == null || (shopImage = shopDetails.getShopImage()) == null || (image = shopImage.getImage()) == null || (strM120543g = image.m120543g()) == null) {
                strM120543g = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), modifierM7573h, null, null, EnumC62199a.f247570g, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8108);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.j6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110532u(shopDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m110530s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m110531t(long j14, InterfaceC26241c drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.mo77875z0();
        InterfaceC26244f.m77878K0(drawWithContent, AbstractC3154b0.Companion.m13221m(AbstractC3154b0.INSTANCE, C41063f.m123530q(Color.m13116j(Color.m13120n(j14, 0.2f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m13116j(Color.INSTANCE.m13137g()), Color.m13116j(Color.m13120n(j14, 0.5f, 0.0f, 0.0f, 0.0f, 14, null))), 0.0f, 0.0f, 0, 12, null), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m110532u(SuccessResponse.ShopDetails shopDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110529r(shopDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m110533v(@NotNull final AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SuccessResponse.Creator creator;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(895828969);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(895828969, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliateTravelerShopHomePage (AffiliatesTravelerShop.kt:214)");
            }
            SuccessResponse successResponse = data.getSuccessResponse();
            SuccessResponse.ShopDetails shopDetails = successResponse != null ? successResponse.getShopDetails() : null;
            float f14 = 2;
            float fM134762p = C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(84) - C42759h.m134762p(C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b) * f14)) / f14);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            m110529r(shopDetails, interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m110487D((shopDetails == null || (creator = shopDetails.getCreator()) == null) ? null : creator.getCreatorImage(), C3080h.m12843a(C3274k.m13892a(C2066z0.m7643d(C3519q2.m15206a(companion, "profileImage"), C42759h.m134762p(23), C42759h.m134762p(-fM134762p)), 1.0f), C2329e.m8723g()), interfaceC3048aMo12172C, 0);
            m110535x(data, C2043r1.m7569d(C1882e.m6778d(C3519q2.m15206a(companion, "collectionsCard"), C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.v6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110534w(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m110534w(AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110533v(affiliatesTravelerShopDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m110535x(@NotNull AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails affiliatesTravelerShopDetails, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        float fM48144E5;
        List<String> list;
        SuccessResponse.ShopDetails shopDetails;
        InterfaceC3048a interfaceC3048a2;
        final AffiliateTravelerShopQuery.AffiliatesTravelerShopDetails data = affiliatesTravelerShopDetails;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(291175600);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(291175600, i16, -1, "com.eg.shareduicomponents.affiliate.AffiliateTravelerShopItems (AffiliatesTravelerShop.kt:288)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(1367884254);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1367887225);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1367889432);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(interfaceC77835d, interfaceC53449i12, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            Modifier modifierM6778d = C1882e.m6778d(modifier, C18516a.f60310a.m47206S3(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            modifier2 = modifier;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7352o(modifierM6778d, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            SuccessResponse successResponse = data.getSuccessResponse();
            interfaceC3048aMo12172C.mo12271u(165421841);
            if (successResponse == null) {
                list = null;
            } else {
                C2008g.e eVarM7422c = c2008g.m7422c();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion4, 0.0f, 1, null), 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 11, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7422c, companion2.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C2038p1 c2038p1 = C2038p1.f10238a;
                SuccessResponse successResponse2 = data.getSuccessResponse();
                SuccessResponse.Creator creator = (successResponse2 == null || (shopDetails = successResponse2.getShopDetails()) == null) ? null : shopDetails.getCreator();
                Modifier modifierMo7513c = c2038p1.mo7513c(companion4, companion2.m12806i());
                if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                    interfaceC3048aMo12172C.mo12271u(-1689736408);
                    fM48144E5 = C42759h.m134762p(C42759h.m134762p(c18518c.m48144E5(interfaceC3048aMo12172C, i17) + c18518c.m48517z5(interfaceC3048aMo12172C, i17)) + c18518c.m48469t5(interfaceC3048aMo12172C, i17));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1689599078);
                    fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i17);
                    interfaceC3048aMo12172C.mo12262r();
                }
                list = null;
                C36761e6.m110093M(creator, C2043r1.m7565I(C1998d1.m7352o(modifierMo7513c, fM48144E5, 0.0f, 0.0f, 0.0f, 14, null), null, false, 3, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
                C36761e6.m110112c0(data, interfaceC3048aMo12172C, i16 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(165448946);
            if (C36721b2.m109740f(abstractC74583o)) {
                AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationDataM110536y = m110536y(interfaceC53449i1);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m110504U(data, affiliatesTravelShopDestinationDataM110536y != null ? affiliatesTravelShopDestinationDataM110536y.m79739b() : list, m110484A(interfaceC53449i12), interfaceC3048a2, i16 & 14, 0);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationDataM110536y2 = m110536y(interfaceC53449i1);
            List<String> listM79738a = affiliatesTravelShopDestinationDataM110536y2 != null ? affiliatesTravelShopDestinationDataM110536y2.m79738a() : list;
            data = affiliatesTravelerShopDetails;
            C36736c5.m109955C(data, listM79738a, m110484A(interfaceC53449i12), interfaceC3048a2, i16 & 14, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.w6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36998z6.m110486C(data, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final AffiliatesTravelShopDestinationData m110536y(InterfaceC53449i1<AffiliatesTravelShopDestinationData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final void m110537z(InterfaceC53449i1<AffiliatesTravelShopDestinationData> interfaceC53449i1, AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationData) {
        interfaceC53449i1.setValue(affiliatesTravelShopDestinationData);
    }
}

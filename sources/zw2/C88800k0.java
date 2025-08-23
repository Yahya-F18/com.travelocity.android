package zw2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.C3684r0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import bd0.TripMapItemCardAction;
import bd0.TripUIFullScreenMap;
import bd0.TripsUICloseMapFloatingActionButton;
import bd0.TripsUIMapItemsCard;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import du3.C23268a;
import e60.TripsPlannedItemCard;
import e60.TripsUIBookedItemCard;
import e60.TripsUICanceledItemCard;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EgdsBasicMap;
import ke.Image;
import ke.UiLinkAction;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52077e;
import mu2.AbstractC53214a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.InterfaceC74590v;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xv3.InterfaceC84103o0;
import yq1.C85917e;
import yq1.DynamicMapData;
import yq1.DynamicMapEventMetadata;
import yq1.DynamicMapMarkers;
import zw2.InterfaceC88777c;

/* compiled from: TripsFullScreenMapGroup.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001aO\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aI\u0010\u001f\u001a\u00020\b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010!\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b!\u0010\"\u001a'\u0010%\u001a\u0004\u0018\u00010$2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&\u001a)\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0013\u00101\u001a\u000200*\u00020/H\u0002¢\u0006\u0004\b1\u00102\u001a1\u00107\u001a\u00020\b2\u0006\u00103\u001a\u0002002\b\u00104\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\b05H\u0003¢\u0006\u0004\b7\u00108\"\u001a\u0010>\u001a\u0002098\u0000X\u0081\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u001a\u0010B\u001a\u00020\u000f*\u0004\u0018\u00010?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u001a\u0010E\u001a\u0004\u0018\u00010\u000f*\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006G²\u0006\u000e\u0010F\u001a\u0004\u0018\u00010$8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzw2/x;", "tripsMapData", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lmu2/a$a;", "", "onFullScreenMapBackClick", "Ln0/i1;", "Lzw2/j;", "tripsMapCardData", "w", "(Lzw2/x;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;II)V", "", "description", "", "backIcon", "onClick", "p", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lbd0/l$a;", "tripsCardList", "Lbd0/l$c;", "enrichedCardList", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "Ltz2/v;", "tracking", "z", "(Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/Modifier;Lcom/expedia/android/maps/api/MapFeature;Ltz2/v;Landroidx/compose/runtime/a;I)V", "m", "(Lcom/expedia/android/maps/api/MapFeature;Ljava/util/List;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;II)V", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lzw2/c;", "G", "(Ljava/util/List;Ljava/lang/String;)Lzw2/c;", "onMapFeatureClicked", "Lzw2/k;", "H", "(Lcom/expedia/android/maps/api/MapFeature;Ljava/util/List;)Lzw2/k;", "tripsCardData", "", "J", "(Lzw2/k;)Z", "Lke/n0;", "Lyq1/a;", "K", "(Lke/n0;)Lyq1/a;", "egdsBasicMapSchema", "egMapConfiguration", "Lkotlin/Function0;", "cardContent", "u", "(Lyq1/a;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lyq1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyq1/b;", "I", "()Lyq1/b;", "tripsMapEventMetadata", "Lbd0/f0;", "F", "(Lbd0/f0;)Ljava/lang/String;", "contentDescription", "E", "(Lzw2/k;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "mapCard", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.k0 */
/* loaded from: classes2.dex */
public final class C88800k0 {

    /* renamed from: a */
    @NotNull
    public static final DynamicMapEventMetadata f367243a = new DynamicMapEventMetadata("trips-map-actionLocation", "Trip-Overview", null, "Trip", null, null, 52, null);

    /* compiled from: TripsFullScreenMapGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsMap.TripsFullScreenMapGroupKt$EnrichedMapCard$1$1$1", m123675f = "TripsFullScreenMapGroup.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zw2.k0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367244d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f367245e;

        /* renamed from: f */
        public final /* synthetic */ MapFeature f367246f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, MapFeature mapFeature, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f367245e = interfaceC74590v;
            this.f367246f = mapFeature;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f367245e, this.f367246f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367244d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C85917e.m269754i(this.f367245e, C88800k0.m279070I(), this.f367246f.getId(), this.f367246f.getType() == MapFeature.Type.PLACE, null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFullScreenMapGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.k0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f367247d;

        /* renamed from: e */
        public final /* synthetic */ TripsFullScreenMapData f367248e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<TripMapCard> f367249f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f367250g;

        public b(InterfaceC2021k interfaceC2021k, TripsFullScreenMapData tripsFullScreenMapData, InterfaceC53449i1<TripMapCard> interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
            this.f367247d = interfaceC2021k;
            this.f367248e = tripsFullScreenMapData;
            this.f367249f = interfaceC53449i1;
            this.f367250g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m279099a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-34892905, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.TripsFullScreenMap.<anonymous>.<anonymous>.<anonymous> (TripsFullScreenMapGroup.kt:107)");
            }
            C88800k0.m279098z(this.f367248e.m279150a(), this.f367248e.m279153d(), this.f367247d.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12799b()), this.f367249f.getValue().getMapFeature(), this.f367250g, interfaceC3048a, MapFeature.$stable << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279099a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"zw2/k0$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zw2.k0$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1 f367251a;

        public c(InterfaceC53449i1 interfaceC53449i1) {
            this.f367251a = interfaceC53449i1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f367251a.setValue(new TripMapCard(null));
        }
    }

    /* compiled from: TripsFullScreenMapGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsMap.TripsFullScreenMapGroupKt$TripsMapCard$1$2$1", m123675f = "TripsFullScreenMapGroup.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zw2.k0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367252d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f367253e;

        /* renamed from: f */
        public final /* synthetic */ MapFeature f367254f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC74590v interfaceC74590v, MapFeature mapFeature, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f367253e = interfaceC74590v;
            this.f367254f = mapFeature;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f367253e, this.f367254f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367252d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C85917e.m269754i(this.f367253e, C88800k0.m279070I(), this.f367254f.getId(), this.f367254f.getType() == MapFeature.Type.PLACE, null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsFullScreenMapGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zw2.k0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsDetailCard f367255d;

        /* compiled from: TripsFullScreenMapGroup.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zw2.k0$e$a */
        public static final class a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f367256d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f367257e;

            /* renamed from: f */
            public final /* synthetic */ TripsDetailCard f367258f;

            public a(C3662g c3662g, C3662g c3662g2, TripsDetailCard tripsDetailCard) {
                this.f367256d = c3662g;
                this.f367257e = c3662g2;
                this.f367258f = tripsDetailCard;
            }

            /* renamed from: a */
            public final void m279101a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f367256d.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f367257e.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3691y.Companion companion = InterfaceC3691y.INSTANCE;
                constrainAs.m15655v(companion.m15789e(0.34f));
                constrainAs.m15652s(companion.m15789e(1.0f));
                String imgUrl = this.f367258f.getImgUrl();
                constrainAs.m15654u((imgUrl == null || imgUrl.length() == 0) ? C3684r0.INSTANCE.m15774a() : C3684r0.INSTANCE.m15776c());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m279101a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsFullScreenMapGroup.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zw2.k0$e$b */
        public static final class b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f367259d;

            public b(C3662g c3662g) {
                this.f367259d = c3662g;
            }

            /* renamed from: a */
            public final void m279102a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f367259d.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m279102a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsFullScreenMapGroup.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zw2.k0$e$c */
        public static final class c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f367260d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f367261e;

            /* renamed from: f */
            public final /* synthetic */ TripsDetailCard f367262f;

            public c(C3662g c3662g, C3662g c3662g2, TripsDetailCard tripsDetailCard) {
                this.f367260d = c3662g;
                this.f367261e = c3662g2;
                this.f367262f = tripsDetailCard;
            }

            /* renamed from: a */
            public final void m279103a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f367260d.getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f367261e.getBottom(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
                String description = this.f367262f.getDescription();
                constrainAs.m15654u((description == null || description.length() == 0) ? C3684r0.INSTANCE.m15774a() : C3684r0.INSTANCE.m15776c());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m279103a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zw2.k0$e$d */
        public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f367263d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C3673l0 c3673l0) {
                super(1);
                this.f367263d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f367263d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zw2.k0$e$e, reason: collision with other inner class name */
        public static final class C90391e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f367264d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f367265e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f367266f;

            /* renamed from: g */
            public final /* synthetic */ TripsDetailCard f367267g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90391e(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, TripsDetailCard tripsDetailCard) {
                super(2);
                this.f367265e = constraintLayoutScope;
                this.f367266f = function0;
                this.f367267g = tripsDetailCard;
                this.f367264d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f367265e.getHelpersHashCode();
                this.f367265e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f367265e;
                interfaceC3048a.mo12271u(244526079);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "TripFullScreenMapCardImage");
                interfaceC3048a.mo12271u(-2070316320);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12268t(this.f367267g);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(c3662gM15584b, c3662gM15585c, this.f367267g);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O);
                String imgUrl = this.f367267g.getImgUrl();
                if (imgUrl == null) {
                    imgUrl = " ";
                }
                C18399a0.m45666b(new AbstractC62206h.Remote(imgUrl, false, null, false, 14, null), modifierM15580o, null, null, EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8108);
                String heading = this.f367267g.getHeading();
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(heading == null ? "" : heading, null, true, null, null, 0, 58, null);
                AbstractC52077e.h hVar = AbstractC52077e.h.f208223b;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "TripFullScreenMapCardTitle");
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM48388j4 = c18518c.m48388j4(interfaceC3048a, i15);
                Modifier modifierM7351n = C1998d1.m7351n(modifierM15206a2, c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), fM48388j4);
                interfaceC3048a.mo12271u(-2070251599);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7351n, c3662gM15584b, (Function1) objMo12199O2);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                Modifier modifierM7560D = C2043r1.m7560D(modifierM15580o2, companion2.m12809l(), true);
                int i16 = EGDSTypographyAttributes.f58720g;
                C18400a1.m45685a(modifierM7560D, eGDSTypographyAttributes, hVar, interfaceC3048a, (i16 << 3) | (AbstractC52077e.h.f208232k << 6), 0);
                String description = this.f367267g.getDescription();
                EGDSTypographyAttributes eGDSTypographyAttributes2 = new EGDSTypographyAttributes(description == null ? "" : description, null, true, null, null, 0, 58, null);
                AbstractC52077e.q qVar = AbstractC52077e.q.f208310b;
                Modifier modifierM7351n2 = C1998d1.m7351n(C3519q2.m15206a(companion, "TripFullScreenMapCardDescription"), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48388j4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15));
                interfaceC3048a.mo12271u(-2070205418);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12268t(this.f367267g);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new c(c3662gM15583a, c3662gM15584b, this.f367267g);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C18400a1.m45685a(C2043r1.m7560D(constraintLayoutScope.m15580o(modifierM7351n2, c3662gM15585c, (Function1) objMo12199O3), companion2.m12809l(), true), eGDSTypographyAttributes2, qVar, interfaceC3048a, (i16 << 3) | (AbstractC52077e.q.f208319k << 6), 0);
                interfaceC3048a.mo12262r();
                if (this.f367265e.getHelpersHashCode() != helpersHashCode) {
                    this.f367266f.invoke();
                }
            }
        }

        public e(TripsDetailCard tripsDetailCard) {
            this.f367255d = tripsDetailCard;
        }

        /* renamed from: a */
        public final void m279100a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-976869267, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.TripsMapCard.<anonymous>.<anonymous> (TripsFullScreenMapGroup.kt:213)");
            }
            TripsDetailCard tripsDetailCard = this.f367255d;
            interfaceC3048a.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new d(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new C90391e(constraintLayoutScope, 0, pairM15574j.m122968b(), tripsDetailCard)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279100a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"zw2/k0$f", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zw2.k0$f */
    public static final class f implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC74590v f367268a;

        /* renamed from: b */
        public final /* synthetic */ TripsDetailCard f367269b;

        public f(InterfaceC74590v interfaceC74590v, TripsDetailCard tripsDetailCard) {
            this.f367268a = interfaceC74590v;
            this.f367269b = tripsDetailCard;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C68042r.m213549l(this.f367268a, this.f367269b.getCloseAnalytics());
        }
    }

    /* renamed from: A */
    public static final Unit m279062A(TripsDetailCard tripsDetailCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String strM279066E = m279066E(tripsDetailCard);
        if (strM279066E == null) {
            strM279066E = "";
        }
        C77035t.m241632d0(semantics, strM279066E);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m279063B(TripsDetailCard tripsDetailCard, InterfaceC80867b interfaceC80867b) {
        UiLinkAction uiLinkAction;
        InterfaceC80868c interfaceC80868cM255877h;
        TripsUIMapItemsCard.Action action = tripsDetailCard.getAction();
        if (action != null && (uiLinkAction = action.getTripMapItemCardAction().getUiLinkAction()) != null && (interfaceC80868cM255877h = C80871f.m255877h(uiLinkAction)) != null) {
            interfaceC80867b.navigate(interfaceC80868cM255877h);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final InterfaceC53418c0 m279064C(InterfaceC74590v interfaceC74590v, TripsDetailCard tripsDetailCard, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new f(interfaceC74590v, tripsDetailCard);
    }

    /* renamed from: D */
    public static final Unit m279065D(List list, List list2, Modifier modifier, MapFeature mapFeature, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279098z(list, list2, modifier, mapFeature, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final String m279066E(TripsDetailCard tripsDetailCard) {
        TripMapItemCardAction tripMapItemCardAction;
        UiLinkAction uiLinkAction;
        TripsUIMapItemsCard.Action action = tripsDetailCard.getAction();
        if (action == null || (tripMapItemCardAction = action.getTripMapItemCardAction()) == null || (uiLinkAction = tripMapItemCardAction.getUiLinkAction()) == null) {
            return null;
        }
        return uiLinkAction.getAccessibility();
    }

    /* renamed from: F */
    public static final String m279067F(TripsUICloseMapFloatingActionButton tripsUICloseMapFloatingActionButton) {
        String description;
        return (tripsUICloseMapFloatingActionButton == null || (description = tripsUICloseMapFloatingActionButton.getIcon().getMapIcon().getDescription()) == null) ? "" : description;
    }

    /* renamed from: G */
    public static final InterfaceC88777c m279068G(List<TripUIFullScreenMap.EnrichedCard> list, String str) {
        String identifier;
        String identifier2;
        String identifier3;
        for (TripUIFullScreenMap.EnrichedCard enrichedCard : list) {
            TripsPlannedItemCard tripsPlannedItemCard = enrichedCard.getTripsPlannedItemCard();
            if (tripsPlannedItemCard != null && (identifier3 = tripsPlannedItemCard.getIdentifier()) != null && StringsKt.m130301U(str, identifier3, false, 2, null)) {
                return new InterfaceC88777c.PlannedItemCard(enrichedCard.getTripsPlannedItemCard());
            }
            TripsUIBookedItemCard tripsUIBookedItemCard = enrichedCard.getTripsUIBookedItemCard();
            if (tripsUIBookedItemCard != null && (identifier2 = tripsUIBookedItemCard.getIdentifier()) != null && StringsKt.m130301U(str, identifier2, false, 2, null)) {
                return new InterfaceC88777c.BookedItemCard(enrichedCard.getTripsUIBookedItemCard());
            }
            TripsUICanceledItemCard tripsUICanceledItemCard = enrichedCard.getTripsUICanceledItemCard();
            if (tripsUICanceledItemCard != null && (identifier = tripsUICanceledItemCard.getIdentifier()) != null && StringsKt.m130301U(str, identifier, false, 2, null)) {
                return new InterfaceC88777c.CanceledItemCard(enrichedCard.getTripsUICanceledItemCard());
            }
        }
        return null;
    }

    /* renamed from: H */
    public static final TripsDetailCard m279069H(MapFeature mapFeature, List<TripUIFullScreenMap.Card> list) {
        TripUIFullScreenMap.Card card;
        TripsUIMapItemsCard.CloseAnalytics closeAnalytics;
        TripsUIMapItemsCard.Image image;
        Image image2;
        TripsUIMapItemsCard.Image image3;
        Image image4;
        List<String> listM27793f;
        Object next;
        ClientSideAnalytics clientSideAnalytics = null;
        String id4 = mapFeature != null ? mapFeature.getId() : null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((TripUIFullScreenMap.Card) next).getTripsUIMapItemsCard().getIdentifier().equals(id4)) {
                    break;
                }
            }
            card = (TripUIFullScreenMap.Card) next;
        } else {
            card = null;
        }
        TripsUIMapItemsCard tripsUIMapItemsCard = card != null ? card.getTripsUIMapItemsCard() : null;
        String primary = tripsUIMapItemsCard != null ? tripsUIMapItemsCard.getPrimary() : null;
        String str = (tripsUIMapItemsCard == null || (listM27793f = tripsUIMapItemsCard.m27793f()) == null) ? null : (String) CollectionsKt.firstOrNull(listM27793f);
        String strM120543g = (tripsUIMapItemsCard == null || (image3 = tripsUIMapItemsCard.getImage()) == null || (image4 = image3.getImage()) == null) ? null : image4.m120543g();
        String strM120541e = (tripsUIMapItemsCard == null || (image = tripsUIMapItemsCard.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120541e();
        TripsUIMapItemsCard.Action action = tripsUIMapItemsCard != null ? tripsUIMapItemsCard.getAction() : null;
        if (tripsUIMapItemsCard != null && (closeAnalytics = tripsUIMapItemsCard.getCloseAnalytics()) != null) {
            clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
        }
        return new TripsDetailCard(str, primary, strM120543g, strM120541e, action, clientSideAnalytics);
    }

    @NotNull
    /* renamed from: I */
    public static final DynamicMapEventMetadata m279070I() {
        return f367243a;
    }

    /* renamed from: J */
    public static final boolean m279071J(TripsDetailCard tripsDetailCard) {
        return tripsDetailCard.getHeading() == null && tripsDetailCard.getDescription() == null && tripsDetailCard.getImgUrl() == null && tripsDetailCard.getImgDescription() == null;
    }

    /* renamed from: K */
    public static final DynamicMapData m279072K(EgdsBasicMap egdsBasicMap) {
        EgdsBasicMap.Bounds bounds = egdsBasicMap.getBounds();
        EgdsBasicMap.Center center = egdsBasicMap.getCenter();
        Integer zoom = egdsBasicMap.getZoom();
        EgdsBasicMap.Config config = egdsBasicMap.getConfig();
        String label = egdsBasicMap.getLabel();
        return new DynamicMapData(bounds, center, null, egdsBasicMap.getInitialViewport(), zoom, new DynamicMapMarkers(egdsBasicMap.m120770i()), config, label, false, null, 772, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f8  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279085m(@org.jetbrains.annotations.NotNull final com.expedia.android.maps.api.MapFeature r18, @org.jetbrains.annotations.NotNull final java.util.List<bd0.TripUIFullScreenMap.EnrichedCard> r19, androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88800k0.m279085m(com.expedia.android.maps.api.MapFeature, java.util.List, androidx.compose.ui.Modifier, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final InterfaceC88777c m279086n(InterfaceC53449i1<InterfaceC88777c> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: o */
    public static final Unit m279087o(MapFeature mapFeature, List list, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279085m(mapFeature, list, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m279088p(final String str, final int i14, final Function1<? super AbstractC53214a.a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1266908016);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1266908016, i16, -1, "com.eg.shareduicomponents.trips.tripsMap.FullScreenMapCloseButton (TripsFullScreenMapGroup.kt:135)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1359637476);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: zw2.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88800k0.m279092t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            Modifier modifierM6657c = FocusableKt.m6657c(companion, false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(973473740);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zw2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88800k0.m279089q(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null), "TripFullScreenBackButton");
            AbstractC82441k.f fVar = AbstractC82441k.f.f340294b;
            AbstractC82436f.Leading leading = new AbstractC82436f.Leading(i14, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(973481467);
            boolean z15 = (i16 & 896) == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function0() { // from class: zw2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88800k0.m279090r(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(fVar, (Function0) objMo12199O3, modifierM15206a, leading, null, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1008);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zw2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88800k0.m279091s(str, i14, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m279089q(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m279090r(Function1 function1) {
        function1.invoke(AbstractC53214a.a.f213396a);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m279091s(String str, int i14, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279088p(str, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m279092t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279093u(final yq1.DynamicMapData r24, final com.expedia.android.maps.api.configuration.EGMapConfiguration r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88800k0.m279093u(yq1.a, com.expedia.android.maps.api.configuration.EGMapConfiguration, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m279094v(DynamicMapData dynamicMapData, EGMapConfiguration eGMapConfiguration, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279093u(dynamicMapData, eGMapConfiguration, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279095w(@org.jetbrains.annotations.NotNull final zw2.TripsFullScreenMapData r19, com.expedia.android.maps.api.configuration.EGMapConfiguration r20, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super mu2.AbstractC53214a.a, kotlin.Unit> r22, kotlin.InterfaceC53449i1<zw2.TripMapCard> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88800k0.m279095w(zw2.x, com.expedia.android.maps.api.configuration.EGMapConfiguration, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final InterfaceC53418c0 m279096x(InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new c(interfaceC53449i1);
    }

    /* renamed from: y */
    public static final Unit m279097y(TripsFullScreenMapData tripsFullScreenMapData, EGMapConfiguration eGMapConfiguration, Modifier modifier, Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279095w(tripsFullScreenMapData, eGMapConfiguration, modifier, function1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m279098z(final List<TripUIFullScreenMap.Card> list, final List<TripUIFullScreenMap.EnrichedCard> list2, @NotNull Modifier modifier, MapFeature mapFeature, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2 = modifier;
        final MapFeature mapFeature2 = mapFeature;
        Intrinsics.checkNotNullParameter(modifier2, "modifier");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1390951506);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(mapFeature2) : interfaceC3048aMo12172C.mo12203Q(mapFeature2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1390951506, i16, -1, "com.eg.shareduicomponents.trips.tripsMap.TripsMapCard (TripsFullScreenMapGroup.kt:166)");
            }
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            if (mapFeature2 != null) {
                interfaceC3048aMo12172C.mo12271u(-2144112694);
                if (list2 != null) {
                    m279085m(mapFeature2, list2, modifier2, tracking, interfaceC3048aMo12172C, ((i16 >> 3) & 7168) | MapFeature.$stable | ((i16 >> 9) & 14) | (i16 & 896), 0);
                    modifier2 = modifier2;
                    mapFeature2 = mapFeature2;
                }
                interfaceC3048aMo12172C.mo12262r();
                final TripsDetailCard tripsDetailCardM279069H = m279069H(mapFeature2, list);
                interfaceC3048aMo12172C.mo12271u(-2144094858);
                if (!m279071J(tripsDetailCardM279069H)) {
                    interfaceC3048aMo12172C.mo12271u(328768951);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 7168) == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(mapFeature2)));
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new d(tracking, mapFeature2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(tripsDetailCardM279069H, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                    Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(C3519q2.m15206a(modifier2, "TripFullScreenMapCard"), 0.0f, 1, null), null, false, 3, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(modifierM7561E, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), 2, null);
                    interfaceC3048aMo12172C.mo12271u(328791188);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsDetailCardM279069H);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: zw2.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C88800k0.m279062A(tripsDetailCardM279069H, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null);
                    EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-976869267, true, new e(tripsDetailCardM279069H), interfaceC3048aMo12172C, 54)), EnumC68177b.f272713e, null, null, EnumC68178c.f272727d, false, false, 108, null);
                    interfaceC3048aMo12172C.mo12271u(328963443);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(tripsDetailCardM279069H) | interfaceC3048aMo12172C.mo12203Q(interfaceC80867b);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: zw2.b0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C88800k0.m279063B(tripsDetailCardM279069H, interfaceC80867b);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18436j.m46018h(eGDSCardAttributes, modifierM241498f, (Function0) objMo12199O3, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
                    interfaceC3048aMo12172C.mo12271u(328972897);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(tripsDetailCardM279069H);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: zw2.c0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C88800k0.m279064C(tracking, tripsDetailCardM279069H, (C53423d0) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167423c(tripsDetailCardM279069H, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zw2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88800k0.m279065D(list, list2, modifier2, mapFeature2, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

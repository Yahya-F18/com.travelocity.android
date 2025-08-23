package uw1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88668j0;
import kotlin.C88673l;
import kotlin.C88678m1;
import kotlin.C88680n0;
import kotlin.C88683o0;
import kotlin.C88693r1;
import kotlin.C88700u;
import kotlin.C90423g0;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileProfileBaseQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import tm.UniversalProfileAdditionalTravelers;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileButton;
import tm.UniversalProfileHeading;
import tm.UniversalProfileInformation;
import tm.UniversalProfileMoreDetails;
import tm.UniversalProfileMoreDetailsMessagingCard;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileTravelerInformation;
import tw1.C74307f;
import tw1.C74309h;
import tw1.InterfaceC74303b;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uw1.C76733r;
import uw1.InterfaceC76717b;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TravelerInfo.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0017\u001a\u00020\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b%\u0010&\u001a1\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b)\u0010*\u001aA\u00100\u001a\u00020\u000e2\"\u0010/\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0-\u0012\u0006\u0012\u0004\u0018\u00010.0+2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0007¢\u0006\u0004\b0\u00101\u001a-\u00107\u001a\u0004\u0018\u0001062\u0006\u00102\u001a\u00020,2\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u000204\u0018\u000103¢\u0006\u0004\b7\u00108\u001a%\u0010<\u001a\u00020\u000e2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001092\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b<\u0010=¨\u0006@²\u0006\u000e\u0010?\u001a\u00020>8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Luw1/c;", "actionHandler", "Ltw1/b;", "signInActionHandler", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "u", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Luw1/c;Ltw1/b;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lrm/h$b;", "state", "Lkotlin/Function0;", "retry", Defaults.ABLY_VERSION_PARAM, "(Ln0/d3;Luw1/c;Ltw1/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltm/zd;", "fragment", "Ltz2/v;", "tracking", "w", "(Ltm/zd;Luw1/c;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ltm/d1;", "additionalTravelers", "Lzv1/u;", "onClickProvider", "Landroidx/compose/ui/Modifier;", "modifier", "o", "(Ltm/d1;Luw1/c;Lzv1/u;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Ltm/ga;", "moreDetails", "r", "(Ltm/ga;Luw1/c;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "showToast", "I", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "expandedAnalyticsType", "", "Ltm/d1$d;", "analyticsMap", "Ltm/u1;", "M", "(Ljava/lang/String;Ljava/util/Map;)Ltm/u1;", "", "Ltm/tb$a;", "analytics", "N", "(Ljava/util/List;Ltz2/v;)V", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uw1.r */
/* loaded from: classes18.dex */
public final class C76733r {

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.r$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<UniversalProfileButton.Action, Unit> {
        public a(Object obj) {
            super(1, obj, C88700u.class, "provide", "provide(Lcom/bex/graphqlmodels/spinner/customerProfile/fragment/UniversalProfileButton$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UniversalProfileButton.Action action) {
            m240425r(action);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m240425r(UniversalProfileButton.Action p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C88700u) this.receiver).m278658a(p04);
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfoKt$TravelerInfo$1$1", m123675f = "TravelerInfo.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uw1.r$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311281d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<UniversalProfileProfileBaseQuery.Data> f311282e;

        /* renamed from: f */
        public final /* synthetic */ UniversalProfileProfileBaseQuery f311283f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f311284g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f311285h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<UniversalProfileProfileBaseQuery.Data> interfaceC0087n, UniversalProfileProfileBaseQuery universalProfileProfileBaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f311282e = interfaceC0087n;
            this.f311283f = universalProfileProfileBaseQuery;
            this.f311284g = enumC81214a;
            this.f311285h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f311282e, this.f311283f, this.f311284g, this.f311285h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f311281d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f311282e.mo241L2(this.f311283f, this.f311284g, this.f311285h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.r$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileInformation f311286d;

        /* renamed from: e */
        public final /* synthetic */ C88700u f311287e;

        public c(UniversalProfileInformation universalProfileInformation, C88700u c88700u) {
            this.f311286d = universalProfileInformation;
            this.f311287e = c88700u;
        }

        /* renamed from: a */
        public final void m240426a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(257168621, i14, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerInfo.kt:258)");
            }
            C88678m1.m278616o(this.f311286d, this.f311287e, C3519q2.m15206a(Modifier.INSTANCE, "basicInfo"), interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m240426a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.r$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileInformation f311288d;

        /* renamed from: e */
        public final /* synthetic */ C88700u f311289e;

        public d(UniversalProfileInformation universalProfileInformation, C88700u c88700u) {
            this.f311288d = universalProfileInformation;
            this.f311289e = c88700u;
        }

        /* renamed from: a */
        public final void m240427a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2138312534, i14, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerInfo.kt:265)");
            }
            C88678m1.m278616o(this.f311288d, this.f311289e, C3519q2.m15206a(Modifier.INSTANCE, "contactInfo"), interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m240427a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.r$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileMoreDetails f311290d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76718c f311291e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f311292f;

        public e(UniversalProfileMoreDetails universalProfileMoreDetails, InterfaceC76718c interfaceC76718c, InterfaceC74590v interfaceC74590v) {
            this.f311290d = universalProfileMoreDetails;
            this.f311291e = interfaceC76718c;
            this.f311292f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m240428a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1466814798, i14, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerInfo.kt:273)");
            }
            C76733r.m240416r(this.f311290d, this.f311291e, C3519q2.m15206a(Modifier.INSTANCE, "moreDetails"), this.f311292f, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m240428a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw1.r$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileAdditionalTravelers f311293d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76718c f311294e;

        /* renamed from: f */
        public final /* synthetic */ C88700u f311295f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f311296g;

        public f(UniversalProfileAdditionalTravelers universalProfileAdditionalTravelers, InterfaceC76718c interfaceC76718c, C88700u c88700u, InterfaceC74590v interfaceC74590v) {
            this.f311293d = universalProfileAdditionalTravelers;
            this.f311294e = interfaceC76718c;
            this.f311295f = c88700u;
            this.f311296g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m240429a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1047344165, i14, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TravelerInfo.kt:283)");
            }
            C76733r.m240413o(this.f311293d, this.f311294e, this.f311295f, C3519q2.m15206a(Modifier.INSTANCE, "additionalTravelers"), this.f311296g, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m240429a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uw1.r$g */
    public static final class g implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<UniversalProfileProfileBaseQuery.Data>> f311297d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC76718c f311298e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74303b f311299f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0087n<UniversalProfileProfileBaseQuery.Data> f311300g;

        /* renamed from: h */
        public final /* synthetic */ UniversalProfileProfileBaseQuery f311301h;

        /* renamed from: i */
        public final /* synthetic */ EnumC81214a f311302i;

        /* renamed from: j */
        public final /* synthetic */ EnumC76865f f311303j;

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileProfileBaseQuery.Data>> interfaceC53426d3, InterfaceC76718c interfaceC76718c, InterfaceC74303b interfaceC74303b, InterfaceC0087n<UniversalProfileProfileBaseQuery.Data> interfaceC0087n, UniversalProfileProfileBaseQuery universalProfileProfileBaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f311297d = interfaceC53426d3;
            this.f311298e = interfaceC76718c;
            this.f311299f = interfaceC74303b;
            this.f311300g = interfaceC0087n;
            this.f311301h = universalProfileProfileBaseQuery;
            this.f311302i = enumC81214a;
            this.f311303j = enumC76865f;
        }

        /* renamed from: h */
        public static final Unit m240431h(InterfaceC0087n interfaceC0087n, UniversalProfileProfileBaseQuery universalProfileProfileBaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            interfaceC0087n.mo241L2(universalProfileProfileBaseQuery, enumC81214a, enumC76865f, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m240432g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1087810761, i14, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo.<anonymous> (TravelerInfo.kt:122)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, it);
            InterfaceC53426d3<AbstractC76863d<UniversalProfileProfileBaseQuery.Data>> interfaceC53426d3 = this.f311297d;
            InterfaceC76718c interfaceC76718c = this.f311298e;
            InterfaceC74303b interfaceC74303b = this.f311299f;
            final InterfaceC0087n<UniversalProfileProfileBaseQuery.Data> interfaceC0087n = this.f311300g;
            final UniversalProfileProfileBaseQuery universalProfileProfileBaseQuery = this.f311301h;
            final EnumC81214a enumC81214a = this.f311302i;
            final EnumC76865f enumC76865f = this.f311303j;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-2138426651);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087n) | interfaceC3048a.mo12203Q(universalProfileProfileBaseQuery) | interfaceC3048a.mo12268t(enumC81214a) | interfaceC3048a.mo12268t(enumC76865f);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uw1.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76733r.g.m240431h(interfaceC0087n, universalProfileProfileBaseQuery, enumC81214a, enumC76865f);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C76733r.m240420v(interfaceC53426d3, interfaceC76718c, interfaceC74303b, (Function0) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m240432g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", GrowthMobileProviderImpl.MESSAGE, ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfoKt$TravelerInfo$3$1", m123675f = "TravelerInfo.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
    /* renamed from: uw1.r$h */
    public static final class h extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311304d;

        /* renamed from: e */
        public /* synthetic */ Object f311305e;

        /* renamed from: f */
        public final /* synthetic */ C2831w2 f311306f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2831w2 c2831w2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f311306f = c2831w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f311306f, continuation);
            hVar.f311305e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311304d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String str = (String) this.f311305e;
                C2749h3 snackbarHostState = this.f311306f.getSnackbarHostState();
                this.f311304d = 1;
                if (C2749h3.m10859e(snackbarHostState, str, null, null, this, 6, null) == objM68194g) {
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
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((h) create(str, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfoKt$TravelerInfo$6$1", m123675f = "TravelerInfo.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uw1.r$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311307d;

        /* renamed from: e */
        public final /* synthetic */ UniversalProfileProfileBaseQuery.TravelerInformation f311308e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f311309f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(UniversalProfileProfileBaseQuery.TravelerInformation travelerInformation, InterfaceC74590v interfaceC74590v, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f311308e = travelerInformation;
            this.f311309f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f311308e, this.f311309f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f311307d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            UniversalProfileTravelerInformation.Analytic analytic = (UniversalProfileTravelerInformation.Analytic) CollectionsKt.firstOrNull(this.f311308e.getUniversalProfileTravelerInformation().m232214b());
            C88643b.m278528d(analytic != null ? analytic.getUniversalProfileImpressionAnalyticEvent() : null, this.f311309f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelerInfo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfoKt$TravelerInfoSignalSubscribers$1$1", m123675f = "TravelerInfo.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uw1.r$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311310d;

        /* renamed from: e */
        public /* synthetic */ Object f311311e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f311312f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f311313g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f311314h;

        /* compiled from: TravelerInfo.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfoKt$TravelerInfoSignalSubscribers$1$1$1$1", m123675f = "TravelerInfo.kt", m123676l = {391}, m123677m = "invokeSuspend")
        /* renamed from: uw1.r$j$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f311315d;

            /* renamed from: e */
            public final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> f311316e;

            /* renamed from: f */
            public final /* synthetic */ C88683o0 f311317f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, C88683o0 c88683o0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f311316e = function2;
                this.f311317f = c88683o0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f311316e, this.f311317f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f311315d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function2<String, Continuation<? super Unit>, Object> function2 = this.f311316e;
                    String toast = this.f311317f.getTopic().getToast();
                    this.f311315d = 1;
                    if (function2.invoke(toast, this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC77835d interfaceC77835d, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Function0<Unit> function0, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f311312f = interfaceC77835d;
            this.f311313g = function2;
            this.f311314h = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public static final Unit m240435w(InterfaceC84103o0 interfaceC84103o0, Function2 function2, C88683o0 c88683o0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(function2, c88683o0, null), 3, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public static final Unit m240436x(Function0 function0, C88680n0 c88680n0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f311312f, this.f311313g, this.f311314h, continuation);
            jVar.f311311e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f311310d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f311311e;
            InterfaceC77835d interfaceC77835d = this.f311312f;
            KClass kClassM123839c = Reflection.m123839c(C88683o0.class);
            AbstractC84089k2 abstractC84089k2Mo270681K0 = C84060e1.m264496c().mo270681K0();
            final Function2<String, Continuation<? super Unit>, Object> function2 = this.f311313g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, abstractC84089k2Mo270681K0, null, new Function1() { // from class: uw1.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C76733r.j.m240435w(interfaceC84103o0, function2, (C88683o0) obj2);
                }
            }, 8, null);
            InterfaceC77835d interfaceC77835d2 = this.f311312f;
            KClass kClassM123839c2 = Reflection.m123839c(C88680n0.class);
            AbstractC84089k2 abstractC84089k2Mo270681K02 = C84060e1.m264496c().mo270681K0();
            final Function0<Unit> function0 = this.f311314h;
            InterfaceC77835d.a.m244739a(interfaceC77835d2, kClassM123839c2, interfaceC84103o0, abstractC84089k2Mo270681K02, null, new Function1() { // from class: uw1.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C76733r.j.m240436x(function0, (C88680n0) obj2);
                }
            }, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m240385A(InterfaceC76718c interfaceC76718c) {
        interfaceC76718c.handle(InterfaceC76717b.a.f311226a);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m240386B(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241626a0(semantics, new C77017b(0, 0));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m240387C(InterfaceC76718c interfaceC76718c, InterfaceC74590v interfaceC74590v, UniversalProfileTravelerInformation universalProfileTravelerInformation, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        C88700u c88700u = new C88700u(new C76740y(interfaceC76718c), interfaceC74590v);
        UniversalProfileInformation universalProfileInformation = universalProfileTravelerInformation.getBasicInformation().getUniversalProfileInformation();
        UniversalProfileInformation universalProfileInformation2 = universalProfileTravelerInformation.getContactInformation().getUniversalProfileInformation();
        UniversalProfileTravelerInformation.MoreDetails moreDetails = universalProfileTravelerInformation.getMoreDetails();
        UniversalProfileMoreDetails universalProfileMoreDetails = moreDetails != null ? moreDetails.getUniversalProfileMoreDetails() : null;
        UniversalProfileTravelerInformation.AdditionalTravelers additionalTravelers = universalProfileTravelerInformation.getAdditionalTravelers();
        UniversalProfileAdditionalTravelers universalProfileAdditionalTravelers = additionalTravelers != null ? additionalTravelers.getUniversalProfileAdditionalTravelers() : null;
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(257168621, true, new c(universalProfileInformation, c88700u)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(2138312534, true, new d(universalProfileInformation2, c88700u)), 3, null);
        if (universalProfileMoreDetails != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1466814798, true, new e(universalProfileMoreDetails, interfaceC76718c, interfaceC74590v)), 3, null);
        }
        if (universalProfileAdditionalTravelers != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1047344165, true, new f(universalProfileAdditionalTravelers, interfaceC76718c, c88700u, interfaceC74590v)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m240388D(UniversalProfileTravelerInformation universalProfileTravelerInformation, InterfaceC76718c interfaceC76718c, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m240421w(universalProfileTravelerInformation, interfaceC76718c, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m240389E(InterfaceC0087n interfaceC0087n, UniversalProfileProfileBaseQuery universalProfileProfileBaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        interfaceC0087n.mo241L2(universalProfileProfileBaseQuery, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m240390F(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, InterfaceC76718c interfaceC76718c, InterfaceC74303b interfaceC74303b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m240419u(contextInput, universalProfileContextInput, universalProfileClientInfoInput, interfaceC76718c, interfaceC74303b, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final boolean m240391G(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: H */
    public static final void m240392H(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: I */
    public static final void m240393I(@NotNull final Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> showToast, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174279052);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(showToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174279052, i15, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfoSignalSubscribers (TravelerInfo.kt:380)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(371384314);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(showToast);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new j(interfaceC77835d, showToast, retry, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uw1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76733r.m240394J(showToast, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m240394J(Function2 function2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m240393I(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final UniversalProfileAnalyticEvent m240397M(@NotNull String expandedAnalyticsType, Map<String, UniversalProfileAdditionalTravelers.ExpandAnalyticEvent> map) {
        Intrinsics.checkNotNullParameter(expandedAnalyticsType, "expandedAnalyticsType");
        UniversalProfileAdditionalTravelers.ExpandAnalyticEvent expandAnalyticEvent = map != null ? map.get(expandedAnalyticsType) : null;
        if (expandAnalyticEvent != null) {
            return expandAnalyticEvent.getUniversalProfileAnalyticEvent();
        }
        return null;
    }

    /* renamed from: N */
    public static final void m240398N(List<UniversalProfileRedirectAction.Analytic> list, @NotNull InterfaceC74590v tracking) {
        UniversalProfileRedirectAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UniversalProfileAnalyticEvent universalProfileAnalyticEvent = (list == null || (analytic = (UniversalProfileRedirectAction.Analytic) CollectionsKt.firstOrNull(list)) == null) ? null : analytic.getUniversalProfileAnalyticEvent();
        if (universalProfileAnalyticEvent != null) {
            C88643b.m278525a(universalProfileAnalyticEvent, tracking);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0162  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m240413o(tm.UniversalProfileAdditionalTravelers r17, final uw1.InterfaceC76718c r18, final kotlin.C88700u r19, androidx.compose.p019ui.Modifier r20, final tz2.InterfaceC74590v r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uw1.C76733r.m240413o(tm.d1, uw1.c, zv1.u, androidx.compose.ui.Modifier, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m240414p(InterfaceC76718c interfaceC76718c, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC76718c.handle(new InterfaceC76717b.Redirect(it));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m240415q(UniversalProfileAdditionalTravelers universalProfileAdditionalTravelers, InterfaceC76718c interfaceC76718c, C88700u c88700u, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m240413o(universalProfileAdditionalTravelers, interfaceC76718c, c88700u, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8 A[LOOP:0: B:60:0x00c2->B:62:0x00c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fc  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m240416r(final tm.UniversalProfileMoreDetails r20, final uw1.InterfaceC76718c r21, androidx.compose.p019ui.Modifier r22, final tz2.InterfaceC74590v r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uw1.C76733r.m240416r(tm.ga, uw1.c, androidx.compose.ui.Modifier, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m240417s(UniversalProfileMoreDetailsMessagingCard universalProfileMoreDetailsMessagingCard, InterfaceC76718c interfaceC76718c, InterfaceC74590v interfaceC74590v) {
        UniversalProfileRedirectAction universalProfileRedirectAction;
        String link;
        UniversalProfileMoreDetailsMessagingCard.Action action = universalProfileMoreDetailsMessagingCard.getAction();
        if (action != null && (universalProfileRedirectAction = action.getUniversalProfileRedirectAction()) != null && (link = universalProfileRedirectAction.getLink()) != null) {
            interfaceC76718c.handle(new InterfaceC76717b.Redirect(link));
            m240398N(universalProfileMoreDetailsMessagingCard.getAction().getUniversalProfileRedirectAction().m231911a(), interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m240418t(UniversalProfileMoreDetails universalProfileMoreDetails, InterfaceC76718c interfaceC76718c, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m240416r(universalProfileMoreDetails, interfaceC76718c, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m240419u(@org.jetbrains.annotations.NotNull final md0.ContextInput r40, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r41, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r42, @org.jetbrains.annotations.NotNull final uw1.InterfaceC76718c r43, @org.jetbrains.annotations.NotNull final tw1.InterfaceC74303b r44, wz2.EnumC81214a r45, uz2.EnumC76865f r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uw1.C76733r.m240419u(md0.u40, md0.qu4, md0.nt4, uw1.c, tw1.b, wz2.a, uz2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final void m240420v(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<UniversalProfileProfileBaseQuery.Data>> state, @NotNull final InterfaceC76718c actionHandler, @NotNull final InterfaceC74303b signInActionHandler, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(signInActionHandler, "signInActionHandler");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(555177907);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(signInActionHandler) : interfaceC3048aMo12172C.mo12203Q(signInActionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(555177907, i15, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo (TravelerInfo.kt:150)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC76863d<UniversalProfileProfileBaseQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(577065134);
                UniversalProfileProfileBaseQuery.TravelerInformation travelerInformation = ((UniversalProfileProfileBaseQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformation();
                if (travelerInformation.getUniversalProfileTravelerInformation() != null) {
                    interfaceC3048aMo12172C.mo12271u(577225032);
                    UniversalProfileTravelerInformation universalProfileTravelerInformation = travelerInformation.getUniversalProfileTravelerInformation();
                    interfaceC3048aMo12172C.mo12271u(-258471755);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(travelerInformation) | interfaceC3048aMo12172C.mo12203Q(tracking);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new i(travelerInformation, tracking, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(universalProfileTravelerInformation, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
                    m240421w(travelerInformation.getUniversalProfileTravelerInformation(), actionHandler, tracking, interfaceC3048aMo12172C, i15 & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (travelerInformation.getUniversalProfileSignInComponent() != null) {
                    interfaceC3048aMo12172C.mo12271u(577951827);
                    C74307f.m234076f(travelerInformation.getUniversalProfileSignInComponent(), new C88700u(new C74309h(signInActionHandler), tracking), signInActionHandler, C2654u.m10476a(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, i15 & 896);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(578478982);
                    C88693r1.m278635g("User Account Profile", tracking, retry, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(578736406);
                C88673l.m278597b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-258480814);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(578820478);
                interfaceC3048aMo12172C.mo12271u(-258422762);
                if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                    interfaceC3048aMo12172C.mo12271u(-258420372);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    if (m240391G(interfaceC53449i1)) {
                        interfaceC3048aMo12172C.mo12271u(-258410943);
                        boolean z14 = (i15 & 7168) == 2048;
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: uw1.k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C76733r.m240422x(retry, interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        Function0 function0 = (Function0) objMo12199O3;
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(-258414851);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: uw1.l
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C76733r.m240423y(interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90465s0.m278640b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48);
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                C88693r1.m278635g("User Account Profile", tracking, retry, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 6);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uw1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76733r.m240424z(state, actionHandler, signInActionHandler, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final void m240421w(@NotNull final UniversalProfileTravelerInformation fragment, @NotNull final InterfaceC76718c actionHandler, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        UniversalProfileHeading universalProfileHeading;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(530715959);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(fragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(530715959, i16, -1, "com.eg.shareduicomponents.customerprofile.travelerinfo.TravelerInfo (TravelerInfo.kt:224)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(companion, c18516a.m47704kp(interfaceC3048aMo12172C, i17), null, 2, null), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            UniversalProfileTravelerInformation.Heading heading = fragment.getHeading();
            String title = (heading == null || (universalProfileHeading = heading.getUniversalProfileHeading()) == null) ? null : universalProfileHeading.getTitle();
            if (title == null) {
                title = "";
            }
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String strM223057b = C71330i.m223057b(C9139R.string.back_button, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "headingToolbar");
            interfaceC3048aMo12172C.mo12271u(-441883369);
            int i18 = i16 & 112;
            boolean z14 = i18 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(actionHandler));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uw1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76733r.m240385A(actionHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88668j0.m278594b(enumC54971t, strM223057b, (Function0) objMo12199O, title, modifierM15206a, interfaceC3048aMo12172C, 24582, 0);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(c18518c.m48144E5(interfaceC3048aMo12172C, i19));
            Modifier modifierM6778d = C1882e.m6778d(companion, c18516a.m46865F0(interfaceC3048aMo12172C, i17), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-441872265);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: uw1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76733r.m240386B((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z15 = false;
            Modifier modifierM15206a2 = C3519q2.m15206a(C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O2, 1, null), "LazyColumn");
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48493w5(interfaceC3048aMo12172C, i19));
            interfaceC3048aMo12172C.mo12271u(-441863980);
            if (i18 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(actionHandler))) {
                z15 = true;
            }
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | z15 | interfaceC3048aMo12172C.mo12203Q(fragment);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function1() { // from class: uw1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76733r.m240387C(actionHandler, tracking, fragment, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2080b.m7739a(modifierM15206a2, null, interfaceC2006f1M7338a, false, fVarM7434o, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 234);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uw1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76733r.m240388D(fragment, actionHandler, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m240422x(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m240392H(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m240423y(InterfaceC53449i1 interfaceC53449i1) {
        m240392H(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m240424z(InterfaceC53426d3 interfaceC53426d3, InterfaceC76718c interfaceC76718c, InterfaceC74303b interfaceC74303b, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m240420v(interfaceC53426d3, interfaceC76718c, interfaceC74303b, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

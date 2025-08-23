package dt2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import db3.EGDSColorTheme;
import i50.TripsUICollapsableMessagingBannerCard;
import i50.TripsUIMessagingCard;
import iz2.InterfaceC35841c;
import java.util.UUID;
import k40.SharedUIAndroid_TripsMultiItemPurchaseQuery;
import ke.EgdsThemeProvider;
import ke.EgdsThemeProviderConfig;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m40.TripsUIAttachSavingsBanner;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p662v4.C77246a;
import rz2.C66892f0;
import s72.C68039o;
import tv2.AbstractC74249l0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripsCollapsingAttachSavingsBannerView.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aO\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b \u0010!\u001a\u0017\u0010$\u001a\u0004\u0018\u00010#*\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b$\u0010%¨\u0006'²\u0006\f\u0010&\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "La03/n;", "Lk40/a$b;", "viewModel", "Lk40/a;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "i", "(Landroidx/compose/ui/Modifier;La03/n;Lk40/a;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "state", "Liz2/c;", "forceRefresh", "e", "(Ln0/d3;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "", "tripId", "Lvz2/e;", "batching", "viewModelKey", "k", "(Lmd0/u40;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "n", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "m", "(Lmd0/u40;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lk40/a;", "Lm40/a;", "Ldt2/f;", "o", "(Lm40/a;Landroidx/compose/runtime/a;I)Ldt2/f;", "currentOnRefresh", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dt2.o */
/* loaded from: classes2.dex */
public final class C23138o {

    /* compiled from: TripsCollapsingAttachSavingsBannerView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"dt2/o$a", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dt2.o$a */
    public static final class a implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> f80646a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripsMultiItemPurchaseQuery f80647b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f80648c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f80649d;

        public a(InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087n, SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f80646a = interfaceC0087n;
            this.f80647b = sharedUIAndroid_TripsMultiItemPurchaseQuery;
            this.f80648c = enumC81214a;
            this.f80649d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f80646a.mo241L2(this.f80647b, this.f80648c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f80646a.mo241L2(this.f80647b, this.f80648c, this.f80649d, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67792e(@org.jetbrains.annotations.NotNull kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<k40.SharedUIAndroid_TripsMultiItemPurchaseQuery.Data>> r10, final iz2.InterfaceC35841c r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dt2.C23138o.m67792e(n0.d3, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final InterfaceC35841c m67793f(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final Unit m67794g(InterfaceC53426d3 interfaceC53426d3, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m67793f(interfaceC53426d3).invoke(EnumC76865f.f311913e);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m67795h(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67792e(interfaceC53426d3, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m67796i(Modifier modifier, @NotNull final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> viewModel, @NotNull final SharedUIAndroid_TripsMultiItemPurchaseQuery query, @NotNull final EnumC81214a cacheStrategy, @NotNull final EnumC76865f fetchStrategy, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(928176511);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(query) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(cacheStrategy) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(fetchStrategy) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(928176511, i16, -1, "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBannerView (TripsCollapsingAttachSavingsBannerView.kt:38)");
            }
            a aVar = new a(viewModel, query, cacheStrategy, fetchStrategy);
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            m67792e(interfaceC53426d3M242495c, aVar, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23138o.m67797j(modifier3, viewModel, query, cacheStrategy, fetchStrategy, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m67797j(Modifier modifier, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67796i(modifier, interfaceC0087n, sharedUIAndroid_TripsMultiItemPurchaseQuery, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: k */
    public static final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> m67798k(ContextInput contextInput, @NotNull String tripId, final EnumC81214a enumC81214a, final EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        interfaceC3048a.mo12271u(-858830218);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 4) != 0) {
            enumC81214a = EnumC81214a.f335354d;
        }
        if ((i15 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i15 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        if ((i15 & 32) != 0) {
            str = UUID.randomUUID().toString();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-858830218, i14, -1, "com.eg.shareduicomponents.trips.attach.fetchTripsCollapsingAttachSavingsBanner (TripsCollapsingAttachSavingsBannerView.kt:90)");
        }
        final SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQueryM67800m = m67800m(contextInput, tripId, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087nM67801n = m67801n(str, abstractC78634e, interfaceC3048a, ((i14 >> 15) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 9) & 112), 0);
        interfaceC3048a.mo12271u(-459198043);
        boolean z14 = true;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM67801n) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripsMultiItemPurchaseQueryM67800m) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(enumC81214a)) || (i14 & 384) == 256);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(enumC76865f)) && (i14 & 3072) != 2048) {
            z14 = false;
        }
        boolean z15 = zMo12203Q | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: dt2.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C23138o.m67799l(interfaceC0087nM67801n, sharedUIAndroid_TripsMultiItemPurchaseQueryM67800m, enumC81214a, enumC76865f);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167429i((Function0) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM67801n;
    }

    /* renamed from: l */
    public static final Unit m67799l(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        interfaceC0087n.mo241L2(sharedUIAndroid_TripsMultiItemPurchaseQuery, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: m */
    public static final SharedUIAndroid_TripsMultiItemPurchaseQuery m67800m(ContextInput contextInput, @NotNull String tripId, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        interfaceC3048a.mo12271u(2012513404);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2012513404, i14, -1, "com.eg.shareduicomponents.trips.attach.getTripsCollapsingAttachSavingsBannerQuery (TripsCollapsingAttachSavingsBannerView.kt:117)");
        }
        interfaceC3048a.mo12271u(-1265357799);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(tripId)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new SharedUIAndroid_TripsMultiItemPurchaseQuery(contextInput, tripId);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQuery = (SharedUIAndroid_TripsMultiItemPurchaseQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripsMultiItemPurchaseQuery;
    }

    @NotNull
    /* renamed from: n */
    public static final InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> m67801n(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(-429263696);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-429263696, i14, -1, "com.eg.shareduicomponents.trips.attach.getTripsCollapsingAttachSavingsBannerSharedUIModel (TripsCollapsingAttachSavingsBannerView.kt:109)");
        }
        InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    /* renamed from: o */
    public static final TripsCollapsingAttachSavingsBannerData m67802o(TripsUIAttachSavingsBanner tripsUIAttachSavingsBanner, InterfaceC3048a interfaceC3048a, int i14) {
        TripsUIAttachSavingsBanner.Content content;
        TripsUICollapsableMessagingBannerCard tripsUICollapsableMessagingBannerCard;
        EGDSColorTheme eGDSColorThemeM213528h;
        EgdsThemeProvider egdsThemeProvider;
        EgdsThemeProvider.LightMode lightMode;
        EgdsThemeProviderConfig egdsThemeProviderConfig;
        TripsUIMessagingCard.Icon icon;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        Mark mark;
        String token;
        String token2;
        Icon icon2;
        Icon icon3;
        Mark mark2;
        EgdsThemeProvider egdsThemeProvider2;
        EgdsThemeProvider.DarkMode darkMode;
        EgdsThemeProviderConfig egdsThemeProviderConfig2;
        interfaceC3048a.mo12271u(1246443797);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1246443797, i14, -1, "com.eg.shareduicomponents.trips.attach.toTripsCollapsingAttachSavingsBannerData (TripsCollapsingAttachSavingsBannerView.kt:124)");
        }
        TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData = null;
        description = null;
        String description = null;
        tripsCollapsingAttachSavingsBannerData = null;
        tripsCollapsingAttachSavingsBannerData = null;
        tripsCollapsingAttachSavingsBannerData = null;
        tripsCollapsingAttachSavingsBannerData = null;
        tripsCollapsingAttachSavingsBannerData = null;
        if (tripsUIAttachSavingsBanner == null || (content = tripsUIAttachSavingsBanner.getContent()) == null || (tripsUICollapsableMessagingBannerCard = content.getTripsUICollapsableMessagingBannerCard()) == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1932157225);
            TripsUICollapsableMessagingBannerCard.ThemeProvider themeProvider = tripsUICollapsableMessagingBannerCard.getThemeProvider();
            eGDSColorThemeM213528h = C68039o.m213528h((themeProvider == null || (egdsThemeProvider2 = themeProvider.getEgdsThemeProvider()) == null || (darkMode = egdsThemeProvider2.getDarkMode()) == null || (egdsThemeProviderConfig2 = darkMode.getEgdsThemeProviderConfig()) == null) ? null : egdsThemeProviderConfig2.getThemeProviderColor(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1932324904);
            TripsUICollapsableMessagingBannerCard.ThemeProvider themeProvider2 = tripsUICollapsableMessagingBannerCard.getThemeProvider();
            eGDSColorThemeM213528h = C68039o.m213528h((themeProvider2 == null || (egdsThemeProvider = themeProvider2.getEgdsThemeProvider()) == null || (lightMode = egdsThemeProvider.getLightMode()) == null || (egdsThemeProviderConfig = lightMode.getEgdsThemeProviderConfig()) == null) ? null : egdsThemeProviderConfig.getThemeProviderColor(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        EGDSColorTheme eGDSColorTheme = eGDSColorThemeM213528h;
        if (eGDSColorTheme != null && (icon = tripsUICollapsableMessagingBannerCard.getTripsUIMessagingCard().getIcon()) != null && (uIGraphicFragment = icon.getUIGraphicFragment()) != null && (onMark = uIGraphicFragment.getOnMark()) != null && (mark = onMark.getMark()) != null && (token = mark.getToken()) != null) {
            String primary = tripsUICollapsableMessagingBannerCard.getTripsUIMessagingCard().getPrimary();
            UIGraphicFragment.OnMark onMark2 = tripsUICollapsableMessagingBannerCard.getTripsUIMessagingCard().getIcon().getUIGraphicFragment().getOnMark();
            String strValueOf = String.valueOf((onMark2 == null || (mark2 = onMark2.getMark()) == null) ? null : mark2.getDescription());
            TripsUICollapsableMessagingBannerCard.TrailingIcon trailingIcon = tripsUICollapsableMessagingBannerCard.getTrailingIcon();
            if (trailingIcon == null || (icon3 = trailingIcon.getIcon()) == null || (token2 = icon3.getToken()) == null) {
                token2 = "icon__chevron_right";
            }
            String str = token2;
            TripsUICollapsableMessagingBannerCard.TrailingIcon trailingIcon2 = tripsUICollapsableMessagingBannerCard.getTrailingIcon();
            if (trailingIcon2 != null && (icon2 = trailingIcon2.getIcon()) != null) {
                description = icon2.getDescription();
            }
            tripsCollapsingAttachSavingsBannerData = new TripsCollapsingAttachSavingsBannerData(primary, eGDSColorTheme, token, strValueOf, str, String.valueOf(description), 10, tripsUICollapsableMessagingBannerCard.getLink().getUiLinkAction(), new CollapsingAttachSavingsBannerImpressionAnalytics(tripsUIAttachSavingsBanner.getImpressionAnalytics().getClientSideImpressionEventAnalytics().getReferrerId(), String.valueOf(tripsUIAttachSavingsBanner.getImpressionAnalytics().getClientSideImpressionEventAnalytics().getLinkName()), tripsUIAttachSavingsBanner.getImpressionAnalytics().getClientSideImpressionEventAnalytics().getEvent()));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return tripsCollapsingAttachSavingsBannerData;
    }
}

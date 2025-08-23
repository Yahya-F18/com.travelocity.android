package vm2;

import android.content.Context;
import android.content.res.Resources;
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
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import cr1.InterfaceC20535a;
import hz2.C33416e;
import io.ably.lib.transport.Defaults;
import j31.Event;
import j31.Experience;
import j31.Identifiers;
import j31.MapChooseRoomSelected;
import java.util.Iterator;
import java.util.List;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nn0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingActionTrigger;
import p214em.ShoppingButton;
import pk.ProductLocationMapAction;
import pk.ProductLocationMapContent;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wm2.C80061b;
import xb3.AbstractC82441k;
import yq1.DynamicMapEventMetadata;
import zl2.C87986d;

/* compiled from: ProductLocationMapContent.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001d\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\n*\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!\u001a\u0015\u0010\"\u001a\u00020\n*\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\"\u0010#¨\u0006&²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\t\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lpk/l0;", "mapContent", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "mapConfiguration", "", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lpk/l0;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/runtime/a;II)V", "egMapConfiguration", "", "selectedFeatureId", "Lkotlin/Function0;", "clearSelectedFeatureId", "k", "(Landroidx/compose/ui/Modifier;Lpk/l0;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Lpk/l0$a;", "actions", "t", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lpk/i0;", "action", "q", "(Landroidx/compose/ui/Modifier;Lpk/i0;Landroidx/compose/runtime/a;I)V", "Lem/l0;", "shoppingButton", "Ltz2/v;", "tracking", "G", "(Lem/l0;Ltz2/v;)V", "Lke/n0;", "F", "(Lke/n0;)Ljava/lang/String;", "E", "(Lem/l0;)Ljava/lang/String;", "", "isDynamicMapCardVisible", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vm2.o */
/* loaded from: classes2.dex */
public final class C78061o {

    /* compiled from: ProductLocationMapContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vm2.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f319795d;

        /* renamed from: e */
        public final /* synthetic */ ProductLocationMapContent f319796e;

        /* renamed from: f */
        public final /* synthetic */ DynamicMapEventMetadata f319797f;

        /* renamed from: g */
        public final /* synthetic */ boolean f319798g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f319799h;

        public a(String str, ProductLocationMapContent productLocationMapContent, DynamicMapEventMetadata dynamicMapEventMetadata, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f319795d = str;
            this.f319796e = productLocationMapContent;
            this.f319797f = dynamicMapEventMetadata;
            this.f319798g = z14;
            this.f319799h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m245274a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2114677478, i14, -1, "com.eg.shareduicomponents.product.location.map.ProductLocationMap.<anonymous>.<anonymous>.<anonymous> (ProductLocationMapContent.kt:134)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            String str = this.f319795d;
            ProductLocationMapContent productLocationMapContent = this.f319796e;
            DynamicMapEventMetadata dynamicMapEventMetadata = this.f319797f;
            boolean z14 = this.f319798g;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f319799h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(567955255);
            if (str != null) {
                Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C78050d.m245236f(C1998d1.m7352o(modifierM7561E, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 2, null), productLocationMapContent.m188714c(), str, dynamicMapEventMetadata, productLocationMapContent.getEgdsBasicMap().getEgdsBasicMap().m120770i(), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            List<ProductLocationMapContent.Action> listM188712a = productLocationMapContent.m188712a();
            interfaceC3048a.mo12271u(567984678);
            if (listM188712a != null) {
                interfaceC3048a.mo12271u(567985706);
                if (!z14 && !C78061o.m245260m(interfaceC53449i1)) {
                    C78061o.m245267t(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 7, null), productLocationMapContent.m188712a(), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245274a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final EGMapConfiguration m245241A(InterfaceC53449i1<EGMapConfiguration> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: B */
    public static final Unit m245242B(InterfaceC53449i1 interfaceC53449i1) {
        m245271x(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m245243C(Modifier modifier, ProductLocationMapContent productLocationMapContent, EGMapConfiguration eGMapConfiguration, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245269v(modifier, productLocationMapContent, eGMapConfiguration, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: E */
    public static final String m245245E(ShoppingButton shoppingButton) {
        List<ShoppingButton.Action> listM74597b;
        ShoppingButton.Action action;
        ShoppingActionTrigger shoppingActionTrigger;
        String actionId = (shoppingButton == null || (listM74597b = shoppingButton.m74597b()) == null || (action = (ShoppingButton.Action) CollectionsKt.firstOrNull(listM74597b)) == null || (shoppingActionTrigger = action.getShoppingActionTrigger()) == null) ? null : shoppingActionTrigger.getActionId();
        return actionId == null ? "" : actionId;
    }

    /* renamed from: F */
    public static final String m245246F(@NotNull EgdsBasicMap egdsBasicMap) {
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        EgdsMapFeature egdsMapFeature2;
        Intrinsics.checkNotNullParameter(egdsBasicMap, "<this>");
        Iterator<T> it = egdsBasicMap.m120770i().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
            if (((onEGDSMapFeature2 == null || (egdsMapFeature2 = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature2.getType()) == nn0.f196486h) {
                break;
            }
        }
        EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next;
        if (marker == null || (onEGDSMapFeature = marker.getOnEGDSMapFeature()) == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null) {
            return null;
        }
        return egdsMapFeature.getId();
    }

    /* renamed from: G */
    public static final void m245247G(ShoppingButton shoppingButton, @NotNull InterfaceC74590v tracking) {
        List<ShoppingButton.Action> listM74597b;
        ShoppingButton.Action action;
        ShoppingActionTrigger shoppingActionTrigger;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        String analyticsPayload = null;
        MapChooseRoomSelected mapChooseRoomSelectedM108027a = MapChooseRoomSelected.INSTANCE.m108028a(new Event(null, null, null, null, 15, null), new Identifiers(null), new Experience("Product Details")).m108027a();
        if (shoppingButton != null && (listM74597b = shoppingButton.m74597b()) != null && (action = (ShoppingButton.Action) CollectionsKt.firstOrNull(listM74597b)) != null && (shoppingActionTrigger = action.getShoppingActionTrigger()) != null) {
            analyticsPayload = shoppingActionTrigger.getAnalyticsPayload();
        }
        tracking.track(mapChooseRoomSelectedM108027a, analyticsPayload);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0252  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245258k(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final pk.ProductLocationMapContent r26, @org.jetbrains.annotations.NotNull final com.expedia.android.maps.api.configuration.EGMapConfiguration r27, final java.lang.String r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vm2.C78061o.m245258k(androidx.compose.ui.Modifier, pk.l0, com.expedia.android.maps.api.configuration.EGMapConfiguration, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m245259l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m245260m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m245261n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m245262o(Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC20535a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(event, InterfaceC20535a.a.f70595a)) {
            m245261n(interfaceC53449i1, false);
        } else {
            if (!(event instanceof InterfaceC20535a.MapCardVisible)) {
                throw new NoWhenBranchMatchedException();
            }
            m245261n(interfaceC53449i1, true);
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m245263p(Modifier modifier, ProductLocationMapContent productLocationMapContent, EGMapConfiguration eGMapConfiguration, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245258k(modifier, productLocationMapContent, eGMapConfiguration, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m245264q(@NotNull final Modifier modifier, @NotNull final ProductLocationMapAction action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1115437460);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1115437460, i15, -1, "com.eg.shareduicomponents.product.location.map.ProductLocationMapAction (ProductLocationMapContent.kt:193)");
            }
            ProductLocationMapAction.OnShoppingButton onShoppingButton = action.getOnShoppingButton();
            final ShoppingButton shoppingButton = onShoppingButton != null ? onShoppingButton.getShoppingButton() : null;
            final String strM245245E = m245245E(shoppingButton);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "ProductLocationMapAction");
            String primary = null;
            AbstractC82441k.b bVar = AbstractC82441k.b.f340271b;
            if (shoppingButton != null) {
                primary = shoppingButton.getPrimary();
            }
            if (primary == null) {
                primary = "";
            }
            interfaceC3048aMo12172C.mo12271u(-1673393574);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM245245E) | interfaceC3048aMo12172C.mo12203Q(shoppingButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vm2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78061o.m245265r(strM245245E, shoppingButton, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(bVar, (Function0) objMo12199O, modifierM15206a, null, primary, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vm2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78061o.m245266s(modifier, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m245265r(String str, ShoppingButton shoppingButton, InterfaceC74590v interfaceC74590v) {
        if (Intrinsics.m123810e(str, "choose-a-room-action-id")) {
            m245247G(shoppingButton, interfaceC74590v);
        }
        C33416e.f126056a.m99023f().publish(new C87986d(str));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m245266s(Modifier modifier, ProductLocationMapAction productLocationMapAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245264q(modifier, productLocationMapAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m245267t(@NotNull final Modifier modifier, @NotNull final List<ProductLocationMapContent.Action> actions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actions, "actions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1462824031);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actions) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1462824031, i15, -1, "com.eg.shareduicomponents.product.location.map.ProductLocationMapActions (ProductLocationMapContent.kt:175)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            interfaceC3048aMo12172C.mo12271u(430546747);
            Iterator<T> it = actions.iterator();
            while (it.hasNext()) {
                m245264q(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), ((ProductLocationMapContent.Action) it.next()).getProductLocationMapAction(), interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vm2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78061o.m245268u(modifier, actions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m245268u(Modifier modifier, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m245267t(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m245269v(Modifier modifier, @NotNull final ProductLocationMapContent mapContent, @NotNull final EGMapConfiguration mapConfiguration, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC53449i1 interfaceC53449i1;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(mapContent, "mapContent");
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-130732316);
        int i18 = i15 & 1;
        if (i18 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(mapContent) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(mapConfiguration) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-130732316, i16, -1, "com.eg.shareduicomponents.product.location.map.ProductLocationMapContent (ProductLocationMapContent.kt:48)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-949275538);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(mapContent);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-949272249);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(mapContent) | ((i16 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Resources resources = context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                interfaceC53449i1 = interfaceC53449i12;
                i17 = i16;
                objMo12199O2 = C53513x2.m167685f(mapConfiguration.copy(((-269189137) & 1) != 0 ? mapConfiguration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? mapConfiguration._mapProvider : null, ((-269189137) & 4) != 0 ? mapConfiguration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? mapConfiguration.centerCamera : false, ((-269189137) & 16) != 0 ? mapConfiguration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? mapConfiguration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? mapConfiguration.cameraPadding : 0, ((-269189137) & 128) != 0 ? mapConfiguration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? mapConfiguration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? mapConfiguration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? mapConfiguration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? mapConfiguration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? mapConfiguration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? mapConfiguration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? mapConfiguration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? mapConfiguration.markerFactory : new C80061b(mapContent, resources), ((-269189137) & 65536) != 0 ? mapConfiguration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? mapConfiguration.popupFactory : null, ((-269189137) & 262144) != 0 ? mapConfiguration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? mapConfiguration.mapFeatureClickedListener : new EGMapFeatureClickedListener() { // from class: vm2.e
                    @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
                    public final void onMapFeatureClick(MapFeature mapFeature) {
                        C78061o.m245272y(interfaceC53449i12, mapFeature);
                    }
                }, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? mapConfiguration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? mapConfiguration.mapClickListener : new EGMapClickedListener() { // from class: vm2.f
                    @Override // com.expedia.android.maps.api.EGMapClickedListener
                    public final void onMapClick(EGLatLng eGLatLng) {
                        C78061o.m245273z(interfaceC53449i12, eGLatLng);
                    }
                }, ((-269189137) & 4194304) != 0 ? mapConfiguration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? mapConfiguration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? mapConfiguration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? mapConfiguration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? mapConfiguration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? mapConfiguration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? mapConfiguration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? mapConfiguration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? mapConfiguration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? mapConfiguration.centerChangeListener : null, (407 & 1) != 0 ? mapConfiguration.mapLifecycleEventListener : null, (407 & 2) != 0 ? mapConfiguration.externalActionProvider : null, (407 & 4) != 0 ? mapConfiguration.mapLogger : null, (407 & 8) != 0 ? mapConfiguration._placeFeatureConfiguration : null, (407 & 16) != 0 ? mapConfiguration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? mapConfiguration._gesturesConfiguration : null, (407 & 64) != 0 ? mapConfiguration._styleConfiguration : null, (407 & 128) != 0 ? mapConfiguration._routesConfiguration : null, (407 & 256) != 0 ? mapConfiguration._tileServerConfiguration : null), null, 2, null);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12187I(objMo12199O2);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC53449i1 = interfaceC53449i12;
                i17 = i16;
            }
            interfaceC3048a2.mo12262r();
            EGMapConfiguration eGMapConfigurationM245241A = m245241A((InterfaceC53449i1) objMo12199O2);
            String strM245270w = m245270w(interfaceC53449i1);
            interfaceC3048a2.mo12271u(-949250927);
            final InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i1;
            boolean zMo12268t3 = interfaceC3048a2.mo12268t(interfaceC53449i13);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: vm2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78061o.m245242B(interfaceC53449i13);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifier5 = modifier4;
            m245258k(modifier5, mapContent, eGMapConfigurationM245241A, strM245270w, (Function0) objMo12199O3, interfaceC3048a2, i17 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vm2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78061o.m245243C(modifier3, mapContent, mapConfiguration, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final String m245270w(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x */
    public static final void m245271x(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: y */
    public static final void m245272y(InterfaceC53449i1 interfaceC53449i1, MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        m245271x(interfaceC53449i1, mapFeature.getId());
    }

    /* renamed from: z */
    public static final void m245273z(InterfaceC53449i1 interfaceC53449i1, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m245271x(interfaceC53449i1, null);
    }
}

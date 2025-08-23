package ql2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.lp0;
import md0.np0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p825zx.ShoppingOverlay;
import p825zx.ShoppingOverlayContainer;
import ql2.AbstractC62635p;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xl2.C83221g;
import xl2.ProductBottomSheetAttributes;
import za3.C87005e;
import za3.C87006f;

/* compiled from: OverlayContentProvider.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\u001d\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJr\u0010(\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u00032#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070!2\b\u0010&\u001a\u0004\u0018\u00010\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u000b2\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u001bH\u0017¢\u0006\u0004\b(\u0010)Jj\u0010*\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00028\u00002\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u001b2#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070!H\u0007¢\u0006\u0004\b*\u0010+Jj\u0010,\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00028\u00002\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u001b2#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070!H\u0007¢\u0006\u0004\b,\u0010+Jj\u0010-\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00028\u00002\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u001b2#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070!H\u0007¢\u0006\u0004\b-\u0010+Jt\u0010.\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00028\u00002\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u001b2#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070!H\u0007¢\u0006\u0004\b.\u0010/R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00101¨\u00063"}, m122960d2 = {"Lql2/p;", "ContentType", "Lql2/b;", "Lzx/d0;", "<init>", "()V", "data", "", "L", "(Lzx/d0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "I", "(Lzx/d0;)Ljava/lang/String;", "Lzx/c0$b;", "J", "(Lzx/d0;)Lzx/c0$b;", "egdsSheet", "", "isTablet", "Lmd0/lp0;", "K", "(Lzx/c0$b;Z)Lmd0/lp0;", "Ltz2/v;", "tracking", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lkotlin/Function2;", "content", "B", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "contentData", "overlayContainer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sheet", "onCloseClick", "toolbarTitle", "toolbarSubtitle", "E", "(Ljava/lang/Object;Lzx/d0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "u", "(Ljava/lang/String;Lzx/c0$b;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "F", "r", "x", "(Ljava/lang/String;Ljava/lang/String;Lzx/c0$b;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Law3/e0;", "Law3/e0;", "_overlay", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ql2.p */
/* loaded from: classes2.dex */
public abstract class AbstractC62635p<ContentType> implements InterfaceC62621b<ContentType, ShoppingOverlayContainer> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ShoppingOverlayContainer> _overlay = C5629u0.m25784a(null);

    /* compiled from: OverlayContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ql2.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<ContentType, lp0, InterfaceC3048a, Integer, Unit> f249430d;

        /* renamed from: e */
        public final /* synthetic */ ContentType f249431e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> function4, ContentType contenttype) {
            this.f249430d = function4;
            this.f249431e = contenttype;
        }

        /* renamed from: a */
        public final void m194935a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-414065591, i14, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.BottomScreenSheet.<anonymous> (OverlayContentProvider.kt:239)");
            }
            this.f249430d.invoke(this.f249431e, lp0.f195140g, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194935a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OverlayContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ql2.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<ContentType, lp0, InterfaceC3048a, Integer, Unit> f249432d;

        /* renamed from: e */
        public final /* synthetic */ ContentType f249433e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> function4, ContentType contenttype) {
            this.f249432d = function4;
            this.f249433e = contenttype;
        }

        /* renamed from: a */
        public final void m194936a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(691864218, i14, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.CenterScreenSheet.<anonymous> (OverlayContentProvider.kt:182)");
            }
            this.f249432d.invoke(this.f249433e, lp0.f195141h, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194936a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OverlayContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ql2.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<ContentType, lp0, InterfaceC3048a, Integer, Unit> f249434d;

        /* renamed from: e */
        public final /* synthetic */ ContentType f249435e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> function4, ContentType contenttype) {
            this.f249434d = function4;
            this.f249435e = contenttype;
        }

        /* renamed from: a */
        public final void m194937a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-300899472, i14, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.FullScreenSheet.<anonymous> (OverlayContentProvider.kt:267)");
            }
            this.f249434d.invoke(this.f249435e, lp0.f195142i, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194937a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OverlayContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ql2.p$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<ContentType, lp0, InterfaceC3048a, Integer, Unit> f249436d;

        /* renamed from: e */
        public final /* synthetic */ ContentType f249437e;

        /* renamed from: f */
        public final /* synthetic */ String f249438f;

        /* renamed from: g */
        public final /* synthetic */ Function1<ShoppingOverlay.OnEGDSSheet, Unit> f249439g;

        /* renamed from: h */
        public final /* synthetic */ ShoppingOverlay.OnEGDSSheet f249440h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> function4, ContentType contenttype, String str, Function1<? super ShoppingOverlay.OnEGDSSheet, Unit> function1, ShoppingOverlay.OnEGDSSheet onEGDSSheet) {
            this.f249436d = function4;
            this.f249437e = contenttype;
            this.f249438f = str;
            this.f249439g = function1;
            this.f249440h = onEGDSSheet;
        }

        /* renamed from: h */
        public static final Unit m194939h(Function1 function1, ShoppingOverlay.OnEGDSSheet onEGDSSheet) {
            function1.invoke(onEGDSSheet);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m194940g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1413253392, i14, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.PopoverScreenSheet.<anonymous> (OverlayContentProvider.kt:200)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            Function4<ContentType, lp0, InterfaceC3048a, Integer, Unit> function4 = this.f249436d;
            ContentType contenttype = this.f249437e;
            String str = this.f249438f;
            final Function1<ShoppingOverlay.OnEGDSSheet, Unit> function1 = this.f249439g;
            final ShoppingOverlay.OnEGDSSheet onEGDSSheet = this.f249440h;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
            function4.invoke(contenttype, lp0.f195143j, interfaceC3048a, 48);
            interfaceC3048a.mo12271u(-477779045);
            if (str != null) {
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                interfaceC3048a.mo12271u(1664405829);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(onEGDSSheet);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ql2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AbstractC62635p.d.m194939h(function1, onEGDSSheet);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O, modifierM7573h, null, str, null, false, false, false, null, interfaceC3048a, 390, 1000);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194940g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OverlayContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ql2.p$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f249441a;

        static {
            int[] iArr = new int[lp0.values().length];
            try {
                iArr[lp0.f195140g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lp0.f195142i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[lp0.f195141h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[lp0.f195143j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f249441a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m194903A(AbstractC62635p abstractC62635p, String str, String str2, ShoppingOverlay.OnEGDSSheet onEGDSSheet, Object obj, Function4 function4, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        abstractC62635p.m194934x(str, str2, onEGDSSheet, obj, function4, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m194904C(AbstractC62635p abstractC62635p, InterfaceC74590v interfaceC74590v, ShoppingOverlay.OnEGDSSheet onEGDSSheet) {
        ShoppingOverlay.CloseAnalytics closeAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        if (onEGDSSheet != null && (closeAnalytics = onEGDSSheet.getCloseAnalytics()) != null && (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) != null && interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        abstractC62635p.mo194901a();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m194905D(AbstractC62635p abstractC62635p, InterfaceC74590v interfaceC74590v, String str, String str2, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        abstractC62635p.m194925B(interfaceC74590v, str, str2, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m194906G(AbstractC62635p abstractC62635p) {
        abstractC62635p.mo194901a();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m194907H(AbstractC62635p abstractC62635p, String str, ShoppingOverlay.OnEGDSSheet onEGDSSheet, Object obj, Function4 function4, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        abstractC62635p.m194927F(str, onEGDSSheet, obj, function4, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m194919s(Function1 function1, ShoppingOverlay.OnEGDSSheet onEGDSSheet) {
        function1.invoke(onEGDSSheet);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m194920t(AbstractC62635p abstractC62635p, String str, ShoppingOverlay.OnEGDSSheet onEGDSSheet, Object obj, Function4 function4, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        abstractC62635p.m194932r(str, onEGDSSheet, obj, function4, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m194921v(Function1 function1, ShoppingOverlay.OnEGDSSheet onEGDSSheet) {
        function1.invoke(onEGDSSheet);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m194922w(AbstractC62635p abstractC62635p, String str, ShoppingOverlay.OnEGDSSheet onEGDSSheet, Object obj, Function4 function4, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        abstractC62635p.m194933u(str, onEGDSSheet, obj, function4, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m194923y(Function1 function1, ShoppingOverlay.OnEGDSSheet onEGDSSheet) {
        function1.invoke(onEGDSSheet);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m194924z(AbstractC62635p abstractC62635p) {
        abstractC62635p.mo194901a();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m194925B(final tz2.InterfaceC74590v r19, java.lang.String r20, java.lang.String r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super ContentType, ? super md0.lp0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ql2.AbstractC62635p.m194925B(tz2.v, java.lang.String, java.lang.String, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public void m194926E(ContentType contenttype, @NotNull ShoppingOverlayContainer overlayContainer, @NotNull Function1<? super ShoppingOverlay.OnEGDSSheet, Unit> onCloseClick, String str, String str2, @NotNull Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(overlayContainer, "overlayContainer");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(content, "content");
        interfaceC3048a.mo12271u(210316510);
        if (C3049b.m12463J()) {
            C3049b.m12472S(210316510, i14, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.OverlayScreenSheet (OverlayContentProvider.kt:109)");
        }
        String strMo63542f = str == null ? mo63542f(contenttype, overlayContainer) : str;
        String strMo63540c = str2 == null ? mo63540c(contenttype, overlayContainer) : str2;
        ShoppingOverlay.OnEGDSSheet onEGDSSheetMo194929J = mo194929J(overlayContainer);
        lp0 lp0VarMo194930K = mo194930K(onEGDSSheetMo194929J, ((Boolean) interfaceC3048a.mo12231e(C66903q.m209717P())).booleanValue());
        int i15 = lp0VarMo194930K != null ? e.f249441a[lp0VarMo194930K.ordinal()] : -1;
        if (i15 == 1) {
            interfaceC3048a.mo12271u(-817870361);
            int i16 = i14 << 6;
            m194932r(strMo63542f, onEGDSSheetMo194929J, contenttype, content, onCloseClick, interfaceC3048a, (i16 & 57344) | (i16 & 896) | ((i14 >> 6) & 7168) | ((i14 >> 3) & 458752));
            interfaceC3048a.mo12262r();
        } else if (i15 == 2) {
            interfaceC3048a.mo12271u(-817609589);
            int i17 = i14 << 9;
            m194934x(strMo63542f, strMo63540c, onEGDSSheetMo194929J, contenttype, content, onCloseClick, interfaceC3048a, (i17 & 458752) | (i17 & 7168) | ((i14 >> 3) & 57344) | (i14 & 3670016));
            interfaceC3048a.mo12262r();
        } else if (i15 == 3) {
            interfaceC3048a.mo12271u(-817324761);
            int i18 = i14 << 6;
            m194933u(strMo63542f, onEGDSSheetMo194929J, contenttype, content, onCloseClick, interfaceC3048a, (i18 & 57344) | (i18 & 896) | ((i14 >> 6) & 7168) | ((i14 >> 3) & 458752));
            interfaceC3048a.mo12262r();
        } else if (i15 != 4) {
            interfaceC3048a.mo12271u(-816825909);
            int i19 = i14 << 9;
            m194934x(strMo63542f, strMo63540c, onEGDSSheetMo194929J, contenttype, content, onCloseClick, interfaceC3048a, (i19 & 458752) | (i19 & 7168) | (57344 & (i14 >> 3)) | (i14 & 3670016));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-817067802);
            int i24 = i14 << 6;
            m194927F(strMo63542f, onEGDSSheetMo194929J, contenttype, content, onCloseClick, interfaceC3048a, (i24 & 57344) | (i24 & 896) | ((i14 >> 6) & 7168) | ((i14 >> 3) & 458752));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: F */
    public final void m194927F(final String str, final ShoppingOverlay.OnEGDSSheet onEGDSSheet, final ContentType contenttype, @NotNull final Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> content, @NotNull final Function1<? super ShoppingOverlay.OnEGDSSheet, Unit> onCloseClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2120595940);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEGDSSheet) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(contenttype) : interfaceC3048aMo12172C.mo12203Q(contenttype) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2120595940, i15, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.PopoverScreenSheet (OverlayContentProvider.kt:196)");
            }
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1413253392, true, new d(content, contenttype, str, onCloseClick, onEGDSSheet), interfaceC3048aMo12172C, 54), 1, null);
            EnumC7989c enumC7989c = EnumC7989c.f41016f;
            interfaceC3048aMo12172C.mo12271u(1285432182);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ql2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractC62635p.m194906G(this.f249419d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87005e.m273033a(cVar, null, false, enumC7989c, (Function0) objMo12199O, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ql2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC62635p.m194907H(this.f249420d, str, onEGDSSheet, contenttype, content, onCloseClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: I */
    public String m194928I(@NotNull ShoppingOverlayContainer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getContentId();
    }

    /* renamed from: J */
    public ShoppingOverlay.OnEGDSSheet mo194929J(@NotNull ShoppingOverlayContainer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getOverlay().getShoppingOverlay().getOnEGDSSheet();
    }

    /* renamed from: K */
    public lp0 mo194930K(ShoppingOverlay.OnEGDSSheet egdsSheet, boolean isTablet) {
        List<ShoppingOverlay.SheetType> listM279213g;
        Object next;
        lp0 sheetType;
        if (egdsSheet != null && (listM279213g = egdsSheet.m279213g()) != null) {
            Iterator<T> it = listM279213g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingOverlay.SheetType sheetType2 = (ShoppingOverlay.SheetType) next;
                if (isTablet) {
                    if (sheetType2.getViewSize() == np0.f196516g) {
                        break;
                    }
                } else if (sheetType2.getViewSize() == np0.f196518i) {
                    break;
                }
            }
            ShoppingOverlay.SheetType sheetType3 = (ShoppingOverlay.SheetType) next;
            if (sheetType3 != null && (sheetType = sheetType3.getSheetType()) != null) {
                return sheetType;
            }
        }
        if (egdsSheet != null) {
            return egdsSheet.getSheetType();
        }
        return null;
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public void mo194902d(@NotNull ShoppingOverlayContainer data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._overlay.setValue(data);
    }

    @Override // ql2.InterfaceC62621b
    /* renamed from: a */
    public void mo194901a() {
        this._overlay.setValue(null);
    }

    /* renamed from: r */
    public final void m194932r(final String str, final ShoppingOverlay.OnEGDSSheet onEGDSSheet, final ContentType contenttype, @NotNull final Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> content, @NotNull final Function1<? super ShoppingOverlay.OnEGDSSheet, Unit> onCloseClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String closeText;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1967552834);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEGDSSheet) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(contenttype) : interfaceC3048aMo12172C.mo12203Q(contenttype) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1967552834, i15, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.BottomScreenSheet (OverlayContentProvider.kt:231)");
            }
            if (onEGDSSheet == null || (closeText = onEGDSSheet.getCloseAccessibility()) == null) {
                closeText = onEGDSSheet != null ? onEGDSSheet.getCloseText() : null;
                if (closeText == null) {
                    closeText = "";
                }
            }
            ProductBottomSheetAttributes productBottomSheetAttributes = new ProductBottomSheetAttributes(false, str, null, closeText, null, false, 0.0f, 117, null);
            interfaceC3048aMo12172C.mo12271u(-1531954236);
            boolean zMo12203Q = ((57344 & i15) == 16384) | interfaceC3048aMo12172C.mo12203Q(onEGDSSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ql2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractC62635p.m194919s(onCloseClick, onEGDSSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C83221g.m262565e(productBottomSheetAttributes, false, (Function0) objMo12199O, C76975c.m241308e(-414065591, true, new a(content, contenttype), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ql2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC62635p.m194920t(this.f249385d, str, onEGDSSheet, contenttype, content, onCloseClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9 A[PHI: r8
  0x00a9: PHI (r8v15 java.lang.String) = (r8v7 java.lang.String), (r8v16 java.lang.String) binds: [B:63:0x00b4, B:57:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m194933u(final java.lang.String r26, final p825zx.ShoppingOverlay.OnEGDSSheet r27, final ContentType r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super ContentType, ? super md0.lp0, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p825zx.ShoppingOverlay.OnEGDSSheet, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ql2.AbstractC62635p.m194933u(java.lang.String, zx.c0$b, java.lang.Object, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: x */
    public final void m194934x(final String str, final String str2, final ShoppingOverlay.OnEGDSSheet onEGDSSheet, final ContentType contenttype, @NotNull final Function4<? super ContentType, ? super lp0, ? super InterfaceC3048a, ? super Integer, Unit> content, @NotNull final Function1<? super ShoppingOverlay.OnEGDSSheet, Unit> onCloseClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        String str4;
        String closeAccessibility;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1640222055);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str3 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onEGDSSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(contenttype) : interfaceC3048aMo12172C.mo12203Q(contenttype) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1640222055, i15, -1, "com.eg.shareduicomponents.product.action.OverlayContentProvider.FullScreenSheet (OverlayContentProvider.kt:255)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "EGDSFullSheet");
            C3632f c3632f = new C3632f(false, false, false, 1, (DefaultConstructorMarker) null);
            String str5 = str == null ? "" : str;
            if (onEGDSSheet == null || (closeAccessibility = onEGDSSheet.getCloseAccessibility()) == null) {
                String closeText = onEGDSSheet != null ? onEGDSSheet.getCloseText() : null;
                str4 = closeText == null ? "" : closeText;
            } else {
                str4 = closeAccessibility;
            }
            interfaceC3048aMo12172C.mo12271u(536888680);
            boolean zMo12203Q = ((i15 & 458752) == 131072) | interfaceC3048aMo12172C.mo12203Q(onEGDSSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ql2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractC62635p.m194923y(onCloseClick, onEGDSSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.f fVar = new AbstractC7990d.f(str5, str3, null, null, str4, false, null, false, 0.0f, null, null, (Function0) objMo12199O, null, false, C76975c.m241308e(-300899472, true, new c(content, contenttype), interfaceC3048aMo12172C, 54), 6124, null);
            interfaceC3048aMo12172C.mo12271u(536897462);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ql2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractC62635p.m194924z(this.f249410d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273045c(fVar, false, modifierM15206a, null, c3632f, (Function0) objMo12199O2, interfaceC3048aMo12172C, AbstractC7990d.f.f41048q | 25008, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ql2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractC62635p.m194903A(this.f249411d, str, str2, onEGDSSheet, contenttype, content, onCloseClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

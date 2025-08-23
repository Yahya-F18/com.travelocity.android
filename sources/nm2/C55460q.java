package nm2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import nm2.C55460q;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p188dt.ProductHeadlineQuery;
import p214em.ShoppingButton;
import p248ft.ProductAddressDetails;
import p248ft.ProductHeadlineSupportingMessage;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p497oy.ShoppingLink;
import p658v0.C76975c;
import pk.ProductLocationCoordinates;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import za3.C87004d;
import zl2.C87986d;

/* compiled from: ProductHeadlineRedesignView.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0001¢\u0006\u0004\b\u0015\u0010\u0014\u001a9\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\u00062\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%\u001a!\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Ldt/a$c;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "learnMoreClicked", "y", "(Ldt/a$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lft/a;", "addressDetails", Defaults.ABLY_VERSION_PARAM, "(Lft/a;Landroidx/compose/runtime/a;I)V", "addressText", "Lft/a$a;", "addressData", "Lkotlin/Function0;", "onCloseClick", "l", "(Ljava/lang/String;Lft/a$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "t", "Lem/l0;", "shoppingButton", "Lpk/m;", "coordinates", "n", "(Lem/l0;Ljava/lang/String;Lpk/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Ldt/a$e;", "spaces", "A", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "", "D", "(Landroid/content/Context;)Z", "E", "(Landroid/content/Context;Lpk/m;)V", "C", "(Ljava/lang/String;Landroid/content/Context;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nm2.q */
/* loaded from: classes2.dex */
public final class C55460q {

    /* compiled from: ProductHeadlineRedesignView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nm2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f219596d;

        /* renamed from: e */
        public final /* synthetic */ ProductAddressDetails.Address f219597e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f219598f;

        public a(String str, ProductAddressDetails.Address address, Function0<Unit> function0) {
            this.f219596d = str;
            this.f219597e = address;
            this.f219598f = function0;
        }

        /* renamed from: a */
        public final void m172710a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1739107522, i14, -1, "com.eg.shareduicomponents.product.headline.ProductAddressBottomSheet.<anonymous> (ProductHeadlineRedesignView.kt:140)");
            }
            C55460q.m172703t(this.f219596d, this.f219597e, this.f219598f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m172710a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductHeadlineRedesignView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.headline.ProductHeadlineRedesignViewKt$ProductAddressView$2$1$1", m123675f = "ProductHeadlineRedesignView.kt", m123676l = {92}, m123677m = "invokeSuspend")
    /* renamed from: nm2.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f219599d;

        /* renamed from: e */
        public /* synthetic */ Object f219600e;

        /* renamed from: f */
        public final /* synthetic */ ProductAddressDetails f219601f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f219602g;

        /* renamed from: h */
        public final /* synthetic */ String f219603h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC77835d f219604i;

        /* compiled from: ProductHeadlineRedesignView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nm2.q$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f219605d;

            /* renamed from: e */
            public final /* synthetic */ ProductAddressDetails f219606e;

            /* renamed from: f */
            public final /* synthetic */ C20475j f219607f;

            public a(String str, ProductAddressDetails productAddressDetails, C20475j c20475j) {
                this.f219605d = str;
                this.f219606e = productAddressDetails;
                this.f219607f = c20475j;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m172718h(C20475j c20475j) {
                c20475j.m59708g();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m172719g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-557949992, i14, -1, "com.eg.shareduicomponents.product.headline.ProductAddressView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductHeadlineRedesignView.kt:103)");
                }
                String str = this.f219605d;
                ProductAddressDetails.Address address = this.f219606e.getAddress();
                interfaceC3048a.mo12271u(-933816542);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f219607f);
                final C20475j c20475j = this.f219607f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: nm2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C55460q.b.a.m172718h(c20475j);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C55460q.m172695l(str, address, (Function0) objMo12199O, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m172719g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProductAddressDetails productAddressDetails, C20475j c20475j, String str, InterfaceC77835d interfaceC77835d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f219601f = productAddressDetails;
            this.f219602g = c20475j;
            this.f219603h = str;
            this.f219604i = interfaceC77835d;
        }

        /* renamed from: C */
        public static final Unit m172711C(ProductAddressDetails productAddressDetails, InterfaceC77835d interfaceC77835d, C21061g c21061g) {
            ShoppingLink shoppingLink;
            String actionId;
            ProductAddressDetails.Link link = productAddressDetails.getLink();
            if (link != null && (shoppingLink = link.getShoppingLink()) != null && (actionId = shoppingLink.getActionId()) != null) {
                interfaceC77835d.publish(new C87986d(actionId));
            }
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m172715x(ProductAddressDetails productAddressDetails, final C20475j c20475j, String str, C21061g c21061g) {
            List<ProductAddressDetails.Content> listM83383c = productAddressDetails.getAddress().m83383c();
            if (listM83383c != null && !listM83383c.isEmpty()) {
                C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: nm2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55460q.b.m172716y(c20475j);
                    }
                }, C76975c.m241306c(-557949992, true, new a(str, productAddressDetails, c20475j)), 0, 4, null), false, false, 6, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m172716y(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f219601f, this.f219602g, this.f219603h, this.f219604i, continuation);
            bVar.f219600e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f219599d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f219600e;
                final ProductAddressDetails productAddressDetails = this.f219601f;
                final C20475j c20475j = this.f219602g;
                final String str = this.f219603h;
                Function1 function1 = new Function1() { // from class: nm2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C55460q.b.m172715x(productAddressDetails, c20475j, str, (C21061g) obj2);
                    }
                };
                final ProductAddressDetails productAddressDetails2 = this.f219601f;
                final InterfaceC77835d interfaceC77835d = this.f219604i;
                Function1 function12 = new Function1() { // from class: nm2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C55460q.b.m172711C(productAddressDetails2, interfaceC77835d, (C21061g) obj2);
                    }
                };
                this.f219599d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, function1, null, function12, this, 5, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductHeadlineRedesignView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nm2.q$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductHeadlineQuery.Highlight> f219608d;

        public c(List<ProductHeadlineQuery.Highlight> list) {
            this.f219608d = list;
        }

        /* renamed from: a */
        public final void m172720a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1242254468, i14, -1, "com.eg.shareduicomponents.product.headline.ProductSpacesView.<anonymous> (ProductHeadlineRedesignView.kt:241)");
            }
            List<ProductHeadlineQuery.Highlight> list = this.f219608d;
            if (list != null) {
                int i15 = 0;
                for (Object obj : list) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C41063f.m123537x();
                    }
                    ProductHeadlineSupportingMessage.OnEGDSPlainText onEGDSPlainText = ((ProductHeadlineQuery.Highlight) obj).getProductHeadlineSupportingMessage().getOnEGDSPlainText();
                    interfaceC3048a2.mo12271u(-822765281);
                    if (onEGDSPlainText != null) {
                        String text = onEGDSPlainText.getText();
                        AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                        int i17 = AbstractC52073a.c.f208127f;
                        C18465v0.m46468a(text, cVar, null, 0, 0, null, interfaceC3048a2, i17 << 3, 60);
                        interfaceC3048a2.mo12271u(-1074045138);
                        if (i15 < list.size() - 1) {
                            C18465v0.m46468a(" • ", new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, (i17 << 3) | 6, 60);
                        }
                        interfaceC3048a.mo12262r();
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    i15 = i16;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m172720a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m172679A(final List<ProductHeadlineQuery.Highlight> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1979706679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1979706679, i15, -1, "com.eg.shareduicomponents.product.headline.ProductSpacesView (ProductHeadlineRedesignView.kt:237)");
            }
            C1997d0.m7318a(C3519q2.m15206a(Modifier.INSTANCE, "ProductHeadlineRedesignSpaces"), null, null, 0, 0, null, C76975c.m241308e(1242254468, true, new c(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55460q.m172680B(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m172680B(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172679A(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m172681C(String str, Context context) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setFlags(536870912);
        intent.setType("text/plain");
        context.startActivity(Intent.createChooser(intent, ""));
    }

    /* renamed from: D */
    public static final boolean m172682D(Context context) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.apps.maps", 0);
            Intrinsics.m123812g(applicationInfo);
            return applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: E */
    public static final void m172683E(Context context, ProductLocationCoordinates productLocationCoordinates) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + (productLocationCoordinates != null ? Double.valueOf(productLocationCoordinates.getLatitude()) : null) + "," + (productLocationCoordinates != null ? Double.valueOf(productLocationCoordinates.getLongitude()) : null)));
        intent.setPackage("com.google.android.apps.maps");
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    /* renamed from: l */
    public static final void m172695l(@NotNull final String addressText, @NotNull final ProductAddressDetails.Address addressData, @NotNull final Function0<Unit> onCloseClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(addressText, "addressText");
        Intrinsics.checkNotNullParameter(addressData, "addressData");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1044879102);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(addressText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(addressData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1044879102, i15, -1, "com.eg.shareduicomponents.product.headline.ProductAddressBottomSheet (ProductHeadlineRedesignView.kt:126)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                C87004d.m273023d(new AbstractC7990d.b(onCloseClick, null, false, C76975c.m241308e(-1739107522, true, new a(addressText, addressData, onCloseClick), interfaceC3048aMo12172C, 54), 6, null), C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "ProductAddressBottomSheet"), 0.0f, 1, null), c2738f2M10779j, true, null, interfaceC3048aMo12172C, AbstractC7990d.b.f41029f | 3120 | (C2738f2.f14586e << 6), 16);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55460q.m172696m(addressText, addressData, onCloseClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m172696m(String str, ProductAddressDetails.Address address, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172695l(str, address, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fa  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172697n(@org.jetbrains.annotations.NotNull final p214em.ShoppingButton r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, final pk.ProductLocationCoordinates r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nm2.C55460q.m172697n(em.l0, java.lang.String, pk.m, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m172698o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m172699p(ShoppingButton shoppingButton, String str, ProductLocationCoordinates productLocationCoordinates, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172697n(shoppingButton, str, productLocationCoordinates, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m172700q(Function0 function0, Context context, ProductLocationCoordinates productLocationCoordinates) {
        function0.invoke();
        m172683E(context, productLocationCoordinates);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m172701r(Function0 function0, String str, Context context) {
        function0.invoke();
        m172681C(str, context);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m172702s(ShoppingButton shoppingButton, String str, ProductLocationCoordinates productLocationCoordinates, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172697n(shoppingButton, str, productLocationCoordinates, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172703t(@org.jetbrains.annotations.NotNull final java.lang.String r17, @org.jetbrains.annotations.NotNull final p248ft.ProductAddressDetails.Address r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nm2.C55460q.m172703t(java.lang.String, ft.a$a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: u */
    public static final Unit m172704u(String str, ProductAddressDetails.Address address, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172703t(str, address, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m172705v(final ProductAddressDetails productAddressDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductAddressDetails.Address address;
        List<String> listM83381a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-46546301);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productAddressDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-46546301, i15, -1, "com.eg.shareduicomponents.product.headline.ProductAddressView (ProductHeadlineRedesignView.kt:80)");
            }
            String strE0 = (productAddressDetails == null || (address = productAddressDetails.getAddress()) == null || (listM83381a = address.m83381a()) == null) ? null : CollectionsKt.m123302E0(listM83381a, ", ", null, null, 0, null, null, 62, null);
            if (strE0 == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nm2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C55460q.m172707x(productAddressDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(2075941196);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2075944791);
            interfaceC3048aMo12172C.mo12271u(2075943563);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C20475j();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C20475j c20475j = (C20475j) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "ProductHeadlineRedesignAddress");
            interfaceC3048aMo12172C.mo12271u(-1550067342);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(productAddressDetails) | interfaceC3048aMo12172C.mo12203Q(c20475j) | interfaceC3048aMo12172C.mo12268t(strE0) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                Object bVar = new b(productAddressDetails, c20475j, strE0, interfaceC77835d, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O3 = bVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(strE0, new AbstractC52073a.b(null, EnumC52075c.f208143n, 0, null, 13, null), C45869m0.m144485d(modifierM15206a, interfaceC0016l, (Function2) objMo12199O3), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: nm2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55460q.m172706w(productAddressDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m172706w(ProductAddressDetails productAddressDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172705v(productAddressDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m172707x(ProductAddressDetails productAddressDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m172705v(productAddressDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022c  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m172708y(@org.jetbrains.annotations.NotNull final p188dt.ProductHeadlineQuery.Data r18, androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nm2.C55460q.m172708y(dt.a$c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m172709z(ProductHeadlineQuery.Data data, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m172708y(data, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

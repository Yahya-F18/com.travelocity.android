package kk1;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3731a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import gb3.C29275d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.UiBanner;
import kk1.C40652o0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28657l;
import p378kc.AffiliatesBackAction;
import p378kc.AffiliatesButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesDownloadImageAction;
import p378kc.AffiliatesDownloadImagesGalleryForm;
import p378kc.AffiliatesDownloadableImage;
import p378kc.AffiliatesInlineLink;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesSpannableText;
import p378kc.EGDSOverlayButton;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qr1.C62963h;
import rz2.C66903q;
import sb3.AbstractC68185j;
import si2.C68779c;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import za3.C87004d;

/* compiled from: DownloadImageComponent.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001ag\u0010%\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001d26\u0010$\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00050\u001fH\u0001¢\u0006\u0004\b%\u0010&\u001a/\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b(\u0010)\u001a!\u0010+\u001a\u00020\u00052\u0006\u0010'\u001a\u00020*2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010-\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b-\u0010.\u001a/\u00100\u001a\u00020\u00052\u0006\u0010'\u001a\u00020*2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b0\u00101\u001a\u0017\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0000H\u0001¢\u0006\u0004\b3\u0010\u0013\u001a9\u00106\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u00002\u0006\u00105\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b6\u00107\u001aA\u0010;\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u000508H\u0001¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"", Constants.HOTEL_FILTER_HOTEL_NAME, "Lkc/cb;", "data", "Lkotlin/Function0;", "", "onDismiss", "J", "(Ljava/lang/String;Lkc/cb;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkk1/k;", "viewModel", "A", "(Ljava/lang/String;Lkk1/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lke/h3;", "error", "d0", "(Lke/h3;Landroidx/compose/runtime/a;I)V", "title", "l0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkc/cb$b;", "description", "h0", "(Lkc/cb$b;Landroidx/compose/runtime/a;I)V", "", "cellCount", "", "Lkk1/t0;", "items", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onDownload", "N", "(ILjava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "downloadableImage", "U", "(Lkk1/t0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkc/mb;", "Y", "(Lkc/mb;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "W", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "onClick", "G", "(Lkc/mb;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "url", "f0", "token", "defaultIcon", "b0", "(Ljava/lang/String;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Lkk1/d1;", "onGallery", "Q", "(Lkk1/k;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kk1.o0 */
/* loaded from: classes18.dex */
public final class C40652o0 {

    /* compiled from: DownloadImageComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kk1.o0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f158225d;

        /* renamed from: e */
        public final /* synthetic */ C40643k f158226e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f158227f;

        public a(String str, C40643k c40643k, Function0<Unit> function0) {
            this.f158225d = str;
            this.f158226e = c40643k;
            this.f158227f = function0;
        }

        /* renamed from: a */
        public final void m122190a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1492923081, i14, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadImageComponent.<anonymous> (DownloadImageComponent.kt:111)");
            }
            C40652o0.m122122A(this.f158225d, this.f158226e, this.f158227f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122190a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DownloadImageComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kk1.o0$b */
    public static final class b implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DownloadableImage> f158228d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f158229e;

        /* renamed from: f */
        public final /* synthetic */ Function2<DownloadableImage, Integer, Unit> f158230f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<DownloadableImage> list, Modifier modifier, Function2<? super DownloadableImage, ? super Integer, Unit> function2) {
            this.f158228d = list;
            this.f158229e = modifier;
            this.f158230f = function2;
        }

        /* renamed from: h */
        public static final Unit m122192h(Function2 function2, DownloadableImage downloadableImage, int i14) {
            function2.invoke(downloadableImage, Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m122193g(InterfaceC2119o items, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-377150585, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadImageGalleryView.<anonymous>.<anonymous>.<anonymous> (DownloadImageComponent.kt:342)");
            }
            final DownloadableImage downloadableImage = this.f158228d.get(i14);
            Modifier modifier = this.f158229e;
            interfaceC3048a.mo12271u(1605412828);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f158230f) | interfaceC3048a.mo12203Q(downloadableImage) | ((i15 & 112) == 32);
            final Function2<DownloadableImage, Integer, Unit> function2 = this.f158230f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kk1.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40652o0.b.m122192h(function2, downloadableImage, i14);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C40652o0.m122142U(downloadableImage, modifier, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m122193g(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DownloadImageComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kk1.o0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DownloadableImage f158231d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f158232e;

        /* compiled from: DownloadImageComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: kk1.o0$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f158233a;

            static {
                int[] iArr = new int[EnumC40660s0.values().length];
                try {
                    iArr[EnumC40660s0.f158254g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC40660s0.f158251d.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC40660s0.f158252e.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC40660s0.f158253f.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f158233a = iArr;
            }
        }

        public c(DownloadableImage downloadableImage, Function0<Unit> function0) {
            this.f158231d = downloadableImage;
            this.f158232e = function0;
        }

        /* renamed from: i */
        public static final Unit m122196i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m122197k(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m122198h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-246294959, i14, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadImageItem.<anonymous> (DownloadImageComponent.kt:366)");
            }
            DownloadableImage downloadableImage = this.f158231d;
            final Function0<Unit> function0 = this.f158232e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C40652o0.m122159f0(downloadableImage.getImage().getAffiliatesDownloadableImage().getImage().getImage().m120543g(), interfaceC3048a, 0);
            int i15 = a.f158233a[downloadableImage.getState().ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(164538443);
                AffiliatesDownloadableImage affiliatesDownloadableImage = downloadableImage.getImage().getAffiliatesDownloadableImage();
                Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12800c());
                interfaceC3048a.mo12271u(-687420904);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kk1.q0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40652o0.c.m122196i(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C40652o0.m122128G(affiliatesDownloadableImage, modifierMo7508d, (Function0) objMo12199O, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(164883876);
                C40652o0.m122144W(c2024l.mo7508d(companion, companion2.m12800c()), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (i15 == 3) {
                interfaceC3048a.mo12271u(165058716);
                C40652o0.m122146Y(downloadableImage.getImage().getAffiliatesDownloadableImage(), c2024l.mo7508d(companion, companion2.m12800c()), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 4) {
                    interfaceC3048a.mo12271u(-687430535);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(165392555);
                AffiliatesDownloadableImage affiliatesDownloadableImage2 = downloadableImage.getImage().getAffiliatesDownloadableImage();
                Modifier modifierMo7508d2 = c2024l.mo7508d(companion, companion2.m12800c());
                interfaceC3048a.mo12271u(-687393352);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function0);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: kk1.r0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40652o0.c.m122197k(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C40652o0.m122128G(affiliatesDownloadableImage2, modifierMo7508d2, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122198h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m122122A(@NotNull String hotelName, @NotNull final C40643k viewModel, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        final C40643k c40643k;
        AffiliatesDownloadImagesGalleryForm.PermissionRequiredErrorBanner permissionRequiredErrorBanner;
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1912600317);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(hotelName) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c40643k = viewModel;
            str = hotelName;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1912600317, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.BottomSheetContent (DownloadImageComponent.kt:132)");
            }
            int i16 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp;
            interfaceC3048aMo12172C.mo12271u(996773112);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(EnumC40630d1.f158158d, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.getUiState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final Activity activityM122121a = C40649n.m122121a(context);
            interfaceC3048aMo12172C.mo12271u(996781888);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(996783682);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            C28657l c28657l = new C28657l();
            interfaceC3048aMo12172C.mo12271u(996788894);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(activityM122121a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: kk1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40652o0.m122123B(viewModel, interfaceC53449i12, interfaceC53434f1, activityM122121a, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            final C21024h c21024hM61603a = C21019c.m61603a(c28657l, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0);
            Modifier modifierM7574i = Modifier.INSTANCE;
            float fM134762p = C42759h.m134762p(i16);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(modifierM7574i, C42759h.m134762p(fM134762p - c18518c.m48484v4(interfaceC3048aMo12172C, i17))), "propertyImageCollectionContent");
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
            interfaceC3048aMo12172C.mo12271u(-2039176121);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 896) == 256);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: kk1.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40652o0.m122124C(interfaceC53426d3M242495c, onDismiss, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function0 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2039158152);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: kk1.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40652o0.m122125D(interfaceC53449i1, (EnumC40630d1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            m122138Q(viewModel, hotelName, function0, (Function1) objMo12199O6, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 3072 | ((i15 << 3) & 112));
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C1998d1.m7352o(modifierM7574i, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            AffiliatesDownloadImagesGalleryForm data = ((DownloadComponent) interfaceC53426d3M242495c.getValue()).getData();
            String title = data != null ? data.getTitle() : null;
            interfaceC3048aMo12172C.mo12271u(-2039152594);
            if (title != null) {
                m122171l0(title, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesDownloadImagesGalleryForm data2 = ((DownloadComponent) interfaceC53426d3M242495c.getValue()).getData();
            AffiliatesDownloadImagesGalleryForm.Description description = data2 != null ? data2.getDescription() : null;
            interfaceC3048aMo12172C.mo12271u(-2039149774);
            if (description != null) {
                m122163h0(description, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2039147751);
            if (((DownloadComponent) interfaceC53426d3M242495c.getValue()).getShowPermissionError()) {
                AffiliatesDownloadImagesGalleryForm data3 = ((DownloadComponent) interfaceC53426d3M242495c.getValue()).getData();
                UiBanner uiBanner = (data3 == null || (permissionRequiredErrorBanner = data3.getPermissionRequiredErrorBanner()) == null) ? null : permissionRequiredErrorBanner.getUiBanner();
                if (uiBanner != null) {
                    m122155d0(uiBanner, interfaceC3048aMo12172C, 0);
                    Unit unit3 = Unit.f159932a;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = interfaceC53449i1.getValue() == EnumC40630d1.f158158d ? 1 : 2;
            List<DownloadableImage> listM122104d = ((DownloadComponent) interfaceC53426d3M242495c.getValue()).m122104d();
            interfaceC3048aMo12172C.mo12271u(-2039135846);
            if (interfaceC53449i1.getValue() == EnumC40630d1.f158159e) {
                modifierM7574i = C2043r1.m7574i(modifierM7574i, c18518c.m48199L4(interfaceC3048aMo12172C, i17));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2039130347);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(c21024hM61603a);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O7 == companion.m12453a()) {
                str = hotelName;
                c40643k = viewModel;
                Function2 function2 = new Function2() { // from class: kk1.k0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C40652o0.m122126E(interfaceC53449i12, interfaceC53434f1, c40643k, context, c21024hM61603a, (DownloadableImage) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function2);
                objMo12199O7 = function2;
            } else {
                str = hotelName;
                c40643k = viewModel;
            }
            interfaceC3048aMo12172C.mo12262r();
            m122135N(i18, listM122104d, modifierM7574i, (Function2) objMo12199O7, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122127F(str, c40643k, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m122123B(C40643k c40643k, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, Activity activity, boolean z14) {
        if (z14) {
            String str = (String) interfaceC53449i1.getValue();
            String lastPathSegment = Uri.parse((String) interfaceC53449i1.getValue()).getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            c40643k.m122112r3(str, lastPathSegment, (String) interfaceC53449i1.getValue(), interfaceC53434f1.getIntValue());
        } else if (activity != null && !C3731a.m16212j(activity, c40643k.getStoragePermission())) {
            c40643k.m122110A3();
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m122124C(InterfaceC53426d3 interfaceC53426d3, Function0 function0, InterfaceC74590v interfaceC74590v) {
        AffiliatesDownloadImagesGalleryForm.BackButton backButton;
        AffiliatesButton affiliatesButton;
        AffiliatesDownloadImagesGalleryForm data = ((DownloadComponent) interfaceC53426d3.getValue()).getData();
        AffiliatesButton.Action action = (data == null || (backButton = data.getBackButton()) == null || (affiliatesButton = backButton.getAffiliatesButton()) == null) ? null : affiliatesButton.getAction();
        AffiliatesButtonAction affiliatesButtonAction = action != null ? action.getAffiliatesButtonAction() : null;
        AffiliatesBackAction affiliatesBackAction = affiliatesButtonAction != null ? affiliatesButtonAction.getAffiliatesBackAction() : null;
        if (affiliatesBackAction != null) {
            C75879b.m237862w1(interfaceC74590v, affiliatesBackAction, "Create Link Panel");
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m122125D(InterfaceC53449i1 interfaceC53449i1, EnumC40630d1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m122126E(InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, C40643k c40643k, Context context, C21024h c21024h, DownloadableImage data, int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        interfaceC53449i1.setValue(data.getImage().getAffiliatesDownloadableImage().getDownloadUrl());
        interfaceC53434f1.setIntValue(i14);
        c40643k.m122116v3(context, "has_Storage_Requested_Permission", true);
        if (Build.VERSION.SDK_INT >= 30) {
            String str = (String) interfaceC53449i1.getValue();
            String lastPathSegment = Uri.parse((String) interfaceC53449i1.getValue()).getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "";
            }
            c40643k.m122112r3(str, lastPathSegment, (String) interfaceC53449i1.getValue(), interfaceC53434f1.getIntValue());
        } else {
            c21024h.m77483a(c40643k.getStoragePermission());
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m122127F(String str, C40643k c40643k, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122122A(str, c40643k, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m122128G(final AffiliatesDownloadableImage affiliatesDownloadableImage, Modifier modifier, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(606369461);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadableImage) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(606369461, i16, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadDefault (DownloadImageComponent.kt:440)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final AffiliatesButton affiliatesButton = affiliatesDownloadableImage.getDefaultButton().getAffiliatesButton();
            EGDSOverlayButton eGDSOverlayButton = affiliatesButton.getButton().getEGDSOverlayButton();
            if (eGDSOverlayButton != null) {
                EGDSOverlayButton.Icon icon2 = eGDSOverlayButton.getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                int i18 = C18515R.drawable.icon__download;
                interfaceC3048aMo12172C.mo12271u(1253042872);
                boolean zMo12203Q = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(affiliatesButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kk1.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40652o0.m122129H(function0, affiliatesButton, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m122151b0(token, i18, modifier3, (Function0) objMo12199O, interfaceC3048aMo12172C, (i16 << 3) & 896, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122130I(affiliatesDownloadableImage, modifier2, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m122129H(Function0 function0, AffiliatesButton affiliatesButton, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        AffiliatesDownloadImageAction affiliatesDownloadImageAction = affiliatesButton.getAction().getAffiliatesButtonAction().getAffiliatesDownloadImageAction();
        if (affiliatesDownloadImageAction != null) {
            C75879b.m237859v1(interfaceC74590v, affiliatesDownloadImageAction, "Create Link Panel");
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m122130I(AffiliatesDownloadableImage affiliatesDownloadableImage, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122128G(affiliatesDownloadableImage, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m122131J(@NotNull final String hotelName, @NotNull final AffiliatesDownloadImagesGalleryForm data, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(hotelName, "hotelName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(51306957);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(hotelName) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(51306957, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadImageComponent (DownloadImageComponent.kt:94)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final C68779c c68779c = new C68779c(context);
            interfaceC3048aMo12172C.mo12271u(-2127066647);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(c68779c) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kk1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40652o0.m122132K(context, c68779c, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-164077320);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(797668427);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C40647m.f158218d;
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            C40645l c40645l = new C40645l(function0);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C40643k.class), interfaceC4101i1M258235a, str, c40645l, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048aMo12172C, 3078, 6);
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1492923081, true, new a(hotelName, (C40643k) abstractC4086d1M258242e, onDismiss), interfaceC3048aMo12172C, 54));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-2127046894);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: kk1.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40652o0.m122133L((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(cVar, C3519q2.m15206a(C77028m.m241498f(companion2, false, (Function1) objMo12199O3, 1, null), "propertyImageCollection"), c2738f2M10779j, false, false, false, C40635g.f158174a.m122099a(), interfaceC3048aMo12172C, 1597440 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 40);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122134M(hotelName, data, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final AbstractC4086d1 m122132K(Context context, C68779c c68779c, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm) {
        return new C40643k(context, c68779c, affiliatesDownloadImagesGalleryForm);
    }

    /* renamed from: L */
    public static final Unit m122133L(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m122134M(String str, AffiliatesDownloadImagesGalleryForm affiliatesDownloadImagesGalleryForm, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122131J(str, affiliatesDownloadImagesGalleryForm, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122135N(final int r22, @org.jetbrains.annotations.NotNull final java.util.List<kk1.DownloadableImage> r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super kk1.DownloadableImage, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kk1.C40652o0.m122135N(int, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m122136O(List list, Modifier modifier, Function2 function2, InterfaceC2100c0 LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        InterfaceC2100c0.m7825h(LazyVerticalGrid, list.size(), null, null, null, C76975c.m241306c(-377150585, true, new b(list, modifier, function2)), 14, null);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m122137P(int i14, List list, Modifier modifier, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m122135N(i14, list, modifier, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m122138Q(@NotNull final C40643k viewModel, @NotNull final String title, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super EnumC40630d1, Unit> onGallery, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onGallery, "onGallery");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2141417261);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(title) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onGallery) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2141417261, i16, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadImageHeader (DownloadImageComponent.kt:500)");
            }
            interfaceC3048aMo12172C.mo12271u(1769449051);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(EnumC40630d1.f158158d, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(title, null, null, 6, null);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            interfaceC3048aMo12172C.mo12271u(1769455871);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: kk1.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40652o0.m122139R(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSToolBarNavigationItem eGDSToolBarNavigationItem = new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O2, 14, null);
            EnumC40630d1 enumC40630d1 = (EnumC40630d1) interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(1769457482);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(enumC40630d1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = viewModel.m122117w3((EnumC40630d1) interfaceC53449i1.getValue(), new Function1() { // from class: kk1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40652o0.m122140S(interfaceC53449i1, onGallery, (EnumC40630d1) obj);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217496e, eGDSToolBarNavigationItem, eGDSToolBarTitleItem, (List) objMo12199O3), C3519q2.m15206a(Modifier.INSTANCE, "propertyImageCollectionHeader"), null, interfaceC3048aMo12172C, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122141T(viewModel, title, onDismiss, onGallery, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m122139R(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m122140S(InterfaceC53449i1 interfaceC53449i1, Function1 function1, EnumC40630d1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m122141T(C40643k c40643k, String str, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122138Q(c40643k, str, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122142U(@org.jetbrains.annotations.NotNull final kk1.DownloadableImage r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kk1.C40652o0.m122142U(kk1.t0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m122143V(DownloadableImage downloadableImage, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122142U(downloadableImage, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m122144W(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1730325874);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1730325874, i16, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadLoader (DownloadImageComponent.kt:419)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(C1998d1.m7348k(modifier, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), C2329e.m8723g());
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM12843a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C18422e0.m45866b(AbstractC68185j.f.f272783i, C2024l.f10204a.mo7508d(C1882e.m6778d(C2043r1.m7587v(Modifier.INSTANCE, c18518c.m48197L2(interfaceC3048aMo12172C, i18)), C18516a.f60310a.m47995w2(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), companion.m12802e()), null, interfaceC3048aMo12172C, AbstractC68185j.f.f272784j, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122145X(modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m122145X(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122144W(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m122146Y(final AffiliatesDownloadableImage affiliatesDownloadableImage, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-479303833);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliatesDownloadableImage) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-479303833, i16, -1, "com.eg.shareduicomponents.affiliate.downloadImage.DownloadSuccess (DownloadImageComponent.kt:406)");
            }
            EGDSOverlayButton eGDSOverlayButton = affiliatesDownloadableImage.getSuccessButton().getAffiliatesButton().getButton().getEGDSOverlayButton();
            if (eGDSOverlayButton != null) {
                EGDSOverlayButton.Icon icon2 = eGDSOverlayButton.getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                int i18 = C18515R.drawable.icon__check;
                interfaceC3048aMo12172C.mo12271u(1751880672);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kk1.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40652o0.m122147Z();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m122151b0(token, i18, modifier2, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 3072, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122149a0(affiliatesDownloadableImage, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m122147Z() {
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m122149a0(AffiliatesDownloadableImage affiliatesDownloadableImage, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122146Y(affiliatesDownloadableImage, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122151b0(final java.lang.String r21, int r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kk1.C40652o0.m122151b0(java.lang.String, int, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m122153c0(String str, int i14, Modifier modifier, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m122151b0(str, i14, modifier, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m122155d0(final UiBanner uiBanner, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1089117773);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiBanner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1089117773, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.PermissionErrorBanner (DownloadImageComponent.kt:230)");
            }
            UiBanner.Icon icon2 = uiBanner.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            String message = uiBanner.getMessage();
            interfaceC3048aMo12172C.mo12271u(923606850);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__warning;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18432h.m45947j(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), null, message, null, Integer.valueOf(iIntValue), null, null, interfaceC3048aMo12172C, 0, 106);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122157e0(uiBanner, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m122157e0(UiBanner uiBanner, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122155d0(uiBanner, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m122159f0(@NotNull final String url, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1811297309);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(url) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1811297309, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.PropertyImage (DownloadImageComponent.kt:462)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "propertyImageCollectionImage"), null, null, EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048a2, 24624, 0, 8172);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122161g0(url, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m122161g0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122159f0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final void m122163h0(@NotNull final AffiliatesDownloadImagesGalleryForm.Description description, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1964133781);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(description) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1964133781, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.SectionDescription (DownloadImageComponent.kt:259)");
            }
            interfaceC3048aMo12172C.mo12271u(1476790962);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            List<AffiliatesSpannableText.InlineContent> listM119443b = description.getAffiliatesSpannableText().m119443b();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            StringBuilder sb4 = new StringBuilder();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (AffiliatesSpannableText.InlineContent inlineContent : listM119443b) {
                if (inlineContent.getAffiliatesText() != null) {
                    sb4.append(inlineContent.getAffiliatesText().getText());
                } else if (inlineContent.getAffiliatesInlineLink() != null) {
                    sb4.append("%@");
                    linkedHashMap.put(inlineContent.getAffiliatesInlineLink().getText(), inlineContent.getAffiliatesInlineLink());
                }
            }
            ArrayList arrayList = new ArrayList();
            interfaceC3048aMo12172C.mo12271u(1476818309);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                final AffiliatesInlineLink affiliatesInlineLink = (AffiliatesInlineLink) entry.getValue();
                interfaceC3048aMo12172C.mo12271u(-998162229);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesInlineLink) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: kk1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40652o0.m122165i0(affiliatesInlineLink, interfaceC53449i1, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSInlineLinkModel(str, true, (Function0) objMo12199O2));
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48469t5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "propertyImageCollectionSectionDescription");
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C18409b0.m45711a(new AbstractC72106j.a(new EGDSInlineLinks(string, "%@", arrayList), 0, EnumC72105i.f289076g, false, (CharSequence) null, 26, (DefaultConstructorMarker) null), modifierM15206a, null, false, interfaceC3048aMo12172C, AbstractC72106j.a.f289092m, 12);
            boolean z14 = ((CharSequence) interfaceC53449i1.getValue()).length() > 0;
            String str2 = (String) interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(1476856721);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: kk1.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40652o0.m122167j0(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C40633f.m122091f(z14, str2, (Function0) objMo12199O3, interfaceC3048aMo12172C, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122169k0(description, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i0 */
    public static final Unit m122165i0(AffiliatesInlineLink affiliatesInlineLink, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = affiliatesInlineLink.getAction().getAffiliatesOutwardLinkAction();
        if (affiliatesOutwardLinkAction != null) {
            C75879b.m237865x1(interfaceC74590v, affiliatesOutwardLinkAction, "Create Link Panel");
        }
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction2 = affiliatesInlineLink.getAction().getAffiliatesOutwardLinkAction();
        String url = affiliatesOutwardLinkAction2 != null ? affiliatesOutwardLinkAction2.getUrl() : null;
        if (url == null) {
            url = "";
        }
        interfaceC53449i1.setValue(url);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m122167j0(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue("");
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m122169k0(AffiliatesDownloadImagesGalleryForm.Description description, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122163h0(description, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m122171l0(@NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1783560586);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1783560586, i15, -1, "com.eg.shareduicomponents.affiliate.downloadImage.SectionHeading (DownloadImageComponent.kt:245)");
            }
            C18465v0.m46468a(title, new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "propertyImageCollectionSectionHeading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kk1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40652o0.m122173m0(title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m122173m0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122171l0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

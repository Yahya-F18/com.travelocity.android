package zp1;

import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.one_design_language.C18503R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsHeading;
import hq1.C32718a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.Uri;
import kotlin.BottomSheetDialogData;
import kotlin.C20490o;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.EnumC43634c;
import md0.bg0;
import md0.h52;
import md0.lp0;
import md0.np0;
import md0.um0;
import nc3.EGDSExpandoListItem;
import nr1.C55918d;
import nr1.EnumC55917c;
import ob3.C57259a;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p307i2.C33519j;
import p396l2.C42769r;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import p813zj.BadgeTrigger;
import p813zj.DialogSpannableList;
import p813zj.LoyaltyBadge;
import p813zj.LoyaltyDialogWithTrigger;
import p813zj.LoyaltyEGDSExpandoListItem;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import s72.C68042r;
import tz2.InterfaceC74590v;
import yp1.BadgeDialogContentAttributes;
import yp1.LoyaltyDialogWithTriggerTrackingInfo;
import za3.C87004d;
import zp1.C88137h0;

/* compiled from: LoyaltyDialogWithTrigger.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ah\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\\\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00172!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001c\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0003¢\u0006\u0004\b \u0010!\u001a-\u0010\"\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0003¢\u0006\u0004\b\"\u0010\u001d\u001aC\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b&\u0010'\u001aj\u0010-\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u00172!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00042\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b-\u0010.\u001a#\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0004\b1\u00102\u001a5\u00107\u001a\u00020\t2\u0006\u00104\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0004\b7\u00108\u001a!\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\b\u0010,\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0004\b;\u0010<\u001a+\u0010@\u001a\u00020\t2\u0006\u0010>\u001a\u00020=2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010?\u001a\u00020\u000fH\u0003¢\u0006\u0004\b@\u0010A\u001a!\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\b\u0010,\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0004\bD\u0010E\u001a;\u0010L\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010G\u001a\u00020F2\b\b\u0002\u0010H\u001a\u00020\u00052\b\b\u0002\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020IH\u0002¢\u0006\u0004\bL\u0010M\u001a!\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020Q0O0NH\u0003¢\u0006\u0004\bR\u0010S\u001a\u0013\u0010U\u001a\u00020T*\u000205H\u0002¢\u0006\u0004\bU\u0010V\u001aC\u0010[\u001a\u00020\t2\u0006\u0010X\u001a\u00020W2\u0006\u0010Z\u001a\u00020Y2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b[\u0010\\¨\u0006b²\u0006\f\u0010\u001f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010]\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010^\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010`\u001a\u00020_8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010a\u001a\u00020P8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzj/e2;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "target", "", "learnMoreClicked", "Lmd0/lp0;", "sheetType", "Lyp1/b;", Constants.TRACKING_INFO, "", "isSaveYourWayModule", "m0", "(Lzj/e2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lmd0/lp0;Lyp1/b;ZLandroidx/compose/runtime/a;II)V", "Lld3/c;", "windowSize", "G0", "(Lld3/c;Lzj/e2;)Lmd0/lp0;", "Lkotlin/Function0;", "onDismiss", "y0", "(Lzj/e2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyp1/b;ZLandroidx/compose/runtime/a;II)V", "content", "N", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcd3/c;", "sheetSize", "Q", "(Lcd3/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h0", "Lzj/e2$r;", "trigger", "openDialog", "T", "(Lzj/e2$r;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lyp1/b;ZLandroidx/compose/runtime/a;II)V", "Lzj/e2$g;", "dialogBody", "closeDialog", "Lyp1/a;", "badgeDialogContentAttributes", "E", "(Lzj/e2$g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyp1/a;Lyp1/b;ZLandroidx/compose/runtime/a;II)V", "Lzj/e2$o;", "section", "I", "(Lzj/e2$o;Lyp1/a;Landroidx/compose/runtime/a;II)V", "Lzj/e2$f;", "contentItem", "Lmd0/bg0;", "contentAlignment", "K", "(Lzj/e2$f;Landroidx/compose/ui/Modifier;Lmd0/bg0;Lyp1/a;Landroidx/compose/runtime/a;II)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "v0", "(Lke/c2;Lyp1/a;Landroidx/compose/runtime/a;I)V", "Lzj/v1;", "badge", "isShimmerEnabled", "k0", "(Lzj/v1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lzj/y2;", "it", "b0", "(Lzj/y2;Lyp1/a;Landroidx/compose/runtime/a;I)V", "", "angle", PillElement.JSON_PROPERTY_LABEL, "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "delay", "I0", "(Landroidx/compose/ui/Modifier;DLjava/lang/String;II)Landroidx/compose/ui/Modifier;", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/Color;", "H0", "(Landroidx/compose/runtime/a;I)[Lkotlin/Pair;", "Li2/j;", "K0", "(Lmd0/bg0;)I", "Lke/w3;", "button", "Ltz2/v;", "tracking", "Y", "(Lke/w3;Ltz2/v;Lkotlin/jvm/functions/Function0;Lyp1/b;ZLandroidx/compose/runtime/a;II)V", "dialogVisible", "expand", "Ll2/r;", "targetSize", "animatedValue", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zp1.h0 */
/* loaded from: classes18.dex */
public final class C88137h0 {

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyDialogWithTrigger.Section f364652d;

        /* renamed from: e */
        public final /* synthetic */ BadgeDialogContentAttributes f364653e;

        public a(LoyaltyDialogWithTrigger.Section section, BadgeDialogContentAttributes badgeDialogContentAttributes) {
            this.f364652d = section;
            this.f364653e = badgeDialogContentAttributes;
        }

        /* renamed from: a */
        public final void m277407a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(532029096, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.BadgeDialogContent.<anonymous>.<anonymous>.<anonymous> (LoyaltyDialogWithTrigger.kt:411)");
            }
            C88137h0.m277334I(this.f364652d, this.f364653e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m277407a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zp1.h0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyDialogWithTrigger.Section f364654d;

        /* renamed from: e */
        public final /* synthetic */ BadgeDialogContentAttributes f364655e;

        public b(LoyaltyDialogWithTrigger.Section section, BadgeDialogContentAttributes badgeDialogContentAttributes) {
            this.f364654d = section;
            this.f364655e = badgeDialogContentAttributes;
        }

        /* renamed from: a */
        public final void m277408a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM7352o;
            InterfaceC3070c.b bVarM12804g;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1675299015, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.BadgeDialogSection.<anonymous> (LoyaltyDialogWithTrigger.kt:448)");
            }
            LoyaltyDialogWithTrigger.Section section = this.f364654d;
            BadgeDialogContentAttributes badgeDialogContentAttributes = this.f364655e;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            LoyaltyDialogWithTrigger.DialogImage dialogImage = section.getDialogImage();
            LoyaltyDialogWithTrigger.DialogImage dialogImage2 = null;
            if (dialogImage == null || dialogImage.getPosition() != h52.f192126h) {
                dialogImage = null;
            }
            interfaceC3048a.mo12271u(630774749);
            if (dialogImage != null) {
                C88137h0.m277398v0(dialogImage.getImage().getImage(), badgeDialogContentAttributes, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            float fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, fM48144E5, 0.0f, 0.0f, 13, null);
            if (badgeDialogContentAttributes == null || (modifierM7352o = badgeDialogContentAttributes.getColumnModifier()) == null) {
                modifierM7352o = C1998d1.m7352o(companion, fM48144E5, 0.0f, fM48144E5, fM48144E5, 2, null);
            }
            if (badgeDialogContentAttributes == null || (bVarM12804g = badgeDialogContentAttributes.getHorizontalContentAlignment()) == null) {
                bVarM12804g = companion2.m12804g();
            }
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048a.mo12271u(1640731170);
            Iterator<T> it4 = section.m275157b().iterator();
            while (it4.hasNext()) {
                C88137h0.m277338K((LoyaltyDialogWithTrigger.Content) it4.next(), modifierM7352o2, section.getContentAlignment(), badgeDialogContentAttributes, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            LoyaltyDialogWithTrigger.DialogImage dialogImage3 = section.getDialogImage();
            if (dialogImage3 != null && dialogImage3.getPosition() == h52.f192125g) {
                dialogImage2 = dialogImage3;
            }
            interfaceC3048a.mo12271u(630811397);
            if (dialogImage2 != null) {
                C88137h0.m277398v0(dialogImage2.getImage().getImage(), badgeDialogContentAttributes, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m277408a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.h0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f364656d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f364657e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f364658f;

        /* compiled from: LoyaltyDialogWithTrigger.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zp1.h0$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f364659d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f364660e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C2738f2 c2738f2) {
                this.f364659d = function2;
                this.f364660e = c2738f2;
            }

            /* renamed from: a */
            public final void m277410a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-795491592, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.BottomSheetWrapper.<anonymous>.<anonymous> (LoyaltyDialogWithTrigger.kt:275)");
                }
                C87004d.m273024e(new AbstractC7990d.b(null, null, true, this.f364659d, 3, null), C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyDialogBottomSheet"), this.f364660e, true, false, false, null, interfaceC3048a, AbstractC7990d.b.f41029f | 27696 | (C2738f2.f14586e << 6), 96);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m277410a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, C2738f2 c2738f2) {
            this.f364656d = function0;
            this.f364657e = function2;
            this.f364658f = c2738f2;
        }

        /* renamed from: a */
        public final void m277409a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(558109506, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.BottomSheetWrapper.<anonymous> (LoyaltyDialogWithTrigger.kt:271)");
            }
            C20490o.m59771e(new BottomSheetDialogData(this.f364656d, C76975c.m241308e(-795491592, true, new a(this.f364657e, this.f364658f), interfaceC3048a, 54), 0, 4, null), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m277409a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.h0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyEGDSExpandoListItem f364661d;

        public d(LoyaltyEGDSExpandoListItem loyaltyEGDSExpandoListItem) {
            this.f364661d = loyaltyEGDSExpandoListItem;
        }

        /* renamed from: a */
        public final void m277411a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsExpandoListItemFragment egdsExpandoListItemFragment;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1114581451, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.ExpandoList.<anonymous> (LoyaltyDialogWithTrigger.kt:607)");
            }
            LoyaltyEGDSExpandoListItem.ExpandoListItem expandoListItem = this.f364661d.getExpandoListItem();
            C62931l.m195906b(null, new EgdsHeading(String.valueOf((expandoListItem == null || (egdsExpandoListItemFragment = expandoListItem.getEgdsExpandoListItemFragment()) == null) ? null : egdsExpandoListItemFragment.getExpandedLabel()), null), null, um0.f202305l, 0, interfaceC3048a, 3072, 21);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m277411a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zp1.h0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyEGDSExpandoListItem f364662d;

        /* renamed from: e */
        public final /* synthetic */ BadgeDialogContentAttributes f364663e;

        public e(LoyaltyEGDSExpandoListItem loyaltyEGDSExpandoListItem, BadgeDialogContentAttributes badgeDialogContentAttributes) {
            this.f364662d = loyaltyEGDSExpandoListItem;
            this.f364663e = badgeDialogContentAttributes;
        }

        /* renamed from: h */
        public static final Unit m277413h(UiLinkAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m277414g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(556597388, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.ExpandoList.<anonymous> (LoyaltyDialogWithTrigger.kt:617)");
            }
            LoyaltyEGDSExpandoListItem.LoyaltyDialogContents loyaltyDialogContents = this.f364662d.getLoyaltyDialogContents();
            DialogSpannableList dialogSpannableList = loyaltyDialogContents != null ? loyaltyDialogContents.getDialogSpannableList() : null;
            if (dialogSpannableList != null) {
                BadgeDialogContentAttributes badgeDialogContentAttributes = this.f364663e;
                boolean hasExpandoIndentationSpacing = badgeDialogContentAttributes != null ? badgeDialogContentAttributes.getHasExpandoIndentationSpacing() : true;
                interfaceC3048a.mo12271u(577490829);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: zp1.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C88137h0.e.m277413h((UiLinkAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C88124b.m277311b(null, dialogSpannableList, hasExpandoIndentationSpacing, (Function1) objMo12199O, interfaceC3048a, 3072, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m277414g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.h0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyDialogWithTrigger f364664d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f364665e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f364666f;

        /* JADX WARN: Multi-variable type inference failed */
        public f(LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f364664d = loyaltyDialogWithTrigger;
            this.f364665e = function0;
            this.f364666f = function1;
        }

        /* renamed from: a */
        public final void m277415a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1109645353, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.LoyaltyDialogWithTrigger.<anonymous> (LoyaltyDialogWithTrigger.kt:136)");
            }
            C88137h0.m277326E(this.f364664d.getDialogBody(), this.f364665e, this.f364666f, null, null, false, interfaceC3048a, 48, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m277415a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.h0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyDialogWithTrigger f364667d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f364668e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f364669f;

        /* JADX WARN: Multi-variable type inference failed */
        public g(LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f364667d = loyaltyDialogWithTrigger;
            this.f364668e = function0;
            this.f364669f = function1;
        }

        /* renamed from: a */
        public final void m277416a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-286681579, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.LoyaltyDialogWithTrigger.<anonymous> (LoyaltyDialogWithTrigger.kt:145)");
            }
            C88137h0.m277326E(this.f364667d.getDialogBody(), this.f364668e, this.f364669f, null, null, false, interfaceC3048a, 48, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m277416a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zp1.h0$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f364670d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyDialogWithTriggerTrackingInfo f364671e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f364672f;

        /* renamed from: g */
        public final /* synthetic */ LoyaltyDialogWithTrigger f364673g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f364674h;

        /* renamed from: i */
        public final /* synthetic */ BadgeDialogContentAttributes f364675i;

        /* renamed from: j */
        public final /* synthetic */ boolean f364676j;

        /* compiled from: LoyaltyDialogWithTrigger.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zp1.h0$h$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LoyaltyDialogWithTrigger f364677d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f364678e;

            /* renamed from: f */
            public final /* synthetic */ Function1<String, Unit> f364679f;

            /* renamed from: g */
            public final /* synthetic */ BadgeDialogContentAttributes f364680g;

            /* renamed from: h */
            public final /* synthetic */ LoyaltyDialogWithTriggerTrackingInfo f364681h;

            /* renamed from: i */
            public final /* synthetic */ boolean f364682i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Function0<Unit> function0, Function1<? super String, Unit> function1, BadgeDialogContentAttributes badgeDialogContentAttributes, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, boolean z14) {
                this.f364677d = loyaltyDialogWithTrigger;
                this.f364678e = function0;
                this.f364679f = function1;
                this.f364680g = badgeDialogContentAttributes;
                this.f364681h = loyaltyDialogWithTriggerTrackingInfo;
                this.f364682i = z14;
            }

            /* renamed from: a */
            public final void m277420a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-602862650, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.ShowFullScreenSheet.<anonymous>.<anonymous> (LoyaltyDialogWithTrigger.kt:229)");
                }
                C88137h0.m277326E(this.f364677d.getDialogBody(), this.f364678e, this.f364679f, this.f364680g, this.f364681h, this.f364682i, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m277420a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function0<Unit> function0, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, InterfaceC74590v interfaceC74590v, LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Function1<? super String, Unit> function1, BadgeDialogContentAttributes badgeDialogContentAttributes, boolean z14) {
            this.f364670d = function0;
            this.f364671e = loyaltyDialogWithTriggerTrackingInfo;
            this.f364672f = interfaceC74590v;
            this.f364673g = loyaltyDialogWithTrigger;
            this.f364674h = function1;
            this.f364675i = badgeDialogContentAttributes;
            this.f364676j = z14;
        }

        /* renamed from: h */
        public static final Unit m277418h(Function0 function0, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, InterfaceC74590v interfaceC74590v) {
            function0.invoke();
            if (loyaltyDialogWithTriggerTrackingInfo != null) {
                InterfaceC74590v.a.m234668b(interfaceC74590v, C55918d.m174480a(EnumC55917c.f221888f, loyaltyDialogWithTriggerTrackingInfo), null, 2, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m277419g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(99652054, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.ShowFullScreenSheet.<anonymous> (LoyaltyDialogWithTrigger.kt:227)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-602862650, true, new a(this.f364673g, this.f364670d, this.f364674h, this.f364675i, this.f364671e, this.f364676j), interfaceC3048a, 54);
            interfaceC3048a.mo12271u(-2093774324);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f364670d) | interfaceC3048a.mo12268t(this.f364671e) | interfaceC3048a.mo12203Q(this.f364672f);
            final Function0<Unit> function0 = this.f364670d;
            final LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo = this.f364671e;
            final InterfaceC74590v interfaceC74590v = this.f364672f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zp1.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88137h0.h.m277418h(function0, loyaltyDialogWithTriggerTrackingInfo, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C88137h0.m277370h0(interfaceC76973aM241308e, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m277419g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.h0$i */
    public /* synthetic */ class i {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364683a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f364684b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f364685c;

        static {
            int[] iArr = new int[lp0.values().length];
            try {
                iArr[lp0.f195140g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[lp0.f195141h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[lp0.f195142i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f364683a = iArr;
            int[] iArr2 = new int[EnumC43634c.values().length];
            try {
                iArr2[EnumC43634c.f174739e.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC43634c.f174738d.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC43634c.f174740f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f364684b = iArr2;
            int[] iArr3 = new int[bg0.values().length];
            try {
                iArr3[bg0.f188522g.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[bg0.f188523h.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f364685c = iArr3;
        }
    }

    /* compiled from: LoyaltyDialogWithTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zp1.h0$j */
    public static final class j implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ double f364686d;

        /* renamed from: e */
        public final /* synthetic */ int f364687e;

        /* renamed from: f */
        public final /* synthetic */ int f364688f;

        /* renamed from: g */
        public final /* synthetic */ String f364689g;

        public j(double d14, int i14, int i15, String str) {
            this.f364686d = d14;
            this.f364687e = i14;
            this.f364688f = i15;
            this.f364689g = str;
        }

        /* renamed from: i */
        private static final long m277423i(InterfaceC53449i1<C42769r> interfaceC53449i1) {
            return interfaceC53449i1.getValue().getPackedValue();
        }

        /* renamed from: k */
        private static final void m277424k(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
            interfaceC53449i1.setValue(C42769r.m134841b(j14));
        }

        /* renamed from: m */
        public static final float m277425m(InterfaceC53426d3<Float> interfaceC53426d3) {
            return interfaceC53426d3.getValue().floatValue();
        }

        /* renamed from: n */
        public static final Unit m277426n(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m277424k(interfaceC53449i1, it.mo14052b());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m277427r(AbstractC3154b0 abstractC3154b0, InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            drawWithContent.mo77875z0();
            InterfaceC26244f.m77878K0(drawWithContent, abstractC3154b0, 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m277428h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1327701808);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1327701808, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.shimmer.<anonymous> (LoyaltyDialogWithTrigger.kt:639)");
            }
            interfaceC3048a.mo12271u(1350495234);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            double radians = (float) Math.toRadians(this.f364686d);
            float fM134846g = C42769r.m134846g(m277423i(interfaceC53449i1)) + (C42769r.m134845f(m277423i(interfaceC53449i1)) * ((float) Math.tan(radians)));
            float f14 = 2;
            InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(C42769r.m134846g(m277423i(interfaceC53449i1)) + (f14 * fM134846g), C76914j.m240973m(this.f364687e, this.f364688f, C76927m0.m241043e()), 0.0f, this.f364689g, null, interfaceC3048a, 0, 20);
            float f15 = fM134846g / f14;
            float fSin = ((float) Math.sin(radians)) * f15;
            float fCos = f15 * ((float) Math.cos(radians));
            float fM277425m = m277425m(interfaceC53426d3M240890d) - fM134846g;
            AbstractC3154b0.Companion companion2 = AbstractC3154b0.INSTANCE;
            Pair[] pairArrM277333H0 = C88137h0.m277333H0(interfaceC3048a, 0);
            final AbstractC3154b0 abstractC3154b0M13219h = AbstractC3154b0.Companion.m13219h(companion2, (Pair[]) Arrays.copyOf(pairArrM277333H0, pairArrM277333H0.length), C21062h.m61909a(fM277425m - fSin, fM277425m - fCos), C21062h.m61909a(fSin + fM277425m, fM277425m + fCos), 0, 8, null);
            interfaceC3048a.mo12271u(1350521893);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zp1.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88137h0.j.m277426n(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(1350524154);
            boolean zMo12268t = interfaceC3048a.mo12268t(abstractC3154b0M13219h);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: zp1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88137h0.j.m277427r(abstractC3154b0M13219h, (InterfaceC26241c) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM12849d = C3082j.m12849d(modifierM14150a, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12849d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m277428h(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0180  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277326E(final p813zj.LoyaltyDialogWithTrigger.DialogBody r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r37, yp1.BadgeDialogContentAttributes r38, yp1.LoyaltyDialogWithTriggerTrackingInfo r39, boolean r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277326E(zj.e2$g, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, yp1.a, yp1.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m277328F(InterfaceC74590v interfaceC74590v, LoyaltyDialogWithTrigger.DialogBody dialogBody) {
        LoyaltyDialogWithTrigger.DialogImpressionAnalytics dialogImpressionAnalytics = dialogBody.getDialogImpressionAnalytics();
        C68042r.m213549l(interfaceC74590v, dialogImpressionAnalytics != null ? dialogImpressionAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m277330G(InterfaceC74590v interfaceC74590v, LoyaltyDialogWithTrigger.AdditionalLink additionalLink, Function0 function0, Function1 function1) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        String value;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Analytics analytics;
        LoyaltyDialogWithTrigger.Action action = additionalLink.getAction();
        C68042r.m213549l(interfaceC74590v, (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (analytics = uiLinkAction2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        function0.invoke();
        LoyaltyDialogWithTrigger.Action action2 = additionalLink.getAction();
        if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null && (value = uri.getValue()) != null) {
            function1.invoke(value);
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: G0 */
    public static final lp0 m277331G0(@NotNull EnumC43634c windowSize, @NotNull LoyaltyDialogWithTrigger data) {
        Object next;
        lp0 sheetType;
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        Intrinsics.checkNotNullParameter(data, "data");
        int i14 = i.f364684b[windowSize.ordinal()];
        np0 np0Var = (i14 == 1 || i14 == 2) ? np0.f196518i : i14 != 3 ? np0.f196516g : np0.f196517h;
        List<LoyaltyDialogWithTrigger.DialogDisplayType> listM275114b = data.m275114b();
        if (listM275114b != null) {
            Iterator<T> it = listM275114b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((LoyaltyDialogWithTrigger.DialogDisplayType) next).getViewSize() == np0Var) {
                    break;
                }
            }
            LoyaltyDialogWithTrigger.DialogDisplayType dialogDisplayType = (LoyaltyDialogWithTrigger.DialogDisplayType) next;
            if (dialogDisplayType != null && (sheetType = dialogDisplayType.getSheetType()) != null) {
                return sheetType;
            }
        }
        return lp0.f195140g;
    }

    /* renamed from: H */
    public static final Unit m277332H(LoyaltyDialogWithTrigger.DialogBody dialogBody, Function0 function0, Function1 function1, BadgeDialogContentAttributes badgeDialogContentAttributes, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m277326E(dialogBody, function0, function1, badgeDialogContentAttributes, loyaltyDialogWithTriggerTrackingInfo, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Pair<Float, Color>[] m277333H0(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(275901180);
        if (C3049b.m12463J()) {
            C3049b.m12472S(275901180, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.getColorStops (LoyaltyDialogWithTrigger.kt:675)");
        }
        TypedArray typedArrayM178520a = C57259a.m178520a(C18503R.array.shimmer__gradient_colors, interfaceC3048a, 0);
        TypedArray typedArrayM178520a2 = C57259a.m178520a(C18503R.array.shimmer__gradient_stops, interfaceC3048a, 0);
        int length = typedArrayM178520a.length();
        Pair<Float, Color>[] pairArr = new Pair[length];
        for (int i15 = 0; i15 < length; i15++) {
            pairArr[i15] = TuplesKt.m122991a(Float.valueOf(typedArrayM178520a2.getFloat(i15, 0.0f)), Color.m13116j(ColorKt.Color(typedArrayM178520a.getColor(i15, 0))));
        }
        typedArrayM178520a.recycle();
        typedArrayM178520a2.recycle();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277334I(final p813zj.LoyaltyDialogWithTrigger.Section r19, yp1.BadgeDialogContentAttributes r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r19
            r1 = r22
            r2 = r23
            r3 = -829726021(0xffffffffce8b62bb, float:-1.16925171E9)
            r4 = r21
            androidx.compose.runtime.a r15 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r15.mo12203Q(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r20
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r20
            boolean r7 = r15.mo12268t(r6)
            if (r7 == 0) goto L3e
            r7 = 32
            goto L40
        L3e:
            r7 = 16
        L40:
            r4 = r4 | r7
        L41:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L53
            boolean r7 = r15.mo12229d()
            if (r7 != 0) goto L4e
            goto L53
        L4e:
            r15.mo12256p()
            r3 = r6
            goto L93
        L53:
            if (r5 == 0) goto L57
            r5 = 0
            goto L58
        L57:
            r5 = r6
        L58:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L64
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.BadgeDialogSection (LoyaltyDialogWithTrigger.kt:442)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r6, r7)
        L64:
            sb3.c r8 = sb3.EnumC68178c.f272727d
            zp1.h0$b r3 = new zp1.h0$b
            r3.<init>(r0, r5)
            r4 = 54
            r6 = -1675299015(0xffffffff9c24f739, float:-5.4582576E-22)
            r7 = 1
            v0.a r14 = p658v0.C76975c.m241308e(r6, r7, r3, r15, r4)
            r17 = 6
            r18 = 942(0x3ae, float:1.32E-42)
            r4 = 0
            r6 = r5
            r5 = 0
            r3 = r6
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 1
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 1597446(0x186006, float:2.238499E-39)
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L93
            androidx.compose.runtime.C3049b.m12471R()
        L93:
            n0.i2 r4 = r15.mo12181F()
            if (r4 == 0) goto La1
            zp1.r r5 = new zp1.r
            r5.<init>()
            r4.mo12535a(r5)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277334I(zj.e2$o, yp1.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I0 */
    public static final Modifier m277335I0(Modifier modifier, double d14, String str, int i14, int i15) {
        return C3093f.m12880c(modifier, null, new j(d14, i14, i15, str), 1, null);
    }

    /* renamed from: J */
    public static final Unit m277336J(LoyaltyDialogWithTrigger.Section section, BadgeDialogContentAttributes badgeDialogContentAttributes, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277334I(section, badgeDialogContentAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static /* synthetic */ Modifier m277337J0(Modifier modifier, double d14, String str, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d14 = 75.0d;
        }
        double d15 = d14;
        if ((i16 & 2) != 0) {
            str = "Shimmer Animation";
        }
        String str2 = str;
        if ((i16 & 4) != 0) {
            i14 = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        }
        int i17 = i14;
        if ((i16 & 8) != 0) {
            i15 = 100;
        }
        return m277335I0(modifier, d15, str2, i17, i15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0146  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277338K(final p813zj.LoyaltyDialogWithTrigger.Content r21, final androidx.compose.p019ui.Modifier r22, final md0.bg0 r23, yp1.BadgeDialogContentAttributes r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277338K(zj.e2$f, androidx.compose.ui.Modifier, md0.bg0, yp1.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K0 */
    public static final int m277339K0(bg0 bg0Var) {
        int i14 = i.f364685c[bg0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? C33519j.INSTANCE.m99525a() : C33519j.INSTANCE.m99530f() : C33519j.INSTANCE.m99525a();
    }

    /* renamed from: L */
    public static final Unit m277340L(UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m277341M(LoyaltyDialogWithTrigger.Content content, Modifier modifier, bg0 bg0Var, BadgeDialogContentAttributes badgeDialogContentAttributes, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277338K(content, modifier, bg0Var, badgeDialogContentAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277342N(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277342N(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m277343O() {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m277344P(Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277342N(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277345Q(final cd3.EnumC7989c r22, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277345Q(cd3.c, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: R */
    public static final Unit m277346R() {
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m277347S(EnumC7989c enumC7989c, Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277345Q(enumC7989c, function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277348T(final p813zj.LoyaltyDialogWithTrigger.Trigger r33, androidx.compose.p019ui.Modifier r34, final kotlin.jvm.functions.Function0<kotlin.Unit> r35, final yp1.LoyaltyDialogWithTriggerTrackingInfo r36, boolean r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277348T(zj.e2$r, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, yp1.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m277349U(InterfaceC74590v interfaceC74590v, BadgeTrigger badgeTrigger) {
        BadgeTrigger.ImpressionAnalytics impressionAnalytics = badgeTrigger.getImpressionAnalytics();
        C68042r.m213549l(interfaceC74590v, impressionAnalytics != null ? impressionAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m277350V(InterfaceC74590v interfaceC74590v, BadgeTrigger badgeTrigger, Function0 function0) {
        BadgeTrigger.ClickAnalytics clickAnalytics = badgeTrigger.getClickAnalytics();
        C68042r.m213549l(interfaceC74590v, clickAnalytics != null ? clickAnalytics.getClientSideAnalytics() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m277351W(Function0 function0, boolean z14, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        if (z14 && loyaltyDialogWithTriggerTrackingInfo != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C55918d.m174480a(EnumC55917c.f221886d, loyaltyDialogWithTriggerTrackingInfo), null, 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m277352X(LoyaltyDialogWithTrigger.Trigger trigger, Modifier modifier, Function0 function0, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277348T(trigger, modifier, function0, loyaltyDialogWithTriggerTrackingInfo, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277353Y(ke.UiPrimaryButton r23, final tz2.InterfaceC74590v r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, yp1.LoyaltyDialogWithTriggerTrackingInfo r26, boolean r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277353Y(ke.w3, tz2.v, kotlin.jvm.functions.Function0, yp1.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m277354Z(boolean z14, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, Function0 function0, InterfaceC74590v interfaceC74590v) {
        if (z14 && loyaltyDialogWithTriggerTrackingInfo != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C55918d.m174480a(EnumC55917c.f221888f, loyaltyDialogWithTriggerTrackingInfo), null, 2, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m277356a0(UiPrimaryButton uiPrimaryButton, InterfaceC74590v interfaceC74590v, Function0 function0, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m277353Y(uiPrimaryButton, interfaceC74590v, function0, loyaltyDialogWithTriggerTrackingInfo, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m277358b0(final LoyaltyEGDSExpandoListItem loyaltyEGDSExpandoListItem, final BadgeDialogContentAttributes badgeDialogContentAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1134181272);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyEGDSExpandoListItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(badgeDialogContentAttributes) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1134181272, i15, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.ExpandoList (LoyaltyDialogWithTrigger.kt:595)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(274033890);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(loyaltyEGDSExpandoListItem);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zp1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88137h0.m277360c0(loyaltyEGDSExpandoListItem);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 6);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LoyaltyExpandoList");
            boolean zM277362d0 = m277362d0(interfaceC53449i1);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1114581451, true, new d(loyaltyEGDSExpandoListItem), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(556597388, true, new e(loyaltyEGDSExpandoListItem, badgeDialogContentAttributes), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(274071332);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zp1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88137h0.m277366f0(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM277362d0, (Function1) objMo12199O2)), modifierM15206a, false, false, false, interfaceC3048aMo12172C, 432, 24);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zp1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88137h0.m277368g0(loyaltyEGDSExpandoListItem, badgeDialogContentAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final InterfaceC53449i1 m277360c0(LoyaltyEGDSExpandoListItem loyaltyEGDSExpandoListItem) {
        EgdsExpandoListItemFragment egdsExpandoListItemFragment;
        LoyaltyEGDSExpandoListItem.ExpandoListItem expandoListItem = loyaltyEGDSExpandoListItem.getExpandoListItem();
        return C53513x2.m167685f(Boolean.valueOf((expandoListItem == null || (egdsExpandoListItemFragment = expandoListItem.getEgdsExpandoListItemFragment()) == null) ? true : egdsExpandoListItemFragment.getExpanded()), null, 2, null);
    }

    /* renamed from: d0 */
    public static final boolean m277362d0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e0 */
    public static final void m277364e0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: f0 */
    public static final Unit m277366f0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m277364e0(interfaceC53449i1, !m277362d0(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m277368g0(LoyaltyEGDSExpandoListItem loyaltyEGDSExpandoListItem, BadgeDialogContentAttributes badgeDialogContentAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277358b0(loyaltyEGDSExpandoListItem, badgeDialogContentAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277370h0(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277370h0(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i0 */
    public static final Unit m277372i0() {
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m277374j0(Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277370h0(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277376k0(p813zj.LoyaltyBadge r17, androidx.compose.p019ui.Modifier r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277376k0(zj.v1, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l0 */
    public static final Unit m277378l0(LoyaltyBadge loyaltyBadge, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277376k0(loyaltyBadge, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277380m0(@org.jetbrains.annotations.NotNull final p813zj.LoyaltyDialogWithTrigger r19, androidx.compose.p019ui.Modifier r20, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, md0.lp0 r22, yp1.LoyaltyDialogWithTriggerTrackingInfo r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277380m0(zj.e2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, md0.lp0, yp1.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n0 */
    public static final Unit m277382n0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m277384o0(InterfaceC53449i1 interfaceC53449i1) {
        m277394t0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m277386p0(LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Modifier modifier, Function1 function1, lp0 lp0Var, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277380m0(loyaltyDialogWithTrigger, modifier, function1, lp0Var, loyaltyDialogWithTriggerTrackingInfo, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final lp0 m277388q0(C53504v1 c53504v1, LoyaltyDialogWithTrigger loyaltyDialogWithTrigger) {
        return m277331G0((EnumC43634c) c53504v1.m167658g(), loyaltyDialogWithTrigger);
    }

    /* renamed from: r0 */
    public static final lp0 m277390r0(InterfaceC53426d3<? extends lp0> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: s0 */
    public static final boolean m277392s0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t0 */
    public static final void m277394t0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u0 */
    public static final Unit m277396u0(InterfaceC74590v interfaceC74590v, LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, InterfaceC53449i1 interfaceC53449i1) {
        LoyaltyDialogWithTrigger.CloseAnalytics closeAnalytics = loyaltyDialogWithTrigger.getDialogBody().getCloseAnalytics();
        C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
        m277394t0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final void m277398v0(final Image image, final BadgeDialogContentAttributes badgeDialogContentAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC62201c imageContentMode;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1492702733);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(badgeDialogContentAttributes) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1492702733, i15, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.SectionImage (LoyaltyDialogWithTrigger.kt:551)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SectionImage");
            interfaceC3048aMo12172C.mo12271u(-517220477);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zp1.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88137h0.m277400w0(image, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            EnumC62199a enumC62199aM96930d = C32718a.m96930d(image.m120540d(), EnumC62199a.f247568e);
            if (badgeDialogContentAttributes == null || (imageContentMode = badgeDialogContentAttributes.getImageContentMode()) == null) {
                imageContentMode = EnumC62201c.f247587e;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, modifierM241495c, null, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), enumC62199aM96930d, null, imageContentMode, 0, false, null, null, null, null, interfaceC3048a2, 0, 0, 8100);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zp1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88137h0.m277402x0(image, badgeDialogContentAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w0 */
    public static final Unit m277400w0(Image image, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, image.m120541e());
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m277402x0(Image image, BadgeDialogContentAttributes badgeDialogContentAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277398v0(image, badgeDialogContentAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277404y0(final p813zj.LoyaltyDialogWithTrigger r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, final yp1.LoyaltyDialogWithTriggerTrackingInfo r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zp1.C88137h0.m277404y0(zj.e2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, yp1.b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z0 */
    public static final Unit m277406z0(LoyaltyDialogWithTrigger loyaltyDialogWithTrigger, Function0 function0, Function1 function1, LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277404y0(loyaltyDialogWithTrigger, function0, function1, loyaltyDialogWithTriggerTrackingInfo, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

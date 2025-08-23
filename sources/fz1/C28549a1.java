package fz1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.destination.C9142R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import du3.C23268a;
import ez1.MenuItemContent;
import ez1.PersonalWishlist;
import ez1.PersonalWishlistAction;
import ez1.PersonalWishlistLink;
import ez1.UserActionItem;
import ez1.UserCardAction;
import ez1.WishListCards;
import fz1.C28549a1;
import gb3.C29275d;
import ge.EgdsHeading;
import hz1.C33411b;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import md0.ContextInput;
import md0.um0;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import nd3.EGDSToolBarActionItem;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.WishlistToast;
import p396l2.C42769r;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DeleteDestinationFromWishlistMutation;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qq1.C62931l;
import s72.C68036l;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: WishlistDestinationEntryPointComponents.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aG\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u009a\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aC\u0010\u001f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\tH\u0001¢\u0006\u0004\b\"\u0010#\u001a-\u0010%\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010$\u001a\u00020\tH\u0001¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\tH\u0001¢\u0006\u0004\b(\u0010)\u001ac\u0010.\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010+\u001a\u00020*2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b.\u0010/\u001a\u001f\u00101\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020\tH\u0001¢\u0006\u0004\b1\u0010)\u001a\u001f\u00103\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00102\u001a\u00020\tH\u0001¢\u0006\u0004\b3\u0010)\u001a1\u00106\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0001¢\u0006\u0004\b6\u00107\u001aa\u0010:\u001a\u00020\n2\u0006\u0010\u0003\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010+\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\b\u00109\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b:\u0010;\u001a]\u0010?\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010>\u001a\u00020=2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\b\u00109\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b?\u0010@\u001a5\u0010D\u001a\u00020\n2\u0006\u0010A\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\u0006\u0010>\u001a\u00020=2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0001¢\u0006\u0004\bD\u0010E\u001a%\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0001¢\u0006\u0004\bF\u0010G\u001a9\u0010L\u001a\u00020\n2\u0010\u0010J\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010I\u0018\u00010H2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0\u0019H\u0007¢\u0006\u0004\bL\u0010M\u001a)\u0010P\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010I2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010O\u001a\u00020NH\u0003¢\u0006\u0004\bP\u0010Q\u001a%\u0010U\u001a\u00020\u0000*\u00020\u00002\u0006\u0010R\u001a\u00020*2\b\b\u0002\u0010T\u001a\u00020SH\u0001¢\u0006\u0004\bU\u0010V¨\u0006Z²\u0006\u000e\u0010X\u001a\u00020W8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Y\u001a\u00020W8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lez1/e;", "data", "Ltz2/v;", "tracking", "Lly1/f0;", "externalAnalyticsData", "Lkotlin/Function1;", "", "", "onClickAddDestination", "x0", "(Landroidx/compose/ui/Modifier;Lez1/e;Ltz2/v;Lly1/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lez1/k;", "Ldn/g9;", "Lkotlin/ParameterName;", "name", "wishlistToast", "onDeleteDestinationSuccess", "Lhz1/b;", "deleteMutationViewModel", "onClickCard", "deletedPlaceId", "Lkotlin/Function0;", "onLoadingMutation", "q0", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lhz1/b;Lly1/f0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lez1/g;", "onBackButton", "A0", "(Lez1/g;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", NotificationMessage.NOTIF_KEY_SUB_TITLE, "S", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "addDestinationText", "K", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "heading", "U", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "isMenuEnabled", "onClick", "onDelete", "g0", "(Lez1/k;Lly1/f0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "title", "O", "imageUrl", "Q", "textButton", "onClickSeeAll", "J0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lez1/i;", "dataPlaceId", "F0", "(Lez1/i;Ltz2/v;Lly1/f0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lez1/d;", "Lcq1/j;", "bottomSheetDialogHelper", "M0", "(Lez1/d;Ltz2/v;Lly1/f0;Lcq1/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "menuText", "Landroidx/compose/material/f2;", "state", "b0", "(Ljava/lang/String;Landroidx/compose/material/f2;Lcq1/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "d0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "Lwm/b$b;", "mutationState", "onRefresh", "W", "(Luz2/d;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/h3;", "snackbarState", "Z", "(Lwm/b$b;Ltz2/v;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "enabled", "", "disabledOpacity", "O0", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz1.a1 */
/* loaded from: classes18.dex */
public final class C28549a1 {

    /* compiled from: WishlistDestinationEntryPointComponents.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDestinationEntryPointComponentsKt$ShowSnackBarMutation$1$1", m123675f = "WishlistDestinationEntryPointComponents.kt", m123676l = {605}, m123677m = "invokeSuspend")
    /* renamed from: fz1.a1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105999d;

        /* renamed from: e */
        public final /* synthetic */ DeleteDestinationFromWishlistMutation.Data f106000e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f106001f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f106002g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DeleteDestinationFromWishlistMutation.Data data, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f106000e = data;
            this.f106001f = c2749h3;
            this.f106002g = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f106000e, this.f106001f, this.f106002g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist;
            DeleteDestinationFromWishlistMutation.Toast toast;
            WishlistToast wishlistToast;
            DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist2;
            DeleteDestinationFromWishlistMutation.Impression impression;
            ClientSideAnalytics clientSideAnalytics;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f105999d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                DeleteDestinationFromWishlistMutation.Data data = this.f106000e;
                if (data != null && (deleteDestinationFromWishlist2 = data.getDeleteDestinationFromWishlist()) != null && (impression = deleteDestinationFromWishlist2.getImpression()) != null && (clientSideAnalytics = impression.getClientSideAnalytics()) != null) {
                    C45622e0.m143643B1(this.f106002g, clientSideAnalytics);
                }
                C2749h3 c2749h3 = this.f106001f;
                DeleteDestinationFromWishlistMutation.Data data2 = this.f106000e;
                String text = (data2 == null || (deleteDestinationFromWishlist = data2.getDeleteDestinationFromWishlist()) == null || (toast = deleteDestinationFromWishlist.getToast()) == null || (wishlistToast = toast.getWishlistToast()) == null) ? null : wishlistToast.getText();
                if (text == null) {
                    text = "";
                }
                this.f105999d = 1;
                if (C2749h3.m10859e(c2749h3, text, null, null, this, 6, null) == objM68194g) {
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

    /* compiled from: WishlistDestinationEntryPointComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fz1.a1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f106003d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f106004e;

        public b(String str, Function0<Unit> function0) {
            this.f106003d = str;
            this.f106004e = function0;
        }

        /* renamed from: a */
        public final void m85116a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-390825354, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDeleteMenu.<anonymous> (WishlistDestinationEntryPointComponents.kt:499)");
            }
            C28549a1.m85071d0(this.f106003d, this.f106004e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85116a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistDestinationEntryPointComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fz1.a1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<String> f106005d;

        /* renamed from: e */
        public final /* synthetic */ WishListCards f106006e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f106007f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f106008g;

        /* renamed from: h */
        public final /* synthetic */ boolean f106009h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f106010i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f106011j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Ref.ObjectRef<String> objectRef, WishListCards wishListCards, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, Function0<Unit> function0, Function1<? super String, Unit> function1) {
            this.f106005d = objectRef;
            this.f106006e = wishListCards;
            this.f106007f = interfaceC74590v;
            this.f106008g = externalDestinationAnalyticsData;
            this.f106009h = z14;
            this.f106010i = function0;
            this.f106011j = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h */
        public static final Unit m85118h(Ref.ObjectRef objectRef, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, (String) objectRef.f160328d);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85119g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1877038968, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDestinationCardContent.<anonymous> (WishlistDestinationEntryPointComponents.kt:308)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            final Ref.ObjectRef<String> objectRef = this.f106005d;
            Modifier modifierM241498f = C77028m.m241498f(companion, false, new Function1() { // from class: fz1.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C28549a1.c.m85118h(objectRef, (InterfaceC77038w) obj);
                }
            }, 1, null);
            WishListCards wishListCards = this.f106006e;
            InterfaceC74590v interfaceC74590v = this.f106007f;
            ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f106008g;
            boolean z14 = this.f106009h;
            Function0<Unit> function0 = this.f106010i;
            Function1<String, Unit> function1 = this.f106011j;
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 0.333f, false, 2, null);
            String image = wishListCards.getImage();
            if (image == null) {
                image = "";
            }
            C28549a1.m85054Q(modifierM7538e, image, interfaceC3048a, 0);
            Modifier modifierMo7513c = c2038p1.mo7513c(C2043r1.m7561E(C1998d1.m7348k(InterfaceC2035o1.m7538e(c2038p1, companion, 0.666f, false, 2, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), null, false, 3, null), companion2.m12806i());
            String title = wishListCards.getTitle();
            if (title == null) {
                title = "";
            }
            C28549a1.m85051O(modifierMo7513c, title, interfaceC3048a, 0);
            UserCardAction userActionContent = wishListCards.getUserActionContent();
            interfaceC3048a.mo12271u(-1245216240);
            if (userActionContent != null) {
                C28549a1.m85034F0(userActionContent, interfaceC74590v, externalDestinationAnalyticsData, z14, function0, function1, wishListCards.getPlaceID(), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85119g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistDestinationEntryPointComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fz1.a1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UserCardAction f106012d;

        /* renamed from: e */
        public final /* synthetic */ boolean f106013e;

        public d(UserCardAction userCardAction, boolean z14) {
            this.f106012d = userCardAction;
            this.f106013e = z14;
        }

        /* renamed from: a */
        public final void m85120a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(110689703, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDotsMenu.<anonymous> (WishlistDestinationEntryPointComponents.kt:440)");
            }
            Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String deleteIcon = this.f106012d.getDeleteIcon();
            if (deleteIcon == null) {
                deleteIcon = "";
            }
            C18470y.m46500a(C68036l.m213517a(context, deleteIcon), EnumC59867a.f237977h, C28549a1.m85052O0(Modifier.INSTANCE, this.f106013e, C18525j.f60330a.m48594b(interfaceC3048a, C18525j.f60331b), interfaceC3048a, 6, 0), null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048a, 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85120a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: WishlistDestinationEntryPointComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fz1.a1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MenuItemContent f106014d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f106015e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f106016f;

        /* renamed from: g */
        public final /* synthetic */ ExternalDestinationAnalyticsData f106017g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f106018h;

        /* renamed from: i */
        public final /* synthetic */ String f106019i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f106020j;

        /* JADX WARN: Multi-variable type inference failed */
        public e(MenuItemContent menuItemContent, C20475j c20475j, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1<? super String, Unit> function1, String str, Function0<Unit> function0) {
            this.f106014d = menuItemContent;
            this.f106015e = c20475j;
            this.f106016f = interfaceC74590v;
            this.f106017g = externalDestinationAnalyticsData;
            this.f106018h = function1;
            this.f106019i = str;
            this.f106020j = function0;
        }

        /* renamed from: h */
        public static final Unit m85122h(MenuItemContent menuItemContent, Function1 function1, String str, Function0 function0, C20475j c20475j, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
            DestinationRecommendationAnalytics bottomMenuAnalytics = menuItemContent.getBottomMenuAnalytics();
            if (bottomMenuAnalytics != null) {
                C45622e0.m143640A1(interfaceC74590v, bottomMenuAnalytics, externalDestinationAnalyticsData);
            }
            function1.invoke(str);
            function0.invoke();
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85123g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-302289841, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.handleWishlistDeleteMenu.<anonymous> (WishlistDestinationEntryPointComponents.kt:464)");
            }
            String bottomMenuText = this.f106014d.getBottomMenuText();
            if (bottomMenuText == null) {
                bottomMenuText = "";
            }
            String str = bottomMenuText;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
            C20475j c20475j = this.f106015e;
            interfaceC3048a.mo12271u(-143066751);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f106014d) | interfaceC3048a.mo12203Q(this.f106016f) | interfaceC3048a.mo12268t(this.f106017g) | interfaceC3048a.mo12268t(this.f106018h) | interfaceC3048a.mo12268t(this.f106019i) | interfaceC3048a.mo12268t(this.f106020j) | interfaceC3048a.mo12203Q(this.f106015e);
            final MenuItemContent menuItemContent = this.f106014d;
            final Function1<String, Unit> function1 = this.f106018h;
            final String str2 = this.f106019i;
            final Function0<Unit> function0 = this.f106020j;
            final C20475j c20475j2 = this.f106015e;
            final InterfaceC74590v interfaceC74590v = this.f106016f;
            final ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f106017g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function02 = new Function0() { // from class: fz1.c1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28549a1.e.m85122h(menuItemContent, function1, str2, function0, c20475j2, interfaceC74590v, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048a.mo12187I(function02);
                objMo12199O = function02;
            }
            interfaceC3048a.mo12262r();
            C28549a1.m85067b0(str, c2738f2M10779j, c20475j, (Function0) objMo12199O, interfaceC3048a, (C2738f2.f14586e << 3) | (C20475j.f70343e << 6));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85123g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.String] */
    /* renamed from: A0 */
    public static final void m85024A0(final PersonalWishlistLink personalWishlistLink, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> onBackButton, @NotNull final Function1<? super String, Unit> onClickAddDestination, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onBackButton, "onBackButton");
        Intrinsics.checkNotNullParameter(onClickAddDestination, "onClickAddDestination");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-604459285);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(personalWishlistLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackButton) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickAddDestination) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-604459285, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDestinationToolbar (WishlistDestinationEntryPointComponents.kt:185)");
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = C71330i.m223057b(C9142R.string.add_destination, interfaceC3048aMo12172C, 0);
            Modifier modifierM241498f = C77028m.m241498f(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "wishlistEntryPointToolbar"), false, new Function1() { // from class: fz1.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C28549a1.m85026B0(objectRef, (InterfaceC77038w) obj);
                }
            }, 1, null);
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            interfaceC3048aMo12172C.mo12271u(652749414);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fz1.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28549a1.m85028C0(tracking, onBackButton);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSToolBarNavigationItem eGDSToolBarNavigationItem = new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O, 14, null);
            Integer numValueOf = Integer.valueOf(C18515R.drawable.icon__add);
            String text = personalWishlistLink != null ? personalWishlistLink.getText() : null;
            if (text == null) {
                text = "";
            }
            String str = text;
            interfaceC3048aMo12172C.mo12271u(652768253);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(personalWishlistLink) | ((i15 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fz1.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28549a1.m85030D0(onClickAddDestination, personalWishlistLink);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, eGDSToolBarNavigationItem, null, C41062e.m123518e(new EGDSToolBarActionItem(null, numValueOf, str, null, null, false, (Function0) objMo12199O2, 57, null)), 4, null), modifierM241498f, null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85032E0(personalWishlistLink, tracking, onBackButton, onClickAddDestination, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B0 */
    public static final Unit m85026B0(Ref.ObjectRef objectRef, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, (String) objectRef.f160328d);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m85028C0(InterfaceC74590v interfaceC74590v, Function0 function0) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "App.Wishlist.SeeAll.Close.Clicked", "App Wishlist SeeAll Close Clicked", vr0.f205000g.getRawValue(), null, 8, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m85030D0(Function1 function1, PersonalWishlistLink personalWishlistLink) {
        PersonalWishlistAction action;
        String resource = (personalWishlistLink == null || (action = personalWishlistLink.getAction()) == null) ? null : action.getResource();
        if (resource == null) {
            resource = "";
        }
        function1.invoke(resource);
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m85032E0(PersonalWishlistLink personalWishlistLink, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85024A0(personalWishlistLink, interfaceC74590v, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016a  */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85034F0(@org.jetbrains.annotations.NotNull final ez1.UserCardAction r17, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r18, final ly1.ExternalDestinationAnalyticsData r19, final boolean r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, final java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28549a1.m85034F0(ez1.i, tz2.v, ly1.f0, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G0 */
    public static final Unit m85036G0(String str) {
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m85038H0(UserCardAction userCardAction, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C20475j c20475j, Function0 function0, Function1 function1, String str) {
        DestinationRecommendationAnalytics deleteDotsAnalytics = userCardAction.getDeleteDotsAnalytics();
        if (deleteDotsAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, deleteDotsAnalytics, externalDestinationAnalyticsData);
        }
        List<UserActionItem> listM77456a = userCardAction.m77456a();
        if (listM77456a != null) {
            Iterator<T> it = listM77456a.iterator();
            while (it.hasNext()) {
                MenuItemContent bottomMenuContent = ((UserActionItem) it.next()).getBottomMenuContent();
                InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                ExternalDestinationAnalyticsData externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                C20475j c20475j2 = c20475j;
                Function0 function02 = function0;
                Function1 function12 = function1;
                String str2 = str;
                if (bottomMenuContent != null) {
                    m85048M0(bottomMenuContent, interfaceC74590v2, externalDestinationAnalyticsData2, c20475j2, function02, function12, str2);
                }
                interfaceC74590v = interfaceC74590v2;
                externalDestinationAnalyticsData = externalDestinationAnalyticsData2;
                c20475j = c20475j2;
                function0 = function02;
                function1 = function12;
                str = str2;
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final Unit m85040I0(UserCardAction userCardAction, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, Function0 function0, Function1 function1, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85034F0(userCardAction, interfaceC74590v, externalDestinationAnalyticsData, z14, function0, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85042J0(final java.lang.String r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28549a1.m85042J0(java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final void m85043K(@NotNull final Modifier modifier, @NotNull final Function0<Unit> onClickAddDestination, @NotNull String addDestinationText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClickAddDestination, "onClickAddDestination");
        Intrinsics.checkNotNullParameter(addDestinationText, "addDestinationText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(330406502);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickAddDestination) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(addDestinationText) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = addDestinationText;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(330406502, i16, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.AddDestinationText (WishlistDestinationEntryPointComponents.kt:236)");
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(addDestinationText, EnumC72105i.f289075f, false, false, 0.0f, 0, null, 124, null);
            str = addDestinationText;
            Modifier modifierM7561E = C2043r1.m7561E(modifier, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(1473713607);
            int i17 = i16 & 112;
            boolean z14 = i17 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fz1.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28549a1.m85045L(onClickAddDestination);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(modifierM7561E, false, null, null, (Function0) objMo12199O, 7, null), "wishlistEntryPointButton");
            interfaceC3048aMo12172C.mo12271u(1473718967);
            boolean z15 = i17 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fz1.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28549a1.m85047M(onClickAddDestination);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O2, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85049N(modifier, onClickAddDestination, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K0 */
    public static final Unit m85044K0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m85045L(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m85046L0(String str, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85042J0(str, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m85047M(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M0 */
    public static final void m85048M0(@NotNull MenuItemContent data, @NotNull InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final C20475j bottomSheetDialogHelper, @NotNull Function0<Unit> onDelete, @NotNull Function1<? super String, Unit> deletedPlaceId, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(deletedPlaceId, "deletedPlaceId");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: fz1.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C28549a1.m85050N0(bottomSheetDialogHelper);
            }
        }, C76975c.m241306c(-302289841, true, new e(data, bottomSheetDialogHelper, tracking, externalDestinationAnalyticsData, deletedPlaceId, str, onDelete)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: N */
    public static final Unit m85049N(Modifier modifier, Function0 function0, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85043K(modifier, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m85050N0(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m85051O(@NotNull final Modifier modifier, @NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-679545308);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(title) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-679545308, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.CardDescription (WishlistDestinationEntryPointComponents.kt:352)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(Modifier.INSTANCE, new EGDSTypographyAttributes(title, null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.h.f208232k << 6), 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85053P(modifier, title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: O0 */
    public static final Modifier m85052O0(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(223874248);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(223874248, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.resolveAlpha (WishlistDestinationEntryPointComponents.kt:612)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: P */
    public static final Unit m85053P(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85051O(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m85054Q(@NotNull final Modifier modifier, @NotNull final String imageUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-536187163);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(imageUrl) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-536187163, i16, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.CardImage (WishlistDestinationEntryPointComponents.kt:371)");
            }
            C18399a0.m45666b(imageUrl.length() == 0 ? new AbstractC62206h.Local(C18376R.drawable.image__missing__fill, false, 2, null) : new AbstractC62206h.Remote(imageUrl, false, null, false, 14, null), modifier, null, null, EnumC62199a.f247571h, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 24576, 0, 8172);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85055R(modifier, imageUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m85055R(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85054Q(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m85056S(@NotNull final String subtitle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1501396619);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(subtitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1501396619, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.Description (WishlistDestinationEntryPointComponents.kt:221)");
            }
            C18465v0.m46468a(subtitle, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85057T(subtitle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m85057T(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85056S(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m85058U(@NotNull final Modifier modifier, @NotNull final String heading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(heading, "heading");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1576322770);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(heading) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1576322770, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.Heading (WishlistDestinationEntryPointComponents.kt:257)");
            }
            C62931l.m195906b(C3519q2.m15206a(modifier, "wishlistEntryPointHeading"), new EgdsHeading(heading, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85059V(modifier, heading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m85059V(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85058U(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85060W(final uz2.AbstractC76863d<p709wm.DeleteDestinationFromWishlistMutation.Data> r14, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28549a1.m85060W(uz2.d, tz2.v, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m85061X() {
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m85062Y(AbstractC76863d abstractC76863d, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85060W(abstractC76863d, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m85063Z(final DeleteDestinationFromWishlistMutation.Data data, final InterfaceC74590v interfaceC74590v, final C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(130927646);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(130927646, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.ShowSnackBarMutation (WishlistDestinationEntryPointComponents.kt:599)");
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-536408390);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(data, c2749h3, interfaceC74590v, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85065a0(data, interfaceC74590v, c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m85065a0(DeleteDestinationFromWishlistMutation.Data data, InterfaceC74590v interfaceC74590v, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85063Z(data, interfaceC74590v, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m85067b0(@NotNull final String menuText, @NotNull C2738f2 state, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final Function0<Unit> onDelete, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2738f2 c2738f2;
        Intrinsics.checkNotNullParameter(menuText, "menuText");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(819408828);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(menuText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDelete) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2738f2 = state;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(819408828, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDeleteMenu (WishlistDestinationEntryPointComponents.kt:491)");
            }
            if (state.m10805e() == EnumC2743g2.Expanded) {
                c2738f2 = state;
                C87004d.m273023d(new AbstractC7990d.c(false, C76975c.m241308e(-390825354, true, new b(menuText, onDelete), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(Modifier.INSTANCE, "wishlistDeleteMenu"), c2738f2, true, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3120 | (C2738f2.f14586e << 6) | ((i15 << 3) & 896), 16);
            } else {
                c2738f2 = state;
                bottomSheetDialogHelper.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C2738f2 c2738f22 = c2738f2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85069c0(menuText, c2738f22, bottomSheetDialogHelper, onDelete, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m85069c0(String str, C2738f2 c2738f2, C20475j c20475j, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85067b0(str, c2738f2, c20475j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m85071d0(@NotNull final String menuText, @NotNull Function0<Unit> onDelete, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(menuText, "menuText");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(928772311);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(menuText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDelete) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDelete;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(928772311, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDeleteMenuContent (WishlistDestinationEntryPointComponents.kt:517)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1413748892);
            int i17 = i15 & 14;
            boolean z14 = i17 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28549a1.m85073e0(menuText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null), false, null, null, onDelete, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18470y.m46501b(C71326e.m223049c(C18376R.drawable.icon__delete, interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, null, null, null, interfaceC3048aMo12172C, 48, 28);
            function0 = onDelete;
            C18465v0.m46468a(menuText, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), 0, 0, null, interfaceC3048aMo12172C, i17 | (AbstractC52073a.c.f208127f << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85075f0(menuText, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m85073e0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m85075f0(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85071d0(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cd  */
    /* JADX WARN: Type inference failed for: r4v22, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v23, types: [T, java.lang.String] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85077g0(@org.jetbrains.annotations.NotNull ez1.WishListCards r36, ly1.ExternalDestinationAnalyticsData r37, final boolean r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28549a1.m85077g0(ez1.k, ly1.f0, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m85079h0(String str) {
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final int m85081i0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: j0 */
    public static final void m85083j0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: k0 */
    public static final int m85085k0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: l0 */
    public static final void m85087l0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: m0 */
    public static final Unit m85089m0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m85083j0(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m85087l0(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m85091n0(WishListCards wishListCards, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        DestinationRecommendationAnalytics analytics = wishListCards.getAnalytics();
        if (analytics != null) {
            C45622e0.m143640A1(interfaceC74590v, analytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final Unit m85093o0(WishListCards wishListCards, Function1 function1, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        DestinationRecommendationAnalytics cardAnalytics = wishListCards.getCardAnalytics();
        if (cardAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, cardAnalytics, externalDestinationAnalyticsData);
        }
        String cardAction = wishListCards.getCardAction();
        if (cardAction == null) {
            cardAction = "";
        }
        function1.invoke(cardAction);
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m85095p0(WishListCards wishListCards, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, Function1 function1, Function0 function0, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m85077g0(wishListCards, externalDestinationAnalyticsData, z14, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013d  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85097q0(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final java.util.List<ez1.WishListCards> r23, kotlin.jvm.functions.Function1<? super p183dn.WishlistToast, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final hz1.C33411b r25, final ly1.ExternalDestinationAnalyticsData r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28549a1.m85097q0(androidx.compose.ui.Modifier, java.util.List, kotlin.jvm.functions.Function1, hz1.b, ly1.f0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r0 */
    public static final Unit m85099r0() {
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m85101s0(ContextInput contextInput, final WishListCards wishListCards, C33411b c33411b, Function0 function0, Function1 function1, final InterfaceC53449i1 interfaceC53449i1) {
        String placeID = wishListCards.getPlaceID();
        if (placeID == null) {
            placeID = "";
        }
        C33411b.m99006f(c33411b, null, null, new DeleteDestinationFromWishlistMutation(contextInput, placeID), function0, function1, new Function1() { // from class: fz1.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C28549a1.m85103t0(interfaceC53449i1, wishListCards, ((Boolean) obj).booleanValue());
            }
        }, 3, null);
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m85103t0(InterfaceC53449i1 interfaceC53449i1, WishListCards wishListCards, boolean z14) {
        interfaceC53449i1.setValue(!z14 ? wishListCards.getPlaceID() : null);
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m85105u0(Modifier modifier, List list, Function1 function1, C33411b c33411b, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function12, Function1 function13, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m85097q0(modifier, list, function1, c33411b, externalDestinationAnalyticsData, function12, function13, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m85107v0(WishlistToast it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m85109w0(String str) {
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final void m85111x0(@NotNull final Modifier modifier, final PersonalWishlist personalWishlist, @NotNull final InterfaceC74590v tracking, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final Function1<? super String, Unit> onClickAddDestination, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PersonalWishlistLink personalLink;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onClickAddDestination, "onClickAddDestination");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1284559067);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(personalWishlist) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickAddDestination) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1284559067, i16, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDestinationEntryPointHeader (WishlistDestinationEntryPointComponents.kt:109)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7555a(C2043r1.m7573h(modifier, 0.0f, 1, null), EnumC2048t0.Min), "wishlistEntryPointHeaderComponent");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, modifier, 1.0f, false, 2, null);
            String title = personalWishlist != null ? personalWishlist.getTitle() : null;
            if (title == null) {
                title = "";
            }
            m85058U(modifierM7538e, title, interfaceC3048aMo12172C, 0);
            Modifier modifierMo7513c = c2038p1.mo7513c(modifier, companion.m12806i());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text = (personalWishlist == null || (personalLink = personalWishlist.getPersonalLink()) == null) ? null : personalLink.getText();
            String str = "+ " + (text != null ? text : "");
            interfaceC3048aMo12172C.mo12271u(727118502);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(personalWishlist) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 7168) == 2048) | ((57344 & i16) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fz1.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28549a1.m85113y0(personalWishlist, onClickAddDestination, tracking, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m85043K(modifier, (Function0) objMo12199O, str, interfaceC3048aMo12172C, i16 & 14);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28549a1.m85115z0(modifier, personalWishlist, tracking, externalDestinationAnalyticsData, onClickAddDestination, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y0 */
    public static final Unit m85113y0(PersonalWishlist personalWishlist, Function1 function1, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        PersonalWishlistLink personalLink;
        PersonalWishlistAction action;
        PersonalWishlistLink personalLink2;
        PersonalWishlistAction action2;
        DestinationRecommendationAnalytics analytics;
        if (personalWishlist != null && (personalLink2 = personalWishlist.getPersonalLink()) != null && (action2 = personalLink2.getAction()) != null && (analytics = action2.getAnalytics()) != null) {
            C45622e0.m143640A1(interfaceC74590v, analytics, externalDestinationAnalyticsData);
        }
        String resource = (personalWishlist == null || (personalLink = personalWishlist.getPersonalLink()) == null || (action = personalLink.getAction()) == null) ? null : action.getResource();
        if (resource == null) {
            resource = "";
        }
        function1.invoke(resource);
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m85115z0(Modifier modifier, PersonalWishlist personalWishlist, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85111x0(modifier, personalWishlist, interfaceC74590v, externalDestinationAnalyticsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}

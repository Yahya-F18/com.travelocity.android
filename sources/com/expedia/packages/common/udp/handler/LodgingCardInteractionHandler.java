package com.expedia.packages.common.udp.handler;

import af2.ClientSideAnalytics;
import af2.DetailsDialogAction;
import af2.EGDSDialogToolbar;
import af2.MoreDetailsTrigger;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.C15181R;
import com.expedia.packages.common.udp.handler.LodgingCardCallbackEvents;
import com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler;
import com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expediagroup.egds.tokens.C18518c;
import di2.C22007u0;
import gh2.C30108w3;
import ig2.AbstractC34493x6;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20520z;
import kotlin.FullScreenDialogData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.MultiItemContextInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import md0.ak2;
import md0.vr0;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p497oy.LodgingCard;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66892f0;
import s72.C68042r;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;
import sy.RatePlan;
import tz2.InterfaceC74590v;
import zh2.AbstractC87370i;

/* compiled from: LodgingCardInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0017\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018JU\u0010\u001c\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010!\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0001¢\u0006\u0004\b\u001f\u0010 JI\u0010)\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\"2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b)\u0010*JM\u0010.\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0001¢\u0006\u0004\b,\u0010-JM\u00105\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b5\u00106J3\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u0002072\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020%H\u0007¢\u0006\u0004\b=\u0010>R.\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00100?8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010A\u0012\u0004\bF\u0010\u0003\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00100?8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010A\u0012\u0004\bJ\u0010\u0003\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER.\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00100?8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010A\u0012\u0004\bN\u0010\u0003\u001a\u0004\bL\u0010C\"\u0004\bM\u0010E¨\u0006O"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/LodgingCardInteractionHandler;", "", "<init>", "()V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lcom/expedia/packages/udp/data/LodgingCardInput;", "lodgingCardInput", "Lzh2/i$e;", "interaction", "Lcq1/z;", "dialogHelper", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/LodgingCardCallbackEvents;", "", "actionCallback", "handleRoomDetailsActionTrigger", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/udp/data/LodgingCardInput;Lzh2/i$e;Lcq1/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;", "propertyPrimers", "callbackEvents", "updateChangeRoomDialogLauncher", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;Lcom/expedia/packages/udp/data/LodgingCardInput;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lzh2/i;", "Landroid/content/Context;", "context", "handleLodgingCardAction", "(Lzh2/i;Lcq1/z;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/udp/data/LodgingCardInput;Ltz2/v;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "Lzh2/i$f;", "handleStayDetailsLinkActionTrigger$packages_release", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;Lzh2/i$f;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "handleStayDetailsLinkActionTrigger", "Lzh2/i$c;", "", "isDarkMode", "", "propertyId", "Lmd0/w23;", "searchCriteriaInput", "handleReviewsLinkInteraction", "(Lzh2/i$c;ZLjava/lang/String;Lmd0/w23;Lcq1/z;Ltz2/v;Landroid/content/Context;)V", "Lzh2/i$a;", "handleChangeRoomInteractionTrigger$packages_release", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers$PropertyPrimers;Lcom/expedia/packages/udp/data/LodgingCardInput;Lzh2/i$a;Lcq1/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "handleChangeRoomInteractionTrigger", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "propertyNaturalKey", "Lmd0/db3;", "shoppingContextInput", "Lmd0/t83;", "searchOfferInput", "updateRoomDetailsDialogLauncher", "(Lcom/expedia/packages/shared/data/PropertyNaturalKey;Lmd0/db3;Lmd0/t83;Lcom/expedia/packages/udp/data/LodgingCardInput;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lsy/qt;", "ratePlan", "handleChangeRoomReserveButton$packages_release", "(Lsy/qt;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "handleChangeRoomReserveButton", "url", "launchURL", "(Landroid/content/Context;Ljava/lang/String;)V", "Lkotlin/Function0;", "changeRoomDialogLauncher", "Lkotlin/jvm/functions/Function2;", "getChangeRoomDialogLauncher", "()Lkotlin/jvm/functions/Function2;", "setChangeRoomDialogLauncher", "(Lkotlin/jvm/functions/Function2;)V", "getChangeRoomDialogLauncher$annotations", "roomDetailsDialogLauncher", "getRoomDetailsDialogLauncher", "setRoomDetailsDialogLauncher", "getRoomDetailsDialogLauncher$annotations", "reviewDialogLauncher", "getReviewDialogLauncher", "setReviewDialogLauncher", "getReviewDialogLauncher$annotations", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingCardInteractionHandler {
    public static final int $stable = 8;

    @NotNull
    private Function2<? super InterfaceC3048a, ? super Integer, Unit> changeRoomDialogLauncher;

    @NotNull
    private Function2<? super InterfaceC3048a, ? super Integer, Unit> reviewDialogLauncher;

    @NotNull
    private Function2<? super InterfaceC3048a, ? super Integer, Unit> roomDetailsDialogLauncher;

    /* compiled from: LodgingCardInteractionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler$handleReviewsLinkInteraction$1 */
    public static final class C164731 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ String $propertyId;
        final /* synthetic */ PropertySearchCriteriaInput $searchCriteriaInput;
        final /* synthetic */ LodgingCardInteractionHandler this$0;

        public C164731(String str, PropertySearchCriteriaInput propertySearchCriteriaInput, LodgingCardInteractionHandler lodgingCardInteractionHandler) {
            this.$propertyId = str;
            this.$searchCriteriaInput = propertySearchCriteriaInput;
            this.this$0 = lodgingCardInteractionHandler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(LodgingCardInteractionHandler lodgingCardInteractionHandler, Context context, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            lodgingCardInteractionHandler.launchURL(context, url);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-288232210, i14, -1, "com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler.handleReviewsLinkInteraction.<anonymous> (LodgingCardInteractionHandler.kt:155)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
            String str = this.$propertyId;
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteriaInput;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12271u(-1835863410);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(context);
            final LodgingCardInteractionHandler lodgingCardInteractionHandler = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.common.udp.handler.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingCardInteractionHandler.C164731.invoke$lambda$1$lambda$0(lodgingCardInteractionHandler, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30108w3.m89780g0(contextInputM209675E, str, propertySearchCriteriaInput, modifierM7350m, (Function1) objMo12199O, null, null, null, interfaceC3048a, 0, 224);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LodgingCardInteractionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler$updateRoomDetailsDialogLauncher$1 */
    public static final class C164741 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<LodgingCardCallbackEvents, Unit> $callbackEvents;
        final /* synthetic */ LodgingCardInput $lodgingCardInput;
        final /* synthetic */ PropertyNaturalKey $propertyNaturalKey;
        final /* synthetic */ SearchOfferInput $searchOfferInput;
        final /* synthetic */ ShoppingContextInput $shoppingContextInput;
        final /* synthetic */ InterfaceC74590v $tracking;
        final /* synthetic */ LodgingCardInteractionHandler this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C164741(PropertyNaturalKey propertyNaturalKey, LodgingCardInput lodgingCardInput, SearchOfferInput searchOfferInput, ShoppingContextInput shoppingContextInput, LodgingCardInteractionHandler lodgingCardInteractionHandler, Function1<? super LodgingCardCallbackEvents, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.$propertyNaturalKey = propertyNaturalKey;
            this.$lodgingCardInput = lodgingCardInput;
            this.$searchOfferInput = searchOfferInput;
            this.$shoppingContextInput = shoppingContextInput;
            this.this$0 = lodgingCardInteractionHandler;
            this.$callbackEvents = function1;
            this.$tracking = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(LodgingCardInteractionHandler lodgingCardInteractionHandler, Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC34493x6 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC34493x6.c) {
                lodgingCardInteractionHandler.handleChangeRoomReserveButton$packages_release(((AbstractC34493x6.c) action).getRatePlan(), function1, interfaceC74590v);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(59561259, i14, -1, "com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler.updateRoomDetailsDialogLauncher.<anonymous> (LodgingCardInteractionHandler.kt:288)");
            }
            Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            PropertyNaturalKey propertyNaturalKey = this.$propertyNaturalKey;
            String propertyId = propertyNaturalKey != null ? propertyNaturalKey.getPropertyId() : null;
            if (propertyId == null) {
                propertyId = "";
            }
            PropertyNaturalKey propertyNaturalKey2 = this.$propertyNaturalKey;
            String roomTypeId = propertyNaturalKey2 != null ? propertyNaturalKey2.getRoomTypeId() : null;
            String str = roomTypeId == null ? "" : roomTypeId;
            boolean zIsTablet = DeviceUtils.isTablet(context);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$lodgingCardInput.getPropertySearchCriteriaInput());
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(this.$searchOfferInput);
            AbstractC46506w0.Present presentM146518b3 = companion.m146518b(this.$shoppingContextInput);
            String strM223057b = C71330i.m223057b(C15181R.string.reserve, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1145617036);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$callbackEvents) | interfaceC3048a.mo12203Q(this.$tracking);
            final LodgingCardInteractionHandler lodgingCardInteractionHandler = this.this$0;
            final Function1<LodgingCardCallbackEvents, Unit> function1 = this.$callbackEvents;
            final InterfaceC74590v interfaceC74590v = this.$tracking;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.common.udp.handler.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LodgingCardInteractionHandler.C164741.invoke$lambda$1$lambda$0(lodgingCardInteractionHandler, function1, interfaceC74590v, (AbstractC34493x6) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1145630595);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.packages.common.udp.handler.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C22007u0.m64589b(null, null, null, propertyId, null, presentM146518b, presentM146518b2, presentM146518b3, null, true, true, null, null, null, null, null, null, false, null, null, null, str, zIsTablet, strM223057b, function12, (Function0) objMo12199O2, interfaceC3048a, 805306368, 6, 196608, 2095383);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public LodgingCardInteractionHandler() {
        ComposableSingletons$LodgingCardInteractionHandlerKt composableSingletons$LodgingCardInteractionHandlerKt = ComposableSingletons$LodgingCardInteractionHandlerKt.INSTANCE;
        this.changeRoomDialogLauncher = composableSingletons$LodgingCardInteractionHandlerKt.m280023getLambda1$packages_release();
        this.roomDetailsDialogLauncher = composableSingletons$LodgingCardInteractionHandlerKt.m280024getLambda2$packages_release();
        this.reviewDialogLauncher = composableSingletons$LodgingCardInteractionHandlerKt.m280025getLambda3$packages_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleChangeRoomInteractionTrigger$lambda$3(InterfaceC74590v interfaceC74590v, AbstractC87370i.ChangeRoomInteraction changeRoomInteraction) {
        C68042r.m213549l(interfaceC74590v, changeRoomInteraction.getCloseAnalytics());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleLodgingCardAction$lambda$0(LodgingCardCallbackEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleReviewsLinkInteraction$lambda$2(InterfaceC74590v interfaceC74590v, AbstractC87370i.c cVar) {
        C68042r.m213549l(interfaceC74590v, cVar.getCloseAnalytics());
        return Unit.f159932a;
    }

    private final void handleRoomDetailsActionTrigger(ShoppingPathPrimers shoppingPathPrimers, LodgingCardInput lodgingCardInput, AbstractC87370i.e interaction, C20520z dialogHelper, final InterfaceC74590v tracking, Function1<? super LodgingCardCallbackEvents, Unit> actionCallback) {
        String rawValue;
        ClientSideAnalytics analytics;
        ClientSideAnalytics analytics2;
        MultiItemSessionInfo changeRoom;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
        PropertyNaturalKey propertyNaturalKey = propertyPrimers != null ? propertyPrimers.getPropertyNaturalKey() : null;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String sessionId = shoppingPathPrimers.getSessionId();
        String str = sessionId == null ? "" : sessionId;
        ak2.Companion companion2 = ak2.INSTANCE;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers2 = shoppingPathPrimers.getPropertyPrimers();
        if (propertyPrimers2 == null || (changeRoom = propertyPrimers2.getChangeRoom()) == null || (rawValue = changeRoom.getPackageType()) == null) {
            rawValue = ak2.f187879h.getRawValue();
        }
        ShoppingContextInput shoppingContextInput = new ShoppingContextInput(companion.m146518b(new MultiItemContextInput(str, companion2.m147297d(rawValue), null, 4, null)));
        String roomTypeId = propertyNaturalKey != null ? propertyNaturalKey.getRoomTypeId() : null;
        if (roomTypeId == null) {
            roomTypeId = "";
        }
        AbstractC46506w0.Present presentM146518b = companion.m146518b(roomTypeId);
        String ratePlanId = propertyNaturalKey != null ? propertyNaturalKey.getRatePlanId() : null;
        if (ratePlanId == null) {
            ratePlanId = "";
        }
        SearchOfferInput searchOfferInput = new SearchOfferInput(null, null, companion.m146518b(ratePlanId), presentM146518b, 3, null);
        final DetailsDialogAction dialogAction = interaction.getDialogAction();
        updateRoomDetailsDialogLauncher(propertyNaturalKey, shoppingContextInput, searchOfferInput, lodgingCardInput, tracking, actionCallback);
        MoreDetailsTrigger moreDetailsTrigger = dialogAction.getMoreDetailsTrigger();
        String linkName = (moreDetailsTrigger == null || (analytics2 = moreDetailsTrigger.getAnalytics()) == null) ? null : analytics2.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        MoreDetailsTrigger moreDetailsTrigger2 = dialogAction.getMoreDetailsTrigger();
        String linkName2 = (moreDetailsTrigger2 == null || (analytics = moreDetailsTrigger2.getAnalytics()) == null) ? null : analytics.getLinkName();
        C68042r.m213549l(tracking, LodgingCardInteractionHandlerKt.getAnalyticsData(linkName, linkName2 != null ? linkName2 : "", vr0.f205000g));
        EGDSDialogToolbar egdsDialogToolbar = dialogAction.getEgdsDialogToolbar();
        dialogHelper.m59848h(new FullScreenDialogData(egdsDialogToolbar != null ? egdsDialogToolbar.getTitle() : null, null, null, EnumC54975x.f217497f, null, new Function0() { // from class: com.expedia.packages.common.udp.handler.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LodgingCardInteractionHandler.handleRoomDetailsActionTrigger$lambda$4(tracking, dialogAction);
            }
        }, this.roomDetailsDialogLauncher, 0, null, 406, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleRoomDetailsActionTrigger$lambda$4(InterfaceC74590v interfaceC74590v, DetailsDialogAction detailsDialogAction) {
        ClientSideAnalytics closeAnalytics = detailsDialogAction.getCloseAnalytics();
        String linkName = closeAnalytics != null ? closeAnalytics.getLinkName() : null;
        if (linkName == null) {
            linkName = "";
        }
        ClientSideAnalytics closeAnalytics2 = detailsDialogAction.getCloseAnalytics();
        String referrerID = closeAnalytics2 != null ? closeAnalytics2.getReferrerID() : null;
        C68042r.m213549l(interfaceC74590v, LodgingCardInteractionHandlerKt.getAnalyticsData(linkName, referrerID != null ? referrerID : "", vr0.f205000g));
        return Unit.f159932a;
    }

    private final void updateChangeRoomDialogLauncher(ShoppingPathPrimers.PropertyPrimers propertyPrimers, LodgingCardInput lodgingCardInput, InterfaceC74590v tracking, Function1<? super LodgingCardCallbackEvents, Unit> callbackEvents) {
        if (propertyPrimers != null) {
            this.changeRoomDialogLauncher = C76975c.m241306c(-1587393688, true, new LodgingCardInteractionHandler$updateChangeRoomDialogLauncher$1$1(lodgingCardInput, propertyPrimers, tracking, callbackEvents));
        }
    }

    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> getChangeRoomDialogLauncher() {
        return this.changeRoomDialogLauncher;
    }

    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> getReviewDialogLauncher() {
        return this.reviewDialogLauncher;
    }

    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> getRoomDetailsDialogLauncher() {
        return this.roomDetailsDialogLauncher;
    }

    public final void handleChangeRoomInteractionTrigger$packages_release(ShoppingPathPrimers.PropertyPrimers propertyPrimers, @NotNull LodgingCardInput lodgingCardInput, @NotNull final AbstractC87370i.ChangeRoomInteraction interaction, @NotNull C20520z dialogHelper, @NotNull final InterfaceC74590v tracking, @NotNull Function1<? super LodgingCardCallbackEvents, Unit> actionCallback) {
        Intrinsics.checkNotNullParameter(lodgingCardInput, "lodgingCardInput");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        updateChangeRoomDialogLauncher(propertyPrimers, lodgingCardInput, tracking, actionCallback);
        dialogHelper.m59848h(new FullScreenDialogData(interaction.getLabel(), null, EnumC54971t.f217475e, EnumC54975x.f217497f, null, new Function0() { // from class: com.expedia.packages.common.udp.handler.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LodgingCardInteractionHandler.handleChangeRoomInteractionTrigger$lambda$3(tracking, interaction);
            }
        }, this.changeRoomDialogLauncher, 0, interaction.getCloseAccessibility(), 146, null));
    }

    public final void handleChangeRoomReserveButton$packages_release(@NotNull RatePlan ratePlan, @NotNull Function1<? super LodgingCardCallbackEvents, Unit> callbackEvents, @NotNull InterfaceC74590v tracking) {
        Map<String, String> mapM123590j;
        Offer offer;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout;
        Offer.Action1 action;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        Intrinsics.checkNotNullParameter(callbackEvents, "callbackEvents");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
        List<LodgingPrepareCheckoutAction.MoreDetailsAnalyticsList> listM219288e = (priceDetail == null || (offer = priceDetail.getOffer()) == null || (lodgingPrepareCheckout = offer.getLodgingPrepareCheckout()) == null || (action = lodgingPrepareCheckout.getAction()) == null || (lodgingPrepareCheckoutAction = action.getLodgingPrepareCheckoutAction()) == null) ? null : lodgingPrepareCheckoutAction.m219288e();
        if (listM219288e != null) {
            Iterator<T> it = listM219288e.iterator();
            while (it.hasNext()) {
                UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((LodgingPrepareCheckoutAction.MoreDetailsAnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
                String referrerId = uisPrimeClientSideAnalytics.getReferrerId();
                String linkName = uisPrimeClientSideAnalytics.getLinkName();
                String rawValue = vr0.f205000g.getRawValue();
                List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = uisPrimeClientSideAnalytics.m120756c();
                if (listM120756c.isEmpty()) {
                    listM120756c = null;
                }
                if (listM120756c == null || (mapM123590j = LoadLodgingContainerKt.toProperties(listM120756c)) == null) {
                    mapM123590j = C41077t.m123590j();
                }
                tracking.trackEvent(referrerId, linkName, rawValue, mapM123590j);
            }
        }
        callbackEvents.invoke(new LodgingCardCallbackEvents.RoomDetailsLinkClick(ratePlan));
    }

    public final void handleLodgingCardAction(@NotNull AbstractC87370i interaction, @NotNull C20520z dialogHelper, @NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull LodgingCardInput lodgingCardInput, @NotNull InterfaceC74590v tracking, Context context, @NotNull Function1<? super LodgingCardCallbackEvents, Unit> actionCallback) {
        PropertyNaturalKey propertyNaturalKey;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(lodgingCardInput, "lodgingCardInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (interaction instanceof AbstractC87370i.ChangeRoomInteraction) {
            handleChangeRoomInteractionTrigger$packages_release(shoppingPathPrimers.getPropertyPrimers(), lodgingCardInput, (AbstractC87370i.ChangeRoomInteraction) interaction, dialogHelper, tracking, actionCallback);
            return;
        }
        if (interaction instanceof AbstractC87370i.SummaryFooterViewButtonAction) {
            AbstractC87370i.SummaryFooterViewButtonAction summaryFooterViewButtonAction = (AbstractC87370i.SummaryFooterViewButtonAction) interaction;
            actionCallback.invoke(new LodgingCardCallbackEvents.FooterButtonActionClick(summaryFooterViewButtonAction.getActionId(), summaryFooterViewButtonAction.getPayLoad()));
            return;
        }
        if (interaction instanceof AbstractC87370i.f) {
            handleStayDetailsLinkActionTrigger$packages_release(shoppingPathPrimers.getPropertyPrimers(), (AbstractC87370i.f) interaction, tracking, actionCallback);
            return;
        }
        if (interaction instanceof AbstractC87370i.e) {
            handleRoomDetailsActionTrigger(shoppingPathPrimers, lodgingCardInput, (AbstractC87370i.e) interaction, dialogHelper, tracking, actionCallback);
            return;
        }
        if (!(interaction instanceof AbstractC87370i.c)) {
            Log.m41488d("Unhandled interaction: " + interaction);
            return;
        }
        PropertySearchCriteriaInput propertySearchCriteriaInput = lodgingCardInput.getPropertySearchCriteriaInput();
        if (propertySearchCriteriaInput != null) {
            AbstractC87370i.c cVar = (AbstractC87370i.c) interaction;
            ShoppingPathPrimers.PropertyPrimers propertyPrimers = shoppingPathPrimers.getPropertyPrimers();
            String propertyId = (propertyPrimers == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey.getPropertyId();
            if (propertyId == null) {
                propertyId = "";
            }
            handleReviewsLinkInteraction(cVar, false, propertyId, propertySearchCriteriaInput, dialogHelper, tracking, context);
        }
    }

    public final void handleReviewsLinkInteraction(@NotNull final AbstractC87370i.c interaction, boolean isDarkMode, @NotNull String propertyId, @NotNull PropertySearchCriteriaInput searchCriteriaInput, @NotNull C20520z dialogHelper, @NotNull final InterfaceC74590v tracking, Context context) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.reviewDialogLauncher = C76975c.m241306c(-288232210, true, new C164731(propertyId, searchCriteriaInput, this));
        dialogHelper.m59848h(new FullScreenDialogData(context != null ? context.getString(C15181R.string.guest_reviews) : null, null, null, isDarkMode ? EnumC54975x.f217496e : EnumC54975x.f217497f, null, new Function0() { // from class: com.expedia.packages.common.udp.handler.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LodgingCardInteractionHandler.handleReviewsLinkInteraction$lambda$2(tracking, interaction);
            }
        }, this.reviewDialogLauncher, 0, interaction.getCloseAccessibility(), 150, null));
    }

    public final void handleStayDetailsLinkActionTrigger$packages_release(ShoppingPathPrimers.PropertyPrimers propertyPrimers, @NotNull AbstractC87370i.f interaction, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super LodgingCardCallbackEvents, Unit> callbackEvents) {
        PropertyNaturalKey propertyNaturalKey;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(callbackEvents, "callbackEvents");
        C68042r.m213549l(tracking, LodgingCardInteractionHandlerKt.getAnalyticsData(interaction.getLinkAction().getAnalytics().getClientSideAnalytics().getLinkName(), interaction.getLinkAction().getAnalytics().getClientSideAnalytics().getReferrerId(), vr0.f205000g));
        LodgingCard.OnShoppingNavigateToURI linkAction = interaction.getLinkAction();
        String propertyId = (propertyPrimers == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey.getPropertyId();
        if (propertyId == null) {
            propertyId = "";
        }
        callbackEvents.invoke(new LodgingCardCallbackEvents.StayDetailsLinkClick(linkAction, propertyId));
    }

    public final void launchURL(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent();
        intent.setClassName(context, "com.expedia.bookings.activity.DeepLinkWebViewActivity");
        intent.putExtra(Constants.ARG_USE_WEB_VIEW_TITLE, true);
        intent.putExtra(Constants.ARG_URL, url);
        C0149a.startActivity(context, intent, null);
    }

    public final void setChangeRoomDialogLauncher(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.changeRoomDialogLauncher = function2;
    }

    public final void setReviewDialogLauncher(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.reviewDialogLauncher = function2;
    }

    public final void setRoomDetailsDialogLauncher(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.roomDetailsDialogLauncher = function2;
    }

    public final void updateRoomDetailsDialogLauncher(PropertyNaturalKey propertyNaturalKey, @NotNull ShoppingContextInput shoppingContextInput, @NotNull SearchOfferInput searchOfferInput, @NotNull LodgingCardInput lodgingCardInput, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super LodgingCardCallbackEvents, Unit> callbackEvents) {
        Intrinsics.checkNotNullParameter(shoppingContextInput, "shoppingContextInput");
        Intrinsics.checkNotNullParameter(searchOfferInput, "searchOfferInput");
        Intrinsics.checkNotNullParameter(lodgingCardInput, "lodgingCardInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(callbackEvents, "callbackEvents");
        this.roomDetailsDialogLauncher = C76975c.m241306c(59561259, true, new C164741(propertyNaturalKey, lodgingCardInput, searchOfferInput, shoppingContextInput, this, callbackEvents, tracking));
    }

    public static /* synthetic */ void getChangeRoomDialogLauncher$annotations() {
    }

    public static /* synthetic */ void getReviewDialogLauncher$annotations() {
    }

    public static /* synthetic */ void getRoomDetailsDialogLauncher$annotations() {
    }
}

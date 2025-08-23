package com.expedia.bookings.vac;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5597e0;
import cj2.C8290c;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.deeplink.TripCollaborationDeepLink;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.itin.tripstore.InviteToTripResponse;
import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.vac.TripCollaborationActivity;
import com.expedia.bookings.vac.VacTripCollaborationUiState;
import com.expedia.cars.utils.ReqResponseLog;
import fj2.C27357d;
import gz2.C31121c;
import hz2.C33416e;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import java.io.Serializable;
import java.util.List;
import kotlin.C32255t;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import px2.C61539b;
import px2.InterfaceC61538a;
import vx2.AbstractC78518i0;
import vx2.ChatOptions;

/* compiled from: TripCollaborationActivity.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00102\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/vac/TripCollaborationActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "inviteUrl", "", "inviteText", "imageUrl", "Landroid/content/Context;", "context", "", "getShortenedSharableLink", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;", ReqResponseLog.KEY_RESPONSE, "Lio/branch/referral/c$d;", "createListener", "(Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;Landroid/content/Context;Ljava/util/List;)Lio/branch/referral/c$d;", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "expirationMessage", "shareText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "LoadChatContent", "(Landroidx/compose/runtime/a;I)V", "Lvx2/j;", "chatOptions", "Lpx2/a;", "cds", "tripId", "ShowChatWindow", "(Lvx2/j;Lpx2/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "tripShareableLink", "Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "getTripShareableLink", "()Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "setTripShareableLink", "(Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;)V", "Lcom/expedia/bookings/vac/TripCollaborationActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/vac/TripCollaborationActivityViewModel;", "viewModel", "tripCollaborationCustomerPlacement", "Ljava/lang/String;", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripCollaborationActivity extends Hilt_TripCollaborationActivity {
    public static final int $stable = 8;

    @NotNull
    private final String tripCollaborationCustomerPlacement = "APPMPCSHARELINK-AND";
    public TripsShareableLink tripShareableLink;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public TripCollaborationActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(TripCollaborationActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.vac.TripCollaborationActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.vac.TripCollaborationActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.vac.TripCollaborationActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadChatContent$lambda$0(TripCollaborationActivity tripCollaborationActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripCollaborationActivity.LoadChatContent(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowChatWindow$lambda$7$lambda$2$lambda$1(TripCollaborationActivity tripCollaborationActivity) {
        tripCollaborationActivity.getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowChatWindow$lambda$7$lambda$4$lambda$3(TripCollaborationActivity tripCollaborationActivity, Context context, String longLink, List inviteText, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(longLink, "longLink");
        Intrinsics.checkNotNullParameter(inviteText, "inviteText");
        tripCollaborationActivity.getShortenedSharableLink(longLink, inviteText, str, context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowChatWindow$lambda$7$lambda$6$lambda$5(AbstractC78518i0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowChatWindow$lambda$8(TripCollaborationActivity tripCollaborationActivity, ChatOptions chatOptions, InterfaceC61538a interfaceC61538a, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripCollaborationActivity.ShowChatWindow(chatOptions, interfaceC61538a, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final C35122c.d createListener(final InviteToTripResponse response, final Context context, final List<String> inviteText) {
        return new C35122c.d() { // from class: com.expedia.bookings.vac.a
            @Override // io.branch.referral.C35122c.d
            /* renamed from: a */
            public final void mo41029a(String str, C35128f c35128f) {
                TripCollaborationActivity.createListener$lambda$9(this.f49495a, response, context, inviteText, str, c35128f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListener$lambda$9(TripCollaborationActivity tripCollaborationActivity, InviteToTripResponse inviteToTripResponse, Context context, List list, String str, C35128f c35128f) {
        if (c35128f == null) {
            String message = inviteToTripResponse.getMessage();
            if (message == null) {
                message = "";
            }
            Intrinsics.m123812g(str);
            String expirationMessage = inviteToTripResponse.getExpirationMessage();
            if (expirationMessage == null) {
                expirationMessage = "";
            }
            String strShareText = tripCollaborationActivity.shareText(message, str, expirationMessage);
            String title = inviteToTripResponse.getTitle();
            C8290c.f42521a.m33989c(context, tripCollaborationActivity.shareText((String) list.get(0), new ShareParams(str, title == null ? "" : title, "", strShareText, null).getDeeplinkURL(), (String) list.get(1)));
        }
    }

    private final void getShortenedSharableLink(String inviteUrl, List<String> inviteText, String imageUrl, Context context) {
        InviteToTripResponse inviteToTripResponse = new InviteToTripResponse(inviteUrl, inviteText.get(0), inviteText.get(0), inviteText.get(1), imageUrl);
        TripsShareableLink.generateShortUrl$default(getTripShareableLink(), inviteToTripResponse, createListener(inviteToTripResponse, context, inviteText), this.tripCollaborationCustomerPlacement, null, 8, null);
    }

    private final String shareText(String message, String deeplinkURL, String expirationMessage) {
        return message + " " + deeplinkURL + "\n" + expirationMessage;
    }

    public final void LoadChatContent(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1077231528);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1077231528, i15, -1, "com.expedia.bookings.vac.TripCollaborationActivity.LoadChatContent (TripCollaborationActivity.kt:72)");
            }
            C61539b c61539b = new C61539b(C31121c.m92800a(interfaceC3048aMo12172C, 0));
            int i16 = C61539b.f244679c;
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            Object objM258242e = C81552c.m258242e(Reflection.m123839c(Object.class), interfaceC4101i1M258235a, null, c61539b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i16 << 9) & 65520, 0);
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC61538a interfaceC61538a = (InterfaceC61538a) objM258242e;
            InterfaceC5597e0<VacTripCollaborationUiState> uiState = getViewModel().getUiState();
            interfaceC3048aMo12172C.mo12271u(675395465);
            InterfaceC53426d3 interfaceC53426d3M167615b = uiState == null ? null : C53493s2.m167615b(uiState, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            VacTripCollaborationUiState vacTripCollaborationUiState = interfaceC53426d3M167615b != null ? (VacTripCollaborationUiState) interfaceC53426d3M167615b.getValue() : null;
            if (vacTripCollaborationUiState instanceof VacTripCollaborationUiState.Chat) {
                interfaceC3048aMo12172C.mo12271u(-537494386);
                VacTripCollaborationUiState.Chat chat = (VacTripCollaborationUiState.Chat) vacTripCollaborationUiState;
                ShowChatWindow(chat.getOptions(), interfaceC61538a, chat.getTripId(), interfaceC3048aMo12172C, ((i15 << 9) & 7168) | ChatOptions.f321670h);
                interfaceC3048aMo12172C.mo12262r();
            } else if (Intrinsics.m123810e(vacTripCollaborationUiState, VacTripCollaborationUiState.Error.INSTANCE)) {
                interfaceC3048aMo12172C.mo12271u(-537262444);
                C2711a4.m10603b("Error!", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 6, 0, 131070);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-537189222);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.vac.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripCollaborationActivity.LoadChatContent$lambda$0(this.f49499d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void ShowChatWindow(@NotNull ChatOptions chatOptions, @NotNull InterfaceC61538a cds, @NotNull String tripId, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ChatOptions chatOptions2;
        final InterfaceC61538a interfaceC61538a;
        final String str;
        Intrinsics.checkNotNullParameter(chatOptions, "chatOptions");
        Intrinsics.checkNotNullParameter(cds, "cds");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2073927545);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(chatOptions) : interfaceC3048aMo12172C.mo12203Q(chatOptions) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cds) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = tripId;
            interfaceC61538a = cds;
            chatOptions2 = chatOptions;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2073927545, i15, -1, "com.expedia.bookings.vac.TripCollaborationActivity.ShowChatWindow (TripCollaborationActivity.kt:96)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(156000177);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.vac.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripCollaborationActivity.ShowChatWindow$lambda$7$lambda$2$lambda$1(this.f49501d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(156003062);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function4() { // from class: com.expedia.bookings.vac.d
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return TripCollaborationActivity.ShowChatWindow$lambda$7$lambda$4$lambda$3(this.f49502d, (Context) obj, (String) obj2, (List) obj3, (String) obj4);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function4 function4 = (Function4) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(156012009);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.bookings.vac.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TripCollaborationActivity.ShowChatWindow$lambda$7$lambda$6$lambda$5((AbstractC78518i0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C27357d.m81312d(chatOptions, cds, tripId, function0, function4, (Function1) objMo12199O3, interfaceC3048aMo12172C, 196608 | ChatOptions.f321670h | (i15 & 14) | (i15 & 112) | (i15 & 896), 0);
            chatOptions2 = chatOptions;
            interfaceC61538a = cds;
            str = tripId;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.vac.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripCollaborationActivity.ShowChatWindow$lambda$8(this.f49503d, chatOptions2, interfaceC61538a, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final TripsShareableLink getTripShareableLink() {
        TripsShareableLink tripsShareableLink = this.tripShareableLink;
        if (tripsShareableLink != null) {
            return tripsShareableLink;
        }
        Intrinsics.m123828w("tripShareableLink");
        return null;
    }

    @NotNull
    public final TripCollaborationActivityViewModel getViewModel() {
        return (TripCollaborationActivityViewModel) this.viewModel.getValue();
    }

    @Override // com.expedia.bookings.vac.Hilt_TripCollaborationActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        Serializable serializable = extras != null ? extras.getSerializable(Constants.ARG_CHAT_DEEPLINK) : null;
        getViewModel().setUiState(serializable instanceof TripCollaborationDeepLink ? (TripCollaborationDeepLink) serializable : null);
        C21021e.m61612b(this, null, C76975c.m241306c(1725417267, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.vac.TripCollaborationActivity.onCreate.1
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
                    C3049b.m12472S(1725417267, i14, -1, "com.expedia.bookings.vac.TripCollaborationActivity.onCreate.<anonymous> (TripCollaborationActivity.kt:50)");
                }
                interfaceC3048a.mo12271u(1265017082);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                C33416e c33416e = C33416e.f126056a;
                final TripCollaborationActivity tripCollaborationActivity = TripCollaborationActivity.this;
                c33416e.m99020b(C76975c.m241308e(535803531, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.vac.TripCollaborationActivity.onCreate.1.1

                    /* compiled from: TripCollaborationActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.vac.TripCollaborationActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894281 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ InterfaceC53449i1<Boolean> $isOnBoarded;
                        final /* synthetic */ TripCollaborationActivity this$0;

                        public C894281(TripCollaborationActivity tripCollaborationActivity, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                            this.this$0 = tripCollaborationActivity;
                            this.$isOnBoarded = interfaceC53449i1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(TripCollaborationActivity tripCollaborationActivity) {
                            tripCollaborationActivity.finish();
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(TripCollaborationActivity tripCollaborationActivity, InterfaceC53449i1 interfaceC53449i1) {
                            tripCollaborationActivity.getViewModel().addToListAndSave();
                            interfaceC53449i1.setValue(Boolean.TRUE);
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
                                C3049b.m12472S(-166788480, i14, -1, "com.expedia.bookings.vac.TripCollaborationActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TripCollaborationActivity.kt:55)");
                            }
                            if (this.this$0.getViewModel().isUserOnBoarded()) {
                                this.$isOnBoarded.setValue(Boolean.TRUE);
                            } else {
                                interfaceC3048a.mo12271u(1430743526);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final TripCollaborationActivity tripCollaborationActivity = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function0() { // from class: com.expedia.bookings.vac.g
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return TripCollaborationActivity.C129511.AnonymousClass1.C894281.invoke$lambda$1$lambda$0(tripCollaborationActivity);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                Function0 function0 = (Function0) objMo12199O;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(1430744099);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                final TripCollaborationActivity tripCollaborationActivity2 = this.this$0;
                                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isOnBoarded;
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.vac.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return TripCollaborationActivity.C129511.AnonymousClass1.C894281.invoke$lambda$3$lambda$2(tripCollaborationActivity2, interfaceC53449i1);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a.mo12262r();
                                C32255t.m95521b(null, null, null, null, false, null, null, null, function0, (Function0) objMo12199O2, interfaceC3048a, 0, SuggestionResultType.REGION);
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(535803531, i15, -1, "com.expedia.bookings.vac.TripCollaborationActivity.onCreate.<anonymous>.<anonymous> (TripCollaborationActivity.kt:54)");
                        }
                        kotlin.Function0.m31514c(C76975c.m241308e(-166788480, true, new C894281(tripCollaborationActivity, interfaceC53449i1), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (interfaceC53449i1.getValue().booleanValue()) {
                            tripCollaborationActivity.LoadChatContent(interfaceC3048a2, 0);
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setTripShareableLink(@NotNull TripsShareableLink tripsShareableLink) {
        Intrinsics.checkNotNullParameter(tripsShareableLink, "<set-?>");
        this.tripShareableLink = tripsShareableLink;
    }
}

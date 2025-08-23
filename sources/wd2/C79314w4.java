package wd2;

import a03.InterfaceC0087n;
import ac2.C0652g;
import ac2.ShopWithPointsToggleData;
import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import cd2.C7888d1;
import cd2.InterfaceC7928l1;
import cd2.PropertyResultsSummaryData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import db3.EGDSColorTheme;
import de2.ImpressionEventAnalytics;
import de2.RemoveAllButton;
import du3.C23268a;
import ee2.PBBundledEntryCardAction;
import ee2.PBBundledEntryCardAnalytics;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import java.util.List;
import ke.EgdsThemeProviderConfig;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.OneKeyLoyaltyBannerInput;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import li2.C44050f;
import li2.InterfaceC44046b;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import md0.fl0;
import md0.lr2;
import md0.vr0;
import mj2.C52334j;
import mj2.OneKeyBurnSwitchAction;
import mj2.OneKeyMessagingCardAction;
import nj2.C55303r;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p519pv.LodgingEgdsStandardMessagingCard;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p655uw.OneKeyBurnSwitch;
import p655uw.OneKeyStandardMessagingCard;
import pq1.C60875j;
import rc2.C64043d;
import rc2.FilterData;
import rr1.AbstractC65899b;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sr1.C69617b;
import tb2.LodgingMessagingCardData;
import tb2.LodgingMessagingLinkAction;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wd2.C79314w4;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;
import ze2.C87175r;

/* compiled from: PropertyListingItems.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aN\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aX\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00112!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aD\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00182!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001aD\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\nH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001aX\u0010%\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0001¢\u0006\u0004\b%\u0010&\u001aZ\u0010)\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\n2\b\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010.\u001a\u0004\u0018\u00010-*\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\b\u0012\u0004\u0012\u00020,0+2\b\b\u0002\u00101\u001a\u0002002\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b2\u00103\u001a\u001b\u00105\u001a\u0004\u0018\u000104*\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b5\u00106\u001a\u001d\u00109\u001a\u00020\u001f*\u00020\u00112\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:\u001aD\u0010;\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\nH\u0003¢\u0006\u0004\b;\u0010<\u001a\u001d\u0010?\u001a\u0004\u0018\u00010\u001b*\u00020=2\u0006\u0010>\u001a\u00020\u001fH\u0007¢\u0006\u0004\b?\u0010@\"\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001b0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, m122960d2 = {"Lcd2/n1$c;", "item", "Landroidx/compose/ui/Modifier;", "modifier", "", "u", "(Lcd2/n1$c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcd2/n1$g;", "Lmd0/ge3;", "searchCriteriaInput", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "B", "(Lcd2/n1$g;Lmd0/ge3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcd2/n1$d;", "", "idx", "Lcd2/l1;", "propertyRemovable", "K", "(Landroidx/compose/ui/Modifier;Lcd2/n1$d;Lkotlin/jvm/functions/Function1;ILcd2/l1;Landroidx/compose/runtime/a;II)V", "Lcd2/n1$h;", "G", "(Lcd2/n1$h;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "contentTopic", "U", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isBurnSwitchBannerEnabled", "Ltp1/w0;", "oneKeyInput", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "P", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZLtp1/w0;Ls72/s;Landroidx/compose/runtime/a;II)V", "Lcd2/m1;", "propertyResultsSummary", "w", "(Landroidx/compose/ui/Modifier;Ltp1/w0;Lkotlin/jvm/functions/Function1;Lcd2/m1;Ls72/s;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lsw/a$b;", "Luw/k;", "X", "(Luz2/d;)Luw/k;", "Lmd0/u40;", "context", "Z", "(Lmd0/u40;Ltp1/w0;Landroidx/compose/runtime/a;II)Luz2/d;", "Luw/z0;", "b0", "(Luz2/d;)Luw/z0;", "Ldb3/c;", "theme", "a0", "(Lcd2/n1$d;Ldb3/c;)Z", "M", "(Landroidx/compose/ui/Modifier;Lcd2/m1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltb2/b;", "isDarkTheme", "Y", "(Ltb2/b;Z)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "egdsElementIdWithDarkThemeSupport", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.w4 */
/* loaded from: classes19.dex */
public final class C79314w4 {

    /* renamed from: a */
    @NotNull
    public static final List<String> f326922a = C41063f.m123530q("compressionBanner", "flexibilityMessagingElementID");

    /* compiled from: PropertyListingItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.w4$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7937n1.d f326923d;

        /* renamed from: e */
        public final /* synthetic */ EGDSColorTheme f326924e;

        /* renamed from: f */
        public final /* synthetic */ EgdsThemeProviderConfig f326925f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f326926g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326927h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC7928l1 f326928i;

        /* renamed from: j */
        public final /* synthetic */ int f326929j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74590v f326930k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC7937n1.d dVar, EGDSColorTheme eGDSColorTheme, EgdsThemeProviderConfig egdsThemeProviderConfig, Modifier modifier, Function1<? super AbstractC7918j1, Unit> function1, InterfaceC7928l1 interfaceC7928l1, int i14, InterfaceC74590v interfaceC74590v) {
            this.f326923d = dVar;
            this.f326924e = eGDSColorTheme;
            this.f326925f = egdsThemeProviderConfig;
            this.f326926g = modifier;
            this.f326927h = function1;
            this.f326928i = interfaceC7928l1;
            this.f326929j = i14;
            this.f326930k = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m */
        public static final Unit m250016m() {
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m250017n(AbstractC7937n1.d dVar, InterfaceC7928l1 interfaceC7928l1, int i14, InterfaceC74590v interfaceC74590v) {
            LodgingMessagingLinkAction dismissAction = dVar.getData().getDismissAction();
            if (dismissAction != null) {
                if (interfaceC7928l1 != null) {
                    interfaceC7928l1.remove(i14);
                }
                C68042r.m213549l(interfaceC74590v, dismissAction.getAnalytics());
            }
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m250018r(AbstractC7937n1.d dVar, Function1 function1) {
            String url;
            LodgingMessagingLinkAction primaryAction = dVar.getData().getPrimaryAction();
            if (primaryAction != null && (url = primaryAction.getUrl()) != null) {
                function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(url), null, 2, null)));
            }
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m250019v(AbstractC7937n1.d dVar, Function1 function1) {
            String url;
            LodgingMessagingLinkAction secondaryAction = dVar.getData().getSecondaryAction();
            if (secondaryAction != null && (url = secondaryAction.getUrl()) != null) {
                function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(url), null, 2, null)));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m250020k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m250020k(InterfaceC3048a interfaceC3048a, int i14) {
            Boolean isThemeBase;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1584268385, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ShowSharedUIMessagingCard.<anonymous> (PropertyListingItems.kt:174)");
            }
            String heading = this.f326923d.getData().getHeading();
            String message = this.f326923d.getData().getMessage();
            C69617b c69617b = C69617b.f279035a;
            LodgingEgdsStandardMessagingCard.CardGraphic graphic = this.f326923d.getData().getGraphic();
            AbstractC65899b abstractC65899bM217415a = c69617b.m217415a(graphic != null ? graphic.getUIGraphicFragment() : null, interfaceC3048a, C69617b.f279037c << 3);
            LodgingMessagingLinkAction primaryAction = this.f326923d.getData().getPrimaryAction();
            String text = primaryAction != null ? primaryAction.getText() : null;
            LodgingMessagingLinkAction secondaryAction = this.f326923d.getData().getSecondaryAction();
            String text2 = secondaryAction != null ? secondaryAction.getText() : null;
            LodgingMessagingLinkAction dismissAction = this.f326923d.getData().getDismissAction();
            String text3 = dismissAction != null ? dismissAction.getText() : null;
            boolean zM249985a0 = C79314w4.m249985a0(this.f326923d, this.f326924e);
            String strM249982Y = C79314w4.m249982Y(this.f326923d.getData(), C2654u.m10476a(interfaceC3048a, 0));
            EnumC68177b background = this.f326923d.getData().getBackground();
            EgdsThemeProviderConfig egdsThemeProviderConfig = this.f326925f;
            boolean zBooleanValue = (egdsThemeProviderConfig == null || (isThemeBase = egdsThemeProviderConfig.getIsThemeBase()) == null) ? false : isThemeBase.booleanValue();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(C2043r1.m7573h(this.f326926g, 0.0f, 1, null), C7888d1.m32371g(interfaceC3048a, 0)), "PropertyListingSharedUIMessagingCard");
            interfaceC3048a.mo12271u(-1174865348);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: wd2.s4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79314w4.a.m250016m();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1174862285);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f326923d) | interfaceC3048a.mo12268t(this.f326927h);
            final AbstractC7937n1.d dVar = this.f326923d;
            final Function1<AbstractC7918j1, Unit> function1 = this.f326927h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: wd2.t4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79314w4.a.m250018r(dVar, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function02 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1174853131);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f326923d) | interfaceC3048a.mo12268t(this.f326927h);
            final AbstractC7937n1.d dVar2 = this.f326923d;
            final Function1<AbstractC7918j1, Unit> function12 = this.f326927h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: wd2.u4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79314w4.a.m250019v(dVar2, function12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function03 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1174844114);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f326923d) | interfaceC3048a.mo12203Q(this.f326928i) | interfaceC3048a.mo12283y(this.f326929j) | interfaceC3048a.mo12203Q(this.f326930k);
            final AbstractC7937n1.d dVar3 = this.f326923d;
            final InterfaceC7928l1 interfaceC7928l1 = this.f326928i;
            final int i15 = this.f326929j;
            final InterfaceC74590v interfaceC74590v = this.f326930k;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: wd2.v4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79314w4.a.m250017n(dVar3, interfaceC7928l1, i15, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C20486m1.m59757z(modifierM15206a, heading, message, abstractC65899bM217415a, function0, zM249985a0, text, text2, text3, function02, function03, (Function0) objMo12199O4, strM249982Y, null, null, null, null, background, zBooleanValue, interfaceC3048a, 24576, 0, 122880);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PropertyListingItems.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingItemsKt$ShowSharedUIMessagingCard$2$1", m123675f = "PropertyListingItems.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.w4$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326931d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f326932e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC7937n1.d f326933f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, AbstractC7937n1.d dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f326932e = interfaceC74590v;
            this.f326933f = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f326932e, this.f326933f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326931d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f326932e, this.f326933f.getData().getImpressionAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyListingItems.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, m122960d2 = {"wd2/w4$c", "Lli2/b;", "", "uri", "", "onButtonClicked", "(Ljava/lang/String;)V", "", "e", "onError", "(Ljava/lang/Throwable;Landroidx/compose/runtime/a;I)V", "onLinkClicked", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.w4$c */
    public static final class c implements InterfaceC44046b {

        /* renamed from: a */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f326934a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super AbstractC7918j1, Unit> function1) {
            this.f326934a = function1;
        }

        @Override // li2.InterfaceC44046b
        public void onButtonClicked(String uri) {
            this.f326934a.invoke(new AbstractC7918j1.d(uri != null ? InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(uri), null, 2, null) : null));
        }

        @Override // li2.InterfaceC44046b
        public void onError(Throwable e14, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            interfaceC3048a.mo12271u(-1956148699);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1956148699, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.SignInManagedBanner.<no name provided>.onError (PropertyListingItems.kt:261)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        }

        @Override // li2.InterfaceC44046b
        public void onLinkClicked(String uri) {
            new AbstractC7918j1.d(uri != null ? InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(uri), null, 2, null) : null);
        }
    }

    /* compiled from: PropertyListingItems.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.PropertyListingItemsKt$fetchOneKeyData$1$1", m123675f = "PropertyListingItems.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wd2.w4$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f326935d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidOneKeyLoyaltyBannerQuery.Data> f326936e;

        /* renamed from: f */
        public final /* synthetic */ AndroidOneKeyLoyaltyBannerQuery f326937f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0087n<AndroidOneKeyLoyaltyBannerQuery.Data> interfaceC0087n, AndroidOneKeyLoyaltyBannerQuery androidOneKeyLoyaltyBannerQuery, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f326936e = interfaceC0087n;
            this.f326937f = androidOneKeyLoyaltyBannerQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f326936e, this.f326937f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f326935d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f326936e.mo241L2(this.f326937f, EnumC81214a.f335355e, EnumC76865f.f311914f, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m249958A(Modifier modifier, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, Function1 function1, PropertyResultsSummaryData propertyResultsSummaryData, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m250008w(modifier, oneKeyLoyaltyBannerInput, function1, propertyResultsSummaryData, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cf  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249959B(@org.jetbrains.annotations.NotNull cd2.AbstractC7937n1.g r26, final md0.ShoppingSearchCriteriaInput r27, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79314w4.m249959B(cd2.n1$g, md0.ge3, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m249960C(AbstractC7937n1.g gVar, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249959B(gVar, shoppingSearchCriteriaInput, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m249961D(InterfaceC74590v interfaceC74590v, AbstractC7937n1.g gVar, C87175r c87175r, Function1 function1, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, RemoveAllButton it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, it.getAnalytics());
        List<FilterData> listM63734c = gVar.getData().m63734c();
        if (listM63734c == null || listM63734c.isEmpty()) {
            c87175r.m273888s3(0);
            function1.invoke(new AbstractC7918j1.SegmentedControlsOptionClick("any_option"));
        } else {
            function1.invoke(new AbstractC7918j1.f0(AbstractC46506w0.INSTANCE.m146519c(C64043d.m199180d(shoppingSearchCriteriaInput))));
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m249962E(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC74590v interfaceC74590v, Function1 function1, FilterData filterData) {
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        if (filterData.getValue() != null) {
            function1.invoke(new AbstractC7918j1.f0(AbstractC46506w0.INSTANCE.m146519c(C64043d.m199183g(shoppingSearchCriteriaInput, filterData, interfaceC74590v))));
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m249963F(AbstractC7937n1.g gVar, InterfaceC74590v interfaceC74590v) {
        ImpressionEventAnalytics analytics = gVar.getData().getAnalytics();
        if (analytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, analytics.getReferrerId(), analytics.getLinkName(), vr0.f205001h.toString(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249964G(@org.jetbrains.annotations.NotNull final cd2.AbstractC7937n1.h r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79314w4.m249964G(cd2.n1$h, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m249965H(Function1 function1, PBBundledEntryCardAction exploreButtonClick) {
        Intrinsics.checkNotNullParameter(exploreButtonClick, "exploreButtonClick");
        PBBundledEntryCardAnalytics analytics = exploreButtonClick.getAnalytics();
        if (analytics != null) {
            function1.invoke(new AbstractC7918j1.y(analytics));
        }
        function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(exploreButtonClick.getValue()), null, 2, null)));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m249966I(Function1 function1, PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics) {
        if (pBBundledEntryCardAnalytics != null) {
            function1.invoke(new AbstractC7918j1.z(pBBundledEntryCardAnalytics));
        }
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m249967J(AbstractC7937n1.h hVar, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249964G(hVar, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249968K(androidx.compose.p019ui.Modifier r13, @org.jetbrains.annotations.NotNull final cd2.AbstractC7937n1.d r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r15, final int r16, cd2.InterfaceC7928l1 r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79314w4.m249968K(androidx.compose.ui.Modifier, cd2.n1$d, kotlin.jvm.functions.Function1, int, cd2.l1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m249969L(Modifier modifier, AbstractC7937n1.d dVar, Function1 function1, int i14, InterfaceC7928l1 interfaceC7928l1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m249968K(modifier, dVar, function1, i14, interfaceC7928l1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m249970M(Modifier modifier, final PropertyResultsSummaryData propertyResultsSummaryData, final Function1<? super AbstractC7918j1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-7329169);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertyResultsSummaryData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-7329169, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ShowShopWithPointsToggle (PropertyListingItems.kt:436)");
            }
            ShopWithPointsToggleData shopWithPoints = propertyResultsSummaryData != null ? propertyResultsSummaryData.getShopWithPoints() : null;
            if (shopWithPoints == null) {
                modifier2 = modifier;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18436j.m46023m(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1050054870);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: wd2.h4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C79314w4.m249971N(function1, (lr2) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                ShopWithPointsToggleData shopWithPointsToggleData = shopWithPoints;
                modifier2 = modifier;
                C0652g.m2060d(modifier2, shopWithPointsToggleData, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 14, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.i4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79314w4.m249972O(modifier2, propertyResultsSummaryData, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m249971N(Function1 function1, lr2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC7918j1.t0(it));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m249972O(Modifier modifier, PropertyResultsSummaryData propertyResultsSummaryData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249970M(modifier, propertyResultsSummaryData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249973P(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r22, boolean r23, @org.jetbrains.annotations.NotNull final kotlin.OneKeyLoyaltyBannerInput r24, final s72.UISPrimePageIdentity r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79314w4.m249973P(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, boolean, tp1.w0, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final Unit m249974Q(Function1 function1, String str) {
        function1.invoke(new AbstractC7918j1.d(str != null ? InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null) : null));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m249975R(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(it), null, 2, null)));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m249976S(Function1 function1, boolean z14) {
        if (z14) {
            function1.invoke(new AbstractC7918j1.t0(lr2.f195198h));
        } else {
            function1.invoke(new AbstractC7918j1.t0(lr2.f195197g));
        }
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m249977T(Modifier modifier, Function1 function1, boolean z14, OneKeyLoyaltyBannerInput oneKeyLoyaltyBannerInput, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249973P(modifier, function1, z14, oneKeyLoyaltyBannerInput, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m249978U(Modifier modifier, @NotNull final String contentTopic, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1411168592);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(contentTopic) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1411168592, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.SignInManagedBanner (PropertyListingItems.kt:244)");
            }
            int i18 = i16;
            C44050f.m138465e(C3519q2.m15206a(modifier3, "signin-banner_above-search-results"), contentTopic, new UISPrimePageIdentity(20, "H", "page.Hotel-Search"), EnumC81214a.f335355e, EnumC76865f.f311914f, new c(interaction), null, interfaceC3048aMo12172C, (UISPrimePageIdentity.f272094d << 6) | (i18 & 112) | 27648, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.g4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79314w4.m249979V(modifier2, contentTopic, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m249979V(Modifier modifier, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249978U(modifier, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final OneKeyBurnSwitch m249981X(AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863d) {
        AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner oneKeyLoyaltyBanner;
        AndroidOneKeyLoyaltyBannerQuery.Element element;
        AndroidOneKeyLoyaltyBannerQuery.OnOneKeyBurnSwitch onOneKeyBurnSwitch;
        AndroidOneKeyLoyaltyBannerQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (oneKeyLoyaltyBanner = dataMo240752a.getOneKeyLoyaltyBanner()) == null || (element = oneKeyLoyaltyBanner.getElement()) == null || (onOneKeyBurnSwitch = element.getOnOneKeyBurnSwitch()) == null) {
            return null;
        }
        return onOneKeyBurnSwitch.getOneKeyBurnSwitch();
    }

    /* renamed from: Y */
    public static final String m249982Y(@NotNull LodgingMessagingCardData lodgingMessagingCardData, boolean z14) {
        Intrinsics.checkNotNullParameter(lodgingMessagingCardData, "<this>");
        if (!z14 || !CollectionsKt.m123339k0(f326922a, lodgingMessagingCardData.getEgdsElementId())) {
            return lodgingMessagingCardData.getExternalImageUrl();
        }
        String externalImageUrl = lodgingMessagingCardData.getExternalImageUrl();
        if (externalImageUrl != null) {
            return C41405k.m130407J(externalImageUrl, "light__", "dark__", false, 4, null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final uz2.AbstractC76863d<p604sw.AndroidOneKeyLoyaltyBannerQuery.Data> m249983Z(md0.ContextInput r20, kotlin.OneKeyLoyaltyBannerInput r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) {
        /*
            r4 = r22
            r0 = r23
            r1 = 1590691624(0x5ed00728, float:7.4949969E18)
            r4.mo12271u(r1)
            r2 = 1
            r3 = r24 & 1
            r7 = 0
            if (r3 == 0) goto L16
            md0.u40 r3 = rz2.C66892f0.m209675E(r4, r7)
            r9 = r3
            goto L18
        L16:
            r9 = r20
        L18:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L24
            r3 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.fetchOneKeyData (PropertyListingItems.kt:397)"
            androidx.compose.runtime.C3049b.m12472S(r1, r0, r3, r5)
        L24:
            r1 = -451951527(0xffffffffe50fc459, float:-4.2432524E22)
            r4.mo12271u(r1)
            boolean r1 = r4.mo12268t(r9)
            r3 = r0 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L3f
            r3 = r21
            boolean r6 = r4.mo12268t(r3)
            if (r6 != 0) goto L47
            goto L41
        L3f:
            r3 = r21
        L41:
            r0 = r0 & 48
            if (r0 != r5) goto L46
            goto L47
        L46:
            r2 = r7
        L47:
            r0 = r1 | r2
            java.lang.Object r1 = r4.mo12199O()
            if (r0 != 0) goto L57
            androidx.compose.runtime.a$a r0 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r0 = r0.m12453a()
            if (r1 != r0) goto L8f
        L57:
            sw.a r8 = new sw.a
            ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
            boolean r1 = r3.getUseLoyaltyCurrency()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            ma.w0$c r10 = r0.m146518b(r1)
            md0.zl2 r11 = r3.getPageLocation()
            md0.xx1 r12 = r3.getLineOfBusinessDomain()
            md0.ak2 r1 = r3.getPackageType()
            ma.w0 r13 = r0.m146519c(r1)
            md0.g73 r1 = r3.getSearchContext()
            ma.w0 r15 = r0.m146519c(r1)
            r18 = 416(0x1a0, float:5.83E-43)
            r19 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r4.mo12187I(r8)
            r1 = r8
        L8f:
            r0 = r1
            sw.a r0 = (p604sw.AndroidOneKeyLoyaltyBannerQuery) r0
            r4.mo12262r()
            vz2.e$b r1 = vz2.AbstractC78634e.b.f322201b
            int r2 = vz2.AbstractC78634e.b.f322202c
            int r2 = r2 << 3
            r5 = r2 | 384(0x180, float:5.38E-43)
            r6 = 8
            r2 = 0
            r3 = 0
            a03.n r1 = rz2.C66892f0.m209699x(r0, r1, r2, r3, r4, r5, r6)
            r2 = -451929795(0xffffffffe510193d, float:-4.2530396E22)
            r4.mo12271u(r2)
            boolean r2 = r4.mo12203Q(r1)
            boolean r3 = r4.mo12203Q(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r4.mo12199O()
            if (r2 != 0) goto Lc2
            androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r2 = r2.m12453a()
            if (r3 != r2) goto Lcb
        Lc2:
            wd2.w4$d r3 = new wd2.w4$d
            r2 = 0
            r3.<init>(r1, r0, r2)
            r4.mo12187I(r3)
        Lcb:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4.mo12262r()
            kotlin.C90423g0.m167427g(r0, r3, r4, r7)
            aw3.s0 r0 = r1.getState()
            r5 = 0
            r6 = 7
            r1 = 0
            r2 = 0
            r3 = 0
            n0.d3 r0 = p662v4.C77246a.m242495c(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = r0.getValue()
            uz2.d r0 = (uz2.AbstractC76863d) r0
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lef
            androidx.compose.runtime.C3049b.m12471R()
        Lef:
            r22.mo12262r()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79314w4.m249983Z(md0.u40, tp1.w0, androidx.compose.runtime.a, int, int):uz2.d");
    }

    /* renamed from: a0 */
    public static final boolean m249985a0(AbstractC7937n1.d dVar, EGDSColorTheme eGDSColorTheme) {
        boolean z14 = eGDSColorTheme == null && dVar.getData().getBackground() == EnumC68177b.f272713e;
        List<fl0> listM224861b = dVar.getData().m224861b();
        return listM224861b != null ? listM224861b.contains(fl0.f191148g) : z14;
    }

    /* renamed from: b0 */
    public static final OneKeyStandardMessagingCard m249987b0(AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863d) {
        AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner oneKeyLoyaltyBanner;
        AndroidOneKeyLoyaltyBannerQuery.Element element;
        AndroidOneKeyLoyaltyBannerQuery.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard;
        AndroidOneKeyLoyaltyBannerQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (oneKeyLoyaltyBanner = dataMo240752a.getOneKeyLoyaltyBanner()) == null || (element = oneKeyLoyaltyBanner.getElement()) == null || (onEGDSStandardMessagingCard = element.getOnEGDSStandardMessagingCard()) == null) {
            return null;
        }
        return onEGDSStandardMessagingCard.getOneKeyStandardMessagingCard();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m250006u(@org.jetbrains.annotations.NotNull final cd2.AbstractC7937n1.c r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79314w4.m250006u(cd2.n1$c, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m250007v(AbstractC7937n1.c cVar, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m250006u(cVar, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m250008w(Modifier modifier, @NotNull final OneKeyLoyaltyBannerInput oneKeyInput, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, final PropertyResultsSummaryData propertyResultsSummaryData, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863d;
        final Modifier modifier3;
        int i17;
        float f14;
        UISPrimePageIdentity uISPrimePageIdentity2;
        int i18;
        final UISPrimePageIdentity uISPrimePageIdentity3;
        UISPrimePageIdentity uISPrimePageIdentity4 = uISPrimePageIdentity;
        Intrinsics.checkNotNullParameter(oneKeyInput, "oneKeyInput");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1792672959);
        int i19 = i15 & 1;
        if (i19 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12268t(oneKeyInput) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(propertyResultsSummaryData) ? 2048 : 1024;
        }
        int i24 = i15 & 16;
        if (i24 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity4) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uISPrimePageIdentity3 = uISPrimePageIdentity4;
            modifier3 = modifier2;
        } else {
            if (i19 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i24 != 0) {
                uISPrimePageIdentity4 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1792672959, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ShowOneKeyLoyaltyBanner (PropertyListingItems.kt:343)");
            }
            if ((propertyResultsSummaryData != null ? propertyResultsSummaryData.getShopWithPoints() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(-1859616558);
                m249970M(modifier2, propertyResultsSummaryData, interaction, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 6) & 112) | (i16 & 896));
                interfaceC3048aMo12172C.mo12262r();
                uISPrimePageIdentity2 = uISPrimePageIdentity4;
                modifier3 = modifier2;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1859373518);
                AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> abstractC76863dM249983Z = m249983Z(null, oneKeyInput, interfaceC3048aMo12172C, i16 & 112, 1);
                if (abstractC76863dM249983Z instanceof AbstractC76863d.Error) {
                    interfaceC3048aMo12172C.mo12271u(-1859302745);
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit = Unit.f159932a;
                } else if (abstractC76863dM249983Z instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-1168354917);
                    C60875j.m190242r(modifier2, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, i16 & 14, WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit2 = Unit.f159932a;
                } else {
                    if (!(abstractC76863dM249983Z instanceof AbstractC76863d.Success)) {
                        interfaceC3048aMo12172C.mo12271u(-1168356005);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-1859142413);
                    OneKeyBurnSwitch oneKeyBurnSwitchM249981X = m249981X(abstractC76863dM249983Z);
                    interfaceC3048aMo12172C.mo12271u(-1168350616);
                    if (oneKeyBurnSwitchM249981X == null) {
                        abstractC76863d = abstractC76863dM249983Z;
                        modifier3 = modifier2;
                        i17 = i16;
                        f14 = 0.0f;
                        uISPrimePageIdentity2 = uISPrimePageIdentity4;
                        i18 = 1;
                    } else {
                        Modifier modifierM7573h = C2043r1.m7573h(modifier2, 0.0f, 1, null);
                        EnumC68178c enumC68178c = EnumC68178c.f272728e;
                        interfaceC3048aMo12172C.mo12271u(613411821);
                        boolean z14 = (i16 & 896) == 256;
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: wd2.q4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C79314w4.m250009x(interaction, ((Boolean) obj).booleanValue());
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        abstractC76863d = abstractC76863dM249983Z;
                        modifier3 = modifier2;
                        i17 = i16;
                        f14 = 0.0f;
                        uISPrimePageIdentity2 = uISPrimePageIdentity4;
                        i18 = 1;
                        C52334j.m164587o(oneKeyBurnSwitchM249981X, modifierM7573h, enumC68178c, new OneKeyBurnSwitchAction((Function1) objMo12199O), uISPrimePageIdentity2, interfaceC3048aMo12172C, (OneKeyBurnSwitchAction.f209540b << 9) | 384 | (UISPrimePageIdentity.f272094d << 12) | (i16 & 57344), 0);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    OneKeyStandardMessagingCard oneKeyStandardMessagingCardM249987b0 = m249987b0(abstractC76863d);
                    if (oneKeyStandardMessagingCardM249987b0 != null) {
                        Modifier modifierM7573h2 = C2043r1.m7573h(modifier3, f14, i18, null);
                        EnumC68178c enumC68178c2 = EnumC68178c.f272728e;
                        interfaceC3048aMo12172C.mo12271u(613437504);
                        int i25 = i17 & 896;
                        int i26 = i25 == 256 ? i18 : 0;
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (i26 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: wd2.r4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C79314w4.m250010y(interaction, (String) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        Function1 function1 = (Function1) objMo12199O2;
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(613446218);
                        if (i25 != 256) {
                            i18 = 0;
                        }
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (i18 != 0 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: wd2.z3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C79314w4.m250011z(interaction, (String) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C55303r.m172095u(oneKeyStandardMessagingCardM249987b0, modifierM7573h2, enumC68178c2, new OneKeyMessagingCardAction(function1, (Function1) objMo12199O3), uISPrimePageIdentity2, interfaceC3048aMo12172C, (OneKeyMessagingCardAction.f209596c << 9) | 384 | (UISPrimePageIdentity.f272094d << 12) | (i17 & 57344), 0);
                        Unit unit4 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12262r();
                }
                uISPrimePageIdentity2 = uISPrimePageIdentity4;
                modifier3 = modifier2;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity3 = uISPrimePageIdentity2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.a4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79314w4.m249958A(modifier3, oneKeyInput, interaction, propertyResultsSummaryData, uISPrimePageIdentity3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m250009x(Function1 function1, boolean z14) {
        function1.invoke(new AbstractC7918j1.t0(z14 ? lr2.f195198h : lr2.f195197g));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m250010y(Function1 function1, String str) {
        function1.invoke(new AbstractC7918j1.d(str != null ? InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null) : null));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m250011z(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(it), null, 2, null)));
        return Unit.f159932a;
    }
}

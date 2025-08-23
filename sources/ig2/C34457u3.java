package ig2;

import ac2.C0646a;
import ac2.C0648c;
import ac2.C0652g;
import ac2.ShopWithPointsToggleData;
import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEventKt;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import cu3.C20691b;
import du3.C23268a;
import ec2.AbstractC24579a;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsHeading;
import ig2.AbstractC34493x6;
import ig2.C34457u3;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jc2.C36490a;
import jf2.AbstractC36588a;
import ju3.C38171b;
import kc2.C40108c;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Mark;
import ke.UiToggle;
import ke.UisPrimeClientSideAnalytics;
import kg2.C40466i;
import kotlin.AbstractC53500u1;
import kotlin.C20475j;
import kotlin.C20520z;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C60035i;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import lr1.AbstractC45098a;
import lr1.C45101d;
import lr1.InterfaceC45099b;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.lr2;
import md0.vh1;
import md0.vr0;
import md3.AbstractC52077e;
import mg2.C52237v;
import mj2.C52334j;
import mj2.OneKeyBurnSwitchAction;
import mr1.C53095d;
import ng2.C55067a0;
import nq1.CarouselImageTrackingData;
import nq1.ImageCarouselData;
import nq1.RoomsAndRatesImageData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p497oy.LodgingCardShoppingButton;
import p497oy.LodgingHeader;
import p497oy.MessageResult;
import p497oy.MessagingResultTitle;
import p556qy.PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery;
import p607t1.C71327f;
import p655uw.OneKeyBurnSwitch;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p681vt.ShoppingAdaptExCampaignEvents;
import p813zj.Money;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import pc3.EnumC59868b;
import pn2.C60629a;
import qr1.C62963h;
import rf2.AbstractC65360e0;
import rg2.C65411b;
import rz2.C66903q;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sy.EtpDialog;
import sy.ListingsToggle;
import sy.LodgingCategorizedUnit;
import sy.LodgingDialogTriggerMessage;
import sy.LodgingForm;
import sy.LodgingOfferFilters;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;
import sy.PropertyPrice;
import sy.PropertyUnit;
import sy.PropertyUnitCategorization;
import sy.PropertyUnitDetailsDialog;
import sy.RatePlan;
import tv2.C74248l;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ug2.C75619n;
import uz2.AbstractC76863d;
import vc2.C77628d;
import vc2.C77637m;
import vc2.PropertyGalleryAnalyticsData;
import vc2.PropertyGalleryData;
import vc2.PropertyUnitSignal;
import vc2.RoomCardGallerySwipeData;
import vc2.RoomCardGallerySwipeSignal;
import vh2.C77793n;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import wf2.C79394q;
import wg2.AbstractC79450a;
import wg2.C79453d;
import wh2.AbstractC79485o;
import wh2.C79482l;
import wh2.C79484n;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import yn2.C85782f;
import zb2.PricingCoachMarkTnlFields;
import zf2.C87198m;
import zf2.C87203r;

/* compiled from: LodgingPropertyUnitCategorization.kt */
@Metadata(m122959d1 = {"\u0000ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001aÞ\u0001\u0010\u001f\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2M\b\u0002\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00100\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001aÄ\u0001\u0010'\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032K\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00100\u00122\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0000H\u0003¢\u0006\u0004\b'\u0010(\u001a#\u0010,\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010+\u001a\u00020*H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0015\u0010.\u001a\u0004\u0018\u00010\u0003*\u00020\u0018H\u0001¢\u0006\u0004\b.\u0010/\u001a\u0015\u00102\u001a\u0004\u0018\u000101*\u000200H\u0001¢\u0006\u0004\b2\u00103\u001a/\u00105\u001a\u00020\u0010*\u00020*2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b5\u00106\u001a#\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003092\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;\u001aK\u0010?\u001a\u00020\u0010*\u00020<2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u00162\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b?\u0010@\u001a'\u0010D\u001a\u00020\u00102\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\b\b\u0002\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\bD\u0010E\u001a!\u0010H\u001a\u00020\u00102\u0006\u0010G\u001a\u00020F2\b\b\u0002\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\bH\u0010I\u001a_\u0010M\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010J\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u00162\b\u0010L\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\bM\u0010N\u001ao\u0010P\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010L\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010O\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u00162\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010K\u001a\u00020\u00162\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0003¢\u0006\u0004\bP\u0010Q\u001aÙ\u0001\u0010a\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010R\u001a\b\u0012\u0004\u0012\u0002000A2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!2\b\u0010L\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010S2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010U2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010W2\u000e\b\u0002\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030A2\u000e\b\u0002\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0A2\b\b\u0002\u0010\\\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u00162\b\b\u0002\u0010^\u001a\u00020]2\b\b\u0002\u0010K\u001a\u00020\u00162\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_H\u0001¢\u0006\u0004\ba\u0010b\u001a-\u0010f\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010c\u001a\u00020\u00032\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00100dH\u0003¢\u0006\u0004\bf\u0010g\u001a§\u0001\u0010k\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020!2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010A2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010L\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010h\u001a\u00020\u00162\b\b\u0002\u0010\\\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u00162\b\b\u0002\u0010K\u001a\u00020\u00162\u0006\u0010^\u001a\u00020]2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_2\b\u0010j\u001a\u0004\u0018\u00010iH\u0003¢\u0006\u0004\bk\u0010l\u001a½\u0001\u0010s\u001a\u00020\u00102\u0006\u0010m\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010^\u001a\u00020]2\b\u0010L\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010h\u001a\u00020\u00162\b\b\u0002\u0010O\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u00162\u001c\b\u0002\u0010p\u001a\u0016\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u0010\u0018\u00010n2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010r\u001a\u00020q2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_H\u0003¢\u0006\u0004\bs\u0010t\u001a\u001f\u0010w\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010r\u001a\u00020qH\u0003¢\u0006\u0004\bw\u0010x\u001aÁ\u0001\u0010{\u001a\u00020\u00102\u0006\u0010z\u001a\u00020y2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010h\u001a\u00020\u00162\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010r\u001a\u00020q2\b\b\u0002\u0010O\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00162\b\b\u0002\u0010K\u001a\u00020\u00162\u0006\u0010^\u001a\u00020]2\u001c\b\u0002\u0010p\u001a\u0016\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u0010\u0018\u00010n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_H\u0001¢\u0006\u0004\b{\u0010|\u001aX\u0010\u0080\u0001\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010~\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00100d2\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a´\u0001\u0010\u008d\u0001\u001a\u00020\u00102\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010r\u001a\u00020q2\u0019\u0010\u0086\u0001\u001a\u0014\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00100n2\u0006\u0010\u0004\u001a\u00020\u00032\u0007\u0010\u0087\u0001\u001a\u00020\u00162\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100d2#\u0010\u008c\u0001\u001a\u001e\u0012\u0014\u0012\u00120q¢\u0006\r\b\u0013\u0012\t\b\u0014\u0012\u0005\b\b(\u008b\u0001\u0012\u0004\u0012\u00020\u00100\u000eH\u0003¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a¡\u0001\u0010\u0091\u0001\u001a\u00020\u00102\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100d2\u0013\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u00100\u000e2\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100d2\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010r\u001a\u00020q2\b\b\u0002\u0010h\u001a\u00020\u00162\u001a\b\u0002\u0010p\u001a\u0014\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u00100n2\b\b\u0002\u0010O\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001\u001aI\u0010\u0096\u0001\u001a\u00020\u00102\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\b\b\u0002\u0010\"\u001a\u00020!2\f\b\u0002\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00012\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u0016H\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001aU\u0010\u0098\u0001\u001a\u00020\u00102\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0013\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u001a\b\u0002\u0010p\u001a\u0014\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\u00100nH\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001aN\u0010\u009b\u0001\u001a\u00020\u00102\u0007\u0010\u009a\u0001\u001a\u00020\u00162\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100d2\u0006\u0010r\u001a\u00020q2\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0081\u0001\u0010¨\u0001\u001a\u00020\u00102\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00012\n\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0007\u0010¡\u0001\u001a\u00020*2\t\b\u0002\u0010¢\u0001\u001a\u00020q2\t\u0010£\u0001\u001a\u0004\u0018\u00010q2\b\b\u0002\u0010r\u001a\u00020q2\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010q2\u000b\b\u0002\u0010¥\u0001\u001a\u0004\u0018\u00010q2\t\b\u0002\u0010¦\u0001\u001a\u00020\u00032\u0007\u0010\u0011\u001a\u00030§\u0001H\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001\u001a#\u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010A2\b\u0010«\u0001\u001a\u00030ª\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001\u001a&\u0010±\u0001\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010°\u0001\u001a\u0005\u0018\u00010¯\u0001H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001\u001a\u001f\u0010¶\u0001\u001a\u00030µ\u00012\n\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001H\u0000¢\u0006\u0006\b¶\u0001\u0010·\u0001\",\u0010½\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0A0¸\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001¨\u0006Ç\u0001²\u0006\u0010\u0010)\u001a\u0004\u0018\u00010\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010¿\u0001\u001a\u00030¾\u00018\nX\u008a\u0084\u0002²\u0006\u0011\u0010À\u0001\u001a\u0004\u0018\u00010o8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010Á\u0001\u001a\u00020q8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010Â\u0001\u001a\u00020o8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010Ã\u0001\u001a\u0005\u0018\u00010ª\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010Ä\u0001\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0085\u0001\u001a\u00030\u0084\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010Å\u0001\u001a\u00020q8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010Æ\u0001\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010Â\u0001\u001a\u00020o8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lqy/b$b;", "result", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lmd0/jx2;", "productIdentifier", "Lig2/w6;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "Lrf2/e0;", "", "interaction", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "responsePropertyId", "", "showContent", "Lsy/np;", "propertyUnit", "onSuccess", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "Lqy/k$b;", "upgradeNudgesResult", "V1", "(Luz2/d;Ljava/lang/String;Lma/w0;Lma/w0;Lig2/w6;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Ls72/s;Luz2/d;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "y2", "(Lig2/w6;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lzf2/r;", "gtProductViewModel", "U1", "(Lsy/np;Lma/w0;Lkotlin/jvm/functions/Function1;Lig2/w6;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lzf2/r;Ls72/s;Luz2/d;Landroidx/compose/runtime/a;II)V", "anchorPrice", "Lvj0/d;", "egSignalProvider", "A2", "(Ljava/lang/String;Lvj0/d;Landroidx/compose/runtime/a;II)V", "W2", "(Lsy/np;)Ljava/lang/String;", "Lsy/np$b;", "Lsy/nm$b;", "Z2", "(Lsy/np$b;)Lsy/nm$b;", "roomsAndRatesAction", "I2", "(Lvj0/d;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lvc2/q;", "roomsAndRatesData", "Lkotlin/Pair;", "a3", "(Lvc2/q;)Lkotlin/Pair;", "Landroidx/compose/foundation/layout/q;", "isOneKeyLoyaltyEnabled", "isPrebundlePackages", "P1", "(Landroidx/compose/foundation/layout/q;Lsy/np;Lkotlin/jvm/functions/Function1;ZZLs72/s;Landroidx/compose/runtime/a;II)V", "", "Lsy/np$b0;", "offerLevelMessages", "N1", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loy/z9;", "messageResult", "L1", "(Loy/z9;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "shopWithPointsEnabled", "shouldShowCompactRoomCard", "searchId", "H1", "(Ljava/lang/String;Lsy/np;Lig2/w6;Lkotlin/jvm/functions/Function1;ZZLjava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "forceShowNonMicroRoomCard", "k2", "(Lsy/np;Ljava/lang/String;Lig2/w6;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;ZLzf2/r;Landroidx/compose/runtime/a;II)V", "categorizedListings", "Lsy/np$s;", "includedPerks", "Lsy/w6;", "lodgingOfferFilters", "Lsy/v3;", "showMoreRoomsData", "clickstreamEvents", "Lsy/np$x0;", "tnlFields", "forceNonMicroRoomCard", "Llr1/b;", "prepareCheckoutViewmodel", "Lcom/eg/shareduicomponents/pricesummary/b;", "priceSummaryActionPattern", "j2", "(Ljava/lang/String;Ljava/util/List;Lig2/w6;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lsy/np$s;Lsy/w6;Lsy/v3;Ljava/util/List;Ljava/util/List;ZZLlr1/b;ZLzf2/r;Lcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;III)V", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function0;", "onShowMoreRoomsClick", "G2", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isFeeInclusivePricing", "Lzb2/i0;", "coachmarkTnlFields", "w2", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;Lig2/w6;Ljava/lang/String;ZZZZLlr1/b;Lkotlin/jvm/functions/Function1;Lzf2/r;Lcom/eg/shareduicomponents/pricesummary/b;Lzb2/i0;Landroidx/compose/runtime/a;III)V", "categorizedListing", "Lkotlin/Function2;", "Ld1/g;", "onPriceGloballyPositioned", "", "cardIndex", "g2", "(Lsy/np$b;Lig2/w6;ZLjava/lang/String;Llr1/b;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILzf2/r;Lcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;III)V", "Loy/d8;", "lodgingHeader", "x1", "(Loy/d8;ILandroidx/compose/runtime/a;I)V", "Lsy/i4;", "lodgingCategorizedUnit", "x0", "(Lsy/i4;Lig2/w6;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;IZLjava/lang/String;ZZLlr1/b;Lkotlin/jvm/functions/Function2;Lzf2/r;Ljava/lang/String;Lcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;III)V", "Lig2/x6;", "reserveButtonHandler", "dismiss", "E1", "(Lig2/w6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lig2/j7;", "viewModel", "Lig2/d0;", "detailDialogState", "internalReserveButtonHandler", "isORDCompactRoomCardEnabled", "Ltz2/v;", "tracking", "hideRoomInfoDialog", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onGalleryImageChange", "r1", "(Lig2/j7;Lig2/d0;Lig2/w6;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function2;Ljava/lang/String;ZLtz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "showDetailsOptions", "microRoomButton", "n1", "(Lig2/j7;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ltz2/v;Lig2/w6;IZLkotlin/jvm/functions/Function2;ZLjava/lang/String;Landroidx/compose/runtime/a;III)V", "Ll2/h;", "spacing", "disableClick", "C2", "(Lig2/j7;Ltz2/v;Landroidx/compose/ui/Modifier;Ll2/h;ZLandroidx/compose/runtime/a;II)V", "A1", "(Lig2/j7;Lkotlin/jvm/functions/Function1;Lig2/w6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isTabletMode", "v1", "(ZLig2/j7;Lkotlin/jvm/functions/Function0;ILtz2/v;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lnq1/a;", "carouselImageData", "Lnq1/b;", "imageCarouselData", "signalProvider", "imageIndex", "imageSize", "roomTypeCode", "ratePlanCode", "swipeDirection", "Lvc2/b$a;", "c3", "(Lnq1/a;Lnq1/b;Lvj0/d;ILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lvc2/b$a;)V", "Lsy/qt;", "ratePlan", "Loy/t0;", "b3", "(Lsy/qt;)Ljava/util/List;", "Lsy/np$e;", "error", "Y2", "(Ljava/lang/String;Lsy/np$e;)Lsy/np;", "Lmd0/vh1;", "theme", "Lpc3/b;", "X2", "(Lmd0/vh1;)Lpc3/b;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "getLocalPucTnlFieldProvider", "()Ln0/u1;", "LocalPucTnlFieldProvider", "Lig2/z6;", "propertyUnitCategorizationUiState", "coachMarkOffset", "coachMarkHeight", "boxOffset", "showEtpRatePlan", "shouldShowGTDialog", "currentImageIndexDialog", "showNudgeRoomDetails", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.u3 */
/* loaded from: classes19.dex */
public final class C34457u3 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<List<PropertyUnitCategorization.TnlField>> f130983a = C53482q.m167588d(null, new Function0() { // from class: ig2.k2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C34457u3.m102564w0();
        }
    }, 1, null);

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ig2.u3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f130984d;

        /* renamed from: e */
        public /* synthetic */ Object f130985e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f130986f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f130987g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f130988h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f130989i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f130986f = interfaceC77835d;
            this.f130987g = coroutineContext;
            this.f130988h = function1;
            this.f130989i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f130986f, this.f130987g, this.f130988h, this.f130989i, continuation);
            aVar.f130985e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f130984d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f130985e;
            this.f130986f.subscribe(Reflection.m123839c(RoomCardGallerySwipeSignal.class), interfaceC84103o0, this.f130987g, this.f130988h, this.f130989i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$a0 */
    public static final class a0<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            Money money;
            Money money2;
            PropertyPrice.Lead leadM102470Z2 = C34457u3.m102470Z2((PropertyUnitCategorization.CategorizedListing) t14);
            Double dValueOf = null;
            Double dValueOf2 = (leadM102470Z2 == null || (money2 = leadM102470Z2.getMoney()) == null) ? null : Double.valueOf(money2.getAmount());
            PropertyPrice.Lead leadM102470Z22 = C34457u3.m102470Z2((PropertyUnitCategorization.CategorizedListing) t15);
            if (leadM102470Z22 != null && (money = leadM102470Z22.getMoney()) != null) {
                dValueOf = Double.valueOf(money.getAmount());
            }
            return C20691b.m60631d(dValueOf2, dValueOf);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ig2.u3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f130990d;

        /* renamed from: e */
        public /* synthetic */ Object f130991e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f130992f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f130993g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f130994h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f130995i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f130992f = interfaceC77835d;
            this.f130993g = coroutineContext;
            this.f130994h = function1;
            this.f130995i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f130992f, this.f130993g, this.f130994h, this.f130995i, continuation);
            bVar.f130991e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f130990d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f130991e;
            this.f130992f.subscribe(Reflection.m123839c(AbstractC79485o.OpenRoomDetails.class), interfaceC84103o0, this.f130993g, this.f130994h, this.f130995i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C87203r f130996d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f130997e;

        /* renamed from: f */
        public final /* synthetic */ C34337j7 f130998f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f130999g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f131000h;

        /* renamed from: i */
        public final /* synthetic */ ShoppingAdaptExCampaignEvents f131001i;

        /* renamed from: j */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131002j;

        /* renamed from: k */
        public final /* synthetic */ boolean f131003k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC45099b f131004l;

        /* renamed from: m */
        public final /* synthetic */ ContextInput f131005m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f131006n;

        /* JADX WARN: Multi-variable type inference failed */
        public c(C87203r c87203r, InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, InterfaceC77835d interfaceC77835d, Function1<? super AbstractC65360e0, Unit> function1, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function0<Unit> function0) {
            this.f130996d = c87203r;
            this.f130997e = interfaceC74590v;
            this.f130998f = c34337j7;
            this.f130999g = interfaceC77835d;
            this.f131000h = function1;
            this.f131001i = shoppingAdaptExCampaignEvents;
            this.f131002j = propertyUnitCategorizationFeatureConfig;
            this.f131003k = z14;
            this.f131004l = interfaceC45099b;
            this.f131005m = contextInput;
            this.f131006n = function0;
        }

        /* renamed from: h */
        public static final Unit m102580h(C87203r c87203r, Function0 function0, InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1 function1, InterfaceC77835d interfaceC77835d, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents) {
            RatePlan ratePlanM122971f = c87203r.m273965C3().m122971f();
            if (ratePlanM122971f != null) {
                C34457u3.m102505h1(interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, ratePlanM122971f, c87203r.m273965C3().m122970e().booleanValue(), c87203r.m273964B3());
            }
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102581g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1595426944, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitCard.<anonymous> (LodgingPropertyUnitCategorization.kt:1648)");
            }
            C87203r c87203r = this.f130996d;
            interfaceC3048a.mo12271u(-1977506346);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f130996d) | interfaceC3048a.mo12203Q(this.f130997e) | interfaceC3048a.mo12203Q(this.f130998f) | interfaceC3048a.mo12203Q(this.f130999g) | interfaceC3048a.mo12268t(this.f131000h) | interfaceC3048a.mo12203Q(this.f131001i) | interfaceC3048a.mo12268t(this.f131002j) | interfaceC3048a.mo12274v(this.f131003k) | interfaceC3048a.mo12203Q(this.f131004l) | interfaceC3048a.mo12203Q(this.f131005m);
            final C87203r c87203r2 = this.f130996d;
            final Function0<Unit> function0 = this.f131006n;
            final InterfaceC74590v interfaceC74590v = this.f130997e;
            final C34337j7 c34337j7 = this.f130998f;
            final PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f131002j;
            final boolean z14 = this.f131003k;
            final InterfaceC45099b interfaceC45099b = this.f131004l;
            final ContextInput contextInput = this.f131005m;
            final Function1<AbstractC65360e0, Unit> function1 = this.f131000h;
            final InterfaceC77835d interfaceC77835d = this.f130999g;
            final ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents = this.f131001i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function02 = new Function0() { // from class: ig2.v3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34457u3.c.m102580h(c87203r2, function0, interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents);
                    }
                };
                interfaceC3048a.mo12187I(function02);
                objMo12199O = function02;
            }
            interfaceC3048a.mo12262r();
            C87198m.m273932l(c87203r, null, (Function0) objMo12199O, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102581g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<EnumC34258d0> f131007d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<EnumC34258d0> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "hideRoomInfoDialog", "LodgingCategorizedUnitCard$hideRoomInfoDialog(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f131007d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C34457u3.m102372B0(this.f131007d);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f131008d;

        /* renamed from: e */
        public final /* synthetic */ Function2<AbstractC34493x6, Boolean, Unit> f131009e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f131010f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC34258d0> f131011g;

        /* JADX WARN: Multi-variable type inference failed */
        public e(C34337j7 c34337j7, Function2<? super AbstractC34493x6, ? super Boolean, Unit> function2, C20475j c20475j, InterfaceC53449i1<EnumC34258d0> interfaceC53449i1) {
            this.f131008d = c34337j7;
            this.f131009e = function2;
            this.f131010f = c20475j;
            this.f131011g = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m102584i(Function2 function2, AbstractC34493x6 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(it, Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m102585k(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
            C34457u3.m102396H0(interfaceC53449i1, EnumC34258d0.f130229g);
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m102586h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1318253377, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitCard.<anonymous> (LodgingPropertyUnitCategorization.kt:1583)");
            }
            C34337j7 c34337j7 = this.f131008d;
            interfaceC3048a.mo12271u(-1977597502);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f131009e);
            final Function2<AbstractC34493x6, Boolean, Unit> function2 = this.f131009e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ig2.w3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34457u3.e.m102584i(function2, (AbstractC34493x6) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1977592448);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f131010f);
            final C20475j c20475j = this.f131010f;
            final InterfaceC53449i1<EnumC34258d0> interfaceC53449i1 = this.f131011g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ig2.x3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34457u3.e.m102585k(c20475j, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C34472v7.m102708v(c34337j7, false, function1, (Function0) objMo12199O2, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102586h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20520z f131012d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<RatePlan> f131013e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C20520z c20520z, InterfaceC53449i1<RatePlan> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "hideDialogHelper", "LodgingCategorizedUnitCard$hideDialogHelper(Lcom/eg/shareduicomponents/common/composable/FullScreenDialogHelper;Landroidx/compose/runtime/MutableState;)V", 0);
            this.f131012d = c20520z;
            this.f131013e = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C34457u3.m102576z0(this.f131012d, this.f131013e);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f131014d;

        /* renamed from: e */
        public final /* synthetic */ C34337j7 f131015e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f131016f;

        /* renamed from: g */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131017g;

        /* renamed from: h */
        public final /* synthetic */ C87203r f131018h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f131019i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC77835d f131020j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f131021k;

        /* renamed from: l */
        public final /* synthetic */ ShoppingAdaptExCampaignEvents f131022l;

        /* renamed from: m */
        public final /* synthetic */ boolean f131023m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC45099b f131024n;

        /* renamed from: o */
        public final /* synthetic */ ContextInput f131025o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1<RatePlan> f131026p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f131027q;

        /* compiled from: LodgingPropertyUnitCategorization.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ig2.u3$g$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C20475j f131028d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<RatePlan> f131029e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C20475j c20475j, InterfaceC53449i1<RatePlan> interfaceC53449i1) {
                super(0, Intrinsics.Kotlin.class, "hideEtpDialog", "LodgingCategorizedUnitCard$hideEtpDialog(Lcom/eg/shareduicomponents/common/composable/BottomSheetDialogHelper;Landroidx/compose/runtime/MutableState;)V", 0);
                this.f131028d = c20475j;
                this.f131029e = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C34457u3.m102368A0(this.f131028d, this.f131029e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(RatePlan ratePlan, C34337j7 c34337j7, C20475j c20475j, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, C87203r c87203r, InterfaceC74590v interfaceC74590v, InterfaceC77835d interfaceC77835d, Function1<? super AbstractC65360e0, Unit> function1, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, InterfaceC53449i1<RatePlan> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f131014d = ratePlan;
            this.f131015e = c34337j7;
            this.f131016f = c20475j;
            this.f131017g = propertyUnitCategorizationFeatureConfig;
            this.f131018h = c87203r;
            this.f131019i = interfaceC74590v;
            this.f131020j = interfaceC77835d;
            this.f131021k = function1;
            this.f131022l = shoppingAdaptExCampaignEvents;
            this.f131023m = z14;
            this.f131024n = interfaceC45099b;
            this.f131025o = contextInput;
            this.f131026p = interfaceC53449i1;
            this.f131027q = interfaceC53449i12;
        }

        /* renamed from: h */
        public static final Unit m102588h(PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, C87203r c87203r, C20475j c20475j, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1 function1, InterfaceC77835d interfaceC77835d, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, boolean z15, RatePlan selectedRatePlan) {
            Intrinsics.checkNotNullParameter(selectedRatePlan, "selectedRatePlan");
            C34457u3.m102368A0(c20475j, interfaceC53449i1);
            if (!propertyUnitCategorizationFeatureConfig.getIsGTLodgingIntegrationEnabled() || c87203r == null || !c87203r.m273975M3() || z15) {
                C34457u3.m102509i1(interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, selectedRatePlan, z15, null, 2048, null);
            } else {
                c87203r.m273974L3(new Pair<>(Boolean.valueOf(z15), selectedRatePlan));
                C34457u3.m102388F0(interfaceC53449i12, true);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102589g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1901936702, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitCard.<anonymous>.<anonymous> (LodgingPropertyUnitCategorization.kt:1611)");
            }
            RatePlan ratePlan = this.f131014d;
            PriceSummaryActionPatternObject priceSummaryActionPattern = this.f131015e.getPriceSummaryActionPattern();
            interfaceC3048a.mo12271u(2025698758);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f131016f) | interfaceC3048a.mo12268t(this.f131017g) | interfaceC3048a.mo12203Q(this.f131018h) | interfaceC3048a.mo12203Q(this.f131019i) | interfaceC3048a.mo12203Q(this.f131015e) | interfaceC3048a.mo12203Q(this.f131020j) | interfaceC3048a.mo12268t(this.f131021k) | interfaceC3048a.mo12203Q(this.f131022l) | interfaceC3048a.mo12274v(this.f131023m) | interfaceC3048a.mo12203Q(this.f131024n) | interfaceC3048a.mo12203Q(this.f131025o);
            final PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f131017g;
            final C87203r c87203r = this.f131018h;
            final C20475j c20475j = this.f131016f;
            final InterfaceC53449i1<RatePlan> interfaceC53449i1 = this.f131026p;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f131027q;
            final InterfaceC74590v interfaceC74590v = this.f131019i;
            final C34337j7 c34337j7 = this.f131015e;
            final boolean z14 = this.f131023m;
            final InterfaceC45099b interfaceC45099b = this.f131024n;
            final ContextInput contextInput = this.f131025o;
            final Function1<AbstractC65360e0, Unit> function1 = this.f131021k;
            final InterfaceC77835d interfaceC77835d = this.f131020j;
            final ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents = this.f131022l;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function2 function2 = new Function2() { // from class: ig2.y3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C34457u3.g.m102588h(propertyUnitCategorizationFeatureConfig, c87203r, c20475j, interfaceC53449i1, interfaceC53449i12, interfaceC74590v, c34337j7, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, ((Boolean) obj).booleanValue(), (RatePlan) obj2);
                    }
                };
                interfaceC3048a.mo12187I(function2);
                objMo12199O = function2;
            }
            Function2 function22 = (Function2) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(2025726089);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f131016f);
            C20475j c20475j2 = this.f131016f;
            InterfaceC53449i1<RatePlan> interfaceC53449i13 = this.f131026p;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c20475j2, interfaceC53449i13);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C79394q.m250267d(ratePlan, priceSummaryActionPattern, function22, (Function0) ((KFunction) objMo12199O2), interfaceC3048a, PriceSummaryActionPatternObject.f45717c << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m102589g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f131030d;

        /* renamed from: e */
        public final /* synthetic */ boolean f131031e;

        /* renamed from: f */
        public final /* synthetic */ RatePlan f131032f;

        /* renamed from: g */
        public final /* synthetic */ List<String> f131033g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f131034h;

        /* renamed from: i */
        public final /* synthetic */ List<LodgingAdaptExAnalyticsEvent> f131035i;

        /* renamed from: j */
        public final /* synthetic */ ShoppingAdaptExCampaignEvents f131036j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super AbstractC65360e0, Unit> function1, boolean z14, RatePlan ratePlan, List<String> list, InterfaceC77835d interfaceC77835d, List<LodgingAdaptExAnalyticsEvent> list2, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents) {
            super(0, Intrinsics.Kotlin.class, "sendReserveClickedAction", "LodgingCategorizedUnitCard$onReserveRequested$sendReserveClickedAction(Lkotlin/jvm/functions/Function1;ZLcom/bex/graphqlmodels/spinner/property/info/fragment/RatePlan;Ljava/util/List;Lcom/eg/android/core/signals/SignalProvider;Ljava/util/List;Lcom/bex/graphqlmodels/spinner/highlights/fragment/ShoppingAdaptExCampaignEvents;)V", 0);
            this.f131030d = function1;
            this.f131031e = z14;
            this.f131032f = ratePlan;
            this.f131033g = list;
            this.f131034h = interfaceC77835d;
            this.f131035i = list2;
            this.f131036j = shoppingAdaptExCampaignEvents;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C34457u3.m102525m1(this.f131030d, this.f131031e, this.f131032f, this.f131033g, this.f131034h, this.f131035i, this.f131036j);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f131037d;

        /* renamed from: e */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131038e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f131039f;

        /* renamed from: g */
        public final /* synthetic */ int f131040g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f131041h;

        /* renamed from: i */
        public final /* synthetic */ String f131042i;

        /* renamed from: j */
        public final /* synthetic */ boolean f131043j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f131044k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f131045l;

        /* renamed from: m */
        public final /* synthetic */ boolean f131046m;

        /* renamed from: n */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f131047n;

        /* compiled from: LodgingPropertyUnitCategorization.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ig2.u3$i$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f131048d;

            /* compiled from: LodgingPropertyUnitCategorization.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: ig2.u3$i$a$a, reason: collision with other inner class name */
            public static final class C89801a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ String f131049d;

                public C89801a(String str) {
                    this.f131049d = str;
                }

                /* renamed from: a */
                public final void m102592a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1214948472, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitContentCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyUnitCategorization.kt:1859)");
                    }
                    C18436j.m46015e(this.f131049d, null, interfaceC3048a, 0, 2);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m102592a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public a(String str) {
                this.f131048d = str;
            }

            /* renamed from: a */
            public final void m102591a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-50989119, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitContentCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyUnitCategorization.kt:1855)");
                }
                C18436j.m46013c(C3519q2.m15206a(Modifier.INSTANCE, "RoomCardDetailsHeader"), C76975c.m241308e(-1214948472, true, new C89801a(this.f131048d), interfaceC3048a, 54), interfaceC3048a, 54, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m102591a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: LodgingPropertyUnitCategorization.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ig2.u3$i$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C34337j7 f131050d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f131051e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f131052f;

            public b(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
                this.f131050d = c34337j7;
                this.f131051e = interfaceC74590v;
                this.f131052f = function0;
            }

            /* renamed from: a */
            public final void m102593a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                PropertyUnitDetailsDialog.Trigger trigger;
                PropertyUnit.DetailsDialog detailsDialog;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1666913572, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitContentCard.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyUnitCategorization.kt:1879)");
                }
                C2008g c2008g = C2008g.f10113a;
                C2008g.f fVarM7434o = c2008g.m7434o(C71327f.m223050a(C18515R.dimen.spacing__three, interfaceC3048a, 0));
                C34337j7 c34337j7 = this.f131050d;
                InterfaceC74590v interfaceC74590v = this.f131051e;
                Function0<Unit> function0 = this.f131052f;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048a, 0);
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
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(C71327f.m223050a(C18515R.dimen.spacing__one, interfaceC3048a, 0)), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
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
                LodgingCategorizedUnit.Header header = c34337j7.getData().getHeader();
                C34335j5.m102182c(header != null ? header.getLodgingHeader() : null, AbstractC52077e.h.f208223b, null, interfaceC3048a, AbstractC52077e.h.f208232k << 3, 4);
                interfaceC3048a.mo12271u(876754319);
                if (c34337j7.getProminentRoomScore() != null) {
                    C65411b.m204661b(c34337j7.getProminentRoomScore(), null, interfaceC3048a, 0, 2);
                }
                interfaceC3048a.mo12262r();
                LodgingCategorizedUnit.Header header2 = c34337j7.getData().getHeader();
                C79453d.m250573c(header2 != null ? header2.getLodgingHeader() : null, AbstractC52077e.u.f208350b, interfaceC3048a, AbstractC52077e.u.f208359k << 3);
                C34318i0.m102163c(c34337j7.getData().m220229g(), C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                C40466i.m121482m(null, c34337j7.getData().m220223a(), interfaceC3048a, 0, 1);
                C34299g5.m102101l(c34337j7.getData().m220226d(), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a, 0), AbstractC79450a.a.f327665a, null, interfaceC3048a, 384, 8);
                String unitId = c34337j7.getData().getUnitId();
                if (unitId == null) {
                    unitId = "";
                }
                LodgingCategorizedUnit.RoomDifferentiators roomDifferentiators = c34337j7.getData().getRoomDifferentiators();
                C34302g8.m102122f(unitId, roomDifferentiators != null ? roomDifferentiators.getHighlightedAttributesSection() : null, 3, null, interfaceC3048a, 384, 8);
                C34457u3.m102378C2(c34337j7, interfaceC74590v, null, null, false, interfaceC3048a, 0, 28);
                C75619n.m236919l(null, c34337j7.getData().getExpandoItemsCard(), 0, interfaceC3048a, 0, 5);
                PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
                PropertyUnitDetailsDialog propertyUnitDetailsDialog = (propertyUnitM102221p == null || (detailsDialog = propertyUnitM102221p.getDetailsDialog()) == null) ? null : detailsDialog.getPropertyUnitDetailsDialog();
                LodgingDialogTriggerMessage lodgingDialogTriggerMessage = (propertyUnitDetailsDialog == null || (trigger = propertyUnitDetailsDialog.getTrigger()) == null) ? null : trigger.getLodgingDialogTriggerMessage();
                interfaceC3048a.mo12271u(327573433);
                if (lodgingDialogTriggerMessage != null) {
                    C34425r4.m102348c(lodgingDialogTriggerMessage, function0, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m102593a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(C34337j7 c34337j7, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function0<Unit> function0, int i14, InterfaceC74590v interfaceC74590v, String str, boolean z14, Function1<? super AbstractC34493x6, Unit> function1, Function0<Unit> function02, boolean z15, Function2<? super C21061g, ? super Integer, Unit> function2) {
            this.f131037d = c34337j7;
            this.f131038e = propertyUnitCategorizationFeatureConfig;
            this.f131039f = function0;
            this.f131040g = i14;
            this.f131041h = interfaceC74590v;
            this.f131042i = str;
            this.f131043j = z14;
            this.f131044k = function1;
            this.f131045l = function02;
            this.f131046m = z15;
            this.f131047n = function2;
        }

        /* renamed from: a */
        public final void m102590a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsHeading egdsHeading;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1009007465, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitContentCard.<anonymous> (LodgingPropertyUnitCategorization.kt:1846)");
            }
            C34337j7 c34337j7 = this.f131037d;
            PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f131038e;
            Function0<Unit> function0 = this.f131039f;
            int i15 = this.f131040g;
            InterfaceC74590v interfaceC74590v = this.f131041h;
            String str = this.f131042i;
            boolean z14 = this.f131043j;
            Function1<AbstractC34493x6, Unit> function1 = this.f131044k;
            Function0<Unit> function02 = this.f131045l;
            boolean z15 = this.f131046m;
            Function2<C21061g, Integer, Unit> function2 = this.f131047n;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
            LodgingCategorizedUnit.FeatureHeader featureHeader = c34337j7.getData().getFeatureHeader();
            String text = (featureHeader == null || (egdsHeading = featureHeader.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            interfaceC3048a.mo12271u(-874404651);
            if (text != null) {
                C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(-50989119, true, new a(text), interfaceC3048a, 54), 2, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "PropertyRoomCard"), interfaceC3048a, EGDSCardContent.f272734d | 48, 0);
            }
            interfaceC3048a.mo12262r();
            C34457u3.m102561v1(propertyUnitCategorizationFeatureConfig.getIsTabletMode(), c34337j7, function0, i15, interfaceC74590v, str, interfaceC3048a, 0);
            C18436j.m46011a(new EGDSCardContent(true, null, C76975c.m241308e(-1666913572, true, new b(c34337j7, interfaceC74590v, function0), interfaceC3048a, 54), 2, null), C2043r1.m7573h(C3519q2.m15206a(companion, "PropertyRoomCardContent1"), 0.0f, 1, null), interfaceC3048a, EGDSCardContent.f272734d | 48, 0);
            if (z14) {
                interfaceC3048a.mo12271u(-1331514330);
                C34457u3.m102369A1(c34337j7, function1, propertyUnitCategorizationFeatureConfig, null, interfaceC3048a, 0, 8);
                interfaceC3048a.mo12262r();
            } else if (c34337j7.m102189D()) {
                interfaceC3048a.mo12271u(-1331131852);
                C34392o4.m102306d(c34337j7, propertyUnitCategorizationFeatureConfig.getIsLoyaltyActive(), function1, function02, z15, function2, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1330544433);
                C34457u3.m102369A1(c34337j7, function1, propertyUnitCategorizationFeatureConfig, function2, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102590a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$j */
    public static final class j implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f131053d;

        /* renamed from: e */
        public final /* synthetic */ int f131054e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f131055f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f131056g;

        /* renamed from: h */
        public final /* synthetic */ String f131057h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f131058i;

        public j(C34337j7 c34337j7, int i14, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, String str, Function0<Unit> function0) {
            this.f131053d = c34337j7;
            this.f131054e = i14;
            this.f131055f = interfaceC77835d;
            this.f131056g = interfaceC74590v;
            this.f131057h = str;
            this.f131058i = function0;
        }

        /* renamed from: k */
        public static final Unit m102597k(PropertyGalleryData propertyGalleryData, InterfaceC77835d interfaceC77835d, C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, String str, int i14) {
            ImageCarouselData imageCarouselData;
            String id4;
            RatePlan ratePlan;
            String id5;
            String id6;
            List<CarouselImageTrackingData> listM243520b = propertyGalleryData.m243520b();
            String trackingId = null;
            CarouselImageTrackingData carouselImageTrackingData = listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, 0) : null;
            List<ImageCarouselData> listM243525g = propertyGalleryData.m243525g();
            ImageCarouselData imageCarouselData2 = listM243525g != null ? (ImageCarouselData) CollectionsKt.m123365x0(listM243525g, 0) : null;
            List<ImageCarouselData> listM243525g2 = propertyGalleryData.m243525g();
            Integer numValueOf = listM243525g2 != null ? Integer.valueOf(listM243525g2.size()) : null;
            int cardIndex = propertyGalleryData.getCardIndex();
            PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
            Integer intOrNull = (propertyUnitM102221p == null || (id6 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id6);
            PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
            C34457u3.m102490d3(carouselImageTrackingData, imageCarouselData2, interfaceC77835d, 0, numValueOf, cardIndex, intOrNull, (ratePlanM102219n == null || (ratePlan = ratePlanM102219n.getRatePlan()) == null || (id5 = ratePlan.getId()) == null) ? null : StringsKt.toIntOrNull(id5), null, PropertyGalleryAnalyticsData.a.f316609k, 264, null);
            List<ImageCarouselData> listM243525g3 = propertyGalleryData.m243525g();
            int size = listM243525g3 != null ? listM243525g3.size() : 0;
            PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
            Integer intOrNull2 = (propertyUnitM102221p2 == null || (id4 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
            List<ImageCarouselData> listM243525g4 = propertyGalleryData.m243525g();
            if (listM243525g4 != null && (imageCarouselData = (ImageCarouselData) CollectionsKt.firstOrNull(listM243525g4)) != null) {
                trackingId = imageCarouselData.getTrackingId();
            }
            if (trackingId == null) {
                trackingId = "";
            }
            C34504y6.m102775q(interfaceC74590v, size, "PDP_ROOMS_AND_RATES", 0, trackingId, (272 & 16) != 0 ? "Product Details" : null, str, intOrNull2, i14, (272 & 256) != 0 ? "rooms_and_rates" : null);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m102598m(PropertyGalleryData propertyGalleryData, Function0 function0, InterfaceC77835d interfaceC77835d, C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, String str, int i14, int i15, boolean z14) {
            String trackingId;
            String id4;
            String id5;
            RatePlan ratePlan;
            String id6;
            String id7;
            List<ImageCarouselData> listM243525g = propertyGalleryData.m243525g();
            ImageCarouselData imageCarouselData = listM243525g != null ? (ImageCarouselData) CollectionsKt.m123365x0(listM243525g, i15) : null;
            if ((imageCarouselData != null ? imageCarouselData.getImageClickAction() : null) != null) {
                function0.invoke();
                List<CarouselImageTrackingData> listM243520b = propertyGalleryData.m243520b();
                CarouselImageTrackingData carouselImageTrackingData = listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, i15) : null;
                Integer numValueOf = Integer.valueOf(propertyGalleryData.m243525g().size());
                PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
                Integer intOrNull = (propertyUnitM102221p == null || (id7 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id7);
                PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
                C34457u3.m102490d3(carouselImageTrackingData, imageCarouselData, interfaceC77835d, i15, numValueOf, 0, intOrNull, (ratePlanM102219n == null || (ratePlan = ratePlanM102219n.getRatePlan()) == null || (id6 = ratePlan.getId()) == null) ? null : StringsKt.toIntOrNull(id6), null, PropertyGalleryAnalyticsData.a.f316611m, 288, null);
                if (z14) {
                    PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
                    Integer intOrNull2 = (propertyUnitM102221p2 == null || (id5 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
                    int size = propertyGalleryData.m243525g().size();
                    ImageCarouselData imageCarouselData2 = (ImageCarouselData) CollectionsKt.m123365x0(propertyGalleryData.m243525g(), i15);
                    trackingId = imageCarouselData2 != null ? imageCarouselData2.getTrackingId() : null;
                    C34504y6.m102773o(interfaceC74590v, size, "PDP_ROOMS_AND_RATES", i15, trackingId == null ? "" : trackingId, (272 & 16) != 0 ? "Product Details" : null, str, intOrNull2, i14, (272 & 256) != 0 ? "rooms_and_rates" : null);
                } else {
                    PropertyUnit propertyUnitM102221p3 = c34337j7.m102221p();
                    Integer intOrNull3 = (propertyUnitM102221p3 == null || (id4 = propertyUnitM102221p3.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
                    int size2 = propertyGalleryData.m243525g().size();
                    ImageCarouselData imageCarouselData3 = (ImageCarouselData) CollectionsKt.m123365x0(propertyGalleryData.m243525g(), i15);
                    trackingId = imageCarouselData3 != null ? imageCarouselData3.getTrackingId() : null;
                    C34504y6.m102779u(interfaceC74590v, size2, "PDP_ROOMS_AND_RATES", i15, trackingId == null ? "" : trackingId, str, intOrNull3, i14, (384 & 128) != 0 ? "Product Details" : null, (384 & 256) != 0 ? "rooms_and_rates" : null);
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m102599n(PropertyGalleryData propertyGalleryData, InterfaceC77835d interfaceC77835d, C34337j7 c34337j7, int i14, InterfaceC74590v interfaceC74590v, String str, int i15, int i16, AbstractC24579a swipeDirection) {
            ImageCarouselData imageCarouselData;
            String id4;
            String id5;
            ImageCarouselData imageCarouselData2;
            RatePlan ratePlan;
            String id6;
            String id7;
            Intrinsics.checkNotNullParameter(swipeDirection, "swipeDirection");
            List<CarouselImageTrackingData> listM243520b = propertyGalleryData.m243520b();
            String trackingId = null;
            CarouselImageTrackingData carouselImageTrackingData = listM243520b != null ? (CarouselImageTrackingData) CollectionsKt.m123365x0(listM243520b, i15) : null;
            List<ImageCarouselData> listM243525g = propertyGalleryData.m243525g();
            ImageCarouselData imageCarouselData3 = listM243525g != null ? (ImageCarouselData) CollectionsKt.m123365x0(listM243525g, i15) : null;
            List<ImageCarouselData> listM243525g2 = propertyGalleryData.m243525g();
            Integer numValueOf = listM243525g2 != null ? Integer.valueOf(listM243525g2.size()) : null;
            PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
            Integer intOrNull = (propertyUnitM102221p == null || (id7 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id7);
            PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
            C34457u3.m102490d3(carouselImageTrackingData, imageCarouselData3, interfaceC77835d, i15, numValueOf, 0, intOrNull, (ratePlanM102219n == null || (ratePlan = ratePlanM102219n.getRatePlan()) == null || (id6 = ratePlan.getId()) == null) ? null : StringsKt.toIntOrNull(id6), swipeDirection.getValue(), PropertyGalleryAnalyticsData.a.f316610l, 32, null);
            interfaceC77835d.publish(new RoomCardGallerySwipeSignal(null, new RoomCardGallerySwipeData(i14, i15), 1, null));
            List<ImageCarouselData> listM243525g3 = propertyGalleryData.m243525g();
            int size = listM243525g3 != null ? listM243525g3.size() : 0;
            List<ImageCarouselData> listM243525g4 = propertyGalleryData.m243525g();
            String trackingId2 = (listM243525g4 == null || (imageCarouselData2 = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g4, i16)) == null) ? null : imageCarouselData2.getTrackingId();
            String str2 = trackingId2 == null ? "" : trackingId2;
            PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
            C34504y6.m102777s(interfaceC74590v, size, "PDP_ROOMS_AND_RATES", i15, str2, (propertyUnitM102221p2 == null || (id5 = propertyUnitM102221p2.getId()) == null) ? null : StringsKt.toIntOrNull(id5), i14, (576 & 64) != 0 ? "Product Details" : null, str, swipeDirection.getAlternate(), (576 & 512) != 0 ? "rooms_and_rates" : null);
            List<ImageCarouselData> listM243525g5 = propertyGalleryData.m243525g();
            int size2 = listM243525g5 != null ? listM243525g5.size() : 0;
            PropertyUnit propertyUnitM102221p3 = c34337j7.m102221p();
            Integer intOrNull2 = (propertyUnitM102221p3 == null || (id4 = propertyUnitM102221p3.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
            List<ImageCarouselData> listM243525g6 = propertyGalleryData.m243525g();
            if (listM243525g6 != null && (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g6, i15)) != null) {
                trackingId = imageCarouselData.getTrackingId();
            }
            C34504y6.m102775q(interfaceC74590v, size2, "PDP_ROOMS_AND_RATES", i15, trackingId == null ? "" : trackingId, (272 & 16) != 0 ? "Product Details" : null, str, intOrNull2, i14, (272 & 256) != 0 ? "rooms_and_rates" : null);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m102600i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1421591276, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitImageView.<anonymous> (LodgingPropertyUnitCategorization.kt:2110)");
            }
            final PropertyGalleryData propertyGalleryDataM243529b = C77628d.m243529b(this.f131053d, this.f131054e);
            interfaceC3048a.mo12271u(1127615431);
            Modifier modifierM7574i = ((Boolean) interfaceC3048a.mo12231e(C3518q1.m15205a())).booleanValue() ? C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48167H4(interfaceC3048a, C18518c.f60318b)) : Modifier.INSTANCE;
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifierM7574i, 0.0f, 1, null), "PropertyUnitCategorizationPropertyGalleryCarousel");
            PropertyUnit propertyUnitM102221p = this.f131053d.m102221p();
            String str = (propertyUnitM102221p != null ? propertyUnitM102221p.getId() : null) + "roomsAndRateImpressionSignal";
            interfaceC3048a.mo12271u(1127634724);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(propertyGalleryDataM243529b) | interfaceC3048a.mo12203Q(this.f131055f) | interfaceC3048a.mo12203Q(this.f131053d) | interfaceC3048a.mo12203Q(this.f131056g) | interfaceC3048a.mo12268t(this.f131057h) | interfaceC3048a.mo12283y(this.f131054e);
            final InterfaceC77835d interfaceC77835d = this.f131055f;
            final C34337j7 c34337j7 = this.f131053d;
            final InterfaceC74590v interfaceC74590v = this.f131056g;
            final String str2 = this.f131057h;
            final int i15 = this.f131054e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: ig2.z3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34457u3.j.m102597k(propertyGalleryDataM243529b, interfaceC77835d, c34337j7, interfaceC74590v, str2, i15);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM15206a, str, null, false, false, false, null, (Function0) objMo12199O, 58, null);
            interfaceC3048a.mo12271u(1127690267);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(propertyGalleryDataM243529b) | interfaceC3048a.mo12268t(this.f131058i) | interfaceC3048a.mo12203Q(this.f131055f) | interfaceC3048a.mo12203Q(this.f131053d) | interfaceC3048a.mo12203Q(this.f131056g) | interfaceC3048a.mo12268t(this.f131057h) | interfaceC3048a.mo12283y(this.f131054e);
            final Function0<Unit> function0 = this.f131058i;
            final InterfaceC77835d interfaceC77835d2 = this.f131055f;
            final C34337j7 c34337j72 = this.f131053d;
            final InterfaceC74590v interfaceC74590v2 = this.f131056g;
            final String str3 = this.f131057h;
            final int i16 = this.f131054e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj2 = new Function2() { // from class: ig2.a4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return C34457u3.j.m102598m(propertyGalleryDataM243529b, function0, interfaceC77835d2, c34337j72, interfaceC74590v2, str3, i16, ((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(obj2);
                objMo12199O2 = obj2;
            }
            Function2 function2 = (Function2) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1127776355);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(propertyGalleryDataM243529b) | interfaceC3048a.mo12203Q(this.f131055f) | interfaceC3048a.mo12203Q(this.f131053d) | interfaceC3048a.mo12283y(this.f131054e) | interfaceC3048a.mo12203Q(this.f131056g) | interfaceC3048a.mo12268t(this.f131057h);
            final InterfaceC77835d interfaceC77835d3 = this.f131055f;
            final C34337j7 c34337j73 = this.f131053d;
            final int i17 = this.f131054e;
            final InterfaceC74590v interfaceC74590v3 = this.f131056g;
            final String str4 = this.f131057h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj3 = new Function3() { // from class: ig2.b4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return C34457u3.j.m102599n(propertyGalleryDataM243529b, interfaceC77835d3, c34337j73, i17, interfaceC74590v3, str4, ((Integer) obj4).intValue(), ((Integer) obj5).intValue(), (AbstractC24579a) obj6);
                    }
                };
                interfaceC3048a.mo12187I(obj3);
                objMo12199O3 = obj3;
            }
            interfaceC3048a.mo12262r();
            C77637m.m243543k(modifierM245735z, false, propertyGalleryDataM243529b, 0, 0, null, null, true, function2, (Function3) objMo12199O3, interfaceC3048a, 12582912, 122);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102600i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$k */
    public static final class k implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131059d;

        /* renamed from: e */
        public final /* synthetic */ C34337j7 f131060e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f131061f;

        /* renamed from: g */
        public final /* synthetic */ Function2<C21061g, Integer, Unit> f131062g;

        /* JADX WARN: Multi-variable type inference failed */
        public k(PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, C34337j7 c34337j7, Function1<? super AbstractC34493x6, Unit> function1, Function2<? super C21061g, ? super Integer, Unit> function2) {
            this.f131059d = propertyUnitCategorizationFeatureConfig;
            this.f131060e = c34337j7;
            this.f131061f = function1;
            this.f131062g = function2;
        }

        /* renamed from: a */
        public final void m102601a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2093890316, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.NonMicroRoomCardContent.<anonymous>.<anonymous> (LodgingPropertyUnitCategorization.kt:2047)");
            }
            PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f131059d;
            C34337j7 c34337j7 = this.f131060e;
            Function1<AbstractC34493x6, Unit> function1 = this.f131061f;
            Function2<C21061g, Integer, Unit> function2 = this.f131062g;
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
            C34462u8.m102670l(c34337j7, null, false, false, propertyUnitCategorizationFeatureConfig.getIsLoyaltyActive(), false, propertyUnitCategorizationFeatureConfig.getButtonLabel(), function1, null, interfaceC3048a, 384, 298);
            C34292fa.m102045Y(c34337j7, false, propertyUnitCategorizationFeatureConfig.getIsLoyaltyActive(), propertyUnitCategorizationFeatureConfig.getIsOneKeyLoyaltyEnabled(), false, propertyUnitCategorizationFeatureConfig.getButtonLabel(), function1, null, function2, interfaceC3048a, 48, 144);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12807j(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
            C34431s.m102354d(propertyUnitM102221p != null ? propertyUnitM102221p.getAvailabilityCallToAction() : null, null, interfaceC3048a, 0, 2);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102601a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$l */
    public static final class l implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyUnitCategorization f131063d;

        /* renamed from: e */
        public final /* synthetic */ String f131064e;

        /* renamed from: f */
        public final /* synthetic */ String f131065f;

        /* renamed from: g */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131066g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f131067h;

        /* renamed from: i */
        public final /* synthetic */ boolean f131068i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f131069j;

        /* renamed from: k */
        public final /* synthetic */ C45101d f131070k;

        /* renamed from: l */
        public final /* synthetic */ String f131071l;

        /* JADX WARN: Multi-variable type inference failed */
        public l(PropertyUnitCategorization propertyUnitCategorization, String str, String str2, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, C20475j c20475j, boolean z14, Function1<? super AbstractC65360e0, Unit> function1, C45101d c45101d, String str3) {
            this.f131063d = propertyUnitCategorization;
            this.f131064e = str;
            this.f131065f = str2;
            this.f131066g = propertyUnitCategorizationFeatureConfig;
            this.f131067h = c20475j;
            this.f131068i = z14;
            this.f131069j = function1;
            this.f131070k = c45101d;
            this.f131071l = str3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m102604i(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m102605k(C20475j c20475j, Function1 function1, AbstractC65360e0 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC65360e0.q) {
                c20475j.m59708g();
            }
            function1.invoke(action);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m102606h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-64814924, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.OfferCategoriesContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyUnitCategorization.kt:818)");
            }
            PropertyUnitCategorization propertyUnitCategorization = this.f131063d;
            String str = this.f131064e;
            String str2 = this.f131065f;
            PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f131066g;
            interfaceC3048a.mo12271u(-1801070350);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f131067h);
            final C20475j c20475j = this.f131067h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ig2.c4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34457u3.l.m102604i(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            boolean z14 = this.f131068i;
            interfaceC3048a.mo12271u(-1801062060);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f131067h) | interfaceC3048a.mo12268t(this.f131069j);
            final C20475j c20475j2 = this.f131067h;
            final Function1<AbstractC65360e0, Unit> function1 = this.f131069j;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ig2.d4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34457u3.l.m102605k(c20475j2, function1, (AbstractC65360e0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C52237v.m164293o(propertyUnitCategorization, str, str2, propertyUnitCategorizationFeatureConfig, function0, z14, null, (Function1) objMo12199O2, this.f131070k, this.f131071l, interfaceC3048a, C45101d.f181220g << 24, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102606h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$m */
    public static final class m implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MessagingResultTitle f131072d;

        /* renamed from: e */
        public final /* synthetic */ MessageResult f131073e;

        public m(MessagingResultTitle messagingResultTitle, MessageResult messageResult) {
            this.f131072d = messagingResultTitle;
            this.f131073e = messageResult;
        }

        /* renamed from: a */
        public final void m102607a(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            MessageResult messageResult;
            Unit unit;
            MessagingResultTitle messagingResultTitle;
            MessagingResultTitle.Icon icon;
            Icon icon2;
            MessagingResultTitle.Icon icon3;
            Icon icon4;
            MessagingResultTitle.EgdsMark egdsMark;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1380397576, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.OfferLevelMessageCard.<anonymous> (LodgingPropertyUnitCategorization.kt:697)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            String text = null;
            Modifier modifierM7561E = C2043r1.m7561E(companion2, null, false, 3, null);
            MessagingResultTitle messagingResultTitle2 = this.f131072d;
            MessageResult messageResult2 = this.f131073e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7561E);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierMo7513c = c2038p1.mo7513c(C1998d1.m7352o(companion2, 0.0f, 0.0f, c18518c.m48163H0(interfaceC3048a2, i16), 0.0f, 11, null), companion.m12806i());
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12802e(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierMo7513c);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Mark mark = (messagingResultTitle2 == null || (egdsMark = messagingResultTitle2.getEgdsMark()) == null) ? null : egdsMark.getMark();
            interfaceC3048a2.mo12271u(-1943418177);
            if (mark == null) {
                messageResult = messageResult2;
                i15 = 0;
                unit = null;
            } else {
                Modifier modifierM7587v = C2043r1.m7587v(C1998d1.m7352o(companion2, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a2, i16), 0.0f, 11, null), c18518c.m48306Z1(interfaceC3048a2, i16));
                i15 = 0;
                messageResult = messageResult2;
                interfaceC3048a2 = interfaceC3048a;
                C18430g0.m45932a(C62963h.m195970k(mark.getToken(), null, C18515R.drawable.icon__business_center, interfaceC3048a2, 0, 1), modifierM7587v, mark.getDescription(), interfaceC3048a2, 0, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1943418610);
            if (unit == null) {
                String token = (messagingResultTitle2 == null || (icon3 = messagingResultTitle2.getIcon()) == null || (icon4 = icon3.getIcon()) == null) ? null : icon4.getToken();
                interfaceC3048a2.mo12271u(-1943394303);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a2, i15, 1);
                interfaceC3048a2.mo12262r();
                C18472z.m46564b(new EGDSIconSpotlightAttributes(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__business_center, false, null, C34457u3.m102462X2((messagingResultTitle2 == null || (icon = messagingResultTitle2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getSpotLight()), 6, null), null, interfaceC3048a2, i15, 2);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, i15);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, i15);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String text2 = messagingResultTitle2 != null ? messagingResultTitle2.getText() : null;
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(text2 == null ? "" : text2, null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 42, null);
            AbstractC52077e.i iVar = AbstractC52077e.i.f208233b;
            int i17 = EGDSTypographyAttributes.f58720g;
            C18400a1.m45685a(null, eGDSTypographyAttributes, iVar, interfaceC3048a2, (AbstractC52077e.i.f208242k << 6) | (i17 << 3), 1);
            MessageResult.Subtitle subtitle = messageResult.getSubtitle();
            if (subtitle != null && (messagingResultTitle = subtitle.getMessagingResultTitle()) != null) {
                text = messagingResultTitle.getText();
            }
            C18400a1.m45685a(null, new EGDSTypographyAttributes(text == null ? "" : text, null, true, null, null, 0, 58, null), AbstractC52077e.p.f208300b, interfaceC3048a, (i17 << 3) | (AbstractC52077e.p.f208309k << 6), 1);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102607a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ig2.u3$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f131074d;

        /* renamed from: e */
        public /* synthetic */ Object f131075e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f131076f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f131077g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f131078h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f131079i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f131076f = interfaceC77835d;
            this.f131077g = coroutineContext;
            this.f131078h = function1;
            this.f131079i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            n nVar = new n(this.f131076f, this.f131077g, this.f131078h, this.f131079i, continuation);
            nVar.f131075e = obj;
            return nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f131074d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f131075e;
            this.f131076f.subscribe(Reflection.m123839c(C53095d.class), interfaceC84103o0, this.f131077g, this.f131078h, this.f131079i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$o */
    public static final class o implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyUnitCategorization f131080d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f131081e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f131082f;

        /* renamed from: g */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131083g;

        /* renamed from: h */
        public final /* synthetic */ String f131084h;

        /* renamed from: i */
        public final /* synthetic */ Function3<String, Boolean, PropertyUnitCategorization, Unit> f131085i;

        /* renamed from: j */
        public final /* synthetic */ C87203r f131086j;

        /* renamed from: k */
        public final /* synthetic */ UISPrimePageIdentity f131087k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f131088l;

        /* JADX WARN: Multi-variable type inference failed */
        public o(PropertyUnitCategorization propertyUnitCategorization, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC65360e0, Unit> function1, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, String str, Function3<? super String, ? super Boolean, ? super PropertyUnitCategorization, Unit> function3, C87203r c87203r, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d) {
            this.f131080d = propertyUnitCategorization;
            this.f131081e = abstractC46506w0;
            this.f131082f = function1;
            this.f131083g = propertyUnitCategorizationFeatureConfig;
            this.f131084h = str;
            this.f131085i = function3;
            this.f131086j = c87203r;
            this.f131087k = uISPrimePageIdentity;
            this.f131088l = abstractC76863d;
        }

        /* renamed from: a */
        public final void m102608a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(221683368, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyUnitCategorization.<anonymous> (LodgingPropertyUnitCategorization.kt:281)");
            }
            C34457u3.m102449U1(this.f131080d, this.f131081e, this.f131082f, this.f131083g, this.f131084h, this.f131085i, this.f131086j, this.f131087k, this.f131088l, interfaceC3048a, (UISPrimePageIdentity.f272094d << 21) | (AbstractC76863d.f311893d << 24), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102608a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingPropertyUnitCategorizationKt$PropertyUnitCategorization$gtProductViewModel$1$1$1", m123675f = "LodgingPropertyUnitCategorization.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ig2.u3$p */
    public static final class p extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f131089d;

        /* renamed from: e */
        public final /* synthetic */ C87203r f131090e;

        /* renamed from: f */
        public final /* synthetic */ String f131091f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f131092g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<ProductIdentifierInput> f131093h;

        /* renamed from: i */
        public final /* synthetic */ ContextInput f131094i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C87203r c87203r, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ProductIdentifierInput> abstractC46506w02, ContextInput contextInput, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f131090e = c87203r;
            this.f131091f = str;
            this.f131092g = abstractC46506w0;
            this.f131093h = abstractC46506w02;
            this.f131094i = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f131090e, this.f131091f, this.f131092g, this.f131093h, this.f131094i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f131089d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f131090e.m273968F3(this.f131091f, this.f131092g, this.f131093h, this.f131094i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ig2/u3$q", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$q */
    public static final class q implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C87203r f131095a;

        public q(C87203r c87203r) {
            this.f131095a = c87203r;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C87203r c87203r = this.f131095a;
            if (c87203r != null) {
                c87203r.m273981t3();
            }
        }
    }

    /* compiled from: UpgradeNudgeManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$r */
    public static final class r implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C79482l f131096d;

        /* renamed from: e */
        public final /* synthetic */ PropertyUnitCategorization f131097e;

        /* renamed from: f */
        public final /* synthetic */ Ref.BooleanRef f131098f;

        /* renamed from: g */
        public final /* synthetic */ String f131099g;

        /* renamed from: h */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131100h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f131101i;

        /* renamed from: j */
        public final /* synthetic */ boolean f131102j;

        /* renamed from: k */
        public final /* synthetic */ boolean f131103k;

        /* renamed from: l */
        public final /* synthetic */ String f131104l;

        /* renamed from: m */
        public final /* synthetic */ C87203r f131105m;

        public r(C79482l c79482l, PropertyUnitCategorization propertyUnitCategorization, Ref.BooleanRef booleanRef, String str, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, boolean z14, boolean z15, String str2, C87203r c87203r) {
            this.f131096d = c79482l;
            this.f131097e = propertyUnitCategorization;
            this.f131098f = booleanRef;
            this.f131099g = str;
            this.f131100h = propertyUnitCategorizationFeatureConfig;
            this.f131101i = function1;
            this.f131102j = z14;
            this.f131103k = z15;
            this.f131104l = str2;
            this.f131105m = c87203r;
        }

        /* renamed from: a */
        public final void m102609a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1839920318, i14, -1, "com.eg.shareduicomponents.lodging.upgrades.nudges.ProvideIfNonNull.<anonymous>.<anonymous> (UpgradeNudgeManager.kt:67)");
            }
            interfaceC3048a.mo12271u(1668042960);
            interfaceC3048a.mo12271u(1854922379);
            if (this.f131096d != null) {
                this.f131096d.m250635a(this.f131097e, C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())));
            }
            interfaceC3048a.mo12262r();
            if (this.f131097e.getExperimentalOfferCategoriesSection() != null) {
                interfaceC3048a.mo12271u(1668469922);
                this.f131098f.f160321d = true;
                C34457u3.m102397H1(this.f131099g, this.f131097e, this.f131100h, this.f131101i, this.f131102j, this.f131103k, this.f131104l, null, interfaceC3048a, 0, 128);
                interfaceC3048a.mo12262r();
            } else {
                List<PropertyUnitCategorization.CategorizedListing> listM221089b = this.f131097e.m221089b();
                if (listM221089b == null || listM221089b.isEmpty() || !this.f131100h.getShouldShowCategorizedListing()) {
                    interfaceC3048a.mo12271u(1669790057);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(1669187510);
                    this.f131098f.f160321d = true;
                    C34457u3.m102518k2(this.f131097e, this.f131099g, this.f131100h, this.f131104l, false, this.f131102j, this.f131101i, this.f131103k, this.f131105m, interfaceC3048a, 0, 16);
                    interfaceC3048a.mo12262r();
                }
            }
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102609a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$s */
    public /* synthetic */ class s extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public s(Object obj) {
            super(1, obj, C34253c7.class, "onFilterChange", "onFilterChange(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(int i14) {
            ((C34253c7) this.receiver).m101984I3(i14);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$t */
    public /* synthetic */ class t extends FunctionReferenceImpl implements Function0<Unit> {
        public t(Object obj) {
            super(0, obj, C34253c7.class, "triggerImpressionAnalytics", "triggerImpressionAnalytics()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C34253c7) this.receiver).m101986K3();
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$u */
    public /* synthetic */ class u extends FunctionReferenceImpl implements Function0<Unit> {
        public u(Object obj) {
            super(0, obj, C34253c7.class, "onShowMoreRooms", "onShowMoreRooms()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C34253c7) this.receiver).m101985J3();
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ig2/u3$v", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$v */
    public static final class v implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C34253c7 f131106a;

        public v(C34253c7 c34253c7) {
            this.f131106a = c34253c7;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f131106a.m101989z3();
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.u3$w */
    public static final class w implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f131107d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f131108e;

        /* renamed from: f */
        public final /* synthetic */ PricingCoachMarkTnlFields f131109f;

        /* renamed from: g */
        public final /* synthetic */ boolean f131110g;

        /* renamed from: h */
        public final /* synthetic */ List<PropertyUnitCategorization.CategorizedListing> f131111h;

        /* renamed from: i */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f131112i;

        /* renamed from: j */
        public final /* synthetic */ boolean f131113j;

        /* renamed from: k */
        public final /* synthetic */ String f131114k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC45099b f131115l;

        /* renamed from: m */
        public final /* synthetic */ String f131116m;

        /* renamed from: n */
        public final /* synthetic */ boolean f131117n;

        /* renamed from: o */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f131118o;

        /* renamed from: p */
        public final /* synthetic */ PriceSummaryActionPatternObject f131119p;

        /* renamed from: q */
        public final /* synthetic */ C87203r f131120q;

        /* JADX WARN: Multi-variable type inference failed */
        public w(boolean z14, Modifier modifier, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, boolean z15, List<PropertyUnitCategorization.CategorizedListing> list, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, boolean z16, String str, InterfaceC45099b interfaceC45099b, String str2, boolean z17, Function1<? super AbstractC65360e0, Unit> function1, PriceSummaryActionPatternObject priceSummaryActionPatternObject, C87203r c87203r) {
            this.f131107d = z14;
            this.f131108e = modifier;
            this.f131109f = pricingCoachMarkTnlFields;
            this.f131110g = z15;
            this.f131111h = list;
            this.f131112i = propertyUnitCategorizationFeatureConfig;
            this.f131113j = z16;
            this.f131114k = str;
            this.f131115l = interfaceC45099b;
            this.f131116m = str2;
            this.f131117n = z17;
            this.f131118o = function1;
            this.f131119p = priceSummaryActionPatternObject;
            this.f131120q = c87203r;
        }

        /* renamed from: C */
        public static final void m102610C(InterfaceC53434f1 interfaceC53434f1, int i14) {
            interfaceC53434f1.setIntValue(i14);
        }

        /* renamed from: D */
        public static final long m102611D(InterfaceC53449i1<C21061g> interfaceC53449i1) {
            return interfaceC53449i1.getValue().getPackedValue();
        }

        /* renamed from: E */
        public static final void m102612E(InterfaceC53449i1<C21061g> interfaceC53449i1, long j14) {
            interfaceC53449i1.setValue(C21061g.m61887d(j14));
        }

        /* renamed from: m */
        public static final C21061g m102617m(InterfaceC53449i1<C21061g> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: n */
        public static final Unit m102618n(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C21061g c21061g, C21061g c21061g2) {
            m102620v(interfaceC53449i1, c21061g);
            m102612E(interfaceC53449i12, c21061g2.getPackedValue());
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m102619r(C21061g c21061g, C21061g c21061g2) {
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final void m102620v(InterfaceC53449i1<C21061g> interfaceC53449i1, C21061g c21061g) {
            interfaceC53449i1.setValue(c21061g);
        }

        /* renamed from: w */
        public static final C42765n m102621w(InterfaceC53449i1 interfaceC53449i1, boolean z14, float f14, InterfaceC53449i1 interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, InterfaceC42755d offset) {
            long jM134818a;
            Intrinsics.checkNotNullParameter(offset, "$this$offset");
            C21061g c21061gM102617m = m102617m(interfaceC53449i1);
            if (c21061gM102617m != null) {
                long packedValue = c21061gM102617m.getPackedValue();
                jM134818a = C42766o.m134819a(z14 ? C38171b.m114355d(C21061g.m61896m(packedValue) * f14) : C38171b.m114355d(C21061g.m61896m(packedValue)), C38171b.m114355d((C21061g.m61897n(packedValue) - C21061g.m61897n(m102611D(interfaceC53449i12))) - m102623y(interfaceC53434f1)));
            } else {
                jM134818a = C42765n.INSTANCE.m134818a();
            }
            return C42765n.m134802b(jM134818a);
        }

        /* renamed from: x */
        public static final Unit m102622x(InterfaceC53434f1 interfaceC53434f1, int i14) {
            m102610C(interfaceC53434f1, i14);
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final int m102623y(InterfaceC53434f1 interfaceC53434f1) {
            return interfaceC53434f1.getIntValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m102624k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:117:0x0433  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x043a  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x04f9  */
        /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m102624k(androidx.compose.runtime.InterfaceC3048a r39, int r40) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 1277
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.w.m102624k(androidx.compose.runtime.a, int):void");
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingPropertyUnitCategorizationKt$PublishAnchorPriceSignal$1$1", m123675f = "LodgingPropertyUnitCategorization.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ig2.u3$x */
    public static final class x extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f131121d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f131122e;

        /* renamed from: f */
        public final /* synthetic */ String f131123f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(InterfaceC77835d interfaceC77835d, String str, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f131122e = interfaceC77835d;
            this.f131123f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new x(this.f131122e, this.f131123f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f131121d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f131122e.publish(new C74248l(new C74248l.Payload(this.f131123f)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((x) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ig2.u3$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f131124d;

        /* renamed from: e */
        public /* synthetic */ Object f131125e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f131126f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f131127g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f131128h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f131129i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f131126f = interfaceC77835d;
            this.f131127g = coroutineContext;
            this.f131128h = function1;
            this.f131129i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            y yVar = new y(this.f131126f, this.f131127g, this.f131128h, this.f131129i, continuation);
            yVar.f131125e = obj;
            return yVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f131124d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f131125e;
            this.f131126f.subscribe(Reflection.m123839c(PropertyUnitSignal.class), interfaceC84103o0, this.f131127g, this.f131128h, this.f131129i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.u3$z */
    public /* synthetic */ class z {

        /* renamed from: a */
        public static final /* synthetic */ int[] f131130a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f131131b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f131132c;

        static {
            int[] iArr = new int[PropertyGalleryAnalyticsData.a.values().length];
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316609k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316611m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PropertyGalleryAnalyticsData.a.f316610l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f131130a = iArr;
            int[] iArr2 = new int[EnumC34258d0.values().length];
            try {
                iArr2[EnumC34258d0.f130226d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC34258d0.f130227e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC34258d0.f130228f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC34258d0.f130229g.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f131131b = iArr2;
            int[] iArr3 = new int[vh1.values().length];
            try {
                iArr3[vh1.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[vh1.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[vh1.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            f131132c = iArr3;
        }
    }

    /* renamed from: A0 */
    public static final void m102368A0(C20475j c20475j, InterfaceC53449i1<RatePlan> interfaceC53449i1) {
        m102380D0(interfaceC53449i1, null);
        c20475j.m59708g();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: A1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102369A1(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r24, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102369A1(ig2.j7, kotlin.jvm.functions.Function1, ig2.w6, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2  */
    /* renamed from: A2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102370A2(final java.lang.String r5, final vj0.InterfaceC77835d r6, androidx.compose.runtime.InterfaceC3048a r7, final int r8, final int r9) {
        /*
            r0 = -1735936998(0xffffffff9887b41a, float:-3.507854E-24)
            androidx.compose.runtime.a r7 = r7.mo12172C(r0)
            r1 = r9 & 1
            r2 = 4
            if (r1 == 0) goto Lf
            r1 = r8 | 6
            goto L1f
        Lf:
            r1 = r8 & 6
            if (r1 != 0) goto L1e
            boolean r1 = r7.mo12268t(r5)
            if (r1 == 0) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = 2
        L1c:
            r1 = r1 | r8
            goto L1f
        L1e:
            r1 = r8
        L1f:
            r3 = r8 & 48
            if (r3 != 0) goto L33
            r3 = r9 & 2
            if (r3 != 0) goto L30
            boolean r3 = r7.mo12203Q(r6)
            if (r3 == 0) goto L30
            r3 = 32
            goto L32
        L30:
            r3 = 16
        L32:
            r1 = r1 | r3
        L33:
            r3 = r1 & 19
            r4 = 18
            if (r3 != r4) goto L45
            boolean r3 = r7.mo12229d()
            if (r3 != 0) goto L40
            goto L45
        L40:
            r7.mo12256p()
            goto Lb5
        L45:
            r7.mo12207S()
            r3 = r8 & 1
            if (r3 == 0) goto L5d
            boolean r3 = r7.mo12259q()
            if (r3 == 0) goto L53
            goto L5d
        L53:
            r7.mo12256p()
            r3 = r9 & 2
            if (r3 == 0) goto L6c
        L5a:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
            goto L6c
        L5d:
            r3 = r9 & 2
            if (r3 == 0) goto L6c
            n0.u1 r6 = rz2.C66903q.m209713L()
            java.lang.Object r6 = r7.mo12231e(r6)
            vj0.d r6 = (vj0.InterfaceC77835d) r6
            goto L5a
        L6c:
            r7.mo12189J()
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L7b
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PublishAnchorPriceSignal (LodgingPropertyUnitCategorization.kt:475)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r3, r4)
        L7b:
            r0 = -194174907(0xfffffffff46d2045, float:-7.5148246E31)
            r7.mo12271u(r0)
            boolean r0 = r7.mo12203Q(r6)
            r1 = r1 & 14
            if (r1 != r2) goto L8b
            r2 = 1
            goto L8c
        L8b:
            r2 = 0
        L8c:
            r0 = r0 | r2
            java.lang.Object r2 = r7.mo12199O()
            if (r0 != 0) goto L9b
            androidx.compose.runtime.a$a r0 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r0 = r0.m12453a()
            if (r2 != r0) goto La4
        L9b:
            ig2.u3$x r2 = new ig2.u3$x
            r0 = 0
            r2.<init>(r6, r5, r0)
            r7.mo12187I(r2)
        La4:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r7.mo12262r()
            kotlin.C90423g0.m167427g(r5, r2, r7, r1)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto Lb5
            androidx.compose.runtime.C3049b.m12471R()
        Lb5:
            n0.i2 r7 = r7.mo12181F()
            if (r7 == 0) goto Lc3
            ig2.l2 r0 = new ig2.l2
            r0.<init>()
            r7.mo12535a(r0)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102370A2(java.lang.String, vj0.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B0 */
    public static final void m102372B0(InterfaceC53449i1<EnumC34258d0> interfaceC53449i1) {
        m102396H0(interfaceC53449i1, EnumC34258d0.f130229g);
    }

    /* renamed from: B1 */
    public static final Unit m102373B1(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: B2 */
    public static final Unit m102374B2(String str, InterfaceC77835d interfaceC77835d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102370A2(str, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final RatePlan m102376C0(InterfaceC53449i1<RatePlan> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: C1 */
    public static final Unit m102377C1(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v) {
        C34431s.m102358h(c34337j7.getData().m220238p(), interfaceC74590v);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7 A[LOOP:0: B:75:0x00e1->B:77:0x00e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0117  */
    /* renamed from: C2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102378C2(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r15, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r16, androidx.compose.p019ui.Modifier r17, p396l2.C42759h r18, boolean r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102378C2(ig2.j7, tz2.v, androidx.compose.ui.Modifier, l2.h, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D0 */
    public static final void m102380D0(InterfaceC53449i1<RatePlan> interfaceC53449i1, RatePlan ratePlan) {
        interfaceC53449i1.setValue(ratePlan);
    }

    /* renamed from: D1 */
    public static final Unit m102381D1(C34337j7 c34337j7, Function1 function1, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102369A1(c34337j7, function1, propertyUnitCategorizationFeatureConfig, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D2 */
    public static final Unit m102382D2(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, Modifier modifier, C42759h c42759h, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102378C2(c34337j7, interfaceC74590v, modifier, c42759h, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final boolean m102384E0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E1 */
    public static final void m102385E1(@NotNull final PropertyUnitCategorizationFeatureConfig featureConfig, @NotNull final Function1<? super AbstractC65360e0, Unit> interaction, @NotNull final Function1<? super AbstractC34493x6, Unit> reserveButtonHandler, @NotNull final Function0<Unit> dismiss, @NotNull final String propertyId, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(reserveButtonHandler, "reserveButtonHandler");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1688639198);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(featureConfig) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reserveButtonHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismiss) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1688639198, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.NudgeRoomDetails (LodgingPropertyUnitCategorization.kt:1734)");
            }
            C34337j7 c34337j7 = ((C79482l) interfaceC3048aMo12172C.mo12231e(C79484n.m250641c())).get_ratePlanViewModel();
            if (c34337j7 != null) {
                int i16 = i15;
                boolean isLoyaltyActive = featureConfig.getIsLoyaltyActive();
                boolean isTabletMode = featureConfig.getIsTabletMode();
                String buttonLabel = featureConfig.getButtonLabel();
                interfaceC3048aMo12172C.mo12271u(2013914310);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.l1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34457u3.m102389F1(((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i17 = i16 << 15;
                C60035i.m187499e(c34337j7, isLoyaltyActive, isTabletMode, buttonLabel, propertyId, 0, (Function1) objMo12199O, reserveButtonHandler, dismiss, false, interaction, interfaceC3048aMo12172C, (57344 & i16) | 1769472 | (29360128 & i17) | (i17 & 234881024), (i16 >> 3) & 14, 512);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102393G1(featureConfig, interaction, reserveButtonHandler, dismiss, propertyId, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E2 */
    public static final Unit m102386E2(InterfaceC74590v interfaceC74590v, C34337j7 c34337j7) {
        RatePlan ratePlan;
        String id4;
        String id5;
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        Integer intOrNull2 = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        C34504y6.m102770l(interfaceC74590v, intOrNull2, intOrNull, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final void m102388F0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F1 */
    public static final Unit m102389F1(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: F2 */
    public static final Unit m102390F2(C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, Modifier modifier, C42759h c42759h, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102378C2(c34337j7, interfaceC74590v, modifier, c42759h, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final EnumC34258d0 m102392G0(InterfaceC53449i1<EnumC34258d0> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: G1 */
    public static final Unit m102393G1(PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, Function1 function12, Function0 function0, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102385E1(propertyUnitCategorizationFeatureConfig, function1, function12, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G2 */
    public static final void m102394G2(final Modifier modifier, String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1066077701);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1066077701, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.ShowMoreRoomsToggleButton (LodgingPropertyUnitCategorization.kt:998)");
            }
            if (StringsKt.m130339n0(str)) {
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                str2 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, str, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null), function0, modifier, null, interfaceC3048a2, ((i16 >> 3) & 112) | ((i16 << 6) & 896), 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.o3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102398H2(modifier, str2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final void m102396H0(InterfaceC53449i1<EnumC34258d0> interfaceC53449i1, EnumC34258d0 enumC34258d0) {
        interfaceC53449i1.setValue(enumC34258d0);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010f  */
    /* renamed from: H1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102397H1(final java.lang.String r32, final sy.PropertyUnitCategorization r33, final ig2.PropertyUnitCategorizationFeatureConfig r34, final kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r35, final boolean r36, final boolean r37, final java.lang.String r38, androidx.compose.p019ui.Modifier r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102397H1(java.lang.String, sy.np, ig2.w6, kotlin.jvm.functions.Function1, boolean, boolean, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H2 */
    public static final Unit m102398H2(Modifier modifier, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102394G2(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final int m102400I0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: I1 */
    public static final Unit m102401I1(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: I2 */
    public static final void m102402I2(final InterfaceC77835d interfaceC77835d, final Function1<? super AbstractC65360e0, Unit> function1, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1929547839);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1929547839, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.SubscribeToRoomsAndRatesSignal (LodgingPropertyUnitCategorization.kt:512)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(639713895);
            boolean z14 = true;
            boolean z15 = ((i15 & 896) == 256) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ig2.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34457u3.m102406J2(str, function1, (PropertyUnitSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            int i16 = i15;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            if ((((i16 & 14) ^ 6) <= 4 || !interfaceC3048aMo12172C.mo12203Q(interfaceC77835d)) && (i16 & 6) != 4) {
                z14 = false;
            }
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | z14 | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                y yVar = new y(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(yVar);
                objMo12199O3 = yVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(coroutineScope, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.p2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102410K2(interfaceC77835d, function1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J0 */
    public static final void m102404J0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* renamed from: J1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit m102405J1(sy.PropertyUnitCategorization r13, kotlin.C20475j r14, tz2.InterfaceC74590v r15, java.lang.String r16, ig2.PropertyUnitCategorizationFeatureConfig r17, boolean r18, kotlin.jvm.functions.Function1 r19, lr1.C45101d r20, java.lang.String r21, java.lang.String r22) {
        /*
            r2 = r22
            java.lang.String r0 = "actionId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            sy.np$f r0 = r13.getExperimentalOfferCategoriesSection()
            r10 = 0
            if (r0 == 0) goto L13
            sy.da r0 = r0.getOfferCategoriesSection()
            goto L14
        L13:
            r0 = r10
        L14:
            if (r0 == 0) goto L53
            sy.da$j r0 = r0.getShoppingJoinListContainer()
            if (r0 == 0) goto L53
            java.util.List r0 = r0.m219602a()
            if (r0 == 0) goto L53
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L48
            java.lang.Object r1 = r0.next()
            r3 = r1
            sy.da$a r3 = (sy.OfferCategoriesSection.Action) r3
            sy.y8 r3 = r3.getLodgingShoppingNavigateToOverlay()
            if (r3 == 0) goto L40
            java.lang.String r3 = r3.getActionId()
            goto L41
        L40:
            r3 = r10
        L41:
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r2)
            if (r3 == 0) goto L28
            goto L49
        L48:
            r1 = r10
        L49:
            sy.da$a r1 = (sy.OfferCategoriesSection.Action) r1
            if (r1 == 0) goto L53
            sy.y8 r0 = r1.getLodgingShoppingNavigateToOverlay()
            r11 = r0
            goto L54
        L53:
            r11 = r10
        L54:
            cq1.f r12 = new cq1.f
            ig2.u3$l r0 = new ig2.u3$l
            r1 = r13
            r5 = r14
            r3 = r16
            r4 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r13 = -64814924(0xfffffffffc2300b4, float:-3.3854346E36)
            r1 = 1
            v0.a r13 = p658v0.C76975c.m241306c(r13, r1, r0)
            r0 = 5
            r1 = 0
            r2 = 0
            r3 = 0
            r18 = r13
            r20 = r0
            r21 = r1
            r17 = r2
            r19 = r3
            r16 = r12
            r16.<init>(r17, r18, r19, r20, r21)
            r13 = r16
            r0 = 6
            r2 = 0
            r17 = r13
            r16 = r14
            r20 = r0
            r18 = r2
            kotlin.C20475j.m59705i(r16, r17, r18, r19, r20, r21)
            if (r11 == 0) goto L9f
            sy.y8$a r13 = r11.getAnalytics()
            if (r13 == 0) goto L9f
            ke.l r10 = r13.getClientSideAnalytics()
        L9f:
            s72.C68042r.m213549l(r15, r10)
            kotlin.Unit r13 = kotlin.Unit.f159932a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102405J1(sy.np, cq1.j, tz2.v, java.lang.String, ig2.w6, boolean, kotlin.jvm.functions.Function1, lr1.d, java.lang.String, java.lang.String):kotlin.Unit");
    }

    /* renamed from: J2 */
    public static final Unit m102406J2(String str, Function1 function1, PropertyUnitSignal roomsAndRatesData) {
        PropertyGalleryAnalyticsData.a interaction;
        Intrinsics.checkNotNullParameter(roomsAndRatesData, "roomsAndRatesData");
        Pair<String, String> pairM102475a3 = m102475a3(roomsAndRatesData);
        String strM122971f = pairM102475a3.m122971f();
        String strM122970e = pairM102475a3.m122970e();
        RoomsAndRatesImageData payload = roomsAndRatesData.getPayload();
        Integer imageIndex = payload != null ? payload.getImageIndex() : null;
        RoomsAndRatesImageData payload2 = roomsAndRatesData.getPayload();
        Integer imageListSize = payload2 != null ? payload2.getImageListSize() : null;
        RoomsAndRatesImageData payload3 = roomsAndRatesData.getPayload();
        String imageId = payload3 != null ? payload3.getImageId() : null;
        RoomsAndRatesImageData payload4 = roomsAndRatesData.getPayload();
        CarouselImageTrackingData carouselImageTrackingData = new CarouselImageTrackingData(imageId, payload4 != null ? payload4.getTrackingId() : null);
        RoomsAndRatesImageData payload5 = roomsAndRatesData.getPayload();
        if (payload5 == null || (interaction = payload5.getInteraction()) == null) {
            interaction = PropertyGalleryAnalyticsData.a.f316619u;
        }
        function1.invoke(new AbstractC65360e0.n(new PropertyGalleryAnalyticsData(strM122971f, str, strM122970e, imageIndex, imageListSize, null, carouselImageTrackingData, interaction, 32, null)));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m102408K0(int i14, InterfaceC53434f1 interfaceC53434f1, RoomCardGallerySwipeSignal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RoomCardGallerySwipeData payload = it.getPayload();
        if (payload != null && i14 == payload.getCardIndex() && interfaceC53434f1.getIntValue() != it.getPayload().getImageIndex()) {
            interfaceC53434f1.setIntValue(it.getPayload().getImageIndex());
        }
        return Unit.f159932a;
    }

    /* renamed from: K1 */
    public static final Unit m102409K1(String str, PropertyUnitCategorization propertyUnitCategorization, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, boolean z14, boolean z15, String str2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102397H1(str, propertyUnitCategorization, propertyUnitCategorizationFeatureConfig, function1, z14, z15, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K2 */
    public static final Unit m102410K2(InterfaceC77835d interfaceC77835d, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102402I2(interfaceC77835d, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m102412L0(C20520z c20520z, Function1 function1, InterfaceC53449i1 interfaceC53449i1, C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1, String str, int i14, String str2, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, C87203r c87203r, InterfaceC53434f1 interfaceC53434f12, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, InterfaceC77835d interfaceC77835d, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, AbstractC34493x6 action, boolean z15) {
        InterfaceC74590v interfaceC74590v2;
        LodgingCardShoppingButton lodgingCardShoppingButton;
        String actionId;
        Unit unit;
        Intrinsics.checkNotNullParameter(action, "action");
        m102372B0(interfaceC53449i1);
        c20520z.m59847g();
        if (action instanceof AbstractC34493x6.c) {
            AbstractC34493x6.c cVar = (AbstractC34493x6.c) action;
            RatePlan.ShoppingButton shoppingButton = cVar.getRatePlan().getShoppingButton();
            if (shoppingButton == null || (lodgingCardShoppingButton = shoppingButton.getLodgingCardShoppingButton()) == null || (actionId = lodgingCardShoppingButton.getActionId()) == null) {
                interfaceC74590v2 = interfaceC74590v;
            } else {
                PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
                interfaceC74590v2 = interfaceC74590v;
                if (propertyUnitM102221p != null) {
                    C34471v6.m102684a(propertyUnitM102221p, actionId, function1, interfaceC74590v2);
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                }
            }
            m102572y0(c34337j7, interfaceC53434f1, interfaceC74590v2, str, i14, str2, propertyUnitCategorizationFeatureConfig, c87203r, interfaceC53434f12, interfaceC53449i12, interfaceC53449i13, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, cVar.getRatePlan(), z15);
        } else if (action instanceof AbstractC34493x6.a) {
            function1.invoke(AbstractC65360e0.d.f261899a);
        } else if (action instanceof AbstractC34493x6.d) {
            function1.invoke(AbstractC65360e0.t.f261923a);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* renamed from: L1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102413L1(@org.jetbrains.annotations.NotNull final p497oy.MessageResult r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            r0 = r23
            r1 = r26
            r2 = r27
            java.lang.String r3 = "messageResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = -1621232967(0xffffffff9f5df2b9, float:-4.6999346E-20)
            r4 = r25
            androidx.compose.runtime.a r7 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L1b
            r4 = r1 | 6
            goto L2b
        L1b:
            r4 = r1 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r7.mo12203Q(r0)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r1
            goto L2b
        L2a:
            r4 = r1
        L2b:
            r5 = r2 & 2
            if (r5 == 0) goto L34
            r4 = r4 | 48
        L31:
            r6 = r24
            goto L46
        L34:
            r6 = r1 & 48
            if (r6 != 0) goto L31
            r6 = r24
            boolean r8 = r7.mo12268t(r6)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L43:
            r8 = 16
        L45:
            r4 = r4 | r8
        L46:
            r8 = r4 & 19
            r9 = 18
            if (r8 != r9) goto L57
            boolean r8 = r7.mo12229d()
            if (r8 != 0) goto L53
            goto L57
        L53:
            r7.mo12256p()
            goto Lbf
        L57:
            if (r5 == 0) goto L5d
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r10 = r5
            goto L5e
        L5d:
            r10 = r6
        L5e:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L6a
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.OfferLevelMessageCard (LodgingPropertyUnitCategorization.kt:687)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L6a:
            oy.z9$f r3 = r0.getTitle()
            r4 = 0
            if (r3 == 0) goto L76
            oy.la r3 = r3.getMessagingResultTitle()
            goto L77
        L76:
            r3 = r4
        L77:
            r5 = 0
            r6 = 1
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.C2043r1.m7573h(r10, r5, r6, r4)
            sb3.c r16 = sb3.EnumC68178c.f272728e
            sb3.b r13 = sb3.EnumC68177b.f272713e
            sb3.d r12 = new sb3.d
            ig2.u3$m r4 = new ig2.u3$m
            r4.<init>(r3, r0)
            r3 = 54
            r8 = 1380397576(0x52473208, float:2.13884469E11)
            v0.a r20 = p658v0.C76975c.m241308e(r8, r6, r4, r7, r3)
            r21 = 2
            r22 = 0
            r18 = 1
            r19 = 0
            r17 = r12
            r17.<init>(r18, r19, r20, r21, r22)
            sb3.a r11 = new sb3.a
            r19 = 108(0x6c, float:1.51E-43)
            r20 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            int r8 = sb3.EGDSCardAttributes.f272704i
            r9 = 4
            r6 = 0
            r4 = r11
            com.expediagroup.egds.components.core.composables.C18436j.m46018h(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lbe
            androidx.compose.runtime.C3049b.m12471R()
        Lbe:
            r6 = r10
        Lbf:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lcd
            ig2.n3 r4 = new ig2.n3
            r4.<init>()
            r3.mo12535a(r4)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102413L1(oy.z9, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M0 */
    public static final Unit m102416M0(InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, InterfaceC53449i1 interfaceC53449i1) {
        RatePlan ratePlan;
        String id4;
        String id5;
        m102396H0(interfaceC53449i1, EnumC34258d0.f130226d);
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = null;
        Integer intOrNull2 = (propertyUnitM102221p == null || (id5 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id5);
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null && (id4 = ratePlan.getId()) != null) {
            intOrNull = StringsKt.toIntOrNull(id4);
        }
        C34504y6.m102760b(interfaceC74590v, intOrNull2, intOrNull, null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: M1 */
    public static final Unit m102417M1(MessageResult messageResult, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102413L1(messageResult, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m102420N0(InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, InterfaceC53449i1 interfaceC53449i1) {
        RatePlan ratePlan;
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        String id4 = null;
        String id5 = propertyUnitM102221p != null ? propertyUnitM102221p.getId() : null;
        PropertyUnit.RatePlan ratePlanM102219n = c34337j7.m102219n();
        if (ratePlanM102219n != null && (ratePlan = ratePlanM102219n.getRatePlan()) != null) {
            id4 = ratePlan.getId();
        }
        C34504y6.m102762d(interfaceC74590v, id5, id4, null, null, null, 28, null);
        m102396H0(interfaceC53449i1, c34337j7.m102189D() ? EnumC34258d0.f130228f : EnumC34258d0.f130227e);
        return Unit.f159932a;
    }

    /* renamed from: N1 */
    public static final void m102421N1(final List<PropertyUnitCategorization.OfferLevelMessage> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        float fM48120B5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1025610063);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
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
            if (C3049b.m12463J()) {
                C3049b.m12472S(1025610063, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.OfferLevelMessagesContainer (LodgingPropertyUnitCategorization.kt:655)");
            }
            boolean zM109007d = C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            if (!list.isEmpty()) {
                if (zM109007d) {
                    interfaceC3048aMo12172C.mo12271u(1126683197);
                    fM48120B5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1126684669);
                    fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifier, fM48120B5, 0.0f, 2, null), "OfferLevelMessagesContainerColumn");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                interfaceC3048aMo12172C.mo12271u(1676118403);
                List<PropertyUnitCategorization.OfferLevelMessage> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                for (PropertyUnitCategorization.OfferLevelMessage offerLevelMessage : list2) {
                    interfaceC3048aMo12172C.mo12271u(1676119598);
                    m102413L1(offerLevelMessage.getMessageResult(), C3519q2.m15206a(Modifier.INSTANCE, "OfferLevelMessagesContainerOfferLevelMessageCard"), interfaceC3048aMo12172C, 48, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(Unit.f159932a);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.k3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102425O1(list, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O0 */
    public static final Unit m102424O0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        m102404J0(interfaceC53434f1, i14);
        return Unit.f159932a;
    }

    /* renamed from: O1 */
    public static final Unit m102425O1(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102421N1(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final boolean m102428P0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P1 */
    public static final void m102429P1(final InterfaceC2039q interfaceC2039q, final PropertyUnitCategorization propertyUnitCategorization, final Function1<? super AbstractC65360e0, Unit> function1, final boolean z14, final boolean z15, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        UISPrimePageIdentity uISPrimePageIdentity2;
        float fM48120B5;
        boolean z16;
        PropertyUnitCategorization.PointsToggle pointsToggle;
        UiToggle uiToggle;
        final UISPrimePageIdentity uISPrimePageIdentity3;
        float fM48120B52;
        UISPrimePageIdentity uISPrimePageIdentity4 = uISPrimePageIdentity;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1498038573);
        if ((i15 & 1) != 0) {
            i16 = i14 | 48;
        } else if ((i14 & 48) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(propertyUnitCategorization) ? 32 : 16) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 4) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 8) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i17 = i15 & 16;
        int i18 = 196608;
        if (i17 != 0) {
            i16 |= i18;
        } else if ((196608 & i14) == 0) {
            i18 = (262144 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity4) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity4) ? 131072 : 65536;
            i16 |= i18;
        }
        if ((74897 & i16) == 74896 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uISPrimePageIdentity3 = uISPrimePageIdentity4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                uISPrimePageIdentity4 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1498038573, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.OneKeyBanners (LodgingPropertyUnitCategorization.kt:589)");
            }
            boolean zM109007d = C36490a.m109007d((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(363459570);
            if (!z15) {
                m102421N1(propertyUnitCategorization.m221102o(), null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C36490a.m109026w((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final UISPrimePageIdentity uISPrimePageIdentity5 = uISPrimePageIdentity4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.u2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C34457u3.m102433Q1(interfaceC2039q, propertyUnitCategorization, function1, z14, z15, uISPrimePageIdentity5, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            UISPrimePageIdentity uISPrimePageIdentity6 = uISPrimePageIdentity4;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1617190991);
                PropertyUnitCategorization.LodgingOneKeyBurnSwitch lodgingOneKeyBurnSwitch = propertyUnitCategorization.getLodgingOneKeyBurnSwitch();
                if (lodgingOneKeyBurnSwitch == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    uISPrimePageIdentity2 = uISPrimePageIdentity6;
                } else {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (zM109007d) {
                        interfaceC3048aMo12172C.mo12271u(-1962261526);
                        fM48120B52 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1962188118);
                        fM48120B52 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    Modifier modifierM7350m = C1998d1.m7350m(companion, fM48120B52, 0.0f, 2, null);
                    OneKeyBurnSwitch oneKeyBurnSwitchM2047d = C0646a.m2047d(lodgingOneKeyBurnSwitch);
                    interfaceC3048aMo12172C.mo12271u(-1171667720);
                    z16 = (i16 & 896) == 256;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ig2.v2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C34457u3.m102437R1(function1, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C52334j.m164587o(oneKeyBurnSwitchM2047d, modifierM7350m, EnumC68178c.f272728e, new OneKeyBurnSwitchAction((Function1) objMo12199O), uISPrimePageIdentity6, interfaceC3048a2, ((i16 >> 3) & 57344) | (OneKeyBurnSwitchAction.f209540b << 9) | 384 | (UISPrimePageIdentity.f272094d << 12), 0);
                    uISPrimePageIdentity2 = uISPrimePageIdentity6;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                uISPrimePageIdentity2 = uISPrimePageIdentity6;
                interfaceC3048a2.mo12271u(-1616244964);
                PropertyUnitCategorization.LoyaltyDiscount loyaltyDiscount = propertyUnitCategorization.getLoyaltyDiscount();
                ShopWithPointsToggleData shopWithPointsToggleDataM2056d = (loyaltyDiscount == null || (pointsToggle = loyaltyDiscount.getPointsToggle()) == null || (uiToggle = pointsToggle.getUiToggle()) == null) ? null : C0648c.m2056d(uiToggle);
                if (shopWithPointsToggleDataM2056d != null) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    if (zM109007d) {
                        interfaceC3048a2.mo12271u(-1961265558);
                        fM48120B5 = C18518c.f60317a.m48461s5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-1961192150);
                        fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b);
                        interfaceC3048a2.mo12262r();
                    }
                    Modifier modifierM7350m2 = C1998d1.m7350m(companion2, fM48120B5, 0.0f, 2, null);
                    interfaceC3048a2.mo12271u(-1171637783);
                    z16 = (i16 & 896) == 256;
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: ig2.w2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C34457u3.m102441S1(function1, (lr2) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a2.mo12262r();
                    C0652g.m2060d(modifierM7350m2, shopWithPointsToggleDataM2056d, (Function1) objMo12199O2, interfaceC3048a2, 0, 0);
                    interfaceC3048a2 = interfaceC3048a2;
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity3 = uISPrimePageIdentity2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ig2.x2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102445T1(interfaceC2039q, propertyUnitCategorization, function1, z14, z15, uISPrimePageIdentity3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final void m102432Q0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q1 */
    public static final Unit m102433Q1(InterfaceC2039q interfaceC2039q, PropertyUnitCategorization propertyUnitCategorization, Function1 function1, boolean z14, boolean z15, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102429P1(interfaceC2039q, propertyUnitCategorization, function1, z14, z15, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m102436R0(InterfaceC53449i1 interfaceC53449i1, AbstractC79485o.OpenRoomDetails it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m102432Q0(interfaceC53449i1, it.getPayload().booleanValue());
        return Unit.f159932a;
    }

    /* renamed from: R1 */
    public static final Unit m102437R1(Function1 function1, boolean z14) {
        lr2 lr2Var = lr2.f195198h;
        if (!z14) {
            lr2Var = null;
        }
        if (lr2Var == null) {
            lr2Var = lr2.f195197g;
        }
        function1.invoke(new AbstractC65360e0.l(lr2Var));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m102440S0(Function2 function2, AbstractC34493x6 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: S1 */
    public static final Unit m102441S1(Function1 function1, lr2 points) {
        Intrinsics.checkNotNullParameter(points, "points");
        function1.invoke(new AbstractC65360e0.l(points));
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final Unit m102444T0(InterfaceC53449i1 interfaceC53449i1) {
        m102432Q0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: T1 */
    public static final Unit m102445T1(InterfaceC2039q interfaceC2039q, PropertyUnitCategorization propertyUnitCategorization, Function1 function1, boolean z14, boolean z15, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102429P1(interfaceC2039q, propertyUnitCategorization, function1, z14, z15, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final Unit m102448U0(C20520z c20520z, InterfaceC53449i1 interfaceC53449i1) {
        m102396H0(interfaceC53449i1, EnumC34258d0.f130229g);
        c20520z.m59847g();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf A[PHI: r16
  0x00cf: PHI (r16v15 int) = (r16v0 int), (r16v6 int), (r16v7 int) binds: [B:76:0x00cd, B:86:0x00ea, B:85:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3 A[PHI: r17
  0x00f3: PHI (r17v13 int) = (r17v0 int), (r17v6 int), (r17v7 int) binds: [B:88:0x00f1, B:98:0x010e, B:97:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* renamed from: U1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102449U1(sy.PropertyUnitCategorization r26, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r27, final kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r28, final ig2.PropertyUnitCategorizationFeatureConfig r29, java.lang.String r30, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super sy.PropertyUnitCategorization, kotlin.Unit> r31, zf2.C87203r r32, s72.UISPrimePageIdentity r33, uz2.AbstractC76863d<p556qy.PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102449U1(sy.np, ma.w0, kotlin.jvm.functions.Function1, ig2.w6, java.lang.String, kotlin.jvm.functions.Function3, zf2.r, s72.s, uz2.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V0 */
    public static final Unit m102452V0(InterfaceC53449i1 interfaceC53449i1) {
        m102388F0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0482  */
    /* renamed from: V1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102453V1(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p556qy.AndroidPropertyOffersPropertyInfoQuery.Data> r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r26, ma.AbstractC46506w0<md0.ProductIdentifierInput> r27, @org.jetbrains.annotations.NotNull ig2.PropertyUnitCategorizationFeatureConfig r28, iz2.InterfaceC35841c r29, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r30, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super sy.PropertyUnitCategorization, kotlin.Unit> r31, s72.UISPrimePageIdentity r32, uz2.AbstractC76863d<p556qy.PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102453V1(uz2.d, java.lang.String, ma.w0, ma.w0, ig2.w6, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, s72.s, uz2.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W0 */
    public static final Unit m102456W0(LodgingCategorizedUnit lodgingCategorizedUnit, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Modifier modifier, boolean z14, Function1 function1, int i14, boolean z15, String str, boolean z16, boolean z17, InterfaceC45099b interfaceC45099b, Function2 function2, C87203r c87203r, String str2, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m102568x0(lodgingCategorizedUnit, propertyUnitCategorizationFeatureConfig, modifier, z14, function1, i14, z15, str, z16, z17, interfaceC45099b, function2, c87203r, str2, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: W1 */
    public static final String m102457W1(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: W2 */
    public static final String m102458W2(@NotNull PropertyUnitCategorization propertyUnitCategorization) {
        Money money;
        Money money2;
        Money.CurrencyInfo currencyInfo;
        List listF1;
        PropertyUnitCategorization.CategorizedListing categorizedListing;
        Intrinsics.checkNotNullParameter(propertyUnitCategorization, "<this>");
        List<PropertyUnitCategorization.CategorizedListing> listM221089b = propertyUnitCategorization.m221089b();
        PropertyPrice.Lead leadM102470Z2 = (listM221089b == null || (listF1 = CollectionsKt.m123330f1(listM221089b, new a0())) == null || (categorizedListing = (PropertyUnitCategorization.CategorizedListing) CollectionsKt.firstOrNull(listF1)) == null) ? null : m102470Z2(categorizedListing);
        String code = (leadM102470Z2 == null || (money2 = leadM102470Z2.getMoney()) == null || (currencyInfo = money2.getCurrencyInfo()) == null) ? null : currencyInfo.getCode();
        Double dValueOf = (leadM102470Z2 == null || (money = leadM102470Z2.getMoney()) == null) ? null : Double.valueOf(money.getAmount());
        if (code == null || dValueOf == null) {
            return null;
        }
        return code + " " + dValueOf;
    }

    /* renamed from: X0 */
    public static final long m102460X0(InterfaceC53449i1<C21061g> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: X1 */
    public static final void m102461X1(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    @NotNull
    /* renamed from: X2 */
    public static final EnumC59868b m102462X2(vh1 vh1Var) {
        int i14 = vh1Var == null ? -1 : z.f131132c[vh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC59868b.f237984f : EnumC59868b.f237986h : EnumC59868b.f237985g : EnumC59868b.f237987i;
    }

    /* renamed from: Y0 */
    public static final void m102464Y0(InterfaceC53449i1<C21061g> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: Y1 */
    public static final InterfaceC53418c0 m102465Y1(C87203r c87203r, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new q(c87203r);
    }

    /* renamed from: Y2 */
    public static final PropertyUnitCategorization m102466Y2(String str, PropertyUnitCategorization.ErrorMessage errorMessage) {
        return new PropertyUnitCategorization(str, false, null, null, null, null, null, null, errorMessage, C41063f.m123527n(), null, null, null, null, null, null, null, null, null, null, C41063f.m123527n(), null, null, null, null);
    }

    /* renamed from: Z0 */
    public static final Unit m102468Z0(Function2 function2, InterfaceC53449i1 interfaceC53449i1, C21061g c21061g, int i14) {
        if (function2 != null) {
            function2.invoke(c21061g, C21061g.m61887d(m102460X0(interfaceC53449i1)));
        }
        return Unit.f159932a;
    }

    /* renamed from: Z1 */
    public static final Unit m102469Z1(AbstractC76863d abstractC76863d, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, InterfaceC35841c interfaceC35841c, Function1 function1, Function3 function3, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d abstractC76863d2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102453V1(abstractC76863d, str, abstractC46506w0, abstractC46506w02, propertyUnitCategorizationFeatureConfig, interfaceC35841c, function1, function3, uISPrimePageIdentity, abstractC76863d2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z2 */
    public static final PropertyPrice.Lead m102470Z2(@NotNull PropertyUnitCategorization.CategorizedListing categorizedListing) {
        List<LodgingCategorizedUnit.PrimarySelection> listM220234l;
        LodgingCategorizedUnit.PrimarySelection primarySelection;
        LodgingCategorizedUnit.PropertyUnit propertyUnit;
        PropertyUnit propertyUnit2;
        List<PropertyUnit.RatePlan> listM220913i;
        PropertyUnit.RatePlan ratePlan;
        RatePlan ratePlan2;
        List<RatePlan.PriceDetail> listM221648q;
        RatePlan.PriceDetail priceDetail;
        Offer offer;
        Offer.Price price;
        PropertyPrice propertyPrice;
        Intrinsics.checkNotNullParameter(categorizedListing, "<this>");
        LodgingCategorizedUnit lodgingCategorizedUnit = categorizedListing.getLodgingCategorizedUnit();
        if (lodgingCategorizedUnit == null || (listM220234l = lodgingCategorizedUnit.m220234l()) == null || (primarySelection = (LodgingCategorizedUnit.PrimarySelection) CollectionsKt.firstOrNull(listM220234l)) == null || (propertyUnit = primarySelection.getPropertyUnit()) == null || (propertyUnit2 = propertyUnit.getPropertyUnit()) == null || (listM220913i = propertyUnit2.m220913i()) == null || (ratePlan = (PropertyUnit.RatePlan) CollectionsKt.firstOrNull(listM220913i)) == null || (ratePlan2 = ratePlan.getRatePlan()) == null || (listM221648q = ratePlan2.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(listM221648q)) == null || (offer = priceDetail.getOffer()) == null || (price = offer.getPrice()) == null || (propertyPrice = price.getPropertyPrice()) == null) {
            return null;
        }
        return propertyPrice.getLead();
    }

    /* renamed from: a1 */
    public static final Unit m102473a1(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: a2 */
    public static final Unit m102474a2(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: a3 */
    public static final Pair<String, String> m102475a3(@NotNull PropertyUnitSignal roomsAndRatesData) {
        Intrinsics.checkNotNullParameter(roomsAndRatesData, "roomsAndRatesData");
        RoomsAndRatesImageData payload = roomsAndRatesData.getPayload();
        PropertyGalleryAnalyticsData.a interaction = payload != null ? payload.getInteraction() : null;
        int i14 = interaction == null ? -1 : z.f131130a[interaction.ordinal()];
        if (i14 == 1) {
            ClientSideImpressionEventAnalytics impressionAnalytics = roomsAndRatesData.getPayload().getImpressionAnalytics();
            String strValueOf = String.valueOf(impressionAnalytics != null ? impressionAnalytics.getLinkName() : null);
            ClientSideImpressionEventAnalytics impressionAnalytics2 = roomsAndRatesData.getPayload().getImpressionAnalytics();
            return new Pair<>(strValueOf, (impressionAnalytics2 != null ? impressionAnalytics2.getReferrerId() : null) + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getRoomTypeCode() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getRatePlanCode() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getCardIndex());
        }
        if (i14 == 2) {
            ClientSideAnalytics thumbnailClickAnalytics = roomsAndRatesData.getPayload().getThumbnailClickAnalytics();
            String strValueOf2 = String.valueOf(thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getLinkName() : null);
            ClientSideAnalytics thumbnailClickAnalytics2 = roomsAndRatesData.getPayload().getThumbnailClickAnalytics();
            return new Pair<>(strValueOf2, (thumbnailClickAnalytics2 != null ? thumbnailClickAnalytics2.getReferrerId() : null) + ".PhotoGallery.MediaGallery." + roomsAndRatesData.getPayload().getRoomTypeCode() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getRatePlanCode() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getImageIndex());
        }
        if (i14 != 3) {
            return new Pair<>("", "");
        }
        ClientSideAnalytics thumbnailClickAnalytics3 = roomsAndRatesData.getPayload().getThumbnailClickAnalytics();
        String strValueOf3 = String.valueOf(thumbnailClickAnalytics3 != null ? thumbnailClickAnalytics3.getLinkName() : null);
        ClientSideAnalytics thumbnailClickAnalytics4 = roomsAndRatesData.getPayload().getThumbnailClickAnalytics();
        return new Pair<>(strValueOf3, (thumbnailClickAnalytics4 != null ? thumbnailClickAnalytics4.getReferrerId() : null) + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getRoomTypeCode() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getRatePlanCode() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getSwipeDirection() + TypeaheadConstants.DOT_VALUE + roomsAndRatesData.getPayload().getImageIndex());
    }

    /* renamed from: b1 */
    public static final Unit m102478b1(Function2 function2, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (function2 != null) {
            m102464Y0(interfaceC53449i1, C3350x.m14161f(it));
        }
        return Unit.f159932a;
    }

    /* renamed from: b2 */
    public static final Unit m102479b2(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: b3 */
    public static final List<LodgingAdaptExAnalyticsEvent> m102480b3(RatePlan ratePlan) {
        Offer offer;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout;
        Offer.Action1 action;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;
        List<LodgingPrepareCheckoutAction.AdaptExSuccessEvent> listM219284a;
        LodgingForm lodgingForm;
        LodgingForm.Submit submit;
        List<LodgingForm.AdaptExSuccessEvent> listM221288c;
        LodgingForm lodgingForm2;
        LodgingForm.Submit submit2;
        Offer offer2;
        Offer.OfferBookButton offerBookButton;
        LodgingForm lodgingForm3;
        LodgingForm.Submit submit3;
        List<LodgingForm.AdaptExSuccessEvent> listM221288c2;
        ArrayList arrayList = null;
        if (C40108c.m120436e(ratePlan)) {
            RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.m123365x0(ratePlan.m221648q(), 0);
            if (priceDetail != null && (offer2 = priceDetail.getOffer()) != null && (offerBookButton = offer2.getOfferBookButton()) != null && (lodgingForm3 = offerBookButton.getLodgingForm()) != null && (submit3 = lodgingForm3.getSubmit()) != null && (listM221288c2 = submit3.m221288c()) != null) {
                List<LodgingForm.AdaptExSuccessEvent> list = listM221288c2;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LodgingForm.AdaptExSuccessEvent) it.next()).getLodgingAdaptExAnalyticsEvent());
                }
            }
        } else {
            RatePlan.ReserveCallToAction reserveCallToAction = ratePlan.getReserveCallToAction();
            List<LodgingForm.AdaptExSuccessEvent> listM221288c3 = (reserveCallToAction == null || (lodgingForm2 = reserveCallToAction.getLodgingForm()) == null || (submit2 = lodgingForm2.getSubmit()) == null) ? null : submit2.m221288c();
            if (listM221288c3 == null || listM221288c3.isEmpty()) {
                RatePlan.PriceDetail priceDetail2 = (RatePlan.PriceDetail) CollectionsKt.m123365x0(ratePlan.m221648q(), 0);
                if (priceDetail2 != null && (offer = priceDetail2.getOffer()) != null && (lodgingPrepareCheckout = offer.getLodgingPrepareCheckout()) != null && (action = lodgingPrepareCheckout.getAction()) != null && (lodgingPrepareCheckoutAction = action.getLodgingPrepareCheckoutAction()) != null && (listM219284a = lodgingPrepareCheckoutAction.m219284a()) != null) {
                    List<LodgingPrepareCheckoutAction.AdaptExSuccessEvent> list2 = listM219284a;
                    arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((LodgingPrepareCheckoutAction.AdaptExSuccessEvent) it4.next()).getLodgingAdaptExAnalyticsEvent());
                    }
                }
            } else {
                RatePlan.ReserveCallToAction reserveCallToAction2 = ratePlan.getReserveCallToAction();
                if (reserveCallToAction2 != null && (lodgingForm = reserveCallToAction2.getLodgingForm()) != null && (submit = lodgingForm.getSubmit()) != null && (listM221288c = submit.m221288c()) != null) {
                    List<LodgingForm.AdaptExSuccessEvent> list3 = listM221288c;
                    arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator<T> it5 = list3.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(((LodgingForm.AdaptExSuccessEvent) it5.next()).getLodgingAdaptExAnalyticsEvent());
                    }
                }
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: c1 */
    public static final Unit m102483c1(InterfaceC53449i1 interfaceC53449i1) {
        m102396H0(interfaceC53449i1, EnumC34258d0.f130227e);
        return Unit.f159932a;
    }

    /* renamed from: c2 */
    public static final Unit m102484c2(PropertyUnitCategorization propertyUnitCategorization, AbstractC46506w0 abstractC46506w0, Function1 function1, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, String str, Function3 function3, C87203r c87203r, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d abstractC76863d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102449U1(propertyUnitCategorization, abstractC46506w0, function1, propertyUnitCategorizationFeatureConfig, str, function3, c87203r, uISPrimePageIdentity, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: c3 */
    public static final void m102485c3(CarouselImageTrackingData carouselImageTrackingData, ImageCarouselData imageCarouselData, InterfaceC77835d interfaceC77835d, int i14, Integer num, int i15, Integer num2, Integer num3, String str, PropertyGalleryAnalyticsData.a aVar) {
        interfaceC77835d.publish(new PropertyUnitSignal(null, new RoomsAndRatesImageData(carouselImageTrackingData != null ? carouselImageTrackingData.getImageId() : null, carouselImageTrackingData != null ? carouselImageTrackingData.getTrackingId() : null, Integer.valueOf(i14), num, imageCarouselData != null ? imageCarouselData.getImpressionAnalyticsData() : null, imageCarouselData != null ? imageCarouselData.getAnalytics() : null, i15, num2, num3, str, aVar), 1, null));
    }

    /* renamed from: d1 */
    public static final Unit m102488d1(Function2 function2) {
        function2.invoke(AbstractC34493x6.d.f131250a, Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: d2 */
    public static final Unit m102489d2(String str, boolean z14, PropertyUnitCategorization propertyUnitCategorization) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyUnitCategorization, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: d3 */
    public static /* synthetic */ void m102490d3(CarouselImageTrackingData carouselImageTrackingData, ImageCarouselData imageCarouselData, InterfaceC77835d interfaceC77835d, int i14, Integer num, int i15, Integer num2, Integer num3, String str, PropertyGalleryAnalyticsData.a aVar, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            i14 = 0;
        }
        if ((i16 & 32) != 0) {
            i15 = -1;
        }
        if ((i16 & 64) != 0) {
            num2 = 0;
        }
        if ((i16 & 128) != 0) {
            num3 = 0;
        }
        if ((i16 & 256) != 0) {
            str = "";
        }
        m102485c3(carouselImageTrackingData, imageCarouselData, interfaceC77835d, i14, num, i15, num2, num3, str, aVar);
    }

    /* renamed from: e1 */
    public static final Unit m102493e1(Function2 function2, C34337j7 c34337j7, AbstractC34493x6 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, Boolean.valueOf(c34337j7.m102189D()));
        return Unit.f159932a;
    }

    /* renamed from: e2 */
    public static final Unit m102494e2(InterfaceC35841c interfaceC35841c, C53095d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f1 */
    public static final Unit m102497f1(LodgingCategorizedUnit lodgingCategorizedUnit, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Modifier modifier, boolean z14, Function1 function1, int i14, boolean z15, String str, boolean z16, boolean z17, InterfaceC45099b interfaceC45099b, Function2 function2, C87203r c87203r, String str2, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m102568x0(lodgingCategorizedUnit, propertyUnitCategorizationFeatureConfig, modifier, z14, function1, i14, z15, str, z16, z17, interfaceC45099b, function2, c87203r, str2, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: f2 */
    public static final InterfaceC53449i1 m102498f2() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: g1 */
    public static final Unit m102501g1(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: g2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102502g2(final sy.PropertyUnitCategorization.CategorizedListing r31, final ig2.PropertyUnitCategorizationFeatureConfig r32, final boolean r33, final java.lang.String r34, final lr1.InterfaceC45099b r35, final java.lang.String r36, androidx.compose.p019ui.Modifier r37, boolean r38, boolean r39, final boolean r40, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super p165d1.C21061g, kotlin.Unit> r41, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r42, int r43, zf2.C87203r r44, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102502g2(sy.np$b, ig2.w6, boolean, java.lang.String, lr1.b, java.lang.String, androidx.compose.ui.Modifier, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, int, zf2.r, com.eg.shareduicomponents.pricesummary.b, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: h1 */
    public static final void m102505h1(final InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, final PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, final boolean z14, final InterfaceC45099b interfaceC45099b, final ContextInput contextInput, final Function1<? super AbstractC65360e0, Unit> function1, final InterfaceC77835d interfaceC77835d, final ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, final RatePlan ratePlan, final boolean z15, final List<String> list) {
        final C34337j7 c34337j72;
        if (interfaceC74590v instanceof AbstractC36588a) {
            c34337j72 = c34337j7;
            ((AbstractC36588a) interfaceC74590v).m109269k(c34337j72.m102218m(ratePlan), ratePlan);
        } else {
            c34337j72 = c34337j7;
        }
        final List<LodgingAdaptExAnalyticsEvent> listM102480b3 = m102480b3(ratePlan);
        if (propertyUnitCategorizationFeatureConfig.getRequestLodgingPrepareCheckoutFromSharedUi()) {
            C40108c.m120434c(ratePlan, z15, z14, list, interfaceC45099b, contextInput, new h(function1, z15, ratePlan, list, interfaceC77835d, listM102480b3, shoppingAdaptExCampaignEvents), new Function1() { // from class: ig2.t1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C34457u3.m102517k1(function1, ratePlan, z15, list, interfaceC77835d, listM102480b3, shoppingAdaptExCampaignEvents, interfaceC74590v, c34337j72, propertyUnitCategorizationFeatureConfig, z14, interfaceC45099b, contextInput, (AbstractC45098a) obj);
                }
            });
        } else {
            m102525m1(function1, z15, ratePlan, list, interfaceC77835d, listM102480b3, shoppingAdaptExCampaignEvents);
        }
    }

    /* renamed from: h2 */
    public static final Unit m102506h2(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i1 */
    public static /* synthetic */ void m102509i1(InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1 function1, InterfaceC77835d interfaceC77835d, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, RatePlan ratePlan, boolean z15, List list, int i14, Object obj) {
        m102505h1(interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, ratePlan, z15, (i14 & 2048) != 0 ? C41063f.m123527n() : list);
    }

    /* renamed from: i2 */
    public static final Unit m102510i2(PropertyUnitCategorization.CategorizedListing categorizedListing, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, boolean z14, String str, InterfaceC45099b interfaceC45099b, String str2, Modifier modifier, boolean z15, boolean z16, boolean z17, Function2 function2, Function1 function1, int i14, C87203r c87203r, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m102502g2(categorizedListing, propertyUnitCategorizationFeatureConfig, z14, str, interfaceC45099b, str2, modifier, z15, z16, z17, function2, function1, i14, c87203r, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: j1 */
    public static final void m102513j1(InterfaceC77835d interfaceC77835d, Function1<? super AbstractC65360e0, Unit> function1, List<LodgingAdaptExAnalyticsEvent> list, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents) {
        C85782f.INSTANCE.m269360a("1740730157271-29", interfaceC77835d, CheckoutLoggingEventKt.CHECKOUT_FORM_PAGE_NAME, C60629a.a.f241023e);
        function1.invoke(new AbstractC65360e0.b(list, shoppingAdaptExCampaignEvents != null ? C41062e.m123518e(shoppingAdaptExCampaignEvents) : null));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:343:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    /* renamed from: j2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102514j2(@org.jetbrains.annotations.NotNull final java.lang.String r42, @org.jetbrains.annotations.NotNull final java.util.List<sy.PropertyUnitCategorization.CategorizedListing> r43, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r44, androidx.compose.p019ui.Modifier r45, final java.lang.String r46, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r47, sy.PropertyUnitCategorization.IncludedPerks r48, sy.LodgingOfferFilters r49, sy.ListingsToggle r50, java.util.List<java.lang.String> r51, java.util.List<sy.PropertyUnitCategorization.TnlField> r52, boolean r53, final boolean r54, lr1.InterfaceC45099b r55, boolean r56, zf2.C87203r r57, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instructions count: 1822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102514j2(java.lang.String, java.util.List, ig2.w6, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, sy.np$s, sy.w6, sy.v3, java.util.List, java.util.List, boolean, boolean, lr1.b, boolean, zf2.r, com.eg.shareduicomponents.pricesummary.b, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k1 */
    public static final Unit m102517k1(final Function1 function1, final RatePlan ratePlan, final boolean z14, final List list, final InterfaceC77835d interfaceC77835d, List list2, final ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, final InterfaceC74590v interfaceC74590v, final C34337j7 c34337j7, final PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, final boolean z15, final InterfaceC45099b interfaceC45099b, final ContextInput contextInput, AbstractC45098a state) {
        AbstractC65360e0 showInfoDialog;
        Throwable illegalStateException;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof AbstractC45098a.Loading) {
            showInfoDialog = new AbstractC65360e0.Loading(((AbstractC45098a.Loading) state).getIsLoading());
        } else if (state instanceof AbstractC45098a.Error) {
            AbstractC76863d.Error<AndroidLodgingPrepareCheckoutMutation.Data> errorM142356a = ((AbstractC45098a.Error) state).m142356a();
            if (errorM142356a == null || (illegalStateException = errorM142356a.getThrowable()) == null) {
                illegalStateException = new IllegalStateException("Unknown LodgingPrepareCheckoutState.Error");
            }
            showInfoDialog = new AbstractC65360e0.Error(illegalStateException, new Function0() { // from class: ig2.c2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34457u3.m102521l1(ratePlan, z14, list, interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z15, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents);
                }
            });
        } else if (state instanceof AbstractC45098a.Success) {
            m102513j1(interfaceC77835d, function1, list2, shoppingAdaptExCampaignEvents);
            showInfoDialog = new AbstractC65360e0.NavigateToLodgingCheckoutAction(((AbstractC45098a.Success) state).getData());
        } else {
            if (!(state instanceof AbstractC45098a.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC45098a.Failure failure = (AbstractC45098a.Failure) state;
            showInfoDialog = new AbstractC65360e0.ShowInfoDialog(failure.getMessage(), failure.getDescription());
        }
        function1.invoke(showInfoDialog);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f2  */
    /* renamed from: k2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102518k2(final sy.PropertyUnitCategorization r33, final java.lang.String r34, final ig2.PropertyUnitCategorizationFeatureConfig r35, final java.lang.String r36, boolean r37, final boolean r38, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r39, boolean r40, zf2.C87203r r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102518k2(sy.np, java.lang.String, ig2.w6, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, boolean, zf2.r, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l1 */
    public static final Unit m102521l1(RatePlan ratePlan, boolean z14, List list, InterfaceC74590v interfaceC74590v, C34337j7 c34337j7, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, boolean z15, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1 function1, InterfaceC77835d interfaceC77835d, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents) {
        m102505h1(interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z15, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, ratePlan, z14, list);
        return Unit.f159932a;
    }

    /* renamed from: l2 */
    public static final Unit m102522l2(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m1 */
    public static final void m102525m1(Function1<? super AbstractC65360e0, Unit> function1, boolean z14, RatePlan ratePlan, List<String> list, InterfaceC77835d interfaceC77835d, List<LodgingAdaptExAnalyticsEvent> list2, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents) {
        m102513j1(interfaceC77835d, function1, list2, shoppingAdaptExCampaignEvents);
        function1.invoke(new AbstractC65360e0.q(z14, ratePlan, list));
    }

    /* renamed from: m2 */
    public static final Unit m102526m2(PropertyUnitCategorization propertyUnitCategorization, String str, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, String str2, boolean z14, boolean z15, Function1 function1, boolean z16, C87203r c87203r, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102518k2(propertyUnitCategorization, str, propertyUnitCategorizationFeatureConfig, str2, z14, z15, function1, z16, c87203r, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* renamed from: n1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102529n1(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r30, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r31, final int r32, boolean r33, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super java.lang.Integer, kotlin.Unit> r34, boolean r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102529n1(ig2.j7, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, tz2.v, ig2.w6, int, boolean, kotlin.jvm.functions.Function2, boolean, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: n2 */
    public static final Unit m102530n2(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o1 */
    public static final Unit m102533o1(C21061g c21061g, int i14) {
        return Unit.f159932a;
    }

    /* renamed from: o2 */
    public static final Unit m102534o2(Function1 function1) {
        function1.invoke(AbstractC65360e0.r.f261920a);
        return Unit.f159932a;
    }

    /* renamed from: p1 */
    public static final Unit m102537p1(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        C77035t.m241666u0(semantics, "RoomCard");
        return Unit.f159932a;
    }

    /* renamed from: p2 */
    public static final InterfaceC53418c0 m102538p2(C34253c7 c34253c7, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new v(c34253c7);
    }

    /* renamed from: q1 */
    public static final Unit m102541q1(C34337j7 c34337j7, Function0 function0, Function1 function1, Function0 function02, InterfaceC74590v interfaceC74590v, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, int i14, boolean z14, Function2 function2, boolean z15, String str, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m102529n1(c34337j7, function0, function1, function02, interfaceC74590v, propertyUnitCategorizationFeatureConfig, i14, z14, function2, z15, str, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: q2 */
    public static final PropertyUnitCategorizationUiState m102542q2(InterfaceC53426d3<PropertyUnitCategorizationUiState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: r1 */
    public static final void m102545r1(final C34337j7 c34337j7, final EnumC34258d0 enumC34258d0, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, final Function1<? super AbstractC65360e0, Unit> function1, final int i14, final Function2<? super AbstractC34493x6, ? super Boolean, Unit> function2, final String str, final boolean z14, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function1<? super Integer, Unit> function12, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        EnumC34258d0 enumC34258d02;
        PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig2;
        Function1<? super AbstractC65360e0, Unit> function13;
        int i18;
        int i19;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(791131998);
        if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(c34337j7) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            enumC34258d02 = enumC34258d0;
            i17 |= interfaceC3048aMo12172C.mo12268t(enumC34258d02) ? 32 : 16;
        } else {
            enumC34258d02 = enumC34258d0;
        }
        if ((i15 & 384) == 0) {
            propertyUnitCategorizationFeatureConfig2 = propertyUnitCategorizationFeatureConfig;
            i17 |= interfaceC3048aMo12172C.mo12268t(propertyUnitCategorizationFeatureConfig2) ? 256 : 128;
        } else {
            propertyUnitCategorizationFeatureConfig2 = propertyUnitCategorizationFeatureConfig;
        }
        if ((i15 & 3072) == 0) {
            function13 = function1;
            i17 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i15 & 24576) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            i18 = i14;
        }
        if ((196608 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 8388608 : 4194304;
        }
        if ((i15 & 100663296) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 67108864 : 33554432;
        }
        if ((i15 & 805306368) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 536870912 : 268435456;
        }
        if ((i16 & 6) == 0) {
            i19 = i16 | (interfaceC3048aMo12172C.mo12203Q(function12) ? 4 : 2);
        } else {
            i19 = i16;
        }
        if ((i17 & 306783379) == 306783378 && (i19 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(791131998, i17, i19, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitDetails (LodgingPropertyUnitCategorization.kt:1766)");
            }
            if (!z14) {
                C68042r.m213549l(interfaceC74590v, c34337j7.m102207b());
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-578959466);
                boolean isLoyaltyActive = propertyUnitCategorizationFeatureConfig2.getIsLoyaltyActive();
                boolean isTabletMode = propertyUnitCategorizationFeatureConfig2.getIsTabletMode();
                String buttonLabel = propertyUnitCategorizationFeatureConfig2.getButtonLabel();
                interfaceC3048aMo12172C.mo12271u(-157211744);
                boolean z15 = (i17 & 458752) == 131072;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.n1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34457u3.m102549s1(function2, (AbstractC34493x6) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                int i24 = i18;
                C60035i.m187499e(c34337j7, isLoyaltyActive, isTabletMode, buttonLabel, str, i24, function12, (Function1) objMo12199O, function0, false, function13, interfaceC3048a2, ((i19 << 18) & 3670016) | (i17 & 14) | ((i17 >> 6) & 57344) | ((i17 << 3) & 458752) | ((i17 >> 3) & 234881024), (i17 >> 9) & 14, 512);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-578346131);
                boolean isLoyaltyActive2 = propertyUnitCategorizationFeatureConfig2.getIsLoyaltyActive();
                boolean isTabletMode2 = propertyUnitCategorizationFeatureConfig2.getIsTabletMode();
                String buttonLabel2 = propertyUnitCategorizationFeatureConfig2.getButtonLabel();
                interfaceC3048aMo12172C.mo12271u(-157190112);
                boolean z16 = (458752 & i17) == 131072;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ig2.o1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34457u3.m102553t1(function2, (AbstractC34493x6) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C55067a0.m171318d(c34337j7, enumC34258d02, isLoyaltyActive2, false, isTabletMode2, buttonLabel2, str, i14, function12, (Function1) objMo12199O2, function1, function0, interfaceC3048aMo12172C, (3670142 & i17) | ((i17 << 9) & 29360128) | ((i19 << 24) & 234881024), ((i17 >> 9) & 14) | ((i17 >> 24) & 112), 8);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig3 = propertyUnitCategorizationFeatureConfig2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102557u1(c34337j7, enumC34258d0, propertyUnitCategorizationFeatureConfig3, function1, i14, function2, str, z14, interfaceC74590v, function0, function12, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r2 */
    public static final Unit m102546r2(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: s1 */
    public static final Unit m102549s1(Function2 function2, AbstractC34493x6 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: s2 */
    public static final Unit m102550s2(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: t1 */
    public static final Unit m102553t1(Function2 function2, AbstractC34493x6 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: t2 */
    public static final Unit m102554t2(Function1 function1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC65360e0.c(it));
        return Unit.f159932a;
    }

    /* renamed from: u1 */
    public static final Unit m102557u1(C34337j7 c34337j7, EnumC34258d0 enumC34258d0, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, int i14, Function2 function2, String str, boolean z14, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102545r1(c34337j7, enumC34258d0, propertyUnitCategorizationFeatureConfig, function1, i14, function2, str, z14, interfaceC74590v, function0, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16));
        return Unit.f159932a;
    }

    /* renamed from: u2 */
    public static final Unit m102558u2(C34253c7 c34253c7, Function1 function1, AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!c34253c7.m101983G3(it)) {
            function1.invoke(it);
        }
        return Unit.f159932a;
    }

    /* renamed from: v1 */
    public static final void m102561v1(final boolean z14, @NotNull final C34337j7 viewModel, @NotNull final Function0<Unit> showDetailsOptions, final int i14, @NotNull final InterfaceC74590v tracking, @NotNull final String propertyId, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(showDetailsOptions, "showDetailsOptions");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(558134218);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(showDetailsOptions) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 2048 : 1024;
        } else {
            i17 = i14;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(558134218, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingCategorizedUnitImageView (LodgingPropertyUnitCategorization.kt:2094)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(994800430);
            Modifier modifierM15206a = z14 ? C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C71327f.m223050a(C18515R.dimen.sizing__120x, interfaceC3048aMo12172C, 0)), "CardContentGallery") : C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "CardContentGallery");
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(1421591276, true, new j(viewModel, i17, interfaceC77835d, tracking, propertyId, showDetailsOptions), interfaceC3048aMo12172C, 54), 2, null), modifierM15206a, interfaceC3048aMo12172C, EGDSCardContent.f272734d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.v1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102565w1(z14, viewModel, showDetailsOptions, i14, tracking, propertyId, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v2 */
    public static final Unit m102562v2(String str, List list, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Modifier modifier, String str2, Function1 function1, PropertyUnitCategorization.IncludedPerks includedPerks, LodgingOfferFilters lodgingOfferFilters, ListingsToggle listingsToggle, List list2, List list3, boolean z14, boolean z15, InterfaceC45099b interfaceC45099b, boolean z16, C87203r c87203r, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102514j2(str, list, propertyUnitCategorizationFeatureConfig, modifier, str2, function1, includedPerks, lodgingOfferFilters, listingsToggle, list2, list3, z14, z15, interfaceC45099b, z16, c87203r, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final List m102564w0() {
        return C41063f.m123527n();
    }

    /* renamed from: w1 */
    public static final Unit m102565w1(boolean z14, C34337j7 c34337j7, Function0 function0, int i14, InterfaceC74590v interfaceC74590v, String str, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102561v1(z14, c34337j7, function0, i14, interfaceC74590v, str, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010b  */
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102566w2(androidx.compose.p019ui.Modifier r32, final java.util.List<sy.PropertyUnitCategorization.CategorizedListing> r33, final java.lang.String r34, final ig2.PropertyUnitCategorizationFeatureConfig r35, final java.lang.String r36, boolean r37, boolean r38, final boolean r39, boolean r40, final lr1.InterfaceC45099b r41, final kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r42, zf2.C87203r r43, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r44, final zb2.PricingCoachMarkTnlFields r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102566w2(androidx.compose.ui.Modifier, java.util.List, java.lang.String, ig2.w6, java.lang.String, boolean, boolean, boolean, boolean, lr1.b, kotlin.jvm.functions.Function1, zf2.r, com.eg.shareduicomponents.pricesummary.b, zb2.i0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:461:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102568x0(@org.jetbrains.annotations.NotNull final sy.LodgingCategorizedUnit r64, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r65, androidx.compose.p019ui.Modifier r66, boolean r67, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r68, int r69, boolean r70, @org.jetbrains.annotations.NotNull final java.lang.String r71, final boolean r72, boolean r73, @org.jetbrains.annotations.NotNull final lr1.InterfaceC45099b r74, kotlin.jvm.functions.Function2<? super p165d1.C21061g, ? super p165d1.C21061g, kotlin.Unit> r75, zf2.C87203r r76, java.lang.String r77, com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject r78, androidx.compose.runtime.InterfaceC3048a r79, final int r80, final int r81, final int r82) {
        /*
            Method dump skipped, instructions count: 3060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102568x0(sy.i4, ig2.w6, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, int, boolean, java.lang.String, boolean, boolean, lr1.b, kotlin.jvm.functions.Function2, zf2.r, java.lang.String, com.eg.shareduicomponents.pricesummary.b, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: x1 */
    public static final void m102569x1(final LodgingHeader lodgingHeader, final int i14, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(440256614);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(lodgingHeader) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(440256614, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.LodgingPropertySectionHeader (LodgingPropertyUnitCategorization.kt:1221)");
            }
            String text = lodgingHeader.getText();
            if (text != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                interfaceC3048aMo12172C.mo12271u(1891003540);
                if (i14 > 0) {
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                    C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
                    C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1891018793);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ig2.y0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34457u3.m102573y1((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18400a1.m45686b(text, AbstractC52077e.g.f208213b, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 3) | 24576, 232);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34457u3.m102577z1(lodgingHeader, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x2 */
    public static final Unit m102570x2(Modifier modifier, List list, String str, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, String str2, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC45099b interfaceC45099b, Function1 function1, C87203r c87203r, PriceSummaryActionPatternObject priceSummaryActionPatternObject, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m102566w2(modifier, list, str, propertyUnitCategorizationFeatureConfig, str2, z14, z15, z16, z17, interfaceC45099b, function1, c87203r, priceSummaryActionPatternObject, pricingCoachMarkTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final void m102572y0(C34337j7 c34337j7, InterfaceC53434f1 interfaceC53434f1, InterfaceC74590v interfaceC74590v, String str, int i14, String str2, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, C87203r c87203r, InterfaceC53434f1 interfaceC53434f12, InterfaceC53449i1<RatePlan> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1<? super AbstractC65360e0, Unit> function1, InterfaceC77835d interfaceC77835d, ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, RatePlan ratePlan, boolean z15) {
        Offer offer;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout;
        Offer.Action1 action;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;
        EtpDialog etpDialog;
        EtpDialog.Trigger trigger;
        EtpDialog.ClientSideAnalytics clientSideAnalytics;
        Offer offer2;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout2;
        Offer.Action1 action2;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction2;
        ImageCarouselData imageCarouselData;
        String id4;
        PropertyGalleryData propertyGalleryDataM243530c = C77628d.m243530c(c34337j7, 0, 1, null);
        List<ImageCarouselData> listM243525g = propertyGalleryDataM243530c.m243525g();
        int size = listM243525g != null ? listM243525g.size() : 0;
        String str3 = z15 ? "PDP_ROOM_INFO" : "PDP_ROOMS_AND_RATES";
        PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
        Integer intOrNull = (propertyUnitM102221p == null || (id4 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
        int iM102400I0 = z15 ? m102400I0(interfaceC53434f12) : interfaceC53434f1.getIntValue();
        List<ImageCarouselData> listM243525g2 = propertyGalleryDataM243530c.m243525g();
        String trackingId = (listM243525g2 == null || (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g2, m102400I0(interfaceC53434f12))) == null) ? null : imageCarouselData.getTrackingId();
        if (trackingId == null) {
            trackingId = "";
        }
        C34504y6.m102781w(interfaceC74590v, size, str3, iM102400I0, trackingId, (528 & 16) != 0 ? "Product Details" : null, str, intOrNull, i14, str2, (528 & 512) != 0 ? "rooms_and_rates" : null);
        if (z15) {
            RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
            List<LodgingPrepareCheckoutAction.MoreDetailsAnalyticsList> listM219288e = (priceDetail == null || (offer2 = priceDetail.getOffer()) == null || (lodgingPrepareCheckout2 = offer2.getLodgingPrepareCheckout()) == null || (action2 = lodgingPrepareCheckout2.getAction()) == null || (lodgingPrepareCheckoutAction2 = action2.getLodgingPrepareCheckoutAction()) == null) ? null : lodgingPrepareCheckoutAction2.m219288e();
            if (listM219288e != null) {
                Iterator<T> it = listM219288e.iterator();
                while (it.hasNext()) {
                    UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((LodgingPrepareCheckoutAction.MoreDetailsAnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
                    interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), C77793n.m244609E(uisPrimeClientSideAnalytics.m120756c()));
                }
            }
        } else {
            RatePlan.PriceDetail priceDetail2 = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
            List<LodgingPrepareCheckoutAction.AnalyticsList> listM219286c = (priceDetail2 == null || (offer = priceDetail2.getOffer()) == null || (lodgingPrepareCheckout = offer.getLodgingPrepareCheckout()) == null || (action = lodgingPrepareCheckout.getAction()) == null || (lodgingPrepareCheckoutAction = action.getLodgingPrepareCheckoutAction()) == null) ? null : lodgingPrepareCheckoutAction.m219286c();
            if (listM219286c != null) {
                Iterator<T> it4 = listM219286c.iterator();
                while (it4.hasNext()) {
                    UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics2 = ((LodgingPrepareCheckoutAction.AnalyticsList) it4.next()).getUisPrimeClientSideAnalytics();
                    interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics2.getReferrerId(), uisPrimeClientSideAnalytics2.getLinkName(), vr0.f205000g.getRawValue(), C77793n.m244609E(uisPrimeClientSideAnalytics2.m120756c()));
                }
            }
        }
        if (C40108c.m120436e(ratePlan)) {
            RatePlan.ReserveCallToAction reserveCallToAction = ratePlan.getReserveCallToAction();
            ClientSideAnalytics clientSideAnalytics2 = (reserveCallToAction == null || (etpDialog = reserveCallToAction.getEtpDialog()) == null || (trigger = etpDialog.getTrigger()) == null || (clientSideAnalytics = trigger.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getClientSideAnalytics();
            if (clientSideAnalytics2 != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
            }
            m102380D0(interfaceC53449i1, ratePlan);
            return;
        }
        if (!propertyUnitCategorizationFeatureConfig.getIsGTLodgingIntegrationEnabled() || c87203r == null || !c87203r.m273975M3()) {
            m102509i1(interfaceC74590v, c34337j7, propertyUnitCategorizationFeatureConfig, z14, interfaceC45099b, contextInput, function1, interfaceC77835d, shoppingAdaptExCampaignEvents, ratePlan, false, null, 2048, null);
        } else {
            c87203r.m273974L3(new Pair<>(Boolean.FALSE, ratePlan));
            m102388F0(interfaceC53449i12, true);
        }
    }

    /* renamed from: y1 */
    public static final Unit m102573y1(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: y2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102574y2(final ig2.PropertyUnitCategorizationFeatureConfig r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34457u3.m102574y2(ig2.w6, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z0 */
    public static final void m102576z0(C20520z c20520z, InterfaceC53449i1<RatePlan> interfaceC53449i1) {
        m102380D0(interfaceC53449i1, null);
        c20520z.m59847g();
    }

    /* renamed from: z1 */
    public static final Unit m102577z1(LodgingHeader lodgingHeader, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m102569x1(lodgingHeader, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z2 */
    public static final Unit m102578z2(PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102574y2(propertyUnitCategorizationFeatureConfig, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}

package tk0;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEventKt;
import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEvent;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutDomainInfo;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal;
import com.expedia.bookings.apollographql.Checkout.fragment.SignalDetail;
import com.expedia.bookings.apollographql.Checkout.fragment.UISignalPayloadSharedType;
import com.expedia.bookings.apollographql.Checkout.fragment.UISignalSharedType;
import com.expedia.bookings.apollographql.Checkout.fragment.UISignalSummary;
import com.expedia.bookings.apollographql.type.InteractionEventName;
import com.expedia.bookings.apollographql.type.UISignal;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndPoint;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateState;
import com.p063eg.checkout.C8904R;
import com.p063eg.checkout.domain.DataNotPresentException;
import com.p063eg.checkout.domain.EmptySessionTokenPresentException;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import fw3.C28469j;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jm1.AbandonBookingPayload;
import jm1.AbstractC37224f;
import jm1.C37206a1;
import jm1.C37208b;
import jm1.C37210b1;
import jm1.C37214c1;
import jm1.C37246k1;
import jm1.C37252m;
import jm1.C37263p0;
import jm1.C37266q0;
import jm1.C37268r;
import jm1.C37269r0;
import jm1.C37271s;
import jm1.C37276t1;
import jm1.C37280v;
import jm1.C37281v0;
import jm1.C37282v1;
import jm1.C37284w0;
import jm1.C37287x0;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.CheckoutReloadModuleSignalPayload;
import jm1.EnumC37216d;
import jm1.EnumC37233h0;
import jm1.InterfaceC37222e1;
import jm1.UpdateAndBookMutationPayload;
import jm1.UpdateSignalPayload;
import jm1.ValidationSignalPayload;
import kk0.CheckoutSessionIdentifier;
import kotlin.C53513x2;
import kotlin.C69017z0;
import kotlin.CheckoutValidationState;
import kotlin.Function;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ModuleValidationState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.NotificationInModuleMessageInput;
import md0.UISignalPayloadSharedInput;
import md0.UISignalSummaryInput;
import md0.mp2;
import md0.sf2;
import md0.ue2;
import md0.ve2;
import md0.xx1;
import nk0.C55354a;
import nk0.C55355b;
import nk0.C55357d;
import nk0.C55358e;
import nk0.C55361h;
import nk0.C55362i;
import nk0.C55364k;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p735xc.CheckoutDetailsBookButtonQuery;
import p740xh.MessageModuleData;
import qk0.C62527h;
import rk0.C65649d;
import ru.InsurtechSignal;
import tj0.ComponentReadyForInteraction;
import tj0.EnumC72665t;
import tj0.EnumC72667v;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.SingleAction;
import tj0.ViewUsable;
import tk0.AbstractC72861b0;
import tk0.AbstractC72892y;
import tk0.InterfaceC72886s;
import tk0.InterfaceC72888u;
import vj0.InterfaceC77835d;
import xj0.InterfaceC83041d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.C85666f;
import yk0.C85669i;

/* compiled from: CheckoutContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000Î\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B±\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020/H\u0002¢\u0006\u0004\b3\u00101J\u000f\u00104\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00101J\u000f\u00105\u001a\u00020/H\u0002¢\u0006\u0004\b5\u00101J\u0018\u00108\u001a\u00020/2\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b:\u00101J\u0019\u0010=\u001a\u00020/2\b\b\u0002\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020/2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020/H\u0002¢\u0006\u0004\bC\u00101J!\u0010H\u001a\u0004\u0018\u00010G2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010DH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020/2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u0018\u0010O\u001a\u00020/2\u0006\u0010N\u001a\u00020GH\u0082@¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020/2\u0006\u0010K\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u0018\u0010V\u001a\u00020/2\u0006\u0010U\u001a\u00020TH\u0082@¢\u0006\u0004\bV\u0010WJ+\u0010\\\u001a\u00020/2\u0006\u0010X\u001a\u00020G2\u0006\u0010Z\u001a\u00020Y2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020/2\u0006\u0010X\u001a\u00020GH\u0002¢\u0006\u0004\b^\u0010_J\u001f\u0010a\u001a\u00020/2\u0006\u0010X\u001a\u00020G2\u0006\u0010`\u001a\u00020;H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020/H\u0002¢\u0006\u0004\bc\u00101J\u0017\u0010e\u001a\u00020;2\u0006\u0010K\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020;2\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010l\u001a\u00020/2\u0006\u0010X\u001a\u00020G2\u0006\u0010k\u001a\u00020GH\u0002¢\u0006\u0004\bl\u0010mJ;\u0010s\u001a\u00020/2\u0006\u0010n\u001a\u00020G2\"\b\u0002\u0010r\u001a\u001c\u0012\u0004\u0012\u00020p\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020G\u0012\u0006\u0012\u0004\u0018\u00010q0o0oH\u0002¢\u0006\u0004\bs\u0010tJ\"\u0010w\u001a\u00020/2\u0006\u0010u\u001a\u00020G2\b\b\u0002\u0010v\u001a\u00020;H\u0082@¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020G2\u0006\u0010X\u001a\u00020GH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010}\u001a\u00020;2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020/2\u0006\u0010X\u001a\u00020GH\u0002¢\u0006\u0004\b\u007f\u0010_J$\u0010\u0082\u0001\u001a\u00020/2\u0006\u0010X\u001a\u00020G2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0084\u0001\u00101J\u0011\u0010\u0085\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0085\u0001\u00101J#\u0010\u0087\u0001\u001a\u00020/2\u0006\u0010X\u001a\u00020G2\u0007\u0010Z\u001a\u00030\u0086\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J#\u0010\u008a\u0001\u001a\u00020/2\u0006\u0010X\u001a\u00020G2\u0007\u0010Z\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0019\u0010\u008c\u0001\u001a\u00020/2\u0006\u0010X\u001a\u00020GH\u0002¢\u0006\u0005\b\u008c\u0001\u0010_J\u0011\u0010\u008d\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u008d\u0001\u00101J\u0013\u0010\u008e\u0001\u001a\u00020/H\u0082@¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u00020/2\u0006\u0010X\u001a\u00020GH\u0002¢\u0006\u0005\b\u0090\u0001\u0010_J\u0012\u0010\u0091\u0001\u001a\u00020;H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0093\u0001\u00101J\u0011\u0010\u0094\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0094\u0001\u00101J\u0011\u0010\u0095\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0095\u0001\u00101J\u0011\u0010\u0096\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u0096\u0001\u00101J6\u0010\u009a\u0001\u001a\u00020/2\b\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010GH\u0082@¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u009c\u0001\u00101J\u0011\u0010\u009d\u0001\u001a\u00020/H\u0002¢\u0006\u0005\b\u009d\u0001\u00101J\u0012\u0010\u009e\u0001\u001a\u00020;H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u0092\u0001J\u0012\u0010\u009f\u0001\u001a\u00020;H\u0002¢\u0006\u0006\b\u009f\u0001\u0010\u0092\u0001J$\u0010¡\u0001\u001a\u00020/2\u0006\u0010N\u001a\u00020G2\u0007\u0010 \u0001\u001a\u00020GH\u0082@¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001d\u0010¥\u0001\u001a\u00020/2\b\u0010¤\u0001\u001a\u00030£\u0001H\u0082@¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001d\u0010§\u0001\u001a\u00020/2\b\u0010¤\u0001\u001a\u00030£\u0001H\u0082@¢\u0006\u0006\b§\u0001\u0010¦\u0001J-\u0010¨\u0001\u001a\u00020/2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D2\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J]\u0010¯\u0001\u001a\u00020/2\u000f\u0010ª\u0001\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010D2\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010G2\u000b\b\u0002\u0010«\u0001\u001a\u0004\u0018\u00010G2\u000b\b\u0002\u0010¬\u0001\u001a\u0004\u0018\u00010G2\u0012\b\u0002\u0010®\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010DH\u0082@¢\u0006\u0006\b¯\u0001\u0010°\u0001J'\u0010²\u0001\u001a\u0005\u0018\u00010±\u00012\u0010\u0010®\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010DH\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J$\u0010µ\u0001\u001a\u00020/2\u0010\u0010´\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010DH\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J&\u0010¹\u0001\u001a\u0004\u0018\u00010G2\u0010\u0010¸\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010G0·\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001b\u0010¼\u0001\u001a\u00020/2\u0007\u0010»\u0001\u001a\u00020GH\u0082@¢\u0006\u0005\b¼\u0001\u0010PJ\u001b\u0010¾\u0001\u001a\u00020/2\u0007\u0010½\u0001\u001a\u00020GH\u0082@¢\u0006\u0005\b¾\u0001\u0010PJ\u001b\u0010¿\u0001\u001a\u00020/2\u0007\u0010½\u0001\u001a\u00020GH\u0082@¢\u0006\u0005\b¿\u0001\u0010PJ\u0018\u0010À\u0001\u001a\u00020/2\u0006\u00107\u001a\u000206¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001c\u0010Ã\u0001\u001a\u00020/2\t\u0010Â\u0001\u001a\u0004\u0018\u00010GH\u0000¢\u0006\u0005\bÃ\u0001\u0010_J\u0013\u0010Ä\u0001\u001a\u00020/H\u0080@¢\u0006\u0006\bÄ\u0001\u0010\u008f\u0001J\u0012\u0010Å\u0001\u001a\u00020GH\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0018\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020G0DH\u0000¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0012\u0010É\u0001\u001a\u00020;H\u0000¢\u0006\u0006\bÉ\u0001\u0010\u0092\u0001J\"\u0010Ê\u0001\u001a\u00020;2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010DH\u0007¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001b\u0010Ì\u0001\u001a\u00020/2\u0007\u0010½\u0001\u001a\u00020GH\u0086@¢\u0006\u0005\bÌ\u0001\u0010PJ\u001c\u0010Í\u0001\u001a\u00020/2\b\u0010u\u001a\u0004\u0018\u00010GH\u0086@¢\u0006\u0005\bÍ\u0001\u0010PR\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0016\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0016\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u0016\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001a\u0010½\u0001\u001a\u00030ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001a\u0010ü\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0019\u0010ÿ\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0019\u0010\u0082\u0002\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0084\u0002\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0081\u0002R2\u0010\u008a\u0002\u001a\u00020;2\u0007\u0010\u0085\u0002\u001a\u00020;8@@@X\u0080\u008e\u0002¢\u0006\u0017\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0092\u0001\"\u0005\b\u0089\u0002\u0010>R\u001e\u0010\u008e\u0002\u001a\t\u0012\u0004\u0012\u00020;0\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R&\u0010\u0094\u0002\u001a\t\u0012\u0004\u0012\u00020;0\u008f\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R!\u0010\u0097\u0002\u001a\u0004\u0018\u00010G8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0002\u0010\u0081\u0002\u001a\u0006\b\u0096\u0002\u0010Æ\u0001R\u001e\u0010\u0099\u0002\u001a\t\u0012\u0004\u0012\u00020;0\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u008d\u0002R&\u0010\u009c\u0002\u001a\t\u0012\u0004\u0012\u00020;0\u008f\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010\u0091\u0002\u001a\u0006\b\u009b\u0002\u0010\u0093\u0002R \u0010\u009f\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bþ\u0001\u0010\u009d\u0002\u001a\u0006\b\u009e\u0002\u0010\u0092\u0001R \u0010¢\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0002\u0010\u009d\u0002\u001a\u0006\b¡\u0002\u0010\u0092\u0001R \u0010¥\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0002\u0010\u009d\u0002\u001a\u0006\b¤\u0002\u0010\u0092\u0001R \u0010¨\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0002\u0010\u009d\u0002\u001a\u0006\b§\u0002\u0010\u0092\u0001R \u0010«\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0002\u0010\u009d\u0002\u001a\u0006\bª\u0002\u0010\u0092\u0001R \u0010®\u0002\u001a\u00020;8@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b¬\u0002\u0010\u009d\u0002\u001a\u0006\b\u00ad\u0002\u0010\u0092\u0001R \u0010±\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0002\u0010\u009d\u0002\u001a\u0006\b°\u0002\u0010\u0092\u0001R \u0010´\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b²\u0002\u0010\u009d\u0002\u001a\u0006\b³\u0002\u0010\u0092\u0001R \u0010·\u0002\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0002\u0010\u009d\u0002\u001a\u0006\b¶\u0002\u0010\u0092\u0001R \u0010º\u0002\u001a\u00020;8@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0002\u0010\u009d\u0002\u001a\u0006\b¹\u0002\u0010\u0092\u0001R \u0010½\u0002\u001a\u00020;8@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b»\u0002\u0010\u009d\u0002\u001a\u0006\b¼\u0002\u0010\u0092\u0001R.\u0010@\u001a\u00020?8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b¾\u0002\u0010þ\u0001\u0012\u0005\bÂ\u0002\u00101\u001a\u0006\b¿\u0002\u0010À\u0002\"\u0005\bÁ\u0002\u0010BR!\u0010Å\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ã\u00020\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0002\u0010\u008d\u0002R&\u0010È\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ã\u00020\u008f\u00028\u0006¢\u0006\u0010\n\u0006\bÆ\u0002\u0010\u0091\u0002\u001a\u0006\bÇ\u0002\u0010\u0093\u0002R!\u0010Ë\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010É\u00020\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0002\u0010\u008d\u0002R&\u0010Î\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010É\u00020\u008f\u00028\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010\u0091\u0002\u001a\u0006\bÍ\u0002\u0010\u0093\u0002R1\u0010×\u0002\u001a\u00030Ï\u00028\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÐ\u0002\u0010Ñ\u0002\u0012\u0005\bÖ\u0002\u00101\u001a\u0006\bÒ\u0002\u0010Ó\u0002\"\u0006\bÔ\u0002\u0010Õ\u0002R\u001e\u0010Û\u0002\u001a\t\u0012\u0004\u0012\u0002060Ø\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0002\u0010Ú\u0002R\u001f\u0010Þ\u0002\u001a\n\u0012\u0005\u0012\u00030Ü\u00020\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0002\u0010\u008d\u0002R\u001f\u0010á\u0002\u001a\n\u0012\u0005\u0012\u00030ß\u00020Ø\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0002\u0010Ú\u0002R\u0018\u0010å\u0002\u001a\u00030â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0002\u0010ä\u0002R\u0018\u0010è\u0002\u001a\u00030æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0002\u0010 \u0002R$\u0010ì\u0002\u001a\u000f\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020;0é\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0002\u0010ë\u0002R\u001b\u0010î\u0002\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0002\u0010\u0081\u0002R\u0018\u0010ò\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0002\u0010ñ\u0002R\u0018\u0010ô\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0002\u0010ñ\u0002R\u0018\u0010ö\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0002\u0010ñ\u0002R3\u0010ù\u0002\u001a\u001e\u0012\u0004\u0012\u00020G\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020Y\u0012\u0006\u0012\u0004\u0018\u00010G0÷\u00020é\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0002\u0010ë\u0002R\u0019\u0010û\u0002\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0002\u0010Ù\u0002R\u0019\u0010ý\u0002\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0002\u0010Ù\u0002R#\u0010\u0080\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00020\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0002\u0010\u008d\u0002R)\u0010\u0083\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00020\u008f\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0003\u0010\u0091\u0002\u001a\u0006\b\u0082\u0003\u0010\u0093\u0002R2\u0010\u008b\u0003\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0084\u0003\u0010\u0085\u0003\u0012\u0005\b\u008a\u0003\u00101\u001a\u0006\b\u0086\u0003\u0010\u0087\u0003\"\u0006\b\u0088\u0003\u0010\u0089\u0003R\u001c\u0010\u008d\u0003\u001a\n\u0012\u0005\u0012\u00030Ü\u00020\u008f\u00028F¢\u0006\b\u001a\u0006\b\u008c\u0003\u0010\u0093\u0002R\u001c\u0010\u0091\u0003\u001a\n\u0012\u0005\u0012\u00030ß\u00020\u008e\u00038F¢\u0006\b\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003R\u001e\u0010\u0092\u0003\u001a\t\u0012\u0004\u0012\u00020;0\u008f\u00028\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0092\u0003\u0010\u0093\u0002¨\u0006\u0093\u0003"}, m122960d2 = {"Ltk0/p;", "Landroidx/lifecycle/d1;", "Ljm1/e1;", "Lnk0/e;", "getSessionInfoUseCase", "Lnk0/b;", "bookProductUseCase", "Lnk0/a;", "abandonBookingUseCase", "Lnk0/i;", "updateAndBookUseCase", "Lnk0/k;", "validationOKCCSessionUseCase", "Lnk0/h;", "publishInteractionUseCase", "Lyk0/f;", "logger", "Lcom/expedia/analytics/legacy/AppAnalytics;", "tracker", "Ltk0/v;", "checkoutTnlEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lxj0/d;", "templateDataProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "Lnk0/d;", "bookButtonUseCase", "Lqk0/h;", "networkStatusProvider", "Lvj0/d;", "signalProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "egCookieHandler", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "<init>", "(Lnk0/e;Lnk0/b;Lnk0/a;Lnk0/i;Lnk0/k;Lnk0/h;Lyk0/f;Lcom/expedia/analytics/legacy/AppAnalytics;Ltk0/v;Ltj0/c0;Lxj0/d;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lokhttp3/OkHttpClient;Lcom/expedia/bookings/server/EndpointProviderInterface;Lnk0/d;Lqk0/h;Lvj0/d;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;)V", "", "I5", "()V", "E5", "H4", "D5", "f4", "Ltk0/s;", "event", "D4", "(Ltk0/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B5", "", "isDuplicateBookingForSameFlow", "d5", "(Z)V", "", "bookMutationRetryCount", "c5", "(I)V", "C5", "", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "signals", "", "i4", "(Ljava/util/List;)Ljava/lang/String;", "Ljm1/f;", "signal", "v5", "(Ljm1/f;)V", "orderId", "u5", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljm1/t1;", "B4", "(Ljm1/t1;)V", "Ltk0/j0;", "failureData", "w5", "(Ltk0/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moduleName", "Ltk0/b0;", "state", "bookingFlowIdentifier", "W5", "(Ljava/lang/String;Ltk0/b0;Ljava/lang/String;)V", "o5", "(Ljava/lang/String;)V", "isModuleLoadSuccess", "Y5", "(Ljava/lang/String;Z)V", "F5", "Ljm1/z0;", "G4", "(Ljm1/z0;)Z", "Lcom/expedia/bookings/apollographql/type/UISignal;", "uiSignal", "Z4", "(Lcom/expedia/bookings/apollographql/type/UISignal;)Z", GrowthMobileProviderImpl.MESSAGE, "l4", "(Ljava/lang/String;Ljava/lang/String;)V", "actionName", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "m4", "(Ljava/lang/String;Ljava/util/Map;)V", "checkoutSessionId", "isValidate", "T5", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r4", "(Ljava/lang/String;)Ljava/lang/String;", "", "throwable", "L5", "(Ljava/lang/Throwable;)Z", "m5", "Ljm1/h0;", "errorType", "l5", "(Ljava/lang/String;Ljm1/h0;)V", "r5", "t5", "Ltk0/b0$g;", "q5", "(Ljava/lang/String;Ltk0/b0$g;)V", "Ltk0/b0$d;", "s5", "(Ljava/lang/String;Ltk0/b0$d;)V", "p5", "R5", "g4", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n5", "b5", "()Z", "Q5", "d4", "e4", "c6", "Lcom/expedia/bookings/apollographql/type/InteractionEventName;", "eventName", "errorToken", "x5", "(Lcom/expedia/bookings/apollographql/type/InteractionEventName;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h5", "Z5", "Y4", "X4", "bookMutationType", "j5", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ltk0/b;", "failurePayload", "i5", "(Ltk0/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A4", "C4", "(Ljava/util/List;Ljava/lang/String;)V", "signalList", "errorName", "errorDescription", "Lcom/expedia/bookings/apollographql/Checkout/fragment/UISignalSharedType;", "serverSideSignals", "E4", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/fr4;", "j4", "(Ljava/util/List;)Lmd0/fr4;", "serverSideV2Signals", "A5", "(Ljava/util/List;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "result", "h4", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Ljava/lang/String;", "targetModule", "z5", CarConstants.KEY_LINE_OF_BUSINESS, "g5", "f5", "k5", "(Ltk0/s;)V", "url", "V5", "k4", "c4", "()Ljava/lang/String;", "s4", "()Ljava/util/List;", "U4", "N5", "(Ljava/util/List;)Z", "b6", "n4", "d", "Lnk0/e;", "e", "Lnk0/b;", PhoneLaunchActivity.TAG, "Lnk0/a;", "g", "Lnk0/i;", "h", "Lnk0/k;", "i", "Lnk0/h;", "j", "Lyk0/f;", "k", "Lcom/expedia/analytics/legacy/AppAnalytics;", "l", "Ltk0/v;", "m", "Ltj0/c0;", "n", "Lxj0/d;", "o", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "p", "Lokhttp3/OkHttpClient;", "q", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "r", "Lnk0/d;", "s", "Lqk0/h;", "t", "Lvj0/d;", "u", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", Defaults.ABLY_VERSION_PARAM, "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "w", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "Lmd0/xx1;", "x", "Lmd0/xx1;", "Lsk0/y0;", "y", "Lsk0/y0;", "validationState", "z", "I", "getSessionRetryCount", "A", "Ljava/lang/String;", "_bookingFlowIdentifier", "B", "_bookMutationIdentifier", "<set-?>", "C", "Ln0/i1;", "O4", "H5", "isBookingInProgress", "Law3/e0;", "D", "Law3/e0;", "_isHapticsActive", "Law3/s0;", "E", "Law3/s0;", "P4", "()Law3/s0;", "isHapticsActive", "F", "q4", "domainUrl", "G", "_isUserLoggedIn", "H", "a5", "isUserLoggedIn", "Lkotlin/Lazy;", "v4", "shouldShowCollapsibleSmartFormAndPaymentModule", "J", "w4", "shouldShowProductCollapsibleModule", "K", "I4", "isAffirmFOPEnabled", "L", "S4", "isPaypalTnlEnabled", "M", "t4", "sequentialGetSessionQueryTnlEnabled", "N", "V4", "isQueryBoundBookButtonEnabled", "O", "M4", "isBookingFlowIdentifierTnLEnabled", "P", "Q4", "isNewInModuleErrorEnabled", "Q", "u4", "shouldRetryBookMutation", "R", "K4", "isBigBatchTestEnabled", "S", "x4", "shouldUseTemplateApi", "T", "getBookMutationRetryCount", "()I", "setBookMutationRetryCount", "getBookMutationRetryCount$annotations", "Lxc/a$c;", "U", "_checkoutBookButtonData", "V", "o4", "checkoutBookButtonData", "Lxc/a$d;", "W", "_checkoutBookingDialogData", "X", "p4", "checkoutBookingDialogData", "Lkk0/a;", "Y", "Lkk0/a;", "getModuleIdentifiers$checkout_release", "()Lkk0/a;", "J5", "(Lkk0/a;)V", "getModuleIdentifiers$checkout_release$annotations", "moduleIdentifiers", "Law3/d0;", "Z", "Law3/d0;", "eventSink", "Ltk0/t;", "u0", "_uiState", "Ltk0/u;", "v0", "_uiEvent", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "w0", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "templateInput", "", "x0", "nttiStartTime", "", "y0", "Ljava/util/Map;", "nttiModuleLoadState", "z0", PackagesConstants.PACKAGES_CHECKOUT_URL, "Lyk0/i;", "A0", "Lyk0/i;", "timeToConversion", "B0", "timeToBook", "C0", "checkoutPageLoadTime", "Lkotlin/Pair;", "D0", "modulesState", "E0", "isCheckoutPresented", "F0", "isNTTIReported", "Lcom/eg/android/core/template/models/TemplateState;", "G0", "_templateState", "H0", "y4", "templateState", "I0", "Ljava/lang/Object;", "getBookingPayload", "()Ljava/lang/Object;", "setBookingPayload", "(Ljava/lang/Object;)V", "getBookingPayload$annotations", "bookingPayload", "getUiState", "uiState", "Law3/i0;", "z4", "()Law3/i0;", "uiEvent", "isOnline", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tk0.p */
/* loaded from: classes17.dex */
public final class C72883p extends AbstractC4086d1 implements InterfaceC37222e1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public String _bookingFlowIdentifier;

    /* renamed from: A0, reason: from kotlin metadata */
    @NotNull
    public final C85669i timeToConversion;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public String _bookMutationIdentifier;

    /* renamed from: B0, reason: from kotlin metadata */
    @NotNull
    public final C85669i timeToBook;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isBookingInProgress;

    /* renamed from: C0, reason: from kotlin metadata */
    @NotNull
    public final C85669i checkoutPageLoadTime;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isHapticsActive;

    /* renamed from: D0, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Pair<AbstractC72861b0, String>> modulesState;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isHapticsActive;

    /* renamed from: E0, reason: from kotlin metadata */
    public boolean isCheckoutPresented;

    /* renamed from: F, reason: from kotlin metadata */
    public final String domainUrl;

    /* renamed from: F0, reason: from kotlin metadata */
    public boolean isNTTIReported;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isUserLoggedIn;

    /* renamed from: G0, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<TemplateState> _templateState;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isUserLoggedIn;

    /* renamed from: H0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<TemplateState> templateState;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Lazy shouldShowCollapsibleSmartFormAndPaymentModule;

    /* renamed from: I0, reason: from kotlin metadata */
    public Object bookingPayload;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Lazy shouldShowProductCollapsibleModule;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final Lazy isAffirmFOPEnabled;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Lazy isPaypalTnlEnabled;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Lazy sequentialGetSessionQueryTnlEnabled;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final Lazy isQueryBoundBookButtonEnabled;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final Lazy isBookingFlowIdentifierTnLEnabled;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final Lazy isNewInModuleErrorEnabled;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final Lazy shouldRetryBookMutation;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final Lazy isBigBatchTestEnabled;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final Lazy shouldUseTemplateApi;

    /* renamed from: T, reason: from kotlin metadata */
    public int bookMutationRetryCount;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CheckoutDetailsBookButtonQuery.CheckoutBookButton> _checkoutBookButtonData;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CheckoutDetailsBookButtonQuery.CheckoutBookButton> checkoutBookButtonData;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup> _checkoutBookingDialogData;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup> checkoutBookingDialogData;

    /* renamed from: Y, reason: from kotlin metadata */
    public CheckoutSessionIdentifier moduleIdentifiers;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC72886s> eventSink;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C55358e getSessionInfoUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C55355b bookProductUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C55354a abandonBookingUseCase;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C55362i updateAndBookUseCase;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C55364k validationOKCCSessionUseCase;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C55361h publishInteractionUseCase;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C85666f logger;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AppAnalytics tracker;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C72889v checkoutTnlEvaluator;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72640c0 rumTrackerProvider;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC83041d templateDataProvider;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final BexApiContextInputProvider contextProvider;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient okHttpClient;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final EndpointProviderInterface endpointProviderInterface;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C55357d bookButtonUseCase;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C62527h networkStatusProvider;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final BuildConfigProvider buildConfigProvider;

    /* renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CheckoutScreenState> _uiState;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final UserLoginStateChangeListener userLoginStateChangeListener;

    /* renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC72888u> _uiEvent;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final EGCookieHandler egCookieHandler;

    /* renamed from: w0, reason: from kotlin metadata */
    @NotNull
    public final TemplateRequestInput templateInput;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public xx1 lineOfBusiness;

    /* renamed from: x0, reason: from kotlin metadata */
    public final long nttiStartTime;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public CheckoutValidationState validationState;

    /* renamed from: y0, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Boolean> nttiModuleLoadState;

    /* renamed from: z, reason: from kotlin metadata */
    public int getSessionRetryCount;

    /* renamed from: z0, reason: from kotlin metadata */
    public String checkoutUrl;

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {355}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294051d;

        /* compiled from: CheckoutContainerViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tk0.p$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90158a implements InterfaceC5606j, FunctionAdapter {

            /* renamed from: d */
            public final /* synthetic */ C72883p f294053d;

            public C90158a(C72883p c72883p) {
                this.f294053d = c72883p;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC72886s interfaceC72886s, Continuation<? super Unit> continuation) {
                Object objM229434D4 = this.f294053d.m229434D4(interfaceC72886s, continuation);
                return objM229434D4 == C23268a.m68194g() ? objM229434D4 : Unit.f159932a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.f294053d, C72883p.class, "handleEvent", "handleEvent(Lcom/eg/checkout/presentation/checkoutScreen/viewModel/CheckoutScreenAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294051d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C72883p.this.eventSink;
                C90158a c90158a = new C90158a(C72883p.this);
                this.f294051d = 1;
                if (interfaceC5595d0.collect(c90158a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1780, 1789}, m123677m = "publishInteractionEvent")
    /* renamed from: tk0.p$a0 */
    public static final class a0 extends ContinuationImpl {

        /* renamed from: d */
        public Object f294054d;

        /* renamed from: e */
        public Object f294055e;

        /* renamed from: f */
        public Object f294056f;

        /* renamed from: g */
        public Object f294057g;

        /* renamed from: h */
        public /* synthetic */ Object f294058h;

        /* renamed from: j */
        public int f294060j;

        public a0(Continuation<? super a0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294058h = obj;
            this.f294060j |= Integer.MIN_VALUE;
            return C72883p.this.m229511x5(null, null, null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$2", m123675f = "CheckoutContainerViewModel.kt", m123676l = {362}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294061d;

        /* compiled from: CheckoutContainerViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tk0.p$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C72883p f294063d;

            public a(C72883p c72883p) {
                this.f294063d = c72883p;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                C72883p c72883p = this.f294063d;
                Intrinsics.m123812g(bool);
                c72883p.m229485k5(new InterfaceC72886s.UserLoginStateChanged(bool.booleanValue()));
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294061d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(C72883p.this.userLoginStateChangeListener.getUserLoginStateChanged()));
                a aVar = new a(C72883p.this);
                this.f294061d = 1;
                if (interfaceC5604iM25707t.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$resetModuleState$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1179}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$b0 */
    public static final class b0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294064d;

        public b0(Continuation<? super b0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new b0(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294064d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                String str = checkoutSessionId;
                Map map = C72883p.this.modulesState;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(TuplesKt.m122991a(entry.getKey(), new Pair(((AbstractC72861b0) ((Pair) entry.getValue()).m122970e()).toString(), ((Pair) entry.getValue()).m122971f())));
                }
                CheckoutLoggingEvent.CheckoutModuleStateUpdatedEvent checkoutModuleStateUpdatedEvent = new CheckoutLoggingEvent.CheckoutModuleStateUpdatedEvent(str, true, false, Constants.LODGING_LOB_SURVEY, C41077t.m123602v(arrayList));
                this.f294064d = 1;
                if (c85666f.m269095e(level, checkoutModuleStateUpdatedEvent, this) == objM68194g) {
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
            return ((b0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1562, 1568, 1571, 1589, 1598}, m123677m = "executeBookMutation")
    /* renamed from: tk0.p$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f294066d;

        /* renamed from: e */
        public /* synthetic */ Object f294067e;

        /* renamed from: g */
        public int f294069g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294067e = obj;
            this.f294069g |= Integer.MIN_VALUE;
            return C72883p.this.m229476g4(this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$stopCheckoutPagePerformanceTracker$2", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1700}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$c0 */
    public static final class c0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294070d;

        public c0(Continuation<? super c0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new c0(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294070d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                CheckoutLoggingEvent.NTTIPageLoadedEvent nTTIPageLoadedEvent = new CheckoutLoggingEvent.NTTIPageLoadedEvent(true, false, checkoutSessionId, Constants.LODGING_LOB_SURVEY, CheckoutLoggingEventKt.CHECKOUT_FORM_PAGE_NAME, System.currentTimeMillis() - C72883p.this.nttiStartTime);
                this.f294070d = 1;
                if (c85666f.m269095e(level, nTTIPageLoadedEvent, this) == objM68194g) {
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
            return ((c0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.p$d */
    public static final class d<T> implements InterfaceC5606j {
        public d() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(TemplateState templateState, Continuation<? super Unit> continuation) {
            String message;
            C72883p.this._templateState.mo25601h(templateState);
            if (!(templateState instanceof TemplateState.Error)) {
                return Unit.f159932a;
            }
            C85666f c85666f = C72883p.this.logger;
            Log.Level level = Log.Level.ERROR;
            CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
            String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
            if (checkoutSessionId == null) {
                checkoutSessionId = "";
            }
            String str = checkoutSessionId;
            TemplateState.Error error = (TemplateState.Error) templateState;
            Throwable throwable = error.getThrowable();
            if (throwable == null || (message = throwable.getMessage()) == null) {
                message = error.getMessage();
            }
            Object objM269095e = c85666f.m269095e(level, new CheckoutLoggingEvent.TemplateApiErrorEvent(true, false, str, Constants.LODGING_LOB_SURVEY, message, error.getType().name()), continuation);
            return objM269095e == C23268a.m68194g() ? objM269095e : Unit.f159932a;
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$submitBooking$1$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1552}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$d0 */
    public static final class d0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294073d;

        public d0(Continuation<? super d0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new d0(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294073d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C72883p c72883p = C72883p.this;
                this.f294073d = 1;
                if (c72883p.m229476g4(this) == objM68194g) {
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
            return ((d0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {2290, 2299, 2314, 2325}, m123677m = "getBookButtonData")
    /* renamed from: tk0.p$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f294075d;

        /* renamed from: e */
        public Object f294076e;

        /* renamed from: f */
        public /* synthetic */ Object f294077f;

        /* renamed from: h */
        public int f294079h;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294077f = obj;
            this.f294079h |= Integer.MIN_VALUE;
            return C72883p.this.m229490n4(null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1252, 1285, 1288, 1304, 1316, 1325, 1338, 1349}, m123677m = "syncSessionState")
    /* renamed from: tk0.p$e0 */
    public static final class e0 extends ContinuationImpl {

        /* renamed from: d */
        public Object f294080d;

        /* renamed from: e */
        public Object f294081e;

        /* renamed from: f */
        public Object f294082f;

        /* renamed from: g */
        public boolean f294083g;

        /* renamed from: h */
        public /* synthetic */ Object f294084h;

        /* renamed from: j */
        public int f294086j;

        public e0(Continuation<? super e0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294084h = obj;
            this.f294086j |= Integer.MIN_VALUE;
            return C72883p.this.m229455T5(null, false, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {2005}, m123677m = "handleBookingFailureSignals")
    /* renamed from: tk0.p$f */
    public static final class f extends ContinuationImpl {

        /* renamed from: d */
        public Object f294087d;

        /* renamed from: e */
        public Object f294088e;

        /* renamed from: f */
        public /* synthetic */ Object f294089f;

        /* renamed from: h */
        public int f294091h;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294089f = obj;
            this.f294091h |= Integer.MIN_VALUE;
            return C72883p.this.m229428A4(null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$syncSessionState$2", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1274}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$f0 */
    public static final class f0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294092d;

        /* renamed from: f */
        public final /* synthetic */ String f294094f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(String str, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.f294094f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new f0(this.f294094f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294092d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C72883p c72883p = C72883p.this;
                String str = this.f294094f;
                this.f294092d = 1;
                if (c72883p.m229455T5(str, true, this) == objM68194g) {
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
            return ((f0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {419, 432, 442, Defaults.TLS_PORT, 445, 490, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 511, 515, 520}, m123677m = "handleEvent")
    /* renamed from: tk0.p$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f294095d;

        /* renamed from: e */
        public Object f294096e;

        /* renamed from: f */
        public /* synthetic */ Object f294097f;

        /* renamed from: h */
        public int f294099h;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294097f = obj;
            this.f294099h |= Integer.MIN_VALUE;
            return C72883p.this.m229434D4(null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$updateModuleState$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1103}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$g0 */
    public static final class g0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294100d;

        public g0(Continuation<? super g0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new g0(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294100d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                String str = checkoutSessionId;
                Map map = C72883p.this.modulesState;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(TuplesKt.m122991a(entry.getKey(), new Pair(((AbstractC72861b0) ((Pair) entry.getValue()).m122970e()).toString(), ((Pair) entry.getValue()).m122971f())));
                }
                CheckoutLoggingEvent.CheckoutModuleStateUpdatedEvent checkoutModuleStateUpdatedEvent = new CheckoutLoggingEvent.CheckoutModuleStateUpdatedEvent(str, true, false, Constants.LODGING_LOB_SURVEY, C41077t.m123602v(arrayList));
                this.f294100d = 1;
                if (c85666f.m269095e(level, checkoutModuleStateUpdatedEvent, this) == objM68194g) {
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
            return ((g0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {2086, 2113}, m123677m = "handleServerSideSignals")
    /* renamed from: tk0.p$h */
    public static final class h extends ContinuationImpl {

        /* renamed from: d */
        public Object f294102d;

        /* renamed from: e */
        public Object f294103e;

        /* renamed from: f */
        public /* synthetic */ Object f294104f;

        /* renamed from: h */
        public int f294106h;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294104f = obj;
            this.f294106h |= Integer.MIN_VALUE;
            return C72883p.this.m229436E4(null, null, null, null, null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$validateAndStartBookingFlow$1$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1862, 1872}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$h0 */
    public static final class h0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294107d;

        public h0(Continuation<? super h0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new h0(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00c3, code lost:
        
            if (r13.emit(r1, r12) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f294107d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r13)
                goto Lc6
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1b:
                kotlin.ResultKt.m122984b(r13)
                goto L97
            L20:
                kotlin.ResultKt.m122984b(r13)
                tk0.p r13 = tk0.C72883p.this
                yk0.f r13 = tk0.C72883p.m229381J3(r13)
                com.expedia.android.foundation.remotelogger.model.Log$Level r1 = com.expedia.android.foundation.remotelogger.model.Log.Level.INFO
                tk0.p r4 = tk0.C72883p.this
                aw3.e0 r4 = tk0.C72883p.m229396R3(r4)
                java.lang.Object r4 = r4.getValue()
                tk0.t r4 = (tk0.CheckoutScreenState) r4
                kk0.a r4 = r4.getModuleIdentifiers()
                if (r4 == 0) goto L42
                java.lang.String r4 = r4.getCheckoutSessionId()
                goto L43
            L42:
                r4 = 0
            L43:
                if (r4 != 0) goto L47
                java.lang.String r4 = ""
            L47:
                r8 = r4
                tk0.p r4 = tk0.C72883p.this
                java.util.Map r4 = tk0.C72883p.m229383K3(r4)
                java.util.ArrayList r5 = new java.util.ArrayList
                int r6 = r4.size()
                r5.<init>(r6)
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L5f:
                boolean r6 = r4.hasNext()
                if (r6 == 0) goto L81
                java.lang.Object r6 = r4.next()
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6
                java.lang.Object r7 = r6.getKey()
                java.lang.Object r6 = r6.getValue()
                kotlin.Pair r6 = (kotlin.Pair) r6
                java.lang.String r6 = r6.toString()
                kotlin.Pair r6 = kotlin.TuplesKt.m122991a(r7, r6)
                r5.add(r6)
                goto L5f
            L81:
                java.util.Map r10 = kotlin.collections.C41077t.m123602v(r5)
                com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$ValidationSuccess r5 = new com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$ValidationSuccess
                r6 = 1
                r7 = 0
                java.lang.String r9 = "LODGING"
                r5.<init>(r6, r7, r8, r9, r10)
                r12.f294107d = r3
                java.lang.Object r13 = r13.m269095e(r1, r5, r12)
                if (r13 != r0) goto L97
                goto Lc5
            L97:
                tk0.p r13 = tk0.C72883p.this
                aw3.d0 r13 = tk0.C72883p.m229395Q3(r13)
                tk0.u$c r1 = new tk0.u$c
                jm1.b1 r3 = new jm1.b1
                jm1.e2 r4 = new jm1.e2
                jm1.c2 r6 = jm1.EnumC37215c2.f143012d
                jm1.y1 r7 = jm1.EnumC37291y1.f143205d
                tk0.p r5 = tk0.C72883p.this
                java.lang.String r9 = tk0.C72883p.m229391O3(r5)
                r10 = 9
                r11 = 0
                r5 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                java.lang.String r5 = "checkout"
                r3.<init>(r5, r4)
                r1.<init>(r3)
                r12.f294107d = r2
                java.lang.Object r12 = r13.emit(r1, r12)
                if (r12 != r0) goto Lc6
            Lc5:
                return r0
            Lc6:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.h0.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$logBookMutationRetryEvent$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {573}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294109d;

        /* renamed from: f */
        public final /* synthetic */ int f294111f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f294111f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new i(this.f294111f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294109d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                String str = checkoutSessionId;
                Map map = C72883p.this.modulesState;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(TuplesKt.m122991a(entry.getKey(), new Pair(((AbstractC72861b0) ((Pair) entry.getValue()).m122970e()).toString(), ((Pair) entry.getValue()).m122971f())));
                }
                CheckoutLoggingEvent.BookMutationRetryEvent bookMutationRetryEvent = new CheckoutLoggingEvent.BookMutationRetryEvent(true, false, str, Constants.LODGING_LOB_SURVEY, null, "", C41077t.m123602v(arrayList), this.f294111f, 16, null);
                this.f294109d = 1;
                if (c85666f.m269095e(level, bookMutationRetryEvent, this) == objM68194g) {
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {2201, 2207, 2221, 2222, 2227, 2228, 2230}, m123677m = "validateOKCCSession")
    /* renamed from: tk0.p$i0 */
    public static final class i0 extends ContinuationImpl {

        /* renamed from: d */
        public Object f294112d;

        /* renamed from: e */
        public Object f294113e;

        /* renamed from: f */
        public Object f294114f;

        /* renamed from: g */
        public /* synthetic */ Object f294115g;

        /* renamed from: i */
        public int f294117i;

        public i0(Continuation<? super i0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294115g = obj;
            this.f294117i |= Integer.MIN_VALUE;
            return C72883p.this.m229467b6(null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$logBookingInitiatedEvent$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {551}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294118d;

        /* renamed from: f */
        public final /* synthetic */ boolean f294120f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z14, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f294120f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new j(this.f294120f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294118d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                String str = checkoutSessionId;
                Map map = C72883p.this.modulesState;
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(TuplesKt.m122991a(entry.getKey(), new Pair(((AbstractC72861b0) ((Pair) entry.getValue()).m122970e()).toString(), ((Pair) entry.getValue()).m122971f())));
                }
                CheckoutLoggingEvent.BookingInitiated bookingInitiated = new CheckoutLoggingEvent.BookingInitiated(true, false, str, Constants.LODGING_LOB_SURVEY, null, "", C41077t.m123602v(arrayList), this.f294120f, 16, null);
                this.f294118d = 1;
                if (c85666f.m269095e(level, bookingInitiated, this) == objM68194g) {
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
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$verifyAndLogCheckoutPresented$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1748, 1760}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$j0 */
    public static final class j0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294121d;

        public j0(Continuation<? super j0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new j0(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0086, code lost:
        
            if (tk0.C72883p.m229426y5(r0, r2, null, null, r21, 6, null) == r7) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                r21 = this;
                r4 = r21
                java.lang.Object r7 = du3.C23268a.m68194g()
                int r0 = r4.f294121d
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L21
                if (r0 == r2) goto L1d
                if (r0 != r1) goto L15
                kotlin.ResultKt.m122984b(r22)
                goto L89
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                kotlin.ResultKt.m122984b(r22)
                goto L77
            L21:
                kotlin.ResultKt.m122984b(r22)
                tk0.p r0 = tk0.C72883p.this
                yk0.f r0 = tk0.C72883p.m229381J3(r0)
                com.expedia.android.foundation.remotelogger.model.Log$Level r3 = com.expedia.android.foundation.remotelogger.model.Log.Level.INFO
                tk0.p r5 = tk0.C72883p.this
                aw3.e0 r5 = tk0.C72883p.m229396R3(r5)
                java.lang.Object r5 = r5.getValue()
                tk0.t r5 = (tk0.CheckoutScreenState) r5
                kk0.a r5 = r5.getModuleIdentifiers()
                if (r5 == 0) goto L43
                java.lang.String r5 = r5.getCheckoutSessionId()
                goto L44
            L43:
                r5 = 0
            L44:
                if (r5 != 0) goto L48
                java.lang.String r5 = ""
            L48:
                r11 = r5
                tk0.p r5 = tk0.C72883p.this
                yk0.i r5 = tk0.C72883p.m229374E3(r5)
                long r15 = r5.m269104b()
                tk0.p r5 = tk0.C72883p.this
                boolean r17 = r5.m229510x4()
                tk0.p r5 = tk0.C72883p.this
                boolean r18 = r5.m229445K4()
                com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$CheckoutPresented r8 = new com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEvent$CheckoutPresented
                r19 = 48
                r20 = 0
                r9 = 1
                r10 = 0
                java.lang.String r12 = "LODGING"
                r13 = 0
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20)
                r4.f294121d = r2
                java.lang.Object r0 = r0.m269095e(r3, r8, r4)
                if (r0 != r7) goto L77
                goto L88
            L77:
                tk0.p r0 = tk0.C72883p.this
                com.expedia.bookings.apollographql.type.InteractionEventName r2 = com.expedia.bookings.apollographql.type.InteractionEventName.CHECKOUT_PAGE_LOAD
                r4.f294121d = r1
                r1 = r2
                r2 = 0
                r3 = 0
                r5 = 6
                r6 = 0
                java.lang.Object r0 = tk0.C72883p.m229426y5(r0, r1, r2, r3, r4, r5, r6)
                if (r0 != r7) goto L89
            L88:
                return r7
            L89:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.j0.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onBookButtonClicked$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1826}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294123d;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new k(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294123d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                CheckoutLoggingEvent.BookButtonClicked bookButtonClicked = new CheckoutLoggingEvent.BookButtonClicked(true, false, checkoutSessionId, Constants.LODGING_LOB_SURVEY, null, C72883p.this._bookingFlowIdentifier, 16, null);
                this.f294123d = 1;
                if (c85666f.m269095e(level, bookButtonClicked, this) == objM68194g) {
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
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1984, 1988, 2001}, m123677m = "onBookingFailure")
    /* renamed from: tk0.p$l */
    public static final class l extends ContinuationImpl {

        /* renamed from: d */
        public Object f294125d;

        /* renamed from: e */
        public Object f294126e;

        /* renamed from: f */
        public /* synthetic */ Object f294127f;

        /* renamed from: h */
        public int f294129h;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294127f = obj;
            this.f294129h |= Integer.MIN_VALUE;
            return C72883p.this.m229481i5(null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1911, 1916, 1941, 1960}, m123677m = "onBookingSuccess")
    /* renamed from: tk0.p$m */
    public static final class m extends ContinuationImpl {

        /* renamed from: d */
        public Object f294130d;

        /* renamed from: e */
        public Object f294131e;

        /* renamed from: f */
        public Object f294132f;

        /* renamed from: g */
        public /* synthetic */ Object f294133g;

        /* renamed from: i */
        public int f294135i;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294133g = obj;
            this.f294135i |= Integer.MIN_VALUE;
            return C72883p.this.m229483j5(null, null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onEvent$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {347}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294136d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC72886s f294138f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC72886s interfaceC72886s, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f294138f = interfaceC72886s;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new n(this.f294138f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294136d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C72883p.this.eventSink;
                InterfaceC72886s interfaceC72886s = this.f294138f;
                this.f294136d = 1;
                if (interfaceC5595d0.emit(interfaceC72886s, this) == objM68194g) {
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
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onModuleLoadFailure$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1430, 1431}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$o */
    public static final class o extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294139d;

        /* renamed from: f */
        public final /* synthetic */ String f294141f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f294141f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new o(this.f294141f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
        
            if (r0.emit(r1, r18) == r7) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                r18 = this;
                r4 = r18
                java.lang.Object r7 = du3.C23268a.m68194g()
                int r0 = r4.f294139d
                r8 = 2
                r1 = 1
                if (r0 == 0) goto L20
                if (r0 == r1) goto L1c
                if (r0 != r8) goto L14
                kotlin.ResultKt.m122984b(r19)
                goto L66
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                kotlin.ResultKt.m122984b(r19)
                goto L35
            L20:
                kotlin.ResultKt.m122984b(r19)
                tk0.p r0 = tk0.C72883p.this
                com.expedia.bookings.apollographql.type.InteractionEventName r2 = com.expedia.bookings.apollographql.type.InteractionEventName.CHECKOUT_PAGE_LOAD
                r4.f294139d = r1
                r1 = r2
                r2 = 0
                r3 = 0
                r5 = 6
                r6 = 0
                java.lang.Object r0 = tk0.C72883p.m229426y5(r0, r1, r2, r3, r4, r5, r6)
                if (r0 != r7) goto L35
                goto L65
            L35:
                tk0.p r0 = tk0.C72883p.this
                aw3.d0 r0 = tk0.C72883p.m229395Q3(r0)
                tk0.u$b r1 = new tk0.u$b
                tk0.a0 r11 = new tk0.a0
                java.lang.String r2 = r4.f294141f
                r11.<init>(r2)
                tk0.p r2 = tk0.C72883p.this
                java.lang.String r3 = r4.f294141f
                java.lang.String r12 = tk0.C72883p.m229377G3(r2, r3)
                tk0.f0 r9 = new tk0.f0
                r16 = 48
                r17 = 0
                r10 = 0
                java.lang.String r13 = "ModuleLoadFailed"
                r14 = 0
                r15 = 0
                r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
                r1.<init>(r9)
                r4.f294139d = r8
                java.lang.Object r0 = r0.emit(r1, r4)
                if (r0 != r7) goto L66
            L65:
                return r7
            L66:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onModuleLoadSuccess$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1389}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$p */
    public static final class p extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294142d;

        /* renamed from: f */
        public final /* synthetic */ String f294144f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f294144f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new p(this.f294144f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294142d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                CheckoutLoggingEvent.NTTIModuleLoadedEvent nTTIModuleLoadedEvent = new CheckoutLoggingEvent.NTTIModuleLoadedEvent(true, false, checkoutSessionId, Constants.LODGING_LOB_SURVEY, CheckoutLoggingEventKt.CHECKOUT_FORM_PAGE_NAME, this.f294144f, System.currentTimeMillis() - C72883p.this.nttiStartTime);
                this.f294142d = 1;
                if (c85666f.m269095e(level, nTTIModuleLoadedEvent, this) == objM68194g) {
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
            return ((p) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onModuleUpdateFailed$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1641}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294145d;

        /* renamed from: f */
        public final /* synthetic */ String f294147f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f294147f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new q(this.f294147f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294145d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C72883p.this._uiEvent;
                InterfaceC72888u.NavigateToError navigateToError = new InterfaceC72888u.NavigateToError(new UnrecoverableErrorData(null, new ModuleUpdateFailed(this.f294147f), C72883p.this.m229498r4(this.f294147f), "ModuleUpdateFailed", null, null, 48, null));
                this.f294145d = 1;
                if (interfaceC5595d0.emit(navigateToError, this) == objM68194g) {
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
            return ((q) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1027, 1041}, m123677m = "onNavigationToConfirmationSignal")
    /* renamed from: tk0.p$r */
    public static final class r extends ContinuationImpl {

        /* renamed from: d */
        public Object f294148d;

        /* renamed from: e */
        public Object f294149e;

        /* renamed from: f */
        public /* synthetic */ Object f294150f;

        /* renamed from: h */
        public int f294152h;

        public r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294150f = obj;
            this.f294152h |= Integer.MIN_VALUE;
            return C72883p.this.m229505u5(null, this);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$1", m123675f = "CheckoutContainerViewModel.kt", m123676l = {640}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294153d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC37224f f294155f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(AbstractC37224f abstractC37224f, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f294155f = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new s(this.f294155f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294153d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                CheckoutLoggingEvent.InfiniteBookingLoaderEvent infiniteBookingLoaderEvent = new CheckoutLoggingEvent.InfiniteBookingLoaderEvent(true, false, String.valueOf(moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null), C72883p.this.lineOfBusiness.toString(), true, C72883p.this._bookingFlowIdentifier, ((C37293z0) this.f294155f).getModuleName());
                this.f294153d = 1;
                if (c85666f.m269095e(level, infiniteBookingLoaderEvent, this) == objM68194g) {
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
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$2", m123675f = "CheckoutContainerViewModel.kt", m123676l = {657}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$t */
    public static final class t extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294156d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC37224f f294158f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(AbstractC37224f abstractC37224f, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f294158f = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new t(this.f294158f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294156d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                CheckoutLoggingEvent.InfiniteBookingLoaderEvent infiniteBookingLoaderEvent = new CheckoutLoggingEvent.InfiniteBookingLoaderEvent(true, false, String.valueOf(moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null), C72883p.this.lineOfBusiness.toString(), false, C72883p.this._bookingFlowIdentifier, ((C37293z0) this.f294158f).getModuleName());
                this.f294156d = 1;
                if (c85666f.m269095e(level, infiniteBookingLoaderEvent, this) == objM68194g) {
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
            return ((t) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$3", m123675f = "CheckoutContainerViewModel.kt", m123676l = {739}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$u */
    public static final class u extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294159d;

        /* renamed from: f */
        public final /* synthetic */ String f294161f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, Continuation<? super u> continuation) {
            super(2, continuation);
            this.f294161f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new u(this.f294161f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294159d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C72883p c72883p = C72883p.this;
                String str = this.f294161f;
                this.f294159d = 1;
                if (c72883p.m229505u5(str, this) == objM68194g) {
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
            return ((u) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$4", m123675f = "CheckoutContainerViewModel.kt", m123676l = {767}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294162d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC37224f f294164f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(AbstractC37224f abstractC37224f, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f294164f = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new v(this.f294164f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294162d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                String str = checkoutSessionId;
                String string = C72883p.this.lineOfBusiness.toString();
                AbandonBookingPayload payload = ((C37208b) this.f294164f).getPayload();
                CheckoutLoggingEvent.AbandonBookingInitiatedEvent abandonBookingInitiatedEvent = new CheckoutLoggingEvent.AbandonBookingInitiatedEvent(true, false, str, string, (payload == null || payload.getShouldShowErrorBanner()) ? false : true);
                this.f294162d = 1;
                if (c85666f.m269095e(level, abandonBookingInitiatedEvent, this) == objM68194g) {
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
            return ((v) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$5", m123675f = "CheckoutContainerViewModel.kt", m123676l = {786, 789, 799, 828, 837}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$w */
    public static final class w extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f294165d;

        /* renamed from: e */
        public int f294166e;

        /* renamed from: g */
        public final /* synthetic */ AbstractC37224f f294168g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(AbstractC37224f abstractC37224f, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f294168g = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new w(this.f294168g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:70:0x01e7, code lost:
        
            if (r0.emit(r2, r22) != r9) goto L74;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00d7 A[LOOP:0: B:34:0x00d1->B:36:0x00d7, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0124  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) throws com.p063eg.checkout.domain.DataNotPresentException {
            /*
                Method dump skipped, instructions count: 499
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((w) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$6", m123675f = "CheckoutContainerViewModel.kt", m123676l = {854}, m123677m = "invokeSuspend")
    /* renamed from: tk0.p$x */
    public static final class x extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294169d;

        /* renamed from: f */
        public final /* synthetic */ AbstractC37224f f294171f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(AbstractC37224f abstractC37224f, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f294171f = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new x(this.f294171f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f294169d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C85666f c85666f = C72883p.this.logger;
                Log.Level level = Log.Level.INFO;
                CheckoutSessionIdentifier moduleIdentifiers = ((CheckoutScreenState) C72883p.this._uiState.getValue()).getModuleIdentifiers();
                String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
                if (checkoutSessionId == null) {
                    checkoutSessionId = "";
                }
                String str = checkoutSessionId;
                String string = C72883p.this.lineOfBusiness.toString();
                UpdateAndBookMutationPayload payload = ((C37280v) this.f294171f).getPayload();
                CheckoutLoggingEvent.UpdateAndBookMutationInitiatedEvent updateAndBookMutationInitiatedEvent = new CheckoutLoggingEvent.UpdateAndBookMutationInitiatedEvent(true, false, str, string, payload != null ? payload.getConfirmationStatus() : null);
                this.f294169d = 1;
                if (c85666f.m269095e(level, updateAndBookMutationInitiatedEvent, this) == objM68194g) {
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
            return ((x) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel$onSignalReceived$7", m123675f = "CheckoutContainerViewModel.kt", m123676l = {872, C20075b.f68250r, 897, 905}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: tk0.p$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f294172d;

        /* renamed from: f */
        public final /* synthetic */ UpdateAndBookMutationPayload f294174f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC37224f f294175g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(UpdateAndBookMutationPayload updateAndBookMutationPayload, AbstractC37224f abstractC37224f, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f294174f = updateAndBookMutationPayload;
            this.f294175g = abstractC37224f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72883p.this.new y(this.f294174f, this.f294175g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
        
            if (r13.m229483j5(r1, "UPDATE_AND_BOOK", r12) == r0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
        
            if (r3.m229509w5(r5, r12) == r0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x011b, code lost:
        
            if (r13.emit(r1, r12) == r0) goto L52;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws com.p063eg.checkout.domain.DataNotPresentException {
            /*
                Method dump skipped, instructions count: 295
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CheckoutContainerViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.checkoutScreen.viewModel.CheckoutContainerViewModel", m123675f = "CheckoutContainerViewModel.kt", m123676l = {1069, 1073, 1086}, m123677m = "onUpdateAndBookFailure")
    /* renamed from: tk0.p$z */
    public static final class z extends ContinuationImpl {

        /* renamed from: d */
        public Object f294176d;

        /* renamed from: e */
        public Object f294177e;

        /* renamed from: f */
        public /* synthetic */ Object f294178f;

        /* renamed from: h */
        public int f294180h;

        public z(Continuation<? super z> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f294178f = obj;
            this.f294180h |= Integer.MIN_VALUE;
            return C72883p.this.m229509w5(null, this);
        }
    }

    public C72883p(@NotNull C55358e getSessionInfoUseCase, @NotNull C55355b bookProductUseCase, @NotNull C55354a abandonBookingUseCase, @NotNull C55362i updateAndBookUseCase, @NotNull C55364k validationOKCCSessionUseCase, @NotNull C55361h publishInteractionUseCase, @NotNull C85666f logger, @NotNull AppAnalytics tracker, @NotNull C72889v checkoutTnlEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull InterfaceC83041d templateDataProvider, @NotNull BexApiContextInputProvider contextProvider, @NotNull OkHttpClient okHttpClient, @NotNull EndpointProviderInterface endpointProviderInterface, @NotNull C55357d bookButtonUseCase, @NotNull C62527h networkStatusProvider, @NotNull InterfaceC77835d signalProvider, @NotNull BuildConfigProvider buildConfigProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull EGCookieHandler egCookieHandler, @NotNull IBaseUserStateManager userStateManager) {
        Map<String, Boolean> mapM123595o;
        Intrinsics.checkNotNullParameter(getSessionInfoUseCase, "getSessionInfoUseCase");
        Intrinsics.checkNotNullParameter(bookProductUseCase, "bookProductUseCase");
        Intrinsics.checkNotNullParameter(abandonBookingUseCase, "abandonBookingUseCase");
        Intrinsics.checkNotNullParameter(updateAndBookUseCase, "updateAndBookUseCase");
        Intrinsics.checkNotNullParameter(validationOKCCSessionUseCase, "validationOKCCSessionUseCase");
        Intrinsics.checkNotNullParameter(publishInteractionUseCase, "publishInteractionUseCase");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(checkoutTnlEvaluator, "checkoutTnlEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        Intrinsics.checkNotNullParameter(bookButtonUseCase, "bookButtonUseCase");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.getSessionInfoUseCase = getSessionInfoUseCase;
        this.bookProductUseCase = bookProductUseCase;
        this.abandonBookingUseCase = abandonBookingUseCase;
        this.updateAndBookUseCase = updateAndBookUseCase;
        this.validationOKCCSessionUseCase = validationOKCCSessionUseCase;
        this.publishInteractionUseCase = publishInteractionUseCase;
        this.logger = logger;
        this.tracker = tracker;
        this.checkoutTnlEvaluator = checkoutTnlEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.templateDataProvider = templateDataProvider;
        this.contextProvider = contextProvider;
        this.okHttpClient = okHttpClient;
        this.endpointProviderInterface = endpointProviderInterface;
        this.bookButtonUseCase = bookButtonUseCase;
        this.networkStatusProvider = networkStatusProvider;
        this.signalProvider = signalProvider;
        this.buildConfigProvider = buildConfigProvider;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.egCookieHandler = egCookieHandler;
        this.lineOfBusiness = xx1.f206412p;
        this.validationState = CheckoutValidationState.INSTANCE.m215881a();
        this._bookingFlowIdentifier = "Uninitialized";
        this._bookMutationIdentifier = "Uninitialized";
        Boolean bool = Boolean.FALSE;
        this.isBookingInProgress = C53513x2.m167685f(bool, null, 2, null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._isHapticsActive = interfaceC5597e0M25784a;
        this.isHapticsActive = C5608k.m25678b(interfaceC5597e0M25784a);
        this.domainUrl = endpointProviderInterface.getE3EndpointUrl();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        this._isUserLoggedIn = interfaceC5597e0M25784a2;
        this.isUserLoggedIn = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.shouldShowCollapsibleSmartFormAndPaymentModule = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229388M5(this.f293956d));
            }
        });
        this.shouldShowProductCollapsibleModule = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229392O5(this.f293971d));
            }
        });
        this.isAffirmFOPEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229382J4(this.f293975d));
            }
        });
        this.isPaypalTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229401T4(this.f293977d));
            }
        });
        this.sequentialGetSessionQueryTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229378G5(this.f293982d));
            }
        });
        this.isQueryBoundBookButtonEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229406W4(this.f293983d));
            }
        });
        this.isBookingFlowIdentifierTnLEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229390N4(this.f293984d));
            }
        });
        this.isNewInModuleErrorEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229397R4(this.f293985d));
            }
        });
        this.shouldRetryBookMutation = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229384K5(this.f293986d));
            }
        });
        this.isBigBatchTestEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229386L4(this.f293958d));
            }
        });
        this.shouldUseTemplateApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tk0.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C72883p.m229394P5(this.f293969d));
            }
        });
        InterfaceC5597e0<CheckoutDetailsBookButtonQuery.CheckoutBookButton> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._checkoutBookButtonData = interfaceC5597e0M25784a3;
        this.checkoutBookButtonData = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._checkoutBookingDialogData = interfaceC5597e0M25784a4;
        this.checkoutBookingDialogData = C5608k.m25678b(interfaceC5597e0M25784a4);
        this.eventSink = C5609k0.m25715b(0, 0, null, 7, null);
        this._uiState = C5629u0.m25784a(CheckoutScreenState.INSTANCE.m229539a());
        this._uiEvent = C5609k0.m25715b(0, 20, null, 5, null);
        this.templateInput = new TemplateRequestInput("checkout/checkout-app-default", null, Integer.valueOf(C8904R.raw.template_response_prod), 2, null);
        this.nttiStartTime = System.currentTimeMillis();
        if (m229506v4()) {
            mapM123595o = C41077t.m123595o(m229508w4() ? TuplesKt.m122991a("product_summary_collapsible", bool) : TuplesKt.m122991a("product_summary", bool), TuplesKt.m122991a("price_details", bool), TuplesKt.m122991a("smartform_collapsible", bool));
        } else {
            mapM123595o = C41077t.m123595o(m229508w4() ? TuplesKt.m122991a("product_summary_collapsible", bool) : TuplesKt.m122991a("product_summary", bool), TuplesKt.m122991a("price_details", bool), TuplesKt.m122991a("smartform", bool));
        }
        this.nttiModuleLoadState = mapM123595o;
        this.timeToConversion = new C85669i();
        this.timeToBook = new C85669i();
        C85669i c85669i = new C85669i();
        this.checkoutPageLoadTime = c85669i;
        this.modulesState = new LinkedHashMap();
        InterfaceC5597e0<TemplateState> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this._templateState = interfaceC5597e0M25784a5;
        this.templateState = C5608k.m25678b(interfaceC5597e0M25784a5);
        c85669i.m269103a();
        m229474f4();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F4 */
    public static /* synthetic */ Object m229376F4(C72883p c72883p, List list, String str, String str2, String str3, List list2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            str3 = null;
        }
        if ((i14 & 16) != 0) {
            list2 = null;
        }
        return c72883p.m229436E4(list, str, str2, str3, list2, continuation);
    }

    /* renamed from: G5 */
    public static final boolean m229378G5(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.CHECKOUT_SEQUENTIAL_GET_SESSION_QUERY);
    }

    /* renamed from: J4 */
    public static final boolean m229382J4(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.NATIVE_HYBRID_CHECKOUT_AFFIRM_FOP);
    }

    /* renamed from: K5 */
    public static final boolean m229384K5(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.CHECKOUT_RETRY_BOOK_MUTATION);
    }

    /* renamed from: L4 */
    public static final boolean m229386L4(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.CHECKOUT_BIG_BATCH_TEST);
    }

    /* renamed from: M5 */
    public static final boolean m229388M5(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_COLLAPSIBLE_SF_CPM);
    }

    /* renamed from: N4 */
    public static final boolean m229390N4(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.CHECKOUT_ENABLE_BOOKING_FLOW_IDENTIFIER);
    }

    /* renamed from: O5 */
    public static final boolean m229392O5(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.NATIVE_HYBRID_CHECKOUT_ENABLE_PRODUCT_COLLAPSIBLE);
    }

    /* renamed from: P5 */
    public static final boolean m229394P5(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.CHECKOUT_TEMPLATE_API_EXPERIENCE);
    }

    /* renamed from: R4 */
    public static final boolean m229397R4(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.NEW_MESSAGE_MODULE_IN_MODULE_BANNER);
    }

    /* renamed from: S5 */
    public static final Unit m229399S5(C72883p c72883p) {
        if (c72883p.m229447M4() && Intrinsics.m123810e(c72883p._bookMutationIdentifier, c72883p._bookingFlowIdentifier)) {
            c72883p.m229472d5(true);
        } else {
            if (c72883p.m229447M4()) {
                c72883p._bookMutationIdentifier = c72883p._bookingFlowIdentifier;
            }
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = c72883p._uiState;
            interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, true, false, false, null, false, 61, null));
            m229414e5(c72883p, false, 1, null);
            InterfaceC72669x.a aVar = InterfaceC72669x.a.f293467g;
            CheckoutSessionIdentifier moduleIdentifiers = c72883p._uiState.getValue().getModuleIdentifiers();
            String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
            if (checkoutSessionId == null) {
                checkoutSessionId = "";
            }
            c72883p.m229488m4("Book_Mutation_Initiated", C41076s.m123584f(TuplesKt.m122991a(aVar, C41076s.m123584f(TuplesKt.m122991a("checkoutSessionId", checkoutSessionId)))));
            C84086k.m264625d(C4089e1.m18680a(c72883p), null, null, c72883p.new d0(null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: T4 */
    public static final boolean m229401T4(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.NATIVE_HYBRID_CHECKOUT_PAYPAL_FOP);
    }

    /* renamed from: U5 */
    public static /* synthetic */ Object m229403U5(C72883p c72883p, String str, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return c72883p.m229455T5(str, z14, continuation);
    }

    /* renamed from: W4 */
    public static final boolean m229406W4(C72883p c72883p) {
        return c72883p.checkoutTnlEvaluator.m229547e(TnLMVTValue.CHECKOUT_BOOK_BUTTON);
    }

    /* renamed from: X5 */
    public static /* synthetic */ void m229408X5(C72883p c72883p, String str, AbstractC72861b0 abstractC72861b0, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        c72883p.m229459W5(str, abstractC72861b0, str2);
    }

    /* renamed from: a6 */
    public static final Unit m229412a6(C72883p c72883p) {
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = c72883p._uiState;
        interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, true, false, false, null, false, 61, null));
        c72883p.timeToBook.m269103a();
        C84086k.m264625d(C4089e1.m18680a(c72883p), null, null, c72883p.new h0(null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m229414e5(C72883p c72883p, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c72883p.m229472d5(z14);
    }

    /* renamed from: y5 */
    public static /* synthetic */ Object m229426y5(C72883p c72883p, InteractionEventName interactionEventName, String str, String str2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        return c72883p.m229511x5(interactionEventName, str, str2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: A4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229428A4(tk0.BookMutationFailureData r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof tk0.C72883p.f
            if (r0 == 0) goto L14
            r0 = r10
            tk0.p$f r0 = (tk0.C72883p.f) r0
            int r1 = r0.f294091h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f294091h = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            tk0.p$f r0 = new tk0.p$f
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r7.f294089f
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r7.f294091h
            r2 = 1
            if (r1 == 0) goto L3c
            if (r1 != r2) goto L34
            java.lang.Object r8 = r7.f294088e
            r9 = r8
            tk0.b r9 = (tk0.BookMutationFailureData) r9
            java.lang.Object r8 = r7.f294087d
            tk0.p r8 = (tk0.C72883p) r8
            kotlin.ResultKt.m122984b(r10)
            goto L8a
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            kotlin.ResultKt.m122984b(r10)
            r10 = r2
            java.util.List r2 = r9.m229351c()
            java.lang.String r3 = r9.getErrorToken()
            java.util.List r1 = r9.m229350b()
            if (r1 == 0) goto L75
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.C41064g.m123540y(r1, r5)
            r4.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L5f:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L73
            java.lang.Object r5 = r1.next()
            com.expedia.bookings.apollographql.Checkout.CheckoutBookMutation$ServerSignal r5 = (com.expedia.bookings.apollographql.Checkout.CheckoutBookMutation.ServerSignal) r5
            com.expedia.bookings.apollographql.Checkout.fragment.UISignalSharedType r5 = r5.getUISignalSharedType()
            r4.add(r5)
            goto L5f
        L73:
            r6 = r4
            goto L77
        L75:
            r4 = 0
            goto L73
        L77:
            r7.f294087d = r8
            r7.f294088e = r9
            r7.f294091h = r10
            java.lang.String r4 = "bookButton"
            java.lang.String r5 = "BookingFailure"
            r1 = r8
            java.lang.Object r8 = r1.m229436E4(r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L89
            return r0
        L89:
            r8 = r1
        L8a:
            java.util.List r10 = r9.m229351c()
            java.lang.String r9 = r9.getErrorToken()
            r8.m229432C4(r10, r9)
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229428A4(tk0.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: A5 */
    public final void m229429A5(List<UISignalSharedType> serverSideV2Signals) {
        String reasonUrn;
        UISignalPayloadSharedType.SignalDetail signalDetail;
        UISignalSummary uISignalSummary;
        UISignalPayloadSharedType.SignalDetail signalDetail2;
        UISignalSummary uISignalSummary2;
        UISignalPayloadSharedType.SignalDetail signalDetail3;
        UISignalSummary uISignalSummary3;
        if (serverSideV2Signals != null) {
            for (UISignalSharedType uISignalSharedType : serverSideV2Signals) {
                InterfaceC5595d0<InterfaceC72888u> interfaceC5595d0 = this._uiEvent;
                String signalUrn = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalUrn();
                String publisherModule = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getPublisherModule();
                String signalUrn2 = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalUrn();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                List<UISignalPayloadSharedType.SignalDetail> signalDetails = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalDetails();
                String summary = null;
                AbstractC46506w0.Present presentM146518b = companion.m146518b((signalDetails == null || (signalDetail3 = (UISignalPayloadSharedType.SignalDetail) CollectionsKt.firstOrNull(signalDetails)) == null || (uISignalSummary3 = signalDetail3.getUISignalSummary()) == null) ? null : uISignalSummary3.getDescription());
                List<UISignalPayloadSharedType.SignalDetail> signalDetails2 = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalDetails();
                if (signalDetails2 != null && (signalDetail2 = (UISignalPayloadSharedType.SignalDetail) CollectionsKt.firstOrNull(signalDetails2)) != null && (uISignalSummary2 = signalDetail2.getUISignalSummary()) != null) {
                    summary = uISignalSummary2.getSummary();
                }
                AbstractC46506w0.Present presentM146518b2 = companion.m146518b(summary);
                List<UISignalPayloadSharedType.SignalDetail> signalDetails3 = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalDetails();
                if (signalDetails3 == null || (signalDetail = (UISignalPayloadSharedType.SignalDetail) CollectionsKt.firstOrNull(signalDetails3)) == null || (uISignalSummary = signalDetail.getUISignalSummary()) == null || (reasonUrn = uISignalSummary.getReasonUrn()) == null) {
                    reasonUrn = "";
                }
                interfaceC5595d0.mo25601h(new InterfaceC72888u.PublishSignal(new C37282v1(signalUrn, new UISignalPayloadSharedInput(publisherModule, companion.m146518b(C41062e.m123518e(new UISignalSummaryInput(presentM146518b, reasonUrn, companion.m146517a(), presentM146518b2))), signalUrn2))));
            }
        }
    }

    /* renamed from: B4 */
    public final void m229430B4(C37276t1 signal) {
        Object additionalData = signal.getPayload().getAdditionalData();
        Map map = additionalData instanceof Map ? (Map) additionalData : null;
        String moduleName = signal.getModuleName();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = moduleName.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        ve2 ve2VarM161138a = ve2.INSTANCE.m161138a(upperCase);
        Object obj = map != null ? map.get("optionalModuleMessage") : null;
        String str = obj instanceof String ? (String) obj : null;
        ue2 ue2VarM159122a = str != null ? ue2.INSTANCE.m159122a(str) : null;
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
        interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, new AbstractC72892y.BackEndError(null, EnumC37216d.f143036v, ue2VarM159122a != null ? new NotificationInModuleMessageInput(AbstractC46506w0.INSTANCE.m146518b(ve2VarM161138a), ue2VarM159122a) : null, null, 8, null), false, 47, null));
    }

    /* renamed from: B5 */
    public final void m229431B5() {
        this.validationState = CheckoutValidationState.INSTANCE.m215881a();
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
        interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, new AbstractC72892y.ValidationError(this.validationState), false, 47, null));
    }

    /* renamed from: C4 */
    public final void m229432C4(List<CheckoutUISignal> signals, String errorToken) {
        ArrayList arrayList;
        CheckoutUISignal checkoutUISignal;
        List<CheckoutUISignal.Payload> payload;
        CheckoutUISignal.Payload payload2;
        SignalDetail signalDetail;
        CheckoutUISignal checkoutUISignal2;
        List<CheckoutUISignal.Payload> payload3;
        CheckoutUISignal.Payload payload4;
        SignalDetail signalDetail2;
        CheckoutUISignal checkoutUISignal3;
        UISignal signal;
        String strName;
        String reasonUrn = null;
        if (signals != null) {
            List<CheckoutUISignal> list = signals;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CheckoutUISignal) it.next()).getSignal());
            }
        } else {
            arrayList = null;
        }
        boolean z14 = !m229448N5(signals);
        boolean z15 = false;
        if (arrayList != null && !arrayList.contains(UISignal.BOOKING_SUSPENDED)) {
            z15 = true;
        }
        if (!z14 || !z15) {
            if (arrayList == null || !arrayList.contains(UISignal.BOOKING_SUSPENDED)) {
                InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
                interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, AbstractC72892y.c.f294214a, false, 37, null));
                return;
            } else {
                InterfaceC5597e0<CheckoutScreenState> interfaceC5597e02 = this._uiState;
                interfaceC5597e02.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e02.getValue(), null, false, false, false, AbstractC72892y.c.f294214a, false, 47, null));
                return;
            }
        }
        if (errorToken == null) {
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e03 = this._uiState;
            interfaceC5597e03.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e03.getValue(), null, false, false, false, new AbstractC72892y.GenericError(null, (signals == null || (checkoutUISignal = (CheckoutUISignal) CollectionsKt.firstOrNull(signals)) == null || (payload = checkoutUISignal.getPayload()) == null || (payload2 = (CheckoutUISignal.Payload) CollectionsKt.firstOrNull(payload)) == null || (signalDetail = payload2.getSignalDetail()) == null) ? null : signalDetail.getReasonUrn()), false, 37, null));
            return;
        }
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e04 = this._uiState;
        CheckoutScreenState value = interfaceC5597e04.getValue();
        EnumC37216d enumC37216dM229521d = (signals == null || (checkoutUISignal3 = (CheckoutUISignal) CollectionsKt.firstOrNull(signals)) == null || (signal = checkoutUISignal3.getSignal()) == null || (strName = signal.name()) == null) ? null : C72884q.m229521d(strName);
        if (signals != null && (checkoutUISignal2 = (CheckoutUISignal) CollectionsKt.firstOrNull(signals)) != null && (payload3 = checkoutUISignal2.getPayload()) != null && (payload4 = (CheckoutUISignal.Payload) CollectionsKt.firstOrNull(payload3)) != null && (signalDetail2 = payload4.getSignalDetail()) != null) {
            reasonUrn = signalDetail2.getReasonUrn();
        }
        interfaceC5597e04.mo25601h(CheckoutScreenState.m229531c(value, null, false, false, false, new AbstractC72892y.BackEndError(errorToken, enumC37216dM229521d, null, reasonUrn, 4, null), false, 37, null));
    }

    /* renamed from: C5 */
    public final void m229433C5() {
        this.bookMutationRetryCount = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02d1, code lost:
    
        if (m229403U5(r4, r5, false, r7, 2, null) != r3) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02fb, code lost:
    
        if (r0.m229490n4(r1, r7) != r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x033f, code lost:
    
        if (r1.m269095e(r2, r13, r7) == r3) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0198, code lost:
    
        if (r2.m269095e(r4, r13, r7) == r3) goto L120;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054 A[PHI: r0
  0x0054: PHI (r0v34 tk0.p) = (r0v31 tk0.p), (r0v43 tk0.p) binds: [B:93:0x02ac, B:15:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0296  */
    /* renamed from: D4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229434D4(tk0.InterfaceC72886s r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229434D4(tk0.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: D5 */
    public final void m229435D5() {
        this.getSessionRetryCount = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
    
        if (r2.emit(r5, r3) == r4) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: E4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229436E4(java.util.List<com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal> r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.util.List<com.expedia.bookings.apollographql.Checkout.fragment.UISignalSharedType> r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229436E4(java.util.List, java.lang.String, java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: E5 */
    public final void m229437E5() {
        m229441H5(false);
        this._isHapticsActive.setValue(Boolean.TRUE);
    }

    /* renamed from: F5 */
    public final void m229438F5() {
        for (Map.Entry<String, Pair<AbstractC72861b0, String>> entry : this.modulesState.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().m122970e().getModuleHasValidationStep()) {
                this.modulesState.put(key, new Pair<>(new AbstractC72861b0.LoadSuccess(true), null));
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new b0(null), 3, null);
            }
        }
    }

    /* renamed from: G4 */
    public final boolean m229439G4(C37293z0 signal) {
        Pair<AbstractC72861b0, String> pair = this.modulesState.get(signal.getModuleName());
        if ((pair != null ? pair.m122970e() : null) instanceof AbstractC72861b0.ValidationSuccess) {
            return true;
        }
        Pair<AbstractC72861b0, String> pair2 = this.modulesState.get(signal.getModuleName());
        return (pair2 != null ? pair2.m122970e() : null) instanceof AbstractC72861b0.ValidationFailure;
    }

    /* renamed from: H4 */
    public final void m229440H4() {
        this.getSessionRetryCount++;
    }

    /* renamed from: H5 */
    public final void m229441H5(boolean z14) {
        this.isBookingInProgress.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: I4 */
    public final boolean m229442I4() {
        return ((Boolean) this.isAffirmFOPEnabled.getValue()).booleanValue();
    }

    /* renamed from: I5 */
    public final void m229443I5() {
        m229441H5(true);
        this._isHapticsActive.setValue(Boolean.FALSE);
    }

    /* renamed from: J5 */
    public final void m229444J5(@NotNull CheckoutSessionIdentifier checkoutSessionIdentifier) {
        Intrinsics.checkNotNullParameter(checkoutSessionIdentifier, "<set-?>");
        this.moduleIdentifiers = checkoutSessionIdentifier;
    }

    /* renamed from: K4 */
    public final boolean m229445K4() {
        return ((Boolean) this.isBigBatchTestEnabled.getValue()).booleanValue();
    }

    /* renamed from: L5 */
    public final boolean m229446L5(Throwable throwable) {
        return ((throwable instanceof DataNotPresentException) || !isOnline().getValue().booleanValue() || (throwable instanceof EmptySessionTokenPresentException)) && this.getSessionRetryCount < 2;
    }

    /* renamed from: M4 */
    public final boolean m229447M4() {
        return ((Boolean) this.isBookingFlowIdentifierTnLEnabled.getValue()).booleanValue();
    }

    /* renamed from: N5 */
    public final boolean m229448N5(List<CheckoutUISignal> signals) {
        if (signals == null) {
            return false;
        }
        List<CheckoutUISignal> list = signals;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (C72884q.m229521d(((CheckoutUISignal) it.next()).getSignal().name()) == EnumC37216d.f143027m) {
                return m229451Q4() && !m229506v4();
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O4 */
    public final boolean m229449O4() {
        return ((Boolean) this.isBookingInProgress.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: P4 */
    public final InterfaceC5625s0<Boolean> m229450P4() {
        return this.isHapticsActive;
    }

    /* renamed from: Q4 */
    public final boolean m229451Q4() {
        return ((Boolean) this.isNewInModuleErrorEnabled.getValue()).booleanValue();
    }

    /* renamed from: Q5 */
    public final void m229452Q5() {
        Iterator<T> it = C65649d.m205272a(this.checkoutTnlEvaluator.getTnlEvaluator()).iterator();
        while (it.hasNext()) {
            this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(ScreenId.CHECKOUT_NATIVE.getId(), (String) it.next(), 0, null, 12, null));
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.CHECKOUT_NATIVE.getId(), null, 2, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c0(null), 3, null);
    }

    /* renamed from: R5 */
    public final void m229453R5() {
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        C9039d.m35723c("BookMutation", "BookButton", checkoutSessionId, this.signalProvider, this.networkStatusProvider, this.logger, new Function0() { // from class: tk0.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C72883p.m229399S5(this.f293960d);
            }
        });
    }

    /* renamed from: S4 */
    public final boolean m229454S4() {
        return ((Boolean) this.isPaypalTnlEnabled.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x01ea, code lost:
    
        if (r2.m229455T5(r1, r0, r11) != r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x025c, code lost:
    
        if (r0.emit(r1, r11) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0293, code lost:
    
        if (r0.emit(r1, r11) == r4) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: T5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229455T5(java.lang.String r31, boolean r32, kotlin.coroutines.Continuation<? super kotlin.Unit> r33) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229455T5(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: U4 */
    public final boolean m229456U4() {
        return this.endpointProviderInterface.getEndPoint() == EndPoint.PRODUCTION;
    }

    /* renamed from: V4 */
    public final boolean m229457V4() {
        return ((Boolean) this.isQueryBoundBookButtonEnabled.getValue()).booleanValue();
    }

    /* renamed from: V5 */
    public final void m229458V5(String url) {
        this.checkoutUrl = url;
    }

    /* renamed from: W5 */
    public final void m229459W5(String moduleName, AbstractC72861b0 state, String bookingFlowIdentifier) {
        this.modulesState.put(moduleName, new Pair<>(state, bookingFlowIdentifier));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new g0(null), 3, null);
        if (state instanceof AbstractC72861b0.b) {
            m229471d4();
            return;
        }
        if (state instanceof AbstractC72861b0.LoadSuccess) {
            m229489m5(moduleName);
            return;
        }
        if (state instanceof AbstractC72861b0.LoadFailure) {
            m229487l5(moduleName, ((AbstractC72861b0.LoadFailure) state).getType());
            return;
        }
        if (state instanceof AbstractC72861b0.ValidationInitiated) {
            m229499r5();
            return;
        }
        if (state instanceof AbstractC72861b0.ValidationSuccess) {
            m229503t5();
            return;
        }
        if (state instanceof AbstractC72861b0.ValidationFailure) {
            m229497q5(moduleName, (AbstractC72861b0.ValidationFailure) state);
            return;
        }
        if (state instanceof AbstractC72861b0.ModuleValidationStateUpdate) {
            m229501s5(moduleName, (AbstractC72861b0.ModuleValidationStateUpdate) state);
        } else if (state instanceof AbstractC72861b0.UpdateSuccess) {
            m229495p5(moduleName);
        } else {
            if (!(state instanceof AbstractC72861b0.UpdateFailed)) {
                throw new NoWhenBranchMatchedException();
            }
            m229491n5(moduleName);
        }
    }

    /* renamed from: X4 */
    public final boolean m229460X4() {
        Map<String, Pair<AbstractC72861b0, String>> map = this.modulesState;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Pair<AbstractC72861b0, String>> entry : map.entrySet()) {
            Pair<AbstractC72861b0, String> value = entry.getValue();
            if (value.m122970e().getModuleHasValidationStep() && !(value.m122970e() instanceof AbstractC72861b0.UpdateSuccess)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.isEmpty();
    }

    /* renamed from: Y4 */
    public final boolean m229461Y4() {
        Map<String, Pair<AbstractC72861b0, String>> map = this.modulesState;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Pair<AbstractC72861b0, String>> entry : map.entrySet()) {
            Pair<AbstractC72861b0, String> value = entry.getValue();
            if (value.m122970e().getModuleHasValidationStep() && !(value.m122970e() instanceof AbstractC72861b0.ValidationSuccess)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.isEmpty();
    }

    /* renamed from: Y5 */
    public final void m229462Y5(String moduleName, boolean isModuleLoadSuccess) {
        this.nttiModuleLoadState.put(moduleName, Boolean.valueOf(isModuleLoadSuccess));
        if (this.isNTTIReported || this.nttiModuleLoadState.containsValue(Boolean.FALSE)) {
            return;
        }
        m229452Q5();
        this.isNTTIReported = true;
    }

    /* renamed from: Z4 */
    public final boolean m229463Z4(UISignal uiSignal) {
        return uiSignal != UISignal.UNRECOVERABLE_FAILURE;
    }

    /* renamed from: Z5 */
    public final void m229464Z5() {
        if (m229461Y4()) {
            CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
            String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
            if (checkoutSessionId == null) {
                checkoutSessionId = "";
            }
            C9039d.m35723c("PreBookMutations", "BookButton", checkoutSessionId, this.signalProvider, this.networkStatusProvider, this.logger, new Function0() { // from class: tk0.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C72883p.m229412a6(this.f293962d);
                }
            });
        }
    }

    @NotNull
    /* renamed from: a5 */
    public final InterfaceC5625s0<Boolean> m229465a5() {
        return this.isUserLoggedIn;
    }

    /* renamed from: b5 */
    public final boolean m229466b5() {
        Map<String, Pair<AbstractC72861b0, String>> map = this.modulesState;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Pair<AbstractC72861b0, String>> entry : map.entrySet()) {
            Pair<AbstractC72861b0, String> value = entry.getValue();
            if (value.m122970e().getModuleHasValidationStep() && ((value.m122970e() instanceof AbstractC72861b0.LoadSuccess) || (value.m122970e() instanceof AbstractC72861b0.ValidationInitiated))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0122, code lost:
    
        if (r4.m229475f5(r0, r2) != r3) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0153, code lost:
    
        if (r4.m229477g5(r1, r2) != r3) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: b6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229467b6(@org.jetbrains.annotations.NotNull java.lang.String r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r22) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229467b6(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: c4 */
    public final String m229468c4() {
        return this.buildConfigProvider.getFlavor();
    }

    /* renamed from: c5 */
    public final void m229469c5(int bookMutationRetryCount) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new i(bookMutationRetryCount, null), 3, null);
    }

    /* renamed from: c6 */
    public final void m229470c6() {
        if (this.isCheckoutPresented) {
            return;
        }
        Map<String, Pair<AbstractC72861b0, String>> map = this.modulesState;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, Pair<AbstractC72861b0, String>>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Pair<AbstractC72861b0, String>> next = it.next();
            if (!Intrinsics.m123810e(next.getValue().m122970e(), AbstractC72861b0.b.f293943b)) {
                AbstractC72861b0 abstractC72861b0M122970e = next.getValue().m122970e();
                AbstractC72861b0.LoadFailure loadFailure = abstractC72861b0M122970e instanceof AbstractC72861b0.LoadFailure ? (AbstractC72861b0.LoadFailure) abstractC72861b0M122970e : null;
                if ((loadFailure != null ? loadFailure.getType() : null) != EnumC37233h0.f143099e) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
        }
        if (linkedHashMap.size() == this.modulesState.size()) {
            AppAnalytics appAnalytics = this.tracker;
            CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
            String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
            if (checkoutSessionId == null) {
                checkoutSessionId = "";
            }
            AppAnalytics.trackCheckoutClickstream$default(appAnalytics, checkoutSessionId, CheckoutTrackingEvent.BOOKING_FORM_PRESENTED, this.lineOfBusiness, null, 8, null);
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new j0(null), 3, null);
            this._uiEvent.mo25601h(new InterfaceC72888u.PublishSignal(new C37268r("checkout", null, 2, null)));
            this.isCheckoutPresented = true;
            this.timeToConversion.m269103a();
            this.checkoutTnlEvaluator.m229548f(TnLMVTValue.HYBRID_CHECKOUT_AA_TEST_BEX);
        }
    }

    /* renamed from: d4 */
    public final void m229471d4() {
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
        interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, null, false, 31, null));
    }

    /* renamed from: d5 */
    public final void m229472d5(boolean isDuplicateBookingForSameFlow) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new j(isDuplicateBookingForSameFlow, null), 3, null);
    }

    /* renamed from: e4 */
    public final void m229473e4() {
        Map<String, Pair<AbstractC72861b0, String>> map = this.modulesState;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Pair<AbstractC72861b0, String>> entry : map.entrySet()) {
            if (!Intrinsics.m123810e(entry.getValue().m122970e(), AbstractC72861b0.b.f293943b)) {
                AbstractC72861b0 abstractC72861b0M122970e = entry.getValue().m122970e();
                AbstractC72861b0.LoadFailure loadFailure = abstractC72861b0M122970e instanceof AbstractC72861b0.LoadFailure ? (AbstractC72861b0.LoadFailure) abstractC72861b0M122970e : null;
                if ((loadFailure != null ? loadFailure.getType() : null) != EnumC37233h0.f143099e) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        if (linkedHashMap.size() == this.modulesState.size()) {
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
            interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, null, true, 31, null));
        }
    }

    /* renamed from: f4 */
    public final void m229474f4() {
        this.checkoutTnlEvaluator.m229543a();
    }

    /* renamed from: f5 */
    public final Object m229475f5(String str, Continuation<? super Unit> continuation) {
        C85666f c85666f = this.logger;
        Log.Level level = Log.Level.ERROR;
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        Object objM269095e = c85666f.m269095e(level, new CheckoutLoggingEvent.ValidateCheckoutSessionMutationEvent(true, false, checkoutSessionId, false, str), continuation);
        return objM269095e == C23268a.m68194g() ? objM269095e : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        if (r9.m229476g4(r0) == r1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
    
        if (r9.m229481i5(r2, r0) == r1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e5, code lost:
    
        if (r9.m229483j5(r2, "BOOK_PRODUCT", r0) == r1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0184, code lost:
    
        if (r9.m229481i5(r10, r0) == r1) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229476g4(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229476g4(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g5 */
    public final Object m229477g5(String str, Continuation<? super Unit> continuation) {
        C85666f c85666f = this.logger;
        Log.Level level = Log.Level.INFO;
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        Object objM269095e = c85666f.m269095e(level, new CheckoutLoggingEvent.ValidateCheckoutSessionMutationEvent(true, false, checkoutSessionId, true, str), continuation);
        return objM269095e == C23268a.m68194g() ? objM269095e : Unit.f159932a;
    }

    @NotNull
    public final InterfaceC5625s0<CheckoutScreenState> getUiState() {
        return C5608k.m25678b(this._uiState);
    }

    /* renamed from: h4 */
    public final String m229478h4(EGResult<String> result) {
        if (result instanceof EGResult.Success) {
            return (String) ((EGResult.Success) result).getData();
        }
        if (result instanceof EGResult.Error) {
            return ((EGResult.Error) result).getThrowable().getMessage();
        }
        return null;
    }

    /* renamed from: h5 */
    public final void m229479h5() {
        if (m229449O4()) {
            return;
        }
        m229443I5();
        this.checkoutTnlEvaluator.m229548f(TnLMVTValue.HYBRID_CHECKOUT_AA_TEST_POST_BOOK_BUTTON_CLICK);
        InterfaceC72669x.a aVar = InterfaceC72669x.a.f293467g;
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        m229488m4("Book_Button_Click", C41076s.m123584f(TuplesKt.m122991a(aVar, C41076s.m123584f(TuplesKt.m122991a("checkoutSessionId", checkoutSessionId)))));
        this.validationState = CheckoutValidationState.INSTANCE.m215881a();
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
        interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, true, false, false, new AbstractC72892y.ValidationError(null, 1, null), false, 45, null));
        m229438F5();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new k(null), 3, null);
        AppAnalytics appAnalytics = this.tracker;
        CheckoutSessionIdentifier moduleIdentifiers2 = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId2 = moduleIdentifiers2 != null ? moduleIdentifiers2.getCheckoutSessionId() : null;
        AppAnalytics.trackCheckoutClickstream$default(appAnalytics, checkoutSessionId2 == null ? "" : checkoutSessionId2, CheckoutTrackingEvent.PURCHASE_SUBMITTED, this.lineOfBusiness, null, 8, null);
    }

    /* renamed from: i4 */
    public final String m229480i4(List<CheckoutUISignal> signals) {
        Object next;
        CheckoutDomainInfo checkoutDomainInfo;
        if (signals == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = signals.iterator();
        while (it.hasNext()) {
            List<CheckoutUISignal.DomainInfoList> domainInfoList = ((CheckoutUISignal) it.next()).getDomainInfoList();
            if (domainInfoList == null) {
                domainInfoList = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, domainInfoList);
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (Intrinsics.m123810e(((CheckoutUISignal.DomainInfoList) next).getCheckoutDomainInfo().getName(), "errorToken")) {
                break;
            }
        }
        CheckoutUISignal.DomainInfoList domainInfoList2 = (CheckoutUISignal.DomainInfoList) next;
        if (domainInfoList2 == null || (checkoutDomainInfo = domainInfoList2.getCheckoutDomainInfo()) == null) {
            return null;
        }
        return checkoutDomainInfo.getRefId();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0191, code lost:
    
        if (r2.m229428A4(r0, r4) != r7) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: i5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229481i5(tk0.BookMutationFailureData r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229481i5(tk0.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jm1.InterfaceC37222e1
    @NotNull
    public InterfaceC5625s0<Boolean> isOnline() {
        return this.networkStatusProvider.isOnline();
    }

    /* renamed from: j4 */
    public final UISignalPayloadSharedInput m229482j4(List<UISignalSharedType> serverSideSignals) {
        UISignalSharedType uISignalSharedType;
        ArrayList arrayList = null;
        if (serverSideSignals == null || (uISignalSharedType = (UISignalSharedType) CollectionsKt.firstOrNull(serverSideSignals)) == null) {
            return null;
        }
        String signalUrn = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalUrn();
        String publisherModule = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getPublisherModule();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<UISignalPayloadSharedType.SignalDetail> signalDetails = uISignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalDetails();
        if (signalDetails != null) {
            List<UISignalPayloadSharedType.SignalDetail> list = signalDetails;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (UISignalPayloadSharedType.SignalDetail signalDetail : list) {
                String reasonUrn = signalDetail.getUISignalSummary().getReasonUrn();
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                arrayList.add(new UISignalSummaryInput(companion2.m146519c(signalDetail.getUISignalSummary().getDescription()), reasonUrn, null, companion2.m146519c(signalDetail.getUISignalSummary().getSummary()), 4, null));
            }
        }
        return new UISignalPayloadSharedInput(publisherModule, companion.m146519c(arrayList), signalUrn);
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0215, code lost:
    
        if (r1.emit(r2, r3) != r4) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01fa  */
    /* renamed from: j5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229483j5(java.lang.String r26, java.lang.String r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229483j5(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k4 */
    public final Object m229484k4(@NotNull Continuation<? super Unit> continuation) {
        Object objCollect = InterfaceC83041d.a.m262182a(this.templateDataProvider, null, this.templateInput, C41077t.m123590j(), 1, null).collect(new d(), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: k5 */
    public final void m229485k5(@NotNull InterfaceC72886s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new n(event, null), 3, null);
    }

    /* renamed from: l4 */
    public final void m229486l4(String moduleName, String message) {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        String id4 = ScreenId.CHECKOUT_NATIVE.getId();
        InterfaceC72669x.a aVar = InterfaceC72669x.a.f293467g;
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        interfaceC72640c0.trackEvent(new Error(id4, C41076s.m123584f(TuplesKt.m122991a(aVar, C41077t.m123594n(TuplesKt.m122991a("checkoutSessionId", checkoutSessionId), TuplesKt.m122991a("moduleName", moduleName)))), message, EnumC72667v.f293448d, null));
    }

    /* renamed from: l5 */
    public final void m229487l5(String moduleName, EnumC37233h0 errorType) {
        if (this.nttiModuleLoadState.containsKey(moduleName)) {
            m229462Y5(moduleName, false);
        }
        if (errorType == EnumC37233h0.f143098d) {
            m229473e4();
            m229470c6();
        } else {
            m229486l4(moduleName, "Page_Load_Failure");
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new o(moduleName, null), 3, null);
        }
    }

    /* renamed from: m4 */
    public final void m229488m4(String actionName, Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        this.rumTrackerProvider.trackEvent(new SingleAction(ScreenId.CHECKOUT_NATIVE.getId(), EnumC72665t.f293440i, actionName, attributes));
    }

    /* renamed from: m5 */
    public final void m229489m5(String moduleName) {
        if (this.nttiModuleLoadState.containsKey(moduleName) && !Intrinsics.m123810e(this.nttiModuleLoadState.get(moduleName), Boolean.TRUE)) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new p(moduleName, null), 3, null);
            m229462Y5(moduleName, true);
        }
        m229473e4();
        m229470c6();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        if (r5.m269095e(r6, r11, r3) == r4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0142, code lost:
    
        if (r2.m269095e(r5, r10, r3) == r4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0176, code lost:
    
        if (r2.m269095e(r5, r11, r3) == r4) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: n4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229490n4(java.lang.String r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r23) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229490n4(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: n5 */
    public final void m229491n5(String moduleName) {
        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
        interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, null, false, 61, null));
        m229437E5();
        m229486l4(moduleName, "Module_Update_Failure");
        switch (moduleName.hashCode()) {
            case -1446504980:
                if (moduleName.equals("gift_card_module")) {
                    InterfaceC5597e0<CheckoutScreenState> interfaceC5597e02 = this._uiState;
                    interfaceC5597e02.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e02.getValue(), null, false, false, false, new AbstractC72892y.GenericError(new MessageModuleData(sf2.f200757q, null, C41062e.m123518e(new MessageModuleData.Body(C41062e.m123518e(new MessageModuleData.Item1("Something went wrong")))), null, null, null), null, 2, null), false, 47, null));
                    return;
                }
                return;
            case -1443523059:
                if (!moduleName.equals("smartform")) {
                    return;
                }
                break;
            case -1050171567:
                if (moduleName.equals("payment_collapsible")) {
                    InterfaceC5597e0<CheckoutScreenState> interfaceC5597e03 = this._uiState;
                    interfaceC5597e03.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e03.getValue(), null, false, false, false, new AbstractC72892y.GenericError(null, null, 2, null), false, 47, null));
                    return;
                }
                return;
            case -790611752:
                if (!moduleName.equals("smartform_collapsible")) {
                    return;
                }
                break;
            case -786681338:
                if (!moduleName.equals("payment") || m229451Q4()) {
                    return;
                }
                InterfaceC5597e0<CheckoutScreenState> interfaceC5597e04 = this._uiState;
                interfaceC5597e04.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e04.getValue(), null, false, false, false, new AbstractC72892y.GenericError(null, null, 2, null), false, 47, null));
                return;
            default:
                return;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new q(moduleName, null), 3, null);
    }

    @NotNull
    /* renamed from: o4 */
    public final InterfaceC5625s0<CheckoutDetailsBookButtonQuery.CheckoutBookButton> m229492o4() {
        return this.checkoutBookButtonData;
    }

    /* renamed from: o5 */
    public final void m229493o5(String moduleName) {
        InterfaceC72669x.a aVar = InterfaceC72669x.a.f293467g;
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        String checkoutSessionId = moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null;
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        m229488m4("Module_Update_Initiated", C41076s.m123584f(TuplesKt.m122991a(aVar, C41077t.m123594n(TuplesKt.m122991a("checkoutSessionId", checkoutSessionId), TuplesKt.m122991a("moduleName", moduleName)))));
    }

    @NotNull
    /* renamed from: p4 */
    public final InterfaceC5625s0<CheckoutDetailsBookButtonQuery.CheckoutBookingDialogGroup> m229494p4() {
        return this.checkoutBookingDialogData;
    }

    /* renamed from: p5 */
    public final void m229495p5(String moduleName) {
        InterfaceC72669x.a aVar = InterfaceC72669x.a.f293467g;
        CheckoutSessionIdentifier moduleIdentifiers = this._uiState.getValue().getModuleIdentifiers();
        m229488m4("Module_Update_Success", C41076s.m123584f(TuplesKt.m122991a(aVar, C41077t.m123594n(TuplesKt.m122991a("checkoutSessionId", moduleIdentifiers != null ? moduleIdentifiers.getCheckoutSessionId() : null), TuplesKt.m122991a("moduleName", moduleName)))));
        if (m229460X4()) {
            m229453R5();
        }
    }

    /* renamed from: q4, reason: from getter */
    public final String getDomainUrl() {
        return this.domainUrl;
    }

    /* renamed from: q5 */
    public final void m229497q5(String moduleName, AbstractC72861b0.ValidationFailure state) {
        if (this._uiState.getValue().getErrorBannerType() instanceof AbstractC72892y.ValidationError) {
            m229437E5();
            CheckoutValidationState checkoutValidationState = this.validationState;
            Integer errorCount = state.getErrorCount();
            this.validationState = C69017z0.m215882a(checkoutValidationState, new ModuleValidationState(errorCount != null ? errorCount.intValue() : 0, moduleName));
            if (m229466b5()) {
                InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
                interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, new AbstractC72892y.ValidationError(this.validationState), false, 45, null));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040 A[RETURN] */
    /* renamed from: r4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m229498r4(java.lang.String r2) {
        /*
            r1 = this;
            int r1 = r2.hashCode()
            java.lang.String r0 = "legal_important_info"
            switch(r1) {
                case -1443523059: goto L65;
                case -1190465204: goto L59;
                case -1050171567: goto L4d;
                case -956679775: goto L41;
                case -857781828: goto L37;
                case -790611752: goto L2e;
                case -786681338: goto L25;
                case -25436943: goto L1e;
                case 582728790: goto L15;
                case 1989257953: goto Lb;
                default: goto L9;
            }
        L9:
            goto L6d
        Lb:
            java.lang.String r1 = "legal_disclaimer"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L14
            goto L6d
        L14:
            return r1
        L15:
            java.lang.String r1 = "product_summary"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6d
            goto L4a
        L1e:
            boolean r1 = r2.equals(r0)
            if (r1 != 0) goto L40
            goto L6d
        L25:
            java.lang.String r1 = "payment"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L56
            goto L6d
        L2e:
            java.lang.String r1 = "smartform_collapsible"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L70
            goto L6d
        L37:
            java.lang.String r1 = "legal_important_info_collapsible"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L40
            goto L6d
        L40:
            return r0
        L41:
            java.lang.String r1 = "product_summary_collapsible"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L4a
            goto L6d
        L4a:
            java.lang.String r1 = "productSummary"
            return r1
        L4d:
            java.lang.String r1 = "payment_collapsible"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L56
            goto L6d
        L56:
            java.lang.String r1 = "payments"
            return r1
        L59:
            java.lang.String r1 = "price_details"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L62
            goto L6d
        L62:
            java.lang.String r1 = "priceDetails"
            return r1
        L65:
            java.lang.String r1 = "smartform"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L70
        L6d:
            java.lang.String r1 = ""
            return r1
        L70:
            java.lang.String r1 = "smartFormContactInformation"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229498r4(java.lang.String):java.lang.String");
    }

    @NotNull
    /* renamed from: s4 */
    public final List<String> m229500s4() {
        ArrayList arrayList = new ArrayList();
        if (!m229442I4()) {
            arrayList.add(mp2.f195867h.getRawValue());
        }
        if (!m229454S4()) {
            arrayList.add(mp2.f195874o.getRawValue());
        }
        return arrayList;
    }

    /* renamed from: s5 */
    public final void m229501s5(String moduleName, AbstractC72861b0.ModuleValidationStateUpdate state) {
        if (this._uiState.getValue().getErrorBannerType() instanceof AbstractC72892y.ValidationError) {
            CheckoutValidationState checkoutValidationState = this.validationState;
            Integer errorCount = state.getErrorCount();
            this.validationState = C69017z0.m215884c(checkoutValidationState, new ModuleValidationState(errorCount != null ? errorCount.intValue() : 0, moduleName));
        }
    }

    /* renamed from: t4 */
    public final boolean m229502t4() {
        return ((Boolean) this.sequentialGetSessionQueryTnlEnabled.getValue()).booleanValue();
    }

    /* renamed from: t5 */
    public final void m229503t5() {
        if (m229466b5()) {
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
            interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, this.validationState.getTotalErrorCount() > 0 ? false : this._uiState.getValue().getShowBookingLoader(), false, false, new AbstractC72892y.ValidationError(this.validationState), false, 45, null));
        }
        m229464Z5();
    }

    /* renamed from: u4 */
    public final boolean m229504u4() {
        return ((Boolean) this.shouldRetryBookMutation.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x011a, code lost:
    
        if (r0.emit(r4, r2) == r3) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: u5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229505u5(java.lang.String r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229505u5(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: v4 */
    public final boolean m229506v4() {
        return ((Boolean) this.shouldShowCollapsibleSmartFormAndPaymentModule.getValue()).booleanValue();
    }

    /* renamed from: v5 */
    public final void m229507v5(AbstractC37224f signal) {
        Object obj;
        AbstractC72861b0 abstractC72861b0M122970e;
        AbstractC72861b0 abstractC72861b0M122970e2;
        AbstractC72861b0 abstractC72861b0M122970e3;
        AbstractC72861b0 abstractC72861b0M122970e4;
        AbstractC72861b0 abstractC72861b0M122970e5;
        AbstractC72861b0 abstractC72861b0M122970e6;
        if (signal instanceof C37266q0) {
            m229408X5(this, ((C37266q0) signal).getModuleName(), AbstractC72861b0.b.f293943b, null, 4, null);
            return;
        }
        if (signal instanceof C37269r0) {
            C37269r0 c37269r0 = (C37269r0) signal;
            m229408X5(this, c37269r0.getModuleName(), new AbstractC72861b0.LoadSuccess(c37269r0.getPayload().getModuleHasValidationStep()), null, 4, null);
            return;
        }
        if (signal instanceof C37263p0) {
            C37263p0 c37263p0 = (C37263p0) signal;
            m229408X5(this, c37263p0.getModuleName(), new AbstractC72861b0.LoadFailure(c37263p0.getPayload().getType()), null, 4, null);
            return;
        }
        boolean z14 = false;
        if (signal instanceof C37293z0) {
            C37293z0 c37293z0 = (C37293z0) signal;
            if (Intrinsics.m123810e(c37293z0.getModuleName(), "checkout")) {
                this._bookingFlowIdentifier = c37293z0.getPayload().getBookingIdentifier();
                m229479h5();
                return;
            }
            if (m229447M4() && m229439G4(c37293z0)) {
                Pair<AbstractC72861b0, String> pair = this.modulesState.get(c37293z0.getModuleName());
                if (Intrinsics.m123810e(pair != null ? pair.m122971f() : null, c37293z0.getPayload().getBookingIdentifier())) {
                    C84086k.m264625d(C4089e1.m18680a(this), null, null, new s(signal, null), 3, null);
                    return;
                }
            }
            if (m229439G4(c37293z0)) {
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new t(signal, null), 3, null);
            }
            String moduleName = c37293z0.getModuleName();
            Pair<AbstractC72861b0, String> pair2 = this.modulesState.get(c37293z0.getModuleName());
            if (pair2 != null && (abstractC72861b0M122970e6 = pair2.m122970e()) != null && abstractC72861b0M122970e6.getModuleHasValidationStep()) {
                z14 = true;
            }
            m229459W5(moduleName, new AbstractC72861b0.ValidationInitiated(z14), c37293z0.getPayload().getBookingIdentifier());
            return;
        }
        if (signal instanceof C37210b1) {
            C37210b1 c37210b1 = (C37210b1) signal;
            if (Intrinsics.m123810e(c37210b1.getModuleName(), "checkout")) {
                return;
            }
            String moduleName2 = c37210b1.getModuleName();
            Pair<AbstractC72861b0, String> pair3 = this.modulesState.get(c37210b1.getModuleName());
            if (pair3 != null && (abstractC72861b0M122970e5 = pair3.m122970e()) != null && abstractC72861b0M122970e5.getModuleHasValidationStep()) {
                z14 = true;
            }
            m229459W5(moduleName2, new AbstractC72861b0.ValidationSuccess(z14), c37210b1.getPayload().getBookingIdentifier());
            return;
        }
        if (signal instanceof C37290y0) {
            C37290y0 c37290y0 = (C37290y0) signal;
            ValidationSignalPayload payload = c37290y0.getPayload();
            String moduleName3 = c37290y0.getModuleName();
            Integer errorCount = payload.getErrorCount();
            Pair<AbstractC72861b0, String> pair4 = this.modulesState.get(c37290y0.getModuleName());
            if (pair4 != null && (abstractC72861b0M122970e4 = pair4.m122970e()) != null && abstractC72861b0M122970e4.getModuleHasValidationStep()) {
                z14 = true;
            }
            m229459W5(moduleName3, new AbstractC72861b0.ValidationFailure(errorCount, z14), c37290y0.getPayload().getBookingIdentifier());
            return;
        }
        if (signal instanceof C37206a1) {
            C37206a1 c37206a1 = (C37206a1) signal;
            ValidationSignalPayload payload2 = c37206a1.getPayload();
            String moduleName4 = c37206a1.getModuleName();
            Integer errorCount2 = payload2.getErrorCount();
            Pair<AbstractC72861b0, String> pair5 = this.modulesState.get(c37206a1.getModuleName());
            if (pair5 != null && (abstractC72861b0M122970e3 = pair5.m122970e()) != null && abstractC72861b0M122970e3.getModuleHasValidationStep()) {
                z14 = true;
            }
            m229459W5(moduleName4, new AbstractC72861b0.ModuleValidationStateUpdate(errorCount2, z14), c37206a1.getPayload().getBookingIdentifier());
            return;
        }
        if (signal instanceof C37284w0) {
            m229493o5(((C37284w0) signal).getModuleName());
            return;
        }
        if (signal instanceof C37287x0) {
            C37287x0 c37287x0 = (C37287x0) signal;
            if (Intrinsics.m123810e(c37287x0.getModuleName(), "payment") || Intrinsics.m123810e(c37287x0.getModuleName(), "payment_collapsible")) {
                this.bookingPayload = c37287x0.getPayload().getAdditionalInformation();
            }
            String moduleName5 = c37287x0.getModuleName();
            Pair<AbstractC72861b0, String> pair6 = this.modulesState.get(c37287x0.getModuleName());
            if (pair6 != null && (abstractC72861b0M122970e2 = pair6.m122970e()) != null && abstractC72861b0M122970e2.getModuleHasValidationStep()) {
                z14 = true;
            }
            m229408X5(this, moduleName5, new AbstractC72861b0.UpdateSuccess(z14), null, 4, null);
            return;
        }
        if (signal instanceof C37214c1) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new u(((C37214c1) signal).getPayload().getOrderId(), null), 3, null);
            return;
        }
        if (signal instanceof C37281v0) {
            C37281v0 c37281v0 = (C37281v0) signal;
            UpdateSignalPayload payload3 = c37281v0.getPayload();
            String moduleName6 = c37281v0.getModuleName();
            String errorMessage = payload3.getErrorMessage();
            Throwable throwable = payload3.getThrowable();
            Object additionalInformation = payload3.getAdditionalInformation();
            Pair<AbstractC72861b0, String> pair7 = this.modulesState.get(c37281v0.getModuleName());
            if (pair7 != null && (abstractC72861b0M122970e = pair7.m122970e()) != null && abstractC72861b0M122970e.getModuleHasValidationStep()) {
                z14 = true;
            }
            m229408X5(this, moduleName6, new AbstractC72861b0.UpdateFailed(errorMessage, throwable, additionalInformation, z14), null, 4, null);
            return;
        }
        if (signal instanceof C37246k1) {
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e0 = this._uiState;
            interfaceC5597e0.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e0.getValue(), null, false, false, false, null, false, 61, null));
            m229437E5();
            return;
        }
        if (signal instanceof C37208b) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new v(signal, null), 3, null);
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e02 = this._uiState;
            interfaceC5597e02.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e02.getValue(), null, false, false, true, null, false, 53, null));
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new w(signal, null), 3, null);
            return;
        }
        if (signal instanceof C37280v) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new x(signal, null), 3, null);
            UpdateAndBookMutationPayload payload4 = ((C37280v) signal).getPayload();
            InterfaceC5597e0<CheckoutScreenState> interfaceC5597e03 = this._uiState;
            interfaceC5597e03.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e03.getValue(), null, false, false, true, null, false, 55, null));
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new y(payload4, signal, null), 3, null);
            return;
        }
        if (signal instanceof C37252m) {
            if (getUiState().getValue().getErrorBannerType() instanceof AbstractC72892y.BackEndError) {
                AbstractC72892y errorBannerType = getUiState().getValue().getErrorBannerType();
                AbstractC72892y.BackEndError backEndError = errorBannerType instanceof AbstractC72892y.BackEndError ? (AbstractC72892y.BackEndError) errorBannerType : null;
                if ((backEndError != null ? backEndError.getInModuleMessageInput() : null) != null) {
                    InterfaceC5597e0<CheckoutScreenState> interfaceC5597e04 = this._uiState;
                    interfaceC5597e04.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e04.getValue(), null, false, false, false, AbstractC72892y.c.f294214a, false, 47, null));
                    return;
                }
                return;
            }
            return;
        }
        if (signal instanceof C37276t1) {
            C37276t1 c37276t1 = (C37276t1) signal;
            EnumC37216d signal2 = c37276t1.getPayload().getSignal();
            EnumC37216d enumC37216d = EnumC37216d.f143033s;
            if (signal2 != enumC37216d) {
                if (!Intrinsics.m123810e(c37276t1.getModuleName(), "coupon_module")) {
                    if (c37276t1.getPayload().getSignal() == EnumC37216d.f143038x) {
                        ve2 ve2Var = ve2.f204704j;
                        ue2 ue2Var = ue2.f202169B;
                        InterfaceC5597e0<CheckoutScreenState> interfaceC5597e05 = this._uiState;
                        interfaceC5597e05.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e05.getValue(), null, false, false, false, new AbstractC72892y.BackEndError(null, EnumC37216d.f143036v, new NotificationInModuleMessageInput(AbstractC46506w0.INSTANCE.m146518b(ve2Var), ue2Var), null, 8, null), false, 47, null));
                        return;
                    }
                    return;
                }
                if (c37276t1.getPayload().getSignal() == EnumC37216d.f143036v) {
                    m229430B4(c37276t1);
                    return;
                }
                Object additionalData = c37276t1.getPayload().getAdditionalData();
                Map map = additionalData instanceof Map ? (Map) additionalData : null;
                if (map == null || (obj = map.get("errorToken")) == null) {
                    return;
                }
                InterfaceC5597e0<CheckoutScreenState> interfaceC5597e06 = this._uiState;
                interfaceC5597e06.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e06.getValue(), null, false, false, false, new AbstractC72892y.BackEndError(obj.toString(), c37276t1.getPayload().getSignal(), null, null, 12, null), false, 47, null));
                return;
            }
            Object additionalData2 = c37276t1.getPayload().getAdditionalData();
            Map map2 = additionalData2 instanceof Map ? (Map) additionalData2 : null;
            String moduleName7 = c37276t1.getModuleName();
            ve2 ve2VarM161138a = ve2.INSTANCE.m161138a(moduleName7);
            Object obj2 = map2 != null ? map2.get("optionalModuleMessage") : null;
            String str = obj2 instanceof String ? (String) obj2 : null;
            ue2 ue2VarM159122a = str != null ? ue2.INSTANCE.m159122a(str) : null;
            if (!Intrinsics.m123810e(moduleName7, "insurance")) {
                if (Intrinsics.m123810e(moduleName7, "LOYALTY_BURN_MODULE")) {
                    InterfaceC5597e0<CheckoutScreenState> interfaceC5597e07 = this._uiState;
                    interfaceC5597e07.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e07.getValue(), null, false, false, false, new AbstractC72892y.BackEndError(null, enumC37216d, ue2VarM159122a != null ? new NotificationInModuleMessageInput(AbstractC46506w0.INSTANCE.m146518b(ve2VarM161138a), ue2VarM159122a) : null, null, 8, null), false, 47, null));
                    return;
                }
                return;
            }
            Object obj3 = map2 != null ? map2.get("domainInfoList") : null;
            InsurtechSignal.DomainInfoList domainInfoList = obj3 instanceof InsurtechSignal.DomainInfoList ? (InsurtechSignal.DomainInfoList) obj3 : null;
            if (domainInfoList != null) {
                InterfaceC5597e0<CheckoutScreenState> interfaceC5597e08 = this._uiState;
                interfaceC5597e08.mo25601h(CheckoutScreenState.m229531c(interfaceC5597e08.getValue(), null, false, false, false, new AbstractC72892y.BackEndError(domainInfoList.getInsurtechDomainInfo().getRefId(), enumC37216d, null, null, 12, null), false, 47, null));
            }
        }
    }

    /* renamed from: w4 */
    public final boolean m229508w4() {
        return ((Boolean) this.shouldShowProductCollapsibleModule.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: w5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229509w5(tk0.UpdateAndBookMutationFailureData r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229509w5(tk0.j0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: x4 */
    public final boolean m229510x4() {
        return ((Boolean) this.shouldUseTemplateApi.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e3, code lost:
    
        if (r4.m269095e(r9, r12, r2) == r3) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: x5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m229511x5(com.expedia.bookings.apollographql.type.InteractionEventName r24, java.lang.String r25, java.lang.String r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.C72883p.m229511x5(com.expedia.bookings.apollographql.type.InteractionEventName, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: y4 */
    public final InterfaceC5625s0<TemplateState> m229512y4() {
        return this.templateState;
    }

    @NotNull
    /* renamed from: z4 */
    public final InterfaceC5605i0<InterfaceC72888u> m229513z4() {
        return C5608k.m25676a(this._uiEvent);
    }

    /* renamed from: z5 */
    public final Object m229514z5(String str, Continuation<? super Unit> continuation) {
        Object objEmit = this._uiEvent.emit(new InterfaceC72888u.PublishSignal(new C37271s("checkout", new CheckoutReloadModuleSignalPayload(str))), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* renamed from: r5 */
    public final void m229499r5() {
    }
}

package so1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.affirm.android.model.Checkout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.shareduicomponents.checkout.common.ApiFailedException;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import com.p063eg.shareduicomponents.checkout.common.MissingUserInputException;
import com.p063eg.shareduicomponents.checkout.common.ModuleNetworkEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateInitiatedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import com.p063eg.shareduicomponents.checkout.common.PaymentSelectedFOPMismatch;
import com.p063eg.shareduicomponents.checkout.common.RequiredDataMissingInQueryException;
import com.p063eg.shareduicomponents.checkout.common.SessionTokenUpdated;
import du3.C23268a;
import hz2.C33416e;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.AbandonBookingPayload;
import jm1.C37206a1;
import jm1.C37208b;
import jm1.C37256n;
import jm1.C37262p;
import jm1.C37270r1;
import jm1.C37273s1;
import jm1.C37281v0;
import jm1.C37287x0;
import jm1.C37288x1;
import jm1.CheckoutPlatformUpdateData;
import jm1.EnumC37215c2;
import jm1.EnumC37258n1;
import jm1.EnumC37261o1;
import jm1.EnumC37291y1;
import jm1.UpdateSignalPayload;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import jo1.C37642a;
import jo1.C37643b;
import kotlin.Metadata;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FOPItemInput;
import md0.PaymentCheckoutIdentifierInput;
import md0.PaymentConfigurationItemInput;
import md0.PaymentMethodConfigurationInput;
import md0.PaymentPayPalConfigurationInput;
import md0.SelectPaymentMethodRequestInput;
import md0.StoredCardInstrumentInput;
import md0.UpdatePaymentMethodMutationRequestInput;
import md0.ao2;
import md0.lq2;
import md0.mp2;
import md0.xp2;
import md0.xx1;
import ni.CreatePaymentTokenizationMutation;
import ni.PaymentModuleQuery;
import ni.SelectPaymentMethodMutation;
import ni.UpdatePaymentMethodMutation;
import no1.C55752n;
import og1.C57482a;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p513pi.PaymentAffirmDetails;
import p513pi.PaymentCardDetailsBillingZipCodeField;
import p513pi.PaymentCardDetailsTokenizationField;
import p513pi.PaymentCheckoutElement;
import p513pi.PaymentCheckoutIdentifier;
import p513pi.PaymentCommonField;
import p513pi.PaymentConfigurationInfo;
import p513pi.PaymentEvenColumnsField;
import p513pi.PaymentFopModuleDetail;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentInstrumentView;
import p513pi.PaymentMetaInfoParameters;
import p513pi.PaymentModuleMetaData;
import p513pi.PaymentPaypalDetails;
import p513pi.StoredInstrumentBillingZipCodeField;
import pp1.C60777c;
import qo1.C62774z0;
import rz2.C66892f0;
import to1.C73802d;
import to1.C73803e;
import to1.C73804f;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import ug1.SecurePaymentModuleData;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yd0.EnumC85269p0;
import yg1.InterfaceC85381a;

/* compiled from: PaymentSavedCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J@\u00102\u001a\u00020\f2\u0006\u0010-\u001a\u00020#2\b\u0010.\u001a\u0004\u0018\u00010\n2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0082@¢\u0006\u0004\b2\u00103JW\u0010:\u001a\u00020\f2\f\u00106\u001a\b\u0012\u0004\u0012\u000205042\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u000208072\u0006\u0010/\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0002¢\u0006\u0004\b:\u0010;J^\u0010A\u001a\u00020\f2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080<2\b\u0010=\u001a\u0004\u0018\u00010\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>2\b\u0010@\u001a\u0004\u0018\u00010\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0082@¢\u0006\u0004\bA\u0010BJ6\u0010E\u001a\u00020\f2\u0006\u0010D\u001a\u00020C2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0082@¢\u0006\u0004\bE\u0010FJ6\u0010I\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020G2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0082@¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\fH\u0002¢\u0006\u0004\bM\u0010\u001cJ\u001b\u0010N\u001a\u00020\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bN\u0010OJ5\u0010R\u001a\u00020\f2\b\u0010P\u001a\u0004\u0018\u00010\u00152\b\u0010Q\u001a\u0004\u0018\u00010\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bR\u0010SJ7\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080<2\u0006\u0010T\u001a\u00020>2\b\u0010U\u001a\u0004\u0018\u00010\u00152\b\u0010V\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bW\u0010XJ+\u0010Y\u001a\u00020G2\u0006\u0010D\u001a\u00020C2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080<H\u0002¢\u0006\u0004\bY\u0010ZJ#\u0010^\u001a\u00020G2\b\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010]\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b^\u0010_JA\u0010e\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020`0\u00172\n\b\u0002\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\be\u0010fJ%\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150<2\b\u0010.\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u00020\f2\b\u0010P\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\f2\b\u0010Q\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bk\u0010jJ\u001f\u0010n\u001a\u00020\f2\u0006\u0010l\u001a\u00020\u00152\u0006\u0010m\u001a\u00020\u0015H\u0000¢\u0006\u0004\bn\u0010oJ\u0011\u0010q\u001a\u0004\u0018\u00010pH\u0000¢\u0006\u0004\bq\u0010rJ\u0019\u0010t\u001a\u00020\f2\b\u0010s\u001a\u0004\u0018\u00010\u0015H\u0001¢\u0006\u0004\bt\u0010jJ/\u0010x\u001a\u00020\f2\u0006\u0010u\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010w\u001a\u00020vH\u0000¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020>2\u0006\u0010z\u001a\u00020\u0015H\u0000¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\u0015H\u0000¢\u0006\u0004\b}\u0010~JP\u0010\u0084\u0001\u001a\u00020\f2\u0006\u0010\u007f\u001a\u00020\n2\u0007\u0010\u0080\u0001\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\f002\u0014\u0010\u0083\u0001\u001a\u000f\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\f0\u0082\u0001H\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\fH\u0000¢\u0006\u0005\b\u0086\u0001\u0010\u001cJ$\u0010\u0089\u0001\u001a\u00020[2\u0007\u0010\u0087\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020>H\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J^\u0010\u008e\u0001\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\t\b\u0002\u0010\u008b\u0001\u001a\u00020>2\u0014\u0010\u008c\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u0082\u00012\t\b\u0002\u0010\u008d\u0001\u001a\u00020\u00152\u0006\u0010w\u001a\u00020vH\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0012\u0010\u0090\u0001\u001a\u00020>H\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0014\u0010\u0092\u0001\u001a\u0004\u0018\u00010CH\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J.\u0010\u0098\u0001\u001a\u00020\f2\u000f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u00012\t\u0010\u0097\u0001\u001a\u0004\u0018\u000108H\u0000¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\fH\u0000¢\u0006\u0005\b\u009a\u0001\u0010\u001cJE\u0010\u009b\u0001\u001a\u00020\f2\u0006\u0010-\u001a\u00020#2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\f00H\u0080@¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J!\u0010\u009e\u0001\u001a\u00020\f2\r\u00106\u001a\t\u0012\u0005\u0012\u00030\u009d\u000104H\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001d\u0010¡\u0001\u001a\u00020\f2\t\u0010 \u0001\u001a\u0004\u0018\u000108H\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b£\u0001\u0010\u001cJ\u0013\u0010¤\u0001\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0005\b¤\u0001\u0010~J\u0013\u0010¥\u0001\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0005\b¥\u0001\u0010~R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\"\u0010¯\u0001\u001a\u000b\u0012\u0005\u0012\u00030¬\u0001\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001b\u0010³\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010±\u0001R\u001a\u0010P\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010±\u0001R\u001a\u0010Q\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010±\u0001R\u0019\u0010\u008b\u0001\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010»\u0001\u001a\u0005\u0018\u00010¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001b\u0010¿\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010±\u0001R\u0018\u0010U\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010±\u0001R\u0019\u0010Â\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010±\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010±\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010Ì\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R'\u0010Ð\u0001\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÍ\u0001\u0010±\u0001\u001a\u0005\bÎ\u0001\u0010~\"\u0005\bÏ\u0001\u0010jR'\u0010Ô\u0001\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÑ\u0001\u0010±\u0001\u001a\u0005\bÒ\u0001\u0010~\"\u0005\bÓ\u0001\u0010jR)\u0010Ù\u0001\u001a\u00020>8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010·\u0001\u001a\u0006\bÖ\u0001\u0010\u0091\u0001\"\u0006\b×\u0001\u0010Ø\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010±\u0001R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010±\u0001R.\u0010á\u0001\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\bÝ\u0001\u0010±\u0001\u0012\u0005\bà\u0001\u0010\u001c\u001a\u0005\bÞ\u0001\u0010~\"\u0005\bß\u0001\u0010jR7\u0010è\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010p078\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R0\u0010ï\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150é\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bê\u0001\u0010®\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R1\u0010ø\u0001\u001a\u00030ð\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bñ\u0001\u0010ò\u0001\u0012\u0005\b÷\u0001\u0010\u001c\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010ü\u0001\u001a\u00030ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010w\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R \u0010\u0082\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010>0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R(\u0010\u0088\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010>0\u0083\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R \u0010\u008a\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u0081\u0002R(\u0010\u008d\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0083\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008b\u0002\u0010\u0085\u0002\u001a\u0006\b\u008c\u0002\u0010\u0087\u0002R\u001e\u0010\u008f\u0002\u001a\t\u0012\u0004\u0012\u00020>0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u0081\u0002R&\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u00020>0\u0083\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0002\u0010\u0085\u0002\u001a\u0006\b\u0091\u0002\u0010\u0087\u0002R*\u0010\u0094\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150<0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0081\u0002R*\u0010\u0096\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150<0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0081\u0002R%\u0010\u0098\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¬\u00010\u00170ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0081\u0002R,\u0010 \u0002\u001a\u0005\u0018\u00010\u0099\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R,\u0010¥\u0002\u001a\u000f\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\f0\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002R\u001a\u0010¨\u0002\u001a\u00030¦\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010\u008e\u0002R\u0017\u0010«\u0002\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u0018\u0010¯\u0002\u001a\u00030¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u0018\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b°\u0002\u0010±\u0002R0\u0010³\u0002\u001a\u00020>8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b²\u0002\u0010·\u0001\u0012\u0005\bµ\u0002\u0010\u001c\u001a\u0006\b³\u0002\u0010\u0091\u0001\"\u0006\b´\u0002\u0010Ø\u0001R,\u0010¸\u0002\u001a\u000f\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\f0\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¶\u0002\u0010¢\u0002\u001a\u0006\b·\u0002\u0010¤\u0002R-\u0010»\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¬\u00010\u00170\u0083\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¹\u0002\u0010\u0085\u0002\u001a\u0006\bº\u0002\u0010\u0087\u0002R\u001a\u0010½\u0002\u001a\u00030¦\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0002\u0010\u008e\u0002R2\u0010À\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150<0\u0083\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¾\u0002\u0010\u0085\u0002\u001a\u0006\b¿\u0002\u0010\u0087\u0002R2\u0010Â\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150<0\u0083\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b·\u0001\u0010\u0085\u0002\u001a\u0006\bÁ\u0002\u0010\u0087\u0002R2\u0010È\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0Ã\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÄ\u0002\u0010Å\u0002\u001a\u0006\bÆ\u0002\u0010Ç\u0002R4\u0010Ë\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\f0Ã\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÉ\u0002\u0010Å\u0002\u001a\u0006\bÊ\u0002\u0010Ç\u0002R3\u0010Î\u0002\u001a\u0016\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¬\u00010\u0017\u0012\u0004\u0012\u00020\f0\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÌ\u0002\u0010¢\u0002\u001a\u0006\bÍ\u0002\u0010¤\u0002R%\u0010Ó\u0002\u001a\b\u0012\u0004\u0012\u00020\f008\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÏ\u0002\u0010Ð\u0002\u001a\u0006\bÑ\u0002\u0010Ò\u0002R.\u0010Ö\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÔ\u0002\u0010¢\u0002\u001a\u0006\bÕ\u0002\u0010¤\u0002R:\u0010Ü\u0002\u001a\u001d\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010p\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\f0×\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bØ\u0002\u0010Ù\u0002\u001a\u0006\bÚ\u0002\u0010Û\u0002R&\u0010à\u0002\u001a\t\u0012\u0005\u0012\u00030Ý\u0002008\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÞ\u0002\u0010Ð\u0002\u001a\u0006\bß\u0002\u0010Ò\u0002R>\u0010æ\u0002\u001a!\u0012\u0016\u0012\u00140\u0015¢\u0006\u000f\bá\u0002\u0012\n\bâ\u0002\u0012\u0005\b\b(ã\u0002\u0012\u0004\u0012\u00020\f0\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bä\u0002\u0010¢\u0002\u001a\u0006\bå\u0002\u0010¤\u0002R%\u0010é\u0002\u001a\b\u0012\u0004\u0012\u00020\f008\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bç\u0002\u0010Ð\u0002\u001a\u0006\bè\u0002\u0010Ò\u0002¨\u0006ê\u0002"}, m122960d2 = {"Lso1/m;", "Landroidx/lifecycle/d1;", "Ljo1/b;", "updateFopUseCase", "Ljo1/a;", "submitPaymentFormUseCase", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Ljo1/b;Ljo1/a;Landroidx/lifecycle/s0;)V", "Lpi/t3;", "currentSelectedFop", "", "s4", "(Lpi/t3;)V", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lpi/t1;", "paymentElement", "x4", "(Lmd0/xx1;Lpi/t1;Lpi/t3;)V", "", "failureReason", "", "errors", "w4", "(Lmd0/xx1;Ljava/lang/String;Ljava/util/List;)V", "E4", "()V", "Lni/b$f;", "data", "sessionId", "N4", "(Lni/b$f;Ljava/lang/String;)V", "checkoutToken", "Lmd0/u40;", "contextInput", "O4", "(Ljava/lang/String;Ljava/lang/String;Lmd0/u40;)V", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lyg1/a;", "secureApolloClient", "u4", "(Lokhttp3/OkHttpClient;Lyg1/a;)V", "context", "selectedFop", "checkoutSessionID", "Lkotlin/Function0;", "onPaymentFormSubmissionSuccess", "U4", "(Lmd0/u40;Lpi/t3;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/d;", "Lni/a$c;", "result", "", "", "nonPCIData", "t4", "(Luz2/d;Ljava/util/Map;Ljava/lang/String;Lpi/t3;Lmd0/xx1;Lkotlin/jvm/functions/Function0;)V", "", "savedCardViewWithNoCvvToken", "", "isStoredCard", "storedCardInstrumentInputId", "B4", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/kp2;", "paymentMethodConfigurationInput", "W4", "(Lmd0/kp2;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/cz4;", "updatePaymentMethodRequest", "e5", "(Ljava/lang/String;Lmd0/xx1;Lmd0/cz4;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z4", "(Ljava/lang/String;Lmd0/xx1;)V", "J4", "H4", "(Lni/b$f;)V", "tokenizeUrl", "accessToken", "f5", "(Ljava/lang/String;Ljava/lang/String;Lni/b$f;Lmd0/u40;)V", "isSavedCard", "paymentInstrumentType", "zipCodeSavedCard", "b4", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "q4", "(Lmd0/kp2;Ljava/util/Map;)Lmd0/cz4;", "Lmd0/mw0;", "fopItemInput", "zipCode", "C4", "(Lmd0/mw0;Ljava/lang/String;)Lmd0/cz4;", "Luz2/b;", "", "throwable", "Ljm1/n1;", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "y4", "(Ljava/util/List;Ljava/lang/Throwable;Ljava/lang/String;Lmd0/xx1;Ljm1/n1;)V", "N3", "(Lpi/t3;)Ljava/util/Map;", "Q4", "(Ljava/lang/String;)V", "G4", "firstName", "lastName", "r4", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljm1/b2;", "U3", "()Ljm1/b2;", "cause", "R4", "checkoutSessionId", "Ltz2/u;", "telemetryProvider", "L4", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ltz2/u;)V", "bookingIdentifier", "Y4", "(Ljava/lang/String;)Z", "Q3", "()Ljava/lang/String;", "previousSelectedFOP", "currentSelectedFOP", "openFopSelectionFailBottomSheet", "Lkotlin/Function1;", "toggleCentreLoadingSpinner", "g5", "(Lpi/t3;Lpi/t3;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "D4", "paymentInstrument", "isSelected", "V3", "(Lpi/t3;Z)Lmd0/mw0;", "isDynamicErrorUpdateEnabled", "openWebView", "domainUrl", "M4", "(Lni/b$f;Ljava/lang/String;Lmd0/u40;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Ltz2/u;)V", "S4", "()Z", "O3", "()Lmd0/kp2;", "Lf/b;", "Lcom/affirm/android/model/Checkout;", "launcher", "smartformDetails", "v4", "(Lf/b;Ljava/lang/Object;)V", "T4", "X4", "(Lmd0/u40;Ljava/lang/String;Lmd0/xx1;Lmd0/kp2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lni/b$d;", "c5", "(Luz2/d;)V", "payload", "h5", "(Ljava/lang/Object;)V", "onCleared", "j4", "P3", "d", "Ljo1/b;", "e", "Ljo1/a;", PhoneLaunchActivity.TAG, "Landroidx/lifecycle/s0;", "Lpi/t1$a;", "g", "Ljava/util/List;", "fopModuleData", "h", "Ljava/lang/String;", "i", "sessionToken", "j", "k", "l", "Z", "Lug1/b;", "m", "Lug1/b;", "securePaymentModuleData", "n", "Lmd0/mw0;", "o", "fopId", "p", "q", "countryCode", "r", "fopState", "Lmd0/mp2;", "s", "Lmd0/mp2;", "paymentMethod", "Lpi/d2;", "t", "Lpi/d2;", "configurationInfo", "u", "l4", "setTrackingReloadReason$checkout_productionRelease", "trackingReloadReason", Defaults.ABLY_VERSION_PARAM, "k4", "setTrackingAgencySubtype$checkout_productionRelease", "trackingAgencySubtype", "w", "i4", "P4", "(Z)V", "shouldHidePaymentFields", "x", "y", "paymentBookingIdentifierId", "z", "getBookingIdentifierId", "setBookingIdentifierId", "getBookingIdentifierId$annotations", "bookingIdentifierId", "A", "Ljava/util/Map;", "getErrorFieldMap$checkout_productionRelease", "()Ljava/util/Map;", "setErrorFieldMap$checkout_productionRelease", "(Ljava/util/Map;)V", "errorFieldMap", "", "B", "getFormFieldList$checkout_productionRelease", "()Ljava/util/List;", "setFormFieldList$checkout_productionRelease", "(Ljava/util/List;)V", "formFieldList", "La03/j;", "C", "La03/j;", "getSharedUIMutationViewModel$checkout_productionRelease", "()La03/j;", "setSharedUIMutationViewModel$checkout_productionRelease", "(La03/j;)V", "getSharedUIMutationViewModel$checkout_productionRelease$annotations", "sharedUIMutationViewModel", "Lvj0/d;", "D", "Lvj0/d;", "signalProvider", "E", "Ltz2/u;", "Law3/e0;", "F", "Law3/e0;", "_paymentFormLoadedState", "Law3/s0;", "G", "Law3/s0;", "c4", "()Law3/s0;", "paymentFormLoadedState", "H", "_paymentSelectedFOP", "I", "d4", "paymentSelectedFOP", "J", "_paymentUIDataUpdatedPostMutationState", "K", "e4", "paymentUIDataUpdatedPostMutationState", "L", "_inputValueMapState", "M", "_inputValueErrorState", "N", "_paymentFormState", "Log1/a;", "O", "Log1/a;", "getSecurePaymentFields$checkout_productionRelease", "()Log1/a;", "setSecurePaymentFields$checkout_productionRelease", "(Log1/a;)V", "securePaymentFields", "P", "Lkotlin/jvm/functions/Function1;", "p4", "()Lkotlin/jvm/functions/Function1;", "updatePaymentFormLoadedFlow", "", "Q", "moduleUpdateStartTime", "R", "Lokhttp3/OkHttpClient;", "httpClient", "Lto1/e;", "S", "Lto1/e;", "secureApolloClientProvider", "T", "Lmd0/u40;", "U", "isBookingInSuspendedState", "setBookingInSuspendedState", "isBookingInSuspendedState$annotations", "V", "m4", "updateBookingState", "W", "a4", "paymentFormFlow", "X", "fopChangeStartTime", "Y", "Y3", "inputValueMapFlow", "T3", "errorMessageFlow", "Lkotlin/Function2;", "u0", "Lkotlin/jvm/functions/Function2;", "Z3", "()Lkotlin/jvm/functions/Function2;", "onValueChange", "v0", "o4", "updateErrorMessage", "w0", "getUpdateUIForSelectedFormOfPayment$checkout_productionRelease", "updateUIForSelectedFormOfPayment", "x0", "Lkotlin/jvm/functions/Function0;", "f4", "()Lkotlin/jvm/functions/Function0;", "resetInputValueAndErrorMap", "y0", "X3", "getSecureFieldValidationState", "Lkotlin/Function3;", "z0", "Lkotlin/jvm/functions/Function3;", "n4", "()Lkotlin/jvm/functions/Function3;", "updateErrorFieldsState", "", "A0", "W3", "getErrorFieldCount", "Lkotlin/ParameterName;", "name", "paymentFormField", "B0", "h4", "setFormFieldOrder", "C0", "R3", "clearFormFieldEntries", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: so1.m */
/* loaded from: classes18.dex */
public final class C69503m extends AbstractC4086d1 {

    /* renamed from: D0 */
    public static final int f278456D0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public Map<String, ValidationError> errorFieldMap;

    /* renamed from: A0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getErrorFieldCount;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public List<String> formFieldList;

    /* renamed from: B0, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> setFormFieldOrder;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public C0083j sharedUIMutationViewModel;

    /* renamed from: C0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> clearFormFieldEntries;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public InterfaceC74589u telemetryProvider;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _paymentFormLoadedState;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> paymentFormLoadedState;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PaymentInstrumentElement> _paymentSelectedFOP;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PaymentInstrumentElement> paymentSelectedFOP;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _paymentUIDataUpdatedPostMutationState;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> paymentUIDataUpdatedPostMutationState;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, String>> _inputValueMapState;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, String>> _inputValueErrorState;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<PaymentCheckoutElement.FopModule>> _paymentFormState;

    /* renamed from: O, reason: from kotlin metadata */
    public C57482a securePaymentFields;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> updatePaymentFormLoadedFlow;

    /* renamed from: Q, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final C73803e secureApolloClientProvider;

    /* renamed from: T, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: U, reason: from kotlin metadata */
    public boolean isBookingInSuspendedState;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> updateBookingState;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<PaymentCheckoutElement.FopModule>> paymentFormFlow;

    /* renamed from: X, reason: from kotlin metadata */
    public long fopChangeStartTime;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> inputValueMapFlow;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> errorMessageFlow;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C37643b updateFopUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C37642a submitPaymentFormUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C4135s0 savedStateHandle;

    /* renamed from: g, reason: from kotlin metadata */
    public List<PaymentCheckoutElement.FopModule> fopModuleData;

    /* renamed from: h, reason: from kotlin metadata */
    public String sessionId;

    /* renamed from: i, reason: from kotlin metadata */
    public String sessionToken;

    /* renamed from: j, reason: from kotlin metadata */
    public String tokenizeUrl;

    /* renamed from: k, reason: from kotlin metadata */
    public String accessToken;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isDynamicErrorUpdateEnabled;

    /* renamed from: m, reason: from kotlin metadata */
    public SecurePaymentModuleData securePaymentModuleData;

    /* renamed from: n, reason: from kotlin metadata */
    public FOPItemInput fopItemInput;

    /* renamed from: o, reason: from kotlin metadata */
    public String fopId;

    /* renamed from: p, reason: from kotlin metadata */
    public String paymentInstrumentType;

    /* renamed from: q, reason: from kotlin metadata */
    public String countryCode;

    /* renamed from: r, reason: from kotlin metadata */
    public String fopState;

    /* renamed from: s, reason: from kotlin metadata */
    public mp2 paymentMethod;

    /* renamed from: t, reason: from kotlin metadata */
    public PaymentConfigurationInfo configurationInfo;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public String trackingReloadReason;

    /* renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> onValueChange;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String trackingAgencySubtype;

    /* renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> updateErrorMessage;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean shouldHidePaymentFields;

    /* renamed from: w0, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<PaymentCheckoutElement.FopModule>, Unit> updateUIForSelectedFormOfPayment;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public String domainUrl;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resetInputValueAndErrorMap;

    /* renamed from: y, reason: from kotlin metadata */
    public String paymentBookingIdentifierId;

    /* renamed from: y0, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, String> getSecureFieldValidationState;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public String bookingIdentifierId;

    /* renamed from: z0, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* compiled from: PaymentSavedCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.standard.PaymentSavedCardViewModel$handlePaymentTokenizationResult$1", m123675f = "PaymentSavedCardViewModel.kt", m123676l = {925}, m123677m = "invokeSuspend")
    /* renamed from: so1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f278515d;

        /* renamed from: f */
        public final /* synthetic */ Map<String, Object> f278517f;

        /* renamed from: g */
        public final /* synthetic */ String f278518g;

        /* renamed from: h */
        public final /* synthetic */ String f278519h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f278520i;

        /* renamed from: j */
        public final /* synthetic */ PaymentInstrumentElement f278521j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f278522k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, Object> map, String str, String str2, xx1 xx1Var, PaymentInstrumentElement paymentInstrumentElement, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f278517f = map;
            this.f278518g = str;
            this.f278519h = str2;
            this.f278520i = xx1Var;
            this.f278521j = paymentInstrumentElement;
            this.f278522k = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C69503m.this.new a(this.f278517f, this.f278518g, this.f278519h, this.f278520i, this.f278521j, this.f278522k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f278515d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C69503m c69503m = C69503m.this;
                Map mapM123604x = C41077t.m123604x(this.f278517f);
                String str = this.f278518g;
                String str2 = this.f278519h;
                xx1 xx1Var = this.f278520i;
                PaymentInstrumentElement.StoredCardConfig storedCardConfig = this.f278521j.getStoredCardConfig();
                String storedPaymentInstrumentId = storedCardConfig != null ? storedCardConfig.getStoredPaymentInstrumentId() : null;
                Function0<Unit> function0 = this.f278522k;
                this.f278515d = 1;
                if (c69503m.m216984B4(mapM123604x, str, str2, xx1Var, true, storedPaymentInstrumentId, function0, this) == objM68194g) {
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

    /* compiled from: PaymentSavedCardViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.standard.PaymentSavedCardViewModel", m123675f = "PaymentSavedCardViewModel.kt", m123676l = {960, 1003}, m123677m = "performEdgeTokenizationAndPaymentMutationFlow")
    /* renamed from: so1.m$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f278523d;

        /* renamed from: e */
        public Object f278524e;

        /* renamed from: f */
        public Object f278525f;

        /* renamed from: g */
        public Object f278526g;

        /* renamed from: h */
        public Object f278527h;

        /* renamed from: i */
        public Object f278528i;

        /* renamed from: j */
        public boolean f278529j;

        /* renamed from: k */
        public /* synthetic */ Object f278530k;

        /* renamed from: m */
        public int f278532m;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f278530k = obj;
            this.f278532m |= Integer.MIN_VALUE;
            return C69503m.this.m216984B4(null, null, null, null, false, null, null, this);
        }
    }

    /* compiled from: PaymentSavedCardViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.standard.PaymentSavedCardViewModel", m123675f = "PaymentSavedCardViewModel.kt", m123676l = {864}, m123677m = "submitCreditCardForm")
    /* renamed from: so1.m$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f278533d;

        /* renamed from: e */
        public Object f278534e;

        /* renamed from: f */
        public Object f278535f;

        /* renamed from: g */
        public /* synthetic */ Object f278536g;

        /* renamed from: i */
        public int f278538i;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f278536g = obj;
            this.f278538i |= Integer.MIN_VALUE;
            return C69503m.this.m217003U4(null, null, null, null, null, this);
        }
    }

    /* compiled from: PaymentSavedCardViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.standard.PaymentSavedCardViewModel", m123675f = "PaymentSavedCardViewModel.kt", m123676l = {1045}, m123677m = "submitNonCreditCardForm")
    /* renamed from: so1.m$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f278539d;

        /* renamed from: e */
        public Object f278540e;

        /* renamed from: f */
        public Object f278541f;

        /* renamed from: g */
        public /* synthetic */ Object f278542g;

        /* renamed from: i */
        public int f278544i;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f278542g = obj;
            this.f278544i |= Integer.MIN_VALUE;
            return C69503m.this.m217006W4(null, null, null, null, this);
        }
    }

    /* compiled from: PaymentSavedCardViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: so1.m$e */
    public static final class e<T> implements InterfaceC5606j {

        /* renamed from: e */
        public final /* synthetic */ String f278546e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f278547f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f278548g;

        public e(String str, xx1 xx1Var, Function0<Unit> function0) {
            this.f278546e = str;
            this.f278547f = xx1Var;
            this.f278548g = function0;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<UpdatePaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                C69503m c69503m = C69503m.this;
                AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
                List<EGError> listM240754c = error.m240754c();
                if (listM240754c == null) {
                    listM240754c = C41063f.m123527n();
                }
                c69503m.m217038y4(listM240754c, error.getThrowable(), this.f278546e, this.f278547f, EnumC37258n1.f143142g);
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                C69503m.this.m217039z4(this.f278546e, this.f278547f);
                this.f278548g.invoke();
            } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: PaymentSavedCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.standard.PaymentSavedCardViewModel$updateSelectedFOPOption$1", m123675f = "PaymentSavedCardViewModel.kt", m123676l = {375}, m123677m = "invokeSuspend")
    /* renamed from: so1.m$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f278549d;

        /* renamed from: e */
        public /* synthetic */ Object f278550e;

        /* renamed from: g */
        public final /* synthetic */ PaymentInstrumentElement f278552g;

        /* renamed from: h */
        public final /* synthetic */ PaymentInstrumentElement f278553h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f278554i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f278555j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f278556k;

        /* compiled from: PaymentSavedCardViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lni/c$e;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.standard.PaymentSavedCardViewModel$updateSelectedFOPOption$1$1", m123675f = "PaymentSavedCardViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: so1.m$f$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends SelectPaymentMethodMutation.SelectPaymentMethod>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f278557d;

            /* renamed from: e */
            public /* synthetic */ Object f278558e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Boolean, Unit> f278559f;

            /* renamed from: g */
            public final /* synthetic */ C69503m f278560g;

            /* renamed from: h */
            public final /* synthetic */ PaymentInstrumentElement f278561h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f278562i;

            /* renamed from: j */
            public final /* synthetic */ xx1 f278563j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC84103o0 f278564k;

            /* renamed from: l */
            public final /* synthetic */ PaymentInstrumentElement f278565l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, C69503m c69503m, PaymentInstrumentElement paymentInstrumentElement, Function0<Unit> function0, xx1 xx1Var, InterfaceC84103o0 interfaceC84103o0, PaymentInstrumentElement paymentInstrumentElement2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f278559f = function1;
                this.f278560g = c69503m;
                this.f278561h = paymentInstrumentElement;
                this.f278562i = function0;
                this.f278563j = xx1Var;
                this.f278564k = interfaceC84103o0;
                this.f278565l = paymentInstrumentElement2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f278559f, this.f278560g, this.f278561h, this.f278562i, this.f278563j, this.f278564k, this.f278565l, continuation);
                aVar.f278558e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends SelectPaymentMethodMutation.SelectPaymentMethod> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws RequiredDataMissingInQueryException {
                SelectPaymentMethodMutation.PaymentCheckoutElement paymentCheckoutElement;
                PaymentCheckoutElement paymentCheckoutElement2;
                List listM123527n;
                C23268a.m68194g();
                if (this.f278557d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f278558e;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f278559f.invoke(Boxing.m123669a(false));
                    this.f278560g._paymentSelectedFOP.setValue(this.f278561h);
                    this.f278562i.invoke();
                    C69503m c69503m = this.f278560g;
                    xx1 xx1Var = this.f278563j;
                    AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
                    String message = error.getThrowable().getMessage();
                    if (message == null) {
                        message = "unknown_error";
                    }
                    List<EGError> listM240754c = error.m240754c();
                    if (listM240754c != null) {
                        List<EGError> list = listM240754c;
                        listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            listM123527n.add(((EGError) it.next()).getMessage());
                        }
                    } else {
                        listM123527n = null;
                    }
                    if (listM123527n == null) {
                        listM123527n = C41063f.m123527n();
                    }
                    c69503m.m217036w4(xx1Var, message, listM123527n);
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f278560g._paymentFormLoadedState.setValue(Boxing.m123669a(false));
                    this.f278559f.invoke(Boxing.m123669a(true));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SelectPaymentMethodMutation.SelectPaymentMethod selectPaymentMethod = (SelectPaymentMethodMutation.SelectPaymentMethod) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (selectPaymentMethod == null || (paymentCheckoutElement = selectPaymentMethod.getPaymentCheckoutElement()) == null || (paymentCheckoutElement2 = paymentCheckoutElement.getPaymentCheckoutElement()) == null) {
                        C69503m c69503m2 = this.f278560g;
                        PaymentInstrumentElement paymentInstrumentElement = this.f278561h;
                        Function0<Unit> function0 = this.f278562i;
                        xx1 xx1Var2 = this.f278563j;
                        c69503m2._paymentSelectedFOP.setValue(paymentInstrumentElement);
                        function0.invoke();
                        c69503m2.m217036w4(xx1Var2, "fop_update_null_data", C41063f.m123527n());
                    } else {
                        Function1<Boolean, Unit> function1 = this.f278559f;
                        C69503m c69503m3 = this.f278560g;
                        xx1 xx1Var3 = this.f278563j;
                        PaymentInstrumentElement paymentInstrumentElement2 = this.f278565l;
                        function1.invoke(Boxing.m123669a(false));
                        c69503m3.m217037x4(xx1Var3, paymentCheckoutElement2, paymentInstrumentElement2);
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(PaymentInstrumentElement paymentInstrumentElement, PaymentInstrumentElement paymentInstrumentElement2, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, xx1 xx1Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f278552g = paymentInstrumentElement;
            this.f278553h = paymentInstrumentElement2;
            this.f278554i = function1;
            this.f278555j = function0;
            this.f278556k = xx1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = C69503m.this.new f(this.f278552g, this.f278553h, this.f278554i, this.f278555j, this.f278556k, continuation);
            fVar.f278550e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f278549d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f278550e;
                C37643b c37643b = C69503m.this.updateFopUseCase;
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                InterfaceC5604i<AbstractC76863d<SelectPaymentMethodMutation.SelectPaymentMethod>> interfaceC5604iM112678a = c37643b.m112678a(new SelectPaymentMethodRequestInput(new PaymentCheckoutIdentifierInput(companion.m146518b(C69503m.this.sessionId), companion.m146518b(C69503m.this.sessionToken)), C41063f.m123530q(C69503m.this.m217004V3(this.f278552g, true), C69503m.this.m217004V3(this.f278553h, false))));
                a aVar = new a(this.f278554i, C69503m.this, this.f278553h, this.f278555j, this.f278556k, interfaceC84103o0, this.f278552g, null);
                this.f278549d = 1;
                if (C5608k.m25696k(interfaceC5604iM112678a, aVar, this) == objM68194g) {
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
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C69503m(@NotNull C37643b updateFopUseCase, @NotNull C37642a submitPaymentFormUseCase, @NotNull C4135s0 savedStateHandle) {
        Intrinsics.checkNotNullParameter(updateFopUseCase, "updateFopUseCase");
        Intrinsics.checkNotNullParameter(submitPaymentFormUseCase, "submitPaymentFormUseCase");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.updateFopUseCase = updateFopUseCase;
        this.submitPaymentFormUseCase = submitPaymentFormUseCase;
        this.savedStateHandle = savedStateHandle;
        this.tokenizeUrl = m217024j4();
        this.accessToken = m216993P3();
        this.trackingReloadReason = "load_reason_first_load";
        this.trackingAgencySubtype = "";
        this.domainUrl = "";
        this.bookingIdentifierId = "Uninitialized";
        this.errorFieldMap = new LinkedHashMap();
        this.formFieldList = new ArrayList();
        this.sharedUIMutationViewModel = C66892f0.m209686k();
        C33416e c33416e = C33416e.f126056a;
        this.signalProvider = c33416e.m99023f();
        this.telemetryProvider = c33416e.m99026i();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._paymentFormLoadedState = interfaceC5597e0M25784a;
        this.paymentFormLoadedState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<PaymentInstrumentElement> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._paymentSelectedFOP = interfaceC5597e0M25784a2;
        this.paymentSelectedFOP = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(Boolean.TRUE);
        this._paymentUIDataUpdatedPostMutationState = interfaceC5597e0M25784a3;
        this.paymentUIDataUpdatedPostMutationState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Map<String, String>> interfaceC5597e0M25784a4 = C5629u0.m25784a(C41077t.m123590j());
        this._inputValueMapState = interfaceC5597e0M25784a4;
        InterfaceC5597e0<Map<String, String>> interfaceC5597e0M25784a5 = C5629u0.m25784a(C41077t.m123590j());
        this._inputValueErrorState = interfaceC5597e0M25784a5;
        InterfaceC5597e0<List<PaymentCheckoutElement.FopModule>> interfaceC5597e0M25784a6 = C5629u0.m25784a(C41063f.m123527n());
        this._paymentFormState = interfaceC5597e0M25784a6;
        this.updatePaymentFormLoadedFlow = new Function1() { // from class: so1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69503m.m216968d5(this.f278447d, ((Boolean) obj).booleanValue());
            }
        };
        this.httpClient = InterfaceC74584p.a.m234658a(c33416e.m99024g(), null, 1, null);
        this.secureApolloClientProvider = new C73803e(c33416e.m99021d());
        this.updateBookingState = new Function1() { // from class: so1.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69503m.m216964Z4(this.f278449d, ((Boolean) obj).booleanValue());
            }
        };
        this.paymentFormFlow = C5608k.m25678b(interfaceC5597e0M25784a6);
        this.inputValueMapFlow = C5608k.m25678b(interfaceC5597e0M25784a4);
        this.errorMessageFlow = C5608k.m25678b(interfaceC5597e0M25784a5);
        this.onValueChange = new Function2() { // from class: so1.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C69503m.m216942A4(this.f278450d, (String) obj, (String) obj2);
            }
        };
        this.updateErrorMessage = new Function2() { // from class: so1.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C69503m.m216967b5(this.f278451d, (String) obj, (String) obj2);
            }
        };
        this.updateUIForSelectedFormOfPayment = new Function1() { // from class: so1.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69503m.m216970i5(this.f278452d, (List) obj);
            }
        };
        this.resetInputValueAndErrorMap = new Function0() { // from class: so1.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69503m.m216950F4(this.f278453d);
            }
        };
        this.getSecureFieldValidationState = new Function1() { // from class: so1.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69503m.m216969g4(this.f278454d, (String) obj);
            }
        };
        this.updateErrorFieldsState = new Function3() { // from class: so1.l
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C69503m.m216965a5(this.f278455d, (String) obj, (ValidationError) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.getErrorFieldCount = new Function0() { // from class: so1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C69503m.m216962S3(this.f278445d));
            }
        };
        this.setFormFieldOrder = new Function1() { // from class: so1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69503m.m216958K4(this.f278446d, (String) obj);
            }
        };
        this.clearFormFieldEntries = new Function0() { // from class: so1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69503m.m216960M3(this.f278448d);
            }
        };
    }

    /* renamed from: A4 */
    public static final Unit m216942A4(C69503m c69503m, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> mapM123589B = C41077t.m123589B(c69503m._inputValueMapState.getValue());
        mapM123589B.put(key, value);
        c69503m._inputValueMapState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: C4 */
    private final UpdatePaymentMethodMutationRequestInput m216945C4(FOPItemInput fopItemInput, String zipCode) throws ApiFailedException {
        List listM123518e;
        List listM123527n;
        ao2 entryUrn;
        if (fopItemInput == null || (listM123518e = C41062e.m123518e(fopItemInput)) == null) {
            throw new ApiFailedException("fopItems is null", EnumC37258n1.f143142g, null, 4, null);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        PaymentCheckoutIdentifierInput paymentCheckoutIdentifierInput = new PaymentCheckoutIdentifierInput(companion.m146518b(this.sessionId), companion.m146518b(this.sessionToken));
        if (zipCode == null || zipCode.length() == 0) {
            listM123527n = C41063f.m123527n();
        } else {
            PaymentConfigurationInfo paymentConfigurationInfo = this.configurationInfo;
            if (paymentConfigurationInfo == null || (entryUrn = paymentConfigurationInfo.getEntryUrn()) == null) {
                entryUrn = ao2.f187994m;
            }
            PaymentConfigurationInfo paymentConfigurationInfo2 = this.configurationInfo;
            String key = paymentConfigurationInfo2 != null ? paymentConfigurationInfo2.getKey() : null;
            if (key == null) {
                key = "";
            }
            listM123527n = C41062e.m123518e(new PaymentConfigurationItemInput(entryUrn, key, zipCode));
        }
        return new UpdatePaymentMethodMutationRequestInput(companion.m146518b(listM123527n), paymentCheckoutIdentifierInput, listM123518e);
    }

    /* renamed from: E4 */
    private final void m216948E4() {
        this.signalProvider.publish(new C37206a1("payment", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 0, this.bookingIdentifierId, 1, null)));
    }

    /* renamed from: F4 */
    public static final Unit m216950F4(C69503m c69503m) {
        C57482a c57482a = c69503m.securePaymentFields;
        if (c57482a != null) {
            c57482a.m179568r();
        }
        c69503m._inputValueMapState.mo25601h(C41077t.m123590j());
        c69503m._inputValueErrorState.mo25601h(C41077t.m123590j());
        return Unit.f159932a;
    }

    /* renamed from: I4 */
    public static /* synthetic */ void m216954I4(C69503m c69503m, PaymentModuleQuery.PaymentModule paymentModule, int i14, Object obj) throws RequiredDataMissingInQueryException {
        if ((i14 & 1) != 0) {
            paymentModule = null;
        }
        c69503m.m216987H4(paymentModule);
    }

    /* renamed from: J4 */
    private final void m216956J4() throws RequiredDataMissingInQueryException {
        PaymentInstrumentElement value = this.paymentSelectedFOP.getValue();
        if (value != null) {
            this.fopId = value.getFopId();
            this.fopState = lq2.f195178k.getRawValue();
            this.paymentMethod = value.getPaymentMethod();
            String paymentInstrumentType = value.getPaymentInstrumentType();
            if (paymentInstrumentType == null) {
                throw new RequiredDataMissingInQueryException("paymentInstrumentType is null");
            }
            this.paymentInstrumentType = paymentInstrumentType;
        }
    }

    /* renamed from: K4 */
    public static final Unit m216958K4(C69503m c69503m, String paymentFormFields) {
        Intrinsics.checkNotNullParameter(paymentFormFields, "paymentFormFields");
        c69503m.formFieldList.add(paymentFormFields);
        return Unit.f159932a;
    }

    /* renamed from: M3 */
    public static final Unit m216960M3(C69503m c69503m) {
        c69503m.errorFieldMap.clear();
        c69503m.formFieldList.clear();
        return Unit.f159932a;
    }

    /* renamed from: N3 */
    private final Map<String, String> m216961N3(PaymentInstrumentElement selectedFop) {
        String fopId;
        String elementId;
        String rawValue;
        String viewType;
        lq2 state;
        String str = "null";
        if (selectedFop == null || (fopId = selectedFop.getFopId()) == null) {
            fopId = "null";
        }
        Pair pairM122991a = TuplesKt.m122991a("fopId", fopId);
        if (selectedFop == null || (elementId = selectedFop.getElementId()) == null) {
            elementId = "null";
        }
        Pair pairM122991a2 = TuplesKt.m122991a("elementId", elementId);
        if (selectedFop == null || (state = selectedFop.getState()) == null || (rawValue = state.getRawValue()) == null) {
            rawValue = "null";
        }
        Pair pairM122991a3 = TuplesKt.m122991a("state", rawValue);
        if (selectedFop != null && (viewType = selectedFop.getViewType()) != null) {
            str = viewType;
        }
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("viewType", str));
    }

    /* renamed from: S3 */
    public static final int m216962S3(C69503m c69503m) {
        Map<String, ValidationError> map = c69503m.errorFieldMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ValidationError> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.size();
    }

    /* renamed from: V4 */
    public static final Unit m216963V4(C69503m c69503m, Map map, String str, PaymentInstrumentElement paymentInstrumentElement, xx1 xx1Var, Function0 function0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        c69503m.m217033t4(result, map, str, paymentInstrumentElement, xx1Var, function0);
        return Unit.f159932a;
    }

    /* renamed from: Z4 */
    public static final Unit m216964Z4(C69503m c69503m, boolean z14) {
        c69503m.isBookingInSuspendedState = z14;
        return Unit.f159932a;
    }

    /* renamed from: a5 */
    public static final Unit m216965a5(C69503m c69503m, String fieldName, ValidationError validationError, boolean z14) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        System.out.println((Object) ("validation " + validationError));
        c69503m.errorFieldMap.put(fieldName, validationError);
        if (z14 && c69503m.isDynamicErrorUpdateEnabled) {
            c69503m.signalProvider.publish(new C37206a1("payment", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, c69503m.getErrorFieldCount.invoke(), c69503m.bookingIdentifierId, 1, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: b4 */
    private final Map<String, Object> m216966b4(boolean isSavedCard, String paymentInstrumentType, String zipCodeSavedCard) throws MissingUserInputException {
        String strValueOf;
        String str = this._inputValueMapState.getValue().get("customer_address_postal_code");
        if (str == null) {
            str = zipCodeSavedCard;
        }
        String str2 = null;
        if (isSavedCard) {
            String str3 = this.countryCode;
            if (str3 == null) {
                Intrinsics.m123828w("countryCode");
            } else {
                str2 = str3;
            }
            Pair pairM122991a = TuplesKt.m122991a("customer_address_country_code", str2);
            if (paymentInstrumentType == null) {
                throw new MissingUserInputException("payment_instrument_type is null");
            }
            Pair pairM122991a2 = TuplesKt.m122991a("payment_instrument_type", paymentInstrumentType);
            if (str != null) {
                return C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("customer_address_postal_code", str));
            }
            throw new MissingUserInputException("customer_address_postal_code is null, FOP Saved Card");
        }
        List listSplit$default = StringsKt.split$default(StringsKt.m130352t1(this._inputValueMapState.getValue().getOrDefault("customer_name", "")).toString(), new String[]{" "}, false, 0, 6, null);
        String str4 = listSplit$default.size() > 1 ? (String) CollectionsKt.m123304G0(listSplit$default) : "";
        String string = StringsKt.m130356v1(CollectionsKt.m123302E0(listSplit$default, " ", null, null, listSplit$default.size() - 1, "", null, 38, null)).toString();
        if (string.length() == 0) {
            throw new MissingUserInputException("customer_first_name is null");
        }
        if (str4.length() == 0) {
            throw new MissingUserInputException("customer_last_name is null");
        }
        String str5 = this._inputValueMapState.getValue().get("payment_expiration_date");
        if (str5 == null) {
            throw new MissingUserInputException("payment_expiration_date is null");
        }
        List listSplit$default2 = StringsKt.split$default(str5, new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null);
        if (listSplit$default2.size() != 2) {
            throw new MissingUserInputException("Invalid expiration date format");
        }
        Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default2.get(1));
        if (intOrNull == null) {
            throw new MissingUserInputException("Invalid expiration year");
        }
        int iIntValue = intOrNull.intValue();
        Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default2.get(0));
        if (intOrNull2 == null) {
            throw new MissingUserInputException("Invalid expiration month");
        }
        if (iIntValue < 100) {
            strValueOf = "20" + iIntValue;
        } else {
            strValueOf = String.valueOf(iIntValue);
        }
        Pair pairM122991a3 = TuplesKt.m122991a("customer_first_name", string);
        Pair pairM122991a4 = TuplesKt.m122991a("customer_last_name", str4);
        String str6 = this.countryCode;
        if (str6 == null) {
            Intrinsics.m123828w("countryCode");
        } else {
            str2 = str6;
        }
        Pair pairM122991a5 = TuplesKt.m122991a("customer_address_country_code", str2);
        if (paymentInstrumentType == null) {
            throw new MissingUserInputException("payment_instrument_type is null");
        }
        Pair pairM122991a6 = TuplesKt.m122991a("payment_instrument_type", paymentInstrumentType);
        if (str != null) {
            return C41077t.m123594n(pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, TuplesKt.m122991a("customer_address_postal_code", str), TuplesKt.m122991a("card_expiration_year", strValueOf), TuplesKt.m122991a("card_expiration_month", intOrNull2));
        }
        throw new MissingUserInputException("customer_address_postal_code is null, FOP New Card");
    }

    /* renamed from: b5 */
    public static final Unit m216967b5(C69503m c69503m, String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> mapM123589B = C41077t.m123589B(c69503m._inputValueErrorState.getValue());
        if (str == null) {
            mapM123589B.remove(key);
        } else {
            mapM123589B.put(key, str);
        }
        c69503m._inputValueErrorState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: d5 */
    public static final Unit m216968d5(C69503m c69503m, boolean z14) {
        c69503m._paymentFormLoadedState.mo25601h(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: g4 */
    public static final String m216969g4(C69503m c69503m, String fieldName) {
        C57482a c57482a;
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (Intrinsics.m123810e(fieldName, "payment_cvv_code")) {
            C57482a c57482a2 = c69503m.securePaymentFields;
            if (c57482a2 != null) {
                return c57482a2.m179572v();
            }
            return null;
        }
        if (!Intrinsics.m123810e(fieldName, "payment_credit_card") || (c57482a = c69503m.securePaymentFields) == null) {
            return null;
        }
        return c57482a.m179570t();
    }

    /* renamed from: i5 */
    public static final Unit m216970i5(C69503m c69503m, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c69503m._paymentFormState.mo25601h(it);
        return Unit.f159932a;
    }

    /* renamed from: q4 */
    private final UpdatePaymentMethodMutationRequestInput m216974q4(PaymentMethodConfigurationInput paymentMethodConfigurationInput, Map<String, ? extends Object> nonPCIData) throws ApiFailedException {
        mp2 mp2Var = this.paymentMethod;
        if (mp2Var == null) {
            throw new ApiFailedException("paymentMethod is null", EnumC37258n1.f143142g, null, 4, null);
        }
        String str = this.fopState;
        if (str == null) {
            throw new ApiFailedException("fopItemInput.state is null", EnumC37258n1.f143142g, null, 4, null);
        }
        String str2 = this.fopId;
        if (str2 == null) {
            throw new ApiFailedException("fopItemInput.id is null", EnumC37258n1.f143142g, null, 4, null);
        }
        FOPItemInput fOPItemInput = new FOPItemInput(str2, null, mp2Var, AbstractC46506w0.INSTANCE.m146518b(paymentMethodConfigurationInput), str, null, 34, null);
        this.fopItemInput = fOPItemInput;
        return m216945C4(fOPItemInput, (String) nonPCIData.get("customer_address_postal_code"));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(1:(5:13|75|14|70|71)(2:18|19))(4:20|77|21|22))(3:25|74|(5:27|(1:29)(1:30)|31|(1:34)|60)(13:39|40|(1:42)(1:43)|44|45|79|46|(1:48)(1:51)|(1:55)(1:54)|56|57|72|58))|35|79|46|(0)(0)|(5:55|56|57|72|58)(0)|70|71|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018d, code lost:
    
        if (r31.m217017e5(r32, r33, r0, r13, r9) != r2) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128 A[Catch: Exception -> 0x012d, TryCatch #4 {Exception -> 0x012d, blocks: (B:46:0x010a, B:48:0x0128, B:54:0x0137, B:56:0x0144, B:55:0x0140, B:51:0x012f), top: B:79:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f A[Catch: Exception -> 0x012d, TryCatch #4 {Exception -> 0x012d, blocks: (B:46:0x010a, B:48:0x0128, B:54:0x0137, B:56:0x0144, B:55:0x0140, B:51:0x012f), top: B:79:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0140 A[Catch: Exception -> 0x012d, TryCatch #4 {Exception -> 0x012d, blocks: (B:46:0x010a, B:48:0x0128, B:54:0x0137, B:56:0x0144, B:55:0x0140, B:51:0x012f), top: B:79:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: B4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m216984B4(java.util.Map<java.lang.String, ? extends java.lang.Object> r32, java.lang.String r33, java.lang.String r34, md0.xx1 r35, boolean r36, java.lang.String r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, kotlin.coroutines.Continuation<? super kotlin.Unit> r39) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.C69503m.m216984B4(java.util.Map, java.lang.String, java.lang.String, md0.xx1, boolean, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: D4 */
    public final void m216985D4() throws RequiredDataMissingInQueryException {
        m216956J4();
        m216954I4(this, null, 1, null);
    }

    /* renamed from: G4 */
    public final void m216986G4(String accessToken) {
        this.savedStateHandle.m18777l("Access-Token", accessToken);
    }

    /* renamed from: H4 */
    public final void m216987H4(PaymentModuleQuery.PaymentModule data) throws RequiredDataMissingInQueryException {
        String viewType;
        List<PaymentEvenColumnsField.Component> listM188071a;
        PaymentCommonField paymentCommonField;
        StoredInstrumentBillingZipCodeField storedInstrumentBillingZipCodeField;
        StoredInstrumentBillingZipCodeField.ConfigurationInfo configurationInfo;
        PaymentConfigurationInfo paymentConfigurationInfo;
        List<PaymentEvenColumnsField.Component> listM188071a2;
        PaymentCommonField paymentCommonField2;
        PaymentCardDetailsBillingZipCodeField paymentCardDetailsBillingZipCodeField;
        PaymentCardDetailsBillingZipCodeField.ConfigurationInfo configurationInfo2;
        PaymentConfigurationInfo paymentConfigurationInfo2;
        List<PaymentCheckoutElement.FopModule> value = this.paymentFormFlow.getValue();
        PaymentInstrumentElement value2 = this.paymentSelectedFOP.getValue();
        if (value2 == null || (viewType = value2.getViewType()) == null) {
            viewType = "";
        }
        PaymentInstrumentView paymentInstrumentViewM232819i = C73804f.m232819i(value, viewType);
        if (paymentInstrumentViewM232819i == null) {
            throw new RequiredDataMissingInQueryException("paymentInstrumentView is null, " + this.paymentSelectedFOP.getValue());
        }
        List<PaymentInstrumentView.Component> listM187667a = paymentInstrumentViewM232819i.m187667a();
        if (listM187667a != null) {
            for (PaymentInstrumentView.Component component : listM187667a) {
                PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationField = component.getPaymentCardDetailsTokenizationField();
                Object obj = null;
                if (paymentCardDetailsTokenizationField != null) {
                    this.accessToken = paymentCardDetailsTokenizationField.getAccessTokenForCardTokenization();
                    this.tokenizeUrl = paymentCardDetailsTokenizationField.getCardTokenizationServiceURI();
                    if (!Intrinsics.m123810e(this.accessToken, m216993P3()) || !Intrinsics.m123810e(this.tokenizeUrl, m217024j4())) {
                        String str = this.accessToken;
                        String str2 = this.tokenizeUrl;
                        ContextInput contextInput = this.contextInput;
                        if (contextInput == null) {
                            Intrinsics.m123828w("contextInput");
                            contextInput = null;
                        }
                        m217019f5(str2, str, data, contextInput);
                    }
                }
                PaymentInstrumentElement value3 = this.paymentSelectedFOP.getValue();
                if (value3 != null ? Intrinsics.m123810e(value3.getIsStoredCard(), Boolean.TRUE) : false) {
                    PaymentEvenColumnsField paymentEvenColumnsField = component.getPaymentEvenColumnsField();
                    if (paymentEvenColumnsField != null && (listM188071a = paymentEvenColumnsField.m188071a()) != null) {
                        Iterator<T> it = listM188071a.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((PaymentEvenColumnsField.Component) next).getPaymentCommonField().getStoredInstrumentBillingZipCodeField() != null) {
                                obj = next;
                                break;
                            }
                        }
                        PaymentEvenColumnsField.Component component2 = (PaymentEvenColumnsField.Component) obj;
                        if (component2 != null && (paymentCommonField = component2.getPaymentCommonField()) != null && (storedInstrumentBillingZipCodeField = paymentCommonField.getStoredInstrumentBillingZipCodeField()) != null && (configurationInfo = storedInstrumentBillingZipCodeField.getConfigurationInfo()) != null && (paymentConfigurationInfo = configurationInfo.getPaymentConfigurationInfo()) != null) {
                            this.configurationInfo = paymentConfigurationInfo;
                        }
                    }
                } else {
                    PaymentEvenColumnsField paymentEvenColumnsField2 = component.getPaymentEvenColumnsField();
                    if (paymentEvenColumnsField2 != null && (listM188071a2 = paymentEvenColumnsField2.m188071a()) != null) {
                        Iterator<T> it4 = listM188071a2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            Object next2 = it4.next();
                            if (((PaymentEvenColumnsField.Component) next2).getPaymentCommonField().getPaymentCardDetailsBillingZipCodeField() != null) {
                                obj = next2;
                                break;
                            }
                        }
                        PaymentEvenColumnsField.Component component3 = (PaymentEvenColumnsField.Component) obj;
                        if (component3 != null && (paymentCommonField2 = component3.getPaymentCommonField()) != null && (paymentCardDetailsBillingZipCodeField = paymentCommonField2.getPaymentCardDetailsBillingZipCodeField()) != null && (configurationInfo2 = paymentCardDetailsBillingZipCodeField.getConfigurationInfo()) != null && (paymentConfigurationInfo2 = configurationInfo2.getPaymentConfigurationInfo()) != null) {
                            this.configurationInfo = paymentConfigurationInfo2;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: L4 */
    public final void m216988L4(@NotNull String checkoutSessionId, @NotNull String checkoutToken, @NotNull xx1 lineOfBusiness, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(checkoutToken, "checkoutToken");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.sessionId = checkoutSessionId;
        this.sessionToken = checkoutToken;
        C37256n.f143137a.m111428d(telemetryProvider, new SessionTokenUpdated("payment", null, null, checkoutSessionId, lineOfBusiness, checkoutToken, 6, null));
    }

    /* renamed from: M4 */
    public final void m216989M4(@NotNull PaymentModuleQuery.PaymentModule data, @NotNull String sessionId, @NotNull ContextInput contextInput, boolean isDynamicErrorUpdateEnabled, @NotNull Function1<? super String, Unit> openWebView, @NotNull String domainUrl, @NotNull InterfaceC74589u telemetryProvider) {
        Object next;
        PaymentPaypalDetails paymentPaypalDetails;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(openWebView, "openWebView");
        Intrinsics.checkNotNullParameter(domainUrl, "domainUrl");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.telemetryProvider = telemetryProvider;
        this.contextInput = contextInput;
        List<PaymentModuleQuery.Component> listM171665b = data.m171665b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM171665b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PaymentCheckoutElement paymentCheckoutElement = ((PaymentModuleQuery.Component) it.next()).getPaymentCheckoutElement();
            List<PaymentCheckoutElement.FopModule> listM188023a = paymentCheckoutElement != null ? paymentCheckoutElement.m188023a() : null;
            if (listM188023a == null) {
                listM188023a = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, listM188023a);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            PaymentFopModuleDetail paymentFopModuleDetail = ((PaymentCheckoutElement.FopModule) it4.next()).getPaymentFopModuleDetail();
            List<PaymentFopModuleDetail.FopSpecificDetail> listM187661a = paymentFopModuleDetail != null ? paymentFopModuleDetail.m187661a() : null;
            if (listM187661a == null) {
                listM187661a = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList2, listM187661a);
        }
        Iterator it5 = arrayList2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            PaymentPaypalDetails paymentPaypalDetails2 = ((PaymentFopModuleDetail.FopSpecificDetail) next).getPaymentPaypalDetails();
            if ((paymentPaypalDetails2 != null ? paymentPaypalDetails2.getRedirectUrl() : null) != null) {
                break;
            }
        }
        PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetail = (PaymentFopModuleDetail.FopSpecificDetail) next;
        String redirectUrl = (fopSpecificDetail == null || (paymentPaypalDetails = fopSpecificDetail.getPaymentPaypalDetails()) == null) ? null : paymentPaypalDetails.getRedirectUrl();
        if (this.isBookingInSuspendedState) {
            if (redirectUrl != null) {
                openWebView.invoke(redirectUrl);
            } else {
                this.signalProvider.publish(new C37208b("payment", new AbandonBookingPayload(true)));
            }
            this.isBookingInSuspendedState = false;
        }
        this.isDynamicErrorUpdateEnabled = isDynamicErrorUpdateEnabled;
        for (PaymentModuleQuery.Component component : data.m171665b()) {
            PaymentCheckoutElement paymentCheckoutElement2 = component.getPaymentCheckoutElement();
            if ((paymentCheckoutElement2 != null ? paymentCheckoutElement2.m188023a() : null) != null) {
                this.fopModuleData = component.getPaymentCheckoutElement().m188023a();
                PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
                this._paymentSelectedFOP.setValue(C73804f.m232817g(component.getPaymentCheckoutElement().m188023a()));
                PaymentInstrumentElement value2 = this._paymentSelectedFOP.getValue();
                if (!Intrinsics.m123810e(value2 != null ? value2.getElementId() : null, value != null ? value.getElementId() : null)) {
                    this.resetInputValueAndErrorMap.invoke();
                    m216948E4();
                }
                this.updateUIForSelectedFormOfPayment.invoke(component.getPaymentCheckoutElement().m188023a());
            }
        }
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        PaymentInstrumentElement value3 = this._paymentSelectedFOP.getValue();
        interfaceC77835d.publish(new C37262p("payment", new CheckoutPlatformUpdateData(value3 != null ? value3.getPaymentMethodUrn() : null, false, false, 6, null)));
        m216990N4(data, sessionId);
        this.domainUrl = domainUrl;
    }

    /* renamed from: N4 */
    public final void m216990N4(PaymentModuleQuery.PaymentModule data, String sessionId) {
        try {
            this.sessionId = sessionId;
            m216956J4();
            m216987H4(data);
            this.countryCode = data.getMetaData().getPaymentModuleMetaData().getCountryCode();
        } catch (Exception e14) {
            C62774z0.m195546b(e14, sessionId, this.telemetryProvider, this.signalProvider, null, null, "payment", this.bookingIdentifierId, 48, null);
        }
    }

    /* renamed from: O3 */
    public final PaymentMethodConfigurationInput m216991O3() {
        if (this.paymentMethod != mp2.f195874o) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PaymentMethodConfigurationInput(null, null, null, null, null, null, null, null, null, companion.m146518b(new PaymentPayPalConfigurationInput(companion.m146518b(this.domainUrl))), null, null, null, 7679, null);
    }

    /* renamed from: O4 */
    public final void m216992O4(String sessionId, String checkoutToken, ContextInput contextInput) throws RequiredDataMissingInQueryException {
        EnumC85269p0 enumC85269p0M232781C;
        try {
            if (sessionId == null) {
                throw new RequiredDataMissingInQueryException("checkoutSessionId is null");
            }
            if (checkoutToken == null) {
                throw new RequiredDataMissingInQueryException("checkoutToken is null");
            }
            String str = this.fopId;
            if (str == null) {
                throw new RequiredDataMissingInQueryException("fopId is null");
            }
            String str2 = this.fopState;
            if (str2 == null) {
                throw new RequiredDataMissingInQueryException("fopState is null");
            }
            mp2 mp2Var = this.paymentMethod;
            if (mp2Var == null || (enumC85269p0M232781C = C73802d.m232781C(mp2Var)) == null) {
                throw new RequiredDataMissingInQueryException("paymentMethod is null");
            }
            yd0.ContextInput contextInputM232806w = C73802d.m232806w(contextInput);
            String str3 = this.tokenizeUrl;
            if (str3 == null) {
                throw new RequiredDataMissingInQueryException("tokenizeUrl is null");
            }
            String str4 = this.accessToken;
            if (str4 == null) {
                throw new RequiredDataMissingInQueryException("accessToken is null");
            }
            this.securePaymentModuleData = new SecurePaymentModuleData(contextInputM232806w, sessionId, checkoutToken, str, enumC85269p0M232781C, str2, str4, str3);
        } catch (Exception e14) {
            C62774z0.m195546b(e14, sessionId, this.telemetryProvider, this.signalProvider, null, null, "payment", this.bookingIdentifierId, 48, null);
        }
    }

    /* renamed from: P3 */
    public final String m216993P3() {
        return (String) this.savedStateHandle.m18773g("Access-Token");
    }

    /* renamed from: P4 */
    public final void m216994P4(boolean z14) {
        this.shouldHidePaymentFields = z14;
    }

    @NotNull
    /* renamed from: Q3, reason: from getter */
    public final String getBookingIdentifierId() {
        return this.bookingIdentifierId;
    }

    /* renamed from: Q4 */
    public final void m216996Q4(String tokenizeUrl) {
        this.savedStateHandle.m18777l("tokenize_url", tokenizeUrl);
    }

    @NotNull
    /* renamed from: R3 */
    public final Function0<Unit> m216997R3() {
        return this.clearFormFieldEntries;
    }

    /* renamed from: R4 */
    public final void m216998R4(String cause) {
        if (cause != null) {
            this.trackingReloadReason = cause;
        }
    }

    /* renamed from: S4 */
    public final boolean m216999S4() {
        return this.paymentMethod == mp2.f195867h;
    }

    @NotNull
    /* renamed from: T3 */
    public final InterfaceC5625s0<Map<String, String>> m217000T3() {
        return this.errorMessageFlow;
    }

    /* renamed from: T4 */
    public final void m217001T4() {
        this.signalProvider.publish(new C37281v0("affirm_modal", new UpdateSignalPayload(null, EnumC37258n1.f143143h, null, null, null, this.bookingIdentifierId, 29, null)));
    }

    /* renamed from: U3 */
    public final ValidationError m217002U3() {
        Iterator<T> it = this.formFieldList.iterator();
        while (it.hasNext()) {
            ValidationError validationError = this.errorFieldMap.get((String) it.next());
            if (validationError != null) {
                return validationError;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: U4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m217003U4(md0.ContextInput r25, final p513pi.PaymentInstrumentElement r26, java.lang.String r27, final md0.xx1 r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.C69503m.m217003U4(md0.u40, pi.t3, java.lang.String, md0.xx1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: V3 */
    public final FOPItemInput m217004V3(@NotNull PaymentInstrumentElement paymentInstrument, boolean isSelected) {
        String storedPaymentInstrumentId;
        Intrinsics.checkNotNullParameter(paymentInstrument, "paymentInstrument");
        String fopId = paymentInstrument.getFopId();
        mp2 paymentMethod = paymentInstrument.getPaymentMethod();
        if (paymentMethod == null) {
            paymentMethod = mp2.f195869j;
        }
        mp2 mp2Var = paymentMethod;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        PaymentInstrumentElement.StoredCardConfig storedCardConfig = paymentInstrument.getStoredCardConfig();
        if (storedCardConfig == null || (storedPaymentInstrumentId = storedCardConfig.getStoredPaymentInstrumentId()) == null) {
            storedPaymentInstrumentId = "";
        }
        return new FOPItemInput(fopId, null, mp2Var, companion.m146518b(new PaymentMethodConfigurationInput(null, null, null, null, null, null, null, null, null, null, null, companion.m146518b(new StoredCardInstrumentInput(aVarM146517a, companion.m146518b(storedPaymentInstrumentId))), null, 6143, null)), isSelected ? lq2.f195178k.getRawValue() : lq2.f195179l.getRawValue(), null, 34, null);
    }

    @NotNull
    /* renamed from: W3 */
    public final Function0<Integer> m217005W3() {
        return this.getErrorFieldCount;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: W4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m217006W4(md0.PaymentMethodConfigurationInput r10, java.lang.String r11, md0.xx1 r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof so1.C69503m.d
            if (r0 == 0) goto L14
            r0 = r14
            so1.m$d r0 = (so1.C69503m.d) r0
            int r1 = r0.f278544i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f278544i = r1
        L12:
            r14 = r0
            goto L1a
        L14:
            so1.m$d r0 = new so1.m$d
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r0 = r14.f278542g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r14.f278544i
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r9 = r14.f278541f
            r12 = r9
            md0.xx1 r12 = (md0.xx1) r12
            java.lang.Object r9 = r14.f278540e
            r11 = r9
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r9 = r14.f278539d
            so1.m r9 = (so1.C69503m) r9
            kotlin.ResultKt.m122984b(r0)     // Catch: java.lang.Exception -> L39
            goto L7e
        L39:
            r0 = move-exception
            r10 = r0
            r1 = r11
            r4 = r12
            goto L6d
        L3e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L46:
            kotlin.ResultKt.m122984b(r0)
            java.util.Map r0 = kotlin.collections.C41077t.m123590j()     // Catch: java.lang.Exception -> L69
            md0.cz4 r10 = r9.m216974q4(r10, r0)     // Catch: java.lang.Exception -> L69
            r14.f278539d = r9     // Catch: java.lang.Exception -> L69
            r14.f278540e = r11     // Catch: java.lang.Exception -> L69
            r14.f278541f = r12     // Catch: java.lang.Exception -> L69
            r14.f278544i = r3     // Catch: java.lang.Exception -> L69
            r8 = r12
            r12 = r10
            r10 = r11
            r11 = r8
            java.lang.Object r9 = r9.m217017e5(r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L64
            if (r9 != r1) goto L7e
            return r1
        L64:
            r0 = move-exception
        L65:
            r12 = r0
            r1 = r10
            r4 = r11
            goto L6d
        L69:
            r0 = move-exception
            r10 = r11
            r11 = r12
            goto L65
        L6d:
            vj0.d r3 = r9.signalProvider
            tz2.u r2 = r9.telemetryProvider
            jm1.n1 r10 = jm1.EnumC37258n1.f143142g
            java.lang.String r5 = r10.toString()
            java.lang.String r7 = r9.bookingIdentifierId
            java.lang.String r6 = "payment"
            qo1.C62774z0.m195545a(r0, r1, r2, r3, r4, r5, r6, r7)
        L7e:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.C69503m.m217006W4(md0.kp2, java.lang.String, md0.xx1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: X3 */
    public final Function1<String, String> m217007X3() {
        return this.getSecureFieldValidationState;
    }

    /* renamed from: X4 */
    public final Object m217008X4(@NotNull ContextInput contextInput, @NotNull String str, @NotNull xx1 xx1Var, PaymentMethodConfigurationInput paymentMethodConfigurationInput, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        if (Intrinsics.m123810e(this.paymentBookingIdentifierId, this.bookingIdentifierId)) {
            C37256n.m111425c(C37256n.f143137a, this.telemetryProvider, new BreadCrumbLogEvent("payment", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("submitPaymentForm", this.bookingIdentifierId)), 4, null), null, 4, null);
            return Unit.f159932a;
        }
        this.paymentBookingIdentifierId = this.bookingIdentifierId;
        this.moduleUpdateStartTime = System.currentTimeMillis();
        PaymentInstrumentElement value = this.paymentSelectedFOP.getValue();
        C37256n c37256n = C37256n.f143137a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        EnumC37258n1 enumC37258n1 = EnumC37258n1.f143142g;
        c37256n.m111428d(interfaceC74589u, new ModuleUpdateInitiatedEvent("payment", enumC37258n1.toString(), null, str, xx1Var, m216961N3(value), null, 68, null));
        C37288x1.m111477a(this.signalProvider, "payment", new UpdateSignalPayload(null, enumC37258n1, null, null, m216961N3(value), this.bookingIdentifierId, 13, null));
        if (paymentMethodConfigurationInput != null) {
            Object objM217006W4 = m217006W4(paymentMethodConfigurationInput, str, xx1Var, function0, continuation);
            return objM217006W4 == C23268a.m68194g() ? objM217006W4 : Unit.f159932a;
        }
        Object objM217003U4 = m217003U4(contextInput, value, str, xx1Var, function0, continuation);
        return objM217003U4 == C23268a.m68194g() ? objM217003U4 : Unit.f159932a;
    }

    @NotNull
    /* renamed from: Y3 */
    public final InterfaceC5625s0<Map<String, String>> m217009Y3() {
        return this.inputValueMapFlow;
    }

    /* renamed from: Y4 */
    public final boolean m217010Y4(@NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        if (Intrinsics.m123810e(this.bookingIdentifierId, bookingIdentifier)) {
            return false;
        }
        this.bookingIdentifierId = bookingIdentifier;
        return true;
    }

    @NotNull
    /* renamed from: Z3 */
    public final Function2<String, String, Unit> m217011Z3() {
        return this.onValueChange;
    }

    @NotNull
    /* renamed from: a4 */
    public final InterfaceC5625s0<List<PaymentCheckoutElement.FopModule>> m217012a4() {
        return this.paymentFormFlow;
    }

    @NotNull
    /* renamed from: c4 */
    public final InterfaceC5625s0<Boolean> m217013c4() {
        return this.paymentFormLoadedState;
    }

    /* renamed from: c5 */
    public final void m217014c5(@NotNull AbstractC76863d<PaymentModuleQuery.Data> result) {
        PaymentModuleQuery.PaymentModule paymentModule;
        PaymentModuleQuery.MetaData metaData;
        PaymentModuleMetaData paymentModuleMetaData;
        PaymentModuleMetaData.PaymentParameters paymentParameters;
        PaymentMetaInfoParameters paymentMetaInfoParameters;
        Intrinsics.checkNotNullParameter(result, "result");
        PaymentModuleQuery.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a == null || (paymentModule = dataMo240752a.getPaymentModule()) == null || (metaData = paymentModule.getMetaData()) == null || (paymentModuleMetaData = metaData.getPaymentModuleMetaData()) == null || (paymentParameters = paymentModuleMetaData.getPaymentParameters()) == null || (paymentMetaInfoParameters = paymentParameters.getPaymentMetaInfoParameters()) == null) {
            return;
        }
        this.trackingAgencySubtype = paymentMetaInfoParameters.getPaymentPayType() == xp2.f206256g ? paymentMetaInfoParameters.getCardOnFile() ? paymentMetaInfoParameters.getInsuranceDueNow() ? "card_on_file_plus_insurance" : "card_on_file" : "no_cc" : "";
    }

    @NotNull
    /* renamed from: d4 */
    public final InterfaceC5625s0<PaymentInstrumentElement> m217015d4() {
        return this.paymentSelectedFOP;
    }

    @NotNull
    /* renamed from: e4 */
    public final InterfaceC5625s0<Boolean> m217016e4() {
        return this.paymentUIDataUpdatedPostMutationState;
    }

    /* renamed from: e5 */
    public final Object m217017e5(String str, xx1 xx1Var, UpdatePaymentMethodMutationRequestInput updatePaymentMethodMutationRequestInput, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        C37256n.f143137a.m111428d(this.telemetryProvider, new ModuleNetworkEvent("payment", EnumC37258n1.f143142g.toString(), EnumC37261o1.f143154d, null, str, xx1Var, null, null, 200, null));
        Object objCollect = this.submitPaymentFormUseCase.m112677a(updatePaymentMethodMutationRequestInput).collect(new e(str, xx1Var, function0), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    @NotNull
    /* renamed from: f4 */
    public final Function0<Unit> m217018f4() {
        return this.resetInputValueAndErrorMap;
    }

    /* renamed from: f5 */
    public final void m217019f5(String tokenizeUrl, String accessToken, PaymentModuleQuery.PaymentModule data, ContextInput contextInput) throws RequiredDataMissingInQueryException {
        String sessionId;
        String sessionToken;
        PaymentModuleQuery.CheckoutIdentifier checkoutIdentifier;
        PaymentCheckoutIdentifier paymentCheckoutIdentifier;
        PaymentModuleQuery.CheckoutIdentifier checkoutIdentifier2;
        PaymentCheckoutIdentifier paymentCheckoutIdentifier2;
        m216996Q4(tokenizeUrl);
        m216986G4(accessToken);
        if (data == null || (checkoutIdentifier2 = data.getCheckoutIdentifier()) == null || (paymentCheckoutIdentifier2 = checkoutIdentifier2.getPaymentCheckoutIdentifier()) == null || (sessionId = paymentCheckoutIdentifier2.getSessionId()) == null) {
            sessionId = this.sessionId;
        }
        if (data == null || (checkoutIdentifier = data.getCheckoutIdentifier()) == null || (paymentCheckoutIdentifier = checkoutIdentifier.getPaymentCheckoutIdentifier()) == null || (sessionToken = paymentCheckoutIdentifier.getSessionToken()) == null) {
            sessionToken = this.sessionToken;
        }
        m216992O4(sessionId, sessionToken, contextInput);
        m217034u4(this.httpClient, this.secureApolloClientProvider);
    }

    /* renamed from: g5 */
    public final void m217020g5(@NotNull PaymentInstrumentElement previousSelectedFOP, @NotNull PaymentInstrumentElement currentSelectedFOP, @NotNull xx1 lineOfBusiness, @NotNull Function0<Unit> openFopSelectionFailBottomSheet, @NotNull Function1<? super Boolean, Unit> toggleCentreLoadingSpinner) {
        Intrinsics.checkNotNullParameter(previousSelectedFOP, "previousSelectedFOP");
        Intrinsics.checkNotNullParameter(currentSelectedFOP, "currentSelectedFOP");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(openFopSelectionFailBottomSheet, "openFopSelectionFailBottomSheet");
        Intrinsics.checkNotNullParameter(toggleCentreLoadingSpinner, "toggleCentreLoadingSpinner");
        this.moduleUpdateStartTime = System.currentTimeMillis();
        this.fopChangeStartTime = System.currentTimeMillis();
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._paymentFormLoadedState;
        Boolean bool = Boolean.FALSE;
        interfaceC5597e0.setValue(bool);
        this._paymentUIDataUpdatedPostMutationState.setValue(bool);
        this._paymentSelectedFOP.setValue(currentSelectedFOP);
        C37256n c37256n = C37256n.f143137a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        String str = this.sessionId;
        if (str == null) {
            str = "";
        }
        c37256n.m111428d(interfaceC74589u, new ModuleUpdateInitiatedEvent("payment", "fop_change", null, str, lineOfBusiness, m216961N3(currentSelectedFOP), this.sessionToken, 4, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(currentSelectedFOP, previousSelectedFOP, toggleCentreLoadingSpinner, openFopSelectionFailBottomSheet, lineOfBusiness, null), 3, null);
    }

    @NotNull
    /* renamed from: h4 */
    public final Function1<String, Unit> m217021h4() {
        return this.setFormFieldOrder;
    }

    /* renamed from: h5 */
    public final void m217022h5(Object payload) {
        if (payload == null) {
            m216998R4("load_reason_price_changed");
            return;
        }
        Map map = payload instanceof Map ? (Map) payload : null;
        if (map == null || !map.containsKey("moduleName")) {
            return;
        }
        if (Intrinsics.m123810e(map.get("moduleName"), "insurance")) {
            m216998R4("load_reason_insurance");
        } else {
            m216998R4("load_reason_price_changed");
        }
    }

    /* renamed from: i4, reason: from getter */
    public final boolean getShouldHidePaymentFields() {
        return this.shouldHidePaymentFields;
    }

    /* renamed from: j4 */
    public final String m217024j4() {
        return (String) this.savedStateHandle.m18773g("tokenize_url");
    }

    @NotNull
    /* renamed from: k4, reason: from getter */
    public final String getTrackingAgencySubtype() {
        return this.trackingAgencySubtype;
    }

    @NotNull
    /* renamed from: l4, reason: from getter */
    public final String getTrackingReloadReason() {
        return this.trackingReloadReason;
    }

    @NotNull
    /* renamed from: m4 */
    public final Function1<Boolean, Unit> m217027m4() {
        return this.updateBookingState;
    }

    @NotNull
    /* renamed from: n4 */
    public final Function3<String, ValidationError, Boolean, Unit> m217028n4() {
        return this.updateErrorFieldsState;
    }

    @NotNull
    /* renamed from: o4 */
    public final Function2<String, String, Unit> m217029o4() {
        return this.updateErrorMessage;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        C57482a c57482a = this.securePaymentFields;
        if (c57482a != null) {
            c57482a.m179576z();
        }
    }

    @NotNull
    /* renamed from: p4 */
    public final Function1<Boolean, Unit> m217030p4() {
        return this.updatePaymentFormLoadedFlow;
    }

    /* renamed from: r4 */
    public final void m217031r4(@NotNull String firstName, @NotNull String lastName) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        String strM189817f = C60777c.m189817f(this._inputValueMapState.getValue(), "customer_name");
        if (strM189817f == null || StringsKt.m130339n0(strM189817f)) {
            this.onValueChange.invoke("customer_name", StringsKt.m130352t1(firstName + " " + lastName).toString());
            this.onValueChange.invoke("customer_first_name", firstName);
            this.onValueChange.invoke("customer_last_name", lastName);
            this.updateErrorMessage.invoke("customer_name", null);
            this.updateErrorFieldsState.invoke("customer_name", null, Boolean.TRUE);
        }
    }

    /* renamed from: s4 */
    public final void m217032s4(PaymentInstrumentElement currentSelectedFop) {
        if (Intrinsics.m123810e(currentSelectedFop.getFopText().getText(), "PayPal")) {
            this.signalProvider.publish(new C37273s1("PayPal", null));
        } else {
            this.signalProvider.publish(new C37270r1("PayPal", null));
        }
    }

    /* renamed from: t4 */
    public final void m217033t4(AbstractC76863d<CreatePaymentTokenizationMutation.Data> result, Map<String, Object> nonPCIData, String checkoutSessionID, PaymentInstrumentElement selectedFop, xx1 lineOfBusiness, Function0<Unit> onPaymentFormSubmissionSuccess) {
        if (result instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c == null) {
                listM240754c = C41063f.m123527n();
            }
            m217038y4(listM240754c, error.getThrowable(), checkoutSessionID, lineOfBusiness, EnumC37258n1.f143141f);
            return;
        }
        if (result instanceof AbstractC76863d.Loading) {
            return;
        }
        if (!(result instanceof AbstractC76863d.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        C37256n.f143137a.m111428d(this.telemetryProvider, new ModuleNetworkEvent("payment", EnumC37258n1.f143141f.toString(), EnumC37261o1.f143155e, null, checkoutSessionID, lineOfBusiness, null, null, 200, null));
        AbstractC76863d.Success success = (AbstractC76863d.Success) result;
        nonPCIData.put("instrument_token", ((CreatePaymentTokenizationMutation.Data) success.mo240752a()).getCreatePaymentTokenization().getStoredInstrumentToken());
        PaymentInstrumentElement.StoredCardConfig storedCardConfig = selectedFop.getStoredCardConfig();
        String postalCode = storedCardConfig != null ? storedCardConfig.getPostalCode() : null;
        if (postalCode == null) {
            postalCode = "";
        }
        nonPCIData.put("customer_address_postal_code", postalCode);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(nonPCIData, Intrinsics.m123810e(selectedFop.getViewType(), "savedCardViewWithNoCvv") ? ((CreatePaymentTokenizationMutation.Data) success.mo240752a()).getCreatePaymentTokenization().getStoredInstrumentToken() : null, checkoutSessionID, lineOfBusiness, selectedFop, onPaymentFormSubmissionSuccess, null), 3, null);
    }

    /* renamed from: u4 */
    public final void m217034u4(OkHttpClient okHttpClient, InterfaceC85381a secureApolloClient) throws RequiredDataMissingInQueryException {
        C57482a c57482aM179586j;
        try {
            SecurePaymentModuleData securePaymentModuleData = this.securePaymentModuleData;
            if (securePaymentModuleData == null || (c57482aM179586j = C57482a.INSTANCE.m179586j(okHttpClient, secureApolloClient, securePaymentModuleData, true)) == null) {
                throw new RequiredDataMissingInQueryException("securePaymentFields is null");
            }
            this.securePaymentFields = c57482aM179586j;
        } catch (Exception e14) {
            C62774z0.m195546b(e14, this.sessionId, this.telemetryProvider, this.signalProvider, null, null, "payment", this.bookingIdentifierId, 48, null);
        }
    }

    /* renamed from: v4 */
    public final void m217035v4(@NotNull AbstractC26144b<Checkout> launcher, Object smartformDetails) {
        PaymentAffirmDetails paymentAffirmDetails;
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        PaymentInstrumentElement value = this.paymentSelectedFOP.getValue();
        List<PaymentCheckoutElement.FopModule> value2 = this.paymentFormFlow.getValue();
        String component = value != null ? value.getComponent() : null;
        if (component == null) {
            component = "";
        }
        PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetailM232818h = C73804f.m232818h(value2, component);
        if (fopSpecificDetailM232818h == null || (paymentAffirmDetails = fopSpecificDetailM232818h.getPaymentAffirmDetails()) == null) {
            return;
        }
        launcher.m77483a(C55752n.f220955a.m173938a(paymentAffirmDetails.getCheckoutDetails().getAffirmCheckoutDetails(), smartformDetails));
    }

    /* renamed from: w4 */
    public final void m217036w4(xx1 lineOfBusiness, String failureReason, List<String> errors) {
        this._paymentFormLoadedState.setValue(Boolean.TRUE);
        C37256n c37256n = C37256n.f143137a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        String str = this.sessionId;
        if (str == null) {
            str = "";
        }
        c37256n.m111428d(interfaceC74589u, new ModuleUpdateFailureEvent("payment", "fop_change", null, str, lineOfBusiness, errors, failureReason, m216961N3(this._paymentSelectedFOP.getValue()), 4, null));
    }

    /* renamed from: x4 */
    public final void m217037x4(xx1 lineOfBusiness, PaymentCheckoutElement paymentElement, PaymentInstrumentElement currentSelectedFop) throws RequiredDataMissingInQueryException {
        String fopId;
        String elementId;
        String rawValue;
        String viewType;
        lq2 state;
        m217032s4(currentSelectedFop);
        PaymentInstrumentElement paymentInstrumentElementM232817g = C73804f.m232817g(paymentElement.m188023a());
        C37256n c37256n = C37256n.f143137a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        String str = this.sessionId;
        c37256n.m111428d(interfaceC74589u, new ModuleUpdateSuccessEvent("payment", "fop_change", null, str == null ? "" : str, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, m216961N3(paymentInstrumentElementM232817g), 4, null));
        String elementId2 = paymentInstrumentElementM232817g != null ? paymentInstrumentElementM232817g.getElementId() : null;
        PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
        if (!Intrinsics.m123810e(elementId2, value != null ? value.getElementId() : null)) {
            InterfaceC74589u interfaceC74589u2 = this.telemetryProvider;
            String str2 = this.sessionId;
            c37256n.m111428d(interfaceC74589u2, new PaymentSelectedFOPMismatch("payment", "fop_change", null, str2 == null ? "" : str2, lineOfBusiness, 4, null));
        }
        this._paymentSelectedFOP.setValue(paymentInstrumentElementM232817g);
        this.resetInputValueAndErrorMap.invoke();
        this.updateUIForSelectedFormOfPayment.invoke(paymentElement.m188023a());
        m216985D4();
        InterfaceC74589u interfaceC74589u3 = this.telemetryProvider;
        String str3 = this.sessionId;
        String str4 = str3 == null ? "" : str3;
        String str5 = "null";
        if (paymentInstrumentElementM232817g == null || (fopId = paymentInstrumentElementM232817g.getFopId()) == null) {
            fopId = "null";
        }
        Pair pairM122991a = TuplesKt.m122991a("fopId", fopId);
        if (paymentInstrumentElementM232817g == null || (elementId = paymentInstrumentElementM232817g.getElementId()) == null) {
            elementId = "null";
        }
        Pair pairM122991a2 = TuplesKt.m122991a("elementId", elementId);
        if (paymentInstrumentElementM232817g == null || (state = paymentInstrumentElementM232817g.getState()) == null || (rawValue = state.getRawValue()) == null) {
            rawValue = "null";
        }
        Pair pairM122991a3 = TuplesKt.m122991a("state", rawValue);
        if (paymentInstrumentElementM232817g != null && (viewType = paymentInstrumentElementM232817g.getViewType()) != null) {
            str5 = viewType;
        }
        c37256n.m111428d(interfaceC74589u3, new BreadCrumbLogEvent("payment", "updated_fop", null, str4, lineOfBusiness, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("viewType", str5)), 4, null));
        this._paymentUIDataUpdatedPostMutationState.setValue(Boolean.TRUE);
        this.signalProvider.publish(new C37262p("payment", new CheckoutPlatformUpdateData(paymentInstrumentElementM232817g != null ? paymentInstrumentElementM232817g.getPaymentMethodUrn() : null, false, false, 6, null)));
    }

    /* renamed from: y4 */
    public final void m217038y4(List<EGError> errors, Throwable throwable, String checkoutSessionID, xx1 lineOfBusiness, EnumC37258n1 operationName) {
        String message;
        C37256n c37256n = C37256n.f143137a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        String string = operationName.toString();
        List<EGError> list = errors;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((EGError) it.next()).getMessage());
        }
        if (throwable == null || (message = throwable.getMessage()) == null) {
            message = "unknown_error";
        }
        c37256n.m111427b(interfaceC74589u, new ModuleUpdateFailureEvent("payment", string, null, checkoutSessionID, lineOfBusiness, arrayList, message, m216961N3(this._paymentSelectedFOP.getValue()), 4, null), throwable);
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        EGError eGError = (EGError) CollectionsKt.firstOrNull(errors);
        interfaceC77835d.publish(new C37281v0("payment", new UpdateSignalPayload(null, operationName, eGError != null ? eGError.getMessage() : null, throwable, null, this.bookingIdentifierId, 17, null)));
        InterfaceC77835d interfaceC77835d2 = this.signalProvider;
        PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
        interfaceC77835d2.publish(new C37262p("payment", new CheckoutPlatformUpdateData(value != null ? value.getPaymentMethodUrn() : null, false, false, 4, null)));
    }

    /* renamed from: z4 */
    public final void m217039z4(String checkoutSessionID, xx1 lineOfBusiness) {
        C37256n.f143137a.m111428d(this.telemetryProvider, new ModuleUpdateSuccessEvent("payment", EnumC37258n1.f143142g.toString(), null, checkoutSessionID, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, m216961N3(this._paymentSelectedFOP.getValue()), 4, null));
        this.signalProvider.publish(new C37287x0("payment", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, m216961N3(this._paymentSelectedFOP.getValue()), this.bookingIdentifierId, 13, null)));
    }
}

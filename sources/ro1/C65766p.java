package ro1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.affirm.android.model.Checkout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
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
import du3.C23268a;
import hz2.C33416e;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.C37206a1;
import jm1.C37256n;
import jm1.C37262p;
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
import ko1.PaymentCompressedCtaState;
import ko1.PaymentCtaData;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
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
import p513pi.PaymentCommonField;
import p513pi.PaymentConfigurationInfo;
import p513pi.PaymentEvenColumnsField;
import p513pi.PaymentFopModuleDetail;
import p513pi.PaymentInstrumentElement;
import p513pi.PaymentInstrumentView;
import p513pi.PaymentMetaInfoParameters;
import p513pi.PaymentModuleMetaData;
import p513pi.PaymentPaypalDetails;
import p513pi.PaymentTitle;
import p513pi.StoredInstrumentBillingZipCodeField;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import qo1.C62774z0;
import rz2.C66892f0;
import to1.C73802d;
import to1.C73804f;
import tz2.InterfaceC74589u;
import ug1.CardDetails;
import ug1.SecurePaymentModuleData;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yd0.EnumC85269p0;
import yg1.InterfaceC85381a;

/* compiled from: PaymentCollapsibleViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 Ø\u00022\u00020\u0001:\u0002Ù\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\nJ'\u0010\u001f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010%\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&JH\u0010-\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0082@¢\u0006\u0004\b-\u0010.JE\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0002¢\u0006\u0004\b1\u00102Jg\u00109\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u000207062\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0002¢\u0006\u0004\b9\u0010:Jn\u0010@\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001d2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002070;2\b\u0010<\u001a\u0004\u0018\u00010\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010>\u001a\u00020=2\b\u0010?\u001a\u0004\u0018\u00010\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0082@¢\u0006\u0004\b@\u0010AJE\u0010D\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010C\u001a\u00020B2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0002¢\u0006\u0004\bD\u0010EJ'\u0010F\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010\nJ\u000f\u0010I\u001a\u00020\bH\u0002¢\u0006\u0004\bI\u0010\nJ7\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002070;2\u0006\u0010J\u001a\u00020=2\b\u0010K\u001a\u0004\u0018\u00010\u00132\b\u0010L\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bM\u0010NJ+\u0010O\u001a\u00020B2\u0006\u00100\u001a\u00020/2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002070;H\u0002¢\u0006\u0004\bO\u0010PJ#\u0010T\u001a\u00020B2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bT\u0010UJI\u0010[\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020V0\u00152\n\b\u0002\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b[\u0010\\J%\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130;2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b]\u0010^J\u0011\u0010`\u001a\u0004\u0018\u00010_H\u0000¢\u0006\u0004\b`\u0010aJ\u001f\u0010d\u001a\u00020\b2\u0006\u0010b\u001a\u00020\u00132\u0006\u0010c\u001a\u00020\u0013H\u0000¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020=2\u0006\u0010f\u001a\u00020\u0013H\u0000¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u0013H\u0000¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\bH\u0000¢\u0006\u0004\bk\u0010\nJ\u0017\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u0013H\u0000¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\bH\u0000¢\u0006\u0004\bo\u0010\nJ\u0019\u0010q\u001a\u00020\b2\b\u0010p\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\bq\u0010nJ\u0011\u0010r\u001a\u0004\u0018\u00010/H\u0000¢\u0006\u0004\br\u0010sJE\u0010w\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010t\u001a\u00020(2\u0006\u0010u\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0000¢\u0006\u0004\bw\u0010xJ\u001f\u0010{\u001a\u00020Q2\u0006\u0010y\u001a\u00020(2\u0006\u0010z\u001a\u00020=H\u0001¢\u0006\u0004\b{\u0010|Ja\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010}\u001a\u00020=2\b\b\u0002\u0010~\u001a\u00020\u00132\u0013\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u007fH\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0012\u0010\u0083\u0001\u001a\u00020=H\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J.\u0010\u0089\u0001\u001a\u00020\b2\u000f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u000107H\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\bH\u0000¢\u0006\u0005\b\u008b\u0001\u0010\nJM\u0010\u008c\u0001\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+H\u0080@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J!\u0010\u008f\u0001\u001a\u00020\b2\r\u00105\u001a\t\u0012\u0005\u0012\u00030\u008e\u000103H\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001d\u0010\u0092\u0001\u001a\u00020\b2\t\u0010\u0091\u0001\u001a\u0004\u0018\u000107H\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0094\u0001\u0010\nR\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\"\u0010 \u0001\u001a\u000b\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R)\u0010¦\u0001\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010\u0084\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R\u001b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010¨\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¨\u0001R\u0018\u0010}\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¢\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001a\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¨\u0001R\u0018\u0010K\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010¨\u0001R\u0019\u0010»\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010¨\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¨\u0001R\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R'\u0010É\u0001\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÆ\u0001\u0010¨\u0001\u001a\u0005\bÇ\u0001\u0010j\"\u0005\bÈ\u0001\u0010nR'\u0010Í\u0001\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÊ\u0001\u0010¨\u0001\u001a\u0005\bË\u0001\u0010j\"\u0005\bÌ\u0001\u0010nR\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R)\u0010Ô\u0001\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010¢\u0001\u001a\u0006\bÒ\u0001\u0010\u0084\u0001\"\u0006\bÓ\u0001\u0010¥\u0001R\u001a\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010~\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010¨\u0001R\u001e\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020=0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R&\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020=0Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001R!\u0010æ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010Ü\u0001R)\u0010é\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bç\u0001\u0010à\u0001\u001a\u0006\bè\u0001\u0010â\u0001R\u001e\u0010ë\u0001\u001a\t\u0012\u0004\u0012\u00020=0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010Ü\u0001R&\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020=0Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bì\u0001\u0010à\u0001\u001a\u0006\bí\u0001\u0010â\u0001R,\u0010ö\u0001\u001a\u0005\u0018\u00010ï\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R\u001b\u0010ø\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010¨\u0001R.\u0010ý\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0006\bù\u0001\u0010¨\u0001\u0012\u0005\bü\u0001\u0010\n\u001a\u0005\bú\u0001\u0010j\"\u0005\bû\u0001\u0010nR-\u0010\u0081\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010_068\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b×\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R&\u0010\u0086\u0002\u001a\t\u0012\u0004\u0012\u00020\u00130\u0082\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010\u009f\u0001\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R%\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0087\u0002\u0010\u0088\u0002\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R \u0010\u008d\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010(0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010Ü\u0001R(\u0010\u0090\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010(0Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010à\u0001\u001a\u0006\b\u008f\u0002\u0010â\u0001R\u001e\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u00020=0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010Ü\u0001R&\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020=0Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0093\u0002\u0010à\u0001\u001a\u0006\b\u0094\u0002\u0010â\u0001R*\u0010\u0097\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130;0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010Ü\u0001R*\u0010\u0099\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130;0Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010Ü\u0001R%\u0010\u009b\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009d\u00010\u00150Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010Ü\u0001R,\u0010£\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002\"\u0006\b¡\u0002\u0010¢\u0002R+\u0010¨\u0002\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\b0\u007f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¤\u0002\u0010¥\u0002\u001a\u0006\b¦\u0002\u0010§\u0002R-\u0010«\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009d\u00010\u00150Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b©\u0002\u0010à\u0001\u001a\u0006\bª\u0002\u0010â\u0001R\u001a\u0010\u00ad\u0002\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010×\u0001R2\u0010°\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130;0Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b®\u0002\u0010à\u0001\u001a\u0006\b¯\u0002\u0010â\u0001R2\u0010³\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130;0Þ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b±\u0002\u0010à\u0001\u001a\u0006\b²\u0002\u0010â\u0001R2\u0010¸\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0´\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¢\u0001\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010·\u0002R4\u0010»\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\b0´\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¹\u0002\u0010µ\u0002\u001a\u0006\bº\u0002\u0010·\u0002R:\u0010Á\u0002\u001a\u001d\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010_\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\b0¼\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010À\u0002R&\u0010Å\u0002\u001a\t\u0012\u0005\u0012\u00030Â\u00020+8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÃ\u0002\u0010\u0088\u0002\u001a\u0006\bÄ\u0002\u0010\u008a\u0002R=\u0010Ë\u0002\u001a \u0012\u0016\u0012\u00140\u0013¢\u0006\u000f\bÆ\u0002\u0012\n\bÇ\u0002\u0012\u0005\b\b(È\u0002\u0012\u0004\u0012\u00020\b0\u007f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÉ\u0002\u0010¥\u0002\u001a\u0006\bÊ\u0002\u0010§\u0002R%\u0010Î\u0002\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÌ\u0002\u0010\u0088\u0002\u001a\u0006\bÍ\u0002\u0010\u008a\u0002R2\u0010Ñ\u0002\u001a\u0015\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009d\u00010\u0015\u0012\u0004\u0012\u00020\b0\u007f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÏ\u0002\u0010¥\u0002\u001a\u0006\bÐ\u0002\u0010§\u0002R%\u0010Ô\u0002\u001a\b\u0012\u0004\u0012\u00020\b0+8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÒ\u0002\u0010\u0088\u0002\u001a\u0006\bÓ\u0002\u0010\u008a\u0002R-\u0010×\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u007f8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÕ\u0002\u0010¥\u0002\u001a\u0006\bÖ\u0002\u0010§\u0002¨\u0006Ú\u0002"}, m122960d2 = {"Lro1/p;", "Landroidx/lifecycle/d1;", "La03/j;", "sharedUIMutationViewModel", "Lvj0/d;", "signalProvider", "<init>", "(La03/j;Lvj0/d;)V", "", "L3", "()V", "Ltz2/u;", "telemetryProvider", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lpi/t1;", "paymentElement", "q4", "(Ltz2/u;Lmd0/xx1;Lpi/t1;)V", "", "failureReason", "", "errors", "p4", "(Ltz2/u;Lmd0/xx1;Ljava/lang/String;Ljava/util/List;)V", "w4", "x4", "Lni/b$f;", "data", "Lmd0/u40;", "contextInput", "F4", "(Ltz2/u;Lni/b$f;Lmd0/u40;)V", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lyg1/a;", "secureApolloClient", "n4", "(Ltz2/u;Lokhttp3/OkHttpClient;Lyg1/a;)V", "context", "Lpi/t3;", "selectedFop", "checkoutSessionID", "Lkotlin/Function0;", "onPaymentFormSubmissionSuccess", "L4", "(Ltz2/u;Lmd0/u40;Lpi/t3;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/kp2;", "paymentMethodConfigurationInput", "N4", "(Lmd0/kp2;Ltz2/u;Lmd0/u40;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;)V", "Luz2/d;", "Lni/a$c;", "result", "", "", "nonPCIData", "m4", "(Ltz2/u;Luz2/d;Ljava/util/Map;Lmd0/u40;Ljava/lang/String;Lpi/t3;Lmd0/xx1;Lkotlin/jvm/functions/Function0;)V", "", "savedCardViewWithNoCvvToken", "", "isStoredCard", "storedCardInstrumentInputId", "u4", "(Ltz2/u;Lmd0/u40;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/cz4;", "updatePaymentMethodRequest", "W4", "(Ltz2/u;Lmd0/u40;Ljava/lang/String;Lmd0/xx1;Lmd0/cz4;Lkotlin/jvm/functions/Function0;)V", "s4", "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;)V", "B4", "A4", "isSavedCard", "paymentInstrumentType", "zipCodeSavedCard", "Y3", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "l4", "(Lmd0/kp2;Ljava/util/Map;)Lmd0/cz4;", "Lmd0/mw0;", "fopItemInput", "zipCode", "v4", "(Lmd0/mw0;Ljava/lang/String;)Lmd0/cz4;", "Luz2/b;", "", "throwable", "Ljm1/n1;", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "r4", "(Ltz2/u;Ljava/util/List;Ljava/lang/Throwable;Ljava/lang/String;Lmd0/xx1;Ljm1/n1;)V", "J3", "(Lpi/t3;)Ljava/util/Map;", "Ljm1/b2;", "S3", "()Ljm1/b2;", "checkoutSessionId", "checkoutToken", "D4", "(Ljava/lang/String;Ljava/lang/String;)V", "bookingIdentifier", "P4", "(Ljava/lang/String;)Z", "M3", "()Ljava/lang/String;", "Q4", "errorMessage", "R4", "(Ljava/lang/String;)V", "z4", "cause", "I4", "K3", "()Lmd0/kp2;", "previousSelectedFOP", "currentSelectedFOP", "openFopSelectionFailBottomSheet", "Y4", "(Ltz2/u;Lmd0/u40;Lpi/t3;Lpi/t3;Lmd0/xx1;Lkotlin/jvm/functions/Function0;)V", "paymentInstrument", "isSelected", "T3", "(Lpi/t3;Z)Lmd0/mw0;", "isDynamicErrorUpdateEnabled", "domainUrl", "Lkotlin/Function1;", "openWebView", "E4", "(Ltz2/u;Lni/b$f;Lokhttp3/OkHttpClient;Lyg1/a;Lmd0/u40;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "J4", "()Z", "Lf/b;", "Lcom/affirm/android/model/Checkout;", "launcher", "smartformDetails", "o4", "(Lf/b;Ljava/lang/Object;)V", "K4", "O4", "(Ltz2/u;Lmd0/u40;Ljava/lang/String;Lmd0/xx1;Lmd0/kp2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lni/b$d;", "U4", "(Luz2/d;)V", "payload", "a5", "(Ljava/lang/Object;)V", "onCleared", "d", "La03/j;", "getSharedUIMutationViewModel", "()La03/j;", "e", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "Lpi/t1$a;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "fopModuleData", "g", "Z", "getShouldResetCompressedCtaState$checkout_productionRelease", "H4", "(Z)V", "shouldResetCompressedCtaState", "h", "Ljava/lang/String;", "sessionId", "i", "sessionToken", "j", "tokenizeUrl", "k", "accessToken", "l", "Lug1/b;", "m", "Lug1/b;", "securePaymentModuleData", "n", "Lmd0/mw0;", "o", "fopId", "p", "q", "countryCode", "r", "fopState", "Lmd0/mp2;", "s", "Lmd0/mp2;", "paymentMethod", "Lpi/d2;", "t", "Lpi/d2;", "configurationInfo", "u", "getTrackingReloadReason$checkout_productionRelease", "setTrackingReloadReason$checkout_productionRelease", "trackingReloadReason", Defaults.ABLY_VERSION_PARAM, "h4", "setTrackingAgencySubtype$checkout_productionRelease", "trackingAgencySubtype", "w", "Ljava/lang/Boolean;", "newCardValidationStatus", "x", "f4", "G4", "shouldHidePaymentFields", "", "y", "J", "moduleUpdateStartTime", "z", "Law3/e0;", "A", "Law3/e0;", "_paymentFormLoadedState", "Law3/s0;", "B", "Law3/s0;", "Z3", "()Law3/s0;", "paymentFormLoadedState", "Lko1/b;", "C", "_compressedCtaState", "D", "P3", "compressedCtaState", "E", "_shouldOpenFullSheetOnUpdateFOPSuccess", "F", "g4", "shouldOpenFullSheetOnUpdateFOPSuccess", "Lpi/y4;", "G", "Lpi/y4;", "b4", "()Lpi/y4;", "setPaymentTitle$checkout_productionRelease", "(Lpi/y4;)V", "paymentTitle", "H", "paymentBookingIdentifierId", "I", "getBookingIdentifierId", "setBookingIdentifierId", "getBookingIdentifierId$annotations", "bookingIdentifierId", "Ljava/util/Map;", "getErrorFieldMap$checkout_productionRelease", "()Ljava/util/Map;", "errorFieldMap", "", "K", "getFormFieldList$checkout_productionRelease", "()Ljava/util/List;", "formFieldList", "L", "Lkotlin/jvm/functions/Function0;", "O3", "()Lkotlin/jvm/functions/Function0;", "closeFullSheet", "M", "_paymentSelectedFOP", "N", "a4", "paymentSelectedFOP", "O", "_paymentUIDataUpdatedPostMutationState", "P", "c4", "paymentUIDataUpdatedPostMutationState", "Q", "_inputValueMapState", "R", "_inputValueErrorState", "S", "_paymentFormState", "Log1/a;", "T", "Log1/a;", "getSecurePaymentFields$checkout_productionRelease", "()Log1/a;", "setSecurePaymentFields$checkout_productionRelease", "(Log1/a;)V", "securePaymentFields", "U", "Lkotlin/jvm/functions/Function1;", "k4", "()Lkotlin/jvm/functions/Function1;", "updatePaymentFormLoadedFlow", "V", "X3", "paymentFormFlow", "W", "fopChangeStartTime", "X", "V3", "inputValueMapFlow", "Y", "R3", "errorMessageFlow", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "W3", "()Lkotlin/jvm/functions/Function2;", "onValueChange", "u0", "j4", "updateErrorMessage", "Lkotlin/Function3;", "v0", "Lkotlin/jvm/functions/Function3;", "i4", "()Lkotlin/jvm/functions/Function3;", "updateErrorFieldsState", "", "w0", "getGetErrorFieldCount$checkout_productionRelease", "getErrorFieldCount", "Lkotlin/ParameterName;", "name", "paymentFormField", "x0", "e4", "setFormFieldOrder", "y0", "N3", "clearFormFieldEntries", "z0", "getUpdateUIForSelectedFormOfPayment$checkout_productionRelease", "updateUIForSelectedFormOfPayment", "A0", "getResetInputValueAndErrorMap$checkout_productionRelease", "resetInputValueAndErrorMap", "B0", "U3", "getSecureFieldValidationState", "C0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ro1.p */
/* loaded from: classes18.dex */
public final class C65766p extends AbstractC4086d1 {

    /* renamed from: C0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: D0 */
    public static final int f264102D0 = 8;

    /* renamed from: E0 */
    @NotNull
    public static final C4095g1.c f264103E0;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _paymentFormLoadedState;

    /* renamed from: A0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resetInputValueAndErrorMap;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> paymentFormLoadedState;

    /* renamed from: B0, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, String> getSecureFieldValidationState;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PaymentCompressedCtaState> _compressedCtaState;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PaymentCompressedCtaState> compressedCtaState;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _shouldOpenFullSheetOnUpdateFOPSuccess;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> shouldOpenFullSheetOnUpdateFOPSuccess;

    /* renamed from: G, reason: from kotlin metadata */
    public PaymentTitle paymentTitle;

    /* renamed from: H, reason: from kotlin metadata */
    public String paymentBookingIdentifierId;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public String bookingIdentifierId;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ValidationError> errorFieldMap;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final List<String> formFieldList;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> closeFullSheet;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PaymentInstrumentElement> _paymentSelectedFOP;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PaymentInstrumentElement> paymentSelectedFOP;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _paymentUIDataUpdatedPostMutationState;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> paymentUIDataUpdatedPostMutationState;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, String>> _inputValueMapState;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, String>> _inputValueErrorState;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<PaymentCheckoutElement.FopModule>> _paymentFormState;

    /* renamed from: T, reason: from kotlin metadata */
    public C57482a securePaymentFields;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> updatePaymentFormLoadedFlow;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<PaymentCheckoutElement.FopModule>> paymentFormFlow;

    /* renamed from: W, reason: from kotlin metadata */
    public long fopChangeStartTime;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> inputValueMapFlow;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, String>> errorMessageFlow;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> onValueChange;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public List<PaymentCheckoutElement.FopModule> fopModuleData;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean shouldResetCompressedCtaState;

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
    public final Function2<String, String, Unit> updateErrorMessage;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String trackingAgencySubtype;

    /* renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: w, reason: from kotlin metadata */
    public Boolean newCardValidationStatus;

    /* renamed from: w0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getErrorFieldCount;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean shouldHidePaymentFields;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> setFormFieldOrder;

    /* renamed from: y, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* renamed from: y0, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> clearFormFieldEntries;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public String domainUrl;

    /* renamed from: z0, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<PaymentCheckoutElement.FopModule>, Unit> updateUIForSelectedFormOfPayment;

    /* compiled from: PaymentCollapsibleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lro1/p$a;", "", "<init>", "()V", "Landroidx/lifecycle/g1$c;", "Factory", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ro1.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4095g1.c m206363a() {
            return C65766p.f264103E0;
        }

        public Companion() {
        }
    }

    /* compiled from: PaymentCollapsibleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.collapsible.PaymentCollapsibleViewModel$handlePaymentTokenizationResult$1", m123675f = "PaymentCollapsibleViewModel.kt", m123676l = {1037}, m123677m = "invokeSuspend")
    /* renamed from: ro1.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f264161d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f264163f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f264164g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, Object> f264165h;

        /* renamed from: i */
        public final /* synthetic */ String f264166i;

        /* renamed from: j */
        public final /* synthetic */ String f264167j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f264168k;

        /* renamed from: l */
        public final /* synthetic */ PaymentInstrumentElement f264169l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f264170m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74589u interfaceC74589u, ContextInput contextInput, Map<String, Object> map, String str, String str2, xx1 xx1Var, PaymentInstrumentElement paymentInstrumentElement, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f264163f = interfaceC74589u;
            this.f264164g = contextInput;
            this.f264165h = map;
            this.f264166i = str;
            this.f264167j = str2;
            this.f264168k = xx1Var;
            this.f264169l = paymentInstrumentElement;
            this.f264170m = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C65766p.this.new b(this.f264163f, this.f264164g, this.f264165h, this.f264166i, this.f264167j, this.f264168k, this.f264169l, this.f264170m, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f264161d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C65766p c65766p = C65766p.this;
                InterfaceC74589u interfaceC74589u = this.f264163f;
                ContextInput contextInput = this.f264164g;
                Map mapM123604x = C41077t.m123604x(this.f264165h);
                String str = this.f264166i;
                String str2 = this.f264167j;
                xx1 xx1Var = this.f264168k;
                PaymentInstrumentElement.StoredCardConfig storedCardConfig = this.f264169l.getStoredCardConfig();
                String storedPaymentInstrumentId = storedCardConfig != null ? storedCardConfig.getStoredPaymentInstrumentId() : null;
                Function0<Unit> function0 = this.f264170m;
                this.f264161d = 1;
                if (c65766p.m206358u4(interfaceC74589u, contextInput, mapM123604x, str, str2, xx1Var, true, storedPaymentInstrumentId, function0, this) == objM68194g) {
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

    /* compiled from: PaymentCollapsibleViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.collapsible.PaymentCollapsibleViewModel", m123675f = "PaymentCollapsibleViewModel.kt", m123676l = {1076}, m123677m = "performEdgeTokenizationAndPaymentMutationFlow")
    /* renamed from: ro1.p$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f264171d;

        /* renamed from: e */
        public Object f264172e;

        /* renamed from: f */
        public Object f264173f;

        /* renamed from: g */
        public Object f264174g;

        /* renamed from: h */
        public Object f264175h;

        /* renamed from: i */
        public Object f264176i;

        /* renamed from: j */
        public Object f264177j;

        /* renamed from: k */
        public Object f264178k;

        /* renamed from: l */
        public boolean f264179l;

        /* renamed from: m */
        public /* synthetic */ Object f264180m;

        /* renamed from: o */
        public int f264182o;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f264180m = obj;
            this.f264182o |= Integer.MIN_VALUE;
            return C65766p.this.m206358u4(null, null, null, null, null, null, false, null, null, this);
        }
    }

    /* compiled from: PaymentCollapsibleViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.viewModel.collapsible.PaymentCollapsibleViewModel", m123675f = "PaymentCollapsibleViewModel.kt", m123676l = {936}, m123677m = "submitCreditCardForm")
    /* renamed from: ro1.p$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f264183d;

        /* renamed from: e */
        public Object f264184e;

        /* renamed from: f */
        public Object f264185f;

        /* renamed from: g */
        public Object f264186g;

        /* renamed from: h */
        public /* synthetic */ Object f264187h;

        /* renamed from: j */
        public int f264189j;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f264187h = obj;
            this.f264189j |= Integer.MIN_VALUE;
            return C65766p.this.m206317L4(null, null, null, null, null, null, this);
        }
    }

    static {
        C78837c c78837c = new C78837c();
        c78837c.m247559a(Reflection.m123839c(C65766p.class), new Function1() { // from class: ro1.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206275D3((AbstractC78835a) obj);
            }
        });
        f264103E0 = c78837c.m247560b();
    }

    public C65766p(@NotNull C0083j sharedUIMutationViewModel, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(sharedUIMutationViewModel, "sharedUIMutationViewModel");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.sharedUIMutationViewModel = sharedUIMutationViewModel;
        this.signalProvider = signalProvider;
        this.trackingReloadReason = "load_reason_first_load";
        this.trackingAgencySubtype = "";
        this.domainUrl = "";
        Boolean bool = Boolean.TRUE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._paymentFormLoadedState = interfaceC5597e0M25784a;
        this.paymentFormLoadedState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<PaymentCompressedCtaState> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._compressedCtaState = interfaceC5597e0M25784a2;
        this.compressedCtaState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(Boolean.FALSE);
        this._shouldOpenFullSheetOnUpdateFOPSuccess = interfaceC5597e0M25784a3;
        this.shouldOpenFullSheetOnUpdateFOPSuccess = C5608k.m25678b(interfaceC5597e0M25784a3);
        this.bookingIdentifierId = "Uninitialized";
        this.errorFieldMap = new LinkedHashMap();
        this.formFieldList = new ArrayList();
        this.closeFullSheet = new Function0() { // from class: ro1.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C65766p.m206280I3(this.f264095d);
            }
        };
        InterfaceC5597e0<PaymentInstrumentElement> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._paymentSelectedFOP = interfaceC5597e0M25784a4;
        this.paymentSelectedFOP = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a5 = C5629u0.m25784a(bool);
        this._paymentUIDataUpdatedPostMutationState = interfaceC5597e0M25784a5;
        this.paymentUIDataUpdatedPostMutationState = C5608k.m25678b(interfaceC5597e0M25784a5);
        InterfaceC5597e0<Map<String, String>> interfaceC5597e0M25784a6 = C5629u0.m25784a(C41077t.m123590j());
        this._inputValueMapState = interfaceC5597e0M25784a6;
        InterfaceC5597e0<Map<String, String>> interfaceC5597e0M25784a7 = C5629u0.m25784a(C41077t.m123590j());
        this._inputValueErrorState = interfaceC5597e0M25784a7;
        InterfaceC5597e0<List<PaymentCheckoutElement.FopModule>> interfaceC5597e0M25784a8 = C5629u0.m25784a(C41063f.m123527n());
        this._paymentFormState = interfaceC5597e0M25784a8;
        this.updatePaymentFormLoadedFlow = new Function1() { // from class: ro1.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206285V4(this.f264097d, ((Boolean) obj).booleanValue());
            }
        };
        this.paymentFormFlow = C5608k.m25678b(interfaceC5597e0M25784a8);
        this.inputValueMapFlow = C5608k.m25678b(interfaceC5597e0M25784a6);
        this.errorMessageFlow = C5608k.m25678b(interfaceC5597e0M25784a7);
        this.onValueChange = new Function2() { // from class: ro1.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C65766p.m206296t4(this.f264098d, (String) obj, (String) obj2);
            }
        };
        this.updateErrorMessage = new Function2() { // from class: ro1.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C65766p.m206284T4(this.f264099d, (String) obj, (String) obj2);
            }
        };
        this.updateErrorFieldsState = new Function3() { // from class: ro1.o
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C65766p.m206283S4(this.f264100d, (String) obj, (ValidationError) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.getErrorFieldCount = new Function0() { // from class: ro1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C65766p.m206282Q3(this.f264080d));
            }
        };
        this.setFormFieldOrder = new Function1() { // from class: ro1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206274C4(this.f264081d, (String) obj);
            }
        };
        this.clearFormFieldEntries = new Function0() { // from class: ro1.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C65766p.m206279H3(this.f264082d);
            }
        };
        this.updateUIForSelectedFormOfPayment = new Function1() { // from class: ro1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206288b5(this.f264083d, (List) obj);
            }
        };
        this.resetInputValueAndErrorMap = new Function0() { // from class: ro1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C65766p.m206302y4(this.f264084d);
            }
        };
        this.getSecureFieldValidationState = new Function1() { // from class: ro1.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206289d4(this.f264096d, (String) obj);
            }
        };
    }

    /* renamed from: C4 */
    public static final Unit m206274C4(C65766p c65766p, String paymentFormFields) {
        Intrinsics.checkNotNullParameter(paymentFormFields, "paymentFormFields");
        c65766p.formFieldList.add(paymentFormFields);
        return Unit.f159932a;
    }

    /* renamed from: D3 */
    public static final C65766p m206275D3(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C65766p(C66892f0.m209686k(), C33416e.f126056a.m99023f());
    }

    /* renamed from: H3 */
    public static final Unit m206279H3(C65766p c65766p) {
        c65766p.errorFieldMap.clear();
        c65766p.formFieldList.clear();
        return Unit.f159932a;
    }

    /* renamed from: I3 */
    public static final Unit m206280I3(C65766p c65766p) {
        c65766p._shouldOpenFullSheetOnUpdateFOPSuccess.mo25601h(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: M4 */
    public static final Unit m206281M4(C65766p c65766p, InterfaceC74589u interfaceC74589u, Map map, ContextInput contextInput, String str, PaymentInstrumentElement paymentInstrumentElement, xx1 xx1Var, Function0 function0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        c65766p.m206351m4(interfaceC74589u, result, map, contextInput, str, paymentInstrumentElement, xx1Var, function0);
        return Unit.f159932a;
    }

    /* renamed from: Q3 */
    public static final int m206282Q3(C65766p c65766p) {
        Map<String, ValidationError> map = c65766p.errorFieldMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ValidationError> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.size();
    }

    /* renamed from: S4 */
    public static final Unit m206283S4(C65766p c65766p, String fieldName, ValidationError validationError, boolean z14) {
        PaymentCtaData paymentData;
        PaymentInstrumentElement paymentInstrumentElement;
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        c65766p.errorFieldMap.put(fieldName, validationError);
        PaymentCompressedCtaState value = c65766p.compressedCtaState.getValue();
        boolean zM123810e = Intrinsics.m123810e((value == null || (paymentData = value.getPaymentData()) == null || (paymentInstrumentElement = paymentData.getPaymentInstrumentElement()) == null) ? null : paymentInstrumentElement.getViewType(), "newCardView");
        if (z14 && c65766p.isDynamicErrorUpdateEnabled && !zM123810e) {
            c65766p.signalProvider.publish(new C37206a1("payment_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, c65766p.getErrorFieldCount.invoke(), c65766p.bookingIdentifierId, 1, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: T4 */
    public static final Unit m206284T4(C65766p c65766p, String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> mapM123589B = C41077t.m123589B(c65766p._inputValueErrorState.getValue());
        if (str == null) {
            mapM123589B.remove(key);
        } else {
            mapM123589B.put(key, str);
        }
        c65766p._inputValueErrorState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: V4 */
    public static final Unit m206285V4(C65766p c65766p, boolean z14) {
        c65766p._paymentFormLoadedState.mo25601h(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: X4 */
    public static final Unit m206286X4(C65766p c65766p, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function0 function0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c == null) {
                listM240754c = C41063f.m123527n();
            }
            c65766p.m206356r4(interfaceC74589u, listM240754c, error.getThrowable(), str, xx1Var, EnumC37258n1.f143142g);
        } else if (result instanceof AbstractC76863d.Success) {
            c65766p.m206357s4(interfaceC74589u, str, xx1Var);
            function0.invoke();
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: Z4 */
    public static final Unit m206287Z4(C65766p c65766p, PaymentInstrumentElement paymentInstrumentElement, Function0 function0, InterfaceC74589u interfaceC74589u, xx1 xx1Var, AbstractC76863d result) throws RequiredDataMissingInQueryException {
        PaymentCheckoutElement paymentCheckoutElement;
        List<String> listM123527n;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c65766p._paymentSelectedFOP.setValue(paymentInstrumentElement);
            c65766p.m206316L3();
            function0.invoke();
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            String message = error.getThrowable().getMessage();
            if (message == null) {
                message = "unknown_error";
            }
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c != null) {
                List<EGError> list = listM240754c;
                listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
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
            c65766p.m206354p4(interfaceC74589u, xx1Var, message, listM123527n);
        } else if (result instanceof AbstractC76863d.Loading) {
            c65766p._paymentFormLoadedState.setValue(Boolean.FALSE);
        } else {
            if (!(result instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            SelectPaymentMethodMutation.PaymentCheckoutElement paymentCheckoutElement2 = ((SelectPaymentMethodMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getSelectPaymentMethod().getPaymentCheckoutElement();
            if (paymentCheckoutElement2 == null || (paymentCheckoutElement = paymentCheckoutElement2.getPaymentCheckoutElement()) == null) {
                c65766p._paymentSelectedFOP.setValue(paymentInstrumentElement);
                c65766p.m206316L3();
                function0.invoke();
                c65766p.m206354p4(interfaceC74589u, xx1Var, "fop_update_null_data", C41063f.m123527n());
            } else {
                c65766p.m206355q4(interfaceC74589u, xx1Var, paymentCheckoutElement);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: b5 */
    public static final Unit m206288b5(C65766p c65766p, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c65766p._paymentFormState.mo25601h(it);
        return Unit.f159932a;
    }

    /* renamed from: d4 */
    public static final String m206289d4(C65766p c65766p, String fieldName) {
        C57482a c57482a;
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (Intrinsics.m123810e(fieldName, "payment_cvv_code")) {
            C57482a c57482a2 = c65766p.securePaymentFields;
            if (c57482a2 != null) {
                return c57482a2.m179572v();
            }
            return null;
        }
        if (!Intrinsics.m123810e(fieldName, "payment_credit_card") || (c57482a = c65766p.securePaymentFields) == null) {
            return null;
        }
        return c57482a.m179570t();
    }

    /* renamed from: t4 */
    public static final Unit m206296t4(C65766p c65766p, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> mapM123589B = C41077t.m123589B(c65766p._inputValueMapState.getValue());
        mapM123589B.put(key, value);
        c65766p._inputValueMapState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: y4 */
    public static final Unit m206302y4(C65766p c65766p) {
        C57482a c57482a = c65766p.securePaymentFields;
        if (c57482a != null) {
            c57482a.m179568r();
        }
        c65766p._inputValueMapState.mo25601h(C41077t.m123590j());
        c65766p._inputValueErrorState.mo25601h(C41077t.m123590j());
        return Unit.f159932a;
    }

    /* renamed from: A4 */
    public final void m206304A4() throws RequiredDataMissingInQueryException {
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
            throw new RequiredDataMissingInQueryException("paymentInstrumentView is null");
        }
        List<PaymentInstrumentView.Component> listM187667a = paymentInstrumentViewM232819i.m187667a();
        if (listM187667a != null) {
            for (PaymentInstrumentView.Component component : listM187667a) {
                PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationField = component.getPaymentCardDetailsTokenizationField();
                if (paymentCardDetailsTokenizationField != null) {
                    this.accessToken = paymentCardDetailsTokenizationField.getAccessTokenForCardTokenization();
                    this.tokenizeUrl = paymentCardDetailsTokenizationField.getCardTokenizationServiceURI();
                }
                PaymentInstrumentElement value3 = this.paymentSelectedFOP.getValue();
                Object obj = null;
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

    /* renamed from: B4 */
    public final void m206305B4() throws RequiredDataMissingInQueryException {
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

    /* renamed from: D4 */
    public final void m206306D4(@NotNull String checkoutSessionId, @NotNull String checkoutToken) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(checkoutToken, "checkoutToken");
        this.sessionId = checkoutSessionId;
        this.sessionToken = checkoutToken;
    }

    /* renamed from: E4 */
    public final void m206307E4(@NotNull InterfaceC74589u telemetryProvider, @NotNull PaymentModuleQuery.PaymentModule data, @NotNull OkHttpClient okHttpClient, @NotNull InterfaceC85381a secureApolloClient, @NotNull ContextInput contextInput, boolean isDynamicErrorUpdateEnabled, @NotNull String domainUrl, @NotNull Function1<? super String, Unit> openWebView) throws RequiredDataMissingInQueryException {
        String redirectUrl;
        Object next;
        PaymentPaypalDetails paymentPaypalDetails;
        PaymentCompressedCtaState paymentCompressedCtaState;
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(secureApolloClient, "secureApolloClient");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(domainUrl, "domainUrl");
        Intrinsics.checkNotNullParameter(openWebView, "openWebView");
        this.isDynamicErrorUpdateEnabled = isDynamicErrorUpdateEnabled;
        Iterator<T> it = data.m171665b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PaymentModuleQuery.Component component = (PaymentModuleQuery.Component) it.next();
            if (component.getPaymentTitle() != null) {
                this.paymentTitle = component.getPaymentTitle();
            }
            PaymentCheckoutElement paymentCheckoutElement = component.getPaymentCheckoutElement();
            if ((paymentCheckoutElement != null ? paymentCheckoutElement.m188023a() : null) != null) {
                this.fopModuleData = component.getPaymentCheckoutElement().m188023a();
                PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
                this._paymentSelectedFOP.setValue(C73804f.m232817g(component.getPaymentCheckoutElement().m188023a()));
                PaymentInstrumentElement value2 = this._paymentSelectedFOP.getValue();
                if (!Intrinsics.m123810e(value2 != null ? value2.getElementId() : null, value != null ? value.getElementId() : null)) {
                    m206361x4();
                }
                this.updateUIForSelectedFormOfPayment.invoke(component.getPaymentCheckoutElement().m188023a());
            }
        }
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        PaymentInstrumentElement value3 = this._paymentSelectedFOP.getValue();
        interfaceC77835d.publish(new C37262p("payment_collapsible", new CheckoutPlatformUpdateData(value3 != null ? value3.getPaymentMethodUrn() : null, false, false, 6, null)));
        m206308F4(telemetryProvider, data, contextInput);
        m206352n4(telemetryProvider, okHttpClient, secureApolloClient);
        if (this._compressedCtaState.getValue() == null) {
            InterfaceC5597e0<PaymentCompressedCtaState> interfaceC5597e0 = this._compressedCtaState;
            PaymentInstrumentElement value4 = this.paymentSelectedFOP.getValue();
            if (value4 != null) {
                paymentCompressedCtaState = new PaymentCompressedCtaState(new PaymentCtaData(value4, null, null, 6, null), !Intrinsics.m123810e(this._paymentSelectedFOP.getValue() != null ? r4.getViewType() : null, "newCardView"), null, null, 12, null);
            } else {
                paymentCompressedCtaState = null;
            }
            interfaceC5597e0.mo25601h(paymentCompressedCtaState);
        } else if (this.shouldResetCompressedCtaState) {
            this.resetInputValueAndErrorMap.invoke();
            m206316L3();
            this.shouldResetCompressedCtaState = false;
        }
        this.domainUrl = domainUrl;
        List<PaymentModuleQuery.Component> listM171665b = data.m171665b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it4 = listM171665b.iterator();
        while (it4.hasNext()) {
            PaymentCheckoutElement paymentCheckoutElement2 = ((PaymentModuleQuery.Component) it4.next()).getPaymentCheckoutElement();
            List<PaymentCheckoutElement.FopModule> listM188023a = paymentCheckoutElement2 != null ? paymentCheckoutElement2.m188023a() : null;
            if (listM188023a == null) {
                listM188023a = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, listM188023a);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            PaymentFopModuleDetail paymentFopModuleDetail = ((PaymentCheckoutElement.FopModule) it5.next()).getPaymentFopModuleDetail();
            List<PaymentFopModuleDetail.FopSpecificDetail> listM187661a = paymentFopModuleDetail != null ? paymentFopModuleDetail.m187661a() : null;
            if (listM187661a == null) {
                listM187661a = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList2, listM187661a);
        }
        Iterator it6 = arrayList2.iterator();
        while (true) {
            if (!it6.hasNext()) {
                next = null;
                break;
            }
            next = it6.next();
            PaymentPaypalDetails paymentPaypalDetails2 = ((PaymentFopModuleDetail.FopSpecificDetail) next).getPaymentPaypalDetails();
            if ((paymentPaypalDetails2 != null ? paymentPaypalDetails2.getRedirectUrl() : null) != null) {
                break;
            }
        }
        PaymentFopModuleDetail.FopSpecificDetail fopSpecificDetail = (PaymentFopModuleDetail.FopSpecificDetail) next;
        if (fopSpecificDetail != null && (paymentPaypalDetails = fopSpecificDetail.getPaymentPaypalDetails()) != null) {
            redirectUrl = paymentPaypalDetails.getRedirectUrl();
        }
        if (redirectUrl != null) {
            openWebView.invoke(redirectUrl);
        }
    }

    /* renamed from: F4 */
    public final void m206308F4(InterfaceC74589u telemetryProvider, PaymentModuleQuery.PaymentModule data, ContextInput contextInput) throws RequiredDataMissingInQueryException {
        EnumC85269p0 enumC85269p0M232781C;
        try {
            m206305B4();
            m206304A4();
            this.countryCode = data.getMetaData().getPaymentModuleMetaData().getCountryCode();
            String sessionId = data.getCheckoutIdentifier().getPaymentCheckoutIdentifier().getSessionId();
            if (sessionId == null) {
                throw new RequiredDataMissingInQueryException("checkoutSessionId is null");
            }
            String sessionToken = data.getCheckoutIdentifier().getPaymentCheckoutIdentifier().getSessionToken();
            if (sessionToken == null) {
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
            this.securePaymentModuleData = new SecurePaymentModuleData(contextInputM232806w, sessionId, sessionToken, str, enumC85269p0M232781C, str2, str4, str3);
        } catch (Exception e14) {
            C62774z0.m195546b(e14, this.sessionId, telemetryProvider, this.signalProvider, null, null, "payment_collapsible", this.bookingIdentifierId, 48, null);
        }
    }

    /* renamed from: G4 */
    public final void m206309G4(boolean z14) {
        this.shouldHidePaymentFields = z14;
    }

    /* renamed from: H4 */
    public final void m206310H4(boolean z14) {
        this.shouldResetCompressedCtaState = z14;
    }

    /* renamed from: I4 */
    public final void m206311I4(String cause) {
        if (cause != null) {
            this.trackingReloadReason = cause;
        }
    }

    /* renamed from: J3 */
    public final Map<String, String> m206312J3(PaymentInstrumentElement selectedFop) {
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

    /* renamed from: J4 */
    public final boolean m206313J4() {
        return this.paymentMethod == mp2.f195867h;
    }

    /* renamed from: K3 */
    public final PaymentMethodConfigurationInput m206314K3() {
        if (this.paymentMethod != mp2.f195874o) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PaymentMethodConfigurationInput(null, null, null, null, null, null, null, null, null, companion.m146518b(new PaymentPayPalConfigurationInput(companion.m146518b(this.domainUrl))), null, null, null, 7679, null);
    }

    /* renamed from: K4 */
    public final void m206315K4() {
        this.signalProvider.publish(new C37281v0("affirm_modal", new UpdateSignalPayload(null, EnumC37258n1.f143143h, null, null, null, this.bookingIdentifierId, 29, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* renamed from: L3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m206316L3() {
        /*
            r11 = this;
            aw3.s0<pi.t3> r0 = r11.paymentSelectedFOP
            java.lang.Object r0 = r0.getValue()
            pi.t3 r0 = (p513pi.PaymentInstrumentElement) r0
            java.lang.String r1 = "newCardView"
            r2 = 0
            if (r0 == 0) goto L58
            aw3.s0<ko1.b> r3 = r11.compressedCtaState
            java.lang.Object r3 = r3.getValue()
            ko1.b r3 = (ko1.PaymentCompressedCtaState) r3
            if (r3 == 0) goto L2e
            ko1.c r3 = r3.getPaymentData()
            if (r3 == 0) goto L2e
            java.util.Map r3 = r3.m122881d()
            if (r3 == 0) goto L2e
            java.lang.String r4 = r0.getElementId()
            java.lang.Object r3 = r3.get(r4)
            java.util.Map r3 = (java.util.Map) r3
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 == 0) goto L36
            aw3.e0<java.util.Map<java.lang.String, java.lang.String>> r4 = r11._inputValueMapState
            r4.mo25601h(r3)
        L36:
            java.lang.String r0 = r0.getViewType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
            if (r0 != 0) goto L47
            int r0 = com.expediagroup.egds.tokens.C18515R.drawable.icon__check_circle
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L59
        L47:
            java.lang.Boolean r0 = r11.newCardValidationStatus
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r3)
            if (r0 == 0) goto L58
            int r0 = com.expediagroup.egds.tokens.C18515R.drawable.icon__check_circle
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L59
        L58:
            r0 = r2
        L59:
            aw3.e0<ko1.b> r3 = r11._compressedCtaState
            aw3.s0<pi.t3> r4 = r11.paymentSelectedFOP
            java.lang.Object r4 = r4.getValue()
            r6 = r4
            pi.t3 r6 = (p513pi.PaymentInstrumentElement) r6
            if (r6 == 0) goto La4
            aw3.e0<ko1.b> r4 = r11._compressedCtaState
            java.lang.Object r4 = r4.getValue()
            ko1.b r4 = (ko1.PaymentCompressedCtaState) r4
            if (r4 == 0) goto La4
            aw3.s0<ko1.b> r5 = r11.compressedCtaState
            java.lang.Object r5 = r5.getValue()
            ko1.b r5 = (ko1.PaymentCompressedCtaState) r5
            if (r5 == 0) goto L89
            ko1.c r5 = r5.getPaymentData()
            if (r5 == 0) goto L89
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            ko1.c r5 = ko1.PaymentCtaData.m122878b(r5, r6, r7, r8, r9, r10)
            goto L8a
        L89:
            r5 = r2
        L8a:
            java.lang.String r6 = r6.getViewType()
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r1)
            if (r1 != 0) goto L96
            r1 = 1
            goto La0
        L96:
            java.lang.Boolean r1 = r11.newCardValidationStatus
            if (r1 == 0) goto L9f
            boolean r1 = r1.booleanValue()
            goto La0
        L9f:
            r1 = 0
        La0:
            ko1.b r2 = r4.m122873a(r5, r1, r2, r0)
        La4:
            r3.mo25601h(r2)
            aw3.s0<pi.t3> r0 = r11.paymentSelectedFOP
            java.lang.Object r0 = r0.getValue()
            pi.t3 r0 = (p513pi.PaymentInstrumentElement) r0
            if (r0 == 0) goto Lc0
            og1.a r11 = r11.securePaymentFields
            if (r11 == 0) goto Lc0
            java.lang.String r0 = r0.getElementId()
            if (r0 != 0) goto Lbd
            java.lang.String r0 = ""
        Lbd:
            r11.m179565B(r0)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ro1.C65766p.m206316L3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* renamed from: L4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m206317L4(final tz2.InterfaceC74589u r25, final md0.ContextInput r26, final p513pi.PaymentInstrumentElement r27, final java.lang.String r28, final md0.xx1 r29, final kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.coroutines.Continuation<? super kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ro1.C65766p.m206317L4(tz2.u, md0.u40, pi.t3, java.lang.String, md0.xx1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: M3, reason: from getter */
    public final String getBookingIdentifierId() {
        return this.bookingIdentifierId;
    }

    @NotNull
    /* renamed from: N3 */
    public final Function0<Unit> m206319N3() {
        return this.clearFormFieldEntries;
    }

    /* renamed from: N4 */
    public final void m206320N4(PaymentMethodConfigurationInput paymentMethodConfigurationInput, InterfaceC74589u telemetryProvider, ContextInput context, String checkoutSessionID, xx1 lineOfBusiness, Function0<Unit> onPaymentFormSubmissionSuccess) {
        InterfaceC74589u interfaceC74589u;
        String str;
        xx1 xx1Var;
        UpdatePaymentMethodMutationRequestInput updatePaymentMethodMutationRequestInputM206350l4;
        try {
            updatePaymentMethodMutationRequestInputM206350l4 = m206350l4(paymentMethodConfigurationInput, C41077t.m123590j());
            interfaceC74589u = telemetryProvider;
            str = checkoutSessionID;
            xx1Var = lineOfBusiness;
        } catch (Exception e14) {
            e = e14;
            interfaceC74589u = telemetryProvider;
            str = checkoutSessionID;
            xx1Var = lineOfBusiness;
        }
        try {
            m206334W4(interfaceC74589u, context, str, xx1Var, updatePaymentMethodMutationRequestInputM206350l4, onPaymentFormSubmissionSuccess);
        } catch (Exception e15) {
            e = e15;
            String str2 = str;
            C62774z0.m195545a(e, str2, interfaceC74589u, this.signalProvider, xx1Var, EnumC37258n1.f143142g.toString(), "payment_collapsible", this.bookingIdentifierId);
        }
    }

    @NotNull
    /* renamed from: O3 */
    public final Function0<Unit> m206321O3() {
        return this.closeFullSheet;
    }

    /* renamed from: O4 */
    public final Object m206322O4(@NotNull InterfaceC74589u interfaceC74589u, @NotNull ContextInput contextInput, @NotNull String str, @NotNull xx1 xx1Var, PaymentMethodConfigurationInput paymentMethodConfigurationInput, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        if (Intrinsics.m123810e(this.paymentBookingIdentifierId, this.bookingIdentifierId)) {
            C37256n.f143137a.m111428d(interfaceC74589u, new BreadCrumbLogEvent("payment_collapsible", "multiple_booking_flow_with_same_bookingIdentifier", null, str, xx1Var, C41076s.m123584f(new Pair("submitPaymentForm", this.bookingIdentifierId)), 4, null));
            return Unit.f159932a;
        }
        this.paymentBookingIdentifierId = this.bookingIdentifierId;
        this.moduleUpdateStartTime = System.currentTimeMillis();
        PaymentInstrumentElement value = this.paymentSelectedFOP.getValue();
        C37256n c37256n = C37256n.f143137a;
        EnumC37258n1 enumC37258n1 = EnumC37258n1.f143142g;
        c37256n.m111428d(interfaceC74589u, new ModuleUpdateInitiatedEvent("payment_collapsible", enumC37258n1.toString(), null, str, xx1Var, m206312J3(value), null, 68, null));
        C37288x1.m111477a(this.signalProvider, "payment_collapsible", new UpdateSignalPayload(null, enumC37258n1, null, null, m206312J3(value), this.bookingIdentifierId, 13, null));
        if (paymentMethodConfigurationInput != null) {
            m206320N4(paymentMethodConfigurationInput, interfaceC74589u, contextInput, str, xx1Var, function0);
            return Unit.f159932a;
        }
        Object objM206317L4 = m206317L4(interfaceC74589u, contextInput, value, str, xx1Var, function0, continuation);
        return objM206317L4 == C23268a.m68194g() ? objM206317L4 : Unit.f159932a;
    }

    @NotNull
    /* renamed from: P3 */
    public final InterfaceC5625s0<PaymentCompressedCtaState> m206323P3() {
        return this.compressedCtaState;
    }

    /* renamed from: P4 */
    public final boolean m206324P4(@NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        if (Intrinsics.m123810e(this.bookingIdentifierId, bookingIdentifier)) {
            return false;
        }
        this.bookingIdentifierId = bookingIdentifier;
        return true;
    }

    /* renamed from: Q4 */
    public final void m206325Q4() {
        C57482a c57482a;
        Map<String, ? extends Map<String, String>> linkedHashMap;
        PaymentCtaData paymentData;
        PaymentCtaData paymentData2;
        Map<String, Map<String, String>> mapM122881d;
        C57482a c57482a2;
        PaymentInstrumentElement value = this.paymentSelectedFOP.getValue();
        PaymentCompressedCtaState paymentCompressedCtaStateM122873a = null;
        CardDetails cardDetailsM179569s = (!Intrinsics.m123810e(value != null ? value.getViewType() : null, "newCardView") || (c57482a2 = this.securePaymentFields) == null) ? null : c57482a2.m179569s();
        this.newCardValidationStatus = Boolean.TRUE;
        InterfaceC5597e0<PaymentCompressedCtaState> interfaceC5597e0 = this._compressedCtaState;
        PaymentInstrumentElement value2 = this.paymentSelectedFOP.getValue();
        if (value2 != null) {
            PaymentCompressedCtaState value3 = this.compressedCtaState.getValue();
            if (value3 == null || (paymentData2 = value3.getPaymentData()) == null || (mapM122881d = paymentData2.m122881d()) == null || (linkedHashMap = C41077t.m123589B(mapM122881d)) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            String elementId = value2.getElementId();
            if (elementId == null) {
                elementId = "";
            }
            linkedHashMap.put(elementId, this.inputValueMapFlow.getValue());
            PaymentCompressedCtaState value4 = this._compressedCtaState.getValue();
            if (value4 != null) {
                PaymentCompressedCtaState value5 = this.compressedCtaState.getValue();
                paymentCompressedCtaStateM122873a = value4.m122873a((value5 == null || (paymentData = value5.getPaymentData()) == null) ? null : paymentData.m122879a(value2, linkedHashMap, cardDetailsM179569s), true, null, Integer.valueOf(C18515R.drawable.icon__check_circle));
            }
        }
        interfaceC5597e0.mo25601h(paymentCompressedCtaStateM122873a);
        PaymentInstrumentElement value6 = this.paymentSelectedFOP.getValue();
        if (value6 == null || (c57482a = this.securePaymentFields) == null) {
            return;
        }
        String elementId2 = value6.getElementId();
        c57482a.m179567D(elementId2 != null ? elementId2 : "");
    }

    @NotNull
    /* renamed from: R3 */
    public final InterfaceC5625s0<Map<String, String>> m206326R3() {
        return this.errorMessageFlow;
    }

    /* renamed from: R4 */
    public final void m206327R4(@NotNull String errorMessage) {
        PaymentCompressedCtaState value;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        PaymentInstrumentElement value2 = this.paymentSelectedFOP.getValue();
        if (!Intrinsics.m123810e(value2 != null ? value2.getViewType() : null, "newCardView") || (value = this.compressedCtaState.getValue()) == null || value.getIsValidated()) {
            return;
        }
        this.newCardValidationStatus = Boolean.FALSE;
        InterfaceC5597e0<PaymentCompressedCtaState> interfaceC5597e0 = this._compressedCtaState;
        PaymentCompressedCtaState value3 = this.compressedCtaState.getValue();
        interfaceC5597e0.mo25601h(value3 != null ? PaymentCompressedCtaState.m122872b(value3, null, false, errorMessage, Integer.valueOf(C18515R.drawable.icon__error), 1, null) : null);
    }

    /* renamed from: S3 */
    public final ValidationError m206328S3() {
        Iterator<T> it = this.formFieldList.iterator();
        while (it.hasNext()) {
            ValidationError validationError = this.errorFieldMap.get((String) it.next());
            if (validationError != null) {
                return validationError;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: T3 */
    public final FOPItemInput m206329T3(@NotNull PaymentInstrumentElement paymentInstrument, boolean isSelected) {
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
    /* renamed from: U3 */
    public final Function1<String, String> m206330U3() {
        return this.getSecureFieldValidationState;
    }

    /* renamed from: U4 */
    public final void m206331U4(@NotNull AbstractC76863d<PaymentModuleQuery.Data> result) {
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
    /* renamed from: V3 */
    public final InterfaceC5625s0<Map<String, String>> m206332V3() {
        return this.inputValueMapFlow;
    }

    @NotNull
    /* renamed from: W3 */
    public final Function2<String, String, Unit> m206333W3() {
        return this.onValueChange;
    }

    /* renamed from: W4 */
    public final void m206334W4(final InterfaceC74589u telemetryProvider, ContextInput context, final String checkoutSessionID, final xx1 lineOfBusiness, UpdatePaymentMethodMutationRequestInput updatePaymentMethodRequest, final Function0<Unit> onPaymentFormSubmissionSuccess) {
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleNetworkEvent("payment_collapsible", EnumC37258n1.f143142g.toString(), EnumC37261o1.f143154d, null, checkoutSessionID, lineOfBusiness, null, null, 200, null));
        C0083j.m233s3(this.sharedUIMutationViewModel, new UpdatePaymentMethodMutation(updatePaymentMethodRequest, context), null, new Function1() { // from class: ro1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206286X4(this.f264085d, telemetryProvider, checkoutSessionID, lineOfBusiness, onPaymentFormSubmissionSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: X3 */
    public final InterfaceC5625s0<List<PaymentCheckoutElement.FopModule>> m206335X3() {
        return this.paymentFormFlow;
    }

    /* renamed from: Y3 */
    public final Map<String, Object> m206336Y3(boolean isSavedCard, String paymentInstrumentType, String zipCodeSavedCard) throws MissingUserInputException {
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

    /* renamed from: Y4 */
    public final void m206337Y4(@NotNull final InterfaceC74589u telemetryProvider, @NotNull ContextInput context, @NotNull final PaymentInstrumentElement previousSelectedFOP, @NotNull PaymentInstrumentElement currentSelectedFOP, @NotNull final xx1 lineOfBusiness, @NotNull final Function0<Unit> openFopSelectionFailBottomSheet) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previousSelectedFOP, "previousSelectedFOP");
        Intrinsics.checkNotNullParameter(currentSelectedFOP, "currentSelectedFOP");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(openFopSelectionFailBottomSheet, "openFopSelectionFailBottomSheet");
        this.fopChangeStartTime = System.currentTimeMillis();
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._paymentFormLoadedState;
        Boolean bool = Boolean.FALSE;
        interfaceC5597e0.setValue(bool);
        this._paymentUIDataUpdatedPostMutationState.setValue(bool);
        this._paymentSelectedFOP.setValue(currentSelectedFOP);
        this.moduleUpdateStartTime = System.currentTimeMillis();
        C37256n c37256n = C37256n.f143137a;
        String str = this.sessionId;
        if (str == null) {
            str = "";
        }
        c37256n.m111428d(telemetryProvider, new ModuleUpdateInitiatedEvent("payment_collapsible", "fop_change", null, str, lineOfBusiness, m206312J3(currentSelectedFOP), null, 68, null));
        C0083j c0083j = this.sharedUIMutationViewModel;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m233s3(c0083j, new SelectPaymentMethodMutation(companion.m146518b(context), new SelectPaymentMethodRequestInput(new PaymentCheckoutIdentifierInput(companion.m146518b(this.sessionId), companion.m146518b(this.sessionToken)), C41063f.m123530q(m206329T3(currentSelectedFOP, true), m206329T3(previousSelectedFOP, false)))), null, new Function1() { // from class: ro1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65766p.m206287Z4(this.f264090d, previousSelectedFOP, openFopSelectionFailBottomSheet, telemetryProvider, lineOfBusiness, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: Z3 */
    public final InterfaceC5625s0<Boolean> m206338Z3() {
        return this.paymentFormLoadedState;
    }

    @NotNull
    /* renamed from: a4 */
    public final InterfaceC5625s0<PaymentInstrumentElement> m206339a4() {
        return this.paymentSelectedFOP;
    }

    /* renamed from: a5 */
    public final void m206340a5(Object payload) {
        if (payload == null) {
            m206311I4("load_reason_price_changed");
            return;
        }
        Map map = payload instanceof Map ? (Map) payload : null;
        if (map == null || !map.containsKey("moduleName")) {
            return;
        }
        if (Intrinsics.m123810e(map.get("moduleName"), "insurance")) {
            m206311I4("load_reason_insurance");
        } else {
            m206311I4("load_reason_price_changed");
        }
    }

    /* renamed from: b4, reason: from getter */
    public final PaymentTitle getPaymentTitle() {
        return this.paymentTitle;
    }

    @NotNull
    /* renamed from: c4 */
    public final InterfaceC5625s0<Boolean> m206342c4() {
        return this.paymentUIDataUpdatedPostMutationState;
    }

    @NotNull
    /* renamed from: e4 */
    public final Function1<String, Unit> m206343e4() {
        return this.setFormFieldOrder;
    }

    /* renamed from: f4, reason: from getter */
    public final boolean getShouldHidePaymentFields() {
        return this.shouldHidePaymentFields;
    }

    @NotNull
    /* renamed from: g4 */
    public final InterfaceC5625s0<Boolean> m206345g4() {
        return this.shouldOpenFullSheetOnUpdateFOPSuccess;
    }

    @NotNull
    /* renamed from: h4, reason: from getter */
    public final String getTrackingAgencySubtype() {
        return this.trackingAgencySubtype;
    }

    @NotNull
    /* renamed from: i4 */
    public final Function3<String, ValidationError, Boolean, Unit> m206347i4() {
        return this.updateErrorFieldsState;
    }

    @NotNull
    /* renamed from: j4 */
    public final Function2<String, String, Unit> m206348j4() {
        return this.updateErrorMessage;
    }

    @NotNull
    /* renamed from: k4 */
    public final Function1<Boolean, Unit> m206349k4() {
        return this.updatePaymentFormLoadedFlow;
    }

    /* renamed from: l4 */
    public final UpdatePaymentMethodMutationRequestInput m206350l4(PaymentMethodConfigurationInput paymentMethodConfigurationInput, Map<String, ? extends Object> nonPCIData) throws ApiFailedException {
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
        return m206359v4(fOPItemInput, (String) nonPCIData.get("customer_address_postal_code"));
    }

    /* renamed from: m4 */
    public final void m206351m4(InterfaceC74589u telemetryProvider, AbstractC76863d<CreatePaymentTokenizationMutation.Data> result, Map<String, Object> nonPCIData, ContextInput context, String checkoutSessionID, PaymentInstrumentElement selectedFop, xx1 lineOfBusiness, Function0<Unit> onPaymentFormSubmissionSuccess) {
        if (result instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c == null) {
                listM240754c = C41063f.m123527n();
            }
            m206356r4(telemetryProvider, listM240754c, error.getThrowable(), checkoutSessionID, lineOfBusiness, EnumC37258n1.f143141f);
            return;
        }
        if (result instanceof AbstractC76863d.Loading) {
            return;
        }
        if (!(result instanceof AbstractC76863d.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleNetworkEvent("payment_collapsible", EnumC37258n1.f143141f.toString(), EnumC37261o1.f143155e, null, checkoutSessionID, lineOfBusiness, null, null, 200, null));
        AbstractC76863d.Success success = (AbstractC76863d.Success) result;
        nonPCIData.put("instrument_token", ((CreatePaymentTokenizationMutation.Data) success.mo240752a()).getCreatePaymentTokenization().getStoredInstrumentToken());
        PaymentInstrumentElement.StoredCardConfig storedCardConfig = selectedFop.getStoredCardConfig();
        String postalCode = storedCardConfig != null ? storedCardConfig.getPostalCode() : null;
        if (postalCode == null) {
            postalCode = "";
        }
        nonPCIData.put("customer_address_postal_code", postalCode);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(telemetryProvider, context, nonPCIData, Intrinsics.m123810e(selectedFop.getViewType(), "savedCardViewWithNoCvv") ? ((CreatePaymentTokenizationMutation.Data) success.mo240752a()).getCreatePaymentTokenization().getStoredInstrumentToken() : null, checkoutSessionID, lineOfBusiness, selectedFop, onPaymentFormSubmissionSuccess, null), 3, null);
    }

    /* renamed from: n4 */
    public final void m206352n4(InterfaceC74589u telemetryProvider, OkHttpClient okHttpClient, InterfaceC85381a secureApolloClient) throws RequiredDataMissingInQueryException {
        C57482a c57482aM179586j;
        try {
            SecurePaymentModuleData securePaymentModuleData = this.securePaymentModuleData;
            if (securePaymentModuleData == null || (c57482aM179586j = C57482a.INSTANCE.m179586j(okHttpClient, secureApolloClient, securePaymentModuleData, true)) == null) {
                throw new RequiredDataMissingInQueryException("securePaymentFields is null");
            }
            this.securePaymentFields = c57482aM179586j;
        } catch (Exception e14) {
            C62774z0.m195546b(e14, this.sessionId, telemetryProvider, this.signalProvider, null, null, "payment_collapsible", this.bookingIdentifierId, 48, null);
        }
    }

    /* renamed from: o4 */
    public final void m206353o4(@NotNull AbstractC26144b<Checkout> launcher, Object smartformDetails) {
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

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        C57482a c57482a = this.securePaymentFields;
        if (c57482a != null) {
            c57482a.m179576z();
        }
    }

    /* renamed from: p4 */
    public final void m206354p4(InterfaceC74589u telemetryProvider, xx1 lineOfBusiness, String failureReason, List<String> errors) {
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._paymentFormLoadedState;
        Boolean bool = Boolean.TRUE;
        interfaceC5597e0.setValue(bool);
        PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
        if (Intrinsics.m123810e(value != null ? value.getViewType() : null, "newCardView")) {
            this._shouldOpenFullSheetOnUpdateFOPSuccess.mo25601h(bool);
        } else {
            this._shouldOpenFullSheetOnUpdateFOPSuccess.mo25601h(Boolean.FALSE);
        }
        C37256n c37256n = C37256n.f143137a;
        String str = this.sessionId;
        if (str == null) {
            str = "";
        }
        c37256n.m111428d(telemetryProvider, new ModuleUpdateFailureEvent("payment_collapsible", "fop_change", null, str, lineOfBusiness, errors, failureReason, m206312J3(this._paymentSelectedFOP.getValue()), 4, null));
    }

    /* renamed from: q4 */
    public final void m206355q4(InterfaceC74589u telemetryProvider, xx1 lineOfBusiness, PaymentCheckoutElement paymentElement) throws RequiredDataMissingInQueryException {
        String fopId;
        String elementId;
        String rawValue;
        String viewType;
        lq2 state;
        PaymentInstrumentElement paymentInstrumentElementM232817g = C73804f.m232817g(paymentElement.m188023a());
        C37256n c37256n = C37256n.f143137a;
        String str = this.sessionId;
        c37256n.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("payment_collapsible", "fop_change", null, str == null ? "" : str, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, m206312J3(paymentInstrumentElementM232817g), 4, null));
        String elementId2 = paymentInstrumentElementM232817g != null ? paymentInstrumentElementM232817g.getElementId() : null;
        PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
        if (!Intrinsics.m123810e(elementId2, value != null ? value.getElementId() : null)) {
            String str2 = this.sessionId;
            c37256n.m111428d(telemetryProvider, new PaymentSelectedFOPMismatch("payment_collapsible", "fop_change", null, str2 == null ? "" : str2, lineOfBusiness, 4, null));
            PaymentInstrumentElement value2 = this._paymentSelectedFOP.getValue();
            if (Intrinsics.m123810e(value2 != null ? value2.getViewType() : null, "newCardView")) {
                this._shouldOpenFullSheetOnUpdateFOPSuccess.mo25601h(Boolean.FALSE);
            }
        }
        this._paymentSelectedFOP.setValue(paymentInstrumentElementM232817g);
        PaymentInstrumentElement value3 = this._paymentSelectedFOP.getValue();
        if (Intrinsics.m123810e(value3 != null ? value3.getViewType() : null, "newCardView")) {
            this._shouldOpenFullSheetOnUpdateFOPSuccess.mo25601h(Boolean.TRUE);
        }
        this.resetInputValueAndErrorMap.invoke();
        m206316L3();
        this.updateUIForSelectedFormOfPayment.invoke(paymentElement.m188023a());
        m206360w4();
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
        c37256n.m111428d(telemetryProvider, new BreadCrumbLogEvent("payment_collapsible", "updated_fop", null, str4, lineOfBusiness, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("viewType", str5)), 4, null));
        this._paymentUIDataUpdatedPostMutationState.setValue(Boolean.TRUE);
        this.signalProvider.publish(new C37262p("payment_collapsible", new CheckoutPlatformUpdateData(paymentInstrumentElementM232817g != null ? paymentInstrumentElementM232817g.getPaymentMethodUrn() : null, false, false, 6, null)));
    }

    /* renamed from: r4 */
    public final void m206356r4(InterfaceC74589u telemetryProvider, List<EGError> errors, Throwable throwable, String checkoutSessionID, xx1 lineOfBusiness, EnumC37258n1 operationName) {
        String message;
        C37256n c37256n = C37256n.f143137a;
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
        c37256n.m111427b(telemetryProvider, new ModuleUpdateFailureEvent("payment_collapsible", string, null, checkoutSessionID, lineOfBusiness, arrayList, message, m206312J3(this._paymentSelectedFOP.getValue()), 4, null), throwable);
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        EGError eGError = (EGError) CollectionsKt.firstOrNull(errors);
        interfaceC77835d.publish(new C37281v0("payment_collapsible", new UpdateSignalPayload(null, operationName, eGError != null ? eGError.getMessage() : null, throwable, null, this.bookingIdentifierId, 17, null)));
        InterfaceC77835d interfaceC77835d2 = this.signalProvider;
        PaymentInstrumentElement value = this._paymentSelectedFOP.getValue();
        interfaceC77835d2.publish(new C37262p("payment", new CheckoutPlatformUpdateData(value != null ? value.getPaymentMethodUrn() : null, false, false, 4, null)));
    }

    /* renamed from: s4 */
    public final void m206357s4(InterfaceC74589u telemetryProvider, String checkoutSessionID, xx1 lineOfBusiness) {
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("payment_collapsible", EnumC37258n1.f143142g.toString(), null, checkoutSessionID, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, m206312J3(this._paymentSelectedFOP.getValue()), 4, null));
        this.signalProvider.publish(new C37287x0("payment_collapsible", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, m206312J3(this._paymentSelectedFOP.getValue()), this.bookingIdentifierId, 13, null)));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(4:12|67|13|14)(2:17|18))(3:19|71|(4:21|(1:23)(1:24)|25|(1:27)(1:28))(15:33|34|(1:36)(1:37)|38|39|69|40|(1:42)(1:45)|(1:49)(1:48)|50|51|65|52|63|64))|29|69|40|(0)(0)|(5:49|50|51|65|52)(0)|63|64|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0125, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0120 A[Catch: Exception -> 0x0125, TryCatch #2 {Exception -> 0x0125, blocks: (B:40:0x0102, B:42:0x0120, B:48:0x012f, B:50:0x013c, B:49:0x0138, B:45:0x0127), top: B:69:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127 A[Catch: Exception -> 0x0125, TryCatch #2 {Exception -> 0x0125, blocks: (B:40:0x0102, B:42:0x0120, B:48:0x012f, B:50:0x013c, B:49:0x0138, B:45:0x0127), top: B:69:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0138 A[Catch: Exception -> 0x0125, TryCatch #2 {Exception -> 0x0125, blocks: (B:40:0x0102, B:42:0x0120, B:48:0x012f, B:50:0x013c, B:49:0x0138, B:45:0x0127), top: B:69:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* renamed from: u4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m206358u4(tz2.InterfaceC74589u r32, md0.ContextInput r33, java.util.Map<java.lang.String, ? extends java.lang.Object> r34, java.lang.String r35, java.lang.String r36, md0.xx1 r37, boolean r38, java.lang.String r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.coroutines.Continuation<? super kotlin.Unit> r41) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ro1.C65766p.m206358u4(tz2.u, md0.u40, java.util.Map, java.lang.String, java.lang.String, md0.xx1, boolean, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: v4 */
    public final UpdatePaymentMethodMutationRequestInput m206359v4(FOPItemInput fopItemInput, String zipCode) throws ApiFailedException {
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

    /* renamed from: w4 */
    public final void m206360w4() throws RequiredDataMissingInQueryException {
        m206305B4();
        m206304A4();
    }

    /* renamed from: x4 */
    public final void m206361x4() {
        this.signalProvider.publish(new C37206a1("payment_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 0, this.bookingIdentifierId, 1, null)));
    }

    /* renamed from: z4 */
    public final void m206362z4() {
        C57482a c57482a;
        PaymentCtaData paymentData;
        Map<String, Map<String, String>> mapM122881d;
        PaymentCompressedCtaState value = this.compressedCtaState.getValue();
        Map<String, String> map = null;
        map = null;
        map = null;
        if (value != null && (paymentData = value.getPaymentData()) != null && (mapM122881d = paymentData.m122881d()) != null) {
            PaymentInstrumentElement value2 = this.paymentSelectedFOP.getValue();
            map = mapM122881d.get(value2 != null ? value2.getElementId() : null);
        }
        Map<String, String> mapM123589B = C41077t.m123589B(this._inputValueMapState.getValue());
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapM123589B.put(entry.getKey(), entry.getValue());
                this._inputValueMapState.mo25601h(mapM123589B);
            }
        } else {
            this._inputValueMapState.mo25601h(C41077t.m123590j());
        }
        this._inputValueErrorState.mo25601h(C41077t.m123590j());
        PaymentInstrumentElement value3 = this.paymentSelectedFOP.getValue();
        if (value3 == null || (c57482a = this.securePaymentFields) == null) {
            return;
        }
        String elementId = value3.getElementId();
        if (elementId == null) {
            elementId = "";
        }
        c57482a.m179564A(elementId);
    }
}

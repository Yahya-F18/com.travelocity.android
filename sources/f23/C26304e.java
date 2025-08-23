package f23;

import a13.InterfaceC0113a;
import android.os.CountDownTimer;
import androidx.compose.material.C2749h3;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import b23.AbstractC5920q0;
import b23.C5887a;
import b23.C5891c;
import b23.C5893d;
import b23.C5894d0;
import b23.C5895e;
import b23.C5896e0;
import b23.C5897f;
import b23.C5900g0;
import b23.C5903i;
import b23.C5904i0;
import b23.C5905j;
import b23.C5906j0;
import b23.C5907k;
import b23.C5908k0;
import b23.C5909l;
import b23.C5912m0;
import b23.C5915o;
import b23.C5919q;
import b23.C5921r;
import b23.C5922r0;
import b23.C5923s;
import b23.C5924s0;
import b23.C5925t;
import b23.C5926u;
import b23.C5927v;
import b23.C5928w;
import b23.C5929x;
import b23.C5930y;
import b23.C5931z;
import c23.AbstractC7438e;
import c23.C7435b;
import c23.C7436c;
import c23.C7437d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ClickStreamEventConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.salesforce.marketingcloud.messages.iam.C20236j;
import d13.C21124n;
import d13.C21125o;
import d13.C21126p;
import d13.C21127q;
import d13.C21128r;
import d13.C21130t;
import d23.EnumC21203e;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import du3.C23268a;
import e23.AbstractC23885a;
import e23.InterfaceC23888d;
import f23.InterfaceC26302c;
import g23.MigrationIdentifiers;
import g23.MigrationParams;
import h23.InterfaceC31268a;
import i23.C33539a;
import i23.C33540b;
import i23.C33541c;
import i23.C33542d;
import io.ably.lib.transport.Defaults;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import j03.CreateSocialSessionMutation;
import j03.IdentityFormSubmitMutation;
import j03.IdentityLayoutQuery;
import j03.InterfaceC35906e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.C33721b0;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import ma.InterfaceC46486m0;
import n03.C53529c;
import n03.C53530d;
import n13.C53608a;
import o03.ClickStreamAnalytics;
import o03.ClickstreamAnalyticsData;
import o03.ClientSideImpressionAnalytics;
import o03.ErrorFieldSummary;
import o03.IdentityATOWidgetAction;
import o03.IdentityAnalyticsOutcomeEvent;
import o03.IdentityCSRFAtoAction;
import o03.IdentityCaptchaArkoseMobileAppWidgetAction;
import o03.IdentityCaptchaSafetyNetAndroidWidgetAction;
import o03.IdentityErrorResponse;
import o03.IdentityOneTapSelection;
import o03.IdentityOtherOptionsSignInAction;
import o03.IdentityResendButton;
import o03.IdentityResponse;
import o03.IdentityRetrieveATOResponse;
import o03.IdentitySaveCredentialsInputIdsMapping;
import o03.IdentitySocialButton;
import o03.IdentitySocialSubmitAction;
import o03.IdentitySubmitAction;
import o03.IdentitySuccessResponse;
import o03.IdentityTrustWidgetAction;
import o03.Layout;
import o03.SessionAction;
import o03.SocialSessionFailureResponse;
import o03.SocialSessionResponse;
import o03.SocialSessionSuccessResponse;
import o03.TravelerLoyaltyMembershipInfo;
import o03.TravelerProfile;
import o03.Validations;
import o13.InterfaceC56825b;
import org.jetbrains.annotations.NotNull;
import p13.InterfaceC59321a;
import p760y0.SnapshotStateMap;
import r03.C63528a;
import r03.C63529b;
import r03.C63530c;
import r03.C63531d;
import r03.C63535h;
import t03.AbstractC71317s;
import t03.C71301c;
import t03.C71303e;
import t03.C71306h;
import t03.C71320v;
import t03.EnumC71299a;
import t03.EnumC71302d;
import t03.InterfaceC71309k;
import t03.ULProfile;
import t03.ULUserSession;
import v03.C76996b;
import v03.C76998d;
import v03.C77009o;
import v03.C77013s;
import v03.EnumC77007m;
import v03.EnumC77014t;
import v03.ErrorData;
import v03.EventData;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77005k;
import v03.InterfaceC77010p;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;
import v13.AbstractC77121m;
import v13.AbstractC77125q;
import v13.ButtonModel;
import v13.C77120l;
import v13.C77126r;
import v13.CenteredSheetInfoModel;
import v13.ErrorDialog;
import v13.HttpURI;
import v13.InputModel;
import v13.InterfaceC77110b;
import v13.InterfaceC77117i;
import v13.PartialErrorData;
import w13.AbstractC78679h;
import w13.C78680i;
import x03.EnumC81292f2;
import x03.EnumC81306i1;
import x03.EnumC81326m1;
import x03.EnumC81345q0;
import x03.IdentityAccountTakeOverInput;
import x03.IdentitySocialInput;
import x03.OpenIdConnectInput;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import y13.C84666e;
import z13.C86527e;
import z13.C86528f;

/* compiled from: IdentityViewModelImp.kt */
@Metadata(m122959d1 = {"\u0000ú\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ó\u00012\u00020\u00012\u00020\u0002:\u0002Ò\u0003B\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010%\u001a\u00020$2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020$2\u0006\u0010(\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020$2\u0006\u0010(\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010-J\u001f\u00101\u001a\u00020$2\u0006\u0010(\u001a\u00020+2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020$2\u0006\u0010(\u001a\u00020+H\u0002¢\u0006\u0004\b3\u0010-J\u000f\u00104\u001a\u00020$H\u0002¢\u0006\u0004\b4\u00105JX\u0010A\u001a\u00020$2\b\u00107\u001a\u0004\u0018\u0001062\b\b\u0002\u00108\u001a\u00020\"2\b\b\u0002\u00109\u001a\u00020\"2)\u0010@\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020<\u0018\u00010;¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020$0:H\u0002¢\u0006\u0004\bA\u0010BJ\u001d\u0010F\u001a\u00020$2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020D0CH\u0002¢\u0006\u0004\bF\u0010GJ!\u0010K\u001a\u00020$2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u000206H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010Q\u001a\u00020$2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020$2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ+\u0010Z\u001a\u00020$2\b\u0010X\u001a\u0004\u0018\u00010W2\b\u0010Y\u001a\u0004\u0018\u0001062\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bZ\u0010[J\u0019\u0010^\u001a\u0004\u0018\u0001062\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u0004\u0018\u0001062\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b`\u0010_J#\u0010b\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060a2\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020$2\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\bd\u0010eJ!\u0010h\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u00010g*\u00020fH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\bk\u0010lJ\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\bm\u0010nJ_\u0010x\u001a\u00020$2\b\u0010p\u001a\u0004\u0018\u00010o2\b\u0010r\u001a\u0004\u0018\u00010q2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s2\u0018\u0010v\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0;\u0012\u0004\u0012\u00020$0:2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020$0:H\u0002¢\u0006\u0004\bx\u0010yJ+\u0010|\u001a\u00020$2\u0006\u0010{\u001a\u00020z2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020$0:H\u0002¢\u0006\u0004\b|\u0010}Jh\u0010\u007f\u001a\u00020$2\u0006\u0010~\u001a\u0002062\b\u0010p\u001a\u0004\u0018\u00010o2\b\u0010r\u001a\u0004\u0018\u00010q2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s2\u0018\u0010v\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0;\u0012\u0004\u0012\u00020$0:2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020$0:H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J(\u0010\u0083\u0001\u001a\u000f\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060\u0082\u00012\u0007\u0010\u0081\u0001\u001a\u00020zH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001Jw\u0010\u008e\u0001\u001a\u00020$2\u0013\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060a2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020t0;2\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u0001062\u0007\u0010\u0089\u0001\u001a\u0002062\u0007\u0010\u008a\u0001\u001a\u0002062\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\"\u0010\u0092\u0001\u001a\u00020\"2\u000e\u0010E\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J[\u0010\u0097\u0001\u001a\u00020$2\u0012\b\u0002\u0010E\u001a\f\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u0090\u00012\u000b\b\u0002\u0010\u0088\u0001\u001a\u0004\u0018\u0001062\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u0001062\u0007\u0010\u0094\u0001\u001a\u0002062\u0010\u0010\u0096\u0001\u001a\u000b\u0012\u0004\u0012\u00020$\u0018\u00010\u0095\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J6\u0010\u009a\u0001\u001a\u00020$2\r\u0010E\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010C2\t\u0010\u0099\u0001\u001a\u0004\u0018\u0001062\u0007\u0010\u0089\u0001\u001a\u000206H\u0082@¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J#\u0010\u009d\u0001\u001a\u00020$2\u000e\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u0091\u00010CH\u0082@¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J'\u0010 \u0001\u001a\u0002062\u0013\u0010\u009f\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060aH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\u0011\u0010¢\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b¢\u0001\u00105J0\u0010¥\u0001\u001a\u00020$2\b\u0010¤\u0001\u001a\u00030£\u00012\t\u0010\u0099\u0001\u001a\u0004\u0018\u0001062\u0007\u0010\u0089\u0001\u001a\u000206H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001d\u0010§\u0001\u001a\u00020$2\b\u0010¤\u0001\u001a\u00030£\u0001H\u0082@¢\u0006\u0006\b§\u0001\u0010¨\u0001J'\u0010¬\u0001\u001a\u00020$2\b\u0010ª\u0001\u001a\u00030©\u00012\t\u0010«\u0001\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J1\u0010¯\u0001\u001a\u00020$2\t\u0010\u0099\u0001\u001a\u0004\u0018\u0001062\t\u0010®\u0001\u001a\u0004\u0018\u0001062\u0007\u0010\u0089\u0001\u001a\u000206H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001b\u0010²\u0001\u001a\u00020$2\u0007\u0010±\u0001\u001a\u00020jH\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001b\u0010µ\u0001\u001a\u00030´\u00012\u0006\u0010J\u001a\u000206H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0011\u0010·\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b·\u0001\u00105J\u0011\u0010¸\u0001\u001a\u00020$H\u0002¢\u0006\u0005\b¸\u0001\u00105J\u0012\u0010¹\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0012\u0010»\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b»\u0001\u0010º\u0001J\u0012\u0010¼\u0001\u001a\u00020\"H\u0002¢\u0006\u0006\b¼\u0001\u0010º\u0001J\u001a\u0010½\u0001\u001a\u00020/2\u0006\u00100\u001a\u000206H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J$\u0010Á\u0001\u001a\u00020$2\u0007\u0010¿\u0001\u001a\u00020\u001f2\u0007\u0010(\u001a\u00030À\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0011\u0010Ã\u0001\u001a\u00020$H\u0016¢\u0006\u0005\bÃ\u0001\u00105J\u0011\u0010Ä\u0001\u001a\u00020$H\u0016¢\u0006\u0005\bÄ\u0001\u00105J\u0011\u0010Å\u0001\u001a\u00020$H\u0016¢\u0006\u0005\bÅ\u0001\u00105J&\u0010É\u0001\u001a\u00020$2\b\u0010Ç\u0001\u001a\u00030Æ\u00012\b\u0010È\u0001\u001a\u00030Æ\u0001H\u0016¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u0011\u0010Ë\u0001\u001a\u00020$H\u0016¢\u0006\u0005\bË\u0001\u00105J\u001c\u0010Î\u0001\u001a\u00020$2\b\u0010Í\u0001\u001a\u00030Ì\u0001H\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001c\u0010Ò\u0001\u001a\u00020$2\b\u0010Ñ\u0001\u001a\u00030Ð\u0001H\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0013\u0010Õ\u0001\u001a\u00030Ô\u0001H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J6\u0010Ù\u0001\u001a\u00020$2\u0006\u0010J\u001a\u0002062\b\u0010E\u001a\u0004\u0018\u0001062\u0010\u0010Ø\u0001\u001a\u000b\u0012\u0005\u0012\u00030×\u0001\u0018\u00010;H\u0016¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001d\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u00012\u0006\u0010J\u001a\u000206H\u0016¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\"\u0010Þ\u0001\u001a\u00020$2\u0006\u0010J\u001a\u0002062\u0006\u0010E\u001a\u000206H\u0016¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0019\u0010á\u0001\u001a\t\u0012\u0004\u0012\u0002060à\u0001H\u0016¢\u0006\u0006\bá\u0001\u0010â\u0001J\u001a\u0010ã\u0001\u001a\u00020$2\u0006\u0010J\u001a\u000206H\u0016¢\u0006\u0006\bã\u0001\u0010ä\u0001J-\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060a2\r\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u0002060;H\u0016¢\u0006\u0006\bå\u0001\u0010æ\u0001Jo\u0010î\u0001\u001a\u00020$2\u0006\u0010J\u001a\u0002062\r\u0010ç\u0001\u001a\b\u0012\u0004\u0012\u0002060;2\r\u0010è\u0001\u001a\b\u0012\u0004\u0012\u0002060;2\r\u0010é\u0001\u001a\b\u0012\u0004\u0012\u0002060;2\b\u0010]\u001a\u0004\u0018\u00010f2\n\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00012\u0007\u0010ì\u0001\u001a\u00020\"2\u0007\u0010í\u0001\u001a\u00020\"H\u0016¢\u0006\u0006\bî\u0001\u0010ï\u0001J\u001c\u0010ð\u0001\u001a\u0004\u0018\u00010H2\u0006\u0010J\u001a\u000206H\u0016¢\u0006\u0006\bð\u0001\u0010ñ\u0001J;\u0010ó\u0001\u001a\u00020$2\u0006\u0010J\u001a\u0002062\t\u0010ò\u0001\u001a\u0004\u0018\u00010f2\t\u0010ì\u0001\u001a\u0004\u0018\u00010\"2\t\u0010í\u0001\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0006\bó\u0001\u0010ô\u0001J<\u0010ö\u0001\u001a\u00020$2\u0007\u0010]\u001a\u00030õ\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0088\u0001\u001a\u0002062\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J0\u0010û\u0001\u001a\u00020$2\b\u0010ù\u0001\u001a\u00030ø\u00012\b\u0010ú\u0001\u001a\u00030Æ\u00012\b\u0010(\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0006\bû\u0001\u0010ü\u0001J\u001a\u0010ý\u0001\u001a\u00020$2\u0006\u0010J\u001a\u000206H\u0016¢\u0006\u0006\bý\u0001\u0010ä\u0001J\u0012\u0010þ\u0001\u001a\u00020\"H\u0016¢\u0006\u0006\bþ\u0001\u0010º\u0001J\u0012\u0010ÿ\u0001\u001a\u00020\"H\u0016¢\u0006\u0006\bÿ\u0001\u0010º\u0001J\u0012\u0010\u0080\u0002\u001a\u00020\"H\u0016¢\u0006\u0006\b\u0080\u0002\u0010º\u0001J\u0011\u0010\u0081\u0002\u001a\u00020$H\u0016¢\u0006\u0005\b\u0081\u0002\u00105J8\u0010\u0086\u0002\u001a\u00020$2\b\u0010\u0083\u0002\u001a\u00030\u0082\u00022\b\u0010\u0085\u0002\u001a\u00030\u0084\u00022\b\u0010Y\u001a\u0004\u0018\u0001062\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002JW\u0010\u008a\u0002\u001a\u00020$2\u0006\u0010]\u001a\u00020\\2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0088\u0002\u001a\u00020\"2\t\u0010\u0088\u0001\u001a\u0004\u0018\u0001062\u000f\u0010\u0089\u0002\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002JY\u0010\u008c\u0002\u001a\u00020$2\u0006\u0010]\u001a\u00020\\2\u0018\u0010v\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0;\u0012\u0004\u0012\u00020$0:2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020$0:2\u000f\u0010\u0089\u0002\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0016¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002JQ\u0010\u008e\u0002\u001a\u00020$2\u0018\u0010v\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0;\u0012\u0004\u0012\u00020$0:2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020$0:2\u000f\u0010\u0089\u0002\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010;H\u0016¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\u0011\u0010\u0090\u0002\u001a\u00020$H\u0016¢\u0006\u0005\b\u0090\u0002\u00105J\u001a\u0010\u0091\u0002\u001a\u00020\"2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J\u001b\u0010\u0094\u0002\u001a\u00020$2\u0007\u0010(\u001a\u00030\u0093\u0002H\u0016¢\u0006\u0006\b\u0094\u0002\u0010\u0095\u0002J\u0011\u0010\u0096\u0002\u001a\u00020$H\u0016¢\u0006\u0005\b\u0096\u0002\u00105J\u001c\u0010\u0099\u0002\u001a\u00020$2\b\u0010\u0098\u0002\u001a\u00030\u0097\u0002H\u0016¢\u0006\u0006\b\u0099\u0002\u0010\u009a\u0002J\u001c\u0010\u009b\u0002\u001a\u00020$2\b\u0010\u0098\u0002\u001a\u00030\u0097\u0002H\u0016¢\u0006\u0006\b\u009b\u0002\u0010\u009a\u0002J\u001e\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u0097\u00022\u0007\u0010\u009c\u0002\u001a\u000206H\u0016¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\u0011\u0010\u009f\u0002\u001a\u00020$H\u0016¢\u0006\u0005\b\u009f\u0002\u00105J\u0011\u0010 \u0002\u001a\u00020$H\u0016¢\u0006\u0005\b \u0002\u00105J\u0012\u0010¡\u0002\u001a\u000206H\u0016¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u0012\u0010£\u0002\u001a\u000206H\u0016¢\u0006\u0006\b£\u0002\u0010¢\u0002R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010¦\u0002R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010±\u0002R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0002\u0010³\u0002R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010µ\u0002R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010·\u0002R\u001e\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¸\u0002\u0010¹\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0002\u0010½\u0002R,\u0010Å\u0002\u001a\u0005\u0018\u00010¾\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¿\u0002\u0010À\u0002\u001a\u0006\bÁ\u0002\u0010Â\u0002\"\u0006\bÃ\u0002\u0010Ä\u0002R,\u0010Í\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÇ\u0002\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010Ì\u0002R,\u0010Õ\u0002\u001a\u0005\u0018\u00010Î\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÏ\u0002\u0010Ð\u0002\u001a\u0006\bÑ\u0002\u0010Ò\u0002\"\u0006\bÓ\u0002\u0010Ô\u0002R,\u0010Ý\u0002\u001a\u0005\u0018\u00010Ö\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b×\u0002\u0010Ø\u0002\u001a\u0006\bÙ\u0002\u0010Ú\u0002\"\u0006\bÛ\u0002\u0010Ü\u0002R,\u0010å\u0002\u001a\u0005\u0018\u00010Þ\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bß\u0002\u0010à\u0002\u001a\u0006\bá\u0002\u0010â\u0002\"\u0006\bã\u0002\u0010ä\u0002R$\u0010é\u0002\u001a\u000f\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020H0æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0002\u0010è\u0002R%\u0010ë\u0002\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0005\u0012\u00030\u0097\u00020æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0002\u0010è\u0002R\u001c\u0010î\u0002\u001a\u0005\u0018\u00010ì\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010í\u0002R,\u0010ö\u0002\u001a\u0005\u0018\u00010ï\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bð\u0002\u0010ñ\u0002\u001a\u0006\bò\u0002\u0010ó\u0002\"\u0006\bô\u0002\u0010õ\u0002R%\u0010ø\u0002\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0005\u0012\u00030Û\u00010æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0002\u0010è\u0002R\u0018\u0010ú\u0002\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0002\u0010ù\u0002R\u0019\u0010ü\u0002\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0002\u0010ý\u0001R6\u0010\u0084\u0003\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0ý\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bþ\u0002\u0010ÿ\u0002\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003\"\u0006\b\u0082\u0003\u0010\u0083\u0003R&\u0010\u0087\u0003\u001a\t\u0012\u0004\u0012\u00020\"0ý\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0085\u0003\u0010ÿ\u0002\u001a\u0006\b\u0086\u0003\u0010\u0081\u0003R&\u0010\u008a\u0003\u001a\t\u0012\u0004\u0012\u00020\"0ý\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0088\u0003\u0010ÿ\u0002\u001a\u0006\b\u0089\u0003\u0010\u0081\u0003R1\u0010\u008d\u0003\u001a\n\u0012\u0005\u0012\u00030Æ\u00010ý\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010ÿ\u0002\u001a\u0006\b\u008b\u0003\u0010\u0081\u0003\"\u0006\b\u008c\u0003\u0010\u0083\u0003R1\u0010\u0094\u0003\u001a\n\u0012\u0005\u0012\u00030\u008e\u00030à\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008f\u0003\u0010\u0090\u0003\u001a\u0006\b\u0091\u0003\u0010â\u0001\"\u0006\b\u0092\u0003\u0010\u0093\u0003R)\u0010\u0099\u0003\u001a\u0002068\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0095\u0003\u0010\u0096\u0003\u001a\u0006\b\u0097\u0003\u0010¢\u0002\"\u0006\b\u0098\u0003\u0010ä\u0001R\u001e\u0010\u009d\u0003\u001a\t\u0012\u0004\u0012\u00020\\0\u009a\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u009c\u0003R,\u0010¥\u0003\u001a\u0005\u0018\u00010\u009e\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u009f\u0003\u0010 \u0003\u001a\u0006\b¡\u0003\u0010¢\u0003\"\u0006\b£\u0003\u0010¤\u0003R,\u0010\u00ad\u0003\u001a\u0005\u0018\u00010¦\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b§\u0003\u0010¨\u0003\u001a\u0006\b©\u0003\u0010ª\u0003\"\u0006\b«\u0003\u0010¬\u0003R)\u0010°\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010®\u00030à\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b \u0002\u0010\u0090\u0003\u001a\u0006\b¯\u0003\u0010â\u0001R,\u0010·\u0003\u001a\u0005\u0018\u00010±\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b²\u0003\u0010³\u0003\u001a\u0006\b´\u0003\u0010µ\u0003\"\u0006\b§\u0003\u0010¶\u0003R\u001f\u0010¼\u0003\u001a\n\u0012\u0005\u0012\u00030¹\u00030¸\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0003\u0010»\u0003R\u0018\u0010À\u0003\u001a\u00030½\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0003\u0010¿\u0003R\u001e\u0010Ä\u0003\u001a\t\u0012\u0005\u0012\u00030Á\u00030s8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0003\u0010Ã\u0003R\u001e\u0010Æ\u0003\u001a\t\u0012\u0004\u0012\u0002060à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0003\u0010\u0090\u0003R7\u0010Ê\u0003\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002060;\u0012\n\u0012\b\u0012\u0004\u0012\u0002060;0:8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bº\u0002\u0010Ç\u0003\u001a\u0006\bÈ\u0003\u0010É\u0003R,\u0010Ì\u0003\u001a\u0005\u0018\u00010Ë\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÌ\u0003\u0010Í\u0003\u001a\u0006\bÎ\u0003\u0010Ï\u0003\"\u0006\bÐ\u0003\u0010Ñ\u0003¨\u0006Ó\u0003"}, m122960d2 = {"Lf23/e;", "Landroidx/lifecycle/d1;", "Lf23/c;", "La13/a;", "socialModule", "Lj03/e;", "networkingModule", "Le23/d;", "recaptchaClient", "Lv03/a;", "analyticsProvider", "Lv03/c;", "clickStreamAnalyticsProvider", "Lv03/r;", "telemetryProvider", "Ld23/g;", "trustWidgetProvider", "Ld23/i;", "performanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Lxv3/k0;", "ioDispatcher", "Ly13/e;", "resourceHelper", "Ld23/b;", "migrationProvider", "<init>", "(La13/a;Lj03/e;Le23/d;Lv03/a;Lv03/c;Lv03/r;Ld23/g;Ld23/i;Lv03/u;Ld23/c;Lxv3/k0;Ly13/e;Ld23/b;)V", "Ld23/e;", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "", "isSingleTop", "", "B4", "(Ld23/e;Ld23/e;Z)V", "Lh23/a$e;", "action", "b5", "(Lh23/a$e;)V", "Lh23/a$b;", "p4", "(Lh23/a$b;)V", "M4", "Lt03/d;", "successType", "N4", "(Lh23/a$b;Lt03/d;)V", "D4", "a5", "()V", "", "layoutStr", "isButtonClicked", "alwaysRequestCSRF", "Lkotlin/Function1;", "", "Lo03/d1;", "Lkotlin/ParameterName;", "name", "atoActions", "onReceiveAtoActions", "Z3", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;)V", "Lt03/s;", "Lj03/c$b;", "value", "P4", "(Lt03/s;)V", "Lv13/a;", "buttonModel", "id", "E4", "(Lv13/a;Ljava/lang/String;)V", "Lx03/m1;", "loginType", "Lv03/j;", "error", "Q4", "(Lx03/m1;Lv03/j;)V", "Lo03/n;", "clickStreamAnalytics", "O4", "(Lo03/n;)V", "Lo03/e9;", ReqResponseLog.KEY_RESPONSE, "nonce", "K4", "(Lo03/e9;Ljava/lang/String;Lx03/m1;)V", "", "submitAction", "g4", "(Ljava/lang/Object;)Ljava/lang/String;", "e4", "", "h4", "(Ljava/lang/Object;)Ljava/util/Map;", "I4", "(Ljava/lang/Object;)V", "Lo03/s5;", "Lkotlin/Pair;", "X3", "(Lo03/s5;)Lkotlin/Pair;", "Lv03/l;", "i4", "(Ljava/lang/Object;)Lv03/l;", "f4", "(Ljava/lang/Object;)Ljava/util/List;", "Lo03/u1;", "reCaptchaChallenge", "Lo03/s1;", "arkoseCaptchaChallenge", "", "Lx03/p0;", "identityAtoInput", "success", "Lt03/v;", "Z4", "(Lo03/u1;Lo03/s1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Le23/a;", "captchaError", "F4", "(Le23/a;Lkotlin/jvm/functions/Function1;)V", "captchaToken", "G4", "(Ljava/lang/String;Lo03/u1;Lo03/s1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "e", "", "a4", "(Le23/a;)Ljava/util/Map;", "inputIds", "Lx03/b2;", "socialInput", "loadingElementId", "loginFlow", "context", "Lo03/p;", "successAnalyticsData", "migrationContext", "H4", "(Ljava/util/Map;Ljava/util/List;Lx03/b2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lo03/p;Ljava/lang/String;)V", "Lt03/s$c;", "Lj03/b$b;", "V4", "(Lt03/s$c;)Z", "loginScenarioType", "Lkotlin/Function0;", "onscreenFinished", "z4", "(Lt03/s$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "previousLoadedElementId", "t4", "(Lt03/s;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "successResponse", "s4", "(Lt03/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "map", "d4", "(Ljava/util/Map;)Ljava/lang/String;", "r4", "Lo03/e6;", "identitySuccessResponse", "R4", "(Lo03/e6;Ljava/lang/String;Ljava/lang/String;)V", "u4", "(Lo03/e6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo03/a2;", "errorResponse", ReqResponseLog.KEY_TRACE_ID, "q4", "(Lo03/a2;Ljava/lang/String;)V", "currentLoadedElementId", "v4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eventData", "w4", "(Lv03/l;)V", "Lw13/h;", "Y3", "(Ljava/lang/String;)Lw13/h;", "d5", "c5", "X4", "()Z", "Y4", "W4", "n4", "(Ljava/lang/String;)Lt03/d;", "sharedUIScreen", "Lh23/a;", "W1", "(Ld23/e;Lh23/a;)V", "F", "onDestroy", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "", "total", "interval", "y2", "(II)V", "k1", "Lt03/k;", "event", "s1", "(Lt03/k;)V", "Lv13/m;", "newState", "j0", "(Lv13/m;)V", "Lv13/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv13/l;", "Lo03/ab;", "validationList", "c2", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lv13/g;", "W", "(Ljava/lang/String;)Lv13/g;", "R2", "(Ljava/lang/String;Ljava/lang/String;)V", "Ln0/i1;", "k", "()Ln0/i1;", "t0", "(Ljava/lang/String;)V", "x4", "(Ljava/util/List;)Ljava/util/Map;", "noErrorRules", "visibilityRule", "availabilityRule", "Lo03/t3;", "identityOtherOptionsSignInAction", "isEnabled", "isVisible", "Z1", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lo03/s5;Lo03/t3;ZZ)V", "E2", "(Ljava/lang/String;)Lv13/a;", "newAction", "S", "(Ljava/lang/String;Lo03/s5;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lma/m0;", "b1", "(Lma/m0;Lx03/b2;Ljava/lang/String;Lo03/p;)V", "Lo03/z3;", "button", "maxTimerInSeconds", "c0", "(Lo03/z3;ILo03/s5;)V", "Z", "u2", "h2", "N2", "x", "Lx03/f2;", "identitySocialType", "Lx03/e3;", "openIdConnectInput", "l3", "(Lx03/f2;Lx03/e3;Ljava/lang/String;Lx03/m1;)V", "shouldSaveCredentials", "overrideAtoActions", "p2", "(Ljava/lang/Object;Lx03/b2;ZLjava/lang/String;Ljava/util/List;Lo03/p;)V", "J4", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)V", "L4", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)V", "onStop", "W3", "(Lv13/a;)Z", "Lv13/i;", "i0", "(Lv13/i;)V", "b0", "Lo03/w4;", "identitySocialButton", "f3", "(Lo03/w4;)V", "P0", "googleSocialButtonId", "x0", "(Ljava/lang/String;)Lo03/w4;", "m1", "L", "m4", "()Ljava/lang/String;", "b4", "d", "La13/a;", "Lj03/e;", PhoneLaunchActivity.TAG, "Le23/d;", "g", "Lv03/a;", "h", "Lv03/c;", "i", "Lv03/r;", "j", "Ld23/g;", "Ld23/i;", "l", "Lv03/u;", "m", "Ld23/c;", "n", "Lxv3/k0;", "o", "Ly13/e;", "R", "()Ly13/e;", "p", "Ld23/b;", "Lo03/c7;", "q", "Lo03/c7;", "Z2", "()Lo03/c7;", "S4", "(Lo03/c7;)V", "layout", "Lc23/e;", "r", "Lc23/e;", "w2", "()Lc23/e;", "U4", "(Lc23/e;)V", "screenContext", "Lp13/a;", "s", "Lp13/a;", "l4", "()Lp13/a;", "z2", "(Lp13/a;)V", "passwordComponent", "Lc23/d;", "t", "Lc23/d;", "A", "()Lc23/d;", "T4", "(Lc23/d;)V", "navigationViewModel", "Lo13/b;", "u", "Lo13/b;", "j4", "()Lo13/b;", "o0", "(Lo13/b;)V", "nestedCheckboxComponent", "Ly0/x;", Defaults.ABLY_VERSION_PARAM, "Ly0/x;", "buttonState", "w", "socialButtonState", "Landroid/os/CountDownTimer;", "Landroid/os/CountDownTimer;", "countDownTimer", "Lo03/m3;", "y", "Lo03/m3;", "k4", "()Lo03/m3;", "U", "(Lo03/m3;)V", "oneTapAction", "z", "inputState", "Lv13/l;", "pageState", "B", "oneTapLaunched", "Law3/e0;", "C", "Law3/e0;", "getViewState", "()Law3/e0;", "setViewState", "(Law3/e0;)V", "viewState", "D", "f0", "showInfoCenteredSheet", "E", "C0", "showWebView", "Y", "setCountDownState", "countDownState", "Landroidx/compose/material/h3;", "G", "Ln0/i1;", "getToastState", "setToastState", "(Ln0/i1;)V", "toastState", "H", "Ljava/lang/String;", "o4", "I2", "toastMsg", "", "I", "Ljava/util/Set;", C20236j.f69126e, "Lv13/c;", "J", "Lv13/c;", "p1", "()Lv13/c;", "u0", "(Lv13/c;)V", "centeredSheetInfoModel", "Ln13/a;", "K", "Ln13/a;", "c4", "()Ln13/a;", "b3", "(Ln13/a;)V", "legalConsentPopUpViewModel", "Lv13/e;", "k3", "showErrorDialog", "Lg23/b;", "M", "Lg23/b;", "e3", "()Lg23/b;", "(Lg23/b;)V", "migrationParams", "Law3/d0;", "Lc23/b;", "N", "Law3/d0;", "navigationFlow", "Liw3/a;", "O", "Liw3/a;", "navigationMutex", "Lxv3/b2;", "P", "Ljava/util/List;", "backgroundJobs", "Q", "errorMessageToAnnounce", "Lkotlin/jvm/functions/Function1;", "d3", "()Lkotlin/jvm/functions/Function1;", "inputsResolver", "Lv13/r;", "webViewModel", "Lv13/r;", "L0", "()Lv13/r;", "setWebViewModel", "(Lv13/r;)V", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f23.e */
/* loaded from: classes3.dex */
public final class C26304e extends AbstractC4086d1 implements InterfaceC26302c {

    /* renamed from: T */
    public static final int f95424T = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final C77120l pageState;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean oneTapLaunched;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AbstractC71317s<IdentityLayoutQuery.Data>> viewState;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showInfoCenteredSheet;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showWebView;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<Integer> countDownState;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<C2749h3> toastState;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public String toastMsg;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Set<Object> buttonClicked;

    /* renamed from: J, reason: from kotlin metadata */
    public CenteredSheetInfoModel centeredSheetInfoModel;

    /* renamed from: K, reason: from kotlin metadata */
    public C53608a legalConsentPopUpViewModel;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<ErrorDialog> showErrorDialog;

    /* renamed from: M, reason: from kotlin metadata */
    public MigrationParams migrationParams;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<C7435b> navigationFlow;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a navigationMutex;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC84046b2> backgroundJobs;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> errorMessageToAnnounce;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<String>, List<String>> inputsResolver;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0113a socialModule;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35906e networkingModule;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23888d recaptchaClient;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC76995a analyticsProvider;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC76997c clickStreamAnalyticsProvider;

    /* renamed from: i, reason: from kotlin metadata */
    public final InterfaceC77012r telemetryProvider;

    /* renamed from: j, reason: from kotlin metadata */
    public final InterfaceC21205g trustWidgetProvider;

    /* renamed from: k, reason: from kotlin metadata */
    public final InterfaceC21207i performanceTrackerProvider;

    /* renamed from: l, reason: from kotlin metadata */
    public final InterfaceC77015u experimentProvider;

    /* renamed from: m, reason: from kotlin metadata */
    public final InterfaceC21201c sharedUIProvider;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 ioDispatcher;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C84666e resourceHelper;

    /* renamed from: p, reason: from kotlin metadata */
    public final InterfaceC21200b migrationProvider;

    /* renamed from: q, reason: from kotlin metadata */
    public Layout layout;

    /* renamed from: r, reason: from kotlin metadata */
    public AbstractC7438e screenContext;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC59321a passwordComponent;

    /* renamed from: t, reason: from kotlin metadata */
    public C7437d navigationViewModel;

    /* renamed from: u, reason: from kotlin metadata */
    public InterfaceC56825b nestedCheckboxComponent;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<String, ButtonModel> buttonState;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<String, IdentitySocialButton> socialButtonState;

    /* renamed from: x, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* renamed from: y, reason: from kotlin metadata */
    public IdentityOneTapSelection oneTapAction;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<String, InputModel> inputState;

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$1", m123675f = "IdentityViewModelImp.kt", m123676l = {238}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95466d;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc23/b;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc23/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: f23.e$a$a, reason: collision with other inner class name */
        public static final class C89668a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95468d;

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {1958}, m123677m = "emit")
            /* renamed from: f23.e$a$a$a, reason: collision with other inner class name */
            public static final class C89669a extends ContinuationImpl {

                /* renamed from: d */
                public Object f95469d;

                /* renamed from: e */
                public Object f95470e;

                /* renamed from: f */
                public Object f95471f;

                /* renamed from: g */
                public Object f95472g;

                /* renamed from: h */
                public /* synthetic */ Object f95473h;

                /* renamed from: i */
                public final /* synthetic */ C89668a<T> f95474i;

                /* renamed from: j */
                public int f95475j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89669a(C89668a<? super T> c89668a, Continuation<? super C89669a> continuation) {
                    super(continuation);
                    this.f95474i = c89668a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f95473h = obj;
                    this.f95475j |= Integer.MIN_VALUE;
                    return this.f95474i.emit(null, this);
                }
            }

            public C89668a(C26304e c26304e) {
                this.f95468d = c26304e;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(7:(1:(1:11)(2:12|13))(4:14|(2:16|(1:18)(1:19))|48|49)|50|20|44|45|48|49) */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
            
                r13 = r0.getMessage();
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
            
                r3 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
            
                if (r13 == null) goto L29;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
            
                r13 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0093, code lost:
            
                r13 = kotlin.TuplesKt.m122991a("errorMessage", r13);
                r5 = r12.getFromScreen();
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
            
                if (r5 != null) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x009f, code lost:
            
                r5 = r5.name();
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
            
                r5 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
            
                if (r5 == null) goto L35;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00a7, code lost:
            
                r5 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
            
                r2 = kotlin.TuplesKt.m122991a(com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys.originKey, r5);
                r12 = r12.getSharedUIScreen();
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
            
                if (r12 != null) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
            
                r12 = r12.name();
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00ba, code lost:
            
                r12 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
            
                if (r12 == null) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
            
                r3 = r12;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00bf, code lost:
            
                r1.mo78087s1(new b23.C5902h0(kotlin.collections.C41077t.m123595o(r13, r2, kotlin.TuplesKt.m122991a(com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys.destinationKey, r3))));
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.NotNull c23.C7435b r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
                /*
                    Method dump skipped, instructions count: 222
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.a.C89668a.emit(c23.b, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95466d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C26304e.this.navigationFlow;
                C89668a c89668a = new C89668a(C26304e.this);
                this.f95466d = 1;
                if (interfaceC5595d0.collect(c89668a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx03/p0;", "atoActionMap", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: f23.e$a0 */
    public static final class a0 extends Lambda implements Function1<List<? extends IdentityAccountTakeOverInput>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f95476d;

        /* renamed from: e */
        public final /* synthetic */ C26304e f95477e;

        /* renamed from: f */
        public final /* synthetic */ Object f95478f;

        /* renamed from: g */
        public final /* synthetic */ boolean f95479g;

        /* renamed from: h */
        public final /* synthetic */ IdentitySocialInput f95480h;

        /* renamed from: i */
        public final /* synthetic */ ClickstreamAnalyticsData f95481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(String str, C26304e c26304e, Object obj, boolean z14, IdentitySocialInput identitySocialInput, ClickstreamAnalyticsData clickstreamAnalyticsData) {
            super(1);
            this.f95476d = str;
            this.f95477e = c26304e;
            this.f95478f = obj;
            this.f95479g = z14;
            this.f95480h = identitySocialInput;
            this.f95481i = clickstreamAnalyticsData;
        }

        /* renamed from: a */
        public final void m78209a(@NotNull List<IdentityAccountTakeOverInput> atoActionMap) {
            Intrinsics.checkNotNullParameter(atoActionMap, "atoActionMap");
            String str = this.f95476d;
            if (str != null) {
                this.f95477e.pageState.m241897i(new AbstractC77121m.Loading(str));
            }
            EventData eventDataM78186i4 = this.f95477e.m78186i4(this.f95478f);
            if (eventDataM78186i4 != null) {
                this.f95477e.mo78087s1(new C5931z(eventDataM78186i4));
            }
            if (this.f95479g) {
                this.f95477e.m78140I4(this.f95478f);
            }
            Map mapM78184h4 = this.f95477e.m78184h4(this.f95478f);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapM78184h4.entrySet()) {
                if (((CharSequence) entry.getValue()).length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String strM78178d4 = this.f95477e.m78178d4(linkedHashMap);
            String strM78183g4 = this.f95477e.m78183g4(this.f95478f);
            if (strM78183g4 != null) {
                C26304e c26304e = this.f95477e;
                c26304e.m78138H4(linkedHashMap, atoActionMap, this.f95480h, this.f95476d, strM78178d4, strM78183g4, this.f95481i, c26304e.m78180e4(this.f95478f));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IdentityAccountTakeOverInput> list) {
            m78209a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lt03/v;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$b0 */
    public static final class b0 extends Lambda implements Function1<C71320v, Unit> {
        public b0() {
            super(1);
        }

        /* renamed from: a */
        public final void m78210a(@NotNull C71320v it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C26304e.this.mo78087s1(it);
            C26304e.this.pageState.m241897i(AbstractC77121m.a.f313229a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C71320v c71320v) {
            m78210a(c71320v);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f95483a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f95484b;

        static {
            int[] iArr = new int[EnumC21203e.values().length];
            try {
                iArr[EnumC21203e.f73078k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21203e.f73079l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21203e.f73081n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC21203e.f73083p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC21203e.f73080m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC21203e.f73084q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC21203e.f73085r.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f95483a = iArr;
            int[] iArr2 = new int[EnumC71299a.values().length];
            try {
                iArr2[EnumC71299a.f285684g.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC71299a.f285683f.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC71299a.f285681d.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC71299a.f285686i.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f95484b = iArr2;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$performMutation$1", m123675f = "IdentityViewModelImp.kt", m123676l = {1374, 1380}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$c0 */
    public static final class c0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95485d;

        /* renamed from: e */
        public /* synthetic */ Object f95486e;

        /* renamed from: g */
        public final /* synthetic */ String f95488g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, String> f95489h;

        /* renamed from: i */
        public final /* synthetic */ List<IdentityAccountTakeOverInput> f95490i;

        /* renamed from: j */
        public final /* synthetic */ IdentitySocialInput f95491j;

        /* renamed from: k */
        public final /* synthetic */ String f95492k;

        /* renamed from: l */
        public final /* synthetic */ ClickstreamAnalyticsData f95493l;

        /* renamed from: m */
        public final /* synthetic */ String f95494m;

        /* renamed from: n */
        public final /* synthetic */ String f95495n;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt03/s;", "Lj03/b$b;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: f23.e$c0$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ ClickstreamAnalyticsData f95496d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f95497e;

            /* renamed from: f */
            public final /* synthetic */ C26304e f95498f;

            /* renamed from: g */
            public final /* synthetic */ String f95499g;

            /* renamed from: h */
            public final /* synthetic */ String f95500h;

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: f23.e$c0$a$a, reason: collision with other inner class name */
            public static final class C89670a extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ C26304e f95501d;

                /* renamed from: e */
                public final /* synthetic */ C53530d f95502e;

                /* renamed from: f */
                public final /* synthetic */ AbstractC71317s<IdentityFormSubmitMutation.Data> f95503f;

                /* compiled from: IdentityViewModelImp.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
                @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$performMutation$1$1$2$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {1396}, m123677m = "invokeSuspend")
                /* renamed from: f23.e$c0$a$a$a, reason: collision with other inner class name */
                public static final class C89671a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f95504d;

                    /* renamed from: e */
                    public final /* synthetic */ C26304e f95505e;

                    /* renamed from: f */
                    public final /* synthetic */ C53530d f95506f;

                    /* renamed from: g */
                    public final /* synthetic */ AbstractC71317s<IdentityFormSubmitMutation.Data> f95507g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89671a(C26304e c26304e, C53530d c53530d, AbstractC71317s<IdentityFormSubmitMutation.Data> abstractC71317s, Continuation<? super C89671a> continuation) {
                        super(2, continuation);
                        this.f95505e = c26304e;
                        this.f95506f = c53530d;
                        this.f95507g = abstractC71317s;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89671a(this.f95505e, this.f95506f, this.f95507g, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f95504d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC35906e interfaceC35906e = this.f95505e.networkingModule;
                            C53530d c53530d = this.f95506f;
                            Intrinsics.m123813h(c53530d, "null cannot be cast to non-null type com.eg.universal_login.networking.event.NetworkingEvent");
                            interfaceC35906e.mo107333c(c53530d);
                            C26304e c26304e = this.f95505e;
                            AbstractC71317s<IdentityFormSubmitMutation.Data> abstractC71317s = this.f95507g;
                            this.f95504d = 1;
                            if (c26304e.m78198s4(abstractC71317s, this) == objM68194g) {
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
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89671a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89670a(C26304e c26304e, C53530d c53530d, AbstractC71317s<IdentityFormSubmitMutation.Data> abstractC71317s) {
                    super(0);
                    this.f95501d = c26304e;
                    this.f95502e = c53530d;
                    this.f95503f = abstractC71317s;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    C84086k.m264625d(C4089e1.m18680a(this.f95501d), null, null, new C89671a(this.f95501d, this.f95502e, this.f95503f, null), 3, null);
                }
            }

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$performMutation$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {1402, 1409}, m123677m = "emit")
            /* renamed from: f23.e$c0$a$b */
            public static final class b extends ContinuationImpl {

                /* renamed from: d */
                public Object f95508d;

                /* renamed from: e */
                public Object f95509e;

                /* renamed from: f */
                public /* synthetic */ Object f95510f;

                /* renamed from: g */
                public final /* synthetic */ a<T> f95511g;

                /* renamed from: h */
                public int f95512h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f95511g = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f95510f = obj;
                    this.f95512h |= Integer.MIN_VALUE;
                    return this.f95511g.emit(null, this);
                }
            }

            public a(ClickstreamAnalyticsData clickstreamAnalyticsData, InterfaceC84103o0 interfaceC84103o0, C26304e c26304e, String str, String str2) {
                this.f95496d = clickstreamAnalyticsData;
                this.f95497e = interfaceC84103o0;
                this.f95498f = c26304e;
                this.f95499g = str;
                this.f95500h = str2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
            
                if (r7.m78200t4(r14, r9, r10, r0) == r1) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
            
                if (r15.m78200t4(r14, r2, r13, r0) == r1) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00b3, code lost:
            
                return r1;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.NotNull t03.AbstractC71317s<j03.IdentityFormSubmitMutation.Data> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
                /*
                    r13 = this;
                    boolean r0 = r15 instanceof f23.C26304e.c0.a.b
                    if (r0 == 0) goto L13
                    r0 = r15
                    f23.e$c0$a$b r0 = (f23.C26304e.c0.a.b) r0
                    int r1 = r0.f95512h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f95512h = r1
                    goto L18
                L13:
                    f23.e$c0$a$b r0 = new f23.e$c0$a$b
                    r0.<init>(r13, r15)
                L18:
                    java.lang.Object r15 = r0.f95510f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f95512h
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r2 == 0) goto L43
                    if (r2 == r4) goto L36
                    if (r2 != r3) goto L2e
                    kotlin.ResultKt.m122984b(r15)
                    goto Lbb
                L2e:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L36:
                    java.lang.Object r13 = r0.f95509e
                    r14 = r13
                    t03.s r14 = (t03.AbstractC71317s) r14
                    java.lang.Object r13 = r0.f95508d
                    f23.e$c0$a r13 = (f23.C26304e.c0.a) r13
                    kotlin.ResultKt.m122984b(r15)
                    goto L99
                L43:
                    kotlin.ResultKt.m122984b(r15)
                    boolean r15 = r14 instanceof t03.AbstractC71317s.Success
                    if (r15 == 0) goto Lb4
                    o03.p r15 = r13.f95496d
                    if (r15 == 0) goto L58
                    f23.e r2 = r13.f95498f
                    t03.h r6 = new t03.h
                    r6.<init>(r15)
                    r2.mo78087s1(r6)
                L58:
                    r8 = r14
                    t03.s$c r8 = (t03.AbstractC71317s.Success) r8
                    n03.d r15 = r8.getSuccessEvent()
                    if (r15 == 0) goto L9c
                    f23.e r7 = r13.f95498f
                    java.lang.String r9 = r13.f95499g
                    java.lang.String r10 = r13.f95500h
                    boolean r2 = f23.C26304e.m78117U3(r7)
                    if (r2 == 0) goto L85
                    boolean r2 = f23.C26304e.m78115S3(r7, r8)
                    if (r2 == 0) goto L85
                    java.lang.String r2 = r15.getLoginScenarioType()
                    if (r2 != 0) goto L7b
                    java.lang.String r2 = ""
                L7b:
                    r11 = r2
                    f23.e$c0$a$a r12 = new f23.e$c0$a$a
                    r12.<init>(r7, r15, r14)
                    f23.C26304e.m78104H3(r7, r8, r9, r10, r11, r12)
                    goto L99
                L85:
                    j03.e r2 = f23.C26304e.m78095A3(r7)
                    r2.mo107333c(r15)
                    r0.f95508d = r13
                    r0.f95509e = r14
                    r0.f95512h = r4
                    java.lang.Object r15 = f23.C26304e.m78102F3(r7, r14, r9, r10, r0)
                    if (r15 != r1) goto L99
                    goto Lb3
                L99:
                    kotlin.Unit r15 = kotlin.Unit.f159932a
                    goto L9d
                L9c:
                    r15 = r5
                L9d:
                    if (r15 != 0) goto Lbb
                    xv3.o0 r15 = r13.f95497e
                    f23.e r15 = r13.f95498f
                    java.lang.String r2 = r13.f95499g
                    java.lang.String r13 = r13.f95500h
                    r0.f95508d = r5
                    r0.f95509e = r5
                    r0.f95512h = r3
                    java.lang.Object r13 = f23.C26304e.m78102F3(r15, r14, r2, r13, r0)
                    if (r13 != r1) goto Lbb
                Lb3:
                    return r1
                Lb4:
                    f23.e r13 = r13.f95498f
                    v13.m$b r14 = v13.AbstractC77121m.b.f313230a
                    r13.mo78187j0(r14)
                Lbb:
                    kotlin.Unit r13 = kotlin.Unit.f159932a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.c0.a.emit(t03.s, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(String str, Map<String, String> map, List<IdentityAccountTakeOverInput> list, IdentitySocialInput identitySocialInput, String str2, ClickstreamAnalyticsData clickstreamAnalyticsData, String str3, String str4, Continuation<? super c0> continuation) {
            super(2, continuation);
            this.f95488g = str;
            this.f95489h = map;
            this.f95490i = list;
            this.f95491j = identitySocialInput;
            this.f95492k = str2;
            this.f95493l = clickstreamAnalyticsData;
            this.f95494m = str3;
            this.f95495n = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c0 c0Var = C26304e.this.new c0(this.f95488g, this.f95489h, this.f95490i, this.f95491j, this.f95492k, this.f95493l, this.f95494m, this.f95495n, continuation);
            c0Var.f95486e = obj;
            return c0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
        
            if (((aw3.InterfaceC5604i) r12).collect(r3, r10) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f95485d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                goto L63
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                java.lang.Object r1 = r11.f95486e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r12)
                r10 = r11
            L22:
                r5 = r1
                goto L48
            L24:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f95486e
                r1 = r12
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                f23.e r12 = f23.C26304e.this
                j03.e r4 = f23.C26304e.m78095A3(r12)
                java.lang.String r5 = r11.f95488g
                java.util.Map<java.lang.String, java.lang.String> r6 = r11.f95489h
                java.util.List<x03.p0> r7 = r11.f95490i
                x03.b2 r8 = r11.f95491j
                java.lang.String r9 = r11.f95492k
                r11.f95486e = r1
                r11.f95485d = r3
                r10 = r11
                java.lang.Object r12 = r4.mo107334d(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L22
                goto L62
            L48:
                aw3.i r12 = (aw3.InterfaceC5604i) r12
                f23.e$c0$a r3 = new f23.e$c0$a
                o03.p r4 = r10.f95493l
                f23.e r6 = f23.C26304e.this
                java.lang.String r7 = r10.f95494m
                java.lang.String r8 = r10.f95495n
                r3.<init>(r4, r5, r6, r7, r8)
                r11 = 0
                r10.f95486e = r11
                r10.f95485d = r2
                java.lang.Object r11 = r12.collect(r3, r10)
                if (r11 != r0) goto L63
            L62:
                return r0
            L63:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.c0.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$fetchCSRFTokenIfNeeded$1", m123675f = "IdentityViewModelImp.kt", m123676l = {526, 526}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95513d;

        /* renamed from: f */
        public final /* synthetic */ EnumC81306i1 f95515f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<IdentityATOWidgetAction>, Unit> f95516g;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt03/s;", "Lj03/c$b;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: f23.e$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95517d;

            /* renamed from: e */
            public final /* synthetic */ Function1<List<IdentityATOWidgetAction>, Unit> f95518e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C26304e c26304e, Function1<? super List<IdentityATOWidgetAction>, Unit> function1) {
                this.f95517d = c26304e;
                this.f95518e = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull AbstractC71317s<IdentityLayoutQuery.Data> abstractC71317s, @NotNull Continuation<? super Unit> continuation) {
                IdentityLayoutQuery.IdentityLayout identityLayout;
                this.f95517d.m78148P4(abstractC71317s);
                if (abstractC71317s instanceof AbstractC71317s.Error) {
                    Object objEmit = this.f95517d.getViewState().emit(abstractC71317s, continuation);
                    return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                }
                IdentityLayoutQuery.Data dataMo223021a = abstractC71317s.mo223021a();
                IdentityRetrieveATOResponse identityRetrieveATOResponseM197838j = C63530c.m197838j((dataMo223021a == null || (identityLayout = dataMo223021a.getIdentityLayout()) == null) ? null : identityLayout.getIdentityResponse());
                if (identityRetrieveATOResponseM197838j == null || !identityRetrieveATOResponseM197838j.getStatus() || identityRetrieveATOResponseM197838j.m176444a() == null) {
                    this.f95518e.invoke(null);
                } else {
                    Function1<List<IdentityATOWidgetAction>, Unit> function1 = this.f95518e;
                    List<IdentityRetrieveATOResponse.AtoAction> listM176444a = identityRetrieveATOResponseM197838j.m176444a();
                    Intrinsics.m123812g(listM176444a);
                    List<IdentityRetrieveATOResponse.AtoAction> list = listM176444a;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((IdentityRetrieveATOResponse.AtoAction) it.next()).getIdentityATOWidgetAction());
                    }
                    function1.invoke(arrayList);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(EnumC81306i1 enumC81306i1, Function1<? super List<IdentityATOWidgetAction>, Unit> function1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f95515f = enumC81306i1;
            this.f95516g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new d(this.f95515f, this.f95516g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (((aw3.InterfaceC5604i) r6).collect(r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f95513d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L46
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r6)
                f23.e r6 = f23.C26304e.this
                j03.e r6 = f23.C26304e.m78095A3(r6)
                x03.i1 r1 = r5.f95515f
                r5.f95513d = r3
                java.lang.Object r6 = r6.mo107337g(r1, r5)
                if (r6 != r0) goto L32
                goto L45
            L32:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                f23.e$d$a r1 = new f23.e$d$a
                f23.e r3 = f23.C26304e.this
                kotlin.jvm.functions.Function1<java.util.List<o03.d1>, kotlin.Unit> r4 = r5.f95516g
                r1.<init>(r3, r4)
                r5.f95513d = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "payload", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$d0 */
    public static final class d0 extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<IdentityTrustWidgetAction> f95519d;

        /* renamed from: e */
        public final /* synthetic */ List<IdentityAccountTakeOverInput> f95520e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<IdentityCaptchaSafetyNetAndroidWidgetAction> f95521f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<IdentityCaptchaArkoseMobileAppWidgetAction> f95522g;

        /* renamed from: h */
        public final /* synthetic */ C26304e f95523h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<IdentityAccountTakeOverInput>, Unit> f95524i;

        /* renamed from: j */
        public final /* synthetic */ Function1<C71320v, Unit> f95525j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(Ref.ObjectRef<IdentityTrustWidgetAction> objectRef, List<IdentityAccountTakeOverInput> list, Ref.ObjectRef<IdentityCaptchaSafetyNetAndroidWidgetAction> objectRef2, Ref.ObjectRef<IdentityCaptchaArkoseMobileAppWidgetAction> objectRef3, C26304e c26304e, Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1, Function1<? super C71320v, Unit> function12) {
            super(1);
            this.f95519d = objectRef;
            this.f95520e = list;
            this.f95521f = objectRef2;
            this.f95522g = objectRef3;
            this.f95523h = c26304e;
            this.f95524i = function1;
            this.f95525j = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            IdentityAccountTakeOverInput identityAccountTakeOverInputM197827e = C63529b.m197827e(this.f95519d.f160328d, payload);
            if (identityAccountTakeOverInputM197827e != null) {
                List<IdentityAccountTakeOverInput> list = this.f95520e;
                Ref.ObjectRef<IdentityCaptchaSafetyNetAndroidWidgetAction> objectRef = this.f95521f;
                Ref.ObjectRef<IdentityCaptchaArkoseMobileAppWidgetAction> objectRef2 = this.f95522g;
                C26304e c26304e = this.f95523h;
                Function1<List<IdentityAccountTakeOverInput>, Unit> function1 = this.f95524i;
                Function1<C71320v, Unit> function12 = this.f95525j;
                list.add(identityAccountTakeOverInputM197827e);
                IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetAction = objectRef.f160328d;
                if (identityCaptchaSafetyNetAndroidWidgetAction == null && objectRef2.f160328d == null) {
                    function1.invoke(list);
                } else {
                    c26304e.m78168Z4(identityCaptchaSafetyNetAndroidWidgetAction, objectRef2.f160328d, list, function1, function12);
                }
            }
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp", m123675f = "IdentityViewModelImp.kt", m123676l = {1485}, m123677m = "handleMutationResponse")
    /* renamed from: f23.e$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f95526d;

        /* renamed from: e */
        public /* synthetic */ Object f95527e;

        /* renamed from: g */
        public int f95529g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f95527e = obj;
            this.f95529g |= Integer.MIN_VALUE;
            return C26304e.this.m78198s4(null, this);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "payload", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$e0 */
    public static final class e0 extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<IdentityTrustWidgetAction> f95530d;

        /* renamed from: e */
        public final /* synthetic */ List<IdentityAccountTakeOverInput> f95531e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<IdentityCaptchaSafetyNetAndroidWidgetAction> f95532f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<IdentityCaptchaArkoseMobileAppWidgetAction> f95533g;

        /* renamed from: h */
        public final /* synthetic */ C26304e f95534h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<IdentityAccountTakeOverInput>, Unit> f95535i;

        /* renamed from: j */
        public final /* synthetic */ Function1<C71320v, Unit> f95536j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e0(Ref.ObjectRef<IdentityTrustWidgetAction> objectRef, List<IdentityAccountTakeOverInput> list, Ref.ObjectRef<IdentityCaptchaSafetyNetAndroidWidgetAction> objectRef2, Ref.ObjectRef<IdentityCaptchaArkoseMobileAppWidgetAction> objectRef3, C26304e c26304e, Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1, Function1<? super C71320v, Unit> function12) {
            super(1);
            this.f95530d = objectRef;
            this.f95531e = list;
            this.f95532f = objectRef2;
            this.f95533g = objectRef3;
            this.f95534h = c26304e;
            this.f95535i = function1;
            this.f95536j = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            IdentityAccountTakeOverInput identityAccountTakeOverInputM197827e = C63529b.m197827e(this.f95530d.f160328d, payload);
            if (identityAccountTakeOverInputM197827e != null) {
                List<IdentityAccountTakeOverInput> list = this.f95531e;
                Ref.ObjectRef<IdentityCaptchaSafetyNetAndroidWidgetAction> objectRef = this.f95532f;
                Ref.ObjectRef<IdentityCaptchaArkoseMobileAppWidgetAction> objectRef2 = this.f95533g;
                C26304e c26304e = this.f95534h;
                Function1<List<IdentityAccountTakeOverInput>, Unit> function1 = this.f95535i;
                Function1<C71320v, Unit> function12 = this.f95536j;
                list.add(identityAccountTakeOverInputM197827e);
                IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetAction = objectRef.f160328d;
                if (identityCaptchaSafetyNetAndroidWidgetAction == null && objectRef2.f160328d == null) {
                    function1.invoke(list);
                } else {
                    c26304e.m78168Z4(identityCaptchaSafetyNetAndroidWidgetAction, objectRef2.f160328d, list, function1, function12);
                }
            }
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp", m123675f = "IdentityViewModelImp.kt", m123676l = {1545}, m123677m = "handleSuccessResponse")
    /* renamed from: f23.e$f */
    public static final class f extends ContinuationImpl {

        /* renamed from: d */
        public Object f95537d;

        /* renamed from: e */
        public Object f95538e;

        /* renamed from: f */
        public /* synthetic */ Object f95539f;

        /* renamed from: h */
        public int f95541h;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f95539f = obj;
            this.f95541h |= Integer.MIN_VALUE;
            return C26304e.this.m78201u4(null, this);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$saveSessionAndSignIn$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$f0 */
    public static final class f0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95542d;

        /* renamed from: f */
        public final /* synthetic */ List<SessionAction.Session> f95544f;

        /* renamed from: g */
        public final /* synthetic */ EnumC71302d f95545g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC31268a.Completed f95546h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(List<SessionAction.Session> list, EnumC71302d enumC71302d, InterfaceC31268a.Completed completed, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.f95544f = list;
            this.f95545g = enumC71302d;
            this.f95546h = completed;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new f0(this.f95544f, this.f95545g, this.f95546h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f95542d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C26304e.this.networkingModule.mo107333c(new C53529c(new ULUserSession(this.f95544f, this.f95545g)));
            InterfaceC35906e interfaceC35906e = C26304e.this.networkingModule;
            String destinationUri = this.f95546h.getDestinationUri();
            interfaceC35906e.mo107333c(new C53530d(this.f95545g, this.f95546h.getLoginScenarioType(), destinationUri, this.f95546h.getProfile(), this.f95546h.getLoyaltyMembershipInfo()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"f23/e$g", "Lv03/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "eventName", "Lv03/m;", "b", "Lv03/m;", "getLevel", "()Lv03/m;", BranchConstants.BRANCH_EVENT_LEVEL, "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$g */
    public static final class g implements InterfaceC77005k {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String eventName = "PostLoginNavLogEvent";

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EnumC77007m level = EnumC77007m.f312775g;

        @Override // v03.InterfaceC77005k
        @NotNull
        public String getEventName() {
            return this.eventName;
        }

        @Override // v03.InterfaceC77005k
        @NotNull
        public EnumC77007m getLevel() {
            return this.level;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"f23/e$g0", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "", "onTick", "(J)V", "onFinish", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$g0 */
    public static final class g0 extends CountDownTimer {
        public g0(long j14, long j15) {
            super(j14, j15);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C26304e.this.mo78162Y().setValue(0);
            C26304e.this.countDownTimer = null;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            C26304e.this.mo78162Y().setValue(Integer.valueOf((int) (millisUntilFinished / 1000)));
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"f23/e$h", "Lkotlin/Function1;", "", "", "inputIds", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f23.e$h */
    public static final class h implements Function1<List<? extends String>, List<? extends String>> {
        public h() {
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> invoke(@NotNull List<String> inputIds) {
            String value;
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            ArrayList arrayList = new ArrayList();
            C26304e c26304e = C26304e.this;
            Iterator<T> it = inputIds.iterator();
            while (it.hasNext()) {
                InputModel inputModel = (InputModel) c26304e.inputState.get((String) it.next());
                if (inputModel != null && (value = inputModel.getValue()) != null) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$h0 */
    public static final class h0 extends Lambda implements Function1<String, Unit> {

        /* renamed from: e */
        public final /* synthetic */ IdentityCaptchaSafetyNetAndroidWidgetAction f95552e;

        /* renamed from: f */
        public final /* synthetic */ IdentityCaptchaArkoseMobileAppWidgetAction f95553f;

        /* renamed from: g */
        public final /* synthetic */ List<IdentityAccountTakeOverInput> f95554g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<IdentityAccountTakeOverInput>, Unit> f95555h;

        /* renamed from: i */
        public final /* synthetic */ Function1<C71320v, Unit> f95556i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h0(IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetAction, IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetAction, List<IdentityAccountTakeOverInput> list, Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1, Function1<? super C71320v, Unit> function12) {
            super(1);
            this.f95552e = identityCaptchaSafetyNetAndroidWidgetAction;
            this.f95553f = identityCaptchaArkoseMobileAppWidgetAction;
            this.f95554g = list;
            this.f95555h = function1;
            this.f95556i = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C26304e.this.m78137G4(it, this.f95552e, this.f95553f, this.f95554g, this.f95555h, this.f95556i);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$loadData$1", m123675f = "IdentityViewModelImp.kt", m123676l = {555, 557, 566}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95557d;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"f23/e$i$a", "Law3/j;", "Lt03/s;", "Lj03/c$b;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: f23.e$i$a */
        public static final class a implements InterfaceC5606j<AbstractC71317s<? extends IdentityLayoutQuery.Data>> {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95559d;

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$loadData$1$2", m123675f = "IdentityViewModelImp.kt", m123676l = {570}, m123677m = "emit")
            /* renamed from: f23.e$i$a$a, reason: collision with other inner class name */
            public static final class C89672a extends ContinuationImpl {

                /* renamed from: d */
                public Object f95560d;

                /* renamed from: e */
                public Object f95561e;

                /* renamed from: f */
                public /* synthetic */ Object f95562f;

                /* renamed from: h */
                public int f95564h;

                public C89672a(Continuation<? super C89672a> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f95562f = obj;
                    this.f95564h |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(C26304e c26304e) {
                this.f95559d = c26304e;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object emit(@org.jetbrains.annotations.NotNull t03.AbstractC71317s<j03.IdentityLayoutQuery.Data> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof f23.C26304e.i.a.C89672a
                    if (r0 == 0) goto L13
                    r0 = r6
                    f23.e$i$a$a r0 = (f23.C26304e.i.a.C89672a) r0
                    int r1 = r0.f95564h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f95564h = r1
                    goto L18
                L13:
                    f23.e$i$a$a r0 = new f23.e$i$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f95562f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f95564h
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r4 = r0.f95561e
                    r5 = r4
                    t03.s r5 = (t03.AbstractC71317s) r5
                    java.lang.Object r4 = r0.f95560d
                    f23.e$i$a r4 = (f23.C26304e.i.a) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L55
                L32:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L3a:
                    kotlin.ResultKt.m122984b(r6)
                    f23.e r6 = r4.f95559d
                    f23.C26304e.m78112P3(r6, r5)
                    f23.e r6 = r4.f95559d
                    aw3.e0 r6 = r6.getViewState()
                    r0.f95560d = r4
                    r0.f95561e = r5
                    r0.f95564h = r3
                    java.lang.Object r6 = r6.emit(r5, r0)
                    if (r6 != r1) goto L55
                    return r1
                L55:
                    java.lang.Object r5 = r5.mo223021a()
                    j03.c$b r5 = (j03.IdentityLayoutQuery.Data) r5
                    if (r5 == 0) goto L84
                    j03.c$c r5 = r5.getIdentityLayout()
                    if (r5 == 0) goto L84
                    v03.l r5 = r03.C63530c.m197849u(r5)
                    if (r5 == 0) goto L84
                    f23.e r4 = r4.f95559d
                    r6 = 0
                    java.util.Map r6 = v03.C76996b.m241364a(r6)
                    r5.m241391d(r6)
                    b23.n r6 = new b23.n
                    r6.<init>(r5)
                    r4.mo78087s1(r6)
                    b23.m r5 = new b23.m
                    r5.<init>()
                    r4.mo78087s1(r5)
                    goto L8e
                L84:
                    f23.e r4 = r4.f95559d
                    b23.b0 r5 = new b23.b0
                    r5.<init>()
                    r4.mo78087s1(r5)
                L8e:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.i.a.emit(t03.s, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new i(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
        
            if (((aw3.InterfaceC5604i) r9).collect(r1, r8) != r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f95557d
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L27
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r9)
                goto L95
            L17:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1f:
                kotlin.ResultKt.m122984b(r9)
                goto L83
            L23:
                kotlin.ResultKt.m122984b(r9)
                goto L3e
            L27:
                kotlin.ResultKt.m122984b(r9)
                f23.e r9 = f23.C26304e.this
                aw3.e0 r9 = r9.getViewState()
                t03.s$b r1 = new t03.s$b
                r1.<init>(r5, r4, r5)
                r8.f95557d = r4
                java.lang.Object r9 = r9.emit(r1, r8)
                if (r9 != r0) goto L3e
                goto L94
            L3e:
                f23.e r9 = f23.C26304e.this
                j03.e r9 = f23.C26304e.m78095A3(r9)
                f23.e r1 = f23.C26304e.this
                c23.e r1 = r1.getScreenContext()
                if (r1 == 0) goto L52
                x03.i1 r1 = r1.getContext()
                if (r1 != 0) goto L54
            L52:
                x03.i1 r1 = x03.EnumC81306i1.f335830v
            L54:
                f23.e r4 = f23.C26304e.this
                g23.b r4 = r4.getMigrationParams()
                if (r4 == 0) goto L7a
                f23.e r4 = f23.C26304e.this
                t03.o r6 = new t03.o
                g23.b r7 = r4.getMigrationParams()
                if (r7 == 0) goto L6b
                java.lang.String r7 = r7.getMigrationStepIdentifier()
                goto L6c
            L6b:
                r7 = r5
            L6c:
                g23.b r4 = r4.getMigrationParams()
                if (r4 == 0) goto L76
                java.lang.String r5 = r4.getMigrationContext()
            L76:
                r6.<init>(r7, r5)
                r5 = r6
            L7a:
                r8.f95557d = r3
                java.lang.Object r9 = r9.mo107335e(r1, r5, r8)
                if (r9 != r0) goto L83
                goto L94
            L83:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                f23.e$i$a r1 = new f23.e$i$a
                f23.e r3 = f23.C26304e.this
                r1.<init>(r3)
                r8.f95557d = r2
                java.lang.Object r8 = r9.collect(r1, r8)
                if (r8 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Le23/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le23/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$i0 */
    public static final class i0 extends Lambda implements Function1<AbstractC23885a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<C71320v, Unit> f95566e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i0(Function1<? super C71320v, Unit> function1) {
            super(1);
            this.f95566e = function1;
        }

        /* renamed from: a */
        public final void m78215a(@NotNull AbstractC23885a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C26304e.this.m78136F4(it, this.f95566e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC23885a abstractC23885a) {
            m78215a(abstractC23885a);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "currentValue", "addedValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$j */
    public static final class j extends Lambda implements Function2<String, String, String> {

        /* renamed from: d */
        public static final j f95567d = new j();

        public j() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String currentValue, @NotNull String addedValue) {
            Intrinsics.checkNotNullParameter(currentValue, "currentValue");
            Intrinsics.checkNotNullParameter(addedValue, "addedValue");
            return currentValue + addedValue;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "it", "", "Lcom/eg/universal_login/ui/recaptcha/RecaptchaToken;", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$j0 */
    public static final class j0 extends Lambda implements Function1<String, Unit> {

        /* renamed from: e */
        public final /* synthetic */ IdentityCaptchaSafetyNetAndroidWidgetAction f95569e;

        /* renamed from: f */
        public final /* synthetic */ IdentityCaptchaArkoseMobileAppWidgetAction f95570f;

        /* renamed from: g */
        public final /* synthetic */ List<IdentityAccountTakeOverInput> f95571g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<IdentityAccountTakeOverInput>, Unit> f95572h;

        /* renamed from: i */
        public final /* synthetic */ Function1<C71320v, Unit> f95573i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j0(IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetAction, IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetAction, List<IdentityAccountTakeOverInput> list, Function1<? super List<IdentityAccountTakeOverInput>, Unit> function1, Function1<? super C71320v, Unit> function12) {
            super(1);
            this.f95569e = identityCaptchaSafetyNetAndroidWidgetAction;
            this.f95570f = identityCaptchaArkoseMobileAppWidgetAction;
            this.f95571g = list;
            this.f95572h = function1;
            this.f95573i = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C26304e.this.mo78087s1(new C5906j0(this.f95569e.getSiteKey()));
            C26304e.this.m78137G4(it, this.f95569e, this.f95570f, this.f95571g, this.f95572h, this.f95573i);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7437d f95574d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f95575e;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$navigateToInputPhone$2$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: f23.e$k$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f95576d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f95577e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f95577e = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f95577e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f95576d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                Function0<Unit> function0 = this.f95577e;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C7437d c7437d, Function0<Unit> function0) {
            super(0);
            this.f95574d = c7437d;
            this.f95575e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C84086k.m264625d(C4089e1.m18680a(this.f95574d), null, null, new a(this.f95575e, null), 3, null);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Le23/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le23/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$k0 */
    public static final class k0 extends Lambda implements Function1<AbstractC23885a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<C71320v, Unit> f95579e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k0(Function1<? super C71320v, Unit> function1) {
            super(1);
            this.f95579e = function1;
        }

        /* renamed from: a */
        public final void m78217a(@NotNull AbstractC23885a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C26304e.this.m78136F4(it, this.f95579e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC23885a abstractC23885a) {
            m78217a(abstractC23885a);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$navigateToInputPhone$3", m123675f = "IdentityViewModelImp.kt", m123676l = {1451}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95580d;

        /* renamed from: f */
        public final /* synthetic */ String f95582f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f95583g;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: f23.e$l$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95584d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f95585e;

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$navigateToInputPhone$3$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: f23.e$l$a$a, reason: collision with other inner class name */
            public static final class C89673a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f95586d;

                /* renamed from: e */
                public final /* synthetic */ Function0<Unit> f95587e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89673a(Function0<Unit> function0, Continuation<? super C89673a> continuation) {
                    super(2, continuation);
                    this.f95587e = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89673a(this.f95587e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f95586d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    Function0<Unit> function0 = this.f95587e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89673a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C26304e c26304e, Function0<Unit> function0) {
                super(0);
                this.f95584d = c26304e;
                this.f95585e = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(C4089e1.m18680a(this.f95584d), null, null, new C89673a(this.f95585e, null), 3, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, Function0<Unit> function0, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f95582f = str;
            this.f95583g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new l(this.f95582f, this.f95583g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95580d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C26304e.this.mo78087s1(new C5912m0(this.f95582f));
                InterfaceC21200b interfaceC21200b = C26304e.this.migrationProvider;
                if (interfaceC21200b != null) {
                    EnumC21203e enumC21203e = EnumC21203e.f73078k;
                    String str = this.f95582f;
                    a aVar = new a(C26304e.this, this.f95583g);
                    this.f95580d = 1;
                    if (interfaceC21200b.navigateToSharedUIScreenInULV2Flow(enumC21203e, str, aVar, this) == objM68194g) {
                        return objM68194g;
                    }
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$l0 */
    public static final class l0 extends Lambda implements Function0<Unit> {
        public l0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C26304e.this.mo78081k3().setValue(null);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$navigateToSharedUI$1", m123675f = "IdentityViewModelImp.kt", m123676l = {274}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95589d;

        /* renamed from: f */
        public final /* synthetic */ boolean f95591f;

        /* renamed from: g */
        public final /* synthetic */ EnumC21203e f95592g;

        /* renamed from: h */
        public final /* synthetic */ EnumC21203e f95593h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z14, EnumC21203e enumC21203e, EnumC21203e enumC21203e2, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f95591f = z14;
            this.f95592g = enumC21203e;
            this.f95593h = enumC21203e2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new m(this.f95591f, this.f95592g, this.f95593h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95589d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C26304e.this.navigationFlow;
                C7435b c7435b = new C7435b(C26304e.this.getLayout(), C26304e.this.getScreenContext(), this.f95591f, this.f95592g, this.f95593h, null, 32, null);
                this.f95589d = 1;
                if (interfaceC5595d0.emit(c7435b, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$m0 */
    public static final class m0 extends Lambda implements Function0<Unit> {
        public m0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C26304e.this.mo78081k3().setValue(null);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f23.e$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC31268a.Completed f95596e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC31268a.Completed completed) {
            super(0);
            this.f95596e = completed;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C26304e.this.m78145N4(this.f95596e, EnumC71302d.f285691f);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$showToast$1", m123675f = "IdentityViewModelImp.kt", m123676l = {491}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$n0 */
    public static final class n0 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95597d;

        public n0(Continuation<? super n0> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new n0(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95597d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 value = C26304e.this.getToastState().getValue();
                String toastMsg = C26304e.this.getToastMsg();
                this.f95597d = 1;
                if (C2749h3.m10859e(value, toastMsg, null, null, this, 6, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((n0) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$onButtonClick$3", m123675f = "IdentityViewModelImp.kt", m123676l = {808}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$o */
    public static final class o extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95599d;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<String> f95601f;

        /* renamed from: g */
        public final /* synthetic */ ButtonModel f95602g;

        /* renamed from: h */
        public final /* synthetic */ String f95603h;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: f23.e$o$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95604d;

            /* renamed from: e */
            public final /* synthetic */ ButtonModel f95605e;

            /* renamed from: f */
            public final /* synthetic */ String f95606f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C26304e c26304e, ButtonModel buttonModel, String str) {
                super(0);
                this.f95604d = c26304e;
                this.f95605e = buttonModel;
                this.f95606f = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f95604d.m78135E4(this.f95605e, this.f95606f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Ref.ObjectRef<String> objectRef, ButtonModel buttonModel, String str, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f95601f = objectRef;
            this.f95602g = buttonModel;
            this.f95603h = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new o(this.f95601f, this.f95602g, this.f95603h, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f95599d
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.m122984b(r10)
                r6 = r9
                goto L37
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                kotlin.ResultKt.m122984b(r10)
                f23.e r10 = f23.C26304e.this
                d23.c r3 = f23.C26304e.m78098C3(r10)
                if (r3 == 0) goto L3a
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r10 = r9.f95601f
                T r10 = r10.f160328d
                r4 = r10
                java.lang.String r4 = (java.lang.String) r4
                r9.f95599d = r2
                r5 = 0
                r7 = 2
                r8 = 0
                r6 = r9
                java.lang.Object r10 = d23.InterfaceC21201c.a.m62294a(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L37
                return r0
            L37:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                goto L3c
            L3a:
                r6 = r9
                r10 = 0
            L3c:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r2)
                boolean r9 = kotlin.jvm.internal.Intrinsics.m123810e(r10, r9)
                if (r9 == 0) goto L72
                d23.e r2 = d23.EnumC21203e.f73082o
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r9 = r6.f95601f
                T r9 = r9.f160328d
                java.lang.String r9 = (java.lang.String) r9
                r2.m62304r(r9)
                f23.e r9 = f23.C26304e.this
                c23.d r9 = r9.getNavigationViewModel()
                if (r9 != 0) goto L5a
                goto L68
            L5a:
                f23.e$o$a r10 = new f23.e$o$a
                f23.e r0 = f23.C26304e.this
                v13.a r1 = r6.f95602g
                java.lang.String r3 = r6.f95603h
                r10.<init>(r0, r1, r3)
                r9.m31244B3(r10)
            L68:
                f23.e r0 = f23.C26304e.this
                r4 = 4
                r5 = 0
                r1 = 0
                r3 = 0
                f23.C26304e.m78099C4(r0, r1, r2, r3, r4, r5)
                goto L7b
            L72:
                f23.e r9 = f23.C26304e.this
                v13.a r10 = r6.f95602g
                java.lang.String r0 = r6.f95603h
                f23.C26304e.m78105I3(r9, r10, r0)
            L7b:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$onButtonClick$5", m123675f = "IdentityViewModelImp.kt", m123676l = {827}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$p */
    public static final class p extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95607d;

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new p(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95607d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C26304e.this.navigationFlow;
                C7435b c7435b = new C7435b(null, AbstractC7438e.e.f38442b, false, null, null, null, 32, null);
                this.f95607d = 1;
                if (interfaceC5595d0.emit(c7435b, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lo03/d1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$q */
    public static final class q extends Lambda implements Function1<List<? extends IdentityATOWidgetAction>, Unit> {

        /* renamed from: e */
        public final /* synthetic */ String f95610e;

        /* renamed from: f */
        public final /* synthetic */ IdentitySubmitAction f95611f;

        /* renamed from: g */
        public final /* synthetic */ ButtonModel f95612g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, IdentitySubmitAction identitySubmitAction, ButtonModel buttonModel) {
            super(1);
            this.f95610e = str;
            this.f95611f = identitySubmitAction;
            this.f95612g = buttonModel;
        }

        /* renamed from: a */
        public final void m78218a(List<IdentityATOWidgetAction> list) {
            C26304e.this.buttonClicked.add(this.f95610e);
            InterfaceC26302c.a.m78094b(C26304e.this, this.f95611f, null, true, null, list, C86528f.m271550b(this.f95612g.getSubmitAction()), 10, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IdentityATOWidgetAction> list) {
            m78218a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$onLinkTap$1$1", m123675f = "IdentityViewModelImp.kt", m123676l = {1790}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$r */
    public static final class r extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95613d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77117i f95614e;

        /* renamed from: f */
        public final /* synthetic */ C26304e f95615f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(InterfaceC77117i interfaceC77117i, C26304e c26304e, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f95614e = interfaceC77117i;
            this.f95615f = c26304e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new r(this.f95614e, this.f95615f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            String value;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95613d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC77125q resource = this.f95614e.getResource();
                if (resource != null && (value = resource.getValue()) != null) {
                    C26304e c26304e = this.f95615f;
                    InterfaceC5595d0 interfaceC5595d0 = c26304e.navigationFlow;
                    C7437d navigationViewModel = c26304e.getNavigationViewModel();
                    Function1<AbstractC5920q0, Unit> function1M31249q3 = navigationViewModel != null ? navigationViewModel.m31249q3() : null;
                    this.f95613d = 1;
                    if (C7436c.m31242a(value, interfaceC5595d0, function1M31249q3, this) == objM68194g) {
                        return objM68194g;
                    }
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lo03/d1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$s */
    public static final class s extends Lambda implements Function1<List<? extends IdentityATOWidgetAction>, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC46486m0 f95617e;

        /* renamed from: f */
        public final /* synthetic */ IdentitySocialInput f95618f;

        /* renamed from: g */
        public final /* synthetic */ ClickstreamAnalyticsData f95619g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC46486m0 interfaceC46486m0, IdentitySocialInput identitySocialInput, ClickstreamAnalyticsData clickstreamAnalyticsData) {
            super(1);
            this.f95617e = interfaceC46486m0;
            this.f95618f = identitySocialInput;
            this.f95619g = clickstreamAnalyticsData;
        }

        /* renamed from: a */
        public final void m78219a(List<IdentityATOWidgetAction> list) {
            C26304e.this.buttonClicked.add(this.f95617e);
            InterfaceC26302c.a.m78094b(C26304e.this, this.f95617e, this.f95618f, false, null, list, this.f95619g, 12, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IdentityATOWidgetAction> list) {
            m78219a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx03/p0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$t */
    public static final class t extends Lambda implements Function1<List<? extends IdentityAccountTakeOverInput>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC31268a f95620d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(InterfaceC31268a interfaceC31268a) {
            super(1);
            this.f95620d = interfaceC31268a;
        }

        /* renamed from: a */
        public final void m78220a(@NotNull List<IdentityAccountTakeOverInput> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ((InterfaceC31268a.VerifyAtos) this.f95620d).m93207c().invoke(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IdentityAccountTakeOverInput> list) {
            m78220a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lt03/v;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$u */
    public static final class u extends Lambda implements Function1<C71320v, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC31268a f95621d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(InterfaceC31268a interfaceC31268a) {
            super(1);
            this.f95621d = interfaceC31268a;
        }

        /* renamed from: a */
        public final void m78221a(@NotNull C71320v it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ((InterfaceC31268a.VerifyAtos) this.f95621d).m93205a().invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C71320v c71320v) {
            m78221a(c71320v);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$onReceiveSharedUICallBack$3", m123675f = "IdentityViewModelImp.kt", m123676l = {352}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$v */
    public static final class v extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95622d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC31268a f95623e;

        /* renamed from: f */
        public final /* synthetic */ C26304e f95624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(InterfaceC31268a interfaceC31268a, C26304e c26304e, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f95623e = interfaceC31268a;
            this.f95624f = c26304e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new v(this.f95623e, this.f95624f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95622d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                String url = ((InterfaceC31268a.GoToWebView) this.f95623e).getUrl();
                InterfaceC5595d0 interfaceC5595d0 = this.f95624f.navigationFlow;
                C7437d navigationViewModel = this.f95624f.getNavigationViewModel();
                Function1<AbstractC5920q0, Unit> function1M31249q3 = navigationViewModel != null ? navigationViewModel.m31249q3() : null;
                this.f95622d = 1;
                if (C7436c.m31242a(url, interfaceC5595d0, function1M31249q3, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$onReceiveSharedUICallBack$4", m123675f = "IdentityViewModelImp.kt", m123676l = {365}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$w */
    public static final class w extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95625d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC31268a f95627f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(InterfaceC31268a interfaceC31268a, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f95627f = interfaceC31268a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C26304e.this.new w(this.f95627f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f95625d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C26304e.this.navigationFlow;
                C7435b c7435b = new C7435b(null, AbstractC7438e.c.f38439b, false, null, null, ((InterfaceC31268a.LoadULSDUIScreen) this.f95627f).getMigrationParams());
                this.f95625d = 1;
                if (interfaceC5595d0.emit(c7435b, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((w) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lo03/d1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f23.e$x */
    public static final class x extends Lambda implements Function1<List<? extends IdentityATOWidgetAction>, Unit> {

        /* renamed from: e */
        public final /* synthetic */ IdentityResendButton f95629e;

        /* renamed from: f */
        public final /* synthetic */ IdentitySubmitAction f95630f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(IdentityResendButton identityResendButton, IdentitySubmitAction identitySubmitAction) {
            super(1);
            this.f95629e = identityResendButton;
            this.f95630f = identitySubmitAction;
        }

        /* renamed from: a */
        public final void m78222a(List<IdentityATOWidgetAction> list) {
            C26304e.this.buttonClicked.add(this.f95629e);
            InterfaceC26302c.a.m78094b(C26304e.this, this.f95630f, null, false, null, list, null, 10, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IdentityATOWidgetAction> list) {
            m78222a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$onSocialButtonClick$2", m123675f = "IdentityViewModelImp.kt", m123676l = {1832}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: f23.e$y */
    public static final class y extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95631d;

        /* renamed from: e */
        public /* synthetic */ Object f95632e;

        /* renamed from: f */
        public final /* synthetic */ IdentitySocialButton f95633f;

        /* renamed from: g */
        public final /* synthetic */ C26304e f95634g;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lo03/d1;", "overrideAtoActions", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: f23.e$y$a */
        public static final class a extends Lambda implements Function1<List<? extends IdentityATOWidgetAction>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95635d;

            /* renamed from: e */
            public final /* synthetic */ IdentitySocialButton f95636e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f95637f;

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: f23.e$y$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89674a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f95638a;

                static {
                    int[] iArr = new int[EnumC81292f2.values().length];
                    try {
                        iArr[EnumC81292f2.f335720i.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC81292f2.f335719h.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC81292f2.f335721j.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f95638a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C26304e c26304e, IdentitySocialButton identitySocialButton, InterfaceC84103o0 interfaceC84103o0) {
                super(1);
                this.f95635d = c26304e;
                this.f95636e = identitySocialButton;
                this.f95637f = interfaceC84103o0;
            }

            /* renamed from: a */
            public final void m78223a(List<IdentityATOWidgetAction> list) {
                Unit unit;
                this.f95635d.buttonClicked.add(this.f95636e);
                EnumC81292f2 enumC81292f2M197855d = C63531d.m197855d(this.f95636e);
                if (enumC81292f2M197855d != null) {
                    C26304e c26304e = this.f95635d;
                    IdentitySocialButton identitySocialButton = this.f95636e;
                    c26304e.mo78087s1(new C5891c(C63528a.m197819j(C63531d.m197852a(identitySocialButton))));
                    c26304e.mo78187j0(new AbstractC77121m.SocialLoading(enumC81292f2M197855d));
                    int i14 = C89674a.f95638a[enumC81292f2M197855d.ordinal()];
                    if (i14 == 1) {
                        c26304e.socialModule.mo345k(new C33540b(c26304e, identitySocialButton, list));
                    } else if (i14 == 2) {
                        c26304e.socialModule.mo344j(new C33539a(c26304e, identitySocialButton, list));
                    } else if (i14 != 3) {
                        c26304e.mo78087s1(new C5922r0());
                        c26304e.mo78187j0(AbstractC77121m.b.f313230a);
                    } else {
                        c26304e.socialModule.mo341g(new C33541c(c26304e));
                    }
                    unit = Unit.f159932a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    C26304e c26304e2 = this.f95635d;
                    c26304e2.mo78087s1(new C5930y());
                    c26304e2.mo78187j0(AbstractC77121m.b.f313230a);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IdentityATOWidgetAction> list) {
                m78223a(list);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(IdentitySocialButton identitySocialButton, C26304e c26304e, Continuation<? super y> continuation) {
            super(2, continuation);
            this.f95633f = identitySocialButton;
            this.f95634g = c26304e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            y yVar = new y(this.f95633f, this.f95634g, continuation);
            yVar.f95632e = obj;
            return yVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f95631d
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r0 = r6.f95632e
                xv3.o0 r0 = (xv3.InterfaceC84103o0) r0
                kotlin.ResultKt.m122984b(r7)
                goto L58
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f95632e
                xv3.o0 r7 = (xv3.InterfaceC84103o0) r7
                o03.w4 r1 = r6.f95633f
                boolean r1 = z13.C86527e.m271548d(r1)
                r3 = 0
                if (r1 == 0) goto L5f
                o03.w4 r1 = r6.f95633f
                v03.l r1 = z13.C86527e.m271546b(r1)
                if (r1 == 0) goto L3d
                f23.e r4 = r6.f95634g
                t03.e r5 = new t03.e
                r5.<init>(r1)
                r4.mo78087s1(r5)
            L3d:
                f23.e r1 = r6.f95634g
                n13.a r1 = r1.getLegalConsentPopUpViewModel()
                if (r1 == 0) goto L5f
                o03.w4 r3 = r6.f95633f
                boolean r3 = n13.C53610c.m168063m(r3)
                r6.f95632e = r7
                r6.f95631d = r2
                java.lang.Object r1 = n13.C53609b.m168050a(r1, r3, r6)
                if (r1 != r0) goto L56
                return r0
            L56:
                r0 = r7
                r7 = r1
            L58:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r3 = r7.booleanValue()
                r7 = r0
            L5f:
                o03.w4 r0 = r6.f95633f
                boolean r0 = z13.C86527e.m271548d(r0)
                if (r0 == 0) goto L69
                if (r3 == 0) goto L97
            L69:
                f23.e r0 = r6.f95634g
                o03.w4 r1 = r6.f95633f
                o03.w4$a r1 = r1.getAction()
                o03.d5 r1 = r1.getIdentitySocialSubmitAction()
                java.lang.String r1 = r1.getRetrieveAtoLayout()
                f23.e r2 = r6.f95634g
                java.util.Set r2 = f23.C26304e.m78121q3(r2)
                o03.w4 r3 = r6.f95633f
                boolean r2 = r2.contains(r3)
                f23.e r3 = r6.f95634g
                boolean r3 = f23.C26304e.m78116T3(r3)
                f23.e$y$a r4 = new f23.e$y$a
                f23.e r5 = r6.f95634g
                o03.w4 r6 = r6.f95633f
                r4.<init>(r5, r6, r7)
                f23.C26304e.m78120p3(r0, r1, r2, r3, r4)
            L97:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((y) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: IdentityViewModelImp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.screen.IdentityViewModelImp$performCreateSocialSessionMutation$1", m123675f = "IdentityViewModelImp.kt", m123676l = {895, 899}, m123677m = "invokeSuspend")
    /* renamed from: f23.e$z */
    public static final class z extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f95639d;

        /* renamed from: e */
        public /* synthetic */ Object f95640e;

        /* renamed from: g */
        public final /* synthetic */ EnumC81292f2 f95642g;

        /* renamed from: h */
        public final /* synthetic */ OpenIdConnectInput f95643h;

        /* renamed from: i */
        public final /* synthetic */ EnumC81326m1 f95644i;

        /* renamed from: j */
        public final /* synthetic */ String f95645j;

        /* compiled from: IdentityViewModelImp.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt03/s;", "Lj03/a$c;", "ulResultState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: f23.e$z$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C26304e f95646d;

            /* renamed from: e */
            public final /* synthetic */ EnumC81326m1 f95647e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f95648f;

            /* renamed from: g */
            public final /* synthetic */ String f95649g;

            /* compiled from: IdentityViewModelImp.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: f23.e$z$a$a, reason: collision with other inner class name */
            public static final class C89675a extends Lambda implements Function1<Throwable, CharSequence> {

                /* renamed from: d */
                public static final C89675a f95650d = new C89675a();

                public C89675a() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(@NotNull Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String message = it.getMessage();
                    return message == null ? "" : message;
                }
            }

            public a(C26304e c26304e, EnumC81326m1 enumC81326m1, InterfaceC84103o0 interfaceC84103o0, String str) {
                this.f95646d = c26304e;
                this.f95647e = enumC81326m1;
                this.f95648f = interfaceC84103o0;
                this.f95649g = str;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull AbstractC71317s<CreateSocialSessionMutation.Data> abstractC71317s, @NotNull Continuation<? super Unit> continuation) {
                SocialSessionResponse socialSessionResponse;
                Unit unit = null;
                unit = null;
                if (abstractC71317s instanceof AbstractC71317s.Error) {
                    this.f95646d.pageState.m241897i(AbstractC77121m.a.f313229a);
                    this.f95646d.mo78091x();
                    List<Throwable> listM223022b = ((AbstractC71317s.Error) abstractC71317s).m223022b();
                    String strE0 = listM223022b != null ? CollectionsKt.m123302E0(listM223022b, null, null, null, 0, null, C89675a.f95650d, 31, null) : null;
                    C26304e c26304e = this.f95646d;
                    EnumC81326m1 enumC81326m1 = this.f95647e;
                    String str = String.format("%s_ERROR", Arrays.copyOf(new Object[]{enumC81326m1}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    c26304e.m78149Q4(enumC81326m1, new ErrorData(str, strE0, "500"));
                    C26304e c26304e2 = this.f95646d;
                    if (strE0 == null) {
                        strE0 = "";
                    }
                    c26304e2.mo78087s1(new C21124n(C41077t.m123595o(TuplesKt.m122991a("errors", strE0))));
                } else if (abstractC71317s instanceof AbstractC71317s.Success) {
                    this.f95646d.pageState.m241897i(AbstractC77121m.a.f313229a);
                    CreateSocialSessionMutation.CreateSocialSession createSocialSession = ((CreateSocialSessionMutation.Data) ((AbstractC71317s.Success) abstractC71317s).mo223021a()).getCreateSocialSession();
                    if (createSocialSession != null && (socialSessionResponse = createSocialSession.getSocialSessionResponse()) != null) {
                        this.f95646d.m78142K4(socialSessionResponse, this.f95649g, this.f95647e);
                        unit = Unit.f159932a;
                    }
                    if (unit == null) {
                        C26304e c26304e3 = this.f95646d;
                        EnumC81326m1 enumC81326m12 = this.f95647e;
                        String str2 = String.format("%s_ERROR", Arrays.copyOf(new Object[]{enumC81326m12}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        c26304e3.m78149Q4(enumC81326m12, new ErrorData(str2, "Null response", "500"));
                        c26304e3.mo78091x();
                        c26304e3.mo78087s1(new C21128r());
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(EnumC81292f2 enumC81292f2, OpenIdConnectInput openIdConnectInput, EnumC81326m1 enumC81326m1, String str, Continuation<? super z> continuation) {
            super(2, continuation);
            this.f95642g = enumC81292f2;
            this.f95643h = openIdConnectInput;
            this.f95644i = enumC81326m1;
            this.f95645j = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            z zVar = C26304e.this.new z(this.f95642g, this.f95643h, this.f95644i, this.f95645j, continuation);
            zVar.f95640e = obj;
            return zVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (((aw3.InterfaceC5604i) r8).collect(r3, r7) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f95639d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r8)
                goto L5a
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.f95640e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r8)
                goto L41
            L22:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.f95640e
                r1 = r8
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                f23.e r8 = f23.C26304e.this
                j03.e r8 = f23.C26304e.m78095A3(r8)
                x03.f2 r4 = r7.f95642g
                x03.e3 r5 = r7.f95643h
                x03.m1 r6 = r7.f95644i
                r7.f95640e = r1
                r7.f95639d = r3
                java.lang.Object r8 = r8.mo107339i(r4, r5, r6, r7)
                if (r8 != r0) goto L41
                goto L59
            L41:
                aw3.i r8 = (aw3.InterfaceC5604i) r8
                f23.e$z$a r3 = new f23.e$z$a
                f23.e r4 = f23.C26304e.this
                x03.m1 r5 = r7.f95644i
                java.lang.String r6 = r7.f95645j
                r3.<init>(r4, r5, r1, r6)
                r1 = 0
                r7.f95640e = r1
                r7.f95639d = r2
                java.lang.Object r7 = r8.collect(r3, r7)
                if (r7 != r0) goto L5a
            L59:
                return r0
            L5a:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.z.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((z) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C26304e(@NotNull InterfaceC0113a socialModule, @NotNull InterfaceC35906e networkingModule, @NotNull InterfaceC23888d recaptchaClient, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC21205g interfaceC21205g, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, @NotNull AbstractC84087k0 ioDispatcher, @NotNull C84666e resourceHelper, InterfaceC21200b interfaceC21200b) {
        Intrinsics.checkNotNullParameter(socialModule, "socialModule");
        Intrinsics.checkNotNullParameter(networkingModule, "networkingModule");
        Intrinsics.checkNotNullParameter(recaptchaClient, "recaptchaClient");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(resourceHelper, "resourceHelper");
        this.socialModule = socialModule;
        this.networkingModule = networkingModule;
        this.recaptchaClient = recaptchaClient;
        this.analyticsProvider = interfaceC76995a;
        this.clickStreamAnalyticsProvider = interfaceC76997c;
        this.telemetryProvider = interfaceC77012r;
        this.trustWidgetProvider = interfaceC21205g;
        this.performanceTrackerProvider = interfaceC21207i;
        this.experimentProvider = interfaceC77015u;
        this.sharedUIProvider = interfaceC21201c;
        this.ioDispatcher = ioDispatcher;
        this.resourceHelper = resourceHelper;
        this.migrationProvider = interfaceC21200b;
        this.buttonState = C53493s2.m167621h();
        this.socialButtonState = C53493s2.m167621h();
        this.inputState = C53493s2.m167621h();
        this.pageState = new C77120l(AbstractC77121m.a.f313229a);
        this.viewState = C5629u0.m25784a(new AbstractC71317s.Loading(null, 1, null));
        Boolean bool = Boolean.FALSE;
        this.showInfoCenteredSheet = C5629u0.m25784a(bool);
        this.showWebView = C5629u0.m25784a(bool);
        this.countDownState = C5629u0.m25784a(0);
        this.toastState = C53513x2.m167685f(new C2749h3(), null, 2, null);
        this.toastMsg = "";
        this.buttonClicked = new LinkedHashSet();
        this.showErrorDialog = C53513x2.m167685f(null, null, 2, null);
        this.navigationFlow = C5609k0.m25715b(0, 0, null, 6, null);
        this.navigationMutex = C35705g.m106817b(false, 1, null);
        ArrayList arrayList = new ArrayList();
        this.backgroundJobs = arrayList;
        arrayList.add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null));
        this.errorMessageToAnnounce = C53513x2.m167685f("", null, 2, null);
        this.inputsResolver = new h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A4 */
    public static /* synthetic */ void m78096A4(C26304e c26304e, AbstractC71317s.Success success, String str, String str2, String str3, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            success = null;
        }
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        c26304e.m78207z4(success, str, str2, str3, function0);
    }

    /* renamed from: C4 */
    public static /* synthetic */ void m78099C4(C26304e c26304e, EnumC21203e enumC21203e, EnumC21203e enumC21203e2, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        c26304e.m78132B4(enumC21203e, enumC21203e2, z14);
    }

    /* renamed from: y4 */
    public static final String m78130y4(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (String) tmp0.invoke(obj, obj2);
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: A, reason: from getter */
    public C7437d getNavigationViewModel() {
        return this.navigationViewModel;
    }

    /* renamed from: B4 */
    public final void m78132B4(EnumC21203e from, EnumC21203e to4, boolean isSingleTop) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new m(isSingleTop, to4, from, null), 3, null);
    }

    @Override // f23.InterfaceC26302c
    @NotNull
    /* renamed from: C0 */
    public InterfaceC5597e0<Boolean> mo78062C0() {
        return this.showWebView;
    }

    /* renamed from: D4 */
    public final void m78133D4(InterfaceC31268a.Completed action) {
        EnumC71299a authStepIdentifier = action.getAuthStepIdentifier();
        int i14 = authStepIdentifier == null ? -1 : c.f95484b[authStepIdentifier.ordinal()];
        if (i14 == 1) {
            m78145N4(action, EnumC71302d.f285690e);
            return;
        }
        if (i14 == 2) {
            m78145N4(action, EnumC71302d.f285689d);
            return;
        }
        if (i14 == 3) {
            EnumC21203e enumC21203e = EnumC21203e.f73084q;
            enumC21203e.m62311y(new MigrationIdentifiers(action.getAuthStepIdentifier(), action.getCmsToken(), action.getScenario(), action.getAuthStepVariant(), null, 16, null));
            m78132B4(null, enumC21203e, true);
        } else {
            if (i14 != 4) {
                return;
            }
            String loginScenarioType = action.getLoginScenarioType();
            if (loginScenarioType == null) {
                loginScenarioType = "";
            }
            m78096A4(this, null, null, null, loginScenarioType, new n(action), 7, null);
        }
    }

    @Override // v13.InterfaceC77110b
    /* renamed from: E2 */
    public ButtonModel mo78134E2(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.buttonState.get(id4);
    }

    /* renamed from: E4 */
    public final void m78135E4(ButtonModel buttonModel, String id4) {
        IdentitySubmitAction submitAction = buttonModel != null ? buttonModel.getSubmitAction() : null;
        if (submitAction == null) {
            return;
        }
        if (m78158W3(buttonModel)) {
            m78167Z3(submitAction.getRetrieveAtoLayout(), this.buttonClicked.contains(id4), m78159W4(), new q(id4, submitAction, buttonModel));
        } else {
            this.pageState.m241897i(AbstractC77121m.a.f313229a);
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: F */
    public void mo78063F() {
        mo78087s1(new C5904i0());
        this.networkingModule.mo107333c(new C53530d(EnumC71302d.f285690e, null, null, null, null, 30, null));
    }

    /* renamed from: F4 */
    public final void m78136F4(AbstractC23885a captchaError, Function1<? super C71320v, Unit> error) {
        error.invoke(new C5895e(m78169a4(captchaError)));
    }

    /* renamed from: G4 */
    public final void m78137G4(String captchaToken, IdentityCaptchaSafetyNetAndroidWidgetAction reCaptchaChallenge, IdentityCaptchaArkoseMobileAppWidgetAction arkoseCaptchaChallenge, List<IdentityAccountTakeOverInput> identityAtoInput, Function1<? super List<IdentityAccountTakeOverInput>, Unit> success, Function1<? super C71320v, Unit> error) {
        Unit unit;
        IdentityAccountTakeOverInput identityAccountTakeOverInputM197826d = C63529b.m197826d(reCaptchaChallenge, captchaToken);
        if (identityAccountTakeOverInputM197826d == null) {
            identityAccountTakeOverInputM197826d = C63529b.m197825c(arkoseCaptchaChallenge, captchaToken);
        }
        if (identityAccountTakeOverInputM197826d != null) {
            identityAtoInput.add(identityAccountTakeOverInputM197826d);
            success.invoke(identityAtoInput);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            error.invoke(new C5893d());
        }
    }

    /* renamed from: H4 */
    public final void m78138H4(Map<String, String> inputIds, List<IdentityAccountTakeOverInput> atoActions, IdentitySocialInput socialInput, String loadingElementId, String loginFlow, String context, ClickstreamAnalyticsData successAnalyticsData, String migrationContext) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c0(context, inputIds, atoActions, socialInput, migrationContext, successAnalyticsData, loadingElementId, loginFlow, null), 3, null);
    }

    @Override // v13.InterfaceC77124p
    /* renamed from: I2 */
    public void mo78139I2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.toastMsg = str;
    }

    /* renamed from: I4 */
    public final void m78140I4(Object submitAction) {
        if (submitAction instanceof IdentitySubmitAction) {
            this.socialModule.mo338d(m78160X3((IdentitySubmitAction) submitAction));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, o03.u1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, o03.s1] */
    /* JADX WARN: Type inference failed for: r15v5, types: [T, o03.a7] */
    /* renamed from: J4 */
    public void m78141J4(@NotNull Object submitAction, @NotNull Function1<? super List<IdentityAccountTakeOverInput>, Unit> success, @NotNull Function1<? super C71320v, Unit> error, List<IdentityATOWidgetAction> overrideAtoActions) {
        IdentityAccountTakeOverInput identityAccountTakeOverInputM197824b;
        Intrinsics.checkNotNullParameter(submitAction, "submitAction");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        if (overrideAtoActions == null) {
            overrideAtoActions = m78182f4(submitAction);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        ArrayList arrayList = new ArrayList();
        for (IdentityATOWidgetAction identityATOWidgetAction : overrideAtoActions) {
            IdentityCSRFAtoAction identityCSRFAtoAction = identityATOWidgetAction.getIdentityCSRFAtoAction();
            if (identityCSRFAtoAction != null && (identityAccountTakeOverInputM197824b = C63529b.m197824b(identityCSRFAtoAction)) != null) {
                arrayList.add(identityAccountTakeOverInputM197824b);
            }
            ?? identityCaptchaSafetyNetAndroidWidgetAction = identityATOWidgetAction.getIdentityCaptchaSafetyNetAndroidWidgetAction();
            if (identityCaptchaSafetyNetAndroidWidgetAction != 0) {
                objectRef.f160328d = identityCaptchaSafetyNetAndroidWidgetAction;
            }
            ?? identityCaptchaArkoseMobileAppWidgetAction = identityATOWidgetAction.getIdentityCaptchaArkoseMobileAppWidgetAction();
            if (identityCaptchaArkoseMobileAppWidgetAction != 0) {
                objectRef2.f160328d = identityCaptchaArkoseMobileAppWidgetAction;
            }
            ?? identityTrustWidgetAction = identityATOWidgetAction.getIdentityTrustWidgetAction();
            if (identityTrustWidgetAction != 0) {
                objectRef3.f160328d = identityTrustWidgetAction;
            }
        }
        if (objectRef3.f160328d != 0) {
            InterfaceC21205g interfaceC21205g = this.trustWidgetProvider;
            if (interfaceC21205g != null) {
                interfaceC21205g.getPayloadAsynchronously(new d0(objectRef3, arrayList, objectRef, objectRef2, this, success, error));
                return;
            }
            return;
        }
        T t14 = objectRef.f160328d;
        if (t14 == 0 && objectRef2.f160328d == 0) {
            success.invoke(arrayList);
        } else {
            m78168Z4((IdentityCaptchaSafetyNetAndroidWidgetAction) t14, (IdentityCaptchaArkoseMobileAppWidgetAction) objectRef2.f160328d, arrayList, success, error);
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: K */
    public void mo78064K(MigrationParams migrationParams) {
        this.migrationParams = migrationParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K4 */
    public final void m78142K4(SocialSessionResponse response, String nonce, EnumC81326m1 loginType) {
        SocialSessionFailureResponse socialSessionFailureResponse;
        SocialSessionFailureResponse.Analytic analytic;
        ClickStreamAnalytics clickStreamAnalytics;
        SocialSessionSuccessResponse socialSessionSuccessResponse;
        SocialSessionSuccessResponse.Analytic analytic2;
        ClickStreamAnalytics clickStreamAnalytics2;
        TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo;
        TravelerProfile travelerProfile;
        if (response == null || (socialSessionSuccessResponse = response.getSocialSessionSuccessResponse()) == null) {
            if (response == null || (socialSessionFailureResponse = response.getSocialSessionFailureResponse()) == null) {
                mo78087s1(new C21127q());
                String str = String.format("%s_ERROR", Arrays.copyOf(new Object[]{loginType}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                m78149Q4(loginType, new ErrorData(str, "Null response", "500"));
                return;
            }
            List<SocialSessionFailureResponse.Analytic> listM176153a = socialSessionFailureResponse.m176153a();
            if (listM176153a == null || (analytic = (SocialSessionFailureResponse.Analytic) CollectionsKt.firstOrNull(listM176153a)) == null || (clickStreamAnalytics = analytic.getClickStreamAnalytics()) == null) {
                return;
            }
            m78146O4(clickStreamAnalytics);
            IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = clickStreamAnalytics.getIdentityAnalyticsOutcomeEvent();
            String eventName = identityAnalyticsOutcomeEvent != null ? identityAnalyticsOutcomeEvent.getEventName() : null;
            mo78087s1(new C21125o(C41077t.m123595o(TuplesKt.m122991a("eventName", eventName != null ? eventName : ""), TuplesKt.m122991a("payload", String.valueOf(identityAnalyticsOutcomeEvent != null ? identityAnalyticsOutcomeEvent.getPayload() : null)))));
            return;
        }
        if (!Intrinsics.m123810e(socialSessionSuccessResponse.getNonce(), nonce)) {
            if (nonce == null) {
                nonce = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("nonceOnClient", nonce);
            String nonce2 = socialSessionSuccessResponse.getNonce();
            mo78087s1(new C21130t(C41077t.m123595o(pairM122991a, TuplesKt.m122991a("nonceFromResponse", nonce2 != null ? nonce2 : ""))));
        }
        InterfaceC35906e interfaceC35906e = this.networkingModule;
        EnumC71302d enumC71302d = EnumC71302d.f285690e;
        SocialSessionSuccessResponse.Profile profile = socialSessionSuccessResponse.getProfile();
        ULProfile uLProfileM197871l = (profile == null || (travelerProfile = profile.getTravelerProfile()) == null) ? null : C63535h.m197871l(travelerProfile);
        SocialSessionSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = socialSessionSuccessResponse.getLoyaltyMembershipInfo();
        if (loyaltyMembershipInfo != null && (travelerLoyaltyMembershipInfo = loyaltyMembershipInfo.getTravelerLoyaltyMembershipInfo()) != null) {
            objM197870k = C63535h.m197870k(travelerLoyaltyMembershipInfo);
        }
        interfaceC35906e.mo107333c(new C53530d(enumC71302d, OneKeyLoyaltyFragment.SIGN_IN, null, uLProfileM197871l, objM197870k, 4, null));
        mo78087s1(new C21126p());
        List<SocialSessionSuccessResponse.Analytic> listM176413a = socialSessionSuccessResponse.m176413a();
        if (listM176413a == null || (analytic2 = (SocialSessionSuccessResponse.Analytic) CollectionsKt.firstOrNull(listM176413a)) == null || (clickStreamAnalytics2 = analytic2.getClickStreamAnalytics()) == null) {
            return;
        }
        m78146O4(clickStreamAnalytics2);
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: L */
    public void mo78065L() {
        InterfaceC21200b interfaceC21200b = this.migrationProvider;
        if (interfaceC21200b != null) {
            interfaceC21200b.navigateBack();
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: L0 */
    public C77126r mo78066L0() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L4 */
    public void m78143L4(@NotNull Function1<? super List<IdentityAccountTakeOverInput>, Unit> success, @NotNull Function1<? super C71320v, Unit> error, List<? extends Object> overrideAtoActions) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        ArrayList arrayList = new ArrayList();
        if (overrideAtoActions == null) {
            overrideAtoActions = C41063f.m123527n();
        }
        for (Object obj : overrideAtoActions) {
            IdentityAccountTakeOverInput identityAccountTakeOverInputM197824b = C63529b.m197824b(obj instanceof IdentityCSRFAtoAction ? (IdentityCSRFAtoAction) obj : null);
            if (identityAccountTakeOverInputM197824b != null) {
                arrayList.add(identityAccountTakeOverInputM197824b);
            }
            T t14 = obj instanceof IdentityCaptchaSafetyNetAndroidWidgetAction ? (IdentityCaptchaSafetyNetAndroidWidgetAction) obj : 0;
            if (t14 != 0) {
                objectRef.f160328d = t14;
            }
            T t15 = obj instanceof IdentityTrustWidgetAction ? (IdentityTrustWidgetAction) obj : 0;
            if (t15 != 0) {
                objectRef2.f160328d = t15;
            }
            T t16 = obj instanceof IdentityCaptchaArkoseMobileAppWidgetAction ? (IdentityCaptchaArkoseMobileAppWidgetAction) obj : 0;
            if (t16 != 0) {
                objectRef3.f160328d = t16;
            }
        }
        if (objectRef2.f160328d != 0) {
            InterfaceC21205g interfaceC21205g = this.trustWidgetProvider;
            if (interfaceC21205g != null) {
                interfaceC21205g.getPayloadAsynchronously(new e0(objectRef2, arrayList, objectRef, objectRef3, this, success, error));
                return;
            }
            return;
        }
        T t17 = objectRef.f160328d;
        if (t17 == 0 && objectRef3.f160328d == 0) {
            success.invoke(arrayList);
        } else {
            m78168Z4((IdentityCaptchaSafetyNetAndroidWidgetAction) t17, (IdentityCaptchaArkoseMobileAppWidgetAction) objectRef3.f160328d, arrayList, success, error);
        }
    }

    /* renamed from: M4 */
    public final void m78144M4(InterfaceC31268a.Completed action) {
        String redirectContext = action.getRedirectContext();
        if (redirectContext == null) {
            redirectContext = "ORIGIN";
        }
        m78145N4(action, m78193n4(redirectContext));
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: N2 */
    public boolean mo78067N2() {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        return interfaceC77015u != null && InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312789l, false, 2, null);
    }

    /* renamed from: N4 */
    public final void m78145N4(InterfaceC31268a.Completed action, EnumC71302d successType) {
        List<SessionAction.Session> listM93196j = action.m93196j();
        if (listM93196j != null) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new f0(listM93196j, successType, action, null), 3, null);
        }
    }

    /* renamed from: O4 */
    public final void m78146O4(ClickStreamAnalytics clickStreamAnalytics) {
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = clickStreamAnalytics.getIdentityAnalyticsOutcomeEvent();
        if (identityAnalyticsOutcomeEvent != null) {
            mo78087s1(new C5915o(identityAnalyticsOutcomeEvent.getEventName(), identityAnalyticsOutcomeEvent.getPayload(), identityAnalyticsOutcomeEvent.getEventVersion()));
        }
    }

    @Override // v13.InterfaceC77123o
    /* renamed from: P0 */
    public void mo78147P0(@NotNull IdentitySocialButton identitySocialButton) {
        Intrinsics.checkNotNullParameter(identitySocialButton, "identitySocialButton");
        String egdsElementId = identitySocialButton.getEgdsElementId();
        if ((egdsElementId != null ? this.socialButtonState.putIfAbsent(egdsElementId, identitySocialButton) : null) == null) {
            mo78087s1(new C5927v());
        }
    }

    /* renamed from: P4 */
    public final void m78148P4(AbstractC71317s<IdentityLayoutQuery.Data> value) {
        IdentityErrorResponse identityErrorResponseM197835g;
        try {
            if (value instanceof AbstractC71317s.Error) {
                List<Throwable> listM223022b = ((AbstractC71317s.Error) value).m223022b();
                mo78087s1(new C5905j(listM223022b != null ? (Throwable) CollectionsKt.m123365x0(listM223022b, 0) : null));
            } else {
                if (!(value instanceof AbstractC71317s.Success) || (identityErrorResponseM197835g = C63530c.m197835g(C63530c.m197837i(((IdentityLayoutQuery.Data) ((AbstractC71317s.Success) value).mo223021a()).getIdentityLayout()))) == null) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("REFERRER_ID", identityErrorResponseM197835g.getClientSideImpressionEventAnalytics().getClientSideImpressionAnalytics().getReferrerId());
                mo78087s1(new C5907k(linkedHashMap));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: Q4 */
    public final void m78149Q4(EnumC81326m1 loginType, ErrorData error) {
        mo78087s1(new C5919q(loginType == EnumC81326m1.f335930k ? "sign_up.failed" : "sign_in.failed", error, null, 4, null));
    }

    @Override // f23.InterfaceC26302c
    @NotNull
    /* renamed from: R, reason: from getter */
    public C84666e getResourceHelper() {
        return this.resourceHelper;
    }

    @Override // v13.InterfaceC77116h
    /* renamed from: R2 */
    public void mo78150R2(@NotNull String id4, @NotNull String value) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        InputModel inputModel = this.inputState.get(id4);
        if (inputModel != null) {
            this.inputState.put(id4, InputModel.m241879c(inputModel, value, false, C78680i.m247035d(value, inputModel.m241882d()), null, 10, null));
            InterfaceC59321a passwordComponent = getPasswordComponent();
            if (passwordComponent != null) {
                passwordComponent.mo185535a();
            }
        }
    }

    /* renamed from: R4 */
    public final void m78151R4(IdentitySuccessResponse identitySuccessResponse, String previousLoadedElementId, String loginFlow) {
        EventData eventDataM197811b;
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM197841m = C63530c.m197841m(identitySuccessResponse);
        if (clientSideImpressionAnalyticsM197841m != null && (eventDataM197811b = C63528a.m197811b(clientSideImpressionAnalyticsM197841m)) != null) {
            mo78087s1(new C5897f(eventDataM197811b));
            m78203w4(eventDataM197811b);
        }
        m78202v4(previousLoadedElementId, C63530c.m197832d(identitySuccessResponse), loginFlow);
    }

    @Override // v13.InterfaceC77110b
    /* renamed from: S */
    public void mo78152S(@NotNull String id4, IdentitySubmitAction newAction, Boolean isEnabled, Boolean isVisible) {
        Intrinsics.checkNotNullParameter(id4, "id");
        ButtonModel buttonModel = this.buttonState.get(id4);
        if (buttonModel != null) {
            if (newAction == null) {
                newAction = buttonModel.getSubmitAction();
            }
            this.buttonState.put(id4, ButtonModel.m241860b(buttonModel, null, null, null, newAction, null, isEnabled != null ? isEnabled.booleanValue() : buttonModel.getIsEnabled(), isVisible != null ? isVisible.booleanValue() : buttonModel.getIsVisible(), 23, null));
        }
    }

    /* renamed from: S4 */
    public void m78153S4(Layout layout) {
        this.layout = layout;
    }

    /* renamed from: T4 */
    public void m78154T4(C7437d c7437d) {
        this.navigationViewModel = c7437d;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: U */
    public void mo78069U(IdentityOneTapSelection identityOneTapSelection) {
        this.oneTapAction = identityOneTapSelection;
    }

    /* renamed from: U4 */
    public void m78155U4(AbstractC7438e abstractC7438e) {
        this.screenContext = abstractC7438e;
    }

    /* renamed from: V4 */
    public final boolean m78156V4(AbstractC71317s.Success<IdentityFormSubmitMutation.Data> value) {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        return (interfaceC77015u != null && InterfaceC77015u.a.m241401a(interfaceC77015u, EnumC77014t.f312790m, false, 2, null)) || C63530c.m197850v(value.mo223021a());
    }

    @Override // v13.InterfaceC77116h
    /* renamed from: W */
    public InputModel mo78157W(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.inputState.get(id4);
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: W1 */
    public void mo78070W1(@NotNull EnumC21203e sharedUIScreen, @NotNull InterfaceC31268a action) {
        Function0<Unit> function0M31254v3;
        Function0<Unit> function0M31254v32;
        Function0<Unit> function0M31254v33;
        C33721b0 navController;
        Intrinsics.checkNotNullParameter(sharedUIScreen, "sharedUIScreen");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC31268a.a) {
            C7437d navigationViewModel = getNavigationViewModel();
            if (navigationViewModel == null || (navController = navigationViewModel.getNavController()) == null) {
                return;
            }
            navController.m100283f0();
            return;
        }
        if (action instanceof InterfaceC31268a.Completed) {
            switch (c.f95483a[sharedUIScreen.ordinal()]) {
                case 1:
                    EnumC21203e enumC21203e = EnumC21203e.f73079l;
                    enumC21203e.m62309w(((InterfaceC31268a.Completed) action).getRedirectContext());
                    m78099C4(this, EnumC21203e.f73078k, enumC21203e, false, 4, null);
                    break;
                case 2:
                    C7437d navigationViewModel2 = getNavigationViewModel();
                    if (navigationViewModel2 != null && (function0M31254v33 = navigationViewModel2.m31254v3()) != null) {
                        function0M31254v33.invoke();
                        break;
                    }
                    break;
                case 3:
                case 4:
                    m78195p4((InterfaceC31268a.Completed) action);
                    break;
                case 5:
                case 6:
                case 7:
                    m78144M4((InterfaceC31268a.Completed) action);
                    break;
            }
            return;
        }
        if (action instanceof InterfaceC31268a.g) {
            C7437d navigationViewModel3 = getNavigationViewModel();
            if (navigationViewModel3 == null || (function0M31254v32 = navigationViewModel3.m31254v3()) == null) {
                return;
            }
            function0M31254v32.invoke();
            return;
        }
        if (action instanceof InterfaceC31268a.f) {
            C7437d navigationViewModel4 = getNavigationViewModel();
            if (navigationViewModel4 == null || (function0M31254v3 = navigationViewModel4.m31254v3()) == null) {
                return;
            }
            function0M31254v3.invoke();
            return;
        }
        if (action instanceof InterfaceC31268a.GoToSharedScreenWithContext) {
            InterfaceC31268a.GoToSharedScreenWithContext goToSharedScreenWithContext = (InterfaceC31268a.GoToSharedScreenWithContext) action;
            goToSharedScreenWithContext.getScreen().m62309w(goToSharedScreenWithContext.getContext());
            EnumC21203e screen = goToSharedScreenWithContext.getScreen();
            InterfaceC77010p pageLocationProvider = this.networkingModule.getPageLocationProvider();
            screen.m62307u(pageLocationProvider != null ? pageLocationProvider.getCurrentPageLocation() : null);
            goToSharedScreenWithContext.getScreen().m62304r(goToSharedScreenWithContext.getEmail());
            goToSharedScreenWithContext.getScreen().m62308v(goToSharedScreenWithContext.getPhoneNumber());
            goToSharedScreenWithContext.getScreen().m62310x(null);
            goToSharedScreenWithContext.getScreen().m62306t(goToSharedScreenWithContext.getMigrationIdentifiers());
            m78099C4(this, goToSharedScreenWithContext.getFromScreen(), goToSharedScreenWithContext.getScreen(), false, 4, null);
            return;
        }
        if (action instanceof InterfaceC31268a.VerifyAtos) {
            m78143L4(new t(action), new u(action), ((InterfaceC31268a.VerifyAtos) action).m93206b());
            return;
        }
        if (action instanceof InterfaceC31268a.GoToWebView) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new v(action, this, null), 3, null);
            return;
        }
        if (action instanceof InterfaceC31268a.LoadULSDUIScreen) {
            InterfaceC31268a.LoadULSDUIScreen loadULSDUIScreen = (InterfaceC31268a.LoadULSDUIScreen) action;
            if (loadULSDUIScreen.getMigrationParams().getMigrationContext().length() <= 0 || loadULSDUIScreen.getMigrationParams().getMigrationStepIdentifier().length() <= 0) {
                m78172b5(loadULSDUIScreen);
            } else {
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new w(action, null), 3, null);
            }
        }
    }

    /* renamed from: W3 */
    public boolean m78158W3(@NotNull ButtonModel buttonModel) {
        boolean zMo185535a;
        AbstractC78679h abstractC78679hMo177207a;
        Intrinsics.checkNotNullParameter(buttonModel, "buttonModel");
        if (buttonModel.m241864e().isEmpty()) {
            return true;
        }
        InterfaceC59321a passwordComponent = getPasswordComponent();
        if (passwordComponent != null) {
            mo78150R2(passwordComponent.mo185538f(), passwordComponent.mo185536b());
            passwordComponent.mo185537d();
            zMo185535a = passwordComponent.mo185535a();
        } else {
            zMo185535a = true;
        }
        boolean z14 = false;
        for (String str : buttonModel.m241864e()) {
            if (m78163Y3(str) instanceof AbstractC78679h.a) {
                zMo185535a = false;
            }
            InterfaceC56825b nestedCheckboxComponent = getNestedCheckboxComponent();
            if (nestedCheckboxComponent != null && (abstractC78679hMo177207a = nestedCheckboxComponent.mo177207a(str)) != null && (abstractC78679hMo177207a instanceof AbstractC78679h.a)) {
                this.errorMessageToAnnounce.setValue(((AbstractC78679h.a) abstractC78679hMo177207a).getErrorMessage());
                z14 = true;
                zMo185535a = false;
            }
            if (!zMo185535a && !z14) {
                InterfaceC53449i1<String> interfaceC53449i1 = this.errorMessageToAnnounce;
                InputModel inputModelMo78157W = mo78157W(str);
                String strM241883e = inputModelMo78157W != null ? inputModelMo78157W.m241883e() : null;
                if (strM241883e == null) {
                    strM241883e = "";
                }
                interfaceC53449i1.setValue(strM241883e);
                z14 = true;
            }
        }
        return zMo185535a;
    }

    /* renamed from: W4 */
    public final boolean m78159W4() {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        if (interfaceC77015u != null) {
            return InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312783f, false, 2, null);
        }
        return false;
    }

    /* renamed from: X3 */
    public final Pair<String, String> m78160X3(IdentitySubmitAction identitySubmitAction) {
        IdentitySubmitAction.SaveCredentialsInputIds saveCredentialsInputIds = identitySubmitAction.getSaveCredentialsInputIds();
        IdentitySaveCredentialsInputIdsMapping identitySaveCredentialsInputIdsMapping = saveCredentialsInputIds != null ? saveCredentialsInputIds.getIdentitySaveCredentialsInputIdsMapping() : null;
        InputModel inputModel = this.inputState.get(identitySaveCredentialsInputIdsMapping != null ? identitySaveCredentialsInputIdsMapping.getUserName() : null);
        String value = inputModel != null ? inputModel.getValue() : null;
        InputModel inputModel2 = this.inputState.get(identitySaveCredentialsInputIdsMapping != null ? identitySaveCredentialsInputIdsMapping.getPassword() : null);
        String value2 = inputModel2 != null ? inputModel2.getValue() : null;
        if (value == null || StringsKt.m130339n0(value) || value2 == null || StringsKt.m130339n0(value2)) {
            return null;
        }
        return new Pair<>(value, value2);
    }

    /* renamed from: X4 */
    public final boolean m78161X4() {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        if (interfaceC77015u != null) {
            return InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312784g, false, 2, null);
        }
        return false;
    }

    @Override // v13.InterfaceC77112d
    @NotNull
    /* renamed from: Y */
    public InterfaceC5597e0<Integer> mo78162Y() {
        return this.countDownState;
    }

    /* renamed from: Y3 */
    public final AbstractC78679h m78163Y3(String id4) {
        List<Validations> listM241882d;
        AbstractC78679h validationResult;
        InputModel inputModelMo78157W = mo78157W(id4);
        if (inputModelMo78157W == null || ((listM241882d = inputModelMo78157W.m241882d()) != null && listM241882d.isEmpty())) {
            return AbstractC78679h.b.f322605a;
        }
        String value = inputModelMo78157W.getValue();
        if (value == null) {
            value = "";
        }
        mo78150R2(id4, value);
        InputModel inputModelMo78157W2 = mo78157W(id4);
        return (inputModelMo78157W2 == null || (validationResult = inputModelMo78157W2.getValidationResult()) == null) ? AbstractC78679h.b.f322605a : validationResult;
    }

    /* renamed from: Y4 */
    public final boolean m78164Y4() {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        if (interfaceC77015u != null) {
            return InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312785h, false, 2, null);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.String] */
    @Override // v13.InterfaceC77110b
    /* renamed from: Z */
    public void mo78165Z(@NotNull String id4) {
        IdentitySubmitAction submitAction;
        ClickstreamAnalyticsData clickstreamAnalyticsDataM271549a;
        IdentitySubmitAction submitAction2;
        Intrinsics.checkNotNullParameter(id4, "id");
        ButtonModel buttonModelMo78134E2 = mo78134E2(id4);
        String context = (buttonModelMo78134E2 == null || (submitAction2 = buttonModelMo78134E2.getSubmitAction()) == null) ? null : submitAction2.getContext();
        if (buttonModelMo78134E2 != null && (submitAction = buttonModelMo78134E2.getSubmitAction()) != null && (clickstreamAnalyticsDataM271549a = C86528f.m271549a(submitAction)) != null) {
            mo78087s1(new C71306h(clickstreamAnalyticsDataM271549a));
        }
        this.pageState.m241897i(new AbstractC77121m.Loading(id4));
        if (context == null || !StringsKt.m130301U(context, "SIGNIN", false, 2, null) || !StringsKt.m130301U(context, "confirmLoad", false, 2, null) || !m78164Y4()) {
            if ((buttonModelMo78134E2 != null ? buttonModelMo78134E2.getIdentityOtherOptionsSignInAction() : null) == null) {
                m78135E4(buttonModelMo78134E2, id4);
                return;
            }
            ClickstreamAnalyticsData clickstreamAnalyticsDataM197831c = C63530c.m197831c(buttonModelMo78134E2.getIdentityOtherOptionsSignInAction());
            if (clickstreamAnalyticsDataM197831c != null) {
                mo78087s1(new C71306h(clickstreamAnalyticsDataM197831c));
            }
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new p(null), 3, null);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (Map.Entry<String, InputModel> entry : this.inputState.entrySet()) {
            if (((String) objectRef.f160328d) == null) {
                objectRef.f160328d = entry.getValue().getValue();
                Unit unit = Unit.f159932a;
            }
        }
        C84086k.m264625d(C4089e1.m18680a(this), this.ioDispatcher, null, new o(objectRef, buttonModelMo78134E2, id4, null), 2, null);
    }

    @Override // v13.InterfaceC77110b
    /* renamed from: Z1 */
    public void mo78166Z1(@NotNull String id4, @NotNull List<String> noErrorRules, @NotNull List<String> visibilityRule, @NotNull List<String> availabilityRule, IdentitySubmitAction submitAction, IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction, boolean isEnabled, boolean isVisible) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(noErrorRules, "noErrorRules");
        Intrinsics.checkNotNullParameter(visibilityRule, "visibilityRule");
        Intrinsics.checkNotNullParameter(availabilityRule, "availabilityRule");
        this.buttonState.putIfAbsent(id4, new ButtonModel(noErrorRules, visibilityRule, availabilityRule, submitAction, identityOtherOptionsSignInAction, isEnabled, isVisible));
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: Z2, reason: from getter */
    public Layout getLayout() {
        return this.layout;
    }

    /* renamed from: Z3 */
    public final void m78167Z3(String layoutStr, boolean isButtonClicked, boolean alwaysRequestCSRF, Function1<? super List<IdentityATOWidgetAction>, Unit> onReceiveAtoActions) {
        if (layoutStr == null || !(isButtonClicked || alwaysRequestCSRF)) {
            onReceiveAtoActions.invoke(null);
        } else {
            this.backgroundJobs.add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(EnumC81306i1.INSTANCE.m257111b(layoutStr), onReceiveAtoActions, null), 3, null));
        }
    }

    /* renamed from: Z4 */
    public final void m78168Z4(IdentityCaptchaSafetyNetAndroidWidgetAction reCaptchaChallenge, IdentityCaptchaArkoseMobileAppWidgetAction arkoseCaptchaChallenge, List<IdentityAccountTakeOverInput> identityAtoInput, Function1<? super List<IdentityAccountTakeOverInput>, Unit> success, Function1<? super C71320v, Unit> error) {
        Function1<AbstractC5920q0, Unit> function1M31249q3;
        EnumC81345q0 type;
        if (Intrinsics.m123810e((arkoseCaptchaChallenge == null || (type = arkoseCaptchaChallenge.getType()) == null) ? null : type.getRawValue(), "CAPTCHA_ARKOSE_MOBILE_APP")) {
            mo78087s1(new C5887a(arkoseCaptchaChallenge));
            C7437d navigationViewModel = getNavigationViewModel();
            if (navigationViewModel != null && (function1M31249q3 = navigationViewModel.m31249q3()) != null) {
                function1M31249q3.invoke(new C5924s0(arkoseCaptchaChallenge.getPublicKey(), new h0(reCaptchaChallenge, arkoseCaptchaChallenge, identityAtoInput, success, error), new i0(error)));
            }
        }
        if (reCaptchaChallenge == null || reCaptchaChallenge.getSiteKey() == null) {
            return;
        }
        mo78087s1(new C5908k0(reCaptchaChallenge));
        this.recaptchaClient.mo70240a(reCaptchaChallenge.getSiteKey(), new j0(reCaptchaChallenge, arkoseCaptchaChallenge, identityAtoInput, success, error), new k0(error));
    }

    /* renamed from: a4 */
    public final Map<String, String> m78169a4(AbstractC23885a e14) {
        String errorMessage = e14.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = "";
        }
        Pair pairM122991a = TuplesKt.m122991a("errorMessage", errorMessage);
        Integer statusCode = e14.getStatusCode();
        String statusCodeString = statusCode != null ? CommonStatusCodes.getStatusCodeString(statusCode.intValue()) : null;
        return C41077t.m123595o(pairM122991a, TuplesKt.m122991a("statusCode", statusCodeString != null ? statusCodeString : ""));
    }

    /* renamed from: a5 */
    public final void m78170a5() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new n0(null), 3, null);
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: b0 */
    public void mo78072b0() {
        IdentityOneTapSelection oneTapAction = getOneTapAction();
        if (oneTapAction == null || this.oneTapLaunched) {
            return;
        }
        this.oneTapLaunched = true;
        mo78087s1(new C5897f(C63528a.m197815f(oneTapAction.getClientSideImpressionEventAnalytics())));
        this.socialModule.mo340f(new C33542d(this, oneTapAction));
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: b1 */
    public void mo78073b1(@NotNull InterfaceC46486m0 submitAction, IdentitySocialInput socialInput, @NotNull String loadingElementId, ClickstreamAnalyticsData successAnalyticsData) {
        Intrinsics.checkNotNullParameter(submitAction, "submitAction");
        Intrinsics.checkNotNullParameter(loadingElementId, "loadingElementId");
        String retrieveAtoLayout = submitAction instanceof IdentitySubmitAction ? ((IdentitySubmitAction) submitAction).getRetrieveAtoLayout() : submitAction instanceof IdentitySocialSubmitAction ? ((IdentitySocialSubmitAction) submitAction).getRetrieveAtoLayout() : null;
        this.pageState.m241897i(new AbstractC77121m.Loading(loadingElementId));
        m78167Z3(retrieveAtoLayout, this.buttonClicked.contains(submitAction), m78159W4(), new s(submitAction, socialInput, successAnalyticsData));
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: b3 */
    public void mo78074b3(C53608a c53608a) {
        this.legalConsentPopUpViewModel = c53608a;
    }

    @NotNull
    /* renamed from: b4 */
    public String m78171b4() {
        return "universal_login";
    }

    /* renamed from: b5 */
    public final void m78172b5(InterfaceC31268a.LoadULSDUIScreen action) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String migrationStepIdentifier = action.getMigrationParams().getMigrationStepIdentifier();
        if (migrationStepIdentifier == null) {
            migrationStepIdentifier = "";
        }
        linkedHashMap.put("MIGRATION_STEP_IDENTIFIER", migrationStepIdentifier);
        String migrationContext = action.getMigrationParams().getMigrationContext();
        linkedHashMap.put("MIGRATION_CONTEXT", migrationContext != null ? migrationContext : "");
        mo78087s1(new C5900g0(linkedHashMap));
    }

    @Override // v13.InterfaceC77119k
    @NotNull
    /* renamed from: c, reason: from getter */
    public C77120l getPageState() {
        return this.pageState;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: c0 */
    public void mo78075c0(@NotNull IdentityResendButton button, int maxTimerInSeconds, IdentitySubmitAction action) {
        Intrinsics.checkNotNullParameter(button, "button");
        mo78206y2(maxTimerInSeconds, 1);
        if (action != null) {
            m78167Z3(action.getRetrieveAtoLayout(), this.buttonClicked.contains(button), m78159W4(), new x(button, action));
        }
    }

    @Override // v13.InterfaceC77116h
    /* renamed from: c2 */
    public void mo78174c2(@NotNull String id4, String value, List<Validations> validationList) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.inputState.putIfAbsent(id4, new InputModel(value, false, null, validationList, 6, null));
    }

    /* renamed from: c4, reason: from getter */
    public C53608a getLegalConsentPopUpViewModel() {
        return this.legalConsentPopUpViewModel;
    }

    /* renamed from: c5 */
    public final void m78176c5() {
        for (Map.Entry<String, ButtonModel> entry : this.buttonState.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().m241862c().iterator();
            while (it.hasNext()) {
                InputModel inputModelMo78157W = mo78157W(it.next());
                if (inputModelMo78157W != null && inputModelMo78157W.getIsFocused()) {
                    mo78152S(key, null, Boolean.TRUE, null);
                    return;
                }
            }
            mo78152S(key, null, Boolean.TRUE, null);
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: d2 */
    public void mo78076d2() {
        getResourceHelper().m266460c();
    }

    @Override // v13.InterfaceC77116h
    @NotNull
    /* renamed from: d3 */
    public Function1<List<String>, List<String>> mo78177d3() {
        return this.inputsResolver;
    }

    /* renamed from: d4 */
    public final String m78178d4(Map<String, String> map) {
        String str = map.get(ULScreensKt.SCENARIO);
        return str == null ? "SIGNIN" : str;
    }

    /* renamed from: d5 */
    public final void m78179d5() {
        for (Map.Entry<String, ButtonModel> entry : this.buttonState.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().m241866g().iterator();
            while (it.hasNext()) {
                InputModel inputModelMo78157W = mo78157W(it.next());
                if (inputModelMo78157W != null && inputModelMo78157W.getIsFocused()) {
                    mo78152S(key, null, null, Boolean.TRUE);
                    return;
                }
            }
            mo78152S(key, null, null, Boolean.TRUE);
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: e3, reason: from getter */
    public MigrationParams getMigrationParams() {
        return this.migrationParams;
    }

    /* renamed from: e4 */
    public final String m78180e4(Object submitAction) {
        if (submitAction instanceof IdentitySubmitAction) {
            return ((IdentitySubmitAction) submitAction).getMigrationContext();
        }
        return null;
    }

    @Override // f23.InterfaceC26302c
    @NotNull
    /* renamed from: f0 */
    public InterfaceC5597e0<Boolean> mo78078f0() {
        return this.showInfoCenteredSheet;
    }

    @Override // v13.InterfaceC77123o
    /* renamed from: f3 */
    public void mo78181f3(@NotNull IdentitySocialButton identitySocialButton) {
        Intrinsics.checkNotNullParameter(identitySocialButton, "identitySocialButton");
        ClickstreamAnalyticsData clickstreamAnalyticsDataM271545a = C86527e.m271545a(identitySocialButton);
        if (clickstreamAnalyticsDataM271545a != null) {
            mo78087s1(new C71306h(clickstreamAnalyticsDataM271545a));
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new y(identitySocialButton, this, null), 3, null);
    }

    /* renamed from: f4 */
    public final List<IdentityATOWidgetAction> m78182f4(Object submitAction) {
        return submitAction instanceof IdentitySubmitAction ? C63529b.m197823a(((IdentitySubmitAction) submitAction).m176865c()) : submitAction instanceof IdentitySocialSubmitAction ? C63529b.m197828f(((IdentitySocialSubmitAction) submitAction).m176237d()) : C41063f.m123527n();
    }

    /* renamed from: g4 */
    public final String m78183g4(Object submitAction) {
        if (submitAction instanceof IdentitySubmitAction) {
            return ((IdentitySubmitAction) submitAction).getContext();
        }
        if (submitAction instanceof IdentitySocialSubmitAction) {
            return ((IdentitySocialSubmitAction) submitAction).getContext();
        }
        return null;
    }

    @Override // v13.InterfaceC77124p
    @NotNull
    public InterfaceC53449i1<C2749h3> getToastState() {
        return this.toastState;
    }

    @Override // f23.InterfaceC26302c
    @NotNull
    public InterfaceC5597e0<AbstractC71317s<IdentityLayoutQuery.Data>> getViewState() {
        return this.viewState;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: h2 */
    public boolean mo78079h2() {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        if (interfaceC77015u != null) {
            return InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312786i, false, 2, null);
        }
        return false;
    }

    /* renamed from: h4 */
    public final Map<String, String> m78184h4(Object submitAction) {
        if (submitAction instanceof IdentitySubmitAction) {
            IdentitySubmitAction identitySubmitAction = (IdentitySubmitAction) submitAction;
            Map<String, String> mapM123589B = C41077t.m123589B(m78205x4(identitySubmitAction.m176868f()));
            for (IdentitySubmitAction.RequestInputPairList requestInputPairList : identitySubmitAction.m176870h()) {
                mapM123589B.put(requestInputPairList.getIdentityRequestInputPair().getKey(), requestInputPairList.getIdentityRequestInputPair().getValue());
            }
            return mapM123589B;
        }
        if (!(submitAction instanceof IdentitySocialSubmitAction)) {
            return C41077t.m123590j();
        }
        IdentitySocialSubmitAction identitySocialSubmitAction = (IdentitySocialSubmitAction) submitAction;
        Map<String, String> mapM123589B2 = C41077t.m123589B(m78205x4(identitySocialSubmitAction.m176242i()));
        for (IdentitySocialSubmitAction.RequestInputPairList requestInputPairList2 : identitySocialSubmitAction.m176246m()) {
            mapM123589B2.put(requestInputPairList2.getIdentityRequestInputPair().getKey(), requestInputPairList2.getIdentityRequestInputPair().getValue());
        }
        return mapM123589B2;
    }

    @Override // v13.InterfaceC77118j
    /* renamed from: i0 */
    public void mo78185i0(@NotNull InterfaceC77117i action) {
        Object objM264625d;
        Intrinsics.checkNotNullParameter(action, "action");
        if (getNavigationViewModel() != null) {
            if (action.getResource() instanceof HttpURI) {
                objM264625d = C84086k.m264625d(C4089e1.m18680a(this), null, null, new r(action, this, null), 3, null);
            } else {
                mo78087s1(new C5894d0(C41077t.m123595o(TuplesKt.m122991a("LINK", String.valueOf(action.getResource())))));
                mo78187j0(AbstractC77121m.b.f313230a);
                objM264625d = Unit.f159932a;
            }
            if (objM264625d != null) {
                return;
            }
        }
        mo78087s1(new C5896e0());
        mo78187j0(AbstractC77121m.b.f313230a);
        Unit unit = Unit.f159932a;
    }

    /* renamed from: i4 */
    public final EventData m78186i4(Object submitAction) {
        if (submitAction instanceof IdentitySubmitAction) {
            return C63528a.m197820k(((IdentitySubmitAction) submitAction).getAnalytics());
        }
        if (submitAction instanceof IdentitySocialSubmitAction) {
            return C63528a.m197816g(((IdentitySocialSubmitAction) submitAction).getAnalytics());
        }
        return null;
    }

    @Override // v13.InterfaceC77119k
    /* renamed from: j0 */
    public void mo78187j0(@NotNull AbstractC77121m newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.pageState.m241897i(newState);
    }

    /* renamed from: j4, reason: from getter */
    public InterfaceC56825b getNestedCheckboxComponent() {
        return this.nestedCheckboxComponent;
    }

    @Override // v13.InterfaceC77116h
    @NotNull
    /* renamed from: k */
    public InterfaceC53449i1<String> mo78189k() {
        return this.errorMessageToAnnounce;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: k1 */
    public void mo78080k1() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new i(null), 3, null);
    }

    @Override // f23.InterfaceC26302c
    @NotNull
    /* renamed from: k3 */
    public InterfaceC53449i1<ErrorDialog> mo78081k3() {
        return this.showErrorDialog;
    }

    /* renamed from: k4, reason: from getter */
    public IdentityOneTapSelection getOneTapAction() {
        return this.oneTapAction;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: l3 */
    public void mo78082l3(@NotNull EnumC81292f2 identitySocialType, @NotNull OpenIdConnectInput openIdConnectInput, String nonce, @NotNull EnumC81326m1 loginType) {
        Intrinsics.checkNotNullParameter(identitySocialType, "identitySocialType");
        Intrinsics.checkNotNullParameter(openIdConnectInput, "openIdConnectInput");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new z(identitySocialType, openIdConnectInput, loginType, nonce, null), 3, null);
    }

    /* renamed from: l4, reason: from getter */
    public InterfaceC59321a getPasswordComponent() {
        return this.passwordComponent;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: m1 */
    public void mo78083m1() {
        InterfaceC21207i interfaceC21207i = this.performanceTrackerProvider;
        if (interfaceC21207i != null) {
            interfaceC21207i.componentReadyForInteraction(m78192m4(), m78171b4());
        }
    }

    @NotNull
    /* renamed from: m4 */
    public String m78192m4() {
        return mo78089u2() ? "app_account_contextual_login_ul_sdui" : "app_account_signin_ul";
    }

    /* renamed from: n4 */
    public final EnumC71302d m78193n4(String successType) {
        return Intrinsics.m123810e(successType, "ONE_KEY") ? EnumC71302d.f285689d : EnumC71302d.f285690e;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: o0 */
    public void mo78084o0(InterfaceC56825b interfaceC56825b) {
        this.nestedCheckboxComponent = interfaceC56825b;
    }

    @NotNull
    /* renamed from: o4, reason: from getter */
    public String getToastMsg() {
        return this.toastMsg;
    }

    @Override // f23.InterfaceC26302c
    public void onDestroy() {
        Iterator<T> it = this.backgroundJobs.iterator();
        while (it.hasNext()) {
            InterfaceC84046b2.a.m264439a((InterfaceC84046b2) it.next(), null, 1, null);
        }
        mo78076d2();
        this.socialModule.mo343i();
    }

    @Override // f23.InterfaceC26302c
    public void onStop() {
        if (mo78089u2()) {
            return;
        }
        this.socialModule.mo342h();
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: p1, reason: from getter */
    public CenteredSheetInfoModel getCenteredSheetInfoModel() {
        return this.centeredSheetInfoModel;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: p2 */
    public void mo78086p2(@NotNull Object submitAction, IdentitySocialInput socialInput, boolean shouldSaveCredentials, String loadingElementId, List<IdentityATOWidgetAction> overrideAtoActions, ClickstreamAnalyticsData successAnalyticsData) {
        Intrinsics.checkNotNullParameter(submitAction, "submitAction");
        m78141J4(submitAction, new a0(loadingElementId, this, submitAction, shouldSaveCredentials, socialInput, successAnalyticsData), new b0(), overrideAtoActions);
    }

    /* renamed from: p4 */
    public final void m78195p4(InterfaceC31268a.Completed action) {
        InterfaceC77015u interfaceC77015u = this.experimentProvider;
        if (interfaceC77015u == null || !InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312787j, false, 2, null)) {
            m78144M4(action);
        } else {
            m78133D4(action);
        }
    }

    /* renamed from: q4 */
    public final void m78196q4(IdentityErrorResponse errorResponse, String traceId) {
        Unit unit;
        IdentityErrorResponse.Action action;
        EventData eventDataM197811b;
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM197840l = C63530c.m197840l(errorResponse);
        if (clientSideImpressionAnalyticsM197840l != null && (eventDataM197811b = C63528a.m197811b(clientSideImpressionAnalyticsM197840l)) != null) {
            mo78087s1(new C5897f(eventDataM197811b));
        }
        ErrorFieldSummary errorFieldSummaryM197833e = C63530c.m197833e(C63530c.m197834f(errorResponse));
        IdentitySubmitAction identitySubmitAction = null;
        if (errorFieldSummaryM197833e != null) {
            mo78187j0(new AbstractC77121m.PartialError(new PartialErrorData(errorFieldSummaryM197833e.getHeading(), errorFieldSummaryM197833e.getErrorText(), errorFieldSummaryM197833e.getElementId())));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String heading = errorFieldSummaryM197833e.getHeading();
            if (heading == null) {
                heading = "";
            }
            linkedHashMap.put("HEADING", heading);
            linkedHashMap.put("ERROR_TEXT", errorFieldSummaryM197833e.getErrorText());
            linkedHashMap.put("REFERRER_ID", errorResponse.getClientSideImpressionEventAnalytics().getClientSideImpressionAnalytics().getReferrerId());
            if (traceId != null) {
                linkedHashMap.put("TRACE_ID", traceId);
            }
            mo78087s1(new C5909l(linkedHashMap));
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            mo78087s1(new C5903i());
            mo78187j0(AbstractC77121m.b.f313230a);
        }
        IdentityErrorResponse.UpdateAction updateAction = errorResponse.getUpdateAction();
        String actionForElement = updateAction != null ? updateAction.getActionForElement() : null;
        IdentityErrorResponse.UpdateAction updateAction2 = errorResponse.getUpdateAction();
        if (updateAction2 != null && (action = updateAction2.getAction()) != null) {
            identitySubmitAction = action.getIdentitySubmitAction();
        }
        IdentitySubmitAction identitySubmitAction2 = identitySubmitAction;
        if (actionForElement == null || identitySubmitAction2 == null) {
            return;
        }
        InterfaceC77110b.a.m241870b(this, actionForElement, identitySubmitAction2, null, null, 12, null);
    }

    /* renamed from: r4 */
    public final void m78197r4() {
        m78170a5();
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: s1 */
    public void mo78087s1(@NotNull InterfaceC71309k event) {
        InterfaceC76997c interfaceC76997c;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C71301c) {
            InterfaceC76997c interfaceC76997c2 = this.clickStreamAnalyticsProvider;
            if (interfaceC76997c2 != null) {
                C76998d.m241378m(interfaceC76997c2, (C71301c) event);
                return;
            }
            return;
        }
        if (event instanceof C71320v) {
            InterfaceC77012r interfaceC77012r = this.telemetryProvider;
            if (interfaceC77012r != null) {
                C77013s.m241398a(interfaceC77012r, (C71320v) event);
                return;
            }
            return;
        }
        if (event instanceof C71303e) {
            InterfaceC76995a interfaceC76995a = this.analyticsProvider;
            if (interfaceC76995a != null) {
                C76996b.m241365b(interfaceC76995a, ((C71303e) event).getEvent());
                return;
            }
            return;
        }
        if (!(event instanceof C71306h) || (interfaceC76997c = this.clickStreamAnalyticsProvider) == null) {
            return;
        }
        C76998d.m241377l(interfaceC76997c, (C71306h) event);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: s4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m78198s4(t03.AbstractC71317s<j03.IdentityFormSubmitMutation.Data> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof f23.C26304e.e
            if (r0 == 0) goto L13
            r0 = r6
            f23.e$e r0 = (f23.C26304e.e) r0
            int r1 = r0.f95529g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f95529g = r1
            goto L18
        L13:
            f23.e$e r0 = new f23.e$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f95527e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f95529g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f95526d
            f23.e r4 = (f23.C26304e) r4
            kotlin.ResultKt.m122984b(r6)
            goto L98
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            java.lang.Object r6 = r5.mo223021a()
            j03.b$b r6 = (j03.IdentityFormSubmitMutation.Data) r6
            if (r6 == 0) goto L9b
            j03.b$c r6 = r6.getIdentityFormSubmit()
            if (r6 == 0) goto L9b
            o03.f4 r6 = r6.getIdentityResponse()
            if (r6 == 0) goto L9b
            o03.e6 r2 = r6.getIdentitySuccessResponse()
            if (r2 == 0) goto L64
            o03.e6 r5 = r6.getIdentitySuccessResponse()
            kotlin.jvm.internal.Intrinsics.m123812g(r5)
            r0.f95526d = r4
            r0.f95529g = r3
            java.lang.Object r5 = r4.m78201u4(r5, r0)
            if (r5 != r1) goto L98
            return r1
        L64:
            o03.a2 r0 = r6.getIdentityErrorResponse()
            if (r0 == 0) goto L81
            o03.a2 r6 = r6.getIdentityErrorResponse()
            kotlin.jvm.internal.Intrinsics.m123812g(r6)
            java.lang.String r0 = "null cannot be cast to non-null type com.eg.universal_login.networking.model.ULResultState.Success<com.eg.universal_login.networking.IdentityFormSubmitMutation.Data>"
            kotlin.jvm.internal.Intrinsics.m123813h(r5, r0)
            t03.s$c r5 = (t03.AbstractC71317s.Success) r5
            java.lang.String r5 = r5.getTraceId()
            r4.m78196q4(r6, r5)
            goto L98
        L81:
            o03.d4 r5 = r6.getIdentityResendPasscodeSubmitResponse()
            if (r5 == 0) goto L8b
            r4.m78197r4()
            goto L98
        L8b:
            b23.a0 r5 = new b23.a0
            r5.<init>()
            r4.mo78087s1(r5)
            v13.m$b r5 = v13.AbstractC77121m.b.f313230a
            r4.mo78187j0(r5)
        L98:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            goto L9c
        L9b:
            r5 = 0
        L9c:
            if (r5 != 0) goto Lab
            b23.a0 r5 = new b23.a0
            r5.<init>()
            r4.mo78087s1(r5)
            v13.m$b r5 = v13.AbstractC77121m.b.f313230a
            r4.mo78187j0(r5)
        Lab:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.m78198s4(t03.s, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // v13.InterfaceC77116h
    /* renamed from: t0 */
    public void mo78199t0(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        for (Map.Entry<String, InputModel> entry : this.inputState.entrySet()) {
            String key = entry.getKey();
            this.inputState.put(key, InputModel.m241879c(entry.getValue(), null, Intrinsics.m123810e(key, id4), null, null, 13, null));
        }
        m78179d5();
        m78176c5();
    }

    /* renamed from: t4 */
    public final Object m78200t4(AbstractC71317s<IdentityFormSubmitMutation.Data> abstractC71317s, String str, String str2, Continuation<? super Unit> continuation) {
        IdentityFormSubmitMutation.IdentityFormSubmit identityFormSubmit;
        IdentityResponse identityResponseM197836h;
        IdentitySuccessResponse identitySuccessResponseM197839k;
        IdentityFormSubmitMutation.Data dataMo223021a = abstractC71317s.mo223021a();
        if (dataMo223021a != null && (identityFormSubmit = dataMo223021a.getIdentityFormSubmit()) != null && (identityResponseM197836h = C63530c.m197836h(identityFormSubmit)) != null && (identitySuccessResponseM197839k = C63530c.m197839k(identityResponseM197836h)) != null) {
            m78151R4(identitySuccessResponseM197839k, str, str2);
        }
        Object objM78198s4 = m78198s4(abstractC71317s, continuation);
        return objM78198s4 == C23268a.m68194g() ? objM78198s4 : Unit.f159932a;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: u0 */
    public void mo78088u0(CenteredSheetInfoModel centeredSheetInfoModel) {
        this.centeredSheetInfoModel = centeredSheetInfoModel;
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: u2 */
    public boolean mo78089u2() {
        return Intrinsics.m123810e(getScreenContext(), AbstractC7438e.b.f38437b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: u4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m78201u4(o03.IdentitySuccessResponse r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f23.C26304e.m78201u4(o03.e6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: v4 */
    public final void m78202v4(String previousLoadedElementId, String currentLoadedElementId, String loginFlow) {
        if (previousLoadedElementId != null) {
            if (Intrinsics.m123810e(previousLoadedElementId, "create-password-button-create-password") && Intrinsics.m123810e(loginFlow, "SIGNUP")) {
                mo78087s1(new C5926u());
            }
            if (Intrinsics.m123810e(previousLoadedElementId, "confirm-account-continue-button") && Intrinsics.m123810e(loginFlow, "SIGNIN")) {
                mo78087s1(new C5923s("email otp", "email otp with password"));
            } else if (Intrinsics.m123810e(previousLoadedElementId, "confirm-password-button-sign-in") && Intrinsics.m123810e(loginFlow, "SIGNIN")) {
                mo78087s1(new C5923s("enter password", "enter password"));
            }
        }
        if (currentLoadedElementId != null) {
            C77009o c77009o = C77009o.f312778a;
            if (c77009o.m241393a().contains(currentLoadedElementId) && Intrinsics.m123810e(loginFlow, "SIGNIN")) {
                mo78087s1(new C5921r());
            } else if (c77009o.m241394b().contains(currentLoadedElementId) && Intrinsics.m123810e(loginFlow, "SIGNUP")) {
                mo78087s1(new C5925t());
            }
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: w2, reason: from getter */
    public AbstractC7438e getScreenContext() {
        return this.screenContext;
    }

    /* renamed from: w4 */
    public final void m78203w4(EventData eventData) {
        String eventName = eventData.getEventName();
        switch (eventName.hashCode()) {
            case -1562212258:
                if (eventName.equals("APP.UL.SIGNUP_ORCHESTRATORSOCIALSUBMIT.SUCCESS.SOCIAL_GOOGLE")) {
                    mo78087s1(new C5929x("sign_up.succeeded", ClickStreamEventConstants.KEY_MAP_PROVIDER_GOOGLE));
                    return;
                }
                return;
            case -1350709565:
                if (!eventName.equals("APP.UL.SIGNIN_ONEIDENTITY.SUCCESS.SOCIAL_GOOGLE")) {
                    return;
                }
                break;
            case 91626081:
                if (!eventName.equals("APP.UL.SIGNIN_ORCHESTRATORSOCIALSUBMIT.SUCCESS.SOCIAL_FACEBOOK")) {
                    return;
                }
                mo78087s1(new C5929x("sign_in.succeeded", "Facebook"));
                return;
            case 323931051:
                if (eventName.equals("APP.UL.SIGNUP_ORCHESTRATORSOCIALSUBMIT.SUCCESS.SOCIAL_FACEBOOK")) {
                    mo78087s1(new C5929x("sign_up.succeeded", "Facebook"));
                    return;
                }
                return;
            case 886705300:
                if (!eventName.equals("APP.UL.SIGNIN_ORCHESTRATORSOCIALSUBMIT.SUCCESS.SOCIAL_GOOGLE")) {
                    return;
                }
                break;
            case 1714556112:
                if (!eventName.equals("APP.UL.SIGNIN_ONEIDENTITY.SUCCESS.SOCIAL_FACEBOOK")) {
                    return;
                }
                mo78087s1(new C5929x("sign_in.succeeded", "Facebook"));
                return;
            default:
                return;
        }
        mo78087s1(new C5929x("sign_in.succeeded", ClickStreamEventConstants.KEY_MAP_PROVIDER_GOOGLE));
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: x */
    public void mo78091x() {
        mo78081k3().setValue(new ErrorDialog(null, null, null, new l0(), new m0(), 7, null));
    }

    @Override // v13.InterfaceC77123o
    /* renamed from: x0 */
    public IdentitySocialButton mo78204x0(@NotNull String googleSocialButtonId) {
        Intrinsics.checkNotNullParameter(googleSocialButtonId, "googleSocialButtonId");
        IdentitySocialButton identitySocialButton = this.socialButtonState.get(googleSocialButtonId);
        if (identitySocialButton != null) {
            return identitySocialButton;
        }
        mo78087s1(new C5928w(C41077t.m123595o(TuplesKt.m122991a("ID", googleSocialButtonId))));
        return null;
    }

    @NotNull
    /* renamed from: x4 */
    public Map<String, String> m78205x4(@NotNull List<String> inputIds) {
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        List<String> list = inputIds;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(obj, "");
        }
        Map<String, String> mapM123589B = C41077t.m123589B(linkedHashMap);
        SnapshotStateMap<String, InputModel> snapshotStateMap = this.inputState;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, InputModel> entry : snapshotStateMap.entrySet()) {
            if (linkedHashMap.keySet().contains(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str = (String) entry2.getKey();
            String value = ((InputModel) entry2.getValue()).getValue();
            if (value == null) {
                value = "";
            }
            final j jVar = j.f95567d;
            mapM123589B.merge(str, value, new BiFunction() { // from class: f23.d
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    return C26304e.m78130y4(jVar, obj2, obj3);
                }
            });
        }
        return mapM123589B;
    }

    @Override // v13.InterfaceC77112d
    /* renamed from: y2 */
    public void mo78206y2(int total, int interval) {
        if (this.countDownTimer == null) {
            mo78162Y().setValue(Integer.valueOf(total));
            g0 g0Var = new g0(total * 1000, interval * 1000);
            this.countDownTimer = g0Var;
            g0Var.start();
        }
    }

    @Override // f23.InterfaceC26302c
    /* renamed from: z2 */
    public void mo78092z2(InterfaceC59321a interfaceC59321a) {
        this.passwordComponent = interfaceC59321a;
    }

    /* renamed from: z4 */
    public final void m78207z4(AbstractC71317s.Success<IdentityFormSubmitMutation.Data> value, String loadingElementId, String loginFlow, String loginScenarioType, Function0<Unit> onscreenFinished) {
        C33721b0 navController;
        IdentityFormSubmitMutation.Data dataMo223021a;
        IdentitySuccessResponse identitySuccessResponseM197839k = C63530c.m197839k(C63530c.m197836h((value == null || (dataMo223021a = value.mo223021a()) == null) ? null : dataMo223021a.getIdentityFormSubmit()));
        if (identitySuccessResponseM197839k != null) {
            if (loginFlow == null) {
                loginFlow = "";
            }
            m78151R4(identitySuccessResponseM197839k, loadingElementId, loginFlow);
        }
        EnumC21203e enumC21203e = EnumC21203e.f73078k;
        InterfaceC77010p pageLocationProvider = this.networkingModule.getPageLocationProvider();
        enumC21203e.m62307u(pageLocationProvider != null ? pageLocationProvider.getCurrentPageLocation() : null);
        enumC21203e.m62305s(loginScenarioType);
        C7437d navigationViewModel = getNavigationViewModel();
        if (navigationViewModel != null) {
            navigationViewModel.m31244B3(new k(navigationViewModel, onscreenFinished));
        }
        C7437d navigationViewModel2 = getNavigationViewModel();
        if (((navigationViewModel2 == null || (navController = navigationViewModel2.getNavController()) == null) ? null : navController.m100249A()) == null) {
            C84086k.m264625d(C4089e1.m18680a(this), this.ioDispatcher, null, new l(loginScenarioType, onscreenFinished, null), 2, null);
        } else {
            m78099C4(this, null, enumC21203e, false, 4, null);
        }
    }
}

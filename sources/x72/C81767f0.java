package x72;

import a03.C0083j;
import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import b82.AbstractC6229y0;
import b82.ActionState;
import b82.ButtonState;
import b82.C6204m;
import b82.C6205m0;
import b82.C6216s;
import b82.CheckboxState;
import b82.DialogError;
import b82.EnumC6182b;
import b82.EnumC6195h0;
import b82.InputState;
import b82.InterfaceC6183b0;
import b82.InterfaceC6184c;
import b82.InterfaceC6189e0;
import b82.InterfaceC6191f0;
import b82.InterfaceC6199j0;
import b82.InterfaceC6202l;
import b82.InterfaceC6206n;
import b82.InterfaceC6207n0;
import b82.InterfaceC6213q0;
import b82.InterfaceC6214r;
import b82.InterfaceC6226x;
import b82.InterfaceC6230z;
import b82.PartialError;
import b82.SocialAuthStateInputs;
import b82.SocialButtonState;
import bw.CreateSocialSessionMutation;
import bw.CreateSocialSessionUsingSDKMutation;
import bw.InitialAuthFormQuery;
import bw.InitialAuthFormSubmitMutation;
import bw.OnDevicePasswordStorageAuthSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.identity.common.C9260a;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9302q0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import h82.MigrationIdentifiers;
import io.ably.lib.realtime.Presence;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AuthenticateUsingSocialSDKRequestInput;
import md0.ContextInput;
import md0.EnumC47821fm;
import md0.EnumC49068lm;
import md0.IdentityAccountTakeOverInput;
import md0.IdentityClientContextInput;
import md0.InitialAuthFormRequestInput;
import md0.OnDevicePasswordStorageRequestInput;
import md0.OpenIdConnectInput;
import md0.ol1;
import org.jetbrains.annotations.NotNull;
import p191dw.AuthenticateUsingSocialSDKFailureResponse;
import p191dw.AuthenticateUsingSocialSDKSuccessResponse;
import p191dw.ClickStreamAnalytics;
import p191dw.InitialAuthFormSubmitFailureResponseFragment;
import p191dw.InitialAuthFormSubmitSuccessResponseFragment;
import p191dw.InitialAuthFormSuccessResponse;
import p191dw.OnDevicePasswordStorageFailureResponse;
import p191dw.OnDevicePasswordStorageFallbackResponse;
import p191dw.OnDevicePasswordStorageResponse;
import p191dw.OnDevicePasswordStorageSuccessResponse;
import p191dw.SocialSessionFailureResponse;
import p191dw.SocialSessionResponse;
import p191dw.SocialSessionSuccessResponse;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityAuthenticateAction;
import p689w1.EnumC78664a;
import t72.AbstractC71858c;
import t72.C71856a;
import t72.C71864i;
import t82.AbstractC71891h;
import t82.C71896m;
import t82.C71897n;
import t82.FacebookAuthState;
import t82.GoogleAuthState;
import t82.SocialError;
import t82.WebViewResult;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import u82.AbstractC75075b;
import u82.C75074a;
import uz2.AbstractC76863d;
import uz2.EGError;
import x72.C81767f0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: InitialAuthViewModel.kt */
@Metadata(m122959d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J-\u0010-\u001a\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\u00172\u0006\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00172\u0006\u00100\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J'\u00107\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+2\u0006\u00100\u001a\u0002062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J'\u0010>\u001a\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u00020<0(2\b\u0010=\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00172\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00172\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u00172\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\u00020\u00172\u0006\u0010A\u001a\u00020@2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ'\u0010R\u001a\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u00020<0(2\b\b\u0002\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\bV\u0010WJ%\u0010Z\u001a\u00020\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020X0T2\u0006\u0010Y\u001a\u00020+H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\u00172\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020\u00172\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010g\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\bi\u0010jJ\u0019\u0010m\u001a\u00020\u00172\b\b\u0002\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020kH\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bq\u0010rJ\u001f\u0010s\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\bs\u0010tJ'\u0010u\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010,\u001a\u00020+2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020kH\u0002¢\u0006\u0004\bw\u0010pJ\u0017\u0010y\u001a\u00020\u00172\u0006\u0010x\u001a\u00020kH\u0002¢\u0006\u0004\by\u0010nJ\u0017\u0010{\u001a\u00020\u00172\u0006\u0010z\u001a\u00020kH\u0002¢\u0006\u0004\b{\u0010nJ\u0017\u0010|\u001a\u00020\u00172\u0006\u0010z\u001a\u00020kH\u0002¢\u0006\u0004\b|\u0010nJ\u0017\u0010}\u001a\u00020\u00172\u0006\u0010z\u001a\u00020kH\u0002¢\u0006\u0004\b}\u0010nJ\u000f\u0010~\u001a\u00020\u0017H\u0002¢\u0006\u0004\b~\u0010]J\u001a\u0010\u0080\u0001\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u007fH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J(\u0010\u0082\u0001\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020<0(H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J(\u0010\u0084\u0001\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020<0(H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001J\u0011\u0010\u0085\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0085\u0001\u0010]J\u001f\u0010\u0089\u0001\u001a\u00030\u0088\u00012\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00172\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u0091\u0001\u001a\u00020\u00172\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0017\u0010\u0093\u0001\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0005\b\u0093\u0001\u0010rJ\u001c\u0010\u0095\u0001\u001a\u00020\u00172\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0094\u0001¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001a\u0010\u0097\u0001\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0081\u0001J\"\u0010\u0098\u0001\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J1\u0010\u009b\u0001\u001a\u00020\u00172\f\u0010*\u001a\b\u0012\u0004\u0012\u00020<0(2\u0006\u0010Y\u001a\u00020+2\t\b\u0002\u0010\u009a\u0001\u001a\u00020+¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u00172\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0017\u0010±\u0001\u001a\u00020+8\u0002X\u0082D¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R,\u0010¹\u0001\u001a\u0005\u0018\u00010²\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R,\u0010Á\u0001\u001a\u0005\u0018\u00010º\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R,\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010\u0092\u0001R,\u0010Î\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R\u001d\u0010Ô\u0001\u001a\u00030Ï\u00018\u0006¢\u0006\u0010\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R3\u0010Ù\u0001\u001a\u001e\u0012\u0019\u0012\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0(\u0012\u0004\u0012\u00020+\u0018\u00010Ö\u00010Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001¨\u0006Ú\u0001"}, m122960d2 = {"Lx72/f0;", "Landroidx/lifecycle/d1;", "Lb82/b0;", "La03/j;", "mutationViewModel", "Lmd0/u40;", "contextInput", "Lmd0/rj1;", "identityClientContextInput", "Ltz2/u;", "telemetry", "Lt72/i;", "atoViewModel", "Lg82/d;", "smsOTPNavigationActionHandler", "Lt82/n;", "socialViewModel", "<init>", "(La03/j;Lmd0/u40;Lmd0/rj1;Ltz2/u;Lt72/i;Lg82/d;Lt82/n;)V", "Lt82/h$b;", "authState", "Lt82/j;", "error", "", "T3", "(Lt82/h$b;Lt82/j;)V", "Lt82/h$c;", "U3", "(Lt82/h$c;Lt82/j;)V", "Lb82/y0$b;", "ulIntents", "Landroid/content/Context;", "context", "g4", "(Lb82/y0$b;Landroid/content/Context;)V", "Lb82/y0$h;", "Lb82/h0;", "odpsType", "F4", "(Lb82/y0$h;Landroid/content/Context;Lb82/h0;)V", "", "", "atos", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "i4", "(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;)V", "Lt72/c;", "result", "h4", "(Lt72/c;Ljava/lang/String;Landroid/content/Context;)V", "Lt72/c$a;", "k4", "(Lt72/c$a;)V", "Lt72/c$b;", "s4", "(Ljava/lang/String;Lt72/c$b;Landroid/content/Context;)V", "Lb82/y0$c;", "j4", "(Lb82/y0$c;)V", "Lmd0/yh1;", "emailInput", "W3", "(Ljava/util/List;Ljava/lang/String;)V", "Lb82/p0;", "socialAuthStateInputs", "Y3", "(Lb82/p0;)V", "Ldw/i9;", "socialSessionResponse", "q4", "(Ldw/i9;Lb82/p0;)V", "p4", "(Ldw/i9;)V", "Ldw/f9;", "failureResponse", "o4", "(Ldw/f9;)V", "Ldw/k9;", "successResponse", "r4", "(Lb82/p0;Ldw/k9;)V", "d4", "(Ljava/util/List;Lb82/p0;)V", "Luz2/d$c;", "Lbw/c$c;", "n4", "(Luz2/d$c;)V", "Lbw/t$b;", "email", "m4", "(Luz2/d$c;Ljava/lang/String;)V", "t4", "()V", "Lw1/a;", "toggleableState", "E3", "(Lw1/a;)V", "Lb82/y;", "newState", "l4", "(Lb82/y;)V", "Lb82/y0$a;", "f4", "(Lb82/y0$a;Landroid/content/Context;)V", "w4", "(Ljava/lang/String;)V", "", "isAccept", "F3", "(Z)V", "H4", "()Z", "C4", "(Landroid/content/Context;)V", "E4", "(Landroid/content/Context;Ljava/lang/String;)V", "D4", "(Landroid/content/Context;Ljava/lang/String;Lb82/h0;)V", "G4", "isShowLoading", "y4", "isEnabled", "x4", "z4", "A4", "B4", "Lb82/y0;", "S3", "(Lb82/y0;)V", "N3", "(Landroid/content/Context;Ljava/util/List;)V", "M3", "O3", "Lmd0/lm;", "authenticationFlowVariant", "Lg82/e;", "L3", "(Lmd0/lm;)Lg82/e;", "Lbw/q$b;", "data", "v4", "(Lbw/q$b;)V", "Ltz2/v;", "tracking", "R3", "(Ltz2/v;)V", "P3", "Ldw/k7$e;", "u4", "(Ldw/k7$e;)V", "K2", "r1", "(Landroid/content/Context;Lb82/y0;)V", "password", "b4", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Lt82/o;", "webViewResult", "V3", "(Lt82/o;)V", "d", "La03/j;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lmd0/rj1;", "g", "Ltz2/u;", "h", "Lt72/i;", "i", "Lg82/d;", "j", "Lt82/n;", "k", "Ljava/lang/String;", "screenName", "Lx72/r;", "l", "Lx72/r;", "J3", "()Lx72/r;", "setInitialAuthLegalPopupSource", "(Lx72/r;)V", "initialAuthLegalPopupSource", "Lx72/s;", "m", "Lx72/s;", "K3", "()Lx72/s;", "setInitialAuthSource", "(Lx72/s;)V", "initialAuthSource", "n", "Ltz2/v;", "getTracking", "()Ltz2/v;", "setTracking", "Lb82/r;", "o", "Lb82/r;", "I3", "()Lb82/r;", "setGenericErrorProvider", "(Lb82/r;)V", "genericErrorProvider", "Lb82/l;", "p", "Lb82/l;", "H3", "()Lb82/l;", "dialogErrorProvider", "Law3/e0;", "Lkotlin/Pair;", "q", "Law3/e0;", "atosListFlow", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x72.f0 */
/* loaded from: classes19.dex */
public final class C81767f0 extends AbstractC4086d1 implements InterfaceC6183b0 {

    /* renamed from: d, reason: from kotlin metadata */
    public final C0083j mutationViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    public final IdentityClientContextInput identityClientContextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC74589u telemetry;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C71864i atoViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    public final InterfaceC29132d smsOTPNavigationActionHandler;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C71897n socialViewModel;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String screenName;

    /* renamed from: l, reason: from kotlin metadata */
    public C81782r initialAuthLegalPopupSource;

    /* renamed from: m, reason: from kotlin metadata */
    public C81783s initialAuthSource;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC74590v tracking;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC6214r genericErrorProvider;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6202l dialogErrorProvider;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<List<IdentityAccountTakeOverInput>, String>> atosListFlow;

    /* compiled from: InitialAuthViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthViewModel$1", m123675f = "InitialAuthViewModel.kt", m123676l = {129}, m123677m = "invokeSuspend")
    /* renamed from: x72.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338110d;

        /* compiled from: InitialAuthViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x72.f0$a$a, reason: collision with other inner class name */
        public static final class C90301a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C81767f0 f338112d;

            public C90301a(C81767f0 c81767f0) {
                this.f338112d = c81767f0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC71891h abstractC71891h, Continuation<? super Unit> continuation) {
                if (abstractC71891h instanceof AbstractC71891h.SignInWithSocialAuthState) {
                    AbstractC71891h.SignInWithSocialAuthState signInWithSocialAuthState = (AbstractC71891h.SignInWithSocialAuthState) abstractC71891h;
                    this.f338112d.m258936U3(signInWithSocialAuthState, signInWithSocialAuthState.getError());
                } else if (abstractC71891h instanceof AbstractC71891h.SignInWithCredentialAuthState) {
                    AbstractC71891h.SignInWithCredentialAuthState signInWithCredentialAuthState = (AbstractC71891h.SignInWithCredentialAuthState) abstractC71891h;
                    this.f338112d.m258935T3(signInWithCredentialAuthState, signInWithCredentialAuthState.getError());
                } else if (!Intrinsics.m123810e(abstractC71891h, AbstractC71891h.a.f288250a)) {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C81767f0.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f338110d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC71891h> interfaceC5625s0M224387a = C81767f0.this.socialViewModel.getOdpsAuthProvider().m224387a();
                C90301a c90301a = new C90301a(C81767f0.this);
                this.f338110d = 1;
                if (interfaceC5625s0M224387a.collect(c90301a, this) == objM68194g) {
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

    /* compiled from: InitialAuthViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthViewModel$2", m123675f = "InitialAuthViewModel.kt", m123676l = {150}, m123677m = "invokeSuspend")
    /* renamed from: x72.f0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338113d;

        /* compiled from: InitialAuthViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0000\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u001a\u0010\u0006\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lt82/f;", "authState", "Lkotlin/Pair;", "", "Lmd0/yh1;", "", "atos", "<anonymous>", "(Lt82/f;Lkotlin/Pair;)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthViewModel$2$1", m123675f = "InitialAuthViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: x72.f0$b$a */
        public static final class a extends SuspendLambda implements Function3<GoogleAuthState, Pair<? extends List<? extends IdentityAccountTakeOverInput>, ? extends String>, Continuation<? super Pair<? extends GoogleAuthState, ? extends Pair<? extends List<? extends IdentityAccountTakeOverInput>, ? extends String>>>, Object> {

            /* renamed from: d */
            public int f338115d;

            /* renamed from: e */
            public /* synthetic */ Object f338116e;

            /* renamed from: f */
            public /* synthetic */ Object f338117f;

            public a(Continuation<? super a> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f338115d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return TuplesKt.m122991a((GoogleAuthState) this.f338116e, (Pair) this.f338117f);
            }

            @Override // kotlin.jvm.functions.Function3
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(GoogleAuthState googleAuthState, Pair<? extends List<IdentityAccountTakeOverInput>, String> pair, Continuation<? super Pair<GoogleAuthState, ? extends Pair<? extends List<IdentityAccountTakeOverInput>, String>>> continuation) {
                a aVar = new a(continuation);
                aVar.f338116e = googleAuthState;
                aVar.f338117f = pair;
                return aVar.invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: InitialAuthViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x72.f0$b$b, reason: collision with other inner class name */
        public static final class C90302b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C81767f0 f338118d;

            public C90302b(C81767f0 c81767f0) {
                this.f338118d = c81767f0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<GoogleAuthState, ? extends Pair<? extends List<IdentityAccountTakeOverInput>, String>> pair, Continuation<? super Unit> continuation) {
                InterfaceC6199j0 partialErrorProvider;
                GoogleAuthState googleAuthStateM122967a = pair.m122967a();
                Pair<? extends List<IdentityAccountTakeOverInput>, String> pairM122968b = pair.m122968b();
                List<IdentityAccountTakeOverInput> listM122970e = pairM122968b != null ? pairM122968b.m122970e() : null;
                if (listM122970e != null && !listM122970e.isEmpty() && Intrinsics.m123810e(pairM122968b.m122971f(), "GoogleAtoList")) {
                    if (googleAuthStateM122967a.getError() != null) {
                        SystemEvent systemEvent = new SystemEvent("GoogleAuthError", EnumC86408b.f356602g);
                        InterfaceC74589u interfaceC74589u = this.f338118d.telemetry;
                        if (interfaceC74589u != null) {
                            InterfaceC74589u.a.m234665b(interfaceC74589u, systemEvent, googleAuthStateM122967a.getError().m224403a(), null, null, 12, null);
                        }
                        C81783s initialAuthSource = this.f338118d.getInitialAuthSource();
                        if (initialAuthSource != null && (partialErrorProvider = initialAuthSource.getPartialErrorProvider()) != null) {
                            partialErrorProvider.mo27384b(new PartialError(null, true, 1, null));
                        }
                        this.f338118d.m258960x4(true);
                        this.f338118d.m258956t4();
                        this.f338118d.socialViewModel.getGoogleAuthProvider().m224379c();
                    } else if (googleAuthStateM122967a.getGoogleAuth() != null) {
                        this.f338118d.m258941d4(pairM122968b.m122970e(), googleAuthStateM122967a.getGoogleAuth());
                    }
                }
                return Unit.f159932a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C81767f0.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f338113d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25702o = C5608k.m25702o(C81767f0.this.socialViewModel.getGoogleAuthProvider().m224377a(), C81767f0.this.atosListFlow, new a(null));
                C90302b c90302b = new C90302b(C81767f0.this);
                this.f338113d = 1;
                if (interfaceC5604iM25702o.collect(c90302b, this) == objM68194g) {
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

    /* compiled from: InitialAuthViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthViewModel$3", m123675f = "InitialAuthViewModel.kt", m123676l = {180}, m123677m = "invokeSuspend")
    /* renamed from: x72.f0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338119d;

        /* compiled from: InitialAuthViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0000\u0012\u0018\u0012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u001a\u0010\u0006\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lt82/d;", "authState", "Lkotlin/Pair;", "", "Lmd0/yh1;", "", "atos", "<anonymous>", "(Lt82/d;Lkotlin/Pair;)Lkotlin/Pair;"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthViewModel$3$1", m123675f = "InitialAuthViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: x72.f0$c$a */
        public static final class a extends SuspendLambda implements Function3<FacebookAuthState, Pair<? extends List<? extends IdentityAccountTakeOverInput>, ? extends String>, Continuation<? super Pair<? extends FacebookAuthState, ? extends Pair<? extends List<? extends IdentityAccountTakeOverInput>, ? extends String>>>, Object> {

            /* renamed from: d */
            public int f338121d;

            /* renamed from: e */
            public /* synthetic */ Object f338122e;

            /* renamed from: f */
            public /* synthetic */ Object f338123f;

            public a(Continuation<? super a> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f338121d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return TuplesKt.m122991a((FacebookAuthState) this.f338122e, (Pair) this.f338123f);
            }

            @Override // kotlin.jvm.functions.Function3
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(FacebookAuthState facebookAuthState, Pair<? extends List<IdentityAccountTakeOverInput>, String> pair, Continuation<? super Pair<FacebookAuthState, ? extends Pair<? extends List<IdentityAccountTakeOverInput>, String>>> continuation) {
                a aVar = new a(continuation);
                aVar.f338122e = facebookAuthState;
                aVar.f338123f = pair;
                return aVar.invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: InitialAuthViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: x72.f0$c$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C81767f0 f338124d;

            public b(C81767f0 c81767f0) {
                this.f338124d = c81767f0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<FacebookAuthState, ? extends Pair<? extends List<IdentityAccountTakeOverInput>, String>> pair, Continuation<? super Unit> continuation) {
                InterfaceC6199j0 partialErrorProvider;
                FacebookAuthState facebookAuthStateM122967a = pair.m122967a();
                Pair<? extends List<IdentityAccountTakeOverInput>, String> pairM122968b = pair.m122968b();
                List<IdentityAccountTakeOverInput> listM122970e = pairM122968b != null ? pairM122968b.m122970e() : null;
                if (listM122970e != null && !listM122970e.isEmpty() && Intrinsics.m123810e(pairM122968b.m122971f(), "FacebookAtoList")) {
                    if (facebookAuthStateM122967a.getError() != null) {
                        SystemEvent systemEvent = new SystemEvent("FacebookAuthError", EnumC86408b.f356602g);
                        InterfaceC74589u interfaceC74589u = this.f338124d.telemetry;
                        if (interfaceC74589u != null) {
                            InterfaceC74589u.a.m234665b(interfaceC74589u, systemEvent, facebookAuthStateM122967a.getError().m224403a(), null, null, 12, null);
                        }
                        C81783s initialAuthSource = this.f338124d.getInitialAuthSource();
                        if (initialAuthSource != null && (partialErrorProvider = initialAuthSource.getPartialErrorProvider()) != null) {
                            partialErrorProvider.mo27384b(new PartialError(null, true, 1, null));
                        }
                        this.f338124d.m258960x4(true);
                        this.f338124d.m258956t4();
                        this.f338124d.socialViewModel.getFacebookAuthProvider().m224365l();
                    } else if (facebookAuthStateM122967a.getFacebookAuth() != null) {
                        this.f338124d.m258941d4(pairM122968b.m122970e(), facebookAuthStateM122967a.getFacebookAuth());
                    }
                }
                return Unit.f159932a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C81767f0.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f338119d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25702o = C5608k.m25702o(C81767f0.this.socialViewModel.getFacebookAuthProvider().m224360f(), C81767f0.this.atosListFlow, new a(null));
                b bVar = new b(C81767f0.this);
                this.f338119d = 1;
                if (interfaceC5604iM25702o.collect(bVar, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InitialAuthViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.initialauth.InitialAuthViewModel$4$1", m123675f = "InitialAuthViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m123677m = "invokeSuspend")
    /* renamed from: x72.f0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338125d;

        /* renamed from: e */
        public final /* synthetic */ C75074a f338126e;

        /* renamed from: f */
        public final /* synthetic */ C81767f0 f338127f;

        /* compiled from: InitialAuthViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x72.f0$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C81767f0 f338128d;

            public a(C81767f0 c81767f0) {
                this.f338128d = c81767f0;
            }

            /* renamed from: c */
            public static final Unit m258969c(C81767f0 c81767f0) {
                c81767f0.getDialogErrorProvider().mo27395b(null);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC75075b abstractC75075b, Continuation<? super Unit> continuation) {
                Map<String, String> mapM224403a;
                InterfaceC29132d interfaceC29132d;
                if (abstractC75075b instanceof AbstractC75075b.b) {
                    this.f338128d.m258960x4(true);
                    this.f338128d.m258956t4();
                } else if (abstractC75075b instanceof AbstractC75075b.a) {
                    InterfaceC74589u interfaceC74589u = this.f338128d.telemetry;
                    if (interfaceC74589u != null) {
                        InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("NAVER-NaverWebViewCanceled", EnumC86408b.f356600e), C41077t.m123590j(), null, null, 12, null);
                    }
                    this.f338128d.socialViewModel.getNaverAuthProvider().m235332h(AbstractC75075b.b.f303123a);
                } else if (abstractC75075b instanceof AbstractC75075b.LaunchWebView) {
                    String url = ((AbstractC75075b.LaunchWebView) abstractC75075b).getUrl();
                    if (url != null && (interfaceC29132d = this.f338128d.smsOTPNavigationActionHandler) != null) {
                        interfaceC29132d.goToWebView(url);
                    }
                    InterfaceC74589u interfaceC74589u2 = this.f338128d.telemetry;
                    if (interfaceC74589u2 != null) {
                        InterfaceC74589u.a.m234666c(interfaceC74589u2, new SystemEvent("NAVER-NaverWebViewStarted", EnumC86408b.f356600e), C41077t.m123590j(), null, null, 12, null);
                    }
                } else if (abstractC75075b instanceof AbstractC75075b.SignInError) {
                    InterfaceC6202l dialogErrorProvider = this.f338128d.getDialogErrorProvider();
                    final C81767f0 c81767f0 = this.f338128d;
                    dialogErrorProvider.mo27395b(new DialogError(null, null, null, null, new Function0() { // from class: x72.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81767f0.d.a.m258969c(c81767f0);
                        }
                    }, 15, null));
                    SocialError error = ((AbstractC75075b.SignInError) abstractC75075b).getError();
                    if (error != null && (mapM224403a = error.m224403a()) != null) {
                        C81767f0 c81767f02 = this.f338128d;
                        String str = mapM224403a.get(Key.EVENT_NAME);
                        if (str != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, String> entry : mapM224403a.entrySet()) {
                                if (!Intrinsics.m123810e(entry.getKey(), Key.EVENT_NAME)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            InterfaceC74589u interfaceC74589u3 = c81767f02.telemetry;
                            if (interfaceC74589u3 != null) {
                                InterfaceC74589u.a.m234666c(interfaceC74589u3, new SystemEvent(str, EnumC86408b.f356602g), linkedHashMap, null, null, 12, null);
                            }
                        }
                    }
                    this.f338128d.socialViewModel.getNaverAuthProvider().m235330f();
                } else {
                    if (!(abstractC75075b instanceof AbstractC75075b.SignInWithWebViewResult)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SocialAuthStateInputs naverAuth = ((AbstractC75075b.SignInWithWebViewResult) abstractC75075b).getNaverAuth();
                    if (naverAuth != null) {
                        this.f338128d.m258939Y3(naverAuth);
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C75074a c75074a, C81767f0 c81767f0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f338126e = c75074a;
            this.f338127f = c81767f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f338126e, this.f338127f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f338125d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC75075b> interfaceC5625s0M235325a = this.f338126e.m235325a();
                a aVar = new a(this.f338127f);
                this.f338125d = 1;
                if (interfaceC5625s0M235325a.collect(aVar, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InitialAuthViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x72.f0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f338129a;

        static {
            int[] iArr = new int[EnumC49068lm.values().length];
            try {
                iArr[EnumC49068lm.f195083h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC49068lm.f195087l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f338129a = iArr;
        }
    }

    public C81767f0(C0083j c0083j, @NotNull ContextInput contextInput, IdentityClientContextInput identityClientContextInput, InterfaceC74589u interfaceC74589u, @NotNull C71864i atoViewModel, InterfaceC29132d interfaceC29132d, @NotNull C71897n socialViewModel) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(atoViewModel, "atoViewModel");
        Intrinsics.checkNotNullParameter(socialViewModel, "socialViewModel");
        this.mutationViewModel = c0083j;
        this.contextInput = contextInput;
        this.identityClientContextInput = identityClientContextInput;
        this.telemetry = interfaceC74589u;
        this.atoViewModel = atoViewModel;
        this.smsOTPNavigationActionHandler = interfaceC29132d;
        this.socialViewModel = socialViewModel;
        this.screenName = "InitialAuthScreen";
        this.genericErrorProvider = new C6216s();
        this.dialogErrorProvider = new C6204m();
        this.atosListFlow = C5629u0.m25784a(null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(null), 3, null);
        C75074a naverAuthProvider = socialViewModel.getNaverAuthProvider();
        if (naverAuthProvider != null) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(naverAuthProvider, this, null), 3, null);
        }
    }

    /* renamed from: G3 */
    public static /* synthetic */ void m258895G3(C81767f0 c81767f0, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c81767f0.m258921F3(z14);
    }

    /* renamed from: H4 */
    private final boolean m258896H4() {
        InterfaceC6230z emailInputProvider;
        C81783s c81783s = this.initialAuthSource;
        return Intrinsics.m123810e((c81783s == null || (emailInputProvider = c81783s.getEmailInputProvider()) == null) ? null : Boolean.valueOf(emailInputProvider.validate()), Boolean.TRUE);
    }

    /* renamed from: Q3 */
    public static final Unit m258897Q3(Context context, C81767f0 runOnce) {
        Intrinsics.checkNotNullParameter(runOnce, "$this$runOnce");
        runOnce.socialViewModel.m224417x3(context);
        return Unit.f159932a;
    }

    /* renamed from: X3 */
    public static final Unit m258898X3(C81767f0 c81767f0, String str, AbstractC76863d result) {
        InterfaceC6184c buttonProvider;
        List<InitialAuthFormSubmitFailureResponseFragment.AccountTakeOverWidget> listM69309a;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEventM259012e;
        InterfaceC6199j0 partialErrorProvider;
        InterfaceC6184c buttonProvider2;
        List<InitialAuthFormSubmitSuccessResponseFragment.BackButtonATOWidget> listM68547b;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEventM259033z;
        InterfaceC6199j0 partialErrorProvider2;
        InterfaceC6199j0 partialErrorProvider3;
        InterfaceC6191f0 odpsProvider;
        Intrinsics.checkNotNullParameter(result, "result");
        C81783s c81783s = c81767f0.initialAuthSource;
        if (c81783s != null && (odpsProvider = c81783s.getOdpsProvider()) != null) {
            odpsProvider.mo27369b(new ActionState(EnumC6182b.f32355f, EnumC6195h0.f32375e));
        }
        if (result instanceof AbstractC76863d.Error) {
            C81783s c81783s2 = c81767f0.initialAuthSource;
            if (c81783s2 != null && (partialErrorProvider3 = c81783s2.getPartialErrorProvider()) != null) {
                partialErrorProvider3.mo27384b(new PartialError(null, true, 1, null));
            }
            c81767f0.m258961y4(false);
            InterfaceC74589u interfaceC74589u = c81767f0.telemetry;
            if (interfaceC74589u != null) {
                C9286i1.m36444d(interfaceC74589u, "LoginTelemetry.InitialAuthContinueButtonMutation", (AbstractC76863d.Error) result);
            }
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit().getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitSuccessResponseFragment() != null) {
                C81783s c81783s3 = c81767f0.initialAuthSource;
                if (c81783s3 != null && (partialErrorProvider2 = c81783s3.getPartialErrorProvider()) != null) {
                    partialErrorProvider2.mo27384b(new PartialError(null, false, 2, null));
                }
                c81767f0.m258961y4(false);
                InterfaceC74590v interfaceC74590v = c81767f0.tracking;
                if (interfaceC74590v != null && (identityAnalyticsOutcomeEventM259033z = C81781q.m259033z(((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit())) != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEventM259033z, interfaceC74590v);
                }
                InterfaceC6214r interfaceC6214r = c81767f0.genericErrorProvider;
                if (interfaceC6214r != null) {
                    interfaceC6214r.mo27428b(false);
                }
                C81783s c81783s4 = c81767f0.initialAuthSource;
                if (c81783s4 != null && (buttonProvider2 = c81783s4.getButtonProvider()) != null) {
                    InitialAuthFormSubmitSuccessResponseFragment initialAuthFormSubmitSuccessResponseFragment = ((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit().getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitSuccessResponseFragment();
                    buttonProvider2.mo27349f((initialAuthFormSubmitSuccessResponseFragment == null || (listM68547b = initialAuthFormSubmitSuccessResponseFragment.m68547b()) == null) ? null : C9260a.m36439d(listM68547b));
                }
                InterfaceC29132d interfaceC29132d = c81767f0.smsOTPNavigationActionHandler;
                if (interfaceC29132d != null) {
                    InitialAuthFormSubmitSuccessResponseFragment initialAuthFormSubmitSuccessResponseFragment2 = ((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit().getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitSuccessResponseFragment();
                    EnumC29133e enumC29133eM258928L3 = c81767f0.m258928L3(initialAuthFormSubmitSuccessResponseFragment2 != null ? initialAuthFormSubmitSuccessResponseFragment2.getAuthenticationFlowVariant() : null);
                    InitialAuthFormSubmitSuccessResponseFragment initialAuthFormSubmitSuccessResponseFragment3 = ((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit().getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitSuccessResponseFragment();
                    InterfaceC29132d.a.m86710a(interfaceC29132d, null, enumC29133eM258928L3, str, null, null, null, initialAuthFormSubmitSuccessResponseFragment3 != null ? initialAuthFormSubmitSuccessResponseFragment3.getFlowScenario() : null, 57, null);
                }
                InterfaceC74589u interfaceC74589u2 = c81767f0.telemetry;
                if (interfaceC74589u2 != null) {
                    C9286i1.m36446f(interfaceC74589u2, "LoginTelemetry.InitialAuthContinueButtonMutation");
                }
            } else {
                C81783s c81783s5 = c81767f0.initialAuthSource;
                if (c81783s5 != null && (partialErrorProvider = c81783s5.getPartialErrorProvider()) != null) {
                    partialErrorProvider.mo27384b(new PartialError(C81781q.m259008a(((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit()), false, 2, null));
                }
                c81767f0.m258961y4(false);
                InterfaceC74590v interfaceC74590v2 = c81767f0.tracking;
                if (interfaceC74590v2 != null && (identityAnalyticsOutcomeEventM259012e = C81781q.m259012e(((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit())) != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEventM259012e, interfaceC74590v2);
                }
                C81783s c81783s6 = c81767f0.initialAuthSource;
                if (c81783s6 != null && (buttonProvider = c81783s6.getButtonProvider()) != null) {
                    InitialAuthFormSubmitFailureResponseFragment initialAuthFormSubmitFailureResponseFragment = ((InitialAuthFormSubmitMutation.Data) success.mo240752a()).getInitialAuthFormSubmit().getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitFailureResponseFragment();
                    buttonProvider.mo27349f((initialAuthFormSubmitFailureResponseFragment == null || (listM69309a = initialAuthFormSubmitFailureResponseFragment.m69309a()) == null) ? null : C9260a.m36436a(listM69309a));
                }
                InterfaceC74589u interfaceC74589u3 = c81767f0.telemetry;
                if (interfaceC74589u3 != null) {
                    C9286i1.m36445e(interfaceC74589u3, "LoginTelemetry.InitialAuthContinueButtonMutation", null, 2, null);
                }
            }
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: Z3 */
    public static final Unit m258899Z3(C81767f0 c81767f0, SocialAuthStateInputs socialAuthStateInputs, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            C75074a naverAuthProvider = c81767f0.socialViewModel.getNaverAuthProvider();
            if (naverAuthProvider != null) {
                naverAuthProvider.m235332h(new AbstractC75075b.SignInError(null, 1, null));
            }
            InterfaceC74589u interfaceC74589u = c81767f0.telemetry;
            if (interfaceC74589u != null) {
                SystemEvent systemEvent = new SystemEvent("NAVER-NaverCreateSocialSessionErrorResult", EnumC86408b.f356602g);
                List<EGError> listM240754c = ((AbstractC76863d.Error) result).m240754c();
                String strE0 = listM240754c != null ? CollectionsKt.m123302E0(listM240754c, null, null, null, 0, null, new Function1() { // from class: x72.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81767f0.m258900a4((EGError) obj);
                    }
                }, 31, null) : null;
                if (strE0 == null) {
                    strE0 = "";
                }
                InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41076s.m123584f(TuplesKt.m122991a("errors", strE0)), null, null, 12, null);
            }
        } else if (result instanceof AbstractC76863d.Success) {
            CreateSocialSessionMutation.CreateSocialSession createSocialSession = ((CreateSocialSessionMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getCreateSocialSession();
            c81767f0.m258953q4(createSocialSession != null ? createSocialSession.getSocialSessionResponse() : null, socialAuthStateInputs);
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: a4 */
    public static final CharSequence m258900a4(EGError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMessage();
    }

    /* renamed from: c4 */
    public static final Unit m258901c4(C81767f0 c81767f0, String str, AbstractC76863d result) {
        InterfaceC6199j0 partialErrorProvider;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c81767f0.m258956t4();
            C81783s c81783s = c81767f0.initialAuthSource;
            if (c81783s != null && (partialErrorProvider = c81783s.getPartialErrorProvider()) != null) {
                partialErrorProvider.mo27384b(new PartialError(null, true, 1, null));
            }
            c81767f0.m258960x4(true);
            InterfaceC74589u interfaceC74589u = c81767f0.telemetry;
            if (interfaceC74589u != null) {
                C9286i1.m36444d(interfaceC74589u, "LoginTelemetry.InitialAuthOdpsPasswordMutation", (AbstractC76863d.Error) result);
            }
        } else if (result instanceof AbstractC76863d.Success) {
            c81767f0.m258949m4((AbstractC76863d.Success) result, str);
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: e4 */
    public static final Unit m258902e4(C81767f0 c81767f0, AbstractC76863d result) {
        InterfaceC6199j0 partialErrorProvider;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            C81783s c81783s = c81767f0.initialAuthSource;
            if (c81783s != null && (partialErrorProvider = c81783s.getPartialErrorProvider()) != null) {
                partialErrorProvider.mo27384b(new PartialError(null, true, 1, null));
            }
            c81767f0.m258960x4(true);
            c81767f0.m258956t4();
            InterfaceC74589u interfaceC74589u = c81767f0.telemetry;
            if (interfaceC74589u != null) {
                C9286i1.m36444d(interfaceC74589u, "LoginTelemetry.InitialAuthSocialMutation", (AbstractC76863d.Error) result);
            }
        } else if (result instanceof AbstractC76863d.Success) {
            c81767f0.m258950n4((AbstractC76863d.Success) result);
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: A4 */
    public final void m258915A4(boolean isEnabled) {
        InterfaceC6230z emailInputProvider;
        C81783s c81783s = this.initialAuthSource;
        if (c81783s == null || (emailInputProvider = c81783s.getEmailInputProvider()) == null) {
            return;
        }
        emailInputProvider.setEnabled(isEnabled);
    }

    /* renamed from: B4 */
    public final void m258916B4() {
        InterfaceC6226x rootCheckBoxProvider;
        InterfaceC6189e0 initialAuthCheckBoxProviderImpl;
        C81782r c81782r;
        InterfaceC6226x rootCheckBoxProvider2;
        InterfaceC6189e0 initialAuthCheckBoxProviderImpl2;
        InterfaceC5625s0<CheckboxState> interfaceC5625s0Mo27365e;
        CheckboxState value;
        EnumC78664a enumC78664a;
        List<InterfaceC6226x> listM259037d;
        InterfaceC5625s0<CheckboxState> interfaceC5625s0Mo27365e2;
        CheckboxState value2;
        C81782r c81782r2 = this.initialAuthLegalPopupSource;
        if (c81782r2 == null || (rootCheckBoxProvider = c81782r2.getRootCheckBoxProvider()) == null || (initialAuthCheckBoxProviderImpl = rootCheckBoxProvider.getInitialAuthCheckBoxProviderImpl()) == null || (c81782r = this.initialAuthLegalPopupSource) == null || (rootCheckBoxProvider2 = c81782r.getRootCheckBoxProvider()) == null || (initialAuthCheckBoxProviderImpl2 = rootCheckBoxProvider2.getInitialAuthCheckBoxProviderImpl()) == null || (interfaceC5625s0Mo27365e = initialAuthCheckBoxProviderImpl2.mo27365e()) == null || (value = interfaceC5625s0Mo27365e.getValue()) == null) {
            return;
        }
        C81782r c81782r3 = this.initialAuthLegalPopupSource;
        if (c81782r3 == null || (listM259037d = c81782r3.m259037d()) == null) {
            enumC78664a = EnumC78664a.Off;
            break;
        }
        List<InterfaceC6226x> list = listM259037d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC6189e0 initialAuthCheckBoxProviderImpl3 = ((InterfaceC6226x) it.next()).getInitialAuthCheckBoxProviderImpl();
                if (((initialAuthCheckBoxProviderImpl3 == null || (interfaceC5625s0Mo27365e2 = initialAuthCheckBoxProviderImpl3.mo27365e()) == null || (value2 = interfaceC5625s0Mo27365e2.getValue()) == null) ? null : value2.getToggleableState()) != EnumC78664a.On) {
                    enumC78664a = EnumC78664a.Off;
                    break;
                }
            }
        }
        enumC78664a = EnumC78664a.On;
        CheckboxState checkboxStateM27371b = CheckboxState.m27371b(value, null, enumC78664a, null, false, 0, 29, null);
        if (checkboxStateM27371b != null) {
            initialAuthCheckBoxProviderImpl.mo27364c(checkboxStateM27371b);
        }
    }

    /* renamed from: C4 */
    public final void m258917C4(Context context) {
        InterfaceC6184c buttonProvider;
        List<IdentityAccountTakeOverWidgetAction> listMo27351h;
        if (m258896H4()) {
            m258961y4(true);
            C81783s c81783s = this.initialAuthSource;
            List<? extends Object> listM27396a = (c81783s == null || (buttonProvider = c81783s.getButtonProvider()) == null || (listMo27351h = buttonProvider.mo27351h()) == null) ? null : C6205m0.m27396a(listMo27351h);
            if (listM27396a == null) {
                listM27396a = C41063f.m123527n();
            }
            m258945i4(listM27396a, context, "ContinueButtonAto");
        }
    }

    /* renamed from: D4 */
    public final void m258918D4(Context context, String identifier, EnumC6195h0 odpsType) {
        String str;
        InterfaceC6191f0 odpsProvider;
        List<IdentityAuthenticateAction.AccountTakeOverWidget> listMo27367a;
        InterfaceC6213q0 googleSigninProvider;
        List<IdentityAccountTakeOverWidgetAction> listMo27420b;
        if (Intrinsics.m123810e(identifier, "InitialAuthODPSIdentifier")) {
            List<? extends Object> listM27396a = null;
            if (odpsType == EnumC6195h0.f32374d) {
                C81783s c81783s = this.initialAuthSource;
                if (c81783s != null && (googleSigninProvider = c81783s.getGoogleSigninProvider()) != null && (listMo27420b = googleSigninProvider.mo27420b()) != null) {
                    listM27396a = C6205m0.m27396a(listMo27420b);
                }
                if (listM27396a == null) {
                    listM27396a = C41063f.m123527n();
                }
                str = "ODPSAtoSocial";
            } else {
                C81783s c81783s2 = this.initialAuthSource;
                if (c81783s2 != null && (odpsProvider = c81783s2.getOdpsProvider()) != null && (listMo27367a = odpsProvider.mo27367a()) != null) {
                    List<IdentityAuthenticateAction.AccountTakeOverWidget> list = listMo27367a;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((IdentityAuthenticateAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
                    }
                    listM27396a = C6205m0.m27396a(arrayList);
                }
                str = "ODPSAtoCredentials";
            }
            if (listM27396a != null) {
                m258945i4(listM27396a, context, str);
            }
        }
    }

    /* renamed from: E3 */
    public final void m258919E3(EnumC78664a toggleableState) {
        List<InterfaceC6226x> listM259037d;
        EnumC78664a enumC78664a;
        InterfaceC5625s0<CheckboxState> interfaceC5625s0Mo27365e;
        CheckboxState value;
        InterfaceC6189e0 initialAuthCheckBoxProviderImpl;
        C81782r c81782r = this.initialAuthLegalPopupSource;
        if (c81782r == null || (listM259037d = c81782r.m259037d()) == null) {
            return;
        }
        for (InterfaceC6226x interfaceC6226x : listM259037d) {
            InterfaceC6189e0 initialAuthCheckBoxProviderImpl2 = interfaceC6226x.getInitialAuthCheckBoxProviderImpl();
            if (initialAuthCheckBoxProviderImpl2 == null || (interfaceC5625s0Mo27365e = initialAuthCheckBoxProviderImpl2.mo27365e()) == null || (value = interfaceC5625s0Mo27365e.getValue()) == null) {
                enumC78664a = toggleableState;
            } else {
                enumC78664a = toggleableState;
                CheckboxState checkboxStateM27371b = CheckboxState.m27371b(value, null, enumC78664a, null, false, 0, 29, null);
                if (checkboxStateM27371b != null && (initialAuthCheckBoxProviderImpl = interfaceC6226x.getInitialAuthCheckBoxProviderImpl()) != null) {
                    initialAuthCheckBoxProviderImpl.mo27364c(checkboxStateM27371b);
                }
            }
            toggleableState = enumC78664a;
        }
    }

    /* renamed from: E4 */
    public final void m258920E4(Context context, String identifier) {
        InterfaceC6213q0 facebookSigninProvider;
        InterfaceC6213q0 googleSigninProvider;
        List<IdentityAccountTakeOverWidgetAction> listM123527n = null;
        if (Intrinsics.m123810e(identifier, "InitialAuthSocialButtonGoogle")) {
            C81783s c81783s = this.initialAuthSource;
            if (c81783s != null && (googleSigninProvider = c81783s.getGoogleSigninProvider()) != null) {
                listM123527n = googleSigninProvider.mo27420b();
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            m258945i4(C6205m0.m27396a(listM123527n), context, "GoogleButtonAto");
            return;
        }
        if (Intrinsics.m123810e(identifier, "InitialAuthSocialButtonFacebook")) {
            C81783s c81783s2 = this.initialAuthSource;
            if (c81783s2 != null && (facebookSigninProvider = c81783s2.getFacebookSigninProvider()) != null) {
                listM123527n = facebookSigninProvider.mo27420b();
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            m258945i4(C6205m0.m27396a(listM123527n), context, "FacebookButtonAto");
        }
    }

    /* renamed from: F3 */
    public final void m258921F3(boolean isAccept) {
        DialogState dialogStateM258886b;
        C81783s c81783s;
        InterfaceC6206n legalPopupSheetProvider;
        InterfaceC6206n legalPopupSheetProvider2;
        InterfaceC5625s0<DialogState> state;
        C81783s c81783s2 = this.initialAuthSource;
        DialogState value = (c81783s2 == null || (legalPopupSheetProvider2 = c81783s2.getLegalPopupSheetProvider()) == null || (state = legalPopupSheetProvider2.getState()) == null) ? null : state.getValue();
        if (value == null || (dialogStateM258886b = DialogState.m258886b(value, false, null, isAccept, 2, null)) == null || (c81783s = this.initialAuthSource) == null || (legalPopupSheetProvider = c81783s.getLegalPopupSheetProvider()) == null) {
            return;
        }
        legalPopupSheetProvider.mo27397a(dialogStateM258886b);
    }

    /* renamed from: F4 */
    public final void m258922F4(AbstractC6229y0.ODPSSelected ulIntents, Context context, EnumC6195h0 odpsType) {
        if (Intrinsics.m123810e(ulIntents.getIdentifier(), "InitialAuthODPSIdentifier")) {
            m258918D4(context, ulIntents.getIdentifier(), odpsType);
        }
    }

    /* renamed from: G4 */
    public final boolean m258923G4() {
        InterfaceC6226x rootCheckBoxProvider;
        InterfaceC6189e0 initialAuthCheckBoxProviderImpl;
        C81782r c81782r = this.initialAuthLegalPopupSource;
        if ((c81782r != null ? c81782r.getRootCheckBoxProvider() : null) == null) {
            return true;
        }
        C81782r c81782r2 = this.initialAuthLegalPopupSource;
        return (c81782r2 == null || (rootCheckBoxProvider = c81782r2.getRootCheckBoxProvider()) == null || (initialAuthCheckBoxProviderImpl = rootCheckBoxProvider.getInitialAuthCheckBoxProviderImpl()) == null || !initialAuthCheckBoxProviderImpl.validate()) ? false : true;
    }

    @NotNull
    /* renamed from: H3, reason: from getter */
    public final InterfaceC6202l getDialogErrorProvider() {
        return this.dialogErrorProvider;
    }

    /* renamed from: I3, reason: from getter */
    public final InterfaceC6214r getGenericErrorProvider() {
        return this.genericErrorProvider;
    }

    /* renamed from: J3, reason: from getter */
    public final C81782r getInitialAuthLegalPopupSource() {
        return this.initialAuthLegalPopupSource;
    }

    @Override // b82.InterfaceC6183b0
    /* renamed from: K2 */
    public void mo27343K2(@NotNull AbstractC6229y0 ulIntents) {
        C81783s c81783s;
        InterfaceC6207n0 regulationFooterSheetProvider;
        InterfaceC6206n legalPopupSheetProvider;
        InterfaceC29132d interfaceC29132d;
        Intrinsics.checkNotNullParameter(ulIntents, "ulIntents");
        if (ulIntents instanceof AbstractC6229y0.InputStateIntent) {
            m258948l4(((AbstractC6229y0.InputStateIntent) ulIntents).getNewState());
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.CheckboxStateIntent) {
            m258946j4((AbstractC6229y0.CheckboxStateIntent) ulIntents);
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.ToolbarIntent) {
            InterfaceC29132d interfaceC29132d2 = this.smsOTPNavigationActionHandler;
            if (interfaceC29132d2 != null) {
                interfaceC29132d2.onBackButtonClicked();
                return;
            }
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.OnRetryIntent) {
            InterfaceC6214r interfaceC6214r = this.genericErrorProvider;
            if (interfaceC6214r != null) {
                interfaceC6214r.mo27428b(true);
                return;
            }
            return;
        }
        if (!(ulIntents instanceof AbstractC6229y0.OnDismissIntent)) {
            m258934S3(ulIntents);
            return;
        }
        AbstractC6229y0.OnDismissIntent onDismissIntent = (AbstractC6229y0.OnDismissIntent) ulIntents;
        String identifier = onDismissIntent.getIdentifier();
        if (identifier != null) {
            int iHashCode = identifier.hashCode();
            if (iHashCode == -1118118237) {
                if (!identifier.equals("RegulationFooterSheetIdentifier") || (c81783s = this.initialAuthSource) == null || (regulationFooterSheetProvider = c81783s.getRegulationFooterSheetProvider()) == null) {
                    return;
                }
                regulationFooterSheetProvider.mo27397a(new DialogState(false, onDismissIntent.getIdentifier(), false, 4, null));
                return;
            }
            if (iHashCode != -697054988) {
                if (iHashCode == -158407611 && identifier.equals("InitialAuthErrorIdentifier") && (interfaceC29132d = this.smsOTPNavigationActionHandler) != null) {
                    interfaceC29132d.onBackButtonClicked();
                    return;
                }
                return;
            }
            if (identifier.equals("LegalConsentPopupIdentifier")) {
                m258956t4();
                C81783s c81783s2 = this.initialAuthSource;
                if (c81783s2 == null || (legalPopupSheetProvider = c81783s2.getLegalPopupSheetProvider()) == null) {
                    return;
                }
                legalPopupSheetProvider.mo27397a(new DialogState(false, onDismissIntent.getIdentifier(), false, 4, null));
            }
        }
    }

    /* renamed from: K3, reason: from getter */
    public final C81783s getInitialAuthSource() {
        return this.initialAuthSource;
    }

    /* renamed from: L3 */
    public final EnumC29133e m258928L3(EnumC49068lm authenticationFlowVariant) {
        int i14 = authenticationFlowVariant == null ? -1 : e.f338129a[authenticationFlowVariant.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC29133e.f108140l : EnumC29133e.f108136h : EnumC29133e.f108135g;
    }

    /* renamed from: M3 */
    public final void m258929M3(Context context, List<IdentityAccountTakeOverInput> atos) {
        this.atosListFlow.setValue(new Pair<>(atos, "FacebookAtoList"));
        this.socialViewModel.m224413t3(context);
    }

    /* renamed from: N3 */
    public final void m258930N3(Context context, List<IdentityAccountTakeOverInput> atos) {
        this.atosListFlow.setValue(new Pair<>(atos, "GoogleAtoList"));
        this.socialViewModel.m224414u3(context);
    }

    /* renamed from: O3 */
    public final void m258931O3() {
        this.socialViewModel.m224415v3();
    }

    /* renamed from: P3 */
    public final void m258932P3(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C9302q0.m36551d(this, new Function1() { // from class: x72.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C81767f0.m258897Q3(context, (C81767f0) obj);
            }
        });
    }

    /* renamed from: R3 */
    public final void m258933R3(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: S3 */
    public final void m258934S3(AbstractC6229y0 ulIntents) {
        InterfaceC74589u interfaceC74589u = this.telemetry;
        if (interfaceC74589u != null) {
            InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("Unhandled Intent", EnumC86408b.f356602g), C41077t.m123595o(TuplesKt.m122991a(this.screenName, ulIntents.toString())), null, null, 12, null);
        }
    }

    /* renamed from: T3 */
    public final void m258935T3(AbstractC71891h.SignInWithCredentialAuthState authState, SocialError error) {
        InterfaceC6199j0 partialErrorProvider;
        InterfaceC6191f0 odpsProvider;
        if (authState.getError() == null) {
            C81783s c81783s = this.initialAuthSource;
            if (c81783s == null || (odpsProvider = c81783s.getOdpsProvider()) == null) {
                return;
            }
            odpsProvider.mo27369b(new ActionState(EnumC6182b.f32353d, EnumC6195h0.f32375e));
            return;
        }
        InterfaceC74589u interfaceC74589u = this.telemetry;
        if (interfaceC74589u != null) {
            InterfaceC74589u.a.m234665b(interfaceC74589u, new SystemEvent("ODPSCredentialError", EnumC86408b.f356602g), C41077t.m123595o(TuplesKt.m122991a("ODPSSocialErrorType", error != null ? error.getType() : null), TuplesKt.m122991a("ODPSSocialErrorValue", error != null ? error.getError() : null)), null, null, 12, null);
        }
        C81783s c81783s2 = this.initialAuthSource;
        if (c81783s2 != null && (partialErrorProvider = c81783s2.getPartialErrorProvider()) != null) {
            partialErrorProvider.mo27384b(new PartialError(null, true, 1, null));
        }
        this.socialViewModel.getOdpsAuthProvider().m224389c();
    }

    /* renamed from: U3 */
    public final void m258936U3(AbstractC71891h.SignInWithSocialAuthState authState, SocialError error) {
        InterfaceC6199j0 partialErrorProvider;
        InterfaceC6191f0 odpsProvider;
        m258956t4();
        if (authState.getError() == null) {
            C81783s c81783s = this.initialAuthSource;
            if (c81783s == null || (odpsProvider = c81783s.getOdpsProvider()) == null) {
                return;
            }
            odpsProvider.mo27369b(new ActionState(EnumC6182b.f32353d, EnumC6195h0.f32374d));
            return;
        }
        InterfaceC74589u interfaceC74589u = this.telemetry;
        if (interfaceC74589u != null) {
            InterfaceC74589u.a.m234665b(interfaceC74589u, new SystemEvent("ODPSSocialError", EnumC86408b.f356602g), C41077t.m123595o(TuplesKt.m122991a("ODPSSocialErrorType", error != null ? error.getType() : null), TuplesKt.m122991a("ODPSSocialErrorValue", error != null ? error.getError() : null)), null, null, 12, null);
        }
        C81783s c81783s2 = this.initialAuthSource;
        if (c81783s2 != null && (partialErrorProvider = c81783s2.getPartialErrorProvider()) != null) {
            partialErrorProvider.mo27384b(new PartialError(null, true, 1, null));
        }
        this.socialViewModel.getOdpsAuthProvider().m224389c();
    }

    /* renamed from: V3 */
    public final void m258937V3(@NotNull WebViewResult webViewResult) {
        Intrinsics.checkNotNullParameter(webViewResult, "webViewResult");
        this.socialViewModel.m224418y3(webViewResult);
    }

    /* renamed from: W3 */
    public final void m258938W3(List<IdentityAccountTakeOverInput> atos, final String emailInput) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        InitialAuthFormRequestInput initialAuthFormRequestInput = new InitialAuthFormRequestInput(companion.m146518b(atos), companion.m146518b(emailInput), null, 4, null);
        C0083j c0083j = this.mutationViewModel;
        if (c0083j != null) {
            C0083j.m233s3(c0083j, new InitialAuthFormSubmitMutation(this.contextInput, companion.m146518b(this.identityClientContextInput), initialAuthFormRequestInput), null, new Function1() { // from class: x72.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C81767f0.m258898X3(this.f338074d, emailInput, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: Y3 */
    public final void m258939Y3(final SocialAuthStateInputs socialAuthStateInputs) {
        InterfaceC74589u interfaceC74589u = this.telemetry;
        if (interfaceC74589u != null) {
            SystemEvent systemEvent = new SystemEvent("NAVER-NaverSendCreateSocialSessionMutation", EnumC86408b.f356600e);
            String authorizationCode = socialAuthStateInputs.getAuthorizationCode();
            if (authorizationCode == null) {
                authorizationCode = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("authorizationCode", authorizationCode);
            String clientId = socialAuthStateInputs.getClientId();
            if (clientId == null) {
                clientId = "";
            }
            Pair pairM122991a2 = TuplesKt.m122991a(Presence.GET_CLIENTID, clientId);
            String redirectUri = socialAuthStateInputs.getRedirectUri();
            if (redirectUri == null) {
                redirectUri = "";
            }
            Pair pairM122991a3 = TuplesKt.m122991a("redirectUri", redirectUri);
            String codeVerifier = socialAuthStateInputs.getCodeVerifier();
            InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("codeVerifier", codeVerifier != null ? codeVerifier : "")), null, null, 12, null);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        CreateSocialSessionMutation createSocialSessionMutation = new CreateSocialSessionMutation(this.contextInput, companion.m146518b(socialAuthStateInputs.getLoginType()), companion.m146518b(ol1.f197120j), companion.m146518b(new OpenIdConnectInput(companion.m146518b(socialAuthStateInputs.getAuthorizationCode()), companion.m146518b(socialAuthStateInputs.getClientId()), companion.m146518b(socialAuthStateInputs.getCodeVerifier()), companion.m146518b(socialAuthStateInputs.getRedirectUri()))));
        C0083j c0083j = this.mutationViewModel;
        if (c0083j != null) {
            C0083j.m233s3(c0083j, createSocialSessionMutation, null, new Function1() { // from class: x72.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C81767f0.m258899Z3(this.f338081d, socialAuthStateInputs, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: b4 */
    public final void m258940b4(@NotNull List<IdentityAccountTakeOverInput> atos, @NotNull final String email, @NotNull String password) {
        C0083j c0083j;
        Intrinsics.checkNotNullParameter(atos, "atos");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        OnDevicePasswordStorageRequestInput onDevicePasswordStorageRequestInput = new OnDevicePasswordStorageRequestInput(AbstractC46506w0.INSTANCE.m146518b(atos), email, password);
        IdentityClientContextInput identityClientContextInput = this.identityClientContextInput;
        if (identityClientContextInput == null || (c0083j = this.mutationViewModel) == null) {
            return;
        }
        C0083j.m232r3(c0083j, new OnDevicePasswordStorageAuthSubmitMutation(this.contextInput, identityClientContextInput, onDevicePasswordStorageRequestInput), null, null, new Function1() { // from class: x72.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C81767f0.m258901c4(this.f338086d, email, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: d4 */
    public final void m258941d4(List<IdentityAccountTakeOverInput> atos, SocialAuthStateInputs socialAuthStateInputs) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AuthenticateUsingSocialSDKRequestInput authenticateUsingSocialSDKRequestInput = new AuthenticateUsingSocialSDKRequestInput(companion.m146518b(atos), companion.m146519c(C9302q0.m36550c(socialAuthStateInputs.getFirstName())), companion.m146519c(C9302q0.m36550c(socialAuthStateInputs.getLastName())), companion.m146518b(socialAuthStateInputs.getNonce()), companion.m146518b(socialAuthStateInputs.getSocialType()), companion.m146518b(socialAuthStateInputs.getToken()), companion.m146518b(socialAuthStateInputs.getTokenType()));
        C0083j c0083j = this.mutationViewModel;
        if (c0083j != null) {
            C0083j.m233s3(c0083j, new CreateSocialSessionUsingSDKMutation(this.contextInput, authenticateUsingSocialSDKRequestInput), null, new Function1() { // from class: x72.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C81767f0.m258902e4(this.f338073d, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: f4 */
    public final void m258942f4(AbstractC6229y0.ATOIntent ulIntents, Context context) {
        AbstractC71858c result = ulIntents.getResult();
        String identifier = ulIntents.getIdentifier();
        if (identifier == null) {
            identifier = "";
        }
        m258944h4(result, identifier, context);
    }

    /* renamed from: g4 */
    public final void m258943g4(AbstractC6229y0.ActionIntent ulIntents, Context context) {
        String identifier = ulIntents.getIdentifier();
        if (identifier != null) {
            switch (identifier.hashCode()) {
                case -2147125247:
                    if (identifier.equals("LEGAL_POPUP_ACCEPT") && m258923G4()) {
                        m258921F3(true);
                        return;
                    }
                    return;
                case -2091388557:
                    if (identifier.equals("LEGAL_POPUP_CANCEL")) {
                        m258895G3(this, false, 1, null);
                        m258956t4();
                        return;
                    }
                    return;
                case -1861699396:
                    if (identifier.equals("InitialAuthContinueIdentifier")) {
                        m258917C4(context);
                        return;
                    }
                    return;
                case -133871119:
                    if (!identifier.equals("InitialAuthSocialButtonFacebook")) {
                        return;
                    }
                    break;
                case 895409188:
                    if (!identifier.equals("InitialAuthSocialButtonGoogle")) {
                        return;
                    }
                    break;
                case 1004769733:
                    if (identifier.equals("InitialAuthSocialButtonNaver")) {
                        m258960x4(false);
                        m258931O3();
                        return;
                    }
                    return;
                default:
                    return;
            }
            m258960x4(false);
            m258920E4(context, ulIntents.getIdentifier());
        }
    }

    /* renamed from: h4 */
    public final void m258944h4(AbstractC71858c result, String identifier, Context context) {
        if (result instanceof AbstractC71858c.ATOSuccessResult) {
            m258955s4(identifier, (AbstractC71858c.ATOSuccessResult) result, context);
        } else {
            if (!(result instanceof AbstractC71858c.ATOErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            m258947k4((AbstractC71858c.ATOErrorResult) result);
            m258960x4(true);
        }
    }

    /* renamed from: i4 */
    public final void m258945i4(List<? extends Object> atos, Context context, String identifier) {
        this.atoViewModel.m224263p3(identifier, atos, context, this);
    }

    /* renamed from: j4 */
    public final void m258946j4(AbstractC6229y0.CheckboxStateIntent ulIntents) {
        List<InterfaceC6226x> listM259037d;
        InterfaceC6226x interfaceC6226x;
        InterfaceC6189e0 initialAuthCheckBoxProviderImpl;
        InterfaceC6226x rootCheckBoxProvider;
        InterfaceC6189e0 initialAuthCheckBoxProviderImpl2;
        String identifier = ulIntents.getNewState().getIdentifier();
        if (Intrinsics.m123810e(identifier, "InitialAuthRootCheckBox")) {
            C81782r c81782r = this.initialAuthLegalPopupSource;
            if (c81782r != null && (rootCheckBoxProvider = c81782r.getRootCheckBoxProvider()) != null && (initialAuthCheckBoxProviderImpl2 = rootCheckBoxProvider.getInitialAuthCheckBoxProviderImpl()) != null) {
                initialAuthCheckBoxProviderImpl2.mo27364c(ulIntents.getNewState());
            }
            m258919E3(ulIntents.getNewState().getToggleableState());
            return;
        }
        if (Intrinsics.m123810e(identifier, "InitialAuthSubCheckBox")) {
            C81782r c81782r2 = this.initialAuthLegalPopupSource;
            if (c81782r2 != null && (listM259037d = c81782r2.m259037d()) != null && (interfaceC6226x = (InterfaceC6226x) CollectionsKt.m123365x0(listM259037d, ulIntents.getNewState().getIndex())) != null && (initialAuthCheckBoxProviderImpl = interfaceC6226x.getInitialAuthCheckBoxProviderImpl()) != null) {
                initialAuthCheckBoxProviderImpl.mo27364c(ulIntents.getNewState());
            }
            m258916B4();
        }
    }

    /* renamed from: k4 */
    public final void m258947k4(AbstractC71858c.ATOErrorResult result) {
        m258961y4(false);
        InterfaceC74589u interfaceC74589u = this.telemetry;
        if (interfaceC74589u != null) {
            InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("ATOError", EnumC86408b.f356602g), C41077t.m123595o(TuplesKt.m122991a(C71856a.f288047a.m224252a(this.screenName), result.m224255a().toString())), null, null, 12, null);
        }
    }

    /* renamed from: l4 */
    public final void m258948l4(InputState newState) {
        InterfaceC6230z emailInputProvider;
        C81783s c81783s = this.initialAuthSource;
        if (c81783s == null || (emailInputProvider = c81783s.getEmailInputProvider()) == null) {
            return;
        }
        emailInputProvider.mo27336d(newState);
    }

    /* renamed from: m4 */
    public final void m258949m4(AbstractC76863d.Success<OnDevicePasswordStorageAuthSubmitMutation.Data> result, String email) {
        InterfaceC6184c buttonProvider;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEventM259013f;
        InterfaceC6199j0 partialErrorProvider;
        InterfaceC6191f0 odpsProvider;
        InterfaceC6230z emailInputProvider;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEventM259007A;
        OnDevicePasswordStorageResponse onDevicePasswordStorageResponse;
        OnDevicePasswordStorageResponse onDevicePasswordStorageResponse2;
        OnDevicePasswordStorageResponse onDevicePasswordStorageResponse3;
        OnDevicePasswordStorageAuthSubmitMutation.OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit = result.mo240752a().getOnDevicePasswordStorageAuthSubmit();
        OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse = (onDevicePasswordStorageAuthSubmit == null || (onDevicePasswordStorageResponse3 = onDevicePasswordStorageAuthSubmit.getOnDevicePasswordStorageResponse()) == null) ? null : onDevicePasswordStorageResponse3.getOnDevicePasswordStorageSuccessResponse();
        OnDevicePasswordStorageAuthSubmitMutation.OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit2 = result.mo240752a().getOnDevicePasswordStorageAuthSubmit();
        OnDevicePasswordStorageFallbackResponse onDevicePasswordStorageFallbackResponse = (onDevicePasswordStorageAuthSubmit2 == null || (onDevicePasswordStorageResponse2 = onDevicePasswordStorageAuthSubmit2.getOnDevicePasswordStorageResponse()) == null) ? null : onDevicePasswordStorageResponse2.getOnDevicePasswordStorageFallbackResponse();
        OnDevicePasswordStorageAuthSubmitMutation.OnDevicePasswordStorageAuthSubmit onDevicePasswordStorageAuthSubmit3 = result.mo240752a().getOnDevicePasswordStorageAuthSubmit();
        OnDevicePasswordStorageFailureResponse onDevicePasswordStorageFailureResponse = (onDevicePasswordStorageAuthSubmit3 == null || (onDevicePasswordStorageResponse = onDevicePasswordStorageAuthSubmit3.getOnDevicePasswordStorageResponse()) == null) ? null : onDevicePasswordStorageResponse.getOnDevicePasswordStorageFailureResponse();
        if (onDevicePasswordStorageSuccessResponse != null) {
            InterfaceC29132d interfaceC29132d = this.smsOTPNavigationActionHandler;
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86711b(interfaceC29132d, null, null, null, C81781q.m259028u(onDevicePasswordStorageSuccessResponse), C81781q.m259021n(onDevicePasswordStorageSuccessResponse), null, C81781q.m259024q(onDevicePasswordStorageSuccessResponse), null, 160, null);
            }
            InterfaceC74590v interfaceC74590v = this.tracking;
            if (interfaceC74590v != null && (identityAnalyticsOutcomeEventM259007A = C81781q.m259007A(onDevicePasswordStorageSuccessResponse)) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEventM259007A, interfaceC74590v);
            }
            InterfaceC74589u interfaceC74589u = this.telemetry;
            if (interfaceC74589u != null) {
                C9286i1.m36446f(interfaceC74589u, "LoginTelemetry.InitialAuthOdpsPasswordMutation");
            }
        } else if (onDevicePasswordStorageFallbackResponse != null) {
            C81783s c81783s = this.initialAuthSource;
            if (c81783s != null && (emailInputProvider = c81783s.getEmailInputProvider()) != null) {
                emailInputProvider.mo27336d(new InputState(null, null, email, null, 11, null));
            }
            C81783s c81783s2 = this.initialAuthSource;
            if (c81783s2 != null && (odpsProvider = c81783s2.getOdpsProvider()) != null) {
                odpsProvider.mo27369b(new ActionState(EnumC6182b.f32354e, EnumC6195h0.f32375e));
            }
            m258960x4(true);
            m258956t4();
        } else if (onDevicePasswordStorageFailureResponse != null) {
            C81783s c81783s3 = this.initialAuthSource;
            if (c81783s3 != null && (partialErrorProvider = c81783s3.getPartialErrorProvider()) != null) {
                partialErrorProvider.mo27384b(new PartialError(C81781q.m259010c(onDevicePasswordStorageFailureResponse), false, 2, null));
            }
            InterfaceC74590v interfaceC74590v2 = this.tracking;
            if (interfaceC74590v2 != null && (identityAnalyticsOutcomeEventM259013f = C81781q.m259013f(onDevicePasswordStorageFailureResponse)) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEventM259013f, interfaceC74590v2);
            }
            C81783s c81783s4 = this.initialAuthSource;
            if (c81783s4 != null && (buttonProvider = c81783s4.getButtonProvider()) != null) {
                List<OnDevicePasswordStorageFailureResponse.AccountTakeOverWidget> listM68292a = onDevicePasswordStorageFailureResponse.m68292a();
                buttonProvider.mo27349f(listM68292a != null ? C9260a.m36437b(listM68292a) : null);
            }
            m258960x4(true);
            m258956t4();
            InterfaceC74589u interfaceC74589u2 = this.telemetry;
            if (interfaceC74589u2 != null) {
                C9286i1.m36445e(interfaceC74589u2, "LoginTelemetry.InitialAuthOdpsPasswordMutation", null, 2, null);
            }
        }
        this.socialViewModel.getOdpsAuthProvider().m224389c();
    }

    /* renamed from: n4 */
    public final void m258950n4(AbstractC76863d.Success<CreateSocialSessionUsingSDKMutation.Data> result) {
        InterfaceC6184c buttonProvider;
        List<AuthenticateUsingSocialSDKFailureResponse.AccountTakeOverWidget> listM68261a;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEventM259031x;
        InterfaceC6199j0 partialErrorProvider;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEventM259032y;
        InterfaceC6199j0 partialErrorProvider2;
        CreateSocialSessionUsingSDKMutation.CreateSocialSessionUsingSDK createSocialSessionUsingSDK = result.mo240752a().getCreateSocialSessionUsingSDK();
        AuthenticateUsingSocialSDKSuccessResponse authenticateUsingSocialSDKSuccessResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKSuccessResponse();
        AuthenticateUsingSocialSDKFailureResponse authenticateUsingSocialSDKFailureResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKFailureResponse();
        C81783s c81783s = this.initialAuthSource;
        if (c81783s != null && (partialErrorProvider2 = c81783s.getPartialErrorProvider()) != null) {
            partialErrorProvider2.mo27384b(new PartialError(null, false, 2, null));
        }
        if (authenticateUsingSocialSDKSuccessResponse != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            if (interfaceC74590v != null && (identityAnalyticsOutcomeEventM259032y = C81781q.m259032y(createSocialSessionUsingSDK)) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEventM259032y, interfaceC74590v);
            }
            InterfaceC29132d interfaceC29132d = this.smsOTPNavigationActionHandler;
            if (interfaceC29132d != null) {
                InterfaceC29132d.a.m86711b(interfaceC29132d, null, null, null, C81781q.m259027t(createSocialSessionUsingSDK), C81781q.m259019l(createSocialSessionUsingSDK), null, C81781q.m259023p(createSocialSessionUsingSDK), null, 160, null);
            }
            InterfaceC74589u interfaceC74589u = this.telemetry;
            if (interfaceC74589u != null) {
                C9286i1.m36446f(interfaceC74589u, "LoginTelemetry.InitialAuthSocialMutation");
            }
            m258960x4(true);
        } else {
            C81783s c81783s2 = this.initialAuthSource;
            if (c81783s2 != null && (partialErrorProvider = c81783s2.getPartialErrorProvider()) != null) {
                partialErrorProvider.mo27384b(new PartialError(authenticateUsingSocialSDKFailureResponse != null ? C81781q.m259009b(authenticateUsingSocialSDKFailureResponse) : null, false, 2, null));
            }
            m258961y4(false);
            m258960x4(true);
            m258956t4();
            InterfaceC74590v interfaceC74590v2 = this.tracking;
            if (interfaceC74590v2 != null && (identityAnalyticsOutcomeEventM259031x = C81781q.m259031x(result.mo240752a().getCreateSocialSessionUsingSDK())) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEventM259031x, interfaceC74590v2);
            }
            C81783s c81783s3 = this.initialAuthSource;
            if (c81783s3 != null && (buttonProvider = c81783s3.getButtonProvider()) != null) {
                buttonProvider.mo27349f((authenticateUsingSocialSDKFailureResponse == null || (listM68261a = authenticateUsingSocialSDKFailureResponse.m68261a()) == null) ? null : C9260a.m36438c(listM68261a));
            }
            InterfaceC74589u interfaceC74589u2 = this.telemetry;
            if (interfaceC74589u2 != null) {
                C9286i1.m36445e(interfaceC74589u2, "LoginTelemetry.InitialAuthSocialMutation", null, 2, null);
            }
        }
        this.socialViewModel.getOdpsAuthProvider().m224389c();
    }

    /* renamed from: o4 */
    public final void m258951o4(SocialSessionFailureResponse failureResponse) {
        SocialSessionFailureResponse.Analytic analytic;
        ClickStreamAnalytics clickStreamAnalytics;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        List<SocialSessionFailureResponse.Analytic> listM68512a = failureResponse.m68512a();
        if (listM68512a == null || (analytic = (SocialSessionFailureResponse.Analytic) CollectionsKt.firstOrNull(listM68512a)) == null || (clickStreamAnalytics = analytic.getClickStreamAnalytics()) == null) {
            return;
        }
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2 = clickStreamAnalytics.getIdentityAnalyticsOutcomeEvent();
        InterfaceC74589u interfaceC74589u = this.telemetry;
        if (interfaceC74589u != null) {
            SystemEvent systemEvent = new SystemEvent("NAVER-NaverCreateSocialSessionMutationErrorResponse", EnumC86408b.f356602g);
            String eventName = identityAnalyticsOutcomeEvent2 != null ? identityAnalyticsOutcomeEvent2.getEventName() : null;
            if (eventName == null) {
                eventName = "";
            }
            InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41077t.m123594n(TuplesKt.m122991a("eventName", eventName), TuplesKt.m122991a("payload", String.valueOf(identityAnalyticsOutcomeEvent2 != null ? identityAnalyticsOutcomeEvent2.getPayload() : null))), null, null, 12, null);
        }
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v == null || (identityAnalyticsOutcomeEvent = clickStreamAnalytics.getIdentityAnalyticsOutcomeEvent()) == null) {
            return;
        }
        C9318y0.m36582b(identityAnalyticsOutcomeEvent, interfaceC74590v);
    }

    /* renamed from: p4 */
    public final void m258952p4(SocialSessionResponse socialSessionResponse) {
        Unit unit;
        C75074a naverAuthProvider = this.socialViewModel.getNaverAuthProvider();
        Unit unit2 = null;
        if (naverAuthProvider != null) {
            naverAuthProvider.m235332h(new AbstractC75075b.SignInError(null, 1, null));
        }
        if (socialSessionResponse != null) {
            SocialSessionFailureResponse socialSessionFailureResponse = socialSessionResponse.getSocialSessionFailureResponse();
            if (socialSessionFailureResponse != null) {
                m258951o4(socialSessionFailureResponse);
                unit = Unit.f159932a;
            } else {
                InterfaceC74589u interfaceC74589u = this.telemetry;
                if (interfaceC74589u != null) {
                    InterfaceC74589u.a.m234666c(interfaceC74589u, new SystemEvent("NAVER-NaverCreateSocialSessionNoFailureOrSuccessResponse", EnumC86408b.f356602g), C41077t.m123590j(), null, null, 12, null);
                    unit2 = Unit.f159932a;
                }
                unit = unit2;
            }
            if (unit != null) {
                return;
            }
        }
        InterfaceC74589u interfaceC74589u2 = this.telemetry;
        if (interfaceC74589u2 != null) {
            InterfaceC74589u.a.m234666c(interfaceC74589u2, new SystemEvent("NAVER-NaverCreateSocialSessionNullResponse", EnumC86408b.f356602g), C41077t.m123590j(), null, null, 12, null);
            Unit unit3 = Unit.f159932a;
        }
    }

    /* renamed from: q4 */
    public final void m258953q4(SocialSessionResponse socialSessionResponse, SocialAuthStateInputs socialAuthStateInputs) {
        SocialSessionSuccessResponse socialSessionSuccessResponse;
        if (socialSessionResponse == null || (socialSessionSuccessResponse = socialSessionResponse.getSocialSessionSuccessResponse()) == null) {
            m258952p4(socialSessionResponse);
        } else {
            m258954r4(socialAuthStateInputs, socialSessionSuccessResponse);
        }
    }

    @Override // b82.InterfaceC6183b0
    /* renamed from: r1 */
    public void mo27344r1(@NotNull Context context, @NotNull AbstractC6229y0 ulIntents) {
        InterfaceC6207n0 regulationFooterSheetProvider;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ulIntents, "ulIntents");
        if (ulIntents instanceof AbstractC6229y0.ActionIntent) {
            m258943g4((AbstractC6229y0.ActionIntent) ulIntents, context);
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.ATOIntent) {
            m258942f4((AbstractC6229y0.ATOIntent) ulIntents, context);
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.LegalPopupIntent) {
            String identifier = ((AbstractC6229y0.LegalPopupIntent) ulIntents).getIdentifier();
            if (identifier != null) {
                m258959w4(identifier);
                return;
            }
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.OnSpannableLinkClicked) {
            InterfaceC29132d interfaceC29132d = this.smsOTPNavigationActionHandler;
            if (interfaceC29132d != null) {
                interfaceC29132d.goToWebView(((AbstractC6229y0.OnSpannableLinkClicked) ulIntents).getUrl());
                return;
            }
            return;
        }
        if (ulIntents instanceof AbstractC6229y0.EGDSLinkClicked) {
            InterfaceC29132d interfaceC29132d2 = this.smsOTPNavigationActionHandler;
            if (interfaceC29132d2 != null) {
                interfaceC29132d2.goToWebView(((AbstractC6229y0.EGDSLinkClicked) ulIntents).getUrl());
                return;
            }
            return;
        }
        if (!(ulIntents instanceof AbstractC6229y0.EGDSSheetClicked)) {
            if (!(ulIntents instanceof AbstractC6229y0.ODPSSelected)) {
                m258934S3(ulIntents);
                return;
            }
            m258960x4(false);
            AbstractC6229y0.ODPSSelected oDPSSelected = (AbstractC6229y0.ODPSSelected) ulIntents;
            m258922F4(oDPSSelected, context, oDPSSelected.getType());
            return;
        }
        C81783s c81783s = this.initialAuthSource;
        if (c81783s == null || (regulationFooterSheetProvider = c81783s.getRegulationFooterSheetProvider()) == null) {
            return;
        }
        String heading = ((AbstractC6229y0.EGDSSheetClicked) ulIntents).getSheetItem().getHeading();
        if (heading == null) {
            heading = "";
        }
        regulationFooterSheetProvider.mo27397a(new DialogState(true, heading, false, 4, null));
    }

    /* renamed from: r4 */
    public final void m258954r4(SocialAuthStateInputs socialAuthStateInputs, SocialSessionSuccessResponse successResponse) {
        SocialSessionSuccessResponse.Analytic analytic;
        ClickStreamAnalytics clickStreamAnalytics;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        InterfaceC74589u interfaceC74589u;
        if (!Intrinsics.m123810e(socialAuthStateInputs.getNonce(), successResponse.getNonce()) && (interfaceC74589u = this.telemetry) != null) {
            SystemEvent systemEvent = new SystemEvent("NAVER-NaverNonceMismatchError", EnumC86408b.f356600e);
            String nonce = socialAuthStateInputs.getNonce();
            if (nonce == null) {
                nonce = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("nonceOnClient", nonce);
            String nonce2 = successResponse.getNonce();
            if (nonce2 == null) {
                nonce2 = "";
            }
            InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("nonceFromResponse", nonce2)), null, null, 12, null);
        }
        List<SocialSessionSuccessResponse.Analytic> listM68744a = successResponse.m68744a();
        if (listM68744a != null && (analytic = (SocialSessionSuccessResponse.Analytic) CollectionsKt.firstOrNull(listM68744a)) != null && (clickStreamAnalytics = analytic.getClickStreamAnalytics()) != null) {
            IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2 = clickStreamAnalytics.getIdentityAnalyticsOutcomeEvent();
            InterfaceC74589u interfaceC74589u2 = this.telemetry;
            if (interfaceC74589u2 != null) {
                SystemEvent systemEvent2 = new SystemEvent("NAVER-NaverCreateSocialSessionMutationSuccess", EnumC86408b.f356600e);
                String eventName = identityAnalyticsOutcomeEvent2 != null ? identityAnalyticsOutcomeEvent2.getEventName() : null;
                InterfaceC74589u.a.m234666c(interfaceC74589u2, systemEvent2, C41077t.m123594n(TuplesKt.m122991a("eventName", eventName != null ? eventName : ""), TuplesKt.m122991a("payload", String.valueOf(identityAnalyticsOutcomeEvent2 != null ? identityAnalyticsOutcomeEvent2.getPayload() : null))), null, null, 12, null);
            }
            InterfaceC74590v interfaceC74590v = this.tracking;
            if (interfaceC74590v != null && (identityAnalyticsOutcomeEvent = clickStreamAnalytics.getIdentityAnalyticsOutcomeEvent()) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEvent, interfaceC74590v);
            }
        }
        InterfaceC29132d interfaceC29132d = this.smsOTPNavigationActionHandler;
        if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86711b(interfaceC29132d, null, OneKeyLoyaltyFragment.SIGN_IN, null, C81781q.m259029v(successResponse), C81781q.m259020m(successResponse), null, new MigrationIdentifiers(EnumC47821fm.f191168k, null, null, null), null, 160, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: s4 */
    public final void m258955s4(String identifier, AbstractC71858c.ATOSuccessResult result, Context context) {
        InterfaceC6230z emailInputProvider;
        InterfaceC5625s0<InputState> interfaceC5625s0Mo27333a;
        InputState value;
        switch (identifier.hashCode()) {
            case -1676693135:
                if (identifier.equals("ODPSAtoSocial")) {
                    AbstractC71891h value2 = this.socialViewModel.getOdpsAuthProvider().m224387a().getValue();
                    AbstractC71891h.SignInWithSocialAuthState signInWithSocialAuthState = value2 instanceof AbstractC71891h.SignInWithSocialAuthState ? (AbstractC71891h.SignInWithSocialAuthState) value2 : null;
                    List<IdentityAccountTakeOverInput> listM224256a = result.m224256a();
                    idToken = signInWithSocialAuthState != null ? signInWithSocialAuthState.getIdToken() : null;
                    m258941d4(listM224256a, new SocialAuthStateInputs(C71896m.m224407a(), null, null, null, null, null, null, null, null, null, idToken == null ? "" : idToken, null, 3070, null));
                    break;
                }
                break;
            case -416303869:
                if (identifier.equals("ContinueButtonAto")) {
                    List<IdentityAccountTakeOverInput> listM224256a2 = result.m224256a();
                    C81783s c81783s = this.initialAuthSource;
                    if (c81783s != null && (emailInputProvider = c81783s.getEmailInputProvider()) != null && (interfaceC5625s0Mo27333a = emailInputProvider.mo27333a()) != null && (value = interfaceC5625s0Mo27333a.getValue()) != null) {
                        idToken = value.getTextValue();
                    }
                    m258938W3(listM224256a2, idToken);
                    break;
                }
                break;
            case -315282568:
                if (identifier.equals("ODPSAtoCredentials")) {
                    AbstractC71891h value3 = this.socialViewModel.getOdpsAuthProvider().m224387a().getValue();
                    AbstractC71891h.SignInWithCredentialAuthState signInWithCredentialAuthState = value3 instanceof AbstractC71891h.SignInWithCredentialAuthState ? (AbstractC71891h.SignInWithCredentialAuthState) value3 : null;
                    List<IdentityAccountTakeOverInput> listM224256a3 = result.m224256a();
                    String email = signInWithCredentialAuthState != null ? signInWithCredentialAuthState.getEmail() : null;
                    if (email == null) {
                        email = "";
                    }
                    idToken = signInWithCredentialAuthState != null ? signInWithCredentialAuthState.getPassword() : null;
                    m258940b4(listM224256a3, email, idToken != null ? idToken : "");
                    break;
                }
                break;
            case 132489137:
                if (identifier.equals("GoogleButtonAto")) {
                    m258930N3(context, result.m224256a());
                    break;
                }
                break;
            case 692042180:
                if (identifier.equals("FacebookButtonAto")) {
                    m258929M3(context, result.m224256a());
                    break;
                }
                break;
        }
    }

    /* renamed from: t4 */
    public final void m258956t4() {
        C81783s c81783s;
        InterfaceC6213q0 naverSigninProvider;
        InterfaceC6213q0 naverSigninProvider2;
        InterfaceC5625s0<SocialButtonState> interfaceC5625s0Mo27424f;
        SocialButtonState value;
        C81783s c81783s2;
        InterfaceC6213q0 googleSigninProvider;
        InterfaceC6213q0 googleSigninProvider2;
        InterfaceC5625s0<SocialButtonState> interfaceC5625s0Mo27424f2;
        SocialButtonState value2;
        C81783s c81783s3;
        InterfaceC6213q0 facebookSigninProvider;
        InterfaceC6213q0 facebookSigninProvider2;
        InterfaceC5625s0<SocialButtonState> interfaceC5625s0Mo27424f3;
        SocialButtonState value3;
        C81783s c81783s4 = this.initialAuthSource;
        SocialButtonState socialButtonStateM27430b = null;
        SocialButtonState socialButtonStateM27430b2 = (c81783s4 == null || (facebookSigninProvider2 = c81783s4.getFacebookSigninProvider()) == null || (interfaceC5625s0Mo27424f3 = facebookSigninProvider2.mo27424f()) == null || (value3 = interfaceC5625s0Mo27424f3.getValue()) == null) ? null : SocialButtonState.m27430b(value3, null, false, 1, null);
        if (socialButtonStateM27430b2 != null && (c81783s3 = this.initialAuthSource) != null && (facebookSigninProvider = c81783s3.getFacebookSigninProvider()) != null) {
            facebookSigninProvider.mo27425g(socialButtonStateM27430b2);
        }
        C81783s c81783s5 = this.initialAuthSource;
        SocialButtonState socialButtonStateM27430b3 = (c81783s5 == null || (googleSigninProvider2 = c81783s5.getGoogleSigninProvider()) == null || (interfaceC5625s0Mo27424f2 = googleSigninProvider2.mo27424f()) == null || (value2 = interfaceC5625s0Mo27424f2.getValue()) == null) ? null : SocialButtonState.m27430b(value2, null, false, 1, null);
        if (socialButtonStateM27430b3 != null && (c81783s2 = this.initialAuthSource) != null && (googleSigninProvider = c81783s2.getGoogleSigninProvider()) != null) {
            googleSigninProvider.mo27425g(socialButtonStateM27430b3);
        }
        C81783s c81783s6 = this.initialAuthSource;
        if (c81783s6 != null && (naverSigninProvider2 = c81783s6.getNaverSigninProvider()) != null && (interfaceC5625s0Mo27424f = naverSigninProvider2.mo27424f()) != null && (value = interfaceC5625s0Mo27424f.getValue()) != null) {
            socialButtonStateM27430b = SocialButtonState.m27430b(value, null, false, 1, null);
        }
        if (socialButtonStateM27430b == null || (c81783s = this.initialAuthSource) == null || (naverSigninProvider = c81783s.getNaverSigninProvider()) == null) {
            return;
        }
        naverSigninProvider.mo27425g(socialButtonStateM27430b);
    }

    /* renamed from: u4 */
    public final void m258957u4(InitialAuthFormSuccessResponse.LegalConsentPopup data) {
        this.initialAuthLegalPopupSource = new C81782r(data);
    }

    /* renamed from: v4 */
    public final void m258958v4(InitialAuthFormQuery.Data data) {
        if (this.initialAuthSource == null) {
            C81783s c81783s = new C81783s();
            this.initialAuthSource = c81783s;
            c81783s.m259062w(data);
        }
    }

    /* renamed from: w4 */
    public final void m258959w4(String identifier) {
        InterfaceC6206n legalPopupSheetProvider;
        C81783s c81783s = this.initialAuthSource;
        if (c81783s == null || (legalPopupSheetProvider = c81783s.getLegalPopupSheetProvider()) == null) {
            return;
        }
        legalPopupSheetProvider.mo27397a(new DialogState(true, identifier, false));
    }

    /* renamed from: x4 */
    public final void m258960x4(boolean isEnabled) {
        m258915A4(isEnabled);
        m258962z4(isEnabled);
    }

    /* renamed from: y4 */
    public final void m258961y4(boolean isShowLoading) {
        InterfaceC6184c buttonProvider;
        C81783s c81783s;
        InterfaceC6184c buttonProvider2;
        InterfaceC5625s0<ButtonState> interfaceC5625s0Mo27350g;
        ButtonState value;
        ButtonState buttonStateM27355b;
        C81783s c81783s2 = this.initialAuthSource;
        if (c81783s2 == null || (buttonProvider = c81783s2.getButtonProvider()) == null || (c81783s = this.initialAuthSource) == null || (buttonProvider2 = c81783s.getButtonProvider()) == null || (interfaceC5625s0Mo27350g = buttonProvider2.mo27350g()) == null || (value = interfaceC5625s0Mo27350g.getValue()) == null || (buttonStateM27355b = ButtonState.m27355b(value, null, isShowLoading, false, 5, null)) == null) {
            return;
        }
        buttonProvider.mo27347d(buttonStateM27355b);
    }

    /* renamed from: z4 */
    public final void m258962z4(boolean isEnabled) {
        InterfaceC6184c buttonProvider;
        C81783s c81783s;
        InterfaceC6184c buttonProvider2;
        InterfaceC5625s0<ButtonState> interfaceC5625s0Mo27350g;
        ButtonState value;
        ButtonState buttonStateM27355b;
        C81783s c81783s2 = this.initialAuthSource;
        if (c81783s2 == null || (buttonProvider = c81783s2.getButtonProvider()) == null || (c81783s = this.initialAuthSource) == null || (buttonProvider2 = c81783s.getButtonProvider()) == null || (interfaceC5625s0Mo27350g = buttonProvider2.mo27350g()) == null || (value = interfaceC5625s0Mo27350g.getValue()) == null || (buttonStateM27355b = ButtonState.m27355b(value, null, false, isEnabled, 3, null)) == null) {
            return;
        }
        buttonProvider.mo27347d(buttonStateM27355b);
    }
}

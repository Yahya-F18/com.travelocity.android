package i82;

import a03.C0083j;
import android.content.Context;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import bw.IdentityResendOTPAuthenticateSubmitMutation;
import bw.IdentitySendOTPSubmitMutation;
import bw.IdentityVerifyOTPAuthenticationSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import e82.C24332a;
import g82.AbstractC29130b;
import g82.EnumC29133e;
import g82.InterfaceC29132d;
import h82.MigrationIdentifiers;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.IdentityAccountTakeOverInput;
import md0.IdentityClientContextInput;
import md0.IdentityResendOTPAuthenticationRequestInput;
import md0.IdentitySendOTPAuthenticationRequestInput;
import md0.IdentityVerifyOTPAuthenticationRequestInput;
import md0.ak1;
import md0.d73;
import md0.hk1;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByOTPFormResponse;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentityResendOTPAuthenticationFailureResponse;
import p191dw.IdentityResendOTPAuthenticationSuccessResponse;
import p191dw.IdentitySendEmailOTPAction;
import p191dw.IdentitySendOTPAuthenticationFailureResponse;
import p191dw.IdentitySendOTPAuthenticationResponse;
import p191dw.IdentitySendOTPAuthenticationSuccessResponse;
import p191dw.IdentityVerifyOTPAuthenticationFailureResponse;
import p191dw.IdentityVerifyOTPAuthenticationSuccessResponse;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityErrorSummaryBannerFragment;
import p251fw.IdentityResendCodeButton;
import p251fw.IdentityResendEmailOTPAction;
import p251fw.IdentityResendSMSOTPAction;
import p251fw.IdentitySendSMSOTPAction;
import p251fw.IdentityVerifyEmailOTPAction;
import p251fw.IdentityVerifySMSOTPAction;
import p251fw.LoginAnalyticsInteractionEvent;
import p251fw.LoginNumberInputField;
import p251fw.LoginPrimaryButton;
import p251fw.LoginUITertiaryButton;
import r82.C63877f;
import s82.C68054b;
import s82.C68056c;
import t72.C71867l;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84103o0;

/* compiled from: ConfirmEmailViewModel.kt */
@Metadata(m122959d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J/\u0010\u001f\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 JW\u0010(\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0!2\u0006\u0010#\u001a\u00020\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00160$2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160&H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0!H\u0002¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0!H\u0002¢\u0006\u0004\b.\u0010-Ja\u00105\u001a\u00020\u00162F\b\u0002\u0010%\u001a@\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u00020\u00160/2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b5\u00106Ja\u00107\u001a\u00020\u00162F\b\u0002\u0010%\u001a@\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u00020\u00160/2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b7\u00106Jw\u00109\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u00108\u001a\u00020\u001d2F\b\u0002\u0010%\u001a@\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u00020\u00160/2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00162\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010<\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ'\u0010E\u001a\u00020\u00162\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u001d¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u001d2\u0006\u0010G\u001a\u00020\u001d¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u001d¢\u0006\u0004\bL\u0010IJ\r\u0010M\u001a\u00020\u0016¢\u0006\u0004\bM\u0010NJ]\u0010O\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142D\u0010%\u001a@\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000100\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0006\u0012\u0004\u0018\u000103\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0004\u0012\u00020\u00160/¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bQ\u0010\u0018J)\u0010T\u001a\u00020\u00162\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00160&2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00160&¢\u0006\u0004\bT\u0010UJ)\u0010X\u001a\u00020\u00162\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160&2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00160&¢\u0006\u0004\bX\u0010UJ\r\u0010Y\u001a\u00020\u0016¢\u0006\u0004\bY\u0010NJ9\u0010^\u001a\u00020\u00162\b\b\u0002\u0010[\u001a\u00020Z2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00160$2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00160&¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u00020\u00162\u0006\u0010`\u001a\u00020Z¢\u0006\u0004\ba\u0010bJ\r\u0010c\u001a\u00020\u0016¢\u0006\u0004\bc\u0010NJ7\u0010d\u001a\u00020\u00162\u0006\u0010<\u001a\u00020?2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00160$¢\u0006\u0004\bd\u0010eJ9\u0010f\u001a\u00020\u00162\u0006\u0010<\u001a\u00020;2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00160$¢\u0006\u0004\bf\u0010gJ\u001b\u0010h\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0!¢\u0006\u0004\bh\u0010-J\u0017\u0010k\u001a\u00020\u00162\b\u0010j\u001a\u0004\u0018\u00010i¢\u0006\u0004\bk\u0010lJ\u0017\u0010o\u001a\u00020\u00162\b\u0010n\u001a\u0004\u0018\u00010m¢\u0006\u0004\bo\u0010pJ\u001b\u0010q\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0!¢\u0006\u0004\bq\u0010-J\u001b\u0010r\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0!¢\u0006\u0004\br\u0010-J\u001b\u0010s\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0!¢\u0006\u0004\bs\u0010-J\u0015\u0010v\u001a\u00020\u00162\u0006\u0010u\u001a\u00020t¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u00162\b\u0010x\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\by\u0010IJ1\u0010}\u001a\u00020\u00162\u0006\u00108\u001a\u00020z2\u0006\u0010<\u001a\u00020?2\b\u0010|\u001a\u0004\u0018\u00010{2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b}\u0010~J2\u0010\u007f\u001a\u00020\u00162\u0006\u00108\u001a\u00020z2\u0006\u0010<\u001a\u00020;2\b\u0010|\u001a\u0004\u0018\u00010{2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0086\u0001R\u0016\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001f\u0010\u0095\u0001\u001a\u00020\u001d8\u0006X\u0086D¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0017\u0010\u0098\u0001\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001a\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0092\u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R1\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u001b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u0092\u0001R(\u0010±\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b®\u0001\u0010\u0092\u0001\u001a\u0006\b¯\u0001\u0010\u0094\u0001\"\u0005\b°\u0001\u0010IR\u0017\u0010³\u0001\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010\u0092\u0001R\u0017\u0010µ\u0001\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010\u0092\u0001R\u0017\u0010·\u0001\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010\u0092\u0001R\u0017\u0010¹\u0001\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010\u0092\u0001R\u001a\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R,\u0010x\u001a\u0004\u0018\u00010\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u001d8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¼\u0001\u0010\u0092\u0001\u001a\u0006\b½\u0001\u0010\u0094\u0001R,\u0010Å\u0001\u001a\u0005\u0018\u00010¾\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R&\u0010Ì\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ç\u00010Æ\u00018\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R4\u0010Ð\u0001\u001a\u001f\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160&\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010Í\u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010¢\u0001R9\u0010Ó\u0001\u001a\u001f\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160&\u0012\u0005\u0012\u00030Î\u0001\u0018\u00010Í\u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010¦\u0001\u001a\u0006\bÒ\u0001\u0010¨\u0001R!\u0010Ö\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ô\u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010¢\u0001R&\u0010Ù\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ô\u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010¦\u0001\u001a\u0006\bØ\u0001\u0010¨\u0001R\u001f\u0010Û\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010¢\u0001R$\u0010Þ\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bÜ\u0001\u0010¦\u0001\u001a\u0006\bÝ\u0001\u0010¨\u0001R\u001f\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010¢\u0001R$\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bà\u0001\u0010¦\u0001\u001a\u0006\bá\u0001\u0010¨\u0001R\u001f\u0010ä\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010¢\u0001R$\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010¦\u0001\u001a\u0006\bæ\u0001\u0010¨\u0001R\u001f\u0010é\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010¢\u0001R$\u0010ì\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bê\u0001\u0010¦\u0001\u001a\u0006\bë\u0001\u0010¨\u0001R\u001e\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010¢\u0001R#\u0010ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¤\u00018\u0006¢\u0006\u0010\n\u0006\bï\u0001\u0010¦\u0001\u001a\u0006\bð\u0001\u0010¨\u0001R\u001e\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010¢\u0001R#\u0010ö\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¤\u00018\u0006¢\u0006\u0010\n\u0006\bô\u0001\u0010¦\u0001\u001a\u0006\bõ\u0001\u0010¨\u0001R\u001f\u0010ø\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010¢\u0001R$\u0010û\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bù\u0001\u0010¦\u0001\u001a\u0006\bú\u0001\u0010¨\u0001R\u001f\u0010ý\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010¢\u0001R$\u0010\u0080\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00010¤\u00018\u0006¢\u0006\u0010\n\u0006\bþ\u0001\u0010¦\u0001\u001a\u0006\bÿ\u0001\u0010¨\u0001R\"\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002R\u001d\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0082\u0002R\"\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\u0010\n\u0006\b\u0088\u0002\u0010\u0082\u0002\u001a\u0006\b\u0089\u0002\u0010\u0084\u0002R\u001d\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u0082\u0002R\"\u0010\u008f\u0002\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\u0010\n\u0006\b\u008d\u0002\u0010\u0082\u0002\u001a\u0006\b\u008e\u0002\u0010\u0084\u0002R\u001d\u0010\u0091\u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0082\u0002R\"\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\u0010\n\u0006\b\u0092\u0002\u0010\u0082\u0002\u001a\u0006\b\u0093\u0002\u0010\u0084\u0002R\u001d\u0010\u0096\u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0082\u0002R\"\u0010\u0099\u0002\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\u0010\n\u0006\b\u0097\u0002\u0010\u0082\u0002\u001a\u0006\b\u0098\u0002\u0010\u0084\u0002R\u001d\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u0082\u0002R\"\u0010\u009e\u0002\u001a\b\u0012\u0004\u0012\u00020*0\u001a8\u0006¢\u0006\u0010\n\u0006\b\u009c\u0002\u0010\u0082\u0002\u001a\u0006\b\u009d\u0002\u0010\u0084\u0002R\u001d\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0002\u0010\u0082\u0002R%\u0010¤\u0002\u001a\u000b\u0012\u0005\u0012\u00030¡\u0002\u0018\u00010!8\u0006¢\u0006\u0010\n\u0006\b¢\u0002\u0010\u0082\u0002\u001a\u0006\b£\u0002\u0010\u0084\u0002R#\u0010§\u0002\u001a\t\u0012\u0004\u0012\u00020\u001d0Æ\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010É\u0001\u001a\u0006\b¦\u0002\u0010Ë\u0001R#\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020\u001d0Æ\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0002\u0010É\u0001\u001a\u0006\b©\u0002\u0010Ë\u0001¨\u0006«\u0002"}, m122960d2 = {"Li82/l1;", "Lg82/b;", "Ldw/t1;", ReqResponseLog.KEY_RESPONSE, "La03/j;", "sendCodeMutationViewModel", "verifyOTPMutationViewModel", "resendOTPMutationViewModel", "Lmd0/u40;", "contextInput", "Lmd0/rj1;", "identityClientContextInput", "Lxv3/k0;", "dispatcher", "Lt72/l;", "atoProcessor", "Ltz2/u;", "telemetry", "<init>", "(Ldw/t1;La03/j;La03/j;La03/j;Lmd0/u40;Lmd0/rj1;Lxv3/k0;Lt72/l;Ltz2/u;)V", "Ltz2/v;", "tracking", "", "N4", "(Ltz2/v;)V", "J4", "", "Lmd0/yh1;", "atoInputs", "", "resendContext", "K4", "(Ljava/util/List;Ljava/lang/String;Ltz2/v;)V", "", "Lg82/e;", "type", "Lkotlin/Function1;", "onSuccess", "Lkotlin/Function0;", "retry", "U4", "(Ljava/util/List;Lg82/e;Lkotlin/jvm/functions/Function1;Ltz2/v;Lkotlin/jvm/functions/Function0;)V", "", "list", "z5", "(Ljava/util/List;)V", "w5", "Lkotlin/Function7;", "Lmd0/hk1;", "Lmd0/ak1;", "Ldw/c6$c;", "Ldw/c6$b;", "Lh82/a;", "a5", "(Lkotlin/jvm/functions/Function7;Ltz2/v;)V", "W4", "context", "X4", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function7;Ltz2/v;)V", "Lfw/w5;", "action", "m5", "(Lfw/w5;)V", "Ldw/p3;", "e5", "(Ldw/p3;)V", "Luz2/d$c;", "Lbw/j$b;", "result", "z4", "(Luz2/d$c;Ltz2/v;)V", "value", "D4", "(Ljava/lang/String;)V", "C5", "(Ljava/lang/String;)Ljava/lang/String;", "v5", "b5", "()V", "A4", "(Ltz2/v;Lkotlin/jvm/functions/Function7;)V", "E4", "verifySms", "verifyEmail", "Y3", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "resendSmsOtp", "resendEmailOtp", "X3", "u5", "", "maxTimer", "onTick", "onFinish", "s5", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "timer", "g5", "(I)V", "c5", "O4", "(Ldw/p3;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Q4", "(Lfw/w5;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "i5", "Lfw/y4;", "identitySecondaryButton", "h5", "(Lfw/y4;)V", "Ldw/t1$b;", "identityPrimaryButton", "o5", "(Ldw/t1$b;)V", "p5", "f5", "n5", "Lmd0/d73;", ULScreensKt.SCENARIO, "l5", "(Lmd0/d73;)V", "email", "setEmail", "Landroid/content/Context;", "Lg82/d;", "smsOTPNavigationActionHandler", "t4", "(Landroid/content/Context;Ldw/p3;Lg82/d;Ltz2/v;)V", "w4", "(Landroid/content/Context;Lfw/w5;Lg82/d;Ltz2/v;)V", "e", "Ldw/t1;", "getResponse", "()Ldw/t1;", PhoneLaunchActivity.TAG, "La03/j;", "g", "h", "i", "Lmd0/u40;", "j", "Lmd0/rj1;", "k", "Lxv3/k0;", "l", "Ltz2/u;", "m", "Ljava/lang/String;", "h4", "()Ljava/lang/String;", "placeHolderText", "n", "I", "maxTimerSecond", "Lfw/q9;", "o", "Lfw/q9;", "resendButton", "p", "timerTextTemplate", "Law3/e0;", "", "q", "Law3/e0;", "_showLoading", "Law3/s0;", "r", "Law3/s0;", "n4", "()Law3/s0;", "setShowLoading", "(Law3/s0;)V", "showLoading", "s", "sendOTPContext", "t", "getOtpContext", "setOtpContext", "otpContext", "u", "queryEmailContext", Defaults.ABLY_VERSION_PARAM, "querySMSContext", "w", "queryResendEmailContext", "x", "queryResendSMSContext", "y", "Lmd0/d73;", "z", "b4", "Ls82/c;", "A", "Ls82/c;", "getCountDownTimer", "()Ls82/c;", "d5", "(Ls82/c;)V", "countDownTimer", "Ln0/i1;", "Ldw/t2$a;", "B", "Ln0/i1;", "a4", "()Ln0/i1;", "bottomSheetButtonLoadingState", "Lkotlin/Pair;", "", "C", "_errorScreenState", "D", "e4", "errorScreenState", "Lke/h3;", "E", "_errorBannerState", "F", "c4", "errorBannerState", "G", "_resendButtonEnableState", "H", "i4", "resendButtonEnableState", "_otherWaysSignInButtonState", "J", "g4", "otherWaysSignInButtonState", "K", "_alternativeOTPButtonState", "L", "Z3", "alternativeOTPButtonState", "M", "_usePasswordInsteadText", "N", "q4", "usePasswordInsteadText", "O", "_resendButtonTextState", "P", "j4", "resendButtonTextState", "Q", "_resendWithDescriptionTextState", "R", "m4", "resendWithDescriptionTextState", "S", "_showResendButton", "T", "o4", "showResendButton", "U", "_textInputEnabledState", "V", "p4", "textInputEnabledState", "W", "Ljava/util/List;", "s4", "()Ljava/util/List;", "verifySmsOtpDefaultAtoList", "X", "verifySmsOtpVerifiedAtoList", "Y", "r4", "verifyEmailOtpDefaultAtoList", "Z", "verifyEmailOtpVerifiedAtoList", "u0", "l4", "resendSmsOtpDefaultAtoList", "v0", "resendSmsOtpVerifiedAtoList", "w0", "k4", "resendEmailOtpDefaultAtoList", "x0", "resendEmailOtpVerifiedAtoList", "y0", "getSmsOtpBottomSheetDefaultAtoList", "smsOtpBottomSheetDefaultAtoList", "z0", "smsOtpBottomSheetVerifiedAtoList", "A0", "getEmailOtpBottomSheetDefaultAtoList", "emailOtpBottomSheetDefaultAtoList", "B0", "emailOtpBottomSheetVerifiedAtoList", "Lfw/q8$d;", "C0", "getValidations", "validations", "D0", "d4", "errorCodeState", "E0", "f4", "numberInputState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i82.l1 */
/* loaded from: classes19.dex */
public final class C33882l1 extends AbstractC29130b {

    /* renamed from: A, reason: from kotlin metadata */
    public C68056c countDownTimer;

    /* renamed from: A0, reason: from kotlin metadata */
    @NotNull
    public final List<Object> emailOtpBottomSheetDefaultAtoList;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<IdentityButtonsSheet.Button> bottomSheetButtonLoadingState;

    /* renamed from: B0, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> emailOtpBottomSheetVerifiedAtoList;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<Function0<Unit>, Throwable>> _errorScreenState;

    /* renamed from: C0, reason: from kotlin metadata */
    public final List<LoginNumberInputField.Validation> validations;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Pair<Function0<Unit>, Throwable>> errorScreenState;

    /* renamed from: D0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> errorCodeState;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<UiBanner> _errorBannerState;

    /* renamed from: E0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> numberInputState;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<UiBanner> errorBannerState;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _resendButtonEnableState;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> resendButtonEnableState;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _otherWaysSignInButtonState;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> otherWaysSignInButtonState;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _alternativeOTPButtonState;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> alternativeOTPButtonState;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _usePasswordInsteadText;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> usePasswordInsteadText;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _resendButtonTextState;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> resendButtonTextState;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _resendWithDescriptionTextState;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> resendWithDescriptionTextState;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showResendButton;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showResendButton;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _textInputEnabledState;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> textInputEnabledState;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final List<Object> verifySmsOtpDefaultAtoList;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> verifySmsOtpVerifiedAtoList;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final List<Object> verifyEmailOtpDefaultAtoList;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> verifyEmailOtpVerifiedAtoList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final IdentityAuthenticateByOTPFormResponse response;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C0083j sendCodeMutationViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j verifyOTPMutationViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C0083j resendOTPMutationViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final IdentityClientContextInput identityClientContextInput;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String placeHolderText;

    /* renamed from: n, reason: from kotlin metadata */
    public final int maxTimerSecond;

    /* renamed from: o, reason: from kotlin metadata */
    public final LoginUITertiaryButton resendButton;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String timerTextTemplate;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showLoading;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5625s0<Boolean> showLoading;

    /* renamed from: s, reason: from kotlin metadata */
    public String sendOTPContext;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String otpContext;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final String queryEmailContext;

    /* renamed from: u0, reason: from kotlin metadata */
    @NotNull
    public final List<Object> resendSmsOtpDefaultAtoList;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final String querySMSContext;

    /* renamed from: v0, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> resendSmsOtpVerifiedAtoList;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final String queryResendEmailContext;

    /* renamed from: w0, reason: from kotlin metadata */
    @NotNull
    public final List<Object> resendEmailOtpDefaultAtoList;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final String queryResendSMSContext;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> resendEmailOtpVerifiedAtoList;

    /* renamed from: y, reason: from kotlin metadata */
    public d73 scenario;

    /* renamed from: y0, reason: from kotlin metadata */
    @NotNull
    public final List<Object> smsOtpBottomSheetDefaultAtoList;

    /* renamed from: z, reason: from kotlin metadata */
    public String email;

    /* renamed from: z0, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverInput> smsOtpBottomSheetVerifiedAtoList;

    /* compiled from: ConfirmEmailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"i82/l1$a", "Ls82/c;", "", "secondsUntilFinished", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i82.l1$a */
    public static final class a extends C68056c {

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f128369e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f128370f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, Function1<? super Integer, Unit> function1, Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, AbstractC84087k0 abstractC84087k0) {
            super(i14, interfaceC84103o0, abstractC84087k0);
            this.f128369e = function1;
            this.f128370f = function0;
        }

        @Override // s82.C68056c
        /* renamed from: b */
        public void mo100807b() {
            this.f128370f.invoke();
        }

        @Override // s82.C68056c
        /* renamed from: c */
        public void mo100808c(int secondsUntilFinished) {
            this.f128369e.invoke(Integer.valueOf(secondsUntilFinished));
        }
    }

    /* compiled from: ConfirmEmailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"i82/l1$b", "Ls82/c;", "", "secondsUntilFinished", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "b", "()V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i82.l1$b */
    public static final class b extends C68056c {
        public b(int i14, InterfaceC84103o0 interfaceC84103o0, AbstractC84087k0 abstractC84087k0) {
            super(i14, interfaceC84103o0, abstractC84087k0);
        }

        @Override // s82.C68056c
        /* renamed from: b */
        public void mo100807b() {
            String primary;
            C33882l1.this._resendButtonEnableState.setValue(Boolean.TRUE);
            InterfaceC5597e0 interfaceC5597e0 = C33882l1.this._resendButtonTextState;
            LoginUITertiaryButton loginUITertiaryButton = C33882l1.this.resendButton;
            if (loginUITertiaryButton == null || (primary = loginUITertiaryButton.getPrimary()) == null) {
                primary = "";
            }
            interfaceC5597e0.setValue(primary);
            C33882l1.this.m100773d5(null);
        }

        @Override // s82.C68056c
        /* renamed from: c */
        public void mo100808c(int secondsUntilFinished) {
            C33882l1.this._resendButtonTextState.setValue(C41405k.m130407J(C33882l1.this.timerTextTemplate, C33882l1.this.getPlaceHolderText(), String.valueOf(secondsUntilFinished), false, 4, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33882l1(@NotNull IdentityAuthenticateByOTPFormResponse response, @NotNull C0083j sendCodeMutationViewModel, @NotNull C0083j verifyOTPMutationViewModel, @NotNull C0083j resendOTPMutationViewModel, @NotNull ContextInput contextInput, @NotNull IdentityClientContextInput identityClientContextInput, @NotNull AbstractC84087k0 dispatcher, @NotNull C71867l atoProcessor, @NotNull InterfaceC74589u telemetry) {
        LoginNumberInputField loginNumberInputField;
        String primary;
        IdentityResendCodeButton identityResendCodeButton;
        IdentityResendCodeButton.Action action;
        IdentityResendSMSOTPAction identityResendSMSOTPAction;
        IdentityResendCodeButton identityResendCodeButton2;
        IdentityResendCodeButton.Action action2;
        IdentityResendEmailOTPAction identityResendEmailOTPAction;
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action3;
        IdentityVerifySMSOTPAction identityVerifySMSOTPAction;
        LoginPrimaryButton loginPrimaryButton2;
        LoginPrimaryButton.Action action4;
        IdentityVerifyEmailOTPAction identityVerifyEmailOTPAction;
        super(atoProcessor);
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(sendCodeMutationViewModel, "sendCodeMutationViewModel");
        Intrinsics.checkNotNullParameter(verifyOTPMutationViewModel, "verifyOTPMutationViewModel");
        Intrinsics.checkNotNullParameter(resendOTPMutationViewModel, "resendOTPMutationViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.response = response;
        this.sendCodeMutationViewModel = sendCodeMutationViewModel;
        this.verifyOTPMutationViewModel = verifyOTPMutationViewModel;
        this.resendOTPMutationViewModel = resendOTPMutationViewModel;
        this.contextInput = contextInput;
        this.identityClientContextInput = identityClientContextInput;
        this.dispatcher = dispatcher;
        this.telemetry = telemetry;
        this.placeHolderText = "RESEND_TIMER";
        IdentityResendCodeButton identityResendCodeButtonM100601j = C33847a.m100601j(response);
        this.maxTimerSecond = identityResendCodeButtonM100601j != null ? identityResendCodeButtonM100601j.getMaxTimerInSeconds() : 30;
        IdentityResendCodeButton identityResendCodeButtonM100601j2 = C33847a.m100601j(response);
        LoginUITertiaryButton loginUITertiaryButtonM213584p = identityResendCodeButtonM100601j2 != null ? C68054b.m213584p(identityResendCodeButtonM100601j2) : null;
        this.resendButton = loginUITertiaryButtonM213584p;
        IdentityResendCodeButton identityResendCodeButtonM100601j3 = C33847a.m100601j(response);
        this.timerTextTemplate = String.valueOf(identityResendCodeButtonM100601j3 != null ? identityResendCodeButtonM100601j3.getTimerText() : null);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._showLoading = interfaceC5597e0M25784a;
        this.showLoading = C5608k.m25678b(interfaceC5597e0M25784a);
        this.sendOTPContext = "";
        this.otpContext = "";
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton = response.getContinueButton();
        String verifyEmailOTPContext = (continueButton == null || (loginPrimaryButton2 = continueButton.getLoginPrimaryButton()) == null || (action4 = loginPrimaryButton2.getAction()) == null || (identityVerifyEmailOTPAction = action4.getIdentityVerifyEmailOTPAction()) == null) ? null : identityVerifyEmailOTPAction.getVerifyEmailOTPContext();
        this.queryEmailContext = verifyEmailOTPContext == null ? "" : verifyEmailOTPContext;
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton2 = response.getContinueButton();
        String verifySMSOTPContext = (continueButton2 == null || (loginPrimaryButton = continueButton2.getLoginPrimaryButton()) == null || (action3 = loginPrimaryButton.getAction()) == null || (identityVerifySMSOTPAction = action3.getIdentityVerifySMSOTPAction()) == null) ? null : identityVerifySMSOTPAction.getVerifySMSOTPContext();
        this.querySMSContext = verifySMSOTPContext == null ? "" : verifySMSOTPContext;
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = response.getResendCodeButton();
        String resendEmailOTPContext = (resendCodeButton == null || (identityResendCodeButton2 = resendCodeButton.getIdentityResendCodeButton()) == null || (action2 = identityResendCodeButton2.getAction()) == null || (identityResendEmailOTPAction = action2.getIdentityResendEmailOTPAction()) == null) ? null : identityResendEmailOTPAction.getResendEmailOTPContext();
        this.queryResendEmailContext = resendEmailOTPContext == null ? "" : resendEmailOTPContext;
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton2 = response.getResendCodeButton();
        String resendSMSOTPContext = (resendCodeButton2 == null || (identityResendCodeButton = resendCodeButton2.getIdentityResendCodeButton()) == null || (action = identityResendCodeButton.getAction()) == null || (identityResendSMSOTPAction = action.getIdentityResendSMSOTPAction()) == null) ? null : identityResendSMSOTPAction.getResendSMSOTPContext();
        this.queryResendSMSContext = resendSMSOTPContext == null ? "" : resendSMSOTPContext;
        this.bottomSheetButtonLoadingState = C53513x2.m167685f(null, null, 2, null);
        InterfaceC5597e0<Pair<Function0<Unit>, Throwable>> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._errorScreenState = interfaceC5597e0M25784a2;
        this.errorScreenState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<UiBanner> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._errorBannerState = interfaceC5597e0M25784a3;
        this.errorBannerState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a4 = C5629u0.m25784a(Boolean.valueOf(!(loginUITertiaryButtonM213584p != null ? loginUITertiaryButtonM213584p.getDisabled() : false)));
        this._resendButtonEnableState = interfaceC5597e0M25784a4;
        this.resendButtonEnableState = C5608k.m25678b(interfaceC5597e0M25784a4);
        Boolean bool2 = Boolean.TRUE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a5 = C5629u0.m25784a(bool2);
        this._otherWaysSignInButtonState = interfaceC5597e0M25784a5;
        this.otherWaysSignInButtonState = C5608k.m25678b(interfaceC5597e0M25784a5);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a6 = C5629u0.m25784a(bool2);
        this._alternativeOTPButtonState = interfaceC5597e0M25784a6;
        this.alternativeOTPButtonState = C5608k.m25678b(interfaceC5597e0M25784a6);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a7 = C5629u0.m25784a(bool2);
        this._usePasswordInsteadText = interfaceC5597e0M25784a7;
        this.usePasswordInsteadText = C5608k.m25678b(interfaceC5597e0M25784a7);
        InterfaceC5597e0<String> interfaceC5597e0M25784a8 = C5629u0.m25784a((loginUITertiaryButtonM213584p == null || (primary = loginUITertiaryButtonM213584p.getPrimary()) == null) ? "" : primary);
        this._resendButtonTextState = interfaceC5597e0M25784a8;
        this.resendButtonTextState = C5608k.m25678b(interfaceC5597e0M25784a8);
        InterfaceC5597e0<String> interfaceC5597e0M25784a9 = C5629u0.m25784a(C33847a.m100606o(response));
        this._resendWithDescriptionTextState = interfaceC5597e0M25784a9;
        this.resendWithDescriptionTextState = C5608k.m25678b(interfaceC5597e0M25784a9);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a10 = C5629u0.m25784a(bool);
        this._showResendButton = interfaceC5597e0M25784a10;
        this.showResendButton = C5608k.m25678b(interfaceC5597e0M25784a10);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a11 = C5629u0.m25784a(bool2);
        this._textInputEnabledState = interfaceC5597e0M25784a11;
        this.textInputEnabledState = C5608k.m25678b(interfaceC5597e0M25784a11);
        this.verifySmsOtpDefaultAtoList = new ArrayList();
        this.verifySmsOtpVerifiedAtoList = new ArrayList();
        this.verifyEmailOtpDefaultAtoList = new ArrayList();
        this.verifyEmailOtpVerifiedAtoList = new ArrayList();
        this.resendSmsOtpDefaultAtoList = new ArrayList();
        this.resendSmsOtpVerifiedAtoList = new ArrayList();
        this.resendEmailOtpDefaultAtoList = new ArrayList();
        this.resendEmailOtpVerifiedAtoList = new ArrayList();
        this.smsOtpBottomSheetDefaultAtoList = new ArrayList();
        this.smsOtpBottomSheetVerifiedAtoList = new ArrayList();
        this.emailOtpBottomSheetDefaultAtoList = new ArrayList();
        this.emailOtpBottomSheetVerifiedAtoList = new ArrayList();
        IdentityAuthenticateByOTPFormResponse.OneTimePasscodeField oneTimePasscodeField = response.getOneTimePasscodeField();
        this.validations = (oneTimePasscodeField == null || (loginNumberInputField = oneTimePasscodeField.getLoginNumberInputField()) == null) ? null : loginNumberInputField.m84267d();
        this.errorCodeState = C53513x2.m167685f("", null, 2, null);
        this.numberInputState = C53513x2.m167685f("", null, 2, null);
    }

    /* renamed from: A5 */
    public static final Unit m100694A5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.resendSmsOtpDefaultAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: B4 */
    public static final Unit m100696B4(C33882l1 c33882l1, Function7 function7, InterfaceC74590v interfaceC74590v) {
        c33882l1.m100767a5(function7, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: B5 */
    public static final Unit m100697B5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.resendEmailOtpDefaultAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: C4 */
    public static final Unit m100699C4(C33882l1 c33882l1, Function7 function7, InterfaceC74590v interfaceC74590v) {
        c33882l1.m100761W4(function7, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: F4 */
    public static final Unit m100703F4(C33882l1 c33882l1, int i14) {
        c33882l1.m100779g5(i14);
        return Unit.f159932a;
    }

    /* renamed from: G4 */
    public static final Unit m100705G4(C33882l1 c33882l1) {
        c33882l1.m100771c5();
        return Unit.f159932a;
    }

    /* renamed from: H4 */
    public static final Unit m100707H4(C33882l1 c33882l1, InterfaceC74590v interfaceC74590v) {
        c33882l1.m100757N4(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: I4 */
    public static final Unit m100709I4(C33882l1 c33882l1, InterfaceC74590v interfaceC74590v) {
        c33882l1.m100755J4(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: L4 */
    public static final Unit m100713L4(final C33882l1 c33882l1, final InterfaceC74590v interfaceC74590v, final List list, final String str, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            c33882l1._errorScreenState.setValue(new Pair<>(new Function0() { // from class: i82.l0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C33882l1.m100715M4(this.f128306d, list, str, interfaceC74590v);
                }
            }, error.getThrowable()));
            C9286i1.m36444d(c33882l1.telemetry, "LoginTelemetry.VerifyEmailSmsOtpResendMutation", error);
        } else if (result instanceof AbstractC76863d.Success) {
            c33882l1.m100805z4((AbstractC76863d.Success) result, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: M4 */
    public static final Unit m100715M4(C33882l1 c33882l1, List list, String str, InterfaceC74590v interfaceC74590v) {
        c33882l1.m100756K4(list, str, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: P4 */
    public static final Unit m100719P4(C33882l1 c33882l1, IdentitySendEmailOTPAction identitySendEmailOTPAction, InterfaceC74590v interfaceC74590v, Function1 function1) {
        c33882l1.m100758O4(identitySendEmailOTPAction, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R4 */
    public static /* synthetic */ void m100722R4(C33882l1 c33882l1, IdentitySendSMSOTPAction identitySendSMSOTPAction, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC74590v = null;
        }
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: i82.z0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C33882l1.m100724S4((String) obj2);
                }
            };
        }
        c33882l1.m100759Q4(identitySendSMSOTPAction, interfaceC74590v, function1);
    }

    /* renamed from: S4 */
    public static final Unit m100724S4(String str) {
        return Unit.f159932a;
    }

    /* renamed from: T4 */
    public static final Unit m100726T4(C33882l1 c33882l1, IdentitySendSMSOTPAction identitySendSMSOTPAction, InterfaceC74590v interfaceC74590v) {
        m100722R4(c33882l1, identitySendSMSOTPAction, interfaceC74590v, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: V4 */
    public static final Unit m100729V4(C33882l1 c33882l1, Function0 function0, InterfaceC74590v interfaceC74590v, Function1 function1, EnumC29133e enumC29133e, AbstractC76863d result) {
        IdentitySendOTPAuthenticationResponse identitySendOTPAuthenticationResponse;
        IdentitySendOTPAuthenticationFailureResponse identitySendOTPAuthenticationFailureResponse;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        List<IdentitySendOTPAuthenticationFailureResponse.Analytic> listM69073b;
        IdentitySendOTPAuthenticationFailureResponse.Analytic analytic;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        List<Object> listM71903g;
        IdentitySendOTPAuthenticationResponse identitySendOTPAuthenticationResponse2;
        IdentitySendOTPAuthenticationSuccessResponse identitySendOTPAuthenticationSuccessResponse;
        List<IdentitySendOTPAuthenticationSuccessResponse.Analytic> listM68278a;
        IdentitySendOTPAuthenticationSuccessResponse.Analytic analytic2;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent2;
        List<Object> listM71919w;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c33882l1.bottomSheetButtonLoadingState.setValue(null);
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            c33882l1._errorScreenState.setValue(new Pair<>(function0, error.getThrowable()));
            C9286i1.m36444d(c33882l1.telemetry, "LoginTelemetry.OtherWaysEmailSmsOtpMutation", error);
        } else if (result instanceof AbstractC76863d.Success) {
            c33882l1.bottomSheetButtonLoadingState.setValue(null);
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            IdentitySendOTPSubmitMutation.IdentitySendOTPAuthenticateSubmit identitySendOTPAuthenticateSubmit = ((IdentitySendOTPSubmitMutation.Data) success.mo240752a()).getIdentitySendOTPAuthenticateSubmit();
            if (identitySendOTPAuthenticateSubmit == null || (identitySendOTPAuthenticationResponse2 = identitySendOTPAuthenticateSubmit.getIdentitySendOTPAuthenticationResponse()) == null || (identitySendOTPAuthenticationSuccessResponse = identitySendOTPAuthenticationResponse2.getIdentitySendOTPAuthenticationSuccessResponse()) == null) {
                IdentitySendOTPSubmitMutation.IdentitySendOTPAuthenticateSubmit identitySendOTPAuthenticateSubmit2 = ((IdentitySendOTPSubmitMutation.Data) success.mo240752a()).getIdentitySendOTPAuthenticateSubmit();
                if (identitySendOTPAuthenticateSubmit2 != null && (identitySendOTPAuthenticationResponse = identitySendOTPAuthenticateSubmit2.getIdentitySendOTPAuthenticationResponse()) != null && (identitySendOTPAuthenticationFailureResponse = identitySendOTPAuthenticationResponse.getIdentitySendOTPAuthenticationFailureResponse()) != null) {
                    List<IdentitySendOTPAuthenticationFailureResponse.AccountTakeOverWidget> listM69072a = identitySendOTPAuthenticationFailureResponse.m69072a();
                    if (listM69072a != null && (listM71903g = C24332a.m71903g(listM69072a)) != null) {
                        if (enumC29133e == EnumC29133e.f108134f) {
                            C24332a.m71898b(c33882l1.smsOtpBottomSheetDefaultAtoList, listM71903g);
                        } else {
                            C24332a.m71898b(c33882l1.emailOtpBottomSheetDefaultAtoList, listM71903g);
                        }
                    }
                    if (interfaceC74590v != null && (listM69073b = identitySendOTPAuthenticationFailureResponse.m69073b()) != null && (analytic = (IdentitySendOTPAuthenticationFailureResponse.Analytic) CollectionsKt.m123365x0(listM69073b, 0)) != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
                        C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74590v);
                    }
                    InterfaceC5597e0<UiBanner> interfaceC5597e0 = c33882l1._errorBannerState;
                    IdentitySendOTPAuthenticationFailureResponse.Banner banner = identitySendOTPAuthenticationFailureResponse.getBanner();
                    interfaceC5597e0.setValue((banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) ? null : summary.getUiBanner());
                }
                C9286i1.m36445e(c33882l1.telemetry, "LoginTelemetry.OtherWaysEmailSmsOtpMutation", null, 2, null);
            } else {
                List<IdentitySendOTPAuthenticationSuccessResponse.BackButtonATOWidget> listM68279b = identitySendOTPAuthenticationSuccessResponse.m68279b();
                if (listM68279b != null && (listM71919w = C24332a.m71919w(listM68279b)) != null) {
                    if (enumC29133e == EnumC29133e.f108134f) {
                        C24332a.m71898b(c33882l1.verifySmsOtpDefaultAtoList, listM71919w);
                        C24332a.m71898b(c33882l1.smsOtpBottomSheetDefaultAtoList, listM71919w);
                    } else {
                        C24332a.m71898b(c33882l1.verifyEmailOtpDefaultAtoList, listM71919w);
                        C24332a.m71898b(c33882l1.emailOtpBottomSheetDefaultAtoList, listM71919w);
                    }
                }
                if (interfaceC74590v != null && (listM68278a = identitySendOTPAuthenticationSuccessResponse.m68278a()) != null && (analytic2 = (IdentitySendOTPAuthenticationSuccessResponse.Analytic) CollectionsKt.m123365x0(listM68278a, 0)) != null && (loginAnalyticsInteractionEvent2 = analytic2.getLoginAnalyticsInteractionEvent()) != null) {
                    C9318y0.m36584d(loginAnalyticsInteractionEvent2, interfaceC74590v);
                }
                c33882l1.sendOTPContext = identitySendOTPAuthenticationSuccessResponse.getSendOTPContext();
                function1.invoke(identitySendOTPAuthenticationSuccessResponse.getSendOTPContext());
                C9286i1.m36446f(c33882l1.telemetry, "LoginTelemetry.OtherWaysEmailSmsOtpMutation");
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: Y4 */
    public static final Unit m100731Y4(final C33882l1 c33882l1, final List list, final String str, final Function7 function7, final InterfaceC74590v interfaceC74590v, AbstractC76863d result) {
        IdentityVerifyOTPAuthenticationFailureResponse identityVerifyOTPAuthenticationFailureResponse;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        List<? extends Object> listM71907k;
        List<IdentityVerifyOTPAuthenticationFailureResponse.Analytic> listM69233b;
        IdentityVerifyOTPAuthenticationFailureResponse.Analytic analytic;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        IdentityVerifyOTPAuthenticationSuccessResponse identityVerifyOTPAuthenticationSuccessResponse;
        List<IdentityVerifyOTPAuthenticationSuccessResponse.Analytic> listM68352a;
        IdentityVerifyOTPAuthenticationSuccessResponse.Analytic analytic2;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c33882l1._showLoading.setValue(Boolean.FALSE);
            c33882l1._resendButtonEnableState.setValue(Boolean.valueOf(c33882l1.countDownTimer == null));
            InterfaceC5597e0<Boolean> interfaceC5597e0 = c33882l1._alternativeOTPButtonState;
            Boolean bool = Boolean.TRUE;
            interfaceC5597e0.setValue(bool);
            c33882l1._otherWaysSignInButtonState.setValue(bool);
            c33882l1._usePasswordInsteadText.setValue(bool);
            c33882l1._textInputEnabledState.setValue(bool);
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            c33882l1._errorScreenState.setValue(new Pair<>(new Function0() { // from class: i82.b1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C33882l1.m100732Z4(this.f128180d, list, str, function7, interfaceC74590v);
                }
            }, error.getThrowable()));
            C9286i1.m36444d(c33882l1.telemetry, "LoginTelemetry.VerifyEmailSmsOtpMutation", error);
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            IdentityVerifyOTPAuthenticationSubmitMutation.IdentityVerifyOTPAuthenticationSubmit identityVerifyOTPAuthenticationSubmit = ((IdentityVerifyOTPAuthenticationSubmitMutation.Data) success.mo240752a()).getIdentityVerifyOTPAuthenticationSubmit();
            if (identityVerifyOTPAuthenticationSubmit == null || (identityVerifyOTPAuthenticationSuccessResponse = identityVerifyOTPAuthenticationSubmit.getIdentityVerifyOTPAuthenticationSuccessResponse()) == null) {
                c33882l1._showLoading.setValue(Boolean.FALSE);
                c33882l1._resendButtonEnableState.setValue(Boolean.valueOf(c33882l1.countDownTimer == null));
                InterfaceC5597e0<Boolean> interfaceC5597e02 = c33882l1._otherWaysSignInButtonState;
                Boolean bool2 = Boolean.TRUE;
                interfaceC5597e02.setValue(bool2);
                c33882l1._usePasswordInsteadText.setValue(bool2);
                c33882l1._textInputEnabledState.setValue(bool2);
                c33882l1._alternativeOTPButtonState.setValue(bool2);
                IdentityVerifyOTPAuthenticationSubmitMutation.IdentityVerifyOTPAuthenticationSubmit identityVerifyOTPAuthenticationSubmit2 = ((IdentityVerifyOTPAuthenticationSubmitMutation.Data) success.mo240752a()).getIdentityVerifyOTPAuthenticationSubmit();
                if (identityVerifyOTPAuthenticationSubmit2 != null && (identityVerifyOTPAuthenticationFailureResponse = identityVerifyOTPAuthenticationSubmit2.getIdentityVerifyOTPAuthenticationFailureResponse()) != null) {
                    if (interfaceC74590v != null && (listM69233b = identityVerifyOTPAuthenticationFailureResponse.m69233b()) != null && (analytic = (IdentityVerifyOTPAuthenticationFailureResponse.Analytic) CollectionsKt.m123365x0(listM69233b, 0)) != null && (identityAnalyticsOutcomeEvent = analytic.getIdentityAnalyticsOutcomeEvent()) != null) {
                        C9318y0.m36582b(identityAnalyticsOutcomeEvent, interfaceC74590v);
                    }
                    List<IdentityVerifyOTPAuthenticationFailureResponse.AccountTakeOverWidget> listM69232a = identityVerifyOTPAuthenticationFailureResponse.m69232a();
                    if (listM69232a != null && (listM71907k = C24332a.m71907k(listM69232a)) != null) {
                        c33882l1.m100804w5(listM71907k);
                    }
                    InterfaceC5597e0<UiBanner> interfaceC5597e03 = c33882l1._errorBannerState;
                    IdentityVerifyOTPAuthenticationFailureResponse.Banner banner = identityVerifyOTPAuthenticationFailureResponse.getBanner();
                    interfaceC5597e03.setValue((banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) ? null : summary.getUiBanner());
                }
                C9286i1.m36445e(c33882l1.telemetry, "LoginTelemetry.VerifyEmailSmsOtpMutation", null, 2, null);
            } else {
                if (interfaceC74590v != null && (listM68352a = identityVerifyOTPAuthenticationSuccessResponse.m68352a()) != null && (analytic2 = (IdentityVerifyOTPAuthenticationSuccessResponse.Analytic) CollectionsKt.m123365x0(listM68352a, 0)) != null && (identityAnalyticsOutcomeEvent2 = analytic2.getIdentityAnalyticsOutcomeEvent()) != null) {
                    C9318y0.m36582b(identityAnalyticsOutcomeEvent2, interfaceC74590v);
                }
                function7.invoke(identityVerifyOTPAuthenticationSuccessResponse.getRedirectionContext(), identityVerifyOTPAuthenticationSuccessResponse.getLoginType(), identityVerifyOTPAuthenticationSuccessResponse.getFlowType(), null, identityVerifyOTPAuthenticationSuccessResponse.getProfile(), identityVerifyOTPAuthenticationSuccessResponse.getLoyaltyMembershipInfo(), new MigrationIdentifiers(identityVerifyOTPAuthenticationSuccessResponse.getAuthStepIdentifier(), identityVerifyOTPAuthenticationSuccessResponse.getAuthStepVariant(), identityVerifyOTPAuthenticationSuccessResponse.getCmsToken(), identityVerifyOTPAuthenticationSuccessResponse.getFlowScenario()));
                C9286i1.m36446f(c33882l1.telemetry, "LoginTelemetry.VerifyEmailSmsOtpMutation");
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: Z4 */
    public static final Unit m100732Z4(C33882l1 c33882l1, List list, String str, Function7 function7, InterfaceC74590v interfaceC74590v) {
        c33882l1.m100763X4(list, str, function7, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: j5 */
    public static final Unit m100733j5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.resendSmsOtpVerifiedAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: k5 */
    public static final Unit m100734k5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.resendEmailOtpVerifiedAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: q5 */
    public static final Unit m100735q5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.verifySmsOtpVerifiedAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: r5 */
    public static final Unit m100736r5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.verifyEmailOtpVerifiedAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: t5 */
    public static /* synthetic */ void m100738t5(C33882l1 c33882l1, int i14, Function1 function1, Function0 function0, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = c33882l1.maxTimerSecond;
        }
        c33882l1.m100799s5(i14, function1, function0);
    }

    /* renamed from: u4 */
    public static final Unit m100740u4(C33882l1 c33882l1, IdentitySendEmailOTPAction identitySendEmailOTPAction, InterfaceC74590v interfaceC74590v, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33882l1.m100777f5(it);
        c33882l1.m100758O4(identitySendEmailOTPAction, interfaceC74590v, new Function1() { // from class: i82.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100742v4(interfaceC29132d, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: v4 */
    public static final Unit m100742v4(InterfaceC29132d interfaceC29132d, String str) {
        if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86710a(interfaceC29132d, str, EnumC29133e.f108135g, null, null, null, null, null, 112, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: x4 */
    public static final Unit m100745x4(C33882l1 c33882l1, IdentitySendSMSOTPAction identitySendSMSOTPAction, InterfaceC74590v interfaceC74590v, final InterfaceC29132d interfaceC29132d, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33882l1.m100791n5(it);
        c33882l1.m100759Q4(identitySendSMSOTPAction, interfaceC74590v, new Function1() { // from class: i82.k1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100748y4(interfaceC29132d, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: x5 */
    public static final Unit m100746x5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.verifySmsOtpDefaultAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: y4 */
    public static final Unit m100748y4(InterfaceC29132d interfaceC29132d, String str) {
        if (interfaceC29132d != null) {
            InterfaceC29132d.a.m86710a(interfaceC29132d, str, EnumC29133e.f108134f, null, null, null, null, null, 112, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: y5 */
    public static final Unit m100749y5(C33882l1 c33882l1, List list) {
        C24332a.m71898b(c33882l1.verifyEmailOtpDefaultAtoList, list);
        return Unit.f159932a;
    }

    /* renamed from: A4 */
    public final void m100751A4(final InterfaceC74590v tracking, @NotNull final Function7<? super String, ? super hk1, ? super ak1, ? super String, ? super IdentityVerifyOTPAuthenticationSuccessResponse.Profile, ? super IdentityVerifyOTPAuthenticationSuccessResponse.LoyaltyMembershipInfo, ? super MigrationIdentifiers, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        String strM100752C5 = m100752C5(this.numberInputState.getValue());
        if (strM100752C5.length() > 0) {
            m100802v5(strM100752C5);
            return;
        }
        this._showLoading.setValue(Boolean.TRUE);
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._resendButtonEnableState;
        Boolean bool = Boolean.FALSE;
        interfaceC5597e0.setValue(bool);
        this._otherWaysSignInButtonState.setValue(bool);
        this._alternativeOTPButtonState.setValue(bool);
        this._usePasswordInsteadText.setValue(bool);
        this._textInputEnabledState.setValue(bool);
        this._errorBannerState.setValue(null);
        m100769b5();
        m100764Y3(new Function0() { // from class: i82.i1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100696B4(this.f128277d, onSuccess, tracking);
            }
        }, new Function0() { // from class: i82.j1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100699C4(this.f128287d, onSuccess, tracking);
            }
        });
    }

    @NotNull
    /* renamed from: C5 */
    public final String m100752C5(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return C63877f.m198688b(this.validations, value, false, 2, null);
    }

    /* renamed from: D4 */
    public final void m100753D4(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.numberInputState.setValue(value);
        m100802v5(m100752C5(value));
    }

    /* renamed from: E4 */
    public final void m100754E4(final InterfaceC74590v tracking) {
        final C33882l1 c33882l1;
        IdentityResendCodeButton identityResendCodeButtonM100601j = C33847a.m100601j(this.response);
        String description = identityResendCodeButtonM100601j != null ? identityResendCodeButtonM100601j.getDescription() : null;
        if (description == null || description.length() == 0) {
            c33882l1 = this;
            c33882l1.m100801u5();
        } else {
            this._showResendButton.setValue(Boolean.FALSE);
            c33882l1 = this;
            m100738t5(c33882l1, 0, new Function1() { // from class: i82.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C33882l1.m100703F4(this.f128423d, ((Integer) obj).intValue());
                }
            }, new Function0() { // from class: i82.t0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C33882l1.m100705G4(this.f128426d);
                }
            }, 1, null);
        }
        c33882l1.m100762X3(new Function0() { // from class: i82.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100707H4(this.f128429d, tracking);
            }
        }, new Function0() { // from class: i82.v0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100709I4(this.f128433d, tracking);
            }
        });
    }

    /* renamed from: J4 */
    public final void m100755J4(InterfaceC74590v tracking) {
        String str = this.otpContext;
        if (str.length() == 0) {
            str = this.queryResendEmailContext;
        }
        m100756K4(this.resendEmailOtpVerifiedAtoList, str, tracking);
    }

    /* renamed from: K4 */
    public final void m100756K4(final List<IdentityAccountTakeOverInput> atoInputs, final String resendContext, final InterfaceC74590v tracking) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m233s3(this.resendOTPMutationViewModel, new IdentityResendOTPAuthenticateSubmitMutation(this.contextInput, companion.m146518b(this.identityClientContextInput), new IdentityResendOTPAuthenticationRequestInput(atoInputs, companion.m146519c(this.email), companion.m146517a(), null, companion.m146518b(resendContext), 8, null)), null, new Function1() { // from class: i82.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100713L4(this.f128167d, tracking, atoInputs, resendContext, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: N4 */
    public final void m100757N4(InterfaceC74590v tracking) {
        String str = this.otpContext;
        if (str.length() == 0) {
            str = this.queryResendSMSContext;
        }
        m100756K4(this.resendSmsOtpVerifiedAtoList, str, tracking);
    }

    /* renamed from: O4 */
    public final void m100758O4(@NotNull final IdentitySendEmailOTPAction action, final InterfaceC74590v tracking, @NotNull final Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        String str = this.sendOTPContext;
        if (str == null || str.length() == 0) {
            this.sendOTPContext = action.getSendEmailOTPContext();
        }
        m100760U4(this.emailOtpBottomSheetVerifiedAtoList, EnumC29133e.f108135g, onSuccess, tracking, new Function0() { // from class: i82.y0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100719P4(this.f128462d, action, tracking, onSuccess);
            }
        });
    }

    /* renamed from: Q4 */
    public final void m100759Q4(@NotNull final IdentitySendSMSOTPAction action, final InterfaceC74590v tracking, @NotNull Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        String str = this.sendOTPContext;
        if (str == null || str.length() == 0) {
            this.sendOTPContext = action.getSendSMSOTPContext();
        }
        m100760U4(this.smsOtpBottomSheetVerifiedAtoList, EnumC29133e.f108134f, onSuccess, tracking, new Function0() { // from class: i82.x0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100726T4(this.f128450d, action, tracking);
            }
        });
    }

    /* renamed from: U4 */
    public final void m100760U4(List<IdentityAccountTakeOverInput> atoInputs, final EnumC29133e type, final Function1<? super String, Unit> onSuccess, final InterfaceC74590v tracking, final Function0<Unit> retry) {
        C0083j.m233s3(this.sendCodeMutationViewModel, new IdentitySendOTPSubmitMutation(this.contextInput, new IdentitySendOTPAuthenticationRequestInput(atoInputs, null, null, null, AbstractC46506w0.INSTANCE.m146518b(this.sendOTPContext), 14, null)), null, new Function1() { // from class: i82.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100729V4(this.f128192d, retry, tracking, onSuccess, type, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: W4 */
    public final void m100761W4(Function7<? super String, ? super hk1, ? super ak1, ? super String, ? super IdentityVerifyOTPAuthenticationSuccessResponse.Profile, ? super IdentityVerifyOTPAuthenticationSuccessResponse.LoyaltyMembershipInfo, ? super MigrationIdentifiers, Unit> onSuccess, InterfaceC74590v tracking) {
        String str = this.otpContext;
        if (str.length() == 0) {
            str = this.queryEmailContext;
        }
        m100763X4(this.verifyEmailOtpVerifiedAtoList, str, onSuccess, tracking);
    }

    /* renamed from: X3 */
    public final void m100762X3(@NotNull Function0<Unit> resendSmsOtp, @NotNull Function0<Unit> resendEmailOtp) {
        IdentityResendCodeButton identityResendCodeButton;
        IdentityResendCodeButton.Action action;
        IdentityResendCodeButton identityResendCodeButton2;
        IdentityResendCodeButton.Action action2;
        Intrinsics.checkNotNullParameter(resendSmsOtp, "resendSmsOtp");
        Intrinsics.checkNotNullParameter(resendEmailOtp, "resendEmailOtp");
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton = this.response.getResendCodeButton();
        IdentityResendEmailOTPAction identityResendEmailOTPAction = null;
        if (((resendCodeButton == null || (identityResendCodeButton2 = resendCodeButton.getIdentityResendCodeButton()) == null || (action2 = identityResendCodeButton2.getAction()) == null) ? null : action2.getIdentityResendSMSOTPAction()) != null) {
            resendSmsOtp.invoke();
            return;
        }
        IdentityAuthenticateByOTPFormResponse.ResendCodeButton resendCodeButton2 = this.response.getResendCodeButton();
        if (resendCodeButton2 != null && (identityResendCodeButton = resendCodeButton2.getIdentityResendCodeButton()) != null && (action = identityResendCodeButton.getAction()) != null) {
            identityResendEmailOTPAction = action.getIdentityResendEmailOTPAction();
        }
        if (identityResendEmailOTPAction != null) {
            resendEmailOtp.invoke();
        }
    }

    /* renamed from: X4 */
    public final void m100763X4(final List<IdentityAccountTakeOverInput> atoInputs, final String context, final Function7<? super String, ? super hk1, ? super ak1, ? super String, ? super IdentityVerifyOTPAuthenticationSuccessResponse.Profile, ? super IdentityVerifyOTPAuthenticationSuccessResponse.LoyaltyMembershipInfo, ? super MigrationIdentifiers, Unit> onSuccess, final InterfaceC74590v tracking) {
        String value = this.numberInputState.getValue();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m233s3(this.verifyOTPMutationViewModel, new IdentityVerifyOTPAuthenticationSubmitMutation(this.contextInput, companion.m146518b(this.identityClientContextInput), new IdentityVerifyOTPAuthenticationRequestInput(atoInputs, companion.m146519c(this.email), null, companion.m146519c(this.scenario), null, null, value, null, null, null, companion.m146519c(context.length() == 0 ? null : context), 948, null)), null, new Function1() { // from class: i82.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100731Y4(this.f128405d, atoInputs, context, onSuccess, tracking, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: Y3 */
    public final void m100764Y3(@NotNull Function0<Unit> verifySms, @NotNull Function0<Unit> verifyEmail) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        LoginPrimaryButton loginPrimaryButton2;
        LoginPrimaryButton.Action action2;
        Intrinsics.checkNotNullParameter(verifySms, "verifySms");
        Intrinsics.checkNotNullParameter(verifyEmail, "verifyEmail");
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton = this.response.getContinueButton();
        IdentityVerifyEmailOTPAction identityVerifyEmailOTPAction = null;
        if (((continueButton == null || (loginPrimaryButton2 = continueButton.getLoginPrimaryButton()) == null || (action2 = loginPrimaryButton2.getAction()) == null) ? null : action2.getIdentityVerifySMSOTPAction()) != null) {
            verifySms.invoke();
            return;
        }
        IdentityAuthenticateByOTPFormResponse.ContinueButton continueButton2 = this.response.getContinueButton();
        if (continueButton2 != null && (loginPrimaryButton = continueButton2.getLoginPrimaryButton()) != null && (action = loginPrimaryButton.getAction()) != null) {
            identityVerifyEmailOTPAction = action.getIdentityVerifyEmailOTPAction();
        }
        if (identityVerifyEmailOTPAction != null) {
            verifyEmail.invoke();
        }
    }

    @NotNull
    /* renamed from: Z3 */
    public final InterfaceC5625s0<Boolean> m100765Z3() {
        return this.alternativeOTPButtonState;
    }

    @NotNull
    /* renamed from: a4 */
    public final InterfaceC53449i1<IdentityButtonsSheet.Button> m100766a4() {
        return this.bottomSheetButtonLoadingState;
    }

    /* renamed from: a5 */
    public final void m100767a5(Function7<? super String, ? super hk1, ? super ak1, ? super String, ? super IdentityVerifyOTPAuthenticationSuccessResponse.Profile, ? super IdentityVerifyOTPAuthenticationSuccessResponse.LoyaltyMembershipInfo, ? super MigrationIdentifiers, Unit> onSuccess, InterfaceC74590v tracking) {
        String str = this.otpContext;
        if (str.length() == 0) {
            str = this.querySMSContext;
        }
        m100763X4(this.verifySmsOtpVerifiedAtoList, str, onSuccess, tracking);
    }

    /* renamed from: b4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: b5 */
    public final void m100769b5() {
        this.errorCodeState.setValue("");
    }

    @NotNull
    /* renamed from: c4 */
    public final InterfaceC5625s0<UiBanner> m100770c4() {
        return this.errorBannerState;
    }

    /* renamed from: c5 */
    public final void m100771c5() {
        this._showResendButton.setValue(Boolean.TRUE);
        this.countDownTimer = null;
    }

    @NotNull
    /* renamed from: d4 */
    public final InterfaceC53449i1<String> m100772d4() {
        return this.errorCodeState;
    }

    /* renamed from: d5 */
    public final void m100773d5(C68056c c68056c) {
        this.countDownTimer = c68056c;
    }

    @NotNull
    /* renamed from: e4 */
    public final InterfaceC5625s0<Pair<Function0<Unit>, Throwable>> m100774e4() {
        return this.errorScreenState;
    }

    /* renamed from: e5 */
    public final void m100775e5(IdentitySendEmailOTPAction action) {
        List<Object> listM71917u;
        List<IdentitySendEmailOTPAction.AccountTakeOverWidget> listM68898a = action.m68898a();
        if (listM68898a == null || (listM71917u = C24332a.m71917u(listM68898a)) == null) {
            return;
        }
        C24332a.m71899c(this.emailOtpBottomSheetDefaultAtoList, listM71917u);
    }

    @NotNull
    /* renamed from: f4 */
    public final InterfaceC53449i1<String> m100776f4() {
        return this.numberInputState;
    }

    /* renamed from: f5 */
    public final void m100777f5(@NotNull List<IdentityAccountTakeOverInput> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C24332a.m71898b(this.emailOtpBottomSheetVerifiedAtoList, list);
    }

    @NotNull
    /* renamed from: g4 */
    public final InterfaceC5625s0<Boolean> m100778g4() {
        return this.otherWaysSignInButtonState;
    }

    /* renamed from: g5 */
    public final void m100779g5(int timer) {
        this._resendWithDescriptionTextState.setValue(C41405k.m130407J(C33847a.m100606o(this.response), this.placeHolderText, String.valueOf(timer), false, 4, null));
    }

    @NotNull
    /* renamed from: h4, reason: from getter */
    public final String getPlaceHolderText() {
        return this.placeHolderText;
    }

    /* renamed from: h5 */
    public final void m100781h5(IdentityResendCodeButton identitySecondaryButton) {
        IdentityResendCodeButton.Action action;
        IdentityResendEmailOTPAction identityResendEmailOTPAction;
        List<IdentityResendEmailOTPAction.AccountTakeOverWidget> listM83725a;
        List<Object> listM71909m;
        IdentityResendCodeButton.Action action2;
        IdentityResendSMSOTPAction identityResendSMSOTPAction;
        List<IdentityResendSMSOTPAction.AccountTakeOverWidget> listM84018a;
        List<Object> listM71913q;
        if (identitySecondaryButton != null && (action2 = identitySecondaryButton.getAction()) != null && (identityResendSMSOTPAction = action2.getIdentityResendSMSOTPAction()) != null && (listM84018a = identityResendSMSOTPAction.m84018a()) != null && (listM71913q = C24332a.m71913q(listM84018a)) != null) {
            C24332a.m71899c(this.resendSmsOtpDefaultAtoList, listM71913q);
            return;
        }
        if (identitySecondaryButton == null || (action = identitySecondaryButton.getAction()) == null || (identityResendEmailOTPAction = action.getIdentityResendEmailOTPAction()) == null || (listM83725a = identityResendEmailOTPAction.m83725a()) == null || (listM71909m = C24332a.m71909m(listM83725a)) == null) {
            return;
        }
        C24332a.m71899c(this.resendEmailOtpDefaultAtoList, listM71909m);
    }

    @NotNull
    /* renamed from: i4 */
    public final InterfaceC5625s0<Boolean> m100782i4() {
        return this.resendButtonEnableState;
    }

    /* renamed from: i5 */
    public final void m100783i5(@NotNull final List<IdentityAccountTakeOverInput> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        m100762X3(new Function0() { // from class: i82.q0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100733j5(this.f128411d, list);
            }
        }, new Function0() { // from class: i82.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100734k5(this.f128417d, list);
            }
        });
    }

    @NotNull
    /* renamed from: j4 */
    public final InterfaceC5625s0<String> m100784j4() {
        return this.resendButtonTextState;
    }

    @NotNull
    /* renamed from: k4 */
    public final List<Object> m100785k4() {
        return this.resendEmailOtpDefaultAtoList;
    }

    @NotNull
    /* renamed from: l4 */
    public final List<Object> m100786l4() {
        return this.resendSmsOtpDefaultAtoList;
    }

    /* renamed from: l5 */
    public final void m100787l5(@NotNull d73 scenario) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        this.scenario = scenario;
    }

    @NotNull
    /* renamed from: m4 */
    public final InterfaceC5625s0<String> m100788m4() {
        return this.resendWithDescriptionTextState;
    }

    /* renamed from: m5 */
    public final void m100789m5(IdentitySendSMSOTPAction action) {
        List<Object> listM71918v;
        List<IdentitySendSMSOTPAction.AccountTakeOverWidget> listM84458a = action.m84458a();
        if (listM84458a == null || (listM71918v = C24332a.m71918v(listM84458a)) == null) {
            return;
        }
        C24332a.m71899c(this.smsOtpBottomSheetDefaultAtoList, listM71918v);
    }

    @NotNull
    /* renamed from: n4 */
    public final InterfaceC5625s0<Boolean> m100790n4() {
        return this.showLoading;
    }

    /* renamed from: n5 */
    public final void m100791n5(@NotNull List<IdentityAccountTakeOverInput> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C24332a.m71898b(this.smsOtpBottomSheetVerifiedAtoList, list);
    }

    @NotNull
    /* renamed from: o4 */
    public final InterfaceC5625s0<Boolean> m100792o4() {
        return this.showResendButton;
    }

    /* renamed from: o5 */
    public final void m100793o5(IdentityAuthenticateByOTPFormResponse.ContinueButton identityPrimaryButton) {
        LoginPrimaryButton loginPrimaryButton;
        LoginPrimaryButton.Action action;
        IdentityVerifyEmailOTPAction identityVerifyEmailOTPAction;
        List<IdentityVerifyEmailOTPAction.AccountTakeOverWidget> listM83767a;
        List<Object> listM71906j;
        LoginPrimaryButton loginPrimaryButton2;
        LoginPrimaryButton.Action action2;
        IdentityVerifySMSOTPAction identityVerifySMSOTPAction;
        List<IdentityVerifySMSOTPAction.AccountTakeOverWidget> listM84223a;
        List<Object> listM71908l;
        if (identityPrimaryButton != null && (loginPrimaryButton2 = identityPrimaryButton.getLoginPrimaryButton()) != null && (action2 = loginPrimaryButton2.getAction()) != null && (identityVerifySMSOTPAction = action2.getIdentityVerifySMSOTPAction()) != null && (listM84223a = identityVerifySMSOTPAction.m84223a()) != null && (listM71908l = C24332a.m71908l(listM84223a)) != null) {
            C24332a.m71899c(this.verifySmsOtpDefaultAtoList, listM71908l);
            return;
        }
        if (identityPrimaryButton == null || (loginPrimaryButton = identityPrimaryButton.getLoginPrimaryButton()) == null || (action = loginPrimaryButton.getAction()) == null || (identityVerifyEmailOTPAction = action.getIdentityVerifyEmailOTPAction()) == null || (listM83767a = identityVerifyEmailOTPAction.m83767a()) == null || (listM71906j = C24332a.m71906j(listM83767a)) == null) {
            return;
        }
        C24332a.m71899c(this.verifyEmailOtpDefaultAtoList, listM71906j);
    }

    @NotNull
    /* renamed from: p4 */
    public final InterfaceC5625s0<Boolean> m100794p4() {
        return this.textInputEnabledState;
    }

    /* renamed from: p5 */
    public final void m100795p5(@NotNull final List<IdentityAccountTakeOverInput> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        m100764Y3(new Function0() { // from class: i82.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100735q5(this.f128396d, list);
            }
        }, new Function0() { // from class: i82.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100736r5(this.f128402d, list);
            }
        });
    }

    @NotNull
    /* renamed from: q4 */
    public final InterfaceC5625s0<Boolean> m100796q4() {
        return this.usePasswordInsteadText;
    }

    @NotNull
    /* renamed from: r4 */
    public final List<Object> m100797r4() {
        return this.verifyEmailOtpDefaultAtoList;
    }

    @NotNull
    /* renamed from: s4 */
    public final List<Object> m100798s4() {
        return this.verifySmsOtpDefaultAtoList;
    }

    /* renamed from: s5 */
    public final void m100799s5(int maxTimer, @NotNull Function1<? super Integer, Unit> onTick, @NotNull Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (this.countDownTimer == null) {
            a aVar = new a(maxTimer, onTick, onFinish, C4089e1.m18680a(this), this.dispatcher);
            this.countDownTimer = aVar;
            aVar.m213589d();
            Unit unit = Unit.f159932a;
        }
    }

    public final void setEmail(String email) {
        this.email = email;
    }

    /* renamed from: t4 */
    public final void m100800t4(@NotNull Context context, @NotNull final IdentitySendEmailOTPAction action, final InterfaceC29132d smsOTPNavigationActionHandler, final InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        m100775e5(action);
        AbstractC29130b.m86703r3(this, this.emailOtpBottomSheetDefaultAtoList, context, new Function1() { // from class: i82.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100740u4(this.f128261d, action, tracking, smsOTPNavigationActionHandler, (List) obj);
            }
        }, null, 8, null);
    }

    /* renamed from: u5 */
    public final void m100801u5() {
        if (this.countDownTimer == null) {
            this._resendButtonEnableState.setValue(Boolean.FALSE);
            b bVar = new b(this.maxTimerSecond, C4089e1.m18680a(this), this.dispatcher);
            this.countDownTimer = bVar;
            bVar.m213589d();
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: v5 */
    public final void m100802v5(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.errorCodeState.setValue(value);
    }

    /* renamed from: w4 */
    public final void m100803w4(@NotNull Context context, @NotNull final IdentitySendSMSOTPAction action, final InterfaceC29132d smsOTPNavigationActionHandler, final InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        m100789m5(action);
        AbstractC29130b.m86703r3(this, this.smsOtpBottomSheetDefaultAtoList, context, new Function1() { // from class: i82.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33882l1.m100745x4(this.f128268d, action, tracking, smsOTPNavigationActionHandler, (List) obj);
            }
        }, null, 8, null);
    }

    /* renamed from: w5 */
    public final void m100804w5(final List<? extends Object> list) {
        m100764Y3(new Function0() { // from class: i82.w0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100746x5(this.f128437d, list);
            }
        }, new Function0() { // from class: i82.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100749y5(this.f128207d, list);
            }
        });
    }

    /* renamed from: z4 */
    public final void m100805z4(AbstractC76863d.Success<IdentityResendOTPAuthenticateSubmitMutation.Data> result, InterfaceC74590v tracking) {
        IdentityResendOTPAuthenticationFailureResponse identityResendOTPAuthenticationFailureResponse;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        List<? extends Object> listM71904h;
        List<IdentityResendOTPAuthenticationFailureResponse.Analytic> listM68530b;
        IdentityResendOTPAuthenticationFailureResponse.Analytic analytic;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;
        IdentityResendOTPAuthenticationSuccessResponse identityResendOTPAuthenticationSuccessResponse;
        List<IdentityResendOTPAuthenticationSuccessResponse.Analytic> listM68764b;
        IdentityResendOTPAuthenticationSuccessResponse.Analytic analytic2;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent2;
        List<? extends Object> listM71905i;
        IdentityResendOTPAuthenticateSubmitMutation.IdentityResendOTPAuthenticateSubmit identityResendOTPAuthenticateSubmit = result.mo240752a().getIdentityResendOTPAuthenticateSubmit();
        if (identityResendOTPAuthenticateSubmit != null && (identityResendOTPAuthenticationSuccessResponse = identityResendOTPAuthenticateSubmit.getIdentityResendOTPAuthenticationSuccessResponse()) != null) {
            String resendOTPContext = identityResendOTPAuthenticationSuccessResponse.getResendOTPContext();
            if (resendOTPContext != null) {
                this.otpContext = resendOTPContext;
            }
            List<IdentityResendOTPAuthenticationSuccessResponse.AccountTakeOverWidget> listM68763a = identityResendOTPAuthenticationSuccessResponse.m68763a();
            if (listM68763a != null && (listM71905i = C24332a.m71905i(listM68763a)) != null) {
                m100806z5(listM71905i);
            }
            if (tracking != null && (listM68764b = identityResendOTPAuthenticationSuccessResponse.m68764b()) != null && (analytic2 = (IdentityResendOTPAuthenticationSuccessResponse.Analytic) CollectionsKt.m123365x0(listM68764b, 0)) != null && (identityAnalyticsOutcomeEvent2 = analytic2.getIdentityAnalyticsOutcomeEvent()) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEvent2, tracking);
            }
            C9286i1.m36446f(this.telemetry, "LoginTelemetry.VerifyEmailSmsOtpResendMutation");
            return;
        }
        IdentityResendOTPAuthenticateSubmitMutation.IdentityResendOTPAuthenticateSubmit identityResendOTPAuthenticateSubmit2 = result.mo240752a().getIdentityResendOTPAuthenticateSubmit();
        if (identityResendOTPAuthenticateSubmit2 != null && (identityResendOTPAuthenticationFailureResponse = identityResendOTPAuthenticateSubmit2.getIdentityResendOTPAuthenticationFailureResponse()) != null) {
            if (tracking != null && (listM68530b = identityResendOTPAuthenticationFailureResponse.m68530b()) != null && (analytic = (IdentityResendOTPAuthenticationFailureResponse.Analytic) CollectionsKt.m123365x0(listM68530b, 0)) != null && (identityAnalyticsOutcomeEvent = analytic.getIdentityAnalyticsOutcomeEvent()) != null) {
                C9318y0.m36582b(identityAnalyticsOutcomeEvent, tracking);
            }
            List<IdentityResendOTPAuthenticationFailureResponse.AccountTakeOverWidget> listM68529a = identityResendOTPAuthenticationFailureResponse.m68529a();
            if (listM68529a != null && (listM71904h = C24332a.m71904h(listM68529a)) != null) {
                m100806z5(listM71904h);
            }
            InterfaceC5597e0<UiBanner> interfaceC5597e0 = this._errorBannerState;
            IdentityResendOTPAuthenticationFailureResponse.Banner banner = identityResendOTPAuthenticationFailureResponse.getBanner();
            interfaceC5597e0.setValue((banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) ? null : summary.getUiBanner());
        }
        C9286i1.m36445e(this.telemetry, "LoginTelemetry.VerifyEmailSmsOtpResendMutation", null, 2, null);
    }

    /* renamed from: z5 */
    public final void m100806z5(final List<? extends Object> list) {
        m100762X3(new Function0() { // from class: i82.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100694A5(this.f128216d, list);
            }
        }, new Function0() { // from class: i82.f1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C33882l1.m100697B5(this.f128252d, list);
            }
        });
    }
}

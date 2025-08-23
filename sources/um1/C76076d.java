package um1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import be.ApplyCouponMutation;
import be.CouponRedemptionQuery;
import be.RemoveCouponMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.NetworkExceptions;
import com.p063eg.shareduicomponents.checkout.common.AppliedCouponNotAvailableEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import de.AppliedCouponCard;
import de.CouponRedemption;
import de.CouponRedemptionView;
import de.CouponSignal;
import de.FallBack;
import du3.C23268a;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37238i1;
import jm1.C37252m;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.C37281v0;
import jm1.C37282v1;
import jm1.C37285w1;
import jm1.EnumC37216d;
import jm1.EnumC37258n1;
import jm1.NewMessageModuleData;
import jm1.ServerSideSignalPayload;
import jm1.UpdateSignalPayload;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.CheckoutSessionInfoInput;
import md0.CouponIdentifierInput;
import md0.UISignalPayloadSharedInput;
import md0.UISignalSummaryInput;
import md0.qw0;
import md0.xx1;
import md0.z50;
import org.jetbrains.annotations.NotNull;
import p737xe.UISignalPayloadSharedType;
import p737xe.UISignalSharedType;
import p737xe.UISignalSummary;
import qm1.C62647a;
import qm1.C62648b;
import re.EgdsTextInputField;
import rm1.CouponSheetContentState;
import rm1.CouponViewState;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import vm1.CouponSessionInput;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CouponViewModel.kt */
@Metadata(m122959d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JK\u0010\u0017\u001a\u00020\u00112\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010$\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010\u001fJE\u0010-\u001a\u00020\u00112\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00192\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00192\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103JS\u00107\u001a\u00020\u00112\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u00106\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u00108JS\u00109\u001a\u00020\u00112\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u00106\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0011H\u0000¢\u0006\u0004\b:\u0010\u001fJ\u000f\u0010;\u001a\u00020\u0011H\u0000¢\u0006\u0004\b;\u0010\u001fJW\u0010?\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010<\u001a\u00020\n2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0015H\u0000¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020A0\u0014H\u0000¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00112\u0006\u0010#\u001a\u00020DH\u0000¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u00020\u00112\b\u0010G\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bH\u0010IJK\u0010J\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010<\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\bJ\u0010KJQ\u0010M\u001a\u00020\u00112\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\"0\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010<\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0011H\u0000¢\u0006\u0004\bO\u0010\u001fJ\u000f\u0010P\u001a\u00020\u0011H\u0000¢\u0006\u0004\bP\u0010\u001fJ\u000f\u0010Q\u001a\u00020\u0011H\u0000¢\u0006\u0004\bQ\u0010\u001fJ\u000f\u0010R\u001a\u00020\u0011H\u0000¢\u0006\u0004\bR\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020i0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR \u0010r\u001a\b\u0012\u0004\u0012\u00020i0m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020s0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010kR \u0010x\u001a\b\u0012\u0004\u0012\u00020s0m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bv\u0010o\u001a\u0004\bw\u0010qR0\u0010\u0080\u0001\u001a\u0004\u0018\u00010\"2\b\u0010y\u001a\u0004\u0018\u00010\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR&\u0010\u0084\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u0001\u0012\u0004\u0012\u00020\u00110\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010\u0087\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u0001\u0012\u0004\u0012\u00020\u00110\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0083\u0001R\u0019\u0010\u008a\u0001\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00110\u00158\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0083\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, m122960d2 = {"Lum1/d;", "Landroidx/lifecycle/d1;", "Lqm1/a;", "applyCouponUseCase", "Lqm1/b;", "removeCouponUseCase", "<init>", "(Lqm1/a;Lqm1/b;)V", "Ltz2/u;", "telemetryProvider", "", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Luz2/d$a;", "Lbe/c$b;", "result", "", "S3", "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;Luz2/d$a;)V", "Luz2/d;", "Lkotlin/Function1;", "onSuccess", "T3", "(Luz2/d;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;)V", "", "Lde/f$f;", "signals", "K3", "(Ljava/util/List;)V", "V3", "()V", "Lbe/a$a;", "applyCoupon", "Lmd0/y50;", "coupon", "H3", "(Lbe/a$a;Lmd0/y50;)V", "W3", "Lde/f$e;", "couponRedemptionMutationSignal", "Lde/c0$a;", "couponFallBack", "Lbe/a$f;", "couponApplyMutationSignal", "I3", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lxe/r2;", "uiSignalSharedType", "Ljm1/v1;", "F3", "(Lxe/r2;)Ljm1/v1;", "Luz2/d$c;", "Lbe/a$e;", "appliedCoupon", "O3", "(Luz2/d$c;Lkotlin/jvm/functions/Function1;Lmd0/y50;Ljava/lang/String;Ltz2/u;Lmd0/xx1;)V", "P3", "L3", "Y3", "sessionToken", "", "toggleLoadingSpinnerVisibility", "U3", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/u;Lmd0/xx1;Lkotlin/jvm/functions/Function1;)V", "Lbe/b$c;", "N3", "(Luz2/d;)V", "Lde/n$e;", "c4", "(Lde/n$e;)V", "value", "R3", "(Ljava/lang/String;)V", "Q3", "(Lmd0/y50;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/u;Lmd0/xx1;)V", "coupons", "y3", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/u;Lmd0/xx1;)V", "A3", "z3", "Z3", "M3", "d", "Lqm1/a;", "e", "Lqm1/b;", "Lvj0/d;", PhoneLaunchActivity.TAG, "Lvj0/d;", "signalProvider", "g", "Ljava/lang/String;", "couponInputFieldErrorMessage", "h", "couponErrorBannerMessage", "i", "couponCodeInputValue", "Lde/c0;", "j", "Lde/c0;", "removeCouponFallbackError", "k", "applyCouponFallbackError", "Law3/e0;", "Lrm1/a;", "l", "Law3/e0;", "_couponSheetContentState", "Law3/s0;", "m", "Law3/s0;", "D3", "()Law3/s0;", "couponSheetContentState", "Lrm1/b;", "n", "_viewState", "o", "G3", "viewState", "<set-?>", "p", "Ln0/i1;", "C3", "()Lmd0/y50;", "X3", "(Lmd0/y50;)V", "appliedCouponDetails", "Lde/a;", "q", "Lkotlin/jvm/functions/Function1;", "updateAppliedCouponCardState", "Lde/n;", "r", "updateCouponSheetDataState", "s", "Z", "isNewInModuleErrorEnabled", "t", "E3", "()Lkotlin/jvm/functions/Function1;", "enableNewInModuleError", "", "u", "J", "moduleUpdateStartTime", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: um1.d */
/* loaded from: classes18.dex */
public final class C76076d extends AbstractC4086d1 {

    /* renamed from: v */
    public static final int f308403v = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C62647a applyCouponUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C62648b removeCouponUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public String couponInputFieldErrorMessage;

    /* renamed from: h, reason: from kotlin metadata */
    public String couponErrorBannerMessage;

    /* renamed from: i, reason: from kotlin metadata */
    public String couponCodeInputValue;

    /* renamed from: j, reason: from kotlin metadata */
    public FallBack removeCouponFallbackError;

    /* renamed from: k, reason: from kotlin metadata */
    public FallBack applyCouponFallbackError;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CouponSheetContentState> _couponSheetContentState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CouponSheetContentState> couponSheetContentState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CouponViewState> _viewState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CouponViewState> viewState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 appliedCouponDetails;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Function1<AppliedCouponCard, Unit> updateAppliedCouponCardState;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function1<CouponRedemptionView, Unit> updateCouponSheetDataState;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isNewInModuleErrorEnabled;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> enableNewInModuleError;

    /* renamed from: u, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* compiled from: CouponViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: um1.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f308422a;

        static {
            int[] iArr = new int[z50.values().length];
            try {
                iArr[z50.f207436h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z50.f207435g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f308422a = iArr;
        }
    }

    /* compiled from: CouponViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.viewmodel.CouponViewModel$applyCoupon$1", m123675f = "CouponViewModel.kt", m123676l = {412}, m123677m = "invokeSuspend")
    /* renamed from: um1.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f308423d;

        /* renamed from: f */
        public final /* synthetic */ List<CouponIdentifierInput> f308425f;

        /* renamed from: g */
        public final /* synthetic */ String f308426g;

        /* renamed from: h */
        public final /* synthetic */ String f308427h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f308428i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f308429j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f308430k;

        /* compiled from: CouponViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: um1.d$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C76076d f308431d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74589u f308432e;

            /* renamed from: f */
            public final /* synthetic */ String f308433f;

            /* renamed from: g */
            public final /* synthetic */ xx1 f308434g;

            /* renamed from: h */
            public final /* synthetic */ List<CouponIdentifierInput> f308435h;

            /* renamed from: i */
            public final /* synthetic */ Function1<String, Unit> f308436i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C76076d c76076d, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, List<CouponIdentifierInput> list, Function1<? super String, Unit> function1) {
                this.f308431d = c76076d;
                this.f308432e = interfaceC74589u;
                this.f308433f = str;
                this.f308434g = xx1Var;
                this.f308435h = list;
                this.f308436i = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ApplyCouponMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object value;
                Object value2;
                List listM123527n;
                InterfaceC5597e0 interfaceC5597e0 = this.f308431d._viewState;
                do {
                    value = interfaceC5597e0.getValue();
                } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b((CouponViewState) value, null, null, false, false, false, 27, null)));
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    C37256n c37256n = C37256n.f143137a;
                    InterfaceC74589u interfaceC74589u = this.f308432e;
                    AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
                    List<EGError> listM240754c = error.m240754c();
                    if (listM240754c != null) {
                        List<EGError> list = listM240754c;
                        listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            listM123527n.add(((EGError) it.next()).getMessage());
                        }
                    } else {
                        listM123527n = C41063f.m123527n();
                    }
                    List list2 = listM123527n;
                    String message = error.getThrowable().getMessage();
                    if (message == null) {
                        message = "unknown_error";
                    }
                    C37256n.m111425c(c37256n, interfaceC74589u, new ModuleUpdateFailureEvent("coupon_module", "apply_coupon", null, this.f308433f, this.f308434g, list2, message, null, 132, null), null, 4, null);
                    C76076d c76076d = this.f308431d;
                    ApplyCouponMutation.Data data = (ApplyCouponMutation.Data) error.mo240752a();
                    c76076d.m238163H3(data != null ? data.getApplyCoupon() : null, (CouponIdentifierInput) CollectionsKt.m123361v0(this.f308435h));
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    InterfaceC5597e0 interfaceC5597e02 = this.f308431d._viewState;
                    do {
                        value2 = interfaceC5597e02.getValue();
                    } while (!interfaceC5597e02.compareAndSet(value2, CouponViewState.m206015b((CouponViewState) value2, null, null, true, false, false, 27, null)));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f308431d.m238169O3((AbstractC76863d.Success) abstractC76863d, this.f308436i, (CouponIdentifierInput) CollectionsKt.m123361v0(this.f308435h), this.f308433f, this.f308432e, this.f308434g);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<CouponIdentifierInput> list, String str, String str2, InterfaceC74589u interfaceC74589u, xx1 xx1Var, Function1<? super String, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f308425f = list;
            this.f308426g = str;
            this.f308427h = str2;
            this.f308428i = interfaceC74589u;
            this.f308429j = xx1Var;
            this.f308430k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76076d.this.new b(this.f308425f, this.f308426g, this.f308427h, this.f308428i, this.f308429j, this.f308430k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f308423d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC76863d<ApplyCouponMutation.Data>> interfaceC5604iM194967a = C76076d.this.applyCouponUseCase.m194967a(new CouponSessionInput(this.f308425f, new CheckoutSessionInfoInput(this.f308426g, this.f308427h)));
                a aVar = new a(C76076d.this, this.f308428i, this.f308426g, this.f308429j, this.f308425f, this.f308430k);
                this.f308423d = 1;
                if (interfaceC5604iM194967a.collect(aVar, this) == objM68194g) {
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

    /* compiled from: CouponViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.coupon.presentation.viewmodel.CouponViewModel$removeAppliedCoupon$1$1", m123675f = "CouponViewModel.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: um1.d$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f308437d;

        /* renamed from: f */
        public final /* synthetic */ CouponIdentifierInput f308439f;

        /* renamed from: g */
        public final /* synthetic */ String f308440g;

        /* renamed from: h */
        public final /* synthetic */ String f308441h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f308442i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74589u f308443j;

        /* renamed from: k */
        public final /* synthetic */ xx1 f308444k;

        /* renamed from: l */
        public final /* synthetic */ Function1<String, Unit> f308445l;

        /* compiled from: CouponViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: um1.d$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Boolean, Unit> f308446d;

            /* renamed from: e */
            public final /* synthetic */ C76076d f308447e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74589u f308448f;

            /* renamed from: g */
            public final /* synthetic */ String f308449g;

            /* renamed from: h */
            public final /* synthetic */ xx1 f308450h;

            /* renamed from: i */
            public final /* synthetic */ Function1<String, Unit> f308451i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, C76076d c76076d, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1<? super String, Unit> function12) {
                this.f308446d = function1;
                this.f308447e = c76076d;
                this.f308448f = interfaceC74589u;
                this.f308449g = str;
                this.f308450h = xx1Var;
                this.f308451i = function12;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<RemoveCouponMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f308446d.invoke(Boxing.m123669a(false));
                    this.f308447e.m238173S3(this.f308448f, this.f308449g, this.f308450h, (AbstractC76863d.Error) abstractC76863d);
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f308447e.m238174T3(abstractC76863d, this.f308448f, this.f308449g, this.f308450h, this.f308451i);
                    this.f308446d.invoke(Boxing.m123669a(false));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(CouponIdentifierInput couponIdentifierInput, String str, String str2, Function1<? super Boolean, Unit> function1, InterfaceC74589u interfaceC74589u, xx1 xx1Var, Function1<? super String, Unit> function12, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f308439f = couponIdentifierInput;
            this.f308440g = str;
            this.f308441h = str2;
            this.f308442i = function1;
            this.f308443j = interfaceC74589u;
            this.f308444k = xx1Var;
            this.f308445l = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C76076d.this.new c(this.f308439f, this.f308440g, this.f308441h, this.f308442i, this.f308443j, this.f308444k, this.f308445l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f308437d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC76863d<RemoveCouponMutation.Data>> interfaceC5604iM194968a = C76076d.this.removeCouponUseCase.m194968a(new CouponSessionInput(C41062e.m123518e(this.f308439f), new CheckoutSessionInfoInput(this.f308440g, this.f308441h)));
                a aVar = new a(this.f308442i, C76076d.this, this.f308443j, this.f308440g, this.f308444k, this.f308445l);
                this.f308437d = 1;
                if (interfaceC5604iM194968a.collect(aVar, this) == objM68194g) {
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

    public C76076d(@NotNull C62647a applyCouponUseCase, @NotNull C62648b removeCouponUseCase) {
        Intrinsics.checkNotNullParameter(applyCouponUseCase, "applyCouponUseCase");
        Intrinsics.checkNotNullParameter(removeCouponUseCase, "removeCouponUseCase");
        this.applyCouponUseCase = applyCouponUseCase;
        this.removeCouponUseCase = removeCouponUseCase;
        this.signalProvider = C33416e.f126056a.m99023f();
        InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0M25784a = C5629u0.m25784a(new CouponSheetContentState(null, null, null, null, false, 31, null));
        this._couponSheetContentState = interfaceC5597e0M25784a;
        this.couponSheetContentState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<CouponViewState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new CouponViewState(null, null, false, false, false, 31, null));
        this._viewState = interfaceC5597e0M25784a2;
        this.viewState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.appliedCouponDetails = C53513x2.m167685f(null, null, 2, null);
        this.updateAppliedCouponCardState = new Function1() { // from class: um1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76076d.m238145a4(this.f308400d, (AppliedCouponCard) obj);
            }
        };
        this.updateCouponSheetDataState = new Function1() { // from class: um1.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76076d.m238146b4(this.f308401d, (CouponRedemptionView) obj);
            }
        };
        this.enableNewInModuleError = new Function1() { // from class: um1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C76076d.m238143B3(this.f308402d, ((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: B3 */
    public static final Unit m238143B3(C76076d c76076d, boolean z14) {
        c76076d.isNewInModuleErrorEnabled = z14;
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J3 */
    public static /* synthetic */ void m238144J3(C76076d c76076d, List list, List list2, List list3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = null;
        }
        if ((i14 & 2) != 0) {
            list2 = null;
        }
        if ((i14 & 4) != 0) {
            list3 = null;
        }
        c76076d.m238164I3(list, list2, list3);
    }

    /* renamed from: a4 */
    public static final Unit m238145a4(C76076d c76076d, AppliedCouponCard appliedCouponCard) {
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = c76076d._viewState;
        while (true) {
            CouponViewState value = interfaceC5597e0.getValue();
            AppliedCouponCard appliedCouponCard2 = appliedCouponCard;
            if (interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, appliedCouponCard2, null, false, false, false, 30, null))) {
                return Unit.f159932a;
            }
            appliedCouponCard = appliedCouponCard2;
        }
    }

    /* renamed from: b4 */
    public static final Unit m238146b4(C76076d c76076d, CouponRedemptionView couponRedemptionView) {
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = c76076d._viewState;
        while (true) {
            CouponViewState value = interfaceC5597e0.getValue();
            CouponRedemptionView couponRedemptionView2 = couponRedemptionView;
            if (interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, couponRedemptionView2, false, false, false, 29, null))) {
                return Unit.f159932a;
            }
            couponRedemptionView = couponRedemptionView2;
        }
    }

    /* renamed from: A3 */
    public final void m238157A3() {
        CouponSheetContentState value;
        InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0 = this._couponSheetContentState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponSheetContentState.m206008b(value, null, null, null, null, false, 30, null)));
        if (this.isNewInModuleErrorEnabled) {
            m238177W3();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C3 */
    public final CouponIdentifierInput m238158C3() {
        return (CouponIdentifierInput) this.appliedCouponDetails.getValue();
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<CouponSheetContentState> m238159D3() {
        return this.couponSheetContentState;
    }

    @NotNull
    /* renamed from: E3 */
    public final Function1<Boolean, Unit> m238160E3() {
        return this.enableNewInModuleError;
    }

    /* renamed from: F3 */
    public final C37282v1 m238161F3(UISignalSharedType uiSignalSharedType) {
        String reasonUrn;
        UISignalPayloadSharedType.SignalDetail signalDetail;
        UISignalSummary uISignalSummary;
        UISignalPayloadSharedType.SignalDetail signalDetail2;
        UISignalSummary uISignalSummary2;
        UISignalPayloadSharedType.SignalDetail signalDetail3;
        UISignalSummary uISignalSummary3;
        String signalUrn = uiSignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalUrn();
        String publisherModule = uiSignalSharedType.getPayload().getUISignalPayloadSharedType().getPublisherModule();
        String signalUrn2 = uiSignalSharedType.getPayload().getUISignalPayloadSharedType().getSignalUrn();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<UISignalPayloadSharedType.SignalDetail> listM260702c = uiSignalSharedType.getPayload().getUISignalPayloadSharedType().m260702c();
        String summary = null;
        AbstractC46506w0.Present presentM146518b = companion.m146518b((listM260702c == null || (signalDetail3 = (UISignalPayloadSharedType.SignalDetail) CollectionsKt.firstOrNull(listM260702c)) == null || (uISignalSummary3 = signalDetail3.getUISignalSummary()) == null) ? null : uISignalSummary3.getDescription());
        List<UISignalPayloadSharedType.SignalDetail> listM260702c2 = uiSignalSharedType.getPayload().getUISignalPayloadSharedType().m260702c();
        if (listM260702c2 != null && (signalDetail2 = (UISignalPayloadSharedType.SignalDetail) CollectionsKt.firstOrNull(listM260702c2)) != null && (uISignalSummary2 = signalDetail2.getUISignalSummary()) != null) {
            summary = uISignalSummary2.getSummary();
        }
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(summary);
        List<UISignalPayloadSharedType.SignalDetail> listM260702c3 = uiSignalSharedType.getPayload().getUISignalPayloadSharedType().m260702c();
        if (listM260702c3 == null || (signalDetail = (UISignalPayloadSharedType.SignalDetail) CollectionsKt.firstOrNull(listM260702c3)) == null || (uISignalSummary = signalDetail.getUISignalSummary()) == null || (reasonUrn = uISignalSummary.getReasonUrn()) == null) {
            reasonUrn = "";
        }
        return new C37282v1(signalUrn, new UISignalPayloadSharedInput(publisherModule, companion.m146518b(C41062e.m123518e(new UISignalSummaryInput(presentM146518b, reasonUrn, companion.m146517a(), presentM146518b2))), signalUrn2));
    }

    @NotNull
    /* renamed from: G3 */
    public final InterfaceC5625s0<CouponViewState> m238162G3() {
        return this.viewState;
    }

    /* renamed from: H3 */
    public final void m238163H3(ApplyCouponMutation.ApplyCoupon applyCoupon, CouponIdentifierInput coupon) {
        String message;
        ApplyCouponMutation.CouponErrorBanner couponErrorBanner;
        String message2;
        String message3;
        ApplyCouponMutation.CouponErrorBanner couponErrorBanner2;
        String message4;
        if (this.isNewInModuleErrorEnabled) {
            m238144J3(this, null, null, applyCoupon != null ? applyCoupon.m27921d() : null, 3, null);
            InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0 = this._couponSheetContentState;
            interfaceC5597e0.mo25601h(CouponSheetContentState.m206008b(interfaceC5597e0.getValue(), null, null, null, null, true, 15, null));
            return;
        }
        int i14 = a.f308422a[coupon.getType().ordinal()];
        if (i14 == 1) {
            InterfaceC5597e0<CouponSheetContentState> interfaceC5597e02 = this._couponSheetContentState;
            CouponSheetContentState value = interfaceC5597e02.getValue();
            if (applyCoupon == null || (couponErrorBanner = applyCoupon.getCouponErrorBanner()) == null || (message2 = couponErrorBanner.getMessage()) == null) {
                FallBack fallBack = this.applyCouponFallbackError;
                message = fallBack != null ? fallBack.getMessage() : null;
            } else {
                message = message2;
            }
            interfaceC5597e02.mo25601h(CouponSheetContentState.m206008b(value, null, message, null, null, false, 29, null));
            return;
        }
        if (i14 != 2) {
            return;
        }
        InterfaceC5597e0<CouponSheetContentState> interfaceC5597e03 = this._couponSheetContentState;
        CouponSheetContentState value2 = interfaceC5597e03.getValue();
        if (applyCoupon == null || (couponErrorBanner2 = applyCoupon.getCouponErrorBanner()) == null || (message4 = couponErrorBanner2.getMessage()) == null) {
            FallBack fallBack2 = this.applyCouponFallbackError;
            message3 = fallBack2 != null ? fallBack2.getMessage() : null;
        } else {
            message3 = message4;
        }
        interfaceC5597e03.mo25601h(CouponSheetContentState.m206008b(value2, message3, null, null, null, true, 14, null));
    }

    /* renamed from: I3 */
    public final void m238164I3(List<CouponRedemption.ServerSignal> couponRedemptionMutationSignal, List<FallBack.ServerSignal> couponFallBack, List<ApplyCouponMutation.ServerSignal> couponApplyMutationSignal) {
        if (couponRedemptionMutationSignal != null) {
            Iterator<T> it = couponRedemptionMutationSignal.iterator();
            while (it.hasNext()) {
                this.signalProvider.publish(m238161F3(((CouponRedemption.ServerSignal) it.next()).getUISignalSharedType()));
            }
            return;
        }
        if (couponFallBack != null) {
            Iterator<T> it4 = couponFallBack.iterator();
            while (it4.hasNext()) {
                this.signalProvider.publish(m238161F3(((FallBack.ServerSignal) it4.next()).getUISignalSharedType()));
            }
            return;
        }
        if (couponApplyMutationSignal != null) {
            Iterator<T> it5 = couponApplyMutationSignal.iterator();
            while (it5.hasNext()) {
                this.signalProvider.publish(m238161F3(((ApplyCouponMutation.ServerSignal) it5.next()).getUISignalSharedType()));
            }
        }
    }

    /* renamed from: K3 */
    public final void m238165K3(List<CouponRedemption.Signal> signals) {
        for (CouponRedemption.Signal signal : signals) {
            if (C37285w1.m111468a(signal.getCouponSignal().getSignal()) == EnumC37216d.f143036v) {
                String refId = "";
                String refId2 = "";
                for (CouponSignal.DomainInfoList domainInfoList : signal.getCouponSignal().m63698a()) {
                    String name = domainInfoList.getName();
                    if (Intrinsics.m123810e(name, "moduleName")) {
                        refId = domainInfoList.getRefId();
                    } else if (Intrinsics.m123810e(name, "displayMessage")) {
                        refId2 = domainInfoList.getRefId();
                    }
                }
                this.signalProvider.publish(new C37276t1(refId, new ServerSideSignalPayload(EnumC37216d.f143036v, C41076s.m123584f(TuplesKt.m122991a("optionalModuleMessage", refId2)))));
            }
        }
    }

    /* renamed from: L3 */
    public final void m238166L3() {
        CouponViewState value;
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = this._viewState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, null, false, false, false, 23, null)));
        m238176V3();
    }

    /* renamed from: M3 */
    public final void m238167M3() {
        CouponViewState value;
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = this._viewState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, null, false, false, false, 15, null)));
    }

    /* renamed from: N3 */
    public final void m238168N3(@NotNull AbstractC76863d<CouponRedemptionQuery.Data> result) {
        CouponViewState value;
        CouponRedemptionView couponRedemptionView;
        CouponRedemptionView.AccountCoupons accountCoupons;
        CouponRedemptionView couponRedemptionView2;
        CouponRedemptionView.CodeEntry codeEntry;
        CouponRedemptionView couponRedemptionView3;
        CouponRedemptionView.CodeEntry codeEntry2;
        CouponRedemptionView.CouponCodeInput couponCodeInput;
        EgdsTextInputField egdsTextInputField;
        CouponRedemptionView couponRedemptionView4;
        AppliedCouponCard appliedCouponCard;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            InterfaceC5597e0<CouponViewState> interfaceC5597e0 = this._viewState;
            do {
                value = interfaceC5597e0.getValue();
            } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, null, false, false, false, 15, null)));
            CouponRedemption couponRedemption = ((CouponRedemptionQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getCouponRedemption().getCouponRedemption();
            CouponRedemption.AppliedCoupon appliedCoupon = couponRedemption.getAppliedCoupon();
            if (appliedCoupon != null && (appliedCouponCard = appliedCoupon.getAppliedCouponCard()) != null) {
                this.updateAppliedCouponCardState.invoke(appliedCouponCard);
            }
            CouponRedemption.Dialog dialog = couponRedemption.getDialog();
            if (dialog != null && (couponRedemptionView4 = dialog.getCouponRedemptionView()) != null) {
                this.updateCouponSheetDataState.invoke(couponRedemptionView4);
            }
            for (CouponRedemption.FallBack fallBack : couponRedemption.m63611d()) {
                if (fallBack.getFallBack().getOperation() == qw0.f198675h) {
                    this.removeCouponFallbackError = fallBack.getFallBack();
                } else if (fallBack.getFallBack().getOperation() == qw0.f198674g) {
                    this.applyCouponFallbackError = fallBack.getFallBack();
                }
            }
            CouponRedemption.Dialog dialog2 = couponRedemption.getDialog();
            String noCouponSelectedMessage = null;
            this.couponCodeInputValue = (dialog2 == null || (couponRedemptionView3 = dialog2.getCouponRedemptionView()) == null || (codeEntry2 = couponRedemptionView3.getCodeEntry()) == null || (couponCodeInput = codeEntry2.getCouponCodeInput()) == null || (egdsTextInputField = couponCodeInput.getEgdsTextInputField()) == null) ? null : egdsTextInputField.getValue();
            InterfaceC5597e0<CouponSheetContentState> interfaceC5597e02 = this._couponSheetContentState;
            interfaceC5597e02.mo25601h(CouponSheetContentState.m206008b(interfaceC5597e02.getValue(), null, null, null, this.couponCodeInputValue, false, 23, null));
            CouponRedemption.Dialog dialog3 = couponRedemption.getDialog();
            this.couponInputFieldErrorMessage = (dialog3 == null || (couponRedemptionView2 = dialog3.getCouponRedemptionView()) == null || (codeEntry = couponRedemptionView2.getCodeEntry()) == null) ? null : codeEntry.getNoCouponCodeEnteredMessage();
            CouponRedemption.Dialog dialog4 = couponRedemption.getDialog();
            if (dialog4 != null && (couponRedemptionView = dialog4.getCouponRedemptionView()) != null && (accountCoupons = couponRedemptionView.getAccountCoupons()) != null) {
                noCouponSelectedMessage = accountCoupons.getNoCouponSelectedMessage();
            }
            this.couponErrorBannerMessage = noCouponSelectedMessage;
        }
    }

    /* renamed from: O3 */
    public final void m238169O3(AbstractC76863d.Success<ApplyCouponMutation.Data> result, Function1<? super String, Unit> onSuccess, CouponIdentifierInput appliedCoupon, String sessionId, InterfaceC74589u telemetryProvider, xx1 lineOfBusiness) {
        CouponViewState value;
        ApplyCouponMutation.ApplyCoupon applyCoupon;
        this.moduleUpdateStartTime = System.currentTimeMillis();
        ApplyCouponMutation.Data dataMo240752a = result.mo240752a();
        if (((dataMo240752a == null || (applyCoupon = dataMo240752a.getApplyCoupon()) == null) ? null : applyCoupon.getCouponErrorBanner()) == null) {
            m238170P3(result, onSuccess, appliedCoupon, sessionId, telemetryProvider, lineOfBusiness);
            return;
        }
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = this._viewState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, null, false, true, false, 23, null)));
        ApplyCouponMutation.Data dataMo240752a2 = result.mo240752a();
        m238163H3(dataMo240752a2 != null ? dataMo240752a2.getApplyCoupon() : null, appliedCoupon);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* renamed from: P3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m238170P3(uz2.AbstractC76863d.Success<be.ApplyCouponMutation.Data> r14, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r15, md0.CouponIdentifierInput r16, java.lang.String r17, tz2.InterfaceC74589u r18, md0.xx1 r19) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: um1.C76076d.m238170P3(uz2.d$c, kotlin.jvm.functions.Function1, md0.y50, java.lang.String, tz2.u, md0.xx1):void");
    }

    /* renamed from: Q3 */
    public final void m238171Q3(@NotNull CouponIdentifierInput coupon, @NotNull String sessionId, @NotNull String sessionToken, @NotNull Function1<? super String, Unit> onSuccess, @NotNull InterfaceC74589u telemetryProvider, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(coupon, "coupon");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        if (this.isNewInModuleErrorEnabled) {
            m238177W3();
        }
        int i14 = a.f308422a[coupon.getType().ordinal()];
        if (i14 == 1) {
            if (this._couponSheetContentState.getValue().getSelectedCoupon() != null) {
                m238182y3(C41062e.m123518e(coupon), sessionId, sessionToken, onSuccess, telemetryProvider, lineOfBusiness);
                return;
            } else {
                InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0 = this._couponSheetContentState;
                interfaceC5597e0.mo25601h(CouponSheetContentState.m206008b(interfaceC5597e0.getValue(), null, this.couponErrorBannerMessage, null, null, false, 29, null));
                return;
            }
        }
        if (i14 != 2) {
            return;
        }
        String couponCodeInputValue = this._couponSheetContentState.getValue().getCouponCodeInputValue();
        if (couponCodeInputValue != null && !StringsKt.m130339n0(couponCodeInputValue)) {
            m238182y3(C41062e.m123518e(coupon), sessionId, sessionToken, onSuccess, telemetryProvider, lineOfBusiness);
        } else {
            InterfaceC5597e0<CouponSheetContentState> interfaceC5597e02 = this._couponSheetContentState;
            interfaceC5597e02.mo25601h(CouponSheetContentState.m206008b(interfaceC5597e02.getValue(), this.couponInputFieldErrorMessage, null, null, null, false, 14, null));
        }
    }

    /* renamed from: R3 */
    public final void m238172R3(String value) {
        InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0 = this._couponSheetContentState;
        interfaceC5597e0.mo25601h(CouponSheetContentState.m206008b(interfaceC5597e0.getValue(), null, null, null, value, false, 23, null));
    }

    /* renamed from: S3 */
    public final void m238173S3(InterfaceC74589u telemetryProvider, String sessionId, xx1 lineOfBusiness, AbstractC76863d.Error<RemoveCouponMutation.Data> result) {
        C37256n c37256n = C37256n.f143137a;
        List<EGError> listM240754c = result.m240754c();
        if (listM240754c == null) {
            listM240754c = C41063f.m123527n();
        }
        List<EGError> list = listM240754c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((EGError) it.next()).getMessage());
        }
        String message = result.getThrowable().getMessage();
        if (message == null) {
            message = "unknown_error";
        }
        C37256n.m111425c(c37256n, telemetryProvider, new ModuleUpdateFailureEvent("coupon_module", "remove_coupon", null, sessionId, lineOfBusiness, arrayList, message, null, 132, null), null, 4, null);
        if (Intrinsics.m123810e(result.getThrowable().getClass().getSimpleName(), NetworkExceptions.APOLLO_NO_NETWORK_EXCEPTION)) {
            this.signalProvider.publish(new C37281v0("coupon_module", new UpdateSignalPayload(null, EnumC37258n1.f143139d, NetworkExceptions.APOLLO_NO_NETWORK_EXCEPTION, result.getThrowable(), null, "Uninitialized", 17, null)));
            return;
        }
        FallBack fallBack = this.removeCouponFallbackError;
        if (fallBack != null) {
            this.signalProvider.publish(new C37276t1("coupon_module", new ServerSideSignalPayload(C37285w1.m111468a(((FallBack.Signal) CollectionsKt.m123361v0(fallBack.m63594e())).getCouponSignal().getSignal()), C41076s.m123584f(TuplesKt.m122991a("optionalModuleMessage", fallBack.getMessage())))));
        }
    }

    /* renamed from: T3 */
    public final void m238174T3(AbstractC76863d<RemoveCouponMutation.Data> result, InterfaceC74589u telemetryProvider, String sessionId, xx1 lineOfBusiness, Function1<? super String, Unit> onSuccess) {
        RemoveCouponMutation.RemoveCoupon removeCoupon;
        CouponRedemption couponRedemption;
        List<CouponRedemption.Signal> listM63613f;
        RemoveCouponMutation.RemoveCoupon removeCoupon2;
        CouponRedemption couponRedemption2;
        RemoveCouponMutation.RemoveCoupon removeCoupon3;
        CouponRedemption couponRedemption3;
        List<CouponRedemption.Signal> listM63613f2;
        RemoveCouponMutation.RemoveCoupon removeCoupon4;
        CouponRedemption couponRedemption4;
        String toastMessage;
        RemoveCouponMutation.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a == null || (removeCoupon2 = dataMo240752a.getRemoveCoupon()) == null || (couponRedemption2 = removeCoupon2.getCouponRedemption()) == null || !couponRedemption2.getSuccess()) {
            RemoveCouponMutation.Data dataMo240752a2 = result.mo240752a();
            if (dataMo240752a2 == null || (removeCoupon = dataMo240752a2.getRemoveCoupon()) == null || (couponRedemption = removeCoupon.getCouponRedemption()) == null || (listM63613f = couponRedemption.m63613f()) == null) {
                return;
            }
            m238165K3(listM63613f);
            return;
        }
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("coupon_module", "remove_coupon", null, sessionId, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 68, null));
        RemoveCouponMutation.Data dataMo240752a3 = result.mo240752a();
        if (dataMo240752a3 != null && (removeCoupon4 = dataMo240752a3.getRemoveCoupon()) != null && (couponRedemption4 = removeCoupon4.getCouponRedemption()) != null && (toastMessage = couponRedemption4.getToastMessage()) != null) {
            onSuccess.invoke(toastMessage);
        }
        this.updateAppliedCouponCardState.invoke(null);
        RemoveCouponMutation.Data dataMo240752a4 = result.mo240752a();
        if (dataMo240752a4 == null || (removeCoupon3 = dataMo240752a4.getRemoveCoupon()) == null || (couponRedemption3 = removeCoupon3.getCouponRedemption()) == null || (listM63613f2 = couponRedemption3.m63613f()) == null) {
            return;
        }
        Iterator<T> it = listM63613f2.iterator();
        while (it.hasNext()) {
            this.signalProvider.publish(new C37276t1("coupon_module", new ServerSideSignalPayload(C37285w1.m111468a(((CouponRedemption.Signal) it.next()).getCouponSignal().getSignal()), null, 2, null)));
        }
    }

    /* renamed from: U3 */
    public final void m238175U3(@NotNull String sessionId, @NotNull String sessionToken, @NotNull Function1<? super Boolean, Unit> toggleLoadingSpinnerVisibility, @NotNull InterfaceC74589u telemetryProvider, @NotNull xx1 lineOfBusiness, @NotNull Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(toggleLoadingSpinnerVisibility, "toggleLoadingSpinnerVisibility");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.moduleUpdateStartTime = System.currentTimeMillis();
        CouponIdentifierInput couponIdentifierInputM238158C3 = m238158C3();
        if (couponIdentifierInputM238158C3 != null) {
            this.signalProvider.publish(new C37252m("coupon_module", null, 2, null));
            if (C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(couponIdentifierInputM238158C3, sessionId, sessionToken, toggleLoadingSpinnerVisibility, telemetryProvider, lineOfBusiness, onSuccess, null), 3, null) != null) {
                return;
            }
        }
        C37256n.m111425c(C37256n.f143137a, telemetryProvider, new AppliedCouponNotAvailableEvent("coupon_module", "remove_coupon", null, sessionId, lineOfBusiness, 4, null), null, 4, null);
        Unit unit = Unit.f159932a;
    }

    /* renamed from: V3 */
    public final void m238176V3() {
        this._couponSheetContentState.mo25601h(new CouponSheetContentState(null, null, null, this.couponCodeInputValue, false, 23, null));
        if (this.isNewInModuleErrorEnabled) {
            m238177W3();
        }
    }

    /* renamed from: W3 */
    public final void m238177W3() {
        this.signalProvider.publish(new C37238i1("coupon_module", new NewMessageModuleData(true)));
    }

    /* renamed from: X3 */
    public final void m238178X3(CouponIdentifierInput couponIdentifierInput) {
        this.appliedCouponDetails.setValue(couponIdentifierInput);
    }

    /* renamed from: Y3 */
    public final void m238179Y3() {
        CouponViewState value;
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = this._viewState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, null, false, true, false, 23, null)));
    }

    /* renamed from: Z3 */
    public final void m238180Z3() {
        CouponViewState value;
        InterfaceC5597e0<CouponViewState> interfaceC5597e0 = this._viewState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponViewState.m206015b(value, null, null, false, false, true, 15, null)));
    }

    /* renamed from: c4 */
    public final void m238181c4(@NotNull CouponRedemptionView.Coupon coupon) {
        Intrinsics.checkNotNullParameter(coupon, "coupon");
        InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0 = this._couponSheetContentState;
        interfaceC5597e0.mo25601h(CouponSheetContentState.m206008b(interfaceC5597e0.getValue(), null, null, coupon, null, false, 25, null));
    }

    /* renamed from: y3 */
    public final void m238182y3(@NotNull List<CouponIdentifierInput> coupons, @NotNull String sessionId, @NotNull String sessionToken, @NotNull Function1<? super String, Unit> onSuccess, @NotNull InterfaceC74589u telemetryProvider, @NotNull xx1 lineOfBusiness) {
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(coupons, sessionId, sessionToken, telemetryProvider, lineOfBusiness, onSuccess, null), 3, null);
    }

    /* renamed from: z3 */
    public final void m238183z3() {
        CouponSheetContentState value;
        InterfaceC5597e0<CouponSheetContentState> interfaceC5597e0 = this._couponSheetContentState;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, CouponSheetContentState.m206008b(value, null, null, null, null, false, 29, null)));
        if (this.isNewInModuleErrorEnabled) {
            m238177W3();
        }
    }
}

package gn1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import cn1.C8399a;
import cn1.C8400b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import dn1.GiftCardSheetContentState;
import dn1.GiftCardSheetData;
import dn1.GiftCardSheetErrorBannerState;
import dn1.GiftCardSheetUIState;
import du3.C23268a;
import ge.EgdsToast;
import hn1.C32426e;
import hz2.C33416e;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import jm1.C37238i1;
import jm1.C37256n;
import jm1.C37259o;
import jm1.C37270r1;
import jm1.C37273s1;
import jm1.C37276t1;
import jm1.C37281v0;
import jm1.C37282v1;
import jm1.C37285w1;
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
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ApplyPaymentMethodRequestInput;
import md0.PaymentMethodAttributeInput;
import md0.PaymentMethodInput;
import md0.RemovePaymentMethodRequestInput;
import md0.UISignalPayloadSharedInput;
import md0.UISignalSummaryInput;
import md0.aq2;
import md0.gq2;
import md0.hq2;
import md0.io2;
import md0.iq2;
import md0.jo2;
import md0.jq2;
import md0.kq2;
import md0.mp2;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p737xe.MessageContent;
import p737xe.PaymentAction;
import p737xe.PaymentSheet;
import p737xe.Signals;
import p737xe.UISignalPayloadSharedType;
import p737xe.UISignalSharedType;
import p737xe.UISignalSummary;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import ve.ApplyPaymentMethodMutation;
import ve.RemovePaymentMethodMutation;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: GiftCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jy\u0010%\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&Jo\u0010'\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001c2\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(JA\u0010*\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180)2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-JS\u00100\u001a\u00020\f2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b0\u00101J7\u00103\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.022\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b3\u00104JE\u00108\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\b2\u0006\u00105\u001a\u00020\b2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u001e2\u0006\u00107\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010-J\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010-J\u0017\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010B\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010JJ3\u0010O\u001a\u00020\f2\u0006\u0010K\u001a\u00020\b2\u0006\u0010M\u001a\u00020L2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\f0\u001cH\u0000¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u0004\u0018\u00010!2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\bQ\u0010RJ5\u0010S\u001a\u00020\f2\u0006\u0010\t\u001a\u00020@2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001c2\u0006\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0004\bS\u0010TJg\u0010V\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010U\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\bV\u0010WJa\u0010Y\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010U\u001a\u00020\b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001c2\u0014\b\u0002\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\fH\u0000¢\u0006\u0004\b[\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\b0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\"\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR;\u0010}\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010nR#\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020~0p8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010r\u001a\u0005\b\u0082\u0001\u0010tR+\u0010\u008a\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u008e\u0001\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u0085\u0001\u001a\u0006\b\u008c\u0001\u0010\u0087\u0001\"\u0006\b\u008d\u0001\u0010\u0089\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R4\u0010\u0098\u0001\u001a\u0017\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\f0\u0093\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R+\u0010 \u0001\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u001c8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R.\u0010¤\u0001\u001a\u0011\u0012\u0007\u0012\u0005\u0018\u00010¡\u0001\u0012\u0004\u0012\u00020\f0\u001c8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u009d\u0001\u001a\u0006\b£\u0001\u0010\u009f\u0001R2\u0010§\u0001\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0093\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¥\u0001\u0010\u0095\u0001\u001a\u0006\b¦\u0001\u0010\u0097\u0001R%\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001¨\u0006\u00ad\u0001"}, m122960d2 = {"Lgn1/h;", "Landroidx/lifecycle/d1;", "Lcn1/a;", "applyGiftCardUseCase", "Lcn1/b;", "removeGiftCardUseCase", "<init>", "(Lcn1/a;Lcn1/b;)V", "", "action", "", "isPaypalTnlEnabled", "", "S3", "(Ljava/lang/String;Z)V", "isConflictSheetTnlEnabled", "V3", "", "G3", "()Ljava/util/Map;", "Lmd0/xx1;", "lineOfBusinessDomain", "sessionId", "Luz2/d$c;", "Lve/a$d;", "result", "Lkotlin/Function0;", "onRefreshGiftCardModule", "Lkotlin/Function1;", "onShowToast", "", "Lmd0/jp2;", "paymentMethodAttributeInput", "Ldn1/c;", "giftCardSheetData", "Ltz2/u;", "telemetryProvider", "a4", "(Lmd0/xx1;Ljava/lang/String;Luz2/d$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ldn1/c;ZLtz2/u;)V", "P3", "(Luz2/d$c;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Ltz2/u;)V", "Luz2/d$a;", "Z3", "(Lmd0/xx1;Ljava/lang/String;Luz2/d$a;Ldn1/c;Ltz2/u;)V", "f4", "()V", "Lve/c$c;", "egResult", "O3", "(Luz2/d$c;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Lmd0/xx1;Ltz2/u;)V", "Luz2/d;", "c4", "(Ljava/lang/String;Lmd0/xx1;Luz2/d;Ltz2/u;)V", "type", "errors", "reason", "X3", "(Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ltz2/u;)V", "g4", "e4", "Lxe/e2;", "signal", "W3", "(Lxe/e2;)V", "Lxe/l;", "paymentAction", "Q3", "(Lxe/l;)V", "Lxe/r2;", "uiSignalSharedType", "Ljm1/v1;", "J3", "(Lxe/r2;)Ljm1/v1;", "R3", "(Z)V", "showOnAction", "Lxe/o1;", "data", "actionHandler", "m4", "(Ljava/lang/String;Lxe/o1;Lkotlin/jvm/functions/Function1;)V", "E3", "(Ljava/lang/String;)Ldn1/c;", "L3", "(Lxe/l;Lkotlin/jvm/functions/Function1;Z)V", "sessionToken", "Y3", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lmd0/xx1;ZLtz2/u;)V", "toggleLoadingSpinnerState", "b4", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/xx1;ZLtz2/u;)V", "i4", "d", "Lcn1/a;", "e", "Lcn1/b;", "Lvj0/d;", PhoneLaunchActivity.TAG, "Lvj0/d;", "signalProvider", "Ljava/util/Stack;", "g", "Ljava/util/Stack;", "giftCardSheetIdBackstack", "h", "Ljava/util/Map;", "giftCardSheetMap", "Law3/e0;", "Ldn1/e;", "i", "Law3/e0;", "_giftCardSheetDataState", "Law3/s0;", "j", "Law3/s0;", "F3", "()Law3/s0;", "giftCardSheetDataFlow", "<set-?>", "k", "Ln0/i1;", "getAppliedGiftCardDetail", "()Ljava/util/List;", "j4", "(Ljava/util/List;)V", "appliedGiftCardDetail", "Ldn1/b;", "l", "_giftCardSheetContentState", "m", "D3", "giftCardSheetContentState", "n", "Ljava/lang/String;", "getErrorBannerFallbackHeading$checkout_productionRelease", "()Ljava/lang/String;", "k4", "(Ljava/lang/String;)V", "errorBannerFallbackHeading", "o", "getErrorBannerFallbackMessage$checkout_productionRelease", "l4", "errorBannerFallbackMessage", "", "p", "J", "moduleUpdateStartTime", "Lkotlin/Function2;", "q", "Lkotlin/jvm/functions/Function2;", "K3", "()Lkotlin/jvm/functions/Function2;", "updateErrorMessage", "r", "Z", "isNewInModuleErrorEnabled", "s", "Lkotlin/jvm/functions/Function1;", "C3", "()Lkotlin/jvm/functions/Function1;", "enableNewInModuleError", "Ldn1/d;", "t", "getUpdateSheetErrorBannerState$checkout_productionRelease", "updateSheetErrorBannerState", "u", "H3", "onValueChange", Defaults.ABLY_VERSION_PARAM, "Lkotlin/jvm/functions/Function0;", "I3", "()Lkotlin/jvm/functions/Function0;", "resetAllInputStates", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gn1.h */
/* loaded from: classes18.dex */
public final class C30407h extends AbstractC4086d1 {

    /* renamed from: w */
    public static final int f113715w = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C8399a applyGiftCardUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C8400b removeGiftCardUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Stack<String> giftCardSheetIdBackstack;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, GiftCardSheetData> giftCardSheetMap;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<GiftCardSheetUIState> _giftCardSheetDataState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<GiftCardSheetUIState> giftCardSheetDataFlow;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 appliedGiftCardDetail;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<GiftCardSheetContentState> _giftCardSheetContentState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<GiftCardSheetContentState> giftCardSheetContentState;

    /* renamed from: n, reason: from kotlin metadata */
    public String errorBannerFallbackHeading;

    /* renamed from: o, reason: from kotlin metadata */
    public String errorBannerFallbackMessage;

    /* renamed from: p, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> updateErrorMessage;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isNewInModuleErrorEnabled;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> enableNewInModuleError;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Function1<GiftCardSheetErrorBannerState, Unit> updateSheetErrorBannerState;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> onValueChange;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resetAllInputStates;

    /* compiled from: GiftCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.viewmodel.GiftCardViewModel$onApplyGiftCard$1", m123675f = "GiftCardViewModel.kt", m123676l = {295}, m123677m = "invokeSuspend")
    /* renamed from: gn1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f113735d;

        /* renamed from: f */
        public final /* synthetic */ List<PaymentMethodAttributeInput> f113737f;

        /* renamed from: g */
        public final /* synthetic */ String f113738g;

        /* renamed from: h */
        public final /* synthetic */ String f113739h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f113740i;

        /* renamed from: j */
        public final /* synthetic */ GiftCardSheetData f113741j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74589u f113742k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f113743l;

        /* renamed from: m */
        public final /* synthetic */ Function1<String, Unit> f113744m;

        /* renamed from: n */
        public final /* synthetic */ boolean f113745n;

        /* compiled from: GiftCardViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gn1.h$a$a, reason: collision with other inner class name */
        public static final class C89728a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C30407h f113746d;

            /* renamed from: e */
            public final /* synthetic */ xx1 f113747e;

            /* renamed from: f */
            public final /* synthetic */ String f113748f;

            /* renamed from: g */
            public final /* synthetic */ GiftCardSheetData f113749g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74589u f113750h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f113751i;

            /* renamed from: j */
            public final /* synthetic */ Function1<String, Unit> f113752j;

            /* renamed from: k */
            public final /* synthetic */ List<PaymentMethodAttributeInput> f113753k;

            /* renamed from: l */
            public final /* synthetic */ boolean f113754l;

            /* JADX WARN: Multi-variable type inference failed */
            public C89728a(C30407h c30407h, xx1 xx1Var, String str, GiftCardSheetData giftCardSheetData, InterfaceC74589u interfaceC74589u, Function0<Unit> function0, Function1<? super String, Unit> function1, List<PaymentMethodAttributeInput> list, boolean z14) {
                this.f113746d = c30407h;
                this.f113747e = xx1Var;
                this.f113748f = str;
                this.f113749g = giftCardSheetData;
                this.f113750h = interfaceC74589u;
                this.f113751i = function0;
                this.f113752j = function1;
                this.f113753k = list;
                this.f113754l = z14;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<ApplyPaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f113746d.m90822Z3(this.f113747e, this.f113748f, (AbstractC76863d.Error) abstractC76863d, this.f113749g, this.f113750h);
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f113746d.m90823a4(this.f113747e, this.f113748f, (AbstractC76863d.Success) abstractC76863d, this.f113751i, this.f113752j, this.f113753k, this.f113749g, this.f113754l, this.f113750h);
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<PaymentMethodAttributeInput> list, String str, String str2, xx1 xx1Var, GiftCardSheetData giftCardSheetData, InterfaceC74589u interfaceC74589u, Function0<Unit> function0, Function1<? super String, Unit> function1, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f113737f = list;
            this.f113738g = str;
            this.f113739h = str2;
            this.f113740i = xx1Var;
            this.f113741j = giftCardSheetData;
            this.f113742k = interfaceC74589u;
            this.f113743l = function0;
            this.f113744m = function1;
            this.f113745n = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30407h.this.new a(this.f113737f, this.f113738g, this.f113739h, this.f113740i, this.f113741j, this.f113742k, this.f113743l, this.f113744m, this.f113745n, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f113735d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC76863d<ApplyPaymentMethodMutation.Data>> interfaceC5604iM34301a = C30407h.this.applyGiftCardUseCase.m34301a(new ApplyPaymentMethodRequestInput(new PaymentMethodInput(AbstractC46506w0.INSTANCE.m146518b(this.f113737f), mp2.f195870k), this.f113738g, this.f113739h));
                C89728a c89728a = new C89728a(C30407h.this, this.f113740i, this.f113738g, this.f113741j, this.f113742k, this.f113743l, this.f113744m, this.f113737f, this.f113745n);
                this.f113735d = 1;
                if (interfaceC5604iM34301a.collect(c89728a, this) == objM68194g) {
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

    /* compiled from: GiftCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.viewmodel.GiftCardViewModel$onRemoveGiftCard$2", m123675f = "GiftCardViewModel.kt", m123676l = {474}, m123677m = "invokeSuspend")
    /* renamed from: gn1.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f113755d;

        /* renamed from: f */
        public final /* synthetic */ String f113757f;

        /* renamed from: g */
        public final /* synthetic */ String f113758g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f113759h;

        /* renamed from: i */
        public final /* synthetic */ xx1 f113760i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74589u f113761j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f113762k;

        /* renamed from: l */
        public final /* synthetic */ boolean f113763l;

        /* compiled from: GiftCardViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gn1.h$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Boolean, Unit> f113764d;

            /* renamed from: e */
            public final /* synthetic */ C30407h f113765e;

            /* renamed from: f */
            public final /* synthetic */ String f113766f;

            /* renamed from: g */
            public final /* synthetic */ xx1 f113767g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74589u f113768h;

            /* renamed from: i */
            public final /* synthetic */ Function1<String, Unit> f113769i;

            /* renamed from: j */
            public final /* synthetic */ boolean f113770j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, C30407h c30407h, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Function1<? super String, Unit> function12, boolean z14) {
                this.f113764d = function1;
                this.f113765e = c30407h;
                this.f113766f = str;
                this.f113767g = xx1Var;
                this.f113768h = interfaceC74589u;
                this.f113769i = function12;
                this.f113770j = z14;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<RemovePaymentMethodMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                RemovePaymentMethodMutation.RemovePaymentMethod removePaymentMethod;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f113764d.invoke(Boxing.m123669a(false));
                    this.f113765e.m90825c4(this.f113766f, this.f113767g, abstractC76863d, this.f113768h);
                } else if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    RemovePaymentMethodMutation.Data data = (RemovePaymentMethodMutation.Data) success.mo240752a();
                    List<RemovePaymentMethodMutation.Action> listM243798a = (data == null || (removePaymentMethod = data.getRemovePaymentMethod()) == null) ? null : removePaymentMethod.m243798a();
                    List<RemovePaymentMethodMutation.Action> list = listM243798a;
                    if (list == null || list.isEmpty()) {
                        this.f113765e.m90825c4(this.f113766f, this.f113767g, abstractC76863d, this.f113768h);
                        this.f113764d.invoke(Boxing.m123669a(false));
                    } else {
                        List<RemovePaymentMethodMutation.Action> list2 = listM243798a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                PaymentAction.OnPaymentShowErrorMessageAction onPaymentShowErrorMessageAction = ((RemovePaymentMethodMutation.Action) it.next()).getPaymentAction().getOnPaymentShowErrorMessageAction();
                                if ((onPaymentShowErrorMessageAction != null ? onPaymentShowErrorMessageAction.getError() : null) != null) {
                                    this.f113765e.m90825c4(this.f113766f, this.f113767g, abstractC76863d, this.f113768h);
                                    break;
                                }
                            }
                        }
                        this.f113765e.m90813O3(success, this.f113769i, this.f113770j, this.f113766f, this.f113767g, this.f113768h);
                        this.f113764d.invoke(Boxing.m123669a(false));
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, String str2, Function1<? super Boolean, Unit> function1, xx1 xx1Var, InterfaceC74589u interfaceC74589u, Function1<? super String, Unit> function12, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f113757f = str;
            this.f113758g = str2;
            this.f113759h = function1;
            this.f113760i = xx1Var;
            this.f113761j = interfaceC74589u;
            this.f113762k = function12;
            this.f113763l = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30407h.this.new b(this.f113757f, this.f113758g, this.f113759h, this.f113760i, this.f113761j, this.f113762k, this.f113763l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f113755d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC76863d<RemovePaymentMethodMutation.Data>> interfaceC5604iM34302a = C30407h.this.removeGiftCardUseCase.m34302a(new RemovePaymentMethodRequestInput(new PaymentMethodInput(null, mp2.f195870k, 1, null), this.f113757f, this.f113758g));
                a aVar = new a(this.f113759h, C30407h.this, this.f113757f, this.f113760i, this.f113761j, this.f113762k, this.f113763l);
                this.f113755d = 1;
                if (interfaceC5604iM34302a.collect(aVar, this) == objM68194g) {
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

    public C30407h(@NotNull C8399a applyGiftCardUseCase, @NotNull C8400b removeGiftCardUseCase) {
        Intrinsics.checkNotNullParameter(applyGiftCardUseCase, "applyGiftCardUseCase");
        Intrinsics.checkNotNullParameter(removeGiftCardUseCase, "removeGiftCardUseCase");
        this.applyGiftCardUseCase = applyGiftCardUseCase;
        this.removeGiftCardUseCase = removeGiftCardUseCase;
        this.signalProvider = C33416e.f126056a.m99023f();
        this.giftCardSheetIdBackstack = new Stack<>();
        this.giftCardSheetMap = new LinkedHashMap();
        InterfaceC5597e0<GiftCardSheetUIState> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._giftCardSheetDataState = interfaceC5597e0M25784a;
        this.giftCardSheetDataFlow = C5608k.m25678b(interfaceC5597e0M25784a);
        this.appliedGiftCardDetail = C53513x2.m167685f(null, null, 2, null);
        InterfaceC5597e0<GiftCardSheetContentState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new GiftCardSheetContentState(null, null, null, null, 15, null));
        this._giftCardSheetContentState = interfaceC5597e0M25784a2;
        this.giftCardSheetContentState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.updateErrorMessage = new Function2() { // from class: gn1.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C30407h.m90790n4(this.f113710d, (String) obj, (String) obj2);
            }
        };
        this.enableNewInModuleError = new Function1() { // from class: gn1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30407h.m90782B3(this.f113711d, ((Boolean) obj).booleanValue());
            }
        };
        this.updateSheetErrorBannerState = new Function1() { // from class: gn1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30407h.m90792o4(this.f113712d, (GiftCardSheetErrorBannerState) obj);
            }
        };
        this.onValueChange = new Function2() { // from class: gn1.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C30407h.m90788d4(this.f113713d, (String) obj, (String) obj2);
            }
        };
        this.resetAllInputStates = new Function0() { // from class: gn1.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30407h.m90789h4(this.f113714d);
            }
        };
    }

    /* renamed from: B3 */
    public static final Unit m90782B3(C30407h c30407h, boolean z14) {
        c30407h.isNewInModuleErrorEnabled = z14;
        return Unit.f159932a;
    }

    /* renamed from: J3 */
    private final C37282v1 m90783J3(UISignalSharedType uiSignalSharedType) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: M3 */
    public static /* synthetic */ void m90784M3(C30407h c30407h, PaymentAction paymentAction, Function1 function1, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = new Function1() { // from class: gn1.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C30407h.m90785N3((String) obj2);
                }
            };
        }
        c30407h.m90812L3(paymentAction, function1, z14);
    }

    /* renamed from: N3 */
    public static final Unit m90785N3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: T3 */
    public static /* synthetic */ void m90786T3(C30407h c30407h, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hq2.INSTANCE.m151198a().getName();
        }
        c30407h.m90817S3(str, z14);
    }

    /* renamed from: U3 */
    public static final Unit m90787U3(C30407h c30407h, String str) {
        GiftCardSheetData giftCardSheetDataM90806E3 = c30407h.m90806E3(str);
        if (giftCardSheetDataM90806E3 != null) {
            c30407h.giftCardSheetIdBackstack.push(str);
            c30407h._giftCardSheetDataState.mo25601h(new GiftCardSheetUIState(giftCardSheetDataM90806E3, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: d4 */
    public static final Unit m90788d4(C30407h c30407h, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map mapM123589B = C41077t.m123589B(c30407h._giftCardSheetContentState.getValue().m66721f());
        mapM123589B.put(key, value);
        InterfaceC5597e0<GiftCardSheetContentState> interfaceC5597e0 = c30407h._giftCardSheetContentState;
        interfaceC5597e0.mo25601h(GiftCardSheetContentState.m66716b(interfaceC5597e0.getValue(), null, mapM123589B, null, null, 13, null));
        return Unit.f159932a;
    }

    /* renamed from: h4 */
    public static final Unit m90789h4(C30407h c30407h) {
        InterfaceC5597e0<GiftCardSheetContentState> interfaceC5597e0 = c30407h._giftCardSheetContentState;
        interfaceC5597e0.mo25601h(GiftCardSheetContentState.m66716b(interfaceC5597e0.getValue(), c30407h.m90808G3(), c30407h.m90808G3(), null, null, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: n4 */
    public static final Unit m90790n4(C30407h c30407h, String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map mapM123589B = C41077t.m123589B(c30407h._giftCardSheetContentState.getValue().m66720e());
        if (str == null) {
            mapM123589B.remove(key);
        } else {
            mapM123589B.put(key, str);
        }
        InterfaceC5597e0<GiftCardSheetContentState> interfaceC5597e0 = c30407h._giftCardSheetContentState;
        interfaceC5597e0.mo25601h(GiftCardSheetContentState.m66716b(interfaceC5597e0.getValue(), mapM123589B, null, null, null, 14, null));
        return Unit.f159932a;
    }

    /* renamed from: o4 */
    public static final Unit m90792o4(C30407h c30407h, GiftCardSheetErrorBannerState giftCardSheetErrorBannerState) {
        InterfaceC5597e0<GiftCardSheetContentState> interfaceC5597e0 = c30407h._giftCardSheetContentState;
        interfaceC5597e0.mo25601h(GiftCardSheetContentState.m66716b(interfaceC5597e0.getValue(), null, null, null, giftCardSheetErrorBannerState, 7, null));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: C3 */
    public final Function1<Boolean, Unit> m90804C3() {
        return this.enableNewInModuleError;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<GiftCardSheetContentState> m90805D3() {
        return this.giftCardSheetContentState;
    }

    /* renamed from: E3 */
    public final GiftCardSheetData m90806E3(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.giftCardSheetMap.get(action);
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC5625s0<GiftCardSheetUIState> m90807F3() {
        return this.giftCardSheetDataFlow;
    }

    /* renamed from: G3 */
    public final Map<String, String> m90808G3() {
        return C41077t.m123595o(TuplesKt.m122991a("CARD_NUMBER", ""), TuplesKt.m122991a("PIN", ""));
    }

    @NotNull
    /* renamed from: H3 */
    public final Function2<String, String, Unit> m90809H3() {
        return this.onValueChange;
    }

    @NotNull
    /* renamed from: I3 */
    public final Function0<Unit> m90810I3() {
        return this.resetAllInputStates;
    }

    @NotNull
    /* renamed from: K3 */
    public final Function2<String, String, Unit> m90811K3() {
        return this.updateErrorMessage;
    }

    /* renamed from: L3 */
    public final void m90812L3(@NotNull PaymentAction action, @NotNull Function1<? super String, Unit> onShowToast, boolean isConflictSheetTnlEnabled) {
        PaymentAction.OnPaymentShowToastMessageAction onPaymentShowToastMessageAction;
        PaymentAction.Toast toast;
        EgdsToast egdsToast;
        String text;
        List<PaymentAction.Signal> listM260669b;
        PaymentAction.Error error;
        MessageContent messageContent;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        String str = action.get__typename();
        if (Intrinsics.m123810e(str, io2.INSTANCE.m151719a().getName()) || Intrinsics.m123810e(str, jo2.INSTANCE.m152258a().getName())) {
            m90816R3(isConflictSheetTnlEnabled);
            return;
        }
        if (Intrinsics.m123810e(str, hq2.INSTANCE.m151198a().getName())) {
            m90817S3(action.get__typename(), isConflictSheetTnlEnabled);
            return;
        }
        if (Intrinsics.m123810e(str, iq2.INSTANCE.m151743a().getName())) {
            GiftCardSheetData giftCardSheetDataM90806E3 = m90806E3(action.get__typename());
            if (giftCardSheetDataM90806E3 != null) {
                this.giftCardSheetIdBackstack.push(action.get__typename());
                this._giftCardSheetDataState.mo25601h(new GiftCardSheetUIState(giftCardSheetDataM90806E3, null));
                return;
            }
            return;
        }
        if (Intrinsics.m123810e(str, kq2.INSTANCE.m152848a().getName())) {
            m90818V3(action.get__typename(), isConflictSheetTnlEnabled);
            return;
        }
        if (Intrinsics.m123810e(str, gq2.INSTANCE.m150662a().getName())) {
            PaymentAction.OnPaymentShowErrorMessageAction onPaymentShowErrorMessageAction = action.getOnPaymentShowErrorMessageAction();
            if (onPaymentShowErrorMessageAction == null || (error = onPaymentShowErrorMessageAction.getError()) == null || (messageContent = error.getMessageContent()) == null) {
                return;
            }
            this.updateSheetErrorBannerState.invoke(new GiftCardSheetErrorBannerState(messageContent.getHeading(), messageContent.getMessage()));
            return;
        }
        if (!Intrinsics.m123810e(str, aq2.INSTANCE.m147404a().getName())) {
            if (!Intrinsics.m123810e(str, jq2.INSTANCE.m152286a().getName()) || (onPaymentShowToastMessageAction = action.getOnPaymentShowToastMessageAction()) == null || (toast = onPaymentShowToastMessageAction.getToast()) == null || (egdsToast = toast.getEgdsToast()) == null || (text = egdsToast.getText()) == null) {
                return;
            }
            onShowToast.invoke(text);
            return;
        }
        PaymentAction.OnPaymentPublishSignalAction onPaymentPublishSignalAction = action.getOnPaymentPublishSignalAction();
        if (onPaymentPublishSignalAction != null && (listM260669b = onPaymentPublishSignalAction.m260669b()) != null) {
            Iterator<T> it = listM260669b.iterator();
            while (it.hasNext()) {
                m90819W3(((PaymentAction.Signal) it.next()).getSignals());
            }
        }
        if (this.isNewInModuleErrorEnabled) {
            m90815Q3(action);
        }
    }

    /* renamed from: O3 */
    public final void m90813O3(AbstractC76863d.Success<RemovePaymentMethodMutation.Data> egResult, Function1<? super String, Unit> onShowToast, boolean isPaypalTnlEnabled, String sessionId, xx1 lineOfBusinessDomain, InterfaceC74589u telemetryProvider) {
        RemovePaymentMethodMutation.RemovePaymentMethod removePaymentMethod;
        List<RemovePaymentMethodMutation.Action> listM243798a;
        m90827f4();
        m90826e4();
        RemovePaymentMethodMutation.Data dataMo240752a = egResult.mo240752a();
        if (dataMo240752a != null && (removePaymentMethod = dataMo240752a.getRemovePaymentMethod()) != null && (listM243798a = removePaymentMethod.m243798a()) != null) {
            Iterator<T> it = listM243798a.iterator();
            while (it.hasNext()) {
                m90812L3(((RemovePaymentMethodMutation.Action) it.next()).getPaymentAction(), onShowToast, isPaypalTnlEnabled);
            }
        }
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("gift_card_module", "remove_gift_card", null, sessionId, lineOfBusinessDomain, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 68, null));
    }

    /* renamed from: P3 */
    public final void m90814P3(AbstractC76863d.Success<ApplyPaymentMethodMutation.Data> result, String sessionId, xx1 lineOfBusinessDomain, List<PaymentMethodAttributeInput> paymentMethodAttributeInput, Function1<? super String, Unit> onShowToast, boolean isConflictSheetTnlEnabled, Function0<Unit> onRefreshGiftCardModule, InterfaceC74589u telemetryProvider) {
        ApplyPaymentMethodMutation.ApplyPaymentMethod applyPaymentMethod;
        List<ApplyPaymentMethodMutation.Action> listM243777a;
        m90828g4();
        m90826e4();
        onRefreshGiftCardModule.invoke();
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("gift_card_module", "apply_gift_card", null, sessionId, lineOfBusinessDomain, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 68, null));
        m90830j4(paymentMethodAttributeInput);
        ApplyPaymentMethodMutation.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a != null && (applyPaymentMethod = dataMo240752a.getApplyPaymentMethod()) != null && (listM243777a = applyPaymentMethod.m243777a()) != null) {
            Iterator<T> it = listM243777a.iterator();
            while (it.hasNext()) {
                m90812L3(((ApplyPaymentMethodMutation.Action) it.next()).getPaymentAction(), onShowToast, isConflictSheetTnlEnabled);
            }
        }
        if (!this.giftCardSheetIdBackstack.isEmpty()) {
            this.giftCardSheetIdBackstack.pop();
        }
        this._giftCardSheetDataState.mo25601h(null);
        if (this.isNewInModuleErrorEnabled) {
            m90829i4();
        }
    }

    /* renamed from: Q3 */
    public final void m90815Q3(PaymentAction paymentAction) {
        PaymentAction.OnPaymentPublishSignalAction onPaymentPublishSignalAction;
        List<PaymentAction.ServerSignal> listM260668a;
        if (paymentAction == null || (onPaymentPublishSignalAction = paymentAction.getOnPaymentPublishSignalAction()) == null || (listM260668a = onPaymentPublishSignalAction.m260668a()) == null) {
            return;
        }
        Iterator<T> it = listM260668a.iterator();
        while (it.hasNext()) {
            this.signalProvider.publish(m90783J3(((PaymentAction.ServerSignal) it.next()).getUISignalSharedType()));
        }
    }

    /* renamed from: R3 */
    public final void m90816R3(boolean isConflictSheetTnlEnabled) {
        if (!this.giftCardSheetIdBackstack.isEmpty()) {
            this.giftCardSheetIdBackstack.pop();
        }
        if (this.giftCardSheetIdBackstack.isEmpty()) {
            this._giftCardSheetDataState.mo25601h(null);
        } else {
            Object objG0 = CollectionsKt.m123304G0(this.giftCardSheetIdBackstack);
            Intrinsics.checkNotNullExpressionValue(objG0, "last(...)");
            GiftCardSheetData giftCardSheetDataM90806E3 = m90806E3((String) objG0);
            if (giftCardSheetDataM90806E3 != null) {
                this._giftCardSheetDataState.mo25601h(new GiftCardSheetUIState(giftCardSheetDataM90806E3, null));
            }
        }
        if (isConflictSheetTnlEnabled) {
            m90827f4();
        }
    }

    /* renamed from: S3 */
    public final void m90817S3(final String action, boolean isPaypalTnlEnabled) {
        C9039d.m35725e("gift_card_module", this.signalProvider, isPaypalTnlEnabled, new Function0() { // from class: gn1.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30407h.m90787U3(this.f113708d, action);
            }
        });
    }

    /* renamed from: V3 */
    public final void m90818V3(String action, boolean isConflictSheetTnlEnabled) {
        if (isConflictSheetTnlEnabled) {
            m90786T3(this, null, true, 1, null);
            return;
        }
        GiftCardSheetData giftCardSheetDataM90806E3 = m90806E3(action);
        if (giftCardSheetDataM90806E3 != null) {
            this._giftCardSheetDataState.mo25601h(new GiftCardSheetUIState(null, giftCardSheetDataM90806E3.getPaymentSheet()));
        }
    }

    /* renamed from: W3 */
    public final void m90819W3(Signals signal) {
        this.signalProvider.publish(new C37276t1("gift_card_module", new ServerSideSignalPayload(C37285w1.m111468a(signal.getMappedUiSignal()), null, 2, null)));
    }

    /* renamed from: X3 */
    public final void m90820X3(xx1 lineOfBusinessDomain, String sessionId, String type, List<String> errors, String reason, InterfaceC74589u telemetryProvider) {
        C37256n.m111425c(C37256n.f143137a, telemetryProvider, new ModuleUpdateFailureEvent("gift_card_module", type, null, sessionId, lineOfBusinessDomain, errors, reason, null, 132, null), null, 4, null);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    /* renamed from: Y3 */
    public final void m90821Y3(@org.jetbrains.annotations.NotNull java.lang.String r22, @org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull java.util.List<md0.PaymentMethodAttributeInput> r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r26, @org.jetbrains.annotations.NotNull md0.xx1 r27, boolean r28, @org.jetbrains.annotations.NotNull tz2.InterfaceC74589u r29) {
        /*
            r21 = this;
            r1 = r21
            java.lang.String r0 = "sessionId"
            r3 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "sessionToken"
            r4 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "paymentMethodAttributeInput"
            r2 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "onShowToast"
            r9 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "onRefreshGiftCardModule"
            r8 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "lineOfBusinessDomain"
            r5 = r27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "telemetryProvider"
            r7 = r29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            md0.hq2$a r0 = md0.hq2.INSTANCE
            ma.t0 r0 = r0.m151198a()
            java.lang.String r0 = r0.getName()
            dn1.c r10 = r1.m90806E3(r0)
            boolean r0 = r1.isNewInModuleErrorEnabled
            r6 = 0
            if (r0 == 0) goto L4a
            r1.m90829i4()
            goto L4f
        L4a:
            kotlin.jvm.functions.Function1<dn1.d, kotlin.Unit> r0 = r1.updateSheetErrorBannerState
            r0.invoke(r6)
        L4f:
            aw3.e0<dn1.e> r0 = r1._giftCardSheetDataState
            dn1.e r11 = new dn1.e
            if (r10 == 0) goto L73
            r18 = 63
            r19 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r20 = r17
            r17 = 1
            r2 = r20
            dn1.c r11 = dn1.GiftCardSheetData.m66722b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L75
        L73:
            r2 = r11
            r11 = r6
        L75:
            r2.<init>(r11, r6)
            r0.mo25601h(r2)
            long r11 = java.lang.System.currentTimeMillis()
            r1.moduleUpdateStartTime = r11
            xv3.o0 r12 = androidx.view.C4089e1.m18680a(r1)
            gn1.h$a r0 = new gn1.h$a
            r11 = 0
            r2 = r24
            r6 = r10
            r10 = r28
            r0.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1 = 3
            r2 = 0
            r3 = 0
            r4 = 0
            r24 = r0
            r25 = r1
            r26 = r2
            r22 = r3
            r23 = r4
            r21 = r12
            xv3.C84078i.m264603d(r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gn1.C30407h.m90821Y3(java.lang.String, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, md0.xx1, boolean, tz2.u):void");
    }

    /* renamed from: Z3 */
    public final void m90822Z3(xx1 lineOfBusinessDomain, String sessionId, AbstractC76863d.Error<ApplyPaymentMethodMutation.Data> result, GiftCardSheetData giftCardSheetData, InterfaceC74589u telemetryProvider) {
        List<String> listM123527n;
        ApplyPaymentMethodMutation.ApplyPaymentMethod applyPaymentMethod;
        List<ApplyPaymentMethodMutation.Action> listM243777a;
        ApplyPaymentMethodMutation.Action action;
        List<EGError> listM240754c = result.m240754c();
        if (listM240754c != null) {
            List<EGError> list = listM240754c;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((EGError) it.next()).getMessage());
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List<String> list2 = listM123527n;
        String message = result.getThrowable().getMessage();
        if (message == null) {
            message = "technical_error";
        }
        m90820X3(lineOfBusinessDomain, sessionId, "apply_gift_card", list2, message, telemetryProvider);
        if (this.isNewInModuleErrorEnabled) {
            ApplyPaymentMethodMutation.Data dataMo240752a = result.mo240752a();
            m90815Q3((dataMo240752a == null || (applyPaymentMethod = dataMo240752a.getApplyPaymentMethod()) == null || (listM243777a = applyPaymentMethod.m243777a()) == null || (action = (ApplyPaymentMethodMutation.Action) CollectionsKt.firstOrNull(listM243777a)) == null) ? null : action.getPaymentAction());
        } else {
            this.updateSheetErrorBannerState.invoke(new GiftCardSheetErrorBannerState(this.errorBannerFallbackHeading, this.errorBannerFallbackMessage));
        }
        this._giftCardSheetDataState.mo25601h(new GiftCardSheetUIState(giftCardSheetData != null ? GiftCardSheetData.m66722b(giftCardSheetData, null, null, null, null, null, null, false, 63, null) : null, null));
    }

    /* renamed from: a4 */
    public final void m90823a4(xx1 lineOfBusinessDomain, String sessionId, AbstractC76863d.Success<ApplyPaymentMethodMutation.Data> result, Function0<Unit> onRefreshGiftCardModule, Function1<? super String, Unit> onShowToast, List<PaymentMethodAttributeInput> paymentMethodAttributeInput, GiftCardSheetData giftCardSheetData, boolean isConflictSheetTnlEnabled, InterfaceC74589u telemetryProvider) {
        ApplyPaymentMethodMutation.ApplyPaymentMethod applyPaymentMethod;
        List<ApplyPaymentMethodMutation.Action> listM243777a;
        ApplyPaymentMethodMutation.ApplyPaymentMethod applyPaymentMethod2;
        List<ApplyPaymentMethodMutation.Action> listM243777a2;
        ApplyPaymentMethodMutation.Action action;
        ApplyPaymentMethodMutation.ApplyPaymentMethod applyPaymentMethod3;
        List<ApplyPaymentMethodMutation.Action> listM243777a3;
        PaymentAction paymentAction = null;
        this._giftCardSheetDataState.mo25601h(new GiftCardSheetUIState(giftCardSheetData != null ? GiftCardSheetData.m66722b(giftCardSheetData, null, null, null, null, null, null, false, 63, null) : null, null));
        ApplyPaymentMethodMutation.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a != null && (applyPaymentMethod = dataMo240752a.getApplyPaymentMethod()) != null && (listM243777a = applyPaymentMethod.m243777a()) != null) {
            List<ApplyPaymentMethodMutation.Action> list = listM243777a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    PaymentAction.OnPaymentShowErrorMessageAction onPaymentShowErrorMessageAction = ((ApplyPaymentMethodMutation.Action) it.next()).getPaymentAction().getOnPaymentShowErrorMessageAction();
                    if ((onPaymentShowErrorMessageAction != null ? onPaymentShowErrorMessageAction.getError() : null) != null) {
                        m90820X3(lineOfBusinessDomain, sessionId, "apply_gift_card", C41063f.m123527n(), "business_error", telemetryProvider);
                        ApplyPaymentMethodMutation.Data dataMo240752a2 = result.mo240752a();
                        if (dataMo240752a2 != null && (applyPaymentMethod3 = dataMo240752a2.getApplyPaymentMethod()) != null && (listM243777a3 = applyPaymentMethod3.m243777a()) != null) {
                            Iterator<T> it4 = listM243777a3.iterator();
                            while (it4.hasNext()) {
                                m90784M3(this, ((ApplyPaymentMethodMutation.Action) it4.next()).getPaymentAction(), null, isConflictSheetTnlEnabled, 2, null);
                            }
                        }
                        if (this.isNewInModuleErrorEnabled) {
                            ApplyPaymentMethodMutation.Data dataMo240752a3 = result.mo240752a();
                            if (dataMo240752a3 != null && (applyPaymentMethod2 = dataMo240752a3.getApplyPaymentMethod()) != null && (listM243777a2 = applyPaymentMethod2.m243777a()) != null && (action = (ApplyPaymentMethodMutation.Action) CollectionsKt.firstOrNull(listM243777a2)) != null) {
                                paymentAction = action.getPaymentAction();
                            }
                            m90815Q3(paymentAction);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        m90814P3(result, sessionId, lineOfBusinessDomain, paymentMethodAttributeInput, onShowToast, isConflictSheetTnlEnabled, onRefreshGiftCardModule, telemetryProvider);
    }

    /* renamed from: b4 */
    public final void m90824b4(@NotNull String sessionId, @NotNull String sessionToken, @NotNull Function1<? super String, Unit> onShowToast, @NotNull Function1<? super Boolean, Unit> toggleLoadingSpinnerState, @NotNull xx1 lineOfBusinessDomain, boolean isPaypalTnlEnabled, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(onShowToast, "onShowToast");
        Intrinsics.checkNotNullParameter(toggleLoadingSpinnerState, "toggleLoadingSpinnerState");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.moduleUpdateStartTime = System.currentTimeMillis();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(sessionId, sessionToken, toggleLoadingSpinnerState, lineOfBusinessDomain, telemetryProvider, onShowToast, isPaypalTnlEnabled, null), 3, null);
    }

    /* renamed from: c4 */
    public final void m90825c4(String sessionId, xx1 lineOfBusinessDomain, AbstractC76863d<RemovePaymentMethodMutation.Data> result, InterfaceC74589u telemetryProvider) {
        String message;
        List<String> listM123527n;
        List<EGError> listM240754c;
        this.signalProvider.publish(new C37281v0("gift_card_module", new UpdateSignalPayload("gift_card_module", EnumC37258n1.f143139d, null, null, null, "Uninitialized", 20, null)));
        boolean z14 = result instanceof AbstractC76863d.Error;
        if (z14) {
            message = ((AbstractC76863d.Error) result).getThrowable().getMessage();
            if (message == null) {
                message = "technical_error";
            }
        } else {
            message = "business_error";
        }
        String str = message;
        if (!z14 || (listM240754c = ((AbstractC76863d.Error) result).m240754c()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EGError> list = listM240754c;
            listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((EGError) it.next()).getMessage());
            }
        }
        m90820X3(lineOfBusinessDomain, sessionId, "remove_gift_card", listM123527n, str, telemetryProvider);
    }

    /* renamed from: e4 */
    public final void m90826e4() {
        this.signalProvider.publish(new C37259o("gift_card_module", null, 2, null));
    }

    /* renamed from: f4 */
    public final void m90827f4() {
        this.signalProvider.publish(new C37270r1("gift_card_module", null));
    }

    /* renamed from: g4 */
    public final void m90828g4() {
        this.signalProvider.publish(new C37273s1("gift_card_module", null));
    }

    /* renamed from: i4 */
    public final void m90829i4() {
        this.signalProvider.publish(new C37238i1("gift_card_module", new NewMessageModuleData(true)));
    }

    /* renamed from: j4 */
    public final void m90830j4(List<PaymentMethodAttributeInput> list) {
        this.appliedGiftCardDetail.setValue(list);
    }

    /* renamed from: k4 */
    public final void m90831k4(String str) {
        this.errorBannerFallbackHeading = str;
    }

    /* renamed from: l4 */
    public final void m90832l4(String str) {
        this.errorBannerFallbackMessage = str;
    }

    /* renamed from: m4 */
    public final void m90833m4(@NotNull String showOnAction, @NotNull PaymentSheet data, @NotNull Function1<? super PaymentAction, Unit> actionHandler) {
        Intrinsics.checkNotNullParameter(showOnAction, "showOnAction");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.giftCardSheetMap.put(showOnAction, C32426e.m96033d(data, actionHandler));
    }
}

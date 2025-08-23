package a92;

import a03.C0083j;
import a03.InterfaceC0087n;
import a92.C0384h0;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import b92.C6246a;
import b92.C6247b;
import b92.InsurtechOptInRadioState;
import b92.InsurtechRadioOption;
import b92.InsurtechRadioOptionElement;
import b92.InsurtechUI;
import b92.ResidencyData;
import b92.RetryUpdateOperationData;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import d92.C21383b;
import du3.C23268a;
import e92.C24345a;
import e92.EnumC24347c;
import e92.InsuranceTrackingData;
import f92.C26619d;
import f92.EnumC26617b;
import f92.ModuleErrorEvent;
import f92.ModuleUpdateFailureEvent;
import f92.ModuleUpdateInitiatedEvent;
import f92.ModuleUpdateSuccessEvent;
import f92.ModuleValidationFailedEvent;
import f92.ModuleValidationSuccessEvent;
import g92.C29157h;
import g92.EnumC29150a;
import hz2.C33416e;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.C37206a1;
import jm1.C37210b1;
import jm1.C37284w0;
import jm1.C37290y0;
import jm1.EnumC37215c2;
import jm1.EnumC37258n1;
import jm1.EnumC37291y1;
import jm1.UpdateSignalPayload;
import jm1.ValidationSignalPayload;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.OfferIdentityInput;
import md0.ResidencyDetailsInput;
import md0.jt1;
import md0.lg2;
import md0.m53;
import md0.xr1;
import md0.xx1;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechNudgeAcceptanceView;
import nu.InsurtechNudgeRejectedView;
import o92.InsurtechUpdateProductSelectionData;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechElement;
import p390ku.InsurtechNudgeRejectedCollapsedView;
import p390ku.InsurtechRadioButton;
import p390ku.InsurtechRadioGroup;
import p390ku.InsurtechRadioGroupWrapper;
import p390ku.InsurtechSection;
import p390ku.InsurtechShoppingRadioButton;
import p390ku.InsurtechUpdateOfferAction;
import p390ku.OfferIdentity;
import p518pu.InsuranceQuery;
import p518pu.UpdateInsurtechMutation;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import rz2.C66892f0;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0087\u00022\u00020\u0001:\u0002\u0088\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J-\u00103\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020'2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001101H\u0002¢\u0006\u0004\b3\u00104J?\u00109\u001a\u00020\u00112\u0006\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u001b2\u0006\u00108\u001a\u0002072\u0006\u0010.\u001a\u00020-2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u001101H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u001bH\u0002¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u001b2\u0006\u00108\u001a\u0002072\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b=\u0010>J?\u0010D\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010?2\u0006\u0010.\u001a\u00020-2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u001f2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJ=\u0010F\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u001b2\u0006\u00108\u001a\u0002072\u0006\u0010&\u001a\u00020?2\u0006\u0010.\u001a\u00020-2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001101H\u0002¢\u0006\u0004\bF\u0010GJ)\u0010H\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bH\u0010IJ\"\u0010K\u001a\u00020\u00112\u0006\u0010J\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010?H\u0082@¢\u0006\u0004\bK\u0010LJ\"\u0010M\u001a\u00020\u00112\u0006\u0010J\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010?H\u0082@¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bN\u0010,J\u0017\u0010P\u001a\u00020\u00112\u0006\u0010O\u001a\u00020?H\u0002¢\u0006\u0004\bP\u0010QJ/\u0010T\u001a\u00020S2\u0006\u00105\u001a\u00020'2\u0006\u0010R\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\bT\u0010UJ3\u0010X\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010\u001f2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\u00112\u0006\u0010Z\u001a\u00020\u000bH\u0002¢\u0006\u0004\b[\u0010\\J\u001f\u0010_\u001a\u00020\u00112\u0006\u0010]\u001a\u00020\u001b2\u0006\u0010^\u001a\u00020\u001bH\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\ba\u0010\u0018J\u0017\u0010c\u001a\u00020\u00162\u0006\u0010b\u001a\u00020\u001bH\u0000¢\u0006\u0004\bc\u0010<J\u000f\u0010d\u001a\u00020\u001bH\u0000¢\u0006\u0004\bd\u0010eJ\u0097\u0001\u0010z\u001a\u00020\u00112\u0006\u0010g\u001a\u00020f2\u0006\u0010(\u001a\u00020'2\u0006\u0010h\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020i2\u0006\u0010l\u001a\u00020k2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020n0m2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020p0m2\b\u0010r\u001a\u0004\u0018\u00010\u001b2\u0006\u0010t\u001a\u00020s2\b\b\u0002\u0010u\u001a\u00020\u00162\b\b\u0002\u0010v\u001a\u00020\u00162\b\b\u0002\u0010w\u001a\u00020\u00162\b\b\u0002\u0010x\u001a\u00020\u00162\b\b\u0002\u0010y\u001a\u00020\u0016H\u0000¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\u0016H\u0001¢\u0006\u0004\b|\u0010%J\u001b\u0010~\u001a\u00020\u00112\n\b\u0002\u0010}\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b~\u0010\u007fJ6\u0010\u0080\u0001\u001a\u00020\u00112\u0006\u0010o\u001a\u00020n2\b\u0010q\u001a\u0004\u0018\u00010p2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J2\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020-2\u0006\u00108\u001a\u0002072\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0086\u0001\u0010,J\u001a\u0010\u0088\u0001\u001a\u00020\u00112\u0007\u0010\u0087\u0001\u001a\u00020\u001bH\u0000¢\u0006\u0005\b\u0088\u0001\u0010\u007fJ6\u0010\u008d\u0001\u001a\u001e\u0012\u0007\u0012\u0005\u0018\u00010\u008a\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u008b\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u00010\u0089\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J&\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u00020\u001b2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0005\b\u0090\u0001\u0010`J\u000f\u0010\u0091\u0001\u001a\u00020\u0011¢\u0006\u0005\b\u0091\u0001\u0010,J)\u0010\u0093\u0001\u001a\u00020\u00162\u0006\u00108\u001a\u0002072\u0007\u0010\u0092\u0001\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001b¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010j\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R%\u0010§\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0005\u0012\u00030¤\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010h\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001a\u0010r\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010©\u0001R\u0019\u0010¯\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0019\u0010²\u0001\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010©\u0001R)\u0010¹\u0001\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0005\b·\u0001\u0010\u001a\"\u0005\b¸\u0001\u0010\\R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Á\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010®\u0001R\u001a\u0010Å\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R'\u0010u\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010®\u0001\u001a\u0005\bÇ\u0001\u0010%\"\u0006\bÈ\u0001\u0010É\u0001R\u0018\u0010v\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010®\u0001R\u0018\u0010w\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010®\u0001R\u0018\u0010x\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010®\u0001R\u0018\u0010y\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010®\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010©\u0001R\u001f\u0010Ô\u0001\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R'\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010Õ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R.\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030Ü\u00010Û\u00018\u0000X\u0081\u0004¢\u0006\u0017\n\u0006\bÝ\u0001\u0010Þ\u0001\u0012\u0005\bá\u0001\u0010,\u001a\u0006\bß\u0001\u0010à\u0001R\u001e\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R&\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0ç\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001R(\u0010ð\u0001\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bí\u0001\u0010®\u0001\u001a\u0005\bî\u0001\u0010%\"\u0006\bï\u0001\u0010É\u0001R\u001f\u0010ó\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010Ó\u0001R'\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010Õ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÄ\u0001\u0010×\u0001\u001a\u0006\bô\u0001\u0010Ù\u0001R\u001e\u0010÷\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010Ó\u0001R&\u0010ú\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0Õ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bø\u0001\u0010×\u0001\u001a\u0006\bù\u0001\u0010Ù\u0001R\u001e\u0010ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010Ó\u0001R&\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0Õ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bý\u0001\u0010×\u0001\u001a\u0006\bþ\u0001\u0010Ù\u0001R3\u0010\u0086\u0002\u001a\u0016\u0012\u0005\u0012\u00030\u0080\u00020ÿ\u0001j\n\u0012\u0005\u0012\u00030\u0080\u0002`\u0081\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002¨\u0006\u0089\u0002"}, m122960d2 = {"La92/h0;", "Landroidx/lifecycle/d1;", "Lvj0/d;", "signalProvider", "Ltz2/v;", "tracking", "Lb92/a;", "insurtechCache", "La03/j;", "sharedUIMutationViewModel", "La03/n;", "Lpu/a$f;", "sharedUIQueryViewModel", "<init>", "(Lvj0/d;Ltz2/v;Lb92/a;La03/j;La03/n;)V", "Lb92/h;", "newResidency", "", "g5", "(Lb92/h;)V", "Lpu/a$m;", "shopInsurtechOffers", "", "B4", "(Lpu/a$m;)Z", "l4", "()Lpu/a$f;", "", "regionCode", "T4", "(Ljava/lang/String;)Lpu/a$f;", "", "Lpu/a$j;", "messageInfo", "S4", "(Ljava/util/List;)V", "A4", "()Z", "data", "Lmd0/u40;", "contextInput", "J4", "(Lpu/a$f;Lmd0/u40;)V", "Q4", "()V", "Lku/e6;", "insurtechRadioGroupWrapper", "Z3", "(Lku/e6;Lmd0/u40;)V", "Lkotlin/Function0;", "onMutationSuccessful", "P4", "(Lku/e6;Lmd0/u40;Lkotlin/jvm/functions/Function0;)V", "context", "value", "", "chosenIndex", "c5", "(Lmd0/u40;Ljava/lang/String;ILku/e6;Lkotlin/jvm/functions/Function0;)V", "y4", "(Ljava/lang/String;)Z", "E4", "(Ljava/lang/String;ILku/e6;)V", "Lpu/b$e;", "Luz2/b;", "errors", "", "throwable", "K4", "(Lpu/b$e;Lku/e6;Ljava/util/List;Ljava/lang/Throwable;)V", "M4", "(Ljava/lang/String;ILpu/b$e;Lku/e6;Lkotlin/jvm/functions/Function0;)V", "d4", "(Ljava/lang/String;Lku/e6;Lpu/b$e;)V", "wrapper", "p4", "(Lku/e6;Lpu/b$e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q4", "C4", "insurtechOffer", "U4", "(Lpu/b$e;)V", "sessionId", "Lpu/b;", "b4", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lku/e6;)Lpu/b;", "Lpu/b$d;", "signals", "r4", "(Lvj0/d;Ljava/util/List;Ljava/lang/Throwable;)V", "result", "N4", "(Lpu/a$f;)V", "errorType", GrowthMobileProviderImpl.MESSAGE, "D4", "(Ljava/lang/String;Ljava/lang/String;)V", "z4", "bookingIdentifier", "b5", "e4", "()Ljava/lang/String;", "Ltz2/u;", "telemetryProvider", "checkoutSessionId", "Lmd0/xr1;", "insurtechClientId", "Lmd0/xx1;", "lineOfBusinessDomain", "Lma/w0;", "Lmd0/l53;", "residencyDetails", "Lmd0/m53;", "residencyState", "insurtechUpdateFallbackError", "Lo92/a;", "insurtechUpdateActionData", "isDynamicErrorUpdateEnabled", "isHybridControlEnabled", "isCompactEnabled", "isBigBatchEnabled", "isRightCTAEnabled", "t4", "(Ltz2/u;Lmd0/u40;Ljava/lang/String;Lmd0/xr1;Lmd0/xx1;Lma/w0;Lma/w0;Ljava/lang/String;Lo92/a;ZZZZZ)V", "c4", "actionReason", "v4", "(Ljava/lang/String;)V", "H4", "(Lmd0/l53;Lmd0/m53;Lku/e6;Lmd0/u40;)V", "F4", "(Ljava/lang/String;Lku/e6;ILmd0/u40;)V", "G4", "(Lmd0/u40;)V", "R4", "errorMessage", "h5", "Lkotlin/Triple;", "Lnu/b1;", "Lnu/m1;", "Lku/j4;", "u4", "(Lpu/a$m;)Lkotlin/Triple;", "eventName", "Z4", "Y4", "compactViewType", "X4", "(ILjava/lang/String;Ljava/lang/String;)Z", "d", "Lvj0/d;", "e", "Ltz2/v;", PhoneLaunchActivity.TAG, "Lb92/a;", "g", "La03/j;", "h", "La03/n;", "i", "Ltz2/u;", "j", "Lmd0/xr1;", "", "Le92/b;", "k", "Ljava/util/Map;", "insurtechTrackingData", "l", "Ljava/lang/String;", "m", "Lmd0/u40;", "n", "o", "Z", "shouldReSelectInsurance", "p", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "q", "insuranceQueryActionReason", "r", "Lpu/a$f;", "h4", "V4", "fallbackResponse", "Lb92/i;", "s", "Lb92/i;", "retryUpdateOperationData", "t", "Lo92/a;", "u", "isResidencySelected", "", Defaults.ABLY_VERSION_PARAM, "J", "moduleUpdateStartTime", "w", "x4", "setDynamicErrorUpdateEnabled", "(Z)V", "x", "y", "z", "A", "B", "bookingIdentifierId", "Law3/e0;", "Lb92/f;", "C", "Law3/e0;", "_insuranceUiState", "Law3/s0;", "D", "Law3/s0;", "j4", "()Law3/s0;", "insuranceUiState", "", "Lmd0/kg2;", "E", "Ljava/util/List;", "n4", "()Ljava/util/List;", "getSelectedInsuranceOffers$insurtech_productionRelease$annotations", "selectedInsuranceOffers", "Law3/d0;", "F", "Law3/d0;", "_toastMessage", "Law3/i0;", "G", "Law3/i0;", "o4", "()Law3/i0;", "toastMessage", "H", "i4", "W4", "hasValidationStep", "Lb92/c;", "I", "_insurtechOptInRadioState", "k4", "insurtechOptInRadioState", "K", "_residencyUpdateState", "L", "m4", "residencyUpdateState", "M", "_compactViewType", "N", "g4", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "O", "Ljava/util/ArrayList;", "f4", "()Ljava/util/ArrayList;", "clickStreamEventList", "P", "b", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a92.h0 */
/* loaded from: classes19.dex */
public final class C0384h0 extends AbstractC4086d1 {

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Q */
    public static final int f1804Q = 8;

    /* renamed from: R */
    @NotNull
    public static final C4095g1.c f1805R;

    /* renamed from: A, reason: from kotlin metadata */
    public boolean isRightCTAEnabled;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public String bookingIdentifierId;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InsurtechUI> _insuranceUiState;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InsurtechUI> insuranceUiState;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final List<OfferIdentityInput> selectedInsuranceOffers;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> _toastMessage;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> toastMessage;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean hasValidationStep;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InsurtechOptInRadioState> _insurtechOptInRadioState;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InsurtechOptInRadioState> insurtechOptInRadioState;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ResidencyData> _residencyUpdateState;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ResidencyData> residencyUpdateState;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _compactViewType;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<String> compactViewType;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<InsurtechClickstreamAnalyticsData> clickStreamEventList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C6246a insurtechCache;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<InsuranceQuery.Data> sharedUIQueryViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC74589u telemetryProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public xr1 insurtechClientId;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InsuranceTrackingData> insurtechTrackingData;

    /* renamed from: l, reason: from kotlin metadata */
    public String checkoutSessionId;

    /* renamed from: m, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: n, reason: from kotlin metadata */
    public String insurtechUpdateFallbackError;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean shouldReSelectInsurance;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public xx1 lineOfBusiness;

    /* renamed from: q, reason: from kotlin metadata */
    public String insuranceQueryActionReason;

    /* renamed from: r, reason: from kotlin metadata */
    public InsuranceQuery.Data fallbackResponse;

    /* renamed from: s, reason: from kotlin metadata */
    public RetryUpdateOperationData retryUpdateOperationData;

    /* renamed from: t, reason: from kotlin metadata */
    public InsurtechUpdateProductSelectionData insurtechUpdateActionData;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isResidencySelected;

    /* renamed from: v, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isDynamicErrorUpdateEnabled;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isHybridControlEnabled;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isCompactEnabled;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean isBigBatchEnabled;

    /* compiled from: InsurtechViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechViewModel$1", m123675f = "InsurtechViewModel.kt", m123676l = {DateTimeConstants.HOURS_PER_WEEK}, m123677m = "invokeSuspend")
    /* renamed from: a92.h0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1844d;

        /* compiled from: InsurtechViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lpu/a$f;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechViewModel$1$1", m123675f = "InsurtechViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: a92.h0$a$a, reason: collision with other inner class name */
        public static final class C89036a extends SuspendLambda implements Function2<AbstractC76863d<? extends InsuranceQuery.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f1846d;

            /* renamed from: e */
            public /* synthetic */ Object f1847e;

            /* renamed from: f */
            public final /* synthetic */ C0384h0 f1848f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89036a(C0384h0 c0384h0, Continuation<? super C89036a> continuation) {
                super(2, continuation);
                this.f1848f = c0384h0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89036a c89036a = new C89036a(this.f1848f, continuation);
                c89036a.f1847e = obj;
                return c89036a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends InsuranceQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<InsuranceQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                InterfaceC74589u interfaceC74589u;
                C23268a.m68194g();
                if (this.f1846d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f1847e;
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f1848f._insuranceUiState.setValue(new InsurtechUI(abstractC76863d, EnumC26617b.f97071d));
                } else {
                    ContextInput contextInput = null;
                    if (abstractC76863d instanceof AbstractC76863d.Success) {
                        AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                        this.f1848f.m1152N4((InsuranceQuery.Data) success.mo240752a());
                        C0384h0.m1123a5(this.f1848f, EnumC24347c.f86503g.getValue(), null, 2, null);
                        if (this.f1848f.isCompactEnabled || this.f1848f.isBigBatchEnabled || this.f1848f.isRightCTAEnabled) {
                            this.f1848f.m1159V4((InsuranceQuery.Data) success.mo240752a());
                        }
                        List<InsuranceQuery.ContentSection> listM190519d = ((InsuranceQuery.Data) success.mo240752a()).getShopInsurtechOffers().m190519d();
                        C0384h0 c0384h0 = this.f1848f;
                        Iterator<T> it = listM190519d.iterator();
                        while (it.hasNext()) {
                            List<InsurtechSection.EgClickStreamAnalytic> listM132306a = ((InsuranceQuery.ContentSection) it.next()).getInsurtechSection().m132306a();
                            if (listM132306a != null) {
                                Iterator<T> it4 = listM132306a.iterator();
                                while (it4.hasNext()) {
                                    c0384h0.m1171f4().add(((InsurtechSection.EgClickStreamAnalytic) it4.next()).getInsurtechClickstreamAnalyticsData());
                                }
                            }
                        }
                        if (this.f1848f.m1191z4(((InsuranceQuery.Data) success.mo240752a()).getShopInsurtechOffers())) {
                            String str2 = this.f1848f.checkoutSessionId;
                            if (str2 == null) {
                                Intrinsics.m123828w("checkoutSessionId");
                                str = null;
                            } else {
                                str = str2;
                            }
                            InterfaceC77835d interfaceC77835d = this.f1848f.signalProvider;
                            InterfaceC74589u interfaceC74589u2 = this.f1848f.telemetryProvider;
                            if (interfaceC74589u2 == null) {
                                Intrinsics.m123828w("telemetryProvider");
                                interfaceC74589u = null;
                            } else {
                                interfaceC74589u = interfaceC74589u2;
                            }
                            C29157h.m86813b("insurance", null, EnumC29150a.f108247e, this.f1848f.lineOfBusiness, str, interfaceC74589u, interfaceC77835d, 2, null);
                        }
                        C0384h0 c0384h02 = this.f1848f;
                        c0384h02.m1160W4(c0384h02.m1142B4(((InsuranceQuery.Data) success.mo240752a()).getShopInsurtechOffers()));
                        this.f1848f._insuranceUiState.setValue(new InsurtechUI(abstractC76863d, EnumC26617b.f97071d));
                        InsurtechRadioOptionElement insurtechRadioOptionElementM62771e = C21383b.m62771e((InsuranceQuery.Data) success.mo240752a(), this.f1848f.isCompactEnabled || this.f1848f.isBigBatchEnabled, this.f1848f.isRightCTAEnabled);
                        this.f1848f._insurtechOptInRadioState.setValue(new InsurtechOptInRadioState(insurtechRadioOptionElementM62771e != null ? insurtechRadioOptionElementM62771e.getIndex() : this.f1848f.m1178k4().getValue().getSelectedRadioIndex(), false, null, null, 12, null));
                        if (insurtechRadioOptionElementM62771e != null) {
                            C0384h0 c0384h03 = this.f1848f;
                            c0384h03.insurtechCache.m27484g(Boxing.m123669a(C21383b.m62774h(insurtechRadioOptionElementM62771e.getValue())));
                            InsurtechRadioGroupWrapper insurtechRadioGroupWrapperM62772f = C21383b.m62772f((InsuranceQuery.Data) success.mo240752a());
                            c0384h03.m1181n4().clear();
                            Boolean isInsuranceTaken = c0384h03.insurtechCache.getIsInsuranceTaken();
                            if (isInsuranceTaken != null) {
                                if (isInsuranceTaken.booleanValue() && insurtechRadioGroupWrapperM62772f != null) {
                                    InsurtechRadioGroupWrapper.SelectedOffer selectedOffer = insurtechRadioGroupWrapperM62772f.getSelectedOffer();
                                    OfferIdentity offerIdentity = selectedOffer != null ? selectedOffer.getOfferIdentity() : null;
                                    if (offerIdentity != null) {
                                        Boxing.m123669a(c0384h03.m1181n4().add(new OfferIdentityInput(offerIdentity.getType(), offerIdentity.getValue())));
                                    }
                                }
                                if (c0384h03.getIsDynamicErrorUpdateEnabled()) {
                                    c0384h03.signalProvider.publish(new C37206a1("insurance", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, Boxing.m123672d(0), c0384h03.bookingIdentifierId, 1, null)));
                                }
                            }
                        }
                        this.f1848f.m1156S4(((InsuranceQuery.Data) success.mo240752a()).getShopInsurtechOffers().m190524i());
                        C0384h0 c0384h04 = this.f1848f;
                        InsuranceQuery.Data data = (InsuranceQuery.Data) success.mo240752a();
                        ContextInput contextInput2 = this.f1848f.contextInput;
                        if (contextInput2 == null) {
                            Intrinsics.m123828w("contextInput");
                        } else {
                            contextInput = contextInput2;
                        }
                        c0384h04.m1149J4(data, contextInput);
                    } else {
                        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.f1848f.m1164Z4(EnumC24347c.f86507k.getValue(), this.f1848f.insuranceQueryActionReason);
                        this.f1848f.insuranceQueryActionReason = null;
                        if (!this.f1848f.m1167c4()) {
                            C0384h0.m1123a5(this.f1848f, EnumC24347c.f86502f.getValue(), null, 2, null);
                            this.f1848f._insuranceUiState.setValue(new InsurtechUI(abstractC76863d, EnumC26617b.f97071d));
                        }
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<InsuranceQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((C89036a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0384h0.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f1844d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0 state = C0384h0.this.sharedUIQueryViewModel.getState();
                C89036a c89036a = new C89036a(C0384h0.this, null);
                this.f1844d = 1;
                if (C5608k.m25696k(state, c89036a, this) == objM68194g) {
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

    /* compiled from: InsurtechViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"La92/h0$b;", "", "<init>", "()V", "Landroidx/lifecycle/g1$c;", "Factory", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$c;", "", "FIELD_NAME", "Ljava/lang/String;", "OPT_IN_TOAST_MESSAGE_PARAMETER_NAME", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a92.h0$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4095g1.c m1192a() {
            return C0384h0.f1805R;
        }

        public Companion() {
        }
    }

    /* compiled from: InsurtechViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechViewModel$fireToastMessage$1", m123675f = "InsurtechViewModel.kt", m123676l = {909, 913}, m123677m = "invokeSuspend")
    /* renamed from: a92.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1849d;

        /* renamed from: e */
        public final /* synthetic */ String f1850e;

        /* renamed from: f */
        public final /* synthetic */ C0384h0 f1851f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f1852g;

        /* renamed from: h */
        public final /* synthetic */ UpdateInsurtechMutation.UpdateInsurtechOffer f1853h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, C0384h0 c0384h0, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, UpdateInsurtechMutation.UpdateInsurtechOffer updateInsurtechOffer, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f1850e = str;
            this.f1851f = c0384h0;
            this.f1852g = insurtechRadioGroupWrapper;
            this.f1853h = updateInsurtechOffer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f1850e, this.f1851f, this.f1852g, this.f1853h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
        
            if (r8.m1183p4(r1, r4, r7) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
        
            if (r8.m1184q4(r1, r6, r7) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f1849d
                r2 = 0
                java.lang.String r3 = "insurtechUpdateActionData"
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                kotlin.ResultKt.m122984b(r8)
                goto L6d
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                kotlin.ResultKt.m122984b(r8)
                goto L3b
            L21:
                kotlin.ResultKt.m122984b(r8)
                java.lang.String r8 = r7.f1850e
                boolean r8 = d92.C21383b.m62774h(r8)
                if (r8 == 0) goto L5e
                a92.h0 r8 = r7.f1851f
                ku.e6 r1 = r7.f1852g
                pu.b$e r4 = r7.f1853h
                r7.f1849d = r5
                java.lang.Object r8 = a92.C0384h0.m1106L3(r8, r1, r4, r7)
                if (r8 != r0) goto L3b
                goto L6c
            L3b:
                a92.h0 r8 = r7.f1851f
                o92.a r8 = a92.C0384h0.m1096C3(r8)
                if (r8 != 0) goto L47
                kotlin.jvm.internal.Intrinsics.m123828w(r3)
                goto L48
            L47:
                r2 = r8
            L48:
                p92.c r8 = r2.getInsurtechUpdateProductSelectionViewModel()
                if (r8 == 0) goto L52
                r0 = 0
                r8.m186893I3(r0)
            L52:
                a92.h0 r7 = r7.f1851f
                aw3.e0 r7 = a92.C0384h0.m1101H3(r7)
                java.lang.String r8 = "COMPACT_ACCEPTANCE_VIEW"
                r7.mo25601h(r8)
                goto L8e
            L5e:
                a92.h0 r8 = r7.f1851f
                ku.e6 r1 = r7.f1852g
                pu.b$e r6 = r7.f1853h
                r7.f1849d = r4
                java.lang.Object r8 = a92.C0384h0.m1108M3(r8, r1, r6, r7)
                if (r8 != r0) goto L6d
            L6c:
                return r0
            L6d:
                a92.h0 r8 = r7.f1851f
                o92.a r8 = a92.C0384h0.m1096C3(r8)
                if (r8 != 0) goto L79
                kotlin.jvm.internal.Intrinsics.m123828w(r3)
                goto L7a
            L79:
                r2 = r8
            L7a:
                p92.c r8 = r2.getInsurtechUpdateProductSelectionViewModel()
                if (r8 == 0) goto L83
                r8.m186893I3(r5)
            L83:
                a92.h0 r7 = r7.f1851f
                aw3.e0 r7 = a92.C0384h0.m1101H3(r7)
                java.lang.String r8 = "COMPACT_REJECTED_VIEW"
                r7.mo25601h(r8)
            L8e:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: a92.C0384h0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechViewModel", m123675f = "InsurtechViewModel.kt", m123676l = {945}, m123677m = "handleInsuranceOptIn")
    /* renamed from: a92.h0$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f1854d;

        /* renamed from: e */
        public /* synthetic */ Object f1855e;

        /* renamed from: g */
        public int f1857g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f1855e = obj;
            this.f1857g |= Integer.MIN_VALUE;
            return C0384h0.this.m1183p4(null, null, this);
        }
    }

    /* compiled from: InsurtechViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechViewModel$populateInsurtechClickStreamEvents$1", m123675f = "InsurtechViewModel.kt", m123676l = {1145}, m123677m = "invokeSuspend")
    /* renamed from: a92.h0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f1858d;

        /* renamed from: e */
        public final /* synthetic */ InsuranceQuery.Data f1859e;

        /* renamed from: f */
        public final /* synthetic */ C0384h0 f1860f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InsuranceQuery.Data data, C0384h0 c0384h0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f1859e = data;
            this.f1860f = c0384h0;
        }

        /* renamed from: w */
        public static final Unit m1195w(C0384h0 c0384h0, Map map) {
            c0384h0.insurtechTrackingData.putAll(map);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m1196x(C0384h0 c0384h0, Exception exc) {
            String simpleName = exc.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            c0384h0.m1144D4(simpleName, String.valueOf(exc.getMessage()));
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f1859e, this.f1860f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f1858d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InsuranceQuery.Data data = this.f1859e;
                final C0384h0 c0384h0 = this.f1860f;
                Function1 function1 = new Function1() { // from class: a92.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C0384h0.e.m1195w(c0384h0, (Map) obj2);
                    }
                };
                final C0384h0 c0384h02 = this.f1860f;
                Function1 function12 = new Function1() { // from class: a92.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C0384h0.e.m1196x(c0384h02, (Exception) obj2);
                    }
                };
                this.f1858d = 1;
                if (C21383b.m62768b(data, function1, function12, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.InsurtechViewModel$residencyUpdateToastMessageInfo$1", m123675f = "InsurtechViewModel.kt", m123676l = {386}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: a92.h0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f1861d;

        /* renamed from: e */
        public Object f1862e;

        /* renamed from: f */
        public int f1863f;

        /* renamed from: g */
        public final /* synthetic */ List<InsuranceQuery.MessageInfo> f1864g;

        /* renamed from: h */
        public final /* synthetic */ C0384h0 f1865h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<InsuranceQuery.MessageInfo> list, C0384h0 c0384h0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f1864g = list;
            this.f1865h = c0384h0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f1864g, this.f1865h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C0384h0 c0384h0;
            Iterator it;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f1863f;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<InsuranceQuery.MessageInfo> list = this.f1864g;
                c0384h0 = this.f1865h;
                it = list.iterator();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f1862e;
                c0384h0 = (C0384h0) this.f1861d;
                ResultKt.m122984b(obj);
            }
            while (it.hasNext()) {
                InsuranceQuery.MessageInfo messageInfo = (InsuranceQuery.MessageInfo) it.next();
                if (Intrinsics.m123810e(messageInfo.getInsurtechMessageInfo().getName(), "SUCCESS_RESIDENCY_UPDATED") && !c0384h0.isHybridControlEnabled) {
                    InterfaceC5595d0 interfaceC5595d0 = c0384h0._toastMessage;
                    String value = messageInfo.getInsurtechMessageInfo().getValue();
                    this.f1861d = c0384h0;
                    this.f1862e = it;
                    this.f1863f = 1;
                    if (interfaceC5595d0.emit(value, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            }
            this.f1865h.isResidencySelected = false;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    static {
        C78837c c78837c = new C78837c();
        c78837c.m247559a(Reflection.m123839c(C0384h0.class), new Function1() { // from class: a92.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0384h0.m1134u3((AbstractC78835a) obj);
            }
        });
        f1805R = c78837c.m247560b();
    }

    public C0384h0(@NotNull InterfaceC77835d signalProvider, @NotNull InterfaceC74590v tracking, @NotNull C6246a insurtechCache, @NotNull C0083j sharedUIMutationViewModel, @NotNull InterfaceC0087n<InsuranceQuery.Data> sharedUIQueryViewModel) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(insurtechCache, "insurtechCache");
        Intrinsics.checkNotNullParameter(sharedUIMutationViewModel, "sharedUIMutationViewModel");
        Intrinsics.checkNotNullParameter(sharedUIQueryViewModel, "sharedUIQueryViewModel");
        this.signalProvider = signalProvider;
        this.tracking = tracking;
        this.insurtechCache = insurtechCache;
        this.sharedUIMutationViewModel = sharedUIMutationViewModel;
        this.sharedUIQueryViewModel = sharedUIQueryViewModel;
        this.insurtechClientId = xr1.f206285h;
        this.insurtechTrackingData = new LinkedHashMap();
        this.lineOfBusiness = xx1.f206412p;
        this.bookingIdentifierId = "Uninitialized";
        InterfaceC5597e0<InsurtechUI> interfaceC5597e0M25784a = C5629u0.m25784a(new InsurtechUI(new AbstractC76863d.Loading(null, null, 2, null), EnumC26617b.f97071d));
        this._insuranceUiState = interfaceC5597e0M25784a;
        this.insuranceUiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.selectedInsuranceOffers = new ArrayList();
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._toastMessage = interfaceC5595d0M25715b;
        this.toastMessage = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC5597e0<InsurtechOptInRadioState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new InsurtechOptInRadioState(-1, false, null, null, 12, null));
        this._insurtechOptInRadioState = interfaceC5597e0M25784a2;
        this.insurtechOptInRadioState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<ResidencyData> interfaceC5597e0M25784a3 = C5629u0.m25784a(new ResidencyData(null, null, false, 4, null));
        this._residencyUpdateState = interfaceC5597e0M25784a3;
        this.residencyUpdateState = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<String> interfaceC5597e0M25784a4 = C5629u0.m25784a("COMPACT_INITIAL_VIEW");
        this._compactViewType = interfaceC5597e0M25784a4;
        this.compactViewType = C5608k.m25678b(interfaceC5597e0M25784a4);
        this.clickStreamEventList = new ArrayList<>();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: I4 */
    public static final Unit m1103I4(C0384h0 c0384h0, ResidencyData residencyData) {
        c0384h0.shouldReSelectInsurance = true;
        c0384h0.m1173g5(residencyData);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L4 */
    public static /* synthetic */ void m1107L4(C0384h0 c0384h0, UpdateInsurtechMutation.UpdateInsurtechOffer updateInsurtechOffer, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, List list, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            th4 = null;
        }
        c0384h0.m1150K4(updateInsurtechOffer, insurtechRadioGroupWrapper, list, th4);
    }

    /* renamed from: O4 */
    public static final Unit m1111O4(C0384h0 c0384h0, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        String simpleName = exception.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        c0384h0.m1144D4(simpleName, String.valueOf(exception.getMessage()));
        return Unit.f159932a;
    }

    /* renamed from: a4 */
    public static final Unit m1122a4(C0384h0 c0384h0) {
        c0384h0.shouldReSelectInsurance = false;
        return Unit.f159932a;
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m1123a5(C0384h0 c0384h0, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        c0384h0.m1164Z4(str, str2);
    }

    /* renamed from: d5 */
    public static /* synthetic */ void m1124d5(C0384h0 c0384h0, ContextInput contextInput, String str, int i14, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Function0 function0, int i15, Object obj) {
        if ((i15 & 16) != 0) {
            function0 = new Function0() { // from class: a92.e0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0384h0.m1125e5();
                }
            };
        }
        c0384h0.m1168c5(contextInput, str, i14, insurtechRadioGroupWrapper, function0);
    }

    /* renamed from: e5 */
    public static final Unit m1125e5() {
        return Unit.f159932a;
    }

    /* renamed from: f5 */
    public static final Unit m1126f5(C0384h0 c0384h0, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, AbstractC76863d abstractC76863d, String str, int i14, Function0 function0, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) it;
            UpdateInsurtechMutation.Data data = (UpdateInsurtechMutation.Data) error.mo240752a();
            c0384h0.m1150K4(data != null ? data.getUpdateInsurtechOffer() : null, insurtechRadioGroupWrapper, error.m240754c(), error.getThrowable());
            if (c0384h0.isCompactEnabled) {
                String value = c0384h0.compactViewType.getValue();
                int iHashCode = value.hashCode();
                if (iHashCode != -1375641007) {
                    if (iHashCode != -596533878) {
                        if (iHashCode == 1228652188 && value.equals("COMPACT_INITIAL_VIEW")) {
                            c0384h0._compactViewType.mo25601h("ERROR_VIEW_INITIAL");
                        }
                    } else if (value.equals("COMPACT_REJECTED_VIEW")) {
                        c0384h0._compactViewType.mo25601h("ERROR_VIEW_REJECTED");
                    }
                } else if (value.equals("COMPACT_ACCEPTANCE_VIEW")) {
                    c0384h0._compactViewType.mo25601h("ERROR_VIEW_ACCEPTANCE");
                }
            }
            if (c0384h0.isRightCTAEnabled) {
                c0384h0._compactViewType.mo25601h("ERROR_VIEW_INITIAL");
            }
        } else if (it instanceof AbstractC76863d.Loading) {
            if (c0384h0.isCompactEnabled) {
                c0384h0._insuranceUiState.setValue(new InsurtechUI(new AbstractC76863d.Loading(null, null, 2, null), EnumC26617b.f97071d));
            }
        } else {
            if (!(it instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            if (c0384h0.isCompactEnabled) {
                c0384h0._insuranceUiState.setValue(new InsurtechUI(abstractC76863d, EnumC26617b.f97071d));
            }
            c0384h0.m1151M4(str, i14, ((UpdateInsurtechMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getUpdateInsurtechOffer(), insurtechRadioGroupWrapper, function0);
        }
        return Unit.f159932a;
    }

    /* renamed from: s4 */
    public static /* synthetic */ void m1132s4(C0384h0 c0384h0, InterfaceC77835d interfaceC77835d, List list, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        c0384h0.m1185r4(interfaceC77835d, list, th4);
    }

    /* renamed from: u3 */
    public static final C0384h0 m1134u3(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        C33416e c33416e = C33416e.f126056a;
        return new C0384h0(c33416e.m99023f(), c33416e.m99027j().getTracking(), new C6246a(null, null, null, 7, null), C66892f0.m209686k(), C66892f0.m209688m(null, false, false, 7, null));
    }

    /* renamed from: w4 */
    public static /* synthetic */ void m1137w4(C0384h0 c0384h0, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        c0384h0.m1188v4(str);
    }

    /* renamed from: A4 */
    public final boolean m1141A4() {
        return Intrinsics.m123810e(this.insurtechCache.getIsInsuranceTaken(), Boolean.TRUE);
    }

    /* renamed from: B4 */
    public final boolean m1142B4(InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers) {
        InsurtechSection insurtechSection;
        List<InsurtechSection.Element> listM132307b;
        InsuranceQuery.ContentSection contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(shopInsurtechOffers.m190519d());
        Object obj = null;
        if (contentSection != null && (insurtechSection = contentSection.getInsurtechSection()) != null && (listM132307b = insurtechSection.m132307b()) != null) {
            Iterator<T> it = listM132307b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((InsurtechSection.Element) next).getInsurtechElement().getInsurtechRadioGroupWrapper() != null) {
                    obj = next;
                    break;
                }
            }
            obj = (InsurtechSection.Element) obj;
        }
        return obj != null;
    }

    /* renamed from: C4 */
    public final void m1143C4() {
        String str;
        C26619d c26619d = C26619d.f97075a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        String str2 = null;
        if (interfaceC74589u == null) {
            Intrinsics.m123828w("telemetryProvider");
            interfaceC74589u = null;
        }
        String str3 = this.checkoutSessionId;
        if (str3 == null) {
            Intrinsics.m123828w("checkoutSessionId");
            str = null;
        } else {
            str = str3;
        }
        c26619d.m78981d(interfaceC74589u, new ModuleUpdateSuccessEvent("insurance", null, null, str, this.lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 70, null));
        Boolean isInsuranceTaken = this.insurtechCache.getIsInsuranceTaken();
        if (Intrinsics.m123810e(isInsuranceTaken, Boolean.TRUE)) {
            str2 = "yes_selected";
        } else if (Intrinsics.m123810e(isInsuranceTaken, Boolean.FALSE)) {
            str2 = "no_selected";
        }
        m1164Z4(EnumC24347c.f86505i.getValue(), str2);
    }

    /* renamed from: D4 */
    public final void m1144D4(String errorType, String message) {
        String str;
        C26619d c26619d = C26619d.f97075a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        if (interfaceC74589u == null) {
            Intrinsics.m123828w("telemetryProvider");
            interfaceC74589u = null;
        }
        String str2 = this.checkoutSessionId;
        if (str2 == null) {
            Intrinsics.m123828w("checkoutSessionId");
            str = null;
        } else {
            str = str2;
        }
        C26619d.m78978c(c26619d, interfaceC74589u, new ModuleErrorEvent("insurance", null, null, str, this.lineOfBusiness, null, C41062e.m123518e(message), errorType, 0, null, 806, null), null, 4, null);
    }

    /* renamed from: E4 */
    public final void m1145E4(String value, int chosenIndex, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper) {
        this.insurtechCache.m27484g(Boolean.valueOf(C21383b.m62774h(value)));
        this._insurtechOptInRadioState.setValue(new InsurtechOptInRadioState(chosenIndex, false, null, null, 12, null));
        m1164Z4(EnumC24347c.f86505i.getValue(), "no_selected");
        m1169d4(value, insurtechRadioGroupWrapper, null);
    }

    /* renamed from: F4 */
    public final void m1146F4(@NotNull String value, @NotNull InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int chosenIndex, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(insurtechRadioGroupWrapper, "insurtechRadioGroupWrapper");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (this.isDynamicErrorUpdateEnabled) {
            this.signalProvider.publish(new C37206a1("insurance", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 0, this.bookingIdentifierId, 1, null)));
        }
        m1154Q4();
        this.retryUpdateOperationData = new RetryUpdateOperationData(value, chosenIndex, insurtechRadioGroupWrapper);
        m1124d5(this, contextInput, value, chosenIndex, insurtechRadioGroupWrapper, null, 16, null);
    }

    /* renamed from: G4 */
    public final void m1147G4(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        RetryUpdateOperationData retryUpdateOperationData = this.retryUpdateOperationData;
        if (retryUpdateOperationData != null) {
            m1146F4(retryUpdateOperationData.getValue(), retryUpdateOperationData.getInsurtechRadioGroupWrapper(), retryUpdateOperationData.getChosenIndex(), contextInput);
        }
    }

    /* renamed from: H4 */
    public final void m1148H4(@NotNull ResidencyDetailsInput residencyDetails, m53 residencyState, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(residencyDetails, "residencyDetails");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        m1154Q4();
        if (!m1141A4()) {
            ResidencyData residencyData = new ResidencyData(residencyDetails, residencyState, false, 4, null);
            this.isResidencySelected = true;
            m1173g5(residencyData);
        } else if (insurtechRadioGroupWrapper == null) {
            m1144D4("InvalidData", "InsurtechRadioGroupWrapper is null while updating Residency");
        } else {
            final ResidencyData residencyData2 = new ResidencyData(residencyDetails, residencyState, false, 4, null);
            m1153P4(insurtechRadioGroupWrapper, contextInput, new Function0() { // from class: a92.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0384h0.m1103I4(this.f1789d, residencyData2);
                }
            });
        }
    }

    /* renamed from: J4 */
    public final void m1149J4(InsuranceQuery.Data data, ContextInput contextInput) {
        InsurtechSection insurtechSection;
        List<InsurtechSection.Element> listM132307b;
        Object next;
        InsurtechElement insurtechElement;
        this.insurtechCache.m27483f(this.residencyUpdateState.getValue(), data);
        if (this.shouldReSelectInsurance) {
            InsuranceQuery.ContentSection contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(data.getShopInsurtechOffers().m190519d());
            InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = null;
            if (contentSection != null && (insurtechSection = contentSection.getInsurtechSection()) != null && (listM132307b = insurtechSection.m132307b()) != null) {
                Iterator<T> it = listM132307b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((InsurtechSection.Element) next).getInsurtechElement().getInsurtechRadioGroupWrapper() != null) {
                            break;
                        }
                    }
                }
                InsurtechSection.Element element = (InsurtechSection.Element) next;
                if (element != null && (insurtechElement = element.getInsurtechElement()) != null) {
                    insurtechRadioGroupWrapper = insurtechElement.getInsurtechRadioGroupWrapper();
                }
            }
            if (insurtechRadioGroupWrapper != null) {
                m1163Z3(insurtechRadioGroupWrapper, contextInput);
            } else {
                m1144D4("InvalidData", "insurtechRadioGroupWrapper is null while adding Insurance");
            }
        }
    }

    /* renamed from: K4 */
    public final void m1150K4(UpdateInsurtechMutation.UpdateInsurtechOffer data, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, List<EGError> errors, Throwable throwable) {
        String str;
        String str2;
        List listM123527n;
        String message;
        InsurtechUpdateOfferAction insurtechUpdateOfferAction = insurtechRadioGroupWrapper.getAction().getInsurtechActionFragment().getInsurtechUpdateOfferAction();
        String failedMessage = insurtechUpdateOfferAction != null ? insurtechUpdateOfferAction.getFailedMessage() : null;
        if (failedMessage == null || failedMessage.length() == 0) {
            failedMessage = this.insurtechUpdateFallbackError;
        }
        Boolean boolValueOf = this.insurtechCache.getIsInsuranceTaken() != null ? Boolean.valueOf(!r4.booleanValue()) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.m123810e(boolValueOf, bool)) {
            this.insuranceQueryActionReason = "insurance_add";
            str = "yes_selected";
        } else if (Intrinsics.m123810e(boolValueOf, Boolean.FALSE)) {
            this.insuranceQueryActionReason = "insurance_removal";
            str = "no_selected";
        } else {
            str = null;
        }
        m1164Z4(EnumC24347c.f86506j.getValue(), str);
        boolean zM123810e = Intrinsics.m123810e(this.insurtechCache.getIsInsuranceTaken(), bool);
        InterfaceC5597e0<InsurtechOptInRadioState> interfaceC5597e0 = this._insurtechOptInRadioState;
        int iM62770d = C21383b.m62770d(insurtechRadioGroupWrapper, zM123810e, this.isCompactEnabled, this.isRightCTAEnabled, this.isBigBatchEnabled);
        boolean z14 = this.isBigBatchEnabled;
        String str3 = (z14 || this.isRightCTAEnabled) ? null : failedMessage;
        if (!z14 && !this.isRightCTAEnabled) {
            failedMessage = null;
        }
        interfaceC5597e0.setValue(new InsurtechOptInRadioState(iM62770d, false, str3, failedMessage));
        this.insurtechCache.m27484g(Boolean.valueOf(zM123810e));
        C26619d c26619d = C26619d.f97075a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        if (interfaceC74589u == null) {
            Intrinsics.m123828w("telemetryProvider");
            interfaceC74589u = null;
        }
        String str4 = this.checkoutSessionId;
        if (str4 == null) {
            Intrinsics.m123828w("checkoutSessionId");
            str2 = null;
        } else {
            str2 = str4;
        }
        xx1 xx1Var = this.lineOfBusiness;
        if (errors != null) {
            List<EGError> list = errors;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((EGError) it.next()).getMessage());
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        if (throwable == null || (message = throwable.getMessage()) == null) {
            message = "unknown_error";
        }
        c26619d.m78980b(interfaceC74589u, new ModuleUpdateFailureEvent("insurance", null, null, str2, xx1Var, list2, message, null, 134, null), throwable);
        m1185r4(this.signalProvider, data != null ? data.m190551c() : null, throwable);
    }

    /* renamed from: M4 */
    public final void m1151M4(String value, int chosenIndex, UpdateInsurtechMutation.UpdateInsurtechOffer data, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, Function0<Unit> onMutationSuccessful) {
        if (data.getStatus() != jt1.f193914h) {
            m1107L4(this, data, insurtechRadioGroupWrapper, null, null, 12, null);
            return;
        }
        this.insurtechCache.m27484g(Boolean.valueOf(C21383b.m62774h(value)));
        m1158U4(data);
        this._insurtechOptInRadioState.setValue(new InsurtechOptInRadioState(chosenIndex, false, null, null, 12, null));
        m1143C4();
        m1132s4(this, this.signalProvider, data.m190551c(), null, 4, null);
        onMutationSuccessful.invoke();
        if (this.shouldReSelectInsurance) {
            return;
        }
        m1169d4(value, insurtechRadioGroupWrapper, data);
    }

    /* renamed from: N4 */
    public final void m1152N4(InsuranceQuery.Data result) {
        Map<String, InsuranceTrackingData> mapM62767a = C21383b.m62767a(result, new Function1() { // from class: a92.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0384h0.m1111O4(this.f1797d, (Exception) obj);
            }
        });
        this.insurtechTrackingData.clear();
        this.insurtechTrackingData.putAll(mapM62767a);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(result, this, null), 3, null);
    }

    /* renamed from: P4 */
    public final void m1153P4(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, ContextInput contextInput, Function0<Unit> onMutationSuccessful) {
        InsurtechRadioOption insurtechRadioOptionM62773g = C21383b.m62773g(insurtechRadioGroupWrapper, this.isCompactEnabled, this.isRightCTAEnabled, this.isBigBatchEnabled);
        m1168c5(contextInput, insurtechRadioOptionM62773g.getNoOption().getValue(), insurtechRadioOptionM62773g.getNoOption().getIndex(), insurtechRadioGroupWrapper, onMutationSuccessful);
    }

    /* renamed from: Q4 */
    public final void m1154Q4() {
        InterfaceC5597e0<InsurtechOptInRadioState> interfaceC5597e0 = this._insurtechOptInRadioState;
        interfaceC5597e0.setValue(InsurtechOptInRadioState.m27486b(interfaceC5597e0.getValue(), 0, false, null, null, 11, null));
        InterfaceC5597e0<ResidencyData> interfaceC5597e02 = this._residencyUpdateState;
        interfaceC5597e02.setValue(ResidencyData.m27501b(interfaceC5597e02.getValue(), null, null, false, 3, null));
    }

    /* renamed from: R4 */
    public final void m1155R4() {
        RetryUpdateOperationData retryUpdateOperationData = this.retryUpdateOperationData;
        int iM62770d = -1;
        if (retryUpdateOperationData != null && this.insurtechCache.getIsInsuranceTaken() != null) {
            boolean zM123810e = Intrinsics.m123810e(this.insurtechCache.getIsInsuranceTaken(), Boolean.TRUE);
            this.insurtechCache.m27484g(Boolean.valueOf(zM123810e));
            iM62770d = C21383b.m62770d(retryUpdateOperationData.getInsurtechRadioGroupWrapper(), zM123810e, this.isCompactEnabled, this.isRightCTAEnabled, this.isBigBatchEnabled);
        }
        this._insurtechOptInRadioState.setValue(new InsurtechOptInRadioState(iM62770d, this._insurtechOptInRadioState.getValue().getIsRadioGroupLoading(), this._insurtechOptInRadioState.getValue().getErrorMessage(), null, 8, null));
    }

    /* renamed from: S4 */
    public final void m1156S4(List<InsuranceQuery.MessageInfo> messageInfo) {
        if (this.isResidencySelected) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(messageInfo, this, null), 3, null);
        }
    }

    /* renamed from: T4 */
    public final InsuranceQuery.Data m1157T4(String regionCode) {
        if (this.shouldReSelectInsurance || !this.insurtechCache.m27479b()) {
            return null;
        }
        return this.insurtechCache.m27482e(regionCode);
    }

    /* renamed from: U4 */
    public final void m1158U4(UpdateInsurtechMutation.UpdateInsurtechOffer insurtechOffer) {
        this.selectedInsuranceOffers.clear();
        Boolean isInsuranceTaken = this.insurtechCache.getIsInsuranceTaken();
        if (isInsuranceTaken == null || !isInsuranceTaken.booleanValue()) {
            return;
        }
        Iterator<T> it = insurtechOffer.m190550b().iterator();
        while (it.hasNext()) {
            OfferIdentity offerIdentity = ((UpdateInsurtechMutation.SelectedOffer) it.next()).getOfferIdentity();
            this.selectedInsuranceOffers.add(new OfferIdentityInput(offerIdentity.getType(), offerIdentity.getValue()));
        }
    }

    /* renamed from: V4 */
    public final void m1159V4(InsuranceQuery.Data data) {
        this.fallbackResponse = data;
    }

    /* renamed from: W4 */
    public final void m1160W4(boolean z14) {
        this.hasValidationStep = z14;
    }

    /* renamed from: X4 */
    public final boolean m1161X4(int chosenIndex, @NotNull String compactViewType, @NotNull String value) {
        Intrinsics.checkNotNullParameter(compactViewType, "compactViewType");
        Intrinsics.checkNotNullParameter(value, "value");
        return (chosenIndex == 1 && this.isCompactEnabled && Intrinsics.m123810e(compactViewType, "COMPACT_INITIAL_VIEW")) || (m1190y4(value) && ((this.isRightCTAEnabled || this.isBigBatchEnabled) && chosenIndex == 1));
    }

    /* renamed from: Y4 */
    public final void m1162Y4() {
        this._compactViewType.mo25601h("COMPACT_INITIAL_VIEW");
    }

    /* renamed from: Z3 */
    public final void m1163Z3(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, ContextInput contextInput) {
        InsurtechRadioOption insurtechRadioOptionM62773g = C21383b.m62773g(insurtechRadioGroupWrapper, this.isCompactEnabled, this.isRightCTAEnabled, this.isBigBatchEnabled);
        m1168c5(contextInput, insurtechRadioOptionM62773g.getYesOption().getValue(), insurtechRadioOptionM62773g.getYesOption().getIndex(), insurtechRadioGroupWrapper, new Function0() { // from class: a92.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0384h0.m1122a4(this.f1799d);
            }
        });
    }

    /* renamed from: Z4 */
    public final void m1164Z4(@NotNull String eventName, String actionReason) {
        InsuranceTrackingData insuranceTrackingDataM71947b;
        Unit unit;
        InsuranceTrackingData insuranceTrackingDataM71947b2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InsuranceTrackingData insuranceTrackingData = this.insurtechTrackingData.get(eventName);
        Unit unit2 = null;
        if (insuranceTrackingData != null) {
            if (actionReason != null && (insuranceTrackingDataM71947b2 = InsuranceTrackingData.m71947b(insuranceTrackingData, null, actionReason, null, 5, null)) != null) {
                insuranceTrackingData = insuranceTrackingDataM71947b2;
            }
            C24345a c24345a = C24345a.f86497a;
            String str = this.checkoutSessionId;
            if (str == null) {
                Intrinsics.m123828w("checkoutSessionId");
                str = null;
            }
            Event eventM71946a = c24345a.m71946a(str, insuranceTrackingData, this.lineOfBusiness);
            if (eventM71946a != null) {
                this.tracking.track(eventM71946a, insuranceTrackingData.getPayLoad());
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        InsuranceTrackingData insuranceTrackingData2 = C6247b.f32496a.m27485a().get(eventName);
        if (insuranceTrackingData2 != null) {
            if (actionReason != null && (insuranceTrackingDataM71947b = InsuranceTrackingData.m71947b(insuranceTrackingData2, null, actionReason, null, 5, null)) != null) {
                insuranceTrackingData2 = insuranceTrackingDataM71947b;
            }
            C24345a c24345a2 = C24345a.f86497a;
            String str2 = this.checkoutSessionId;
            if (str2 == null) {
                Intrinsics.m123828w("checkoutSessionId");
                str2 = null;
            }
            Event eventM71946a2 = c24345a2.m71946a(str2, insuranceTrackingData2, this.lineOfBusiness);
            if (eventM71946a2 != null) {
                this.tracking.track(eventM71946a2, insuranceTrackingData2.getPayLoad());
                unit2 = Unit.f159932a;
            }
        }
        if (unit2 == null) {
            m1144D4("InvalidData", "insuranceTrackingData for" + eventName + "is null");
        }
    }

    /* renamed from: b4 */
    public final UpdateInsurtechMutation m1165b4(ContextInput context, String sessionId, String value, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper) {
        List listM123527n;
        List listM123518e = C21383b.m62774h(value) ? C41062e.m123518e(new OfferIdentityInput(lg2.f195009h, value)) : C41063f.m123527n();
        List<OfferIdentityInput> listM123527n2 = !C21383b.m62774h(value) ? this.selectedInsuranceOffers : C41063f.m123527n();
        List<InsurtechRadioGroupWrapper.CoveredOfferToken> listM131884b = insurtechRadioGroupWrapper.m131884b();
        if (listM131884b != null) {
            List<InsurtechRadioGroupWrapper.CoveredOfferToken> list = listM131884b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (InsurtechRadioGroupWrapper.CoveredOfferToken coveredOfferToken : list) {
                listM123527n.add(new OfferIdentityInput(coveredOfferToken.getOfferIdentity().getType(), coveredOfferToken.getOfferIdentity().getValue()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new UpdateInsurtechMutation(context, sessionId, listM123518e, listM123527n2, listM123527n, new OfferIdentityInput(insurtechRadioGroupWrapper.getTargetOfferIdentity().getOfferIdentity().getType(), insurtechRadioGroupWrapper.getTargetOfferIdentity().getOfferIdentity().getValue()));
    }

    /* renamed from: b5 */
    public final boolean m1166b5(@NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        if (Intrinsics.m123810e(this.bookingIdentifierId, bookingIdentifier)) {
            return false;
        }
        this.bookingIdentifierId = bookingIdentifier;
        return true;
    }

    /* renamed from: c4 */
    public final boolean m1167c4() {
        ResidencyData lastSuccessfulResidency = this.insurtechCache.getLastSuccessfulResidency();
        if (lastSuccessfulResidency == null) {
            return false;
        }
        m1173g5(ResidencyData.m27501b(lastSuccessfulResidency, null, null, true, 3, null));
        return true;
    }

    /* renamed from: c5 */
    public final void m1168c5(ContextInput context, final String value, final int chosenIndex, final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, final Function0<Unit> onMutationSuccessful) {
        String str;
        String str2;
        final AbstractC76863d<InsuranceQuery.Data> abstractC76863dM27497b = this.insuranceUiState.getValue().m27497b();
        this.moduleUpdateStartTime = System.currentTimeMillis();
        C26619d c26619d = C26619d.f97075a;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        if (interfaceC74589u == null) {
            Intrinsics.m123828w("telemetryProvider");
            interfaceC74589u = null;
        }
        String str3 = this.checkoutSessionId;
        if (str3 == null) {
            Intrinsics.m123828w("checkoutSessionId");
            str = null;
        } else {
            str = str3;
        }
        c26619d.m78981d(interfaceC74589u, new ModuleUpdateInitiatedEvent("insurance", null, null, str, this.lineOfBusiness, C41076s.m123584f(new Pair("SelectedOption", String.valueOf(C21383b.m62774h(value)))), 6, null));
        this.signalProvider.publish(new C37284w0("insurance", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, C41076s.m123584f(new Pair("SelectedOption", String.valueOf(C21383b.m62774h(value)))), this.bookingIdentifierId, 13, null)));
        if (m1190y4(value)) {
            m1145E4(value, chosenIndex, insurtechRadioGroupWrapper);
            return;
        }
        this._insurtechOptInRadioState.setValue(new InsurtechOptInRadioState(chosenIndex, true, null, null, 12, null));
        C0083j c0083j = this.sharedUIMutationViewModel;
        String str4 = this.checkoutSessionId;
        if (str4 == null) {
            Intrinsics.m123828w("checkoutSessionId");
            str2 = null;
        } else {
            str2 = str4;
        }
        C0083j.m233s3(c0083j, m1165b4(context, str2, value, insurtechRadioGroupWrapper), null, new Function1() { // from class: a92.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0384h0.m1126f5(this.f1782d, insurtechRadioGroupWrapper, abstractC76863dM27497b, value, chosenIndex, onMutationSuccessful, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: d4 */
    public final void m1169d4(String value, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, UpdateInsurtechMutation.UpdateInsurtechOffer data) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(value, this, insurtechRadioGroupWrapper, data, null), 3, null);
    }

    @NotNull
    /* renamed from: e4, reason: from getter */
    public final String getBookingIdentifierId() {
        return this.bookingIdentifierId;
    }

    @NotNull
    /* renamed from: f4 */
    public final ArrayList<InsurtechClickstreamAnalyticsData> m1171f4() {
        return this.clickStreamEventList;
    }

    @NotNull
    /* renamed from: g4 */
    public final InterfaceC5625s0<String> m1172g4() {
        return this.compactViewType;
    }

    /* renamed from: g5 */
    public final void m1173g5(ResidencyData newResidency) {
        AbstractC46506w0<String> abstractC46506w0M153111b;
        this._residencyUpdateState.setValue(newResidency);
        ResidencyDetailsInput residencyDetailsInput = this.residencyUpdateState.getValue().getResidencyDetailsInput();
        String strM146515a = (residencyDetailsInput == null || (abstractC46506w0M153111b = residencyDetailsInput.m153111b()) == null) ? null : abstractC46506w0M153111b.m146515a();
        this.fallbackResponse = m1179l4();
        InsuranceQuery.Data dataM1157T4 = m1157T4(strM146515a);
        if (dataM1157T4 == null) {
            m1188v4("change_of_residency");
            return;
        }
        m1152N4(dataM1157T4);
        m1123a5(this, EnumC24347c.f86503g.getValue(), null, 2, null);
        if (this.isCompactEnabled || this.isBigBatchEnabled || this.isRightCTAEnabled) {
            this.fallbackResponse = dataM1157T4;
        }
        this._insuranceUiState.setValue(new InsurtechUI(new AbstractC76863d.Success(dataM1157T4, false, null, null, 14, null), EnumC26617b.f97072e));
        m1156S4(dataM1157T4.getShopInsurtechOffers().m190524i());
    }

    /* renamed from: h4, reason: from getter */
    public final InsuranceQuery.Data getFallbackResponse() {
        return this.fallbackResponse;
    }

    /* renamed from: h5 */
    public final void m1175h5(@NotNull String errorMessage) {
        InterfaceC74589u interfaceC74589u;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        if (this.insurtechCache.getIsInsuranceTaken() != null) {
            this.signalProvider.publish(new C37210b1("insurance", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, this.bookingIdentifierId, 9, null)));
            C26619d c26619d = C26619d.f97075a;
            InterfaceC74589u interfaceC74589u2 = this.telemetryProvider;
            if (interfaceC74589u2 == null) {
                Intrinsics.m123828w("telemetryProvider");
                interfaceC74589u2 = null;
            }
            String str3 = this.checkoutSessionId;
            if (str3 == null) {
                Intrinsics.m123828w("checkoutSessionId");
                str2 = null;
            } else {
                str2 = str3;
            }
            c26619d.m78981d(interfaceC74589u2, new ModuleValidationSuccessEvent("insurance", null, null, str2, this.lineOfBusiness, 6, null));
            return;
        }
        InterfaceC5597e0<InsurtechOptInRadioState> interfaceC5597e0 = this._insurtechOptInRadioState;
        interfaceC5597e0.setValue(InsurtechOptInRadioState.m27486b(interfaceC5597e0.getValue(), 0, false, errorMessage, null, 11, null));
        this.signalProvider.publish(new C37290y0("insurance", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 1, this.bookingIdentifierId, 1, null)));
        C26619d c26619d2 = C26619d.f97075a;
        InterfaceC74589u interfaceC74589u3 = this.telemetryProvider;
        if (interfaceC74589u3 == null) {
            Intrinsics.m123828w("telemetryProvider");
            interfaceC74589u = null;
        } else {
            interfaceC74589u = interfaceC74589u3;
        }
        String str4 = this.checkoutSessionId;
        if (str4 == null) {
            Intrinsics.m123828w("checkoutSessionId");
            str = null;
        } else {
            str = str4;
        }
        C26619d.m78978c(c26619d2, interfaceC74589u, new ModuleValidationFailedEvent("insurance", null, null, str, this.lineOfBusiness, 1, C41062e.m123518e("insurance_opt_in"), null, 134, null), null, 4, null);
        m1164Z4(EnumC24347c.f86508l.getValue(), "insurance_not_selected");
    }

    /* renamed from: i4, reason: from getter */
    public final boolean getHasValidationStep() {
        return this.hasValidationStep;
    }

    @NotNull
    /* renamed from: j4 */
    public final InterfaceC5625s0<InsurtechUI> m1177j4() {
        return this.insuranceUiState;
    }

    @NotNull
    /* renamed from: k4 */
    public final InterfaceC5625s0<InsurtechOptInRadioState> m1178k4() {
        return this.insurtechOptInRadioState;
    }

    /* renamed from: l4 */
    public final InsuranceQuery.Data m1179l4() {
        ResidencyDetailsInput residencyDetailsInput;
        AbstractC46506w0<String> abstractC46506w0M153111b;
        ResidencyData lastSuccessfulResidency = this.insurtechCache.getLastSuccessfulResidency();
        return this.insurtechCache.m27482e((lastSuccessfulResidency == null || (residencyDetailsInput = lastSuccessfulResidency.getResidencyDetailsInput()) == null || (abstractC46506w0M153111b = residencyDetailsInput.m153111b()) == null) ? null : abstractC46506w0M153111b.m146515a());
    }

    @NotNull
    /* renamed from: m4 */
    public final InterfaceC5625s0<ResidencyData> m1180m4() {
        return this.residencyUpdateState;
    }

    @NotNull
    /* renamed from: n4 */
    public final List<OfferIdentityInput> m1181n4() {
        return this.selectedInsuranceOffers;
    }

    @NotNull
    /* renamed from: o4 */
    public final InterfaceC5605i0<String> m1182o4() {
        return this.toastMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: p4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1183p4(p390ku.InsurtechRadioGroupWrapper r6, p518pu.UpdateInsurtechMutation.UpdateInsurtechOffer r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof a92.C0384h0.d
            if (r0 == 0) goto L13
            r0 = r8
            a92.h0$d r0 = (a92.C0384h0.d) r0
            int r1 = r0.f1857g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1857g = r1
            goto L18
        L13:
            a92.h0$d r0 = new a92.h0$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f1855e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f1857g
            java.lang.String r3 = "Invalid Message"
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r5 = r0.f1854d
            a92.h0 r5 = (a92.C0384h0) r5
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L30
            goto L9f
        L30:
            r6 = move-exception
            goto L96
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.m122984b(r8)
            ku.e6$a r6 = r6.getAction()
            ku.p r6 = r6.getInsurtechActionFragment()
            ku.kb r6 = r6.getInsurtechUpdateOfferAction()
            r8 = 0
            if (r6 == 0) goto L51
            java.lang.String r6 = r6.getSuccessMessage()
            goto L52
        L51:
            r6 = r8
        L52:
            if (r6 == 0) goto Laa
            int r2 = r6.length()
            if (r2 != 0) goto L5b
            goto Laa
        L5b:
            if (r7 == 0) goto L62
            java.lang.String r2 = r7.getMessage()
            goto L63
        L62:
            r2 = r8
        L63:
            if (r2 == 0) goto La2
            int r2 = r2.length()
            if (r2 != 0) goto L6c
            goto La2
        L6c:
            boolean r2 = r5.isCompactEnabled     // Catch: java.lang.Exception -> L30
            if (r2 == 0) goto L71
            goto L89
        L71:
            jr3.a r6 = jr3.C37921a.m113653e(r6)     // Catch: java.lang.Exception -> L30
            java.lang.String r2 = "domain_price"
            if (r7 == 0) goto L7d
            java.lang.String r8 = r7.getMessage()     // Catch: java.lang.Exception -> L30
        L7d:
            jr3.a r6 = r6.m113662l(r2, r8)     // Catch: java.lang.Exception -> L30
            java.lang.CharSequence r6 = r6.m113657b()     // Catch: java.lang.Exception -> L30
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> L30
        L89:
            aw3.d0<java.lang.String> r7 = r5._toastMessage     // Catch: java.lang.Exception -> L30
            r0.f1854d = r5     // Catch: java.lang.Exception -> L30
            r0.f1857g = r4     // Catch: java.lang.Exception -> L30
            java.lang.Object r5 = r7.emit(r6, r0)     // Catch: java.lang.Exception -> L30
            if (r5 != r1) goto L9f
            return r1
        L96:
            java.lang.String r6 = r6.getMessage()
            if (r6 == 0) goto L9f
            r5.m1144D4(r3, r6)
        L9f:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        La2:
            java.lang.String r6 = "UpdateInsurtechOffer Message null or empty for adding insurance"
            r5.m1144D4(r3, r6)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        Laa:
            java.lang.String r6 = "InvalidData"
            java.lang.String r7 = "Toast Message null or empty for adding insurance"
            r5.m1144D4(r6, r7)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.C0384h0.m1183p4(ku.e6, pu.b$e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: q4 */
    public final Object m1184q4(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, UpdateInsurtechMutation.UpdateInsurtechOffer updateInsurtechOffer, Continuation<? super Unit> continuation) {
        InsurtechRadioButton insurtechRadioButton;
        InsurtechShoppingRadioButton insurtechShoppingRadioButton;
        InsurtechShoppingRadioButton.Action action;
        InsurtechActionFragment insurtechActionFragment;
        InsurtechUpdateOfferAction insurtechUpdateOfferAction;
        InsurtechUpdateOfferAction insurtechUpdateOfferAction2;
        boolean z14 = this.isCompactEnabled;
        String successMessage = null;
        if ((z14 || this.isBigBatchEnabled) && updateInsurtechOffer != null) {
            InsurtechRadioGroup.Option option = (InsurtechRadioGroup.Option) CollectionsKt.m123365x0(insurtechRadioGroupWrapper.getInsurtechRadioGroup().getInsurtechRadioGroup().m131693a(), 1);
            if (option != null && (insurtechRadioButton = option.getInsurtechRadioButton()) != null && (insurtechShoppingRadioButton = insurtechRadioButton.getInsurtechShoppingRadioButton()) != null && (action = insurtechShoppingRadioButton.getAction()) != null && (insurtechActionFragment = action.getInsurtechActionFragment()) != null && (insurtechUpdateOfferAction = insurtechActionFragment.getInsurtechUpdateOfferAction()) != null) {
                successMessage = insurtechUpdateOfferAction.getSuccessMessage();
            }
        } else if (!z14 && !this.isRightCTAEnabled && (insurtechUpdateOfferAction2 = insurtechRadioGroupWrapper.getAction().getInsurtechActionFragment().getInsurtechUpdateOfferAction()) != null) {
            successMessage = insurtechUpdateOfferAction2.getRemoveInsurtechOfferConfirmationMessage();
        }
        if (successMessage != null && successMessage.length() != 0) {
            Object objEmit = this._toastMessage.emit(successMessage, continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
        if (!this.isCompactEnabled || !Intrinsics.m123810e(this.compactViewType.getValue(), "COMPACT_INITIAL_VIEW")) {
            m1144D4("InvalidData", "Toast Message null or empty for removing insurance");
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* renamed from: r4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1185r4(vj0.InterfaceC77835d r13, java.util.List<p518pu.UpdateInsurtechMutation.Signal> r14, java.lang.Throwable r15) {
        /*
            r12 = this;
            r0 = 0
            if (r15 == 0) goto Lc
            java.lang.Class r1 = r15.getClass()
            java.lang.String r1 = r1.getSimpleName()
            goto Ld
        Lc:
            r1 = r0
        Ld:
            java.lang.String r2 = "ApolloNetworkException"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            java.lang.String r2 = "insurance"
            if (r1 != 0) goto L29
            if (r15 == 0) goto L21
            java.lang.Class r0 = r15.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L21:
            java.lang.String r1 = "ApolloHttpException"
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
            if (r0 == 0) goto L42
        L29:
            jm1.v0 r0 = new jm1.v0
            jm1.n1 r5 = jm1.EnumC37258n1.f143139d
            java.lang.String r9 = r12.bookingIdentifierId
            jm1.a2 r3 = new jm1.a2
            r10 = 17
            r11 = 0
            r4 = 0
            java.lang.String r6 = "ApolloNetworkException"
            r8 = 0
            r7 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.<init>(r2, r3)
            r13.publish(r0)
        L42:
            if (r14 == 0) goto L9d
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L4a:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L9d
            java.lang.Object r15 = r14.next()
            pu.b$d r15 = (p518pu.UpdateInsurtechMutation.Signal) r15
            ru.j r0 = r15.getInsurtechSignal()
            md0.if3 r0 = r0.getSignal()
            jm1.d r0 = jm1.C37277u.m111458a(r0)
            java.lang.String r0 = r0.name()
            java.lang.String r1 = "OPERATION_FAILED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r1)
            if (r0 == 0) goto L71
            r12.m1154Q4()
        L71:
            jm1.t1 r0 = new jm1.t1
            jm1.u1 r1 = new jm1.u1
            ru.j r3 = r15.getInsurtechSignal()
            md0.if3 r3 = r3.getSignal()
            jm1.d r3 = jm1.C37277u.m111458a(r3)
            ru.j r15 = r15.getInsurtechSignal()
            java.util.List r15 = r15.m207074a()
            java.lang.String r4 = "domainInfoList"
            kotlin.Pair r15 = kotlin.TuplesKt.m122991a(r4, r15)
            java.util.Map r15 = kotlin.collections.C41076s.m123584f(r15)
            r1.<init>(r3, r15)
            r0.<init>(r2, r1)
            r13.publish(r0)
            goto L4a
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.C0384h0.m1185r4(vj0.d, java.util.List, java.lang.Throwable):void");
    }

    /* renamed from: t4 */
    public final void m1186t4(@NotNull InterfaceC74589u telemetryProvider, @NotNull ContextInput contextInput, @NotNull String checkoutSessionId, @NotNull xr1 insurtechClientId, @NotNull xx1 lineOfBusinessDomain, @NotNull AbstractC46506w0<ResidencyDetailsInput> residencyDetails, @NotNull AbstractC46506w0<? extends m53> residencyState, String insurtechUpdateFallbackError, @NotNull InsurtechUpdateProductSelectionData insurtechUpdateActionData, boolean isDynamicErrorUpdateEnabled, boolean isHybridControlEnabled, boolean isCompactEnabled, boolean isBigBatchEnabled, boolean isRightCTAEnabled) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(insurtechClientId, "insurtechClientId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(residencyDetails, "residencyDetails");
        Intrinsics.checkNotNullParameter(residencyState, "residencyState");
        Intrinsics.checkNotNullParameter(insurtechUpdateActionData, "insurtechUpdateActionData");
        this.telemetryProvider = telemetryProvider;
        this.checkoutSessionId = checkoutSessionId;
        this.insurtechClientId = insurtechClientId;
        this.lineOfBusiness = lineOfBusinessDomain;
        this.insurtechUpdateFallbackError = insurtechUpdateFallbackError;
        this._residencyUpdateState.setValue(new ResidencyData(residencyDetails.m146515a(), residencyState.m146515a(), false, 4, null));
        this.contextInput = contextInput;
        this.insurtechUpdateActionData = insurtechUpdateActionData;
        this.isDynamicErrorUpdateEnabled = isDynamicErrorUpdateEnabled;
        this.isHybridControlEnabled = isHybridControlEnabled;
        this.isCompactEnabled = isCompactEnabled;
        this.isBigBatchEnabled = isBigBatchEnabled;
        this.isRightCTAEnabled = isRightCTAEnabled;
    }

    @NotNull
    /* renamed from: u4 */
    public final Triple<InsurtechNudgeAcceptanceView, InsurtechNudgeRejectedView, InsurtechNudgeRejectedCollapsedView> m1187u4(@NotNull InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers) {
        InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView;
        InsurtechNudgeRejectedView insurtechNudgeRejectedView;
        Intrinsics.checkNotNullParameter(shopInsurtechOffers, "shopInsurtechOffers");
        List<InsuranceQuery.View> listM190530o = shopInsurtechOffers.m190530o();
        InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView = null;
        if (listM190530o != null) {
            insurtechNudgeAcceptanceView = null;
            for (InsuranceQuery.View view : listM190530o) {
                if (view.getInsurtechViewModule().getInsurtechNudgeAcceptanceView() != null) {
                    insurtechNudgeAcceptanceView = view.getInsurtechViewModule().getInsurtechNudgeAcceptanceView();
                }
            }
        } else {
            insurtechNudgeAcceptanceView = null;
        }
        List<InsuranceQuery.View> listM190530o2 = shopInsurtechOffers.m190530o();
        if (listM190530o2 != null) {
            insurtechNudgeRejectedView = null;
            for (InsuranceQuery.View view2 : listM190530o2) {
                if (view2.getInsurtechViewModule().getInsurtechNudgeRejectedView() != null) {
                    insurtechNudgeRejectedView = view2.getInsurtechViewModule().getInsurtechNudgeRejectedView();
                }
            }
        } else {
            insurtechNudgeRejectedView = null;
        }
        List<InsuranceQuery.View> listM190530o3 = shopInsurtechOffers.m190530o();
        if (listM190530o3 != null) {
            for (InsuranceQuery.View view3 : listM190530o3) {
                if (view3.getInsurtechViewModule().getInsurtechNudgeRejectedCollapsedView() != null) {
                    insurtechNudgeRejectedCollapsedView = view3.getInsurtechViewModule().getInsurtechNudgeRejectedCollapsedView();
                }
            }
        }
        return new Triple<>(insurtechNudgeAcceptanceView, insurtechNudgeRejectedView, insurtechNudgeRejectedCollapsedView);
    }

    /* renamed from: v4 */
    public final void m1188v4(String actionReason) {
        ContextInput contextInput;
        AbstractC46506w0 abstractC46506w0M146517a;
        AbstractC46506w0 abstractC46506w0M146517a2;
        this.insuranceQueryActionReason = actionReason;
        ContextInput contextInput2 = this.contextInput;
        String str = null;
        if (contextInput2 == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        } else {
            contextInput = contextInput2;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String str2 = this.checkoutSessionId;
        if (str2 == null) {
            Intrinsics.m123828w("checkoutSessionId");
        } else {
            str = str2;
        }
        AbstractC46506w0.Present presentM146518b = companion.m146518b(str);
        xr1 xr1Var = this.insurtechClientId;
        ResidencyDetailsInput residencyDetailsInput = this.residencyUpdateState.getValue().getResidencyDetailsInput();
        if (residencyDetailsInput == null || (abstractC46506w0M146517a = companion.m146518b(residencyDetailsInput)) == null) {
            abstractC46506w0M146517a = companion.m146517a();
        }
        AbstractC46506w0 abstractC46506w0 = abstractC46506w0M146517a;
        m53 residencyState = this.residencyUpdateState.getValue().getResidencyState();
        if (residencyState == null || (abstractC46506w0M146517a2 = companion.m146518b(residencyState)) == null) {
            abstractC46506w0M146517a2 = companion.m146517a();
        }
        InterfaceC0087n.a.m243a(this.sharedUIQueryViewModel, new InsuranceQuery(contextInput, presentM146518b, abstractC46506w0, xr1Var, abstractC46506w0M146517a2), null, null, false, 14, null);
    }

    /* renamed from: x4, reason: from getter */
    public final boolean getIsDynamicErrorUpdateEnabled() {
        return this.isDynamicErrorUpdateEnabled;
    }

    /* renamed from: y4 */
    public final boolean m1190y4(String value) {
        return this.insurtechCache.getIsInsuranceTaken() == null && !C21383b.m62774h(value);
    }

    /* renamed from: z4 */
    public final boolean m1191z4(InsuranceQuery.ShopInsurtechOffers data) {
        return data.m190519d().isEmpty() && data.getHeading().length() == 0 && data.getBadge() == null && data.getResidencyCard() == null;
    }
}

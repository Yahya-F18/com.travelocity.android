package fa2;

import aa2.C0420d;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ba2.C6278f;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import da2.C21451b;
import du3.C23268a;
import fa2.C26672k0;
import ga2.PostPurchaseBannerData;
import ga2.PostPurchaseUI;
import h92.C31608k1;
import i92.C33921a;
import i92.C33923c;
import i92.C33925e;
import ja2.C36352b;
import java.util.List;
import ka2.C39013g;
import ke.ClientSideAnalytics;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import l92.EnumC43316g;
import l92.EnumC43317h;
import m92.C46448q;
import ma2.AbstractC46536u;
import ma2.C46516a;
import ma2.C46517b;
import ma2.C46530o;
import ma2.C46531p;
import ma2.C46532q;
import ma2.C46535t;
import ma2.ComponentStates;
import ma2.EnumC46518c;
import ma2.EnumC46528m;
import ma2.EnumC46529n;
import ma2.EnumC46537v;
import ma2.PaymentModuleStatusSignal;
import ma2.PaymentTokenizationResultSignal;
import ma2.PaymentTokenizationSignal;
import ma2.PaymentValidationResultSignal;
import ma2.PostPurchaseBannerPayload;
import ma2.PostPurchaseScrollUISignal;
import ma2.PostPurchaseScrollUISignalData;
import md0.ContextInput;
import md0.ResidencyDetailsInput;
import md0.ak2;
import md0.m53;
import md0.um0;
import md0.xx1;
import md0.yr1;
import na2.C53900d;
import nu.InsurtechClickstreamAnalytics;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechCustomError;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechCompletePurchaseAction;
import p390ku.InsurtechDialog;
import p390ku.InsurtechModuleHeading;
import p390ku.InsurtechPageLevelInfoFragment;
import p390ku.InsurtechPriceSummary;
import p390ku.InsurtechPrimaryButtonFragment;
import p390ku.InsurtechProductSelectAction;
import p390ku.InsurtechTestimonialFragment;
import p390ku.InsurtechUrgencySection;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p653uu.PostPurchaseInsurtechShoppingQuery;
import p662v4.C77246a;
import p716wu.InsurtechPrimaryProductDetails;
import p92.C59779a;
import pq1.C60875j;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import y82.C85002e0;

/* compiled from: PostPurchaseInsurtechShopping.kt */
@Metadata(m122959d1 = {"\u0000î\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0001\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aÊ\u0001\u0010 \u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0003¢\u0006\u0004\b \u0010!\u001am\u0010\"\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\"\u0010#\u001ak\u0010%\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b%\u0010&\u001a\u0087\u0001\u0010/\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b/\u00100\u001a°\u0001\u00107\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u00002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010\u001e\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0001¢\u0006\u0004\b7\u00108\u001a!\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b;\u0010<\u001a!\u0010=\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b=\u0010<\u001a!\u0010>\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b>\u0010<\u001a!\u0010?\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b?\u0010<\u001a\u001f\u0010@\u001a\u00020\t2\u0006\u0010:\u001a\u0002092\u0006\u0010\u0005\u001a\u00020\u0000H\u0003¢\u0006\u0004\b@\u0010A\u001a%\u0010F\u001a\u00020\t2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0)2\u0006\u0010E\u001a\u00020DH\u0003¢\u0006\u0004\bF\u0010G\u001aC\u0010Q\u001a\u00020\t2\u0006\u0010I\u001a\u00020H2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010P\u001a\u00020OH\u0003¢\u0006\u0004\bQ\u0010R\u001aW\u0010U\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010:\u001a\u0002092\u0006\u0010K\u001a\u00020J2\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010E\u001a\u00020D2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bU\u0010V\u001ax\u0010_\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010:\u001a\u0002092(\u0010[\u001a$\u0012\u0004\u0012\u00020X\u0012\u0006\u0012\u0004\u0018\u00010Y\u0012\f\u0012\n\u0012\u0004\u0012\u00020Z\u0018\u00010)\u0012\u0004\u0012\u00020\t0W2!\u0010^\u001a\u001d\u0012\u0013\u0012\u00110\\¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(]\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b_\u0010`\u001a'\u0010a\u001a\u0002032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00106\u001a\u0002052\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010c\u001a\u00020\t2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bc\u0010d\u001an\u0010h\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010e\u001a\u00020\u00002\u0006\u0010P\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010K\u001a\u00020J2\b\u0010g\u001a\u0004\u0018\u00010f2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\bh\u0010i\u001a9\u0010k\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010K\u001a\u00020J2\u0006\u0010P\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010j\u001a\u00020OH\u0002¢\u0006\u0004\bk\u0010l\u001a1\u0010m\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010K\u001a\u00020J2\u0006\u0010P\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\bm\u0010n\u001a1\u0010o\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010K\u001a\u00020J2\u0006\u0010P\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\bo\u0010n\u001a;\u0010p\u001a\u00020\t2\b\u0010N\u001a\u0004\u0018\u00010\u00002\b\u0010$\u001a\u0004\u0018\u00010\u00002\u0006\u0010K\u001a\u00020J2\u0006\u0010P\u001a\u00020O2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\bp\u0010q\u001a3\u0010w\u001a\u00020\t2\u0006\u0010K\u001a\u00020J2\u0006\u0010s\u001a\u00020r2\u0006\u0010t\u001a\u00020\u00002\n\b\u0002\u0010v\u001a\u0004\u0018\u00010uH\u0002¢\u0006\u0004\bw\u0010x\u001au\u0010{\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u00106\u001a\u0002052\n\b\u0002\u0010y\u001a\u0004\u0018\u00010X2\u0010\b\u0002\u0010z\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010)2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010K\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\b{\u0010|\u001aa\u0010\u007f\u001a\u00020\t2\b\u0010}\u001a\u0004\u0018\u00010\u00002\b\u0010e\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00002\b\u0010~\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00122!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001aZ\u0010\u0083\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u000f\u0010\u0082\u0001\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010)2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a.\u0010\u0086\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0007\u0010\u0081\u0001\u001a\u00020\u00002\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a.\u0010\u0088\u0001\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u00002\b\u0010N\u001a\u0004\u0018\u00010\u00002\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u008f\u0001²\u0006\u000e\u0010\u001b\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00008\n@\nX\u008a\u008e\u0002²\u0006\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020H8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010N\u001a\u0004\u0018\u00010\u00008\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u008e\u0001\u001a\u00020O8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "tripId", "Lmd0/xx1;", "lob", "source", "paymentUrl", "Lmd0/ak2;", "packageType", "Lkotlin/Function1;", "", "navigateToTrips", "Lkotlin/ParameterName;", "name", "bookingTripId", "navigateToConfirmation", "redirectToWebView", "Lkotlin/Function0;", "onInsurtechShoppingLoaded", "Lna2/d;", "insurtechViewModel", "d0", "(Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;Lmd0/ak2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lna2/d;Landroidx/compose/runtime/a;II)V", "Lga2/c;", "insurtechUI", "Ltz2/v;", "tracking", "Lma2/c;", "paymentModuleLoaded", "Ltz2/u;", "telemetryProvider", "viewModel", "onPageReload", "j0", "(Lga2/c;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;Ltz2/v;Lmd0/ak2;Lma2/c;Ltz2/u;Lna2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "o0", "(Lga2/c;Ljava/lang/String;Lmd0/xx1;Ltz2/v;Ltz2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "bannerId", "r0", "(Lga2/c;Ljava/lang/String;Lmd0/xx1;Ltz2/v;Ltz2/u;Lna2/d;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lnu/q;", "errorAnalyticData", "", "Luz2/b;", "errors", "", "throwable", "errorType", "t0", "(Ljava/lang/String;Lmd0/xx1;Ltz2/v;Ltz2/u;Lnu/q;Ljava/util/List;Ljava/lang/Throwable;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Luu/b$g;", "shoppingData", "Lma2/l;", "componentsState", "Lma2/m;", "actionReason", "J", "(Lga2/c;Luu/b$g;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ltz2/v;Ltz2/u;Ljava/lang/String;Ljava/lang/String;Lma2/l;Lma2/m;Lna2/d;Lmd0/ak2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "Lma2/n;", "state", "D", "(Lma2/n;Luu/b$g;Landroidx/compose/runtime/a;I)V", "x0", "m0", "v0", "b0", "(Lma2/n;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lku/q4$b;", "dialogs", "Lp92/a;", "loaderDialogHandler", "B", "(Ljava/util/List;Lp92/a;Landroidx/compose/runtime/a;I)V", "Lga2/a;", "bannerData", "Lvj0/d;", "signalProvider", "Landroidx/compose/foundation/ScrollState;", "scrollState", "selectedProductId", "", "isSingleProductView", "y", "(Lga2/a;Luu/b$g;Lvj0/d;Landroidx/compose/foundation/ScrollState;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Lku/p;", "onCompletePurchaseClicked", "F", "(Luu/b$g;Lma2/n;Lvj0/d;Ljava/lang/String;Lna2/d;Lp92/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function3;", "Lmd0/l53;", "Lmd0/m53;", "Lku/cc$b;", "onResidencyChange", "Lku/t5;", "action", "onSelectButtonClicked", "W", "(Luu/b$g;Ljava/lang/String;Lma2/n;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "b1", "(Lga2/c;Lma2/m;Lma2/c;)Lma2/l;", "R0", "(Lvj0/d;)V", "edgeToken", "Lku/c1;", "insurtechCompletePurchaseAction", "U0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLna2/d;Lvj0/d;Lku/c1;Lkotlin/jvm/functions/Function1;)V", "isValid", "P0", "(Ljava/lang/String;Lvj0/d;ZLna2/d;Z)V", "W0", "(Ljava/lang/String;Lvj0/d;ZLna2/d;)V", "V0", "T0", "(Ljava/lang/String;Ljava/lang/String;Lvj0/d;ZLna2/d;)V", "Lma2/v;", "signalType", "moduleName", "", "payload", "X0", "(Lvj0/d;Lma2/v;Ljava/lang/String;Ljava/lang/Object;)V", "residencyDetailsInput", "residencyChangeAnalytics", "N0", "(Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ltz2/u;Lna2/d;Lma2/m;Lmd0/l53;Ljava/util/List;Lmd0/ak2;Lvj0/d;)V", "insuranceRecordId", "productId", "S0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lna2/d;Lkotlin/jvm/functions/Function1;)V", "eventName", "analytics", "Z0", "(Ltz2/v;Ljava/lang/String;Ltz2/u;Ljava/util/List;Ljava/util/List;Ljava/lang/Throwable;)V", "insurtechClickstreamAnalytics", "Q0", "(Ltz2/v;Ljava/lang/String;Lnu/q;)V", "M0", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "selectedProduct", "completePurchaseAction", "Lku/i5;", "selectedPriceSummary", "hasError", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fa2.k0 */
/* loaded from: classes19.dex */
public final class C26672k0 {

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$BannerComponent$1$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fa2.k0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97324d;

        /* renamed from: e */
        public /* synthetic */ Object f97325e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f97326f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f97327g;

        /* renamed from: h */
        public final /* synthetic */ ScrollState f97328h;

        /* compiled from: PostPurchaseInsurtechShopping.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$BannerComponent$1$1$1$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {830}, m123677m = "invokeSuspend")
        /* renamed from: fa2.k0$a$a, reason: collision with other inner class name */
        public static final class C89682a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f97329d;

            /* renamed from: e */
            public final /* synthetic */ C46532q f97330e;

            /* renamed from: f */
            public final /* synthetic */ ScrollState f97331f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89682a(C46532q c46532q, ScrollState scrollState, Continuation<? super C89682a> continuation) {
                super(2, continuation);
                this.f97330e = c46532q;
                this.f97331f = scrollState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89682a(this.f97330e, this.f97331f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f97329d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (Intrinsics.m123810e(this.f97330e.getModuleName(), "error_banner")) {
                        ScrollState scrollState = this.f97331f;
                        this.f97329d = 1;
                        if (ScrollState.m6674g(scrollState, 0, null, this, 2, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89682a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f97326f = interfaceC77835d;
            this.f97327g = interfaceC84103o0;
            this.f97328h = scrollState;
        }

        /* renamed from: n */
        public static final Unit m79164n(InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState, C46532q c46532q) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C89682a(c46532q, scrollState, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f97326f, this.f97327g, this.f97328h, continuation);
            aVar.f97325e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97324d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f97325e;
            InterfaceC77835d interfaceC77835d = this.f97326f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f97327g;
            final ScrollState scrollState = this.f97328h;
            Function1 function1 = new Function1() { // from class: fa2.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.a.m79164n(interfaceC84103o02, scrollState, (C46532q) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C46532q.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechPriceSummaryComponent$1$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fa2.k0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97332d;

        /* renamed from: e */
        public final /* synthetic */ String f97333e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseInsurtechShoppingQuery.InsurtechShopping f97334f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<InsurtechPriceSummary> f97335g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC53449i1<InsurtechPriceSummary> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f97333e = str;
            this.f97334f = insurtechShopping;
            this.f97335g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f97333e, this.f97334f, this.f97335g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
            InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
            List<InsurtechPageLevelInfoFragment.PriceSummary> listM132492e;
            InsurtechPrimaryButtonFragment.ButtonAction buttonAction;
            InsurtechActionFragment insurtechActionFragment;
            InsurtechCompletePurchaseAction insurtechCompletePurchaseAction;
            C23268a.m68194g();
            if (this.f97332d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f97333e == null) {
                C26672k0.m79071H(this.f97335g, null);
            } else {
                PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping = this.f97334f;
                if (insurtechShopping != null && (pageLevelInfo = insurtechShopping.getPageLevelInfo()) != null && (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) != null && (listM132492e = insurtechPageLevelInfoFragment.m132492e()) != null) {
                    String str = this.f97333e;
                    InterfaceC53449i1<InsurtechPriceSummary> interfaceC53449i1 = this.f97335g;
                    for (InsurtechPageLevelInfoFragment.PriceSummary priceSummary : listM132492e) {
                        InsurtechPrimaryButtonFragment insurtechPrimaryButtonFragment = priceSummary.getInsurtechPriceSummary().getPrimaryAction().getInsurtechButtonFragment().getInsurtechPrimaryButtonFragment();
                        if (Intrinsics.m123810e((insurtechPrimaryButtonFragment == null || (buttonAction = insurtechPrimaryButtonFragment.getButtonAction()) == null || (insurtechActionFragment = buttonAction.getInsurtechActionFragment()) == null || (insurtechCompletePurchaseAction = insurtechActionFragment.getInsurtechCompletePurchaseAction()) == null) ? null : insurtechCompletePurchaseAction.getId(), str)) {
                            C26672k0.m79071H(interfaceC53449i1, priceSummary.getInsurtechPriceSummary());
                        }
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechPriceSummaryComponent$2$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fa2.k0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97336d;

        /* renamed from: e */
        public /* synthetic */ Object f97337e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f97338f;

        /* renamed from: g */
        public final /* synthetic */ C53900d f97339g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, C53900d c53900d, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f97338f = interfaceC77835d;
            this.f97339g = c53900d;
        }

        /* renamed from: n */
        public static final Unit m79166n(C53900d c53900d, C46517b c46517b) {
            c53900d.m168899Q3(c46517b.getPayload());
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f97338f, this.f97339g, continuation);
            cVar.f97337e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97336d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f97337e;
            InterfaceC77835d interfaceC77835d = this.f97338f;
            final C53900d c53900d = this.f97339g;
            Function1 function1 = new Function1() { // from class: fa2.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.c.m79166n(c53900d, (C46517b) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C46517b.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingBody$2$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fa2.k0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97340d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f97341e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseInsurtechShoppingQuery.InsurtechShopping f97342f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f97343g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ScrollState scrollState, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC77835d interfaceC77835d, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f97341e = scrollState;
            this.f97342f = insurtechShopping;
            this.f97343g = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f97341e, this.f97342f, this.f97343g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PostPurchaseScrollUISignalData postPurchaseScrollUISignalData;
            PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
            InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
            InsurtechPageLevelInfoFragment.Heading heading;
            InsurtechModuleHeading insurtechModuleHeading;
            C23268a.m68194g();
            if (this.f97340d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f97341e.m6678j() > 200) {
                PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping = this.f97342f;
                postPurchaseScrollUISignalData = new PostPurchaseScrollUISignalData((insurtechShopping == null || (pageLevelInfo = insurtechShopping.getPageLevelInfo()) == null || (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) == null || (heading = insurtechPageLevelInfoFragment.getHeading()) == null || (insurtechModuleHeading = heading.getInsurtechModuleHeading()) == null) ? null : insurtechModuleHeading.getHeading(), false, 2, null);
            } else {
                postPurchaseScrollUISignalData = new PostPurchaseScrollUISignalData(null, false, 2, null);
            }
            C26672k0.m79104X0(this.f97343g, EnumC46537v.f186647j, "insurance_shopping_component", postPurchaseScrollUISignalData);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingBody$3$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fa2.k0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97344d;

        /* renamed from: e */
        public final /* synthetic */ String f97345e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f97346f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<PostPurchaseBannerData> f97347g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, InterfaceC77835d interfaceC77835d, InterfaceC53449i1<PostPurchaseBannerData> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f97345e = str;
            this.f97346f = interfaceC77835d;
            this.f97347g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f97345e, this.f97346f, this.f97347g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97344d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f97345e == null) {
                C26672k0.m79089Q(this.f97347g, new PostPurchaseBannerData(false, null, 2, null));
            }
            if (this.f97345e != null) {
                C26672k0.m79104X0(this.f97346f, EnumC46537v.f186641d, "insurance_shopping_component", new PostPurchaseBannerPayload(this.f97345e));
                C26672k0.m79106Y0(this.f97346f, EnumC46537v.f186643f, "error_banner", null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingBody$4$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fa2.k0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97348d;

        /* renamed from: e */
        public final /* synthetic */ EnumC46528m f97349e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseUI f97350f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f97351g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f97352h;

        /* renamed from: i */
        public final /* synthetic */ String f97353i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f97354j;

        /* renamed from: k */
        public final /* synthetic */ ak2 f97355k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC74590v f97356l;

        /* renamed from: m */
        public final /* synthetic */ PostPurchaseInsurtechShoppingQuery.InsurtechShopping f97357m;

        /* renamed from: n */
        public final /* synthetic */ C53900d f97358n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EnumC46528m enumC46528m, PostPurchaseUI postPurchaseUI, Function0<Unit> function0, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, ak2 ak2Var, InterfaceC74590v interfaceC74590v, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, C53900d c53900d, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f97349e = enumC46528m;
            this.f97350f = postPurchaseUI;
            this.f97351g = function0;
            this.f97352h = interfaceC74589u;
            this.f97353i = str;
            this.f97354j = xx1Var;
            this.f97355k = ak2Var;
            this.f97356l = interfaceC74590v;
            this.f97357m = insurtechShopping;
            this.f97358n = c53900d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f97349e, this.f97350f, this.f97351g, this.f97352h, this.f97353i, this.f97354j, this.f97355k, this.f97356l, this.f97357m, this.f97358n, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String rawValue;
            PostPurchaseInsurtechShoppingQuery.ShoppingCarousel shoppingCarousel;
            PostPurchaseInsurtechShoppingQuery.OnInsurtechShoppingCarouselSection onInsurtechShoppingCarouselSection;
            PostPurchaseInsurtechShoppingQuery.Analytics analytics;
            C23268a.m68194g();
            if (this.f97348d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f97349e == EnumC46528m.f186621e && (this.f97350f.m86909a() instanceof AbstractC76863d.Success)) {
                this.f97351g.invoke();
                C33925e c33925e = C33925e.f128563a;
                InterfaceC74589u interfaceC74589u = this.f97352h;
                Pair pairM122991a = TuplesKt.m122991a("TripId", this.f97353i);
                Pair pairM122991a2 = TuplesKt.m122991a("LOB", this.f97354j.getRawValue());
                ak2 ak2Var = this.f97355k;
                if (ak2Var == null || (rawValue = ak2Var.getRawValue()) == null) {
                    rawValue = "";
                }
                c33925e.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_success", C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("PackageType", rawValue))));
                InterfaceC74590v interfaceC74590v = this.f97356l;
                PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping = this.f97357m;
                C26672k0.m79090Q0(interfaceC74590v, "insurance_module.presented", (insurtechShopping == null || (shoppingCarousel = insurtechShopping.getShoppingCarousel()) == null || (onInsurtechShoppingCarouselSection = shoppingCarousel.getOnInsurtechShoppingCarouselSection()) == null || (analytics = onInsurtechShoppingCarouselSection.getAnalytics()) == null) ? null : analytics.getInsurtechClickstreamAnalytics());
            }
            if (this.f97349e == EnumC46528m.f186620d && (this.f97350f.m86909a() instanceof AbstractC76863d.Success)) {
                C26672k0.m79111a1(this.f97356l, "insurance_residency.selected", this.f97352h, this.f97358n.m168896N3(), null, null, 48, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingBody$5$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fa2.k0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97359d;

        /* renamed from: e */
        public /* synthetic */ Object f97360e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f97361f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<PostPurchaseBannerData> f97362g;

        /* renamed from: h */
        public final /* synthetic */ C53900d f97363h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<String> f97364i;

        /* renamed from: j */
        public final /* synthetic */ String f97365j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f97366k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<InsurtechCompletePurchaseAction> f97367l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC77835d interfaceC77835d, InterfaceC53449i1<PostPurchaseBannerData> interfaceC53449i1, C53900d c53900d, InterfaceC53449i1<String> interfaceC53449i12, String str, Function1<? super String, Unit> function1, InterfaceC53449i1<InsurtechCompletePurchaseAction> interfaceC53449i13, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f97361f = interfaceC77835d;
            this.f97362g = interfaceC53449i1;
            this.f97363h = c53900d;
            this.f97364i = interfaceC53449i12;
            this.f97365j = str;
            this.f97366k = function1;
            this.f97367l = interfaceC53449i13;
        }

        /* renamed from: C */
        public static final Unit m79167C(InterfaceC53449i1 interfaceC53449i1, C46531p c46531p) {
            C26672k0.m79089Q(interfaceC53449i1, new PostPurchaseBannerData(false, null, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: D */
        public static final Unit m79168D(C53900d c53900d, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, PaymentValidationResultSignal paymentValidationResultSignal) {
            C26672k0.m79088P0(C26672k0.m79079L(interfaceC53449i1), interfaceC77835d, c53900d.get_isSingleProductView(), c53900d, paymentValidationResultSignal.getPayload().booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: E */
        public static final Unit m79169E(C53900d c53900d, String str, InterfaceC77835d interfaceC77835d, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, PaymentTokenizationResultSignal paymentTokenizationResultSignal) {
            if (paymentTokenizationResultSignal.getPayload().m146538c()) {
                C26672k0.m79098U0(str, C26672k0.m79079L(interfaceC53449i1), paymentTokenizationResultSignal.getPayload().m146536a(), c53900d.get_isSingleProductView(), c53900d, interfaceC77835d, C26672k0.m79083N(interfaceC53449i12), function1);
            } else {
                boolean z14 = c53900d.get_isSingleProductView();
                C26672k0.m79096T0(C26672k0.m79079L(interfaceC53449i1), paymentTokenizationResultSignal.getPayload().m146537b(), interfaceC77835d, z14, c53900d);
            }
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m79174y(InterfaceC53449i1 interfaceC53449i1, C46535t c46535t) {
            C26672k0.m79089Q(interfaceC53449i1, new PostPurchaseBannerData(true, c46535t.getPayload().getBannerId()));
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f97361f, this.f97362g, this.f97363h, this.f97364i, this.f97365j, this.f97366k, this.f97367l, continuation);
            gVar.f97360e = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97359d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f97360e;
            InterfaceC77835d interfaceC77835d = this.f97361f;
            final InterfaceC53449i1<PostPurchaseBannerData> interfaceC53449i1 = this.f97362g;
            Function1 function1 = new Function1() { // from class: fa2.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.g.m79174y(interfaceC53449i1, (C46535t) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C46535t.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f97361f;
            final InterfaceC53449i1<PostPurchaseBannerData> interfaceC53449i12 = this.f97362g;
            Function1 function12 = new Function1() { // from class: fa2.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.g.m79167C(interfaceC53449i12, (C46531p) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C46531p.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            final InterfaceC77835d interfaceC77835d3 = this.f97361f;
            final C53900d c53900d = this.f97363h;
            final InterfaceC53449i1<String> interfaceC53449i13 = this.f97364i;
            Function1 function13 = new Function1() { // from class: fa2.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.g.m79168D(c53900d, interfaceC77835d3, interfaceC53449i13, (PaymentValidationResultSignal) obj2);
                }
            };
            interfaceC77835d3.subscribe(Reflection.m123839c(PaymentValidationResultSignal.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
            final InterfaceC77835d interfaceC77835d4 = this.f97361f;
            final C53900d c53900d2 = this.f97363h;
            final String str = this.f97365j;
            final Function1<String, Unit> function14 = this.f97366k;
            final InterfaceC53449i1<String> interfaceC53449i14 = this.f97364i;
            final InterfaceC53449i1<InsurtechCompletePurchaseAction> interfaceC53449i15 = this.f97367l;
            Function1 function15 = new Function1() { // from class: fa2.p0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.g.m79169E(c53900d2, str, interfaceC77835d4, function14, interfaceC53449i14, interfaceC53449i15, (PaymentTokenizationResultSignal) obj2);
                }
            };
            interfaceC77835d4.subscribe(Reflection.m123839c(PaymentTokenizationResultSignal.class), interfaceC84103o0, C84060e1.m264496c(), null, function15);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingComponent$1$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fa2.k0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97368d;

        /* renamed from: e */
        public /* synthetic */ Object f97369e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f97370f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f97371g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f97372h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2306b f97373i;

        /* compiled from: PostPurchaseInsurtechShopping.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingComponent$1$1$1$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: fa2.k0$h$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f97374d;

            /* renamed from: e */
            public final /* synthetic */ C46516a f97375e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f97376f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C46516a c46516a, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f97375e = c46516a;
                this.f97376f = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f97375e, this.f97376f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f97374d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C26672k0.m79105Y(this.f97376f, this.f97375e.getPayload().booleanValue());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: PostPurchaseInsurtechShopping.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$InsurtechShoppingComponent$1$1$2$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {944}, m123677m = "invokeSuspend")
        /* renamed from: fa2.k0$h$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f97377d;

            /* renamed from: e */
            public final /* synthetic */ C46532q f97378e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2306b f97379f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C46532q c46532q, InterfaceC2306b interfaceC2306b, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f97378e = c46532q;
                this.f97379f = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f97378e, this.f97379f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f97377d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (Intrinsics.m123810e(this.f97378e.getModuleName(), "insurance_shopping_component")) {
                        InterfaceC2306b interfaceC2306b = this.f97379f;
                        this.f97377d = 1;
                        if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC2306b interfaceC2306b, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f97370f = interfaceC77835d;
            this.f97371g = interfaceC84103o0;
            this.f97372h = interfaceC53449i1;
            this.f97373i = interfaceC2306b;
        }

        /* renamed from: w */
        public static final Unit m79177w(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, C46516a c46516a) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c46516a, interfaceC53449i1, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m79178x(InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, C46532q c46532q) {
            C84086k.m264625d(interfaceC84103o0, null, null, new b(c46532q, interfaceC2306b, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f97370f, this.f97371g, this.f97372h, this.f97373i, continuation);
            hVar.f97369e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97368d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f97369e;
            InterfaceC77835d interfaceC77835d = this.f97370f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f97371g;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f97372h;
            Function1 function1 = new Function1() { // from class: fa2.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.h.m79177w(interfaceC84103o02, interfaceC53449i1, (C46516a) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C46516a.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f97370f;
            final InterfaceC84103o0 interfaceC84103o03 = this.f97371g;
            final InterfaceC2306b interfaceC2306b = this.f97373i;
            Function1 function12 = new Function1() { // from class: fa2.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.h.m79178x(interfaceC84103o03, interfaceC2306b, (C46532q) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C46532q.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$PostPurchaseInsurtechShopping$2$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fa2.k0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97380d;

        /* renamed from: e */
        public /* synthetic */ Object f97381e;

        /* renamed from: f */
        public final /* synthetic */ C53900d f97382f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f97383g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f97384h;

        /* renamed from: i */
        public final /* synthetic */ String f97385i;

        /* renamed from: j */
        public final /* synthetic */ xx1 f97386j;

        /* renamed from: k */
        public final /* synthetic */ String f97387k;

        /* renamed from: l */
        public final /* synthetic */ ak2 f97388l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC77835d f97389m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<EnumC46518c> f97390n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C53900d c53900d, ContextInput contextInput, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, String str2, ak2 ak2Var, InterfaceC77835d interfaceC77835d, InterfaceC53449i1<EnumC46518c> interfaceC53449i1, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f97382f = c53900d;
            this.f97383g = contextInput;
            this.f97384h = interfaceC74589u;
            this.f97385i = str;
            this.f97386j = xx1Var;
            this.f97387k = str2;
            this.f97388l = ak2Var;
            this.f97389m = interfaceC77835d;
            this.f97390n = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final Unit m79180n(InterfaceC53449i1 interfaceC53449i1, PaymentModuleStatusSignal paymentModuleStatusSignal) {
            EnumC46518c enumC46518cM146534a = paymentModuleStatusSignal.getPayload().m146534a();
            EnumC46518c enumC46518c = EnumC46518c.f186600f;
            if (enumC46518cM146534a == enumC46518c) {
                C26672k0.m79124g0(interfaceC53449i1, enumC46518c);
            } else {
                EnumC46518c enumC46518cM146534a2 = paymentModuleStatusSignal.getPayload().m146534a();
                EnumC46518c enumC46518c2 = EnumC46518c.f186599e;
                if (enumC46518cM146534a2 == enumC46518c2) {
                    C26672k0.m79124g0(interfaceC53449i1, enumC46518c2);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f97382f, this.f97383g, this.f97384h, this.f97385i, this.f97386j, this.f97387k, this.f97388l, this.f97389m, this.f97390n, continuation);
            iVar.f97381e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97380d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f97381e;
            this.f97382f.m168890G3(this.f97383g, this.f97384h);
            C26672k0.m79086O0(this.f97385i, this.f97386j, this.f97387k, this.f97384h, this.f97382f, null, null, null, this.f97388l, null, 736, null);
            InterfaceC77835d interfaceC77835d = this.f97389m;
            final InterfaceC53449i1<EnumC46518c> interfaceC53449i1 = this.f97390n;
            Function1 function1 = new Function1() { // from class: fa2.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C26672k0.i.m79180n(interfaceC53449i1, (PaymentModuleStatusSignal) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(PaymentModuleStatusSignal.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fa2.k0$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f97391d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f97392e;

        /* renamed from: f */
        public final /* synthetic */ String f97393f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f97394g;

        /* renamed from: h */
        public final /* synthetic */ C53900d f97395h;

        /* renamed from: i */
        public final /* synthetic */ ak2 f97396i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, C53900d c53900d, ak2 ak2Var) {
            super(0, Intrinsics.Kotlin.class, "onPageReload", "PostPurchaseInsurtechShopping$onPageReload(Ljava/lang/String;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Ljava/lang/String;Lcom/eg/shareduicore/providers/TelemetryProvider;Lcom/eg/shareduicomponents/insurtech/postPurchase/viewmodel/PostPurchaseShoppingViewModel;Lcom/bex/graphqlmodels/type/PackageType;)V", 0);
            this.f97391d = str;
            this.f97392e = xx1Var;
            this.f97393f = str2;
            this.f97394g = interfaceC74589u;
            this.f97395h = c53900d;
            this.f97396i = ak2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C26672k0.m79128i0(this.f97391d, this.f97392e, this.f97393f, this.f97394g, this.f97395h, this.f97396i);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fa2.k0$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f97397d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f97398e;

        /* renamed from: f */
        public final /* synthetic */ String f97399f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f97400g;

        /* renamed from: h */
        public final /* synthetic */ C53900d f97401h;

        /* renamed from: i */
        public final /* synthetic */ ak2 f97402i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, C53900d c53900d, ak2 ak2Var) {
            super(0, Intrinsics.Kotlin.class, "onPageReload", "PostPurchaseInsurtechShopping$onPageReload(Ljava/lang/String;Lcom/bex/graphqlmodels/type/LineOfBusinessDomain;Ljava/lang/String;Lcom/eg/shareduicore/providers/TelemetryProvider;Lcom/eg/shareduicomponents/insurtech/postPurchase/viewmodel/PostPurchaseShoppingViewModel;Lcom/bex/graphqlmodels/type/PackageType;)V", 0);
            this.f97397d = str;
            this.f97398e = xx1Var;
            this.f97399f = str2;
            this.f97400g = interfaceC74589u;
            this.f97401h = c53900d;
            this.f97402i = ak2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C26672k0.m79128i0(this.f97397d, this.f97398e, this.f97399f, this.f97400g, this.f97401h, this.f97402i);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$PostPurchaseInsurtechShoppingComponent$2$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fa2.k0$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97403d;

        /* renamed from: e */
        public final /* synthetic */ EnumC46528m f97404e;

        /* renamed from: f */
        public final /* synthetic */ PostPurchaseUI f97405f;

        /* renamed from: g */
        public final /* synthetic */ C53900d f97406g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f97407h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74589u f97408i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(EnumC46528m enumC46528m, PostPurchaseUI postPurchaseUI, C53900d c53900d, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f97404e = enumC46528m;
            this.f97405f = postPurchaseUI;
            this.f97406g = c53900d;
            this.f97407h = interfaceC74590v;
            this.f97408i = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f97404e, this.f97405f, this.f97406g, this.f97407h, this.f97408i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97403d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f97404e == EnumC46528m.f186620d && (this.f97405f.m86909a() instanceof AbstractC76863d.Error)) {
                List<EGError> listM240754c = ((AbstractC76863d.Error) this.f97405f.m86909a()).m240754c();
                Throwable throwable = ((AbstractC76863d.Error) this.f97405f.m86909a()).getThrowable();
                C26672k0.m79108Z0(this.f97407h, "insurance_residency_selection.failed", this.f97408i, this.f97406g.m168896N3(), listM240754c, throwable);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseInsurtechShoppingKt$ShoppingPageErrorView$1$1", m123675f = "PostPurchaseInsurtechShopping.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fa2.k0$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97409d;

        /* renamed from: e */
        public final /* synthetic */ String f97410e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f97411f;

        /* renamed from: g */
        public final /* synthetic */ String f97412g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f97413h;

        /* renamed from: i */
        public final /* synthetic */ Throwable f97414i;

        /* renamed from: j */
        public final /* synthetic */ List<EGError> f97415j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC74590v f97416k;

        /* renamed from: l */
        public final /* synthetic */ InsurtechClickstreamAnalytics f97417l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, Throwable th4, List<EGError> list, InterfaceC74590v interfaceC74590v, InsurtechClickstreamAnalytics insurtechClickstreamAnalytics, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f97410e = str;
            this.f97411f = xx1Var;
            this.f97412g = str2;
            this.f97413h = interfaceC74589u;
            this.f97414i = th4;
            this.f97415j = list;
            this.f97416k = interfaceC74590v;
            this.f97417l = insurtechClickstreamAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f97410e, this.f97411f, this.f97412g, this.f97413h, this.f97414i, this.f97415j, this.f97416k, this.f97417l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f97409d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C33925e c33925e = C33925e.f128563a;
            Pair pairM122991a = TuplesKt.m122991a("TripId", this.f97410e);
            Pair pairM122991a2 = TuplesKt.m122991a("LOB", this.f97411f.getRawValue());
            yr1.Companion companion = yr1.INSTANCE;
            String rawValue = this.f97412g;
            if (rawValue == null) {
                rawValue = yr1.f206942z.getRawValue();
            }
            C33925e.m100890c(c33925e, this.f97413h, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_failed", C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("CommonErrorType", companion.m162974b(rawValue).toString()))), this.f97414i, this.f97415j, null, 16, null);
            C26672k0.m79090Q0(this.f97416k, "insurance_module.failed", this.f97417l);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseInsurtechShopping.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fa2.k0$n */
    public /* synthetic */ class n {

        /* renamed from: a */
        public static final /* synthetic */ int[] f97418a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f97419b;

        static {
            int[] iArr = new int[EnumC46529n.values().length];
            try {
                iArr[EnumC46529n.f186625e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC46529n.f186626f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC46529n.f186624d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f97418a = iArr;
            int[] iArr2 = new int[EnumC46537v.values().length];
            try {
                iArr2[EnumC46537v.f186642e.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC46537v.f186641d.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC46537v.f186643f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC46537v.f186644g.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC46537v.f186645h.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC46537v.f186646i.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC46537v.f186647j.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            f97419b = iArr2;
        }
    }

    /* renamed from: A */
    public static final Unit m79057A(PostPurchaseBannerData postPurchaseBannerData, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC77835d interfaceC77835d, ScrollState scrollState, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79159y(postPurchaseBannerData, insurtechShopping, interfaceC77835d, scrollState, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m79059B(final List<InsurtechPageLevelInfoFragment.Dialog> list, final C59779a c59779a, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-526817013);
        int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59779a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-526817013, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.BookingLoaderDialog (PostPurchaseInsurtechShopping.kt:796)");
            }
            InsurtechDialog insurtechDialog = null;
            for (InsurtechPageLevelInfoFragment.Dialog dialog : list) {
                if (Intrinsics.m123810e(dialog.get__typename(), "InsurtechDialog") && Intrinsics.m123810e(dialog.getInsurtechDialog().getDialog().get__typename(), "EGDSLoaderDialog") && Intrinsics.m123810e(dialog.getInsurtechDialog().getDialogId(), "BOOKING_LOADER_DIALOG")) {
                    insurtechDialog = dialog.getInsurtechDialog();
                }
            }
            C46448q.m146259A(insurtechDialog, c59779a, EnumC43317h.f173192d, null, null, null, null, false, EnumC43316g.f173189e, null, null, false, null, null, interfaceC3048aMo12172C, (i15 & 112) | 113246592, 0, 15992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79061C(list, c59779a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m79061C(List list, C59779a c59779a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79059B(list, c59779a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m79063D(final EnumC46529n enumC46529n, final PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        InsurtechPageLevelInfoFragment.Heading heading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-295829155);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC46529n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-295829155, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.HeadingComponent (PostPurchaseInsurtechShopping.kt:693)");
            }
            int i16 = n.f97418a[enumC46529n.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1520801888);
                C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, 127);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(1520888037);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(741793216);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1520950037);
                InsurtechModuleHeading insurtechModuleHeading = (insurtechShopping == null || (pageLevelInfo = insurtechShopping.getPageLevelInfo()) == null || (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) == null || (heading = insurtechPageLevelInfoFragment.getHeading()) == null) ? null : heading.getInsurtechModuleHeading();
                if (insurtechModuleHeading != null) {
                    C85002e0.m267319b(insurtechModuleHeading, um0.f202303j, null, interfaceC3048aMo12172C, 48, 4);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79065E(enumC46529n, insurtechShopping, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m79065E(EnumC46529n enumC46529n, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79063D(enumC46529n, insurtechShopping, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m79067F(final PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, EnumC46529n enumC46529n, final InterfaceC77835d interfaceC77835d, final String str, final C53900d c53900d, final C59779a c59779a, final Function1<? super InsurtechActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC46529n enumC46529n2;
        PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        PostPurchaseInsurtechShoppingQuery.PriceSummary priceSummary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1397982686);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            enumC46529n2 = enumC46529n;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC46529n2) ? 32 : 16;
        } else {
            enumC46529n2 = enumC46529n;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c53900d) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59779a) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1397982686, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.InsurtechPriceSummaryComponent (PostPurchaseInsurtechShopping.kt:866)");
            }
            InsurtechPriceSummary insurtechPriceSummary = (insurtechShopping == null || (priceSummary = insurtechShopping.getPriceSummary()) == null) ? null : priceSummary.getInsurtechPriceSummary();
            interfaceC3048aMo12172C.mo12271u(321763392);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c59779a.m186883p3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(321769059);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(insurtechShopping);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(str, insurtechShopping, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(str, (Function2) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 9) & 14);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(321789070);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(c53900d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                pageLevelInfo = null;
                objMo12199O3 = new c(interfaceC77835d, c53900d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                pageLevelInfo = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            int i16 = n.f97418a[enumC46529n2.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1385800186);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C2049t1.m7612a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                C26656c1.m79027l(interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(1386534049);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(321796465);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1386056804);
                InsurtechPriceSummary insurtechPriceSummaryM79069G = m79069G(interfaceC53449i1);
                if (insurtechPriceSummaryM79069G != null) {
                    insurtechPriceSummary = insurtechPriceSummaryM79069G;
                }
                if (insurtechPriceSummary != null) {
                    C0420d.m1218d(insurtechPriceSummary, null, true ^ ((Boolean) interfaceC53426d3M242495c.getValue()).booleanValue(), insurtechShopping != null ? insurtechShopping.getPageLevelInfo() : pageLevelInfo, function1, interfaceC3048aMo12172C, (i15 >> 6) & 57344, 2);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final EnumC46529n enumC46529n3 = enumC46529n2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79073I(insurtechShopping, enumC46529n3, interfaceC77835d, str, c53900d, c59779a, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final InsurtechPriceSummary m79069G(InterfaceC53449i1<InsurtechPriceSummary> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: H */
    public static final void m79071H(InterfaceC53449i1<InsurtechPriceSummary> interfaceC53449i1, InsurtechPriceSummary insurtechPriceSummary) {
        interfaceC53449i1.setValue(insurtechPriceSummary);
    }

    /* renamed from: I */
    public static final Unit m79073I(PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, EnumC46529n enumC46529n, InterfaceC77835d interfaceC77835d, String str, C53900d c53900d, C59779a c59779a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79067F(insurtechShopping, enumC46529n, interfaceC77835d, str, c53900d, c59779a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[RETURN, SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79075J(@org.jetbrains.annotations.NotNull final ga2.PostPurchaseUI r47, final p653uu.PostPurchaseInsurtechShoppingQuery.InsurtechShopping r48, @org.jetbrains.annotations.NotNull final java.lang.String r49, @org.jetbrains.annotations.NotNull final md0.xx1 r50, @org.jetbrains.annotations.NotNull final java.lang.String r51, @org.jetbrains.annotations.NotNull tz2.InterfaceC74590v r52, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r53, @org.jetbrains.annotations.NotNull java.lang.String r54, final java.lang.String r55, @org.jetbrains.annotations.NotNull final ma2.ComponentStates r56, @org.jetbrains.annotations.NotNull final ma2.EnumC46528m r57, @org.jetbrains.annotations.NotNull final na2.C53900d r58, final md0.ak2 r59, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r60, kotlin.jvm.functions.Function0<kotlin.Unit> r61, androidx.compose.runtime.InterfaceC3048a r62, final int r63, final int r64, final int r65) {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26672k0.m79075J(ga2.c, uu.b$g, java.lang.String, md0.xx1, java.lang.String, tz2.v, tz2.u, java.lang.String, java.lang.String, ma2.l, ma2.m, na2.d, md0.ak2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m79077K() {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final String m79079L(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: M */
    public static final void m79081M(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: M0 */
    public static final String m79082M0(String str, String str2, boolean z14) {
        return Intrinsics.m123810e(str, "INVALID_FORM") ? (z14 || str2 == null || str2.length() == 0) ? "insurance_shopping_component" : "post_purchase_payment_module" : Intrinsics.m123810e(str, "PAYMENT_CARD_ISSUE") ? "post_purchase_payment_module" : "";
    }

    /* renamed from: N */
    public static final InsurtechCompletePurchaseAction m79083N(InterfaceC53449i1<InsurtechCompletePurchaseAction> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: N0 */
    public static final void m79084N0(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, C53900d c53900d, EnumC46528m enumC46528m, ResidencyDetailsInput residencyDetailsInput, List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic> list, ak2 ak2Var, InterfaceC77835d interfaceC77835d) {
        String rawValue;
        String string;
        String rawValue2;
        String str3 = "";
        if (enumC46528m == EnumC46528m.f186621e) {
            C33925e c33925e = C33925e.f128563a;
            Pair pairM122991a = TuplesKt.m122991a("TripId", str);
            Pair pairM122991a2 = TuplesKt.m122991a("LOB", xx1Var.getRawValue());
            if (ak2Var != null && (rawValue2 = ak2Var.getRawValue()) != null) {
                str3 = rawValue2;
            }
            c33925e.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_initiated", C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("PackageType", str3))));
        } else if (enumC46528m == EnumC46528m.f186620d) {
            C33925e c33925e2 = C33925e.f128563a;
            Pair pairM122991a3 = TuplesKt.m122991a("TripId", str);
            Pair pairM122991a4 = TuplesKt.m122991a("LOB", xx1Var.getRawValue());
            if (ak2Var == null || (rawValue = ak2Var.getRawValue()) == null) {
                rawValue = "";
            }
            Pair pairM122991a5 = TuplesKt.m122991a("PackageType", rawValue);
            if (residencyDetailsInput != null && (string = residencyDetailsInput.toString()) != null) {
                str3 = string;
            }
            c33925e2.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_residency_change_initiated", C41077t.m123594n(pairM122991a3, pairM122991a4, pairM122991a5, TuplesKt.m122991a("ResidencyDetailsInput", str3))));
            if (interfaceC77835d != null) {
                m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.FALSE);
            }
        }
        c53900d.m168892J3(enumC46528m, str, xx1Var, str2, residencyDetailsInput, list, ak2Var);
    }

    /* renamed from: O */
    public static final void m79085O(InterfaceC53449i1<InsurtechCompletePurchaseAction> interfaceC53449i1, InsurtechCompletePurchaseAction insurtechCompletePurchaseAction) {
        interfaceC53449i1.setValue(insurtechCompletePurchaseAction);
    }

    /* renamed from: O0 */
    public static /* synthetic */ void m79086O0(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, C53900d c53900d, EnumC46528m enumC46528m, ResidencyDetailsInput residencyDetailsInput, List list, ak2 ak2Var, InterfaceC77835d interfaceC77835d, int i14, Object obj) {
        InterfaceC77835d interfaceC77835d2;
        String str3;
        xx1 xx1Var2;
        String str4;
        InterfaceC74589u interfaceC74589u2;
        C53900d c53900d2;
        ak2 ak2Var2;
        EnumC46528m enumC46528m2 = (i14 & 32) != 0 ? EnumC46528m.f186621e : enumC46528m;
        ResidencyDetailsInput residencyDetailsInput2 = (i14 & 64) != 0 ? null : residencyDetailsInput;
        List list2 = (i14 & 128) != 0 ? null : list;
        if ((i14 & 512) != 0) {
            interfaceC77835d2 = null;
            xx1Var2 = xx1Var;
            str4 = str2;
            interfaceC74589u2 = interfaceC74589u;
            c53900d2 = c53900d;
            ak2Var2 = ak2Var;
            str3 = str;
        } else {
            interfaceC77835d2 = interfaceC77835d;
            str3 = str;
            xx1Var2 = xx1Var;
            str4 = str2;
            interfaceC74589u2 = interfaceC74589u;
            c53900d2 = c53900d;
            ak2Var2 = ak2Var;
        }
        m79084N0(str3, xx1Var2, str4, interfaceC74589u2, c53900d2, enumC46528m2, residencyDetailsInput2, list2, ak2Var2, interfaceC77835d2);
    }

    /* renamed from: P */
    public static final PostPurchaseBannerData m79087P(InterfaceC53449i1<PostPurchaseBannerData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: P0 */
    public static final void m79088P0(String str, InterfaceC77835d interfaceC77835d, boolean z14, C53900d c53900d, boolean z15) {
        if (z15) {
            m79102W0(str, interfaceC77835d, z14, c53900d);
        } else {
            m79100V0(str, interfaceC77835d, z14, c53900d);
        }
    }

    /* renamed from: Q */
    public static final void m79089Q(InterfaceC53449i1<PostPurchaseBannerData> interfaceC53449i1, PostPurchaseBannerData postPurchaseBannerData) {
        interfaceC53449i1.setValue(postPurchaseBannerData);
    }

    /* renamed from: Q0 */
    public static final void m79090Q0(InterfaceC74590v interfaceC74590v, String str, InsurtechClickstreamAnalytics insurtechClickstreamAnalytics) {
        List<InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum> listM175139a;
        InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum egClickstreamAnalyticsDatum;
        InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;
        List<InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum> listM175139a2;
        int iHashCode = str.hashCode();
        if (iHashCode != -805818275) {
            if (iHashCode == 277354639) {
                if (!str.equals("insurance_option.selected") || insurtechClickstreamAnalytics == null || (listM175139a2 = insurtechClickstreamAnalytics.m175139a()) == null) {
                    return;
                }
                for (InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum egClickstreamAnalyticsDatum2 : listM175139a2) {
                    if (Intrinsics.m123810e(egClickstreamAnalyticsDatum2.getInsurtechClickstreamAnalyticsData().getEventName(), "insurance_option.selected")) {
                        C46530o.m146554a(interfaceC74590v, str, egClickstreamAnalyticsDatum2.getInsurtechClickstreamAnalyticsData().getPayload());
                    }
                }
                return;
            }
            if (iHashCode != 1816671578 || !str.equals("insurance_module.failed")) {
                return;
            }
        } else if (!str.equals("insurance_module.presented")) {
            return;
        }
        C46530o.m146554a(interfaceC74590v, str, (insurtechClickstreamAnalytics == null || (listM175139a = insurtechClickstreamAnalytics.m175139a()) == null || (egClickstreamAnalyticsDatum = (InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum) CollectionsKt.firstOrNull(listM175139a)) == null || (insurtechClickstreamAnalyticsData = egClickstreamAnalyticsDatum.getInsurtechClickstreamAnalyticsData()) == null) ? null : insurtechClickstreamAnalyticsData.getPayload());
    }

    /* renamed from: R */
    public static final String m79091R(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: R0 */
    public static final void m79092R0(InterfaceC77835d interfaceC77835d) {
        m79106Y0(interfaceC77835d, EnumC46537v.f186642e, "insurance_shopping_component", null, 8, null);
        m79106Y0(interfaceC77835d, EnumC46537v.f186645h, "insurance_shopping_component", null, 8, null);
    }

    /* renamed from: S */
    public static final Unit m79093S(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, C53900d c53900d, ak2 ak2Var, InterfaceC77835d interfaceC77835d, ResidencyDetailsInput residencyDetailsInput, m53 m53Var, List list) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "residencyDetailsInput");
        m79084N0(str, xx1Var, str2, interfaceC74589u, c53900d, EnumC46528m.f186620d, residencyDetailsInput, list, ak2Var, interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final void m79094S0(String str, String str2, String str3, String str4, C53900d c53900d, Function1<? super String, Unit> function1) {
        c53900d.m168891H3(str, str2, str3, str4, function1);
    }

    /* renamed from: T */
    public static final Unit m79095T(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, ak2 ak2Var, InterfaceC74590v interfaceC74590v, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, InsurtechProductSelectAction productSelectionAction) {
        String rawValue;
        InsurtechProductSelectAction.OnInsurtechAnalyticsData onInsurtechAnalyticsData;
        InsurtechClickstreamAnalytics insurtechClickstreamAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(productSelectionAction, "productSelectionAction");
        m79081M(interfaceC53449i1, productSelectionAction.getId());
        C33925e c33925e = C33925e.f128563a;
        Pair pairM122991a = TuplesKt.m122991a("productId", String.valueOf(m79079L(interfaceC53449i1)));
        Pair pairM122991a2 = TuplesKt.m122991a("TripId", str);
        Pair pairM122991a3 = TuplesKt.m122991a("LOB", xx1Var.getRawValue());
        if (ak2Var == null || (rawValue = ak2Var.getRawValue()) == null) {
            rawValue = "";
        }
        c33925e.m100893d(interfaceC74589u, new C33921a("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_insurance_selected", C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("PackageType", rawValue))));
        InsurtechProductSelectAction.Analytics analytics = productSelectionAction.getAnalytics();
        if (analytics != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
        }
        InsurtechProductSelectAction.ClickAnalytics clickAnalytics = productSelectionAction.getClickAnalytics();
        if (clickAnalytics != null && (onInsurtechAnalyticsData = clickAnalytics.getOnInsurtechAnalyticsData()) != null && (insurtechClickstreamAnalytics = onInsurtechAnalyticsData.getInsurtechClickstreamAnalytics()) != null) {
            m79090Q0(interfaceC74590v, "insurance_option.selected", insurtechClickstreamAnalytics);
        }
        m79104X0(interfaceC77835d, EnumC46537v.f186644g, "insurance_shopping_component", String.valueOf(m79079L(interfaceC53449i1)));
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final void m79096T0(String str, String str2, InterfaceC77835d interfaceC77835d, boolean z14, C53900d c53900d) {
        c53900d.getInsurtechQueryDialogViewModel().m186882o3();
        if (z14) {
            c53900d.m168897O3(str2);
            return;
        }
        if (str == null || str.length() == 0) {
            c53900d.m168897O3(yr1.f206937u.getRawValue());
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.TRUE);
        } else {
            c53900d.m168897O3(str2);
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.FALSE);
        }
    }

    /* renamed from: U */
    public static final Unit m79097U(InterfaceC74590v interfaceC74590v, C53900d c53900d, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, InsurtechActionFragment actionFragment) {
        InsurtechCompletePurchaseAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(actionFragment, "actionFragment");
        m79085O(interfaceC53449i1, actionFragment.getInsurtechCompletePurchaseAction());
        InsurtechCompletePurchaseAction insurtechCompletePurchaseActionM79083N = m79083N(interfaceC53449i1);
        if (insurtechCompletePurchaseActionM79083N != null && (analytics = insurtechCompletePurchaseActionM79083N.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
        }
        c53900d.m168897O3(null);
        m79092R0(interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final void m79098U0(String str, String str2, String str3, boolean z14, C53900d c53900d, InterfaceC77835d interfaceC77835d, InsurtechCompletePurchaseAction insurtechCompletePurchaseAction, Function1<? super String, Unit> function1) {
        if (z14) {
            m79094S0(insurtechCompletePurchaseAction != null ? insurtechCompletePurchaseAction.getInsuranceRecordId() : null, str3, str, insurtechCompletePurchaseAction != null ? insurtechCompletePurchaseAction.getId() : null, c53900d, function1);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.FALSE);
            m79094S0(insurtechCompletePurchaseAction != null ? insurtechCompletePurchaseAction.getInsuranceRecordId() : null, str3, str, insurtechCompletePurchaseAction != null ? insurtechCompletePurchaseAction.getId() : null, c53900d, function1);
        } else {
            c53900d.getInsurtechQueryDialogViewModel().m186882o3();
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.TRUE);
            m79106Y0(interfaceC77835d, EnumC46537v.f186643f, "insurance_shopping_component", null, 8, null);
        }
    }

    /* renamed from: V */
    public static final Unit m79099V(PostPurchaseUI postPurchaseUI, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, String str, xx1 xx1Var, String str2, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str3, String str4, ComponentStates componentStates, EnumC46528m enumC46528m, C53900d c53900d, ak2 ak2Var, Function1 function1, Function0 function0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m79075J(postPurchaseUI, insurtechShopping, str, xx1Var, str2, interfaceC74590v, interfaceC74589u, str3, str4, componentStates, enumC46528m, c53900d, ak2Var, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final void m79100V0(String str, InterfaceC77835d interfaceC77835d, boolean z14, C53900d c53900d) {
        if (z14) {
            m79106Y0(interfaceC77835d, EnumC46537v.f186643f, "post_purchase_payment_module", null, 8, null);
            return;
        }
        if (str == null || str.length() == 0) {
            c53900d.m168897O3(yr1.f206937u.getRawValue());
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.TRUE);
        } else {
            m79106Y0(interfaceC77835d, EnumC46537v.f186643f, "post_purchase_payment_module", null, 8, null);
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0233  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79101W(final p653uu.PostPurchaseInsurtechShoppingQuery.InsurtechShopping r33, final java.lang.String r34, @org.jetbrains.annotations.NotNull final ma2.EnumC46529n r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super md0.ResidencyDetailsInput, ? super md0.m53, ? super java.util.List<p390ku.UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26672k0.m79101W(uu.b$g, java.lang.String, ma2.n, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: W0 */
    public static final void m79102W0(String str, InterfaceC77835d interfaceC77835d, boolean z14, C53900d c53900d) {
        if (z14 || !(str == null || str.length() == 0)) {
            c53900d.getInsurtechQueryDialogViewModel().m186884q3();
        } else {
            m79104X0(interfaceC77835d, EnumC46537v.f186646i, "insurance_shopping_component", Boolean.TRUE);
            m79106Y0(interfaceC77835d, EnumC46537v.f186643f, "insurance_shopping_component", null, 8, null);
        }
    }

    /* renamed from: X */
    public static final boolean m79103X(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: X0 */
    public static final void m79104X0(InterfaceC77835d interfaceC77835d, EnumC46537v enumC46537v, String str, Object obj) {
        AbstractC46536u c46531p;
        switch (n.f97419b[enumC46537v.ordinal()]) {
            case 1:
                c46531p = new C46531p(str, null, 2, null);
                break;
            case 2:
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.eg.shareduicomponents.insurtech.postPurchase.utlis.PostPurchaseBannerPayload");
                c46531p = new C46535t(str, (PostPurchaseBannerPayload) obj);
                break;
            case 3:
                c46531p = new C46532q(str, null, 2, null);
                break;
            case 4:
                c46531p = new C46517b("insurance_shopping_component", (String) obj);
                break;
            case 5:
                c46531p = new PaymentTokenizationSignal("insurance_shopping_component", obj);
                break;
            case 6:
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Boolean");
                c46531p = new C46516a(str, ((Boolean) obj).booleanValue());
                break;
            case 7:
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.eg.shareduicomponents.insurtech.postPurchase.utlis.PostPurchaseScrollUISignalData");
                c46531p = new PostPurchaseScrollUISignal(str, (PostPurchaseScrollUISignalData) obj);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        interfaceC77835d.publish(c46531p);
    }

    /* renamed from: Y */
    public static final void m79105Y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Y0 */
    public static /* synthetic */ void m79106Y0(InterfaceC77835d interfaceC77835d, EnumC46537v enumC46537v, String str, Object obj, int i14, Object obj2) {
        if ((i14 & 8) != 0) {
            obj = null;
        }
        m79104X0(interfaceC77835d, enumC46537v, str, obj);
    }

    /* renamed from: Z */
    public static final Unit m79107Z(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (m79103X(interfaceC53449i1)) {
            m79105Y(interfaceC53449i1, false);
        }
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: Z0 */
    public static final void m79108Z0(InterfaceC74590v interfaceC74590v, String str, InterfaceC74589u interfaceC74589u, List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic> list, List<EGError> list2, Throwable th4) {
        UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic egClickStreamAnalytic;
        InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;
        UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic egClickStreamAnalytic2;
        InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData2;
        String payload = null;
        if (Intrinsics.m123810e(str, "insurance_residency.selected")) {
            if (list != null && (egClickStreamAnalytic2 = (UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic) CollectionsKt.m123365x0(list, 0)) != null && (insurtechClickstreamAnalyticsData2 = egClickStreamAnalytic2.getInsurtechClickstreamAnalyticsData()) != null) {
                payload = insurtechClickstreamAnalyticsData2.getPayload();
            }
            C33925e.f128563a.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_residency_change_success", C41076s.m123584f(TuplesKt.m122991a("Payload", String.valueOf(payload)))));
            C46530o.m146554a(interfaceC74590v, str, payload);
            return;
        }
        if (!Intrinsics.m123810e(str, "insurance_residency_selection.failed")) {
            C46530o.m146554a(interfaceC74590v, str, null);
            return;
        }
        if (list != null && (egClickStreamAnalytic = (UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic) CollectionsKt.m123365x0(list, 1)) != null && (insurtechClickstreamAnalyticsData = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData()) != null) {
            payload = insurtechClickstreamAnalyticsData.getPayload();
        }
        C33925e.m100890c(C33925e.f128563a, interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_residency_change_failed", C41076s.m123584f(TuplesKt.m122991a("Payload", String.valueOf(payload)))), th4, list2, null, 16, null);
        C46530o.m146554a(interfaceC74590v, str, payload);
    }

    /* renamed from: a0 */
    public static final Unit m79110a0(PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, String str, EnumC46529n enumC46529n, Function3 function3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79101W(insurtechShopping, str, enumC46529n, function3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static /* synthetic */ void m79111a1(InterfaceC74590v interfaceC74590v, String str, InterfaceC74589u interfaceC74589u, List list, List list2, Throwable th4, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            list2 = null;
        }
        if ((i14 & 32) != 0) {
            th4 = null;
        }
        m79108Z0(interfaceC74590v, str, interfaceC74589u, list, list2, th4);
    }

    /* renamed from: b0 */
    public static final void m79113b0(final EnumC46529n enumC46529n, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1436896421);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC46529n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1436896421, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.PaymentComponent (PostPurchaseInsurtechShopping.kt:779)");
            }
            if (enumC46529n == EnumC46529n.f186625e || enumC46529n == EnumC46529n.f186624d) {
                C39013g.m116513e(str, C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), interfaceC3048aMo12172C, (i15 >> 3) & 14, 0);
            } else if (enumC46529n != EnumC46529n.f186626f) {
                throw new NoWhenBranchMatchedException();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79116c0(enumC46529n, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b1 */
    public static final ComponentStates m79114b1(PostPurchaseUI postPurchaseUI, EnumC46528m enumC46528m, EnumC46518c enumC46518c) {
        if ((postPurchaseUI.m86909a() instanceof AbstractC76863d.Loading) && enumC46528m == EnumC46528m.f186621e) {
            EnumC46529n enumC46529n = EnumC46529n.f186625e;
            return new ComponentStates(enumC46529n, enumC46529n, enumC46529n, enumC46529n, enumC46529n, enumC46529n, enumC46529n);
        }
        if ((postPurchaseUI.m86909a() instanceof AbstractC76863d.Success) && enumC46518c == EnumC46518c.f186598d) {
            EnumC46529n enumC46529n2 = EnumC46529n.f186625e;
            return new ComponentStates(enumC46529n2, enumC46529n2, enumC46529n2, enumC46529n2, enumC46529n2, enumC46529n2, enumC46529n2);
        }
        EnumC46529n enumC46529n3 = EnumC46529n.f186624d;
        ComponentStates componentStates = new ComponentStates(enumC46529n3, enumC46529n3, enumC46529n3, enumC46529n3, enumC46529n3, enumC46529n3, enumC46529n3);
        if ((postPurchaseUI.m86909a() instanceof AbstractC76863d.Loading) && enumC46528m == EnumC46528m.f186620d) {
            EnumC46529n enumC46529n4 = EnumC46529n.f186625e;
            componentStates.m146550h(enumC46529n4);
            componentStates.m146551i(enumC46529n4);
        }
        return componentStates;
    }

    /* renamed from: c0 */
    public static final Unit m79116c0(EnumC46529n enumC46529n, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79113b0(enumC46529n, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0127  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79118d0(@org.jetbrains.annotations.NotNull final java.lang.String r25, @org.jetbrains.annotations.NotNull final md0.xx1 r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, md0.ak2 r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, na2.C53900d r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1163
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26672k0.m79118d0(java.lang.String, md0.xx1, java.lang.String, java.lang.String, md0.ak2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, na2.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e0 */
    public static final Unit m79120e0() {
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final EnumC46518c m79122f0(InterfaceC53449i1<EnumC46518c> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g0 */
    public static final void m79124g0(InterfaceC53449i1<EnumC46518c> interfaceC53449i1, EnumC46518c enumC46518c) {
        interfaceC53449i1.setValue(enumC46518c);
    }

    /* renamed from: h0 */
    public static final Unit m79126h0(String str, xx1 xx1Var, String str2, String str3, ak2 ak2Var, Function1 function1, Function1 function12, Function1 function13, Function0 function0, C53900d c53900d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m79118d0(str, xx1Var, str2, str3, ak2Var, function1, function12, function13, function0, c53900d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m79128i0(String str, xx1 xx1Var, String str2, InterfaceC74589u interfaceC74589u, C53900d c53900d, ak2 ak2Var) {
        m79086O0(str, xx1Var, str2, interfaceC74589u, c53900d, null, null, null, ak2Var, null, 736, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79130j0(final ga2.PostPurchaseUI r27, final java.lang.String r28, final md0.xx1 r29, final java.lang.String r30, final java.lang.String r31, final tz2.InterfaceC74590v r32, final md0.ak2 r33, final ma2.EnumC46518c r34, final tz2.InterfaceC74589u r35, final na2.C53900d r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r39, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26672k0.m79130j0(ga2.c, java.lang.String, md0.xx1, java.lang.String, java.lang.String, tz2.v, md0.ak2, ma2.c, tz2.u, na2.d, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k0 */
    public static final Unit m79132k0() {
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m79134l0(PostPurchaseUI postPurchaseUI, String str, xx1 xx1Var, String str2, String str3, InterfaceC74590v interfaceC74590v, ak2 ak2Var, EnumC46518c enumC46518c, InterfaceC74589u interfaceC74589u, C53900d c53900d, Function0 function0, Function1 function1, Function1 function12, Function1 function13, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m79130j0(postPurchaseUI, str, xx1Var, str2, str3, interfaceC74590v, ak2Var, enumC46518c, interfaceC74589u, c53900d, function0, function1, function12, function13, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m79136m0(final EnumC46529n enumC46529n, final PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PostPurchaseInsurtechShoppingQuery.PrimaryProductDetails primaryProductDetails;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2074209546);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC46529n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2074209546, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.PrimaryProductDetailsComponent (PostPurchaseInsurtechShopping.kt:738)");
            }
            int i16 = n.f97418a[enumC46529n.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(2098956870);
                C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48295X4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                C26656c1.m79023h(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(2099385848);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(2145916612);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(2099125789);
                InsurtechPrimaryProductDetails insurtechPrimaryProductDetails = (insurtechShopping == null || (primaryProductDetails = insurtechShopping.getPrimaryProductDetails()) == null) ? null : primaryProductDetails.getInsurtechPrimaryProductDetails();
                if (insurtechPrimaryProductDetails != null) {
                    C6278f.m27557f(insurtechPrimaryProductDetails, null, interfaceC3048aMo12172C, 0, 2);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79138n0(enumC46529n, insurtechShopping, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n0 */
    public static final Unit m79138n0(EnumC46529n enumC46529n, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79136m0(enumC46529n, insurtechShopping, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m79140o0(final PostPurchaseUI postPurchaseUI, final String str, final xx1 xx1Var, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        InterfaceC3048a interfaceC3048a2;
        PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping;
        List<PostPurchaseInsurtechShoppingQuery.Error> listM239538a;
        PostPurchaseInsurtechShoppingQuery.Error error;
        InsurtechCustomError insurtechCustomError;
        InsurtechCustomError.Analytics analytics;
        PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping2;
        PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-545281758);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(postPurchaseUI) : interfaceC3048aMo12172C.mo12203Q(postPurchaseUI) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-545281758, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.RedirectToLegacyCheckout (PostPurchaseInsurtechShopping.kt:314)");
            }
            PostPurchaseInsurtechShoppingQuery.Data dataMo240752a = postPurchaseUI.m86909a().mo240752a();
            String redirectionUrl = (dataMo240752a == null || (insurtechShopping2 = dataMo240752a.getInsurtechShopping()) == null || (pageLevelInfo = insurtechShopping2.getPageLevelInfo()) == null || (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) == null) ? null : insurtechPageLevelInfoFragment.getRedirectionUrl();
            C33925e.m100890c(C33925e.f128563a, interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_shopping_full_page_error_user_bucketed", C41076s.m123584f(TuplesKt.m122991a("url", redirectionUrl == null ? "" : redirectionUrl))), null, null, null, 28, null);
            if (redirectionUrl != null) {
                function12.invoke(redirectionUrl);
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit == null) {
                PostPurchaseInsurtechShoppingQuery.Data dataMo240752a2 = postPurchaseUI.m86909a().mo240752a();
                InsurtechClickstreamAnalytics insurtechClickstreamAnalytics = (dataMo240752a2 == null || (insurtechShopping = dataMo240752a2.getInsurtechShopping()) == null || (listM239538a = insurtechShopping.m239538a()) == null || (error = (PostPurchaseInsurtechShoppingQuery.Error) CollectionsKt.firstOrNull(listM239538a)) == null || (insurtechCustomError = error.getInsurtechCustomError()) == null || (analytics = insurtechCustomError.getAnalytics()) == null) ? null : analytics.getInsurtechClickstreamAnalytics();
                interfaceC3048aMo12172C.mo12271u(-1997733448);
                boolean z14 = (458752 & i15) == 131072;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: fa2.e0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C26672k0.m79142p0(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m79150t0(str, xx1Var, interfaceC74590v, interfaceC74589u, insurtechClickstreamAnalytics, null, null, null, (Function0) objMo12199O, function1, interfaceC3048a2, ((i15 >> 3) & 8190) | ((i15 << 9) & 1879048192), 224);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79144q0(postPurchaseUI, str, xx1Var, interfaceC74590v, interfaceC74589u, function0, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m79142p0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m79144q0(PostPurchaseUI postPurchaseUI, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Function0 function0, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79140o0(postPurchaseUI, str, xx1Var, interfaceC74590v, interfaceC74589u, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m79146r0(final PostPurchaseUI postPurchaseUI, final String str, final xx1 xx1Var, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, final C53900d c53900d, final String str2, final Function0<Unit> function0, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping;
        List<PostPurchaseInsurtechShoppingQuery.Error> listM239538a;
        PostPurchaseInsurtechShoppingQuery.Error error;
        InsurtechCustomError insurtechCustomError;
        InsurtechCustomError.Analytics analytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1251050432);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(postPurchaseUI) : interfaceC3048aMo12172C.mo12203Q(postPurchaseUI) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c53900d) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1251050432, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ShoppingPageError (PostPurchaseInsurtechShopping.kt:349)");
            }
            if (postPurchaseUI.m86909a() instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-1922828070);
                int i16 = (i15 >> 3) & 8190;
                int i17 = i15 << 3;
                m79150t0(str, xx1Var, interfaceC74590v, interfaceC74589u, null, ((AbstractC76863d.Error) postPurchaseUI.m86909a()).m240754c(), ((AbstractC76863d.Error) postPurchaseUI.m86909a()).getThrowable(), str2, function0, function1, interfaceC3048aMo12172C, i16 | (29360128 & i17) | (234881024 & i17) | (i17 & 1879048192), 16);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (c53900d.get_showErrorScreen()) {
                    interfaceC3048a2.mo12271u(-1922383251);
                    PostPurchaseInsurtechShoppingQuery.Data dataMo240752a = postPurchaseUI.m86909a().mo240752a();
                    int i18 = (i15 >> 3) & 8190;
                    int i19 = i15 << 3;
                    m79150t0(str, xx1Var, interfaceC74590v, interfaceC74589u, (dataMo240752a == null || (insurtechShopping = dataMo240752a.getInsurtechShopping()) == null || (listM239538a = insurtechShopping.m239538a()) == null || (error = (PostPurchaseInsurtechShoppingQuery.Error) CollectionsKt.firstOrNull(listM239538a)) == null || (insurtechCustomError = error.getInsurtechCustomError()) == null || (analytics = insurtechCustomError.getAnalytics()) == null) ? null : analytics.getInsurtechClickstreamAnalytics(), null, null, str2, function0, function1, interfaceC3048a2, (234881024 & i19) | i18 | (i19 & 29360128) | (i19 & 1879048192), 96);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-1921918127);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79148s0(postPurchaseUI, str, xx1Var, interfaceC74590v, interfaceC74589u, c53900d, str2, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s0 */
    public static final Unit m79148s0(PostPurchaseUI postPurchaseUI, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, C53900d c53900d, String str2, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79146r0(postPurchaseUI, str, xx1Var, interfaceC74590v, interfaceC74589u, c53900d, str2, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79150t0(java.lang.String r31, final md0.xx1 r32, final tz2.InterfaceC74590v r33, final tz2.InterfaceC74589u r34, nu.InsurtechClickstreamAnalytics r35, java.util.List<uz2.EGError> r36, java.lang.Throwable r37, java.lang.String r38, final kotlin.jvm.functions.Function0<kotlin.Unit> r39, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26672k0.m79150t0(java.lang.String, md0.xx1, tz2.v, tz2.u, nu.q, java.util.List, java.lang.Throwable, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u0 */
    public static final Unit m79152u0(String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InsurtechClickstreamAnalytics insurtechClickstreamAnalytics, List list, Throwable th4, String str2, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m79150t0(str, xx1Var, interfaceC74590v, interfaceC74589u, insurtechClickstreamAnalytics, list, th4, str2, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final void m79154v0(final EnumC46529n enumC46529n, final PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PostPurchaseInsurtechShoppingQuery.Testimonial testimonial;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-879066464);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC46529n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-879066464, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.TestimonialComponent (PostPurchaseInsurtechShopping.kt:759)");
            }
            int i16 = n.f97418a[enumC46529n.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(488686064);
                C26656c1.m79023h(interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48247R4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(489053538);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-538426980);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(488853061);
                InsurtechTestimonialFragment insurtechTestimonialFragment = (insurtechShopping == null || (testimonial = insurtechShopping.getTestimonial()) == null) ? null : testimonial.getInsurtechTestimonialFragment();
                if (insurtechTestimonialFragment != null) {
                    C31608k1.m93923j0(null, insurtechTestimonialFragment, false, false, interfaceC3048aMo12172C, 0, 13);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79156w0(enumC46529n, insurtechShopping, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w0 */
    public static final Unit m79156w0(EnumC46529n enumC46529n, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79154v0(enumC46529n, insurtechShopping, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final void m79158x0(final EnumC46529n enumC46529n, final PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        InsurtechPageLevelInfoFragment.UrgencySection urgencySection;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-184122698);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC46529n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-184122698, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.UrgencyComponent (PostPurchaseInsurtechShopping.kt:715)");
            }
            int i16 = n.f97418a[enumC46529n.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1598317274);
                C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48239Q4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                C26656c1.m79023h(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(1598857356);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-1749558240);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1598489634);
                InsurtechUrgencySection insurtechUrgencySection = (insurtechShopping == null || (pageLevelInfo = insurtechShopping.getPageLevelInfo()) == null || (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) == null || (urgencySection = insurtechPageLevelInfoFragment.getUrgencySection()) == null) ? null : urgencySection.getInsurtechUrgencySection();
                if (insurtechUrgencySection != null) {
                    C21451b.m62999b(insurtechUrgencySection, null, interfaceC3048aMo12172C, 0, 2);
                    C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79160y0(enumC46529n, insurtechShopping, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final void m79159y(final PostPurchaseBannerData postPurchaseBannerData, final PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, final InterfaceC77835d interfaceC77835d, final ScrollState scrollState, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PostPurchaseInsurtechShoppingQuery.PageLevelInfo pageLevelInfo;
        InsurtechPageLevelInfoFragment insurtechPageLevelInfoFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1177114871);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(postPurchaseBannerData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechShopping) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(scrollState) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1177114871, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.BannerComponent (PostPurchaseInsurtechShopping.kt:822)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(158444026);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            List<InsurtechPageLevelInfoFragment.Banner> listM132488a = null;
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(interfaceC77835d, coroutineScope, scrollState, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (postPurchaseBannerData.getShowBanner()) {
                if (insurtechShopping != null && (pageLevelInfo = insurtechShopping.getPageLevelInfo()) != null && (insurtechPageLevelInfoFragment = pageLevelInfo.getInsurtechPageLevelInfoFragment()) != null) {
                    listM132488a = insurtechPageLevelInfoFragment.m132488a();
                }
                if (listM132488a != null) {
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                    interfaceC3048aMo12172C.mo12271u(885616393);
                    int i16 = i15 & 14;
                    boolean zMo12203Q2 = (i16 == 4) | ((57344 & i15) == 16384) | ((i15 & 458752) == 131072) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: fa2.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C26672k0.m79161z(postPurchaseBannerData, str, z14, interfaceC77835d);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C36352b.m108732b(postPurchaseBannerData, modifierM7352o, listM132488a, (Function0) objMo12199O3, interfaceC3048aMo12172C, i16, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26672k0.m79057A(postPurchaseBannerData, insurtechShopping, interfaceC77835d, scrollState, str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y0 */
    public static final Unit m79160y0(EnumC46529n enumC46529n, PostPurchaseInsurtechShoppingQuery.InsurtechShopping insurtechShopping, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79158x0(enumC46529n, insurtechShopping, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m79161z(PostPurchaseBannerData postPurchaseBannerData, String str, boolean z14, InterfaceC77835d interfaceC77835d) {
        m79106Y0(interfaceC77835d, EnumC46537v.f186643f, m79082M0(postPurchaseBannerData.getUiBannerId(), str, z14), null, 8, null);
        return Unit.f159932a;
    }
}

package bh0;

import ah0.C0856a;
import ah0.EnumC0857b;
import ai0.TelemetryConfigurationEvent;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import bf0.InterfaceC6448a;
import cg0.InterfaceC8154c;
import ch0.RunnableC8194a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.gson.C19435m;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import df0.InterfaceC21723c;
import df0.InterfaceC21725e;
import df0.InterfaceC21726f;
import dh0.C21817c;
import ef0.InterfaceC24677c;
import eh0.C24754e;
import eh0.C24755f;
import eh0.C24756g;
import eh0.C24757h;
import eh0.RumEventMapper;
import ff0.C27080e;
import ff0.FeatureStorageConfiguration;
import ff0.InterfaceC27076a;
import gg0.C29924b;
import hf0.InterfaceC32015a;
import hh0.MainLooperLongTaskStrategy;
import hh0.UserActionTrackingStrategyApi29;
import ih0.DatadogGesturesTracker;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kf0.AbstractC40363a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mh0.InterfaceC52252a;
import ng0.C55056b;
import ng0.C55057c;
import ng0.InterfaceC55055a;
import nh0.C55132f;
import nh0.InterfaceC55128b;
import oh0.C57492a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p768y8.C84958g;
import pg0.AbstractC60023a;
import ph0.ScheduledExecutorServiceC60046a;
import qh0.C62357d;
import qh0.C62359f;
import qh0.C62360g;
import qh0.InterfaceC62363j;
import sh0.C68712a;
import sh0.C68713b;
import sh0.C68714c;
import sh0.C68718g;
import sh0.C68720i;
import sh0.C68721j;
import sh0.InterfaceC68716e;
import sh0.InterfaceC68724m;
import sh0.InterfaceC68725n;
import sh0.InterfaceC68726o;
import sh0.RunnableC68727p;
import th0.C72565b;
import th0.C72567d;
import th0.InterfaceC72564a;
import uh0.C75628c;
import uh0.C75629d;
import uh0.InterfaceC75626a;
import vh0.ActionEvent;
import vh0.ErrorEvent;
import vh0.LongTaskEvent;
import vh0.ResourceEvent;
import vh0.ViewEvent;
import xh0.C82977g;
import xh0.C82983m;
import xh0.C82984n;
import xh0.C82985o;
import xh0.InterfaceC82974d;
import xh0.InterfaceC82981k;
import xh0.InterfaceC82987q;
import xh0.InterfaceC82988r;
import xh0.InterfaceC82990t;
import zg0.C87222a;
import zg0.EnumC87226e;
import zg0.InterfaceC87227f;
import zg0.InterfaceC87232k;

/* compiled from: RumFeature.kt */
@Metadata(m122959d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0002HFB5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00142\u000e\u0010 \u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010 \u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00142\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b0\u0010.J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00103J'\u0010:\u001a\u00020\u00142\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00142\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u00142\u000e\u0010B\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\bC\u0010\"J\u001f\u0010D\u001a\u00020\u00142\u000e\u0010B\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\bD\u0010\"J\u000f\u0010E\u001a\u00020\u0014H\u0002¢\u0006\u0004\bE\u0010=J\u0017\u0010F\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\bF\u0010)J\u000f\u0010G\u001a\u00020\u0014H\u0016¢\u0006\u0004\bG\u0010=J\u0017\u0010H\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u00142\u0006\u0010K\u001a\u00020JH\u0001¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010S\u001a\u0004\bT\u0010UR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR(\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010d\u001a\u00020_8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\"\u0010l\u001a\u00020e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010o\u001a\u00020e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010g\u001a\u0004\bg\u0010i\"\u0004\bn\u0010kR\"\u0010r\u001a\u00020e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010g\u001a\u0004\bp\u0010i\"\u0004\bq\u0010kR\"\u0010y\u001a\u00020s8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010|\u001a\u00020s8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010t\u001a\u0004\bz\u0010v\"\u0004\b{\u0010xR&\u0010\u0083\u0001\u001a\u00020}8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bE\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R)\u0010\u008a\u0001\u001a\u00030\u0084\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bL\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R)\u0010\u0099\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u001d\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009c\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0094\u0001\u001a\u0006\b\u009a\u0001\u0010\u0096\u0001\"\u0006\b\u009b\u0001\u0010\u0098\u0001R*\u0010 \u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u0094\u0001\u001a\u0006\b\u009e\u0001\u0010\u0096\u0001\"\u0006\b\u009f\u0001\u0010\u0098\u0001R0\u0010¨\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010¡\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bQ\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R+\u0010®\u0001\u001a\u0005\u0018\u00010¢\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bu\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R)\u0010µ\u0001\u001a\u00030¯\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bT\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¼\u0001\u001a\u00030¶\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R\u001a\u0010¾\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010½\u0001R,\u0010Å\u0001\u001a\u0005\u0018\u00010¿\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R'\u0010'\u001a\u00020&8\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\b\u009d\u0001\u0010È\u0001\"\u0005\bÉ\u0001\u0010)R*\u0010Ð\u0001\u001a\u00030Ê\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÆ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R,\u0010×\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bË\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R,\u0010Þ\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R\u001f\u0010á\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bh\u0010ß\u0001\u001a\u0006\bÒ\u0001\u0010à\u0001R\u001d\u0010ã\u0001\u001a\u00020\u00058\u0016X\u0096D¢\u0006\u000e\n\u0005\b±\u0001\u0010P\u001a\u0005\bâ\u0001\u0010RR \u0010æ\u0001\u001a\u00030ä\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0006\bÚ\u0001\u0010ß\u0001\u001a\u0005\bV\u0010å\u0001R\u001e\u0010ê\u0001\u001a\u00030ç\u00018\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\bp\u0010è\u0001\u001a\u0005\bN\u0010é\u0001¨\u0006ë\u0001"}, m122960d2 = {"Lbh0/m;", "Ldf0/f;", "Ldf0/c;", "Ldf0/e;", "sdkCore", "", "applicationId", "Lbh0/m$c;", "configuration", "Lkotlin/Function1;", "Lhf0/a;", "Lbh0/h;", "lateCrashReporterFactory", "<init>", "(Ldf0/e;Ljava/lang/String;Lbh0/m$c;Lkotlin/jvm/functions/Function1;)V", "Landroid/app/Application;", "application", "", "Lsh0/e;", "listeners", "", "M", "(Landroid/app/Application;Ljava/util/List;)V", "Lah0/a;", "slowFramesConfiguration", "O", "(Lah0/a;)Lsh0/e;", "Lff0/a;", "", "o", "(Lbh0/m$c;Lhf0/a;)Lff0/a;", "", "event", "H", "(Ljava/util/Map;)V", "Lpg0/a;", "I", "(Lpg0/a;)V", "Landroid/content/Context;", "appContext", "R", "(Landroid/content/Context;)V", "T", "Lah0/b;", "frequency", "P", "(Lah0/b;)V", "K", "N", "Lsh0/c;", "L", "(Lah0/b;)Lsh0/c;", "Lsh0/o;", "vitalReader", "Lsh0/n;", "vitalObserver", "", "periodInMs", "Q", "(Lsh0/o;Lsh0/n;J)V", "J", "()V", "Lkf0/a$b;", "crashEvent", "i", "(Lkf0/a$b;)V", "loggerErrorEvent", "j", "k", "l", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "onStop", "b", "(Ljava/lang/Object;)V", "Ljava/util/concurrent/ExecutorService;", "rumEventsExecutorService", "m", "(Ljava/util/concurrent/ExecutorService;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "Lbh0/m$c;", "t", "()Lbh0/m$c;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lff0/a;", Defaults.ABLY_VERSION_PARAM, "()Lff0/a;", "setDataWriter$dd_sdk_android_rum_release", "(Lff0/a;)V", "dataWriter", "Ljava/util/concurrent/atomic/AtomicBoolean;", PhoneLaunchActivity.TAG, "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$dd_sdk_android_rum_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "", "g", "F", "B", "()F", "setSampleRate$dd_sdk_android_rum_release", "(F)V", "sampleRate", "h", "setTelemetrySampleRate$dd_sdk_android_rum_release", "telemetrySampleRate", "E", "setTelemetryConfigurationSampleRate$dd_sdk_android_rum_release", "telemetryConfigurationSampleRate", "", "Z", "s", "()Z", "setBackgroundEventTracking$dd_sdk_android_rum_release", "(Z)V", "backgroundEventTracking", "G", "setTrackFrustrations$dd_sdk_android_rum_release", "trackFrustrations", "Lxh0/t;", "Lxh0/t;", "getViewTrackingStrategy$dd_sdk_android_rum_release", "()Lxh0/t;", "setViewTrackingStrategy$dd_sdk_android_rum_release", "(Lxh0/t;)V", "viewTrackingStrategy", "Lqh0/j;", "Lqh0/j;", "p", "()Lqh0/j;", "setActionTrackingStrategy$dd_sdk_android_rum_release", "(Lqh0/j;)V", "actionTrackingStrategy", "Lxh0/q;", "n", "Lxh0/q;", "getLongTaskTrackingStrategy$dd_sdk_android_rum_release", "()Lxh0/q;", "setLongTaskTrackingStrategy$dd_sdk_android_rum_release", "(Lxh0/q;)V", "longTaskTrackingStrategy", "Lsh0/m;", "Lsh0/m;", "u", "()Lsh0/m;", "setCpuVitalMonitor$dd_sdk_android_rum_release", "(Lsh0/m;)V", "cpuVitalMonitor", "A", "setMemoryVitalMonitor$dd_sdk_android_rum_release", "memoryVitalMonitor", "q", "w", "setFrameRateVitalMonitor$dd_sdk_android_rum_release", "frameRateVitalMonitor", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Ljava/util/concurrent/atomic/AtomicReference;", "getDebugActivityLifecycleListener$dd_sdk_android_rum_release", "()Ljava/util/concurrent/atomic/AtomicReference;", "setDebugActivityLifecycleListener$dd_sdk_android_rum_release", "(Ljava/util/concurrent/atomic/AtomicReference;)V", "debugActivityLifecycleListener", "Landroid/app/Application$ActivityLifecycleCallbacks;", "getFrameStatesAggregator$dd_sdk_android_rum_release", "()Landroid/app/Application$ActivityLifecycleCallbacks;", "setFrameStatesAggregator$dd_sdk_android_rum_release", "(Landroid/app/Application$ActivityLifecycleCallbacks;)V", "frameStatesAggregator", "Lzg0/k;", "Lzg0/k;", "C", "()Lzg0/k;", "setSessionListener$dd_sdk_android_rum_release", "(Lzg0/k;)V", "sessionListener", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "getVitalExecutorService$dd_sdk_android_rum_release", "()Ljava/util/concurrent/ScheduledExecutorService;", "setVitalExecutorService$dd_sdk_android_rum_release", "(Ljava/util/concurrent/ScheduledExecutorService;)V", "vitalExecutorService", "Ljava/util/concurrent/ExecutorService;", "anrDetectorExecutorService", "Lch0/a;", "Lch0/a;", "getAnrDetectorRunnable$dd_sdk_android_rum_release", "()Lch0/a;", "setAnrDetectorRunnable$dd_sdk_android_rum_release", "(Lch0/a;)V", "anrDetectorRunnable", "x", "Landroid/content/Context;", "()Landroid/content/Context;", "S", "Luh0/a;", "y", "Luh0/a;", "()Luh0/a;", "setInitialResourceIdentifier$dd_sdk_android_rum_release", "(Luh0/a;)V", "initialResourceIdentifier", "Lth0/a;", "z", "Lth0/a;", "()Lth0/a;", "setLastInteractionIdentifier$dd_sdk_android_rum_release", "(Lth0/a;)V", "lastInteractionIdentifier", "Lmh0/a;", "Lmh0/a;", "D", "()Lmh0/a;", "setSlowFramesListener$dd_sdk_android_rum_release", "(Lmh0/a;)V", "slowFramesListener", "Lkotlin/Lazy;", "()Lbh0/h;", "lateCrashEventHandler", "getName", "name", "Lef0/c;", "()Lef0/c;", "requestFactory", "Lff0/d;", "Lff0/d;", "()Lff0/d;", "storageConfiguration", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bh0.m */
/* loaded from: classes17.dex */
public final class C6540m implements InterfaceC21726f, InterfaceC21723c {

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: G */
    @NotNull
    public static final Configuration f34472G;

    /* renamed from: A, reason: from kotlin metadata */
    public InterfaceC52252a slowFramesListener;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy lateCrashEventHandler;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy requestFactory;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final FeatureStorageConfiguration storageConfiguration;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String applicationId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Configuration configuration;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC32015a, InterfaceC6535h> lateCrashReporterFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC27076a<Object> dataWriter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: g, reason: from kotlin metadata */
    public float sampleRate;

    /* renamed from: h, reason: from kotlin metadata */
    public float telemetrySampleRate;

    /* renamed from: i, reason: from kotlin metadata */
    public float telemetryConfigurationSampleRate;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean backgroundEventTracking;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean trackFrustrations;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC82990t viewTrackingStrategy;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC62363j actionTrackingStrategy;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public InterfaceC82987q longTaskTrackingStrategy;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public InterfaceC68724m cpuVitalMonitor;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public InterfaceC68724m memoryVitalMonitor;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public InterfaceC68724m frameRateVitalMonitor;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public AtomicReference<Application.ActivityLifecycleCallbacks> debugActivityLifecycleListener;

    /* renamed from: s, reason: from kotlin metadata */
    public Application.ActivityLifecycleCallbacks frameStatesAggregator;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public InterfaceC87232k sessionListener;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public ScheduledExecutorService vitalExecutorService;

    /* renamed from: v, reason: from kotlin metadata */
    public ExecutorService anrDetectorExecutorService;

    /* renamed from: w, reason: from kotlin metadata */
    public RunnableC8194a anrDetectorRunnable;

    /* renamed from: x, reason: from kotlin metadata */
    public Context appContext;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public InterfaceC75626a initialResourceIdentifier;

    /* renamed from: z, reason: from kotlin metadata */
    public InterfaceC72564a lastInteractionIdentifier;

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lhf0/a;", "it", "Lbh0/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhf0/a;)Lbh0/f;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: bh0.m$a */
    public static final class a extends Lambda implements Function1<InterfaceC32015a, C6533f> {

        /* renamed from: d */
        public static final a f34504d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C6533f invoke(@NotNull InterfaceC32015a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C6533f(it, null, null, 6, null);
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0013\u001a\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u001e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u001e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b*\u0010#R\u0014\u0010+\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010#R\u0014\u0010,\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b,\u0010#R\u0014\u0010-\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b-\u0010#R\u0014\u0010.\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b.\u0010#R\u0014\u0010/\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u0010#R\u0014\u00100\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b0\u0010#R\u0014\u00101\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u0010#R\u0014\u00102\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u0010#R\u0014\u00103\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b3\u0010#R\u0014\u00104\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b4\u0010#R\u0014\u00105\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u0010#R\u0014\u00106\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b6\u0010#R\u0014\u00107\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b7\u0010#R\u0014\u00108\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b8\u0010#R\u0014\u00109\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b9\u0010#R\u0014\u0010:\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b:\u0010#R\u0014\u0010;\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u0010#R\u0014\u0010<\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b<\u0010#R\u0014\u0010=\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b=\u0010#R\u0014\u0010>\u001a\u00020!8\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010#¨\u0006?"}, m122960d2 = {"Lbh0/m$b;", "", "<init>", "()V", "Lcg0/c;", "buildSdkVersionProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcg0/c;)Z", "", "Lxh0/r;", "touchTargetExtraAttributesProviders", "Lxh0/k;", "interactionPredicate", "Lxh0/d;", "composeActionTrackingStrategy", "Lbf0/a;", "internalLogger", "Lqh0/j;", PhoneLaunchActivity.TAG, "([Lxh0/r;Lxh0/k;Lxh0/d;Lbf0/a;)Lqh0/j;", "customProviders", "Lih0/b;", "e", "([Lxh0/r;Lxh0/k;Lxh0/d;Lbf0/a;)Lih0/b;", "Lbh0/m$c;", "DEFAULT_RUM_CONFIG", "Lbh0/m$c;", "b", "()Lbh0/m$c;", "", "ALL_IN_SAMPLE_RATE", "F", "", "DD_TELEMETRY_CONFIG_SAMPLE_RATE_TAG", "Ljava/lang/String;", "", "DEFAULT_LONG_TASK_THRESHOLD_MS", "J", "DEFAULT_SAMPLE_RATE", "DEFAULT_TELEMETRY_CONFIGURATION_SAMPLE_RATE", "DEFAULT_TELEMETRY_SAMPLE_RATE", "DEVELOPER_MODE_SAMPLE_RATE_CHANGED_MESSAGE", "EVENT_ATTRIBUTES_PROPERTY", "EVENT_MESSAGE_PROPERTY", "EVENT_STACKTRACE_PROPERTY", "EVENT_THROWABLE_PROPERTY", "FAILED_TO_ENABLE_JANK_STATS_TRACKING_MANUALLY", "FAILED_TO_GET_HISTORICAL_EXIT_REASONS", "FLUSH_AND_STOP_MONITOR_MESSAGE_TYPE", "LOGGER_ERROR_BUS_MESSAGE_TYPE", "LOGGER_ERROR_WITH_STACK_TRACE_MESSAGE_TYPE", "LOG_ERROR_EVENT_MISSING_MANDATORY_FIELDS", "LOG_ERROR_WITH_STACKTRACE_EVENT_MISSING_MANDATORY_FIELDS", "NDK_CRASH_BUS_MESSAGE_TYPE", "NO_LAST_RUM_VIEW_EVENT_AVAILABLE", "RUM_FEATURE_NOT_YET_INITIALIZED", "SLOW_FRAMES_MONITORING_DISABLED_MESSAGE", "SLOW_FRAMES_MONITORING_ENABLED_MESSAGE", "TELEMETRY_SESSION_REPLAY_SKIP_FRAME", "UNKNOWN_EVENT_TYPE_PROPERTY_VALUE", "UNSUPPORTED_EVENT_TYPE", "WEB_VIEW_INGESTED_NOTIFICATION_MESSAGE_TYPE", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static /* synthetic */ boolean m28510d(Companion companion, InterfaceC8154c interfaceC8154c, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                interfaceC8154c = InterfaceC8154c.INSTANCE.m33467a();
            }
            return companion.m28512c(interfaceC8154c);
        }

        @NotNull
        /* renamed from: b */
        public final Configuration m28511b() {
            return C6540m.f34472G;
        }

        /* renamed from: c */
        public final boolean m28512c(@NotNull InterfaceC8154c buildSdkVersionProvider) {
            Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
            return buildSdkVersionProvider.getVersion() < 30;
        }

        /* renamed from: e */
        public final DatadogGesturesTracker m28513e(InterfaceC82988r[] customProviders, InterfaceC82981k interactionPredicate, InterfaceC82974d composeActionTrackingStrategy, InterfaceC6448a internalLogger) {
            return new DatadogGesturesTracker((InterfaceC82988r[]) ArraysKt___ArraysJvmKt.m123140D(customProviders, new C62357d[]{new C62357d()}), interactionPredicate, composeActionTrackingStrategy, internalLogger);
        }

        /* renamed from: f */
        public final InterfaceC62363j m28514f(InterfaceC82988r[] touchTargetExtraAttributesProviders, InterfaceC82981k interactionPredicate, InterfaceC82974d composeActionTrackingStrategy, InterfaceC6448a internalLogger) {
            return new UserActionTrackingStrategyApi29(m28513e(touchTargetExtraAttributesProviders, interactionPredicate, composeActionTrackingStrategy, internalLogger));
        }

        public Companion() {
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b>\b\u0080\b\u0018\u00002\u00020\u0001B\u0097\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0013\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0013\u0012\u0006\u0010 \u001a\u00020\b\u0012\u0006\u0010!\u001a\u00020\b\u0012\u0006\u0010\"\u001a\u00020\b\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010/\u0012\u0006\u00101\u001a\u00020\b¢\u0006\u0004\b2\u00103JÔ\u0002\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00132\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00132\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00132\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010.\u001a\u00020-2\u0014\b\u0002\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010/2\b\b\u0002\u00101\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u000208HÖ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b<\u0010=R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b?\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010A\u001a\u0004\bE\u0010CR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010CR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b?\u0010P\u001a\u0004\bQ\u0010RR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\bQ\u0010[\u001a\u0004\b\\\u0010]R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00138\u0006¢\u0006\f\n\u0004\b^\u0010[\u001a\u0004\bS\u0010]R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00138\u0006¢\u0006\f\n\u0004\b_\u0010[\u001a\u0004\b`\u0010]R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00138\u0006¢\u0006\f\n\u0004\bY\u0010[\u001a\u0004\bD\u0010]R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00138\u0006¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\b_\u0010]R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00138\u0006¢\u0006\f\n\u0004\bB\u0010[\u001a\u0004\ba\u0010]R\u0017\u0010 \u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bb\u0010I\u001a\u0004\bH\u0010KR\u0017\u0010!\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bc\u0010I\u001a\u0004\bd\u0010KR\u0017\u0010\"\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\ba\u0010I\u001a\u0004\be\u0010KR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bG\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\bE\u0010i\u001a\u0004\bb\u0010jR\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bN\u0010k\u001a\u0004\bW\u0010lR\u0019\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\b^\u0010oR\u0017\u0010.\u001a\u00020-8\u0006¢\u0006\f\n\u0004\bd\u0010p\u001a\u0004\bL\u0010qR#\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010/8\u0006¢\u0006\f\n\u0004\be\u0010r\u001a\u0004\bF\u0010sR\u0017\u00101\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bJ\u0010I\u001a\u0004\bm\u0010KR\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b,\u0010t\u001a\u0004\bc\u0010u¨\u0006v"}, m122960d2 = {"Lbh0/m$c;", "", "", "customEndpointUrl", "", "sampleRate", "telemetrySampleRate", "telemetryConfigurationSampleRate", "", "userActionTracking", "", "Lxh0/r;", "touchTargetExtraAttributesProviders", "Lxh0/k;", "interactionPredicate", "Lxh0/t;", "viewTrackingStrategy", "Lxh0/q;", "longTaskTrackingStrategy", "Lng0/a;", "Lvh0/e;", "viewEventMapper", "Lvh0/b;", "errorEventMapper", "Lvh0/d;", "resourceEventMapper", "Lvh0/a;", "actionEventMapper", "Lvh0/c;", "longTaskEventMapper", "Lai0/a;", "telemetryConfigurationMapper", "backgroundEventTracking", "trackFrustrations", "trackNonFatalAnrs", "Lah0/b;", "vitalsMonitorUpdateFrequency", "Lzg0/k;", "sessionListener", "Luh0/a;", "initialResourceIdentifier", "Lth0/a;", "lastInteractionIdentifier", "Lah0/a;", "slowFramesConfiguration", "Lxh0/d;", "composeActionTrackingStrategy", "", "additionalConfig", "trackAnonymousUser", "<init>", "(Ljava/lang/String;FFFZLjava/util/List;Lxh0/k;Lxh0/t;Lxh0/q;Lng0/a;Lng0/a;Lng0/a;Lng0/a;Lng0/a;Lng0/a;ZZZLah0/b;Lzg0/k;Luh0/a;Lth0/a;Lah0/a;Lxh0/d;Ljava/util/Map;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;FFFZLjava/util/List;Lxh0/k;Lxh0/t;Lxh0/q;Lng0/a;Lng0/a;Lng0/a;Lng0/a;Lng0/a;Lng0/a;ZZZLah0/b;Lzg0/k;Luh0/a;Lth0/a;Lah0/a;Lxh0/d;Ljava/util/Map;Z)Lbh0/m$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "F", "o", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "t", "d", "s", "e", "Z", "y", "()Z", PhoneLaunchActivity.TAG, "Ljava/util/List;", "u", "()Ljava/util/List;", "Lxh0/k;", "j", "()Lxh0/k;", "h", "Lxh0/t;", "A", "()Lxh0/t;", "i", "Lxh0/q;", "m", "()Lxh0/q;", "Lng0/a;", "z", "()Lng0/a;", "k", "l", "n", "r", "p", "q", "w", "x", "Lah0/b;", "B", "()Lah0/b;", "Lzg0/k;", "()Lzg0/k;", "Luh0/a;", "()Luh0/a;", Defaults.ABLY_VERSION_PARAM, "Lth0/a;", "()Lth0/a;", "Lxh0/d;", "()Lxh0/d;", "Ljava/util/Map;", "()Ljava/util/Map;", "Lah0/a;", "()Lah0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$c, reason: from toString */
    public static final /* data */ class Configuration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String customEndpointUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float sampleRate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float telemetrySampleRate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float telemetryConfigurationSampleRate;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean userActionTracking;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<InterfaceC82988r> touchTargetExtraAttributesProviders;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC82981k interactionPredicate;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final InterfaceC82990t viewTrackingStrategy;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final InterfaceC82987q longTaskTrackingStrategy;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC55055a<ViewEvent> viewEventMapper;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC55055a<ErrorEvent> errorEventMapper;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC55055a<ResourceEvent> resourceEventMapper;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC55055a<ActionEvent> actionEventMapper;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC55055a<LongTaskEvent> longTaskEventMapper;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC55055a<TelemetryConfigurationEvent> telemetryConfigurationMapper;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final boolean backgroundEventTracking;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final boolean trackFrustrations;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean trackNonFatalAnrs;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC0857b vitalsMonitorUpdateFrequency;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC87232k sessionListener;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC75626a initialResourceIdentifier;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final InterfaceC72564a lastInteractionIdentifier;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC82974d composeActionTrackingStrategy;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalConfig;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        public final boolean trackAnonymousUser;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(String str, float f14, float f15, float f16, boolean z14, @NotNull List<? extends InterfaceC82988r> touchTargetExtraAttributesProviders, @NotNull InterfaceC82981k interactionPredicate, InterfaceC82990t interfaceC82990t, InterfaceC82987q interfaceC82987q, @NotNull InterfaceC55055a<ViewEvent> viewEventMapper, @NotNull InterfaceC55055a<ErrorEvent> errorEventMapper, @NotNull InterfaceC55055a<ResourceEvent> resourceEventMapper, @NotNull InterfaceC55055a<ActionEvent> actionEventMapper, @NotNull InterfaceC55055a<LongTaskEvent> longTaskEventMapper, @NotNull InterfaceC55055a<TelemetryConfigurationEvent> telemetryConfigurationMapper, boolean z15, boolean z16, boolean z17, @NotNull EnumC0857b vitalsMonitorUpdateFrequency, @NotNull InterfaceC87232k sessionListener, @NotNull InterfaceC75626a initialResourceIdentifier, InterfaceC72564a interfaceC72564a, C0856a c0856a, @NotNull InterfaceC82974d composeActionTrackingStrategy, @NotNull Map<String, ? extends Object> additionalConfig, boolean z18) {
            Intrinsics.checkNotNullParameter(touchTargetExtraAttributesProviders, "touchTargetExtraAttributesProviders");
            Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
            Intrinsics.checkNotNullParameter(viewEventMapper, "viewEventMapper");
            Intrinsics.checkNotNullParameter(errorEventMapper, "errorEventMapper");
            Intrinsics.checkNotNullParameter(resourceEventMapper, "resourceEventMapper");
            Intrinsics.checkNotNullParameter(actionEventMapper, "actionEventMapper");
            Intrinsics.checkNotNullParameter(longTaskEventMapper, "longTaskEventMapper");
            Intrinsics.checkNotNullParameter(telemetryConfigurationMapper, "telemetryConfigurationMapper");
            Intrinsics.checkNotNullParameter(vitalsMonitorUpdateFrequency, "vitalsMonitorUpdateFrequency");
            Intrinsics.checkNotNullParameter(sessionListener, "sessionListener");
            Intrinsics.checkNotNullParameter(initialResourceIdentifier, "initialResourceIdentifier");
            Intrinsics.checkNotNullParameter(composeActionTrackingStrategy, "composeActionTrackingStrategy");
            Intrinsics.checkNotNullParameter(additionalConfig, "additionalConfig");
            this.customEndpointUrl = str;
            this.sampleRate = f14;
            this.telemetrySampleRate = f15;
            this.telemetryConfigurationSampleRate = f16;
            this.userActionTracking = z14;
            this.touchTargetExtraAttributesProviders = touchTargetExtraAttributesProviders;
            this.interactionPredicate = interactionPredicate;
            this.viewTrackingStrategy = interfaceC82990t;
            this.longTaskTrackingStrategy = interfaceC82987q;
            this.viewEventMapper = viewEventMapper;
            this.errorEventMapper = errorEventMapper;
            this.resourceEventMapper = resourceEventMapper;
            this.actionEventMapper = actionEventMapper;
            this.longTaskEventMapper = longTaskEventMapper;
            this.telemetryConfigurationMapper = telemetryConfigurationMapper;
            this.backgroundEventTracking = z15;
            this.trackFrustrations = z16;
            this.trackNonFatalAnrs = z17;
            this.vitalsMonitorUpdateFrequency = vitalsMonitorUpdateFrequency;
            this.sessionListener = sessionListener;
            this.initialResourceIdentifier = initialResourceIdentifier;
            this.lastInteractionIdentifier = interfaceC72564a;
            this.composeActionTrackingStrategy = composeActionTrackingStrategy;
            this.additionalConfig = additionalConfig;
            this.trackAnonymousUser = z18;
        }

        /* renamed from: b */
        public static /* synthetic */ Configuration m28515b(Configuration configuration, String str, float f14, float f15, float f16, boolean z14, List list, InterfaceC82981k interfaceC82981k, InterfaceC82990t interfaceC82990t, InterfaceC82987q interfaceC82987q, InterfaceC55055a interfaceC55055a, InterfaceC55055a interfaceC55055a2, InterfaceC55055a interfaceC55055a3, InterfaceC55055a interfaceC55055a4, InterfaceC55055a interfaceC55055a5, InterfaceC55055a interfaceC55055a6, boolean z15, boolean z16, boolean z17, EnumC0857b enumC0857b, InterfaceC87232k interfaceC87232k, InterfaceC75626a interfaceC75626a, InterfaceC72564a interfaceC72564a, C0856a c0856a, InterfaceC82974d interfaceC82974d, Map map, boolean z18, int i14, Object obj) {
            C0856a c0856a2;
            boolean z19;
            Map map2;
            String str2 = (i14 & 1) != 0 ? configuration.customEndpointUrl : str;
            float f17 = (i14 & 2) != 0 ? configuration.sampleRate : f14;
            float f18 = (i14 & 4) != 0 ? configuration.telemetrySampleRate : f15;
            float f19 = (i14 & 8) != 0 ? configuration.telemetryConfigurationSampleRate : f16;
            boolean z24 = (i14 & 16) != 0 ? configuration.userActionTracking : z14;
            List list2 = (i14 & 32) != 0 ? configuration.touchTargetExtraAttributesProviders : list;
            InterfaceC82981k interfaceC82981k2 = (i14 & 64) != 0 ? configuration.interactionPredicate : interfaceC82981k;
            InterfaceC82990t interfaceC82990t2 = (i14 & 128) != 0 ? configuration.viewTrackingStrategy : interfaceC82990t;
            InterfaceC82987q interfaceC82987q2 = (i14 & 256) != 0 ? configuration.longTaskTrackingStrategy : interfaceC82987q;
            InterfaceC55055a interfaceC55055a7 = (i14 & 512) != 0 ? configuration.viewEventMapper : interfaceC55055a;
            InterfaceC55055a interfaceC55055a8 = (i14 & 1024) != 0 ? configuration.errorEventMapper : interfaceC55055a2;
            InterfaceC55055a interfaceC55055a9 = (i14 & 2048) != 0 ? configuration.resourceEventMapper : interfaceC55055a3;
            InterfaceC55055a interfaceC55055a10 = (i14 & 4096) != 0 ? configuration.actionEventMapper : interfaceC55055a4;
            InterfaceC55055a interfaceC55055a11 = (i14 & Segment.SIZE) != 0 ? configuration.longTaskEventMapper : interfaceC55055a5;
            String str3 = str2;
            InterfaceC55055a interfaceC55055a12 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? configuration.telemetryConfigurationMapper : interfaceC55055a6;
            boolean z25 = (i14 & 32768) != 0 ? configuration.backgroundEventTracking : z15;
            boolean z26 = (i14 & 65536) != 0 ? configuration.trackFrustrations : z16;
            boolean z27 = (i14 & 131072) != 0 ? configuration.trackNonFatalAnrs : z17;
            EnumC0857b enumC0857b2 = (i14 & 262144) != 0 ? configuration.vitalsMonitorUpdateFrequency : enumC0857b;
            InterfaceC87232k interfaceC87232k2 = (i14 & 524288) != 0 ? configuration.sessionListener : interfaceC87232k;
            InterfaceC75626a interfaceC75626a2 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? configuration.initialResourceIdentifier : interfaceC75626a;
            InterfaceC72564a interfaceC72564a2 = (i14 & 2097152) != 0 ? configuration.lastInteractionIdentifier : interfaceC72564a;
            if ((i14 & 4194304) != 0) {
                configuration.getClass();
                c0856a2 = null;
            } else {
                c0856a2 = c0856a;
            }
            InterfaceC72564a interfaceC72564a3 = interfaceC72564a2;
            InterfaceC82974d interfaceC82974d2 = (i14 & 8388608) != 0 ? configuration.composeActionTrackingStrategy : interfaceC82974d;
            Map map3 = (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? configuration.additionalConfig : map;
            if ((i14 & 33554432) != 0) {
                map2 = map3;
                z19 = configuration.trackAnonymousUser;
            } else {
                z19 = z18;
                map2 = map3;
            }
            return configuration.m28518a(str3, f17, f18, f19, z24, list2, interfaceC82981k2, interfaceC82990t2, interfaceC82987q2, interfaceC55055a7, interfaceC55055a8, interfaceC55055a9, interfaceC55055a10, interfaceC55055a11, interfaceC55055a12, z25, z26, z27, enumC0857b2, interfaceC87232k2, interfaceC75626a2, interfaceC72564a3, c0856a2, interfaceC82974d2, map2, z19);
        }

        /* renamed from: A, reason: from getter */
        public final InterfaceC82990t getViewTrackingStrategy() {
            return this.viewTrackingStrategy;
        }

        @NotNull
        /* renamed from: B, reason: from getter */
        public final EnumC0857b getVitalsMonitorUpdateFrequency() {
            return this.vitalsMonitorUpdateFrequency;
        }

        @NotNull
        /* renamed from: a */
        public final Configuration m28518a(String customEndpointUrl, float sampleRate, float telemetrySampleRate, float telemetryConfigurationSampleRate, boolean userActionTracking, @NotNull List<? extends InterfaceC82988r> touchTargetExtraAttributesProviders, @NotNull InterfaceC82981k interactionPredicate, InterfaceC82990t viewTrackingStrategy, InterfaceC82987q longTaskTrackingStrategy, @NotNull InterfaceC55055a<ViewEvent> viewEventMapper, @NotNull InterfaceC55055a<ErrorEvent> errorEventMapper, @NotNull InterfaceC55055a<ResourceEvent> resourceEventMapper, @NotNull InterfaceC55055a<ActionEvent> actionEventMapper, @NotNull InterfaceC55055a<LongTaskEvent> longTaskEventMapper, @NotNull InterfaceC55055a<TelemetryConfigurationEvent> telemetryConfigurationMapper, boolean backgroundEventTracking, boolean trackFrustrations, boolean trackNonFatalAnrs, @NotNull EnumC0857b vitalsMonitorUpdateFrequency, @NotNull InterfaceC87232k sessionListener, @NotNull InterfaceC75626a initialResourceIdentifier, InterfaceC72564a lastInteractionIdentifier, C0856a slowFramesConfiguration, @NotNull InterfaceC82974d composeActionTrackingStrategy, @NotNull Map<String, ? extends Object> additionalConfig, boolean trackAnonymousUser) {
            Intrinsics.checkNotNullParameter(touchTargetExtraAttributesProviders, "touchTargetExtraAttributesProviders");
            Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
            Intrinsics.checkNotNullParameter(viewEventMapper, "viewEventMapper");
            Intrinsics.checkNotNullParameter(errorEventMapper, "errorEventMapper");
            Intrinsics.checkNotNullParameter(resourceEventMapper, "resourceEventMapper");
            Intrinsics.checkNotNullParameter(actionEventMapper, "actionEventMapper");
            Intrinsics.checkNotNullParameter(longTaskEventMapper, "longTaskEventMapper");
            Intrinsics.checkNotNullParameter(telemetryConfigurationMapper, "telemetryConfigurationMapper");
            Intrinsics.checkNotNullParameter(vitalsMonitorUpdateFrequency, "vitalsMonitorUpdateFrequency");
            Intrinsics.checkNotNullParameter(sessionListener, "sessionListener");
            Intrinsics.checkNotNullParameter(initialResourceIdentifier, "initialResourceIdentifier");
            Intrinsics.checkNotNullParameter(composeActionTrackingStrategy, "composeActionTrackingStrategy");
            Intrinsics.checkNotNullParameter(additionalConfig, "additionalConfig");
            return new Configuration(customEndpointUrl, sampleRate, telemetrySampleRate, telemetryConfigurationSampleRate, userActionTracking, touchTargetExtraAttributesProviders, interactionPredicate, viewTrackingStrategy, longTaskTrackingStrategy, viewEventMapper, errorEventMapper, resourceEventMapper, actionEventMapper, longTaskEventMapper, telemetryConfigurationMapper, backgroundEventTracking, trackFrustrations, trackNonFatalAnrs, vitalsMonitorUpdateFrequency, sessionListener, initialResourceIdentifier, lastInteractionIdentifier, slowFramesConfiguration, composeActionTrackingStrategy, additionalConfig, trackAnonymousUser);
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC55055a<ActionEvent> m28519c() {
            return this.actionEventMapper;
        }

        @NotNull
        /* renamed from: d */
        public final Map<String, Object> m28520d() {
            return this.additionalConfig;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getBackgroundEventTracking() {
            return this.backgroundEventTracking;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.m123810e(this.customEndpointUrl, configuration.customEndpointUrl) && Float.compare(this.sampleRate, configuration.sampleRate) == 0 && Float.compare(this.telemetrySampleRate, configuration.telemetrySampleRate) == 0 && Float.compare(this.telemetryConfigurationSampleRate, configuration.telemetryConfigurationSampleRate) == 0 && this.userActionTracking == configuration.userActionTracking && Intrinsics.m123810e(this.touchTargetExtraAttributesProviders, configuration.touchTargetExtraAttributesProviders) && Intrinsics.m123810e(this.interactionPredicate, configuration.interactionPredicate) && Intrinsics.m123810e(this.viewTrackingStrategy, configuration.viewTrackingStrategy) && Intrinsics.m123810e(this.longTaskTrackingStrategy, configuration.longTaskTrackingStrategy) && Intrinsics.m123810e(this.viewEventMapper, configuration.viewEventMapper) && Intrinsics.m123810e(this.errorEventMapper, configuration.errorEventMapper) && Intrinsics.m123810e(this.resourceEventMapper, configuration.resourceEventMapper) && Intrinsics.m123810e(this.actionEventMapper, configuration.actionEventMapper) && Intrinsics.m123810e(this.longTaskEventMapper, configuration.longTaskEventMapper) && Intrinsics.m123810e(this.telemetryConfigurationMapper, configuration.telemetryConfigurationMapper) && this.backgroundEventTracking == configuration.backgroundEventTracking && this.trackFrustrations == configuration.trackFrustrations && this.trackNonFatalAnrs == configuration.trackNonFatalAnrs && this.vitalsMonitorUpdateFrequency == configuration.vitalsMonitorUpdateFrequency && Intrinsics.m123810e(this.sessionListener, configuration.sessionListener) && Intrinsics.m123810e(this.initialResourceIdentifier, configuration.initialResourceIdentifier) && Intrinsics.m123810e(this.lastInteractionIdentifier, configuration.lastInteractionIdentifier) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.composeActionTrackingStrategy, configuration.composeActionTrackingStrategy) && Intrinsics.m123810e(this.additionalConfig, configuration.additionalConfig) && this.trackAnonymousUser == configuration.trackAnonymousUser;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final InterfaceC82974d getComposeActionTrackingStrategy() {
            return this.composeActionTrackingStrategy;
        }

        /* renamed from: g, reason: from getter */
        public final String getCustomEndpointUrl() {
            return this.customEndpointUrl;
        }

        @NotNull
        /* renamed from: h */
        public final InterfaceC55055a<ErrorEvent> m28524h() {
            return this.errorEventMapper;
        }

        public int hashCode() {
            String str = this.customEndpointUrl;
            int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + Float.hashCode(this.sampleRate)) * 31) + Float.hashCode(this.telemetrySampleRate)) * 31) + Float.hashCode(this.telemetryConfigurationSampleRate)) * 31) + Boolean.hashCode(this.userActionTracking)) * 31) + this.touchTargetExtraAttributesProviders.hashCode()) * 31) + this.interactionPredicate.hashCode()) * 31;
            InterfaceC82990t interfaceC82990t = this.viewTrackingStrategy;
            int iHashCode2 = (iHashCode + (interfaceC82990t == null ? 0 : interfaceC82990t.hashCode())) * 31;
            InterfaceC82987q interfaceC82987q = this.longTaskTrackingStrategy;
            int iHashCode3 = (((((((((((((((((((((((((iHashCode2 + (interfaceC82987q == null ? 0 : interfaceC82987q.hashCode())) * 31) + this.viewEventMapper.hashCode()) * 31) + this.errorEventMapper.hashCode()) * 31) + this.resourceEventMapper.hashCode()) * 31) + this.actionEventMapper.hashCode()) * 31) + this.longTaskEventMapper.hashCode()) * 31) + this.telemetryConfigurationMapper.hashCode()) * 31) + Boolean.hashCode(this.backgroundEventTracking)) * 31) + Boolean.hashCode(this.trackFrustrations)) * 31) + Boolean.hashCode(this.trackNonFatalAnrs)) * 31) + this.vitalsMonitorUpdateFrequency.hashCode()) * 31) + this.sessionListener.hashCode()) * 31) + this.initialResourceIdentifier.hashCode()) * 31;
            InterfaceC72564a interfaceC72564a = this.lastInteractionIdentifier;
            return ((((((iHashCode3 + (interfaceC72564a != null ? interfaceC72564a.hashCode() : 0)) * 961) + this.composeActionTrackingStrategy.hashCode()) * 31) + this.additionalConfig.hashCode()) * 31) + Boolean.hashCode(this.trackAnonymousUser);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final InterfaceC75626a getInitialResourceIdentifier() {
            return this.initialResourceIdentifier;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final InterfaceC82981k getInteractionPredicate() {
            return this.interactionPredicate;
        }

        /* renamed from: k, reason: from getter */
        public final InterfaceC72564a getLastInteractionIdentifier() {
            return this.lastInteractionIdentifier;
        }

        @NotNull
        /* renamed from: l */
        public final InterfaceC55055a<LongTaskEvent> m28528l() {
            return this.longTaskEventMapper;
        }

        /* renamed from: m, reason: from getter */
        public final InterfaceC82987q getLongTaskTrackingStrategy() {
            return this.longTaskTrackingStrategy;
        }

        @NotNull
        /* renamed from: n */
        public final InterfaceC55055a<ResourceEvent> m28530n() {
            return this.resourceEventMapper;
        }

        /* renamed from: o, reason: from getter */
        public final float getSampleRate() {
            return this.sampleRate;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final InterfaceC87232k getSessionListener() {
            return this.sessionListener;
        }

        /* renamed from: q */
        public final C0856a m28533q() {
            return null;
        }

        @NotNull
        /* renamed from: r */
        public final InterfaceC55055a<TelemetryConfigurationEvent> m28534r() {
            return this.telemetryConfigurationMapper;
        }

        /* renamed from: s, reason: from getter */
        public final float getTelemetryConfigurationSampleRate() {
            return this.telemetryConfigurationSampleRate;
        }

        /* renamed from: t, reason: from getter */
        public final float getTelemetrySampleRate() {
            return this.telemetrySampleRate;
        }

        @NotNull
        public String toString() {
            return "Configuration(customEndpointUrl=" + this.customEndpointUrl + ", sampleRate=" + this.sampleRate + ", telemetrySampleRate=" + this.telemetrySampleRate + ", telemetryConfigurationSampleRate=" + this.telemetryConfigurationSampleRate + ", userActionTracking=" + this.userActionTracking + ", touchTargetExtraAttributesProviders=" + this.touchTargetExtraAttributesProviders + ", interactionPredicate=" + this.interactionPredicate + ", viewTrackingStrategy=" + this.viewTrackingStrategy + ", longTaskTrackingStrategy=" + this.longTaskTrackingStrategy + ", viewEventMapper=" + this.viewEventMapper + ", errorEventMapper=" + this.errorEventMapper + ", resourceEventMapper=" + this.resourceEventMapper + ", actionEventMapper=" + this.actionEventMapper + ", longTaskEventMapper=" + this.longTaskEventMapper + ", telemetryConfigurationMapper=" + this.telemetryConfigurationMapper + ", backgroundEventTracking=" + this.backgroundEventTracking + ", trackFrustrations=" + this.trackFrustrations + ", trackNonFatalAnrs=" + this.trackNonFatalAnrs + ", vitalsMonitorUpdateFrequency=" + this.vitalsMonitorUpdateFrequency + ", sessionListener=" + this.sessionListener + ", initialResourceIdentifier=" + this.initialResourceIdentifier + ", lastInteractionIdentifier=" + this.lastInteractionIdentifier + ", slowFramesConfiguration=" + ((Object) null) + ", composeActionTrackingStrategy=" + this.composeActionTrackingStrategy + ", additionalConfig=" + this.additionalConfig + ", trackAnonymousUser=" + this.trackAnonymousUser + ")";
        }

        @NotNull
        /* renamed from: u */
        public final List<InterfaceC82988r> m28537u() {
            return this.touchTargetExtraAttributesProviders;
        }

        /* renamed from: v, reason: from getter */
        public final boolean getTrackAnonymousUser() {
            return this.trackAnonymousUser;
        }

        /* renamed from: w, reason: from getter */
        public final boolean getTrackFrustrations() {
            return this.trackFrustrations;
        }

        /* renamed from: x, reason: from getter */
        public final boolean getTrackNonFatalAnrs() {
            return this.trackNonFatalAnrs;
        }

        /* renamed from: y, reason: from getter */
        public final boolean getUserActionTracking() {
            return this.userActionTracking;
        }

        @NotNull
        /* renamed from: z */
        public final InterfaceC55055a<ViewEvent> m28542z() {
            return this.viewEventMapper;
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f34530d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature received a log event where mandatory message field is either missing or has a wrong type.";
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f34531d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature received a log event with stacktrace where mandatory message field is either missing or has a wrong type.";
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f34532d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "No last known RUM view event found, skipping fatal ANR reporting.";
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final g f34533d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Couldn't get historical exit reasons";
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map<?, ?> f34534d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Map<?, ?> map) {
            super(0);
            this.f34534d = map;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "RUM feature received an event with unknown value of \"type\" property=%s.", Arrays.copyOf(new Object[]{this.f34534d.get("type")}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f34535d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Slow frames monitoring disabled.";
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lbh0/h;", "g", "()Lbh0/h;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: bh0.m$j */
    public static final class j extends Lambda implements Function0<InterfaceC6535h> {
        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6535h invoke() {
            Function1 function1 = C6540m.this.lateCrashReporterFactory;
            InterfaceC21725e interfaceC21725e = C6540m.this.sdkCore;
            Intrinsics.m123813h(interfaceC21725e, "null cannot be cast to non-null type com.datadog.android.core.InternalSdkCore");
            return (InterfaceC6535h) function1.invoke((InterfaceC32015a) interfaceC21725e);
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final k f34537d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Developer mode enabled, setting RUM sample rate to 100%.";
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.m$l */
    public static final class l extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Object f34538d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Object obj) {
            super(0);
            this.f34538d = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "RUM feature receive an event of unsupported type=%s.", Arrays.copyOf(new Object[]{this.f34538d.getClass().getCanonicalName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Loh0/a;", "g", "()Loh0/a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: bh0.m$m */
    public static final class m extends Lambda implements Function0<C57492a> {
        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C57492a invoke() {
            return new C57492a(C6540m.this.getConfiguration().getCustomEndpointUrl(), new C24757h(new C24754e(C6540m.this.sdkCore.getInternalLogger())), C6540m.this.sdkCore.getInternalLogger());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f34472G = new Configuration(null, 100.0f, 20.0f, 20.0f, true, C41063f.m123527n(), new C62359f(), new C82977g(false, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0), new MainLooperLongTaskStrategy(100L), new C55057c(), new C55057c(), new C55057c(), new C55057c(), new C55057c(), new C55057c(), false, true, Companion.m28510d(companion, null, 1, null), EnumC0857b.AVERAGE, new C6536i(), new C75629d(0L, 1, null), new C72567d(0L, 1, null), null, new C82983m(), C41077t.m123590j(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6540m(@NotNull InterfaceC21725e sdkCore, @NotNull String applicationId, @NotNull Configuration configuration, @NotNull Function1<? super InterfaceC32015a, ? extends InterfaceC6535h> lateCrashReporterFactory) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lateCrashReporterFactory, "lateCrashReporterFactory");
        this.sdkCore = sdkCore;
        this.applicationId = applicationId;
        this.configuration = configuration;
        this.lateCrashReporterFactory = lateCrashReporterFactory;
        this.dataWriter = new C27080e();
        this.initialized = new AtomicBoolean(false);
        this.viewTrackingStrategy = new C82985o();
        this.actionTrackingStrategy = new C62360g();
        this.longTaskTrackingStrategy = new C82984n();
        this.cpuVitalMonitor = new C68721j();
        this.memoryVitalMonitor = new C68721j();
        this.frameRateVitalMonitor = new C68721j();
        this.debugActivityLifecycleListener = new AtomicReference<>(null);
        this.sessionListener = new C6536i();
        this.vitalExecutorService = new ScheduledExecutorServiceC60046a();
        this.initialResourceIdentifier = new C75628c();
        this.lastInteractionIdentifier = new C72565b();
        this.lateCrashEventHandler = LazyKt__LazyJVMKt.m122956b(new j());
        this.name = "rum";
        this.requestFactory = LazyKt__LazyJVMKt.m122956b(new m());
        this.storageConfiguration = FeatureStorageConfiguration.INSTANCE.m80399a();
    }

    /* renamed from: n */
    public static final void m28466n(C6540m this$0, ApplicationExitInfo lastKnownAnr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(lastKnownAnr, "$lastKnownAnr");
        InterfaceC21725e interfaceC21725e = this$0.sdkCore;
        Intrinsics.m123813h(interfaceC21725e, "null cannot be cast to non-null type com.datadog.android.core.InternalSdkCore");
        C19435m c19435mMo94796u = ((InterfaceC32015a) interfaceC21725e).mo94796u();
        if (c19435mMo94796u != null) {
            this$0.m28507z().mo28442b(lastKnownAnr, c19435mMo94796u, this$0.dataWriter);
        } else {
            InterfaceC6448a.b.m28025a(this$0.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, f.f34532d, null, false, null, 56, null);
        }
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final InterfaceC68724m getMemoryVitalMonitor() {
        return this.memoryVitalMonitor;
    }

    /* renamed from: B, reason: from getter */
    public final float getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final InterfaceC87232k getSessionListener() {
        return this.sessionListener;
    }

    /* renamed from: D, reason: from getter */
    public final InterfaceC52252a getSlowFramesListener() {
        return this.slowFramesListener;
    }

    /* renamed from: E, reason: from getter */
    public final float getTelemetryConfigurationSampleRate() {
        return this.telemetryConfigurationSampleRate;
    }

    /* renamed from: F, reason: from getter */
    public final float getTelemetrySampleRate() {
        return this.telemetrySampleRate;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getTrackFrustrations() {
        return this.trackFrustrations;
    }

    /* renamed from: H */
    public final void m28474H(Map<?, ?> event) throws UnsupportedOperationException, InterruptedException {
        Object obj = event.get("type");
        if (Intrinsics.m123810e(obj, "ndk_crash")) {
            m28507z().mo28441a(event, this.dataWriter);
            return;
        }
        if (Intrinsics.m123810e(obj, "logger_error")) {
            m28492j(event);
            return;
        }
        if (Intrinsics.m123810e(obj, "logger_error_with_stacktrace")) {
            m28493k(event);
            return;
        }
        if (Intrinsics.m123810e(obj, "web_view_ingested_notification")) {
            InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
            InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
            if (interfaceC55128b != null) {
                interfaceC55128b.mo171542x();
                return;
            }
            return;
        }
        if (Intrinsics.m123810e(obj, "sr_skipped_frame")) {
            m28494l();
            return;
        }
        if (!Intrinsics.m123810e(obj, "flush_and_stop_monitor")) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new h(event), null, false, null, 56, null);
            return;
        }
        InterfaceC87227f interfaceC87227fM274015a2 = C87222a.m274015a(this.sdkCore);
        C55132f c55132f = interfaceC87227fM274015a2 instanceof C55132f ? (C55132f) interfaceC87227fM274015a2 : null;
        if (c55132f != null) {
            c55132f.m171560R();
            c55132f.m171551F();
        }
    }

    /* renamed from: I */
    public final void m28475I(AbstractC60023a event) {
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
        if (interfaceC55128b == null) {
            return;
        }
        interfaceC55128b.mo171543z(event);
    }

    /* renamed from: J */
    public final void m28476J() {
        RunnableC8194a runnableC8194a = new RunnableC8194a(this.sdkCore, new Handler(Looper.getMainLooper()), 0L, 0L, 12, null);
        ExecutorService executorServiceMo63818q = this.sdkCore.mo63818q("rum-anr-detection");
        this.anrDetectorExecutorService = executorServiceMo63818q;
        if (executorServiceMo63818q != null) {
            C29924b.m89288a(executorServiceMo63818q, "ANR detection", this.sdkCore.getInternalLogger(), runnableC8194a);
        }
        this.anrDetectorRunnable = runnableC8194a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public final void m28477K(EnumC0857b frequency) {
        if (frequency == EnumC0857b.NEVER) {
            return;
        }
        this.cpuVitalMonitor = new C68712a();
        m28483Q(new C68713b(null, this.sdkCore.getInternalLogger(), 1, 0 == true ? 1 : 0), this.cpuVitalMonitor, frequency.getPeriodInMs());
    }

    /* renamed from: L */
    public final C68714c m28478L(EnumC0857b frequency) {
        if (frequency == EnumC0857b.NEVER) {
            return null;
        }
        this.frameRateVitalMonitor = new C68712a();
        return new C68714c(this.frameRateVitalMonitor, null, MapConstants.DEFAULT_COORDINATE, 6, null);
    }

    /* renamed from: M */
    public final void m28479M(Application application, List<? extends InterfaceC68716e> listeners) {
        C68718g c68718g = new C68718g(listeners, this.sdkCore.getInternalLogger(), null, null, 12, null);
        this.frameStatesAggregator = c68718g;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(c68718g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public final void m28480N(EnumC0857b frequency) {
        if (frequency == EnumC0857b.NEVER) {
            return;
        }
        this.memoryVitalMonitor = new C68712a();
        m28483Q(new C68720i(null, this.sdkCore.getInternalLogger(), 1, 0 == true ? 1 : 0), this.memoryVitalMonitor, frequency.getPeriodInMs());
    }

    /* renamed from: O */
    public final InterfaceC68716e m28481O(C0856a slowFramesConfiguration) {
        InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, i.f34535d, null, false, null, 56, null);
        this.slowFramesListener = null;
        return null;
    }

    /* renamed from: P */
    public final void m28482P(EnumC0857b frequency) {
        if (frequency == EnumC0857b.NEVER) {
            return;
        }
        this.vitalExecutorService = this.sdkCore.mo63814m("rum-vital");
    }

    /* renamed from: Q */
    public final void m28483Q(InterfaceC68726o vitalReader, InterfaceC68725n vitalObserver, long periodInMs) {
        C29924b.m89289b(this.vitalExecutorService, "Vitals monitoring", periodInMs, TimeUnit.MILLISECONDS, this.sdkCore.getInternalLogger(), new RunnableC68727p(this.sdkCore, vitalReader, vitalObserver, this.vitalExecutorService, periodInMs));
    }

    /* renamed from: R */
    public final void m28484R(Context appContext) {
        this.actionTrackingStrategy.mo95029c(this.sdkCore, appContext);
        this.viewTrackingStrategy.mo95029c(this.sdkCore, appContext);
        this.longTaskTrackingStrategy.mo95029c(this.sdkCore, appContext);
    }

    /* renamed from: S */
    public final void m28485S(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.appContext = context;
    }

    /* renamed from: T */
    public final void m28486T(Context appContext) {
        this.actionTrackingStrategy.unregister(appContext);
        this.viewTrackingStrategy.unregister(appContext);
        this.longTaskTrackingStrategy.unregister(appContext);
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: a, reason: from getter */
    public FeatureStorageConfiguration getStorageConfiguration() {
        return this.storageConfiguration;
    }

    @Override // df0.InterfaceC21723c
    /* renamed from: b */
    public void mo28488b(@NotNull Object event) throws UnsupportedOperationException, InterruptedException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof Map) {
            m28474H((Map) event);
            return;
        }
        if (event instanceof AbstractC40363a.Rum) {
            m28491i((AbstractC40363a.Rum) event);
        } else if (event instanceof AbstractC60023a) {
            m28475I((AbstractC60023a) event);
        } else {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new l(event), null, false, null, 56, null);
        }
    }

    @Override // df0.InterfaceC21721a
    /* renamed from: c */
    public void mo28489c(@NotNull Context appContext) {
        float sampleRate;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m28485S(appContext);
        this.initialResourceIdentifier = this.configuration.getInitialResourceIdentifier();
        this.lastInteractionIdentifier = this.configuration.getLastInteractionIdentifier();
        Configuration configuration = this.configuration;
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        Intrinsics.m123813h(interfaceC21725e, "null cannot be cast to non-null type com.datadog.android.core.InternalSdkCore");
        this.dataWriter = m28496o(configuration, (InterfaceC32015a) interfaceC21725e);
        if (((InterfaceC32015a) this.sdkCore).getIsDeveloperModeEnabled()) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, k.f34537d, null, false, null, 56, null);
            sampleRate = 100.0f;
        } else {
            sampleRate = this.configuration.getSampleRate();
        }
        this.sampleRate = sampleRate;
        this.telemetrySampleRate = this.configuration.getTelemetrySampleRate();
        this.telemetryConfigurationSampleRate = this.configuration.getTelemetryConfigurationSampleRate();
        this.backgroundEventTracking = this.configuration.getBackgroundEventTracking();
        this.trackFrustrations = this.configuration.getTrackFrustrations();
        InterfaceC82990t viewTrackingStrategy = this.configuration.getViewTrackingStrategy();
        if (viewTrackingStrategy != null) {
            this.viewTrackingStrategy = viewTrackingStrategy;
        }
        this.actionTrackingStrategy = this.configuration.getUserActionTracking() ? INSTANCE.m28514f((InterfaceC82988r[]) this.configuration.m28537u().toArray(new InterfaceC82988r[0]), this.configuration.getInteractionPredicate(), this.configuration.getComposeActionTrackingStrategy(), this.sdkCore.getInternalLogger()) : new C62360g();
        InterfaceC82987q longTaskTrackingStrategy = this.configuration.getLongTaskTrackingStrategy();
        if (longTaskTrackingStrategy != null) {
            this.longTaskTrackingStrategy = longTaskTrackingStrategy;
        }
        EnumC0857b vitalsMonitorUpdateFrequency = this.configuration.getVitalsMonitorUpdateFrequency();
        this.configuration.m28533q();
        if (vitalsMonitorUpdateFrequency != EnumC0857b.NEVER) {
            m28482P(vitalsMonitorUpdateFrequency);
            m28477K(vitalsMonitorUpdateFrequency);
            m28480N(vitalsMonitorUpdateFrequency);
            m28479M(appContext instanceof Application ? (Application) appContext : null, C41063f.m123532s(m28481O(null), m28478L(vitalsMonitorUpdateFrequency)));
        }
        if (this.configuration.getTrackNonFatalAnrs()) {
            m28476J();
        }
        m28484R(appContext);
        this.sessionListener = this.configuration.getSessionListener();
        this.sdkCore.mo63816o(getName(), this);
        this.initialized.set(true);
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: d */
    public InterfaceC24677c getRequestFactory() {
        return (InterfaceC24677c) this.requestFactory.getValue();
    }

    @Override // df0.InterfaceC21721a
    @NotNull
    public String getName() {
        return this.name;
    }

    /* renamed from: i */
    public final void m28491i(AbstractC40363a.Rum crashEvent) {
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
        if (interfaceC55128b != null) {
            interfaceC55128b.mo171536g(crashEvent.getMessage(), EnumC87226e.SOURCE, crashEvent.getThrowable(), crashEvent.m121261b());
        }
    }

    /* renamed from: j */
    public final void m28492j(Map<?, ?> loggerErrorEvent) {
        Object obj = loggerErrorEvent.get("throwable");
        Throwable th4 = obj instanceof Throwable ? (Throwable) obj : null;
        Object obj2 = loggerErrorEvent.get(GrowthMobileProviderImpl.MESSAGE);
        String str = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = loggerErrorEvent.get(C20314k.a.f69536h);
        Map<String, ? extends Object> mapM123590j = obj3 instanceof Map ? (Map) obj3 : null;
        if (str == null) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), d.f34530d, null, false, null, 56, null);
            return;
        }
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
        if (interfaceC55128b != null) {
            EnumC87226e enumC87226e = EnumC87226e.LOGGER;
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            interfaceC55128b.mo171562b(str, enumC87226e, th4, mapM123590j);
        }
    }

    /* renamed from: k */
    public final void m28493k(Map<?, ?> loggerErrorEvent) {
        Object obj = loggerErrorEvent.get("stacktrace");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = loggerErrorEvent.get(GrowthMobileProviderImpl.MESSAGE);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = loggerErrorEvent.get(C20314k.a.f69536h);
        Map<String, ? extends Object> mapM123590j = obj3 instanceof Map ? (Map) obj3 : null;
        if (str2 == null) {
            InterfaceC6448a.b.m28026b(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), e.f34531d, null, false, null, 56, null);
            return;
        }
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
        if (interfaceC55128b != null) {
            EnumC87226e enumC87226e = EnumC87226e.LOGGER;
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            interfaceC55128b.mo171566n(str2, enumC87226e, str, mapM123590j);
        }
    }

    /* renamed from: l */
    public final void m28494l() {
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(this.sdkCore);
        InterfaceC55128b interfaceC55128b = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
        if (interfaceC55128b != null) {
            interfaceC55128b.mo171539k();
        }
    }

    /* renamed from: m */
    public final void m28495m(@NotNull ExecutorService rumEventsExecutorService) {
        Object next;
        Intrinsics.checkNotNullParameter(rumEventsExecutorService, "rumEventsExecutorService");
        Object systemService = m28498q().getSystemService("activity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        final ApplicationExitInfo applicationExitInfoM267214a = null;
        try {
            List historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(null, 0, 0);
            Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "activityManager.getHisto…ssExitReasons(null, 0, 0)");
            Iterator it = historicalProcessExitReasons.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (C84958g.m267214a(next).getReason() == 6) {
                        break;
                    }
                }
            }
            applicationExitInfoM267214a = C84958g.m267214a(next);
        } catch (RuntimeException e14) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, g.f34533d, e14, false, null, 48, null);
        }
        if (applicationExitInfoM267214a == null) {
            return;
        }
        C29924b.m89288a(rumEventsExecutorService, "Send fatal ANR", this.sdkCore.getInternalLogger(), new Runnable() { // from class: bh0.l
            @Override // java.lang.Runnable
            public final void run() {
                C6540m.m28466n(this.f34469d, applicationExitInfoM267214a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final InterfaceC27076a<Object> m28496o(Configuration configuration, InterfaceC32015a sdkCore) {
        return new C21817c(new C55056b(new RumEventMapper(configuration.m28542z(), configuration.m28524h(), configuration.m28530n(), configuration.m28519c(), configuration.m28528l(), configuration.m28534r(), sdkCore.getInternalLogger()), new C24756g(sdkCore.getInternalLogger(), null, 2, 0 == true ? 1 : 0)), new C24755f(), sdkCore);
    }

    @Override // df0.InterfaceC21721a
    public void onStop() {
        this.sdkCore.mo63815n(getName());
        m28486T(m28498q());
        this.dataWriter = new C27080e();
        this.viewTrackingStrategy = new C82985o();
        this.actionTrackingStrategy = new C62360g();
        this.longTaskTrackingStrategy = new C82984n();
        this.cpuVitalMonitor = new C68721j();
        this.memoryVitalMonitor = new C68721j();
        this.frameRateVitalMonitor = new C68721j();
        this.vitalExecutorService.shutdownNow();
        ExecutorService executorService = this.anrDetectorExecutorService;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        RunnableC8194a runnableC8194a = this.anrDetectorRunnable;
        if (runnableC8194a != null) {
            runnableC8194a.m33549b();
        }
        this.vitalExecutorService = new ScheduledExecutorServiceC60046a();
        this.sessionListener = new C6536i();
        C87222a.f361075a.m274018d(this.sdkCore);
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final InterfaceC62363j getActionTrackingStrategy() {
        return this.actionTrackingStrategy;
    }

    @NotNull
    /* renamed from: q */
    public final Context m28498q() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.m123828w("appContext");
        return null;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getBackgroundEventTracking() {
        return this.backgroundEventTracking;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final Configuration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final InterfaceC68724m getCpuVitalMonitor() {
        return this.cpuVitalMonitor;
    }

    @NotNull
    /* renamed from: v */
    public final InterfaceC27076a<Object> m28503v() {
        return this.dataWriter;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final InterfaceC68724m getFrameRateVitalMonitor() {
        return this.frameRateVitalMonitor;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final InterfaceC75626a getInitialResourceIdentifier() {
        return this.initialResourceIdentifier;
    }

    /* renamed from: y, reason: from getter */
    public final InterfaceC72564a getLastInteractionIdentifier() {
        return this.lastInteractionIdentifier;
    }

    /* renamed from: z */
    public final InterfaceC6535h m28507z() {
        return (InterfaceC6535h) this.lateCrashEventHandler.getValue();
    }

    public /* synthetic */ C6540m(InterfaceC21725e interfaceC21725e, String str, Configuration configuration, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC21725e, str, configuration, (i14 & 8) != 0 ? a.f34504d : function1);
    }
}
